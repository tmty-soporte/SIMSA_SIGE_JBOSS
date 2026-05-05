package com.tecmty.db.bean;

import com.tecmty.Constants;


public class ConnectorVO {
	
	public String localidad = "";
	
    public ConnectorVO(String localidad) {
		this.localidad = localidad;
	}

	public ConnectorVO() {
		// TODO Auto-generated constructor stub
	}

	public String getUrl_Str() {
		if(Constants.ENVIROMENT.equals("DEVELOPMENT")) {
			return Constants.URL_STR_DEV;       
		}else {
			return Constants.URL_STR;  
		}
    }

    public String getDoSchema() {
    	
    	if(Constants.ENVIROMENT.equals("DEVELOPMENT")) {
    		switch (localidad) {
			case Constants.SIGE_TRC_DEV:
				return Constants.SIGE_TRC_DEV;
			case Constants.SIGE_MEX_DEV:
				return Constants.SIGE_MEX_DEV;
			default:
				return Constants.DO_SCHEMA;		
    		}
    	}else {
	    	switch (localidad) {
			case Constants.SIGE_TRC:
				return Constants.SIGE_TRC;
			case Constants.SIGE_MEX:
				return Constants.SIGE_MEX;
			case Constants.SIGE_CUE:
				return Constants.SIGE_CUE;
			case Constants.SIGE_PUE:
				return Constants.SIGE_PUE;
			case Constants.SIGE_LMM:
				return Constants.SIGE_LMM;
			case Constants.SIGE_VER:
				return Constants.SIGE_VER;
			case Constants.SIGE_HMO:
				return Constants.SIGE_HMO;
			case Constants.SIGE_CEN:
				return Constants.SIGE_CEN;
			case Constants.SIGE_MID:
				return Constants.SIGE_MID;
			default:
				return Constants.DO_SCHEMA;
			}	
    	}
    
    }

    public String getPassword() {
    	if(Constants.ENVIROMENT.equals("DEVELOPMENT")) {
    		switch (localidad) {
			case Constants.SIGE_TRC_DEV:
				return Constants.PASSWORD_TRC_DEV;
			case Constants.SIGE_MEX_DEV:
				return Constants.PASSWORD_MEX_DEV;
			default:
				return Constants.PASSWORD;
    		}
    	}else {
	    	switch (localidad) {
			case Constants.SIGE_TRC:
				return Constants.PASSWORD_TRC;
			case Constants.SIGE_MEX:
				return Constants.PASSWORD_MEX;
			case Constants.SIGE_CUE:
				return Constants.PASSWORD_CUE;
			case Constants.SIGE_PUE:
				return Constants.PASSWORD_PUE;
			case Constants.SIGE_LMM:
				return Constants.PASSWORD_LMM;
			case Constants.SIGE_VER:
				return Constants.PASSWORD_VER;
			case Constants.SIGE_HMO:
				return Constants.PASSWORD_HMO;
			case Constants.SIGE_CEN:
				return Constants.PASSWORD_CEN;
			case Constants.SIGE_MID:
				return Constants.PASSWORD_MID;
			default:
				return Constants.PASSWORD;
			}
    	}
    }

    public String getDataSourceName() {
        return Constants.DATASOURCE_NAME;
    }

    public boolean getDataSourceConnection() {
        return Constants.DATA_SOURCE_CONNECTION;
    }

    public String getDriver() {
        return Constants.DRIVER;
    }
}
