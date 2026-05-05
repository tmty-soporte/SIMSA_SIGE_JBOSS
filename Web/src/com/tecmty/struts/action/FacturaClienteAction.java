package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.ClientsVO;
import com.tecmty.db.bean.HisErrorDO;
import com.tecmty.db.bean.HisInvoiceFoliosCancelledDO;
import com.tecmty.db.bean.HisInvoiceFoliosDO;
import com.tecmty.db.bean.HisInvoiceFoliosVO;
import com.tecmty.db.bean.HisInvoiceXMLDO;
import com.tecmty.db.bean.SaveXmlInvoiceDO;
import com.tecmty.db.dao.CfdiControlStatusDAO;
import com.tecmty.db.dao.CfdiLogErrorDAO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.db.dao.HisErrorDAO;
import com.tecmty.db.dao.HisInvoiceFoliosCancelledDAO;
import com.tecmty.db.dao.HisInvoiceFoliosDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.SaveXmlInvoiceDAO;
import com.tecmty.mngr.CFDI2013Mngr;
import com.tecmty.mngr.CFDICL2013Mngr;
import com.tecmty.mngr.CFDICL33Mngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturaClienteMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.struts.form.FacturaClienteForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;
import com.tecmty.util.QRCode;
import com.tecmty.util.XML;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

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
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class FacturaClienteAction extends ActionBase {
    private static Log log = LogFactory.getLog(FacturaClienteAction.class);
    private static final String CANCEL_STATUS = "CANCELACION FOLIO EN PROCESO";
    private static final String FACT_PROC = "FACTURACION EN PROCESO";


    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        Date dNow = new Timestamp(System.currentTimeMillis());
        HttpSession session = request.getSession();
        FormBase forma = (FormBase)form;
        UserSession us = (UserSession)session.getAttribute("session.user");
        FacturaClienteForm fcForma = (FacturaClienteForm)forma;
        long lNumberProcess = 0;
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
            request.setAttribute("cajaCliente", "OK"); //caja del cln invoice id 
        }
        if ("cancelarFactura".equals(forma.getAxn())) {
            if (CfdiControlStatusDAO.getStatus("", fcForma.getAuxfol(), CANCEL_STATUS).equals("")) {
                FormBase lf = (FormBase)form;
                Connection conn = null;
                FacturaClienteForm fFolios = (FacturaClienteForm)lf;
                try {
                    CfdiControlStatusDAO.insertaEstado(CANCEL_STATUS, "", 
                                                   fcForma.getAuxfol());
                conn = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(conn);
                HisInvoiceFoliosDO doRow = new HisInvoiceFoliosDO(); //a modificar
                HisInvoiceFoliosVO dofilterc = new HisInvoiceFoliosVO();
                dofilterc.setFolId(Long.parseLong(fFolios.getAuxfol()));
                List lTmp = findFolCan(dofilterc);
                HisInvoiceFoliosVO factImp = new HisInvoiceFoliosVO();
                if (lTmp != null && lTmp.size() > 0) {
                    factImp = (HisInvoiceFoliosVO)lTmp.get(0);
                    //actualizar estatus
                    doRow.setInvoiceStatus(Constants.CANCELADO);
                    update(doRow, dofilterc, conn);

                    //se hace update al nombre xml para cancelarlo
                    //busco factura a actualizar
                    HisInvoiceXMLDO doTmp1 = new HisInvoiceXMLDO();
                    doTmp1.setInvoiceId(factImp.getInvoiceId());
                    HisInvoiceXMLDO invoice = 
                        (HisInvoiceXMLDO)HisInvoiceXMLDAO.select(doTmp1, null, 
                                                                 conn).get(0);
                    String oldName = invoice.getXmlName();
                    //armo el nombre
                    HisInvoiceFoliosVO fec = new HisInvoiceFoliosVO();
                    List fecha = findFecha();
                    fec = (HisInvoiceFoliosVO)fecha.get(0);
                    String f = fec.getFecha();
                    String invoi = String.valueOf(invoice.getInvoiceId());
                    String fol = invoice.getFolio();
                    factImp = (HisInvoiceFoliosVO)lTmp.get(0);
                    String newName = session.getAttribute("REP_PREFIX_NAME") + f + "_" + invoi + "_" + fol + "_C.xml";
                    //actualizo nombre a cancelado
                    updateName(newName, invoi, conn);
                    
                    //Cancela el folio con el SAT
                    //SE COMENTA LLAMADO A TIMBRE DE CANCELACION DE FACTURA FOLIO
                    /*HashMap hmCancelaCFDI = CFDI2013Mngr.generateCancelledCFDI(factImp.getInvoiceId() , conn,"INVOICE");
                    if(((String)hmCancelaCFDI.get("CANCELADO")).equals("NO")){
                        String sMessage = "CFDIERROR Error al Cancelar el CFDI: ";
                        if( !((String)hmCancelaCFDI.get("ESTATUSUUID")).equals("") )
                            sMessage += hmCancelaCFDI.get("ESTATUSUUID");
                        else
                            sMessage += hmCancelaCFDI.get("XML");
                        throw new Exception(sMessage);
                        }*/

                    HisInvoiceFoliosCancelledDO doCan = new HisInvoiceFoliosCancelledDO();
                    doCan.setFolId( factImp.getFolId() );
                    doCan.setInvoiceId( factImp.getInvoiceId() );
                    doCan.setCancelledDatetime( dNow );
                    doCan.setCancelledUser( us.getUserId() );
                    doCan.setClnInvoiceId( factImp.getClnInvoiceId() );
                    //doCan.setXmlResponse( (String)hmCancelaCFDI.get("XML") );//se comento tambien esta linea por el timbrado de cancelacion.
                    HisInvoiceFoliosCancelledDAO.insert(doCan, conn);
                    
                    conn.commit();//Se realiza el comit inmediatamente despues de la aceptacion de cancelacion
                    
                    //genero archivo
                    List lXML=new ArrayList();
                    lXML.add(new XML(oldName));
                    generateXML(Long.parseLong(fFolios.getAuxfol()), invoice.getInvoiceId(), 1, lXML, conn,false,true,newName);

                    //DESPUES DE ACTUALIZAR VOLVER A TRAER LA PANTALLA
                    request.setAttribute("facturacompletacancelada", Constants.FACTURA_CLIENTE_COMPLETA_CANCELADA);
                }
                conn.commit();

            } catch (Exception e) {
                    log.error(e.getMessage());
                    request.setAttribute("finalizado", "Error de BD: " + e.getMessage());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error " + e.getMessage()));
                    saveErrors(request, aes);
                    request.setAttribute("error", "ERROR:" + e.getMessage());
                    try {
                        if (conn != null)
                            conn.rollback();
                        // GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA,lNumberProcess,null);
                        if (e.getMessage().indexOf("CFDIERROR") != -1) { //FIXME Validar la insercion
                            //Se guarda en bitacora de errores.
                            CfdiLogErrorDO doError = new CfdiLogErrorDO();
                            doError.setProcessInvoiceNum(lNumberProcess);
                            doError.setFolId(Long.parseLong(fFolios.getAuxfol()));
                            doError.setAccId(0L);
                            doError.setErrorDate(dNow);
                            doError.setErrorMessage(e.getMessage());
                            CfdiLogErrorDAO.insert(doError, null);
                        }

                    } catch (SQLException ex) {
                        log.error(e.getMessage());
                    }
                } finally {
                    try {
                        if (conn != null)
                            conn.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    } finally {
                        log.debug("Regreseando Status");
                        try {
                            CfdiControlStatusDAO.borrarEstado("", CANCEL_STATUS, 
                                                          fcForma.getAuxfol());
                        } catch (SQLException e) {
                            log.debug("No se pudo borrar: " + e.getMessage());
                            throw new SCAException(e);
                        }
                    }
                }
            } else {
                request.setAttribute("errorStatus", 
                                     "Esta factura esta en cancelación");
            }
            List regs = null;
            fcForma.setClnId("");
            fcForma.setFolId("");
            fcForma.setStatus("");
            fcForma.setAuxfol(null);
            fcForma.setAuxcln(null);
            request.setAttribute("cajaCliente", "OK");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }

        if ("cancelar".equals(forma.getAxn())) {
            forma.setAxn("");
            pager.setPager(null);
            pager.setPageSize(1);
            forma.reset(mapping, request);
            sRet = "success";
        }

        
        if ("findfolio".equals(forma.getAxn())) {

            List regs = find(buildFilterForFind(forma, request), null);
            if (regs != null && regs.size() > 0) {
                long fol = 0;
                //FoliosVO foliodatos = new FoliosVO();
                HisInvoiceFoliosVO foliodatos = new HisInvoiceFoliosVO();
                //foliodatos = (FoliosVO)regs.get(0);
                foliodatos = (HisInvoiceFoliosVO)regs.get(0);
                fol = foliodatos.getFolId(); //usarla para boton guardar
                fcForma.setAuxfol(Long.toString(fol));
                long clnId = 0;

                if (foliodatos.getInvoiceStatus() == null || 
                    foliodatos.getInvoiceStatus().equals("CANCELADO")) {
                    if (fcForma.getClnId() != null && 
                        fcForma.getClnId().length() != 0) {
                        clnId = Long.parseLong(fcForma.getClnId());
                        fcForma.setClnId("");
                    } else {
                        if (foliodatos.getClnInvoiceIdF() > 0)
                            clnId = foliodatos.getClnInvoiceIdF();
                        else
                            clnId = foliodatos.getClnId();
                        fcForma.setClnId("");
                    }
                } else {
                    if (foliodatos.getInvoiceStatus().equals("FACTURADO") || 
                        foliodatos.getInvoiceStatus().equals("POR IMPRIMIR"))
                        clnId = foliodatos.getClnInvoiceIdF();
                }
                fcForma.setAuxcln(Long.toString(clnId)); //usarla para el boton imprimir
                ClientsVO dofilterc = new ClientsVO();
                dofilterc.setClnId(clnId);
                List lTmp = findDatosCliente(dofilterc);
                ClientsVO clientedatos = new ClientsVO();
                if (lTmp != null && lTmp.size() > 0) {
                    clientedatos = (ClientsVO)lTmp.get(0);
                    if (clientedatos.getClnRFC() != null && 
                        !"".equals(clientedatos.getClnRFC())) {
                        request.setAttribute("datoscliente", clientedatos);
                    } else {
                        request.setAttribute("rfcVacio2", Constants.SINRFC2);
                        request.setAttribute("datoscliente", clientedatos);
                    }
                } else {
                    request.setAttribute("clienteInexistente", 
                                         Constants.FACTURA_CLIENTE_INEXISTENTE);
                }
                //Validar que no este facturado
                if (foliodatos.getInvoiceStatus() != null) {
                    //log.debug("invoiceStatus");
                    if (foliodatos.getInvoiceStatus().equals("FACTURADO")) {
                        request.setAttribute("habilitar", "FALSE"); //bimprimir
                        request.setAttribute("habilitarC", "OK"); //bton cacelar fact
                        request.setAttribute("clienteyaFact", Constants.CLIENTE_YA_FACTURADO);
                        request.setAttribute("cajaCliente", "FALSE"); //caja del cln invoice id
                    } else {
                        if (foliodatos.getInvoiceStatus().equals("POR IMPRIMIR")) {
                            request.setAttribute("habilitar", "OK"); //bimprimir
                            request.setAttribute("habilitarC", "FALSE"); //bton cacelar fact
                            request.setAttribute("cajaCliente", "FALSE"); //caja del cln invoice id
                        } else {
                            request.setAttribute("habilitar", "OK"); //bimprimir
                            request.setAttribute("habilitarC", "FALSE"); //bton cacelar fact
                            request.setAttribute("cajaCliente", "OK"); //caja del cln invoice id
                        }
                    }
                } else {
                    request.setAttribute("habilitar", "OK"); //bimprimir
                    request.setAttribute("habilitarC", "FALSE"); //bton cacelar fact
                    request.setAttribute("cajaCliente", "OK"); //caja del cln invoice id
                    fcForma.setClnId("");
                }
            }
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        
        if ("verificaStatusFolio".equals(forma.getAxn())) { //este axn es parecido al de busqueda
            if (CfdiControlStatusDAO.getStatus("", fcForma.getAuxfol(), FACT_PROC).equals("")) {

                try {
                    CfdiControlStatusDAO.insertaEstado(FACT_PROC, "", 
                                                   fcForma.getAuxfol());
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            HisInvoiceFoliosVO voFilter = new HisInvoiceFoliosVO();
            //log.debug("foliAux->"+fcForma.getAuxfol());
            voFilter.setFolId(Long.parseLong(fcForma.getAuxfol()));
            List regs = find(voFilter, null);
            if (regs != null && regs.size() > 0) {
                HisInvoiceFoliosVO foliodatos = new HisInvoiceFoliosVO();
                foliodatos = (HisInvoiceFoliosVO)regs.get(0);
                ClientsVO dofilterc = new ClientsVO();
                dofilterc.setClnId(Long.parseLong(fcForma.getAuxcln()));
                List lTmp = findDatosCliente(dofilterc);
                ClientsVO clientedatos = new ClientsVO();
                if (lTmp != null && lTmp.size() > 0) {
                    clientedatos = (ClientsVO)lTmp.get(0);
                    request.setAttribute("datoscliente", clientedatos);
                } else {
                    request.setAttribute("clienteInexistente", Constants.FACTURA_CLIENTE_INEXISTENTE);
                }

                if (foliodatos.getInvoiceStatus() != null) {
                    //log.debug("invoiceStatus");
                    if (foliodatos.getInvoiceStatus().equals("FACTURADO")) {
                        //request.setAttribute("clienteInexistente","El folio se encuentra en estatus "+foliodatos.getInvoiceStatus());
                        request.setAttribute("habilitar", "FALSE"); //bimprimir
                        request.setAttribute("habilitarC", "OK"); //bton cacelar fact
                            request.setAttribute("cajaCliente", "FALSE"); //caja del cln invoice id
                            request.setAttribute("clienteyaFact", Constants.CLIENTE_YA_FACTURADO);
                        } else {
                        if (foliodatos.getInvoiceStatus().equals("POR IMPRIMIR")) {
                            request.setAttribute("llamaImprimir", "OK");
                            request.setAttribute("habilitar", "OK"); //bimprimir
                            request.setAttribute("habilitarC", "FALSE"); //bton cacelar fact
                            request.setAttribute("cajaCliente", "FALSE"); //caja del cln invoice id
                        } else {
                            request.setAttribute("llamaImprimir", "OK");
                            request.setAttribute("habilitar", "OK"); //bimprimir
                            request.setAttribute("habilitarC", "FALSE"); //bton cacelar fact
                            request.setAttribute("cajaCliente", "OK"); //caja del cln invoice id
                            }
                        }
                } else {
                    request.setAttribute("llamaImprimir", "OK");
                    request.setAttribute("habilitar", "OK"); //bimprimir
                    request.setAttribute("habilitarC", "FALSE"); //bton cacelar fact
                    request.setAttribute("cajaCliente", "OK"); //caja del cln invoice id
                    fcForma.setClnId("");
                    }
                }
                //HACER LOGICA DE IMPRESION                
                imprimeFactura(form, request);
                
                log.debug("Regreseando Status");
                try {
                    CfdiControlStatusDAO.borrarEstado("", FACT_PROC, 
                                                  fcForma.getAuxfol());
                } catch (SQLException e) {
                    log.debug("No se pudo borrar: " + e.getMessage());
                    throw new SCAException(e);
                }
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "success";
            } else {
                List regs = null;
                fcForma.setClnId("");
                fcForma.setFolId("");
                fcForma.setStatus("");
                fcForma.setAuxfol(null);
                fcForma.setAuxcln(null);
                request.setAttribute("cajaCliente", "OK");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "success";
                request.setAttribute("errorStatus", 
                                     "Esta factura se encuenta en facturación");
            }
        }
        return sRet;
    }


    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) {
        String sRet = "success";
        ActionForward afRet = null;
        FormBase lf = (FormBase)form;
        FacturaClienteForm fFolios = (FacturaClienteForm)lf;
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());
        Connection con = null;
        HttpSession session = request.getSession();
        try {
            
        con = 
        DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            String sTmp = HisInvoiceFoliosDAO.printFact(Long.parseLong(fFolios.getAuxfol()), 
                                                              Long.parseLong(fFolios.getAuxcln()), 
                                                              user, con);
            if ("doForward.imprimirFactura".equals(lf.getAxn())) {
                //DESPUES DE ACTUALIZAR VOLVER A TRAER LA PANTALLA
                request.setAttribute("facturacompleta", Constants.FACTURA_CLIENTE_COMPLETA);
                long rdtId = Long.parseLong(sTmp);
                String sRep = "REP37_FACTURA_CLIENTE.rdf";
                if( HisInvoiceFoliosDAO.isCFDI(fFolios.getAuxfol()) ){
                    sRep = "REP37_FACTURA_CLIENTE_CFDI_33.rdf";
                    HashMap hmTmp = FacturacionMngr.getInvoiceCln( fFolios.getAuxfol(), fFolios.getAuxcln() );
                  //REPLACE CBB
                    String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cliente/";
                    QRCode.createCBBCliente((String)hmTmp.get("INVOICE_ID"), fFolios.getAuxfol(), (String)hmTmp.get("PERIODO"), sPathCBB, Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    //FacturacionMngr.createCBBCliente((String)hmTmp.get("INVOICE_ID"), fFolios.getAuxfol(), (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                }
                ReportCaller rc = new ReportCaller(sRep, "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }
        }
        catch (Exception e) {
            log.error(e.getMessage());
                    request.setAttribute("finalizado", "Error de BD: " + e.getMessage());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error " + e.getMessage()));
                    saveErrors(request, aes);
                   try {
                        
                        //Inserta el error en la tabla historia<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                        HisErrorDO doError = new HisErrorDO();
                        doError.setErrorTxt(e.getMessage());
                        doError.setFechaOperacion(dNow);
                        doError.setOperacion(Constants.GENERACION_DE_CARGOS_DE_FACTURACION);
                        doError.setDescripcionOperacion("Accion de generar la facturacion");
                        HisErrorDAO.insert(doError, null);
                        if (con != null)
                            con.rollback();
                        
                    } catch (SQLException ex) {
                        log.error(e.getMessage());
                    }
                } finally {
                    try {
                        if (con != null)
                            con.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    }
                }
        sRet = "success";
        return afRet;
    }

    private void imprimeFactura(ActionForm form, 
                                   HttpServletRequest request) throws IOException, 
                                                       SCAException, 
                                                       ServletException { 
        
        
        FormBase lf = (FormBase)form;
        HttpSession ses = request.getSession();
        FacturaClienteForm fFolios = (FacturaClienteForm)lf;
        Connection con = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        HashMap hmCFDI = new HashMap();
        long lNumberProcess = 0;
        try {
            //List lTmp = new ArrayList();
            HisInvoiceFoliosDO doRow = new HisInvoiceFoliosDO(); //a modificar
            //HisInvoiceFoliosDO doFilter=new HisInvoiceFoliosDO();//para encontrar y modificar
            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);


            HisInvoiceFoliosVO dofilterc = new HisInvoiceFoliosVO();
            dofilterc.setFolId(Long.parseLong(fFolios.getAuxfol()));
            List lTmp = find(dofilterc, null);
            HisInvoiceFoliosVO factImp = new HisInvoiceFoliosVO();
            if (lTmp != null && lTmp.size() > 0) {
                factImp = (HisInvoiceFoliosVO)lTmp.get(0);
                request.setAttribute("datosfolios", factImp);
                if (factImp.getInvoiceStatus() == null || 
                    factImp.getInvoiceStatus().equals(Constants.CANCELADO)) {
                    /*
                    long foliosDisponiblesSAT = GeneracionFacturacionMngr.getFoliosDisponibles("folio", null);
                    if (foliosDisponiblesSAT < 1)
                        throw new SQLException("FOLIOS VALIDADOS POR EL SAT INSUFICIENTES " + 
                                               " FOLIOS DISPONIBLES: " + 
                                               foliosDisponiblesSAT);
                    */
                    long invoiceId = GeneracionFacturacionMngr.getInvoiceSeq();
                    //log.debug("invoiceId->"+invoiceId+"<-");
                    doRow.setFolId(Long.parseLong(fFolios.getAuxfol()));
                    doRow.setClnInvoiceId(Long.parseLong(fFolios.getAuxcln()));
                    Date userNow = new Timestamp(System.currentTimeMillis());
                    doRow.setInvoiceDateTime(userNow);
                    doRow.setInvoiceStatus(Constants.POR_IMPRIMIR);
                    doRow.setInvoiceId(invoiceId);
                    //actualizar  folios
                    insert(doRow, con);

                    //Aqui se insertan los datos en his_invoice_x_xml, generacion comprobante fiscal digital
                    lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(con);
                    /*
                    GeneracionFacturaClienteMngr.generateComprobanteFiscalDigitalC(invoiceId, 
                                                                                   Long.parseLong(fFolios.getAuxfol()), 
                                                                                   lNumberProcess, 
                                                                                   userNow,
                                                                                   con);
                    */
                    hmCFDI = CFDICL33Mngr.generateCFDIC(invoiceId, Long.parseLong(fFolios.getAuxfol()), lNumberProcess, userNow,con);
                    long timbradosInv = ((Long)hmCFDI.get("timbrados")).longValue();
                    if(timbradosInv < 1){ //Significa que no se timbro el XML
                        String sError = (String)hmCFDI.get("error");
                        throw new SQLException("Imposible realizar el timbrado CFDI: " + sError);
                    }
                    GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_PROCESADA, 
                                                               lNumberProcess, 
                                                               con);
                    con.commit(); //Se realiza commit inmediatamente despues de la aceptacion de timbrado
                    //con.rollback();
                    
                    //INICIA CREACION DE XML
                    List lXML = new ArrayList();
                    lXML.add(new XML((String)hmCFDI.get("XMLName"), (String)hmCFDI.get("XML")));
                    generateXML(Long.parseLong(fFolios.getAuxfol()), invoiceId, 0, lXML, con,false,false,"");
                    ses.setAttribute("lXML",lXML);
                    //TERMINA CREACION DE XML
                    
                     con.commit();
                } else {
                    if (factImp.getInvoiceStatus().equals(Constants.POR_IMPRIMIR)) {
                        //INICIA CREACION DE XML
                        List lXML = new ArrayList();
                        if(ses.getAttribute("lXML")!=null)
                            lXML=(List)ses.getAttribute("lXML");
                        else
                            lXML = HisInvoiceXMLDAO.getNameAndContentXMLByInvoiceFolio(fFolios.getAuxfol());
                        generateXML(Long.parseLong(fFolios.getAuxfol()), factImp.getInvoiceId(), 0, lXML, con,false,false,"");
                        //TERMINA CREACION DE XML                  
                    }
                }
            }
        } catch (Exception e) {
            request.removeAttribute("llamaImprimir");
            log.error(e.getMessage());
            request.setAttribute("finalizado", "Error de BD: " + e.getMessage());
            ActionErrors aes = getErrors(request);
            aes.add("errorBD", new ActionMessage("BD.error " + e.getMessage()));
            saveErrors(request, aes);
           
            request.setAttribute("error", "ERROR:" + e.getMessage());
            
            try {
                if (con != null)
                    con.rollback();
                    
                //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                doDel.setXmlId((String)hmCFDI.get("xmlID"));
                doDel.setInsysId(((Long)hmCFDI.get("InsysID")).longValue());
                SaveXmlInvoiceDAO.delete(doDel, con);
                con.commit();
                
                //Si el HashMap de CFDI no es nulo y contiene un error, se guarda en la tabla log
                if(!hmCFDI.isEmpty() && hmCFDI.get("error") != null && !((String)hmCFDI.get("error")).equals("") ){
                    //Se inserta el error de timbrado
                    CfdiLogErrorDO doError = new CfdiLogErrorDO();
                    doError.setProcessInvoiceNum(lNumberProcess);
                    doError.setFolId(Long.parseLong(fFolios.getAuxfol()));
                    doError.setAccId(0L);
                    doError.setErrorDate(dNow);
                    doError.setErrorMessage((String)hmCFDI.get("error"));
                    CfdiLogErrorDAO.insert(doError, null);
                }
                //Guarda el Error en HIS_ERROR
                GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, "FACTURACION CLIENTE", "Accion de generar la facturacion de cliente", null);
                
                GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA, 
                                                           lNumberProcess, 
                                                           null);
            } catch (SQLException ex) {
                log.error(e.getMessage());
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
           
    }

    private void generateXML(long folId, long invoiceId, long band, 
                             List lXML, Connection con, boolean flagDataBase,
                             boolean esCancelacion, String newName) throws SQLException, 
                                                                 SCAException,
                                                                 IOException {
        Calendar cal = Calendar.getInstance();
        long lMes = cal.get(Calendar.MONTH) + 1;
        long lAno = cal.get(Calendar.YEAR);
        String sMes = Long.toString(lMes);
        if (sMes.length() == 1)
            sMes = "0" + sMes;
        String directoryPathXML = 
            GeneracionFacturacionMngr.getDirectoryPathXmlCliente();
        String sAnio = Long.toString(lAno) + "/";
        directoryPathXML += sAnio + sMes;
        if(flagDataBase){
            //1.- creamos la carpeta fisica de ubicacion de los xml
            boolean bRet = 
                GeneracionFacturacionMngr.generateFolder(directoryPathXML, con);
            if (bRet) {
                //2.- creamos el objeto del tipo directorio
                String sDirectory = 
                    GeneracionFacturacionMngr.generateObjectDirectoryCliente(lAno, 
                                                                             sMes, 
                                                                             directoryPathXML, 
                                                                             con);
                //3.- generamos el archivo XML fisico
                if (band == 0) //para generar cancelados o no
                    GeneracionFacturacionMngr.generateInvoiceXml(0, 0, folId, 
                                                                 invoiceId, 0, 0, 
                                                                 "", sDirectory, 
                                                                 con);
                else {
                    directoryPathXML += "/";
                    GeneracionFacturacionMngr.generateInvoiceXmlC(0, 0, folId, 
                                                                  invoiceId, 0, 0, 
                                                                  "", sDirectory, 
                                                                  con);
                    //boolean bRet1 = GeneracionFacturacionMngr.deleteXMLC(directoryPathXML, name, con);
                    GeneracionFacturacionMngr.deleteXMLC(directoryPathXML, null, con);
                }
            } else
                throw new SQLException("ERROR AL GENERAR CARPETA FISICA DE UBICACION DE XML");
        } else {
            if(esCancelacion){
                for(Iterator i=lXML.iterator();i.hasNext();){
                    XML obTmp=(XML)i.next();
                    obTmp.Renombrar(directoryPathXML,newName);
                }
            }
            for(Iterator i=lXML.iterator();i.hasNext();){
                XML obTmp=(XML)i.next();
                obTmp.crearXML(directoryPathXML);//TASK SOLO PAEA SABER DOND ESTA
            }
        }
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = HisInvoiceFoliosDAO.insert((HisInvoiceFoliosDO)doRow, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }


    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Es la funcion encargada de Actualizar un registro en la base de datos
     * @param doRow Es el objeto que contiene la informacion que se va a actualizar
     * @param doFilter Es el objeto que contiene el filtrado que se va a realizar
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException Si algun dato viene incorrecto, se manda una excepción
     */
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
HisInvoiceFoliosDAO.update((HisInvoiceFoliosDO)doRow, (HisInvoiceFoliosDO)doFilter, 
                           conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    protected int updateName(String name, String invoice, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = HisInvoiceFoliosDAO.updateN(name, invoice, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    /**Es la función que se encarga de buscar un lote deseado
     * @param doFilter Es el objeto que contiene el filtrado que se va a realizar
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = GeneracionFacturaClienteMngr.getFC(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;

    }

    protected List findDatosCliente(DataObject doFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = ClientsDAO.getCD(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected List findFolCan(DataObject doFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = GeneracionFacturaClienteMngr.getFFC(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;

    }

    protected List findFecha() throws SCAException {
        List lRet = null;
        try {
            lRet = GeneracionFacturaClienteMngr.getFecha();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;

    }

    /**Es la funcion que se encarga de construir un registro para insertar
     * @param form Es el objeto mediante el cual se toman los datos que se van a insertar
     * @param request
     * @return regresa un objeto del tipo DataObject que contiene los datos que se van a insertar
     */
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {

        return null;
    }

    /**Es la funcion que se encarga de construir un registro con los datos que se van a actualizar
     * @param form Es el objeto que contiene los datos que se van a tomar para su actualizacion
     * @param request
     * @return regresa un objeto del tipo DataObject con el registro que se va a actualizar
     */
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Es la funcion que se encarga de construir un registro con los datos que se van a actualizar
     * @param form Es el objeto que contiene los datos que se van a tomar para su actualizacion
     * @param request
     * @return regresa un objeto del tipo DataObject con el registro que se va a actualizar
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        FacturaClienteForm forma = (FacturaClienteForm)form;
        HisInvoiceFoliosVO doRow = new HisInvoiceFoliosVO();

        String sTmp = null;

        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        /*if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 &&
            !sTmp.equals("-1"))
            doRow.setInvoiceStatus(sTmp);*/
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Es la funcion encargada de realizar un filtrado para la actualizacion de un lote
     * @param form Es el objeto que contiene el dato que se va a filtrar
     * @param request
     * @return regresa un objeto del tipo DataObject que contiene el filtrado que se va a realizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }


    /**Es la funcion necesaria para mostrar la informacion de los combos
     * @param sesion La informacion de los combos siempre es mostrada cuando esta en session
     * @param request
     * @param form 
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        //try {
        if (sesion.getAttribute("facturaCliente.Status") == null)
            sesion.setAttribute("facturaCliente.Status", 
                                (Object)Constants.getClienteFactStatus());
        // } catch (SQLException e) {
        //    log.error("Error al obtener los combos", e);
        // }
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}
