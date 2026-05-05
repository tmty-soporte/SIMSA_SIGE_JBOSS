package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.ConfCfdiDO;
import com.tecmty.db.bean.ConfCfdiVO;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.InvoiceSystemDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ConfCfdiDAO extends DataAccessObject {
    public static final ConfCfdiDO Conf_CFDI = new ConfCfdiDO();

    //    public static List select(Conf_CFDI_DO doFilter, Conf_CFDI_DO doOrder,
    //                              Connection conGlobal) throws SQLException {
    //        List lRet = new ArrayList();
    //
    //        for (Iterator i =
    //             select(Conf_CFDI, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator();
    //             i.hasNext(); )
    //            lRet.add(Conf_CFDI_DO.buildFromDO((HashMap)i.next()));
    //        return lRet;
    //    }

    public static int insert(ConfCfdiDO doRow,
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ConfCfdiDO doFilter,
                             Connection conGlobal) throws SQLException {
        return delete(Conf_CFDI, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter,
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Conf_CFDI, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ConfCfdiDO doNewVal, ConfCfdiDO doFilter,
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal,
                                       new ConnectorVO());
    }

    private static String query_vo =
        "select CFDI_CONF_SERVICE.INSYS_ID, INSYS_DESCRIPTION, NOMBRE_EMPRESA, USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER " +
        "from CFDI_CONF_SERVICE " +
        "join INVOICE_SYSTEM on INVOICE_SYSTEM.INSYS_ID = CFDI_CONF_SERVICE.INSYS_ID ";

    public static List select(ConfCfdiDO doFilter, ConfCfdiDO doOrder,
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i =
             select(query_vo, hmFilter, null, conGlobal, new ConnectorVO()).iterator();
             i.hasNext(); ) {
            lRet.add(ConfCfdiVO.buildFromDO((HashMap)i.next()));
        }

        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        ConfCfdiDO doTmp = (ConfCfdiDO)doFilter;

        if (doTmp.getINSYS_ID() > 0)
            hmRet.put("CFDI_CONF_SERVICE.INSYS_ID",
                      new Long(doTmp.getINSYS_ID()));

        if (doTmp.getUSER_SERVICE() != null)
            hmRet.put("USER_SERVICE", doTmp.getUSER_SERVICE());
        if (doTmp.getPASSWORD_SERVICE() != null)
            hmRet.put("PASSWORD_SERVICE", doTmp.getPASSWORD_SERVICE());
        if (doTmp.getURL_WEBSERVICE() != null)
            hmRet.put("URL_WEBSERVICE", doTmp.getURL_WEBSERVICE());
        if (doTmp.getURI_SERVER() != null)
            hmRet.put("URI_SERVER", doTmp.getURI_SERVER());

        return hmRet;
    }

    private static String query_empresas =
        "select INSYS_ID, INSYS_DESCRIPTION from INVOICE_SYSTEM ";

    public static List getEmpresas() throws SQLException {
        {

            List lRet = new ArrayList();

            for (Iterator i =
                 select(query_empresas, null, null, null, new ConnectorVO()).iterator();
                 i.hasNext(); ) {
                lRet.add(InvoiceSystemDO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        }
    }
}
