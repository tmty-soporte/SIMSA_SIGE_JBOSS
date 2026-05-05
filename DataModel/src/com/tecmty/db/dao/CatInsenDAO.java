package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatInsenDO;
import com.tecmty.db.bean.CatInsenVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatInsenDAO extends DataAccessObject {
    private static final CatInsenDO CatInsen = new CatInsenDO();

    public CatInsenDAO() {
    }

    public static List select(CatInsenDO doFilter, CatInsenDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatInsen, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatInsenDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatInsenDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatInsen, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatInsenDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatInsenDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatInsenDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatInsen, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatInsen, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatInsenDO doNewVal, CatInsenDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    /**
     * Query que obtiene los datos de una cuenta INSEN
     */
    private static final String VO_INSEN_SQL = 
        "SELECT CI.INSE_ID, CI.ACC_ID, CI.INSE_IFE_FOLIO, CI.INSE_INSEN_FOLIO, CI.INSE_STATUS, CI.INSE_VERIFICATION_DATE, " + 
        "CI.INSE_INSCRIPTION_DATE, CI.INSE_EXPIRE_DATE, C.CLN_LNAME_1||' '||C.CLN_LNAME_2||' '||C.CLN_NAME AS CLIENTE_NAME , C.CLN_FISCAL_ADDR,CI.INSE_COMMENT " + 
        "FROM CAT_INSEN CI INNER JOIN ACCOUNTS A ON (CI.ACC_ID = A.ACC_ID) " + 
        "LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)";

    /**
     * Query que obtiene los datos de una cuenta INSEN
     */
    private static final String ACCOUNT_VO_INSEN_SQL = 
        "SELECT A.ACC_ID, C.CLN_LNAME_1||' '||C.CLN_LNAME_2||' '||C.CLN_NAME AS CLIENTE_NAME , C.CLN_FISCAL_ADDR, CI.INSE_ID, CI.ACC_ID, CI.INSE_IFE_FOLIO, CI.INSE_STATUS, CI.INSE_COMMENT, " + 
        "CI.INSE_VERIFICATION_DATE, CI.INSE_INSCRIPTION_DATE, CI.INSE_EXPIRE_DATE, CI.INSE_INSEN_FOLIO " + 
        "FROM ACCOUNTS A INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)" + 
        "LEFT JOIN CAT_INSEN CI ON (A.ACC_ID = CI.ACC_ID)";

    /**
     * Función que obtiene los atributos de una cuenta INSEN
     * 
     * @param doFilter      Filtro para buscar la cuenta INSEN
     * @param sOrder        Orden a presentar el resultado de lo busqueda
     * @return              regresa Lista con cuentas INSEN encontradas
     * @throws SQLException lanza excepción en caso de un error en la lógica
     */
    public static List getINSENVO(DataObject doFilter, 
                                  String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(VO_INSEN_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatInsenVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    /**
     * Función que construye filtro para buscar una cuenta INSEN
     * 
     * @param doFilter  filtro para contruir HashMap Filtro 
     * @return          regresa HashMap Filtro
     */
    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatInsenVO doTmp = (CatInsenVO)doFilter;
        if (doTmp.getInseId() > 0)
            hmRet.put("CI.INSE_ID", new Long(doTmp.getInseId()));
        if (doTmp.getAccId() > 0)
            hmRet.put("CI.ACC_ID", new Long(doTmp.getAccId()));
        if (doTmp.getInseIfeFolio() != null && 
            !doTmp.getInseIfeFolio().equals(""))
            hmRet.put("CI.INSE_IFE_FOLIO", 
                      new String(doTmp.getInseIfeFolio()));
        if (doTmp.getInseInsenFolio() != null && 
            !doTmp.getInseInsenFolio().equals(""))
            hmRet.put("CI.INSE_INSEN_FOLIO", 
                      new String(doTmp.getInseInsenFolio()));
        //nuevos filtros
        if (doTmp.getInseVerificationDate() != null)
            hmRet.put("CI.INSE_VERIFICATION_DATE", 
                      (doTmp.getInseVerificationDate()));
        if (doTmp.getInseExpireDate() != null)
            hmRet.put("CI.INSE_EXPIRE_DATE", (doTmp.getInseExpireDate()));
        if (doTmp.getInseInscriptionDate() != null)
            hmRet.put("CI.INSE_INSCRIPTION_DATE", 
                      (doTmp.getInseInscriptionDate()));


        return hmRet;
    }

    /**
     * Funcion que busca una cuenta INSEN
     * Construye las clausulas "where" segun los atributos que contenga el filtro
     * 
     * @param voFilter filtro para buscar la cuenta INSEN
     * @param sOrder Orden a presentar el resultado de lo busqueda
     * @return regresa Lista con cuentas INSEN encontradas
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public static List selectINSENVO(CatInsenVO voFilter, 
                                     String sOrder) throws SCAException {
        String sSQL = VO_INSEN_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        String sTmp = "";
        long lTmp;
        String sWhereAnd = "WHERE ";
        lTmp = voFilter.getInseId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "ci.inse_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "ci.acc_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getInseIfeFolio();
        if (sTmp != null) {
            sSQL += sWhereAnd + "ci.inse_ife_folio = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getInseInsenFolio();
        if (sTmp != null) {
            sSQL += sWhereAnd + "ci.inse_insen_folio = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getBuscaActualizado();
        Date dNow = new Date();
        if (sTmp.equals("S")) {
            sSQL += sWhereAnd + "ci.inse_expire_date > ? ";
            lFilter.add(dNow);
            sWhereAnd = "AND ";

        }
        if (sTmp.equals("N")) {
            sSQL += sWhereAnd + "ci.inse_expire_date <= ? ";
            lFilter.add(dNow);
            sWhereAnd = "AND ";

        }
        if (sOrder != null) {
            sSQL += "order by " + sOrder;
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(CatInsenVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    /**
     * Función que obtiene los atributos de una cuenta INSEN
     * 
     * @param voFilter      filtro para buscar la cuenta INSEN
     * @return              regresa objeto con al cuenta INSEN
     * @throws SQLException lanza excepción en caso de un error en la lógica
     */
    public static CatInsenVO getInsenCuentaVO(CatInsenVO voFilter) throws SQLException {
        CatInsenVO voRet = null;
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        List lTmp = 
            select(ACCOUNT_VO_INSEN_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (CatInsenVO)CatInsenVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    /**
     * Función que construye filtro para buscar una cuenta INSEN
     * 
     * @param voFilter  filtro para contruir HashMap Filtro 
     * @return          regresa HashMap Filtro
     */
    private static HashMap do2hmFilterCuenta(CatInsenVO voFilter) {
        HashMap hmRet = new HashMap();
        CatInsenVO doTmp = voFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("A.ACC_ID", new Long(doTmp.getAccId()));
        return hmRet;
    }

    /**
     * Query que obtiene el INSE_ID de una cuenta INSEN
     */
    private static final String GET_INSEN_ID = 
        "SELECT INSE_ID FROM CAT_INSEN " + "WHERE ACC_ID = ?";

    /**
     * Función que regresa el INSE_ID de una cuenta INSEN
     * 
     * @param cuenta        numero de cuenta a ser consultada
     * @return              regresa numero INSE_ID
     * @throws SQLException lanza excepción en caso de un error en la lógica
     */
    public static long getInseId(String cuenta) throws SQLException {
        long lRet = 0;
        List lParams = new ArrayList();
        lParams.add(cuenta);
        for (Iterator i = 
             select(GET_INSEN_ID, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet = (((Double)((HashMap)i.next()).get("INSE_ID")).longValue());
        return lRet;
    }

    /**
     * Query que obtiene la deuda total de una cuenta
     */
    private static final String GET_TOTAL_DUE = 
        "SELECT TD.ACC_ID, TD.CURRENT_DUE_PERIOD, TD.TOTAL_AMOUNT1_CURR_PERIOD AS SUBTOTAL, " + 
        "       TD.TOTAL_AMOUNT1_TAX_CURR_PERIOD AS TAXES " + 
        "FROM TOTAL_DUE TD   " + "WHERE TD.ACC_ID = ? ";

    /**
     * Función que valida la creación de una cuenta INSEN, o la renovación del subsidio
     * 
     * @param cuenta        número de cuenta a ser consultada
     * @return              regresa true si es válida o false si es inválida
     * @throws SQLException lanza una excepcion en caso de un error en la lógica
     */
    public static boolean validateNewUserInsen(String cuenta) throws SQLException {
        boolean cuentaValida = true, userInsen = false;
        List lParams = new ArrayList();
        lParams.add(cuenta); /*
        CatInsenDO doInsen = new CatInsenDO();
        doInsen.setAccId(Long.parseLong(cuenta));
        for(Iterator it = select(doInsen,(CatInsenDO)null,null).iterator(); it.hasNext();){
            userInsen = true;
            it.next();
        }*/
        for (Iterator it = 
             DataAccessObject.select(GET_TOTAL_DUE, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             !userInsen && it.hasNext(); ) {
            double subtotal = 0, taxes = 0;
            HashMap hmTmp = (HashMap)it.next();
            subtotal = ((Double)hmTmp.get("SUBTOTAL")).doubleValue();
            taxes = ((Double)hmTmp.get("TAXES")).doubleValue();
            if ((subtotal + taxes) > 0)
                cuentaValida = false;
        }
        return cuentaValida;
    }

    private static final String GET_VALIDACION_FOLIO_INSEN = 
        "SELECT ACC_ID FROM CAT_INSEN WHERE INSE_INSEN_FOLIO = ? AND INSE_STATUS = ? ";

    public static long getValidacionFolioInsen(String folioInsen) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(new String(folioInsen));
        lParams.add(new String(Constants.ACTIV));

        lTmp = 
DataAccessObject.select(GET_VALIDACION_FOLIO_INSEN, lParams, null, 
                        new ConnectorVO());

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("ACC_ID")).longValue();
        } else
            return 0;
    }
}
