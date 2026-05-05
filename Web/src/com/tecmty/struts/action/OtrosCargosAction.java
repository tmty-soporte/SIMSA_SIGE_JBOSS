package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.MovementsMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.OtrosCargosForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.DecimalFormat;
import java.text.NumberFormat;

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


public class OtrosCargosAction extends ActionBase {
    /**	Aqui es donde se define los axn (acciones) que se utilizaran los cuales se encuentran
     * 	aparte del framework. 
     *  
     * findAccount.- Es el axn encargado de buscar la cuenta solicitada por el usuario del sistema, posteriormente
     * pone el focus en el campo correspondiente.
     * 
     * findClient.- Es el axn encargado de buscar el cliente solicitado por el usuario del sistema, posteriormente
     * pone el focus en el campo correspondiente.
     * 
     * findRequest.- Es el axn encargado de buscar la solicitud pedida por el usuario del sistema, posteriormente
     * pone el focus en el campo correspondiente.
     * 
     * findFolio.- Es el axn encargado de buscar el folio solicitado por el usuario del sistema, posteriormente
     * pone el focus en el campo correspondiente.
     * 
     * calcular.- Es el axn encargado de buscar el concepto solicitado por el usuario del sistema,
     * si el concepto no se puede editar tanto en precio,cantidad,plazos y descuento automaticamente
     * se le carga el concepto solicitado.
     * 
     * addConcept.- Es el axn encargado de agregar conceptos solicitados por el cliente, agregando en dichos
     * conceptos el precio,cantidad,plazos y descuentos del concepto solicitado.
     * 
     * deleteRegs.- Es el axn encargado de eliminar los conceptos agregados por el usuario del sistema.
     * 
     * listaFinal.- Es el axn encargado de crear la lista de MovementsDO para después insertarlos en la 
     * tabla de Movements.
     * 
     * limpiar.- Es el axn encargado de limpiar los datos en pantalla.
     * 
     */
    private static

    Log log = LogFactory.getLog(OtrosCargosAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        OtrosCargosForm forma = (OtrosCargosForm)form;

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
            request.setAttribute("busquedaAccount", null);
            request.setAttribute("busquedaConcepto", null);
            HttpSession sesion = request.getSession();
            sesion.setAttribute("otroscargos.lista", null);
            request.setAttribute("limpiaLista", "limpiar");
            request.setAttribute("plazoprecio", null);
            request.setAttribute("grantotal", null);
            forma.setAccId("");
            forma.setConId("");
            forma.setCamposHabilita("false");
            forma.setTipoOpcion("cuenta");
            forma.setRadioOpcion("cuenta");
            forma.setActionRetOtrosCargos("");
            forma.setAxnRetOtrosCargos("");
            sesion.setAttribute("otroscargos.contElem", null);
            sesion.setAttribute("otroscargos.deshabilitaAccId", "1");
            sesion.setAttribute("micromedicion", null);
            forma.setTipoOpcionIva("siniva");
            forma.setRadioIva("siniva");
            request.setAttribute("cobrariva", "1");

        }

        if ("limpiar".equals(forma.getAxn())) {
            request.setAttribute("busquedaAccount", null);
            request.setAttribute("busquedaConcepto", null);
            HttpSession sesion = request.getSession();
            sesion.setAttribute("otroscargos.lista", null);
            request.setAttribute("limpiaLista", "limpiar");
            request.setAttribute("plazoprecio", null);
            request.setAttribute("grantotal", null);
            forma.setAccId("");
            forma.setConId("");
            if ("cliente".equals(forma.getRadioOpcion())) {
                forma.setTipoOpcion("cliente");
                request.setAttribute("cobrariva", 
                                     "0"); //es para visualizar o no el cobro del iva (solo aplica a folios) 1 = cuenta , 0 = Folio o Cliente
                forma.setTipoOpcionIva("siniva");
                forma.setRadioIva("siniva");
                request.setAttribute("habilitaiva", "1");
            } else {
                forma.setTipoOpcion("cuenta");
                request.setAttribute("cobrariva", "1");
            }
            forma.setCamposHabilita("false");
            //forma.setActionRetOtrosCargos("");
            //forma.setAxnRetOtrosCargos("");
            if (!forma.getActionRetOtrosCargos().equals(""))
                request.setAttribute("quitarSalir", "salir");
            sesion.setAttribute("otroscargos.contElem", null);
            sesion.setAttribute("otroscargos.deshabilitaAccId", "1");
            forma.setTipoOpcionIva("coniva");
        }
        if ("findAccount".equals(forma.getAxn())) {
            HttpSession sesion = request.getSession();
            forma.setTipoOpcion("cuenta");
            forma.setRadioOpcion("cuenta");
            request.setAttribute("cobrariva", "1");
            List lCue = findCuenta(buildFilterForFindCuenta(forma));
            if (lCue.size() != 0) {
                request.setAttribute("busquedaAccount", lCue.get(0));
                sesion.setAttribute("otroscargos.deshabilitaAccId", "0");
                if (!"iniciaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos")))
                    sesion.setAttribute("flujo.otroscargos", 
                                        "iniciaflujo.otroscargos");
                forma.setCamposHabilita("true");
            } else {
                forma.setConId("");
                forma.setCamposHabilita("false");
                sesion.setAttribute("otroscargos.deshabilitaAccId", "1");
            }
            forma.setConId("");

            request.setAttribute("busquedaConcepto", null);
            request.setAttribute("plazoprecio", null);
            sesion.setAttribute("otroscargos.lista", null);
            request.setAttribute("limpiaLista", "limpiar");
            //el siguiente if lo unico que valida es de si en la pantalla de otros cargos unicamente se va a desplejar el campo cuenta
            //si vengo de algun lado no importando el origen
            if ("micromedicion.do".equals(forma.getActionRetOtrosCargos()) || 
                "generacionContrato.do?folId=".equals(forma.getActionRetOtrosCargos()))
                sesion.setAttribute("micromedicion", "OK");
            if (!forma.getActionRetOtrosCargos().equals(""))
                request.setAttribute("quitarSalir", "salir");
            sRet = "success";
        }
        if ("findClient".equals(forma.getAxn())) {
            HttpSession sesion = request.getSession();
            forma.setTipoOpcion("cliente");
            forma.setRadioOpcion("cliente");
            request.setAttribute("cobrariva", "0");
            forma.setTipoOpcionIva("siniva");
            forma.setRadioIva("siniva");
            request.setAttribute("habilitaiva", "1");
            List clnTmp = 
                findCliente(ServiciosMngr.buildFilterForFindCliente(forma));
            if (clnTmp.size() != 0) {
                request.setAttribute("busquedaAccount", clnTmp.get(0));
                forma.setCamposHabilita("true");
                if (!"iniciaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos")))
                    sesion.setAttribute("flujo.otroscargos", 
                                        "iniciaflujo.otroscargos");
                sesion.setAttribute("otroscargos.deshabilitaAccId", "0");
            } else {
                forma.setConId("");
                forma.setCamposHabilita("false");
                sesion.setAttribute("otroscargos.deshabilitaAccId", "1");
            }
            forma.setConId("");

            request.setAttribute("busquedaConcepto", null);
            request.setAttribute("plazoprecio", null);

            List lTmp = new ArrayList();
            if ((List)sesion.getAttribute("otroscargos.lista") != null)
                lTmp = (List)sesion.getAttribute("otroscargos.lista");
            lTmp = null;
            sesion.setAttribute("otroscargos.lista", (Object)lTmp);
            request.setAttribute("limpiaLista", "limpiar");
            if (!forma.getActionRetOtrosCargos().equals(""))
                request.setAttribute("quitarSalir", "salir");

            sRet = "success";
        }

        if ("findRequest".equals(forma.getAxn())) {
            HttpSession sesion = request.getSession();
            forma.setTipoOpcion("folio");
            forma.setRadioOpcion("folio");
            request.setAttribute("cobrariva", "0");
            forma.setTipoOpcionIva("siniva");
            forma.setRadioIva("siniva");
            request.setAttribute("habilitaiva", "1");
            String reqStatus = "";
            List reqTmp = findRequest(buildFilterForFindRequest(forma));
            for (Iterator i = reqTmp.iterator(); i.hasNext(); ) {
                RequestDO doReq = (RequestDO)i.next();
                reqStatus = doReq.getReqStatus();
                forma.setFolId(String.valueOf(doReq.getFolId()));
            } //FIXME
            if (Constants.STATUS_LOCALIZACION_ASIGNADA.equals(reqStatus) || 
                Constants.STATUS_CON_RESULTADO.equals(reqStatus)) {
                forma.setValidStatus("ok");
                forma.setAxn("findFolio");
                if (!"iniciaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos")))
                    sesion.setAttribute("flujo.otroscargos", 
                                        "iniciaflujo.otroscargos");
            } else {
                forma.setAxn("");
                forma.setValidStatus("regresar");
            }
        }

        if ("findFolio".equals(forma.getAxn())) {
            forma.setTipoOpcion("folio");
            forma.setRadioOpcion("folio");
            request.setAttribute("cobrariva", "0");
            forma.setTipoOpcionIva("siniva");
            forma.setRadioIva("siniva");
            request.setAttribute("habilitaiva", "1");
            List folTmp;
            folTmp = findFolio(buildFilterForFindClnFol(forma));
            if (folTmp.size() != 0) {
                request.setAttribute("contratosFolio", folTmp.get(0));
                forma.setCamposHabilita("true");
            } else {
                forma.setConId("");
                forma.setCamposHabilita("false");
            }
            forma.setConId("");

            request.setAttribute("busquedaConcepto", null);
            request.setAttribute("plazoprecio", null);
            HttpSession sesion = request.getSession();
            List lTmp = new ArrayList();
            if ((List)sesion.getAttribute("otroscargos.lista") != null)
                lTmp = (List)sesion.getAttribute("otroscargos.lista");
            lTmp = null;
            sesion.setAttribute("otroscargos.lista", (Object)lTmp);
            request.setAttribute("limpiaLista", "limpiar");
            if (!forma.getActionRetOtrosCargos().equals(""))
                request.setAttribute("quitarSalir", "salir");
            sRet = "success";
        }
        if ("calcular".equals(forma.getAxn())) {
            HttpSession sesion = request.getSession();
            if ("terminaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos"))) {
                forma.setAxn("");
                execute(mapping, form, request, response);
            } else
                sRet = calcula(forma, request);
        }
        if ("addConcept".equals(forma.getAxn())) {
            HttpSession sesion = request.getSession();
            if ("terminaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos"))) {
                forma.setAxn("");
                execute(mapping, form, request, response);
            } else
                sRet = addConcept(forma, request);
        }
        if ("deleteRegs".equals(forma.getAxn())) {
            sRet = deleteRegs(forma, request);
        }
        if ("listaFinal".equals(forma.getAxn())) {
            sRet = listaFinal(forma, request, mapping);
        }
        if ("guardaForma".equals(forma.getAxn())) {
            forma.setAxn("");
            sRet = "success";
        }
        return sRet;
    }

    /**Funcion Encargada de insertar un registro en la tabla de Folios
     * 
     * @param conGlobal es el objeto que tiene la conexión
     * @return regresa 1 o 0 segun se pudo o no realizar la inserción
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    protected

    int insert(DataObject doRow, Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = FoliosDAO.insert((FoliosDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;

    }

    /**Funcion declarada debido a que hereda de ActionBase y es abstracta por default 
     * regresa 0
     * @param doList
     * @param conGlobal
     * @return 0
     * @throws com.tecmty.SCAException
     */
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {

        return 0;
    }


    /**Funcion declarada debido a que hereda de ActionBase y es abstracta por default 
     * regresa 0
     * @param doRow
     * @param doFilter
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException
     */
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Funcion declarada debido a que hereda de ActionBase y es abstracta por default 
     * regresa 0
     * @param doFilter
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException
     */
    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    /**Funcion declarada debido a que hereda de ActionBase y es abstracta por default 
     * regresa null
     * @param doFilter
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException
     */
    protected

    List find(DataObject doFilter, Connection conGlobal) throws SCAException {

        return null;
    }


    /**Funcion Encargada de realizar una consulta en la tabla de Request para obtener los datos solicitados
     * regresa una lista con la información solicitada
     * @param doFilter es el objeto que contiene el filtrado de consulta
     * @return regresa una lista con la información solicitada
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    protected List findRequest(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        try {
            List lTmp = 
                RequestDAO.select((RequestDO)doFilter, (RequestDO)doFilter, 
                                  null);
            if (lTmp != null)
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    //RequestDO)i.next();
                    lRet.add(i.next());
                }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }


    /**Función encargada de encontrar un folio
     * 
     * @param doFilter es el objeto que contiene el filtrado de busqueda
     * @return regresa una lista con los elementos de busqueda solicitados
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    protected List findFolio(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        try {
            List lTmp = ServiciosMngr.getClientsName((FoliosDO)doFilter);
            if (lTmp != null)
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    lRet.add(ClientsDO.buildFromDO((HashMap)i.next()));
                }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }


    /**Función encargada de encontrar la cuenta solicitada por el usuario
     * @param doFilter .- Es el objeto que tiene el filtrado de la cuenta solicitada
     * @return regresa una lista de los registros encontrados para dicha cuenta
     * @throws com.tecmty.SCAException si no se manda una cuenta valida manda la exepción
     */
    protected List findCuenta(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = null;
        try {
            lTmp = ServiciosMngr.getCuenta((ServiciosVO)doFilter, "acc_id");
            if (lTmp != null) {
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    /**Funcion encargada de encontrar el cliente solicitado por el actor
     * @param doFilter
     * @return
     * @throws com.tecmty.SCAException
     */
    protected List findCliente(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        try {
            List lTmp = 
                ServiciosMngr.getServiciosClienteVO((ServiciosVO)doFilter, 
                                                    "CLN_ID");
            if (lTmp != null)
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
                }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }


    /**Función encargada de encontrar el concepto solicitado por el usuario
     * @return regresa una lista de los registros encontrados para dicho concepto
     * @throws com.tecmty.SCAException si no se manda un concepto valido manda una exepción
     */
    protected

    List findConcept(OtrosCargosForm forma, String tipoOp, 
                     String tipoIva) throws SCAException {
        List lTmp = null;
        List lRet = new ArrayList();

        try {

            if ("cuenta".equals(tipoOp) && !"".equals(forma.getConId()))
                lTmp = 
ServiciosMngr.getConcepto(Long.parseLong(forma.getConId()), 
                          MovementsDAO.getRanId(Constants.UNICO), 
                          Long.parseLong(forma.getAccId()));
            else {
                if ("cliente".equals(tipoOp) && 
                    !"".equals(forma.getConId())) { //aqui se movio para lo del cobro de iva en folios
                    Date dPeriod = new Date();
                    ///
                    long rteId = 0;
                    //String tipoCliente = ServiciosMngr.getTipoCliente(Long.parseLong(forma.getAccId()));

                    if ("siniva".equals(tipoIva))
                        rteId = Constants.FOLIO_SIN_IVA;
                    else
                        rteId = Constants.FOLIO_CON_IVA;
                    ///
                    if (!"".equals(forma.getConId()))
                        lTmp = 
ServiciosMngr.getConceptoCliente(Long.parseLong(forma.getConId()), 
                                 MovementsDAO.getRanId(Constants.UNICO), rteId, 
                                 Constants.COMERCIAL_CALENDAR_FORMAT.format(dPeriod));
                } else {
                    if ("folio".equals(tipoOp) && 
                        !"".equals(forma.getConId())) {
                        //long clnId = 
                        // ServiciosMngr.getCliente(Long.parseLong(forma.getFolId()));
                        Date dPeriod = new Date();

                        long rteId = 0;
                        //String tipoCliente = 
                        //ServiciosMngr.getTipoCliente(clnId);
                        if ("siniva".equals(tipoIva))
                            rteId = Constants.FOLIO_SIN_IVA;
                        else
                            rteId = Constants.FOLIO_CON_IVA;

                        if (!"".equals(forma.getConId()))
                            lTmp = 
ServiciosMngr.getConceptoCliente(Long.parseLong(forma.getConId()), 
                                 MovementsDAO.getRanId(Constants.UNICO), rteId, 
                                 Constants.COMERCIAL_CALENDAR_FORMAT.format(dPeriod));
                    }
                }
            }
            if (lTmp != null) {
                for (Iterator i = lTmp.iterator(); i.hasNext(); )
                    lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }


    /**Funcion declarada debido a que hereda de ActionBase y es abstracta por default 
     * regresa null
     * @param doFilter
     * @return
     * @throws com.tecmty.SCAException
     */
    protected List findMovement(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        try {
            List lTmp = 
                MovementsDAO.select((MovementsDO)doFilter, (MovementsDO)doFilter, 
                                    null);
            if (lTmp != null)
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    //RequestDO)i.next();
                    lRet.add(i.next());
                }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    /**Función declarada debido a que hereda del ActionBase, por default regresa null
     * @param form
     * @param request
     * @return
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {

        return null;
    }

    /**Función encargada de construir una lista con los elementos seleccionados para ser eliminados
     * @param form recibe la forma para verificar cuales casillas estan seleccionadas
     * @return regresa una lista con los elementos seleccionados para ser eliminados
     */
    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            lRet.add(ids[i]);
        }
        return lRet;
    }


    /**Función declarada debido a que hereda del ActionBase, por default regresa null
     * @param form
     * @param request
     * @return
     * @throws com.tecmty.SCAException
     */
    protected

    DataObject buildFilterForFind(FormBase form, 
                                  HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Función declarada debido a que hereda del ActionBase, por default regresa null
     * @param form
     * @return
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForFindClnFol(FormBase form) throws SCAException {
        OtrosCargosForm forma = (OtrosCargosForm)form;
        FoliosDO doRow = new FoliosDO();
        String sTmp = null;

        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));

        return doRow;
    }

    /**Función declarada debido a que hereda del ActionBase, por default regresa null
     * @param form
     * @return
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForFindRequest(FormBase form) throws SCAException {
        OtrosCargosForm forma = (OtrosCargosForm)form;
        RequestDO doRow = new RequestDO();
        String sTmp = null;

        if ((sTmp = forma.getReqId()) != null && sTmp.length() != 0)
            doRow.setReqId(Long.parseLong(sTmp));

        return doRow;
    }

    /**Funcion encargada de realizar un filtrado en la busqueda de la cuenta
     * @param form recibe la forma para tomar la cuenta de la misma
     * @return regresa un ServiciosVO con el filtrado que se va a realizar
     * @throws com.tecmty.SCAException si la cuenta no es correcta manda la exepcion
     */
    protected DataObject buildFilterForFindCuenta(FormBase form) throws SCAException {
        OtrosCargosForm forma = (OtrosCargosForm)form;
        ServiciosVO doRow = new ServiciosVO();
        String sTmp = null;

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));

        return doRow;
    }


    /**Función declarada debido a que hereda del ActionBase, por default regresa null
     * @param form
     * @return
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForFindMovement(FormBase form) throws SCAException {
        OtrosCargosForm forma = (OtrosCargosForm)form;
        MovementsDO doRow = new MovementsDO();
        String sTmp = null;

        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getConId()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));

        return doRow;
    }


    /**Función encargada de construir un registro para insertarse en folios
     * @param form es el objeto de donde se toman los datos
     * @param request
     * @return regresa un DataObject con el registro formado
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto se manda una exepcion
     */
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        OtrosCargosForm forma = (OtrosCargosForm)form;
        FoliosDO fRow = new FoliosDO();
        fRow.setClnId(Long.parseLong(forma.getAccId()));
        try {
            fRow.setFolId(FoliosDAO.getFolioID());
            ((OtrosCargosForm)form).setFolId(Long.toString(fRow.getFolId()));
            fRow.setFolReqType(Constants.REQ_TYPE_GENERAL);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return fRow;
    }

    /**Función declarada porque hereda del ActionBase, regresa por default un null
     * @param form
     * @param request
     * @return
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Función declarada porque hereda del ActionBase, regresa por default un null
     * @param form
     * @param request
     * @return
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Función declarada porque hereda del ActionBase, no regresa ningun valor
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    /** Funcion encargada de regresar una lista con los elementos seleccionados eliminados para posteriormente guardarlo en la sesion
     * @param lTmp Es la lista actual sin los elementos eliminados
     * @param doList Es la lista con los elementos que se van a eliminar
     * @return
     */
    protected List deleteItems(List lTmp, List doList) {
        for (Iterator iterator = doList.iterator(); iterator.hasNext(); ) {
            long cuenta = Long.parseLong(iterator.next().toString());
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                ServiciosVO doTmp = (ServiciosVO)i.next();
                if (doTmp.getIndexTemp() == cuenta) {
                    i.remove();
                }
            }
        }
        return lTmp;
    }

    /**Función encargada de obtener los datos respectivos de un concepto que se va a agregar si cumple con ciertos requisitos
     * agrega dicho concepto a la cuenta
     * @param forma es el objeto de donde se toman los datos
     * @param request
     * @return regresa una cadena de la página que se va a mostrar
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto se manda una exepción
     */
    private String calcula(OtrosCargosForm forma, 
                           HttpServletRequest request) throws SCAException {

        long congModule = 0;
        try {
            if (!"".equals(forma.getConId()))
                congModule = 
                        MovementsDAO.getCongModule(Long.parseLong(forma.getConId()));

            double precio = 0;
            long plazo = 0;
            //double descuento = 0;
            double poriva = 0;
            double poriva2 = 0;
            double poriva3 = 0;
            long flagPrecio = 0;
            double flagCantidad = 0;
            long flagPlazo = 0;
            //long flagDescuento = 0;
            ServiciosVO doRow = new ServiciosVO();

            //para poner la cuenta
            String tipo = forma.getTipoOpcion();
            if (tipo.equals("cuenta")) {
                List lfindCue = findCuenta(buildFilterForFindCuenta(forma));
                if (lfindCue.size() != 0) {
                    request.setAttribute("busquedaAccount", lfindCue.get(0));
                }
            } else if (tipo.equals("cliente")) {
                List clnTmp = 
                    findCliente(ServiciosMngr.buildFilterForFindCliente(forma));
                if (clnTmp.size() != 0) {
                    request.setAttribute("busquedaAccount", clnTmp.get(0));
                }
            } else if (tipo.equals("folio")) {
                List folTmp = findFolio(buildFilterForFindClnFol(forma));
                if (folTmp.size() != 0) {
                    request.setAttribute("contratosFolio", folTmp.get(0));
                }
            }
            //termina para poner la cuenta  

            //para poner el concepto
            List lCon = new ArrayList();
            String concepto = null;
            if (tipo.equals("cuenta")) {
                request.setAttribute("cobrariva", "1");
                lCon = findConcept(forma, "cuenta", "");
                if (lCon.size() != 0 && 
                    congModule == Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS)) {
                    request.setAttribute("busquedaConcepto", lCon.get(0));
                    forma.setCamposHabilita("false");
                    forma.setFocusHabilita("true");
                } else {
                    forma.setCamposHabilita("true");
                    forma.setFocusHabilita("false");
                    forma.setConId("");
                }
            } else if (tipo.equals("cliente")) {
                request.setAttribute("cobrariva", "0");
                lCon = findConcept(forma, "cliente", forma.getRadioIva());
                if (lCon.size() != 0 && 
                    congModule == Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS)) {
                    request.setAttribute("busquedaConcepto", lCon.get(0));
                    forma.setCamposHabilita("false");
                    forma.setFocusHabilita("true");
                } else {
                    forma.setCamposHabilita("true");
                    forma.setFocusHabilita("false");
                    forma.setConId("");
                }
            } else if (tipo.equals("folio")) {
                request.setAttribute("cobrariva", "0");
                int agregaCon = 0;
                HttpSession sesion = request.getSession();
                if (sesion.getAttribute("otroscargos.lista") != null) {
                    List lServ = 
                        (List)sesion.getAttribute("otroscargos.lista");
                    ServiciosVO servRow = new ServiciosVO();
                    for (Iterator j = lServ.iterator(); j.hasNext(); ) {
                        servRow = (ServiciosVO)j.next();
                        if (!"".equals(forma.getConId())) {
                            if (servRow.getConId() == 
                                Long.parseLong(forma.getConId())) {
                                agregaCon = 1;
                                request.setAttribute("otroscargos.conceptoexistente", 
                                                     forma.getConId());
                            }
                        }
                    }
                }
                List movTmp = findMovement(buildFilterForFindMovement(forma));
                if (movTmp.size() >= 1) {
                    agregaCon = 1;
                    if (!"".equals(forma.getConId()))
                        request.setAttribute("otroscargos.conceptoexistente", 
                                             forma.getConId());

                }
                if (agregaCon == 0) {
                    lCon = findConcept(forma, "folio", forma.getRadioIva());
                    if (lCon.size() != 0 && 
                        congModule == Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS)) {
                        request.setAttribute("busquedaConcepto", lCon.get(0));
                    }
                }
            }
            for (Iterator i = lCon.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                precio = doRow.getPrice();
                plazo = doRow.getTerm();
                //descuento = doRow.getDescuento();
                poriva = doRow.getPercentTax1();
                poriva2 = doRow.getPercentTax2();
                poriva3 = doRow.getPercentTax3();
                flagPrecio = doRow.getFlagPrice();
                flagCantidad = doRow.getFlagQuantity();
                flagPlazo = doRow.getFlagTerm();
                //flagDescuento = doRow.getFlagDiscount();
                concepto = doRow.getConDescription();
            }

            if (flagPrecio == 1) {
                forma.setValPrecioAbajo(Double.toString(precio));
                forma.setPrecio(Double.toString(precio));
            }
            if (flagCantidad == 1)
                forma.setCantidad("1");
            else
                doRow.setCantidad(1);
            if (flagPlazo == 1)
                forma.setPlazos(Long.toString(plazo));
            /*if (flagDescuento == 1)
	            forma.setDescuento("0");*/
            else
                doRow.setDescuento(0);

            //termina para poner el concepto 
            List lTmp = new ArrayList();
            HttpSession sesion = request.getSession();
            if ((List)sesion.getAttribute("otroscargos.lista") != null)
                lTmp = (List)sesion.getAttribute("otroscargos.lista");
            double gTotal = 0;

            if /*&&
	            flagDescuento == 0*/(flagPrecio == 0 && flagCantidad == 0 && 
                                         flagPlazo == 0 && lCon.size() != 0 && 
                                         congModule == 
                                         Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS)) {
                sesion = request.getSession();
                if (!"iniciaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos")))
                    sesion.setAttribute("flujo.otroscargos", 
                                        "iniciaflujo.otroscargos");

                if ((List)sesion.getAttribute("otroscargos.lista") != null)
                    lTmp = (List)sesion.getAttribute("otroscargos.lista");

                doRow.setConId(doRow.getConId());
                doRow.setConDescription(concepto); //(1)
                doRow.setCantidad(1); //(2)
                doRow.setTerm(plazo); //(3)
                doRow.setPrice(precio); //(4)
                //doRow.setDescuento(descuento); //(5)

                /*double desc =
	    (doRow.getCantidad() * doRow.getPrice())  * (doRow.getDescuento() / 100);*/
                double tot = 
                    (doRow.getCantidad() * doRow.getPrice()); /*- desc*/
                double iva = tot * (poriva / 100);
                double subtotal = tot + iva;
                doRow.setAmountTax1(iva); //(7)

                ///7b

                /*desc =
	       (doRow.getCantidad() * doRow.getPrice()) * (doRow.getDescuento() / 100);*/
                tot = (doRow.getCantidad() * doRow.getPrice()); /*- desc;*/
                iva = tot * (poriva2 / 100);
                subtotal = tot + iva;
                doRow.setAmountTax2(iva);

                ///7b

                ///7c

                /*desc =
	       (doRow.getCantidad() * doRow.getPrice()) * (doRow.getDescuento() / 100);*/
                tot = (doRow.getCantidad() * doRow.getPrice()); /*- desc*/
                iva = tot * (poriva3 / 100);
                subtotal = tot + iva;
                doRow.setAmountTax3(iva);

                ///7c
                doRow.setSubtotal(subtotal + doRow.getAmountTax1()); //(8)
                doRow.setTotal(doRow.getTotal() + doRow.getSubtotal());
                lTmp.add(doRow);
                request.setAttribute("habilitaiva", "0");
                //para poner el total
                double total = 0;
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    doRow = (ServiciosVO)i.next();
                    total += doRow.getSubtotal();
                }
                doRow.setTotal(total);
                request.setAttribute("grantotal", 
                                     Constants.CURRENCY_FORMAT.format(total));
                //termina para poner el total
                forma.setCamposHabilita("true");
                forma.setFocusHabilita("false");
                forma.setConId("");
                int contElem = 0;
                if (sesion.getAttribute("otroscargos.contElem") == null)
                    contElem = 1;
                else
                    contElem = 
                            (Integer.parseInt(sesion.getAttribute("otroscargos.contElem").toString()) + 
                             1);
                sesion.setAttribute("otroscargos.contElem", 
                                    Integer.toString(contElem));
                doRow.setIndexTemp(contElem);
                sesion.setAttribute("otroscargos.lista", (Object)lTmp);
            }

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                gTotal += doRow.getSubtotal();
            }
            request.setAttribute("grantotal", 
                                 Constants.CURRENCY_FORMAT.format(gTotal));
            if (lTmp.size() == 0) {
                request.setAttribute("limpiaLista", "limpiar");
                if (lCon.size() > 0 && 
                    congModule == Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS))
                    request.setAttribute("habilitaiva", "0");
                else
                    request.setAttribute("habilitaiva", "1");
            } else
                request.setAttribute("habilitaiva", "0");

            String sActionRetOtrosCargos = forma.getActionRetOtrosCargos();
            if (!sActionRetOtrosCargos.equals(""))
                request.setAttribute("quitarSalir", "salir");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return "success";
    }

    /**Función encargada de agregar un concepto que se le va a agregar a una cuenta, cliente o folio
     * @param forma es el objeto de donde se toman los datos
     * @param request
     * @return regresa una cadena de la página que se va a mostrar
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    private String addConcept(OtrosCargosForm forma, 
                              HttpServletRequest request) throws SCAException {

        try {
            HttpSession sesion = request.getSession();

            if (!"iniciaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos")))
                sesion.setAttribute("flujo.otroscargos", 
                                    "iniciaflujo.otroscargos");


            long congModule = 
                MovementsDAO.getCongModule(Long.parseLong(forma.getConId()));

            //para poner el concepto
            String tipo = forma.getTipoOpcion();
            double flagCantidad = 0;
            //long flagDescuento = 0;
            double poriva = 0;
            double poriva2 = 0;
            double poriva3 = 0;
            ServiciosVO doRow = new ServiciosVO();
            if (tipo.equals("cuenta")) {
                List lfindCue = findCuenta(buildFilterForFindCuenta(forma));
                if (lfindCue.size() != 0) {
                    request.setAttribute("busquedaAccount", lfindCue.get(0));
                }
            } else if (tipo.equals("cliente")) {
                List clnTmp = 
                    findCliente(ServiciosMngr.buildFilterForFindCliente(forma));
                if (clnTmp.size() != 0) {
                    request.setAttribute("busquedaAccount", clnTmp.get(0));
                }
            } else if (tipo.equals("folio")) {
                List folTmp = findFolio(buildFilterForFindClnFol(forma));
                if (folTmp.size() != 0) {
                    request.setAttribute("contratosFolio", folTmp.get(0));
                }
            }
            //termina para poner la cuenta  

            //para poner el concepto
            List lCon = new ArrayList();
            int agregaCon = 0;
            String concepto = null;
            if (tipo.equals("cuenta")) {
                request.setAttribute("cobrariva", "1");
                lCon = findConcept(forma, "cuenta", "");
                if (lCon.size() != 0 && 
                    congModule == Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS)) {
                    // request.setAttribute("busquedaConcepto", lCon.get(0));
                }
            } else if (tipo.equals("cliente")) {
                request.setAttribute("cobrariva", "0");
                lCon = findConcept(forma, "cliente", forma.getRadioIva());
                if (lCon.size() != 0 && 
                    congModule == Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS)) {
                    // request.setAttribute("busquedaConcepto", lCon.get(0));
                }
            } else if (tipo.equals("folio")) {

                request.setAttribute("cobrariva", "0");
                if (sesion.getAttribute("otroscargos.lista") != null) {
                    List lServ = 
                        (List)sesion.getAttribute("otroscargos.lista");
                    ServiciosVO servRow = new ServiciosVO();
                    for (Iterator j = lServ.iterator(); j.hasNext(); ) {
                        servRow = (ServiciosVO)j.next();
                        if (servRow.getConId() == 
                            Long.parseLong(forma.getConId())) {
                            agregaCon = 1;
                            request.setAttribute("otroscargos.conceptoexistente", 
                                                 forma.getConId());
                        }
                    }
                }
                List movTmp = findMovement(buildFilterForFindMovement(forma));
                if (movTmp.size() >= 1) {
                    agregaCon = 1;
                    request.setAttribute("otroscargos.conceptoexistente", 
                                         forma.getConId());

                }
                if (agregaCon == 0) {
                    lCon = findConcept(forma, "folio", forma.getRadioIva());
                    if (lCon.size() != 0 && 
                        congModule == Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS)) {
                        //  request.setAttribute("busquedaConcepto", lCon.get(0));
                    }
                }
            }
            for (Iterator i = lCon.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                poriva = doRow.getPercentTax1();
                poriva2 = doRow.getPercentTax2();
                poriva3 = doRow.getPercentTax3();
                flagCantidad = doRow.getFlagQuantity();
                // flagDescuento = doRow.getFlagDiscount();
                concepto = doRow.getConDescription();
            }

            if (flagCantidad == 0)
                doRow.setCantidad(1);
            /*if (flagDescuento == 0)
				doRow.setDescuento(0);*/

            //para no perder la cuenta
            if (tipo.equals("cuenta")) {
                List lfindCue = findCuenta(buildFilterForFindCuenta(forma));
                if (lfindCue.size() != 0) {
                    request.setAttribute("busquedaAccount", lfindCue.get(0));
                }
            } else if (tipo.equals("cliente")) {
                List clnTmp = 
                    findCliente(ServiciosMngr.buildFilterForFindCliente(forma));
                if (clnTmp.size() != 0) {
                    request.setAttribute("busquedaAccount", clnTmp.get(0));
                }
            } else if (tipo.equals("folio")) {
                List folTmp = findFolio(buildFilterForFindClnFol(forma));
                if (folTmp.size() != 0) {
                    request.setAttribute("contratosFolio", folTmp.get(0));
                }
            }
            //termina para no perder la cuenta

            List lTmp = new ArrayList();

            if (sesion.getAttribute("otroscargos.lista") != null)
                lTmp = (List)sesion.getAttribute("otroscargos.lista");

            doRow.setConId(doRow.getConId());
            doRow.setConDescription(concepto); //(1)
            ///2
            if (forma.getCanBand().equals("1"))
                doRow.setCantidad(doRow.getCantidad()); //(2)
            else
                doRow.setCantidad(Double.parseDouble(forma.getCantidad())); //(2)
            ///2

            ///3
            if (forma.getPlaBand().equals("1"))
                doRow.setTerm(doRow.getTerm()); //(3)
            else
                doRow.setTerm(Long.parseLong(forma.getPlazos())); //(3)
            ///3

            ///4
            if (forma.getPreBand().equals("1"))
                doRow.setPrice(doRow.getPrice()); //(4)
            else {
                doRow.setPrice(Double.parseDouble(forma.getPrecio())); //(4)
            }
            ///4

            ///5
            /*			if (forma.getDesBand().equals("1"))
				doRow.setDescuento(doRow.getDescuento()); //(5)
			else
				doRow.setDescuento(Double.parseDouble(forma.getDescuento()));  DESCUENTO*/ //(5)
            ///5

            ///7
            //double desc = 
            //			 (doRow.getCantidad() * doRow.getPrice()) * (doRow.getDescuento() / 
            //														 100);
            double tot = (doRow.getCantidad() * doRow.getPrice()); //- desc;
            double iva = tot * (poriva / 100);
            double subtotal = tot + iva;
            doRow.setAmountTax1(iva);
            ///7

            ///7b

            //desc = 
            //(doRow.getCantidad() * doRow.getPrice()) * (doRow.getDescuento() / 100);
            tot = (doRow.getCantidad() * doRow.getPrice()); //- desc;
            iva = tot * (poriva2 / 100);
            subtotal = tot + iva;
            doRow.setAmountTax2(iva);

            ///7b

            ///7c

            //desc = 
            //(doRow.getCantidad() * doRow.getPrice()) * (doRow.getDescuento() / 100);
            tot = (doRow.getCantidad() * doRow.getPrice()); //- desc;
            iva = tot * (poriva3 / 100);
            subtotal = tot + iva;
            doRow.setAmountTax3(iva);

            ///7c

            ///8 
            doRow.setSubtotal(subtotal + doRow.getAmountTax1());
            ///8


            if (congModule == 
                Long.parseLong(Constants.CONG_MODULE_OTROS_CARGOS) && 
                agregaCon == 0) {
                lTmp.add(doRow);
                forma.setCamposHabilita("true");
                forma.setFocusHabilita("false");
                forma.setConId("");
            }


            //para poner el total
            double total = 0;
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                total += doRow.getSubtotal();
            }
            doRow.setTotal(total);
            request.setAttribute("grantotal", 
                                 Constants.CURRENCY_FORMAT.format(total));
            //termina para poner el total
            int contElem = 0;
            if (sesion.getAttribute("otroscargos.contElem") == null)
                contElem = 1;
            else
                contElem = 
                        (Integer.parseInt(sesion.getAttribute("otroscargos.contElem").toString()) + 
                         1);
            sesion.setAttribute("otroscargos.contElem", 
                                Integer.toString(contElem));
            doRow.setIndexTemp(contElem);
            sesion.setAttribute("otroscargos.lista", (Object)lTmp);

            if (lTmp.size() == 0) {
                request.setAttribute("limpiaLista", "limpiar");
                request.setAttribute("habilitaiva", "1");
            } else
                request.setAttribute("habilitaiva", "0");


            if (!forma.getActionRetOtrosCargos().equals(""))
                request.setAttribute("quitarSalir", "salir");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return "success";
    }

    /**Función encargada de eliminar conceptos que por error se agregaron a la cuenta
     * @param forma es el objeto de donde se toman los datos
     * @param request
     * @return regresa una cadena de la pagina que se va a mostrar
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    private String deleteRegs(OtrosCargosForm forma, 
                              HttpServletRequest request) throws SCAException {
        forma.setCamposHabilita("false");
        ServiciosVO doRow = new ServiciosVO();
        List lTmp = new ArrayList();
        HttpSession sesion = request.getSession();
        try {
            if ((List)sesion.getAttribute("otroscargos.lista") != null)
                lTmp = (List)sesion.getAttribute("otroscargos.lista");
            /*double precio = 0;
			long plazo = 0;
			long flagPrecio = 0;
			long flagCantidad = 0;
			long flagPlazo = 0;
			//long flagDescuento = 0;
			double poriva = 0;
			double poriva2 = 0;
			double poriva3 = 0;*/
            NumberFormat df = NumberFormat.getInstance();
            DecimalFormat nf = (DecimalFormat)df;
            nf.applyPattern("$#,###.##");
            nf.setMaximumFractionDigits(2);
            nf.setMinimumFractionDigits(2);
            nf.setMinimumIntegerDigits(0);
            nf.setMaximumIntegerDigits(9);
            String tipo = forma.getTipoOpcion();
            if (tipo.equals("cuenta")) {
                request.setAttribute("cobrariva", "1");
                List lfindCue = findCuenta(buildFilterForFindCuenta(forma));
                if (lfindCue.size() != 0) {
                    request.setAttribute("busquedaAccount", lfindCue.get(0));
                }
            } else if (tipo.equals("cliente")) {
                request.setAttribute("cobrariva", "0");
                List clnTmp = 
                    findCliente(ServiciosMngr.buildFilterForFindCliente(forma));
                if (clnTmp.size() != 0) {
                    request.setAttribute("busquedaAccount", clnTmp.get(0));
                }
            } else if (tipo.equals("folio")) {
                request.setAttribute("cobrariva", "0");
                List folTmp = findFolio(buildFilterForFindClnFol(forma));
                if (folTmp.size() != 0) {
                    request.setAttribute("contratosFolio", folTmp.get(0));
                }
            }

            ///-----
            long congModule = 0;
            if (!forma.getConId().equals(""))
                congModule = 
                        MovementsDAO.getCongModule(Long.parseLong(forma.getConId()));
            else
                congModule = 0;

            //para poner el concepto
            /* List lCon = new ArrayList();
		    if (tipo.equals("cuenta")) {
		        lCon = findConcept(forma,"cuenta");
		        if (lCon.size() != 0 && congModule == 1) {
		            request.setAttribute("busquedaConcepto", lCon.get(0));
		        }
		    } else {
		        lCon = findConcept(forma,"cliente");
		        log.debug("lCon "+lCon.size());
		        if (lCon.size() != 0 && congModule == 1) {
		            request.setAttribute("busquedaConcepto", lCon.get(0));
		        }
		    }
		    for (Iterator i = lCon.iterator(); i.hasNext(); ) {
		        doRow = (ServiciosVO)i.next();
		        precio = doRow.getPrice();
		        plazo = doRow.getTerm();
		        poriva = doRow.getPercentTax1();
		        poriva2 = doRow.getPercentTax2();
		        poriva3 = doRow.getPercentTax3();
		        flagPrecio = doRow.getFlagPrice();
		        flagCantidad = doRow.getFlagQuantity();
		        flagPlazo = doRow.getFlagTerm();
		        //flagDescuento = doRow.getFlagDiscount();
		    }
			if (flagCantidad == 0)
				doRow.setCantidad(1);*/

            /*if (flagDescuento == 0)
				doRow.setDescuento(0);*/

            List lRegs = buildRowsForDelete(forma, request);
            List lAux = deleteItems(lTmp, lRegs);
            lTmp = lAux;

            //para poner el total

            double total = 0;
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                total += doRow.getSubtotal();
            }
            doRow.setTotal(total);
            request.setAttribute("grantotal", nf.format(total));
            //termina para poner el total
            //doRow.setIndexTemp(lTmp.size());
            sesion.setAttribute("otroscargos.lista", (Object)lTmp);
            forma.setCbId(null);
            if (lTmp.size() == 0) {
                request.setAttribute("limpiaLista", "limpiar");
                request.setAttribute("habilitaiva", "1");
            } else
                request.setAttribute("habilitaiva", "0");
            //doRow.setIndexTemp(lTmp.size());

            if (!forma.getActionRetOtrosCargos().equals(""))
                request.setAttribute("quitarSalir", "salir");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return "success";

    }

    /**Función encargada de insertar en movimientos los cargos que se van a realizar a una cuenta, cliente o folio
     * @param forma es el objeto de donde se toman los datos
     * @param request
     * @param mapping
     * @return regresa la cadena de la pagina hacia donde se va a regresar
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    private String listaFinal(OtrosCargosForm forma, 
                              HttpServletRequest request, 
                              ActionMapping mapping) throws SCAException {

        HttpSession sesion = request.getSession();
        if ("iniciaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos"))) {

            try {


                NumberFormat df = NumberFormat.getInstance();
                DecimalFormat nf = (DecimalFormat)df;
                nf.applyPattern("$#,###.##");
                nf.setMaximumFractionDigits(2);
                nf.setMinimumFractionDigits(2);
                nf.setMinimumIntegerDigits(0);
                nf.setMaximumIntegerDigits(9);
                // double precio = 0;
                long plazo = 0;
                // long flagPrecio = 0;
                // long flagCantidad = 0;
                //  long flagPlazo = 0;
                //long flagDescuento = 0;
                //double poriva = 0;
                // double poriva2 = 0;
                // double poriva3 = 0;
                ServiciosVO doRow = new ServiciosVO();


                /* String tipo = forma.getTipoOpcion();
	    if (tipo.equals("cuenta")) {
	        List lfindCue = findCuenta(buildFilterForFindCuenta(forma));
	        if (lfindCue.size() != 0) {
	            request.setAttribute("busquedaAccount", lfindCue.get(0));
	        }
	    } else {
	        List clnTmp =
	    findCliente(ServiciosMngr.buildFilterForFindCliente(forma));
	        if (clnTmp.size() != 0) {
	            request.setAttribute("busquedaAccount", clnTmp.get(0));
	        }
	    }
	    long congModule = 0;
	    if (!forma.getConId().equals(""))
	        congModule =
	    MovementsDAO.getCongModule(Long.parseLong(forma.getConId()));
	    else
	        congModule = 0;

	        para poner el concepto
	        List lCon = new ArrayList();
	        if (tipo.equals("cuenta")) {
	            lCon = findConcept(forma,"cuenta");
	            log.debug("lCon "+lCon.size());
	            if (lCon.size() != 0 && congModule == 1) {
	                request.setAttribute("busquedaConcepto", lCon.get(0));
	            }
	        } else {
	            lCon = findConcept(forma,"cliente");
	            log.debug("lCon "+lCon.size());
	            if (lCon.size() != 0 && congModule == 1) {
	                request.setAttribute("busquedaConcepto", lCon.get(0));
	            }
	        }
	        for (Iterator i = lCon.iterator(); i.hasNext(); ) {
	            doRow = (ServiciosVO)i.next();
	            precio = doRow.getPrice();
	            plazo = doRow.getTerm();
	            //descuento = doRow.getDescuento();
	            poriva = doRow.getPercentTax1();
	            poriva2 = doRow.getPercentTax2();
	            poriva3 = doRow.getPercentTax3();
	            flagPrecio = doRow.getFlagPrice();
	            flagCantidad = doRow.getFlagQuantity();
	            flagPlazo = doRow.getFlagTerm();
	            //flagDescuento = doRow.getFlagDiscount();
	        }

	    if (flagCantidad == 0)
	        doRow.setCantidad(1); ESTO LO COMENTE*/

                /*if (flagDescuento == 0)
	        doRow.setDescuento(0);*/

                List lTmp = new ArrayList();
                List lFinal = new ArrayList();
                if ((List)sesion.getAttribute("otroscargos.lista") != null)
                    lTmp = (List)sesion.getAttribute("otroscargos.lista");

                Date dNow = new Timestamp(System.currentTimeMillis());
                UserSession user = getUser(request);

                long movIdAsoc = 0;
                //long discId = MovementsDAO.getDiscId("DESCUENTOS EN LINEA"); //DESCUENTO

                String sOpcion = forma.getTipoOpcion();
                String folId = null;
                FoliosDO fcRow = new FoliosDO();

                FoliosDO row = new FoliosDO();
                FoliosDO fRow = new FoliosDO();

                if (sOpcion.equals("cliente")) {
                    fcRow = (FoliosDO)buildRowForInsert(forma, request);
                    folId = forma.getFolId();
                } else if (sOpcion.equals("folio")) {


                    folId = forma.getFolId();
                    row.setFolReqType(Constants.REQ_TYPE_CONTRATO);
                    fRow.setFolId(Long.parseLong(folId));


                }

                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    doRow = (ServiciosVO)i.next();
                    plazo = doRow.getTerm();
                    String periodo = null;
                    periodo = Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
                    for (int j = 1; j <= plazo; j++) {
                        MovementsDO movRow = new MovementsDO();
                        movRow.setMovId(MovementsDAO.getMovementID());
                        if (sOpcion.equals("cuenta"))
                            movRow.setAccId(Long.parseLong(forma.getAccId()));
                        else
                            movRow.setFolId(Long.parseLong(folId));
                        movRow.setConId(doRow.getConId());
                        //if(doRow.getConId()==1108)
                        //	fcRow.setFolReqType(Constants.REQ_TYPE_INSPECTION);
                        movRow.setMovDate(dNow);

                        if (sOpcion.equals("cuenta")) {
                            String primerPeriodo = 
                                MovementsDAO.getPrimerPeriodoOtrosCargos(Long.parseLong(forma.getAccId()));
                            if (j == 1) {
                                movRow.setMovApplyPeriod(primerPeriodo);
                            } else {
                                String periodoSiguiente = 
                                    MovementsDAO.getPeriodoSiguiente(primerPeriodo, 
                                                                     j - 1);
                                movRow.setMovApplyPeriod(periodoSiguiente);
                            }
                        } else {
                            String periodoSiguiente = 
                                MovementsDAO.getPeriodoSiguiente(periodo, 
                                                                 j - 1);
                            movRow.setMovApplyPeriod(periodoSiguiente);
                        }


                        if (j == 1) {
                            movRow.setMovQuantity(doRow.getCantidad());
                            movIdAsoc = movRow.getMovId();

                        } else
                            movRow.setMovQuantity(doRow.getCantidad());
                        movRow.setMovPrice(Math.rint(((doRow.getPrice()) / 
                                                      plazo) * 100) / 100);
                        movRow.setMovSubtotal(Math.rint((movRow.getMovPrice() * 
                                                         doRow.getCantidad()) * 
                                                        100) / 100);
                        //movRow.setMovPercentDiscount(doRow.getDescuento()); DESCUENTO
                        movRow.setMovAmountPaid(0);
                        /*try {
	                dTmp = Constants.DATE_FORMAT.parse(movDate);
	            } catch (ParseException e) {
	                throw new SCAException(e);
	            }*/

                        //if (doRow.getDescuento() > 0) { DESCUENTO
                        //     movRow.setMovDiscUserId(user.getUserId());
                        //      movRow.setMovDiscDate(dTmp);
                        //      movRow.setDiscId(discId);
                        //  }
                        movRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
                        /*  movRow.setMovAmountDiscount(movRow.getMovSubtotal() *
	                                        (doRow.getDescuento() / 100));*/

                        double amountTax1 =
                            /* - movRow.getMovAmountDiscount()*/(movRow.getMovSubtotal());
                        double divisoramountTax1 = doRow.getPercentTax1();
                        divisoramountTax1 = divisoramountTax1 / 100;
                        amountTax1 = amountTax1 * divisoramountTax1;

                        double amountTax2 =
                            /*- movRow.getMovAmountDiscount()*/(movRow.getMovSubtotal());
                        double divisoramountTax2 = doRow.getPercentTax2();
                        divisoramountTax2 = divisoramountTax2 / 100;
                        amountTax2 = amountTax2 * divisoramountTax2;

                        double amountTax3 =
                            /*- movRow.getMovAmountDiscount()*/(movRow.getMovSubtotal());
                        double divisoramountTax3 = doRow.getPercentTax3();
                        divisoramountTax3 = divisoramountTax3 / 100;
                        amountTax3 = amountTax3 * divisoramountTax3;

                        movRow.setMovAmountTax1(Math.rint(amountTax1 * 100) / 
                                                100);
                        movRow.setMovAmountTax2(Math.rint(amountTax2 * 100) / 
                                                100);
                        movRow.setMovAmountTax3(Math.rint(amountTax3 * 100) / 
                                                100);
                        movRow.setMovPercentTax1(doRow.getPercentTax1());
                        movRow.setMovPercentTax2(doRow.getPercentTax2());
                        movRow.setMovPercentTax3(doRow.getPercentTax3());
                        if (plazo > 1)
                            movRow.setMovDescription(j + "/" + plazo); /*-
	                                movRow.getMovAmountDiscount()*/
                        movRow.setMovTotal(Math.rint((movRow.getMovSubtotal()) + 
                                                     (amountTax1 + amountTax2 + 
                                                      amountTax3) * 100) / 
                                           100);
                        if (plazo > 1)
                            movRow.setMovIdAsoc(movIdAsoc);
                        Date userNow = 
                            new Timestamp(System.currentTimeMillis());
                        movRow.setLastUpdateDateTime(userNow);
                        movRow.setCreatedDateTime(userNow);
                        movRow.setCreatedUser(user.getUserId());
                        movRow.setLastUpdateUser(user.getUserId());
                        lFinal.add(movRow);
                    }
                }
                List listMovs = new ArrayList();
                UsersVO voUser = new UsersVO();
                voUser.setUserId(user.getUserId());
                ActionErrors aes = getErrors(request);
                Connection con = null;
                try {
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    if (sOpcion.equals("cliente")){
                        fcRow.setCreatedDateTime(dNow);
                        fcRow.setCreatedUser(user.getUserId());
                        insert(fcRow, con);
                    }
                    if (sOpcion.equals("folio"))
                        FoliosDAO.update(row, fRow, con);
                    MovementsMngr.insertMovments(lFinal, con);
                    /*if (sOpcion.equals("cuenta") && ServiciosMngr.getAccIdSaldoFavor(Long.parseLong(forma.getAccId())) > 0){
			listMovs = AplicaPagosMngr.findMovements(forma.getAccId(), Constants.SISTEMA_EMPRESA,con);
			AplicaPagosMngr.SaldarEMPRESA(listMovs, forma.getAccId(), voUser, con);
			insertarPagosEMPRESA(listMovs, con);
		}*/ //ESTAS LINEAS SON PARA CONSUMIR UN SALDO A FAVOR
                    con.commit();
                    if (sOpcion.equals("cuenta"))
                        request.setAttribute("cargoAplicadoCuenta", 
                                             forma.getAccId());
                    else
                        request.setAttribute("cargoAplicadoFolio", 
                                             forma.getFolId());
                } catch (SQLException e) {
                    log.error("ERRROR " + e.getMessage());
                    aes.add("otroscargos.error", 
                            new ActionMessage("servicios.otroscargoserror"));
                    saveErrors(request, aes);
                    request.setAttribute("otroscargos.error", "OK");
                    //request.setAttribute("otroscargos.error","No se pudo finalizar el proceso, favor de volver a intentarlo, si vuelve a ocurrir favor de comunicarlo al administrador del sistema");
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
                sesion.setAttribute("flujo.otroscargos", 
                                    "terminaflujo.otroscargos");
                sesion.setAttribute("otroscargos.contElem", "0");
                double total = 0;
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    doRow = (ServiciosVO)i.next();
                    total += doRow.getSubtotal();
                }
                request.setAttribute("grantotal", nf.format(total));

                if (!forma.getActionRetOtrosCargos().equals(""))
                    request.setAttribute("quitarSalir", "salir");
                forma.reset(mapping, request);
                forma.setAccId("");
                forma.setConId("");
                forma.setCamposHabilita("false");
                if (!"folio".equals(forma.getTipoOpcion())) {
                    forma.setTipoOpcion("cuenta");
                    forma.setRadioOpcion("cuenta");
                }

                //forma.setActionRetOtrosCargos("");
                //forma.setAxnRetOtrosCargos("");
                request.setAttribute("busquedaAccount", null);
                request.setAttribute("busquedaConcepto", null);
                sesion.setAttribute("otroscargos.lista", null);
                request.setAttribute("limpiaLista", "limpiar");
                request.setAttribute("plazoprecio", null);
                request.setAttribute("grantotal", null);
                sesion.setAttribute("otroscargos.deshabilitaAccId", "1");
            } catch (SQLException e) {
                throw new SCAException(e);
            }


            return "success";

        }
        if (!forma.getActionRetOtrosCargos().equals(""))
            request.setAttribute("quitarSalir", "salir");
        forma.setConId("");
        forma.setCamposHabilita("false");
        return "success";
    }

    /**
     * Función que manda insertar a las tablas correspondientes los Pagos y Detalles de Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos EMPRESA
     * @param listMovs Lista con movimientos a actualizar
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected void insertarPagosEMPRESA(List listMovs, 
                                      Connection conGlobal) throws SCAException {
        AplicaPagosMngr.updateMovements(listMovs, conGlobal);
    }

}
