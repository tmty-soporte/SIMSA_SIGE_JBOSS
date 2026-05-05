package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatInsenDO;
import com.tecmty.db.bean.CatInsenVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatInsenDAO;
import com.tecmty.struts.form.CatInsenForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Calendar;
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


public class CatInsenAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatInsenAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * self.insert      Lleva a cabo la inserción de una nueva cuenta INSEN en la base de datos.
     * self.update      Lleva a cabo la actualización de una cuenta INSEN existente.
     * self.edit        Lleva a cabo la busqueda de una cuenta para ponerla en Modo de Edición, para posteriormente 
     * hacer las correciones o actualizaciones deseadas.
     * self.view        Lleva a cabo la busqueda de una cuenta para ponerla en Modo de Vista, para visualizar las  
     * características que contiene la cuenta INSEN.
     * findAccount      Lleva a cabo la busqueda de una cuenta. Asigna el axn el valor de self.view para visualizar las
     * características de la cuenta INSEN.
     * find.Actualizado Busca una a mas cuentas INSEN según el valor ingresado por el usuario ( con su fecha de 
     * verificacion actualizada o vencida )
     * find.view        Lleva a cabo la busqueda de una cuenta INSEN que ha sido seleccionada desde la pantalla 
     * principal de INSEN. La pone Modo de Vista para visualizar las características que contiene 
     * dicha cuenta INSEN.
     * 
     * find             Entra una lista llamada regs en donde contiene los datos a desplegar en la pantalla. Dicha
     * lista ha sido llenada peviamente según la acción realizada. Finalmente preparara el Pager.
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginación de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepción en caso de un error en la lógica
     * @throws ServletException lanza excepción en caso de un error en la lógica
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        CatInsenForm insenForm = (CatInsenForm)form;
        List regs = null;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if ("self.insert".equals(forma.getAxn())) {
            long contador = 0;
            try {
                contador = 
                        CatInsenDAO.getValidacionFolioInsen(insenForm.getInseInsenFolio4e());
                if (contador == 0 || 
                    contador == Long.parseLong(insenForm.getAccId4e())) { //no lo tiene ninguna cuenta o lo tiene y esta inactiva y la cuenta es diferente de ella misma
                    ActionErrors aes = getErrors(request);
                    Connection con = null;
                    try {
                        con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                        DataObject doTmp = buildRowForInsert(forma, request);
                        insert(doTmp, con);
                        AccountsDO doAcc = new AccountsDO();
                        doAcc.setTacId(Constants.TAC_ID_INSEN);
                        AccountsDO doAccFilter = new AccountsDO();
                        doAccFilter.setAccId(((CatInsenDO)doTmp).getAccId());
                        AccountsDAO.update(doAcc, doAccFilter, con);
                        forma.reset(mapping, request);
                        con.commit();
                        forma.reset(mapping, request);
                        regs = find(buildFilterForFind(forma, request), null);
                        sRet = "find";
                    } catch (SQLException e) {
                        log.error(">>>>>>> E R R O R : " + e.getMessage());
                        forma.reset(mapping, request);
                        pager.setPager(null);
                        pager.setPageSize(1);
                        aes.add("insen.insenerror", 
                                new ActionMessage("insen.insenerror"));
                        saveErrors(request, aes);
                        request.setAttribute("insen.insenerror", "OK");
                        sRet = "success";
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
                            throw new SCAException(e);
                        }
                    }
                } else {
                    forma.reset(mapping, request);
                    pager.setPager(null);
                    pager.setPageSize(1);
                    request.setAttribute("insen.folioinsen", 
                                         Constants.INSEN_FOLIO_INSEN + ": " + 
                                         contador);
                    sRet = "success";
                }

            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            //regs = find(buildFilterForFind(forma, request), null);
            //sRet = "find";
        }
        if ("self.update".equals(forma.getAxn())) {
            //antes de hacer las actualizaciones tenemos que verificar que el campo INSE_INSEN_FOLIO no lo tenga otra cuenta y que este activa
            long contador = 0;
            try {
                contador = 
                        CatInsenDAO.getValidacionFolioInsen(insenForm.getInseInsenFolio4e());
                if (contador == 0 || 
                    contador == Long.parseLong(insenForm.getAccId4e())) { //no lo tiene ninguna cuenta o lo tiene y esta inactiva y la cuenta es diferente de ella misma
                    ActionErrors aes = getErrors(request);
                    Connection con = null;
                    try {
                        con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                        CatInsenDO doRow = 
                            (CatInsenDO)buildRowForUpdate(forma, request);
                        CatInsenDO doFilter = 
                            (CatInsenDO)buildFilterForUpdate(forma, request);
                        update(doRow, doFilter, con);
                        if (Constants.INACTIV.equals(doRow.getInseStatus())) { //si se inactiva el INSEN entonces el tipo de cuenta cambia a NORMAL (Definido por Carlos)
                            AccountsDO accRow = new AccountsDO();
                            AccountsDO accFilter = new AccountsDO();

                            accRow.setTacId(Constants.TAC_ID_NORMAL);
                            accFilter.setAccId(Long.parseLong(insenForm.getAccId4e()));
                            AccountsDAO.update(accRow, accFilter, con);

                        } else { //si se activa el INSEN el tipo de cuenta vuelve a hacer de INSEN
                            AccountsDO accRow = new AccountsDO();
                            AccountsDO accFilter = new AccountsDO();

                            accRow.setTacId(Constants.TAC_ID_INSEN);
                            accFilter.setAccId(Long.parseLong(insenForm.getAccId4e()));
                            AccountsDAO.update(accRow, accFilter, con);
                        }
                        con.commit();
                        forma.reset(mapping, request);
                        regs = find(buildFilterForFind(forma, request), null);
                        sRet = "find";
                    } catch (SQLException e) {
                        log.error("ERRROR " + e.getMessage());
                        forma.reset(mapping, request);
                        pager.setPager(null);
                        pager.setPageSize(1);
                        aes.add("insen.insenerror", 
                                new ActionMessage("insen.insenerror"));
                        saveErrors(request, aes);
                        request.setAttribute("insen.insenerror", "OK");
                        sRet = "success";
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
                } else {
                    forma.reset(mapping, request);
                    pager.setPager(null);
                    pager.setPageSize(1);
                    request.setAttribute("insen.folioinsen", 
                                         Constants.INSEN_FOLIO_INSEN + ": " + 
                                         contador);
                    sRet = "success";
                }

            } catch (SQLException e) {
                log.error(e.getMessage());
            }


        }
        if ("self.edit".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            try {
                DataObject doTmp = 
                    findCuenta(buildFilterForFindCuenta(forma), true);
                if (!CatInsenDAO.validateNewUserInsen(((CatInsenForm)forma).getAccId4e()))
                    request.setAttribute("cuentaAdeudada", 
                                         "Imposible realizar el Descuento<br><br>La cuenta no debe tener Adeudo");
                if (doTmp == null) {
                    forma.setAxn("self.view");
                    sRet = "editRow";
                } else {
                    request.setAttribute("insen", doTmp);
                    do2form4edit(doTmp, forma);
                    forma.setAxn("self.edit");
                    sRet = "editRow";
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("self.view".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            forma.setAxn("self.view");
            sRet = "editRow";
        }
        if ("findAccount".equals(forma.getAxn())) {
            try {
                DataObject doTmp = null;
                //Valida que no tenga Adeudo la cuenta a procesar
                doTmp = findCuenta(buildFilterForFindCuenta(forma), false);
                if (!CatInsenDAO.validateNewUserInsen(((CatInsenForm)forma).getAccId4e()))
                    request.setAttribute("cuentaAdeudada", 
                                         "Imposible realizar el Descuento<br><br>La cuenta no debe tener Adeudo");
                request.setAttribute("insen", doTmp);
                do2form4edit(doTmp, forma);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("self.view");
            sRet = "editRow";
        }
        if ("find.Actualizado".equals(forma.getAxn())) {
            CatInsenVO doRow = (CatInsenVO)buildFilterForFind(forma, request);
            doRow.setBuscaActualizado(insenForm.getBuscaActualizado());
            regs = CatInsenDAO.selectINSENVO((CatInsenVO)doRow, "acc_id");
            sRet = "find";
        }
        if ("find.view".equals(forma.getAxn())) {
            CatInsenVO doTmp = (CatInsenVO)buildRowForEdit(forma, request);
            insenForm.setInseId4e(String.valueOf(doTmp.getInseId()));
            regs = find(buildFilterForFindINSEN(insenForm), null);
            doTmp = (CatInsenVO)regs.get(0);
            insenForm.setAccId4e(String.valueOf(doTmp.getAccId()));
            try {
                if (CatInsenDAO.validateNewUserInsen(String.valueOf(doTmp.getAccId()))) {
                    request.setAttribute("insen", doTmp);
                } else {
                    doTmp = null;
                    request.setAttribute("cuentaAdeudada", 
                                         "Imposible realizar el Descuento<br><br>La cuenta no debe tener Adeudo");
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            do2form4edit(doTmp, insenForm);
            forma.setAxn("self.view");
            sRet = "editRow";
        }
        if ("find".equals(sRet)) {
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
        int iRet = 0;
        try {
            iRet = CatInsenDAO.insert((CatInsenDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatInsenDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatInsenDAO.update((CatInsenDO)doRow, (CatInsenDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)CatInsenDAO.select((CatInsenDO)doFilter, (CatInsenDO)null, 
                                                   conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            CatInsenDO doOrder = new CatInsenDO();
            doOrder.setAccId(0);
            lRet = CatInsenDAO.getINSENVO((CatInsenVO)doFilter, "ACC_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatInsenForm forma = (CatInsenForm)form;
        CatInsenDO doRow = new CatInsenDO();
        String sTmp = null;
        Date dNow = new Date();
        if ((sTmp = forma.getAccId4e()) != null)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getInseIfeFolio4e()) != null && sTmp.length() != 0)
            doRow.setInseIfeFolio((sTmp));
        if ((sTmp = forma.getInseInsenFolio4e()) != null && sTmp.length() != 0)
            doRow.setInseInsenFolio((sTmp));
        if ((sTmp = forma.getInseStatus4e()) != null && sTmp.length() != 0)
            doRow.setInseStatus(sTmp);
        doRow.setInseVerificationDate(dNow);
        if ((sTmp = forma.getInseExpireDate4e()) != null && 
            sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInseExpireDate(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        doRow.setInseInscriptionDate(dNow);
        if ((sTmp = forma.getComments4e()) != null && sTmp.length() != 0)
            doRow.setInseComment((sTmp));
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatInsenForm forma = (CatInsenForm)form;
        CatInsenDO doRow = new CatInsenDO();
        String sTmp = null;
        Date dNow = new Date();
        if ((sTmp = forma.getInseIfeFolio4e()) != null && sTmp.length() != 0)
            doRow.setInseIfeFolio((sTmp));
        if ((sTmp = forma.getInseInsenFolio4e()) != null && sTmp.length() != 0)
            doRow.setInseInsenFolio((sTmp));
        log.debug("estatus " + forma.getInseStatus4e());
        if ((sTmp = forma.getInseStatus4e()) != null && sTmp.length() != 0)
            doRow.setInseStatus(sTmp);
        doRow.setInseVerificationDate(dNow);
        if ((sTmp = forma.getInseExpireDate4e()) != null && 
            sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInseExpireDate(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getComments4e()) != null && sTmp.length() != 0)
            doRow.setInseComment((sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatInsenDO doFilter = new CatInsenDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatInsenForm forma = (CatInsenForm)form;
        CatInsenVO doRow = new CatInsenVO();
        String sTmp = null;
        if ((sTmp = forma.getInseInsenFolio()) != null && sTmp.length() != 0)
            doRow.setInseInsenFolio(sTmp);
        if ((sTmp = forma.getAccId()) != null && !sTmp.equals(""))
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getInseIfeFolio()) != null && sTmp.length() != 0)
            doRow.setInseIfeFolio((sTmp));
        //nuevos filtros
        if ((sTmp = forma.getFVerificacionBus()) != null && 
            sTmp.length() != 0) {
            try {
                Date fecha = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInseVerificationDate(fecha);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getFVencimientoBus()) != null && 
            sTmp.length() != 0) {
            try {
                Date fecha = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInseExpireDate(fecha);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getFInscripcionBus()) != null && 
            sTmp.length() != 0) {
            try {
                Date fecha = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInseInscriptionDate(fecha);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        //
        return doRow;
    }

    /**
     * Función que lleva a cabo la construccion de filtro para la busqueda de cuentas INSEN.
     * 
     * @param form  contiene los atributos de la forma a ser procesados
     * @return      regresa Objeto con el filtro
     */
    protected DataObject buildFilterForFindINSEN(FormBase form) {
        CatInsenForm forma = (CatInsenForm)form;
        CatInsenVO doRow = new CatInsenVO();
        String sTmp = null;
        if ((sTmp = forma.getInseId4e()) != null && !sTmp.equals(""))
            doRow.setInseId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatInsenVO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatInsenVO();

            try {
                doRow.setInseId(CatInsenDAO.getInseId(ids[i]));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatInsenDO doRow = new CatInsenDO();
        CatInsenForm forma = (CatInsenForm)form;
        doRow.setInseId(Long.parseLong(forma.getInseId4e()));
        return doRow;
    }

    public void do2form4edit(DataObject sourceDO, FormBase form) {
        CatInsenVO doRow = (CatInsenVO)sourceDO;
        CatInsenForm forma = (CatInsenForm)form;
        forma.setInseVerificationDate4e("");
        forma.setInseExpireDate4e("");
        forma.setInseIfeFolio4e("");
        forma.setInseInsenFolio4e("");
        forma.setComments4e("");
        if (doRow != null) {
            forma.setInseVerificationDate4e(doRow.getInseVerificationDateString());
            forma.setInseExpireDate4e(doRow.getInseExpireDateString());
            forma.setInseIfeFolio4e(doRow.getInseIfeFolio());
            forma.setInseInsenFolio4e(doRow.getInseInsenFolio());
            forma.setInseStatus4e(doRow.getInseStatus());
            forma.setInseId4e(String.valueOf(doRow.getInseId()));
            forma.setComments4e(doRow.getInseComment());
        }
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("insen.buscaActualizados") == null)
            sesion.setAttribute("insen.buscaActualizados", 
                                (Object)Constants.getEstadosTSINO());
        if (sesion.getAttribute("insen.Status") == null)
            sesion.setAttribute("insen.Status", 
                                (Object)Constants.getEstadosACIN());
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    /**
     * LLeva a cabo la contrucción  de filtro para la busqueda de Cuenta
     * 
     * @param form  contiene los atributos de la forma a ser procesados
     * @return      regresa Objeto filtro
     */
    public static DataObject buildFilterForFindCuenta(FormBase form) {
        CatInsenForm forma = (CatInsenForm)form;
        CatInsenVO doRow = new CatInsenVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId4e()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    /**
     * Lleva a cabo la busqueda de una cuenta existente o no en INSEN, para su futuro procesamiento, ya sea inserción
     * a INSEN o actualización
     * 
     * @param doFilter Objeto filtro que contiene la cuetna a ser buscada
     * @param editar variable que indica si se editará la cuenta en caso de ser encontrada
     * @return regresa Objeto con los datos encontrados
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected CatInsenVO findCuenta(DataObject doFilter, 
                                    boolean editar) throws SCAException {
        CatInsenVO voRet = null;
        try {
            voRet = CatInsenDAO.getInsenCuentaVO((CatInsenVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (editar && voRet != null) {
            Calendar cal = Calendar.getInstance();
            voRet.setInseVerificationDate(new Date(cal.getTimeInMillis()));
            cal.add(Calendar.YEAR, 1);
            voRet.setInseExpireDate(new Date(cal.getTimeInMillis()));
        }
        return voRet;
    }
}
