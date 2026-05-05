package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class ClientsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.ClientsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CLIENTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CLNID = "CLN_ID";
    private static final String CLNNAME = "CLN_NAME";
    private static final String CLNAPPAT = "CLN_LNAME_1";
    private static final String CLNAPMAT = "CLN_LNAME_2";
    private static final String CLNRFC = "CLN_RFC";
    private static final String CLNCURP = "CLN_CURP";
    private static final String CLNTYPE = "CLN_TYPE";
    private static final String CLNTEL = "CLN_TEL";
    private static final String CLNTEL2 = "CLN_TEL_2";
    private static final String CLNTELCEL = "CLN_TEL_CEL";
    private static final String CLNEMAIL = "CLN_EMAIL";
    private static final String CLNDIRFIS = "CLN_FISCAL_ADDR";
    private static final String CLNSTATUS = "CLN_STATUS";
    private static final String CLN_ADDRESS = "CLN_ADDRESS";
    private static final String CLN_BDAY = "CLN_BDAY"; /*para fecha de nacimiento del cliente*/
    private static final String RZN_ID = "RZN_ID";
    private static final String CLN_FEASIBILITY = "CLN_FEASIBILITY";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String CLNFISCSTREET="CLN_FISC_STREET";
    private static final String CLNFISCSTREETNUM="CLN_FISC_STREET_NUM";
    private static final String CLNFISCINTNUM="CLN_FISC_INT_NUM";
    private static final String CLNFISCZIPCODE="CLN_FISC_ZIP_CODE";
    private static final String CLNFISCRESIDZONE="CLN_FISC_RESID_ZONE";
    private static final String CLNFISCCITY="CLN_FISC_CITY";
    private static final String CLNFISCSTATE="CLN_FISC_STATE";
    private static final String CFDI_USE="CFDI_USE";
    private static final String CFDI_REGIMEN="CFDI_REGIMEN"; 
    private static final String CFDI_PAIS_RESFISC="CFDI_PAIS_RESFISC";
    
    private static final String[] fields = 
    { CLNID, CLNNAME, CLNAPPAT, CLNAPMAT, CLNRFC, CLNCURP, CLNTYPE, CLNTEL, 
      CLNTEL2, CLNTELCEL, CLNEMAIL, CLNDIRFIS, CLNSTATUS, CLN_ADDRESS, CLN_BDAY, RZN_ID, 
      CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, 
      CLN_FEASIBILITY,CLNFISCSTREET,CLNFISCSTREETNUM,CLNFISCINTNUM,CLNFISCZIPCODE,
      CLNFISCRESIDZONE,CLNFISCCITY,CLNFISCSTATE,CFDI_USE,CFDI_REGIMEN,CFDI_PAIS_RESFISC};

    private HashMap pk;

    public String getDOSchema() {
        return DO_SCHEMA;
    }

    public String getDOTable() {
        return DO_TABLE;
    }

    public String getDOScTab() {
        return DO_SCTAB;
    }

    public String getClassName() {
        return CLASS_NAME;
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setClnId(Long.parseLong((String)pk.get(CLNID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CLNID, new Long(getClnId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ClientsDO());
    }

    public void setClnId(long clnId) {
        put(CLNID, new Double(clnId));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLNID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setClnBday(Date clnBday){
        put(CLN_BDAY, clnBday);
    }
    
    public Date getClnBday(){
        Date lTmp = (Date)get(CLN_BDAY);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setClnName(String clnName) {
        put(CLNNAME, clnName);
    }

    public String getClnName() {
        return (String)get(CLNNAME);
    }

    public void setClnApPat(String clnApPat) {
        put(CLNAPPAT, clnApPat);
    }

    public String getClnApPat() {
        return (String)get(CLNAPPAT);
    }

    public void setClnApMat(String clnApMat) {
        put(CLNAPMAT, clnApMat);
    }

    public String getClnApMat() {
        return (String)get(CLNAPMAT);
    }

    public void setClnRFC(String clnRFC) {
        put(CLNRFC, clnRFC);
    }

    public String getClnRFC() {
        return (String)get(CLNRFC);
    }

    public void setClnCURP(String clnCURP) {
        put(CLNCURP, clnCURP);
    }

    public String getClnCURP() {
        return (String)get(CLNCURP);
    }

    public void setClnType(String clnType) {
        put(CLNTYPE, clnType);
    }

    public String getClnType() {
        return (String)get(CLNTYPE);
    }

    public void setClnTel(String clnTel) {
        put(CLNTEL, clnTel);
    }

    public String getClnTel() {
        return (String)get(CLNTEL);
    }

    public void setClnTel2(String clnTel2) {
        put(CLNTEL2, clnTel2);
    }

    public String getClnTel2() {
        return (String)get(CLNTEL2);
    }

    public void setClnTelcel(String clnTelcel) {
        put(CLNTELCEL, clnTelcel);
    }

    public String getClnTelcel() {
        return (String)get(CLNTELCEL);
    }

    public void setClnEMail(String clnEMail) {
        put(CLNEMAIL, clnEMail);
    }

    public String getClnEMail() {
        return (String)get(CLNEMAIL);
    }

    public void setClnDirFis(String clnDirFis) {
        put(CLNDIRFIS, clnDirFis);
    }

    public String getClnDirFis() {
        return (String)get(CLNDIRFIS);
    }

    public void setClnStatus(String clnStatus) {
        put(CLNSTATUS, clnStatus);
    }

    public String getClnStatus() {
        return (String)get(CLNSTATUS);
    }

    public void setClnAddress(String clnAddress) {
        put(CLN_ADDRESS, clnAddress);
    }

    public String getClnAddress() {
        return (String)get(CLN_ADDRESS);
    }

    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public Date getCreatedDateTime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        put(CREATED_DATETIME, createdDateTime);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDateTime(Date lastUpdateDate) {
        put(LAST_UPDATE_DATETIME, lastUpdateDate);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public void setClnFeasibility(long clnFeasibility) {
        put(CLN_FEASIBILITY, new Double(clnFeasibility));
    }

    public long getClnFeasibility() {
        Double lTmp = (Double)get(CLN_FEASIBILITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
 
 
    public void setClnFiscStreet(String clnCalle) {
        put(CLNFISCSTREET, clnCalle);
    }

    public String getClnFiscStreet() {
        return (String)get(CLNFISCSTREET);
    }   
   
    public void setClnFiscStreetNum(String clnNumExt) {
        put(CLNFISCSTREETNUM, clnNumExt);
    }

    public String getClnFiscStreetNum() {
        return (String)get(CLNFISCSTREETNUM);
    }  
    
    public void setClnFiscIntNum(String clnNumInt) {
        put(CLNFISCINTNUM, clnNumInt);
    }

    public String getClnFiscIntNum() {
        return (String)get(CLNFISCINTNUM);
    }  
    
    public void setClnFiscZipCode(String clnCP) {
        put(CLNFISCZIPCODE, clnCP);
    }

    public String getClnFiscZipCode() {
        return (String)get(CLNFISCZIPCODE);
    }  
    
    public void setClnFiscResidZone(String clnColonia) {
        put(CLNFISCRESIDZONE, clnColonia);
    }

    public String getClnFiscResidZone() {
        return (String)get(CLNFISCRESIDZONE);
    } 

    public void setClnFiscCity(String clnCiudad) {
        put(CLNFISCCITY, clnCiudad);
    }

    public String getClnFiscCity() {
        return (String)get(CLNFISCCITY);
    } 
    
    public void setClnFiscState(String clnEstado) {
        put(CLNFISCSTATE, clnEstado);
    }

    public String getClnFiscState() {
        return (String)get(CLNFISCSTATE);
    } 
    public void setClnCfdiUse(String clnCfdiUse) {
        put(CFDI_USE, clnCfdiUse);
    }

    public String getClnCfdiUse() {
        return (String)get(CFDI_USE);
    }
    
     public void setClnCfdiRegimen(String clnCfdiRegimen) {
         put(CFDI_REGIMEN, clnCfdiRegimen);
     }
     
    public String getClnCfdiRegimen(){
        return (String)get(CFDI_REGIMEN);
    }
    
    public void setClnCvePaisCfdi(String clnCfdiPaisResFisc) {
        put(CFDI_PAIS_RESFISC, clnCfdiPaisResFisc);
    }

    public String getClnCvePaisCfdi() {
        return (String)get(CFDI_PAIS_RESFISC);
    }
    public void setCfdiRegimen(String cfdiRegimen) {
        put(CFDI_REGIMEN, cfdiRegimen);
    }
    
    public String getCfdiRegimen() {
        return (String)get(CFDI_REGIMEN);
    }
  
}
