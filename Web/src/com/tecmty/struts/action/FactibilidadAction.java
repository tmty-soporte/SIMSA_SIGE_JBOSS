package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.ClientsVO;
import com.tecmty.db.bean.FeasibilitiesDO;
import com.tecmty.db.bean.FeasibilitiesHeaderDO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.NeighborhoodDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.db.dao.FeasibilitiesHeaderDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.NeighborhoodDAO;
import com.tecmty.db.dao.ServiciosDAO;
import com.tecmty.mngr.FactibilidadMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.FactibilidadForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ServiciosForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.DecimalFormat;
import java.text.ParseException;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class FactibilidadAction extends ActionBase {
    private static Log log = LogFactory.getLog(FactibilidadAction.class);

    /**
     * Aqui es donde se define los axn (acciones) que se utilizaran los cuales se encuentran
     * aparte del framework. 
     * 
     * self.insert:   Manda llamar al metodo insert del ActionBase el cual se va a
     * encargar de insertar registros a la tabla de folios y feasibilities_header posteriormente
     * manda a llamar a la funcion insertMany que va a hacer la encargada de insertar multiples
     * registros a la tabla de Movements, despues manda llamar a la funcion insertMovments que se encarga
     * de insertar multiples registros en la tabla de Movements y por ultimo mandarte a la pantalla de 
     * resultado de mensualidades.
     * factRow: 	  Localiza un cliente solicitado por el actor y te regresa a la pagina de factibilidades.
     * cmenRow: 	  Localiza un cliente solicitado por el actor y te manda a la pagina de de costo de mensualidades
     * genFact: 	  Se encarga de generar la factibilidad de acuerdo a las fechas, enganche , iva
     * y montos establecidos, realiza una consulta al cliente para mostrar a quien pertenece
     * dicha factibilidad y te regresa a la pantalla de generar captura de mensualidades para
     * mostrar el resutado.
     * findClient: 	  Busca un cliente.
     * datosCons: 	  Realiza una busqueda del cliente y actualiza sus datos.
     * almHeader: 	  Manda a la pantalla de Factibilidad de Conceptos.
     * calcular: 	  Busca los conceptos solicitados por el usuario y le muestra los detalles
     * addConcept: 	  Carga en la sesion una lista que contiene cada uno de los conceptos agregado o eliminados por el usuario.
     * regresaConFac: Regresa a la pantalla de conceptos de factibilidades
     * deleteRegs:    Elimina registros o conceptos que se encuentran en la lista que esta en sesion
     * listaFinal:    Construye una lista para insertar registros en las tablas de FEA_X_CONCEPT y FEASIBILITIES_HEADER
     * doForward.printFactibilidad: Imprime la factura de la factibilidad
     * doForward.printFactibilidadDoc: Imprime los documentos de la factibilidad
     * regresaPantallaFactibilidad: Regresa Pantalla Factibilidad
     * resimpRow: Regresa a la pantalla de resultado mensualidad después de imprimir
     * 
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager es el objeto que maneja la paginacion
     * @return
     * @throws IOException
     * @throws ServletException
     * @throws com.tecmty.SCAException
     */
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
        Date dNow = new Timestamp(System.currentTimeMillis());
        FactibilidadForm forma = (FactibilidadForm)form;
        HttpSession sesion = request.getSession();
        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            forma.setAccId("");
            forma.setCanBand("");
            forma.setCantidad("");
            forma.setClnId("");
            forma.setCodigo("");
            forma.setColonia("");
            forma.setCondicionespago("");
            forma.setConstructor("");
            forma.setDescripcion("");
            forma.setDescripcionObra("");
            forma.setDireccion("");
            forma.setEnganche("");
            forma.setFeaId("");
            forma.setFolId("");
            forma.setFraccionamiento("");
            forma.setIntMensual("");
            forma.setLotesIncluidos("");
            forma.setMetrosConstruir("");
            forma.setMonMensual("");
            forma.setNumMensualidad("");
            forma.setPreBand("");
            forma.setPrecio("");
            forma.setRequisito("");
            forma.setSuperficieTerreno("");
            forma.setTipoObra("");
            forma.setTotalLotes("");
            forma.setTotalViviendas("");
            forma.setTotFact("");
            forma.setUbicacionObra("");
            forma.setManzana("");
            sesion.setAttribute("factibilidad.lista", null);
            sesion.setAttribute("factibilidad.contElem", null);
            sRet = "success";
        }
        if ("self.insert".equals(forma.getAxn())) {
            sesion = request.getSession();
            if ("iniciaflujo.factibilidad".equals(sesion.getAttribute("flujo.factibilidad"))) {
                FactibilidadForm sForma = (FactibilidadForm)form;
                String sId = sForma.getClnId();

                UserSession user = getUser(request);
                double subtotal = 0;

                String total = (String)sesion.getAttribute("total");
                List lTmp = (List)sesion.getAttribute("factibilidad.lista");
                if (lTmp != null) {
                    List lFacs = new ArrayList();
                    subtotal = 
                            FactibilidadMngr.insertFeasibility(buildRowForInsert(sForma, 
                                                                                 request), 
                                                               lTmp, lFacs, 
                                                               getDatesNMontos(request, 
                                                                               sForma), 
                                                               sForma, user, 
                                                               request, dNow);
                    sesion.setAttribute("flujo.factibilidad", 
                                        "terminaflujo.factibilidad");
                    sesion.setAttribute("lmensualidades", (Object)lFacs);
                    request.setAttribute("lmensualidades", (Object)lFacs);
                }
                sId = sForma.getFeaId();
                lTmp = 
findFactibilidad(ServiciosMngr.buildFilterForFindFactibilidad(forma));
                sesion.setAttribute("factibilidad.listalTmp", (Object)lTmp);
                if (lTmp.size() != 0) {
                    request.setAttribute("feasibility", lTmp.get(0));
                    sesion.setAttribute("feasibility", lTmp.get(0));
                } else {
                    request.setAttribute("feasibility", null);
                    sesion.setAttribute("feasibility", null);
                }
                request.setAttribute("subtotal", 
                                     Constants.CURRENCY_FORMAT.format(subtotal));
                sesion.setAttribute("subtotal", 
                                    Constants.CURRENCY_FORMAT.format(subtotal));
                request.setAttribute("enganche", sForma.getEnganche());
                sesion.setAttribute("enganche", sForma.getEnganche());
                sesion.setAttribute("total", total);

                forma.setAxn("");
                sRet = "resmenRow";
            } else
                forma.setAxn("resimpRow");
        }
        if ("resimpRow".equals(forma.getAxn())) {

            List lFacsTmp = (List)sesion.getAttribute("lmensualidades");
            request.setAttribute("lmensualidades", (Object)lFacsTmp);
            List lTmp = (List)sesion.getAttribute("factibilidad.listalTmp");
            if (lTmp.size() > 0)
                request.setAttribute("feasibility", lTmp.get(0));
            else
                request.setAttribute("feasibility", null);
            String subtotal = (String)sesion.getAttribute("subtotal");
            request.setAttribute("subtotal", subtotal);
            String enganche = (String)sesion.getAttribute("enganche");
            request.setAttribute("enganche", enganche);
            String total = (String)sesion.getAttribute("total");
            sesion.setAttribute("total", total);

            forma.setAxn("");
            sRet = "resmenRow";
        }
        if ("factRow".equals(forma.getAxn())) {
            List lTmp = 
                findCliente(ServiciosMngr.buildFilterForFindCliente(forma));
            if (lTmp.size() != 0) {
                request.setAttribute("busquedafactRow", lTmp.get(0));
            }
            forma.setAxn("factRow");
            sRet = "success";
        }
        if ("cmenRow".equals(forma.getAxn())) {
            forma.setAxn("");
            sRet = "cmenRow";
        }
        if ("genFact".equals(forma.getAxn())) {
            List lTmp = new ArrayList();
            double enganche = 
                Double.parseDouble(request.getParameter("enganche"));
            double monto = 0.0;
            String total = (String)sesion.getAttribute("totalg");
            double dTotal = enganche;
            double dSubtotal = 0;
            Calendar cal = Calendar.getInstance();
            long lInicial = cal.get(Calendar.DATE);
            long lMes = cal.get(Calendar.MONTH) + 2;
            long lAno = cal.get(Calendar.YEAR);
            if (lMes > 12) {
                lMes = 1;
                lAno++;
            }
            monto = 
                    (Double.parseDouble(total) - enganche) / Integer.parseInt(forma.getNumMensualidad());
            monto = ((double)Math.round(monto * 100)) / 100;
            for (int i = 0; i < Integer.parseInt(forma.getNumMensualidad()); 
                 i++) {
                long lDia = lInicial;
                if (lMes == 2 && lDia > 28)
                    if (lAno % 4 == 0 && 
                        ((lAno % 100 != 0) || (lAno % 400 == 0)))
                        lDia = 29;
                    else
                        lDia = 28;
                if (lDia == 31 && 
                    (lMes == 4 || lMes == 6 || lMes == 9 || lMes == 11))
                    lDia = 30;
                String dia = Long.toString(lDia);
                String mes = Long.toString(lMes);
                String ano = Long.toString(lAno);
                if (lDia < 10)
                    dia = "0" + dia;
                if (lMes < 10)
                    mes = "0" + mes;
                dTotal += monto;
                dSubtotal += monto;
                HashMap hmTmp = new HashMap();
                hmTmp.put("monto", 
                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(monto));
                hmTmp.put("fecha", dia + "/" + mes + "/" + ano);
                lTmp.add((Object)hmTmp);
                lMes++;
                if (lMes > 12) {
                    lMes = 1;
                    lAno++;
                }
            }
            request.setAttribute("lista.monfec", (Object)lTmp);
            request.setAttribute("subtotal", 
                                 DecimalFormat.getCurrencyInstance().format(dSubtotal));
            request.setAttribute("enganche", 
                                 DecimalFormat.getCurrencyInstance().format(enganche));
            request.setAttribute("totalLista", 
                                 DecimalFormat.getCurrencyInstance().format(dTotal));
            sesion.setAttribute("totalLista", Double.toString(dTotal));
            forma.setAxn("");
            sRet = "cmenRow";
        }
        if ("regresaPantallaFactibilidad".equals(forma.getAxn())) {
            forma.setAxn("");
            sRet = "success";
        }
        if ("findClient".equals(forma.getAxn())) {
            List lTmp = findCln(ServiciosMngr.buildFilterForFindCln(forma));
            if (lTmp.size() != 0) {
                ClientsVO doRow = (ClientsVO)lTmp.get(0);
                forma.setDireccion(doRow.getClnAddress());
                forma.setColonia(Long.toString(doRow.getRznId()));
                request.setAttribute("busquedaCln", doRow);
                sesion.setAttribute("busquedaCln", doRow);
            } else {
                forma.setDireccion("");
                forma.setColonia("");
            }
            forma.setAxn("");
            sRet = "success";
        }
        if ("datosCons".equals(forma.getAxn())) {
            update(buildRowForUpdate(forma, request), 
                   buildFilterForUpdate(forma, request), null);
            List lTmp = findCln(ServiciosMngr.buildFilterForFindCln(forma));
            if (lTmp.size() != 0) {
                ClientsVO doRow = (ClientsVO)lTmp.get(0);
                sesion.setAttribute("busquedaCln", doRow);
            }
            //ponemos en el campo captura el interes que se encuentra en generals parameters
            try {
                String interes = FactibilidadMngr.getInteresFactibilidad();
                forma.setInteres(interes);
            }
            catch (SQLException e) {
                throw new SCAException(e.getMessage());
            }
            forma.setAxn("");
            sRet = "datosCons";
        }
        if ("almHeader".equals(forma.getAxn())) {
            forma.setAxn("");
            request.setAttribute("habilitaiva", "1");
            forma.setTipoOpcionIva("siniva");
            forma.setRadioIva("siniva");
            sRet = "conFac";
        }
        if ("calcular".equals(forma.getAxn())) {
            long congModule = 0;

            try {
                if (!"".equals(forma.getCodigo())) {
                    try {
                        congModule = 
                                MovementsDAO.getCongModule(Long.parseLong(forma.getCodigo()));
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }
                    List lCon = new ArrayList();
                    lCon = findConcept(forma, forma.getRadioIva());
                    if (lCon.size() != 0 && 
                        congModule == Long.parseLong(Constants.CONG_MODULE_FACTIBILIDAD)) {
                        request.setAttribute("busquedaConcepto", lCon.get(0));
                    }
                    double precio = 0;
                    long flagPrecio = 0;
                    long flagCantidad = 0;

                    ServiciosVO doRow = new ServiciosVO();
                    for (Iterator i = lCon.iterator(); i.hasNext(); ) {
                        doRow = (ServiciosVO)i.next();
                        precio = doRow.getPrice();
                        flagPrecio = doRow.getFlagPrice();
                        flagCantidad = doRow.getFlagQuantity();
                    }
                    if (flagPrecio == 1) {
                        forma.setValPrecioAbajo(Double.toString(precio));
                        forma.setPrecio(Double.toString(precio));
                    }
                    if (flagCantidad == 1)
                        forma.setCantidad("1");
                    else
                        doRow.setCantidad(1);
                    List lTmp = new ArrayList();
                    sesion = request.getSession();
                    if ((List)sesion.getAttribute("factibilidad.lista") != 
                        null) {
                        lTmp = (List)sesion.getAttribute("factibilidad.lista");
                        if (lTmp.size() > 0)
                            request.setAttribute("habilitaiva", "0");
                        else {
                            if (lCon.size() > 0 && 
                                congModule == Long.parseLong(Constants.CONG_MODULE_FACTIBILIDAD))
                                request.setAttribute("habilitaiva", "0");
                            else
                                request.setAttribute("habilitaiva", "1");
                        }
                    } else {
                        if (lCon.size() > 0 && 
                            congModule == Long.parseLong(Constants.CONG_MODULE_FACTIBILIDAD))
                            request.setAttribute("habilitaiva", "0");
                        else
                            request.setAttribute("habilitaiva", "1");
                    }
                    double total = 0.0;
                    for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                        doRow = (ServiciosVO)i.next();
                        total += doRow.getTotal();
                    }
                    double gTotal = total;
                    request.setAttribute("total", 
                                         Constants.CURRENCY_FORMAT.format(gTotal));
                    request.setAttribute("masconcepto", 
                                         Long.toString(lTmp.size()));
                }
                forma.setAxn("");
                sRet = "conFac";
                //request.setAttribute("habilitaiva","0");
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("addConcept".equals(forma.getAxn())) {
            ServiciosVO doRow = new ServiciosVO();
            long flagCantidad = 0;
            long congModule = 0;
            double poriva = 0;
            double poriva2 = 0;
            double poriva3 = 0;
            try {
                congModule = 
                        MovementsDAO.getCongModule(Long.parseLong(forma.getCodigo()));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            List lTmp = new ArrayList();
            List lCon = new ArrayList();
            try{
            	lCon = findConcept(forma, forma.getRadioIva());
            }catch(SQLException e){
            	log.error(e);
            }
            
            if (lCon.size() != 0 && 
                congModule == Long.parseLong(Constants.CONG_MODULE_FACTIBILIDAD)) {
                //request.setAttribute("busquedaConcepto", lCon.get(0));  CON ESTO COMENTADO SE LIMPIA EL APARATADO DEL CODIGO DEL CONCEPTO
            }
            String concepto = null;
            for (Iterator i = lCon.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                flagCantidad = doRow.getFlagQuantity();
                concepto = doRow.getConDescription();
                poriva = doRow.getPercentTax1();
                poriva2 = doRow.getPercentTax2();
                poriva3 = doRow.getPercentTax3();
            }
            if (flagCantidad == 0)
                doRow.setCantidad(1);

            if (sesion.getAttribute("factibilidad.lista") != null)
                lTmp = (List)sesion.getAttribute("factibilidad.lista");
            doRow.setConId(doRow.getConId());
            doRow.setConDescription(concepto);
            if (forma.getPreBand().equals("1"))
                doRow.setPrice(doRow.getPrice());
            else {
                doRow.setPrice(Double.parseDouble(forma.getPrecio()));
            }
            if (forma.getCanBand().equals("1"))
                doRow.setCantidad(doRow.getCantidad());
            else
                doRow.setCantidad(Long.parseLong(forma.getCantidad()));
            ///
            doRow.setPercentTax1(doRow.getPercentTax1());
            double tot = (doRow.getCantidad() * doRow.getPrice()); //- desc;
            doRow.setSubtotal(tot);
            double iva = tot * (poriva / 100);
            doRow.setAmountTax1(iva);
            ///

            ///
            double iva2 = tot * (poriva2 / 100);
            doRow.setAmountTax2(iva2);
            ///

            ///
            double iva3 = tot * (poriva3 / 100);
            doRow.setAmountTax3(iva3);
            ///

            //double subtotal = doRow.getCantidad() * doRow.getPrice();
            double totalcon = tot + (iva + iva2 + iva3);
            doRow.setTotal(totalcon);
            int agregaCon = 0;
            if (congModule == 
                Long.parseLong(Constants.CONG_MODULE_FACTIBILIDAD)) {
                List lServ = lTmp;
                ServiciosVO servRow = new ServiciosVO();
                for (Iterator j = lServ.iterator(); j.hasNext(); ) {
                    servRow = (ServiciosVO)j.next();
                    if (servRow.getConId() == 
                        Long.parseLong(forma.getCodigo())) {
                        agregaCon = 1;
                    }
                }
                if (agregaCon == 0)
                    lTmp.add(doRow);
            }
            if (agregaCon == 0)
                sesion.setAttribute("factibilidad.lista", (Object)lTmp);
            else
                request.setAttribute("conceptoexistente", forma.getCodigo());
            double total = 0;
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                total += doRow.getTotal();
            }

            double gTotal = total;
            //doRow.setTotal(total);
            request.setAttribute("total", 
                                 Constants.CURRENCY_FORMAT.format(gTotal));
            request.setAttribute("masconcepto", Long.toString(lTmp.size()));
            int contElem = 0;
            if (sesion.getAttribute("factibilidad.contElem") == null) {
                contElem = 1;
                request.setAttribute("habilitaiva", "0");
            } else {
                contElem = 
                        (Integer.parseInt(sesion.getAttribute("factibilidad.contElem").toString()) + 
                         1);
                request.setAttribute("habilitaiva", "0");
            }
            sesion.setAttribute("factibilidad.contElem", 
                                Integer.toString(contElem));
            doRow.setIndexTemp(contElem);
            forma.setAxn("");
            sRet = "conFac";
        }
        if ("regresaConFac".equals(forma.getAxn())) {
            ServiciosVO doRow = new ServiciosVO();
            List lTmp = new ArrayList();
            sesion = request.getSession();
            if ((List)sesion.getAttribute("factibilidad.lista") != null) {
                lTmp = (List)sesion.getAttribute("factibilidad.lista");
                if (lTmp.size() > 0)
                    request.setAttribute("habilitaiva", "0");
                else
                    request.setAttribute("habilitaiva", "1");
            } else
                request.setAttribute("habilitaiva", "1");
            double total = 0;
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                total += doRow.getSubtotal();
            }
            //double iva = total * .15;
            double gTotal = total; //+ iva;
            request.setAttribute("subtotal", 
                                 Constants.CURRENCY_FORMAT.format(total));
            //request.setAttribute("iva", Constants.CURRENCY_FORMAT.format(iva));
            request.setAttribute("total", 
                                 Constants.CURRENCY_FORMAT.format(gTotal));
            request.setAttribute("masconcepto", Long.toString(lTmp.size()));
            forma.setAxn("");
            sRet = "conFac";
        }
        if ("deleteRegs".equals(forma.getAxn())) {
            ServiciosVO doRow = new ServiciosVO();
            List lTmp = new ArrayList();
            sesion = request.getSession();
            if ((List)sesion.getAttribute("factibilidad.lista") != null)
                lTmp = (List)sesion.getAttribute("factibilidad.lista");
            /*long flagCantidad = 0;  CON ESTO COMENTADO SE LIMPIA EL APARATADO DEL CODIGO DEL CONCEPTO
            List lCon = new ArrayList();
            lCon = findConcept(forma,forma.getRadioIva());
            if (lCon.size() != 0) {
                request.setAttribute("busquedaConcepto", lCon.get(0));
            }
            String concepto = null;
            for (Iterator i = lCon.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                flagCantidad = doRow.getFlagQuantity();
                concepto = doRow.getConDescription();
            }
            if (flagCantidad == 0)
                doRow.setCantidad(1);*/
            List lRegs = buildRowsForDelete(forma, request);
            List lAux = deleteItems(lTmp, lRegs);
            lTmp = lAux;
            forma.setCbId(null);
            double total = 0;
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                total += doRow.getTotal();
            }
            //double iva = total * .15;
            double gTotal = total; //+ iva;
            request.setAttribute("total", 
                                 Constants.CURRENCY_FORMAT.format(gTotal));
            sesion.setAttribute("factibilidad.lista", (Object)lTmp);
            if (lTmp.size() > 0)
                request.setAttribute("habilitaiva", "0");
            else
                request.setAttribute("habilitaiva", "1");
            //doRow.setIndexTemp(lTmp.size());
            request.setAttribute("masconcepto", Long.toString(lTmp.size()));
            forma.setAxn("");
            sRet = "conFac";
        }
        if ("listaFinal".equals(forma.getAxn())) {
            /*long flagCantidad = 0;
		    List lCon = new ArrayList();
		    lCon = findConcept(forma);
		    if (lCon.size() != 0) {
		        request.setAttribute("busquedaConcepto", lCon.get(0));
		    }
			ServiciosVO doRow = new ServiciosVO();
			for (Iterator i = lCon.iterator(); i.hasNext(); ) {
				doRow = (ServiciosVO)i.next();
				flagCantidad = doRow.getFlagQuantity();
			}
			if (flagCantidad == 0)
				doRow.setCantidad(1);*/
            ServiciosVO doRow = new ServiciosVO();
            List lTmp = new ArrayList();
            sesion = request.getSession();
            if (!"iniciaflujo.factibilidad".equals(sesion.getAttribute("flujo.factibilidad")))
                sesion.setAttribute("flujo.factibilidad", 
                                    "iniciaflujo.factibilidad");
            if ((List)sesion.getAttribute("factibilidad.lista") != null)
                lTmp = (List)sesion.getAttribute("factibilidad.lista");
            sesion.setAttribute("factibilidad.lista", (Object)lTmp);
            double total = 0;
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                doRow = (ServiciosVO)i.next();
                total += doRow.getTotal();
            }
            //double iva = total * .15;
            double gTotal = total; //+ iva;
            sesion.setAttribute("totalg", Double.toString(gTotal));
            sesion.setAttribute("total", 
                                Constants.CURRENCY_FORMAT.format(gTotal));
            forma.setAxn("");
            sRet = "cmenRow";
        }
        return sRet;
    }

    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       SCAException, 
                                                       ServletException {
        FormBase lf = (FormBase)form;
        FactibilidadForm fFactibilidades = (FactibilidadForm)lf;
        ActionForward afRet = null;
        UserSession user = getUser(request);
        Connection con = null;
        HttpSession session = request.getSession();
        try {
            String lTmp = fFactibilidades.getFeaId();
            String lFolId = fFactibilidades.getFolId();
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            String sTmp = FactibilidadMngr.printFactibilidad(lTmp, user, con);
            String sFolId = FactibilidadMngr.printFactibilidadDocumento(lFolId, user, con);
            if ("doForward.printFactibilidad".equals(lf.getAxn())) {
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = new ReportCaller("FAC_FEASIBILITIES.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
                request.setAttribute(FORWARD_RET,afRet);
            }
            if ("doForward.printFactibilidadDoc".equals(lf.getAxn())) {
                long rdtId = Long.parseLong(sFolId);
                ReportCaller rc = new ReportCaller("DOC_FACT.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
                request.setAttribute(FORWARD_RET,afRet);
            }
            lf.setAxn("");
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return afRet;
    }


    /**Metodo encargado de construir registros para insertarse en la tabla de folios y feasibilities_header
     * @param doRow Es el objeto que contiene los registros a insertarse
     * @param conGlobal Es el objeto que establece la conexion con la base de datos
     * @return valor de iRet
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                con.setAutoCommit(false);
            }
            FeasibilitiesHeaderDO feaTmp = 
                ServiciosMngr.getFeasibilitiesRows((FeasibilitiesHeaderDO)doRow);
            if (feaTmp != null) {
                FoliosDO doTmp = 
                    ServiciosMngr.buildRowForInsertFolio((FeasibilitiesHeaderDO)doRow, feaTmp.getCreatedUser(), feaTmp.getCreatedDateTime());
                FoliosDAO.insert(doTmp, con);
                iRet = FeasibilitiesHeaderDAO.insert(feaTmp, con);
            }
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
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Funcion encargada de Actualizar la tabla de Clients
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
ClientsDAO.update((ClientsDO)doRow, (ClientsDO)doFilter, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    /**Función encargada de encontrar la factibilidad
     * @param doFilter es el objeto mediante el cual se realiza el filtrado
     * @param conGlobal es el objeto que establece la conexion con la base de datos
     * @return una lista con la informacion de la factibilidad
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
ServiciosDAO.select((FeasibilitiesDO)doFilter, "fea_id", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    /**Función encargada de encontrar la factibilidad solicitada por el actor utilizada para mostrar el
     * resultado de la factibilidad generada
     * @param doFilter es el objeto mediante el cual se realiza el filtrado
     * @return una lista con la informacion de la factibilidad
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    protected List findFactibilidad(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getServiciosFactibilidadVO((FeasibilitiesHeaderDO)doFilter, 
                                         "FEA_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(FeasibilitiesHeaderDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**Funcion encargada de encontrar el cliente solicitado por el actor
     * @param doFilter es el objeto mediante el cual se realiza el filtrado
     * @return una lista con la informacion del cliente
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se produce una excepcion
     */
    protected List findCliente(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getServiciosClienteVO((ServiciosVO)doFilter, "CLN_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**Función que se encarga de construir un renglon para actualizar los datos de la direccion y la colonia del cliente
     * @param form es el objeto mediante el cual se toman los nuevos datos
     * @param request
     * @return un dataobject con el contenido de los datos a actualizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        FactibilidadForm forma = (FactibilidadForm)form;
        ClientsDO doRow = new ClientsDO();
        String sTmp = null;
        UserSession user = getUser(request);
        if ((sTmp = forma.getDireccion()) != null && sTmp.length() != 0)
            doRow.setClnAddress(sTmp);
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRznId(Long.parseLong(sTmp));
        Date userNow = new Timestamp(System.currentTimeMillis());
        doRow.setLastUpdateDateTime(userNow);
        doRow.setLastUpdateUser(user.getUserId());

        return doRow;
    }

    /**Funcion que se encarga de regresar una lista con los elementos seleccionados por el usuario para se eliminados
     * @param form es el objeto que contiene los elementos seleccionados
     * @param request
     * @return regresa una lista con los elementos a hacer eliminados
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            lRet.add(ids[i]);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Funcion encargada de realizar un filtrado en la busqueda del cliente
     * @param form es el objeto mediante el cual se realiza el filtrado
     * @return regresa un dataobject que contiene el filtrado que se va a realizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se produce una exepcion
     */
    protected DataObject buildFilterForFindCliente(FormBase form) throws SCAException {
        ServiciosForm forma = (ServiciosForm)form;
        ClientsDO doRow = new ClientsDO();
        String sTmp = null;
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        return doRow;
    }

    /**funcion encargada de construir la fila para insertar en la tabla de folios y de 
     * factibilidades
     * @param form Objeto por el cual se toman los datos que se van a insertar
     * @param request
     * @return regresa un Dataobject con el contenido que se va a insertar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto se manda una exepcion
     */
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        FactibilidadForm forma = (FactibilidadForm)form;
        FeasibilitiesHeaderDO doRow = new FeasibilitiesHeaderDO();
        FoliosDO fRow = new FoliosDO();
        String sTmp = null;
        Date dNow = null;
        UserSession user = getUser(request);
        double sumaMonto = 0.0;
        List lTmp = new ArrayList();
        for (int i = 1; i <= Long.parseLong(forma.getNumMensualidad()); i++) {
            lTmp.add(request.getParameter("monto" + Long.toString(i)));
            sumaMonto += 
                    Double.parseDouble(request.getParameter("monto" + Long.toString(i)));
        }
        double abono = 0.0;
        doRow.setClnId(Long.parseLong(forma.getClnId()));
        fRow.setClnId(Long.parseLong(forma.getClnId()));
        doRow.setDownPayment(Double.parseDouble(forma.getEnganche()));
        doRow.setMonthlyPayments(Long.parseLong(forma.getNumMensualidad()));
        if (Long.parseLong(forma.getNumMensualidad()) > 0) {
            try {
                sTmp = request.getParameter("fecha1");
                dNow = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInitialDate(dNow);
                sTmp = 
request.getParameter("fecha" + forma.getNumMensualidad());
                dNow = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setFinalDate(dNow);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        } else {
            Date dTmp = new Date();
            doRow.setInitialDate(dTmp);
            doRow.setFinalDate(dTmp);
        }
        sTmp = request.getParameter("total");
        String sTmp2 = "";
        for (int i = 0; i < sTmp.length(); i++)
            if (sTmp.charAt(i) != ',')
                sTmp2 += sTmp.charAt(i);
        String total = sTmp2.substring(1, sTmp2.length());
        doRow.setFeaTotalAmount(Double.parseDouble(total));

        abono = Double.parseDouble(total) - sumaMonto;

        try {
            doRow.setFeaId(ServiciosMngr.getfeaId());
            forma.setFeaId(Long.toString(doRow.getFeaId()));
            fRow.setFolId(FoliosDAO.getFolioID());
            doRow.setFolId(fRow.getFolId());
            forma.setFolId(Long.toString(doRow.getFolId()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        Date userNow = new Timestamp(System.currentTimeMillis());
        doRow.setNbhdId(Long.parseLong(forma.getFraccionamiento()));
        doRow.setWorkType(((long)(Double.parseDouble(forma.getTipoObra()))));
        doRow.setFhdWorkLocation(forma.getUbicacionObra());
        doRow.setFhdWorkDescription(forma.getDescripcionObra());
        doRow.setBldId(((long)(Double.parseDouble(forma.getConstructor()))));
        doRow.setFhdGroundSurface(Double.parseDouble(forma.getSuperficieTerreno()));
        if ((sTmp = forma.getMetrosConstruir()) != null && sTmp.length() > 0)
            doRow.setFhdMetersConstruction(Double.parseDouble(forma.getMetrosConstruir()));
        doRow.setFhdLotsTotal(Long.parseLong(forma.getTotalLotes()));
        doRow.setFhdHousingTotal(Long.parseLong(forma.getTotalViviendas()));
        doRow.setFhdPaymentTerms(forma.getCondicionespago());
        doRow.setFhdLotsIncludedFeasibility(forma.getLotesIncluidos());
        doRow.setLastUpdateDateTime(userNow);
        doRow.setCreatedDateTime(userNow);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setFhdBlock(forma.getManzana());
        doRow.setfhdInterest(Long.parseLong(forma.getInteres()));
        return doRow;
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
        ClientsDO doRow = new ClientsDO();
        FactibilidadForm forma = (FactibilidadForm)form;
        doRow.setClnId(Long.parseLong(forma.getClnId()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    /**Funcion que se encarga de buscar un cliente
     * @param doFilter es el objeto que contiene el filtro que se va a realizar
     * @return regresa una lista con los datos del cliente
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected List findCln(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = null;
        try {
            lTmp = 
ServiciosMngr.getClientesVOFac((ClientsVO)doFilter, "cln_id");
            if (lTmp != null) {
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    lRet.add(ClientsVO.buildFromDO((HashMap)i.next()));
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    /**Funcion que se encarga de filtrar los plazos,precios,descuentos,cantidad
     * @param form es el objeto que contiene los datos necesarios para el filtrado de la busqueda
     * @return regresa un dataobject que contiene el filtrado que se va a realizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected DataObject buildFilterForFindPlazoPrecio(FormBase form) throws SCAException {
        FactibilidadForm forma = (FactibilidadForm)form;
        ServiciosVO doRow = new ServiciosVO();
        String sTmp = null;

        if ((sTmp = forma.getCodigo()) != null && sTmp.length() != 0) {
            doRow.setConId(Long.parseLong(sTmp));
            try {
                doRow.setRanId(MovementsDAO.getRanId(Constants.UNICO));
                doRow.setRteId(MovementsDAO.getRteId(Constants.UNICA));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        return doRow;
    }


    /**Funcion encargada de construir un filtro para la busqueda del concepto
     * @param form es el objeto por el cual se toman los datos a filtrar
     * @return regresa un dataobject con el filtro construido
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected DataObject buildFilterForFindConcepto(FormBase form) throws SCAException {
        FactibilidadForm forma = (FactibilidadForm)form;
        ServiciosVO doRow = new ServiciosVO();
        String sTmp = null;

        if ((sTmp = forma.getCodigo()) != null && sTmp.length() != 0) {
            doRow.setConId(Long.parseLong(sTmp));
            try {
                doRow.setRanId(MovementsDAO.getRanId(Constants.UNICO));
                doRow.setRteId(MovementsDAO.getRteId(Constants.UNICA));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        return doRow;
    }

    /**Funcion encargada de eliminar los registros seleccionados de la lista por el usuario
     * @param lTmp es la lista actual que se encuentra en sesion
     * @param doList es la lista que contiene los elementos seleccionados
     * @return regresa una lista contruida con los elementos ya eliminados
     */
    protected List deleteItems(List lTmp, List doList) {
        for (Iterator iterator = doList.iterator(); iterator.hasNext(); ) {
            long indice = Long.parseLong(iterator.next().toString());
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                ServiciosVO doTmp = (ServiciosVO)i.next();
                if (doTmp.getIndexTemp() == indice) {
                    i.remove();
                }
            }
        }
        return lTmp;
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
            if (sesion.getAttribute("lotes.TIPOCOLONIAALTA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                CatResidentialZoneVO dotmp = new CatResidentialZoneVO();
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneVO)null, 
                                                 doOrder, null);
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.TIPOCOLONIAALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.FRACCIONAMIENTOALTA") == null) {
                NeighborhoodDO doOrder = new NeighborhoodDO();
                doOrder.setNbhdName("");
                NeighborhoodDO doTmp = new NeighborhoodDO();
                List lTmp = 
                    NeighborhoodDAO.select((NeighborhoodDO)null, doOrder, 
                                           null);
                doTmp.setNbhdId(-1);
                doTmp.setNbhdName("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotes.FRACCIONAMIENTOALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("WORKTYPESALTA") == null) {
                List lTmp = FactibilidadMngr.getTipoTrabajo();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("WORKTYPESALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("TIPOBUILDERSALTA") == null) {
                List lTmp = FactibilidadMngr.TipoConstruccion();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("TIPOBUILDERSALTA", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    /**Funcion encargada de insertar un registro en la tabla de FEASIBILITIES_HEADER
     * @param doRow es el objeto que contiene los datos a insertar
     * @param conGlobal es el objeto que establece la conexion con la base de datos
     * @return regresa in iRet
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected int insertFeasibilitiesHeader(DataObject doRow, 
                                            Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
FeasibilitiesHeaderDAO.insert((FeasibilitiesHeaderDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**Funcion encargada de construir una lista con cada uno de las fechas y montos cargados a la factibilidad
     * @param request
     * @param forma Objecto que contiene las fechas y montos que son asignados a la lista
     * @return regresa una lista construida con el orden fecha,monto,fecha...
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    private static List getDatesNMontos(HttpServletRequest request, 
                                        FactibilidadForm forma) throws SCAException {
        List lTmp = new ArrayList();
        if (Long.parseLong(forma.getNumMensualidad()) > 0) {
            for (int i = 1; i <= Long.parseLong(forma.getNumMensualidad()); 
                 i++) {
                try {
                    Date dNow = 
                        Constants.DATE_FORMAT.parse(request.getParameter("fecha" + 
                                                                         (i)));
                    lTmp.add(dNow);
                    double monto = 
                        (Math.rint(Double.parseDouble(request.getParameter("monto" + 
                                                                           Long.toString(i))) * 
                                   100) / 100);
                    lTmp.add(Double.toString(monto));
                } catch (ParseException e) {
                    throw new SCAException(e);
                }
            }
        }
        return lTmp;
    }

    /**Funcion encargada de buscar un concepto
     * @param forma es el objeto que contiene el concepto a buscar
     * @return regresa una lista con la informacion encontrada
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    List findConcept(FactibilidadForm forma, 
                     String tipoIva) throws SCAException, SQLException {
        List lTmp = null;
        List lRet = new ArrayList();
        try {
            Date dPeriod = new Date();
            //String tipoCliente = ServiciosMngr.getTipoCliente(Long.parseLong(forma.getClnId()));
            long rteId = 0;

            if ("siniva".equals(tipoIva))
                rteId = Constants.FOLIO_SIN_IVA;
            else
                rteId = Constants.FOLIO_CON_IVA;
            if (!"".equals(forma.getCodigo()))
                lTmp = 
ServiciosMngr.getConceptoCliente(Long.parseLong(forma.getCodigo()), 
                                 MovementsDAO.getRanId(Constants.UNICO), rteId, 
                                 Constants.COMERCIAL_CALENDAR_FORMAT.format(dPeriod));
            if (lTmp != null) {
                for (Iterator i = lTmp.iterator(); i.hasNext(); )
                    lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}
