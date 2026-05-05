package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesSummaryDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.LecturesSummaryDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.GeneracionMicromedMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LecturesForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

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


public class GeneracionMicromedAction extends ActionBase {
    private static Log log = LogFactory.getLog(GeneracionMicromedAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {

        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        LecturesForm lForm = (LecturesForm)form;
        if (forma.getAxn() == null) {
            lForm.setSector(GeneracionMicromedMngr.getSectorCurrentPeriod());
        }
        UserSession user = getUser(request);
        HashMap hmJobAnm = GeneracionMicromedMngr.getJobIdAnomalies();
        if ("generateOTM".equals(forma.getAxn())) {
            if (LecturesMngr.getSubSecStatus(lForm.getSubsistema(), 
                                             lForm.getSector()).equals(Constants.GENERACION_DE_ORDENES_PARA_MICROMEDICION)) {
                List lRegs = 
                    GeneracionMicromedMngr.getLecturesListVO(lForm.getSubsistema(), 
                                                             lForm.getSector());
                List lRegsMicro = new ArrayList();
                List lRegsLect = new ArrayList();
                String comercialCal = "";
                for (Iterator i = lRegs.iterator(); i.hasNext(); ) {
                    LecturesVO voTmp = (LecturesVO)i.next();
                    Date fechaActual = new Date();
                    try {
                        fechaActual = 
                                Constants.DATE_FORMAT.parse(Constants.DATE_FORMAT.format(fechaActual));
                    } catch (ParseException e) {
                        log.error(e.getMessage());
                    }

                    if (voTmp.getConditioningDate() != null && 
                        voTmp.getConditioningDate().before(fechaActual))
                        voTmp.setCondicionada(true);
                    double lectActual = voTmp.getLectLecture();
                    double lectAnterior = voTmp.getLectLecture2();
                    double consumo = voTmp.getLectConsumption();
                    double consumoExcesivo = 
                        Double.parseDouble(lForm.getConsumoReferencia());

                    long anomaliaActual = voTmp.getAnmId();
                    if (consumo > 10 && voTmp.getDueMonths() <= 3) {
                        if (voTmp.getAnmId() != Constants.NORMAL_ANM_ID && 
                            voTmp.getAnmId() != Constants.DESHABITADA_ANM_ID && 
                            voTmp.getAnmId() != Constants.BALDIO_ANM_ID && 
                            voTmp.getAnmId() != 
                            Constants.DESHAB_SIN_SELLO_ANM_ID && 
                            voTmp.getAnmId() != 
                            Constants.BALDIO_SIN_SELLO_ANM_ID) {
                            voTmp.setJobId(((Double)hmJobAnm.get(Long.toString(voTmp.getAnmId()))).longValue());
                            MicromedicionDO doRow = 
                                GeneracionMicromedMngr.ejecucion(voTmp, 
                                                                 consumo, 
                                                                 consumoExcesivo, 
                                                                 user);
                            if (doRow != null)
                                lRegsMicro.add(doRow);
                        } else {
                            if (voTmp.getAnmId() == 
                                Constants.DESHAB_SIN_SELLO_ANM_ID || 
                                voTmp.getAnmId() == 
                                Constants.BALDIO_SIN_SELLO_ANM_ID) {
                                if (voTmp.getAnmId() == 
                                    Constants.DESHAB_SIN_SELLO_ANM_ID) {
                                    if (consumo > 10) {
                                        voTmp.setJobId(Constants.GENERACION_INSPECCION_JOB_ID);
                                        if (voTmp.getAnmId() != 
                                            Constants.NORMAL_ANM_ID) {
                                            MicromedicionDO doRow = 
                                                GeneracionMicromedMngr.reemplaza(voTmp, 
                                                                                 consumo, 
                                                                                 consumoExcesivo, 
                                                                                 user);
                                            if (doRow != null)
                                                lRegsMicro.add(doRow);
                                        }
                                    }
                                }

                            }
                            if (lectActual == lectAnterior && 
                                voTmp.getAnmId() == Constants.NORMAL_ANM_ID && 
                                lectActual > 0 && 
                                (voTmp.getMetId() != null && !voTmp.getMetId().equals(Constants.MET_ID_CERO))) {
                                voTmp.setAnmId(Constants.PEGADO_ANM_ID);
                                // anomaliaActual = voTmp.getAnmId();
                                voTmp.setJobId(Constants.JOBID_CAMBIO_MED);
                                MicromedicionDO doRow = 
                                    GeneracionMicromedMngr.reemplaza(voTmp, 
                                                                     consumo, 
                                                                     consumoExcesivo, 
                                                                     user);
                                if (doRow != null)
                                    lRegsMicro.add(doRow);
                            }
                            if (lectAnterior > lectActual && 
                                voTmp.getAnmId() == Constants.NORMAL_ANM_ID) {
                                voTmp.setAnmId(Constants.MENOR_ANM_ID);
                                //anomaliaActual = voTmp.getAnmId();
                                voTmp.setJobId(Constants.GENERACION_INSPECCION_JOB_ID);
                                MicromedicionDO doRow = 
                                    GeneracionMicromedMngr.reemplaza(voTmp, 
                                                                     consumo, 
                                                                     consumoExcesivo, 
                                                                     user);
                                if (doRow != null)
                                    lRegsMicro.add(doRow);
                            }
                            if (voTmp.getAnmId() == 
                                Constants.DESHABITADA_ANM_ID) {
                                if (consumo > 10)
                                    voTmp.setJobId(Constants.GENERACION_INSPECCION_JOB_ID);
                                MicromedicionDO doRow = 
                                    GeneracionMicromedMngr.reemplaza(voTmp, 
                                                                     consumo, 
                                                                     consumoExcesivo, 
                                                                     user);
                                if (doRow != null)
                                    lRegsMicro.add(doRow);
                            }


                            if (voTmp.getAnmId() == Constants.NORMAL_ANM_ID) {
                                DataObject doTmp = 
                                    GeneracionMicromedMngr.variacion(voTmp, 
                                                                     consumo, 
                                                                     consumoExcesivo, 
                                                                     hmJobAnm, 
                                                                     user);
                                try {
                                    MicromedicionDO doRow = 
                                        (MicromedicionDO)doTmp;
                                    lRegsMicro.add(doRow);
                                    if (doRow.getAnomaly() == 
                                        Constants.CONSUMO_EXCESIVO_ANM_ID)
                                        voTmp.setAnmId(Constants.CONSUMO_EXCESIVO_ANM_ID);
                                } catch (Exception e) {
                                    LecturesVO doRow = (LecturesVO)doTmp;
                                    if (doRow.getAnmId() == 
                                        Constants.CONSUMO_EXCESIVO_ANM_ID)
                                        voTmp.setAnmId(doRow.getAnmId());
                                }

                            }
                            if (anomaliaActual != voTmp.getAnmId()) {
                                LecturesDO doRow = new LecturesDO();
                                doRow.setAnmId(voTmp.getAnmId());
                                doRow.setAccId(voTmp.getAccId());
                                lRegsLect.add(doRow);
                                LecturesDO doFilter = new LecturesDO();
                                doFilter.setAccId(voTmp.getAccId());
                                doFilter.setComercialCal(voTmp.getComercialCal());
                                comercialCal = voTmp.getComercialCal();
                                lRegsLect.add(doFilter);
                            }
                        }
                    }
                }
                try {
                    SubSecDO doRow = new SubSecDO();
                    SubSecDO doFilter = new SubSecDO();
                    doRow.setBillPeriod(Constants.GENERACION_DE_CARGOS_DE_FACTURACION);
                    doFilter.setSecId(Long.parseLong(lForm.getSector()));
                    doFilter.setSubId(Long.parseLong(lForm.getSubsistema()));

                    List lMicroMedNoTerminadas = 
                        GeneracionMicromedMngr.getMicroMedNoTerminada(lRegsMicro);

                    for (int j = lRegsMicro.size() - 1; j >= 0; j--) {
                        MicromedicionDO doTmp = 
                            (MicromedicionDO)lRegsMicro.get(j);
                        for (int i = 0; i < lMicroMedNoTerminadas.size(); 
                             i++) {
                            MicromedicionDO doTmp2 = 
                                (MicromedicionDO)lMicroMedNoTerminadas.get(i);
                            if (doTmp.getAccId() == doTmp2.getAccId()) {
                                lRegsMicro.remove(j);
                            }
                        }
                    }

                    for (int j = lRegsLect.size() - 1; j >= 0; j--) {
                        LecturesDO doTmp = (LecturesDO)lRegsLect.get(j);
                        for (int i = 0; i < lMicroMedNoTerminadas.size(); 
                             i++) {
                            MicromedicionDO doTmp2 = 
                                (MicromedicionDO)lMicroMedNoTerminadas.get(i);
                            if (doTmp.getAccId() == doTmp2.getAccId()) {
                                lRegsLect.remove(j);
                            }
                        }
                    }


                    GeneracionMicromedMngr.generaMany(lRegsMicro, lRegsLect, 
                                                      doRow, doFilter, null);

                    if (lRegsMicro.size() != 0) {
                        LecturesSummaryDO sumRow = new LecturesSummaryDO();
                        LecturesSummaryDO sumFilter = new LecturesSummaryDO();
                        sumRow.setLsInMicromed(lRegsMicro.size());
                        sumFilter.setSubId(Long.parseLong(lForm.getSubsistema()));
                        sumFilter.setSecId(Long.parseLong(lForm.getSector()));
                        sumFilter.setComercialCal(comercialCal);

                        LecturesSummaryDAO.update(sumRow, sumFilter, null);

                        request.setAttribute("finalizado", 
                                             Constants.OTMS_GENERADAS + 
                                             lRegsMicro.size());
                    } else
                        request.setAttribute("finalizado", 
                                             Constants.NO_SE_GENERARON_OTMS);

                } catch (SCAException e) {
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                } catch (SQLException e) {
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                }

            } else {
                request.setAttribute("fueraPeriodo", 
                                     Constants.SUBSISTEMA + lForm.getSubsistema() + 
                                     Constants.SECTOR + lForm.getSector() + 
                                     Constants.FUERA_PERIODO + 
                                     Constants.GENERACION_DE_ORDENES_PARA_MICROMEDICION);
            }

        }

        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int deleteMany(List doList, Connection conGlobal) {
        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }


    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("subsistemaGM") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaGM", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresGM") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresGM", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }
}
