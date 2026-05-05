package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.HisInvoiceVO;
import com.tecmty.db.bean.ReportSATLogDO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.ReportSATLogDAO;
import com.tecmty.mngr.ReporteSATMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ReporteSATForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class ReporteSATAction extends ActionBase{
    private static Log log = LogFactory.getLog(FacturaClienteAction.class);

    
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws SCAException {
       String sRet = "success";
       if (pager != null) {
           pager.setPager(null);
           log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
       }
       FormBase forma = (FormBase)form;
       

               if ("generaArchivo".equals(forma.getAxn())) {
                   FormBase lf = (FormBase)form;
                   ReporteSATForm rPeriodo = (ReporteSATForm)lf;
                   Connection con = null;
                   try {
                       
                       con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                     Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                                     Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                   
                       String esq="1";
                       String ext=".txt";
                       String ayos=rPeriodo.getAno();
                       String meses=rPeriodo.getMes();
                       String nombreSQL=
                        "SELECT '"+esq+"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'RFC_COMPANY')\n" + 
                          "||'"+meses+"'||'"+ayos+"'||'"+ext+"'" + 
                          " NOMBRE_ARCH FROM DUAL";
                      /* "SELECT '"+esq+"'||(SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'RFC_COMPANY')\n" + 
                       "||TO_CHAR(ADD_MONTHS(TO_DATE('01/'||SUBSTR(?,5,2)||'/'||SUBSTR(?,1,4),'DD/MM/YYYY'),1),'MM')" + 
                       "||TO_CHAR(ADD_MONTHS(TO_DATE('01/'||SUBSTR(?,5,2)||'/'||SUBSTR(?,1,4),'DD/MM/YYYY'),1),'YYYY')||'"+ext+"'" + 
                       " NOMBRE_ARCH FROM DUAL";*/
                       
                        //String period=rPeriodo.getPeriodo();
                       
                        PreparedStatement stmtNumTotal= null;
                        ResultSet rsetNumTotal = null;
                        stmtNumTotal = con.prepareStatement(nombreSQL);
                        /*stmtNumTotal.setString(1,period);
                        stmtNumTotal.setString(2,period);
                        stmtNumTotal.setString(3,period);
                        stmtNumTotal.setString(4,period);*/
                        rsetNumTotal = stmtNumTotal.executeQuery();
                        String nombre="";
                        while (rsetNumTotal.next()) {
                            nombre = rsetNumTotal.getString("NOMBRE_ARCH");
                        }
                        stmtNumTotal.close();
                        rsetNumTotal.close();
                        
                        ReportSATLogDO lFilter= new ReportSATLogDO();
                        lFilter.setFileName(nombre);
                        List regs = find(lFilter, con);
                        
                        if(regs!=null && regs.size()>0) {
                            //rPeriodo.setPeriod(period);
                             rPeriodo.setAnosH(ayos);
                             rPeriodo.setMesesH(meses);
                            rPeriodo.setNameH(nombre);
                            request.setAttribute("reporteDuplicado", 
                                                  Constants.REPORTE_DUPLICADO);
                        }
                        else {
                            //generar archivo
                            generateRep(meses,ayos,con);
                            //insertar en tabla
                             ReportSATLogDO doRow= (ReportSATLogDO) buildRowForInsert(nombre, request);
                             insert(doRow, con);
                             request.setAttribute("reporteSatisfactorio", 
                                                  "El reporte "+nombre+" ha sido generado satisfactoriamente.");
                        }
                           con.commit();
                           //con.rollback();
                    
                    } catch (SQLException e) {
                       log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                       ActionErrors aes = getErrors(request);
                       aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                       saveErrors(request, aes);
                       try {
                           
                           if (con != null)
                               con.rollback();
                           //GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA,lNumberProcess,null);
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
                   List regs = null;
                   
                   
                   rPeriodo.setAno("-1");
                   rPeriodo.setMes("-1");
                   HttpSession sesion = request.getSession();
                   UserSession us = (UserSession)sesion.getAttribute("session.user");
                   int pgSize = us.getPageSize();
                   pager.setPager(regs);
                   pager.setPageSize(pgSize);
                   sRet = "success";

               }
               
       if ("generaArchivo2".equals(forma.getAxn())) {
           FormBase lf = (FormBase)form;
           ReporteSATForm rPeriodo = (ReporteSATForm)lf;
           Connection con = null;
           try {
               
               con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                             Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                             Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
           
               
                //generar archivo
                    generateRep(rPeriodo.getMesesH(),rPeriodo.getAnosH(),con);
                    //insertar en tabla
                     ReportSATLogDO doRow= (ReportSATLogDO) buildRowForInsert(rPeriodo.getNameH(), request);
                     insert(doRow, con);
                request.setAttribute("reporteSatisfactorio", 
                                     "El reporte "+rPeriodo.getNameH()+" ha sido generado satisfactoriamente.");
                   con.commit();
                   //con.rollback();
            
            } catch (SQLException e) {
               log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
               ActionErrors aes = getErrors(request);
               aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
               saveErrors(request, aes);
               try {
                   
                   if (con != null)
                       con.rollback();
                   //GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA,lNumberProcess,null);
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
           List regs = null;
           rPeriodo.setAnosH("");
           rPeriodo.setMesesH("");
           rPeriodo.setNameH("");
           rPeriodo.setAno("-1");
           rPeriodo.setMes("-1");
           HttpSession sesion = request.getSession();
           UserSession us = (UserSession)sesion.getAttribute("session.user");
           int pgSize = us.getPageSize();
           pager.setPager(regs);
           pager.setPageSize(pgSize);
           sRet = "success";

       }
       
       
       
       return sRet;
       
   }
   
    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }
    
    protected int insert(DataObject doRow,  
                         Connection conGlobal) throws SCAException {
       int iRet = 0;
        try {
        
            iRet = 
        ReportSATLogDAO.insert((ReportSATLogDO)doRow, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());

        }
        return iRet;
    }

    
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        /*int iRet = 0;
        try {
            iRet = 
        HisInvoiceFoliosDAO.update(( HisInvoiceFoliosDO)doRow, ( HisInvoiceFoliosDO)doFilter, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());

        }
        return iRet;*/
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
            lRet = ReporteSATMngr.getName(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
     
    }
    
    protected DataObject buildRowForInsert( String nombre,
                                           HttpServletRequest request) {
        
        ReportSATLogDO doRow = new ReportSATLogDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        doRow.setFileName(nombre);
        doRow.setCreatedDatetime(dNow);
        doRow.setCreatedUser(user.getUserId());
        
        return doRow;
    }

    
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        /*FacturaClienteForm forma = (FacturaClienteForm)form;
        HisInvoiceFoliosVO doRow = new HisInvoiceFoliosVO();

        String sTmp = null;

        if ((sTmp = forma.getFolId() ) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        
       return doRow;*/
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

    

    /**Es la funcion necesaria para mostrar la informacion de los combos
     * @param sesion La informacion de los combos siempre es mostrada cuando esta en session
     * @param request
     * @param form 
     */
     protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                              FormBase form) {
         super.setCombos(sesion, request, form);
         try{
             if (sesion.getAttribute("reporteSAT.ano") == null) {
                 List lAnos = HisInvoiceDAO.getInvoiceAnos();
                 List lTmp = new ArrayList();
                 for(int i =0; i < lAnos.size();i++){
                     String ano = ((HisInvoiceVO)lAnos.get(i)).getAno();
                     ComboBean cbTmp = new ComboBean(ano,ano);
                     lTmp.add(cbTmp);
                 }
             ComboBean cb = new ComboBean("","");
             lTmp.add(0,cb);
             sesion.setAttribute("reporteSAT.ano",(Object)lTmp);
             }
             
             if (request.getAttribute("reporteSAT.mes") == null) {
                 List lTmp = new ArrayList();
                 HisInvoiceVO doTmp = new HisInvoiceVO();
                 doTmp.setMes("");
                 lTmp.add(0, doTmp);
                 request.setAttribute("reporteSAT.mes", (Object)lTmp);
             }
         } catch (SQLException e) {
                 log.error("Error al obtener los combos", e);
         }
     }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
    
    private void generateRep(String m,String a, Connection con) throws SQLException,SCAException {
    //GENERAMOS ARCHIVO FISICO
            ReporteSATMngr.generateReporteSAT(m,a,con);
    }


    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }
}
