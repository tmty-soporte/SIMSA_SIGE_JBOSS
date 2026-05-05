package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AclaracionFactVO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.HisDefermentDO;
import com.tecmty.db.bean.HisDefermentVO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.HisDefermentDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.struts.form.AplazamientosForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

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
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class AplazamientosAction extends ActionBase {
    private static Log log = LogFactory.getLog(AplazamientosAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        AplazamientosForm af = (AplazamientosForm)form;
        //af.setFechaAplazamiento(" "); Estaba comentado por Luis Angel de la Torre
        boolean fromLegal = false;
        Date dNow = new Timestamp(System.currentTimeMillis());
        ActionErrors aes = getErrors(request);
        HttpSession sesion = request.getSession();
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        PayLocalizationsDO doPayLoc = null;
        //SI la localizacion no exite, manda a pagina de error
        try {
            doPayLoc = (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(),validaIp);
        } catch (SCAException e) {
            log.error("Error al obtener la Localización. " + e.getMessage());
        }
        if (doPayLoc == null || doPayLoc.getPaylocId() == 0) {
            aes.add("mensajeDeError", 
                    new ActionMessage("login.noLocalizationDesc"));
            af.setAxn("VACIO");
            sRet = "toIndex";
        }    
        if (af.getAxn() == null || "".equals(af.getAxn())) {
            setViewEmpty(request, sesion);
        }
        if ("insertAplaza".equals(af.getAxn())){
            HisDefermentVO voAplaza;
            try {
                Connection con;
                con = DBConnector.getConnectionReadCommitted(  Constants.URL_STR, 
                                                               Constants.DO_SCHEMA, 
                                                               Constants.PASSWORD, 
                                                               Constants.DATASOURCE_NAME, 
                                                               Constants.DATA_SOURCE_CONNECTION, 
                                                               Constants.DRIVER);
                try {
                    if(sesion.getAttribute("datosBusqueda") == null)
                        throw new Exception ("Acción de navegación no permitida");
                    af.setAccId(af.getAccIdAux());
                    voAplaza = HisDefermentDAO.getDat4Aplaza(af.getAccId());
                    voAplaza.setHdefId(HisDefermentDAO.getDefermentId(con));
                    insert(buildAplazamiento(voAplaza, af, doPayLoc.getPaylocId(), us.getUserId(), dNow), con);
                    HisDefermentDAO.aplicaAplazoMovs(voAplaza.getHdefId(), af.getAccId(), voAplaza.getHdefPeriod(), con);
                    request.setAttribute("aplazoCorrecto", af.getFechaAplazamiento());
                    af.setHdefId(String.valueOf(voAplaza.getHdefId()));
                    request.setAttribute("imprimeAplazo","OK");
                    sesion.removeAttribute("datosBusqueda");
                    con.commit();
                    //con.rollback();
                } catch (Exception e) {
                    log.error("Error al insertar el Aplazamiento : " + e.getMessage());
                    request.setAttribute("invalido","Imposible realizar la petición. Favor de comunicarse con el administrador del sistema");
                    con.rollback();
                } finally {
                    if (con != null)
                        con.close();
                }
            } catch (SQLException e) {
                sRet = "ERROR" + e.getMessage();
                log.error(e.getMessage());
            }
            setViewEmpty(request, sesion);
        }
        if ("findDatAplaza".equals(af.getAxn())) {
            DataObject doTmp = null;
            try {
                if (!"".equals(af.getAccId())) {
                    doTmp = findCuenta(buildFilterForFindCuenta(af));
                }
                if (doTmp == null) {
                    setViewEmpty(request, sesion);
                } else {
                    
                    boolean band = false;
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
                                "Imposible aplazar un pago<br><br>";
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
                        voAclaraFac.setAccId(Long.parseLong(af.getAccId()));
                        //Validamos que la cuenta tenga datos correctos
                        if (band || 
                            ((voAclaraFac = AclaracionesMngr.getAclaracionesFacturacion(voAclaraFac)) == 
                             null)) {
                            setViewEmpty(request, sesion);
                        } else {
                            //Información del pago a Aplazar
                            HisDefermentVO voAplaza = HisDefermentDAO.getDat4Aplaza(af.getAccId());
                            boolean valido = true;
                            if(valido && voAplaza.getNumMovsAplaza() > 0){
                                request.setAttribute("invalido","Se ha identificado que el adeudo pertenece a un aplazamiento anterior");
                                valido = false;
                            }
                            if(valido && voAplaza.getVencido().equals("TRUE")){
                                request.setAttribute("invalido","Cuenta vencida el día " + voAplaza.getHdefDueDateString());
                                valido = false;
                            }
                            if(valido && voAplaza.getNumCortes() > 0){
                                request.setAttribute("invalido", "Se han identificado " + voAplaza.getNumCortes() + " corte(s) a la cuenta");
                                valido = false;
                            }
                            if(valido && voAplaza.getHdefAmount() < voAplaza.getHdefMontoMin()){
                                request.setAttribute("invalido","El monto mínimo a Aplazar debe ser de " + Constants.CURRENCY_FORMAT.format(voAplaza.getHdefMontoMin()));
                                valido = false;
                            }
                            if(valido && voAplaza.getHdefUltAno() >= voAplaza.getHdefNumPermitido()){
                                request.setAttribute("invalido", "Se han identificado " + voAplaza.getHdefUltAno() + " aplazamientos en el último año");
                                valido = false;
                            }
                            if(voAplaza.getHdefAmount() >= voAplaza.getHdefMontoMax()){
                                request.setAttribute("requiereAut","OK");
                                af.setReqAutoriz("SI");
                            }
                            else
                                af.setReqAutoriz("NO");
                            af.setMaxDias(String.valueOf(voAplaza.getHdefDiasMax()));
                            af.setFechaVenc(voAplaza.getHdefDueDateString());
                            //af.setFechaMax(voAplaza.getDiaMaxAplazaString());
                            af.setFechaMax(voTmp.getFechaLimiteString());
                            af.setAccIdAux(String.valueOf(voAplaza.getAccId()));
                            request.setAttribute("accAplaza", voAplaza);
                            request.setAttribute("datosCliente", voTmp);
                            request.setAttribute("datosFactura", voAclaraFac);
                            sesion.setAttribute("datosBusqueda","OK");
                        }
                    }
                }
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }
        saveErrors(request, aes);
        af.setAccId("");
        return sRet;
    }
    
    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       ServletException, 
                                                       SCAException {
        AplazamientosForm af = (AplazamientosForm)form;
        UserSession user = getUser(request);
        ActionForward afRet = null;
        HttpSession session = request.getSession();
        if ("doForward.printAplaza".equals(af.getAxn())) {
            long rdtId = 0;
            try {
                rdtId = HisDefermentDAO.insert4PrintAplaza(af.getHdefId() ,user.getUserId());
                ReportCaller rc = new ReportCaller("REP33_APLAZAMIENTOS.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        return afRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = HisDefermentDAO.insert((HisDefermentDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
HisDefermentDAO.update((HisDefermentDO)doRow, (HisDefermentDO)doFilter, conGlobal);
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
                    (DataObject)HisDefermentDAO.select((HisDefermentDO)doFilter, (HisDefermentDO)null, 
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
            HisDefermentDO doOrder = new HisDefermentDO();
            lRet = HisDefermentDAO.select((HisDefermentDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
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
     * Crea filtro para buscar una Cuenta
     * 
     * @param af el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindCuenta(AplazamientosForm af) {
        AccountsVO doRow = new AccountsVO();
        String sTmp = null;
        if ((sTmp = af.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }
    
    /**
     * Función que contruye la Vista Vacía a mostrar cuando sea necesario en la pantalla de descuentos.
     * Muestra vacío cualquier tipo de información que se despliegue en la pantalla de descuentos, además de incluir
     * atributos en el Request que deshabilitan opciones es la pantalla de descuentos.
     * 
     * @param request Request que estamos procesando
     */
    protected void setViewEmpty(HttpServletRequest request, HttpSession sesion) {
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
        request.setAttribute("datosCliente", voAcc);
        request.setAttribute("datosFactura", voAFact);
        sesion.removeAttribute("datosBusqueda");
    }
    
    private static HisDefermentDO buildAplazamiento(HisDefermentVO voTmp, AplazamientosForm af, long locId,String userId, Date dNow)throws ParseException {
        HisDefermentDO doRow = new HisDefermentDO();
        doRow = (HisDefermentDO)HisDefermentDO.buildFromDO(voTmp, doRow);
        doRow.setHdefDefermentDate(Constants.DATE_FORMAT.parse(af.getFechaAplazamiento()));
        doRow.setHdefDays(Long.parseLong(af.getDiasAplazo()));
        doRow.setHdefLocId(locId);
        /*
        if(af.getReqAutoriz().equals("SI"))
            doRow.setHdefStatus(Constants.POR_AUTORIZAR);
        else
            doRow.setHdefStatus(Constants.CONCEDIDO);
        */
        doRow.setHdefStatus(Constants.CONCEDIDO);
        doRow.setCreatedDateTime(dNow);
        doRow.setCreatedUser(userId);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(userId);
        return doRow;
    }
}
