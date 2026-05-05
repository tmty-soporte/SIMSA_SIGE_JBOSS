package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.RequestVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class RequestDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(RequestDAO.class);

    private static final RequestDO Request = new RequestDO();

    public RequestDAO() {
    }

    /**
     * Estados validos de una solicitud
     */
    public static final String POR_ASIGNAR_LOCALIZACION = 
        "POR ASIGNAR LOCALIZACION";

    public static List select(RequestDO doFilter, RequestDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Request, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RequestDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RequestDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RequestDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Request, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Request, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RequestDO doNewVal, RequestDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GENERATION_REQ_SQL = 
        "SELECT R.REQ_ID, R.FOL_ID,R.ACC_ID, R.CLN_ID, R.REQ_STATUS,\n" + 
        "C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' '|| C.CLN_NAME AS CLIENTE_NAME, A.MET_ID \n" + 
        "FROM REQUESTS R \n" + 
        "INNER JOIN CLIENTS C ON (R.CLN_ID = C.CLN_ID)\n" + 
        "LEFT JOIN ACCOUNTS A ON (R.ACC_ID = A.ACC_ID)";

    public static List getRequest4Generation(DataObject doFilter, 
                                             String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             RequestDAO.select(GENERATION_REQ_SQL, hmFilter, sOrder, null, 
                               new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(RequestVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        RequestVO voTmp = (RequestVO)doFilter;
        if (voTmp.getFolId() > 0)
            hmRet.put("r.fol_id", new Long(voTmp.getFolId()));
        if (voTmp.getClnId() > 0)
            hmRet.put("r.cln_id", new Long(voTmp.getClnId()));
        if (voTmp.getReqId() > 0)
            hmRet.put("r.req_id", new Long(voTmp.getReqId()));
        if (voTmp.getReqStatus() != null && !voTmp.getReqStatus().equals(""))
            hmRet.put("r.req_status", new String(voTmp.getReqStatus()));
        if (voTmp.getReqType() != null && !voTmp.getReqType().equals(""))
            hmRet.put("r.req_type", new String(voTmp.getReqType()));
        return hmRet;
    }

    private static final String REQ_STATUS_SQL = 
        "SELECT RTE_ID, REQ_ID, FOL_ID, REQ_STATUS FROM REQUESTS WHERE REQ_ID IN( ";

    public static List getSolicitudesStatus(List doList) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = REQ_STATUS_SQL;
        int cont = 0;
        for (Iterator i = doList.iterator(); i.hasNext(); ) {
            if (cont != 0)
                sSQL += ",";
            sSQL += "?";
            cont++;
            lParams.add(new Long(((RequestDO)i.next()).getReqId()));
        }
        sSQL += " )";
        try {
            for (Iterator i = 
                 select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(RequestDO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    private static final String SQL_GET_REQ_ID = 
        "SELECT SEQ_REQUESTS.NEXTVAL REQ_ID FROM DUAL";

    public static long getReqID() throws SQLException {
        return ((Double)((HashMap)select(SQL_GET_REQ_ID, null, 
                                         new ConnectorVO()).get(0)).get("REQ_ID")).longValue();
    }

    ////////////////////
    private static final String GET_SOLICITUDES = 
        "SELECT CIT.CIT_NAME,CST.STT_DESCRIPTION,CRZ.RZN_NAME,R.REQ_ID,R.FOL_ID,R.ACC_ID,R.CLN_ID,R.LOT_ID,R.RTE_ID,R.IND_ID,R.STT_ID,R.CIT_ID,R.RZN_ID,R.SUB_ID, " + 
        "R.SEC_ID,R.REQ_ACC_DELIVERY,R.REQ_ANONYMOUS,R.REQ_IRREGULAR,R.REQ_TYPE,R.REQ_STATUS,R.REQ_NORTH_BORDER,R.REQ_SOUTH_BORDER, " + 
        "R.REQ_EAST_BORDER,R.REQ_WEST_BORDER,R.REQ_STREET,R.REQ_STREET_NUM,R.REQ_INT_NUM,R.REQ_ZIP_CODE,R.REQ_CITY,R.REQ_ORIENT, " + 
        "R.REQ_CAT_NUM,R.CREATED_DATETIME,R.CREATED_USER,R.LAST_UPDATE_DATETIME,R.LAST_UPDATE_USER,R.INS_ID " + 
        "FROM REQUESTS R " + 
        "INNER JOIN CAT_RESIDENTIAL_ZONE CRZ ON (R.RZN_ID = CRZ.RZN_ID) " + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (R.STT_ID = CST.STT_ID) " + 
        "LEFT JOIN CAT_INTERIOR_TYPES CIT ON (R.CIT_ID = CIT.CIT_ID) ";

    public static List getSelectSolicitudes(DataObject doFilter, 
                                            String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterSolicitudes(doFilter);
        for (Iterator i = 
             select(GET_SOLICITUDES, hmFilter, sOrder, null, getMaxNumRegs(), 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(RequestVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }


    private static HashMap do2hmFilterSolicitudes(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        RequestVO doTmp = (RequestVO)doFilter;
        if (doTmp.getReqId() > 0) {
            hmRet.put("r.req_id", new Long(doTmp.getReqId()));
        }
        if (doTmp.getReqStatus() != null) {
            hmRet.put("r.req_status", new String(doTmp.getReqStatus()));
        }
        return hmRet;
    }

    private static final String GET_MAX_NUM_REGS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_NUM_REGS'";

    /**
     * Busca en la tabla de Parametros Generales el MAX_NUM_REGS
     * 
     * @return regresa el valor del MAX_NUM_REGS
     */
    public static

    int getMaxNumRegs() {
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
    
     private static final String CANCELA_CONTRATO = "update REQUESTS set REQ_STATUS=?,LOT_ID = NULL where REQ_ID = ?";
     
    public static int cancelContrato(RequestDO doRow,RequestDO doFilter,  
                                  Connection con) throws SQLException {
        int iRet = 0;
            List lParams = new ArrayList();
            lParams.add(new String(doRow.getReqStatus()));
            lParams.add(new Long(doFilter.getReqId()));
            iRet = DataAccessObject.executeUpdate(CANCELA_CONTRATO, lParams, con, 
                                           new ConnectorVO());
      
        return iRet;
    }

}
