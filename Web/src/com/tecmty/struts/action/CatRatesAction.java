package com.tecmty.struts.action;
import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatBillingTypeDO;
import com.tecmty.db.bean.CatRangesVO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.CatRatesVO;
import com.tecmty.db.dao.CatBillingTypeDAO;
import com.tecmty.db.dao.CatRangesDAO;
import com.tecmty.db.dao.CatRatesDAO;
import com.tecmty.struts.form.CatRatesForm;
import com.tecmty.struts.form.FormBase;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;



public class CatRatesAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatRatesAction.class);

    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
        CatRatesDO doRow = (CatRatesDO)sourceDO;
        //CatBillingTypeDO doRows  = (CatBillingTypeDO)sourceDO;
        CatRatesForm forma = (CatRatesForm)targetForm;
        forma.setId4e(Long.toString(doRow.getRteId()));
        forma.setDescripcion4e(doRow.getRteDescription());
        forma.setStatus4e(doRow.getRteStatus());
        forma.setPorcentajeRecargos4e(Long.toString(doRow.getRtePercentFEE()));
        forma.setIvaPorcentajeRecargos4e(Long.toString(doRow.getRtePercentFEETax()));
        forma.setMonthsJuridico4e(Long.toString(doRow.getRteJuridicMonths()));
        forma.setTarifaAplicableCuenta4e(Long.toString(doRow.getRteAccFlag()));
        forma.setRteCorrFact4e(Long.toString(doRow.getRteCorrectionFactor()));
        forma.setBillingTypeI(String.valueOf(doRow.getBillingTypeId()));
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)CatRatesDAO.select((CatRatesDO)doFilter, (CatRatesDO)null, 
                                                   conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatRatesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatRatesDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatRatesDAO.insert((CatRatesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatRatesForm forma = (CatRatesForm)form;
        CatRatesDO doRow = new CatRatesDO();
        String sTmp = null;
        /*if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setRteId(Long.parseLong(sTmp));*/

        if ((sTmp = forma.getDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setRteDescription(sTmp);

        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setRteStatus(sTmp);
       
             if((sTmp = forma.getBillingTypeI())!= null && sTmp.length()!= 0 )
                 doRow.setBillingTypeId(Long.parseLong( sTmp ) );
        
        if ((sTmp = forma.getMonthsJuridico4e()) !=null && sTmp.length() != 0)
            doRow.setRteJuridicMonths(Long.parseLong(sTmp));
        
        if ((sTmp = forma.getPorcentajeRecargos4e()) != null && sTmp.length() != 0)
            doRow.setRtePercentFEE(Long.parseLong(sTmp));
        
        if ((sTmp = forma.getIvaPorcentajeRecargos4e()) != null && sTmp.length() != 0)
            doRow.setRtePercentFEETax(Long.parseLong(sTmp));

        if ((sTmp = forma.getCheckTarifaAplicableCuenta4e()) != null && sTmp.length() != 0)
            doRow.setRteAccFlag(Long.parseLong(sTmp));
            
        if ((sTmp = forma.getRteCorrFact4e())  != null && sTmp.length() != 0)
            doRow.setRteCorrectionFactor(Long.parseLong(sTmp));
            
            doRow.setRtePriority(Long.parseLong(Constants.RTE_PRIORITY_DEFAULT));

        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatRatesDAO.update((CatRatesDO)doRow, (CatRatesDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatRatesForm forma = (CatRatesForm)form;
        CatRatesDO doRow = new CatRatesDO();
        String sTmp = null;
        if ((sTmp = forma.getDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setRteDescription(sTmp);

        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setRteStatus(sTmp);
       
        if((sTmp = forma.getBillingTypeI())!= null && sTmp.length()!= 0 )
        
            doRow.setBillingTypeId(Long.parseLong( sTmp ) );
        
        if ((sTmp = forma.getMonthsJuridico4e()) !=null && sTmp.length() != 0)
            doRow.setRteJuridicMonths(Long.parseLong(sTmp));
        
        if ((sTmp = forma.getPorcentajeRecargos4e()) != null && sTmp.length() != 0)
            doRow.setRtePercentFEE(Long.parseLong(sTmp));
        
        if ((sTmp = forma.getIvaPorcentajeRecargos4e()) != null && sTmp.length() != 0)
            doRow.setRtePercentFEETax(Long.parseLong(sTmp));
        
        if ((sTmp = forma.getCheckTarifaAplicableCuenta4e()) != null && sTmp.length() != 0)
            doRow.setRteAccFlag(Long.parseLong(sTmp));
        
        if ((sTmp = forma.getRteCorrFactCheck()) != null && sTmp.length() != 0)
            doRow.setRteCorrectionFactor(Long.parseLong(sTmp));
            
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        CatRatesForm forma = (CatRatesForm)form;
        CatRatesDO doRow = new CatRatesDO();
        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setRteId(Long.parseLong(sTmp));

        return doRow;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            //	        iRet = CatRatesDAO.deleteMany(doList, conGlobal);
            for (Iterator i = doList.iterator(); i.hasNext(); ) {
                CatRatesDO doFilter = (CatRatesDO)i.next();
                CatRatesDO doRow = new CatRatesDO();
                doRow.setRteStatus(Constants.INACTIV);
                iRet += 
                        CatRatesDAO.update((CatRatesDO)doRow, (CatRatesDO)doFilter, 
                                           conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatRatesDO doFilter = new CatRatesDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }


    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try{
            lRet= CatRatesDAO.getRates((CatRatesVO)doFilter);
        }catch(SQLException e){
            throw new SCAException(e);
        }
        
        return lRet;
    }



/*
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        List lRet = null;
        try {
            CatRatesDO doOrder = new CatRatesDO();
            doOrder.setRteId(0);
            lRet = CatRatesDAO.select((CatRatesDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
*/
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatRatesForm forma = (CatRatesForm)form;
        CatRatesVO doRow = new CatRatesVO();
        //CatBillingTypeDO doRows = new CatBillingTypeDO();
        String sTmp = null;
        if ((sTmp = forma.getId()) != null && sTmp.length() != 0)
            doRow.setRteId(Long.parseLong(sTmp));

        if ((sTmp = forma.getDescripcion()) != null && sTmp.length() != 0)
            doRow.setRteDescription(sTmp);

        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && !Constants.TODO.equals(sTmp))
            doRow.setRteStatus(sTmp);

        if((sTmp = forma.getBillingTypeId())!= null && sTmp.length()!= 0 )
            doRow.setBillingTypeId(Long.parseLong( sTmp ) );
        
        if ((sTmp = forma.getMonthsJuridico()) !=null && sTmp.length() != 0)
        {
            doRow.setRteJuridicMonths(Double.parseDouble(sTmp));
            doRow.setMesMax("SI"); 
        }
        if ((sTmp = forma.getPorcentajeRecargos()) != null && sTmp.length() != 0){
            doRow.setRtePercentFEE(Double.parseDouble(sTmp));
            doRow.setPorRec("SI");
            }
        if ((sTmp = forma.getIvaPorcentajeRecargos()) != null && sTmp.length() != 0){
            doRow.setRtePercentFEETax(Double.parseDouble(sTmp));
            doRow.setIvaRec("SI");
        }
        if ((sTmp = forma.getTarifaAplicableCuenta()) != null && sTmp.length() != 0 && !"-1".equals(sTmp) && !" ".equals(sTmp)){
            if(Constants.SI.equals(sTmp))
                doRow.setRteAccFlag(1);
            else
                doRow.setRteAccFlag(0);
        }
        
        if ((sTmp = forma.getRteCorrFact()) != null && sTmp.length() != 0 && !"-1".equals(sTmp) && !" ".equals(sTmp)){
            if(Constants.SI.equals(sTmp))
                doRow.setRteCorrectionFactor(1);
            else
                doRow.setRteCorrectionFactor(0);
        }
            
        return doRow;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        if (sesion != null) {
            if (sesion.getAttribute("catratesEdit.status") == null)
                sesion.setAttribute("catratesEdit.status", 
                                    (Object)Constants.getEstadosACIN());
            
            try{ 
            if(sesion.getAttribute("catrates.facturacion")==null){
                CatBillingTypeDO dofilter = new CatBillingTypeDO();
                dofilter.setBillingTypeStatus(Constants.ACTIV);
                CatBillingTypeDO doOrder = new CatBillingTypeDO();
                //doOrder.setBillingTypeDescription("");
                List l3Tmp = CatBillingTypeDAO.select((CatBillingTypeDO)dofilter, doOrder, null);
                CatBillingTypeDO do3tmp = new CatBillingTypeDO();
                do3tmp.setBillingTypeId(-1);
                do3tmp.setBillingTypeDescription("");
                l3Tmp.add(0, do3tmp);
                sesion.setAttribute("catrates.facturacion", l3Tmp);   
                
            }
            
               if(sesion.getAttribute("catratesEdit.facturacion")==null){
                   CatBillingTypeDO dofilter = new CatBillingTypeDO();
                   dofilter.setBillingTypeStatus(Constants.ACTIV);
                   CatBillingTypeDO doOrder = new CatBillingTypeDO();
                   //doOrder.setBillingTypeDescription("");
                   List l3Tmp = CatBillingTypeDAO.select((CatBillingTypeDO)dofilter, doOrder, null);
                   //CatBillingTypeDO do3tmp = new CatBillingTypeDO();
                   //do3tmp.setBillingTypeId(-1);
                   //do3tmp.setBillingTypeDescription("");
                   //l3Tmp.add(0, do3tmp);
                   sesion.setAttribute("catratesEdit.facturacion", l3Tmp);   
                   
               }
            
            
            
           }catch(SQLException e)
            {
                log.error("Error al obtener los combos", e);
            }     
            
            if (sesion.getAttribute("catrates.status") == null)
                sesion.setAttribute("catrates.status", 
                                    (Object)Constants.getEstadosTACIN());
            if (sesion.getAttribute("catrates.aplicableCuenta") == null)
                sesion.setAttribute("catrates.aplicableCuenta", 
                                    (Object)Constants.getEstadosTSINO());
        }
    }
}
