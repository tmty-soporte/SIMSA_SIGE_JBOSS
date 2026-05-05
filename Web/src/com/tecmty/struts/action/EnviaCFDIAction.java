package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceXMLVO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.HisInvoiceFoliosDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.MailSenderMngr;
import com.tecmty.struts.form.EnviaCFDIForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ForwardParameters;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Correo;
import com.tecmty.util.Pager;
import com.tecmty.util.StringUtil;

import java.io.File;
import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Collections;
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


public class EnviaCFDIAction extends ActionBase {

    private static Log log = LogFactory.getLog(EnviaCFDIAction.class);
    private static String correoDe = "";
    private static String asunto = "";
    private static String cuerpo = "";
    private static String password = "";
    private static String nombreCompleto="";
    private static String host = "";
    private static String port = "";

    public EnviaCFDIAction() {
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

   
    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }

        //AQUI VA EL CODIGO PARA EL CORREO
        FormBase forma = (FormBase)form;
        EnviaCFDIForm ssForm = (EnviaCFDIForm)form;
        if ("buscar".equals(forma.getAxn())) {
            try {
                ssForm.setError("");
                HisInvoiceXMLVO voInfoCFDI = HisInvoiceXMLDAO.getInfoCFDI(ssForm.getSerie(), ssForm.getFolio(), null);
                if(voInfoCFDI != null){
                    List lInfoCFDI = new ArrayList();
                    lInfoCFDI.add( voInfoCFDI );
                    if(voInfoCFDI.getEmail() == null || voInfoCFDI.getEmail().equals(""))
                        ssForm.setError("Correo Electronico no capturado");
                    request.setAttribute("infoCFDI", lInfoCFDI);
                    request.setAttribute("foundSerieMail", 1);
                    //sesion.setAttribute("type",voInfoCFDI.getDocumentType());
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                request.setAttribute("Alert","Error al buscar el PDF");
            }
        }
        if ("enviaCorreo".equals(forma.getAxn())) {
            try {
                HisInvoiceXMLVO voInfoCFDI = HisInvoiceXMLDAO.getInfoCFDI(ssForm.getSerie(), ssForm.getFolio(), null);
                if(voInfoCFDI != null){
                    List lInfoCFDI = new ArrayList();
                    lInfoCFDI.add( voInfoCFDI );
                    if(voInfoCFDI.getEmail().equals("")){
                        ssForm.setError("Correo Electronico no capturado");
                    }else{
                        String dir = "";
                        String cccPeriod = "";
                        String subsistema = "";
                        String pdfName="";
                        String sector = "";
                        String[] lTmp = voInfoCFDI.getDatetimeEmission().split("-");
                        cccPeriod = lTmp[0] + lTmp[1];
                        if(voInfoCFDI.getTipoDocFiscal().equals("FACTURA_CUENTA")){
                                
                            List subSec;
                            try {
                                
                                subSec = HisInvoiceXMLDAO.getSubSec(String.valueOf(voInfoCFDI.getAcc()));
                                cccPeriod = getCccPeriodCuenta(voInfoCFDI.getInvoiceId());
                                HashMap valueRaw= (HashMap)subSec.iterator().next();
                                subsistema=valueRaw.get("SUBSISTEMA").toString();
                                sector=valueRaw.get("SECTOR").toString();
                                subsistema=subsistema.substring(0,subsistema.length()-2);
                                sector=sector.substring(0,sector.length()-2);
                                dir=getPathFacturaCuenta(cccPeriod, sector, subsistema);
                                pdfName = dir +"/"+ cccPeriod + "_" + StringUtil.lPad("000000",Long.toString(voInfoCFDI.getAcc()))+".pdf";
                            } catch (SQLException e) {
                                log.error("ERRORR:  en "+voInfoCFDI.getTipoDocFiscal(),e);
                                request.setAttribute("Alert","Error en "+voInfoCFDI.getTipoDocFiscal());
                            }
                        }
                        if(voInfoCFDI.getTipoDocFiscal().equals("FACTURA_CLIENTE")){
                            try {
                                dir=getPathFacturaCliente(cccPeriod);
                                pdfName = "/tmp/FAC_CLN_" + voInfoCFDI.getInvoiceId()+".pdf";//FIXME InvoiceId
                            } catch (SQLException e) {
                             log.error("ERRORR:  en "+voInfoCFDI.getTipoDocFiscal(),e);
                             request.setAttribute("Alert","Error en "+voInfoCFDI.getTipoDocFiscal());
                            }
                        }
                        if(voInfoCFDI.getTipoDocFiscal().equals("NOTA_CREDITO_CUENTA")){
                            try{
                                dir=getPathCNCuenta(cccPeriod);
                                pdfName = "/tmp/CN_ACC_"+voInfoCFDI.getCnoteId()+".pdf";//FIXME IN PERIODO
                            } catch (SQLException e) {
                             log.error("ERRORR:  en "+voInfoCFDI.getTipoDocFiscal(),e);
                             request.setAttribute("Alert","Error en "+voInfoCFDI.getTipoDocFiscal());
                            }
                        }
                         if(voInfoCFDI.getTipoDocFiscal().equals("NOTA_CREDITO_CLIENTE")){
                             try{
                                 dir=getPathCNCliente(cccPeriod);
                                 pdfName = "/tmp/CN_CLN_"+voInfoCFDI.getCnoteId()+".pdf";
                             } catch (SQLException e) {
                              log.error("ERRORR:  en "+voInfoCFDI.getTipoDocFiscal(),e);
                              request.setAttribute("Alert","Error en "+voInfoCFDI.getTipoDocFiscal());
                             }
                         }   
                            //GENERACION DEL PDF
                            //TERMINA GENERACION DEL PDF
                        log.debug("Se analiza el archivo "+pdfName);
                        if(existeArchivo(pdfName)){
                             sRet = "";
                             ArrayList archivos = null;
                             MailSenderMngr enviar=new MailSenderMngr();
                             ArrayList correos=new ArrayList();
                             try{
                                nombreCompleto = voInfoCFDI.getNombre();
                                crearMensaje();
                                archivos = new ArrayList();
                                //TASK adjunta PDF
                                archivos.add(pdfName+"1");
                                archivos.add(dir+"/"+voInfoCFDI.getXmlName()+"1");
                                //CREAR CUERPO
                                correos.add(new Correo(String.valueOf(voInfoCFDI.getCnoteId()==0L?voInfoCFDI.getInvoiceId():voInfoCFDI.getCnoteId()) ,fetchCorreo(voInfoCFDI.getEmail()) ,asunto,crearCuerpo(new Date(),voInfoCFDI.getNombre()),archivos));
                                host = host.replaceAll("[\r|\n]","");
                                Correo remitente=new Correo(correoDe,password,host,port,"TLS",Integer.parseInt(getMaxEmail()));
                                enviar = new MailSenderMngr(correos, correos.size(),remitente,sumaTotal());
                                if(enviar.puedoEnviar()){
                                    int codigo = enviar.Enviar();
                                    switch(codigo){
                                        case 0:{
                                            sRet = "Correo Enviado Exitosamente";
                                            break;
                                        }
                                        case 1:{
                                            sRet = "Error, se ha llegado al limite de envios en una hora y no se han enviado todos los correos. Favor de intentarlo más tarde";
                                            break;
                                        }
                                        case 2:{
                                            sRet = "Error al enviar los correos, favor de mandarlos manualmente";
                                            break;
                                        }
                                        case 3:{
                                            sRet = "Error, limite de envios alcanzados";
                                            break;
                                        }
                                    }
                                }
                             }catch(Exception e){
                                log.error(e.getMessage());
                                request.setAttribute("Alert",sRet);
                            }
                        }else{
                            request.setAttribute("Alert","Error no existe el pdf");
                        }
                    }
                    request.setAttribute("infoCFDI", lInfoCFDI);
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                request.setAttribute("Alert",sRet);
            }
        }
        if(sRet.startsWith("Error")||sRet.startsWith("Correo"))
            request.setAttribute("Alert",sRet);
        return "success";
    }
    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) {
        ActionForward afRet = null;
        Connection con = null;
        UserSession user = getUser(request);
        HttpSession sesion = request.getSession();
        EnviaCFDIForm ssForm = (EnviaCFDIForm)form;
        if(ssForm.getAxn().equals("doForward.doPDF") ){
            try{
                HisInvoiceXMLVO voInfoCFDI = HisInvoiceXMLDAO.getInfoCFDI(ssForm.getSerie(), ssForm.getFolio(), null);
                String pdfName = "";
                String sReport = "";
                String cccPeriod="";
                String[] lTmp = voInfoCFDI.getDatetimeEmission().split("-");
                cccPeriod = lTmp[0] + lTmp[1];
                long rdtId = 0L;
                if(voInfoCFDI.getTipoDocFiscal().equals("FACTURA_CLIENTE")){
                    String sTmp = HisInvoiceFoliosDAO.printFact(voInfoCFDI.getFolId(), 
                                                                      voInfoCFDI.getInvoiceId(), 
                                                                      user, con);
                    rdtId = Long.parseLong(sTmp);
                        sReport = "REP37_FACTURA_CLIENTE_CFDI_33.rdf";
                        HashMap hmTmp = FacturacionMngr.getInvoiceCln( String.valueOf(voInfoCFDI.getFolId()), String.valueOf(voInfoCFDI.getClnInvoiceId()) );
                        FacturacionMngr.createCBBCliente((String)hmTmp.get("INVOICE_ID"), String.valueOf(voInfoCFDI.getFolId()), (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                        
                    pdfName = "/tmp/FAC_CLN_" + voInfoCFDI.getInvoiceId();
                }
                else if(voInfoCFDI.getTipoDocFiscal().equals("FACTURA_CUENTA")){
                    List subSec = HisInvoiceXMLDAO.getSubSec(String.valueOf(voInfoCFDI.getAcc()));
                    cccPeriod = getCccPeriodCuenta(voInfoCFDI.getInvoiceId());
                    HashMap valueRaw = (HashMap)subSec.iterator().next();
                    String subsistema = valueRaw.get("SUBSISTEMA").toString();
                    String sector=valueRaw.get("SECTOR").toString();
                    subsistema = subsistema.substring(0,subsistema.length()-2);
                    sector = sector.substring(0,sector.length()-2);
                    String dir = getPathFacturaCuenta(cccPeriod, sector, subsistema)+"/";
                    String sTmp = 
                        GeneracionFacturacionMngr.emisionDuplicado(String.valueOf(voInfoCFDI.getAcc()), 
                                                                   cccPeriod, 
                                                                   user, con);
                    rdtId = 
                        Long.parseLong(sTmp);
                        FacturacionMngr.createCBB(String.valueOf(voInfoCFDI.getAcc()),subsistema, sector, cccPeriod, Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                        sReport = "REP04_FACTURA_CFDI_33.rdf";
                        pdfName = dir+cccPeriod+"_"+StringUtil.lPad("000000",Long.toString(voInfoCFDI.getAcc()));
                }else if(voInfoCFDI.getTipoDocFiscal().equals("NOTA_CREDITO_CUENTA")){
                    String sTmp = DiscountsMngr.printAccDescuento(Long.toString(voInfoCFDI.getCnoteId()), user, con);
                    sReport = "REP40_NOTACREDITO_CUENTA_CFDI_33.rdf";
                    HashMap hmTmp = FacturacionMngr.getCNotePeriod(Long.toString(voInfoCFDI.getCnoteId()));
                    rdtId = Long.parseLong(sTmp);
                    FacturacionMngr.createCBBCNote(Long.toString(voInfoCFDI.getCnoteId()), (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    pdfName="/tmp/CN_ACC_"+voInfoCFDI.getCnoteId();
                }else if(voInfoCFDI.getTipoDocFiscal().equals("NOTA_CREDITO_CLIENTE")){
                    String sTmp = DiscountsMngr.printAccDescuento(Long.toString(voInfoCFDI.getCnoteId()), user, con);
                    sReport = "REP41_NOTACREDITO_FOLIO_CFDI_33.rdf";
                    HashMap hmTmp = FacturacionMngr.getCNotePeriod(Long.toString(voInfoCFDI.getCnoteId()));
                    rdtId = Long.parseLong(sTmp);
                    FacturacionMngr.createCBBCNote(Long.toString(voInfoCFDI.getCnoteId()), (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    pdfName="/tmp/CN_CLN_"+voInfoCFDI.getCnoteId();
                }
                ReportCaller rc = new ReportCaller(sReport, "FILE", pdfName+".pdf", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }catch(Exception e){
                log.error(e.getMessage());
                request.setAttribute("Alert","Error al generar el PDF");
                ForwardParameters fwd;
                try {
                    fwd = new ForwardParameters(getForwardParameter());
                    afRet = fwd.forward((String)sesion.getAttribute("DBUSR_REPORTS"), true, false);
                } catch (SQLException f) {
                    log.error("ERROR AL REDIRECCIONAR",e);
                }
            }
        }
        return afRet;
    }
    
    private static ActionForward getForwardParameter() throws SQLException{
        ActionForward af = new ActionForward();
        af.setName("success");
        af.setPath("/enviaCFDI.do");
        af.setRedirect(Constants.FP_REDIRECT);
        //af.setContextRelative(true);
        return af;
    }
    
    private static final String GET_SERVICE_REPORTS_PATH =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    
    private static String getServiceReportsPath(Connection con)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(Constants.SERVICE_REPORTS_PATH);
        for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }
    
    /**
     * Calcula la cantidad de correos pendientes por enviar  enviados en una hora
     * @return la cantidad de correos con status Pendiente y Enviados en un lapso de una hora
     * @throws SQLException  [description]
     */
    private static int sumaTotal() throws SQLException {
        List lTmp = HisInvoiceXMLDAO.getCorreosPorEnviar();
        HashMap valueRaw = (HashMap)lTmp.iterator().next();
        return (int)Double.parseDouble(valueRaw.get("TOTAL").toString());
    }
    
    private static String crearCuerpo(Date dNow,String nombre) throws SQLException{
        String cuerpo = getCuerpo();
        cuerpo = cuerpo.replaceAll((String)Constants.SECUENCIA_FECHA, Constants.DATE_FORMAT.format(dNow));
        cuerpo = cuerpo.replaceAll((String)Constants.SECUENCIA_NOMBRE, nombre);
        cuerpo=cuerpo.replaceAll(" ","_");
        return cuerpo;
    }
    
    private static void crearMensaje() {
        Date dNow = new Date();
        try {
            correoDe = getCorreo();
            asunto = getAsunto();
            password = getPass();
            host = getHost();
            port = getPort();
        } catch (SQLException e) {
            log.error("Error al hacer la consulta", e);
        }
    }
    
    /**
     * Obtiene el numeor maximo de correos por enviar
     * @return el máximo de correos por enviar
     * @throws SQLException  [description]
     */
    private static String getMaxEmail() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("SEND_MAX_MAIL").iterator(); 
             i.hasNext(); )
            sRet = (String)((HashMap)i.next()).get("VALUE");
        return sRet;
    }
    
    /**
     * Obtiene el cuerpo del mensaje de la Base de Datos.
     * @return Cuerpo del mensaje
     * @throws SQLException
     */
    private static String getCuerpo() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_BODY").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el puerto del servidor para enviar el mensaje de la Base de Datos.
     * @return Puerto
     * @throws SQLException
     */
    private static String getPort() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_PORT_OUT").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el host de la cuenta de correo que envia los mensaje de la Base de Datos.
     * @return Host
     * @throws SQLException
     */
    private static String getHost() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_SERVER").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el asunto del correo de la Base de Datos.
     * @return Asunto
     * @throws SQLException
     */
    private static String getAsunto() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_SUBJECT").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el correo el cual envia os mensajes de la Base de Datos.
     * @return Correo
     * @throws SQLException
     */
    private static String getCorreo() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_ACCOUNT").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene la contraseña del correo el cual envia los mensajes de la Base de Datos.
     * @return Contraseña
     * @throws SQLException
     */
    private static String getPass() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_PASSWORD").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    
    private String getPathFacturaCuenta(String cccPeriod,String sector,String subsistema) throws SQLException {
        String sAnio = cccPeriod.substring(0, 4) + "/";
        String sMes = cccPeriod.substring(4, 6) + "/";
        return GeneracionFacturacionMngr.getDirectoryPathXml() + sAnio + sMes + subsistema + "/" + sector;
    }
    private String getPathFacturaCliente(String cccPeriod) throws SQLException {
        String sAnio = cccPeriod.substring(0, 4) + "/";
        String sMes = cccPeriod.substring(4, 6);
        return GeneracionFacturacionMngr.getDirectoryPathXmlCliente() + sAnio + sMes;
    }
    private String getPathCNCliente(String cccPeriod) throws SQLException {
        String sAnio = cccPeriod.substring(0, 4) + "/";
        String sMes = cccPeriod.substring(4, 6);
        return GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteFolio() + sAnio + sMes;
    }
    private String getPathCNCuenta(String cccPeriod) throws SQLException {
        String sAnio = cccPeriod.substring(0, 4) + "/";
        String sMes = cccPeriod.substring(4, 6);
        return GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteAccount() + sAnio + sMes;
    }

    private String getCccPeriodCuenta(long l) throws SQLException {
        List cccPeriod = HisInvoiceDAO.getPeriod(String.valueOf(l));
        HashMap hmTmp=(HashMap)cccPeriod.iterator().next();
        return hmTmp.get("CCC_PERIOD").toString();
    }

    private boolean existeArchivo(String fileName) {
        File archivo = new File(fileName);
        boolean xd=archivo.exists();
        return xd;
    }

    private ArrayList fetchCorreo(String cadena) {
        ArrayList lTmp=new ArrayList();
        String[] aTmp;
        cadena=cadena.replaceAll(" ","");
        aTmp=cadena.split(",");
        for(int i=0; i<aTmp.length; i++)
            lTmp.add(aTmp[i]);
        return lTmp;
    }
}
