package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AccxConceptsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.AccxConceptsDAO;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.AdmonServiciosForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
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


public class AdmonServiciosAction extends ActionBase {
    private static Log log = LogFactory.getLog(AdmonServiciosAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * (NULL):          Acción principal quien se encarga de borra el atributo de la sesión que utiliza para desplegar
     * en pantalla los datos del cliente.
     * findAccxCon:     Se lleva a cabo la busqueda de una cuenta. Si no existe, asigna al request listas vacias para
     * mostrar al cliente una pantalla vacia; si la cuenta existe, realiza la busqueda de los conceptos
     * asignados a la misma y los conceptos candidatos a agregar.
     * updateConcepts:  Llama a función del manager quien se encarga de realizar la actualización de los conceptos en
     * la cuenta, es decir, agregar o quitar conceptos. Bandera en true para ir a preparar el Pager.
     * deleteConcepts:  Llama a función del manager quien se encarga de realizar el borrado de los conceptos asignados a
     * la cuenta, pues previamente se seleccionó la opción de omitir todos los conceptos. Bandera en 
     * true para ir a preparar el Pager.
     * 
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginación de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepción en caso de un error en la lógica
     * @throws ServletException lanza excepción en caso de un error en la lógica
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        AdmonServiciosForm formaAdSe = (AdmonServiciosForm)forma;
        UserSession user = getUser(request);
        HttpSession sesion = request.getSession();
        boolean pagerTable = false;
        List regs = null;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn() == null) {
            sesion.removeAttribute("datosCliente");
        } else if ("findAccxCon".equals(forma.getAxn())) {
            try {
                AccountsVO voTmp = null;
                formaAdSe.setAccId("");
                if (!"".endsWith(formaAdSe.getCuenta())) {
                    voTmp = new AccountsVO();
                    voTmp.setAccId(Long.parseLong(formaAdSe.getCuenta()));
                    voTmp = AccountsDAO.getCuentaVO(voTmp);
                }
                if (voTmp == null) {
                    sesion.removeAttribute("datosCliente");
                    request.setAttribute("Conceptos.noIncs", (Object)null);
                    request.setAttribute("Conceptos.incs", (Object)null);
                } else {
                    sesion.setAttribute("datosCliente", voTmp);
                    //FIXME
                    request.setAttribute("Conceptos.noIncs", 
                                         (Object)ServiciosMngr.getConceptos(formaAdSe.getCuenta()));
                    request.setAttribute("Conceptos.incs", 
                                         (Object)ServiciosMngr.getConceptosCuenta(formaAdSe.getCuenta(), 
                                                                                  "view"));
                }
            } catch (Exception e) {
                throw new SCAException(e);
            }
        } else if ("updateConcepts".equals(forma.getAxn())) {
            try {
                ServiciosMngr.saveConceptosCuenta(formaAdSe.getIncluidos(), 
                                                  formaAdSe.getCuenta(), 
                                                  user.getUserId());
                pagerTable = true;
            } catch (Exception e) {
                throw new SCAException(e);
            }
        } else if ("deleteConcepts".equals(forma.getAxn())) {
            try {
                ServiciosMngr.deleteConceptosCuenta(formaAdSe.getCuenta());
                pagerTable = true;
            } catch (Exception e) {
                throw new SCAException(e);
            }
        }
        else if ("test1".equals(forma.getAxn())) {//prueba para la generacion del pdf modificado
                    try {
                        long lSubId = 1;
                        long lSecId = 1;
                        String subsistema=Long.toString(lSubId);
                        String sector=Long.toString(lSecId);
                        if(subsistema.length()==1)
                            subsistema="SUB0"+subsistema;
                        else
                            subsistema="SUB"+subsistema;
                        if(sector.length()==1)
                            sector="SEC0"+sector;
                        else
                            sector="SEC"+sector;
                        //creamos el directorio
                        //si el directorio ya existe lo deja intacto
                            String sPath2 = GeneracionFacturacionMngr.generateDirectory(lSubId,lSecId,"201012",2);
                            Connection con = null;
                            try {
                                con = 
                                DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                
                                String sTmp = "";
                                /*
                                sTmp = 
                                    GeneracionFacturacionMngr.emisionFacturacion("1", 
                                                                                 "1", 
                                                                                 "201012", 
                                                                                 user, 
                                                                                 con);
                                */
                                log.debug("sPath2PDF->"+sPath2+"<-");
                                log.debug("report1->"+sPath2+"/FAC_" + "201012" + "_" + subsistema + "_" + sector + ".pdf"+"<-");
                                ReportCaller rc = new ReportCaller("REP04_FACTURA.rdf", "FILE",sPath2+"/FAC_" + "201012" + "_" + subsistema + "_" + sector + ".pdf", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                                request.setAttribute(FORWARD_RET,rc.runReport(Long.parseLong(sTmp)));
                            }
                            catch (SQLException e) {
                                log.debug("ERROR PDFPATH "+e);
                            }
                            
                        con.commit();
                    } catch (Exception e) {
                        throw new SCAException(e);
                    }
        }
        else if ("test2".equals(forma.getAxn())) {//prueba para la generacion del pdf modificado actual
                    try {
                        long lSubId = 1;
                        long lSecId = 1;
                        String subsistema=Long.toString(lSubId);
                        String sector=Long.toString(lSecId);
                        //creamos el directorio
                        //si el directorio ya existe lo deja intacto
                            Connection con = null;
                            try {
                                con = 
                                DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                String sTmp = "";
                                /*
                                sTmp = 
                                    GeneracionFacturacionMngr.emisionFacturacion("1", 
                                                                                 "1", 
                                                                                 "201012", 
                                                                                 user, 
                                                                                 con);
                                */
                                //ACTUAL
                                String path = GeneracionFacturacionMngr.getPathInvoices();
                                log.debug("pathPDF->"+path+"<-");
                                log.debug("report2->"+path+"FAC_" + "Sub" + subsistema + "Sec" + sector + "_" + "201012" + ".pdf"+"<-");
                                ReportCaller rc = new ReportCaller("REP04_FACTURA.rdf", "FILE",path+"FAC_" + "Sub" + subsistema + "Sec" + sector + "_" + "201012" + ".pdf", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                                request.setAttribute(FORWARD_RET,rc.runReport(Long.parseLong(sTmp)));
                                //TERMINA ACTUAL
                                con.commit();
                            }
                            catch (SQLException e) {
                                log.debug("ERROR PDFPATH "+e);
                            }
                    } catch (Exception e) {
                        throw new SCAException(e);
                    }
        }
        else if ("test3".equals(forma.getAxn())) {//prueba para la generacion del XML
         try {
         Connection con = 
         DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                       Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                       Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
         MovementsVO voFilter = new MovementsVO();
         //voFilter= (MovementsVO)buildFilterForFind(fReimpresion, request);
         voFilter.setAccId(1612);
         voFilter.setCccPeriod("201012");
         List lReimp = find(voFilter, null);
         List lTmp = new ArrayList();
         
         for (Iterator it = lReimp.iterator(); it.hasNext(); ) {
             MovementsVO doMov = new MovementsVO();
             doMov = (MovementsVO)it.next();
             //fReimpresion.setAccId(Long.toString(doMov.getAccId()));
             //fReimpresion.setPeriodo(doMov.getMovApplyPeriod());
         }
         
             lTmp = GeneracionFacturacionMngr.getSubSecAccount(Long.parseLong("1612"));
             if(lTmp.size()>0){
                 LotesDO doTmp = (LotesDO)lTmp.get(0);
                 //creamos el directorio
                 //si el directorio ya existe lo deja intacto
                 GeneracionFacturacionMngr.generateDirectory(doTmp.getSubId(),doTmp.getSecId(),"201012",1); 
                 //generamos el objeto tipo directorio, si ya existe, lo vuelve a crear
                 //String sDirectory=GeneracionFacturacionMngr.generateObjectDirectory(doTmp.getSubId(),doTmp.getSecId(),"201012",con);
                 //generamos el xml
                 //GeneracionFacturacionMngr.generateInvoiceXml(Long.parseLong("1612"), "201012",sDirectory,con);
             }
             con.commit();
         } catch (SCAException ex) {
         log.error(ex.getMessage());
         } catch (SQLException e) {
         log.error(e.getMessage());
         }
                }
        else if ("test4".equals(forma.getAxn())) {//prueba para la generacion de carpetas dinamicas
         try {
         Connection con = 
         DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                       Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                       Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
        
         boolean bRet = generateFolder("c:/test001",con);
         log.debug("bRet->"+bRet+"<-");
         con.commit();
         } catch (SCAException ex) {
         log.error(ex.getMessage());
         } catch (SQLException e) {
         log.error(e.getMessage());
         }
                }
        if (pagerTable) {
            AccxConceptsVO voTmp = new AccxConceptsVO();
            voTmp.setAccId(Long.parseLong(formaAdSe.getCuenta()));
            try {
                regs = AccxConceptsDAO.getConceptosCuentaVO(voTmp);
                request.removeAttribute("Conceptos.incs");
                request.setAttribute("pagerTable", (Object)regs);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        return sRet;
    }
    
    private static final String SQL_GENERATE_FOLDER = "{? = call CREATE_FOLDER(?)}";
    
    public static boolean generateFolder(String sPath, Connection con) throws SCAException {
      boolean bRet = false;
      try {
          List lParam = new ArrayList();
          lParam.add(sPath);
          if (DataAccessObject.callToStoreFun(SQL_GENERATE_FOLDER, lParam, con,new ConnectorVO()) == 1){
              bRet = true;
          } 
      } catch (SQLException e) {
              throw new SCAException("::" + e.getSQLState() + "::" + e.getMessage(), e);
      } catch(ClassCastException cce){
          throw new SCAException("::" + cce.getCause() + "::" + cce.getMessage(), cce);
      } 
      return bRet;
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
        List lRet = new ArrayList();

        lRet = FacturacionMngr.facturasReimpresion((MovementsVO)doFilter);

        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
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
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }
}
