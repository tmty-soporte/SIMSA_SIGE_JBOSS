package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ReImpresionCreditNoteForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;
import com.tecmty.util.QRCode;
import com.tecmty.util.XML;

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


public class ReImpresionCreditNoteAction extends ActionBase {

    public ReImpresionCreditNoteAction() {
    }

    private static Log log = LogFactory.getLog(ReImpresionAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                    HttpServletRequest request, HttpServletResponse response, 
                    Pager pager) throws IOException, ServletException, 
                                        SCAException {
        FormBase lf = (FormBase)form;
        ReImpresionCreditNoteForm fReimpresionCreditForm = (ReImpresionCreditNoteForm)lf;
        List regs = null;
        String sRet = "success";
        HttpSession sesion = request.getSession();
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        
        if(lf.getAxn()==null){
         sesion.removeAttribute("reImpresionCN");
        }

        if ("consulta".equals(lf.getAxn())) {
            List lReimp = new ArrayList();
            if("1".equals(fReimpresionCreditForm.getValAux()))
                lReimp = find((buildFilterForFind(fReimpresionCreditForm, request)), null);
            else{
                MovementsVO doFilter = (MovementsVO)sesion.getAttribute("reImpresionCN");
                lReimp = find(doFilter,null);
            }
            request.setAttribute("ReImpresionCreditNote", (Object)lReimp);
            regs = lReimp;
        }
        return sRet;

    }

    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException,SCAException,
                                                       ServletException {
        FormBase lf = (FormBase)form;
        ReImpresionCreditNoteForm fReImpresionCredit = (ReImpresionCreditNoteForm)lf;
        ActionForward afRet = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        Connection con = null;
        try {
            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            MovementsVO doFilter = new MovementsVO();
            doFilter.setCNoteId(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[0]));
            String sTipo="";
            if(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[1])>0){
                sTipo="cuenta";
                doFilter.setAccId(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[1]));
                doFilter.setFolId(0);
            }
            else{
                sTipo="folio";
                doFilter.setAccId(0);
                doFilter.setFolId(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[2]));
            }
            HttpSession sesion = request.getSession();
            sesion.setAttribute("reImpresionCN",doFilter);
            String sTmp = DiscountsMngr.reImpresionCreditNote(fReImpresionCredit.getCbId()[0].split("_")[0],user,con);
            if ("doForward.reImprimirCreditNote".equals(lf.getAxn())) {
                /*String res = GeneracionFacturacionMngr.generateInvoiceXml(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[0]),0,0,0,0,0,"","",con);
                
                if(!"1".equals(res))
                    throw new SQLException(res);*/ 
                boolean isCNoteCFDI = DiscountsMngr.isCNoteCFDI(fReImpresionCredit.getCbId()[0].split("_")[0]);
                String sDate=DiscountsMngr.getFechaCreacionCreditNote(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[0]), isCNoteCFDI);
                generateXML(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[0]), Constants.DATE_FORMAT.parse(sDate),sTipo,con);
                long rdtId = Long.parseLong(sTmp); 
                ReportCaller rc = null;
                String sRep = "";
                if(Long.parseLong(fReImpresionCredit.getCbId()[0].split("_")[1])>0){
                    sRep = "REP40_NOTACREDITO_CUENTA.rdf";
                    if(isCNoteCFDI){
                        sRep = "REP40_NOTACREDITO_CUENTA_CFDI_33.rdf";
                        HashMap hmTmp = FacturacionMngr.getCNotePeriod(fReImpresionCredit.getCbId()[0].split("_")[0]);
                        FacturacionMngr.createCBBCNote(fReImpresionCredit.getCbId()[0].split("_")[0], (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    }
                    rc = new ReportCaller(sRep, "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                }else{
                    sRep = "REP41_NOTACREDITO_FOLIO.rdf";
                    if(isCNoteCFDI){
                        sRep = "REP41_NOTACREDITO_FOLIO_CFDI_33.rdf";
                        HashMap hmTmp = FacturacionMngr.getCNotePeriod(fReImpresionCredit.getCbId()[0].split("_")[0]);
                        FacturacionMngr.createCBBCNote(fReImpresionCredit.getCbId()[0].split("_")[0], (String)hmTmp.get("PERIODO"), Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    }
                    rc = new ReportCaller(sRep, "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                }
                afRet = rc.runReport(rdtId);
            }
        }  catch (Exception e) {
            log.error(e.getMessage());
        } finally{
            try{
                con.close();
            } catch (Exception f){
                log.error( f.getMessage() );
            }
        }
        
        return afRet;
    }
    
    private static void generateXML(long cNoteId, Date dNow, String tipo, Connection con) throws SQLException,SCAException {
        String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
        String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
        
        String directoryPathXML="";
        if ("cuenta".equals(tipo))
            directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteAccount();
        else if ("folio".equals(tipo))
                directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteFolio();
             else throw new SQLException("NO SE ENCONTRO EL TIPO DE NOTA DE CREDITO A GENERAR");
        directoryPathXML+=sAnio+"/"+sMes;
        List lXML = HisInvoiceXMLDAO.getXmlNameXML(String.valueOf(cNoteId),"","CN");
        for(Iterator i=lXML.iterator();i.hasNext();){
            XML obTmp=(XML)i.next();
            try {
                obTmp.crearXML(directoryPathXML);
            } catch (IOException e) {
                log.error(e.getMessage());
            }
        }
        /*//1.- creamos la carpeta fisica de ubicacion de los xml
        boolean bRet = GeneracionFacturacionMngr.generateFolder(directoryPathXML,con);
        if(bRet){
            //2.- creamos el objeto del tipo directorio
            String sDirectory=GeneracionFacturacionMngr.generateObjectDirectoryCreditNote(Long.parseLong(sAnio),sMes,directoryPathXML,tipo,con);
            //3.- generamos el archivo XML fisico
            String res = GeneracionFacturacionMngr.generateInvoiceXml(cNoteId,0,0,0,0,0,"",sDirectory,con);
            if(!"1".equals(res))
                throw new SQLException(res);
        }
        else
            throw new SQLException("ERROR AL GENERAR CARPETA FISICA DE UBICACION DE XML");*/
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

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = new ArrayList();

        lRet = DiscountsMngr.notaCreditoReimpresion((MovementsVO)doFilter);

        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        ReImpresionCreditNoteForm forma = (ReImpresionCreditNoteForm)form;
        String sTmp = null;
        MovementsVO doRow = new MovementsVO();

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCreditNoteId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setCNoteId(Long.parseLong(sTmp));

        return doRow;
    }

}