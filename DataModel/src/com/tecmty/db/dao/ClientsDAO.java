package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.ClientsVO;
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


public class ClientsDAO extends DataAccessObject {
    private static final ClientsDO Clients = new ClientsDO();
    private static Log log = LogFactory.getLog(ClientsDO.class);


    public ClientsDAO() {
    }

    public static List select(ClientsDO doFilter, ClientsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Clients, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ClientsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(ClientsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Clients, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ClientsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ClientsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ClientsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Clients, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Clients, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ClientsDO doNewVal, ClientsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String VO_CLIENTS_SQL = 
        "SELECT CLN_ID, CLN_NAME, CLN_LNAME_1, CLN_LNAME_2, CLN_STATUS, CLN_FISCAL_ADDR, CLN_RFC, CLN_CURP, CLN_TEL, CLN_TEL_2, CLN_TEL_CEL, CLN_EMAIL" + 
        "  FROM CLIENTS ";

    public static List getClientesVO(DataObject doFilter, 
                                     String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(VO_CLIENTS_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ClientsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        ClientsDO doTmp = (ClientsDO)doFilter;
        if (doTmp.getClnId() > 0)
            hmRet.put("cln_id", new Long(doTmp.getClnId()));
        if (doTmp.getClnName() != null && !doTmp.getClnName().equals(""))
            hmRet.put("cln_name", new String(doTmp.getClnName()));
        if (doTmp.getClnApPat() != null && !doTmp.getClnApPat().equals(""))
            hmRet.put("cln_lname_1", new String(doTmp.getClnApPat()));
        if (doTmp.getClnApMat() != null && !doTmp.getClnApMat().equals(""))
            hmRet.put("cln_lname_2", new String(doTmp.getClnApMat()));
        if (doTmp.getClnStatus() != null && !doTmp.getClnStatus().equals(""))
            hmRet.put("cln_status", new String(doTmp.getClnStatus()));
        if (doTmp.getClnDirFis() != null && !doTmp.getClnDirFis().equals(""))
            hmRet.put("cln_fiscal_addr", new String(doTmp.getClnDirFis()));
        if (doTmp.getClnRFC() != null && !doTmp.getClnRFC().equals(""))
            hmRet.put("cln_rfc", new String(doTmp.getClnRFC()));
        if (doTmp.getClnCURP() != null && !doTmp.getClnCURP().equals(""))
            hmRet.put("cln_curp", new String(doTmp.getClnCURP()));
        if (doTmp.getClnTel() != null && !doTmp.getClnTel().equals(""))
            hmRet.put("cln_tel", new String(doTmp.getClnTel()));
        if (doTmp.getClnTel2() != null && !doTmp.getClnTel2().equals(""))
            hmRet.put("cln_tel_2", new String(doTmp.getClnTel2()));
        if (doTmp.getClnTelcel() != null && !doTmp.getClnTelcel().equals(""))
            hmRet.put("cln_tel_cel", new String(doTmp.getClnTelcel()));
        if (doTmp.getClnEMail() != null && !doTmp.getClnEMail().equals(""))
            hmRet.put("cln_email", new String(doTmp.getClnEMail()));
        if (doTmp.getClnType() != null && !doTmp.getClnType().equals(""))
            hmRet.put("cln_type", new String(doTmp.getClnType()));
        return hmRet;
    }

    private static final String SQL_GET_CLIENTS_ID = 
        "SELECT SEQ_CLIENTS.NEXTVAL CLN_ID FROM DUAL";

    public static long getClientesID() throws SQLException {
        return ((Double)((HashMap)select(SQL_GET_CLIENTS_ID, null, 
                                         new ConnectorVO()).get(0)).get("CLN_ID")).longValue();
    }

    private static final String datosCliente = 
        "Select cln_id, c.cln_fisc_street||' No.'||c.cln_fisc_street_num||decode(c.cln_fisc_int_num, null,'',' Int.'||c.cln_fisc_int_num)||' Col. '||c.cln_fisc_resid_zone||' C.P. '||c.cln_fisc_zip_code||' '||c.cln_fisc_city||', '||c.cln_fisc_state CLN_FISCAL_ADDR,C.CLN_NAME||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2) nombre, cln_rfc, DECODE(cfdireg.CVE_CFDI_REGIMEN,null,null,cfdireg.CVE_CFDI_REGIMEN||' - '||cfdireg.DESCRIPTION) cfdi_regimen " + 
        "from clients c \n" +
        "left join CAT_CFDI_REGIMEN cfdireg on (c.cfdi_regimen = cfdireg.CVE_CFDI_REGIMEN )\n" +
        "where cln_id=? ";

    public static List getCD(DataObject doFilter) throws SQLException {

        List lRet = new ArrayList();
        List lfilter = new ArrayList();
        ClientsVO doTmp = (ClientsVO)doFilter;
        lfilter.add(new Long(doTmp.getClnId()));
        for (Iterator i = 
             select(datosCliente, lfilter, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ClientsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    


    /** Metodo para regresar el codigo postal de la colonia
     * @params rznId = Identificador de la colonia*/
    public static String getCodigoPostal(String rznId) throws SCAException {

        List lcpcol = null;

        try {
            List lParams = new ArrayList();

            lParams.add(new Long(Long.parseLong(rznId.split("_")[0])));
            lcpcol = 
                    select("SELECT RZN_ZIP_CODE FROM CAT_RESIDENTIAL_ZONE WHERE RZN_ID=?", 
                           lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lcpcol.size() != 0) {

            HashMap hmRow = (HashMap)lcpcol.get(0);
            return (String)(hmRow).get("RZN_ZIP_CODE");
        } else
            return null;
    }
    public static String getState() throws SCAException {

        List lcpcol = null;

        try {
           
            lcpcol = 
                    select("select INSYS.SERVICE_STATE from invoice_system insys where 1 = 1 and INSYS.INSYS_ID = "+Constants.PROC_INVOICE_FLAG+"", 
                            null, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lcpcol.size() != 0) {

            HashMap hmRow = (HashMap)lcpcol.get(0);
            return (String)(hmRow).get("SERVICE_STATE");
        } else
            return null;
    }
    public static String getCity() throws SCAException {

        List lcpcol = null;

        try {
           
            lcpcol = 
                    select("select INSYS.SERVICE_CITY from invoice_system insys where 1 = 1 and INSYS.INSYS_ID = "+Constants.PROC_INVOICE_FLAG+"", 
                            null, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lcpcol.size() != 0) {

            HashMap hmRow = (HashMap)lcpcol.get(0);
            return (String)(hmRow).get("SERVICE_CITY");
        } else
            return null;
    }
   
    private static String QUERY_COLONIA_ID_SQL = 
        "SELECT (RZN_ID || '_' || RZN_NAME) KEY, RZN_NAME VALUE  FROM CAT_RESIDENTIAL_ZONE " + 
        "WHERE RZN_STATUS = '" + Constants.ACTIV + "' ORDER BY RZN_NAME ";
    
    public static List getColoniaId() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_COLONIA_ID_SQL, null, null, 
                                         null, new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            //lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }


    private static String QUERY_COLONIA_ID_SQL_EDIT = 
        "SELECT (RZN_ID || '_' || RZN_NAME) COLONIA  FROM CAT_RESIDENTIAL_ZONE " + 
        "WHERE  RZN_NAME = ? ";

    public static String getColoniaId(String name) {
       
        List lParams = new ArrayList();
        lParams.add(name);
        try {
            List lTmp = DataAccessObject.select(QUERY_COLONIA_ID_SQL_EDIT, lParams, null, new ConnectorVO());
            if(lTmp.size()>0){
                HashMap hmTmp = (HashMap)lTmp.get(0);
                String concat = (((String)hmTmp.get("COLONIA")));
                return concat;
            }
            else
                return "";
            //lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return null;
    }
    
    private static String QUERY_CFDI_USE_CVE_SQL = 
        "SELECT CVE_CFDI_USE KEY, (CVE_CFDI_USE || ' - ' || DESCRIPTION) VALUE   FROM CAT_CFDI_USE " + 
        "WHERE 1=1 ORDER BY CVE_CFDI_USE ASC";

    public static List getCveCfdiUse() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_CFDI_USE_CVE_SQL, null, null, 
                                         null, new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            //lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    private static String QUERY_CFDI_USE_CVE_BUSQ_SQL = 
        "SELECT CVE_CFDI_USE KEY, (CVE_CFDI_USE || ' - ' || DESCRIPTION) VALUE  FROM CAT_CFDI_USE " + 
        "WHERE 1=1 ORDER BY CVE_CFDI_USE ASC ";

    public static List getCveCfdiUseBusq() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_CFDI_USE_CVE_BUSQ_SQL, null, null, 
                                         null, new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
  
   
   //NUEVO COMBOBOX-CONSULTAR SQL CVE_REGIMEN
   
    private static String QUERY_CFDI_REGIMEN_CVE_SQL = 
        "SELECT CVE_CFDI_REGIMEN KEY, (CVE_CFDI_REGIMEN || ' - ' || DESCRIPTION) VALUE   FROM CAT_CFDI_REGIMEN " + 
        "WHERE 1=1 ORDER BY CVE_CFDI_REGIMEN ASC";

    public static List getCveCfdiRegimen() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_CFDI_REGIMEN_CVE_SQL, null, null, 
                                         null, new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean( Constants.FILTER_IS_NULL , ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    
    private static String QUERY_CFDI_REGIMEN_CVE_BUSQ_SQL = 
        "SELECT CVE_CFDI_REGIMEN KEY, (CVE_CFDI_REGIMEN || ' - ' || DESCRIPTION) VALUE  FROM CAT_CFDI_REGIMEN " + 
        "WHERE 1=1 ORDER BY CVE_CFDI_REGIMEN ASC ";
    

    public static List getCveCfdiRegimenBusq() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_CFDI_REGIMEN_CVE_BUSQ_SQL, null, null, 
                                         null, new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    

    public static List getCveCfdiCountry() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_CFDI_PAIS_CVE_SQL, null, null, 
                                         null, new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    
    
    private static String QUERY_CFDI_PAIS_CVE_SQL = 
        "SELECT CFDI_COUNTRY_CVE KEY, (CFDI_COUNTRY_CVE || ' - ' || DESCRIPTION) VALUE   FROM CAT_CFDI_COUNTRY\n" + 
        "        WHERE 1=1 ORDER BY CFDI_COUNTRY_CVE ASC";


    private static String QUERY_CFDI_PAIS_CVE__BUSQ_SQL = 
        "SELECT CFDI_COUNTRY_CVE KEY, (CFDI_COUNTRY_CVE || ' - ' || DESCRIPTION) VALUE   FROM CAT_CFDI_COUNTRY\n" + 
        "        WHERE 1=1 ORDER BY CFDI_COUNTRY_CVE ASC";

    public static List getCveCfdiCountryBusq() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_CFDI_PAIS_CVE__BUSQ_SQL, null, null, 
                                         null, new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

private static final String UPDATE_EMAIL_CLIENTS = 
        "UPDATE CLIENTS SET CLN_EMAIL=? WHERE CLN_ID=? ";

    public static int UpdateEmailClient(long clnId, String email, 
                                                Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(email);
        lParams.add(new Long(clnId));
        int iRet = 
            DataAccessObject.executeUpdate(UPDATE_EMAIL_CLIENTS, 
                                           lParams, conGlobal, 
                                           new ConnectorVO());
        return iRet;
    }

}
