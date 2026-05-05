package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.InspectionsMetersMicroVO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.InspectionsMetersMicroForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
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


public class InspectionsMetersMicroAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(InspectionsMetersMicroAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        int pgSize = us.getPageSize();
        if ("mostrar".equals(forma.getAxn()))
            try {
                List regs = find(new InspectionsMetersMicroVO(), null);
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } catch (SCAException e) {
                log.error(e.getMessage());
            }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                InspectionsDO doRow = new InspectionsDO();
                InspectionsDO doFilter = (InspectionsDO)it.next();
                doRow.setMeterValidate(Constants.VERIFICADO);
                iRet = InspectionsDAO.update(doRow, doFilter, conGlobal);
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
InspectionsDAO.update((InspectionsDO)doRow, (InspectionsDO)doFilter, 
                      conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            //InspectionsMetersMicroVO doOrder = new InspectionsMetersMicroVO();
            // doOrder.setInsId(0);
            lRet = getInspectionsMetersMicroVO();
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
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            InspectionsDO doFilter = new InspectionsDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        InspectionsMetersMicroForm forma = (InspectionsMetersMicroForm)form;
        InspectionsMetersMicroVO doRow = new InspectionsMetersMicroVO();

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }


    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        InspectionsMetersMicroVO doRow = new InspectionsMetersMicroVO();

        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {

    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {

        InspectionsMetersMicroVO doRow = new InspectionsMetersMicroVO();

        return doRow;
    }
    private static final String I_METERS_M_VO_SQL = 
       /* "SELECT SS.SUB_NAME ||'-'|| S.SEC_NAME ||'-'|| LOT.LOT_BLOCK ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION AS LOCALIZATION," + 
        "CLN.CLN_NAME||' '||CLN.CLN_LNAME_1||' '||CLN.CLN_LNAME_2 AS TITULAR," + 
        "CST.STT_EQUIV||' '||LOT.LOT_STREET||' #'||LOT.LOT_STREET_NUM||' -'||LOT.LOT_INT_NUM||' CP '||LOT.LOT_ZIP_CODE AS ADRESS," + 
        "I.ACC_ID,ACC.MET_ID,INS_METER,INS_ID " + "FROM INSPECTIONS I " + 
        "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = I.ACC_ID AND ACC.MET_ID != I.INS_METER AND I.INS_METER_VALIDATE = ?)" + 
        "INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID)" + 
        "LEFT JOIN LOTS LOT ON (ACC.LOT_ID = LOT.LOT_ID)" + 
        "LEFT JOIN SUBSYSTEM SS ON (SS.SUB_ID = LOT.SUB_ID)" + 
        "LEFT JOIN SECTORS S ON (S.SEC_ID = LOT.SEC_ID)" + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = LOT.STT_ID)" + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = LOT.RZN_ID)" + 
        "WHERE INS_METER IS NOT NULL ";*/
        
        "SELECT DECODE(LENGTH(SS.SUB_ID),1,'0'||SS.SUB_ID,SS.SUB_ID) || '-' || DECODE(LENGTH(S.SEC_ID),1,'0'||S.SEC_ID,S.SEC_ID) ||'-'|| LOT.LOT_BLOCK ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION AS LOCALIZATION, "+
        "CLN.CLN_NAME||' '||CLN.CLN_LNAME_1||' '||CLN.CLN_LNAME_2 AS TITULAR,CST.STT_EQUIV||' '||LOT.LOT_STREET||' #'|| "+
        "DECODE(LOT.LOT_STREET_NUM,NULL,'',' '||LOT.LOT_STREET_NUM)||DECODE(LOT.LOT_INT_NUM,NULL,'',' '||LOT.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(LOT.LOT_ZIP_CODE,NULL,'',' CP ' ||LOT.LOT_ZIP_CODE) AS ADRESS,I.ACC_ID,ACC.MET_ID,CMB2.MBR_DESCRIPTION AS MBR_DESCRIPTION_ACCOUNT,INS_METER, "+
        "CMB1.MBR_DESCRIPTION AS MBR_DESCRIPTION_INSPECTION,INS_ID,i.INS_METER_MBR  "+
        "FROM INSPECTIONS I  "+
        "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = I.ACC_ID AND ACC.MET_ID != I.INS_METER AND I.INS_METER_VALIDATE = ?) "+
        "INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID) "+
        "LEFT JOIN LOTS LOT ON (ACC.LOT_ID = LOT.LOT_ID) "+
        "LEFT JOIN SUBSYSTEM SS ON (SS.SUB_ID = LOT.SUB_ID) "+
        "LEFT JOIN SECTORS S ON (S.SEC_ID = LOT.SEC_ID) "+
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = LOT.STT_ID) "+
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = LOT.RZN_ID) "+
        "LEFT JOIN CAT_METERS CM1 ON (I.INS_METER = CM1.MET_ID AND I.INS_METER_MBR = CM1.MBR_ID)  "+ //como es de la inspeccion puede no existir
        "INNER JOIN CAT_METERS CM2 ON (ACC.MET_ID = CM2.MET_ID AND ACC.MBR_ID = CM2.MBR_ID)  "+ //como es de la cuenta tiene que existir
        "INNER JOIN CAT_METER_BRANDS CMB1 ON (I.INS_METER_MBR = CMB1.MBR_ID) "+
        "INNER JOIN CAT_METER_BRANDS CMB2 ON (ACC.MBR_ID = CMB2.MBR_ID) "+
        "WHERE INS_METER IS NOT NULL AND INS_METER_MBR IS NOT NULL ";

    public static List getInspectionsMetersMicroVO() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_VERIFICAR);
        for (Iterator i = 
             DataAccessObject.select(I_METERS_M_VO_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(InspectionsMetersMicroVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
}
