package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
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


public class CatResidentialZoneDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(CatResidentialZoneDAO.class);

    private static final CatResidentialZoneDO CatResidentialZone = 
        new CatResidentialZoneDO();

    public CatResidentialZoneDAO() {
    }

    public static List select(CatResidentialZoneDO doFilter, 
                              CatResidentialZoneDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatResidentialZone, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatResidentialZoneDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatResidentialZoneDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatResidentialZoneDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatResidentialZone, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatResidentialZone, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatResidentialZoneDO doNewVal, 
                             CatResidentialZoneDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


    private static final String VO_COLONIAS_SQL =

        /* "SELECT  A.RZN_ID, A.RZN_NAME, A.RZN_CARDINAL, A.RZN_ZIP_CODE,A.RZN_STATUS,  B.SUB_ID,B.SEC_ID " +
         "FROM CAT_RESIDENTIAL_ZONE A "  +
         "LEFT JOIN  SECTOR_X_RESIDENTIAL_ZONE B ON (A.RZN_ID = B.RZN_ID) "; */
        " SELECT  A.RZN_ID, A.RZN_NAME, A.RZN_CARDINAL, A.RZN_ZIP_CODE,A.RZN_STATUS,CRZT.RZN_TYPE_DESCRIPTION,CRZT.RZN_TYPE_ID " + 
        " FROM CAT_RESIDENTIAL_ZONE A " + 
        " INNER JOIN CAT_RESIDENTIAL_ZONE_TYPE CRZT ON( CRZT.RZN_TYPE_ID = A.RZN_TYPE_ID) ";

    public static List getColoniasVO(DataObject doFilter, 
                                     String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter;
        hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(VO_COLONIAS_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatResidentialZoneVO.buildFromDO((HashMap)i.next()));

        return lRet;
    }


    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatResidentialZoneVO doTmp = (CatResidentialZoneVO)doFilter;

        if (doTmp.getRznName() != null)
            hmRet.put("A.RZN_NAME", new String(doTmp.getRznName()));
        if (doTmp.getRznCardinal() != null)
            hmRet.put("A.RZN_CARDINAL", new String(doTmp.getRznCardinal()));
        if (doTmp.getRznZipCode() != null)
            hmRet.put("A.RZN_ZIP_CODE", new String(doTmp.getRznZipCode()));
        if (doTmp.getRznStatus() != null)
            hmRet.put("A.RZN_STATUS", new String(doTmp.getRznStatus()));
        if (doTmp.getRznTypeId() != 0)
            hmRet.put("A.RZN_TYPE_ID", new Long(doTmp.getRznTypeId()));
        return hmRet;

    }


    private static final String TIPO_COLONIA_SQL = 
        "SELECT RZN_TYPE_ID, RZN_TYPE_DESCRIPTION FROM CAT_RESIDENTIAL_ZONE_TYPE ";

    public static List getTipoColonia() throws SQLException {
        List lTmp = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(TIPO_COLONIA_SQL, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("RZN_TYPE_DESCRIPTION"), 
                              (String)hmTmp.get("RZN_TYPE_DESCRIPTION"));
            lTmp.add(cbTmp);
        }
        return lTmp;
    }


    private static final String TIPO_COLONIA_NUMERO_SQL = 
        " SELECT RZN_TYPE_ID FROM CAT_RESIDENTIAL_ZONE_TYPE WHERE RZN_TYPE_DESCRIPTION = ? ";

    public static long getTipoColoniaNumero(String tipo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(tipo);
        List lTmp = 
            DataAccessObject.select(TIPO_COLONIA_NUMERO_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("RZN_TYPE_ID")).longValue();
        }
        return 0;
    }
    private static final String TIPO_COLONIA_NOMBRE_SQL = 
        " SELECT RZN_TYPE_DESCRIPTION FROM CAT_RESIDENTIAL_ZONE_TYPE WHERE RZN_TYPE_ID = ? ";

    public static String getTipoColoniaCadena(long tipo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(Long.toString(tipo));
        List lTmp = 
            DataAccessObject.select(TIPO_COLONIA_NOMBRE_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("RZN_TYPE_DESCRIPTION"));
        }
        return "";
    }
    
    private static String GET_SECUENCE_CAT_RESIDENTIAL_ZONE= 
        "SELECT SEQ_CAT_RESIDENTIAL_ZONE.NEXTVAL FROM DUAL";

    /**
     * Funcion que obtiene el siguiente valor de la secuencia CAT_RESIDENTIAL_ZONE
     * 
     * @return              numero de rzn_id
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getSecuenciaResidentialZone(Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SECUENCE_CAT_RESIDENTIAL_ZONE, lParams, 
                                    conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    
    /** Metodo para regresar el nombre de la colonia
     * @params rznId = Identificador de la colonia*/
    public static String getNombreColonia(long rznId)throws SCAException {

        List lnomcol = null;
        try {
            List lParams = new ArrayList();
            lParams.add(new Long(rznId));
            lnomcol = 
                    CatResidentialZoneDAO.select("select rzn_name from CAT_RESIDENTIAL_ZONE where rzn_id=?", 
                                                 lParams, null, 
                                                 new ConnectorVO());
        } catch (SQLException e) {
           throw new SCAException(e);
        }
        if (lnomcol.size() != 0) {

            HashMap hmRow = (HashMap)lnomcol.get(0);
            return (String)(hmRow).get("RZN_NAME");
        } else
            return null;
    }
    
    /** Metodo para regresar el codigo postal de la colonia
     * @params rznId = Identificador de la colonia*/
    public static String getCodigoPostal(String rznId) throws SCAException{

        List lcpcol = null;
        try {
            List lParams = new ArrayList();
            long lTmp = Long.parseLong(rznId);
            lParams.add(new Long(lTmp));
            lcpcol = 
                    select("SELECT RZN_ZIP_CODE FROM CAT_RESIDENTIAL_ZONE WHERE RZN_ID=?", 
                                                 lParams, null, 
                                                 new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lcpcol.size() != 0) {

            HashMap hmRow = (HashMap)lcpcol.get(0);
            return (String)(hmRow).get("RZN_ZIP_CODE");
        } else
            return null;
    }
}


