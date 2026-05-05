package com.tecmty.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
import com.google.zxing.qrcode.QRCodeWriter;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;

import java.awt.image.BufferedImage;

import java.io.File;
import java.io.FileOutputStream;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.imageio.ImageIO;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import javax.sql.DataSource;


public class QRCode {
    public QRCode() {
    }
    
    // Image properties
    private static final int qr_image_width = 200;
    private static final int qr_image_height = 200;
    private static final String IMAGE_FORMAT = "jpg";
    
    public static void main(String[] args) {
        //String tipo = args[0]; //Esta línea habilitada para producción
        String tipo = "Pagos"; //Esta línea habilitada para testing, debe comenzar con un tipo
        //System.out.println(args[1]+"\n"+args[2]+"\n"+args[3]);
        String sRet = "Opcion Invalida";
        if(tipo.equals("Factura")){
            //sRet = createCBBSubSec("0","12","1","201708", "/sigg/cbb/facturas/", "jdbc:oracle:thin:@//192.168.1.4:1521/desdemo.tecnomty.com","SIGEQA","mty_t2017");
            sRet = createCBBSubSec(args[1], args[2], args[3], args[4],args[5],args[6],args[7],args[8]);
        }
        else if(tipo.equals("FacturaCliente")){
            //sRet = createCBBCliente("81422","473","201708", "/sigg/cbb/cliente/", "jdbc:oracle:thin:@//192.168.1.4:1521/desdemo.tecnomty.com","SIGEQA","mty_t2017");
            sRet = createCBBCliente(args[1], args[2], args[3], args[4],args[5],args[6],args[7]);
        }
        else if(tipo.equals("NotaCredito")){
            //sRet = createCBBCNote("4500","201709", "/sigg/cbb/cnote/", "jdbc:oracle:thin:@//192.168.1.4:1521/desdemo.tecnomty.com","SIGEQA","mty_t2017");
            sRet = createCBBCNote(args[1], args[2], args[3], args[4],args[5],args[6]);
        }
         else if(tipo.equals("Pagos")){
             sRet = createCBBPagos( "354", "/sigg/cbb/pagos/", "jdbc:oracle:thin:@//187.216.33.19:15211/SIGE.GNN.COM.MX","SCG","SIM54.SCG");
            // sRet = createCBBPagos(args[1], args[2], args[3], args[4],args[5]);
         }
        System.out.println("Resultado: " + sRet);
    }
    
    public static String createCBBCliente(String invoiceId, String folId, String period, String pathBase, String conString, String conUser, String conPass) {
        String sRet = "CORRECTO";
        Connection con = null;
        boolean conInfo = false;
        String sAnio=period.substring(0,4)+"/";
        String sMes=period.substring(4,6)+"/";
        String path = pathBase + sAnio + sMes ;
        try {
            File directorio = new File(path);
            directorio.mkdirs();
            con = getConnection(conString, conUser, conPass,"",false,"oracle.jdbc.driver.OracleDriver");
            String sSQL = GET_CBB_TEXT_CLN;
            List lParams = new ArrayList();
            lParams.add(invoiceId);
            lParams.add(folId);
            for(Iterator it = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                if(!conInfo)
                    conInfo = true;
                HashMap hmTmp = (HashMap)it.next();
                String sRes = generaCBB(path, (String)hmTmp.get("NOMBRE"), (String)hmTmp.get("CBB_TEXT"));
                if(!"GENERADO CORRECTAMENTE".equals(sRes)){
                    throw new Exception("Imposible generar la factura " + hmTmp.get("NOMBRE"));
                }
            }
            if(!conInfo)
                throw new Exception("Sin informacion");
        } catch (Exception e) {
           sRet = "INCORRECTO: " + e.getMessage();
        } finally{
            try{
                con.close();
            }catch(Exception r){
                r.getMessage();
            }
        }
        return sRet;
    }    
    
    private static final String GET_CBB_TEXT_CLN = 
    "SELECT 'CLN_'||HI.INVOICE_ID NOMBRE, \n" +
    "       'https://verificacfdi.facturaelectronica.sat.gob.mx/default.aspx'||\n" + 
    "        '?id='||UUID||\n" + 
    "        CHR(38)||'re='||INSYS.RFC_COMPANY||\n" + 
    "        CHR(38)||'rr='||nvl(C.CLN_RFC,'XAXX010101000')||\n" + 
    "        CHR(38)||'tt='||HIXML.TOTAL_AMOUNT||\n" + 
    "        CHR(38)||'fe='||substr(HIXML.ENCRYPTED_STRING_CFD,length(HIXML.ENCRYPTED_STRING_CFD)-7, 8) \n" + 
    "        CBB_TEXT \n" +
    "FROM HIS_INVOICE_FOLIOS HI \n" + 
    "LEFT JOIN HIS_INVOICE_X_XML HIXML ON (HI.INVOICE_ID = HIXML.INVOICE_ID) \n" + 
    "LEFT JOIN CFD_SERIES_FOLIOS CFD ON (HIXML.SERIE_TRANSACTION_ID = CFD.SERIE_TRANSACTION_ID ) \n" + 
    "LEFT JOIN INVOICE_SYSTEM INSYS ON (CFD.INSYS_ID = INSYS.INSYS_ID) \n" + 
    "LEFT JOIN CLIENTS C ON (HI.CLN_INVOICE_ID = C.CLN_ID) \n" + 
    "WHERE 1=1 \n" + 
    "AND HI.INVOICE_ID = ?\n" + 
    "AND HI.FOL_ID = ?";
    
    public static String createCBBCNote(String cnoteId, String period, String pathBase, String conString, String conUser, String conPass) {
        String sRet = "CORRECTO";
        Connection con = null;
        boolean conInfo = false;
        String sAnio=period.substring(0,4)+"/";
        String sMes=period.substring(4,6)+"/";
        String path = pathBase + sAnio + sMes ;
        try {
            File directorio = new File(path);
            directorio.mkdirs();
            con = getConnection(conString, conUser, conPass,"",false,"oracle.jdbc.driver.OracleDriver");
            String sSQL = GET_CBB_TEXT_CNOTE;
            List lParams = new ArrayList();
            lParams.add(cnoteId);
            lParams.add(cnoteId);
            for(Iterator it = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                if(!conInfo)
                    conInfo = true;
                HashMap hmTmp = (HashMap)it.next();
                String sRes = generaCBB(path, (String)hmTmp.get("NOMBRE"), (String)hmTmp.get("CBB_TEXT"));
                if(!"GENERADO CORRECTAMENTE".equals(sRes)){
                    throw new Exception("Imposible generar la factura " + hmTmp.get("NOMBRE"));
                }
            }
            if(!conInfo)
                throw new Exception("Sin informacion");
        } catch (Exception e) {
           sRet = "INCORRECTO: " + e.getMessage();
        } finally{
            try{
                con.close();
            }catch(Exception r){
                r.getMessage();
            }
        }
        return sRet;
    }  
    
    public static final String GET_CBB_TEXT_CNOTE = 
    "SELECT 'CN_'||HIXML.FOLIO NOMBRE, \n" + 
    "       'https://verificacfdi.facturaelectronica.sat.gob.mx/default.aspx'||\n" + 
    "       '?id='||UUID||\n" + 
    "       CHR(38)||'re='||INSYS.RFC_COMPANY||\n" + 
    "       CHR(38)||'rr='|| \n" + 
    "           CASE WHEN C.CLN_ID IS NOT NULL \n" + 
    "            THEN NVL(C.CLN_RFC,'XAXX010101000') \n" + 
    "            ELSE NVL(C2.CLN_RFC,'XAXX010101000') \n" + 
    "           END||\n" + 
    "       CHR(38)||'tt='||HIXML.TOTAL_AMOUNT||\n" + 
    "       CHR(38)||'fe='||substr(HIXML.ENCRYPTED_STRING_CFD,length(HIXML.ENCRYPTED_STRING_CFD)-7, 8) \n" + 
    "       CBB_TEXT, \n" +
    "       c.CLN_id,\n" + 
    "       c2.cln_id\n" + 
    "FROM HIS_DISCOUNTS HD \n" + 
    "LEFT JOIN HIS_INVOICE_X_XML HIXML ON (HD.CNOTE_ID = HIXML.CNOTE_ID) \n" + 
    "LEFT JOIN CFD_SERIES_FOLIOS CFD ON (HIXML.SERIE_TRANSACTION_ID = CFD.SERIE_TRANSACTION_ID ) \n" + 
    "LEFT JOIN INVOICE_SYSTEM INSYS ON (CFD.INSYS_ID = INSYS.INSYS_ID) \n" + 
    "LEFT JOIN ACCOUNTS A ON (HD.ACC_ID = A.ACC_ID)\n" + 
    "LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) \n" + 
    "LEFT JOIN FOLIOS F ON (HD.FOL_ID = F.FOL_ID)\n" + 
    "LEFT JOIN CLIENTS C2 ON (F.CLN_ID = C2.CLN_ID )\n" + 
    "WHERE 1=1 \n" + 
    "AND HD.CNOTE_ID = ? \n" + 
    "UNION all \n" + 
    "SELECT 'CN_'||HIXML.CNOTE_ID NOMBRE, \n" + 
    "'https://verificacfdi.facturaelectronica.sat.gob.mx/default.aspx'||  \n" + 
    "'?id='||UUID|| \n" + 
    "CHR(38)||'re='||INSYS.RFC_COMPANY|| \n" + 
    "CHR(38)||'rr='||" +
        "CASE WHEN C.CLN_ID IS NOT NULL  \n" + 
        "     THEN NVL(C.CLN_RFC,'XAXX010101000')   \n" + 
        "END|| \n" + 
    "CHR(38)||'tt='||HIXML.TOTAL_AMOUNT|| \n" + 
    "CHR(38)||'fe='||substr(HIXML.ENCRYPTED_STRING_CFD,length(HIXML.ENCRYPTED_STRING_CFD)-7, 8)  \n" + 
    "CBB_TEXT, \n" + 
    "c.CLN_id, c.CLN_id \n" + 
    "FROM HIS_INVOICE HI  \n" + 
    "LEFT JOIN HIS_INVOICE_X_XML HIXML ON ((TO_CHAR(HI.INVOICE_ID)) = HIXML.FOLIO)  \n" + 
    "LEFT JOIN RELATIONSHIP_UUID RU ON (HIXML.UUID = RU.MAIN_UUID) \n" + 
    "LEFT JOIN CFD_SERIES_FOLIOS CFD ON (HIXML.SERIE_TRANSACTION_ID = CFD.SERIE_TRANSACTION_ID )   \n" + 
    "LEFT JOIN INVOICE_SYSTEM INSYS ON (CFD.INSYS_ID = INSYS.INSYS_ID) \n" + 
    "LEFT JOIN ACCOUNTS A ON (HI.ACC_ID = A.ACC_ID) \n" + 
    "LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)   \n" + 
    "WHERE 1=1  \n" + 
    "AND RU.TYPE_RELATION = '07' \n" + 
    "AND HIXML.CNOTE_ID = RU.CNOTE_ID \n" + 
    "AND HIXML.XML_TYPE = 'EP'  \n" + 
    "AND HIXML.PAYMENT_FORM = '30' \n" + 
    "AND HIXML.PAYMENT_METHOD = 'PUE' " +
    "AND HIXML.CNOTE_ID = ? ";
    
    public static String createCBBSubSec(String accId, String subId, String secId, String period, String pathBase, String conString, String conUser, String conPass) {
        String sRet = "CORRECTO";
        Connection con = null;
        boolean conInfo = false;
        String sAnio=period.substring(0,4)+"/";
        String sMes=period.substring(4,6)+"/";
        String path = pathBase + sAnio + sMes + subId + "/" + secId + "/";
        try {
            File directorio = new File(path);
            directorio.mkdirs();
            con = getConnection(conString, conUser, conPass,"",false,"oracle.jdbc.driver.OracleDriver");
            String sSQL = GET_CBB_TEXT;
            List lParams = new ArrayList();
            lParams.add(subId);
            lParams.add(secId);
            lParams.add(period);
            if(!accId.equals("0")){
                lParams.add(accId);
                sSQL += " and HI.acc_id = ? ";
            }
            for(Iterator it = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                if(!conInfo)
                    conInfo = true;
                HashMap hmTmp = (HashMap)it.next();
                String sRes = generaCBB(path, (String)hmTmp.get("NOMBRE"), (String)hmTmp.get("CBB_TEXT"));
                if(!"GENERADO CORRECTAMENTE".equals(sRes)){
                    throw new Exception("Imposible generar la factura " + hmTmp.get("NOMBRE"));
                }
                if(hmTmp.get("CB128") != null && ((String)hmTmp.get("CB128")).equals("1") ){
                    sRes = generaCB128(path, (String)hmTmp.get("NOMBRE"), (String)hmTmp.get("ACC_ID"), (String)hmTmp.get("CCC_DUE_DATE"), (String)hmTmp.get("TOTAL_AMOUNT"), (String)hmTmp.get("BC_PREFIJO"), (String)hmTmp.get("LOT_BLOCK"), (String)hmTmp.get("LOT_LOT"));
                    if(!"GENERADO CORRECTAMENTE".equals(sRes)){
                        throw new Exception("Imposible generar la factura " + hmTmp.get("NOMBRE"));
                    }
                }
            }
            if(!conInfo)
                throw new Exception("Sin informacion");
        } catch (Exception e) {
           sRet = "INCORRECTO: " + e.getMessage();
        } finally{
            try{
                con.close();
            }catch(Exception r){
                r.getMessage();
            }
        }
        return sRet;
    }  
    
    public static String generaCB128(String path, String nombre, String accId, String dueDate, String totalAmount, String prefix, String manzana, String lote) {
        boolean finCorrecto = true;
        int width = 450;
        int height = 80;
        String err = "";

        BitMatrix bitMatrix;
        try {
            String sData = dataCB128(accId, dueDate, totalAmount, prefix, manzana, lote);
            bitMatrix = new Code128Writer().encode(sData, BarcodeFormat.CODE_128, width, height, null);
            MatrixToImageWriter.writeToStream(bitMatrix, IMAGE_FORMAT, new FileOutputStream(new File(path + "CB" + nombre + "." + IMAGE_FORMAT)));
        } catch (Exception e) {
            //System.out.println("ERROR!!!: " + e.getMessage());
            err = e.getMessage();
            finCorrecto = false;
        }
        String sRet = "";
        if (finCorrecto) {
            //System.out.println("Ejecucion Correcta");
            //sRet = nombre + "." + IMAGE_FORMAT;
            sRet = "GENERADO CORRECTAMENTE";
        } else {
            //System.out.println("Ejecucion con Errores");
            sRet = "ERROR: " + err;
        }
        return sRet;
    } 
    
    public static String dataCB128(String accId, String dueDate, String totalAmount, String prefix, String manzana, String lote) throws Exception{
        String sRet = "";
        double dTotalAmount = Double.parseDouble(totalAmount);
        
        if(prefix == null){
            if(dTotalAmount < 0)
                dTotalAmount = 0;
            
            String referencia = calcReferencia(accId, manzana, lote);
            
            if(referencia.length() > 14){
                throw new Exception("Se espera que la cuenta tenga menos de 15 posiciones");
            } else {
                String cantidad = String.valueOf( dTotalAmount );
                cantidad = cantidad.replaceAll("\\.","");
                if (cantidad.length() > 12 ){
                    throw new Exception ("Se espera que el importe tenga menos de 13 posiciones");
                } else {
                    sRet = lPad(referencia, 14, '0') + lPad(cantidad, 12, '0');
                }
            }
        }else{ /*En caso SI tener un prefijo, utiliza el algoritmo Base 10 para OXXO*/
        
            if(dTotalAmount < 0)
                dTotalAmount = 0;
            
            if( accId.length() > 8){
                throw new Exception ("Se espera que la cuenta tenga menos de 8 posiciones");
            } else{
                String cantidad = String.valueOf( dTotalAmount );
                cantidad = cantidad.replaceAll("\\.","");
                if (cantidad.length() > 12 ){
                    throw new Exception ("Se espera que el importe tenga menos de 13 posiciones");
                } else {
                    /* Realiza el Codigo de Barras y pega el Digito Verificador*/
                    sRet = lPad(prefix,2,'0') + lPad(accId, 9, '0') + lPad(dueDate, 8, '0') + lPad(cantidad, 12, '0');
                    sRet = sRet + getDV10(sRet);
                }
            }
        }
        return sRet;
    }
    
    public static String generaCBB(String path, String nombre, String data) {
        boolean finCorrecto = true;

        // Encode URL in QR format
        BitMatrix matrix;
        Writer writer = new QRCodeWriter();
        try {
            matrix = 
                    writer.encode(data, BarcodeFormat.QR_CODE, qr_image_width, qr_image_height);
        } catch (WriterException e) {
            e.printStackTrace(System.err);
            return "Error: " + e.getMessage();
        }

        // Create buffered image to draw to
        BufferedImage image = 
            new BufferedImage(qr_image_width, qr_image_height, 
                              BufferedImage.TYPE_INT_RGB);

        // Iterate through the matrix and draw the pixels to the image
        for (int y = 0; y < qr_image_height; y++) {
            for (int x = 0; x < qr_image_width; x++) {
                int grayValue = (matrix.get(x, y) ? 0 : 1);
                image.setRGB(x, y, (grayValue == 0 ? 0 : 0xFFFFFF));
            }
        }
        String err = "";
        try {
            // Write the image to a file
            FileOutputStream qrCode = new FileOutputStream(path + nombre + "." + IMAGE_FORMAT);
            ImageIO.write(image, IMAGE_FORMAT, qrCode);

            qrCode.close();
        } catch (Exception e) {
            //System.out.println("ERROR!!!: " + e.getMessage());
            err = e.getMessage();
            finCorrecto = false;
        }
        String sRet = "";
        if (finCorrecto) {
            //System.out.println("Ejecucion Correcta");
            //sRet = nombre + "." + IMAGE_FORMAT;
            sRet = "GENERADO CORRECTAMENTE";
        } else {
            //System.out.println("Ejecucion con Errores");
            sRet = "ERROR: " + err;
        }
        return sRet;
    }  
    
    private static final String GET_CBB_TEXT= 
    "select TO_CHAR(HI.INVOICE_ID) NOMBRE, " +
    "       'https://verificacfdi.facturaelectronica.sat.gob.mx/default.aspx'||\n" + 
    "       '?id='||UUID||\n" + 
    "       chr(38)||'re='||INSYS.RFC_COMPANY||\n" + 
    "       chr(38)||'rr='||nvl(C.CLN_RFC,'XAXX010101000')||\n" + 
    "       chr(38)||'tt='||HIXML.TOTAL_AMOUNT||\n" + 
    "       chr(38)||'fe='||substr(HIXML.ENCRYPTED_STRING_CFD,length(HIXML.ENCRYPTED_STRING_CFD)-7, 8)\n" + 
    "       CBB_TEXT, \n" +
    "       INSYS.BC_PREFIJO, TO_CHAR(HI.CCC_DUE_DATE, 'DDMMYYYY') CCC_DUE_DATE, TO_CHAR(HI.ACC_ID) ACC_ID,  TO_CHAR(TO_NUMBER(HIXML.TOTAL_AMOUNT)) TOTAL_AMOUNT, l.LOT_BLOCK, L.LOT_LOT, GP.VALUE CB128\n" +
    "from his_invoice hi\n" + 
    "LEFT JOIN his_invoice_x_xml HIXML ON (HI.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
    "LEFT JOIN CFD_SERIES_FOLIOS CFD ON (HIXML.SERIE_TRANSACTION_ID = CFD.SERIE_TRANSACTION_ID )\n" + 
    "LEFT JOIN INVOICE_SYSTEM INSYS ON (CFD.INSYS_ID = INSYS.INSYS_ID)\n" + 
    "LEFT JOIN CLIENTS C ON (HI.CLN_ID = C.CLN_ID)\n" +
    "LEFT JOIN LOTS L ON (L.lot_id = HI.LOT_ID)\n" +
    "LEFT JOIN GENERAL_PARAMETERS GP ON( GP.NAME = 'BC_FROM_JAVA' )" + 
    "where 1=1\n" + 
    "and HI.sub_id = ? \n" + 
    "and HI.sec_id = ? \n" + 
    "and HI.ccc_period = ? ";
    
    public static Connection getConnection(String url_str, String user_id, 
                                           String passwd, 
                                           String datasource_name, 
                                           boolean datasource_connection, 
                                           String driver) throws SQLException {
        Connection cRet = null;
        if (datasource_connection) {
            try {
                InitialContext ic = new InitialContext();
                DataSource ds = (DataSource)ic.lookup(datasource_name);
                cRet = ds.getConnection();
            } catch (NamingException e) {
                SQLException sqlEx = 
                    new SQLException("Error al obtener la fuente de datos (DataSource)... verifica que este definida bajo " + 
                                     datasource_name);
                sqlEx.initCause(e);
                throw sqlEx;
            }
        } else {
            try {
                Class.forName(driver);
            } catch (ClassNotFoundException e) {
                System.out.println(e.getMessage());
            }
            cRet = DriverManager.getConnection(url_str, user_id, passwd);
        }
        // el commit lo hacemos manual...
        cRet.setAutoCommit(false);
        // manejamos el nivel de aislamiento de transaccion de la manera mas segura...
        cRet.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
        return cRet;
    }
    
    public static String lPad(String sOrg, int length, char caracter) {
        if (sOrg == null)
            sOrg = "";
        int chars = length - sOrg.length();
        if (chars <= 0)
            return sOrg.substring(0, length);

        char[] newChars = new char[chars];
        for (int i = 0; i < chars; i++)
            newChars[i] = caracter;
        return new String(newChars).concat(sOrg);
    }

    public static String rPad(String sOrg, int length, char caracter) {
        if (sOrg == null)
            sOrg = "";
        int chars = length - sOrg.length();
        if (chars <= 0)
            return sOrg.substring(0, length);

        char[] newChars = new char[chars];
        for (int i = 0; i < chars; i++)
            newChars[i] = caracter;
        return sOrg.concat(new String(newChars));
    }
    public static String lPad(String pad, String cadena) {
        int limit = pad.length()-cadena.length();
        String sTmp = "";
        if(limit >= 0){
            for(int i = 0; i < limit; i++)
                sTmp += "0";
            return sTmp + cadena;
        }
        return "";
    }
    
    public static int getDV10(String num){    
    
         //variáveis de instancia  
         int soma = 0;  
         int resto = 0;  
         int dv = 0;  
         String[] numeros = new String[num.length()+1];  
         int multiplicador = 2;  
         String aux;  
         String aux2;  
         String aux3;  
           
         for (int i = num.length(); i > 0; i--) {               
             //Multiplica da direita pra esquerda, alternando os algarismos 2 e 1  
             if(multiplicador%2 == 0){  
                 // pega cada numero isoladamente    
                 numeros[i] = String.valueOf(Integer.valueOf(num.substring(i-1,i)).intValue() *2);  
                 multiplicador = 1;  
             }else{  
                 numeros[i] = String.valueOf(Integer.valueOf(num.substring(i-1,i)).intValue() *1);  
                 multiplicador = 2;  
             }  
         }    
           
         // Realiza a soma dos campos de acordo com a regra  
         for(int i = (numeros.length-1); i > 0; i--){  
             aux = String.valueOf(Integer.valueOf(numeros[i]));  
               
             if(aux.length()>1){  
                 aux2 = aux.substring(0,aux.length()-1);               
                 aux3 = aux.substring(aux.length()-1,aux.length());  
                 numeros[i] = String.valueOf(Integer.valueOf(aux2).intValue() + Integer.valueOf(aux3).intValue());               
             }  
             else{  
                 numeros[i] = aux;             
             }  
         }  
           
         //Realiza a soma de todos os elementos do array e calcula o digito verificador  
         //na base 10 de acordo com a regra.       
         for(int i = numeros.length; i > 0 ; i--){  
             if(numeros[i-1] != null){  
                 soma += Integer.valueOf(numeros[i-1]).intValue();  
             }  
         }  
         resto = soma%10;
         
         if (resto == 0){
             dv = 0;
         }else{
            dv = 10 - resto;  
         }
           
         //retorna o digito verificador  
         return dv;  
     } 
     
    public static String calcReferencia(String accId,String manzana,String lote) {
        String cad = accId;
        long longitud = 0;
        String digito = "";
        try {
            //Cambios en la referencia
            String manTmp = manzana, lotTmp = lote;
            long maxCadena = 6;
            long maxMan = 4, maxLot = 3; //Ingresar a parametros generales
            //Si la longitud de la manzana es menor al numero maximo de caracteres de una manzana
            longitud = manTmp.length();
            if (longitud < maxMan) {
                // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                longitud = maxMan - longitud;
                for (int i = 0; i < longitud; i++)
                    manTmp = "0" + manTmp;
            }
            //Si la longitud del lote es menor al numero maximo de caracteres de un lote
            longitud = lotTmp.length();
            if (longitud < maxLot) {
                // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                longitud = maxLot - longitud;
                for (int i = 0; i < longitud; i++)
                    lotTmp = "0" + lotTmp;
            }
            //Si la longitud de la cuenta es menor al numero maximo de caracteres de una cuenta
            longitud = accId.length();
            if (longitud < maxCadena) {
                // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                longitud = maxCadena - longitud;
                for (int i = 0; i < longitud; i++)
                    cad = "0" + cad;
            }
            cad = manTmp+lotTmp+cad;
            int vCta2 = 0;
            // Se crea un arreglo de enteros de la longitud maxima que puede tener una cuenta
            int[] vCta = new int[cad.length()];
            int xdiv = 0;
            int qver;
            for (int iI = 0; iI < cad.length(); 
                 iI++) { // se itera hasta la longitud maxima
                if ((iI + 1) % 2 == 
                    0) // se suma 1 al indice y se divide entre 2 si el modulo da 0 la variable
                    xdiv = 1; // xdiv sera igual a 1
                else //si no
                    xdiv = 2; // xdiv sera igual a 2
                // xdiv se multiplica por el digito de la cuenta de la posicion iI
                vCta[iI] = 
                        Integer.parseInt(String.valueOf(cad.charAt(iI))) * xdiv;
                //si el resultado de la multiplicacion son 2 digitos
                if (vCta[iI] > 9) {
                    String vctas = String.valueOf(vCta[iI]);
                    String subStr = vctas.substring(0, 1);
                    String subStr1 = vctas.substring(1, 2);
                    vCta[iI] = 
                            (Integer.parseInt(subStr)) + (Integer.parseInt(subStr1)); //se suman los 2 digitos
                }
                vCta2 = vCta2 + vCta[iI]; // contador de vCta[iI] 
            }
            if (vCta2 > 9) { //Si la suma son 2 digitos
                if ((Integer.parseInt((String.valueOf(vCta2)).substring(1, 
                                                                        2))) != 
                    0) { //
                    // el primer digito se asigna a la variable x
                    String x = String.valueOf(vCta2).substring(0, 1);
                    int x2 = Integer.parseInt(x) + 1; // a x2 se le asigna x1+1
                    String x1 = 
                        x2 + "0"; // a x1 se le asigan x2 y se le concatena un 0 (cero) a la derecha
                    qver = 
    Integer.parseInt(x1) - vCta2; // a x1 se le resta vCta2 y se asigna a qver
                } else {
                    //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia
                    qver = 0;
                }
            } else {
                //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia    
                qver = 10 - vCta2;
            }
            digito = cad + String.valueOf(qver);
        } catch (Exception e) {
            System.out.println("Error" + e);
        }
        return digito; //numero de referencia
    }
   
    public static String createCBBPagos(String processPnum, String pathBase, String conString, String conUser, String conPass) {
        String sRet = "CORRECTO";
        Connection con = null;
        boolean conInfo = false;
       /* String sAnio=period.substring(0,4)+"/";
        String sMes=period.substring(4,6)+"/";
        String path = pathBase + sAnio + sMes ;*/
        try {
            /*File directorio = new File(path);
            directorio.mkdirs();*/
            con = getConnection(conString, conUser, conPass,"",false,"oracle.jdbc.driver.OracleDriver");
            String sSQL = GET_CBB_TEXT_PPNUM;
            List lParams = new ArrayList();
            /*lParams.add(processPnum);
            lParams.add(processPnum);*/
            for(Iterator it = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                if(!conInfo)
                    conInfo = true;
                    
                    
                HashMap hmTmp = (HashMap)it.next();
                
                //todo crear el directorio dinamicamente
                 String sAnio=((String)hmTmp.get("DATETIME_EMISSION")).substring(0,4)+"/";
                 String sMes=((String)hmTmp.get("DATETIME_EMISSION")).substring(5,7)+"/";
                 String sDia=((String)hmTmp.get("DATETIME_EMISSION")).substring(8,10)+"/";
                 String path = pathBase + sAnio + sMes + sDia ;
                File directorio = new File(path);
                directorio.mkdirs();                
                String sRes = generaCBB(path, (String)hmTmp.get("NOMBRE"), (String)hmTmp.get("CBB_TEXT"));
                if(!"GENERADO CORRECTAMENTE".equals(sRes)){
                    throw new Exception("Imposible generar la factura " + hmTmp.get("NOMBRE"));
                }
            }
            if(!conInfo)
                throw new Exception("Sin informacion");
        } catch (Exception e) {
           sRet = "INCORRECTO: " + e.getMessage();
        } finally{
            try{
                con.close();
            }catch(Exception r){
                r.getMessage();
            }
        }
        return sRet;
    }  

  public static final String GET_CBB_TEXT_PPNUM =
 "   select TO_CHAR(HP.FOLIO ) NOMBRE, \n" +
 "   'https://verificacfdi.facturaelectronica.sat.gob.mx/default.aspx'||  \n" +
 "          '?id='||UUID||  \n" +
 "          chr(38)||'re='|| INSYS.RFC_COMPANY|| \n" +
 "          chr(38)||'rr='|| \n" +
 "   CASE WHEN C.CLN_ID IS NOT NULL   \n" +
 "   THEN NVL(C.CLN_RFC,'XAXX010101000')   \n" +
 "   ELSE NVL(C2.CLN_RFC,'XAXX010101000')   \n" +
 "   END||  \n" +
 "          chr(38)||'tt='||HP.TOTAL_AMOUNT||  \n" +
 "          chr(38)||'fe='||substr(HP.ENCRYPTED_STRING_CFD,length(HP.ENCRYPTED_STRING_CFD)-7, 8) CBB_TEXT,  \n" +
 "          INSYS.BC_PREFIJO,  \n" +
 "          P.CCC_PERIOD CCC_PERIOD,  \n" +
 "          TO_CHAR(P.PAYMENT_DATE, 'DDMMYYYY') PAYMENT_DATE,   \n" +
 "          TO_CHAR(P.ACC_ID ) ACC_ID,   \n" +
 "          TO_CHAR(P.FOL_ID) FOL_ID, \n" +
 "          TO_CHAR(TO_NUMBER(HP.TOTAL_AMOUNT)) TOTAL_AMOUNT,  \n" +
 "          GP.VALUE CB128, hp.DATETIME_EMISSION \n" +
 "   from payments P  \n" +
 "   LEFT JOIN his_payments_x_xml hp ON (P.PAYMENT_ID = HP.PAYMENT_ID) \n" +
 "   LEFT JOIN CFD_SERIES_FOLIOS CFD ON (HP.SERIE_TRANSACTION_ID = CFD.SERIE_TRANSACTION_ID) \n" +
 "   LEFT JOIN INVOICE_SYSTEM INSYS  ON (CFD.INSYS_ID = INSYS.INSYS_ID) \n" +
 "   LEFT JOIN ACCOUNTS A ON (P.ACC_ID = A.ACC_ID) \n" +
 "   LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) \n" +
 "   LEFT JOIN FOLIOS  F ON (P.FOL_ID = F.FOL_ID) \n" +
 "   LEFT JOIN CLIENTS C2 ON (F.CLN_ID = C2.CLN_ID) \n" +
 "   LEFT JOIN GENERAL_PARAMETERS GP ON( GP.NAME = 'BC_FROM_JAVA' ) \n" +
 "   where 1=1  \n" +
 "   AND HP.payment_id = 1386913 \n" +
 "   UNION all \n" +
 "   select TO_CHAR(HIXML.FOLIO ) NOMBRE, \n" +
 "   'https://verificacfdi.facturaelectronica.sat.gob.mx/default.aspx'||  \n" +
 "          '?id='||UUID||  \n" +
 "          chr(38)||'re='|| INSYS.RFC_COMPANY||  \n" +
 "          chr(38)||'rr='|| \n" +
 "   CASE WHEN C.CLN_ID IS NOT NULL   \n" +
 "   THEN NVL(C.CLN_RFC,'XAXX010101000')   \n" +
 "   ELSE NVL(C2.CLN_RFC,'XAXX010101000')   \n" +
 "   END||  \n" +
 "          chr(38)||'tt='||HIXML.TOTAL_AMOUNT|| \n" +
 "          chr(38)||'fe='||substr(HIXML.ENCRYPTED_STRING_CFD, length(HIXML.ENCRYPTED_STRING_CFD)-7, 8)  CBB_TEXT,  \n" +
 "          INSYS.BC_PREFIJO,  \n" +
 "          P.CCC_PERIOD CCC_PERIOD,  \n" +
 "          TO_CHAR(P.PAYMENT_DATE, 'DDMMYYYY') PAYMENT_DATE,   \n" +
 "          TO_CHAR(P.ACC_ID ) ACC_ID,   \n" +
 "          TO_CHAR(P.FOL_ID) FOL_ID, \n" +
 "          TO_CHAR(TO_NUMBER(HIXML.TOTAL_AMOUNT)) TOTAL_AMOUNT,  \n" +
 "          GP.VALUE CB128, HIXML.DATETIME_EMISSION \n" +
 "   from payments P \n" +
 "   LEFT JOIN his_INVOICE_x_xml HIXML ON (P.PAYMENT_ID = HIXML.PAYMENT_ID) \n" +
 "   LEFT JOIN CFD_SERIES_FOLIOS CFD ON (HIXML.SERIE_TRANSACTION_ID = CFD.SERIE_TRANSACTION_ID) \n" +
 "   LEFT JOIN INVOICE_SYSTEM INSYS  ON (CFD.INSYS_ID = INSYS.INSYS_ID) \n" +
 "   LEFT JOIN ACCOUNTS A ON (P.ACC_ID = A.ACC_ID) \n" +
 "   LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) \n" +
 "   LEFT JOIN FOLIOS  F ON (P.FOL_ID = F.FOL_ID) \n" +
 "   LEFT JOIN CLIENTS C2 ON (F.CLN_ID = C2.CLN_ID) \n" +
 "   LEFT JOIN GENERAL_PARAMETERS GP ON( GP.NAME = 'BC_FROM_JAVA' ) \n" +
 "   where 1=1  \n" +
 "   AND 1=2 ";
}
