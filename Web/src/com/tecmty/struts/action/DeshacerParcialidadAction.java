
package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AclaracionFactVO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.DeshacerMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.UndoParcialityForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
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


public class DeshacerParcialidadAction extends ActionBase {

    private static Log log = LogFactory.getLog(AdmonCuentasAction.class);


    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        boolean paginacion = false;
        List regs = null;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        int pgSize = us.getPageSize();
        boolean fromLegal = false;
        ActionErrors aes = getErrors(request);
        //UserSession user = getUser(request);


        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        UndoParcialityForm fDesParcializar = (UndoParcialityForm)forma;
        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            setViewEmpty(request, fDesParcializar, sesion);
        }

        if ("undoPartialityAccount".equals(fDesParcializar.getAxn())) {
            fDesParcializar.setAccId(String.valueOf(((AccountsVO)sesion.getAttribute("datos")).getAccId()));
            request.setAttribute("msjParcCuenta", 
                                 DeshacerMngr.undoPartialities("", 
                                                               fDesParcializar.getAccId(), 
                                                               us.getUserId()));
            forma.setAxn("findAccount");
            sRet = "success";
        }
        if ("viewEmpty".equals(forma.getAxn())) {
            paginacion = true;
            setViewEmpty(request, fDesParcializar, sesion);
        }
        if ("findAccountFromLegal".equals(forma.getAxn())) {
            fromLegal = true;
            sesion.setAttribute("ParcialidadesJuridico", "true");
            forma.setAxn("findAccount");
        }
        if ("findAccount".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fDesParcializar.getAccId())) {
                doTmp = findCuenta(buildFilterForFindCuenta(forma));
            }
            if (doTmp == null) {
                paginacion = true;
                setViewEmpty(request, fDesParcializar, sesion);
            } else {
                try {
                    boolean band = false;
                    paginacion = true;
                    AccountsVO voTmp = (AccountsVO)doTmp;
                    CatLevelsDiscountsVO voCLDISC = null;
                    //Validamos que el usuario tengo permiso de descuento
                    if ((voCLDISC = 
                         DiscountsMngr.getLevelDiscount(us.getUserId(), 0)) == 
                        null) {
                        aes.add("mensajeDeError", 
                                new ActionMessage("descuentos.noLevelDisc"));
                        sRet = "toIndex";
                    } else {
                        //Si el usuario descuento es Nivel 1, le daremos permiso de Jurídico
                        if (voCLDISC.getLdiscId() == 
                            Constants.ID_SUPERUSUARIO_DESC)
                            fromLegal = true;
                        //Validamos una cuenta en juridico y el permiso del usuario de cancelar el descuento
                        if ((voTmp.getInLegal() != null || 
                             "".equals(voTmp.getInLegal()) || 
                             "null".equals(voTmp.getInLegal())) && 
                            !fromLegal) {
                            String sError = 
                                "Imposible cancelar Parcialidad<br><br>";
                            sError += voTmp.getInLegal();
                            request.setAttribute("cuentaInvalida", sError);
                            band = true;
                        } else
                        //Validamos que este en Jurídco para desplegar mensaje
                        if (voTmp.getInLegal() != null || 
                            "".equals(voTmp.getInLegal()) || 
                            "null".equals(voTmp.getInLegal())) {
                            String sError = voTmp.getInLegal();
                            request.setAttribute("cuentaJuridico", sError);
                        }
                        voTmp.setMesFacturado("aclara.mes_" + 
                                              voTmp.getMesFacturado().substring(4, 
                                                                                6));
                        AclaracionFactVO voAclaraFac = new AclaracionFactVO();
                        voAclaraFac.setAccId(Long.parseLong(fDesParcializar.getAccId()));
                        //Validamos que la cuenta tenga datos correctos
                        if (band || 
                            ((voAclaraFac = AclaracionesMngr.getAclaracionesFacturacion(voAclaraFac)) == 
                             null)) {
                            regs = new ArrayList();
                            setViewEmpty(request, fDesParcializar, sesion);
                        } else {
                            //Información de los Descuentos
                            //regs = DeshacerMngr.cancelDiscount(fDesParcializar.getAccId(),fDesParcializar.getTipoDescuento(), voCLDISC.getLdiscId());
                            /////////////////////******************************************///////////////////////////
                            /////////////////////******************************************///////////////////////////
                            //if ("parcialidadesView".equals(forma.getAxn())) {
                            if ("".equals(fDesParcializar.getAccId()))
                                fDesParcializar.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());

                            List lParcialidades = new ArrayList();
                            if (DeshacerMngr.getNivelUsuario(us.getUserId()) == 
                                Constants.ID_SUPERUSUARIO_DESC)
                                lParcialidades = 
                                        DeshacerMngr.getPartialityAccounts(fDesParcializar.getAccId());
                            else if (DeshacerMngr.getNivelUsuario(us.getUserId()) > 
                                     0)
                                lParcialidades = 
                                        DeshacerMngr.getPartialityAccountsSysdate(fDesParcializar.getAccId());
                            //List lParcialidades = DeshacerMngr.getPartialityAccounts(fDesParcializar.getAccId());
                            List lParcialidades2 = new ArrayList();
                            List lAux = new ArrayList();
                            if (lParcialidades != null) {
                                lAux.add(lParcialidades.get(0));
                                lParcialidades2 = 
                                        AclaracionesMngr.getParcialidad(lAux);
                                regs = lParcialidades2;
                            }
                            //sRet = "parcialidades";
                            /////////////////////******************************************///////////////////////////
                            /////////////////////******************************************///////////////////////////
                            request.setAttribute("datosCliente", voTmp);
                            sesion.setAttribute("datos", voTmp);
                            request.setAttribute("datosFactura", voAclaraFac);
                            //request.setAttribute("tipoId",fCancDescuentos.getTipoDescuento());

                        }
                    }
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }
        if (paginacion) {
            pager.setPager(regs);
            pager.setPageSize(pgSize);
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

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    /**
     * Crea filtro para buscar una Cuenta
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindCuenta(FormBase form) {
        UndoParcialityForm forma = (UndoParcialityForm)form;
        AccountsVO doRow = new AccountsVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    /**
     * Función que busca una cuenta y trae la descripción a mostrar.
     * 
     * @param doFilter filtro con la cuenta a buscar
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    private AccountsVO findCuenta(DataObject doFilter) throws SCAException {
        AccountsVO voRet = null;
        try {
            voRet = AccountsDAO.getCuentaAclaraciones((AccountsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, 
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
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    /**
     * Función que contruye la Vista Vacía a mostrar cuando sea necesario en la pantalla de descuentos.
     * Muestra vacío cualquier tipo de información que se despliegue en la pantalla de descuentos, además de incluir
     * atributos en el Request que deshabilitan opciones es la pantalla de descuentos.
     * 
     * @param request Request que estamos procesando
     */
    protected void setViewEmpty(HttpServletRequest request, 
                                UndoParcialityForm fDesParcializar, 
                                HttpSession sesion) {
        AccountsVO voAcc = new AccountsVO();
        voAcc.setAccId(0);
        voAcc.setClienteName("");
        voAcc.setRteId(-1);
        voAcc.setMesFacturado("aclara.vacio");
        voAcc.setLocationNum("");
        voAcc.setClienteName("");
        voAcc.setDireccion("");
        voAcc.setClnDirFis("");
        voAcc.setClienteDireccion("");
        voAcc.setAccDA("");
        AclaracionFactVO voAFact = new AclaracionFactVO();
        voAFact.setAccId(0);
        voAFact.setAccAverageConsumption(0);
        voAFact.setAccFixConsumption(0);
        voAFact.setAccSuggestedConsumption(0);
        voAFact.setCutDate(null);
        voAFact.setDmtDescription("");
        voAFact.setDueMonths(0);
        voAFact.setIndDescription("");
        voAFact.setInstalationDate(null);
        voAFact.setTotalEnergy(0);
        voAFact.setLimInfAnt(null);
        voAFact.setLimSupAnt(null);
        voAFact.setMbrDescription("");
        voAFact.setMetId(0);
        voAFact.setMetIdString("");
        voAFact.setRteDescription("");
        request.setAttribute("tipoId", "cuenta");
        request.setAttribute("datosCliente", voAcc);
        request.setAttribute("datosFactura", voAFact);
        sesion.removeAttribute("datos");
    }
}

