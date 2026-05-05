package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.ReasonCancellationDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.ReasonCancellationDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.struts.form.AccLookUpForm;
import com.tecmty.struts.form.FormBase;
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
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class AccLookUpAction extends ActionBase {
    private static Log log = LogFactory.getLog(AccLookUpAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        AccLookUpForm forma = (AccLookUpForm)form;
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
            forma.reset(mapping, request);
        }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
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
        List lRet = null;
        try {

            lRet = AccountsDAO.getVO(doFilter, "acc_id");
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
        return lRet;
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
            if(sesion.getAttribute("motivos.CancelacionF")==null){
                ReasonCancellationDO doFilter = new ReasonCancellationDO();
                ReasonCancellationDO doOrder = new ReasonCancellationDO();
                doOrder.setRcanName("");
                ReasonCancellationDO doTmp = new ReasonCancellationDO();
                doTmp.setRcanId(-1L);
                doTmp.setRcanName(" ");
                List lTmp = ReasonCancellationDAO.select(doFilter,doOrder,null);
                lTmp.add(0, doTmp);
                sesion.setAttribute("motivos.CancelacionF", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        AccLookUpForm forma = (AccLookUpForm)form;
        AccountsVO doRow = new AccountsVO();

        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnName()) != null && sTmp.length() != 0)
            doRow.setClnName("%" + sTmp + "%");
        if ((sTmp = forma.getClnApPat()) != null && sTmp.length() != 0)
            doRow.setClnApPat("%" + sTmp + "%");
        if ((sTmp = forma.getClnApMat()) != null && sTmp.length() != 0)
            doRow.setClnApMat("%" + sTmp + "%");
        if ((sTmp = forma.getClnDirFis()) != null && sTmp.length() != 0)
            doRow.setClnDirFis("%" + sTmp + "%");
        if ((sTmp = forma.getClnRFC()) != null && sTmp.length() != 0)
            doRow.setClnRFC("%" + sTmp + "%");
        if ((sTmp = forma.getClnCURP()) != null && sTmp.length() != 0)
            doRow.setClnCURP("%" + sTmp + "%");
        if ((sTmp = forma.getClnTel()) != null && sTmp.length() != 0)
            doRow.setClnTel("%" + sTmp + "%");
        if ((sTmp = forma.getClnTel2()) != null && sTmp.length() != 0)
            doRow.setClnTel2("%" + sTmp + "%");
        if ((sTmp = forma.getClnTelCel()) != null && sTmp.length() != 0)
            doRow.setClnTelCel("%" + sTmp + "%");
        if ((sTmp = forma.getClnEMail()) != null && sTmp.length() != 0)
            doRow.setClnEMail("%" + sTmp + "%");
        /* if ((sTmp = forma.getLotLocationNum()) != null && sTmp.length() != 0)
            doRow.setLotLocationNum("%" + sTmp + "%");*/

        if ((sTmp = forma.getSubsistemalupacuenta()) != null && 
            sTmp.length() != 0 && !"-1".equals(sTmp))
            doRow.setSubName(sTmp);

        if ((sTmp = forma.getSectorlupacuenta()) != null && 
            sTmp.length() != 0 && !"-1".equals(sTmp)) {
            long lTmp = forma.getSectorlupacuenta().length();
            if (lTmp == 1)
                sTmp = "0" + sTmp;
            doRow.setSecName(sTmp);
        }
        if ((sTmp = forma.getManzanalupacuenta()) != null && 
            sTmp.length() != 0)
            doRow.setLotBlock(sTmp);
        if ((sTmp = forma.getLotelupacuenta()) != null && sTmp.length() != 0)
            doRow.setLotLot(sTmp);
        if ((sTmp = forma.getFraccionlupacuenta()) != null && 
            sTmp.length() != 0)
            doRow.setLotFraction(sTmp);
        if ((sTmp = forma.getLotStreet()) != null && sTmp.length() != 0)
            doRow.setLotStreet("%" + sTmp + "%");
        if ((sTmp = forma.getLotStreetNum()) != null && sTmp.length() != 0)
            doRow.setLotStreetNum("%" + sTmp + "%");
        if ((sTmp = forma.getLotZipCode()) != null && sTmp.length() != 0)
            doRow.setLotZipCode("%" + sTmp + "%");
        if ((sTmp = forma.getLotMeter()) != null && sTmp.length() != 0)
            doRow.setAccMeter("%" + sTmp + "%");
        if ((sTmp = forma.getRcanId()) != null && 
            sTmp.length() != 0 && !"-1".equals(sTmp))
            doRow.setRcanId(Long.parseLong(sTmp));
        return doRow;
    }

}
