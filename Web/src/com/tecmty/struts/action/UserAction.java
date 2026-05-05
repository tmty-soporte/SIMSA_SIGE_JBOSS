package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatJobTitleDO;
import com.tecmty.db.bean.CatPayEmpDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DepartamentosDO;
import com.tecmty.db.bean.RolesDO;
import com.tecmty.db.bean.UserXRolesDO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.CatJobTitleDAO;
import com.tecmty.db.dao.CatPayEmpDAO;
import com.tecmty.db.dao.DepartamentosDAO;
import com.tecmty.db.dao.RolesDAO;
import com.tecmty.db.dao.UserXRolesDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.UserForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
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

import sun.misc.BASE64Encoder;


public class UserAction extends ActionBase {
    private static Log log = LogFactory.getLog(UserAction.class);
    
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }

        UserForm forma = (UserForm)form;
        
        if ("self.insert".equals(forma.getAxn())) {
            request.setAttribute("ins","0");
            sRet = "editRow";

        }
        
            if ("insertUsers".equals(forma.getAxn())){
                List lUsers = new ArrayList();
                    
                Connection con = null;
                
                try
                {
                con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                              
                    UsersVO doTmp = new UsersVO();
                    doTmp.setUserId(forma.getUserId4e());
                    if(find(doTmp,null).size() == 0){
                    //insertar en cat_user
                        insert(buildRowForInsert(forma, request), con);
                        //insertar en userxroles
                        String INSERT_UXR_SQL = 
                        "INSERT INTO USER_X_ROLES (USER_ID, ROL_ID, UXR_STATUS) VALUES (?, ?, ?)";
                       
                      
                            List lParam= new ArrayList();
                            
                            lParam.add(new String(forma.getUserId4e()));
                            lParam.add(new Long(forma.getRolId4e()));
                            lParam.add(new String(Constants.ACTIV));
                            
                            DataAccessObject.executeUpdate(INSERT_UXR_SQL, lParam, con, new ConnectorVO());
                            
                            request.setAttribute("correcto",Constants.CORRECTO); 
                            request.setAttribute("ins","0");
                      
                      
                    }else{
                        request.setAttribute("usuarioRegistrado",Constants.USUARIO_REGISTRADO);
                        request.setAttribute("ins","0");
                    }
                    con.commit();
                    lUsers = find(buildFilterForFind(forma, request), null);
                    int pgSize = us.getPageSize();
                    pager.setPager(lUsers);
                    pager.setPageSize(pgSize);
                    //sRet = "editRow";
                    sRet = "success";
                } catch (SQLException e) {
                                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                                ActionErrors aes = getErrors(request);
                                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                                saveErrors(request, aes);
                                try {
                                    
                                    if (con != null)
                                        con.rollback();
                                } catch (SQLException ex) {
                                    log.error(e.getMessage());
                                }
                            }
                            finally {
                                                try {
                                                    if (con != null)
                                                        con.close();
                                                } catch (SQLException e) {
                                                    log.error(e.getMessage());
                                                }
                                            }
               
            }
            
        if ("self.edit".equals(forma.getAxn())) { // edita el registro especificado
            String[] c=forma.getCbId();
            String cad = c[0];
            UsersVO doTmp = new UsersVO();
            doTmp.setUserId(cad.split("_")[0]);
            UsersVO doRow = (UsersVO)edit2(doTmp, null);
            forma.setUserId4e(doRow.getUserId());
            forma.setNombre4e(doRow.getName());
            forma.setApPaterno4e(doRow.getLastName1());
            forma.setApMaterno4e(doRow.getLastName2());
            forma.setPass4e("");
            forma.setStatus4e(doRow.getStatus());
            forma.setMail4e(doRow.getEmail());
            forma.setTipoEmpleado4e(Long.toString(doRow.getPaymentFreqId()));
            forma.setDepartamento4e(Long.toString(doRow.getDeptId()));
            forma.setTituloTrabajo4e(Long.toString(doRow.getJobTitleId()));
            forma.setStatusAplicacion4e(doRow.getAppStatus());
            
            
            /*List doTmp2 = getRoles(doTmp, null);
            sesion.setAttribute("rolComboM", (Object)doTmp2);*/
           
            request.setAttribute("ins","1");
            sRet = "editRow";
        }
        
        if ("self.asign".equals(forma.getAxn())) {
            String[] c=forma.getCbId();
            String cad = c[0];
            UsersVO doTmp = new UsersVO();
            doTmp.setUserId(cad.split("_")[0]);
            UsersVO doRow = (UsersVO)edit2(doTmp, null);
            forma.setUserId4e(doRow.getUserId());
            /*forma.setNombre4e(doRow.getName());
            forma.setApPaterno4e(doRow.getLastName1());
            forma.setApMaterno4e(doRow.getLastName2());
            forma.setPass4e("");
            forma.setStatus4e(doRow.getStatus());
            forma.setMail4e(doRow.getEmail());
            forma.setTipoEmpleado4e(Long.toString(doRow.getPaymentFreqId()));
            forma.setDepartamento4e(Long.toString(doRow.getDeptId()));
            forma.setTituloTrabajo4e(Long.toString(doRow.getJobTitleId()));
            forma.setStatusAplicacion4e(doRow.getAppStatus());*/
            List doTmp2 = getRoles(doTmp, null);
            sesion.setAttribute("rolComboM", (Object)doTmp2);
            request.setAttribute("ins","2");
            sRet = "editRow";
        }
        
        
        if ("edita".equals(forma.getAxn())) {
            Connection con = null;
            //PreparedStatement pstmt= null;
           // ResultSet rs=null;
            List lUsers = new ArrayList();
            try
            {
            con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
       
                            UsersVO doTmp = new UsersVO();
                            doTmp.setUserId(forma.getUserId4e());
                            if(find(doTmp,null).size() > 0){
                        //actualiza en roles
                         UsersDO doFilter2 =(UsersDO)buildFilterForUpdate(forma, request);
                         UsersDO doRow = (UsersDO)buildRowForUpdate(forma, request);
                         update(doRow, doFilter2,con);
                        /*// ACTUALIZA EN USER POR ROLES
                            long c=0;
                            String SELECT_UXR_SQL = 
                            "SELECT count(USER_ID) user_id FROM USER_X_ROLES WHERE UXR_STATUS='INACTIVO' AND USER_ID= ? ";
                            pstmt = con.prepareStatement(SELECT_UXR_SQL);
                            String uid=forma.getUserId4e();
                             pstmt.setString (1, uid); 
                            rs = pstmt.executeQuery(); 
                            if (rs.next())
                                c= rs.getLong(1);
                            
                          if(c > 0){
                              String UPDATE_UXR_SQL = 
                              "UPDATE USER_X_ROLES SET UXR_STATUS= ? WHERE USER_ID= ?";
                              List lParam3= new ArrayList();
                              lParam3.add(new String(Constants.ACTIV));
                              lParam3.add(new String(forma.getUserId4e()));
                              DataAccessObject.executeUpdate(UPDATE_UXR_SQL, lParam3, con, new ConnectorVO());
                          }
                          else {
                              String INSERT_UXR_SQL = 
                              "INSERT INTO USER_X_ROLES (USER_ID, ROL_ID, UXR_STATUS) VALUES (?, ?, ?)";
                              List lParam1= new ArrayList();
                              lParam1.add(new String(forma.getUserId4e()));
                              lParam1.add(new Long(forma.getRolId4e()));
                              lParam1.add(new String(Constants.ACTIV));
                              DataAccessObject.executeUpdate(INSERT_UXR_SQL, lParam1, con, new ConnectorVO());
                          }*/
                        
                        
                            con.commit();
                        request.setAttribute("correcto",Constants.CORRECTO);
                          sRet = "success";
                        }
           
                //con.rollback();
                lUsers = find(buildFilterForFind(forma, request), null);
                int pgSize = us.getPageSize();
                pager.setPager(lUsers);
                pager.setPageSize(pgSize);
                
            } catch (SQLException e) {
                                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                                ActionErrors aes = getErrors(request);
                                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                                saveErrors(request, aes);
                                try {
                                    
                                    if (con != null)
                                        con.rollback();
                                } catch (SQLException ex) {
                                    log.error(e.getMessage());
                                }
                            }
                            finally {
                                                try {
                                                    if (con != null)
                                                    {
                                                        con.close();
                                                       // try{rs.close();}catch (SQLException e){log.error(e.getMessage());}  
                                                        //try{pstmt.close();}catch (SQLException e){log.error(e.getMessage());} 
                                                    }
                                                } catch (SQLException e) {
                                                    log.error(e.getMessage());
                                                }
                                            }
        }
        
        if ("asignaRoles".equals(forma.getAxn())) {
            Connection con = null;
            PreparedStatement pstmt= null;
            ResultSet rs=null;
            List lUsers = new ArrayList();
            try
            {
            con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
            
                            UsersVO doTmp = new UsersVO();
                            doTmp.setUserId(forma.getUserId4e());
                            if(find(doTmp,null).size() > 0){
                        /*//actualiza en roles
                         UsersDO doFilter2 =(UsersDO)buildFilterForUpdate(forma, request);
                         UsersDO doRow = (UsersDO)buildRowForUpdate(forma, request);
                         update(doRow, doFilter2,con);*/
                        // ACTUALIZA EN USER POR ROLES
                            long c=0;
                            String SELECT_UXR_SQL = 
                            "SELECT count(USER_ID) user_id FROM USER_X_ROLES WHERE UXR_STATUS='INACTIVO' AND USER_ID= ? ";
                            pstmt = con.prepareStatement(SELECT_UXR_SQL);
                            String uid=forma.getUserId4e();
                             pstmt.setString (1, uid); 
                            rs = pstmt.executeQuery(); 
                            if (rs.next())
                                c= rs.getLong(1);
                            
                          if(c > 0){
                              String UPDATE_UXR_SQL = 
                              "UPDATE USER_X_ROLES SET UXR_STATUS= ? WHERE USER_ID= ?";
                              List lParam3= new ArrayList();
                              lParam3.add(new String(Constants.ACTIV));
                              lParam3.add(new String(forma.getUserId4e()));
                              DataAccessObject.executeUpdate(UPDATE_UXR_SQL, lParam3, con, new ConnectorVO());
                          }
                          else {
                              String INSERT_UXR_SQL = 
                              "INSERT INTO USER_X_ROLES (USER_ID, ROL_ID, UXR_STATUS) VALUES (?, ?, ?)";
                              List lParam1= new ArrayList();
                              lParam1.add(new String(forma.getUserId4e()));
                              lParam1.add(new Long(forma.getRolId4e()));
                              lParam1.add(new String(Constants.ACTIV));
                              DataAccessObject.executeUpdate(INSERT_UXR_SQL, lParam1, con, new ConnectorVO());
                          }
                        
                        
                            con.commit();
                        request.setAttribute("correcto",Constants.CORRECTO);
                          sRet = "success";
                        }
            
                //con.rollback();
                lUsers = find(buildFilterForFind(forma, request), null);
                int pgSize = us.getPageSize();
                pager.setPager(lUsers);
                pager.setPageSize(pgSize);
                
            } catch (SQLException e) {
                                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                                ActionErrors aes = getErrors(request);
                                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                                saveErrors(request, aes);
                                try {
                                    
                                    if (con != null)
                                        con.rollback();
                                } catch (SQLException ex) {
                                    log.error(e.getMessage());
                                }
                            }
                            finally {
                                                try {
                                                    if (con != null)
                                                    {
                                                        con.close();
                                                        try{rs.close();}catch (SQLException e){log.error(e.getMessage());}  
                                                        try{pstmt.close();}catch (SQLException e){log.error(e.getMessage());} 
                                                    }
                                                } catch (SQLException e) {
                                                    log.error(e.getMessage());
                                                }
                                            }
        }
        
        if ("borrar".equals(forma.getAxn())) {
            Connection con = null;
            List lUsers = new ArrayList();
            String elimi=
            "update user_x_roles set uxr_status= 'INACTIVO' where user_id = ? and rol_id= ? ";
            try
            {
            con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
        
                String[] sTmp = forma.getCbId();
                for(int i =0; i<forma.getCbId().length; i++ )
                {
                String cad = sTmp[i];
                UserXRolesDO doTmp = new UserXRolesDO();
                doTmp.setUserId(cad.split("_")[0]);
                doTmp.setRolId(Long.parseLong(cad.split("_")[1]));
                List regs = find3(doTmp, null);
                if(regs!= null && regs.size()>0)  {
                List lParam = new ArrayList();
                    lParam.add(new String(cad.split("_")[0]));
                    lParam.add(new Long(cad.split("_")[1]));
                DataAccessObject.executeUpdate(elimi, lParam, null, new ConnectorVO());
                    
                }
                }
                con.commit();
                lUsers = find(buildFilterForFind(forma, request), null);
                int pgSize = us.getPageSize();
                pager.setPager(lUsers);
                pager.setPageSize(pgSize);
                
            } catch (SQLException e) {
                                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                                ActionErrors aes = getErrors(request);
                                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                                saveErrors(request, aes);
                                try {
                                    
                                    if (con != null)
                                        con.rollback();
                                } catch (SQLException ex) {
                                    log.error(e.getMessage());
                                }
                            }
                            finally {
                                                try {
                                                    if (con != null)
                                                    {
                                                        con.close();
                                                        
                                                    }
                                                } catch (SQLException e) {
                                                    log.error(e.getMessage());
                                                }
                                            }
        }
        
        return sRet;
    }
    
 
    protected List find3(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = UserXRolesDAO.getRoles((UserXRolesDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected void do2form4edit(DataObject sourceDO, FormBase form)   {
    }
    
    protected DataObject edit2(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)UsersDAO.getBusq2((UsersVO)doFilter).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List getRoles(UsersVO doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = UsersDAO.getRol((UsersVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
        
       
    }
    
   
    
    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)UsersDAO.select((UsersDO)doFilter, (UsersDO)null, 
                                                conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        UsersDO doRow = new UsersDO();
        try {
            String id = form.getCbId()[0];
            doRow.buildPk(id);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new SCAException("NO_ROW_SELECTED");
        }
        return doRow;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = UsersDAO.insert((UsersDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        UserForm forma = (UserForm)form;
        UsersDO doRow = new UsersDO();

        String sTmp = null;
                doRow.setEmployeeId(0);
            if ((sTmp = forma.getUserId4e()) != null && sTmp.length() != 0){
                doRow.setUserId(sTmp);
                    sTmp=forma.getPass4e();
                doRow.setPassword(encPwd(sTmp));
                }
            if ((sTmp = forma.getNombre4e()) != null && sTmp.length() != 0)
                doRow.setName(sTmp);
            if ((sTmp = forma.getApPaterno4e()) != null && sTmp.length() != 0)
                doRow.setLastName1(sTmp);
            if ((sTmp = forma.getApMaterno4e()) != null && sTmp.length() != 0)
                doRow.setLastName2(sTmp);
            if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setStatus(sTmp);
            if ((sTmp = forma.getDepartamento4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setDeptId(Long.parseLong(sTmp));
            if ((sTmp = forma.getStatusAplicacion4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setAppStatus(sTmp);
            if ((sTmp = forma.getTipoEmpleado4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setPaymentFreqId(Long.parseLong(sTmp));
            if ((sTmp = forma.getTituloTrabajo4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setJobTitleId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMail4e()) != null)
                doRow.setEmail(sTmp);
                
           

        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
UsersDAO.update((UsersDO)doRow, (UsersDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        UserForm forma = (UserForm)form;
        UsersDO doRow = new UsersDO();

        String sTmp = null;
        
        if ((sTmp = forma.getNombre4e()) != null && sTmp.length() != 0)
            doRow.setName(sTmp);
        if ((sTmp = forma.getApPaterno4e()) != null && sTmp.length() != 0)
            doRow.setLastName1(sTmp);
        if ((sTmp = forma.getApMaterno4e()) != null && sTmp.length() != 0)
            doRow.setLastName2(sTmp);
        if ((sTmp = forma.getPass4e()) != null && sTmp.length() != 0)
            doRow.setPassword(encPwd(sTmp));
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setStatus(sTmp);
        if ((sTmp = forma.getDepartamento4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setDeptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getStatusAplicacion4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setAppStatus(sTmp);
        if ((sTmp = forma.getTipoEmpleado4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setPaymentFreqId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTituloTrabajo4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setJobTitleId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMail4e()) != null)
            doRow.setEmail(sTmp);

        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        UsersDO doRow = new UsersDO();
        UserForm forma = (UserForm)form;
        doRow.setUserId(forma.getUserId4e());
         
        return doRow;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = UsersDAO.deleteMany(doList, conGlobal);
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
            UsersDO doFilter = new UsersDO();
            doFilter.buildPk(ids[i]);
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = UsersDAO.getUsers((UsersVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        UserForm forma = (UserForm)form;
        UsersVO doRow = new UsersVO();

        String sTmp = null;
        if ((sTmp = forma.getUserId()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp);
        if ((sTmp = forma.getPassword()) != null && sTmp.length() != 0)
            doRow.setPassword(sTmp);
        if ((sTmp = forma.getNombre()) != null && sTmp.length() != 0)
            doRow.setName(sTmp);
        if ((sTmp = forma.getApPaterno()) != null && sTmp.length() != 0)
            doRow.setLastName1(sTmp);
        if ((sTmp = forma.getApMaterno()) != null && sTmp.length() != 0)
            doRow.setLastName2(sTmp);
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setStatus(sTmp);
        if ((sTmp = forma.getDepartamento()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setDeptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getStatusAplicacion()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setAppStatus(sTmp);
        if ((sTmp = forma.getTipoEmpleado()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setPaymentFreqId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTituloTrabajo()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setJobTitleId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRolId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setRolId(Long.parseLong(sTmp));
        return doRow;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("departamentoCombo") == null) {
                DepartamentosDO doOrder = new DepartamentosDO();
                doOrder.setDeptoName("");
                List lTmp = 
                    DepartamentosDAO.select((DepartamentosDO)null, doOrder, 
                                            null);
                DepartamentosDO dotmp = new DepartamentosDO();
                dotmp.setDeptoId(-1);
                dotmp.setDeptoName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("departamentoCombo", (Object)lTmp);
            }
            if (sesion.getAttribute("tituloTrabajoCombo") == null) {
                CatJobTitleDO doOrder = new CatJobTitleDO();
                doOrder.setJobTitleName("");
                List lTmp = 
                    CatJobTitleDAO.select((CatJobTitleDO)null, doOrder, 
                                            null);
                CatJobTitleDO dotmp = new CatJobTitleDO();
                dotmp.setJobTitleId(-1);
                dotmp.setJobTitleName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tituloTrabajoCombo", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoEmpleadoCombo") == null) {
                CatPayEmpDO doOrder = new CatPayEmpDO();
                doOrder.setPaymentFreqId(0);
                List lTmp = 
                    CatPayEmpDAO.select((CatPayEmpDO)null, doOrder, 
                                            null);
                CatPayEmpDO dotmp = new CatPayEmpDO();
                dotmp.setPaymentFreqId(-1);
                dotmp.setEmpType("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tipoEmpleadoCombo", (Object)lTmp);
            }

            if (sesion.getAttribute("statusCombo") == null) {
                List lTmp = UsersDAO.getEstatus();
                lTmp.add(0,new ComboBean("-1", ""));
                sesion.setAttribute("statusCombo", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("statusAppCombo") == null) {
                List lTmp = UsersDAO.getEstatusAplicacion();
                lTmp.add(0,new ComboBean("-1", ""));
                sesion.setAttribute("statusAppCombo", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("departamentoComboEdit") == null) {
                DepartamentosDO doOrder = new DepartamentosDO();
                doOrder.setDeptoName("");
                List lTmp = 
                    DepartamentosDAO.select((DepartamentosDO)null, doOrder, 
                                            null);
                sesion.setAttribute("departamentoComboEdit", (Object)lTmp);
            }
            if (sesion.getAttribute("tituloTrabajoComboEdit") == null) {
                CatJobTitleDO doOrder = new CatJobTitleDO();
                doOrder.setJobTitleName("");
                List lTmp = 
                    CatJobTitleDAO.select((CatJobTitleDO)null, doOrder, 
                                            null);
                sesion.setAttribute("tituloTrabajoComboEdit", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoEmpleadoComboEdit") == null) {
                CatPayEmpDO doOrder = new CatPayEmpDO();
                doOrder.setPaymentFreqId(0);
                List lTmp = 
                    CatPayEmpDAO.select((CatPayEmpDO)null, doOrder, 
                                            null);
                sesion.setAttribute("tipoEmpleadoComboEdit", (Object)lTmp);
            }

            if (sesion.getAttribute("statusComboEdit") == null) {
                sesion.setAttribute("statusComboEdit", 
                                    (Object)UsersDAO.getEstatus());
            }
            if (sesion.getAttribute("statusAppComboEdit") == null) {
                sesion.setAttribute("statusAppComboEdit", 
                                    (Object)UsersDAO.getEstatusAplicacion());
            }
            
            if (sesion.getAttribute("rolCombo") == null) {
                RolesDO doOrder = new RolesDO();
                doOrder.setRolName("");
                List lTmp = 
                    RolesDAO.select((RolesDO)null, doOrder, 
                                            null);
                RolesDO dotmp = new RolesDO();
                dotmp.setRolId(-1);
                dotmp.setRolName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("rolCombo", (Object)lTmp);
            }
            
            if (sesion.getAttribute("rolComboEdit") == null) {
                RolesDO doOrder = new RolesDO();
                doOrder.setRolName("");
                List lTmp = 
                    RolesDAO.select((RolesDO)null, doOrder, 
                                            null);
                sesion.setAttribute("rolComboEdit", (Object)lTmp);
            }
            
            if (sesion.getAttribute("rolComboM") == null) {
                RolesDO doOrder = new RolesDO();
                doOrder.setRolName("");
                List lTmp =new ArrayList();
                RolesDO dotmp = new RolesDO();
                dotmp.setRolId(-1);
                dotmp.setRolName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("rolComboM", (Object)lTmp);
            }
            
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        // con el nombre de la clase buscamos en 
        user.getPermisos(UserAction.class.getSimpleName());
        return true;
    }
    
    private static String encPwd(String passwd) throws SCAException {
    try {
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
      }catch (NoSuchAlgorithmException e) {
                throw new SCAException(e);
      }
        
    }
    
    /*private static String desPwd(String passwd) {
   
            String hash = new String(Base64Coder.decode(passwd));
            log.debug("password desencriptado: " + hash);
            return hash;
     
        
    }*/
}
