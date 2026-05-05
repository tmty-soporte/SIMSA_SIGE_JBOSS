package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FeaXConceptsDO;
import com.tecmty.db.bean.FeasibilitiesDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class FactibilidadDAO extends DataAccessObject {
    private static final FeasibilitiesDO Factibilidad = new FeasibilitiesDO();

    public FactibilidadDAO() {
    }

    public static List select(FeasibilitiesDO doFilter, 
                              FeasibilitiesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Factibilidad, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FeasibilitiesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(FeasibilitiesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Factibilidad, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FeasibilitiesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(FeasibilitiesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(FeasibilitiesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Factibilidad, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Factibilidad, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(FeasibilitiesDO doNewVal, 
                             FeasibilitiesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    /**Funcion encargada de insertar registros en la tabla de FEA_X_CONCEPTS
     * @param lRows Es la lista que contiene los elementos a insertarse
     * @param conGlobal es el objeto que establece la conexion con la base de datos
     * @return regresa un iRet
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static void insertMany(List lRows, 
                                  Connection conGlobal) throws SQLException {
        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            FeaXConceptsDO doRow = (FeaXConceptsDO)i.next();
            DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
        }
    }
}

