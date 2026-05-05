package com.tecmty.util;

public class RouteComboBean extends ComboBean {

    private boolean active;
    private boolean hasMeter;
    
    public RouteComboBean(String key, String value) {
        super(key, value);
    }    
    
    public RouteComboBean(String key, String value, boolean active) {
        super(key, value);
        this.active = active;
    } 
    
    
    public RouteComboBean(String key, String value, boolean active, boolean hasMeter) {
        super(key, value);
        this.hasMeter = hasMeter;
        this.active = active;
    } 
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    public boolean getHasMeter() {
        return hasMeter;
    }
    
    public void setHastMeter(boolean hasMeter) {
        this.hasMeter = hasMeter;
    }
}
