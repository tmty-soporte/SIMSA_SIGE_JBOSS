package com.tecmty.util;

public abstract class NetVerifier {
    public static boolean belongsTo(String sAddress, String sNetAddress, 
                                    String sSubNet) {
        return ((getIpAddress(sAddress) & getIpAddress(sSubNet)) == 
                getIpAddress(sNetAddress));
    }

    private static int getIpAddress(String sAddress) {
        int iRet = 0;

        String[] sTmp = sAddress.split("\\.");
        for (int i = 0; i < sTmp.length; i++) {
            int octeto = Integer.parseInt(sTmp[i]);
            if (octeto > 0xFF)
                throw new IllegalArgumentException("Not a valid IP4 address.");
            iRet <<= 8;
            iRet |= octeto;
        }
        return iRet;
    }
}
