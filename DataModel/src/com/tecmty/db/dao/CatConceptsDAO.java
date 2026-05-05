package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatBillingTypeDO;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.CatConceptUnitDO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatConceptsVO;
import com.tecmty.db.bean.CatRatesDO;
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


public class CatConceptsDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(CatConceptsDAO.class);
    private static final CatConceptsDO CatConcepts = new CatConceptsDO();

    public CatConceptsDAO() {
    }

    public static List select(CatConceptsDO doFilter, CatConceptsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConcepts, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatConceptsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConcepts, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatConceptsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatConceptsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatConcepts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatConcepts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatConceptsDO doNewVal, CatConceptsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String CONGDESCRIPTIONSQL = 
        "SELECT CC.CON_ID,CC.CONG_ID ,CC.CON_DESCRIPTION, CCG.CONG_DESCRIPTION, CC.BILLING_BLOCK_FLAG, CC.CON_STATUS, CCU.UNIT_DESCRIPTION, cc.TRANSFORMATION_UNITY_FLAG FROM CAT_CONCEPTS_GROUPS CCG INNER JOIN CAT_CONCEPTS CC ON (CC.CONG_ID=CCG.CONG_ID) INNER JOIN CAT_CONCEPT_UNIT CCU ON (CCU.UNIT_ID=CC.UNIT_ID)";

    public static List getCongDescription(DataObject doFilter, 
                                          String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(CONGDESCRIPTIONSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatConceptsDO doTmp = (CatConceptsDO)doFilter;
        if (doTmp.getCongId() > 0)
            hmRet.put("cc.cong_id", new Long(doTmp.getCongId()));
        if (doTmp.getConDescription() != null)
            hmRet.put("cc.con_description", doTmp.getConDescription());
        if (doTmp.getConStatus() != null)
            hmRet.put("cc.con_status", doTmp.getConStatus());
        if (doTmp.getBillingBlockFlag() >0) 
            hmRet.put("cc.BILLING_BLOCK_FLAG",  new Long(doTmp.getBillingBlockFlag()));   
        if (doTmp.getUnitId() >0 )
            hmRet.put("cc.UNIT_ID",  new Long(doTmp.getUnitId()));  
            System.out.println("Valor"+doTmp.getUnitId());
        if (doTmp.getTransformationUnityFlag() >0 )
            hmRet.put("cc.TRANSFORMATION_UNITY_FLAG",  new Long(doTmp.getTransformationUnityFlag()));   
        return hmRet;
    }

    private static final String CONCEPTS_PRODUCTS_SQL = 
        "SELECT CC.CON_ID, CC.CONG_ID, CC.CON_DESCRIPTION, CC.BILLING_BLOCK_FLAG, CCG.CONG_DESCRIPTION " + 
        "FROM CAT_CONCEPTS_GROUPS CCG INNER JOIN CAT_CONCEPTS CC ON (CC.CONG_ID = CCG.CONG_ID) ";

    private static final String CONCEPTS_PRODUCTS_OREERBY_SQL = 
        "ORDER BY CC.CON_ID ";
    private static final String CONCEPTS_PRODUCTS_CONCEPTS_ACTIVO_SQL = 
        "AND CC.CON_STATUS = ? ";

    public static List getConceptsProducts(DataObject doFilter) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = CONCEPTS_PRODUCTS_SQL;
        boolean bandWhere = false;
        if (Constants.OTROS_CARGOS.equals(((CatConceptsVO)doFilter).getCongTypeFilter())) {
            lParams.add(new Long(Constants.CONG_MODULE_FACTURACION));
            sSQL += "WHERE CCG.CONG_MODULE IN ( ? ) ";
            bandWhere = true;
        } else if (Constants.FACTIBILIDADES.equals(((CatConceptsVO)doFilter).getCongTypeFilter())) {
            lParams.add(new Long(Constants.CONG_MODULE_FACTIBILIDADES));
            sSQL += "WHERE CCG.CONG_MODULE IN ( ? ) ";
            bandWhere = true;
        }
        if (((CatConceptsVO)doFilter).getConDescription() != null) {
            if (!bandWhere)
                sSQL += "WHERE ";
            else
                sSQL += "AND ";
            sSQL += "upper(CON_DESCRIPTION) like upper(?) ";
            lParams.add(((CatConceptsDO)doFilter).getConDescription());
        }
        sSQL += CONCEPTS_PRODUCTS_CONCEPTS_ACTIVO_SQL;
        lParams.add(Constants.ACTIV);
        sSQL += CONCEPTS_PRODUCTS_OREERBY_SQL;
        for (Iterator i = 
             select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static final String getComboSQL = 
        "SELECT to_char(CC.CON_ID) CON_ID, to_char(CC.CONG_ID) CONG_ID,CC.CON_DESCRIPTION FROM CAT_CONCEPTS CC " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CCG ON (CC.CONG_ID = CCG.CONG_ID) ";

    public static List getcongDescXGruConId(String congId, 
                                            String sOrder) throws SQLException {
        HashMap hmTmp = new HashMap();
        hmTmp.put("CC.CONG_ID", congId);
        return select(getComboSQL, hmTmp, sOrder, null, new ConnectorVO());
    }

    private static final String GET_TYPE_CHARGING_CONCEPT = 
        "SELECT CON_TYPE_CHARGING FROM CAT_CONCEPTS WHERE CON_ID = ?";

    public static long getTypeChargingConcept(long concepto) throws SQLException {
        List lParams = new ArrayList();
        long lRet = 0L;
        lParams.add(new Long(concepto));
        for (Iterator it = 
             select(GET_TYPE_CHARGING_CONCEPT, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet = 
(((Double)((HashMap)it.next()).get("CON_TYPE_CHARGING")).longValue());
        }
        return lRet;
    }
    private static final String GET_VALIDACION_CAT_CONCEPT_PRICE_SQL = 
        "SELECT CON_ID FROM CAT_CONCEPT_PRICE WHERE CON_ID=? ";

    public static long getValidaConceptos(long conId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(conId));
        lRet = 
DataAccessObject.select(GET_VALIDACION_CAT_CONCEPT_PRICE_SQL, lParams, null, 
                        new ConnectorVO());
        if (lRet.size() > 0) {
            return 0;
        } else
            return 1;

    }

    private static String QUERY_COMBO_CONCEPTOS_SQL =
        //AQUI SE FILTRA EL COMBO DE CONCEPTOS PARA QUE UNICAMENTE SE CAMBIEN LOS PRODUCTOS DE TARIFA UNICA RANGO VARIABLE
        "SELECT to_char(CON_ID) CON_ID,CON_DESCRIPTION  FROM CAT_CONCEPTS " + 
        "WHERE CON_TYPE_CHARGING=" + Constants.CON_TYPE_CHARGING_2 + 
        " AND CON_TYPE=" + Constants.CON_TYPE_PRODUCT + " AND CON_STATUS='" + 
        Constants.ACTIV + "'";


    /**Funcion encargada de filtrar el comboO DE CONCEPTOS PARA QUE UNICAMENTE SE CAMBIEN LOS PRODUCTOS DE TARIFA UNICA RANGO VARIABLE
     * @return regresa una lista de conceptos
     * @throws SQLException si algun dato viene incorrecto se manda una exepcion
     */
    public static List getComboConceptos() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_COMBO_CONCEPTOS_SQL, null, 
                                     "CON_DESCRIPTION", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("CON_ID"), (String)hmTmp.get("CON_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static final String ULTIMO_PERIODO_SQL = 
        "SELECT MAX (to_char(CCC_PERIOD)) CCC_PERIOD FROM CAT_CONCEPT_PRICE";

    public static String getPERIODCONCEPTO() throws SQLException {
        List lparams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(ULTIMO_PERIODO_SQL, lparams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CCC_PERIOD");
        } else
            return null;
    }
    private static final String TARIFAS_SQL = 
        "SELECT RTE_ID,RTE_PERCENT_FEE_TAX FROM CAT_RATES";

    public static List getTarifas() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(TARIFAS_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(CatRatesDO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }

    public static void insertMany(List lRows, 
                                  Connection conGlobal) throws SQLException {
        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            CatConceptPriceDO doRow = (CatConceptPriceDO)i.next();
            DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
        }
    }
    
 
    public static List getUnitDescription(Connection con) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );
        for (Iterator i = DataAccessObject.select(GET_UNIT_DESCRIPTION, lParams, con, new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatConceptsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
  
   private static final String GET_UNIT_DESCRIPTION =
    "SELECT UNIT_ID, CON_DESCRIPTION \n" + 
    "  FROM "+Constants.DO_SCHEMA+"."+"CAT_CONCEPTS \n" +
    "WHERE CON_STATUS = ? ";
    
    
    
    
    public static List getUnitDescriptionB(Connection con) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );
        for (Iterator i = DataAccessObject.select(GET_UNIT_DESCRIPTIONB, lParams, con, new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatConceptUnitDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    private static final String GET_UNIT_DESCRIPTIONB =
    "SELECT UNIT_ID, UNIT_DESCRIPTION \n" + 
    "  FROM "+Constants.DO_SCHEMA+"."+"CAT_CONCEPT_UNIT \n" +
    "WHERE UNIT_STATUS = ? ";
    

  /* private static final String GET_UNIT_DESCRIPTION =
    "SELECT CCU.UNIT_ID, CCU.UNIT_DESCRIPTION \n" + 
    "  FROM "+Constants.DO_SCHEMA+"."+"CAT_CONCEPT_UNIT CCU \n" +
    "  INNER JOIN "+Constants.DO_SCHEMA+"."+"CAT_CONCEPTS CC \n" +
    "  ON (CC.UNIT_ID=CCU.UNIT_ID)";*/
}
