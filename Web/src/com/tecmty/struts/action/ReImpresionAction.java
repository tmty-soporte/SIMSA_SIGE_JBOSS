package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ReImpresionForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;
import com.tecmty.util.QRCode;
import com.tecmty.util.XML;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Collections;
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


public class ReImpresionAction extends ActionBase {

    public ReImpresionAction() {
    }

    private static Log log = LogFactory.getLog(ReImpresionAction.class);

    /**This is the main action called from the Struts framework.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     */
    public


    String doAction(ActionMapping mapping, ActionForm form, 
                    HttpServletRequest request, HttpServletResponse response, 
                    Pager pager) throws IOException, ServletException, 
                                        SCAException {
        FormBase lf = (FormBase)form;
        ReImpresionForm fReimpresion = (ReImpresionForm)lf;
        List regs = null;
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }

        if ("consulta".equals(lf.getAxn())) {
            List lReimp = 
                find((buildFilterForFind(fReimpresion, request)), null);
            request.setAttribute("ReImpresion", (Object)lReimp);
            regs = lReimp;
        }
        return sRet;

    }


    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       ServletException {
        FormBase lf = (FormBase)form;
        ReImpresionForm fReimpresion = (ReImpresionForm)lf;
        ActionForward afRet = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        Connection con = null;
        List lReimp;


        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);

            lReimp = find(buildFilterForFind(fReimpresion, request), null);
            String subId = "";
            String secId = "";
            for (Iterator it = lReimp.iterator(); it.hasNext(); ) {
                MovementsVO doMov = new MovementsVO();
                doMov = (MovementsVO)it.next();
                fReimpresion.setAccId(Long.toString(doMov.getAccId()));
                fReimpresion.setPeriodo(doMov.getMovApplyPeriod());
                if(doMov.getMovApplyPeriod().equals( fReimpresion.getCbId()[0] )){
                    subId = String.valueOf( doMov.getSubId() );
                    secId = String.valueOf( doMov.getSecId() );
                }
            }
            String pTmp = GeneracionFacturacionMngr.getReportsPath(con);
            String sTmp = 
                GeneracionFacturacionMngr.emisionDuplicado(fReimpresion.getAccId(), 
                                                           fReimpresion.getCbId()[0], 
                                                           user, con);

            con.commit();
            if ("doForward.emitirDuplicado".equals(lf.getAxn())) {
                //INICIA CREACION DE XML
                log.debug("--------inicia creacion XML----------");
                generateXML(fReimpresion,con);
                log.debug("--------finaliza creacion XML----------");
                //TERMINA CREACION DE XML
                long rdtId = 
                    Long.parseLong(sTmp); 
                
                String sReport = "REP04_FACTURA.rdf";
                if(fReimpresion.getCbId()[0].compareTo( ((String)session.getAttribute(Constants.PERIOD_STARTS_CFDI)) ) >= 0 ){
                	//REPLACE CBB
                	String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "facturas/";
                	QRCode.createCBBSubSec(fReimpresion.getAccId(), subId, secId, fReimpresion.getCbId()[0], sPathCBB, Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    //FacturacionMngr.createCBB(fReimpresion.getAccId(), subId, secId, fReimpresion.getCbId()[0], Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    sReport = "REP04_FACTURA_CFDI_33.rdf";
                }
                ReportCaller rc = 
                    new ReportCaller(sReport, "CACHE", 
                                     pTmp + "duplicado.pdf", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }

        } catch (Exception e) {
            log.debug(e.getMessage());
            try {
                con.rollback();
            } catch (SQLException f) {
                log.debug( f.getMessage() );
            }
        } finally {
            try{
                con.close();
            } catch (SQLException f){
                log.debug( f.getMessage() );
            }
        }

        return afRet;
    }

    private void generateXML(ReImpresionForm fReimpresion,Connection con) throws SQLException,SCAException {
        List lTmp = GeneracionFacturacionMngr.getSubSecXAccount(Long.parseLong(fReimpresion.getAccId()));
        LotesDO doTmp = new LotesDO();
        doTmp = (LotesDO)lTmp.get(0);
        String directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXml();
        String sAnio=fReimpresion.getCbId()[0].substring(0,4)+"/";
        String sMes=fReimpresion.getCbId()[0].substring(4,6)+"/";
        directoryPathXML+=sAnio+sMes+doTmp.getSubId()+"/"+doTmp.getSecId();
        List lXML = HisInvoiceXMLDAO.getXmlNameXML(fReimpresion.getAccId(),fReimpresion.getCbId()[0],"IN");
        for(Iterator i=lXML.iterator();i.hasNext();){
            XML obTmp=(XML)i.next();
            try {
                obTmp.crearXML(directoryPathXML);
            } catch (IOException e) {
                log.error(e.getMessage());
            }
        }
        /*
        //1.- creamos la carpeta fisica de ubicacion de los xml
        boolean bRet = GeneracionFacturacionMngr.generateFolder(directoryPathXML,con);
        if(bRet){
            //2.- creamos el objeto del tipo directorio
            String sDirectory=GeneracionFacturacionMngr.generateObjectDirectory(doTmp.getSubId(),doTmp.getSecId(),fReimpresion.getCbId()[0],directoryPathXML,con);
            //3.- generamos el archivo XML fisico
            //GeneracionFacturacionMngr.generateInvoiceXml(0,Long.parseLong(fReimpresion.getAccId()),0,0,0, fReimpresion.getCbId()[0],sDirectory,con);
            GeneracionFacturacionMngr.generateInvoiceXml(0,Long.parseLong(fReimpresion.getAccId()),0,0,0,0,fReimpresion.getCbId()[0],sDirectory,con);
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

        lRet = FacturacionMngr.facturasReimpresion((MovementsVO)doFilter);

        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        ReImpresionForm forma = (ReImpresionForm)form;
        String sTmp = null;
        MovementsVO doRow = new MovementsVO();

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPeriodo()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setInvoicePeriod(sTmp);

        return doRow;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try{
            if (sesion.getAttribute("reimpresion.invoicePeriods") == null) {
                List lPeriods = HisInvoiceDAO.getInvoicePeriods();
                List lTmp = new ArrayList();
                for(int i =0; i < lPeriods.size();i++){
                    String periodo = ((HisInvoiceDO)lPeriods.get(i)).getPeriod();
                    ComboBean cbTmp = new ComboBean(periodo,periodo);
                    lTmp.add(cbTmp);
                }
            ComboBean cb = new ComboBean("-1","");
            lTmp.add(0,cb);
            sesion.setAttribute("reimpresion.invoicePeriods", 
                                (Object)lTmp);
            }
        } catch (SQLException e) {
                log.error("Error al obtener los combos", e);
        }
    }
    
}
