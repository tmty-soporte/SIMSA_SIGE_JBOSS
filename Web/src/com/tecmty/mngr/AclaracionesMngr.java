package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AclaracionEdoCtaVO;
import com.tecmty.db.bean.AclaracionFactVO;
import com.tecmty.db.bean.BankDomiciliationVO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.ComplaintsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.EmergenciesVO;
import com.tecmty.db.bean.HisDiscountsVO;
import com.tecmty.db.bean.HisPartialityVO;
import com.tecmty.db.bean.HisRetentionVO;
import com.tecmty.db.bean.InspectionsVO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.LegalVO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PayDetailsVO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.WorkOrderVO;
import com.tecmty.db.dao.BankDomiciliationDAO;
import com.tecmty.struts.util.HTTPReader;
import com.tecmty.util.ComboBean;
import com.tecmty.util.QRAccountInfoGeneral;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import java.io.InputStreamReader;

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

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

//import com.tecmty.db.bean.LimpiezaVO;


//import java.sql.Date;


public class AclaracionesMngr { 
    private static Log log = LogFactory.getLog(AplicaPagosMngr.class);

    /**
     * Query que busca los detalles de facturaci�n de una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String ACLARACIONES_FACTURACION_SQL =
        /*"SELECT A.ACC_ID, CD.DMT_DESCRIPTION, CMT.MTYP_DESCRIPTION, LL.LECT_CONSUMPTION, DUE_MONTHS, " +
        "       A.MET_ID, CMB.MBR_DESCRIPTION, CR.RTE_DESCRIPTION, CI.IND_DESCRIPTION, " +
        "       A.ACC_SUGGESTED_CONSUMPTION, A.ACC_AVERAGE_CONSUMPTION, " +
        "       A.ACC_FIX_CONSUMPTION, PP.LIM_INF_ANT, PP.LIM_SUP_ANT, " +
        "       CCC.CCC_DUE_DATE, CCC.CCC_CUT_DATE, MMS.INSTALATION_DATE, " +
        "       CCC2.CCC_READ AS NEXT_LECTURE " +
        "FROM ACCOUNTS A LEFT JOIN CAT_METER_BRANDS CMB ON (A.MBR_ID = CMB.MBR_ID) " +
        "       LEFT JOIN CAT_METERS CM ON (CM.MET_ID = A.MET_ID AND CM.MBR_ID = A.MBR_ID) " +
        "       INNER JOIN CAT_DIAMETER CD ON (CD.DMT_ID = A.ACC_DIAMETER) " +
        "       LEFT JOIN CAT_METER_TYPES CMT ON (CMT.MTYP_ID = CM.MTYP_ID) " +
        "       INNER JOIN DUE_MONTHS DM ON (DM.ACC_ID = A.ACC_ID) " +
        "       INNER JOIN LOTS LOT ON (LOT.LOT_ID = A.LOT_ID) " +
        "       LEFT JOIN LAST_LECTURE LL ON (A.ACC_ID = LL.ACC_ID) " +
        "       INNER JOIN CURRENT_PERIOD CP ON (   LOT.SEC_ID = CP.SEC_ID  AND LOT.SUB_ID = CP.SUB_ID ) " +
        "	LEFT JOIN LECTURES LEC ON (LEC.ACC_ID = A.ACC_ID AND LEC.CCAL_ID = CP.CCC_PERIOD) " +
        "       LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC ON (  LOT.SEC_ID = CCC.SEC_ID AND LOT.SUB_ID = CCC.SUB_ID " +
        "                                                   AND CP.CCC_PERIOD = CCC.CCC_PERIOD ) " +
        "       INNER JOIN CAT_INDUSTRIES CI ON (    A.RTE_ID = CI.RTE_ID AND A.IND_ID = CI.IND_ID ) " +
        "       INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID) " +
        "       INNER JOIN PREVIOUS_PERIOD PP ON (    LOT.SEC_ID = PP.SEC_ID AND LOT.SUB_ID = PP.SUB_ID ) " +
        "       INNER JOIN NEXT_PERIOD NP ON (    LOT.SEC_ID = NP.SEC_ID AND LOT.SUB_ID = NP.SUB_ID ) " +
        "       LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC2 ON ( LOT.SEC_ID = CCC2.SEC_ID AND LOT.SUB_ID = CCC2.SUB_ID " +
        "                                                   AND NP.CCC_PERIOD_NXT = CCC2.CCC_PERIOD ) " +
        "       LEFT JOIN ( SELECT ACC_ID, MAX(INSTALATION_DATE)INSTALATION_DATE " +
        "                   FROM METER_INSTALATION GROUP BY ACC_ID) MMS ON(MMS.ACC_ID = A.ACC_ID) " +
        "WHERE A.ACC_ID = ? ";*/

        "SELECT A.ACC_ID, CD.DMT_DESCRIPTION, CMT.MTYP_DESCRIPTION, LL.TOTAL_ENERGY, DUE_MONTHS,   " + 
        "A.MET_ID, CMB.MBR_DESCRIPTION, CR.RTE_DESCRIPTION, CI.IND_DESCRIPTION,   " + 
        "A.ACC_SUGGESTED_CONSUMPTION, A.ACC_AVERAGE_CONSUMPTION,   " + 
        "A.ACC_FIX_CONSUMPTION, PP.LIM_INF_ANT, PP.LIM_SUP_ANT,  " + 
        "CCC.CCC_DUE_DATE, CCC.CCC_CUT_DATE,A.SELLO_ID, CSB.SBR_DESCRIPTION,  " + 
        "(SELECT MAX(MIC_INSTALATION_DATE) FROM MICRO_MED MM WHERE MM.ACC_ID =? AND MM.JOB_ID IN (SELECT JOB_ID FROM CAT_JOBS_MICRO WHERE JOB_FLAG=?)) INSTALATION_DATE ,   " + 
        "CCC2.CCC_READ AS NEXT_LECTURE   " + 
        "FROM ACCOUNTS A LEFT JOIN CAT_SELLO_BRANDS CSB ON (A.SBR_ID = CSB.SBR_ID)\n" + 
        "LEFT JOIN CAT_SELLOS CS ON (CS.SELLO_ID = A.SELLO_ID AND CS.SBR_ID = A.SBR_ID) " +
        "LEFT JOIN CAT_METER_BRANDS CMB ON (A.MBR_ID = CMB.MBR_ID)  " + 
        "LEFT JOIN CAT_METERS CM ON (CM.MET_ID = A.MET_ID AND CM.MBR_ID = A.MBR_ID)   " + 
        "INNER JOIN CAT_DIAMETER CD ON (CD.DMT_ID = A.ACC_DIAMETER)   " + 
        "LEFT JOIN CAT_METER_TYPES CMT ON (CMT.MTYP_ID = CM.MTYP_ID)   " + 
        "INNER JOIN DUE_MONTHS DM ON (DM.ACC_ID = A.ACC_ID)   " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = A.LOT_ID)  " + 
        "LEFT JOIN LAST_LECTURE LL ON (A.ACC_ID = LL.ACC_ID)   " + 
        "INNER JOIN CURRENT_PERIOD CP ON (   LOT.SEC_ID = CP.SEC_ID  AND LOT.SUB_ID = CP.SUB_ID )   " + 
        "LEFT JOIN LECTURES LEC ON (LEC.ACC_ID = A.ACC_ID AND LEC.CCAL_ID = CP.CCC_PERIOD)  " + 
        "LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC ON (  LOT.SEC_ID = CCC.SEC_ID AND LOT.SUB_ID = CCC.SUB_ID   " + 
        "AND CP.CCC_PERIOD = CCC.CCC_PERIOD )  " + 
        "INNER JOIN CAT_INDUSTRIES CI ON (    A.RTE_ID = CI.RTE_ID AND A.IND_ID = CI.IND_ID ) " + 
        "INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID)  " + 
        "INNER JOIN PREVIOUS_PERIOD PP ON (    LOT.SEC_ID = PP.SEC_ID AND LOT.SUB_ID = PP.SUB_ID )   " + 
        "INNER JOIN NEXT_PERIOD NP ON (    LOT.SEC_ID = NP.SEC_ID AND LOT.SUB_ID = NP.SUB_ID )  " + 
        "LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC2 ON ( LOT.SEC_ID = CCC2.SEC_ID AND LOT.SUB_ID = CCC2.SUB_ID   " + 
        "AND NP.CCC_PERIOD_NXT = CCC2.CCC_PERIOD )    " + 
        "WHERE A.ACC_ID = ? ";

    /**
     * Función que busca los detalles de facturación de una cuenta.
     * 
     * @autor : Miguel Aguilar
     * 
     * @param voFilter      Filtro con la cuenta a buscar
     * @return              regresa Clase del tipo AclaracionFactVO con los detalles de facturación
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static AclaracionFactVO getAclaracionesFacturacion(AclaracionFactVO voFilter) throws SQLException {
        AclaracionFactVO voRet = null;
        List lParams = new ArrayList();
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(Constants.JOB_FLAG_ACTIV));
        lParams.add(new Long(voFilter.getAccId()));
        log.debug("FACTURACION");
        List lTmp = 
            DataAccessObject.select(ACLARACIONES_FACTURACION_SQL, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = AclaracionFactVO.buildFromDO(hmRow);
        }
        return voRet;
    }
    /*
    private static HashMap do2hmFilterCuenta(AclaracionFactVO voFilter) {
        HashMap hmRet = new HashMap();
        AclaracionFactVO voTmp = voFilter;
        if (voTmp.getAccId() > -1)
            hmRet.put("A.ACC_ID", new Long(voTmp.getAccId()));
        return hmRet;
    }
*/

    /**
     * Query que busca los detalles de Estado de Cuenta de una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String ACLARACIONES_EDO_CTA_SQL =
        /*"SELECT ACC_ID, CUR_DUE_PERIOD, CONG_ID, TRUNC(CONG_ID) AS CONG_STRING, CONG_PRESENTATION_ORDER, CONG_DESCRIPTION, SUBTOTAL, TAXES, TOTAL " +
        "FROM ACCOUNT_BALANCE " + "WHERE ACC_ID = ? " + "ORDER BY CONG_PRESENTATION_ORDER ASC";*/
        "SELECT ACC_ID, CUR_DUE_PERIOD, CONG_ID, TRUNC(CONG_ID) AS CONG_STRING, CONG_PRESENTATION_ORDER, CONG_DESCRIPTION, SUBTOTAL, TAXES, TOTAL  " + 
        "FROM " + "(		 " + 
        "SELECT ACC_ID,CUR_DUE_PERIOD,CONG_ID,CONG_PRESENTATION_ORDER,CONG_DESCRIPTION,SUBTOTAL,TAXES,TOTAL " + 
        "FROM " + "AMOUNT_GROUPS_CURRENT WHERE CONG_DESCRIPTION != ? " + 
        "UNION ALL " + 
        "SELECT ACC_ID,LAST_DUE_PERIOD,CG.CONG_ID,CG.CONG_PRESENTATION_ORDER,CG.CONG_DESCRIPTION,SUBTOTAL,TAXES,TOTAL " + 
        "FROM " + "    (SELECT M.ACC_ID,PP.CCC_PERIOD_ANT LAST_DUE_PERIOD,  " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES, " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) +  " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TOTAL " + 
        "FROM       MOVEMENTS           M " + 
        "INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN PREVIOUS_PERIOD     PP ON (L.SEC_ID = PP.SEC_ID AND L.SUB_ID = PP.SUB_ID) " + 
        "WHERE 1=1 AND CG.CONG_SYSTEM = 1 AND M.MOVS_ID IN (?,?) AND M.CON_ID <> ? AND M.MOV_APPLY_PERIOD <= PP.CCC_PERIOD_ANT  " + 
        "GROUP BY M.ACC_ID, PP.CCC_PERIOD_ANT  " + " ) " + 
        "CROSS JOIN (SELECT CONG_ID, CONG_PRIORITY, CONG_PRESENTATION_ORDER, CONG_DESCRIPTION FROM CAT_CONCEPTS_GROUPS WHERE CONG_ID=19000) CG " + 
        "UNION ALL " + 
        "SELECT ACC_ID,LAST_DUE_PERIOD,CG.CONG_ID,CG.CONG_PRESENTATION_ORDER,CG.CONG_DESCRIPTION,SUBTOTAL,TAXES,TOTAL " + 
        "FROM " + "    (SELECT M.ACC_ID,CP.CCC_PERIOD LAST_DUE_PERIOD, " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES, " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) +  " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TOTAL " + 
        "FROM       MOVEMENTS           M " + 
        "INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD     CP ON (L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID) " + 
        "WHERE 1=1 AND M.MOVS_ID IN (?,?) AND M.CON_ID = ? AND M.MOV_APPLY_PERIOD <= CP.CCC_PERIOD  " + 
        "GROUP BY M.ACC_ID, CP.CCC_PERIOD  " + "    ) " + 
        "CROSS JOIN (SELECT CONG_ID, CONG_PRIORITY, CONG_PRESENTATION_ORDER, CONG_DESCRIPTION FROM CAT_CONCEPTS_GROUPS WHERE CONG_ID=1000) CG " + 
        ") " + "WHERE ACC_ID = ? ORDER BY CONG_PRESENTATION_ORDER ASC";

    /**
     * Función que busca los detalles de Estado de Cuenta de una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @return              Regresa lista con los diferentes conceptos que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getAclaracionesEdoCta(long cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.CON_DESCRIPTION_RECARGOS);
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(cuenta));
        for (Iterator it = 
             DataAccessObject.select(ACLARACIONES_EDO_CTA_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add(AclaracionEdoCtaVO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }

    /*
     * Query que busca el saldo de limpieza de una cuenta
     *
     * @autor : Miguel Aguilar

    private static final String SALDO_LIMPIEZA_SQL =
        "SELECT TOTAL_AMOUNT2_CURR_PERIOD AS SUBTOTAL, TOTAL_AMOUNT2_TAX_CURR_PERIOD AS TAXES, " +
        "       TOTAL_AMOUNT2_CURR_PERIOD + TOTAL_AMOUNT2_TAX_CURR_PERIOD AS TOTAL " +
        "FROM TOTAL_DUE " + "WHERE ACC_ID = ? ";
    */
    /*
     * Función que busca el saldo de limpieza de una cuenta
     *
     * @autor : Miguel Aguilar
     *
     * @param cuenta        Num de cuenta a ser consultada
     * @return              Regresa lista con los diferentes conceptos que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica

    public static List getCurrentLimpieza(long cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        for (Iterator i =
             DataAccessObject.select(SALDO_LIMPIEZA_SQL, lParams, null,
                                     new ConnectorVO()).iterator();
             i.hasNext(); ) {
            AclaracionEdoCtaVO voTmp =
                AclaracionEdoCtaVO.buildFromDO((HashMap)i.next());
            voTmp.setAccId(cuenta);
            voTmp.setPk();
            voTmp.setCongDescription("LIMPIEZA");
            lRet.add(voTmp);
        }
        return lRet;
    }
     */

    /**
     * Query que busca el detalle de un concepto del Edo de Cuenta de una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String EDO_CTA_DETAIL = 
        "SELECT ACC_ID, CUR_DUE_PERIOD, CONG_ID,CONG_DESCRIPTION, CON_DESCRIPTION, CONG_PRESENTATION_ORDER, " + 
        "CONG_DESCRIPTION, SUBTOTAL, TAXES, TOTAL " + 
        "FROM ACCOUNT_BALANCE_DETAIL " + "WHERE ACC_ID = ? AND CONG_ID = ? " + 
        "ORDER BY CUR_DUE_PERIOD, CONG_PRESENTATION_ORDER ASC";

    /**
     * Función que busca el detalle de un concepto del Edo de Cuenta de una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @param grupo         Busca el grupo al que pertenece el concepto para saber su procesamiento
     * @return              Regresa lista con los diferentes conceptos que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getEdoCuentaDetail(long cuenta, 
                                          long grupo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        lParams.add(new Long(grupo));
        double subtotal = 0, taxes = 0, total = 0;
        String periodo = "", periodoAnt = "";
        for (Iterator it = 
             DataAccessObject.select(EDO_CTA_DETAIL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            // Si el concepto pertenece a Rezago se le da un procesamiento especial
            if (grupo == Constants.CONG_REZAGO) {
                periodo = voTmp.getCurDuePeriod();
                if (periodoAnt == "")
                    periodoAnt = 
                            periodo; //Si es la 1ra vez que entra a la funcion inicializa la fecha anterior
                //Si los periodos son distintos, significa que los detalles del mes han terminado y empieza uno nuevo,
                //entonces se reliza la inserción de un detalle con los Totales del Mes.
                if (!(periodo.equals(periodoAnt))) {
                    AclaracionEdoCtaVO voSubtotal = new AclaracionEdoCtaVO();
                    voSubtotal.setSubtotal(subtotal);
                    voSubtotal.setTaxes(taxes);
                    voSubtotal.setTotal(total);
                    voSubtotal.setConDescription(AplicaPagosMngr.formatoPeriodo(periodoAnt));
                    voSubtotal.setIsSubtotal("true");
                    subtotal = 0;
                    taxes = 0;
                    total = 0;
                    periodoAnt = periodo;
                    lRet.add(voSubtotal);
                }
                //Si aun se encuentra en el mismo mes suma los totales
                lRet.add(voTmp);
                subtotal += voTmp.getSubtotal();
                taxes += voTmp.getTaxes();
                total += voTmp.getTotal();
                //Si es el último detalle se inserta el detalle de Totales
                if (!it.hasNext()) {
                    AclaracionEdoCtaVO voSubtotal = new AclaracionEdoCtaVO();
                    voSubtotal.setSubtotal(subtotal);
                    voSubtotal.setTaxes(taxes);
                    voSubtotal.setTotal(total);
                    voSubtotal.setConDescription(AplicaPagosMngr.formatoPeriodo(periodo));
                    voSubtotal.setIsSubtotal("true");
                    lRet.add(voSubtotal);
                }
            }
            // Si el concepto NO pertenece a Rezago se agrega a la lista directamente
            else
                lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que busca los servicios que tiene una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String SERVICIOS_CUENTA = 
        "SELECT AXC.ACC_ID, CC.CON_DESCRIPTION " + 
        "FROM   ACC_X_CONCEPT AXC " + 
        "   INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = AXC.CON_ID) " + 
        "   INNER JOIN CAT_CONCEPTS_GROUPS CCG ON (CCG.CONG_ID = CC.CONG_ID) " + 
        "WHERE ACC_ID = ? " + "ORDER BY CCG.CONG_PRESENTATION_ORDER";

    /**
     * Función que busca los servicios que tiene una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada 
     * @return              regresa lista con los servicios
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getServiciosCuenta(long cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        for (Iterator it = 
             DataAccessObject.select(SERVICIOS_CUENTA, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            ComboBean cbTmp = 
                new ComboBean(String.valueOf(((Double)hmTmp.get("ACC_ID")).longValue()), 
                              (String)hmTmp.get("CON_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    /**
     * Función que busca los servicios que tiene una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @return              Regresa cadena concatenada con los servicios separadas con comas 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static String getServiciosCuentaString(long cuenta) throws SQLException {
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        for (Iterator it = 
             DataAccessObject.select(SERVICIOS_CUENTA, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            sRet += (String)hmTmp.get("CON_DESCRIPTION");
            if (it.hasNext())
                sRet += ", ";
        }
        return sRet;
    }

    /**
     * Query que busca las inspecciones realizadas a una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String INSPECTION_ACCOUNTS = 
        "SELECT I.INS_ID, I.ACC_ID, I.INS_STATUS, I.FOL_ID, I.ANM_ID, CA.ANM_DESCRIPTION, T.RTE_ID, " + 
        "       T.RTE_DESCRIPTION, I.INS_ADULTS, I.INS_CHILDREN, I.INS_LECTURE_METER, I.INS_EXECUTION_DATE, " + 
        "       I.INS_SUGGESTED_AVERAGE, I.INS_INSPECTOR, R.RES_DESCRIPTION, R.RES_ID, I.INS_COMMENTS, U.USER_ID, " + 
        "       U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS INSPECTOR_NAME " + 
        "FROM INSPECTIONS I " + 
        "   LEFT JOIN ACCOUNTS A ON (I.ACC_ID = A.ACC_ID) " + 
        "   LEFT JOIN FOLIOS F ON (I.FOL_ID = F.FOL_ID) " + 
        "   LEFT JOIN CAT_RESULTS R ON (I.RES_ID = R.RES_ID AND I.MOD_ID = R.MOD_ID) " + 
        "   LEFT JOIN CAT_INDUSTRIES CI ON ( A.IND_ID = CI.IND_ID AND A.RTE_ID = CI.RTE_ID ) " + 
        "   LEFT JOIN CAT_RATES T ON (A.RTE_ID = T.RTE_ID) " + 
        "   INNER JOIN CAT_ANOMALIES CA ON (I.ANM_ID = CA.ANM_ID) " + 
        "   LEFT JOIN CAT_USERS U ON (TO_CHAR (I.INS_INSPECTOR) = U.USER_ID) " + 
        " WHERE A.ACC_ID = ? " + " ORDER BY I.INS_ID DESC";

    /**
     *  Función que busca las inspecciones realizadas a una cuenta 
     *  
     *  @autor : Miguel Aguilar
     *
     * @param cuenta        Num de cuenta a ser consultada
     * @return              regresa lista con los detalles de las inspecciones realizadas a la cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getInspectionsAccount(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cuenta);
        for (Iterator it = 
             DataAccessObject.select(INSPECTION_ACCOUNTS, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            InspectionsVO voTmp = 
                (InspectionsVO)InspectionsVO.buildFromDO((HashMap)it.next());
            voTmp.setLinkDetalle();
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que busca todas las emergencias
     * 
     * @autor : Ricardo Mata
     */
    private static final String SQL_EMERGENCIAS = 
      "SELECT E.ACC_ID, E.EMR_ID, E.EMR_CALLER, E.EMR_ADDRESS,E.EMR_DATE, E.EMR_HOUR, E.EMR_PHONE, " + 
      "(SELECT LC_DESCRIPTION FROM CAT_LEAK_CLASS WHERE LC_ID = E.LC_ID) AS CLASE, " + 
      "(SELECT PT_DESCRIPTION FROM CAT_PHONE_TYPE WHERE PT_ID = E.PT_ID) AS TEL, " + 
      "(SELECT LO_DESCRIPTION FROM CAT_LEAK_ORIGIN WHERE LO_ID = E.LO_ID) AS ORIGEN, " + 
      "(SELECT NT_DESCRIPTION FROM CAT_NOTIFICATION_TYPE WHERE NT_ID = E.NT_ID) AS NOTIFICACION, " + 
      "T.TCHN_ID, T.USER_ID, CU.USER_ID, CU.NAME||' '||CU.LASTNAME1||' '||CU.LASTNAME2 AS TECNICO, " + 
      "E.EMR_TRUTH, E.EMR_STATUS FROM EMERGENCIES E  " + 
      "INNER JOIN TECHNICIANS T ON(T.TCHN_ID = E.TCHN_ID) " + 
      "INNER JOIN CAT_USERS CU ON ( CU.USER_ID = T.USER_ID) " + 
      "WHERE E.ACC_ID = ? ORDER BY E.EMR_ID DESC  ";

    public static List getEmergenciesAccount(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cuenta);
        for (Iterator it = 
             DataAccessObject.select(SQL_EMERGENCIAS, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            EmergenciesVO voTmp = 
                (EmergenciesVO)EmergenciesVO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);
        }
        return lRet;
    }
    
    
    private static final String SQL_ORDEN = 
    "                SELECT  WO.WO_ID,\n" + 
    "                        ACC_ID,\n" + 
    "                        DECODE(WO.WO_ORIGIN,0,'CORTE','RECONEXION') TIPO_ORDEN,\n" + 
    "                        WO.PRINTING_DATE, \n" + 
    "                        WO.WO_APPLICANT, \n" + 
    "                        WO.WO_COMMENTS, \n" + 
    "                        WO.WO_STATUS  \n" + 
    "                   FROM WORK_ORDER WO \n" + 
    "                  WHERE 1=1   \n" + 
    "                        AND WO.ACC_ID =? ";
    
    
    public static List getOrdenesAccount(long cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        for (Iterator it = 
             DataAccessObject.select(SQL_ORDEN, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            WorkOrderVO voTmp = 
                (WorkOrderVO)WorkOrderVO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);
        }
        return lRet;
    }
    
    private static boolean isNumeric(String cadena) {
        try {
            Integer.parseInt(cadena);
            return true;
        } catch (NumberFormatException nfe) {
            return false;
        }
    }
    
    public static Object getColores()throws  SCAException {
       
        ComplaintsVO voTmp = new ComplaintsVO();
    try{
    
        List lTmp = QuejasMngr.getGenerarSegMonLlamada(null);
        List lRangosColores = new ArrayList();
        String sVal1 = "";
        String sVal2 = "";
        for(int i = 0; i < lTmp.size(); i++ ){
            HashMap map = new HashMap();
            map = (HashMap)lTmp.get(i);
            if(map.get("NAME").equals(Constants.SEG_MON_LLAMADA1))
                sVal1 = map.get("VALUE").toString();
            if(map.get("NAME").equals(Constants.SEG_MON_LLAMADA2))
                sVal2 = map.get("VALUE").toString();
        }
        if(sVal1!=null && !"".equals(sVal1) && sVal2!=null && !"".equals(sVal2)){
           if(isNumeric(sVal1) == true && isNumeric(sVal2) == true){
               if(Long.parseLong(sVal1)>=Long.parseLong(sVal2) || (Long.parseLong(sVal1)<= 0 || Long.parseLong(sVal2) <= 0)){
                   lRangosColores = Constants.getSeguimientoSolicitud();
               }
               else{
                 lRangosColores = QuejasMngr.getSeguimientoSolicitudGeneralParameters(sVal1,sVal2);
               }
           }
           else{
                lRangosColores =Constants.getSeguimientoSolicitud();
           }
        }
        else{
           lRangosColores = Constants.getSeguimientoSolicitud();
        }
        ///
        ComboBean cb1 = (ComboBean)lRangosColores.get(1);
        ComboBean cb2 = (ComboBean)lRangosColores.get(2);
        ComboBean cb3 = (ComboBean)lRangosColores.get(3);
       
        
        voTmp.setLimSupV(Long.parseLong(cb1.getKey().split("_")[2]));
        voTmp.setLimInfA(voTmp.getLimSupV()+1);
        voTmp.setLimSupA(Long.parseLong(cb2.getKey().split("_")[2]));
        voTmp.setLimInfR(Long.parseLong(cb3.getKey().split("_")[1]));
          
        }catch(SQLException e){
            throw new SCAException(e);
        }  
        return voTmp;
    }
    
    private static final String SQL_QUEJAS = 
        "SELECT C.CMPLS_ID, C.ACC_ID, C.CREATED_DATETIME, C.CMPLS_CALLER, C.CMPLS_ADDRESS, C.CMPLS_LEVEL, " + 
        "C.CMPLS_DESCRIPTION, C.CMPLS_STATUS,  CLN.CLN_NAME||' '||CLN.CLN_LNAME_1||' '||CLN.CLN_LNAME_2 AS CLIENTE, " + 
        "CST.STT_EQUIV||' '||L.LOT_STREET||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) AS DOMICILIO, " + 
        " CT.CT_DESCRIPTION,  D.DEPT_NAME, TRUNC(SYSDATE-C.CREATED_DATETIME) DIAS_ANTIGUEDAD " + 
        "FROM COMPLAINTS C INNER JOIN ACCOUNTS AC ON(AC.ACC_ID = C.ACC_ID) " + 
        "INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = AC.CLN_ID) " + 
        "LEFT JOIN LOTS L ON (AC.LOT_ID = L.LOT_ID) " + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)  " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) " + 
        "INNER JOIN CAT_CALL_TYPE CT ON (CT.CT_ID = C.CT_ID) " + 
        "INNER JOIN CAT_DEPARTMENTS D ON (D.DEPT_ID = C.DEPT_ID) " + 
        "WHERE C.ACC_ID = ? " +
        "ORDER BY C.CMPLS_ID DESC ";
        

    public static List getComplaintsAccount(String Cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Cuenta);
        for (Iterator i = 
             DataAccessObject.select(SQL_QUEJAS, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            ComplaintsVO voTmp = 
                (ComplaintsVO)ComplaintsVO.buildFromDO((HashMap)i.next());
            lRet.add((voTmp));
        }
        return lRet;
    }

    /**
     * Query que busca todas las lecturas realizadas a una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String LECTURES_ACCOUNT = 
        "SELECT L.ACC_ID, L.CCAL_ID, L.LECT_CONSUMPTION,L.TOTAL_ENERGY, L.LECT_LECTURE, L.RDR_ID, " + 
        "CU.LASTNAME1 || ' ' /*|| CU.LASTNAME2*/ || ' ' || CU.NAME AS RDR_NAME, L.ANM_ID, " +
        "(select ANM_DESCRIPTION from CAT_ANOMALIES where ANM_ID = L.ANM_ID) ANM_DESCRIPTION," +
        "L.ANM_INFO_1_ID, (select ANM_INFO_DESCRIPTION from CAT_ANOMALIES_INFO where ANM_INFO_ID = L.ANM_INFO_1_ID) ANM_INFO_1," +
        "L.LECT_DATE, L.LECT_STATUS " + 
        "FROM LECTURES L " + 
        "   INNER JOIN READERS R ON (R.RDR_ID = L.RDR_ID) " + 
        "   LEFT JOIN CAT_USERS CU ON (R.USER_ID = CU.USER_ID) " + 
        "WHERE ACC_ID = ? AND L.LECT_STATUS NOT IN (?,?) ORDER BY L.CCAL_ID DESC";

    /**
     * Función que busca todas las lecturas realizadas a una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @return              regresa lista con los detalles de las inspecciones realizadas a la cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getLecturasAccount(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(Constants.POR_VALIDAR);
        lParams.add(Constants.EN_INSPECCION);
        for (Iterator it = 
             DataAccessObject.select(LECTURES_ACCOUNT, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            LecturesVO voTmp = 
                (LecturesVO)LecturesVO.buildFromDO((HashMap)it.next());
            voTmp.setComercialCal("aclara.mes_" + 
                                  voTmp.getComercialCal().substring(4, 6));
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que obtiene el siguiente valor de la secuencia de DT_REPORTS
     * 
     * @autor : Miguel Aguilar
     */
    private static final String GET_REPORT_ID = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL FROM DUAL";

    /**
     * Query que inserta dato Para Obtener el grafico de las ultimas 12 Lecturas
     * 
     * @autor : Miguel Aguilar
     */
    private static final String INSERT_FOR_GRAPHIC = 
        "INSERT INTO DT_REPORTS " + "   (DTR_ID, DTR_DESCRIPTION) " + 
        " VALUES " + "   ( ? , ?) ";

    /**
     * Query que obtiene el valor de un parámetro general
     * 
     * @autor : Miguel Aguilar
     */
    private static final String GET_REPORTS_PATH = 
        "SELECT VALUE " + "FROM GENERAL_PARAMETERS " + "WHERE NAME = ? ";


    /**
     * Función que inserta dato Para Obtener el grafico de las ultimas 12 Lecturas
     * 
     * @autor : Miguel Aguilar
     * 
     * @param user          ID de usuario que realizo la accion
     * @param cuenta        Num de cuenta a ser procesada
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static String insertForGraphic(String user, 
                                          String cuenta, String dbusr, String prefijoReporte) throws SQLException {
        List lParams = new ArrayList();
        HashMap hmRow = 
            (HashMap)DataAccessObject.select(GET_REPORT_ID, null, new ConnectorVO()).get(0);
        long iRet = ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        lParams.add(new Long(iRet));
        lParams.add("user_id=" + user + "&p_cuenta=" + cuenta);
        DataAccessObject.executeUpdate(INSERT_FOR_GRAPHIC, lParams, null, 
                                       new ConnectorVO());                                     
        lParams = new ArrayList();
        //lParams.add(Constants.REPORTS_PATH);
         lParams.add(Constants.GRAPH_EXT_USED);
        //String sParams =  (String)((HashMap)DataAccessObject.select(GET_REPORTS_PATH, lParams, null, new ConnectorVO()).get(0)).get("VALUE");
         String graph_ext_used = (String)((HashMap)DataAccessObject.select(GET_REPORTS_PATH, lParams, null, new ConnectorVO()).get(0)).get("VALUE");
        String REPORTS_LECTURES_GRAPHIC_PATH = "?" + dbusr + "&report=" + prefijoReporte + "GRAPH.rdf";
        //REPORTS_LECTURES_GRAPHIC_PATH += "&destype=FILE&desformat=HTML&desname=";
        REPORTS_LECTURES_GRAPHIC_PATH += "&destype=CACHE&desformat=HTML";
        //String sTmp = ConstantsMngr.getServiceReportsPath(null) + REPORTS_LECTURES_GRAPHIC_PATH;
         String sPath = ConstantsMngr.getServiceReportsPathInt(null);
         String sTmp = sPath + REPORTS_LECTURES_GRAPHIC_PATH;
        //sTmp += sParams;
        //sTmp += Constants.LECTURE_REPORT_NAME;
        //sTmp += cuenta + "~";
        //sTmp += String.valueOf(iRet);
        //sTmp += "~.html&p_dtr_id=";
         sTmp += "&p_dtr_id=";
         sTmp += String.valueOf(iRet);
        //HTTPReader.executePage(sTmp);
         sTmp = sTmp.replaceAll("'","");
         log.debug("<<<<<< Pagina : " + sTmp);
         String sFileRet = HTTPReader.readPage(sTmp);
         log.debug("<<<<<< Pagina : " + sFileRet);
       /* File fTmp = new File(sParams);
        String[] aDir = fTmp.list();
        String[] aDirTmp = new String[aDir.length];
        int cont = 0;
        for (int i = 0; i < aDir.length; i++) {
            String sfile = aDir[i];
            if (sfile.startsWith(Constants.LECTURE_REPORT_NAME + cuenta) && 
                (sfile.endsWith("jpg") || sfile.endsWith("gif"))) {
                aDirTmp[cont] = sfile;
                log.debug("Nombre Archivo " + cont + " : " + sfile);
                cont++;
            }
        }
       
        String sFileRet = "";
        if (cont > 0) {
            File fAnt = new File(sParams + aDirTmp[0]);
            if (cont > 1) {
                for (int i = 1; i < cont; i++) {
                    File fAct = new File(sParams + aDirTmp[i]);
                    if (fAct.compareTo(fAnt) > 0)
                        fAnt = fAct;
                }
            }
            sFileRet = fAnt.getName();
        }
        
        log.debug("<<<<<< NOMBRE DE IMAGEN : " + sFileRet);
        }
        catch(Exception e){
        sFileRet ="";
        log.error("Error al obtener la imagen de consumos",e);
        }*/
        try{
            sFileRet = sFileRet.substring(sFileRet.indexOf("<base href=\"") + "<base href=\"".length(),sFileRet.indexOf(".htm\">"))+"0." + graph_ext_used; 
            sFileRet= ConstantsMngr.getServiceReportsPath(null) +sFileRet.substring(sFileRet.indexOf("/getfile"));
            log.debug("<<<<<< NOMBRE DE IMAGEN : " + sFileRet);
        } catch (Exception e) {
            sFileRet="";
            log.error("Error al obtener la imagen de consumos",e);
        }
       
        return sFileRet;
    }

    /**
     * Query que busca los trabajos de micromediciones realizados a una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String MICRO_MED_ACCOUNT = 
        "SELECT MM.ACC_ID, MM.MIC_ID, MM.MIC_EXECUTION_DATE, MM.JOB_ID, CJM.JOB_DESCRIPTION, " + 
        "       MM.MIC_LECTURE_METER_INS, MM.MIC_CAPTURE_DATE, MM.RES_ID, CR.RES_DESCRIPTION " + 
        "FROM MICRO_MED MM " + 
        "   INNER JOIN CAT_JOBS_MICRO CJM ON (CJM.JOB_ID = MM.JOB_ID) " + 
        "   LEFT JOIN CAT_RESULTS CR ON (CR.RES_ID = MM.RES_ID AND CR.MOD_ID = MM.MOD_ID) " + 
        "WHERE ACC_ID = ? " + "ORDER BY MM.MIC_ID DESC ";

    /**
     * Función que busca los trabajos de micromediciones realizados a una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @return              regresa lista con los detalles de las inspecciones realizadas a la cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getMicroMedAccount(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cuenta);
        for (Iterator it = 
             DataAccessObject.select(MICRO_MED_ACCOUNT, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            MicromedicionVO voTmp = 
                (MicromedicionVO)MicromedicionVO.buildFromDO((HashMap)it.next());
            if (voTmp.getLectureMeterIns() == 0)
                voTmp.setLectureMeterIns(-1);
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que busca los pagos realizados a una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String PAYMENTS_ACCOUNTS =
        /* "SELECT   PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, " +
        "         PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, FOL_ID, PAYMENT_STATUS, " +
        "         STORE_ID, STORE_DESCRIPTION, PAYMENT_TYPE, BANK_ID, VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, MONTHS_PAID, PAYLOC_DESCRIPTION, USUARIO_NAME, " +
        "         SUM (CONSUMPTION) AS CONSUMPTION " +
        "    FROM (SELECT   A.PAYMENT_ID, A.ACC_ID, A.USER_ID, A.PAYMENT_LOC_ID, A.PAYMENT_DATE, " +
        "                   A.PAYMENT_AMOUNT, A.PAYMENT_AMOUNT_APPLIED, A.FOL_ID, A.PAYMENT_STATUS, " +
        "                   A.STORE_ID, PS.STORE_DESCRIPTION, A.PAYMENT_TYPE, A.BANK_ID, " +
        "                   A.VOUCHER_NUMBER, A.CHECK_ACCOUNT_NUMBER, B.MONTHS_PAID, " +
        "                   DECODE(A.STORE_ID,?,PL.PAYMENT_LOC_DESCRIPTION,PS.STORE_DESCRIPTION) AS PAYLOC_DESCRIPTION, " +
        "                      U.LASTNAME1 " + "                   || ' ' " +
        "                   || U.LASTNAME2 " + "                   || ' ' " +
        "                   || U.NAME AS USUARIO_NAME, " + "                   C.CONSUMPTION " +
        "              FROM PAYMENTS A INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID = " +
        "                                                                        A.PAYMENT_LOC_ID " +
        "                                                                    ) " +
        "                   INNER JOIN PAYMENT_DETAILS PD ON (A.PAYMENT_ID = " +
        "                                                                 PD.PAYMENT_ID " +
        "                                                    ) " +
        "                   INNER JOIN CAT_USERS U ON (U.USER_ID = A.USER_ID) " +
        "                   INNER JOIN CAT_PAYMENT_STORES PS ON (A.STORE_ID = PS.STORE_ID) " +
        "                   INNER JOIN (SELECT   PD.PAYMENT_ID, " +
        "                                        COUNT " +
        "                                           (DISTINCT (M.MOV_APPLY_PERIOD) " +
        "                                           ) MONTHS_PAID " +
        "                                   FROM PAYMENT_DETAILS PD INNER JOIN MOVEMENTS M ON (PD.MOV_ID = " +
        "                                                                                         M.MOV_ID " +
        "                                                                                     ) " +
        "                	WHERE M.ACC_ID = ? " +
        "                               GROUP BY PD.PAYMENT_ID) B ON (A.PAYMENT_ID = " +
        "                                                                  B.PAYMENT_ID " +
        "                                                            ) " +
        "                   LEFT JOIN (SELECT   PD.PAYMENT_ID, " +
        "                                       M.MOV_QUANTITY AS CONSUMPTION " +
        "                                  FROM PAYMENT_DETAILS PD INNER JOIN MOVEMENTS M ON (PD.MOV_ID = " +
        "                                                                                        M.MOV_ID " +
        "                                                                                    ) " +
        "                	WHERE M.ACC_ID = ? AND M.CON_ID = ? " +
        "                              GROUP BY PD.PAYMENT_ID, M.MOV_QUANTITY) C ON (A.PAYMENT_ID = " +
        "                                                                               C.PAYMENT_ID " +
        "                                                                           ) " +
        "             WHERE 1 = 1  AND A.ACC_ID = ? " +
        "          GROUP BY A.PAYMENT_ID, A.ACC_ID,  A.USER_ID,  A.PAYMENT_LOC_ID, A.PAYMENT_DATE, " +
        "                   A.PAYMENT_AMOUNT, A.PAYMENT_AMOUNT_APPLIED, A.FOL_ID, A.PAYMENT_STATUS, " +
        "                   A.STORE_ID, PS.STORE_DESCRIPTION, A.PAYMENT_TYPE, A.BANK_ID, A.VOUCHER_NUMBER, " +
        "                   A.CHECK_ACCOUNT_NUMBER, B.MONTHS_PAID, PL.PAYMENT_LOC_DESCRIPTION, C.CONSUMPTION, " +
        "                   U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME) " +
        "GROUP BY PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, " +
        "         FOL_ID, PAYMENT_STATUS, STORE_ID, STORE_DESCRIPTION, PAYMENT_TYPE, BANK_ID, VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, MONTHS_PAID, PAYLOC_DESCRIPTION, USUARIO_NAME " +
        "ORDER BY PAYMENT_ID DESC";*/

        "SELECT PAYMENT_MASTER_ID, PAYMENT_ID, ACC_ID, USER_ID, CDSK_ID, PAYMENT_LOC_ID, " + 
        "       PAYMENT_DATE, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, FOL_ID, PAYMENT_STATUS,   " + 
        "       STORE_ID, STORE_DESCRIPTION, PAYMENT_TYPE, BANK_ID, VOUCHER_NUMBER,  " + 
        "       CHECK_ACCOUNT_NUMBER, MONTHS_PAID, PAYLOC_DESCRIPTION, USUARIO_NAME,   " + 
        "       SUM (CONSUMPTION) AS CONSUMPTION,MOV_APPLY_PERIOD   " + 
        "  FROM ( " + 
        "            SELECT PM.PAYMENT_MASTER_ID, A.PAYMENT_ID, A.ACC_ID, A.USER_ID, HT.CDSK_ID, A.PAYMENT_LOC_ID, A.PAYMENT_DATE,    " + 
        "                   A.PAYMENT_AMOUNT, A.PAYMENT_AMOUNT_APPLIED, A.FOL_ID, A.PAYMENT_STATUS,   " + 
        "                   A.STORE_ID, PS.STORE_DESCRIPTION, A.PAYMENT_TYPE, A.BANK_ID,    " + 
        "                   A.VOUCHER_NUMBER, A.CHECK_ACCOUNT_NUMBER, B.MONTHS_PAID,    " + 
        "                   DECODE(A.STORE_ID,?,PL.PAYMENT_LOC_DESCRIPTION,PS.STORE_DESCRIPTION) AS PAYLOC_DESCRIPTION,    " + 
        "                   U.LASTNAME1||' '|| U.LASTNAME2||' '||U.NAME AS USUARIO_NAME, C.CONSUMPTION,   " + 
        "                   (                       " + 
        "                        SELECT MAX(M.MOV_APPLY_PERIOD)    " + 
        "                          FROM PAYMENT_DETAILS PD   " + 
        "                    INNER JOIN MOVEMENTS M ON (PD.MOV_ID = M.MOV_ID)    " + 
        "                         WHERE M.ACC_ID = A.ACC_ID AND PD.PAYMENT_ID = A.PAYMENT_ID    " + 
        "                   ) MOV_APPLY_PERIOD   " + 
        "              FROM PAYMENTS A  " + 
        "        INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID =  A.PAYMENT_LOC_ID)    " + 
        "        INNER JOIN PAYMENT_DETAILS PD ON (A.PAYMENT_ID = PD.PAYMENT_ID) " + 
        "        INNER JOIN PAYMENT_MASTER PM ON (A.PAYMENT_ID = PM.PAYMENT_ID)  " + 
        "        LEFT JOIN HIS_TICKET HT ON (PM.PAYMENT_MASTER_ID = HT.PAYMENT_MASTER_ID)   " + 
        "        INNER JOIN CAT_USERS U ON (U.USER_ID = A.USER_ID)    " + 
        "        INNER JOIN CAT_PAYMENT_STORES PS ON (A.STORE_ID = PS.STORE_ID)    " + 
        "        INNER JOIN ( " + 
        "                        SELECT PD.PAYMENT_ID, COUNT(DISTINCT (M.MOV_APPLY_PERIOD)) MONTHS_PAID    " + 
        "                          FROM PAYMENT_DETAILS PD  " + 
        "                    INNER JOIN MOVEMENTS M ON (PD.MOV_ID = M.MOV_ID)    " + 
        "                         WHERE M.ACC_ID = ?    " + 
        "                      GROUP BY PD.PAYMENT_ID " + 
        "                   ) B ON (A.PAYMENT_ID = B.PAYMENT_ID)    " + 
        "        LEFT JOIN ( " + 
        "                        SELECT PD.PAYMENT_ID, M.MOV_QUANTITY AS CONSUMPTION    " + 
        "                          FROM PAYMENT_DETAILS PD  " + 
        "                    INNER JOIN MOVEMENTS M ON (PD.MOV_ID = M.MOV_ID)    " + 
        "                         WHERE M.ACC_ID = ?  " + 
        "                           AND ( " + 
        "                                    SELECT con_type  " + 
        "                                      FROM CAT_CONCEPTS  " + 
        "                                     WHERE CON_ID = M.CON_ID " + 
        "                               ) = ? " + 
        "                      GROUP BY PD.PAYMENT_ID, M.MOV_QUANTITY " + 
        "                  ) C ON (A.PAYMENT_ID = C.PAYMENT_ID)    " + 
        "            WHERE 1 = 1   " + 
        "              AND A.ACC_ID = ?   " + 
        "              AND A.PAYMENT_STATUS <> ?  " + 
        "         GROUP BY PM.PAYMENT_MASTER_ID, A.PAYMENT_ID, A.ACC_ID,  A.USER_ID, HT.CDSK_ID, A.PAYMENT_LOC_ID, A.PAYMENT_DATE,    " + 
        "                  A.PAYMENT_AMOUNT, A.PAYMENT_AMOUNT_APPLIED, A.FOL_ID, A.PAYMENT_STATUS,    " + 
        "                  A.STORE_ID, PS.STORE_DESCRIPTION, A.PAYMENT_TYPE, A.BANK_ID, A.VOUCHER_NUMBER,    " + 
        "                  A.CHECK_ACCOUNT_NUMBER, B.MONTHS_PAID, PL.PAYMENT_LOC_DESCRIPTION, C.CONSUMPTION,   " + 
        "                  U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME " + 
        "     )    " + 
        "GROUP BY PAYMENT_MASTER_ID, PAYMENT_ID, ACC_ID, USER_ID, CDSK_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT,  " + 
        "         PAYMENT_AMOUNT_APPLIED, FOL_ID, PAYMENT_STATUS, STORE_ID, STORE_DESCRIPTION, PAYMENT_TYPE, BANK_ID,  " + 
        "         VOUCHER_NUMBER, CHECK_ACCOUNT_NUMBER, MONTHS_PAID, PAYLOC_DESCRIPTION, USUARIO_NAME,MOV_APPLY_PERIOD   " + 
        "ORDER BY PAYMENT_ID DESC";

    /**
     * Función que busca los pagos realizados a una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @return              regresa lista con los detalles de las inspecciones realizadas a la cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getPaymentsAccount(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STORE_EMPRESA));
        lParams.add(cuenta);
        lParams.add(cuenta);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(cuenta);
        lParams.add(Constants.CANCELADO);
        String periodo = "";
        for (Iterator it = 
             DataAccessObject.select(PAYMENTS_ACCOUNTS, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            PaysVO voTmp = (PaysVO)PaysVO.buildFromDO((HashMap)it.next());
            voTmp.setLinkAclaracion();
            ////
            periodo = (voTmp.getMovApplyPeriod());
            voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
            ///
            if (voTmp.getPayDateString().equals(dNow == null ? 
                                                Constants.CAD_VACIO : 
                                                Constants.DATE_FORMAT.format(dNow)))
                voTmp.setPaidToday("TRUE");
            lRet.add(voTmp);
        }
        return lRet;
    }


    /////////////////////////////////
    private static final String PAYMENTS_ACCOUNTS_FOLIOS = 
        "SELECT  TO_NUMBER(?) ACC_ID, P.PAYMENT_ID, PM.PAYMENT_MASTER_ID, HT.CDSK_ID, P.USER_ID, P.PAYMENT_LOC_ID, P.PAYMENT_DATE, " + 
        "        P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED, P.FOL_ID, P.PAYMENT_STATUS, " + 
        "        P.STORE_ID, P.PAYMENT_TYPE, P.BANK_ID, P.VOUCHER_NUMBER,   \n" + 
        "        P.CHECK_ACCOUNT_NUMBER, PS.STORE_DESCRIPTION PAYMENT_LOC_DESCRIPTION, " + 
        "        (CU.LASTNAME1||' '||CU.LASTNAME2||' '||CU.NAME ) AS USUARIO_NAME " + 
        "FROM PAYMENTS P  " +
        "INNER JOIN CAT_PAYMENT_STORES PS ON (P.STORE_ID = PS.STORE_ID) " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID= P.PAYMENT_LOC_ID) " + 
        "INNER JOIN CAT_USERS CU ON (CU.USER_ID = P.USER_ID) " + 
        "INNER JOIN PAYMENT_MASTER PM ON (P.PAYMENT_ID = PM.PAYMENT_ID) " + 
        "LEFT JOIN HIS_TICKET HT ON (PM.PAYMENT_MASTER_ID = HT.PAYMENT_MASTER_ID) " + 
        "WHERE 1=1 " + 
        "AND p.FOL_ID IN (SELECT FOL_ID FROM REQUESTS WHERE ACC_ID = ?) " + 
        "AND P.PAYMENT_STATUS <> ? " + 
        "ORDER BY PAYMENT_ID DESC";

    public static List getPaymentsFoliosAccount(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(cuenta);
        lParams.add(Constants.CANCELADO);
        for (Iterator it = 
             DataAccessObject.select(PAYMENTS_ACCOUNTS_FOLIOS, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            PaysVO voTmp = (PaysVO)PaysVO.buildFromDO((HashMap)it.next());
            voTmp.setLinkAclaracion();
            if (voTmp.getPayDateString().equals(dNow == null ? 
                                                Constants.CAD_VACIO : 
                                                Constants.DATE_FORMAT.format(dNow)))
                voTmp.setPaidToday("TRUE");
            lRet.add(voTmp);
        }
        return lRet;
    }


    /////////////////////////////////

    private static final String DISCOUNTS_ACCOUNTS = 
        "SELECT  HD.HDISC_ID,HD.ACC_ID,HD.CREATED_DATETIME,HD.CREATED_USER,(CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS USUARIO_NAME, " + 
        "        HD.HDISC_PERCENT,HD.HDISC_AMOUNT,HD.HDISC_STATUS,HD.PAYMENT_LOC_ID, PL.PAYMENT_LOC_DESCRIPTION, " + 
        "        NVL(SD.SALDO,'CANCELADO') PAYMETN_DISCOUNT_STATUS,substr (HD.HDISC_COMMENTS, 0, 60)||case WHEN LENGTH(HD.HDISC_COMMENTS) > 60 THEN '...' ELSE '' END HDISC_COMMENTS " + 
        "FROM HIS_DISCOUNTS HD   " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (HD.PAYMENT_LOC_ID = PL.PAYMENT_LOC_ID)   " + 
        "INNER JOIN CAT_PLEA_DISCOUNTS CPD ON (HD.PDISC_ID = CPD.PDISC_ID)   " + 
        "INNER JOIN CAT_USERS CU ON (HD.CREATED_USER = CU.USER_ID)   " + 
        "LEFT JOIN (SELECT HDISC_ID, DECODE(NUM_MOVS,MOVS_POR_PAGAR,'SIN PAGO', DECODE(MOVS_POR_PAGAR,0,'PAGADO','PAGADO PARCIALMENTE')  ) SALDO " + 
        "            FROM( " + 
        "            SELECT  M.ACC_ID, M.HDISC_ID, COUNT(M.HDISC_ID) NUM_MOVS, SUM(DECODE(M.MOVS_ID,?,1,0)) MOVS_POR_PAGAR " + 
        "                FROM MOVEMENTS M   " + 
        "                WHERE 1=1  AND M.HDISC_ID IS NOT NULL  " + 
        "                AND M.ACC_ID = ? " + 
        "                GROUP BY M.ACC_ID, M.HDISC_ID " + 
        "            )) SD ON( SD.HDISC_ID = HD.HDISC_ID) " + 
        "WHERE HD.ACC_ID = ? ORDER BY CREATED_DATETIME DESC";

    /** Función encargada obtener los descuentos asociados a una cuenta
     * @param cuenta es la cuenta sobre la que se obtienen los datos
     * @return regresa una lista con la informacion requerida
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getDiscountsAccounts(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new String(cuenta));
        lParams.add(new String(cuenta));
        List lTmp = 
            DataAccessObject.select(DISCOUNTS_ACCOUNTS, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisDiscountsVO voTmp = 
                    (HisDiscountsVO)HisDiscountsVO.buildFromDO((HashMap)i.next());
                if (!Constants.STATUS_DESCUENTO_CANCELADO.equals(voTmp.getHdiscStatus()))
                    voTmp.setLinkAclaracion();
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }
    private static final String RETENTIONS_ACCOUNTS = 
        "SELECT PL.PAYMENT_LOC_DESCRIPTION,HR.HIS_RETN_MOTIVE,HR.ACC_ID,HR.CREATED_DATETIME,HR.CREATED_USER,(CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS USUARIO_NAME,HIS_RETN_STATUS " + 
        "FROM HIS_RETENTION HR " + 
        "INNER JOIN CAT_USERS CU ON (HR.CREATED_USER = CU.USER_ID) " + 
        "INNER JOIN RETENTION  R ON (HR.ACC_ID = R.ACC_ID) " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (HR.PAYMENT_LOC_ID = PL.PAYMENT_LOC_ID) " + 
        "WHERE HR.ACC_ID = ? order by created_datetime desc ";

    /** Función encargada obtener las retenciones asociados a una cuenta
     * @param cuenta es la cuenta sobre la que se obtienen los datos
     * @return regresa una lista con la informacion requerida
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getRetentionsAccounts(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(cuenta));
        List lTmp = 
            DataAccessObject.select(RETENTIONS_ACCOUNTS, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisRetentionVO voTmp = 
                    (HisRetentionVO)HisRetentionVO.buildFromDO((HashMap)i.next());
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }


    ////////////////////////////////////

    /**Funcion encargada de obtener los detalles de un descuento solicitado
     */
    private static final String DISCOUNTS_DETAILS_FOLIO = 
        "SELECT M.MOV_APPLY_PERIOD,M.CON_ID,CC.CON_ID,CC.CON_DESCRIPTION,M.MOV_AMOUNT_DISCOUNT FROM MOVEMENTS M " + 
        "INNER JOIN CAT_CONCEPTS CC ON (M.CON_ID = CC.CON_ID) " + 
        "WHERE M.HDISC_ID = ? AND M.FOL_ID = ? order by m.mov_apply_period ";

    public static List getDiscountsDetailsFolio(String hDiscId, 
                                                String folio) throws SQLException {
        String periodo = "";
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(hDiscId));
        lParams.add(new String(folio));
        List lTmp = 
            DataAccessObject.select(DISCOUNTS_DETAILS_FOLIO, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisDiscountsVO voTmp = 
                    (HisDiscountsVO)HisDiscountsVO.buildFromDO((HashMap)i.next());
                periodo = voTmp.getMovApplyPeriod();
                voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }


    private static final String DISCOUNTS_FOLIO = 
        "SELECT HD.HDISC_ID,HD.FOL_ID,HD.CREATED_DATETIME,HD.CREATED_USER,(CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS USUARIO_NAME,HD.HDISC_PERCENT,HD.HDISC_AMOUNT,HD.HDISC_STATUS,HD.PAYMENT_LOC_ID,    " + 
        "        PL.PAYMENT_LOC_DESCRIPTION,NVL(SD.SALDO,'CANCELADO') PAYMETN_DISCOUNT_STATUS  FROM HIS_DISCOUNTS HD    " + 
        "        INNER JOIN PAYMENT_LOCALIZATION PL ON (HD.PAYMENT_LOC_ID = PL.PAYMENT_LOC_ID)    " + 
        "        INNER JOIN CAT_PLEA_DISCOUNTS CPD ON (HD.PDISC_ID = CPD.PDISC_ID)    " + 
        "        INNER JOIN CAT_USERS CU ON (HD.CREATED_USER = CU.USER_ID)    " + 
        "        LEFT JOIN (SELECT HDISC_ID, DECODE(NUM_MOVS,MOVS_POR_PAGAR,'SIN PAGO', DECODE(MOVS_POR_PAGAR,0,'PAGADO','PAGADO PARCIALMENTE')  ) SALDO  " + 
        "            FROM(  " + 
        "            SELECT  M.ACC_ID, M.HDISC_ID, COUNT(M.HDISC_ID) NUM_MOVS, SUM(DECODE(M.MOVS_ID,?,1,0)) MOVS_POR_PAGAR  " + 
        "                FROM MOVEMENTS M    " + 
        "                WHERE 1=1  AND M.HDISC_ID IS NOT NULL   " + 
        "                AND M.FOL_ID = ?  " + 
        "                GROUP BY M.ACC_ID, M.HDISC_ID  " + 
        "            )) SD ON( SD.HDISC_ID = HD.HDISC_ID)  " + 
        "        WHERE HD.FOL_ID = ? ORDER BY CREATED_DATETIME DESC";

    /** Función encargada obtener los descuentos asociados a una cuenta
     * @param folio es el folio sobre la que se obtienen los datos
     * @return regresa una lista con la informacion requerida
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getDiscountsFolio(String folio) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new String(folio));
        lParams.add(new String(folio));
        List lTmp = 
            DataAccessObject.select(DISCOUNTS_FOLIO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisDiscountsVO voTmp = 
                    (HisDiscountsVO)HisDiscountsVO.buildFromDO((HashMap)i.next());
                if (!Constants.STATUS_DESCUENTO_CANCELADO.equals(voTmp.getHdiscStatus()))
                    voTmp.setLinkAclaracionFolio();
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }


    private static final String FEASIBILITIES_FOLIOS =
        /*"SELECT FH.CREATED_DATETIME,FH.CREATED_USER,FH.FEA_ID,FH.FHD_DOWNPAYMENT,FH.FHD_TOTAL_AMOUNT,M.MOV_PRICE,M.MOV_DESCRIPTION,M.MOV_APPLY_PERIOD,M.MOVS_ID  " +
        "FROM MOVEMENTS M " +
        "INNER JOIN FEASIBILITIES_HEADER FH ON (M.FOL_ID = FH.FOL_ID) WHERE M.FOL_ID = ?"; // AND M.CON_ID = ? ";*/
        "SELECT FH.CREATED_DATETIME,FH.CREATED_USER,FH.FEA_ID,FH.FHD_DOWNPAYMENT,FH.FHD_TOTAL_AMOUNT,M.MOV_DESCRIPTION, " + 
        "M.MOV_DATE,M.MOV_APPLY_PERIOD,M.MOVS_ID,(CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS USUARIO_NAME, " + 
        "M.MOV_PRICE, " + "M.MOV_AMOUNT_DISCOUNT, " + "M.MOV_SUBTOTAL, " + 
        "NVL(MOV_AMOUNT_TAX1,0) + NVL(MOV_AMOUNT_TAX2,0) + NVL(MOV_AMOUNT_TAX3,0) AS TAXES, " + 
        "M.MOV_TOTAL,(SELECT MAX(PAYMENT_DET_DATE) FROM PAYMENT_DETAILS PD WHERE PD.MOV_ID = M.MOV_ID) AS PAYMENT_DET_DATE, " + 
        "CMS.MOVS_DESCRIPTION " + "FROM MOVEMENTS M " + 
        "INNER JOIN FEASIBILITIES_HEADER FH ON (M.FOL_ID = FH.FOL_ID) " + 
        "INNER JOIN CAT_USERS CU ON (M.CREATED_USER = CU.USER_ID) " + 
        "INNER JOIN CAT_MOV_STATUS CMS ON (M.MOVS_ID = CMS.MOVS_ID) " + 
        "WHERE M.FOL_ID = ? ORDER BY M.MOV_DATE,M.MOV_ID ";

    /** Función encargada obtener los descuentos asociados a una cuenta
     * @param folio es el folio sobre la que se obtienen los datos
     * @return regresa una lista con la informacion requerida
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getFeasibilitiesFolios(String folio, 
                                              List lFeasibilitiesHeader) throws SQLException {
        Date dNow = new Date();
        String periodoActual = 
            Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
        String periodo = "";
        String usuario = "";
        long current = Long.parseLong(periodoActual);
        long applyPeriod = 0;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(folio));
        //lParams.add(new Long(Constants.CONG_FACTIBILIDADES));
        List lTmp = 
            DataAccessObject.select(FEASIBILITIES_FOLIOS, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                MovementsVO voTmp = 
                    (MovementsVO)MovementsVO.buildFromDO((HashMap)i.next());
                if (voTmp.getMovDescription()!= null && voTmp.getMovDescription().startsWith("INTERES"))
                    voTmp.setIsInterest(1); //true
                else
                    voTmp.setIsInterest(0); //false

                if (voTmp.getMovDescription() != null && !voTmp.getMovDescription().startsWith("0/")) {
                    periodo = voTmp.getMovApplyPeriod();
                    applyPeriod = Long.parseLong(voTmp.getMovApplyPeriod());
                    voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
                    if (current > applyPeriod && 
                        (voTmp.getMovsId() == Constants.STATUS_SALDO_PENDIENTE || 
                         voTmp.getMovsId() == 
                         Constants.STATUS_PAGADO_PARCIALMENTE))
                        voTmp.setParcialidadPendiente(0);
                    else
                        voTmp.setParcialidadPendiente(1);
                    //usuario = voTmp.getCreatedUser();
                    //voTmp.setUsuarioName(getUsuarioFactibilidad(usuario));
                    lRet.add(voTmp);
                } else {
                    periodo = voTmp.getMovApplyPeriod();
                    applyPeriod = Long.parseLong(voTmp.getMovApplyPeriod());
                    voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
                    if (current > applyPeriod && 
                        (voTmp.getMovsId() == Constants.STATUS_SALDO_PENDIENTE || 
                         voTmp.getMovsId() == 
                         Constants.STATUS_PAGADO_PARCIALMENTE))
                        voTmp.setParcialidadPendiente(0);
                    else
                        voTmp.setParcialidadPendiente(1);
                    usuario = voTmp.getCreatedUser();
                    voTmp.setUsuarioName(getUsuarioFactibilidad(usuario));
                    lFeasibilitiesHeader.add(voTmp);
                    lRet.add(voTmp);
                }
            }

            return lRet;
        } else
            return null;
    }

    private static final String USUARIO_NAME = 
        "SELECT (CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS USUARIO_NAME " + 
        "FROM MOVEMENTS M " + 
        "INNER JOIN CAT_USERS CU ON (M.CREATED_USER = CU.USER_ID) " + 
        "WHERE M.CREATED_USER = ? ";

    /**Funcion encargada de obtener el usuario que realizo la factibilidad
     * @param createdUser es la variable de la cual se obtiene el usuario
     * @return regresa un String con el nombre del usuario
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static String getUsuarioFactibilidad(String createdUser) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(createdUser));
        List lTmp = 
            DataAccessObject.select(USUARIO_NAME, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("USUARIO_NAME");
        } else
            return null;
    }


    private static final String GET_FEA_X_CONCEPTS = 
        "SELECT CON_ID,FXC_DESCRIPTION,FXC_PRICE,FXC_AMOUNT FROM FEA_X_CONCEPT " + 
        "WHERE FEA_ID = ? ";


    /**Funcion encargada de construir una lista de los conceptos de la factibilidad
     * @param feaId es la variable mediante la cual se obtienen los conceptos
     * @return regresa una lista con los conceptos asociados a la factibilidad
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getConceptosFactibilidad(long feaId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(feaId));
        List lTmp = 
            DataAccessObject.select(GET_FEA_X_CONCEPTS, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                MovementsVO voTmp = 
                    (MovementsVO)MovementsVO.buildFromDO((HashMap)i.next());
                double cantidad = voTmp.getFxcAmount() / voTmp.getFxcPrice();
                voTmp.setFxcCantidad((long)(cantidad));
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }


    /**Funcion encargada de obtener los detalles de un descuento solicitado
     */
    private static final String DISCOUNTS_DETAILS_ACCOUNTS = 
        "SELECT M.MOV_APPLY_PERIOD,M.CON_ID,CC.CON_ID," +
        "       CC.CON_DESCRIPTION||DECODE(RAN.RAN_DESCRIPTION,NULL,NULL,' '||RAN.RAN_DESCRIPTION) CON_DESCRIPTION," +
        "       M.MOV_AMOUNT_DISCOUNT FROM MOVEMENTS M " + 
        "INNER JOIN CAT_CONCEPTS CC ON (M.CON_ID = CC.CON_ID) " + 
        "LEFT JOIN CAT_RANGES RAN ON (RAN.RAN_ID = M.RAN_ID) " +
        "WHERE M.HDISC_ID = ? AND M.ACC_ID = ? ORDER BY M.MOV_APPLY_PERIOD, M.CON_ID, CON_DESCRIPTION ";

    public static List getDiscountsAccounts(String hDiscId, 
                                            String cuenta) throws SQLException {
        String periodo = "";
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(hDiscId));
        lParams.add(new String(cuenta));
        List lTmp = 
            DataAccessObject.select(DISCOUNTS_DETAILS_ACCOUNTS, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisDiscountsVO voTmp = 
                    (HisDiscountsVO)HisDiscountsVO.buildFromDO((HashMap)i.next());
                periodo = voTmp.getMovApplyPeriod();
                voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }


    private static final String PARTIALITY_ACCOUNTS = 
       /* " SELECT HP.HPAR_HITCH,HP.HPAR_TOTAL,M.MOV_DESCRIPTION,M.MOVS_ID,M.MOV_DATE,HP.HPAR_ID,HP.ACC_ID,HP.CREATED_DATETIME, HPAR_STATUS, " + 
        " M.MOV_TOTAL,M.MOV_DESCRIPTION,HP.HPAR_APPLY_PERIOD,M.MOV_APPLY_PERIOD, M.MOV_AMOUNT_TAX1, M.MOV_SUBTOTAL, MOV_PERCENT_TAX1 " + 
        " FROM HIS_PARTIALITY HP " + 
        " INNER JOIN MOVEMENTS M ON (HP.ACC_ID = M.ACC_ID AND HP.HPAR_ID = M.HPAR_ID_PARENT)   " + 
        " WHERE M.ACC_ID = ? AND M.CON_ID = ? AND M.SEQ_PARENT = ?  " + 
        " ORDER BY M.CREATED_DATETIME ";*/
        "SELECT   HP.HPAR_HITCH, HP.HPAR_TOTAL, M.MOV_DESCRIPTION, M.MOVS_ID,\n" + 
        "             M.MOV_DATE, HP.HPAR_ID, HP.ACC_ID, HP.CREATED_DATETIME, HPAR_STATUS,\n" + 
        "             M.MOV_TOTAL, M.MOV_DESCRIPTION, HP.HPAR_APPLY_PERIOD,\n" + 
        "             M.MOV_APPLY_PERIOD, M.MOV_AMOUNT_TAX1, M.MOV_SUBTOTAL,\n" + 
        "             MOV_PERCENT_TAX1, M.SEQ_PARENT, CC.CON_DESCRIPTION\n" + 
        "        FROM HIS_PARTIALITY HP \n" + 
        "  INNER JOIN (\n" + 
        "                  SELECT M.HPAR_ID_PARENT, MIN(M.SEQ_PARENT) SEQ_PARENT\n" + 
        "                    FROM HIS_PARTIALITY HP \n" + 
        "              INNER JOIN MOVEMENTS M\n" + 
        "                         ON (HP.ACC_ID = M.ACC_ID AND HP.HPAR_ID = M.HPAR_ID_PARENT)\n" + 
        "                   WHERE M.ACC_ID = ? AND M.CON_ID = ? \n" + 
        "                GROUP BY M.HPAR_ID_PARENT\n" + 
        "             ) MINP ON (HP.HPAR_ID = MINP.HPAR_ID_PARENT)\n" + 
        "  INNER JOIN MOVEMENTS M ON (MINP.HPAR_ID_PARENT = M.HPAR_ID_PARENT AND MINP.SEQ_PARENT = M.SEQ_PARENT)\n" + 
        "  INNER JOIN CAT_CONCEPTS CC ON (HP.ACC_ID = M.ACC_ID) AND (M.CON_ID = CC.CON_ID)\n"+
        "       WHERE M.ACC_ID = ? AND M.CON_ID = ? \n" + 
        "    ORDER BY M.CREATED_DATETIME ";

    /**Funcion encargada de obtener las parcialidades de una cuenta determinada
     * @param cuenta es la cuenta de la que se desean consultar sus datos
     * @return regresa una lista con la informacion solicitada
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getPartialityAccounts(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        String periodo = "";
        List lParams = new ArrayList();
        lParams.add(new String(cuenta));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new String(cuenta));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        //lParams.add(new Long(Constants.ABONO_PARCIALIDAD_SEQ_PARENT));
        //lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(PARTIALITY_ACCOUNTS, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisPartialityVO voTmp = 
                    (HisPartialityVO)HisPartialityVO.buildFromDO((HashMap)i.next());
                periodo = voTmp.getHparApplyPeriod();
                voTmp.setHparApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
                voTmp.setLinkAclaracion();
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }

    private static final String PARTIALITY_DETAILS_ACCOUNTS =

        " SELECT M.MOV_DESCRIPTION,M.MOVS_ID,M.MOV_DATE,HP.HPAR_ID,HP.ACC_ID,HP.CREATED_DATETIME,M.MOV_TOTAL, " + 
        "        HP.HPAR_APPLY_PERIOD,M.MOV_APPLY_PERIOD, M.HPAR_ID_PARENT,CC.CON_DESCRIPTION FROM MOVEMENTS M " + 
        "		INNER JOIN HIS_PARTIALITY HP ON  ( HP.HPAR_ID = M.HPAR_ID_PARENT ) " + 
        "       INNER JOIN CAT_CONCEPTS CC ON (HP.ACC_ID = M.ACC_ID) AND (M.CON_ID = CC.CON_ID)\n"+
        "		WHERE M.HPAR_ID_PARENT = ? AND M.CON_ID = ? AND M.ACC_ID = ?  ";

    /**Funcion encargada de consultar el detalle de una parcialidad
     * @param hParId es la parcialidad de la que se desea consultar su detalle
     * @param cuenta es la cuenta de dicha parcialidad
     * @return regresa una lista con la informacion solicitada
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getPartialityAccounts(String hParId, 
                                             String cuenta) throws SQLException {
        List lRet = new ArrayList();
        Date dNow = new Date();
        String periodoActual = 
            Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
        String periodo = "";
        String descripcion = "";
        String sSepara = "";
        long current = Long.parseLong(periodoActual);
        long applyPeriod = 0;
        List lParams = new ArrayList();
        lParams.add(new String(hParId));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new String(cuenta));
        List lTmp = 
            DataAccessObject.select(PARTIALITY_DETAILS_ACCOUNTS, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisPartialityVO voTmp = 
                    (HisPartialityVO)HisPartialityVO.buildFromDO((HashMap)i.next());
                periodo = voTmp.getMovApplyPeriod();
                applyPeriod = Long.parseLong(voTmp.getMovApplyPeriod());
                voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));

                if (current > applyPeriod && 
                    (voTmp.getMovsId() == Constants.STATUS_SALDO_PENDIENTE || 
                     voTmp.getMovsId() == 
                     Constants.STATUS_PAGADO_PARCIALMENTE))
                    voTmp.setParcialidadPendiente(0);
                else
                    voTmp.setParcialidadPendiente(1);
                descripcion = voTmp.getMovDescription();
                if (descripcion.startsWith("P")) {
                    sSepara = descripcion.split(" ")[2];
                    voTmp.setMovDescription(sSepara);
                }
                if (!sSepara.startsWith("0/"))
                    lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }
    /*
     private static final String PARTIALITY_DETAILS_ACCOUNTS =

         "SELECT M.MOV_DESCRIPTION,M.MOVS_ID,M.MOV_DATE,HP.HPAR_ID,HP.ACC_ID,HP.CREATED_DATETIME,M.MOV_TOTAL, " +
         "HP.HPAR_APPLY_PERIOD,M.MOV_APPLY_PERIOD FROM HIS_PARTIALITY HP " +
         "INNER JOIN MOVEMENTS M ON (HP.ACC_ID = M.ACC_ID) " +
         "WHERE HP.HPAR_ID = ? AND HP.HPAR_ID = M.HPAR_ID AND HP.HPAR_STATUS = 'ACTIVO' AND M.CON_ID = ? AND HP.ACC_ID = ? ";
    */
    /**Funcion encargada de consultar el detalle de una parcialidad
      * @param hParId es la parcialidad de la que se desea consultar su detalle
      * @param cuenta es la cuenta de dicha parcialidad
      * @return regresa una lista con la informacion solicitada
      * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
      */
    /*public static List getPartialityAccounts(String hParId,
                                              String cuenta) throws SQLException {
         List lRet = new ArrayList();
         Date dNow = new Date();
         String periodoActual =
             Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
         String periodo = "";
         String descripcion = "";
         String sSepara = "";
         long current = Long.parseLong(periodoActual);
         long applyPeriod = 0;
         List lParams = new ArrayList();
         lParams.add(new String(hParId));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new String(cuenta));
         List lTmp =
             DataAccessObject.select(PARTIALITY_DETAILS_ACCOUNTS, lParams, null,
                                     new ConnectorVO());
         if (lTmp.size() != 0) {
             for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                 HisPartialityVO voTmp =
                     (HisPartialityVO)HisPartialityVO.buildFromDO((HashMap)i.next());
                 periodo = voTmp.getMovApplyPeriod();
                 applyPeriod = Long.parseLong(voTmp.getMovApplyPeriod());
                 voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));

                 if (current > applyPeriod &&
                     (voTmp.getMovsId() == Constants.STATUS_SALDO_PENDIENTE ||
                      voTmp.getMovsId() ==
                      Constants.STATUS_PAGADO_PARCIALMENTE))
                     voTmp.setParcialidadPendiente(0);
                 else
                     voTmp.setParcialidadPendiente(1);
                 descripcion = voTmp.getMovDescription();
                 if (descripcion.startsWith("P")) {
                     sSepara = descripcion.split(" ")[2];
                     voTmp.setMovDescription(sSepara);
                 }
                 if (!sSepara.startsWith("0/"))
                     lRet.add(voTmp);
             }

             return lRet;
         } else
             return null;
     }
     */

    /**Funion encargada de construir un detalle de una determinada parcialidad
     * @param lParcialidades es la lista de la cual se quiere obtener su detalle
     * @return regresa una lista con el detalle de la parcialidad
     */
    public static
    /* public static List getParcialidad(List lParcialidades) {
        HisPartialityVO voTmp = new HisPartialityVO();
        double importe = 0.0;
        String sAbono = null;
        double lAbono = 0.0;
        long numero = 0;
        long hparId = 0;
        long hparIdaux = 0;
        long hpar = 0;
        long tamanoLista = 0;
        List lParcialidades2 = new ArrayList();
        HashMap linkAclaracion = null;
        for (Iterator i = lParcialidades.iterator(); i.hasNext(); ) {
            hparIdaux = hparId;
            voTmp = (HisPartialityVO)i.next();
            hparId = voTmp.getHparId();
            if (lParcialidades.size() == 1)
                linkAclaracion = voTmp.getLinkAclaracion();

            if (tamanoLista == lParcialidades.size() - 1) {
                importe += voTmp.getMovTotal();
                sAbono = voTmp.getMovDescription();
                sAbono = sAbono.split(" ")[2];
                if (sAbono.startsWith("0/"))
                    lAbono = voTmp.getMovTotal();
                else
                    numero++;
                HisPartialityVO voTmp2 = new HisPartialityVO();
                voTmp2.setCreatedDatetime(voTmp.getCreatedDatetime());
                voTmp2.setImporte(importe);
                voTmp2.setAbono(lAbono);
                voTmp2.setHparApplyPeriod(voTmp.getHparApplyPeriod());
                voTmp2.setNumero(numero);
                voTmp2.setLinkAclaracion(linkAclaracion);
                lParcialidades2.add(voTmp2);
                lAbono = 0;
                importe = 0.0;
                numero = 0;
                hpar = 0;
            } else {
                if (hparId != hparIdaux && hpar != 0) {


                    HisPartialityVO voTmp2 = new HisPartialityVO();
                    voTmp2.setCreatedDatetime(voTmp.getCreatedDatetime());
                    voTmp2.setImporte(importe);
                    voTmp2.setAbono(lAbono);
                    voTmp2.setHparApplyPeriod(voTmp.getHparApplyPeriod());
                    voTmp2.setNumero(numero);
                    voTmp2.setLinkAclaracion(linkAclaracion);
                    lParcialidades2.add(voTmp2);
                    lAbono = 0;
                    importe = 0.0;
                    numero = 0;
                    hpar = 0;
                }
            }

            importe += voTmp.getMovTotal();
            sAbono = voTmp.getMovDescription();
            sAbono = sAbono.split(" ")[2];
            if (sAbono.startsWith("0/"))
                lAbono = voTmp.getMovTotal();
            else
                numero++;
            hpar++;
            tamanoLista++;
            linkAclaracion = voTmp.getLinkAclaracion();
        }
        return lParcialidades2;
    }*/

    ////////////////
    List getParcialidad(List lParcialidades) {
        HisPartialityVO voTmp = new HisPartialityVO();
        long numero = 0;
        List lParcialidades2 = new ArrayList();
        List lTotalDesglosado = new ArrayList();
        HashMap linkAclaracion = null;
        ParcializarMngr ParMngr = new ParcializarMngr();
        for (Iterator i = lParcialidades.iterator(); i.hasNext(); ) {
            voTmp = (HisPartialityVO)i.next();
            linkAclaracion = voTmp.getLinkAclaracion();
            numero = Long.parseLong(voTmp.getMovDescription().split("/")[1]);
            HisPartialityVO voTmp2 = new HisPartialityVO();
            voTmp2.setCreatedDatetime(voTmp.getCreatedDatetime());
            voTmp2.setImporte(voTmp.getHparTotal());
            voTmp2.setAbono(voTmp.getHparHitch());
            voTmp2.setHparApplyPeriod(voTmp.getHparApplyPeriod());
            voTmp2.setNumero(numero);
            voTmp2.setLinkAclaracion(linkAclaracion);
            try {
                lTotalDesglosado = 
                        ParMngr.getCantidadDesglosada(voTmp2.getImporte(), 
                                                      (double)voTmp.getMovPercentTax1());
            } catch (SQLException e) {
                log.debug(e);
            }
            //voTmp2.setMovAmountTax1(voTmp.getMovAmountTax1());
            //voTmp2.setMovSubtotal(voTmp.getMovSubtotal());
            voTmp2.setMovSubtotal(Double.parseDouble(Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lTotalDesglosado.get(0))));
            voTmp2.setMovAmountTax1(Double.parseDouble(Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lTotalDesglosado.get(1))));
            voTmp2.setHparId(voTmp2.getHparId());
            voTmp2.setHparStatus(voTmp.getHparStatus());
            lParcialidades2.add(voTmp2);
        }
        return lParcialidades2;
    }
    ////////////////


    /**
     * Query que busca los detalles de un pago realizado a una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String PAYMENT_DETAILS_ACCOUNTS = 
        "SELECT P.PAYMENT_ID, PM.PAYMENT_MASTER_ID, P.PAYMENT_DATE, HT.CDSK_ID, C.CON_ID, C.CONG_ID, CG.CONG_PRESENTATION_ORDER, CG.CONG_PRESENTATION_IDENTIFIER, C.CON_DESCRIPTION, PD.PAYMENT_DET_AMOUNT_APPLIED, M.MOV_APPLY_PERIOD, " + 
        "       NVL(PD.PAYMENT_DET_AMOUNT_APPLIED,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) SUBTOTAL, " + 
        "    NVL(PD.PAYMENT_DET_AMOUNT_APPLIED,0)-(NVL(PD.PAYMENT_DET_AMOUNT_APPLIED,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES " + 
        "FROM PAYMENTS P " + 
        "   INNER JOIN PAYMENT_DETAILS PD ON (PD.PAYMENT_ID=P.PAYMENT_ID) " + 
        "   INNER JOIN MOVEMENTS M ON (M.MOV_ID=PD.MOV_ID)  " + 
        "   INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID) " + 
        "   INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID=C.CONG_ID) " + 
        "   INNER JOIN PAYMENT_MASTER PM ON (P.PAYMENT_ID = PM.PAYMENT_ID) " + 
        "   LEFT JOIN HIS_TICKET HT ON (PM.PAYMENT_MASTER_ID = HT.PAYMENT_MASTER_ID) " + 
        "WHERE P.PAYMENT_ID = ? ";

    /**
     * Función que busca los detalles de un pago realizado a una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param numPago       Num de pago a ser consultado
     * @return              regresa lista con los detalles de las inspecciones realizadas a la cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getPaymentDetailsAccount(String numPago, 
                                                String tipoPago) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(numPago);
        String sSQL = PAYMENT_DETAILS_ACCOUNTS, periodo = "", periodoAnt = "";
        if (tipoPago.equals(Constants.ANTICIPADO))
            sSQL += "AND PD.PAYMENT_DET_DATE-(1/1440) >  P.PAYMENT_DATE ";
        sSQL += 
                "ORDER BY M.MOV_APPLY_PERIOD DESC, CG.CONG_PRESENTATION_ORDER DESC";
        boolean bandCons = false, bandServ = false, bandRecag = false;
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            PayDetailsVO voTmp = 
                (PayDetailsVO)PayDetailsVO.buildFromDO((HashMap)it.next());
            voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(voTmp.getMovApplyPeriod()));
            periodo = voTmp.getMovApplyPeriod();
            if (periodoAnt == "")
                periodoAnt = 
                        periodo; //Si es la 1ra vez que entra a la funcion inicializa la fecha anterior
            if (!(periodo.equals(periodoAnt))) {
                periodoAnt = periodo;
                bandCons = false;
                bandServ = false;
                bandRecag = false;
            }
            if (voTmp.getCongPresentationIdentifier() == 
                Constants.CONG_IDENTIFIER_CONSUMO && !bandCons) {
                PayDetailsVO voCons = new PayDetailsVO();
                voCons.setConDescription("Consumos");
                voCons.setPayDate(voTmp.getPayDate());
                voCons.setMovApplyPeriod(voTmp.getMovApplyPeriod());
                lRet.add(voCons);
                bandCons = true;
            }
            if (voTmp.getCongPresentationIdentifier() == 
                Constants.CONG_IDENTIFIER_SERVICIO && !bandServ) {
                PayDetailsVO voServ = new PayDetailsVO();
                voServ.setConDescription("Servicios");
                voServ.setPayDate(voTmp.getPayDate());
                voServ.setMovApplyPeriod(voTmp.getMovApplyPeriod());
                lRet.add(voServ);
                bandServ = true;
            }
            if (voTmp.getCongPresentationIdentifier() == 
                Constants.CONG_IDENTIFIER_RECARGO && !bandRecag) {
                PayDetailsVO voRecarg = new PayDetailsVO();
                voRecarg.setConDescription("Recargos");
                voRecarg.setPayDate(voTmp.getPayDate());
                voRecarg.setMovApplyPeriod(voTmp.getMovApplyPeriod());
                lRet.add(voRecarg);
                bandRecag = true;
            }
            lRet.add(voTmp);
        }
        return lRet;
    }


    /**
     * Query que busca los pagos anticipados realizados a una cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String ANTICIPATED_PAYMENTS_ACCOUNTS = 
        "SELECT P.PAYMENT_ID, PM.PAYMENT_MASTER_ID, HT.CDSK_ID, P.ACC_ID, P.PAYMENT_LOC_ID, " +
        "       PS.STORE_DESCRIPTION PAYMENT_LOC_DESCRIPTION, P.PAYMENT_DATE, " + 
        "       P.PAYMENT_AMOUNT - NVL(P.PAYMENT_AMOUNT_APPLIED,0) ANTICIPATED_AMOUNT, P.USER_ID,  " + 
        "       U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME USUARIO_NAME  " + 
        "FROM PAYMENTS P  " +
        "INNER JOIN CAT_PAYMENT_STORES PS ON (P.STORE_ID = PS.STORE_ID) " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (P.PAYMENT_LOC_ID = PL.PAYMENT_LOC_ID)  " + 
        "INNER JOIN PAYMENT_MASTER PM ON (P.PAYMENT_ID = PM.PAYMENT_ID) " + 
        "LEFT JOIN HIS_TICKET HT ON (PM.PAYMENT_MASTER_ID = HT.PAYMENT_MASTER_ID) " + 
        "INNER JOIN CAT_USERS U ON (P.USER_ID = U.USER_ID)   " + 
        "WHERE P.ACC_ID = ? AND P.PAYMENT_STATUS = ?   " + 
        "ORDER BY P.PAYMENT_ID DESC";

    /*

        "SELECT   PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, " +
        "         PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, FOL_ID, PAYMENT_STATUS, " +
        "         STORE_ID, PAYMENT_TYPE, BANK_ID, VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, MONTHS_PAID, PAYLOC_DESCRIPTION, USUARIO_NAME, " +
        "         SUM (CONSUMPTION) AS CONSUMPTION " +
        "    FROM (SELECT   A.PAYMENT_ID, A.ACC_ID, A.USER_ID, A.PAYMENT_LOC_ID, " +
        "                   A.PAYMENT_DATE, A.PAYMENT_AMOUNT, A.PAYMENT_AMOUNT_APPLIED, " +
        "                   A.FOL_ID, A.PAYMENT_STATUS, A.STORE_ID, A.PAYMENT_TYPE, " +
        "                   A.BANK_ID, A.VOUCHER_NUMBER, A.CHECK_ACCOUNT_NUMBER, " +
        "                   B.MONTHS_PAID, " +
        "                   PL.PAYMENT_LOC_DESCRIPTION AS PAYLOC_DESCRIPTION, " +
        "                   U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS USUARIO_NAME, " +
        "                   C.CONSUMPTION " +
        "              FROM PAYMENTS A INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID = A.PAYMENT_LOC_ID) " +
        "                   INNER JOIN PAYMENT_DETAILS PD ON (A.PAYMENT_ID = PD.PAYMENT_ID) " +
        "                   INNER JOIN CAT_USERS U ON (U.USER_ID = A.USER_ID) " +
        "                   INNER JOIN (SELECT PD.PAYMENT_ID,  " +
        "				                      COUNT(DISTINCT (M.MOV_APPLY_PERIOD)) MONTHS_PAID " +
        "                                 FROM PAYMENT_DETAILS PD  " +
        "								INNER JOIN MOVEMENTS M ON (PD.MOV_ID = M.MOV_ID) " +
        "                                WHERE M.ACC_ID = ? " +
        "                                GROUP BY PD.PAYMENT_ID) B ON (A.PAYMENT_ID = B.PAYMENT_ID) " +
        "                   LEFT JOIN (SELECT   PD.PAYMENT_ID, " +
        "                                       M.MOV_QUANTITY AS CONSUMPTION " +
        "                                  FROM PAYMENT_DETAILS PD INNER JOIN MOVEMENTS M ON (PD.MOV_ID = " +
        "                                                                                        M.MOV_ID " +
        "                                                                                    ) " +
        "                                 WHERE M.ACC_ID = ? AND M.CON_ID = ? " +
        "                              GROUP BY PD.PAYMENT_ID, M.MOV_QUANTITY) C ON (A.PAYMENT_ID = " +
        "                                                                               C.PAYMENT_ID " +
        "                                                                           ) " +
        "             WHERE 1 = 1 " +
        "               AND PD.PAYMENT_DET_DATE - (1 / 1440) > A.PAYMENT_DATE " +
        "               AND A.ACC_ID = ? " + "          GROUP BY A.PAYMENT_ID, " +
        "                   A.ACC_ID, " + "                   A.USER_ID, " +
        "                   A.PAYMENT_LOC_ID, " + "                   A.PAYMENT_DATE, " +
        "                   A.PAYMENT_AMOUNT, " + "                   A.PAYMENT_AMOUNT_APPLIED, " +
        "                   A.FOL_ID, " + "                   A.PAYMENT_STATUS, " +
        "                   A.STORE_ID, " + "                   A.PAYMENT_TYPE, " +
        "                   A.BANK_ID, " + "                   A.VOUCHER_NUMBER, " +
        "                   A.CHECK_ACCOUNT_NUMBER, " + "                   B.MONTHS_PAID, " +
        "                   PL.PAYMENT_LOC_DESCRIPTION, " + "                   C.CONSUMPTION, " +
        "                   U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME) " + "GROUP BY PAYMENT_ID, " +
        "         ACC_ID, " + "         USER_ID, " + "         PAYMENT_LOC_ID, " +
        "         PAYMENT_DATE, " + "         PAYMENT_AMOUNT, " + "         PAYMENT_AMOUNT_APPLIED, " +
        "         FOL_ID, " + "         PAYMENT_STATUS, " + "         STORE_ID, " +
        "         PAYMENT_TYPE, " + "         BANK_ID, " + "         VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, " + "         MONTHS_PAID, " + "         PAYLOC_DESCRIPTION, " +
        "         USUARIO_NAME " + "UNION		  " +
        "SELECT   PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, " +
        "         PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, FOL_ID, PAYMENT_STATUS, " +
        "         STORE_ID, PAYMENT_TYPE, BANK_ID, VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, MONTHS_PAID, PAYLOC_DESCRIPTION, USUARIO_NAME, " +
        "         SUM (CONSUMPTION) AS CONSUMPTION " +
        "    FROM (SELECT   A.PAYMENT_ID, A.ACC_ID, A.USER_ID, A.PAYMENT_LOC_ID, " +
        "                   A.PAYMENT_DATE, A.PAYMENT_AMOUNT, A.PAYMENT_AMOUNT_APPLIED, " +
        "                   A.FOL_ID, A.PAYMENT_STATUS, A.STORE_ID, A.PAYMENT_TYPE, " +
        "                   A.BANK_ID, A.VOUCHER_NUMBER, A.CHECK_ACCOUNT_NUMBER, " +
        "                   0 MONTHS_PAID, " +
        "                   PL.PAYMENT_LOC_DESCRIPTION AS PAYLOC_DESCRIPTION, " +
        "                   U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS USUARIO_NAME, " +
        "                   0 CONSUMPTION " + "              FROM PAYMENTS A  " +
        "			       INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID = A.PAYMENT_LOC_ID) " +
        "                   INNER JOIN PAYMENT_DETAILS PD ON (A.PAYMENT_ID = PD.PAYMENT_ID) " +
        "                   INNER JOIN CAT_USERS U ON (U.USER_ID = A.USER_ID) " +
        "             WHERE 1 = 1 " + "			   AND A.PAYMENT_STATUS IN ( ? , ?) " +
        "               AND A.PAYMENT_AMOUNT>0 " + "			   AND NVL(A.PAYMENT_AMOUNT_APPLIED,0)=0  " +
        "               AND A.ACC_ID = ? " + "          GROUP BY A.PAYMENT_ID, " +
        "                   A.ACC_ID, " + "                   A.USER_ID, " +
        "                   A.PAYMENT_LOC_ID, " + "                   A.PAYMENT_DATE, " +
        "                   A.PAYMENT_AMOUNT, " + "                   A.PAYMENT_AMOUNT_APPLIED, " +
        "                   A.FOL_ID, " + "                   A.PAYMENT_STATUS, " +
        "                   A.STORE_ID, " + "                   A.PAYMENT_TYPE, " +
        "                   A.BANK_ID, " + "                   A.VOUCHER_NUMBER, " +
        "                   A.CHECK_ACCOUNT_NUMBER, " + "                   0, " +
        "                   PL.PAYMENT_LOC_DESCRIPTION, " + "                   0, " +
        "                   U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME) " + "GROUP BY PAYMENT_ID, " +
        "         ACC_ID, " + "         USER_ID, " + "         PAYMENT_LOC_ID, " +
        "         PAYMENT_DATE, " + "         PAYMENT_AMOUNT, " + "         PAYMENT_AMOUNT_APPLIED, " +
        "         FOL_ID, " + "         PAYMENT_STATUS, " + "         STORE_ID, " +
        "         PAYMENT_TYPE, " + "         BANK_ID, " + "         VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, " + "         MONTHS_PAID, " + "         PAYLOC_DESCRIPTION, " +
        "         USUARIO_NAME " + "ORDER BY PAYMENT_ID DESC ";


    /*
        "SELECT   PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, " +
        "         PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, FOL_ID, PAYMENT_STATUS, " +
        "         STORE_ID, PAYMENT_TYPE, BANK_ID, VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, MONTHS_PAID, PAYLOC_DESCRIPTION, USUARIO_NAME, " +
        "         SUM (CONSUMPTION) AS CONSUMPTION " +
        "    FROM (SELECT   A.PAYMENT_ID, A.ACC_ID, A.USER_ID, A.PAYMENT_LOC_ID, " +
        "                   A.PAYMENT_DATE, A.PAYMENT_AMOUNT, A.PAYMENT_AMOUNT_APPLIED, " +
        "                   A.FOL_ID, A.PAYMENT_STATUS, A.STORE_ID, A.PAYMENT_TYPE, " +
        "                   A.BANK_ID, A.VOUCHER_NUMBER, A.CHECK_ACCOUNT_NUMBER, " +
        "                   B.MONTHS_PAID, " +
        "                   PL.PAYMENT_LOC_DESCRIPTION AS PAYLOC_DESCRIPTION, " +
        "                      U.LASTNAME1 " + "                   || ' ' " +
        "                   || U.LASTNAME2 " + "                   || ' ' " +
        "                   || U.NAME AS USUARIO_NAME, " +
        "                   C.CONSUMPTION " +
        "              FROM PAYMENTS A INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID = " +
        "                                                                        A.PAYMENT_LOC_ID " +
        "                                                                    ) " +
        "                   INNER JOIN PAYMENT_DETAILS PD ON (A.PAYMENT_ID = " +
        "                                                                 PD.PAYMENT_ID " +
        "                                                    ) " +
        "   INNER JOIN CAT_USERS U ON (U.USER_ID = A.USER_ID) " +
        "                   INNER JOIN (SELECT   PD.PAYMENT_ID, " +
        "                                        COUNT " +
        "                                           (DISTINCT (M.MOV_APPLY_PERIOD) " +
        "                                           ) MONTHS_PAID " +
        "                                   FROM PAYMENT_DETAILS PD INNER JOIN MOVEMENTS M ON (PD.MOV_ID = " +
        "                                                                                         M.MOV_ID " +
        "                                                                                     ) " +
        "                   WHERE M.ACC_ID = ? " +
        "                               GROUP BY PD.PAYMENT_ID) B ON (A.PAYMENT_ID = " +
        "                                                                  B.PAYMENT_ID " +
        "                                                            ) " +
        "                   LEFT JOIN (SELECT   PD.PAYMENT_ID, " +
        "                                       M.MOV_QUANTITY AS CONSUMPTION " +
        "                                  FROM PAYMENT_DETAILS PD INNER JOIN MOVEMENTS M ON (PD.MOV_ID = " +
        "                                                                                        M.MOV_ID " +
        "                                                                                    ) " +
        "                   WHERE M.ACC_ID = ? AND M.CON_ID = ? " +
        "                              GROUP BY PD.PAYMENT_ID, M.MOV_QUANTITY) C ON (A.PAYMENT_ID = " +
        "                                                                               C.PAYMENT_ID " +
        "                                                                           ) " +
        "             WHERE 1 = 1 " +
        "               AND PD.PAYMENT_DET_DATE - (1 / 1440) > A.PAYMENT_DATE " +
        "   AND A.ACC_ID = ? " + "          GROUP BY A.PAYMENT_ID, " +
        "                   A.ACC_ID, " + "                   A.USER_ID, " +
        "                   A.PAYMENT_LOC_ID, " +
        "                   A.PAYMENT_DATE, " +
        "                   A.PAYMENT_AMOUNT, " +
        "                   A.PAYMENT_AMOUNT_APPLIED, " +
        "                   A.FOL_ID, " +
        "                   A.PAYMENT_STATUS, " +
        "                   A.STORE_ID, " +
        "                   A.PAYMENT_TYPE, " +
        "                   A.BANK_ID, " +
        "                   A.VOUCHER_NUMBER, " +
        "                   A.CHECK_ACCOUNT_NUMBER, " +
        "                   B.MONTHS_PAID, " +
        "                   PL.PAYMENT_LOC_DESCRIPTION, " +
        "                   C.CONSUMPTION, " +
        "                   U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME) " +
        "GROUP BY PAYMENT_ID, " + "         ACC_ID, " + "         USER_ID, " +
        "         PAYMENT_LOC_ID, " + "         PAYMENT_DATE, " +
        "         PAYMENT_AMOUNT, " + "         PAYMENT_AMOUNT_APPLIED, " +
        "         FOL_ID, " + "         PAYMENT_STATUS, " +
        "         STORE_ID, " + "         PAYMENT_TYPE, " +
        "         BANK_ID, " + "         VOUCHER_NUMBER, " +
        "         CHECK_ACCOUNT_NUMBER, " + "         MONTHS_PAID, " +
        "         PAYLOC_DESCRIPTION, " + "         USUARIO_NAME " +
        "ORDER BY PAYMENT_ID DESC";
*/

    /**
     * Función que busca los pagos anticipados realizados a una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @return              regresa lista con los detalles de las inspecciones realizadas a la cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getAnticipatedPaymentsAccount(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(Constants.POR_APLICAR);
        for (Iterator it = 
             DataAccessObject.select(ANTICIPATED_PAYMENTS_ACCOUNTS, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            PaysVO voTmp = (PaysVO)PaysVO.buildFromDO((HashMap)it.next());
            voTmp.setLinkAclaracion();
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que busca la Descripcion del concepto con el campo CON_TYPE = 1
     */
    private static final String QUERY_CONCEPTOS_SQL = 
        "SELECT CON_ID, CON_DESCRIPTION FROM CAT_CONCEPTS WHERE CON_TYPE = ? " + 
        "ORDER BY CON_ID";

    /**
     * Funcion que busca los conceptos con el campo CON_TYPE =1
     * 
     * @return regresa una lista con los conceptos 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List TipoConceptos() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_CONCEPTOS_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            CatConceptsDO doTmp = new CatConceptsDO();
            doTmp = (CatConceptsDO)CatConceptsDO.buildFromDO(hmTmp);
            lRet.add(doTmp);
        }
        return lRet;
    }

    /**
     * Query que Llena la tabla de tarias de los conceptos que estan seleccionados 
     */
    private static final
    /*private static final String QUERY_CONCEPTOS_SEL_SQL =
        "SELECT CON_DESCRIPTION, CR.RAN_DESCRIPTION, CCP.CCP_PRICE, DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) AS SUBTOTAL, " +
        "DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) * (CCP.CCP_PERCENT_TAX1/100) AS TAXES, " +
        "DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) + " +
        "DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) * (CCP.CCP_PERCENT_TAX1/100) AS TOTAL, CCP.RAN_ID, CCP.CCC_PERIOD " +
        "FROM CAT_CONCEPTS CC  " + "INNER JOIN CAT_CONCEPT_PRICE CCP ON (CCP.CON_ID = CC.CON_ID)" +
        "INNER JOIN CAT_RANGES CR ON (CCP.RAN_ID = CR.RAN_ID)" + "WHERE CCP.CON_ID IN ( ";
    private static final String QUERY_CONCEPTOS_SEL_CONTN_SQL =
        " AND CCP.RTE_ID = ? AND CCP.RAN_ID IN (SELECT RAN_ID FROM CAT_RANGES WHERE ? BETWEEN RAN_MIN_VAL AND RAN_MAX_VAL)" +
        "AND CCP.CCC_PERIOD = (     SELECT CP.CCC_PERIOD " +
        "                                           FROM ACCOUNTS A" +
        "                                                      INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID)" +
        "                                                      INNER JOIN CURRENT_PERIOD CP ON (CP.SEC_ID = L.SEC_ID AND CP.SUB_ID = L.SUB_ID) " +
        "                                           WHERE A.ACC_ID=?)";

    */
    String QUERY_CALCULA_TARIFA_CONCEPTOS_SQL = 
        " SELECT CON_DESCRIPTION, CR.RAN_DESCRIPTION, CCP.CCP_PRICE, DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) AS SUBTOTAL,  " + 
        "        DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) * (CCP.CCP_PERCENT_TAX1/100) AS TAXES,  " + 
        "        DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) +  " + 
        "        DECODE(CCP.CCP_FLAG_MINIMUM,1,CCP.CCP_PRICE*?,CCP.CCP_PRICE*?) * (CCP.CCP_PERCENT_TAX1/100) AS TOTAL, CCP.RAN_ID, CCP.CCC_PERIOD  " + 
        "        FROM CAT_CONCEPTS CC " + 
        "           INNER JOIN CAT_CONCEPTS_GROUPS CCG ON (CCG.CONG_ID = CC.CONG_ID) " + 
        "		INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = ?)" + 
        "		INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID)" + 
        "		INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "		INNER JOIN CAT_RANGES CR ON (? BETWEEN CR.RAN_MIN_VAL AND CR.RAN_MAX_VAL)" + 
        "		INNER JOIN CAT_CONCEPT_PRICE CCP ON (CCP.CON_ID = CC.CON_ID AND CCP.RAN_ID = CR.RAN_ID AND CCP.RTE_ID = ? " + 
        "		AND CCP.CCC_PERIOD = CP.CCC_PERIOD) " + 
        "		WHERE CC.CON_ID IN ( ";

    /**
     * funcion que calcula iva, suntotal, total y llena un objeto del tipo AclaracionesEdoCtaVO, 
     * un registro para cada concepto seleccionado y lo regresa en forma de lista 
     * @param doList es una lista con los conceptos que estan seleccionados
     * @param consumoTotal es el consumo por la cantidad de meses 
     * @param tarifa  tipo de tarifa que se eligio 
     * @param cuenta 
     * @param meses cantidad de meses
     * @return regresa una lista con conseptos, tarifas, rangos, iva, subtotal, total, preio unitaro etc 
     * @throws SQLException
     */
    public static List getConceptosSeleccionados(List doList, 
                                                 double consumoTotal, 
                                                 long tarifa, long cuenta, 
                                                 long meses) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(meses));
        lParams.add(new Double(consumoTotal));
        lParams.add(new Long(meses));
        lParams.add(new Double(consumoTotal));
        lParams.add(new Long(meses));
        lParams.add(new Double(consumoTotal));
        lParams.add(new Long(meses));
        lParams.add(new Double(consumoTotal));
        String sSQL = QUERY_CALCULA_TARIFA_CONCEPTOS_SQL;
        lParams.add(new Long(cuenta));
        lParams.add(new Double(consumoTotal / meses));
        lParams.add(new Long(tarifa));
        int cont = 0;
        if (doList.size() == 0)
            return null;
        for (Iterator i = doList.iterator(); i.hasNext(); ) {
            if (cont != 0)
                sSQL += ",";
            sSQL += "?";
            cont++;
            lParams.add(new Long(((CatConceptsDO)i.next()).getConId()));
        }
        sSQL += " ) ORDER BY CCG.CONG_PRESENTATION_ORDER";
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)i.next());
            voTmp.setConsumo(consumoTotal / meses);
            voTmp.setConsumoTotal(consumoTotal);
            voTmp.setMeses(meses);
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que busca la Descripcion de la Tarifa
     */
    private static final String QUERY_TARIFAS_SQL = 
        "SELECT RTE_ID, RTE_DESCRIPTION FROM CAT_RATES WHERE RTE_STATUS = 'ACTIVO'";

    /**
     * Funcion que busca las tarifas 
     * @return regresa una lista de tarifas 
     * @throws SQLException SQLException lanza excepción en caso de error en la lógica
     */
    public static List TipoTarifas() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_TARIFAS_SQL, null, 
                                     "RTE_DESCRIPTION", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("RTE_ID")).longValue()), 
                              (String)hmTmp.get("RTE_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static final String GET_EDO_FOLIO = 
        "SELECT M.MOVS_ID, M.FOL_ID, MOV_APPLY_PERIOD, C.CON_ID, C.CON_DESCRIPTION, CG.CONG_ID, CG.CONG_DESCRIPTION, CG.CONG_SYSTEM, " + 
        "  (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) SUBTOTAL, " + 
        "  NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, " + 
        "  (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + " + 
        "  NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL " + 
        " FROM       MOVEMENTS           M " + 
        " INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        " INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        " INNER JOIN FOLIOS            F  ON (M.FOL_ID = F.FOL_ID) " + 
        " WHERE " + " 1=1 " + " AND CG.CONG_SYSTEM = ? " + 
        " AND F.FOL_ID = ? " + " ORDER BY FOL_ID";

    /**
     * Función que busca los detalles de Estado de Cuenta de una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param folio         Num de folio a ser consultada
     * @return              Regresa lista con los diferentes conceptos que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getAclaracionesEdoFolio(long folio) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.SISTEMA_EMPRESA));
        lParams.add(new Long(folio));
        boolean band = true;
        for (Iterator it = 
             DataAccessObject.select(GET_EDO_FOLIO, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            if (voTmp.getMovsId() != Constants.STATUS_PAGADO)
                band = false;
            if (!band)
                voTmp.setMovsId(1);
            lRet.add(voTmp);
        }

        return lRet;
    }

    /**
     * Query que busca los Cargos de una cuenta
     */
    private static final String QUERY_CARGOS_SQL =
        /*	"SELECT M.MOV_APPLY_PERIOD, CCP.cong_description, CC.CON_DESCRIPTION,     "+
					"M.CREATED_DATETIME, CMS.MOVS_ID, CMS.MOVS_DESCRIPTION, CCC_PERIOD,     "+
					"((((MOV_PERCENT_TAX1 + MOV_PERCENT_TAX2 + MOV_PERCENT_TAX3)/100) *   "+
					"MOV_SUBTOTAL ) + MOV_SUBTOTAL) AS TOTAL             FROM                MOVEMENTS M    "+
					"INNER JOIN ACCOUNTS A ON (A.ACC_ID = M.ACC_ID)   "+
					"INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = M.CON_ID)       "+
					"INNER JOIN CAT_CONCEPTS_GROUPS CCP ON (CCP.CONG_ID = CC.CONG_ID )        "+
					"INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID)     "+
					"INNER JOIN CURRENT_PERIOD CP ON (CP.SEC_ID = L.SEC_ID AND CP.SUB_ID = L.SUB_ID)   "+
					"INNER JOIN CAT_MOV_STATUS CMS ON (CMS.MOVS_ID = M.MOVS_ID)                   WHERE  "+
					"M.ACC_ID=? AND CCP.CONG_ID IN (?,?,?,?,?)            ORDER BY    "+
					"M.MOV_APPLY_PERIOD DESC, CONG_PRESENTATION_ORDER ASC, CC.CON_DESCRIPTION ";*/
        "SELECT M.MOV_APPLY_PERIOD, CCP.cong_description, CC.CON_DESCRIPTION,     " + 
        "M.CREATED_DATETIME, CMS.MOVS_ID, CMS.MOVS_DESCRIPTION, CCC_PERIOD," + 
        "round((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) + NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0),2) TOTAL  " + 
        "FROM                MOVEMENTS M    " + 
        "INNER JOIN ACCOUNTS A ON (A.ACC_ID = M.ACC_ID)   " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CCP ON (CCP.CONG_ID = CC.CONG_ID )        " + 
        "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID)     " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SEC_ID = L.SEC_ID AND CP.SUB_ID = L.SUB_ID)   " + 
        "INNER JOIN CAT_MOV_STATUS CMS ON (CMS.MOVS_ID = M.MOVS_ID)                   WHERE   " + 
        "M.ACC_ID=? AND CCP.CONG_ID IN (?,?,?,?,?)            ORDER BY    " + 
        "M.MOV_APPLY_PERIOD DESC, CONG_PRESENTATION_ORDER ASC, CC.CON_DESCRIPTION ";


    /**Funcion que realiza una lista con los cargos de una cuenta y verifica
     * si esta pagado 
     * @param cuenta busca los cargos de esta cuenta
     * @return regresa la lista de cargos de la cuenta
     * @throws SQLException
     */
    public static List TipoCargos(long cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        long congId1 = Constants.CONG_OTROS_CARGOS;
        long congId2 = Constants.CONG_OTROS_CARGOS_VENTANILLA;
        long congId3 = Constants.CONG_PRODUCTO_AHORRADOR;
        long congId4 = Constants.CONG_OTROS_CARGOS_X_SISTEMA;
        long congId5 = Constants.CONG_RECARGOS;
        lParams.add(new Long(cuenta));
        lParams.add(new Long(congId1));
        lParams.add(new Long(congId2));
        lParams.add(new Long(congId3));
        lParams.add(new Long(congId4));
        lParams.add(new Long(congId5));
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_CARGOS_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            MovementsVO doTmp = new MovementsVO();
            doTmp = (MovementsVO)MovementsVO.buildFromDO(hmTmp);
            doTmp = getSatus(doTmp);
            doTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(doTmp.getMovApplyPeriod()));
            doTmp.setCccPeriod(AplicaPagosMngr.formatoPeriodo(doTmp.getCccPeriod()));
            lRet.add(doTmp);
        }
        return lRet;
    }

    /**
     * @param doTmp objeto del tipo Movements con los movimientos de la cuenta
     * @return regresa el objeto con los cargos y el tipo (no pagado o por aplicar)
     */
    private static MovementsVO getSatus(MovementsVO doTmp) {
        long current = 0;
        long aplayPeriod = 0;
        aplayPeriod = Long.parseLong(doTmp.getMovApplyPeriod());
        current = Long.parseLong(doTmp.getCccPeriod());
        if ((doTmp.getMovsId() == Constants.STATUS_PAGADO) || 
            (doTmp.getMovsId() == Constants.STATUS_SALDADO_DESCUENTO) || 
            (doTmp.getMovsId() == Constants.STATUS_SALDADO_POR_SUBSIDIO) || 
            (doTmp.getMovsId() == 
             Constants.STATUS_MONTO_CANCELADO_PARCIALIDAD) || 
            (doTmp.getMovsId() == Constants.STATUS_MONTO_CANCELADO) || 
            (doTmp.getMovsId() == 
             Constants.STATUS_MONTO_CANCELADO_POR_SISTEMA)) //cheka los que estan pagados
            doTmp.setMovsId(2);
        else if (aplayPeriod > current) // cheka los ques son por aplicar
            doTmp.setMovsId(1);
        else if ((doTmp.getMovsId() == Constants.STATUS_SALDO_PENDIENTE) || 
                 (doTmp.getMovsId() == 
                  Constants.STATUS_PAGADO_PARCIALMENTE)) //cheka los que no estan pagados
            doTmp.setMovsId(0);
        return doTmp;
    }

    /**
     * Query que busca los pagos realizados a un FOLIO
     */
    private static final String PAYMENTS_FOLIOS = 
        "SELECT  P.PAYMENT_ID, PM.PAYMENT_MASTER_ID, HT.CDSK_ID, P.ACC_ID, P.USER_ID, P.PAYMENT_LOC_ID, P.PAYMENT_DATE,  " + 
        "        P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED, P.FOL_ID, P.PAYMENT_STATUS,  " + 
        "        P.STORE_ID, P.PAYMENT_TYPE, P.BANK_ID, P.VOUCHER_NUMBER,  " + 
        "        P.CHECK_ACCOUNT_NUMBER, (PL.PAYMENT_LOC_DESCRIPTION) AS PAYLOC_DESCRIPTION,  " + 
        "        (CU.LASTNAME1||' '||CU.LASTNAME2||' '||CU.NAME ) AS USUARIO_NAME  " + 
        "FROM PAYMENTS P  " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID= P.PAYMENT_LOC_ID)  " + 
        "INNER JOIN CAT_USERS CU ON (CU.USER_ID = P.USER_ID)   " + 
        "INNER JOIN PAYMENT_MASTER PM ON (P.PAYMENT_ID = PM.PAYMENT_ID) " + 
        "LEFT JOIN HIS_TICKET HT ON (PM.PAYMENT_MASTER_ID = HT.PAYMENT_MASTER_ID) " + 
        "WHERE p.FOL_ID = ? AND P.PAYMENT_STATUS <> ? " + 
        "ORDER BY PAYMENT_ID DESC";

    /**
     * Función que busca los pagos realizados a una Folio
     * 
     * @param folio        Num de folio a ser consultado
     * @return              regresa lista con los pagos realizados a un folio
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getPaymentsFolio(String folio) throws SQLException {
        List lRet = new ArrayList();
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lParams = new ArrayList();
        lParams.add(folio);
        lParams.add(Constants.CANCELADO);
        List lTmp = 
            DataAccessObject.select(PAYMENTS_FOLIOS, lParams, null, new ConnectorVO());
        for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
            PaysVO voTmp = (PaysVO)PaysVO.buildFromDO((HashMap)it.next());
            voTmp.setLinkAclaracionFolio();
            if (voTmp.getPayDateString().equals(dNow == null ? 
                                                Constants.CAD_VACIO : 
                                                Constants.DATE_FORMAT.format(dNow)))
                voTmp.setPaidToday("TRUE");
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que busca las inspecciones realizadas a un Folio
     */
    private static final String INSPECTION_FOLIO = 
        "SELECT I.INS_ID, I.ACC_ID, I.INS_STATUS, I.FOL_ID, I.ANM_ID, CA.ANM_DESCRIPTION, T.RTE_ID, " + 
        "       T.RTE_DESCRIPTION, I.INS_ADULTS, I.INS_CHILDREN, I.INS_LECTURE_METER, I.INS_EXECUTION_DATE, " + 
        "       I.INS_SUGGESTED_AVERAGE, I.INS_INSPECTOR, R.RES_DESCRIPTION, R.RES_ID, I.INS_COMMENTS, U.USER_ID, " + 
        "       U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS INSPECTOR_NAME " + 
        "FROM INSPECTIONS I " + 
        "   LEFT JOIN ACCOUNTS A ON (I.ACC_ID = A.ACC_ID) " + 
        "   LEFT JOIN FOLIOS F ON (I.FOL_ID = F.FOL_ID) " + 
        "   LEFT JOIN CAT_RESULTS R ON (I.RES_ID = R.RES_ID AND I.MOD_ID = R.MOD_ID) " + 
        "   LEFT JOIN CAT_INDUSTRIES CI ON ( A.IND_ID = CI.IND_ID AND A.RTE_ID = CI.RTE_ID ) " + 
        "   LEFT JOIN CAT_RATES T ON (A.RTE_ID = T.RTE_ID) " + 
        "   INNER JOIN CAT_ANOMALIES CA ON (I.ANM_ID = CA.ANM_ID) " + 
        "   LEFT JOIN CAT_USERS U ON (TO_CHAR (I.INS_INSPECTOR) = U.USER_ID) " + 
        " WHERE F.FOL_ID = ? " + " ORDER BY I.INS_ID DESC";

    /**
     *  Función que busca las inspecciones realizadas a un Folio
     *
     * @param folio        Num de folio a ser consultada
     * @return              regresa lista con los detalles de las inspecciones realizadas a la Folio
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getInspectionsFolio(String folio) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(folio);
        for (Iterator it = 
             DataAccessObject.select(INSPECTION_FOLIO, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            InspectionsVO voTmp = 
                (InspectionsVO)InspectionsVO.buildFromDO((HashMap)it.next());
            voTmp.setLinkDetalle();
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * query que sirve para el grid de resultados de la pantalla de calendario de facturación
     */
    private static final String CALENDARIO_FACTURACION_SQL = 
        " SELECT CCC_READ, CCC_VALIDATION,CCC_INVOICE,CCC_DELIVERY,CCC_DUE_DATE,CCC_CUT_DATE,CCC_PERIOD " + 
        " FROM ACCOUNTS_COMMERCIAL_CALENDAR " + 
        "WHERE ACC_ID = ? AND TO_DATE( ? ,'dd/mm/yyyy') BETWEEN PERIOD_BEGIN AND PERIOD_END";

    /**
     * funcion que obtiene los datos para el grid de calendario de facturación
     * @param cuenta.- Número de cuenta, que sirve como parametro para filtrar la búsqueda
     * @param fecha.- Fecha que sirve como parametro para identificar el periodo de la
     * facturación, que sirve para filtrar la búsqueda
     * @return
     * @throws SQLException
     */
    public static List getcalendariofacturacion(String cuenta, 
                                                String fecha) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(fecha);
        for (Iterator it = 
             DataAccessObject.select(CALENDARIO_FACTURACION_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            voTmp.setCccPeriod(AplicaPagosMngr.formatoPeriodo(voTmp.getCccPeriod()));
            lRet.add(voTmp);
        }
        return lRet;
    }


    public static List getsubsec(String QUERY) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(QUERY, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());

            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * query que sirve para obtener los datos que sirven para el grid de resultados de la 
     * pantalla de bitacora de padrón
     */
     private static final String BITACORA_PADRON_SQL = 
                 "SELECT COLUMN_NAME,\n" +
                 "CASE COLUMN_NAME \n" +
                 "    WHEN 'MARCA DEL MEDIDOR' THEN (SELECT MBR_DESCRIPTION FROM CAT_METER_BRANDS WHERE MBR_ID = OLD_VALUE) \n" +
                 "    WHEN 'COLONIA' THEN (SELECT '#' || RZN_ID || ' - ' || RZN_NAME AS COLONIA FROM CAT_RESIDENTIAL_ZONE WHERE RZN_ID = OLD_VALUE) \n" +
                 "    WHEN 'GIRO' THEN (SELECT IND_DESCRIPTION FROM CAT_INDUSTRIES WHERE IND_ID = OLD_VALUE) \n" +
                 "    WHEN 'SECTOR' THEN (SELECT SEC_NAME FROM SECTORS WHERE SEC_ID = OLD_VALUE) \n" +
                 "    WHEN 'TIPO CALLE' THEN (SELECT STT_DESCRIPTION FROM CAT_STREET_TYPES WHERE STT_ID = OLD_VALUE) \n" +
                 "    WHEN 'CLASE DE CUENTA' THEN (SELECT CAC_DESCRIPTION FROM CAT_CLASS_ACCOUNTS WHERE CAC_ID = OLD_VALUE) \n" +
                 "    WHEN 'TARIFA' THEN (SELECT RTE_DESCRIPTION FROM CAT_RATES WHERE RTE_ID = OLD_VALUE) \n" +
                 "    WHEN 'SUBSISTEMA' THEN (SELECT SUB_NAME FROM SUBSYSTEM WHERE SUB_ID = OLD_VALUE) \n" +
                 "    ELSE OLD_VALUE \n" +
                 "END OLD_VALUE, \n" +
                 "CASE COLUMN_NAME \n" +
                 "    WHEN 'MARCA DEL MEDIDOR' THEN (SELECT MBR_DESCRIPTION FROM CAT_METER_BRANDS WHERE MBR_ID = NEW_VALUE) \n" +
                 "    WHEN 'COLONIA' THEN (SELECT '#' || RZN_ID || ' - ' || RZN_NAME AS COLONIA FROM CAT_RESIDENTIAL_ZONE WHERE RZN_ID = NEW_VALUE) \n" +
                 "    WHEN 'GIRO' THEN (SELECT IND_DESCRIPTION FROM CAT_INDUSTRIES WHERE IND_ID = NEW_VALUE) \n" +
                 "    WHEN 'SECTOR' THEN (SELECT SEC_NAME FROM SECTORS WHERE SEC_ID = NEW_VALUE) \n" +
                 "    WHEN 'TIPO CALLE' THEN (SELECT STT_DESCRIPTION FROM CAT_STREET_TYPES WHERE STT_ID = NEW_VALUE) \n" +
                 "    WHEN 'CLASE DE CUENTA' THEN (SELECT CAC_DESCRIPTION FROM CAT_CLASS_ACCOUNTS WHERE CAC_ID = NEW_VALUE) \n" +
                 "    WHEN 'TARIFA' THEN (SELECT RTE_DESCRIPTION FROM CAT_RATES WHERE RTE_ID = NEW_VALUE) \n" +
                 "    WHEN 'SUBSISTEMA' THEN (SELECT SUB_NAME FROM SUBSYSTEM WHERE SUB_ID = NEW_VALUE) \n" +
                 "    ELSE NEW_VALUE \n" +
                 "END NEW_VALUE, \n" +
                 "LAST_MODIFICATION_DATETIME, \n" +
                 "CU.LASTNAME1||' '||CU.LASTNAME2||' ' ||CU.NAME LAST_MODIFICATION_USER \n" +
                 "FROM ACCOUNTS A \n" +
                 "INNER JOIN REGISTER_LOG RL ON (A.ACC_ID = RL.ACC_ID OR A.CLN_ID = RL.CLN_ID OR A.LOT_ID = RL.LOT_ID) \n" + 
                 "INNER JOIN CAT_USERS CU ON (CU.USER_ID = LAST_MODIFICATION_USER) \n" +
                 "WHERE A.ACC_ID = ? \n" +
                 "ORDER BY LAST_MODIFICATION_DATETIME DESC";


    /**
     * Daniel Gonzalez
     * 
     * función que sirve para obteneer los datos que estarán en el grid de resultados
     * de la pantalla bitácora padrón.
     * @param cuenta.- Número de cuenta que sirve como filtro para la búsqueda, con el que se obtendrán datos
     *  para la pantalla bitácora padrón
     * @return
     * @throws SQLException
     */
    public static List getbitacorapadron(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(cuenta));
        for (Iterator it = 
             DataAccessObject.select(BITACORA_PADRON_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);

        }
        return lRet;
    }

    /**
     * Query que busca las sanciones de una cuenta
     */
    private static final String QUERY_SANCIONES_SQL = 
        " SELECT M.ACC_ID, M.CON_ID, CC.CONG_ID, CCG.CONG_DESCRIPTION, CC.CON_DESCRIPTION, M.MOV_DATE,   " + 
        "    	 M.MOV_APPLY_PERIOD, M.MOVS_ID, CP.CCC_PERIOD, CMS.MOVS_DESCRIPTION,  " + 
        "		 ((((MOV_PERCENT_TAX1 + MOV_PERCENT_TAX2 + MOV_PERCENT_TAX3)/100) * MOV_SUBTOTAL ) + MOV_SUBTOTAL) AS TOTAL " + 
        "		 FROM MOVEMENTS M    " + 
        "         INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = M.CON_ID)    " + 
        "         INNER JOIN CAT_CONCEPTS_GROUPS CCG ON (CCG.CONG_ID = CC.CONG_ID)   " + 
        "    	 INNER JOIN ACCOUNTS A ON (A.ACC_ID = M.ACC_ID)   " + 
        "    	 INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID)   " + 
        "     	 INNER JOIN CAT_MOV_STATUS CMS ON (CMS.MOVS_ID = M.MOVS_ID) " + 
        "    	 INNER JOIN CURRENT_PERIOD CP ON (CP.SEC_ID = L.SEC_ID AND CP.SUB_ID = L.SUB_ID)     " + 
        "         WHERE M.ACC_ID=? AND CC.CONG_ID=?  " + 
        "    	 ORDER BY MOV_APPLY_PERIOD DESC ";

    /**
     * @param cuenta numero de cuenta la cual se le consultan sus sanciones
     * @return
     * @throws SQLException
     */
    public static List getSanciones(long cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        long congId = Constants.CONG_SANCIONES;
        lParams.add(new Long(cuenta));
        lParams.add(new Long(congId));
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_SANCIONES_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            MovementsVO doTmp = new MovementsVO();
            doTmp = (MovementsVO)MovementsVO.buildFromDO(hmTmp);
            doTmp = getSatus(doTmp);
            doTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(doTmp.getMovApplyPeriod()));
            lRet.add(doTmp);
        }
        return lRet;
    }

    /**
     * Daniel Gonzalez
     * query que se encarga de traer datos que sirven como cabecera de la pantalla
     * para la bitácora de padrón 
     */
    private static final String BITACORA_PADRON_DATOS_SQL = 
        "SELECT A.ACC_ID,A.LOT_ID,A.CLN_ID,A.CREATED_DATETIME,A.LAST_UPDATE_DATETIME,A.ACC_STATUS, L.RZN_ID,LOT_CIRCUIT_NUM,LOT_BLOCK, RZN_NAME,RZN_TYPE_ID,C.CLN_ID,CLN_TEL,CLN_EMAIL,CLN_RFC,CLN_CURP " + 
        "FROM ACCOUNTS A " + "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) " + 
        "LEFT JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID )WHERE ACC_ID = ? ";

    /**
     * función que obtiene datos para la cabecera  de la bitacora de padron
     * @param cuenta.- Numero de cuenta que sirve como que  filtro para la búsqueda,
     *  para obtener datos
     * @return
     * @throws SQLException
     */
    public static List getbitacorapadrondatos(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(cuenta));
        for (Iterator it = 
             DataAccessObject.select(BITACORA_PADRON_DATOS_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);
        }
        return lRet;
    }


    /**
     * query que sirve para obtener el numero de referencia del banco
     * en este caso de el numero de referencia bancomer
     */
    private static final String BITACORA_PADRON_REFERENCIA_SQL = 
        "SELECT BD_REFERENCE_NUM FROM ACCOUNTS A " + 
        "INNER JOIN BANK_DOMICILIATION BD ON (A.ACC_ID = BD.ACC_ID) " + 
        "WHERE A.ACC_ID= ? ";

    /**
     * Daniel Gonzalez
     * 
     * función que sirve para obtener el número de referencia del banco
     * @param cuenta .- Número de cuenta que que sirve como filtro para la búsqueda, 
     *  para obtener  el número de referencia
     * @return
     * @throws SQLException
     */
    public static List getbitacorapadronreferencia(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(cuenta));
        for (Iterator it = 
             DataAccessObject.select(BITACORA_PADRON_REFERENCIA_SQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * Query para obtener valor de secuencia que usamos para id 
     * de la tabla HIS_RETENTION
     */
    private static final String GET_HIS_RETENTION_ID = 
        "SELECT SEQ_HIS_RETENTION.NEXTVAL FROM DUAL";

    /**@AUTOR: SALVADOR MORENO
     * @return
     * @throws SQLException
     */
    public static long getHisRetnId() throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_HIS_RETENTION_ID, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    /**@AUTOR: SALVADOR MORENO
     * Query para obtener valor de secuencia que usamos para id 
     * de la tabla CONDITIONAL
     */
    private static final String GET_CONDITIONAL_ID = 
        "SELECT SEQ_CONDITIONAL.NEXTVAL FROM DUAL";

    /**
     * Funcion que obtiene el periodo anterior del periodo que se ingresa
     * 
     * @autor : Miguel Aguilar
     * 
     * @param periodo   periodo a ser procesado
     * @return          regresa periodo anterior al ingresado
     */
    public static String prevPeriod(String periodo) {
        long month = Long.parseLong(periodo.substring(4, 6));
        long year = Long.parseLong(periodo.substring(0, 4));
        if ((month--) == 0) {
            month = 12;
            year--;
        }
        String sRet = String.valueOf(month);
        if (sRet.length() < 2)
            sRet = "0" + sRet;
        return String.valueOf(year) + sRet;
    }

    /**
     * Query que busca la lectura de una cuenta en un periodo especifico y
     * tambien trae la lectura anterior
     * 
     * @autor : Miguel Aguilar
     */
    private static final String GET_HIS_LECTURES_FACTURACION = "  WITH LLP AS\n" + 
    "  ( \n" + 
    "  SELECT DECODE(LECT_LECTURE_PREV,NULL,LECT_LECTURE,LECT_LECTURE_PREV) LECT_LECTURE_PREV, CUENTA, MIC_ID, MIC_EXECUTION_DATE FROM\n" + 
    "  (\n" + 
    "      SELECT AAA.MIC_ID, AAA.MIC_EXECUTION_DATE, AAA.MIC_LECTURE_METER_INS LECT_LECTURE_PREV,BBB.LECT_LECTURE, AAA.ACC_ID, BBB.ACC_ID CUENTA  FROM\n" + 
    "      (\n" + 
    "          SELECT ACC_ID, MIC_ID, MIC_EXECUTION_DATE, MIC_LECTURE_METER_INS, LIM_INF, LIM_SUP\n" + 
    "          --, MIC_LECTURE_METER_INS, LIM_INF, LIM_SUP, ACC_ID\n" + 
    "          FROM\n" + 
    "          (\n" + 
    "              SELECT A.ACC_ID, A.MIC_ID MIC_ID, A.MIC_EXECUTION_DATE MIC_EXECUTION_DATE, A.MIC_LECTURE_METER_INS,B.LIM_INF, B.LIM_SUP\n" + 
    "              FROM\n" + 
    "              (\n" + 
    "                  (\n" + 
    "                   SELECT ACC_ID, MIC_ID, MIC_EXECUTION_DATE, MIC_LECTURE_METER_INS \n" + 
    "                   FROM MICRO_MED M\n" + 
    "                   INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID)    \n" + 
    "                   WHERE CJ.JOB_ID IN (2,3) AND MIC_STATUS = ?   \n" + 
    "                   AND ACC_ID = ?\n" + 
    "                  )\n" + 
    "              )A,\n" + 
    "              (\n" + 
    "                  SELECT TRUNC(AA.LIM_INF) LIM_INF, AA.SUB_ID, AA.SEC_ID, AA.CCC_PERIOD, TRUNC(BB.LIM_SUP) - (1 / 86400) LIM_SUP, BB.SUB_ID, BB.SEC_ID, BB.CCC_PERIOD  FROM\n" + 
    "                  (\n" + 
    "                   SELECT LIM_INF, SUB_ID, SEC_ID, CCC_PERIOD FROM\n" + 
    "                   (SELECT CCC_READ LIM_INF, SUB_ID, SEC_ID, CCC_PERIOD FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = TO_CHAR(ADD_MONTHS(TO_DATE(?,'YYYYMM'), -1),'YYYYMM')) \n" + 
    "                  )AA,\n" + 
    "                  (\n" + 
    "                   SELECT LIM_SUP, SUB_ID, SEC_ID, CCC_PERIOD FROM\n" + 
    "                   (SELECT CCC_READ LIM_SUP, SUB_ID, SEC_ID, CCC_PERIOD FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = ?)\n" + 
    "                  )BB\n" + 
    "                  WHERE 1=1\n" + 
    "                  AND (AA.SUB_ID = BB.SUB_ID AND AA.SEC_ID = BB.SEC_ID)\n" + 
    "              )B,\n" + 
    "              (\n" + 
    "               SELECT ACC_ID FROM ACCOUNTS WHERE ACC_ID = ?\n" + 
    "              )C\n" + 
    "              WHERE C.ACC_ID = A.ACC_ID(+)\n" + 
    "          )\n" + 
    "          WHERE MIC_EXECUTION_DATE BETWEEN LIM_INF AND LIM_SUP\n" + 
    "          --GROUP BY MIC_ID, MIC_LECTURE_METER_INS, LIM_INF, LIM_SUP, ACC_ID\n" + 
    "      )AAA,                  \n" + 
    "      (\n" + 
    "        SELECT ACC_ID,LECT_LECTURE  \n" + 
    "        FROM LECTURES WHERE ACC_ID = ? AND CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(?,'YYYYMM'), -1),'YYYYMM')\n" + 
    "      )BBB\n" + 
    "      WHERE BBB.ACC_ID = AAA.ACC_ID(+)\n" + 
    "  )\n" + 
    "  )\n" + 
    "  SELECT LLP.MIC_ID,LLP.MIC_EXECUTION_DATE, LEC.ACC_ID, LEC.CCAL_ID, LEC.LECT_DATE,    \n" + 
    "         LEC.LECT_LECTURE,LEC.LECT_CONSUMPTION,LEC.TOTAL_ENERGY, LEC.ANM_ID, CA.ANM_DESCRIPTION, LLP.LECT_LECTURE_PREV  \n" + 
    "         FROM LECTURES LEC  \n" + 
    "         INNER JOIN CAT_ANOMALIES CA ON (LEC.ANM_ID = CA.ANM_ID)\n" + 
    "         INNER JOIN LLP ON (LEC.ACC_ID = LLP.CUENTA)  \n" + 
    "         WHERE LEC.ACC_ID = ? AND LEC.CCAL_ID = ?\n" + 
    "         ORDER BY MIC_EXECUTION_DATE DESC\n";
        

    /**
     * @param cuenta de la cual obtendra la lectura
     * @param periodo para el cual buscara la lectura
     * @return objeto del tipo lecturesVO 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List  getHisLecturesFacturacion(String cuenta, 
                                                       String periodo, LotesVO lotVO) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(Constants.TERMINADA);
        lParams.add(cuenta);
        lParams.add(new Long(lotVO.getSubId()));
        lParams.add(new Long(lotVO.getSecId()));
        lParams.add(periodo);
        lParams.add(new Long(lotVO.getSubId()));
        lParams.add(new Long(lotVO.getSecId()));
        lParams.add(periodo);
        lParams.add(cuenta);
        lParams.add(cuenta);
        lParams.add(periodo);
        lParams.add(cuenta);
        lParams.add(periodo);
        
        LecturesVO voTmp = null;
        List lTmp = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(GET_HIS_LECTURES_FACTURACION, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            voTmp = (LecturesVO)LecturesVO.buildFromDO((HashMap)it.next());
           lTmp.add(voTmp);   
            
        }
        return lTmp;
    }

    /**@AUTOR: SALVADOR MORENO
     * @return
     * @throws SQLException
     */
    public static long getCondId() throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_CONDITIONAL_ID, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    /**
     * Query que busca los Periodos de una cuenta
     */
    private static final String QUERY_PERIODOS_CTA_SQL = 
        " SELECT CCC.CCC_PERIOD, A.ACC_ID " + 
        "		 FROM CAT_COMMERCIAL_CALENDAR CCC  " + 
        "         INNER JOIN LOTS L ON (CCC.SEC_ID = L.SEC_ID AND CCC.SUB_ID = L.SUB_ID)   " + 
        "         INNER JOIN ACCOUNTS A ON (L.LOT_ID = A.LOT_ID)   " + 
        "         WHERE A.ACC_ID = ? AND CCC.CCC_PERIOD <= (SELECT CP.CCC_PERIOD FROM ACCOUNTS A " + 
        "		 INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " + 
        "		 INNER JOIN CURRENT_PERIOD CP ON (CP.SEC_ID = L.SEC_ID AND CP.SUB_ID = L.SUB_ID) " + 
        "		 WHERE A.ACC_ID = ?) " + 
        "         ORDER BY CCC.CCC_PERIOD DESC  ";

    /**
     * Funcion que busca los periodos de una cuenta 
     * @return regresa una lista de periodos
     * @throws SQLException SQLException lanza excepción en caso de error en la lógica
     */
    public static List getPeriodoCuenta(long cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        lParams.add(new Long(cuenta));
        for (Iterator it = 
             DataAccessObject.select(QUERY_PERIODOS_CTA_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            MovementsVO doTmp = 
                (MovementsVO)MovementsVO.buildFromDO((HashMap)it.next());
            doTmp.setCccPeriod(AplicaPagosMngr.formatoPeriodo(doTmp.getCccPeriod()));
            lRet.add(doTmp);

        }
        return lRet;
    }

    /**
     * Query que busca los conceptos facturados de una cuenta, obtiene el subtotal, taxes y total  
     */
    private static final String QUERY_CONCEPTOS_FATURACION =
        /*   " SELECT HM.ACC_ID, CG.CONG_ID, CG.CONG_DESCRIPTION, SUM(NVL(HM.MOV_SUBTOTAL,0)) SUBTOTAL, HM.MOV_SUBSIDY_AMOUNT, PRO_BALANCE_APPLIED, (PRO_BALANCE_AMOUNT - PRO_BALANCE_APPLIED) AS SALDO_A_FAVOR,    " +
        "                                 SUM((((NVL(HM.MOV_PERCENT_TAX1,0) + NVL(HM.MOV_PERCENT_TAX2,0) + NVL(HM.MOV_PERCENT_TAX3,0))/ 100) * NVL((HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT),0))) AS TAXES,   " +
        "                                 SUM((((NVL(HM.MOV_PERCENT_TAX1,0) + NVL(HM.MOV_PERCENT_TAX2,0) + NVL(HM.MOV_PERCENT_TAX3,0))/ 100) * NVL((HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT),0)) + NVL(HM.MOV_SUBTOTAL,0) - NVL(HM.MOV_SUBSIDY_AMOUNT,0) ) AS TOTAL    " +
        "                         FROM HIS_MOVEMENTS HM INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = HM.CON_ID)     " +
        "                        INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = CC.CONG_ID)    " +
        "						INNER JOIN HIS_INVOICE HI ON (HI.ACC_ID=HM.ACC_ID AND HI.CCC_PERIOD =HM.INVOICE_PERIOD)" +
        "                        WHERE HM.ACC_ID =? AND HM.INVOICE_PERIOD =?  " +
        "                        GROUP BY HM.ACC_ID, CG.CONG_ID, CG.CONG_DESCRIPTION, HM.MOV_SUBSIDY_AMOUNT, PRO_BALANCE_APPLIED, (PRO_BALANCE_AMOUNT - PRO_BALANCE_APPLIED) ";*/

        " SELECT HM.ACC_ID, CG.CONG_ID, CG.CONG_DESCRIPTION, SUM(NVL(HM.MOV_SUBTOTAL,0)) SUBTOTAL, HM.MOV_SUBSIDY_AMOUNT, PRO_BALANCE_APPLIED, (PRO_BALANCE_AMOUNT - PRO_BALANCE_APPLIED) AS SALDO_A_FAVOR,    " + 
        "                                 SUM((((NVL(HM.MOV_PERCENT_TAX1,0) + NVL(HM.MOV_PERCENT_TAX2,0) + NVL(HM.MOV_PERCENT_TAX3,0))/ 100) * NVL((HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT),0))) AS TAXES,   " + 
        "                                 SUM((((NVL(HM.MOV_PERCENT_TAX1,0) + NVL(HM.MOV_PERCENT_TAX2,0) + NVL(HM.MOV_PERCENT_TAX3,0))/ 100) * NVL((HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT),0)) + NVL(HM.MOV_SUBTOTAL,0) - NVL(HM.MOV_SUBSIDY_AMOUNT,0) ) AS TOTAL    " + 
        "                         FROM HIS_MOVEMENTS HM INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = HM.CON_ID AND HM.MOV_APPLY_PERIOD = ?)     " + 
        "                        INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = CC.CONG_ID)    " + 
        "                       INNER JOIN HIS_INVOICE HI ON (HI.ACC_ID=HM.ACC_ID AND HI.CCC_PERIOD =HM.INVOICE_PERIOD)" + 
        "                        WHERE HM.ACC_ID =? AND HM.INVOICE_PERIOD =? AND HM.CANCELED IS NULL " + 
        "                        GROUP BY HM.ACC_ID, CG.CONG_ID, CG.CONG_DESCRIPTION, HM.MOV_SUBSIDY_AMOUNT, PRO_BALANCE_APPLIED, (PRO_BALANCE_AMOUNT - PRO_BALANCE_APPLIED) ";

    /**
     * @param cuenta para la cual se buscan las facturaciones
     * @param  periodo en el cual se buscan las facturaciones
     * @return lista de periodos facturados por una cuenta 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getPeriodoFacturados(long cuenta, 
                                            String periodo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        ///
        lParams.add(new String(periodo));
        ///
        lParams.add(new Long(cuenta));
        lParams.add(new String(periodo));
        AclaracionEdoCtaVO doTmp;
        for (Iterator it = 
             DataAccessObject.select(QUERY_CONCEPTOS_FATURACION, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            doTmp = AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            doTmp.setCccPeriod(periodo);
            doTmp.setLinkDetalleFacturacion();
            lRet.add(doTmp);
        }
        return lRet;
    }


    /////////////

    /**
     * Query que busca los conceptos facturados de una cuenta, obtiene el subtotal, taxes y total  
     */
    private static final String QUERY_CONCEPTOS_FATURACION_REZAGO = 
        "SELECT HM.ACC_ID, CG.CONG_ID, CG.CONG_DESCRIPTION, SUM(NVL(HM.MOV_SUBTOTAL,0)) SUBTOTAL, HM.MOV_SUBSIDY_AMOUNT, " + 
        "PRO_BALANCE_APPLIED, (PRO_BALANCE_AMOUNT - PRO_BALANCE_APPLIED) AS SALDO_A_FAVOR, " + 
        "SUM((((NVL(HM.MOV_PERCENT_TAX1,0) + NVL(HM.MOV_PERCENT_TAX2,0) + NVL(HM.MOV_PERCENT_TAX3,0))/ 100) * " + 
        "NVL((HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT),0))) AS TAXES, SUM((((NVL(HM.MOV_PERCENT_TAX1,0) + NVL(HM.MOV_PERCENT_TAX2,0) + " + 
        "NVL(HM.MOV_PERCENT_TAX3,0))/ 100) * NVL((HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT),0)) + NVL(HM.MOV_SUBTOTAL,0) - " + 
        "NVL(HM.MOV_SUBSIDY_AMOUNT,0) ) AS TOTAL " + "FROM HIS_MOVEMENTS HM " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = HM.CON_ID AND HM.MOV_APPLY_PERIOD < ?) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = ?) " + 
        "INNER JOIN HIS_INVOICE HI ON (HI.ACC_ID=HM.ACC_ID AND HI.CCC_PERIOD =HM.INVOICE_PERIOD) " + 
        "WHERE HM.ACC_ID = ? AND HM.INVOICE_PERIOD = ? AND HM.CANCELED IS NULL " + 
        "GROUP BY HM.ACC_ID, CG.CONG_ID, CG.CONG_DESCRIPTION, HM.MOV_SUBSIDY_AMOUNT, PRO_BALANCE_APPLIED, " + 
        "(PRO_BALANCE_AMOUNT - PRO_BALANCE_APPLIED) ";

    /**
     * @param cuenta para la cual se buscan las facturaciones
     * @param  periodo en el cual se buscan las facturaciones
     * @return lista de periodos facturados por una cuenta 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getPeriodoFacturadosRezago(long cuenta, 
                                                  String periodo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(periodo));
        lParams.add(new Long(Constants.CONG_REZAGO));
        lParams.add(new Long(cuenta));
        lParams.add(new String(periodo));
        AclaracionEdoCtaVO doTmp;
        for (Iterator it = 
             DataAccessObject.select(QUERY_CONCEPTOS_FATURACION_REZAGO, 
                                     lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            doTmp = AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            doTmp.setCccPeriod(periodo);
            doTmp.setLinkDetalleFacturacion();
            lRet.add(doTmp);
        }
        return lRet;
    }


    /////////////

    /**
     * Query que busca el detalle de la facturacion de un concepto  
     */
    private static final String EDO_CTA_DETAIL_FACTURACION = 
        " SELECT CG.CONG_ID, CG.CONG_DESCRIPTION, " +
        "        CC.CON_DESCRIPTION||DECODE(RAN.RAN_DESCRIPTION,NULL,NULL,' '||RAN.RAN_DESCRIPTION) CON_DESCRIPTION, " +
        "        HM.MOV_SUBTOTAL SUBTOTAL, HM.MOV_SUBSIDY_AMOUNT,   " + 
        "                  (((HM.MOV_PERCENT_TAX1 + HM.MOV_PERCENT_TAX2 + HM.MOV_PERCENT_TAX3)/ 100) * (HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT)) AS TAXES,  " + 
        "                  (((HM.MOV_PERCENT_TAX1 + HM.MOV_PERCENT_TAX2 + HM.MOV_PERCENT_TAX3)/ 100) * (HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT)) + HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT AS TOTAL  " + 
        "          FROM HIS_MOVEMENTS HM INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = HM.CON_ID AND HM.MOV_APPLY_PERIOD = ? )  " + 
        "         INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = CC.CONG_ID)   " +
        "         LEFT JOIN CAT_RANGES RAN ON (RAN.RAN_ID = HM.RAN_ID) " +
        "         WHERE HM.ACC_ID = ? AND HM.INVOICE_PERIOD =? AND CG.CONG_ID =? AND HM.CANCELED IS NULL " +
        "ORDER BY HM.MOV_APPLY_PERIOD, CONG_PRESENTATION_ORDER, HM.CON_ID, CON_DESCRIPTION ";

    /**
     * Función que busca el detalle de un concepto del Edo de Cuenta de una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @param grupo         Busca el grupo al que pertenece el concepto para saber su procesamiento
     * @return              Regresa lista con los diferentes conceptos que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getEdoCuentaDetailFacturacion(long cuenta, 
                                                     String period, 
                                                     long grupo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(period));
        lParams.add(new Long(cuenta));
        lParams.add(new String(period));
        lParams.add(new Long(grupo));
        //double subtotal = 0, taxes = 0, total = 0;
        //String periodo = "", periodoAnt = "";
        for (Iterator it = 
             DataAccessObject.select(EDO_CTA_DETAIL_FACTURACION, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            // Si el concepto pertenece a Rezago se le da un procesamiento especial
            /* if (grupo == Constants.CONG_REZAGO) {  //COMO SE SEPARO SE DEJO COMENTADO
                periodo = voTmp.getCurDuePeriod();
                if (periodoAnt == "")
                    periodoAnt =
                            periodo; //Si es la 1ra vez que entra a la funcion inicializa la fecha anterior
                //Si los periodos son distintos, significa que los detalles del mes han terminado y empieza uno nuevo,
                //entonces se reliza la inserción de un detalle con los Totales del Mes.
                if (!(periodo.equals(periodoAnt))) {
                    AclaracionEdoCtaVO voSubtotal = new AclaracionEdoCtaVO();
                    voSubtotal.setSubtotal(subtotal);
                    voSubtotal.setTaxes(taxes);
                    voSubtotal.setTotal(total);
                    voSubtotal.setConDescription(AplicaPagosMngr.formatoPeriodo(periodoAnt));
                    voSubtotal.setIsSubtotal("true");
                    subtotal = 0;
                    taxes = 0;
                    total = 0;
                    periodoAnt = periodo;
                    lRet.add(voSubtotal);
                }
                //Si aun se encuentra en el mismo mes suma los totales
                lRet.add(voTmp);
                subtotal += voTmp.getSubtotal();
                taxes += voTmp.getTaxes();
                total += voTmp.getTotal();
                //Si es el último detalle se inserta el detalle de Totales
                if (!it.hasNext()) {
                    AclaracionEdoCtaVO voSubtotal = new AclaracionEdoCtaVO();
                    voSubtotal.setSubtotal(subtotal);
                    voSubtotal.setTaxes(taxes);
                    voSubtotal.setTotal(total);
                    voSubtotal.setConDescription(AplicaPagosMngr.formatoPeriodo(periodo));
                    voSubtotal.setIsSubtotal("true");
                    lRet.add(voSubtotal);
                }
            }
            // Si el concepto NO pertenece a Rezago se agrega a la lista directamente
            else*/
            lRet.add(voTmp);
        }
        return lRet;
    }

    ///////////////
    private static final String EDO_CTA_DETAIL_FACTURACION_REZAGO = 
        "SELECT CG.CONG_ID, CG.CONG_DESCRIPTION, " +
        "CC.CON_DESCRIPTION||DECODE(RAN.RAN_DESCRIPTION,NULL,NULL,' '||RAN.RAN_DESCRIPTION) CON_DESCRIPTION, " +
        "HM.MOV_SUBTOTAL SUBTOTAL, HM.MOV_SUBSIDY_AMOUNT,    " + 
        "(((HM.MOV_PERCENT_TAX1 + HM.MOV_PERCENT_TAX2 + HM.MOV_PERCENT_TAX3)/ 100) * (HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT)) AS TAXES,   " + 
        "(((HM.MOV_PERCENT_TAX1 + HM.MOV_PERCENT_TAX2 + HM.MOV_PERCENT_TAX3)/ 100) * (HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT)) " + 
        "+ HM.MOV_SUBTOTAL - HM.MOV_SUBSIDY_AMOUNT AS TOTAL    " + 
        "FROM HIS_MOVEMENTS HM " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = HM.CON_ID AND HM.MOV_APPLY_PERIOD < ?)    " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = CC.CONG_ID)     " + 
        "LEFT JOIN CAT_RANGES RAN ON (RAN.RAN_ID = HM.RAN_ID) " +
        "WHERE HM.ACC_ID = ? AND HM.INVOICE_PERIOD =? AND HM.CANCELED IS NULL " +
        "ORDER BY HM.MOV_APPLY_PERIOD, CONG_PRESENTATION_ORDER, HM.CON_ID, CON_DESCRIPTION ";

    /**
     * Función que busca el detalle de un concepto del Edo de Cuenta de una cuenta
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Num de cuenta a ser consultada
     * @return              Regresa lista con los diferentes conceptos que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getEdoCuentaDetailFacturacionRezago(long cuenta, 
                                                           String period) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(period));
        lParams.add(new Long(cuenta));
        lParams.add(new String(period));
        for (Iterator it = 
             DataAccessObject.select(EDO_CTA_DETAIL_FACTURACION_REZAGO, 
                                     lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);
        }
        return lRet;
    }


    ////////////////

    /**
     * Función que toma el formato de un periodo desplegado en pantalla y lo convierte
     * a formato para guardar en la tabla
     * 
     * @param periodo con formato desplegado en pantalla              
     * @return regresa periodo para insertar en la tabla
     */
    public static String formatoPeriodoBack(String periodo) {
        String sMes = periodo.split(" ")[0];
        String sAnio = periodo.split(" ")[2];
        String sRet = null;
        if (sMes.equals("Enero"))
            sRet = "01";
        else if (sMes.equals("Febrero"))
            sRet = "02";
        else if (sMes.equals("Marzo"))
            sRet = "03";
        else if (sMes.equals("Abril"))
            sRet = "04";
        else if (sMes.equals("Mayo"))
            sRet = "05";
        else if (sMes.equals("Junio"))
            sRet = "06";
        else if (sMes.equals("Julio"))
            sRet = "07";
        else if (sMes.equals("Agosto"))
            sRet = "08";
        else if (sMes.equals("Septiembre"))
            sRet = "09";
        else if (sMes.equals("Octubre"))
            sRet = "10";
        else if (sMes.equals("Noviembre"))
            sRet = "11";
        else if (sMes.equals("Diciembre"))
            sRet = "12";
        sRet = sAnio + sRet;
        return sRet;
    }

    /**
     * Query y funcion que obtendran las imagenes almacenadas
     */
     private static final String GET_IMLA = 
             "SELECT CCP_ID,IMLA_ID ID, CONCAT(?,IMLA_ID) AS IMLA_PATH\n" + 
             "    , TO_CHAR(CREATED_DATETIME, 'DD/MON/YYYY HH24:MI:SS') FECHA\n" + 
             "    , TO_CHAR(CREATED_DATETIME, 'DD/MON/YYYY') FEC_M\n" + 
             "    , IMLA_COMMENTS COMENTARIOS, CCP_DESCRIPTION CLASE\n" + 
             "FROM IMAGE_LOT_ACCOUNT \n" + 
             "    INNER JOIN CAT_CLASS_PHOTO CCP ON (CCP_ID = CCP.CCP_ID)\n" + 
             "WHERE ACC_ID = ? \n" + 
             "ORDER BY CCP_ID ASC, FECHA DESC";

     public static List getImages(String cuenta) throws SQLException {
         String sPath = 
             ConstantsMngr.getApplicationPath(null); //+Constants.IMAGE_LOT_PATH; original also sends host
         List lRet = new ArrayList();
         List lParams = new ArrayList();
         lParams.add(sPath);
         lParams.add(cuenta);
         
         for (Iterator it = 
              DataAccessObject.select(GET_IMLA, lParams, null, new ConnectorVO()).iterator(); 
              it.hasNext(); ) {
             lRet.add((HashMap)it.next());
         }
         log.debug("<<<< RESULTADO FINAL lRet : " + lRet);
         return lRet;
     }
    /**
     * Query que obtiene los Id�s de las imagenes almacenadas para cada cuenta
     * 
     * @autor : Miguel Aguilar
     */
    private static final String GET_IMLA_ID = 
        "SELECT IMLA_ID FROM IMAGE_LOT_ACCOUNT WHERE ACC_ID = ? ORDER BY IMLA_ID";

    /**
     * Funcion que obtiene los Id´s de las imagenes de lotes almacenadas para cada cuenta
     * Concatena el path del la acción que debera realizar y el numero de Id de la imagen.
     * ejemplo "http://192.168.19.31:8989/SCAWeb/aclaraciones.do?axn=observacionesImageView&imageId=57"
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Id de cuenta  que esta siendo consultada
     * @return              regresa Lista de Strings con los paths de las imagenes
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getImagesIds(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cuenta);
        String sPath = 
            ConstantsMngr.getApplicationPath(null); //+Constants.IMAGE_LOT_PATH;
        for (Iterator it = 
             DataAccessObject.select(GET_IMLA_ID, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add(sPath + 
                     String.valueOf(((Double)((HashMap)it.next()).get("IMLA_ID")).longValue()));
        }
        return lRet;
    }

    /**
     * Query que obtiene el comentario de la cuetna que esta siendo consultada
     * 
     * @autor Miguel Aguilar
     */
    private static final String GET_IMAGES_COMMENTS = 
        "SELECT TO_CHAR(CREATED_DATETIME,'DD/MM/YYYY')||': '||IMLA_COMMENTS IMLA_COMMENTS FROM IMAGE_LOT_ACCOUNT " + 
        "WHERE ACC_ID = ? ORDER BY IMLA_ID";

    public static List getImagesComments(String imagen) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(imagen);
        List lRet = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(GET_IMAGES_COMMENTS, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); )
            lRet.add(String.valueOf(((HashMap)it.next()).get("IMLA_COMMENTS")));
        return lRet;
    }


    /**
     * Query que obtiene el comentario de la cuetna que esta siendo consultada
     * 
     * @autor Miguel Aguilar
     */
    private static final String GET_IMAGE_COMMENTS = 
        "SELECT IMLA_COMMENTS FROM IMAGE_LOT_ACCOUNT WHERE IMLA_ID = ?";

    public static String getImageComments(String imagen) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(imagen);
        String sRet = "";
        for (Iterator it = 
             DataAccessObject.select(GET_IMAGE_COMMENTS, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); )
            sRet = String.valueOf(((HashMap)it.next()).get("IMLA_COMMENTS"));
        return sRet;
    }

    /**
     * Query que obtiene una imagen según el número Id
     * El tipo de dato de la imagen es BLOB (Binary Large Object)
     * 
     * @autor : Miguel Aguilar
     */
    private static final String GET_IMAGE_LOT = 
        "SELECT IMLA_IMAGE FROM IMAGE_LOT_ACCOUNT WHERE IMLA_ID = ?";

    /**
     * Función que obtiene una imagen según el número Id
     * Prepara la conexión y lleva a cabo la consulta. Toma el resultado y pinta la imagen en una pagina HTML.
     * Al asignarle al response el ContentType = "image/jpeg", indicamos que es una imagen la que deseamos desplegar.
     * 
     * @autor : Miguel Aguilar
     * 
     * @param imagenId      Id de Imagen a ser consultada
     * @param response      La HTTP Response que estamos procesando.
     * @throws SQLException lanza excepción en caso de error en la lógica
     * @throws IOException  lanza excepción en caso de error en la lógica
     */
    public static void getImagenLote(String imagenId, 
                                     HttpServletResponse response) throws SQLException, 
                                                                          IOException {
        Connection con = null;
        try {
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            PreparedStatement pstmt = con.prepareStatement(GET_IMAGE_LOT);
            pstmt.setString(1, imagenId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                response.setHeader("Cache-control", "no-cache");
                response.setContentType("image/jpeg");
                InputStream input = rs.getBinaryStream(1);
                byte[] bytes = new byte[1024];
                while (input.read(bytes) != -1) {
                    response.getOutputStream().write(bytes);
                }
            } else {
                throw new SQLException("Imagen numero " + imagenId + 
                                       " no encontrada");
            }
        } catch (SQLException e) {
            log.debug("<<<< ERROR LECTURA DE IMAGEN : " + e.getMessage());
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
    }

    /**
     * Query que inserta una imagen en la tabla de IMAGE_LOT_ACCOUNT
     * 
     * @autor : Miguel Aguilar
     */
    private static final String INSERT_IMAGE_LOTE = 
        "INSERT INTO IMAGE_LOT_ACCOUNT (ACC_ID, IMLA_IMAGE, CREATED_USER, CREATED_DATETIME, IMLA_COMMENTS) " + 
        "VALUES  ( ?, ?, ?, ?, ?) ";

    /**
     * Función que inserta una imagen en la tabla de IMAGE_LOT_ACCOUNT.
     * Prepara la conexión y pone los parámetros a insertar.
     * La inserción de la imagen se lleva a cabo en un campo del tipo BLOB (Binary Large Object)
     * 
     * @autor : Miguel Aguilar
     * 
     * @param cuenta        Id de cuenta a la que sera almacenada la imagen
     * @param image         Datos binarios a ser insertados (en un campo BLOB)
     * @param imgSize       Tamño de la imagen en posiciones
     * @param userId        Usuario que esta llevandoa  cabo la operación
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void insertImageLote(String cuenta, InputStream image, 
                                       int imgSize, String comments, 
                                       String userId) throws SQLException {
        Connection con = null;
        boolean bandError = false;
        String sError = "";
        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            PreparedStatement stmt = con.prepareStatement(INSERT_IMAGE_LOTE);
            stmt.setString(1, cuenta);
            stmt.setBinaryStream(2, image, imgSize);
            stmt.setString(3, userId);
            stmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
            stmt.setString(5, comments);
            stmt.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            bandError = true;
            log.debug("<<<< ERROR LECTURA DE IMAGEN : " + e.getMessage());
            sError = e.getMessage();
            con.rollback();
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
                sError += "\n" + e.getMessage();
            }
        }
        if (bandError)
            throw new SQLException(sError);
    }

    public static void insertImageLote(String cuenta, byte[] image, 
                                       String userId) throws SQLException {
        Connection con = null;
        boolean bandError = false;
        String sError = "";
        try {
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            PreparedStatement stmt = con.prepareStatement(INSERT_IMAGE_LOTE);
            stmt.setString(1, cuenta);
            stmt.setBytes(2, image);
            //stmt.setBinaryStream(2, image, imgSize);
            stmt.setString(3, userId);
            stmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
            stmt.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            bandError = true;
            log.debug("<<<< ERROR LECTURA DE IMAGEN : " + e.getMessage());
            sError = e.getMessage();
            con.rollback();
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
                sError += "\n" + e.getMessage();
            }
        }
        if (bandError)
            throw new SQLException(sError);
    }

    /*
     * Querry que obtiene el detalle de Limpieza
     *
     * @autor : Miguel Aguilar

    private static final String GET_DETAIL_LIMPIEZA =
        "SELECT NVL(LAG_BONUS,0) + NVL(SURCHARGES_BONUS, 0) + NVL(FINES_BONUS, 0) AMOUNT_DISCOUNT, " +
        "	   (SELECT MOV_AMOUNT_PAID FROM MOVEMENTS WHERE MOV_ID = " +
        "           (SELECT MAX(MOV_ID) FROM MOVEMENTS WHERE ACC_ID = ? AND CON_ID = ?)) AMOUNT_PAID, " +
        "	   ACC_ID, SUB_ID, SEC_ID, RATE, AMOUNT_LAG, AMOUNT_CURR_PERIOD, OTHER_AMOUNTS, INSEN_BONUS, " +
        "	   BONUS, RATE_BONUS, LAG_BONUS, FINES_BONUS, SURCHARGES_BONUS, AMOUNT_TOTAL " +
        "FROM DETAIL_SYSTEM2 " + "WHERE ACC_ID = ?";
     */
    /*
     * Función que obtiene el detalle del adeudo de Limpieza.
     *
     * @autor : Miguel Aguilar
     *
     * @param cuenta        Id de cuenta a consultar
     * @return              regresa Lista con el detalle del adeudo
     * @throws SQLException Lanza excepcion en caso de error en a lógica

    public static List getDetailLimpieza(String cuenta) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(new Long(Constants.CON_ID_LIMPIEZA));
        lParams.add(cuenta);
        List lRet = new ArrayList();
        for (Iterator it =
             DataAccessObject.select(GET_DETAIL_LIMPIEZA, lParams, null,
                                     new ConnectorVO()).iterator();
             it.hasNext(); ) {
            LimpiezaVO voTmp =
                (LimpiezaVO)LimpiezaVO.buildFromDO((HashMap)it.next());
            if (voTmp.getAmountCurrPeriod() != 0) {
                AclaracionEdoCtaVO voEdo = new AclaracionEdoCtaVO();
                voEdo.setConDescription(Constants.LIMPIEZA_IMPORTE);
                voEdo.setTotal(voTmp.getAmountCurrPeriod());
                lRet.add(voEdo);
            }
            if (voTmp.getAmountLag() != 0) {
                AclaracionEdoCtaVO voEdo = new AclaracionEdoCtaVO();
                voEdo.setConDescription(Constants.LIMPIEZA_REZAGO);
                voEdo.setTotal(voTmp.getAmountLag());
                lRet.add(voEdo);
            }
            if (voTmp.getOtherAmounts() != 0) {
                AclaracionEdoCtaVO voEdo = new AclaracionEdoCtaVO();
                voEdo.setConDescription(Constants.LIMPIEZA_OTROS);
                voEdo.setTotal(voTmp.getOtherAmounts());
                lRet.add(voEdo);
            }
            if (voTmp.getRateBonus() != 0) {
                AclaracionEdoCtaVO voEdo = new AclaracionEdoCtaVO();
                voEdo.setConDescription(Constants.LIMPIEZA_SUBSIDIO);
                voEdo.setTotal(voTmp.getRateBonus() * -1);
                lRet.add(voEdo);
            }
            if (voTmp.getInsenBonus() != 0) {
                AclaracionEdoCtaVO voEdo = new AclaracionEdoCtaVO();
                voEdo.setConDescription(Constants.LIMPIEZA_INSEN);
                voEdo.setTotal(voTmp.getInsenBonus() * -1);
                lRet.add(voEdo);
            }
            if (voTmp.getAmountDiscount() != 0) {
                AclaracionEdoCtaVO voEdo = new AclaracionEdoCtaVO();
                voEdo.setConDescription(Constants.LIMPIEZA_DESCUENTO);
                voEdo.setTotal(voTmp.getAmountDiscount() * -1);
                lRet.add(voEdo);
            }
            if (voTmp.getAmountPaid() != 0) {
                AclaracionEdoCtaVO voEdo = new AclaracionEdoCtaVO();
                voEdo.setConDescription(Constants.LIMPIEZA_PAGO);
                voEdo.setTotal(voTmp.getAmountPaid() * -1);
                lRet.add(voEdo);
            }
        }
        return lRet;
    }
     */

    public static List calendario(String fFecha, List lInvoice, 
                                  String sCampo) {
        String sQuery = 
            "SELECT SUB_ID||' - '||DECODE(LENGTH(SEC_ID),1,'0'||SEC_ID,SEC_ID) SUBSEC FROM CAT_COMMERCIAL_CALENDAR WHERE 1=1 AND ";
        sQuery += sCampo;
        sQuery += 
                " = TO_DATE ('" + fFecha + "','DD/MM/YYYY')ORDER BY SUB_ID, SEC_ID ASC";
        try {
            lInvoice = AclaracionesMngr.getsubsec(sQuery);
        } catch (SQLException e) {
            e.getMessage();
        }
        return lInvoice;
    }

    private static final String HIS_LEGAL = 
        "   SELECT LL.LAST_UPDATE_DATETIME, DECODE(LL.OPERATION, 'INSERT','ENTRADA', DECODE(LL.OPERATION,'DELETE','SALIDA',NULL)) OPERATION,   " + 
        "         	   LL.CACT_ID_OLD CACT_ID, CA.CACT_DESCRIPTION, LL.LDEPT_ID_OLD LDEPT_ID, LD.LDEPT_DESCRIPTION, LL.COMMENTS_OLD COMMENTS, LL.DUE_MONTHS, LL.TOTAL_DUE   " + 
        "        FROM LEGAL_LOG LL   " + 
        "        LEFT JOIN CAT_ACTION CA ON (CA.CACT_ID = LL.CACT_ID_OLD)   " + 
        "        LEFT JOIN LEGAL_DEPARTMENT LD ON (LD.LDEPT_ID = LL.LDEPT_ID_OLD)   " + 
        "        WHERE LL.ACC_ID = ? AND OPERATION IN (?,?) ORDER BY LAST_UPDATE_DATETIME DESC ";

    /**
     * @param cuenta        Id de cuenta a consultar
     * @return              regresa Lista con el detalle del hostorial de juridico
     * @throws SQLException Lanza excepcion en caso de error en a lógica
     */
    public static

    List getHisLegal(String cuenta) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(Constants.OPERATION_BD_DELETE);
        lParams.add(Constants.OPERATION_BD_INSERT);
        List lRet = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(HIS_LEGAL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add((LegalVO)LegalVO.buildFromDO((HashMap)it.next(), 
                                                  new LegalVO()));
        }
        return lRet;
    }

    private static final String LEGAL_SQL = 
        " SELECT L.ACC_ID, L.CREATED_DATETIME, LDEPT_DESCRIPTION, CACT_DESCRIPTION, DUE_MONTHS, TOTAL_DUE FROM LEGAL L" + 
        " LEFT JOIN CAT_ACTION CA ON (CA.CACT_ID=L.CACT_ID)" + 
        " LEFT JOIN LEGAL_DEPARTMENT LD ON (LD.LDEPT_ID=L.LDEPT_ID)" + 
        " WHERE ACC_ID = ?  AND STATUS = ? ORDER BY L.CREATED_DATETIME DESC ";

    /**
     * @param cuenta        Id de cuenta a consultar
     * @return              regresa Lista con el detalle juridico
     * @throws SQLException Lanza excepcion en caso de error en a lógica
     */
    public static List getLegal(String cuenta) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(new String(Constants.ACTIV));
        List lRet = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(LEGAL_SQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add((LegalVO)LegalVO.buildFromDO((HashMap)it.next(), 
                                                  new LegalVO()));
        }
        return lRet;
    }

    public static String calcReferencia(String accId,String manzana,String lote) {
        String cad = accId;
        long longitud = 0;
        String digito = "";
        try {
            //Cambios en la referencia
            String manTmp = manzana, lotTmp = lote;
            long maxCadena = BankDomiciliationDAO.LongMaximaCuenta();
            long maxMan = 4, maxLot = 3; //FIXME Ingresar a parametros generales
            //Si la longitud de la manzana es menor al numero maximo de caracteres de una manzana
            longitud = manTmp.length();
            if (longitud < maxMan) {
                // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                longitud = maxMan - longitud;
                for (int i = 0; i < longitud; i++)
                    manTmp = "0" + manTmp;
            }
            //Si la longitud del lote es menor al numero maximo de caracteres de un lote
            longitud = lotTmp.length();
            if (longitud < maxLot) {
                // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                longitud = maxLot - longitud;
                for (int i = 0; i < longitud; i++)
                    lotTmp = "0" + lotTmp;
            }
            //Si la longitud de la cuenta es menor al numero maximo de caracteres de una cuenta
            longitud = accId.length();
            if (longitud < maxCadena) {
                // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                longitud = maxCadena - longitud;
                for (int i = 0; i < longitud; i++)
                    cad = "0" + cad;
            }
            cad = manTmp+lotTmp+cad;
            int vCta2 = 0;
            // Se crea un arreglo de enteros de la longitud maxima que puede tener una cuenta
            int[] vCta = new int[cad.length()];
            int xdiv = 0;
            int qver;
            for (int iI = 0; iI < cad.length(); 
                 iI++) { // se itera hasta la longitud maxima
                if ((iI + 1) % 2 == 
                    0) // se suma 1 al indice y se divide entre 2 si el modulo da 0 la variable
                    xdiv = 1; // xdiv sera igual a 1
                else //si no
                    xdiv = 2; // xdiv sera igual a 2
                // xdiv se multiplica por el digito de la cuenta de la posicion iI
                vCta[iI] = 
                        Integer.parseInt(String.valueOf(cad.charAt(iI))) * xdiv;
                //si el resultado de la multiplicacion son 2 digitos
                if (vCta[iI] > 9) {
                    String vctas = String.valueOf(vCta[iI]);
                    String subStr = vctas.substring(0, 1);
                    String subStr1 = vctas.substring(1, 2);
                    vCta[iI] = 
                            (Integer.parseInt(subStr)) + (Integer.parseInt(subStr1)); //se suman los 2 digitos
                }
                vCta2 = vCta2 + vCta[iI]; // contador de vCta[iI] 
            }
            if (vCta2 > 9) { //Si la suma son 2 digitos
                if ((Integer.parseInt((String.valueOf(vCta2)).substring(1, 
                                                                        2))) != 
                    0) { //
                    // el primer digito se asigna a la variable x
                    String x = String.valueOf(vCta2).substring(0, 1);
                    int x2 = Integer.parseInt(x) + 1; // a x2 se le asigna x1+1
                    String x1 = 
                        x2 + "0"; // a x1 se le asigan x2 y se le concatena un 0 (cero) a la derecha
                    qver = 
Integer.parseInt(x1) - vCta2; // a x1 se le resta vCta2 y se asigna a qver
                } else {
                    //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia
                    qver = 0;
                }
            } else {
                //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia    
                qver = 10 - vCta2;
            }
            digito = cad + String.valueOf(qver);
        } catch (SQLException e) {
            log.error(e);
        }
        return digito; //numero de referencia

    }
         public static String calcReferencia(String accId,String manzana,String lote, long maxCadena) {
             String cad = accId;
             long longitud = 0;
             String digito = "";
            // try {
                 //Cambios en la referencia
                 String manTmp = manzana, lotTmp = lote;
                 //long maxCadena = BankDomiciliationDAO.LongMaximaCuenta(); //FIXME se comento para que no realizara el query en la iteracion de resultados en generacion de layout banorte
                 long maxMan = 4, maxLot = 3; //FIXME Ingresar a parametros generales
                 //Si la longitud de la manzana es menor al numero maximo de caracteres de una manzana
                 longitud = manTmp.length();
                 if (longitud < maxMan) {
                     // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                     longitud = maxMan - longitud;
                     for (int i = 0; i < longitud; i++)
                         manTmp = "0" + manTmp;
                 }
                 //Si la longitud del lote es menor al numero maximo de caracteres de un lote
                 longitud = lotTmp.length();
                 if (longitud < maxLot) {
                     // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                     longitud = maxLot - longitud;
                     for (int i = 0; i < longitud; i++)
                         lotTmp = "0" + lotTmp;
                 }
                 //Si la longitud de la cuenta es menor al numero maximo de caracteres de una cuenta
                 longitud = accId.length();
                 if (longitud < maxCadena) {
                     // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
                     longitud = maxCadena - longitud;
                     for (int i = 0; i < longitud; i++)
                         cad = "0" + cad;
                 }
                 cad = manTmp+lotTmp+cad;
                 int vCta2 = 0;
                 // Se crea un arreglo de enteros de la longitud maxima que puede tener una cuenta
                 int[] vCta = new int[cad.length()];
                 int xdiv = 0;
                 int qver;
                 for (int iI = 0; iI < cad.length(); 
                      iI++) { // se itera hasta la longitud maxima
                     if ((iI + 1) % 2 == 
                         0) // se suma 1 al indice y se divide entre 2 si el modulo da 0 la variable
                         xdiv = 1; // xdiv sera igual a 1
                     else //si no
                         xdiv = 2; // xdiv sera igual a 2
                     // xdiv se multiplica por el digito de la cuenta de la posicion iI
                     vCta[iI] = 
                             Integer.parseInt(String.valueOf(cad.charAt(iI))) * xdiv;
                     //si el resultado de la multiplicacion son 2 digitos
                     if (vCta[iI] > 9) {
                         String vctas = String.valueOf(vCta[iI]);
                         String subStr = vctas.substring(0, 1);
                         String subStr1 = vctas.substring(1, 2);
                         vCta[iI] = 
                                 (Integer.parseInt(subStr)) + (Integer.parseInt(subStr1)); //se suman los 2 digitos
                     }
                     vCta2 = vCta2 + vCta[iI]; // contador de vCta[iI] 
                 }
                 if (vCta2 > 9) { //Si la suma son 2 digitos
                     if ((Integer.parseInt((String.valueOf(vCta2)).substring(1, 
                                                                             2))) != 
                         0) { //
                         // el primer digito se asigna a la variable x
                         String x = String.valueOf(vCta2).substring(0, 1);
                         int x2 = Integer.parseInt(x) + 1; // a x2 se le asigna x1+1
                         String x1 = 
                             x2 + "0"; // a x1 se le asigan x2 y se le concatena un 0 (cero) a la derecha
                         qver = 
         Integer.parseInt(x1) - vCta2; // a x1 se le resta vCta2 y se asigna a qver
                     } else {
                         //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia
                         qver = 0;
                     }
                 } else {
                     //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia    
                     qver = 10 - vCta2;
                 }
                 digito = cad + String.valueOf(qver);
             //} catch (SQLException e) {
             //    log.error(e);
            // }
             return digito; //numero de referencia

         }
    public static final String CADENA_FOLIO_SQL=" SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
    
    public static String getCadenaFolio(){
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.MASK_PAYMENT_FOLIO);
        try{  lTmp = 
                DataAccessObject.select(CADENA_FOLIO_SQL, lParams, null, new ConnectorVO());
            
        }catch (SQLException e) {
            log.error("Error al obtener la cadena de folios de la tabla de General Parameters");
        }HashMap hm = (HashMap)lTmp.get(0);
        return (String)hm.get("VALUE");
     
    }
    
     public static String calcReferenciaFolio(String folId, String cadena) {
         String cad = folId;
         long longitud = 0;
         String digito = "";
         long maxCadena = 6;
         //Si la longitud de la cuenta es menor al numero maximo de caracteres de una cuenta
         longitud = folId.length();
         if (longitud < maxCadena) {
             // Se concatenan 0 (ceros) a la izquierda hasta alcanzar la longitud maxima 
             longitud = maxCadena - longitud;
             for (int i = 0; i < longitud; i++)
                 cad = "0" + cad;
         }
         cad = cadena + cad;
         int vCta2 = 0;
         // Se crea un arreglo de enteros de la longitud maxima que puede tener una cuenta
         int[] vCta = new int[cad.length()];
         int xdiv = 0;
         int qver;
         for (int iI = 0; iI < cad.length(); 
              iI++) { // se itera hasta la longitud maxima
             if ((iI + 1) % 2 == 
                 0) // se suma 1 al indice y se divide entre 2 si el modulo da 0 la variable
                 xdiv = 1; // xdiv sera igual a 1
             else //si no
                 xdiv = 2; // xdiv sera igual a 2
             // xdiv se multiplica por el digito de la cuenta de la posicion iI
             vCta[iI] = 
                     Integer.parseInt(String.valueOf(cad.charAt(iI))) * xdiv;
             //si el resultado de la multiplicacion son 2 digitos
             if (vCta[iI] > 9) {
                 String vctas = String.valueOf(vCta[iI]);
                 String subStr = vctas.substring(0, 1);
                 String subStr1 = vctas.substring(1, 2);
                 vCta[iI] = 
                         (Integer.parseInt(subStr)) + (Integer.parseInt(subStr1)); //se suman los 2 digitos
             }
             vCta2 = vCta2 + vCta[iI]; // contador de vCta[iI] 
         }
         if (vCta2 > 9) { //Si la suma son 2 digitos
             if ((Integer.parseInt((String.valueOf(vCta2)).substring(1, 
                                                                     2))) != 
                 0) { //
                 // el primer digito se asigna a la variable x
                 String x = String.valueOf(vCta2).substring(0, 1);
                 int x2 = Integer.parseInt(x) + 1; // a x2 se le asigna x1+1
                 String x1 = 
                     x2 + "0"; // a x1 se le asigan x2 y se le concatena un 0 (cero) a la derecha
                 qver = Integer.parseInt(x1) - vCta2; // a x1 se le resta vCta2 y se asigna a qver
             } else {
                 //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia
                 qver = 0;
             }
         } else {
             //es el digito que se concatenara a la derecha de la cuenta para formar el numero de referencia    
             qver = 10 - vCta2;
         }
         digito = cad + String.valueOf(qver);
         return digito; //numero de referencia

     }


    public static List buildAccIdReports(String accId) {
        List lRet = new ArrayList();
        lRet.add(new Long(Long.parseLong(accId)));

        return lRet;
    }
    private static final String SQL_EXISTECUENTA = 
        "SELECT ACC_ID FROM ACCOUNTS WHERE ACC_ID=? AND ACC_STATUS = ? ";

    /**
     * autor: Daniel Gonzalez
     * Tambien se utiliza el Query SQL_EXISTECUENTA el cual nos regresa la cuenta en caso que esta activa
     * @param accId Numero de cuenta a verificar si tiene estatus activo
     * @return regresa verdadero si encuentra la cuenta de lo contrario regresa falso
     * @throws SQLException 
     */
    public static boolean getExisteCuenta(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(Constants.ACTIV);
        if (DataAccessObject.select(SQL_EXISTECUENTA, lParams, null, 
                                    new ConnectorVO()).size() > 0)
            return true;
        return false;
    }


    /*//esta es la funcion de los pagos de limpieza
    private static final String PAGOS_LIMPIEZA_SQL =
        "SELECT PAYMENT_DATE, PAYMENT_AMOUNT_APPLIED,USUARIO_NAME, PAYLOC_DESCRIPTION " +
        "FROM (SELECT   PAY2.PAYMENT_ID, PAY2.ACC_ID, PAY2.USER_ID, PAY2.PAYMENT_LOC_ID, PAY2.PAYMENT_DATE, PAY2.PAYMENT_AMOUNT, " +
        "PAY2.PAYMENT_AMOUNT_APPLIED, " +
        "PAY2.PAYMENT_STATUS, PAY2.STORE_ID, PS.STORE_DESCRIPTION, PAY2.PAYMENT_TYPE, PAY2.BANK_ID, " +
        "PAY2.VOUCHER_NUMBER, PAY2.CHECK_ACCOUNT_NUMBER,  " +
        "DECODE(PAY2.STORE_ID,100,PL.PAYMENT_LOC_DESCRIPTION,PS.STORE_DESCRIPTION) AS PAYLOC_DESCRIPTION, " +
        "U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS USUARIO_NAME FROM PAYMENTS2 PAY2 " +
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID =  PAY2.PAYMENT_LOC_ID ) " +
        "INNER JOIN CAT_USERS U ON (U.USER_ID = PAY2.USER_ID) " +
        "INNER JOIN CAT_PAYMENT_STORES PS ON (PAY2.STORE_ID = PS.STORE_ID) " +
        "AND PAY2.PAYMENT_STATUS <> ?) " + "WHERE ACC_ID = ? " +
        "ORDER BY PAYMENT_DATE DESC";
    */
    /*Funcion requerida para cargarle a la cuenta el impuesto por concepto de certificado de no adeudo
     * @param accId requeido para saber que es por concepto de cna
     * @return una lista con el impuesto requerido
     * @throws SQLException si el concepto viene incorrecto se manda una exepcion

    public static List getPagosLimpieza(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.CANCELADO);
        lParams.add(new Long(accId));
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lTmp =
            DataAccessObject.select(PAGOS_LIMPIEZA_SQL, lParams, null, new ConnectorVO());
        for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
            PaysVO voTmp = (PaysVO)PaysVO.buildFromDO((HashMap)it.next());
            voTmp.setLinkAclaracion();
            if (voTmp.getPayDateString().equals(dNow == null ?
                                                Constants.CAD_VACIO :
                                                Constants.DATE_FORMAT.format(dNow)))
                voTmp.setPaidToday("TRUE");
            lRet.add(voTmp);
        }

        return lRet;


        ////
    }
     */

    private static String QUERY_TIPOEMPLEADO_SQL = 
        "SELECT to_char(PAYMENT_FREQ_ID) PAYMENT_FREQ_ID, EMP_TYPE  FROM CAT_PAY_EMP";

    public static List getTipoEmpleado() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_TIPOEMPLEADO_SQL, null, "EMP_TYPE", 
                                     null, new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("PAYMENT_FREQ_ID"), 
                              (String)hmTmp.get("EMP_TYPE"));
            lRet.add(cbTmp);
        }
        return lRet;
    }


    /*private static final String MAX_LECTURES = "SELECT L.LECT_LECTURE,L.CORRECTION_FACTOR,C.CALORIFIC_POWER, L.CCAL_ID, L.ACC_ID FROM LECTURES L \n" + 
    "INNER JOIN CALCULATION_PARAMETERS C\n" + 
    "ON (L.CCAL_ID = C.CCC_PERIOD)\n" + 
    "WHERE ACC_ID= ? AND CCAL_ID = (SELECT MAX(CCAL_ID) FROM LECTURES WHERE ACC_ID=?)\n";*/
    
    private static final String MAX_LECTURES =
    "    SELECT L.LECT_LECTURE,L.CORRECTION_FACTOR,C.CALORIFIC_POWER, L.CCAL_ID, L.ACC_ID \n" + 
    "      FROM LECTURES L,SUB_X_SEC SS,CALCULATION_PARAMETERS C \n" + 
    "     WHERE  L.SUB_ID = SS.SUB_ID \n" + 
    "       AND L.SEC_ID = SS.SEC_ID \n" + 
    "       AND L.CCAL_ID = C.CCC_PERIOD \n" + 
    "       AND SS.INSYS_ID = C.INSYS_ID\n" + 
    "       AND L.ACC_ID= ?\n" + 
    "       AND L.CCAL_ID = (SELECT MAX(CCAL_ID) FROM LECTURES WHERE ACC_ID=?)";
     
    public static LecturesVO getMaxLecturas(String cuenta) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(cuenta);
        LecturesVO voTmp = new LecturesVO();
        //Se inicializa el VO con lectura cero (en caso de que no tenga lecturas)
        voTmp.setAccId(Long.parseLong(cuenta));
        voTmp.setLectLecture(0);
        voTmp.setCalorificPower(1);
        voTmp.setCorrectionFactor(1);
        for (Iterator it = DataAccessObject.select(MAX_LECTURES, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ) {
            //Sobreescribe la lectura inicializada por la ultima real
            voTmp = (LecturesVO)LecturesVO.buildFromDO((HashMap)it.next());
        }
        return voTmp;
    }
    
   public static final String GET_SUBID_SECID = "SELECT SEC_ID,SUB_ID FROM LOTS L INNER JOIN ACCOUNTS AC\n" + 
   "ON(L.LOT_ID=AC.LOT_ID)\n" + 
   "WHERE AC.ACC_ID=?\n";  
   
   public static LotesVO getSubIdSecId(String cuenta)throws SQLException{
       List lParams = new ArrayList();
       lParams.add(cuenta);
       LotesVO voTmp = null;
       for (Iterator it = 
            DataAccessObject.select(GET_SUBID_SECID, lParams, null, new ConnectorVO()).iterator(); 
            it.hasNext(); ) {
           voTmp = (LotesVO)LotesVO.buildFromDO((HashMap)it.next());

       }
       return voTmp;
   }

/*
    * QUERY PARA OBTENER LOS BANCOS QUE PRESTAN EL SERVICIO DE DOMICILIACION DE DEBITO
    * */
    public static final String GET_SERVICE_BANK = "SELECT BANK_ID AS BANK_ID_SERVICE, BANK_DESCRIPTION FROM CAT_BANKS WHERE DOM_SERVICE_DEBIT_FLAG = ?";

 public static List getServiceBank()throws SQLException{
        HashMap  var = new HashMap();
        List lParams = new ArrayList();
        lParams.add(new Long(1));
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        for (Iterator it = 
             DataAccessObject.select(GET_SERVICE_BANK, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
             var  =(HashMap)it.next();
             lRet.add(new ComboBean(new Double(String.valueOf((BankDomiciliationVO.buildFromDO(var)).get("BANK_ID_SERVICE"))).longValue() + "", String.valueOf((BankDomiciliationVO.buildFromDO(var)).get("BANK_DESCRIPTION"))));
        }   
        return lRet;
    }


    public static final String GET_CREDIT_SERVICE_BANK = "SELECT BANK_ID AS BANK_ID_SERVICE, BANK_DESCRIPTION FROM CAT_BANKS WHERE DOM_SERVICE_CREDIT_FLAG = ?";
    
    public static List getCreditServiceBank()throws SQLException{
        HashMap  var = new HashMap();
        List lParams = new ArrayList();
        lParams.add(new Long(1));
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        for (Iterator it = 
             DataAccessObject.select(GET_CREDIT_SERVICE_BANK, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
             var  =(HashMap)it.next();
             lRet.add(new ComboBean(new Double(String.valueOf((BankDomiciliationVO.buildFromDO(var)).get("BANK_ID_SERVICE"))).longValue() + "", String.valueOf((BankDomiciliationVO.buildFromDO(var)).get("BANK_DESCRIPTION"))));
        }   
        return lRet;
    }
    


    public static final String QUERY_GET_GARANTIA_INSTALACION = 
    "SELECT ADD_MONTHS(MM.MIC_INSTALATION_DATE, (\n" + 
    "            SELECT TO_NUMBER(VALUE) \n" + 
    "            FROM GENERAL_PARAMETERS GP\n" + 
    "            WHERE GP.NAME = 'M_GARANTIA_INST'\n" + 
    "        )\n" + 
    "    ) GARANTIA,\n" + 
    "(SELECT\n" + 
    "    ADD_MONTHS(MM.MIC_INSTALATION_DATE, (\n" + 
    "            SELECT TO_NUMBER(VALUE) \n" + 
    "            FROM GENERAL_PARAMETERS GP\n" + 
    "            WHERE GP.NAME = 'M_GARANTIA_CONV'\n" + 
    "    ))\n" + 
    "FROM \n" + 
    "    MICRO_MED MM\n" + 
    "    INNER JOIN CAT_COMPLAINT_TYPE_2 CMPT2\n" + 
    "        ON \n" + 
    "            MM.CT_ID = CMPT2.CT_ID AND\n" + 
    "            MM.CMPT_ID = CMPT2.CMPT_ID  AND\n" + 
    "            MM.CMPT2_ID = CMPT2.CMPT2_ID\n" + 
    "WHERE \n" + 
    "    MM.MIC_ID = (\n" + 
    "        SELECT MIN(MM2.MIC_ID)\n" + 
    "        FROM MICRO_MED MM2\n" + 
    "        WHERE\n" + 
    "            MM2.ACC_ID = ? AND\n" + 
    "            MM2.MIC_STATUS = ? AND\n" + 
    "            MM2.JOB_ID = ?\n" + 
    "    )\n" + 
    "  ) CONVERSION\n" +
    "FROM MICRO_MED MM\n" + 
    "WHERE MM.MIC_ID = (\n" + 
    "    SELECT MIN(MM2.MIC_ID)\n" + 
    "    FROM MICRO_MED MM2\n" + 
    "    WHERE\n" + 
    "        MM2.ACC_ID = ? AND\n" + 
    "        MM2.MIC_STATUS = ? AND\n" + 
    "        MM2.JOB_ID = ? \n" + 
    ")";
    
    public static List getGarantiaInstalacion(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.ORDEN_TRABAJO_INSTALACION_DL);
        lParams.add(new Long(accId));
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.ORDEN_TRABAJO_INSTALACION_DL);
        return DataAccessObject.select(QUERY_GET_GARANTIA_INSTALACION, lParams, null, new ConnectorVO());
    }
    
    private static final String QUERY_GET_GARANTIAS =
    "SELECT\n" + 
    "    ADD_MONTHS(MM.MIC_INSTALATION_DATE, (\n" + 
    "            SELECT TO_NUMBER(VALUE) \n" + 
    "            FROM GENERAL_PARAMETERS GP\n" + 
    "            WHERE GP.NAME = 'M_GARANTIA_INST'\n" + 
    "    )) GARANTIA,\n" + 
    "    MM.LAST_UPDATE_USER,\n" + 
    "    null EQUIPO,\n" + 
    "    'INSTALACIÓN' TIPO,\n" + 
    "    null COMMENTS, 1 ORDEN\n" + 
    "FROM \n" + 
    "    MICRO_MED MM\n" + 
    "WHERE \n" + 
    "    MM.MIC_ID = (\n" + 
    "        SELECT MIN(MM2.MIC_ID)\n" + 
    "        FROM MICRO_MED MM2\n" + 
    "        WHERE\n" + 
    "            MM2.ACC_ID = ? AND\n" + 
    "            MM2.MIC_STATUS = ? AND\n" + 
    "            MM2.JOB_ID = ? \n" + 
    "    )\n" + 
    "UNION\n" + 
    "SELECT\n" + 
    "    ADD_MONTHS(MM.MIC_INSTALATION_DATE, (\n" + 
    "            SELECT TO_NUMBER(VALUE) \n" + 
    "            FROM GENERAL_PARAMETERS GP\n" + 
    "            WHERE GP.NAME = 'M_GARANTIA_CONV'\n" + 
    "    )) GARANTIA,\n" + 
    "    MM.LAST_UPDATE_USER,\n" + 
    "    CMPT2.CMPT2_DESCRIPTION EQUIPO,\n" + 
    "    'CONVERSIÓN'  TIPO,\n" + 
    "    MM.MIC_COMMENTS COMMENTS, 2 ORDEN\n" + 
    "FROM \n" + 
    "    MICRO_MED MM\n" + 
    "    INNER JOIN CAT_COMPLAINT_TYPE_2 CMPT2\n" + 
    "        ON \n" + 
    "            MM.CT_ID = CMPT2.CT_ID AND\n" + 
    "            MM.CMPT_ID = CMPT2.CMPT_ID  AND\n" + 
    "            MM.CMPT2_ID = CMPT2.CMPT2_ID\n" + 
    "WHERE \n" + 
    "    MM.MIC_ID = (\n" + 
    "        SELECT MIN(MM2.MIC_ID)\n" + 
    "        FROM MICRO_MED MM2\n" + 
    "        WHERE\n" + 
    "            MM2.ACC_ID = ? AND\n" + 
    "            MM2.MIC_STATUS = ? AND\n" + 
    "            MM2.JOB_ID = ? \n" + 
    "    )\n" + 
    "ORDER BY ORDEN";
    
    public static List getGarantias(long accId) throws SQLException {
        List lParams = new ArrayList();
        
        lParams.add(new Long(accId));
        lParams.add(Constants.TERMINADA);
        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        
        lParams.add(new Long(accId));
        lParams.add(Constants.TERMINADA);
        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        
        return DataAccessObject.select(QUERY_GET_GARANTIAS, lParams, null, new ConnectorVO());
    }
    
    private static final String QUERY_GET_ENTREGAS =
    "SELECT HI.DELIVERY_USER,\n" + 
    "         HI.DELIVERY_DATE,\n" + 
    "         HI.DELIVERY_LONGITUDE,\n" + 
    "         HI.DELIVERY_LATITUDE,\n" + 
    "         (CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME )\n" + 
    "          AS NOMCOM\n" + 
    "    FROM HIS_INVOICE HI INNER JOIN CAT_USERS CU ON HI.DELIVERY_USER = CU.USER_ID\n" + 
    "   WHERE HI.ACC_ID = ? AND HI.DELIVERY_USER != ' '\n" + 
    "ORDER BY DELIVERY_DATE DESC";
    public static List getEntregas(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        return DataAccessObject.select(QUERY_GET_ENTREGAS,lParams , null, new ConnectorVO());
    }
    
    private static final String QUERY_GET_ENTREGAS_PERIODO =
    "SELECT HI.DELIVERY_USER,\n" + 
    "         HI.DELIVERY_DATE,\n" + 
    "         HI.DELIVERY_LONGITUDE,\n" + 
    "         HI.DELIVERY_LATITUDE,\n" + 
    "         (CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME )\n" + 
    "          AS NOMCOM\n" + 
    "    FROM HIS_INVOICE HI INNER JOIN CAT_USERS CU ON HI.DELIVERY_USER = CU.USER_ID\n" + 
    "   WHERE HI.ACC_ID = ? AND TO_CHAR(DELIVERY_DATE, 'YYYYMM') = ? AND HI.DELIVERY_USER != ' '\n" + 
    "ORDER BY DELIVERY_DATE DESC";
    public static List getEntregasPeriodo(long accId, String periodo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new String(periodo));
        return DataAccessObject.select(QUERY_GET_ENTREGAS_PERIODO,lParams , null, new ConnectorVO());
    }
    
    /***Inicia Codigo para Generar Codgios QR De Info General***/
    /***Para ver codigo de llamado a JAR, referirse a QRAccountsInfoGeneralOLD ***/
     public static String QRAccountsInfoGeneral(String accId,Connection con, String sub, String sec) throws Exception{
         log.info("\n-- COMIENZA A REALIZAR LA GENERACION DE CODIGO QR DE INFORMACION GENERAL  --"); 
         Process p;
         String resWS = "";
         String pathbase = "";
         try{
        	 pathbase = getGeneralParameterQRInfoGeneral(Constants.DIRECTORY_CODGQRINFO,con);
             pathbase += sub + "/" + sec + "/";
             
        	 QRAccountInfoGeneral.createCBBCClientes(accId, pathbase, Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
              
         } catch (Exception e) {
             log.error("Occurrio un error al momento de generar el codgio qr de info general " + e.getMessage()); 
             throw new Exception("ERROR EN CODIGO QR DE INFORMACION GENERAL " + e); 
         }
         log.info("\n-- TERMINA la GENERACION DE CODIGO QR DE INFROMACION GENERAL --"); 
         return pathbase;
     }
     public static String QRAccountsInfoGeneralOLD(String accId,Connection con, String sub, String sec) throws Exception{
         log.info("\n-- COMIENZA A REALIZAR LA GENERACION DE CODIGO QR DE INFORMACION GENERAL  --"); 
         Process p;
         String resWS = "";
         String pathbase = "";
         try{
              pathbase = getGeneralParameterQRInfoGeneral(Constants.DIRECTORY_CODGQRINFO,con);
              pathbase += sub + "/" + sec + "/";
              String sCommand2 = getGeneralParameterQRInfoGeneral(Constants.JAVA_QR_ACC,con);
              sCommand2 += " "+ accId + " "+ pathbase + " " + Constants.URL_STR + " " + Constants.DO_SCHEMA + " " + Constants.PASSWORD;
              log.debug(sCommand2);
              p = Runtime.getRuntime().exec(sCommand2);                 
              Thread.sleep(1000);
              BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
              String line = reader.readLine();
              if(line.equals("Resultado: INCORRECTO: Sin informacion.")){
                  pathbase = "No Fue psible Generar el Codigo QR de informacion general, por que no tiene asignado un medidor."; 
              }else{
                  String[] ruta = line.split("\\.");
                  pathbase = ruta[1] + accId + ".jpg";
              }
              resWS += line;
              while (line != null) {
                    line = reader.readLine();
                 if(line != null)
                       resWS += line;
              }
              Thread.sleep(1000);
             p.destroy();
         } catch (Exception e) {
             log.error("Occurrio un error al momento de generar el codgio qr de info general " + e.getMessage()); 
             throw new Exception("ERROR EN CODIGO QR DE INFORMACION GENERAL " + e); 
         }
         log.info("\n-- TERMINA la GENERACION DE CODIGO QR DE INFROMACION GENERAL --"); 
         return pathbase;
     }
    
    public static String getGeneralParameterQRInfoGeneral(String sNameGeneralParameter, Connection con)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(sNameGeneralParameter);
        for(Iterator it=DataAccessObject.select(GET_PATH_JAR_FILE, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }
    
    private static final String GET_PATH_JAR_FILE =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    /***Termina Codigo para Generar Codgios QR De Info General***/
    
    private static final String QUERY_REGISTRO_ENTREGA_RECIBOS = "" +
    "SELECT A.ACC_ID,\n" + 
    "           LOT.LOT_BLOCK, \n" + 
    "           LOT.LOT_LOT,\n" + 
    "           C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME AS TITULAR,\n" + 
    "              CTS.STT_EQUIV \n" + 
    "           || ' '\n" + 
    "           || LOT.LOT_STREET \n" + 
    "           || DECODE (LOT.LOT_STREET_NUM, NULL, '', ' ' || LOT.LOT_STREET_NUM) \n" + 
    "           || DECODE (LOT.LOT_INT_NUM, NULL, '', ' ' || LOT.LOT_INT_NUM) \n" + 
    "           || DECODE (CRZ.RZN_NAME, NULL, '', ' COL. ' || CRZ.RZN_NAME) \n" + 
    "           || DECODE (LOT.LOT_ZIP_CODE, NULL, '', ' CP ' || LOT.LOT_ZIP_CODE) \n" + 
    "           || ' ' \n" + 
    "           || LOT.LOT_ORIENT \n" + 
    "              AS DIRECCION,\n" + 
    "              LPAD (LOT.SUB_ID, 2, '0')\n" + 
    "           || '-' \n" + 
    "           || LPAD (LOT.SEC_ID, 2, '0') \n" + 
    "           || '-'\n" + 
    "           || LOT.LOT_BLOCK \n" + 
    "           || '-' \n" + 
    "           || LOT.LOT_LOT\n" + 
    "           || '-' \n" + 
    "           || LOT.LOT_FRACTION \n" + 
    "              LOCALIZACION,\n" + 
    "           A.RTE_ID,\n" + 
    "           HI.DELIVERY_USER USER_ID,\n" + 
    "           HI.DELIVERY_DATE FECHA_ENTREGA, \n" + 
    "           HI.CCC_PERIOD PERIODO_ACTUAL, \n" + 
    "           DECODE(HI.DELIVERY_FLAG, '', 'No', DECODE(HI.DELIVERY_FLAG, 'TRUE', 'Si', DECODE(HI.DELIVERY_FLAG, 'FALSE', 'Cancelado', ''))) ESTATUS_ENTREGA,\n" + 
    "           (CU.NAME || ' ' || CU.LASTNAME1 || ' ' || CU.LASTNAME2) AS NOMCOM ,\n" + 
    "           HI.DELIVERY_LATITUDE, \n" + 
    "           HI.DELIVERY_LONGITUDE\n" + 
    "      FROM ACCOUNTS A\n" + 
    "           INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) \n" + 
    "           INNER JOIN LOTS LOT ON (LOT.LOT_ID = A.LOT_ID) \n" + 
    "           LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = LOT.RZN_ID)\n" + 
    "           LEFT JOIN CAT_STREET_TYPES CTS ON (CTS.STT_ID = LOT.STT_ID) \n" + 
    "           LEFT JOIN HIS_INVOICE HI\n" + 
    "              ON (    HI.ACC_ID = A.ACC_ID \n" + 
    "                  AND HI.SUB_ID = LOT.SUB_ID \n" + 
    "                  AND HI.SEC_ID = LOT.SEC_ID) \n" + 
    "           LEFT JOIN CAT_USERS CU ON (CU.USER_ID = HI.DELIVERY_USER)\n" + 
    "       WHERE 1=1 \n";
    
    
    public static List getRegistroEntregaRecibos(LotesVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = QUERY_REGISTRO_ENTREGA_RECIBOS;

        if (voFilter.getAccId() > 0) {
            sSQL += " AND A.ACC_ID = ?";
            lParams.add(new Long(voFilter.getAccId()));
        }

        if (voFilter.getSubId() > 0) {
            sSQL += "AND LOT.SUB_ID = ? ";
            lParams.add(new Long(voFilter.getSubId()));
        }

        if (voFilter.getSecId() > 0) {
            sSQL += "AND LOT.SEC_ID = ? ";
            lParams.add(new Long(voFilter.getSecId()));
        }

        if (voFilter.getRteId() > 0) {
            sSQL += " AND A.RTE_ID = ? ";
            lParams.add(new Long(voFilter.getRteId()));
        }

        if (voFilter.getInvoicePeriod() > 0) {
            sSQL += " AND HI.CCC_PERIOD = ? ";
            lParams.add(new Long(voFilter.getInvoicePeriod()));
        }
       
        if (voFilter.getUserId() != "" && voFilter.getUserId() != null) {
            sSQL += " AND HI.DELIVERY_USER = ? ";
            lParams.add(voFilter.getUserId());
        }
        
        if (voFilter.getFechaEntregaInicial() != null) {
            sSQL += " AND TRUNC(HI.DELIVERY_DATE) = ? ";
            lParams.add(voFilter.getFechaEntregaInicial());
        }
        
        if (voFilter.getFechaEntregaFinal() != null) {
            sSQL += "  AND TRUNC(HI.DELIVERY_DATE) BETWEEN ? AND ?";
            lParams.add(voFilter.getFechaEntregaInicial());
            lParams.add(voFilter.getFechaEntregaFinal());
        }
        if (voFilter.getEstatusEntrega() != "" && voFilter.getEstatusEntrega() != null && voFilter.getEstatusEntrega().equals("TRUE")) {
            sSQL += " AND HI.DELIVERY_FLAG = ? ";
            lParams.add(voFilter.getEstatusEntrega());
        }
        if(voFilter.getEstatusEntrega() != "" && voFilter.getEstatusEntrega() != null && voFilter.getEstatusEntrega().equals("FALSE")) {
            sSQL += "AND HI.DELIVERY_FLAG = ? ";
            lParams.add(voFilter.getEstatusEntrega());
        }
        if(voFilter.getEstatusEntrega() != "" && voFilter.getEstatusEntrega() != null && voFilter.getEstatusEntrega().equals("NULL")){
            sSQL += "AND HI.DELIVERY_FLAG IS NULL ";
        }
        sSQL += "ORDER BY FECHA_ENTREGA ASC";
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null,  new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(LotesVO.buildFromDO(hmTmp));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    private static final String GET_CLASS_PHOTO = 
        "SELECT CCP_ID, CCP_DESCRIPTION \n" + 
        "FROM CAT_CLASS_PHOTO \n" + 
        "WHERE CCP_STATUS LIKE ? ";

    public static List getClassPhoto() throws SQLException {
        List lRet = new ArrayList();
        List lParam = new ArrayList();
        lParam.add(Constants.ACTIV);
        for (Iterator iterator = 
             DataAccessObject.select(GET_CLASS_PHOTO, lParam, null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("CCP_ID")).longValue()), 
                              (String)hmTmp.get("CCP_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    private static final String GET_IMAGE_ANM = 
            "SELECT LECT_PHOTO\n" + 
            "FROM LECTURES\n" + 
            "WHERE 1=1\n" + 
            "AND ACC_ID = ? \n" + 
            "AND CCAL_ID = ? ";
    
    public static void getImagenAnm(String accId, String cccPeriod, HttpServletResponse response) throws SQLException, IOException
    {
		Connection con = null;
		try
		{
			con = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD, Constants.DATASOURCE_NAME, Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
			PreparedStatement pstmt = con.prepareStatement(GET_IMAGE_ANM);
			pstmt.setString(1, accId);
			pstmt.setString(2, cccPeriod);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next())
			{
				response.setHeader("Cache-control", "no-cache");
				response.setContentType("image/jpeg");
				InputStream input = rs.getBinaryStream(1);
				byte[] bytes = new byte[1024];
				while (input.read(bytes) != -1)
				{
					response.getOutputStream().write(bytes);
				}
			}
			
			else
			{
				throw new SQLException("Imagen de la cuenta " + accId + " para el periodo " + cccPeriod +  " no encontrada");
			}
		}
		
		catch (SQLException e)
		{
			log.debug("<<<< ERROR LECTURA DE IMAGEN : " + e.getMessage());
		}
		
		finally
		{
			try
			{
				if (con != null)
				con.close();
			}
			
			catch (SQLException e)
			{
				log.error(e.getMessage());
			}
		}
	}
}
