package com.tecmty;

import com.tecmty.db.DBConnector;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.UsersVO;
//import com.tecmty.db.dao.AccountStatusDAO;
import com.tecmty.db.dao.AccountStatusDAO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.manager.AccesoCajerosMngr;

import com.tecmty.manager.ClientRequest;
import com.tecmty.manager.WebServiceMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.struts.action.CobrosAction;

import com.tecmty.struts.form.CobrosForm;

import oracle.jdbc.proxy.annotation.Post;

import java.sql.Connection;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;

import java.util.Iterator;
import java.util.List;

import java.util.Map;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.FormParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

@Path("/AccesoCajeros")
public class AccesoCajeros {
    private static Log log = LogFactory.getLog(AccesoCajeros.class);
    public static String sStep = "";
    
    public AccesoCajeros() {
    }
    
    public static final SimpleDateFormat DATE_FORMAT = 
        new SimpleDateFormat("dd/MM/yyyy");
    
    private void printLog(String sLog, boolean bPrint){
        if(bPrint)
            log.debug("*****************"+sLog+"*******************");
    }
    
    private String getIpClient(){
        HttpServletRequest request = ClientRequest.GLOBAL_REQUEST;
        String clientIpAddress = request.getRemoteAddr();
        return clientIpAddress;
    }
    
    private String getErrorMessage(String eMessage){
        String mRet = "";
        if (eMessage.indexOf("ORA-12505") != -1)    //TNS:listener does not currently know of SID given in connect descriptor
            mRet = Constants.EM_WS_SID;
        else if (eMessage.indexOf("The Network Adapter could not establish the connection") != -1)
            mRet = Constants.EM_WS_NETWORK_ADAPTER; 
        else if (eMessage.indexOf("ORA-01017") != -1)   //invalid username/password; logon denied
            mRet = Constants.EM_WS_INVALID_USERNAME;
        else if (eMessage.indexOf("No space left on device") != -1) //Linux Error: 28: No space left on device
            mRet = Constants.EM_WS_FULL_HD;
        else if (eMessage.indexOf("ORA-01033") != -1    //ORACLE initialization or shutdown in progress
                 || eMessage.indexOf("ORA-01034") != -1        //ORACLE not available
                 || eMessage.indexOf("ORA-01089") != -1)       //immediate shutdown in progress - no operations are permitted
            mRet = Constants.EM_WS_DB_DOWN;
        else
            mRet = eMessage;
        return mRet;
    }
    
    private String[] hashMaptoArrayString(HashMap hmTmp){
        String[] sRet = new String [hmTmp.size()];
        int i =2;
        
        Iterator it = hmTmp.entrySet().iterator();
        while(it.hasNext()){
            Map.Entry e = (Map.Entry)it.next();
            //log.debug(e.getKey() + " " + e.getValue());
            if(e.getKey().equals("CONTROL")){
                sRet[0] = e.getKey() + "|" + e.getValue();
            } else if(e.getKey().equals("DESCRIPCION")){
                sRet[1] = e.getKey() + "|" + e.getValue();
            } else {
                sRet[i] = e.getKey() + "|" + e.getValue();
                i++;
            }
        }
        orderArrayString(sRet);
        return sRet;
    }
    
    private void orderArrayString(String[] sRet){
        List lista = new ArrayList();
        
        for(int i = 2; i < sRet.length; i++){
            lista.add(sRet[i]);
        }
        Collections.sort(lista);
        int index = 2;
        for(Iterator it = lista.iterator(); it.hasNext();){
            sRet[index++] = (String) it.next();
        }
    }
    
    public static String mapAccount(String acc_id_cajero) throws Exception{
        //se pregunta si los primeros dos números de la cuenta son 00 para saber si son cuentas nuevas y poder hacer un trim
        // si son cuentas anteriores las dejará tan cual aplicando únicamente el casta a entero.  
        /* String tmp = acc_id_cajero.substring(0,2);
         log.info("Substring " +tmp);
     
        if (tmp=="00"){      
            log.info("Es cuenta SIGE ");
            acc_id_cajero = String.valueOf( Integer.parseInt(acc_id_cajero) );
            
        }else{ 
            log.info("Es cuenta anterior GT");
            log.info("Cuenta:: "+acc_id_cajero);
            acc_id_cajero = AccesoCajerosMngr.getAccountMap(acc_id_cajero);             
        }*/
     
         /* Se comenta el parseo a long, pues le quitaba los ceros a la izquierda
         acc_id_cajero = String.valueOf( Long.parseLong(acc_id_cajero) ); 
         */
    
        if(acc_id_cajero.length()==10 || acc_id_cajero.length()==11){
            acc_id_cajero = AccesoCajerosMngr.getAccountMap(acc_id_cajero);
        }
        
        return acc_id_cajero;  
    
    }
    
    public static String mapAccount(String acc_id_cajero, String localidad) throws Exception{
       
    
        if(acc_id_cajero.length()==10 || acc_id_cajero.length()==11){
            acc_id_cajero = AccesoCajerosMngr.getAccountMap(acc_id_cajero, localidad);
        }
        
        return acc_id_cajero;  
    
    }
    
    private UsersVO setParameters(CobrosForm formaCobros, UsersVO userVO,  String accId, String userId, long paylocId, double amount, String formaPago, Connection con, String localidad)throws Exception{
       //Inicia seteo de parametros necesarios de inicializar
       formaCobros.setMontoEfectivo("0");
       formaCobros.setMontoCheque("0");
       formaCobros.setMontoTarjeta("0");
       //formaCobros.setMontoDocumento("0");
       
       //Inicia seteo de parametros ingresados por el cliente
       formaCobros.setAccId( accId );
       formaCobros.setAmount( String.valueOf( amount ) );
       formaCobros.setMontoTotal( String.valueOf( amount ) );
       formaPago = "EFECTIVO";
       if( formaPago.equals("EFECTIVO") )
           formaCobros.setMontoEfectivo( String.valueOf( amount ) );
       if( formaPago.equals("TARJETA") ){
           formaCobros.setMontoTarjeta( String.valueOf( amount ) );
           formaCobros.setBankIdTarjeta("2");
       }
       if( formaPago.equals("CHEQUE") )
           formaCobros.setMontoCheque( String.valueOf( amount ) );
            
       userVO.setUserId( userId );
       if ((userVO = (UsersVO)PaysDAO.getUserCashier((UsersVO)userVO, con, localidad)) ==  null) {
           throw new Exception ("Usuario sin caja asignada");
       }
       userVO.setPaylocId( paylocId );
       return userVO;
    }
    
    private void listToHashMap(List lDetails, HashMap hmRet){
        boolean infoPrincipal = false;
        for( Iterator it = lDetails.iterator(); it.hasNext(); ){
            HashMap hmTmp = (HashMap)it.next();
            if(!infoPrincipal){
                hmRet.put("CUENTA",hmTmp.get("CUENTA"));
                hmRet.put("FECHA",hmTmp.get("FECHA"));
                hmRet.put("USUARIO",hmTmp.get("USUARIO"));
                hmRet.put("ADELANTADO",hmTmp.get("ADELANTADO"));
                hmRet.put("IDPAGO", String.valueOf( ((Double) hmTmp.get("PAYMENT_ID") ).longValue() ));
                infoPrincipal = true;
            }
            if(hmTmp.get("PERIODO") != null && !hmTmp.get("PERIODO").equals("") )
                hmRet.put( "PERIODO_"+hmTmp.get("PERIODO"), hmTmp.get("DATOS") );
        }
    }
    
    private long aplicaPago(String accId, String userId, long payLocId, double amount, 
                            Date dNow,String formaPago, String sTerminal, Connection con, boolean bLogFlag, String localidad, String extTransactionId) throws Exception{
        sStep = "2.0.1";
        printLog(sStep, bLogFlag);
        CobrosForm formaCobros = new CobrosForm();
        UsersVO voUser = new UsersVO();
        PaysVO paysVO = new PaysVO();
        voUser = setParameters(formaCobros, voUser, accId, userId,payLocId, amount, formaPago, con, localidad);
        log.info("Paso: " + sStep);
        paysVO = CobrosAction.findCuenta(CobrosAction.buildFilterForFindCuenta(formaCobros), con, localidad);
        sStep = "2.0.2";
        printLog(sStep, bLogFlag);
        log.info("Paso: " + sStep);
        formaCobros.setClnId(String.valueOf(paysVO.getCacId()));
        sStep = "2.0.2.1";
        printLog(sStep, bLogFlag);
        paysVO = CobrosAction.Calculo((PaysVO) paysVO, formaCobros, localidad);
        sStep = "2.0.3";
        printLog(sStep, bLogFlag);
        formaCobros.setpayTypeId("31"); //FIXME
        formaCobros.setFecha(DATE_FORMAT.format(dNow));
        formaCobros.setStoreId(Constants.STORE_APP_PAGOS);
        formaCobros.setEfectivo(String.valueOf(amount));
        formaCobros.setClnId(String.valueOf(paysVO.getClnId()));
        //formaCobros.setFuentePago(Constants.WEBSERVICE);
        sStep = "2.0.4";
        printLog(sStep,bLogFlag);
       // return CobrosAction.applyPayment(formaCobros, voUser, paysDO.getPayDate(), formaCobros, con, sesion, paysVO, Constants.CARGA_ARCHIVO);
       
        return CobrosAction.applyPayment(formaCobros, voUser, dNow, formaCobros, con, null, paysVO, Constants.WEBSERVICE, localidad, userId, extTransactionId);
    }
        
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    
    @Path("/ApplyPayment")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public String[] applyPayment(@FormParam("accId") String accId, 
    		@FormParam("userId") String userId, @FormParam("paylocId") String payLocId, 
    		@FormParam("amount") double amount, @FormParam("formaPago") String formaPago, 
    		@FormParam("userLogin") String userLogin, @FormParam("pwdLogin") String pwdLogin, 
    		@FormParam("isEncrypted") String isEncrypted, @FormParam("localidad") String localidad,
    		@FormParam("extTransactionId") String extTransactionId) throws SQLException, 
                                                            SCAException {
    	
    	log.info("\n-----------------------------------------------------------------------\n"
    			+ "SE PROCESA NOTIFICACION/PAGO ENTRANTE: \n"
    			+ "Id: " + extTransactionId + "\n"
    			+ "Monto: " + amount + "\n"
    			+ "accId: " + accId+"\n"
    			+ "Localidad: " + localidad + "\n"
    			+ "\n----------------------------------------------------------------------\n");
    	
        HashMap hmRet = new HashMap();
        String[] sRet;
        List lPass = new ArrayList();
        boolean nextStep = false;
        String sErrorP = "";
        boolean bApplyPayment = false;
        boolean bPrint = AccountStatusDAO.getLogFlag(localidad);
        
        try{
        	log.info("Inserta Log de WS en BD");
            AccesoCajerosMngr.insertLog(userLogin,"3",WebServiceMngr.getIpClient(),null,localidad,accId);
            nextStep = AccesoCajerosMngr.valida(userLogin,pwdLogin,isEncrypted,lPass,localidad);
        }
        catch(Exception ex){
            hmRet.put("CONTROL", "ERROR");
            String eMessage = getErrorMessage(ex.getMessage());
            hmRet.put("DESCRIPCION", eMessage);
            sRet = hashMaptoArrayString(hmRet);
            return sRet;
        }
        if(nextStep){
            long iRet = 0;
            long idAccProc = 0;
            long paymentMasterId =0;
            Date dNow = new Timestamp(System.currentTimeMillis());
            
            String sResError = "";
            try{
                accId = String.valueOf(Integer.parseInt(mapAccount(accId, localidad)));
                sStep = "1";
                printLog(sStep, bPrint);
                if(!AccesoCajerosMngr.validaStatusPago(accId, "", localidad)){
                    Connection con;
                    ConnectorVO conector = new ConnectorVO(localidad);
                    con = DBConnector.getConnectionReadCommitted(conector.getUrl_Str(),
                    		conector.getDoSchema(),
                    		conector.getPassword(),
                    		conector.getDataSourceName(),
                    		conector.getDataSourceConnection(),
                    		Constants.DRIVER);
                    
                    try{
                        idAccProc = CobrosAction.insertStatus(accId, userId, "",localidad);
                        sStep = "2";
                        printLog(sStep,bPrint);
                        paymentMasterId = aplicaPago(accId, userId, Long.parseLong(payLocId), amount, dNow, formaPago, null, con, bPrint, localidad, extTransactionId);
                        //String paymentId = CobrosAction.getPayment_Id(paymentMasterId,con);
                        sStep = "2.1";
                        printLog(sStep, bPrint);
                        List lDetails = AccesoCajerosMngr.getPaymetDetail(paymentMasterId, accId, con);
                        
                        if(lDetails == null || lDetails.size() == 0){
                            lDetails = AccesoCajerosMngr.getPaymetDetailOuter(paymentMasterId, accId, con);
                        }
                        
                        listToHashMap(lDetails, hmRet);
                        
                        con.commit();
                        hmRet.put("CONTROL", "VALIDO");
                        hmRet.put("REFERENCIA_PAGO",  paymentMasterId +"");
                        //hmRet.put("IDPAGO",  paymentId +"");
                        hmRet.put("DESCRIPCION", "Pago a la cuenta aplicado correctamente");
                        printLog("Referencia de pago"+paymentMasterId, bPrint);
                        bApplyPayment = true;
                        
                        //con.rollback();
                        sStep = "4";
                        printLog(sStep, bPrint);
                        iRet = AccountStatusDAO.deleteStatus(accId, userId,"", idAccProc, localidad);
                        
                        if(iRet < 1){
                          sStep = "4.1";
                          printLog(sStep, bPrint);
                          CobrosAction.hisError("1","[1]{" + sStep + "} Error en el proceso: " + idAccProc + " del pago: "+ paymentMasterId + " de la cuenta: " + accId + " USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId, dNow, "PAGO WS", "Error al eliminar estatus de pago", localidad);
                        }
                        
                    } catch (Exception e){
                        log.info("Entro a Exception e");
                        log.info(e.getMessage());
                        con.rollback();
                        //CobrosAction.hisError("2","[1]{" + sStep + "} Excepcion en el proceso: " + idAccProc + " del pago: "+paymentMasterId + " de la cuenta: " + accId +" Excepción: " + e.getMessage() +" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ paylocId, dNow, "PAGO WS", "Excepción en aplicación de pago");
                        
                        //sStep = "3.2";
                        if("0".equals(String.valueOf(iRet))){
                            AccountStatusDAO.deleteStatus(accId, userId,"", idAccProc, localidad);
                            CobrosAction.hisError("2","[2]{" + sStep + "} Excepcion en el proceso: " + idAccProc + " del pago: "+paymentMasterId + " de la cuenta: " + accId +" Excepción: " + e.getMessage() +" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId, dNow, "PAGO WS", "Excepción en aplicación de pago", localidad);
                        }
                        String sError = "";
                        if( e.getMessage() != null && !e.getMessage().equals("") )
                           sError = getErrorMessage(e.getMessage());
                        else
                            sError = e.toString(); 
                        sResError = sError;
                        if (!bApplyPayment) {
                            hmRet.put("CONTROL", "ERROR");
                            hmRet.put("DESCRIPCION", "Error al aplicar el pago a la cuenta1:  " + sError);
                        }
                        e.printStackTrace();
                        log.error( sError );
                        log.debug( sError );
                        log.debug("Salde de Exception e");
                    } finally {
                        log.debug("Entro a FINALLY");
                        if (con != null)
                            con.close(); 
                        
                        printLog("*********Delete en el FINALLLY, accId: "+accId+" userId: "+userId+" idAccProc: "+idAccProc+"*****", bPrint);
                        
                        iRet = AccountStatusDAO.deleteStatus(accId, userId,"", idAccProc, localidad);
                        String sMessage = "";
                        String [] sRetA = hashMaptoArrayString(hmRet);
                        if(iRet > 0) {
                            if (!sErrorP.equals("")) {
                                sMessage += "[3.1]{" + sStep + "} Excepcion en el proceso: " + idAccProc;
                                sMessage += " del pago: "+paymentMasterId + " de la cuenta: " + accId ;
                                sMessage += " Excepción: " + sErrorP+ " Se Elimino Cuenta en el FINALLY"+" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId;
                                if(sMessage.length() > 1010){
                                    sMessage = sMessage.substring(0,1010);
                                }
                                CobrosAction.hisError("3.1",sMessage, dNow, "PAGO WS", "Excepción en aplicación de pago", localidad);
                                CobrosAction.hisError("5"," El estado final del proceso: " + idAccProc + "  el pago: " +  paymentMasterId + " de la cuenta: " + accId +" Estado Final: "+ sRetA[0]+sRetA[1] +" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId, dNow, "PAGO WS", "Estado final de la cuenta", localidad);
                            } else {
                                sMessage += "[3.1]{" + sStep + "} Se elimino la cuenta en Finally del proceso " + idAccProc;
                                sMessage += " del pago: "+paymentMasterId + " de la cuenta: " + accId ;
                                sMessage += " Excepción: " + sErrorP+ " Se Elimino Cuenta en el FINALLY"+" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId;
                                if(sMessage.length() > 1010){
                                    sMessage = sMessage.substring(0,1010);
                                }
                                CobrosAction.hisError("3.1", sMessage, dNow, "PAGO WS", "Elimino cuenta en Finally", localidad);
                                CobrosAction.hisError("5"," El estado final del proceso: " + idAccProc + "  el pago: " +  paymentMasterId + " de la cuenta: " + accId +" Estado Final: "+ sRetA[0]+sRetA[1] +" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId, dNow, "PAGO WS", "Estado final de la cuenta", localidad);
                             }
                        }
                        log.debug("Salio de FINALLY");
                    }
                } else {
                     hmRet.put("CONTROL", "INFORMATIVO");
                     hmRet.put("DESCRIPCION", "La cuenta "+accId+" esta siendo procesada para realizacion de un pago");
                }
            }catch(Exception ef){
                log.debug("Entro a Exception ef");
                String eMessage = getErrorMessage(ef.getMessage());
                if(!bApplyPayment) {
                     hmRet.put("CONTROL", "ERROR");
                     hmRet.put("DESCRIPCION", eMessage);
                }
                 log.error(ef.getMessage());
                 log.debug(ef.getMessage());
                 sStep = "4";
                try {
                    AccountStatusDAO.deleteStatus(accId, userId,"", idAccProc, localidad);
                    CobrosAction.hisError("3","[3]{" + sStep + "} Excepción general en el proceso: " + idAccProc + "  el pago: " +  paymentMasterId + " de la cuenta: " + accId +" Excepción: "+ ef.getMessage()+" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId, dNow, "PAGO WS", "Excepción en aplicación de pago", localidad);
                } catch (Exception f) {
                    log.error(f.getMessage());
                    CobrosAction.hisError("3","[4]{" + sStep + "} Excepción general en el proceso: " + idAccProc + "  el pago: " +  paymentMasterId + " de la cuenta: " + accId +" Excepción: "+ f.getMessage()+" USER_ID:"+userId+" PAYMENT_LOC_ID:"+ payLocId, dNow, "PAGO WS", "Excepción en aplicación de pago", localidad);
                }
                log.debug("Salio de Exception ef");
            }
            sRet = hashMaptoArrayString(hmRet);
        } else {
            hmRet.put("CONTROL","INVALIDO");
            hmRet.put("DESCRIPCION", "Usuario o Password Incorrecto");
            sRet = hashMaptoArrayString(hmRet);
        }
        return sRet;
    }
    
    /**
     * Verifica si el pago a un cajero fue realizado.
     * @param accId ID de la cuenta del pago.
     * @param date Fecha del pago.
     * @param amount Monto del pago.
     * @return Una cadena de caracteres con formato para los proveedores.
     * @webmethod
     */
    public String[] verifyPayment(String accId, String userId, String payLocId, String date, double amount, String userLogin, String pwdLogin, String isEncrypted){
         List lRes = null;        
         HashMap hmRet = new HashMap();
         String[] sRet;
         List lPass = new ArrayList();
         boolean nextStep = false;
         try{
            AccesoCajerosMngr.insertLog(userLogin,"2",getIpClient(),null);
            nextStep = AccesoCajerosMngr.valida(userLogin,pwdLogin,isEncrypted,lPass);
         }catch (Exception e) {
            hmRet.put("CONTROL", "ERROR");
            String eMessage = getErrorMessage(e.getMessage());
            hmRet.put("DESCRIPCION", eMessage);
            sRet = hashMaptoArrayString(hmRet);
            return sRet;
         }
         if(nextStep){
         try {
             if( accId.length() <= 0 || userId.length() <= 0 || payLocId.length() <= 0 || date.length() <= 0 )
                throw new Exception("Error, favor de llenar todos los campos");
             if( accId.equals(" ") || userId.equals(" ") || payLocId.equals(" ") || date.equals(" ") )
                throw new Exception("Error, favor de no dejar espacios en los campos");
             if( accId.indexOf(" ") >= 0 || payLocId.indexOf(" ") >= 0 || date.indexOf(" ") >= 0 )
                throw new Exception("Error, favor de no dejar espacios entre lineas en los campos");
             accId=mapAccount(accId);
             dateIsCorrect(date);
             payLocIsCorrect(payLocId);
             Date dt = dateIsCorrect(date);
             lRes = AccesoCajerosMngr.getPayment( accId, userId, payLocId, date, amount );
             if(lRes.size() <= 0){
                 hmRet.put("CONTROL", "VALIDO");
                 hmRet.put("DESCRIPCION", "El pago todavía no se ha capturado");
             }else{
                     hmRet = (HashMap) lRes.get(0);
                 hmRet.put("CONTROL","INVALIDO");
                 hmRet.put("DESCRIPCION", "El pago ya se ha capturado");
             }
             
         } catch (Exception e) {
             hmRet.put("CONTROL", "ERROR");
                 String eMessage = getErrorMessage(e.getMessage());
                 hmRet.put("DESCRIPCION", eMessage);
         }
         sRet = hashMaptoArrayString(hmRet);
             
         }else{
             hmRet.put("CONTROL","INVALIDO");
             hmRet.put("DESCRIPCION", "Usuario o Password Incorrecto");
             sRet = hashMaptoArrayString(hmRet);
         }
         
         return sRet;
     }
     
    /**
     * @webmethod
     */
        public String[] getAccountBalance(String accId, String userLogin, String pwdLogin, String isEncrypted ){
         List lRes = null;
         HashMap hmRet = new HashMap();
         String[] sRet;
         List lPass = new ArrayList();
         boolean nextStep = false;
         try{
            AccesoCajerosMngr.insertLog(userLogin,"1",getIpClient(),null);
            nextStep = AccesoCajerosMngr.valida(userLogin,pwdLogin,isEncrypted,lPass);
         }catch (Exception e) {
            log.info(e);
            hmRet.put("CONTROL", "ERROR");
            String eMessage = getErrorMessage(e.getMessage());
            hmRet.put("DESCRIPCION", eMessage);
            sRet = hashMaptoArrayString(hmRet);
            return sRet;
         }         
         if(nextStep){
         try {
             accId=mapAccount(accId);
             log.info(accId + " cuenta despues de mapaccount");
             lRes = AccesoCajerosMngr.getAccountBalance( accId );
             if(lRes.size() > 0){
                 hmRet = (HashMap)lRes.get(0);
                 hmRet.put("CONTROL", "VALIDO");
                 hmRet.put("DESCRIPCION", "Información de la cuenta extraida correctamente");
             }else{
                 hmRet.put("CONTROL","INVALIDO");
                 hmRet.put("DESCRIPCION", "No existe información de la cuenta");
             }
             
         } catch (Exception e) {
             e.printStackTrace();
             hmRet.put("CONTROL", "ERROR");
                 String eMessage = getErrorMessage(e.getMessage());
                 hmRet.put("DESCRIPCION", eMessage);
         }
         sRet = hashMaptoArrayString(hmRet);
         }else{
             hmRet.put("CONTROL","INVALIDO");
             hmRet.put("DESCRIPCION", "Usuario o Password Incorrecto");
             sRet = hashMaptoArrayString(hmRet);
         }
         return sRet;
     }
    /**
    * Valida si la fecha es correcta con el format dd/MM/yyyy
    * @param date fecha a validar.
    * @throws Exception Si la fecha no concuerda con el formato especificado.
    */
    private Date dateIsCorrect(String date) throws Exception {
       try {
           DATE_FORMAT.setLenient(false);
           DATE_FORMAT.parse(date);
           String year = date.split("/")[2];
           payLocIsCorrect(year); 
           if(year.length() != 4)
               throw new ParseException("error en el año",0);
           return DATE_FORMAT.parse(date);
       } catch (Exception e) {
           throw new Exception("error en el formato de la fecha, el formato correcto debe de ser dd/MM/yyyy");
       }
    }
    /**
     * Verifica si payLocId es entero
     * @param payLocId payLocId a verificar
     * @throws Exception Si el número no es correcto
     */
    private void payLocIsCorrect(String payLocId) throws Exception {
        try {
            Integer.parseInt(payLocId);
        } catch(Exception e) {
            throw new Exception("error en el formato del número de localización, favor de verificar el número");
        }
    }
}
