package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.CatClaseClientesDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatGirosVO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.CatTipoClientesDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.CatClaseClientesDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatRatesDAO;
import com.tecmty.db.dao.CatTipoClientesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.HistoriasAutomaticasMngr;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.struts.form.AreaComercialReportForm;
import com.tecmty.struts.form.ConsecutivoFacturasForm;
import com.tecmty.struts.form.FormBase;

import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import javax.servlet.http.HttpServletResponse;

import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

public class ConsecutivoFacturasAction extends ActionBase{
    private static Log log = 
        LogFactory.getLog(AreaComercialReportAction.class);
        
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
                           
        String sRet = "success";
        FormBase forma = (FormBase)form;
        ConsecutivoFacturasForm cfForm = (ConsecutivoFacturasForm)forma;
        UserSession user = getUser(request);
        Connection con = null;
        HttpSession session = request.getSession();
        
        if("self.find".equals(forma.getAxn())){
            try {
                con = 
            DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                //String sTmp = FacturacionMngr.EmisionCaratulaFacturacion(cfForm.getSubsistema(),cfForm.getSector(),cfForm.getPeriodo(),user,con);

                long seq = 0;
                String sTmp = "";
                String lTmp = "";
                

                //sTmp = getCampos(sTmp, "USER_ID=", user.getUserId());
                sTmp += getCampos(sTmp, "P_PER=", cfForm.getPeriodo());
                if(cfForm.getTarifa().equals("0")){
                    String nada = "";
                    sTmp += getCampos(sTmp, "P_TAR=", nada);
                }else{
                    sTmp += getCampos(sTmp, "P_TAR=", cfForm.getTarifa());
                }

                log.debug("sTmp " + sTmp);
                List lParam = new ArrayList();
                seq = getReportsSeq(con);
                lParam.add(new Long(seq));
                lParam.add(new String(sTmp));

                DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, 
                                               con, new ConnectorVO());

                if (cfForm.getPdf().equals("2")){
                ReportCaller rc = new ReportCaller("CONSECUTIVO_FACTURAS.rdf", "CACHE", "", "SPREADSHEET", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                
                request.setAttribute(FORWARD_RET,
                                     rc.runReport(seq));
                }
                if (cfForm.getPdf().equals("1")){
                ReportCaller rc = new ReportCaller("CONSECUTIVO_FACTURAS.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                
                request.setAttribute(FORWARD_RET,
                                     rc.runReport(seq));
                }
                sRet = null;
                con.commit();

            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }
    
    private static String getCampos(String anterior, String Campo, 
                                    String parametro) {
        log.debug("parametro " + parametro);
        String parametroCompleto = "";
        if (parametro == null)
            return parametroCompleto;
        if (parametro.equals("") || parametro.equals("-1")) {
            return parametroCompleto;
        }
        if (!anterior.equals(""))
            parametroCompleto = "&" + Campo + parametro;
        if (anterior.equals(""))
            parametroCompleto = Campo + parametro;
        return parametroCompleto;
    }
    
    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";
    
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";
    private static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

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
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {

        super.setCombos(sesion, request, form);
       
            if (sesion.getAttribute("conseFacts.Periodos") == null) {
                sesion.setAttribute("conseFacts.Periodos", 
                                    (Object)HistoriasAutomaticasMngr.getPeriodo());
            }

            if (sesion.getAttribute("conseFacts.Tarifa") == null) {
                /*CatRatesDO doOrder = new CatRatesDO();
                doOrder.setRteDescription("");
                List lTmp = 
                    CatRatesDAO.select((CatRatesDO)null, doOrder, null);
                CatRatesDO dotmp = new CatRatesDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);*/
                sesion.setAttribute("conseFacts.Tarifa", (Object)HistoriasAutomaticasMngr.getTarifas());
            }

        

    }
    
    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}
