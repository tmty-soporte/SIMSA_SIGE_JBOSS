package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.HisRetentionDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.RetentionDO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.HisRetentionDAO;
import com.tecmty.db.dao.PayLocalizationsDAO;
import com.tecmty.db.dao.RetentionDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ParcializarMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.RetencionCuentaForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.Collections;
import java.util.Date;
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


public class RetencionCuentaAction extends ActionBase {
    private static Log log = LogFactory.getLog(RetencionCuentaAction.class);

    /**
     * @AUTOR: SALVADOR MORENO
     * FUNCION QUE MANEJA EL FLUJO DE LA APLICACION, ACA SE DECLARA QUE SE DEBE HACER CON 
     * CADA UNO DE LOS AXN QUE SE RECIBEN DEL CLIENTE
     * @param mapping
     * @param form
     * @param request
     * @param response
     * @param pager
     * @return
     * @throws IOException
     * @throws ServletException
     * @throws com.tecmty.SCAException
     */
    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
        ActionErrors aes = getErrors(request);
        String sRet = "success"; // String que regresamos en esta función
        UserSession user = getUser(request); // creamos UserSession
        Date dNow = new Timestamp(System.currentTimeMillis());
        if (pager != null)
            pager.setPager(null);
        FormBase forma = (FormBase)form; // Cast a FormBase
        RetencionCuentaForm retencionCuentaForm = (RetencionCuentaForm)forma;
        RetentionDO retentionDO = new RetentionDO();
        HisRetentionDO hisRetentionDO = new HisRetentionDO();
        HttpSession sesion = request.getSession();
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        //--------------------------------------------------------------------------
        //--------------------VERIFICAMOS QUE ESTEMOS EN IP VALIDA------------------
        //--------------------------------------------------------------------------
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        if (doPAYLOC.getPaylocId() == 0) {
            aes.add("mensajeDeError", new ActionMessage("login.noLocalization"));
            saveErrors(request, aes);
            forma.setAxn("VACIO");
            sRet = "toIndex";
        } else {
            retentionDO.setPaymentLocId(doPAYLOC.getPaylocId());
            hisRetentionDO.setPaymentLocId(doPAYLOC.getPaylocId());
        }
        //--------------------------------------------------------------------------
        //--------------------AXN PARA RETENER LA CUENTA----------------------------
        //--------------------------------------------------------------------------
        if ("retener".equals(forma.getAxn())) {
            try {
                Connection con;
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                long cuenta = 
                    Long.valueOf(retencionCuentaForm.getCuenta()).longValue();
                //VALIDAMOS QUE LA CUENTA EXISTA
                AccountsDO accountsDO = new AccountsDO();
                accountsDO.setAccId(cuenta);
                accountsDO.setAccStatus(Constants.ACTIV);
                List regsAccounts = 
                    AccountsDAO.select(accountsDO, (AccountsDO)null, null);
                if (regsAccounts.size() != 0) {
                    //VALIDAMOS QUE LA CUENTA NO ESTE RETENIDA
                    RetentionDO retentionFilter = new RetentionDO();
                    retentionFilter.setAccId(cuenta);
                    retentionFilter.setRetnStatus(Constants.RETENIDA);
                    List regsRetention = 
                        RetentionDAO.select(retentionFilter, (RetentionDO)null, 
                                            null);
                    if (regsRetention.size() == 0) {
                        try {
                            //LLenamos DO para insertar en la tabla de Retention

                            retentionDO.setAccId(cuenta);
                            retentionDO.setLastUpdateDatetime(dNow);
                            retentionDO.setLastUpdateUser(user.getUserId());
                            if (retencionCuentaForm.getMotivo() != null && 
                                retencionCuentaForm.getMotivo() != "")
                                retentionDO.setRetnMotive(retencionCuentaForm.getMotivo());
                            retentionDO.setRetnStatus(Constants.RETENIDA);
                            retentionDO.setUserId(user.getUserId());
                            // Primero intentamos hacer un update por si la cuenta existe en tabla
                            RetentionDO updateRetFilter = new RetentionDO();
                            updateRetFilter.setAccId(cuenta);
                            long contador = 
                                RetentionDAO.update(retentionDO, updateRetFilter, 
                                                    con);
                            if (contador == 0) {
                                retentionDO.setCreatedDatetime(dNow);
                                retentionDO.setCreatedUser(user.getUserId());
                                contador = 
                                        RetentionDAO.insert(retentionDO, con);
                            }
                            //LLenamos DO para insertar en le tabla de HisRetention

                            hisRetentionDO.setAccId(cuenta);
                            hisRetentionDO.setCreatedDatetime(dNow);
                            hisRetentionDO.setCreatedUser(user.getUserId());
                            hisRetentionDO.setHisRetnId(AclaracionesMngr.getHisRetnId());
                            if (retencionCuentaForm.getMotivo() != null && 
                                retencionCuentaForm.getMotivo() != "")
                                hisRetentionDO.setHisRetnMotive(retencionCuentaForm.getMotivo());
                            hisRetentionDO.setHisRetnStatus(Constants.RETENIDA);
                            hisRetentionDO.setLastUpdateDatetime(dNow);
                            hisRetentionDO.setLastUpdateUser(user.getUserId());
                            hisRetentionDO.setUserId(user.getUserId());
                            contador = 
                                    contador + HisRetentionDAO.insert(hisRetentionDO, 
                                                                      con);
                            if (contador == 
                                2) { //Para confirmar que efectivamente se ven los cambios en ambas tablas
                                request.setAttribute("cuentaRetenida", 
                                                     new Long(cuenta));
                                con.commit();
                            } else { //Proceso de retencion incompleto
                                con.rollback();
                                aes.add("mensajeDeError", 
                                        new ActionMessage("retencionCuenta.rollback"));
                                saveErrors(request, aes);
                            }

                        } catch (Exception e) {
                            aes.add("mensajeDeError", 
                                    new ActionMessage("retencionCuenta.rollback"));
                            saveErrors(request, aes);
                            log.error(e.getMessage());
                            con.rollback();
                        } finally {
                            if (con != null)
                                con.close();
                        }
                    } else { //LA CUENTA ESTA RETENIDA 
                        if (con != null)
                            con.close();
                        PayLocalizationsDO payLocalizationDO = 
                            new PayLocalizationsDO();
                        payLocalizationDO.setPaylocId(((RetentionDO)regsRetention.get(0)).getPaymentLocId());
                        UsersDO usersDO = new UsersDO();
                        usersDO.setUserId(((RetentionDO)regsRetention.get(0)).getUserId());
                        UsersDO usersTmpoDO = 
                            (UsersDO)UsersDAO.select(usersDO, null, 
                                                     null).get(0);
                        String nombreCompleto = "";
                        if (usersTmpoDO.getName() != null)
                            nombreCompleto = 
                                    nombreCompleto + usersTmpoDO.getName();
                        if (usersTmpoDO.getLastName1() != null)
                            nombreCompleto = 
                                    nombreCompleto + " " + usersTmpoDO.getLastName1();
                        if (usersTmpoDO.getLastName2() != null)
                            nombreCompleto = 
                                    nombreCompleto + " " + usersTmpoDO.getLastName2();
                        aes.add("mensajeDeError", 
                                new ActionMessage("retencionCuenta.retenida", 
                                                ((PayLocalizationsDO)PayLocalizationsDAO.select(payLocalizationDO, 
                                                                                                null, 
                                                                                                null).get(0)).getPaylocDescription(), 
                                                nombreCompleto));
                        saveErrors(request, aes);
                    }


                } else { //LA CUENTA NO EXISTE
                    con.close();
                    aes.add("mensajeDeError", 
                            new ActionMessage("retencionCuenta.noExiste"));
                    saveErrors(request, aes);
                }

            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("retencionCuenta.rollback"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }
        //--------------------------------------------------------------------------
        //--------------------AXN PARA LIBERAR LA CUENTA----------------------------
        //--------------------------------------------------------------------------
        if ("liberar".equals(forma.getAxn())) {
            try {
                Connection con;
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                long banderaLibera = 0;
                long cuenta = 
                    Long.valueOf(retencionCuentaForm.getCuenta()).longValue();
                //VALIDAMOS QUE LA CUENTA EXISTA
                AccountsDO accountsDO = new AccountsDO();
                accountsDO.setAccId(cuenta);
                accountsDO.setAccStatus(Constants.ACTIV);
                List regsAccounts = 
                    AccountsDAO.select(accountsDO, (AccountsDO)null, null);
                if (regsAccounts.size() != 0) {
                    //VALIDAMOS QUE LA CUENTA ESTE RETENIDA
                    RetentionDO retentionFilter = new RetentionDO();
                    retentionFilter.setAccId(cuenta);
                    retentionFilter.setRetnStatus(Constants.RETENIDA);
                    List regsRetention = 
                        RetentionDAO.select(retentionFilter, (RetentionDO)null, 
                                            null);
                    if (regsRetention.size() != 0) {
                        //validamos que sea la misma cuenta o que tenga permiso para cualquier cuenta
                        List nivelList = 
                            ParcializarMngr.getNivelUsuario(user.getUserId());
                        if (nivelList.size() != 0) { //Tiene nivel?
                            if (((CatLevelsDiscountsVO)nivelList.get(0)).getLdiscFreeAll() == 
                                1) //nivel permite liberar siempre?
                                banderaLibera = 1;
                        }
                        RetentionDO doFilter = new RetentionDO();
                        doFilter.setAccId(cuenta);
                        doFilter.setUserId(user.getUserId());
                        doFilter.setRetnStatus(Constants.RETENIDA);
                        if (RetentionDAO.select(doFilter, null, null).size() != 
                            0)
                            banderaLibera = 1;
                        if (banderaLibera == 1) {
                            try {
                                //LLenamos DO para update en la tabla de Retention
                                retentionDO.setAccId(cuenta);
                                retentionDO.setLastUpdateDatetime(dNow);
                                retentionDO.setLastUpdateUser(user.getUserId());
                                if (retencionCuentaForm.getMotivo() != null && 
                                    retencionCuentaForm.getMotivo() != "")
                                    retentionDO.setRetnMotive(retencionCuentaForm.getMotivo());
                                retentionDO.setRetnStatus(Constants.LIBRE);
                                retentionDO.setUserId(user.getUserId());
                                // Solo hacemos update pk ya estamos validando no entrar si no existe registro
                                RetentionDO updateRetFilter = 
                                    new RetentionDO();
                                updateRetFilter.setAccId(cuenta);
                                long contador = 
                                    RetentionDAO.update(retentionDO, 
                                                        updateRetFilter, con);
                                //LLenamos DO para insertar en le tabla de HisRetention
                                hisRetentionDO.setAccId(cuenta);
                                hisRetentionDO.setCreatedDatetime(dNow);
                                hisRetentionDO.setCreatedUser(user.getUserId());
                                hisRetentionDO.setHisRetnId(AclaracionesMngr.getHisRetnId());
                                if (retencionCuentaForm.getMotivo() != null && 
                                    retencionCuentaForm.getMotivo() != "")
                                    hisRetentionDO.setHisRetnMotive(retencionCuentaForm.getMotivo());
                                hisRetentionDO.setHisRetnStatus(Constants.LIBRE);
                                hisRetentionDO.setLastUpdateDatetime(dNow);
                                hisRetentionDO.setLastUpdateUser(user.getUserId());
                                hisRetentionDO.setUserId(user.getUserId());
                                contador = 
                                        contador + HisRetentionDAO.insert(hisRetentionDO, 
                                                                          con);
                                if (contador == 
                                    2) { //Para confirmar que efectivamente se ven los cambios en ambas tablas
                                    request.setAttribute("cuentaLiberada", 
                                                         new Long(cuenta));
                                    con.commit();
                                } else { //Proceso de retencion incompleto
                                    con.rollback();
                                    aes.add("mensajeDeError", 
                                            new ActionMessage("retencionCuenta.rollback"));
                                    saveErrors(request, aes);
                                }

                            } catch (Exception e) {
                                aes.add("mensajeDeError", 
                                        new ActionMessage("retencionCuenta.rollback"));
                                saveErrors(request, aes);
                                log.error(e.getMessage());
                                con.rollback();
                            } finally {
                                if (con != null)
                                    con.close();
                            }
                        } else { //Cuenta Retenida por otro usuario
                            if (con != null)
                                con.close();
                            PayLocalizationsDO payLocalizationDO = 
                                new PayLocalizationsDO();
                            payLocalizationDO.setPaylocId(((RetentionDO)regsRetention.get(0)).getPaymentLocId());
                            UsersDO usersDO = new UsersDO();
                            usersDO.setUserId(((RetentionDO)regsRetention.get(0)).getUserId());
                            UsersDO usersTmpoDO = 
                                (UsersDO)UsersDAO.select(usersDO, null, 
                                                         null).get(0);
                            String nombreCompleto = "";
                            if (usersTmpoDO.getName() != null)
                                nombreCompleto = 
                                        nombreCompleto + usersTmpoDO.getName();
                            if (usersTmpoDO.getLastName1() != null)
                                nombreCompleto = 
                                        nombreCompleto + " " + usersTmpoDO.getLastName1();
                            if (usersTmpoDO.getLastName2() != null)
                                nombreCompleto = 
                                        nombreCompleto + " " + usersTmpoDO.getLastName2();
                            aes.add("mensajeDeError", 
                                    new ActionMessage("retencionCuenta.retenida", 
                                                    ((PayLocalizationsDO)PayLocalizationsDAO.select(payLocalizationDO, 
                                                                                                    null, 
                                                                                                    null).get(0)).getPaylocDescription(), 
                                                    nombreCompleto));
                            saveErrors(request, aes);
                        }

                    } else { //LA CUENTA NO ESTA RETENIDA 
                        if (con != null)
                            con.close();
                        aes.add("mensajeDeError", 
                                new ActionMessage("retencionCuenta.libre"));
                        saveErrors(request, aes);
                    }


                } else { //LA CUENTA NO EXISTE
                    con.close();
                    aes.add("mensajeDeError", 
                            new ActionMessage("retencionCuenta.noExiste"));
                    saveErrors(request, aes);
                }

            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("retencionCuenta.rollback"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }


        return sRet;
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

    protected List find(DataObject doFilter, Connection conGlobal) {
        return Collections.EMPTY_LIST;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }
}
