package com.tecmty.util;

import com.tecmty.mngr.FacturacionMngr;

import java.io.UnsupportedEncodingException;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
Aes encryption
 */
public class AESEncryption {
    private static Log log = LogFactory.getLog(AESEncryption.class);
    private static SecretKeySpec secretKey;
    private static byte[] key;
    private static String decryptedString;
    private static String encryptedString;

    public static void main(String[] args) {
        AESEncryption.setKey("test");

        encrypt("10");
        final String strToDecrypt = getEncryptedString();
        decrypt("edMESGHv4Y/P8ltv6HWTwQ==");
        //log.info("String To Decrypt : " + strToDecrypt);
        log.info("Decrypted : " + AESEncryption.getDecryptedString());
    }

    public static void setKey(String myKey) {
        MessageDigest sha = null;
        try {
            key = myKey.getBytes("UTF-8");
            log.info(String.valueOf(key.length));
            sha = MessageDigest.getInstance("SHA-1");
            key = sha.digest(key);
            //key = Arrays.copyOf(key, 16); // use only first 128 bit
            //In JDK 1.4 we use this
            byte[] keyTmp = new byte[16];
            System.arraycopy(key, 0, keyTmp, 0, 16);
            key = keyTmp;
            log.info("" + key.length);
            log.info(new String(key, "UTF-8"));
            secretKey = new SecretKeySpec(key, "AES");
        } catch (NoSuchAlgorithmException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static String getDecryptedString() {
        return decryptedString;
    }

    public static void setDecryptedString(String decryptedString) {
        AESEncryption.decryptedString = decryptedString;
    }

    public static String getEncryptedString() {
        return encryptedString;
    }

    public static void setEncryptedString(String encryptedString) {
        AESEncryption.encryptedString = encryptedString;
    }

    public static String encrypt(String strToEncrypt) {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            log.info("Llave: " + 
                     new String(Base64Coder.encode(secretKey.getEncoded())));
            setEncryptedString(Base64.encodeBase64String(cipher.doFinal(strToEncrypt.getBytes("UTF-8"))));
        } catch (Exception e) {
            log.error("Error while encrypting: " + e.toString());
        }
        return null;
    }
    
    public static String encrypt(String strToEncrypt, boolean flag) {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            log.info("Llave: " + 
                     new String(Base64Coder.encode(secretKey.getEncoded())));
            setEncryptedString(Base64.encodeBase64String(cipher.doFinal(strToEncrypt.getBytes("UTF-8"))));
        } catch (Exception e) {
            log.error("Error while encrypting: " + e.toString());
        }
        if (flag) 
        	return getEncryptedString();
        else
        	return null;
    }

    public static String decryptDG(String strToDecrypt, String llaveEncoded) {
        try {
            secretKey = 
                    new SecretKeySpec(Base64Coder.decode(llaveEncoded), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            setDecryptedString(new String(cipher.doFinal(Base64.decodeBase64(strToDecrypt))));
        } catch (Exception e) {
            System.out.println("Error while decrypting: " + e.toString());
        }
        return null;
    }

    public static String encryptDG(String strToEncrypt, String llaveEncoded) {
        try {
            secretKey = 
                    new SecretKeySpec(Base64Coder.decode(llaveEncoded), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            setEncryptedString(Base64.encodeBase64String(cipher.doFinal(strToEncrypt.getBytes("UTF-8"))));
        } catch (Exception e) {
            System.out.println("Error while decrypting: " + e.toString());
        }
        return null;
    }

    public static String decrypt(String strToDecrypt) {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            setDecryptedString(new String(cipher.doFinal(Base64.decodeBase64(strToDecrypt))));
            return decryptedString;
        } catch (Exception e) {
            log.error("Error while decrypting: " + e.toString());
        }
        return null;
    }
}
