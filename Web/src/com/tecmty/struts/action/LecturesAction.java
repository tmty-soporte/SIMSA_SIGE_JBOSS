package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ArchivosVO;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.mngr.RezagoMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LecturesForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;
import com.tecmty.util.xmlDefinition.DatosLectura;

import java.io.File;
import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import java.io.FileOutputStream;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import org.apache.struts.upload.FormFile;

import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMException;
import org.jdom.input.SAXBuilder;

/**
 */
public class LecturesAction extends ActionBase {
    private static Log log = LogFactory.getLog(LecturesAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera
     * natural dentro del framework Aqui es donde se define el comportamiento
     * secundario de la accion y el resultado de la misma.
     * 
     * filesDir : Lee y decodifica uno a uno los archivos generados por la PDA y
     * hace todas las validaciones necesarias insertFiles : Inserta en la tabla de
     * Lecturas las lecturas contenidas en los registros que componen a cada archivo
     * 
     * @param mapping  The ActionMapping used to select this instance.
     * @param form     The optional ActionForm bean for this request.
     * @param request  The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager    el objeto Pager que contiene el conjunto de datos a mostrar
     * @throws IOException
     * @throws ServletException
     */
    public String doAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response, Pager pager) throws IOException, ServletException {

        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase) form;
        LecturesForm lForm = (LecturesForm) form;
        HttpSession sesion = request.getSession();
        String pathUp = LecturesMngr.getPathUp(); // Direcci�n de donde se leeran los archivos
        log.debug("path " + pathUp);
        String pathBackUp = LecturesMngr.getPathBackUp(); // Direcci�n donde se respaldaran los archivos
        HashMap hmLecturistaName = new HashMap(); // Lista de Lecturistas
        HashMap hmRutas = new HashMap(); // Lista de Rutas correspondientes a cada lecturista
        // Agrega a la lista los Id�s y nombres de Lecturistas
        List lComboLect = new ArrayList();
        for (Iterator i = LecturesMngr.getLecturistasName().iterator(); i.hasNext();) {
            HashMap hmTmp = (HashMap) i.next();
            hmLecturistaName.put(Long.toString(((Double) hmTmp.get("RDR_ID")).longValue()),
                    hmTmp.get("NAME").toString());
            String key = Long.toString(((Double) hmTmp.get("RDR_ID")).longValue());
            ComboBean cbTmp = new ComboBean(key, (String) hmTmp.get("NAME"));
            lComboLect.add(cbTmp);
        }
        lComboLect.add(0, new ComboBean("", Constants.LECTURISTA_INCORRECTO + Constants.SELECCIONE));
        request.setAttribute("comboLecturistas", (Object) lComboLect);
        UserSession usuario = getUser(request);
        Date dHoy = new Timestamp(System.currentTimeMillis());

        if ("filesDir".equals(forma.getAxn())) {
            long sub = Long.parseLong(lForm.getSubsistema());
            long sec = Long.parseLong(lForm.getSector());
            List fechaLectIncorrecta = LecturesMngr.getLectureDate(sub, sec);
            if (fechaLectIncorrecta.size() > 0) {
                String periodo = ((HashMap) fechaLectIncorrecta.get(0)).get("CCC_PERIOD").toString();
                String fecha = Constants.DATE_FORMAT
                        .format((Date) ((HashMap) fechaLectIncorrecta.get(0)).get("LECTURE_DATE"));
                String fechaVal = Constants.DATE_FORMAT
                        .format((Date) ((HashMap) fechaLectIncorrecta.get(0)).get("CCC_VALIDATION"));
                request.setAttribute("subsec", "Subsistema " + sub + " Sector " + sec);
                request.setAttribute("periodoLectura", "Periodo Actual: " + periodo);
                request.setAttribute("fechaLectura", "Fecha de Lectura: " + fecha + " - " + fechaVal);
                request.setAttribute("fechaLectIncorrecta",
                        "Imposible cargar los archivos, fecha de lecturas incorrecta.");
            } else {
                lForm.getRegsLect().clear();
                File dir = new File(pathUp);
                String[] list = dir.list();
                dir.getAbsolutePath();
                List lValidaRegs = new ArrayList(); // Lista que contiene los registros de un archivo a verificar
                List lInsertarRegs = new ArrayList(); // Lista que contiene los registros a insertar de todos los
                                                      // archivos
                List lLista = new ArrayList();

                List lOrdenTerm = new ArrayList(); // Lista que contiene las ordenes que fueron Terminadas
                List lOrdenNoTerm = new ArrayList(); // Lista que contiene las ordenes que no fueron terminadas

                boolean cuentaInexistente = false;
                if (list != null) {
                    for (int f = 0; f < list.length; f++) {
                        String filePath = pathUp + list[f];
                        try {
                            File fTmp = new File(filePath);
                            if (fTmp.isFile() && list[f].startsWith("R") && list[f].toLowerCase().endsWith(".xml")) { // Aqui
                                                                                                                      // validamos
                                                                                                                      // que
                                                                                                                      // lo
                                                                                                                      // que
                                                                                                                      // se
                                                                                                                      // va
                                                                                                                      // a
                                                                                                                      // leer
                                                                                                                      // sea
                                                                                                                      // un
                                                                                                                      // archivo
                                                                                                                      // y
                                                                                                                      // su
                                                                                                                      // nombre
                                                                                                                      // empiece
                                                                                                                      // con
                                                                                                                      // la
                                                                                                                      // letra
                                                                                                                      // R
                                if (sub == Long.parseLong(list[f].subSequence(1, 3).toString())
                                        && sec == Long.parseLong(list[f].subSequence(3, 5).toString())) {
                                    ArchivosVO archivo = new ArchivosVO();
                                    archivo.setNombreArchivo(list[f]);
                                    log.debug("Archivo: " + fTmp.getAbsolutePath());

                                    SAXBuilder builder = new SAXBuilder();
                                    Document doc = builder.build(new File(fTmp.getAbsolutePath()));
                                    Iterator itr = doc.getRootElement().getChildren().iterator();

                                    int numRegistros = 0; // Total de registros
                                    int regCompleto = 0; // N�mero de registros completos
                                    int regIncompleto = 0; // N�mero de registros incompletos
                                    int sinCapturar = 0; // N�mero de registros sin lectura
                                    int wrongSubSec = 0;
                                    int parseError = 0;
                                    String lecturistaName = "";
                                    String subsec = "";
                                    String subsecFolder = "";
                                    String calComFolder = "";
                                    DatosLectura tags = new DatosLectura();
                                    while (itr.hasNext()) {
                                        numRegistros++;
                                        LecturesVO doRow = new LecturesVO();
                                        UserSession user = getUser(request);
                                        Date dNow = new Timestamp(System.currentTimeMillis());
                                        Element elem = (Element) itr.next();
                                        boolean regCorrecto = true;
                                        boolean conLectura = true;
                                        String[] obligatoryTags = tags.getObligatoryTagsNames();
                                        for (int i = 0; i < obligatoryTags.length; i++) {
                                            String sTmp = elem.getChildText(obligatoryTags[i]);
                                            if (sTmp == null || sTmp.trim().length() == 0) {
                                                regCorrecto = false;
                                            }
                                        }
                                        String tmpL = elem.getChildText(tags.tagLectura());
                                        String tmpA = elem.getChildText(tags.tagAnomaliaId());
                                        if ((tmpL == null || tmpL.trim().length() == 0)
                                                && (tmpA == null || tmpA.trim().length() == 0)) {
                                            conLectura = false;
                                        }

                                        if (regCorrecto) {
                                            long subsistema = 0;
                                            long sector = 0;
                                            try {
                                                subsistema = Long.parseLong(elem.getChildText(tags.tagSub()).trim());
                                                sector = Long.parseLong(elem.getChildText(tags.tagSec()).trim());
                                            } catch (Exception e) {
                                                log.error(e.getMessage());
                                            }
                                            lecturistaName = elem.getChildText(tags.tagLecturista()) == null
                                                    || elem.getChildText(tags.tagLecturista()).trim().length() == 0 ? ""
                                                            : elem.getChildText(tags.tagLecturista());
                                            if (sub != subsistema || sec != sector) {
                                                wrongSubSec++;
                                            } else {
                                                regCompleto++;
                                                subsec = subsistema + " - " + sector;
                                                subsecFolder = subsistema + "_" + sector;
                                                if (conLectura) {

                                                    try {
                                                        long lecturistaId = Long
                                                                .parseLong(elem.getChildText(tags.tagLecturistaId()));
                                                        long cuenta = Long
                                                                .parseLong(elem.getChildText(tags.tagCuenta()).trim());
                                                        double lectura = Double.parseDouble(
                                                                elem.getChildText(tags.tagLectura()) == null
                                                                        || elem.getChildText(tags.tagLectura()).trim()
                                                                                .length() == 0 ? "0"
                                                                                        : elem.getChildText(
                                                                                                tags.tagLectura()));
                                                        long anomaliaId = Long.parseLong(
                                                                elem.getChildText(tags.tagAnomaliaId()) == null
                                                                        || elem.getChildText(tags.tagAnomaliaId())
                                                                                .trim().length() == 0 ? "0"
                                                                                        : elem.getChildText(
                                                                                                tags.tagAnomaliaId()));
                                                        long anomaliaInfo = Long.parseLong(elem
                                                                .getChildText(tags.tagClaveInformativa()) == null
                                                                || elem.getChildText(tags.tagClaveInformativa()).trim()
                                                                        .length() == 0 ? "0"
                                                                                : elem.getChildText(
                                                                                        tags.tagClaveInformativa()));
                                                        String medidor = elem.getChildText(tags.tagNumMedidor()) == null
                                                                || elem.getChildText(tags.tagNumMedidor()).trim()
                                                                        .length() == 0 ? ""
                                                                                : elem.getChildText(
                                                                                        tags.tagNumMedidor());
                                                        Date fechaLectura = Constants.DATE_FORMAT
                                                                .parse(elem.getChildText(tags.tagFechaHoraLectura()));
                                                        double factorCorreccion = Double.parseDouble(elem
                                                                .getChildText(tags.tagFactorCorreccion()) == null
                                                                || elem.getChildText(tags.tagFactorCorreccion()).trim()
                                                                        .length() == 0 ? "0"
                                                                                : elem.getChildText(
                                                                                        tags.tagFactorCorreccion()));
                                                        String comentarios = elem
                                                                .getChildText(tags.tagComentarios()) == null
                                                                || elem.getChildText(tags.tagComentarios()).trim()
                                                                        .length() == 0
                                                                                ? ""
                                                                                : (elem.getChildText(
                                                                                        tags.tagComentarios()).trim()
                                                                                        .length() > 40
                                                                                                ? elem.getChildText(tags
                                                                                                        .tagComentarios())
                                                                                                        .substring(0,
                                                                                                                40)
                                                                                                : elem.getChildText(tags
                                                                                                        .tagComentarios()));
                                                        String corte = elem.getChildText(tags.tagCorte()) == null
                                                                || elem.getChildText(tags.tagCorte()).trim()
                                                                        .length() == 0 ? ""
                                                                                : elem.getChildText(tags.tagCorte());
                                                        String reconexion = elem
                                                                .getChildText(tags.tagReconexion()) == null
                                                                || elem.getChildText(tags.tagReconexion()).trim()
                                                                        .length() == 0 ? ""
                                                                                : elem.getChildText(
                                                                                        tags.tagReconexion());
                                                        long woId = Long.parseLong(
                                                                elem.getChildText(tags.tagWo()) == null || elem
                                                                        .getChildText(tags.tagWo()).trim().length() == 0
                                                                                ? "0"
                                                                                : elem.getChildText(tags.tagWo()));

                                                        doRow = LecturesMngr.getLecturesVO(subsistema, sector, cuenta,
                                                                lecturistaId, lectura, medidor, anomaliaId,
                                                                anomaliaInfo, fechaLectura, factorCorreccion,
                                                                comentarios, dNow, user);

                                                        // FIXME Aqui se leen los resultados de los cortes y
                                                        // reconexiones en XML
                                                        validaCorteReconexion(cuenta, woId, lOrdenTerm, lOrdenNoTerm,
                                                                corte, reconexion);

                                                    } catch (Exception e) {
                                                        parseError++;
                                                        regCompleto--;
                                                        log.error(e.getMessage());
                                                    }

                                                } else {
                                                    regCompleto--;
                                                    sinCapturar++;
                                                }
                                            }
                                        } else {
                                            regIncompleto++;
                                        }

                                        lValidaRegs.add(doRow);

                                    }
                                    String mensaje = "";
                                    HashMap hmTmp = LecturesMngr.verificaCamposLecturasLista(lValidaRegs, sub, sec,
                                            LecturesMngr.getPercentMinusLectures());
                                    ;
                                    try {

                                        List lTmp = (List) hmTmp.get("regInsert");
                                        for (int pos = 0; pos < lTmp.size(); pos++) { // Agrega los registros que se van
                                                                                      // a insertar
                                            LecturesVO voTmp = (LecturesVO) lTmp.get(pos);
                                            calComFolder = (voTmp.getComercialCal());
                                            if (voTmp.isIntegrar())
                                                lInsertarRegs.add(voTmp);
                                        }
                                        if (hmTmp.containsKey("cuentaInexistente")) {
                                            mensaje += hmTmp.get("cuentaInexistente");
                                            cuentaInexistente = true;
                                        } else if (hmTmp.containsKey("fechasIncorrectas")) {
                                            mensaje += (String) hmTmp.get("fechasIncorrectas");
                                        } else {
                                            mensaje += "CORRECTO";
                                        }
                                        archivo.setFolder(subsecFolder + "_" + calComFolder);
                                        archivo.setArchivoCorrecto(list[f]);

                                    } catch (Exception e) { // Verifica que errores tiene el archivo
                                        if (hmTmp.containsKey("cuentaInexistente")) {
                                            mensaje += hmTmp.get("cuentaInexistente");
                                            cuentaInexistente = true;
                                        }

                                        if (hmTmp.containsKey("fechasIncorrectas"))
                                            mensaje += hmTmp.get("fechasIncorrectas");

                                        if (hmTmp.containsKey("fueraPeriodo"))
                                            mensaje += (String) hmTmp.get("fueraPeriodo");

                                        if (hmTmp.containsKey("subsecIncorrecto"))
                                            mensaje += hmTmp.get("subsecIncorrecto");
                                    }

                                    lValidaRegs = new ArrayList();

                                    archivo.setLecturista(lecturistaName);

                                    if (!subsec.equals("")) {
                                        archivo.setSubSec(subsec);
                                    } else
                                        archivo.setSubSec("------");

                                    if (sinCapturar != 0) {
                                        archivo.setSinCapturar(Constants.SIN_CAPTURAR + sinCapturar);
                                    }

                                    if (regIncompleto != 0 || wrongSubSec != 0 || parseError != 0) {
                                        String sTmp = "";
                                        if (regCompleto != 0) {
                                            sTmp += "[" + Constants.COMPLETOS + regCompleto + "] ";
                                        }
                                        if (sinCapturar != 0) {
                                            sTmp += "[" + archivo.getSinCapturar() + "] ";
                                        }
                                        if (regIncompleto != 0) {
                                            sTmp += "[" + Constants.INCOMPLETOS + regIncompleto + "] ";
                                        }
                                        if (wrongSubSec != 0) {
                                            sTmp += "[" + Constants.SUB_SEC_WRONG_REG.replaceFirst("%n%",
                                                    Integer.toString(wrongSubSec)) + "] ";
                                        }
                                        if (parseError != 0) {
                                            sTmp += "[" + Constants.PARSE_ERROR.replaceFirst("%n%",
                                                    Integer.toString(parseError)) + "] ";
                                        }
                                        archivo.setNumRegistros(sTmp);
                                        archivo.setEstadoArchivo(Constants.ERROR_LECTURA);
                                    } else {
                                        archivo.setNumRegistros("[" + Long.toString(numRegistros) + "] "
                                                + (archivo.getSinCapturar() == null ? "" : archivo.getSinCapturar()));
                                        archivo.setEstadoArchivo(mensaje);
                                    }

                                    lLista.add(archivo);
                                } else {
                                    log.debug("Archivo: " + fTmp.getAbsolutePath() + " No pertenece al Subsistema "
                                            + sub + " Sector " + sec);
                                }
                            } else { // Esto es para borrar el archivo si no es xml
                                if (fTmp.isFile() && !list[f].toLowerCase().endsWith(".xml"))
                                    fTmp.delete();
                            }
                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        } catch (JDOMException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    ArchivosVO tmp = new ArchivosVO();
                    for (int i = 0; i < lLista.size(); i++) {
                        for (int j = lLista.size() - 1; j >= 1; j--) {
                            long x = Long.parseLong(
                                    ((ArchivosVO) lLista.get(j)).getNombreArchivo().subSequence(4, 6).toString());
                            long y = Long.parseLong(
                                    ((ArchivosVO) lLista.get(j - 1)).getNombreArchivo().subSequence(4, 6).toString());
                            if (x < y) {
                                tmp = (ArchivosVO) lLista.get(j);
                                lLista.set(j, (ArchivosVO) lLista.get(j - 1));
                                lLista.set(j - 1, tmp);
                                tmp = (ArchivosVO) lLista.get(j);
                            }
                        }
                    }

                    lForm.setRegsOrdTerm(lOrdenTerm);
                    lForm.setRegsOrdNoTerm(lOrdenNoTerm);
                    lForm.setRegsLect(lInsertarRegs);
                    int correcto = 0;
                    List lCorrectos = new ArrayList();
                    List lFolder = new ArrayList();
                    for (int i = 0; i < lLista.size(); i++) {
                        ArchivosVO voTmp = ((ArchivosVO) lLista.get(i));
                        voTmp.setIndex(i + 1);
                        if (voTmp.getArchivoCorrecto() != null) {
                            lCorrectos.add(voTmp.getNombreArchivo());
                            lFolder.add(voTmp.getFolder());
                            correcto++;
                        }
                    }
                    request.setAttribute("archivos", (Object) lLista);

                    if (correcto > 0 && !cuentaInexistente) { // Valida que no contenga cuentas inexistentes
                        request.setAttribute("guardar", "Guardar");
                    }

                    sesion.setAttribute("archivosCorrectos", (Object) lCorrectos);
                    sesion.setAttribute("folder", (Object) lFolder);
                    if (lLista.size() == 0) {
                        request.setAttribute("sinArchivos", Constants.SIN_ARCHIVOS);
                    }
                } else {
                    request.setAttribute("errorDirectorioLectura", Constants.ERROR_DIRECTORIO_LECTURA + " " + pathUp);
                }
            }
        }
        if ("insertFiles".equals(forma.getAxn())) {
            Connection conGlobal = null;
            try {
                conGlobal = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                        Constants.PASSWORD, Constants.DATASOURCE_NAME, Constants.DATA_SOURCE_CONNECTION,
                        Constants.DRIVER);
                LecturesDAO.insertMany(lForm.getRegsLect(), request, conGlobal);
                // FIXME Inserta las ordenes de trabajo
                LecturesVO voRow = (LecturesVO) (lForm.getRegsLect()).get(0);
                RezagoMngr.confirmaCorteReconexion(lForm.getRegsOrdTerm(), lForm.getRegsOrdNoTerm(), dHoy,
                        voRow.getLectDate(), usuario.getUserId(), voRow.getRdrId(), conGlobal, request);

                conGlobal.commit();

                List lCorrecto = (List) sesion.getAttribute("archivosCorrectos");
                List lFolder = (List) sesion.getAttribute("folder");
                for (int i = 0; i < lCorrecto.size(); i++) { // Elimina y Respalda los archivos que fueron insertados
                    String folder = lFolder.get(i).toString().split("_")[0];
                    String folder2 = lFolder.get(i).toString().split("_")[1];
                    String folder3 = lFolder.get(i).toString().split("_")[2].substring(0, 4);
                    String folder4 = lFolder.get(i).toString().split("_")[2].substring(4, 6);

                    LecturesMngr.filesCopyDelete(pathUp + lCorrecto.get(i),
                            pathBackUp + folder + "/" + folder2 + "/" + folder3 + "/" + folder4 + "/",
                            (String) lCorrecto.get(i));
                }
                request.setAttribute("finalizado", lForm.getRegsLect().size() + Constants.LECTURAS_REGISTRADAS);
            } catch (SQLException e) {
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                log.error(e.getMessage());
                try {
                    conGlobal.rollback();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
            } finally {
                if (conGlobal != null) {
                    try {
                        conGlobal.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    }
                }
            }

            lForm.getRegsLect().clear();

        }
        if ("filesDirTest".equals(forma.getAxn())) {

            FormFile file = lForm.getFile();
            String fileName = file.getFileName();
            long sub = Long.parseLong(fileName.subSequence(1, 3).toString());
            long sec = Long.parseLong(fileName.subSequence(3, 5).toString());
            // long sub = Long.parseLong(lForm.getSubsistema());
            // long sec = Long.parseLong(lForm.getSector());
            List fechaLectIncorrecta = LecturesMngr.getLectureDate(sub, sec);
            if (fechaLectIncorrecta.size() > 0) {
                String periodo = ((HashMap) fechaLectIncorrecta.get(0)).get("CCC_PERIOD").toString();
                String fecha = Constants.DATE_FORMAT
                        .format((Date) ((HashMap) fechaLectIncorrecta.get(0)).get("LECTURE_DATE"));
                String fechaVal = Constants.DATE_FORMAT
                        .format((Date) ((HashMap) fechaLectIncorrecta.get(0)).get("CCC_VALIDATION"));
                request.setAttribute("subsec", "Subsistema " + sub + " Sector " + sec);
                request.setAttribute("periodoLectura", "Periodo Actual: " + periodo);
                request.setAttribute("fechaLectura", "Fecha de Lectura: " + fecha + " - " + fechaVal);
                request.setAttribute("fechaLectIncorrecta",
                        "Imposible cargar los archivos, fecha de lecturas incorrecta.");
            } else {
                lForm.getRegsLect().clear();

                List lValidaRegs = new ArrayList(); // Lista que contiene los registros de un archivo a verificar
                List lInsertarRegs = new ArrayList(); // Lista que contiene los registros a insertar de todos los
                                                      // archivos
                List lLista = new ArrayList();

                List lOrdenTerm = new ArrayList(); // Lista que contiene las ordenes que fueron Terminadas
                List lOrdenNoTerm = new ArrayList(); // Lista que contiene las ordenes que no fueron terminadas

                boolean cuentaInexistente = false;
                if (file != null) {

                    try {
                        File fTmp = new File(fileName);
                        if (fileName.startsWith("R") && fileName.toLowerCase().endsWith(".xml")) { // Aqui validamos que lo que se va a leer sea un archivo xml y su nombre empiece con la letra R
                            if (sub > 0 && sec > 0) {
                                ArchivosVO archivo = new ArchivosVO();
                                archivo.setNombreArchivo(fileName);
                                log.debug("Archivo: " + file.getInputStream());

                                SAXBuilder builder = new SAXBuilder();
                                Document doc = builder.build(file.getInputStream());
                                Iterator itr = doc.getRootElement().getChildren().iterator();

                                int numRegistros = 0; // Total de registros
                                int regCompleto = 0; // N�mero de registros completos
                                int regIncompleto = 0; // N�mero de registros incompletos
                                int sinCapturar = 0; // N�mero de registros sin lectura
                                int wrongSubSec = 0;
                                int parseError = 0;
                                String lecturistaName = "";
                                String subsec = "";
                                String subsecFolder = "";
                                String calComFolder = "";
                                DatosLectura tags = new DatosLectura();
                                while (itr.hasNext()) {
                                    numRegistros++;
                                    LecturesVO doRow = new LecturesVO();
                                    UserSession user = getUser(request);
                                    Date dNow = new Timestamp(System.currentTimeMillis());
                                    Element elem = (Element) itr.next();
                                    boolean regCorrecto = true;
                                    boolean conLectura = true;
                                    String[] obligatoryTags = tags.getObligatoryTagsNames();
                                    for (int i = 0; i < obligatoryTags.length; i++) {
                                        String sTmp = elem.getChildText(obligatoryTags[i]);
                                        if (sTmp == null || sTmp.trim().length() == 0) {
                                            regCorrecto = false;
                                        }
                                    }
                                    String tmpL = elem.getChildText(tags.tagLectura());
                                    String tmpA = elem.getChildText(tags.tagAnomaliaId());
                                    if ((tmpL == null || tmpL.trim().length() == 0)
                                            && (tmpA == null || tmpA.trim().length() == 0)) {
                                        conLectura = false;
                                    }

                                    if (regCorrecto) {
                                        long subsistema = 0;
                                        long sector = 0;
                                        try {
                                            subsistema = Long.parseLong(elem.getChildText(tags.tagSub()).trim());
                                            sector = Long.parseLong(elem.getChildText(tags.tagSec()).trim());
                                        } catch (Exception e) {
                                            log.error(e.getMessage());
                                        }
                                        lecturistaName = elem.getChildText(tags.tagLecturista()) == null
                                                || elem.getChildText(tags.tagLecturista()).trim().length() == 0 ? ""
                                                        : elem.getChildText(tags.tagLecturista());
                                        if (sub != subsistema || sec != sector) {
                                            wrongSubSec++;
                                        } else {
                                            regCompleto++;
                                            subsec = subsistema + " - " + sector;
                                            subsecFolder = subsistema + "_" + sector;
                                            if (conLectura) {

                                                try {
                                                    long lecturistaId = Long
                                                            .parseLong(elem.getChildText(tags.tagLecturistaId()));
                                                    long cuenta = Long
                                                            .parseLong(elem.getChildText(tags.tagCuenta()).trim());
                                                    double lectura = Double.parseDouble(elem
                                                            .getChildText(tags.tagLectura()) == null
                                                            || elem.getChildText(tags.tagLectura()).trim().length() == 0
                                                                    ? "0"
                                                                    : elem.getChildText(tags.tagLectura()));
                                                    long anomaliaId = Long
                                                            .parseLong(elem.getChildText(tags.tagAnomaliaId()) == null
                                                                    || elem.getChildText(tags.tagAnomaliaId()).trim()
                                                                            .length() == 0 ? "0"
                                                                                    : elem.getChildText(
                                                                                            tags.tagAnomaliaId()));
                                                    long anomaliaInfo = Long.parseLong(
                                                            elem.getChildText(tags.tagClaveInformativa()) == null
                                                                    || elem.getChildText(tags.tagClaveInformativa())
                                                                            .trim().length() == 0 ? "0"
                                                                                    : elem.getChildText(tags
                                                                                            .tagClaveInformativa()));
                                                    String medidor = elem.getChildText(tags.tagNumMedidor()) == null
                                                            || elem.getChildText(tags.tagNumMedidor()).trim()
                                                                    .length() == 0 ? ""
                                                                            : elem.getChildText(tags.tagNumMedidor());
                                                    Date fechaLectura = Constants.DATE_FORMAT
                                                            .parse(elem.getChildText(tags.tagFechaHoraLectura()));
                                                    double factorCorreccion = Double.parseDouble(
                                                            elem.getChildText(tags.tagFactorCorreccion()) == null
                                                                    || elem.getChildText(tags.tagFactorCorreccion())
                                                                            .trim().length() == 0 ? "0"
                                                                                    : elem.getChildText(tags
                                                                                            .tagFactorCorreccion()));
                                                    String comentarios = elem
                                                            .getChildText(tags.tagComentarios()) == null
                                                            || elem.getChildText(tags.tagComentarios()).trim()
                                                                    .length() == 0
                                                                            ? ""
                                                                            : (elem.getChildText(tags.tagComentarios())
                                                                                    .trim().length() > 40
                                                                                            ? elem.getChildText(tags
                                                                                                    .tagComentarios())
                                                                                                    .substring(0, 40)
                                                                                            : elem.getChildText(tags
                                                                                                    .tagComentarios()));
                                                    String corte = elem.getChildText(tags.tagCorte()) == null
                                                            || elem.getChildText(tags.tagCorte()).trim().length() == 0
                                                                    ? ""
                                                                    : elem.getChildText(tags.tagCorte());
                                                    String reconexion = elem.getChildText(tags.tagReconexion()) == null
                                                            || elem.getChildText(tags.tagReconexion()).trim()
                                                                    .length() == 0 ? ""
                                                                            : elem.getChildText(tags.tagReconexion());
                                                    long woId = Long.parseLong(elem.getChildText(tags.tagWo()) == null
                                                            || elem.getChildText(tags.tagWo()).trim().length() == 0
                                                                    ? "0"
                                                                    : elem.getChildText(tags.tagWo()));

                                                    doRow = LecturesMngr.getLecturesVO(subsistema, sector, cuenta,
                                                            lecturistaId, lectura, medidor, anomaliaId, anomaliaInfo,
                                                            fechaLectura, factorCorreccion, comentarios, dNow, user);

                                                    // FIXME Aqui se leen los resultados de los cortes y reconexiones en
                                                    // XML
                                                    validaCorteReconexion(cuenta, woId, lOrdenTerm, lOrdenNoTerm, corte,
                                                            reconexion);

                                                } catch (Exception e) {
                                                    parseError++;
                                                    regCompleto--;
                                                    log.error(e.getMessage());
                                                }

                                            } else {
                                                regCompleto--;
                                                sinCapturar++;
                                            }
                                        }
                                    } else {
                                        regIncompleto++;
                                    }

                                    lValidaRegs.add(doRow);

                                }
                                String mensaje = "";
                                HashMap hmTmp = LecturesMngr.verificaCamposLecturasLista(lValidaRegs, sub, sec,
                                        LecturesMngr.getPercentMinusLectures());
                                ;
                                try {

                                    List lTmp = (List) hmTmp.get("regInsert");
                                    for (int pos = 0; pos < lTmp.size(); pos++) { // Agrega los registros que se van a
                                                                                  // insertar
                                        LecturesVO voTmp = (LecturesVO) lTmp.get(pos);
                                        calComFolder = (voTmp.getComercialCal());
                                        if (voTmp.isIntegrar())
                                            lInsertarRegs.add(voTmp);
                                    }
                                    if (hmTmp.containsKey("cuentaInexistente")) {
                                        mensaje += hmTmp.get("cuentaInexistente");
                                        cuentaInexistente = true;
                                    } else if (hmTmp.containsKey("fechasIncorrectas")) {
                                        mensaje += (String) hmTmp.get("fechasIncorrectas");
                                    } else {
                                        mensaje += "CORRECTO";
                                    }
                                    archivo.setFolder(subsecFolder + "_" + calComFolder);
                                    archivo.setArchivoCorrecto(fileName);

                                } catch (Exception e) { // Verifica que errores tiene el archivo
                                    if (hmTmp.containsKey("cuentaInexistente")) {
                                        mensaje += hmTmp.get("cuentaInexistente");
                                        cuentaInexistente = true;
                                    }

                                    if (hmTmp.containsKey("fechasIncorrectas"))
                                        mensaje += hmTmp.get("fechasIncorrectas");

                                    if (hmTmp.containsKey("fueraPeriodo"))
                                        mensaje += (String) hmTmp.get("fueraPeriodo");

                                    if (hmTmp.containsKey("subsecIncorrecto"))
                                        mensaje += hmTmp.get("subsecIncorrecto");
                                }

                                lValidaRegs = new ArrayList();

                                archivo.setLecturista(lecturistaName);

                                if (!subsec.equals("")) {
                                    archivo.setSubSec(subsec);
                                } else
                                    archivo.setSubSec("------");

                                if (sinCapturar != 0) {
                                    archivo.setSinCapturar(Constants.SIN_CAPTURAR + sinCapturar);
                                }

                                if (regIncompleto != 0 || wrongSubSec != 0 || parseError != 0) {
                                    String sTmp = "";
                                    if (regCompleto != 0) {
                                        sTmp += "[" + Constants.COMPLETOS + regCompleto + "] ";
                                    }
                                    if (sinCapturar != 0) {
                                        sTmp += "[" + archivo.getSinCapturar() + "] ";
                                    }
                                    if (regIncompleto != 0) {
                                        sTmp += "[" + Constants.INCOMPLETOS + regIncompleto + "] ";
                                    }
                                    if (wrongSubSec != 0) {
                                        sTmp += "[" + Constants.SUB_SEC_WRONG_REG.replaceFirst("%n%",
                                                Integer.toString(wrongSubSec)) + "] ";
                                    }
                                    if (parseError != 0) {
                                        sTmp += "[" + Constants.PARSE_ERROR.replaceFirst("%n%",
                                                Integer.toString(parseError)) + "] ";
                                    }
                                    archivo.setNumRegistros(sTmp);
                                    archivo.setEstadoArchivo(Constants.ERROR_LECTURA);
                                } else {
                                    archivo.setNumRegistros("[" + Long.toString(numRegistros) + "] "
                                            + (archivo.getSinCapturar() == null ? "" : archivo.getSinCapturar()));
                                    archivo.setEstadoArchivo(mensaje);
                                }

                                lLista.add(archivo);
                            } else {
                                log.debug("Archivo: " + fTmp.getAbsolutePath() + " No pertenece al Subsistema " + sub
                                        + " Sector " + sec);
                            }
                        } else { // Esto es para borrar el archivo si no es xml
                            if (fTmp.isFile() && !fileName.toLowerCase().endsWith(".xml"))
                                fTmp.delete();
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    } catch (JDOMException e) {
                        System.out.println(e.getMessage());
                    }

                    ArchivosVO tmp = new ArchivosVO();
                    for (int i = 0; i < lLista.size(); i++) {
                        for (int j = lLista.size() - 1; j >= 1; j--) {
                            long x = Long.parseLong(
                                    ((ArchivosVO) lLista.get(j)).getNombreArchivo().subSequence(4, 6).toString());
                            long y = Long.parseLong(
                                    ((ArchivosVO) lLista.get(j - 1)).getNombreArchivo().subSequence(4, 6).toString());
                            if (x < y) {
                                tmp = (ArchivosVO) lLista.get(j);
                                lLista.set(j, (ArchivosVO) lLista.get(j - 1));
                                lLista.set(j - 1, tmp);
                                tmp = (ArchivosVO) lLista.get(j);
                            }
                        }
                    }

                    lForm.setRegsOrdTerm(lOrdenTerm);
                    lForm.setRegsOrdNoTerm(lOrdenNoTerm);
                    lForm.setRegsLect(lInsertarRegs);
                    int correcto = 0;
                    List lCorrectos = new ArrayList();
                    List lFolder = new ArrayList();
                    for (int i = 0; i < lLista.size(); i++) {
                        ArchivosVO voTmp = ((ArchivosVO) lLista.get(i));
                        voTmp.setIndex(i + 1);
                        if (voTmp.getArchivoCorrecto() != null) {
                            lCorrectos.add(voTmp.getNombreArchivo());
                            lFolder.add(voTmp.getFolder());
                            correcto++;
                        }
                    }
                    request.setAttribute("archivos", (Object) lLista);

                    if (correcto > 0 && !cuentaInexistente) { // Valida que no contenga cuentas inexistentes
                        request.setAttribute("guardar", "Guardar");
                    }

                    sesion.setAttribute("archivosCorrectos", (Object) lCorrectos);
                    sesion.setAttribute("folder", (Object) lFolder);
                    if (lLista.size() == 0) {
                        request.setAttribute("sinArchivos", Constants.SIN_ARCHIVOS);
                    }
                } else {
                    request.setAttribute("errorDirectorioLectura", Constants.ERROR_DIRECTORIO_LECTURA + " " + pathUp);
                }
            }
        }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int deleteMany(List doList, Connection conGlobal) {
        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = LecturesDAO.update((LecturesDO) doRow, (LecturesDO) doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, Connection conGlobal) throws SCAException {
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, HttpServletRequest request) throws SCAException {
        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("subsistemaL") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = SubsystemDAO.select((SubsystemDO) null, doOrder, null);
                sesion.setAttribute("subsistemaL", (Object) lTmp);
            }
            if (sesion.getAttribute("sectoresL") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO) null, doOrder, null);
                sesion.setAttribute("sectoresL", (Object) lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, HttpServletRequest request) throws SCAException {
        return null;
    }

    private static void validaCorteReconexion(long accId, long woId, List lOrdenTerm, List lOrdenNoTerm, String corte,
            String reconexion) {
        if (woId != 0) {
            HashMap hmTmp = new HashMap();
            hmTmp.put("accId", new Long(accId));
            hmTmp.put("woId", new Long(woId));
            if (corte.equals("CORTAR")) {
                lOrdenNoTerm.add(hmTmp);
            }
            if (corte.equals("CORTADO")) {
                hmTmp.put("orden", Constants.CORTE);
                lOrdenTerm.add(hmTmp);
            }
            if (reconexion.equals("RECONECTAR")) {
                lOrdenNoTerm.add(hmTmp);
            }
            if (reconexion.equals("RECONECTADO")) {
                hmTmp.put("orden", Constants.RECONEXION);
                lOrdenTerm.add(hmTmp);
            }
        }
    }
}
