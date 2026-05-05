package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AclaracionEdoCtaVO;
import com.tecmty.db.bean.AclaracionFactVO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.CatPleaDiscountsDO;
import com.tecmty.db.bean.FoliosVO;
import com.tecmty.db.bean.HisDiscountsDO;
import com.tecmty.db.bean.HisDiscountsVO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.RetentionVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatPleaDiscountsDAO;
import com.tecmty.db.dao.CfdiControlStatusDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.struts.form.DescuentosForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Enumeration;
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


public class DescuentosAction extends ActionBase {
    private static final String DISC_PROC = "DESCUENTO EN PROCESO";
    private static Log log = LogFactory.getLog(DescuentosAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * (NULL):              Acción por default que se encarga de mostrar en pantalla una Vista Vacía.
     * findAccountFromLegal Manda a findAccount, proviene de Juridico y sirve para asignar a una bandera el valor
     * verdadero, pues el descuento de una cuenta en juridico tiene un comportamiento distinto.
     * findAccount:         Busca en Base de Datos la cuenta que desea ser consultada; en caso de que la cuenta
     * no exista, se muestra en pantalla una vista vacia, de lo contrario, se busca y 
     * muestra los detalles de Estado de Cuenta de la cuenta que se esta procesando. En caso de 
     * que la cuenta se encuentre RETENIDA, le informará al usuario quién retuvo la cuenta.
     * findFolio:           Busca en Base de Datos el folio que desea ser consultado; en caso de que el folio
     * no exista, se muestra en pantalla una vista vacia, de lo contrario, se busca y 
     * muestra los detalles de Estado de Cuenta de la cuenta que se esta
     * procesando.
     * descuentosInfo:      Despliega en pantalla los atributos del usuario, es decir, el porcentaje limite a
     * descontar, la cantidad límite a descontar, y la cantidad maxima a descontar a la 
     * cuenta, es decir, esta última es el cálculo de que condicion se cumplió primero,
     * llegar al límite porcentaje o a la cantidad límite.                             
     * doDiscount:          LLeva a cabo el descuento a la cuenta que esta siendo procesada.
     * 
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
        DescuentosForm fDescuentos = (DescuentosForm)forma;
        HttpSession sesion = request.getSession();
        sesion.removeAttribute("datosCliente");
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        String sRet = "success";
        boolean fromLegal = false;
        ActionErrors aes = getErrors(request);
        Connection con = null;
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
            if (request.getAttribute("descuentos.do:descuentos.todo") != 
                null || 
                request.getAttribute("descuentos.do:descuentos.cuenta") != 
                null) {
                fDescuentos.setTipoDescuento("cuenta");
            } else if (request.getAttribute("descuentos.do:descuentos.folio") != 
                       null) {
                fDescuentos.setTipoDescuento("folio");
            }
            setViewEmpty(request, fDescuentos);
        }
        if ("viewEmpty".equals(forma.getAxn())) {
            setViewEmpty(request, fDescuentos);
        }
        if ("findAccountFromLegal".equals(forma.getAxn())) {
            fromLegal = true;
            sesion.setAttribute("DescuentosJuridico", "true");
            forma.setAxn("findAccount");
        }
        if ("findAccount".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fDescuentos.getAccId())) {
                doTmp = findCuenta(buildFilterForFindCuenta(forma));
            }
            if (doTmp == null) {
                setViewEmpty(request, fDescuentos);
            } else {
                try {
                    boolean band = false;
                    AccountsVO voTmp = (AccountsVO)doTmp;
                    voTmp.setMesFacturado("aclara.mes_" + 
                                          voTmp.getMesFacturado().substring(4, 
                                                                            6));
                    AclaracionFactVO voAclaraFac = new AclaracionFactVO();
                    voAclaraFac.setAccId(Long.parseLong(fDescuentos.getAccId()));
                    voAclaraFac = 
                            AclaracionesMngr.getAclaracionesFacturacion(voAclaraFac);
                    if (voAclaraFac == null)
                        band = true;
                    List lCon = 
                        DiscountsMngr.getDescuentosEstado(Long.parseLong(fDescuentos.getAccId()), 
                                                          fDescuentos.getTipoDescuento());
                    //getAclaracionesEdoCta(Long.parseLong(fDescuentos.getAccId()));
                    DiscountsMngr.addRezagoDetail(Long.parseLong(fDescuentos.getAccId()), 
                                                  lCon);
                    if(voTmp.getClnRFC()!=null && !"".equals(voTmp.getClnRFC())) {
                        request.setAttribute("datosCliente", voTmp);
                    }
                        else {
                                          request.setAttribute("rfcVacio3", 
                                                               Constants.SINRFC3);
                                          request.setAttribute("datosCliente", voTmp);
                                      }
                    request.setAttribute("datosFactura", voAclaraFac);
                    AclaracionEdoCtaVO voTotal = sumaConceptos(lCon);
                    request.setAttribute("edoCuentaEMPRESA", (Object)lCon);
                    sesion.setAttribute("edoCuentaEMPRESATOTAL", voTotal);
                    request.setAttribute("edoCuentaGoups", 
                                         (Object)DiscountsMngr.getGroupsDue(fDescuentos.getAccId(), 
                                                                            fDescuentos.getTipoDescuento()));
                    CatLevelsDiscountsVO voCLDISC = null;
                    if ((voCLDISC = 
                         DiscountsMngr.getLevelDiscount(us.getUserId(), 
                                                        voTotal.getSubtotalTD())) == 
                        null) {
                        aes.add("mensajeDeError", 
                                new ActionMessage("descuentos.noLevelDisc"));
                        sRet = "toIndex";
                    } else {
                        fDescuentos.setTotalAmount(String.valueOf(voCLDISC.getMaxAmountDiscount()));
                        request.setAttribute("datosUsuario", voCLDISC);
                        RetentionVO doReten = null;
                        //Si es Super Usuario, se le da permiso de Jurídico
                        if (voCLDISC.getLdiscId() == 
                            Constants.ID_SUPERUSUARIO_DESC)
                            fromLegal = true;
                        //Comienza una seria de validaciones a la cuenta para saber si se le permite realizar el descuento
                        //Valida si la cuenta esta en Jurídico y el si el usuario tiene permiso de descontar
                        if ((voTmp.getInLegal() != null || 
                             "".equals(voTmp.getInLegal()) || 
                             "null".equals(voTmp.getInLegal())) && 
                            !fromLegal) {
                            String sError = 
                                "Imposible realizar un Descuento<br><br>";
                            sError += voTmp.getInLegal();
                            request.setAttribute("cuentaInvalida", sError);
                            band = true;
                        } else
                        //Valida que la cuenta no este retenida
                        if ((doReten = 
                             DiscountsMngr.accountInRetention(fDescuentos.getAccId())) != 
                            null) {
                            String sError = 
                                "Imposible realizar un Descuento<br><br>";
                            sError += 
                                    "Se ha identificado la cuenta Retenida : <br>";
                            sError += 
                                    "Fecha : " + doReten.getCreatedDateTimeString() + 
                                    "<br>";
                            sError += 
                                    "Retuvo : " + doReten.getUserName() + "<br>";
                            sError += 
                                    "Lugar : " + doReten.getPaymentLocDescription() + 
                                    "<br><br>";
                            sError += 
                                    "Favor de comunicarse con el personal que llevó a cabo la retención";
                            request.setAttribute("cuentaInvalida", sError);
                            if (sesion.getAttribute("DescuentosJuridico") == 
                                "true")
                                sesion.setAttribute("vistaVaciaDescuentosJuridico", 
                                                    "true");
                        } else
                        //Si el usuario de descuento no es "Super Usuario", se validará lo siguiente:
                        //- Que no este sin ningun pago el último descuento pagar.
                        //- Que no este pagado parcialmente el último descuento.
                        //- Que haya pasado el tiempo correspondiente para que el usuario pueda darle el siguiente descuento.
                        if (Constants.ID_SUPERUSUARIO_DESC != 
                            voCLDISC.getLdiscId()) {
                            //FIXME
                            HisDiscountsVO voHDISC = 
                                DiscountsMngr.verificaDescuento(Long.parseLong(fDescuentos.getAccId()));
                            //Valida que no este sin pago
                            if (voHDISC.getDescuentoValido() == 1) {
                                band = true;
                                String sError = 
                                    "Imposible realizar un Descuento<br><br>";
                                sError += 
                                        "Se ha identificado un Descuento sin ningún tipo de pago : <br>";
                                sError += 
                                        "Fecha : " + voHDISC.getCreatedDateTimeString() + 
                                        "<br>";
                                sError += 
                                        "Realizó : " + voHDISC.getUserName() + 
                                        "<br>";
                                sError += 
                                        "Lugar : " + voHDISC.getPaymentLocDescription() + 
                                        "<br><br>";
                                /*sError +=
                                            "Deberán pasar " + voCLDISC.getLdiscMWD() +
                                            " meses para realizar su proximo Descuento";*/
                                request.setAttribute("cuentaInvalida", sError);
                                if (sesion.getAttribute("DescuentosJuridico") == 
                                    "true")
                                    sesion.setAttribute("vistaVaciaDescuentosJuridico", 
                                                        "true");
                            } else
                            //Valida que no este pagado parcialmente
                            if (voHDISC.getDescuentoValido() == 2) {
                                band = true;
                                String sError = 
                                    "Imposible realizar un Descuento<br><br>";
                                sError += 
                                        "Se ha identificado un Descuento sin terminar de pagar: <br>";
                                sError += 
                                        "Fecha : " + voHDISC.getCreatedDateTimeString() + 
                                        "<br>";
                                sError += 
                                        "Realizó : " + voHDISC.getUserName() + 
                                        "<br>";
                                sError += 
                                        "Lugar : " + voHDISC.getPaymentLocDescription() + 
                                        "<br><br>";
                                /*sError +=
                                            "Deberán pasar " + voCLDISC.getLdiscMWD() +
                                            " meses para realizar su proximo Descuento";*/
                                request.setAttribute("cuentaInvalida", sError);
                                if (sesion.getAttribute("DescuentosJuridico") == 
                                    "true")
                                    sesion.setAttribute("vistaVaciaDescuentosJuridico", 
                                                        "true");
                            } else
                            //Valida que la cuenta no tenga descuento meses antes del dia de hoy
                            //El número de meses variará según el Nivel de usuario que realizará el descuento
                            if ((voHDISC = 
                                 DiscountsMngr.getLastDiscount(fDescuentos.getAccId(), 
                                                               fDescuentos.getTipoDescuento(), 
                                                               voCLDISC.getLdiscMWD())) != 
                                null) {
                                String sError = 
                                    "Imposible realizar un Descuento<br><br>";
                                sError += 
                                        "Usted NO puede realizar un descuento en esta cuenta hasta " + 
                                        voHDISC.getNextDiscountDateString() + 
                                        ": <br>";
                                sError += 
                                        "Fecha : " + voHDISC.getCreatedDateTimeString() + 
                                        "<br>";
                                sError += 
                                        "Realizó : " + voHDISC.getUserName() + 
                                        "<br>";
                                sError += 
                                        "Lugar : " + voHDISC.getPaymentLocDescription() + 
                                        "<br><br>";
                                /*sError +=
                                        "Deberán pasar " + voCLDISC.getLdiscMWD() +
                                        " meses para realizar su proximo Descuento";*/
                                request.setAttribute("cuentaInvalida", sError);
                                if (sesion.getAttribute("DescuentosJuridico") == 
                                    "true")
                                    sesion.setAttribute("vistaVaciaDescuentosJuridico", 
                                                        "true");
                            }
                        }
                        request.setAttribute("tipoId", 
                                             fDescuentos.getTipoDescuento());
                        sesion.setAttribute("insertDescuento", "iniciado");
                        if (band)
                            setViewEmpty(request, fDescuentos);
                    }
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
            //}
        }
        if ("findFolio".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fDescuentos.getAccId())) {

                doTmp = findFolio(buildFilterForFindFolio(forma));
            }
            if (doTmp == null) {
                setViewEmpty(request, fDescuentos);
            } else {
                try {
                    List lCon = new ArrayList();
                    FoliosVO voTmp = (FoliosVO)doTmp;
                    String cadena = null;
                    cadena = AclaracionesMngr.getCadenaFolio();
                    voTmp.setNumReferencia(AclaracionesMngr.calcReferenciaFolio(String.valueOf(voTmp.getFolId()),cadena));
                    //if(DiscountsMngr.verificaDescuento(Long.parseLong(fDescuentos.getFolId()),"folio").equals("SI")){
                    lCon = 
DiscountsMngr.getDescuentosEstado(Long.parseLong(fDescuentos.getFolId()), 
                                  fDescuentos.getTipoDescuento()); //}
                    request.setAttribute("edoCuentaEMPRESA", (Object)lCon);
                    AclaracionEdoCtaVO voTotal = sumaConceptos(lCon);
                    sesion.setAttribute("edoCuentaEMPRESATOTAL", voTotal);
                    request.setAttribute("edoCuentaGoups", 
                                         (Object)DiscountsMngr.getGroupsDue(fDescuentos.getFolId(), 
                                                                            fDescuentos.getTipoDescuento()));
                    CatLevelsDiscountsVO voCLDISC = null;
                    if ((voCLDISC = 
                         DiscountsMngr.getLevelDiscount(us.getUserId(), 
                                                        voTotal.getSubtotalTD())) == 
                        null) {
                        aes.add("mensajeDeError", 
                                new ActionMessage("descuentos.noLevelDisc"));
                        sRet = "toIndex";
                    } else if (lCon.size() < 1) {
                        setViewEmpty(request, fDescuentos);
                    } else {
                        fDescuentos.setTotalAmount(String.valueOf(voCLDISC.getMaxAmountDiscount()));
                        request.setAttribute("datosUsuario", voCLDISC);
                        /*
                         * En el descuento a un Folio no se validará el ultimo descuento.
                         * Podrán dar otro descuento al mismo folio en cualquier momento.
                        //Valida que la cuenta no tenga descuento meses antes del dia de hoy
                        //El número de meses variará según el Nivel de usuario que realizará el descuento
                        HisDiscountsVO voHDISC = null;
                        if ((voHDISC =
                             DiscountsMngr.getLastDiscount(fDescuentos.getFolId(), fDescuentos.getTipoDescuento(),
                                                           voCLDISC.getLdiscMWD())) != null) {
                            String sError = "Imposible realizar un Descuento<br><br>";
                            sError += "Se ha identificado un Descuento : <br>";
                            sError += "Fecha : " + voHDISC.getCreatedDateTimeString() + "<br>";
                            sError += "Realizó : " + voHDISC.getUserName() + "<br>";
                            sError += "Lugar : " + voHDISC.getPaymentLocDescription() + "<br><br>";
                            sError +=
                                    "Deberán pasar " + voCLDISC.getLdiscMWD() + " meses para realizar su proximo Descuento";
                            request.setAttribute("cuentaInvalida", sError);
                        }*/
                         
                         if(voTmp.getClnRFC()!=null && !"".equals(voTmp.getClnRFC())) {
                             request.setAttribute("datosClienteFolio", voTmp);
                         }
                             else {
                                               request.setAttribute("rfcVacio4", 
                                                                    Constants.SINRFC4);
                                               request.setAttribute("datosClienteFolio", voTmp);
                                           }
                        
                        request.setAttribute("tipoId", 
                                             fDescuentos.getTipoDescuento());
                        sesion.setAttribute("insertDescuento", "iniciado");
                    }
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
        }
        if ("descuentosInfo".equals(forma.getAxn())) {
            try {
                AclaracionEdoCtaVO voTotal = 
                    (AclaracionEdoCtaVO)sesion.getAttribute("edoCuentaEMPRESATOTAL");
                CatLevelsDiscountsVO voCLDISC = 
                    DiscountsMngr.getLevelDiscount(us.getUserId(), 
                                                   voTotal.getSubtotalTD());
                fDescuentos.setTotalAmount(String.valueOf(voCLDISC.getMaxAmountDiscount()));
                request.setAttribute("datosUsuario", voCLDISC);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "descuentosInfo";
        }
        if ("doDiscount".equals(forma.getAxn())) {
            if (sesion.getAttribute("insertDescuento") != null) {
                String acc = "";
                String fol = "";
                if (fDescuentos.getTipoDescuento().equals("cuenta"))
                    acc = fDescuentos.getAccId();
                else if (fDescuentos.getTipoDescuento().equals("folio"))
                    fol = fDescuentos.getFolId();
                if (DiscountsMngr.getStatus(acc, fol, DISC_PROC).equals("")) {
                    HisDiscountsDO doHDISC = null;
                    try {
                        CfdiControlStatusDAO.insertaEstado(DISC_PROC, acc, fol);

                        //Verificamos que haya folios disponibles del SAT
                        //El filtro se hace por cuenta o por folio
                        //long foliosDisponiblesSAT=DiscountsMngr.getFoliosDisponibles();
                        /*
                    long foliosDisponiblesSAT = 0L;
                    if(fDescuentos.getTipoDescuento().equals("cuenta") )
                        foliosDisponiblesSAT = GeneracionFacturacionMngr.getFoliosDisponibles(fDescuentos.getTipoDescuento(),fDescuentos.getAccId());
                    if(fDescuentos.getTipoDescuento().equals("folio") )
                        foliosDisponiblesSAT = GeneracionFacturacionMngr.getFoliosDisponibles(fDescuentos.getTipoDescuento(),null);
                    
                    if(foliosDisponiblesSAT<1)
                         throw new SQLException(
                                                "FOLIOS VALIDADOS POR EL SAT INSUFICIENTES "+
                                                " FOLIOS DISPONIBLES: "+foliosDisponiblesSAT
                                               );
                   */
                    
                    List lMovId = new ArrayList();
                    List lMovAmount = new ArrayList();
                    double movMonto = 0;
                    getValues(lMovId, lMovAmount, movMonto, request);
                    doHDISC = new HisDiscountsDO();
                    long creditNoteSeq = DiscountsMngr.getCreditNoteSeq();
                    setHisDiscountsValues(fDescuentos, doHDISC, movMonto, us, 
                                          request, creditNoteSeq);
                                    
                    String sTmp = 
                        DiscountsMngr.applyDiscountMovs(doHDISC, lMovId, 
                                                        lMovAmount, 
                                                        fDescuentos.getIsTotalDiscount(), 
                                                        fDescuentos.getTipoDescuento(), creditNoteSeq);
                    if (sTmp.indexOf("ERROR")!=-1) {
                        aes.add("mensajeDeError", 
                                new ActionMessage("descuentos.error"));
                            request.setAttribute("error", "ERROR: \\n" + sTmp);
                            sRet = "toIndex";
                    }
                   if(sTmp.indexOf("PARCIAL")!=-1){
                        aes.add("mensajeDeError", 
                                new ActionMessage("descuentos.parcial"));
                            request.setAttribute("error","\\n" + sTmp + "\\n");
                            sRet = "toIndex";
                    }
                    sesion.removeAttribute("insertDescuento");
                    if (doHDISC.getAccId() > 0) {
                        sesion.setAttribute("cuentaimprimirdescuentocuenta.descuento", 
                                            new Long(doHDISC.getAccId()));
                        sesion.setAttribute("cuentaimprimirdestipo.descuento", 
                                            "cuenta");
                    } else {
                        sesion.setAttribute("cuentaimprimirdescuentocuenta.descuento", 
                                            new Long(doHDISC.getFolId()));
                        sesion.setAttribute("cuentaimprimirdestipo.descuento", 
                                            "folio");
                    }
                    sesion.setAttribute("hdiscidimprimirdescuentocuenta.descuento", 
                                        new Long(doHDISC.getHdiscId()));
                    sesion.setAttribute("cnoteidimprimirdescuento.descuento",Long.toString(creditNoteSeq));
                    if (doHDISC.getAccId() > 0 && doHDISC.getHdiscId() > 0 || 
                        doHDISC.getFolId() > 0 && doHDISC.getHdiscId() > 0)
                        request.setAttribute("imprimircuentadescuentos", "OK");
                    } catch (SQLException e) {
                        //throw new SCAException(e);
                        if (e.getMessage().startsWith("FOLIOS VALIDADOS"))
                            aes.add("mensajeDeError", new ActionMessage("descuentos.errorFolioSAT"));
                        else
                            aes.add("mensajeDeError", new ActionMessage("descuentos.error"));
                        sRet = "toIndex";
                    } finally {
                        try {
                            CfdiControlStatusDAO.borrarEstado(acc, DISC_PROC, fol);
                        } catch (SQLException e) {
                            throw new SCAException(e);
                        }
                    }
                    if (sesion.getAttribute("DescuentosJuridico") == "true")
                        sesion.setAttribute("vistaVaciaDescuentosJuridico", 
                                            "true");
                    } else {
                    request.setAttribute("errorStatus", 
                                         "Esta factura se encuenta en descuento");
                    }
                    }
            setViewEmpty(request, fDescuentos);
        }
        if ("printaccDisc".equals(forma.getAxn())) {
            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);

                if (sesion.getAttribute("cuentaimprimirdescuentocuenta.descuento") != 
                    null && 
                    sesion.getAttribute("hdiscidimprimirdescuentocuenta.descuento") != 
                    null) {

                    /*long tipoId = 
                        Long.parseLong(sesion.getAttribute("cuentaimprimirdescuentocuenta.descuento").toString());
                    long hdiscId = 
                        Long.parseLong(sesion.getAttribute("hdiscidimprimirdescuentocuenta.descuento").toString());*/
                    String tipoDescuento = sesion.getAttribute("cuentaimprimirdestipo.descuento").toString();
                    String cnoteId = sesion.getAttribute("cnoteidimprimirdescuento.descuento").toString();
                    String sTmp = DiscountsMngr.printAccDescuento(cnoteId, us, con);
                    con.commit();
                    boolean isCNoteCFDI = DiscountsMngr.isCNoteCFDI(cnoteId);
                    String sRep = "";
                    
                    if ("cuenta".equals(tipoDescuento)){
                        sRep = "REP40_NOTACREDITO_CUENTA.rdf";
                        if(isCNoteCFDI){
                            sRep = "REP40_NOTACREDITO_CUENTA_CFDI_33.rdf";
                            HashMap hmTmp = FacturacionMngr.getCNotePeriod(cnoteId);
                          //REPLACE CBB
                            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cnote/";
                            FacturacionMngr.createCBBCNote(cnoteId, (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                        }
                        ReportCaller rc = new ReportCaller(sRep, "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                        request.setAttribute(FORWARD_RET,rc.runReport(Long.parseLong(sTmp)));
                    }
                    else{
                        sRep = "REP41_NOTACREDITO_FOLIO.rdf";
                        if(isCNoteCFDI){
                            sRep = "REP41_NOTACREDITO_FOLIO_CFDI_33.rdf";
                            HashMap hmTmp = FacturacionMngr.getCNotePeriod(cnoteId);
                          //REPLACE CBB
                            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cnote/";
                            FacturacionMngr.createCBBCNote(cnoteId, (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                        }
                        ReportCaller rc = new ReportCaller(sRep, "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                        request.setAttribute(FORWARD_RET,rc.runReport(Long.parseLong(sTmp)));
                    }
                }
                sRet = null;
            } catch (Exception e) {
                log.error(e.getMessage());
            }
            //setViewEmpty(request, fDescuentos);
        }
        saveErrors(request, aes);
        return sRet;
    }

    /**
     * Función que obtiene de la forma los datos ingresados que contienen el descuento a procesar.
     * Se generarán dos listas que contendran el mismo número de valores, es decir, por cada valor en lCongId deberá 
     * tener  un valor en lAmount
     * 
     * @param lMovId   Lista con los grupos de conceptos a ser procesados
     * @param lMovAmount   Lista con las cantidades por aplicarse a cada concepto
     * @param movMonto     monto total del descuento
     * @param request   @param request El HTTP Request que estamos procesando.
     */
    private void getValues(List lMovId, List lMovAmount, double movMonto, 
                           HttpServletRequest request) {
        for (Enumeration en = request.getParameterNames(); 
             en.hasMoreElements(); ) {
            // Obtenemos el nombre de los objetos que contiene descuentos.jsp
            String sTemp = en.nextElement().toString();
            if (sTemp.startsWith("mov_")) {
                if (Double.parseDouble(request.getParameter(sTemp)) != 0) {
                    lMovId.add(sTemp.replaceFirst("mov_", ""));
                    lMovAmount.add(new Double(request.getParameter(sTemp)));
                    movMonto += 
                            Double.parseDouble((String)request.getParameter(sTemp));
                }
            }
        }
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
        try {
            if (sesion.getAttribute("motivosDescuentos.PDISCID") == null) {
                CatPleaDiscountsDO doOrder = new CatPleaDiscountsDO();
                CatPleaDiscountsDO doFilter = new CatPleaDiscountsDO();
                doOrder.setPdiscEquiv("");
                doFilter.setPdiscStatus(Constants.ACTIV);
                List lTmp = 
                    CatPleaDiscountsDAO.select(doFilter, doOrder, null);
                CatPleaDiscountsDO dotmp = new CatPleaDiscountsDO();
                dotmp.setPdiscId(-1);
                dotmp.setPdiscDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("motivosDescuentos.PDISCID", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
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
                                DescuentosForm fDescuentos) {
        if ("cuenta".equals(fDescuentos.getTipoDescuento()) || 
            fDescuentos.getTipoDescuento() == null) {
            if (request.getAttribute("descuentos.do:descuentos.todo") != null)
                fDescuentos.setRadioDescuento("cuenta");
            fDescuentos.setTipoDescuento("cuenta");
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
            request.setAttribute("serviciosCuenta", null);
            request.setAttribute("datosCliente", voAcc);
            request.setAttribute("datosFactura", voAFact);
        } else if ("folio".equals(fDescuentos.getTipoDescuento())) {
            FoliosVO voFol = new FoliosVO();
            voFol.setFolId(0);
            voFol.setClnName("");
            voFol.setClnDirFis("");
            if (request.getAttribute("descuentos.do:descuentos.todo") != null)
                fDescuentos.setRadioDescuento("folio");
            fDescuentos.setTipoDescuento("folio");
            request.setAttribute("tipoId", "folio");
            request.setAttribute("datosClienteFolio", voFol);
        }
        request.removeAttribute("edoCuentaEMPRESA");
        request.removeAttribute("edoCuentaGoups");
    }

    /**
     * Crea filtro para buscar una Cuenta
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindCuenta(FormBase form) {
        DescuentosForm forma = (DescuentosForm)form;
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
        DescuentosForm forma = (DescuentosForm)form;
        FoliosVO doRow = new FoliosVO();
        String sTmp = null;
        ///  forma.setFolId(forma.getAccId());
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

    /**
     * Función que suma los valores de los conceptos del Estado de Cuenta de una cuenta.
     * 
     * @param lConceptos    recibe una lista que contiene el estadod e cuenta a ser sumado
     * @return              regresa un registro con el total del Estado de Cuenta
     */
    private AclaracionEdoCtaVO sumaConceptos(List lConceptos) {
        double subtotal = 0, taxes = 0, total = 0;
        double subtotal_TD = 0, taxes_TD = 0, total_TD = 0;
        for (Iterator i = lConceptos.iterator(); i.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = (AclaracionEdoCtaVO)i.next();
            subtotal += voTmp.getSubtotal();
            taxes += voTmp.getTaxes();
            total += voTmp.getTotal();
            if (voTmp.getMovsId() != Constants.STATUS_PAGADO_PARCIALMENTE) {
                subtotal_TD += voTmp.getSubtotal();
                taxes_TD += voTmp.getTaxes();
                total_TD += voTmp.getTotal();
            }
            if (voTmp.getCongId() == 19000)
                break;
        }
        AclaracionEdoCtaVO voTotal = new AclaracionEdoCtaVO();
        voTotal.setCongDescription("CONSUMO");
        voTotal.setSubtotal((((double)Math.round(subtotal * 100)) / 100));
        voTotal.setTaxes((((double)Math.round(taxes * 100)) / 100));
        voTotal.setTotal((((double)Math.round((voTotal.getSubtotal() + 
                                               voTotal.getTaxes()) * 100)) / 
                          100));
        voTotal.setSubtotalTD((((double)Math.round(subtotal_TD * 100)) / 100));
        return voTotal;
    }

    private void setHisDiscountsValues(DescuentosForm fDescuentos, 
                                       HisDiscountsDO doHDISC, double movMonto, 
                                       UserSession us, 
                                       HttpServletRequest request, long creditNoteSeq) throws SCAException {
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        if ("cuenta".equals(fDescuentos.getTipoDescuento()))
            doHDISC.setAccId(Long.parseLong(fDescuentos.getAccId()));
        else if ("folio".equals(fDescuentos.getTipoDescuento()))
            doHDISC.setFolId(Long.parseLong(fDescuentos.getFolId()));
        doHDISC.setHdiscAmount(movMonto);
        doHDISC.setCreatedUser(us.getUserId());
        doHDISC.setLastUpdateUser(us.getUserId());
        //CreatedDateTime y LastUpdateDateTime son creados en DiscountsMngr para que tengan la misma fecha y hora
        //que los movimientos que han sido descontados
        //doHDISC.setHdiscStatus(Constants.STATUS_DESCUENTO_NOAPLICADO);
        doHDISC.setHdiscStatus(Constants.STATUS_DESCUENTO_APLICADO);
        doHDISC.setHdiscAmount(Double.parseDouble(fDescuentos.getAmountDiscount()));
        doHDISC.setHdiscPercent((((double)Math.round((Double.parseDouble(fDescuentos.getPercentDiscount())) * 
                                                     100)) / 
                                 100)); //para redondear a dos decimales
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        doHDISC.setPaymentLocId(doPAYLOC.getPaylocId());
        doHDISC.setHdiscComments(fDescuentos.getHdiscComments());
        doHDISC.setPdiscId(Long.parseLong(fDescuentos.getPdiscDescription()));
        doHDISC.setCNoteID(creditNoteSeq);
    }
}
