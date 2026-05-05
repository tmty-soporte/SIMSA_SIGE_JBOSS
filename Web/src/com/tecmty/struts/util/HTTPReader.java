package com.tecmty.struts.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;

import java.net.HttpURLConnection;
import java.net.URL;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class HTTPReader {
    private static Log log = LogFactory.getLog(HTTPReader.class);

    public static void executePage(String sURL) {
        StringBuffer sbRet = new StringBuffer("");
        try {
            HttpURLConnection hucTmp = 
                (HttpURLConnection)new URL(sURL).openConnection();
            hucTmp.setRequestMethod("GET");
            hucTmp.connect();
            BufferedReader brIn = 
                new BufferedReader(new InputStreamReader(hucTmp.getInputStream()));
            String sTmp;
            if (hucTmp.getResponseCode() == HttpURLConnection.HTTP_OK)
                while ((sTmp = brIn.readLine()) != null)
                    sbRet.append(sTmp);
            hucTmp.disconnect();
            log.debug("<<<<<<<< HTTP RESPONSE : " + hucTmp.getResponseCode());
        } catch (IOException e) {
            log.error(">>>>>>>>> E R R O R " + e.getMessage());
        }
    }

    public static String readPage(String sURL) {
        StringBuffer sbRet = new StringBuffer("");
        try {
            HttpURLConnection hucTmp = 
                (HttpURLConnection)new URL(sURL).openConnection();
            hucTmp.setRequestMethod("GET");
            hucTmp.connect();
            BufferedReader brIn = 
                new BufferedReader(new InputStreamReader(hucTmp.getInputStream()));
            String sTmp;
            if (hucTmp.getResponseCode() == HttpURLConnection.HTTP_OK)
                while ((sTmp = brIn.readLine()) != null)
                    sbRet.append(sTmp);
            hucTmp.disconnect();
        } catch (IOException e) {
            StringWriter swTmp = new StringWriter();
            PrintWriter pwOut = new PrintWriter(swTmp, false);
            e.printStackTrace(pwOut);
            pwOut.close();
            sbRet.append(swTmp.getBuffer());
        }
        return sbRet.toString();
    }

    public static void main(String[] args) {
        System.out.println(readPage("http://www.google.com/"));
    }
}
