package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class FeasibilitiesHeaderDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.FeasibilitiesHeaderDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "FEASIBILITIES_HEADER";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String FEA_ID = "FEA_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String NBHD_ID = "NBHD_ID";
    private static final String WORK_ID = "WORK_ID";
    private static final String BLD_ID = "BLD_ID";
    private static final String FHD_WORK_LOCATION = "FHD_WORK_LOCATION";
    private static final String FHD_WORK_DESCRIPTION = "FHD_WORK_DESCRIPTION";
    //private static final String FHD_BUILDER = "FHD_BUILDER";
    private static final String FHD_GROUND_SURFACE = "FHD_GROUND_SURFACE";
    private static final String FHD_METERS_CONSTRUCTION = 
        "FHD_METERS_CONSTRUCTION";
    private static final String FHD_LOTS_TOTAL = "FHD_LOTS_TOTAL";
    private static final String FHD_HOUSING_TOTAL = "FHD_HOUSING_TOTAL";
    private static final String FHD_PAYMENT_TERMS = "FHD_PAYMENT_TERMS";
    private static final String FHD_LOTS_INCLUDED_FEASIBILITY = 
        "FHD_LOTS_INCLUDED_FEASIBILITY";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    //para lo que ya tenia que se junto
    private static final String FOL_ID = "FOL_ID";
    private static final String FEA_DOWNPAYMENT = "FHD_DOWNPAYMENT";
    private static final String FEA_MONTHLY_PAYMENTS = "FHD_MONTHLY_PAYMENTS";
    private static final String FEA_TOTAL_AMOUNT = "FHD_TOTAL_AMOUNT";
    private static final String FEA_INITIAL_DATE = "FHD_INITIAL_DATE";
    private static final String FEA_FINAL_DATE = "FHD_FINAL_DATE";
    private static final String FHD_BLOCK = "FHD_BLOCK";
    private static final String FHD_INTEREST = "FHD_INTEREST";

    private static final String[] fields = 
    { FEA_ID, CLN_ID, NBHD_ID, WORK_ID, FHD_WORK_LOCATION, 
      FHD_WORK_DESCRIPTION, BLD_ID, FHD_GROUND_SURFACE, 
      FHD_METERS_CONSTRUCTION, FHD_LOTS_TOTAL, FHD_HOUSING_TOTAL, 
      CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, 
      FHD_PAYMENT_TERMS, FHD_LOTS_INCLUDED_FEASIBILITY, FOL_ID, 
      FEA_DOWNPAYMENT, FEA_MONTHLY_PAYMENTS, FEA_TOTAL_AMOUNT, 
      FEA_INITIAL_DATE, FEA_FINAL_DATE, FHD_BLOCK,FHD_INTEREST }; /*FHD_BUILDER*/

    private HashMap pk;

    public FeasibilitiesHeaderDO() {
    }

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
        setFeaId(Long.parseLong((String)pk.get(FEA_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(FEA_ID, new Long(getFeaId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FeasibilitiesHeaderDO());
    }

    public long getFeaId() {
        Double lTmp = (Double)get(FEA_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFeaId(long feaId) {
        put(FEA_ID, new Double(feaId));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getNbhdId() {
        Double lTmp = (Double)get(NBHD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setNbhdId(long nbhdId) {
        put(NBHD_ID, new Double(nbhdId));
    }

    public long getBldId() {
        Double lTmp = (Double)get(BLD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBldId(long bldId) {
        put(BLD_ID, new Double(bldId));
    }

    public long getWorkType() {
        Double lTmp = (Double)get(WORK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setWorkType(long workType) {
        put(WORK_ID, new Double(workType));
    }

    public String getFhdWorkLocation() {
        return (String)get(FHD_WORK_LOCATION);
    }

    public void setFhdWorkLocation(String workLocation) {
        put(FHD_WORK_LOCATION, workLocation);
    }

    public void setFhdWorkDescription(String workDescription) {
        put(FHD_WORK_DESCRIPTION, workDescription);
    }

    public String getFhdWorkDescription() {
        return (String)get(FHD_WORK_DESCRIPTION);
    }

    /*public void setFhdBuilder(String builder) {
		put(FHD_BUILDER, builder);
	}
	
	public String getFhdBuilder() {
		return (String)get(FHD_BUILDER);
	}*/

    public double getFhdGroundSurface() {
        Double lTmp = (Double)get(FHD_GROUND_SURFACE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFhdGroundSurface(double groundSurface) {
        put(FHD_GROUND_SURFACE, new Double(groundSurface));
    }

    public double getFhdMetersConstruction() {
        Double lTmp = (Double)get(FHD_METERS_CONSTRUCTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFhdMetersConstruction(double metersConstruction) {
        put(FHD_METERS_CONSTRUCTION, new Double(metersConstruction));
    }

    public long getFhdLotsTotal() {
        Double lTmp = (Double)get(FHD_LOTS_TOTAL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFhdLotsTotal(long lotsTotal) {
        put(FHD_LOTS_TOTAL, new Double(lotsTotal));
    }

    public long getFhdHousingTotal() {
        Double lTmp = (Double)get(FHD_HOUSING_TOTAL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFhdHousingTotal(long housingTotal) {
        put(FHD_HOUSING_TOTAL, new Double(housingTotal));
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);

    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public Date getCreatedDateTime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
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

    public String getFhdPaymentTerms() {
        return (String)get(FHD_PAYMENT_TERMS);
    }

    public void setFhdPaymentTerms(String paymentTerms) {
        put(FHD_PAYMENT_TERMS, paymentTerms);
    }

    public String getFhdLotsIncludedFeasibility() {
        return (String)get(FHD_LOTS_INCLUDED_FEASIBILITY);
    }

    public void setFhdLotsIncludedFeasibility(String fhdLotsIncludedFeasibility) {
        put(FHD_LOTS_INCLUDED_FEASIBILITY, fhdLotsIncludedFeasibility);
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public double getDownPayment() {
        Double dTmp = (Double)get(FEA_DOWNPAYMENT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setDownPayment(double downPayment) {
        put(FEA_DOWNPAYMENT, new Double(downPayment));
    }

    public long getMonthlyPayments() {
        Double lTmp = (Double)get(FEA_MONTHLY_PAYMENTS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMonthlyPayments(long monthlyPayments) {
        put(FEA_MONTHLY_PAYMENTS, new Double(monthlyPayments));
    }

    public double getFeaTotalAmount() {
        Double lTmp = (Double)get(FEA_TOTAL_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setFeaTotalAmount(double feaTotalAmount) {
        put(FEA_TOTAL_AMOUNT, new Double(feaTotalAmount));
    }

    public Date getInitalDate() {
        Date lTmp = (Date)get(FEA_INITIAL_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInitialDate(Date initialDate) {
        put(FEA_INITIAL_DATE, initialDate);
    }

    public Date getFinalDate() {
        Date lTmp = (Date)get(FEA_FINAL_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setFinalDate(Date initialDate) {
        put(FEA_FINAL_DATE, initialDate);
    }

    public void setFhdBlock(String block) {
        put(FHD_BLOCK, block);
    }

    public String getFhdBlock() {
        return (String)get(FHD_BLOCK);
    }
    
    public long getfhdInterest() {
        Double lTmp = (Double)get(FHD_INTEREST);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setfhdInterest(long fhInterest) {
        put(FHD_INTEREST, new Double(fhInterest));
    }

 

}
