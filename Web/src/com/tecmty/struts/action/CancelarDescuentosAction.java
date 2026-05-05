package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AclaracionFactVO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.FoliosVO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.dao.CfdiControlStatusDAO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.DeshacerMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.struts.form.CancelarDescuentosForm;
import com.tecmty.struts.form.FormBase;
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


public class CancelarDescuentosAction extends ActionBase {
    private static Log log = LogFactory.getLog(CancelarDescuentosAction.class);
    private static final String CAN_DISC = "CANCELACION DESCUENTO EN PROCESO";

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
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
        FormBase forma = (FormBase)form;
        CancelarDescuentosForm fCancDescuentos = (CancelarDescuentosForm)forma;
        HttpSession sesion = request.getSession();
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        List regs = null;
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        String sRet = "success";
        boolean paginacion = false;
        boolean fromLegal = false;
        ActionErrors aes = getErrors(request);
        PayLocalizationsDO doPayLoc = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        //SI la localizacion no exite, manda a pagina de error
        if (doPayLoc.getPaylocId() == 0) {
            aes.add("mensajeDeError", 
                    new ActionMessage("login.noLocalizationDesc"));
            forma.setAxn("VACIO");
            sRet = "toIndex";
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            if (request.getAttribute("cancelarDescuentos.do:cancelarDescuentos.todo") != 
                null || 
                request.getAttribute("cancelarDescuentos.do:cancelarDescuentos.cuenta") != 
                null) {
                fCancDescuentos.setTipoDescuento("cuenta");
            } else if (request.getAttribute("cancelarDescuentos.do:cancelarDescuentos.folio") != 
                       null) {
                fCancDescuentos.setTipoDescuento("folio");
            }
            setViewEmpty(request, fCancDescuentos);
        }
        if ("viewEmpty".equals(forma.getAxn())) {
            paginacion = true;
            setViewEmpty(request, fCancDescuentos);
        }
        if ("cancelarDescuento".equals(forma.getAxn())) {
            String acc = "";
            String fol = "";
            if (fCancDescuentos.getTipoDescuento().equals("cuenta"))
                acc = fCancDescuentos.getAccId();
            else if (fCancDescuentos.getTipoDescuento().equals("folio"))
                fol = fCancDescuentos.getFolId();
            if (DiscountsMngr.getStatusById(fCancDescuentos.getHdiscId(), CAN_DISC).equals("")) {
                try {
                    DiscountsMngr.insertStatusById(fCancDescuentos.getHdiscId(),CAN_DISC);
                    //String id=DiscountsMngr.getIdById(fCancDescuentos.getHdiscId());
                    request.setAttribute("msjDisc", 
                                         DeshacerMngr.undoDiscount(fCancDescuentos.getHdiscId(), us.getUserId(), fCancDescuentos.getTipoDescuento(),request));
                } catch (Exception e) {
                    request.setAttribute("msjDisc", "Error");
                } finally {
                    String type=DiscountsMngr.getTypeById(fCancDescuentos.getHdiscId());
                    String id=DiscountsMngr.getIdById(fCancDescuentos.getHdiscId());
                    try{
                        if(type.equals("ACCOUNT"))
                            CfdiControlStatusDAO.borrarEstado(id,CAN_DISC,"");
                        else if (type.equals("FOLIO"))
                            CfdiControlStatusDAO.borrarEstado("",CAN_DISC,id);
                    } catch(SQLException e){
                        throw new SCAException(e);
                    }
                }
            } else {
                request.setAttribute("errorStatus", 
                                     "Esta factura se encuenta en Cancelación");
            }
            if ("cuenta".equals(fCancDescuentos.getTipoDescuento()))
                forma.setAxn("findAccount");
            else
                forma.setAxn("findFolio");
        }
        if ("findAccountFromLegal".equals(forma.getAxn())) {
            fromLegal = true;
            sesion.setAttribute("DescuentosJuridico", "true");
            forma.setAxn("findAccount");
        }
        if ("findAccount".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fCancDescuentos.getAccId())) {
                doTmp = findCuenta(buildFilterForFindCuenta(forma));
            }
            if (doTmp == null) {
                paginacion = true;
                setViewEmpty(request, fCancDescuentos);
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
                                "Imposible cancelar un Descuento<br><br>";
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
                        voAclaraFac.setAccId(Long.parseLong(fCancDescuentos.getAccId()));
                        //Validamos que la cuenta tenga datos correctos
                        if (band || 
                            ((voAclaraFac = AclaracionesMngr.getAclaracionesFacturacion(voAclaraFac)) == 
                             null)) {
                            regs = new ArrayList();
                            setViewEmpty(request, fCancDescuentos);
                        } else {
                            //Información de los Descuentos
                            regs = 
DeshacerMngr.cancelDiscount(fCancDescuentos.getAccId(), 
                            fCancDescuentos.getTipoDescuento(), 
                            voCLDISC.getLdiscId());
                            request.setAttribute("datosCliente", voTmp);
                            request.setAttribute("datosFactura", voAclaraFac);
                            request.setAttribute("tipoId", 
                                                 fCancDescuentos.getTipoDescuento());
                        }
                    }
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }
        if ("findFolio".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fCancDescuentos.getAccId())) {
                doTmp = findFolio(buildFilterForFindFolio(forma));
            }
            if (doTmp == null) {
                setViewEmpty(request, fCancDescuentos);
            } else {
                try {
                    FoliosVO voTmp = (FoliosVO)doTmp;
                    String cadena = null;
                    cadena = AclaracionesMngr.getCadenaFolio();
                    voTmp.setNumReferencia(AclaracionesMngr.calcReferenciaFolio(String.valueOf(voTmp.getFolId()),cadena));
                    paginacion = true;
                    CatLevelsDiscountsVO voCLDISC = null;
                    if ((voCLDISC = 
                         DiscountsMngr.getLevelDiscount(us.getUserId(), 0)) == 
                        null) {
                        aes.add("mensajeDeError", 
                                new ActionMessage("descuentos.noLevelDisc"));
                        sRet = "toIndex";
                    } else {
                        regs = 
DeshacerMngr.cancelDiscount(fCancDescuentos.getFolId(), 
                            fCancDescuentos.getTipoDescuento(), 
                            voCLDISC.getLdiscId());
                        request.setAttribute("datosUsuario", voCLDISC);
                        request.setAttribute("datosClienteFolio", voTmp);
                        request.setAttribute("tipoId", 
                                             fCancDescuentos.getTipoDescuento());
                    }
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
        }
        if (paginacion) {
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            navigate(pager, forma, sesion, request, us);
        }
        saveErrors(request, aes);
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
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
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    /**
     * Función que contruye la Vista Vacía a mostrar cuando sea necesario en la pantalla de descuentos.
     * Muestra vacío cualquier tipo de información que se despliegue en la pantalla de descuentos, además de incluir
     * atributos en el Request que deshabilitan opciones es la pantalla de descuentos.
     * 
     * @param request Request que estamos procesando
     */
    protected void setViewEmpty(HttpServletRequest request, 
                                CancelarDescuentosForm fCancDescuentos) {
        if ("cuenta".equals(fCancDescuentos.getTipoDescuento()) || 
            fCancDescuentos.getTipoDescuento() == null) {
            if (request.getAttribute("cancelarDescuentos.do:cancelarDescuentos.todo") != 
                null)
                fCancDescuentos.setRadioDescuento("cuenta");
            fCancDescuentos.setTipoDescuento("cuenta");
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
        } else if ("folio".equals(fCancDescuentos.getTipoDescuento())) {
            FoliosVO voFol = new FoliosVO();
            voFol.setFolId(0);
            voFol.setClnName("");
            voFol.setClnDirFis("");
            if (request.getAttribute("cancelarDescuentos.do:cancelarDescuentos.todo") != 
                null)
                fCancDescuentos.setRadioDescuento("folio");
            fCancDescuentos.setTipoDescuento("folio");
            request.setAttribute("tipoId", "folio");
            request.setAttribute("datosClienteFolio", voFol);
        }
    }

    /**
     * Crea filtro para buscar una Cuenta
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindCuenta(FormBase form) {
        CancelarDescuentosForm forma = (CancelarDescuentosForm)form;
        AccountsVO doRow = new AccountsVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    /**
     * Crea filtro para buscar un Folio
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindFolio(FormBase form) {
        CancelarDescuentosForm forma = (CancelarDescuentosForm)form;
        FoliosVO doRow = new FoliosVO();
        String sTmp = null;
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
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

    /**
     * Función que busca un folio y trae la descripción a mostrar.
     * 
     * @param doFilter filtro con la cuenta a buscar
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    private FoliosVO findFolio(DataObject doFilter) throws SCAException {
        FoliosVO voRet = null;
        try {
            voRet = FoliosDAO.getFolioVO((FoliosVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }
}
