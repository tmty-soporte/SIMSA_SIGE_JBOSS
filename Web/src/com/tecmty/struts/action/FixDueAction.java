package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AclaracionFactVO;
import com.tecmty.db.bean.FoliosVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.DeshacerMngr;
import com.tecmty.struts.form.FixDueForm;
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
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class FixDueAction extends ActionBase {
    private static Log log = LogFactory.getLog(FixDueAction.class);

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
        FixDueForm fFixDue = (FixDueForm)forma;
        HttpSession sesion = request.getSession();
        List regs = null;
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        String sRet = "success";
        boolean paginacion = false;
        ActionErrors aes = getErrors(request);
        /*
        PayLocalizationsDO doPayLoc =
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr());
        //SI la localizacion no exite, manda a pagina de error
        if (doPayLoc.getPaylocId() == 0) {
            aes.add("mensajeDeError",
                    new ActionMessage("login.noLocalizationDesc"));
            forma.setAxn("VACIO");
            sRet = "toIndex";
        }*/
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            if ("".equals(fFixDue.getTipoFix()) || 
                " ".equals(fFixDue.getTipoFix()) || 
                fFixDue.getTipoFix() == null)
                fFixDue.setTipoFix("cuenta");
            setViewEmpty(request, fFixDue);
        }
        if ("viewEmpty".equals(forma.getAxn())) {
            paginacion = true;
            setViewEmpty(request, fFixDue);
        }
        if ("corrigeSaldo".equals(forma.getAxn())) {
            request.setAttribute("msjFix", 
                                 DeshacerMngr.fixDue(fFixDue.getMovId(), 
                                                     us.getUserId(), 
                                                     fFixDue.getTipoFix()));
            if ("cuenta".equals(fFixDue.getTipoFix()))
                forma.setAxn("findAccount");
            else
                forma.setAxn("findFolio");
        }
        if ("findAccount".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fFixDue.getAccId())) {
                doTmp = findCuenta(buildFilterForFindCuenta(forma));
            }
            if (doTmp == null) {
                paginacion = true;
                setViewEmpty(request, fFixDue);
            } else {
                try {
                    paginacion = true;
                    AccountsVO voTmp = (AccountsVO)doTmp;
                    voTmp.setMesFacturado("aclara.mes_" + 
                                          voTmp.getMesFacturado().substring(4, 
                                                                            6));
                    AclaracionFactVO voAclaraFac = new AclaracionFactVO();
                    voAclaraFac.setAccId(Long.parseLong(fFixDue.getAccId()));
                    //Validamos que la cuenta tenga datos correctos
                    if ((voAclaraFac = 
                         AclaracionesMngr.getAclaracionesFacturacion(voAclaraFac)) == 
                        null) {
                        regs = new ArrayList();
                        setViewEmpty(request, fFixDue);
                    } else {
                        //Información de los Descuentos
                        regs = 
DeshacerMngr.getMovsToFix(fFixDue.getAccId(), fFixDue.getTipoFix());
                        request.setAttribute("datosCliente", voTmp);
                        request.setAttribute("datosFactura", voAclaraFac);
                        request.setAttribute("tipoId", fFixDue.getTipoFix());
                    }
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }
        if ("findFolio".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fFixDue.getAccId())) {
                doTmp = findFolio(buildFilterForFindFolio(forma));
            }
            if (doTmp == null) {
                setViewEmpty(request, fFixDue);
            } else {
                try {
                    FoliosVO voTmp = (FoliosVO)doTmp;
                    String cadena = null;
                    cadena = AclaracionesMngr.getCadenaFolio();
                    voTmp.setNumReferencia(AclaracionesMngr.calcReferenciaFolio(String.valueOf(voTmp.getFolId()),cadena));
                    paginacion = true;
                    regs = 
DeshacerMngr.getMovsToFix(fFixDue.getFolId(), fFixDue.getTipoFix());
                    request.setAttribute("datosClienteFolio", voTmp);
                    request.setAttribute("tipoId", fFixDue.getTipoFix());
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
                                FixDueForm fFixDue) {
        if ("cuenta".equals(fFixDue.getTipoFix()) || 
            fFixDue.getTipoFix() == null) {
            fFixDue.setRadioFix("cuenta");
            fFixDue.setTipoFix("cuenta");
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
        } else if ("folio".equals(fFixDue.getTipoFix())) {
            FoliosVO voFol = new FoliosVO();
            voFol.setFolId(0);
            voFol.setClnName("");
            voFol.setClnDirFis("");
            fFixDue.setRadioFix("folio");
            fFixDue.setTipoFix("folio");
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
        FixDueForm forma = (FixDueForm)form;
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
        FixDueForm forma = (FixDueForm)form;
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
