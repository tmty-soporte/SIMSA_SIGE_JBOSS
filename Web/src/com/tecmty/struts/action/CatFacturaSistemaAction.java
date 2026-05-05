package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.InvoiceSystemVO;
import com.tecmty.db.dao.InvoiceSystemDAO;
import com.tecmty.struts.form.CatFacturaSistemaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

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
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatFacturaSistemaAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatFacturaSistemaAction.class);
    
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }

        CatFacturaSistemaForm forma = (CatFacturaSistemaForm)form;
        
        if ("self.insert".equals(forma.getAxn())) {
            request.setAttribute("ins","0");
            sRet = "editRow";

        }
        
        if ("insertDatos".equals(forma.getAxn())){
            List lIsys = new ArrayList();
            Connection con = null;
            try{
                con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                         
                //insertar en invoiceSystem
                String INSERT_ISYS_SQL = 
                "INSERT INTO INVOICE_SYSTEM\n" + 
                "(INSYS_DESCRIPTION, INSYS_STATUS, NOMBRE_EMPRESA, COMPANY_STREET, COMPANY_ADDRESS,\n" + 
                "COMPANY_CP, COMPANY_REZID_ZONE, RFC_COMPANY, EXECUTE_CITY, COMPANY_COUNTRY,\n" + 
                "COMPANY_EXT_NUM_COL, COMPANY_EXT_NUMBER, BANK_REFERENCE, INVOICE_MESSAGE1,\n" + 
                "REGIMEN_SAT, COMPANY_SLOGAN,NOM_UBICACION_SIST, COMPANY_STATE, COMPANY_EMERGENCY, COMPANY_TEL,\n" + 
                "CEDULA_IMAGE_PATH, LOGO_IMAGE_PATH, COMPANY_CP2, SUB_LOCATION, OPCION_PAGO_PATH, CONTACT_EMAIL )\n" + 
                "VALUES\n" + 
                "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                       
                List lParam= new ArrayList();
                lParam.add(new String(forma.getInsysDescription4e()));
                lParam.add(new String(forma.getInsysStatus4e()));
                lParam.add(new String(forma.getNombreEmpresa4e()));
                lParam.add(new String(forma.getCompanyStreet4e()));
                lParam.add(new String(forma.getCompanyAddress4e()));
                lParam.add(new String("C.P. "+forma.getCompanyCP4e()));
                lParam.add(new String(forma.getCompanyResidZone4e()));
                lParam.add(new String(forma.getRFCCompany4e()));
                lParam.add(new String(forma.getExecuteCity4e()));
                lParam.add(new String(forma.getCompanyCountry4e()));
                lParam.add(new String(forma.getCompanyExtNumCol4e()));
                lParam.add(new String(forma.getCompanyExtNum4e()));
                lParam.add(new String("REF: "+forma.getBankReference4e()));       
                lParam.add(new String(forma.getInvoiceMessage4e()));
                lParam.add(new String(forma.getRegimenSat4e())); 
                lParam.add(new String(forma.getCompanySlogan4e()));        
                lParam.add(new String(forma.getNomUbicacionSist4e()));
                lParam.add(new String(forma.getCompanyState4e()));
                lParam.add(new String("TEL. "+forma.getCompanyEmergency4e()));
                lParam.add(new String("TEL. "+forma.getCompanyTel4e()));
                lParam.add(new String(forma.getCedulaImagePath4e()));
                lParam.add(new String(forma.getLogoImagePath4e()));
                lParam.add(new String(forma.getCompanyCP4e()));
                lParam.add(new String(forma.getSubLocation4e()));
                lParam.add(new String(forma.getOpcionPagoPath4e()));
                lParam.add(new String(forma.getCorreoAtn4e()));
                DataAccessObject.executeUpdate(INSERT_ISYS_SQL, lParam, con, new ConnectorVO());
                con.commit();
                request.setAttribute("correcto",Constants.CORRECTO); 
                request.setAttribute("ins","0");
                lIsys = find(buildFilterForFind(forma, request), null);
                int pgSize = us.getPageSize();
                pager.setPager(lIsys);
                pager.setPageSize(pgSize);
                sRet = "success";
                } catch (SQLException e) {
                    log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                    saveErrors(request, aes);
                    try {
                         if (con != null)
                             con.rollback();
                        } catch (SQLException ex) {
                              log.error(e.getMessage());
                          }
                  }
                  finally {
                        try {
                            if (con != null)
                                con.close();
                        } catch (SQLException e) {
                            log.error(e.getMessage());
                        }
                  }
            }
            
        if ("self.edit".equals(forma.getAxn())) { // edita el registro especificado
            String[] c=forma.getCbId();
            String cad = c[0];
            InvoiceSystemVO doTmp = new InvoiceSystemVO();
            doTmp.setInsysId(Long.parseLong(cad));
            InvoiceSystemVO doRow = (InvoiceSystemVO)edit2(doTmp, null);
            forma.setInsysId(cad);
            forma.setInsysDescription4e(doRow.getInsysDescription());
            forma.setInsysStatus4e(doRow.getInsysStatus());
            forma.setNombreEmpresa4e(doRow.getNombreEmpresa());
            forma.setCompanyStreet4e(doRow.getCompanyStreet());
            forma.setCompanyAddress4e(doRow.getCompanyAddress());
            forma.setCompanyCP4e(doRow.getCompanyCp2());
            forma.setCompanyResidZone4e(doRow.getCompanyRezidZone());
            forma.setRFCCompany4e(doRow.getRfcCompany());
            forma.setExecuteCity4e(doRow.getExecuteCity());
            forma.setCompanyCountry4e(doRow.getCompanyCountry());
            forma.setCompanyExtNumCol4e(doRow.getCompanyExtNumCol());
            forma.setCompanyExtNum4e(doRow.getCompanyExtNumber());
            forma.setBankReference4e(doRow.getBankReference());       
            forma.setInvoiceMessage4e(doRow.getInvoiceMessage1());
            forma.setRegimenSat4e(doRow.getRegimenSat()); 
            forma.setCompanySlogan4e(doRow.getCompanySlogan());        
            forma.setNomUbicacionSist4e(doRow.getNomUbicacionSist());
            forma.setCompanyState4e(doRow.getCompanyState());
            forma.setCompanyEmergency4e(doRow.getCompanyEmergency());
            forma.setCompanyTel4e(doRow.getCompanyTel());
            forma.setCedulaImagePath4e(doRow.getCedulaImagePath());
            forma.setLogoImagePath4e(doRow.getLogoImagePath());
            forma.setSubLocation4e(doRow.getSubLocation());
            forma.setOpcionPagoPath4e(doRow.getOpcionPagoPath());
            forma.setCorreoAtn4e(doRow.getCorreoAtn());
            request.setAttribute("ins","1");
            sRet = "editRow";
        }
        
       if ("edita".equals(forma.getAxn())) {
            Connection con = null;
            List lIsys = new ArrayList();
            try
            {
            con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
            //actualiza en roles
            InvoiceSystemDO doFilter2 =(InvoiceSystemDO)buildFilterForUpdate(forma, request);
            InvoiceSystemDO doRow = (InvoiceSystemDO)buildRowForUpdate(forma, request);
            update(doRow, doFilter2,con);
            con.commit();
            request.setAttribute("correcto",Constants.CORRECTO);
            sRet = "success";
                
            lIsys = find(buildFilterForFind(forma, request), null);
            int pgSize = us.getPageSize();
            pager.setPager(lIsys);
            pager.setPageSize(pgSize);
                
            } catch (SQLException e) {
                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                saveErrors(request, aes);
                try {
                    
                    if (con != null)
                        con.rollback();
                } catch (SQLException ex) {
                    log.error(e.getMessage());
                }
            }
            finally {
                try {
                    if (con != null)
                    {
                        con.close();
                    }
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }
        
                
        if ("borrar".equals(forma.getAxn())) {
            Connection con = null;
            List lInsys = new ArrayList();
            String elimi=
            "update invoice_system set insys_status= 'INACTIVO' where insys_id = ? ";
            try
            {
            con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
        
            String[] sTmp = forma.getCbId();
            InvoiceSystemDO doTmp = new InvoiceSystemDO();
            String cad="";
            for(int i =0; i<forma.getCbId().length; i++ )
            {
            cad = sTmp[i];
            doTmp.setInsysId(Long.parseLong(cad));
            List regs = find3(doTmp, null);
            if(regs!= null && regs.size()>0)  {
            List lParam = new ArrayList();
                lParam.add(new Long(cad));
            DataAccessObject.executeUpdate(elimi, lParam, null, new ConnectorVO());
                
            }
            }
            con.commit();
            lInsys = find(buildFilterForFind(forma, request), null);
            int pgSize = us.getPageSize();
            pager.setPager(lInsys);
            pager.setPageSize(pgSize);
                
            } catch (SQLException e) {
                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                saveErrors(request, aes);
                try {
                    
                    if (con != null)
                        con.rollback();
                } catch (SQLException ex) {
                    log.error(e.getMessage());
                }
            }
            finally {
                try {
                    if (con != null)
                    {
                        con.close();
                        
                    }
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }
        
        if ("info".equals(forma.getAxn())) {
            request.setAttribute("informacion", Constants.INFORMACION_INSYS);
            sRet = "info";
        }
        
        return sRet;
    }
    
    
    protected List find3(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = InvoiceSystemDAO.getD((InvoiceSystemDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected void do2form4edit(DataObject sourceDO, FormBase form)   {
    }
    
    protected DataObject edit2(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)InvoiceSystemDAO.getBusq2((InvoiceSystemVO)doFilter).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

   
    
    
    
    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
       
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        
        return null;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        
        return 0;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatFacturaSistemaForm forma = (CatFacturaSistemaForm)form;
        InvoiceSystemDO doRow = new InvoiceSystemDO();

        String sTmp = null;
        if ((sTmp = forma.getNombreEmpresa4e()) != null && sTmp.length() != 0)
            doRow.setNombreEmpresa(sTmp);
        if ((sTmp = forma.getCompanyAddress4e()) != null && sTmp.length() != 0)
            doRow.setCompanyAddress(sTmp);
        if ((sTmp = forma.getCompanyStreet4e()) != null && sTmp.length() != 0)
            doRow.setCompanyStreet(sTmp);
        if ((sTmp = forma.getCompanyExtNum4e()) != null && sTmp.length() != 0)
            doRow.setCompanyExtNumber(sTmp);
        if ((sTmp = forma.getCompanyExtNumCol4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setCompanyExtNumCol(sTmp);
        if ((sTmp = forma.getCompanyResidZone4e()) != null && sTmp.length() != 0)
            doRow.setCompanyRezidZone(sTmp);
        if ((sTmp = forma.getExecuteCity4e()) != null && sTmp.length() != 0)
            doRow.setExecuteCity(sTmp);
        if ((sTmp = forma.getCompanyState4e()) != null && sTmp.length() != 0)
            doRow.setCompanyState(sTmp);
        if ((sTmp = forma.getCompanyCountry4e()) != null && sTmp.length() != 0)
            doRow.setCompanyCountry(sTmp);
        if ((sTmp = forma.getCompanyCP4e()) != null && sTmp.length() != 0)
            doRow.setCompanyCp(sTmp);
        if ((sTmp = forma.getRFCCompany4e()) != null && sTmp.length() != 0)
            doRow.setRfcCompany(sTmp);
        if ((sTmp = forma.getCompanyEmergency4e()) != null && sTmp.length() != 0)
            doRow.setCompanyEmergency(sTmp);
        if ((sTmp = forma.getCompanyTel4e()) != null && sTmp.length() != 0)
            doRow.setCompanyTel(sTmp);
        if ((sTmp = forma.getCedulaImagePath4e()) != null && sTmp.length() != 0)
            doRow.setCedulaImagePath(sTmp);
        if ((sTmp = forma.getLogoImagePath4e()) != null && sTmp.length() != 0)
            doRow.setLogoImagePath(sTmp);
        if ((sTmp = forma.getInsysDescription4e()) != null && sTmp.length() != 0)
            doRow.setInsysDescription(sTmp);
        if ((sTmp = forma.getNomUbicacionSist4e()) != null && sTmp.length() != 0)
            doRow.setNomUbicacionSist(sTmp);
        if ((sTmp = forma.getBankReference4e()) != null && sTmp.length() != 0)
            doRow.setBankReference(sTmp);
        if ((sTmp = forma.getInsysStatus4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setInsysStatus(sTmp);
        if ((sTmp = forma.getInvoiceMessage4e()) != null && sTmp.length() != 0)
            doRow.setInvoiceMessage1(sTmp);
        if ((sTmp = forma.getRegimenSat4e()) != null && sTmp.length() != 0)
            doRow.setRegimenSat(sTmp);
        if ((sTmp = forma.getCompanySlogan4e()) != null && sTmp.length() != 0)
            doRow.setCompanySlogan(sTmp);
        if ((sTmp = forma.getCorreoAtn4e()) != null && sTmp.length() != 0)
            doRow.setCorreoAtn(sTmp);
        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
    InvoiceSystemDAO.update((InvoiceSystemDO)doRow, (InvoiceSystemDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatFacturaSistemaForm forma = (CatFacturaSistemaForm)form;
        InvoiceSystemDO doRow = new InvoiceSystemDO();

        String sTmp = null;
        if ((sTmp = forma.getNombreEmpresa4e()) != null && sTmp.length() != 0)
            doRow.setNombreEmpresa(sTmp);
        if ((sTmp = forma.getCorreoAtn4e()) != null && sTmp.length() != 0)
            doRow.setCorreoAtn(sTmp);
        if ((sTmp = forma.getCompanyAddress4e()) != null && sTmp.length() != 0)
            doRow.setCompanyAddress(sTmp);
        if ((sTmp = forma.getCompanyStreet4e()) != null && sTmp.length() != 0)
            doRow.setCompanyStreet(sTmp);
        if ((sTmp = forma.getCompanyExtNum4e()) != null && sTmp.length() != 0)
            doRow.setCompanyExtNumber(sTmp);
        if ((sTmp = forma.getCompanyExtNumCol4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setCompanyExtNumCol(sTmp);
        if ((sTmp = forma.getCompanyResidZone4e()) != null && sTmp.length() != 0)
            doRow.setCompanyRezidZone(sTmp);
        if ((sTmp = forma.getExecuteCity4e()) != null && sTmp.length() != 0)
            doRow.setExecuteCity(sTmp);
        if ((sTmp = forma.getCompanyState4e()) != null && sTmp.length() != 0)
            doRow.setCompanyState(sTmp);
        if ((sTmp = forma.getCompanyCountry4e()) != null && sTmp.length() != 0)
            doRow.setCompanyCountry(sTmp);
        if ((sTmp = forma.getCompanyCP4e()) != null && sTmp.length() != 0)
        {
            doRow.setCompanyCp("C.P. "+sTmp);
            doRow.setCompanyCp2(sTmp);
        }
        if ((sTmp = forma.getRFCCompany4e()) != null && sTmp.length() != 0)
            doRow.setRfcCompany(sTmp);
        if ((sTmp = forma.getCompanyEmergency4e()) != null && sTmp.length() != 0)
            doRow.setCompanyEmergency("TEL. "+sTmp);
        if ((sTmp = forma.getCompanyTel4e()) != null && sTmp.length() != 0)
            doRow.setCompanyTel("TEL. "+sTmp);
        if ((sTmp = forma.getCedulaImagePath4e()) != null && sTmp.length() != 0)
            doRow.setCedulaImagePath(sTmp);
        if ((sTmp = forma.getLogoImagePath4e()) != null && sTmp.length() != 0)
            doRow.setLogoImagePath(sTmp);
        if ((sTmp = forma.getInsysDescription4e()) != null && sTmp.length() != 0)
            doRow.setInsysDescription(sTmp);
        if ((sTmp = forma.getNomUbicacionSist4e()) != null && sTmp.length() != 0)
            doRow.setNomUbicacionSist(sTmp);
        if ((sTmp = forma.getBankReference4e()) != null && sTmp.length() != 0)
            doRow.setBankReference("REF: "+sTmp);
        if ((sTmp = forma.getInsysStatus4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setInsysStatus(sTmp);
        if ((sTmp = forma.getInvoiceMessage4e()) != null && sTmp.length() != 0)
            doRow.setInvoiceMessage1(sTmp);
        if ((sTmp = forma.getRegimenSat4e()) != null && sTmp.length() != 0)
            doRow.setRegimenSat(sTmp);
        if ((sTmp = forma.getCompanySlogan4e()) != null && sTmp.length() != 0)
            doRow.setCompanySlogan(sTmp);
        if ((sTmp = forma.getSubLocation4e()) != null && sTmp.length() != 0)
            doRow.setSubLocation(sTmp);
        if ((sTmp = forma.getOpcionPagoPath4e()) != null && sTmp.length() != 0)
            doRow.setOpcionPagoPath(sTmp);
        return doRow;
        
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        InvoiceSystemDO doRow = new InvoiceSystemDO();
        CatFacturaSistemaForm forma = (CatFacturaSistemaForm)form;
        doRow.setInsysId(Long.parseLong(forma.getInsysId()));
         
        return doRow;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        
        return 0;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = InvoiceSystemDAO.getDatos((InvoiceSystemVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatFacturaSistemaForm forma = (CatFacturaSistemaForm)form;
       InvoiceSystemVO doRow = new InvoiceSystemVO();

        String sTmp = null;
        
        if ((sTmp = forma.getNombreEmpresa()) != null && sTmp.length() != 0)
            doRow.setNombreEmpresa(sTmp);
        if ((sTmp = forma.getCorreoAtn()) != null && sTmp.length() != 0)
            doRow.setCorreoAtn(sTmp);
        if ((sTmp = forma.getCompanyAddress()) != null && sTmp.length() != 0)
            doRow.setCompanyAddress(sTmp);
        if ((sTmp = forma.getCompanyStreet()) != null && sTmp.length() != 0)
            doRow.setCompanyStreet(sTmp);
        if ((sTmp = forma.getCompanyExtNum()) != null && sTmp.length() != 0)
            doRow.setCompanyExtNumber(sTmp);
        if ((sTmp = forma.getCompanyExtNumCol()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setCompanyExtNumCol(sTmp);
        if ((sTmp = forma.getCompanyResidZone()) != null && sTmp.length() != 0)
            doRow.setCompanyRezidZone(sTmp);
        if ((sTmp = forma.getExecuteCity()) != null && sTmp.length() != 0)
            doRow.setExecuteCity(sTmp);
        if ((sTmp = forma.getCompanyState()) != null && sTmp.length() != 0)
            doRow.setCompanyState(sTmp);
        if ((sTmp = forma.getCompanyCountry()) != null && sTmp.length() != 0)
            doRow.setCompanyCountry(sTmp);
        if ((sTmp = forma.getCompanyCP()) != null && sTmp.length() != 0)
            doRow.setCompanyCp(sTmp);
        if ((sTmp = forma.getRFCCompany()) != null && sTmp.length() != 0)
            doRow.setRfcCompany(sTmp);
        if ((sTmp = forma.getCompanyEmergency()) != null && sTmp.length() != 0)
            doRow.setCompanyEmergency(sTmp);
        if ((sTmp = forma.getCompanyTel()) != null && sTmp.length() != 0)
            doRow.setCompanyTel(sTmp);
        if ((sTmp = forma.getCedulaImagePath()) != null && sTmp.length() != 0)
            doRow.setCedulaImagePath(sTmp);
        if ((sTmp = forma.getLogoImagePath()) != null && sTmp.length() != 0)
            doRow.setLogoImagePath(sTmp);
        if ((sTmp = forma.getInsysDescription()) != null && sTmp.length() != 0)
            doRow.setInsysDescription(sTmp);
        if ((sTmp = forma.getNomUbicacionSist()) != null && sTmp.length() != 0)
            doRow.setNomUbicacionSist(sTmp);
        if ((sTmp = forma.getBankReference()) != null && sTmp.length() != 0)
            doRow.setBankReference(sTmp);
        if ((sTmp = forma.getInsysStatus()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setInsysStatus(sTmp);
      
        return doRow;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
       
            if (sesion.getAttribute("status") == null) {
                List lTmp = InvoiceSystemDAO.getStatus();
                lTmp.add(0,new ComboBean("-1", ""));
                sesion.setAttribute("status", 
                                    (Object)lTmp);
            }
            
            if (sesion.getAttribute("orientacion") == null) {
                List lTmp = InvoiceSystemDAO.getOrientacion();
                lTmp.add(0,new ComboBean("-1", ""));
                sesion.setAttribute("orientacion", 
                                    (Object)lTmp);
            }
            
        if (sesion.getAttribute("statusEdit") == null) {
            List lTmp = InvoiceSystemDAO.getStatus();
            sesion.setAttribute("statusEdit", 
                                (Object)lTmp);
        }
        
        if (sesion.getAttribute("orientacionEdit") == null) {
            List lTmp = InvoiceSystemDAO.getOrientacion();
            sesion.setAttribute("orientacionEdit", 
                                (Object)lTmp);
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        // con el nombre de la clase buscamos en 
        user.getPermisos(UserAction.class.getSimpleName());
        return true;
    }

}
