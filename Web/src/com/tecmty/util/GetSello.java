 package com.tecmty.util;

import java.security.PrivateKey;
import org.apache.commons.codec.binary.Base64;
import java.security.Signature;
import java.io.InputStream;
import org.apache.commons.ssl.PKCS8Key;
import java.io.FileInputStream;
import java.util.HashMap;

public class GetSello
{
    public static void main(final String[] args) {
        String sSello = "";
        final String sCadenaOriginal = args[0];
        final String sCadena_Original = ReplaceChar(sCadenaOriginal);
        final String sClave = args[1];
        final String sCert = args[2];
        try {
            sSello = encodeSHA256(sCadena_Original, sClave, sCert, null);
        }
        catch (Exception e) {
            System.out.println("ERROR ********** " + e.getMessage());
        }
        System.out.println(sSello);
    }
    
    public static String encodeSHA256(final String cadena_original, final String clave_privada, final String cert_publico, final HashMap hmParamGen) throws Exception {
        String sPaso = "";
        FileInputStream fin = null;
        String selloDigital = "";
        boolean isException = false;
        Exception eExcep = null;
        try {
            sPaso = "1";
            fin = new FileInputStream(cert_publico);
            sPaso = "2";
            final PKCS8Key pkcs8 = new PKCS8Key((InputStream)fin, clave_privada.toCharArray());
            sPaso = "3";
            final PrivateKey pk = pkcs8.getPrivateKey();
            sPaso = "4";
            final Signature firma = Signature.getInstance("SHA256withRSA");
            sPaso = "5";
            firma.initSign(pk);
            sPaso = "6";
            firma.update(cadena_original.getBytes("UTF-8"));
            sPaso = "7";
            final byte[] cadenaFirmada = firma.sign();
            sPaso = "8";
            selloDigital = new String(Base64.encodeBase64(cadenaFirmada));
            sPaso = "9";
        }
        catch (Exception e) {
            isException = true;
            eExcep = e;
        }
        finally {
            try {
                sPaso = "10";
                fin.close();
                sPaso = "11";
            }
            catch (Exception ex) {
                throw new Exception(sPaso + " && cadena:" + cadena_original + " && clave:" + clave_privada + " && cert:" + cert_publico + " && " + ex.getMessage());
            }
            if (isException) {
                throw new Exception(sPaso + " && cadena:" + cadena_original + " && clave:" + clave_privada + " && cert:" + cert_publico + " && " + eExcep.getMessage());
            }
        }
        return selloDigital;
    }
    
    public static String ReplaceChar(final String cadena_original) {
        String sCadena_Original = "";
        sCadena_Original = cadena_original;
        sCadena_Original = sCadena_Original.replaceAll("_esp_", " ");
        sCadena_Original = sCadena_Original.replaceAll("_amp_", "&");
        sCadena_Original = sCadena_Original.replaceAll("_ADIE_", "\u00c4");
        sCadena_Original = sCadena_Original.replaceAll("_adie_", "\u00e4");
        sCadena_Original = sCadena_Original.replaceAll("_EDIE_", "\u00cb");
        sCadena_Original = sCadena_Original.replaceAll("_edie_", "\u00eb");
        sCadena_Original = sCadena_Original.replaceAll("_IDIE_", "\u00cf");
        sCadena_Original = sCadena_Original.replaceAll("_idie_", "\u00ef");
        sCadena_Original = sCadena_Original.replaceAll("_ODIE_", "\u00d6");
        sCadena_Original = sCadena_Original.replaceAll("_odie_", "\u00f6");
        sCadena_Original = sCadena_Original.replaceAll("_UDIE_", "\u00dc");
        sCadena_Original = sCadena_Original.replaceAll("_udie_", "\u00fc");
        sCadena_Original = sCadena_Original.replaceAll("_ENE_", "\u00d1");
        sCadena_Original = sCadena_Original.replaceAll("_ene_", "\u00f1");
        sCadena_Original = sCadena_Original.replaceAll("_gui_", "-");
        sCadena_Original = sCadena_Original.replaceAll("_aacento_", "\u00e1");
        sCadena_Original = sCadena_Original.replaceAll("_AACENTO_", "\u00c1");
        sCadena_Original = sCadena_Original.replaceAll("_eacento_", "\u00e9");
        sCadena_Original = sCadena_Original.replaceAll("_EACENTO_", "\u00c9");
        sCadena_Original = sCadena_Original.replaceAll("_iacento_", "\u00ed");
        sCadena_Original = sCadena_Original.replaceAll("_IACENTO_", "\u00cd");
        sCadena_Original = sCadena_Original.replaceAll("_oacento_", "\u00f3");
        sCadena_Original = sCadena_Original.replaceAll("_OACENTO_", "\u00d3");
        sCadena_Original = sCadena_Original.replaceAll("_uacento_", "\u00fa");
        sCadena_Original = sCadena_Original.replaceAll("_UACENTO_", "\u00da");
        return sCadena_Original;
    }
}
