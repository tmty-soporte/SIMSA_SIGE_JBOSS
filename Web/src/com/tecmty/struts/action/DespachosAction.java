package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.LegalDepartmentDO;
import com.tecmty.db.bean.UserXRolesDO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.dao.LegalDepartmentDAO;
import com.tecmty.db.dao.UserXRolesDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.struts.form.DespachosForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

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

import sun.misc.BASE64Encoder;


public class DespachosAction extends ActionBase {
    private static Log log = LogFactory.getLog(DespachosAction.class);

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
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
            ((DespachosForm)forma).setLdeptDescription("");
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
        int iRet = 0;
        if (doRow != null)
            try {
                if (conGlobal == null)
                    conGlobal = 
                            DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                                                      Constants.PASSWORD, 
                                                      Constants.DATASOURCE_NAME, 
                                                      Constants.DATA_SOURCE_CONNECTION, 
                                                      Constants.DRIVER);
                UsersDO userRow = new UsersDO();
                LegalDepartmentDO doLegal = (LegalDepartmentDO)doRow;
                userRow.setEmployeeId(0);

                try {
                    String pasword = encriptaPwd(doLegal.getUserId());
                    userRow.setPassword(pasword);
                    userRow.setUserId(doLegal.getUserId());
                } catch (NoSuchAlgorithmException e) {
                    log.error(e.getMessage());
                }

                userRow.setLastName1(" ");
                userRow.setLastName2(" ");
                userRow.setName(doLegal.getLdeptDescription());
                userRow.setAppStatus(Constants.ACTIVO);
                userRow.setStatus(Constants.ACTIVO);
                userRow.setDeptId(LegalDepartmentDAO.getIdDeptfromCDepartments(Constants.JURIDICO));
                userRow.setJobTitleId(LegalDepartmentDAO.getIdJobTitle(Constants.DESPACHO_DE_JURIDICO));

                UsersDAO.insert((UsersDO)userRow, 
                                conGlobal); //Insercion en CAT_USERS

                UserXRolesDO uxrRow = new UserXRolesDO();
                uxrRow.setUserId(userRow.getUserId());
                uxrRow.setRolId(LegalDepartmentDAO.getRolIdFromRoles(Constants.DESPACHO));
                uxrRow.setUxrStatus(Constants.ACTIV);

                UserXRolesDAO.insert(uxrRow, 
                                     conGlobal); //Insercion en USER_X_ROLES

                iRet = 
LegalDepartmentDAO.insert((LegalDepartmentDO)doRow, conGlobal); //Insercion en LEGAL_DEPARTMENT
                conGlobal.commit();
            } catch (SQLException e) {
                try {
                    conGlobal.rollback();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
                throw new SCAException(e);
            } finally {
                try {
                    conGlobal.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                LegalDepartmentDO doRow = new LegalDepartmentDO();
                LegalDepartmentDO doFilter = (LegalDepartmentDO)it.next();
                doRow.setLdeptStatus(Constants.INACTIV);
                iRet = LegalDepartmentDAO.update(doRow, doFilter, conGlobal);

                UsersDO doUser = new UsersDO();
                UsersDO doFilterUser = new UsersDO();
                UserXRolesDO doUserXRoles = new UserXRolesDO();
                UserXRolesDO doFilterUserXRoles = new UserXRolesDO();

                doUser.setStatus(Constants.INACTIVO);
                doUser.setAppStatus(Constants.INACTIVO);
                doUserXRoles.setUxrStatus(Constants.INACTIV);

                String userId = 
                    ((LegalDepartmentDO)find(doFilter, conGlobal).get(0)).getUserId();
                doFilterUser.setUserId(userId);
                doFilterUserXRoles.setUserId(userId);

                UsersDAO.update(doUser, doFilterUser, conGlobal);
                UserXRolesDAO.update(doUserXRoles, doFilterUserXRoles, 
                                     conGlobal);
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
            if (conGlobal == null)
                conGlobal = 
                        DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                                                  Constants.PASSWORD, 
                                                  Constants.DATASOURCE_NAME, 
                                                  Constants.DATA_SOURCE_CONNECTION, 
                                                  Constants.DRIVER);
            iRet = 
LegalDepartmentDAO.update((LegalDepartmentDO)doRow, (LegalDepartmentDO)doFilter, 
                          conGlobal); //Edicion en LEGAL_DEPARTMENT

            UsersDO doUser = new UsersDO();
            UsersDO doFilterUser = new UsersDO();
            UserXRolesDO doUserXRoles = new UserXRolesDO();
            UserXRolesDO doFilterUserXRoles = new UserXRolesDO();
            LegalDepartmentDO doTmp = (LegalDepartmentDO)doRow;

            if (doTmp.getLdeptStatus().equals(Constants.ACTIV)) {
                doUser.setStatus(Constants.ACTIVO);
                doUser.setAppStatus(Constants.ACTIVO);
                doUserXRoles.setUxrStatus(Constants.ACTIV);
            } else {
                doUser.setStatus(Constants.INACTIVO);
                doUser.setAppStatus(Constants.INACTIVO);
                doUserXRoles.setUxrStatus(Constants.INACTIV);
            }
            doUser.setLastName1(doTmp.getLdeptDescription());
            doUser.setLastName2(doTmp.getLdeptDescription());
            doUser.setName(doTmp.getLdeptDescription());

            doFilterUser.setUserId(doTmp.getUserId());
            doFilterUserXRoles.setUserId(doTmp.getUserId());

            UsersDAO.update(doUser, doFilterUser, 
                            conGlobal); // Edicion en CAT_USERS
            UserXRolesDAO.update(doUserXRoles, doFilterUserXRoles, 
                                 conGlobal); //EDicion en USER_X_ROLES
            conGlobal.commit();

        } catch (SQLException e) {
            try {
                conGlobal.rollback();
            } catch (SQLException ex) {
                log.error(ex.getMessage());
            }
            throw new SCAException(e);
        } finally {
            try {
                conGlobal.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)LegalDepartmentDAO.select((LegalDepartmentDO)doFilter, 
                                                          (LegalDepartmentDO)null, 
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
            LegalDepartmentDO doOrder = new LegalDepartmentDO();
            doOrder.setLdeptDescription("");
            lRet = 
LegalDepartmentDAO.select((LegalDepartmentDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        DespachosForm forma = (DespachosForm)form;
        LegalDepartmentDO doRow = new LegalDepartmentDO();
        String sTmp = null;
        if ((sTmp = forma.getLdeptId4e()) != null && sTmp.length() != 0)
            doRow.setLdeptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdeptDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdeptDescription(sTmp);
        if ((sTmp = forma.getLdeptBoss4e()) != null && sTmp.length() != 0)
            doRow.setLdeptBoss(sTmp);
        doRow.setLdeptStatus(Constants.ACTIV); //Siempre será activo el estatus al dar de alta
        if ((sTmp = forma.getUserId()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp.trim());
        if (LegalDepartmentDAO.validateUserId(doRow.getUserId())) {
            request.setAttribute("usuario.existente", 
                                 Constants.USUARIO_EXISTENTE_DESPACHOS + 
                                 doRow.getUserId() + 
                                 Constants.USUARIO_EXISTENTE_DESPACHOS_2);
            return null;
        }
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            LegalDepartmentDO doFilter = new LegalDepartmentDO();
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
        DespachosForm forma = (DespachosForm)form;
        LegalDepartmentDO doRow = new LegalDepartmentDO();

        String sTmp = null;
        if ((sTmp = forma.getLdeptId4e()) != null && sTmp.length() != 0)
            doRow.setLdeptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdeptDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdeptDescription(sTmp);
        if ((sTmp = forma.getLdeptBoss4e()) != null && sTmp.length() != 0)
            doRow.setLdeptBoss(sTmp);
        if ((sTmp = forma.getLdeptStatus4e()) != null && sTmp.length() != 0)
            doRow.setLdeptStatus(sTmp);
        doRow.setUserId(forma.getUserId4e());

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        LegalDepartmentDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new LegalDepartmentDO();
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
        LegalDepartmentDO doRow = new LegalDepartmentDO();
        DespachosForm forma = (DespachosForm)form;
        doRow.setLdeptId(Long.parseLong(forma.getLdeptId4e()));

        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        LegalDepartmentDO doRow = (LegalDepartmentDO)sourceDO;
        DespachosForm forma = (DespachosForm)form;

        forma.setLdeptId4e("" + doRow.getLdeptId());
        forma.setLdeptDescription4e(doRow.getLdeptDescription());
        forma.setLdeptBoss4e(doRow.getLdeptBoss());
        forma.setLdeptStatus4e(doRow.getLdeptStatus());
        forma.setUserId4e(doRow.getUserId());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        DespachosForm forma = (DespachosForm)form;
        String axn = forma.getAxn();
        if ("popup.edit".equals(axn)) {
            request.setAttribute("despachos.edit", "");
        }
        if ("popup.insert".equals(forma.getAxn())) {
            request.setAttribute("despachos.insert", "");
        }
        if (request.getAttribute("despachos.tipoStatus") == null)
            request.setAttribute("despachos.tipoStatus", 
                                 (Object)Constants.getEstadosTACIN());
        if (request.getAttribute("despachos.tipoStatusEdit") == null)
            request.setAttribute("despachos.tipoStatusEdit", 
                                 (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        DespachosForm forma = (DespachosForm)form;
        LegalDepartmentDO doRow = new LegalDepartmentDO();

        String sTmp = null;
        if ((sTmp = forma.getLdeptId()) != null && sTmp.length() != 0)
            doRow.setLdeptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdeptDescription()) != null && sTmp.length() != 0)
            doRow.setLdeptDescription(sTmp);
        if ((sTmp = forma.getLdeptBoss()) != null && sTmp.length() != 0)
            doRow.setLdeptBoss(sTmp);
        if ((sTmp = forma.getLdeptStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setLdeptStatus(sTmp);
        return doRow;
    }

    public static String encriptaPwd(String passwd) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA");
        byte[] aBytes = passwd.getBytes();
        String sTmp = "";
        for (int i = 0; i < aBytes.length; i++)
            sTmp += aBytes[i] + ".";
        log.debug(sTmp);
        md.update(passwd.getBytes());
        String hash = new BASE64Encoder().encode(md.digest());
        log.debug("password encriptado: " + hash);
        return hash;
    }
}
