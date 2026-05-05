package com.tecmty.db.bean;

public class DeptExchangeVO {
    private String nombre;
    private int depto_no_id;


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDeptoNoId(int depto_no_id) {
        this.depto_no_id = depto_no_id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getDeptoNoId() {
        return this.depto_no_id;
    }
}
