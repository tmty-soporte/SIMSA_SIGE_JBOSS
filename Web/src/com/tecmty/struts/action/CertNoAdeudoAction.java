package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.CertNoAdeudoForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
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


public class CertNoAdeudoAction extends ActionBase {
    private static Log log = LogFactory.getLog(CertNoAdeudoAction.class);

    /**
     * Aqui es donde se define los axn (acciones) que se utilizaran los cuales se encuentran
     * aparte del framework. 
     * 
     * findCNA: Realiza una consulta
     * 
     * printCNA: Imprime los certificados de no adeudo
     * 
     * self.update: Encargada de Actualizar registros en la tabla de REQUESTS
     * de acuerdo a restricciones establecidas
     * 
     * self.insert: Encargada de Insertar registros en las tablas de FOLIOS, REQUESTS, INSPECTIONS Y MOVEMENTS
     * 
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager
     * @return
     * @throws IOException
     * @throws ServletException
     * @throws com.tecmty.SCAException
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {

        String sRet = "success";
        Date dNow = new Timestamp (System.currentTimeMillis() );
        boolean paginacion = false;
        Connection con = null;
        List regs = null;
        FormBase forma = (FormBase)form;
        CertNoAdeudoForm fCNA = (CertNoAdeudoForm)forma;
        HttpSession sesion = request.getSession();
        UserSession user = 
            (UserSession)sesion.getAttribute("session.user"); //getUser(request);
        String axn = forma.getAxn();

        //UserSession user = (UserSession)sesion.getAttribute("session.user");
        int pgSize = user.getPageSize();
        log.debug("axn " + axn);
        log.debug("pgSize " + pgSize);
        log.debug("pager " + pager);
        if (pager != null) {
            //pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }


        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            if (forma.getAxn() == null) {
                fCNA.setTipoOpcion("cuenta");
                fCNA.setRadioOpcion("cuenta");
                request.setAttribute("CNA.cuenta", "OK");
            } else {
                if ("cuenta".equals(fCNA.getTipoOpcion())) {
                    request.setAttribute("CNA.cuenta", "OK");
                    fCNA.setRadioOpcion("cuenta");
                } else {
                    request.setAttribute("CNA.cliente", "OK");
                    fCNA.setRadioOpcion("cliente");
                    request.setAttribute("locationView", "OK");
                }
            }
            request.setAttribute("CNA.listacuenta", null);
            request.setAttribute("CNA.listacliente", null);
        }

        if ("first".equals(axn) || "last".equals(axn) || "jump".equals(axn) || 
            "prev".equals(axn) || "next".equals(axn) || "setPg".equals(axn)) {
            forma.setAxn("pager." + axn);
            //List lTmp = new ArrayList();
            if ("cuenta".equals(fCNA.getTipoOpcion())) {
                if ((List)sesion.getAttribute("CNA.listacuenta") != null)
                    regs = (List)sesion.getAttribute("CNA.listacuenta");
                request.setAttribute("CNA.cuenta", "OK");
                //request.setAttribute("CNA.listacuenta",(Object)regs);
            } else {
                if ((List)sesion.getAttribute("CNA.listacliente") != null)
                    regs = (List)sesion.getAttribute("CNA.listacliente");
                request.setAttribute("CNA.cliente", "OK");
                request.setAttribute("locationView", "OK");
                //request.setAttribute("CNA.listacliente",(Object)regs);
            }
            //pager.setPager(regs);
            //pager.setPageSize(pgSize);	        

            sRet = navigate(pager, forma, sesion, request, user);

        }
        if ("findCNA".equals(forma.getAxn())) {
            //regs = findCuentaUpdate(ServiciosMngr.buildFilterForFindCuentaCNAUpdate(Constants.EN_FIRMA));

            /////
            if ("cuenta".equals(fCNA.getTipoOpcion())) {
                request.setAttribute("CNA.cuenta", "OK");
                regs = 
findCuentaUpdate(ServiciosMngr.buildFilterForFindCuentaCNAUpdate(Constants.EN_FIRMA));
            } else {
                request.setAttribute("CNA.cliente", "OK");
                regs = 
findClienteUpdate(ServiciosMngr.buildFilterForFindCuentaCNAUpdate(Constants.EN_FIRMA));
                request.setAttribute("locationView", "OK");
            }

            /////
            paginacion = true;
            //sRet = "find";
        }

        if ("printCNA".equals(forma.getAxn())) {
            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                String sTmp = 
                    ServiciosMngr.printCNA(buildRowsForPrint(fCNA), user, con);
                con.commit();

                ReportCaller rc = new ReportCaller("REP18_CONSNOADEUDO.rdf", "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                request.setAttribute(FORWARD_RET,
                                     rc.runReport(Long.parseLong(sTmp)));
                sRet = null;
                //						regs = findCuentaUpdate(ServiciosMngr.buildFilterForFindCuentaCNAUpdate(Constants.EN_FIRMA));
                //						sRet="find";
                //forma.setAxn("self.update");
            } catch (SCAException ex) {
                log.error(ex);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
        if ("printCNACliente".equals(forma.getAxn())) {
            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                String[] ids = forma.getCbId();
                String sTmp2 = ids[0];
                String clnId = sTmp2.split("_")[0];
                String sTmp = 
                    ServiciosMngr.printCNACliente(clnId, user, fCNA.getLocProp(), 
                                                  con);
                con.commit();
                fCNA.setLocProp("");

                ReportCaller rc = new ReportCaller("REP27_CONSNOADEUDOCLIENTE.rdf", "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                request.setAttribute(FORWARD_RET,
                                     rc.runReport(Long.parseLong(sTmp)));
                sRet = null;
                //                      regs = findCuentaUpdate(ServiciosMngr.buildFilterForFindCuentaCNAUpdate(Constants.EN_FIRMA));
                //                      sRet="find";
                //forma.setAxn("self.update");
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
        if ("self.update".equals(forma.getAxn())) {
            /*int cont = 0;
		     String[] cbid = forma.getCbId();
			 String sCuenta = cbid[0];
			 String cuenta = sCuenta.split("_")[0];
			 log.debug("cuenta "+cuenta);
		     String est = ((CertNoAdeudoForm)forma).getEstatusCambiar();
			 List lTmp =findCuenta(ServiciosMngr.buildFilterForFindCuentaCNA(cuenta));
			 String ndcStatus = null;
		    for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
				ServiciosVO doRow = (ServiciosVO)i.next();
				 for(int j = 0 ; j<forma.getCbId().length; j++){
					String sTmp = cbid[j];
					String sSepara = sTmp.split("_")[1];
					 if(Long.parseLong(sSepara) == doRow.getReqId()){
					   if(doRow.getReqStatus()!=null){
						  ndcStatus = doRow.getReqStatus();
					       if(   (ndcStatus.equals(Constants.POR_PAGAR) && est.equals(Constants.PAGADO))
					          || (ndcStatus.equals(Constants.PAGADO) && est.equals(Constants.EN_FIRMA))
					          || (ndcStatus.equals(Constants.EN_FIRMA) && est.equals(Constants.FIRMADO))
					          || (ndcStatus.equals(Constants.FIRMADO) && est.equals(Constants.ENTREGADO))
					          || (ndcStatus.equals(Constants.EN_INSPECCION) && est.equals(Constants.CON_RESULTADO))
					          || (ndcStatus.equals(Constants.CON_RESULTADO) && est.equals(Constants.POR_PAGAR))
							  || (ndcStatus.equals(Constants.EN_FIRMA) && est.equals(Constants.PAGADO))
							  /*|| (ndcStatus.equals(Constants.ENTREGADO) && est.equals(Constants.FIRMADO))*/ /*){
					          }
					          else{
					          cont++;
					          }
					   }
					  else{
					      cont++;
					  }

					}
				 }
					
		        }*/
            //if(cont==0){

            String est = ((CertNoAdeudoForm)forma).getEstatusCambiar();
            List lCuentas = new ArrayList();
            List lFolios = new ArrayList();
            if (est.equals(Constants.POR_PAGAR)) {
                String[] cbid = forma.getCbId();
                for (int j = 0; j < forma.getCbId().length; j++) {
                    String sTmp = cbid[j];
                    String cuenta = sTmp.split("_")[0];
                    String folio = sTmp.split("_")[3];
                    lCuentas.add(cuenta);
                    lFolios.add(folio);
                }
            }


            updateMany(buildRowsForUpdate(forma), null, forma, request, 
                       lCuentas, lFolios);
            ///HASTA AQUI ES LO MISMO PARA CUENTA Y CLIENTE

            if ("cuenta".equals(fCNA.getTipoOpcion())) {
                request.setAttribute("CNA.cuenta", "OK");
                regs = 
findCuentaUpdate(ServiciosMngr.buildFilterForFindCuentaCNAUpdate(est));
            } else {
                request.setAttribute("CNA.cliente", "OK");
                regs = 
findClienteUpdate(ServiciosMngr.buildFilterForFindCuentaCNAUpdate(est));
                request.setAttribute("locationView", "OK");
            }
            paginacion = true;
            //}
            //else{
            //	request.setAttribute("alerta",est);
            //    regs = findCuenta(ServiciosMngr.buildFilterForFindCuentaCNA(cuenta));
            //}
            //sRet = "find";
        }
        if ("self.insert".equals(forma.getAxn())) {
            double saldo = 0;
            String anomalia = null;
            String[] cbid = forma.getCbId();
            String sTmp = cbid[0];
            String cuenta = sTmp.split("_")[0];
            long anom = 0;
            long lanomalia = 0;
            if ("cuenta".equals(fCNA.getTipoOpcion())) { //VERIFICAMOS SI LA CUENTA TIENE UN ADEUDO O UNA ANOMALIA EN SU ULTIMA LECTURA
                request.setAttribute("CNA.cuenta", "OK");
                List lTmp = 
                    findCuenta(ServiciosMngr.buildFilterForFindCuentaCNA(cuenta));
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    ServiciosVO doRow = (ServiciosVO)i.next();
                    anomalia = doRow.getAnmDescription();
                    saldo = doRow.getAdeudo();
                }

                if (lTmp.size() == 0)
                    request.setAttribute("CNA.cuentaInexistente", 
                                         cuenta); //CNAforma.getAccId4e());
                /*if (Constants.CERRADO.equals(anomalia) || 
                    Constants.OBSTRUIDO.equals(anomalia) || 
                    Constants.DESTRUIDO.equals(anomalia) || 
                    Constants.DIRECTO.equals(anomalia) || 
                    Constants.MENOR.equals(anomalia)) {
                    anom = 1;

                    if (Constants.DESTRUIDO.equals(anomalia))
                        lanomalia = Constants.DESTRUIDO_ANM_ID;
                    if (Constants.DIRECTO.equals(anomalia))
                        lanomalia = Constants.DIRECTO_ANM_ID;
                    if (Constants.MENOR.equals(anomalia))
                        lanomalia = Constants.MENOR_ANM_ID;


                    //request.setAttribute("tieneAnomalia",(String)anomalia);
                }*/
                if (saldo > 0)
                    request.setAttribute("debeSaldo", 
                                         Constants.CURRENCY_FORMAT.format(saldo));
                if /*anom == 0 &&*/(saldo == 0 && lTmp.size() != 0)
                    insertCNA(null, request, cuenta, anom, lanomalia, 
                              fCNA.getTipoOpcion(), dNow);
            } else { //SI NO QUIERE DECIR QUE ESTAMOS HABLANDO DE UN CLIENTE Y NO VALIDAMOS ESO
                request.setAttribute("CNA.cliente", "OK");
                insertCNA(null, request, cuenta, anom, lanomalia, 
                          fCNA.getTipoOpcion(), dNow);
            }
            if ("cuenta".equals(fCNA.getTipoOpcion())) {
                regs = 
findCuenta(ServiciosMngr.buildFilterForFindCuentaCNA(cuenta));
                //request.setAttribute("CNA.listacuenta",(Object)regs);
            } else {
                regs = 
findCliente(ServiciosMngr.buildFilterForFindCuentaCNA(cuenta), null);
                request.setAttribute("locationView", "OK");
                //request.setAttribute("CNA.listacliente",(Object)regs);
            }
            paginacion = true;
            forma.setCbId(null);
            sRet = "success";
        }
        if ("limpiar".equals(forma.getAxn())) {
            fCNA.setAccId(null);
            fCNA.setCnaId(null);
            fCNA.setCnaStatus(null);
            request.setAttribute("CNA.listacuenta", null);
            request.setAttribute("CNA.listacliente", null);
            if ("cliente".equals(fCNA.getRadioOpcion())) {
                fCNA.setTipoOpcion("cliente");
                request.setAttribute("CNA.cliente", "OK");
                request.setAttribute("locationView", "OK");
            } else {
                fCNA.setTipoOpcion("cuenta");
                request.setAttribute("CNA.cuenta", "OK");
            }
            pager.setPager(null);
            pager.setPageSize(1);
            sRet = "success";

        }

        if ("findAccount".equals(forma.getAxn())) {
            ServiciosVO doTmp = 
                (ServiciosVO)buildFilterForFind(forma, request);
            regs = find(doTmp, null);
            //request.setAttribute("CNA.listacuenta",(Object)regs);
            //sesion.setAttribute("CNA.listacuenta",(Object)regs);
            request.setAttribute("CNA.cuenta", "OK");
            paginacion = true;
            //pager.setPager(regs);
            //pager.setPageSize(pgSize);
            sRet = "success";
        }
        if ("findClient".equals(forma.getAxn())) {
            ServiciosVO doTmp = 
                (ServiciosVO)buildFilterForFind(forma, request);
            regs = findCliente(doTmp, null);
            //request.setAttribute("CNA.listacliente",(Object)regs);
            //sesion.setAttribute("CNA.listacliente",(Object)regs);
            request.setAttribute("CNA.cliente", "OK");
            paginacion = true;
            //pager.setPager(regs);
            //pager.setPageSize(pgSize);
            request.setAttribute("locationView", "OK");
            sRet = "success";
        }
        if (paginacion) {
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            //navigate(pager, forma, sesion, request, user);
        }

        if ("find".equals(sRet)) {
            sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }


    /**Metodo encargado de insertar registros en la tabla de FOLIOS, REQUEST, INSPECTIONS y MOVEMENTS
     * segun las condiciones
     * @param conGlobal Es el objeto que establece la conexion con la base de datos
     * @return regresa iRet
     * @throws com.tecmty.SCAException si algun dato viene incorrecto se manda una exepcion
     */
    private int insertCNA(Connection conGlobal, HttpServletRequest request, 
                          String cuenta, long anom, long anomalia, 
                          String tipoOpcion, Date dNow) throws SCAException {

        int iRet = 0;
        ActionErrors aes = getErrors(request);
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                con.setAutoCommit(false);
            }

            UserSession user = getUser(request);
            log.debug("tipoOpcion " + tipoOpcion);
            if ("cuenta".equals(tipoOpcion)) { // ES PARA UN CNA DE UNA CUENTA
                if (anom == 0) {
                    FoliosDO folTmp = 
                        ServiciosMngr.buildRowForInsertFolioCNA(cuenta, 
                                                                tipoOpcion);
                    if (folTmp != null) {
                        folTmp.setCreatedDateTime(dNow);
                        folTmp.setCreatedUser(user.getUserId());
                        FoliosDAO.insert(folTmp, con);
                        RequestDO reqTmp = 
                            ServiciosMngr.buildRowForInsertCNA(folTmp, null, 
                                                               user, cuenta, 
                                                               anom, 
                                                               tipoOpcion);
                        RequestDAO.insert(reqTmp, con);
                        MovementsDO movTmp = 
                            ServiciosMngr.buildRowForInsertMovementCNA(folTmp, 
                                                                       user, 
                                                                       cuenta, 
                                                                       tipoOpcion);
                        
                        if(movTmp != null){
                            MovementsDAO.insert(movTmp, con);
                        }else{
                            aes.add("CNA.error", new ActionMessage("servicios.CNASinPrecio"));
                            saveErrors(request, aes);
                            request.setAttribute("CNA.error", "OK");
                            try {
                                con.rollback();
                                con.close();
                                return 0;
                            } catch (SQLException e1) {
                                throw new SCAException(e1);
                            }
                        }
                    }
                } else {
                    FoliosDO folTmp = 
                        ServiciosMngr.buildRowForInsertFolioCNA(cuenta, 
                                                                tipoOpcion);
                    if (folTmp != null) {
                        folTmp.setCreatedDateTime(dNow);
                        folTmp.setCreatedUser(user.getUserId());
                        FoliosDAO.insert(folTmp, con);
                        InspectionsDO insTmp = 
                            ServiciosMngr.buildRowForInsertInspectionsCNA(folTmp, 
                                                                          user, 
                                                                          anomalia);
                        InspectionsDAO.insert(insTmp, con);
                        RequestDO reqTmp = 
                            ServiciosMngr.buildRowForInsertCNA(folTmp, insTmp, 
                                                               user, cuenta, 
                                                               anom, 
                                                               tipoOpcion);
                        RequestDAO.insert(reqTmp, con);
                        //MovementsDO movTmp = ServiciosMngr.buildRowForInsertMovementCNA(folTmp,user,cuenta);
                        //MovementsDAO.insert(movTmp,con);
                    }
                }
            } else { //ES PARA UN CNA DE UN CLIENTE
                FoliosDO folTmp = 
                    ServiciosMngr.buildRowForInsertFolioCNA(cuenta, 
                                                            tipoOpcion);
                if (folTmp != null) {
                    folTmp.setCreatedDateTime(dNow);
                    folTmp.setCreatedUser(user.getUserId());
                    FoliosDAO.insert(folTmp, con);
                    RequestDO reqTmp = 
                        ServiciosMngr.buildRowForInsertCNA(folTmp, null, user, 
                                                           cuenta, anom, 
                                                           tipoOpcion);
                    RequestDAO.insert(reqTmp, con);
                    MovementsDO movTmp = 
                        ServiciosMngr.buildRowForInsertMovementCNA(folTmp, 
                                                                   user, 
                                                                   cuenta, 
                                                                   tipoOpcion);
                    if(movTmp != null){
                        MovementsDAO.insert(movTmp, con);
                    }else{
                        aes.add("CNA.error", new ActionMessage("servicios.CNASinPrecio"));
                        saveErrors(request, aes);
                        request.setAttribute("CNA.error", "OK");
                        try {
                            con.rollback();
                            con.close();
                            return 0;
                        } catch (SQLException e1) {
                            throw new SCAException(e1);
                        }
                    }
                }
            }
            con.commit();
        } catch (SQLException e) {
            log.error("ERRROR " + e.getMessage());
            aes.add("CNA.error", new ActionMessage("servicios.CNAerror"));
            saveErrors(request, aes);
            request.setAttribute("CNA.error", "OK");
            try {
                con.rollback();
            } catch (SQLException e1) {
                throw new SCAException(e);
            }
            //throw new SCAException(e);
        } finally {
            con = null;
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Función encargada de Actualizar los registros en la tabla de REQUESTS
     * @param doList es el objeto que contiene la lista de los elementos a actualizar
     * @param conGlobal Es el objeto que establece la conexion con la base de datos
     * @param form Es el objeto que contiene los datos nuevos a actualizar
     * @return regresa iRet 
     * @throws com.tecmty.SCAException Si algun dato viene incorrecto, se manda una exception
     */
    protected int updateMany(List doList, Connection conGlobal, FormBase form, 
                             HttpServletRequest request, List lCuentas, 
                             List lFolios) throws SCAException {
        CertNoAdeudoForm forma = (CertNoAdeudoForm)form;
        UserSession user = getUser(request);
        int iRet = 0;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);
            }
            int cuentas = 0;
            int folios = 0;
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                Date userNow = new Timestamp(System.currentTimeMillis());
                RequestDO doRow = new RequestDO();
                FoliosDO folTmp = new FoliosDO();
                MovementsDO movTmp = new MovementsDO();
                RequestDO doFilter = (RequestDO)it.next();
                doRow.setReqStatus(forma.getEstatusCambiar());
                doRow.setLastUpdateDateTime(userNow);
                doRow.setLastUpdateUser(user.getUserId());
                RequestDAO.update(doRow, doFilter, con);
                
                if (forma.getEstatusCambiar().equals(Constants.POR_PAGAR)) {
                    folTmp.setFolId(Long.parseLong(lFolios.get(folios).toString()));
                    movTmp = 
                            ServiciosMngr.buildRowForInsertMovementCNA(folTmp, user, 
                                                                       lCuentas.get(cuentas).toString(), 
                                                                       "cuenta");
                    
                    if(movTmp != null){
                        MovementsDAO.insert(movTmp, con);
                        cuentas++;
                        folios++;
                    }else{
                        ActionErrors aes = getErrors(request);
                        aes.add("CNA.error", new ActionMessage("servicios.CNASinPrecio"));
                        saveErrors(request, aes);
                        request.setAttribute("CNA.error", "OK");
                        try {
                            con.rollback();
                            con.close();
                            return 0;
                        } catch (SQLException e1) {
                            throw new SCAException(e1);
                        }
                    }
                }
                
            }

            con.commit();
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException e1) {
                throw new SCAException(e1);
            }
            throw new SCAException(e);
        } finally {
            con = null;
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    /**Función encargada de buscar los certificados de no adeudo solicitados por el actor
     * @param doFilter Es el objeto que contiene el filtro mediante el cual se realiza la busqueda
     * @param conGlobal Es el objeto que establece la conexion con la base de datos
     * @return Regresa una lista con los elementos encontrados
     * @throws com.tecmty.SCAException Si algun dato viene incorrecto, se manda una exception
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        List lRet = new ArrayList();
        List lTmp = new ArrayList();

        try {
            lTmp = 
ServiciosMngr.getServiciosCuentaVOCNA((ServiciosVO)doFilter, "req_id desc");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            HashMap hmTmp = (HashMap)i.next();
            lRet.add(ServiciosVO.buildFromDO(hmTmp));
        }
        return lRet;
    }

    private List findCliente(DataObject doFilter, 
                             Connection conGlobal) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();

        try {
            lTmp = 
ServiciosMngr.getServiciosClienteVOCNA((ServiciosVO)doFilter, "req_id desc");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            HashMap hmTmp = (HashMap)i.next();
            lRet.add(ServiciosVO.buildFromDO(hmTmp));
        }
        return lRet;
    }

    /**Función encargada de encontrar la cuenta solicitada 
     * @param doFilter Es el objeto que contiene el filtro mediante el cual se realiza la busqueda
     * @return regresa una lista con los elementos encontrados 
     * @throws com.tecmty.SCAException Si algun dato viene incorrecto, se manda una excepcion
     */
    protected List findCuenta(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getServiciosCuentaVOCNA((ServiciosVO)doFilter, "req_id desc");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    protected List findCuentaUpdate(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getServiciosCuentaVOUpdate((ServiciosVO)doFilter, 
                                         "LAST_UPDATE_DATETIME DESC");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    protected List findClienteUpdate(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getServiciosClienteVOUpdate((ServiciosVO)doFilter, 
                                          "LAST_UPDATE_DATETIME DESC");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    /**Función encargada de construir una lista de las casillas seleccionadas para ser actualizadas
     * para posteriormente regresarla y actualizar los registros correspondientes en la tabla de REQUESTS
     * @param form Es el objeto que contiene las casillas seleccionadas
     * @return regresa una lista con los elementos seleccionados para actualizarse
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exception
     */
    protected List buildRowsForUpdate(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String sTmp = ids[i];
            String reqId = sTmp.split("_")[1];
            RequestDO doFilter = new RequestDO();
            doFilter.setReqId(Long.parseLong(reqId));
            lRet.add(doFilter);
        }
        return lRet;
    }

    /**Funcion encargada de construir una lista de los registros que se van a imprimir
     * @param form es el objeto que contiene la lista de elementos
     * @return regresa una lista con los registros que se van a imprimir
     * @throws com.tecmty.SCAException
     */
    protected List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String sTmp = ids[i];
            String accId = sTmp.split("_")[0];
            AccountsDO doFilter = new AccountsDO();
            doFilter.setAccId(Long.parseLong(accId));
            lRet.add(Long.toString(doFilter.getAccId()));
        }
        return lRet;
    }


    /**Función encargada de realizar un filtrado de la busqueda del certificado de no adeudo 
     * solicitado por el actor
     * @param form Es el objeto que contiene los datos por el cual se realiza el filtrado
     * @param request
     * @return regresa un dataobject con el filtrado a realizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exception
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CertNoAdeudoForm forma = (CertNoAdeudoForm)form;
        ServiciosVO doRow = new ServiciosVO();
        String sTmp = null;

        if ((sTmp = forma.getCnaId()) != null && sTmp.length() != 0)
            doRow.setReqId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCnaStatus()) != null && sTmp.length() != 1 && 
            !sTmp.equals("-1"))
            doRow.setReqStatus(sTmp);
        //  if (forma.getAccId() == null || forma.getAccId().length() == 0 || "".equals(forma.getAccId()) )
        //	doRow.setReqType(Long.toString(Constants.REQ_TYPE_CNA));

        return doRow;
    }


    protected DataObject buildRowForInsert(FormBase form, 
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


    /**Función que me realiza la generación de los combos
     * @param sesion
     * @param request
     * @param form
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);


        if (sesion.getAttribute("EstatusCNA") == null) {
            sesion.setAttribute("EstatusCNA", 
                                (Object)Constants.getEstadoCNA());
        }
        if (sesion.getAttribute("EstatusCNA.CLIENTE") == null) {
            sesion.setAttribute("EstatusCNA.CLIENTE", 
                                (Object)Constants.getEstadoCNACliente());
        }
        if (sesion.getAttribute("EstatusCNA.EDIT") == null) {
            sesion.setAttribute("EstatusCNA.EDIT", 
                                (Object)Constants.getEstadoCNAEdit());
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        form.getAxn();
        user.getPermisos("");
        return true;
    }
}
