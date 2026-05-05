package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LecturesForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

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


/**
 */
public class LecturesManualAction extends ActionBase {
    private static Log log = LogFactory.getLog(LecturesManualAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * captureLectures  : Agrega al grid de la pantalla Registro Manual de Lecturas una a una las lecturas 
     * deleteLectures   : Elimina del grid de la pantalla Registro Manual de Lecturas aquellas lecturas que el usuario seleccione    
     
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager el objeto Pager que contiene el conjunto de datos a mostrar
     * @throws IOException
     * @throws ServletException
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, SCAException, 
                                               ServletException {

        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        LecturesForm lForm = (LecturesForm)form;
        FormBase forma = (FormBase)form;
        HashMap hmCurrentPeriod = null;
        if (forma.getAxn() == null || "".equals(forma.getAxn())){
            hmCurrentPeriod = LecturesMngr.getCurrentPeriod(null, 0, 0);
        }else{
            Date fTmp = getDateForm(forma);
            hmCurrentPeriod = LecturesMngr.getCurrentPeriod(fTmp, Long.parseLong( lForm.getSubsistema() ) , Long.parseLong( lForm.getSector() ) );
        }
        UserSession user = getUser(request);
        log.debug("axn " + forma.getAxn());
        // List lFind = LecturesMngr.getLecturesManual(user);
        List lTmp = new ArrayList();
        //long maxParameter = LecturesMngr.getMultiplyMaxParameter();
        //long minParameter = LecturesMngr.getMultiplyMinParameter();
        if ("captureLectures".equals(forma.getAxn())) {

            if (LecturesMngr.verificaCuenta(lForm.getCuenta(), 
                                            lForm.getSubsistema(), 
                                            lForm.getSector(), 
                                            lForm.getFecha(), 
                                            lForm.getRegsLectManual(), 
                                            request)) {
                if (LecturesMngr.verificaCalComercial(lForm.getFecha(), 
                                                      lForm.getSector(), 
                                                      lForm.getSubsistema(), 
                                                      hmCurrentPeriod, 
                                                      request)) {
                    try {
                        insert(buildRowForInsert(forma, request), null);
                    } catch (SCAException e) {
                        log.error(e.getMessage());
                        ActionErrors aes = getErrors(request);
                        aes.add("errorBD", new ActionMessage("BD.error"));
                        saveErrors(request, aes);
                    }
                }
                List lFind = 
                    LecturesMngr.getLecturesManual(user, lForm.getCuenta());
                for (Iterator i = lFind.iterator(); i.hasNext(); ) {
                    LecturesVO voTmp = 
                        (LecturesVO)DataObject.buildFromDO((LecturesDO)i.next(), 
                                                           new LecturesVO());
                    voTmp.setTipoConsumo(LecturesMngr.calculaTipoConsumo(voTmp.getAccId(), 
                                                                         voTmp.getLectLecture()));
                    lTmp.add(voTmp);
                }

            }
            pager.setPager(lTmp);
            pager.setPageSize(lTmp.size() + 1);
            lForm.reset(mapping, request);

            request.setAttribute("finalizado", "");

        }
        if ("deleteLectures".equals(forma.getAxn())) {
            try {
                Connection con = null;
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                try {
                    deleteMany(buildRowsForDelete(lForm, request), con);
                    con.commit();
                } catch (Exception e) {
                    log.debug(e.getMessage());
                    con.rollback();
                } finally {
                    if (con != null)
                        con.close();
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.reset(mapping, request);
            List lFind = LecturesMngr.getLecturesManual2(user);
            for (Iterator i = lFind.iterator(); i.hasNext(); ) {
                LecturesVO voTmp = 
                    (LecturesVO)DataObject.buildFromDO((LecturesDO)i.next(), 
                                                       new LecturesVO());
                voTmp.setTipoConsumo(LecturesMngr.calculaTipoConsumo(voTmp.getAccId(), 
                                                                     voTmp.getLectLecture()));

                lTmp.add(voTmp);
            }

            pager.setPager(lTmp);
            pager.setPageSize(lTmp.size() + 1);
            lForm.reset(mapping, request);

            request.setAttribute("finalizado", "");
        }
        if ("findLecturesManual".equals(forma.getAxn())) {
            List lFind = LecturesMngr.getLecturesManual2(user);

            for (Iterator i = lFind.iterator(); i.hasNext(); ) {
                LecturesVO voTmp = 
                    (LecturesVO)DataObject.buildFromDO((LecturesDO)i.next(), 
                                                       new LecturesVO());
                voTmp.setTipoConsumo(LecturesMngr.calculaTipoConsumo(voTmp.getAccId(), 
                                                                     voTmp.getLectLecture()));

                lTmp.add(voTmp);
            }

            pager.setPager(lTmp);
            pager.setPageSize(lTmp.size() + 1);
            lForm.reset(mapping, request);


            request.setAttribute("finalizado", "");
        }
        if ("limpiar".equals(forma.getAxn())) {
            pager.setPager(null);
            pager.setPageSize(1);
            lForm.reset(mapping, request);

            request.setAttribute("finalizado", "");
        }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = LecturesDAO.insert((LecturesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**
     * Borra uno o mas registros del grid de la pantalla Registro Manual de Lecturas
     *
     *@param forma contiene los atributos necesarios para obtener los datos a borrar
     * @param doList es la lista de LecturesDO a ser borrados de el grid
     * @return Regresa una lista de LecturesDO 
     */
    protected List deleteLectures(LecturesForm forma, List doList) {

        List lTmp = forma.getRegsLectManual();
        for (Iterator iterator = doList.iterator(); iterator.hasNext(); ) {
            long cuenta = Long.parseLong(iterator.next().toString());
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                LecturesDO doTmp = (LecturesDO)i.next();
                if (doTmp.getAccId() == cuenta) {
                    i.remove();
                }
            }
        }
        return lTmp;
    }

    protected int deleteMany(List doList, Connection conGlobal) {

        int iRet = 0;
        try {
            iRet = LecturesDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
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
        LecturesForm forma = (LecturesForm)form;
        LecturesDO doRow = new LecturesVO();
        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLectCaptType(Constants.REGISTRADA_MANUAL);
        doRow.setLectStatus(Constants.POR_VALIDAR);
        doRow.setLastUpdateUser(user.getUserId());
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setLastUpdateDateTime(dNow);
        doRow.setCreatedDatetime(dNow);
        if ((sTmp = forma.getLecturista()) != null && sTmp.length() != 0)
            doRow.setRdrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLectura()) != null && sTmp.length() != 0)
            doRow.setLectLecture(Double.parseDouble(sTmp));
        else
            doRow.setLectLecture(0);
        if ((sTmp = forma.getFecha()) != null && sTmp.length() != 0) {

            try {
                doRow.setLectDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        }

        if /*&& !sTmp.equals("-1") && doRow.getLectLecture() == 0*/((sTmp = 
                                                                     forma.getAnomalia()) != 
                                                                    null && 
                                                                    sTmp.length() != 
                                                                    0) {
            if (sTmp.equals("-1")) {
                doRow.setAnmId(Constants.NORMAL_ANM_ID);
            } else {
                if (doRow.getLectLecture() == 0)
                    doRow.setAnmId(Long.parseLong(sTmp));
            }
            /*try {
                if (doRow.getAnmId() == Constants.SIN_MEDIDOR_ANM_ID)
                    if (LecturesMngr.validaCuentaMedidor(doRow.getAccId()))
                        doRow.setAnmId(Constants.DIRECTO_ANM_ID);

                if (doRow.getAnmId() == Constants.DIRECTO_ANM_ID)
                    if (!LecturesMngr.validaCuentaMedidor(doRow.getAccId()))
                        doRow.setAnmId(Constants.SIN_MEDIDOR_ANM_ID);

                long anomaliaMedidor = 
                    LecturesMngr.verificaMedidorOTM(doRow.getAccId());
                if (anomaliaMedidor > 0)
                    doRow.setAnmId(anomaliaMedidor);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }*/

        } /* else
            doRow.setAnmId(0);*/
        if ((sTmp = forma.getAnomaliaInfo1()) != null && !sTmp.equals("-1"))
            doRow.setAnmInfo1(Long.parseLong(sTmp));
        //doRow.setAnmInfo2(Constants.SIN_ANOMALIA_ANM_INFO_ID);
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0)
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0)
            doRow.setSubId(Long.parseLong(sTmp));

        HashMap hmTmp = 
            LecturesMngr.getCurrentPeriod(doRow.getLectDate(), doRow.getSubId(), doRow.getSecId());
        doRow.setComercialCal((String)hmTmp.get(Long.toString(doRow.getSecId())));
        return doRow;


    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            LecturesDO doFilter = new LecturesDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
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
            if (sesion.getAttribute("lecturistasName") == null) {
                List lTmp = new ArrayList();
                for (Iterator iterator = 
                     LecturesMngr.getLecturistasName().iterator(); 
                     iterator.hasNext(); ) {
                    HashMap hmTmp = (HashMap)iterator.next();
                    String key = 
                        Long.toString(((Double)hmTmp.get("RDR_ID")).longValue());
                    ComboBean cbTmp = 
                        new ComboBean(key, (String)hmTmp.get("NAME"));
                    lTmp.add(cbTmp);
                }
                sesion.setAttribute("lecturistasName", (Object)lTmp);
            }
            if (sesion.getAttribute("subsistemaLM") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaLM", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresLM") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresLM", (Object)lTmp);
            }
            if (sesion.getAttribute("anomaliasInfo") == null) {
                List lTmp = LecturesMngr.getAnomaliasInfoCombo();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("anomaliasInfo", (Object)lTmp);
            }
            if (sesion.getAttribute("anomalias") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmId(0);
                List lTmp = CatAnomaliasDAO.select((CatAnomaliasDO)null, doOrder, null);
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setAnmId(-1);
                doTmp.setAnmDescription("");
                lTmp.add(0,doTmp);
                sesion.setAttribute("anomalias", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    private static Date getDateForm(FormBase form){
        LecturesForm forma = (LecturesForm)form;
        String sTmp;
        Date dRet = null;
        if ((sTmp = forma.getFecha()) != null && sTmp.length() != 0) {

            try {
                dRet = Constants.DATE_FORMAT.parse(sTmp);
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        }
        return dRet;
    }
}
