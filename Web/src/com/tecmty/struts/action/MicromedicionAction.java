package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.CatObservacionPredDO;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatResultsDO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.CatTrabajoDO;
import com.tecmty.db.bean.ConditioningsDO;
import com.tecmty.db.bean.DepartamentosDO;
import com.tecmty.db.bean.MetersDO;
import com.tecmty.db.bean.MetersVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.db.dao.CatObservacionPredDAO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatResultsDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.CatTrabajoDAO;
import com.tecmty.db.dao.ConditioningsDAO;
import com.tecmty.db.dao.DepartamentosDAO;
import com.tecmty.db.dao.MetersDAO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.MicromedicionForm;
import com.tecmty.struts.util.ForwardParameters;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Calendar;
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
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class MicromedicionAction extends ActionBase {
    private static Log log = LogFactory.getLog(MicromedicionAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * altaMasiva       : Cambia del estado Preorden a Por Imprimir las OTM´s que hallan sido seleccionadas
     * self.insert : Abre la página Alta de Micromedicion
     * findAccount : Pone en pantalla la informacion de un cliente segun el no. de cuenta 
     * self.view: Abre la página de resultado de micromedicion como modo de consulta
     * self.edit: Abre la página de resultado de micromedicion como modo de edición
     * self.update: Actualiza la orden de micromedicion generada
     * findEmpleado: Busca el empleado solicitado por el usuario
     * findNotm: Busca la Notm solicitada por el usuario
     * takeMeter: Abre la página de medidores 
     * guardaForma: Guarda los datos de la forma en sesion
     * printOTM: Imprime ordenes de micromedición
     * regresaimprimir: Regresa a la pantalla principal después de la impresión de la NOTM en el detalle
     * self.viewAclaraciones: Regresa a la pantalla de Aclaraciones
     * insertMicro: Inserta un registro en la tabla de micromedición
     * cancelar: Regresa a la pantalla principal.
     *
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
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        Connection con = null;
        FormBase forma = (FormBase)form;
        MicromedicionForm fMicro = (MicromedicionForm)forma;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        ActionErrors aes = getErrors(request);

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn() == null) {
            LimpiarPantalla(forma);
        }
        if ("printOTM".equals(forma.getAxn())) {
            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                //String pTmp = MicromedicionMngr.getReportsPath(con);
                String sTmp = 
                    MicromedicionMngr.printOTM(buildRowsForPrint(fMicro), user, 
                                               con);
                con.commit();

                ReportCaller rc = new ReportCaller("REP17_MICRO.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                request.setAttribute(FORWARD_RET,
                                     rc.runReport(Long.parseLong(sTmp)));
                sRet = null;
            } catch (SCAException ex) {
                log.error(ex);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }

        if ("altaMasiva".equals(forma.getAxn())) { //FIXME aqui hay que agregar lo de history
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);

                updateMasivas(MicromedicionMngr.buildRowForUpdateStatusMasivas(forma), 
                              request, con);
                con.commit();
            } catch (SQLException e) {
                try {
                    con.rollback();
                    log.error("ERRROR " + e.getMessage());
                    aes.add("micromedicion.micromedicionerror", 
                            new ActionMessage("micromedicion.micromedicionerror"));
                    saveErrors(request, aes);
                    request.setAttribute("micromedicion.micromedicionerror", 
                                         "OK");
                } catch (SQLException e1) {
                    throw new SCAException(e1);
                }
                //throw new SCAException(e);
                log.error(e.getMessage());
            }
            //forma.reset(mapping, request);
            List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            sRet = "insertRow";
        }
        if ("automaticFind".equals(forma.getAxn())) {
            request.setAttribute("automaticFind","automaticFind");
            sRet = "insertRow";
        }
        if ("regresaimprimir".equals(forma.getAxn())) {
            String sTmp = ((MicromedicionForm)forma).getMicId4e();
            sTmp = sTmp.substring(8, sTmp.length() - 1);
            MicromedicionVO doFilter = new MicromedicionVO();
            doFilter.setMicId(Long.parseLong(sTmp));
            doFilter.setRznId(-1);
            doFilter.setMicConditioning(-1);
            List regs = find(doFilter, null);
            pager.setPager(regs);
            if (regs.size() > 0)
                pager.setPageSize(regs.size());
            else
                pager.setPageSize(1);
            forma.reset(mapping, request);
        }
        if ("findAccount".equals(forma.getAxn())) {
            try {
                DataObject doTmp = 
                    findCuenta(MicromedicionMngr.buildFilterForFindCuenta(forma));
                request.setAttribute("busquedaAccount", doTmp);
            } catch (SCAException e) {
                log.error("Error al hacer la busqueda de cuentas");
            }
            //((MicromedicionForm)forma).setAnomaly4e(null);
            //((MicromedicionForm)forma).setTrabajo4e(null);
            sRet = "insertRow";
        }
        if ("self.viewAclaraciones".equals(forma.getAxn())) {
            request.setAttribute("regresaAclaraciones", "OK");
            forma.setAxn("self.view");
        }
        if ("self.view".equals(forma.getAxn())) {
            String sId = ((MicromedicionForm)forma).getMicId4e();
            MicromedicionVO voTmp = MicromedicionMngr.getMicromedicion(sId);
            ((MicromedicionForm)forma).setAccId4e(String.valueOf(voTmp.getAccId()));
            request.setAttribute("micromedicionview", voTmp);
            HttpSession sesion = request.getSession();

            long ctId = voTmp.getCtId();
            long cmptId = voTmp.getCmptId();
            long cmpt2Id = voTmp.getCmpt2Id();
            
            if (ctId > 0 && cmptId > 0 && cmpt2Id > 0) {
               try {
                   List lRes = MicromedicionMngr.getComplaints2Type(ctId, cmptId, cmpt2Id);
                   if (!lRes.isEmpty()) {
                       HashMap hsmpRes = (HashMap) lRes.get(0);
                       request.setAttribute("flagConversiones", new Boolean(true));
                       request.setAttribute("conversion", hsmpRes.get("CMPT2_DESCRIPTION"));
                   }
               } catch (Exception ex) {
                   ex.printStackTrace();
               }
            }

            //((MicromedicionForm)forma).setOtro4e("0");
            if ("0".equals(((MicromedicionForm)forma).getCheckotro4e())) {
                ((MicromedicionForm)forma).setNomina4e("");
                ((MicromedicionForm)forma).setOtro4e("0");
            }
            ((MicromedicionForm)forma).setCondicionamiento4e("0");
            ((MicromedicionForm)forma).setConversionEquipo("0");
            sesion.setAttribute("checkboxcondicionamiento4e", "0");
            sesion.setAttribute("checkboxconvercionequipo", "0");
            sesion.setAttribute("empleadoview", "");
            do2form4edit(voTmp, forma);
            if (!"".equals(((MicromedicionForm)forma).getFechaInstalacion4e()))
                request.setAttribute("micromedicion.editaInstalacion", "1");
            else
                request.setAttribute("micromedicion.editaInstalacion", "0");

            ((MicromedicionForm)forma).setMicId4e(voTmp.getPk().toString());
            sRet = "editRow";
        }
        if ("self.edit".equals(forma.getAxn())) {
            HttpSession sesion = request.getSession();
            if (!"iniciaflujo.micromedicion".equals(sesion.getAttribute("flujo.micromedicion")))
                sesion.setAttribute("flujo.micromedicion", 
                                    "iniciaflujo.micromedicion");
            String sId = ((MicromedicionForm)forma).getMicId4e();
            MetersVO metersVOTmp = new MetersVO();
            MicromedicionForm mForma = (MicromedicionForm)form;
            if (mForma.getNomina4e() == null || 
                "".equals(mForma.getNomina4e())) {
                mForma.setCheckotro4e("0");
                mForma.setOtro4e("0");
            } else {
                mForma.setCheckotro4e("1");
                mForma.setOtro4e("1");
                try {
                    String sNomina = ((MicromedicionForm)forma).getNomina4e();
                    request.setAttribute("empleadoview", 
                                         (MicromedicionMngr.getNameUser(sNomina)));
                    sesion.setAttribute("empleadoview", 
                                        (MicromedicionMngr.getNameUser(sNomina)));
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
            mForma.setCheckcondicionamiento4e("0"); //por default desahabilita el checkbox
            mForma.setCheckConversionEquipo("0");
            if (sId.indexOf("{") == -1)
                sId = "{MIC_ID=" + sId + "}";
            MicromedicionVO voTmp = MicromedicionMngr.getMicromedicion(sId);
            if (voTmp != null) {
                metersVOTmp.setMbrDescription(voTmp.getAccMbrDescription());
                metersVOTmp.setMetId(voTmp.getAccMetId());
                metersVOTmp.setDmtDescription(voTmp.getAccDmt());
                metersVOTmp.setMtsDescription(voTmp.getAccMtsDescription());
                metersVOTmp.setOutMtypDescription(voTmp.getAccMtypDescription());
                metersVOTmp.setJobFlag(voTmp.getJobFlag());
                mForma.setEstatusRet4e(Long.toString(voTmp.getAccMtsId()));
                mForma.setDiametroRet4e(Long.toString(voTmp.getAccDmtId()));
                mForma.setMedidorRet4e(voTmp.getAccMetId());
                mForma.setMarcaRet4e(Long.toString(voTmp.getAccMbrId()));
                mForma.setTipoRet4e(Long.toString(voTmp.getAccMtypId()));
                //En caso de que la orden este terminada, se mostrara los datos 
                //del medidor retirado y del medidor instalado
                if(voTmp.getStatus().equals( Constants.TERMINADA )){
                    mForma.setLecturaRet4e( String.valueOf(voTmp.getLectureMeterOut()) );
                    mForma.setLecturaIns4e( String.valueOf(voTmp.getLectureMeterIns()) );
                    metersVOTmp.setMetIdIns( voTmp.getMeterIns() );
                    metersVOTmp.setMbrDescriptionIns( voTmp.getInsMbrDescription() );
                    metersVOTmp.setDmtDescriptionIns( voTmp.getDmtDescriptionInsDet() );
                    metersVOTmp.setInsMtypDescription( voTmp.getInsMtypDescription() );
                    metersVOTmp.setMtsDescriptionIns( voTmp.getMtsDescriptionIns() );
                    mForma.setEstatusInsCombo4e(Long.toString(voTmp.getMtsIdInst()));
                }
            }
            
            // Llenar combo de equipos       
            try {
                List lRes = MicromedicionMngr.getComplaints2Type();
                List lCombos = new ArrayList();
                
                for (int i = 0; i < lRes.size(); i++ ) {
                    HashMap hsCombo = (HashMap) lRes.get(i);
                    lCombos.add(new ComboBean(
                        new Integer(((Double) hsCombo.get("CMPT2_ID")).intValue()).toString(), 
                        (String) hsCombo.get("CMPT2_DESCRIPTION"))
                    );
                }
                request.setAttribute("cmpt2Combo", (Object) lCombos);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            // Fin llenado de compo de equipos
           
           long ctId = voTmp.getCtId();
           long cmptId = voTmp.getCmptId();
           long cmpt2Id = voTmp.getCmpt2Id();
           
           if (ctId > 0 && cmptId > 0 && cmpt2Id > 0) {
                request.setAttribute("flagConversiones", new Boolean(true));
                
                mForma.setEquipoConversion(Integer.toString((int)cmpt2Id));
                mForma.setCheckConversionEquipo("1");
                mForma.setConversionEquipo("1");
                
                sesion.setAttribute("checkboxconvercionequipo",
                        mForma.getCheckConversionEquipo());
            } else {
                try {
                    List lRes = MicromedicionMngr.getNoOtms(new Long(mForma.getAccId()).longValue());
                                    HashMap hmRes = (HashMap) lRes.get(0);
                                    
                     long noOtms = ((Double) hmRes.get("NO_OTMS")).longValue();
                     if (noOtms == 0) {
                         request.setAttribute("flagConversiones", new Boolean(true));
                     }
                } catch (Exception ex) {
                     ex.printStackTrace();
                }
            }
            
            request.setAttribute("viewEdit","OK");
            request.setAttribute("metersview", metersVOTmp);
            request.setAttribute("micromedicionview", voTmp);

            sesion.setAttribute("metersview", metersVOTmp);
            sesion.setAttribute("checkboxotro4e", 
                                ((MicromedicionForm)forma).getCheckotro4e());
            sesion.setAttribute("checkboxcondicionamieto4e", 
                                ((MicromedicionForm)forma).getCheckcondicionamiento4e());
            sesion.setAttribute("checkboxconvercionequipo", 
                                ((MicromedicionForm)forma).getCheckConversionEquipo());
            do2form4edit((DataObject)request.getAttribute("micromedicionview"), 
                         forma);
            
            
            if (!"".equals(((MicromedicionForm)forma).getFechaInstalacion4e()))
                request.setAttribute("micromedicion.editaInstalacion", "1");
            else
                request.setAttribute("micromedicion.editaInstalacion", "0");
            sRet = "editRow";
        }
        if ("findEmpleado".equals(forma.getAxn())) {

            String sId = ((MicromedicionForm)forma).getMicId4e();
            String sNomina = ((MicromedicionForm)forma).getNomina4e();
            String borraMed = ((MicromedicionForm)forma).getBandBorraIns();

            if (sId.indexOf("{") != -1) {
                request.setAttribute("micromedicionview", 
                                     MicromedicionMngr.getMicromedicion(sId));
            } else {
                String sTmp = "{MIC_ID=" + sId + "}";
                request.setAttribute("micromedicionview", 
                                     MicromedicionMngr.getMicromedicion(sTmp));
            }
            HttpSession sesion = request.getSession();
            try {
                request.setAttribute("empleadoview", 
                                     (MicromedicionMngr.getNameUser(sNomina)));
                sesion.setAttribute("empleadoview", 
                                    (MicromedicionMngr.getNameUser(sNomina)));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            MetersVO metersVOTmp = new MetersVO();
            if ((MetersVO)sesion.getAttribute("metersview") != null)
                metersVOTmp = (MetersVO)sesion.getAttribute("metersview");
            /////intentamos limpiar del VO obtenido lo relacionado con el medidor a instalar
            if (borraMed.equals("0")) {
                metersVOTmp.setMetIdIns("");
                metersVOTmp.setDmtDescriptionIns("");
                metersVOTmp.setDmtIdIns(0);
                metersVOTmp.setInsMtypDescription("");
                metersVOTmp.setMbrDescriptionIns("");
                metersVOTmp.setMtypIdIns(0);
                metersVOTmp.setMtsDescriptionIns("");
            }
            /////
            request.setAttribute("metersview", metersVOTmp);
            MicromedicionVO voTmp = new MicromedicionVO();
            try {
                voTmp.setFontanero(MicromedicionMngr.getNameUser(sNomina));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sesion.setAttribute("sesion.empleado.forma", voTmp);
            sesion.setAttribute("checkboxotro4e", 
                                ((MicromedicionForm)forma).getCheckotro4e());
            sesion.setAttribute("checkboxconvercionequipo", 
                                ((MicromedicionForm)forma).getCheckConversionEquipo());
            sesion.setAttribute("checkboxcondicionamiento4e", 
                                ((MicromedicionForm)forma).getCheckcondicionamiento4e());
            if (!"".equals(((MicromedicionForm)forma).getFechaInstalacion4e()))
                request.setAttribute("micromedicion.editaInstalacion", "1");
            else
                request.setAttribute("micromedicion.editaInstalacion", "0");
            forma.setAxn("self.edit");
            sRet = "editRow";
        }
        if ("self.update".equals(forma.getAxn())) {
            HttpSession sesion = request.getSession();
            MicromedicionDO doFilter = 
                (MicromedicionDO)buildFilterForUpdate(forma, request);
            MetersVO metTmp = new MetersVO();
            long band2 = 
                0; //bandera que valida si vamos a realizar el cargo del medidor
            MicromedicionDO doFilter2 = 
                (MicromedicionDO)buildFilterForUpdate(forma, request);
            MicromedicionDO doTmp2 = 
                MicromedicionMngr.getMicromedicion(doFilter2);
            List lCargos = new ArrayList();
            List lRet = new ArrayList();
            ServiciosVO doRow = new ServiciosVO();
            try {
                lCargos = 
                        MicromedicionMngr.getHistorialMedidor(doTmp2.getAccId());
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            long anomalia = doTmp2.getAnomaly();
            long trabajo = Long.parseLong( (((MicromedicionForm)forma).getTrabajo4e2()).split("_")[0] );
            Date dNow = new Date();
            String periodo = null;
            periodo = Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
            String sId = ((MicromedicionForm)forma).getMicId4e();
            if (sId.indexOf("{") == -1)
                sId = "{MIC_ID=" + sId + "}";
            MicromedicionVO voTmp = MicromedicionMngr.getMicromedicion(sId);
            long mtypId = 0;
            long conId = 0;
            
            try {
                MicromedicionForm mForma = ((MicromedicionForm)forma);
                List lRes = MicromedicionMngr.getNoOtms(new Long(mForma.getAccId()).longValue());
                HashMap hmRes = (HashMap) lRes.get(0);
                    
                long noOtms = ((Double) hmRes.get("NO_OTMS")).longValue();
                    
                if (noOtms == 0) {
                    request.setAttribute("flagConversiones", new Boolean(true));
                        
                    lRes = MicromedicionMngr.getComplaints2Type();
                    List lCombos = new ArrayList();
                    for (int i = 0; i < lRes.size(); i++ ) {
                        HashMap hsCombo = (HashMap) lRes.get(i);
                        lCombos.add(new ComboBean(
                            new Integer(((Double) hsCombo.get("CMPT2_ID")).intValue()).toString(), 
                            (String) hsCombo.get("CMPT2_DESCRIPTION"))
                        );
                    }
                    request.setAttribute("cmpt2Combo", (Object) lCombos);
                    /*
                    long ctId = voTmp.getCtId();
                    long cmptId = voTmp.getCmptId();   
                    long cmpt2Id = voTmp.getCmpt2Id();
                    
                    if (ctId > 0 && cmptId > 0 && cmpt2Id > 0) {
                        mForma.setConversionEquipo("1");
                        mForma.setEquipoConversion(Integer.toString((int)cmpt2Id));
                    } else {
                        mForma.setConversionEquipo("0");
                    }*/
                } 
                    
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            
            if (voTmp.getAccMtypDescription() != null) {
                try {
                    mtypId = 
                            MicromedicionMngr.getMtypId(voTmp.getAccMtypDescription());
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                try {
                    conId = 
                            MicromedicionMngr.getConId(voTmp.getAccDmtId(), mtypId);
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
            long band = 
                0; //bandera que verifica si un empleado existe dentro de la nomina o verifica el cargo del medidor, con una que se presente ya no se guarda
            //y manda sus respetivos mensajes
            if /*&& conId>0*/ /*&& valConcepto==0*/ /*|| trabajo == Constants.JOBID_INSTALA_MED&& lCargos!=null*/ /*&& conId>0*/ /*&& valConcepto==0 */(anomalia == 
                                                                                                                                                                                     Constants.ANOMALIA_BAJA_POR_EXTRAVIO_CAT_ANOMALIES && 
                                                                                                                                                                                     trabajo == 
                                                                                                                                                                                     Constants.JOBID_CAMBIO_MED && 
                                                                                                                                                                                     lCargos != 
                                                                                                                                                                                     null) {
                List lTmp = null;
                if (conId > 
                    0) { //VERIFICAMOS QUE SE HAYA TRAIDO UN CONCEPTO DE CAT_METER_PRICE
                    try {
                        lTmp = 
ServiciosMngr.getConcepto(conId, MovementsDAO.getRanId(Constants.UNICO), 
                          doTmp2.getAccId());
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }
                    if (lTmp != null) {
                        for (Iterator i = lTmp.iterator(); i.hasNext(); )
                            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
                    }
                } else {
                    band = 1;
                    request.setAttribute("micromedicion.medidorconceptos", 
                                         Constants.OTM_CARGO_MEDIDOR);
                    //aes.add("micromedicion.medidorerror", new ActionMessage("micromedicion.cargomedidorerror"));
                    //saveErrors(request,aes);
                    //request.setAttribute("micromedicion.medidorerror","OK");
                    ////////
                    sId = ((MicromedicionForm)forma).getMicId4e();
                    if (sId.indexOf("{") != -1) {
                        request.setAttribute("micromedicionview", 
                                             MicromedicionMngr.getMicromedicion(sId));
                    } else {
                        String sTmp = "{MIC_ID=" + sId + "}";
                        request.setAttribute("micromedicionview", 
                                             MicromedicionMngr.getMicromedicion(sTmp));
                    }
                    MetersVO metersVOTmp = new MetersVO();
                    sesion = request.getSession();
                    if ((MetersVO)sesion.getAttribute("metersview") != null)
                        metersVOTmp = 
                                (MetersVO)sesion.getAttribute("metersview");
                    request.setAttribute("metersview", metersVOTmp);
                    sesion.setAttribute("checkboxotro4e", 
                                        ((MicromedicionForm)forma).getCheckotro4e());
                    sesion.setAttribute("checkboxcondicionamiento4e", 
                                        ((MicromedicionForm)forma).getCheckcondicionamiento4e());
                    sesion.setAttribute("checkboxconvercionequipo", 
                                        ((MicromedicionForm)forma).getCheckConversionEquipo());
                    forma.setAxn("self.edit");
                    sRet = "editRow";

                    ///////
                }
                if (lRet.size() > 
                    0) { //VERIFICAMOS QUE ESE CONCEPTO EXISTA EN CAT_CONCEPT_PRICE
                    band2 = 1;
                } else {


                    band2 = 0;
                    if (conId > 0) {
                        band = 1;
                        request.setAttribute("micromedicion.medidorconceptos", 
                                             Constants.OTM_CARGO_MEDIDOR);
                        //request.setAttribute("micromedicion.medidorconceptos2","El medidor no se encuentra en la tabla CAT_CONCEPT_PRICE, no se le generara cargo, favor de acudir con el administrador del sistema");
                        // aes.add("micromedicion.medidorerror", new ActionMessage("micromedicion.cargomedidorerror"));
                        // saveErrors(request,aes);
                        // request.setAttribute("micromedicion.medidorerror","OK");
                        /////
                        sId = ((MicromedicionForm)forma).getMicId4e();
                        if (sId.indexOf("{") != -1) {
                            request.setAttribute("micromedicionview", 
                                                 MicromedicionMngr.getMicromedicion(sId));
                        } else {
                            String sTmp = "{MIC_ID=" + sId + "}";
                            request.setAttribute("micromedicionview", 
                                                 MicromedicionMngr.getMicromedicion(sTmp));
                        }
                        MetersVO metersVOTmp = new MetersVO();
                        sesion = request.getSession();
                        if ((MetersVO)sesion.getAttribute("metersview") != 
                            null)
                            metersVOTmp = 
                                    (MetersVO)sesion.getAttribute("metersview");
                        request.setAttribute("metersview", metersVOTmp);
                        sesion.setAttribute("checkboxotro4e", 
                                            ((MicromedicionForm)forma).getCheckotro4e());
                        sesion.setAttribute("checkboxcondicionamiento4e", 
                                            ((MicromedicionForm)forma).getCheckcondicionamiento4e());
                        sesion.setAttribute("checkboxconvercionequipo", 
                                            ((MicromedicionForm)forma).getCheckConversionEquipo());
                        forma.setAxn("self.edit");
                        sRet = "editRow";
                    }
                    /////
                }
            }
            /* else{
				       band2=0;
				        request.setAttribute("micromedicion.medidorconceptos2","El medidor no se encuentra en la tabla CAT_CONCEPT_PRICE, no se le generara cargo, favor de acudir con el administrador del sistema");
				    }*/


            String otro4e = 
                ((MicromedicionForm)forma).getCheckotro4e(); //((MicromedicionForm)forma).getOtro4e();


            if ("1".equals(otro4e)) {
                sId = ((MicromedicionForm)forma).getMicId4e();
                String sNomina = ((MicromedicionForm)forma).getNomina4e();
                if (sId.indexOf("{") != -1) {
                    request.setAttribute("micromedicionview", 
                                         MicromedicionMngr.getMicromedicion(sId));
                } else {
                    String sTmp = "{MIC_ID=" + sId + "}";
                    request.setAttribute("micromedicionview", 
                                         MicromedicionMngr.getMicromedicion(sTmp));
                }

                sNomina = ((MicromedicionForm)forma).getNomina4e();
                try {
                    String sEmpleado = 
                        (MicromedicionMngr.getNameUser(sNomina));
                    if (sEmpleado == null) {
                        request.setAttribute("Micromedicion.empleadoinexistente", 
                                             Constants.MICRO_EMPLEADO_INEXISTENTE);
                        sesion.setAttribute("empleadoview", "");
                        band = 1;
                    }
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                MetersVO metersVOTmp = new MetersVO();
                if ((MetersVO)sesion.getAttribute("metersview") != null)
                    metersVOTmp = (MetersVO)sesion.getAttribute("metersview");
                request.setAttribute("metersview", metersVOTmp);
                voTmp = new MicromedicionVO();
                try {
                    voTmp.setFontanero(MicromedicionMngr.getNameUser(sNomina));
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                sesion.setAttribute("sesion.empleado.forma", voTmp);
                sesion.setAttribute("checkboxotro4e", 
                                    ((MicromedicionForm)forma).getCheckotro4e());
                sesion.setAttribute("checkboxcondicionamiento4e", 
                                    ((MicromedicionForm)forma).getCheckcondicionamiento4e());
                sesion.setAttribute("checkboxconvercionequipo", 
                                    ((MicromedicionForm)forma).getCheckConversionEquipo());
                forma.setAxn("self.edit");
                sRet = "editRow";
            } else
                ((MicromedicionForm)forma).setNomina4e("");
            if (band == 
                0) { //bandera que valida que si se eligio un empleado como fontanero exista
                long band3 = 
                    0; //bandera que valida si el medidor a instalarse esta asignado a otra cuenta
                if ((MetersVO)sesion.getAttribute("metersview") != null) {
                    long mbrId = 0;
                    metTmp = (MetersVO)sesion.getAttribute("metersview");
                    try {
                        if (metTmp.getMetIdIns() != null) {
                            mbrId = 
                                    MicromedicionMngr.getMbrId(metTmp.getMbrDescriptionIns());
                            long accId = 
                                MicromedicionMngr.getValidaMedidor(metTmp.getMetIdIns(), 
                                                                   (mbrId));
                            long validaAccId = doTmp2.getAccId();
                            if (accId != 0 && (accId != validaAccId)) {
                                request.setAttribute("micromedicion.medidorasignado", 
                                                     Long.toString(MicromedicionMngr.getValidaMedidor(metTmp.getMetIdIns(), 
                                                                                                      (mbrId))));
                                band3 = 1;
                            }
                        }
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }
                }
                if (band3 == 
                    0) { //el medidor a instalarse no esta asignado a ninguna cuenta, lo insertamos
                    if (band2 == 
                        1) { //se cumplieron las condiciones, insertamos el cargo de medidor y actualizamos los datos
                        con = null;
                        try {
                            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                            con.setAutoCommit(false);
                            doRow = (ServiciosVO)lRet.get(0);
                            int iRet = 0;
                            if ("iniciaflujo.micromedicion".equals(sesion.getAttribute("flujo.micromedicion"))) {
                                iRet = 
MicromedicionMngr.InsertMov(doRow, doTmp2, user, con);
                                //if(iRet == 1){

                                updateMicro(buildRowForUpdate(forma, request), 
                                            doFilter, con);

                                /* forma.setAxn("self.edit");
							        MicromedicionDO doTmp = MicromedicionMngr.getMicromedicion(doFilter);
							        do2form4edit(doTmp, forma);
							        request.setAttribute("micromedicionview", doTmp);
							        sRet = "editRow";*/

                                //}
                                con.commit();
                                sesion.setAttribute("flujo.micromedicion", 
                                                    "terminaflujo.micromedicion");
                                request.setAttribute("Micromedicion.CargoMedidor", 
                                                     Long.toString(doTmp2.getAccId()));
                                request.setAttribute("micromedicion.notmcapturada", 
                                                     Constants.MICRO_CAPTURA_CORRECTA);
                                sId = ((MicromedicionForm)forma).getMicId4e();
                                if (sId.indexOf("{") != -1) {
                                    request.setAttribute("micromedicionview", 
                                                         MicromedicionMngr.getMicromedicion(sId));
                                } else {
                                    String sTmp = "{MIC_ID=" + sId + "}";
                                    request.setAttribute("micromedicionview", 
                                                         MicromedicionMngr.getMicromedicion(sTmp));
                                }
                                MetersVO metersVOTmp = new MetersVO();
                                sesion = request.getSession();
                                if ((MetersVO)sesion.getAttribute("metersview") != 
                                    null)
                                    metersVOTmp = 
                                            (MetersVO)sesion.getAttribute("metersview");
                                request.setAttribute("metersview", 
                                                     metersVOTmp);
                                sesion.setAttribute("checkboxotro4e", 
                                                    ((MicromedicionForm)forma).getCheckotro4e());
                                sesion.setAttribute("checkboxcondicionamiento4e", 
                                                    ((MicromedicionForm)forma).getCheckcondicionamiento4e());
                                sesion.setAttribute("checkboxconvercionequipo", 
                                                    ((MicromedicionForm)forma).getCheckConversionEquipo());
                                forma.setAxn("self.edit");
                                sRet = "editRow";
                            } else {
                                // sRet="find"; 
                                String sTmp = 
                                    ((MicromedicionForm)forma).getMicId4e();
                                MicromedicionVO doFilter3 = 
                                    new MicromedicionVO();
                                doFilter3.setMicId(Long.parseLong(sTmp));
                                doFilter3.setRznId(-1);
                                doFilter3.setMicConditioning(-1);
                                List regs = find(doFilter3, null);
                                pager.setPager(regs);
                                if (regs.size() > 0)
                                    pager.setPageSize(regs.size());
                                else
                                    pager.setPageSize(1);
                                forma.reset(mapping, request);
                                sRet = "success";
                            }

                        } catch (SQLException e) {
                            log.error("ERRROR " + e.getMessage());
                            aes.add("micromedicion.micromedicionerror", 
                                    new ActionMessage("micromedicion.micromedicionerror"));
                            saveErrors(request, aes);
                            request.setAttribute("micromedicion.micromedicionerror", 
                                                 "OK");
                            //
                            sId = ((MicromedicionForm)forma).getMicId4e();
                            if (sId.indexOf("{") != -1) {
                                request.setAttribute("micromedicionview", 
                                                     MicromedicionMngr.getMicromedicion(sId));
                            } else {
                                String sTmp = "{MIC_ID=" + sId + "}";
                                request.setAttribute("micromedicionview", 
                                                     MicromedicionMngr.getMicromedicion(sTmp));
                            }
                            MetersVO metersVOTmp = new MetersVO();
                            sesion = request.getSession();
                            if ((MetersVO)sesion.getAttribute("metersview") != 
                                null)
                                metersVOTmp = 
                                        (MetersVO)sesion.getAttribute("metersview");
                            request.setAttribute("metersview", metersVOTmp);
                            sesion.setAttribute("checkboxotro4e", 
                                                ((MicromedicionForm)forma).getCheckotro4e());
                            sesion.setAttribute("checkboxcondicionamiento4e", 
                                                ((MicromedicionForm)forma).getCheckcondicionamiento4e());
                            sesion.setAttribute("checkboxconvercionequipo", 
                                                ((MicromedicionForm)forma).getCheckConversionEquipo());
                            forma.setAxn("self.edit");
                            sRet = "editRow";
                            //
                            try {
                                con.rollback();
                            } catch (SQLException e1) {
                                log.error(e1.getMessage()); //throw new SCAException(e1);
                            }
                            log.error(e.getMessage()); //throw new SCAException(e); //aqui mando exepcion cargo medidor y conditionings
                        } finally {
                            con = null;
                        }

                    } else { //si no, unicamente actualizamos los datos
                        if ("iniciaflujo.micromedicion".equals(sesion.getAttribute("flujo.micromedicion"))) {

                            con = null;
                            try {
                                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                con.setAutoCommit(false);
                                updateMicro(buildRowForUpdate(forma, request),
                                            doFilter, con);
                                con.commit();
                                request.setAttribute("micromedicion.notmcapturada", 
                                                     Constants.MICRO_CAPTURA_CORRECTA);
                            } catch (SQLException e) {
                                log.error("ERRROR " + e.getMessage());
                                aes.add("micromedicion.error", 
                                        new ActionMessage("micromedicion.micromedicionerror"));
                                saveErrors(request, aes);
                                request.setAttribute("micromedicion.micromedicionerror", 
                                                     "OK");
                                try {
                                    con.rollback();
                                } catch (SQLException e1) {
                                    log.error(e1.getMessage()); // throw new SCAException(e1); //aqui mando la expecion updateMicro
                                }
                                log.error(e.getMessage()); //throw new SCAException(e);
                            } finally {
                                con = null;
                            }
                            /*forma.setAxn("self.edit");
							MicromedicionDO doTmp = MicromedicionMngr.getMicromedicion(doFilter);
							do2form4edit(doTmp, forma);
							request.setAttribute("micromedicionview", doTmp);
							sRet = "editRow";*/
                            sId = ((MicromedicionForm)forma).getMicId4e();
                            if (sId.indexOf("{") != -1) {
                                request.setAttribute("micromedicionview", 
                                                     MicromedicionMngr.getMicromedicion(sId));
                            } else {
                                String sTmp = "{MIC_ID=" + sId + "}";
                                request.setAttribute("micromedicionview", 
                                                     MicromedicionMngr.getMicromedicion(sTmp));
                            }
                            MetersVO metersVOTmp = new MetersVO();
                            sesion = request.getSession();
                            if ((MetersVO)sesion.getAttribute("metersview") != 
                                null)
                                metersVOTmp = 
                                        (MetersVO)sesion.getAttribute("metersview");
                            request.setAttribute("metersview", metersVOTmp);
                            sesion.setAttribute("checkboxotro4e", 
                                                ((MicromedicionForm)forma).getCheckotro4e());
                            sesion.setAttribute("checkboxcondicionamiento4e", 
                                                ((MicromedicionForm)forma).getCheckcondicionamiento4e());
                            sesion.setAttribute("checkboxconvercionequipo", 
                                                ((MicromedicionForm)forma).getCheckConversionEquipo());
                            forma.setAxn("self.edit");
                            sRet = "editRow";
                        }
                    }
                } else {
                    sId = ((MicromedicionForm)forma).getMicId4e();
                    if (sId.indexOf("{") != -1) {
                        request.setAttribute("micromedicionview", 
                                             MicromedicionMngr.getMicromedicion(sId));
                    } else {
                        String sTmp = "{MIC_ID=" + sId + "}";
                        request.setAttribute("micromedicionview", 
                                             MicromedicionMngr.getMicromedicion(sTmp));
                    }
                    MetersVO metersVOTmp = new MetersVO();
                    sesion = request.getSession();
                    if ((MetersVO)sesion.getAttribute("metersview") != null)
                        metersVOTmp = 
                                (MetersVO)sesion.getAttribute("metersview");
                    request.setAttribute("metersview", metersVOTmp);
                    sesion.setAttribute("checkboxotro4e", 
                                        ((MicromedicionForm)forma).getCheckotro4e());
                    sesion.setAttribute("checkboxcondicionamiento4e", 
                                        ((MicromedicionForm)forma).getCheckcondicionamiento4e());
                    sesion.setAttribute("checkboxconvercionequipo", 
                                        ((MicromedicionForm)forma).getCheckConversionEquipo());
                    forma.setAxn("self.edit");
                    sRet = "editRow";
                }
            }

        }
        if ("findNotm".equals(forma.getAxn())) {
            DataObject doTmp = 
                findNotm(MicromedicionMngr.buildFilterForFindNotm(forma));
            request.setAttribute("micromedicionview", doTmp);
            do2form4edit(doTmp, forma);
            if (!"".equals(((MicromedicionForm)forma).getFechaInstalacion4e()))
                request.setAttribute("micromedicion.editaInstalacion", "1");
            else
                request.setAttribute("micromedicion.editaInstalacion", "0");
            forma.setAxn("self.edit");
            sRet = "editRow";
        }
        if ("takeMeter".equals(forma.getAxn())) {
            String sTokenRet = request.getParameter("tokenRet");
            String sId = ((MicromedicionForm)forma).getMicId4e();
            if (sId.indexOf("{") == -1)
                sId = "{MIC_ID=" + sId + "}";
            MicromedicionVO voTmp = MicromedicionMngr.getMicromedicion(sId);
            request.setAttribute("micromedicionview", voTmp);
            do2form4edit((DataObject)request.getAttribute("micromedicionview"), 
                         forma);
            if (!"".equals(((MicromedicionForm)forma).getFechaInstalacion4e()))
                request.setAttribute("micromedicion.editaInstalacion", "1");
            else
                request.setAttribute("micromedicion.editaInstalacion", "0");
            MetersVO doRow = new MetersVO();
            MetersVO doRet = new MetersVO();
            MicromedicionForm mForma = (MicromedicionForm)form;

            if ("true".equals(sTokenRet)) {
                HttpSession sesion = request.getSession();
                MicromedicionForm fTmp = 
                    (MicromedicionForm)sesion.getAttribute("sesion.micromediciondo.forma");
                ((MicromedicionForm)forma).setAccId4e(String.valueOf(voTmp.getAccId()));
                ((MicromedicionForm)forma).setFechaRealizacion4e(fTmp.getFechaRealizacion4e());
                ((MicromedicionForm)forma).setFechaInstalacion4e(fTmp.getFechaInstalacion4e());
                ((MicromedicionForm)forma).setFontanero4e(fTmp.getFontanero4e());
                ((MicromedicionForm)forma).setNomina4e(fTmp.getNomina4e());
                ((MicromedicionForm)forma).setOtro4e(fTmp.getOtro4e());
                ((MicromedicionForm)forma).setCondicionamiento4e(fTmp.getCondicionamiento4e());
                ((MicromedicionForm)forma).setConversionEquipo(fTmp.getConversionEquipo());
                ((MicromedicionForm)forma).setMotivo4e(fTmp.getMotivo4e());
                ((MicromedicionForm)forma).setTrabajo4e2(fTmp.getTrabajo4e2());
                ((MicromedicionForm)forma).setResult4e(fTmp.getResult4e());
                ((MicromedicionForm)forma).setPromsug4e(fTmp.getPromsug4e());
                ((MicromedicionForm)forma).setPromfijo4e(fTmp.getPromfijo4e());
                ((MicromedicionForm)forma).setLecturaRet4e(fTmp.getLecturaRet4e());
                ((MicromedicionForm)forma).setLecturaIns4e(fTmp.getLecturaIns4e());
                ((MicromedicionForm)forma).setObservaciones4e(fTmp.getObservaciones4e());
                if ("1".equals(mForma.getCheckotro4e())) {
                    String sEmpleado = null;
                    String sNomina = ((MicromedicionForm)forma).getNomina4e();
                    try {
                        sEmpleado = (MicromedicionMngr.getNameUser(sNomina));
                        if (sEmpleado != null)
                            sesion.setAttribute("empleadoview", sEmpleado);
                        else
                            sesion.setAttribute("empleadoview", "");
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }
                    sesion.setAttribute("checkboxotro4e", "1");
                } else {
                    sesion.setAttribute("checkboxotro4e", "0");
                    sesion.setAttribute("empleadoview", "");
                    ((MicromedicionForm)forma).setNomina4e("");
                    ((MicromedicionForm)forma).setOtro4e("0");
                }
                if ("1".equals(mForma.getCheckcondicionamiento4e()))
                    sesion.setAttribute("checkboxcondicionamiento4e", "1");
                else
                    sesion.setAttribute("checkboxcondicionamiento4e", "0");
                
                if ("1".equals(mForma.getCheckConversionEquipo()))
                    sesion.setAttribute("checkboxconvercionequipo", "1");
                else
                    sesion.setAttribute("checkboxconvercionequipo", "0");
            }
            if (mForma.getMedidorRet4e() == null)
                mForma.setMedidorRet4e("");
            if (!mForma.getMedidorRet4e().equals("")) {
                /*if (mForma.getMarcaRet4e().equals("")) {
					doRet.setMbrDescription(voTmp.getAccMbrDescription());
					doRet.setMetId(voTmp.getAccMetId());
					doRet.setDmtDescription(voTmp.getAccDmt());
					doRet.setOutMtypDescription(voTmp.getAccMtypDescription());
					doRet.setMtsDescription(voTmp.getAccMtsDescription());
					////
					mForma.setMedidorRet4e(doRet.getMetId());
					mForma.setMarcaRet4e(Long.toString(voTmp.getAccMbrId()));
					mForma.setDiametroRet4e(Long.toString(voTmp.getAccDmtId()));
					mForma.setEstatusRet4e(Long.toString(doRet.getMbrId()));
					mForma.setTipoRet4e(Long.toString(doRet.getMtypId()));
				} else {*/
                doRow.setMetId(mForma.getMedidorRet4e());
                doRow.setMbrId(Long.parseLong(mForma.getMarcaRet4e()));
                doRow = (MetersVO)MetersDAO.getDescriptionsMETERSRET(doRow);
                doRet.setMbrDescription(doRow.getMbrDescription());
                doRet.setMtsDescription(doRow.getMtsDescription());
                doRet.setDmtId(doRow.getDmtId());
                doRet.setDmtDescription(doRow.getDmtDescription());
                doRet.setMtypId(doRow.getMtypId());
                doRet.setOutMtypDescription(doRow.getOutMtypDescription());
                doRet.setMetId(doRow.getMetId());
                //}
            } else {
                doRet.setMbrDescription(voTmp.getAccMbrDescription());
                doRet.setMetId(voTmp.getAccMetId());
                doRet.setDmtDescription(voTmp.getAccDmt());
                doRet.setOutMtypDescription(voTmp.getAccMtypDescription());
                doRet.setMtsDescription(voTmp.getAccMtsDescription());
                ////
                mForma.setMedidorRet4e(doRet.getMetId());
                mForma.setMarcaRet4e(Long.toString(voTmp.getAccMbrId()));
                mForma.setDiametroRet4e(Long.toString(voTmp.getAccDmtId()));
                mForma.setEstatusRet4e(Long.toString(doRet.getMtsId()));
                mForma.setTipoRet4e(Long.toString(doRet.getMtypId()));
                ////
            }
            if (!mForma.getMedidorIns4e().equals("")) {
                doRow.setMetId(mForma.getMedidorIns4e());
                doRow.setMbrId(Long.parseLong(mForma.getMarcaIns4e()));
                doRow = (MetersVO)MetersDAO.getDescriptionsMETERSINS(doRow);
                doRet.setMbrDescriptionIns(doRow.getMbrDescriptionIns());
                doRet.setMtsDescriptionIns(doRow.getMtsDescriptionIns());
                doRet.setDmtIdIns(doRow.getDmtId());
                doRet.setDmtDescriptionIns(doRow.getDmtDescriptionIns());
                doRet.setMtypIdIns(doRow.getMtypId());
                doRet.setInsMtypDescription(doRow.getInsMtypDescription());
                doRet.setMetIdIns(doRow.getMetIdIns());
            }
            
            try {
                List lRes = MicromedicionMngr.getNoOtms(new Long(mForma.getAccId()).longValue());
                HashMap hmRes = (HashMap) lRes.get(0);
                
                long noOtms = ((Double) hmRes.get("NO_OTMS")).longValue();
                
                if (noOtms == 0) {
                    request.setAttribute("flagConversiones", new Boolean(true));
                    
                    lRes = MicromedicionMngr.getComplaints2Type();
                    List lCombos = new ArrayList();
                    for (int i = 0; i < lRes.size(); i++ ) {
                        HashMap hsCombo = (HashMap) lRes.get(i);
                        lCombos.add(new ComboBean(
                            new Integer(((Double) hsCombo.get("CMPT2_ID")).intValue()).toString(), 
                            (String) hsCombo.get("CMPT2_DESCRIPTION"))
                        );
                    }
                    request.setAttribute("cmpt2Combo", (Object) lCombos);
                    
                    long ctId = voTmp.getCtId();    
                    long cmptId = voTmp.getCmptId();   
                    long cmpt2Id = voTmp.getCmpt2Id();
                    
                    if (ctId > 0 && cmptId > 0 && cmpt2Id > 0) {
                        mForma.setConversionEquipo("1");
                        mForma.setEquipoConversion(Integer.toString((int)cmpt2Id));
                    } else {
                        mForma.setConversionEquipo("0");
                    }
                } 
                
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            
            forma.setAxn("self.edit");
            request.setAttribute("metersview", doRet);
            HttpSession sesion = request.getSession();
            sesion.setAttribute("metersview", doRet);
            request.setAttribute("viewEdit","OK");
            sRet = "editRow";
        }
        if ("guardaForma".equals(forma.getAxn())) {
            MicromedicionForm fTmp = new MicromedicionForm();
            MicromedicionForm microforma = (MicromedicionForm)form;
            fTmp.setFechaRealizacion4e(microforma.getFechaRealizacion4e());
            fTmp.setFechaInstalacion4e(microforma.getFechaInstalacion4e());
            fTmp.setFontanero4e(microforma.getFontanero4e());
            fTmp.setNomina4e(microforma.getNomina4e());
            fTmp.setOtro4e(microforma.getOtro4e());
            fTmp.setCondicionamiento4e(microforma.getCondicionamiento4e());
            fTmp.setConversionEquipo(microforma.getConversionEquipo());
            fTmp.setMotivo4e(microforma.getMotivo4e());
            fTmp.setTrabajo4e2(microforma.getTrabajo4e2());
            fTmp.setResult4e(microforma.getResult4e());
            fTmp.setPromsug4e(microforma.getPromsug4e());
            fTmp.setPromfijo4e(microforma.getPromfijo4e());
            fTmp.setLecturaRet4e(microforma.getLecturaRet4e());
            fTmp.setLecturaIns4e(microforma.getLecturaIns4e());
            fTmp.setObservaciones4e(microforma.getObservaciones4e());
            HttpSession sesion = request.getSession();
            request.setAttribute("guardarform", "OK");
            request.setAttribute("cuentaId", microforma.getAccId4e());
            sesion.setAttribute("sesion.micromediciondo.forma", fTmp);
            forma.setAxn("self.edit");
            sRet = "editRow";
        }
        if ("insertMicro".equals(forma.getAxn())) { //FIXME aqui se inserta la micromedicion
            MicromedicionForm microforma = (MicromedicionForm)form;
            long accId = Long.parseLong(microforma.getAccId());
            MicromedicionDO doRow = 
                (MicromedicionDO)buildRowForInsert(microforma, request);
            if (doRow != null) {
                int iRet = insertMicro(doRow, null, request);
                if (iRet == 
                    0) //si no se hizo la insercion se manda una exepcion y mandamos el mensaje
                    sRet = "insertRow";
                else { //se hizo la insercion correctamente
                    MicromedicionVO doFilter = new MicromedicionVO();
                    doFilter.setAccId(accId);
                    doFilter.setRznId(-1);
                    doFilter.setMicConditioning(-1);
                    List regs = find(doFilter, null);
                    pager.setPager(regs);
                    if (regs.size() > 0)
                        pager.setPageSize(regs.size());
                    else
                        pager.setPageSize(1);
                    sRet = "success";
                }
            } else { //no se hace la insercion por motivos de reglas de negocio
                //sRet="find";
                MicromedicionVO doNull = new MicromedicionVO();
                doNull.setAccId(accId);
                doNull.setRznId(-1);
                doNull.setMicConditioning(-1);
                List regs = find(doNull, null);
                pager.setPager(regs);
                if (regs.size() > 0)
                    pager.setPageSize(regs.size());
                else
                    pager.setPageSize(1);
                sRet = "success";
            }

        }
        if ("cancelar".equals(forma.getAxn())) {
            forma.setAxn("");
            pager.setPager(null);
            pager.setPageSize(1);
            forma.reset(mapping, request);
            sRet = "success";
        }
        if ("cancelaMic".equals(forma.getAxn())) {
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);
                cancelaMasivas(MicromedicionMngr.buildRowForUpdateStatusCancelada(forma), 
                               request, con);
                con.commit();
            } catch (SQLException e) {
                try {
                    con.rollback();
                    log.error("ERRROR " + e.getMessage());
                    aes.add("micromedicion.micromedicionerror", 
                            new ActionMessage("micromedicion.micromedicionerror"));
                    saveErrors(request, aes);
                    request.setAttribute("micromedicion.micromedicionerror", 
                                         "OK");
                } catch (SQLException e1) {
                    throw new SCAException(e1);
                }
                //throw new SCAException(e);
                log.error(e.getMessage());
            }
            List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";

        }
        if ("cancelaOrden".equals(forma.getAxn())) { // elimina los registros especificados
             deleteMany(buildRowsForDelete(forma, request), null);
             sRet = "find";
        }
        if ("find".equals(sRet)) {
            List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {

        return 0;
    }

    /**Función encargada de insertar un registro en la tabla de micromedición
     * @param doRow es el objeto que contiene los datos a insertarse
     * @param conGlobal es el objeto que establece la conexión
     * @param request
     * @return regresa un 1 o  0 según se pudo o no realizar el proceso
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    protected int insertMicro(DataObject doRow, Connection conGlobal, 
                              HttpServletRequest request) throws SCAException {
        ActionErrors aes = getErrors(request);
        int iRet = 0;
        try {
            MicromedicionDO microTmp = (MicromedicionDO)doRow;
            if (microTmp.getAccId() > 0) {
                iRet = 
MicromedicionDAO.insert((MicromedicionDO)doRow, conGlobal);
            }
        } catch (SQLException e) {
            aes.add("micromedicion.insercionerror", 
                    new ActionMessage("micromedicion.insercionerror"));
            saveErrors(request, aes);
            request.setAttribute("micromedicion.insercionerror", "OK");
            log.error(e.getMessage());
            //throw new SCAException(e);
        }
        return iRet;
    }


    protected int updateMasivas(List doList, HttpServletRequest request, 
                                Connection conGlobal) throws SCAException, 
                                                             SQLException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                MicromedicionDO doRow = new MicromedicionDO();
                MicromedicionDO doFilter = (MicromedicionDO)it.next();
                UserSession user = getUser(request);
                Date dNow = new Date();
                doRow.setLastUpdateUser(user.getUserId());
                doRow.setLastUpdateDateTime(dNow);
                doRow.setStatus(Constants.POR_IMPRIMIR);
                iRet = MicromedicionDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        return iRet;

    }

    /**Función declara porque hereda una clase superior, no tiene funcionalidad
     * @param doList
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException
     */
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                MicromedicionDO doRow = new MicromedicionDO();
                MicromedicionDO doFilter = (MicromedicionDO)it.next();
                doRow.setStatus(Constants.CANCELADA);
                iRet = MicromedicionDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;


    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Funcion encargada de actualizar datos en las tablas de Micromedicion, Medidores y Cuenta
     * @param doRow Es el objeto con el que se construyen los registros a actualizar
     * @param doFilter Es el objeto que contiene el filtrado que se realiza para la actualización
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException Si no se puede realizar la conexion manda una exepcion
     */
    protected int updateMicro(DataObject doRow, DataObject doFilter, 
                              Connection conGlobal) throws SCAException, 
                                                           SQLException {
        int iRet = 0;
        int iRetMedIns = 0;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                con.setAutoCommit(false);
            }
            iRet = 
MicromedicionDAO.update(MicromedicionMngr.buildRowForUpdateMicromedicion(doRow), 
                        (MicromedicionDO)doFilter, con);

            MetersDO metTmpRet = 
                MicromedicionMngr.buildRowForUpdateMetersRet((MicromedicionVO)doRow);
            if (metTmpRet != null) {
                MetersDAO.update(metTmpRet, 
                                 MicromedicionMngr.buildFilterForUpdateMetersRet((MicromedicionVO)doRow), 
                                 con);
            }

            AccountsDO accTmp = 
                MicromedicionMngr.buildRowForUpdateAccounts((MicromedicionVO)doRow, 
                                                            con);
            if (accTmp != null) {
                AccountsDAO.update(accTmp, 
                                   MicromedicionMngr.buildFilterForUpdateAccounts((MicromedicionVO)doRow), 
                                   con);
            }

            MetersDO metTmpIns = 
                MicromedicionMngr.buildRowForUpdateMetersIns((MicromedicionVO)doRow);
            if (metTmpIns != null) {
                iRetMedIns = 
                        MetersDAO.update(metTmpIns, MicromedicionMngr.buildFilterForUpdateMetersIns((MicromedicionVO)doRow), 
                                         con);
            }

            if (iRetMedIns > 1)
                throw new SQLException("ERROR ACTUALIZACION MEDIDORES");


            if (((MicromedicionDO)doRow).getConditioningDate() != null && 
                ((MicromedicionVO)doRow).getBandTerminada() != 1) {
                ConditioningsDO conditioningTmp = 
                    MicromedicionMngr.buildRowForInsertConditionings((MicromedicionVO)doRow);
                if (conditioningTmp != null) {
                    ConditioningsDAO.insert(conditioningTmp, con);
                }
            }

            //con.commit();
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
            /*try {
				con.rollback();
			} catch (SQLException e1) {
				throw new SCAException(e1);
			}
			throw new SCAException(e);*/
        } /*finally {
			con = null;
		}*/
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)MicromedicionDAO.select((MicromedicionDO)doFilter, 
                                                        (MicromedicionDO)null, 
                                                        conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }


    /**Función encargada de buscar ordenes de micromedición
     * @param doFilter es el objeto que contiene el filtrado que se va a realizar
     * @param conGlobal es el objeto que establece la conexión
     * @return regresa una lista con los elementos encontrados
     * @throws com.tecmty.SCAException si algún dato viene incorrecto se manda una exepción
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        lRet = 
MicromedicionDAO.getMicromedicionVO((MicromedicionVO)doFilter, "mic_id desc");
        return lRet;
    }

    /**
     * 
     * Hace una búsqueda de todos los datos asociados a una cuenta especifica
     * 
     * @param doFilter Filtros por los que se hara la búsqueda
     * @return
     * @throws com.tecmty.SCAException
     */
    protected MicromedicionVO findCuenta(DataObject doFilter) throws SCAException {
        MicromedicionVO voRet = null;

        try {
            voRet = 
                    MicromedicionDAO.getMicromedicionCuentaVO((MicromedicionVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return voRet;
    }

    /**
     * @param doFilter Es el objeto con el que se realiza el filtrado para la busqueda de la Notm
     * @return regresa un objeto del tipo MicromedicionVO para ponerla en el request y mostrar todo
     * el contenido de esa Notm
     * @throws com.tecmty.SCAException si los datos son incorrectos manda una exepcion
     */
    protected MicromedicionVO findNotm(DataObject doFilter) throws SCAException {
        MicromedicionVO voRet = null;

        try {
            voRet = 
                    MicromedicionDAO.getMicromedicionNotmVO((MicromedicionVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return voRet;
    }

    /**Función encargada de constuir un registro para la inserción de una orden de micromedición
     * @param form es el objeto de donde se toman los datos
     * @param request
     * @return regresa un DataObject con el registro formado para su posterior inserción
     * @throws com.tecmty.SCAException si algún dato viene incorrecto, se manda una exepción
     */
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionDO doRow = new MicromedicionDO();
        UserSession user = getUser(request);
        String sTmp = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setCreatedUser(user.getUserId());
        doRow.setOriginDep(user.getDepartment());
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setInsertDate(dNow);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setCreatedDatetime(dNow);
        doRow.setStatus(Constants.POR_IMPRIMIR);


        MicromedicionVO doTmp = 
            findCuenta(MicromedicionMngr.buildFilterForFindCuenta(forma));
            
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


        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnomaly4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAnomaly(Long.parseLong(sTmp));
        if ((sTmp = forma.getTrabajo4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setJobId(Long.parseLong(sTmp));
        forma.setAccId(null);
        forma.setAnomaly4e(null);
        forma.setTrabajo4e(null);

        if (MicromedicionMngr.getValConditioning(doRow.getAccId()) > 
            0) { //validamos de que la cuenta este condicionada

            MicromedicionDO doNull = new MicromedicionDO();
            if (doRow.getAccId() > 0)
                doNull.setAccId(doRow.getAccId());
            request.setAttribute("validaCuentaCondicionada", 
                                 new Long(doRow.getAccId()));
            return null; //doNull
        } else { // si no esta condicionada
            //validamos la condicion que para generar una orden de micromedicion la cuenta no
            //debe de tener otras ordenes de micromedicion en estatus de 
            //POR_IMPRIMIR, EN_CAMPO, PREORDEN O ACLARACIONES

            if (!MicromedicionMngr.micromedicionStatusValidate(doRow.getAccId())) {

                try {
                    doRow.setMicId(MicromedicionDAO.getMicId());
                    request.setAttribute("altaOTM.micId", 
                                         new Long(doRow.getMicId()));
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                return doRow;
            } else { // de lo contrario muestra el alerta de que no se le puede generar la orden de micromedicion
                MicromedicionDO doNull = new MicromedicionDO();
                if (doRow.getAccId() > 0)
                    doNull.setAccId(doRow.getAccId());
                request.setAttribute("validaStatusMic", 
                                     new Long(doRow.getAccId()));
                return null; //doNull
            }
        }
    }

    /**Es la funcion que se encarga de contruir una fila con los datos necesarios para su actualizacion
     * @param form Es la forma que contiene los datos nuevos
     * @param request
     * @return
     * @throws com.tecmty.SCAException si alguno de los datos son incorrectos manda una exepcion
     */
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionVO doRow = new MicromedicionVO();
        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setLastUpdateUser(user.getUserId());
        Calendar cal = Calendar.getInstance();
        long lTmp = 0;
        if (forma.getBandBorraIns().equals("0"))
            doRow.setBandBorraIns(0);
        else
            doRow.setBandBorraIns(1);
        if ((sTmp = forma.getMicId4e()) != null && sTmp.length() != 0)
            doRow.setMicId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFechaRealizacion4e()) != null && 
            sTmp.length() != 0)
            try {
                doRow.setExecutionDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        if ((sTmp = forma.getFechaInstalacion4e()) != null && 
            sTmp.length() != 0)
            try {
                doRow.setInstalationDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        if ((sTmp = forma.getFontanero4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setPlumber(sTmp);
        if (forma.getBandTerminada().equals("1"))
            forma.setResult4e(forma.getResult4e2());
        if ((sTmp = forma.getResult4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setResult(Long.parseLong(sTmp));
        if ((sTmp = forma.getNomina4e()) != null && sTmp.length() != 0)
            doRow.setPlumber(sTmp);
        if ((sTmp = forma.getMotivo4e()) != null && !sTmp.equals("-1"))
            doRow.setObsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTrabajo4e2()) != null && !sTmp.equals("-1")) {
            sTmp = sTmp.split("_")[0];
            doRow.setJobId(Long.parseLong(sTmp));
            if (Constants.JOBID_INSTALA_MED == Long.parseLong(sTmp)) {
                if (forma.getConversionEquipo() != null && 
                        "1".equals(forma.getConversionEquipo())) {
                    doRow.setCmpt2Id(Long.parseLong(forma.getEquipoConversion()));
                    doRow.setCtId(Constants.CALL_TYPE_TECNICO);
                    doRow.setCmptId(Constants.COMPLAINT_TYPE_CONVERSION_EQUIPOS);
                }
            }
        }
        if ((sTmp = forma.getTrabajo4e2()) != null && !sTmp.equals("-1")) {
            sTmp = sTmp.split("_")[1];
            doRow.setJobFlag(Long.parseLong(sTmp));
        }
        if ((sTmp = forma.getPromsug4e()) != null && sTmp.length() != 0)
            doRow.setAverageSuggested(Long.parseLong(sTmp));
        if ((sTmp = forma.getPromfijo4e()) != null && sTmp.length() != 0)
            doRow.setFixConsumption(Long.parseLong(sTmp));
        //if ((sTmp = forma.getObservaciones4e()) != null && sTmp.length() != 0)
        doRow.setComments(forma.getObservaciones4e());
        if (forma.getCondicionamiento4e() != "")
            lTmp = Long.parseLong(forma.getCondicionamiento4e());
        if (lTmp != 0) {
            String sTemp;
            int iTmp = 0;
            try {
                sTemp = 
                        MicromedicionMngr.getMesesCondicionamiento(Constants.MICROMEDICON_MESES_CONDICIONAMIENTO);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            iTmp = (Integer.parseInt(sTemp));
            cal.add(Calendar.MONTH, iTmp);
            doRow.setConditioningDate(new Date(cal.getTimeInMillis()));
        }
        if ((sTmp = forma.getLecturaRet4e()) != null && sTmp.length() != 0)
            doRow.setLectureMeterOut(Double.parseDouble(sTmp));
        if (forma.getBandBorraIns().equals("1")) {
            if ((sTmp = forma.getLecturaIns4e()) != null && sTmp.length() != 0)
                doRow.setLectureMeterIns(Double.parseDouble(sTmp));
        }
        if ((sTmp = forma.getMedidorRet4e()) != null && sTmp.length() != 0)
            doRow.setMeterOut(sTmp);
        /*try { aqui busca si la orden es por motivo de pruebas de medidor pero puede cambiar en la captura
			if (MicromedicionDAO.estaEnPruebas(Long.parseLong(forma.getMicId4e()))) {
				forma.setEstatusRetCombo4e(Long.toString(MicromedicionDAO.getEstatusMedidorEnPruebas()));
			}
		} catch (SQLException e) {
			throw new SCAException(e);
		}*/
        if (doRow.getJobId() == Constants.JOBID_PRUEBA_MED && 
            doRow.getMeterOut() != null)
            doRow.setMtsIdRet(Constants.MET_STATUS_PRUEBAS);
        else {
            if ((sTmp = forma.getEstatusRetCombo4e()) != null && 
                sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setMtsIdRet(Long.parseLong(forma.getEstatusRetCombo4e()));
        }
        if (forma.getBandBorraIns().equals("1")) {
            if ((sTmp = forma.getMedidorIns4e()) != null && sTmp.length() != 0)
                doRow.setMeterIns(sTmp);
        }
        if (forma.getBandBorraIns().equals("1")) {
            if ((sTmp = forma.getEstatusInsCombo4e()) != null && 
                sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setMtsIdIns(Long.parseLong(forma.getEstatusInsCombo4e()));
        }
        if ((sTmp = forma.getMarcaRet4e()) != null && sTmp.length() != 0)
            doRow.setMbrOut(Long.parseLong(sTmp));
        if (forma.getBandBorraIns().equals("1")) {
            if ((sTmp = forma.getMarcaIns4e()) != null && sTmp.length() != 0)
                doRow.setMbrIns(Long.parseLong(sTmp));
        }


        long diametroRet = 0;
        if (doRow.getMeterOut() != null) {
            try {
                diametroRet = 
                        MicromedicionMngr.getDmtId(doRow.getMeterOut(), doRow.getMbrOut());
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (diametroRet > 0)
                doRow.setMeterDiameterOut(diametroRet);
        }

        long diametroIns = 0;
        if (forma.getBandBorraIns().equals("1")) {
            if (doRow.getMeterIns() != null) {

                try {
                    diametroIns = 
                            MicromedicionMngr.getDmtId(doRow.getMeterIns(), 
                                                       doRow.getMbrIns());
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                if (diametroIns > 0)
                    doRow.setMeterDiameterIns(diametroIns);

            }
        }
        //if ((sTmp = forma.getDiametroRet4e()) != null && sTmp.length() != 0)
        //  doRow.setMeterDiameterOut(Long.parseLong(sTmp));
        //doRow.setMeterDiameterIns(Long.parseLong(sTmp));
        //if ((sTmp = forma.getDiametroIns4e()) != null && sTmp.length() != 0)
        //  doRow.setMeterDiameterIns(Long.parseLong(sTmp));
        //doRow.setMeterDiameterOut(Long.parseLong(sTmp));
        doRow.setStatus(Constants.TERMINADA);
        //log.debug("bandTerminada "+forma.getBandTerminada());
        doRow.setBandTerminada(Long.parseLong(forma.getBandTerminada()));

        forma.setEstatusInsCombo4e(null);
        forma.setEstatusRetCombo4e(null);
        //
        forma.setMedidorIns4e(null);
        forma.setMedidorRet4e(null);
        //
        forma.setMarcaIns4e(null);
        forma.setMarcaRet4e(null);

        return doRow;
    }

    /**Función declarada debido a que hereda de una clase superior esta no es utilizada
     * @param form
     * @param request
     * @return
     * @throws com.tecmty.SCAException
     */
    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            MicromedicionDO doFilter = new MicromedicionDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    /**Función encargada de realizar los filtrados solicitados por el usuario para la búsqueda de ordenes de micromedició
     * @param form es el objeto de donde se toman los datos a filtrar
     * @param request
     * @return regresa un DataObject con el filtrado requerido
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionVO doRow = new MicromedicionVO();

        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNotmInicial()) != null && sTmp.length() != 0)
            doRow.setMicId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNotmFinal()) != null && sTmp.length() != 0)
            doRow.setNotmFinal(Long.parseLong(sTmp));
        try {
            if ((sTmp = forma.getFechaAltaInicial()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInsertDate(fdateComp);
            }
            if ((sTmp = forma.getFechaAltaFinal()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setFechaAltaFinal(fdateComp);
            }
            if ((sTmp = forma.getFechaInstInicial()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInstalationDate(fdateComp);
            }
            if ((sTmp = forma.getFechaInstFinal()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setFechaInstFinal(fdateComp);
            }
            if ((sTmp = forma.getFechaRealizacionInicial()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setExecutionDate(fdateComp);
            }
            if ((sTmp = forma.getFechaRealizacionFinal()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setFechaRealizacionFinal(fdateComp);
            }
        } catch (ParseException e) {
            log.error("Error al obtener las fechas", e);
        }
        if ((sTmp = forma.getMesesAdeudoInicial()) != null && 
            sTmp.length() != 0)
            doRow.setDueMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getMesesAdeudoFinal()) != null && sTmp.length() != 0)
            doRow.setMesesAdeudoFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getMeter()) != null && sTmp.length() != 0)
            doRow.setAccMetId(sTmp);
        if ((sTmp = forma.getDiametro()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAccDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoMedidor()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAccMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getOriginDep()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setOriginDep(Long.parseLong(sTmp));
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubsistema(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSector(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnomaly()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAnomaly(Long.parseLong(sTmp));
        if ((sTmp = forma.getTrabajo()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setJobId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMotivo()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setObsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFontanero()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setPlumber(sTmp);
        if ((sTmp = forma.getResult()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setResult(Long.parseLong(sTmp));
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setStatus(sTmp);
        if ((sTmp = forma.getTarifa()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));
        if ("S".equals(forma.getCondicionamiento()))
            doRow.setMicConditioning(1);
        else {
            if ("N".equals(forma.getCondicionamiento()))
                doRow.setMicConditioning(0);
            else
                doRow.setMicConditioning(-1);
        }

        forma.setMedidorIns4e("");
        forma.setMedidorRet4e("");

        forma.setTrabajo4e(null);
        forma.setAnomaly4e(null);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        MicromedicionDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new MicromedicionDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    /**Es la función encargada de realizar el filtrado para la actualizacion de los datos
     * @param form para tomar el micId4e mediante el cual se realiza el filtrado
     * @param request
     * @return
     * @throws com.tecmty.SCAException si se mandan datos incorrectos, se manda una exepcion
     */
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        MicromedicionVO doRow = new MicromedicionVO();
        MicromedicionForm mForm = (MicromedicionForm) form;
        long lMicId = Long.parseLong(mForm.getMicId4e());
        doRow.setMicId(lMicId);
        return doRow;
    }

    /** Funcion encargada de mostrar los datos que tiene una notm en la pagina de resultado de
     * micromedicion
     * @param sourceDO Es el objeto que contiene la informacion que se va a mostrar
     * @param form para desplegar los datos que contiene el sourceDO
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        MicromedicionVO doRow = (MicromedicionVO)sourceDO;
        MicromedicionForm forma = (MicromedicionForm)form;
        forma.setFechaRealizacion4e("");
        forma.setFechaInstalacion4e("");
        forma.setMotivo4e("");
        forma.setTrabajo4e2("");
        forma.setResult4e("");
        forma.setResult4e2("");
        forma.setPromsug4e("");
        forma.setTarsug4e("");
        forma.setPromfijo4e("");
        forma.setObservaciones4e("");
        //Si la orden esta terminada, no borra las lecturas
        if(!doRow.getStatus().equals( Constants.TERMINADA )){
            forma.setLecturaRet4e("");
            forma.setLecturaIns4e("");
        }
        forma.setEmpleado4e("");
        forma.setFechaCondicionamiento4e("");
        forma.setEstatusOTM4e("");
        //forma.setNomina4e("");
        if (doRow != null) {
            forma.setMicId4e(Long.toString(doRow.getMicId()));
            //primero tenemos que buscar si el trabajo tiene flag = 1 
            //para poner la fecha en el apartado de fecha de instalacion

            /*if (doRow.getCaptureDate() != null) ASI ESTABA ANTES DEL CAMBIO
				forma.setFechaRealizacion4e(Constants.DATE_FORMAT.format(doRow.getCaptureDate()));
			else
				forma.setFechaRealizacion4e(Constants.DATE_FORMAT.format(new Date()));
			if (doRow.getInstalationDate() != null)
				forma.setFechaInstalacion4e(Constants.DATE_FORMAT.format(doRow.getInstalationDate()));
			else
				forma.setFechaInstalacion4e(Constants.DATE_FORMAT.format(new Date()));*/
            long jobFlag = 0;
            try {

                jobFlag = MicromedicionMngr.getJobFlag(doRow.getJobId());
                if (jobFlag > 
                    0) { //quiere decir que vamos a poner en la fecha de instalacion la fecha actual anterior de acuerdo a la RN
                    forma.setFechaInstalacion4e(MicromedicionMngr.getFechaAnterior());

                }
                forma.setFechaRealizacion4e(MicromedicionMngr.getFechaAnterior());
            } catch (Exception e) {
                log.error("ERROR AL CARGAR FECHA");
            }

            forma.setMotivo4e(Long.toString(doRow.getObsId()));
            forma.setTrabajo4e2(Long.toString(doRow.getJobId()) + "_" + 
                                Long.toString(doRow.getJobFlag()));
            forma.setResult4e(Long.toString(doRow.getResult()));
            forma.setPromsug4e(Long.toString(doRow.getAverageSuggested()));
            forma.setPromfijo4e(Long.toString(doRow.getFixConsumption()));
            forma.setObservaciones4e(doRow.getComments());
            forma.setEstatusOTM4e(doRow.getStatus());
            //forma.setTrabajo4e2(Long.toString(doRow.getJobId()));
        }
    }

    /** Funcion en la cual se cargan los campos requeridos con su informacion correspondiente
     * @param sesion para mostrar los combos mientras se esta en la sesion
     * @param request
     * @param form que es donde se muestra la informacion de los combos
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {

            if (sesion.getAttribute("estatusMedRetirados") == null) {
                List lTmp = MicromedicionMngr.getEstatusMedidoresRetirados();
                sesion.setAttribute("estatusMedRetirados", (Object)lTmp);
            }

            if (sesion.getAttribute("estatusMedInstalados") == null) {
                List lTmp = MicromedicionMngr.getEstatusMedidoresInstalados();
                sesion.setAttribute("estatusMedInstalados", (Object)lTmp);
            }
            /*
            if (sesion.getAttribute("fontanerosName") == null) {
                List lTmp = MicromedicionMngr.getFontanerosName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("fontanerosName", (Object)lTmp);
            }

            if (sesion.getAttribute("fontanerosNameInsert") == null) {
                List lTmp = MicromedicionMngr.getFontanerosName();
                sesion.setAttribute("fontanerosNameInsert", (Object)lTmp);
            }
            */
            if (sesion.getAttribute("tecnicosName") == null) {
                List lTmp = MicromedicionMngr.getTecnicosName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("tecnicosName", (Object)lTmp);
            }
            if (sesion.getAttribute("tecnicosNameInsert") == null) {
                List lTmp = MicromedicionMngr.getTecnicosName();
                sesion.setAttribute("tecnicosNameInsert", (Object)lTmp);
            }
            if (sesion.getAttribute("diametro.DMTID") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                CatDiameterDO doFilter = new CatDiameterDO();
                doFilter.setDmtStatus(Constants.ACTIV);
                doOrder.setDmtValue(0);
                List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);
                CatDiameterDO dotmp = new CatDiameterDO();
                dotmp.setDmtId(-1);
                dotmp.setDmtDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("diametro.DMTID", (Object)lTmp);
            }
            if (sesion.getAttribute("catobspred.OBSID") == null) {
                CatObservacionPredDO doOrder = new CatObservacionPredDO();
                doOrder.setObsDescription("");
                CatObservacionPredDO doFilter = new CatObservacionPredDO();
                doFilter.setObsStatus(Constants.ACTIV);
                List lTmp = 
                    CatObservacionPredDAO.select(doFilter, doOrder, null);
                CatObservacionPredDO dotmp = new CatObservacionPredDO();
                dotmp.setObsId(-1);
                dotmp.setObsDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("catobspred.OBSID", (Object)lTmp);
            }
            if (sesion.getAttribute("catobspred.OBSIDUP") == null) {
                CatObservacionPredDO doOrder = new CatObservacionPredDO();
                doOrder.setObsDescription("");
                CatObservacionPredDO doFilter = new CatObservacionPredDO();
                doFilter.setObsStatus(Constants.ACTIV);
                List lTmp = 
                    CatObservacionPredDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("catobspred.OBSIDUP", (Object)lTmp);
            }
            if (sesion.getAttribute("anomalias.ANMID") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmId(0);
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setModId(MicromedicionMngr.buildFilterForFindModulo());
                doTmp.setAnmStatus(Constants.ACTIV);
                List lTmp = CatAnomaliasDAO.select(doTmp, doOrder, null);
                doTmp.setAnmId(-1);
                doTmp.setAnmDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("anomalias.ANMID", (Object)lTmp);
            }
            if (sesion.getAttribute("anomaliasInsert.ANMID") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmDescription("");
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setModId(MicromedicionMngr.buildFilterForFindModulo());
                doTmp.setAnmStatus(Constants.ACTIV);
                List lTmp = CatAnomaliasDAO.select(doTmp, doOrder, null);
                sesion.setAttribute("anomaliasInsert.ANMID", (Object)lTmp);
            }
            if (sesion.getAttribute("catresultsM") == null) {
                CatResultsDO doOrder = new CatResultsDO();
                doOrder.setResDescription("");
                CatResultsDO doTmp = new CatResultsDO();
                doTmp.setModId(MicromedicionMngr.buildFilterForFindModulo());
                doTmp.setResStatus(Constants.ACTIV);
                List lTmp = CatResultsDAO.select(doTmp, doOrder, null);
                doTmp.setResId(-1);
                doTmp.setResDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("catresultsM", (Object)lTmp);
            }
            if (sesion.getAttribute("trabajo.TRBID") == null) {
                CatTrabajoDO doFilter = new CatTrabajoDO();
                CatTrabajoDO doOrder = new CatTrabajoDO();
                doFilter.setJobStatus(Constants.ACTIV);
                doOrder.setJobDescription("");
                List lTmp = CatTrabajoDAO.select(doFilter, doOrder, null);
                CatTrabajoDO dotmp = new CatTrabajoDO();
                dotmp.setJobId(-1);
                dotmp.setJobDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("trabajo.TRBID", (Object)lTmp);
            }
            if (sesion.getAttribute("trabajoInsert.TRBID") == null) {
                sesion.setAttribute("trabajoInsert.TRBID", 
                                    (Object)MicromedicionMngr.getJobId());
            }
            if (sesion.getAttribute("trabajoInsert.TRBIDALTA") == null) {
                CatTrabajoDO doFilter = new CatTrabajoDO();
                doFilter.setJobStatus(Constants.ACTIV);
                CatTrabajoDO doOrder = new CatTrabajoDO();
                doOrder.setJobDescription("");
                List lTmp = CatTrabajoDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("trabajoInsert.TRBIDALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("micromedicion.Status") == null) {
                sesion.setAttribute("micromedicion.Status", 
                                    (Object)MicromedicionDAO.getEstatusMicromedicion());
            }
            if (sesion.getAttribute("subsistema.SUBID") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistema.SUBID", (Object)lTmp);
            }
            if (sesion.getAttribute("departamentos.DEPID") == null) {
                DepartamentosDO doOrder = new DepartamentosDO();
                doOrder.setDeptoName("");
                List lTmp = 
                    DepartamentosDAO.select((DepartamentosDO)null, doOrder, 
                                            null);
                DepartamentosDO dotmp = new DepartamentosDO();
                dotmp.setDeptoId(-1);
                dotmp.setDeptoName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("departamentos.DEPID", (Object)lTmp);
            }
            if (sesion.getAttribute("sectores.SECID") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectores.SECID", (Object)lTmp);
            }
            if (sesion.getAttribute("giros.GIRID") == null) {
                CatGirosDO doOrder = new CatGirosDO();
                doOrder.setIndDescription("");
                List lTmp = 
                    CatGirosDAO.select((CatGirosDO)null, doOrder, null);
                CatGirosDO dotmp = new CatGirosDO();
                dotmp.setIndId(-1);
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("giros.GIRID", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifas.TRFID") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteDescription("");
                CatTarifasDO doFilter = new CatTarifasDO();
                doFilter.setRteStatus(Constants.ACTIV);
                List lTmp = CatTarifasDAO.select(doFilter, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifas.TRFID", (Object)lTmp);
            }
            if (sesion.getAttribute("colonia.COLID") == null) {
                CatResidentialZoneDO doOrder = new CatResidentialZoneDO();
                CatResidentialZoneDO doFilter = new CatResidentialZoneDO();
                doFilter.setRznStatus(Constants.ACTIV);
                doOrder.setRznId(0);
                List lTmp = 
                    CatResidentialZoneDAO.select(doFilter, doOrder, null);
                CatResidentialZoneDO dotmp = new CatResidentialZoneDO();
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("colonia.COLID", (Object)lTmp);
            }
            if (sesion.getAttribute("tiposInsert.MTYPID") == null) {
                CatMeterTypesDO doOrder = new CatMeterTypesDO();
                CatMeterTypesDO doFilter = new CatMeterTypesDO();
                doOrder.setMtypDescription("");
                List lTmp = CatMeterTypesDAO.select(doFilter, doOrder, null);
                CatMeterTypesDO dotmp = new CatMeterTypesDO();
                dotmp.setMtypId(-1);
                dotmp.setMtypDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tiposInsert.MTYPID", (Object)lTmp);
            }
            if (sesion.getAttribute("micromedicion.conditioning") == null)
                sesion.setAttribute("micromedicion.conditioning", 
                                    (Object)Constants.getEstadosTSINO());
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    /**Funcion que se encarga de buscar a un empleado en caso de no requerir de un fontanero
     * @param doFilter Es el objeto mediante el cual se realiza el filtrado
     * @return
     * @throws com.tecmty.SCAException si algun dato viene incorrecto se manda una exepcion
     */
    protected MicromedicionVO findEmpleado(DataObject doFilter) throws SCAException {
        MicromedicionVO voRet = null;
        try {
            voRet = MicromedicionDAO.getnameUser((MicromedicionVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return voRet;
    }

    /**Función encargada de realizar un filtrado por cuenta después de generar una órden de micromedición
     * @param form es el objeto de donde se toman los datos
     * @return regresa un DataObject con el filtro requerido
     * @throws com.tecmty.SCAException si algún dato viene incorrecto, se manda una exepción
     */
    protected DataObject buildFilterForFindInsert(FormBase form) throws SCAException {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionVO doRow = new MicromedicionVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));

        return doRow;
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }


    /**Funcion que se encarga que la informacion que tengo en la pagina de resultado de micromedicion
     * no se pierda al momento en que se desea entrar a la pagina de medidores, debido a esto se guarda en la
     * sesion
     * @param mapping
     * @param form para no perder los datos que tengo se meten en la sesion
     * @param request
     * @param response
     * @param pager
     * @return regresa un forward ya sea para un medidor instalado o retirado
     * @throws IOException
     * @throws ServletException
     * @throws com.tecmty.SCAException
     */
    protected ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                      HttpServletRequest request, 
                                      HttpServletResponse response, 
                                      Pager pager) throws IOException, 
                                                          ServletException, 
                                                          SCAException {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionForm fTmp = new MicromedicionForm();
        HttpSession sesion = request.getSession();
        ForwardParameters fp = 
            new ForwardParameters(mapping.findForward("findMet"));
        if ("doForward.bMedR".equals(forma.getAxn())) {
            fp = new ForwardParameters(mapping.findForward("findMet"));
            fp.put("fieldRetMetId", "medidorRet4e");
            fp.put("fieldRetMbrId", "marcaRet4e");
            fp.put("axnRet", "takeMeter");
            fp.put("actionRet", "micromedicion.do");
            fp.put("axn", "");
            fTmp.setFechaRealizacion4e(forma.getFechaRealizacion4e());
            fTmp.setFechaInstalacion4e(forma.getFechaInstalacion4e());
            fTmp.setFontanero4e(forma.getFontanero4e());
            fTmp.setNomina4e(forma.getNomina4e());
            fTmp.setOtro4e(forma.getOtro4e());
            fTmp.setCondicionamiento4e(forma.getCondicionamiento4e());
            fTmp.setConversionEquipo(forma.getConversionEquipo());
            fTmp.setMotivo4e(forma.getMotivo4e());
            fTmp.setTrabajo4e2(forma.getTrabajo4e2());
            fTmp.setResult4e(forma.getResult4e());
            fTmp.setPromsug4e(forma.getPromsug4e());
            fTmp.setPromfijo4e(forma.getPromfijo4e());
            fTmp.setLecturaRet4e(forma.getLecturaRet4e());
            fTmp.setLecturaIns4e(forma.getLecturaIns4e());
            fTmp.setObservaciones4e(forma.getObservaciones4e());
            sesion.setAttribute("sesion.micromediciondo.forma", fTmp);
        }
        if ("doForward.bMedI".equals(forma.getAxn())) {
            fp = new ForwardParameters(mapping.findForward("findMet"));
            fp.put("fieldRetMetId", "medidorIns4e");
            fp.put("fieldRetMbrId", "marcaIns4e");
            fp.put("axnRet", "takeMeter");
            fp.put("actionRet", "micromedicion.do");
            fp.put("axn", "");
            fTmp.setFechaRealizacion4e(forma.getFechaRealizacion4e());
            fTmp.setFechaInstalacion4e(forma.getFechaInstalacion4e());
            fTmp.setFontanero4e(forma.getFontanero4e());
            fTmp.setNomina4e(forma.getNomina4e());
            fTmp.setOtro4e(forma.getOtro4e());
            fTmp.setCondicionamiento4e(forma.getCondicionamiento4e());
            fTmp.setConversionEquipo(forma.getConversionEquipo());
            fTmp.setMotivo4e(forma.getMotivo4e());
            fTmp.setTrabajo4e2(forma.getTrabajo4e2());
            fTmp.setResult4e(forma.getResult4e());
            fTmp.setPromsug4e(forma.getPromsug4e());
            fTmp.setPromfijo4e(forma.getPromfijo4e());
            fTmp.setLecturaRet4e(forma.getLecturaRet4e());
            fTmp.setLecturaIns4e(forma.getLecturaIns4e());
            fTmp.setObservaciones4e(forma.getObservaciones4e());
            sesion.setAttribute("sesion.micromediciondo.forma", fTmp);
        }
        return fp.forward();
    }

    /**Función que se encarga de construir una lista de las NOTM a imprimir
     * @param form es el objeto de donde se toman los datos
     * @return regresa una lista con los elementos a imprimir
     * @throws com.tecmty.SCAException si algún dato viene incorrecto se manda una excepción
     */
    protected List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        MicromedicionForm fMicro = (MicromedicionForm)form;
        String sId = fMicro.getMicId4e();
        if (ids.length <= 0 || 
            (fMicro.getMicId4e() != null && ids.length > 0 && 
             "".equals(fMicro.getMicId4e()))) {
            MicromedicionDO doFilter = new MicromedicionDO();
            if (sId.indexOf("{") == -1)
                sId = "{MIC_ID=" + sId + "}";
            doFilter.buildPk(sId);
            lRet.add(Long.toString(doFilter.getMicId()));
        } else {
            for (int i = 0; i < ids.length; i++) {
                MicromedicionDO doFilter = new MicromedicionDO();
                try {
                    doFilter.buildPk(ids[i]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new SCAException("NO_ROW_SELECTED");
                }
                lRet.add(Long.toString(doFilter.getMicId()));
            }
        }
        return lRet;
    }

    protected int cancelaMasivas(List doList, HttpServletRequest request, 
                                 Connection conGlobal) throws SCAException, 
                                                              SQLException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                MicromedicionDO doRow = new MicromedicionDO();
                MicromedicionDO doFilter = (MicromedicionDO)it.next();
                UserSession user = getUser(request);
                Date dNow = new Date();
                doRow.setLastUpdateUser(user.getUserId());
                doRow.setLastUpdateDateTime(dNow);
                doRow.setStatus(Constants.CANCELADA);
                iRet = MicromedicionDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        return iRet;

    }

    /** Funcioón que limpia ciertos campos en la pantalla
     * @param form
     */
    private void LimpiarPantalla(FormBase form) {
        MicromedicionForm forma = (MicromedicionForm)form;
        forma.setAccId("");
        forma.setAxn("");
        forma.setDiametro("");
        forma.setTipoMedidor("");
        forma.setAnomaly("");
        forma.setCondicionamiento("");
        forma.setTarifa("");
        forma.setFechaRealizacionFinal("");
        forma.setFechaRealizacionInicial("");
    }
}
