package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.MetersDO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.ReasonCancellationDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.ReasonCancellationDAO;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.CancelarCuentaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Collections;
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


/**Esta clase es la utilizada durante el proceso de Cambio de Nombre a Cuenta
 * 
 * @autor Daniel Graciano 
 */
public class CancelarCuentaAction extends ActionBase {
    private static Log log = LogFactory.getLog(CancelarCuentaAction.class);

    /**This is the main action called from the Struts framework.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        FormBase forma = (FormBase)form;
        CancelarCuentaForm fCancelarCuenta = (CancelarCuentaForm)forma;
        HttpSession sesion = request.getSession();
        UserSession user = getUser(request);
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        //Aqui se valida que la cuenta que se esta buscando exista y no tenga adeudos
        //y si cumple con la validacion hace la consulta de la cuenta y pasa los datos al bean datosCuenta.
        if ("validateAccount".equals(forma.getAxn())) {
            if(!"iniciaflujo.cancelacuenta".equals(sesion.getAttribute("flujo.cancelacuenta")))
                sesion.setAttribute("flujo.cancelacuenta", "iniciaflujo.cancelacuenta");
            sesion.removeAttribute("flujo");
            setViewEmpty(sesion, "Consumo");
            setViewEmpty(sesion, "Account");
            //Aqui lanza la busqueda que te trae los datos de la cuenta
            if (Long.parseLong(fCancelarCuenta.getAccId().equals("")?"0":fCancelarCuenta.getAccId()) > 0) {
                List lLot = 
                    ServiciosMngr.getSelectCuentas(Long.parseLong(fCancelarCuenta.getAccId()));
                fCancelarCuenta.setConsumo(null);
                if (lLot.size() > 0) {
                    LotesVO lots = (LotesVO)lLot.get(0);
                    request.setAttribute("datosCuenta", lots);
                    String lTmp2 = 
                        findCuenta(buildFilterForFindCuenta(fCancelarCuenta));
                    if ("".equals(lTmp2) || "0.0".equals(lTmp2)) {
                        LecturesVO conTmp = 
                            (LecturesVO)findConsumo(buildFilterForFindConsumo(forma));
                        MovementsVO movMed = ServiciosMngr.getMeterPrice(lots);
                        String precio = "SIN PRECIO";
                        if (movMed.getMovTotal() > 0)
                            precio = 
                                    "$ " + Double.toString(movMed.getMovTotal());
                        fCancelarCuenta.setCbId(null);
                        fCancelarCuenta.setPrecioMedidor(precio);
                        sesion.setAttribute("movMedidor", movMed);
                        request.setAttribute("datosConsumo", conTmp);
                        request.setAttribute("cancelar", "ok");
                    } else {
                        fCancelarCuenta.setTotalDue(lTmp2);
                        request.setAttribute("imposibleCancelar", "adeudo");
                    }
                } else {
                    request.setAttribute("imposibleCancelar", "noExiste");
                }

            }
        } else {
            setViewEmpty(sesion, "Account");
            setViewEmpty(sesion, "Consumo");
        }

        if ("cancelAccount".equals(forma.getAxn())) {
            if ("terminaflujo.cancelacuenta".equals(sesion.getAttribute("flujo.cancelacuenta"))){
                forma.setAxn("");
                execute(mapping, form, request, response);    
            }
            else{
                Date dNow = new Timestamp(System.currentTimeMillis());
                long folio = 0;
                long movTotal = 0;
                long cuenta = Long.parseLong(fCancelarCuenta.getAccId());
                long motivoCancelacion = Long.parseLong(fCancelarCuenta.getRcanId());
                String comments = fCancelarCuenta.getComments();
                try {
                    folio = FoliosDAO.getFolioID();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
                List lInsertMovements = new ArrayList();
                MovementsDO doTmp = (MovementsDO)sesion.getAttribute("movMedidor");
                List lTmp = (List)sesion.getAttribute("movimientos");

                
                //Si estaba marcado el checkbox de entregado el medidor, retirar el movimiento 
                // de cancelacion de raiser, pues ya no deberá cobrarse
                if (fCancelarCuenta.getCbId().length > 0 && fCancelarCuenta.getCbId()[0].equals("1"))
                    lTmp.remove(lTmp.size()-1); 
                
                FacturacionVO voTmp = ServiciosMngr.getTypeAccount(cuenta);
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    MovementsVO movRow = (MovementsVO)i.next();
                
                    ServiciosMngr.generateMovements(voTmp, movRow, folio, user);
                
                    if(movRow.getMovQuantity() > 0){
                        movTotal += movRow.getMovTotal();
                        lInsertMovements.add(movRow);
                    }
                }
                
                
                Connection con = null;
                try {
                    con = DBConnector.getConnectionReadCommitted(
                        Constants.URL_STR, Constants.DO_SCHEMA,
                        Constants.PASSWORD, 
                        Constants.DATASOURCE_NAME, 
                        Constants.DATA_SOURCE_CONNECTION, 
                        Constants.DRIVER
                    );
                
                    FoliosDO fRow = new FoliosDO();
                    fRow.setFolId(folio);
                    fRow.setClnId(Long.parseLong(fCancelarCuenta.getClnId()));
                    fRow.setReqType(Long.toString(Constants.REQ_TYPE_CANCELA_CONTRATO));
                    fRow.setCreatedDateTime(dNow);
                    fRow.setCreatedUser(user.getUserId());
                    FoliosDAO.insert(fRow, con);
                    GeneracionFacturacionMngr.insertManyMovements(lInsertMovements, con);
                
                    if (movTotal > 0) {
                        ServiciosMngr.insertRequest(fRow, cuenta, motivoCancelacion, comments, con, user);
                        request.setAttribute("finalizado", 
                                             Constants.PAGAR_CANCELACION_CUENTA + 
                                             folio);
                    } else {
                        AccountsDO doRow = new AccountsDO();
                        AccountsDO doFilter = new AccountsDO();
                        doRow.setLastUpdateDateTime(dNow);
                        doRow.setLastUpdateUser(user.getUserId());
                        doRow.setAccStatus(Constants.INACTIV);
                        doRow.setRcanId(motivoCancelacion);
                        doRow.setCanComments(comments);
                        doFilter.setAccId(cuenta);
                        AccountsDAO.update(doRow, doFilter, con);
                        request.setAttribute("finalizado", Constants.CANCELACION_CUENTA_SALDADA);
                    }
                
                    con.commit();
                    con.close();
                    fCancelarCuenta.reset(mapping, request);
                } catch (SQLException e) {
                    log.error(e.getMessage());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                    try {
                        con.rollback();
                    } catch (SQLException ex) {
                        log.error(e.getMessage());
                    }
                }
                sesion.setAttribute("flujo.cancelacuenta", "terminaflujo.cancelacuenta");
            }
        }
        if ("findConsumo".equals(fCancelarCuenta.getAxn())) {
            if ("terminaflujo.cancelacuenta".equals(sesion.getAttribute("flujo.cancelacuenta"))){
                forma.setAxn("");
                execute(mapping, form, request, response);    
            }
            else{
                List lConceptos = new ArrayList();
                List lLot = 
                    ServiciosMngr.getSelectCuentas(Long.parseLong(fCancelarCuenta.getAccId()));
                for (Iterator it = lLot.iterator(); it.hasNext(); ) {
                    LotesVO lots = (LotesVO)it.next();
                    request.setAttribute("datosCuenta", lots);
                }
                LecturesVO conTmp = 
                    (LecturesVO)findConsumo(buildFilterForFindConsumo(forma));
                sesion.setAttribute("datosConsumo", conTmp);
                lConceptos = ServiciosMngr.getSelectConceptos(fCancelarCuenta);
                pager.setPager(lConceptos);
                //Si no encontro precios, el cliente entrego el medidor y el consumo es cero, debe cancelar automaticamente
                if (lConceptos.size() > 0){
                    request.setAttribute("tabla", (Object)lConceptos);
                }
                else{
                    //Mensaje de: No hay conceptos de cancelación.
                     request.setAttribute("imposibleCancelar", "noConcepto");
                }
                sesion.setAttribute("movimientos", (Object)lConceptos);
                request.setAttribute("cancelar", "ok");
            }
        }

        return sRet;

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try{
            if(sesion.getAttribute("motivos.Cancelacion")==null){
                ReasonCancellationDO doFilter = new ReasonCancellationDO();
                doFilter.setRcanStatus(Constants.ACTIV);
                ReasonCancellationDO doOrder = new ReasonCancellationDO();
                doOrder.setRcanName("");
                sesion.setAttribute("motivos.Cancelacion", (Object)ReasonCancellationDAO.select(doFilter,doOrder,null));
            }
        }catch (SQLException e) {
             log.error("Error al obtener los combos", e);
        }
    }

    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
    }

    protected DataObject edit(DataObject doFilter, Connection conGlobal) {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) {
        return null;
    }

    protected int insert(DataObject doRow, Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        return null;
    }

    protected int deleteMany(List doList, Connection conGlobal) {
        return 0;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) {
        return Collections.EMPTY_LIST;
    }


    /**Este metodo es donde se lanza la consulta por numero de cliente utilizando para esto el  ClientsDAO
     * y recibe como parametros DataObject para hacer el filtro y una conexion.
     * 
     * @param doFilter Es un DataObject que se usa para armar el filtro de la consulta.
     * @param conGlobal Es la conexio que se usara para lanzar la consulta a la base de datos.
     * @return Retorna una lista de registros que se obtubieron al ejecutar la consulta.
     * @throws com.tecmty.SCAException
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        return null;
    }


    /**Este metodo recibe un tipo FormBase del que pasa el clnId al DataObject de tipo ClientsDO y este luego se usara para
     * hacer el filtro de la consulta.
     * @param form     Este es el form que trae los datos del cual se obtendra el clnId para poder hacer el filtro.
     * @param request  Es con lo que fue hecha la solicitud.
     * @return         Retorna un DataObject.
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {


        return null;
    }


    /**Este metodo recibe un DataObject y este lo castea de tipo AccountsVO y lo manda como parametro al metodo que ejecutra
     * la consulta desde una clase manager.
     * 
     * @param doFilter Es un objeto de tipo DataObject. 
     * @return Retorna una lista con los registros de la consulta que se ejecuto.
     * @throws com.tecmty.SCAException
     */
    protected String findCuenta(DataObject doFilter) throws SCAException {
        String lRet = null;
        List lTmp = new ArrayList();
        try {
            lTmp = ServiciosMngr.getAccTotDue((AccountsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet = (((HashMap)i.next()).get("TOTAL")).toString();
            //            lRet.add(AccountsVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**Este metodo es el que se encarga de pasar los datos del form al data object para luego mandarlo como el filtro
     * que se necesita para realizar la consulta en la base de datos.
     * 
     * @param form Es un objecto de tipo FormBase.
     * @return Retorna un DataObject que se casteara de nuevo a AccountsVO.
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForFindCuenta(FormBase form) throws SCAException {
        CancelarCuentaForm forma = (CancelarCuentaForm)form;
        AccountsVO doRow = new AccountsVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    /**Este metodo recibe un DataObject y este lo castea de tipo AccountsVO y lo manda como parametro al metodo que ejecutra
     * la consulta desde una clase manager.
     * 
     * @param doFilter Es un objeto de tipo DataObject. 
     * @return Retorna una lista con los registros de la consulta que se ejecuto.
     * @throws com.tecmty.SCAException
     */
    protected List findMeter(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = ServiciosMngr.getMeter((MicromedicionDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(MetersDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**Este metodo es el que se encarga de pasar los datos del form al data object para luego mandarlo como el filtro
     * que se necesita para realizar la consulta en la base de datos.
     * 
     * @param form Es un objecto de tipo FormBase.
     * @return Retorna un DataObject que se casteara de nuevo a AccountsVO.
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForFindMeter(FormBase form) throws SCAException {
        CancelarCuentaForm forma = (CancelarCuentaForm)form;
        MicromedicionDO doRow = new MicromedicionDO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }


    /**Este metodo es con el que se hace la consulta para verificar si una cuenta tiene adeudos
     * 
     * @param doFilter Es un DataObject que usara para crear el filtro.
     * @return Retorna una lista de registros de la consulta que se realizo.
     * @throws com.tecmty.SCAException
     */
    protected DataObject findConsumo(DataObject doFilter) throws SCAException {
        LecturesVO doTmp = new LecturesVO();
        try {
            doTmp = 
                    (LecturesVO)ServiciosMngr.getSelectConsumo((LecturesVO)doFilter, 
                                                               "ll.ACC_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doTmp;
    }


    /**Este metodo es el que se encarga de hacer el casteo de los datos que hay en la forma hacia el DataObject 
     * para retornarlo par luego usarlo en el anterior metodo.
     * 
     * @param form Es un FormBase con el que se obtendran los datos que se necesitaran para hacer el filtro.
     * @return Retorna un DataObject 
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForFindConsumo(FormBase form) throws SCAException {
        CancelarCuentaForm forma = (CancelarCuentaForm)form;
        LecturesVO doRow = new LecturesVO();
        String sTmp = null;

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }


    /**
     * Función que contruye la Vista Vacía a mostrar cuando sea necesario en la pantalla de cambio de nombre.
     * 
     * @param tipo Valor que nos indica si estamos trabajando con una Cuenta o con un Cliente
     */
    protected void setViewEmpty(HttpSession sesion, String tipo) {
        if ("Account".equals(tipo)) {
            LotesVO doAcc = new LotesVO();
            doAcc.setClnName("");
            doAcc.setTitular("");
            doAcc.setLotCity("");
            doAcc.setLocalizacion("");
            doAcc.setDireccion("");
            doAcc.setLotZipCode("");
            doAcc.setRznName("");
            doAcc.setMetId("");
            sesion.setAttribute("datosCuenta", doAcc);
        }

        if ("Consumo".equals(tipo)) {
            LecturesVO doLec = new LecturesVO();
            doLec.setLectLecture(0);
            doLec.setPromedioActual(0);
            sesion.setAttribute("datosConsumo", doLec);
        }

    }

    /*protected List findLot(DataObject doFilter)  throws SCAException {
        List lTmp = new ArrayList();
        List lRet = new ArrayList();

        try {
            lTmp = ServiciosMngr.getSelectCuentas((LotesVO)doFilter, "A.ACC_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
           if(lTmp.size() > 0)
            lRet.add((LotesVO)lTmp.get(0));

        return lRet;
    }*/

    protected DataObject buildFilterForFindLot(FormBase form) {
        CancelarCuentaForm forma = (CancelarCuentaForm)form;
        LotesVO doRow = new LotesVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() > 0)
            doRow.setAccId(Long.parseLong(sTmp));

        return doRow;
    }


    /** Armamos los DataObject para el insert para guardar en solicitudes 
     * 
     * @param form          Forma de la que recibimos los datos  
     */
   /* private DataObject buildRowForInsertReq(FormBase form, 
                                            String sUserId) throws SCAException {
    try {
        CancelarCuentaForm forma = (CancelarCuentaForm)form;
        RequestDO doRow = new RequestDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setClnId(Long.parseLong(forma.getClnId()));
        doRow.setCreatedDateTime(dNow);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setReqType(String.valueOf(Constants.REQ_TYPE_CANCELA_CONTRATO));
        doRow.setReqStatus(Constants.STATUS_POR_CANCELAR_CONTRATO);
        doRow.setCreatedUser(sUserId);
        doRow.setLastUpdateUser(sUserId);
        doRow.setReqCity(ServiciosMngr.getCityExecution());
        String sTmp = null;
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0) {
            doRow.setAccId(Long.parseLong(sTmp));
            AccountsDO doFilter = new AccountsDO();
            doFilter.setAccId(doRow.getAccId());
            AccountsDO doTmp = (AccountsDO)AccountsDAO.select(doFilter, (AccountsDO)null, null).get(0);
            doRow.setRteId(doTmp.getRteId());
        }
        doRow.setReqId(RequestDAO.getReqID());
        doRow.setFolId(FoliosDAO.getFolioID());
        forma.setFolio(String.valueOf(doRow.getFolId()));
        return doRow;
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        
    }*/


    /**Metodo que se encarga de insertar en solicitudes, en folios y en Movimientos.
     * 
     * @param sUserId  Identificador del usuario que actualiza el movimiento
     * @param doRow    DataObject que tiene los datos que se insertaran
     */
    /*private int insertReq(DataObject doRow, 
                          String sUserId) throws SCAException {

        int iRet = 0;
        Connection con = null;
        try {
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            con.setAutoCommit(false);

            RequestDO feaTmp = ServiciosMngr.getRequestRows((RequestDO)doRow);
            if (feaTmp != null) {
                FoliosDO doTmp = 
                    ServiciosMngr.buildRowForInsertFolio((RequestDO)doRow);

                FoliosDAO.insert(doTmp, con);
                iRet = RequestDAO.insert(feaTmp, con);

                MovementsVO voMov = new MovementsVO();
                voMov.setFolId(doTmp.getFolId());
                voMov.setConId(Constants.CON_ID_CANCELAR_CONTRATO);
                voMov.setCreatedUser(sUserId);
                voMov.setLastUpdateUser(sUserId);
                voMov.setRteId(feaTmp.getRteId());
                try {
                    MovementsMngr.buildMovement(voMov, false);
                } catch (Exception e) {
                    throw new SQLException(e.getMessage());
                }
                MovementsDAO.insert(voMov, con);
            }
            con.commit();
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException x) {
                log.error(x.getMessage(), x);
            }
            throw new SCAException(e);
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException x) {
                log.error(x.getMessage(), x);
            }
        }
        return iRet;
    }*/

}
