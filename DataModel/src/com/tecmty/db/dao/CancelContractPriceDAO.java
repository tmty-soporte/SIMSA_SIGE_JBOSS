package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CancelContractPriceDO;
import com.tecmty.db.bean.CancelContractPriceVO;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CancelContractPriceDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(CancelContractPriceDAO.class);
    private static final CancelContractPriceDO Contratos = 
        new CancelContractPriceDO();

    public CancelContractPriceDAO() {
    }

    public static List select(CancelContractPriceVO doFilter, 
                              CancelContractPriceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Contratos, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CancelContractPriceVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CancelContractPriceVO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Contratos, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CancelContractPriceVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static final String SQL_CONTRATO = 
        "SELECT D.DMT_DESCRIPTION, C.CON_DESCRIPTION,P.DMT_ID, P.CON_ID " + 
        "FROM CAT_DIAMETER D INNER JOIN CANCEL_CONTRACT_PRICE P ON (D.DMT_ID = P.DMT_ID) " + 
        "INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = P.CON_ID) ";


    public static List selectContrato(CancelContractPriceVO voFilter, 
                                      String sOrder) throws SQLException {

        String sSql = SQL_CONTRATO;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sWhere = "WHERE ";
        lTmp = voFilter.getConId();
        if (lTmp > 0) {
            sSql += sWhere + "P.CON_ID = ? ";
            sWhere = "AND ";
            lFilter.add(new Long(lTmp));
            
        }
        lTmp = voFilter.getDmtId();
            if (lTmp >= 0) {
                sSql += sWhere + " P.DMT_ID = ? ";
                lFilter.add(new Long(lTmp));
            }
            if (sOrder != null) {
                sSql += " ORDER BY " + sOrder;
            }
        
        for (Iterator i = 
             select(sSql, lFilter, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CancelContractPriceVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CancelContractPriceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CancelContractPriceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Contratos, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Contratos, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CancelContractPriceVO doNewVal, 
                             CancelContractPriceVO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    private static String ValidacionDiametro = " SELECT DMT_ID " + 
    "FROM CANCEL_CONTRACT_PRICE " + 
    "WHERE DMT_ID = ? ";
    
    public static boolean diametrosValidacion(long dmtId){
      List lParams = new ArrayList();
      lParams.add(new Long(dmtId));
      boolean band = false;
        try {
            List lTmp = 
                DataAccessObject.select(ValidacionDiametro, lParams, null, 
                                        new ConnectorVO());
        if (lTmp.size() != 0) {
            band = true;
        } else
            band = false;
    } catch (SQLException e) {
            log.error("Error al validar el diametro, e");
    }return band;
    }
    private static final String DIAMETROS_SQL = 
        "SELECT D.DMT_DESCRIPTION, D.DMT_ID " + "    FROM CAT_DIAMETER D INNER JOIN CANCEL_CONTRACT_PRICE CA ON(D.DMT_ID = CA.DMT_ID)" + 
        "    WHERE DMT_STATUS =  ? ";


    public static List getDiametro() {
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 select(DIAMETROS_SQL, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CancelContractPriceVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    
    private static final String DIAMETROS_EDIT = "SELECT DMT_ID, DMT_DESCRIPTION " + 
    "FROM CAT_DIAMETER " + 
    "WHERE DMT_STATUS = ? ";
       

    public static List getDiametroEdit() {
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 select(DIAMETROS_EDIT, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CancelContractPriceVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static final String CONCEPTOS_SQL = 
        "SELECT  C.CON_DESCRIPTION, C.CON_ID  " + 
        "    FROM CAT_CONCEPTS C INNER JOIN CANCEL_CONTRACT_PRICE CO ON (C.CON_ID = CO.CON_ID) " + 
        "    WHERE CON_STATUS = ? ";

    public static List getConcepto() {
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 select(CONCEPTOS_SQL, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CancelContractPriceVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    
    private static final String CONCEPTOS_EDIT = "SELECT CON_ID, CON_DESCRIPTION " + 
    "FROM CAT_CONCEPTS " + 
    "WHERE CON_STATUS = ? ";
      

    public static List getConceptoEdit() {
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 select(CONCEPTOS_EDIT, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CancelContractPriceVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }


    public static void insertMany(List lRows, 
                                  Connection conGlobal) throws SQLException {
        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            CatConceptPriceDO doRow = (CatConceptPriceDO)i.next();
            DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
        }
    }
}
