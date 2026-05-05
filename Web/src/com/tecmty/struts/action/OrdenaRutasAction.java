package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.RoutesRangeDO;
import com.tecmty.db.bean.RutasDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.RoutesRangeDAO;
import com.tecmty.db.dao.RutasDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.OrdenaRutasForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.RouteComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Arrays;

import java.util.Date;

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


/**
 */
public class OrdenaRutasAction extends ActionBase {
    private static Log log = LogFactory.getLog(OrdenaRutasAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     *     
     * borraSubRutas   : Elimina una o varias subrutas y reordena el numero de rutas 
     * 
     * agregaSubRutas  : Añade una subruta a la ruta principal del sector
     * 
     * muestraSubRutas : Despliega en pantalla las subrutas en las que se encuentra dividido determinado sector 
     * 
     * muestraRutas    : Despliega la ruta principal en una lista
     *     
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager el objeto Pager que contiene el conjunto de datos a mostrar
     * @throws IOException
     * @throws ServletException
     */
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
        OrdenaRutasForm rForm = (OrdenaRutasForm)form;
        List lComboLect = new ArrayList();
        for (Iterator i = LecturesMngr.getLecturistasName().iterator(); 
             i.hasNext(); ) {
            HashMap hmTmp = (HashMap)i.next();
            String key = 
                Long.toString(((Double)hmTmp.get("RDR_ID")).longValue());
            ComboBean cbTmp = new ComboBean(key, (String)hmTmp.get("NAME"));
            lComboLect.add(cbTmp);
        }
        lComboLect.add(0, new ComboBean("", Constants.SELECCIONE));
        request.setAttribute("comboLecturistas", (Object)lComboLect);
        if ("borraSubRutas".equals(forma.getAxn())) {
            Connection con = null;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                //Aqui se manda la conexion null porque necesita ir actualizando los registros en ese momento.
                deleteMany(buildRowsForDelete(rForm, request), null);

                List lTmp = 
                    FacturacionMngr.getSubRoutesRanges(rForm.getSubsistema(), 
                                                       rForm.getSector(),request);
                ////
                List lLecturistas = new ArrayList();
                for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
                    RoutesRangeDO doTmp = (RoutesRangeDO)it.next();
                    lLecturistas.add(doTmp.getLecturista());
                }
                request.setAttribute("ordenarutaslecturista", 
                                     (Object)lLecturistas);
                ////
                List lRegsUpdate = new ArrayList();
                for (int i = 0; i < lTmp.size(); i++) {
                    RoutesRangeDO doTmp = (RoutesRangeDO)lTmp.get(i);
                    RoutesRangeDO doFilter = new RoutesRangeDO();
                    doFilter.setSubId(doTmp.getSubId());
                    doFilter.setRouteId(doTmp.getRouteId());
                    doFilter.setSubRouteId(doTmp.getSubRouteId());
                    lRegsUpdate.add(doFilter);
                    RoutesRangeDO doRow = new RoutesRangeDO();
                    doRow.setSubRouteId(i + 1);
                    lRegsUpdate.add(doRow);
                }

                updateMany(lRegsUpdate, con);
                con.commit();
                forma.setCbId(null);
            } catch (SCAException e) {
                log.error(e.getMessage());
            } catch (SQLException e) {
                log.error(e.getMessage());
            } finally {
                try {
                    con.close();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
            }
            List lRegs = 
                FacturacionMngr.getSubRoutesRanges(rForm.getSubsistema(), 
                                                   rForm.getSector(),request);
            pager.setPager(lRegs);
            if (lRegs.size() > 0)
                pager.setPageSize(lRegs.size());
            else
                pager.setPageSize(1);
            sRet = "routesRange";

        }
        if ("agregaSubRutas".equals(forma.getAxn())) {
            RoutesRangeDO doRow = new RoutesRangeDO();
            doRow.setSubId(Long.parseLong(rForm.getSubsistema()));
            doRow.setRouteId(Long.parseLong(rForm.getSector()));
            doRow.setSubRouteId(FacturacionMngr.getLastSubRoute(rForm.getSubsistema(), 
                                                                rForm.getSector()) + 
                                1);
            doRow.setRange(-1);
            try {
                RoutesRangeDAO.insert(doRow, null);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            List lRegs = 
                FacturacionMngr.getSubRoutesRanges(rForm.getSubsistema(), 
                                                   rForm.getSector(),request);
            ////
            List lLecturistas = new ArrayList();
            for (Iterator it = lRegs.iterator(); it.hasNext(); ) {
                RoutesRangeDO doTmp = (RoutesRangeDO)it.next();
                lLecturistas.add(doTmp.getLecturista());
            }
            request.setAttribute("ordenarutaslecturista", 
                                 (Object)lLecturistas);
            ////
            pager.setPager(lRegs);
            if (lRegs.size() > 0)
                pager.setPageSize(lRegs.size());
            else
                pager.setPageSize(1);
            sRet = "routesRange";

        }
        if ("muestraSubRutas".equals(forma.getAxn())) {
            sesion.setAttribute("ligarCuentas", rForm.getAsignados());
            rForm.setNumCuentas(rForm.getAsignados().length);
            List lRegs = 
                FacturacionMngr.getSubRoutesRanges(rForm.getSubsistema(), 
                                                   rForm.getSector(),request);
            ////
            List lLecturistas = new ArrayList();
            for (Iterator it = lRegs.iterator(); it.hasNext(); ) {
                RoutesRangeDO doTmp = (RoutesRangeDO)it.next();
                lLecturistas.add(doTmp.getLecturista());
            }
            request.setAttribute("ordenarutaslecturista", 
                                 (Object)lLecturistas);
            ////
            pager.setPager(lRegs);
            if (lRegs.size() > 0)
                pager.setPageSize(lRegs.size());
            else
                pager.setPageSize(1);
            sRet = "routesRange";

        }
        if ("muestraRutas".equals(forma.getAxn())) {
            List lRegs = 
                FacturacionMngr.getSubRoutes(rForm.getSubsistema(), rForm.getSector());//Asignadas
            
            setMsjNumCtas(rForm,request);
            
            request.setAttribute("rutaPrincipal", (Object)lRegs);
            
            request.setAttribute("cuentasFaltantes", 
                                 (Object)FacturacionMngr.getMissRoutesAccounts(rForm.getSubsistema(), 
                                                                               rForm.getSector()));

        }
        if ("acomodaRutas".equals(forma.getAxn())) {
            ArrayList selectedAccounts = new ArrayList(
                Arrays.asList(rForm.getSinAsignar())
            );
            ArrayList accountsSource   = new ArrayList(
                Arrays.asList(rForm.getListaSource().split("/"))
            );
            ArrayList accountsTarget   = new ArrayList(
                Arrays.asList(rForm.getListaTarget().split("/")));  
                
            String[] asignados = rForm.getAsignados();

            List sourceList = new ArrayList();
            List targetList = new ArrayList();
            
            // Se agrego bufferlist para almacenar temporalmente las cuentas que
            // pasaran a targetList, para agregarlas debajo de donde estan 
            // seleccionadas las cuentas en la ruta
            List bufferList = new ArrayList(); 

            for (int i = 0; i < accountsSource.size(); i++) {
                    String oAccount = (String) accountsSource.get(i);
                    boolean boolMeter = true;                   
                        int startString = oAccount.indexOf(".- ");
                        if (startString < 0) 
                            startString = 0;
                        else
                            startString += 3;
                        
                        oAccount = oAccount.substring(startString);
                        
                        int startAccountIndex = 0;
                        int endAccountIndex   = oAccount.indexOf('|') - 1;
    
                        boolean accountActive = true;
                        String accountId;
                        if (oAccount.startsWith("CANC")) {
                            startAccountIndex = 5;
                            accountActive = false;
                        }else if (oAccount.startsWith("SM")){
                            boolMeter = false;
                            startAccountIndex = 3;
                            accountActive = true;                            
                        }
                        
                        accountId = oAccount.substring(
                                        startAccountIndex,
                                        endAccountIndex
                        );
    
                        
                        
                        if (selectedAccounts.contains(accountId)) {
                            if(boolMeter){
                                bufferList.add(new RouteComboBean(
                                    accountId,
                                    (String) accountsSource.get(i),
                                    accountActive, true
                                ));
                            }else{
                                bufferList.add(new RouteComboBean(
                                    accountId,
                                    (String) accountsSource.get(i),
                                    accountActive, false
                                ));
                            }
                            
                        } else {
                            if(boolMeter){
                                sourceList.add(new RouteComboBean(
                                    accountId,
                                    (String) accountsSource.get(i),
                                    accountActive, true
                                ));
                            }else{
                                sourceList.add(new RouteComboBean(
                                    accountId,
                                    (String) accountsSource.get(i),
                                    accountActive, false
                                ));
                            }
                        }
                    
            }
            
            for (int i = 0; i < accountsTarget.size(); i++) {
                    String oAccount = (String) accountsTarget.get(i);   
                    boolean boolMeter = true; 
                    int startString = oAccount.indexOf(".- ");
                    if (startString < 0) 
                        startString = 0;
                    else
                        startString += 3;
                    
                    oAccount = oAccount.substring(startString);
                    
                    int startAccountIndex = 0;
                    int endAccountIndex   = oAccount.indexOf('|') - 1;

                    boolean accountActive = true;
                    String accountId;
                    if (oAccount.startsWith("CANC")) {
                            startAccountIndex = 5;
                            accountActive = false;
                    }
                    if (oAccount.startsWith("SM")){
                            boolMeter = false;
                            startAccountIndex = 3;
                            accountActive = true;                            
                    }
                    
                    accountId = oAccount.substring(
                            startAccountIndex,
                            endAccountIndex
                    );

                    targetList.add(new RouteComboBean(
                            accountId,
                            (String) accountsTarget.get(i),
                            accountActive,boolMeter
                    ));
                    
                
                    if (asignados != null && asignados.length > 0) {
                        String primerAsinado = asignados[0];
                        
                        if (accountId.equals(primerAsinado)) {
                            for (int j = 0; j < bufferList.size(); j++) {
                                targetList.add(bufferList.get(j));
                            }
                        }
                    }
            }
            
            if (asignados == null || asignados.length <= 0) {
                for (int j = 0; j < bufferList.size(); j++) {
                    targetList.add(bufferList.get(j));
                }
                
            }
            
            String sourceListAux =  String.valueOf(sourceList.size());
            String targetListAux =  String.valueOf(targetList.size());
            request.setAttribute("cuentasFaltantes", (Object) sourceList);
            request.setAttribute("rutaPrincipal", (Object) targetList);
            ////////////////////////
            request.setAttribute("NumCuentas", sourceListAux);
            request.setAttribute("NumRutas", targetListAux);

        }
        if ("ordenaRuta".equals(forma.getAxn())) {

            List lUpdate = new ArrayList();
            Date dNow = new Timestamp(System.currentTimeMillis());
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            for (Enumeration en = request.getParameterNames(); 
                 en.hasMoreElements(); ) {
                // Obtenemos el nombre de los objetos que contiene rangoRutas.jsp
                String sTemp = en.nextElement().toString();

                if (sTemp.indexOf("rango_") != -1) {
                    RoutesRangeDO doRow = new RoutesRangeDO();
                    RoutesRangeDO doFilter = new RoutesRangeDO();
                    String pk = 
                        sTemp.replaceFirst("rango_", ""); // Le quitamos el prefijo lect_ para obtener solamente la llave primaria 
                    doFilter.buildPk(pk);
                    doRow.setRange(Long.parseLong(request.getParameter(sTemp)));
                    doRow.setRdrId(Long.parseLong(request.getParameter("lecturista_" + 
                                                                       pk)));
                    doRow.setLastUpdateDatetime(dNow);
                    doRow.setLastUpdateUser(us.getUserId());                                                  
                    lUpdate.add(doFilter);
                    lUpdate.add(doRow);
                }
            }


            long subsistema = Long.parseLong(rForm.getSubsistema());
            long ruta = Long.parseLong(rForm.getSector());
            RutasDO doFilter = new RutasDO();
            doFilter.setSubId(subsistema);
            doFilter.setRouteId(ruta);
            Connection con = null;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);

                updateMany(lUpdate, null);

                List lTmp = 
                    FacturacionMngr.getSubRoutesRanges(rForm.getSubsistema(), 
                                                       rForm.getSector(),request);

                delete(doFilter, con);

                String ligaCuentas[] = 
                    (String[])sesion.getAttribute("ligarCuentas");
                List lInsert = new ArrayList();
                int pos = 0;
                RoutesRangeDO doTmp = (RoutesRangeDO)lTmp.get(pos);
                long subRuta = doTmp.getSubRouteId();
                long rango = doTmp.getRange();
                long lecturista = doTmp.getRdrId();
                for (int i = 0; i < ligaCuentas.length; i++) {

                    if (i > rango) {
                        pos++;
                        doTmp = (RoutesRangeDO)lTmp.get(pos);
                        rango += doTmp.getRange();
                        subRuta = doTmp.getSubRouteId();
                        lecturista = doTmp.getRdrId();
                    }

                    RutasDO doRow = new RutasDO();
                    doRow.setRouteId(ruta);
                    doRow.setSubId(subsistema);
                    doRow.setSubRouteId(subRuta);
                    doRow.setRdrId(lecturista);
                    //agregado de fecha de actualización y usuario que actualizó
                    doRow.setLastUpdateDatetime(dNow);
                    doRow.setLastUpdateUser(us.getUserId());

                    if (i == 0) {
                        doRow.setAccIdNextRoute(Long.parseLong(ligaCuentas[i]));
                    } else {
                        doRow.setAccIdNextRoute(Long.parseLong(ligaCuentas[i]));
                        doRow.setAccId(Long.parseLong(ligaCuentas[i - 1]));
                    }
                    lInsert.add(doRow);

                    if (i == ligaCuentas.length - 1) {

                        if (pos < lTmp.size() - 1)
                            pos++;
                        doTmp = (RoutesRangeDO)lTmp.get(pos);
                        rango += doTmp.getRange();
                        subRuta = doTmp.getSubRouteId();
                        lecturista = doTmp.getRdrId();

                        doTmp = (RoutesRangeDO)lTmp.get(pos);
                        rango += doTmp.getRange();
                        subRuta = doTmp.getSubRouteId();
                        lecturista = doTmp.getRdrId();
                        RutasDO doRowLast = new RutasDO();
                        doRowLast.setAccId(Long.parseLong(ligaCuentas[i]));
                        doRowLast.setRouteId(ruta);
                        doRowLast.setSubRouteId(subRuta);
                        doRowLast.setSubId(subsistema);
                        doRowLast.setRdrId(lecturista);
                        //agregado de fecha de actualización y usuario que actualizó
                        doRowLast.setLastUpdateDatetime(dNow);
                        doRowLast.setLastUpdateUser(us.getUserId());
                        lInsert.add(doRowLast);
                    }
                }


                FacturacionMngr.insertSubRoute(lInsert, con);

                con.commit();

                request.setAttribute("finalizado", 
                                     Constants.SUBSISTEMA + rForm.getSubsistema() + 
                                     Constants.SECTOR + rForm.getSector() + 
                                     Constants.RUTAS_GENERADAS + lTmp.size());

            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    log.error(e.getMessage());
                }
            } finally {
                try {
                    con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }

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
        try {
            iRet = RutasDAO.insert((RutasDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = RoutesRangeDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }


    protected int delete(RutasDO doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = RutasDAO.delete(doFilter, conGlobal);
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
RutasDAO.update((RutasDO)doRow, (RutasDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int updateMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator i = doList.iterator(); i.hasNext(); ) {

                RoutesRangeDO doFilter = (RoutesRangeDO)i.next();
                RoutesRangeDO doRow = (RoutesRangeDO)i.next();

                iRet += RoutesRangeDAO.update(doRow, doFilter, conGlobal);

            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        return null;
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
            RoutesRangeDO doFilter = new RoutesRangeDO();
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
            if (sesion.getAttribute("subsistemaOR") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaOR", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresOR") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresOR", (Object)lTmp);
            }

            if (sesion.getAttribute("rutaPrincipal") == null)
                sesion.setAttribute("rutaPrincipal", (Object)new ArrayList());

            if (sesion.getAttribute("cuentasFaltantes") == null)
                sesion.setAttribute("cuentasFaltantes", 
                                    (Object)new ArrayList());

        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }
    
    protected void setMsjNumCtas(OrdenaRutasForm rForm,HttpServletRequest request) {
        
        List lRegs = 
            FacturacionMngr.getSubRoutes(rForm.getSubsistema(), rForm.getSector());//Asignadas
        List lRegs2 =  FacturacionMngr.getMissRoutesAccounts(rForm.getSubsistema(),rForm.getSector());//Sin asignar
        int  lSinAsignar = 0;
        int lAsignadas = 0;
        lSinAsignar = lRegs2.size();
        lAsignadas = lRegs.size();
        
        String lSinAsignarAux = String.valueOf(lSinAsignar);
        String lAsignadasAux = String.valueOf(lAsignadas);
        
        //Imprime mensaje de num total de cuentas 
        request.setAttribute("NumCuentas",lSinAsignarAux);
        request.setAttribute("NumRutas",lAsignadasAux);
    }


}
