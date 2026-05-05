package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatReadersDO;
import com.tecmty.db.dao.CatReadersDAO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.struts.form.CatLecturistasForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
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


public class CatLecturistasAction extends ActionBase {

    /**This is the main action called from the Struts framework.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     */
    private static Log log = LogFactory.getLog(CatLecturistasAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        CatLecturistasForm formaLec = (CatLecturistasForm)form;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        int pgSize = us.getPageSize();
 
        if(connectToMariaDB())
            sesion.setAttribute("mariaDB","1");
        
        if ("insertReaders".equals(formaLec.getAxn())){
            List lReaders = new ArrayList();
            String sFilter = "";
                
            try{   
                sFilter = sFilter +" AND RDR.USER_ID = '"+ formaLec.getUserId4e() +"' "; 
                if(CatReadersDAO.getLecturistas(sFilter).size() == 0){
                    insert(buildRowForInsert(formaLec, request), null);
                }else{
                    request.setAttribute("lecturistaRegistrado",Constants.LECTURISTA_REGISTRADO);
                }
                lReaders = find(buildFilterForFind(formaLec, request), null);
            } catch (SQLException e) {
                log.error(e.getMessage());
            } catch (SCAException e) {
                log.error(e.getMessage());
            }
            pager.setPager(lReaders);
            pager.setPageSize(pgSize);
        }
        if ("deleteReaders".equals(formaLec.getAxn())){
            List lReaders = new ArrayList();
                
            try{   
                deleteMany(buildRowsForDelete(formaLec, request), null);
                lReaders = find(buildFilterForFind(formaLec, request), null);
            } catch (SCAException e) {
                if(e.getMessage().indexOf("ORA-02292") != -1){
                    request.setAttribute("imposibleBorrar",Constants.IMPOSIBLE_ELIMINAR_LECTURISTA);
                }
            }
            pager.setPager(lReaders);
            pager.setPageSize(pgSize);
        }
        
        return sRet;
    }

    protected boolean tieneAcceso(String path, FormBase form, UserSession user, 
                                     HttpServletRequest request) {
           return true;
       }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatReadersDO doRow = (CatReadersDO)sourceDO;
        CatLecturistasForm forma = (CatLecturistasForm)form;
        forma.setRdrId4e(Long.toString(doRow.getRdrId()));
        forma.setUserId4e(doRow.getUserId());
        forma.setUserPasswd4e(doRow.getPassword());
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)CatReadersDAO.select((CatReadersDO)doFilter, (CatReadersDO)null, 
                                                     conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }


    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatReadersDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatReadersDO();
            try {
                //String id = form.getCbId()[0];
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
            iRet = CatReadersDAO.insert((CatReadersDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatLecturistasForm forma = (CatLecturistasForm)form;
        CatReadersDO doRow = new CatReadersDO();

        String sTmp = null;

        if ((sTmp = forma.getUserId4e()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp);

        if ((sTmp = forma.getUserPasswd4e()) != null && sTmp.length() != 0)
            doRow.setPassword(sTmp);

        return doRow;
    }

    private boolean connectToMariaDB() {
        try {
            return "TRUE".equals(ConstantsMngr.getGeneralParameter("TRANS_TOMA_LECT"));
        } catch (SQLException e) {
            log.error("Error en la conexión a la base de datos");
            return false;
        }
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatReadersDAO.update((CatReadersDO)doRow, (CatReadersDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatLecturistasForm forma = (CatLecturistasForm)form;
        CatReadersDO doRow = new CatReadersDO();

        String sTmp = null;
        if ((sTmp = forma.getRdrId4e()) != null && sTmp.length() != 0)
            doRow.setRdrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getUserId4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setUserId(sTmp);
        if ((sTmp = forma.getUserPasswd4e()) != null && sTmp.length() != 0 && !sTmp.equals(""))
            doRow.setPassword(sTmp);

        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatReadersDO doRow = new CatReadersDO();
        CatLecturistasForm forma = (CatLecturistasForm)form;
        doRow.setRdrId(Long.parseLong(forma.getRdrId4e()));
        return doRow;
    }


    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {

                CatReadersDO doFilter = (CatReadersDO)it.next();

                iRet = CatReadersDAO.delete(doFilter, conGlobal);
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
            CatReadersDO doFilter = new CatReadersDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            //doFilter.setClnId(Long.parseLong(ids[i])); Esta linea se omitió
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            String sFilter = "";
            if (((CatReadersDO)doFilter).getRdrId() > -1 )
                sFilter = sFilter +" AND RDR.RDR_ID = "+ ((CatReadersDO)doFilter).getRdrId();
            if (((CatReadersDO)doFilter).getUserId() != null)
                sFilter = sFilter +" AND RDR.USER_ID = '"+ ((CatReadersDO)doFilter).getUserId() +"' "; 
            lRet = CatReadersDAO.getLecturistas(sFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatLecturistasForm forma = (CatLecturistasForm)form;
        CatReadersDO doRow = new CatReadersDO();
        String sTmp = null;
        if ((sTmp = forma.getRdrId()) != null && sTmp.length() != 0)
            doRow.setRdrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getUserId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setUserId(sTmp);
        return doRow;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("userId.FIND") == null) {
                List lTmp = CatReadersDAO.getReadersName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("userId.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("userId.EDIT") == null) {
                List lTmp = CatReadersDAO.getUsuariosName();
                sesion.setAttribute("userId.EDIT", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }
    
}
