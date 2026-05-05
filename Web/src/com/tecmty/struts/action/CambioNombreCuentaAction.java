package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.mngr.MovementsMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.CambioNombreCuentaForm;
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
public class CambioNombreCuentaAction extends ActionBase {
    private static Log log = LogFactory.getLog(CambioNombreCuentaAction.class);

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
        CambioNombreCuentaForm fCambioNombre = (CambioNombreCuentaForm)forma;
        HttpSession sesion = request.getSession();
        Date dNow = new Timestamp(System.currentTimeMillis());
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        //Aqui se valida que la cuenta que se esta buscando exista y no tenga adeudos
        //y si cumple con la validacion hace la consulta de la cuenta y pasa los datos al bean datosCuenta.
        if ("validateAccount".equals(forma.getAxn())) {
            sesion.removeAttribute("flujo");
            double saldo = 0;
            fCambioNombre.setClnId("");
            setViewEmpty(sesion, "Client");
            setViewEmpty(sesion, "Account");
            String accTmp = null;
            accTmp = fCambioNombre.getAccId();
            if (accTmp.length() != 0) {
                List lTmp2 = 
                    findCuenta(buildFilterForFindCuenta(fCambioNombre));
                if (lTmp2.size() > 0) {
                    List lTmp = findAdeudo(buildFilterForFindAdeudo(forma));

                    for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                        ServiciosVO doRow = (ServiciosVO)i.next();
                        saldo = doRow.getAdeudo();
                    }
                    if (saldo > 0) {
                        ActionErrors aes = getErrors(request);
                        aes.add("cambionombre.error", 
                                new ActionMessage("cambionombre.adeudocuenta"));
                        saveErrors(request, aes);
                        setViewEmpty(sesion, "Account");
                    } else {
                        AccountsVO doRow = (AccountsVO)lTmp2.get(0);
                        sesion.setAttribute("datosCuenta", doRow);
                        request.setAttribute("viewBtnFind", "OK");
                    }

                } else {
                    ActionErrors aes = getErrors(request);
                    aes.add("cambionombre.error", 
                            new ActionMessage("cambionombre.noexistecuenta"));
                    saveErrors(request, aes);
                }
            }
            //Cuando se recibe esat opcion dentro del axn se ejecuta la consulta por numero de cliente
        } else if ("findClient".equals(forma.getAxn())) {
            if (!"".equals(fCambioNombre.getClnId())) {
                List lTmp = 
                    find(buildFilterForFind(fCambioNombre, request), null);
                if (lTmp.size() > 0) {
                    ClientsDO doRow = (ClientsDO)lTmp.get(0);
                    request.setAttribute("datosCliente", doRow);
                } else {
                    ActionErrors aes = getErrors(request);
                    aes.add("cambionombre.errorcliente", 
                            new ActionMessage("cambionombre.noexistecliente"));
                    saveErrors(request, aes);
                }
            }
            request.setAttribute("viewClient", "OK");
            request.setAttribute("viewBtnFind", "OK");
        } else {
            setViewEmpty(sesion, "Account");
            setViewEmpty(sesion, "Client");
        }

        //si el axn tiene este valor se hace el insert de los datos necesario en las tablas de
        //movements, requests y folios.
        if ("insertRequest".equals(forma.getAxn())) {
            if (!"final".equals((String)sesion.getAttribute("flujo"))) {
                sesion.setAttribute("flujo", "iniciada");
                log.debug("mi mensaje de debug: " + "se creo la variable");
            }
            if ("iniciada".equals((String)sesion.getAttribute("flujo"))) {
                log.debug("mi mensaje de debug: " + fCambioNombre.getFolio());
                String sUserId = getUser(request).getUserId();
                int iRet = 
                    insertReq(buildRowForInsertReq(forma, sUserId), sUserId, 
                              request, dNow);
                sesion.setAttribute("flujo", "final");
                log.debug("iRet " + iRet);
                String folTmp = null;
                if (iRet != 0) {
                    folTmp = fCambioNombre.getFolio();
                }
                forma.reset(mapping, request);
                fCambioNombre.setAccId("");
                fCambioNombre.setClnId("");
                setViewEmpty(sesion, "Account");
                setViewEmpty(sesion, "Client");
                if (iRet != 0)
                    fCambioNombre.setFolio(folTmp);


                log.debug("mi mensaje de debug: " + 
                          "se cambio valor a finals");
            }

        }
        return sRet;

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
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
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = ClientsDAO.select((ClientsDO)doFilter, "CLN_ID", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add((ClientsDO)i.next());
        }
        return lRet;
    }


    /**Este metodo recibe un tipo FormBase del que pasa el clnId al DataObject de tipo ClientsDO y este luego se usara para
     * hacer el filtro de la consulta.
     * @param form     Este es el form que trae los datos del cual se obtendra el clnId para poder hacer el filtro.
     * @param request  Es con lo que fue hecha la solicitud.
     * @return         Retorna un DataObject.
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CambioNombreCuentaForm forma = (CambioNombreCuentaForm)form;
        ClientsDO doRow = new ClientsDO();
        String sTmp = null;
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        return doRow;
    }


    /**Este metodo recibe un DataObject y este lo castea de tipo AccountsVO y lo manda como parametro al metodo que ejecutra
     * la consulta desde una clase manager.
     * 
     * @param doFilter Es un objeto de tipo DataObject. 
     * @return Retorna una lista con los registros de la consulta que se ejecuto.
     * @throws com.tecmty.SCAException
     */
    protected List findCuenta(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = ServiciosMngr.getCtaClnDir((AccountsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(AccountsVO.buildFromDO((HashMap)i.next()));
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
        CambioNombreCuentaForm forma = (CambioNombreCuentaForm)form;
        AccountsVO doRow = new AccountsVO();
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
    protected List findAdeudo(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getServiciosCuentaVO((ServiciosVO)doFilter, "acc_id");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**Este metodo es el que se encarga de hacer el casteo de los datos que hay en la forma hacia el DataObject 
     * para retornarlo par luego usarlo en el anterior metodo.
     * 
     * @param form Es un FormBase con el que se obtendran los datos que se necesitaran para hacer el filtro.
     * @return Retorna un DataObject 
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForFindAdeudo(FormBase form) throws SCAException {
        CambioNombreCuentaForm forma = (CambioNombreCuentaForm)form;
        ServiciosVO doRow = new ServiciosVO();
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
            AccountsVO doAcc = new AccountsVO();
            doAcc.setClnEMail("");
            doAcc.setClnName("");
            doAcc.setClnTel("");
            doAcc.setLotCity("");
            doAcc.setLocationNum("");
            doAcc.setDireccion("");
            doAcc.setLotZipCode("");
            doAcc.setRznName("");
            doAcc.setLotCatNum("");
            sesion.setAttribute("datosCuenta", doAcc);
        }

        if ("Client".equals(tipo)) {
            ClientsDO doCln = new ClientsDO();
            doCln.setClnEMail("");
            doCln.setClnApMat("");
            doCln.setClnApPat("");
            doCln.setClnName("");
            doCln.setClnTel("");
            sesion.setAttribute("datosCliente", doCln);
        }

    }


    /** Armamos los DataObject para el insert para guardar en solicitudes 
     * 
     * @param form          Forma de la que recibimos los datos  
     */
    private DataObject buildRowForInsertReq(FormBase form, 
                                            String sUserId) throws SCAException {
    try {
            CambioNombreCuentaForm forma = (CambioNombreCuentaForm)form;
            RequestDO doRow = new RequestDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setClnId(Long.parseLong(forma.getClnId()));
            doRow.setCreatedDateTime(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setReqType(String.valueOf(Constants.REQ_TYPE_CAMBIO_NOMBRE));
            doRow.setReqStatus(Constants.STATUS_POR_PAGAR_CAMBIO_DE_NOMBRE);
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
    }


    /**Metodo que se encarga de insertar en solicitudes, en folios y en Movimientos.
     * 
     * @param sUserId  Identificador del usuario que actualiza el movimiento
     * @param doRow    DataObject que tiene los datos que se insertaran
     */
    private int insertReq(DataObject doRow, String sUserId, 
                          HttpServletRequest request, Date dNow) throws SCAException {
        ActionErrors aes = getErrors(request);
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
                doTmp.setCreatedDateTime(dNow);
                doTmp.setCreatedUser(sUserId);
                FoliosDAO.insert(doTmp, con);
                RequestDAO.insert(feaTmp, con);

                MovementsVO voMov = new MovementsVO();
                voMov.setFolId(doTmp.getFolId());
                voMov.setConId(Constants.CON_ID_CAMBIO_NOMBRE);
                voMov.setCreatedUser(sUserId);
                voMov.setLastUpdateUser(sUserId);
                voMov.setRteId(feaTmp.getRteId());
                try {
                    MovementsMngr.buildMovement(voMov, false);
                } catch (Exception e) {
                   if("Concepto no encontrado".equals(e.getMessage())){
                       try {
                           con.rollback();
                           log.error(e.getMessage());
                       } catch (SQLException x) {
                           log.error(x.getMessage(), x);
                       }
                       aes.add("cambionombrecuenta.error", new ActionMessage("cambionombrecuenta.precioNoEncontrado"));
                       saveErrors(request, aes);
                       request.setAttribute("cambionombrecuenta.error", "OK");
                       return 0;
                   }else{
                       throw new SQLException(e.getMessage());
                   }
                }
                MovementsDAO.insert(voMov, con);
            }
            con.commit();
            iRet = 1;
        } catch (SQLException e) {
            try {
                con.rollback();
                log.error(e.getMessage());
            } catch (SQLException x) {
                log.error(x.getMessage(), x);
            }
            aes.add("cambionombrecuenta.error", new ActionMessage("BD.error"));
            saveErrors(request, aes);
            request.setAttribute("cambionombrecuenta.error", "OK");
            return 0;
            //throw new SCAException(e);
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException x) {
                log.error(x.getMessage(), x);
            }
        }
        return iRet;
    }

}
