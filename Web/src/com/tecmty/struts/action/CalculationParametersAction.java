package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CalculationParametersDO;
import com.tecmty.db.bean.CalculationParametersVO;
import com.tecmty.db.bean.CatCommercialCalendarDO;
import com.tecmty.db.bean.CatSeriesFoliosVO;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.dao.CalculationParametersDAO;
import com.tecmty.db.dao.CatCommercialCalendarDAO;
import com.tecmty.db.dao.CfdSeriesFoliosDAO;
import com.tecmty.struts.form.CalculationParametersForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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


public class CalculationParametersAction extends ActionBase {
    private static Log log = LogFactory.getLog(CalculationParametersAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(new ArrayList());
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        CalculationParametersForm cForm = (CalculationParametersForm)form;
        try {
        
            if ("insertParameters".equals(forma.getAxn())) { // inserta el registro en la tabla
                    insert(buildRowForInsert(forma, request), null);
                    forma.reset(mapping, request);
                    forma.setAxn("findParameters");
            } 
            if ("updateParameters".equals(forma.getAxn())) { // atualiza el registro especificado
                Connection con = null;
                try {
                    con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                    Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                    Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    Date dNow = new Timestamp(System.currentTimeMillis());
                    UserSession user = getUser(request);
                    request.setAttribute("fecha",dNow);
                    update(buildRowForUpdate(forma, request),buildFilterForUpdate(forma, request), con);
                    //Recalcula las lecturas ya aceptadas o modificadas y que no han sido facturadas.
                    recalculaLecturas(Double.parseDouble(cForm.getFactorCorreccion4e()), Double.parseDouble(cForm.getPoderCalorifico4e()), cForm.getPeriodoComercial(), dNow, user.getUserId(), cForm.getInSys(),con);
                    request.removeAttribute("fecha");
                    forma.reset(mapping, request);
                    forma.setAxn("findParameters");
                    
                    con.commit();
                    //con.rollback();
                } catch (Exception e) {
                    log.error("Error Ajuste Parametros de Calulo: " + e.getMessage());
                    try {
                        if (con != null)
                        con.rollback();
                    } catch (SQLException f) {
                        log.error(f.getMessage());
                    }
                    throw new SQLException(e.getMessage());
                } finally {
                    try {
                        if (con != null)
                        con.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    throw new SCAException(e);
                    }
                }
            }
            if ("findParameters".equals(forma.getAxn())) {
                List lRegs = new ArrayList();
           
           
                lRegs = find(buildFilterForFind(forma, request), null);
                
                if(lRegs.size() > 0 && (((CalculationParametersDO)lRegs.get(0)).getCorrectionFactor() != 0) ){
                    if(cForm.getPeriodoComercial() == null || cForm.getPeriodoComercial().trim().length() == 0){
                        pager.setPager(lRegs);
                        pager.setPageSize(lRegs.size());
                    }else{
                        request.setAttribute("showParameters",(Object)lRegs);
                        if(CalculationParametersDAO.currentPeriod(cForm.getPeriodoComercial(),null)){
                            //cForm.setInsysDescription4e(((CalculationParametersVO)lRegs.get(0)).getInsysDescription());
                            cForm.setFactorCorreccion4e(Double.toString(((CalculationParametersDO)lRegs.get(0)).getCorrectionFactor()));
                            cForm.setPoderCalorifico4e(Double.toString(((CalculationParametersDO)lRegs.get(0)).getCalorificPower()));
                            request.setAttribute("editParameters","editParameters");
                        }
                    }
                }else{
                   // List lRes = CalculationParametersDAO.getInsysDescription(String.valueOf(cForm.getInSys()),null);
                    //cForm.setInsysDescription4e(((CalculationParametersVO)lRes.get(0)).getInsysDescription());
                    cForm.setInsysDescription4e(((CalculationParametersVO)lRegs.get(0)).getInsysDescription());
                    cForm.setFactorCorreccion4e("");
                    cForm.setPoderCalorifico4e("");
                    cForm.setPeriodoComercial4e(cForm.getPeriodoComercial());
                    cForm.setInSys4e(cForm.getInSys());
                    request.setAttribute("insertParams","insertParams");
                }
            }
        
        } catch (SCAException e) {
            request.setAttribute("error","OK");
            log.error(e.getMessage());
            ActionErrors aes = getErrors(request);
            aes.add("errorBD", new ActionMessage("BD.error"));
            saveErrors(request, aes);
        } catch (SQLException e) {
            request.setAttribute("error","OK");
            log.error(e.getMessage());
            ActionErrors aes = getErrors(request);
            aes.add("errorBD", new ActionMessage("BD.error"));
            saveErrors(request, aes);
        }
        return sRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CalculationParametersDAO.insert((CalculationParametersDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CalculationParametersDAO.deleteMany(doList, conGlobal);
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
CalculationParametersDAO.update((CalculationParametersDO)doRow, (CalculationParametersDO)doFilter, 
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
                    (DataObject)CalculationParametersDAO.select((CalculationParametersDO)doFilter, 
                                                       "", 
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
CalculationParametersDAO.select((CalculationParametersDO)doFilter, "INSYS_ID", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CalculationParametersForm forma = (CalculationParametersForm)form;
        CalculationParametersDO doRow = new CalculationParametersDO();
        String sTmp = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        if ((sTmp = forma.getFactorCorreccion4e()) != null && sTmp.length() != 0)
            doRow.setCorrectionFactor(Double.parseDouble(sTmp));
        if ((sTmp = forma.getPoderCalorifico4e()) != null && sTmp.length() != 0)
            doRow.setCalorificPower(Double.parseDouble(sTmp));
        if ((sTmp = forma.getPeriodoComercial4e()) != null && sTmp.length() != 0)
            doRow.setCccPeriod(sTmp);
        if ((sTmp = forma.getInSys()) != null && sTmp.length() != 0)
            doRow.setInsysId(Long.parseLong(sTmp));
        doRow.setCreatedDateTime(dNow);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CalculationParametersForm forma = (CalculationParametersForm)form;
        CalculationParametersDO doRow = new CalculationParametersDO();
        String sTmp = null;
        Date dNow = (Date)request.getAttribute("fecha");
        UserSession user = getUser(request);
        if ((sTmp = forma.getFactorCorreccion4e()) != null && sTmp.length() != 0)
            doRow.setCorrectionFactor(Double.parseDouble(sTmp));
        if ((sTmp = forma.getPoderCalorifico4e()) != null && sTmp.length() != 0)
            doRow.setCalorificPower(Double.parseDouble(sTmp));
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CalculationParametersDO doFilter = new CalculationParametersDO();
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
        CalculationParametersForm forma = (CalculationParametersForm)form;
        CalculationParametersDO doRow = new CalculationParametersDO();

        String sTmp = null;
            if ((sTmp = forma.getFactorCorreccion()) != null && sTmp.length() != 0)
                doRow.setCorrectionFactor(Double.parseDouble(sTmp));
            if ((sTmp = forma.getPoderCalorifico()) != null && sTmp.length() != 0)
                doRow.setCalorificPower(Double.parseDouble(sTmp));
            if ((sTmp = forma.getPeriodoComercial()) != null && sTmp.length() != 0)
                doRow.setCccPeriod(sTmp);
             if ((sTmp = forma.getInSys()) != null && sTmp.length() != 0)
                doRow.setInsysId(Long.parseLong(sTmp));

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CalculationParametersDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CalculationParametersDO();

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
        CalculationParametersDO doRow = new CalculationParametersDO();
        CalculationParametersForm forma = (CalculationParametersForm)form;
        doRow.setCccPeriod(forma.getPeriodoComercial());
        doRow.setInsysId(Long.parseLong(forma.getInSys()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CalculationParametersDO doRow = (CalculationParametersDO)sourceDO;
        CalculationParametersForm forma = (CalculationParametersForm)form;
        forma.setPoderCalorifico4e(""+doRow.getCalorificPower());
        forma.setFactorCorreccion(""+doRow.getCorrectionFactor());
        forma.setPeriodoComercial4e(doRow.getCccPeriod());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try{
        
         if(((CalculationParametersForm)form).getPeriodoComercial() == null || "".equals(((CalculationParametersForm)form).getPeriodoComercial().trim())){   
            String periodos = "";
            List lRegs = DataAccessObject.select("SELECT CCC_PERIOD FROM CURRENT_PERIOD group by CCC_PERIOD order by CCC_PERIOD",null,new ConnectorVO());
            for(int i = 0;i < lRegs.size();i++){
                periodos += ((HashMap)lRegs.get(i)).get("CCC_PERIOD").toString();
                if(i != lRegs.size()-1){
                    periodos += ", ";
                }
            }
            if(periodos != ""){
                request.setAttribute("periodoActual",periodos);
                String[] sTmp = periodos.split(", ");
                ((CalculationParametersForm)form).setPeriodoComercial(sTmp[sTmp.length-1]);
            }
        }
            if (sesion.getAttribute("calculatioParam.periods") == null) {
                List lPeriods = CatCommercialCalendarDAO.getAllPeriods();
                List lTmp = new ArrayList();
                for(int i =0; i < lPeriods.size();i++){
                        String periodo = ((CatCommercialCalendarDO)lPeriods.get(i)).getCccPeriod();
                        ComboBean cbTmp = new ComboBean(periodo,periodo);
                        lTmp.add(cbTmp);
                }
                ComboBean cb = new ComboBean("-1","");
                lTmp.add(0,cb);
                sesion.setAttribute("calculatioParam.periods", 
                                    (Object)lTmp);
            }

           if (sesion.getAttribute("inSys.description") == null) {
                                List lInSys = CfdSeriesFoliosDAO.getInsys();
                                List lTmp = new ArrayList();
                            for(int i =0; i < lInSys.size();i++){
                                    long inSysId = ((CfdSeriesFoliosDO)lInSys.get(i)).getInsysId();
                                    String inSysDesc = ((CatSeriesFoliosVO)lInSys.get(i)).getInsysDescription();
                                    ComboBean cbTmp = new ComboBean(String.valueOf(inSysId),inSysDesc);
                                    lTmp.add(cbTmp);
                            }
                            ComboBean cb = new ComboBean("-1","");
                            lTmp.add(0,cb);
                             sesion.setAttribute("inSys.description", (Object)lTmp);
                        }  
        }catch(Exception e){
            log.error("Error al cargar los combos: "+e.getMessage());
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
    
    private static final String UPDATE_RECALC_LECTURES =
        "UPDATE lectures l  \n" + 
        "   SET correction_factor = ?,  \n" + 
        "       total_energy = ROUND (lect_consumption * ? * ?, 4),  \n" + 
        "       correct_volume = ROUND (lect_consumption * ?, 4), \n" + 
        "       LAST_UPDATE_DATETIME = ?,\n" + 
        "       LAST_UPDATE_USER = ?\n" + 
        " WHERE ccal_id = ?\n" + 
        "   AND lect_status IN ( :ACEP, :MODIF)  \n" + 
        "   AND acc_id NOT IN (\n" + 
        "                      SELECT acc_id  \n" + 
        "                        FROM his_invoice  \n" + 
        "                       WHERE ccc_period = ? \n" + 
        "                     )\n" + 
        "   AND EXISTS (\n" + 
        "                select sub_id, sec_id \n" + 
        "                  from sub_x_sec ss\n" + 
        "                 where insys_id = ?\n" + 
        "                   and ss.sub_id = l.sub_id\n" + 
        "                   and ss.sec_id = l.sec_id\n" + 
        "               )\n" + 
        "                       ";
    
    public static void recalculaLecturas(double factorCorreccion, double poderCalorifico, String periodo, Date dNow, String userId, String insysId, Connection con)throws SQLException{
        List lParams = new ArrayList();
        lParams.add(new Double(factorCorreccion));
        lParams.add(new Double(factorCorreccion));
        lParams.add(new Double(poderCalorifico));
        lParams.add(new Double(factorCorreccion));
        lParams.add(dNow);
        lParams.add(userId);
        lParams.add(periodo);
        lParams.add(Constants.ACEPTADA);
        lParams.add(Constants.MODIFICADA);
        lParams.add(periodo);
        lParams.add(insysId);
        int i = DataAccessObject.executeUpdate(UPDATE_RECALC_LECTURES, lParams, con, new ConnectorVO());
        log.debug("Parametros de calculo modificados; " + i + " lecturas modificadas.");
    }
}

