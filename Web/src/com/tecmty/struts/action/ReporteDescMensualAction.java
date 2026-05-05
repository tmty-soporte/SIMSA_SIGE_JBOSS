package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ReporteDescMensualForm;
import com.tecmty.util.Pager;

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
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class ReporteDescMensualAction extends ActionBase {
    private static Log log = LogFactory.getLog(ReporteDescMensualAction.class);
    
    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws ServletException, 
                                                  SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        ActionErrors aes = getErrors(request);
        UserSession user = getUser(request); // creamos UserSession
        if (pager != null)
            pager.setPager(null);
        HttpSession session = request.getSession();
        if ("showreport".equals(forma.getAxn())) {
            try {
                ReporteDescMensualForm reporteForm = 
                    (ReporteDescMensualForm)forma; //obtengo Forma
                StringBuffer fechaIncio = 
                    new StringBuffer(reporteForm.getFechaInicial());
               // fechaIncio.append(" 00:00:00");
                StringBuffer fechaFinal = 
                    new StringBuffer(reporteForm.getFechaFinal());
               // fechaFinal.append(" 23:59:59");
                //--Usamos un StringBuffer para generar la descripcion a insertar--
                StringBuffer tarifa = 
                    new StringBuffer(reporteForm.getRteId());
                
                StringBuffer sbDtrDescription = new StringBuffer("USER_ID=");
                sbDtrDescription.append(user.getUserId());
                sbDtrDescription.append("&P_FEC_INI=");
                sbDtrDescription.append(fechaIncio.toString()); //fecha de inicio
                sbDtrDescription.append("&P_FEC_FIN=");
                sbDtrDescription.append(fechaFinal.toString()); //fecha del cierre
                //--Insertamos en DT_REPORTS la Descripcion generada anteriormente
                sbDtrDescription.append("&P_RATE=");
                sbDtrDescription.append(tarifa.toString());
                DtReportsDO dtRepDO = new DtReportsDO();
                dtRepDO.setDtrDescription(sbDtrDescription.toString());
                dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                DtReportsDAO.insert(dtRepDO, null);
                String REPORTE_DESCUENTO_MENSUAL_PATH = "?"+ session.getAttribute("DBUSR_REPORTS");
                REPORTE_DESCUENTO_MENSUAL_PATH += "&report=" + session.getAttribute("REP_PREFIX_NAME") + "REP43_DESC_MENSUAL.rdf&destype=CACHE&desformat=SPREADSHEET&p_dtr_id=";
                StringBuffer sbuffer = 
                    new StringBuffer(ConstantsMngr.getServiceReportsPath(null) + REPORTE_DESCUENTO_MENSUAL_PATH);
                sbuffer.append(dtRepDO.getDtrId());
                response.setStatus(301);
                response.setHeader("Location", sbuffer.toString());
                response.setHeader("Connection", "close");
                forma.setAxn("resumen.cajera");
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }
        return sRet;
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
        
        if(request.getAttribute("rates") == null){
            CatRatesDO doTmp = new CatRatesDO();
            CatRatesDO doTmp1 = new CatRatesDO();
            doTmp.setRteId(-1);
            doTmp.setRteDescription("");
            doTmp1.setRteId(0);
            doTmp1.setRteDescription("FOLIOS");
            List lTmp= getRates();
            lTmp.add(0,doTmp);
            lTmp.add(1,doTmp1);
            request.setAttribute("rates",(Object)lTmp);
        }
    
                             }
                             
    private static final String GET_RATES  =
    "SELECT RTE_ID, RTE_DESCRIPTION FROM CAT_RATES WHERE 1=1 ";

    public static List getRates(){
     List lParams = new ArrayList();
     String SQL = GET_RATES + " AND RTE_STATUS = ? AND RTE_ACC_FLAG = 1 ORDER BY RTE_ID";
     lParams.add(Constants.ACTIV);
     List lRet = new ArrayList();
     try{
         for(Iterator i =
                 DataAccessObject.select(SQL, lParams,null, new ConnectorVO()).iterator();
                 i.hasNext();){
                 lRet.add(CatRatesDO.buildFromDO((HashMap)i.next()));
                 }
     }catch (SQLException e) {
             log.error(e.getMessage());
            } 
            return lRet;
    }
}
