package com.tecmty.util;

public class StringUtil {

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

}
