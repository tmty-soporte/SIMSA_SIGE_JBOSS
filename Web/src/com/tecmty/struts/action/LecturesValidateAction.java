package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LecturesForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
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
public class LecturesValidateAction extends ActionBase {
    private static Log log = LogFactory.getLog(LecturesValidateAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * validateLectures : Muestra la pantalla Validacion de Lecturas en la cual se despliegan las lecturas anteriormente capturadas(archivo o manual) para
     *                    que el usuario pueda verificarlas y si es necesario modificarlas 
     * updateLectures   : Actualiza las lecturas que fueron modificadas en la pantalla Validacion de Lecturas         
     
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
                           Pager pager) throws IOException, ServletException {

        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        LecturesForm lForm = (LecturesForm)form;
        HttpSession sesion = request.getSession();
        sesion.setAttribute("bandModificarLectAnt", 
                            LecturesMngr.getBandLastLectureModify()); // Pone en sesión la bandera que indica si se podra o no modificar las lecturas anteriores
        if ("showDetails".equals(forma.getAxn())) {
            try {
                request.setAttribute("regs", (Object)LecturesMngr.getDetailCuentas(buildFilterDetails(forma)) );
            } catch (Exception e) {
                log.error("Error al obtener Detalles en Validacion de lecturas: " + e.getMessage());
                request.setAttribute("error","true");
            }
            sRet = "details";
        }
        if ("validateLectures".equals(forma.getAxn())) {
            List lRegs = new ArrayList();
            List lTmp = new ArrayList(); //Aqui se encuentran todas las lecturas del subsistema sector
            List lMuestraLista = 
                new ArrayList(); //Aqui se encuentran solo las lecturas que se mostraran en pantalla

            if (!LecturesMngr.getSubSecStatus(lForm.getSubsistema(), 
                                              lForm.getSector()).equals(Constants.VALIDACION_DE_LECTURAS)) {
                request.setAttribute("fueraPeriodo", 
                                     Constants.SUBSISTEMA + lForm.getSubsistema() + 
                                     Constants.SECTOR + lForm.getSector() + 
                                     Constants.FUERA_PERIODO + 
                                     Constants.VALIDACION_DE_LECTURAS);
            } else {
                try {
                    lRegs = 
                            LecturesDAO.getLecturesListVO(lForm.getSubsistema(), 
                                                          lForm.getSector()); //Aqui obtenemos la lista de lecturas por validar

                } catch (SCAException e) {
                    log.error(e.getMessage());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                }

                lTmp = LecturesMngr.generaLista(lRegs, request); //Aqui se genera la lista que se mostrara en pantalla

                if (lTmp.size() == 0)
                    request.setAttribute("sinLecturas", 
                                         Constants.SIN_LECTURAS_QUE_VALIDAR);

            }

            sesion.setAttribute("listaLecturas", (Object)lTmp);
            
            /*
            //Se quitan las lecturas que no son mayores a un consumo referencia
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                LecturesVO doTmp = (LecturesVO)i.next();
                if (--/*!doTmp.getTipoConsumo().equals("normal") &&* / 
                    doTmp.getLectConsumption() >= Long.parseLong(lForm.getConsumoReferencia()))
                    lMuestraLista.add(doTmp);
            }
             sesion.setAttribute("muestraListaLecturas", (Object)lMuestraLista);
            */
            
            //Se  muestran todas las lecturas 
            lMuestraLista = lTmp;
            sesion.setAttribute("muestraListaLecturas", (Object)lMuestraLista);

            pager.setPager(lMuestraLista);

            if (lMuestraLista.size() > 0)
                pager.setPageSize(lMuestraLista.size());
            else
                pager.setPageSize(1);
        }

        if ("updateLectures".equals(forma.getAxn())) {
            UserSession user = getUser(request);
            Connection con = null;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);

                List muestraListaLecturas = new ArrayList();
                muestraListaLecturas = 
                        (List)sesion.getAttribute("muestraListaLecturas");
                List listaLecturas = new ArrayList();
                listaLecturas = (List)sesion.getAttribute("listaLecturas");
                for (Enumeration en = request.getParameterNames(); 
                     en.hasMoreElements(); ) {
                    // Obtenemos el nombre de los objetos que contiene lecturesValidate.jsp
                    String sTemp = en.nextElement().toString();

                    LecturesMngr.validaLecturas(sTemp, muestraListaLecturas, forma, 
                                                user, con, request);
                    // con.commit();
                }
                //Aqui se actualiza el consumo de las lecturas que no se validaron en pantalla
                for (int i = listaLecturas.size() - 1; i >= 0; i--) {
                    LecturesDO doTmp = (LecturesDO)listaLecturas.get(i);
                    int equal = 0;
                    for (int j = 0; j < muestraListaLecturas.size(); j++) {

                        if (((LecturesDO)muestraListaLecturas.get(j)).getAccId() == doTmp.getAccId()){
                            equal++;
                        }
                    }
                    if (equal == 0) {
                        List lParams = new ArrayList();
                        Date dNow = new Timestamp(System.currentTimeMillis());
                        lParams.add(user.getUserId());
                        lParams.add(dNow);
                        if (doTmp.getLectStatus().equals(Constants.POR_VALIDAR)){
                            lParams.add(Constants.ACEPTADA);
                        }
                        else{
                            lParams.add(doTmp.getLectStatus());
                        }
                        lParams.add(new Double(doTmp.getLectConsumption()));
                        lParams.add(new Double(doTmp.getCorrectVolume()));
                        lParams.add(new Double(doTmp.getTotalEnergy()));
                        lParams.add(doTmp.getRNLog());
                        lParams.add(new Long(doTmp.getAccId()));
                        lParams.add(doTmp.getComercialCal());
                        lParams.add(new Long(doTmp.getSubId()));
                        lParams.add(new Long(doTmp.getSecId()));
                        
                        LecturesMngr.updateLectures(lParams, con);
                    }


                }
                //con.rollback();
                con.commit();
                

            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    log.fatal(ex.getMessage());
                }
            } finally {
                try {
                    con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
            lForm.setAxn("validateLectures");
            execute(mapping, form, request, response);

            if (sesion.getAttribute("currentPage") != null)
                pager.goPage(((Integer)sesion.getAttribute("currentPage")).intValue());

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

    protected int deleteMany(List doList, Connection conGlobal) {

        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
LecturesDAO.update((LecturesDO)doRow, (LecturesDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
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
            if (sesion.getAttribute("subsistemaLV") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaLV", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresLV") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresLV", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    private HashMap buildFilterDetails(FormBase form) throws SCAException {
        HashMap hmRet = new HashMap();
        List lTmp = new ArrayList();
        String sTmp = "";
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            LecturesVO doFilter = new LecturesVO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            if(i != 0)
                sTmp += ", ";
            sTmp += "?";
            lTmp.add(new Long(doFilter.getAccId()));
        }
        sTmp = "( " + sTmp + " )";
        hmRet.put("andAcc", sTmp);
        hmRet.put("params",(Object)lTmp);
        return hmRet;
    }
}
