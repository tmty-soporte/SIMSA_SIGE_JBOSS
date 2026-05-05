package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FeasibilitiesHeaderDO;
import com.tecmty.db.bean.FeasibilitiesHeaderVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class FeasibilitiesHeaderDAO extends DataAccessObject {

    private static final FeasibilitiesHeaderDO FactibilidadHeader = 
        new FeasibilitiesHeaderDO();

    public FeasibilitiesHeaderDAO() {
    }

    public static List select(FeasibilitiesHeaderDO doFilter, 
                              FeasibilitiesHeaderDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(FactibilidadHeader, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(FeasibilitiesHeaderDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(FeasibilitiesHeaderDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(FactibilidadHeader, doFilter, sOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(FeasibilitiesHeaderDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(FeasibilitiesHeaderDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(FeasibilitiesHeaderDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(FactibilidadHeader, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(FactibilidadHeader, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(FeasibilitiesHeaderDO doNewVal, 
                             FeasibilitiesHeaderDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String SQL_GET_FEA_ID = 
        "SELECT SEQ_FEASIBILITIES_HEADER.NEXTVAL FEA_ID FROM DUAL";

    /**Funcion encargada de obtener la siguiente secuencia en la numeracion del campo FEA_ID de la tabla FEASIBILITIES_HEADER
     * @return
     * @throws SQLException
     */
    public static long getFeaID() throws SQLException {
        return ((Double)((HashMap)select(SQL_GET_FEA_ID, null, 
                                         new ConnectorVO()).get(0)).get("FEA_ID")).longValue();
    }
    
    ////////////////
     private static final String GET_FOLIOS_FACTIBILIDAD =
    "SELECT FH.FEA_ID,FH.FOL_ID,FH.BLD_ID,FH.NBHD_ID,CB.BLD_DESCRIPTION,N.NBHD_NAME "+
    "FROM FEASIBILITIES_HEADER FH "+
    "LEFT JOIN CAT_BUILDERS CB ON (FH.BLD_ID = CB.BLD_ID) " +
    "LEFT JOIN NEIGHBORHOODS N ON (FH.NBHD_ID = N.NBHD_ID) ";   
    
    
    public static List getSelectFoliosFact(DataObject doFilter, 
                                      String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterFoliosFactibilidad(doFilter);
        for (Iterator i = 
             select(GET_FOLIOS_FACTIBILIDAD, hmFilter, sOrder, null, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(FeasibilitiesHeaderVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    private static HashMap do2hmFilterFoliosFactibilidad(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        FeasibilitiesHeaderDO doTmp = (FeasibilitiesHeaderDO)doFilter;
        if (doTmp.getFolId() > 0)
            hmRet.put("fh.fol_id", new Long(doTmp.getFolId()));
        if (doTmp.getBldId() > 0)
            hmRet.put("fh.bld_id", new Long(doTmp.getBldId()));
        if (doTmp.getNbhdId() > 0)
            hmRet.put("fh.nbhd_id", new Long(doTmp.getNbhdId()));
        return hmRet;
    }
    
    ///////////////

}

