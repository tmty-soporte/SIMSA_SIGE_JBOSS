package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatConditionalMotiveDO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.ConditionalDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatConditionalMotiveDAO;
import com.tecmty.db.dao.ConditionalDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ParcializarMngr;
import com.tecmty.struts.form.CondicionaCuentaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.Calendar;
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


public class CondicionaCuentaAction extends ActionBase {
    private static Log log = LogFactory.getLog(CondicionaCuentaAction.class);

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
        CondicionaCuentaForm condicionaCuentaForm = 
            (CondicionaCuentaForm)forma;
        ConditionalDO conditionalDO = new ConditionalDO();
        HttpSession sesion = request.getSession();
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        //--------------------------------------------------------------------------
        //--------------------VERIFICAMOS QUE ESTEMOS EN IP VALIDA------------------
        //--------------------------------------------------------------------------
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        if (doPAYLOC.getPaylocId() == 0) {
            aes.add("mensajeDeError", new ActionMessage("login.noLocalization"));
            forma.setAxn("VACIO");
            sRet = "toIndex";
        }
        //--------------------------------------------------------------------------
        //--------------------AXN PARA CONDICIONAR LA CUENTA----------------------------
        //--------------------------------------------------------------------------
        if ("condicionar".equals(forma.getAxn())) {
            try {
                Connection con;
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                long cuenta = 
                    Long.valueOf(condicionaCuentaForm.getCuenta()).longValue();
                //VALIDAMOS QUE LA CUENTA EXISTA
                AccountsDO accountsDO = new AccountsDO();
                accountsDO.setAccId(cuenta);
                accountsDO.setAccStatus(Constants.ACTIV);
                List regsAccounts = 
                    AccountsDAO.select(accountsDO, (AccountsDO)null, null);
                if (regsAccounts.size() != 0) {
                    //Validamos los meses maximos permitidos de condicionamiento del usuario
                    List nivelList = 
                        ParcializarMngr.getNivelUsuario(user.getUserId());
                    if (nivelList.size() != 0) { //Tiene nivel?
                        if (((CatLevelsDiscountsVO)nivelList.get(0)).getLdiscCondMonths() >= 
                            Long.parseLong(condicionaCuentaForm.getPeriodo())) {
                            Calendar cal = Calendar.getInstance();
                            long lInicial = cal.get(Calendar.DATE);
                            long lMes = cal.get(Calendar.MONTH) + 1;
                            long lAno = cal.get(Calendar.YEAR);
                            long lDia = lInicial;
                            long nmeses = 
                                Long.parseLong(condicionaCuentaForm.getPeriodo());
                            while (nmeses != 0) {
                                nmeses--;
                                lMes++;
                                if (lMes > 12) { //Verifico si salto año
                                    lMes = lMes - 12;
                                    lAno++;
                                }
                                if (lMes == 2 && lDia > 28)
                                    if (lAno % 4 == 0 && 
                                        ((lAno % 100 != 0) || (lAno % 400 == 
                                                               0)))
                                        lDia = 29;
                                    else
                                        lDia = 28;
                                if (lDia == 31 && 
                                    (lMes == 4 || lMes == 6 || lMes == 9 || 
                                     lMes == 11))
                                    lDia = 30;
                            }
                            String dia = Long.toString(lDia);
                            String mes = Long.toString(lMes);
                            String ano = Long.toString(lAno);
                            if (lDia < 10)
                                dia = "0" + dia;
                            if (lMes < 10)
                                mes = "0" + mes;
                            String fechaFin = dia + "/" + mes + "/" + ano;
                            try {
                                Date endDate = 
                                    Constants.DATE_FORMAT.parse(fechaFin);
                                try {
                                    ConditionalDO verificaDO = 
                                        new ConditionalDO();
                                    verificaDO.setAccId(cuenta);
                                    verificaDO.setCondEndDate(endDate);
                                    if (ConditionalDAO.select(verificaDO, null, 
                                                              null).size() == 
                                        0) {
                                        //LLenamos DO para insertar condicionamiento

                                        conditionalDO.setCondId(AclaracionesMngr.getCondId());
                                        conditionalDO.setAccId(cuenta);
                                        conditionalDO.setCondEndDate(endDate);
                                        conditionalDO.setCondMonths(Long.parseLong(condicionaCuentaForm.getPeriodo()));
                                        conditionalDO.setCreatedDatetime(dNow);
                                        conditionalDO.setCreatedUser(user.getUserId());
                                        if (condicionaCuentaForm.getMotivo() != 
                                            null && 
                                            condicionaCuentaForm.getMotivo() != 
                                            "")
                                            conditionalDO.setCondMotive(condicionaCuentaForm.getMotivo());
                                        if (ConditionalDAO.insert(conditionalDO, 
                                                                  con) == 
                                            1) { //Inserto y confirmo insercion
                                            ConditionalDAO.updateOldConditional(cuenta);
                                            request.setAttribute("cuentaCondicionada", 
                                                                 new Long(cuenta));
                                            con.commit();
                                        } else { //Proceso de retencion incompleto
                                            con.rollback();
                                            aes.add("mensajeDeError", 
                                                    new ActionMessage("condicionaCuenta.rollback"));
                                            saveErrors(request, aes);
                                        }
                                    } else { //EXISTE CONDICIONAMIENTO PARA CUENTA CON ESA FECHA FIN
                                        aes.add("mensajeDeError", 
                                                new ActionMessage("condicionaCuenta.existe"));
                                        saveErrors(request, aes);
                                    }


                                } catch (Exception e) {
                                    aes.add("mensajeDeError", 
                                            new ActionMessage("condicionaCuenta.rollback"));
                                    saveErrors(request, aes);
                                    log.error(e.getMessage());
                                    con.rollback();
                                } finally {
                                    if (con != null)
                                        con.close();
                                }
                            } catch (ParseException e) {
                                con.close();
                                log.error(e.getMessage());
                            }
                        } else { //SOBREPASAS EL PERMISO MAXIMO DE MESES 
                            con.close();
                            aes.add("mensajeDeError", 
                                    new ActionMessage("condicionaCuenta.sobrepasaMeses"));
                            saveErrors(request, aes);
                        }

                    } else { //NO TIENES PERMISOS PARA CONDICIONAR 
                        con.close();
                        aes.add("mensajeDeError", 
                                new ActionMessage("condicionaCuenta.noPermiso"));
                        saveErrors(request, aes);
                    }
                } else { //LA CUENTA NO EXISTE
                    con.close();
                    aes.add("mensajeDeError", 
                            new ActionMessage("condicionaCuenta.noExiste"));
                    saveErrors(request, aes);
                }
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("condicionaCuenta.rollback"));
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


    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("catConditionalMotive.motivo") == null) {
                CatConditionalMotiveDO doOrder = new CatConditionalMotiveDO();
                CatConditionalMotiveDO doFilter = new CatConditionalMotiveDO();
                doOrder.setCcmId(Constants.AUT);
                doFilter.setCcmStatus(Constants.ACTIV);
                List lTmp = 
                    CatConditionalMotiveDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("catConditionalMotive.motivo", 
                                    (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }


}
