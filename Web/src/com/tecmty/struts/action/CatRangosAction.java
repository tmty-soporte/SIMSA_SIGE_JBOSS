package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatBillingTypeDO;
import com.tecmty.db.bean.CatRangesDO;
import com.tecmty.db.bean.CatRangesVO;
import com.tecmty.db.dao.CatBillingTypeDAO;
import com.tecmty.db.dao.CatRangesDAO;
import com.tecmty.struts.form.CatRangosForm;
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
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatRangosAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try{
            iRet= CatRangesDAO.insert((CatRangesDO)doRow,conGlobal);
        }catch(SQLException e){
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatRangesDO doRow = new CatRangesDO();
                CatRangesDO doFilter = (CatRangesDO)it.next();
                doRow.setRanStatus(Constants.INACTIV);
                iRet = CatRangesDAO.update(doRow, doFilter, conGlobal);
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
        CatRangesDAO.update((CatRangesDO)doRow, (CatRangesDO)doFilter,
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
                    (DataObject)CatRangesDAO.select((CatRangesDO)doFilter, 
                                                       (CatRangesDO)null, 
                                                       conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
        }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try{
            lRet= CatRangesDAO.getRanges((CatRangesVO)doFilter);
        }catch(SQLException e){
            throw new SCAException(e);
        }
        
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatRangesDO doRow = new CatRangesDO();
        CatRangosForm forma = (CatRangosForm)form;
        
        String sTmp = null;
        if((sTmp = forma.getRanMinVal4e())!= null && sTmp.length() != 0)
            doRow.setRanMinVal(Double.parseDouble(sTmp));
        if((sTmp = forma.getRanMaxVal4e())!= null && sTmp.length() != 0)
            doRow.setRanMaxVal(Double.parseDouble(sTmp));
        if((sTmp = forma.getRanDescription4e())!= null && sTmp.length() != 0)
            doRow.setRanDescription(sTmp);
        if((sTmp = forma.getRanStatus4e())!= null && sTmp.length()!= 0 )
            doRow.setRanStatus(sTmp);
        if((sTmp = forma.getBillingTypeId4e())!= null && sTmp.length()!= 0 )
            doRow.setBillingTypeId(Long.parseLong( sTmp ) );
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatRangesDO doRow = new CatRangesDO();
        CatRangosForm forma =(CatRangosForm)form;
        String sTmp = null;

        if((sTmp = forma.getRanMinVal4e())!= null && sTmp.length() != 0)
            doRow.setRanMinVal(Double.parseDouble(sTmp));
        if((sTmp = forma.getRanMaxVal4e())!= null && sTmp.length() != 0)
            doRow.setRanMaxVal(Double.parseDouble(sTmp));
        if((sTmp = forma.getRanDescription4e())!= null && sTmp.length() != 0)
            doRow.setRanDescription(sTmp);
        if((sTmp = forma.getRanStatus4e())!= null && sTmp.length()!= 0 )
            doRow.setRanStatus(sTmp);
        if((sTmp = forma.getBillingTypeId4e())!= null && sTmp.length()!= 0 )
            doRow.setBillingTypeId(Long.parseLong( sTmp ) );
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatRangesDO doFilter = new CatRangesDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
        }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) { 
        CatRangosForm forma = (CatRangosForm)form;       
        CatRangesVO doRow = new CatRangesVO();
        
        String sTmp = null;
        
        if((sTmp = forma.getRanMinVal())!= null && sTmp.length()!=0 ){
            doRow.setRanMinVal(Double.parseDouble(sTmp));
            doRow.setMinValue("SI");
        }
        if((sTmp = forma.getRanMaxVal())!= null && sTmp.length()!=0){
            doRow.setRanMaxVal(Double.parseDouble(sTmp));
            doRow.setMaxValue("SI");
        }
        if((sTmp = forma.getRanDescription())!= null && sTmp.length()!=0)
            doRow.setRanDescription(sTmp);
        if((sTmp = forma.getRanStatus())!= null && sTmp.length()!= 0 && !Constants.TODO.equals(sTmp))
            doRow.setRanStatus(sTmp);
        if((sTmp = forma.getBillingTypeId())!= null && sTmp.length()!= 0 )
            doRow.setBillingTypeId(Long.parseLong( sTmp ) );
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatRangesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatRangesDO();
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
        CatRangesDO doRow = new CatRangesDO();
        CatRangosForm forma = (CatRangosForm)form;
        doRow.setRanId(Long.parseLong(forma.getRanId()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatRangesDO doRow = (CatRangesDO)sourceDO;
        CatRangosForm forma = (CatRangosForm)form;
        forma.setRanId(Long.toString(doRow.getRanId()));
        forma.setRanMinVal4e(Double.toString(doRow.getRanMinVal()));
        forma.setRanMaxVal4e(Double.toString(doRow.getRanMaxVal()));
        forma.setRanDescription4e(doRow.getRanDescription());
        forma.setRanStatus4e(doRow.getRanStatus());
        forma.setBillingTypeId4e( String.valueOf( doRow.getBillingTypeId() ) );
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if(sesion.getAttribute("rangos")==null)
            sesion.setAttribute("rangos",(Object)Constants.getEstadosTACIN());
        try{
            if(sesion.getAttribute("tipoFacturacion.find")==null){
                List lTmp = CatBillingTypeDAO.getTipoFacturacion(null);
                CatBillingTypeDO doTmp = new CatBillingTypeDO();
                doTmp.setBillingTypeId(-1);
                doTmp.setBillingTypeDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("tipoFacturacion.find", lTmp);
            }
            if(sesion.getAttribute("tipoFacturacion.edit")==null){
                List lTmp = CatBillingTypeDAO.getTipoFacturacion(null);
                CatBillingTypeDO doTmp = new CatBillingTypeDO();
                sesion.setAttribute("tipoFacturacion.edit", lTmp);
            }
        }catch(SQLException e){
            log.error("Error al obtener los combos: " + e.getMessage());
        }
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}
