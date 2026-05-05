package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatDeliverersDO;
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

public class CatDeliverersDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(CatDeliverersDAO.class);
    
    private static final CatDeliverersDO CatDeliverers = new CatDeliverersDO();
    
    public static List select(CatDeliverersDO doFilter, CatDeliverersDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDeliverers, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDeliverersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatDeliverersDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDeliverers, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDeliverersDO.buildFromDO((HashMap)i.next()));
        return lRet;
        }
        
    public static int insert(CatDeliverersDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatDeliverersDO doFilter, 
                             Connection conGlobal)throws SQLException {
        return delete(CatDeliverers, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatDeliverers, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatDeliverersDO doNewVal, CatDeliverersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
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
    
    private static final String GET_DELIVERERS =
    "SELECT CU.USER_ID, CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || NAME AS USER_NAME \n" + 
    "          FROM CAT_USERS    CU \n" + 
    "          INNER JOIN DELIVERERS DLV ON (CU.USER_ID =DLV.USER_ID) \n" + 
    "          WHERE CU.STATUS = ? \n" + 
    "          order by USER_NAME";

    public static List getDeliverers() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIVO);
        for (Iterator iterator = 
             DataAccessObject.select(GET_DELIVERERS, lParams,null,  new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("USER_NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    private static final String GET_USUARIOS =
    "SELECT CU.USER_ID, CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || NAME AS USER_NAME  \n" + 
    "          FROM CAT_USERS  CU \n" + 
    "          WHERE CU.STATUS = ? \n" + 
    "          ORDER BY USER_NAME";

    public static List getUsuarios() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIVO);
        for (Iterator iterator = 
             DataAccessObject.select(GET_USUARIOS, lParams,null,  new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("USER_NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    private static String REPARTIDORES_FILTRADOS = 
        "SELECT DLV.DLV_ID, USR.NAME ||' '||USR.LASTNAME1||' '||USR.LASTNAME2 USER_ID, DLV.DLV_STATUS\n" + 
        "FROM DELIVERERS DLV  \n" + 
        "INNER JOIN CAT_USERS USR ON (DLV.USER_ID = USR.USER_ID) \n" + 
        "WHERE 1=1";
        
    public static List getRepartidores(String filterTmp) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
            DataAccessObject.select(REPARTIDORES_FILTRADOS.concat(filterTmp), null, "DLV.DLV_ID", null,new ConnectorVO()).iterator(); 
            i.hasNext(); )
            lRet.add(CatDeliverersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
}

