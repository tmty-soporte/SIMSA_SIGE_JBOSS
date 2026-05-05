package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class AccountsDAO extends DataAccessObject {
    private static final AccountsDO Accounts = new AccountsDO();

    public AccountsDAO() {
    }

    public static List select(AccountsDO doFilter, AccountsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Accounts, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(AccountsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(AccountsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Accounts, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(AccountsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(AccountsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(AccountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Accounts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Accounts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(AccountsDO doNewVal, AccountsDO doFilter, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO(localidad));
    }

    private static final String voSQL =
        /*"SELECT ACC_ID, CLN_NAME, CLN_LNAME_1, CLN_LNAME_2, CLN_FISCAL_ADDR, CLN_TEL, CLN_TEL_2, CLN_TEL_CEL " +
        "FROM ACC_CLN_VIEW ";*/
        /*"SELECT ACV.ACC_ID, ACV.CLN_NAME, ACV.CLN_LNAME_1, ACV.CLN_LNAME_2, ACV.CLN_FISCAL_ADDR, ACV.CLN_TEL, ACV.CLN_TEL_2, "+
    "ACV.CLN_TEL_CEL, ACV.MET_ID,A.MBR_ID,CMB.MBR_DESCRIPTION, ACV.LOT_ID,(S.SUB_NAME || '-' || SS.SEC_NAME || '-' || L.LOT_BLOCK || '-' || L.LOT_LOT || '-' || L.LOT_FRACTION) AS LOT_LOCATION_NUM, "+
    "(CST.STT_DESCRIPTION || ' ' || L.LOT_STREET || ' ' || L.LOT_STREET_NUM || ' ' || L.LOT_INT_NUM || ' ' || L.LOT_ZIP_CODE || ' ' || L.LOT_CITY || ' ' || L.LOT_ORIENT || ' ' || L.LOT_CAT_NUM) AS DIRECCION "+
    "FROM ACC_CLN_VIEW ACV "+
    "INNER JOIN ACCOUNTS A ON (ACV.ACC_ID = A.ACC_ID) "+
    "INNER JOIN LOTS L ON (ACV.LOT_ID = L.LOT_ID) "+
    "INNER JOIN SUBSYSTEM S ON (L.SUB_ID = S.SUB_ID) "+
    "INNER JOIN SECTORS SS ON (L.SEC_ID = SS.SEC_ID) "+
    "LEFT JOIN CAT_METER_BRANDS CMB ON (A.MBR_ID = CMB.MBR_ID) "+
    "LEFT JOIN CAT_STREET_TYPES CST ON (L.STT_ID = CST.STT_ID) ";*/



        "SELECT ACV.ACC_ID, ACV.CLN_NAME, ACV.CLN_LNAME_1, ACV.CLN_LNAME_2, ACV.CLN_FISCAL_ADDR, ACV.CLN_TEL, ACV.CLN_TEL_2,C.CFDI_REGIMEN, " + 
        "ACV.CLN_TEL_CEL, ACV.MET_ID,A.MBR_ID,CMB.MBR_DESCRIPTION, ACV.LOT_ID,(DECODE(LENGTH(S.SUB_ID),1,'0'||S.SUB_ID,S.SUB_ID) || '-' || DECODE(LENGTH(SS.SEC_ID),1,'0'||SS.SEC_ID,SS.SEC_ID) || '-' || L.LOT_BLOCK || '-' || L.LOT_LOT || '-' || L.LOT_FRACTION) AS LOT_LOCATION_NUM, " + 
        "(CST.STT_EQUIV || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE)) AS DIRECCION " + 
        "FROM ACC_CLN_VIEW ACV " + 
        "INNER JOIN ACCOUNTS A ON (ACV.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN CLIENTS C ON (ACV.ACC_ID = C.CLN_ID)" +
        "INNER JOIN LOTS L ON (ACV.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN SUBSYSTEM S ON (L.SUB_ID = S.SUB_ID) " + 
        "INNER JOIN SECTORS SS ON (L.SEC_ID = SS.SEC_ID) " + 
        "LEFT JOIN CAT_METER_BRANDS CMB ON (A.MBR_ID = CMB.MBR_ID) " + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (L.STT_ID = CST.STT_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) ";


    public static List getVO(DataObject doFilter, 
                             String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);

        for (Iterator i = 
             select(voSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(AccountsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        AccountsVO doTmp = (AccountsVO)doFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("acv.acc_id", new Long(doTmp.getAccId()));
        if (doTmp.getClnId() > 0)
            hmRet.put("acv.cln_id", new Long(doTmp.getClnId()));
        if (doTmp.getLotId() > 0)
            hmRet.put("acv.lot_id", new Long(doTmp.getLotId()));
        if (doTmp.getClnName() != null && !doTmp.getClnName().equals(""))
            hmRet.put("acv.cln_name", new String(doTmp.getClnName()));
        if (doTmp.getClnApPat() != null && !doTmp.getClnApPat().equals(""))
            hmRet.put("acv.cln_lname_1", new String(doTmp.getClnApPat()));
        if (doTmp.getClnApMat() != null && !doTmp.getClnApMat().equals(""))
            hmRet.put("acv.cln_lname_2", new String(doTmp.getClnApMat()));
        if (doTmp.getClnDirFis() != null && !doTmp.getClnDirFis().equals(""))
            hmRet.put("acv.cln_fiscal_addr", new String(doTmp.getClnDirFis()));
        if (doTmp.getClnRFC() != null && !doTmp.getClnRFC().equals(""))
            hmRet.put("acv.cln_rfc", new String(doTmp.getClnRFC()));
            
            //Campo Nuevo CFDI_REGIMEN
         if (doTmp.getCfdiRegimen() != null && !doTmp.getCfdiRegimen().equals(""))
             hmRet.put("acv.cln_cfdi_regimen", new String(doTmp.getCfdiRegimen()));
            
        
                 
        if (doTmp.getClnCURP() != null && !doTmp.getClnCURP().equals(""))
            hmRet.put("acv.cln_curp", new String(doTmp.getClnCURP()));
        if (doTmp.getClnTel() != null && !doTmp.getClnTel().equals(""))
            hmRet.put("acv.cln_tel", new String(doTmp.getClnTel()));
        if (doTmp.getClnTel2() != null && !doTmp.getClnTel2().equals(""))
            hmRet.put("acv.cln_tel_2", new String(doTmp.getClnTel2()));
        if (doTmp.getClnTelCel() != null && !doTmp.getClnTelCel().equals(""))
            hmRet.put("acv.cln_tel_cel", new String(doTmp.getClnTelCel()));
        if (doTmp.getClnEMail() != null && !doTmp.getClnEMail().equals(""))
            hmRet.put("acv.cln_email", new String(doTmp.getClnEMail()));
        /*if (doTmp.getLotLocationNum() != null &&
            !doTmp.getLotLocationNum().equals(""))
            hmRet.put("lot_location_num", new String(doTmp.getLotLocationNum()));*/
        if (doTmp.getSubName() != null && !doTmp.getSubName().equals(""))
            hmRet.put("acv.sub_name", new String(doTmp.getSubName()));
        if (doTmp.getSecName() != null && !doTmp.getSecName().equals(""))
            hmRet.put("acv.sec_name", new String(doTmp.getSecName()));
        if (doTmp.getLotBlock() != null && !doTmp.getLotBlock().equals(""))
            hmRet.put("acv.lot_block", new String(doTmp.getLotBlock()));
        if (doTmp.getLotLot() != null && !doTmp.getLotLot().equals(""))
            hmRet.put("acv.lot_lot", new String(doTmp.getLotLot()));
        if (doTmp.getLotFraction() != null && 
            !doTmp.getLotFraction().equals(""))
            hmRet.put("acv.lot_fraction", new String(doTmp.getLotFraction()));
        if (doTmp.getLotStreet() != null && !doTmp.getLotStreet().equals(""))
            hmRet.put("acv.lot_street", new String(doTmp.getLotStreet()));
        if (doTmp.getLotStreetNum() != null && 
            !doTmp.getLotStreetNum().equals(""))
            hmRet.put("acv.lot_street_num", 
                      new String(doTmp.getLotStreetNum()));
        if (doTmp.getLotZipCode() != null && !doTmp.getLotZipCode().equals(""))
            hmRet.put("acv.lot_zip_code", new String(doTmp.getLotZipCode()));
        if (doTmp.getAccMeter() != null && !doTmp.getAccMeter().equals(""))
            hmRet.put("acv.met_id", new String(doTmp.getAccMeter()));
        if (doTmp.getRcanId() != 0)
            hmRet.put("a.rcan_id", new Long ( doTmp.getRcanId() ));
        return hmRet;
    }
    private static final String CLIENT_ACCOUNT_SQL = 
        "SELECT CLN_ID FROM ACCOUNTS WHERE ACC_ID = ?";

    public static long getClientIdAccounts(long lAccId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lAccId));
        return ((Double)((HashMap)select(CLIENT_ACCOUNT_SQL, lParams, null, 
                                         new ConnectorVO()).get(0)).get("CLN_ID")).longValue();
    }

    private static final String CLIENT_ACCOUNT_NOTI_SQL = 
        "SELECT CLN_ID FROM ACCOUNTS A INNER JOIN INSPECTIONS I ON (I.ACC_ID=A.ACC_ID) WHERE I.INS_ID = ?";

    public static long getClientIdAccountsNOTI(long lNotiId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lNotiId));
        List lTmp = 
            select(CLIENT_ACCOUNT_NOTI_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CLN_ID")).longValue();
        } else
            return 0L;
    }

    private static final String RTE_DESCRIPTION_ACCOUNT_SQL = 
        "SELECT A.RTE_ID FROM ACCOUNTS A " + 
        "INNER JOIN INSPECTIONS I ON (I.ACC_ID=A.ACC_ID) " + 
        "WHERE INS_ID = ?";


    public static long getRteDescriptionAccounts(long lNotiId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lNotiId));
        List lTmp = 
            select(RTE_DESCRIPTION_ACCOUNT_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("RTE_ID")).longValue();
        } else
            return 0;
    }

    /*  private static final String METID_METERS_SQL =
        "SELECT ACC.MET_ID,ACC.MBR_ID,CM.DMT_ID FROM ACCOUNTS ACC " +
        "INNER JOIN CAT_METERS CM ON(CM.MET_ID=ACC.MET_ID AND CM.MBR_ID = ACC.MBR_ID) WHERE ACC_ID = ?";

   public static MetersDO getMetIdMetersACCID(long lAccId) throws SQLException {
        MetersDO doRow = new MetersDO();
        List lParams = new ArrayList();
        lParams.add(new Long(lAccId));
        List lTmp =
            DataAccessObject.select(METID_METERS_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            doRow.setMetId((String)hmRow.get("MET_ID"));
            doRow.setMbrId(((Double)(hmRow).get("MBR_ID")).longValue());
            doRow.setDmtId(((Double)(hmRow).get("DMT_ID")).longValue());
            return doRow;
        } else
            return null;
    }
*/

    private static final String DMT_VALUE_SQL = 
        "SELECT nvl(DM.DMT_VALUE,0) DMT_VALUE " + "FROM ACCOUNTS ACC " + 
        "INNER JOIN CAT_DIAMETER DM ON (DM.DMT_ID=ACC.ACC_DIAMETER) WHERE ACC_ID = ?";

    public static CatDiameterDO getDmtValueACCID(long lAccId) throws SQLException {
        CatDiameterDO doRow = new CatDiameterDO();
        List lParams = new ArrayList();
        lParams.add(new Long(lAccId));
        List lTmp = 
            DataAccessObject.select(DMT_VALUE_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            doRow.setDmtValue(((Double)(hmRow).get("DMT_VALUE")).doubleValue());
            return doRow;
        } else
            return null;
    }

    private static final String GET_ACC_CLIENT_SQL = 
        "SELECT A.ACC_ID, C.CLN_LNAME_1||' '||C.CLN_LNAME_2||' '||C.CLN_NAME AS CLIENTE_NAME, " + 
        "           CTS.STT_EQUIV||' '||L.LOT_STREET||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) AS CLIENTE_DIRECCION " + 
        "        FROM ACCOUNTS A " + 
        "           INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "           INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " + 
        "           INNER JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) " + 
        "           INNER JOIN CAT_STREET_TYPES CTS ON (CTS.STT_ID = L.STT_ID)";

    public static AccountsVO getCuentaVO(AccountsVO voFilter) throws SQLException {
        AccountsVO voRet = null;
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        List lTmp = 
            select(GET_ACC_CLIENT_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (AccountsVO)AccountsVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    private static HashMap do2hmFilterCuenta(AccountsVO voFilter) {
        HashMap hmRet = new HashMap();
        AccountsVO voTmp = voFilter;
        if (voTmp.getAccId() > -1) {
            hmRet.put("A.ACC_ID", new Long(voTmp.getAccId()));
            hmRet.put("A.ACC_STATUS", new String(Constants.ACTIV));
        }


        return hmRet;
    }

    private static final String ACC_ACLARACIONES_SQL = 
        // CP.CCC_PERIOD AS MES_FACTURADO2, " + 
        "SELECT A.ACC_ID,LOT.LOT_BLOCK,LOT.LOT_LOT, CTA.TAC_DESCRIPTION, C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' '|| C.CLN_NAME AS CLIENTE_NAME, C.CLN_TEL, C.CLN_TEL_2, C.CLN_TEL_CEL, REPLACE(TRIM(C.CLN_EMAIL),',',', ') CLN_EMAIL, C.CLN_RFC, " + 
        "       CTS.STT_EQUIV|| ' '|| LOT.LOT_STREET||DECODE(LOT.LOT_STREET_NUM,NULL,'',' '||LOT.LOT_STREET_NUM)||DECODE(LOT.LOT_INT_NUM,NULL,'',' '||LOT.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(LOT.LOT_ZIP_CODE,NULL,'',' CP ' ||LOT.LOT_ZIP_CODE)|| ' '|| LOT.LOT_ORIENT AS CLIENTE_DIRECCION, CRZ.RZN_NAME, " + 
        "       DECODE(A2.ACC_DELIVERY_ADDRESS,NULL,A.ACC_DELIVERY_ADDRESS,A2.ACC_DELIVERY_ADDRESS) AS ACC_DELIVERY_ADDRESS, " + 
        "       DECODE(CCR.CVE_CFDI_REGIMEN,NULL,NULL,CCR.CVE_CFDI_REGIMEN|| ' - ' ||CCR.DESCRIPTION)CFDI_REGIMEN, "+ //@armando.armendariz
        "       CLN_FISCAL_ADDR, CP.CCC_PERIOD AS MES_FACTURADO, " + 
        "       LPAD (LOT.SUB_ID, 2, '0') ||'-'|| LPAD (LOT.SEC_ID, 2, '0') ||'-'|| LOT.LOT_BLOCK " + 
        "       ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION AS LOT_LOCATION_NUM, A.ACC_ID_DELIVERY_ADDRESS," +
        "       DECODE(CCR.CVE_CFDI_REGIMEN,NULL,NULL,CCR.CVE_CFDI_REGIMEN|| ' - ' ||CCR.DESCRIPTION)CFDI_REGIMEN, "+ //@armando.armendariz
        "       DECODE(LOT2.SUB_ID,NULL,'', LPAD (LOT2.SUB_ID, 2, '0') ||'-'|| LPAD (LOT2.SEC_ID, 2, '0') ||'-'|| LOT2.LOT_BLOCK ||'-'|| LOT2.LOT_LOT " + 
        "       ||'-'|| LOT2.LOT_FRACTION) AS LOT_LOCATION_NUM_2, A.RTE_ID, " + 
        "	   '**'|| " + 
        "	   DECODE( (SELECT CU.USER_ID FROM CAT_USERS CU INNER JOIN CAT_PAY_EMP CPE ON (CPE.PAYMENT_FREQ_ID = CU.PAYMENT_FREQ_ID) " + 
        "		    WHERE CU.USER_ID = A.USER_ID AND CU.STATUS = ? AND CPE.MAX_CONSUMPTION > 0),NULL,NULL,'**   PRESTACION EMPLEADO   **') || " + 
        "	   DECODE(L.ACC_ID,NULL,NULL,'**   CUENTA EN COBRANZA A PARTIR DE : '||TO_CHAR(L.CREATED_DATETIME,'DD/MM/YYYY')||'   **')|| " + 
        "	   DECODE(A.ACC_STATUS,?,'**    CUENTA INACTIVA: '||RC.RCAN_NAME||' - '||A.CAN_COMMENTS||'   **',NULL) ||													    " + 
        "	   DECODE(A.CAC_ID,?,'**   CUENTA CONGELADA   **',NULL) || " + 
        "	   DECODE(A.CAC_ID,?,'**   CUENTA DE ORDEN   **',NULL) || DECODE(A.PIPE_STATUS ,3,'**   EL SERVICIO DE LA CUENTA ESTA CORTADO   **',NULL) || " + 
        "	   '**' MENSAJE_CUENTA, DECODE(L.ACC_ID,NULL,NULL,'CUENTA EN COBRANZA A PARTIR DE : '||TO_CHAR(L.CREATED_DATETIME,'DD/MM/YYYY')) IN_LEGAL," +
        "       to_date('07/'||to_char(add_months(sysdate,1),'mm/yyyy'),'DD/MM/YYYY') FECHA_LIMITE, LOT.LOT_BETWEEN_STREETS, A.PIPE_STATUS, " +
        "       LPAD (LOT.SUB_ID, 2, '0') AS SUB,\n" +
        "       LPAD (LOT.SEC_ID, 2, '0') AS SEC\n" + 
        "    FROM ACCOUNTS A " + 
        "    INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "    LEFT JOIN CAT_CFDI_REGIMEN CCR ON(C.CFDI_REGIMEN = CCR.CVE_CFDI_REGIMEN) "+
        "    INNER JOIN LOTS LOT ON(LOT.LOT_ID = A.LOT_ID) " + 
        "    INNER JOIN CAT_TYPE_ACCOUNTS CTA ON(CTA.TAC_ID = A.TAC_ID) " + 
        "    LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = LOT.RZN_ID) " + 
        "    LEFT JOIN CAT_TOWERS CT ON(LOT.TO_ID = CT.TO_ID) " +
        "    LEFT JOIN CAT_STREET_TYPES CTS ON (CTS.STT_ID = LOT.STT_ID) " + 
        "    INNER JOIN CURRENT_PERIOD CP ON (LOT.SUB_ID = CP.SUB_ID AND LOT.SEC_ID = CP.SEC_ID) " + 
        "    LEFT JOIN ACCOUNTS A2 ON (A.ACC_ID_DELIVERY_ADDRESS = A2.ACC_ID) " + 
        "    LEFT JOIN LOTS LOT2 ON (LOT2.LOT_ID = A2.LOT_ID) " + 
        "    LEFT JOIN LEGAL L ON (L.ACC_ID = A.ACC_ID AND L.STATUS = ? ) " +
        "    LEFT JOIN REASON_CANCELLATION RC ON (A.RCAN_ID = RC.RCAN_ID) " +
        "	WHERE A.ACC_ID = ? ";

    public static AccountsVO getCuentaAclaraciones(AccountsVO voFilter) throws SQLException {
        AccountsVO voRet = null;
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIVO);
        lParams.add(Constants.INACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(voFilter.getAccId()));
        List lTmp = 
            DataAccessObject.select(ACC_ACLARACIONES_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (AccountsVO)AccountsVO.buildFromDO(hmRow);
        }
        return voRet;
    }
    
    private static final String CURRENT_PERIOD_SQL = 
        // CP.CCC_PERIOD AS MES_FACTURADO2, " + 
        "SELECT CP.CCC_PERIOD\n" + 
        "FROM CURRENT_PERIOD CP\n" + 
        "INNER JOIN (SELECT L.SUB_ID, L.SEC_ID\n" + 
        "          FROM LOTS L\n" + 
        "          INNER JOIN ACCOUNTS AC ON (AC.LOT_ID = L.LOT_ID)\n" + 
        "         WHERE AC.ACC_ID = ?) SS\n" + 
        "          ON (SS.SUB_ID = CP.SUB_ID AND SS.SEC_ID = CP.SEC_ID)" +
        "WHERE 1=1";
        
    private static final String FIND_EXIST_ACC_ID_QUERY = 
        "SELECT ACC_ID\n" + 
        "FROM ACCOUNTS\n" + 
        "WHERE 1 = 1 \n" +
        "AND ACC_ID = ?";

    public static String getCurrentPeriod(AccountsVO voFilter) throws SQLException {
        String voRet = "";
        List lParams = new ArrayList();
        lParams.add(new Long(voFilter.getAccId()));
        List lTmp = 
            DataAccessObject.select(FIND_EXIST_ACC_ID_QUERY, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            List lTmp2 = 
                DataAccessObject.select(CURRENT_PERIOD_SQL, lParams, null, 
                                        new ConnectorVO());
            if (lTmp2.size() != 0){
                HashMap hmRow = (HashMap)lTmp2.get(0);
                voRet = (String)hmRow.get("CCC_PERIOD");
                //voRet = (AccountsVO)AccountsVO.buildFromDO(hmRow);
            }
        }else{
            voRet = "No existe cuenta";
        }
        return voRet;
    }
}
