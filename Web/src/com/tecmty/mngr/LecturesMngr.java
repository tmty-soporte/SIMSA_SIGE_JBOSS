package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LecturesForm;
import com.tecmty.util.ComboBean;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class LecturesMngr {
    private static Log log = LogFactory.getLog(LecturesMngr.class);

    /**
     * @param anmInfo es la Anomalia de la cual queremos obtener su prioridad
     * @return Regresa la prioridad de la Anomalia Informativa requerida
     */
    public static long prioridadAnmInfo(String anmInfo) {
        long longRet = 0;

        switch (Integer.valueOf(anmInfo).intValue()) {

        case 31:
            longRet = 10;
            break;
        case 32:
            longRet = 9;
            break;
        case 33:
            longRet = 1;
            break;
        case 34:
            longRet = 8;
            break;
        case 35:
            longRet = 7;
            break;
        case 36:
            longRet = 2;
            break;
        case 37:
            longRet = 3;
            break;
        case 38:
            longRet = 11;
            break;
        case 39:
            longRet = 6;
            break;
        case 40:
            longRet = 5;
            break;
        case 41:
            longRet = 12;
            break;
        case 42:
            longRet = 4;
            break;

        }
        return longRet;
    }

    /** 
     * Ordena Anomalias Informativas por prioridad
     * 
     * @param a contiene las Anomalias Informativas a ordenar
     * @return Regresa un arreglo con las Anomalias Informativas ordenadas 
     */
    public static String[] ordenaPrioridadAnm(String[] a) {
        for (int it = 1; it < a.length; it++) {
            for (int j = 0; j < a.length - 1; j++) {
                if (prioridadAnmInfo(a[j]) > prioridadAnmInfo(a[j + 1])) {
                    String temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
        return a;
    }

    /**
     * Separa las 3 posibles anomalias contenidas en el archivo de lecturas
     * 
     * Verifica el tipo de anomalia y su valor segun la lectura 
     * @param sAnomalias son las anomalias concatenadas en un String
     * @param lectura es el valor de la lectura obtenida del archivo
     * @return Regresa un HashMap con el valor de las anomalias ordenadas por tipo
     */
    public static HashMap getAnomaliasValidate(String sAnomalias, 
                                               double lectura) {
        long anomalia = 0, anomaliaInfo1 = 41, anomaliaInfo2 = 41;
        String sAnomalia1, sAnomalia2, sAnomalia3;
        HashMap hmRet = new HashMap();
        sAnomalias = sAnomalias.replaceFirst("  ", "");
        if (sAnomalias.length() == 6) {
            sAnomalia1 = sAnomalias.subSequence(0, 2).toString();
            sAnomalia2 = sAnomalias.subSequence(2, 4).toString();
            sAnomalia3 = sAnomalias.subSequence(4, 6).toString();
            if (sAnomalia1.equals(sAnomalia2) && 
                sAnomalia2.equals(sAnomalia3)) {

                if (Long.parseLong(sAnomalia1) < 30 && lectura == 0)
                    anomalia = Long.parseLong(sAnomalia1);
                if (Long.parseLong(sAnomalia1) > 30)
                    anomaliaInfo1 = Long.parseLong(sAnomalia1);

            } else {

                if (Long.parseLong(sAnomalia1) < 30) {
                    if (lectura == 0)
                        anomalia = Long.parseLong(sAnomalia1);
                    if (Long.parseLong(sAnomalia2) > 30) {
                        anomaliaInfo1 = Long.parseLong(sAnomalia2);
                        if (Long.parseLong(sAnomalia3) > 30)
                            anomaliaInfo2 = Long.parseLong(sAnomalia3);
                    } else if (Long.parseLong(sAnomalia3) > 30)
                        anomaliaInfo1 = Long.parseLong(sAnomalia3);
                } else {
                    if (Long.parseLong(sAnomalia2) < 30) {
                        if (lectura == 0)
                            anomalia = Long.parseLong(sAnomalia2);
                        if (Long.parseLong(sAnomalia1) > 30) {
                            anomaliaInfo1 = Long.parseLong(sAnomalia1);
                            if (Long.parseLong(sAnomalia3) > 30)
                                anomaliaInfo2 = Long.parseLong(sAnomalia3);
                        } else if (Long.parseLong(sAnomalia3) > 30)
                            anomaliaInfo1 = Long.parseLong(sAnomalia3);
                    } else {
                        if (Long.parseLong(sAnomalia3) < 30) {
                            if (lectura == 0)
                                anomalia = Long.parseLong(sAnomalia3);
                            if (Long.parseLong(sAnomalia2) > 30) {
                                anomaliaInfo1 = Long.parseLong(sAnomalia2);
                                if (Long.parseLong(sAnomalia1) > 30)
                                    anomaliaInfo2 = Long.parseLong(sAnomalia1);
                            } else if (Long.parseLong(sAnomalia1) > 30)
                                anomaliaInfo1 = Long.parseLong(sAnomalia1);
                        }
                    }
                }
                if (Long.parseLong(sAnomalia1) > 30 && 
                    Long.parseLong(sAnomalia2) > 30 && 
                    Long.parseLong(sAnomalia3) > 30) {
                    String[] aTmp = { sAnomalia1, sAnomalia2, sAnomalia3 };
                    aTmp = ordenaPrioridadAnm(aTmp);
                    anomaliaInfo1 = Long.parseLong(aTmp[0]);
                    anomaliaInfo2 = Long.parseLong(aTmp[1]);
                }

            }
        }
        if (sAnomalias.length() == 4) {
            sAnomalia1 = sAnomalias.subSequence(0, 2).toString();
            sAnomalia2 = sAnomalias.subSequence(2, 4).toString();
            if (sAnomalia1.equals(sAnomalia2)) {

                if (Long.parseLong(sAnomalia1) < 30 && lectura == 0)
                    anomalia = Long.parseLong(sAnomalia1);
                if (Long.parseLong(sAnomalia1) > 30)
                    anomaliaInfo1 = Long.parseLong(sAnomalia1);

            } else {
                if (Long.parseLong(sAnomalia1) < 30) {
                    if (lectura == 0)
                        anomalia = Long.parseLong(sAnomalia1);
                    if (Long.parseLong(sAnomalia2) > 30)
                        anomaliaInfo1 = Long.parseLong(sAnomalia2);
                } else {
                    if (Long.parseLong(sAnomalia2) < 30) {
                        if (lectura == 0)
                            anomalia = Long.parseLong(sAnomalia2);
                        if (Long.parseLong(sAnomalia1) > 30)
                            anomaliaInfo1 = Long.parseLong(sAnomalia1);
                    }
                }
            }
        }
        if (sAnomalias.length() == 2) {
            if (Long.parseLong(sAnomalias) < 30 && lectura == 0)
                anomalia = Long.parseLong(sAnomalias);
            if (Long.parseLong(sAnomalias) > 30)
                anomaliaInfo1 = Long.parseLong(sAnomalias);
        }
        hmRet.put("anomalia", new Long(anomalia));
        hmRet.put("anomaliaInfo1", new Long(anomaliaInfo1));
        hmRet.put("anomaliaInfo2", new Long(anomaliaInfo2));

        return hmRet;
    }

    /**
     * Crea un LecturesDO segun los datos obtenidos del archivo de lecturas.
     *
     * @param subsistema 
     * @param sector
     * @param cuenta
     * @param lecturista
     * @param lectura
     * @param medidor
     * @param dNow fecha actual
     * @param user
     * @return Regresa el LecturesDO con todos los campos llenos
     */
    public static LecturesVO getLecturesVO(long subsistema, 
                                           long sector, long cuenta, 
                                           long lecturista, double lectura, 
                                           String medidor, long anomaliaId,long anomaliaInfo,Date lectDate,double factorCorreccion,String comentarios, 
                                           Date dNow, UserSession user) {
        LecturesVO doRet = new LecturesVO();
        doRet.setCreatedUser(user.getUserId());
        doRet.setComercialCal("");
        doRet.setLastUpdateUser(user.getUserId());
        doRet.setLastUpdateDateTime(dNow);
        doRet.setCreatedDatetime(dNow);
        doRet.setAccId(cuenta);
        doRet.setRdrId(lecturista);
        doRet.setAnmId(anomaliaId);
        doRet.setLectRouteReg(comentarios);
        if(anomaliaInfo != 0){
            doRet.setAnmInfo1(anomaliaInfo);
        }
        //doRet.setAnmInfo2(0);
        doRet.setLectLecture(lectura);
        doRet.setLectCaptType(Constants.REGISTRADA_ARCHIVO);
        doRet.setLectStatus(Constants.POR_VALIDAR);
        doRet.setSecId(sector);
        doRet.setSubId(subsistema);
        doRet.setMetId(medidor);
        doRet.setCompleto(true);
        doRet.setLectDate(lectDate);
        if(factorCorreccion != 0){
            doRet.setCorrectionFactor(factorCorreccion);
        }

        return doRet;
    }

    /**
     * Verifica si el registro que esta siendo leido esta dentro del calendario comercial actual
     
     * @param fecha es la fecha en que fue tomada la lectura
     * @param sector
     * @param hmCurrentPeriod Hashmap que contiene las fechas validas de lectura para el sector 
     * @param request
     * @return Regresa un boleano que indica si la lectura es valida o no segun su fecha
     */
    public static boolean verificaCalComercial(String fecha, String sector, 
                                               String subsistema, 
                                               HashMap hmCurrentPeriod, 
                                               HttpServletRequest request) {
        String fechaLectura = "";
        HashMap hmTmp = new HashMap();
        try {
            hmTmp = 
                    getCurrentPeriod(Constants.DATE_FORMAT.parse(fecha), Long.parseLong(subsistema), Long.parseLong(sector));
        } catch (ParseException e) {
            log.error(e.getMessage());
        }
        if (hmTmp != null)
            fechaLectura = hmTmp.get(sector).toString();
        if (fechaLectura.equals(hmCurrentPeriod.get(sector).toString()))
            return true;
        else {
            request.setAttribute("fechaNoValida", 
                                 Constants.FECHA_LECTURA_INCORRECTA);
            return false;
        }
    }

    private static final String GET_PDA_PATH_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'FACT_PDA_PATH_UP'";

    /**
     * @return Regresa la ruta de la cual seran leidos los archivos de lecturas
     */
    public static String getPathUp() {
        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(GET_PDA_PATH_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el Path para guardar el archivo de Lecturas de la tabla de General Parameters");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    private static final String GET_PDA_PATH_BCK_UP_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'FACT_PDA_PATH_BCKUP'";

    /**
     * @return Regresa la ruta en la cual seran guardados los archivos de lecturas despues de haber 
     *         insertados los registros 
     */
    public static String getPathBackUp() {
        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(GET_PDA_PATH_BCK_UP_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el Path para guardar los archivos de Lecturas insertados");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    private static final String GET_ACC_RDR_ANM_SQL = 
        "SELECT ACC_ID FROM ACCOUNTS WHERE ACC_ID = ?" + " UNION" + 
        " SELECT RDR_ID FROM READERS WHERE RDR_ID = ?" + " UNION" + 
        " SELECT ANM_ID FROM CAT_ANOMALIES WHERE ANM_ID = ?";

    /**
     * Verifica si la cuenta, lecturista y anomalia obtenidos del registro del archivo existen en la base de datos 
     * 
     * @param accId cuenta
     * @param rdrId lecturista  
     * @param anmId anomalia
     * @return Regresa un boleano que indica si los datos son validos o no 
     * @throws SQLException Por si hay un error de SQL
     */
    public static boolean verificaCamposLecturas(long accId, long rdrId, 
                                                 long anmId) throws SQLException {

        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new Long(rdrId));
        lParams.add(new Long(anmId));
        lTmp = 
DataAccessObject.select(GET_ACC_RDR_ANM_SQL, lParams, null, new ConnectorVO());

        if (lTmp.size() == 3)
            return true;
        else
            return false;
    }
    private static String QUERY_LECTURISTAS_SQL = 
        "SELECT USR.NAME ||' '||USR.LASTNAME1||' '||USR.LASTNAME2 NAME,RDR.RDR_ID " + 
        "FROM READERS RDR " + 
        "INNER JOIN CAT_USERS USR ON (RDR.USER_ID = USR.USER_ID) ";

    /**
     * @return Regresa una lista con los nombres de los lecturistas que existen registrados en la BD
     * @throws SQLException Por si hay un error de SQL 
     */
    public static List getLecturistasName() {
        List lRet = new ArrayList();
        try {
            lRet = 
DataAccessObject.select(QUERY_LECTURISTAS_SQL, null, "NAME", null, 
                        new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static final String GET_ANM_DESCRIPTION_SQL = 
        "SELECT ANM_ID,ANM_DESCRIPTION FROM CAT_ANOMALIES ";

    /**
     * @return Regresa un HashMap con los Id´s de las anomalias como llave y su descripción como valor
     */
    public static HashMap getAnmDescription() {

        HashMap hmRet = new HashMap();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(GET_ANM_DESCRIPTION_SQL, null, 
                                         "ANM_DESCRIPTION", null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                hmRet.put(Long.toString(((Double)hmTmp.get("ANM_ID")).longValue()), 
                          hmTmp.get("ANM_DESCRIPTION").toString());
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return hmRet;
    }
    private static final String GET_ANM_INFO_SQL = 
        "SELECT ANM_INFO_ID,ANM_INFO_DESCRIPTION FROM CAT_ANOMALIES_INFO";

    /**
     * @return Regresa una lista de combos (llave,valor) con los nombres de las Anomalias Informativas que existen registrados en la BD
     * @throws SQLException Por si hay un error de SQL
     */
    public static List getAnomaliasInfoCombo() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(GET_ANM_INFO_SQL, null, "ANM_INFO_ID", 
                                     null, new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            String key = 
                Long.toString(((Double)hmTmp.get("ANM_INFO_ID")).longValue());
            ComboBean cbTmp = 
                new ComboBean(key, (String)hmTmp.get("ANM_INFO_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }


    private static final String GET_ACC_VERIFY_SQL = 
        "SELECT ACC.ACC_ID,LOT.SEC_ID,LOT.SUB_ID,SS.SXS_BILL_STATUS " + 
        "FROM ACCOUNTS ACC " + 
        "INNER JOIN LOTS      LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "LEFT  JOIN SUB_X_SEC  SS ON (LOT.SEC_ID = SS.SEC_ID AND LOT.SUB_ID = SS.SUB_ID) " + 
        "WHERE ACC.ACC_ID = ? AND ACC.ACC_STATUS = ? ";

    /**
     * Verifica si la cuenta existe en la BD y si tiene alguna lectura capturada para el periodo en curso
     * 
     * @param cuenta
     * @param fecha
     * @param registros
     * @param request 
     * @return Regresa un boleano que indica si la cuenta es correcta para ser insertada o no
     */
    public static boolean verificaCuenta(String cuenta, String subsistema, 
                                         String sector, String fecha, 
                                         List registros, 
                                         HttpServletRequest request) {
        int existe = 0;
        HashMap hmCurrentPeriod = new HashMap();
        List lTmpExisteCuenta = new ArrayList();
        List lTmpExisteLectura = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(cuenta)));
        lParams.add(new String(Constants.ACTIV));
        try {
            lTmpExisteCuenta = 
                    DataAccessObject.select(GET_ACC_VERIFY_SQL, lParams, null, 
                                            new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        if (lTmpExisteCuenta.size() != 0) {
            HashMap hmTmp = (HashMap)lTmpExisteCuenta.get(0);
            if (((Double)hmTmp.get("SUB_ID")).doubleValue() != 
                Double.parseDouble(subsistema) && 
                ((Double)hmTmp.get("SEC_ID")).doubleValue() != 
                Double.parseDouble(sector)) {
                request.setAttribute("subsecNoValido", 
                                     Constants.CUENTA + cuenta + 
                                     Constants.NO_PERTENECE + 
                                     Constants.SUBSISTEMA + subsistema + 
                                     Constants.SECTOR + sector);
                return false;
            }
            if (((Double)hmTmp.get("SUB_ID")).doubleValue() != 
                Double.parseDouble(subsistema)) {
                request.setAttribute("subsecNoValido", 
                                     Constants.CUENTA + cuenta + 
                                     Constants.NO_PERTENECE + 
                                     Constants.SUBSISTEMA + subsistema);
                return false;
            }
            if (((Double)hmTmp.get("SEC_ID")).doubleValue() != 
                Double.parseDouble(sector)) {
                request.setAttribute("subsecNoValido", 
                                     Constants.CUENTA + cuenta + 
                                     Constants.NO_PERTENECE + 
                                     Constants.SECTOR + sector);
                return false;
            }
            if (!hmTmp.get("SXS_BILL_STATUS").toString().equals(Constants.REGISTRO_DE_LECTURAS)) {
                request.setAttribute("subsecNoValido", 
                                     Constants.SUBSISTEMA + subsistema + 
                                     Constants.SECTOR + sector + 
                                     Constants.FUERA_PERIODO + 
                                     Constants.REGISTRO_DE_LECTURAS);
                return false;
            }
            try {
                hmCurrentPeriod = 
                        LecturesMngr.getCurrentPeriod(Constants.DATE_FORMAT.parse(fecha), 
                                                      Long.parseLong(subsistema),
                                                      Long.parseLong(sector));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
            String calComercial = "";
            if (hmCurrentPeriod != null)
                calComercial = hmCurrentPeriod.get(sector).toString();
            try {
                lParams = new ArrayList();
                lParams.add(new Long(Long.parseLong(cuenta)));
                lParams.add(new String(calComercial));
                lTmpExisteLectura = 
                        DataAccessObject.select("SELECT ACC_ID FROM LECTURES WHERE ACC_ID = ? AND CCAL_ID = ?", 
                                                lParams, null, 
                                                new ConnectorVO());
                if (registros.size() != 0) {
                    for (Iterator iterator = registros.iterator(); 
                         iterator.hasNext(); ) {
                        LecturesDO doRow = (LecturesDO)iterator.next();
                        if (doRow.getAccId() == Long.parseLong(cuenta) && 
                            calComercial.equals(doRow.getComercialCal())) {
                            existe++;
                        }
                    }
                }
                if (lTmpExisteLectura.size() != 0 || existe > 0) {
                    request.setAttribute("cuentaNoValida", 
                                         Constants.CUENTA + cuenta + 
                                         Constants.LECTURA_CAPTURADA);
                    return false;
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        } else {
            request.setAttribute("cuentaNoValida", 
                                 Constants.CUENTA + cuenta + Constants.NO_EXISTE);
            return false;
        }
        return true;

    }
    private static final String GET_LECTURE_AVERAGE_SQL = 
        "with periodo as\n" + 
        "(\n" + 
        "    SELECT ACC_ID, PREV_PERIOD, PERIOD, LIM_INF_ANT PREV_INI, LIM_SUP_ANT PREV_FIN\n" + 
        "    FROM PREVIOUS_PERIOD PP,\n" + 
        "    (\n" + 
        "        SELECT acc_id, TO_CHAR (ADD_MONTHS (TO_DATE (MAX (ccal_id),'YYYYMM'),-1),'YYYYMM') PREV_PERIOD, max(ccal_id) PERIOD, \n" + 
        "               SUB_ID, sec_id\n" + 
        "         FROM lectures\n" + 
        "        WHERE acc_id = ?\n" + 
        "     GROUP BY acc_id, SUB_ID, SEC_ID\n" + 
        "    ) PERIODS\n" + 
        "    WHERE PP.CCC_PERIOD_ANT = PERIODS.PREV_PERIOD\n" + 
        "      AND PP.SUB_ID = PERIODS.sub_id\n" + 
        "      AND PP.SEC_ID = PERIODS.sec_id\n" + 
        "), LECTURE AS\n" + 
        "(\n" + 
        "    SELECT p.acc_id, lect_lecture\n" + 
        "      FROM lectures l,\n" + 
        "           PERIODO P\n" + 
        "     WHERE l.ccal_id = p.prev_period\n" + 
        "       AND p.acc_id = l.acc_id\n" + 
        "), MICRO AS\n" + 
        "(\n" + 
        "    Select acc_id, MIC_LECTURE_METER_INS lect_inst\n" + 
        "      from micro_med\n" + 
        "     where mic_id in\n" + 
        "         (\n" + 
        "            select max(mm.mic_id)\n" + 
        "            from micro_med mm,\n" + 
        "                 periodo p\n" + 
        "            where mm.acc_id = p.acc_id\n" + 
        "              AND To_date(mm.MIC_EXECUTION_DATE) BETWEEN p.PREV_INI AND  p.PREV_FIN\n" + 
        "              AND MM.JOB_ID IN (?,?) AND MM.MIC_STATUS = ? \n" + 
        "         )\n" + 
        ")\n" + 
        "select p.acc_id, l.lect_lecture, m.lect_inst, a.ACC_AVERAGE_CONSUMPTION, ct.RTE_PERCENT_CONSUMPTION\n" + 
        "  from periodo p,\n" + 
        "       lecture l,\n" + 
        "       micro m,\n" + 
        "       accounts a,\n" + 
        "       cat_rates ct\n" + 
        "where p.acc_id = l.acc_id (+)\n" + 
        "  and p.acc_id = m.acc_id (+)\n" + 
        "  and p.acc_id = a.acc_id\n" + 
        "  and a.rte_id = ct.rte_id\n";

    /**
     * Calcula el consumo de una cuenta segun la lectura actual, el consumo promedio y la lectura anterior 
     * 
     * @param cuenta
     * @param lectura 
     * @return Regresa una cadena que nos dice si el consumo fue alto, bajo o normal
     */
    public static String calculaTipoConsumo(long cuenta, double lectura) {        
        String tipoConsumo = "normal";
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        lParams.add(new Long(Constants.JOBID_CAMBIO_MED));
        lParams.add(new String(Constants.TERMINADA));        
        HashMap hmTmp = new HashMap();
        try {

            lTmp = DataAccessObject.select(GET_LECTURE_AVERAGE_SQL, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() != 0) {
            hmTmp = (HashMap)lTmp.get(0);
            double lecturaAnterior = 0;
            if (hmTmp.get("LAST_LECTURE") != null) {
                lecturaAnterior = ((Double)hmTmp.get("LAST_LECTURE")).doubleValue();
            } else {
                lecturaAnterior = ((Double)hmTmp.get("LECT_INST")).doubleValue();
            }
            double promedioActual = ((Double)hmTmp.get("ACC_AVERAGE_CONSUMPTION")).doubleValue();
            double rtePercentConsumption = ((Double)hmTmp.get("RTE_PERCENT_CONSUMPTION")).doubleValue();
            double calConsumo = lectura - lecturaAnterior;
        
            if (calConsumo >= promedioActual + (promedioActual * ( rtePercentConsumption / 100 ) )) {
                tipoConsumo = "consumoAlto";
            }
            if (calConsumo <= promedioActual - (promedioActual * ( rtePercentConsumption / 100 ) )) {
                tipoConsumo = "consumoBajo";
            }            
        }
        return tipoConsumo;
    }
    
    private static final String GET_ACC_VO_SQL = 
        "SELECT DISTINCT A.ACC_ID,A.CAC_ID," + 
        "L.SEC_ID,L.SUB_ID,SS.SXS_BILL_STATUS,CP.CCC_PERIOD,NVL(LL.LECT_LECTURE,0)LECT_LECTURE," + 
        "TO_DATE(TO_CHAR(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy')LIM_INF,TO_DATE(TO_CHAR(CP.LIM_SUP,'dd/mm/yyyy'),'dd/mm/yyyy')LIM_SUP," +
        "CASE WHEN ss.sub_id = ? AND ss.sec_id = ? THEN 'TRUE' ELSE 'FALSE' END SXS_RIGHT " + 
        "FROM ACCOUNTS A " + 
        "INNER JOIN LOTS           L  ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (L.SUB_ID = CP.SUB_ID AND L.SEC_ID = CP.SEC_ID) " + 
        "INNER JOIN PREVIOUS_PERIOD PP ON (PP.SUB_ID = CP.SUB_ID AND PP.SEC_ID = CP.SEC_ID) " + 
        "LEFT  JOIN SUB_X_SEC      SS ON (L.SEC_ID = SS.SEC_ID AND L.SUB_ID = SS.SUB_ID) " + 
        "LEFT  JOIN LECTURES   LL ON  (LL.ACC_ID = A.ACC_ID AND LL.CCAL_ID = PP.CCC_PERIOD_ANT) " + 
        "WHERE A.ACC_ID in ( ? ";

    /**
     * Hace una verificacion de errores de los datos que quieren ser ingresados a la tabla de Lecturas 
     * Valida que las cuentas,lecturista y anomalias a insertar existan (esta parte es lo que esta comentado) (*)
     * Verifica si las fechas de lectura corresponden al periodo en curso
     * Sustituye las anomalias leidas si es que no cumplen con ciertas reglas de negocio
     * @param lRegs es una Lista de LecturesDO que contienen los datos a insertar
     * @param porcentajeMenores es el porcentaje permitido de lecturas menores, que sirve para validar si un archivo es antiguo ya que las lecturas tienen que incrementarse cada mes
     * @return Regresa una lista de LecturesDO con todos los datos si las validaciones fueron exitosas, en caso contrario regresa una lista con el numero de errores encontrados
     */
    public static HashMap verificaCamposLecturasLista(List lRegs,long subsistema,long sector, 
                                                      long porcentajeMenores) {
        HashMap hmRet = new HashMap();
        List lParams = 
            new ArrayList(); // Parámetros para el query GET_ACC_VO_SQL
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        LecturesVO doRow = new LecturesVO();
        String queryACC = GET_ACC_VO_SQL;

        // Elimina de la lista los registros incompletos
        for (int i = lRegs.size() - 1; i >= 0; i--) {
            doRow = (LecturesVO)lRegs.get(i);
            if (!doRow.isCompleto()) {
                lRegs.remove(i);
                log.debug("Elemento " + (i+1) + " incorrecto.");
            }
        }
        if (lRegs.size() > 0) {

            // Arma los querys con los parámetros necesarios
            for (int i = 0; i < lRegs.size(); i++) {
                doRow = (LecturesVO)lRegs.get(i);
                lParams.add(new Long(doRow.getAccId()));
                if (i > 0) {
                    queryACC += ",? ";
                }

            }

            List lTmpACC = new ArrayList();
           
            try {

                //Devuelven una lista con los datos que en realidad se encuentran en la BD 
                lTmpACC = 
                        DataAccessObject.select(queryACC + ")", lParams, null, 
                                                new ConnectorVO());

            } catch (SQLException e) {
                log.error(e.getMessage());
            }

            long lecturasMenores = 0;
            long fueraPeriodo = 0;
           
            HashMap hmTmp = new HashMap();
            HashMap hmCac = new HashMap(); // Clase de cuenta
            HashMap hmLimSup = 
                new HashMap(); // Limite Superior del Calendario Comercial
            HashMap hmLimInf = 
                new HashMap(); // Limite Inferior del Calendario Comercial
            HashMap hmCurrentPeriod = 
                new HashMap(); // Periodo Actual del Calendario Comercial
            HashMap hmBillStatus = 
                new HashMap(); // Estatus del subsistema - sector (En Lectura,Por Validar,etc)
            HashMap hmLectures = new HashMap(); // Ultima Lectura
            HashMap hmSXSRight = new HashMap(); // Pertenece al subsistema - sector correcto

            // Obtiene los campos que nos regresó el query GET_ACC_VO_SQL y los coloca dentro de HashMaps independientes

            for (int i = 0; i < lTmpACC.size(); i++) {
                hmTmp = (HashMap)lTmpACC.get(i);
                String sTmp = 
                    Long.toString(((Double)hmTmp.get("ACC_ID")).longValue());
                hmCac.put(sTmp, 
                          Long.toString(((Double)hmTmp.get("CAC_ID")).longValue()));
                hmLimInf.put(sTmp, hmTmp.get("LIM_INF"));
                hmLimSup.put(sTmp, hmTmp.get("LIM_SUP"));
                hmCurrentPeriod.put(sTmp, hmTmp.get("CCC_PERIOD"));
                hmBillStatus.put(sTmp, hmTmp.get("SXS_BILL_STATUS"));
                hmLectures.put(sTmp, hmTmp.get("LECT_LECTURE"));
                hmSXSRight.put(sTmp,hmTmp.get("SXS_RIGHT"));
            }

            long subsecWrong = 0;
            int iAux = 0;
            try
            {
                for (int i = 0; i < lRegs.size(); i++) {
                    iAux = i;
                    doRow = (LecturesVO)lRegs.get(i);
                    String accId = Long.toString(doRow.getAccId());
                    
                    doRow.setComercialCal(hmCurrentPeriod.get(accId).toString());
                    
                    if(hmSXSRight.get(accId).toString().equals("FALSE")){
                            doRow.setIntegrar(false);
                            subsecWrong++;
                            hmRet.put("subsecIncorrecto",Constants.SUB_SEC_WRONG_ACC.replaceFirst("%n%",Long.toString(subsecWrong)));
                    }else{
                        // Verifica que el periodo del Subsistema-Sector sea En Lectura 
                        if (!hmBillStatus.get(accId).toString().equals(Constants.REGISTRO_DE_LECTURAS)) {
                            fueraPeriodo++;
                            hmRet.put("fueraPeriodo", Constants.TERMINO_PERIODO_LECTURAS);
                        } else {
                            // Verifica que la fecha de lectura este dentro del Periodo Comercial Actual
                            if (doRow.getLectDate().after((Date)hmLimSup.get(accId)) || 
                                doRow.getLectDate().equals((Date)hmLimSup.get(accId)) || 
                                doRow.getLectDate().before((Date)hmLimInf.get(accId))) {
                                if (((Double)hmLectures.get(accId)).doubleValue() >= doRow.getLectLecture()){
                                        lecturasMenores++;
                                }
                                doRow.setLectDate(new Date());
                                hmRet.put("fechasIncorrectas", Constants.ALERTA_FECHAS_INCORRECTAS);
                            }
                        }
                        
                        //Validar las LECTURA_CONGELADA
                        //Si aceptaremos las cuentas congeladas
                        /*
                        if (!hmCac.get(accId).toString().equals(Long.toString(Constants.CAC_ID_CUENTAS_CONGELADAS)) && 
                            !hmCac.get(accId).toString().equals(Long.toString(Constants.CAC_ID_CUENTAS_DE_ORDEN)))*/ 
                        if (!hmCac.get(accId).toString().equals(Long.toString(Constants.CAC_ID_CUENTAS_DE_ORDEN))){ //Si estan congeladas o en orden no se registrara la lectura
                            doRow.setIntegrar(true);
                        } else {
                            doRow.setIntegrar(false);
                        }
                  }
                    
                    lRegs.set(i, doRow);
    
                }
            } catch (Exception e) {
                log.error(e.getMessage() + "Elemento " + iAux);
                hmRet.put("cuentaInexistente", Constants.CUENTA + Constants.NO_EXISTE);
            }
            
            //Verificamos que porcentaje de lecturas fueron menores a la ultima lectura, esto nos indica que el archivo es antiguo ya que las lecturas tienen que incrementarse cada mes
            
            if (lecturasMenores != 0 && lecturasMenores >= (lRegs.size() * porcentajeMenores) / 100){
                hmRet.put("fechasIncorrectas", Constants.FECHAS_INCORRECTAS);
            }

            if (!hmRet.containsKey("fueraPeriodo") && !hmRet.containsKey("subsecIncorrecto") &&
                (!hmRet.containsKey("fechasIncorrectas") || (hmRet.containsKey("fechasIncorrectas") && !hmRet.get("fechasIncorrectas").toString().equals(Constants.FECHAS_INCORRECTAS)))){
                hmRet.put("regInsert", (Object)lRegs);
            }


        }

        return hmRet;


    }

    /**
     * Hace un respaldo de el archivo que fue cargado e insertados en la BD y lo borra de la carpeta contenedora
     * 
     * @param strPath Ruta del archivo a respaldar
     * @param dstPath Ruta en donde se respaldara el archivo 
     * @throws IOException Por si hay errores de lectura-escritura
     */
    public static void filesCopyDelete(String strPath, String dstPath, 
                                       String fileName) throws IOException {

        File src = new File(strPath);
        File dir = new File(dstPath);
        dir.mkdirs();
        File dest = new File(dstPath + fileName);
        InputStream in = new FileInputStream(src);
        OutputStream out = new FileOutputStream(dest);

        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = in.read(buffer)) >= 0) {

            out.write(buffer, 0, bytesRead);
        }
        out.close();
        in.close();
        src.delete();
    }

    private static final String GET_CCC_PERIOD_SQL = 
        "SELECT DISTINCT SEC_ID,CCC_PERIOD FROM CURRENT_PERIOD WHERE LIM_INF <= ? AND ? < LIM_SUP AND SEC_ID = ? ";
    
    private static final String GET_CCC_PERIOD_SXS_SQL = 
        "SELECT DISTINCT SEC_ID,CCC_PERIOD FROM CURRENT_PERIOD WHERE LIM_INF <= ? AND ? < LIM_SUP AND SEC_ID = ? AND SUB_ID = ? ";

    private static final String GET_CCC_PERIOD_2_SQL = 
        "SELECT DISTINCT SEC_ID,CCC_PERIOD FROM CURRENT_PERIOD";

    /**
     * Si los parametros son null y 0 devuelve el periodo comercial de todos los sectores segun la fecha actual
     * Si los parametros son una fecha valida y un numero de sector devuelve el periodo comercial de este segun la fecha ingresada
     * @param fecha
     * @param sector
     * @return Regresa un HashMap con el periodo comercial de cada sector
     */
    public static HashMap getCurrentPeriod(Date fecha, long sector) {
        List lTmp = new ArrayList();
        HashMap hmRet = new HashMap();
        HashMap hmTmp = new HashMap();

        try {


            if (fecha != null && sector != 0) {
                List lParams = new ArrayList();
                lParams.add(fecha);
                lParams.add(fecha);
                lParams.add(new Long(sector));
                lTmp = 
DataAccessObject.select(GET_CCC_PERIOD_SQL, lParams, null, new ConnectorVO());
            } else
                lTmp = 
DataAccessObject.select(GET_CCC_PERIOD_2_SQL, new ArrayList(), null, 
                        new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() > 0) {
            for (int i = 0; i < lTmp.size(); i++) {
                hmTmp = (HashMap)lTmp.get(i);
                hmRet.put(Long.toString(((Double)hmTmp.get("SEC_ID")).longValue()), 
                          (String)hmTmp.get("CCC_PERIOD"));
            }
        } else
            hmRet = null;

        return hmRet;

    }
    
    /**
     * Si los parametros son null y 0 devuelve el periodo comercial de todos los sectores segun la fecha actual
     * Si los parametros son una fecha valida y un numero de sector devuelve el periodo comercial de este segun la fecha ingresada
     * @param fecha
     * @param sector
     * @return Regresa un HashMap con el periodo comercial de cada sector
     */
    public static HashMap getCurrentPeriod(Date fecha, long subsistema, long sector) {
        List lTmp = new ArrayList();
        HashMap hmRet = new HashMap();
        HashMap hmTmp = new HashMap();

        try {


            if (fecha != null && sector != 0) {
                List lParams = new ArrayList();
                lParams.add(fecha);
                lParams.add(fecha);
                lParams.add(new Long(sector));
                lParams.add(new Long(subsistema));
                lTmp = 
    DataAccessObject.select(GET_CCC_PERIOD_SXS_SQL, lParams, null, new ConnectorVO());
            } else
                lTmp = 
    DataAccessObject.select(GET_CCC_PERIOD_2_SQL, new ArrayList(), null,
                        new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() > 0) {
            for (int i = 0; i < lTmp.size(); i++) {
                hmTmp = (HashMap)lTmp.get(i);
                hmRet.put(Long.toString(((Double)hmTmp.get("SEC_ID")).longValue()), 
                          (String)hmTmp.get("CCC_PERIOD"));
            }
        } else
            hmRet = null;

        return hmRet;

    }
    
    private static final String GET_MET_ID_SQL = 
        "SELECT MET_ID FROM ACCOUNTS WHERE ACC_ID = ?";

    /**
     * Valida que la cuenta tenga un medidor asignado en la BD
     * 
     * @param lAccId cuenta 
     * @return Regresa un boleano que indica si hay o no un medidor asignado 
     * @throws SQLException
     */
    public static boolean validaCuentaMedidor(long lAccId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lAccId));
        List lTmp = 
            DataAccessObject.select(GET_MET_ID_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() > 0) {
            String sTmp = ((String)((HashMap)lTmp.get(0)).get("MET_ID"));
            if (sTmp != null && !sTmp.equals("0"))
                return true;
        }
        return false;
    }

    private static final String ACCOUNTS_MICRO_SQL = 
        "SELECT DISTINCT A.ACC_ID,TRUNC(MM1.MIC_EXECUTION_DATE)EXECUTION_DATE,MM2.JOB_ID,MM2.MIC_STATUS,L.SEC_ID,TRUNC(PP.LIM_INF_ANT)LIM_INF,TRUNC(CP.LIM_INF)LIM_SUP " + 
        "FROM       ACCOUNTS       A " + 
        "LEFT  JOIN (SELECT ACC_ID,MAX(MIC_EXECUTION_DATE) MIC_EXECUTION_DATE FROM MICRO_MED GROUP BY ACC_ID) MM1 ON (A.ACC_ID = MM1.ACC_ID) " + 
        "LEFT  JOIN (SELECT ACC_ID,JOB_ID,MIC_STATUS,MIC_EXECUTION_DATE FROM MICRO_MED) MM2 ON (MM1.ACC_ID = MM2.ACC_ID AND MM1.MIC_EXECUTION_DATE = MM2.MIC_EXECUTION_DATE) " + 
        "INNER JOIN LOTS           L  ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN PREVIOUS_PERIOD PP ON (L.SUB_ID = PP.SUB_ID AND L.SEC_ID = PP.SEC_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (L.SUB_ID = CP.SUB_ID AND L.SEC_ID = CP.SEC_ID) " + 
        "WHERE A.ACC_ID = ? ";

    /**
     * Verifica si la cuenta tiene alguna orden de micromedicion relacionada con cambio,instalacion y reinstalacion del medidor en el periodo en curso
     * 
     * @param lAccId cuenta
     * @return Regresa un boleano que indica si existe o no una OTM en este periodo  
     * @throws SQLException
     */
    /*public static long verificaMedidorOTM(long lAccId) throws SQLException {
        long anomalia = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(lAccId));
        List lTmp = 
            DataAccessObject.select(ACCOUNTS_MICRO_SQL, lParams, null, new ConnectorVO());
        HashMap hmTmp = new HashMap();
        HashMap hmJob = new HashMap();
        HashMap hmStatus = new HashMap();
        HashMap hmExecutionDate = new HashMap();
        HashMap hmLimSup = new HashMap();
        HashMap hmLimInf = new HashMap();
        hmTmp = (HashMap)lTmp.get(0);
        String cuenta = Long.toString(lAccId);
        hmJob.put(cuenta, 
                  Long.toString(((Double)hmTmp.get("JOB_ID")).longValue()));
        hmStatus.put(cuenta, (String)hmTmp.get("MIC_STATUS"));
        hmExecutionDate.put(cuenta, hmTmp.get("EXECUTION_DATE"));
        hmLimInf.put(cuenta, hmTmp.get("LIM_INF"));
        hmLimSup.put(cuenta, hmTmp.get("LIM_SUP"));

        if (hmJob.get(cuenta) != null) {
            long jobTmp = Long.parseLong(hmJob.get(cuenta).toString());
            if ((jobTmp == Constants.JOBID_CAMBIO_MED || 
                 jobTmp == Constants.JOBID_INSTALA_MED || 
                 jobTmp == Constants.JOBID_REINSTALA_MED))
                if (hmStatus.get(cuenta).toString().equals(Constants.TERMINADA)) {

                    Date dTmp = (Date)hmExecutionDate.get(cuenta);

                    if ((dTmp.before((Date)hmLimSup.get(cuenta)) || 
                         dTmp.equals((Date)hmLimSup.get(cuenta))) && 
                        dTmp.after((Date)hmLimInf.get(cuenta))) {

                        if (jobTmp == Constants.JOBID_CAMBIO_MED)
                            anomalia = Constants.CAMBIO_MEDIDOR_ANM_ID;
                        if (jobTmp == Constants.JOBID_REINSTALA_MED)
                            anomalia = Constants.REINST_MEDIDOR_ANM_ID;
                        if (jobTmp == Constants.JOBID_INSTALA_MED)
                            anomalia = Constants.INST_MEDIDOR_ANM_ID;
                    }
                }
        }

        return anomalia;
    }*/

    private static final String GET_LAST_LECTURE_MODIFY_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'LAST_LECTURE_MODIFY'";

    /**
     * Busca en la tabla de Parametros Generales la bandera que indica si se podra editar las lecturas anteriores 
     * en la Validacion de Lecturas
     * 
     * @return regresa el valor de la bandera
     */
    public static String getBandLastLectureModify() {
        String valor = "";
        try {
            List lTmp = 
                DataAccessObject.select(GET_LAST_LECTURE_MODIFY_SQL, null, 
                                        new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = (String)hmTmp.get("VALUE");
        } catch (SQLException e) {
            log.error("Error al obtener el Consumo Minimo", e);
        }

        return valor;
    }
    private static final String GET_MIN_CONSUMPTION_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MIN_CONSUMPTION'";

    /**
     * Busca en la tabla de Parametros Generales el Consumo Minimo por default
     * 
     * @return regresa el valor del consumo minimo
     */
    public static long getConsumoMinimo() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MIN_CONSUMPTION_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el Consumo Minimo", e);
        }

        return (long)valor;
    }

    private static final String GET_METER_MAX_COUNT_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'METER_MAX_COUNT'";

    /**
     * Busca en la tabla de Parametros Generales la Cuenta Maxima del Medidor por default
     * 
     * @return regresa el valor de la Cuenta Maxima del Medidor
     */
    public static long getCuentaMaximaMedidor() {
        long valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_METER_MAX_COUNT_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Long.parseLong((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener la Cuenta Máxima del Medidor", e);
        }

        return valor;
    }

    private static final String GET_LECT_STATUS_SQL = 
        "SELECT LECT_STATUS FROM LECTURES WHERE LECT_STATUS in (?, ?, ?) AND SUB_ID = ? AND SEC_ID = ?";

    /**
     * Verifica cuantas lecturas tienen el estado 'EN INSPECCION','POR VALIDAR' o 'INSPECCION PENDIENTE'
     * 
     * @param sub Subsistema
     * @param sec Sector
     * @return Regresa la cantidad de lecturas En Inspeccion
     */
    public static int verificaLectStatus(String sub, String sec) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.EN_INSPECCION);
        lParams.add(Constants.POR_VALIDAR);
        lParams.add(Constants.INSPECCION_PENDIENTE);
        lParams.add(new Long(Long.parseLong(sub)));
        lParams.add(new Long(Long.parseLong(sec)));
        try {
            lTmp = 
DataAccessObject.select(GET_LECT_STATUS_SQL, lParams, null, new ConnectorVO());

        } catch (SQLException e) {
            log.error(e.getMessage());
        }


        return lTmp.size();
    }

    private static final String GET_ACC_CONSUMPTIONS_SQL = 
        "SELECT LEC.ACC_ID,LEC.CCAL_ID,LEC.LECT_STATUS,LEC.LECT_CONSUMPTION," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM')),0)LECT_CONSUMPTION_2," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -2),'YYYYMM')),0)LECT_CONSUMPTION_3," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -3),'YYYYMM')),0)LECT_CONSUMPTION_4," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -4),'YYYYMM')),0)LECT_CONSUMPTION_5," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -5),'YYYYMM')),0)LECT_CONSUMPTION_6," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -6),'YYYYMM')),0)LECT_CONSUMPTION_7," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -7),'YYYYMM')),0)LECT_CONSUMPTION_8," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -8),'YYYYMM')),0)LECT_CONSUMPTION_9," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -9),'YYYYMM')),0)LECT_CONSUMPTION_10," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -10),'YYYYMM')),0)LECT_CONSUMPTION_11," + 
        "nvl((select lect_consumption from lectures where acc_id = lec.acc_id and ccal_id = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -11),'YYYYMM')),0)LECT_CONSUMPTION_12," +
        "(SELECT TO_NUMBER(VALUE) FROM GENERAL_PARAMETERS WHERE NAME = ?)MONTHS_CONSUMPTION   " + 
        "FROM LECTURES LEC " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LEC.SUB_ID AND CP.SEC_ID = LEC.SEC_ID) " + 
        "WHERE LEC.SUB_ID = ? AND LEC.SEC_ID = ? AND LEC.CCAL_ID = CP.CCC_PERIOD";

    /**
     * 
     * 
     * @param sub Subsistema
     * @param sec Sector
     * @return 
     */
     public static int actualizaPromedioConsumo(String sub, String sec, 
                                                UserSession user, Date dNow, 
                                                Connection con) throws SQLException {
         int sinValidar = 0;
         double consumoMinimo = LecturesMngr.getConsumoMinimo();
         long subsistema = Long.parseLong(sub);
         long sector = Long.parseLong(sec);
         List lRegsAcc = new ArrayList();
         List lParams = new ArrayList();
         lParams.add(new String(Constants.MONTHS_CONSUMPTION));
         lParams.add(new Long(subsistema));
         lParams.add(new Long(sector));
         try {
           
             for (Iterator i = 
                  DataAccessObject.select(GET_ACC_CONSUMPTIONS_SQL, lParams, 
                                          con, new ConnectorVO()).iterator(); 
                  i.hasNext(); ) {
                 LecturesVO voTmp = 
                     (LecturesVO)LecturesVO.buildFromDO((HashMap)i.next());
                 voTmp.setPromedioActual(LecturesMngr.calculaPromedioConsumo(voTmp, 
                                                                             consumoMinimo));
                
                 AccountsDO accRow = new AccountsDO();
                 AccountsDO accFilter = new AccountsDO();
                 accRow.setAverageConsumption(voTmp.getPromedioActual());
                 accRow.setLastUpdateUser(user.getUserId());
                 accRow.setLastUpdateDateTime(dNow);
                 accFilter.setAccId(voTmp.getAccId());
                 lRegsAcc.add(accRow);
                 lRegsAcc.add(accFilter);

                 if (Constants.EN_INSPECCION.equals(voTmp.getLectStatus()) || 
                     Constants.POR_VALIDAR.equals(voTmp.getLectStatus()) || 
                     Constants.INSPECCION_PENDIENTE.equals(voTmp.getLectStatus())) {
                     sinValidar++;
                 }
             }
             
             if(sinValidar == 0) {
                 for (Iterator i = lRegsAcc.iterator(); i.hasNext(); ) {
                     AccountsDO doRow = (AccountsDO)i.next();
                     AccountsDO doFilter = (AccountsDO)i.next();
                     AccountsDAO.update(doRow, doFilter, con);
                 }
             }

         } catch (SQLException e) {
             throw e;
         }


         return sinValidar;
     }
     
    /*private static final String GET_ACC_CONSUMPTIONS_SQL_2 = "SELECT  LEC.ACC_ID,LEC.CCAL_ID,LEC.LECT_STATUS,LEC.LECT_CONSUMPTION  \n" + 
    "        FROM LECTURES LEC   \n" + 
    "        INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LEC.SUB_ID AND CP.SEC_ID = LEC.SEC_ID)   \n" + 
    "        WHERE LEC.SUB_ID = ? AND LEC.SEC_ID = ? AND LEC.CCAL_ID = CP.CCC_PERIOD ";
    */
    
    

    private static final String GET_PERCENT_MIN_LECTURES_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'PERCENT_MIN_LECTURES'";

    /**
     * Busca en la tabla de Parametros Generales el porcentaje minimo de lecturas menores en los archivos de las PDA 
     * con respecto a la ultima lectura
     * 
     * @return regresa el porcentaje
     */
    public static long getPercentMinusLectures() {
        long valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_PERCENT_MIN_LECTURES_SQL, null, 
                                        new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Long.parseLong((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el Porcentaje Minimo", e);
        }

        return valor;
    }

    private static final String GET_MULTIPLY_MAX_PARAM_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MULTIPLY_MAX_PARAM'";

    /**
     * Busca en la tabla de Parametros Generales el Parametro por el cual se multiplicara para saber si el consumo es excesivo
     * 
     * @return regresa el valor del consumo minimo
     */
    public static long getMultiplyMaxParameter() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MULTIPLY_MAX_PARAM_SQL, null, 
                                        new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MULTIPLY_MAX_PARAM", e);
        }

        return (long)valor;
    }

    private static final String GET_MULTIPLY_MIN_PARAM_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MULTIPLY_MIN_PARAM'";

    /**
     * Busca en la tabla de Parametros Generales el Parametro por el cual se multiplicara para saber si el consumo es bajo
     * 
     * @return regresa el valor del consumo minimo
     */
    public static long getMultiplyMinParameter() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MULTIPLY_MIN_PARAM_SQL, null, 
                                        new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MULTIPLY_MIN_PARAM", e);
        }

        return (long)valor;
    }

    private static final String GET_SEC_21_DAYS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'LEC_DAYS_ADD_21'";

    /**
     * Busca en la tabla de Parametros Generales el número de días que se le sumaran a la fecha de toma de lecturas de el sector 21
     * 
     * @return regresa el valor de los días
     */
    public static long getSec21Days() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_SEC_21_DAYS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el LEC_DAYS_ADD_21", e);
        }

        return (long)valor;
    }

    private static final String GET_SEC_22_DAYS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'LEC_DAYS_ADD_22'";

    /**
     * Busca en la tabla de Parametros Generales el número de días que se le sumaran a la fecha de toma de lecturas de el sector 22
     * 
     * @return regresa el valor de los días
     */
    public static long getSec22Days() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_SEC_22_DAYS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el LEC_DAYS_ADD_22", e);
        }

        return (long)valor;
    }

    /**
     * Calcula el promedio del consumo de las ultimas 12 lecturas
     * 
     * @param doTmp Objeto del tipo LecturesVO que contiene todos los datos de una lectura
     * @param consumoMinimo
     * @return Regresa el promedio 
     */
     public static double calculaPromedioConsumo(LecturesVO doTmp, 
                                               double consumoMinimo) {
        double promedio = 0;
        int numConsumos = 0;
        //AÑADIMOS LA VALIDACION DE MONTHS_CONSUMPTION PARA OBTERNER EL PROMEDIO SEGUN EL NUMERO DE MESES 
        //SELECCIONADOS EN LA TABLA GENERAL_PARAMETERS
         if (doTmp.getLectConsumption() > 0 && doTmp.getMonthsConsumption() >= 1 ) {
             promedio += doTmp.getLectConsumption();
             numConsumos++;
         }
         if (doTmp.getLectConsumption2() > 0 && doTmp.getMonthsConsumption() >= 2) {
             promedio += doTmp.getLectConsumption2();
             numConsumos++;
         }
         if (doTmp.getLectConsumption3() > 0 && doTmp.getMonthsConsumption() >= 3) {
             promedio += doTmp.getLectConsumption3();
             numConsumos++;
         }
         if (doTmp.getLectConsumption4() > 0 && doTmp.getMonthsConsumption() >= 4) {
             promedio += doTmp.getLectConsumption4();
             numConsumos++;
         }
         if (doTmp.getLectConsumption5() > 0 && doTmp.getMonthsConsumption() >= 5) {
             promedio += doTmp.getLectConsumption5();
             numConsumos++;
         }
         if (doTmp.getLectConsumption6() > 0 && doTmp.getMonthsConsumption() >= 6) {
             promedio += doTmp.getLectConsumption6();
             numConsumos++;
         }
         if (doTmp.getLectConsumption7() > 0 && doTmp.getMonthsConsumption() >= 7) {
             promedio += doTmp.getLectConsumption7();
             numConsumos++;
         }
         if (doTmp.getLectConsumption8() > 0 && doTmp.getMonthsConsumption() >= 8) {
             promedio += doTmp.getLectConsumption8();
             numConsumos++;
         }
         if (doTmp.getLectConsumption9() > 0 && doTmp.getMonthsConsumption() >= 9) {
             promedio += doTmp.getLectConsumption9();
             numConsumos++;
         }
         if (doTmp.getLectConsumption10() > 0 && doTmp.getMonthsConsumption() >= 10) {
             promedio += doTmp.getLectConsumption10();
             numConsumos++;
         }
         if (doTmp.getLectConsumption11() > 0 && doTmp.getMonthsConsumption() >= 11) {
             promedio += doTmp.getLectConsumption11();
             numConsumos++;
         }
         if (doTmp.getLectConsumption12() > 0 && doTmp.getMonthsConsumption() >= 12) {
             promedio += doTmp.getLectConsumption12();
             numConsumos++;
         }
         if (numConsumos > 0){
             promedio = Math.rint((promedio / numConsumos)*1000)/1000;
             
         }else{
             promedio = consumoMinimo;
         }

         return promedio;

     }

    /**
     * Calcula el promedio simulado del consumo de las ultimas 11 lecturas
     * En el sistema anterior se calculaba con los ultimos 3 consumos 
     * 
     * @param doTmp Objeto del tipo LecturesVO que contiene todos los datos de una lectura
     * @param consumoMinimo
     * @return Regresa el promedio 
     */
    private static final String GET_LECTURES_MANUAL_SQL = 
        "SELECT LECT.ACC_ID,LECT.CCAL_ID,LECT.LECT_LECTURE," +
        "(select ANM_DESCRIPTION from CAT_ANOMALIES where ANM_ID = LECT.ANM_ID) ANM_DESCRIPTION," +
        "(select ANM_INFO_DESCRIPTION from CAT_ANOMALIES_INFO where ANM_INFO_ID = LECT.ANM_INFO_1_ID) ANM_INFO_1," +
        "LECT.SUB_ID,LECT.SEC_ID " + 
        "FROM LECTURES LECT " + 
        "WHERE TRUNC(CREATED_DATETIME) = TRUNC(SYSDATE) AND LECT_STATUS = ? AND LECT_CAPT_TYPE = ? " + 
        "AND CREATED_USER = ? AND LECT.ACC_ID = ? ";

    /** Hace una busqueda de las lecturas que fueron registradas por el usuario de forma manual en la fecha actual 
     * @param user
     * @return Regresa una lista que contiene los registros con las lecturas que fueron capturadas manualmente
     */
    public static List getLecturesManual(UserSession user, String accId) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_VALIDAR);
        lParams.add(Constants.REGISTRADA_MANUAL);
        lParams.add(new String(user.getUserId()));
        lParams.add(new String(accId));

        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_LECTURES_MANUAL_SQL, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(LecturesVO.buildFromDO((HashMap)i.next()));
            }


        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return lRet;
    }
    ///////////////
    private static final String GET_LECTURES_MANUAL_SQL_2 = 
        "SELECT LECT.ACC_ID,LECT.CCAL_ID,LECT.LECT_LECTURE," +
        "(select ANM_DESCRIPTION from CAT_ANOMALIES where ANM_ID = LECT.ANM_ID) ANM_DESCRIPTION," +
        "(select ANM_INFO_DESCRIPTION from CAT_ANOMALIES_INFO where ANM_INFO_ID = LECT.ANM_INFO_1_ID) ANM_INFO_1,"+
        "LECT.SUB_ID,LECT.SEC_ID " + 
        "FROM LECTURES LECT " +
        "WHERE TRUNC(CREATED_DATETIME) = TRUNC(SYSDATE) AND LECT_STATUS = ? AND LECT_CAPT_TYPE = ? " + 
        "AND CREATED_USER = ? order by CREATED_DATETIME desc";

    /** Hace una busqueda de las lecturas que fueron registradas por el usuario de forma manual en la fecha actual 
     * @param user
     * @return Regresa una lista que contiene los registros con las lecturas que fueron capturadas manualmente
     */
    public static List getLecturesManual2(UserSession user) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_VALIDAR);
        lParams.add(Constants.REGISTRADA_MANUAL);
        lParams.add(new String(user.getUserId()));

        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_LECTURES_MANUAL_SQL_2, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(LecturesVO.buildFromDO((HashMap)i.next()));
            }


        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return lRet;
    }


    //////////////
    private static String SUB_X_SEC_STATUS_SQL = 
        "SELECT SXS_BILL_STATUS FROM SUB_X_SEC WHERE SUB_ID = ? AND SEC_ID = ?";

    /**
     * Hace una busqueda por subsistema y sector para saber su estatus con respecto al proceso de facturacion
     * @param subsistema
     * @param sector
     * @return Regresa un string con el status del subsistema y sector
     */
    public static String getSubSecStatus(String subsistema, String sector) {
        String sSQL = SUB_X_SEC_STATUS_SQL;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));


        try {

            lRet = 
DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());


        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if(lRet.size()>0)
            return ((HashMap)lRet.get(0)).get("SXS_BILL_STATUS").toString();
        else
            return "";
    }
    
    private static String LECTURES_COUNT_SQL = 
        "SELECT " + "SUM(DECODE(LECT_STATUS,?,1,0)) ACEPTADA," + 
        "SUM(DECODE(LECT_STATUS,?,1,0)) MODIFICADA," + 
        "SUM(DECODE(LECT_STATUS,?,1,0)) ACEPTADA_CON_INSPECCION," + 
        "SUM(DECODE(LECT_CAPT_TYPE,?,1,0)) REGISTRADA_MANUAL," + 
        "SUM(DECODE(LECT_CAPT_TYPE,?,1,0)) REGISTRADA_ARCHIVO,CP.CCC_PERIOD " + 
        "FROM LECTURES LL " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LL.SUB_ID AND CP.SEC_ID = LL.SEC_ID) " + 
        "WHERE LL.SUB_ID = ? AND LL.SEC_ID = ? AND CCAL_ID = CP.CCC_PERIOD " + 
        "GROUP BY CP.CCC_PERIOD ";

    /**
     * Contabiliza los diferentes status y tipos de captura de las lecturas de la facturacion actual para un subsistema y sector dado
     * @param subsistema
     * @param sector
     * @return Regresa un HashMap con el numero de lecturas en los distintos status y tipos de captura que esten
     */
    public static HashMap getLecturesCount(String subsistema, String sector) {
        String queryLectures = LECTURES_COUNT_SQL;
        HashMap hmRet = new HashMap();
        List lParams = new ArrayList();
        lParams.add(Constants.ACEPTADA);
        lParams.add(Constants.MODIFICADA);
        lParams.add(Constants.ACEPTADA_CON_INSPECCION);
        lParams.add(Constants.REGISTRADA_MANUAL);
        lParams.add(Constants.REGISTRADA_ARCHIVO);
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));


        try {
            for (Iterator i = 
                 DataAccessObject.select(queryLectures, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                hmRet = (HashMap)i.next();
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return hmRet;
    }
    private static final String GET_ACC_LECT_SQL = 
        "SELECT ACC.ACC_ID " + "FROM ACCOUNTS ACC " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON(CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "WHERE ACC_ID NOT IN (SELECT ACC_ID " + 
        "        	          FROM LECTURES LL " + 
        "        	          WHERE LL.SUB_ID = LOT.SUB_ID AND LL.SEC_ID = LOT.SEC_ID AND LL.CCAL_ID = CP.CCC_PERIOD )" + 
        "AND LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND ACC.ACC_STATUS = ? AND ACC.CAC_ID NOT IN (?,?)";

    public static List getAccountsWithoutLectures(String subsistema, 
                                                  String sector) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));


        try {

            for (Iterator i = 
                 DataAccessObject.select(GET_ACC_LECT_SQL, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                HashMap hmTmp = (HashMap)i.next();
                lRet.add(Long.toString(((Double)hmTmp.get("ACC_ID")).longValue()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }


        return lRet;
    }
    private static final String GET_PERIOD_INVOICE = 
        "SELECT HS.CCC_PERIOD " + "FROM HIS_INVOICE HS " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = HS.SUB_ID AND CP.SEC_ID = HS.SEC_ID) " + 
        "where HS.SUB_ID = ? and HS.SEC_ID = ? AND HS.CCC_PERIOD = CP.CCC_PERIOD " + 
        "group by HS.CCC_PERIOD";

    public static List periodoFacturado(String subsistema, String sector) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));

        try {

            for (Iterator i = 
                 DataAccessObject.select(GET_PERIOD_INVOICE, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                HashMap hmTmp = (HashMap)i.next();
                lRet.add(hmTmp.get("CCC_PERIOD").toString());
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return lRet;
    }

    /**
     * Verifica si las lecturas que se mostraron en el grid fueron modificadas, mandadas a Inspecciones o aceptadas
     * Cambia el status de las lecturas
     * 
     * @param sTemp Contiene el nombre de la caja de edicion donde se modifican las lecturas
     * @param forma 
     * @param user
     * @param con
     * @param request
     * @throws SQLException
     */
    public static void validaLecturas(String sTemp, List listaLecturas,
                                      FormBase forma, UserSession user, 
                                      Connection con, 
                                      HttpServletRequest request) throws SQLException {
        LecturesForm lForm = (LecturesForm)forma;
        List lAccounts = new ArrayList();
        String comercialCalendar = "";
        long subsistema = 0;
        long sector = 0;
        Date dNow = new Timestamp(System.currentTimeMillis());
        // Solo nos interesan aquellos que empiecen con lect_ 
        // ya que son los campos de texto que contienen la lectura actual y anterior y que pudimos haber modificado
        if (sTemp.indexOf("lect_") != -1) {
            LecturesVO doRow = new LecturesVO();
            LecturesDO doFilter = new LecturesDO();
            LecturesDO doRowLast = new LecturesDO();
            LecturesDO doFilterLast = new LecturesDO();
            boolean lectActModif = 
                false; // Variable que indica si la lectura actual fue modificada
            boolean lectAntModif = 
                false; // Variable que indica si la lectura anterior fue modificada
            boolean promedioModif = 
                false; // Variable que indica si la lectura actual fue modificada
            boolean factCorrecModif = false; //Variable que indica si el factor de correccion fue modificado

            String status = Constants.ACEPTADA;
            String cuenta = 
                sTemp.replaceFirst("lect_", ""); // Le quitemos el prefijo lect_ para obtener solamente la cuenta 
            lAccounts.add(cuenta);
            double lectura = Double.parseDouble(request.getParameter(sTemp));
            double lecturaAnterior = -1;
            if (request.getParameter("last_" + cuenta) != null) {
                lecturaAnterior = 
                        Double.parseDouble(request.getParameter("last_" + cuenta));
            }
            /*String[] ids = forma.getCbId();
            // Verificamos si a esta cuenta se le quiere realizar una inspección
            for (int i = 0; i < ids.length; i++) {
                if (cuenta.equals(ids[i])) {
                    // Si no existe alguna inspección para esta cuenta, la realizamos, si no se queda como pendiente
                    if (!InspectionsMngr.inspectionStatusValidate(Long.parseLong(cuenta))) {
                        InspectionsDO insRow = new InspectionsDO();
                        insRow.setInsId(InspectionsDAO.getInsId());
                        insRow.setCreatedUser(user.getUserId());
                        insRow.setCreatedDatetime(dNow);
                        insRow.setInsertDate(dNow);
                        insRow.setLastUpdateDateTime(dNow);
                        insRow.setOriginDep(user.getDepartment());
                        insRow.setLastUpdateUser(user.getUserId());
                        insRow.setAccId(Long.parseLong(cuenta));
                        insRow.setApplicant(user.getUserId());
                        insRow.setAnomaly(Constants.VALIDACION_ANM_ID);
                        insRow.setStatus(Constants.POR_INSPECCIONAR);
                        List lTmp = listaLecturas;
                        for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
                            LecturesVO doTmp = (LecturesVO)it.next();
                            if (doTmp.getAccId() == Long.parseLong(cuenta)) {
                                insRow.setComercialCal(doTmp.getComercialCal());
                                insRow.setHisAccDiameter(doTmp.getAccDiameter());
                                insRow.setHisAverageConsumtion(doTmp.getPromedioActual());
                                insRow.setHisClnId(doTmp.getClnId());
                                insRow.setHisDueMonths(doTmp.getDueMonths());
                                insRow.setHisIndId(doTmp.getIndId());
                                insRow.setHisLotId(doTmp.getLotId());
                                insRow.setHisInvoiceMonth(doTmp.getComercialCal());
                                insRow.setHisMbrId(doTmp.getMbrId());
                                insRow.setHisMetId(doTmp.getMetId());
                                insRow.setHisMetInstalationDate(doTmp.getInstalationDate());
                                insRow.setHisRteId(doTmp.getRteId());
                                insRow.setHisTacId(doTmp.getTacId());
                            }
                        }
                        InspectionsDAO.insert(insRow, con);
                        status = Constants.EN_INSPECCION;
                    } else
                        status = Constants.INSPECCION_PENDIENTE;
                }
            }*/
            double lectLecture = 0;
            double lastLecture = 0;
            long anomalia = 0;
            String lastComercialCalendar = "";
            String lectStatus = "";

            double averageConsumption = 0;
            List lTmp = listaLecturas;
            
            long rteFacCorr = 0;
            double factorCorreccion = 0;
            
            // Leemos de la cuenta los datos que nos interesan : lectura,lectura anterior,consumo,promediocalendario comercial
            for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
                LecturesVO doTmp = (LecturesVO)it.next();
                if (doTmp.getAccId() == Long.parseLong(cuenta)) {
                    lectLecture = doTmp.getLectLecture();
                    subsistema = doTmp.getSubId();
                    sector = doTmp.getSecId();
                    comercialCalendar = doTmp.getComercialCal();
                    lastLecture = doTmp.getLectLecture2();
                    lastComercialCalendar = doTmp.getComercialCal2();
                    averageConsumption = doTmp.getPromedioActual();
                    lectStatus = doTmp.getLectStatus();
                    anomalia = doTmp.getAnmId();
                    doRow = doTmp;
                    rteFacCorr = doTmp.getRteCorrectionFactor();
                    factorCorreccion = doTmp.getCorrectionFactor();
                }
            }
            
            // Si no se le realizó ninguna inspección a la cuenta, revisamos si hubo modificaciones en las lecturas
            if (!status.equals(Constants.EN_INSPECCION)) {
                //Validamos si la cuenta tiene factor de correcion
                if(rteFacCorr == 1){ //Si es uno significa que si tiene factor de correccion (LA TARIFA DE LA CUENTA)
                    //Valida que se haya hecho un cambio al factor de correcion
                    if(request.getParameter("CF_"+cuenta) != null && factorCorreccion != Double.parseDouble(request.getParameter("CF_"+cuenta))){
                        factCorrecModif = true;
                        doRow.setCorrectionFactor(  Double.parseDouble(request.getParameter("CF_"+cuenta)) );
                        status = Constants.MODIFICADA;
                    }
                }
            
                if (lectura != lectLecture) { // Si se modifico la lectura hacemos la actualización
                    status = Constants.MODIFICADA;

                    doRow.setLectLecture(lectura);
                    if (anomalia != Constants.NORMAL_ANM_ID)
                        doRow.setAnmId(Constants.NORMAL_ANM_ID);

                    lectActModif = true;
                }
                if (lastComercialCalendar != 
                    null) { // Verificamos que el periodo anterior no venga vacío
                    if (lecturaAnterior != lastLecture && 
                        lecturaAnterior != -1) { // Si se modifico la lectura anterior y es mayor de -1(esto significa que no esta habilitada la opcion de modificar lecturas anteriores) hacemos la actualización
                        doRowLast.setLastUpdateDateTime(dNow);
                        doRowLast.setLastUpdateUser(user.getUserId());
                        doRowLast.setLectLecture(lecturaAnterior);
                        doRow.setLectLecture2(lecturaAnterior);
                        doRowLast.setLectStatus(Constants.MODIFICADA);
                        doFilterLast.setAccId(Long.parseLong(cuenta));
                        doFilterLast.setComercialCal(lastComercialCalendar);
                        LecturesDAO.update(doRowLast, doFilterLast, con);
                        lectAntModif = true;
                    }
                }
                // if (Long.parseLong(lForm.getSector()) > 20) { // Si la cuenta pertenece a un sector especial
                double promedio = 
                    Double.parseDouble(request.getParameter("prom_" + cuenta));
                if (promedio != 
                    averageConsumption) { // Si se modificó el promedio hacemos la actualización
                    AccountsDO accRow = new AccountsDO();
                    AccountsDO accFilter = new AccountsDO();
                    accRow.setAverageConsumption(promedio);
                    accFilter.setAccId(Long.parseLong(cuenta));
                    AccountsDAO.update(accRow, accFilter, con);
                    status = Constants.MODIFICADA;
                    doRow.setPromedioActual(promedio);
                    promedioModif = true;
                }
                //  }
            }

            if (!Constants.POR_VALIDAR.equals(lectStatus) && 
                !Constants.ACEPTADA.equals(lectStatus) && 
                !Constants.EN_INSPECCION.equals(status) && 
                !Constants.MODIFICADA.equals(status))
                status = lectStatus;

            if ((Constants.MODIFICADA.equals(status) && 
                 (lectActModif || lectAntModif || promedioModif || factCorrecModif)) || 
                Constants.EN_INSPECCION.equals(status) || 
                Constants.ACEPTADA.equals(status) || 
                Constants.INSPECCION_PENDIENTE.equals(status)) {
                doRow.setLastUpdateDateTime(dNow);
                doRow.setLastUpdateUser(user.getUserId());
                doRow.setLectStatus(status);
                double dTmp[] = calculos(doRow);
                doRow.setLectConsumption(dTmp[0]);
                doRow.setCorrectVolume(dTmp[1]);
                doRow.setTotalEnergy(dTmp[2]);
                
                //Verifica que el consumo sea valido
                if(dTmp[3]== 0.0){
                    request.setAttribute("updateNegativo",cuenta);
                    throw new SQLException("CONSUMO_NEGATIVO");
                }
                
                doFilter.setAccId(Long.parseLong(cuenta));
                doFilter.setLectStatus(lectStatus);
                doFilter.setComercialCal(comercialCalendar);
                doFilter.setSubId(subsistema);
                doFilter.setSecId(sector);

                LecturesDAO.update((LecturesDO)DataObject.buildFromDO(doRow, 
                                                                      new LecturesDO()), 
                                   doFilter, con);

            }

        }
    }

    /**
     * 
     * Genera la lista que se mostrará en el grid
     * Calcula los consumos de cada cuenta según las reglas de negocio estipuladas
     * 
     * @param lRegs Lista que contiene todas las lecturas del periodo actual para determinado Sub-Sec
     * @param request
     * @return Regresa una lista con los consumos calculados de las lecturas que se ingresaron
     */
    public static List generaLista(List lRegs, HttpServletRequest request) {
        //long maxParameter = getMultiplyMaxParameter();
        //long minParameter = getMultiplyMinParameter();
        List lcomCal = new ArrayList();
        List lRet = new ArrayList();
        List lConsumoNegativo = new ArrayList();
        List lConsumoNegCong = new ArrayList();
        List lConsumoBajo = new ArrayList();
        List lConsumoAlto = new ArrayList();
        List lConsumoNormal = new ArrayList();
        lcomCal.add("ACTUAL"); //Esto sirve para mostrar 
        lcomCal.add("ANTERIOR"); //en pantalla el calendario comercial
        long sinPoderCalorifico = 0;
        long sinFactorCorreccion = 0;
        for (Iterator i = lRegs.iterator(); i.hasNext(); ) {
            LecturesVO doTmp = (LecturesVO)i.next();
            if (doTmp.getComercialCal() != null && 
                doTmp.getComercialCal2() != null) {
                lcomCal.set(0, doTmp.getComercialCal());
                lcomCal.set(1, doTmp.getComercialCal2());
            }
            HttpSession sesion = request.getSession();
            sesion.setAttribute("comercialCal", (Object)lcomCal);

            String tipoConsumo = "normal";
            double factorCorreccion = doTmp.getCorrectionFactor();
            double poderCalorifico = doTmp.getCalorificPower();
            
            if(poderCalorifico == 0){
                sinPoderCalorifico++;
            }
            if(factorCorreccion == 0){
                sinFactorCorreccion++;
            }
            
            double dTmp[] = calculos(doTmp);
            doTmp.setLectConsumption(dTmp[0]);
            doTmp.setCorrectVolume(dTmp[1]);
            doTmp.setTotalEnergy(dTmp[2]);

            if (doTmp.getLectConsumption() >= doTmp.getPromedioActual() + (doTmp.getPromedioActual() * 
                                             (doTmp.getRtePercentConsumption() / 
                                              100))) {
                tipoConsumo = "consumoAlto";
            }
            if (doTmp.getLectConsumption() <= 
                doTmp.getPromedioActual() - (doTmp.getPromedioActual() * 
                                             (doTmp.getRtePercentConsumption() / 
                                              100))) {
                tipoConsumo = "consumoBajo";
            }
            
            //Verifica que el consumo sea valido
            if(dTmp[3]== 1.0)
                doTmp.setConsumoValido("SI");
            else if(dTmp[3]== 2.0){
                doTmp.setConsumoValido("SI");
                tipoConsumo = "consumoNegCong";
                request.setAttribute("consumosNegativos","OK");
            }
            else if(dTmp[3]== 0.0){
                doTmp.setConsumoValido("NO");
                tipoConsumo = "consumoNegativo";
                request.setAttribute("consumosNegativos","OK");
            }
        
            doTmp.setTipoConsumo(tipoConsumo);

            //>>>>Se ponen en listas diferentes los consumos
            if (doTmp.getTipoConsumo().equals("consumoNegCong"))
                lConsumoNegCong.add(doTmp);
            if (doTmp.getTipoConsumo().equals("consumoNegativo"))
                lConsumoNegativo.add(doTmp);
            if (doTmp.getTipoConsumo().equals("consumoAlto"))
                lConsumoAlto.add(doTmp);
            if (doTmp.getTipoConsumo().equals("consumoBajo"))
                lConsumoBajo.add(doTmp);
            if (doTmp.getTipoConsumo().equals("normal"))
                lConsumoNormal.add(doTmp);
            //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

        }
        String errorParams = "";
        if(sinPoderCalorifico > 0){
            errorParams += Constants.ERROR_CALCULATION_PARAMETER_PC.replaceFirst("%x%",Long.toString(sinPoderCalorifico));
        }
        if(sinFactorCorreccion > 0){
            errorParams += Constants.ERROR_CALCULATION_PARAMETER_FC.replaceFirst("%x%",Long.toString(sinFactorCorreccion));
        }
        if(errorParams != ""){
            String sTmp = "Imposible continuar con la validación. "+errorParams;
            request.setAttribute("errorParameters",sTmp);
        }
        //>>>>>>>>>>Aqui se ordenan los consumos de forma descendente>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>   
        for (int i = lConsumoAlto.size() - 1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (((LecturesVO)lConsumoAlto.get(j)).getLectConsumption() < 
                    ((LecturesVO)lConsumoAlto.get(j + 
                                                  1)).getLectConsumption()) {
                    LecturesVO temp = (LecturesVO)lConsumoAlto.get(j);
                    lConsumoAlto.set(j, lConsumoAlto.get(j + 1));
                    lConsumoAlto.set(j + 1, temp);
                }
            }
        }

        for (int i = lConsumoBajo.size() - 1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (((LecturesVO)lConsumoBajo.get(j)).getLectConsumption() < 
                    ((LecturesVO)lConsumoBajo.get(j + 
                                                  1)).getLectConsumption()) {
                    LecturesVO temp = (LecturesVO)lConsumoBajo.get(j);
                    lConsumoBajo.set(j, lConsumoBajo.get(j + 1));
                    lConsumoBajo.set(j + 1, temp);
                }
            }
        }

        for (int i = lConsumoNormal.size() - 1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (((LecturesVO)lConsumoNormal.get(j)).getLectConsumption() < 
                    ((LecturesVO)lConsumoNormal.get(j + 
                                                    1)).getLectConsumption()) {
                    LecturesVO temp = (LecturesVO)lConsumoNormal.get(j);
                    lConsumoNormal.set(j, lConsumoNormal.get(j + 1));
                    lConsumoNormal.set(j + 1, temp);
                }
            }
        }
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

        //Se ponen en la lista que se regresara.
        //Primero los consumos negativos, luego los altos y luego los bajos para que aparezcan de esa forma en el grid            
        for (Iterator i = lConsumoNegativo.iterator(); i.hasNext(); ) {
            LecturesVO doTmp = (LecturesVO)i.next();
            lRet.add(doTmp);
        }
        
        for (Iterator i = lConsumoNegCong.iterator(); i.hasNext(); ) {
            LecturesVO doTmp = (LecturesVO)i.next();
            lRet.add(doTmp);
        }
        
        for (Iterator i = lConsumoAlto.iterator(); i.hasNext(); ) {
            LecturesVO doTmp = (LecturesVO)i.next();
            lRet.add(doTmp);
        }

        for (Iterator i = lConsumoBajo.iterator(); i.hasNext(); ) {
            LecturesVO doTmp = (LecturesVO)i.next();
            lRet.add(doTmp);
        }

        for (Iterator i = lConsumoNormal.iterator(); i.hasNext(); ) {
            LecturesVO doTmp = (LecturesVO)i.next();
            lRet.add(doTmp);
        }

        return lRet;
    }

    /*public static double validaConsumo(LecturesVO doTmp, long consumoMinimo, 
                                     long cuentaMaximaMedidor) {
        double consumo = 0;
        long promedioActual = doTmp.getPromedioActual();
        double lectLecture = doTmp.getLectLecture();
        double lastLecture = doTmp.getLectLecture2();
        double diametro = doTmp.getDmtValue();
        double consumoTemporal = 0;
        boolean band = false;
        
            if (doTmp.getAnmId() == Constants.SIN_LECTURA_ANM_ID && 
                !band) { //CU-FACT-003 RN3.1
                if (promedioActual > 0) {
                    consumo = promedioActual;
                    band = true;
                } else {
                    consumo = consumoMinimo;
                    band = true;
                }
                doTmp.setRNLog("CU-FACT-003 RN3.1");
            }
            if (doTmp.getAnmId() == Constants.SIN_MEDIDOR_ANM_ID && 
                doTmp.getRteId() == Constants.RTE_ID_DOMESTICO && 
                (doTmp.getRznIdType() == Constants.POPULAR_RZN_TYPE_ID || 
                 doTmp.getRznIdType() == Constants.PROLETARIA_RZN_TYPE_ID) && 
                !band) { //CU-FACT-003 RN3.2        
                consumo = consumoMinimo;
                band = true;
                doTmp.setRNLog("CU-FACT-003 RN3.2");
            }

            //CU-FACT-003 RN3.3 DEFINIDO POR CARLOS
            if (doTmp.getAnmId() == Constants.CAMBIO_MEDIDOR_ANM_ID || doTmp.getAnmId() == Constants.REINST_MEDIDOR_ANM_ID || doTmp.getAnmId() == Constants.INST_MEDIDOR_ANM_ID) {
                if (doTmp.getMicroExecutionDate() != null && doTmp.getLastDate() != null && doTmp.getLectDate() != null) {
                    if (doTmp.getMicroExecutionDate().after(doTmp.getLastDate()) && 
                        (doTmp.getMicroExecutionDate().before(doTmp.getLectDate()) || 
                         doTmp.getMicroExecutionDate().equals(doTmp.getLectDate()))) {
                        if (lectLecture > 0 && 
                            lectLecture > doTmp.getLectMeterIns()) {
                            long diaMilisegundos = 1000 * 60 * 60 * 24;
                            double consumoMedidor = 
                                lectLecture - doTmp.getLectMeterIns();
                            long diferenciaFechas = 
                                ((doTmp.getLectDate().getTime() - 
                                  doTmp.getMicroExecutionDate().getTime()) / 
                                 diaMilisegundos);
                            if (consumoMedidor > 0 && diferenciaFechas > 0) {
                                double promedioConsumo = 
                                    consumoMedidor / diferenciaFechas;
                                consumo = 
                                        promedioConsumo * ((doTmp.getLectDate().getTime() - 
                                                            doTmp.getLastDate().getTime()) / 
                                                           diaMilisegundos);
                                if (consumo < promedioActual)
                                    consumo = promedioActual;
                            } else {
                                consumo = promedioActual;
                            }
                            band = true;
                        } else {
                            consumo = promedioActual;
                            band = true;
                        }
                        doTmp.setRNLog("CU-FACT-003 RN3.3");
                    }
                }
            }

            if (lectLecture > lastLecture && !band) { //CU-FACT-003 RN3.4
                if (lastLecture > 0) {
                    if (diametro >= 1.5 && (lectLecture - lastLecture) < 200) {
                        consumo = 200;
                        band = true;
                    } else {
                        consumo = lectLecture - lastLecture;
                        band = true;
                    }
                    doTmp.setRNLog("CU-FACT-003 RN3.4");
                }

                if (lastLecture <= 0) {
                    if (diametro >= 1.5 && promedioActual < 200) {
                        consumo = 200;
                        band = true;
                    } else {
                        consumo = promedioActual;
                        band = true;
                    }
                    doTmp.setRNLog("CU-FACT-003 RN3.4");
                }
            }

            if (lectLecture < lastLecture && lectLecture > 0 && 
                !band) { //CU-FACT-003 RN3.5
                if (diametro <= 1) {
                    consumoTemporal = 
                            (cuentaMaximaMedidor - lastLecture) + lectLecture;
                    if (consumoTemporal < (promedioActual * 2)) {
                        consumo = consumoTemporal;
                        doTmp.setAnmInfo1(Constants.VUELTA_MEDIDOR_ANM_ID);
                        band = true;
                    } else {
                        consumo = promedioActual;
                        doTmp.setAnmId(Constants.MENOR_ANM_ID);
                        band = true;
                    }
                    doTmp.setRNLog("CU-FACT-003 RN3.5");
                }
            }

            if (doTmp.getPromedioFijo() > 0 && lectLecture == 0 && 
                !band) { //CU-FACT-003 RN3.6
                consumo = doTmp.getPromedioFijo();
                band = true;
                doTmp.setRNLog("CU-FACT-003 RN3.6");
            }

            if (doTmp.getPromedioFijo() == 0 && lectLecture == 0 && 
                !band) { //CU-FACT-003 RN3.7
                if (doTmp.getConsumoSugerido() > promedioActual) {
                    consumo = doTmp.getConsumoSugerido();
                    band = true;
                } else {
                    consumo = promedioActual;
                    band = true;
                }
                doTmp.setRNLog("CU-FACT-003 RN3.7");
            }

            if (!band) { //CU-FACT-003 RN3.8
                if (diametro >= 1.5 && promedioActual < 200)
                    consumo = 200;
                else
                    consumo = promedioActual;
                band = true;

                doTmp.setRNLog("CU-FACT-003 RN3.8");

                if (doTmp.getAnmId() == 0) {
                    if (lectLecture == lastLecture)
                        doTmp.setAnmId(Constants.PEGADO_ANM_ID);
                    if (lectLecture > lastLecture)
                        doTmp.setAnmId(Constants.MENOR_ANM_ID);
                }
            }

        //CU-FACT-004 RN7//////////////////////////////////////////////////////////////////////////////
        if (doTmp.getNewAccDaysAct() > -1 && doTmp.getNewAccDaysAnt() < 0) {
            if (doTmp.getNewAccDaysAct() <= doTmp.getNewAccDaysLimit()) {
                doTmp.setFlagInvoice(Constants.DEFAULT_0); //No se factura (hasta el siguiente mes)
            } else {
                consumo = 
                        (doTmp.getConsumoSugerido() * doTmp.getNewAccDaysAct()) / 
                        doTmp.getMonthDays();
            }
        }

        if (doTmp.getNewAccDaysAct() > -1 && doTmp.getNewAccDaysAnt() > -1) {
            if (doTmp.getNewAccDaysAnt() <= doTmp.getNewAccDaysLimit()) {
                if (lectLecture > lastLecture) {
                    consumo = lectLecture - lastLecture;
                    long diasTranscurridos = 
                        doTmp.getNewAccDaysAct() - doTmp.getNewAccDaysAnt();
                    consumo = 
                            consumo + (consumo * (doTmp.getNewAccDaysAnt() / diasTranscurridos));
                } else {
                    if (doTmp.getConsumoSugerido() >= promedioActual)
                        consumo = doTmp.getConsumoSugerido();
                    else
                        consumo = promedioActual;
                }

            }
        }
        /////////////////////////////////////////////////////////////////////////////////////////////////          
        return consumo;
    }*/
    
    public static double[] calculos(LecturesVO doTmp) {
        double[] dRet = new double[4];
        double consumo = 0;
        double volumenCorregido = 0;
        double totalEnergia = 0;
        double factorCorreccion = doTmp.getCorrectionFactor();
        double poderCalorifico = doTmp.getCalorificPower();
        double promedioActual = doTmp.getPromedioActual();
        double lectLecture = doTmp.getLectLecture();
        double lectInst = doTmp.getEstLectInst();
        String conLectAnt = doTmp.getEstConLectAnt();
        String sCalcConsumo = "NORMAL";
        double dConsValido = 1; //1 positivo, 0 negativo
        
        //VALIDA LA MANERA EN LA QUE SE CALCULARA EL CONSUMO
        /* No se toma en cuenta la anomalia por peticion de GNN
         * if(doTmp.getAnmId() == Constants.MEDIDOR_RECICLADO_ANM_ID) {*/
        //Verifico si cuento con una fecha de orden de Medicion
        if (doTmp.getMicroExecutionDate() != null){
            //Verifica si la orden de medicion es de cuenta nueva o reinstalacion
            //Lo verifica con la lectura anterior
            if(conLectAnt.equals("SI")){
                //Reinstalacion
                //Valida que la orden este dentro del periodo de facturacion
                if (doTmp.getMicroExecutionDate().after(doTmp.getLastDate()) && 
                (doTmp.getMicroExecutionDate().before(doTmp.getLectDate()) || doTmp.getMicroExecutionDate().equals(doTmp.getLectDate()))) {
                    //Valida que haya consumo valido
                    if(lectLecture > 0 && lectLecture > lectInst){
                        sCalcConsumo = "ESTIMA_CAMBIO";
                    }else{
                        sCalcConsumo = "PROMEDIO_ACTUAL";
                    }
                }
                else{        
                    sCalcConsumo = "NORMAL";
                }
            } else {
                //Cuenta Nueva
                sCalcConsumo = "ESTIMA_NUEVA";
            }
        }
        else{
            //Verifica si debe proceder a un consumo normal o a un promedio actual
            if(doTmp.getLastDate() != null && doTmp.getLectDate() != null)
                sCalcConsumo = "NORMAL";
            else
                sCalcConsumo = "PROMEDIO_ACTUAL";
        }
        /* No se toma en cuenta la anomalia por peticion de GNN
        }
        else{        
            if(doTmp.getLectLecture()-doTmp.getLectLecture2() > 0){
               consumo = doTmp.getLectLecture()-doTmp.getLectLecture2();
            }
        }*/
        
        
        //LLEVA A CABO EL CALCULO
        if(sCalcConsumo.equals("NORMAL")){
            consumo = doTmp.getLectLecture()-doTmp.getLectLecture2();
        } 
        if(sCalcConsumo.equals("ESTIMA_CAMBIO")){
            //Obtiene UN dia en milisegundos
            long diaMilisegundos = 1000 * 60 * 60 * 24;
            //Obtiene el consumo apartir de la lectura de instalacion
            double consumoMedidor = lectLecture - lectInst;
            //Dias en los que consumio con el medidor instalado
            long diferenciaFechas = ((doTmp.getLectDate().getTime() - doTmp.getMicroExecutionDate().getTime()) / diaMilisegundos);
            //Valida que los calculos sean correctos
            if(consumoMedidor > 0 && diferenciaFechas > 0){
                //Obtiene el consumo por dia del medido nuevo
                double promedioConsumo = consumoMedidor/diferenciaFechas;
                //multiplica el consumo diario por los dias transurridos en el mes de facturacion
                consumo = promedioConsumo * ((doTmp.getLectDate().getTime() - doTmp.getLastDate().getTime()) / diaMilisegundos);
                /*//Validar con GNN cuando el consumo estimado sea menor que el promedio
                if(consumo < promedioActual)
                   consumo = promedioActual;
                */
            }else{
                //Asigna el consumo promedio de la cuenta
                sCalcConsumo = "PROMEDIO_ACTUAL";
            }
        }
        if(sCalcConsumo.equals("ESTIMA_NUEVA")){
            consumo = lectLecture - lectInst;
        }
        if(sCalcConsumo.equals("PROMEDIO_ACTUAL")){
            consumo = promedioActual;
        }
        
        //Si el consumo es negativo, se mostrara en pantalla una alerta para la correccion de dicho dato
        if(consumo < 0){
            //Si la cuenta esta congelada
            if(doTmp.getCacId() == Constants.CAC_ID_CUENTAS_CONGELADAS){
                //El consumo se hace 0
                consumo = 0;
                log.debug("Cuenta " + doTmp.getAccId() + "esta congelada y tiene consumo negativo: " +  consumo );
                dConsValido = 2;
            }else{
                log.debug("Cuenta " + doTmp.getAccId() + " tiene consumo negativo: " +  consumo);
                dConsValido = 0;
            }
        }
        
        /*
        //Si el consumo es negativo, se mostrara en pantalla una alerta para la correccion de dicho dato
        if(consumo < 0){
            //Si la cuenta esta congelada
            log.debug("Cuenta " + doTmp.getAccId() + " tiene consumo negativo: " +  consumo);
            dConsValido = 0;
        }
         */
        
        
        volumenCorregido = Math.rint((consumo * factorCorreccion) * 10000) / 10000;
        totalEnergia = Math.rint((volumenCorregido * poderCalorifico) * 10000) / 10000;

        dRet[0] = Math.rint(consumo*10000)/10000;
        dRet[1] = volumenCorregido;
        dRet[2] = totalEnergia;
        dRet[3] = dConsValido;
           
        /////////////////////////////////////////////////////////////////////////////////////////////////          
        return dRet;
    }


    private static final String UPDATE_LECTURES_SQL = 
        "update LECTURES set LAST_UPDATE_USER=?,LAST_UPDATE_DATETIME=?,LECT_STATUS=?,LECT_CONSUMPTION=?,CORRECT_VOLUME=?,TOTAL_ENERGY=?,RN_LOG=? " + 
        "where ACC_ID=? AND CCAL_ID=? AND SUB_ID=? AND SEC_ID=?";

    public static void updateLectures(List lParams, 
                                      Connection con) throws SQLException {

        try {
            DataAccessObject.executeUpdate(UPDATE_LECTURES_SQL, lParams, con, 
                                           new ConnectorVO());

        } catch (SQLException e) {
            throw e;
        }
    }

    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    /**
     * 
     * Inserta en la tabla DT_REPORTS los parametros que se utilizaran para realizar la impresion de las subrutas
     * 
     * @param con Conexion hacia la BD
     * @return Regresa el Id con
     * @throws SQLException
     */
    public static String imprimeSubRutas(List lRoute, UserSession user, 
                                         Connection con) throws SQLException {

        long seq = 0;
        try {
            RutasVO doRoute = (RutasVO)lRoute.get(0);
            String sTmp = 
                "P_SUB_ID=" + doRoute.getSubId() + "&P_ROUTE_ID=" + doRoute.getRouteId() + 
                "&P_SUBROUTE_ID=" + doRoute.getSubRouteId() + "&USER_ID=" + 
                user.getUserId();
            List lParam = new ArrayList();
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }

        return Long.toString(seq);
    }

    private static final String LECTURE_DATE = 
        "SELECT CCC_PERIOD,LECTURE_DATE,RIGHT_DATE,CCC_VALIDATION FROM(" + 
        "SELECT cp.CCC_PERIOD,LIM_INF LECTURE_DATE," + 
        "DECODE(TRUNC(lim_inf),(SELECT TRUNC(SYSDATE) FROM dual),'TRUE',CASE WHEN TRUNC(ccc_validation)-TRUNC(SYSDATE) >= 0 THEN 'TRUE' ELSE 'FALSE' END) RIGHT_DATE,cp.SUB_ID,cp.SEC_ID,ccc.ccc_read,ccc.ccc_validation " + 
        "FROM CURRENT_PERIOD cp " + 
        "INNER JOIN cat_commercial_calendar ccc ON (ccc.sub_id = cp.sub_id AND ccc.sec_id = cp.sec_id AND ccc.ccc_period = cp.ccc_period)" + 
        ")WHERE SUB_ID = ? and SEC_ID = ? AND RIGHT_DATE = ?";
        
    public static List getLectureDate(long subsistema, long sector) {
        List lParams = new ArrayList();
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        lParams.add("FALSE");
        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(LECTURE_DATE, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al verificar la fecha de lectura");
        }
        return lTmp;
    }
    
    private static final String GET_DETAIL_CUENTAS = 
        "SELECT  A.ACC_ID, A.CLN_ID,  A.MET_ID, A.MBR_ID, CMB.MBR_DESCRIPTION, A.RTE_ID, CR.RTE_DESCRIPTION, C.CLN_FISCAL_ADDR, " + 
        "        CTS.STT_EQUIV|| ' '|| LOT.LOT_STREET||DECODE(LOT.LOT_STREET_NUM,NULL,'',' '||LOT.LOT_STREET_NUM)||DECODE(LOT.LOT_INT_NUM,NULL,'',' '||LOT.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(LOT.LOT_ZIP_CODE,NULL,'',' CP ' ||LOT.LOT_ZIP_CODE)|| ' '|| LOT.LOT_ORIENT AS CLIENTE_DIRECCION " + 
        "FROM ACCOUNTS A, " + 
        "     CLIENTS C, " + 
        "     LOTS LOT, " + 
        "     CAT_RESIDENTIAL_ZONE CRZ, " + 
        "     CAT_STREET_TYPES CTS, " + 
        "     CAT_METER_BRANDS CMB, " + 
        "     CAT_RATES CR " + 
        "WHERE 1=1 " + 
        "AND A.CLN_ID = C.CLN_ID " + 
        "AND A.LOT_ID = LOT.LOT_ID " + 
        "AND CRZ.RZN_ID(+) = LOT.RZN_ID " + 
        "AND CTS.STT_ID(+) = LOT.STT_ID " + 
        "AND CMB.MBR_ID(+) = A.MBR_ID " + 
        "AND CR.RTE_ID (+) = A.RTE_ID " + 
        "AND A.ACC_ID IN ";
    
    public static List getDetailCuentas(HashMap hmTmp)throws SQLException{
        List lRet = new ArrayList();
        List lParams = (List)hmTmp.get("params");
        String sSQL = GET_DETAIL_CUENTAS + String.valueOf( hmTmp.get("andAcc") );
        for(Iterator it = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            lRet.add( (AccountsVO)AccountsVO.buildFromDO((HashMap)it.next()) );
        }
        return lRet;
    }
    
    private static final String GET_ACC_FACTORS =
    "SELECT L.ACC_ID, L.CORRECTION_FACTOR, L.CCAL_ID, L.LECT_STATUS  \n" + 
    "FROM LECTURES L\n" + 
    "WHERE CCAL_ID = ?\n" + 
    "AND ACC_ID IN";
    
    public static List getAccFactors(String sFiltCuentas, List lFiltCuentas) throws SQLException{
        String sSQL = GET_ACC_FACTORS + "( " + sFiltCuentas + " )";
        return DataAccessObject.select(sSQL, lFiltCuentas,null, new ConnectorVO());
    }
    
    private static final String GET_PARAMETRO = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
        
    public static String getCargaFactoresPath(String parametro)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(parametro);
        List lRet = DataAccessObject.select(GET_PARAMETRO, lParams,null,new ConnectorVO());
        if(lRet.size() > 0)
            sRet = (String)((HashMap)lRet.get(0)).get("VALUE");
        return sRet;
    }
    
    public static List getArchivosCargafactores(String path) throws IOException{
        List lRet = new ArrayList();
        File fTmp = new File(path);
        String[] aDir = fTmp.list();
        int cont = 0;
        if(aDir == null)
            throw new IOException("No existe el directorio");
        for (int i = 0; i < aDir.length; i++) {
            String sfile = aDir[i];
            if (sfile.endsWith(".csv") || sfile.endsWith(".CSV")) {
                log.debug("Nombre Archivo " + cont + " : " + sfile);
                cont++;
                lRet.add(sfile);
            }
        }
        return lRet;
    }
    
    public static double redondear(double numero,int digitos){
        int cifras=(int) Math.pow(10,digitos);
        return Math.rint(numero*cifras)/cifras;
    }
}