package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatMetersDO;
import com.tecmty.db.bean.CatMetersVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatMetersDAO extends DataAccessObject {
    private static final CatMetersDO CatMeters = new CatMetersDO();
    // private static Log log = LogFactory.getLog(CatMetersDAO.class);

    public CatMetersDAO() {

    }

    public static List select(CatMetersDO doFilter, CatMetersDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeters, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMetersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatMetersDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeters, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMetersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMetersDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }


    public static int delete(CatMetersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatMeters, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatMeters, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatMetersDO doNewVal, CatMetersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String VALIDA_NOSERIE = 
        "SELECT CM.MET_ID, CM.MBR_ID,\n" + 
        "CM.DMT_ID,CM.MET_INVOICE,CM.MTS_ID,CM.MET_PO,CM.MET_INVOICE_DATE, \n" + 
        "CM.MET_CREATED_DATE,CM.MET_COMMENTS,CM.LAST_UPDATE_DATETIME,CM.LAST_UPDATE_USER,CM.MTYP_ID,CM.MET_CAP_MAX\n" + 
        "        FROM CAT_METERS CM WHERE 1=1 AND CM.MET_ID= ? AND CM.MBR_ID = ? ";

    public static List validaMedidorCaptura(CatMetersDO doFilter) throws SQLException {
        // CatMetersVO voRet = new CatMetersVO();
        List lFilter = new ArrayList();
        List lTmp = new ArrayList();
        lFilter.add(new String(doFilter.getMetId()));
        lFilter.add(new Long(doFilter.getMbrId()));

        for (Iterator it = 
             DataAccessObject.select(VALIDA_NOSERIE, lFilter, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lTmp.add((CatMetersVO.buildFromDO((HashMap)it.next())));
        }
        //voRet = (CatMetersVO)lTmp.get(0);
        return lTmp;
    }


    public static CatMetersVO getMedidor(String sMedtId, 
                                         String sMbrId) throws SCAException {
        CatMetersDO doTmp = new CatMetersDO();
        doTmp.setMetId(sMedtId);
        doTmp.setMbrId(Long.parseLong(sMbrId));
        CatMetersVO voRet = null;
        try {
            voRet = getCuentaRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }


    private static final String CUENTA_ROW_SQL = 
        "SELECT CM.MET_ID,A.ACC_ID, CM.MBR_ID,(SELECT CB.MBR_DESCRIPTION FROM CAT_METER_BRANDS CB WHERE CB.MBR_ID=CM.MBR_ID )MBR_DESCRIPTION,CM.DMT_ID,CM.MET_INVOICE,CM.MTS_ID,CM.MET_PO,CM.MET_INVOICE_DATE, \n" + 
        "CM.MET_CREATED_DATE,CM.MET_COMMENTS,CM.LAST_UPDATE_DATETIME,CM.LAST_UPDATE_USER,CM.MTYP_ID,CM.MET_CAP_MAX  \n" + 
        "FROM CAT_METERS CM,ACCOUNTS A WHERE 1=1 AND CM.MET_ID= ? AND CM.MBR_ID= ? AND CM.MET_ID=A.MET_ID(+) AND CM.MBR_ID=A.MBR_ID(+)";

    public static CatMetersVO getCuentaRow(CatMetersDO doFilter) throws SQLException {
        CatMetersVO voRet = new CatMetersVO();
        List lFilter = new ArrayList();
        List lTmp = new ArrayList();
        lFilter.add(new String(doFilter.getMetId()));
        lFilter.add(new Long(doFilter.getMbrId()));

        for (Iterator it = 
             DataAccessObject.select(CUENTA_ROW_SQL, lFilter, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lTmp.add((CatMetersVO.buildFromDO((HashMap)it.next())));
        }
        voRet = (CatMetersVO)lTmp.get(0);
        return voRet;
    }


    /*  private static final String BUSCA_TARJETA_SQL =
        "SELECT C.ACC_ID,C.CC_REFERENCE_NUM,C.CC_CONSUMPTION_LIMIT,C.CC_BANK_ACCOUNT,C.CC_BANK_ACC_OWNER,C.CC_ADDED_DATE,\n" +
        "C.CC_REMOVED_DATE,C.CC_STATUS,C.CC_NOTES,C.CREATED_DATETIME,C.CREATED_USER,C.LAST_UPDATE_DATETIME,\n" +
        "C.LAST_UPDATE_USER,C.CC_ORIGIN,C.BAT_ID,C.CC_CLAV_SEG,C.CC_OBSERV,CL.CLN_NAME||' '||CL.CLN_LNAME_1||' '||CL.CLN_LNAME_2 NAME\n" +
        "FROM CAT_CREDIT_CARD C INNER JOIN ACCOUNTS A \n" +
        "ON(C.ACC_ID=A.ACC_ID)\n" + "INNER JOIN CLIENTS CL\n" +
        "ON(A.CLN_ID = CL.CLN_ID)\n" + "WHERE 1=1 ";


    public static List buscaTarjeta(CatMetersVO voFilter) throws SQLException, SCAException {
        String sSQL = BUSCA_TARJETA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();

        if (voFilter.getAccId() > 0) {
            lFilter.add(new Long(voFilter.getAccId()));
            sSQL += " AND C.ACC_ID = ? ";
        }
        if (voFilter.getCcBankAccOwner() != null) {
            lFilter.add(voFilter.getCcBankAccOwner());
            sSQL += " AND C.CC_BANK_ACC_OWNER = ? ";
        }
        if (voFilter.getCcBankAccount() != null) {
            lFilter.add(new Long(voFilter.getCcBankAccount()));
            sSQL += " AND CC_BANK_ACCOUNT = ? ";
        }
        if (voFilter.getCcReferenceNum() != null) {
            lFilter.add(voFilter.getCcReferenceNum());
            sSQL += " AND CC_REFERENCE_NUM = ? ";
        }
        if (voFilter.getCcConsumptionLimit() > 0) {
            lFilter.add(new Double(voFilter.getCcConsumptionLimit()));
            sSQL += " AND C.CC_CONSUMPTION_LIMIT = ?";
        }
        if (voFilter.getCcClavSeg() > 0) {
            lFilter.add(new Long(voFilter.getCcClavSeg()));
            sSQL += " AND C.CC_CLAV_SEG = ? ";
        }
        if (voFilter.getCcOrigin() != null) {
            lFilter.add(voFilter.getCcOrigin());
            System.out.println("origen "+voFilter.getCcOrigin());
            sSQL += " AND C.CC_ORIGIN = ? ";
        }
        if (voFilter.getCcStatus() != null && voFilter.getCcStatus().length() >0 ) {
            lFilter.add(voFilter.getCcStatus());
            sSQL += " AND C.CC_STATUS = ? ";
        }
        sSQL += " ORDER BY C.ACC_ID DESC ";
        try {
            for (Iterator it =
                 DataAccessObject.select(sSQL, lFilter, null, new ConnectorVO()).iterator();
                 it.hasNext(); )
                 lRet.add(CatMetersVO.buildFromDO((HashMap)it.next()));
        }catch (SQLException e) {
            throw new SCAException(e);
        }return lRet;



        }*/

    /*private static final String UPDATE_CREDITCARD_SQL =
        "UPDATE CAT_CREDIT_CARD SET ";

    public static int UpdateCatMeters(CatMetersDO doRow,
                                       CatMetersDO doFilter,
                                       Connection con) throws SQLException {
        String sSQL = UPDATE_CREDITCARD_SQL;
        List lParams = new ArrayList();
        sSQL += "CC_REFERENCE_NUM = ?, ";
        lParams.add(new Long(doRow.getCcReferenceNum()));
        sSQL += "CC_BANK_ACCOUNT = ?, ";
        lParams.add(new Long(doRow.getCcBankAccount()));
        sSQL += "CC_BANK_ACC_OWNER = ?, ";
        lParams.add(new String(doRow.getCcBankAccOwner()));
        sSQL += "CC_STATUS  = ?, ";
        lParams.add(doRow.getCcStatus());
        if (doRow.getCcObserv() != null) {
            sSQL += "CC_OBSERV = ?, ";
            lParams.add(new String(doRow.getCcObserv()));
        } else
            sSQL += "CC_OBSERV = NULL, ";
        sSQL += "CC_CLAV_SEG  = ?, ";
        lParams.add(new Long(doRow.getCcClavSeg()));
        sSQL += "LAST_UPDATE_DATETIME = ?, ";
        lParams.add(doRow.getLastUpdateDatetime());
        sSQL += "LAST_UPDATE_USER = ? ";
        lParams.add(new String(doRow.getLastUpdateUser()));
        sSQL += "WHERE CC_ID=? ";
        lParams.add(new Long(doFilter.getCcId()));

        int iRet =
            DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        return iRet;
    }

    private static final String TARJETAS_BUSQUEDA_SQL =
    "";
    public static List getActualCreditCard(CatMetersVO voFilter) throws SCAException {
        String sSQL = TARJETAS_BUSQUEDA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();


        if (voFilter.getAccId() > 0) {
            lFilter.add(new Long(voFilter.getAccId()));
            sSQL += "AND C.ACC_ID = ? ";
        }
       return null;
        }

    private static final String TARJETAS_BUSQUEDA_ACCOUNT_ALTA_SQL =
        "SELECT (CST.STT_DESCRIPTION || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE))AS DIRECCION, \n" +
        "        (CLN.CLN_NAME || ' ' || CLN.CLN_LNAME_1 || ' ' || CLN.CLN_LNAME_2) AS CLIENTE,\n" +
        "        CLN.CLN_TEL TELEFONO\n" +
        "        FROM ACCOUNTS ACC\n" +
        "        INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID) \n" +
        "        LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID)\n" +
        "        LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)\n" +
        "        LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)\n" +
        "        WHERE 1=1";

    public static List getBusquedaAccount(CatMetersVO voFilter) throws SCAException {
        String sSQL = TARJETAS_BUSQUEDA_ACCOUNT_ALTA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        if (voFilter.getAccId() > 0) {
            lFilter.add(new Long(voFilter.getAccId()));
            lFilter.add(new String(Constants.ACTIV));
            sSQL += "AND ACC.ACC_ID = ? AND ACC.ACC_STATUS = ? ";
        }
        try {
            for (Iterator i =
                 DataAccessObject.select(sSQL, lFilter, null, new ConnectorVO()).iterator();
                 i.hasNext(); )
                lRet.add(CatMetersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    private static final String GET_TARJETAS_SEQ =
        "SELECT SEQ_COMPLAINTS.NEXTVAL VAL FROM DUAL ";

    public static long getTarjetasSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_TARJETAS_SEQ,
                                                           con,
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }*/

    private static final String BUSCA_MEDIDOR_SQL = 
        "SELECT CM.MET_ID,CM.MBR_ID,\n" + 
        "(SELECT CB.MBR_DESCRIPTION FROM CAT_METER_BRANDS CB WHERE CB.MBR_ID = CM.MBR_ID ) MBR_DESCRIPTION,\n" + 
        "(SELECT CD.DMT_DESCRIPTION FROM CAT_DIAMETER CD WHERE CD.DMT_ID = CM.DMT_ID)DMT_DESCRIPTION,\n" + 
        "(SELECT CS.MTS_DESCRIPTION FROM CAT_METER_STATUS CS WHERE CS.MTS_ID = CM.MTS_ID)MTS_DESCRIPTION,\n" + 
        "(SELECT CY.MTYP_DESCRIPTION FROM CAT_METER_TYPES CY WHERE CY.MTYP_ID = CM.MTYP_ID)MTYP_DESCRIPTION,\n" + 
        "CM.MET_INVOICE,CM.MET_PO,CM.MET_INVOICE_DATE,\n" + 
        "CM.MET_CREATED_DATE,CM.MET_COMMENTS,CM.LAST_UPDATE_DATETIME,\n" + 
        "CM.LAST_UPDATE_USER,CM.MET_CAP_MAX  \n" + "FROM CAT_METERS CM " + 
        "WHERE 1=1 ";

    public static List buscaMedidor(CatMetersVO voFilter) throws SQLException, 
                                                                 SCAException {
        String sSQL = BUSCA_MEDIDOR_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();

        if (voFilter.getMetId() != null) {
            lFilter.add(voFilter.getMetId());
            sSQL += " AND CM.MET_ID = ? ";
        }
        if (voFilter.getMbrId() != -1) {
            lFilter.add(new Long(voFilter.getMbrId()));
            sSQL += " AND CM.MBR_ID = ? ";
        }
        if (voFilter.getDmtId() != -1) {
            lFilter.add(new Long(voFilter.getDmtId()));
            sSQL += " AND CM.DMT_ID = ? ";
        }
        if (voFilter.getMetInvoice() != null) {
            lFilter.add(voFilter.getMetInvoice());
            sSQL += " AND CM.MET_INVOICE= ? ";
        }
        if (voFilter.getMtsId() != -1) {
            lFilter.add(new Long(voFilter.getMtsId()));
            sSQL += " AND CM.MTS_ID = ?";
        }
        if (voFilter.getMetPo() > 0) {
            lFilter.add(new Long(voFilter.getMetPo()));
            sSQL += " AND CM.MET_PO = ? ";
        }
        if (voFilter.getMetInvoiceDate() != null) {
            lFilter.add(voFilter.getMetInvoiceDate());
            sSQL += " AND CM.MET_INVOICE_DATE = ? ";
        }
        if (voFilter.getMtypId() != -1) {
            lFilter.add(new Long(voFilter.getMtypId()));
            sSQL += " AND CM.MTYP_ID = ? ";
        }
        if (voFilter.getMetCapMax() > 0) {
            lFilter.add(new Long(voFilter.getMetCapMax()));
            sSQL += " AND CM.MET_CAP_MAX = ? ";
        }

        sSQL += " ORDER BY CM.MET_ID  DESC ";
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); )
                lRet.add(CatMetersVO.buildFromDO((HashMap)it.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;


    }
    

    private static final String UPDATE_CATMETERS_SQL = 
        "UPDATE CAT_METERS SET ";

    public static int UpdateMeters(CatMetersDO doRow, CatMetersDO doFilter, 
                                   Connection con, 
                                   String aux) throws SQLException {
        String sSQL = UPDATE_CATMETERS_SQL;
        List lParams = new ArrayList();
        if (doRow.getMbrId() >= 0) {
            sSQL += "MBR_ID = ?, ";
            lParams.add(new Long(doRow.getMbrId()));
        }
        sSQL += "DMT_ID = ?, ";
        lParams.add(new Long(doRow.getDmtId()));
        if (doRow.getMetInvoice() != null) {
            sSQL += "MET_INVOICE = ?, ";
            lParams.add(new String(doRow.getMetInvoice()));
        } else
            sSQL += "MET_INVOICE = NULL, ";
        sSQL += "MTS_ID  = ?, ";
        lParams.add(new Long(doRow.getMtsId()));
        if (doRow.getMetComments() != null) {
            sSQL += "MET_COMMENTS = ?, ";
            lParams.add(new String(doRow.getMetComments()));
        } else
            sSQL += "MET_COMMENTS = NULL, ";
        if (doRow.getMetPo() > 0) {
            sSQL += "MET_PO  = ?, ";
            lParams.add(new Long(doRow.getMetPo()));
        } else
            sSQL += "MET_PO = NULL , ";
        sSQL += "LAST_UPDATE_DATETIME = ?, ";
        lParams.add(doRow.getLastUpdateDatetime());
        sSQL += "LAST_UPDATE_USER = ?, ";
        lParams.add(new String(doRow.getLastUpdateUser()));
        sSQL += "MTYP_ID = ?, ";
        lParams.add(new Long(doRow.getMtypId()));
        if (doRow.getMetCapMax() > 0) {
            sSQL += "MET_CAP_MAX = ?, ";
            lParams.add(new Long(doRow.getMetCapMax()));
        } else {
            sSQL += "MET_CAP_MAX = NULL, ";
        }

        if (doRow.getMetInvoiceDate() != null) {
            sSQL += "MET_INVOICE_DATE = ? ";
            lParams.add(doRow.getMetInvoiceDate());
        } else {
            sSQL += "MET_INVOICE_DATE = NULL ";
        }
        sSQL += "WHERE MET_ID= ? ";
        lParams.add(new String(doFilter.getMetId()));
        sSQL += " AND MBR_ID= ? ";
        lParams.add(new Long(aux));


        int iRet = 
            DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        return iRet;
    }
}


