package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisDefermentDO;
import com.tecmty.db.bean.HisDefermentVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class HisDefermentDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(HisDefermentDAO.class);
    private static final HisDefermentDO Deferment = new HisDefermentDO();

    public HisDefermentDAO() {
    }

    public static List select(HisDefermentDO doFilter, HisDefermentDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(Deferment, doFilter, doOrder, conGlobal, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(HisDefermentDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(HisDefermentDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(Deferment, doFilter, sOrder, conGlobal, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(HisDefermentDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisDefermentDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, conVO);
    }

    public static int delete(HisDefermentDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return delete(Deferment, doFilter, conGlobal, conVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return deleteMany(Deferment, doFilter, conGlobal, conVO);
    }

    public static int update(HisDefermentDO doNewVal, HisDefermentDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, conVO);
    }
    
    /*
    private static final String GET_DAT_4APLAZA =
        "SELECT  TD.ACC_ID, TD.LAST_DUE_PERIOD HDEF_PERIOD, TD.TOTAL_AMOUNT1_LAST_PERIOD + TD.TOTAL_AMOUNT1_TAX_LAST_PERIOD HREF_AMOUNT, " + 
        "        L.SUB_ID, L.SEC_ID, CCC.CCC_DUE_DATE HDEF_DUE_DATE  " + 
        "FROM TOTAL_DUE TD, ACCOUNTS A, LOTS L, CAT_COMMERCIAL_CALENDAR CCC " + 
        "WHERE 1=1 " + 
        "AND A.ACC_ID = TD.ACC_ID " + 
        "AND L.LOT_ID = A.LOT_ID " + 
        "AND CCC.SUB_ID = L.SUB_ID " + 
        "AND CCC.SEC_ID = L.SEC_ID " + 
        "AND CCC.CCC_PERIOD = TD.LAST_DUE_PERIOD " + 
        "AND TD.ACC_ID = ? ";
    */
        
    private static final String GET_DAT_4APLAZA =
    "SELECT  TD.ACC_ID, TD.LAST_DUE_PERIOD HDEF_PERIOD, " + 
    "        CASE WHEN (TRUNC(SYSDATE) - CCC.CCC_DUE_DATE) <= 0 THEN 'FALSE' ELSE 'TRUE' END VENCIDO, CCC.CCC_DUE_DATE HDEF_DUE_DATE, " + 
    "        ( SELECT COUNT(ACC_ID) CORTES FROM WORK_ORDER WO WHERE 1=1 AND WO.ACC_ID = ?  " + 
    "                    AND WO.WO_STATUS = ? AND WO.WO_TYPE = ?) NUM_CORTES, " + 
    "        TD.TOTAL_AMOUNT1_LAST_PERIOD + TD.TOTAL_AMOUNT1_TAX_LAST_PERIOD HDEF_AMOUNT, " + 
    "        (   SELECT COUNT(HD.ACC_ID) FROM HIS_DEFERMENT HD WHERE HD.ACC_ID = ? AND HDEF_STATUS = ?  " + 
    "            AND CREATED_DATETIME BETWEEN TRUNC(ADD_MONTHS(SYSDATE, - (12*(SELECT GP.VALUE FROM GENERAL_PARAMETERS GP WHERE  " + 
    "            GP.NAME = ?))  )) AND TRUNC(SYSDATE)) HDEF_ULT_ANO, " + 
    "        (SELECT COUNT(M.ACC_ID) FROM MOVEMENTS M WHERE M.ACC_ID = ? AND M.HDEF_ID IS NOT NULL AND M.MOVS_ID IN (?,?) " + 
    "        AND M.MOV_APPLY_PERIOD <= (SELECT TD2.LAST_DUE_PERIOD FROM TOTAL_DUE TD2 WHERE ACC_ID = ?)) NUM_MOVS_APLAZA, " + 
    "        (SELECT TO_NUMBER(GP.VALUE) FROM GENERAL_PARAMETERS GP WHERE GP.NAME = ?) HDEF_NUM_PERMITIDO, " + 
    "        (SELECT TO_NUMBER(GP.VALUE) FROM GENERAL_PARAMETERS GP WHERE GP.NAME = ?) HDEF_MONTO_MIN, " + 
    "        (SELECT TO_NUMBER(GP.VALUE) FROM GENERAL_PARAMETERS GP WHERE GP.NAME = ?) HDEF_MONTO_MAX, " + 
    "        (SELECT TO_NUMBER(GP.VALUE) FROM GENERAL_PARAMETERS GP WHERE GP.NAME = ?) HDEF_DIAS_MAX, " +
    "        CCC.CCC_DUE_DATE + (SELECT TO_NUMBER(GP.VALUE) FROM GENERAL_PARAMETERS GP WHERE GP.NAME = ?) DIA_MAX_APLAZA " + 
    "FROM TOTAL_DUE TD, ACCOUNTS A, LOTS L, CAT_COMMERCIAL_CALENDAR CCC " + 
    "WHERE 1=1 " + 
    "AND A.ACC_ID = TD.ACC_ID " + 
    "AND L.LOT_ID = A.LOT_ID " + 
    "AND CCC.SUB_ID = L.SUB_ID " + 
    "AND CCC.SEC_ID = L.SEC_ID " + 
    "AND CCC.CCC_PERIOD = TD.LAST_DUE_PERIOD " + 
    "AND TD.ACC_ID = ?"; 
        
    public static HisDefermentVO getDat4Aplaza(String accId)throws SCAException{
        HisDefermentVO voRet = new HisDefermentVO();
        List lParams = new ArrayList();
        lParams.add(accId);
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.ORDEN_TRABAJO_CORTE);
        lParams.add(accId);
        lParams.add(Constants.STATUS_CONCEDIDO);
        lParams.add(Constants.GP_APLAZA_VALIDA_ANOS);
        lParams.add(accId);
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(accId);
        lParams.add(Constants.GP_APLAZA_NUM_PERMITIDO);
        lParams.add(Constants.GP_APLAZA_MONTO_MIN);
        lParams.add(Constants.GP_APLAZA_MONTO_MAX);
        lParams.add(Constants.GP_APLAZA_DIAS_MAX);
        lParams.add(Constants.GP_APLAZA_DIAS_MAX);
        lParams.add(accId);
        try{
            for(Iterator it = DataAccessObject.select(GET_DAT_4APLAZA, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
                voRet = (HisDefermentVO)HisDefermentVO.buildFromDO((HashMap)it.next());
            }
        }catch (SQLException e){
            throw new SCAException(e.getMessage());
        }
        return voRet;
    }
    
    private static final String APLICA_APLAZO_MOVS =
        "UPDATE MOVEMENTS SET HDEF_ID = ? " + 
        "WHERE ACC_ID = ? " + 
        "AND MOVS_ID IN (?,?) " + 
        "AND MOV_APPLY_PERIOD <= ? ";
        
    public static void aplicaAplazoMovs(long hdefId, String accId, String periodo, Connection con)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(new Long(hdefId));
        lParams.add(accId);
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(periodo);
        int i = DataAccessObject.executeUpdate(APLICA_APLAZO_MOVS, lParams, con, new ConnectorVO());
        log.debug("Movs Aplazados: " + i);
    }
    
    /**
     * Query que obtiene el consecutivo siguiente de la nueva cuenta a insertar
     */
    private static final String GET_DEFERMENT_ID = 
        "SELECT SEQ_HIS_DEFERMENT.NEXTVAL FROM DUAL";

    /**
     * Función que obtiene el consecutivo siguiente del nuevo aplazamiento a insertar
     * 
     * @retunr              regresa el numero del aplazamiento a insertar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getDefermentId(Connection conGlobal) throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_DEFERMENT_ID, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    
    private static final String GET_REPORT_ID = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL FROM DUAL";
        
    private static final String INSERT_REPORT = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) " + " VALUES " + 
        "   ( ? , ?) ";
    
    public static long insert4PrintAplaza(String hdefId, String userId) throws SQLException{
        long iRet = 0;
        List lParams = new ArrayList();
        HashMap hmRow = 
            (HashMap)DataAccessObject.select(GET_REPORT_ID, null, 
                                             new ConnectorVO()).get(0);
        iRet = ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        lParams.add(new Long(iRet));
        lParams.add("USER_ID=" + userId + "&P_HDEF_ID=" + hdefId);
        DataAccessObject.executeUpdate(INSERT_REPORT, lParams, null, new ConnectorVO());
        return iRet;
    }
}