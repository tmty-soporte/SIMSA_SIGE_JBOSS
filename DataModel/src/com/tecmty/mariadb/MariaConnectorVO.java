package com.tecmty.mariadb;

import com.tecmty.Constants;

public class MariaConnectorVO {
    public MariaConnectorVO() {
    }
    
    public MariaConnectorVO(String url) {
        this.url=url;
    }
    
    String url;
    
    public String getUrlStr() {
        return this.url;
    }
    
    public void setUrlStr(String url) {
        this.url = url;
    }

    public String getDoSchema() {
        return Constants.MARIADB_DO_SCHEMA;
    }

    public String getPassword() {
        return Constants.MARIADB_PASSWORD;
    }

    public String getDataSourceName() {
        return Constants.DATASOURCE_NAME;
    }

    public boolean getDataSourceConnection() {
        return Constants.MARIADB_DATA_SOURCE_CONNECTION;
    }

    public String getDriver() {
        return Constants.MARIADB_DRIVER;
    }
}
