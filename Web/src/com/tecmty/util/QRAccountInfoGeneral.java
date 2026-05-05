package com.tecmty.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
import com.google.zxing.qrcode.QRCodeWriter;


import com.tecmty.db.dao.AccountsDAO;

import java.awt.image.BufferedImage;

import java.io.File;

import java.io.FileOutputStream;

//import java.io.Writer;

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


public class QRAccountInfoGeneral {
    
    // Image properties
    private static final int qr_image_width = 200;
    private static final int qr_image_height = 200;
    private static final String IMAGE_FORMAT = "jpg";
    
    public static void main(String[] args) {
        
        String tipo = "Pagos";
        //System.out.println(args[1]+"\n"+args[2]+"\n"+args[3]);
        String sRet = "Opcion Invalida";
        try {
            if(tipo.equals("Pagos")){
                //sRet = createCBBCClientes("24565", "/sigg/CodigosQR/13/01/", "jdbc:oracle:thin:@//192.168.1.4:1521/desdemo.tecnomty.com","SIGEDES","mty_t2017");
                sRet = createCBBCClientes(args[0], args[1], args[2], args[3],args[4]);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Resultado: " + sRet);
    }
    public static final String GET_CLIENT =
    "SELECT DISTINCT AC.ACC_ID,\n" + 
    "              CL.CLN_NAME || ' ' || CL.CLN_LNAME_1 || ' ' || CL.CLN_LNAME_2 NAME,\n" + 
    "              CL.CLN_FISCAL_ADDR ,\n" +
    //"              LOT.SUB_ID ||'.'|| LOT.SEC_ID SUBSEC, \n" +
    //"              TO_CHAR(CL.CREATED_DATETIME, 'DD-MM-YYYY') FECHACREA,\n" +
    "              CM.MET_ID \n" + 
    "        FROM ACCOUNTS AC \n" +
    "             LEFT JOIN CLIENTS CL ON (CL.CLN_ID = AC.CLN_ID)\n" + 
    //"             LEFT JOIN LOTS LOT ON(LOT.LOT_ID = AC.LOT_ID) \n" +
    "             INNER JOIN CAT_METERS CM ON (CM.MET_ID = AC.MET_ID)\n" +
    "       WHERE 1 = 1 AND \n" + 
    "        AC.ACC_ID = ?";
    
    public static String createCBBCClientes(String noCuenta, String pathBase, String conString, String conUser, String conPass) {
        String sRet = "CORRECTO";
        Connection con = null;
        String path = "";
        boolean conInfo = false;
        /*String sAnio=period.substring(0,4)+"/";
        String sMes=period.substring(4,6)+"/";
        String path = pathBase + sAnio + sMes ;*/
        try {
            /*File directorio = new File(path);
            directorio.mkdirs();*/
            con = getConnection(conString, conUser, conPass,"",false,"oracle.jdbc.driver.OracleDriver");
            String sSQL = GET_CLIENT;
            List lParams = new ArrayList();
            lParams.add(noCuenta);
            String junTodo = "Cuenta:" + noCuenta;
            for(Iterator it = AccountsDAO.select(sSQL, lParams, con, null).iterator(); it.hasNext();){
                if(!conInfo)
                    conInfo = true;
                
                HashMap hmTmp = (HashMap)it.next();
                //todo crear el directorio dinamicamente
                /*String sDia=((String)hmTmp.get("FECHACREA")).substring(0,2)+"/";
                String sMes=((String)hmTmp.get("FECHACREA")).substring(3,5)+"/";
                String sAnio=((String)hmTmp.get("FECHACREA")).substring(6,10)+"/";*/
                path = pathBase;
                /*String subsec[] = ((String)hmTmp.get("SUBSEC")).split("\\.");
                String sub = subsec[0] + "/";
                String sec = subsec[1] + "/";
                path = pathBase + sub + sec;*/
                junTodo += "&Direccion:" + (String)hmTmp.get("CLN_FISCAL_ADDR") + "&Nombre:" +  (String)hmTmp.get("NAME") +
                "&Medidor:" + (String)hmTmp.get("MET_ID");
                File directorio = new File(path);
                directorio.mkdirs();                
                //String sRes = generaCBB(path, (String)hmTmp.get("NOMBRE"), (String)hmTmp.get("CBB_TEXT"));
                String sRes = generaCBB(path, noCuenta, junTodo);
                if(!"GENERADO CORRECTAMENTE".equals(sRes)){
                    throw new Exception("Imposible generar el QR de la cuenta de: " + hmTmp.get("NOMBRE"));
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
        if(sRet.equals("INCORRECTO:")){
            return sRet;
        }else{
            return sRet + "." + path;
        }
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
}
