package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisDomiciliationCanceledDO;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisDomiciliationCanceledDAO extends DataAccessObject {

    private static final HisDomiciliationCanceledDO HisDomiciliation = 
        new HisDomiciliationCanceledDO();

    public HisDomiciliationCanceledDAO() {
    }

    public static List select(HisDomiciliationCanceledDO doFilter, 
                              HisDomiciliationCanceledDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisDomiciliation, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(HisDomiciliationCanceledDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisDomiciliationCanceledDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisDomiciliationCanceledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisDomiciliation, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisDomiciliation, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(HisDomiciliationCanceledDO doNewVal, 
                             HisDomiciliationCanceledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


    private static final String REGISTROS_ARCHIVO_GENERACION_SQL = 
        "SELECT A.ACC_ID, A.SUB_ID, A.SEC_ID, A.APPLY_PERIOD_MONTH, A.APPLY_PERIOD_YEAR, A.WRITE_FILE_DATE, " + 
        "A.PAYMENT_DUE_DATE, A.BANK_RECEPTION_DATE, A.BANK_SENT_FLAG, A.PAID_BY_BANK_FLAG, A.SENT_TO_BANK_DATE, " + 
        "A.BANK_RECEIVED_FLAG, A.PAID_BY_BANK_DATE, A.CLOUSURE_DATE, FILE_NAME, A.VALIDATED, TOTAL_AMOUNT, " + 
        "LIQUIDATION_DATE, BLOCK_CLOUSURE, CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, " + 
        "LAST_UPDATE_USER FROM HIS_DOMICILIATION A WHERE  A.BANK_RECEIVED_FLAG = ? " + 
        "AND TRUNC (WRITE_FILE_DATE) = ? AND A.SEC_ID = ?";

    public static List getRegistroArchivoGenerado(Date date, 
                                                  String secId) throws SQLException, 
                                                                       ParseException, 
                                                                       IOException {
        List lParams = new ArrayList();
        lParams.add(Constants.FALSO);
        lParams.add(date);
        lParams.add(secId);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(REGISTROS_ARCHIVO_GENERACION_SQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(HisDomiciliationCanceledDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
}
