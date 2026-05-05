package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatReadersDO;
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


public class CatReadersDAO extends DataAccessObject {


    private static final CatReadersDO CatReaders = new CatReadersDO();
    private static Log log = LogFactory.getLog(CatReadersDAO.class);

    public CatReadersDAO() {
    }

    public static List select(CatReadersDO doFilter, CatReadersDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatReaders, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatReadersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatReadersDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatReadersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatReaders, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatReaders, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatReadersDO doNewVal, CatReadersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    /** Método para cargar combo con lecturistas */
    private static

    String USUARIOSNAMESQL = 
          "SELECT CU.USER_ID, CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || NAME AS USUARIO " +  
          "FROM CAT_USERS  CU " +  
          "WHERE CU.STATUS = ?";

    public static List getUsuariosName() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIVO);
        String sql = USUARIOSNAMESQL;
        List lTmp = getJobTitlesLecturistas();
        if(lTmp.size() > 0){
            sql += " and CU.JOBTITLE_ID in (";
            for(int i = 0; i < lTmp.size();i++){
                sql += "?,";
                lParams.add(lTmp.get(i));
            }
            sql = sql.substring(0,sql.length()-1)+")";
        }
        sql += " order by USUARIO ";
        for (Iterator iterator = 
             DataAccessObject.select(sql, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("USUARIO"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    /** Método para cargar combo con lecturistas */
    private static

    String READERS_NAME_SQL = 
          "SELECT CU.USER_ID, CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || NAME AS USUARIO " +  
          "FROM CAT_USERS    CU " +  
          "INNER JOIN READERS   RD ON (CU.USER_ID =RD.USER_ID) " +
          "WHERE CU.STATUS = ? " +
          "order by USUARIO";

    public static List getReadersName() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIVO);
        for (Iterator iterator = 
             DataAccessObject.select(READERS_NAME_SQL, lParams,null,  new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("USUARIO"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    
    private static String LECTURISTAS_FILTRADOS = 
        "SELECT RDR.RDR_ID, USR.NAME ||' '||USR.LASTNAME1||' '||USR.LASTNAME2 USER_ID " + 
        "FROM READERS RDR " + 
        "INNER JOIN CAT_USERS USR ON (RDR.USER_ID = USR.USER_ID) " +
        "WHERE 1=1";

    /**
     * @return Regresa una lista con los nombres de los lecturistas que existen registrados en la BD
     * @throws SQLException Por si hay un error de SQL 
     */
    public static List getLecturistas(String filterTmp) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
            DataAccessObject.select(LECTURISTAS_FILTRADOS.concat(filterTmp), null, "RDR.RDR_ID", null,new ConnectorVO()).iterator(); 
            i.hasNext(); )
            lRet.add(CatReadersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    private static final String GET_JOBTITLE_LECTURISTAS = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'JOBTITLE_LECTURISTAS'";

    /**
     * Busca en la tabla de Parametros Generales el JOBTITLE_LECTURISTAS
     * 
     * @return regresa el valor del JOBTITLE_LECTURISTAS
     */
    public static List getJobTitlesLecturistas() {
        List lRet = new ArrayList();
        try {
            List lTmp = 
                DataAccessObject.select(GET_JOBTITLE_LECTURISTAS, null, new ConnectorVO());
            String valor = null;
            if(lTmp.size() > 0){
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = (String)hmTmp.get("VALUE");
            }
            if(valor != null){
                String ids[] = valor.split(",");
                for(int i= 0; i<ids.length;i++){
                     try{
                        long id = Long.parseLong(ids[i]);
                        lRet.add(new Long(id));
                     }catch(Exception e){
                        ids[i] = null;
                     }
                }
            }
        } catch (SQLException e) {
            log.error("Error al obtener el JOBTITLE_LECTURISTAS", e);
        }
        return lRet;
    }    
}
