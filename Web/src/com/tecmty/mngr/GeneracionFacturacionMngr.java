package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CancelCFDI33VO;
import com.tecmty.db.bean.CatClaseFugaDO;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisErrorDO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.LegalDO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PayDetailsDO;
import com.tecmty.db.bean.PaymentDetailsOuterDO;
import com.tecmty.db.bean.PaymentsOuterDO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.CfdSeriesFoliosDAO;
import com.tecmty.db.dao.HisErrorDAO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.LegalDAO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PayDetailsDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.db.dao.SubSecDAO;
import com.tecmty.struts.action.CobrosAction;
import com.tecmty.util.GenerateDigitalSeal;

import com.tecmty.util.XML;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;

import java.io.IOException;
import java.io.Reader;

import java.io.StringReader;

/*import java.sql.Blob;
import java.sql.Clob;*/
import java.io.StringWriter;

import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

//import javax.sql.rowset.serial.SerialClob;

import oracle.jdbc.OracleCallableStatement;
import oracle.jdbc.OracleResultSet;
import oracle.jdbc.OracleTypes;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


//import com.tecmty.db.bean.LimpiezaVO;

public class GeneracionFacturacionMngr {
    private static Log log = 
        LogFactory.getLog(GeneracionFacturacionMngr.class);

    private static final String GET_SECTOR_CCC_INVOICE_SQL = 
        "SELECT DISTINCT SEC_ID FROM CAT_COMMERCIAL_CALENDAR WHERE CCC_INVOICE = TRUNC(SYSDATE)";

    public static String getSectorCurrentPeriodInvoice() {
        String sector = "";
        try {
            List lTmp = 
                DataAccessObject.select(GET_SECTOR_CCC_INVOICE_SQL, null, 
                                        new ConnectorVO());
            if (lTmp.size() > 0) {
                HashMap hmTmp = (HashMap)lTmp.get(0);
                sector = 
                        Long.toString(((Double)hmTmp.get("SEC_ID")).longValue());
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return sector;
    }
    
    /* 20120807
    private static final String GET_ACCOUNTS_CONSUMPTION_SQL =
        "SELECT A.ACC_ID,A.USER_ID,A.LECT_CONSUMPTION,A.TOTAL_ENERGY,A.TAC_ID,A.CAC_ID,/*CPE.EMP_TYPE,CPE.MAX_CONSUMPTION,*-/A.CON_ID," + 
        "A.CON_DESCRIPTION,/*CS.SUBSIDY_ID,CS.SUBSIDY_PERCENTAGE,*-/NVL(ab.cong_description,' ') cong_description," + 
        "A.CCC_PERIOD,NVL(GAD.CCC_DUE_DATE,CCC.CCC_DUE_DATE)CCC_DUE_DATE,NVL(GAD.CCC_CUT_DATE,CCC.CCC_CUT_DATE)CCC_CUT_DATE," + 
        "NVL(GAD.SUB_ID,A.SUB_ID)SUB_ID,NVL(GAD.SEC_ID,A.SEC_ID) SEC_ID," + 
        "A.RAN_ID,A.CCP_PRICE,A.MINIMUM_PRICE,A.CCP_PERCENT_TAX1,A.CCP_PERCENT_TAX2,A.CCP_PERCENT_TAX3,A.CCP_FLAG_MINIMUM,A.CLN_ID,A.RTE_ID,A.RTE_DESCRIPTION,NVL(GAD.LOT_ID,A.LOT_ID)LOT_ID,A.ACC_DIAMETER,A.MET_ID," + 
        "A.RTE_JURIDIC_MONTHS,A.DUE_MONTHS," + 
        "DECODE((SELECT NVL(BD_STATUS,'NO_EXISTE') FROM BANK_DOMICILIATION WHERE ACC_ID = A.ACC_ID),'ACTIVO','TRUE','FALSE') DOMICILIADA,"+
        "DECODE((SELECT ACC_ID FROM CONDITIONAL WHERE ACC_ID = A.ACC_ID AND TRUNC(COND_END_DATE) > TRUNC(SYSDATE)),NULL,'FALSE','TRUE') CONDICIONADA," + 
        "NVL(GAD.LOCALIZATION ,A.LOCALIZATION) LOCALIZATION," + 
        "DECODE((SELECT ACC_ID FROM LEGAL WHERE ACC_ID = A.ACC_ID),NULL,'FALSE',(SELECT STATUS FROM LEGAL WHERE ACC_ID = A.ACC_ID)) JURIDICO, " + 
        "A.LABEL_CONSUMPTION "+
        "FROM (SELECT ACC.ACC_ID,ACC.USER_ID,LL.LECT_CONSUMPTION,LL.TOTAL_ENERGY,ACC.TAC_ID,ACC.CAC_ID,CON.CON_ID, CON.CON_DESCRIPTION, CP.CCC_PERIOD, LOT.SUB_ID,LOT.SEC_ID," + 
        "RAN.RAN_ID,CCP.CCP_PRICE, CCP2.CCP_PRICE MINIMUM_PRICE,CCP.CCP_PERCENT_TAX1,CCP.CCP_PERCENT_TAX2,CCP.CCP_PERCENT_TAX3," + 
        "CCP.CCP_FLAG_MINIMUM,ACC.CLN_ID,RTE.RTE_ID,RTE.RTE_DESCRIPTION,ACC.LOT_ID,ACC.ACC_DIAMETER,ACC.MET_ID,RTE.RTE_JURIDIC_MONTHS,NVL((SELECT DMV.DUE_MONTHS FROM DUE_MONTHS_ACCOUNT DMV WHERE DMV.ACC_ID = ACC.ACC_ID),0) DUE_MONTHS," + 
        "LPAD(LOT.SUB_ID,2,'0') || '-' || LPAD(LOT.SEC_ID,2,'0')|| '-' || LOT.LOT_BLOCK || '-' || LOT.LOT_LOT || '-' ||LOT.LOT_FRACTION LOCALIZATION, " + 
        "L6M.LABEL_CONSUMPTION "+
        "FROM LOTS LOT " + 
        "INNER JOIN ACCOUNTS                ACC ON (ACC.LOT_ID = LOT.LOT_ID AND ACC.ACC_STATUS = ? AND ACC.CAC_ID NOT IN (?,?)) " + 
        "INNER JOIN CURRENT_PERIOD           CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID)  " + 
        "INNER JOIN LECTURES                 LL ON (LL.ACC_ID = ACC.ACC_ID AND LL.CCAL_ID = CP.CCC_PERIOD AND LL.FLAG_INVOICE = ?) " + 
        "INNER JOIN ACC_X_CONCEPT           AXC ON (AXC.ACC_ID = ACC.ACC_ID AND AXC.ACC_X_CON_STATUS = ?)   " + 
        "INNER JOIN CAT_CONCEPTS            CON ON (CON.CON_ID = AXC.CON_ID AND CON.CON_TYPE = ? AND CON.CON_STATUS = ?) " + 
        "INNER JOIN CAT_RANGES              RAN ON (LL.TOTAL_ENERGY BETWEEN (RAN.RAN_MIN_VAL) AND (RAN.RAN_MAX_VAL)) " + 
        "INNER JOIN CAT_CONCEPT_PRICE       CCP ON (CCP.CON_ID = CON.CON_ID AND CCP.RTE_ID = ACC.RTE_ID AND CCP.RAN_ID = RAN.RAN_ID AND CCP.CCC_PERIOD = CP.CCC_PERIOD) " + 
        "LEFT  JOIN CAT_CONCEPT_PRICE      CCP2 ON (CCP2.CON_ID = CON.CON_ID AND CCP2.RTE_ID = ACC.RTE_ID AND CCP2.CCP_FLAG_MINIMUM = ? AND CCP2.RAN_ID = RAN.RAN_ID AND CCP2.CCC_PERIOD = CP.CCC_PERIOD)   " + 
        "LEFT  JOIN LAST_6_MONTHS_WITHOUT_CONSUM L6M ON (ACC.ACC_ID = L6M.ACC_ID)    "+
        "INNER JOIN CAT_RATES               RTE ON (RTE.RTE_ID = ACC.RTE_ID) " + 
        "WHERE LOT.SUB_ID = ? AND   LOT.SEC_ID = ? " + "UNION ALL   " + 
        "SELECT ACC.ACC_ID,'' USER_ID,1 LECT_CONSUMPTION,1 TOTAL_ENERGY,ACC.TAC_ID,ACC.CAC_ID, ? CON_ID, (select nvl(con_description,' ') from cat_concepts where con_id = ? and con_status = ?) CON_DESCRIPTION,       CP.CCC_PERIOD, LOT.SUB_ID,LOT.SEC_ID, 1 RAN_ID," + 
        //"ROUND((AL.SUBTOTAL * (RTE.RTE_PERCENT_FEE/100)),2) CCP_PRICE, 0 MINIMUM_PRICE,RTE.RTE_PERCENT_FEE_TAX CCP_PERCENT_TAX1,0 CCP_PERCENT_TAX2," + 
        "ROUND((AL.TOTAL * (RTE.RTE_PERCENT_FEE/100)),2) CCP_PRICE, 0 MINIMUM_PRICE,RTE.RTE_PERCENT_FEE_TAX CCP_PERCENT_TAX1,0 CCP_PERCENT_TAX2," + 
        "0 CCP_PERCENT_TAX3,1 CCP_FLAG_MINIMUM,ACC.CLN_ID,RTE.RTE_ID,RTE.RTE_DESCRIPTION,ACC.LOT_ID,ACC.ACC_DIAMETER,ACC.MET_ID, RTE.RTE_JURIDIC_MONTHS,NVL((SELECT DMV.DUE_MONTHS FROM DUE_MONTHS_ACCOUNT DMV WHERE DMV.ACC_ID = ACC.ACC_ID),0) DUE_MONTHS," + 
        "LOT.SUB_ID || '-' || LPAD(LOT.SEC_ID,2,'0')|| '-' || LOT.LOT_BLOCK || '-' || LOT.LOT_LOT || '-' ||LOT.LOT_FRACTION LOCALIZATION, " + 
        "L6M.LABEL_CONSUMPTION "+
        "FROM (SELECT M.ACC_ID,PP.CCC_PERIOD_ANT LAST_DUE_PERIOD," + 
        "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL," + 
        "SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES," + 
        "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) + " + 
        "SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TOTAL " + 
        "FROM       MOVEMENTS           M " + 
        "INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN PREVIOUS_PERIOD     PP ON (L.SEC_ID = PP.SEC_ID AND L.SUB_ID = PP.SUB_ID) " + 
        "WHERE CG.CONG_SYSTEM = ? " + "AND   M.MOVS_ID IN (?,?) " + 
        "AND   M.MOV_APPLY_PERIOD <= PP.CCC_PERIOD_ANT " + 
        "AND   M.CON_ID <> ? AND   l.sub_id = ? AND   l.sec_id= ? " + 
        "GROUP BY M.ACC_ID, PP.CCC_PERIOD_ANT) AL " + 
        "INNER JOIN ACCOUNTS           ACC  ON (ACC.ACC_ID = AL.ACC_ID AND   ACC.ACC_STATUS = ? AND ACC.CAC_ID NOT IN (?,?)) " + 
        "INNER JOIN LOTS               LOT  ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "INNER JOIN CAT_RATES          RTE  ON (RTE.RTE_ID = ACC.RTE_ID) " + 
        "INNER JOIN CURRENT_PERIOD     CP   ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "LEFT  JOIN LAST_6_MONTHS_WITHOUT_CONSUM L6M ON (ACC.ACC_ID = L6M.ACC_ID)  "+
        "WHERE LOT.SUB_ID = ? AND   LOT.SEC_ID = ? and AL.TOTAL >= nvl((select value from general_parameters where name = 'MIN_DUE'),0) ) A " + 
        "LEFT JOIN (SELECT ACC_ID, LAST_DUE_PERIOD cur_due_period, " +
        "(SELECT CONG_DESCRIPTION FROM CAT_CONCEPTS_GROUPS WHERE CONG_ID = ?)CONG_DESCRIPTION, SUBTOTAL, TAXES, TOTAL " + 
        "FROM (SELECT M.ACC_ID,PP.CCC_PERIOD_ANT LAST_DUE_PERIOD," + 
        "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL," + 
        "SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES," + 
        "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) + " + 
        "SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TOTAL " + 
        "FROM MOVEMENTS M " + 
        "INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN PREVIOUS_PERIOD     PP ON (L.SEC_ID = PP.SEC_ID AND L.SUB_ID = PP.SUB_ID) " + 
        "WHERE CG.CONG_SYSTEM = ? AND   M.MOVS_ID IN (?,?) AND M.CON_ID <> ?" + 
        "AND   M.MOV_APPLY_PERIOD <= PP.CCC_PERIOD_ANT " + 
        "AND   L.SUB_ID = ? AND   L.SEC_ID = ? " + 
        "GROUP BY M.ACC_ID, PP.CCC_PERIOD_ANT) " + 
        "where TOTAL >= nvl((select value from general_parameters where name = 'MIN_DUE'),0) ) AB ON (AB.ACC_ID = A.ACC_ID) " + 
        "LEFT JOIN GROUP_ACCOUNTS_DATES GAD ON (GAD.ACC_ID = A.ACC_ID AND GAD.CCC_PERIOD = A.CCC_PERIOD) " + 
        "INNER JOIN CAT_COMMERCIAL_CALENDAR CCC ON (CCC.CCC_PERIOD = A.CCC_PERIOD AND CCC.SUB_ID = A.SUB_ID AND CCC.SEC_ID = A.SEC_ID) " + 
        "/*LEFT  JOIN CAT_USERS                CU ON (CU.USER_ID = A.USER_ID AND CU.STATUS = ?) " + 
        "LEFT  JOIN CAT_PAY_EMP         CPE ON (CPE.PAYMENT_FREQ_ID = CU.PAYMENT_FREQ_ID) " + 
        "LEFT  JOIN CAT_TYPE_ACCOUNTS       TAC ON (TAC.TAC_ID = A.TAC_ID AND TAC.TAC_STATUS = ?) " + 
        "LEFT  JOIN CAT_SUBSIDIES            CS ON (CS.SUBSIDY_ID = TAC.SUBSIDY_ID)*-/ " + 
        "ORDER BY ACC_ID asc,CON_ID asc,TAC_ID asc ";
    */
    
    private static final String GET_ACCOUNTS_CONSUMPTION_SQL =
    "SELECT   a.acc_id, a.user_id, a.lect_consumption, a.correct_volume,\n" + 
    "         case \n" + 
    "            when RTE_BILLING_TYPE != ?\n" + 
    "             AND con_billing_BLOCK_FLAG = ?\n" + 
    "            then\n" + 
    "                case \n" + 
    "                    when total_energy > ran_max_val\n" + 
    "                    then\n" + 
    "                        ran_max_val - floor(ran_min_val)\n" + 
    "                    else\n" + 
    "                        total_energy - floor(ran_min_val)\n" + 
    "                end\n" + 
    "            else\n" + 
    "                a.total_energy\n" + 
    "         end total_energy, \n" + 
    "         case \n" + 
    "            when RTE_BILLING_TYPE != ?\n" + 
    "             AND con_billing_BLOCK_FLAG = ?\n" + 
    "            then\n" + 
    "                RAN_DESCRIPTION\n" + 
    "            else\n" + 
    "                ''\n" + 
    "         end BLOCK_DESCRIPTION, \n" + 
    "         a.tac_id, a.cac_id, /*CPE.EMP_TYPE,CPE.MAX_CONSUMPTION,*/ a.con_id,\n" + 
    "         a.con_description, /*CS.SUBSIDY_ID,CS.SUBSIDY_PERCENTAGE,*/ NVL (ab.cong_description, ' ') cong_description,\n" + 
    "         a.ccc_period, NVL (gad.ccc_due_date, ccc.ccc_due_date) ccc_due_date,\n" + 
    "         NVL (gad.ccc_cut_date, ccc.ccc_cut_date) ccc_cut_date, NVL (gad.sub_id, a.sub_id) sub_id,\n" + 
    "         NVL (gad.sec_id, a.sec_id) sec_id, a.ran_id, a.ccp_price, a.minimum_price, a.ccp_percent_tax1,\n" + 
    "         a.ccp_percent_tax2, a.ccp_percent_tax3, a.ccp_flag_minimum, a.cln_id, a.rte_id, a.rte_description,\n" + 
    "         NVL (gad.lot_id, a.lot_id) lot_id, a.acc_diameter, a.met_id, a.rte_juridic_months, a.due_months,\n" + 
    "         DECODE ((SELECT NVL (bd_status, 'NO_EXISTE')\n" + 
    "                    FROM bank_domiciliation\n" + 
    "                   WHERE acc_id = a.acc_id), 'ACTIVO', 'TRUE', 'FALSE') domiciliada,\n" + 
    "         DECODE ((SELECT acc_id\n" + 
    "                    FROM conditional\n" + 
    "                   WHERE acc_id = a.acc_id AND TRUNC (cond_end_date) > TRUNC (SYSDATE)),\n" + 
    "                 NULL, 'FALSE',\n" + 
    "                 'TRUE'\n" + 
    "                ) condicionada,\n" + 
    "         NVL (gad.localization, a.localization) localization,\n" + 
    "         DECODE ((SELECT acc_id\n" + 
    "                    FROM legal\n" + 
    "                   WHERE acc_id = a.acc_id), NULL, 'FALSE', (SELECT status\n" + 
    "                                                               FROM legal\n" + 
    "                                                              WHERE acc_id = a.acc_id)) juridico, a.label_consumption,\n" + 
    "         RTE_BILLING_TYPE, CON_BILLING_BLOCK_FLAG, RAN_BILLING_TYPE, CON_TRANSFORMATION_UNITY_FLAG\n" + 
    "    FROM (SELECT acc.acc_id, acc.user_id, ll.lect_consumption, ll.correct_volume, ll.total_energy, acc.tac_id, acc.cac_id, con.con_id,\n" + 
    "                 con.con_description, cp.ccc_period, lot.sub_id, lot.sec_id, ran.ran_id, ccp.ccp_price,\n" + 
    "                 ccp2.ccp_price minimum_price, ccp.ccp_percent_tax1, ccp.ccp_percent_tax2, ccp.ccp_percent_tax3,\n" + 
    "                 ccp.ccp_flag_minimum, acc.cln_id, rte.rte_id, rte.rte_description, acc.lot_id, acc.acc_diameter,\n" + 
    "                 acc.met_id, rte.rte_juridic_months, NVL ((SELECT dmv.due_months\n" + 
    "                                                             FROM due_months_account dmv\n" + 
    "                                                            WHERE dmv.acc_id = acc.acc_id), 0) due_months,\n" + 
    "                    LPAD (lot.sub_id, 2, '0')\n" + 
    "                 || '-'\n" + 
    "                 || LPAD (lot.sec_id, 2, '0')\n" + 
    "                 || '-'\n" + 
    "                 || lot.lot_block\n" + 
    "                 || '-'\n" + 
    "                 || lot.lot_lot\n" + 
    "                 || '-'\n" + 
    "                 || lot.lot_fraction localization\n" + 
    "                 ,l6m.label_consumption,\n" + 
    "                 rte.BILLING_TYPE_ID RTE_BILLING_TYPE, con.BILLING_BLOCK_FLAG CON_BILLING_BLOCK_FLAG, ran.BILLING_TYPE_ID RAN_BILLING_TYPE,\n" + 
    "                 ran.RAN_MIN_VAL, ran.RAN_MAX_VAL, RAN_DESCRIPTION, con.TRANSFORMATION_UNITY_FLAG CON_TRANSFORMATION_UNITY_FLAG\n" + 
    "            FROM lots lot INNER JOIN accounts acc\n" + 
    "                 ON (acc.lot_id = lot.lot_id AND acc.acc_status = ? AND acc.cac_id NOT IN (?, ?))\n" + 
    "                 INNER JOIN current_period cp ON (cp.sub_id = lot.sub_id AND cp.sec_id = lot.sec_id)\n" + 
    "                 INNER JOIN lectures ll ON (ll.acc_id = acc.acc_id AND ll.ccal_id = cp.ccc_period\n" + 
    "                                            AND ll.flag_invoice = ?\n" + 
    "                                           )\n" + 
    "                 INNER JOIN acc_x_concept axc ON (axc.acc_id = acc.acc_id AND axc.acc_x_con_status = ?)\n" + 
    "                 INNER JOIN cat_concepts con ON (con.con_id = axc.con_id AND con.con_type = ? AND con.con_status = ?)\n" + 
    "                 INNER JOIN cat_rates rte ON (rte.rte_id = acc.rte_id)\n" + 
    "                 INNER JOIN cat_ranges ran ON (\n" + 
    "                                                    (\n" + 
    "                                                        /*\n" + 
    "                                                          Este es para la facturacion acumulativa de los bloques menores\n" + 
    "                                                          En los que el consumo corresponde.\n" + 
    "                                                          Solo es para facturacion por Bloques\n" + 
    "                                                        */\n" + 
    "                                                        rte.BILLING_TYPE_ID != ?\n" + 
    "                                                        and ran.BILLING_TYPE_ID = rte.BILLING_TYPE_ID \n" + 
    "                                                        AND ll.total_energy > ran.ran_min_val\n" + 
    "                                                        AND ll.total_energy > ran.ran_max_val\n" + 
    "                                                    )\n" + 
    "                                                    OR\n" + 
    "                                                    (\n" + 
    "                                                        /*\n" + 
    "                                                          Este es para el rango en el que corresponde el consumo\n" + 
    "                                                          Es para facturacion normal y por bloques\n" + 
    "                                                        */\n" + 
    "                                                        ran.BILLING_TYPE_ID in (?,rte.BILLING_TYPE_ID) and \n" + 
    "                                                        ll.total_energy BETWEEN (ran.ran_min_val) AND (ran.ran_max_val)\n" + 
    "                                                    )\n" + 
    "                                              )\n" + 
    "                 INNER JOIN cat_concept_price ccp\n" + 
    "                 ON (    ccp.con_id = con.con_id\n" + 
    "                     AND ccp.rte_id = acc.rte_id\n" + 
    "                     AND ccp.ran_id = ran.ran_id\n" + 
    "                     AND ccp.ccc_period = cp.ccc_period\n" + 
    "                    )\n" + 
    "                 LEFT JOIN cat_concept_price ccp2\n" + 
    "                 ON (    ccp2.con_id = con.con_id\n" + 
    "                     AND ccp2.rte_id = acc.rte_id\n" + 
    "                     AND ccp2.ccp_flag_minimum = ?\n" + 
    "                     AND ccp2.ran_id = ran.ran_id\n" + 
    "                     AND ccp2.ccc_period = cp.ccc_period\n" + 
    "                    )\n" + 
    "                 LEFT JOIN last_6_months_without_consum l6m ON (acc.acc_id = l6m.acc_id)\n" + 
    "           WHERE lot.sub_id = ? AND lot.sec_id = ?\n" + 
    "             AND (\n" + 
    "                    (\n" + 
    "                        /* \n" + 
    "                        Cuando el tipo de facturacion es diferente de cero valida que \n" + 
    "                        si el concepto es de facturacion normal se traiga solo el rango normal\n" + 
    "                        */\n" + 
    "                        RTE.BILLING_TYPE_ID != ?\n" + 
    "                        AND CON.BILLING_BLOCK_FLAG = ?\n" + 
    "                        AND RAN.BILLING_TYPE_ID = ?\n" + 
    "                    )\n" + 
    "                    OR\n" + 
    "                    (\n" + 
    "                        /* \n" + 
    "                        Cuando el tipo de facturacion es diferente de cero valida que \n" + 
    "                        si el concepto es de facturacion por bloque se traiga solo \n" + 
    "                        el rango de bloque que pertenece\n" + 
    "                        */\n" + 
    "                        RTE.BILLING_TYPE_ID != ?\n" + 
    "                        AND CON.BILLING_BLOCK_FLAG = ?\n" + 
    "                        AND RAN.BILLING_TYPE_ID != ?\n" + 
    "                    )\n" + 
    "                    OR\n" + 
    "                    (\n" + 
    "                        /* \n" + 
    "                        Cuando el tipo de facturacion es normal se trae todo el resultado\n" + 
    "                        */\n" + 
    "                        rte.BILLING_TYPE_ID = ?\n" + 
    "                    )\n" + 
    "                 ) \n" + 
    "          UNION ALL\n" + 
    "          SELECT acc.acc_id, '' user_id, 1 lect_consumption, 1 correct_volume, 1 total_energy, acc.tac_id, acc.cac_id, ? con_id,\n" + 
    "                 (SELECT NVL (con_description, ' ')\n" + 
    "                    FROM cat_concepts\n" + 
    "                   WHERE con_id = ? AND con_status = ?) con_description, cp.ccc_period, lot.sub_id, lot.sec_id,\n" + 
    "                 1 ran_id, ROUND ((al.total * (rte.rte_percent_fee / 100)), 2) ccp_price, 0 minimum_price,\n" + 
    "                 rte.rte_percent_fee_tax ccp_percent_tax1, 0 ccp_percent_tax2, 0 ccp_percent_tax3, 1 ccp_flag_minimum,\n" + 
    "                 acc.cln_id, rte.rte_id, rte.rte_description, acc.lot_id, acc.acc_diameter, acc.met_id,\n" + 
    "                 rte.rte_juridic_months, NVL ((SELECT dmv.due_months\n" + 
    "                                                 FROM due_months_account dmv\n" + 
    "                                                WHERE dmv.acc_id = acc.acc_id), 0) due_months,\n" + 
    "                    lot.sub_id\n" + 
    "                 || '-'\n" + 
    "                 || LPAD (lot.sec_id, 2, '0')\n" + 
    "                 || '-'\n" + 
    "                 || lot.lot_block\n" + 
    "                 || '-'\n" + 
    "                 || lot.lot_lot\n" + 
    "                 || '-'\n" + 
    "                 || lot.lot_fraction localization\n" + 
    "                 ,l6m.label_consumption, null, null, null, null, null, null, null\n" + 
    "            FROM (SELECT   m.acc_id, pp.ccc_period_ant last_due_period,\n" + 
    "                           SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
    "                                   - NVL (m.mov_amount_discount, 0)\n" + 
    "                                   - NVL (m.mov_subsidy_amount, 0)\n" + 
    "                                  )\n" + 
    "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                   * 100\n" + 
    "                                   / (  100\n" + 
    "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                     )\n" + 
    "                                  )\n" + 
    "                               ) subtotal,\n" + 
    "                           SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
    "                                + NVL (m.mov_amount_tax2, 0)\n" + 
    "                                + NVL (m.mov_amount_tax3, 0)\n" + 
    "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                   * (  NVL (m.mov_percent_tax1, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                     )\n" + 
    "                                   / (  100\n" + 
    "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                     )\n" + 
    "                                  )\n" + 
    "                               ) taxes,\n" + 
    "                             SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
    "                                     - NVL (m.mov_amount_discount, 0)\n" + 
    "                                     - NVL (m.mov_subsidy_amount, 0)\n" + 
    "                                    )\n" + 
    "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                     * 100\n" + 
    "                                     / (  100\n" + 
    "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                       )\n" + 
    "                                    )\n" + 
    "                                 )\n" + 
    "                           + SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
    "                                  + NVL (m.mov_amount_tax2, 0)\n" + 
    "                                  + NVL (m.mov_amount_tax3, 0)\n" + 
    "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                     * (  NVL (m.mov_percent_tax1, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                       )\n" + 
    "                                     / (  100\n" + 
    "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                       )\n" + 
    "                                    )\n" + 
    "                                 ) total\n" + 
    "                      FROM movements m INNER JOIN cat_concepts c ON (c.con_id = m.con_id)\n" + 
    "                           INNER JOIN cat_concepts_groups cg ON (cg.cong_id = c.cong_id)\n" + 
    "                           INNER JOIN accounts a ON (m.acc_id = a.acc_id)\n" + 
    "                           INNER JOIN lots l ON (a.lot_id = l.lot_id)\n" + 
    "                           INNER JOIN previous_period pp ON (l.sec_id = pp.sec_id AND l.sub_id = pp.sub_id)\n" + 
    "                     WHERE cg.cong_system = ?\n" + 
    "                       AND m.movs_id IN (?, ?)\n" + 
    "                       AND m.mov_apply_period <= pp.ccc_period_ant\n" + 
    "                       AND m.con_id <> ?\n" + 
    "                       AND l.sub_id = ?\n" + 
    "                       AND l.sec_id = ?\n" + 
    "                  GROUP BY m.acc_id, pp.ccc_period_ant) al\n" + 
    "                 INNER JOIN\n" + 
    "                 accounts acc ON (acc.acc_id = al.acc_id AND acc.acc_status = ? AND acc.cac_id NOT IN (?, ?))\n" + 
    "                 INNER JOIN lots lot ON (lot.lot_id = acc.lot_id)\n" + 
    "                 INNER JOIN cat_rates rte ON (rte.rte_id = acc.rte_id and rte.rte_percent_fee > 0)\n" + 
    "                 INNER JOIN current_period cp ON (cp.sub_id = lot.sub_id AND cp.sec_id = lot.sec_id)\n" + 
    "                 LEFT JOIN last_6_months_without_consum l6m ON (acc.acc_id = l6m.acc_id)\n" + 
    "           WHERE lot.sub_id = ? AND lot.sec_id = ? AND al.total >= NVL ((SELECT VALUE\n" + 
    "                                                                               FROM general_parameters\n" + 
    "                                                                              WHERE NAME = 'MIN_DUE'), 0)) a\n" + 
    "         LEFT JOIN\n" + 
    "         (SELECT acc_id, last_due_period cur_due_period, (SELECT cong_description\n" + 
    "                                                            FROM cat_concepts_groups\n" + 
    "                                                           WHERE cong_id = ?) cong_description, subtotal, taxes,\n" + 
    "                 total\n" + 
    "            FROM (SELECT   m.acc_id, pp.ccc_period_ant last_due_period,\n" + 
    "                           SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
    "                                   - NVL (m.mov_amount_discount, 0)\n" + 
    "                                   - NVL (m.mov_subsidy_amount, 0)\n" + 
    "                                  )\n" + 
    "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                   * 100\n" + 
    "                                   / (  100\n" + 
    "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                     )\n" + 
    "                                  )\n" + 
    "                               ) subtotal,\n" + 
    "                           SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
    "                                + NVL (m.mov_amount_tax2, 0)\n" + 
    "                                + NVL (m.mov_amount_tax3, 0)\n" + 
    "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                   * (  NVL (m.mov_percent_tax1, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                     )\n" + 
    "                                   / (  100\n" + 
    "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                     )\n" + 
    "                                  )\n" + 
    "                               ) taxes,\n" + 
    "                             SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
    "                                     - NVL (m.mov_amount_discount, 0)\n" + 
    "                                     - NVL (m.mov_subsidy_amount, 0)\n" + 
    "                                    )\n" + 
    "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                     * 100\n" + 
    "                                     / (  100\n" + 
    "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                       )\n" + 
    "                                    )\n" + 
    "                                 )\n" + 
    "                           + SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
    "                                  + NVL (m.mov_amount_tax2, 0)\n" + 
    "                                  + NVL (m.mov_amount_tax3, 0)\n" + 
    "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
    "                                     * (  NVL (m.mov_percent_tax1, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                       )\n" + 
    "                                     / (  100\n" + 
    "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
    "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
    "                                       )\n" + 
    "                                    )\n" + 
    "                                 ) total\n" + 
    "                      FROM movements m INNER JOIN cat_concepts c ON (c.con_id = m.con_id)\n" + 
    "                           INNER JOIN cat_concepts_groups cg ON (cg.cong_id = c.cong_id)\n" + 
    "                           INNER JOIN accounts a ON (m.acc_id = a.acc_id)\n" + 
    "                           INNER JOIN lots l ON (a.lot_id = l.lot_id)\n" + 
    "                           INNER JOIN previous_period pp ON (l.sec_id = pp.sec_id AND l.sub_id = pp.sub_id)\n" + 
    "                     WHERE cg.cong_system = ?\n" + 
    "                       AND m.movs_id IN (?, ?)\n" + 
    "                       AND m.con_id <> ?\n" + 
    "                       AND m.mov_apply_period <= pp.ccc_period_ant\n" + 
    "                       AND l.sub_id = ?\n" + 
    "                       AND l.sec_id = ?\n" + 
    "                  GROUP BY m.acc_id, pp.ccc_period_ant)\n" + 
    "           WHERE total >= NVL ((SELECT VALUE\n" + 
    "                                  FROM general_parameters\n" + 
    "                                 WHERE NAME = 'MIN_DUE'), 0)) ab ON (ab.acc_id = a.acc_id)\n" + 
    "         LEFT JOIN group_accounts_dates gad ON (gad.acc_id = a.acc_id AND gad.ccc_period = a.ccc_period)\n" + 
    "         INNER JOIN cat_commercial_calendar ccc\n" + 
    "         ON (ccc.ccc_period = a.ccc_period AND ccc.sub_id = a.sub_id AND ccc.sec_id = a.sec_id\n" + 
    "            )\n" + 
    "/*LEFT  JOIN CAT_USERS                CU ON (CU.USER_ID = A.USER_ID AND CU.STATUS = ?) LEFT  JOIN CAT_PAY_EMP            CPE ON (CPE.PAYMENT_FREQ_ID = CU.PAYMENT_FREQ_ID) LEFT  JOIN CAT_TYPE_ACCOUNTS       TAC ON (TAC.TAC_ID = A.TAC_ID AND TAC.TAC_STATUS = ?) LEFT  JOIN CAT_SUBSIDIES            CS ON (CS.SUBSIDY_ID = TAC.SUBSIDY_ID)*/\n" + 
    "ORDER BY acc_id ASC, con_id ASC, ran_id, tac_id ASC";
        

    /** 
     * 
     * Hace una búsqueda de las cuentas de un determinado Subsistema-Sector con los conceptos a cobrar,prestaciones,precios,consumos,etc.
     * 
     * @param subsistema
     * @param sector
     * @return Regresa una lista con todas las cuentas y los datos que tiene asociados  
     */
    public static List getAccountsConsumptionList(String subsistema, 
                                                  String sector) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        //Se agregan id's para la facturacion por bloques
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_BLOQUE_FLAG ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_BLOQUE_FLAG ) );
        
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));
        lParams.add(new Long(Constants.FLAG_INVOICE));
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(Constants.ACTIV);
        
        ////Se agregan id's para la facturacion por bloques
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        
        lParams.add(new Long(Constants.CCP_FLAG_MINIMUM));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        
        ////Se agregan id's para la facturacion por bloques
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_NORMAL_FLAG ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_BLOQUE_FLAG ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        /*lParams.add(Constants.ACTIVO);
        lParams.add(Constants.ACTIV);*/
        
        log.debug("->"+GET_ACCOUNTS_CONSUMPTION_SQL+"<-");
        
        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_ACCOUNTS_CONSUMPTION_SQL, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            throw e;
        }


        return lRet;
    }
    
    /*
    private static final String GET_ACC_CONSUMPTION_SQL =
        "SELECT   A.ACC_ID, A.USER_ID, A.LECT_CONSUMPTION, A.TOTAL_ENERGY, A.TAC_ID, " + 
        "         A.CAC_ID, /*CPE.EMP_TYPE,CPE.MAX_CONSUMPTION,*=/ A.CON_ID, " + 
        "         A.CON_DESCRIPTION, /*CS.SUBSIDY_ID,CS.SUBSIDY_PERCENTAGE,*-/ NVL " + 
        "                                                                       (AB.CONG_DESCRIPTION, " + 
        "                                                                        ' ' " + 
        "                                                                       ) " + 
        "                                                             CONG_DESCRIPTION, " + 
        "         A.CCC_PERIOD, NVL (GAD.CCC_DUE_DATE, CCC.CCC_DUE_DATE) CCC_DUE_DATE, " + 
        "         NVL (GAD.CCC_CUT_DATE, CCC.CCC_CUT_DATE) CCC_CUT_DATE, " + 
        "         NVL (GAD.SUB_ID, A.SUB_ID) SUB_ID, NVL (GAD.SEC_ID, A.SEC_ID) SEC_ID, " + 
        "         A.RAN_ID, A.CCP_PRICE, A.MINIMUM_PRICE, A.CCP_PERCENT_TAX1, " + 
        "         A.CCP_PERCENT_TAX2, A.CCP_PERCENT_TAX3, A.CCP_FLAG_MINIMUM, A.CLN_ID, " + 
        "         A.RTE_ID, A.RTE_DESCRIPTION, NVL (GAD.LOT_ID, A.LOT_ID) LOT_ID, " + 
        "         A.ACC_DIAMETER, A.MET_ID, A.RTE_JURIDIC_MONTHS, A.DUE_MONTHS, " + 
        "         DECODE ((SELECT NVL (BD_STATUS, 'NO_EXISTE') " + 
        "                    FROM BANK_DOMICILIATION " + 
        "                   WHERE ACC_ID = A.ACC_ID), " + 
        "                 'ACTIVO', 'TRUE', " + 
        "                 'FALSE' " + 
        "                ) DOMICILIADA, " + 
        "         +DECODE ((SELECT ACC_ID " + 
        "                     FROM CONDITIONAL " + 
        "                    WHERE ACC_ID = A.ACC_ID " + 
        "                      AND TRUNC (COND_END_DATE) > TRUNC (SYSDATE)), " + 
        "                  NULL, 'FALSE', " + 
        "                  'TRUE' " + 
        "                 ) CONDICIONADA, " + 
        "         NVL (GAD.LOCALIZATION, A.LOCALIZATION) LOCALIZATION, " + 
        "         DECODE ((SELECT ACC_ID " + 
        "                    FROM LEGAL " + 
        "                   WHERE ACC_ID = A.ACC_ID), " + 
        "                 NULL, 'FALSE', " + 
        "                 (SELECT STATUS " + 
        "                    FROM LEGAL " + 
        "                   WHERE ACC_ID = A.ACC_ID) " + 
        "                ) JURIDICO " + 
        "    FROM (SELECT ACC.ACC_ID, ACC.USER_ID, LL.LECT_CONSUMPTION, " + 
        "                 LL.TOTAL_ENERGY, ACC.TAC_ID, ACC.CAC_ID, CON.CON_ID, " + 
        "                 CON.CON_DESCRIPTION, CP.CCC_PERIOD, LOT.SUB_ID, LOT.SEC_ID, " + 
        "                 RAN.RAN_ID, CCP.CCP_PRICE, CCP2.CCP_PRICE MINIMUM_PRICE, " + 
        "                 CCP.CCP_PERCENT_TAX1, CCP.CCP_PERCENT_TAX2, " + 
        "                 CCP.CCP_PERCENT_TAX3, CCP.CCP_FLAG_MINIMUM, ACC.CLN_ID, " + 
        "                 RTE.RTE_ID, RTE.RTE_DESCRIPTION, ACC.LOT_ID, " + 
        "                 ACC.ACC_DIAMETER, ACC.MET_ID, RTE.RTE_JURIDIC_MONTHS, " + 
        "                 NVL ((SELECT DMV.DUE_MONTHS " + 
        "                         FROM DUE_MONTHS_ACCOUNT DMV " + 
        "                        WHERE DMV.ACC_ID = ACC.ACC_ID), 0) DUE_MONTHS, " + 
        "                    LPAD (LOT.SUB_ID, 2, '0') " + 
        "                 || '-' " + 
        "                 || LPAD (LOT.SEC_ID, 2, '0') " + 
        "                 || '-' " + 
        "                 || LOT.LOT_BLOCK " + 
        "                 || '-' " + 
        "                 || LOT.LOT_LOT " + 
        "                 || '-' " + 
        "                 || LOT.LOT_FRACTION LOCALIZATION " + 
        "            FROM LOTS LOT INNER JOIN ACCOUNTS ACC " + 
        "                 ON (    ACC.LOT_ID = LOT.LOT_ID " + 
        "                     AND ACC.ACC_STATUS = ? " + 
        "                     AND ACC.CAC_ID NOT IN (?, ?) " + 
        "                    ) " + 
        "                 /*INNER JOIN CURRENT_PERIOD CP " + 
        "                 ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID)*-/ " +
        "                 INNER JOIN (SELECT ? CCC_PERIOD FROM DUAL) CP " + 
        "                 ON (1=1) " + 
        "                 INNER JOIN LECTURES LL " + 
        "                 ON (    LL.ACC_ID = ACC.ACC_ID " + 
        "                     AND LL.CCAL_ID = CP.CCC_PERIOD " + 
        "                     AND LL.FLAG_INVOICE = ? " + 
        "                    ) " + 
        "                 INNER JOIN ACC_X_CONCEPT AXC " + 
        "                 ON (AXC.ACC_ID = ACC.ACC_ID AND AXC.ACC_X_CON_STATUS = ? " + 
        "                    ) " + 
        "                 INNER JOIN CAT_CONCEPTS CON " + 
        "                 ON (    CON.CON_ID = AXC.CON_ID " + 
        "                     AND CON.CON_TYPE = ? " + 
        "                     AND CON.CON_STATUS = ? " + 
        "                    ) " + 
        "                 INNER JOIN CAT_RANGES RAN " + 
        "                 ON (LL.TOTAL_ENERGY BETWEEN (RAN.RAN_MIN_VAL) " + 
        "                                         AND (RAN.RAN_MAX_VAL) " + 
        "                    ) " + 
        "                 INNER JOIN CAT_CONCEPT_PRICE CCP " + 
        "                 ON (    CCP.CON_ID = CON.CON_ID " + 
        "                     AND CCP.RTE_ID = ACC.RTE_ID " + 
        "                     AND CCP.RAN_ID = RAN.RAN_ID " + 
        "                     AND CCP.CCC_PERIOD = CP.CCC_PERIOD " + 
        "                    ) " + 
        "                 LEFT JOIN CAT_CONCEPT_PRICE CCP2 " + 
        "                 ON (    CCP2.CON_ID = CON.CON_ID " + 
        "                     AND CCP2.RTE_ID = ACC.RTE_ID " + 
        "                     AND CCP2.CCP_FLAG_MINIMUM = ? " +
        "                     AND CCP2.RAN_ID = RAN.RAN_ID " + 
        "                     AND CCP2.CCC_PERIOD = CP.CCC_PERIOD " + 
        "                    ) " + 
        "                 INNER JOIN CAT_RATES RTE ON (RTE.RTE_ID = ACC.RTE_ID) " + 
        "           WHERE 1=1 " + 
        "             AND ACC.ACC_ID = ? " + 
        "          UNION ALL " + 
        "          SELECT ACC.ACC_ID, '' USER_ID, 1 LECT_CONSUMPTION, 1 TOTAL_ENERGY, " + 
        "                 ACC.TAC_ID, ACC.CAC_ID, ? CON_ID, " + 
        "                 (SELECT NVL (CON_DESCRIPTION, ' ') " + 
        "                    FROM CAT_CONCEPTS " + 
        "                   WHERE CON_ID = ? " + 
        "                     AND CON_STATUS = ?) CON_DESCRIPTION, " + 
        "                 CP.CCC_PERIOD, LOT.SUB_ID, LOT.SEC_ID, 1 RAN_ID, " + 
        "                 ROUND ((AL.TOTAL * (RTE.RTE_PERCENT_FEE / 100)), " + 
        "                        2 " + 
        "                       ) CCP_PRICE, " + 
        "                 0 MINIMUM_PRICE, RTE.RTE_PERCENT_FEE_TAX CCP_PERCENT_TAX1, " + 
        "                 0 CCP_PERCENT_TAX2, 0 CCP_PERCENT_TAX3, 1 CCP_FLAG_MINIMUM, " + 
        "                 ACC.CLN_ID, RTE.RTE_ID, RTE.RTE_DESCRIPTION, ACC.LOT_ID, " + 
        "                 ACC.ACC_DIAMETER, ACC.MET_ID, RTE.RTE_JURIDIC_MONTHS, " + 
        "                 NVL ((SELECT DMV.DUE_MONTHS " + 
        "                         FROM DUE_MONTHS_ACCOUNT DMV " + 
        "                        WHERE DMV.ACC_ID = ACC.ACC_ID), 0) DUE_MONTHS, " + 
        "                    LOT.SUB_ID " + 
        "                 || '-' " + 
        "                 || LPAD (LOT.SEC_ID, 2, '0') " + 
        "                 || '-' " + 
        "                 || LOT.LOT_BLOCK " + 
        "                 || '-' " + 
        "                 || LOT.LOT_LOT " + 
        "                 || '-' " + 
        "                 || LOT.LOT_FRACTION LOCALIZATION " + 
        "            FROM (SELECT   M.ACC_ID, PP.CCC_PERIOD_ANT LAST_DUE_PERIOD, " + 
        "                           SUM (  (  NVL (M.MOV_SUBTOTAL, 0) " + 
        "                                   - NVL (M.MOV_AMOUNT_DISCOUNT, 0) " + 
        "                                   - NVL (M.MOV_SUBSIDY_AMOUNT, 0) " + 
        "                                  ) " + 
        "                                - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                   * 100 " + 
        "                                   / (  100 " + 
        "                                      + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                     ) " + 
        "                                  ) " + 
        "                               ) SUBTOTAL, " + 
        "                           SUM (  NVL (M.MOV_AMOUNT_TAX1, 0) " + 
        "                                + NVL (M.MOV_AMOUNT_TAX2, 0) " + 
        "                                + NVL (M.MOV_AMOUNT_TAX3, 0) " + 
        "                                - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                   * (  NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                     ) " + 
        "                                   / (  100 " + 
        "                                      + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                     ) " + 
        "                                  ) " + 
        "                               ) TAXES, " + 
        "                             SUM (  (  NVL (M.MOV_SUBTOTAL, 0) " + 
        "                                     - NVL (M.MOV_AMOUNT_DISCOUNT, 0) " + 
        "                                     - NVL (M.MOV_SUBSIDY_AMOUNT, 0) " + 
        "                                    ) " + 
        "                                  - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                     * 100 " + 
        "                                     / (  100 " + 
        "                                        + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                       ) " + 
        "                                    ) " + 
        "                                 ) " + 
        "                           + SUM (  NVL (M.MOV_AMOUNT_TAX1, 0) " + 
        "                                  + NVL (M.MOV_AMOUNT_TAX2, 0) " + 
        "                                  + NVL (M.MOV_AMOUNT_TAX3, 0) " + 
        "                                  - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                     * (  NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                       ) " + 
        "                                     / (  100 " + 
        "                                        + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                       ) " + 
        "                                    ) " + 
        "                                 ) TOTAL " + 
        "                      FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C " + 
        "                           ON (C.CON_ID = M.CON_ID) " + 
        "                           INNER JOIN CAT_CONCEPTS_GROUPS CG " + 
        "                           ON (CG.CONG_ID = C.CONG_ID) " + 
        "                           INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) " + 
        "                           INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) " + 
        "                           /*INNER JOIN PREVIOUS_PERIOD PP " + 
        "                           ON (L.SEC_ID = PP.SEC_ID AND L.SUB_ID = PP.SUB_ID) *-/ " +
        "                           INNER JOIN (SELECT ? CCC_PERIOD_ANT FROM DUAL) PP " + 
        "                           ON (1=1) " + 
        "                     WHERE CG.CONG_SYSTEM = ? " + 
        "                       AND M.MOVS_ID IN (?, ?) " + 
        "                       AND M.MOV_APPLY_PERIOD <= PP.CCC_PERIOD_ANT " + 
        "                       AND M.CON_ID <> ? " + 
        "                       AND A.ACC_ID = ? " + 
        "                  GROUP BY M.ACC_ID, PP.CCC_PERIOD_ANT) AL " + 
        "                 INNER JOIN " + 
        "                 ACCOUNTS ACC " + 
        "                 ON (    ACC.ACC_ID = AL.ACC_ID " + 
        "                     AND ACC.ACC_STATUS = ? " + 
        "                     AND ACC.CAC_ID NOT IN (?, ?) " + 
        "                    ) " + 
        "                 INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "                 INNER JOIN CAT_RATES RTE ON (RTE.RTE_ID = ACC.RTE_ID) " + 
        "                 /*INNER JOIN CURRENT_PERIOD CP " + 
        "                 ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID)*-/ " +
        "                 INNER JOIN (SELECT ? CCC_PERIOD FROM DUAL) CP " + 
        "                 ON (1=1) " + 
        "           WHERE 1=1 " + 
        "             AND ACC.ACC_ID = ? " + 
        "             AND AL.TOTAL >= NVL ((SELECT VALUE " + 
        "                                     FROM GENERAL_PARAMETERS " + 
        "                                    WHERE NAME = 'MIN_DUE'), 0)) A " + 
        "         LEFT JOIN " + 
        "         (SELECT ACC_ID, LAST_DUE_PERIOD CUR_DUE_PERIOD, " + 
        "                 (SELECT CONG_DESCRIPTION " + 
        "                    FROM CAT_CONCEPTS_GROUPS " + 
        "                   WHERE CONG_ID = ?) CONG_DESCRIPTION, SUBTOTAL, " + 
        "                 TAXES, TOTAL " + 
        "            FROM (SELECT   M.ACC_ID, PP.CCC_PERIOD_ANT LAST_DUE_PERIOD, " + 
        "                           SUM (  (  NVL (M.MOV_SUBTOTAL, 0) " + 
        "                                   - NVL (M.MOV_AMOUNT_DISCOUNT, 0) " + 
        "                                   - NVL (M.MOV_SUBSIDY_AMOUNT, 0) " + 
        "                                  ) " + 
        "                                - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                   * 100 " + 
        "                                   / (  100 " + 
        "                                      + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                     ) " + 
        "                                  ) " + 
        "                               ) SUBTOTAL, " + 
        "                           SUM (  NVL (M.MOV_AMOUNT_TAX1, 0) " + 
        "                                + NVL (M.MOV_AMOUNT_TAX2, 0) " + 
        "                                + NVL (M.MOV_AMOUNT_TAX3, 0) " + 
        "                                - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                   * (  NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                     ) " + 
        "                                   / (  100 " + 
        "                                      + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                      + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                     ) " + 
        "                                  ) " + 
        "                               ) TAXES, " + 
        "                             SUM (  (  NVL (M.MOV_SUBTOTAL, 0) " + 
        "                                     - NVL (M.MOV_AMOUNT_DISCOUNT, 0) " + 
        "                                     - NVL (M.MOV_SUBSIDY_AMOUNT, 0) " + 
        "                                    ) " + 
        "                                  - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                     * 100 " + 
        "                                     / (  100 " + 
        "                                        + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                       ) " + 
        "                                    ) " + 
        "                                 ) " + 
        "                           + SUM (  NVL (M.MOV_AMOUNT_TAX1, 0) " + 
        "                                  + NVL (M.MOV_AMOUNT_TAX2, 0) " + 
        "                                  + NVL (M.MOV_AMOUNT_TAX3, 0) " + 
        "                                  - (  NVL (M.MOV_AMOUNT_PAID, 0) " + 
        "                                     * (  NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                       ) " + 
        "                                     / (  100 " + 
        "                                        + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX2, 0) " + 
        "                                        + NVL (M.MOV_PERCENT_TAX3, 0) " + 
        "                                       ) " + 
        "                                    ) " + 
        "                                 ) TOTAL " + 
        "                      FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C " + 
        "                           ON (C.CON_ID = M.CON_ID) " + 
        "                           INNER JOIN CAT_CONCEPTS_GROUPS CG " + 
        "                           ON (CG.CONG_ID = C.CONG_ID) " + 
        "                           INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) " + 
        "                           INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) " + 
        "                           /*INNER JOIN PREVIOUS_PERIOD PP " + 
        "                           ON (L.SEC_ID = PP.SEC_ID AND L.SUB_ID = PP.SUB_ID)*-/ " +
        "                           INNER JOIN (SELECT ? CCC_PERIOD_ANT FROM DUAL) PP " + 
        "                           ON (1=1) " + 
        "                     WHERE CG.CONG_SYSTEM = ? " + 
        "                       AND M.MOVS_ID IN (?, ?) " + 
        "                       AND M.CON_ID <> ? " + 
        "                       AND M.MOV_APPLY_PERIOD <= PP.CCC_PERIOD_ANT " + 
        "                       AND A.ACC_ID = ? " + 
        "                  GROUP BY M.ACC_ID, PP.CCC_PERIOD_ANT) " + 
        "           WHERE TOTAL >= NVL ((SELECT VALUE " + 
        "                                  FROM GENERAL_PARAMETERS " + 
        "                                 WHERE NAME = 'MIN_DUE'), 0)) AB " + 
        "         ON (AB.ACC_ID = A.ACC_ID) " + 
        "         LEFT JOIN GROUP_ACCOUNTS_DATES GAD " + 
        "         ON (GAD.ACC_ID = A.ACC_ID AND GAD.CCC_PERIOD = A.CCC_PERIOD) " + 
        "         INNER JOIN CAT_COMMERCIAL_CALENDAR CCC " + 
        "         ON (    CCC.CCC_PERIOD = A.CCC_PERIOD " + 
        "             AND CCC.SUB_ID = A.SUB_ID " + 
        "             AND CCC.SEC_ID = A.SEC_ID " + 
        "            ) " + 
        "/*LEFT  JOIN CAT_USERS                CU ON (CU.USER_ID = A.USER_ID AND CU.STATUS = ?) " + 
        "LEFT  JOIN CAT_PAY_EMP            CPE ON (CPE.PAYMENT_FREQ_ID = CU.PAYMENT_FREQ_ID) " + 
        "LEFT  JOIN CAT_TYPE_ACCOUNTS       TAC ON (TAC.TAC_ID = A.TAC_ID AND TAC.TAC_STATUS = ?) " + 
        "LEFT  JOIN CAT_SUBSIDIES            CS ON (CS.SUBSIDY_ID = TAC.SUBSIDY_ID)*-/ " + 
        "ORDER BY ACC_ID ASC, CON_ID ASC, TAC_ID ASC ";
        */
        public static final String GET_ACC_CONSUMPTION_SQL =
        "SELECT   a.acc_id, a.user_id, a.lect_consumption, a.correct_volume, \n" + 
        "         case \n" + 
        "            when RTE_BILLING_TYPE != ?\n" + 
        "             AND con_billing_BLOCK_FLAG = ?\n" + 
        "            then\n" + 
        "                case \n" + 
        "                    when total_energy > ran_max_val\n" + 
        "                    then\n" + 
        "                        ran_max_val - floor(ran_min_val)\n" + 
        "                    else\n" + 
        "                        total_energy - floor(ran_min_val)\n" + 
        "                end\n" + 
        "            else\n" + 
        "                a.total_energy\n" + 
        "         end total_energy, \n" + 
        "         case \n" + 
        "            when RTE_BILLING_TYPE != ?\n" + 
        "             AND con_billing_BLOCK_FLAG = ?\n" + 
        "            then\n" + 
        "                RAN_DESCRIPTION\n" + 
        "            else\n" + 
        "                ''\n" + 
        "         end BLOCK_DESCRIPTION, \n" + 
        "         a.tac_id, a.cac_id, /*CPE.EMP_TYPE,CPE.MAX_CONSUMPTION,*/ a.con_id,\n" + 
        "         a.con_description, /*CS.SUBSIDY_ID,CS.SUBSIDY_PERCENTAGE,*/ NVL (ab.cong_description, ' ') cong_description,\n" + 
        "         a.ccc_period, NVL (gad.ccc_due_date, ccc.ccc_due_date) ccc_due_date,\n" + 
        "         NVL (gad.ccc_cut_date, ccc.ccc_cut_date) ccc_cut_date, NVL (gad.sub_id, a.sub_id) sub_id,\n" + 
        "         NVL (gad.sec_id, a.sec_id) sec_id, a.ran_id, a.ccp_price, a.minimum_price, a.ccp_percent_tax1,\n" + 
        "         a.ccp_percent_tax2, a.ccp_percent_tax3, a.ccp_flag_minimum, a.cln_id, a.rte_id, a.rte_description,\n" + 
        "         NVL (gad.lot_id, a.lot_id) lot_id, a.acc_diameter, a.met_id, a.rte_juridic_months, a.due_months,\n" + 
        "         DECODE ((SELECT NVL (bd_status, 'NO_EXISTE')\n" + 
        "                    FROM bank_domiciliation\n" + 
        "                   WHERE acc_id = a.acc_id), 'ACTIVO', 'TRUE', 'FALSE') domiciliada,\n" + 
        "         +DECODE ((SELECT acc_id\n" + 
        "                     FROM conditional\n" + 
        "                    WHERE acc_id = a.acc_id AND TRUNC (cond_end_date) > TRUNC (SYSDATE)),\n" + 
        "                  NULL, 'FALSE',\n" + 
        "                  'TRUE'\n" + 
        "                 ) condicionada,\n" + 
        "         NVL (gad.localization, a.localization) localization,\n" + 
        "         DECODE ((SELECT acc_id\n" + 
        "                    FROM legal\n" + 
        "                   WHERE acc_id = a.acc_id), NULL, 'FALSE', (SELECT status\n" + 
        "                                                               FROM legal\n" + 
        "                                                              WHERE acc_id = a.acc_id)) juridico\n" + 
        "         ,RTE_BILLING_TYPE, CON_BILLING_BLOCK_FLAG, RAN_BILLING_TYPE, CON_TRANSFORMATION_UNITY_FLAG\n" + 
        "    FROM (SELECT acc.acc_id, acc.user_id, ll.lect_consumption, ll.correct_volume, ll.total_energy, acc.tac_id, acc.cac_id, con.con_id,\n" + 
        "                 con.con_description, cp.ccc_period, lot.sub_id, lot.sec_id, ran.ran_id, ccp.ccp_price,\n" + 
        "                 ccp2.ccp_price minimum_price, ccp.ccp_percent_tax1, ccp.ccp_percent_tax2, ccp.ccp_percent_tax3,\n" + 
        "                 ccp.ccp_flag_minimum, acc.cln_id, rte.rte_id, rte.rte_description, acc.lot_id, acc.acc_diameter,\n" + 
        "                 acc.met_id, rte.rte_juridic_months, NVL ((SELECT dmv.due_months\n" + 
        "                                                             FROM due_months_account dmv\n" + 
        "                                                            WHERE dmv.acc_id = acc.acc_id), 0) due_months,\n" + 
        "                    LPAD (lot.sub_id, 2, '0')\n" + 
        "                 || '-'\n" + 
        "                 || LPAD (lot.sec_id, 2, '0')\n" + 
        "                 || '-'\n" + 
        "                 || lot.lot_block\n" + 
        "                 || '-'\n" + 
        "                 || lot.lot_lot\n" + 
        "                 || '-'\n" + 
        "                 || lot.lot_fraction localization,\n" + 
        "                 rte.BILLING_TYPE_ID RTE_BILLING_TYPE, con.BILLING_BLOCK_FLAG CON_BILLING_BLOCK_FLAG, ran.BILLING_TYPE_ID RAN_BILLING_TYPE,\n" + 
        "                 ran.RAN_MIN_VAL, ran.RAN_MAX_VAL, RAN_DESCRIPTION, con.TRANSFORMATION_UNITY_FLAG CON_TRANSFORMATION_UNITY_FLAG\n" + 
        "            FROM lots lot INNER JOIN accounts acc\n" + 
        "                 ON (acc.lot_id = lot.lot_id AND acc.acc_status = ? AND acc.cac_id NOT IN (?, ?))\n" + 
        "                 /*INNER JOIN CURRENT_PERIOD CP\n" + 
        "                 ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID)*/\n" + 
        "                 INNER JOIN\n" + 
        "                 (SELECT ? ccc_period\n" + 
        "                    FROM DUAL) cp ON (1 = 1)\n" + 
        "                 INNER JOIN lectures ll ON (ll.acc_id = acc.acc_id AND ll.ccal_id = cp.ccc_period\n" + 
        "                                            AND ll.flag_invoice = ?\n" + 
        "                                           )\n" + 
        "                 INNER JOIN acc_x_concept axc ON (axc.acc_id = acc.acc_id AND axc.acc_x_con_status = ?)\n" + 
        "                 INNER JOIN cat_concepts con ON (con.con_id = axc.con_id AND con.con_type = ? AND con.con_status = ?)\n" + 
        "                 INNER JOIN cat_rates rte ON (rte.rte_id = acc.rte_id)\n" + 
        "                 INNER JOIN cat_ranges ran ON (\n" + 
        "                                                    (\n" + 
        "                                                        /*\n" + 
        "                                                          Este es para la facturacion acumulativa de los bloques menores\n" + 
        "                                                          En los que el consumo corresponde.\n" + 
        "                                                          Solo es para facturacion por Bloques\n" + 
        "                                                        */\n" + 
        "                                                        --2 = rte.BILLING_TYPE_ID and \n" + 
        "                                                        rte.BILLING_TYPE_ID != ?\n" + 
        "                                                        and ran.BILLING_TYPE_ID = rte.BILLING_TYPE_ID \n" + 
        "                                                        AND ll.total_energy > ran.ran_min_val\n" + 
        "                                                        AND ll.total_energy > ran.ran_max_val\n" + 
        "                                                    )\n" + 
        "                                                    OR\n" + 
        "                                                    (\n" + 
        "                                                        /*\n" + 
        "                                                          Este es para el rango en el que corresponde el consumo\n" + 
        "                                                          Es para facturacion normal y por bloques\n" + 
        "                                                        */\n" + 
        "                                                        ran.BILLING_TYPE_ID in (? ,rte.BILLING_TYPE_ID) and \n" + 
        "                                                        ll.total_energy BETWEEN (ran.ran_min_val) AND (ran.ran_max_val)\n" + 
        "                                                    )\n" + 
        "                                              )\n" + 
        "                 INNER JOIN cat_concept_price ccp\n" + 
        "                 ON (    ccp.con_id = con.con_id\n" + 
        "                     AND ccp.rte_id = acc.rte_id\n" + 
        "                     AND ccp.ran_id = ran.ran_id\n" + 
        "                     AND ccp.ccc_period = cp.ccc_period\n" + 
        "                    )\n" + 
        "                 LEFT JOIN cat_concept_price ccp2\n" + 
        "                 ON (    ccp2.con_id = con.con_id\n" + 
        "                     AND ccp2.rte_id = acc.rte_id\n" + 
        "                     AND ccp2.ccp_flag_minimum = ?\n" + 
        "                     AND ccp2.ran_id = ran.ran_id\n" + 
        "                     AND ccp2.ccc_period = cp.ccc_period\n" + 
        "                    )\n" + 
        "           WHERE 1 = 1 AND acc.acc_id = ?\n" + 
        "             AND (\n" + 
        "                    (\n" + 
        "                        /* \n" + 
        "                        Cuando el tipo de facturacion es diferente de cero valida que \n" + 
        "                        si el concepto es de facturacion normal se traiga solo el rango normal\n" + 
        "                        */\n" + 
        "                        RTE.BILLING_TYPE_ID != ?\n" + 
        "                        AND CON.BILLING_BLOCK_FLAG = ?\n" + 
        "                        AND RAN.BILLING_TYPE_ID = ?\n" + 
        "                    )\n" + 
        "                    OR\n" + 
        "                    (\n" + 
        "                        /* \n" + 
        "                        Cuando el tipo de facturacion es diferente de cero valida que \n" + 
        "                        si el concepto es de facturacion por bloque se traiga solo \n" + 
        "                        el rango de bloque que pertenece\n" + 
        "                        */\n" + 
        "                        RTE.BILLING_TYPE_ID != ?\n" + 
        "                        AND CON.BILLING_BLOCK_FLAG = ?\n" + 
        "                        AND RAN.BILLING_TYPE_ID != ?\n" + 
        "                    )\n" + 
        "                    OR\n" + 
        "                    (\n" + 
        "                        /* \n" + 
        "                        Cuando el tipo de facturacion es normal se trae todo el resultado\n" + 
        "                        */\n" + 
        "                        rte.BILLING_TYPE_ID = ?\n" + 
        "                    )\n" + 
        "                 ) \n" + 
        "          UNION ALL\n" + 
        "          SELECT acc.acc_id, '' user_id, 1 lect_consumption, 1 correct_volume, 1 total_energy, acc.tac_id, acc.cac_id, ? con_id,\n" + 
        "                 (SELECT NVL (con_description, ' ')\n" + 
        "                    FROM cat_concepts\n" + 
        "                   WHERE con_id = ? AND con_status = ?) con_description, cp.ccc_period, lot.sub_id, lot.sec_id,\n" + 
        "                 1 ran_id, ROUND ((al.total * (rte.rte_percent_fee / 100)), 2) ccp_price, 0 minimum_price,\n" + 
        "                 rte.rte_percent_fee_tax ccp_percent_tax1, 0 ccp_percent_tax2, 0 ccp_percent_tax3, 1 ccp_flag_minimum,\n" + 
        "                 acc.cln_id, rte.rte_id, rte.rte_description, acc.lot_id, acc.acc_diameter, acc.met_id,\n" + 
        "                 rte.rte_juridic_months, NVL ((SELECT dmv.due_months\n" + 
        "                                                 FROM due_months_account dmv\n" + 
        "                                                WHERE dmv.acc_id = acc.acc_id), 0) due_months,\n" + 
        "                    lot.sub_id\n" + 
        "                 || '-'\n" + 
        "                 || LPAD (lot.sec_id, 2, '0')\n" + 
        "                 || '-'\n" + 
        "                 || lot.lot_block\n" + 
        "                 || '-'\n" + 
        "                 || lot.lot_lot\n" + 
        "                 || '-'\n" + 
        "                 || lot.lot_fraction localization, null, null, null, null, null, null, null\n" + 
        "            FROM (SELECT   m.acc_id, pp.ccc_period_ant last_due_period,\n" + 
        "                           SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
        "                                   - NVL (m.mov_amount_discount, 0)\n" + 
        "                                   - NVL (m.mov_subsidy_amount, 0)\n" + 
        "                                  )\n" + 
        "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                   * 100\n" + 
        "                                   / (  100\n" + 
        "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                     )\n" + 
        "                                  )\n" + 
        "                               ) subtotal,\n" + 
        "                           SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
        "                                + NVL (m.mov_amount_tax2, 0)\n" + 
        "                                + NVL (m.mov_amount_tax3, 0)\n" + 
        "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                   * (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                     )\n" + 
        "                                   / (  100\n" + 
        "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                     )\n" + 
        "                                  )\n" + 
        "                               ) taxes,\n" + 
        "                             SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
        "                                     - NVL (m.mov_amount_discount, 0)\n" + 
        "                                     - NVL (m.mov_subsidy_amount, 0)\n" + 
        "                                    )\n" + 
        "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                     * 100\n" + 
        "                                     / (  100\n" + 
        "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                       )\n" + 
        "                                    )\n" + 
        "                                 )\n" + 
        "                           + SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
        "                                  + NVL (m.mov_amount_tax2, 0)\n" + 
        "                                  + NVL (m.mov_amount_tax3, 0)\n" + 
        "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                     * (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                       )\n" + 
        "                                     / (  100\n" + 
        "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                       )\n" + 
        "                                    )\n" + 
        "                                 ) total\n" + 
        "                      FROM movements m INNER JOIN cat_concepts c ON (c.con_id = m.con_id)\n" + 
        "                           INNER JOIN cat_concepts_groups cg ON (cg.cong_id = c.cong_id)\n" + 
        "                           INNER JOIN accounts a ON (m.acc_id = a.acc_id)\n" + 
        "                           INNER JOIN lots l ON (a.lot_id = l.lot_id)\n" + 
        "                           /*INNER JOIN PREVIOUS_PERIOD PP\n" + 
        "                           ON (L.SEC_ID = PP.SEC_ID AND L.SUB_ID = PP.SUB_ID) */\n" + 
        "                           INNER JOIN\n" + 
        "                           (SELECT ? ccc_period_ant\n" + 
        "                              FROM DUAL) pp ON (1 = 1)\n" + 
        "                     WHERE cg.cong_system = ?\n" + 
        "                       AND m.movs_id IN (?, ?)\n" + 
        "                       AND m.mov_apply_period <= pp.ccc_period_ant\n" + 
        "                       AND m.con_id <> ?\n" + 
        "                       AND a.acc_id = ?\n" + 
        "                  GROUP BY m.acc_id, pp.ccc_period_ant) al\n" + 
        "                 INNER JOIN\n" + 
        "                 accounts acc ON (acc.acc_id = al.acc_id AND acc.acc_status = ? AND acc.cac_id NOT IN (?, ?))\n" + 
        "                 INNER JOIN lots lot ON (lot.lot_id = acc.lot_id)\n" + 
        "                 INNER JOIN cat_rates rte ON (rte.rte_id = acc.rte_id and rte.rte_percent_fee > 0)\n" + 
        "                 /*INNER JOIN CURRENT_PERIOD CP\n" + 
        "                 ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID)*/\n" + 
        "                 INNER JOIN\n" + 
        "                 (SELECT ? ccc_period\n" + 
        "                    FROM DUAL) cp ON (1 = 1)\n" + 
        "           WHERE 1 = 1 AND acc.acc_id = ? AND al.total >= NVL ((SELECT VALUE\n" + 
        "                                                                  FROM general_parameters\n" + 
        "                                                                 WHERE NAME = 'MIN_DUE'), 0)) a\n" + 
        "         LEFT JOIN\n" + 
        "         (SELECT acc_id, last_due_period cur_due_period, (SELECT cong_description\n" + 
        "                                                            FROM cat_concepts_groups\n" + 
        "                                                           WHERE cong_id = ?) cong_description, subtotal, taxes, total\n" + 
        "            FROM (SELECT   m.acc_id, pp.ccc_period_ant last_due_period,\n" + 
        "                           SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
        "                                   - NVL (m.mov_amount_discount, 0)\n" + 
        "                                   - NVL (m.mov_subsidy_amount, 0)\n" + 
        "                                  )\n" + 
        "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                   * 100\n" + 
        "                                   / (  100\n" + 
        "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                     )\n" + 
        "                                  )\n" + 
        "                               ) subtotal,\n" + 
        "                           SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
        "                                + NVL (m.mov_amount_tax2, 0)\n" + 
        "                                + NVL (m.mov_amount_tax3, 0)\n" + 
        "                                - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                   * (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                     )\n" + 
        "                                   / (  100\n" + 
        "                                      + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                      + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                     )\n" + 
        "                                  )\n" + 
        "                               ) taxes,\n" + 
        "                             SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
        "                                     - NVL (m.mov_amount_discount, 0)\n" + 
        "                                     - NVL (m.mov_subsidy_amount, 0)\n" + 
        "                                    )\n" + 
        "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                     * 100\n" + 
        "                                     / (  100\n" + 
        "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                       )\n" + 
        "                                    )\n" + 
        "                                 )\n" + 
        "                           + SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
        "                                  + NVL (m.mov_amount_tax2, 0)\n" + 
        "                                  + NVL (m.mov_amount_tax3, 0)\n" + 
        "                                  - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                                     * (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                       )\n" + 
        "                                     / (  100\n" + 
        "                                        + NVL (m.mov_percent_tax1, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                        + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                       )\n" + 
        "                                    )\n" + 
        "                                 ) total\n" + 
        "                      FROM movements m INNER JOIN cat_concepts c ON (c.con_id = m.con_id)\n" + 
        "                           INNER JOIN cat_concepts_groups cg ON (cg.cong_id = c.cong_id)\n" + 
        "                           INNER JOIN accounts a ON (m.acc_id = a.acc_id)\n" + 
        "                           INNER JOIN lots l ON (a.lot_id = l.lot_id)\n" + 
        "                           /*INNER JOIN PREVIOUS_PERIOD PP\n" + 
        "                           ON (L.SEC_ID = PP.SEC_ID AND L.SUB_ID = PP.SUB_ID)*/\n" + 
        "                           INNER JOIN\n" + 
        "                           (SELECT ? ccc_period_ant\n" + 
        "                              FROM DUAL) pp ON (1 = 1)\n" + 
        "                     WHERE cg.cong_system = ?\n" + 
        "                       AND m.movs_id IN (?, ?)\n" + 
        "                       AND m.con_id <> ?\n" + 
        "                       AND m.mov_apply_period <= pp.ccc_period_ant\n" + 
        "                       AND a.acc_id = ?\n" + 
        "                  GROUP BY m.acc_id, pp.ccc_period_ant)\n" + 
        "           WHERE total >= NVL ((SELECT VALUE\n" + 
        "                                  FROM general_parameters\n" + 
        "                                 WHERE NAME = 'MIN_DUE'), 0)) ab ON (ab.acc_id = a.acc_id)\n" + 
        "         LEFT JOIN group_accounts_dates gad ON (gad.acc_id = a.acc_id AND gad.ccc_period = a.ccc_period)\n" + 
        "         INNER JOIN cat_commercial_calendar ccc\n" + 
        "         ON (ccc.ccc_period = a.ccc_period AND ccc.sub_id = a.sub_id AND ccc.sec_id = a.sec_id)\n" + 
        "/*LEFT  JOIN CAT_USERS                CU ON (CU.USER_ID = A.USER_ID AND CU.STATUS = ?)\n" + 
        "LEFT  JOIN CAT_PAY_EMP            CPE ON (CPE.PAYMENT_FREQ_ID = CU.PAYMENT_FREQ_ID)\n" + 
        "LEFT  JOIN CAT_TYPE_ACCOUNTS       TAC ON (TAC.TAC_ID = A.TAC_ID AND TAC.TAC_STATUS = ?)\n" + 
        "LEFT  JOIN CAT_SUBSIDIES            CS ON (CS.SUBSIDY_ID = TAC.SUBSIDY_ID)*/\n" + 
        "ORDER BY acc_id ASC, con_id ASC, ran_id asc, tac_id ASC";

    /** 
     * Hace una búsqueda de la cuenta con los conceptos a cobrar,prestaciones,precios,consumos,etc.
     * 
     * @autor   Miguel Aguilar: Solo se adecuó una funcionalidad hecha por Luis Angel 
     * @param accId   Cuenta de la que se obtendran los datos 
     * @return Regresa una lista con todas las cuentas y los datos que tiene asociados  
     */
    public static List getAccConsumption(String accId, String periodo, String periodoAnt, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        //Se agregan Id's para la facturacion por bloques
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_BLOQUE_FLAG ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_BLOQUE_FLAG ) );
        
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));
        lParams.add(periodo);
        lParams.add(new Long(Constants.FLAG_INVOICE));
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(Constants.ACTIV);
        
        ////Se agregan id's para la facturacion por bloques
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        
        lParams.add(new Long(Constants.CCP_FLAG_MINIMUM));
        lParams.add(new Long(Long.parseLong(accId)));

        ////Se agregan id's para la facturacion por bloques
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_NORMAL_FLAG ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.CON_FACTURA_BLOQUE_FLAG ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );
        lParams.add( new Long( Constants.RTE_FACTURA_NORMAL_ID ) );        
        
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(Constants.ACTIV);
        lParams.add(periodoAnt);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Long.parseLong(accId)));
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));
        lParams.add(periodo);
        lParams.add(new Long(Long.parseLong(accId)));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(periodoAnt);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Long.parseLong(accId)));
        /*lParams.add(Constants.ACTIVO);
        lParams.add(Constants.ACTIV);*/
        
        log.debug("ACC_CONSUMPTION->"+GET_ACC_CONSUMPTION_SQL+"<-");
        
        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_ACC_CONSUMPTION_SQL, lParams, 
                                         conGlobal, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            throw e;
        }
        return lRet;
    }
    
    private static final String GET_PREVIOUS_PERIOD =
        "SELECT CCC_PERIOD " + 
        "  FROM ACCOUNTS_COMMERCIAL_CALENDAR " + 
        " WHERE ACC_ID = ? " + 
        "   AND ( " + 
        "        SELECT PERIOD_BEGIN-1 " + 
        "          FROM ACCOUNTS_COMMERCIAL_CALENDAR " + 
        "         WHERE ACC_ID = ? AND CCC_PERIOD = ? " + 
        "       ) BETWEEN PERIOD_BEGIN AND PERIOD_END";
    
    public static String getPreviousPeriod(String accId, String periodo, Connection con)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(accId);
        lParams.add(accId);
        lParams.add(periodo);
        return (String)((HashMap)DataAccessObject.select(GET_PREVIOUS_PERIOD, lParams, con, new ConnectorVO()).get(0)).get("CCC_PERIOD");
    }
    
    private static final String GET_INVOICE_SEQ = 
        "SELECT SEQ_INVOICE.NEXTVAL VAL FROM DUAL";

    /**
     * @return
     */
    public static long getInvoiceSeq() {
        long valor = 0;
        try {
            valor = 
                    ((Double)(((HashMap)DataAccessObject.select(GET_INVOICE_SEQ, 
                                                                null, 
                                                                new ConnectorVO()).get(0)).get("VAL"))).longValue();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return valor;

    }

    /**
     * Descuenta los centavos del total que se pagará y los carga en el periodo siguiente
     * 
     * @param doList Lista contenedora de los movimientos que se generaron para todas las cuentas de un subsistema-sector
     * @param user Usuario que esta corriendo la aplicación
     * @return Regresa la lista que ingresó como parámetro con los movimientos de descuento y cargo agregados
     */
    /*public static List quitaCentavos(List doList, UserSession user) {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        // Llena una lista con todas las cuentas a las que les generamos movimientos sin repetirlas 
        for (int i = 0; i < doList.size(); i++) {
            MovementsVO doMov = (MovementsVO)doList.get(i);
            if (i > 0) {
                if (doMov.getAccId() != 
                    ((MovementsVO)doList.get(i - 1)).getAccId())
                    lTmp.add(new Long(doMov.getAccId()));
            } else {
                lTmp.add(new Long(doMov.getAccId()));

            }
        }


        int listSize = doList.size();
        //Toma una a una las cuentas de la lista que que llenamos arriba y barre la lista que ingresamos como parametro
        //que contiene todos los movimientos que generamos, para hacer la suma de los subtotales de c/cuenta, quitarle 
        //los centavos al total y generar un movimiento que los descuenta del total y otro que se los cargará al sig. periodo
        for (int j = 0; j < lTmp.size(); j++) {
            long accId = ((Long)lTmp.get(j)).longValue();
            double total = 0;
            String currentPeriod = "";
            String nextPeriod = "";
            long invoice = 0;
            for (int i = 0; i < listSize; i++) {
                MovementsVO doMov = (MovementsVO)doList.get(i);

                if (accId == doMov.getAccId()) {
                    total += doMov.getMovTotal();
                    currentPeriod = doMov.getMovApplyPeriod();
                    nextPeriod = doMov.getNextPeriod();
                    invoice = doMov.getInvoiceId();
                }

            }
            double centavos = Math.rint((total - (long)total) * 100) / 100;
            if (centavos > 0.0) {

                MovementsVO descRow = new MovementsVO();
                descRow.setAccId(accId);
                descRow.setMovApplyPeriod(currentPeriod);
                descRow.setInvoiceId(invoice);
                descRow.setMovSubtotal(Constants.DEFAULT_0);
                descRow.setMovSubsidyAmount(centavos);
                descRow.setMovDescription(Constants.DESCUENTO_POR_REDONDEO);
                descRow.setConId(Constants.REDONDEO_CON_ID);
                descRow.setMovPrice(Constants.DEFAULT_0);
                descRow.setMovQuantity(Constants.DEFAULT_0);
                descRow.setMovAmountPaid(Constants.DEFAULT_0);
                descRow.setMovPercentTax1(Constants.DEFAULT_0);
                descRow.setMovAmountTax1(Constants.DEFAULT_0);
                descRow.setMovPercentTax2(Constants.DEFAULT_0);
                descRow.setMovAmountTax2(Constants.DEFAULT_0);
                descRow.setMovPercentTax3(Constants.DEFAULT_0);
                descRow.setMovAmountTax3(Constants.DEFAULT_0);
                descRow.setMovAmountDiscount(Constants.DEFAULT_0);
                Date dNow = new Timestamp(System.currentTimeMillis());
                descRow.setCreatedUser(user.getUserId());
                descRow.setLastUpdateUser(user.getUserId());
                descRow.setMovDate(dNow);
                descRow.setMovAmountPaid(Constants.DEFAULT_0);
                descRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
                descRow.setCreatedDateTime(dNow);
                descRow.setLastUpdateDateTime(dNow);
                descRow.setMovTotal(descRow.getMovSubtotal() - 
                                    descRow.getMovSubsidyAmount());

                MovementsVO cargoRow = new MovementsVO();
                cargoRow.setAccId(accId);
                cargoRow.setMovApplyPeriod(nextPeriod);
                cargoRow.setInvoiceId(invoice);
                cargoRow.setMovSubtotal(centavos);
                cargoRow.setMovDescription(Constants.CARGO_POR_REDONDEO);
                cargoRow.setConId(Constants.REDONDEO_CON_ID);
                cargoRow.setMovPrice(Constants.DEFAULT_0);
                cargoRow.setMovQuantity(Constants.DEFAULT_0);
                cargoRow.setMovAmountPaid(Constants.DEFAULT_0);
                cargoRow.setMovPercentTax1(Constants.DEFAULT_0);
                cargoRow.setMovAmountTax1(Constants.DEFAULT_0);
                cargoRow.setMovPercentTax2(Constants.DEFAULT_0);
                cargoRow.setMovAmountTax2(Constants.DEFAULT_0);
                cargoRow.setMovPercentTax3(Constants.DEFAULT_0);
                cargoRow.setMovAmountTax3(Constants.DEFAULT_0);
                cargoRow.setMovAmountDiscount(Constants.DEFAULT_0);
                cargoRow.setCreatedUser(user.getUserId());
                cargoRow.setLastUpdateUser(user.getUserId());
                cargoRow.setMovDate(dNow);
                cargoRow.setMovAmountPaid(Constants.DEFAULT_0);
                cargoRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
                cargoRow.setCreatedDateTime(dNow);
                cargoRow.setLastUpdateDateTime(dNow);
                cargoRow.setMovTotal(cargoRow.getMovSubtotal());
                lRet.add(descRow);
                lRet.add(cargoRow);
            }
        }
        return lRet;

    }*/

    /**
     * Inserta multiples movimientos contenidos en una lista
     * 
     * @param doList Lista de movimientos
     * @param conGlobal Conexion a la BD 
     * @return 
     */
    public static int insertManyMovements(List doList, 
                                          Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
        for (Iterator i = doList.iterator(); i.hasNext(); ) {
            MovementsDO doRow = 
                (MovementsDO)DataObject.buildFromDO((MovementsVO)i.next(), 
                                                    new MovementsDO());

            log.info("INSERCION MOV    ACC_ID: " + doRow.getAccId() + "    CON_ID: " + doRow.getConId() + "    INVOICE_ID: " + doRow.getInvoiceId());
            iRet += MovementsDAO.insert(doRow, conGlobal);

        }
        } catch (SQLException e) {
            throw e;
        }
        return iRet;
    }

    /**
     * Inserta multiples cuentas en la tabla LEGAL(Juridico) contenidos en una lista
     * 
     * @param doList Lista de LegalDO´s
     * @param conGlobal Conexion a la BD 
     * @return 
     */
    public static int insertManyLegal(List doList, 
                                      Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
        for (Iterator i = doList.iterator(); i.hasNext(); ) {
            LegalDO doRow = (LegalDO)i.next();
            iRet += LegalDAO.insert(doRow, conGlobal);
        }
        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }
        return iRet;
    }
    
    private static final String INSERT_LEGAL_LOG_SQL = 
            "INSERT INTO LEGAL_LOG (ACC_ID, OPERATION, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, DUE_MONTHS, TOTAL_DUE) VALUES (?,?,?,?,?,?)";

        /**
         * Inserta multiples cuentas en la tabla LEGAL(Juridico) contenidos en una lista
         * 
         * @param doList Lista de LegalDO´s
         * @param conGlobal Conexion a la BD 
         * @return 
         */
        public static int updateManyLegal(List doList, 
                                          Connection conGlobal) throws SQLException {
            int iRet = 0;
            try {
            for (Iterator i = doList.iterator(); i.hasNext(); ) {
                LegalDO doRow = (LegalDO)i.next();
                LegalDO doFilter = new LegalDO();
                doFilter.setAccId(doRow.getAccId());
                List lParams = new ArrayList();
                lParams.add(new Long(doRow.getAccId()));
                lParams.add(new String(Constants.OPERATION_BD_INSERT));
                lParams.add(doRow.getCreatedDateTime());
                lParams.add(new String(doRow.getCreatedUser()));
                lParams.add(new Long(doRow.getDueMonths()));
                lParams.add(new Double(doRow.getTotalDue()));
                iRet += LegalDAO.update(doRow,doFilter, conGlobal);
                DataAccessObject.executeUpdate(INSERT_LEGAL_LOG_SQL, lParams, conGlobal,new ConnectorVO());
            }
            } catch (SQLException e) {
                log.error(e.getMessage());
                throw e;
            }
            return iRet;
        }

    /**
     * Inserta multiples cuentas en la tabla HIS_INVOICE contenidos en una lista
     * 
     * @param doList Lista de LegalDO´s
     * @param conGlobal Conexion a la BD 
     * @return 
     */
    public static int insertManyHisInvoice(List doList, 
                                           Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
            for (Iterator i = doList.iterator(); i.hasNext(); ) {

                HisInvoiceDO doRow = (HisInvoiceDO)i.next();
                
                log.info("CUENTAS A INSERTAR EN HIS_MOVEMENTS: " + doRow.getAccId());

                iRet += HisInvoiceDAO.insert(doRow, conGlobal);

            }
        } catch (SQLException e) {
            throw e;
        }
        return iRet;
    }

    /**
     * 
     * Modifica un objeto del tipo MovementsDO para asignarle los datos que seran insertados en un registro de MOVEMENTS
     * 
     * @param voFac Contiene los datos necesarios(precios,subsidios,consumo,etc.) para generar movimientos(cobros) a las cuentas de un determinado subsistema-sector   
     * @param movRow Objeto al cual se le asignaran todos los datos del movimiento(si es requerido un numero de factura(invoice) tiene que haber sido asignado anteriormente)  
     * @param user
     */
    public static void generateMovements(FacturacionVO voFac, 
                                         MovementsVO movRow, 
                                         UserSession user) {

        movRow.setAccId(voFac.getAccId());
        movRow.setMovApplyPeriod(voFac.getCurrentPeriod());
        movRow.setMovQuantity(voFac.getTotalEnergy());
        movRow.setConId(voFac.getConId());
        movRow.setMovPrice(voFac.getCcpPrice());
        //Si esta condicion se cumple se cobrara el precio sin importar los metros consumidos
        if (voFac.getCcpFlagMinimum() == Constants.CCP_FLAG_MINIMUM){
            movRow.setMovSubtotal(movRow.getMovPrice());
            movRow.setMovQuantity(1);
        }
        else
            movRow.setMovSubtotal(Math.rint((movRow.getMovQuantity() * movRow.getMovPrice()) * 100) / 100);
            
        
        /*Valida el flag de tranformar unidades para calcular el percio en base a las unidades en m3 y sustituir la cantidad de GJ por m3 proveniente de lect_consumption*/ 
         if (voFac.getConTransformationUnityFlag() == 1) {
             movRow.setMovQuantity(voFac.getCorrectVolume());
             double dNewPrice = Math.rint((movRow.getMovSubtotal()/ voFac.getCorrectVolume()) * 100) / 100;
             movRow.setMovPrice( dNewPrice );
             double dNewSubtotal = Math.rint((movRow.getMovQuantity() * movRow.getMovPrice()) * 100) / 100;
             movRow.setMovSubtotal( dNewSubtotal );
         }
          
        

        /*double consumo = voFac.getLectConsumption();
        long topeConsumo = voFac.getMaxConsumption();
        //CU-FACT-004 RN4.1 
        if (topeConsumo != 0 && 
            voFac.getConId() != Constants.CON_ID_RECARGOS) { //Si el campo MAX_CONSUMPTION es dif. de cero quiere decir que es un empleado de EMPRESA
            if (topeConsumo >= consumo) {
                if (voFac.getSubsidyId() > 0) {
                    movRow.setMovSubsidyAmount(MovementsMngr.getPercentAmount(movRow.getMovSubtotal(), 
                                                                              voFac.getSubsidyPercentage()));
                    movRow.setSubsidyId(voFac.getSubsidyId());
                    movRow.setMovsId(Constants.STATUS_SALDADO_POR_SUBSIDIO);
                }
            } else {
                if (voFac.getSubsidyId() > 0) {
                    double subtotal = movRow.getMovSubtotal();
                    double descuento = subtotal * ((double)topeConsumo / (double)consumo);
                    movRow.setMovSubsidyAmount(descuento);
                    movRow.setSubsidyId(voFac.getSubsidyId());
                }
            }
        }
        //CU-FACT-004 RN5.9 
        if (voFac.getTacId() == Constants.TAC_ID_INSEN && 
            voFac.getSubsidyId() > 0 && voFac.getConId() != Constants.CON_ID_RECARGOS) {
            if ((consumo < 51 && consumo >= 10) && 
                !voFac.getCongDescription().equals(Constants.REZAGO)) {
                double descuento = 
                    MovementsMngr.getPercentAmount(movRow.getMovSubtotal(), 
                                                   voFac.getSubsidyPercentage());
                double subtotal = movRow.getMovSubtotal();
                if ((subtotal - descuento) > voFac.getMinimumPrice())
                    movRow.setMovSubsidyAmount(descuento);
                else
                    movRow.setMovSubsidyAmount(subtotal - 
                                               voFac.getMinimumPrice());

                movRow.setSubsidyId(voFac.getSubsidyId());
            }


        }
        //CU-FACT-004 RN5.13  
        if (voFac.getTacId() == 
            Constants.TAC_ID_CANCELACION_DE_IMPORTES_GOBIERNO && 
            voFac.getSubsidyId() > 0 && voFac.getConId() != Constants.CON_ID_RECARGOS) {
            movRow.setMovSubsidyAmount(MovementsMngr.getPercentAmount(movRow.getMovSubtotal(), 
                                                                      voFac.getSubsidyPercentage()));
            movRow.setSubsidyId(voFac.getSubsidyId());
            movRow.setMovsId(Constants.STATUS_SALDADO_POR_SUBSIDIO);
        }*/

        Date dNow = new Timestamp(System.currentTimeMillis());

        movRow.setMovAmountDiscount(Constants.DEFAULT_0);
        movRow.setCreatedUser(user.getUserId());
        movRow.setLastUpdateUser(user.getUserId());
        movRow.setMovDate(dNow);
        movRow.setMovAmountPaid(Constants.DEFAULT_0);
        if (movRow.getMovsId() == 0)
            movRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
        movRow.setCreatedDateTime(dNow);
        movRow.setLastUpdateDateTime(dNow);

        //Cálculo de los 3 Impuestos
        movRow.setMovPercentTax1(voFac.getCcpPercentTax1());
        movRow.setMovAmountTax1(MovementsMngr.getPercentAmount(movRow.getMovSubtotal() - 
                                                               movRow.getMovSubsidyAmount(), 
                                                               movRow.getMovPercentTax1()));
        movRow.setMovPercentTax2(voFac.getCcpPercentTax2());
        movRow.setMovAmountTax2(MovementsMngr.getPercentAmount(movRow.getMovSubtotal() - 
                                                               movRow.getMovSubsidyAmount(), 
                                                               movRow.getMovPercentTax2()));
        movRow.setMovPercentTax3(voFac.getCcpPercentTax3());
        movRow.setMovAmountTax3(MovementsMngr.getPercentAmount(movRow.getMovSubtotal() - 
                                                               movRow.getMovSubsidyAmount(), 
                                                               movRow.getMovPercentTax3()));
        double total = 
            Math.rint((movRow.getMovSubtotal() - movRow.getMovSubsidyAmount() + 
                       movRow.getMovAmountTax1() + movRow.getMovAmountTax2() + 
                       movRow.getMovAmountTax3()) * 100) / 100;
        movRow.setMovTotal(total);
        
        //Se agrega el bloque de consumo al que pertenece
        if( voFac.getBlockDescription() != null )
            movRow.setRanId( voFac.getRanId() );
            
    }
    private static final String GET_ACCOUNTS_CURRENT_MOVEMENTS_SQL = 
        "SELECT " + 
        "NP.CCC_PERIOD_NXT,MOV.ACC_ID,MOV.MOV_ID,MOV.MOV_DATE,MOV_APPLY_PERIOD,MOV.CON_ID,MOV.MOV_QUANTITY,MOV.MOV_PRICE,MOV.MOV_SUBTOTAL,MOV.MOV_AMOUNT_PAID,MOV.MOVS_ID," + 
        "MOV.MOV_AMOUNT_DISCOUNT,MOV_AMOUNT_TAX1,MOV.MOV_PERCENT_TAX1,MOV_AMOUNT_TAX2,MOV.MOV_PERCENT_TAX2,MOV_AMOUNT_TAX3,MOV.MOV_PERCENT_TAX3," + 
        "MOV.MOV_TOTAL,MOV_DESCRIPTION,MOV.MOV_ID_ASOC,MOV.CREATED_DATETIME,MOV.CREATED_USER,MOV.LAST_UPDATE_DATETIME,LAST_UPDATE_USER,MOV.INVOICE_ID," + 
        "MOV.SUBSIDY_ID,MOV.MOV_SUBSIDY_AMOUNT,ACC.CLN_ID " + 
        "FROM MOVEMENTS MOV " + 
        "INNER JOIN ACCOUNTS       ACC ON (ACC.ACC_ID = MOV.ACC_ID ) " + 
        "INNER JOIN LOTS           LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD  CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "INNER JOIN NEXT_PERIOD     NP ON (NP.SUB_ID = LOT.SUB_ID AND NP.SEC_ID = LOT.SEC_ID) " + 
        "WHERE LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND MOV.MOVS_ID IN (?,?,?)  AND MOV.MOV_APPLY_PERIOD = CP.CCC_PERIOD ORDER BY ACC.ACC_ID ASC ";

    /** 
     * 
     * Hace una búsqueda de los movimientos que tienen las cuentas de un determinado Subsistema-Sector para el perido actual
     * 
     * @param subsistema
     * @param sector
     * @return Regresa una lista con todos los movimientos de todas las cuentas del Sub-Sec 
     */
    public static List getAccountsMovements(String subsistema, String sector, 
                                            Connection con) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDADO_POR_SUBSIDIO));


        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_ACCOUNTS_CURRENT_MOVEMENTS_SQL, 
                                         lParams, con, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(MovementsVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }


        return lRet;
    }

    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";


    /**
     * 
     * Inserta en la tabla DT_REPORTS los parametros que se utilizaran para realizar la impresion de los recibos
     * 
     * @param subsistema
     * @param sector
     * @param user Usuario que esta ejecutando el proceso
     * @param con Conexion hacia la BD
     * @return Regresa el Id con
     * @throws SQLException
     */
    public static String emisionFacturacion(String subsistema, String sector, 
                                            String cccPeriod,
                                            UserSession user, Connection con, Date dNow) throws SQLException {

        long seq = 0;
        try {
            String sTmp = 
                "P_SUB_ID=" + subsistema + "&P_SEC_ID=" + sector + "&P_CCC_PERIOD=" + 
                cccPeriod + "&USER_ID=" + user.getUserId();
            List lParam = new ArrayList();
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());
            dtJobReport(seq, dNow, subsistema, sector);

        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }

        return Long.toString(seq);
    }

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    private static final String GET_PRINTER_NAME_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'INVOICE_PRINTER'";

    /**
     * @return Regresa el nombre de la impresora que imprimira los recibos de facturacion
     */
    public static

    String getPrinterName() {

        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(GET_PRINTER_NAME_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el nombre de la impresora");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return "";

    }


    public static String emisionDuplicado(String accId, String period, 
                                          UserSession user, 
                                          Connection con) throws SQLException {

        long seq;
        String sTmp = 
            "P_ACC_ID=" + accId + "&P_CCC_PERIOD=" + period + "&USER_ID=" + 
            user.getUserId() + "&P_DUPLICADO=" + Constants.DUPLICADO;
        List lParam = new ArrayList();
        try {
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

        } catch (SQLException e) {
            throw e;
        }

        return Long.toString(seq);
    }


    private static final String GET_REPORTS_PATH = 
        "SELECT  VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'REPORTS_PATH' ";

    public static String getReportsPath(Connection con) throws SQLException {
        return ((String)(((HashMap)DataAccessObject.select(GET_REPORTS_PATH, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VALUE"))).toString();
    }

    private static final String GET_PAYMENTS_SQL = 
        "SELECT PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED," + 
        "FOL_ID, PAYMENT_STATUS, STORE_ID " + "FROM PAYMENTS " + 
        "WHERE PAYMENT_STATUS = ? AND ACC_ID IS NOT NULL " + 
        "ORDER BY PAYMENT_DATE ";

    /**
     * Obtiene los pagos de todas las cuentas que no han sido aplicados aun 
     * 
     * @return
     */
    public static List getPayments(Connection con) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_APLICAR);

        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_PAYMENTS_SQL, lParams, con, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add((PaysDO)PaysDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }


        return lRet;
    }

    private static final String GET_MOVEMENTS_SQL = 
        "SELECT M.MOV_ID, M.ACC_ID, M.CON_ID, M.MOV_DATE, M.MOV_APPLY_PERIOD, M.MOV_QUANTITY, M.MOV_PRICE," + 
        "M.MOV_SUBTOTAL, M.MOV_AMOUNT_DISCOUNT,M.MOV_SUBSIDY_AMOUNT, M.MOV_AMOUNT_TAX1, M.MOV_PERCENT_TAX1, M.MOV_AMOUNT_TAX2," + 
        "M.MOV_PERCENT_TAX2, M.MOV_AMOUNT_TAX3, M.MOV_PERCENT_TAX3, M.MOVS_ID, M.MOV_TOTAL," + 
        "M.MOV_AMOUNT_PAID, CG.CONG_SYSTEM " + "FROM   MOVEMENTS M " + 
        "INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = M.ACC_ID) " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "INNER JOIN ( SELECT SUB_ID,SEC_ID,LST_INV_PERIOD CURRENT_INVOICE_PERIOD FROM INVOICE_PERIOD WHERE SYSDATE BETWEEN LIM_INF AND LIM_SUP " + 
        "           ) CPD ON (CPD.SEC_ID = LOT.SEC_ID AND CPD.SUB_ID = LOT.SUB_ID)" + 
        "WHERE 1=1 " + "AND M.MOVS_ID IN (?,?) " + "AND CG.CONG_SYSTEM in (?) " + 
        "AND M.MOV_AMOUNT_PAID < M.MOV_TOTAL " + 
        "AND M.MOV_APPLY_PERIOD <= CPD.CURRENT_INVOICE_PERIOD ";

    /**
     * Obtiene los movimientos concernientes al EMPRESA unicamente que aun no se han pagado
     * 
     * @return
     */
    public static List getMovements(List lPayments, 
                                    Connection con) {
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE)); //Status Saldo Pendiente
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE)); //Status Pagado Parcialmente
        lParams.add(new Long(Constants.SISTEMA_EMPRESA)); //Status de Sistema de Aguas
        List lRet = new ArrayList();
        String sSQL = GET_MOVEMENTS_SQL;
        StringBuffer sTmp = new StringBuffer();
        for(int i = 0; i < lPayments.size();i++){
            PaysDO doTmp = (PaysDO)lPayments.get(i);
            lParams.add(new Long(doTmp.getAccId()));
            if(i == 0){
                    sTmp.append("AND (ACC.ACC_ID = ? OR");
            }else{
                    sTmp.append(" ACC.ACC_ID = ? OR");
            }
            if(i == lPayments.size()-1){
                sSQL += sTmp.substring(0, sTmp.length() - 2)+")";
            }
            
        }
        sSQL +=" ORDER BY ACC.ACC_ID ASC,M.MOV_APPLY_PERIOD ASC,CG.CONG_PRIORITY ASC ";
        try {
            for (Iterator i = 
                 MovementsDAO.select(sSQL, lParams, con, 
                                     new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(MovementsVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    /**
     * Aplica los pagos adelantados
     * 
     * @param lPayments
     * @param user
     * @param con
     */
    public static void applyPayments(List lPayments,
                                     UserSession user, 
                                     Connection con) throws SQLException, 
                                                            SCAException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        UsersVO voUser = new UsersVO();
        voUser.setUserId(user.getUserId());
        List lPaymentsTmp = lPayments;
        List lMovements = getMovements(lPaymentsTmp, con);
        List updateMov = new ArrayList();
        List updatePayments = new ArrayList();
        List insertPayDetails = new ArrayList();
        //PayDetailsDO doPayDetail = new PayDetailsDO();
        for (Iterator i = lPaymentsTmp.iterator(); i.hasNext(); ) {
            long numPagos = 0;
            PaysDO doTmp = (PaysDO)i.next();
            PaysDO doPay = new PaysDO();
            for(int f = 0;f < doPay.getFields().size();f++){
                    String key = (String)doPay.getFields().get(f);
                    doPay.put(key,doTmp.get(key));
            }
            PaysDO doPayFilter = new PaysDO();
            doPayFilter.setPayId(doPay.getPayId());
            for (Iterator j = lMovements.iterator(); j.hasNext(); ) {
                //Se coloca en un objeto general para ser usado en varios tipos
                Object obj = j.next();
                
                MovementsVO voMov = (MovementsVO)obj;   
                MovementsDO doMov = (MovementsDO)obj; 
                /*                
                doMov.setMovId(voMov.getMovId());
                doMov.setAccId(voMov.getAccId());
                doMov.setConId(voMov.getConId());
                doMov.setMovDate(voMov.getMovDate());
                doMov.setMovApplyPeriod(voMov.getMovApplyPeriod());
                doMov.setMovQuantity(voMov.getMovQuantity());
                doMov.setMovPrice(voMov.getMovPrice());
                doMov.setMovSubtotal(voMov.getMovSubtotal());
                doMov.setMovAmountDiscount(voMov.getMovAmountDiscount());
                doMov.setMovSubsidyAmount(voMov.getMovSubsidyAmount());
                doMov.setMovAmountTax1(voMov.getMovAmountTax1());
                doMov.setMovPercentTax1(voMov.getMovPercentTax1());
                doMov.setMovAmountTax2(voMov.getMovAmountTax2());
                doMov.setMovPercentTax2(voMov.getMovPercentTax2());
                doMov.setMovAmountTax3(voMov.getMovAmountTax3());
                doMov.setMovPercentTax3(voMov.getMovPercentTax3());
                doMov.setMovsId(voMov.getMovsId());
                doMov.setMovTotal(voMov.getMovTotal());
                doMov.setMovAmountPaid(voMov.getMovAmountPaid());
                */                   
                MovementsDO doMovFilter = new MovementsDO();
                doMovFilter.setMovId(doMov.getMovId());
                if (doPay.getAccId() == doMov.getAccId() && 
                    doPay.getPayAmount() != doPay.getPayAmountApplied()) {
                    double total = 
                        doMov.getMovSubtotal() + doMov.getMovAmountTax1() + 
                        doMov.getMovAmountTax2() + doMov.getMovAmountTax3() - 
                        doMov.getMovAmountDiscount() - 
                        doMov.getMovSubsidyAmount();
                    if (doMov.getMovAmountPaid() !=  total) { //Si esta Saldado se lo salta
                        
                        if(voMov.getCongSystem() == Constants.SISTEMA_EMPRESA) {
                            PayDetailsDO doPayDetail = new PayDetailsDO();
                            AplicaPagosMngr.doCalculations(doPay, doPayDetail, doMov, voUser, dNow);
                                                           
                            doPayDetail.setPaymentBalanceType("ADELANTO");
                            insertPayDetails.add(doPayDetail);
                        
                        } /* else if( voMov.getCongSystem() == Constants.SISTEMA_OUTER) {
                        
                            //Logica para generar un pago si es de un externo
                            long lpaymentouterId = AplicaPagosMngr.getSecuenciaPagoOuter(con);
                            List listPaysOuter = new ArrayList();
                            List listDetailsOuter = new ArrayList();
                            
                            PaymentDetailsOuterDO doPayDetailOuter = new PaymentDetailsOuterDO();
                            
                            PaymentsOuterDO dotTmpOuter = new PaymentsOuterDO();
                            
                            dotTmpOuter.setPayId(lpaymentouterId);
                            dotTmpOuter.setAccId(doPay.getAccId());
                            dotTmpOuter.setUserId(voUser.getUserId());
                            dotTmpOuter.setStoreId(doPay.getStoreId());
                
                            dotTmpOuter.setPayAmountApplied(0);
                            dotTmpOuter.setPayStatus(Constants.APLICADO);
            
                            dotTmpOuter.setPaymentType(1);
                            dotTmpOuter.setPaylocId(voUser.getPaylocId());
                            dotTmpOuter.setPaymentSource("ADELANTO");
                            dotTmpOuter.setCccPeriod(doMov.getMovApplyPeriod());
                            
                            AplicaPagosMngr.doCalculationsOut(doPay, doMov, voUser, dNow, doPayDetailOuter, lpaymentouterId, dotTmpOuter);
                                                              
                            listPaysOuter.add(dotTmpOuter);
                            listDetailsOuter.add(doPayDetailOuter); //FIXME (probar esto)
                            
                            long lPaymentIdOuter = insertarPagosOuterSinMov(listPaysOuter, listDetailsOuter, false, con);
                            
                            mergeUpdatePaymentMaster(doPay.getPayId(), lpaymentouterId, con);
                            log.debug("Se aplico el adelanto en a la cuenta OUTER con ID:"+lPaymentIdOuter);
                            doPayDetailOuter.setPaymentBalanceType("ADELANTO");
        
                        }*/
                        updateMov.add(doMovFilter);
                        updateMov.add(doMov); //Añade Modificaciones de Movimientos
                        
                        numPagos++;
                    }

                }
            }
            if(numPagos > 0){
            updatePayments.add(doPayFilter);
            updatePayments.add(doPay);
            }
        }

        try {
            updateManyMovements(updateMov, con);
            updateManyPayments(updatePayments, con);
            insertManyPayDetails(insertPayDetails, con); 

        } catch (SQLException e) {
            throw e;
        }

    }

    public static int updateManyMovements(List doList, 
                                          Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
            for (Iterator i = doList.iterator(); i.hasNext(); ) {

                MovementsDO doFilter = (MovementsDO)i.next();
                
                //Aquí debemos transformar el VO en DO
                MovementsDO voTmp = (MovementsVO)i.next();
                MovementsDO doTmp = new MovementsDO();
                MovementsDO doRow = (MovementsDO)MovementsDO.buildFromDO( voTmp, doTmp );

                iRet += MovementsDAO.update(doRow, doFilter, conGlobal);

            }
        } catch (SQLException e) {
            throw e;
        }
        return iRet;

    }

    public static int updateManyPayments(List doList, 
                                         Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
            for (Iterator i = doList.iterator(); i.hasNext(); ) {

                PaysDO doFilter = (PaysDO)i.next();
                PaysDO doRow = (PaysDO)i.next();
                iRet += PaysDAO.update(doRow, doFilter, conGlobal);

            }
        } catch (SQLException e) {
            throw e;
        }
        return iRet;
    }

    public static int insertManyPayDetails(List doList, 
                                           Connection conGlobal) throws SQLException {
        int iRet = 0;
        PayDetailsDO doTmp = null;
        try {
            for (Iterator i = doList.iterator(); i.hasNext(); ) {

                PayDetailsDO doRow = (PayDetailsDO)i.next();
            
                iRet += PayDetailsDAO.insert(doRow, conGlobal);
                
                doTmp = doRow;
            }
        } catch (SQLException e) {
            if(doTmp != null){
                log.equals("Error de Payment Details Cuenta: " + doTmp.getPayId() + " + Monto: " + doTmp.getPaydetAmountApplied());
            }
            throw e;
        }
        return iRet;
    }

    private static final String GET_PAGO_ANTICIPADO_SQL = 
        "SELECT ACC.ACC_ID,P.PAYMENT_ID,P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED,P.PAYMENT_AMOUNT-nvl(P.PAYMENT_AMOUNT_APPLIED,0) TOTAL," + 
        "P.USER_ID, P.PAYMENT_LOC_ID, P.PAYMENT_DATE, P.PAYMENT_STATUS, P.STORE_ID, LOT.SUB_ID, LOT.SEC_ID " +
        "FROM ACCOUNTS ACC " + 
        "LEFT JOIN PAYMENTS P ON (P.ACC_ID = ACC.ACC_ID) " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "WHERE P.PAYMENT_STATUS = ? AND  ";
        
    private static final String GET_PAGO_ANTICIPADO_SQL_FILTER_MANY= "LOT.SUB_ID = ? AND LOT.SEC_ID = ? ORDER BY ACC.ACC_ID ";
    private static final String GET_PAGO_ANTICIPADO_SQL_FILTER_SINGLE= "ACC.ACC_ID = ? ORDER BY ACC.ACC_ID ";
    
    private static final String INSERT_PAGO_ANTICIPADO_TT = "INSERT INTO ACC_PAYMENTS_INVOICE ";

    private static final String GET_PAGO_ANTICIPADO_TT = 
        "SELECT ACC_ID, PAYMENT_ID, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, TOTAL," + 
        "USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_STATUS, STORE_ID, SUB_ID, SEC_ID " +
        "FROM ACC_PAYMENTS_INVOICE  " +
        "WHERE 1=1 ";
    private static final String GET_PAGO_ANTICIPADO_TT_FILTER_MANY= " AND SUB_ID = ? AND SEC_ID = ? ORDER BY ACC_ID ";
    private static final String GET_PAGO_ANTICIPADO_TT_FILTER_SINGLE= " AND ACC_ID = ? ORDER BY ACC_ID ";
    /**
     * Obtiene los pagos de un subsistema sector especifico que no han sido aplicados aun
     * 
     * @return
     */
    public static List getPaymentsToInvoice(String subsistema, String sector,  long cuenta, Connection con) throws SQLException{

        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_APLICAR);
        String sSQL = INSERT_PAGO_ANTICIPADO_TT + GET_PAGO_ANTICIPADO_SQL;
        if(cuenta>0){
            lParams.add(new Long(cuenta));
            sSQL+=GET_PAGO_ANTICIPADO_SQL_FILTER_SINGLE;
        } else{
            lParams.add(new Long(Long.parseLong(subsistema)));
            lParams.add(new Long(Long.parseLong(sector)));
            sSQL+=GET_PAGO_ANTICIPADO_SQL_FILTER_MANY;
        }
        try {
        
            int iInsert = DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO()); 
               
            if(iInsert > 0){
                List lParamsTT = new ArrayList();
                String sSQLTT = GET_PAGO_ANTICIPADO_TT;
                
                if(cuenta>0){
                    lParamsTT.add(new Long(cuenta));
                    sSQLTT += GET_PAGO_ANTICIPADO_TT_FILTER_SINGLE;
                } else{
                    lParamsTT.add(new Long(Long.parseLong(subsistema)));
                    lParamsTT.add(new Long(Long.parseLong(sector)));
                    sSQLTT += GET_PAGO_ANTICIPADO_TT_FILTER_MANY;
                }
                
                for (Iterator i =  DataAccessObject.select(sSQLTT, lParamsTT, con, new ConnectorVO()).iterator(); i.hasNext(); )
                    lRet.add((PaysVO)PaysVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }
        return lRet;
    }
    
    /**
     * Obtiene los pagos de un subsistema sector especifico que no han sido aplicados aun
     * 
     * @return
     */
    public static List getPayments(String subsistema, String sector,  long cuenta, Connection con) throws SQLException{

        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_APLICAR);
        String sSQL=GET_PAGO_ANTICIPADO_SQL;
        if(cuenta>0){
            lParams.add(new Long(cuenta));
            sSQL+=GET_PAGO_ANTICIPADO_SQL_FILTER_SINGLE;
        } else{
            lParams.add(new Long(Long.parseLong(subsistema)));
            lParams.add(new Long(Long.parseLong(sector)));
            sSQL+=GET_PAGO_ANTICIPADO_SQL_FILTER_MANY;
        }
        try {

            for (Iterator i = 
                 DataAccessObject.select(sSQL, lParams, con, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add((PaysVO)PaysVO.buildFromDO((HashMap)i.next()));

        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }
        return lRet;
    }
    
    private static final String GET_PAGO_ANTICIPADO_2_SQL = 
        "SELECT ACC.ACC_ID,P.PAYMENT_ID, PD.PAYMENT_DET_AMOUNT_APPLIED, PD.PAYMENT_DET_AMOUNT_APPLIED TOTAL, \n" + 
        "     P.USER_ID, P.PAYMENT_LOC_ID, P.PAYMENT_DATE, P.PAYMENT_STATUS, P.STORE_ID,m.MOVS_ID, m.CON_ID\n" + 
        "     FROM MOVEMENTS m \n" + 
        "     JOIN PAYMENT_DETAILS PD \n" + 
        "     ON (m.MOV_ID=PD.MOV_ID) \n" + 
        "     JOIN PAYMENTS P \n" + 
        "     ON( P.PAYMENT_ID =PD.PAYMENT_ID ) \n" + 
        "     JOIN ACCOUNTS ACC \n" + 
        "     ON( ACC.ACC_ID = m.ACC_ID ) \n" + 
        "     JOIN LOTS lt \n" + 
        "     ON( ACC.LOT_ID = lt.LOT_ID ) \n" + 
        "     WHERE \n" + 
        "     m.MOV_APPLY_PERIOD = ? AND \n";
        
    private static final String GET_PAGO_ANTICIPADO_2_SQL_FILTER_MANY=
        "     lt.SUB_ID=? AND \n" + 
        "     lt.SEC_ID=? \n" + 
        "     AND m.INVOICE_ID is null \n" + 
        "     ORDER BY ACC.ACC_ID ";
    private static final String GET_PAGO_ANTICIPADO_2_SQL_FILTER_SINGLE =
        "     ACC.ACC_ID=? \n" + 
        "     AND m.INVOICE_ID is null \n" + 
        "     ORDER BY ACC.ACC_ID ";
    
    public static List getPrePaymentsApp(String cccPeriod, String subsistema, String sector, long cuenta, Connection con) throws SQLException{

        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cccPeriod);
        String sSQL = GET_PAGO_ANTICIPADO_2_SQL;
        if(cuenta>0){
            lParams.add(new Long(cuenta));
            sSQL += GET_PAGO_ANTICIPADO_2_SQL_FILTER_SINGLE;
        } else {
            lParams.add(new Long(Long.parseLong(subsistema)));
            lParams.add(new Long(Long.parseLong(sector)));
            sSQL += GET_PAGO_ANTICIPADO_2_SQL_FILTER_MANY;
        }
        try {

            for (Iterator i = 
                 DataAccessObject.select(sSQL, lParams, con, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add((PaysVO)PaysVO.buildFromDO((HashMap)i.next()));

        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }
        return lRet;
    }
    
    private static final String INSERT_ACCS_PAYMENTS = 
        "INSERT INTO INVOICE_ACCS_PAYMENTS\n" + 
        " SELECT   P.PAYMENT_ID\n" + 
        "    FROM ACCOUNTS ACC LEFT JOIN PAYMENTS P ON (P.ACC_ID = ACC.ACC_ID)\n" + 
        "         INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID)\n" + 
        "   WHERE P.PAYMENT_STATUS = ? AND";
    private static final String INSERT_ACCS_PAYMENTS_FILTER_SINGLE = 
        " P.ACC_ID = ?\n " + 
        " ORDER BY P.ACC_ID";
    private static final String INSERT_ACCS_PAYMENTS_FILTER_MANY =
        " LOT.SUB_ID = ? AND LOT.SEC_ID = ?\n " + 
        " ORDER BY P.ACC_ID ";
        
    public static int insertAccsPayments(long subsistema, long sector, long cuenta, Connection con) throws SQLException {
        int iRet = 0;
        
        List lParams = new ArrayList();
        String sSQL = INSERT_ACCS_PAYMENTS;
        lParams.add(Constants.POR_APLICAR);
        if(cuenta>0){
            lParams.add(new Long( cuenta ));
            sSQL += INSERT_ACCS_PAYMENTS_FILTER_SINGLE;
        } else{
            lParams.add(new Long( subsistema ));
            lParams.add(new Long( sector ));
            sSQL += INSERT_ACCS_PAYMENTS_FILTER_MANY;
        }

        try {
            iRet = DataAccessObject.executeUpdate(sSQL , lParams, con, new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }
            
        return iRet;
    }
    
    private static final String GET_PAGO_APLICADO_TUNNED_SQL = 
        "SELECT ACC_ID,PAYMENT_ID,PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED,PAYMENT_AMOUNT-PAYMENT_AMOUNT_APPLIED TOTAL \n" + 
        "        FROM PAYMENTS P\n" + 
        "        WHERE EXISTS ( \n" + 
        "           SELECT 1 FROM INVOICE_ACCS_PAYMENTS T \n" + 
        "           WHERE P.PAYMENT_ID = T.PAYMENT_ID\n" + 
        "        ) ORDER BY ACC_ID";
    
    public static List getPaymentsAppliedTunned( Connection con) throws SQLException {
        List lRet = new ArrayList();

        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_PAGO_APLICADO_TUNNED_SQL, con, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add((PaysVO)PaysVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }
            
        return lRet;
    }

    private static final String GET_PAGO_APLICADO_SQL = 
        "SELECT ACC_ID,PAYMENT_ID,PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED,PAYMENT_AMOUNT-PAYMENT_AMOUNT_APPLIED TOTAL  \n" + 
        "FROM PAYMENTS P\n" + 
        "WHERE 1=1\n" + 
        "AND  EXISTS (\n" + 
        "    SELECT 1 FROM INVOICE_ACCS_PAYMENTS T \n" + 
        "     WHERE P.PAYMENT_ID = T.PAYMENT_ID\n" + 
        ")";

    public static List getPaymentsApplied(List lRegs, Connection con) throws SQLException {
        List lParams = new ArrayList();
        List lRet = new ArrayList();
        String QUERY = GET_PAGO_APLICADO_SQL;
        if (lRegs.size() > 0) {
            try {
                for (Iterator i = 
                     DataAccessObject.select(QUERY, lParams, con, new ConnectorVO()).iterator(); 
                     i.hasNext(); )
                    lRet.add((PaysVO)PaysVO.buildFromDO((HashMap)i.next()));
            } catch (SQLException e) {
                log.error(e.getMessage());
                throw e;
            }
        }
        return lRet;
    }

    public static void insertPaymentsHisInvoice(List payments, 
                                                List paymentsApplied,String cccPeriod, List prePaymentsAppplied,
                                                Connection conGlobal) throws SQLException, SCAException {
        List lTmp = new ArrayList();
        List lRet = new ArrayList();

        // Llena una lista con todas las cuentas a las que les generamos movimientos sin repetirlas 
        for (int i = 0; i < payments.size(); i++) {
            PaysVO doPay = (PaysVO)payments.get(i);
            if (i > 0) {
                if (doPay.getAccId() != 
                    ((PaysVO)payments.get(i - 1)).getAccId())
                    lTmp.add(new Long(doPay.getAccId()));
            } else {
                lTmp.add(new Long(doPay.getAccId()));
            }
        }
        boolean repetido = false;
        for (int i = 0; i < prePaymentsAppplied.size(); i++) {
            PaysVO doPay = (PaysVO)prePaymentsAppplied.get(i);
            for(Iterator iterator = lTmp.iterator();iterator.hasNext();) {
                repetido = false;
                Long lPay = (Long) iterator.next();
                if (doPay.getAccId() == lPay.longValue()){
                    repetido = true;
                    break;
                }
            }
            if(!repetido)
                lTmp.add(new Long(doPay.getAccId()));
        }
        int listSize = payments.size();
        //Toma una a una las cuentas de la lista que que llenamos arriba y barre la lista que contiene todos los 
        //pagos anticipados por aplicar para obtener el total del monto anticipado
        for (int j = 0; j < lTmp.size(); j++) {
            long accId = ((Long)lTmp.get(j)).longValue();
            double total = 0;
            double totalApplied = 0;
            for (int i = 0; i < listSize; i++) {
                PaysVO doPay = (PaysVO)payments.get(i);

                if (accId == doPay.getAccId()) {
                    total += doPay.getTotal();
                }
            }
            for (int i = 0; i < listSize; i++) {
                PaysVO doPayApply = (PaysVO)paymentsApplied.get(i);
                PaysVO doPay = (PaysVO)payments.get(i);

                if (accId == doPayApply.getAccId()) {
                    totalApplied += 
                            doPayApply.getPayAmountApplied() - doPay.getPayAmountApplied();
                }

            }
            for(Iterator iterator = prePaymentsAppplied.iterator();iterator.hasNext();) {
                PaysVO doPay = (PaysVO) iterator.next();
                if (accId == doPay.getAccId())
                    totalApplied += doPay.getTotal();
            }
            if(totalApplied > 0){
            HisInvoiceDO hisRow = new HisInvoiceDO();
            HisInvoiceDO hisFilter = new HisInvoiceDO();
            hisFilter.setAccId(accId);
            hisFilter.setPeriod(cccPeriod);
            hisRow.setProBalanceAmount(total);
            hisRow.setProBalanceApplied(totalApplied);
            lRet.add(hisRow);
            lRet.add(hisFilter);
            }
        }
        try {
            updateManyHisInvoice(lRet, conGlobal);
        } catch (SQLException e) {
            throw e;
        }

    }

    public static int updateManyHisInvoice(List lRegs, 
                                           Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
            for (Iterator i = lRegs.iterator(); i.hasNext(); ) {
                HisInvoiceDO doRow = (HisInvoiceDO)i.next();
                HisInvoiceDO doFilter = (HisInvoiceDO)i.next();
                iRet += HisInvoiceDAO.update(doRow, doFilter, conGlobal);
            }

        } catch (SQLException e) {
            /* Se cacha el error de SQL y se envia a la funcion que llama
            try {
                conGlobal.rollback();
            } catch (SQLException x) {
                log.error(x);
            }
            throw new SCAException(e);
            */
            throw e;
        }
        return iRet;
    }

    private static final String GET_LEGAL_DOM_BAND_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'LEGAL_DOM_BAND'";

    private static final String GET_LEGAL_COND_BAND_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'LEGAL_COND_BAND'";

    /**
     * Obtiene la bandera que indica si las cuentas domiciliadas seran tomadas en cuenta para pasarlas a Juridico
     * 
     * @return Regresa un boleano 
     */
    public static boolean bandDomiciliadas() {

        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(GET_LEGAL_DOM_BAND_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener la bandera para Juridico de las cuentas domiciliadas");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            if ((hmRow).get("VALUE").toString().equals("TRUE"))
                return true;
        }

        return false;
    }

    /**
     * Obtiene la bandera que indica si las cuentas condicionadas seran tomadas en cuenta para pasarlas a Juridico
     * 
     * @return Regresa un boleano 
     */
    public static

    boolean bandCondicionadas() {

        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(GET_LEGAL_COND_BAND_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener la bandera para Juridico de las cuentas condicionadas");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            if ((hmRow).get("VALUE").toString().equals("TRUE"))
                return true;
        }

        return false;
    }

    /*private static final String UPDATE_MOVEMENTS_LIMPIEZA = 
        "UPDATE MOVEMENTS SET MOVS_ID = ? " + 
        "WHERE CON_ID = ? AND MOVS_ID NOT IN (?,?) " + "AND ACC_ID IN (" + 
        "		    SELECT ACC_ID FROM ACCOUNTS ACC " + 
        "               INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "               WHERE LOT.SUB_ID = ? AND SEC_ID = ? " + 
        "		   )";*/


    /*
     * Cancela los movimientos de limpieza generados en periodos anteriores y no fueron pagados
     * 
     * @param subsistema
     * @param sector
     * @throws SQLException
     
    public static void cancelaMovimientosLimpieza(String subsistema, 
                                                  String sector) throws SQLException {

        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_MONTO_CANCELADO_POR_SISTEMA));
        lParams.add(new Long(Constants.CON_ID_LIMPIEZA));
        lParams.add(new Long(Constants.STATUS_MONTO_CANCELADO_POR_SISTEMA));
        lParams.add(new Long(Constants.STATUS_PAGADO));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));

        Connection con = null;
        try {
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION,Constants.DRIVER);
            DataAccessObject.executeUpdate(UPDATE_MOVEMENTS_LIMPIEZA, lParams, 
                                           con, new ConnectorVO());
            con.commit();
        } catch (SQLException e) {
            con.rollback();
            log.error(e.getMessage());
            throw e;
        } finally {
            con.close();
        }
    }*/
    
    /*
    private static final String GET_LIMPIEZA = 
        "SELECT ACC_ID,CP.CCC_PERIOD,AMOUNT_TOTAL,INVOICE_ID,AMOUNT_UPDATED_DATE " + 
        "FROM DETAIL_SYSTEM2 DS " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = DS.SUB_ID AND CP.SEC_ID = DS.SEC_ID) " + 
        "INNER JOIN MOVEMENTS MOV ON (MOV.ACC_ID = DS.ACC_ID AND MOV.MOV_APPLY_PERIOD = CP.CCC_PERIOD AND INVOICE_ID IS NOT NULL AND INVOICE_ID > 0) " + 
        "WHERE DS.SUB_ID = ? AND DS.SEC_ID = ? " + 
        "GROUP BY ACC_ID,CP.CCC_PERIOD,AMOUNT_TOTAL,INVOICE_ID,AMOUNT_UPDATED_DATE ";
    */
    // /*AMOUNT_TOTAL > 0 AND*/  quitar los /* */  para que solo tome los saldos mayores a cero

    /*
     * Hace una búsqueda por subsistema, sector que trae los totales que se deben de limpieza por cada cuenta y los asocia a los movimientos generados
     * para el periodo corriente
     * 
     * @param subsistema
     * @param sector
     * @return
     * @throws SQLException
     
    public static List getLimpieza(String subsistema, 
                                   String sector) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));

        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_LIMPIEZA, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add((LimpiezaVO)LimpiezaVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            throw e;
        }
        return lRet;
    }*/
    
    /*
    private static final String INSERT_HIS_MOVEMETS_SYSTEM2 = 
        "INSERT INTO HIS_MOVEMENTS_SYSTEM2 " + 
        "(ACC_ID,MOV_APPLY_PERIOD,RATE,MOV_DATE,MOV_AMOUNT,MOV_AMOUNT_LAG," + 
        "MOV_AMOUNT_FINE,MOV_AMOUNT_GRANT_1,MOV_AMOUNT_GRANT_2,MOV_AMOUNT_DISCOUNT,MOV_TOTAL," + 
        "MOVS_ID,MOV_AMOUNT_PAID,INVOICE_ID,CLN_ID,MOV_ID," + 
        "CREATED_DATETIME,CREATED_USER,LAST_UPDATE_DATETIME,LAST_UPDATE_USER) " + 
        "SELECT ACC_ID,CCC_PERIOD,RATE,MOV_DATE,AMOUNT_CURR_PERIOD,AMOUNT_LAG," + 
        "OTHER_AMOUNTS,RATE_BONUS,INSEN_BONUS,LAG_BONUS+SURCHARGES_BONUS+FINES_BONUS,AMOUNT_TOTAL," + 
        "MOVS_ID,MOV_AMOUNT_PAID,INVOICE_ID,CLN_ID,MOV_ID," + 
        "MOV.CREATED_DATETIME,MOV.CREATED_USER,MOV.LAST_UPDATE_DATETIME,MOV.LAST_UPDATE_USER " + 
        "FROM DETAIL_SYSTEM2 DS " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = DS.SUB_ID AND CP.SEC_ID = DS.SEC_ID) " + 
        "INNER JOIN MOVEMENTS MOV ON (MOV.ACC_ID = DS.ACC_ID AND MOV.MOV_APPLY_PERIOD = CP.CCC_PERIOD AND MOV.CON_ID = ?) " + 
        "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = DS.ACC_ID) " + 
        "WHERE AMOUNT_TOTAL > 0 AND DS.SUB_ID = ? AND DS.SEC_ID = ? " + 
        "GROUP BY ACC_ID,CON_ID,CCC_PERIOD,RATE,MOV_DATE,AMOUNT_CURR_PERIOD,AMOUNT_LAG,OTHER_AMOUNTS," + 
        "RATE_BONUS,INSEN_BONUS,LAG_BONUS+SURCHARGES_BONUS+FINES_BONUS,AMOUNT_TOTAL,MOVS_ID,MOV_AMOUNT_PAID,INVOICE_ID,CLN_ID,MOV_ID,MOV_ID," + 
        "MOV.CREATED_DATETIME,MOV.CREATED_USER,MOV.LAST_UPDATE_DATETIME,MOV.LAST_UPDATE_USER ";
    */
    /*
     * Hace una inserción en HIS_MOVEMENTS_SYSTEM2 con los movimientos que se generaron de limpieza pero con un detalle mas especifico,
     * con las bonificaciones, rezago, etc.
     * 
     * @param subsistema
     * @param sector
     * @param con
     * @throws SQLException
     
    public static void insertaHistoricoMovimientoLimpieza(String subsistema, 
                                                          String sector, 
                                                          Connection con) throws SQLException {

        List lParams = new ArrayList();
        lParams.add(new Long(Constants.CON_ID_LIMPIEZA));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));


        try {

            DataAccessObject.executeUpdate(INSERT_HIS_MOVEMETS_SYSTEM2, 
                                           lParams, con, new ConnectorVO());
            con.commit();
        } catch (SQLException e) {
            throw e;
        }
    }*/

    private static final String INSERT_HIS_MOVEMENTS_SQL = 
        "insert into /*+ append */ HIS_MOVEMENTS " + 
        "(ACC_ID,MOV_ID,MOV_DATE,MOV_APPLY_PERIOD,CON_ID,MOV_QUANTITY,MOV_PRICE,MOV_SUBTOTAL,MOV_AMOUNT_PAID,MOVS_ID," + 
        "MOV_AMOUNT_DISCOUNT,MOV_AMOUNT_TAX1,MOV_PERCENT_TAX1,MOV_AMOUNT_TAX2,MOV_PERCENT_TAX2,MOV_AMOUNT_TAX3,MOV_PERCENT_TAX3," + 
        "MOV_TOTAL,MOV_DESCRIPTION,MOV_ID_ASOC,CREATED_DATETIME,CREATED_USER,LAST_UPDATE_DATETIME,LAST_UPDATE_USER," + 
        "INVOICE_ID,SUBSIDY_ID,MOV_SUBSIDY_AMOUNT,CLN_ID,INVOICE_PERIOD, APPLY_INVOICE_ID, RAN_ID) " + 
        "SELECT " + 
        "MOV.ACC_ID,MOV.MOV_ID,MOV.MOV_DATE,MOV_APPLY_PERIOD,MOV.CON_ID,MOV.MOV_QUANTITY,MOV.MOV_PRICE,MOV.MOV_SUBTOTAL,MOV.MOV_AMOUNT_PAID,MOV.MOVS_ID," + 
        "MOV.MOV_AMOUNT_DISCOUNT,MOV_AMOUNT_TAX1,MOV.MOV_PERCENT_TAX1,MOV_AMOUNT_TAX2,MOV.MOV_PERCENT_TAX2,MOV_AMOUNT_TAX3,MOV.MOV_PERCENT_TAX3," + 
        "MOV.MOV_TOTAL,MOV_DESCRIPTION,MOV.MOV_ID_ASOC,MOV.CREATED_DATETIME,MOV.CREATED_USER,MOV.LAST_UPDATE_DATETIME,MOV.LAST_UPDATE_USER," +
        "NVL(MOV.INVOICE_ID, INV.INVOICE_ID) INVOICE_ID," + 
        "MOV.SUBSIDY_ID,MOV.MOV_SUBSIDY_AMOUNT,ACC.CLN_ID,CP.CCC_PERIOD, " +
        "( SELECT MAX(INVOICE_ID) INVOICE_ID FROM HIS_INVOICE WHERE ACC_ID = MOV.ACC_ID) APPLY_INVOICE_ID, MOV.RAN_ID " + 
        "FROM MOVEMENTS MOV " + 
        "INNER JOIN ACCOUNTS       ACC ON (ACC.ACC_ID = MOV.ACC_ID ) " + 
        "INNER JOIN LOTS           LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD  CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "INNER JOIN HIS_INVOICE INV ON (INV.ACC_ID = MOV.ACC_ID AND INV.ccc_period = CP.CCC_PERIOD) " + 
        //"WHERE (LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND MOV.MOVS_ID IN (?,?,?,?) AND MOV.MOV_APPLY_PERIOD = CP.CCC_PERIOD AND MOV.CON_ID <> ?) " + 
        "WHERE (LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND MOV.MOVS_ID IN (?,?,?,?) AND MOV.MOV_APPLY_PERIOD = CP.CCC_PERIOD) " + 
        //"OR    (LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND MOV.MOVS_ID IN (?,?)   AND MOV.MOV_APPLY_PERIOD < CP.CCC_PERIOD AND MOV.CON_ID <> ?) ";
        "OR    (LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND MOV.MOVS_ID IN (?,?)   AND MOV.MOV_APPLY_PERIOD < CP.CCC_PERIOD) ";

    /**
     * 
     * Hace una busqueda de todos los movimientos no pagados y los subsidiados unicamente del periodo actual 
     * generados para determinado Subsistema-Sector 
     * Descuenta los centavos de dichos movimientos y los carga en el siguiente periodo 
     * Inserta en la tabla HIS_MOVEMENTS los movimientos de el periodo actual de el subsistema-sector especificado 
     * Inserta en la tabla DT_REPORTS los parametros que se utilizaran para realizar la impresion de los recibos
     * 
     * @param subsistema
     * @param sector
     * @param con Conexion hacia la BD
     * @return Regresa el Id con
     * @throws SQLException
     */
    public static void insertHisMovements(String subsistema, String sector, 
                                          Connection con) throws SQLException {

        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDADO_POR_SUBSIDIO));
        lParams.add(new Long(Constants.STATUS_PAGADO));
        //lParams.add(new Long(Constants.CON_ID_LIMPIEZA));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        //lParams.add(new Long(Constants.CON_ID_LIMPIEZA));
        try {

            DataAccessObject.executeUpdate(INSERT_HIS_MOVEMENTS_SQL, lParams, 
                                           con, new ConnectorVO());

        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }

        //   }
    }
    
    private static final String INSERT_HIS_MOVEMENTS_ACC_SQL =
        "insert into /*+ append */ HIS_MOVEMENTS " + 
        "(ACC_ID,MOV_ID,MOV_DATE,MOV_APPLY_PERIOD,CON_ID,MOV_QUANTITY,MOV_PRICE,MOV_SUBTOTAL,MOV_AMOUNT_PAID,MOVS_ID," + 
        "MOV_AMOUNT_DISCOUNT,MOV_AMOUNT_TAX1,MOV_PERCENT_TAX1,MOV_AMOUNT_TAX2,MOV_PERCENT_TAX2,MOV_AMOUNT_TAX3,MOV_PERCENT_TAX3," + 
        "MOV_TOTAL,MOV_DESCRIPTION,MOV_ID_ASOC,CREATED_DATETIME,CREATED_USER,LAST_UPDATE_DATETIME,LAST_UPDATE_USER," + 
        "INVOICE_ID,SUBSIDY_ID,MOV_SUBSIDY_AMOUNT,CLN_ID,INVOICE_PERIOD, APPLY_INVOICE_ID, RAN_ID) " + 
        "SELECT MOV.ACC_ID, MOV.MOV_ID, MOV.MOV_DATE, MOV_APPLY_PERIOD, MOV.CON_ID, " + 
        "       MOV.MOV_QUANTITY, MOV.MOV_PRICE, MOV.MOV_SUBTOTAL, MOV.MOV_AMOUNT_PAID, " + 
        "       MOV.MOVS_ID, MOV.MOV_AMOUNT_DISCOUNT, MOV_AMOUNT_TAX1, " + 
        "       MOV.MOV_PERCENT_TAX1, MOV_AMOUNT_TAX2, MOV.MOV_PERCENT_TAX2, " + 
        "       MOV_AMOUNT_TAX3, MOV.MOV_PERCENT_TAX3, MOV.MOV_TOTAL, MOV_DESCRIPTION, " + 
        "       MOV.MOV_ID_ASOC, MOV.CREATED_DATETIME, MOV.CREATED_USER, " + 
        "       MOV.LAST_UPDATE_DATETIME, MOV.LAST_UPDATE_USER, " +
        "       NVL(MOV.INVOICE_ID, INV.INVOICE_ID) INVOICE_ID, " + 
        "       MOV.SUBSIDY_ID, MOV.MOV_SUBSIDY_AMOUNT, ACC.CLN_ID, CP.CCC_PERIOD, ? , RAN_ID " + 
        "  FROM MOVEMENTS MOV INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = MOV.ACC_ID) " + 
        "       INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "       /*INNER JOIN CURRENT_PERIOD CP " + 
        "       ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID)*/ " + 
        "       INNER JOIN (SELECT ? CCC_PERIOD FROM DUAL) CP " + 
        "       ON (1=1) " + 
        "       INNER JOIN HIS_INVOICE INV " + 
        "       ON (INV.ACC_ID = MOV.ACC_ID AND INV.CCC_PERIOD = CP.CCC_PERIOD) " + 
        " WHERE (     " + 
        "        1=1 " + 
        "        /*AND LOT.SUB_ID = :SUB_ID AND LOT.SEC_ID = :SEC_ID*/ " + 
        "        AND ACC.ACC_ID = ? " + 
        "        AND MOV.MOVS_ID IN (?, ?, ?, ?) " + 
        "        AND MOV.MOV_APPLY_PERIOD = CP.CCC_PERIOD " + 
        "       ) " + 
        "    OR (     " + 
        "        1=1 " + 
        "        /*AND LOT.SUB_ID = :SUB_ID AND LOT.SEC_ID = :SEC_ID*/ " + 
        "        AND ACC.ACC_ID = ? " + 
        "        AND MOV.MOVS_ID IN (?, ?) " + 
        "        AND MOV.MOV_APPLY_PERIOD < CP.CCC_PERIOD " + 
        "       )";
    
    /**
     * 
     * Hace una busqueda de todos los movimientos no pagados y los subsidiados unicamente del periodo actual 
     * generados para determinada cuenta.
     * Descuenta los centavos de dichos movimientos y los carga en el siguiente periodo 
     * Inserta en la tabla HIS_MOVEMENTS los movimientos de el periodo actual de la cuenta especificada
     * Inserta en la tabla DT_REPORTS los parametros que se utilizaran para realizar la impresion del recibo
     * 
     * @autor Miguel Aguilar: Solo se le hizo adecuacion a UNA CUENTA del desarrollo de Luis Angel.
     * @param accId cuenta a filtrar
     * @param con Conexion hacia la BD
     * @return Regresa el Id con
     * @throws SQLException
     */
    public static void insertHisMovementsAcc(String accId, String periodo, String lInvoiceId, Connection con) throws SQLException {

        List lParams = new ArrayList();
        lParams.add(lInvoiceId);
        lParams.add(periodo);
        lParams.add(new Long(Long.parseLong(accId)));;
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDADO_POR_SUBSIDIO));
        lParams.add(new Long(Constants.STATUS_PAGADO));
        //lParams.add(new Long(Constants.CON_ID_LIMPIEZA));
        lParams.add(new Long(Long.parseLong(accId)));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        //lParams.add(new Long(Constants.CON_ID_LIMPIEZA));
        int i = 0;
        try {

            i = DataAccessObject.executeUpdate(INSERT_HIS_MOVEMENTS_ACC_SQL, lParams, 
                                           con, new ConnectorVO());
            

        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }

        //   }
    }
    
    

    private static final String CUENTAS_FACTURADAS_SQL = 
        "SELECT COUNT(*) LS_INVOICED FROM HIS_INVOICE HI " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = HI.SUB_ID AND CP.SEC_ID = HI.SEC_ID) " + 
        "WHERE HI.SUB_ID = ? AND HI.SEC_ID = ? AND HI.CCC_PERIOD = CP.CCC_PERIOD ";

    /**
     * @return Regresa el numero de cuentas facturadas para el periodo actual
     */
    public static

    long getInvoicedAccounts(long subsistema, long sector) {
        long valor = 0;
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));

        try {
            lTmp = 
DataAccessObject.select(CUENTAS_FACTURADAS_SQL, lParams, null, 
                        new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el numero de cuentas facturadas");
        }

        if (lTmp.size() != 0)
            valor = 
                    ((Double)((HashMap)lTmp.get(0)).get("LS_INVOICED")).longValue();

        return valor;
    }

    private static final String GET_MAX_UPDATE_DAYS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_UPDATE_DAYS'";

    /**
     * Busca en la tabla de Parametros Generales el MAX_UPDATE_DAYS
     * 
     * @return regresa el valor del MAX_UPDATE_DAYS
     */
    public static long getMaxUpdateDays() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MAX_UPDATE_DAYS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_UPDATE_DAYS", e);
        }

        return (long)valor;
    }

    /*private static final String GET_MAX_ACC_WITHOUT_LIMP_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_ACC_WITHOUT_LIMP'";*/

    /**
     * Busca en la tabla de Parametros Generales el MAX_ACC_WITHOUT_LIMP
     * 
     * @return regresa el valor del MAX_ACC_WITHOUT_LIMP
     */
    /*public static long getMaxAccountsWithoutLimp() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MAX_ACC_WITHOUT_LIMP_SQL, null, 
                                        new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_ACC_WITHOUT_LIMP", e);
        }

        return (long)valor;
    }*/
    private static final String GET_DUE_SYSTEM1_SQL = 
        "SELECT ACC_ID,DUE_MONTHS,TOTAL_DUE FROM DUE_LAST_SYSTEM1 WHERE ACC_ID IN ( ? ";

    /**
     * @return Regresa una Lista 
     */
    public static

    List getLegalVOList(List lParams, UserSession user, 
                        Connection con) throws SQLException {
        //
        for (int i = 0; i < lParams.size(); i++) {
            for (int j = lParams.size() - 1; j >= 0; j--) {
                if (((Long)lParams.get(i)).longValue() == 
                    ((Long)lParams.get(j)).longValue()) {
                    if (i != j)
                        lParams.remove(j);
                }
            }
        }
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

        List lRet = new ArrayList();
        String query = GET_DUE_SYSTEM1_SQL;
        for (int i = 0; i < lParams.size(); i++) {
            if (i > 0) {
                query += ",? ";
            }
        }

        try {

            for (Iterator i = 
                 DataAccessObject.select(query + ")", lParams, con, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                HashMap hmTmp = (HashMap)i.next();
                long meses = ((Double)hmTmp.get("DUE_MONTHS")).longValue();
                double total = ((Double)hmTmp.get("TOTAL_DUE")).doubleValue();
                long cuenta = ((Double)hmTmp.get("ACC_ID")).longValue();
                LegalDO legalRow = new LegalDO();
                Date dNow = new Timestamp(System.currentTimeMillis());
                legalRow.setAccId(cuenta);
                legalRow.setCreatedDateTime(dNow);
                legalRow.setCreatedUser(user.getUserId());
                legalRow.setLastUpdateDateTime(dNow);
                legalRow.setLastUpdateUser(user.getUserId());
                legalRow.setDueMonths(meses);
                legalRow.setTotalDue(total);
                legalRow.setStatus(Constants.ACTIV);
                lRet.add(legalRow);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los meses y el total de la deuda");
            throw e;
        }

        return lRet;
    }
    
    public static void getCuentaSinConsumoList(List cuentasSinConsumo,UserSession user,Date fecha,Connection con) throws SCAException,SQLException {
        //eliminamos las cuentas repetidas de la lista
        for (int i = 0; i < cuentasSinConsumo.size(); i++) {
            for (int j = cuentasSinConsumo.size() - 1; j >= 0; j--) {
                if (((Long)cuentasSinConsumo.get(i)).longValue() == 
                    ((Long)cuentasSinConsumo.get(j)).longValue()) {
                    if (i != j)
                        cuentasSinConsumo.remove(j);
                }
            }
        }
        for(int i=0;i<cuentasSinConsumo.size();i++){
            int iRet=0;
            long accId = Long.parseLong(cuentasSinConsumo.get(i).toString());
            //validamos que no existan ordenes de micromedicion pendientes o sin terminar
            MicromedicionDO doRow = (MicromedicionDO)buildRowForInsertMicro(accId,fecha,user);
            if(doRow!=null){
                iRet = MicromedicionDAO.insert(doRow,con);
            }
        }
    }
    
    private static DataObject buildRowForInsertMicro(long accId,Date dNow,UserSession user) throws SCAException {
        MicromedicionDO doRow = new MicromedicionDO();
        String sTmp = null;
        doRow.setCreatedUser(user.getUserId());
        doRow.setOriginDep(user.getDepartment());
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setInsertDate(dNow);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setCreatedDatetime(dNow);
        doRow.setStatus(Constants.POR_IMPRIMIR);
        MicromedicionVO voFilter = new MicromedicionVO();
        voFilter.setAccId(accId);
        MicromedicionVO doTmp = findCuenta(voFilter);
            
        if ((sTmp = doTmp.get("IND_ID").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisIndId((long)Double.parseDouble(doTmp.get("IND_ID").toString()));
        if ((sTmp = doTmp.get("ACC_DIAMETER").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisAccDiameter((long)Double.parseDouble(doTmp.get("ACC_DIAMETER").toString()));
        if ((sTmp = doTmp.get("AVERAGE_CONSUMPTION").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisAverageConsumption((long)Double.parseDouble(doTmp.get("AVERAGE_CONSUMPTION").toString()));
        if ((sTmp = doTmp.get("CLN_ID").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisClnId((long)Double.parseDouble(doTmp.get("CLN_ID").toString()));
        if ((sTmp = doTmp.get("M1_LECT_LECTURE").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisLecture((long)Double.parseDouble(doTmp.get("M1_LECT_LECTURE").toString()));
        if (doTmp.get("LECT_DATE") != null)
            doRow.setHisLectureDate((Date)doTmp.get("LECT_DATE"));
        if ((sTmp = doTmp.get("M2_LECT_LECTURE").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisLecturePrev((long)Double.parseDouble(doTmp.get("M2_LECT_LECTURE").toString()));
        if ((sTmp = doTmp.get("LOT_ID").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisLotId((long)Double.parseDouble(doTmp.get("LOT_ID").toString()));
        if ((sTmp = doTmp.get("ACC_MBR_ID").toString()) != null && 
            sTmp.length() != 0)
            {
                if(doTmp.getAccMbrId()>-1)
                    doRow.setHisMbrId((long)Double.parseDouble(doTmp.get("ACC_MBR_ID").toString()));
            }
        if ((sTmp = doTmp.get("RTE_ID").toString()) != null && 
            sTmp.length() != 0)
            doRow.setHisRteId((long)Double.parseDouble(doTmp.get("RTE_ID").toString()));
        if (doTmp.get("ACC_MET_ID") != null)
            doRow.setHisMetId(doTmp.get("ACC_MET_ID").toString());
            
            doRow.setAccId(accId);

            doRow.setAnomaly(Constants.SIN_SIN_CONSUMO_6_MESES_ANM_ID);//la anomalia es sin consumo 6 meses
            doRow.setJobId(Constants.JOBID_RETIRA_MED);//el trabajo es retiro de medidor

        if (MicromedicionMngr.getValConditioning(doRow.getAccId()) > 
            0) { //validamos de que la cuenta este condicionada
            return null;
        } else { // si no esta condicionada
            //validamos la condicion que para generar una orden de micromedicion la cuenta no
            //debe de tener otras ordenes de micromedicion en estatus de 
            //POR_IMPRIMIR, EN_CAMPO, PREORDEN O ACLARACIONES
            if (!MicromedicionMngr.micromedicionStatusValidate(doRow.getAccId())) {

                try {
                    doRow.setMicId(MicromedicionDAO.getMicId());
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                return doRow;
            } else { // de lo contrario regresamos nulo
                return null;
            }
        }
    }
    
    
    private static final String GET_INVOICES_PATH_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'FACT_INVOICES_PATH'";

    /**
     * @return Regresa la ruta de la cual seran leidos los archivos de lecturas
     */
    public static String getPathInvoices() {
        List lTmp = new ArrayList();
        try {
            lTmp = 
    DataAccessObject.select(GET_INVOICES_PATH_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el Path para guardar las facturas emitidas de la tabla de General Parameters");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return "/";
    }
    
    private static final String UPDATE_LECTURES_SUMMARY =             
            "UPDATE LECTURES_SUMMARY " + 
            "SET MOVEMENTS_CUENTAS = " + 
            "( " + 
            "select count(acc_id) CUENTAS from ( " + 
            "select m.acc_id from movements m " + 
            "inner join accounts a on (a.acc_id = m.acc_id) " + 
            "inner join lots l on (l.lot_id = a.lot_id) " + 
            "inner join cat_concepts con on (con.con_id = m.con_id) " + 
            "inner join cat_concepts_groups ccg on (ccg.cong_id = con.cong_id) " + 
            "where l.sub_id = ? and l.sec_id = ? and m.mov_apply_period = ? AND " + 
            "m.created_user = ? and trunc(m.created_datetime) = ? and ccg.cong_id not in (?,?,?) " + 
            "group by m.acc_id " + 
            ")" + 
            ")" + 
            "WHERE SUB_ID = ? AND SEC_ID = ? AND CCAL_ID = ? ";

    /**
     * @return Regresa la ruta de la cual seran leidos los archivos de lecturas
     */
    public static void updateLecturesSummary(List lParams) {
        try {
            DataAccessObject.executeUpdate(UPDATE_LECTURES_SUMMARY,lParams,null,new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el Path para guardar las facturas emitidas de la tabla de General Parameters");
        }
    }
    
    private static final String GET_CURRENT_PERIOD_ACC = 
        "SELECT CP.CCC_PERIOD " + 
        "  FROM ACCOUNTS A, LOTS L, CURRENT_PERIOD CP " + 
        " WHERE 1 = 1 " + 
        "   AND A.LOT_ID = L.LOT_ID " + 
        "   AND L.SUB_ID = CP.SUB_ID " + 
        "   AND L.SEC_ID = CP.SEC_ID " + 
        "   AND A.ACC_ID = ?";

    /**
     * Funcion que obtiene el periodo actual
     * 
     * @autor Miguel Aguilar
     * @param accId cuenta a filtrar
     * @return Strin de periodo Actual
     * @throws SQLException
     */
    public static String getCurrentPeriodAcc(String accId)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(accId);
        return (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD_ACC, lParams, null, new ConnectorVO()).get(0)).get("CCC_PERIOD");
    }
    
    public static void generateComprobanteFiscalDigital(List hInvoiceRegs,long lNumberProcess, Connection conGlobal) throws SQLException, FileNotFoundException, Exception {
    
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        List lParametrosGenerales = new ArrayList();
        lParametrosGenerales = GeneracionFacturacionMngr.getParametrosGeneracionFactura(conGlobal);
        HashMap map = new HashMap();
        map = (HashMap)lParametrosGenerales.iterator().next();
        for(int i=0;i<hInvoiceRegs.size();i++){
            String res="";
            //extraemos la secuencia del folio para el SAT
            long seqFolioSAT = getSeqFolioSAT(null);
            HisInvoiceDO doTmp = (HisInvoiceDO)hInvoiceRegs.get(i);
            String xmlHeader1 = "";
            String xmlHeader2 = "";
            String xmlBody = "";
            String xmlFooter = "";
            String cadenaOriginal="";
            String cadenaHeader="";
            String cadenaBody="";
            String cadenaFooter="";
            String sDigitalSeal="";
            FacturacionVO voHeaderFooter = new FacturacionVO();
            List lHeaderFooter = new ArrayList();
            List lBody = new ArrayList();
            lHeaderFooter = getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            if(lHeaderFooter.size()>0)
                voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
            //voHeaderFooter = (FacturacionVO)getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal).get(0);
            lBody = getDatosBody(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            xmlHeader1 = getXMLHeaderString(voHeaderFooter,formatoFecha,seqFolioSAT);
            xmlHeader2 = getXMLHeader2String(voHeaderFooter,map);
            xmlBody=getXMLBodyString(lBody);
            xmlFooter = getXMLFooterString(lHeaderFooter);
            cadenaHeader = getCadenaOriginalHeaderString(voHeaderFooter,formatoFecha,map,seqFolioSAT);
            cadenaBody = getCadenaOriginalBodyString(lBody);
            cadenaFooter = getCadenaOriginalFooterString(lHeaderFooter); 
            cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter;
            
            //Falta el parametro general de digestion
            sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal,GeneracionFacturacionMngr.getPasswordKey(),GeneracionFacturacionMngr.getFileNameKeyPath(),null);
            //log.debug("xml->"+xmlHeader1+sDigitalSeal+xmlHeader2+xmlBody+xmlFooter+"<-");
            //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
            res=executeXmlInvoiceProcess(doTmp.getInvoiceId(),xmlHeader1,xmlHeader2,xmlBody,xmlFooter,cadenaOriginal,sDigitalSeal,lNumberProcess,conGlobal,doTmp.getAccId(),doTmp.getPeriod(),seqFolioSAT);
            if(!"1".equals(res))
                throw new SQLException(res);
        }
    
    }

    /**
     * Funcion que crea el comprobante fiscal de facturacion electronica.
     * Version funcional para varias series de folios configurados por SUB-SEC
     * 
     * @param hInvoiceRegs
     * @param lNumberProcess
     * @param conGlobal
     * @throws SQLException
     * @throws FileNotFoundException
     */
    public static void generateComprobanteFiscalDigitalSubSec(List hInvoiceRegs,long lNumberProcess, Date dNow, Connection conGlobal) throws SQLException, FileNotFoundException, SCAException,Exception {
        if(hInvoiceRegs.size() < 1)
            return;
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        List lParametrosGenerales = new ArrayList();
        //Obtiene el primer dato a facturar para obtener el subsistema-sector
        HisInvoiceDO doBase = (HisInvoiceDO)hInvoiceRegs.get(0);
        //Obtiene los parametros generales para usar en la factura
        lParametrosGenerales = GeneracionFacturacionMngr.getParametrosGeneracionFacturaSubSec(doBase.getSubId(), doBase.getSecId(), conGlobal);
        //Obtiene la informacion de los folios que puede utilizar
        List lFoliosSAT = getFoliosFE(doBase.getSubId(), doBase.getSecId());
        int lFolioIndex = 0;
        
        HashMap hmParamGen = new HashMap();
        hmParamGen = (HashMap)lParametrosGenerales.iterator().next();
        for(int i=0;i<hInvoiceRegs.size();i++){
            String res="";
            
            
            //long seqFolioSAT = getSeqFolioSAT(null);
            HashMap hmTmp = getSeqFolioSAT(lFoliosSAT, lFolioIndex, dNow, null);
            //extraemos la secuencia del folio para el SAT
            long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
            lFolioIndex = ((Integer)hmTmp.get("serieIndex")).intValue();

            HisInvoiceDO doTmp = (HisInvoiceDO)hInvoiceRegs.get(i);
            String xmlHeader1 = "";
            String xmlHeader2 = "";
            String xmlBody = "";
            String xmlFooter = "";
            String cadenaOriginal="";
            String cadenaHeader="";
            String cadenaBody="";
            String cadenaFooter="";
            String sDigitalSeal="";
            FacturacionVO voHeaderFooter = new FacturacionVO();
            List lHeaderFooter = new ArrayList();
            List lBody = new ArrayList();
            
            lHeaderFooter = getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            
            if(lHeaderFooter.size()>0)
                voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
            
            //Añade al voHeaderFooter los datos necesarios de la serie en uso
            CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
            voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
            voHeaderFooter.setSerieName( doSerie.getSerieName() );
            voHeaderFooter.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
            
            //voHeaderFooter = (FacturacionVO)getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal).get(0);
            lBody = getDatosBody(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            /* QUITAR */
              String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
              xmlHeader1 = getXMLHeaderCerString(voHeaderFooter,formatoFecha,seqFolioSAT, cerString);
            
            /* QUITAR */
            //xmlHeader1 = getXMLHeaderString(voHeaderFooter,formatoFecha,seqFolioSAT);
            //FIXME Validar cambios
            xmlHeader2 = getXMLHeader2String(voHeaderFooter,hmParamGen);
            xmlBody=getXMLBodyString(lBody);
            xmlFooter = getXMLFooterString(lHeaderFooter);
            //FIXME Validar cambios
            cadenaHeader = getCadenaOriginalHeaderString(voHeaderFooter,formatoFecha,hmParamGen,seqFolioSAT);
            cadenaBody = getCadenaOriginalBodyString(lBody);
            cadenaFooter = getCadenaOriginalFooterString(lHeaderFooter); 
            cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter;
            
            //Se omite la consulta de la contraseña del .key y del path del .key
            //sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal,GeneracionFacturacionMngr.getPasswordKey(),GeneracionFacturacionMngr.getFileNameKeyPath());
            sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
            
            //log.debug("xml->"+xmlHeader1+sDigitalSeal+xmlHeader2+xmlBody+xmlFooter+"<-");
            //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
            res=executeXmlInvoiceSubSec(doTmp.getInvoiceId(),xmlHeader1,xmlHeader2,xmlBody,xmlFooter,cadenaOriginal,sDigitalSeal,lNumberProcess,conGlobal,doTmp.getAccId(),doTmp.getPeriod(),seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen);
            if(!"1".equals(res))
                throw new SQLException(res);
        }
    
    }
    
    private static final String GET_PARAMETROS_GENERACION_FACTURA_SQL = 
    "SELECT NUMBER_CERTIFICATE, RFC_COMPANY, NOMBRE_EMPRESA, COMPANY_STREET, COMPANY_EXT_NUMBER, COMPANY_REZID_ZONE, COMPANY_CITY, COMPANY_STATE, COMPANY_COUNTRY, COMPANY_CP2 FROM PARAMFACT ";


    /** Funcion que regresa una lista que contiene la consulta de los filtros especificados en la tabla de XXFC.XXFC_CTC_CAT_PARAMETROS.
     * @param con, es la conexion.
     * @return regresa una lista con la consulta de parametros generales utilizados en la generacion de la factura.
     * @throws SQLException, en caso de que ocurra un error.
     */
    public static List getParametrosGeneracionFactura(Connection con) throws SQLException {
        List lParams = new ArrayList();
        /*lParams.add(Constants.NUMBER_CERTIFICATE);
        lParams.add(Constants.RFC_COMPANY);
        lParams.add(Constants.NOMBRE_EMPRESA);
        lParams.add(Constants.COMPANY_STREET);
        lParams.add(Constants.COMPANY_EXT_NUMBER);
        lParams.add(Constants.COMPANY_REZID_ZONE);
        lParams.add(Constants.EXECUTE_CITY);
        lParams.add(Constants.COMPANY_STATE);
        lParams.add(Constants.COMPANY_COUNTRY);
        lParams.add(Constants.COMPANY_CP2);*/
        return DataAccessObject.select(GET_PARAMETROS_GENERACION_FACTURA_SQL, lParams, con, new ConnectorVO());
    }
    
    private static final String GET_PARAM_FACT_SUBSEC = 
    "SELECT  INSYS.RFC_COMPANY, INSYS.NOMBRE_EMPRESA, INSYS.COMPANY_STREET, " + 
    "        INSYS.COMPANY_EXT_NUMBER, INSYS.COMPANY_REZID_ZONE, INSYS.COMPANY_CITY, INSYS.COMPANY_STATE, " + 
    "        INSYS.COMPANY_COUNTRY, COMPANY_CP2, REGIMEN_SAT, FACT_UBICACION, " +
    "        ( SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?  ) DIGESTION_ENCRYPTION " + 
    "FROM INVOICE_SYSTEM INSYS " + 
    "WHERE INSYS.INSYS_ID IN (SELECT INSYS_ID FROM SUB_X_SEC WHERE SUB_ID = ? AND SEC_ID = ?) ";
    
    /** Funcion que regresa una lista que contiene la consulta de los filtros especificados en la tabla 
     *  de XXFC.XXFC_CTC_CAT_PARAMETROS.
     * @sub     subsistema a filtrar
     * @sec     sector a filtrar
     * @param   con, es la conexion.
     * @return  regresa una lista con la consulta de parametros generales utilizados en la generacion de la factura.
     * @throws SQLException, en caso de que ocurra un error.
     */
    public static List getParametrosGeneracionFacturaSubSec(long sub, long sec, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add( Constants.DIGESTION_ENCRYPTION );
        lParams.add( new Long( sub) );
        lParams.add( new Long( sec) );
        return DataAccessObject.select(GET_PARAM_FACT_SUBSEC, lParams, con, new ConnectorVO());
    }

    private static final String GET_XML_HEADER = 
        "select '<?xml version=\"1.0\" encoding=\"UTF-8\"?>'||chr(10) \n" + 
        "    || '<Comprobante xmlns=\"http://www.sat.gob.mx/cfd/2\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/2 http://www.sat.gob.mx/sitio_internet/cfd/2/cfdv2.xsd\" version=\"2.0\" serie=\"'||(SELECT SERIE_NAME\n" + 
        "                                              FROM CFD_SERIES_FOLIOS SER\n" + 
        "                                              WHERE 1 = 1\n" + 
        "                                              AND SER.ORGANIZATION_ID = 1\n" + 
        "                                              GROUP BY SERIE_NAME\n" + 
        "                                             )\n" + 
        "                                             ||'\" folio=\"'\n" + 
        "                                             ||(\n" + 
        "                                                   SELECT MIN(FOLIO_NEXT) FROM \n" + 
        "                                                   ( \n" + 
        "                                                    SELECT TO_NUMBER(FOLIO_NEXT) FOLIO_NEXT  \n" + 
        "                                                    FROM CFD_SERIES_FOLIOS SER \n" + 
        "                                                    WHERE 1 = 1 \n" + 
        "                                                    AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO) \n" + 
        "                                                    AND SER.ORGANIZATION_ID = 1  \n" + 
        "                                                   )"+
        "                                               )||\n";

    public static String getHeaderXML(String formatoFecha) throws SQLException {
        /*List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(Constants.ORG_GNN)));
        lParams.add(new Long(Long.parseLong(Constants.ORG_GNN)));*/
        String sSQL=GET_XML_HEADER+"'\" fecha=\""+formatoFecha+"\" sello=\"' xml_header from dual";
        List lTmp = DataAccessObject.select(sSQL, new ArrayList(), null, new ConnectorVO());
        
        //log.debug("xmlHeader->"+sSQL+"<-");
        
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("XML_HEADER");
        } else
            return null;
    }

    private static final String GET_XML_HEADER2 = 
      "select  '\" noAprobacion=\"'||(\n" + 
                           "                        SELECT SERIE_NUMERO_APROBACION FROM CFD_SERIES_FOLIOS\n" + 
                           "                        WHERE START_FOLIO =\n" + 
                           "                        (\n" + 
                           "                         SELECT MIN(START_FOLIO) FROM \n" + 
                           "                         ( \n" + 
                           "                          SELECT TO_NUMBER(START_FOLIO) START_FOLIO  \n" + 
                           "                          FROM CFD_SERIES_FOLIOS SER \n" + 
                           "                          WHERE 1 = 1 \n" + 
                           "                          AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO) \n" + 
                           "                          AND SER.ORGANIZATION_ID = 1  \n" + 
                           "                         )\n" + 
                           "                        )"+
                           "                       )||'\" anoAprobacion=\"'||(\n" + 
                           "                        SELECT SERIE_ANO_APROBACION FROM CFD_SERIES_FOLIOS\n" + 
                           "                        WHERE START_FOLIO =\n" + 
                           "                        (\n" + 
                           "                         SELECT MIN(START_FOLIO) FROM \n" + 
                           "                         ( \n" + 
                           "                          SELECT TO_NUMBER(START_FOLIO) START_FOLIO  \n" + 
                           "                          FROM CFD_SERIES_FOLIOS SER \n" + 
                           "                          WHERE 1 = 1 \n" + 
                           "                          AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO) \n" + 
                           "                          AND SER.ORGANIZATION_ID = 1  \n" + 
                           "                         )\n" + 
                           "                        )"+
                           "                       )||'\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" noCertificado=\"\'||\n" + 
                           "                       (\n" + 
                           "                          SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
                           "                       )\n" + 
                           "                       ||'\" subTotal=\"'\n" + 
                           "                       ||\n" + 
                           "                       (\n" + 
                           "                                                           SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(AMOUNT,0)),2),'99999990.00')) SUBTOTAL FROM\n" + 
                           "                                                           (\n" + 
                           "                                                           (\n" + 
                           "                                                               SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT \n" + 
                           "                                                               FROM HIS_MOVEMENTS M \n" + 
                           "                                                               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
                           "                                                               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
                           "                                                               WHERE 1=1  \n" + 
                           "                                                               AND INVOICE_PERIOD = ?\n" + 
                           "                                                               AND M.ACC_ID = ? \n" + 
                           "                                                               AND MOV_APPLY_PERIOD = ?  \n" + 
                           "                                                               AND M.CON_ID NOT IN (?) \n" + 
                           "                                                               AND INVOICE_ID = ?\n" + 
                           "                                                           )    \n" + 
                           "                                                           UNION\n" + 
                           "                                                           (   \n" + 
                           "                                                               SELECT SUM(NVL(AMOUNT,0)) AMOUNT\n" + 
                           "                                                               FROM \n" + 
                           "                                                               (\n" + 
                           "                                                                SELECT M.ACC_ID,\n" + 
                           "                                                                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
                           "                                                                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
                           "                                                                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
                           "                                                                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
                           "                                                                , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
                           "                                                                FROM       HIS_MOVEMENTS           M \n" + 
                           "                                                                INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
                           "                                                                INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
                           "                                                                WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ?\n" + 
                           "                                                                  AND\n" + 
                           "                                                                         ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
                           "                                                                         OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
                           "                                                               )\n" + 
                           "                                                           )\n" + 
                           "                                                           )"+
                           "                       )||'\"\' " +
                           "                       ||(SELECT CASE WHEN AMOUNT_DISCOUNT IS NOT NULL\n" + 
                           "                         THEN\n" + 
                           "                            ' descuento=\"'||TRIM(TO_CHAR(NVL(AMOUNT_DISCOUNT,0),'99999990.00'))||'\"'\n" + 
                           "                         END AMOUNT_DISCOUNT\n" + 
                           "                         FROM ACCOUNT_DISCOUNT\n" + 
                           "                         WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ? "+
                           "                        )\n" + 
                           "                       || ' total=\"'\n" + 
                           "                       ||\n" + 
                           "                         (\n" + 
                            "SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM\n" + 
                            "                                                          (\n" + 
                            "                                                           SELECT SUM(NVL(AMOUNT,0)) TOTAL FROM\n" + 
                            "                                                           (\n" + 
                            "                                                               (\n" + 
                            "                                                                   SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT \n" + 
                            "                                                                   FROM HIS_MOVEMENTS M \n" + 
                            "                                                                   INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
                            "                                                                   INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
                            "                                                                   WHERE 1=1  \n" + 
                            "                                                                   AND INVOICE_PERIOD = ?  \n" + 
                            "                                                                   AND M.ACC_ID = ? \n" + 
                            "                                                                   AND MOV_APPLY_PERIOD = ?  \n" + 
                            "                                                                   AND M.CON_ID NOT IN (?) \n" + 
                            "                                                                   AND INVOICE_ID = ?\n" + 
                            "                                                               )    \n" + 
                            "                                                               UNION\n" + 
                            "                                                               (   \n" + 
                            "                                                                   SELECT SUM(NVL(AMOUNT,0)) AMOUNT\n" + 
                            "                                                                   FROM \n" + 
                            "                                                                   (\n" + 
                            "                                                                    SELECT M.ACC_ID,\n" + 
                            "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
                            "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
                            "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
                            "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
                            "                                                                    , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
                            "                                                                    FROM       HIS_MOVEMENTS           M \n" + 
                            "                                                                    INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
                            "                                                                    INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
                            "                                                                    WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ?\n" + 
                            "                                                                      AND\n" + 
                            "                                                                             ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
                            "                                                                             OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
                            "                                                                   )\n" + 
                            "                                                               )\n" + 
                            "                                                          )\n" + 
                            "                                                          UNION\n" + 
                            "                                                          (\n" + 
                            "                                                              SELECT SUM(NVL(TAXES,0)) TOTAL FROM\n" + 
                            "                                                              (                                               \n" + 
                            "                                                                  (  \n" + 
                            "                                                                      SELECT SUM(NVL(TAXES,0)) TAXES FROM\n" + 
                            "                                                                      (\n" + 
                            "                                                                          SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES\n" + 
                            "                                                                          FROM HIS_MOVEMENTS M\n" + 
                            "                                                                          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
                            "                                                                          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
                            "                                                                          WHERE INVOICE_PERIOD = ?\n" + 
                            "                                                                          AND M.ACC_ID = ?\n" + 
                            "                                                                          AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?)\n" + 
                            "                                                                          AND INVOICE_ID = ?\n" + 
                            "                                                                      )\n" + 
                            "                                                                  )\n" + 
                            "                                                                  UNION\n" + 
                            "                                                                  (\n" + 
                            "                                                                    SELECT SUM(NVL(TAXES,0)) TAXES\n" + 
                            "                                                                    FROM \n" + 
                            "                                                                    (\n" + 
                            "                                                                    SELECT M.ACC_ID,\n" + 
                            "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
                            "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
                            "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
                            "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
                            "                                                                    , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
                            "                                                                    FROM       HIS_MOVEMENTS           M \n" + 
                            "                                                                    INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
                            "                                                                    INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
                            "                                                                    WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
                            "                                                                    AND\n" + 
                            "                                                                     ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
                            "                                                                    OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
                            "                                                                    )  \n" + 
                            "                                                                  )\n" + 
                            "                                                              )\n" + 
                            "                                                          )\n" + 
                            "                                                              UNION\n" + 
                            "                                                              (\n" + 
                            "                                                               SELECT -(NVL(AMOUNT_DISCOUNT,0)) TOTAL\n" + 
                            "                                                               FROM ACCOUNT_DISCOUNT\n" + 
                            "                                                               WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ?\n" + 
                            "                                                              )                                             \n" + 
                            "                                                          )"+
                           "                         )\n" + 
                           "                       ||'\" tipoDeComprobante=\"ingreso\">'||chr(10)\n" + 
                           "    ||'<Emisor rfc=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\" nombre=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\">'||chr(10)\n" + 
                           "    ||'<DomicilioFiscal calle=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\" noExterior=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\" colonia=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\" municipio=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\" estado=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\" pais=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\" codigoPostal=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\"/>'||chr(10)\n" + 
                           "    ||' </Emisor>'||chr(10)\n" + 
                           "    ||' <Receptor '"+
                           "||DECODE(\n" + 
                           "                                      \n" + 
                           "                                     ( \n" + 
                           "                                       SELECT C.CLN_RFC  \n" + 
                           "                                       FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                                       WHERE \n" + 
                           "                                       HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                                       A.CLN_ID = C.CLN_ID AND \n" + 
                           "                                       HI.INVOICE_ID = ?\n" + 
                           "                                     ),NULL,NULL,\n" + 
                           "                                     \n" + 
                           "                                     ( \n" + 
                           "                                       SELECT 'rfc=\"'||C.CLN_RFC||'\"' CLN_RFC  \n" + 
                           "                                       FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                                       WHERE \n" + 
                           "                                       HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                                       A.CLN_ID = C.CLN_ID AND \n" + 
                           "                                       HI.INVOICE_ID = ?\n" + 
                           "                                     )\n" + 
                           "                                 )"+
                           "  ||  ' nombre=\"'||\n" + 
                           "                        (\n" + 
                           "                          SELECT C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME \n" + 
                           "                          FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C\n" + 
                           "                          WHERE\n" + 
                           "                          HI.ACC_ID = A.ACC_ID AND\n" + 
                           "                          A.CLN_ID = C.CLN_ID AND\n" + 
                           "                          HI.INVOICE_ID = ?\n" + 
                           "                        )\n" + 
                           "    ||'\">'||chr(10)\n" + 
                           "    ||' <Domicilio  \n' ||" + 
                           "                        (\n" + 
                           "                            SELECT CASE WHEN C.CLN_FISC_STREET IS NOT NULL THEN ' calle=\"'||C.CLN_FISC_STREET||'\"' END CLN_FISC_STREET                      \n" + 
                           "                            FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                            WHERE\n" + 
                           "                            HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                            A.CLN_ID = C.CLN_ID AND \n" + 
                           "                            HI.INVOICE_ID = ?"+
                           "                        )|| \n" + 
                           "                        (\n" + 
                           "                            SELECT CASE WHEN C.CLN_FISC_STREET_NUM IS NOT NULL THEN ' noExterior=\"'||C.CLN_FISC_STREET_NUM||'\"' END CLN_FISC_STREET_NUM                      \n" + 
                           "                            FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                            WHERE\n" + 
                           "                            HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                            A.CLN_ID = C.CLN_ID AND \n" + 
                           "                            HI.INVOICE_ID = ?"+
                           "                        )\n" + 
                           "                        ||\n" +
                           "                         DECODE(\n" + 
                           "                                (\n" + 
                           "                                SELECT C.CLN_FISC_INT_NUM \n" + 
                           "                                FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                                WHERE \n" + 
                           "                                HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                                A.CLN_ID = C.CLN_ID AND \n" + 
                           "                                HI.INVOICE_ID = ?\n" + 
                           "                                ),NULL,NULL,\n" + 
                           "                                (\n" + 
                           "                                 SELECT CLN_FISC_INT_NUM FROM\n" + 
                           "                                 (\n" + 
                           "                                    SELECT ' noInterior=\"'||C.CLN_FISC_INT_NUM||'\"' CLN_FISC_INT_NUM \n" + 
                           "                                    FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                                    WHERE \n" + 
                           "                                    HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                                    A.CLN_ID = C.CLN_ID AND \n" + 
                           "                                    HI.INVOICE_ID = ?\n" + 
                           "                                 )\n" + 
                           "                                )  \n" + 
                           "                                )||"+
                           "                          (SELECT CASE WHEN C.CLN_FISC_RESID_ZONE IS NOT NULL THEN ' colonia=\"'||C.CLN_FISC_RESID_ZONE||'\"' END CLN_FISC_RESID_ZONE\n" + 
                           "                          FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                          WHERE\n" + 
                           "                          HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                          A.CLN_ID = C.CLN_ID AND \n" + 
                           "                          HI.INVOICE_ID = ?)"+
                           "                        ||\n" + 
                           "                          (SELECT CASE WHEN C.CLN_FISC_CITY IS NOT NULL THEN ' municipio=\"'||C.CLN_FISC_CITY||'\"' END CLN_FISC_CITY \n" + 
                           "                          FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                          WHERE\n" + 
                           "                          HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                          A.CLN_ID = C.CLN_ID AND \n" + 
                           "                          HI.INVOICE_ID = ?) ||"+
                           "                         (SELECT CASE WHEN C.CLN_FISC_STATE IS NOT NULL THEN ' estado=\"'||C.CLN_FISC_STATE||'\"' END CLN_FISC_STATE                     \n" + 
                           "                         FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "                         WHERE\n" + 
                           "                         HI.ACC_ID = A.ACC_ID AND \n" + 
                           "                         A.CLN_ID = C.CLN_ID AND \n" + 
                           "                         HI.INVOICE_ID = ?) ||"+
                           "                         ' pais=\"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)||'\"'\n"+
                           "|| (SELECT CASE WHEN C.CLN_FISC_ZIP_CODE IS NOT NULL THEN ' codigoPostal=\"'||C.CLN_FISC_ZIP_CODE||'\"' END CLN_FISC_ZIP_CODE \n" + 
                           "FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
                           "WHERE\n" + 
                           "HI.ACC_ID = A.ACC_ID AND \n" + 
                           "A.CLN_ID = C.CLN_ID AND \n" + 
                           "HI.INVOICE_ID = ?)||'"+
                           "/>'||chr(10)\n" + 
                           "    ||'  </Receptor>'||chr(10) \n" + 
                           "    || ' <Conceptos>'||chr(10) xml_header_2 from dual";

    public static String getHeaderXML2(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();

        lParams.add(new String(Constants.NUMBER_CERTIFICATE));
        //INICIA SUBTOTAL 
        lParams.add(new String(cccPeriod));  
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        //TERMINA SUBTOTAL
        
        //INICIA DESCUENTO
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        //TERMINA DESCUENTO
        
        
        //INICIA TOTAL
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        //TERMINA TOTAL
        
        lParams.add(new String(Constants.RFC_COMPANY));
        lParams.add(new String(Constants.NOMBRE_EMPRESA));
        lParams.add(new String(Constants.COMPANY_STREET));
        lParams.add(new String(Constants.COMPANY_EXT_NUMBER));
        lParams.add(new String(Constants.COMPANY_REZID_ZONE));
        lParams.add(new String(Constants.EXECUTE_CITY));
        lParams.add(new String(Constants.COMPANY_STATE));
        lParams.add(new String(Constants.COMPANY_COUNTRY));
        lParams.add(new String(Constants.COMPANY_CP2));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new String(Constants.COMPANY_COUNTRY));
        lParams.add(new Long(invoiceId));
        
        //log.debug("->"+GET_XML_HEADER2+"<-");
        
        List lTmp = DataAccessObject.select(GET_XML_HEADER2, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("XML_HEADER_2");
        } else
            return "";
    }
    
    
    private static final String GET_XML_BODY = 
    "SELECT CASE WHEN CON_DESCRIPTION IS NOT NULL THEN \n" + 
    "('<Concepto cantidad=\"'||nvl(MOV_QUANTITY,0)||'\" descripcion=\"'||CON_DESCRIPTION||'\" valorUnitario=\"'||TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00'))||'\" importe=\"'||TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00'))||'\"/>'||chr(10)) \n" + 
    "END XML_BODY \n" + 
    "FROM\n" + 
    "(SELECT M.MOV_QUANTITY,CON_DESCRIPTION,M.MOV_PRICE,M.MOV_SUBTOTAL\n" + 
    "	   FROM HIS_MOVEMENTS M\n" + 
    "	   INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
    "       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "	   WHERE INVOICE_PERIOD = ? \n" + 
    "       AND M.ACC_ID = ?\n" + 
    "       AND MOV_APPLY_PERIOD = ? \n" + 
    "       AND M.CON_ID NOT IN (?)\n" + 
    "       AND INVOICE_ID = ?	\n" + 
    "	   ORDER BY acc_id,cong_presentation_order, m.con_id\n" + 
    ")";

    public static String getBodyXML(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        List lTmp = DataAccessObject.select(GET_XML_BODY, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            String sBody = "";
            for(int i=0;i<lTmp.size();i++){
                HashMap hmRow = (HashMap)lTmp.get(i);
                sBody+=(hmRow).get("XML_BODY");
            }
            return sBody;
        }
        else
            return "";
    }

    private static final String GET_XML_BODY_RECARGOS = 
    "SELECT CASE WHEN CONG_DESCRIPTION IS NOT NULL\n" + 
    "THEN\n" + 
    "    '<Concepto cantidad=\"1\" descripcion=\"'||CONG_DESCRIPTION||'\" valorUnitario=\"'||TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) ||'\" importe=\"'||TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) ||'\"/>'||chr(10)\n" + 
    "END\n" + 
    "XML_BODY_RECARGOS        \n" + 
    "FROM (\n" + 
    "        SELECT M.ACC_ID,\n" + 
    "        (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "        NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "        (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "        NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "        ,DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER        \n" + 
    "		FROM       HIS_MOVEMENTS           M \n" + 
    "        INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "        INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "		WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "		AND (\n" + 
    "             (MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "		     OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?))\n" + 
    "            )\n" + 
    "     )\n" + 
    "     GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER\n" + 
    "     ORDER BY CONG_PRESENTATION_ORDER";

    public static String getBodyXMLRecargos(long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        List lTmp = DataAccessObject.select(GET_XML_BODY_RECARGOS, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            String sBody = "";
            for(int i=0;i<lTmp.size();i++){
                HashMap hmRow = (HashMap)lTmp.get(i);
                sBody+=(hmRow).get("XML_BODY_RECARGOS");
            }
            return sBody;
        }
        else
            return "";
    }

    private static final String GET_XML_FOOTER = 
    "    SELECT '</Conceptos>'||CHR(10)||' <Impuestos totalImpuestosTrasladados=\"'\n" + 
    "                                       ||  \n" + 
    "                                        ( \n" + 
    "          SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM\n" + 
    "          (                                               \n" + 
    "              (  \n" + 
    "                  SELECT SUM(NVL(TAXES,0)) TAXES FROM\n" + 
    "                  (\n" + 
    "                      SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES\n" + 
    "                      FROM HIS_MOVEMENTS M\n" + 
    "                      INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
    "                      INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                      WHERE INVOICE_PERIOD = ?\n" + 
    "                      AND M.ACC_ID = ?\n" + 
    "                      AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?)\n" + 
    "                      AND INVOICE_ID = ?\n" + 
    "                  )\n" + 
    "              )\n" + 
    "              UNION\n" + 
    "              (\n" + 
    "                SELECT SUM(NVL(TAXES,0)) TAXES\n" + 
    "                FROM \n" + 
    "                (\n" + 
    "                SELECT M.ACC_ID,\n" + 
    "                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "                , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
    "                FROM       HIS_MOVEMENTS           M \n" + 
    "                INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "                INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "                AND\n" + 
    "                 ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "                OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
    "                )  \n" + 
    "              )\n" + 
    "          )"+
    "                                        )||'\">'\n" + 
    "                                       ||CHR(10)||' <Traslados>'||CHR(10)||'  <Traslado impuesto=\"IVA\" tasa=\"16.00'\n" + 
    //"                                       || \n" + 
    /*"                                        (  \n" + 
    "                                           SELECT CASE WHEN SUM(NVL(AMOUNT,0)) IS NULL\n" + 
    "                                           THEN '0.00'\n" + 
    "                                           ELSE\n" + 
    "                                           TRIM(TO_CHAR((ROUND(NVL(SUM(NVL(TOTAL,0)),0) / NVL(SUM(NVL(AMOUNT,0)),0),2)-1)*100,'99999990.00'))\n" + 
    "                                           END    \n" + 
    "                                           IVA FROM \n" + 
    "                                           ( \n" + 
    "                                               SELECT NVL(MOV_SUBTOTAL,0) AMOUNT, NVL(MOV_TOTAL,0) TOTAL  \n" + 
    "                                               FROM HIS_MOVEMENTS M \n" + 
    "                                               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
    "                                               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "                                               WHERE 1=1  \n" + 
    "                                               AND INVOICE_PERIOD = ?  \n" + 
    "                                               AND M.ACC_ID = ?\n" + 
    "                                               AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                               AND M.CON_ID NOT IN (?) \n" + 
    "                                               AND INVOICE_ID = ?    \n" + 
    "                                               ORDER BY ACC_ID,CONG_PRESENTATION_ORDER, M.CON_ID\n" + 
    "                                           )"+
    "                                        ) \n" + */
    "                                        || \n" + 
    "                                        '\" importe=\"' \n" + 
    "                                        ||  \n" + 
    "                                            ( \n" + 
    "          SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM\n" + 
    "          (                                               \n" + 
    "              (  \n" + 
    "                  SELECT SUM(NVL(TAXES,0)) TAXES FROM\n" + 
    "                  (\n" + 
    "                      SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES\n" + 
    "                      FROM HIS_MOVEMENTS M\n" + 
    "                      INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
    "                      INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                      WHERE INVOICE_PERIOD = ?\n" + 
    "                      AND M.ACC_ID = ?\n" + 
    "                      AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?)\n" + 
    "                      AND INVOICE_ID = ?\n" + 
    "                  )\n" + 
    "              )\n" + 
    "              UNION\n" + 
    "              (\n" + 
    "                SELECT SUM(NVL(TAXES,0)) TAXES\n" + 
    "                FROM \n" + 
    "                (\n" + 
    "                SELECT M.ACC_ID,\n" + 
    "                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "                , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
    "                FROM       HIS_MOVEMENTS           M \n" + 
    "                INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "                INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "                AND\n" + 
    "                 ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "                OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
    "                )  \n" + 
    "              )\n" + 
    "          )"+
    "                                            )||'\"/>'||CHR(10) \n" + 
    "                                        ||'  </Traslados>'||CHR(10) \n" + 
    "                                        ||'  </Impuestos>'||CHR(10) \n" + 
    "                                        ||'</Comprobante>'||CHR(10) \n" + 
    "                                        xml_footer from dual";

    public static String getFooterXML(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        
        List lTmp = DataAccessObject.select(GET_XML_FOOTER, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            String sBody = "";
            for(int i=0;i<lTmp.size();i++){
                HashMap hmRow = (HashMap)lTmp.get(i);
                sBody+=(hmRow).get("XML_FOOTER");
            }
            return sBody;
        }
        else
            return "";
    }

    private static final String GET_CADENA_ORIGINAL_HEADER = 
        "SELECT '||2.0'||'|'||\n" + 
        "(\n" + 
        " SELECT SERIE_NAME\n" + 
        " FROM CFD_SERIES_FOLIOS SER\n" + 
        " WHERE 1 = 1\n" + 
        " AND SER.ORGANIZATION_ID = 1\n" + 
        " GROUP BY SERIE_NAME\n" + 
        ")||'|'||(\n" + 
        "          SELECT MIN(FOLIO_NEXT) FROM \n" + 
        "          ( \n" + 
        "           SELECT TO_NUMBER(FOLIO_NEXT) FOLIO_NEXT  \n" + 
        "           FROM CFD_SERIES_FOLIOS SER \n" + 
        "           WHERE 1 = 1 \n" + 
        "           AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO) \n" + 
        "           AND SER.ORGANIZATION_ID = 1  \n" + 
        "          )";
        
        private static final String GET_CADENA_ORIGINAL_HEADER2 = 
        "        ||'|'||\n" + 
        "        (\n" + 
        "                        SELECT SERIE_NUMERO_APROBACION FROM CFD_SERIES_FOLIOS\n" + 
        "                        WHERE START_FOLIO =\n" + 
        "                        (\n" + 
        "                         SELECT MIN(START_FOLIO) FROM \n" + 
        "                         ( \n" + 
        "                          SELECT TO_NUMBER(START_FOLIO) START_FOLIO  \n" + 
        "                          FROM CFD_SERIES_FOLIOS SER \n" + 
        "                          WHERE 1 = 1 \n" + 
        "                          AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO) \n" + 
        "                          AND SER.ORGANIZATION_ID = 1  \n" + 
        "                         )\n" + 
        "                        )"+
        "        )\n" + 
        "        ||'|'||\n" + 
        "        (\n" + 
        "           SELECT SERIE_ANO_APROBACION FROM CFD_SERIES_FOLIOS\n" + 
        "           WHERE START_FOLIO =\n" + 
        "           (\n" + 
        "            SELECT MIN(START_FOLIO) FROM \n" + 
        "            ( \n" + 
        "             SELECT TO_NUMBER(START_FOLIO) START_FOLIO  \n" + 
        "             FROM CFD_SERIES_FOLIOS SER \n" + 
        "             WHERE 1 = 1 \n" + 
        "             AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO) \n" + 
        "             AND SER.ORGANIZATION_ID = 1  \n" + 
        "            )\n" + 
        "           )"+
        "        )||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'TIPO_COMPROBANTE_ING')\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'TIPO_PAGO_EXH')\n" + 
        "         ||'|'||\n" + 
        "         (\n" + 
    "                                                           SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(AMOUNT,0)),2),'99999990.00')) SUBTOTAL FROM\n" + 
    "                                                           (\n" + 
    "                                                           (\n" + 
    "                                                               SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT \n" + 
    "                                                               FROM HIS_MOVEMENTS M \n" + 
    "                                                               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
    "                                                               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "                                                               WHERE 1=1  \n" + 
    "                                                               AND INVOICE_PERIOD = ?\n" + 
    "                                                               AND M.ACC_ID = ? \n" + 
    "                                                               AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                               AND M.CON_ID NOT IN (?) \n" + 
    "                                                               AND INVOICE_ID = ?\n" + 
    "                                                           )    \n" + 
    "                                                           UNION\n" + 
    "                                                           (   \n" + 
    "                                                               SELECT SUM(NVL(AMOUNT,0)) AMOUNT\n" + 
    "                                                               FROM \n" + 
    "                                                               (\n" + 
    "                                                                SELECT M.ACC_ID,\n" + 
    "                                                                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "                                                                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "                                                                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "                                                                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "                                                                , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
    "                                                                FROM       HIS_MOVEMENTS           M \n" + 
    "                                                                INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "                                                                INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                                                                WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ?\n" + 
    "                                                                  AND\n" + 
    "                                                                         ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "                                                                         OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
    "                                                               )\n" + 
    "                                                           )\n" + 
    "                                                           )"+
        "         )"+
        "         ||(SELECT CASE WHEN AMOUNT_DISCOUNT IS NOT NULL THEN '|'||TRIM(TO_CHAR(NVL(AMOUNT_DISCOUNT,0),'99999990.00')) END AMOUNT_DISCOUNT FROM ACCOUNT_DISCOUNT WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ?) "+
        "         ||'|'||\n" + 
        "         (\n" + 
    "SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM\n" + 
    "                                                          (\n" + 
    "                                                           SELECT SUM(NVL(AMOUNT,0)) TOTAL FROM\n" + 
    "                                                           (\n" + 
    "                                                               (\n" + 
    "                                                                   SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT \n" + 
    "                                                                   FROM HIS_MOVEMENTS M \n" + 
    "                                                                   INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
    "                                                                   INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "                                                                   WHERE 1=1  \n" + 
    "                                                                   AND INVOICE_PERIOD = ?  \n" + 
    "                                                                   AND M.ACC_ID = ? \n" + 
    "                                                                   AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                                   AND M.CON_ID NOT IN (?) \n" + 
    "                                                                   AND INVOICE_ID = ?\n" + 
    "                                                               )    \n" + 
    "                                                               UNION\n" + 
    "                                                               (   \n" + 
    "                                                                   SELECT SUM(NVL(AMOUNT,0)) AMOUNT\n" + 
    "                                                                   FROM \n" + 
    "                                                                   (\n" + 
    "                                                                    SELECT M.ACC_ID,\n" + 
    "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "                                                                    , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
    "                                                                    FROM       HIS_MOVEMENTS           M \n" + 
    "                                                                    INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "                                                                    INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                                                                    WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ?\n" + 
    "                                                                      AND\n" + 
    "                                                                             ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "                                                                             OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
    "                                                                   )\n" + 
    "                                                               )\n" + 
    "                                                          )\n" + 
    "                                                          UNION\n" + 
    "                                                          (\n" + 
    "                                                              SELECT SUM(NVL(TAXES,0)) TOTAL FROM\n" + 
    "                                                              (                                               \n" + 
    "                                                                  (  \n" + 
    "                                                                      SELECT SUM(NVL(TAXES,0)) TAXES FROM\n" + 
    "                                                                      (\n" + 
    "                                                                          SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES\n" + 
    "                                                                          FROM HIS_MOVEMENTS M\n" + 
    "                                                                          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
    "                                                                          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                                                                          WHERE INVOICE_PERIOD = ?\n" + 
    "                                                                          AND M.ACC_ID = ?\n" + 
    "                                                                          AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?)\n" + 
    "                                                                          AND INVOICE_ID = ?\n" + 
    "                                                                      )\n" + 
    "                                                                  )\n" + 
    "                                                                  UNION\n" + 
    "                                                                  (\n" + 
    "                                                                    SELECT SUM(NVL(TAXES,0)) TAXES\n" + 
    "                                                                    FROM \n" + 
    "                                                                    (\n" + 
    "                                                                    SELECT M.ACC_ID,\n" + 
    "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "                                                                    (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "                                                                    NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "                                                                    , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
    "                                                                    FROM       HIS_MOVEMENTS           M \n" + 
    "                                                                    INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "                                                                    INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                                                                    WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "                                                                    AND\n" + 
    "                                                                     ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "                                                                    OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
    "                                                                    )  \n" + 
    "                                                                  )\n" + 
    "                                                              )\n" + 
    "                                                          )\n" + 
    "                                                              UNION\n" + 
    "                                                              (\n" + 
    "                                                               SELECT -(NVL(AMOUNT_DISCOUNT,0)) TOTAL\n" + 
    "                                                               FROM ACCOUNT_DISCOUNT\n" + 
    "                                                               WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ?\n" + 
    "                                                              )                                             \n" + 
    "                                                          )"+
        "         )\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||DECODE((SELECT C.CLN_RFC FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C WHERE HI.ACC_ID = A.ACC_ID AND A.CLN_ID = C.CLN_ID AND HI.INVOICE_ID = ?),NULL,NULL,(SELECT '|'||C.CLN_RFC FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C WHERE HI.ACC_ID = A.ACC_ID AND A.CLN_ID = C.CLN_ID AND HI.INVOICE_ID = ?))\n" + 
        "         ||'|'||(SELECT C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C WHERE HI.ACC_ID = A.ACC_ID AND A.CLN_ID = C.CLN_ID AND HI.INVOICE_ID = ?)\n" + 
        "         ||(SELECT CASE WHEN C.CLN_FISC_STREET IS NOT NULL THEN '|'||C.CLN_FISC_STREET END CLN_FISC_STREET FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  WHERE HI.ACC_ID = A.ACC_ID AND  A.CLN_ID = C.CLN_ID AND HI.INVOICE_ID = ?)"+
        "         ||(SELECT CASE WHEN C.CLN_FISC_STREET_NUM IS NOT NULL THEN '|'||C.CLN_FISC_STREET_NUM END CLN_FISC_STREET_NUM FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  WHERE HI.ACC_ID = A.ACC_ID AND A.CLN_ID = C.CLN_ID AND HI.INVOICE_ID = ?)"+
        "         ||(SELECT CASE WHEN C.CLN_FISC_INT_NUM IS NOT NULL THEN '|'||C.CLN_FISC_INT_NUM END CLN_FISC_INT_NUM FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  WHERE HI.ACC_ID = A.ACC_ID AND  A.CLN_ID = C.CLN_ID AND  HI.INVOICE_ID = ?)"+
        "         ||(SELECT CASE WHEN C.CLN_FISC_RESID_ZONE IS NOT NULL THEN '|'||C.CLN_FISC_RESID_ZONE END CLN_FISC_RESID_ZONE FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  WHERE HI.ACC_ID = A.ACC_ID AND  A.CLN_ID = C.CLN_ID AND  HI.INVOICE_ID = ?)"+
        "         ||(SELECT CASE WHEN C.CLN_FISC_CITY IS NOT NULL THEN '|'||C.CLN_FISC_CITY END CLN_FISC_CITY FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  WHERE HI.ACC_ID = A.ACC_ID AND  A.CLN_ID = C.CLN_ID AND  HI.INVOICE_ID = ?)"+
        "         ||(SELECT CASE WHEN C.CLN_FISC_STATE IS NOT NULL THEN '|'||C.CLN_FISC_STATE END CLN_FISC_STATE FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  WHERE HI.ACC_ID = A.ACC_ID AND  A.CLN_ID = C.CLN_ID AND  HI.INVOICE_ID = ?)"+
        "         ||'|'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?)\n" + 
        "         ||(SELECT CASE WHEN C.CLN_FISC_ZIP_CODE IS NOT NULL THEN '|'||C.CLN_FISC_ZIP_CODE END CLN_FISC_ZIP_CODE FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  WHERE HI.ACC_ID = A.ACC_ID AND  A.CLN_ID = C.CLN_ID AND  HI.INVOICE_ID = ?)"+
        "         || '|' CADENA_ORIGINAL_HEADER\n" + 
        "         FROM DUAL";

    public static String getCadenaOriginalHeader(long invoiceId, long accId, String cccPeriod,Connection conGlobal,String formatoFecha) throws SQLException {
        String sSQL= GET_CADENA_ORIGINAL_HEADER+") ||'|"+formatoFecha+"'"+GET_CADENA_ORIGINAL_HEADER2;
        List lParams = new ArrayList();
        ///INICIA SUBTOTAL
        lParams.add(new String(cccPeriod));  
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
         
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        //TERMINA SUBTOTAL
        
        //INICIA DESCUENTO
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        //TERMINA DESCUENTO
        
        //INICIA TOTAL
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
         
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
         
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
         
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
         
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        //TERMINA TOTAL
        
        lParams.add(new String(Constants.RFC_COMPANY));
        lParams.add(new String(Constants.NOMBRE_EMPRESA));
        lParams.add(new String(Constants.COMPANY_STREET));
        lParams.add(new String(Constants.COMPANY_EXT_NUMBER));
        lParams.add(new String(Constants.COMPANY_REZID_ZONE));
        lParams.add(new String(Constants.EXECUTE_CITY));
        lParams.add(new String(Constants.COMPANY_STATE));
        lParams.add(new String(Constants.COMPANY_COUNTRY));
        lParams.add(new String(Constants.COMPANY_CP2));
        
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new String(Constants.COMPANY_COUNTRY));
        
        lParams.add(new Long(invoiceId));
        
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CADENA_ORIGINAL_HEADER");
        } else
            return "";
    }
    
    private static final String GET_CADENA_ORIGINAL_BODY = 
    /*"SELECT nvl(HM.MOV_QUANTITY,0)||'|'||CC.CON_DESCRIPTION||'|'||TRIM(to_char(nvl(HM.MOV_PRICE,0),'999,999,999.00'))||'|'||TRIM(to_char(nvl(HM.MOV_PRICE,0)*nvl(HM.MOV_QUANTITY,0),'999,999,999.00'))||'|' CADENA_ORIGINAL_BODY\n" + 
    "FROM \n" + 
    "HIS_INVOICE HI, HIS_MOVEMENTS HM, CAT_CONCEPTS CC\n" + 
    "WHERE\n" + 
    "HI.INVOICE_ID = HM.INVOICE_ID AND\n" + 
    "HM.CON_ID = CC.CON_ID AND\n" + 
    "HI.INVOICE_ID = ? ";*/
    
    "SELECT CASE WHEN CON_DESCRIPTION IS NOT NULL THEN \n" + 
    "(nvl(MOV_QUANTITY,0)||'|'||CON_DESCRIPTION||'|'||TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00'))||'|'||TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00'))||'|') END CADENA_ORIGINAL_BODY \n" + 
    "FROM\n" + 
    "(SELECT M.MOV_QUANTITY,CON_DESCRIPTION,M.MOV_PRICE,M.MOV_SUBTOTAL\n" + 
    "	   FROM HIS_MOVEMENTS M\n" + 
    "	   INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
    "      INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "	   WHERE INVOICE_PERIOD = ? \n" + 
    "          AND M.ACC_ID = ?\n" + 
    "	       AND MOV_APPLY_PERIOD = ? \n" + 
    "          AND M.CON_ID NOT IN (?)\n" + 
    "	       AND INVOICE_ID = ?\n" + 
    "	   ORDER BY acc_id,cong_presentation_order, m.con_id\n" + 
    ")";
    

    public static String getCadenaOriginalBody(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        List lTmp = DataAccessObject.select(GET_CADENA_ORIGINAL_BODY, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            String sBody = "";
            for(int i=0;i<lTmp.size();i++){
                HashMap hmRow = (HashMap)lTmp.get(i);
                sBody+=(hmRow).get("CADENA_ORIGINAL_BODY");
            }
            return sBody;
        }
        else
            return "";
    }


    private static final String GET_CADENA_ORIGINAL_BODY_RECARGOS = 
    "    SELECT CASE WHEN CONG_DESCRIPTION IS NOT NULL\n" + 
    "    THEN\n" + 
    "        '1'||'|'||CONG_DESCRIPTION||'|'||TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00'))||'|'||TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00'))||'|'\n" + 
    "    END\n" + 
    "    CADENA_ORIGINAL_BODY_RECARGOS \n" + 
    "    FROM ( \n" + 
    "            SELECT M.ACC_ID, \n" + 
    "            (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT, \n" + 
    "            NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES,  \n" + 
    "            (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + \n" + 
    "            NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL  \n" + 
    "            ,DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER \n" + 
    "            FROM       HIS_MOVEMENTS       M  \n" + 
    "            INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)   \n" + 
    "            INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "            WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ?  \n" + 
    "            AND ( \n" + 
    "                 (MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?))  \n" + 
    "    		     OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)) \n" + 
    "                ) \n" + 
    "         ) \n" + 
    "         GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER \n" + 
    "         ORDER BY CONG_PRESENTATION_ORDER";
    

    public static String getCadenaOriginalBodyRecargos(long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        List lTmp = DataAccessObject.select(GET_CADENA_ORIGINAL_BODY_RECARGOS, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            String sBody = "";
            for(int i=0;i<lTmp.size();i++){
                HashMap hmRow = (HashMap)lTmp.get(i);
                sBody+=(hmRow).get("CADENA_ORIGINAL_BODY_RECARGOS");
            }
            return sBody;
        }
        else
            return "";
    }
    
    private static final String GET_CADENA_ORIGINAL_FOOTER = 

     
    /*"SELECT CASE WHEN SUM(NVL(MOV_SUBTOTAL,0)) IS NULL\n" + 
    "                THEN 'IVA|0.00|0.00|0.00||'\n" + 
    "           ELSE\n" + 
    "                 'IVA|'||TRIM(TO_CHAR((ROUND(NVL(SUM(NVL(MOV_TOTAL,0)),0) / NVL(SUM(NVL(MOV_SUBTOTAL,0)),0),2)-1)*100,'99999990.00'))\n" + 
    "                  ||'|'||TRIM(TO_CHAR(ROUND(SUM(NVL(M.MOV_AMOUNT_TAX1,0))+SUM(NVL(M.MOV_AMOUNT_TAX2,0))+SUM(NVL(M.MOV_AMOUNT_TAX3,0)),2),'999999990.00'))\n" + 
    "                  ||'|'||TRIM(TO_CHAR(ROUND(SUM(NVL(M.MOV_AMOUNT_TAX1,0))+SUM(NVL(M.MOV_AMOUNT_TAX2,0))+SUM(NVL(M.MOV_AMOUNT_TAX3,0)),2),'999999990.00'))||'||'\n" + 
    "                END CADENA_ORIGINAL_FOOTER             \n" + 
    "           FROM HIS_MOVEMENTS M \n" + 
    "           INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
    "           INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "           WHERE 1=1  \n" + 
    "           AND INVOICE_PERIOD = ?\n" + 
    "           AND M.ACC_ID = ? \n" + 
    "           AND MOV_APPLY_PERIOD = ?  \n" + 
    "           AND M.CON_ID NOT IN (?) \n" + 
    "           AND INVOICE_ID = ?    \n" + 
    "           ORDER BY ACC_ID,CONG_PRESENTATION_ORDER, M.CON_ID";*/

    "          SELECT 'IVA|16.00|'||TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00'))||'|'||TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00'))||'||' CADENA_ORIGINAL_FOOTER FROM\n" + 
    "          (                                               \n" + 
    "              (  \n" + 
    "                  SELECT SUM(NVL(TAXES,0)) TAXES FROM\n" + 
    "                  (\n" + 
    "                      SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES\n" + 
    "                      FROM HIS_MOVEMENTS M\n" + 
    "                      INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
    "                      INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                      WHERE INVOICE_PERIOD = ?\n" + 
    "                      AND M.ACC_ID = ?\n" + 
    "                      AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?)\n" + 
    "                      AND INVOICE_ID = ?\n" + 
    "                  )\n" + 
    "              )\n" + 
    "              UNION\n" + 
    "              (\n" + 
    "                SELECT SUM(NVL(TAXES,0)) TAXES\n" + 
    "                FROM \n" + 
    "                (\n" + 
    "                SELECT M.ACC_ID,\n" + 
    "                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "                (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "                NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "                , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
    "                FROM       HIS_MOVEMENTS           M \n" + 
    "                INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "                INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "                WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "                AND\n" + 
    "                 ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "                OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
    "                )  \n" + 
    "              )\n" + 
    "          )";

    public static String getCadenaOriginalFooter(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        List lTmp = DataAccessObject.select(GET_CADENA_ORIGINAL_FOOTER, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CADENA_ORIGINAL_FOOTER");
        } else
            return "";
    }

    private static final String GET_FILE_NAME_KEY_PATH = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
        
    public static String getFileNameKeyPath() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.FILE_NAME_KEY_PATH));
        List lTmp = 
            DataAccessObject.select(GET_FILE_NAME_KEY_PATH, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    private static final String GET_FILE_NAME_CERT_PATH = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
        
    public static String getFileNameCertPath() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.FILE_NAME_CERT_PATH));
        List lTmp = 
            DataAccessObject.select(GET_FILE_NAME_CERT_PATH, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    private static final String GET_PASSWORD_KEY = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
        
    public static String getPasswordKey() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.PASSWORD_KEY));
        List lTmp = 
            DataAccessObject.select(GET_PASSWORD_KEY, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    private static final String GET_ORGANIZACION_NAME = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
        
    public static String getOrganizacionName() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.NOMBRE_EMPRESA));
        List lTmp = 
            DataAccessObject.select(GET_ORGANIZACION_NAME, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    private static final String SQL_XML_INVOICE_PROCESS  = "BEGIN EXECUTE_XML_INVOICE_PROCESS(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";
    
    public static String executeXmlInvoiceProcess(
                                                    long invoiceId, String xmlHeader1,
                                                    String xmlHeader2, String xmlBody,
                                                    String xmlFooter, String originalString,
                                                    String encryptedString, long lNumberProcess,
                                                    Connection con, long accId, String period,long seqFolioSAT
                                                  )throws SQLException {
        String sRes="";
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_INVOICE_PROCESS);
                cs.setLong(1,invoiceId);
                cs.setLong(2,Long.parseLong(Constants.ORG_GNN));
                cs.setString(3,getOrganizacionName());
                cs.setString(4,xmlHeader1);
                cs.setString(5,xmlHeader2);
                cs.setString(6,xmlBody);
                cs.setString(7,xmlFooter);
                cs.setString(8,originalString);
                cs.setString(9,encryptedString);
                cs.setLong(10,0);
                cs.setLong(11,lNumberProcess);
                cs.setLong(12,accId);
                cs.setString(13,period);
                cs.setLong(14,0);
                cs.setLong(15,seqFolioSAT);
                cs.registerOutParameter(16, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes = cs.getString(16);
                log.debug("sRes->"+sRes);
                cs.close();
            }catch (SQLException e) {
                  throw e;
            }
        return sRes;   
    }
    
    private static final String SQL_XML_INVOICE_SUBSEC  = "BEGIN EXECUTE_XML_INVOICE_SUBSEC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";
    
    public static String executeXmlInvoiceSubSec(
                                                    long invoiceId, String xmlHeader1,
                                                    String xmlHeader2, String xmlBody,
                                                    String xmlFooter, String originalString,
                                                    String encryptedString, long lNumberProcess,
                                                    Connection con, long accId, String period,long seqFolioSAT,
                                                    long lSerieId, HashMap hmParamGen
                                                  )throws SQLException {
        String sRes="";
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_INVOICE_SUBSEC);
                cs.setLong(1,invoiceId);
                //Se quito el ORG_ID, se recorren los numeros
                //cs.setLong(2,Long.parseLong(Constants.ORG_GNN));
                //cs.setString(3,getOrganizacionName());
                
                cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                cs.setString(3,xmlHeader1);
                cs.setString(4,xmlHeader2);
                cs.setString(5,xmlBody);
                cs.setString(6,xmlFooter);
                cs.setString(7,originalString);
                cs.setString(8,encryptedString);
                cs.setLong(9,0);
                cs.setLong(10,lNumberProcess);
                cs.setLong(11,accId);
                cs.setString(12,period);
                cs.setLong(13,0);
                cs.setLong(14,seqFolioSAT);
                //Se agrega el id de la serie en CFD_SERIES_FOLIOS
                cs.setLong(15,lSerieId);
                cs.registerOutParameter(16, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes = cs.getString(16);
                log.debug("sRes->"+sRes);
                cs.close();
            }catch (SQLException e) {
                  throw e;
            }
        return sRes;   
    }
    
    private static final String SQL_XML_SUBSEC_CFDI2013  = "BEGIN EXECUTE_XML_SUBSEC_CFDI2013(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";
    
    public static String[] executeXmlInvoiceSubSecCFDI2013(
                                                    long invoiceId, HashMap hmTimbrado, String originalString,
                                                    String encryptedString, long lNumberProcess,
                                                    Connection con, long accId, String period,long seqFolioSAT,
                                                    long lSerieId, HashMap hmParamGen, String montoTotal, String metodoPago
                                                  )throws Exception {
        String[] sRes = new String[2];
        log.info("\n-- SE COMIENZA GENERA EL XML Y SE REGISTRA EN LA BASE DE DATOS --");
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_SUBSEC_CFDI2013);
                String xml = (String)hmTimbrado.get("XML");
                Reader reader = new StringReader(xml);
                
                cs.setLong(1,invoiceId);
                cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                cs.setCharacterStream(3, reader, xml.length());
                cs.setString(4,originalString);
                cs.setString(5,encryptedString);
                cs.setLong(6,0);
                cs.setLong(7,lNumberProcess);
                cs.setLong(8,accId);
                cs.setString(9,period);
                cs.setLong(10,0);
                cs.setLong(11,seqFolioSAT);
                //Se agrega el id de la serie en CFD_SERIES_FOLIOS
                cs.setLong(12,lSerieId);
                cs.setString(13,Constants.CFDI_DOC_TYPE);
                cs.setString(14, (String)hmTimbrado.get("UUID"));
                cs.setString(15, (String)hmTimbrado.get("LUGAR_EMISION"));
                cs.setString(16, (String)hmTimbrado.get("FECHAHORA_EMISION"));
                cs.setString(17, (String)hmTimbrado.get("selloSAT"));
                cs.setString(18, (String)hmTimbrado.get("cadenaOriginalCertificacion")); //FIXME, no es el campo
                cs.setString(19, (String)hmTimbrado.get("FechaTimbrado"));
                cs.setString(20, (String)hmTimbrado.get("selloCFD"));
                cs.setString(21, (String)hmTimbrado.get("noCertificadoSAT"));
                cs.setString(22, montoTotal);
                cs.setString(23, metodoPago);
                cs.registerOutParameter(24, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes[0] = cs.getString(24);
                log.debug("sRes->"+sRes);
                cs.close();
                sRes[1] = nombrarXML(invoiceId, 0L, 0L, accId, period);
            }catch (Exception e) {
                  throw e;
            }
        return sRes;   
    }
    private static final String SQL_XML_SUBSEC_CFDI33  = "BEGIN EXECUTE_XML_SUBSEC_CFDI33(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";
    
    public static String[] executeXmlInvoiceSubSecCFDI33(
                                                    long invoiceId, HashMap hmTimbrado, String originalString,
                                                    String encryptedString, long lNumberProcess,
                                                    Connection con, long accId, String period,long seqFolioSAT,
                                                    long lSerieId, HashMap hmParamGen, String montoTotal, String metodoPago, String formaPago,String xmlType
                                                  )throws Exception {
        String[] sRes = new String[2];
        log.info("-- SE COMIENZA GENERA EL XML Y SE REGISTRA EN LA BASE DE DATOS --");
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_SUBSEC_CFDI33);
                String xml = (String)hmTimbrado.get("XML");
                Reader reader = new StringReader(xml);
                
                cs.setLong(1,invoiceId);
                cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                cs.setCharacterStream(3, reader, xml.length());
                cs.setString(4,originalString);
                cs.setString(5,encryptedString);
                cs.setLong(6,0);
                cs.setLong(7,lNumberProcess);
                cs.setLong(8,accId);
                cs.setString(9,period);
                cs.setLong(10,0);
                cs.setLong(11,seqFolioSAT);
                //Se agrega el id de la serie en CFD_SERIES_FOLIOS
                cs.setLong(12,lSerieId);
                cs.setString(13,Constants.CFDI_VERSION_40);
                cs.setString(14, (String)hmTimbrado.get("UUID"));
                cs.setString(15, (String)hmTimbrado.get("LUGAR_EMISION"));
                cs.setString(16, (String)hmTimbrado.get("FECHAHORA_EMISION"));
                cs.setString(17, (String)hmTimbrado.get("SelloSAT"));
                cs.setString(18, (String)hmTimbrado.get("CadenaOriginalCertificacion")); //FIXME, no es el campo
                cs.setString(19, (String)hmTimbrado.get("FechaTimbrado"));
                cs.setString(20, (String)hmTimbrado.get("SelloCFD"));
                cs.setString(21, (String)hmTimbrado.get("NoCertificadoSAT"));
                cs.setString(22, montoTotal);
                cs.setString(23, metodoPago);
                cs.setString(24, (String)hmTimbrado.get("Version"));
                cs.setString(25, (String)hmTimbrado.get("RfcProvCertif"));
                cs.setString(26, formaPago);
                cs.setString(27, xmlType);
                //FIXME
                cs.registerOutParameter(28, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes[0] = cs.getString(28);
                log.debug("sRes->"+sRes);
                cs.close();
                sRes[1] = nombrarXML(invoiceId, 0L, 0L, accId, period);
            }catch (Exception e) {
                log.error("Error al almacenar en BD el timbrado de la cuenta " + accId + " del periodo " + period + " \n" + e.getMessage());
                throw e;
            }
        log.info("-- SE TERMINA EL REGISTRO DE XML EN LA BASE DE DATOS --");
        return sRes;   
    }
    
    private static String nombrarXML(long invoiceId, long folId, long cNoteId, 
                                    long accId, String cccPeriod) throws SQLException {
        String prefijo= getGeneralParameter("REP_PREFIX_NAME");
        Date dNow = new Date();
        String formatoFecha = Constants.DOMICILIACION_DATE_FORMAT.format(dNow);
        if( invoiceId > 0L ){
            if( folId > 0L )
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + invoiceId) + "_" + pad("000000000000", "" + folId) + ".xml";
            else
                return prefijo + "_" + cccPeriod + "_" + pad("000000","" + accId) + ".xml";
        } else {
            if( folId > 0L )
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + cNoteId) + "_" + pad("000000000000", "" + folId) + ".xml";
            else
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + cNoteId) + "_" + pad("000000", "" + accId) + ".xml";
        }
    }
    
    private static String getGeneralParameter(String name) throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters(name).iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }
    
    private static String pad(String pad, String cadena) {
        int limit = pad.length()-cadena.length();
        String sTmp = "";
        if(limit > 0){
            for(int i = 0; i < limit; i++)
                sTmp += "0";
            return sTmp + cadena;
        }
        return "";
    }
    
    private static final String GET_FOLIOS_DISPONIBLES = 
    "SELECT SUM(END_FOLIO)-SUM(FOLIO_ACTUAL) FOLIOS_DISPONIBLES FROM CFD_SERIES_FOLIOS\n" + 
    "WHERE SERIE_NAME = ?";

    public static long getFoliosDisponibles() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.NAME_SERIE));
        List lTmp = DataAccessObject.select(GET_FOLIOS_DISPONIBLES, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("FOLIOS_DISPONIBLES")).longValue();
        } else
            return 0;
    }
    
    private static final String GET_FOLIOS_DISPONIBLES_SUBSEC = 
        "SELECT SUM(FE.END_FOLIO)-SUM(FE.FOLIO_ACTUAL) FOLIOS_DISPONIBLES " + 
        "FROM CFD_SERIES_FOLIOS FE " + 
        "WHERE 1=1 " + 
        "AND FE.STATUS IN (?, ?) " + 
        "AND FE.INSYS_ID IN ( SELECT INSYS_ID FROM SUB_X_SEC WHERE SUB_ID = ? AND SEC_ID = ? ) ";

    /**
     * Funcion que regresa los folios de Facturacion Electronica disponibles 
     * para una ruta en especifico.
     * 
     * @param subId Subsitema a filtrar
     * @param secId Sector a filtrar
     * @return regresa el numero de folios disponibles
     * @throws SQLException
     */
    public static long getFoliosDisponiblesSubSec(long subId, long secId)throws SQLException{
        List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );
        lParams.add( Constants.POR_ACTIVAR );
        lParams.add( new Long( subId ) );
        lParams.add( new Long( secId ) );
        List lTmp = DataAccessObject.select(GET_FOLIOS_DISPONIBLES_SUBSEC, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("FOLIOS_DISPONIBLES")).longValue();
        } else
            return 0;
    }
    
    private static final String GET_FECHA_FORMATO_ACTUAL = 
    "SELECT TO_CHAR(SYSDATE+(SELECT to_number(VALUE) FROM GENERAL_PARAMETERS WHERE NAME = 'CFDI_DIF_HOUR')/24,'YYYY-MM-DD\"T\"HH24:MI:ss') FORMATO_FECHA\n" + 
    "FROM DUAL";
        
    public static String getFormatoFecha() throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_FECHA_FORMATO_ACTUAL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("FORMATO_FECHA");
        } else
            return null;
    }
    
    public static String getFormatoFecha(Connection conn) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_FECHA_FORMATO_ACTUAL, lParams, conn, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("FORMATO_FECHA");
        } else
            return null;
    }


    private static final String GET_FOLIOS_SERIES_INICIALES =
    "SELECT SERIE_NAME||'_'||START_FOLIO||'_'||FOLIO_ACTUAL||'_'||FOLIO_NEXT FROM CFD_SERIES_FOLIOS ";
        
    public static List getSeriesFoliosIniciales() throws SQLException {
        List lTmp = new ArrayList();   
        List lParams = new ArrayList();
        lTmp = DataAccessObject.select(GET_FOLIOS_SERIES_INICIALES, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) 
            return lTmp;
         else
            return new ArrayList();
    }
    
     private static final String UPDATE_STATUS_INVOICE_X_XML =
     "UPDATE HIS_INVOICE_X_XML SET STATUS=? WHERE PROCESS_INVOICE_NUM=? ";
         
     public static final void updateStatusxXML(String status, long invoiceProcessNumber, Connection conGlobal)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(new String(status));
        lParams.add(new Long(invoiceProcessNumber));
        DataAccessObject.executeUpdate(UPDATE_STATUS_INVOICE_X_XML, lParams, conGlobal, new ConnectorVO());
     }

    private static final String GET_PROCESS_INVOICE = 
        "SELECT SEQ_PROCESS_INVOICE.NEXTVAL FROM DUAL";

    /**
     * Función que obtiene el consecutivo siguiente del proceso de facturación que se lleva a cabo
     * 
     * @return              regresa el numero de la secuencia del proceso
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getProcessInvoice(Connection conGlobal) throws SQLException {
        List lTmp = DataAccessObject.select(GET_PROCESS_INVOICE, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    
    
    private static final String GET_DATOS_HEADER_FOOTER = 
    /*"SELECT  \n" + 
    "(\n" + 
    "    SELECT SERIE_NAME\n" + 
    "    FROM CFD_SERIES_FOLIOS SER \n" + 
    "    WHERE 1 = 1\n" + 
    "    AND SER.ORGANIZATION_ID = 1 \n" + 
    "    GROUP BY SERIE_NAME\n" + 
    ")SERIE_NAME,\n" + 
    "( \n" + 
    "    SELECT TO_CHAR(MIN(FOLIO_NEXT)) FOLIO_NEXT FROM  \n" + 
    "    (  \n" + 
    "    SELECT TO_NUMBER(FOLIO_NEXT) FOLIO_NEXT   \n" + 
    "    FROM CFD_SERIES_FOLIOS SER  \n" + 
    "    WHERE 1 = 1  \n" + 
    "    AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
    "    AND SER.ORGANIZATION_ID = 1   \n" + 
    "    )\n" + 
    ")FOLIO_NEXT,\n" + 
    "( \n" + 
    "    SELECT SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION FROM CFD_SERIES_FOLIOS \n" + 
    "    WHERE START_FOLIO = \n" + 
    "    ( \n" + 
    "        SELECT MIN(START_FOLIO) FROM  \n" + 
    "        (  \n" + 
    "         SELECT TO_NUMBER(START_FOLIO) START_FOLIO   \n" + 
    "         FROM CFD_SERIES_FOLIOS SER  \n" + 
    "         WHERE 1 = 1  \n" + 
    "         AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
    "         AND SER.ORGANIZATION_ID = 1   \n" + 
    "        ) \n" + 
    "    )\n" + 
    ")SERIE_NUM_ANIO_APROBACION,\n" + 
    "( \n" + 
    "  SELECT VALUE NUMBER_CERTIFICATE FROM GENERAL_PARAMETERS WHERE NAME = ? \n" + 
    ")NUMBER_CERTIFICATE,\n" + 
    "( \n" + 
    "  SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(AMOUNT,0)),2),'99999990.00')) SUBTOTAL FROM \n" + 
    "  ( \n" + 
    "      ( \n" + 
    "          SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT  \n" + 
    "          FROM HIS_MOVEMENTS M  \n" + 
    "          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
    "          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
    "          WHERE 1=1   \n" + 
    "          AND INVOICE_PERIOD = ? \n" + 
    "          AND M.ACC_ID = ?  \n" + 
    "          AND MOV_APPLY_PERIOD = ?   \n" + 
    "          AND M.CON_ID NOT IN (?)  \n" + 
    "          AND INVOICE_ID = ? \n" + 
    "      )     \n" + 
    "      UNION \n" + 
    "      (    \n" + 
    "          SELECT SUM(NVL(AMOUNT,0)) AMOUNT \n" + 
    "          FROM  \n" + 
    "          ( \n" + 
    "           SELECT M.ACC_ID, \n" + 
    "           (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT, \n" + 
    "           NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES,  \n" + 
    "           (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + \n" + 
    "           NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL  \n" + 
    "           ,DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER \n" + 
    "           FROM       HIS_MOVEMENTS           M  \n" + 
    "           INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)   \n" + 
    "           INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "           WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "             AND \n" + 
    "                    ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?))  \n" + 
    "                    OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?))) \n" + 
    "          ) \n" + 
    "      ) \n" + 
    "  )\n" + 
    ")SUBTOTAL,\n" + 
    "(\n" + 
    " SELECT TRIM(TO_CHAR(NVL(AMOUNT_DISCOUNT,0),'99999990.00')) AMOUNT_DISCOUNT\n" + 
    " \n" + 
    " FROM ACCOUNT_DISCOUNT \n" + 
    " WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ?\n" + 
    ")AMOUNT_DISCOUNT,\n" + 
    "( \n" + 
    "  SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM \n" + 
    "  ( \n" + 
    "   SELECT SUM(NVL(AMOUNT,0)) TOTAL FROM \n" + 
    "   ( \n" + 
    "       ( \n" + 
    "           SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT  \n" + 
    "           FROM HIS_MOVEMENTS M  \n" + 
    "           INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
    "           INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
    "           WHERE 1=1   \n" + 
    "           AND INVOICE_PERIOD = ? \n" + 
    "           AND M.ACC_ID = ?  \n" + 
    "           AND MOV_APPLY_PERIOD = ?   \n" + 
    "           AND M.CON_ID NOT IN (?)  \n" + 
    "           AND INVOICE_ID = ? \n" + 
    "       )     \n" + 
    "       UNION \n" + 
    "       (    \n" + 
    "           SELECT SUM(NVL(AMOUNT,0)) AMOUNT \n" + 
    "           FROM  \n" + 
    "           ( \n" + 
    "            SELECT M.ACC_ID, \n" + 
    "            (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT, \n" + 
    "            NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES,  \n" + 
    "            (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + \n" + 
    "            NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL  \n" + 
    "            ,DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER \n" + 
    "            FROM       HIS_MOVEMENTS           M  \n" + 
    "            INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)   \n" + 
    "            INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "            WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "             AND \n" + 
    "                    ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?))  \n" + 
    "                    OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?))) \n" + 
    "           ) \n" + 
    "       ) \n" + 
    "  ) \n" + 
    "  UNION \n" + 
    "  ( \n" + 
    "      SELECT SUM(NVL(TAXES,0)) TOTAL FROM \n" + 
    "      (                                                \n" + 
    "          (   \n" + 
    "              SELECT SUM(NVL(TAXES,0)) TAXES FROM \n" + 
    "              ( \n" + 
    "                  SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES \n" + 
    "                  FROM HIS_MOVEMENTS M \n" + 
    "                  INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
    "                  INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "                  WHERE 1=1   \n" + 
    "                  AND INVOICE_PERIOD = ? \n" + 
    "                  AND M.ACC_ID = ?  \n" + 
    "                  AND MOV_APPLY_PERIOD = ?   \n" + 
    "                  AND M.CON_ID NOT IN (?)  \n" + 
    "                  AND INVOICE_ID = ? \n" + 
    "              ) \n" + 
    "          ) \n" + 
    "          UNION \n" + 
    "          ( \n" + 
    "            SELECT SUM(NVL(TAXES,0)) TAXES \n" + 
    "            FROM  \n" + 
    "            ( \n" + 
    "            SELECT M.ACC_ID, \n" + 
    "            (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT, \n" + 
    "            NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES,  \n" + 
    "            (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + \n" + 
    "            NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL  \n" + 
    "            ,DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER \n" + 
    "            FROM       HIS_MOVEMENTS           M  \n" + 
    "            INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)   \n" + 
    "            INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "            WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "            AND \n" + 
    "               ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?))  \n" + 
    "            OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))   \n" + 
    "          ) \n" + 
    "         ) \n" + 
    "  ) \n" + 
    "      UNION \n" + 
    "      ( \n" + 
    "       SELECT -(NVL(AMOUNT_DISCOUNT,0)) TOTAL \n" + 
    "       FROM ACCOUNT_DISCOUNT \n" + 
    "       WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ? \n" + 
    "      )                                              \n" + 
    "  )\n" + 
    ")\n" + 
    ")TOTAL,\n" + 
    "(\n" + 
    " SELECT VALUE RFC_COMPANY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")RFC_COMPANY,\n" + 
    "(\n" + 
    " SELECT VALUE NOMBRE_EMPRESA FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")NOMBRE_EMPRESA,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_STREET FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_STREET,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_EXT_NUMBER FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_EXT_NUMBER,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_REZID_ZONE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_REZID_ZONE,\n" + 
    "(\n" + 
    " SELECT VALUE EXECUTE_CITY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")EXECUTE_CITY,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_STATE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_STATE,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_COUNTRY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_COUNTRY,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_CP2 FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_CP2,\n" + 
    "(\n" + 
    " SELECT C.CLN_RFC\n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HI.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HI.INVOICE_ID = ? \n" + 
    ")CLN_RFC,\n" + 
    "(\n" + 
    " SELECT C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME CLN_NAME  \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
    " WHERE \n" + 
    " HI.ACC_ID = A.ACC_ID AND \n" + 
    " A.CLN_ID = C.CLN_ID AND \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ")CLN_NAME,\n" + 
    "(\n" + 
    " SELECT C.CLN_FISC_STREET \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
    " WHERE \n" + 
    " HI.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ") CLN_FISC_STREET,\n" + 
    "(\n" + 
    " SELECT C.CLN_FISC_STREET_NUM \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
    " WHERE \n" + 
    " HI.ACC_ID = A.ACC_ID AND \n" + 
    " A.CLN_ID = C.CLN_ID AND \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ") CLN_FISC_STREET_NUM,\n" + 
    "(\n" + 
    " SELECT C.CLN_FISC_INT_NUM  \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HI.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ") CLN_FISC_INT_NUM,\n" + 
    "(\n" + 
    " SELECT C.CLN_FISC_RESID_ZONE \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
    " WHERE \n" + 
    " HI.ACC_ID = A.ACC_ID AND \n" + 
    " A.CLN_ID = C.CLN_ID AND \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ") CLN_FISC_RESID_ZONE ,\n" + 
    "(\n" + 
    " SELECT C.CLN_FISC_CITY  \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C\n" + 
    " WHERE \n" + 
    " HI.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ") CLN_FISC_CITY,\n" + 
    "(\n" + 
    " SELECT C.CLN_FISC_STATE \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
    " WHERE \n" + 
    " HI.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ")CLN_FISC_STATE,\n" + 
    "(\n" + 
    " SELECT C.CLN_FISC_ZIP_CODE \n" + 
    " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
    " WHERE \n" + 
    " HI.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HI.INVOICE_ID = ?\n" + 
    ")CLN_FISC_ZIP_CODE,\n" + 
    "(\n" + 
    " SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM\n" + 
    " (                                               \n" + 
    "     (  \n" + 
    "         SELECT SUM(NVL(TAXES,0)) TAXES FROM\n" + 
    "         (\n" + 
    "             SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES\n" + 
    "             FROM HIS_MOVEMENTS M\n" + 
    "             INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
    "             INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "             WHERE INVOICE_PERIOD = ?\n" + 
    "             AND M.ACC_ID = ?\n" + 
    "             AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?)\n" + 
    "             AND INVOICE_ID = ?\n" + 
    "         )\n" + 
    "     )\n" + 
    "     UNION\n" + 
    "     (\n" + 
    "       SELECT SUM(NVL(TAXES,0)) TAXES\n" + 
    "       FROM \n" + 
    "       (\n" + 
    "       SELECT M.ACC_ID,\n" + 
    "       (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT,\n" + 
    "       NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, \n" + 
    "       (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +\n" + 
    "       NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL \n" + 
    "       , DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER\n" + 
    "       FROM       HIS_MOVEMENTS           M \n" + 
    "       INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)  \n" + 
    "       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
    "       WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
    "       AND\n" + 
    "        ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?)) \n" + 
    "       OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))\n" + 
    "       )  \n" + 
    "     )\n" + 
    " )\n" + 
    ")TAXES\n" + 
    "FROM DUAL";*/
    
     /*"SELECT  \n" + 
     "(\n" + 
     "    SELECT SERIE_NAME\n" + 
     "    FROM CFD_SERIES_FOLIOS SER \n" + 
     "    WHERE 1 = 1\n" + 
     "    AND SER.ORGANIZATION_ID = 1 \n" + 
     "    GROUP BY SERIE_NAME\n" + 
     ")SERIE_NAME,\n" + 
     "( \n" + 
     "    SELECT TO_CHAR(MIN(FOLIO_NEXT)) FOLIO_NEXT FROM  \n" + 
     "    (  \n" + 
     "    SELECT TO_NUMBER(FOLIO_NEXT) FOLIO_NEXT   \n" + 
     "    FROM CFD_SERIES_FOLIOS SER  \n" + 
     "    WHERE 1 = 1  \n" + 
     "    AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
     "    AND SER.ORGANIZATION_ID = 1   \n" + 
     "    )\n" + 
     ")FOLIO_NEXT,\n" + 
     "( \n" + 
     "    SELECT SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION FROM CFD_SERIES_FOLIOS \n" + 
     "    WHERE START_FOLIO = \n" + 
     "    ( \n" + 
     "        SELECT MIN(START_FOLIO) FROM  \n" + 
     "        (  \n" + 
     "         SELECT TO_NUMBER(START_FOLIO) START_FOLIO   \n" + 
     "         FROM CFD_SERIES_FOLIOS SER  \n" + 
     "         WHERE 1 = 1  \n" + 
     "         AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
     "         AND SER.ORGANIZATION_ID = 1   \n" + 
     "        ) \n" + 
     "    )\n" + 
     ")SERIE_NUM_ANIO_APROBACION,\n" + 
     "( \n" + 
     "  SELECT VALUE NUMBER_CERTIFICATE FROM GENERAL_PARAMETERS WHERE NAME = ? \n" + 
     ")NUMBER_CERTIFICATE,\n" + 
     "( \n" + 
     "  SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(AMOUNT,0)),2),'99999990.00')) SUBTOTAL FROM \n" + 
     "  ( \n" + 
     "      ( \n" + 
     "          SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT  \n" + 
     "          FROM HIS_MOVEMENTS M  \n" + 
     "          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
     "          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
     "          WHERE 1=1   \n" + 
     "          AND INVOICE_PERIOD = ? \n" + 
     "          AND M.ACC_ID = ?  \n" + 
     "          AND MOV_APPLY_PERIOD = ?   \n" + 
     "          AND M.CON_ID NOT IN (?,?)  \n" + 
     "          AND INVOICE_ID = ? \n" + 
     "      )     \n" + 
     "      UNION ALL\n" + 
     "      ( \n" + 
     "          SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT \n" + 
     "          FROM HIS_MOVEMENTS M\n" + 
     "          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
     "          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
     "          WHERE INVOICE_PERIOD = ? \n" + 
     "          AND M.ACC_ID = ? \n" + 
     "          AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?) \n" + 
     "          AND INVOICE_ID = ?  \n" + 
     "      ) " +
     "      UNION ALL \n" + 
     "      (    \n" + 
     "          SELECT SUM(NVL(AMOUNT,0)) AMOUNT \n" + 
     "          FROM  \n" + 
     "          ( \n" + 
        "SELECT   ACC_ID, CONG_ID, ? CON_ID_R,  \n" + 
        "                                 1 MOV_QUANTITY_R,\n" + 
        "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
        "                         CONG_PRESENTATION_ORDER, \n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ),2) TAXES, \n" + 
        "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
        "                    FROM (SELECT M.ACC_ID,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) AMOUNT,\n" + 
        "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TAXES,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   )\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TOTAL,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN C.CONG_ID\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_ID, \n" + 
        "                                 \n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_DESCRIPTION\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_DESCRIPTION,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_PRESENTATION_ORDER\n" + 
        "                                    ELSE 1\n" + 
        "                                 END CONG_PRESENTATION_ORDER\n" + 
        "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
        "                                 ON (C.CON_ID = M.CON_ID)\n" + 
        "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
        "                                                                      )\n" + 
        "                           WHERE INVOICE_PERIOD = ?\n" + 
        "                             AND M.ACC_ID = ?\n" + 
        "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
        "                                      AND M.CON_ID NOT IN (?)\n" + 
        "                                     )\n" + 
        "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
        "                                                                                       (?)\n" + 
        "                                     )\n" + 
        "                                 )\n" + 
        "                             AND M.CANCELED IS NULL    \n" + 
        "                             AND M.APPLY_INVOICE_ID = ?\n" + 
        "                            ) WHERE CONG_ID = ?\n" + 
        "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
     "          ) \n" + 
     "      ) \n" + 
     "  )\n" + 
     ")SUBTOTAL,\n" + */
     
     //INICIA BORRADO
    /* "(\n" + 
     " SELECT TRIM(TO_CHAR(NVL(AMOUNT_DISCOUNT,0),'99999990.00')) AMOUNT_DISCOUNT\n" + 
     " \n" + 
     " FROM ACCOUNT_DISCOUNT \n" + 
     " WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ?\n" + 
     ")AMOUNT_DISCOUNT,\n" + */
     //TERMINA BORRADO
     
     /*"( \n" + 
     "  SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM \n" + 
     "  ( \n" + 
     "   SELECT SUM(NVL(AMOUNT,0)) TOTAL FROM \n" + 
     "   ( \n" + 
     "       ( \n" + 
     "           SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT  \n" + 
     "           FROM HIS_MOVEMENTS M  \n" + 
     "           INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
     "           INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
     "           WHERE 1=1   \n" + 
     "           AND INVOICE_PERIOD = ? \n" + 
     "           AND M.ACC_ID = ?  \n" + 
     "           AND MOV_APPLY_PERIOD = ?   \n" + 
     "           AND M.CON_ID NOT IN (?,?)  \n" + 
     "           AND INVOICE_ID = ? \n" + 
     "       )     \n" + 
     "       UNION ALL\n" + 
     "       ( \n" + 
     "          SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT \n" + 
     "          FROM HIS_MOVEMENTS M\n" + 
     "          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
     "          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
     "          WHERE INVOICE_PERIOD = ? \n" + 
     "          AND M.ACC_ID = ? \n" + 
     "          AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?) \n" + 
     "          AND INVOICE_ID = ?  \n" + 
     "       ) " +
     "       UNION ALL \n" + 
     "       (    \n" + 
     "           SELECT SUM(NVL(AMOUNT,0)) AMOUNT \n" + 
     "           FROM  \n" + 
     "           ( \n" + 
        "                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,  \n" + 
        "                                 1 MOV_QUANTITY_R,\n" + 
        "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
        "                         CONG_PRESENTATION_ORDER, \n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES, \n" + 
        "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
        "                    FROM (SELECT M.ACC_ID,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) AMOUNT,\n" + 
        "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TAXES,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   )\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TOTAL,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN C.CONG_ID\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_ID, \n" + 
        "                                 \n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_DESCRIPTION\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_DESCRIPTION,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_PRESENTATION_ORDER\n" + 
        "                                    ELSE 1\n" + 
        "                                 END CONG_PRESENTATION_ORDER\n" + 
        "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
        "                                 ON (C.CON_ID = M.CON_ID)\n" + 
        "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
        "                                                                      )\n" + 
        "                           WHERE INVOICE_PERIOD = ?\n" + 
        "                             AND M.ACC_ID = ?\n" + 
        "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
        "                                      AND M.CON_ID NOT IN (?)\n" + 
        "                                     )\n" + 
        "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
        "                                                                                       (?)\n" + 
        "                                     )\n" + 
        "                                 )\n" + 
        "                             AND M.CANCELED IS NULL    \n" + 
        "                             AND M.APPLY_INVOICE_ID = ?\n" + 
        "                            ) WHERE CONG_ID = ?\n" + 
        "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
     "           ) \n" + 
     "       ) \n" + 
     "  ) \n" + 
     "  UNION ALL \n" + 
     "  ( \n" + 
     "      SELECT SUM(NVL(TAXES,0)) TOTAL FROM \n" + 
     "      (                                                \n" + 
     "          (   \n" + 
     "              SELECT SUM(NVL(TAXES,0)) TAXES FROM \n" + 
     "              ( \n" + 
     "                  SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES \n" + 
     "                  FROM HIS_MOVEMENTS M \n" + 
     "                  INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
     "                  INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
     "                  WHERE 1=1   \n" + 
     "                  AND INVOICE_PERIOD = ? \n" + 
     "                  AND M.ACC_ID = ?  \n" + 
     "                  AND MOV_APPLY_PERIOD = ?   \n" + 
     "                  AND M.CON_ID NOT IN (?,?)  \n" + 
     "                  AND INVOICE_ID = ? \n" + 
     "              ) \n" + 
     "          ) \n" + 
     "          UNION ALL \n" + 
     "          ( \n" + 
     "            SELECT SUM(NVL(TAXES,0)) TAXES \n" + 
     "            FROM  \n" + 
     "            ( \n" + 
        "                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,  \n" + 
        "                                 1 MOV_QUANTITY_R,\n" + 
        "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
        "                         CONG_PRESENTATION_ORDER, \n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES, \n" + 
        "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
        "                    FROM (SELECT M.ACC_ID,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) AMOUNT,\n" + 
        "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TAXES,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   )\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TOTAL,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN C.CONG_ID\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_ID, \n" + 
        "                                 \n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_DESCRIPTION\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_DESCRIPTION,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_PRESENTATION_ORDER\n" + 
        "                                    ELSE 1\n" + 
        "                                 END CONG_PRESENTATION_ORDER\n" + 
        "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
        "                                 ON (C.CON_ID = M.CON_ID)\n" + 
        "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
        "                                                                      )\n" + 
        "                           WHERE INVOICE_PERIOD = ?\n" + 
        "                             AND M.ACC_ID = ?\n" + 
        "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
        "                                      AND M.CON_ID NOT IN (?)\n" + 
        "                                     )\n" + 
        "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
        "                                                                                       (?)\n" + 
        "                                     )\n" + 
        "                                 )\n" + 
        "                             AND M.CANCELED IS NULL    \n" + 
        "                             AND M.APPLY_INVOICE_ID = ?\n" + 
        "                            ) WHERE CONG_ID = ?\n" + 
        "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
     "          ) \n" + 
     "         ) \n" + 
     "  ) \n" + 
     "  )\n" + */
     
     //INICIA BORRADO
     
       /* "      UNION ALL -- (-) DESCUENTO   \n" + 
        "      ( \n" + 
        "       SELECT -(NVL(AMOUNT_DISCOUNT,0)) TOTAL \n" + 
        "       FROM ACCOUNT_DISCOUNT \n" + 
        "       WHERE MOV_APPLY_PERIOD = ? AND ACC_ID = ? \n" + 
        "      )                                              \n" + */
        
    //TERMINA BORRADO
    
    /*    "      UNION ALL-- (-) PRO_BALANCE_APPLIED\n" + 
        "      (\n" + 
        "        SELECT -(NVL(HI.PRO_BALANCE_APPLIED,0)) TOTAL           \n" + 
        "        FROM HIS_INVOICE HI  \n" + 
        "        INNER JOIN LOTS L ON (L.LOT_ID=HI.LOT_ID)\n" + 
        "        INNER JOIN CLIENTS C ON (C.CLN_ID = HI.CLN_ID)\n" + 
        "        INNER JOIN CAT_RESIDENTIAL_ZONE RZN ON (L.RZN_ID = RZN.RZN_ID)\n" + 
        "        INNER JOIN SECTORS SEC ON (SEC.SEC_ID = L.SEC_ID)\n" + 
        "        WHERE HI.CCC_PERIOD = ?\n" + 
        "        AND   HI.ACC_ID      = ?\n" + 
        "        AND   HI.CAC_ID      NOT IN (?,?)\n" + 
        "      )"+
        "      UNION ALL--(+ )ADEUDO\n" + 
        "      (\n" + 
        "        SELECT SUM(NVL(AMOUNT,0)) TOTAL\n" + 
        "        FROM\n" + 
        "        (\n" + 
        "         SELECT   ACC_ID, CONG_ID, CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
        "         CONG_PRESENTATION_ORDER, \n" + 
        "         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
        "         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES, \n" + 
        "         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
        "         FROM (SELECT M.ACC_ID,\n" + 
        "                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                   )\n" + 
        "                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                    * 100\n" + 
        "                    / (  100\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                      )\n" + 
        "                   ) AMOUNT,\n" + 
        "                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                      )\n" + 
        "                    / (  100\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                      )\n" + 
        "                   ) TAXES,\n" + 
        "                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                   )\n" + 
        "                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                    * 100\n" + 
        "                    / (  100\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                      )\n" + 
        "                   )\n" + 
        "                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                      )\n" + 
        "                    / (  100\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                      )\n" + 
        "                   ) TOTAL,\n" + 
        "                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                    THEN C.CONG_ID\n" + 
        "                    ELSE ?\n" + 
        "                 END CONG_ID, \n" + 
        "                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                    THEN CONG_DESCRIPTION\n" + 
        "                    ELSE ?\n" + 
        "                 END CONG_DESCRIPTION,\n" + 
        "                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                    THEN CONG_PRESENTATION_ORDER\n" + 
        "                    ELSE 1\n" + 
        "                 END CONG_PRESENTATION_ORDER\n" + 
        "            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
        "                 ON (C.CON_ID = M.CON_ID)\n" + 
        "                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
        "                                                      )\n" + 
        "           WHERE INVOICE_PERIOD = ?\n" + 
        "             AND M.ACC_ID = ?\n" + 
        "             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
        "                      AND M.CON_ID NOT IN (?)\n" + 
        "                     )\n" + 
        "                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
        "                                                                       (?)\n" + 
        "                     )\n" + 
        "                 )\n" + 
        "             AND M.CANCELED IS NULL\n" + 
        "             AND M.APPLY_INVOICE_ID = ?  \n" + 
        "            ) WHERE CONG_ID = ?\n" +
        "            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER\n" +
        "        ) \n" +
        "      )"+
     ")\n" +
     ")TOTAL,\n" + 
     "(\n" + 
     " SELECT VALUE RFC_COMPANY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")RFC_COMPANY,\n" + 
     "(\n" + 
     " SELECT VALUE NOMBRE_EMPRESA FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")NOMBRE_EMPRESA,\n" + 
     "(\n" + 
     " SELECT VALUE COMPANY_STREET FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")COMPANY_STREET,\n" + 
     "(\n" + 
     " SELECT VALUE COMPANY_EXT_NUMBER FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")COMPANY_EXT_NUMBER,\n" + 
     "(\n" + 
     " SELECT VALUE COMPANY_REZID_ZONE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")COMPANY_REZID_ZONE,\n" + 
     "(\n" + 
     " SELECT VALUE EXECUTE_CITY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")EXECUTE_CITY,\n" + 
     "(\n" + 
     " SELECT VALUE COMPANY_STATE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")COMPANY_STATE,\n" + 
     "(\n" + 
     " SELECT VALUE COMPANY_COUNTRY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")COMPANY_COUNTRY,\n" + 
     "(\n" + 
     " SELECT VALUE COMPANY_CP2 FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
     ")COMPANY_CP2,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  \n" + 
     " WHERE  \n" + 
     " HI.ACC_ID = A.ACC_ID AND  \n" + 
     " A.CLN_ID = C.CLN_ID AND  \n" + 
     " HI.INVOICE_ID = ? \n" + 
     ")CLN_RFC,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME\n"+
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
     " WHERE \n" + 
     " HI.ACC_ID = A.ACC_ID AND \n" + 
     " A.CLN_ID = C.CLN_ID AND \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ")CLN_NAME,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
     " WHERE \n" + 
     " HI.ACC_ID = A.ACC_ID AND  \n" + 
     " A.CLN_ID = C.CLN_ID AND  \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ") CLN_FISC_STREET,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
     " WHERE \n" + 
     " HI.ACC_ID = A.ACC_ID AND \n" + 
     " A.CLN_ID = C.CLN_ID AND \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ") CLN_FISC_STREET_NUM,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM  \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C  \n" + 
     " WHERE  \n" + 
     " HI.ACC_ID = A.ACC_ID AND  \n" + 
     " A.CLN_ID = C.CLN_ID AND  \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ") CLN_FISC_INT_NUM,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
     " WHERE \n" + 
     " HI.ACC_ID = A.ACC_ID AND \n" + 
     " A.CLN_ID = C.CLN_ID AND \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ") CLN_FISC_RESID_ZONE ,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY  \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C\n" + 
     " WHERE \n" + 
     " HI.ACC_ID = A.ACC_ID AND  \n" + 
     " A.CLN_ID = C.CLN_ID AND  \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ") CLN_FISC_CITY,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
     " WHERE \n" + 
     " HI.ACC_ID = A.ACC_ID AND  \n" + 
     " A.CLN_ID = C.CLN_ID AND  \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ")CLN_FISC_STATE,\n" + 
     "(\n" + 
     " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE \n" + 
     " FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C \n" + 
     " WHERE \n" + 
     " HI.ACC_ID = A.ACC_ID AND  \n" + 
     " A.CLN_ID = C.CLN_ID AND  \n" + 
     " HI.INVOICE_ID = ?\n" + 
     ")CLN_FISC_ZIP_CODE,\n" + 
     "(\n" + 
     " SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM\n" + 
     " (                                               \n" + 
     "     (  \n" + 
     "         SELECT SUM(NVL(TAXES,0)) TAXES FROM\n" + 
     "         (\n" + 
     "             SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES\n" + 
     "             FROM HIS_MOVEMENTS M\n" + 
     "             INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) \n" + 
     "             INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) \n" + 
     "             WHERE INVOICE_PERIOD = ?\n" + 
     "             AND M.ACC_ID = ?\n" + 
     "             AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?)\n" + 
     "             AND INVOICE_ID = ?\n" + 
     "         )\n" + 
     "     )\n" + 
     "     UNION ALL \n" + 
     "     (\n" + 
     "       SELECT SUM(NVL(TAXES,0)) TAXES\n" + 
     "       FROM \n" + 
     "       (\n" + 
        "                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,  \n" + 
        "                                 1 MOV_QUANTITY_R,\n" + 
        "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
        "                         CONG_PRESENTATION_ORDER, \n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES, \n" + 
        "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
        "                    FROM (SELECT M.ACC_ID,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) AMOUNT,\n" + 
        "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TAXES,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   )\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TOTAL,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN C.CONG_ID\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_ID, \n" + 
        "                                 \n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_DESCRIPTION\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_DESCRIPTION,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_PRESENTATION_ORDER\n" + 
        "                                    ELSE 1\n" + 
        "                                 END CONG_PRESENTATION_ORDER\n" + 
        "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
        "                                 ON (C.CON_ID = M.CON_ID)\n" + 
        "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
        "                                                                      )\n" + 
        "                           WHERE INVOICE_PERIOD = ?\n" + 
        "                             AND M.ACC_ID = ?\n" + 
        "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
        "                                      AND M.CON_ID NOT IN (?)\n" + 
        "                                     )\n" + 
        "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
        "                                                                                       (?)\n" + 
        "                                     )\n" + 
        "                                 )\n" + 
        "                             AND M.CANCELED IS NULL    \n" + 
        "                             AND M.APPLY_INVOICE_ID = ?\n" + 
        "                            ) WHERE CONG_ID = ?\n" + 
        "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
     "       )  \n" + 
     "     )\n" + 
     " )\n" + 
     ")TAXES\n" + 
     "FROM DUAL";*/
     
    /* COMIENZA QUERY FACTURACION QUE CONSIDERA ADEUDOS ANTERIORES, PARCIALIDADES Y SALDOS A FAVOR */
    /*
    "        WITH TAX AS\n" + 
    "        (\n" + 
    "              SELECT 1 REG, TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND((NVL(PERC_TAXES,0)),2),'99999990.00')) PERC_TAXES  FROM \n" + 
    "              (                                                \n" + 
    "                  (   \n" + 
    "                      SELECT SUM(NVL(TAXES,0)) TAXES, NVL(PERC_TAXES,0) PERC_TAXES FROM \n" + 
    "                      ( \n" + 
    "                          SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES,\n" + 
    "                          M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
    "                          FROM HIS_MOVEMENTS M \n" + 
    "                          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
    "                          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
    "                          WHERE INVOICE_PERIOD = ? \n" + 
    "                          AND M.ACC_ID = ? \n" + 
    "                          AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?) \n" + 
    "                          AND INVOICE_ID = ? \n" + 
    "                      ) \n" + 
    "                      GROUP BY PERC_TAXES\n" + 
    "                  ) \n" + 
    "                  UNION ALL  \n" + 
    "                  ( \n" + 
    "                    SELECT SUM(NVL(TAXES,0)) TAXES, NVL(PERC_TAXES,0) \n" + 
    "                    FROM  \n" + 
    "                    ( \n" + 
    "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,   \n" + 
    "                                                 1 MOV_QUANTITY_R, \n" + 
    "                                         CONG_DESCRIPTION CONG_DESCRIPTION, \n" + 
    "                                         CONG_PRESENTATION_ORDER,  \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT, \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,\n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, 0, (PERC_TAXES) ), 2) PERC_TAXES, \n" + 
    "                                         ROUND (SUM (TOTAL), 2) TOTAL \n" + 
    "                                    FROM (SELECT M.ACC_ID, \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0) \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0) \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0) \n" + 
    "                                                   ) \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
    "                                                    * 100 \n" + 
    "                                                    / (  100 \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
    "                                                      ) \n" + 
    "                                                   ) AMOUNT, \n" + 
    "                                                   NVL (M.MOV_AMOUNT_TAX1, 0) \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0) \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0) \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
    "                                                      ) \n" + 
    "                                                    / (  100 \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
    "                                                      ) \n" + 
    "                                                   ) TAXES, \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0) \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0) \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0) \n" + 
    "                                                   ) \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
    "                                                    * 100 \n" + 
    "                                                    / (  100 \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
    "                                                      ) \n" + 
    "                                                   ) \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0) \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0) \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0) \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
    "                                                      ) \n" + 
    "                                                    / (  100 \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
    "                                                      ) \n" + 
    "                                                   ) TOTAL,\n" + 
    "                                                 M.MOV_PERCENT_TAX1 + M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES, \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
    "                                                    THEN C.CONG_ID \n" + 
    "                                                    ELSE ? \n" + 
    "                                                 END CONG_ID,  \n" + 
    "                                                  \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
    "                                                    THEN CONG_DESCRIPTION \n" + 
    "                                                    ELSE ? \n" + 
    "                                                 END CONG_DESCRIPTION, \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
    "                                                    THEN CONG_PRESENTATION_ORDER \n" + 
    "                                                    ELSE 1 \n" + 
    "                                                 END CONG_PRESENTATION_ORDER \n" + 
    "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C \n" + 
    "                                                 ON (C.CON_ID = M.CON_ID) \n" + 
    "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID \n" + 
    "                                                                                      ) \n" + 
    "                                           WHERE INVOICE_PERIOD = ? \n" + 
    "                                             AND M.ACC_ID = ? \n" + 
    "                                             AND (   (    MOV_APPLY_PERIOD < ? \n" + 
    "                                                      AND M.CON_ID NOT IN (?) \n" + 
    "                                                     ) \n" + 
    "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN \n" + 
    "                                                                                                       (?) \n" + 
    "                                                     ) \n" + 
    "                                                 ) \n" + 
    "                                             AND M.CANCELED IS NULL     \n" + 
    "                                             AND M.APPLY_INVOICE_ID = ? \n" + 
    "                                            ) WHERE CONG_ID = ? \n" + 
    "                                            GROUP BY ACC_ID, CONG_ID, PERC_TAXES, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER\n" + 
    "                    )\n" + 
    "                    GROUP BY PERC_TAXES  \n" + 
    "                  ) \n" + 
    "              )\n" + 
    "              GROUP BY PERC_TAXES\n" + 
    "        ),\n" + 
    "        DATOS  \n" + 
    "        AS ( \n" + 
    "               SELECT 1 REG, replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC, "+
    "              replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, "+
    "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,   "+
    "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM, "+
    "              replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM, "+
    "              replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE, "+
    "              replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY, "+
    "              replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE, "+  
    "              replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE  CLN_FISC_ZIP_CODE  "+
    "              FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C    "+
    "             WHERE HI.ACC_ID = A.ACC_ID   "+
    "               AND A.CLN_ID = C.CLN_ID   "+
    "               AND HI.ACC_ID = ?  "+
    "               AND HI.CCC_PERIOD = ? "+
    "        ), \n" + 
    "        CER AS ( \n" + 
    "            SELECT 1 REG, SERIE_NAME, MIN(TO_NUMBER(FOLIO_NEXT)) FOLIO_NEXT,  \n" + 
    "                   SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION SERIE_NUM_ANIO_APROBACION \n" + 
    "              FROM CFD_SERIES_FOLIOS  \n" + 
    "             WHERE START_FOLIO =  \n" + 
    "                   (  \n" + 
    "                     SELECT MIN(TO_NUMBER(START_FOLIO)) START_FOLIO    \n" + 
    "                       FROM CFD_SERIES_FOLIOS SER   \n" + 
    "                      WHERE 1 = 1   \n" + 
    "                        AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)   \n" + 
    "                        AND SER.ORGANIZATION_ID = 1    \n" + 
    "                   ) \n" + 
    "          GROUP BY SERIE_NAME, SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION \n" + 
    "        ) \n" + 
    "        SELECT  CER.SERIE_NAME, TO_CHAR(CER.FOLIO_NEXT) FOLIO_NEXT, CER.SERIE_NUM_ANIO_APROBACION,   \n" + 
    "                DATOS.CLN_RFC, DATOS.CLN_NAME, DATOS.CLN_FISC_STREET, DATOS.CLN_FISC_STREET_NUM, DATOS.CLN_FISC_INT_NUM, DATOS.CLN_FISC_RESID_ZONE, \n" + 
    "                DATOS.CLN_FISC_CITY, DATOS.CLN_FISC_STATE, DATOS.CLN_FISC_ZIP_CODE,TAX.TAXES, TAX.PERC_TAXES, \n" + 
    "        (  \n" + 
    "             SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(AMOUNT,0)),2),'99999990.00')) SUBTOTAL FROM   \n" + 
    "               (   \n" + 
    "                   (   \n" + 
    "                       SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT    \n" + 
    "                       FROM HIS_MOVEMENTS M    \n" + 
    "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)     \n" + 
    "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)     \n" + 
    "                       WHERE 1=1     \n" + 
    "                       AND INVOICE_PERIOD = ?   \n" + 
    "                       AND M.ACC_ID = ?    \n" + 
    "                       AND MOV_APPLY_PERIOD = ?     \n" + 
    "                       AND M.CON_ID NOT IN (?,?)    \n" + 
    "                       AND INVOICE_ID = ?   \n" + 
    "                   )       \n" + 
    "                   UNION ALL  \n" + 
    "                   (   \n" + 
    "                       SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT   \n" + 
    "                       FROM HIS_MOVEMENTS M  \n" + 
    "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
    "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
    "                       WHERE INVOICE_PERIOD = ?   \n" + 
    "                       AND M.ACC_ID = ?   \n" + 
    "                       AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?)   \n" + 
    "                       AND INVOICE_ID = ?    \n" + 
    "                   )   \n" + 
    "                   UNION ALL   \n" + 
    "                   (      \n" + 
    "                       SELECT SUM(NVL(AMOUNT,0)) AMOUNT   \n" + 
    "                       FROM    \n" + 
    "                       (   \n" + 
    "                SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
    "                                                 1 MOV_QUANTITY_R,  \n" + 
    "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
    "                                         CONG_PRESENTATION_ORDER,   \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ),2) TAXES,   \n" + 
    "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
    "                                    FROM (SELECT M.ACC_ID,  \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                                   )  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * 100  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) AMOUNT,  \n" + 
    "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) TAXES,  \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                                   )  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * 100  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   )  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) TOTAL,  \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN C.CONG_ID  \n" + 
    "                                                    ELSE ?  \n" + 
    "                                                 END CONG_ID,   \n" + 
    "                                                   \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN CONG_DESCRIPTION  \n" + 
    "                                                    ELSE ?  \n" + 
    "                                                 END CONG_DESCRIPTION,  \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
    "                                                    ELSE 1  \n" + 
    "                                                 END CONG_PRESENTATION_ORDER  \n" + 
    "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
    "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
    "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
    "                                                                                      )  \n" + 
    "                                           WHERE INVOICE_PERIOD = ?  \n" + 
    "                                             AND M.ACC_ID = ?  \n" + 
    "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
    "                                                      AND M.CON_ID NOT IN (?)  \n" + 
    "                                                     )  \n" + 
    "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
    "                                                                                                       (?)  \n" + 
    "                                                     )  \n" + 
    "                                                 )  \n" + 
    "                                             AND M.CANCELED IS NULL      \n" + 
    "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
    "                                            ) WHERE CONG_ID = ?  \n" + 
    "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
    "                       )   \n" + 
    "                   )   \n" + 
    "               ) \n" + 
    "        )SUBTOTAL, \n" + 
    "        (  \n" + 
    "               SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM   \n" + 
    "               (   \n" + 
    "                SELECT SUM(NVL(AMOUNT,0)) TOTAL FROM   \n" + 
    "                (   \n" + 
    "                    (   \n" + 
    "                        SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT    \n" + 
    "                        FROM HIS_MOVEMENTS M    \n" + 
    "                        INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)     \n" + 
    "                        INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)     \n" + 
    "                        WHERE 1=1     \n" + 
    "                        AND INVOICE_PERIOD = ?   \n" + 
    "                        AND M.ACC_ID = ?    \n" + 
    "                        AND MOV_APPLY_PERIOD = ?     \n" + 
    "                        AND M.CON_ID NOT IN (?,?)    \n" + 
    "                        AND INVOICE_ID = ?   \n" + 
    "                    )       \n" + 
    "                    UNION ALL  \n" + 
    "                    (   \n" + 
    "                       SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT   \n" + 
    "                       FROM HIS_MOVEMENTS M  \n" + 
    "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
    "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
    "                       WHERE INVOICE_PERIOD = ?   \n" + 
    "                       AND M.ACC_ID = ?   \n" + 
    "                       AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?)   \n" + 
    "                       AND INVOICE_ID = ?    \n" + 
    "                    )   \n" + 
    "                    UNION ALL   \n" + 
    "                    (      \n" + 
    "                        SELECT SUM(NVL(AMOUNT,0)) AMOUNT   \n" + 
    "                        FROM    \n" + 
    "                        (   \n" + 
    "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
    "                                                 1 MOV_QUANTITY_R,  \n" + 
    "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
    "                                         CONG_PRESENTATION_ORDER,   \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
    "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
    "                                    FROM (SELECT M.ACC_ID,  \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                                   )  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * 100  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) AMOUNT,  \n" + 
    "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) TAXES,  \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                                   )  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * 100  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   )  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) TOTAL,  \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN C.CONG_ID  \n" + 
    "                                                    ELSE ?  \n" + 
    "                                                 END CONG_ID,   \n" + 
    "                                                   \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN CONG_DESCRIPTION  \n" + 
    "                                                    ELSE ?  \n" + 
    "                                                 END CONG_DESCRIPTION,  \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
    "                                                    ELSE 1  \n" + 
    "                                                 END CONG_PRESENTATION_ORDER  \n" + 
    "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
    "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
    "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
    "                                                                                      )  \n" + 
    "                                           WHERE INVOICE_PERIOD = ?  \n" + 
    "                                             AND M.ACC_ID = ?  \n" + 
    "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
    "                                                      AND M.CON_ID NOT IN (?)  \n" + 
    "                                                     )  \n" + 
    "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
    "                                                                                                       (?)  \n" + 
    "                                                     )  \n" + 
    "                                                 )  \n" + 
    "                                             AND M.CANCELED IS NULL      \n" + 
    "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
    "                                            ) WHERE CONG_ID = ?  \n" + 
    "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
    "                        )   \n" + 
    "                    )   \n" + 
    "               )   \n" + 
    "               UNION ALL   \n" + 
    "               (   \n" + 
    "                   SELECT SUM(NVL(TAXES,0)) TOTAL FROM   \n" + 
    "                   (                                                  \n" + 
    "                       (     \n" + 
    "                           SELECT SUM(NVL(TAXES,0)) TAXES FROM   \n" + 
    "                           (   \n" + 
    "                               SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES   \n" + 
    "                               FROM HIS_MOVEMENTS M   \n" + 
    "                               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)    \n" + 
    "                               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)    \n" + 
    "                               WHERE 1=1     \n" + 
    "                               AND INVOICE_PERIOD = ?   \n" + 
    "                               AND M.ACC_ID = ?    \n" + 
    "                               AND MOV_APPLY_PERIOD = ?     \n" + 
    "                               AND M.CON_ID NOT IN (?,?)    \n" + 
    "                               AND INVOICE_ID = ?   \n" + 
    "                           )   \n" + 
    "                       )   \n" + 
    "                       UNION ALL   \n" + 
    "                       (   \n" + 
    "                         SELECT SUM(NVL(TAXES,0)) TAXES   \n" + 
    "                         FROM    \n" + 
    "                         (   \n" + 
    "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
    "                                                 1 MOV_QUANTITY_R,  \n" + 
    "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
    "                                         CONG_PRESENTATION_ORDER,   \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
    "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
    "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
    "                                    FROM (SELECT M.ACC_ID,  \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                                   )  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * 100  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) AMOUNT,  \n" + 
    "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) TAXES,  \n" + 
    "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                                   )  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * 100  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   )  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                    / (  100  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                                      )  \n" + 
    "                                                   ) TOTAL,  \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN C.CONG_ID  \n" + 
    "                                                    ELSE ?  \n" + 
    "                                                 END CONG_ID,   \n" + 
    "                                                   \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN CONG_DESCRIPTION  \n" + 
    "                                                    ELSE ?  \n" + 
    "                                                 END CONG_DESCRIPTION,  \n" + 
    "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
    "                                                    ELSE 1  \n" + 
    "                                                 END CONG_PRESENTATION_ORDER  \n" + 
    "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
    "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
    "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
    "                                                                                      )  \n" + 
    "                                           WHERE INVOICE_PERIOD = ?  \n" + 
    "                                             AND M.ACC_ID = ?  \n" + 
    "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
    "                                                      AND M.CON_ID NOT IN (?)  \n" + 
    "                                                     )  \n" + 
    "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
    "                                                                                                       (?)  \n" + 
    "                                                     )  \n" + 
    "                                                 )  \n" + 
    "                                             AND M.CANCELED IS NULL      \n" + 
    "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
    "                                            ) WHERE CONG_ID = ?  \n" + 
    "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
    "                       )   \n" + 
    "                      )   \n" + 
    "               )   \n" + 
    "               )  \n" + 
    "                      UNION ALL-- (-) PRO_BALANCE_APPLIED  \n" + 
    "                      (  \n" + 
    "                        SELECT -(NVL(HI.PRO_BALANCE_APPLIED,0)) TOTAL             \n" + 
    "                        FROM HIS_INVOICE HI    \n" + 
    "                        INNER JOIN LOTS L ON (L.LOT_ID=HI.LOT_ID)  \n" + 
    "                        INNER JOIN CLIENTS C ON (C.CLN_ID = HI.CLN_ID)  \n" + 
    "                        INNER JOIN CAT_RESIDENTIAL_ZONE RZN ON (L.RZN_ID = RZN.RZN_ID)  \n" + 
    "                        INNER JOIN SECTORS SEC ON (SEC.SEC_ID = L.SEC_ID)  \n" + 
    "                        WHERE HI.CCC_PERIOD = ?  \n" + 
    "                        AND   HI.ACC_ID      = ?  \n" + 
    "                        AND   HI.CAC_ID      NOT IN (?,?)  \n" + 
    "                      ) \n" + 
    "                      UNION ALL--(+ )ADEUDO  \n" + 
    "                      (  \n" + 
    "                        SELECT SUM(NVL(AMOUNT,0)) TOTAL  \n" + 
    "                        FROM  \n" + 
    "                        (  \n" + 
    "                         SELECT   ACC_ID, CONG_ID, CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
    "                         CONG_PRESENTATION_ORDER,   \n" + 
    "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
    "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
    "                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
    "                         FROM (SELECT M.ACC_ID,  \n" + 
    "                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                   )  \n" + 
    "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                    * 100  \n" + 
    "                                    / (  100  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                      )  \n" + 
    "                                   ) AMOUNT,  \n" + 
    "                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                      )  \n" + 
    "                                    / (  100  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                      )  \n" + 
    "                                   ) TAXES,  \n" + 
    "                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
    "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
    "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
    "                                   )  \n" + 
    "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                    * 100  \n" + 
    "                                    / (  100  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                      )  \n" + 
    "                                   )  \n" + 
    "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
    "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
    "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
    "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
    "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                      )  \n" + 
    "                                    / (  100  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
    "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
    "                                      )  \n" + 
    "                                   ) TOTAL,  \n" + 
    "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                    THEN C.CONG_ID  \n" + 
    "                                    ELSE ?  \n" + 
    "                                 END CONG_ID,   \n" + 
    "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                    THEN CONG_DESCRIPTION  \n" + 
    "                                    ELSE ?  \n" + 
    "                                 END CONG_DESCRIPTION,  \n" + 
    "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
    "                                    THEN CONG_PRESENTATION_ORDER  \n" + 
    "                                    ELSE 1  \n" + 
    "                                 END CONG_PRESENTATION_ORDER  \n" + 
    "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
    "                                 ON (C.CON_ID = M.CON_ID)  \n" + 
    "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
    "                                                                      )  \n" + 
    "                           WHERE INVOICE_PERIOD = ?  \n" + 
    "                             AND M.ACC_ID = ?  \n" + 
    "                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
    "                                      AND M.CON_ID NOT IN (?)  \n" + 
    "                                     )  \n" + 
    "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
    "                                                                                       (?)  \n" + 
    "                                     )  \n" + 
    "                                 )  \n" + 
    "                             AND M.CANCELED IS NULL  \n" + 
    "                             AND M.APPLY_INVOICE_ID = ?    \n" + 
    "                            ) WHERE CONG_ID = ? \n" + 
    "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
    "                        )  \n" + 
    "                      ) \n" + 
    "             ) \n" + 
    "         \n" + 
    "        )TOTAL  \n" + 
    "        FROM DATOS, CER, TAX  \n" + 
    "        WHERE 1=1  \n" + 
    "        AND DATOS.REG = CER.REG \n" + 
    "        AND TAX.REG = DATOS.REG \n" + 
    "        AND TAX.REG = CER.REG \n" + 
    "        AND DATOS.REG = 1  ORDER BY PERC_TAXES";
    */
    
    /* TERMINA QUERY FACTURACION QUE CONSIDERA ADEUDOS ANTERIORES, PARCIALIDADES Y SALDOS A FAVOR */
    
    /* COMIENZA QUERY FACTURACION QUE NO CONSIDERA ADEUDOS ANTERIORES, NI PARCIALIDADES, NI SALDOS A FAVOR */
    
     "        WITH TAX AS\n" + 
     "        (\n" + 
     "              SELECT 1 REG, TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND((NVL(PERC_TAXES,0)),2),'99999990.00')) PERC_TAXES  FROM \n" + 
     "              (                                                \n" + 
     "                  (   \n" + 
     "                      SELECT SUM(NVL(TAXES,0)) TAXES, NVL(PERC_TAXES,0) PERC_TAXES FROM \n" + 
     "                      ( \n" + 
     "                          SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES,\n" + 
     "                          M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
     "                          FROM HIS_MOVEMENTS M \n" + 
     "                          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
     "                          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
     "                          WHERE INVOICE_PERIOD = ? \n" + 
     "                          AND M.ACC_ID = ? \n" + 
     "                          AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?,?) \n" + 
     "                          AND INVOICE_ID = ? \n" + 
     "                      ) \n" + 
     "                      GROUP BY PERC_TAXES\n" + 
     "                  ) \n" + 
     "                  UNION ALL  \n" + 
     "                  ( \n" + 
     "                    SELECT SUM(NVL(TAXES,0)) TAXES, NVL(PERC_TAXES,0) \n" + 
     "                    FROM  \n" + 
     "                    ( \n" + 
     "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,   \n" + 
     "                                                 1 MOV_QUANTITY_R, \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION, \n" + 
     "                                         CONG_PRESENTATION_ORDER,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT, \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,\n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, (PERC_TAXES) ), 2) PERC_TAXES, \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL \n" + 
     "                                    FROM (SELECT M.ACC_ID, \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0) \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0) \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0) \n" + 
     "                                                   ) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * 100 \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) AMOUNT, \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) TAXES, \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0) \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0) \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0) \n" + 
     "                                                   ) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * 100 \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) TOTAL,\n" + 
     "                                                 M.MOV_PERCENT_TAX1 + M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES, \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
     "                                                    THEN C.CONG_ID \n" + 
     "                                                    ELSE ? \n" + 
     "                                                 END CONG_ID,  \n" + 
     "                                                  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
     "                                                    THEN CONG_DESCRIPTION \n" + 
     "                                                    ELSE ? \n" + 
     "                                                 END CONG_DESCRIPTION, \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER \n" + 
     "                                                    ELSE 1 \n" + 
     "                                                 END CONG_PRESENTATION_ORDER \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID) \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID \n" + 
     "                                                                                      ) \n" + 
     "                                           WHERE INVOICE_PERIOD = ? \n" + 
     "                                             AND M.ACC_ID = ? \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ? \n" + 
     "                                                      AND M.CON_ID NOT IN (?) \n" + 
     "                                                     ) \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN \n" + 
     "                                                                                                       (?) \n" + 
     "                                                     ) \n" + 
     "                                                 ) \n" + 
     "                                             AND M.CANCELED IS NULL     \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ? \n" + 
     "                                            ) WHERE CONG_ID = ? \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, PERC_TAXES, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER\n" + 
     "                    )\n" + 
     "                    GROUP BY PERC_TAXES  \n" + 
     "                  ) \n" + 
     "              )\n" + 
     "              GROUP BY PERC_TAXES\n" + 
     "        ),\n" + 
     "        DATOS  \n" + 
     "        AS ( \n" + 
     "               SELECT 1 REG, replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC, "+
     "              replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,   "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE, "+  
     "              replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE  CLN_FISC_ZIP_CODE  "+
     "              FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C    "+
     "             WHERE HI.ACC_ID = A.ACC_ID   "+
     "               AND A.CLN_ID = C.CLN_ID   "+
     "               AND HI.ACC_ID = ?  "+
     "               AND HI.CCC_PERIOD = ? "+
     "        ) \n" + 
     /* Se quita la obtencion de los certificados
     "        ,CER AS ( \n" + 
     "            SELECT 1 REG, SERIE_NAME, MIN(TO_NUMBER(FOLIO_NEXT)) FOLIO_NEXT,  \n" + 
     "                   SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION SERIE_NUM_ANIO_APROBACION \n" + 
     "              FROM CFD_SERIES_FOLIOS  \n" + 
     "             WHERE START_FOLIO =  \n" + 
     "                   (  \n" + 
     "                     SELECT MIN(TO_NUMBER(START_FOLIO)) START_FOLIO    \n" + 
     "                       FROM CFD_SERIES_FOLIOS SER   \n" + 
     "                      WHERE 1 = 1   \n" + 
     "                        AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)   \n" + 
     "                        AND SER.ORGANIZATION_ID = 1    \n" + 
     "                   ) \n" + 
     "          GROUP BY SERIE_NAME, SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION \n" + 
     "        ) \n" + 
     */
     "        SELECT  \n" +
     //Se quita la obtencion de los certificados
     //"                CER.SERIE_NAME, TO_CHAR(CER.FOLIO_NEXT) FOLIO_NEXT, CER.SERIE_NUM_ANIO_APROBACION,   \n" + 
     "                DATOS.CLN_RFC, DATOS.CLN_NAME, DATOS.CLN_FISC_STREET, DATOS.CLN_FISC_STREET_NUM, DATOS.CLN_FISC_INT_NUM, DATOS.CLN_FISC_RESID_ZONE, \n" + 
     "                DATOS.CLN_FISC_CITY, DATOS.CLN_FISC_STATE, DATOS.CLN_FISC_ZIP_CODE,TAX.TAXES, TAX.PERC_TAXES, \n" + 
     "        (  \n" + 
     "             SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(AMOUNT,0)),2),'99999990.00')) SUBTOTAL FROM   \n" + 
     "               (   \n" + 
     // INICIA QUERY CONCEPTOS DEL MES
     "                   (   \n" + 
     "                       SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT    \n" + 
     "                       FROM HIS_MOVEMENTS M    \n" + 
     "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)     \n" + 
     "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)     \n" + 
     "                       WHERE 1=1     \n" + 
     "                       AND INVOICE_PERIOD = ?   \n" + 
     "                       AND M.ACC_ID = ?    \n" + 
     "                       AND MOV_APPLY_PERIOD = ?     \n" + 
     "                       AND M.CON_ID NOT IN (?,?)    \n" + 
     "                       AND INVOICE_ID = ?   \n" + 
     "                   )       \n" + 
     // TERMINA QUERY CONCEPTOS DEL MES
     // INICIA QUERY PARCIALIDAD, NO SON CONSIDERADAS
     /*"                   UNION ALL  \n" + 
     "                   (   \n" + 
     "                       SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT   \n" + 
     "                       FROM HIS_MOVEMENTS M  \n" + 
     "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
     "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
     "                       WHERE INVOICE_PERIOD = ?   \n" + 
     "                       AND M.ACC_ID = ?   \n" + 
     "                       AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?)   \n" + 
     "                       AND INVOICE_ID = ?    \n" + 
     "                   )   \n" + */
     //TERMINA QUERY PARCIALIDAD, NO SON CONSIDERADAS
     //INICIA QUERY RECARGOS
     "                   UNION ALL   \n" + 
     "                   (      \n" + 
     "                       SELECT SUM(NVL(AMOUNT,0)) AMOUNT   \n" + 
     "                       FROM    \n" + 
     "                       (   \n" + 
     "                SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
     "                                                 1 MOV_QUANTITY_R,  \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                                         CONG_PRESENTATION_ORDER,   \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ),2) TAXES,   \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                                    FROM (SELECT M.ACC_ID,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) AMOUNT,  \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TAXES,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   )  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TOTAL,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN C.CONG_ID  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_ID,   \n" + 
     "                                                   \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_DESCRIPTION  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_DESCRIPTION,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                                    ELSE 1  \n" + 
     "                                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                                      )  \n" + 
     "                                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                                             AND M.ACC_ID = ?  \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                                     )  \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
     "                                            ) WHERE CONG_ID = ?  \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                       )   \n" + 
     //TERMINA QUERY RECARGOS
     "                   )   \n" + 
     "               ) \n" + 
     "        )SUBTOTAL, \n" + 
     "        (  \n" + 
     "               SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM   \n" + 
     "               (   \n" + 
     "                SELECT SUM(NVL(AMOUNT,0)) TOTAL FROM   \n" + 
     "                (   \n" + 
     // INICIA QUERY CONCEPTOS DEL MES
     "                    (   \n" + 
     "                        SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT    \n" + 
     "                        FROM HIS_MOVEMENTS M    \n" + 
     "                        INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)     \n" + 
     "                        INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)     \n" + 
     "                        WHERE 1=1     \n" + 
     "                        AND INVOICE_PERIOD = ?   \n" + 
     "                        AND M.ACC_ID = ?    \n" + 
     "                        AND MOV_APPLY_PERIOD = ?     \n" + 
     "                        AND M.CON_ID NOT IN (?,?)    \n" + 
     "                        AND INVOICE_ID = ?   \n" + 
     "                    )       \n" + 
     // TERMINA QUERY CONCEPTOS DEL MES
    // INICIA QUERY PARCIALIDAD, NO SON CONSIDERADAS LAS PARCIALIDADES
    /* "                    UNION ALL  \n" + 
     "                    (   \n" + 
     "                       SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT   \n" + 
     "                       FROM HIS_MOVEMENTS M  \n" + 
     "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
     "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
     "                       WHERE INVOICE_PERIOD = ?   \n" + 
     "                       AND M.ACC_ID = ?   \n" + 
     "                       AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?)   \n" + 
     "                       AND INVOICE_ID = ?    \n" + 
     "                    )   \n" + */
    // TERMINA QUERY PARCIALIDAD, NO SON CONSIDERADAS LAS PARCIALIDADES
    // INICIA QUERY RECARGOS
     "                    UNION ALL   \n" + 
     "                    (      \n" + 
     "                        SELECT SUM(NVL(AMOUNT,0)) AMOUNT   \n" + 
     "                        FROM    \n" + 
     "                        (   \n" + 
     "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
     "                                                 1 MOV_QUANTITY_R,  \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                                         CONG_PRESENTATION_ORDER,   \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                                    FROM (SELECT M.ACC_ID,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) AMOUNT,  \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TAXES,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   )  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TOTAL,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN C.CONG_ID  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_ID,   \n" + 
     "                                                   \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_DESCRIPTION  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_DESCRIPTION,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                                    ELSE 1  \n" + 
     "                                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                                      )  \n" + 
     "                                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                                             AND M.ACC_ID = ?  \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                                     )  \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
     "                                            ) WHERE CONG_ID = ?  \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                        )   \n" + 
     "                    )   \n" + 
     "               )   \n" + 
     // TERMINA QUERY RECARGOS
     "               UNION ALL   \n" + 
     "               (   \n" +
     // INICIA QUERY DE IVA DE CONCEPTOS
     "                   SELECT SUM(NVL(TAXES,0)) TOTAL FROM   \n" + 
     "                   (                                                  \n" + 
     "                       (     \n" + 
     "                           SELECT SUM(NVL(TAXES,0)) TAXES FROM   \n" + 
     "                           (   \n" + 
     "                               SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES   \n" + 
     "                               FROM HIS_MOVEMENTS M   \n" + 
     "                               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)    \n" + 
     "                               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)    \n" + 
     "                               WHERE 1=1     \n" + 
     "                               AND INVOICE_PERIOD = ?   \n" + 
     "                               AND M.ACC_ID = ?    \n" + 
     "                               AND MOV_APPLY_PERIOD = ?     \n" + 
     "                               AND M.CON_ID NOT IN (?,?)    \n" + 
     "                               AND INVOICE_ID = ?   \n" + 
     "                           )   \n" + 
     "                       )   \n" +
     // TERMINA QUERY DE IVA DE CONCEPTOS
     // INICIA QUERY DE IVA DE RECARGOS
     "                       UNION ALL   \n" + 
     "                       (   \n" + 
     "                         SELECT SUM(NVL(TAXES,0)) TAXES   \n" + 
     "                         FROM    \n" + 
     "                         (   \n" + 
     "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
     "                                                 1 MOV_QUANTITY_R,  \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                                         CONG_PRESENTATION_ORDER,   \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                                    FROM (SELECT M.ACC_ID,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) AMOUNT,  \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TAXES,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   )  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TOTAL,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN C.CONG_ID  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_ID,   \n" + 
     "                                                   \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_DESCRIPTION  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_DESCRIPTION,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                                    ELSE 1  \n" + 
     "                                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                                      )  \n" + 
     "                                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                                             AND M.ACC_ID = ?  \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                                     )  \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
     "                                            ) WHERE CONG_ID = ?  \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                       )   \n" + 
     "                      )   \n" + 
     "               )   \n" + 
     "               )  \n" + 
     //TERMINA QUERY DE IVA DE RECARGOS
     //INICIA QUERY DE SALDO A FAVOR APLICADO, NO SON CONSIDERADOS
     /*"                      UNION ALL-- (-) PRO_BALANCE_APPLIED  \n" + 
     "                      (  \n" + 
     "                        SELECT -(NVL(HI.PRO_BALANCE_APPLIED,0)) TOTAL             \n" + 
     "                        FROM HIS_INVOICE HI    \n" + 
     "                        INNER JOIN LOTS L ON (L.LOT_ID=HI.LOT_ID)  \n" + 
     "                        INNER JOIN CLIENTS C ON (C.CLN_ID = HI.CLN_ID)  \n" + 
     "                        INNER JOIN CAT_RESIDENTIAL_ZONE RZN ON (L.RZN_ID = RZN.RZN_ID)  \n" + 
     "                        INNER JOIN SECTORS SEC ON (SEC.SEC_ID = L.SEC_ID)  \n" + 
     "                        WHERE HI.CCC_PERIOD = ?  \n" + 
     "                        AND   HI.ACC_ID      = ?  \n" + 
     "                        AND   HI.CAC_ID      NOT IN (?,?)  \n" + 
     "                      ) \n" + */
     //TERMINA QUERY DE SALDO A FAVOR APLICADO, NO SON CONSIDERADOS
     //INICIA QUERY ADUEDOS, NO SON CONSIDERADOS
     /*"                      UNION ALL--(+ )ADEUDO  \n" + 
     "                      (  \n" + 
     "                        SELECT SUM(NVL(AMOUNT,0)) TOTAL  \n" + 
     "                        FROM  \n" + 
     "                        (  \n" + 
     "                         SELECT   ACC_ID, CONG_ID, CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                         CONG_PRESENTATION_ORDER,   \n" + 
     "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
     "                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                         FROM (SELECT M.ACC_ID,  \n" + 
     "                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                   )  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * 100  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   ) AMOUNT,  \n" + 
     "                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   ) TAXES,  \n" + 
     "                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                   )  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * 100  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   )  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   ) TOTAL,  \n" + 
     "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                    THEN C.CONG_ID  \n" + 
     "                                    ELSE ?  \n" + 
     "                                 END CONG_ID,   \n" + 
     "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                    THEN CONG_DESCRIPTION  \n" + 
     "                                    ELSE ?  \n" + 
     "                                 END CONG_DESCRIPTION,  \n" + 
     "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                    ELSE 1  \n" + 
     "                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                      )  \n" + 
     "                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                             AND M.ACC_ID = ?  \n" + 
     "                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                     )  \n" + 
     "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                       (?)  \n" + 
     "                                     )  \n" + 
     "                                 )  \n" + 
     "                             AND M.CANCELED IS NULL  \n" + 
     "                             AND M.APPLY_INVOICE_ID = ?    \n" + 
     "                            ) WHERE CONG_ID = ? \n" + 
     "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                        )  \n" + 
     "                      ) \n" + */
     //TERMINA QUERY ADEUDOS, NO SON CONSIDERADOS
     "             ) \n" + 
     "         \n" + 
     "        )TOTAL  \n" + 
     "        FROM DATOS, " +
     //Se quita la obtencion de los certificados
     //"        CER, \n " +
     "        TAX  \n" + 
     "        WHERE 1=1  \n" + 
     //Se quita la obtencion de los certificados
     //"        AND DATOS.REG = CER.REG \n" + 
     "        AND TAX.REG(+) = DATOS.REG \n" + 
     //"        AND TAX.REG = CER.REG \n" + 
     "        AND DATOS.REG = 1  ORDER BY PERC_TAXES";
    
    /* TERMINA QUERY FACTURACION QUE NO CONSIDERA ADEUDOS ANTERIORES, NI PARCIALIDADES, NI SALDOS A FAVOR */
    
    
    public static List getDatosHeaderFooter(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        //INICIA IVA
        
         lParams.add(new String(cccPeriod));  
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
         
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        
        //TERMINA IVA
        
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        
        //INICIA SUBTOTAL
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
       
       //INICIA NO CONSIDERAMOS PARCIALIDADES  
         /*lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));*/
      //TERMINA NO CONSIDERAMOS PARCIALIDADES
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        //TERMINA SUBTOTAL
        
        //TOTAL
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
       
       //NO CONSIDERAMOS PARCIALIDADES  
       /*  lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId)); */
       //NO CONSIDERAMOS PARCIALIDADES
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new Long(invoiceId));
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         
         //lParams.add(new String(cccPeriod));
         //lParams.add(new Long(accId));
         
         //INICIA NO CONSIDERAMOS SALDO A FAVOR APLICADO
         
         /*lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new Long(Constants.CAC_ID_NO_CORTE_NO_RECIBOS));
         lParams.add(new Long(Constants.CAC_ID_NO_RECIBOS));*/
         
         //TERMINA NO CONSIDERAMOS SALDO A FAVOR APLICADO
        
        //INICIA NO CONSIDERAMOS LOS ADEUDOS 
        /*
         //lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006 --ADEUDOS
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         
         */
         
       //TERMINA NO CONSIDERAMOS LOS ADEUDOS
        //TERMINA TOTAL
        
        
        
        /*lParams.add(new String(Constants.NUMBER_CERTIFICATE));
        
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000*/
        
        //INICIA BORRADO
        
        //lParams.add(new String(cccPeriod)); 
        //lParams.add(new Long(accId));
        
        //TERMINA BORRADO
        
        /*lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000*/
        
        //INICIA BORRADO
        
        //lParams.add(new String(cccPeriod));
        //lParams.add(new Long(accId));
        
        //TERMINA BORRADO
        
        /*lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new Long(Constants.CAC_ID_NO_CORTE_NO_RECIBOS));
        lParams.add(new Long(Constants.CAC_ID_NO_RECIBOS));*/
        
        //INICIA BORRADO
        
        //lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006 --ADEUDOS
        
        //TERMINA BORRADO
        
        /*lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        
        lParams.add(new String(Constants.RFC_COMPANY));
        lParams.add(new String(Constants.NOMBRE_EMPRESA));
        lParams.add(new String(Constants.COMPANY_STREET));
        lParams.add(new String(Constants.COMPANY_EXT_NUMBER));
        lParams.add(new String(Constants.COMPANY_REZID_ZONE));
        lParams.add(new String(Constants.EXECUTE_CITY));
        lParams.add(new String(Constants.COMPANY_STATE));
        lParams.add(new String(Constants.COMPANY_COUNTRY));
        lParams.add(new String(Constants.COMPANY_CP2));
        
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new String(cccPeriod));  
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(invoiceId));
        
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(invoiceId));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000*/
        
        //log.debug("sSQL->"+GET_DATOS_HEADER_FOOTER+"<-");
        
        
    
        
        List lTmp = DataAccessObject.select(GET_DATOS_HEADER_FOOTER, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return new ArrayList();
    }

///

     private static final String GET_DATOS_BODY = 
     /*"    SELECT MOV_QUANTITY, CONG_DESCRIPTION,MOV_PRICE,MOV_SUBTOTAL\n" + 
     "    FROM\n" + 
     "    (\n" + 
     "     (\n" + 
     "        SELECT '1' MOV_QUANTITY, CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
     "        ,CONG_PRESENTATION_ORDER,0 con_id, 0 acc_id, 1 PRIORIDAD    \n" + 
     "        FROM \n" + 
     "        ( \n" + 
     "          SELECT M.ACC_ID, \n" + 
     "          (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) AMOUNT, \n" + 
     "          NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES,  \n" + 
     "          (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + \n" + 
     "          NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL  \n" + 
     "          ,DECODE(C.CONG_ID,?,C.CONG_ID,?) CONG_ID, DECODE(C.CONG_ID,?,CONG_DESCRIPTION,?) CONG_DESCRIPTION,DECODE(C.CONG_ID,?,CONG_PRESENTATION_ORDER,1)  CONG_PRESENTATION_ORDER \n" + 
     "          FROM       HIS_MOVEMENTS           M  \n" + 
     "          INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID)   \n" + 
     "          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
     "          WHERE INVOICE_PERIOD = ? AND M.ACC_ID = ? \n" + 
     "          AND \n" + 
     "             ((MOV_APPLY_PERIOD < ? AND M.CON_ID NOT IN (?))  \n" + 
     "          OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN (?)))    \n" + 
     "        ) \n" + 
     "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER\n" + 
     "        \n" + 
     "    )\n" + 
     "    UNION\n" + 
     "    (\n" + 
     "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
     "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 2 PRIORIDAD\n" + 
     "        FROM \n" + 
     "        (\n" + 
     "               SELECT M.MOV_QUANTITY,CON_DESCRIPTION,M.MOV_PRICE,M.MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,acc_id\n" + 
     "               FROM HIS_MOVEMENTS M \n" + 
     "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
     "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
     "               WHERE INVOICE_PERIOD = ? \n" + 
     "               AND M.ACC_ID = ?  \n" + 
     "               AND MOV_APPLY_PERIOD = ?   \n" + 
     "               AND M.CON_ID NOT IN (?)  \n" + 
     "               AND INVOICE_ID = ? \n" + 
     "        ) \n" + 
     "    )\n" + 
     "    ORDER BY PRIORIDAD,CONG_PRESENTATION_ORDER,CON_ID\n" + 
     "    )\n" + 
     "    ";*/
     
     /* INICIA QUERY QUE CONSIDERA ADEUDOS ANTERIORES Y PARCIALIDADES */
     
    /*  "    SELECT MOV_QUANTITY,  replace(replace(replace(replace(replace(CONG_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CONG_DESCRIPTION CONG_DESCRIPTION,MOV_PRICE,MOV_SUBTOTAL\n" + 
      "    FROM\n" + 
      "    (\n" + 
      "     (\n" + 
      "        SELECT '1' MOV_QUANTITY,CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
      "        ,CONG_PRESENTATION_ORDER, 0 con_id,  acc_id, 1 PRIORIDAD    \n" + 
      "        FROM \n" + 
      "        ( \n" + 
        "                    SELECT   ACC_ID, CONG_ID, \n" + 
        "                                 1 MOV_QUANTITY,\n" + 
        "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
        "                         CONG_PRESENTATION_ORDER, \n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) )) TAXES, \n" + 
        "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
        "                    FROM (SELECT M.ACC_ID,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) AMOUNT,\n" + 
        "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TAXES,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   )\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TOTAL,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN C.CONG_ID\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_ID, \n" + 
        "                                 \n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_DESCRIPTION\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_DESCRIPTION,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_PRESENTATION_ORDER\n" + 
        "                                    ELSE 1\n" + 
        "                                 END CONG_PRESENTATION_ORDER\n" + 
        "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
        "                                 ON (C.CON_ID = M.CON_ID)\n" + 
        "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
        "                                                                      )\n" + 
        "                           WHERE INVOICE_PERIOD = ?\n" + 
        "                             AND M.ACC_ID = ?\n" + 
        "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
        "                                      AND M.CON_ID NOT IN (?)\n" + 
        "                                     )\n" + 
        "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
        "                                                                                       (?)\n" + 
        "                                     )\n" + 
        "                                 )\n" + 
        "                             AND M.CANCELED IS NULL    \n" + 
        "                             AND M.APPLY_INVOICE_ID = ?\n" + 
        "                            ) WHERE CONG_ID = ?\n" + 
        "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
      "        ) \n" + 
      "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER\n" + 
      "        \n" + 
      "    )\n" + 
        "    UNION ALL\n" + 
        "    (\n" + 
        "        SELECT '1' MOV_QUANTITY, CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
        "        ,CONG_PRESENTATION_ORDER, ? con_id,  acc_id, 4 PRIORIDAD    \n" + 
        "        FROM \n" + 
        "        ( \n" + 
        "                    SELECT   ACC_ID, CONG_ID, ? CON_ID,  \n" + 
        "                                 1 MOV_QUANTITY,\n" + 
        "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
        "                         CONG_PRESENTATION_ORDER, \n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
        "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) )) TAXES, \n" + 
        "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
        "                    FROM (SELECT M.ACC_ID,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) AMOUNT,\n" + 
        "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TAXES,\n" + 
        "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
        "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
        "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
        "                                   )\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * 100\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   )\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
        "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
        "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
        "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                    / (  100\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
        "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
        "                                      )\n" + 
        "                                   ) TOTAL,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN C.CONG_ID\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_ID, \n" + 
        "                                 \n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_DESCRIPTION\n" + 
        "                                    ELSE ?\n" + 
        "                                 END CONG_DESCRIPTION,\n" + 
        "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
        "                                    THEN CONG_PRESENTATION_ORDER\n" + 
        "                                    ELSE 1\n" + 
        "                                 END CONG_PRESENTATION_ORDER\n" + 
        "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
        "                                 ON (C.CON_ID = M.CON_ID)\n" + 
        "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
        "                                                                      )\n" + 
        "                           WHERE INVOICE_PERIOD = ?\n" + 
        "                             AND M.ACC_ID = ?\n" + 
        "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
        "                                      AND M.CON_ID NOT IN (?)\n" + 
        "                                     )\n" + 
        "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
        "                                                                                       (?)\n" + 
        "                                     )\n" + 
        "                                 )\n" + 
        "                             AND M.CANCELED IS NULL    \n" + 
        "                             AND M.APPLY_INVOICE_ID = ?\n" + 
        "                            ) WHERE CONG_ID = ?\n" + 
        "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
        "        ) \n" + 
        "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER\n" + 
        "        \n" + 
        "    )\n" + 
      "    UNION ALL\n" + 
      "    (\n" + 
      "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
      "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 2 PRIORIDAD\n" + 
      "        FROM \n" + 
      "        (\n" + 
      "               SELECT M.MOV_QUANTITY,CON_DESCRIPTION,M.MOV_PRICE,M.MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,acc_id\n" + 
      "               FROM HIS_MOVEMENTS M \n" + 
      "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
      "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
      "               WHERE INVOICE_PERIOD = ? \n" + 
      "               AND M.ACC_ID = ?  \n" + 
      "               AND MOV_APPLY_PERIOD = ?   \n" + 
      "               AND M.CON_ID NOT IN (?,?)  \n" + 
      "               AND INVOICE_ID = ? \n" + 
      "        ) \n" + 
      "    )\n" + 
    "      UNION ALL\n" + 
    "      (\n" + 
    "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
    "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 3 PRIORIDAD\n" + 
    "        FROM \n" + 
    "        (\n" + 
    "               SELECT M.MOV_QUANTITY,CON_DESCRIPTION, M.MOV_TOTAL MOV_PRICE, M.MOV_TOTAL MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,acc_id\n" + 
    "               FROM HIS_MOVEMENTS M \n" + 
    "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
    "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
    "               WHERE INVOICE_PERIOD = ? \n" + 
    "               AND M.ACC_ID = ?  \n" + 
    "               AND MOV_APPLY_PERIOD = ?   \n" + 
    "               AND M.CON_ID IN (?)  \n" + 
    "               AND INVOICE_ID = ? \n" + 
    "      ) \n" + 
    "    )\n" + 
      "    ORDER BY PRIORIDAD,CONG_PRESENTATION_ORDER,CON_ID\n" + 
      "    )\n" + 
      "    ";*/
      
    /* TERMINA QUERY QUE CONSIDERA ADEUDOS ANTERIORES Y PARCIALIDADES */
    
    /* INICIA QUERY QUE NO CONSIDERA ADEUDOS ANTERIORES NI PARCIALIDADES */
    
     "    SELECT MOV_QUANTITY,  replace(replace(replace(replace(replace(CONG_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CONG_DESCRIPTION CONG_DESCRIPTION,MOV_PRICE,MOV_SUBTOTAL\n" + 
           "    FROM\n" + 
           "    (\n" + 
           
           // INICIA QUERY DE ADEUDOS ANTERIORES Y PARCIALIDADES
           
          /* "     (\n" + 
           "        SELECT '1' MOV_QUANTITY,CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
           "        ,CONG_PRESENTATION_ORDER, 0 con_id,  acc_id, 1 PRIORIDAD    \n" + 
           "        FROM \n" + 
           "        ( \n" + 
             "                    SELECT   ACC_ID, CONG_ID, \n" + 
             "                                 1 MOV_QUANTITY,\n" + 
             "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
             "                         CONG_PRESENTATION_ORDER, \n" + 
             "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
             "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) )) TAXES, \n" + 
             "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
             "                    FROM (SELECT M.ACC_ID,\n" + 
             "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
             "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
             "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
             "                                   )\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * 100\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   ) AMOUNT,\n" + 
             "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   ) TAXES,\n" + 
             "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
             "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
             "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
             "                                   )\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * 100\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   )\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   ) TOTAL,\n" + 
             "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
             "                                    THEN C.CONG_ID\n" + 
             "                                    ELSE ?\n" + 
             "                                 END CONG_ID, \n" + 
             "                                 \n" + 
             "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
             "                                    THEN CONG_DESCRIPTION\n" + 
             "                                    ELSE ?\n" + 
             "                                 END CONG_DESCRIPTION,\n" + 
             "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
             "                                    THEN CONG_PRESENTATION_ORDER\n" + 
             "                                    ELSE 1\n" + 
             "                                 END CONG_PRESENTATION_ORDER\n" + 
             "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
             "                                 ON (C.CON_ID = M.CON_ID)\n" + 
             "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
             "                                                                      )\n" + 
             "                           WHERE INVOICE_PERIOD = ?\n" + 
             "                             AND M.ACC_ID = ?\n" + 
             "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
             "                                      AND M.CON_ID NOT IN (?)\n" + 
             "                                     )\n" + 
             "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
             "                                                                                       (?)\n" + 
             "                                     )\n" + 
             "                                 )\n" + 
             "                             AND M.CANCELED IS NULL    \n" + 
             "                             AND M.APPLY_INVOICE_ID = ?\n" + 
             "                            ) WHERE CONG_ID = ?\n" + 
             "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
           "        ) \n" + 
           "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER\n" + 
           "        \n" + 
           "    )\n" + 
             "    UNION ALL\n" + */
             "    (\n" + 
             "        SELECT '1' MOV_QUANTITY, CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
             "        ,CONG_PRESENTATION_ORDER, ? con_id,  acc_id, 4 PRIORIDAD    \n" + 
             "        FROM \n" + 
             "        ( \n" + 
             "                    SELECT   ACC_ID, CONG_ID, ? CON_ID,  \n" + 
             "                                 1 MOV_QUANTITY,\n" + 
             "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
             "                         CONG_PRESENTATION_ORDER, \n" + 
             "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
             "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) )) TAXES, \n" + 
             "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
             "                    FROM (SELECT M.ACC_ID,\n" + 
             "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
             "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
             "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
             "                                   )\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * 100\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   ) AMOUNT,\n" + 
             "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   ) TAXES,\n" + 
             "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
             "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
             "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
             "                                   )\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * 100\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   )\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
             "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
             "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
             "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                    / (  100\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
             "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
             "                                      )\n" + 
             "                                   ) TOTAL,\n" + 
             "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
             "                                    THEN C.CONG_ID\n" + 
             "                                    ELSE ?\n" + 
             "                                 END CONG_ID, \n" + 
             "                                 \n" + 
             "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
             "                                    THEN CONG_DESCRIPTION\n" + 
             "                                    ELSE ?\n" + 
             "                                 END CONG_DESCRIPTION,\n" + 
             "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
             "                                    THEN CONG_PRESENTATION_ORDER\n" + 
             "                                    ELSE 1\n" + 
             "                                 END CONG_PRESENTATION_ORDER\n" + 
             "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
             "                                 ON (C.CON_ID = M.CON_ID)\n" + 
             "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
             "                                                                      )\n" + 
             "                           WHERE INVOICE_PERIOD = ?\n" + 
             "                             AND M.ACC_ID = ?\n" + 
             "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
             "                                      AND M.CON_ID NOT IN (?)\n" + 
             "                                     )\n" + 
             "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
             "                                                                                       (?)\n" + 
             "                                     )\n" + 
             "                                 )\n" + 
             "                             AND M.CANCELED IS NULL    \n" + 
             "                             AND M.APPLY_INVOICE_ID = ?\n" + 
             "                            ) WHERE CONG_ID = ?\n" + 
             "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
             "        ) \n" + 
             "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER\n" + 
             "        \n" + 
             "    )\n" + 
           "    UNION ALL\n" + 
           "    (\n" + 
           "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
           "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 2 PRIORIDAD\n" + 
           "        FROM \n" + 
           "        (\n" + 
           "               SELECT M.MOV_QUANTITY,CON_DESCRIPTION,M.MOV_PRICE,M.MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,acc_id\n" + 
           "               FROM HIS_MOVEMENTS M \n" + 
           "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
           "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
           "               WHERE INVOICE_PERIOD = ? \n" + 
           "               AND M.ACC_ID = ?  \n" + 
           "               AND MOV_APPLY_PERIOD = ?   \n" + 
           "               AND M.CON_ID NOT IN (?,?)  \n" + 
           "               AND INVOICE_ID = ? \n" + 
           "        ) \n" + 
           "    )\n" + 
       /*  "      UNION ALL\n" + 
         "      (\n" + 
         "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
         "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 3 PRIORIDAD\n" + 
         "        FROM \n" + 
         "        (\n" + 
         "               SELECT M.MOV_QUANTITY,CON_DESCRIPTION, M.MOV_TOTAL MOV_PRICE, M.MOV_TOTAL MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,acc_id\n" + 
         "               FROM HIS_MOVEMENTS M \n" + 
         "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
         "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
         "               WHERE INVOICE_PERIOD = ? \n" + 
         "               AND M.ACC_ID = ?  \n" + 
         "               AND MOV_APPLY_PERIOD = ?   \n" + 
         "               AND M.CON_ID IN (?)  \n" + 
         "               AND INVOICE_ID = ? \n" + 
         "      ) \n" + 
         "    )\n" + */
         "    ORDER BY PRIORIDAD,CONG_PRESENTATION_ORDER,CON_ID\n" + 
         "    )\n" + 
         "    ";
    /* TERMINA QUERY QUE NO CONSIDERA ADEUDOS ANTERIORES NI PARCIALIDADES */
    
     public static List getDatosBody(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
         List lRet = new ArrayList();
         List lParams = new ArrayList();
         
         /*lParams.add(new Long(Constants.CONG_RECARGOS));
         lParams.add(new Long(Constants.CONG_REZAGO));
         lParams.add(new Long(Constants.CONG_RECARGOS));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));*/
         
         // INICIA ADEUDO ANTERIOR
         /*
          * 
         //lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006 ADEUDO
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         
        */
        //TERMINA ADEUDO ANTERIOR
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000

         
         lParams.add(new String(cccPeriod));  
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new Long(invoiceId));
         
        // INICIA PARCIALIDADES
        
        /* lParams.add(new String(cccPeriod));  
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new Long(invoiceId)); */
        
        //TERMINA PARCIALIDADES
         
         List lTmp = DataAccessObject.select(GET_DATOS_BODY, lParams, conGlobal, new ConnectorVO());
         if (lTmp.size() != 0) {
             for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                 lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
             }
    
             return lRet;
         } else
             return new ArrayList();
     }
///

    public static String getXMLVar(String strTmp) throws SQLException {
    String varXML="";
        int inicio = strTmp.indexOf("_ident_");
        varXML = strTmp.substring(0,inicio);
        return varXML;
        
    }
    
    public static String getXMLHeaderCerString(FacturacionVO voTmp,String formatoFecha, long seqFolioSAT, String cerString) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<Comprobante xmlns=\"http://www.sat.gob.mx/cfd/2\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/2 http://www.sat.gob.mx/sitio_internet/cfd/2/cfdv2.xsd\" version=\"2.0\" serie=\""+voTmp.getSerieName()+"\" folio=\""+seqFolioSAT+"\" fecha=\""+formatoFecha+"\" certificado=\""+ cerString +"\"  sello=\"";
        return xml;
    }

     public static String getXMLHeaderString(FacturacionVO voTmp,String formatoFecha, long seqFolioSAT) throws SQLException {
         String xml="";
         xml+=
         "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
         "<Comprobante xmlns=\"http://www.sat.gob.mx/cfd/2\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/2 http://www.sat.gob.mx/sitio_internet/cfd/2/cfdv2.xsd\" version=\"2.0\" serie=\""+voTmp.getSerieName()+"\" folio=\""+seqFolioSAT+"\" fecha=\""+formatoFecha+"\" sello=\"";
         return xml;
     }
     
    public static String getXMLHeader2String(FacturacionVO voTmp,HashMap map) throws SQLException {
        String xml="";
        String sNumAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[0];
        String sAnioAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[1];
        //String sDescuento=voTmp.getAmountDiscount();
        String sDescuento="";
        //String sRFC=voTmp.getRfcCompany();
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        //String sRFCCliente=voTmp.getClnRfc();
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        //String sNombreCliente=voTmp.getClnName();
        String sNombreCliente=getXMLVar(voTmp.getClnName());
        //String sCalleCliente=voTmp.getClnFiscStreet();
         String sCalleCliente=getXMLVar(voTmp.getClnFiscStreet());
        //String sNoExteriorCliente=voTmp.getClnFiscStreetNum();
         String sNoExteriorCliente=getXMLVar(voTmp.getClnFiscStreetNum());
        //String sNoInteriorCliente=voTmp.getClnFiscIntNum();
         String sNoInteriorCliente=getXMLVar(voTmp.getClnFiscIntNum());
        //String sColoniaCliente=voTmp.getClnFiscResidZone();
         String sColoniaCliente=getXMLVar(voTmp.getClnFiscResidZone());
        //String sMunicipioCliente=voTmp.getClnFiscCity();
         String sMunicipioCliente=getXMLVar(voTmp.getClnFiscCity());
        //String sEstadoCliente=voTmp.getClnFiscState();
         String sEstadoCliente=getXMLVar(voTmp.getClnFiscState());
        //String sCodigoPostalCliente=voTmp.getClnFiscZipCode();
         String sCodigoPostalCliente=getXMLVar(voTmp.getClnFiscZipCode());
        //if(sDescuento!=null)
        //    sDescuento=" descuento=\""+sDescuento+"\"";
        //else
        //    sDescuento="";
        if(sRFC!=null)
            sRFC=" rfc=\""+sRFC+"\"";
        else
            sRFC="";
        if(sRFCCliente!=null && !"".equals(sRFCCliente))
            sRFCCliente=" rfc=\""+sRFCCliente+"\"";
        else
            sRFCCliente=" rfc=\"XAXX010101000\"";
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente=" nombre=\""+sNombreCliente+"\"";
        else
            sNombreCliente="";
        if(sCalleCliente!=null && !"".equals(sCalleCliente))
            sCalleCliente=" calle=\""+sCalleCliente+"\"";
        else
            sCalleCliente="";
        if(sNoExteriorCliente!=null && !"".equals(sNoExteriorCliente))
            sNoExteriorCliente=" noExterior=\""+sNoExteriorCliente+"\"";
        else
            sNoExteriorCliente="";
        if(sNoInteriorCliente!=null && !"".equals(sNoInteriorCliente))
            sNoInteriorCliente=" noInterior=\""+sNoInteriorCliente+"\"";
        else
            sNoInteriorCliente="";
        if(sColoniaCliente!=null && !"".equals(sColoniaCliente))
            sColoniaCliente=" colonia=\""+sColoniaCliente+"\"";
        else
            sColoniaCliente="";
        if(sMunicipioCliente!=null && !"".equals(sMunicipioCliente))
            sMunicipioCliente=" municipio=\""+sMunicipioCliente+"\"";
        else
            sMunicipioCliente="";
        if(sEstadoCliente!=null && !"".equals(sEstadoCliente))
            sEstadoCliente=" estado=\""+sEstadoCliente+"\"";
        else
            sEstadoCliente="";
        if(sCodigoPostalCliente!=null && !"".equals(sCodigoPostalCliente))
            sCodigoPostalCliente=" codigoPostal=\""+sCodigoPostalCliente+"\"";
        else
            sCodigoPostalCliente="";
        xml+=
        "\" noAprobacion=\""+sNumAprobacion+"\" anoAprobacion=\""+sAnioAprobacion+"\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" noCertificado=\""+ voTmp.getNumberCertificate() +"\" subTotal=\""+voTmp.getSubtotal()+"\""+sDescuento+" total=\""+voTmp.getTotal()+"\" tipoDeComprobante=\"ingreso\">\n" + 
        "<Emisor"+sRFC+" nombre=\""+map.get(Constants.NOMBRE_EMPRESA).toString()+"\">\n" + 
        "<DomicilioFiscal calle=\""+map.get(Constants.COMPANY_STREET).toString()+"\" noExterior=\""+map.get(Constants.COMPANY_EXT_NUMBER).toString()+"\" colonia=\""+map.get(Constants.COMPANY_REZID_ZONE).toString()+"\" municipio=\""+map.get(Constants.COMPANY_CITY).toString()+"\" estado=\""+map.get(Constants.COMPANY_STATE).toString()+"\" pais=\""+map.get(Constants.COMPANY_COUNTRY).toString()+"\" codigoPostal=\""+map.get(Constants.COMPANY_CP2).toString()+"\"/>\n" + 
        " </Emisor>\n" + 
        " <Receptor"+sRFCCliente+sNombreCliente+">\n" + 
        " <Domicilio"+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+sMunicipioCliente+sEstadoCliente+
        " pais=\""+map.get(Constants.COMPANY_COUNTRY).toString()+"\""+sCodigoPostalCliente+"/>\n" + 
        "  </Receptor>\n" + 
        " <Conceptos>\n";
        return xml;
    }
    
    public static String getXMLBodyString(List lBody) throws SQLException {
        String xml="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            xml+= "<Concepto cantidad=\""+voTmp.getMovQuantity()+"\" descripcion=\""+getXMLVar(voTmp.getCongDescription())+"\" valorUnitario=\""+voTmp.getMovPrice()+"\" importe=\""+voTmp.getMovSubTotal()+"\"/>\n";
        }
        return xml;
    }
    
    public static String getXMLFooterString(List lHeaderFooter) throws SQLException {
        String xml="";
        double dIVA = 0.0;//total de impuestos
        String sTraslados = "";
        for(Iterator it = lHeaderFooter.iterator(); it.hasNext();){
            FacturacionVO voTmp = new FacturacionVO();
            voTmp = (FacturacionVO)it.next();
            //log.debug("getTaxes->"+voTmp.getTaxes()+"<-");
            if(voTmp.getTaxes()!=null && !"".equals(voTmp.getTaxes())){
                dIVA += Double.parseDouble(voTmp.getTaxes());
                sTraslados+="  <Traslado impuesto=\"IVA\" tasa=\""+voTmp.getPercTaxes()+"\" importe=\""+voTmp.getTaxes()+"\"/>\n"; 
            }
            else{
                dIVA += 0.0;
                sTraslados+="  <Traslado impuesto=\"IVA\" tasa=\"0.00\" importe=\"0.00\"/>\n"; 
            }
        }
        dIVA=((Math.rint(dIVA * 100)) / 100);
        //log.debug("dIVA->"+dIVA+"<-");
        //log.debug("sTraslados->"+sTraslados+"<-");
        xml+="</Conceptos>\n" + 
        " <Impuestos totalImpuestosTrasladados=\""+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"\">\n" + 
        " <Traslados>\n" + sTraslados +
        //"  <Traslado impuesto=\"IVA\" tasa=\"16.00\" importe=\""+dIVA+"\"/>\n" + 
        "  </Traslados>\n" + 
        "  </Impuestos>\n" + 
        "</Comprobante>";
        return xml;
    }
    
    
    public static String getCadVar(String strTmp) throws SQLException {
    String varCad="";
        int inicio = strTmp.indexOf("_ident_");
        strTmp = strTmp.substring(inicio);
        varCad=strTmp.substring(7);
        return varCad;
        
    }
    
    public static String getCadenaOriginalHeaderString(FacturacionVO voTmp,String formatoFecha,HashMap map, long seqFolioSAT) throws SQLException {
        String sCadenaOriginal="";
        String sNumAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[0];
        String sAnioAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[1];
        //String sDescuento=voTmp.getAmountDiscount();
        String sDescuento="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();;
        /*String sRFCCliente=voTmp.getClnRfc();
        String sNombreCliente=voTmp.getClnName();
        String sCalleCliente=voTmp.getClnFiscStreet();
        String sNoExteriorCliente=voTmp.getClnFiscStreetNum();
        String sNoInteriorCliente=voTmp.getClnFiscIntNum();
        String sColoniaCliente=voTmp.getClnFiscResidZone();
        String sMunicipioCliente=voTmp.getClnFiscCity();
        String sEstadoCliente=voTmp.getClnFiscState();
        String sCodigoPostalCliente=voTmp.getClnFiscZipCode();*/
        
        String sRFCCliente=getCadVar(voTmp.getClnRfc());
        String sNombreCliente=getCadVar(voTmp.getClnName());
         String sCalleCliente=getCadVar(voTmp.getClnFiscStreet());
         String sNoExteriorCliente=getCadVar(voTmp.getClnFiscStreetNum());
         String sNoInteriorCliente=getCadVar(voTmp.getClnFiscIntNum());
         String sColoniaCliente=getCadVar(voTmp.getClnFiscResidZone());
         String sMunicipioCliente=getCadVar(voTmp.getClnFiscCity());
         String sEstadoCliente=getCadVar(voTmp.getClnFiscState());
         String sCodigoPostalCliente=getCadVar(voTmp.getClnFiscZipCode());
        /*if(sDescuento!=null)
            sDescuento="|"+sDescuento;
        else
            sDescuento="";*/
        if(sRFC!=null)
            sRFC="|"+sRFC;
        else
            sRFC="";
        if(sRFCCliente!=null && !"".equals(sRFCCliente))
            sRFCCliente="|"+sRFCCliente;
        else
            sRFCCliente="|XAXX010101000";
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente="|"+sNombreCliente;
        else
            sNombreCliente="";
        if(sCalleCliente!=null && !"".equals(sCalleCliente))
            sCalleCliente="|"+sCalleCliente;
        else
            sCalleCliente="";
        if(sNoExteriorCliente!=null && !"".equals(sNoExteriorCliente))
            sNoExteriorCliente="|"+sNoExteriorCliente;
        else
            sNoExteriorCliente="";
        if(sNoInteriorCliente!=null && !"".equals(sNoInteriorCliente))
            sNoInteriorCliente="|"+sNoInteriorCliente;
        else
            sNoInteriorCliente="";
        if(sColoniaCliente!=null && !"".equals(sColoniaCliente))
            sColoniaCliente="|"+sColoniaCliente;
        else
            sColoniaCliente="";
        if(sMunicipioCliente!=null && !"".equals(sMunicipioCliente))
            sMunicipioCliente="|"+sMunicipioCliente;
        else
            sMunicipioCliente="";
        if(sEstadoCliente!=null && !"".equals(sEstadoCliente))
            sEstadoCliente="|"+sEstadoCliente;
        else
            sEstadoCliente="";
        if(sCodigoPostalCliente!=null && !"".equals(sCodigoPostalCliente))
            sCodigoPostalCliente="|"+sCodigoPostalCliente;
        else
            sCodigoPostalCliente="";
        sCadenaOriginal+="||2.0|"+voTmp.getSerieName()+"|"+seqFolioSAT+"|"+formatoFecha+"|"+sNumAprobacion+"|"+sAnioAprobacion+"|ingreso|PAGO EN UNA SOLA EXHIBICION"+"|"+voTmp.getSubtotal()+sDescuento+"|"+voTmp.getTotal()
        +sRFC+"|"+map.get(Constants.NOMBRE_EMPRESA).toString()+"|"+map.get(Constants.COMPANY_STREET).toString()+"|"+map.get(Constants.COMPANY_EXT_NUMBER).toString()+"|"+map.get(Constants.COMPANY_REZID_ZONE).toString()+"|"+map.get(Constants.COMPANY_CITY).toString()+"|"+map.get(Constants.COMPANY_STATE).toString()+"|"+map.get(Constants.COMPANY_COUNTRY).toString()+"|"+map.get(Constants.COMPANY_CP2).toString()
        +sRFCCliente+sNombreCliente+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+sMunicipioCliente+sEstadoCliente+"|"+map.get(Constants.COMPANY_COUNTRY).toString()+sCodigoPostalCliente;
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalBodyString(List lBody) throws SQLException {
        String sCadenaOriginal="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            sCadenaOriginal+= "|"+voTmp.getMovQuantity()+"|"+getCadVar(voTmp.getCongDescription())+"|"+voTmp.getMovPrice()+"|"+voTmp.getMovSubTotal();
        }
        return sCadenaOriginal;
    }

    public static String getCadenaOriginalFooterString(List lHeaderFooter) throws SQLException {
        String sCadenaOriginal="";
        double dIVA = 0.0;//total de impuestos
        for(Iterator it = lHeaderFooter.iterator(); it.hasNext();){
                    FacturacionVO voTmp = new FacturacionVO();
                    voTmp = (FacturacionVO)it.next();
                    if(voTmp.getTaxes()!=null && !"".equals(voTmp.getTaxes())){
                        dIVA += Double.parseDouble(voTmp.getTaxes());
                        sCadenaOriginal+="|IVA|"+voTmp.getPercTaxes()+"|"+voTmp.getTaxes(); 
                    }
                    else{
                        dIVA += 0.0;
                        sCadenaOriginal+="|IVA|0.00|0.00";
                    }
        }
        dIVA=((Math.rint(dIVA * 100)) / 100);
        sCadenaOriginal+="|"+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"||";
        return sCadenaOriginal;
    }
    
    /**
     * 
     * Hace una búsqueda de todos los datos asociados a una cuenta especifica
     * 
     * @param doFilter Filtros por los que se hara la búsqueda
     * @return
     * @throws com.tecmty.SCAException
     */
    private static MicromedicionVO findCuenta(DataObject doFilter) throws SCAException {
        MicromedicionVO voRet = null;
        try {
            voRet = 
                    MicromedicionDAO.getMicromedicionCuentaVO((MicromedicionVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }
    
    public static UserSession getUser(HttpServletRequest request) {
        HttpSession session = request.getSession();
        return (UserSession)session.getAttribute("session.user");
    }
    
    private static final String GET_SUB_SEC_ACCOUNT =
    "SELECT L.SUB_ID,L.SEC_ID FROM LOTS L, ACCOUNTS A\n" + 
    "WHERE 1=1 \n" + 
    "AND A.LOT_ID = L.LOT_ID\n" + 
    "AND A.ACC_ID = ?";

    public static List getSubSecAccount(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = DataAccessObject.select(GET_SUB_SEC_ACCOUNT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(LotesDO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return null;
    }
    
    public static String generateDirectory(long subId,long secId, String periodo, long valor)throws SQLException{
        //valor = 1, buscamos el path para crear el xml
        //valor = 2, buscamos el path para crear el pdf del reporte
        String sDir1 = "";
        String sDir2 = "";
        String sSubId=Long.toString(subId);
        String sSecId=Long.toString(secId);
        if(sSubId.length()==1)
            sSubId="SUB0"+sSubId;
        else
            sSubId="SUB"+sSubId;
        if(sSecId.length()==1)
            sSecId="SEC0"+sSecId;
        else
            sSecId="SEC"+sSecId;
        
        //sDir1 = "c:\\gn\\facturas\\"+periodo;
        //sDir2 = "c:\\gn\\facturas\\"+periodo+"\\"+sSubId+"_"+sSecId;
        //sDir1 = "/gn/facturas/"+periodo;
        //sDir2 = "/gn/facturas/"+periodo+"/"+sSubId+"_"+sSecId;
        
        /*if(valor==1) {
            sDir1 = getDirectoryPathXml()+periodo;
            sDir2 = getDirectoryPathXml()+periodo+"/"+sSubId+"_"+sSecId;;
        }
        else{
            sDir1 = getDirectoryPathFact()+periodo;
            sDir2 = getDirectoryPathFact()+periodo+"/"+sSubId+"_"+sSecId;;
        }*/        
        
        sDir1 = getDirectoryPathFolder()+periodo;
        sDir2 = getDirectoryPathFolder()+periodo+"/"+sSubId+"_"+sSecId;;
        
        //log.debug("sDir1->"+sDir1+"<-");
        //log.debug("sDir2->"+sDir2+"<-");
        File directorio1=new File(sDir1);
        directorio1.mkdir(); 
        File directorio2=new File(sDir2);
        directorio2.mkdir(); 
        return sDir2;
    }
    
    private static final String SQL_GENERATE_OBJECT_DIRECTORY  = "BEGIN GENERATE_DIRECTORY(?,?);END;";
    
    public static String generateObjectDirectory(long subId,long secId,String period,String sDirectoryPath,Connection con)throws SQLException {
        try {   
            OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_GENERATE_OBJECT_DIRECTORY);
            String sDirectoryName="";
            String sSubId=Long.toString(subId);
            String sSecId=Long.toString(secId);
            if(sSubId.length()==1)
                sSubId="SUB0"+sSubId;
            else
                sSubId="SUB"+sSubId;
            if(sSecId.length()==1)
                sSecId="SEC0"+sSecId;
            else
                sSecId="SEC"+sSecId;
            sDirectoryName="P"+period+"_"+sSubId+"_"+sSecId+"_DIR";
            sDirectoryPath+="/";
            cs.setString(1,sDirectoryName);
            cs.setString(2,sDirectoryPath);
            cs.execute();
            cs.close();
            return sDirectoryName;
        }catch (SQLException e) {
              log.debug("ERROR OBJECT DIRECTORY "+e.getMessage());
              throw e;
        }
    }
    
    public static String generateObjectDirectoryCliente(long anio, String mes, String sDirectoryPath, Connection con)throws SQLException {
        String sDirectoryName="";
        try {   
            OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_GENERATE_OBJECT_DIRECTORY);
            
            sDirectoryName="FC"+anio+"_"+mes+"_DIR";
            sDirectoryPath+="/";
            cs.setString(1,sDirectoryName);
            cs.setString(2,sDirectoryPath);
            cs.execute();
            cs.close();
            //return sDirectoryName;
        }catch (SQLException e) {
              log.debug("ERROR OBJECT DIRECTORY "+e.getMessage());
              throw e;
        }
        return sDirectoryName;
    }

    public static String generateObjectDirectoryCreditNote(long anio, String mes, String sDirectoryPath, String tipo, Connection con)throws SQLException {
        try {   
            OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_GENERATE_OBJECT_DIRECTORY);
            String sDirectoryName="";
            if(tipo.equals("cuenta"))
                sDirectoryName="CNACC"+anio+"_"+mes+"_DIR";
            else
                sDirectoryName="CNFOL"+anio+"_"+mes+"_DIR";
            sDirectoryPath+="/";
            cs.setString(1,sDirectoryName);
            cs.setString(2,sDirectoryPath);
            cs.execute();
            cs.close();
            return sDirectoryName;
        }catch (SQLException e) {
              log.debug("ERROR OBJECT DIRECTORY "+e.getMessage());
              throw e;
        }
    }
    
    //private static final String SQL_GENERATE_INVOICE_XML  = "BEGIN GENERATE_INVOICE_XML(?,?,?,?,?,?,?,?,?);END;";
    
    
    public static String generateInvoiceXml(long cNoteId, long accId, long folId, long invoiceId, long subId, long secId, String period,String sDirectory, Connection con)throws SQLException{
        String sRes="";
        try {
            
            /*OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_GENERATE_INVOICE_XML);
            cs.setLong(1,cNoteId);
            cs.setLong(2,accId);
            cs.setLong(3,folId);
            cs.setLong(4,invoiceId);
            cs.setLong(5,subId);
            cs.setLong(6,secId);
            cs.setString(7,period);
            cs.setString(8,sDirectory);
            cs.registerOutParameter(9, OracleTypes.VARCHAR, "P_RES");
            cs.execute();
            sRes = cs.getString(9);
            log.debug("sRes->"+sRes);
            cs.close();*/
           // con.close();
        }catch (Exception e) {
              throw new SQLException( e.getMessage() ) ;
        }
        return sRes;
    }

    
    
    
    private static final String SQL_GENERATE_INVOICE_XML_C  = "BEGIN GENERATE_INVOICE_XML_C(?,?,?,?,?,?,?,?,?);END;";
    
    public static String generateInvoiceXmlC(long cNoteId, long accId, long folId, long invoiceId, long subId, long secId, String period,String sDirectory, Connection con)throws SQLException {
        String sRes="";
        try {   
            OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_GENERATE_INVOICE_XML_C);
            cs.setLong(1,cNoteId);
            cs.setLong(2,accId);
            cs.setLong(3,folId);
            cs.setLong(4,invoiceId);
            cs.setLong(5,subId);
            cs.setLong(6,secId);
            cs.setString(7,period);
            cs.setString(8,sDirectory);
            cs.registerOutParameter(9, OracleTypes.VARCHAR, "P_RES");
            cs.execute();
            sRes = cs.getString(9);
            log.debug("sRes->"+sRes);
            cs.close();
        }catch (SQLException e) {
              throw e;
        }
        return sRes;
    }
    
     private static final String SQL_GENERATE_INVOICE_XML2  = "BEGIN GENERATE_INVOICE_XML(?,?,?,?,?,?,?);END;";
     
     public static String generateInvoiceXml2(long accId,long folId, long invoiceId, long subId, long secId, String period,String sDirectory, Connection con)throws SQLException {
         String sRes="";
         try {   
             OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_GENERATE_INVOICE_XML2);
             cs.setLong(1,accId);
             cs.setLong(2,folId);
             cs.setLong(3,invoiceId);
             cs.setLong(4,subId);
             cs.setLong(5,secId);
             cs.setString(6,period);
             cs.setString(7,sDirectory);
             //cs.registerOutParameter(8, OracleTypes.VARCHAR, "P_RES");
             cs.execute();
             //sRes = cs.getString(8);
             //log.debug("sRes->"+sRes);
             cs.close();
         }catch (SQLException e) {
               throw e;
         }
         return sRes;
     }
    
    private static final String GET_DIRECTORY_PATH_FACT =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathFact() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIRECTORY_PATH_FACT));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_FACT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    private static final String GET_DIRECTORY_PATH_XML =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathXml() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIRECTORY_PATH_XML));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_XML, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    public static String getDirectoryPathCBB() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIRECTORY_PATH_CBB));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_XML, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    private static final String GET_DIRECTORY_PATH_XML_CLIENTE =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathXmlCliente() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIR_PATH_XML_CLIENTE));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_XML_CLIENTE, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    private static final String GET_DIRECTORY_PATH_FOLDER =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathFolder() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIRECTORY_PATH_FOLDER));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_FOLDER, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    private static final String SQL_GENERATE_FOLDER = "{? = call CREATE_FOLDER(?)}";
    
    public static boolean generateFolder(String sPath, Connection con) throws SCAException {
      boolean bRet = false;
      try {
          List lParam = new ArrayList();
          lParam.add(sPath);
          if (DataAccessObject.callToStoreFun(SQL_GENERATE_FOLDER, lParam, con,new ConnectorVO()) == 1){
              bRet = true;
          } 
      } catch (SQLException e) {
              throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
      } catch(ClassCastException cce){
          throw new SCAException("::" + cce.getCause() + "::" + cce.getMessage(), cce);
      } 
      return bRet;
    }
    
    private static final String SQL_DELETE_XML = "{? = call DELETE_XML_CANCELED(?,?)}";
    
    public static boolean deleteXMLC(String sPath, String name,Connection con) throws SCAException {
      boolean bRet = false;
      try {
          List lParam = new ArrayList();
          lParam.add(sPath);
          lParam.add(name);
          if (DataAccessObject.callToStoreFun(SQL_DELETE_XML, lParam, con,new ConnectorVO()) == 1){
              bRet = true;
          } 
      } catch (SQLException e) {
              throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
      } catch(ClassCastException cce){
          throw new SCAException("::" + cce.getCause() + "::" + cce.getMessage(), cce);
      } 
      return bRet;
    }
    
    private static final String GET_DIRECTORY_PATH_XML_CREDIT_NOTE_ACCOUNT =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathXmlCreditNoteAccount() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIR_PATH_XML_CN_ACC));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_XML_CREDIT_NOTE_ACCOUNT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    private static final String GET_DIRECTORY_PATH_XML_CREDIT_NOTE_FOLIO =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathXmlCreditNoteFolio() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIR_PATH_XML_CN_FOL));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_XML_CREDIT_NOTE_FOLIO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    private static final String GET_SUB_SEC_X_ACCOUNT = 
    "       SELECT SUB_ID, SEC_ID FROM ACCOUNTS A, LOTS L\n" + 
    "       WHERE\n" + 
    "       A.LOT_ID = L.LOT_ID AND \n" + 
    "       A.ACC_ID = ? ";

    public static List getSubSecXAccount(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = DataAccessObject.select(GET_SUB_SEC_X_ACCOUNT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(LotesDO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return null;
    }
    
    private static final String GET_SEQ_FOLIO_SAT = 
        "SELECT SEQ_FOLIO_SAT.NEXTVAL FROM DUAL";
    
    public static long getSeqFolioSAT(Connection conGlobal) throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_SEQ_FOLIO_SAT, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    /**
     * Funcion que obtiene el valor de la secuencia a utilizar en la factura en turno.
     * En caso de que la secuencia no tenga numero siguiente, regresa ORA.
     * 
     * @param seqFol    Secuencia a utilizar
     * @param conGlobal
     * @return
     */
    public static String getFolioSeq(String seqFol, Connection conGlobal) {
        String sSQL = "SELECT " + seqFol + ".NEXTVAL FROM DUAL";
        try{
        List lTmp = DataAccessObject.select(sSQL, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String.valueOf( ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue() ));
        } else
            return "ORA-0";
        }catch (SQLException e){
            return e.getMessage();
        }
    }
    
    private static final String GET_FOLIOS_FE =
        "SELECT  FE.INSYS_ID, FE.SERIE_NAME, FE.SERIE_TRANSACTION_ID, FE.SEQ_NAME, " + 
        "        FE.CERT_PATH, FE.KEY_PATH, FE.NUMBER_CERTIFICATE, FE.PASSWORD_KEY," +
        "        FE.SERIE_NUMERO_APROBACION, FE.SERIE_ANO_APROBACION, FE.STATUS " + 
        "FROM CFD_SERIES_FOLIOS FE " + 
        "WHERE 1=1 " + 
        "AND FE.STATUS IN (?,?) " + 
        "AND FE.INSYS_ID IN ( SELECT INSYS_ID FROM SUB_X_SEC WHERE SUB_ID = ? AND SEC_ID = ? ) " + 
        "ORDER BY FE.SERIE_NAME, FE.START_FOLIO";

    public static List getFoliosFE(long subId, long secId)throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.POR_ACTIVAR);
        lParams.add(new Long(subId));
        lParams.add(new Long(secId));
        for(Iterator it = DataAccessObject.select(GET_FOLIOS_FE, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ){
            lRet.add( (CfdSeriesFoliosDO) CfdSeriesFoliosDO.buildFromDO( (HashMap)it.next() ) );
        }
        return lRet;
    }
    
    public static List getFoliosFE(long subId, long secId, Connection conn)throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.POR_ACTIVAR);
        lParams.add(new Long(subId));
        lParams.add(new Long(secId));
        for(Iterator it = DataAccessObject.select(GET_FOLIOS_FE, lParams, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
            lRet.add( (CfdSeriesFoliosDO) CfdSeriesFoliosDO.buildFromDO( (HashMap)it.next() ) );
        }
        return lRet;
    }
    
    public static HashMap getSeqFolioSAT(List lFoliosSAT, int lFolioIndex, Date dNow, Connection conGlobal) throws SQLException {
        HashMap hmRet = new HashMap();
        String sRes = "";
        CfdSeriesFoliosDO doFolio = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
        sRes = getFolioSeq(doFolio.getSeqName(), conGlobal );
        
        //Valida si la secuencia esta siendo usada por primera vez
        if(!sRes.startsWith("ORA") && doFolio.getStatus().equals(Constants.POR_ACTIVAR)){
            activateSerFol(doFolio, dNow, conGlobal);
        }
        
        //En caso que devuelva un ORA-08004 significa que la secuencia ha llegado a su maximo valor
        if( sRes.startsWith("ORA-08004") ){
            //Avanza el indice de la lista de folios
            lFolioIndex++;
            
            //Inactiva el folio usado, pues ya ha llegado a su limite.
            CfdSeriesFoliosDO doFilter = new CfdSeriesFoliosDO();
            doFilter.setSerieTransactionId( doFolio.getSerieTransactionId() );
            CfdSeriesFoliosDO doRow = new CfdSeriesFoliosDO();
            doRow.setInactiveDate(dNow);
            doRow.setStatus(Constants.CONSUMIDO);
            CfdSeriesFoliosDAO.update(doRow, doFilter,conGlobal);
            
            //Activa el folio nuevo a usar
            CfdSeriesFoliosDO doNewFol = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
            activateSerFol(doNewFol, dNow, conGlobal);
            
            //Obtiene la secuencia del siguiente folio
            sRes = getFolioSeq( ((CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex)).getSeqName(), conGlobal );
        }
        if( sRes.startsWith("ORA-0")){
            throw new SQLException(sRes);
        }
        hmRet.put("serieId", new Long(Long.parseLong( sRes )));
        hmRet.put("serieIndex", new Integer(lFolioIndex) );
        return hmRet;
    }
    
    private static void activateSerFol(CfdSeriesFoliosDO doFolio, Date dNow, Connection conGlobal)throws SQLException{
        CfdSeriesFoliosDO doFilterNew = new CfdSeriesFoliosDO();
        doFilterNew.setSerieTransactionId( doFolio.getSerieTransactionId() );
        CfdSeriesFoliosDO doRowNew = new CfdSeriesFoliosDO();
        doRowNew.setActiveDate(dNow);
        doRowNew.setStatus(Constants.ACTIV);
        CfdSeriesFoliosDAO.update(doRowNew, doFilterNew,conGlobal);
    }
    
    private static final String GET_FOLIOS_DISPONIBLESACC = 
        "SELECT SUM(FE.END_FOLIO)-SUM(FE.FOLIO_ACTUAL) FOLIOS_DISPONIBLES " + 
        "FROM CFD_SERIES_FOLIOS FE " + 
        "WHERE 1=1 " + 
        "AND FE.STATUS IN (?,?) " + 
        "AND FE.INSYS_ID IN ( ";
        
    private static final String ACC_SYSTEM_FILTER = 
        "SELECT SS.INSYS_ID " + 
        "FROM ACCOUNTS A, " + 
        "LOTS L, " + 
        "SUB_X_SEC SS " + 
        "WHERE 1=1 " + 
        "AND A.LOT_ID = L.LOT_ID " + 
        "AND SS.SUB_ID = L.SUB_ID " + 
        "AND SS.SEC_ID = L.SEC_ID " + 
        "AND A.ACC_ID = ? ";


    public static long getFoliosDisponibles(String tipo, String accId) throws SQLException {
        String sSQL = GET_FOLIOS_DISPONIBLESACC;
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.POR_ACTIVAR);
        
        if( tipo.equals( "cuenta" ) ){
            sSQL += ACC_SYSTEM_FILTER + ")";
            lParams.add( accId );
        }
        if( tipo.equals( "folio" ) ){
            sSQL += "? )";
            //Aqui se va a filtrar el Invoice System en caso de que se quiera elegir en pantalla a que 
            //Sistema de Facturación pertenece.
            lParams.add(new Long(Constants.INSYS_GNN));
        }
        
        List lTmp = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            
            return ((Double)(hmRow).get("FOLIOS_DISPONIBLES")).longValue();
        } else
           return 0;
    }
    
    private static final String GET_FOLIOS_ACC_FE =
        "SELECT  FE.INSYS_ID, FE.SERIE_NAME, FE.SERIE_TRANSACTION_ID, FE.SEQ_NAME, " + 
        "        FE.CERT_PATH, FE.KEY_PATH, FE.NUMBER_CERTIFICATE, FE.PASSWORD_KEY," +
        "        FE.SERIE_NUMERO_APROBACION, FE.SERIE_ANO_APROBACION, FE.STATUS " + 
        "FROM CFD_SERIES_FOLIOS FE " + 
        "WHERE 1=1 " + 
        "AND FE.STATUS IN (?,?) " + 
        "AND FE.INSYS_ID IN ( ";

    public static List getFoliosFE(String tipo, String accId, String folId)throws SQLException{
        String sSQL = GET_FOLIOS_ACC_FE;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.POR_ACTIVAR);
        
        if( tipo.equals( "cuenta" ) ){
            sSQL += ACC_SYSTEM_FILTER + ")";
            lParams.add( accId );
        }
        if( tipo.equals( "folio" ) ){
            sSQL += " select insys_id from folios where fol_id = ? )";
            lParams.add( folId );
        }
        
        for(Iterator it = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ){
            lRet.add( (CfdSeriesFoliosDO) CfdSeriesFoliosDO.buildFromDO( (HashMap)it.next() ) );
        }
        return lRet;
    }

    public static List getFoliosFEIN_ID(String tipo, String accId, String folId)throws SQLException{
        String sSQL = GET_FOLIOS_ACC_FE;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.POR_ACTIVAR);
        
        if( tipo.equals( "cuenta" ) ){
            sSQL += ACC_SYSTEM_FILTER + ")";
            lParams.add( accId );
        }
        if( tipo.equals( "folio" ) ){
            sSQL += " select insys_id from folios where fol_id = ? )";
            lParams.add( folId );
        }
        
        for(Iterator it = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ){
            lRet.add( (CfdSeriesFoliosDO) CfdSeriesFoliosDO.buildFromDO( (HashMap)it.next() ) );
        }
        return lRet;
    }
    
    private static final String GET_PARAM_FACT = 
        "SELECT  INSYS.INSYS_ID,INSYS.RFC_COMPANY, INSYS.NOMBRE_EMPRESA, INSYS.COMPANY_STREET, " + 
        "        INSYS.COMPANY_EXT_NUMBER, INSYS.COMPANY_REZID_ZONE, INSYS.COMPANY_CITY, INSYS.COMPANY_STATE, " + 
        "        INSYS.COMPANY_COUNTRY, COMPANY_CP2,REGIMEN_SAT, FACT_UBICACION, CVE_UBICACION,CVE_REGIMEN_FISCAL," +
        "        ( SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?  ) DIGESTION_ENCRYPTION, " +
        "        INSYS.FACT_UBICACION, INSYS.REGIMEN_SAT, " +
        "        USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER " + 
        "FROM INVOICE_SYSTEM INSYS " +
        "INNER JOIN CFDI_CONF_SERVICE CFDI ON (CFDI.INSYS_ID = INSYS.INSYS_ID) " + 
        "WHERE INSYS.INSYS_ID IN ( ";

    /** Funcion que regresa una lista que contiene la consulta de los filtros especificados en la tabla 
     *  de XXFC.XXFC_CTC_CAT_PARAMETROS.
     * @sub     subsistema a filtrar
     * @sec     sector a filtrar
     * @param   con, es la conexion.
     * @return  regresa una lista con la consulta de parametros generales utilizados en la generacion de la factura.
     * @throws SQLException, en caso de que ocurra un error.
     */
    public static List getParametrosGeneracionFactura(String tipo, String accId, String folId, Connection con) throws SQLException {
        String sSQL = GET_PARAM_FACT;
        List lParams = new ArrayList();
        lParams.add( Constants.DIGESTION_ENCRYPTION );
        if( tipo.equals( "cuenta" ) ){
            sSQL += ACC_SYSTEM_FILTER + ")";
            lParams.add( accId );
        }
        if( tipo.equals( "folio" ) ){
            sSQL += " select insys_id from folios where fol_id = ? )";
            lParams.add( folId );
        }
        return DataAccessObject.select(sSQL, lParams, con, new ConnectorVO());
    }
    
    public static List getParametrosGeneracionFacturaF(String tipo, String accId, Connection con, String insys_id) throws SQLException {
        String sSQL = GET_PARAM_FACT;
        List lParams = new ArrayList();
        lParams.add( Constants.DIGESTION_ENCRYPTION );
        if( tipo.equals( "cuenta" ) ){
            sSQL += ACC_SYSTEM_FILTER + ")";
            lParams.add( accId );
        }
        if( tipo.equals( "folio" ) ){
            sSQL += "? )";
            if(insys_id.equals("") || insys_id.equals("-1") || insys_id == null){
                lParams.add(new Long(Constants.INSYS_GNN));
            }else{
                lParams.add(new Long(insys_id));
            }
        }
        return DataAccessObject.select(sSQL, lParams, con, new ConnectorVO());
    }
    
    public static void setSubSecStatus(long sub, long sec, String status, Connection con)throws SQLException{
        SubSecDO xRow = new SubSecDO();
        SubSecDO xFilter = new SubSecDO();
        xFilter.setSubId( sub );
        xFilter.setSecId( sec );
        xRow.setBillPeriod(status);
        SubSecDAO.update(xRow, xFilter, con);
    }
    
    public static void hisError(String sError, Date dNow,String sOperacion, String sDescOper, Connection con)throws SQLException{
        //Inserta el error en la tabla historia<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
        HisErrorDO doError = new HisErrorDO();
        doError.setErrorTxt(sError);
        doError.setFechaOperacion(dNow);
        doError.setOperacion(sOperacion);
        doError.setDescripcionOperacion(sDescOper);
        HisErrorDAO.insert(doError, con);
        //
	}

    private static final String MERGE_MONTOS_APLICADOS_FACTURAS1 = 
    "MERGE INTO HIS_INVOICE HI\n" + 
    "   USING (\n" + 
    "        SELECT HI.INVOICE_ID, HI.ACC_ID, SUM(PD.PAYMENT_DET_AMOUNT_APPLIED) MONTO_APLICADO\n" + 
    "        FROM HIS_INVOICE HI, MOVEMENTS M, PAYMENT_DETAILS PD\n" + 
    "        WHERE 1=1\n" + 
    "        AND HI.ACC_ID = M.ACC_ID\n" + 
    "        AND HI.CCC_PERIOD = M.MOV_APPLY_PERIOD\n" + 
    "        AND PD.MOV_ID = M.MOV_ID\n" + 
    "        AND M.MOVS_ID IN (?,?)\n";
    
    
    private static final String MERGE_MONTOS_APLICADOS_FACTURAS2 =
    "        AND HI.CCC_PERIOD = ? \n" + 
    "        GROUP BY HI.INVOICE_ID, HI.ACC_ID\n" + 
    "   ) D\n" + 
    "   ON (hi.invoice_id = d.invoice_id)\n" + 
    "   WHEN MATCHED THEN \n" + 
    "    UPDATE SET hi.PRO_BALANCE_APPLIED = d.MONTO_APLICADO,\n" + 
    "               hi.PRO_BALANCE_AMOUNT = nvl((SELECT p.AMOUNT \n" + 
    "                                      FROM ACC_AMOUNT_APPLIED p \n" + 
    "                                     WHERE 1 = 1 AND p.acc_id = hi.acc_id ),0)";
    
    
    public static int mergeMontosAplicadosFacturas(String subsistema, String sector,  long cuenta, String periodo, Connection con)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_PAGADO)); 
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        String sSQL = MERGE_MONTOS_APLICADOS_FACTURAS1;
        if(cuenta > 0){
            lParams.add(new Long(cuenta));
            sSQL += "        AND HI.ACC_ID = ? \n";
        } else{
            lParams.add(new Long(Long.parseLong(subsistema)));
            lParams.add(new Long(Long.parseLong(sector)));
            sSQL += "        AND HI.SUB_ID = ?  AND HI.SEC_ID = ? \n";
        }
        sSQL += MERGE_MONTOS_APLICADOS_FACTURAS2;
        lParams.add(periodo);
        return DataAccessObject.executeUpdate(sSQL,lParams, con, new ConnectorVO());
    }
    private static final String PAYMENT_AMOUNT =
    " INSERT INTO ACC_AMOUNT_APPLIED " +
    " SELECT ACC.ACC_ID ACC_ID, SUM(p.payment_amount - NVL (p.payment_amount_applied, 0)) AMOUNT \n" + 
    " FROM payments p \n" + 
    " INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID=P.ACC_ID) \n" + 
    " INNER JOIN LOTS LT ON (ACC.LOT_ID = LT.LOT_ID) \n" + 
    " WHERE 1 = 1 \n";
    
    private static final String PAYMENT_AMOUNT_EXTRA =
    " AND p.payment_status = ?\n" + 
    " GROUP BY ACC.ACC_ID ";
    
    public static int saveAmount(String subsistema, String sector,  long cuenta, Connection con)throws SQLException{
        List lParams = new ArrayList();
        String sSQL = PAYMENT_AMOUNT;
        if(cuenta > 0){
            lParams.add(new Long(cuenta));
            sSQL += " AND p.acc_id = ? \n";
        } else{
            lParams.add(new Long(Long.parseLong(subsistema)));
            lParams.add(new Long(Long.parseLong(sector)));
            sSQL += " AND LT.SUB_ID = ? AND LT.SEC_ID = ? \n";
        }
        sSQL += PAYMENT_AMOUNT_EXTRA;
        lParams.add( Constants.POR_APLICAR );
        return DataAccessObject.executeUpdate(sSQL,lParams, con, new ConnectorVO());
    }
    
    /*
     * SE AGREGA PARA TRAER LAS CUENTAS QUE DEBEN TENER ADDENDA PARA EL SECTOR QUE SE ESTA EMITIENDO
     * */
    private static final String GET_ACC_ADDENDA =
    "SELECT ACX.ACC_ID ACC_ID, ACX.PLANTILLA PLANTILLA, HI.INVOICE_ID " +
    "FROM ACC_ADDENDA_XML ACX, ACCOUNTS ACC, LOTS L, HIS_INVOICE HI, HIS_INVOICE_X_XML HIX " +
    "WHERE 1=1 " +
    "AND ACC.LOT_ID = L.LOT_ID " +
    "AND ACC.ACC_ID = ACX.ACC_ID " +
    "AND HI.ACC_ID = ACC.ACC_ID " +
    "AND HIX.INVOICE_ID = HI.INVOICE_ID " +
    "AND L.SUB_ID = ? " +
    "AND L.SEC_ID = ? " +
    "AND HI.CCC_PERIOD = ? " +
    "AND HIX.FLAG_ADDENDA IS NULL ";
    
    
    public static List getCuentasAddenda(String sub, String sec, String pAccId, String cccPeriod, Connection con) throws Exception {
        String sSQL = GET_ACC_ADDENDA;
        List lRet = new ArrayList();
        if(!pAccId.equals("")){
            sSQL += "AND HI.ACC_ID = ?";
        }
        PreparedStatement pstmt = con.prepareStatement(sSQL);
        pstmt.setString(1, sub);
        pstmt.setString(2, sec);
        pstmt.setString(3, cccPeriod);
        if(!pAccId.equals("")){
        pstmt.setString(4, pAccId);
        }
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
            HashMap hmTmp = new HashMap();
            hmTmp.put("accId", rs.getString(1));
            String plantilla = clobToString(rs.getClob(2));
            hmTmp.put("plantilla", plantilla);
            hmTmp.put("invoiceId", rs.getString(3));
            lRet.add(hmTmp);
        }
        return lRet;
    }
    
    
    /*
     * SE AGREGA PARA TRAER LAS CUENTAS QUE DEBEN TENER ADDENDA PARA EL SECTOR QUE SE ESTA EMITIENDO
     * */
    private static final String GET_ACC_X_ADDENDA =
    "SELECT AXA.ACC_ID ACC_ID,  AXA.CLAVE_CAMPO CLAVE, AXA.FUNCION FUNCION \n" + 
    "    FROM ACC_X_ADDENDA AXA\n" + 
    "    WHERE 1=1 \n" + 
    "    AND AXA.ACC_ID =? ";
    
    public static List getAddendaXCampos(long accId, Connection con) throws Exception {
        
        ArrayList lParams = new ArrayList();
        List lRet = new ArrayList();
        lParams.add(new Long(accId));
        
        List lTmp = DataAccessObject.select(GET_ACC_X_ADDENDA, lParams, con, new ConnectorVO());
        if (lTmp.size() > 0){
            for(Iterator i= lTmp.iterator(); i.hasNext();){
                lRet.add(i.next());
            }
            return lRet;
        }
            return null;
    }
  
    
    private static String clobToString(Clob data) throws Exception, 
                                                         IOException {
        StringBuffer sb = new StringBuffer();
        Reader reader = data.getCharacterStream();
        BufferedReader br = new BufferedReader(reader);
        String line;
            
            while(null != (line = br.readLine())) {
            sb.append(line + "\n");
                }
            br.close();
        return sb.toString();
    
}

    public static void generateXML(long accId, long invoiceId, String period, Connection con) throws SQLException,SCAException, 
                                                               IOException {
        
        //Obtiene XML
        String sSQL = "SELECT XML_TEXT, XML_NAME FROM HIS_INVOICE_X_XML WHERE INVOICE_ID = ?";
        List lParams = new ArrayList();
        lParams.add(new Long(invoiceId));
        List lRet = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO());
        HashMap hmTmp = (HashMap)lRet.get(0);
        XML xmlToWrite = new XML((String)hmTmp.get("XML_NAME"), (String)hmTmp.get("XML_TEXT"));
        log.debug("Valor XML " + xmlToWrite.getNombre() + " :\n" + xmlToWrite.getContenido());
        
        //Escribe XML
        List lTmp = GeneracionFacturacionMngr.getSubSecXAccount(accId);
        LotesDO doTmp = new LotesDO();
        doTmp = (LotesDO)lTmp.get(0);
        String directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXml();
        String sAnio=period.substring(0,4)+"/";
        String sMes=period.substring(4,6)+"/";
        directoryPathXML+=sAnio+sMes+doTmp.getSubId()+"/"+doTmp.getSecId();
        if(xmlToWrite != null)
            xmlToWrite.crearXML(directoryPathXML);
        
    }
    
    private static final String SQL_ADD_ADDENDA_TO_XML  = "BEGIN ADD_ADDENDA_TO_XML(?,?,?); END;";
    
    public static String addAddendaToXML( long invoiceId, String sAddenda, Connection con)throws Exception {
        String sRes = "";
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_ADD_ADDENDA_TO_XML);
                Reader reader = new StringReader(sAddenda);
                
                cs.setLong(1,invoiceId);
                cs.setCharacterStream(2, reader, sAddenda.length());
                
                cs.registerOutParameter(3, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes = cs.getString(3);
                log.debug("sRes->"+sRes);
                cs.close();
            }catch (Exception e) {
                  throw e;
            }
        return sRes;   
    }
    
    private static final String SQL_INS_ROUTE_PROC_STATUS =
        " INSERT INTO ROUTE_PROC_STATUS \n" + 
        "    (SUB_ID, SEC_ID, FECHA) \n" + 
        " VALUES \n" + 
        "    (?, ?, ?) ";
    
    public static int insertRouteStatus(long sub, long sec) throws SQLException {
        int iRet = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(sub));
        lParams.add(new Long(sec));
        Date dNow = new Timestamp(System.currentTimeMillis());
        lParams.add(dNow);
        iRet = DataAccessObject.executeUpdate(SQL_INS_ROUTE_PROC_STATUS, lParams, null, 
                                       new ConnectorVO());
        return iRet;
    }
    
    private static final String SQL_DEL_ROUTE_PROC_STATUS =
        " DELETE FROM ROUTE_PROC_STATUS \n" + 
        " WHERE 1=1 \n" + 
        "    AND SUB_ID = ? \n" + 
        "    AND SEC_ID = ? ";
    
    public static int deleteRouteStatus(long sub, long sec) throws SQLException {
        int iRet = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(sub));
        lParams.add(new Long(sec));
        iRet = DataAccessObject.executeUpdate(SQL_DEL_ROUTE_PROC_STATUS, lParams, null, 
                                       new ConnectorVO());
        return iRet;
    }
    
    //Se cambio el JOB_ID por DTR_ID
    private static final String INSERT_DT_JOB_REPORT = "INSERT INTO DT_JOB_REPORT (DTR_ID, CREATED_DATETIME, SUB_ID, SEC_ID) VALUES (?,?,?,?)";
    
    /**
     * Metodo que inserta en DT_JOB_REPORT para despues usarlo en His_error, para tenerlo de referencia en el error de referencia unica
     **/
    public static int dtJobReport(long dtrId, Date date, String sub, String sec) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(dtrId));
        lParams.add(date);
        lParams.add(sub);
        lParams.add(sec);
        return DataAccessObject.executeUpdate(INSERT_DT_JOB_REPORT, lParams, null, new ConnectorVO());
    }
    
    private static final String DELETE_DT_JOB_REPORT = "DELETE FROM DT_JOB_REPORT WHERE JOB_ID = ? AND SUB_ID = ? AND SEC_ID = ?";
    
    /**
     * Metodo que borra en DT_JOB_REPORT 
     **/
    public static int deleteJobReport(String jobId, long sub, long sec) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(jobId);
        lParams.add(new Long(sub));
        lParams.add(new Long(sec));
        return DataAccessObject.executeUpdate(DELETE_DT_JOB_REPORT, lParams ,  null, new ConnectorVO());
    }
    
    private static final String SQL_DT_JOB_REPORT = "SELECT JOB_ID FROM DT_JOB_REPORT WHERE SUB_ID=? AND SEC_ID = ?";
    
    /**
     * Método que trae el job_id si el usuario no lo trae en sesion y valida por subsistema-sector
     **/
    public static long getDtJobReport(long sub, long sec) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(sub));
        lParams.add(new Long(sec));
        long job_id =0;
        
        List lTmp = DataAccessObject.select(SQL_DT_JOB_REPORT, lParams, null, new ConnectorVO());
        if(lTmp.size() > 0){
            job_id = ((Double)((HashMap)lTmp.get(0)).get("DTR_ID")).longValue();
        }
        
        return job_id;
    }
    
    private static final String SQL_RW_SERVER = "SELECT DT.DTR_ID, RW.JOB_ID, RW.STATUS_CODE , RW.STATUS_MESSAGE\n" + 
            " FROM DT_JOB_REPORT DT\n" + 
            "    INNER JOIN RW_OREPORTS.RW_SERVER_JOB_QUEUE RW ON (DT.DTR_ID = RW.DTR_ID)\n" + 
            " WHERE 1=1\n" +
            " AND DT.SUB_ID = ?\n" +
            " AND DT.SEC_ID = ?\n";

    public static HashMap buscaStatus(long subId, long secId) throws SQLException {
        HashMap hm = new HashMap();
        List lParams = new ArrayList();
        lParams.add(new Long(subId));
        lParams.add(new Long(secId));
        List lTmp = DataAccessObject.select(SQL_RW_SERVER,lParams,null, new ConnectorVO());
        if(lTmp.size() > 0){
            hm = (HashMap)lTmp.get(0);
        }
        return hm;
    }
    
   
        
     private static final String GET_ANTICIPOS_NO_TIMBRADOS = 
     "SELECT ACC.ACC_ID,P.PAYMENT_ID,P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED,P.PAYMENT_AMOUNT-nvl(P.PAYMENT_AMOUNT_APPLIED,0) TOTAL,\n" + 
     "       P.USER_ID, P.PAYMENT_LOC_ID, P.PAYMENT_DATE, P.PAYMENT_STATUS, P.STORE_ID, LOT.SUB_ID, LOT.SEC_ID \n" +
     "       FROM ACCOUNTS ACC \n" + 
     "       LEFT JOIN PAYMENTS P ON (P.ACC_ID = ACC.ACC_ID) \n" + 
     "       INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) \n" + 
     "      WHERE P.PAYMENT_STATUS = ? \n" + 
     "           AND P.CFDI_PRE_PAYMENT_PROC_FLAG = 0 \n" + 
     "           AND LOT.SUB_ID = ? \n" + 
     "           AND LOT.SEC_ID =? \n" + 
     "       ORDER BY ACC.ACC_ID\n";
        
    /**
     * Método que valida si hay anticipos que no estan timbrados para la ruta,
     **/     
    public static boolean ValAnticiposNoTimbrados(long sub,long sec)throws SCAException{
        boolean bRet = false;
        List lParams = new ArrayList();
        lParams.add(Constants.POR_APLICAR);
        lParams.add(new Long(sub));
        lParams.add(new Long(sec));
        try { 
        
            for(Iterator it = DataAccessObject.select(GET_ANTICIPOS_NO_TIMBRADOS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
                HashMap hmTmp = (HashMap) it.next();
                if( hmTmp.size()>0 ){
                    bRet = true;
                }
            }
        } catch (SQLException e) {
                    throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
        }
        return bRet;
    }
    
    private static final String GET_MOV_PAGADOS_NO_TIMBRADOS = 
    "SELECT P.PAYMENT_ID, ACC.ACC_ID, M.MOV_ID ,SUM(PD.PAYMENT_DET_AMOUNT_APPLIED) MONTO_APLICADO \n" + 
    "           FROM LOTS LOT\n" + 
    "           INNER JOIN ACCOUNTS ACC ON (ACC.LOT_ID = LOT.LOT_ID )\n" + 
    "           INNER JOIN MOVEMENTS M ON (M.ACC_ID = ACC.ACC_ID)\n" + 
    "           INNER JOIN PAYMENT_DETAILS PD ON (PD.MOV_ID = M.MOV_ID )\n" + 
    "           INNER JOIN PAYMENTS P ON(P.PAYMENT_ID = PD.PAYMENT_ID )\n" + 
    "           WHERE 1=1 \n" + 
    "           AND M.MOVS_ID IN (?,?) \n" + 
    "           AND M.MOV_APPLY_PERIOD = ?\n" + 
    "           AND LOT.SUB_ID = ?\n" + 
    "           AND LOT.SEC_ID = ? \n" + 
    "           AND P.CFDI_PRE_PAYMENT_PROC_FLAG =0 \n" + 
    "         GROUP BY  P.PAYMENT_ID, ACC.ACC_ID, M.MOV_ID " ;
    
    /**
     * Método que valida los movimientos pagados pero que no estan timbrados,
     **/         
    public static boolean valMovPagadosTimbrados(long sub,long sec, String cccPeriodTimb)throws SCAException{
       boolean bRet = false;
       List lParams = new ArrayList();
       lParams.add(new Long ( Constants.STATUS_PAGADO ));
       lParams.add(new Long ( Constants.STATUS_PAGADO_PARCIALMENTE ));
       lParams.add(cccPeriodTimb);
       lParams.add(new Long(sub));
        lParams.add(new Long(sec));
       try { 
       
           for(Iterator it = DataAccessObject.select(GET_MOV_PAGADOS_NO_TIMBRADOS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
               HashMap hmTmp = (HashMap) it.next();
               if( hmTmp.size()>0 ){
                   bRet = true;
               }
           }
       } catch (SQLException e) {
                   throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
       }
       return bRet;
    }
    
    ///////////////////////////////////////
     private static final String GET_ANTICIPOS_NO_TIMBRADOS_ACCID = 
     "SELECT ACC.ACC_ID,P.PAYMENT_ID,P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED,P.PAYMENT_AMOUNT-nvl(P.PAYMENT_AMOUNT_APPLIED,0) TOTAL,\n" + 
     "       P.USER_ID, P.PAYMENT_LOC_ID, P.PAYMENT_DATE, P.PAYMENT_STATUS, P.STORE_ID, LOT.SUB_ID, LOT.SEC_ID \n" +
     "       FROM ACCOUNTS ACC \n" + 
     "       LEFT JOIN PAYMENTS P ON (P.ACC_ID = ACC.ACC_ID) \n" + 
     "       INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) \n" + 
     "      WHERE P.PAYMENT_STATUS = ? \n" + 
     "           AND P.CFDI_PRE_PAYMENT_PROC_FLAG = 0 \n" + 
     "           AND ACC.ACC_ID = ? \n" + 
     "       ORDER BY ACC.ACC_ID\n";
        
     /**
     * Método que valida si hay anticipos que no estan timbrados para la cuenta
     **/     
     public static boolean ValAnticiposNoTimbradosAccId(String accId)throws SCAException{
        boolean bRet = false;
        List lParams = new ArrayList();
        lParams.add(Constants.POR_APLICAR);
        lParams.add(accId);
        try { 
        
            for(Iterator it = DataAccessObject.select(GET_ANTICIPOS_NO_TIMBRADOS_ACCID, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
                HashMap hmTmp = (HashMap) it.next();
                if( hmTmp.size()>0 ){
                    bRet = true;
                }
            }
        } catch (SQLException e) {
                    throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
        }
        return bRet;
     }
     
     private static final String GET_MOV_PAGADOS_NO_TIMBRADOS_ACCID =
     "SELECT P.PAYMENT_ID, ACC.ACC_ID, M.MOV_ID ,SUM(PD.PAYMENT_DET_AMOUNT_APPLIED) MONTO_APLICADO  \n" + 
     "               FROM LOTS LOT\n" + 
     "               INNER JOIN ACCOUNTS ACC ON (ACC.LOT_ID = LOT.LOT_ID ) \n" + 
     "               INNER JOIN MOVEMENTS M ON (M.ACC_ID = ACC.ACC_ID) \n" + 
     "               INNER JOIN PAYMENT_DETAILS PD ON (PD.MOV_ID = M.MOV_ID )\n" + 
     "               INNER JOIN PAYMENTS P ON(P.PAYMENT_ID = PD.PAYMENT_ID )\n" + 
     "               WHERE 1=1 \n" + 
     "               AND M.MOVS_ID IN (2,4) \n" + 
     "               AND M.MOV_APPLY_PERIOD = ?\n" + 
     "               AND ACC.ACC_ID = ? \n" + 
     "              AND P.CFDI_PRE_PAYMENT_PROC_FLAG =0 \n" + 
     "             GROUP BY  P.PAYMENT_ID, ACC.ACC_ID, M.MOV_ID" ;
     
     /**
     * Método que valida los movimientos pagados pero que no estan timbrados,
     **/         
     public static boolean valMovPagadosTimbradosAccId(String accId,String cccPeriodTimb)throws SCAException{
       boolean bRet = false;
       List lParams = new ArrayList();
       lParams.add(cccPeriodTimb);
       lParams.add(accId);
       try { 
       
           for(Iterator it = DataAccessObject.select(GET_MOV_PAGADOS_NO_TIMBRADOS_ACCID, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
               HashMap hmTmp = (HashMap) it.next();
               if( hmTmp.size()>0 ){
                   bRet = true;
               }
           }
       } catch (SQLException e) {
                   throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
       }
       return bRet;
     }

    
    private static final String INSERT_INVOICES_OTHER_CHARGES =
    "INSERT INTO /*+ APPEND */ HIS_INVOICE NOLOGGING (ACC_ID,CCC_PERIOD,SUB_ID,SEC_ID,CCC_DUE_DATE,CCC_CUT_DATE,PRO_BALANCE_AMOUNT,LOCALIZATION,PRO_BALANCE_APPLIED,\n" + 
    "        CLN_ID,RTE_ID,TAC_ID,CAC_ID,LEGAL,DUE_MONTHS,LOT_ID,ACC_DIAMETER,MET_ID,DOMICILIATION,INVOICE_ID)\n" + 
    "SELECT  L.ACC_ID, CCC.CCC_PERIOD, L.SUB_ID, L.SEC_ID, CCC.CCC_DUE_DATE, CCC.CCC_CUT_DATE, 0 PRO_BALANCE_AMOUNT, \n" + 
    "        L.SUB_ID || '-' || L.SEC_ID || '-' || LOT.LOT_BLOCK || '-' || LOT.LOT_LOT || '-' || LOT.LOT_FRACTION LOCALIZATION, \n" + 
    "        0 PRO_BALANCE_APPLIED, A.CLN_ID, A.RTE_ID, A.TAC_ID, A.CAC_ID, DECODE (LEG.ACC_ID, NULL, 'FALSE', LEG.STATUS) LEGAL,  nvl(DM.DUE_MONTHS,0) DUE_MONTHS, LOT.LOT_ID, \n" + 
    "        A.ACC_DIAMETER, A.MET_ID, DECODE( NVL (BD_STATUS, 'NO_EXISTE'), 'ACTIVO', 'TRUE', 'FALSE') DOMICILIATION, \n" + 
    "        SEQ_INVOICE.NEXTVAL INVOICE_ID \n" + 
    "FROM LECTURES L, \n" + 
    "ACCOUNTS A, \n" + 
    "LOTS LOT, \n" + 
    "CAT_COMMERCIAL_CALENDAR CCC, \n" + 
    "DUE_LAST_SYSTEM1_DETAIL DM, \n" + 
    "BANK_DOMICILIATION BD, \n" + 
    "LEGAL LEG\n" + 
    "WHERE 1=1 \n" + 
    "AND L.CCAL_ID = ? \n" + 
    "AND L.SUB_ID = CCC.SUB_ID \n" + 
    "AND L.SEC_ID = CCC.SEC_ID \n" + 
    "AND L.CCAL_ID = CCC.CCC_PERIOD \n" + 
    "AND L.ACC_ID = A.ACC_ID \n" + 
    "AND A.LOT_ID = LOT.LOT_ID \n" + 
    "AND L.ACC_ID = DM.ACC_ID (+) \n" + 
    "AND L.SUB_ID = DM.SUB_ID (+) \n" + 
    "AND L.SEC_ID = DM.SEC_ID (+)\n" + 
    "AND L.SUB_ID = ? \n" + 
    "AND L.SEC_ID = ? \n" + 
    "AND A.ACC_ID = BD.ACC_ID (+) \n" + 
    "AND A.ACC_ID = LEG.ACC_ID (+) \n" + 
    "AND A.RCAN_ID IS NULL \n" + 
    "AND NOT EXISTS ( \n" + 
    "    SELECT HI.ACC_ID \n" + 
    "    FROM HIS_INVOICE HI\n" + 
    "    WHERE 1=1\n" + 
    "    AND HI.SUB_ID = L.SUB_ID\n" + 
    "    AND HI.SEC_ID = L.SEC_ID\n" + 
    "    AND HI.CCC_PERIOD = L.CCAL_ID \n" + 
    "    AND HI.ACC_ID = L.ACC_ID \n" + 
    ") \n" + 
    "AND EXISTS (\n" + 
    "    SELECT 1\n" + 
    "    FROM MOVEMENTS M\n" + 
    "    WHERE 1=1\n" + 
    "    AND M.MOV_APPLY_PERIOD = L.CCAL_ID \n" + 
    "    AND M.ACC_ID = A.ACC_ID\n" + 
    ")";
    
    public static int insertInvoicesOtherCharges(long subId, long secId, String sPeriod, Connection con)throws SQLException{
        int iRet = 0;
        List lParams = new ArrayList();
        lParams.add( sPeriod );
        lParams.add( new Long( subId ) );
        lParams.add( new Long( secId ) );
      //  lParams.add(Constants.ACTIVO);
        iRet = DataAccessObject.executeUpdate( INSERT_INVOICES_OTHER_CHARGES, lParams, con, new ConnectorVO() );
        
        return iRet;
    }
    
    public static int insertInvoiceAccountOtherCharges(long subId, long secId, String sPeriod, long accId, Connection con)throws SQLException{
        int iRet = 0;
        String sSQL = INSERT_INVOICES_OTHER_CHARGES + "\n AND A.ACC_ID = ? ";
        List lParams = new ArrayList();
        lParams.add( sPeriod );
        lParams.add( new Long( subId ) );
        lParams.add( new Long( secId ) );
        lParams.add( new Long( accId ) );
        iRet = DataAccessObject.executeUpdate( sSQL, lParams, con, new ConnectorVO() );
        
        return iRet;
    }
    
    private static final String SQL_SUB_X_SEC = 
        "select l.sub_id, l.sec_id from accounts a\n" + 
        "inner join lots l on (l.lot_id = a.lot_id )\n" + 
        "where 1=1\n" + 
        "and a.acc_id = ? ";
    
    public static HashMap getSubXSec(long account, Connection con) {
       
       
        List lParams = new ArrayList();
        HashMap hmTmp = new HashMap();
        lParams.add(new Long(account));
        try {
                for(Iterator it = DataAccessObject.select(SQL_SUB_X_SEC, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                hmTmp = (HashMap) it.next();
                
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return hmTmp;
    }
    
    
    private static final String GET_ACC_OTCHARGES_SQL =
    "SELECT  ACC_ID, CCC_PERIOD, SUB_ID, SEC_ID, CCC_DUE_DATE, CCC_CUT_DATE, 0 PRO_BALANCE_AMOUNT, \n" + 
    "        LOCALIZATION, \n" + 
    "        0 PRO_BALANCE_APPLIED, CLN_ID, RTE_ID, TAC_ID, CAC_ID, LEGAL JURIDICO, DUE_MONTHS, LOT_ID, \n" + 
    "        ACC_DIAMETER, MET_ID, DOMICILIATION DOMICILIADA, \n" + 
    "        INVOICE_ID \n" + 
    "FROM HIS_INVOICE NOLOGGING \n" +  
    "WHERE 1=1 \n" +  
    "AND SUB_ID = ? \n" + 
    "AND SEC_ID = ? \n" + 
    "AND CCC_PERIOD = ? \n" +
    "AND ACC_ID = ?";
    
    
    /** 
       * Hace una búsqueda de las cuentas que no tengan consumo, pero que si cuentan con Otros Cargos.
       * 
       * @autor  Joel Guajardo: En base a la función getAccConsumption
       * @param accId   Cuenta de la que se obtendran los datos 
       * @return Regresa una lista con todas las cuentas y los datos que tiene asociados  
       */
      public static List getInvoiceAccountOtherCharges(long subId, long secId, String sPeriod, long accId, Connection con) throws SQLException {
          List lRet = new ArrayList();
          List lParams = new ArrayList();
          
          lParams.add(new Long(subId));
          lParams.add(new Long(secId));
          lParams.add(sPeriod);
          lParams.add(new Long(accId));
          
          try {
              for (Iterator i = 
                   DataAccessObject.select(GET_ACC_OTCHARGES_SQL, lParams, 
                                           con, new ConnectorVO()).iterator(); 
                   i.hasNext(); ) {
                  lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
              }
          } catch (SQLException e) {
              throw e;
          }
          return lRet;
      }
      
    private static final String GET_CANCELLED_STATUS_INVOICE = 
    "SELECT INVOICE_ID\n" + 
    "FROM HIS_INVOICE_X_XML HIXML\n" + 
    "WHERE 1=1\n" + 
    "   AND HIXML.CANCELLED_STATUS = ?\n" + 
    "   AND HIXML.INVOICE_ID = ?";
       
    /**
    * Método que valida el estatus de cancelación de la factura.
    **/     
    public static boolean ValCancelledStatus(String invoiceId)throws SCAException{
       boolean bRet = false;
       List lParams = new ArrayList();
       lParams.add(Constants.FACTURA_CANCELADA);
       lParams.add(invoiceId);
       try { 
       
           for(Iterator it = DataAccessObject.select(GET_CANCELLED_STATUS_INVOICE, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
               HashMap hmTmp = (HashMap) it.next();
               if( hmTmp.size()>0 ){
                   bRet = true;
               }
           }
       } catch (SQLException e) {
                   throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
       }
       return bRet;
    }
   
    private static final String GET_INVOICE_CANCELLED_INFO =
    "SELECT  HIXML.UUID,CLN.CLN_ID, CLN.CLN_EMAIL, decode(CLN.cln_rfc, null, 'XAXX010101000', CLN.cln_rfc) cln_rfc,\n" + 
    "            'I' TIPO,to_char(to_number(HIXML.total_amount),'fm9999999990.00')TOTAL_AMOUNT,INSYS.INSYS_ID\n" + 
    "    FROM HIS_INVOICE_X_XML HIXML\n" + 
    "    INNER JOIN CFD_SERIES_FOLIOS CSF ON (HIXML.SERIE_TRANSACTION_ID = CSF.SERIE_TRANSACTION_ID)\n" + 
    "    INNER JOIN CFDI_CONF_SERVICE CFDI ON (CSF.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "    INNER JOIN INVOICE_SYSTEM INSYS ON (INSYS.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "    INNER JOIN HIS_INVOICE HI ON (HI.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
    "    INNER JOIN ACCOUNTS ACC ON (HI.ACC_ID = ACC.ACC_ID)\n" + 
    "    INNER JOIN CLIENTS CLN ON (ACC.CLN_ID = CLN.CLN_ID)\n" + 
    "    WHERE 1=1\n" + 
    "    AND HIXML.INVOICE_ID = ?";
    
    private static final String GET_FOLIO_CANCELLED_INFO =
    "SELECT  HIXML.UUID,CLN.CLN_ID, CLN.CLN_EMAIL, decode(CLN.cln_rfc, null, 'XAXX010101000', CLN.cln_rfc) cln_rfc,\n" + 
    "            'I' TIPO,to_char(to_number(HIXML.total_amount),'fm9999999990.00')TOTAL_AMOUNT,INSYS.INSYS_ID,HI.FOL_ID\n" + 
    "    FROM HIS_INVOICE_X_XML HIXML\n" + 
    "    INNER JOIN CFD_SERIES_FOLIOS CSF ON (HIXML.SERIE_TRANSACTION_ID = CSF.SERIE_TRANSACTION_ID)\n" + 
    "    INNER JOIN CFDI_CONF_SERVICE CFDI ON (CSF.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "    INNER JOIN INVOICE_SYSTEM INSYS ON (INSYS.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "    INNER JOIN HIS_INVOICE_FOLIOS HI ON (HI.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
    "    INNER JOIN CLIENTS CLN ON (HI.CLN_INVOICE_ID = CLN.CLN_ID)\n" + 
    "    WHERE 1=1\n" + 
    "    AND HIXML.INVOICE_ID = ?";
    
    
    /** 
       * Hace una búsqueda de la información necesaria para el llamado de timbrado de cancelación de la factura.
       * 
       * @autor  Joel Guajardo: 
       * @param invoiceId   factura de la que se obtendran los datos 
       * @return Regresa una lista de la información de la factura que se cancelará. 
       */
      public static List getCancelledInfo(String invoiceId, String tipo, Connection con) throws SQLException {
          List lRet = new ArrayList();
          List lParams = new ArrayList();
          lParams.add(new Long(invoiceId));
          String sSQL = "";
          if(tipo.equals("INVOICE")){
              sSQL = GET_INVOICE_CANCELLED_INFO;
          }else{
              sSQL = GET_FOLIO_CANCELLED_INFO;
          }
          
          try {
              for (Iterator i = 
                   DataAccessObject.select(sSQL, lParams, 
                                           con, new ConnectorVO()).iterator(); 
                   i.hasNext(); ) {
                  lRet.add(CancelCFDI33VO.buildFromDO((HashMap)i.next()));
              }
          } catch (SQLException e) {
              throw e;
          }
          return lRet;
      }

    private static final String GET_INVOICE_40_CANCELLED_INFO =
    "SELECT  HIXML.UUID,CLN.CLN_ID, CLN.CLN_EMAIL, decode(CLN.cln_rfc, null, 'XAXX010101000', CLN.cln_rfc) cln_rfc,\n" + 
    "            'I' TIPO,to_char(to_number(HIXML.total_amount),'fm9999999990.00')TOTAL_AMOUNT,INSYS.INSYS_ID\n" + 
    "    FROM HIS_INVOICE_X_XML HIXML\n" + 
    "    INNER JOIN CFD_SERIES_FOLIOS CSF ON (HIXML.SERIE_TRANSACTION_ID = CSF.SERIE_TRANSACTION_ID)\n" + 
    "    INNER JOIN CFDI_CONF_SERVICE CFDI ON (CSF.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "    INNER JOIN INVOICE_SYSTEM INSYS ON (INSYS.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "    INNER JOIN ACCOUNTS ACC ON ( ACC.ACC_ID = ? )\n" + 
    "    INNER JOIN CLIENTS CLN ON (ACC.CLN_ID = CLN.CLN_ID)\n" + 
    "    WHERE 1=1\n" + 
    "    AND HIXML.INVOICE_ID = ?";
      
    /** 
       * Hace una búsqueda de la información necesaria para el llamado de timbrado de cancelación de la factura.
       * 
       * @autor  Joel Guajardo: 
       * @param invoiceId   factura de la que se obtendran los datos 
       * @return Regresa una lista de la información de la factura que se cancelará. 
       */
      public static List getCancelledInfo40(String invoiceId, String tipo, String sAccId, Connection con) throws SQLException {
          List lRet = new ArrayList();
          List lParams = new ArrayList();
          
          String sSQL = "";
          if(tipo.equals("INVOICE")){
              sSQL = GET_INVOICE_40_CANCELLED_INFO;
              lParams.add( sAccId );
              lParams.add(new Long(invoiceId));
          }else{
              sSQL = GET_FOLIO_CANCELLED_INFO;
              lParams.add(new Long(invoiceId));
          }
          
          try {
              for (Iterator i = 
                   DataAccessObject.select(sSQL, lParams, 
                                           con, new ConnectorVO()).iterator(); 
                   i.hasNext(); ) {
                  lRet.add(CancelCFDI33VO.buildFromDO((HashMap)i.next()));
              }
          } catch (SQLException e) {
              throw e;
          }
          return lRet;
      }
      
    private static final String UPDATE_CANCELLED_STATUS_INVOICE_X_XML =
    "UPDATE HIS_INVOICE_X_XML SET CANCELLED_STATUS=?\n" +
    " WHERE 1=1\n";
        
    public static final void updateCancelStatusxXML(String status, String tipo, long lfilter, Connection conGlobal)throws SQLException{
       List lParams = new ArrayList();
       lParams.add(new String(status));
       lParams.add(new Long(lfilter));
       String sSQL = UPDATE_CANCELLED_STATUS_INVOICE_X_XML;
       if(tipo.equals("INVOICE")){
           sSQL +=" AND INVOICE_ID = ?";
       }else{
           sSQL +=" AND FOL_ID = ?";
       }
       DataAccessObject.executeUpdate(sSQL, lParams, conGlobal, new ConnectorVO());
    }
    private static final String GET_RESULT_CANCEL = 
    "SELECT RC_TYPE, RC_DESCRIPTION \n" + 
    "FROM CAT_RESPONSE_CANCEL\n" + 
    "WHERE 1=1\n" + 
    "AND RC_CODE = ?";
    

    public static HashMap getResultCancel(String status,Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        HashMap hmRet = new HashMap();
        lParams.add(new String(status));
        List lTmp = DataAccessObject.select(GET_RESULT_CANCEL, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            String sType = "";
            for(int i=0;i<lTmp.size();i++){
                hmRet = (HashMap)lTmp.get(i);
               // sType = (hmRow).get("CR.RC_TYPE").toString();
                //return hmRet;
            }
        }
        return hmRet;
    }
    
    private static final String MERGE_MONTO_FUTURO = 
    "MERGE INTO MOVEMENTS MOV\n" + 
    "                    USING (\n" + 
    "                        select m.mov_id, decode (m.MOV_AMOUNT_PAID,0,1,4)movs_id \n" + 
    "                        from movements m\n" + 
    "                            inner join accounts a on (a.ACC_ID = m.ACC_ID)\n" + 
    "                            inner join lots l on (l.LOT_ID = a.LOT_ID)\n" + 
    "                            inner join current_period cp on (cp.SUB_ID = l.SUB_ID and cp.SEC_ID = l.SEC_ID )\n" + 
    "                            where 1=1\n" + 
    "                            and l.SUB_ID = ?\n" + 
    "                            and l.SEC_ID = ?\n" + 
    "                            and m.MOVS_ID = ?\n" + 
    "                            and m.MOV_APPLY_PERIOD = cp.ccc_period\n" + 
    "                            and a.acc_status = ?\n" + 
    "                    ) alt on (MOV.MOV_ID = alt.mov_id )\n" + 
    "                            WHEN MATCHED THEN UPDATE SET MOV.MOVS_ID = ALT.MOVS_ID,\n" + 
    "                                                         MOV.LAST_UPDATE_DATETIME = ?,\n" + 
    "                                                         MOV.LAST_UPDATE_USER = ?";
    
    public static int mergeMontosFuturo(long subsistema, long sector, String periodo, Date dNow, String sUser, Connection con)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(new Long(subsistema)); 
        lParams.add(new Long(sector)); 
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE_FUTURO));
        lParams.add( Constants.ACTIV );
        lParams.add(dNow);
        lParams.add(sUser);
        return DataAccessObject.executeUpdate(MERGE_MONTO_FUTURO,lParams, con, new ConnectorVO());
    }
    
    private static final String GET_FECHA_FORMATO_CLIENT_FOL = 
    "select TO_CHAR(F.CREATED_DATETIME+(SELECT to_number(VALUE) FROM GENERAL_PARAMETERS WHERE NAME = 'CFDI_DIF_HOUR')/24,'YYYY-MM-DD\"T\"HH24:MI:ss') FORMATO_FECHA \n" + 
    "        from folios f\n" + 
    "    where 1=1\n" + 
    "    and f.fol_id = ?";
        
    public static String getFormatoFechaClientFol(long folId, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(folId));
        List lTmp = 
            DataAccessObject.select(GET_FECHA_FORMATO_CLIENT_FOL, lParams, con, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("FORMATO_FECHA");
        } else
            return null;
    }
    
    private static final String MERGE_UPDATE_MASTER_ID = 
    "merge into payment_master pp\n" + 
    "using (\n" + 
    "    select pm.payment_master_id from \n" + 
    "    payments p\n" + 
    "    inner join payment_master pm on(pm.payment_id = p.payment_id) \n" + 
    "    where 1=1\n" + 
    "    and P.PAYMENT_ID = ?\n" + 
    "and PM.PAYMENT_OUTER_ID is null\n" + 
    ") alt on (alt.PAYMENT_MASTER_ID = PP.PAYMENT_MASTER_ID)\n" + 
    "when matched then update set PP.PAYMENT_OUTER_ID = ?\n";

    public static int mergeUpdatePaymentMaster(long payId, long payOuterID, Connection con)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(new Long(payId)); 
        lParams.add(new Long(payOuterID));
        
        return DataAccessObject.executeUpdate(MERGE_UPDATE_MASTER_ID,lParams, con, new ConnectorVO());
    }
    
    protected static long insertarPagosOuterSinMov(List listPays2, List listDetailsOuter, boolean createPaymentMaster,
                                         Connection conGlobal) throws SCAException {
        long lPaymentId = 0;
        lPaymentId = AplicaPagosMngr.insertPaymentsOuter(1, listPays2, createPaymentMaster, conGlobal);
        AplicaPagosMngr.insertPaymentsDetailsOuter(listDetailsOuter, conGlobal);
        
        return lPaymentId;
    }
    
    private static final String VALIDATE_INVOICE = 
    "select hi.invoice_id INVOICE_ID \n" + 
    "from his_invoice hi\n" + 
    "inner join his_invoice_x_xml hixml on (hi.invoice_id = hixml.invoice_id) \n" + 
    "where 1=1\n" + 
    "and HI.INVOICE_ID = ?";
    
    public static long validateInvoice(String sInvoiceId, Connection con)throws Exception{
        long loRet = 0;
        List lParams = new ArrayList();
        lParams.add( sInvoiceId );
        
        List lRet = DataAccessObject.select( VALIDATE_INVOICE, lParams, con, new ConnectorVO() );
        
        if(lRet.size() > 0){
            loRet = ((Double)((HashMap)lRet.get(0)).get("INVOICE_ID") ).longValue();
        }
        
        return loRet;
    }
    
    private static final String CANCEL_FUTURE_MOVS =
    "UPDATE MOVEMENTS MOV\n" + 
    "    SET MOV.MOVS_ID = ?, \n" + 
    "        MOV.LAST_UPDATE_DATETIME = ?, \n" + 
    "        MOV.LAST_UPDATE_USER = ?\n" + 
    "WHERE 1=1\n" + 
    "AND ACC_ID = ?\n" + 
    "AND MOVS_ID = ?";
    
    public static int cancelFutureMovs(long loAccId, String sUser, Date dNow, Connection con)throws Exception{
        List lParams = new ArrayList();
        lParams.add( new Long( Constants.STATUS_MONTO_CANCELADO_POR_SISTEMA ) );
        lParams.add( dNow );
        lParams.add( sUser );
        lParams.add( new Long( loAccId ));
        lParams.add( new Long( Constants.STATUS_SALDO_PENDIENTE_FUTURO ) );
        
        return DataAccessObject.executeUpdate(CANCEL_FUTURE_MOVS, lParams, con, new ConnectorVO());
    }
    
    private static final String GET_PAGO_XML = "SELECT p.payment_id, pxml.xml_name, pxml.xml_text\r\n" +
        "FROM payments p\r\n" +
        "INNER JOIN his_payments_x_xml pxml ON (pxml.PAYMENT_ID = p.PAYMENT_ID)\r\n" +
        "WHERE 1 = 1\r\n" +
        "AND p.payment_id = ?";
        
    public static HashMap getTextXML(String payId, Connection con) throws SQLException, 
                                                           Exception, 
                                                           IOException {
        String sSQL = GET_PAGO_XML;
        PreparedStatement pstmt = con.prepareStatement(sSQL);
        pstmt.setString(1, payId);
        ResultSet rs = pstmt.executeQuery();
        HashMap hmTmp = new HashMap();
        while(rs.next()){
            
            hmTmp.put("payId", rs.getString(1));
            hmTmp.put("xmlName", rs.getString(2));
            String plantilla = clobToString(rs.getClob(3));
            hmTmp.put("plantilla", plantilla);
        }
        return hmTmp;
        
    }
    
    public static String getNombreXML(String payId, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(payId));
        List lTmp = 
            DataAccessObject.select(GET_PAGO_XML, lParams, con, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("XML_NAME");
        } else
            return null;
    }
    
    private static final String GET_PROCESS_PAYMENT = "SELECT PROCESS_PAYMENT_NUM\r\n" +
        "FROM payments p\r\n" +
        "INNER JOIN his_payments_x_xml pxml ON (pxml.PAYMENT_ID = p.PAYMENT_ID)\r\n" +
        "WHERE 1 = 1\r\n" +
        "AND p.payment_id = ?";
        
    public static long getProcessPayment(String payId, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(payId));
        List lTmp = 
            DataAccessObject.select(GET_PROCESS_PAYMENT, lParams, con, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("PROCESS_PAYMENT_NUM")).longValue();
        } else
            return 0;
    }
    
    private static final String VALIDATE_MOVS_HEALTHY =
    "SELECT to_char(HIS_INVOICE_ID) HIS_INVOICE_ID, TO_CHAR(REGS) REGS \n" + 
    "FROM ( \n" + 
    "    SELECT HIS_INVOICE_ID, COUNT(*) REGS\n" + 
    "    FROM (\n" + 
    "            select  HI.INVOICE_ID HIS_INVOICE_ID, M.INVOICE_ID\n" + 
    "            from his_invoice hi \n" + 
    "            inner join movements m on (m.acc_id = hi.acc_id and m.mov_apply_period = hi.ccc_period)\n" + 
    "            where 1=1\n" + 
    "            AND HI.SUB_ID = ? \n" + 
    "            AND HI.SEC_ID = ? \n" + 
    "            AND hi.ccc_period = ? \n" + 
    "            GROUP BY HI.INVOICE_ID, M.INVOICE_ID\n" + 
    "    )\n" + 
    "    WHERE 1=1\n" + 
    "    and INVOICE_ID is not null\n" + 
    "    GROUP BY HIS_INVOICE_ID\n" + 
    "    ORDER BY REGS DESC\n" + 
    ")\n" + 
    "WHERE REGS >= 2\n" + 
    "UNION ALL\n" + 
    "SELECT to_char(HIS_INVOICE_ID) HIS_INVOICE_ID, TO_CHAR(REGS) REGS \n" + 
    "FROM ( \n" + 
    "    SELECT HIS_INVOICE_ID, COUNT(*) REGS\n" + 
    "    FROM (\n" + 
    "            select  HI.INVOICE_ID HIS_INVOICE_ID, M.INVOICE_ID, M.ACC_ID\n" + 
    "            from his_invoice hi \n" + 
    "            inner join movements m on (m.invoice_id = hi.invoice_id and m.mov_apply_period = hi.ccc_period)\n" + 
    "            where 1=1\n" + 
    "            AND HI.SUB_ID = ? \n" + 
    "            AND HI.SEC_ID = ? \n" + 
    "            AND hi.ccc_period = ? \n" + 
    "            GROUP BY HI.INVOICE_ID, M.INVOICE_ID, M.ACC_ID\n" + 
    "    )\n" + 
    "    WHERE 1=1\n" + 
    "    and INVOICE_ID is not null\n" + 
    "    GROUP BY HIS_INVOICE_ID\n" + 
    "    ORDER BY REGS DESC\n" + 
    ")\n" + 
    "WHERE REGS >= 2";
    
    
    public static String validateMovsHealthy(long loSubId, long loSecId, String sPeriod, Connection con) throws Exception{
        String sRet = "";
        
        List lParams = new ArrayList();
        lParams.add( new Long (loSubId) );
        lParams.add( new Long (loSecId) );
        lParams.add( sPeriod );
        lParams.add( new Long (loSubId) );
        lParams.add( new Long (loSecId) );
        lParams.add( sPeriod );
        
        for(Iterator it = DataAccessObject.select(VALIDATE_MOVS_HEALTHY, lParams, con, new ConnectorVO() ).iterator(); it.hasNext(); ){
            HashMap hmTmp = (HashMap)it.next();
            sRet += "INVOICE_ID: " + hmTmp.get("HIS_INVOICE_ID") + "    REGS: " + hmTmp.get("REGS");
        }
        
        return sRet;
    }
    
    private static final String GET_ACCOUNTS_NEED_DIV_MOVS_SQL =
    "SELECT m.acc_id,\n" + 
    "       pd.mov_id,\n" + 
    "       SUM (pd.payment_det_amount_applied) tot_det,\n" + 
    "       SUM (m.mov_amount_paid) tot_mov\n" + 
    "   FROM payment_details pd, movements m\n" + 
    "  WHERE 1 = 1\n" + 
    "           AND m.mov_id = pd.mov_id\n" + 
    "           AND m.movs_id = 4\n" + 
    "           AND pd.payment_id IN (select p.payment_id\n" + 
    "                                 from payments p,\n" + 
    "                                 accounts a,\n" + 
    "                                 lots l\n" + 
    "                                 where 1=1\n" + 
    "                                 and p.acc_id = a.acc_id\n" + 
    "                                 and l.lot_id = a.lot_id\n" + 
    "                                 and l.sub_id = ?\n" + 
    "                                 and l.sec_id = ?\n" + 
    "                                 and p.payment_status = 'POR APLICAR')\n" + 
    "GROUP BY pd.mov_id, m.acc_id"; 

     /** 
        * Método encargado de devolver una lista con las cuentas que necesiten dividir sus
        * movimientos para despues aplicar los cargos
        * 
        * @autor Erick Villegas:
        * @param subId  SubSistema a filtrar
        * @param secId  Sector a filtrar
        * @return Regresa una lista con todas las cuentas que requieran dividir sus movimientos
    **/
    public static List getAccNeedDivMovs (long subId, long secId, Connection con) throws Exception{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        lParams.add(new Long(subId));
        lParams.add(new Long(secId));
        
        //log.debug("->"+GET_ACCOUNTS_NEED_DIV_MOVS_SQL+"<-");
        
        for (Iterator i = 
                         DataAccessObject.select(GET_ACCOUNTS_NEED_DIV_MOVS_SQL, lParams, 
                                                 con, new ConnectorVO()).iterator(); 
                         i.hasNext(); ) {
            lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
        }

        return lRet;
    }
}