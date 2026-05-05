package com.tecmty.struts.action;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.DashboardMngr;
import com.tecmty.struts.form.DashboardForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

public class DashboardAction extends ActionBase
{
    private static Log log = LogFactory.getLog(DashboardAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response, Pager pager) throws IOException, ServletException
    {
        String sRet = "success";
        HttpSession session = request.getSession();
        
        if (pager != null) 
        {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        
        FormBase forma = (FormBase)form;
        DashboardForm df = (DashboardForm)form;

        List lRet = new ArrayList();
        
        try 
        {
            lRet = DashboardMngr.getItemMenuDash(request);
            session.setAttribute("itemsMenu", (Object)lRet);
        } 
        
        catch(SQLException e) 
        {
        	log.error(e.getMessage());
        }
        
        if("showGeneral".equals(forma.getAxn()))
        {
            sRet = "screenGeneral";
        }
        
        if("mapAxn".equals(forma.getAxn()))
        {
            sRet = "screenMapFilters";
        }
        
        if("medicionAxn".equals(forma.getAxn()))
        {
            sRet = "successGeneral";
        }
        
        if ("mapAxn".equals(forma.getAxn()))
        {
            forma.setAxn("showMapFilters");
        }
        
        //Redirecciones a pantallas
        if ("showComercial".equals(forma.getAxn()))
        {
        	//Llenar el select
        	List lTmp = new ArrayList();
        	
            try
            {
            	lTmp = DashboardMngr.getLectInfo();
            } 
            
            catch (Exception e)
            {
            	log.error(e.getMessage());
            }
            
            session.setAttribute("lectur", (Object)lTmp);
            sRet = "screenComercial";
        }
        
        if ("showMapFilters".equals(forma.getAxn()))
        {
            session.setAttribute("dashMontoIni", df.getMontoIni());
            session.setAttribute("dashMontoFin", df.getMontoFin());
            session.setAttribute("dashRteId", df.getRteId());
            session.setAttribute("dashSubId", df.getSubId());
            session.setAttribute("dashRegs", df.getRegs());
            
            try
            {
                iniCombo(session);
            } 
            
            catch (SQLException e)
            {
                log.error(e.getMessage());
            }
            
            sRet = "screenMapFilters";
        }
        
        //Redirecciones a pantallas
        if ("showAnomalies".equals(forma.getAxn()))
        {
        	//Llenar el select tarifas
            if(session.getAttribute("tarifasSelect") == null)
            {
            	List lTmpT = new ArrayList();
            	
            	try
            	{
            		lTmpT = DashboardMngr.getTarifasSelect();
            	} 
            	
            	catch (Exception e)
            	{
            		log.error(e.getMessage());
            	}
                
            	session.setAttribute("tarifasSelect", (Object)lTmpT);
             }
            
             //Llenar el select anomalias
             if(session.getAttribute("anomaliasSelect") == null)
             {
            	 List lTmpA = new ArrayList();
            	 
            	 try 
            	 {
            		 lTmpA = DashboardMngr.getAnomaliasSelect();
            	 }
            	 
            	 catch (Exception e)
            	 {
            		 log.error(e.getMessage());
            	 }
            	 
            	 session.setAttribute("anomaliasSelect", (Object)lTmpA);
             }
             
             //Llenar el select lecturistas
             if(session.getAttribute("lecturistasSelect") == null)
             {
            	 List lTmpL = new ArrayList();
            	 
            	 try
            	 {
            		 lTmpL = DashboardMngr.getLecturistasSelect();
            	 }
            	 
            	 catch (Exception e)
            	 {
            		 log.error(e.getMessage());
            	 }
            	 
            	 session.setAttribute("lecturistasSelect", (Object)lTmpL);
             }   
             
             //Llenar el select subsistema
             if(session.getAttribute("subsistemasSelect") == null)
             {
            	 List lTmpSub = new ArrayList();
            	 
            	 try
            	 {
            		 lTmpSub = DashboardMngr.getSubsistemasSelect();
            	 }
            	 
            	 catch (Exception e)
            	 {
            		 log.error(e.getMessage());
            	 }
            	 
            	 session.setAttribute("subsistemasSelect", (Object)lTmpSub);
             }
             
             //Llenar el select sectores
             if(session.getAttribute("sectoresSelect") == null)
             {
            	 List lTmpSec = new ArrayList();
                 
            	 try
            	 {
            		 lTmpSec = DashboardMngr.getSectoresSelect();
            	 } 
            	 
            	 catch (Exception e)
            	 {
            		 log.error(e.getMessage());
            	 }
            	 
            	 session.setAttribute("sectoresSelect", (Object)lTmpSec);
             }
              
             //Llenar el select periodos
             if(session.getAttribute("cccPeriodos") == null)
             {
            	 List lTmpP = new ArrayList();
                    
            	 try
            	 {
            		 lTmpP = DashboardMngr.getPeriodosSelect();
            	 }
            	 
            	 catch (Exception e)
            	 {
            		 log.error(e.getMessage());
            	 }
            	 
            	 session.setAttribute("cccPeriodos", (Object)lTmpP);
             }
                
             sRet="screenAnomalies";
        }
        
        if ("showAdeudos".equals(forma.getAxn()))
        {
        	//Llenar el select tarifas
        	List lTmpT = new ArrayList();
                     
        	try 
        	{
        		lTmpT = DashboardMngr.getTarifasSelect();
        	}
        	
        	catch (Exception e)
        	{
        		log.error(e.getMessage());
        	}
        	
        	session.setAttribute("tarifasSelect", (Object)lTmpT);
                   
        	//Llenar el select subsistema
        	List lTmpSub = new ArrayList();
        	
        	try
        	{
        		lTmpSub = DashboardMngr.getSubsistemasSelect();
        	}
        	
        	catch (Exception e)
        	{
        		log.error(e.getMessage());
        	}
        	
        	session.setAttribute("subsistemasSelect", (Object)lTmpSub);
             
        	//Llenar el select lecturistas
        	List lTmpSec = new ArrayList();
                     
        	try
        	{
        		lTmpSec = DashboardMngr.getSectoresSelect();
        	}
        	
        	catch (Exception e)
        	{
        		log.error(e.getMessage());
        	}
        	
        	session.setAttribute("sectoresSelect", (Object)lTmpSec);
                   
            //Llenar el select lecturistas
        	List lTmpG = new ArrayList();
        	
        	try
        	{
        		lTmpG = DashboardMngr.getGirosSelect();
        	}
        	
        	catch (Exception e)
        	{
        		log.error(e.getMessage());
        	}
        	
        	session.setAttribute("girosSelect", (Object)lTmpG);
                   
            sRet="screenAdeudos";
        }
        
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        
        
        //Ajax de info
        if ("infoDashboardAjax".equals(forma.getAxn()))
        {
        	try
        	{
        		String hostName = "http://" + request.getHeader("host") + request.getContextPath();
                String sInfo = DashboardMngr.getMedicionInfo(hostName);
                request.setAttribute("resultado", sInfo);
                sRet = "ajax";
            }
        	
        	catch (Exception e)
        	{
        		log.error(e.getMessage());
            }
        }
        
        if ("infoDashboardGralAjax".equals(forma.getAxn()))
        {
        	try
        	{    
        		String sInfo = DashboardMngr.getInfoGeneral();   
                request.setAttribute("resultadoGeneral", sInfo);
                sRet = "ajax";
            }
        	
        	catch (Exception e)
        	{
        		log.error(e.getMessage());
            }
        }
        
        if ("infoDashboardMapAjax".equals(forma.getAxn()))
        {
            try
            {    
                String sInfo = DashboardMngr.getMeterStatus();   
                request.setAttribute("resultado", sInfo);
                sRet = "ajax";
            }
            
            catch (Exception e)
            {
            	log.error(e.getMessage());
            }
        }
        
        if ("infoDashboardComercialAjax".equals(forma.getAxn()))
        {
            try
            {    
                String sInfo = DashboardMngr.getComercialInfo(df.getLecturs());
                request.setAttribute("resultado", sInfo);
                sRet = "ajax";
            }
            
            catch (Exception e)
            {
            	log.error(e.getMessage());
            }
        }
        
        if ("infoDashboardComercialLecturistasAjax".equals(forma.getAxn()))
        {
        	try
        	{    
                String sInfo = DashboardMngr.getComercialInfoLect(df.getLecturs());   
                request.setAttribute("resultado", sInfo);
                sRet = "ajax";
            }
        	
        	catch (Exception e)
        	{
        		log.error(e.getMessage());
            }
        }
        
        if ("infoDashboardMapFilterAjax".equals(forma.getAxn()))
        {
            try
            {    
                String sInfo = DashboardMngr.getMapFilterInfo(
                	Long.parseLong((String)session.getAttribute("dashMontoIni")),
                	Long.parseLong((String)session.getAttribute("dashMontoFin")),
                	Long.parseLong((String)session.getAttribute("dashRteId")),
                	Long.parseLong((String)session.getAttribute("dashSubId")),
                	Long.parseLong((String)session.getAttribute("dashRegs"))
                );
                
                log.debug("regreso de query acc due");
                request.setAttribute("resultado", sInfo);
                sRet = "ajax";
            
            }
            
            catch (Exception e)
            {
            	log.error(e.getMessage());
            }
        }
        
        //Ajax de info
        if ("infoDashboardAnmAjax".equals(forma.getAxn()))
        {
            try
            {
                String tarifa = df.getRteId();
                String anomalia = df.getAnmId();
                String lecturista = df.getRdr_id();
                String subsistema = df.getSubId();
                String sector = df.getSecId();
                String periodo = df.getCccPeriodId();
                
                String sInfo = DashboardMngr.getAnomaliesPeriod(tarifa, anomalia, lecturista, subsistema, sector, periodo);   
                request.setAttribute("resultado", sInfo);
                sRet = "ajax";
            }
            
            catch (Exception e)
            {
                log.error(e.getMessage());
            }
        }
        
        if ("infoDashboardAdeudosAjax".equals(forma.getAxn()))
        {
            try
            {
                String tarifa = df.getRteId();
                String giro = df.getIndId();
                String subsistema = df.getSubId();
                String sector = df.getSecId();            
            
                String sInfo = DashboardMngr.getAdeudosBi(tarifa, giro, subsistema, sector);
                request.setAttribute("resultado", sInfo);
                sRet = "ajax";
            }
            
            catch (Exception e)
            {
                log.error(e.getMessage());
            }
        }
        
        return sRet;
    }

    protected int insert(DataObject doRow, Connection conGlobal) throws SCAException
    {
    	int iRet = 0;
        return iRet;
    }

    protected int deleteMany(List doList, Connection conGlobal) throws SCAException
    {
        int iRet = 0;
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, Connection conGlobal) throws SCAException
    {
        int iRet = 0;
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, Connection conGlobal) throws SCAException
    {
        DataObject doRet = null;
        return doRet;
    }

    protected List find(DataObject doFilter, Connection conGlobal) throws SCAException
    {
        List lRet = null;    
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, HttpServletRequest request) throws SCAException
    {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, HttpServletRequest request) throws SCAException
    {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, HttpServletRequest request) throws SCAException
    {
        return null;
    }

    protected DataObject buildFilterForFind(FormBase form, HttpServletRequest request)
    {    
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, HttpServletRequest request) throws SCAException
    {        
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, HttpServletRequest request) throws SCAException
    {  
        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form)
    {    	
    	
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, FormBase form)
    {
        super.setCombos(sesion, request, form);
    }

    protected boolean tieneAcceso(UserSession user, FormBase form)
    {
        user.getPermisos("");
        form.getAxn();
        return true;
    }
    
    public void iniCombo(HttpSession sesion) throws SQLException
    {
        if (sesion.getAttribute("subsistemaSC") == null)
        {
            SubsystemDO doOrder = new SubsystemDO();
            doOrder.setSubId(0);
            List lTmp = SubsystemDAO.select((SubsystemDO)null, doOrder, null);
            sesion.setAttribute("subsistemaSC", (Object)lTmp);
        }
    }
}