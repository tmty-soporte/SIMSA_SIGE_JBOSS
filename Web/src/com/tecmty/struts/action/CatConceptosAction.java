package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatBillingTypeDO;
import com.tecmty.db.bean.CatCFDIProdDO;
import com.tecmty.db.bean.CatCFDIUnitCveDO;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.CatConceptUnitDO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatConceptsGroupsDO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.dao.CatBillingTypeDAO;
import com.tecmty.db.dao.CatCFDIProdDAO;
import com.tecmty.db.dao.CatCFDIUnitCveDAO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.CatConceptsGroupsDAO;
import com.tecmty.struts.form.CatConceptosForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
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

import org.json.simple.JSONObject;


public class CatConceptosAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatConceptosAction.class);
   
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response,
                           
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        boolean isAjax = false;
        CatConceptosForm fConceptos = (CatConceptosForm)form;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if ("self.edit".equals(forma.getAxn())) {
             sRet = "replicarRow";
        }        
        if("axnajax".equals(forma.getAxn())) {
            sRet = "ajax" ;
            forma.setAxn("buscaServ");
            isAjax = true;
            
        }
            if("buscaServ".equals(forma.getAxn())) {
                System.out.println(fConceptos.getCondicion());
                try { 
                    JSONObject resultJSON = new JSONObject();
                if("4e".equals(fConceptos.getCondicion())){
                    List lTmp = CatCFDIProdDAO.getProdCveSearch(fConceptos.getCadena()); 
                    resultJSON.put( "tipo", "edicion");
                    resultJSON.put( "hashMap", lTmp);
                    request.setAttribute( "resultado" , resultJSON.toJSONString() );
                }else if("4i".equals(fConceptos.getCondicion())){
                    if(fConceptos.getCadena()==null){
                        List lTmp = CatCFDIProdDAO.getProdCveName(null); 
                        resultJSON.put( "hashMap", lTmp);
                        request.setAttribute( "resultado" , resultJSON.toJSONString() );
                    }
                    else if(fConceptos.getCadena()!=""){
                    List lTmp = CatCFDIProdDAO.getProdCveNameSearch(fConceptos.getCadena());
                    resultJSON.put( "hashMap", lTmp);
                    request.setAttribute( "resultado" , resultJSON.toJSONString() );
                    }
                }
                   
                }
                catch (Exception e) {
           
                    log.debug("Error buscar: " + e.getMessage());
                }
            
            } 
        if ("self.insert".equals(forma.getAxn())) {
            
            String concepto = fConceptos.getConIdReplicar();
            List conceptos = new ArrayList();
            try {
                long lValida = 
                    CatConceptsDAO.getValidaConceptos(Long.parseLong(concepto));
                if (lValida == 0) {
                    request.setAttribute("CatConceptosValidacion", 
                                         Constants.CAT_CONCEPTOS_CONCEPTOEXISTENTE);
                }

                else {
                    String periodo = CatConceptsDAO.getPERIODCONCEPTO();
                    long periodoAnterior = 0;
                    log.debug("periodo4 " + periodo.charAt(4));
                    log.debug("periodo5 " + periodo.charAt(5));
                    log.debug("periodo " + periodo);
                    if (periodo.charAt(4) == '1' && periodo.charAt(5) < '3')
                        periodoAnterior = Long.parseLong(periodo) - 1;
                    if (periodo.charAt(4) == '0' && periodo.charAt(5) > '0')
                        periodoAnterior = Long.parseLong(periodo) - 1;
                    if (periodo.charAt(4) == '0' && periodo.charAt(5) == '1')
                        periodoAnterior = Long.parseLong(periodo) - 89;
                    log.debug("periodoAnterior " + periodoAnterior);
                    List tarifas = new ArrayList();
                    tarifas = CatConceptsDAO.getTarifas();

                    for (Iterator it = tarifas.iterator(); it.hasNext(); ) {
                        CatRatesDO doTmp = (CatRatesDO)it.next();
                        CatConceptPriceDO doRow = new CatConceptPriceDO();
                        CatConceptPriceDO doRow2 = new CatConceptPriceDO();
                        doRow.setConId(Long.parseLong(concepto));
                        doRow.setRteId(doTmp.getRteId());
                        doRow.setRanId(Constants.RANGO_UNICO_CAT_RANGES);
                        doRow.setCcpPrice(Double.parseDouble(fConceptos.getPrecioReplicar()));
                        doRow.setCcpPercentTax1(doTmp.getRtePercentFEETax());
                        doRow.setCcpPercentTax2(Constants.DEFAULT_0);
                        doRow.setCcpPercentTax3(Constants.DEFAULT_0);
                        doRow.setCcpTerm(Constants.PLAZOS_DEFAULT);
                        doRow.setCcpFlagTerm(Constants.FLAG_PLAZOS);
                        doRow.setCcpFlagDiscount(Constants.FLAG_DESCUENTOS);
                        doRow.setCcpFlagPrice(Constants.FLAG_PRECIOS);
                        doRow.setCcpFlagQuantity(Constants.FLAG_CANTIDAD);
                        doRow.setCcpFlagMinimum(Constants.FLAG_MINIMO);
                        doRow.setCccPeriod(periodo);

                        doRow2.setConId(Long.parseLong(concepto));
                        doRow2.setRteId(doTmp.getRteId());
                        doRow2.setRanId(Constants.RANGO_UNICO_CAT_RANGES);
                        doRow2.setCcpPrice(Double.parseDouble(fConceptos.getPrecioReplicar()));
                        doRow2.setCcpPercentTax1(doTmp.getRtePercentFEETax());
                        doRow2.setCcpPercentTax2(Constants.DEFAULT_0);
                        doRow2.setCcpPercentTax3(Constants.DEFAULT_0);
                        doRow2.setCcpTerm(Constants.PLAZOS_DEFAULT);
                        doRow2.setCcpFlagTerm(Constants.FLAG_PLAZOS);
                        doRow2.setCcpFlagDiscount(Constants.FLAG_DESCUENTOS);
                        doRow2.setCcpFlagPrice(Constants.FLAG_PRECIOS);
                        doRow2.setCcpFlagQuantity(Constants.FLAG_CANTIDAD);
                        doRow2.setCcpFlagMinimum(Constants.FLAG_MINIMO);
                        doRow2.setCccPeriod(Long.toString(periodoAnterior));

                        conceptos.add(doRow);
                        conceptos.add(doRow2);

                    }

                    ActionErrors aes = getErrors(request);
                    Connection con = null;
                    try {
                        con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                        CatConceptsDAO.insertMany(conceptos, con);
                        con.commit();
                        sRet = "find";
                    } catch (SQLException e) {
                        log.error("ERROR " + e.getMessage());
                        aes.add("CatConceptos.insercionerror", 
                                new ActionMessage("CatConceptos.insercionerror"));
                        saveErrors(request, aes);
                        request.setAttribute("CatConceptos.insercionerror", 
                                             "OK");
                        try {
                            con.rollback();
                        } catch (SQLException f) {
                            log.error(f.getMessage());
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
            } catch (SQLException e) {
                log.error(e.getMessage());
            }

            try {
                List regs = find(buildFilterForFind(forma, request), null);
                HttpSession sesion = request.getSession();
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } catch (SCAException e) {
                log.error(e.getMessage());
            }
            sRet = "success";
        }
        return sRet;

    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatConceptsDAO.insert((CatConceptsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatConceptsDO doRow = new CatConceptsDO();
                CatConceptsDO doFilter = (CatConceptsDO)it.next();
                doRow.setConStatus("INACTIVO");
                iRet = CatConceptsDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatConceptsDAO.update((CatConceptsDO)doRow, (CatConceptsDO)doFilter, 
                      conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)CatConceptsDAO.select((CatConceptsDO)doFilter, (CatConceptsDO)null, 
                                                      conGlobal).get(0);
         
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        List lRet = null;
        try {
            lRet = 
CatConceptsDAO.getCongDescription(doFilter, "cc.cong_id,cc.con_Description");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatConceptosForm forma = (CatConceptosForm)form;
        CatConceptsDO doRow = new CatConceptsDO();

        String sTmp = null;
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCongId4e()) != null && sTmp.length() != 0)
            doRow.setCongId(Long.parseLong(sTmp));
        if ((sTmp = forma.getConStatus4e()) != null && sTmp.length() != 0)
            doRow.setConStatus(sTmp);
        if ((sTmp = forma.getConDescription4e()) != null && sTmp.length() != 0)
            doRow.setConDescription(sTmp);
        if ((sTmp = forma.getFacturaPorBloque4e()) != null && sTmp.length() != 0)
            doRow.setBillingBlockFlag(Long.parseLong(sTmp));   
        if ((sTmp = forma.getUnitId4e()) != null && sTmp.length() != 0)
              doRow.setUnitId(Long.parseLong(sTmp)); 
              
        if ((sTmp = forma.getUnitCveName()) != null && !sTmp.equals("-1"))
            doRow.setUnitCve(sTmp);
            
        if ((sTmp = forma.getServiceId4e()) != null && !sTmp.equals("-1"))
            doRow.setProdServCve(sTmp);
            
        doRow.setConIncrementalPrice(Long.parseLong(forma.getIncrementalPrice4e()));
        doRow.setConTypeCharching(Long.parseLong(forma.getConTypeCharching4e()));
        doRow.setConType(Long.parseLong(forma.getConType4e()));

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatConceptsDO doFilter = new CatConceptsDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            //doFilter.setClnId(Long.parseLong(ids[i])); Esta linea se omitió
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatConceptosForm forma = (CatConceptosForm)form;
        CatConceptsDO doRow = new CatConceptsDO();

        String sTmp = null;
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCongId4e()) != null && !sTmp.equals("-1"))
            doRow.setCongId(Long.parseLong(sTmp));
        if ((sTmp = forma.getConDescription4e()) != null && sTmp.length() != 0)
            doRow.setConDescription(sTmp);
        if ((sTmp = forma.getConStatus4e()) != null && sTmp.length() != 0)
            doRow.setConStatus(sTmp);
        if ((sTmp = forma.getFacturaPorBloque4e()) != null && sTmp.length() != 0)
            doRow.setBillingBlockFlag(Long.parseLong(sTmp));   
        if ((sTmp = forma.getUnitId4e()) != null && sTmp.length() != 0)
            doRow.setUnitId(Long.parseLong(sTmp));
            
        if ((sTmp = forma.getUnitCveName()) != null && !sTmp.equals("-1"))
            doRow.setUnitCve(sTmp);
            
        if ((sTmp = forma.getServiceId4e()) != null && !sTmp.equals("-1"))
            doRow.setProdServCve(sTmp);
            
        doRow.setConIncrementalPrice(Long.parseLong(forma.getIncrementalPrice4e()));
        doRow.setConTypeCharching(Long.parseLong(forma.getConTypeCharching4e()));
        doRow.setConType(Long.parseLong(forma.getConType4e()));
        return doRow;
        
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatConceptsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatConceptsDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }


    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatConceptsDO doRow = new CatConceptsDO();
        CatConceptosForm forma = (CatConceptosForm)form;
        doRow.setConId(Long.parseLong(forma.getConId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatConceptsDO doRow = (CatConceptsDO)sourceDO;
        CatConceptosForm forma = (CatConceptosForm)form;
        forma.setConId4e("" + doRow.getConId());
        forma.setCongId4e("" + doRow.getCongId());
        forma.setConDescription4e(doRow.getConDescription());
        forma.setConStatus4e(doRow.getConStatus());
        forma.setCheckincrementalPrice4e(Long.toString(doRow.getConIncrementalPrice()));
        forma.setConTypeCharching4e(Long.toString(doRow.getConTypeCharching()));
        forma.setConType4e(Long.toString(doRow.getConType()));
        forma.setFacturaPorBloque4e(Long.toString(doRow.getBillingBlockFlag()));
        forma.setUnitId4e(Long.toString(doRow.getUnitId()));
        forma.setUnitCveName(doRow.getUnitCve());
        forma.setServiceId4e(doRow.getProdServCve());
        
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("catconceptos.tipoStatus") == null)
                sesion.setAttribute("catconceptos.tipoStatus", 
                                    (Object)Constants.getEstadosTACIN());
            if (sesion.getAttribute("catconceptos.tipoStatusEdit") == null)
                sesion.setAttribute("catconceptos.tipoStatusEdit", 
                                    (Object)Constants.getEstadosACIN());

            if (sesion.getAttribute("congId.INS") == null) {
                CatConceptsGroupsDO doOrder = new CatConceptsGroupsDO();
                doOrder.setCongId(0);
                List lTmp = 
                    CatConceptsGroupsDAO.select((CatConceptsGroupsDO)null, 
                                                doOrder, null);
                CatConceptsGroupsDO dotmp = new CatConceptsGroupsDO();
                dotmp.setCongId(-1);
                dotmp.setCongPriority(-1);
                dotmp.setCongDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("congId.INS", (Object)lTmp);
            }
            if (sesion.getAttribute("congId.EDIT") == null) {
                CatConceptsGroupsDO doOrder = new CatConceptsGroupsDO();
                doOrder.setCongId(0);
                List lTmp = 
                    CatConceptsGroupsDAO.select((CatConceptsGroupsDO)null, 
                                                doOrder, null);
                sesion.setAttribute("congId.EDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("catconceptos.conTypeCharchingEDIT") == 
                null) {
                List lTmp = Constants.getConTypeCharching();
                sesion.setAttribute("catconceptos.conTypeCharchingEDIT", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("catconceptos.conTypeEDIT") == null) {
                List lTmp = Constants.getConType();
                sesion.setAttribute("catconceptos.conTypeEDIT", (Object)lTmp);
            }
           
           //Shamir combo nuevo 
            if(sesion.getAttribute("unit.description")==null){
                List lTmp = CatConceptsDAO.getUnitDescription(null);
                CatConceptsDO doTmp = new CatConceptsDO();
                doTmp.setUnitId(-1);
                doTmp.setConDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("unit.description", lTmp);
            }
            
        
            
            if(sesion.getAttribute("unit.descriptionedit")==null){
                            List lTmp = CatConceptsDAO.getUnitDescriptionB(null);
                            CatConceptUnitDO doTmp = new CatConceptUnitDO();
                            doTmp.setUnitId(-1);
                            doTmp.setUnitDescription("");
                            lTmp.add(0, doTmp);
                            sesion.setAttribute("unit.descriptionedit", lTmp);
                        }  
        
            if(sesion.getAttribute("catconceptos.nombreClaveEdit")==null){
                            List lTmp = CatCFDIUnitCveDAO.getUnitCveName(null);
                            System.out.println(lTmp.get(0));
                            CatCFDIUnitCveDO doTmp = new CatCFDIUnitCveDO();
                            doTmp.setUnitCve("-1");
                            doTmp.setUnitCveName ("");
                            lTmp.add(0, doTmp);
                            sesion.setAttribute("catconceptos.nombreClaveEdit", lTmp);
                        }  
                        
            if(sesion.getAttribute("catconceptos.nombreProdServEdit")==null){
                            List lTmp = CatCFDIProdDAO.getProdCveName(null);
                            CatCFDIProdDO doTmp = new CatCFDIProdDO();
                            doTmp.setProdCve(-1);
                            doTmp.setProdDescription ("");
                            lTmp.add(0, doTmp);
                            sesion.setAttribute("catconceptos.nombreProdServEdit", lTmp);
                        }
            
            /*
            if(sesion.getAttribute("unit.description")==null){
                            List lTmp = CatConceptsDAO.getUnitDescription(null);
                            CatConceptUnitDO doTmp = new CatConceptUnitDO();
                            doTmp.setUnitId(-1);
                            doTmp.setUnitDescription("");
                            lTmp.add(0, doTmp);
                            sesion.setAttribute("unit.description", lTmp);
                        }
            */
           if (sesion.getAttribute("catconceptos.bloque") == null)
               sesion.setAttribute("catconceptos.bloque", 
                                   (Object)Constants.getEstadosT12());
            
            
            
            
            //ESTE IF ES PARA EVITAR QUE CADA VEZ QUE SE EJECUTA UNA ACCION MANDAR LLAMAR A CONSULTAS
            //QUE PODRIAN SER INECESARIAS
            //if (sesion.getAttribute("catprecioconcepto.concepto") == null) {
            List lTmp = CatConceptsDAO.getComboConceptos();
            sesion.setAttribute("catconceptos.concepto", (Object)lTmp);
            //}
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatConceptosForm forma = (CatConceptosForm)form;
        CatConceptsDO doRow = new CatConceptsDO();

        String sTmp = null;
        if ((sTmp = forma.getCongId()) != null && !sTmp.equals("-1"))
            doRow.setCongId(Long.parseLong(forma.getCongId()));
        if ((sTmp = forma.getConDescription()) != null && sTmp.length() != 0)
            doRow.setConDescription(sTmp);
        if ((sTmp = forma.getConStatus()) != null && sTmp.length() != 1 && 
            !sTmp.equals("-1"))
            doRow.setConStatus(sTmp);
        if ((sTmp = forma.getBillingBlockFlag()) != null && !sTmp.equals("-1"))  
            doRow.setBillingBlockFlag(Long.parseLong(forma.getBillingBlockFlag()));
        if ((sTmp = forma.getUnitId()) != null && !sTmp.equals("-1"))  
            doRow.setUnitId(Long.parseLong(forma.getUnitId()));      
        return doRow;
    }


}
