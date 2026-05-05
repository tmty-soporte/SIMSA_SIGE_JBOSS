package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CashDeskDO;
import com.tecmty.db.bean.CashDeskVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CashDeskDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(CashDeskDAO.class);
    private static final CashDeskDO CashDesk = new CashDeskDO();

    public CashDeskDAO() {
    }

    public static List select(CashDeskDO doFilter, CashDeskDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(CashDesk, doFilter, doOrder, conGlobal, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(CashDeskDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CashDeskDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(CashDesk, doFilter, sOrder, conGlobal, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(CashDeskDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CashDeskDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, conVO);
    }

    public static int delete(CashDeskDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return delete(CashDesk, doFilter, conGlobal, conVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return deleteMany(CashDesk, doFilter, conGlobal, conVO);
    }

    public static int update(CashDeskDO doNewVal, CashDeskDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, conVO);
    }
    private static final String USUARIODESCRIPTIONSQL = 
        "SELECT CD.CDSK_ID,CD.USER_ID,CU.USER_ID,CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME AS USUARIO " + 
        "FROM CASH_DESK CD " + 
        "INNER JOIN CAT_USERS CU ON (CD.USER_ID = CU.USER_ID) ";

    public static List getUsuario(DataObject doFilter, 
                                  String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(USUARIODESCRIPTIONSQL, hmFilter, sOrder, null, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(CashDeskVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    /////////////////
    private static final String USUARIODESCRIPTIONSQL2 = 
        "SELECT CD.CDSK_ID,CD.USER_ID,CU.USER_ID,CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME AS USUARIO  " + 
        "FROM CASH_DESK CD  " + 
        "INNER JOIN CAT_USERS CU ON (CD.USER_ID = CU.USER_ID) " + 
        "WHERE CU.STATUS='" + Constants.ACTIVO + "' ORDER BY USUARIO ";

    public static List getUsuario2(DataObject doFilter, 
                                   String sOrder) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(USUARIODESCRIPTIONSQL2, null, null, null, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(CashDeskVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }


    /////////////////

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CashDeskDO doTmp = (CashDeskDO)doFilter;
        if (doTmp.getCdskId() > 0)
            hmRet.put("cd.cdsk_id", new Long(doTmp.getCdskId()));
        if (doTmp.getUserId() != null && !doTmp.getUserId().equals(""))
            hmRet.put("cd.user_id", new String(doTmp.getUserId()));
        return hmRet;
    }
    
    private static final String GET_USER_TO_CASH_DESK =
    "select CU.USER_ID, CU.USER_ID,CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME AS USUARIO \n" + 
    "from cat_users cu\n" + 
    "where status = 'A' and app_status = 'A'\n" + 
    "and dept_id in (?,?,?)\n" + 
    "AND cu.user_id not in\n" + 
    "(select user_id from cash_desk)\n" +
    " order by CU.user_id";
    
    public static List getUsuariosToCashDesk() throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add( new Long( Constants.DEPT_FACTURACION ) );
        lParams.add( new Long( Constants.DEPT_COBRANZA ) );
        lParams.add( new Long( Constants.DEPT_SISTEMAS ) );
        for (Iterator iterator = 
             DataAccessObject.select(GET_USER_TO_CASH_DESK, lParams, null, conVO).iterator(); iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("USUARIO"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static String USUARIOSNAMESQL = 
        "SELECT CD.USER_ID, CU.USER_ID,CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME AS USUARIO " + 
        "FROM CASH_DESK CD " + 
        "INNER JOIN CAT_USERS CU ON (CD.USER_ID = CU.USER_ID) " + 
        "WHERE CU.STATUS = 'A' AND CU.APP_STATUS = 'A'";

    public static List getUsuariosName() throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator iterator = 
             DataAccessObject.select(USUARIOSNAMESQL, null, "USUARIO", null, 
                                     conVO).iterator(); iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("USUARIO"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static String CORTEPARCIAL_POR_REVISAR = 
        "SELECT PCDB.PCDSKB_ID, U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || NAME AS USUARIO " + 
        "FROM PARTIAL_CASH_DESK_BALANCE PCDB " + 
        "INNER JOIN CASH_DESK CD ON (CD.CDSK_ID = PCDB.CDSK_ID) " + 
        "INNER JOIN CAT_USERS U ON (CD.USER_ID = U.USER_ID) " + 
        "WHERE PCDB.PCDSKB_STATUS = ? ";

    public static List getCajeraCorteParcialPorRevisar(long paylocId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_REVISAR);
        String sSQL = CORTEPARCIAL_POR_REVISAR;
        //La entrega parcial caga general solo ve entregas de su sucursal
        //if(paylocId != Constants.PAYMENTLOC_ID_CAJERA_GENERAL){
        sSQL += " AND PCDB.PAYMENT_LOC_ID = ?";
        lParams.add(new Long(paylocId));
        //}
        ComboBean cb = new ComboBean("", "");
        lRet.add(cb);
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, conVO).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            ComboBean cbTmp = 
                new ComboBean(String.valueOf(((Double)hmTmp.get("PCDSKB_ID")).longValue()), 
                              (String)hmTmp.get("USUARIO"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE ME BUSCA LOS CORTES FILTRADOS POR STATUS QUE EXISTEN EN ESTE MOMENTO
     */
    private static String CORTEGENERAL_POR_REVISAR = 
        "SELECT A.HCDSK_ID,  U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || NAME AS USUARIO " + 
        "FROM HIS_CASH_DESK A " + 
        "INNER JOIN CASH_DESK CD ON (CD.CDSK_ID = A.CDSK_ID)   " + 
        "INNER JOIN CAT_USERS U ON (CD.USER_ID = U.USER_ID) WHERE " + 
        "A.HCDSK_STATUS = ? AND PAYMENT_LOC_ID = ?";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE ME REGRESA LAS CAJAS QUE TIENEN CORTES EN DETERMINADO STATUS
     * @param status HCDSK_STATUS QUE SE USA COMO FILTRO
     * @return
     * @throws SQLException
     */
    public static List getCajeraCorteGeneralPorRevisar(String status, 
                                                       long paymentlocid) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(status);
        lParams.add(new Long(paymentlocid));
        ComboBean cb = new ComboBean("", "");
        lRet.add(cb);
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator it = 
             DataAccessObject.select(CORTEGENERAL_POR_REVISAR, lParams, null, 
                                     conVO).iterator(); it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            ComboBean cbTmp = 
                new ComboBean(String.valueOf(((Double)hmTmp.get("HCDSK_ID")).longValue()), 
                              (String)hmTmp.get("USUARIO"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static String VALIDA_CORTEPARCIAL_POR_REVISAR = 
        "SELECT CDSK_ID " + "FROM PARTIAL_CASH_DESK_BALANCE " + 
        " WHERE CDSK_ID = ?" + 
        "   AND PCDSKB_DATE = (SELECT MAX (PCDSKB_DATE) FROM PARTIAL_CASH_DESK_BALANCE WHERE CDSK_ID = ?) " + 
        "   AND PCDSKB_STATUS = ? ";

    public static boolean ValidaRealizarCorteParcial(long caja) throws SQLException {
        boolean bRet = true;
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        lParams.add(Constants.POR_REVISAR);
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator it = 
             DataAccessObject.select(VALIDA_CORTEPARCIAL_POR_REVISAR, lParams, 
                                     null, conVO).iterator(); it.hasNext(); ) {
            it.next();
            bRet = false;
        }
        return bRet;
    }

}
