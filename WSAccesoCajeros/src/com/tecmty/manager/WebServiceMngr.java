package com.tecmty.manager;

import com.tecmty.Constants;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class WebServiceMngr {
    private static Log log = LogFactory.getLog(WebServiceMngr.class);

    public static void main(String[] args) throws SQLException {
        getFolioFromReference("1837011000015844030897229");
        
        getFolioFromReference("1837 01 10000158440 3089 7 2 29");
        
        getFolioFromReference("4211");
        
    }

    public static String getFolioFromReference(String sReference){
        
        if( sReference.length() >= 25 ){
        
            String sRet = "";
            
            //Se eliminan los espacios
            sRet = sReference.replaceAll(" ","");
            //log.debug("Referencia: " + sRet);
            
            //Se obtiene la referencia
            sRet = sRet.substring(11,17);
            
            //log.debug("Folio Obtenido: " + sRet);
            
            return sRet;
        } 
        else {
            //log.debug("Folio: " + sReference);
            return sReference;
        }
    }

    public static String[] hashMaptoArrayString(HashMap hmTmp) {
        String[] sRet = new String[hmTmp.size()];
        int i = 2;

        Iterator it = hmTmp.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry e = (Map.Entry)it.next();
            //log.debug(e.getKey() + " " + e.getValue());
            if (e.getKey().equals("CONTROL")) {
                sRet[0] = e.getKey() + "|" + e.getValue();
            } else if (e.getKey().equals("DESCRIPCION")) {
                sRet[1] = e.getKey() + "|" + e.getValue();
            } else {
                sRet[i] = e.getKey() + "|" + e.getValue();
                i++;
            }
        }
        orderArrayString(sRet);
        return sRet;
    }

	public static void orderArrayString(String[] sRet) {
		List lista = new ArrayList();

		for (int i = 2; i < sRet.length; i++) {
			lista.add(sRet[i]);
		}
		Collections.sort(lista);
		int index = 2;
		for (Iterator it = lista.iterator(); it.hasNext();) {
			sRet[index++] = (String) it.next();
		}
	}

    public static String getErrorMessage(String eMessage) {
        String mRet = "";
        if (eMessage.indexOf("ORA-12505") != 
            -1) //TNS:listener does not currently know of SID given in connect descriptor
            mRet = Constants.EM_WS_SID;
        else if (eMessage.indexOf("The Network Adapter could not establish the connection") != 
                 -1)
            mRet = Constants.EM_WS_NETWORK_ADAPTER;
        else if (eMessage.indexOf("ORA-01017") != 
                 -1) //invalid username/password; logon denied
            mRet = Constants.EM_WS_INVALID_USERNAME;
        else if (eMessage.indexOf("No space left on device") != 
                 -1) //Linux Error: 28: No space left on device
            mRet = Constants.EM_WS_FULL_HD;
        else if //ORACLE initialization or shutdown in progress
            //ORACLE not available
            (eMessage.indexOf("ORA-01033") != -1 || 
             eMessage.indexOf("ORA-01034") != -1 || 
             eMessage.indexOf("ORA-01089") != 
             -1) //immediate shutdown in progress - no operations are permitted
            mRet = Constants.EM_WS_DB_DOWN;
        else
            mRet = eMessage;
        return mRet;
    }

    public static String getIpClient() throws Exception {
		int intentos = 3; // Intentos de reconexión
		int tespera = 1000; // Tiempo de espera entre intentos (milisegundos)
		String clientIpAddress = "";
		for (int i = 1; i <= intentos; i++) {
			try {
				HttpServletRequest request = ClientRequest.GLOBAL_REQUEST;
				clientIpAddress = request.getRemoteAddr();
				return clientIpAddress;
			} catch (Exception e) {
				if (i == intentos)
					throw e;
				Thread.sleep(tespera);
			}
		}
		return clientIpAddress;
	}

    public static String mapAccount(String acc_id_cajero) throws Exception {
        //se pregunta si los primeros dos números de la cuenta son 00 para saber si son cuentas nuevas y poder hacer un trim
        // si son cuentas anteriores las dejará tan cual aplicando únicamente el casta a entero.  
        /* String tmp = acc_id_cajero.substring(0,2);
         log.info("Substring " +tmp);

        if (tmp=="00"){
            log.info("Es cuenta SIGA ");
            acc_id_cajero = String.valueOf( Integer.parseInt(acc_id_cajero) );

        }else{
            log.info("Es cuenta anterior GT");
            log.info("Cuenta:: "+acc_id_cajero);
            acc_id_cajero = AccesoCajerosMngr.getAccountMap(acc_id_cajero);
        }*/

        /* Se comenta el parseo a long, pues le quitaba los ceros a la izquierda
         acc_id_cajero = String.valueOf( Long.parseLong(acc_id_cajero) );
         */

        if (acc_id_cajero.length() == 10 || acc_id_cajero.length() == 11) {
            acc_id_cajero = AccesoCajerosMngr.getAccountMap(acc_id_cajero);
        }

        return acc_id_cajero;

    }
}
