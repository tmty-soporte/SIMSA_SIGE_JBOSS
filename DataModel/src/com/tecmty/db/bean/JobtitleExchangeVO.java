package com.tecmty.db.bean;

public class JobtitleExchangeVO {
    private String nombre;
    private int puesto_no_id;

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuestoNoId(int puesto_no_id) {
        this.puesto_no_id = puesto_no_id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getPuestoNoId() {
        return this.puesto_no_id;
    }
}
