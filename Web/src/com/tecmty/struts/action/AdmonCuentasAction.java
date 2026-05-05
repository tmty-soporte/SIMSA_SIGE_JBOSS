package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.CatClaseClientesDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatGirosVO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.CatTipoClientesDO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.AccxConceptsDAO;
import com.tecmty.db.dao.CatClaseClientesDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatRatesDAO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.CatTipoClientesDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.InspectionsMngr;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.AdmonCuentasForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class AdmonCuentasAction extends ActionBase {
    /**
     * Aqui es donde se define los axn (acciones) que se utilizaran los cuales se encuentran
     * aparte del framework. 
     * 
     * guardaForma		: Encargado de guardar en Sesion los datos de la forma para la busqueda.
     * cargaForma		: Encargado de cargar los datos de la sesion para la busqueda.
     * guardaForma4e	: Encargado de guardar en Sesion los datos de la forma para la actualizacion.
     * cargaForma4e		: Encargado de cargar los datos de la sesion para la actualizacion.
     * self.edit		: Encargado de Mostrar los datos de la cuenta en la pantalla de Actualizacion para su modificacion
     * self.update		: Encargado de Actualizar en la base de datos las modificaciones hechas a dicha cuenta.
     * cambiarServicios	: Carga los giros asociados a una tarifa y los servicios asociados a la cuenta
     * guardarServicios : Guarda en la sesion los cambios realizados a la cuenta respecto a su tarifa, giro y servicios
     */
    private static Log log = LogFactory.getLog(AdmonCuentasAction.class);


    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        AdmonCuentasForm forma = (AdmonCuentasForm)form;
        HttpSession sesion = request.getSession();

        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            sesion.removeAttribute("AdmonCuentasAction.forma");
            forma.setAccId("");
            forma.setClnId("");
            forma.setLocalizacion("");
            forma.setEstatus("");
            forma.setTipoCuenta("");
            forma.setClaseCuenta("");
            forma.setTarifa("");
            forma.setGiro("");
            forma.setUserId("");
            forma.setMetId("");
            forma.setDireccionEntrega("");
            forma.setNombre("");
            forma.setApPaterno("");
            forma.setApMaterno("");
            forma.setRfc("");
            forma.setCurp("");
            forma.setTipoCliente("");
            forma.setSubsistema("");
            forma.setSector("");
            forma.setManzana("");
            forma.setLote("");
            forma.setFraccion("");
            forma.setCtohdr("");
            forma.setCalle("");
            forma.setNumero("");
            forma.setNumCatastral("");
            forma.setColonia("");
            forma.setAxn("");
            sRet = "success";
        }
        if ("guardaForma".equals(forma.getAxn())) {
            sesion.setAttribute("AdmonCuentasAction.forma", forma);
            forma.setAxn("");
            sRet = "success";
        }
        if ("cargaForma".equals(forma.getAxn())) {
            if ((AdmonCuentasForm)sesion.getAttribute("AdmonCuentasAction.forma") != 
                null) {
                forma = 
                        (AdmonCuentasForm)sesion.getAttribute("AdmonCuentasAction.forma");
            }
            List regs = null;
            sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }

        if ("guardaForma4e".equals(forma.getAxn())) {
            sesion.setAttribute("AdmonCuentasAction.forma", forma);
            request.setAttribute("deshabilitacampos", "OK");
            forma.setAxn("");
            sRet = "accountEdit";
        }
        if ("guardaFormaMet4e".equals(forma.getAxn())) {
            sesion.setAttribute("AdmonCuentasAction.forma", forma);
            request.setAttribute("deshabilitacampos", "OK");
            request.setAttribute("seleccionoNuevoMet", "OK");
            //Para que no se borre el medidor y marca en caso de que no seleccione nada
            sesion.setAttribute("medidormarcaActual",forma.getMarcaId4e());
            sesion.setAttribute("medidorActual",forma.getMeterId4e());
            forma.setAxn("");
            sRet = "accountEdit";
        }
        if ("cargaForma4e".equals(forma.getAxn())) {
            if ((AdmonCuentasForm)sesion.getAttribute("AdmonCuentasAction.forma") != 
                null) {
                forma = 
                        (AdmonCuentasForm)sesion.getAttribute("AdmonCuentasAction.forma");
                if ("1".equals(forma.getLlamaLupaMedidor())) {
                    forma.setMarcaId4e(forma.getMarca4e());
                    long marca = 0;
                    if (!"".equals(forma.getMarca4e())) {
                        try {
                            marca = Long.parseLong(forma.getMarca4e());

                            forma.setMarca4e(LotesDAO.getMbrMedidor(Long.parseLong(forma.getMarca4e())));


                        } catch (SQLException e) {
                            log.error(e);
                        } catch (NumberFormatException nfe) {
                            log.error(nfe);
                        }
                    }
                    else{
                        forma.setMarcaId4e( sesion.getAttribute("medidormarcaActual").toString() );
                        forma.setMeterId4e( sesion.getAttribute("medidorActual").toString() );
                        try {
                            forma.setMarca4e(LotesDAO.getMbrMedidor(Long.parseLong(forma.getMarcaId4e())));
                        } catch (SQLException e) {
                            log.error(e);
                        } catch (NumberFormatException nfe) {
                            log.error(nfe);
                        }
                    }
                }
                if ("1".equals(forma.getLlamaLupaCuentaEntrega())) {
                    if (!"".equals(forma.getAccIdGrouped())) {
                        try {
                            log.debug("accIdGrouped " + 
                                      forma.getAccIdGrouped());
                            String deliveryAddress = 
                                LotesDAO.getDeliveryAddress(Long.parseLong(forma.getAccIdGrouped()));
                            log.debug("deliveryAddress " + deliveryAddress);
                            if ("".equals(deliveryAddress) || 
                                deliveryAddress == null)
                                request.setAttribute("AdmonCuentasAction.cuentasindireccion", 
                                                     "OK");
                            forma.setDireccionEntrega4e(LotesDAO.getDeliveryAddress(Long.parseLong(forma.getAccIdGrouped())));
                        } catch (SQLException e) {
                            throw new SCAException(e);
                        }
                    } else
                        forma.setDireccionEntrega4e("");
                }
            }
            request.setAttribute("deshabilitacampos", "OK");
            sRet = "accountEdit";
        }

        if ("self.edit".equals(forma.getAxn())) {
            List lTmp = null;

            String[] cbid = forma.getCbId();
            String cuenta = cbid[0];
            String cuenta2[] = cuenta.split("_");
            cuenta = cuenta2[0];
            forma.setAccId4e(cuenta);

            lTmp = 
find(ServiciosMngr.buildFilterForFindCuentaAdmonAcc(cuenta), null);
            if (lTmp.size() != 0) {
                LotesVO lotTmp = (LotesVO)lTmp.get(0);
                request.setAttribute("busquedaAcc", lotTmp);
                sesion.setAttribute("busquedaAcc", lotTmp);

                do2form4edit((DataObject)lotTmp, forma);

                /*if (!"".equals(forma.getUserId4e()) && 
                    forma.getTipoCuenta4e().equals(Long.toString(Constants.TIPO_CUENTA_EMPLEADO))) {

                    try {
                        String tipoEmpleado = 
                            ServiciosMngr.getTipoEmpleado(forma.getUserId4e());
                        request.setAttribute("admoncuentas.tipoEmpleado", 
                                             tipoEmpleado);
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    }


                }*/


                if (Long.parseLong(forma.getAccIdGrouped()) == 0) {
                    //request.setAttribute("AdmonCuentasAction.cuentasincuentaentrega","OK");
                    forma.setAccIdGrouped("");
                } else {
                    //if("".equals(forma.getDireccionEntrega4e()) || forma.getDireccionEntrega4e()==null) SE COMENTO
                    //request.setAttribute("AdmonCuentasAction.cuentaentregasindireccionentrega","OK"); SE COMENTO
                }
                //
                try {
                    if (forma.getTarifa4e() == null || 
                        "null".equals(forma.getTarifa4e()) || 
                        "".equals(forma.getTarifa4e()))
                        forma.setTarifa4e("0");
                    lTmp = 
ServiciosMngr.getConceptosServicios(forma.getTarifa4e());
                    sesion.setAttribute("giro.GIRID", 
                                        (Object)ServiciosMngr.getGirosFromTarifa(forma.getTarifa4e()));
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                //
                /*if (Constants.TIPO_CUENTA_EMPLEADO == 
                    Long.parseLong(forma.getTipoCuenta4e()))
                    sesion.setAttribute("muestrafecha", "1");
                else*/
                    sesion.setAttribute("muestrafecha", "0");
            }
            forma.setAxn("");
            request.setAttribute("deshabilitacampos", "OK");
            sRet = "accountEdit";
        }
        if ("self.update".equals(forma.getAxn())) {
            /*List lTmp = null;
            List lRet = new ArrayList();
            try {
                lTmp = LotesDAO.getUserIdAsignada(forma.getUserId4e());
                if (lTmp != null) {
                    for (Iterator i = lTmp.iterator(); i.hasNext(); )
                        lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }

            ///// para no perder el tipo de empleado
            if (!"".equals(forma.getUserId4e()) && 
                forma.getTipoCuenta4e().equals(Long.toString(Constants.TIPO_CUENTA_EMPLEADO))) {

                try {
                    String tipoEmpleado = 
                        ServiciosMngr.getTipoEmpleado(forma.getUserId4e());
                    request.setAttribute("admoncuentas.tipoEmpleado", 
                                         tipoEmpleado);
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }


            }*/
            ////

            //primero verificamos que el empleado exista en CAT_USERS
            /*List lExisteUserId = new ArrayList();
            try {
                lExisteUserId = LotesDAO.getExisteUserId(forma.getUserId4e());
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (lExisteUserId.size() == 0 && 
                Long.parseLong(forma.getTipoCuenta4e()) == 
                Constants.TIPO_CUENTA_EMPLEADO) {
                request.setAttribute("empleadoInexistente", 
                                     Constants.ADMON_CUENTAS_EMPLEADO_INEXISTENTE);
                String mFecha = request.getParameter("tipoCuenta4e");
                sesion.setAttribute("muestrafecha", mFecha);
                request.setAttribute("deshabilitacampos", "OK");
                sRet = "accountEdit";
            } else {*/ //luego verificamos que el user_id no este asignada a una cuenta
                /*if (lTmp.size() != 0) {
                    LotesVO lotRow = (LotesVO)lRet.get(0);
                    if (Long.parseLong(forma.getAccId4e()) != 
                        lotRow.getAccId()) {
                        request.setAttribute("AdmonCuentas.userIdAsignadoUser", 
                                             lotRow.getUserId());
                        request.setAttribute("AdmonCuentas.userIdAsignadoAcc", 
                                             Long.toString(lotRow.getAccId()));
                        request.setAttribute("deshabilitacampos", "OK");
                        sRet = "accountEdit";
                    } else {
                        List lExisteAcc = new ArrayList();
                        try {
                            if (!"".equals(forma.getAccIdGrouped()))
                                lExisteAcc = 
                                        LotesDAO.getExisteAccId(Long.parseLong(forma.getAccIdGrouped()));
                        } catch (SQLException e) {
                            throw new SCAException(e);
                        }
                        if (lExisteAcc.size() == 0 && 
                            !"".equals(forma.getAccIdGrouped())) {
                            request.setAttribute("AdmonCuentas.accIdInexistente", 
                                                 Constants.ADMON_CUENTAS_CUENTA_ASIGNADA_INEXISTENTE);
                            String mFecha = 
                                request.getParameter("tipoCuenta4e");
                            sesion.setAttribute("muestrafecha", mFecha);
                            request.setAttribute("deshabilitacampos", "OK");
                            sRet = "accountEdit";
                        } else {
                            try {

                                AccountsDO doRow = 
                                    (AccountsDO)buildRowForUpdateAccount(forma, 
                                                                         request);
                                if (doRow != null) {

                                    UserSession user = getUser(request);
                                    List lUpdatesFinal = new ArrayList();
                                    List lInsertsFinal = new ArrayList();
                                    if ("true".equals(forma.getBandTarifa())) {
                                        ServiciosMngr.creaListaAccxConcepts(sesion, 
                                                                            user, 
                                                                            lUpdatesFinal, 
                                                                            lInsertsFinal, 
                                                                            forma);
                                    }

                                    Connection con = null;
                                    try {
                                        con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                        con.setAutoCommit(false);
                                        if (doRow.getGraceDate() == null) {
                                            try {
                                                LotesDAO.UpdateGraceDate(Long.parseLong(forma.getAccId4e()), 
                                                                         con);
                                            } catch (SQLException e) {
                                                throw new SCAException(e);
                                            }
                                        }
                                        if (doRow.getMbrId() == 0) {
                                            try {
                                                LotesDAO.UpdateMetMbr(Long.parseLong(forma.getAccId4e()), 
                                                                      con);
                                            } catch (SQLException e) {
                                                throw new SCAException(e);
                                            }
                                        }
                                        if (doRow.getAccIdDeliveryAddress() == 
                                            0) {
                                            try {
                                                LotesDAO.UpdateAccIdDeliveryAddressAdmonAccounts(Long.parseLong(forma.getAccId4e()), 
                                                                                                 con);
                                            } catch (SQLException e) {
                                                throw new SCAException(e);
                                            }
                                        }
                                        if ("true".equals(forma.getBandTarifa())) {
                                            InactivaMany(lUpdatesFinal, con, 
                                                         request);
                                            InsertMany(lInsertsFinal, con);
                                        }
                                        update(doRow, 
                                               buildFilterForUpdate(forma, 
                                                                    request), 
                                               con);
                                        con.commit();
                                    } catch (SQLException e) {
                                        try {
                                            con.rollback();
                                        } catch (SQLException e1) {
                                            throw new SCAException(e1);
                                        }
                                        throw new SCAException(e);
                                    } finally {
                                        con = null;
                                    }
                                    sRet = "find";
                                } else {
                                    request.setAttribute("deshabilitacampos", 
                                                         "OK");
                                    sRet = "accountEdit";
                                }
                            } catch (SQLException e) {
                                throw new SCAException(e);
                            }

                        }
                    }
                } else {*/
                    List lExisteAcc = new ArrayList();
                    try {
                        if (!"".equals(forma.getAccIdGrouped()))
                            lExisteAcc = 
                                    LotesDAO.getExisteAccId(Long.parseLong(forma.getAccIdGrouped()));
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }
                    if (lExisteAcc.size() == 0 && 
                        !"".equals(forma.getAccIdGrouped())) {
                        request.setAttribute("AdmonCuentas.accIdInexistente", 
                                             Constants.ADMON_CUENTAS_CUENTA_ASIGNADA_INEXISTENTE);
                        String mFecha = request.getParameter("tipoCuenta4e");
                        sesion.setAttribute("muestrafecha", mFecha);
                        request.setAttribute("deshabilitacampos", "OK");
                        sRet = "accountEdit";
                    } else {
                        try {
                            AccountsDO doRow = 
                                (AccountsDO)buildRowForUpdateAccount(forma, 
                                                                     request);
                            if (doRow != null) {

                                UserSession user = getUser(request);
                                List lUpdatesFinal = new ArrayList();
                                List lInsertsFinal = new ArrayList();
                                if ("true".equals(forma.getBandTarifa())) {
                                    ServiciosMngr.creaListaAccxConcepts(sesion, 
                                                                        user, 
                                                                        lUpdatesFinal, 
                                                                        lInsertsFinal, 
                                                                        forma);
                                }

                                Connection con = null;
                                try {
                                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                    con.setAutoCommit(false);
                                    if (doRow.getGraceDate() == null) {
                                        try {
                                            LotesDAO.UpdateGraceDate(Long.parseLong(forma.getAccId4e()), 
                                                                     con);
                                        } catch (SQLException e) {
                                            throw new SCAException(e);
                                        }
                                    }
                                    if (doRow.getMbrId() == 0) {
                                        try {
                                            LotesDAO.UpdateMetMbr(Long.parseLong(forma.getAccId4e()), 
                                                                  con);
                                        } catch (SQLException e) {
                                            throw new SCAException(e);
                                        }
                                    }
                                    if (doRow.getAccIdDeliveryAddress() == 0) {
                                        try {
                                            LotesDAO.UpdateAccIdDeliveryAddressAdmonAccounts(Long.parseLong(forma.getAccId4e()), 
                                                                                             con);
                                        } catch (SQLException e) {
                                            throw new SCAException(e);
                                        }
                                    }
                                    if ("true".equals(forma.getBandTarifa())) {
                                        InactivaMany(lUpdatesFinal, con, 
                                                     request);
                                        InsertMany(lInsertsFinal, con);
                                    }
                                    update(doRow, 
                                           buildFilterForUpdate(forma, request), 
                                           con);
                           /*                
                                 /* Actualizar aqui 
                                    CatMetersDO doR = new CatMetersDO();
                                    CatMetersDO doF = new CatMetersDO();
                                  CatMetersDAO.UpdateMeters((CatMetersDO)doR, (CatMetersDO)doF, con, 
                                                            aux);
                                                    */        
                                           
                                           
                                    con.commit();
                                } catch (SQLException e) {
                                    try {
                                        con.rollback();
                                    } catch (SQLException e1) {
                                        throw new SCAException(e1);
                                    }
                                    throw new SCAException(e);
                                } finally {
                                    con = null;
                                }
                                sRet = "find";
                            } else {
                                request.setAttribute("deshabilitacampos", 
                                                     "OK");
                                sRet = "accountEdit";
                            }
                        } catch (SQLException e) {
                            throw new SCAException(e);
                        }

                    }
               /* }
            }*/
            forma.setAxn("");

        }
        if ("find".equals(sRet)) {
            List regs = find(buildFilterForFind(forma, request), null);
            sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        if ("cambiarServicios".equals(forma.getAxn())) {
            try {
                List lTmp = new ArrayList();
                List laccxConcepts = new ArrayList();
                if (forma.getTarifa4e() == null || 
                    "null".equals(forma.getTarifa4e()) || 
                    "".equals(forma.getTarifa4e()))
                    forma.setTarifa4e("0");
                lTmp = 
ServiciosMngr.getConceptosServicios(forma.getTarifa4e());
                laccxConcepts = 
                        InspectionsMngr.getAccxConcepts(Long.parseLong(forma.getAccId4e()));
                sesion.setAttribute("giro.GIRID", 
                                    (Object)ServiciosMngr.getGirosFromTarifa(forma.getTarifa4e()));
                request.setAttribute("conceptos", 
                                     (Object)lTmp); //servicios asociados a la tarifa
                request.setAttribute("conceptosCuenta", 
                                     (Object)laccxConcepts); //servicios asociados a la cuenta
                sesion.setAttribute("inspecciones.listavieja", 
                                    (Object)laccxConcepts);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            request.setAttribute("deshabilitacampos", "OK");
            sRet = "cambiarServiciosCuentasPopUp";
        }

        if ("guardarServicios".equals(forma.getAxn())) {
            List lLista2 = new ArrayList();
            String[] cbid = forma.getCbId();
            for (int j = 0; j < forma.getCbId().length; j++) {
                String sTmp = cbid[j];
                sTmp = sTmp.substring(8, sTmp.length() - 1);
                lLista2.add(sTmp);
            }
            request.setAttribute("deshabilitacampos", "OK");
            sRet = "cambiarServiciosCuentasPopUp";
            request.setAttribute("cerrarPopUp", "OK");
            sesion.setAttribute("inspecciones.listanueva", (Object)lLista2);
            forma.setBandTarifa("true");
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Funcion encargada de Actualizar la tabla de Accounts
     * @param doRow es el objeto que contiene los datos a actualizar
     * @param doFilter es el objeto mediante el cual se realiza el filtrado
     * @param conGlobal es el objeto que establece la conexion
     * @return regresa iRet
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
AccountsDAO.update((AccountsDO)doRow, (AccountsDO)doFilter, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    /**Función encargada de encontrar la cuenta
     * @param doFilter es el objeto mediante el cual se realiza el filtrado
     * @param conGlobal es el objeto que establece la conexion con la base de datos
     * @return una lista con la informacion de la factibilidad
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = LotesDAO.getCuentaVOAdmonAcc(doFilter, "acc_id");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Función que se encarga de construir un renglon para actualizar los datos del tipo de cuenta y el usuario de la cuenta
     * @param form es el objeto mediante el cual se toman los nuevos datos
     * @param request
     * @return un dataobject con el contenido de los datos a actualizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    private DataObject buildRowForUpdateAccount(FormBase form, 
                                                HttpServletRequest request) throws SCAException, 
                                                                                   SQLException {
        AdmonCuentasForm forma = (AdmonCuentasForm)form;
        AccountsDO doRow = new AccountsDO();
        String sTmp = null;
        UserSession user = getUser(request);
        if ((sTmp = forma.getTipoCuenta4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setTacId(Long.parseLong(sTmp));
        doRow.setUserId(forma.getUserId4e());
        String fecha = forma.getFechaGracia4e();
        //String fechaFinal = forma.getFechaGraciaFinal4e();
        Date fGracia = null;
        //Date fGraciaFinal = null;
        if (!"".equals(fecha)) {
            try {
                fGracia = Constants.DATE_FORMAT.parse(fecha);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
            /*if ((sTmp = forma.getFechaGracia4e()) != null && 
                sTmp.length() != 0 && 
                Constants.TIPO_CUENTA_EMPLEADO == Long.parseLong(forma.getTipoCuenta4e()))
                doRow.setGraceDate(fGracia);*/
            try {
                doRow.setGraceDateFinal(Constants.DATE_FORMAT.parse(forma.getFechaGraciaFinal4e()));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        } else {
            //bandActualizaGrace=1;
            /*try {
				LotesDAO.UpdateGraceDate(Long.parseLong(forma.getAccId4e()));
			} catch (SQLException e) {
				throw new SCAException(e);
			}*/
        }

        if ((sTmp = forma.getClaseCuenta4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setCacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDiametroToma4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAccDiameter(Long.parseLong(sTmp));


        if ("true".equals(forma.getBandTarifa())) {
            if ((sTmp = forma.getGiro4e()) != null && sTmp.length() != 0 && 
                !sTmp.equals("-1"))
                doRow.setIndId(Long.parseLong(forma.getGiro4e()));
            if ((sTmp = forma.getTarifa4e()) != null && sTmp.length() != 0 && 
                !sTmp.equals("-1"))
                doRow.setRteId(Long.parseLong(forma.getTarifa4e()));
        }
        /*if ((sTmp = forma.getGiro4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1")){
		    String indId = forma.getGiro4e();
		    String rteId = forma.getGiro4e();
		    rteId = rteId.split("_")[0];
		    indId = indId.split("_")[1];
			doRow.setIndId(Long.parseLong(indId));
		    doRow.setRteId(Long.parseLong(rteId));
		}*/
        //validamos que el medidor y la marca no vengan nulos
        if ((sTmp = forma.getMeterId4e()) != null && sTmp.length() != 0 && 
            !"0".equals(sTmp)) {
            //una vez que sabemos que existe un medidor a asignar validamos que no lo tenga otra cuenta
            long accId = 0;
            try{
                accId = 
                    MicromedicionMngr.getValidaMedidor( forma.getMeterId4e(), 
                                                        Long.parseLong(forma.getMarcaId4e()));
            }catch(Exception ex){
                accId = 0;
            }
                                                   
                                                   
            long validaAccId = Long.parseLong(forma.getAccId4e());

            if (accId != 0 && 
                (accId != validaAccId)) { //ya lo tiene otra cuenta y mandamos el alerta
                request.setAttribute("AdmonCuentas.medidorasignado", 
                                     Constants.ADMON_CUENTAS_MEDIDOR_ASIGNADO + 
                                     Long.toString(accId));
                return null;
            } else {
                doRow.setAccMeter(sTmp);
                try{
                    doRow.setMbrId(Long.parseLong(forma.getMarcaId4e()));
                }catch(Exception e){
                    doRow.setMbrId(Long.parseLong(forma.getMarcaId4e()));
                }
            }
            //
        } else //si vienen nulos quiere decir que quitaron el medidor y no se instaló ninguno por lo tanto
        //pone vacios los campos acc_id y mbr_id de la tabla de accounts
        //bandActualizaMedidor=1;
        /*try {
				LotesDAO.UpdateMetMbr(Long.parseLong(forma.getAccId4e()));
			} catch (SQLException e) {
				throw new SCAException(e);
			}*/
        if ((sTmp = forma.getAccIdGrouped()) != null && sTmp.length() != 0)
            doRow.setAccIdDeliveryAddress(Long.parseLong(sTmp));
        else {
            // bandActualizaAccIdDeliveryAddress=1;
            /* try {
		        LotesDAO.UpdateAccIdDeliveryAddressAdmonAccounts(Long.parseLong(forma.getAccId4e()));
		    } catch (SQLException e) {
		        throw new SCAException(e);
		    }*/
        }
        /*if ((sTmp = forma.getDireccionEntrega4e()) != null &&
			sTmp.length() != 0)
			doRow.setAccDA(sTmp);*/ //DIRECCION DE ENTREGA NO SE ACTUALIZA
        Date userNow = new Timestamp(System.currentTimeMillis());
        doRow.setLastUpdateDateTime(userNow);
        doRow.setLastUpdateUser(user.getUserId());
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Funcion encargada de construir el filtrado que se va a realizar a la busqueda
     * @param form es el objeto mediante el cual se toman los datos que se van a filtrar
     * @param request
     * @return regresa un DataObject con los datos que se van a filtrar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        AdmonCuentasForm forma = (AdmonCuentasForm)form;
        LotesVO doRow = new LotesVO();
        String sTmp = null;

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEstatus()) != null && sTmp.length() != 1 && 
            !sTmp.equals("-1"))
            doRow.setAccStatus(sTmp);

        else
            doRow.setAccStatus(Constants.ACTIV);
        if ((sTmp = forma.getTipoCuenta()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setTacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClaseCuenta()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setCacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTarifa()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));
        else
            forma.setGiro("-1");
        String sGiro2 = null;
        if (forma.getGiro() != null && forma.getGiro().length() != 0 && 
            !"-1".equals(forma.getGiro())) {
            String sGiro[] = forma.getGiro().split("_");
            sGiro2 = sGiro[1];
            if ((sTmp = sGiro2) != null && sTmp.length() != 0 && 
                !sTmp.equals("-1"))
                doRow.setIndId(Long.parseLong(sTmp));
        }
        if ((sTmp = forma.getUserId()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp);
        if ((sTmp = forma.getMetId()) != null && sTmp.length() != 0)
            doRow.setMetId(sTmp);
        if ((sTmp = forma.getDireccionEntrega()) != null && sTmp.length() != 0)
            doRow.setAccDeliveryAddress(sTmp);
        if ((sTmp = forma.getNombre()) != null && sTmp.length() != 0)
            doRow.setClnName(sTmp);
        if ((sTmp = forma.getApPaterno()) != null && sTmp.length() != 0)
            doRow.setClnLName1(sTmp);
        if ((sTmp = forma.getApMaterno()) != null && sTmp.length() != 0)
            doRow.setClnLName2(sTmp);
        if ((sTmp = forma.getRfc()) != null && sTmp.length() != 0)
            doRow.setClnRfc(sTmp);
        if ((sTmp = forma.getCurp()) != null && sTmp.length() != 0)
            doRow.setClnCurp(sTmp);
        if ((sTmp = forma.getTipoCliente()) != null && sTmp.length() != 1 && 
            !sTmp.equals("-1"))
            doRow.setClnType(sTmp);
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        else
            forma.setManzana("");
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        else
            forma.setManzana("");
        if ((sTmp = forma.getManzana()) != null && sTmp.length() != 0)
            doRow.setLotBlock(sTmp);
        if ((sTmp = forma.getLote()) != null && sTmp.length() != 0)
            doRow.setLotLot(sTmp);
        if ((sTmp = forma.getFraccion()) != null && sTmp.length() != 0)
            doRow.setLotFraction(sTmp);
        if ((sTmp = forma.getCtohdr()) != null && sTmp.length() != 0)
            doRow.setLotCircuitNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getCalle()) != null && sTmp.length() != 0)
            doRow.setLotStreet(sTmp);
        if ((sTmp = forma.getNumero()) != null && sTmp.length() != 0)
            doRow.setLotStreetNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getNumCatastral()) != null && sTmp.length() != 0)
            doRow.setLotCatNum(sTmp);
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTieneMedidor()) != null && sTmp.length() != 0 && 
            sTmp.equals("S"))
            doRow.setTieneMedidor(1);
        if ((sTmp = forma.getTieneMedidor()) != null && sTmp.length() != 0 && 
            sTmp.equals("N"))
            doRow.setTieneMedidor(0);
        if ((sTmp = forma.getUltimoPeriodo()) != null && sTmp.length() != 0 && 
            sTmp.equals("S"))
            doRow.setUltimoPeriodo(1);
        if ((sTmp = forma.getUltimoPeriodo()) != null && sTmp.length() != 0 && 
            sTmp.equals("N"))
            doRow.setUltimoPeriodo(0);
            
        log.error("--TIENE MEDIDOR= " + sTmp);

        return doRow;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Función que se encarga de construir unn registro que servira de filtro para actualizar
     * @param form objeto que contiene los datos por el cual se realiza el filtrado
     * @param request
     * @return regresa un dataobject que contiene la informacion por la cual se realiza el filtrado
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        AccountsDO doRow = new AccountsDO();
        AdmonCuentasForm forma = (AdmonCuentasForm)form;
        doRow.setAccId(Long.parseLong(forma.getAccId4e()));
        return doRow;
    }

    /**Funcion encargada de poner en la pantalla de actualizacion de cuenta los datos de dicha cuenta
     * @param sourceDO Es el objeto que contiene los datos a mostrar para su actualizacion
     * @param form Es el objeto donde se se ponen los datos para su visualizacion en la pantalla
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        LotesVO doRow = (LotesVO)sourceDO;
        AdmonCuentasForm forma = (AdmonCuentasForm)form;
        forma.setTipoCuenta4e("");
        forma.setClaseCuenta4e("");
        forma.setTarifa4e("");
        forma.setGiro4e("");
        forma.setMeterId4e("");
        forma.setUserId4e("");
        forma.setDireccionEntrega4e("");
        forma.setAccIdGrouped("");
        forma.setCambiarFechaGracia("");
        forma.setDiametroToma4e("-1");
        forma.setBandTarifa("false");

        if (doRow != null) {
            forma.setTipoCuenta4e(Long.toString(doRow.getTacId()));
            forma.setClaseCuenta4e(Long.toString(doRow.getCacId()));
            forma.setTarifa4e(Long.toString(doRow.getRteId()));
            forma.setGiro4e(Long.toString(doRow.getIndId()));
            forma.setMeterId4e(doRow.getMetId());
            forma.setUserId4e(doRow.getUserId());
            forma.setDiametroToma4e(Long.toString(doRow.getDmtId()));
            forma.setFechaRetMet(doRow.getFechaRetMedString());
            Calendar cal = Calendar.getInstance();
            String sTemp = null;
            String marcaMedidor = null;
            
            int iTmp = 0;
            try {
                sTemp = LotesDAO.getAnosGracia(Constants.ANOS_GRACIA);
                marcaMedidor = LotesDAO.getMarcaMedidor(doRow.getAccId());
            } catch (SQLException e) {
                log.error(e);
            }
            iTmp = (Integer.parseInt(sTemp));
            cal.add(Calendar.YEAR, iTmp);
            forma.setMarca4e(marcaMedidor);
            forma.setMarcaId4e(Long.toString(doRow.getMbrId()));
            forma.setFechaGraciaFinal4e((String)Constants.DATE_FORMAT.format(cal.getTime()));
            /*if (Constants.TIPO_CUENTA_EMPLEADO == 
                Long.parseLong(forma.getTipoCuenta4e())) {

                if (doRow.getGraceDate() != null)
                    forma.setFechaGracia4e(Constants.DATE_FORMAT.format(doRow.getGraceDate()));
                forma.setCambiarFechaGracia("1");
            } else {*/
                forma.setFechaGracia4e("");
                forma.setCambiarFechaGracia("0");
            /*}*/
            forma.setDireccionEntrega4e(doRow.getAccDeliveryAddress());
            forma.setAccIdGrouped(Long.toString(doRow.getAccIdDeliveryAddress()));
        }


    }

    /**Función encargada de inactivar los servicios seleccionados que tiene actualmente la cuenta
     * @param doList es lista que contiene los servicios a inactivarse
     * @param conGlobal es el objeto que establece la conexión
     * @param request
     * @return regresa un 1 o 0 según si se realizó o no la operación
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    protected int InactivaMany(List doList, Connection conGlobal, 
                               HttpServletRequest request) throws SCAException {
        UserSession user = getUser(request);
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                AccxConceptsDO doRow = new AccxConceptsDO();
                AccxConceptsDO doFilter = (AccxConceptsDO)it.next();
                Date dNow = new Timestamp(System.currentTimeMillis());
                doRow.setLastUpdateDateTime(dNow);
                doRow.setLastUpdateUser(user.getUserId());
                doRow.setAccxConStatus(Constants.INACTIV);
                iRet = AccxConceptsDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**Función encargada de insertar los nuevos servicios que tendrá la cuenta o de activar las que ya tenia en estado
     * inactivo
     * @param doList es la lista de servicios a insertar
     * @param conGlobal es el objeto que establece la conexión
     * @return regresa 1 o 0 según se pudo o no realizar el proceso
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepción
     */
    protected int InsertMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;

        for (Iterator it = doList.iterator(); it.hasNext(); ) {
            AccxConceptsDO doRow = new AccxConceptsDO();
            doRow = (AccxConceptsDO)it.next();
            try {
                iRet = AccxConceptsDAO.insert(doRow, conGlobal);
            } catch (SQLException e) {
                //si es 0 no hizo la insercion porque quiere decir que el concepto ya estaba pero inactivo
                //asi que se hace la actualizacion a activo
                AccxConceptsDO doFilter = new AccxConceptsDO();
                doFilter.setAccId(doRow.getAccId());
                doFilter.setConId(doRow.getConId());
                try {
                    iRet = AccxConceptsDAO.update(doRow, doFilter, conGlobal);
                } catch (SQLException f) {
                    throw new SCAException(f);
                }

            }

        }

        return iRet;
    }

    /**Funcion encargada de cargar en sesion cada uno de los combos para cargar su informacion respectiva
     * @param sesion es el objeto mediante el cual se mantienen en sesion los combos
     * @param request
     * @param form es el objeto que contiene los datos que se van a tomar
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {

        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("admoncuenta.SUBSISTEMA") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(-1);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.SUBSISTEMA", (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.SECTOR") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(-1);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.SECTOR", (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.TIPOCUENTA") == null) {
                CatTipoClientesDO doOrder = new CatTipoClientesDO();
                doOrder.setTacDescription("");
                List lTmp = 
                    CatTipoClientesDAO.select((CatTipoClientesDO)null, doOrder, 
                                              null);
                CatTipoClientesDO dotmp = new CatTipoClientesDO();
                dotmp.setTacId(-1);
                dotmp.setTacDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.TIPOCUENTA", (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.TIPOCUENTAEDICION") == null) {
                CatTipoClientesDO doOrder = new CatTipoClientesDO();
                doOrder.setTacDescription("");
                List lTmp = 
                    CatTipoClientesDAO.select((CatTipoClientesDO)null, doOrder, 
                                              null);
                sesion.setAttribute("admoncuenta.TIPOCUENTAEDICION", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.CLASECUENTA") == null) {
                CatClaseClientesDO doOrder = new CatClaseClientesDO();
                doOrder.setCacDescription("");
                List lTmp = 
                    CatClaseClientesDAO.select((CatClaseClientesDO)null, 
                                               doOrder, null);
                CatClaseClientesDO dotmp = new CatClaseClientesDO();
                dotmp.setCacId(-1);
                dotmp.setCacDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.CLASECUENTA", (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.CLASECUENTAEDICION") == 
                null) {
                CatClaseClientesDO doOrder = new CatClaseClientesDO();
                doOrder.setCacDescription("");
                List lTmp = 
                    CatClaseClientesDAO.select((CatClaseClientesDO)null, 
                                               doOrder, null);
                sesion.setAttribute("admoncuenta.CLASECUENTAEDICION", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.TARIFA") == null) {
                CatRatesDO doOrder = new CatRatesDO();
                doOrder.setRteDescription("");
                List lTmp = 
                    CatRatesDAO.select((CatRatesDO)null, doOrder, null);
                CatRatesDO dotmp = new CatRatesDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.TARIFA", (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.GIRO") == null) {
                CatGirosDO doOrder = new CatGirosDO();
                doOrder.setIndDescription("");
                List lTmp = 
                    CatGirosDAO.select((CatGirosDO)null, doOrder, null);
                CatGirosDO dotmp = new CatGirosDO();
                dotmp.setIndId(-1);
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.GIRO", (Object)lTmp);
            }
            sesion.setAttribute("admoncuenta.GIROEDICION", null);
            if (sesion.getAttribute("admoncuenta.GIROEDICION") == null) {
                AdmonCuentasForm forma = (AdmonCuentasForm)form;
                List lTmp = CatGirosDAO.getGiroEdicion(forma.getTarifa());
                CatGirosVO dotmp = new CatGirosVO();
                dotmp.setRteInd("-1");
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.GIROEDICION", (Object)lTmp);
            }

            if (sesion.getAttribute("giro.GIRID") == null) {
                CatGirosDO doOrder = new CatGirosDO();
                //doOrder.setRteId(0);
                doOrder.setIndDescription("");
                List lTmp = 
                    CatGirosDAO.select((CatGirosDO)null, doOrder, null);
                CatGirosDO dotmp = new CatGirosDO();
                dotmp.setIndId(-1);
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("giro.GIRID", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifa.TARID") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteId(0);
                List lTmp = 
                    CatTarifasDAO.select((CatTarifasDO)null, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifa.TARID", (Object)lTmp);
            }

            if (sesion.getAttribute("admoncuenta.ESTATUSALTA") == null) {
                sesion.setAttribute("admoncuenta.ESTATUSALTA", 
                                    (Object)Constants.getEstadosTACIN());
            }
            if (sesion.getAttribute("admoncuenta.TMEDIDOR") == null) {
                sesion.setAttribute("admoncuenta.TMEDIDOR", 
                                    (Object)Constants.getEstadosTSINO());
            }
            if (sesion.getAttribute("admoncuenta.TIPOCLIENTE") == null) {
                sesion.setAttribute("admoncuenta.TIPOCLIENTE", 
                                    (Object)Constants.getEstadosTFM());
            }
            if (sesion.getAttribute("admoncuenta.TIPOCOLONIA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznId(-1);
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneVO)null, 
                                                 doOrder, null);
                CatResidentialZoneVO dotmp = new CatResidentialZoneVO();
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.TIPOCOLONIA", (Object)lTmp);
            }
            if (sesion.getAttribute("admoncuenta.diametroToma") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                CatDiameterDO doFilter = new CatDiameterDO();
                doOrder.setDmtValue(0);
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);
                CatDiameterDO dotmp = new CatDiameterDO();
                dotmp.setDmtId(-1);
                dotmp.setDmtDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("admoncuenta.diametroToma", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

}
