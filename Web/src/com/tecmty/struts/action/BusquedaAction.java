package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.CatConceptsVO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.MetersVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.db.dao.MetersDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.struts.form.BusquedaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class BusquedaAction extends ActionBase{
    private static Log log = LogFactory.getLog(BusquedaAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException,SCAException {
        String sRet = "success";
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        BusquedaForm forma = (BusquedaForm)form;
        int pgSize = us.getPageSize();
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
        
            forma.setOpciones("2");
            forma.setAxn("");
            sRet = "success";
        }
        
        if(forma.getAxn().equals("cambioBusqueda")){
             pager.setPager(null);
             pager.setPageSize(1);
         
         pager.setPager(null);
                forma.setOpciones(forma.getOpcion());
                forma.reset(mapping,request); 
                 sRet="success";
        }
        
        if ("findCuenta".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda

                List regs = findCuenta(buildFilterForFindCuenta(forma), null);
                    pager.setPager(regs);
                    pager.setPageSize(pgSize);
        
        }

        if ("findCliente".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
                List regs = findCliente(buildFilterForFindCliente(forma), null);
                pager.setPager(regs);
                pager.setPageSize(pgSize);
        }
        
        if ("findMedidor".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
                List regs = findMedidor(buildFilterForFindMedidor(forma), null);
                pager.setPager(regs);
                pager.setPageSize(pgSize);
        }
        
        if ("findConcepto".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
                List regs = findConcepto(buildFilterForFindConcepto(forma), null);
                pager.setPager(regs);
                pager.setPageSize(pgSize);
        }
     
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        form.getAxn();
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
                        return null;
                        }
                        
    protected List findCuenta(DataObject doFilter, Connection conGlobal) throws SCAException {

        List lRet = null;
        try {
            lRet = AccountsDAO.getVO(doFilter, "acc_id");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected List findCliente(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        List lRet = null;
        try {
            ClientsDO doOrder = new ClientsDO();
            doOrder.setClnId(0);
            lRet = ClientsDAO.select((ClientsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
        }
        
    protected List findMedidor(DataObject doFilter, Connection conGlobal) throws SCAException {

        List lRet = null;
        lRet = MetersDAO.selectMetersVO((MetersVO)doFilter, "met_id");
        return lRet;
        
    }

    protected List findConcepto(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        List lRet = null;
        try {
            lRet = CatConceptsDAO.getConceptsProducts(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
        }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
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
        if (sesion.getAttribute("diametrosInsert.DMTID") == null) {
            CatDiameterDO doOrder = new CatDiameterDO();
            CatDiameterDO doFilter = new CatDiameterDO();
            doOrder.setDmtValue(0);
            doFilter.setDmtStatus(Constants.ACTIV);
            List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);   
            CatDiameterDO dotmp = new CatDiameterDO();
            dotmp.setDmtId(-1);
            dotmp.setDmtDescription("");
            lTmp.add(0, dotmp);
            sesion.setAttribute("diametrosInsert.DMTID", (Object)lTmp);
            
        }
        
        if (sesion.getAttribute("marcasInsert.MBRID") == null) {
            CatMetersBrandsDO doOrder = new CatMetersBrandsDO();
            CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
            doOrder.setMbrDescription("");
            doFilter.setMbrStatus(Constants.ACTIV);
            List lTmp = CatMetersBrandDAO.select(doFilter, doOrder, null);
            CatMetersBrandsDO dotmp = new CatMetersBrandsDO();
            dotmp.setMbrId(-1);
            dotmp.setMbrDescription("");
            lTmp.add(0, dotmp);
            sesion.setAttribute("marcasInsert.MBRID", (Object)lTmp);
        }
        if (sesion.getAttribute("tiposInsert.MTYPID") == null) {
            CatMeterTypesDO doOrder = new CatMeterTypesDO();
            CatMeterTypesDO doFilter = new CatMeterTypesDO();
            doOrder.setMtypDescription("");
            List lTmp = CatMeterTypesDAO.select(doFilter, doOrder, null);
            CatMeterTypesDO dotmp = new CatMeterTypesDO();
            dotmp.setMtypId(-1);
            dotmp.setMtypDescription("");
            lTmp.add(0, dotmp);
            sesion.setAttribute("tiposInsert.MTYPID", (Object)lTmp);
        }
        if (sesion.getAttribute("estatusMedidores") == null) {
            List lTmp = MicromedicionMngr.getEstatusMedidores();
            lTmp.add(0, new ComboBean("-1", ""));
            sesion.setAttribute("estatusMedidores", (Object)lTmp);
        }
        if (sesion.getAttribute("subsistemaHA") == null) {

            SubsystemDO doOrder = new SubsystemDO();
            doOrder.setSubId(0);
            List lTmp = 
                SubsystemDAO.select((SubsystemDO)null, doOrder, null);
            SubsystemDO dotmp = new SubsystemDO();
            dotmp.setSubId(-1);
            dotmp.setSubName("");
            lTmp.add(0, dotmp);
            sesion.setAttribute("subsistemaHA", (Object)lTmp);
        }
        if (sesion.getAttribute("sectoresHA") == null) {

            SectorsDO doOrder = new SectorsDO();
            doOrder.setSecId(0);
            List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
            SectorsDO dotmp = new SectorsDO();
            dotmp.setSecId(-1);
            dotmp.setSecName("");
            lTmp.add(0, dotmp);
            sesion.setAttribute("sectoresHA", (Object)lTmp);
        }
        }
        catch (SQLException e) {
            log.error(e.getMessage());
        }
        
        
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
                                            return null;
    }
    protected DataObject buildFilterForFindCuenta(FormBase form
                                            ) throws SCAException {
        BusquedaForm forma = (BusquedaForm)form;
        String sTmp = null;     
        
        AccountsVO doRowCuenta = new AccountsVO();              
                    
            if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
                doRowCuenta.setAccId(Long.parseLong(sTmp));
            if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
                doRowCuenta.setClnId(Long.parseLong(sTmp));
            if ((sTmp = forma.getClnName()) != null && sTmp.length() != 0)
                doRowCuenta.setClnName("%" + sTmp + "%");
            if ((sTmp = forma.getClnApPat()) != null && sTmp.length() != 0)
                doRowCuenta.setClnApPat("%" + sTmp + "%");
            if ((sTmp = forma.getClnApMat()) != null && sTmp.length() != 0)
                doRowCuenta.setClnApMat("%" + sTmp + "%");
            if ((sTmp = forma.getClnDirFis()) != null && sTmp.length() != 0)
                doRowCuenta.setClnDirFis("%" + sTmp + "%");
            if ((sTmp = forma.getClnRFC()) != null && sTmp.length() != 0)
                doRowCuenta.setClnRFC("%" + sTmp + "%");
            if ((sTmp = forma.getClnCURP()) != null && sTmp.length() != 0)
                doRowCuenta.setClnCURP("%" + sTmp + "%");
            if ((sTmp = forma.getClnTel()) != null && sTmp.length() != 0)
                doRowCuenta.setClnTel("%" + sTmp + "%");
            if ((sTmp = forma.getClnTel2()) != null && sTmp.length() != 0)
                doRowCuenta.setClnTel2("%" + sTmp + "%");
            if ((sTmp = forma.getClnTelCel()) != null && sTmp.length() != 0)
                doRowCuenta.setClnTelCel("%" + sTmp + "%");
            if ((sTmp = forma.getClnEMail()) != null && sTmp.length() != 0)
                doRowCuenta.setClnEMail("%" + sTmp + "%");
            /* if ((sTmp = forma.getLotLocationNum()) != null && sTmp.length() != 0)
                doRow.setLotLocationNum("%" + sTmp + "%");*/
            
            if ((sTmp = forma.getSubsistemalupacuenta()) != null && 
                sTmp.length() != 0 && !"-1".equals(sTmp))
                doRowCuenta.setSubName(sTmp);
            
            if ((sTmp = forma.getSectorlupacuenta()) != null && 
                sTmp.length() != 0 && !"-1".equals(sTmp)) {
                long lTmp = forma.getSectorlupacuenta().length();
                if (lTmp == 1)
                    sTmp = "0" + sTmp;
                doRowCuenta.setSecName(sTmp);
            }
            if ((sTmp = forma.getManzanalupacuenta()) != null && 
                sTmp.length() != 0)
                doRowCuenta.setLotBlock(sTmp);
            if ((sTmp = forma.getLotelupacuenta()) != null && sTmp.length() != 0)
                doRowCuenta.setLotLot(sTmp);
            if ((sTmp = forma.getFraccionlupacuenta()) != null && 
                sTmp.length() != 0)
                doRowCuenta.setLotFraction(sTmp);
            if ((sTmp = forma.getLotStreet()) != null && sTmp.length() != 0)
                doRowCuenta.setLotStreet("%" + sTmp + "%");
            if ((sTmp = forma.getLotStreetNum()) != null && sTmp.length() != 0)
                doRowCuenta.setLotStreetNum("%" + sTmp + "%");
            if ((sTmp = forma.getLotZipCode()) != null && sTmp.length() != 0)
                doRowCuenta.setLotZipCode("%" + sTmp + "%");
            if ((sTmp = forma.getLotMeter()) != null && sTmp.length() != 0)
                doRowCuenta.setAccMeter("%" + sTmp + "%");

        return doRowCuenta;
    }
    
    protected DataObject buildFilterForFindCliente(FormBase form) throws SCAException {
        BusquedaForm forma = (BusquedaForm)form;
        String sTmp = null;     

            ClientsDO doRowClientes = new ClientsDO();
            
        if ((sTmp = forma.getClnId()) != null)
            doRowClientes.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnName()) != null && sTmp.length() != 0)
            doRowClientes.setClnName("%" + sTmp + "%");
        if ((sTmp = forma.getClnApPat()) != null && sTmp.length() != 0)
            doRowClientes.setClnApPat("%" + sTmp + "%");
        if ((sTmp = forma.getClnApMat()) != null && sTmp.length() != 0)
            doRowClientes.setClnApMat("%" + sTmp + "%");
        if ((sTmp = forma.getClnDirFis()) != null && sTmp.length() != 0)
            doRowClientes.setClnDirFis("%" + sTmp + "%");
        if ((sTmp = forma.getClnRFC()) != null && sTmp.length() != 0)
            doRowClientes.setClnRFC("%" + sTmp + "%");
        if ((sTmp = forma.getClnCURP()) != null && sTmp.length() != 0)
            doRowClientes.setClnCURP("%" + sTmp + "%");
        if ((sTmp = forma.getClnTel()) != null && sTmp.length() != 0)
            doRowClientes.setClnTel("%" + sTmp + "%");
        if ((sTmp = forma.getClnTel2()) != null && sTmp.length() != 0)
            doRowClientes.setClnTel2("%" + sTmp + "%");
        if ((sTmp = forma.getClnTelCel()) != null && sTmp.length() != 0)
            doRowClientes.setClnTelcel("%" + sTmp + "%");
        if ((sTmp = forma.getClnEMail()) != null && sTmp.length() != 0)
            doRowClientes.setClnEMail("%" + sTmp + "%");
        return doRowClientes;
    }
    
    protected DataObject buildFilterForFindConcepto(FormBase form) throws SCAException {
        BusquedaForm forma = (BusquedaForm)form;
        String sTmp = null;     

        CatConceptsVO doRowConceptos = new CatConceptsVO();   
        
        if ((sTmp = forma.getConDescription()) != null && sTmp.length() != 0)
                doRowConceptos.setConDescription("%" + sTmp + "%");
        doRowConceptos.setCongTypeFilter(forma.getCongTypeFilter());
        return doRowConceptos;
    }
    
    protected DataObject buildFilterForFindMedidor(FormBase form) throws SCAException {
        BusquedaForm forma = (BusquedaForm)form;
        MetersVO doRowMedidor = new MetersVO();
        String sTmp = null;
        if (forma.getMetId4e() == null)
            forma.setMetId4e("");
        doRowMedidor.setMetId(forma.getMetId4e());
        doRowMedidor.setInicialId(forma.getMetId4e());
        doRowMedidor.setFinalId("");
        doRowMedidor.setMetInvoice("");
        if ((sTmp = forma.getMbrId4e()) != null)
            doRowMedidor.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null)
            doRowMedidor.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId4e()) != null)
            doRowMedidor.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEstatus4e()) != null)
            doRowMedidor.setMtsId(Long.parseLong(sTmp));
        doRowMedidor.setMetPO(0);
        doRowMedidor.setMetInvoiceDate(null);
        //doRow.setMtsId(-2);
        return doRowMedidor;
    }
}

