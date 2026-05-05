package com.tecmty.db.bean;

public class UserExchangeVO {
    private String apellido_paterno;
    private String apellido_materno;
    private String nombres;
    private int empleado_id;
    private String estatus;
    private int puesto_no_id;
    private int depto_no_id;
    private int numero;
    private String email;
    private int frepag_id;

    public void setApellidoPaterno(String apellido_paterno) {
        this.apellido_paterno = apellido_paterno;
    }

    public void setApellidoMaterno(String apellido_materno) {
        this.apellido_materno = apellido_materno;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setEmpleadoId(int empleado_id) {
        this.empleado_id = empleado_id;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public void setPuestoNoId(int puesto_no_id) {
        this.puesto_no_id = puesto_no_id;
    }

    public void setDeptoNoId(int depto_no_id) {
        this.depto_no_id = depto_no_id;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFrepagId(int frepag_id) {
        this.frepag_id = frepag_id;
    }

    public String getApellidoPaterno() {
        return this.apellido_paterno;
    }

    public String getApellidoMaterno() {
        return this.apellido_materno;
    }

    public String getNombres() {
        return this.nombres;
    }

    public int getEmpleadoId() {
        return this.empleado_id;
    }

    public String getEstatus() {
        return this.estatus;
    }

    public int getPuestoNoId() {
        return this.puesto_no_id;
    }

    public int getDeptoNoId() {
        return this.depto_no_id;
    }

    public int getNumero() {
        return this.numero;
    }

    public String getEmail() {
        return this.email;
    }

    public int getFrepagId() {
        return this.frepag_id;
    }
}
