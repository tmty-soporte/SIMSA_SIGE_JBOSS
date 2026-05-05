package com.tecmty.util.xmlDefinition;

import com.tecmty.util.xmlDefinition.Basic;


/**
 *
 * @author Luis Angel
 */
 public class DatosLectura extends Basic{

     public DatosLectura(){
         registrado = false;
     }

     private static final String CUENTA = "CUENTA";
     private static final String CALLE = "CALLE";
     private static final String COLONIA = "COLONIA";
     private static final String MUNICIPIO = "MUNICIPIO";
     private static final String NUMERO = "NUMERO";
     private static final String NOMBRE_CLIENTE = "NOMBRE_CLIENTE";
     private static final String LECTURISTA_ID = "LECTURISTA_ID";
     private static final String LECTURISTA = "LECTURISTA";
     private static final String LECTURA_ANTERIOR = "LECTURA_ANTERIOR";
     private static final String CONSUMO_PROMEDIO = "CONSUMO_PROMEDIO";
     private static final String NUM_MEDIDOR = "NUM_MEDIDOR";
     private static final String LECTURA = "LECTURA";
     private static final String ANOMALIA_ID = "ANOMALIA_ID";
     private static final String ANOMALIA_DESC = "ANOMALIA_DESC";
     private static final String ANOMALIA_IMG = "ANOMALIA_IMG";
     private static final String CLAVE_INFORMATIVA = "CLAVE_INFORMATIVA";
     private static final String CLAVE_INFORMATIVA_DESC = "CLAVE_INFORMATIVA_DESC";
     private static final String FH_LECTURA = "FH_LECTURA";
     private static final String TIPO_CONTRATO = "TIPO_CONTRATO";
     private static final String COMENTARIOS = "COMENTARIOS";
     private static final String PRESION = "PRESION";
     private static final String FACTOR_CORRECCION = "FACTOR_CORRECCION";
     private static final String SUB = "SUB";
     private static final String SEC = "SEC";
     private static final String CORTE = "CORTE";
     private static final String RECONEXION = "RECONEXION";
     private static final String WO = "WO";
     private static final String RTE_PERCENT_CONSUMPTION= "RTE_PERCENT_CONSUMPTION";
     private static final String CONSUMO_ALTO = "CONSUMO_ALTO";
     private static final String CONSUMO_BAJO = "CONSUMO_BAJO";

     private static final String[] allTags = {CUENTA,CALLE,COLONIA,MUNICIPIO,NUMERO,NOMBRE_CLIENTE,LECTURISTA_ID,LECTURISTA,LECTURA_ANTERIOR,NUM_MEDIDOR,LECTURA,ANOMALIA_ID,ANOMALIA_DESC,CONSUMO_PROMEDIO,FH_LECTURA,ANOMALIA_IMG,CLAVE_INFORMATIVA,TIPO_CONTRATO,COMENTARIOS,
     CLAVE_INFORMATIVA_DESC,PRESION,FACTOR_CORRECCION,SUB,SEC, CORTE, RECONEXION, WO,RTE_PERCENT_CONSUMPTION,CONSUMO_ALTO,CONSUMO_BAJO};
     private static final String[] obligatoryTags = {CUENTA,FH_LECTURA,SUB,SEC,LECTURISTA_ID};

     private boolean registrado;
         
     
     public void setCuenta(String cuenta){
         setTagValue(tagCuenta(), cuenta);
     }
     public String getCuenta(){
         return (String)getTagValue(tagCuenta());
     }

     public void setCalle(String calle){
         setTagValue(tagCalle(), calle);
     }
     public String getCalle(){
         return (String)getTagValue(tagCalle());
     }

     public void setColonia(String colonia){
         setTagValue(tagColonia(), colonia);
     }
     public String getColonia(){
         return (String)getTagValue(tagColonia());
     }

     public void setMunicipio(String municipio){
         setTagValue(tagMunicipio(), municipio);
     }
     public String getMunicipio(){
         return (String)getTagValue(tagMunicipio());
     }

     public void setNumero(String numero){
         setTagValue(tagNumero(), numero);
     }
     public String getNumero(){
         return (String)getTagValue(tagNumero());
     }

     public void setNombreCliente(String nombreCliente){
         setTagValue(tagNombreCliente(), nombreCliente);
     }
     public String getNombreCliente(){
         return (String)getTagValue(tagNombreCliente());
     }
     
     public void setLecturistaId(String lecturistaId){
         setTagValue(tagLecturistaId(), lecturistaId);
     }
     public String getLecturistaId(){
         return (String)getTagValue(tagLecturistaId());
     }
     
     public void setLecturista(String lecturista){
         setTagValue(tagLecturista(), lecturista);
     }
     public String getLecturista(){
         return (String)getTagValue(tagLecturista());
     }

     public void setLecturaAnterior(String lecturaAnterior){
         setTagValue(tagLecturaAnterior(), lecturaAnterior);
     }
     public String getLecturaAnterior(){
         return (String)getTagValue(tagLecturaAnterior());
     }

     public void setConsumoPromedio(String consumoPromedio){
         setTagValue(tagConsumoPromedio(), consumoPromedio);
     }
     public String getConsumoPromedio(){
         return (String)getTagValue(tagConsumoPromedio());
     }

     public void setLectura(String lectura){
         setTagValue(tagLectura(), lectura);
     }
     public String getLectura(){
         return (String)getTagValue(tagLectura());
     }

     public void setPresion(String presion){
         setTagValue(tagPresion(), presion);
     }
     public String getPresion(){
         return (String)getTagValue(tagPresion());
     }

     public void setNumMedidor(String numMedidor){
         setTagValue(tagNumMedidor(), numMedidor);
     }
     public String getNumMedidor(){
         return (String)getTagValue(tagNumMedidor());
     }

     public void setAnomaliaId(String anomaliaId){
         setTagValue(tagAnomaliaId(), anomaliaId);
     }
     public String getAnomaliaId(){
         return (String)getTagValue(tagAnomaliaId());
     }

     public void setAnomaliaDesc(String anomaliaDescripcion){
         setTagValue(tagAnomaliaDesc(), anomaliaDescripcion);
     }

     public String getAnomaliaDesc(){
         return (String)getTagValue(tagAnomaliaDesc());
     }

     public void setAnomaliaImg(String anomaliaImg){
         setTagValue(tagAnomaliaImg(), anomaliaImg);
     }

     public String getAnomaliaImg(){
         return (String)getTagValue(tagAnomaliaImg());
     }

     public void setClaveInformativa(String claveInformativa){
         setTagValue(tagClaveInformativa(), claveInformativa);
     }
     public String getClaveInformativa(){
         return (String)getTagValue(tagClaveInformativa());
     }

     public void setClaveInformativaDesc(String claveInformativaDesc){
         setTagValue(tagClaveInformativaDesc(), claveInformativaDesc);
     }
     public String getClaveInformativaDesc(){
         return (String)getTagValue(tagClaveInformativaDesc());
     }

     public void setFechaHoraLectura(String fechaHoraLectura){
         setTagValue(tagFechaHoraLectura(), fechaHoraLectura);
     }

     public String getFechaHoraLectura(){
         return (String)getTagValue(tagFechaHoraLectura());
     }

     public void setTipoContrato(String tipoContrato){
         setTagValue(tagTipoContrato(), tipoContrato);
     }

     public String getTipoContrato(){
         return (String)getTagValue(tagTipoContrato());
     }

     public void setFactorCorreccion(String factorCorreccion){
         setTagValue(tagFactorCorreccion(), factorCorreccion);
     }

     public String getFactorCorreccion(){
         return (String)getTagValue(tagFactorCorreccion());
     }

     public void setComentarios(String comentarios){
         setTagValue(tagComentarios(), comentarios);
     }

     public String getSubId(){
         return (String)getTagValue(tagSub());
     }
     
     public void setSubId(String sub){
         setTagValue(tagSub(), sub);
     }
     
     public String getSecId(){
         return (String)getTagValue(tagSec());
     }
     
     public void setSecId(String sec){
         setTagValue(tagSec(), sec);
     }

     public String getComentarios(){
         return (String)getTagValue(tagComentarios());
     }
     
     public String tagCuenta(){
         return CUENTA;
     } 
     
     public String tagCalle(){
         return CALLE;
     } 

     public String tagColonia(){
         return COLONIA;
     }

     public String tagMunicipio(){
         return MUNICIPIO;
     }

     public String tagNumero(){
         return NUMERO;
     }

     public String tagNombreCliente(){
         return NOMBRE_CLIENTE;
     }

     public String tagLecturistaId(){
         return LECTURISTA_ID;
     }

     public String tagLecturista(){
         return LECTURISTA;
     }

     public String tagLecturaAnterior(){
         return LECTURA_ANTERIOR;
     }

     public String tagConsumoPromedio(){
         return CONSUMO_PROMEDIO;
     }

     public String tagNumMedidor(){
         return NUM_MEDIDOR;
     }

     public String tagTipoContrato(){
         return TIPO_CONTRATO;
     }
     
     public String tagComentarios(){
         return COMENTARIOS;
     }

     public String tagAnomaliaImg(){
         return ANOMALIA_IMG;
     }

     public String tagAnomaliaDesc(){
         return ANOMALIA_DESC;
     }

     public String tagAnomaliaId(){
         return ANOMALIA_ID;
     }
     
     public String tagClaveInformativa(){
         return CLAVE_INFORMATIVA;
     }

     public String tagClaveInformativaDesc(){
         return CLAVE_INFORMATIVA_DESC;
     }

     public String tagLectura(){
         return LECTURA;
     }

     public String tagFechaHoraLectura(){
         return FH_LECTURA;
     }

     public String tagPresion(){
         return PRESION;
     }

     public String tagFactorCorreccion(){
         return FACTOR_CORRECCION;
     }
     
     public String tagSub(){
         return SUB;
     }

     public String tagSec(){
         return SEC;
     }
     
     public String tagWo(){
         return WO;
     }
     
     public String tagCorte(){
         return CORTE;
     }
     
     public String tagReconexion(){
         return RECONEXION;
     }

     public String[] getAllTagsNames(){
         return allTags;
     }

     public String[] getObligatoryTagsNames(){
         return obligatoryTags;
     }

     public void registrado(){
         registrado = true;
     }
     public boolean isRegistrado(){
         return registrado;
     }
     
     
     public String getWoId(){
         return (String)getTagValue(tagWo());
     }
     
     public void setWoId(String wo){
         setTagValue(tagWo(), wo);
     }
     
     public String getCorte(){
         return (String)getTagValue(tagCorte());
     }
     
     public void setCorte(String corte){
         setTagValue(tagCorte(), corte);
     }
     
     public String getReconexion(){
         return (String)getTagValue(tagReconexion());
     }
     
     public void setReconexion(String reconexion){
         setTagValue(tagReconexion(), reconexion);
     }

    public String getRtePercentConsumption() {
        return (String)getTagValue(tagRtePercentConsumption());
    }

    public void setRtePercentConsumption(String rtePercentConsumption) {
        setTagValue(tagRtePercentConsumption(), rtePercentConsumption);
    }

    public String tagRtePercentConsumption() {
        return RTE_PERCENT_CONSUMPTION;
    }

    public String tagConsumoAlto() {
        return CONSUMO_ALTO;
    }

    public String tagConsumoBajo() {
        return CONSUMO_BAJO;
    }


}
