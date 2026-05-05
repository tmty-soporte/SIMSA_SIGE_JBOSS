package com.tecmty.util;

public class ComboBean {
    protected String key;
    protected String value;

    public ComboBean(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public void setKey(String key) {
        this.key = key;
    }
    
    public ComboBean(String key, String value, boolean selected) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
