package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.InvoiceSystemVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class InvoiceSystemDAO extends DataAccessObject {
    private static final InvoiceSystemDO InSys = new InvoiceSystemDO();

    public InvoiceSystemDAO() {
    }

    public static List select(InvoiceSystemDO doFilter, InvoiceSystemDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(InSys, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(InvoiceSystemDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(InvoiceSystemDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(InvoiceSystemDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(InSys, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(InSys, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(InvoiceSystemDO doNewVal, InvoiceSystemDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    public static List getStatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.ACTIV, 
                               Constants.ACTIV));
        lRet.add(new ComboBean(Constants.INACTIV, 
                               Constants.INACTIV));
        return lRet;
    }
    
    public static List getOrientacion() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.OTE, 
                               Constants.OTE));
        lRet.add(new ComboBean(Constants.PTE, 
                               Constants.PTE));
        lRet.add(new ComboBean(Constants.NTE, 
                               Constants.NTE));
        lRet.add(new ComboBean(Constants.SURR, 
                               Constants.SURR));
        return lRet;
    }
    
    public static List getTipoCalle() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("CALLE", 
                               "CALLE"));
        lRet.add(new ComboBean("AV.", 
                               "AVENIDA"));
        lRet.add(new ComboBean("BLVD.", 
                               "BOULEVARD"));
        lRet.add(new ComboBean("CALLEJON", 
                               "CALLEJON"));
        lRet.add(new ComboBean("CARRETERA", 
                               "CARRETERA"));
        return lRet;
    }
    
    private static final String GET_DAT = 
    "SELECT INSYS_ID,INSYS_DESCRIPTION, INSYS_STATUS, NOMBRE_EMPRESA, COMPANY_STREET, COMPANY_ADDRESS,\n" + 
    "        COMPANY_CP, COMPANY_REZID_ZONE, RFC_COMPANY, EXECUTE_CITY, COMPANY_COUNTRY,\n" + 
    "        COMPANY_EXT_NUM_COL, COMPANY_EXT_NUMBER, BANK_REFERENCE, INVOICE_MESSAGE1,\n" + 
    "        REGIMEN_SAT, COMPANY_SLOGAN,NOM_UBICACION_SIST, COMPANY_STATE, COMPANY_EMERGENCY, COMPANY_TEL,\n" + 
    "        CEDULA_IMAGE_PATH, LOGO_IMAGE_PATH, COMPANY_CP2, SUB_LOCATION \n" + 
    "FROM INVOICE_SYSTEM\n" + 
    "WHERE 1=1 ";
    
    public static List getDatos(InvoiceSystemVO voFilter) throws SQLException {
       List lRet = new ArrayList();
       String sSQL = GET_DAT;
       List lFilter = new ArrayList();
       String sTmp = "";
       sTmp = voFilter.getNombreEmpresa();
       if (sTmp != null) {
           sSQL += " AND UPPER(NOMBRE_EMPRESA) like '%'||UPPER(?)||'%' ";
           lFilter.add(sTmp);
       }
       
       sTmp = voFilter.getCompanyAddress();
       if (sTmp != null) {
           sSQL += " AND UPPER(COMPANY_ADDRESS) like '%'||UPPER(?)||'%' ";
           lFilter.add(sTmp);
       }
       
       sTmp = voFilter.getCompanyStreet();
       if (sTmp != null) {
           sSQL += " AND UPPER(COMPANY_STREET) like '%'||UPPER(?)||'%' ";
           lFilter.add(sTmp);
       }
       sTmp = voFilter.getCompanyExtNumber();
       if (sTmp != null) {
           sSQL += " AND COMPANY_EXT_NUMBER= ? ";
           lFilter.add(sTmp);
       }
       sTmp = voFilter.getCompanyExtNumCol();
       if (sTmp != null) {
           sSQL += " AND COMPANY_EXT_NUM_COL= ?";
           lFilter.add(sTmp);
       }
       
        sTmp = voFilter.getCompanyRezidZone();
        if (sTmp != null) {
            sSQL += " AND UPPER(COMPANY_REZID_ZONE) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getExecuteCity();
        if (sTmp != null) {
            sSQL += " AND UPPER(EXECUTE_CITY) = UPPER(?) ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getCompanyState();
        if (sTmp != null) {
            sSQL += " AND UPPER(COMPANY_STATE) = UPPER(?) ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getCompanyCountry();
        if (sTmp != null) {
            sSQL += " AND UPPER(COMPANY_COUNTRY) = UPPER(?) ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getCompanyCp();
        if (sTmp != null) {
            sSQL += " AND UPPER(COMPANY_CP) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getRfcCompany();
        if (sTmp != null) {
            sSQL += " AND RFC_COMPANY= ? ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getCompanyEmergency();
        if (sTmp != null) {
            sSQL += " AND UPPER(COMPANY_EMERGENCY) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getCompanyTel();
        if (sTmp != null) {
            sSQL += " AND  UPPER(COMPANY_TEL) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getCedulaImagePath();
        if (sTmp != null) {
            sSQL += " AND UPPER(CEDULA_IMAGE_PATH) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getLogoImagePath();
        if (sTmp != null) {
            sSQL += " AND UPPER(LOGO_IMAGE_PATH) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        
        sTmp = voFilter.getInsysDescription();
        if (sTmp != null) {
            sSQL += " AND UPPER(INSYS_DESCRIPTION ) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        
        sTmp = voFilter.getNomUbicacionSist();
        if (sTmp != null) {
            sSQL += " AND UPPER(NOM_UBICACION_SIST) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getBankReference();
        if (sTmp != null) {
            sSQL += " AND UPPER(BANK_REFERENCE) like '%'||UPPER(?)||'%' ";
            lFilter.add(sTmp);
        }
       
       sTmp = voFilter.getInsysStatus();
       if (sTmp != null) {
           sSQL += " AND INSYS_STATUS= ? ";
           lFilter.add(sTmp);
       }
       
      
       
       try {

           for (Iterator i = 
                select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                i.hasNext(); )
               lRet.add(InvoiceSystemVO.buildFromDO((HashMap)i.next()));
       } catch (SQLException e) {
           throw e;
       }
      return lRet;
    }
    
    private static final String busqSQL2 = 
    "SELECT INSYS_ID,INSYS_DESCRIPTION, INSYS_STATUS, NOMBRE_EMPRESA, COMPANY_STREET, COMPANY_ADDRESS, \n" + 
    "            COMPANY_CP, COMPANY_REZID_ZONE, RFC_COMPANY, EXECUTE_CITY, COMPANY_COUNTRY, \n" + 
    "            COMPANY_EXT_NUM_COL, COMPANY_EXT_NUMBER, SUBSTR(BANK_REFERENCE,5) BANK_REFERENCE, INVOICE_MESSAGE1, \n" + 
    "            REGIMEN_SAT, COMPANY_SLOGAN,NOM_UBICACION_SIST, COMPANY_STATE, SUBSTR(COMPANY_EMERGENCY, 6) COMPANY_EMERGENCY, SUBSTR(COMPANY_TEL,6) COMPANY_TEL, \n" + 
    "            CEDULA_IMAGE_PATH, LOGO_IMAGE_PATH, COMPANY_CP2, SUB_LOCATION, OPCION_PAGO_PATH, CONTACT_EMAIL  \n" + 
    "    FROM INVOICE_SYSTEM \n" + 
    "    WHERE 1=1 AND INSYS_ID= ?";
    
    public static List getBusq2 (InvoiceSystemVO voFilter) throws SQLException, 
                                                     SCAException {
        String sSQL = busqSQL2;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        
            lFilter.add(new Long(voFilter.getInsysId()));
       
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(InvoiceSystemVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    public static List getD(InvoiceSystemDO filtro) throws SQLException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        lFilter.add(new Long(filtro.getInsysId()));
        
       
            
           lRet = DataAccessObject.select(busqSQL2,lFilter,null,new ConnectorVO());
        
           
            return lRet;
    }
    
    
    private static final String insys = 
    "select insys_id, insys_description from invoice_system order by insys_description ";
    
    public static List getInsys() throws SQLException {
        List lRet = new ArrayList();
                for (Iterator i = 
                     DataAccessObject.select(insys, null, new ConnectorVO()).iterator(); 
                     i.hasNext(); ) {
                    lRet.add(InvoiceSystemVO.buildFromDO((HashMap)i.next()));
                }
           
        return lRet;
    }
}
