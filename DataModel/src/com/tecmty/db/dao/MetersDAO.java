package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MetersDO;
import com.tecmty.db.bean.MetersVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class MetersDAO extends DataAccessObject {
    private static final MetersDO Meters = new MetersDO();

    public MetersDAO() {
    }

    public static List select(MetersDO doFilter, MetersDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Meters, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(MetersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(MetersDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(MetersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Meters, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Meters, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(MetersDO doNewVal, MetersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String VO_METERS_SQL = 
        "SELECT CM.MET_ID, CM.MBR_ID, CMB.MBR_DESCRIPTION, CD.DMT_DESCRIPTION, CMT.MTYP_DESCRIPTION, " + 
        "       CMS.MTS_DESCRIPTION, CM.MET_INVOICE, CM.MTS_ID, CMT.MTYP_ID, CM.MET_PO, CM.MET_INVOICE_DATE, " + 
        "       CM.MET_CREATED_DATE, CM.MET_COMMENTS, CM.LAST_UPDATE_DATETIME, CM.LAST_UPDATE_USER " + 
        "FROM CAT_METERS CM " + 
        "INNER JOIN CAT_METER_BRANDS CMB ON (CM.MBR_ID = CMB.MBR_ID) " + 
        "INNER JOIN CAT_DIAMETER CD ON (CM.DMT_ID = CD.DMT_ID) " + 
        "INNER JOIN CAT_METER_STATUS CMS ON (CM.MTS_ID = CMS.MTS_ID) " + 
        "INNER JOIN CAT_METER_TYPES CMT ON (CM.MTYP_ID = CMT.MTYP_ID)";

    public static List getMetersVO(DataObject doFilter, 
                                   String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        
        for (Iterator i = 
             select(VO_METERS_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(MetersVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        MetersDO doTmp = (MetersDO)doFilter;
        if (doTmp.getMetId() != null && !doTmp.getMetId().equals(""))
            hmRet.put("cm.met_id", new String(doTmp.getMetId()));
        if (doTmp.getMtsId() >= 0)
            hmRet.put("cm.mts_id", new Long(doTmp.getMtsId()));
        if (doTmp.getMbrId() >= 0)
            hmRet.put("cm.mbr_id", new Long(doTmp.getMbrId()));
        return hmRet;
    }

    public static List selectMetersVO(MetersVO voFilter, 
                                      String sOrder) throws SCAException {
        String sSQL = VO_METERS_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        String sTmp = "";
        long lTmp;
        String sWhereAnd = "WHERE ";
        sTmp = voFilter.getInicialId();
        if (!sTmp.equals("")) {
            if (voFilter.getFinalId().equals("")) {
                sSQL += sWhereAnd + "cm.met_id = ? ";
                lFilter.add(voFilter.getInicialId());
                sWhereAnd = "AND ";
            } else {
                sSQL += sWhereAnd + "cm.met_id <= ? ";
                lFilter.add(voFilter.getFinalId());
                sSQL += "AND cm.met_id >= ? ";
                lFilter.add(voFilter.getInicialId());
                sWhereAnd = "AND ";
            }
        }
        lTmp = voFilter.getMbrId();
        if (lTmp != -1) {
            sSQL += sWhereAnd + "cm.mbr_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getDmtId();
        if (lTmp != -1) {
            sSQL += sWhereAnd + "cm.dmt_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getMtypId();
        if (lTmp != -1) {
            sSQL += sWhereAnd + "cm.mtyp_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getMetPO();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "cm.met_po = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getMetInvoice();
        if (sTmp != "") {
            sSQL += sWhereAnd + "cm.met_invoice = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        Date dTmp = voFilter.getMetInvoiceDate();
        if (dTmp != null) {
            sSQL += sWhereAnd + "cm.met_invoice_date = ? ";
            lFilter.add(dTmp);
            sWhereAnd = "AND ";

        }
        lTmp = voFilter.getMtsId();
        if (lTmp == -2) {
            sSQL += sWhereAnd + "cm.mts_id != ? ";
            lFilter.add(new Long(0));
            sWhereAnd = "AND ";
        }
        if (lTmp != -1 && lTmp != -2) {
            sSQL += sWhereAnd + "cm.mts_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getInicialId();
        if (!sTmp.equals("")) {
            sSQL += 
                    sWhereAnd + "length(cm.met_id) between length('" + voFilter.getInicialId() + 
                    "') and length('" + voFilter.getInicialId() + "')";
        }
        if (sOrder != null) {
            sTmp = voFilter.getInicialId();
            if (!sTmp.equals(""))
                sSQL += "order by " + sOrder;
            else
                sSQL += "order by length ( " + sOrder + " ), " + sOrder;


        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(MetersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }

    public static List selectMetersVOLupa(MetersVO voFilter, 
                                          String sOrder) throws SCAException {
        String sSQL = VO_METERS_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        String sTmp = "";
        long lTmp;
        String sWhereAnd = "WHERE ";
        sTmp = voFilter.getInicialId();
        if (!sTmp.equals("")) {
            //sSQL += sWhereAnd + "cm.met_id = ? ";
            sSQL += sWhereAnd + "cm.met_id like '%" + sTmp + "%' ";
            //lFilter.add(voFilter.getInicialId());
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getMbrId();
        if (lTmp != -1) {
            sSQL += sWhereAnd + "cm.mbr_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getDmtId();
        if (lTmp != -1) {
            sSQL += sWhereAnd + "cm.dmt_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getMtypId();
        if (lTmp != -1) {
            sSQL += sWhereAnd + "cm.mtyp_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        /* lTmp = voFilter.getMtsId();
        if (lTmp == -2) {
            sSQL += sWhereAnd + "cm.mts_id != ? ";
            lFilter.add(new Long(Constants.MET_STATUS_CAPTURA));
            sWhereAnd = "AND ";
        }*/
        
        lTmp = voFilter.getMtsId();
        if (lTmp > 0) {
            sSQL += sWhereAnd + "cm.mts_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }

        sTmp = voFilter.getInicialId();
        /*if (!sTmp.equals("")) {
            sSQL +=
                    sWhereAnd + "length(cm.met_id) between length('" + voFilter.getInicialId() +
                    "') and length('" + voFilter.getInicialId() + "')";
        }*/
        if (sOrder != null) {
            sTmp = voFilter.getInicialId();
            if (!sTmp.equals(""))
                //sSQL += "order by to_number( " + sOrder + ")";
                sSQL += "order by ( " + sOrder + ")";
            else
                sSQL += "order by length ( " + sOrder + " ), " + sOrder;


        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(MetersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }

    private static final String DESCRIPTION_METERS_RET_SQL = 
        "SELECT CM.MET_ID, CM.MBR_ID, CMB.MBR_DESCRIPTION, CM.DMT_ID, CD.DMT_DESCRIPTION, CM.MTS_ID, CMS.MTS_DESCRIPTION, " + 
        "CM.MTYP_ID,CMT.MTYP_ID,CMT.MTYP_DESCRIPTION  " + 
        "FROM CAT_METERS CM " + 
        "INNER JOIN CAT_METER_BRANDS CMB ON (CM.MBR_ID = CMB.MBR_ID) " + 
        "INNER JOIN CAT_DIAMETER CD ON (CM.DMT_ID = CD.DMT_ID) " + 
        "INNER JOIN CAT_METER_STATUS CMS ON (CM.MTS_ID = CMS.MTS_ID) " + 
        "INNER JOIN CAT_METER_TYPES CMT ON (CM.MTYP_ID = CMT.MTYP_ID) ";


    public static DataObject getDescriptionsMETERSRET(MetersVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = DESCRIPTION_METERS_RET_SQL;
        List lFilter = new ArrayList();
        long longTmp;
        String sTmp = "";
        String sWhereAnd = "WHERE ";
        sTmp = voFilter.getMetId();
        if (sTmp != null) {
            sSQL += sWhereAnd + "CM.MET_ID = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        longTmp = voFilter.getMbrId();
        if (longTmp != -1) {
            sSQL += sWhereAnd + "CM.MBR_ID = ? ";
            lFilter.add(new Long(longTmp));
            sWhereAnd = "AND ";
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(MetersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lRet.size() != 0) {
            voFilter = (MetersVO)lRet.get(0);
            return voFilter;
        } else
            return null;
    }

    private static final String DESCRIPTION_METERS_INS_SQL = 
        "SELECT CM.MET_ID AS MET_ID_INS, CM.MBR_ID, CMB.MBR_DESCRIPTION AS MBR_DESCRIPTION_INS, " + 
        "CM.DMT_ID DMT_ID_INS, CD.DMT_DESCRIPTION AS DMT_DESCRIPTION_INS, CM.MTS_ID, CMS.MTS_DESCRIPTION AS MTS_DESCRIPTION_INS, " + 
        "CM.MTYP_ID AS MTYP_ID_INS, CMT.MTYP_DESCRIPTION AS MTYP_DESCRIPTION_INS  " + 
        "FROM CAT_METERS CM   " + 
        "INNER JOIN CAT_METER_BRANDS CMB ON (CM.MBR_ID = CMB.MBR_ID)  " + 
        "INNER JOIN CAT_DIAMETER CD ON (CM.DMT_ID = CD.DMT_ID) " + 
        "INNER JOIN CAT_METER_STATUS CMS ON (CM.MTS_ID = CMS.MTS_ID) " + 
        "INNER JOIN CAT_METER_TYPES CMT ON (CM.MTYP_ID = CMT.MTYP_ID) ";

    public static DataObject getDescriptionsMETERSINS(MetersVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = DESCRIPTION_METERS_INS_SQL;
        List lFilter = new ArrayList();
        long longTmp;
        String sTmp = "";
        String sWhereAnd = "WHERE ";
        sTmp = voFilter.getMetId();
        if (sTmp != null) {
            sSQL += sWhereAnd + "CM.MET_ID = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        longTmp = voFilter.getMbrId();
        if (longTmp != -1) {
            sSQL += sWhereAnd + "CM.MBR_ID = ? ";
            lFilter.add(new Long(longTmp));
            sWhereAnd = "AND ";
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(MetersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lRet.size() != 0) {
            voFilter = (MetersVO)lRet.get(0);
            return voFilter;
        } else
            return null;
    }
}
