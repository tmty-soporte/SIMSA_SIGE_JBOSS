package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatMeterStatusDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.CatMetersDO;
import com.tecmty.db.bean.CatMetersVO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatMeterStatusDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.CatMetersDAO;
import com.tecmty.struts.form.CatMetersForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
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


public class CatMetersAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatMetersAction.class);
    long bandera = 1;

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
            HttpSession sesion = request.getSession();
            UserSession user = 
                (UserSession)sesion.getAttribute("session.user"); //getUser(request);
            FormBase forma = (FormBase)form;
            CatMetersForm metersForm = (CatMetersForm)form;


            List regs = null;
            String seq = "";

            if ("cancelar".equals(forma.getAxn())) {
                forma.setAxn("");
                pager.setPager(null);
                pager.setPageSize(1);
                sRet = "success";
                forma.reset(mapping, request);
            }

            if ("self.insert".equals(forma.getAxn())) {
                forma.reset(mapping, request);
                forma.setAxn(null);
                sRet = "insertRow";
            }
            if ("findAccount".equals(forma.getAxn())) {
            }

            if ("insert.medidor".equals(forma.getAxn())) {
                try {
                    CatMetersVO voFilter = 
                        (CatMetersVO)buildFilterForFindCuenta(metersForm);
                    List lTmp = new ArrayList();
                    lTmp = validaNoSerie(voFilter);

                    if (lTmp != null && lTmp.size() > 0) {
                        request.setAttribute("duplicacionNoSerie", 
                                             Constants.NOSERIE_DUPLICADO);
                        sesion = request.getSession();
                        pager.setPager(regs);
                        int pgSize = user.getPageSize();
                        pager.setPageSize(pgSize);
                        pager.setSRet(sRet);
                        navigate(pager, metersForm, sesion, request, user);
                        
                        forma.setAxn(null);
                        sRet = "insertRow";


                    } else {
                        CatMetersDO doRow = 
                            (CatMetersDO)buildRowForInsertMedidor(forma, 
                                                                  request);
                        seq = doRow.getMetId();
                        insertTarjeta(doRow, null);
                        forma.setAxn("findMedidorC");
                        metersForm.setAfterInsert("1");

                    }


                } catch (SQLException e) {
                    request.setAttribute("tarjetas.tarjetaerror", "OK");
                    sRet = "insertRow";
                }


            }

            if ("deleteMedidor".equals(metersForm.getAxn())) {
                deleteMany(buildRowsForDelete(forma, request), null);
                forma.setAxn("findMedidor");
            }

            if ("findMedidor".equals(metersForm.getAxn())) {
                regs = findMedidor(buildFilterForFindMeters(metersForm));
                sRet = "find";
            }


            if ("self.edit".equals(forma.getAxn())) {
                // metersForm.reset(mapping,request);
                String sMetId = metersForm.getMetId();
                String sMbrId = metersForm.getMbrId();
                CatMetersVO voTmp = CatMetersDAO.getMedidor(sMetId, sMbrId);
                if (voTmp.getAccId() == 0) {
                    do2form4edit(voTmp, forma);
                    request.setAttribute("actualizaMedidor", voTmp);
                } else {
                    do2form4edit(voTmp, forma);
                    request.setAttribute("Deshabilita", "OK");
                    request.setAttribute("actualizaMedidor", voTmp);
                }
                forma.setAxn(null);
                sRet = "editRow";
            }


            if ("self.update".equals(forma.getAxn())) {

                try {
                    CatMetersVO voFilter = 
                        (CatMetersVO)buildFilterForFindCuentaActualiza(metersForm);
                        if(metersForm.getMbrId4e() != null){
                        metersForm.setMbrId(metersForm.getMbrId4e());
                        }
                    List lTmp = new ArrayList();


                    ///VALIDA QUE EL MBRID DE LA FORMA SEA IGUAL AL DE LA BASE
                    if (metersForm.getAuxiliar().equals(metersForm.getMbrId()) || 
                        metersForm.getAuxiliar().equals(metersForm.getMbrId4e())) {

                        CatMetersDO doFilter = 
                            (CatMetersDO)buildFilterForUpdate(forma, request);
                        metersForm.setMbrId("");
                        metersForm.setMbrId4e("");
                        CatMetersDO doRow = 
                            (CatMetersDO)buildRowForUpdateMeters(forma, 
                                                                 request);
                        if(doRow.getMbrId() == 0){
                            doRow.setMbrId(-1);
                        }
                        updateMedidor(doRow, doFilter, null, 
                                      metersForm.getAuxiliar());

                        forma.setAxn("findMedidorC");
                        seq = doFilter.getMetId();
                        metersForm.setAfterInsert("0");

                    } else {
                        if (metersForm.getAuxiliar() != 
                            metersForm.getMbrId() || 
                            metersForm.getAuxiliar() != 
                            metersForm.getMbrId4e()) {

                            lTmp = validaNoSerie(voFilter);

                            if (lTmp != null && lTmp.size() > 0) {
                                request.setAttribute("duplicacionNoSerie", 
                                                     Constants.NOSERIE_DUPLICADO);

                                /////////////////////////
                                String sMetId = metersForm.getMetId();
                                String sMbrId = metersForm.getAuxiliar();
                                CatMetersVO voTmp = 
                                    CatMetersDAO.getMedidor(sMetId, sMbrId);
                                if (voTmp.getAccId() == 0) {
                                    do2form4edit(voTmp, forma);
                                    request.setAttribute("actualizaMedidor", 
                                                         voTmp);
                                } else {
                                    do2form4edit(voTmp, forma);
                                    request.setAttribute("Deshabilita", "OK");
                                    request.setAttribute("actualizaMedidor", 
                                                         voTmp);
                                }
                                /////////////////////////                     
                                sesion = request.getSession();
                                pager.setPager(regs);
                                int pgSize = user.getPageSize();
                                pager.setPageSize(pgSize);
                                pager.setSRet(sRet);
                                navigate(pager, metersForm, sesion, request, 
                                         user);
                                forma.setAxn(null);
                                sRet = "editRow";
                            } else {
                                CatMetersDO doFilter = 
                                    (CatMetersDO)buildFilterForUpdate(forma, 
                                                                      request);
                                CatMetersDO doRow = 
                                    (CatMetersDO)buildRowForUpdateMeters(forma, 
                                                                         request);

                                updateMedidor(doRow, doFilter, null, 
                                              metersForm.getAuxiliar());

                                forma.setAxn("findMedidorC");
                                seq = doFilter.getMetId();
                                metersForm.setAfterInsert("1");

                            }
                        }
                    }

                } catch (Exception e) {
                    request.setAttribute("tarjetas.tarjetaerror", "OK");
                    sRet = "editRow";
                }


            }

            if ("findMedidorC".equals(forma.getAxn())) {
                if (metersForm.getAfterInsert().equals("0")) {
                    regs = 
findMedidor(buildFilterForFindCatMeters(metersForm, 0, seq));
                } else
                    regs = 
findMedidor(buildFilterForFindCatMeters(metersForm, 1, seq));

                sRet = "find";


            }

            if ("find".equals(sRet)) {
                metersForm.reset(mapping, request);
                sesion = request.getSession();
                //UserSession us = (UserSession)sesion.getAttribute("session.user");
                int pgSize = user.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                // pager.setSRet(sRet);
                metersForm.setAxn(null);
                //quejasForm.setCtId("-1");

                //navigate(pager, metersForm, sesion, request, user);

                sRet = "success";

            }

        }
        return sRet;
    }


    private static DataObject buildFilterForFindCuentaActualiza(FormBase form) {
        CatMetersForm forma = (CatMetersForm)form;
        CatMetersVO doRow = new CatMetersVO();
        String sTmp = null;
        if ((sTmp = forma.getMetId()) != null && sTmp.length() != 0)
            doRow.setMetId(sTmp);
        if ((sTmp = forma.getMbrId4e()) != null && sTmp.length() != 0)
            doRow.setMbrId(Long.parseLong(sTmp));
        if(forma.getMbrId4e() == null) {
        if ((sTmp = forma.getMbrId()) != null && sTmp.length() != 0)
            doRow.setMbrId(Long.parseLong(sTmp));  
            }
        return doRow;

    }


    private static DataObject buildFilterForFindCuenta(FormBase form) {
        CatMetersForm forma = (CatMetersForm)form;
        CatMetersVO doRow = new CatMetersVO();
        String sTmp = null;
        if ((sTmp = forma.getMetId4e()) != null && sTmp.length() != 0)
            doRow.setMetId(sTmp);
        if ((sTmp = forma.getMbrId4e()) != null && sTmp.length() != 0)
            doRow.setMbrId(Long.parseLong(sTmp));
        return doRow;

    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMetersDAO.insert((CatMetersDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    private int insertTarjeta(DataObject doRow, 
                              Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMetersDAO.insert((CatMetersDO)doRow, conGlobal);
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
                CatMetersDO doRow = new CatMetersDO();
                CatMetersDO doFilter = (CatMetersDO)it.next();
                doRow.setMtsId(6);
                iRet = CatMetersDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    public int updateMedidor(DataObject doRow, DataObject doFilter, 
                             Connection conGlobal, 
                             String aux) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatMetersDAO.UpdateMeters((CatMetersDO)doRow, (CatMetersDO)doFilter, conGlobal, 
                          aux);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        /* int iRet = 0;
        try {
            iRet =
CatMetersDAO.UpdateMeters((CatMetersDO)doRow, (CatMetersDO)doFilter,
                          conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }*/
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)CatMetersDAO.select((CatMetersDO)doFilter, (CatMetersDO)null, 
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
            CatMetersDO doOrder = new CatMetersDO();

            lRet = CatMetersDAO.select((CatMetersDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        /*  CatMetersForm forma = (CatMetersForm)form;
        CatMetersDO doRow = new CatMetersDO();

        String sTmp = null;
         if ((sTmp = forma.getMovId4e()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));ejemplo para hacer lo mismo pero con el correspondiente catalago
*/
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatMetersDO doFilter = new CatMetersDO();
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
        // CatMetersForm forma = (CatMetersForm)form;
        //  CatMetersDO doRow = new CatMetersDO();
        /*
        */

        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatMetersDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatMetersDO();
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
        CatMetersDO doRow = new CatMetersDO();
        CatMetersForm forma = (CatMetersForm)form;
        doRow.setMetId(forma.getMetId());
        if (forma.getMbrId4e() != null)
            doRow.setMbrId(Long.parseLong(forma.getMbrId4e()));
        if (forma.getMbrId() != null)
            doRow.setMbrId(Long.parseLong(forma.getMbrId()));
        return doRow;
    }


    private DataObject buildRowForInsertMedidor(FormBase form, 
                                                HttpServletRequest request) throws SQLException {
        CatMetersForm forma = (CatMetersForm)form;
        CatMetersDO doRow = new CatMetersDO();
        String sTmp = null;
        try {

            if ((sTmp = forma.getMetId4e()) != null && sTmp.length() != 0)
                doRow.setMetId(sTmp);
            if ((sTmp = forma.getMbrId4e()) != null && sTmp.length() != 0)
                doRow.setMbrId(Long.parseLong(sTmp));
            if ((sTmp = forma.getDmtId4e()) != null && sTmp.length() != 0)
                doRow.setDmtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoice4e()) != null && sTmp.length() != 0)
                doRow.setMetInvoice(sTmp);
            if ((sTmp = forma.getMtsId4e()) != null && sTmp.length() != 0)
                doRow.setMtsId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetPo4e()) != null && sTmp.length() != 0)
                doRow.setMetPo(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoiceDate4e()) != null && 
                sTmp.length() != 0) {
                try {
                    doRow.setMetInvoiceDate(Constants.DATE_FORMAT.parse(sTmp));
                } catch (ParseException e) {
                    log.error(e.getMessage());
                }
            }
            if ((sTmp = forma.getMetComments4e()) != null && 
                sTmp.length() != 0)
                doRow.setMetComments(sTmp);
            if ((sTmp = forma.getMtypId4e()) != null && sTmp.length() != 0)
                doRow.setMtypId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetCapMax4e()) != null && sTmp.length() != 0)
                doRow.setMetCapMax(Long.parseLong(sTmp));

            UserSession user = getUser(request);
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setMetCreatedDate(dNow);
            doRow.setLastUpdateDatetime(dNow);
            doRow.setLastUpdateUser(user.getUserId());

            return doRow;
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
    }

    private DataObject buildRowForUpdateMeters(FormBase form, 
                                               HttpServletRequest request) {
        CatMetersForm forma = (CatMetersForm)form;
        CatMetersDO doRow = new CatMetersDO();
        String sTmp = null;

        try {
            if ((sTmp = forma.getMbrId4e()) != null && sTmp.length() != 0)
                doRow.setMbrId(Long.parseLong(sTmp));
            if ((sTmp = forma.getDmtId4e()) != null && sTmp.length() != 0)
                doRow.setDmtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoice4e()) != null && sTmp.length() != 0)
                doRow.setMetInvoice(sTmp);
            if ((sTmp = forma.getMtsId4e()) != null && sTmp.length() != 0)
                doRow.setMtsId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetPo4e()) != null && sTmp.length() != 0)
                doRow.setMetPo(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoiceDate4e()) != null && 
                sTmp.length() != 0) {
                try {
                    doRow.setMetInvoiceDate(Constants.DATE_FORMAT.parse(sTmp));
                } catch (ParseException e) {
                    log.error(e.getMessage());
                }
            }
            if ((sTmp = forma.getMetComments4e()) != null && 
                sTmp.length() != 0)
                doRow.setMetComments(sTmp);
            if ((sTmp = forma.getMtypId4e()) != null && !sTmp.equals("-1"))
                doRow.setMtypId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetCapMax4e()) != null && sTmp.length() != 0)
                doRow.setMetCapMax(Long.parseLong(sTmp));

            UserSession user = getUser(request);
            doRow.setLastUpdateUser(user.getUserId());
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setLastUpdateDatetime(dNow);


        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return doRow;
    }

    private DataObject buildFilterForFindCatMeters(FormBase form, long valida, 
                                                   String seq) throws SCAException {
        CatMetersForm forma = (CatMetersForm)form;
        CatMetersVO doRow = new CatMetersVO();
        doRow.setDmtId(-1);
        doRow.setMtsId(-1);
        doRow.setMtypId(-1);
        doRow.setMetId(seq);
        if (valida == 0) {
            doRow.setMbrId(Long.parseLong(forma.getAuxiliar()));
        } else {
            doRow.setMbrId(Long.parseLong(forma.getMbrId4e()));
        }

        return doRow;


    }


    protected void do2form4edit(DataObject sourceVO, FormBase form) {
        CatMetersVO doRow = (CatMetersVO)sourceVO;
        CatMetersForm forma = (CatMetersForm)form;

        forma.setMetId4e("");
        forma.setMbrId4e("");
        forma.setDmtId4e("");
        forma.setMetInvoice4e("");
        forma.setMtsId4e("");
        forma.setMetPo4e("");
        forma.setMetInvoiceDate4e("");
        forma.setMetComments4e("");
        forma.setMtypId4e("");
        forma.setMetCapMax4e("");

        forma.setMetId4e(doRow.getMetId());
        forma.setMbrId4e(Long.toString(doRow.getMbrId()));
        forma.setAuxiliar(Long.toString(doRow.getMbrId()));
        forma.setDmtId4e(Long.toString(doRow.getDmtId()));
        forma.setMetInvoice4e(doRow.getMetInvoice());
        forma.setMtsId4e(Long.toString(doRow.getMtsId()));
        if (doRow.getMetPo() > 0) {
            forma.setMetPo4e(Long.toString(doRow.getMetPo()));
        } else {
            forma.setMetPo4e("");
        }
        if (doRow.getMetInvoiceDate() != null)
            forma.setMetInvoiceDate4e(Constants.DATE_FORMAT.format(doRow.getMetInvoiceDate()));
        forma.setMetComments4e(doRow.getMetComments());
        forma.setMtypId4e(Long.toString(doRow.getMtypId()));
        if (doRow.getMetCapMax() > 0) {
            forma.setMetCapMax4e(Long.toString(doRow.getMetCapMax()));
        } else {
            forma.setMetCapMax4e("");
        }


    }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        //CatMetersForm forma = (CatMetersForm)form;
        CatMetersDO doRow = new CatMetersDO();

        //  String sTmp = null;
        /* if ((sTmp = forma.getMovId()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));*/ //ejemplo para hacer lo mismo pero con el correspondiente catalago

        return doRow;
    }

    private DataObject buildFilterForFindMeters(FormBase form) throws SCAException {

        CatMetersForm forma = (CatMetersForm)form;
        CatMetersVO voRow = new CatMetersVO();
        String sTmp = null;

        try {

            if ((sTmp = forma.getMetId()) != null && sTmp.length() != 0)
                voRow.setMetId(sTmp);
            if ((sTmp = forma.getMbrId()) != null && sTmp.length() != 0)
                voRow.setMbrId(Long.parseLong(sTmp));
            if ((sTmp = forma.getDmtId()) != null && sTmp.length() != 0)
                voRow.setDmtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoice()) != null && sTmp.length() != 0)
                voRow.setMetInvoice(sTmp);
            if ((sTmp = forma.getMtsId()) != null && sTmp.length() != 0)
                voRow.setMtsId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetPo()) != null && sTmp.length() != 0)
                voRow.setMetPo(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoiceDate()) != null && 
                sTmp.length() != 0) {
                try {
                    voRow.setMetInvoiceDate(Constants.DATE_FORMAT.parse(sTmp));
                } catch (ParseException e) {
                    log.error(e.getMessage());
                }
            }
            if ((sTmp = forma.getMtypId()) != null && sTmp.length() != 0)
                voRow.setMtypId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetCapMax()) != null && sTmp.length() > 0)
                voRow.setMetCapMax(Long.parseLong(sTmp));


        } catch (NumberFormatException e) {
            throw new SCAException(e.getMessage());
        } catch (Exception e) {
            throw new SCAException(e.getMessage());
        }
        return voRow;

    }

    private List findMedidor(DataObject voFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = CatMetersDAO.buscaMedidor((CatMetersVO)voFilter);
        } catch (SQLException e) {
            throw new SCAException(e.getMessage());
        }

        return lRet;
    }

    private List validaNoSerie(DataObject voFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = CatMetersDAO.validaMedidorCaptura((CatMetersVO)voFilter);
        } catch (SQLException e) {
            throw new SCAException(e.getMessage());
        }

        return lRet;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {


            if (sesion.getAttribute("marca.FIND") == null) {
                CatMetersBrandsDO soOrder = new CatMetersBrandsDO();
                soOrder.setMbrId(0);
                CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
                doFilter.setMbrStatus(Constants.ACTIV);
                List lTmp = 
                    CatMetersBrandDAO.select((CatMetersBrandsDO)doFilter, 
                                             soOrder, null);

                CatMetersBrandsDO doTmp = new CatMetersBrandsDO();
                doTmp.setMbrId(-1);
                doTmp.setMbrDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("marca.FIND", (Object)lTmp);

            }
            if (sesion.getAttribute("diametro.FIND") == null) {

                CatDiameterDO soOrder = new CatDiameterDO();
                soOrder.setDmtId(0);
                CatDiameterDO doFilter = new CatDiameterDO();
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = 
                    CatDiameterDAO.select((CatDiameterDO)doFilter, soOrder, 
                                          null);

                CatDiameterDO doTmp = new CatDiameterDO();
                doTmp.setDmtId(-1);
                doTmp.setDmtDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("diametro.FIND", (Object)lTmp);

            }

            if (sesion.getAttribute("status.FIND") == null) {

                CatMeterStatusDO soOrder = new CatMeterStatusDO();
                soOrder.setMtsId(0);
                List lTmp = CatMeterStatusDAO.select(null, soOrder, null);

                CatMeterStatusDO doTmp = new CatMeterStatusDO();
                doTmp.setMtsId(-1);
                doTmp.setMtsDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("status.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoMedidor.FIND") == null) {

                CatMeterTypesDO soOrder = new CatMeterTypesDO();
                soOrder.setMtypId(0);
                List lTmp = CatMeterTypesDAO.select(null, soOrder, null);

                CatMeterTypesDO doTmp = new CatMeterTypesDO();
                doTmp.setMtypId(-1);
                doTmp.setMtypDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("tipoMedidor.FIND", (Object)lTmp);

            }


            if (sesion.getAttribute("marca.EDIT") == null) {
                CatMetersBrandsDO soOrder = new CatMetersBrandsDO();
                soOrder.setMbrId(0);
                CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
                doFilter.setMbrStatus(Constants.ACTIV);
                List lTmp = 
                    CatMetersBrandDAO.select((CatMetersBrandsDO)doFilter, 
                                             soOrder, null);


                sesion.setAttribute("marca.EDIT", (Object)lTmp);

            }
            if (sesion.getAttribute("diametro.EDIT") == null) {

                CatDiameterDO soOrder = new CatDiameterDO();
                soOrder.setDmtId(0);
                CatDiameterDO doFilter = new CatDiameterDO();
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = 
                    CatDiameterDAO.select((CatDiameterDO)doFilter, soOrder, 
                                          null);


                sesion.setAttribute("diametro.EDIT", (Object)lTmp);

            }

            if (sesion.getAttribute("status.EDIT") == null) {

                CatMeterStatusDO soOrder = new CatMeterStatusDO();
                soOrder.setMtsId(0);
                List lTmp = CatMeterStatusDAO.select(null, soOrder, null);


                sesion.setAttribute("status.EDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoMedidor.EDIT") == null) {

                CatMeterTypesDO soOrder = new CatMeterTypesDO();
                soOrder.setMtypId(0);
                List lTmp = CatMeterTypesDAO.select(null, soOrder, null);


                sesion.setAttribute("tipoMedidor.EDIT", (Object)lTmp);

            }

        } catch (SQLException e) {
            log.error("error al cargar los combos: " + e.getMessage());
        }


    }
}
