package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class EmergenciesVO extends EmergenciesDO {
//EJEMPLO
    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_LNAME_1 = "CLN_LNAME_1";
    private static final String CLN_LNAME_2 = "CLN_LNAME_2";
    private static final String CLN_ADDRESS = "CLN_ADDRESS";
    private static final String CLN_TEL = "CLN_TEL";
    private static final String LOT_STREET = "LOT_STREET";
    private static final String LOT_STREET_NUM = "LOT_STREET_NUM";
    private static final String LOT_ZIP_CODE = "LOT_ZIP_CODE";
    private static final String LOT_INT_NUM = "LOT_INT_NUM";
    private static final String STT_EQUIV = "STT_EQUIV";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String LC_DESCRIPTION = "LC_DESCRIPTION";
    private static final String LO_DESCRIPTION = "LO_DESCRIPTION";
    private static final String PT_DESCRIPTION = "PT_DESCRIPTION";
    private static final String NT_DESCRIPTION = "NT_DESCRIPTION";
    private static final String NAME = "NAME";
    private static final String LASTNAME1 = "LASTNAME1";
    private static final String LASTNAME2 = "LASTNAME2";
    private static final String USER_ID = "USER_ID";
    private static final String STATUS = "STATUS";
    private static final String DOMICILIO = "DOMICILIO";
    private static final String CLIENTE = "CLIENTE";
     private static final String TECHNICIANS_NAME = "TECHNICIANS_NAME";
      private static final String TECNICO = "TECNICO";
    private static final String CLASE = "CLASE";
    private static final String TEL = "TEL";
    private static final String ORIGEN = "ORIGEN";
    private static final String NOTIFICACION = "NOTIFICACION";
    private static final String[] fields = 
    {USER_ID,NAME,LASTNAME1,LASTNAME2, STATUS,CLN_NAME, CLN_LNAME_2, CLN_LNAME_1,CLN_TEL, CLN_ADDRESS, LOT_STREET, LOT_STREET_NUM,LOT_ZIP_CODE,LOT_INT_NUM,
    STT_EQUIV,RZN_NAME,LC_DESCRIPTION,LO_DESCRIPTION,PT_DESCRIPTION,NT_DESCRIPTION, DOMICILIO, CLIENTE,TECHNICIANS_NAME, TECNICO,CLASE, TEL,ORIGEN,NOTIFICACION};

    private Date fechaFinal;
    private long emrFinal;
    
    public EmergenciesVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new EmergenciesVO());
    }

   
    public void setClnName(String clnName) {
        put(CLN_NAME, clnName);
    }

    public String getClnName() {
        return (String)get(CLN_NAME);
    }
    public void setClnLName1(String clnLName1) {
        put(CLN_LNAME_1,clnLName1 );
    }

    public String getClnLName1() {
        return (String)get(CLN_LNAME_1);
    }
    public void setClnLName2(String clnLName2) {
        put(CLN_LNAME_2, clnLName2);
    }

    public String getClnLName2() {
        return (String)get(CLN_LNAME_2);
    }
    public void setClnAddress(String clnAddress) {
        put(CLN_ADDRESS, clnAddress);
    }

    public String getClnAddress() {
        return (String)get(CLN_ADDRESS);
    }
    public void setClnTel(String clnTel) {
        put(CLN_TEL, clnTel);
    }

    public String getClnTel() {
        return (String)get(CLN_TEL);
    }
    public void setLotStreet(String lotStreet) {
        put(LOT_STREET, lotStreet);
    }

    public String getLotStreet() {
        return (String)get(LOT_STREET);
    }
    public long getLotStreetNum() {
        Double lTmp = (Double)get(LOT_STREET_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotStreetNum(long lotStreetNum) {
        put(LOT_STREET_NUM, new Double(lotStreetNum));
    }
    public void setLotZipCode(String lotZipCode){
        put(LOT_ZIP_CODE, lotZipCode);
    }
    public String getLotZipCode(){
        return (String)get(LOT_ZIP_CODE);
    }
    public void setLotIntNum(String lotIntNum){
        put(LOT_INT_NUM, lotIntNum);
    }
    public String getLotIntNum(){
        return (String)get(LOT_INT_NUM);
    }
    public void setSttEquiv(String sttEquiv){
        put(STT_EQUIV, sttEquiv);
    }
    public String getSttEquiv(){
        return (String)get(STT_EQUIV);
    }
    public void setRznName(String rznName){
        put(RZN_NAME, rznName);
    }
    public String getRznName(){
        return (String)get(RZN_NAME);
    }
    public void setLcDescription(String lcDescription){
        put(LC_DESCRIPTION, lcDescription);
    }
    public String getLcDescription(){
        return (String)get(LC_DESCRIPTION);
    }
    public void setLoDescription(String loDescription){
        put(LO_DESCRIPTION, loDescription);
    }
    public String getLoDescription(){
        return (String)get(LO_DESCRIPTION);
    }
    public void setPtDescription(String ptDescription){
        put(PT_DESCRIPTION, ptDescription);
    }
    public String getPtDescription(){
        return (String)get(PT_DESCRIPTION);
    }
    public void setNtDescription(String ntDescription){
        put(NT_DESCRIPTION, ntDescription);
    }
    public String getNtDescription(){
        return (String)get(NT_DESCRIPTION);
    }
    public void setName(String name){
        put(NAME, name);
    }
    public String getName(){
        return (String)get(NAME);
    }
    public void setLastName1(String lastName1){
        put(LASTNAME1, lastName1);
    }
    public String getLastName1(){
        return (String)get(LASTNAME1);
    }
    public void setLastName2(String lastName2){
        put(LASTNAME2, lastName2);
    }
    public String getLastName2(){
        return (String)get(LASTNAME2);
    }
    public void setUserId(String userId){
        put(USER_ID, userId);
    }
    public String getEmergencias(){
        return (String)get(USER_ID);
    }
    public void setStatus(String status){
        put(USER_ID, status);
    }
    public String getStatus(){
        return (String)get(STATUS);
    }
    public void setDomicilio(String domicilio){
        put(DOMICILIO, domicilio);
    }
    public String getDomicilio(){
        return(String)get(DOMICILIO);
    }
 public String getTechniciansName() {
        return (String)get(TECHNICIANS_NAME);
    }

    public void setTechniciansName(String techniciansName) {
        put(TECHNICIANS_NAME, techniciansName);
    }
    
    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }    
    public void setCliente(String cliente){
        put(CLIENTE, cliente);
    }
    public String getCliente(){
        return(String)get(CLIENTE);
    }
    
    public void setTecnico(String tecnico){
        put(TECNICO, tecnico);
    }
    public String getTecnico(){
        return(String)get(TECNICO);
    }
    public void setClase(String clase){
        put(CLASE, clase);
    }
    public String getClase(){
        return(String)get(CLASE);
    }
    public void setTel(String tel){
        put(TEL, tel);
    }
    public String getTel(){
        return(String)get(TEL);
    }
    public void setOrigen(String origen){
        put(ORIGEN, origen);
    }
    public String getOrigen(){
        return(String)get(ORIGEN);
    }
    public void setNotificacion(String notificacion){
        put(NOTIFICACION, notificacion);
    }
    public String getNotificacion(){
        return(String)get(NOTIFICACION);
    }
    public String getEmrDateString() {
        Date d = getEmrDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    public void setEmrFinal(long emrFinal) {
        this.emrFinal = emrFinal;
    }

    public long getEmrFinal() {
        return emrFinal;
    }  
}
