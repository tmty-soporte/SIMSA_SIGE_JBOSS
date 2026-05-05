package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AclaracionEdoCtaVO;
import com.tecmty.db.bean.AclaracionFactVO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.ConditionalDO;
import com.tecmty.db.bean.FoliosVO;
import com.tecmty.db.bean.HisTicketDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.ConditionalDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.HistoriasAutomaticasMngr;
import com.tecmty.struts.form.AclaracionesForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.awt.image.BufferedImage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.imageio.ImageIO;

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


public class AclaracionesAction extends ActionBase {
    private static Log log = LogFactory.getLog(AclaracionesAction.class);
    private static final String[] sCampos = 
        new String[] { "CCC_READ", "CCC_VALIDATION", "CCC_INVOICE", 
                       "CCC_PRINT_INVOICE", "CCC_DELIVERY", "CCC_DUE_DATE", 
                       "CCC_CUT_DATE", "CCC_DOMICILIATION_DATE" };


    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * doForward.printTicket : Acci�n que lleva a cabo la impresi�n o reimpresion de un ticket.
     * doForward.printTicketMultiple
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paaginaci�n de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepci�n en caso de un error en la l�gica
     * @throws ServletException lanza excepci�n en caso de un error en la l�gica
     * @throws com.tecmty.SCAException lanza excepci�n en caso de un error en la l�gica
     */
    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       ServletException, 
                                                       SCAException {
        FormBase forma = (FormBase)form;
        AclaracionesForm formaAcln = (AclaracionesForm)forma;
        UserSession user = getUser(request);
        HttpSession sesion = request.getSession();
        ActionForward afRet = null;
        if ("doForward.printTicket".equals(forma.getAxn())) {
            long rdtId = 0;
            try {
                if (formaAcln.getPayMasterId() == null || 
                    "".equals(formaAcln.getPayMasterId()) || 
                    "null".equals(formaAcln.getPayMasterId())) {
                    HisTicketDO doTicket = 
                        (HisTicketDO)sesion.getAttribute("ticket");
                    formaAcln.setPayMasterId(String.valueOf(doTicket.getPaymentMasterId()));
                }
                List lTickets = new ArrayList();
                lTickets.add(formaAcln.getPayMasterId());
                rdtId = 
                        AplicaPagosMngr.insertForTicket(user.getUserId(), lTickets);
                //Cambio para la impresi�n autom�tica
                ReportCaller rc = 
                    new ReportCaller("REP11_RECIBO_VENT.rdf", "CACHE", "", 
                                     "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("doForward.printTicketMultiple".equals(forma.getAxn())) {
            long rdtId = 0;
            try {
                rdtId = 
                        AplicaPagosMngr.insertForTicket(user.getUserId(), (List)sesion.getAttribute("ticketsPagosMasivos"));
                ReportCaller rc = 
                    new ReportCaller("REP11_RECIBO_VENT.rdf", "CACHE", "", 
                                     "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        return afRet;
    }

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * (NULL):                      Acci�n por default que se encarga de mostrar en pantalla una Vista Vac�a.
     * observacionesAddImage:       LLeva a cabo la inserci�n de una imagen en la base de datos. Obtiene de la Forma
     *                              un atributo "FormFile" que contiene la imagen que ha sido cargada desde la 
     *                              pantalla HTML.
     * observacionesView:           Busca en Base de Datos los Id�s de las imagenes que pertenecen a una cuenta. 
     *                              Construye el path correcto en el que deber� buscarse la imagen.
     * observacionesImageView:      Busca en Base de Datos la imagen seg�n el Id que desea obtener, para pintar la 
     *                              imagen en un contenedor.
     * pagosViewDetailAnticipado:   Busca en Base de Datos el Detalle de un pago anticipado.
     * pagosViewDetail:             Busca en Base de Datos el Detalle de un pago.
     * pagosView:                   Busca en Base de Datos los pagos realizados, adem�s de mostrar de igual forma los
     *                              pagos realizados de forma anticipada. Bandera en true para ir a preparar el Pager.
     * inspeccionesView:            Busca en Base de Datos los Trabajos de Inspecci�n realizadas a la cuenta.
     * mostrarTarifas               Manda llamar las funcion que checa que conceptos estan seleccionados y en base a 
     *                              ellos calcula lo que debe de pagar en relacion de su tarifa y consumo, muetra la 
     *                              el grid de resultados de tarifas.
     * tarifasView                  Muestra la pantalla de tarifas y carga los conceptos 
     * cargosView                   Muestra la pantalla de cargos y muestra los cargos de una cuenta 
     * sancionesView                Muestra la pantalla de Sanciones y muestra las sanciones de una cuenta
     * juridicoView                 Muestra la pantalla de Juridico, muestra si una cuenta esta en juridico o
     *                              si alguna vez estubo en Juridico.
     * lecturasViewFromLValidate:   Acci�n especial para el Modulo de Facturaci�n que muestra las ultimas 12 lecturas
     *                              en un PopUp.
     * lecturasView:                Busca en Base de Datos una historia todas las lecturas realizadas a un cuenta. 
     *                              Bandera en true para ir a preparar el Pager.
     * viewDetail:                  Busca en Base de Datos el Detalle del Estado de Cuenta.
     * conceptosFacturaciones       Muestra los conceptos facturados de una cuenta en un periodo 
     * viewDetailFacturaciones      Muestra el detalle de una facuracion de la cuenta     
     * facturacionesView            Muestra la  pagina de aclnFacturaciones y muestra los periodos de una cuenta
     * findAccount:                 Busca en Base de Datos la cuenta que desea ser consultada; en caso de que la cuenta
     *                              no exista, se muestra en pantalla una vista vacia, de lo contrario, se busca y 
     *                              muestra los detalles de Facturaci�n y Estado de Cuenta de la cuenta que se esta
     *                              procesando.
     * pagosDetailFolio:            Busca en la Base de datos el detalle de un pago
     * viewpaymentsFolio:           Busca en la Base de datos las Pagos para un Folio especifico
     * viewinspeccionesFolio:       Busca en la Base de datos las inspecciones para un Folio especifico
     * paginaci�n                   Entra una lista llamada regs en donde contiene los datos a desplegar en la pantalla.
     *                              Dicha lista ha sido llenada peviamente seg�n la acci�n realizada. Finalmente 
     *                              preparara el Pager. En caso de ser el axn lecturasView qui�n requiere la paginaci�n,
     *                              cambia el n�mero de registros a desplegar por 12, ya que dicho axn necesita 
     *                              desplegarlas �ltimas 12 lecturas.
     * descuentosView:              Busca en Base de Datos los descuentos realizados, ademas de mostrar de igual forma
     *                              los descuentos realizados.
     * descuentosViewDetail:        Busca en Base de Datos el detalle de un descuento realizado y lo muestra.
     * parcialidadesView:           Busca en Base de Datos las parcialidades realizadas, ademas de mostrar de igual 
     *                              forma los descuentos realizados.
     * parcialidadesViewDetail:	    Busca en Base de Datos el detalle de una parcialidad realizado y lo muestra.
     * factibilidadesView:	    Busca en Base de Datos las factibilidades asociadas a un folio y lo muestra.
     * descuentosViewFolio:         Busca en Base de Datos los descuentos realizados a un folio, ademas de mostrar de 
     *                              igual forma los descuentos realizados.
     * descuentosViewDetailFolio:   Busca en Base de Datos el detalle de un descuento realizado a un folio y lo muestra.
     * retencionesView:             Busca en Base de Datos las retenciones asociadas a una cuenta y lo muestra
     * 
     * BitacoraPadronView           Busca en Base de Datos informacion de la Bitacora Padron como referencia del banco fecha de alta
     *                              fecha de baja de la cuenta, etc. 
     * CalendarioFacturacionView    Aqu� se muestran las fechas de lectura,facturacion,vencimiento,etc., adem�s delas actividades
     *                              que se tienen que realizar el dia seleccionado 
     * 
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el           FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginaci�n de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepci�n en caso de un error en la l�gica
     * @throws ServletException lanza excepci�n en caso de un error en la l�gica
     * @throws com.tecmty.SCAException lanza excepci�n en caso de un error en la l�gica
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        FormBase forma = (FormBase)form;

        ActionErrors aes = getErrors(request);
        AclaracionesForm fAclaraciones = (AclaracionesForm)forma;
        fAclaraciones.setFocus("false");
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        String sRet = "success";
        String ruta = "";

        boolean paginacion = false, datosUsuario = false, paginacionLecturas = 
            false, paginacionFacturacion = false, tarifaConsultada = false;


        List regs = null;
        if (pager != null) {
            pager.setPager(null);
        }

        if (forma.getAxn() == null) {
            sesion.setAttribute("aclaraciones.cuentaux", null);
            sesion.setAttribute("aclaraciones.folioaux", null);
        }
        
        if ("lecturasAnmImageView".equals(forma.getAxn())) {
            try {
                AclaracionesMngr.getImagenAnm(fAclaraciones.getAccId(), fAclaraciones.getCccPeriod(), response);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "lecturas";
        }

        if (forma.getAxn() == null || "".equals(forma.getAxn()) || 
            ((("".equals(fAclaraciones.getAccId()) && 
               ("".equals(sesion.getAttribute("aclaraciones.cuentaux")) || 
                sesion.getAttribute("aclaraciones.cuentaux") == null)) && 
              ("".equals(fAclaraciones.getFolId()) && 
               ("".equals(sesion.getAttribute("aclaraciones.folioaux")) || 
                sesion.getAttribute("aclaraciones.folioaux") == null))))) {
            setViewEmpty(form, request, sesion, "cuenta");
        }
        if ("garantias".equals(forma.getAxn())) {
                
            try {
                AclaracionesForm mForm = (AclaracionesForm) forma;
                List lRes = AclaracionesMngr.getGarantias(Long.parseLong(mForm.getAccId()));
                
                request.setAttribute("garantias", (Object) lRes);
            } catch(Exception ex) {
                ex.printStackTrace();
            }
            sRet = "garantias"; 
        }
        if ("entregas".equals(forma.getAxn())) {
               
           try {
               Connection con = null;
               DataObject doTmp = null;
               AccountsVO doRow = new AccountsVO();
               AclaracionesForm mForm = (AclaracionesForm) forma;
               doRow.setAccId(Long.parseLong(mForm.getAccId()));
               doTmp = findCuenta(doRow);
               AccountsVO voTmp = (AccountsVO)doTmp;
               List lRes = AclaracionesMngr.getEntregas(Long.parseLong(mForm.getAccId()));
               request.setAttribute("entregas", (Object) lRes);
               /**** GENERACION DE CODIGO QR DE INFO GENERAL ****/
               ruta = AclaracionesMngr.QRAccountsInfoGeneral(Long.toString(voTmp.getAccId()), con, voTmp.getSub(), voTmp.getSec());
               fAclaraciones.setRutaQR(ruta);
               request.setAttribute("ruta", "Si encontro");
               /*** TERMIA LA GENERACION DE CODIGO QR DE INFO GENERAL ***/
                paginacion = true;
                
           } catch(Exception ex) {
               ex.printStackTrace();
           }
           sRet = "entregas"; 
        }
        if ("ubicacion".equals(forma.getAxn())) {
               
           try {
               AclaracionesForm mForm = (AclaracionesForm) forma;
           System.out.println(mForm.getDeliveryLatitud());
           System.out.println(mForm.getDeliveryLongitud());
           } catch(Exception ex) {
               ex.printStackTrace();
           }
           sRet = "ubicacionMap"; 
        }
        if ("ubicacionEntregas".equals(forma.getAxn())) {
               
           try {
               AclaracionesForm mForm = (AclaracionesForm) forma;
               //RegistroEntregaForm mFormase = (RegistroEntregaForm) forma;
               mForm.setDeliveryLatitud(mForm.getDeliveryLatitud());
               mForm.setDeliveryLongitud(mForm.getDeliveryLongitud());
               System.out.println(mForm.getDeliveryLatitud());
               System.out.println(mForm.getDeliveryLongitud());
           } catch(Exception ex) {
               ex.printStackTrace();
           }
           sRet = "ubicacionMap"; 
        }
        if ("observacionesAdd".equals(forma.getAxn())) {
            sesion.setAttribute("addImage", "OK");
            sRet = "observacionesAdd";
        }
        
        if ("observacionesAddImage".equals(forma.getAxn())) {
            //Estos se ponen bajo Observaciones Add, pero estan aqui con la migracion a upload en pagina
            sesion.setAttribute("addImage", "OK");
            if (sesion.getAttribute("addImage") != null) {
                try {
                    if (fAclaraciones.getUserImage() == null)
                        throw new SQLException("Imagen Nula");
                    //Inserci�n de la imagen mediante InputStream
                    InputStream image = 
                        fAclaraciones.getUserImage().getInputStream();
                    AclaracionesMngr.insertImageLote(fAclaraciones.getAccId(), 
                                                     image, 
                                                     fAclaraciones.getUserImage().getFileSize(), 
                                                     fAclaraciones.getImlaComments(), 
                                                     us.getUserId());
                    //Inserci�n de la imagen mediante byte[]
                    //byte[] bytes = fAclaraciones.getUserImage().getFileData();
                    //AclaracionesMngr.insertImageLote(fAclaraciones.getAccId(), bytes, us.getUserId());
                } catch (SQLException e) {
                    log.debug("<<< ERROR INSERT IMAGE : " + e.getMessage());
                    request.setAttribute("errorInsertImg", "OK");
                }
                sesion.removeAttribute("addImage");
            }
            forma.setAxn("observacionesView");
        }
        if ("observacionesView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                if ((AclaracionesMngr.getExisteCuenta(Long.parseLong(fAclaraciones.getAccId()))) != 
                    false) {
                    request.setAttribute("existecuenta", 
                                         "Esta activa la cuenta");
                }
                request.setAttribute("imagesHM",
                                     (Object)AclaracionesMngr.getImages(fAclaraciones.getAccId()));
                request.setAttribute("imagesPath", 
                                     (Object)AclaracionesMngr.getImagesIds(fAclaraciones.getAccId()));
                request.setAttribute("imagesComments", 
                                     (Object)AclaracionesMngr.getImagesComments(fAclaraciones.getAccId()));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "observaciones";
        }
        if ("observacionesImageView".equals(forma.getAxn())) {
            try {
                AclaracionesMngr.getImagenLote(fAclaraciones.getImageId(), 
                                               response);
                //sesion.setAttribute("imageComments","MENSAJE : "+AclaracionesMngr.getImageComments(fAclaraciones.getImageId()));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "observaciones";
        }
        if ("pagosViewDetailAnticipado".equals(forma.getAxn())) {
            try {
                List lTmp = 
                    AclaracionesMngr.getPaymentDetailsAccount(fAclaraciones.getPAYMENT_ID(), 
                                                              Constants.ANTICIPADO);
                request.setAttribute("datosDetalleAnticipados", (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("pagosView");
        }
        if ("pagosViewDetail".equals(forma.getAxn())) {
            String p = request.getParameter("pagoId");
            request.setAttribute("pagoId", p);
            try {
                List lTmp = 
                    AclaracionesMngr.getPaymentDetailsAccount(fAclaraciones.getPAYMENT_ID(), 
                                                              Constants.NORMAL);
                request.setAttribute("datosDetalle", (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("pagosView");
        }
        if ("pagosView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lPagos = 
                    AclaracionesMngr.getPaymentsAccount(fAclaraciones.getAccId());
                //List lPagosAnticipados = AclaracionesMngr.getAnticipatedPaymentsAccount(fAclaraciones.getAccId());

                regs = lPagos;
                paginacionLecturas = true;
                paginacion = true;
                request.setAttribute("datosPagos", (Object)lPagos);
                //request.setAttribute("datosPagosAnticipados", (Object)lPagosAnticipados);


            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "pagos";
        }
        /*
        if ("limpiezaView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lPagosLimpieza =
                    AclaracionesMngr.getPagosLimpieza(Long.parseLong(fAclaraciones.getAccId()));
                regs = lPagosLimpieza;
                paginacion = true;
                request.setAttribute("datosPagosLimpieza",
                                     (Object)lPagosLimpieza);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "limpieza";
        }
        */
        if ("pagosFolioAccountDetail".equals(forma.getAxn())) {
            try {
                List lTmp = 
                    AclaracionesMngr.getPaymentDetailsAccount(fAclaraciones.getPAYMENT_ID(), 
                                                              Constants.NORMAL);
                if (lTmp.size() > 0)
                    request.setAttribute("datosDetalleFolio", (Object)lTmp);
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            forma.setAxn("pagosFolioAccountView");
        }
        if ("pagosFolioAccountView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lPagosFolios = 
                    AclaracionesMngr.getPaymentsFoliosAccount(fAclaraciones.getAccId());
                regs = lPagosFolios;
                paginacion = true;
                request.setAttribute("datosPagosFoliosAccount", 
                                     (Object)lPagosFolios);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "pagosFolioCuenta";
        }
        if ("pagosAnticipadosView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lPagosAnticipados = 
                    AclaracionesMngr.getAnticipatedPaymentsAccount(fAclaraciones.getAccId());
                regs = lPagosAnticipados;
                paginacion = true;
                request.setAttribute("datosPagosAnticipados", 
                                     (Object)lPagosAnticipados);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "pagosAnticipados";
        }
        if ("descuentosViewDetail".equals(forma.getAxn())) {
            String f = request.getParameter("hDisId");
            request.setAttribute("hDisId", f);
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lTmp = 
                    AclaracionesMngr.getDiscountsAccounts(fAclaraciones.getHDISC_ID(), 
                                                          fAclaraciones.getAccId());
                if (lTmp == null)
                    request.setAttribute("muestraDetalle", "NO");
                else
                    request.setAttribute("muestraDetalle", "SI");
                request.setAttribute("descuentosDetalle", (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("descuentosView");
        }
        if ("descuentosView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lDescuentos = 
                    AclaracionesMngr.getDiscountsAccounts(fAclaraciones.getAccId());
                regs = lDescuentos;
                paginacion = true;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "descuentos";
        }
        if ("descuentosViewDetailFolio".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getFolId()))
                    fAclaraciones.setFolId(sesion.getAttribute("aclaraciones.folioaux").toString());
                List lTmp = 
                    AclaracionesMngr.getDiscountsDetailsFolio(fAclaraciones.getHDISC_ID(), 
                                                              fAclaraciones.getFolId());
                if (lTmp == null)
                    request.setAttribute("muestraDetalleFolio", "NO");
                else
                    request.setAttribute("muestraDetalleFolio", "SI");
                request.setAttribute("descuentosDetalleFolio", (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("descuentosViewFolio");
        }
        if ("descuentosViewFolio".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getFolId()))
                    fAclaraciones.setFolId(sesion.getAttribute("aclaraciones.folioaux").toString());
                List lDescuentosFolio = 
                    AclaracionesMngr.getDiscountsFolio(fAclaraciones.getFolId());
                regs = lDescuentosFolio;
                paginacion = true;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "descuentosFolio";
        }
        if ("retencionesView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lRetenciones = 
                    AclaracionesMngr.getRetentionsAccounts(fAclaraciones.getAccId());
                regs = lRetenciones;
                paginacion = true;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "retenciones";
        }
        if ("parcialidadesViewDetail".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lTmp = 
                    AclaracionesMngr.getPartialityAccounts(fAclaraciones.getHPAR_ID(), 
                                                           fAclaraciones.getAccId());

                request.setAttribute("parcialidadesDetalle", (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("parcialidadesView");
        }
        if ("parcialidadesView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lParcialidades = 
                    AclaracionesMngr.getPartialityAccounts(fAclaraciones.getAccId());
                List lParcialidades2 = new ArrayList();

                if (lParcialidades != null)
                    lParcialidades2 = 
                            AclaracionesMngr.getParcialidad(lParcialidades);

                regs = lParcialidades2;
                //regs = lParcialidades;
                paginacion = true;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "parcialidades";
        }
        if ("factibilidadesView".equals(forma.getAxn())) {
            try {
                List lFactibilidadesHeader = new ArrayList();
                if ("".equals(fAclaraciones.getFolId()))
                    fAclaraciones.setFolId(sesion.getAttribute("aclaraciones.folioaux").toString());
                List lFactibilidades = 
                    AclaracionesMngr.getFeasibilitiesFolios(fAclaraciones.getFolId(), 
                                                            lFactibilidadesHeader);
                request.setAttribute("aclara.factibilidades", 
                                     (Object)lFactibilidades);
                if (lFactibilidades != null) {

                    ////// aqui llenamos la lista del detalle

                    List lFactibilidadesHeader2 = new ArrayList();
                    long feaId = 0;
                    if (lFactibilidadesHeader.size() > 0) {
                        MovementsVO voTmp = 
                            (MovementsVO)lFactibilidadesHeader.get(0);
                        feaId = voTmp.getFeaId();
                        double subtotal = 
                            voTmp.getFeaTotalAmount() - voTmp.getDownPayment();
                        voTmp.setFeaSubtotal(subtotal);
                        lFactibilidadesHeader2.add(voTmp);

                        request.setAttribute("aclara.factibilidadesHeader", 
                                             lFactibilidadesHeader2.get(0));
                    } else {
                        MovementsVO voTmp = 
                            (MovementsVO)lFactibilidades.get(0);
                        feaId = voTmp.getFeaId();
                        double subtotal = 
                            voTmp.getFeaTotalAmount() - voTmp.getDownPayment();
                        voTmp.setFeaSubtotal(subtotal);
                        lFactibilidadesHeader.add(voTmp);
                        request.setAttribute("aclara.factibilidadesHeader", 
                                             lFactibilidadesHeader.get(0));
                    }

                    /////

                    ///// aqui llenamos la lista de los conceptos
                    List lFactibilidadesConcepts = new ArrayList();
                    lFactibilidadesConcepts = 
                            AclaracionesMngr.getConceptosFactibilidad(feaId);
                    request.setAttribute("aclara.factibilidadesConcepts", 
                                         (Object)lFactibilidadesConcepts);
                    ////
                }
                paginacion = false;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "factibilidades";
        }
        if ("inspeccionesView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lInspecciones = 
                    AclaracionesMngr.getInspectionsAccount(fAclaraciones.getAccId());
                request.setAttribute("datosInspecciones", 
                                     (Object)lInspecciones);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "inspecciones";


        }
        if ("emergenciesView".equals(forma.getAxn())) {
            //sesion.removeAttribute("backToAclarations");

            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                 List lEmergencias = 
                    AclaracionesMngr.getEmergenciesAccount(fAclaraciones.getAccId());
                    //request.setAttribute("datosEmergencias", (Object)lEmergencias);
                    regs = lEmergencias;
                    paginacion = true;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "emergencias";
        }
         
         
        if ("ordenView".equals(forma.getAxn())) {
        sesion.removeAttribute("backToAclarations");
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                long cuenta = 
                    (Long.parseLong(((AclaracionesForm)forma).getAccId()));
                regs = AclaracionesMngr.getOrdenesAccount(cuenta);
                paginacion = true;
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            sRet = "orden";
        }

        if ("quejasView".equals(forma.getAxn())) 
        {
                   //sesion.removeAttribute("cancelar");
                   //sesion.removeAttribute("backToAclarations");
                try {
                       if ("".equals(fAclaraciones.getAccId()))
                       fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                       List lQuejas = AclaracionesMngr.getComplaintsAccount(fAclaraciones.getAccId());
                       regs = lQuejas;
                       paginacion = true;
                       request.setAttribute("datosQuejas", (Object)lQuejas);
                       Object oTmp = AclaracionesMngr.getColores();
                       request.setAttribute("limitesPrioridad", oTmp);
                    } 
                     catch (SQLException e) 
                     {
                          throw new SCAException(e);
                     }

                  sRet = "quejas";
        }

        if ("mostrarTarifas".equals(forma.getAxn())) {
            try {
                List lCheck = buildRowsForDelete(forma, request);
                if (lCheck.size() > 0) {
                    AclaracionesForm aclaraForm = (AclaracionesForm)form;
                    LecturesVO voTmp = 
                        (LecturesVO)sesion.getAttribute("maxLectura");

                    if (((Double.parseDouble(aclaraForm.getLectura())) >= 
                         voTmp.getLectLecture())) {

                        double consumoTotal = 
                            ((Double.parseDouble(aclaraForm.getLectura())) - 
                             voTmp.getLectLecture()) * 
                            voTmp.getCalorificPower() * 
                            voTmp.getCorrectionFactor();

                        System.out.println("CONSUMOTORAL " + consumoTotal);

                        long tarifas = 
                            (Long.parseLong(((AclaracionesForm)forma).getRetId()));
                        long cuenta = 
                            (Long.parseLong(((AclaracionesForm)forma).getAccId()));
                        /* long meses =
                        (Long.parseLong(((AclaracionesForm)forma).getCantMeses()));*/ //LOS MESES YA NO SON NECESARIOS EN ESTOS CALCULOS 
                        List lSel = 
                            AclaracionesMngr.getConceptosSeleccionados(lCheck, 
                                                                       consumoTotal, 
                                                                       tarifas, 
                                                                       cuenta, 
                                                                       1);
                        tarifaConsultada = true;
                        request.setAttribute("tarifasCalcular", (Object)lSel);
                        request.setAttribute("calcularTotal", 
                                             sumaConceptos(lSel));
                    }else request.setAttribute("mayorLecturaCapturada", 
                                    Constants.LECTURA_CAPTURADA_MAYOR);
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            forma.setAxn("tarifasView");
        }
        if ("tarifasView".equals(forma.getAxn())) {
            sesion.removeAttribute("maxLectura");
            try {
                ((AclaracionesForm)forma).resetTarifas(mapping, request);
                LecturesVO lecVO = 
                    AclaracionesMngr.getMaxLecturas(fAclaraciones.getAccId());
                sesion.setAttribute("maxLectura", (Object)lecVO);
                List lTarifas = AclaracionesMngr.TipoConceptos();
                request.setAttribute("datosTarifas", (Object)lTarifas);
                AccountsVO voTmp = 
                    (AccountsVO)sesion.getAttribute("datosCliente");
                if (!tarifaConsultada)
                    fAclaraciones.setRetId(String.valueOf(voTmp.getRteId()));
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            sRet = "tarifas";
        }
        if ("cargosView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                long cuenta = 
                    (Long.parseLong(((AclaracionesForm)forma).getAccId()));
                regs = AclaracionesMngr.TipoCargos(cuenta);
                paginacion = true;
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            sRet = "cargos";
        }
        if ("sancionesView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                long cuenta = 
                    (Long.parseLong(((AclaracionesForm)forma).getAccId()));
                regs = AclaracionesMngr.getSanciones(cuenta);
                paginacion = true;

            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            forma.setAxn("findAccount");
            sRet = "sanciones";
        }
        if ("juridicoView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                regs = AclaracionesMngr.getHisLegal(fAclaraciones.getAccId());
                List lTmp = 
                    AclaracionesMngr.getLegal(fAclaraciones.getAccId());
                if (lTmp.size() > 0)
                    request.setAttribute("datosLegal", (Object)lTmp);
                paginacion = true;
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            sRet = "juridico";
        }
        if ("BitacoraPadronView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List mayoria = 
                    AclaracionesMngr.getbitacorapadrondatos(fAclaraciones.getAccId()); //Datos faltantes a mostrar
                List referencia = 
                    AclaracionesMngr.getbitacorapadronreferencia(fAclaraciones.getAccId()); //Referencia
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lTemp = 
                    AclaracionesMngr.getbitacorapadron(fAclaraciones.getAccId()); //Datos para el grid
                regs = lTemp;
                paginacion = true;
                request.setAttribute("mayoria", 
                                     (Object)mayoria.get(0)); //Datos faltantes a mostrar como fecha de alta,baja de la cuenta colonia,etc
                if (referencia.size() != 0) {
                    request.setAttribute("referencia", 
                                         (Object)referencia.get(0)); //REfencia del banco
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            sRet = "bitacoraPadron";
        }
        if ("CalendarioFacturacionView".equals(forma.getAxn())) {
            if (fAclaraciones.isBandera() == 
                true) { //Aqui se verifica si por primera vez se a ingresado al calendario, ya que la primera vez, se abre con la fecha actual
                Date dNow = new Timestamp(System.currentTimeMillis());
                fAclaraciones.setMetInvoiceDate4e(Constants.DATE_FORMAT.format(dNow));
            }
            if (fAclaraciones.getMetInvoiceDate4e() != null) {
                List principal = new ArrayList();
                for (int i = 0; i < sCampos.length; i++) {
                    List lCampo = new ArrayList();
                    lCampo = 
                            AclaracionesMngr.calendario(fAclaraciones.getMetInvoiceDate4e(), 
                                                        lCampo, 
                                                        sCampos[i].toString());
                    if (lCampo.size() > 0 && !lCampo.isEmpty()) {
                        principal.add(lCampo.toArray());
                        request.setAttribute("todoscampos" + i, 
                                             (Object)lCampo);
                    } //sirve para obtener la lista por separado segun cada campo
                    else if (principal.size() < 1 && principal.isEmpty() && 
                             i > 6) {
                        request.setAttribute("todos", (Object)principal);
                    } // sirve para saber si ya fueron recorridos todos los campos y no se hayo nada      
                }
            }
            try {
                if (fAclaraciones.getMetInvoiceDate4e() != null) {
                    List lTemp = 
                        AclaracionesMngr.getcalendariofacturacion(fAclaraciones.getAccId(), 
                                                                  fAclaraciones.getMetInvoiceDate4e()); //Datos para el grid
                    regs = lTemp;
                    if (regs.size() != 0)
                        request.setAttribute("tabla", (Object)lTemp);
                    paginacion = true;
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "calendarioFacturacion";
        }
        if ("lecturasViewFromLValidate".equals(forma.getAxn())) {
            datosUsuario = true;
            forma.setAxn("lecturasView");
        }
        if ("lecturasView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lLecturas = 
                    AclaracionesMngr.getLecturasAccount(fAclaraciones.getAccId());
                List lMicroMed = 
                    AclaracionesMngr.getMicroMedAccount(fAclaraciones.getAccId());
                regs = lLecturas;
                paginacion = true;
                paginacionLecturas = true;
                String sTmp = "";
                sTmp = AclaracionesMngr.insertForGraphic(us.getUserId(), fAclaraciones.getAccId(), (String)sesion.getAttribute("DBUSR_REPORTS"), (String)sesion.getAttribute("REP_PREFIX_NAME"));
                if(!sTmp.equals(""))
                    request.setAttribute("reporteId", sTmp);
                else
                    request.setAttribute("errorImg", "Error al obtener la imagen de consumos");
                request.setAttribute("datosMicroMed", (Object)lMicroMed);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (datosUsuario) {
                forma.setAxn("findAccount");
                sesion.setAttribute("toLecturesValidate", "");
                sRet = "toLecturesValidate";
            } else
                sRet = "lecturas";
        }
        if ("viewDetail".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lTmp = 
                    AclaracionesMngr.getEdoCuentaDetail(Long.parseLong(fAclaraciones.getAccId()), 
                                                        Long.parseLong(fAclaraciones.getCONG_ID()));
                request.setAttribute("datosDetalle", (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("findAccount");
        }
        /*
        if ("viewDetailLimpieza".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                List lTmp =
                    AclaracionesMngr.getDetailLimpieza(fAclaraciones.getAccId());
                request.setAttribute("datosDetalleLimpieza", (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("findAccount");
        }
        */
        if ("viewDetailFacturaciones".equals(forma.getAxn())) {
            try {
                List lTmp = new ArrayList();
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                if (Long.toString(Constants.CONG_REZAGO).equals(fAclaraciones.getCONG_ID())) {
                    lTmp = 
AclaracionesMngr.getEdoCuentaDetailFacturacionRezago(Long.parseLong(fAclaraciones.getAccId()), 
                                                     fAclaraciones.getCCC_PERIOD());
                } else {
                    lTmp = 
AclaracionesMngr.getEdoCuentaDetailFacturacion(Long.parseLong(fAclaraciones.getAccId()), 
                                               fAclaraciones.getCCC_PERIOD(), 
                                               Long.parseLong(fAclaraciones.getCONG_ID()));


                }

                if (lTmp.size() > 0)
                    request.setAttribute("datosDetalleFacturacion", 
                                         (Object)lTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("conceptosFacturaciones");
        }
        if ("conceptosFacturaciones".equals(forma.getAxn())) {
            try {
                String s = fAclaraciones.getCCC_PERIOD();
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                if (s != null) {
                    String periodo = s;
                    if (Character.isLetter(s.charAt(0))) {
                        request.setAttribute("periodo", s);
                        periodo = AclaracionesMngr.formatoPeriodoBack(s);
                    } else
                        request.setAttribute("periodo", 
                                             AplicaPagosMngr.formatoPeriodo(s));

                    List lFacturacion = 
                        AclaracionesMngr.getPeriodoFacturados(Long.parseLong(((AclaracionesForm)forma).getAccId()), 
                                                              periodo);
                    List lFacturacionRezago = 
                        AclaracionesMngr.getPeriodoFacturadosRezago(Long.parseLong(((AclaracionesForm)forma).getAccId()), 
                                                                    periodo);
                    LotesVO lotVO = AclaracionesMngr.getSubIdSecId((((AclaracionesForm)forma).getAccId()));
                    
                    List lRes = AclaracionesMngr.getEntregasPeriodo(Long.parseLong(fAclaraciones.getAccId()), periodo);                                             
                                                                    
                    List lTmp = 
                        AclaracionesMngr.getHisLecturesFacturacion((((AclaracionesForm)forma).getAccId()), 
                                                                   periodo, lotVO);
                    request.setAttribute("aclaracionFacturacion", 
                                         (Object)lFacturacion);
                    request.setAttribute("aclaracionFacturacionRezago", 
                                         (Object)lFacturacionRezago);
                                         
                    request.setAttribute("entregasFact", (Object) lRes);
                    if (lFacturacion.size() > 0)
                        request.setAttribute("edoCuentaEMPRESATOTAL", 
                                             sumaConceptosFacturacion(lFacturacion, 
                                                                      lFacturacionRezago));
                    if(lTmp.size() > 0)
                        request.setAttribute("aclaracionLecturas", (Object)lTmp.get(0));
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            //Setea la pagina actual
            if(sesion.getAttribute("currPage") != null){
                forma.setJ2p( (String)sesion.getAttribute("currPage") );
                fAclaraciones.setAxnPager("pager.jump");
            }
            forma.setAxn("facturacionesView");
            sRet = "facturaciones";
        }
        if ("facturacionesView".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                regs = 
AclaracionesMngr.getPeriodoCuenta(Long.parseLong(((AclaracionesForm)forma).getAccId()));
                paginacion = true;
                paginacionFacturacion = true;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "facturaciones";
        }
        if ("findAccountToPays".equals(forma.getAxn())) {
            sesion.setAttribute("backToPayAccount", "OK");
            forma.setAxn("findAccount");
        }
        if("mostrarQR".equals(forma.getAxn())){
            try {
                ruta = fAclaraciones.getRutaQR();
                BufferedImage image = ImageIO.read(new File(ruta));
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write( image, "jpg", baos );
                baos.flush();
                byte[] imageInByte = baos.toByteArray();
                byte[] bytes = new byte[1024];
                ByteArrayInputStream is = new ByteArrayInputStream(imageInByte);
                while (is.read(bytes) != -1) {
                    response.getOutputStream().write(bytes);
                }
                baos.close();
            }
            catch(Exception e){
                log.debug(e.getMessage());
            }
        }
        if ("findAccount".equals(forma.getAxn())) {
            DataObject doTmp = null;
            
            Connection con = null;
            if (!"".equals(fAclaraciones.getAccId())) {
                try {
                    sesion.setAttribute("aclaraciones.cuentaux", 
                                        fAclaraciones.getAccId());
                    doTmp = findCuenta(buildFilterForFindCuenta(forma));
                } catch (SCAException e) {
                    throw new SCAException(e);
                }
            }
            if (datosUsuario) {
                AccountsVO voTmp = (AccountsVO)doTmp;
                voTmp.setNumReferencia(AclaracionesMngr.calcReferencia(String.valueOf(voTmp.getAccId()), 
                                                                       voTmp.getLotBlock(), 
                                                                       voTmp.getLotLot()));
                                                                       
                /**** GENERACION DE CODIGO QR DE INFO GENERAL ****/
               /* try{
                    ruta = AclaracionesMngr.QRAccountsInfoGeneral(Long.toString(voTmp.getAccId()), con, voTmp.getSub(), voTmp.getSec());
                    fAclaraciones.setRutaQR(ruta);
                    request.setAttribute("ruta", "Si encontro");
                }catch(Exception e){
                    log.debug(e.getMessage());
                }*/
                /*** TERMIA LA GENERACION DE CODIGO QR DE INFO GENERAL ***/
                // la linea de abajo le concatena aclara.mes_(esta variable esta en el AppResource el mes que lo saca del periodo
                //voTmp.setMesFacturado("aclara.mes_" + voTmp.getMesFacturado().substring(4, 6));  
                voTmp.setMesFacturado(AplicaPagosMngr.formatoPeriodo(voTmp.getMesFacturado()));
                sesion.setAttribute("datosCliente", voTmp);
            } else if (doTmp == null) {
                String currentPeriod = findCurrentPeriod(buildFilterForFindCuenta(forma));
                request.setAttribute("currentPeriod",currentPeriod);
                setViewEmpty(form, request, sesion, "cuenta");
            } else {
                try {
                    boolean band = false;
                    AccountsVO voTmp = (AccountsVO)doTmp;
                    voTmp.setNumReferencia(AclaracionesMngr.calcReferencia(String.valueOf(voTmp.getAccId()), 
                                                                           voTmp.getLotBlock(), 
                                                                           voTmp.getLotLot()));
                    //voTmp.setMesFacturado("aclara.mes_" + voTmp.getMesFacturado().substring(4, 6));
                    /**** GENERACION DE CODIGO QR DE INFO GENERAL ****/
                    /*ruta = AclaracionesMngr.QRAccountsInfoGeneral(Long.toString(voTmp.getAccId()), con, voTmp.getSub(), voTmp.getSec());
                    fAclaraciones.setRutaQR(ruta);
                    request.setAttribute("ruta", "Si encontro");*/
                    /*** TERMIA LA GENERACION DE CODIGO QR DE INFO GENERAL ***/
                    voTmp.setMesFacturado(AplicaPagosMngr.formatoPeriodo(voTmp.getMesFacturado()));
                    AclaracionFactVO voAclaraFac = new AclaracionFactVO();
                    voAclaraFac.setAccId(Long.parseLong(fAclaraciones.getAccId()));
                    voAclaraFac = 
                            AclaracionesMngr.getAclaracionesFacturacion(voAclaraFac);
                    if (voAclaraFac == null){
                        band = true;
                        request.setAttribute("Facturacion", "0");
                    }
                    else
                        voAclaraFac.setServicios(AclaracionesMngr.getServiciosCuentaString(Long.parseLong(fAclaraciones.getAccId())));
                    List lCon = 
                        AclaracionesMngr.getAclaracionesEdoCta(Long.parseLong(fAclaraciones.getAccId()));

                    List lRes = AclaracionesMngr.getGarantiaInstalacion(
                                                        Long.parseLong(fAclaraciones.getAccId()));
                    if (!lRes.isEmpty()) {
                        HashMap hsmRes  = (HashMap) lRes.get(0);
                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                        Timestamp garantia = (Timestamp) hsmRes.get("GARANTIA");
                        Timestamp conversion = (Timestamp) hsmRes.get("CONVERSION");
                        
                        request.setAttribute("garantia", dateFormat.format(
                            new Date(garantia.getTime())
                        ));
                        if(conversion != null){
                            request.setAttribute("conversion", dateFormat.format(
                                new Date(conversion.getTime())
                            ));
                        }
                    }
                    /*List lConLimp =
                        AclaracionesMngr.getCurrentLimpieza(Long.parseLong(fAclaraciones.getAccId()));*/
                    sesion.setAttribute("datosCliente", voTmp);
                    request.setAttribute("datosFactura", voAclaraFac);
                    request.setAttribute("edoCuentaEMPRESA", (Object)lCon);
                    request.setAttribute("edoCuentaEMPRESATOTAL", 
                                         sumaConceptos(lCon));
                    /*request.setAttribute("edoCuentaLimpieza",
                                         (Object)lConLimp);*/
                    fAclaraciones.setFocus("true");
                    if (band)
                        setViewEmpty(form, request, sesion, "fact");
                } catch (Exception e) {
                    throw new SCAException(e);
                }
            }
        }
        if ("viewEmptyFolio".equals(forma.getAxn())) {
            setViewEmpty(form, request, sesion, "folio");
            sRet = "successFolio";
        }
        if ("findFolioToPays".equals(forma.getAxn())) {
            sesion.setAttribute("backToPayFolio", "OK");
            forma.setAxn("findFolio");
        }
        if ("pagosDetailFolio".equals(forma.getAxn())) {
            try {
                List lTmp = 
                    AclaracionesMngr.getPaymentDetailsAccount(fAclaraciones.getPAYMENT_ID(), 
                                                              Constants.NORMAL);
                if (lTmp.size() > 0)
                    request.setAttribute("datosDetalleFolio", (Object)lTmp);
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            forma.setAxn("viewPaymentsFolio");
        }
        if ("viewPaymentsFolio".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getFolId()))
                    fAclaraciones.setFolId(sesion.getAttribute("aclaraciones.folioaux").toString());
                List lPagos = 
                    AclaracionesMngr.getPaymentsFolio(fAclaraciones.getFolId());
                request.setAttribute("datosPagosFolio", (Object)lPagos);
                request.setAttribute("gridPagos", "OK");
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            sRet = "pagosFolio";
        }
        if ("findFolio".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(fAclaraciones.getFolId())) {
                try {
                    sesion.setAttribute("aclaraciones.folioaux", 
                                        fAclaraciones.getFolId());
                    doTmp = findFolio(buildFilterForFindFolio(forma));
                } catch (SCAException e) {
                    throw new SCAException(e);
                }
            }
            if (doTmp == null) {
                setViewEmpty(form, request, sesion, "folio");
            } else {
                try {
                    FoliosVO voTmp = (FoliosVO)doTmp;
                    String cadena = null;
                    cadena = AclaracionesMngr.getCadenaFolio();
                    voTmp.setNumReferencia(AclaracionesMngr.calcReferenciaFolio(String.valueOf(voTmp.getFolId()), 
                                                                                cadena));
                    sesion.setAttribute("datosCliente", voTmp);
                    fAclaraciones.setFocus("true");
                    List lCon = 
                        AclaracionesMngr.getAclaracionesEdoFolio(Long.parseLong(fAclaraciones.getFolId()));
                    //sesion.setAttribute("edoFolioEMPRESA", (Object)lCon);
                    //sesion.setAttribute("edoFolioEMPRESATOTAL",sumaConceptos(lCon)); 
                    request.setAttribute("edoFolioEMPRESA", (Object)lCon);
                    request.setAttribute("edoFolioEMPRESATOTAL", 
                                         sumaConceptos(lCon));
                    if (lCon.size() > 0) {
                        AclaracionEdoCtaVO voEdoCta = 
                            (AclaracionEdoCtaVO)lCon.get(lCon.size() - 1);
                        if (voEdoCta.getMovsId() == Constants.STATUS_PAGADO)
                            request.setAttribute("edoFolio", "pagado");
                        else
                            request.setAttribute("edoFolio", "nopagado");
                    } else
                        request.setAttribute("edoFolio", "vacio");
                    forma.setAxn("inspeccionesFolio");
                    fAclaraciones.setRadioCobro("folio");
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
            sRet = "successFolio";
        }
        if ("viewInspeccionesFolio".equals(forma.getAxn())) {
            try {
                if ("".equals(fAclaraciones.getFolId()))
                    fAclaraciones.setFolId(sesion.getAttribute("aclaraciones.folioaux").toString());
                List lInspecciones = 
                    AclaracionesMngr.getInspectionsFolio(fAclaraciones.getFolId());
                if (lInspecciones.size() > 0)
                    request.setAttribute("datosInspeccionesFolio", 
                                         (Object)lInspecciones);
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("errorBD", new ActionMessage("aclara.errorDB"));
                saveErrors(request, aes);
            }
            sRet = "inspeccionesFolio";
        }
        if ("condicionarView".equals(forma.getAxn())) {
            try {
                ConditionalDO condFilter = new ConditionalDO();
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                condFilter.setAccId(Long.parseLong(fAclaraciones.getAccId()));
                regs = ConditionalDAO.select(condFilter, null, null);
                paginacion = true;
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("aclara.condicionaMensaje"));
                saveErrors(request, aes);
                log.error(e);

            }
            sRet = "aclaraCondicionar";
        }

        if ("toRePrint".equals(forma.getAxn())) {
            try {
                String id = "";
                if ("cuenta".equals(fAclaraciones.getTipoCobro())) {
                    id = fAclaraciones.getAccId();
                } else if ("folio".equals(fAclaraciones.getTipoCobro())) {
                    id = fAclaraciones.getFolId();
                }
                //Busca y agrega como a atributo a request los ultimo "n" tickets de una cuenta.
                request.setAttribute("ultimosTickets", 
                                     (Object)AplicaPagosMngr.getReimpresionTicket(id, 
                                                                                  fAclaraciones.getTipoCobro()));
                sRet = "toRePrint";
            } catch (SQLException e) {
                log.debug("ERROR DE TICKET : " + e.getMessage());
                request.setAttribute("errorHisTicket", "OK");
            }
        }
        if ("imprimeReporte".equals(forma.getAxn())) {
            Connection con = null;
            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                if ("".equals(fAclaraciones.getAccId()))
                    fAclaraciones.setAccId(sesion.getAttribute("aclaraciones.cuentaux").toString());
                String sTmp = 
                    HistoriasAutomaticasMngr.imprimeReporte(AclaracionesMngr.buildAccIdReports(fAclaraciones.getAccId()), 
                                                            us, con);
                con.commit();
                ReportCaller rc = 
                    new ReportCaller("REP08_HIST_USUARIOS.rdf", "CACHE", "", 
                                     "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                request.setAttribute(FORWARD_RET, 
                                     rc.runReport(Long.parseLong(sTmp)));
                sRet = null;
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
            } finally {
                try {
                    con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }

        if (paginacion) {
            if (sesion.getAttribute("pager.pageSizesLecturas") == null)
                sesion.setAttribute("pager.pageSizesLecturas", 
                                    (Object)Pager.getPageSizesLectures());
            fAclaraciones.setAxn(fAclaraciones.getAxnPager());//esta si
            if (("".equals(forma.getPgs()) && paginacionLecturas) || 
                paginacionFacturacion) {
                if(fAclaraciones.getAxn() != null && !fAclaraciones.getAxn().equals("pager.setPg"))
                    forma.setPgs("12");
                if(!paginacionFacturacion)
                    ((AclaracionesForm)form).setAxn("pager.setPg");
            }
            int pgSize = us.getPageSize();//esta si
            pager.setPager(regs);//esta si
            pager.setPageSize(pgSize);  //esta si          
            navigate(pager, forma, sesion, request, us);//esta si
            if(pager.getCurrentPage() != 1)
                sesion.setAttribute("currPage", String.valueOf(pager.getCurrentPage()) );//esta si
            else
                sesion.removeAttribute("currPage");
        }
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
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatConceptsDO doFilter = new CatConceptsDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;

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
        String cuenta = ((AclaracionesForm)form).getAccId();
        try {
            if (cuenta != null && !("".equals(cuenta))) {
                request.setAttribute("serviciosCuenta", 
                                     (Object)AclaracionesMngr.getServiciosCuenta(Long.parseLong(((AclaracionesForm)form).getAccId())));
            }
            if (sesion.getAttribute("aclnTarifas.tipoRetId") == null) {
                List lTar = AclaracionesMngr.TipoTarifas();
                sesion.setAttribute("aclnTarifas.tipoRetId", (Object)lTar);
            }
            if (sesion.getAttribute("aclnObservaciones.classPhoto") == null) {
                sesion.setAttribute("aclnObservaciones.classPhoto", (Object)AclaracionesMngr.getClassPhoto());
            }
        } catch (SQLException e) {
            log.debug(">>>> E R R O R >>>>" + e.getMessage());
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    /**
     * Funci�n que contruye la Vista Vac�a a mostrar cuadno sea necesario en la pantalla de cobros.
     * Muestra vac�o cualquier tipo de informaci�n que se despliegue en la pantalla de cobros, adem�s de incluir
     * atributos en el Request que deshabilitan vistas y opciones es la pantalla de cobros.
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer
     * @param request Request que estamos procesando
     * @param tipo Valor que nos indica si estamos trabajando con una Cuenta o con un Folio
     */
    protected void setViewEmpty(ActionForm form, HttpServletRequest request, 
                                HttpSession sesion, String tipo) {
        AclaracionesForm fAclaraciones = (AclaracionesForm)form;
        if ("cuenta".equals(tipo)) {
            fAclaraciones.setTipoCobro("cuenta");
            fAclaraciones.setRadioCobro("cuenta");
            fAclaraciones.setAccId("");
        }
        if ("folio".equals(tipo)) {
            fAclaraciones.setTipoCobro("folio");
            fAclaraciones.setRadioCobro("folio");
            fAclaraciones.setFolId("");
        }
        fAclaraciones.setFocus("true");
        AccountsVO voAcc = new AccountsVO();
        voAcc.setClienteName("");
        voAcc.setRteId(-1);
        //voAcc.setMesFacturado("aclara.vacio");
        voAcc.setMesFacturado("");
        voAcc.setLocationNum("");
        voAcc.setClienteName("");
        voAcc.setDireccion("");
        voAcc.setClnDirFis("");
        voAcc.setClienteDireccion("");
        voAcc.setAccDA("");
        fAclaraciones.setTipoId("");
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
        FoliosVO voFol = new FoliosVO();
        voFol.setFolId(0);
        request.setAttribute("serviciosCuenta", null);
        request.setAttribute("introView", "OK");
        if ("cuenta".equals(tipo)) {
            sesion.setAttribute("datosCliente", voAcc);
        }
        if ("folio".equals(tipo)) {
            sesion.setAttribute("datosCliente", voFol);
        }
        request.setAttribute("datosFactura", voAFact);
        sesion.removeAttribute("toLecturesValidate");
        request.removeAttribute("edoCuentaEMPRESA");
        request.removeAttribute("edoCuentaEMPRESATOTAL");
        //request.removeAttribute("edoCuentaLimpieza");
    }

    /**
     * Crea filtro para buscar una Cuenta
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindCuenta(FormBase form) {
        AclaracionesForm forma = (AclaracionesForm)form;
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
        AclaracionesForm forma = (AclaracionesForm)form;
        FoliosVO doRow = new FoliosVO();
        String sTmp = null;
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        return doRow;
    }

    /**
     * Funci�n que busca una cuenta y trae la descripci�n a mostrar.
     * 
     * @param doFilter filtro con la cuenta a buscar
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepci�n en caso de error en la l�gica
     */
    protected AccountsVO findCuenta(DataObject doFilter) throws SCAException {
        AccountsVO voRet = null;
        try {
            voRet = AccountsDAO.getCuentaAclaraciones((AccountsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }
    
    /**
     * Funci�n que busca el periodo actual y para ver si la cuenta existe
     * 
     * @param doFilter filtro con la cuenta a buscar
     * @return regresa voRet con los datos
     * @throws com.tecmty.SCAException lanza excepci�n en caso de error en la l�gica
     */
    protected String findCurrentPeriod(DataObject doFilter) throws SCAException {
        String voRet = "";
        try {
            voRet = AccountsDAO.getCurrentPeriod((AccountsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    /**
     * Funci�n que busca un folio y trae la descripci�n a mostrar.
     * 
     * @param doFilter filtro con el folio a buscar
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepci�n en caso de error en la l�gica
     */
    protected FoliosVO findFolio(DataObject doFilter) throws SCAException {
        FoliosVO voRet = null;
        try {
            voRet = FoliosDAO.getFolioVO((FoliosVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }


    private AclaracionEdoCtaVO sumaConceptos(List lConceptos) {
        double subtotal = 0, taxes = 0, total = 0, sibsidio = 
            0, pagoAnticipado = 0;
        for (Iterator i = lConceptos.iterator(); i.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = (AclaracionEdoCtaVO)i.next();
            subtotal += voTmp.getSubtotal();
            taxes += voTmp.getTaxes();
            total += voTmp.getTotal();
            sibsidio += voTmp.getMovSubsidyAmount();
            pagoAnticipado = voTmp.getProBalanceApplied();
        }
        AclaracionEdoCtaVO voTotal = new AclaracionEdoCtaVO();
        voTotal.setCongDescription("CONSUMO");
        voTotal.setSubtotal((((double)Math.round(subtotal * 100)) / 100));
        voTotal.setTaxes((((double)Math.round(taxes * 100)) / 100));
        voTotal.setTotal((((double)Math.round(total * 100)) / 100));
        voTotal.setMovSubsidyAmount((((double)Math.round(sibsidio * 100)) / 
                                     100));
        voTotal.setTotalFinal(voTotal.getTotal() - pagoAnticipado);
        return voTotal;
    }

    /**
     * Funci�n que suma los valores de los conceptos del Estado de Cuenta de una cuenta.
     * 
     * @param lConceptos    recibe una lista que contiene el estadod e cuenta a ser sumado
     * @return              regresa un registro con el total del Estado de Cuenta
     */
    private AclaracionEdoCtaVO sumaConceptosFacturacion(List lConceptos, 
                                                        List lConceptosRezago) {
        double subtotal = 0, taxes = 0, total = 0, sibsidio = 
            0, pagoAnticipado = 0;
        double subtotalRezago = 0, taxesRezago = 0, totalRezago = 
            0, sibsidioRezago = 0, pagoAnticipadoRezago = 0;
        for (Iterator i = lConceptos.iterator(); i.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = (AclaracionEdoCtaVO)i.next();
            subtotal += voTmp.getSubtotal();
            taxes += voTmp.getTaxes();
            total += voTmp.getTotal();
            sibsidio += voTmp.getMovSubsidyAmount();
            pagoAnticipado = voTmp.getProBalanceApplied();
        }
        for (Iterator i = lConceptosRezago.iterator(); i.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = (AclaracionEdoCtaVO)i.next();
            subtotalRezago += voTmp.getSubtotal();
            taxesRezago += voTmp.getTaxes();
            totalRezago += voTmp.getTotal();
            sibsidioRezago += voTmp.getMovSubsidyAmount();
            pagoAnticipadoRezago = voTmp.getProBalanceApplied();
        }
        double subtotalF = 0, taxesF = 0, totalF = 0, sibsidioF = 
            0, pagoAnticipadoF = 0;
        subtotalF = subtotal + subtotalRezago;
        taxesF = taxes + taxesRezago;
        totalF = total + totalRezago;
        sibsidioF = sibsidio + sibsidioRezago;
        pagoAnticipadoF = pagoAnticipado + pagoAnticipadoRezago;
        AclaracionEdoCtaVO voTotal = new AclaracionEdoCtaVO();
        voTotal.setCongDescription("CONSUMO");
        voTotal.setSubtotal((((double)Math.round(subtotalF * 100)) / 100));
        voTotal.setTaxes((((double)Math.round(taxesF * 100)) / 100));
        voTotal.setTotal((((double)Math.round(totalF * 100)) / 100));
        voTotal.setMovSubsidyAmount((((double)Math.round(sibsidioF * 100)) / 
                                     100));
        voTotal.setTotalFinal(voTotal.getTotal() - pagoAnticipadoF);
        return voTotal;
    }

    protected int checkSele(List doList, 
                            Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatConceptsDO doRow = new CatConceptsDO();
                CatConceptsDO doFilter = (CatConceptsDO)it.next();
                iRet = CatConceptsDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
}
