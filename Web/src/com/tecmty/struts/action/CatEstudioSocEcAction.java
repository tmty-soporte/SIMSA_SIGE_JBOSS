package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.CatEstudioSocioEconDO;
import com.tecmty.db.bean.CatEstudioSocioEconVO;
import com.tecmty.db.bean.CatHouseTypeDO;
import com.tecmty.db.bean.CatOwnTypeDO;
import com.tecmty.db.dao.CatEstudioSocioEconDAO;
import com.tecmty.db.dao.CatHouseTypeDAO;
import com.tecmty.db.dao.CatOwnTypeDAO;
import com.tecmty.struts.form.CatEstudioSocEcForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.Collections;
import java.util.Date;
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


public class CatEstudioSocEcAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatEstudioSocEcAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
        
        String sRet = "";
        List regs = null;
        sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        if ("self.insert".equals(forma.getAxn())) {

            forma.setAxn("insert");
            sRet = "insertRow";
        }
        if ("findAccount".equals(forma.getAxn())) {
            regs = 
findAccount(buildFilterForFindAccount(forma, request), null);
            if (regs.size() != 0) {
                AccountsVO voRet = (AccountsVO)regs.get(0);
                request.setAttribute("busquedaAccount", voRet);
            }
            sRet = "insertRow";
        }

        if ("valInsertStatus".equals(forma.getAxn())) {
            regs = 
find(buildFilterForFindAccountEstatusP(forma, request), null);
            List regs2 = 
                find(buildFilterForFindAccountEstatusND(forma, request), null);
            request.setAttribute("existe", "existe");
            if (regs.size() == 0 && regs2.size() == 0) {
                ActionErrors aes = getErrors(request);
                Connection con = null;
                try {
                    con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);

                    insertEstudio(buildRowForInsert(forma, request), con);
                    con.commit();
                    request.setAttribute("alta", "alta");
                } catch (SQLException e) {
                    log.error("ERRROR " + e.getMessage());
                    aes.add("estudio.error", new ActionMessage("estudio.error"));
                    saveErrors(request, aes);
                    request.setAttribute("estudio.error", "OK");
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

                forma.reset(mapping, request);
                HttpSession sesion = request.getSession();
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);

            } else
                sRet = "insertRow";
        }
        if ("self.update".equals(forma.getAxn())) {
            CatEstudioSocioEconDO doFilter = 
                (CatEstudioSocioEconDO)buildFilterForUpdate(forma, request);
            update(buildRowForUpdate(forma, request), doFilter, null);
            forma.setAxn("self.view");
            sRet = "editRow";
        }
        if ("self.view".equals(forma.getAxn())) {
            String sId = ((CatEstudioSocEcForm)forma).getSesId();
            CatEstudioSocioEconVO voTmp = getSes(sId);
            request.setAttribute("sesview", voTmp);
            double totalincome = getTotalIncome(voTmp);
            double totalspend = getTotalSpend(voTmp);
            request.setAttribute("totalincome", new Double(totalincome));
            request.setAttribute("totalspend", new Double(totalspend));
            do2form4edit(voTmp, forma);
            ((CatEstudioSocEcForm)forma).setSesId(voTmp.getPk().toString());
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "editRow";
        } else if ("self.edit".equals(forma.getAxn())) {
            String sId = ((CatEstudioSocEcForm)forma).getSesId();
            request.setAttribute("sesview", getSes(sId));
            do2form4edit((DataObject)request.getAttribute("sesview"), forma);
            sRet = "editRow";
        }

        return sRet;
    }

    private static double getTotalIncome(CatEstudioSocioEconVO voTmp) {
        double fincome = voTmp.getSesFcincome();
        double otherincome1 = voTmp.getSesOtherincome1();
        double otherincome2 = voTmp.getSesOtherincome2();
        double totalincome = fincome + otherincome1 + otherincome2;
        return totalincome;
    }

    private static double getTotalSpend(CatEstudioSocioEconVO voTmp) {
        double foodspend = voTmp.getSesFoodSpend();
        double rentspend = voTmp.getSesRentSpend();
        double lightspend = voTmp.getSesLightSpend();
        double clothespend = voTmp.getSesClothSpend();
        double gasspend = voTmp.getSesGasSpend();
        double telspend = voTmp.getSesPhoneSpend();
        double cablespend = voTmp.getSesTvSpend();
        double carspend = voTmp.getSesCarSpend();
        double transpend = voTmp.getSesTransSpend();
        double otherspend = voTmp.getSesOtherSpend();

        double totalspend = 
            foodspend + rentspend + lightspend + clothespend + gasspend + 
            telspend + cablespend + carspend + transpend + otherspend;
        return totalspend;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatEstudioSocioEconVO doRow = (CatEstudioSocioEconVO)sourceDO;
        CatEstudioSocEcForm forma = (CatEstudioSocEcForm)form;

        forma.setSesHhold4e("");
        forma.setSesOcupants4e("");
        forma.setSesWorkngo4e("");
        forma.setOwnId4e("");
        forma.setHtId4e("");
        forma.setSesHtOther4e("");
        forma.setSesRoomQty4e("");
        forma.setSesLivroom4e("");
        forma.setSesKitchen4e("");
        forma.setSesBathqty4e("");
        forma.setSesFossa4e("");
        forma.setSesYarde4e("");
        forma.setSesGarden4e("");
        forma.setSesWall4e("");
        forma.setSesFloor4e("");
        forma.setSesRoof4e("");
        forma.setSesFacade4e("");
        forma.setSesGencond4e("");
        forma.setSesMed4e("");
        forma.setSesLect4e("");
        forma.setSesMedLoc4e("");
        forma.setSesWintake4e("");
        forma.setSesAircond4e("");
        forma.setSesWashmachine4e("");
        forma.setSesTecobs4e("");
        forma.setSesFcincome4e("");
        forma.setSesOtherincome14e("");
        forma.setSesOtherincome24e("");
        forma.setSesFoodSpend4e("");
        forma.setSesRentSpend4e("");
        forma.setSesLightSpend4e("");
        forma.setSesClothSpend4e("");
        forma.setSesGasSpend4e("");
        forma.setSesPhoneSpend4e("");
        forma.setSesCarSpend4e("");
        forma.setSesTvSpend4e("");
        forma.setSesTransSpend4e("");
        forma.setSesOther_Spend4e("");
        forma.setSesMotive4e("");
        forma.setSesEconobs("");
        forma.setSesResolution("");


        if (doRow != null) {
            forma.setSesId(Long.toString(doRow.getSesId()));
            forma.setSesHhold4e(doRow.getSesHhold());
            forma.setSesOcupants4e(Long.toString(doRow.getSesOcupants()));
            forma.setSesWorkngo4e(Long.toString(doRow.getSesWorkngo()));
            forma.setOwnId4e(Long.toString(doRow.getOwnId()));
            forma.setHtId4e(Long.toString(doRow.getHtId()));
            forma.setSesHtOther4e(doRow.getSesHtOther());
            forma.setSesRoomQty4e(Long.toString(doRow.getSesRoomqty()));
            forma.setSesLivroom4e(doRow.getSesLivroom());
            forma.setSesKitchen4e(doRow.getSesKitchen());
            forma.setSesBathqty4e(Long.toString(doRow.getSesBathqty()));
            forma.setSesFossa4e(doRow.getSesFossa());
            forma.setSesYarde4e(doRow.getSesYard());
            forma.setSesGarden4e(doRow.getSesGarden());
            forma.setSesWall4e(doRow.getSesWall());
            forma.setSesFloor4e(doRow.getSesFloor());
            forma.setSesRoof4e(doRow.getSesRoof());
            forma.setSesFacade4e(doRow.getSesFacade());
            forma.setSesGencond4e(doRow.getSesGencond());
            forma.setSesMed4e(doRow.getSesMed());
            forma.setSesLect4e(Long.toString(doRow.getSesLect()));
            forma.setSesMedLoc4e(doRow.getSesMedLoc());
            forma.setSesWintake4e(Long.toString(doRow.getSesWintake()));
            forma.setSesAircond4e(Long.toString(doRow.getSesAircond()));
            forma.setSesWashmachine4e(Long.toString(doRow.getSesWashmachine()));
            forma.setSesTecobs4e(doRow.getSesTecobs());
            forma.setSesFcincome4e(Double.toString(doRow.getSesFcincome()));
            forma.setSesOtherincome14e(Double.toString(doRow.getSesOtherincome1()));
            forma.setSesOtherincome24e(Double.toString(doRow.getSesOtherincome2()));
            forma.setSesFoodSpend4e(Double.toString(doRow.getSesFoodSpend()));
            forma.setSesRentSpend4e(Double.toString(doRow.getSesRentSpend()));
            forma.setSesLightSpend4e(Double.toString(doRow.getSesLightSpend()));
            forma.setSesClothSpend4e(Double.toString(doRow.getSesClothSpend()));
            forma.setSesGasSpend4e(Double.toString(doRow.getSesGasSpend()));
            forma.setSesPhoneSpend4e(Double.toString(doRow.getSesPhoneSpend()));
            forma.setSesCarSpend4e(Double.toString(doRow.getSesCarSpend()));
            forma.setSesTvSpend4e(Double.toString(doRow.getSesTvSpend()));
            forma.setSesTransSpend4e(Double.toString(doRow.getSesTransSpend()));
            forma.setSesOther_Spend4e(Double.toString(doRow.getSesOtherSpend()));
            forma.setSesMotive4e(doRow.getSesMotive());
            forma.setSesEconobs(doRow.getSesEconobs());
            if (doRow.getSesResolution() != null && 
                doRow.getSesResolution().length() != 0)
                forma.setSesResolution(doRow.getSesResolution());
            forma.setSesStatus(doRow.getSesStatus());
            if (doRow.getCaptureDate() != null)
                forma.setSesCaptureDate4e(Constants.DATE_FORMAT.format(doRow.getCaptureDate()));
            else
                forma.setSesCaptureDate4e(Constants.DATE_FORMAT.format(new Date()));
        }
    }

    protected DataObject edit(DataObject doFilter, Connection conGlobal) {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) {
        return null;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    /////

    private int insertEstudio(DataObject doRow, 
                              Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {

            iRet = 
CatEstudioSocioEconDAO.insert((CatEstudioSocioEconDO)doRow, conGlobal);

        } catch (Exception e) {
            log.error(e.getMessage());
            throw new SQLException(e.getMessage());
        }

        return iRet;
    }


    ////

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatEstudioSocEcForm forma = (CatEstudioSocEcForm)form;
        CatEstudioSocioEconDO doRow = new CatEstudioSocioEconDO();

        String sTmp = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setSesStatus("PENDIENTE");
        doRow.setLastUpdateDateTime(dNow);
        doRow.setCreatedDatetime(dNow);
        UserSession user = getUser(request);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateUser(user.getUserId());
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesMotive4e()) != null && sTmp.length() != 0)
            doRow.setSesMotive(sTmp);
        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) {
        int iRet = 0;
        try {

            iRet = 
CatEstudioSocioEconDAO.update((CatEstudioSocioEconDO)doRow, (CatEstudioSocioEconDO)doFilter, 
                              null);

        } catch (SQLException e) {
            log.error(e.getMessage());


        }

        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {

        CatEstudioSocEcForm forma = (CatEstudioSocEcForm)form;
        CatEstudioSocioEconDO doRow = new CatEstudioSocioEconDO();

        String sTmp = null;

        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setLastUpdateDateTime(dNow);
        UserSession user = getUser(request);
        doRow.setLastUpdateUser(user.getUserId());

        if ((sTmp = forma.getSesHhold4e()) != null && sTmp.length() != 0)
            doRow.setSesHhold(sTmp);
        if ((sTmp = forma.getSesOcupants4e()) != null && sTmp.length() != 0)
            doRow.setSesOcupants(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesWorkngo4e()) != null && sTmp.length() != 0)
            doRow.setSesWorkngo(Long.parseLong(sTmp));
        if ((sTmp = forma.getOwnId4e()) != null && sTmp.length() != 0)
            doRow.setOwnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getHtId4e()) != null && sTmp.length() != 0)
            doRow.setHtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesHtOther4e()) != null && sTmp.length() != 0)
            doRow.setSesHtOther(sTmp);
        if ((sTmp = forma.getSesRoomQty4e()) != null && sTmp.length() != 0)
            doRow.setSesRoomqty(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesLivroom4e()) != null && sTmp.length() != 0)
            doRow.setSesLivroom(sTmp);
        if ((sTmp = forma.getSesKitchen4e()) != null && sTmp.length() != 0)
            doRow.setSesKitchen(sTmp);
        if ((sTmp = forma.getSesBathqty4e()) != null && sTmp.length() != 0)
            doRow.setSesBathqty(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesFossa4e()) != null && sTmp.length() != 0)
            doRow.setSesFossa(sTmp);
        if ((sTmp = forma.getSesYarde4e()) != null && sTmp.length() != 0)
            doRow.setSesYard(sTmp);
        if ((sTmp = forma.getSesGarden4e()) != null && sTmp.length() != 0)
            doRow.setSesGarden(sTmp);
        if ((sTmp = forma.getSesWall4e()) != null && sTmp.length() != 0)
            doRow.setSesWall(sTmp);
        if ((sTmp = forma.getSesFloor4e()) != null && sTmp.length() != 0)
            doRow.setSesFloor(sTmp);
        if ((sTmp = forma.getSesRoof4e()) != null && sTmp.length() != 0)
            doRow.setSesRoof(sTmp);
        if ((sTmp = forma.getSesFacade4e()) != null)
            doRow.setSesFacade(sTmp);
        if ((sTmp = forma.getSesGencond4e()) != null && sTmp.length() != 0)
            doRow.setSesGencond(sTmp);
        if ((sTmp = forma.getSesMed4e()) != null && sTmp.length() != 0)
            doRow.setSesMed(sTmp);
        if ((sTmp = forma.getSesLect4e()) != null && sTmp.length() != 0)
            doRow.setSesLect(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesMedLoc4e()) != null && sTmp.length() != 0)
            doRow.setSesMedLoc(sTmp);
        if ((sTmp = forma.getSesWintake4e()) != null && sTmp.length() != 0)
            doRow.setSesWintake(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesAircond4e()) != null && sTmp.length() != 0)
            doRow.setSesAircond(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesWashmachine4e()) != null && sTmp.length() != 0)
            doRow.setSesWashmachine(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesTecobs4e()) != null && sTmp.length() != 0)
            doRow.setSesTecobs(sTmp);
        if ((sTmp = forma.getSesFcincome4e()) != null && sTmp.length() != 0)
            doRow.setSesFcincome(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesOtherincome14e()) != null && 
            sTmp.length() != 0)
            doRow.setSesOtherincome1(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesOtherincome24e()) != null && 
            sTmp.length() != 0)
            doRow.setSesOtherincome2(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesFoodSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesFoodSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesRentSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesRentSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesLightSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesLightSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesClothSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesClothSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesGasSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesGasSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesPhoneSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesPhoneSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesCarSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesCarSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesTvSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesTvSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesTransSpend4e()) != null && sTmp.length() != 0)
            doRow.setSesTransSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesOther_Spend4e()) != null && sTmp.length() != 0)
            doRow.setSesOtherSpend(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSesResolution()) != null && sTmp.length() != 0) {
            doRow.setSesResolution(sTmp);
            doRow.setSesStatus(Constants.DICTAMINADO);
        } else {
            doRow.setSesStatus(Constants.REALIZADO);
        }
        if ((sTmp = forma.getSesEconobs()) != null && sTmp.length() != 0)
            doRow.setSesEconobs(sTmp);
        log.debug("captureDate4e " + forma.getSesCaptureDate4e());
        if ((sTmp = forma.getSesCaptureDate4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCaptureDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        return doRow;
    }

    /**
     * @param form
     * @param request
     * @return
     */
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        CatEstudioSocioEconDO doRow = new CatEstudioSocioEconDO();
        doRow.setSesId(Long.parseLong(((CatEstudioSocEcForm)form).getSesId()));

        return doRow;
    }

    protected int deleteMany(List doList, Connection conGlobal) {
        return 0;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) {
        return Collections.EMPTY_LIST;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
CatEstudioSocioEconDAO.getCatEstudioSocioEconVO((CatEstudioSocioEconDO)doFilter, 
                                                null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatEstudioSocEcForm forma = (CatEstudioSocEcForm)form;
        CatEstudioSocioEconDO doRow = new CatEstudioSocioEconDO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSesStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setSesStatus(sTmp);

        return doRow;
    }

    private List findAccount(DataObject doFilter, 
                             Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
CatEstudioSocioEconDAO.getAccountsVO((AccountsVO)doFilter, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }


    private DataObject buildFilterForFindAccount(FormBase form, 
                                                 HttpServletRequest request) {
        CatEstudioSocEcForm forma = (CatEstudioSocEcForm)form;
        AccountsVO doRow = new AccountsVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    private DataObject buildFilterForFindAccountEstatusP(FormBase form, 
                                                         HttpServletRequest request) {
        CatEstudioSocEcForm forma = (CatEstudioSocEcForm)form;
        CatEstudioSocioEconDO doRow = new CatEstudioSocioEconDO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        doRow.setSesStatus("PENDIENTE");
        return doRow;
    }

    private DataObject buildFilterForFindAccountEstatusND(FormBase form, 
                                                          HttpServletRequest request) {
        CatEstudioSocEcForm forma = (CatEstudioSocEcForm)form;
        CatEstudioSocioEconDO doRow = new CatEstudioSocioEconDO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        doRow.setSesStatus("POR DICTAMINAR");
        return doRow;
    }

    private static CatEstudioSocioEconVO getSes(String pk) throws SCAException {
        CatEstudioSocioEconVO doTmp = new CatEstudioSocioEconVO();
        if (pk.indexOf("{") == -1)
            pk = "{SES_ID=" + pk + "}";
        doTmp.buildPk(pk);
        CatEstudioSocioEconVO voRet = null;
        try {
            voRet = CatEstudioSocioEconDAO.getSesRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {

            if (sesion.getAttribute("estudio.sn") == null) {
                sesion.setAttribute("estudio.sn", Constants.getEstadosSN());
            }
            if (sesion.getAttribute("estudio.medloc") == null) {
                sesion.setAttribute("estudio.medloc", 
                                    Constants.getEstadosIE());
            }
            if (sesion.getAttribute("estudiobusqueda.sesStatus") == null) {
                sesion.setAttribute("estudiobusqueda.sesStatus", 
                                    Constants.getEstatusESC());
            }
            if (sesion.getAttribute("estudio.motivo") == null) {
                sesion.setAttribute("estudio.motivo", Constants.getMotivo());
            }
            if (sesion.getAttribute("cathousetype.HTID") == null) {
                CatHouseTypeDO doOrder = new CatHouseTypeDO();
                doOrder.setHtDescription("");
                List lTmp = 
                    CatHouseTypeDAO.select((CatHouseTypeDO)null, doOrder, 
                                           null);
                sesion.setAttribute("cathousetype.HTID", lTmp);
            }
            if (sesion.getAttribute("catowntype.OWNID") == null) {
                CatOwnTypeDO doOrder = new CatOwnTypeDO();
                doOrder.setOwnDescription("");
                List lTmp = 
                    CatOwnTypeDAO.select((CatOwnTypeDO)null, doOrder, null);
                sesion.setAttribute("catowntype.OWNID", lTmp);
            }

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

}
