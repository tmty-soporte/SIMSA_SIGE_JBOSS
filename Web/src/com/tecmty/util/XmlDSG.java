package com.tecmty.util;

import com.tecmty.Constants;

import java.io.UnsupportedEncodingException;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import java.util.HashMap;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class XmlDSG {
  private static Log log = LogFactory.getLog(XmlDSG.class);

    public static void main(String[] args) {
        String sRet = "";
        try {
            sRet = createCancelacionXML("2012-09-30T14:14:40", "AAA010101AAA", "0004595B-4D4C-E341-8ABC-4B6EED76979F","C:/gn/factElectro/CSD01_AAA010101AAA.cer","C:/gn/factElectro/CSD01_AAA010101AAA.key","12345678a");
        } catch (Exception e) {
            log.error("Error al firmar el XML: " + e.getMessage());
        }
        log.debug(sRet);
    }

  public static String createCancelacionXML(String sFecha, String sRFC, String sUUID, String sCertFile, String sKeyFile, String sPass) throws Exception
  {
    // Returns a signed XML document in String form
    String strXMLout = null;
    String strDataTBS = null;
    String strDigestHex = null;
    String strDigestBase64 = null;
    String strSignedInfoCanon = null;
    String strSignature64 = null;
    String strCertString64 = null;
    String strSerialNumber = null;
    String strIssuerName = null;
    String strX509IssuerSerial = null;

    // 1. Create a canonicalized version of the data-to-be-signed

    // (Note no whitespace between elements)
    strDataTBS = "<Cancelacion xmlns=\"http://cancelacfd.sat.gob.mx\"" + 
            " xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\"" + 
            " xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"" + 
            " Fecha=\"" + sFecha + "\" RfcEmisor=\"" + sRFC + "\">\n" + 
            " <Folios>\n  <UUID>" + sUUID + "</UUID>\n </Folios>\n</Cancelacion>";

    // XML de Cancelacion
    //log.debug(strDataTBS);

    // 2. Compute the SHA-1 message digest value of this in base64 encoding
    // (because the String is only ASCII characters, we can hash the String directly)
    //strDigestBase64 = Cnv.Base64FromHex(Hash.HexFromString(strDataTBS, HashAlgorithm.Sha1));
    //log.debug("SHA-1(DATA)=" + Cnv.HexFromBase64(strDigestBase64));
    MessageDigest mDigest = MessageDigest.getInstance("SHA1");
    byte[] result = mDigest.digest(strDataTBS.getBytes());
    strDigestBase64 = new String(Base64.encodeBase64(result)); 
    //log.debug(strDigestBase64);

    // 3. Create a canonicalized version of the SignedInfo element

    strSignedInfoCanon = "<SignedInfo xmlns=\"http://www.w3.org/2000/09/xmldsig#\"" + 
            " xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\"" + 
            " xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\">" + 
            "<CanonicalizationMethod Algorithm=\"http://www.w3.org/TR/2001/REC-xml-c14n-20010315\"></CanonicalizationMethod>" + 
            "<SignatureMethod Algorithm=\"http://www.w3.org/2000/09/xmldsig#rsa-sha1\"></SignatureMethod>" + 
            "<Reference URI=\"\">" + 
            "<Transforms>" + 
            "<Transform Algorithm=\"http://www.w3.org/2000/09/xmldsig#enveloped-signature\"></Transform>" + 
            "</Transforms>" + 
            "<DigestMethod Algorithm=\"http://www.w3.org/2000/09/xmldsig#sha1\"></DigestMethod>" + 
            "<DigestValue>" + strDigestBase64 + "</DigestValue>" + 
            "</Reference>" + 
            "</SignedInfo>";

    // Compute SHA-1 digest of this canonicalized SignedInfo
     strDigestHex = getHash(strSignedInfoCanon);
     //log.debug(strDigestHex);
    

    // 4. Compute the rsa-sha1 signature of the SignedInfo element using the private key
    // Convert ANSI text to bytes
    HashMap hmTmp = new HashMap();
    hmTmp.put( Constants.DIGESTION_ENCRYPTION, "SHA1withRSA");
    strSignature64 = GenerateDigitalSeal.EncodeMD5RSAInCode(strSignedInfoCanon, sPass, sKeyFile, hmTmp);
    
    // 5. Extract the KeyInfo fields from the X.509 certificate.
    String sCertInfo[] = GenerateDigitalSeal.getCertificadoInfo(sCertFile);
    
    // Read in certificate file's data to a base64 String
    strCertString64 = sCertInfo[0];
    //log.debug("Certificado= " + strCertString64);
    
    // Extract the issuerName in LDAP form (encoded in Latin-1 because it's easier to handle)
    strIssuerName = sCertInfo[1];
    //log.debug("IssuerName=" + strIssuerName);
    

    // Extract the serialNumber in decimal form
    strSerialNumber = sCertInfo[2];
    //log.debug("SerialNumber=" + strSerialNumber);

    

    // Convert to UTF-8 encoding
    //abUtf8 = Encoding.UTF8.GetBytes(strIssuerName);

    // Compose X509IssuerSerial element

    strX509IssuerSerial = "<X509IssuerSerial><X509IssuerName>" + strIssuerName + "</X509IssuerName><X509SerialNumber>" + strSerialNumber + "</X509SerialNumber>" + "</X509IssuerSerial>";

    // 6. Compose the final output XML document

    strXMLout = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + "<Cancelacion xmlns=\"http://cancelacfd.sat.gob.mx\"" + " xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\"" + " xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"" + " Fecha=\"" + sFecha + "\" RfcEmisor=\"" + sRFC + "\">\n" + " <Folios>\n  <UUID>" + sUUID + "</UUID>\n </Folios>\n" + "<Signature xmlns=\"http://www.w3.org/2000/09/xmldsig#\">" + "<SignedInfo>" + "<CanonicalizationMethod Algorithm=\"http://www.w3.org/TR/2001/REC-xml-c14n-20010315\" />" + "<SignatureMethod Algorithm=\"http://www.w3.org/2000/09/xmldsig#rsa-sha1\" />" + "<Reference URI=\"\">" + "<Transforms>" + "<Transform Algorithm=\"http://www.w3.org/2000/09/xmldsig#enveloped-signature\" />" + "</Transforms>" + "<DigestMethod Algorithm=\"http://www.w3.org/2000/09/xmldsig#sha1\" />" + "<DigestValue>" + strDigestBase64 + "</DigestValue>" + "</Reference>" + "</SignedInfo>" + "<SignatureValue>" + strSignature64 + "</SignatureValue>" + "<KeyInfo><X509Data>" + strX509IssuerSerial + "<X509Certificate>" + strCertString64 + "</X509Certificate>" + "</X509Data></KeyInfo>" + "</Signature>\n" + "</Cancelacion>";
    
    return strXMLout;

  }
  
    public static String getHash(String str) {
        MessageDigest digest = null;
        byte[] input = null;

        try {
          digest = MessageDigest.getInstance("SHA-1");
          digest.reset();
          input = digest.digest(str.getBytes("UTF-8"));

        } catch (NoSuchAlgorithmException e1) {
          e1.printStackTrace();
        } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
        }
        return convertToHex(input);
      }
      
    private static String convertToHex(byte[] data) { 
            StringBuffer buf = new StringBuffer();
            for (int i = 0; i < data.length; i++) { 
                int halfbyte = (data[i] >>> 4) & 0x0F;
                int two_halfs = 0;
                do { 
                    if ((0 <= halfbyte) && (halfbyte <= 9)) 
                        buf.append((char) ('0' + halfbyte));
                    else 
                        buf.append((char) ('a' + (halfbyte - 10)));
                    halfbyte = data[i] & 0x0F;
                } while(two_halfs++ < 1);
            } 
        return buf.toString();
        } 

}