package com.tecmty.manager;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import java.sql.Connection;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sun.misc.BASE64Encoder;

public class AccesoCajerosMngr {
    private static Log log = LogFactory.getLog(AccesoCajerosMngr.class);
    
    //FIXME
    private static final String GET_SEQ_WS_LOG = 
        "SELECT SEQ_WS_LOG.NEXTVAL FROM DUAL";
        
    public static long getSecuenciaWsLog(Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SEQ_WS_LOG, lParams,
                                    conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        }else
            return 0L;
    }
    
    
    public static long getSecuenciaWsLog(Connection conGlobal, String localidad) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SEQ_WS_LOG, lParams,
                                    conGlobal, new ConnectorVO(localidad));
        if(lTmp.size() != 0){
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        }else
            return 0L;
    }
    
    
    
    
    
    //FIXME
    private static final String SQL_INSERT_LOG = 
        "INSERT INTO WEB_SERVICE_LOG\n" +
        "   (WSL_ID, USER_ID, WS_ACTION, IP_ADRESS, WSL_DATE)\n" +
        "VALUES\n" +
        "   (?,?,?,?,?)";
    
    public static void insertLog(String userId, String wslAc, String ipClient, Connection con) throws SQLException {
        long wslId = getSecuenciaWsLog(con);
        //Date dNow = new Date();
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lParams = new ArrayList();
        lParams.add(new Long(wslId));
        lParams.add(userId);
        lParams.add(wslAc);
        lParams.add(ipClient);
        lParams.add(dNow);
        DataAccessObject.executeUpdate(SQL_INSERT_LOG, lParams, con, new ConnectorVO());
    }
    
    
    private static final String SQL_INSERT_LOG_BY_LOCATION = 
            "INSERT INTO WEB_SERVICE_LOG\n" +
            "   (WSL_ID, USER_ID, WS_ACTION, IP_ADRESS, WSL_DATE, ACC_ID)\n" +
            "VALUES\n" +
            "   (?,?,?,?,?,?)";
        
        public static void insertLog(String userId, String wslAc, String ipClient, Connection con, String localidad, String accId) throws SQLException {
            long wslId = getSecuenciaWsLog(con, localidad);
            //Date dNow = new Date();
            Date dNow = new Timestamp(System.currentTimeMillis());
            List lParams = new ArrayList();
            lParams.add(new Long(wslId));
            lParams.add(userId);
            lParams.add(wslAc);
            lParams.add(ipClient);
            lParams.add(dNow);
            lParams.add(accId);
            DataAccessObject.executeUpdate(SQL_INSERT_LOG_BY_LOCATION, lParams, con, new ConnectorVO(localidad));
        }
    
    //FIXME
    private static final String SQL_VALID_USER =
        "SELECT COUNT(1) CTA FROM CAT_USERS WHERE USER_ID = ? AND PASSWORD = ? AND APP_STATUS = ?";
    
    public static boolean valida(String userId,
                                 String passwd, String isEncrypted, List lPass) throws SCAException {
        boolean bRet = false;
        try {
            List lParam = new ArrayList();
            lParam.add(userId);
            String sPass = "";
            if("1".equals(isEncrypted)){
                lParam.add(passwd);
                sPass = passwd;
            } else {
                lParam.add(encPwd(passwd));
                sPass = encPwd(passwd);
            }
            lParam.add(Constants.ACTIVO);
            ConnectorVO connectorVO = new ConnectorVO();
            bRet = ((Double)((HashMap)(DataAccessObject.select(SQL_VALID_USER, lParam, null, connectorVO).get(0))).get("CTA")).longValue() != 0;
            lPass.add(sPass);
        } catch (SQLException e){
            throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
        } catch (NoSuchAlgorithmException e) {
            throw new SCAException(e.getMessage(), e);
        }
        return bRet;
    }
    
    public static boolean valida(String userId,
            String passwd, String isEncrypted, List lPass, String localidad) throws SCAException {
		boolean bRet = false;
		try {
			List lParam = new ArrayList();
			lParam.add(userId);
			String sPass = "";
			if("1".equals(isEncrypted)){
				lParam.add(passwd);
				sPass = passwd;
			} else {
				lParam.add(encPwd(passwd));
				sPass = encPwd(passwd);
			}
			lParam.add(Constants.ACTIVO);
			ConnectorVO connectorVO = new ConnectorVO(localidad);
			bRet = ((Double)((HashMap)(DataAccessObject.select(SQL_VALID_USER, lParam, null, connectorVO).get(0))).get("CTA")).longValue() != 0;
			lPass.add(sPass);
		} catch (SQLException e){
			throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
		} catch (NoSuchAlgorithmException e) {
			throw new SCAException(e.getMessage(), e);
		}
		return bRet;
	}
    
    
    
    private static String encPwd(String passwd) throws NoSuchAlgorithmException{
        MessageDigest md = MessageDigest.getInstance("SHA");
        byte[] aBytes = passwd.getBytes();
        String sTmp = "";
        for (int i = 0; i < aBytes.length; i++)
            sTmp += aBytes[i] + ".";
        md.update(passwd.getBytes());
        String hash = new BASE64Encoder().encode(md.digest());
        return hash;
    }
    //FIXME
    private static final String MAP_SIGE_ACCOUNTS = "SELECT ACC_ID FROM CTA_SIGE_GT WHERE CTAGT = ? ";
    
    public static String getAccountMap(String accId) throws Exception {
        String tmp = "";
        HashMap hm = new HashMap();
        List lParams = new ArrayList();
        lParams.add(accId);
        List lRes = DataAccessObject.select(MAP_SIGE_ACCOUNTS, lParams, null, new ConnectorVO());
        if(lRes.isEmpty())
            throw new SQLException("No se encontro la cuenta GT");
        hm = (HashMap)lRes.get(0);
        accId = String.valueOf(((Double)hm.get("ACC_ID")).longValue());
        return accId;
    }
    
    public static String getAccountMap(String accId, String localidad) throws Exception {
        String tmp = "";
        HashMap hm = new HashMap();
        List lParams = new ArrayList();
        lParams.add(accId);
        List lRes = DataAccessObject.select(MAP_SIGE_ACCOUNTS, lParams, null, new ConnectorVO(localidad));
        if(lRes.isEmpty())
            throw new SQLException("No se encontro la cuenta GT");
        hm = (HashMap)lRes.get(0);
        accId = String.valueOf(((Double)hm.get("ACC_ID")).longValue());
        return accId;
    }
    
    //FIXME
    private static final String SQL_VALIDA_STATUS = 
        "SELECT * FROM ACC_PROC_STATUS APS \n" + 
        "WHERE 1=1 \n" +
        "   AND ACC_PROC_STATUS IN(?,?) \n";
    
    public static boolean validaStatusPago(String accId, String folId) throws SCAException {
        boolean bRet = false;
        String sSql = SQL_VALIDA_STATUS;
        try {
            List lParam = new ArrayList();
            lParam.add(Constants.PAGO_PROCESO);
            lParam.add(Constants.PAGO_PROCESO);
            
            if(!accId.equals("")){
                sSql += "   AND APS.ACC_ID = ?";
                lParam.add(new Long(Long.parseLong(accId)));
            } else if(!folId.equals("")){
                sSql += "   AND APS.FOL_ID = ?";
            }
            List lTmp =
                DataAccessObject.select(sSql, lParam,
                                       null, new ConnectorVO());
            if(lTmp.size() > 0)
                bRet = true;
        } catch(SQLException e){
            log.debug(e.getMessage());
        }
        return bRet;
    }
    
    public static boolean validaStatusPago(String accId, String folId, String localidad) throws SCAException {
        boolean bRet = false;
        String sSql = SQL_VALIDA_STATUS;
        try {
            List lParam = new ArrayList();
            lParam.add(Constants.PAGO_PROCESO);
            lParam.add(Constants.PAGO_PROCESO);
            
            if(!accId.equals("")){
                sSql += "   AND APS.ACC_ID = ?";
                lParam.add(new Long(Long.parseLong(accId)));
            } else if(!folId.equals("")){
                sSql += "   AND APS.FOL_ID = ?";
            }
            List lTmp =
                DataAccessObject.select(sSql, lParam,
                                       null, new ConnectorVO(localidad));
            if(lTmp.size() > 0)
                bRet = true;
        } catch(SQLException e){
            log.debug(e.getMessage());
        }
        return bRet;
    }
    
    private static final String GET_PAYMENT_DETAIL = 
    "SELECT   A.ACC_ID CUENTA, TO_CHAR (P.PAYMENT_DATE, 'DD/MM/YYYY HH:MI:SS') FECHA, P.USER_ID USUARIO, M.MOV_APPLY_PERIOD PERIODO,\n" + 
    "         HI.INVOICE_ID FACTURA, SUM (PD.PAYMENT_DET_AMOUNT_APPLIED) MONTO, CCC.CCC_DUE_DATE VENCIMIENTO,\n" + 
    "         P.PAYMENT_AMOUNT - P.PAYMENT_AMOUNT_APPLIED ADELANTADO,\n" + 
    "            M.MOV_APPLY_PERIOD\n" + 
    "         || '**'\n" + 
    "         || HI.INVOICE_ID\n" + 
    "         || '**'\n" + 
    "         || TRIM (TO_CHAR (SUM (PD.PAYMENT_DET_AMOUNT_APPLIED), '$999,999.00'))\n" + 
    "         || '**'\n" + 
    "         || TO_CHAR (CCC.CCC_DUE_DATE, 'DD/MM/YYYY') DATOS, \n" +
    "         PM.PAYMENT_ID, PM.PAYMENT_OUTER_ID\n" +
    "    FROM PAYMENT_MASTER PM INNER JOIN PAYMENTS P ON (PM.PAYMENT_ID = P.PAYMENT_ID)\n" + 
    "         LEFT JOIN PAYMENT_DETAILS PD ON (P.PAYMENT_ID = PD.PAYMENT_ID)\n" + 
    "         LEFT JOIN MOVEMENTS M ON (PD.MOV_ID = M.MOV_ID)\n" + 
    "         LEFT JOIN ACCOUNTS A ON (A.ACC_ID = P.ACC_ID)\n" + 
    "         LEFT JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)\n" + 
    "         LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC\n" + 
    "         ON (CCC.SUB_ID = L.SUB_ID AND CCC.SEC_ID = L.SEC_ID AND CCC.CCC_PERIOD = M.MOV_APPLY_PERIOD)\n" + 
    "         LEFT JOIN HIS_INVOICE HI ON (HI.ACC_ID = A.ACC_ID AND HI.CCC_PERIOD = M.MOV_APPLY_PERIOD)\n" + 
    "   WHERE 1 = 1 AND PM.PAYMENT_MASTER_ID = ? AND A.ACC_ID = ?\n" + 
    "GROUP BY A.ACC_ID,\n" + 
    "         P.PAYMENT_DATE,\n" + 
    "         P.USER_ID,\n" + 
    "         M.MOV_APPLY_PERIOD,\n" + 
    "         HI.INVOICE_ID,\n" + 
    "         CCC.CCC_DUE_DATE,\n" + 
    "         P.PAYMENT_AMOUNT - P.PAYMENT_AMOUNT_APPLIED,\n" + 
    "         PM.PAYMENT_ID, PM.PAYMENT_OUTER_ID \n" + 
    "ORDER BY PERIODO";
    
    public static List getPaymetDetail(long paymentMasterId, String accId, Connection con)throws Exception{
        List lParams = new ArrayList();
        lParams.add( new Long(paymentMasterId) );
        lParams.add( accId );
        return DataAccessObject.select( GET_PAYMENT_DETAIL, lParams, con, new ConnectorVO() );
    }
    
    private static final String GET_PAYMENT_DETAIL_OUTER = 
    "SELECT   A.ACC_ID CUENTA, TO_CHAR (P.PAYMENT_DATE, 'DD/MM/YYYY HH:MI:SS') FECHA, P.USER_ID USUARIO, M.MOV_APPLY_PERIOD PERIODO, \n" + 
    "         HI.INVOICE_ID FACTURA, SUM (PD.PAYMENT_DET_AMOUNT_APPLIED) MONTO, CCC.CCC_DUE_DATE VENCIMIENTO, \n" + 
    "         P.PAYMENT_AMOUNT - P.PAYMENT_AMOUNT_APPLIED ADELANTADO, \n" + 
    "            M.MOV_APPLY_PERIOD \n" + 
    "         || '**' \n" + 
    "         || HI.INVOICE_ID \n" + 
    "         || '**' \n" + 
    "         || TRIM (TO_CHAR (SUM (PD.PAYMENT_DET_AMOUNT_APPLIED), '$999,999.00')) \n" + 
    "         || '**' \n" + 
    "         || TO_CHAR (CCC.CCC_DUE_DATE, 'DD/MM/YYYY') DATOS, \n" + 
    "         NVL(PM.PAYMENT_ID,0) PAYMENT_ID, PM.PAYMENT_OUTER_ID\n" + 
    "    FROM PAYMENT_MASTER PM \n" + 
    "         INNER JOIN PAYMENTS_OUTER P ON (PM.PAYMENT_OUTER_ID = P.PAYMENT_ID) \n" + 
    "         LEFT JOIN PAYMENT_DETAILS_OUTER PD ON (P.PAYMENT_ID = PD.PAYMENT_ID) \n" + 
    "         LEFT JOIN MOVEMENTS M ON (PD.MOV_ID = M.MOV_ID) \n" + 
    "         LEFT JOIN ACCOUNTS A ON (A.ACC_ID = P.ACC_ID) \n" + 
    "         LEFT JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) \n" + 
    "         LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC \n" + 
    "         ON (CCC.SUB_ID = L.SUB_ID AND CCC.SEC_ID = L.SEC_ID AND CCC.CCC_PERIOD = M.MOV_APPLY_PERIOD) \n" + 
    "         LEFT JOIN HIS_INVOICE HI ON (HI.ACC_ID = A.ACC_ID AND HI.CCC_PERIOD = M.MOV_APPLY_PERIOD) \n" + 
    "   WHERE 1 = 1 AND PM.PAYMENT_MASTER_ID = ? AND A.ACC_ID = ? \n" + 
    "GROUP BY A.ACC_ID, \n" + 
    "         P.PAYMENT_DATE, \n" + 
    "         P.USER_ID, \n" + 
    "         M.MOV_APPLY_PERIOD, \n" + 
    "         HI.INVOICE_ID, \n" + 
    "         CCC.CCC_DUE_DATE, \n" + 
    "         P.PAYMENT_AMOUNT - P.PAYMENT_AMOUNT_APPLIED ,\n" + 
    "         PM.PAYMENT_ID, PM.PAYMENT_OUTER_ID\n" + 
    "ORDER BY PERIODO";
    
    public static List getPaymetDetailOuter(long paymentMasterId, String accId, Connection con)throws Exception{
        List lParams = new ArrayList();
        lParams.add( new Long(paymentMasterId) );
        lParams.add( accId );
        return DataAccessObject.select( GET_PAYMENT_DETAIL_OUTER, lParams, con, new ConnectorVO() );
    }
    
    private static final String GET_PAYMENT =
     "SELECT TO_CHAR(PM.PAYMENT_MASTER_ID) REFERENCIA_PAGO\n" + 
     "FROM PAYMENTS P\n" + 
     "    INNER JOIN PAYMENT_MASTER PM\n" + 
     "        ON P.PAYMENT_ID = PM.PAYMENT_ID\n" + 
     "WHERE 1 = 1 AND\n" + 
     "    ACC_ID = ? AND\n" + 
     "    USER_ID = ? AND\n" + 
     "    PAYMENT_LOC_ID = ? AND \n" + 
     "    TRUNC(PAYMENT_DATE) = TO_DATE(?,'dd/MM/yyyy') AND \n" + 
    " PAYMENT_AMOUNT = ? ";
    
    
    
    /**
     * Obtiene la lista de los pagos si un pago ya se realizo entonces retorna una lista con el pago, sino retorna una lista vacia.
     * @param accId ID de la cuenta del pago.
     * @param date Fecha del pago.
     * @param amount Monto del pago.
     * @return Lista con los pagos.
     * @throws SQLException Si hay un error al comprobar con la base de datos retorna el error.
     */
    public static List getPayment(String accId, String userId, String payLocId, String date, double amount) throws SQLException {
        List lParams = new ArrayList();
        lParams.add( accId );
        lParams.add( userId );
        lParams.add( payLocId );
        lParams.add( date );
        lParams.add( new Double( amount ) );
        return DataAccessObject.select( GET_PAYMENT, lParams, null, new ConnectorVO() );
    }
    
    private static final String GET_ACCOUNT_BALANCE =
    "WITH DEUDA AS(\n" + 
    "        SELECT ACC_ID, CONG_ID, CONG_DESCRIPTION, SUBTOTAL, TAXES, TOTAL\n" + 
    "        FROM ACCOUNT_BALANCE\n" + 
    "        WHERE ACC_ID = ?\n" +
    "),\n" +
    " UNIMEX_SALDO AS (\n" +
    "   SELECT SUM( M.MOV_SUBTOTAL + M.MOV_AMOUNT_TAX1 + M.MOV_AMOUNT_TAX2 + M.MOV_AMOUNT_TAX3  \n" +
    "          - M.MOV_AMOUNT_PAID - M.MOV_AMOUNT_DISCOUNT  \n" +
    "          - M.MOV_SUBSIDY_AMOUNT )  TOTAL, CC.CON_DESCRIPTION FROM MOVEMENTS M \n" +
    "   INNER JOIN CAT_CONCEPTS CC ON (M.CON_ID = CC.CON_ID) \n" +
    "   INNER JOIN CAT_CONCEPTS_GROUPS CCG ON (CCG.CONG_ID = CC.CONG_ID ) \n" +
    "   WHERE ACC_ID = ? \n" +
    "   AND MOVS_ID IN (?,?) \n" +
    "   AND CCG.CONG_SYSTEM = ?  \n" +
    "   group by CC.CON_DESCRIPTION \n" +
    "   ),"+ 
    "saldo_actual as (\n" + 
    "    SELECT M.ACC_ID,\n" +  
    "            SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL,\n" +  
    "            SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES\n" +  
    "            FROM MOVEMENTS M\n" +  
    "            INNER JOIN CAT_CONCEPTS C  ON (C.CON_ID = M.CON_ID)\n" + 
    "            INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)\n" +  
    "            INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID)\n" +   
    "            INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID)\n" + 
    "            WHERE CG.CONG_SYSTEM IN (?,?) AND M.MOVS_ID IN (?,?)\n" +  
    "            AND M.ACC_ID = ?\n" +
    "            GROUP BY M.ACC_ID\n" +  
    ")\n" + 
    "SELECT  (SELECT CEIL(NVL(SUM(TOTAL),0))\n" + 
    "          FROM DEUDA\n" + 
    "          WHERE CONG_ID = 19000) REZAGO,\n" +  
    "(SELECT CEIL(NVL(SUM(TOTAL),0))  \n" +
    "               FROM UNIMEX_SALDO  \n" +
    "               ) OUTHER, \n" +
    "        (SELECT CEIL(NVL(SUM(subtotal+taxes),0))\n" + 
    "          FROM saldo_actual) SALDO_ACTUAL,\n" + 
    "        CEIL(TD.TOTAL_AMOUNT + TD.TOTAL_AMOUNT_TAX) ADEUDO_TOTAL\n" + 
    "FROM TOTAL_DUE_ALL_SYSTEM1 TD\n" +
    "WHERE TD.ACC_ID = ?";
    
    public static List getAccountBalance(String accId) throws SQLException{
        List lParams = new ArrayList();
        lParams.add( accId );
        lParams.add( accId );
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.SISTEMA_OUTER));
        //lParams.add(new Long(Constants.CON_ID_AGUA));
        lParams.add(new Long(Constants.SISTEMA_OUTER));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add( accId );
        lParams.add( accId );
        return DataAccessObject.select( GET_ACCOUNT_BALANCE, lParams, null, new ConnectorVO() );
    }
}
