package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.WorkOrderDO;
import com.tecmty.db.bean.WorkOrderVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.WorkOrderDAO;
import com.tecmty.db.bean.ReasonCancellationWODO;
import com.tecmty.struts.form.AdmonRezagoForm;
import com.tecmty.struts.form.FormBase;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class RezagoMngr {
    private static Log log = LogFactory.getLog(RezagoMngr.class);

    private static final String GET_CUENTAS_REZAGO_SQL = 
        "SELECT PAYMENT_FREQ_ID,ANM_ID,MBR_ID,MBR_DESCRIPTION,ACC_ID,CAC_ID,RTE_ID,IND_ID,RTE_DESCRIPTION,TITULAR,DIRECCION,LOCALIZACION, " + 
        "MET_ID,LOT_CAT_NUM,RZN_ID,ACC_ID_DELIVERY_ADDRESS,TOTAL_ENERGY,TOTAL_DUE,DUE_MONTHS FROM( " + 
        "SELECT CU.PAYMENT_FREQ_ID,LL.ANM_ID,A.MBR_ID,CMB.MBR_DESCRIPTION,A.ACC_ID,A.CAC_ID, " + 
        "CI.RTE_ID,CI.IND_ID, CR.RTE_DESCRIPTION,(C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME) AS TITULAR, " + 
        "(L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE)|| ' ' || L.LOT_ORIENT) AS DIRECCION, " + 
        "(DECODE(LENGTH(SS.SUB_ID),1,'0'||SS.SUB_ID,SS.SUB_ID) || '-' || DECODE(LENGTH(S.SEC_ID),1,'0'||S.SEC_ID,S.SEC_ID) || '-' || L.LOT_BLOCK || '-' || L.LOT_LOT || '-' ||L.LOT_FRACTION) AS LOCALIZACION, " + 
        "CM.MET_ID,L.LOT_CAT_NUM,L.RZN_ID, " + 
        "A.ACC_ID_DELIVERY_ADDRESS AS ACC_ID_DELIVERY_ADDRESS,LL.TOTAL_ENERGY, " + 
        "DS.TOTAL_DUE,DS.DUE_MONTHS " + "FROM ACCOUNTS A " + 
        "INNER JOIN CAT_METER_BRANDS CMB ON (A.MBR_ID = CMB.MBR_ID) " + 
        "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "INNER JOIN CAT_TYPE_ACCOUNTS CTA ON (A.TAC_ID = CTA.TAC_ID) " + 
        "INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID) " + 
        "INNER JOIN CAT_INDUSTRIES CI ON (A.IND_ID = CI.IND_ID AND A.RTE_ID = CI.RTE_ID) " + 
        "INNER JOIN LOTS L ON(A.LOT_ID= L.LOT_ID) " + 
        "INNER JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID) " + 
        "INNER JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID) " + 
        "LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC ON (CCC.SUB_ID = L.SUB_ID AND CCC.SEC_ID = L.SEC_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = CCC.SUB_ID AND CP.SEC_ID = CCC.SEC_ID AND CP.CCC_PERIOD = CCC.CCC_PERIOD) " + 
        "LEFT JOIN CAT_METERS CM ON (A.MET_ID = CM.MET_ID AND A.MBR_ID = CM.MBR_ID ) " + 
        "INNER JOIN CAT_DIAMETER CD ON (CD.DMT_ID = A.ACC_DIAMETER) " + 
        "LEFT JOIN CAT_CLASS_ACCOUNTS CCA ON (A.CAC_ID = CCA.CAC_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) " + 
        "LEFT JOIN DUE_LAST_SYSTEM1 DS ON (A.ACC_ID = DS.ACC_ID) " + 
        "LEFT JOIN LAST_LECTURE LL ON (A.ACC_ID=LL.ACC_ID AND L.SEC_ID=LL.SEC_ID AND L.SUB_ID=LL.SUB_ID) " + 
        "LEFT JOIN CAT_USERS CU ON (CU.USER_ID = A.USER_ID) " +
        "LEFT JOIN LEGAL LE ON (LE.ACC_ID = A.ACC_ID AND LE.STATUS = 'ACTIVO' ) " + "WHERE 1=1 ";

    public static List getCuentas(WorkOrderVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = GET_CUENTAS_REZAGO_SQL;
        
        long lTmp = 0;
        double dTmp = 0;

        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            if (voFilter.getCuentaFinal() > 0) {
                lParams.add(new Long(lTmp));
                lParams.add(new Long(voFilter.getCuentaFinal()));
                sSQL += " AND A.ACC_ID BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND A.ACC_ID = ?";
                lParams.add(new Long(lTmp));
            }
        }

        lTmp = voFilter.getRznId();
        if (lTmp != -1) {
            if (voFilter.getColoniaFinal() > -1) {
                lParams.add(new Long(lTmp));
                lParams.add(new Long(voFilter.getColoniaFinal()));
                sSQL += " AND L.RZN_ID BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND L.RZN_ID = ?";
                lParams.add(new Long(lTmp));
            }
        }

        lTmp = voFilter.getDueMonths();
        if (lTmp >= 0) {
            if (voFilter.getMesesAdeudoFinal() > 0) {
                lParams.add(new Long(lTmp));
                lParams.add(new Long(voFilter.getMesesAdeudoFinal()));
                sSQL += " AND DS.DUE_MONTHS BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND DS.DUE_MONTHS = ?";
                lParams.add(new Long(lTmp));
            }
        }

        dTmp = voFilter.getTotalEnergy();
        if (dTmp != 0) {
            if (voFilter.getConsumoFinal() > 0) {
                lParams.add(new Double(dTmp));
                lParams.add(new Double(voFilter.getConsumoFinal()));
                sSQL += " AND LL.TOTAL_ENERGY BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND LL.TOTAL_ENERGY = ?";
                lParams.add(new Long(lTmp));
            }
        }

        if (voFilter.getSubId() > 0) {
            sSQL += "AND L.SUB_ID = ? ";
            lParams.add(new Long(voFilter.getSubId()));
        }

        if (voFilter.getSecId() > 0) {
            sSQL += "AND L.SEC_ID = ? ";
            lParams.add(new Long(voFilter.getSecId()));
        }

        if (voFilter.getLotBlock() != null) {
            sSQL += "AND L.LOT_BLOCK = ? ";
            lParams.add(new String(voFilter.getLotBlock()));
        }

        if (voFilter.getLotLot() != null) {
            sSQL += "AND L.LOT_LOT = ? ";
            lParams.add(new String(voFilter.getLotLot()));
        }

        if (voFilter.getLotFraction() != null) {
            sSQL += "AND L.LOT_FRACTION = ? ";
            lParams.add(new String(voFilter.getLotFraction()));
        }

        if (voFilter.getMetId() != null) {
            sSQL += "AND CM.MET_ID = ? ";
            lParams.add(new String(voFilter.getMetId()));
        }

        if (voFilter.getMbrId() >= 0) {
            sSQL += "AND A.MBR_ID = ? ";
            lParams.add(new Long(voFilter.getMbrId()));
        }

        if (voFilter.getAccDiameter() >= 0) {
            sSQL += " AND A.ACC_DIAMETER = ? ";
            lParams.add(new Long(voFilter.getAccDiameter()));
        }

        if (voFilter.getMtypId() > 0) {
            sSQL += " AND CM.MTYP_ID = ? ";
            lParams.add(new Long(voFilter.getMtypId()));
        }

        if (voFilter.getRteId() > 0) {
            sSQL += " AND CI.RTE_ID = ? ";
            lParams.add(new Long(voFilter.getRteId()));
        }

        if (voFilter.getIndId() >= 0) {
            sSQL += " AND CI.IND_ID = ? ";
            lParams.add(new Long(voFilter.getIndId()));
        }

        if (voFilter.getAnmId() >= 0) {
            sSQL += " AND LL.ANM_ID = ? ";
            lParams.add(new Long(voFilter.getAnmId()));
        }

        if (voFilter.getAccIdDeliveryAddress() > 0) {
            sSQL += " AND A.ACC_ID_DELIVERY_ADDRESS = ? ";
            lParams.add(new Long(voFilter.getAccIdDeliveryAddress()));
        }
        
        if (voFilter.getCactId() > 0) {
            sSQL += " AND LE.CACT_ID = ? ";
            lParams.add(new Long(voFilter.getCactId() ));
        }

        dTmp = voFilter.getImporte();
        if (dTmp != 0) {
            if (voFilter.getImporteFinal() > 0) {
                lParams.add(new Double(dTmp));
                lParams.add(new Double(voFilter.getImporteFinal()));
                sSQL += " AND DS.TOTAL_DUE BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND DS.TOTAL_DUE = ?";
                lParams.add(new Double(dTmp));
            }
        }
        if (voFilter.getPaymentFreqId() > 0) {
            sSQL += "AND CU.PAYMENT_FREQ_ID = ? ";
            lParams.add(new Long(voFilter.getPaymentFreqId()));
        }
        if (voFilter.getCacId() >= 0) {
            sSQL += "AND A.CAC_ID = ? ";
            lParams.add(new Long(voFilter.getCacId()));
        }
        if(getRezagoSnQuejas()){
           sSQL += "AND NOT EXISTS (SELECT 1 FROM COMPLAINTS COMP \n" + 
                                    "WHERE 1=1 " +
                                    "AND COMP.CMPLS_STATUS IN(?,?)  \n" + 
                                    "AND COMP.ACC_ID = A.ACC_ID) ";
            lParams.add(Constants.LLAMADA_PENDIENTE);
            lParams.add(Constants.LLAMADA_AVANCES);
        }
        List rezagoCanId = getRezagoSnCacId();
        if(rezagoCanId.size() > 0){
            sSQL += "AND A.CAC_ID NOT IN (";
            int i=0;
            for(; i < rezagoCanId.size()-1; i++){
                sSQL += "?,";
                lParams.add(rezagoCanId.get(i));
            }
            sSQL += "?) ";
            lParams.add(rezagoCanId.get(i));         
        }

        sSQL += " order by LOCALIZACION) WHERE ROWNUM <=" + getMaxNumRegs();
        try {

            for (Iterator i = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(WorkOrderVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    private static final String GET_MAX_NUM_REGS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_NUM_REGS'";

    /**
     * Busca en la tabla de Parametros Generales el MAX_NUM_REGS
     * 
     * @return regresa el valor del MAX_NUM_REGS
     */
    public static int getMaxNumRegs() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MAX_NUM_REGS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_NUM_REGS", e);
        }

        return (int)valor;
    }
    
    private static final String GET_REZAGO_SN_QUEJAS = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'REZAGO_SN_QUEJAS'";

    /**
     * Busca en la tabla de Parametros Generales el REZAGO_SN_QUEJAS
     * 
     * @return regresa el valor del REZAGO_SN_QUEJAS
     */
    public static boolean getRezagoSnQuejas() {
        String valor = "";
        try {
            List lTmp = 
                DataAccessObject.select(GET_REZAGO_SN_QUEJAS, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor =(String)hmTmp.get("VALUE");
            log.error("REZAGO_SN_QUEJAS= " + valor);
            if(valor.equals("TRUE")){
                log.error("REZAGO_SN_QUEJAS= " + valor);
                return true;
            }else if(valor.equals("FALSE")){
                log.error("REZAGO_SN_QUEJAS= " + valor);
                return false;
            }else{
                log.error("REZAGO_SN_QUEJAS= " + valor);
                return false;
            }          
           
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_NUM_REGS", e);
        } 
        
        return false;
    }
    
    private static final String GET_REZAGO_SIN_CACID = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'REZAGO_SIN_CACID'";

    /**
     * Busca en la tabla de Parametros Generales el REZAGO_SIN_CACID
     * 
     * @return regresa el valor del REZAGO_SIN_CACID
     */
    public static List getRezagoSnCacId() {
        String valor = "";
        List canId = new ArrayList();
        try {
            List lTmp = 
                DataAccessObject.select(GET_REZAGO_SIN_CACID, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor =(String)hmTmp.get("VALUE");
            log.error("REZAGO_SIN_CACID= " + valor);
            if(!valor.trim().equals("") && !valor.trim().equals("0")){
                log.error("REZAGO_SIN_CACID= " + valor);
                StringTokenizer sTmp = new StringTokenizer(valor,",");
                while(sTmp.hasMoreTokens()){
                    String aux = sTmp.nextToken().trim();
                    if(!aux.equals("")){
                        canId.add(new Long(aux));
                    }                    
                }
            }else{
                canId.add(new Long(0));
            }
            log.error("REZAGO_SIN_CACID= " + valor);
           
        } catch (Exception e) {
            log.error("Error al obtener el REZAGO_SIN_CACID", e);
            return canId;
        }    
        
        return canId;
    }
    
    
    

    private static final String VALIDA_ORDEN_TRABAJO = 
        "SELECT ACC_ID FROM WORK_ORDER WHERE WO_TYPE = ? AND WO_STATUS NOT IN (?,?) AND ACC_ID IN ";

    public static void validaAltaCortesReconexiones(List lAccVal, 
                                                    List lNoValMismoTipo, 
                                                    List lNoValOtroTipo, 
                                                    String tipoOrden, 
                                                    Connection con) throws SCAException, 
                                                                           SQLException {
        String sSQL = VALIDA_ORDEN_TRABAJO + "( ";
        List lParams = new ArrayList();
        //Valido el tipo de orden para buscar que no tenga una orden pendiente de terminar
        if (tipoOrden.equals(Constants.ORDEN_TRABAJO_CORTE))
            lParams.add(Constants.ORDEN_TRABAJO_CORTE);
        else
            lParams.add(Constants.ORDEN_TRABAJO_RECONEXION);
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.CANCELADA);
        sSQL += anadeElementos(lAccVal, lParams) + " )";
        //Busco las cuentas que no sean validas y pertenezcan al mismo tipo de orden
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            String cuenta = 
                String.valueOf(((Double)((HashMap)it.next()).get("ACC_ID")).longValue());
            int i = 0;
            for (i = 0; i < lAccVal.size(); i++) {
                if (cuenta.equals(lAccVal.get(i))) {
                    lNoValMismoTipo.add(lAccVal.get(i));
                    lAccVal.remove(i);
                    break;
                }
            }
        }
        //Valido el tipo de orden para buscar que no tenga una orden pendiente de terminar del caso contrario
        //(si es conexion que no tenga pendiente una reconexion y viceversa)
        //Limpio y reinicializo las variables sSQL y lParams para la siguiente busqueda
        if (lAccVal.size() > 0) {
            sSQL = VALIDA_ORDEN_TRABAJO + "( ";
            lParams = new ArrayList();
            if (tipoOrden.equals(Constants.ORDEN_TRABAJO_CORTE))
                lParams.add(Constants.ORDEN_TRABAJO_RECONEXION);
            else
                lParams.add(Constants.ORDEN_TRABAJO_CORTE);
            lParams.add(Constants.TERMINADA);
            lParams.add(Constants.CANCELADA);
            sSQL += anadeElementos(lAccVal, lParams) + " )";
            //Busco las cuentas que no sean validas y pertenezcan al mismo tipo contrario de orden
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                String cuenta = 
                    String.valueOf(((Double)((HashMap)it.next()).get("ACC_ID")).longValue());
                int i = 0;
                for (i = 0; i < lAccVal.size(); i++) {
                    if (cuenta.equals(lAccVal.get(i))) {
                        lNoValOtroTipo.add(lAccVal.get(i));
                        lAccVal.remove(i);
                        break;
                    }
                }
            }
        }
    }

    public static void validaAltaInstalacionDL(List lAccVal, 
                                               List lNoValMismoTipo, 
                                               Connection con) throws SCAException, 
                                                                      SQLException {
        String sSQL = VALIDA_ORDEN_TRABAJO + "( ";
        List lParams = new ArrayList();
        lParams.add(Constants.ORDEN_TRABAJO_INSTALACION_DL);
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.CANCELADA);
        sSQL += anadeElementos(lAccVal, lParams) + " )";
        //Busco las cuentas que no sean validas
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            String cuenta = 
                String.valueOf(((Double)((HashMap)it.next()).get("ACC_ID")).longValue());
            int i = 0;
            for (i = 0; i < lAccVal.size(); i++) {
                if (cuenta.equals(lAccVal.get(i))) {
                    lNoValMismoTipo.add(lAccVal.get(i));
                    lAccVal.remove(i);
                    break;
                }
            }
        }
    }

    private static final String VALIDA_ACC_CORTES = 
        "SELECT ACC_ID, PIPE_STATUS FROM ACCOUNTS WHERE 1=1 " + 
        "AND (CAC_ID IN (?,?,?,?) " +
        "    OR PIPE_STATUS = ? " + 
        "    OR ACC_ID IN  (SELECT ACC_ID " + 
        "                FROM CONDITIONAL " + "                WHERE 1=1 " + 
        "                AND TRUNC(SYSDATE) >= TRUNC(CREATED_DATETIME) " + 
        "                AND TRUNC(SYSDATE) <= TRUNC(COND_END_DATE)) " + 
        "    OR ACC_ID IN (SELECT ACC_ID " + 
        "                FROM CONDITIONINGS " + "                WHERE 1=1 " + 
        "                AND TRUNC(SYSDATE) >= TRUNC(CREATED_DATETIME) " + 
        "                AND TRUNC(SYSDATE) <= TRUNC(CDT_DATE))) " + 
        "AND ACC_ID IN ";

    public static void validaAccCortes(List lAccVal, List lNoCorte, List lCortada,
                                       Connection con) throws SCAException, 
                                                              SQLException {
        String sSQL = VALIDA_ACC_CORTES + "( ";
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.CAC_ID_NO_PASA_A_CORTES));
        lParams.add(new Long(Constants.CAC_ID_NO_CORTE_NO_RECIBOS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));
        lParams.add(new Long( Constants.STATUS_DISPOSITIVO_CORTADO ));
        sSQL += anadeElementos(lAccVal, lParams) + " )";
        //Busco las cuentas que no sean validas
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            String cuenta = String.valueOf(((Double)( hmTmp ).get("ACC_ID")).longValue());
            long pipeStatus = ((Double)hmTmp.get("PIPE_STATUS")).longValue() ;
            int i = 0;
            for (i = 0; i < lAccVal.size(); i++) {
                if (cuenta.equals(lAccVal.get(i))) {
                    if(pipeStatus == Constants.STATUS_DISPOSITIVO_CORTADO )
                        lCortada.add(lAccVal.get(i));
                    else
                        lNoCorte.add(lAccVal.get(i));
                    lAccVal.remove(i);   
                    break;
                }
            }
        }
    }

    public static String anadeElementos(List lAcc, List lParams) {
        String sRet = "";
        for (Iterator it = lAcc.iterator(); it.hasNext(); ) {
            sRet += "?";
            lParams.add(it.next());
            if (it.hasNext())
                sRet += ",";
        }
        return sRet;
    }

    public static WorkOrderVO getOrder(String pk) throws SCAException {
        WorkOrderVO doTmp = new WorkOrderVO();
        doTmp.buildPk(pk);
        WorkOrderVO voRet = null;
        try {
            voRet = getOrderRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    public static WorkOrderDO getOrder(WorkOrderDO doFilter) throws SCAException {
        WorkOrderDO doRet = null;
        try {
            doRet = getOrderRow(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    private static final String ORDER_REZAGO_VO_SQL =

        "SELECT WO.WO_ID,WO.ACC_ID,(C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME) AS TITULAR, " + 
        "(L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||' COL. '||CRZ.RZN_NAME|| ' ' || L.LOT_ORIENT) AS DIRECCION, " + 
        "(DECODE(LENGTH(SS.SUB_ID),1,'0'||SS.SUB_ID,SS.SUB_ID) || '-' || DECODE(LENGTH(S.SEC_ID),1,'0'||S.SEC_ID,S.SEC_ID) || '-' || L.LOT_BLOCK || '-' || L.LOT_LOT || '-' ||L.LOT_FRACTION) AS LOCALIZACION, " + 
        "WO.WO_STATUS,NVL((SELECT DS.DUE_MONTHS FROM DUE_SYSTEM1 DS WHERE DS.ACC_ID = A.ACC_ID),0) DUE_MONTHS,WO.CAPTURE_DATE,WO.PRINTING_DATE,WO.WO_DATE, " + 
        "WO.PIPE_LOCATION,WO.WO_APPLICANT,WO.LECTURE,WO.PIPE_STATUS,WO.DMT_ID,WO.PIPE_MATERIAL,WO.WO_COMMENTS,WO.WO_TYPE,WO.DEV_ID,WO.REALIZATION_DATE,CLD.DEV_DESCRIPTION,CD.DMT_DESCRIPTION, " + 
        "WO.CLOSED_VALVE_COMMENT, WO.PADLOCKED_COMMENT, WO.METER_REMOVAL_COMMENT, WO.OTHER_COMMENTS_FLAG, WO.OTHER_COMMENTS, WO.WO_CANCELLATION_COMMENT, RCW.RCAN_WO_NAME AS RAZON " + 
        "FROM WORK_ORDER WO " + 
        "INNER JOIN ACCOUNTS   A ON (WO.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN CLIENTS    C ON (A.CLN_ID = C.CLN_ID) " + 
        "INNER JOIN LOTS       L ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN SUBSYSTEM SS ON (SS.SUB_ID = L.SUB_ID) " + 
        "INNER JOIN SECTORS    S ON (S.SEC_ID = L.SEC_ID) " +
        "LEFT JOIN REASON_CANCELLATION_WO RCW ON (WO.RCAN_WO_ID = RCW.RCAN_WO_ID) " +
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) " + 
        "LEFT  JOIN CAT_LIMITER_DEVICES CLD ON (WO.DEV_ID = CLD.DEV_ID) " + 
        "LEFT  JOIN CAT_DIAMETER CD ON (WO.DMT_ID = CD.DMT_ID)";

    public static WorkOrderVO getOrderRow(WorkOrderDO doFilter) throws SQLException {
        WorkOrderVO voRet = null;
        HashMap hmFilter = do2hmFilter(doFilter);
        List lTmp = DataAccessObject.select(ORDER_REZAGO_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (WorkOrderVO)WorkOrderVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        WorkOrderDO doTmp = (WorkOrderDO)doFilter;
        if (doTmp.getWoId() > 0)
            hmRet.put("WO.WO_ID", new Long(doTmp.getWoId()));
        return hmRet;
    }

    public static WorkOrderDO buildRowForUpdateOrder(DataObject doParam, 
                                                     long woType) throws SCAException {
        WorkOrderVO doRet = new WorkOrderVO();
        WorkOrderVO doRow = (WorkOrderVO)doParam;
        doRet.setLastUpdateUser(doRow.getLastUpdateUser());
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRet.setCaptureDate(dNow);
        doRet.setLastUpdateDateTime(dNow);
        if (doRow.getWoStatus() != null)
            doRet.setWoStatus(doRow.getWoStatus());
        if (doRow.getRealizationDate() != null)
            doRet.setRealizationDate(doRow.getRealizationDate());
        if (doRow.getWoComments() != null)
            doRet.setWoComments(doRow.getWoComments());
        if (woType == Constants.TIPO_ORDEN_CORTE || 
            woType == Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR) { //orden de corte o dispositivo
            if (doRow.getPipeLocation() > 0)
                doRet.setPipeLocation(doRow.getPipeLocation());
            if (doRow.getWoApplicant() != null)
                doRet.setWoApplicant(doRow.getWoApplicant());
            if (doRow.getLecture() > 0)
                doRet.setLecture(doRow.getLecture());
            if (doRow.getPipeDiameter() >= 0)
                doRet.setPipeDiameter(doRow.getPipeDiameter());
            if (doRow.getPipeMaterial() != null)
                doRet.setPipeMaterial(doRow.getPipeMaterial());
            if (doRow.getPipeStatus() > 0)
                doRet.setPipeStatus(doRow.getPipeStatus());
            if (doRow.getClosedValveComment()>0)
                doRet.setClosedValveComment(doRow.getClosedValveComment());
            if (doRow.getPadLockedComment() >0)
                doRet.setPadLockedComment(doRow.getPadLockedComment());
            if (doRow.getMeterRemovalComment() >0)
                doRet.setMeterRemovalComment(doRow.getMeterRemovalComment());
            if (doRow.getOtherCommentsFlag() >0)
                doRet.setOtherCommentsFlag(doRow.getOtherCommentsFlag());
            if (doRow.getOtherComments() != null)
                doRet.setOtherComments(doRow.getOtherComments());
            }
        else
            doRet.setWoDescription(Constants.WO_REZAGO_PAGO);
        
        if(woType != Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR){
            if (doRow.getClosedValveComment()>0)
                doRet.setClosedValveComment(doRow.getClosedValveComment());
            if (doRow.getPadLockedComment() >0)
                doRet.setPadLockedComment(doRow.getPadLockedComment());
            if (doRow.getMeterRemovalComment() >0)
                doRet.setMeterRemovalComment(doRow.getMeterRemovalComment());
            if (doRow.getOtherCommentsFlag() >0)
                doRet.setOtherCommentsFlag(doRow.getOtherCommentsFlag());
            if (doRow.getOtherComments() != null)
                doRet.setOtherComments(doRow.getOtherComments());
            if (doRow.getLecture() > 0)
                doRet.setLecture(doRow.getLecture());
            }
            
            
        if (woType == Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR) {
            if (doRow.getDevId() > 0)
                doRet.setDevId(doRow.getDevId());
        }
        return doRet;

    }

    private static final String CON_ID_LIMITER_DEVICES = 
        "SELECT CON_ID FROM CAT_LIMITER_DEVICES WHERE DEV_ID = ? ";

    public static long getConIdLimiterDevices(String devId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(devId));
        List lTmp = 
            DataAccessObject.select(CON_ID_LIMITER_DEVICES, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CON_ID")).longValue();
        } else
            return 0;
    }

    private static final String RTE_ID_ACCOUNT = 
        "SELECT RTE_ID FROM ACCOUNTS WHERE ACC_ID = ? ";

    public static long getRteIdAccount(String accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(accId));
        List lTmp = 
            DataAccessObject.select(RTE_ID_ACCOUNT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("RTE_ID")).longValue();
        } else
            return 0;
    }

    public static DataObject buildFilterForFindOrder(FormBase form) {
        AdmonRezagoForm forma = (AdmonRezagoForm)form;
        WorkOrderVO doRow = new WorkOrderVO();
        String sTmp = null;
        if ((sTmp = forma.getNOrden4e()) != null && sTmp.length() != 0)
            doRow.setWoId(Long.parseLong(sTmp));
        return doRow;
    }

    public static void insertAltaOrdenRezago(long accId, String userId, 
                                             Date fecha, long tipoOrden, 
                                             long locId, 
                                             String pay,Connection con, String localidad) throws SQLException {
        WorkOrderDO doRow = new WorkOrderDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setAccId(accId);
        doRow.setCreatedUser(userId);
        doRow.setCreatedDateTime(dNow);
        doRow.setLastUpdateUser(userId);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setWoDate(fecha);
        doRow.setWoStatus(Constants.POR_IMPRIMIR);
        doRow.setWoType(tipoOrden);
        doRow.setWoOrigin(locId);
        if(pay.equals("uno"))
            doRow.setWoDescription(Constants.WO_POR_PAGO);
        else{
            if(pay.equals("varios"))
                doRow.setWoDescription(Constants.WO_MULTIPLE_PAGO);
            else {
                if(pay.equals("cajaext"))
                    doRow.setWoDescription(Constants.WO_CAJA_EXTERNA_PAGO);  
                else
                    doRow.setWoDescription(Constants.WO_REZAGO_PAGO);
                }
            }
      // log.debug("FECHA:" + dNow + " || " + Constants.DATE_FORMAT.format(dNow));
        WorkOrderDAO.insert(doRow, con, localidad);
    }

    public static void altaOrdenReconexionVentanillas(long accId, 
                                                      String userId, 
                                                      long locId, Date fecha, 
                                                      String pay,Connection con, String localidad) throws SQLException {
        /*AccountsDO doRow = new AccountsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setPipeStatus(Constants.STATUS_DISPOSITIVO_LIMITADOR_NORMAL);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(userId);
        AccountsDO doFilter = new AccountsDO();
        doFilter.setAccId(accId);
        AccountsDAO.update(doRow, doFilter, con);*/
        if (validaAccOrden(accId, Constants.ORDEN_TRABAJO_RECONEXION, con)) {
            RezagoMngr.insertAltaOrdenRezago(accId, userId, fecha, 
                                             Constants.TIPO_ORDEN_RECONEXION, 
                                             locId,pay,con, localidad);
        }
        /*
         * El cargo se hace al terminar la orden de reconexion
        
        MovementsMngr.insertMovementAccount(accId, Constants.CON_ID_RECONEXION, 
                                            userId, con);
        */
    }
    
    public static void altaOrdenReconexion(long accId, 
                                                      String userId, 
                                                      long locId, Date fecha, 
                                                      String pay,Connection con, String localidad) throws SQLException {
        /*AccountsDO doRow = new AccountsDO();
        doRow.setPipeStatus(Constants.STATUS_DISPOSITIVO_LIMITADOR_NORMAL);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(userId);
        AccountsDO doFilter = new AccountsDO();
        doFilter.setAccId(accId);
        AccountsDAO.update(doRow, doFilter, con);*/
        if (validaAccOrden(accId, Constants.ORDEN_TRABAJO_RECONEXION, con)) {
            RezagoMngr.insertAltaOrdenRezago(accId, userId, fecha, 
                                             Constants.TIPO_ORDEN_RECONEXION, 
                                             locId,pay, con, localidad);
        }
        /*
         * El cargo se hace al terminar la orden de reconexion
        MovementsMngr.insertMovementAccount(accId, Constants.CON_ID_RECONEXION, 
                                            userId, con);
        */
    }

    public static boolean validaAccOrden(long accId, String tipoOrden, 
                                          Connection con) throws SQLException {
        String sSQL = VALIDA_ORDEN_TRABAJO + "( ? )";
        List lParams = new ArrayList();
        //Valido el tipo de orden para buscar que no tenga una orden pendiente de terminar
        lParams.add(tipoOrden);
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.CANCELADA);
        lParams.add(new Long(accId));
        //Busco las cuentas que no sean validas y pertenezcan al mismo tipo de orden
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            return false;
        }
        return true;
    }
    
    private static final String GET_ORDEN_TRABAJO = 
        "SELECT WO_ID FROM WORK_ORDER WHERE WO_TYPE = ? AND WO_STATUS NOT IN (?,?) AND ACC_ID IN ";

    public static void cancelaOrdenCorteVentanillas(long accId, String userId, Date dNow, 
                                                    Connection con, String localidad) throws SQLException {
        String sSQL = GET_ORDEN_TRABAJO + "( ? )";
        List lParams = new ArrayList();
        //Valido el tipo de orden para buscar que no tenga una orden pendiente de terminar
        lParams.add(Constants.ORDEN_TRABAJO_CORTE);
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.CANCELADA);
        lParams.add(new Long(accId));
        //Busco las cuentas que no sean validas y pertenezcan al mismo tipo de orden
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, con, new ConnectorVO(localidad)).iterator(); 
             it.hasNext(); ) {
            WorkOrderDO doFilter = new WorkOrderDO();
            doFilter.setWoId(((Double)((HashMap)it.next()).get("WO_ID")).longValue());
            WorkOrderDO doRow = new WorkOrderDO();
            doRow.setWoStatus(Constants.CANCELADA);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setLastUpdateUser(userId);
            WorkOrderDAO.update(doRow, doFilter, con, localidad);
        }
    }
    
    private static final String DELETE_CASH_EXTERN_WORK_ORDER = 
    "DELETE FROM CASH_EXTERN_WORK_ORDER WHERE FILE_NAME=? AND NUMBER_PROCESS=?";    

    public static void deleteCashExternWorkOrder(String fileName, long numberProcess,
                                        Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(fileName));
        lParams.add(new Long(numberProcess));
        int i = DataAccessObject.executeUpdate(DELETE_CASH_EXTERN_WORK_ORDER, lParams, con, new ConnectorVO());
        log.debug("Numero de delets en CashCExtern Work Order: " + i);
    }
    
    private static final String GET_PROCESS_CASH_EXTERN_WORK_ORDER = 
        "SELECT SEQ_EXT_CASH_FILE_PIPE_STATUS.NEXTVAL FROM DUAL";
    
    public static long getProcessInvoiceCashExternWorkOrder(Connection conGlobal) throws SQLException {
        List lTmp = DataAccessObject.select(GET_PROCESS_CASH_EXTERN_WORK_ORDER, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    
    private static final String INSERT_CASH_EXTERN_WORK_ORDER = 
    "INSERT INTO CASH_EXTERN_WORK_ORDER(ACC_ID,FILE_NAME,NUMBER_PROCESS) VALUES (?,?,?)";    
    
    public static void insertsCashExternWorkOrder(List lPaysDO,String fileName, long numberProcess, Connection con)throws SQLException {
        int i =0;
        for(Iterator it = lPaysDO.iterator(); it.hasNext();){
            List lParams = new ArrayList();
            PaysDO doTmp = (PaysDO)it.next();
            if(doTmp.getAccId()>0){//es una cuenta
                 lParams.add(new Long(doTmp.getAccId()));
                 lParams.add(new String(fileName));
                 lParams.add(new Long(numberProcess));
                 i += DataAccessObject.executeUpdate(INSERT_CASH_EXTERN_WORK_ORDER, lParams, con, new ConnectorVO());
            }
        }
        log.debug("Numero de inserts en CashCExtern Work Order: " + i);
    }

    //public static final String GET_PIPE_STATUS_ACC = 
    //    "SELECT ACC_ID, PIPE_STATUS FROM ACCOUNTS WHERE ACC_ID IN ";
        
    /*public static List getPipeStatusAcc(List lPaysDO, Connection con)throws SQLException {
        List lRet = new ArrayList();
        String sSQL = GET_PIPE_STATUS_ACC + "( ";
        List lAccId = new ArrayList();
        for(Iterator it = lPaysDO.iterator(); it.hasNext();){
            PaysDO doTmp = (PaysDO)it.next();
            if(doTmp.getAccId()>0){//es una cuenta
                //lAccId.add(new Long(((PaysDO)it.next()).getAccId()));
                lAccId.add(new Long(doTmp.getAccId()));
            }
        }
        
        List lParams = new ArrayList();
        if(lAccId.size()>0){
            sSQL += anadeElementos(lAccId, lParams) + " )";
            for(Iterator it = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                lRet.add( AccountsDO.buildFromDO( (HashMap)it.next()) );
            }
        }
        return lRet;
    }*/
    
    public static final String GET_PIPE_STATUS_ACC = 
        "SELECT A.ACC_ID, A.PIPE_STATUS \n" + 
        "FROM ACCOUNTS A, CASH_EXTERN_WORK_ORDER B\n" + 
        "WHERE A.ACC_ID = B.ACC_ID AND B.FILE_NAME=? AND B.NUMBER_PROCESS=? GROUP BY A.ACC_ID, A.PIPE_STATUS ";
    
    public static List getPipeStatusAcc(String fileName,long numberProcess, Connection con)throws SQLException {
        List lRet = new ArrayList();
        String sSQL = GET_PIPE_STATUS_ACC;
        List lParams = new ArrayList();
        lParams.add(new String(fileName));
        lParams.add(new Long(numberProcess));
        for(Iterator it = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            lRet.add( AccountsDO.buildFromDO( (HashMap)it.next()) );
        }
        return lRet;
    }
    
    public static final String GET_PIPE_STATUS_ACC_CCS = 
        "SELECT A.ACC_ID, A.PIPE_STATUS \n" + 
        "FROM ACCOUNTS A\n" + 
        "WHERE A.ACC_ID IN ";
    
    public static AccountsDO getPipeStatus(long accId, Connection con)throws SQLException {
        String sSQL = GET_PIPE_STATUS_ACC_CCS + "( ? )";
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        for(Iterator it = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            return (AccountsDO)AccountsDO.buildFromDO( (HashMap)it.next());
        }
        return null;
    }

    public static String printWorkOrder(List wo_id, UserSession user, 
                                  Connection con) throws SQLException {

        long seq;
        String sTmp = "";
        sTmp = "USER_ID=" + user.getUserId();
        List lParam = new ArrayList();
        try {
            int resTmp = 0;
            boolean band = true;
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));
            resTmp = DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, new ConnectorVO());
            for (Iterator i = wo_id.iterator(); i.hasNext() && band; ) {
                List lParams2 = new ArrayList();
                lParams2.add(new Long(i.next().toString()));
                lParams2.add(new Long(seq));
                int res = DataAccessObject.executeUpdate(INSERT_KEY_VALUES, lParams2, con, new ConnectorVO());
                if (res == 0) {
                    band = false;
                }
            }
            if (band && resTmp == 1) {
                con.commit();
            } else {
                con.rollback();
            }

        } catch (SQLException e) {
            throw e;
        }

        return Long.toString(seq);
    }
    
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    private static final String INSERT_KEY_VALUES = 
        "INSERT INTO REPORT_KEY_VALUES (KEY_VALUE, DTR_ID) VALUES (?, ?)";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }
    
    private static final String ORDEN_TERMINADA_PDA =
        "UPDATE WORK_ORDER SET WO_STATUS = ?, LAST_UPDATE_DATETIME = ?, LAST_UPDATE_USER= ?, REALIZATION_DATE = ?, " +
        "WO_APPLICANT = (SELECT USER_ID FROM READERS WHERE RDR_ID = ?) " +
        "WHERE WO_STATUS = ? AND WO_ID IN ";
        
    private static final String ORDEN_NO_TERMINADA_PDA =
        "UPDATE WORK_ORDER SET WO_STATUS = ?, LAST_UPDATE_DATETIME = ?, LAST_UPDATE_USER= ? " +
        "WHERE WO_STATUS = ? AND WO_ID IN ";
    
    public static void confirmaCorteReconexion(List lOrdenTerm, List lOrdenNoTerm, Date dNow, Date woDate, String userId, long lectId, Connection con,HttpServletRequest request)throws SQLException{
        
        /*
        if(lOrdenTerm != null && lOrdenTerm.size() > 0){
            String sWoUpdate = "";
            List lParams = new ArrayList();
            lParams.add(Constants.TERMINADA);
            lParams.add(dNow);
            lParams.add(userId);
            lParams.add(woDate);
            lParams.add(new Long(lectId));
            for(int i=0; i < lOrdenTerm.size(); i++){
                if(!sWoUpdate.equals(""))
                    sWoUpdate += ",";
                sWoUpdate += "?";
                lParams.add(lOrdenTerm.get(i));
            }
            String sSQL = ORDEN_TERMINADA_PDA + "(" + sWoUpdate + ")";
            DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        }
        if(lOrdenNoTerm != null && lOrdenNoTerm.size() > 0){
            String sWoUpdate = "";
            List lParams = new ArrayList();
            lParams.add(Constants.POR_IMPRIMIR);
            lParams.add(dNow);
            lParams.add(userId);
            for(int i=0; i < lOrdenNoTerm.size(); i++){
                if(!sWoUpdate.equals(""))
                    sWoUpdate += ",";
                sWoUpdate += "?";
                lParams.add(lOrdenNoTerm.get(i));
            }
            String sSQL = ORDEN_NO_TERMINADA_PDA + "(" + sWoUpdate + ")";
            DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        }*/
        
        for(Iterator it = lOrdenTerm.iterator(); it.hasNext();){
            HashMap hmTmp = (HashMap)it.next();
            String sWoUpdate = "";
            List lParams = new ArrayList();
            lParams.add(Constants.TERMINADA);
            lParams.add(dNow);
            lParams.add(userId);
            lParams.add(woDate);
            lParams.add(new Long(lectId));
            lParams.add(Constants.EN_CAMPO);
            sWoUpdate += "?";
            lParams.add(hmTmp.get("woId"));
            String sSQL = ORDEN_TERMINADA_PDA + "(" + sWoUpdate + ")";
            log.debug(" CHECA EL RESULTADO "+sSQL);
            int i = DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
            if(i != 0){
                MovementsDO doMov = new MovementsDO();
                try {
                /////// actualizacion del campo pipe_status ordenes terminadas
                AccountsDO doRowAcc = new AccountsDO();
                long woType=0;
                if( ((String)hmTmp.get("orden")).equals(Constants.CORTE))
                    woType = Long.parseLong(Constants.ORDEN_TRABAJO_CORTE);
                if( ((String)hmTmp.get("orden")).equals(Constants.RECONEXION))
                    woType = Long.parseLong(Constants.ORDEN_TRABAJO_RECONEXION);
                doRowAcc = buildRowForUpdateAccount(request,woType);
                AccountsDO doFilterAcc = new AccountsDO();
                doFilterAcc.setAccId(((Long)hmTmp.get("accId")).longValue());
                if (doRowAcc != null)
                    AccountsDAO.update(doRowAcc, doFilterAcc, con);
                ///////                
                doMov.setAccId(((Long)hmTmp.get("accId")).longValue());
                if( ((String)hmTmp.get("orden")).equals(Constants.CORTE))
                    doMov.setConId(Constants.CON_CORTE);
                if( ((String)hmTmp.get("orden")).equals(Constants.RECONEXION))
                    doMov.setConId(Constants.CON_RECONEXION);
                    MovementsMngr.buildMovement(doMov, false);
                } catch (Exception e) {
                    throw new SQLException("Exception: " + e.getMessage());
                }
                MovementsDAO.insert(doMov, con);
            }
        }
        if(lOrdenNoTerm != null && lOrdenNoTerm.size() > 0){
            String sWoUpdate = "";
            List lParams = new ArrayList();
            lParams.add(Constants.CANCELADA);
            lParams.add(dNow);
            lParams.add(userId);
            lParams.add(Constants.EN_CAMPO);
            for(int i=0; i < lOrdenNoTerm.size(); i++){
                if(!sWoUpdate.equals(""))
                    sWoUpdate += ",";
                sWoUpdate += "?";
                HashMap hmTmp = (HashMap)lOrdenNoTerm.get(i);
                lParams.add(hmTmp.get("woId"));
            }
            String sSQL = ORDEN_NO_TERMINADA_PDA + "(" + sWoUpdate + ")";
            DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        }
    }
    
    private static AccountsDO buildRowForUpdateAccount(HttpServletRequest request, 
                                                long woType) throws SCAException,SQLException {
        AccountsDO doRow = new AccountsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setLastUpdateDateTime(dNow);
        if (woType == Constants.TIPO_ORDEN_CORTE)
            doRow.setPipeStatus(Constants.STATUS_DISPOSITIVO_CORTADO);
        else {
            if (woType == Constants.TIPO_ORDEN_RECONEXION)
                doRow.setPipeStatus(Constants.STATUS_DISPOSITIVO_LIMITADOR_NORMAL);
        }
        return doRow;
    }
    
    public static UserSession getUser(HttpServletRequest request) {
        HttpSession session = request.getSession();
        return (UserSession)session.getAttribute("session.user");
    }
    
    
    private static final String VALIDA_ACC_RECONEXIONES = 
    "SELECT ACC_ID FROM ACCOUNTS \n" + 
    " WHERE 1=1\n" + 
    "   AND PIPE_STATUS = ?\n" + 
    "   AND ACC_ID IN  ";
    
    public static void validaAccReconexiones(List lAccVal, List lConectada,
                                       Connection con) throws SCAException, 
                                                              SQLException {
        String sSQL = VALIDA_ACC_RECONEXIONES + "( ";
        List lParams = new ArrayList();
        lParams.add(new Long( Constants.STATUS_DISPOSITIVO_LIMITADOR_NORMAL ));
        sSQL += anadeElementos(lAccVal, lParams) + " )";
        //Busco las cuentas que no sean validas
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            String cuenta = String.valueOf(((Double)( hmTmp ).get("ACC_ID")).longValue());
            int i = 0;
            for (i = 0; i < lAccVal.size(); i++) {
                if (cuenta.equals(lAccVal.get(i))) {
                    lConectada.add(lAccVal.get(i));
                    lAccVal.remove(i);   
                    break;
                }
            }
        }
    }
    
    private static final String VALIDA_ACC_APLAZADAS__PART1 =
          "with accs as(\n" + 
          "    select a.acc_id, l.lot_id, l.sub_id, l.sec_id from accounts a,\n" + 
          "    lots l\n" + 
          "    where 1=1\n" + 
          "    and a.lot_id = l.lot_id\n" + 
          "    and a.acc_id in ( ";
          
      private static final String VALIDA_ACC_APLAZADAS__PART2 =
          ")\n" + 
          "), MAX_PERIOD as (\n" + 
          "    select accs.acc_id, cp.ccc_period LAST_INVOICE_PERIOD, ccc.CCC_DUE_DATE F_VENCIMIENTO from current_period cp, accs, cat_commercial_calendar ccc\n" + 
          "    where 1=1\n" + 
          "    and accs.sub_id = cp.SUB_ID\n" + 
          "    and accs.sec_id = cp.sec_id\n" + 
          "    and ccc.sub_id = accs.sub_id\n" + 
          "    and ccc.sec_id = accs.sec_id\n" + 
          "    and ccc.CCC_PERIOD = cp.ccc_period\n" + 
          "    union\n" + 
          "    select accs.acc_id, pp.CCC_PERIOD_ANT, ccc.CCC_DUE_DATE F_VENCIMIENTO from previous_period pp, accs, cat_commercial_calendar ccc\n" + 
          "    where 1=1\n" + 
          "    and accs.sub_id = pp.SUB_ID\n" + 
          "    and accs.sec_id = pp.sec_id\n" + 
          "    and ccc.sub_id = accs.sub_id\n" + 
          "    and ccc.sec_id = accs.sec_id\n" + 
          "    and ccc.CCC_PERIOD = pp.ccc_period_ant\n" + 
          "), datos as (\n" + 
          "SELECT  MP.ACC_ID, TRUNC(sysdate) F_PAGO, HD.HDEF_DEFERMENT_DATE F_APLAZAMIENTO, MP.F_VENCIMIENTO,\n" + 
          "        RANK () OVER (PARTITION BY mp.acc_id ORDER BY HDEF_PERIOD DESC) orden\n" + 
          "        FROM MAX_PERIOD MP LEFT JOIN HIS_DEFERMENT HD \n" + 
          "            ON MP.ACC_ID = HD.ACC_ID \n" + 
          "            AND MP.LAST_INVOICE_PERIOD = HD.HDEF_PERIOD\n" + 
          "    WHERE 1=1\n" + 
          "        AND HDEF_STATUS = ?\n" + 
          ")\n" + 
          "SELECT acc_id,\n" + 
          "    CASE\n" + 
          "        WHEN F_APLAZAMIENTO IS NOT NULL\n" + 
          "        THEN F_APLAZAMIENTO - F_PAGO\n" + 
          "        ELSE NVL(F_VENCIMIENTO,F_PAGO) - F_PAGO\n" + 
          "    END DIAS_GRACIA\n" + 
          "FROM datos\n" + 
          "where 1=1\n" + 
          "and datos.orden = 1";
    
    public static void validaAccAplazadas(List lAccVal, List lAplazada,
                                       Connection con) throws SCAException, 
                                                              SQLException {
        String sSQL = VALIDA_ACC_APLAZADAS__PART1;
        List lParams = new ArrayList();
        sSQL += anadeElementos(lAccVal, lParams) + VALIDA_ACC_APLAZADAS__PART2;
        lParams.add( Constants.CONCEDIDO );
        //Busco las cuentas que no sean validas
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            HashMap hmTmp = (HashMap)it.next();
            String cuenta = String.valueOf(((Double)( hmTmp ).get("ACC_ID")).longValue());
            double diasGracia = ((Double)hmTmp.get("DIAS_GRACIA")).doubleValue();
            int i = 0;
            for (i = 0; i < lAccVal.size(); i++) {
                if (cuenta.equals(lAccVal.get(i)) && diasGracia >= 0) {
                    lAplazada.add(lAccVal.get(i));
                    lAccVal.remove(i);   
                    break;
                }
            }
        }
    }
    private static final String REASON_CANCELLATION =
          "SELECT RCW.RCAN_WO_ID, RCW.RCAN_WO_NAME FROM REASON_CANCELLATION_WO RCW\n" + 
          "     WHERE 1=1\n" + 
          "     AND RCW.RCAN__WO_STATUS = ?";
    
    public static List reasonCancellationWO() throws SQLException {
    
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        for (Iterator i = 
             DataAccessObject.select(REASON_CANCELLATION, lParams, null, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(ReasonCancellationWODO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    public static int deleteOne(long woId, String sUser, Date dNow, String sWOCancelationCommet, long rcanWoId,
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            WorkOrderDO doRow = new WorkOrderDO();
            WorkOrderDO doFilter = new WorkOrderDO();
            doFilter.setWoId(woId);
            doRow.setLastUpdateUser(sUser);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setWoStatus(Constants.CANCELADA);
            doRow.setRcanWoId(rcanWoId);
            doRow.setWoCancellationComment(sWOCancelationCommet);
            iRet = WorkOrderDAO.update(doRow, doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
}
