package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.GeneraPDFForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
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


//import com.tecmty.db.bean.LimpiezaVO;


public class GeneraPDFAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(GeneraPDFAction.class);
        
    public GeneraPDFAction(){}
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        return sRet;
    }
    
    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       ServletException {
        ActionForward afRet = null;
        FormBase lForm = (FormBase)form;
        GeneraPDFForm fPDF = (GeneraPDFForm)form;
        UserSession user = getUser(request);
        HttpSession session=request.getSession();
        try {

           
            if ("doForward.generaPDF".equals(lForm.getAxn())) {
                String subId = fPDF.getSubsistema();
                String secId = fPDF.getSector();
                String status = LecturesMngr.getSubSecStatus(subId,secId);
                if(status.equals(status)){
                    List lParams = new ArrayList();
                    lParams.add(new Long(Long.parseLong(subId)));
                    lParams.add(new Long(Long.parseLong(secId)));
                    String cccPeriod = (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD,lParams, null, 
                                                                 new ConnectorVO()).get(0)).get("CCC_PERIOD");
                    String distribute=getDsitribution();
                    String sTmp = DameDTR(subId,secId, cccPeriod, distribute, user, null);//FIXME HARD
                    long rdtId = 
                        Long.parseLong(sTmp); 
                    String sReport = "REP04_FACTURA_CFDI_33.rdf";
                    ReportCaller rc = 
                    //(String)session.getAttribute("REP_PREFIX_NAME") FIXME HARD
                    // distribute=yes&destination=/sigg/distributi
                        new ReportCaller(sReport, (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"),distribute);
                        //new ReportCaller("REP04_FACTURA_CFDI_33.rdf", "FILE",path+"TEST_GENERA_PDF.pdf", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                    afRet = rc.runReport(rdtId);
                }
            }

        } catch (Exception e) {
            log.debug(e.getMessage());
        }
        return afRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;

        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = new ArrayList();

        lRet = FacturacionMngr.facturasReimpresion((MovementsVO)doFilter);

        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {


        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {

        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();

        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {

        GeneraPDFForm forma = (GeneraPDFForm)form;
        String sTmp = null;
        MovementsVO doRow = new MovementsVO();

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPeriodo()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setInvoicePeriod(sTmp);
        return doRow;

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
            if (sesion.getAttribute("subsistemaGF") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaGF", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresGF") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresGF", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    private static final String GET_CURRENT_PERIOD = 
        "SELECT CCC_PERIOD FROM CURRENT_PERIOD WHERE SUB_ID = ? AND SEC_ID = ?";
    
    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
    
    public static final String GET_VALUE_FROM_GENERAL_PARAMETERS = 
            "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME= ?";
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";
    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    private String DameDTR(String subId,String secId, String period,String xml, UserSession user, 
                           Connection con) throws SQLException {
        long seq;
        
        String sTmp = 
            "P_SUB_ID=" + subId + "&P_SEC_ID="+secId+"&P_CCC_PERIOD=" + period + "&USER_ID=" + 
            user.getUserId() + "&P_EMAIL=Y";
        List lParam = new ArrayList();
        try {
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

        } catch (SQLException e) {
            throw e;
        }

        return Long.toString(seq);
    }

    private String getDsitribution() throws SQLException {
        List lTmp=HisInvoiceXMLDAO.getParameters(Constants.DISTRIBUTION_XML);
        HashMap valueRaw = (HashMap)lTmp.iterator().next();
        return valueRaw.get("VALUE").toString();
    }
}
