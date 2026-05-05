package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.WorkOrderDO;
import com.tecmty.db.bean.WorkOrderVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class WorkOrderDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(WorkOrderDAO.class);
    private static final WorkOrderDO WorkOrder = new WorkOrderDO();

    public WorkOrderDAO() {
    }

    public static List select(WorkOrderDO doFilter, WorkOrderDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(WorkOrder, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(WorkOrderDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(WorkOrderDO doRow, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO(localidad));
    }

    public static int delete(WorkOrderDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(WorkOrder, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(WorkOrder, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(WorkOrderDO doNewVal, WorkOrderDO doFilter, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO(localidad));
    }
    
    private static final String GET_WORK_ORDER_SQL = 
        "SELECT  WO_ID, ACC_ID, SUB_ID, SEC_ID, TITULAR, DIRECCION, PRINTING_DATE, WO_APPLICANT, WO_COMMENTS, DUE_MONTHS, WO_STATUS FROM ( " +
        "SELECT  WO.WO_ID, A.ACC_ID, L.SUB_ID, L.SEC_ID, C.CLN_LNAME_1||' '||C.CLN_LNAME_2||' '||C.CLN_NAME TITULAR, " + 
        "        CST.STT_DESCRIPTION || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) AS DIRECCION, " + 
        "        WO.PRINTING_DATE, WO.WO_APPLICANT, WO.WO_COMMENTS, DM.DUE_MONTHS, WO.WO_STATUS " + 
        "FROM WORK_ORDER WO, ACCOUNTS A, LOTS L, CLIENTS C, CAT_STREET_TYPES CST, CAT_RESIDENTIAL_ZONE CRZ, DUE_MONTHS_ACCOUNT DM " + 
        "WHERE 1=1  " + 
        "AND WO.ACC_ID = A.ACC_ID " + 
        "AND A.LOT_ID = L.LOT_ID " + 
        "AND A.CLN_ID = C.CLN_ID " + 
        "AND L.STT_ID = CST.STT_ID " + 
        "AND L.RZN_ID = CRZ.RZN_ID " +
        "AND A.ACC_ID = DM.ACC_ID(+) ";

    public static List getOrdenRezago(WorkOrderVO voFilter) throws SCAException {
        String sSQL = GET_WORK_ORDER_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        Date dTmp = null;
        String sTmp = null;
        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            sSQL += " AND WO.ACC_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getWoId();
        if (lTmp != 0) {
            if (voFilter.getNorFinal() == 0) {
                sSQL += " AND WO.WO_ID = ?";
                lFilter.add(new Long(lTmp));
            } else {
                lFilter.add(new Long(lTmp));
                lFilter.add(new Long(voFilter.getNorFinal()));
                sSQL += " AND WO.WO_ID BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        dTmp = voFilter.getRealizationDate();
        if (dTmp != null) {
            if (voFilter.getFechaRealizacionFinal() == null) {
                sSQL += " AND TRUNC(WO.REALIZATION_DATE) = ?";
                lFilter.add(dTmp);
            } else {
                lFilter.add(dTmp);
                lFilter.add(voFilter.getFechaRealizacionFinal());
                sSQL += " AND TRUNC(WO.REALIZATION_DATE) BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        dTmp = voFilter.getPrintingDate();
        if (dTmp != null) {
            if (voFilter.getFechaImpFinal() == null) {
                sSQL += " AND TRUNC(WO.PRINTING_DATE) = ?";
                lFilter.add(dTmp);
            } else {
                lFilter.add(dTmp);
                lFilter.add(voFilter.getFechaImpFinal());
                sSQL += " AND TRUNC(WO.PRINTING_DATE) BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        lTmp = voFilter.getDueMonths();
        if (lTmp >= 0) {
            if (voFilter.getMesesAdeudoFinal() == 0) {
                sSQL += " AND DM.DUE_MONTHS = ?";
                lFilter.add(new Long(lTmp));
            } else {
                lFilter.add(new Long(lTmp));
                lFilter.add(new Long(voFilter.getMesesAdeudoFinal()));
                sSQL += " AND DM.DUE_MONTHS BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        lTmp = voFilter.getRznId();
        if (lTmp != -1) {
            sSQL += " AND L.RZN_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getWoOrigin();
        if (lTmp != -1) {
            sSQL += " AND WO.WO_ORIGIN = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getSubId();
        if (lTmp != 0) {
            sSQL += " AND L.SUB_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getSecId();
        if (lTmp != 0) {
            sSQL += " AND L.SEC_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        sTmp = voFilter.getWoStatus();
        if (sTmp != null) {
            sSQL += " AND WO.WO_STATUS = ?";
            lFilter.add(sTmp);
        }
        lTmp = voFilter.getRteId();
        if (lTmp != 0) {
            sSQL += " AND A.RTE_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getDevId();
        if (lTmp != 0) {
            sSQL += " AND WO.DEV_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getWoType();
        if (lTmp != 0) {
            sSQL += " AND WO.WO_TYPE = ?";
            lFilter.add(new Long(lTmp));
        }
        
        dTmp = voFilter.getCreatedDateTime();
        if (dTmp != null) {
            if (voFilter.getFechaCreacionFinal() == null) {
                sSQL += " AND TRUNC(WO.CREATED_DATETIME) = ?";
                lFilter.add(dTmp);
            } else {
                lFilter.add(dTmp);
                lFilter.add(voFilter.getFechaCreacionFinal());
                sSQL += " AND TRUNC(WO.CREATED_DATETIME) BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        
        //// FIXME
        sSQL += ") WHERE ROWNUM <= " + getMaxNumRegs();
        try {
            for (Iterator i = 
                 select(sSQL, lFilter, null, getMaxNumRegs(), new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(WorkOrderVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }
    
    public static final String GET_ACCOUNT_SQL =
    "SELECT ACC_ID FROM WORK_ORDER WHERE WO_ID = ? ";
    
    public static String getAccount(String woId){
        
        List lParams = new ArrayList();
        lParams.add(woId);
        try {
            List lTmp = DataAccessObject.select(GET_ACCOUNT_SQL, lParams,null, new ConnectorVO());
            HashMap map = (HashMap)lTmp.get(0);
            String cuenta = map.get("ACC_ID").toString();
            log.debug("cuenta->"+cuenta+"<-");   
           return cuenta;
        } catch (SQLException e) {
            log.error("Error al obtener la cuenra", e);
        }
return null;
    }
    
    private static final String GET_MAX_NUM_REGS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_NUM_REGS'";

    /**
     * Busca en la tabla de Parametros Generales el MAX_NUM_REGS
     * 
     * @return regresa el valor del MAX_NUM_REGS
     */
    public static int getMaxNumRegs() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MAX_NUM_REGS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_NUM_REGS", e);
        }

        return (int)valor;
    }

}
