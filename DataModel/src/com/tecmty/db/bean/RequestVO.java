package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class RequestVO extends RequestDO {
    private static final String CON_ID = "CON_ID";
    private static final String CLIENTE_NAME = "CLIENTE_NAME";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String CIT_NAME = "CIT_NAME";
    private static final String STT_DESCRIPTION = "STT_DESCRIPTION";
    private static final String MET_ID = "MET_ID";


    //nuevos mios


    private static final String[] fields = 
    { CON_ID, CLIENTE_NAME, RZN_NAME, CIT_NAME, STT_DESCRIPTION, MET_ID };

    public RequestVO() {
    }


    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RequestVO());
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public String getClienteName() {
        return (String)get(CLIENTE_NAME);

    }

    public void setClienteName(String clienteName) {
        put(CLIENTE_NAME, clienteName);
    }

    public String getRznName() {
        return (String)get(RZN_NAME);

    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getCitName() {
        return (String)get(CIT_NAME);

    }

    public void setCitName(String citName) {
        put(CIT_NAME, citName);
    }

    public String getSttDescription() {
        return (String)get(STT_DESCRIPTION);

    }

    public void setSttDescription(String sttDescription) {
        put(STT_DESCRIPTION, sttDescription);
    }
    
    public String getMetId() {
        return (String)get(MET_ID);

    }

    public void setMetId(String metId) {
        put(MET_ID, metId);
    }

    ///nuevos mios
    /* public void setReqId(long reqId) {
	     put(REQ_ID, new Double(reqId));
	 }

	 public long getReqId() {
	     Double dTmp = (Double)get(REQ_ID);
	     if (dTmp != null)
	         return dTmp.longValue();
	     return 0L;
	 }

	 public void setReqStatus(String reqStatus) {
	     put(REQ_STATUS, reqStatus);
	 }

	 public String getReqStatus() {
	     return (String)get(REQ_STATUS);
	 }

	 public void setInsId(long insId) {
	     put(INS_ID, new Double(insId));
	 }

	 public long getInsId() {
	     Double dTmp = (Double)get(INS_ID);
	     if (dTmp != null)
	         return dTmp.longValue();
	     return 0L;
	 }

	public void setTotalAmount1CurrPeriod(double totalAmount1CurrPeriod) {
		put(TOTAL_AMOUNT1_CURR_PERIOD, new Double(totalAmount1CurrPeriod));
	}

	public double getTotalAmount1CurrPeriod() {
		Double dTmp = (Double)get(TOTAL_AMOUNT1_CURR_PERIOD);
		if (dTmp != null)
			return dTmp.doubleValue();
		return 0.0;
	}

	public void setTotalAmount1TaxCurrPeriod(double totalAmount1TaxCurrPeriod) {
		put(TOTAL_AMOUNT1_TAX_CURR_PERIOD,
			new Double(totalAmount1TaxCurrPeriod));
	}

	public double getTotalAmount1TaxCurrPeriod() {
		Double dTmp = (Double)get(TOTAL_AMOUNT1_TAX_CURR_PERIOD);
		if (dTmp != null)
			return dTmp.doubleValue();
		return 0.0;
	}

	public void setTotalAmount2CurrPeriod(double totalAmount2CurrPeriod) {
		put(TOTAL_AMOUNT2_CURR_PERIOD, new Double(totalAmount2CurrPeriod));
	}

	public double getTotalAmount2CurrPeriod() {
		Double dTmp = (Double)get(TOTAL_AMOUNT2_CURR_PERIOD);
		if (dTmp != null)
			return dTmp.doubleValue();
		return 0.0;
	}

	public void setTotalAmount2TaxCurrPeriod(double totalAmount2TaxCurrPeriod) {
		put(TOTAL_AMOUNT2_TAX_CURR_PERIOD,
			new Double(totalAmount2TaxCurrPeriod));
	}

	public double getTotalAmount2TaxCurrPeriod() {
		Double dTmp = (Double)get(TOTAL_AMOUNT2_TAX_CURR_PERIOD);
		if (dTmp != null)
			return dTmp.doubleValue();
		return 0.0;
	}
	
	public double getAdeudo() {
		return getTotalAmount1CurrPeriod() + getTotalAmount1TaxCurrPeriod() +
				  getTotalAmount2CurrPeriod() + getTotalAmount2TaxCurrPeriod();
	}

	public void setAnmDescription(String anmDescription) {
		put(ANM_DESCRIPTION, anmDescription);
	}

	public String getAnmDescription() {
		return (String)get(ANM_DESCRIPTION);
	}*/

}


