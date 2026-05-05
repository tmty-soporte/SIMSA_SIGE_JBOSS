package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.CatConceptPriceVO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatRangesDO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatConceptPriceDAO extends DataAccessObject {
    private static final CatConceptPriceDO CatConceptPrice = 
        new CatConceptPriceDO();

    public CatConceptPriceDAO() {
    }

    public static List select(CatConceptPriceDO doFilter, 
                              CatConceptPriceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConceptPrice, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptPriceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatConceptPriceDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConceptPrice, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptPriceVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatConceptPriceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatConceptPriceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatConceptPrice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatConceptPrice, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatConceptPriceDO doNewVal, 
                             CatConceptPriceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


    /**
     * Con este query se obtiene la descripcion de las tarifas mediante el ID de la tarifa
     * de la tabla CAT_RATES
     */
    public static final String GET_TARIFA_SQL = 
        "SELECT RTE_DESCRIPTION FROM CAT_RATES WHERE RTE_ID = ?";

    public static String getObtenerTarifa(long rteId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(rteId));
        List lTmp = 
            DataAccessObject.select(GET_TARIFA_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("RTE_DESCRIPTION");
        } else
            return null;
    }

    /**
     * Con la funcion getObtenerConcepto se obtiene el concepto que se puede modificar es decir, si se tiene
     * CON_INCREMENTAL_PRICE=1 se puede incrementar en otro periodo, dicho de otra manera los conceptos que 
     * son de rango unico no se pueden incrementar en el futuro.
     */
    public static final String GET_CONCEPTO_SQL = 
        "SELECT to_char(CON_ID) CON_ID,CON_DESCRIPTION FROM CAT_CONCEPTS WHERE CON_INCREMENTAL_PRICE=1 ";

    public static List getObtenerConcepto() throws SQLException {
        List lTmp = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(GET_CONCEPTO_SQL, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("CON_ID").toString(), 
                              (String)hmTmp.get("CON_DESCRIPTION"));
            lTmp.add(cbTmp);

        }
        return lTmp;
    }


    /*public static final String SET_DELETEPRICE_SQL =
    "DELETE FROM  CAT_CONCEPT_PRICE WHERE  CCC_PERIOD = ?   AND ((CON_ID, RTE_ID, RAN_ID) "+
    " IN( select CON_ID,  RTE_ID, RAN_ID from CAT_CONCEPT_PRICE WHERE   RTE_ID = ? "   +//         --- OJO
    "  AND     CCC_PERIOD = ?  ))   ";
    public static void borrar4dupliclacion(String periodo2, String tarifa,
                                           String periodo1 ,Connection con
                                           ) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(periodo2));
        lParams.add(new Long(tarifa));
        lParams.add(new String(periodo1));
        if (periodo2.length() != 4) {
            DataAccessObject.executeUpdate(SET_DELETEPRICE_SQL,lParams, con);
        }
    }
*/

    /**
     * Este query se utiliza para hacer la duplicación de un periodo base  a uno siguiente
     */
    public static final String SET_INSERTPRICE_SQL = 
        " INSERT INTO CAT_CONCEPT_PRICE " + 
        " (CON_ID, RTE_ID, RAN_ID, CCP_PRICE, CCP_PERCENT_TAX1, CCP_PERCENT_TAX2, CCP_PERCENT_TAX3, CCP_TERM, CCP_FLAG_TERM , " + 
        " CCP_FLAG_DISCOUNT, CCP_FLAG_PRICE, CCP_FLAG_QUANTITY, CCP_FLAG_MINIMUM, CCC_PERIOD ) " + 
        " SELECT  CCP.CON_ID, CCP.RTE_ID, CCP.RAN_ID," + 
        " DECODE(CC.CON_INCREMENTAL_PRICE,1,ROUND(CCP.CCP_PRICE * (1 + ( ? / 100 )),2),CCP.CCP_PRICE), CCP.CCP_PERCENT_TAX1, CCP.CCP_PERCENT_TAX2, " + 
        " CCP.CCP_PERCENT_TAX3, CCP.CCP_TERM, CCP.CCP_FLAG_TERM, CCP.CCP_FLAG_DISCOUNT, CCP.CCP_FLAG_PRICE, CCP.CCP_FLAG_QUANTITY, " + 
        " CCP.CCP_FLAG_MINIMUM,  ? " + 
        " FROM CAT_CONCEPT_PRICE CCP INNER JOIN CAT_CONCEPTS CC ON (CCP.CON_ID=CC.CON_ID) " + 
        " WHERE  CCP.RTE_ID= ? AND CCP.CCC_PERIOD= ? ";

    /**
     * @param porcentaje .- porcentaje a incrementar en el siguiente periodo
     * @param periodo2 .- periodo nuevo a incrementar
     * @param tarifa .- tarifa en la cual se realizara la duplicación
     * @param periodo1 .- periodo base el cual se tomará para hacer el incremento
     * @param con .- conexión
     * @throws SQLException
     * 
     * Con esta función se hace la inserción del nuevo periodo a duplicar en base de un periodo
     * anterior llamado periodo base
     */
    public static void insertar4dupliclacion(String porcentaje, 
                                             String periodo2, String tarifa, 
                                             String periodo1,List lConceptos, 
                                             Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Double(porcentaje));
        lParams.add(new String(periodo2));
        lParams.add(new Long(tarifa));
        lParams.add(new String(periodo1));
        String sSQL = SET_INSERTPRICE_SQL;
        for(int i = 0;i < lConceptos.size();i++){
            if(i == 0){
                sSQL += "AND CCP.CON_ID in (?";
            }else{
                sSQL += ",?";
            }
            lParams.add(new Long(((CatConceptsDO)lConceptos.get(i)).getConId()));
            if(i == lConceptos.size()-1){
                sSQL += ")";
            }
        }
        if (periodo2.length() != 4) {
            DataAccessObject.executeUpdate(sSQL, lParams, con, 
                                           new ConnectorVO());
        }
    }

    /**
     * Este query obtiene la información necesaria a desplegar en el grid
     * de la tabla CAT_CONCEPT_PRICE
     */
    public static final String GET_PRECIOCONCEPTO_SQL = 
        "SELECT CC.CON_ID,CR.RAN_DESCRIPTION,CC.CON_DESCRIPTION,CCP.RTE_ID,CCP.RAN_ID,CCP.CCP_PRICE, CC.CON_TYPE, CCP.CCP_PERCENT_TAX1," +
        "       CCP.CCP_PERCENT_TAX2,CCP.CCP_PERCENT_TAX3, CCP_FLAG_PRICE, CCP_FLAG_QUANTITY, CCP_FLAG_TERM, CCP_FLAG_MINIMUM  " +
        "FROM CAT_CONCEPT_PRICE CCP " + 
        "INNER JOIN CAT_CONCEPTS  CC ON(CC.CON_ID = CCP.CON_ID) " + 
        "INNER JOIN CAT_RANGES CR ON(CR.RAN_ID = CCP.RAN_ID) " + 
        "WHERE CCC_PERIOD= ? AND CCP.RTE_ID = ? AND CC.CON_ID=? ORDER BY CR.RAN_MIN_VAL ASC ";

    /**
     * @param periodo .- periodo en el que se realiza la busqueda
     * @param rteId .- tarifa que sirve como parametro en la busqueda
     * @param conId .- concepto que se quiere buscar
     * @return
     * @throws SQLException
     * 
     * Esta funcion nos trae una lista de los datos que se necesitan desplegar en el grid donde se podra editar el precio
     * del concepto deseado.
     */
    public static List getObtenerPrecioConcepto(String periodo, long rteId, 
                                                long conId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(periodo));
        lParams.add(new Long(rteId));
        lParams.add(new Long(conId));
        List lTmp = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(GET_PRECIOCONCEPTO_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lTmp.add(CatConceptPriceVO.buildFromDO((HashMap)it.next()));
        }
        return lTmp;
    }


    public static void updateCatConceptPrice(List lista, 
                                             Connection conGlobal) throws SCAException {
        try {
            for (Iterator i = lista.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof CatConceptPriceDO) {
                    CatConceptPriceDO doTmp = (CatConceptPriceDO)obj;
                    CatConceptPriceDO doFilter = new CatConceptPriceDO();
                    doFilter.setRanId(doTmp.getRanId());
                    doFilter.setRteId(doTmp.getRteId());
                    doFilter.setCccPeriod(doTmp.getCccPeriod());
                    doFilter.setConId(doTmp.getConId());
                    CatConceptPriceDO doMov = new CatConceptPriceDO();
                    doMov.setCcpPrice(doTmp.getCcpPrice());
                    CatConceptPriceDAO.update(doMov, doFilter, conGlobal);
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }

    /**
     * Con este query se obtienen los periodos anteriores al periodo
     * que se requiera.
     */
    public static final String GET_PERIODOS_ANTERIORES_SQL = 
        "SELECT ccc_period FROM CAT_CONCEPT_PRICE WHERE ccc_period  < ? " +
        "GROUP BY CCC_period ORDER BY ccc_period DESC";

    /**
     * @return
     * @throws SQLException
     * Esta funcion sirve para obtener todas las tarifas que faltan por duplicar dependiendo del periodo
     * y dichas tarifas siempre se estan acualizando dependiendo si cambia el periodo a duplicar
     */
    public static List getPeriodosAnteriores(String periodo) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(periodo);
        for (Iterator it = 
             DataAccessObject.select(GET_PERIODOS_ANTERIORES_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lTmp.add(new ComboBean(hmTmp.get("CCC_PERIOD").toString(),hmTmp.get("CCC_PERIOD").toString()));
        }
        return lTmp;
    }
    
    /**
     * Con este query se obtienen las tarifas que faltan de duplicar del periodo
     * que se requiera.
     */
    public static final String GET_TARIFAS_SQL = 
        "SELECT tbl.rte_id,(SELECT rte_description FROM cat_rates WHERE rte_id = tbl.rte_id) rte_description " + 
        "FROM CAT_CONCEPT_PRICE tbl " + 
        "WHERE tbl.ccc_period  = ? AND (SELECT rte_status FROM cat_rates WHERE rte_id = tbl.rte_id) = ?" + 
        "GROUP BY tbl.rte_id ORDER BY tbl.rte_id ASC";

    /**
     * @return
     * @throws SQLException
     * Esta funcion sirve para obtener todas las tarifas que faltan por duplicar dependiendo del periodo
     * y dichas tarifas siempre se estan acualizando dependiendo si cambia el periodo a duplicar
     */
    public static List getTarifasPeriodo(String periodo) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(periodo);
        lParams.add(Constants.ACTIV);
        for (Iterator it = 
             DataAccessObject.select(GET_TARIFAS_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
                lTmp.add(CatRatesDO.buildFromDO((HashMap)it.next()));
        }
        return lTmp;
    }
    
    /**
     * Con este query se obtienen los conceptos que tiene la tarifa
     */
    public static final String GET_CONCEPTOS_SQL = 
        "SELECT con_id " + 
        "FROM CAT_CONCEPT_PRICE tbl " + 
        "WHERE tbl.ccc_period  = ? AND rte_id = ? " + 
        "GROUP BY con_id";

    /**
     * @return
     * @throws SQLException
     * Esta funcion sirve para obtener todas las tarifas que faltan por duplicar dependiendo del periodo
     * y dichas tarifas siempre se estan acualizando dependiendo si cambia el periodo a duplicar
     */
    public static List getConceptos(String periodo,long tarifa) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(periodo);
        lParams.add(new Long(tarifa));
        for (Iterator it = 
             DataAccessObject.select(GET_CONCEPTOS_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
                lTmp.add(CatConceptsDO.buildFromDO((HashMap)it.next()));
        }
        return lTmp;
    }


    /**
     * query que sirve para verificar que existen datos en ese periodo y tarifa
     */
    public static final String GET_PERIODOBASEEXISTE_SQL = 
        "SELECT * FROM CAT_CONCEPT_PRICE WHERE CCC_PERIOD= ? AND RTE_ID = ?";

        /**
         * @param periodo .- este es el periodo base
         * @param tarifa .- tarifa que se busca en el periodo base
         * @return .- regresa verdadero o falso dependiendo si existen datos
         * @throws SQLException
         * 
         * Esta funcion sirve para verificar si existe el periodo base, tambien dependiendo de la tarifa
         */
        public static boolean getPeriodoExistente(String periodo, 
                                                  long tarifa) throws SQLException {
            List lParams = new ArrayList();
            List lTmp = new ArrayList();
            lParams.add(new String(periodo));
            lParams.add(new Long(tarifa));
            for (Iterator it = 
                 DataAccessObject.select(GET_PERIODOBASEEXISTE_SQL, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                lTmp.add(CatConceptPriceVO.buildFromDO((HashMap)it.next()));
                if (lTmp.size() > 0)
                    return true;
            }
            return false;
        }
        
        
        /**
         * Con este query se obtienen los conceptos activos
         * que se requiera.
         */
        public static final String GET_CONCEPTOS_ID_DESC = 
            " SELECT CON_ID,CON_DESCRIPTION FROM CAT_CONCEPTS WHERE CON_STATUS=? AND CON_TYPE_CHARGING IN (?,?) ORDER BY CON_DESCRIPTION ";


        /**
         * @param activo .- Estatus del concepto
         * @param chargin2 .- tarifa variable , rango unico
         * @param chargin3 .- tarifa variable, rango variable
         * @return .- Lista de Conceptos
         * @throws SQLException
         */
        public static List getConceptos(String activo,long chargin2,long chargin3) throws SQLException {
            List lParams = new ArrayList();
            List lTmp = new ArrayList();
            lParams.add(activo);
            lParams.add(new Long(chargin2));
            lParams.add(new Long(chargin3));
            for (Iterator it = 
                 DataAccessObject.select(GET_CONCEPTOS_ID_DESC, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                lTmp.add(CatConceptsDO.buildFromDO((HashMap)it.next()));
            }
            return lTmp;
        }
        
        
        /**
         * Con este query se obtienen las tarifas activos
         * que se requiera.
         */
        public static final String GET_TARIFAS_ID_DESC = 
            " SELECT RTE_ID, RTE_DESCRIPTION FROM CAT_RATES WHERE RTE_STATUS = ? ORDER BY RTE_DESCRIPTION";


        /**
         * @param  status .- Estatus de la tarifa
         * @return .- Lista de Conceptos
         * @throws SQLException
         */
        public static List getTarifas(String status) throws SQLException {
            List lParams = new ArrayList();
            List lTmp = new ArrayList();
            lParams.add(status);
            for (Iterator it = 
                 DataAccessObject.select(GET_TARIFAS_ID_DESC, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                lTmp.add(CatRatesDO.buildFromDO((HashMap)it.next()));
            }
            return lTmp;
        }

        
        /**
         * Con este query se obtienen las tarifas activos
         * que se requiera.
         */
        public static final String GET_CHARGING = 
            " SELECT CON_TYPE_CHARGING FROM CAT_CONCEPTS WHERE CON_ID = ?";

        public static final String GET_RANGES = "SELECT RAN_ID RAN_ID, RAN_DESCRIPTION FROM CAT_RANGES WHERE RAN_STATUS = ? ";

        //SELECT RAN_ID, RAN_DESCRIPTION FROM CAT_RANGES WHERE RAN_STATUS = 'ACTIVO'

        /**
         * @param  concepto .- Concepto
         * @return .- Lista de Conceptos
         * @throws SQLException
         */
        public static List getRangos(long concepto,String status,long idRanUnico, long conFlagBloque, long rteBillingType) throws SQLException {
        String rangos="";
            List lParams = new ArrayList();
            List lParamsRange = new ArrayList();
            List lTmp = new ArrayList();
            lParams.add(new Long(concepto));
            lParamsRange.add(status);
             CatConceptsDO doTmp  = (CatConceptsDO)CatConceptsDO.buildFromDO((HashMap)DataAccessObject.select(GET_CHARGING, lParams, null, new ConnectorVO()).get(0));
               if(doTmp.getConTypeCharching() == 2){
                  lParamsRange.add(new Long(idRanUnico));
                  rangos = GET_RANGES+"AND RAN_ID = ? ";
               }
                if(doTmp.getConTypeCharching() == 3){
                  rangos = GET_RANGES;
                }
                //Se agrega el filtro para mostrar los rangos correspondientes.
                rangos += " AND BILLING_TYPE_ID = ? ";
                if( rteBillingType != Constants.RTE_FACTURA_NORMAL_ID && conFlagBloque == Constants.CON_FACTURA_BLOQUE_FLAG){
                    lParamsRange.add( new Long( rteBillingType ) );
                }else{
                    lParamsRange.add(new Long(Constants.RTE_FACTURA_NORMAL_ID));
                }
                    
                lTmp = DataAccessObject.select(rangos,lParamsRange,null,new ConnectorVO());
                
            return lTmp;
        }
        
        public static List getRangoInicial() throws SQLException {
             CatRangesDO doTmp = new CatRangesDO();
             List lTmp = new ArrayList();
             doTmp.setRanId(-1);
             doTmp.setRanDescription("");
             lTmp.add(0,doTmp);
            return lTmp;
        }

        public static void insertar4PrecioConcepto(CatConceptPriceDO doTmp, 
                                                 Connection con) throws SQLException {
                DataAccessObject.insert(doTmp, con, 
                                               new ConnectorVO());    
        }
        
        private static final String GET_BILLING_TYPE_RTE =
        "SELECT BILLING_TYPE_ID FROM CAT_RATES WHERE RTE_ID = ? ";
        
        public static long getBillingTypeRte(String rteId)throws SQLException{
            List lParams = new ArrayList();
            lParams.add(rteId);
            return ((Double)((HashMap)((List)DataAccessObject.select(GET_BILLING_TYPE_RTE, lParams, null, new ConnectorVO())).get(0)).get("BILLING_TYPE_ID")).longValue();
        }
}


