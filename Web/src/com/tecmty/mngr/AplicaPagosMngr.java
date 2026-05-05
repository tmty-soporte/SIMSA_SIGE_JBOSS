package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisTicketDO;
import com.tecmty.db.bean.HisTicketVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PayDetailsDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.PaymentDetailsOuterDO;
import com.tecmty.db.bean.PaymentMasterDO;
import com.tecmty.db.bean.Payments2DO;
import com.tecmty.db.bean.PaymentsOuterDO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.HisTicketDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PayDetailsDAO;
import com.tecmty.db.dao.PayLocalizationsDAO;
import com.tecmty.db.dao.PaymentDetailsOuterDAO;
import com.tecmty.db.dao.PaymentMasterDAO;
import com.tecmty.db.dao.Payments2DAO;
import com.tecmty.db.dao.PaymentsOuterDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.util.NetVerifier;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class AplicaPagosMngr {
    private static Log log = LogFactory.getLog(AplicaPagosMngr.class);

    /**
     * Query que obtiene los Movimientos de un folio que no están pagados o que están parcialmente pagados.
     * Además los ordena por prioridad según el periodo y el concepto de cada movimiento
     * 
     */
    private static final String QUERY_FOLIO_MOVIMIENTOS_SQL = 
        "SELECT M.MOV_ID, M.ACC_ID, M.FOL_ID, M.CON_ID, M.MOV_DATE, M.MOV_APPLY_PERIOD, M.MOV_QUANTITY, " + 
        "       M.MOV_PRICE, M.MOV_SUBTOTAL, M.MOV_AMOUNT_DISCOUNT, M.MOV_AMOUNT_TAX1, M.MOV_PERCENT_TAX1, " + 
        "       M.MOV_AMOUNT_TAX2, M.MOV_PERCENT_TAX2, M.MOV_AMOUNT_TAX3, M.MOV_PERCENT_TAX3, M.HDISC_ID, " + 
        "       M.MOVS_ID, M.MOV_TOTAL, M.MOV_AMOUNT_PAID, M.MOV_SUBSIDY_AMOUNT " + 
        "FROM MOVEMENTS M " + 
        "    INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "    INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "WHERE " + "    1=1 " + "    AND M.FOL_ID= ?  " + 
        "    AND M.MOVS_ID IN (?,?) " + 
        "    AND M.MOV_AMOUNT_PAID < M.MOV_TOTAL " + "ORDER BY " + 
        "    M.MOV_APPLY_PERIOD ASC, " + "    CG.CONG_PRIORITY   ASC";

    /**
     * Query que obtiene los Movimientos de una cuenta que no están pagados o que están parcialmente pagados.
     * A este Query le falta un valor de comparación en una de las condiciones WHERE que se le será asignada 
     * posteriormente en una función, además de concatenarse el Query "QUERY_MOVIMIENTOS_ORDERBY_SQL" para tener el
     * Query final que será utilizado.|
     * 
     **/
    private static final String QUERY_MOVIMIENTOS_SQL =
        // AQUI SE PUEDE TOMAR OTRA OPCION "TD.LAST_DUE_PERIOD"
        //"--    INNER JOIN TOTAL_DUE TD ON ( M.ACC_ID = TD.ACC_ID) " + 
        "SELECT M.MOV_ID, M.ACC_ID, M.CON_ID, M.MOV_DATE, M.MOV_APPLY_PERIOD, \n" + 
        "       CP.CCC_PERIOD,\n" + 
        "       CASE \n" + 
        "            WHEN M.MOV_APPLY_PERIOD < CP.CCC_PERIOD\n" + 
        "                THEN 'NORMAL'\n" + 
        "            WHEN M.MOV_APPLY_PERIOD > CP.CCC_PERIOD\n" + 
        "                THEN 'ADELANTO'\n" + 
        "            WHEN M.MOV_APPLY_PERIOD = CP.CCC_PERIOD\n" + 
        "                THEN CASE\n" + 
        "                        WHEN HI.INVOICE_ID IS NOT NULL AND HM.MOV_ID IS NULL\n" + 
        "                            THEN 'NORMAL'\n" + 
        "                        WHEN HI.INVOICE_ID IS NOT NULL AND HM.MOV_ID IS NOT NULL\n" + 
        "                            THEN 'NORMAL'\n" + 
        "                        WHEN HI.INVOICE_ID IS NULL --AND HM.MOV_ID IS NULL\n" + 
        "                            THEN 'ADELANTO'\n" + 
        "                        ELSE\n" + 
        "                            'XXX'\n" + 
        "                     END\n" + 
        "            ELSE\n" + 
        "                'XXX'\n" + 
        "       END TIPO_SALDO, DECODE(HM.MOV_ID,NULL,'NO','SI') MOV_FACTURADO, HI.INVOICE_ID INVOICE_ID_ACTUAL, \n" + 
        "       1.MOV_QUANTITY, M.MOV_PRICE,  \n" + 
        "       M.MOV_SUBTOTAL, M.MOV_AMOUNT_DISCOUNT, M.MOV_AMOUNT_TAX1, M.MOV_PERCENT_TAX1, M.MOV_AMOUNT_TAX2,  \n" + 
        "       M.MOV_PERCENT_TAX2, M.MOV_AMOUNT_TAX3, M.MOV_PERCENT_TAX3, M.HDISC_ID, M.MOVS_ID, M.MOV_TOTAL,  \n" + 
        "       M.MOV_AMOUNT_PAID, M.MOV_SUBSIDY_AMOUNT  \n" + 
        "FROM   MOVEMENTS M  \n" + 
        "    INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID)  \n" + 
        "    INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)\n" + 
        "    INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID)\n" + 
        "    INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)\n" + 
        "    INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID)\n" + 
        "    LEFT JOIN HIS_MOVEMENTS HM ON (HM.MOV_ID = M.MOV_ID AND HM.INVOICE_PERIOD = M.MOV_APPLY_PERIOD AND HM.ACC_ID = M.ACC_ID AND HM.CANCELED IS NULL)\n" + 
        "    LEFT JOIN HIS_INVOICE HI ON (M.ACC_ID = HI.ACC_ID AND CP.CCC_PERIOD = HI.CCC_PERIOD)\n" + 
        "   WHERE 1=1\n";

    private static final String QUERY_MOVIMIENTOS_CLAUSULAS_WHERE =
        //"    AND M.MOV_APPLY_PERIOD <= TD.CURRENT_DUE_PERIOD " + 
        "AND M.MOVS_ID IN (?,?) AND CG.CONG_SYSTEM = ? " + 
        "   AND M.MOV_AMOUNT_PAID < M.MOV_TOTAL " + "ORDER BY " + 
        "    M.MOV_APPLY_PERIOD ASC, " + "    CG.CONG_PRIORITY   ASC";
    /*
    private static String QUERY_MOVIMIENTOS_SQL =
        "SELECT " + "    M.MOV_ID, " + "    M.ACC_ID, " + "    M.CON_ID, " +
        "    M.MOV_DATE, " + "    M.MOV_APPLY_PERIOD, " +
        "    M.MOV_QUANTITY, " + "    M.MOV_PRICE, " + "    M.MOV_SUBTOTAL, " +
        "    M.MOV_AMOUNT_DISCOUNT, " +
        "    M.MOV_AMOUNT_TAX1, " + "    M.MOV_PERCENT_TAX1, " +
        "    M.MOV_AMOUNT_TAX2, " + "    M.MOV_PERCENT_TAX2, " +
        "    M.MOV_AMOUNT_TAX3, " + "    M.MOV_PERCENT_TAX3, " +
        "    M.HDISC_ID, " +
        "    M.MOVS_ID, " + "    M.MOV_TOTAL, " +
        "    M.MOV_AMOUNT_PAID " + "FROM " + "    MOVEMENTS M " +
        "    INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " +
        "    INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " +
        "    INNER JOIN TOTAL_DUE TD ON ( M.ACC_ID = TD.ACC_ID) " + "WHERE " +
        "    1=1 " + "    AND M.ACC_ID= ?  " + "    AND M.MOVS_ID IN (?,?) " +
        "    AND CG.CONG_SYSTEM = ? " +
        "    AND M.MOV_AMOUNT_PAID < M.MOV_TOTAL " +
        "    AND M.MOV_APPLY_PERIOD <= "; // AQUI SE PEGARA LA LINEA "TD.LAST_DUE_PERIOD" O "TD.CURRENT_DUE_PERIOD"

         private static String QUERY_MOVIMIENTOS_ORDERBY_SQL =
             "ORDER BY " + "    M.MOV_APPLY_PERIOD ASC, " +
             "    CG.CONG_PRIORITY   ASC";*/


    /**
     * Busca los pagos existentes de una cuenta en la tabla de Pagos EMPRESA con estatus POR APLICAR, y los ordena 
     * por fecha.
     *
     */
    private static final String QUERY_PAGOS_EMPRESA_SQL = 
        "SELECT PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, " + 
        "FOL_ID, PAYMENT_STATUS, STORE_ID " + "FROM PAYMENTS " + 
        "WHERE ACC_ID = ? AND PAYMENT_STATUS = ? " + "ORDER BY PAYMENT_DATE";

    /*
     * Busca los pagos existentes de una cuenta en la tabla de Pagos Limpieza con estatus POR APLICAR, y los ordena
     * por fecha.
     *

    private static final String QUERY_PAGOS_LIMPIEZA_SQL =
        "SELECT PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, " +
        "PAYMENT_STATUS, STORE_ID, MOV_ID " + "FROM PAYMENTS2 " +
        "WHERE ACC_ID = ? AND PAYMENT_STATUS = ? " + "ORDER BY PAYMENT_DATE";
    */

    /**
     * Busca los pagos existentes de un folio en la tabla de Pagos EMPRESA con estatus POR APLICAR, y los ordena 
     * por fecha.
     * 
     */
    private static final String QUERY_PAGOS_FOLIOS_SQL = 
        "SELECT PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, " + 
        "FOL_ID, PAYMENT_STATUS, STORE_ID " + "FROM PAYMENTS " + 
        "WHERE FOL_ID = ? AND PAYMENT_STATUS = ? " + "ORDER BY PAYMENT_DATE";

    /**
     * Función que lleva a cabo la lógica de saldar EMPRESA.
     * Según los pagos ya existentes que dejaron saldo a favor, se buscan y comienzan a saldar Movimientos según su
     * prioridad.
     * Se genera un Detalle de Pago por cada cantidad ingresada a un Movimiento.
     * Se actualizan los Pagos, los Movimientos se ingresan a una Lista.
     * 
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     * 
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param cuenta número de cuenta que esta siendo procesada
     * @param voUser contiene los datos de la Cajera 
     * @param applyDiscounts Lista de Descuentos a aplicar
     * @param conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void SaldarEMPRESAVentanillas(List listMovs, String cuenta, 
                                                UsersVO voUser, 
                                                List applyDiscounts, 
                                                Connection conGlobal, String localidad) throws SQLException {
        List lPagos = findPaymentsEMPRESA(cuenta, conGlobal, localidad);
        log.debug("*** Pago de EMPRESA ***");
        Date dNow = new Timestamp(System.currentTimeMillis());
        for (Iterator i = lPagos.iterator(); i.hasNext(); ) {
            PaysDO doPayTmp = (PaysDO)i.next();
            PaysDO doPay = new PaysDO();
            doPay.setPayId(doPayTmp.getPayId());
            doPay.setPayAmount(doPayTmp.getPayAmount());
            doPay.setPayAmountApplied(doPayTmp.getPayAmountApplied());
            doPay.setPayStatus(doPayTmp.getPayStatus());
            PaysDO doPayFilter = new PaysDO();
            doPayFilter.setPayId(doPay.getPayId());
            int cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator(); 
                 j.hasNext() && (doPay.getPayAmount() != 
                                 doPay.getPayAmountApplied()); ) {
                MovementsDO doTmp = (MovementsDO)j.next();
                double total = 
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() != 
                    total) { //Si esta Saldado se lo salta
                    PayDetailsDO doPayDetail = new PayDetailsDO();
                    doCalculations(doPay, doPayDetail, doTmp, voUser, dNow);
                    PayDetailsDAO.insert(doPayDetail, conGlobal, localidad);
                    //FIXME checar el aplicar descuentos
                    if (doTmp.getHdiscId() > 0)
                        addToList(applyDiscounts, doTmp.getHdiscId());
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos
                } else
                    lMov.add(doTmp);
                cont++;
            }
            PaysDAO.update(doPay, doPayFilter, conGlobal);
            //Copia los cambios de los movimientos
            refreshMovements(listMovs, lMov, cont);
        }
    }

    /**
     * Función que lleva a cabo la lógica de saldar EMPRESA.
     * Según los pagos que acaban de ser generados, comienzan a saldar Movimientos según su prioridad.
     * Se ingresa en una Lista un Detalle de Pago por cada cantidad ingresada a un Movimiento.
     * Se actualizan los Pagos y Movimientos y se ingresan a una lista respectivamente.
     * 
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     * 
     * @param listPays contiene los Pagos que acaban de ser generados
     * @param listDetails contiene los Detalles de Pagos generados
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser contiene los datos de la Cajera 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void SaldarEMPRESAVentanillas(List listPays, 
                                                List listDetails, 
                                                List listMovs, UsersVO voUser, 
                                                List applyDiscounts, 
                                                Date dDate) throws SQLException {
        log.debug("*** Pago de EMPRESA ***");
        List lRetP = new ArrayList();
        Date dNow = new Date();
        if (dDate == null)
            dNow = new Timestamp(System.currentTimeMillis());
        else
            dNow = dDate;
        for (Iterator i = listPays.iterator(); i.hasNext(); ) {
            PaysDO doPay = (PaysDO)i.next();
            int cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator(); 
                 j.hasNext() && (doPay.getPayAmount() != 
                                 doPay.getPayAmountApplied()); ) {
                MovementsDO doTmp = (MovementsDO)j.next();
                double total = 
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() != 
                    total) { //Si esta Saldado se lo salta
                    PayDetailsDO doPayDetail = new PayDetailsDO();
                    doCalculations(doPay, doPayDetail, doTmp, voUser, dNow);
                    if (doPayDetail.getPaydetAmountApplied() != 
                        0) //Agregado por Salvador Moreno 08/07/2008
                        listDetails.add(doPayDetail); //Añade Detalles de Pago
                    //FIXME checar el aplicar descuentos
                    if (doTmp.getHdiscId() > 0)
                        addToList(applyDiscounts, doTmp.getHdiscId());
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos
                } else
                    lMov.add(doTmp);
                cont++;

            }
            lRetP.add(doPay);
            refreshMovements(listMovs, lMov, cont);
        }
        listPays = lRetP;
    }

    /**
     * Función que lleva a cabo la lógica de saldar EMPRESA.
     * Según los pagos ya existentes que dejaron saldo a favor, se buscan y comienzan a saldar Movimientos según su
     * prioridad.
     * Se genera un Detalle de Pago por cada cantidad ingresada a un Movimiento.
     * Se actualizan los Pagos, los Movimientos se ingresan a una Lista.
     * 
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     * 
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param cuenta número de cuenta que esta siendo procesada
     * @param voUser contiene los datos de la Cajera 
     * @param conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void SaldarEMPRESA(List listMovs, String cuenta, 
                                     UsersVO voUser, Connection conGlobal, 
                                     Date fecha, String localidad) throws SQLException {
        List lPagos = findPaymentsEMPRESA(cuenta, conGlobal, localidad);
        log.debug("*** Pago de EMPRESA ***");
        for (Iterator i = lPagos.iterator(); i.hasNext(); ) {
            PaysDO doPayTmp = (PaysDO)i.next();
            PaysDO doPay = new PaysDO();
            doPay.setPayId(doPayTmp.getPayId());
            doPay.setPayAmount(doPayTmp.getPayAmount());
            doPay.setPayAmountApplied(doPayTmp.getPayAmountApplied());
            doPay.setPayStatus(doPayTmp.getPayStatus());
            PaysDO doPayFilter = new PaysDO();
            doPayFilter.setPayId(doPay.getPayId());
            int cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator(); 
                 j.hasNext() && (doPay.getPayAmount() != 
                                 doPay.getPayAmountApplied()); ) {
                MovementsVO voTmp = (MovementsVO)j.next();
                MovementsDO doTmp = voTmp;
                double total = 
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() != 
                    total) { //Si esta Saldado se lo salta
                    PayDetailsDO doPayDetail = new PayDetailsDO();
                    doCalculations(doPay, doPayDetail, doTmp, voUser, fecha);
                    //FIXME Se agrega el tipo de saldo que represante el detalle
                    doPayDetail.setPaymentBalanceType(voTmp.getTipoSaldo());
                    
                    PayDetailsDAO.insert(doPayDetail, conGlobal, localidad);
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos
                } else
                    lMov.add(doTmp);
                cont++;
            }
            PaysDAO.update(doPay, doPayFilter, conGlobal);
            //Copia los cambios de los movimientos
            refreshMovements(listMovs, lMov, cont);
        }
    }


    /**
     * Función que lleva a cabo la lógica de saldar EMPRESA.
     * Según los pagos que acaban de ser generados, comienzan a saldar Movimientos según su prioridad.
     * Se ingresa en una Lista un Detalle de Pago por cada cantidad ingresada a un Movimiento.
     * Se actualizan los Pagos y Movimientos y se ingresan a una lista respectivamente.
     * 
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     * 
     * @param listPays contiene los Pagos que acaban de ser generados
     * @param listDetails contiene los Detalles de Pagos generados
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser contiene los datos de la Cajera 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void SaldarEMPRESA(List listPays, List listDetails, 
                                     List listMovs, UsersVO voUser, 
                                     Date dDate) throws SQLException {
        log.debug("*** Pago de EMPRESA ***");
        List lRetP = new ArrayList();
        Date dNow = new Date();
        if (dDate == null)
            dNow = new Timestamp(System.currentTimeMillis());
        else
            dNow = dDate;
        for (Iterator i = listPays.iterator(); i.hasNext(); ) {
            PaysDO doPay = (PaysDO)i.next();
            int cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator(); 
                 j.hasNext() && (doPay.getPayAmount() != 
                                 doPay.getPayAmountApplied()); ) {
                MovementsVO voTmp = (MovementsVO)j.next();
                MovementsDO doTmp = voTmp;
                double total = 
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() != 
                    total) { //Si esta Saldado se lo salta
                    PayDetailsDO doPayDetail = new PayDetailsDO();
                    doCalculations(doPay, doPayDetail, doTmp, voUser, dNow);
                    if (doPayDetail.getPaydetAmountApplied() != 0){ //Agregado por Salvador Moreno 08/07/2008
                        //FIXME Se agrega el tipo de saldo que represante el detalle
                        doPayDetail.setPaymentBalanceType(voTmp.getTipoSaldo());
                        listDetails.add(doPayDetail); //Añade Detalles de Pago
                    }
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos
                } else
                    lMov.add(doTmp);
                cont++;

            }
            lRetP.add(doPay);
            refreshMovements(listMovs, lMov, cont);
        }
        listPays = lRetP;
    }

    /*
     * Función que lleva a cabo la lógica de saldar Limpieza.
     * Según los pagos ya existentes que dejaron saldo a favor, se buscan y comienzan a saldar Movimientos según su
     * prioridad.
     * Se actualizan los Pagos, los Movimientos se ingresan a una Lista.
     *
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     *
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param cuenta número de cuenta que esta siendo procesada
     * @param conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica

    public static void SaldarLimpieza(List listMovs, String cuenta,
                                      UsersVO voUser,
                                      Connection conGlobal) throws SQLException {
        List lPagos = findPaymentsLimpieza(cuenta, conGlobal);
        log.debug("*** Pago de Limpieza ***");
        Date dNow = new Timestamp(System.currentTimeMillis());
        int cont = 0;
        for (Iterator i = lPagos.iterator(); i.hasNext(); ) {
            Payments2DO doPay = (Payments2DO)i.next();
            Payments2DO doPayFilter = new Payments2DO();
            doPayFilter.setPaymentId(doPay.getPaymentId());
            cont = 0;
            boolean band = false;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator();
                 j.hasNext() && (doPay.getPaymentAmount() !=
                                 doPay.getPaymentAmountApplied()); ) {
                MovementsDO doTmp = (MovementsDO)j.next();
                double total =
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() +
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() -
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() !=
                    total) { //Si esta Saldado se lo salta
                    doCalculations(doPay, doTmp, voUser, dNow);
                    doPay.setMovId(doTmp.getMovId());
                    band = true;
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos
                } else
                    lMov.add(doTmp);
                cont++;
            }
            if (band)
                Payments2DAO.update(doPay, doPayFilter, conGlobal);
            //Copia los cambios de los movimientos
            refreshMovements(listMovs, lMov, cont);
        }
    }
     */
    /*
     * Función que lleva a cabo la lógica de saldar Limpieza.
     * Según los pagos que acaban de ser generados, comienzan a saldar Movimientos según su prioridad.
     * Se actualizan los Pagos y Movimientos y se ingresan a una lista respectivamente.
     *
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     *
     * @param listPays contiene los Pagos que acaban de ser generados
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @throws SQLException lanza excepción en caso de error en la lógica

    public static void SaldarLimpieza(List listPays, List listMovs,
                                      UsersVO voUser,
                                      Date dDate) throws SQLException {
        log.debug("*** Pago de Limpieza ***");
        Date dNow = new Date();
        if (dDate == null)
            dNow = new Timestamp(System.currentTimeMillis());
        else
            dNow = dDate;
        List lRet = new ArrayList();
        int cont = 0;
        for (Iterator i = listPays.iterator(); i.hasNext(); ) {
            Payments2DO doPay = (Payments2DO)i.next();
            cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator();
                 j.hasNext() && (doPay.getPaymentAmount() !=
                                 doPay.getPaymentAmountApplied()); ) {
                MovementsDO doTmp = (MovementsDO)j.next();
                double total =
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() +
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() -
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() !=
                    total) { //Si esta Saldado se lo salta
                    doCalculations(doPay, doTmp, voUser, dNow);
                    doPay.setMovId(doTmp.getMovId());
                    lMov.add(doTmp);
                } else
                    lMov.add(doTmp);
                cont++;
            }
            lRet.add(doPay);
            //Copia los cambios de los movimientos
            refreshMovements(listMovs, lMov, cont);
        }
    }
     */

    /**
     * Función que lleva a cabo la lógica de saldar EMPRESA (de un folio).
     * Según los pagos ya existentes que dejaron saldo a favor, se buscan y comienzan a saldar Movimientos según su
     * prioridad.
     * Se genera un Detalle de Pago por cada cantidad ingresada a un Movimiento.
     * Se actualizan los Pagos, los Movimientos se ingresan a una Lista.
     * 
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     * 
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param folio número de folio que esta siendo procesada
     * @param voUser contiene los datos de la Cajera 
     * @param conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void SaldarFolio(List listMovs, String folio, UsersVO voUser, 
                                   Connection conGlobal, 
                                   Date fecha, String localidad) throws SQLException {
        List lPagos = findPaymentsfolio(folio, conGlobal);
        log.debug("*** Pago de EMPRESA ***");
        int cont = 0;

        for (Iterator i = lPagos.iterator(); i.hasNext(); ) {
            PaysDO doPayTmp = (PaysDO)i.next();
            PaysDO doPay = new PaysDO();
            doPay.setPayId(doPayTmp.getPayId());
            doPay.setPayAmount(doPayTmp.getPayAmount());
            doPay.setPayAmountApplied(doPayTmp.getPayAmountApplied());
            doPay.setPayStatus(doPayTmp.getPayStatus());
            PaysDO doPayFilter = new PaysDO();
            doPayFilter.setPayId(doPay.getPayId());
            cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator(); 
                 j.hasNext() && (doPay.getPayAmount() != 
                                 doPay.getPayAmountApplied()); ) {
                MovementsDO doTmp = (MovementsDO)j.next();
                double total = 
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() != 
                    total) { //Si esta Saldado se lo salta
                    PayDetailsDO doPayDetail = new PayDetailsDO();
                    doCalculations(doPay, doPayDetail, doTmp, voUser, fecha);
                    //FIXME Se agrega tipo de saldo que se cubrió con el pago (en pago de Folio no puede haber anticipos)
                    doPayDetail.setPaymentBalanceType("NORMAL");
                    
                    PayDetailsDAO.insert(doPayDetail, conGlobal, localidad);
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos
                } else
                    lMov.add(doTmp);
                cont++;
            }
            PaysDAO.update(doPay, doPayFilter, conGlobal);
            //Copia los cambios de los movimientos
            refreshMovements(listMovs, lMov, cont);
        }
    }

    /**
     * Función que lleva a cabo la lógica de saldar EMPRESA (de un folio).
     * Según los pagos que acaban de ser generados, comienzan a saldar Movimientos según su prioridad.
     * Se ingresa en una Lista un Detalle de Pago por cada cantidad ingresada a un Movimiento.
     * Se actualizan los Pagos y Movimientos y se ingresan a una lista respectivamente.
     * 
     * Un pago intenta saldar tantos Movimientos que le sean posibles, si agota la cantidad el pago, pasa al siguiente
     * pago en caso de que exista
     * 
     * @param listPays contiene los Pagos que acaban de ser generados
     * @param listDetails contiene los Detalles de Pagos generados
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser contiene los datos de la Cajera 
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void SaldarFolio(List listPays, List listDetails, 
                                   List listMovs, UsersVO voUser, 
                                   Date dDate) throws SQLException {
        log.debug("*** Pago de EMPRESA ***");
        //List lRetP = new ArrayList();
        int indexPay = -1;
        Date dNow = new Date();
        if (dDate == null)
            dNow = new Timestamp(System.currentTimeMillis());
        else
            dNow = dDate;
        for (Iterator i = listPays.iterator(); i.hasNext(); ) {
            PaysDO doPay = (PaysDO)i.next();
            int cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator(); 
                 j.hasNext() && (doPay.getPayAmount() != 
                                 doPay.getPayAmountApplied()); ) {
                MovementsDO doTmp = (MovementsDO)j.next();
                double total = 
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() != 
                    total) { //Si esta Saldado se lo salta
                    PayDetailsDO doPayDetail = new PayDetailsDO();
                    doCalculations(doPay, doPayDetail, doTmp, voUser, dNow);
                    //FIXME Se agrega tipo de saldo que se cubrió con el pago (en pago de Folio no puede haber anticipos)
                    doPayDetail.setPaymentBalanceType("NORMAL");
                    
                    listDetails.add(doPayDetail); //Añade Detalles de Pago
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos

                } else
                    lMov.add(doTmp);
                cont++;

            }
            indexPay++;
            listPays.set(indexPay, doPay); //Se actualiza el Pago
            refreshMovements(listMovs, lMov, cont);
        }
    }

    /**
     * Función que lleva a cabo la lógica de saldar un Movimiento
     * Según la cantidad que trae disponible un pago, checa si es posible saldar un Movimieto; si lo cubre totalmente
     * el Movimiento queda en status de PAGADO con y la cantidad pagada será igual a la del total del Movimiento, el 
     * Pago debe incrementar su cantidad disponible por el total del Movimiento; si no se cubre totalmente el Movimiento
     * el status queda PARCIALMENTE PAGADO y la cantidad pagada será igual a la disponible en el PAGO, despues el PAGO 
     * ya no tendra cantidad disponible, su MONTO será igual al MONTO APLICADO.
     * 
     * Se genera un Detalle de Pago que une un Pago con un Movimiento, denotando la cantidad ingresada en la operación.
     * 
     * @param doPay datos del Pago que esta siendo procesado.
     * @param doPayDetail datos del Detalle de Pago que será generado.
     * @param doMov datos del Movimiento que esta siendo procesado.
     * @param voUser contiene los datos de la Cajera 
     * @param fecha fecha y hora de la realización de la transacción
     */
    public static void doCalculations(PaysDO doPay, PayDetailsDO doPayDetail, 
                                      MovementsDO doMov, UsersVO voUser, 
                                      Date fecha) { //varible fecha es la que escoge el cliente
        //Obtiene la cantidad que tiene disponible, y el saldo total del movimiento
        Date dNow = new Timestamp(System.currentTimeMillis());
        double amount = doPay.getPayAmount() - doPay.getPayAmountApplied();
        amount = ((double)Math.round(amount * 100)) / 100;
        double total = 
            doMov.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + 
            doMov.getMovAmountTax3() - doMov.getMovAmountDiscount() - 
            doMov.getMovSubsidyAmount();
        double saldoMov = total - doMov.getMovAmountPaid();
        doPayDetail.setPayId(doPay.getPayId());
        doPayDetail.setMovId(doMov.getMovId());
        doPayDetail.setCreatedUser(voUser.getUserId());
        doMov.setLastUpdateDateTime(dNow);
        doMov.setLastUpdateUser(voUser.getUserId());
        //Si Cubre todo le Movimiento le asigna estatus de PAGADO y cubre todo el saldo
        if ((((double)Math.round((amount) * 100)) / 100) >= 
            (((double)Math.round((saldoMov) * 100)) / 100)) {
            doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                            saldoMov) * 100)) / 
                                       100));
            doMov.setMovAmountPaid(total);
            doMov.setMovsId(Constants.STATUS_PAGADO);
            doPayDetail.setPaydetAmountApplied(saldoMov);
        }
        //Si no cubre la totalidad, asigna estatus de PAGADO PARCIALMENTE y cubre el monto segun la cantidad disponible
        else {
            doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                            amount) * 100)) / 
                                       100));
            doMov.setMovAmountPaid(doMov.getMovAmountPaid() + amount);
            doMov.setMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
            doPayDetail.setPaydetAmountApplied(amount);
        }
        //Si la cantidad a sido aplicada totalmente, cambia a estatus APLICADO e iguala sus cantidades
        if ((((double)Math.round((doPay.getPayAmount()) * 100)) / 100) == 
            (((double)Math.round((doPay.getPayAmountApplied()) * 100)) / 
             100)) {
            doPay.setPayStatus(Constants.APLICADO);
            doPay.setPayAmountApplied(doPay.getPayAmount());
        }
        doPayDetail.setPaymentDetDate(fecha);
    }


    /**
     * Función que lleva a cabo la lógica de saldar un Movimiento
     * Según la cantidad que trae disponible un pago, checa si es posible saldar un Movimieto; si lo cubre totalmente
     * el Movimiento queda en status de PAGADO con y la cantidad pagada será igual a la del total del Movimiento; si no
     * se cubre totalmente el Movimiento el status queda PARCIALMENTE PAGADO, despues el PAGO ya no tendra cantidad 
     * disponible, su MONTO será igual al MONTO APLICADO.
     * 
     * @param doPay datos del Pago que esta siendo procesado.
     * @param doMov datos del Movimiento que esta siendo procesado.
     */
    private static void doCalculations(Payments2DO doPay, MovementsDO doMov, 
                                       UsersVO voUser, Date dNow) {
        //Obtiene la cantidad que tiene disponible, y el saldo total del movimiento
        double amount = 
            doPay.getPaymentAmount() - doPay.getPaymentAmountApplied();
        amount = ((double)Math.round(amount * 100)) / 100;
        double total = 
            doMov.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + 
            doMov.getMovAmountTax3() - doMov.getMovAmountDiscount() - 
            doMov.getMovSubsidyAmount();
        double saldoMov = total - doMov.getMovAmountPaid();
        doMov.setLastUpdateDateTime(dNow);
        doMov.setLastUpdateUser(voUser.getUserId());
        //Si Cubre todo el Movimiento le asigna estatus de PAGADO y cubre todo el saldo
        if ((((double)Math.round((amount) * 100)) / 100) >= 
            (((double)Math.round((saldoMov) * 100)) / 100)) {
            doPay.setPaymentAmountApplied((((double)Math.round((doPay.getPaymentAmountApplied() + 
                                                                saldoMov) * 
                                                               100)) / 100));
            doMov.setMovAmountPaid(total);
            doMov.setMovsId(Constants.STATUS_PAGADO);
        }
        //Si no cubre la totalidad, asigna estatus de PAGADO PARCIALMENTE y cubre el monto segun la cantidad disponible
        else {
            doPay.setPaymentAmountApplied((((double)Math.round((doPay.getPaymentAmountApplied() + 
                                                                amount) * 
                                                               100)) / 100));
            doMov.setMovAmountPaid(doMov.getMovAmountPaid() + amount);
            doMov.setMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
        }
        //Si la cantidad a sido aplicada totalmente, cambia a estatus APLICADO e iguala sus cantidades
        if ((((double)Math.round((doPay.getPaymentAmount()) * 100)) / 100) == 
            (((double)Math.round((doPay.getPaymentAmountApplied()) * 100)) / 
             100)) {
            doPay.setPaymentStatus(Constants.APLICADO);
            doPay.setPaymentAmountApplied(doPay.getPaymentAmount());
        }
    }

    /**
     * Función que Refresca los Movimientos que han sido alterados en el pago.
     * Une los Movimientos originales antes de haber sido alterados y los alterados. Según el contador, el total de los
     * Movimientos alterados sobreescribirá a los originales correspondientes, de esta forma quedara en listMovs los
     * Movimientos con los valores finales.
     * 
     * @param listMovs datos originales de los Movimientos procesados.
     * @param lMov datos alterados de los Movimientos procesados.
     * @param cont número indicador de cuántos Movimientos deben ser sobreescritos
     */
    private static void refreshMovements(List listMovs, List lMov, int cont) {
        for (int k = 0; k < cont; k++) {
            MovementsDO doTmp = (MovementsDO)listMovs.get(k);
            MovementsDO doRow = (MovementsDO)lMov.get(k);
            doTmp.setMovAmountPaid(doRow.getMovAmountPaid());
            doTmp.setMovsId(doRow.getMovsId());
            listMovs.set(k, doTmp);
        }
    }

    /**
     * Función que busca los Movimientos de una cuenta con status SALDO PENDIENTE o PAGADO PARCIALMENTE.
     * Según el periodo ingresado busca hasta la ULTIMA Facturación o a la Fecha ACTUAL de consulta
     * 
     * @param cuenta número de cuenta que esta siendo procesada
     * @param sistema número indicador del Sistema EMPRESA
     * @return regresa lista con los Movimientos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List findMovements(String cuenta, 
                                     long sistema) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta); //Cuenta
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE)); //Status Saldo Pendiente
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE)); //Status Pagado Parcialmente
        lParams.add(new Long(sistema)); //Status de Sistema de Aguas
        List lRet = new ArrayList();
        String sSQL = 
            QUERY_MOVIMIENTOS_SQL + "AND M.ACC_ID= ? " + QUERY_MOVIMIENTOS_CLAUSULAS_WHERE;
        for (Iterator i = 
             MovementsDAO.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(MovementsVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**
     * Función que busca los Movimientos de una cuenta con status SALDO PENDIENTE o PAGADO PARCIALMENTE.
     * Según el periodo ingresado busca hasta la ULTIMA Facturación o a la Fecha ACTUAL de consulta y se manda la conexion
     * 
     * @param cuenta número de cuenta que esta siendo procesada
     * @param sistema número indicador del Sistema EMPRESA
     * @return regresa lista con los Movimientos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List findMovements(String cuenta, long sistema, 
                                     Connection conGlobal, String localidad) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta); //Cuenta
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE)); //Status Saldo Pendiente
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE)); //Status Pagado Parcialmente
        lParams.add(new Long(sistema)); //Status de Sistema de Aguas
        List lRet = new ArrayList();
        String sSQL = 
            QUERY_MOVIMIENTOS_SQL + "AND M.ACC_ID= ? " + QUERY_MOVIMIENTOS_CLAUSULAS_WHERE;
        for (Iterator i = 
             MovementsDAO.select(sSQL, lParams, conGlobal, new ConnectorVO(localidad)).iterator(); 
             i.hasNext(); ) {
            lRet.add(MovementsVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**
     * Función que busca los Movimientos de una cuenta con status SALDO PENDIENTE o PAGADO PARCIALMENTE.
     * Según el periodo ingresado busca hasta la ULTIMA Facturación o a la Fecha ACTUAL de consulta
     * 
     * @param lAccounts lista con números de cuentas que estan siendo procesadas
     * @param sistema número indicador del Sistema EMPRESA
     * @return regresa lista con los Movimientos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List findMovements(List lAccounts, long sistema, 
                                     Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        List lRet = new ArrayList();
        String sSQL = "AND M.ACC_ID IN (";
        for (Iterator i = lAccounts.iterator(); i.hasNext(); ) {
            sSQL += "?";
            lParams.add(i.next());
            if (i.hasNext())
                sSQL += ",";
            else
                sSQL += ")";
        }
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE)); //Status Saldo Pendiente
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE)); //Status Pagado Parcialmente
        lParams.add(new Long(sistema)); //Status de Sistema de Aguas
        sSQL = 
QUERY_MOVIMIENTOS_SQL + sSQL + QUERY_MOVIMIENTOS_CLAUSULAS_WHERE;
        for (Iterator i = 
             MovementsDAO.select(sSQL, lParams, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(MovementsVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /*
    public static List findMovements(String cuenta, long sistema,
                                     String periodo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta); //Cuenta
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));        //Status Saldo Pendiente
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));    //Status Pagado Parcialmente
        lParams.add(new Long(sistema)); //Status de Sistema de Aguas
        String QUERY_BUSCA_MOVIMIENTOS_PERIODO = "";
        if ("ACTUAL".equals(periodo))
            QUERY_BUSCA_MOVIMIENTOS_PERIODO =
                    QUERY_MOVIMIENTOS_SQL + "TD.LAST_DUE_PERIOD " +
                    QUERY_MOVIMIENTOS_ORDERBY_SQL;
        else
            QUERY_BUSCA_MOVIMIENTOS_PERIODO =
                    QUERY_MOVIMIENTOS_SQL + "TD.CURRENT_DUE_PERIOD " +
                    QUERY_MOVIMIENTOS_ORDERBY_SQL;
        List lRet = new ArrayList();
        for (Iterator i =
             MovementsDAO.select(QUERY_BUSCA_MOVIMIENTOS_PERIODO, lParams,
                                 null).iterator(); i.hasNext(); ) {
            lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }*/

    /**
     * Función que busca los Movimientos de un folio con status SALDO PENDIENTE o PAGADO PARCIALMENTE.
     * 
     * @param folio número de folio que esta siendo procesado
     * @return regresa lista con los Movimientos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List findFoliosMovements(String folio, 
                                           Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(folio); //Cuenta
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE)); //Status Saldo Pendiente
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE)); //Status Pagado Parcialmente
        List lRet = new ArrayList();
        for (Iterator i = 
             MovementsDAO.select(QUERY_FOLIO_MOVIMIENTOS_SQL, lParams, 
                                 conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**
     * Función que busca los Pagos EMPRESA de una cuenta con status POR APLICAR.
     * 
     * @param cuenta número de cuenta que esta siendo procesada
     * @return regresa lista con los Pagos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static List findPaymentsEMPRESA(String cuenta, 
                                            Connection conGlobal, String localidad) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(Constants.POR_APLICAR);
        List lRet = new ArrayList();
        for (Iterator i = 
             PaysDAO.select(QUERY_PAGOS_EMPRESA_SQL, lParams, conGlobal, 
                            new ConnectorVO(localidad)).iterator(); i.hasNext(); ) {
            lRet.add(PaysDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /*
     * Función que busca los Pagos Limpieza de una cuenta con status POR APLICAR.
     *
     * @param cuenta número de cuenta que esta siendo procesada
     * @return regresa lista con los Pagos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica

    private static List findPaymentsLimpieza(String cuenta,
                                             Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(Constants.POR_APLICAR);
        List lRet = new ArrayList();
        for (Iterator i =
             Payments2DAO.select(QUERY_PAGOS_LIMPIEZA_SQL, lParams, conGlobal,
                                 new ConnectorVO()).iterator(); i.hasNext();
        ) {
            lRet.add(Payments2DO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
     */

    /**
     * Función que busca los Pagos EMPRESA de un folio con status POR APLICAR.
     * 
     * @param folio         número de folio que esta siendo procesado
     * @return regresa      lista con los Pagos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static List findPaymentsfolio(String folio, 
                                          Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(folio);
        lParams.add(Constants.POR_APLICAR);
        List lRet = new ArrayList();
        for (Iterator i = 
             PaysDAO.select(QUERY_PAGOS_FOLIOS_SQL, lParams, conGlobal, 
                            new ConnectorVO()).iterator(); i.hasNext(); ) {
            lRet.add(PaysDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    private static String GET_SECUENCE_PAYMENT_MASTER = 
        "SELECT SEQ_PAYMENT_MASTER.NEXTVAL FROM DUAL";

    /**
     * Funcion que obtiene el siguiente valor de la secuencia payment_master
     * 
     * @return              numero de payment_master
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getSecuenciaPagMaster(Connection conGlobal, String localidad) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SECUENCE_PAYMENT_MASTER, lParams, 
                                    conGlobal, new ConnectorVO(localidad));
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    /**
     * Función que inserta historico de Ticket de Pagos en la Base de Datos
     * 
     * @param doTicket contiene el Ticket del pago que fue procesado
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static void insertHisTicket(HisTicketDO doTicket,
                                       Connection conGlobal, String localidad) throws SCAException {
        try {
            HisTicketDAO.insert(doTicket, conGlobal, localidad);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }

    /**
     * Función que inserta los Pagos EMPRESA en la Base de Datos
     * 
     * @param listPays contiene los Pagos que fueron procesados
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static void insertPayments(long paymentMasterId, List listPays, 
                                      Connection conGlobal) throws SCAException {
        try {
            for (Iterator i = listPays.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof PaysDO) {
                    PaysDO doPay = (PaysDO)obj;
                    PaysDAO.insert(doPay, conGlobal);
                    PaymentMasterDO doPayMaster = new PaymentMasterDO();
                    doPayMaster.setPaymentMasterId(paymentMasterId);
                    doPayMaster.setPaymentId(doPay.getPayId());
                    PaymentMasterDAO.insert(doPayMaster, conGlobal);
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }

    /**
     * Función que inserta los Detalles de Pago EMPRESA en la Base de Datos
     * 
     * @param listDetails contiene los Detalles de Pagos que fueron procesados
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static void insertPaymentsDetails(List listDetails, 
                                             Connection conGlobal, String localidad) throws SCAException {
            String aux = " ";
        try {
            for (Iterator i = listDetails.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof PayDetailsDO) {
                    PayDetailsDO doPayDet = (PayDetailsDO)obj;
                    aux = doPayDet.getPayId() + " " + doPayDet.getMovId();
                    PayDetailsDAO.insert(doPayDet, conGlobal, localidad);
                }
            }
        } catch (SQLException e) {
            log.error("Error en LLave PayDet= " + aux);
            throw new SCAException(e);
        }
    }

    /**
     * Función que actualiza los Movimientos en la Base de Datos
     * 
     * @param listMovs contiene los Movimientos que fueron procesados
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static void updateMovements(List listMovs, 
                                       Connection conGlobal, String localidad) throws SCAException {
        try {
            for (Iterator i = listMovs.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof MovementsDO) {
                    MovementsDO doTmp = (MovementsDO)obj;
                    MovementsDO doMov = new MovementsDO();
                    doMov.setMovAmountPaid(doTmp.getMovAmountPaid());
                    doMov.setMovsId(doTmp.getMovsId());
                    doMov.setLastUpdateDateTime(doTmp.getLastUpdateDateTime());
                    doMov.setLastUpdateUser(doTmp.getLastUpdateUser());
                    MovementsDO doFilter = new MovementsDO();
                    doFilter.setMovId(doTmp.getMovId());
                    MovementsDAO.update(doMov, doFilter, conGlobal, localidad);
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }

    /*
     * Función que inserta los Pagos Limpieza en la Base de Datos
     *
     * @param listPaysLimpieza contiene los Pagos que fueron procesados
     * @param conGlobal tipo de Conexión a usar
     * @throws SCAException lanza excepción en caso de error en la lógica

    public static void insertPayments2(long paymentMasterId,
                                       List listPaysLimpieza,
                                       Connection conGlobal) throws SCAException {
        try {
            for (Iterator i = listPaysLimpieza.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof Payments2DO) {
                    Payments2DO doPay = (Payments2DO)obj;
                    Payments2DAO.insert(doPay, conGlobal);
                    Payment2MasterDO doPayMaster = new Payment2MasterDO();
                    doPayMaster.setPayment2MasterId(paymentMasterId);
                    doPayMaster.setPaymentId(doPay.getPaymentId());
                    Payment2MasterDAO.insert(doPayMaster, conGlobal);
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
     */

    /**
     * Funcion que obtiene la Localizacion del la Cajera que va a realizar transacciones.
     * Se realiza por medio de la dirección IP del equipo en donde se esta trabajando. Llama a la función "belongsTo" 
     * (de la clase NetVerifier) por cada uno de los registros de la tabla de Localización de Pagos y compara con la
     * dirección IP del equipo, subred y máscara de subred. Cuando sea compatible los datos del equipo con los registros
     * de la localización, asigna al DataObject los datos de la localización.
     * 
     * @param ip Dirección IP del equipo en el que se esta trabajando 
     * @return regresa los datos de la Localización en la que se encuentra el equipo
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static DataObject getPaylocDescription(String ip, 
                                                  long validaIP) throws SCAException {
        PayLocalizationsDO doRow = new PayLocalizationsDO();
        List doList = new ArrayList();
        if (validaIP == 0) {
            PayLocalizationsDO doFilt = new PayLocalizationsDO();
            doFilt.setPaylocId(1L);
            return PayLocalizationsDAO.getPayLocalizationRow(doFilt);
        } else
            doList = PayLocalizationsDAO.getPayLocalizations();
        for (Iterator it = doList.iterator(); it.hasNext(); ) {
            PayLocalizationsDO doTmp = (PayLocalizationsDO)it.next();
            if (NetVerifier.belongsTo(ip, doTmp.getPaylocSubnet(), 
                                      doTmp.getPaylocSubnetMask())) {
                doRow = doTmp;
                break;
            }
        }
        return doRow;
    }

    public static DataObject getPaylocDescription(String ip, long validaIP, 
                                                  Connection con) throws SCAException {
        PayLocalizationsDO doRow = new PayLocalizationsDO();
        List doList = new ArrayList();
        if (validaIP == 0) {
            PayLocalizationsDO doFilt = new PayLocalizationsDO();
            doFilt.setPaylocId(1L);
            return PayLocalizationsDAO.getPayLocalizationRow(doFilt);
        } else
            doList = PayLocalizationsDAO.getPayLocalizations(con);
        for (Iterator it = doList.iterator(); it.hasNext(); ) {
            PayLocalizationsDO doTmp = (PayLocalizationsDO)it.next();
            if (NetVerifier.belongsTo(ip, doTmp.getPaylocSubnet(), 
                                      doTmp.getPaylocSubnetMask())) {
                doRow = doTmp;
                break;
            }
        }
        return doRow;
    }

    private static String GET_SECUENCE_PAYMENTS = 
        "SELECT SEQ_PAYMENTS.NEXTVAL FROM DUAL";

    /**
     * Toma el número siguiente de la SECUENCIA con la que trabaja el trigger de la tabla de Payments y Payments2,
     * para ser usada en las transacciones que requieran un detalle de pago
     * 
     * @return regresa el numero siguiente de la secuencia
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getSecuenciaPago(Connection conGlobal, String localidad) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SECUENCE_PAYMENTS, lParams, conGlobal, 
                                    new ConnectorVO(localidad));
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    private static String GET_PERMISO_PAGO_PARCIAL_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getPermisoPagoParcial() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(Constants.VENT_PAGO_PARCIAL);
        String sRet = "TRUE";
        for (Iterator i = 
             DataAccessObject.select(GET_PERMISO_PAGO_PARCIAL_SQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            sRet = String.valueOf(((HashMap)i.next()).get("VALUE"));
        }
        return sRet;
    }

    /**
     * Función que da formato al dato que contiene la facturación a crobrar
     * 
     * @param periodo Fecha del periodo a cobrar
     * @return regresa cadena con formato a desplegar en pantalla
     */
    public static String formatoPeriodo(String periodo) {
        String sRet = periodo.substring(4, 6);
        switch (Integer.parseInt(sRet)) {
        case 1:
            sRet = "Enero";
            break;
        case 2:
            sRet = "Febrero";
            break;
        case 3:
            sRet = "Marzo";
            break;
        case 4:
            sRet = "Abril";
            break;
        case 5:
            sRet = "Mayo";
            break;
        case 6:
            sRet = "Junio";
            break;
        case 7:
            sRet = "Julio";
            break;
        case 8:
            sRet = "Agosto";
            break;
        case 9:
            sRet = "Septiembre";
            break;
        case 10:
            sRet = "Octubre";
            break;
        case 11:
            sRet = "Noviembre";
            break;
        case 12:
            sRet = "Diciembre";
            break;
        }
        sRet = sRet + " del " + periodo.substring(0, 4);
        return sRet;
    }

    /**
     * Query que obtiene la deuda a pagar a una cuenta
     */
    private static final String GET_DUE_TO_PAY = 
        "SELECT ACC_ID, LAST_DUE_PERIOD, TOTAL_AMOUNT1_LAST_PERIOD, TOTAL_AMOUNT1_TAX_LAST_PERIOD, " + 
        "       TOTAL_AMOUNT2_LAST_PERIOD, TOTAL_AMOUNT2_TAX_LAST_PERIOD, CURRENT_DUE_PERIOD, TOTAL_AMOUNT1_CURR_PERIOD, " + 
        "       TOTAL_AMOUNT1_TAX_CURR_PERIOD, TOTAL_AMOUNT2_CURR_PERIOD, TOTAL_AMOUNT2_TAX_CURR_PERIOD " + 
        " FROM TOTAL_DUE WHERE ACC_ID = ? ";

    /**
     * Función que obtiene la deuda a pagar de una cuenta
     * 
     * @param cuenta        numero de cuenta a ser consultada
     * @return              regresa HashMap con las distintas deudas
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static HashMap getDueToPay(String cuenta) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        HashMap hmRet = new HashMap();
        for (Iterator i = 
             DataAccessObject.select(GET_DUE_TO_PAY, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            hmRet = (HashMap)i.next();
        }
        return hmRet;
    }

    /**
     * Query que obtiene la deuda a pagar a un folio
     */
    private static final String GET_DUE_TO_PAT_FOLIOS = 
        "SELECT FOL_ID, SUBTOTAL, TAXES FROM TOTAL_DUE_FOLIOS WHERE FOL_ID = ? ";

    /**
     * Función que obtiene la deuda de un Folio
     * @param folio         numero de folio a ser consultado
     * @return              regresa HashMap con la deuda
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static HashMap getDueToPayFolios(String folio) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(folio);
        HashMap hmRet = null;
        for (Iterator i = 
             DataAccessObject.select(GET_DUE_TO_PAT_FOLIOS, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            hmRet = (HashMap)i.next();
        }
        return hmRet;
    }

    private static final String GET_REPORT_ID = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL FROM DUAL";

    /**
     * Query que inserta dato para Obtener el Ticket de Pago
     */
    private static final String INSERT_REPORT = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) " + " VALUES " + 
        "   ( ? , ?) ";

    private static final String INSERT_REPORT_DETAIL = 
        "INSERT INTO REPORT_KEY_VALUES (DTR_ID, KEY_VALUE) " + " VALUES " + 
        "   ( ? , ?) ";

    /**
     * Función que inserta dato para Obtener el Ticket de Pago
     * 
     * @param user              ID de usuario que realizo la accion
     * @param lTickets          Lista de Tickets
     * @throws SQLException     lanza excepción en caso de error en la lógica
     */
    public static long insertForTicket(String user, 
                                       List lTickets) throws SQLException {
        long iRet = 0;
        Connection con = null;
        try {
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);

            List lParams = new ArrayList();
            HashMap hmRow = 
                (HashMap)DataAccessObject.select(GET_REPORT_ID, null, 
                                                 new ConnectorVO()).get(0);
            iRet = ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
            lParams.add(new Long(iRet));
            lParams.add("USER_ID=" + user);
            DataAccessObject.executeUpdate(INSERT_REPORT, lParams, con, 
                                           new ConnectorVO());
            for (Iterator it = lTickets.iterator(); it.hasNext(); ) {
                List lParamsDet = new ArrayList();
                lParamsDet.add(new Long(iRet));
                lParamsDet.add(it.next());
                DataAccessObject.executeUpdate(INSERT_REPORT_DETAIL, 
                                               lParamsDet, con, 
                                               new ConnectorVO());
            }


            con.commit();
        } catch (SQLException e) {
            log.error(">>>>>>> E R R O R : " + e.getMessage());
            try {
                con.rollback();
            } catch (SQLException f) {
                log.error(f.getMessage());
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }

        return iRet;
    }

    /**
     * Query que obtiene el historico de los tickets
     */
    private static final String GET_HIS_TICKET = 
        "SELECT PAYMENT_MASTER_ID, PAYMENT_DATE, PAYMENT_LOC_ID, PAYMENT_LOC_DESCRIPTION, PAYMENT_AMOUNT_APPLIED " + 
        "FROM ( SELECT HT.PAYMENT_MASTER_ID, HT.PAYMENT_DATE, HT.PAYMENT_LOC_ID, PL.PAYMENT_LOC_DESCRIPTION, " + 
        "       HT.PAYMENT_AMOUNT_APPLIED " + "       FROM HIS_TICKET HT " + 
        "       INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID = HT.PAYMENT_LOC_ID) " + 
        "       WHERE 1=1 AND HT.STATUS = ?";

    /**
     * Función que obtiene el histórico de tickets de una cuenta o de un folio.
     * Obtendrá los últimos "n" tickets existentes de una cuenta o de un folio.
     * n = Contante definida
     * 
     * @param id            numero de cuenta o folio a buscar
     * @param tipo          tipo de id a buscar (cuetna o folio)
     * @return              regresa una lista de los ultimos "n" tickets
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getReimpresionTicket(String id, 
                                            String tipo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(id);
        lParams.add(new Long(Constants.NUM_TICKETS_REIMPRESION));
        String sSQL = GET_HIS_TICKET;
        if ("cuenta".equals(tipo))
            sSQL += "AND HT.ACC_ID = ? ";
        else if ("folio".equals(tipo))
            sSQL += "AND HT.FOL_ID = ? ";
        sSQL += "ORDER BY PAYMENT_MASTER_ID DESC ) WHERE 1=1 AND ROWNUM <= ? ";
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add(HisTicketVO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }

    private static final String GET_TICKET_PERIOD = 
        "SELECT PERIOD_BEGIN, PERIOD_END " + 
        "FROM ACCOUNTS_COMMERCIAL_CALENDAR " + 
        "WHERE ACC_ID = ? AND CCC_PERIOD = ? ";

    public static void setTicketPeriod(PaysVO voPays, 
                                       String tipoDiaPago, String localidad) throws SCAException {
        try {
            Date dNow = new Timestamp(System.currentTimeMillis());
            List lParams = new ArrayList();
            lParams.add(new Long(voPays.getAccId()));
            lParams.add(voPays.getLastDuePeriod());
            for (Iterator it = 
                 DataAccessObject.select(GET_TICKET_PERIOD, lParams, null, 
                                         new ConnectorVO(localidad)).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                Date dTmp = (Date)hmTmp.get("PERIOD_BEGIN");
                voPays.setPeriodBegin(dTmp);
                dTmp = (Date)hmTmp.get("PERIOD_END");
                voPays.setPeriodEnd(dTmp);
            }
            if ("ACTUAL".equals(tipoDiaPago))
                voPays.setPeriodEnd(dNow);
            String sTmp = 
                "PERIODO : " + voPays.getPeriodBeginString().toUpperCase() + 
                " AL " + voPays.getPeriodEndString().toUpperCase();
            voPays.setMsjFechaCobro(sTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }

    private static final String ACCOUNTS_VO_COBROS_SQL =
        /*"   TD.LAST_DUE_PERIOD , " +
        "   NVL( TD.TOTAL_AMOUNT1_LAST_PERIOD,0) TOTAL_AMOUNT1_LAST_PERIOD, NVL( TD.TOTAL_AMOUNT1_TAX_LAST_PERIOD,0)TOTAL_AMOUNT1_TAX_LAST_PERIOD, " +
        "   NVL( TD.TOTAL_AMOUNT2_LAST_PERIOD,0)TOTAL_AMOUNT2_LAST_PERIOD, NVL( TD.TOTAL_AMOUNT2_TAX_LAST_PERIOD,0)TOTAL_AMOUNT2_TAX_LAST_PERIOD, TD.CURRENT_DUE_PERIOD, " +
        "   NVL( TD.TOTAL_AMOUNT1_CURR_PERIOD,0)TOTAL_AMOUNT1_CURR_PERIOD, NVL( TD.TOTAL_AMOUNT1_TAX_CURR_PERIOD,0)TOTAL_AMOUNT1_TAX_CURR_PERIOD, NVL( TD.TOTAL_AMOUNT2_CURR_PERIOD,0)TOTAL_AMOUNT2_CURR_PERIOD, " +
        "   NVL( TD.TOTAL_AMOUNT2_TAX_CURR_PERIOD,0)TOTAL_AMOUNT2_TAX_CURR_PERIOD " + */
        // "   INNER JOIN TOTAL_DUE TD ON (A.ACC_ID = TD.ACC_ID) " +
        "SELECT A.ACC_ID, A.RTE_ID, C.CLN_ID, C.CLN_LNAME_1||' '||C.CLN_LNAME_2||' '||C.CLN_NAME AS CLIENTE_NAME, " + 
        "   CTS.STT_EQUIV||' '||L.LOT_STREET||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) AS CLIENTE_DIRECCION, DM.DUE_MONTHS, " + 
        "   A.CAC_ID, DECODE(LEG.ACC_ID,NULL,'NO','YES') IN_LEGAL, LEG.CACT_ID, LEG.LDEPT_ID, LEG.COMMENTS, " + 
        "   LEG.DUE_MONTHS DUE_MONTHS_LEGAL, LEG.TOTAL_DUE TOTAL_DUE_LEGAL , " + 
        "   CASE WHEN " + 
        "    (SELECT HDEF_DEFERMENT_DATE FROM HIS_DEFERMENT WHERE ACC_ID = ? AND HDEF_STATUS = ? AND HDEF_PERIOD = (SELECT TD2.LAST_DUE_PERIOD FROM TOTAL_DUE TD2 WHERE ACC_ID = ?)) IS NOT NULL " + 
        "    THEN " + 
        "    (SELECT HDEF_DEFERMENT_DATE FROM HIS_DEFERMENT WHERE ACC_ID = ? AND HDEF_STATUS = ? AND HDEF_PERIOD = (SELECT TD2.LAST_DUE_PERIOD FROM TOTAL_DUE TD2 WHERE ACC_ID = ?)) - TRUNC(SYSDATE) " + 
        "    ELSE " + "        (SELECT " + 
        "            (DECODE((SELECT MAX(CCC_DUE_DATE) FROM HIS_INVOICE WHERE ACC_ID = ?),NULL,TRUNC(SYSDATE), " + 
        "                            (SELECT MAX(CCC_DUE_DATE) FROM HIS_INVOICE WHERE ACC_ID = ? )) + " + 
        "            (SELECT TO_NUMBER(VALUE) FROM GENERAL_PARAMETERS WHERE NAME = ?)) " + 
        "            - TRUNC(SYSDATE) FROM DUAL) " + "    END DIAS_GRACIA, " + 
        "    (SELECT " + "    CASE " + "        WHEN " + 
        "            HDEF_DEFERMENT_DATE-TRUNC(SYSDATE) IS NULL " + 
        "        THEN " + "            'SIN APLAZAMIENTO' " + "        ELSE " + 
        "            CASE " + "                WHEN " + 
        "                    HDEF_DEFERMENT_DATE-TRUNC(SYSDATE) >= 0 " + 
        "                THEN " + "                    'NO' " + 
        "                ELSE " + "                    'SI' " + 
        "            END " + "    END " + "   FROM HIS_DEFERMENT " + 
        "   WHERE HDEF_ID IN ( " + 
        "    SELECT HDEF_ID FROM MOVEMENTS WHERE ACC_ID = ? " + 
        "    AND MOVS_ID IN (?,?) AND HDEF_ID IS NOT NULL " + 
        "    GROUP BY HDEF_ID " + "  )) APLAZAMIENTO_VENCIDO, " + 
        "   PIPE_STATUS, CP.CCC_PERIOD " + 
        "   FROM ACCOUNTS A " + 
        "   INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "   INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " + 
        "   INNER JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) " + 
        "   INNER JOIN CAT_STREET_TYPES CTS ON (CTS.STT_ID = L.STT_ID) " + 
        "   INNER JOIN DUE_MONTHS DM ON (A.ACC_ID = DM.ACC_ID) " + 
        "   LEFT JOIN LEGAL LEG ON (A.ACC_ID = LEG.ACC_ID AND LEG.STATUS = ? ) " +
        "   LEFT JOIN CURRENT_PERIOD CP ON (L.SUB_ID = CP.SUB_ID AND L.SEC_ID = CP.SEC_ID) " +
        "WHERE A.ACC_ID = ? AND A.ACC_STATUS = ? ";

    public static PaysVO getCobrosCuentaVO(PaysVO voFilter, 
                                           Connection conGlobal, String localidad) throws SQLException {
        PaysVO voRet = null;
        List lParams = new ArrayList();
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(Constants.CONCEDIDO);
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(Constants.CONCEDIDO);
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(Constants.VENT_DIAS_RECARGO);
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        //Filtro clausulas where
        lParams.add(new String(Constants.ACTIV));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(ACCOUNTS_VO_COBROS_SQL, lParams, conGlobal, 
                                    new ConnectorVO(localidad));
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            if (getTotalDue(voFilter.getAccId(), hmRow, conGlobal))
                voRet = (PaysVO)PaysVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    private static final String GET_TOTAL_DUE = //FIXME
        //FIXME
        //FIXME
        //FIXME
        "SELECT " + " ACC.ACC_ID, " + 
        " PPD.LAST_INVOICE_PERIOD        LAST_DUE_PERIOD, " + 
        " NVL(PP1.SUBTOTAL,0)       TOTAL_AMOUNT1_LAST_PERIOD, " + 
        " NVL(PP1.TAXES,0)          TOTAL_AMOUNT1_TAX_LAST_PERIOD, " + 
        " NVL(PP2.SUBTOTAL,0)       TOTAL_AMOUNT2_LAST_PERIOD, " + 
        " NVL(PP2.TAXES,0)          TOTAL_AMOUNT2_TAX_LAST_PERIOD, " + 
        " CPD.CURRENT_INVOICE_PERIOD            CURRENT_DUE_PERIOD, " + 
        " NVL(CP1.SUBTOTAL,0)       TOTAL_AMOUNT1_CURR_PERIOD, " + 
        " NVL(CP1.TAXES,0)          TOTAL_AMOUNT1_TAX_CURR_PERIOD, " + 
        " NVL(CP2.SUBTOTAL,0)       TOTAL_AMOUNT2_CURR_PERIOD, " + 
        " NVL(CP2.TAXES,0)          TOTAL_AMOUNT2_TAX_CURR_PERIOD " + 
        "FROM       ACCOUNTS        ACC " + 
        "INNER JOIN LOTS            LOT ON (ACC.LOT_ID = LOT.LOT_ID) " + 
        " INNER JOIN ( SELECT SUB_ID,SEC_ID,MAX(LST_INV_PERIOD) LAST_INVOICE_PERIOD " + 
        "                FROM INVOICE_PERIOD " + 
        "               WHERE SYSDATE>LIM_SUP " + 
        "               GROUP BY SUB_ID, SEC_ID " + 
        "            ) PPD ON PPD.SEC_ID=LOT.SEC_ID " + 
        "                 AND PPD.SUB_ID=LOT.SUB_ID " + 
        "INNER JOIN ( SELECT SUB_ID,SEC_ID,LST_INV_PERIOD CURRENT_INVOICE_PERIOD " + 
        "                FROM INVOICE_PERIOD " + 
        "               WHERE SYSDATE BETWEEN LIM_INF AND LIM_SUP " + 
        "            ) CPD ON CPD.SEC_ID=LOT.SEC_ID " + 
        "                 AND CPD.SUB_ID=LOT.SUB_ID " + "LEFT  JOIN ( " + 
        " SELECT M.ACC_ID, " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
        " FROM       MOVEMENTS           M " + 
        " INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        " INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        " INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        " INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        " INNER JOIN ( SELECT SUB_ID,SEC_ID,MAX(LST_INV_PERIOD) LAST_INVOICE_PERIOD " + 
        "                FROM INVOICE_PERIOD " + 
        "               WHERE SYSDATE>LIM_SUP " + 
        "               GROUP BY SUB_ID, SEC_ID " + 
        "            ) CCC ON CCC.SEC_ID=L.SEC_ID " + 
        "                 AND CCC.SUB_ID=L.SUB_ID " + 
        " WHERE CG.CONG_SYSTEM = ? " + " AND M.MOVS_ID IN (?,?) " + 
        " AND M.MOV_APPLY_PERIOD <= CCC.LAST_INVOICE_PERIOD " + 
        " GROUP BY M.ACC_ID " + ") PP1 ON (ACC.ACC_ID = PP1.ACC_ID) " + 
        "LEFT JOIN ( " + " SELECT M.ACC_ID, " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
        " FROM       MOVEMENTS           M " + 
        " INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        " INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        " INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        " INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        " INNER JOIN ( SELECT SUB_ID,SEC_ID,MAX(LST_INV_PERIOD) LAST_INVOICE_PERIOD " + 
        "                FROM INVOICE_PERIOD " + 
        "               WHERE SYSDATE>LIM_SUP " + 
        "               GROUP BY SUB_ID, SEC_ID " + 
        "            ) CCC ON CCC.SEC_ID=L.SEC_ID " + 
        "                 AND CCC.SUB_ID=L.SUB_ID " + 
        " WHERE CG.CONG_SYSTEM = ? " + " AND M.MOVS_ID IN (?,?) " + 
        " AND M.MOV_APPLY_PERIOD <= CCC.LAST_INVOICE_PERIOD" + 
        " GROUP BY M.ACC_ID " + ") PP2 ON (ACC.ACC_ID = PP2.ACC_ID) " + 
        "LEFT JOIN ( " + " SELECT M.ACC_ID, " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
        " FROM       MOVEMENTS           M " + 
        " INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        " INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        " INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        " INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        " INNER JOIN ( SELECT SUB_ID,SEC_ID,LST_INV_PERIOD CURRENT_INVOICE_PERIOD " + 
        "                FROM INVOICE_PERIOD " + 
        "               WHERE SYSDATE BETWEEN LIM_INF AND LIM_SUP " + 
        "            ) CCC ON CCC.SEC_ID=L.SEC_ID " + 
        "                 AND CCC.SUB_ID=L.SUB_ID " + 
        " WHERE CG.CONG_SYSTEM = ? " + " AND M.MOVS_ID IN (?,?) " + 
        " AND M.MOV_APPLY_PERIOD <= CCC.CURRENT_INVOICE_PERIOD " + 
        " GROUP BY M.ACC_ID " + ") CP1 ON (ACC.ACC_ID = CP1.ACC_ID) " + 
        "LEFT JOIN ( " + " SELECT M.ACC_ID, " + 
        "  SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, " + 
        "  SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
        " FROM       MOVEMENTS           M " + 
        " INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        " INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        " INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        " INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        " INNER JOIN ( SELECT SUB_ID,SEC_ID,LST_INV_PERIOD CURRENT_INVOICE_PERIOD " + 
        "                FROM INVOICE_PERIOD " + 
        "               WHERE SYSDATE BETWEEN LIM_INF AND LIM_SUP " + 
        "            ) CCC ON CCC.SEC_ID=L.SEC_ID " + 
        "                 AND CCC.SUB_ID=L.SUB_ID " + 
        " WHERE CG.CONG_SYSTEM = ? " + " AND M.MOVS_ID IN (?,?) " + 
        " AND M.MOV_APPLY_PERIOD <= CCC.CURRENT_INVOICE_PERIOD " + 
        " GROUP BY M.ACC_ID " + ") CP2 ON (ACC.ACC_ID = CP2.ACC_ID)" + 
        "WHERE ACC.ACC_ID = ? ";
    //FIXME (Sin Limp. 20090819)

    public static boolean getTotalDue(long cuenta, HashMap hmRet, 
                                      Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(Constants.SIST_EMPRESA);
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(Constants.SIST_OUTER); 
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(Constants.SIST_EMPRESA);
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(Constants.SIST_OUTER);
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(cuenta));
        HashMap hmTmp = null;
        boolean totalDue = false;
        for (Iterator it = 
             DataAccessObject.select(GET_TOTAL_DUE, lParams, conGlobal, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            hmTmp = (HashMap)it.next();
            hmRet.putAll(hmTmp);
            totalDue = true;
        }
        return totalDue;
    }

    public static boolean validaCuentaPagoMultiple(List lTmp, String cuenta) {
        boolean band = true;
        for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
            PaysVO voTmp = (PaysVO)it.next();
            if (voTmp.getAccId() == Long.parseLong(cuenta))
                band = false;
        }
        return band;
    }

    public static PaysVO getCobrosCuentaPM(PaysVO voFilter, 
                                           Connection conGlobal, String localidad) throws SQLException {

        PaysVO voRet = null;
        List lParams = new ArrayList();
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(Constants.CONCEDIDO);
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(Constants.CONCEDIDO);
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(Constants.VENT_DIAS_RECARGO);
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        //Filtro clausulas where
        lParams.add(new String(Constants.ACTIV));
        lParams.add(new Long(voFilter.getAccId()));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(ACCOUNTS_VO_COBROS_SQL, lParams, conGlobal, 
                                    new ConnectorVO(localidad));
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            if (getTotalDue(voFilter.getAccId(), hmRow, conGlobal)) {
                voRet = (PaysVO)PaysVO.buildFromDO(hmRow);
                try {
                    AplicaPagosMngr.setTicketPeriod(voRet, "ULTIMO", localidad);
                } catch (SCAException e) {
                    log.debug("<< ERROR EN LA CONSTRUCCION DE LOS PERIODOS :" + 
                              e.getMessage());
                    throw new SQLException("<< ERROR EN LA CONSTRUCCION DE LOS PERIODOS");
                }
            }
        }
        return voRet;
    }

    public static final String GET_RECARGO_ACCOUNT = "" +
    "SELECT ACC.ACC_ID, CR.RTE_PERCENT_FEE PERCENT_SURCHARGE, \n" + 
    "              CR.RTE_PERCENT_FEE_TAX PERCENT_SURCHARGE_TAX,  \n" + 
    "               ROUND(((NVL (?, 0) * (CR.RTE_PERCENT_FEE / 100))/?)*?,2) MOV_PRICE,  \n" + 
    "              ROUND(((NVL (?, 0) * (CR.RTE_PERCENT_FEE / 100))/?)*?,2) MOV_SUBTOTAL,  \n" + 
    "               ROUND((((NVL (?, 0) * (CR.RTE_PERCENT_FEE / 100))/?)*?) * (CR.RTE_PERCENT_FEE_TAX / 100),2) MOV_AMOUNT_TAX1,  \n" +
    "               ROUND(" +
    "                     ROUND(((NVL (?, 0) * (CR.RTE_PERCENT_FEE / 100))/?)*?,2) + " +
    "                     ROUND((((NVL (?, 0) * (CR.RTE_PERCENT_FEE / 100))/?)*?) * (CR.RTE_PERCENT_FEE_TAX / 100),2) " +
    "               ,2) MOV_TOTAL, " + 
    "               CR.RTE_PERCENT_FEE_TAX MOV_PERCENT_TAX1," +
    "               'CREADO POR REF_PAGO: '||DECODE (?,'VENTANILLA',?, (SELECT MAX(PAYMENT_MASTER_ID) FROM PAYMENT_MASTER WHERE PAYMENT_ID = ?)) MOV_DESCRIPTION \n" + 
    "          FROM ACCOUNTS ACC INNER JOIN CAT_RATES CR ON (CR.RTE_ID = ACC.RTE_ID)   \n" + 
    "         WHERE ACC_ID = ?";
       

    public static List buildRecargoMovement(long cuenta, double amount, 
                                            String userId, String fuente, long payment,
                                            Connection con,CatCommercialCalendarVO voTemp, String localidad) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Double(amount));
        lParams.add(new Long(voTemp.getDias()));
        lParams.add(new Long(voTemp.getRetardo()));
        lParams.add(new Double(amount));
        lParams.add(new Long(voTemp.getDias()));
        lParams.add(new Long(voTemp.getRetardo()));
        lParams.add(new Double(amount));
        lParams.add(new Long(voTemp.getDias()));
        lParams.add(new Long(voTemp.getRetardo()));
        lParams.add(new Double(amount));
        lParams.add(new Long(voTemp.getDias()));
        lParams.add(new Long(voTemp.getRetardo()));
        lParams.add(new Double(amount));
        lParams.add(new Long(voTemp.getDias()));
        lParams.add(new Long(voTemp.getRetardo()));
        lParams.add(fuente);
        lParams.add(new Long(payment));
        lParams.add(new Long(payment));
        lParams.add(new Long(cuenta));
        for (Iterator it = 
             DataAccessObject.select(GET_RECARGO_ACCOUNT, lParams, con, 
                                     new ConnectorVO(localidad)).iterator(); 
             it.hasNext(); ) {
            MovementsDO doRet = 
                (MovementsDO)MovementsDO.buildFromDO((HashMap)it.next());
            
            //validamos MovPrice, si viene 0 entonces que no inserte movimiento.
            if(doRet.getMovPrice() >0){
                doRet.setCreatedUser(userId);
                doRet.setLastUpdateUser(userId);
                doRet.setConId(Constants.CON_ID_RECARGOS);
                doRet.setMovQuantity(1);
                doRet.setMovAmountDiscount(0);
                doRet.setMovAmountTax2(0);
                doRet.setMovAmountTax3(0);
                doRet.setMovPercentTax2(0);
                doRet.setMovPercentTax3(0);
                doRet.setMovSubsidyAmount(0);
                lRet.add(doRet);
            }
        }
        return lRet;
    }

    public static void addToList(List lista, long value) {
        boolean band = true;
        for (int i = 0; i < lista.size(); i++) {
            if (Long.parseLong(String.valueOf(lista.get(i))) == value)
                band = false;
        }
        if (band)
            lista.add(new Long(value));
    }
   

    private static final String GET_DIA_GRACIA_SQL = 
        "SELECT CASE\n" + 
        "          WHEN F_APLAZAMIENTO IS NOT NULL\n" + 
        "          THEN F_APLAZAMIENTO - F_PAGO\n" + 
        "          ELSE DECODE ( F_VENCIMIENTO, NULL, F_PAGO,F_VENCIMIENTO) + D_GRACIA - F_PAGO\n" + 
        "       END DIAS_GRACIA\n" + 
        "FROM\n" + 
        "(\n" + 
        "    SELECT  TO_DATE(?,'DD/MM/YYYY') F_PAGO,\n" + 
        "            (\n" + 
        "            SELECT HDEF_DEFERMENT_DATE\n" + 
        "              FROM HIS_DEFERMENT\n" + 
        "             WHERE ACC_ID = ?\n" + 
        "               AND HDEF_STATUS = ?\n" + 
        "               AND HDEF_PERIOD = (\n" + 
        "                                    SELECT MAX(CCC_PERIOD) FROM HIS_INVOICE\n" + 
        "                                    WHERE ACC_ID = ?\n" + 
        "                                 )\n" + 
        "           ) F_APLAZAMIENTO,\n" + 
        "           (\n" + 
        "            SELECT CCC_DUE_DATE\n" + 
        "              FROM HIS_INVOICE\n" + 
        "             WHERE ACC_ID = ?\n" + 
        "               AND CCC_PERIOD =\n" + 
        "                   (\n" + 
        "                    SELECT MAX(CCC_PERIOD) FROM HIS_INVOICE\n" + 
        "                    WHERE ACC_ID = ?\n" + 
        "                   )\n" + 
        "           ) F_VENCIMIENTO,\n" + 
        "           (\n" + 
        "            SELECT TO_NUMBER (VALUE)\n" + 
        "              FROM GENERAL_PARAMETERS\n" + 
        "             WHERE NAME = ?\n" + 
        "           ) D_GRACIA\n" + 
        "    FROM DUAL\n" + 
        ")";

    public static long getDiasGracia(long accId, 
                                     Date fecha, String localidad) throws SQLException {
        List lParams = new ArrayList();
        //lParams.add(fecha);
        lParams.add( Constants.DATE_FORMAT.format(fecha) );
        lParams.add(new Long(accId));
        lParams.add(Constants.CONCEDIDO);
        lParams.add(new Long(accId));
        lParams.add(new Long(accId));
        lParams.add(new Long(accId));
        lParams.add(Constants.VENT_DIAS_RECARGO);
        
        List lTmp = 
            DataAccessObject.select(GET_DIA_GRACIA_SQL, lParams, null, new ConnectorVO(localidad));
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("DIAS_GRACIA")).longValue();
        } else
            return 0;
    }
    
    private final static String DELETE_RECARGO =
    " DELETE from movements \n" + 
    " where 1=1 \n" + 
    " AND ACC_ID=? \n" +
    " AND MOVS_ID = ? \n" + 
    " AND MOV_DESCRIPTION LIKE 'CREADO POR REF_PAGO: '|| ? ";
    
    /**
     * Eliminar Recargos al cancelar el pago
     * @param con sesion a la BD
     * @param accId Cuenta
     * @param payId Referencia de Pago
     * @throws SQLException Error si ocurrio un error al eliminar el recargo
     * @author Leopoldo Benavente Cadena
     */
    public static void deleteReferencia(Connection con, long accId, long payId) throws SQLException {
        List lParams=new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(""+payId);
        DataAccessObject.executeUpdate(DELETE_RECARGO,lParams,con,new ConnectorVO());
    }

    public static final String GET_DATOS_SQL = 
        "SELECT CP.SUB_ID, CP.SEC_ID, CP.CCC_PERIOD \n" + 
        "FROM LOTS L INNER JOIN ACCOUNTS A\n" + 
        "ON(L.LOT_ID = A.LOT_ID), CURRENT_PERIOD CP\n" + 
        "WHERE L.SUB_ID=CP.SUB_ID AND L.SEC_ID = CP.SEC_ID\n" + 
        "AND A.ACC_ID = ?";
        
    public static CatCommercialCalendarVO getDatos(long accId, String localidad) throws SQLException {
        CatCommercialCalendarVO voTmp = null;
        List lParams = new ArrayList();
        lParams.add(new Long(accId));

        List lTmp = 
            DataAccessObject.select(GET_DATOS_SQL, lParams, null, new ConnectorVO(localidad));

        HashMap hm = (HashMap)lTmp.get(0);

        voTmp = 
                (CatCommercialCalendarVO)CatCommercialCalendarVO.buildFromDO(hm);
        return voTmp;

    }

    public static final String GET_DIAS_ATRASO = 
        "SELECT (TRUNC(BB.LIM_SUP) -TRUNC(AA.LIM_INF))DIAS, BB.CCC_DUE_DATE FROM\n" + 
        "(SELECT LIM_INF, SUB_ID, SEC_ID, CCC_PERIOD FROM \n" + 
        "(SELECT CCC_READ LIM_INF, SUB_ID, SEC_ID, \n" + 
        "CCC_PERIOD FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = TO_CHAR(ADD_MONTHS(TO_DATE(?,'YYYYMM'), -1),'YYYYMM')))AA, \n" + 
        "(SELECT LIM_SUP, SUB_ID, SEC_ID, CCC_PERIOD, CCC_DUE_DATE FROM\n" + 
        "(SELECT CCC_READ LIM_SUP, SUB_ID, SEC_ID, CCC_PERIOD,CCC_DUE_DATE FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = ?))BB \n" + 
        "WHERE 1=1 AND (AA.SUB_ID = BB.SUB_ID AND AA.SEC_ID = BB.SEC_ID)       ";


    public static CatCommercialCalendarVO getDiasAtraso(CatCommercialCalendarVO voFilter, String localidad) throws SQLException {

        List lParams = new ArrayList();
        lParams.add(new Long(voFilter.getSubId()));
        lParams.add(new Long(voFilter.getSecId()));
        lParams.add(voFilter.getCccPeriod());
        lParams.add(new Long(voFilter.getSubId()));
        lParams.add(new Long(voFilter.getSecId()));
        lParams.add(voFilter.getCccPeriod());
        CatCommercialCalendarVO voTmp = new CatCommercialCalendarVO();

        List lTmp = 
            DataAccessObject.select(GET_DIAS_ATRASO, lParams, null, new ConnectorVO(localidad));
        HashMap hm = (HashMap)lTmp.get(0);
        voTmp = 
                (CatCommercialCalendarVO)CatCommercialCalendarVO.buildFromDO(hm);

        return voTmp;
    }
    
    public static final String GET_DIAS_ATRASO2 = 
        "SELECT (TRUNC(BB.LIM_SUP) -TRUNC(AA.LIM_INF))DIAS,(TRUNC(?)-TRUNC(BB.CCC_DUE_DATE))RETARDO,BB.CCC_DUE_DATE FROM\n" + 
        "(SELECT LIM_INF, SUB_ID, SEC_ID, CCC_PERIOD FROM \n" + 
        "(SELECT CCC_READ LIM_INF, SUB_ID, SEC_ID, \n" + 
        "CCC_PERIOD FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = TO_CHAR(ADD_MONTHS(TO_DATE(?,'YYYYMM'), -1),'YYYYMM')))AA, \n" + 
        "(SELECT LIM_SUP, SUB_ID, SEC_ID, CCC_PERIOD, CCC_DUE_DATE FROM\n" + 
        "(SELECT CCC_READ LIM_SUP, SUB_ID, SEC_ID, CCC_PERIOD,CCC_DUE_DATE FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = ?))BB \n" + 
        "WHERE 1=1 AND (AA.SUB_ID = BB.SUB_ID AND AA.SEC_ID = BB.SEC_ID)       ";


    public static CatCommercialCalendarVO getDiasAtraso2(CatCommercialCalendarVO voFilter,Date fechaPago) throws SQLException {

        List lParams = new ArrayList();
        lParams.add(fechaPago);
        lParams.add(new Long(voFilter.getSubId()));
        lParams.add(new Long(voFilter.getSecId()));
        lParams.add(voFilter.getCccPeriod());
        lParams.add(new Long(voFilter.getSubId()));
        lParams.add(new Long(voFilter.getSecId()));
        lParams.add(voFilter.getCccPeriod());
        CatCommercialCalendarVO voTmp = new CatCommercialCalendarVO();

        List lTmp = 
            DataAccessObject.select(GET_DIAS_ATRASO2, lParams, null, new ConnectorVO());
        HashMap hm = (HashMap)lTmp.get(0);
        voTmp = 
                (CatCommercialCalendarVO)CatCommercialCalendarVO.buildFromDO(hm);

        return voTmp;
    }
   
    private static final String VALIDATE_HOUR_PAYMENT =
    "select  to_date(?, 'DD/MM/YYYY HH24:MI:SS') to_validate_date, max(payment_det_date) max_date,\n" + 
    "        case when to_date(?, 'DD/MM/YYYY HH24:MI:SS') < max(payment_det_date)\n" + 
    "        then max(payment_det_date) + numToDSInterval( 5, 'second' )\n" + 
    "        else to_date(?, 'DD/MM/YYYY HH24:MI:SS')\n" + 
    "        end new_date\n" + 
    "from payments p\n" + 
    "inner join payment_details pd on (p.payment_id = pd.payment_id)\n" + 
    "where 1=1\n";

    private static final String VALIDATE_HOUR_PAYMENT_WHERE =
    "and payment_date between trunc (to_date(?, 'DD/MM/YYYY HH24:MI:SS')) and ((trunc (to_date(?, 'DD/MM/YYYY HH24:MI:SS')) +1) -  numToDSInterval( 1, 'second' ))\n" + 
    "and payment_status in (?,?)";

    /**
     * Función que valida si la hora de una fecha es mayor a la de fechas existentes en Pagos
     * 
     * @param accId         Cuenta
     * @param dToValidate   Fecha a Validar
     * @return              Regresa fecha válida con la que se almacenará la información
     * @throws Exception
     */
     public static Date validateHourPayment(long accId, long folId, Date dToValidate, String localidad)throws Exception{
         String sSQL = VALIDATE_HOUR_PAYMENT;
         List lParams = new ArrayList();
         lParams.add(Constants.REPORTS_FORMAT.format(dToValidate));
         lParams.add(Constants.REPORTS_FORMAT.format(dToValidate));
         lParams.add(Constants.REPORTS_FORMAT.format(dToValidate));
         
         if(accId > 0){
             lParams.add(new Long(accId) );
             sSQL += "and acc_id = ?\n";
         }else if(folId > 0){
             lParams.add(new Long(folId) );
             sSQL += "and fol_id = ?\n";
         }
         
         
         lParams.add(Constants.REPORTS_FORMAT.format(dToValidate));
         lParams.add(Constants.REPORTS_FORMAT.format(dToValidate));
         lParams.add(Constants.APLICADO);
         lParams.add(Constants.POR_APLICAR);
         sSQL += VALIDATE_HOUR_PAYMENT_WHERE;
         
         List lTmp = DataAccessObject.select(sSQL,lParams, null, new ConnectorVO(localidad));
         if(lTmp.size() > 0){
             HashMap hmTmp = (HashMap)lTmp.get(0);
             return (Date)hmTmp.get("NEW_DATE");
         }
         else 
             return dToValidate;
     }
 
    private static final String GET_CURRENT_PERIOD = 
    "SELECT A.ACC_ID, CP.CCC_PERIOD, CP.SUB_ID, CP.SEC_ID\n" + 
    "FROM ACCOUNTS A\n" + 
    "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)\n" + 
    "INNER JOIN CURRENT_PERIOD CP ON(CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID)\n" + 
    "WHERE 1=1\n" + 
    "AND ACC_ID = ? ";
    
    public static String getCurrentPeriod(long accId, Connection con)throws Exception{
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        
        return (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD, lParams, con, new ConnectorVO()).get(0)).get("CCC_PERIOD");
    }
    
    public static void SaldarOuter(List listMovs, String cuenta,
                                          UsersVO voUser,
                                          Connection conGlobal, Date fecha, String localidad) throws SQLException {
    List lPagos = findPaymentsOuter(cuenta, conGlobal, localidad);
    log.debug("*** Pago de Outer ***");
    for (Iterator i = lPagos.iterator(); i.hasNext(); ) {
                PaymentsOuterDO doPayTmp = (PaymentsOuterDO)i.next();
                PaymentsOuterDO doPay = new PaymentsOuterDO();
                doPay.setPayId(doPayTmp.getPayId());
                doPay.setPayAmount(doPayTmp.getPayAmount());
                doPay.setPayAmountApplied(doPayTmp.getPayAmountApplied());
                doPay.setPayStatus(doPayTmp.getPayStatus());
                PaymentsOuterDO doPayFilter = new PaymentsOuterDO();
                doPayFilter.setPayId(doPay.getPayId());
                int cont = 0;
                List lMov = new ArrayList();
                for (Iterator j = listMovs.iterator(); 
                     j.hasNext() && (doPay.getPayAmount() != 
                                     doPay.getPayAmountApplied()); ) {
                    MovementsVO voTmp = (MovementsVO)j.next();
                    MovementsDO doTmp = voTmp;
                    double total = 
                        doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                        doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                        doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                    if (doTmp.getMovAmountPaid() != 
                        total) { //Si esta Saldado se lo salta
                        PayDetailsDO doPayDetail = new PayDetailsDO();
                        doCalculations(doPay, doPayDetail, doTmp, voUser, fecha);
                        //FIXME Se agrega el tipo de saldo que represante el detalle
                        doPayDetail.setPaymentBalanceType(voTmp.getTipoSaldo());
                        
                        PayDetailsDAO.insert(doPayDetail, conGlobal, localidad);
                        lMov.add(doTmp); //Añade Modificaciones de Movimientos
                    } else
                        lMov.add(doTmp);
                    cont++;
                }
                PaymentsOuterDAO.update(doPay, doPayFilter, conGlobal, localidad);
                //Copia los cambios de los movimientos
                refreshMovements(listMovs, lMov, cont);
            }
        }
        
    /*
     * Busca los pagos existentes de una cuenta en la tabla de Pagos Outer con estatus POR APLICAR, y los ordena
     * por fecha.
     *
    */
    private static final String QUERY_PAGOS_OUTER_SQL =
        "SELECT PAYMENT_ID, ACC_ID, USER_ID, PAYMENT_LOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, " +
        "PAYMENT_STATUS, STORE_ID " + "FROM PAYMENTS_OUTER " +
        "WHERE ACC_ID = ? AND PAYMENT_STATUS = ? " + "ORDER BY PAYMENT_DATE";
    
    /*
     * Función que busca los Pagos Limpieza de una cuenta con status POR APLICAR.
     *
     * @param cuenta número de cuenta que esta siendo procesada
     * @return regresa lista con los Pagos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
    */
    private static List findPaymentsOuter(String cuenta,
                                             Connection conGlobal, String localidad) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        lParams.add(Constants.POR_APLICAR);
        List lRet = new ArrayList();
        for (Iterator i =
             PaymentsOuterDAO.select(QUERY_PAGOS_OUTER_SQL, lParams, conGlobal,
                                 new ConnectorVO(localidad)).iterator(); i.hasNext();
        ) {
            lRet.add(PaymentsOuterDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    
    /**
     * Función que lleva a cabo la lógica de saldar un Movimiento
     * Según la cantidad que trae disponible un pago, checa si es posible saldar un Movimieto; si lo cubre totalmente
     * el Movimiento queda en status de PAGADO con y la cantidad pagada será igual a la del total del Movimiento; si no
     * se cubre totalmente el Movimiento el status queda PARCIALMENTE PAGADO, despues el PAGO ya no tendra cantidad 
     * disponible, su MONTO será igual al MONTO APLICADO.
     * 
     * @param doPay datos del Pago que esta siendo procesado.
     * @param doMov datos del Movimiento que esta siendo procesado.
     */
    private static void doCalculations(PaymentsOuterDO doPay, PayDetailsDO doPayDetail, MovementsDO doMov, 
                                       UsersVO voUser, Date fecha) {
         //Obtiene la cantidad que tiene disponible, y el saldo total del movimiento
         Date dNow = new Timestamp(System.currentTimeMillis());
         double amount = doPay.getPayAmount() - doPay.getPayAmountApplied();
         amount = ((double)Math.round(amount * 100)) / 100;
         double total = 
             doMov.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + 
             doMov.getMovAmountTax3() - doMov.getMovAmountDiscount() - 
             doMov.getMovSubsidyAmount();
         double saldoMov = total - doMov.getMovAmountPaid();
         doPayDetail.setPayId(doPay.getPayId());
         doPayDetail.setMovId(doMov.getMovId());
         doPayDetail.setCreatedUser(voUser.getUserId());
         doMov.setLastUpdateDateTime(dNow);
         doMov.setLastUpdateUser(voUser.getUserId());
         //Si Cubre todo le Movimiento le asigna estatus de PAGADO y cubre todo el saldo
         if ((((double)Math.round((amount) * 100)) / 100) >= 
             (((double)Math.round((saldoMov) * 100)) / 100)) {
             doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                             saldoMov) * 100)) / 
                                        100));
             doMov.setMovAmountPaid(total);
             doMov.setMovsId(Constants.STATUS_PAGADO);
             doPayDetail.setPaydetAmountApplied(saldoMov);
         }
         //Si no cubre la totalidad, asigna estatus de PAGADO PARCIALMENTE y cubre el monto segun la cantidad disponible
         else {
             doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                             amount) * 100)) / 
                                        100));
             doMov.setMovAmountPaid(doMov.getMovAmountPaid() + amount);
             doMov.setMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
             doPayDetail.setPaydetAmountApplied(amount);
         }
         //Si la cantidad a sido aplicada totalmente, cambia a estatus APLICADO e iguala sus cantidades
         if ((((double)Math.round((doPay.getPayAmount()) * 100)) / 100) == 
             (((double)Math.round((doPay.getPayAmountApplied()) * 100)) / 
              100)) {
             doPay.setPayStatus(Constants.APLICADO);
             doPay.setPayAmountApplied(doPay.getPayAmount());
         }
         doPayDetail.setPaymentDetDate(fecha);
    }
    
    
    public static void SaldarOuter(List listPays, List listDeailsOueter, List listMovs, 
                                          UsersVO voUser,
                                          Date dDate) throws SQLException {
        log.debug("*** Pago de Outer ***");
        List lRetP = new ArrayList();
        Date dNow = new Date();
        if (dDate == null)
            dNow = new Timestamp(System.currentTimeMillis());
        else
            dNow = dDate;
        for (Iterator i = listPays.iterator(); i.hasNext(); ) {
            PaymentsOuterDO doPay = (PaymentsOuterDO)i.next();
            int cont = 0;
            List lMov = new ArrayList();
            for (Iterator j = listMovs.iterator(); 
                 j.hasNext() && (doPay.getPayAmount() != 
                                 doPay.getPayAmountApplied()); ) {
                MovementsVO voTmp = (MovementsVO)j.next();
                MovementsDO doTmp = voTmp;
                double total = 
                    doTmp.getMovSubtotal() + doTmp.getMovAmountTax1() + 
                    doTmp.getMovAmountTax2() + doTmp.getMovAmountTax3() - 
                    doTmp.getMovAmountDiscount() - doTmp.getMovSubsidyAmount();
                if (doTmp.getMovAmountPaid() != 
                    total) { //Si esta Saldado se lo salta
                    PaymentDetailsOuterDO doPayDetail = new PaymentDetailsOuterDO();
                    doCalculations(doPay, doPayDetail, doTmp, voUser, dNow);
                    if (doPayDetail.getPaydetAmountApplied() != 0){ //Agregado por Salvador Moreno 08/07/2008
                        //FIXME Se agrega el tipo de saldo que represante el detalle
                        doPayDetail.setPaymentBalanceType(voTmp.getTipoSaldo());
                        listDeailsOueter.add(doPayDetail); //Añade Detalles de Pago
                    }
                    lMov.add(doTmp); //Añade Modificaciones de Movimientos
                } else
                    lMov.add(doTmp);
                cont++;

            }
            lRetP.add(doPay);
            refreshMovements(listMovs, lMov, cont);
        }
        listPays = lRetP;
    }
    
    /*
     * Función que inserta los Pagos Limpieza en la Base de Datos
     *
     * @param listPaysLimpieza contiene los Pagos que fueron procesados
     * @param conGlobal tipo de Conexión a usar
     * @throws SCAException lanza excepción en caso de error en la lógica
    */
    public static long insertPaymentsOuter(long paymentMasterId,
                                       List listPaysLimpieza, boolean createPaymentMaster,
                                       Connection conGlobal) throws SCAException {
                                       
        long lpaymentId = 0;
        try {
            for (Iterator i = listPaysLimpieza.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof PaymentsOuterDO) {
                    PaymentsOuterDO doPay = (PaymentsOuterDO)obj;
                    PaymentsOuterDAO.insert(doPay, conGlobal);

                    lpaymentId = doPay.getPayId();
                    
                    //En este escenario entra solo cuando haya pago a UNIMEX y no pago interno
                    if(createPaymentMaster){
                        PaymentMasterDO doPayMaster = new PaymentMasterDO();
                        doPayMaster.setPaymentMasterId(paymentMasterId);
                        doPayMaster.setPaymentOuterId(doPay.getPayId());
                        PaymentMasterDAO.insert(doPayMaster, conGlobal);
                    }
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lpaymentId;
    }
    
    public static void insertPaymentsDetails2(List listDetails, 
                                             Connection conGlobal, String localidad) throws SCAException {
            String aux = " ";
        try {
            for (Iterator i = listDetails.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof PayDetailsDO) {
                    PayDetailsDO doPayDet = (PayDetailsDO)obj;
                    aux = doPayDet.getPayId() + " " + doPayDet.getMovId();
                    PayDetailsDAO.insert(doPayDet, conGlobal, localidad);
                }
            }
        } catch (SQLException e) {
            log.error("Error en LLave PayDet= " + aux);
            throw new SCAException(e);
        }
    }
    
    
    /**
     * Función que lleva a cabo la lógica de saldar un Movimiento
     * Según la cantidad que trae disponible un pago, checa si es posible saldar un Movimieto; si lo cubre totalmente
     * el Movimiento queda en status de PAGADO con y la cantidad pagada será igual a la del total del Movimiento; si no
     * se cubre totalmente el Movimiento el status queda PARCIALMENTE PAGADO, despues el PAGO ya no tendra cantidad 
     * disponible, su MONTO será igual al MONTO APLICADO.
     * 
     * @param doPay datos del Pago que esta siendo procesado.
     * @param doMov datos del Movimiento que esta siendo procesado.
     */
    private static void doCalculations(PaymentsOuterDO doPay, PaymentDetailsOuterDO doPayDetail, MovementsDO doMov, 
                                       UsersVO voUser, Date fecha) {
         //Obtiene la cantidad que tiene disponible, y el saldo total del movimiento
         Date dNow = new Timestamp(System.currentTimeMillis());
         double amount = doPay.getPayAmount() - doPay.getPayAmountApplied();
         amount = ((double)Math.round(amount * 100)) / 100;
         double total = 
             doMov.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + 
             doMov.getMovAmountTax3() - doMov.getMovAmountDiscount() - 
             doMov.getMovSubsidyAmount();
         double saldoMov = total - doMov.getMovAmountPaid();
         doPayDetail.setPayId(doPay.getPayId());
         doPayDetail.setMovId(doMov.getMovId());
         doPayDetail.setCreatedUser(voUser.getUserId());
         doMov.setLastUpdateDateTime(dNow);
         doMov.setLastUpdateUser(voUser.getUserId());
         //Si Cubre todo le Movimiento le asigna estatus de PAGADO y cubre todo el saldo
         if ((((double)Math.round((amount) * 100)) / 100) >= 
             (((double)Math.round((saldoMov) * 100)) / 100)) {
             doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                             saldoMov) * 100)) / 
                                        100));
             doMov.setMovAmountPaid(total);
             doMov.setMovsId(Constants.STATUS_PAGADO);
             doPayDetail.setPaydetAmountApplied(saldoMov);
         }
         //Si no cubre la totalidad, asigna estatus de PAGADO PARCIALMENTE y cubre el monto segun la cantidad disponible
         else {
             doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                             amount) * 100)) / 
                                        100));
             doMov.setMovAmountPaid(doMov.getMovAmountPaid() + amount);
             doMov.setMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
             doPayDetail.setPaydetAmountApplied(amount);
         }
         //Si la cantidad a sido aplicada totalmente, cambia a estatus APLICADO e iguala sus cantidades
         if ((((double)Math.round((doPay.getPayAmount()) * 100)) / 100) == 
             (((double)Math.round((doPay.getPayAmountApplied()) * 100)) / 
              100)) {
             doPay.setPayStatus(Constants.APLICADO);
             doPay.setPayAmountApplied(doPay.getPayAmount());
         }
         doPayDetail.setPaymentDetDate(fecha);
    }
    
    public static void insertPaymentsDetailsOuter(List listDetails, 
                                             Connection conGlobal) throws SCAException {
        String aux = " ";
        try {
            for (Iterator i = listDetails.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof PaymentDetailsOuterDO) {
                    PaymentDetailsOuterDO doPayDet = (PaymentDetailsOuterDO)obj;
                    aux = doPayDet.getPayId() + " " + doPayDet.getMovId();
                    PaymentDetailsOuterDAO.insert(doPayDet, conGlobal);
                }
            }
        } catch (SQLException e) {
            log.error("Error en LLave PayDet= " + aux);
            throw new SCAException(e);
        }
    }
    
    private static String GET_SECUENCE_PAYMENTS_OUTER = 
        "SELECT SEQ_PAYMENTS_OUTER.NEXTVAL FROM DUAL";

    /**
     * Toma el número siguiente de la SECUENCIA con la que trabaja el trigger de la tabla de Payments y Payments2,
     * para ser usada en las transacciones que requieran un detalle de pago
     * 
     * @return regresa el numero siguiente de la secuencia
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getSecuenciaPagoOuter(Connection conGlobal, String localidad) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SECUENCE_PAYMENTS_OUTER, lParams, conGlobal, 
                                    new ConnectorVO(localidad));
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    private static String GET_PAYMENT_ID_PAYMENTS = 
        "SELECT PM.PAYMENT_ID FROM PAYMENT_MASTER PM WHERE PM.PAYMENT_MASTER_ID = ? ";

    /**
     * Consulta el Payment_ID tomando como referencia el PAYMENT_MASTER_ID,
     * 
     * @return regresa el Payment_ID
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getPaymentID(Connection conGlobal, long paymentid) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(paymentid));
        List lTmp = 
            DataAccessObject.select(GET_PAYMENT_ID_PAYMENTS, lParams, conGlobal, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("PAYMENT_ID")).longValue();
        } else
            return 0L;
    }
    
    /**
     * Función que inserta los Pagos EMPRESA en la Base de Datos
     * 
     * @param listPays contiene los Pagos que fueron procesados
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static void insertPayments(long paymentMasterId, List listPays, long lPaymentOuterId, 
                                      Connection conGlobal, String localidad) throws SCAException {
        try {
            for (Iterator i = listPays.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof PaysDO) {
                    PaysDO doPay = (PaysDO)obj;
                    PaysDAO.insert(doPay, conGlobal, localidad);
                    PaymentMasterDO doPayMaster = new PaymentMasterDO();
                    doPayMaster.setPaymentMasterId(paymentMasterId);
                    doPayMaster.setPaymentId(doPay.getPayId());
                    if(lPaymentOuterId !=0)
                        doPayMaster.setPaymentOuterId(lPaymentOuterId);
                    PaymentMasterDAO.insert(doPayMaster, conGlobal, localidad);
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    
    
    public static void doCalculationsOut(PaysDO doPay, MovementsDO doMov, UsersVO voUser, 
                                      Date fecha,  PaymentDetailsOuterDO paymentDetailsOuterDO, 
                                      long paymentId, PaymentsOuterDO paymentOuterDO) { //varible fecha es la que escoge el cliente
        //Obtiene la cantidad que tiene disponible, y el saldo total del movimiento
        Date dNow = new Timestamp(System.currentTimeMillis());
        double amount = doPay.getPayAmount() - doPay.getPayAmountApplied();
        amount = ((double)Math.round(amount * 100)) / 100;
        double total = 
            doMov.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + 
            doMov.getMovAmountTax3() - doMov.getMovAmountDiscount() - 
            doMov.getMovSubsidyAmount();
        double saldoMov = total - doMov.getMovAmountPaid();
        
        paymentOuterDO.setPayDate(dNow);
        
        paymentDetailsOuterDO.setPayId(paymentId);
        
        paymentDetailsOuterDO.setMovId(doMov.getMovId());
        paymentDetailsOuterDO.setCreatedUser(voUser.getUserId());
        doMov.setLastUpdateDateTime(dNow);
        doMov.setLastUpdateUser(voUser.getUserId());
        //Si Cubre todo le Movimiento le asigna estatus de PAGADO y cubre todo el saldo
        if ((((double)Math.round((amount) * 100)) / 100) >= 
            (((double)Math.round((saldoMov) * 100)) / 100)) {
            doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                            saldoMov) * 100)) / 
                                       100));
            doMov.setMovAmountPaid(total);
            doMov.setMovsId(Constants.STATUS_PAGADO);
            paymentDetailsOuterDO.setPaydetAmountApplied(saldoMov);
            paymentOuterDO.setPayAmount(saldoMov);
            paymentOuterDO.setPayAmountApplied(saldoMov);
        }
        //Si no cubre la totalidad, asigna estatus de PAGADO PARCIALMENTE y cubre el monto segun la cantidad disponible
        else {
            doPay.setPayAmountApplied((((double)Math.round((doPay.getPayAmountApplied() + 
                                                            amount) * 100)) / 
                                       100));
            doMov.setMovAmountPaid(doMov.getMovAmountPaid() + amount);
            doMov.setMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
            paymentDetailsOuterDO.setPaydetAmountApplied(amount);
            
            paymentOuterDO.setPayAmount(amount);
            paymentOuterDO.setPayAmountApplied(amount);
        }
        //Si la cantidad a sido aplicada totalmente, cambia a estatus APLICADO e iguala sus cantidades
        if ((((double)Math.round((doPay.getPayAmount()) * 100)) / 100) == 
            (((double)Math.round((doPay.getPayAmountApplied()) * 100)) / 
             100)) {
            doPay.setPayStatus(Constants.APLICADO);
            doPay.setPayAmountApplied(doPay.getPayAmount());
        }
        paymentDetailsOuterDO.setPaymentDetDate(fecha);
    }
}
