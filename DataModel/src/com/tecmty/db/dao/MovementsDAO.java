package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class MovementsDAO extends DataAccessObject {
    private static final MovementsDO Movements = new MovementsDO();

    public MovementsDAO() {
    }

    public static List select(MovementsDO doFilter, MovementsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Movements, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(MovementsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(MovementsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Movements, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Movements, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(MovementsDO doNewVal, MovementsDO doFilter, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO(localidad));
    }
    private static final String SQL_GET_MOVEMENT_ID = 
        "SELECT SEQ_MOVEMENTS.NEXTVAL MOV_ID FROM DUAL";

    public static long getMovementID() throws SQLException {
        return ((Double)((HashMap)select(SQL_GET_MOVEMENT_ID, null, 
                                         new ConnectorVO()).get(0)).get("MOV_ID")).longValue();
    }
    private static final String SQL_GET_INSPECTION_ID = 
        "SELECT SEQ_INSPECTIONS.NEXTVAL INS_ID FROM DUAL";

    public static long getInspectionID() throws SQLException {
        return ((Double)((HashMap)select(SQL_GET_INSPECTION_ID, null, 
                                         new ConnectorVO()).get(0)).get("INS_ID")).longValue();
    }


    private static final String GET_CCC_PRICE = 
        "SELECT A.RTE_ID, CCP.CCP_PRICE, CC.CON_ID, CCP.CON_ID FROM ACCOUNTS A  " + 
        "INNER JOIN (SELECT RTE_ID,CCP_PRICE,CON_ID FROM CAT_CONCEPT_PRICE )CCP ON (A.RTE_ID=CCP.RTE_ID) " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = CCP.CON_ID) " + 
        "WHERE ACC_ID = ? AND CON_ID = ? ";

    /**Funcion encargada de cargarle a la cuenta un cargo por concepto de certificado de no adeudo
     * @param accId es la cuenta necesaria para cargarle el concepto
     * @return
     * @throws SQLException si la cuenta viene incorrecta se manda una exepcion
     */
    public static double getPrice(long accId, long conId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new Long(conId));
        List lTmp = 
            DataAccessObject.select(GET_CCC_PRICE, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CCP_PRICE")).doubleValue();
        } else
            return 0;
    }

    private static final String GET_CON_ID =
        //"SELECT CONG_ID FROM CAT_CONCEPTS WHERE CON_DESCRIPTION = ? ";
        "SELECT CON_ID FROM CAT_CONCEPTS WHERE CON_DESCRIPTION = ? ";

    /** Es la funcion en la cual en la tabla de movements se le carga el concepto que se realizo
     * @param conDescription es la descripcion requerida para saber el id del concepto
     * @return el con_id requerido
     * @throws SQLException si la descripcion es incorrecta manda una exepcion
     */
    public static long getConId(String conDescription) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(conDescription));
        List lTmp = 
            DataAccessObject.select(GET_CON_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CON_ID")).longValue();
        } else
            return 0;
    }

    private static final String GET_TAX =
        //"SELECT CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3 " + 
        //"FROM CAT_CONCEPT_PRICE WHERE CON_ID = ?";
        "SELECT CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3 " + 
        "FROM CAT_CONCEPT_PRICE WHERE CON_ID = ? AND RTE_ID = ? ";

    /**Funcion requerida para cargarle a la cuenta el impuesto por concepto de certificado de no adeudo
     * @param conId requeido para saber que es por concepto de cna
     * @return una lista con el impuesto requerido
     * @throws SQLException si el concepto viene incorrecto se manda una exepcion
     */
    public static List getTax(long conId, long rteId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(conId));
        lParams.add(new Long(rteId));
        List lTmp = 
            DataAccessObject.select(GET_TAX, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }

    private static final String GET_CCC_PERIOD_CNA = 
        "SELECT A.ACC_ID,L.LOT_ID,L.SUB_ID,L.SEC_ID,CP.CCC_PERIOD,CP.SEC_ID,CP.SUB_ID FROM ACCOUNTS A " + 
        "INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID) " + 
        "INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD FROM CURRENT_PERIOD )CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID) " + 
        "WHERE ACC_ID = ?";

    /**Funcion que se encarga de obtener el periodo comercial de una cuenta en base a:
     * Dependiendo de la cuenta busco a que lote pertenece para despues saber a que sector y subsistema
     * corresponde para obtener dicho periodo.
     * @param accId la cuenta necesaria para obtener su periodo comercial
     * @return una cadena con el periodo comercial correspondiente
     * @throws SQLException
     */
    public static String getPERIODCNA(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_CCC_PERIOD_CNA, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CCC_PERIOD");
        } else
            return null;
    }

    private static final String GET_PERCENT_TAX1 = 
        "SELECT CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3 " + 
        "FROM CAT_CONCEPT_PRICE WHERE CON_ID = ?";

    public static List getPercentTax1(long conId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(conId));
        List lTmp = 
            DataAccessObject.select(GET_PERCENT_TAX1, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }


    private static final String GET_CONCEPTO =
        /*"SELECT CC.CON_DESCRIPTION,CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3 "+
	"FROM CAT_CONCEPT_PRICE CCP "+
	"INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID=CCP.CON_ID) "+
	"WHERE CC.CON_ID = ? ";*/
        "SELECT CCP.CON_ID,CCP.RTE_ID,CCP.RAN_ID,CC.CON_DESCRIPTION,CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3 " + 
        "FROM CAT_CONCEPT_PRICE CCP " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID=CCP.CON_ID) " + 
        "INNER JOIN ACCOUNTS A ON (A.RTE_ID=CCP.RTE_ID OR CCP.RTE_ID = (SELECT RTE_ID FROM CAT_RATES WHERE RTE_DESCRIPTION = 'UNICA')) " + 
        "WHERE CC.CON_ID = ? AND  RAN_ID = ? AND A.ACC_ID = ? ";

    /** Funcion encargada de obtener el concepto solicitado
     * @param congId es el id del concepto mediante el cual se obtiene su descripcion
     * @return regresa el concepto
     * @throws SQLException si el id del concepto es incorrecto, manda una exepcions
     */
    public static String getConcepto(long congId, long ranId, 
                                     long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(congId));
        lParams.add(new Long(ranId));
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_CONCEPTO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CON_DESCRIPTION");
        } else
            return null;
    }

    ///--->
    private static final String GET_CONCEPTO_CLIENTE = 
        "SELECT DISTINCT CCP.CON_ID,CCP.RTE_ID,CCP.RAN_ID,CC.CON_DESCRIPTION,CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3 " + 
        "FROM CAT_CONCEPT_PRICE CCP " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID=CCP.CON_ID) " + 
        "WHERE CC.CON_ID = ? AND  RAN_ID = ? ";

    /** Funcion encargada de obtener el concepto solicitado
     * @param congId es el id del concepto mediante el cual se obtiene su descripcion
     * @return regresa el concepto
     * @throws SQLException si el id del concepto es incorrecto, manda una exepcions
     */
    public static String getConceptoCliente(long congId, 
                                            long ranId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(congId));
        lParams.add(new Long(ranId));
        List lTmp = 
            DataAccessObject.select(GET_CONCEPTO_CLIENTE, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CON_DESCRIPTION");
        } else
            return null;
    }
    /////


    private static final String SIGUIENTE_FECHA = 
        "select TO_CHAR(ADD_MONTHS(to_date(?,'DD/MM/YYYY'),?),'DD/MM/YYYY') MES_SIGUIENTE_FECHA from dual";

    public static String getFechaSiguiente(String fecha, 
                                           long mes) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(fecha));
        lParams.add(new Long(mes));
        List lTmp = 
            DataAccessObject.select(SIGUIENTE_FECHA, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("MES_SIGUIENTE_FECHA");
        } else
            return null;
    }

    private static final String SIGUIENTE_FECHA_OTROS_CARGOS = 
        "select TO_CHAR(ADD_MONTHS(sysdate,?),'DD/MM/YYYY') MES_SIGUIENTE_FECHA from dual ";

    public static String getFechaSiguienteOtrosCargos(long mes) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(mes));
        List lTmp = 
            DataAccessObject.select(SIGUIENTE_FECHA_OTROS_CARGOS, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("MES_SIGUIENTE_FECHA");
        } else
            return null;
    }


    private static final String SIGUIENTE_PERIODO = 
        "select TO_CHAR(ADD_MONTHS(to_date(?,'YYYYMM'),?),'YYYYMM') MES_SIGUIENTE_PERIODO from dual";

    public static String getPeriodoSiguiente(String fecha, 
                                             long mes) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(fecha));
        lParams.add(new Long(mes));
        List lTmp = 
            DataAccessObject.select(SIGUIENTE_PERIODO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("MES_SIGUIENTE_PERIODO");
        } else
            return null;
    }

    private static final String PRIMER_PERIODO_OTROS_CARGOS = 
        "SELECT A.ACC_ID,L.LOT_ID,L.SUB_ID,L.SEC_ID,NP.CCC_PERIOD_NXT,NP.SEC_ID,NP.SUB_ID FROM ACCOUNTS A " + 
        "INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID) " + 
        "INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD_NXT FROM NEXT_PERIOD )NP ON (NP.SUB_ID = L.SUB_ID AND NP.SEC_ID = L.SEC_ID) " + 
        "WHERE ACC_ID = ? ";

    public static String getPrimerPeriodoOtrosCargos(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(PRIMER_PERIODO_OTROS_CARGOS, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CCC_PERIOD_NXT");
        } else
            return null;
    }
    private static final String ACTUAL_PERIODO_CUENTA = 
        "SELECT A.ACC_ID,L.LOT_ID,L.SUB_ID,L.SEC_ID,CP.CCC_PERIOD,CP.SEC_ID,CP.SUB_ID FROM ACCOUNTS A\n" + 
        "INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID)\n" + 
        "INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD FROM CURRENT_PERIOD )CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID)\n" + 
        "WHERE ACC_ID = ? ";
        
    private static final String ACTUAL_PERIODO_CLIENTE = 
        "SELECT A.ACC_ID,L.LOT_ID,L.SUB_ID,L.SEC_ID,CP.CCC_PERIOD,CP.SEC_ID,CP.SUB_ID FROM ACCOUNTS A \n" + 
        "INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID) \n" + 
        "INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD FROM CURRENT_PERIOD )CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID) \n" + 
        "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)\n" + 
        "WHERE C.CLN_ID = ? ";

    public static String getActualPeriodoOtrosCargos(long accId, String tipo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        String sSQL = "";
        if(tipo.equals("cuenta")){
            sSQL = ACTUAL_PERIODO_CUENTA;
        }else{
            sSQL = ACTUAL_PERIODO_CLIENTE;
        }
        List lTmp = 
            DataAccessObject.select(sSQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CCC_PERIOD");
        } else
            return null;
    }

    private static final String DISC_ID = 
        "SELECT DISC_ID, DISC_DESCRIPTION FROM CAT_DISCOUNTS WHERE DISC_DESCRIPTION = ? ";

    /** Funcion que regresa el id de la descripcion 
     * @param descripcion la cadena mediante el cuals se obtiene su id
     * @return el id de la descripcion
     * @throws SQLException si la descripcion es incorrecta manda una exepcion
     */
    public static long getDiscId(String descripcion) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(descripcion));
        List lTmp = 
            DataAccessObject.select(DISC_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("DISC_ID")).longValue();
        } else
            return 0;
    }

    private static final String GET_CONG_MODULE = 
        "SELECT CC.CON_ID, CC.CONG_ID, CCG.CONG_DESCRIPTION,CCG.CONG_MODULE FROM CAT_CONCEPTS CC " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CCG ON (CC.CONG_ID = CCG.CONG_ID) " + 
        "WHERE CC.CON_ID = ? ";

    /** Funcion que regresa el modulo correspondiente, con el fin de que no se le pueda asignar
     * cualquier concepto en otros cargos y/o disposistivos ahorradores
     * @param conId necesario para verificar el concepto
     * @return
     * @throws SQLException si el con id es incorrecto manda una exepcion
     */
    public static long getCongModule(long conId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(conId));
        List lTmp = 
            DataAccessObject.select(GET_CONG_MODULE, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CONG_MODULE")).longValue();
        } else
            return 0;
    }
    ////-->
    private static final String GET_RAN_ID = 
        "SELECT RAN_ID FROM CAT_RANGES WHERE RAN_DESCRIPTION = ? ";

    /** Funcion que regresa el modulo correspondiente, con el fin de que no se le pueda asignar
     * cualquier concepto en otros cargos y/o disposistivos ahorradores
     * @param ranDescription necesario para verificar el concepto
     * @return
     * @throws SQLException si el con id es incorrecto manda una exepcion
     */
    public static long getRanId(String ranDescription) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(ranDescription));
        List lTmp = 
            DataAccessObject.select(GET_RAN_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("RAN_ID")).longValue();
        } else
            return 0;
    }

    private static final String GET_RTE_ID = 
        "SELECT RTE_ID FROM CAT_RATES WHERE RTE_DESCRIPTION = ? ";

    /** Funcion que regresa el modulo correspondiente, con el fin de que no se le pueda asignar
     * cualquier concepto en otros cargos y/o disposistivos ahorradores
     * @param rteDescription necesario para verificar el concepto
     * @return
     * @throws SQLException si el con id es incorrecto manda una exepcion
     */
    public static long getRteId(String rteDescription) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(rteDescription));
        List lTmp = 
            DataAccessObject.select(GET_RTE_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("RTE_ID")).longValue();
        } else
            return 0;
    }
    /////


    private static final String GET_CCC_NEXT_PERIOD_CNA = 
        "SELECT A.ACC_ID,L.LOT_ID,L.SUB_ID,L.SEC_ID,NP.CCC_PERIOD_NXT,NP.SEC_ID,NP.SUB_ID FROM ACCOUNTS A " + 
        "INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID) " + 
        "INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD_NXT FROM NEXT_PERIOD )NP ON (NP.SUB_ID = L.SUB_ID AND NP.SEC_ID = L.SEC_ID) " + 
        "WHERE ACC_ID = ? ";

    /**Funcion que se encarga de obtener el periodo comercial de una cuenta en base a:
     * Dependiendo de la cuenta busco a que lote pertenece para despues saber a que sector y subsistema
     * corresponde para obtener dicho periodo.
     * @param accId la cuenta necesaria para obtener su periodo comercial
     * @return una cadena con el periodo comercial correspondiente
     * @throws SQLException
     */
    public static String getNextPeriod(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_CCC_NEXT_PERIOD_CNA, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CCC_PERIOD_NXT");
        } else
            return null;
    }


    /**
     * autor: Daniel Gonzalez
     * Con este query GET_CONCEPTOSVALIDOS traemos los concepto que se encuentran
     * los diferentes grupos como Producto Ahorrador, Otros Cargos Ventanillas y
     * Otros Cargos.
     */
    private static final String GET_CONCEPTOSVALIDOS = 
        " SELECT * FROM CAT_CONCEPTS CC " + 
        " INNER JOIN CAT_CONCEPTS_GROUPS CCG ON(CCG.CONG_ID = CC.CONG_ID) " + 
        " WHERE (CC.CONG_ID = ? OR CC.CONG_ID = ? OR CC.CONG_ID = ? ) " + 
        " AND CC.CON_STATUS = ? ORDER BY CON_DESCRIPTION";


    public static List getConceptos() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.CONG_PRODUCTO_AHORRADOR));
        lParams.add(new Long(Constants.CONG_OTROS_CARGOS_VENTANILLA));
        lParams.add(new Long(Constants.CONG_OTROS_CARGOS));
        lParams.add(Constants.ACTIV);
        List lTmp = 
            DataAccessObject.select(GET_CONCEPTOSVALIDOS, lParams, null, 
                                    new ConnectorVO());
        //CatConceptsDO dotmp = new CatConceptsDO();
        //dotmp.setConId(-1);
        //dotmp.setConDescription("");
        //lTmp.add(0,dotmp);        
        for (Iterator iterator = lTmp.iterator(); iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("CON_ID")).longValue()), 
                              (String)hmTmp.get("CON_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        lRet.add(0, new ComboBean("-1", ""));
        return lRet;
    }


    /**
     * Autor: Daniel Gonzalez
     * Con este query GET_CARGOS traemos los cargos o movimientos según el concepto y la fecha de generacion del cargo
     * estos movimientos los traemos de la tabla de MOVEMENTS
     */
    private static final String GET_CARGOS = 
        "      select MOV_ID, FOL_ID, ACC_ID,  MOV_TOTAL, MOVS_ID, MOVS_DESCRIPTION, MOV_DATE, CON_ID,    " + 
        "         CON_DESCRIPTION from( " + 
        "        SELECT M.MOV_ID, M.FOL_ID, M.ACC_ID,  M.MOV_TOTAL, M.MOVS_ID,CMS.MOVS_DESCRIPTION, M.MOV_DATE,M.CON_ID,    " + 
        "        CC.CON_DESCRIPTION FROM MOVEMENTS M       " + 
        "        INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = M.CON_ID)       " + 
        "        INNER JOIN CAT_MOV_STATUS CMS ON (CMS.MOVS_ID = M.MOVS_ID)    " + 
        "        WHERE TRUNC (M.MOV_DATE) >=  (TO_DATE(  ? ,'DD/MM/YYYY'))   " + 
        "        AND TRUNC (M.MOV_DATE) <=  (TO_DATE( ? ,'DD/MM/YYYY'))    " + 
        "        AND (M.MOVS_ID = ?  OR  M.MOVS_ID = ?  OR M.MOVS_ID = ? OR M.MOVS_ID = ? )  " + 
        "        AND (CC.CONG_ID = ? OR CC.CONG_ID = ? OR CC.CONG_ID = ? )  ";

    public static List getCargos(long conId, String fechaInicial, 
                                 String fechaFinal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sql = GET_CARGOS;
        lParams.add(new String(fechaInicial));
        lParams.add(new String(fechaFinal));
        lParams.add(new Long(Constants.STATUS_PAGADO));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_SAL_PEND_FUTURO));
        lParams.add(new Long(Constants.CONG_PRODUCTO_AHORRADOR));
        lParams.add(new Long(Constants.CONG_OTROS_CARGOS_VENTANILLA));
        lParams.add(new Long(Constants.CONG_OTROS_CARGOS));
      //  
        if (conId != -1) {
            sql += " AND M.CON_ID = ? ";
            lParams.add(new Long(conId));
        }

        sql += 
" order by M.ACC_ID) where ROWNUM <= (SELECT value from general_parameters where name='MAX_NUM_REGS') ";
        for (Iterator it = 
             DataAccessObject.select(sql, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add(MovementsVO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }
    private static final String PRIMER_PERIODO_OC_CUENTA = 
        "SELECT A.ACC_ID,L.LOT_ID,L.SUB_ID,L.SEC_ID,NP.CCC_PERIOD_NXT,NP.SEC_ID,NP.SUB_ID FROM ACCOUNTS A " + 
        "INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID) " + 
        "INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD_NXT FROM NEXT_PERIOD )NP ON (NP.SUB_ID = L.SUB_ID AND NP.SEC_ID = L.SEC_ID) " + 
        "WHERE ACC_ID = ? ";
        
    private static final String PRIMER_PERIODO_OC_CLIENTE= 
        "SELECT A.ACC_ID,L.LOT_ID,L.SUB_ID,L.SEC_ID,NP.CCC_PERIOD_NXT,NP.SEC_ID,NP.SUB_ID,C.CLN_ID\n" + 
        "FROM ACCOUNTS A \n" + 
        "INNER JOIN (SELECT LOT_ID,SUB_ID,SEC_ID FROM LOTS )L ON (A.LOT_ID=L.LOT_ID) \n" + 
        "INNER JOIN (SELECT SEC_ID,SUB_ID,CCC_PERIOD_NXT FROM NEXT_PERIOD )NP ON (NP.SUB_ID = L.SUB_ID AND NP.SEC_ID = L.SEC_ID) \n" + 
        "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)\n" + 
        "WHERE C.CLN_ID = ? ";

    public static String getSiguientePeriodoOCCuenta(long accId, String tipo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        String sSQL = "";
        if(tipo.equals("cuenta")){
            sSQL = PRIMER_PERIODO_OC_CUENTA;
        }else{
            sSQL = PRIMER_PERIODO_OC_CLIENTE;
        }
        List lTmp = 
            DataAccessObject.select(sSQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CCC_PERIOD_NXT");
        } else
            return null;
    }
    
    
}
