package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.dao.CatConceptPriceDAO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.MovementsDAO;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class MovementsMngr {
    private static Log log = LogFactory.getLog(MovementsMngr.class);


    /**
     * Query que obtiene el periodo segun la cuenta
     */
    private static final String GET_CCC_PERIOD = 
        "SELECT CP.CCC_PERIOD_NXT " + "FROM ACCOUNTS A " + 
        "   INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID) " + 
        "   INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD_NXT FROM NEXT_PERIOD )CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID) " + 
        "WHERE ACC_ID = ? "; //FIXME                       NEXT POR CURRENT

    /**
     * Query que obtiene el precio de un concepto
     */
    private static final String GET_CONCEPT_PRICE = 
        "SELECT CC.CON_ID, CC.RTE_ID, CC.RAN_ID, CC.CCP_FLAG_MINIMUM, CC.CCP_PRICE, CC.CCP_PERCENT_TAX1, " + 
        "       CC.CCP_PERCENT_TAX2, CC.CCP_PERCENT_TAX3 " + 
        " FROM CAT_CONCEPT_PRICE CC " + 
        "INNER JOIN CAT_RANGES CR ON ( CC.RAN_ID = CR.RAN_ID) " + 
        "WHERE CON_ID = ? ";

    private static final String CONC_ACC = 
        "   AND CC.CCC_PERIOD = (   SELECT CP.CCC_PERIOD " + 
        "                           FROM ACCOUNTS A " + 
        "                               INNER JOIN LOTS L ON(L.LOT_ID = A.LOT_ID) " + 
        "                               INNER JOIN CURRENT_PERIOD CP ON(L.SUB_ID = CP.SUB_ID AND L.SEC_ID = CP.SEC_ID) " + 
        "                           WHERE A.ACC_ID = ? )";

    private static final String CONC_FOL = "   AND CC.CCC_PERIOD = ? ";


    /**
     * Query que contien clausula where para filtrar por Tarifa
     */
    private static final String CONC_RATE_WHERE = 
        " AND RTE_ID = (SELECT RTE_ID FROM ACCOUNTS WHERE ACC_ID = ?) ";

    /**
     * Query que contien clausula where para filtrar por Tarifa
     */
    private static final String CONC_RATE_FOLIO_WHERE = " AND RTE_ID = ? ";

    /**
     * Query que contien calusula where para filtrar por Rango
     */
    private static final String CONC_RANGE_WHERE = 
        " AND CR.RAN_ID = ( SELECT RAN_ID FROM CAT_RANGES WHERE ? BETWEEN (RAN_MIN_VAL) AND (RAN_MAX_VAL))";


    /**
     * Función que lleva a cabo la contrucción e inserción de un Movimiento. Valida si ya contiene un atributo, en caso
     * de que contenga uno o varios, respeta los datos que ya tiene el Movimiento y procesa los faltantes.
     * 
     * @param doMov         Moviemto a ser procesado.
     * @param conGlobal     Tipo de conexión a utilizar.
     * @throws SQLException lanza excepción en caso de error en la lógica.
     */
    private static void insertMovement(MovementsDO doMov, boolean isArmed, 
                                       Connection conGlobal, String localidad) throws SQLException {
        try {
            buildMovement(doMov, isArmed, localidad);
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        MovementsDAO.insert(doMov, conGlobal);
    }

    public static void buildMovement(MovementsDO doMov, 
                                     boolean isArmed, String localidad) throws Exception, 
                                                             SQLException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        if (doMov.getMovDate() == null) {
            doMov.setMovDate(dNow);
        }
        if (doMov.getMovApplyPeriod() == null || 
            "".equals(doMov.getMovApplyPeriod())) {
            // Si el Movimiento contiene Cuenta, valida la fecha a aplicar según el calendario comercial 
            if (doMov.getAccId() != 0) {
                List lParams = new ArrayList();
                lParams.add(new Long(doMov.getAccId()));
                //FIXME Guardar el NEXT period en vez del CURRENT

                doMov.setMovApplyPeriod(String.valueOf(((HashMap)DataAccessObject.select(GET_CCC_PERIOD, 
                                                                                         lParams, 
                                                                                         null, 
                                                                                         new ConnectorVO(localidad)).get(0)).get("CCC_PERIOD_NXT")));
            } //Si no contiene Cuenta contiene Folio,entonces aplica el periodo actual
            else if (doMov.getFolId() != 0) {
                doMov.setMovApplyPeriod(Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow));
            }
        }
        if (doMov.getMovQuantity() == 0 && !isArmed)
            doMov.setMovQuantity(Constants.MOV_QUANTITY_DEFAULT);
        if (doMov.getMovPrice() == 0 && !isArmed) {
            CatConceptPriceDO doCCP = null;
            List lParams = new ArrayList();
            lParams.add(new Long(doMov.getConId()));
            String sSQL = GET_CONCEPT_PRICE;
            if (doMov.getAccId() != 0) {
                sSQL += CONC_ACC;
                lParams.add(new Long(doMov.getAccId()));
            } else if (doMov.getFolId() != 0) {
                sSQL += CONC_FOL;
                lParams.add(Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow));
            }
            //Busca el Tipo de Cargo que corresponde al concepto.
            long tipoCargo = 
                CatConceptsDAO.getTypeChargingConcept(doMov.getConId());
            if (Constants.CON_TYPE_CHARGING_0 == 
                tipoCargo) { //Tarifa Unica Rango Unico
                //Trae Cargos
            } else if (Constants.CON_TYPE_CHARGING_1 == 
                       tipoCargo) { //Tarifa Unica Rango Variable
                lParams.add(new Double(doMov.getMovQuantity()));
                sSQL += CONC_RANGE_WHERE;
            } else if (Constants.CON_TYPE_CHARGING_2 == 
                       tipoCargo) { //Tarifa Variable Rango Unico
                long lAccId = doMov.getAccId();
                long lFolId = doMov.getFolId();
                if (lAccId > 0) {
                    lParams.add(new Long(lAccId));
                    sSQL += CONC_RATE_WHERE;
                } else if (lFolId > 0) {
                    MovementsVO voTmp = (MovementsVO)doMov;
                    lParams.add(new Long(voTmp.getRteId()));
                    sSQL += CONC_RATE_FOLIO_WHERE;
                }
            } else if (Constants.CON_TYPE_CHARGING_3 == 
                       tipoCargo) { //Tarifa Variable Rango Variable 
                lParams.add(new Long(doMov.getAccId()));
                lParams.add(new Double(doMov.getMovQuantity()));
                sSQL += CONC_RATE_WHERE + CONC_RANGE_WHERE;
            }
            for (Iterator it = 
                 CatConceptPriceDAO.select(sSQL, lParams, null, new ConnectorVO(localidad)).iterator(); 
                 it.hasNext(); )
                doCCP = 
                        (CatConceptPriceDO)CatConceptPriceDO.buildFromDO((HashMap)it.next());
            if (doCCP == null)
                throw new SQLException("Concepto no encontrado");
            doMov.setMovPrice(doCCP.getCcpPrice());
            if (doCCP.getCcpFlagMinimum() == 1)
                doMov.setMovSubtotal(doMov.getMovPrice());
            else
                doMov.setMovSubtotal(doMov.getMovQuantity() * 
                                     doMov.getMovPrice()); //FIXME probl de redondeo
            //Cálculo de los 3 Impuestos
            doMov.setMovPercentTax1(doCCP.getCcpPercentTax1());
            doMov.setMovAmountTax1(getPercentAmount(doMov.getMovSubtotal(), 
                                                    doMov.getMovPercentTax1()));
            doMov.setMovPercentTax2(doCCP.getCcpPercentTax2());
            doMov.setMovAmountTax2(getPercentAmount(doMov.getMovSubtotal(), 
                                                    doMov.getMovPercentTax2()));
            doMov.setMovPercentTax3(doCCP.getCcpPercentTax3());
            doMov.setMovAmountTax3(getPercentAmount(doMov.getMovSubtotal(), 
                                                    doMov.getMovPercentTax3()));

        }
        //Valores por Generales para cualquier movimiento
        doMov.setMovAmountDiscount(Constants.DEFAULT_0);
        doMov.setMovAmountPaid(Constants.DEFAULT_0);
        doMov.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
        doMov.setCreatedDateTime(dNow);
        doMov.setLastUpdateDateTime(dNow);
        double total = 
            Math.rint((doMov.getMovSubtotal() - doMov.getMovAmountDiscount() - 
                       doMov.getMovSubsidyAmount() + doMov.getMovAmountTax1() + 
                       doMov.getMovAmountTax2() + doMov.getMovAmountTax3()) * 
                      100) / 100;
        doMov.setMovTotal(total);
    }


    /**
     * Función que contruye un movimiento con los datos escenciales para mandar llamar la función encargada de la 
     * construcción e inserción de un movimieto según una Cuenta.
     * 
     * @param cuenta Cuenta a procesar
     * @param concepto Concepto a procesar    
     * @param usuario Usuario que esta realizando a operación
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica.
     */
    public static void insertMovementAccount(long cuenta, long concepto, 
                                             String usuario, 
                                             Connection conGlobal) throws SQLException {
        MovementsDO doMov = new MovementsDO();
        doMov.setAccId(cuenta);
        doMov.setConId(concepto);
        doMov.setCreatedUser(usuario);
        doMov.setLastUpdateUser(usuario);
        insertMovement(doMov, false, conGlobal);
    }

    /**
     * Función que contruye un movimiento con los datos escenciales para mandar llamar la función encargada de la 
     * construcción e inserción de un movimieto según un Folio.
     * 
     * @param folio Folio a procesar
     * @param concepto Concepto a procesar    
     * @param usuario Usuario que esta realizando a operación
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica.
     */
    public static void insertMovementFolio(long folio, long concepto, 
                                           String usuario, 
                                           Connection conGlobal) throws SQLException {
        MovementsDO doMov = new MovementsDO();
        doMov.setFolId(folio);
        doMov.setConId(concepto);
        doMov.setCreatedUser(usuario);
        doMov.setLastUpdateUser(usuario);
        insertMovement(doMov, false, conGlobal);
    }

    /**
     * Función que recibe una Lista de Movimientos construidos con los datos escenciales para el calculo del resto de 
     * ellos.
     * 
     * @param doList    Lista de Movimientos.
     */
    public static void insertMovments(List doList) {
        Connection con = null;
        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                MovementsDO doMov = new MovementsDO();
                doMov = (MovementsDO)it.next();
                insertMovement(doMov, true, con);
            }
            con.commit();
        } catch (SQLException e) {
            log.error("<<<<< ERROR : " + e.getMessage());
            try {
                con.rollback();
            } catch (SQLException f) {
                log.fatal(f.getMessage());
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error("<<<<< ERROR AL INSERTAR MOVIMIENTOS : " + 
                          e.getMessage());
            }
        }
    }

    /**
     * Función que recibe una Lista de Movimientos construidos con los datos escenciales para el calculo del resto de 
     * ellos. Recibe una Conexíon a ser utilazada en transacciones.
     * 
     * @param doList    Lista de Movimientos.
     */
    public static void insertMovments(List doList, 
                                      Connection con) throws SQLException {
        for (Iterator it = doList.iterator(); it.hasNext(); ) {
            MovementsDO doMov = new MovementsDO();
            doMov = (MovementsDO)it.next();
            insertMovement(doMov, true, con);
        }
    }

    public static void insertMovments(List doList, boolean isArmed, 
                                      Connection con, String localidad) throws SQLException {
        for (Iterator it = doList.iterator(); it.hasNext(); ) {
            MovementsDO doMov = new MovementsDO();
            doMov = (MovementsDO)it.next();
            insertMovement(doMov, isArmed, con, localidad);
        }
    }

    /**
     * Función que obtiene el monto correspondiente a un porcentaje que será cargado al movimeinto, es decir, según el
     * subtotal a pagar, se buscará la cantidad que corresponde a un Impuesto o a un Descuento.
     * 
     * @param subtotal  subtotal del movimiento
     * @param percent   porcentaje del Impuesto o  Descuento a calcular.
     * @return          regresa monto del Impuesto o Descuento calculado.
     */
    public static double getPercentAmount(double subtotal, double percent) {
        if (percent != 0) {
            percent /= 100;
            return ((double)Math.rint((subtotal * percent) * 100)) / 100;
        } else
            return 0;
    }
}
