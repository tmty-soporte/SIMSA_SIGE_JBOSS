package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceXMLVO;
import com.tecmty.db.bean.LecturesSummaryDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubSecCtasVO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.bean.SubSecVO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.db.dao.LecturesSummaryDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubSecDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mariadb.MariaConnectorVO;
import com.tecmty.mariadb.MariaDataAccessObject;
import com.tecmty.mngr.CFDI2013Mngr;
import com.tecmty.mngr.CFDI33Mngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.mngr.MailSenderMngr;
import com.tecmty.struts.form.AjusteFacturaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.SubSecForm;
import com.tecmty.struts.util.RWWebServiceProxy;
import com.tecmty.struts.util.ReportCaller;

import com.tecmty.util.Correo;
import com.tecmty.util.Pager;
import com.tecmty.util.SerieFolioCorreo;
import com.tecmty.util.XML;
import com.tecmty.util.QRCode;

import java.io.IOException;

import java.io.StringReader;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Collections;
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

import org.json.simple.JSONObject;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

public class SubSecCloseAction extends ActionBase {
    private static Log log = LogFactory.getLog(SubSecCloseAction.class);
    private static String correoDe = "";
    private static String asunto = "";
    private static String password = "";
    private static String host = "";
    private static String port = "";
    private static final String GET_CURRENT_PERIOD = 
        "SELECT CCC_PERIOD FROM CURRENT_PERIOD WHERE SUB_ID = ? AND SEC_ID = ? ";
    private static final String CORREO_FALLIDO = "F";
    private static final String CORREO_EXITOSO = "E";
    private static final String STATUS_ENVIANDO = "ENVIANDO CORREOS";


    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, SCAException, 
                                               ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        UserSession user = getUser(request);
        int pgSize = user.getPageSize();
        Date dNow = new Timestamp(System.currentTimeMillis());
        HttpSession sesion = request.getSession();
        FormBase forma = (FormBase)form;
        SubSecForm ssForm = (SubSecForm)form;
        //String subsistema = ssForm.getSubId4e();
        //String sector = ssForm.getSecId4e();
        String subsistema = ssForm.getSubId();
        String sector = ssForm.getSecId();
        List lRetAddenda = new ArrayList();
        //log.debug("******************************** Este es el AXN: " + forma.getAxn() + " ********************************");
        if ("findSubSec".equals(forma.getAxn())) {
            List lTmp = new ArrayList();
            try {
                lTmp = find(buildFilterForFind(forma, request), null);
                //Valida encontro status del SUBSEC
                if (lTmp.size() > 0) {
                    //Cambio para el funcionamiento de ejecucion de factura por WS
                    String statusCode ="";
                    String statusCodeText="";
                    String dtrId = "";
                    String jobId = "";
                    SubSecDO ssRowE = new SubSecDO();
                    SubSecDO ssFilterE = new SubSecDO();
                    ssRowE.setBillPeriod(Constants.EMITIR_FACTURACION);
                    ssFilterE.setSubId(((SubSecVO)lTmp.get(0)).getSubId());
                    ssFilterE.setSecId(((SubSecVO)lTmp.get(0)).getSecId());
                    
                    //Se asigna el periodo a la forma
                    ssForm.setSubId4e( String.valueOf( ( (SubSecVO)lTmp.get(0)).getSubId())  );
                    ssForm.setSecId4e( String.valueOf( ( (SubSecVO)lTmp.get(0)).getSecId()) );
                    ssForm.setSxsBillPeriod4e( ((SubSecVO)lTmp.get(0)).getBillPeriod()  );
                    
                    if(((SubSecVO)lTmp.get(0)).getBillPeriod().equals( Constants.EMISION_EJECUCION )) {
                        HashMap dtStatus =  new HashMap();
                        try {
                            dtStatus = GeneracionFacturacionMngr.buscaStatus(((SubSecVO)lTmp.get(0)).getSubId(), ((SubSecVO)lTmp.get(0)).getSecId());
                        } catch (SQLException e) {
                             log.error(e.getMessage());
                        }
                        if (dtStatus.size() > 0) {            
                            dtrId = String.valueOf(((Double)dtStatus.get("DTR_ID")).longValue());
                            jobId = String.valueOf(((Double)dtStatus.get("JOB_ID")).longValue());
                            statusCode = String.valueOf(((Double)dtStatus.get("STATUS_CODE")).longValue());
                            statusCodeText = (String)dtStatus.get("STATUS_MESSAGE");
                            if(statusCode.equals("1")) {
                                try {
                                    String rwService = ConstantsMngr.getGeneralParameter("RW_SERVICE_JOB");
                                    RWWebServiceProxy rws = new RWWebServiceProxy(rwService);
                                    String getJob = rws.getJobInfo(Integer.valueOf(jobId), "", "");
                                    statusCode = getAttributeXMLString(getJob,"status code");
                                    statusCodeText = parseXMLForTag(getJob, "status");
                                    request.setAttribute("statusCode", statusCodeText);
                                } catch (Exception e) {
                                    log.debug(e.getMessage());
                                }
                            }
                        }
                    }
                    //Valida si el estatus esta en Emitir Facturacion
                    else if (((SubSecVO)lTmp.get(0)).getBillPeriod().equals(Constants.EMITIR_FACTURACION)) {
                        //Obtiene las subrutas faltantes de imprimir
                        List lSubRoute = 
                            SubSecDAO.getSubroutesToPrint(ssForm.getSubId(), 
                                                          ssForm.getSecId(), 
                                                          null);
                        request.setAttribute("subroute", lSubRoute);
                        request.setAttribute("subrouteMsj", "Existen " + lSubRoute.size() + " subrutas por emitir.");
                        HashMap dtStatus =  new HashMap();
                        try {
                            dtStatus = GeneracionFacturacionMngr.buscaStatus(((SubSecVO)lTmp.get(0)).getSubId(), ((SubSecVO)lTmp.get(0)).getSecId());
                        } catch (SQLException e) {
                             log.error(e.getMessage());
                        }
                        if (dtStatus.size() > 0) {           
                            dtrId = String.valueOf(((Double)dtStatus.get("DTR_ID")).longValue());
                            jobId = String.valueOf(((Double)dtStatus.get("JOB_ID")).longValue());
                            statusCode = String.valueOf(((Double)dtStatus.get("STATUS_CODE")).longValue());
                            statusCodeText = (String)dtStatus.get("STATUS_MESSAGE");
                            if(!statusCode.equals("4")){
                                request.setAttribute("statusCode", statusCodeText);
                            }
                        }
                    }

                    //Valida si el periodo esta en timbrado CFDI
                    if (((SubSecVO)lTmp.get(0)).getBillPeriod().equals(Constants.EMITIR_TIMBRADO_CFDI)) {

                        List lParams = new ArrayList();
                        lParams.add(new Long(Long.parseLong(ssForm.getSubId())));
                        lParams.add(new Long(Long.parseLong(ssForm.getSecId())));
                        String cccPeriod = (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD,
                                                                      lParams, 
                                                                      null, 
                                                                      new ConnectorVO()).get(0)).get("CCC_PERIOD");

                        //Busca si existen errores previos de timbrado
                        List lCfdiError = 
                            SubSecDAO.regresarPrint(ssForm.getSubId(), 
                                                    ssForm.getSecId(), 
                                                    cccPeriod, null);

                        if (!lCfdiError.isEmpty())
                            request.setAttribute("lCfdiError", lCfdiError);
                    }
                    
                    //Valida si el periodo esta en REGISTRO DE LECTURAS
                    if (((SubSecVO)lTmp.get(0)).getBillPeriod().equals(Constants.REGISTRO_DE_LECTURAS)) {
                        //Obtiene Totales de cuentas, lecturas registradas, lecturas pendientes etc.
                        List lCtasTotales = SubSecDAO.getCuentasToPrint(ssForm.getSubId(),ssForm.getSecId(),null);
                                                          
                        if(lCtasTotales.size() >0){
                            SubSecCtasVO voTmp = (SubSecCtasVO)lCtasTotales.get(0);
                            sesion.setAttribute("SubSecCtas", voTmp);
                            SubSecCtasVO voTmp1 = (SubSecCtasVO)lCtasTotales.get(0);
                            request.setAttribute("SubSecCtas1", voTmp1);
                        }
                        pager.setPager(lCtasTotales);
                        pager.setPageSize(lCtasTotales.size() + 1);
                       
                    }

                }
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            pager.setPager(lTmp);
            pager.setPageSize(lTmp.size() + 1);
            
        }
        //ENVIO DE FACTURAS OR CORREO
        /*if ("ENVIO DE FACTURAS".equals(Constants.ENVIAR_CORREOS)) {
            sRet = findCorreos("201310", subsistema, sector, request);
        }*/
        if ("closeStatus".equals(forma.getAxn())) {
            boolean actualizaPeriodo = true;
            SubSecDO ssRow = new SubSecDO();
            SubSecDO ssFilter = new SubSecDO();
            LecturesSummaryDO sumRow = new LecturesSummaryDO();
            LecturesSummaryDO sumFilter = new LecturesSummaryDO();
            String status = ssForm.getSxsBillPeriod4e();
            ssFilter.setSubId(Long.parseLong(subsistema));
            ssFilter.setSecId(Long.parseLong(sector));
            HashMap hmTmp = new HashMap();
            if (status.equals(Constants.REGISTRO_DE_LECTURAS) || 
                status.equals(Constants.VALIDACION_DE_LECTURAS))
                hmTmp = LecturesMngr.getLecturesCount(subsistema, sector);
            Connection con = null;
            Connection con2 = null;
            String mariadbUrl = "";
            String mariaDBUrl = "";
            MariaConnectorVO params = new MariaConnectorVO();
            boolean conectoToMaria = connectToMariaDB();
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                if(conectoToMaria==true){
                    mariaDBUrl =ConstantsMngr.getGeneralParameter("MARIADB_URL");
                    log.debug("Conectando a maria DB "+params.getUrlStr()+ " "+params.getDoSchema()+ " "
                    +params.getPassword()+ " "+params.getDataSourceName()+ " "+params.getDataSourceConnection()+ " "+params.getDriver());
                    con2 = DBConnector.getConnection(mariaDBUrl, 
                                                                  params.getDoSchema(), 
                                                                  params.getPassword(), 
                                                                  params.getDataSourceName(), 
                                                                  params.getDataSourceConnection(), 
                                                                  params.getDriver());
                }

                List lParams = new ArrayList();
                lParams.add(new Long(Long.parseLong(subsistema)));
                lParams.add(new Long(Long.parseLong(sector)));
                String cccPeriod = (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD,
                                                              lParams, con,
                                                              new ConnectorVO()).get(0)).get("CCC_PERIOD");

                if (status.equals(Constants.REGISTRO_DE_LECTURAS)) {
                    List lTmp = 
                        LecturesMngr.periodoFacturado(subsistema, sector);
                    if (lTmp.size() > 0) {
                        request.setAttribute("imposibleCerrar", 
                                             "Imposible cerrar el Registro de Lecturas, el periodo " + 
                                             lTmp.get(0) + 
                                             " ya fue facturado.");
                    } else {
                        List lSinLecturas = 
                            LecturesMngr.getAccountsWithoutLectures(subsistema, 
                                                                    sector);
                        if (lSinLecturas.size() > 0) {
                            /*
                            String cuentasSinLectura = "";
                            //Esta validación se hace para solo mostrar en pantalla 300 cuentas a las que les hace falta lectura
                            int cantCuentas = lSinLecturas.size();
                            int min = 300;
                            if(cantCuentas > min){
                                cantCuentas = min;
                            }
                            ///////////////////////////////////////////////////////////////////////////////////////////////////////
                            for (int i = 0; i < cantCuentas; i++) {
                                if (i > 0)
                                    cuentasSinLectura += ", ";

                                cuentasSinLectura +=
                                        (String)lSinLecturas.get(i);
                            }
                            if(lSinLecturas.size() > min){
                                cuentasSinLectura += " ...";
                            }
                            */
                            /*+
                                                 " Cuentas: " +
                                                 cuentasSinLectura*/request.setAttribute("cuentasSinLectura", 
                                                                                         lSinLecturas.size() + 
                                                                                         Constants.CUENTAS_SIN_LECTURA);
                            sesion.setAttribute("listaSinLecturas", 
                                                (Object)lSinLecturas);
                        } else {
                            ssRow.setBillPeriod(Constants.VALIDACION_DE_LECTURAS);
                            if (!hmTmp.isEmpty()) {
                                if (hmTmp.containsKey("REGISTRADA_ARCHIVO"))
                                    sumRow.setLsPDA(((Double)hmTmp.get("REGISTRADA_ARCHIVO")).longValue());
                                if (hmTmp.containsKey("REGISTRADA_MANUAL"))
                                    sumRow.setLsManual(((Double)hmTmp.get("REGISTRADA_MANUAL")).longValue());

                                sumRow.setSubId(Long.parseLong(subsistema));
                                sumRow.setSecId(Long.parseLong(sector));
                                sumRow.setComercialCal((String)hmTmp.get("CCC_PERIOD"));
                                LecturesSummaryDAO.insert(sumRow, con);
                                if(conectoToMaria==true){
                                    //////// INICIA INSERCION DE PERIODO EN MARIADB
                                    upsertCierrePeriodoMariaDB((String)hmTmp.get("CCC_PERIOD"),subsistema,sector,user.getUserId(),mariadbUrl,con2);
                                    ////////
                                }
                            }
                        }
                    }
                }
                if (status.equals(Constants.VALIDACION_DE_LECTURAS)) {
                    int iTmp = 
                        LecturesMngr.actualizaPromedioConsumo(subsistema, 
                                                              sector, user, 
                                                              dNow, con);
                    if (iTmp > 0) {
                        request.setAttribute("imposibleCerrar", 
                                             iTmp + Constants.LECTURAS_SIN_VALIDAR);
                    } else {
                        //ssRow.setBillPeriod(Constants.GENERACION_DE_ORDENES_PARA_MICROMEDICION);
                        ssRow.setBillPeriod(Constants.GENERACION_DE_CARGOS_DE_FACTURACION);
                        if (!hmTmp.isEmpty()) {
                            if (hmTmp.containsKey("MODIFICADA"))
                                sumRow.setLsModified(((Double)hmTmp.get("MODIFICADA")).longValue());
                            if (hmTmp.containsKey("ACEPTADA"))
                                sumRow.setLsAccepted(((Double)hmTmp.get("ACEPTADA")).longValue());
                            if (hmTmp.containsKey("ACEPTADA_CON_INSPECCION"))
                                sumRow.setLsInInspection(((Double)hmTmp.get("ACEPTADA_CON_INSPECCION")).longValue());

                            sumFilter.setSubId(Long.parseLong(subsistema));
                            sumFilter.setSecId(Long.parseLong(sector));
                            sumFilter.setComercialCal((String)hmTmp.get("CCC_PERIOD"));

                            LecturesSummaryDAO.update(sumRow, sumFilter, con);
                        }

                    }
                }
                if ( (status.equals(Constants.EMITIR_TIMBRADO_CFDI) && !getBillStatus(subsistema,sector)) || status.equals(Constants.EMISION_TIMBRADO_EJECUCION) ) {
                    log.debug("Timbrado en ejecucion SUB:" + subsistema + " SEC:" + sector + " PERIODO:" + cccPeriod);
                    actualizaPeriodo = false;
                    request.setAttribute("imposibleCerrar","Ya se encuentra timbrando las facturas");
                }
                if (status.equals(Constants.EMITIR_TIMBRADO_CFDI) && getBillStatus(subsistema,sector)) {
                    //Busca las facturas de la ruta que no tenga timbrado CFDI
                    List lXML=new ArrayList();
                    SubSecDO doRow = new SubSecDO();
                    SubSecDO doFilt = new SubSecDO();
                    try {
                        //**** CAMBIAR EL ESTATUS A TIMBRADO EN EJECUCION*********
                        //Estatus de emisión
                        doRow.setBillPeriod(Constants.EMISION_TIMBRADO_EJECUCION);
                        //Filtros
                        doFilt.setSubId(Long.parseLong(subsistema));
                        doFilt.setSecId(Long.parseLong(sector));
                        SubSecDAO.update(doRow, doFilt, null);
                        //********************************************************

                        HashMap hmRegs = CFDI2013Mngr.getInvoiceRouteRegs(subsistema, sector, cccPeriod);
                        long lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(null);
                        long totalInv = ((Double)hmRegs.get("TOTAL")).longValue();
                        long timbradosAnt = ((Double)hmRegs.get("TIMBRADOS_ANTERIORMENTE")).longValue();
                        HashMap hmTimbrados = CFDI33Mngr.generateCFDI(CFDI2013Mngr.getInvoicesToCFDI(subsistema, sector, cccPeriod), lNumberProcess, dNow, user.getUserId(), null);
                        long timbradosInv = ((Long)hmTimbrados.get("timbrados")).longValue();
                        long erroresInv = ((Long)hmTimbrados.get("errores")).longValue();
                        long erroresConsecutivos = ((Long)hmTimbrados.get("erroresConsecutivos")).longValue();
                        String sInterrumpido = (String)hmTimbrados.get("interrumpido");
                        if(hmTimbrados.get("listaXML")!=null)
                            lXML=(List)hmTimbrados.get("listaXML");
                        else
                            lXML=Collections.EMPTY_LIST;                    
                        //SE AGREGA VALIDAR SI LA CUENTA TIENE QUE TENER ADDENDA
                        lRetAddenda = GeneracionFacturacionMngr.getCuentasAddenda(subsistema, sector, "",cccPeriod, con);                  
                        //**** SI EL TIMBRADO TERMINO CORRECTAMENTE: ******************
                        //**** CAMBIAR A EMISION FACTURA, SI NO A EMITIR FACTURAS *****
                        if(totalInv == ( timbradosAnt + timbradosInv ) && lRetAddenda.size()==0){
                            doRow.setBillPeriod(Constants.EMITIR_FACTURACION);
                        }else if(totalInv == ( timbradosAnt + timbradosInv ) && lRetAddenda.size()>0){
                            doRow.setBillPeriod(Constants.AGREGAR_ADDENDA);
                        }else{
                            doRow.setBillPeriod(Constants.EMITIR_TIMBRADO_CFDI);
                        }
                        SubSecDAO.update(doRow, doFilt, null);
                        //*************************************************************
                    
                        //**** Se crea el mensaje a mostrar en pantalla ***************
                        String sMessage1 = "";
                        if(totalInv == ( timbradosAnt + timbradosInv )){
                            sMessage1 += "*** RESUMEN DE EMISION DE TIMBRADO CFDI ***\\n\\n";
                            sMessage1 += "Facturas timbradas: " + timbradosInv + "\\n";
                            if(timbradosAnt != 0 )
                                sMessage1 += "Facturas timbradas anteriormente: " + timbradosAnt + "\\n";
                            sMessage1 += "\\nEmision terminada satisfactoriamente";
                        }
                        else if( erroresInv > 0 && totalInv == ( timbradosAnt + timbradosInv + erroresInv) ){
                            sMessage1 += "*** RESUMEN DE EMISION DE TIMBRADO CFDI ***\\n\\n";
                            sMessage1 += "Facturas timbradas: " + timbradosInv + "\\n";
                            sMessage1 += "Facturas con errores: " + erroresInv + "\\n";
                            if(timbradosAnt != 0 )
                                sMessage1 += "Facturas timbradas anteriormente: " + timbradosAnt + "\\n";
                            sMessage1 += "\\nEmision terminada incompletamente.\\n";
                            sMessage1 += "Favor de consultar la relacion de errores para corregir los problemas e intentar el timbrado nuevamente.";
                        }
                        else {
                            sMessage1 += "*** RESUMEN DE EMISION DE TIMBRADO CFDI ***\\n\\n";
                            sMessage1 += "Facturas timbradas: " + timbradosInv + "\\n";
                            sMessage1 += "Facturas con errores: " + erroresInv + "\\n";
                            sMessage1 += "\\nEmision interrumpida.\\n";
                            if(sInterrumpido.equals("SI")){
                                sMessage1 += "Ocurrieron " + erroresConsecutivos + " intentos consecutivos de timbrado sin respuesta del PAC.\\n";
                                sMessage1 += "Favor de esperar unos minutos e intentarlo nuevamente.";
                            }
                            else
                                sMessage1 += "Favor de comunicarlo al Administrador de Sistemas.";
                        }
                        ///INICIA GENERACION DE XML
                        String directoryPathXML = 
                            GeneracionFacturacionMngr.getDirectoryPathXml();
                        String sAnio = cccPeriod.substring(0, 4) + "/";
                        String sMes = cccPeriod.substring(4, 6) + "/";
                        directoryPathXML += 
                                sAnio + sMes + subsistema + "/" + sector;
                        request.setAttribute("resumenCFDI",sMessage1);
                        for(Iterator i=lXML.iterator();i.hasNext();){
                            XML obTmp = (XML)i.next();
                            obTmp.crearXML(directoryPathXML);
                        }
                        lXML = new ArrayList();
                        //termina xml
                        //*************************************************************

                        log.debug("Termino Timbrado SUB:" + subsistema + " SEC:" + sector + " PERIODO:" + cccPeriod);
                        actualizaPeriodo = false;
                    } catch (Exception e) {
                        log.debug("Error en Timbrado SUB:" + subsistema + "\" SEC:" + sector + " PERIODO:" + cccPeriod + " \n" + e.getMessage());
                        //En caso de fallar, se debe regresar el estatus para que vuelva a ejecutar el proceso
                        doRow.setBillPeriod(Constants.EMITIR_TIMBRADO_CFDI);
                        SubSecDAO.update(doRow, doFilt, null);
                        actualizaPeriodo = false;
                    }
                }
                if (status.equals(Constants.AGREGAR_ADDENDA)) {
                    String ctaError = "";
                    HashMap hmTmpAdd = new HashMap();
                    hmTmpAdd = agregaAddenda(subsistema,sector, "",con);
                    ctaError = (String)hmTmpAdd.get("ctaError");
                       if(!ctaError.equals("")){
                        actualizaPeriodo = false;
                        String sMeg = "Las siguientes cuentas no cumplen con el formato de addenda:\\n"+ctaError;
                        request.setAttribute("imposibleCerrar",sMeg);
                    }
                    ssRow.setBillPeriod(Constants.EMITIR_FACTURACION);
                }
                if (status.equals(Constants.EMITIR_FACTURACION)) {
                    //String subrouteId = ssForm.getSubRouteId();

                    String sTmp = 
                        GeneracionFacturacionMngr.emisionFacturacion(subsistema, 
                                                                     sector, 
                                                                     cccPeriod, 
                                                                     user, 
                                                                     null, dNow);

                    List lSubRoute = 
                        SubSecDAO.getSubroutesToPrint(subsistema, sector, con);
                    request.setAttribute("subroute", lSubRoute);
                    request.setAttribute("subrouteMsj", "Existen " + lSubRoute.size() + " subrutas por emitir.");                        
                    if (sTmp != null) {
                        long lSubId = Long.parseLong(subsistema);
                        long lSecId = Long.parseLong(sector);
                        ///INICIA GENERACION DE XML
                        String directoryPathXML = 
                            GeneracionFacturacionMngr.getDirectoryPathXml();
                        String sAnio = cccPeriod.substring(0, 4) + "/";
                        String sMes = cccPeriod.substring(4, 6) + "/";
                        directoryPathXML += 
                                sAnio + sMes + subsistema + "/" + sector;
                        //1.- creamos la carpeta fisica de ubicacion de los xml
                        /*boolean bRet = 
                            GeneracionFacturacionMngr.generateFolder(directoryPathXML, 
                                                                     con);
                        if (bRet) {
                            //2.- creamos el objeto del tipo directorio
                            String sDirectory = 
                                GeneracionFacturacionMngr.generateObjectDirectory(lSubId, 
                                                                                  lSecId, 
                                                                                  cccPeriod, 
                                                                                  directoryPathXML, 
                                                                                  con);
                            //3.- generamos el archivo XML fisico
                            if(!"1".equals(GeneracionFacturacionMngr.generateInvoiceXml(0,0,0,0,lSubId,lSecId,cccPeriod,sDirectory,con))){
                                throw new SQLException("EMISION FACTURACION: ERROR AL GENERAR CARPETA FISICA DE UBICACION DE XML");
                            }
                        }
                        else{
                            throw new SQLException("ERROR AL GENERAR CARPETA FISICA DE UBICACION DE XML");
                        }*/
                        ///TERMINA GENERACION DE XML
                        
                        ///INICIA GENERAMOS EL PDF
                        //INICIA NUEVO
                        String subId = subsistema;
                        String secId = sector;
                        if(subsistema.length()==1)
                            subsistema="SUB0"+subsistema;
                        else
                            subsistema = "SUB" + subsistema;
                        if (sector.length() == 1)
                            sector = "SEC0" + sector;
                        else
                            sector = "SEC" + sector;
                        //creamos el directorio
                        //si el directorio ya existe lo deja intacto
                        String path = 
                            GeneracionFacturacionMngr.getPathInvoices();
                        ReportCaller rc = null;
                        //Valida si debe llamar a CFD o CFDI
                        if(cccPeriod.compareTo( ((String)sesion.getAttribute(Constants.PERIOD_STARTS_CFDI)) ) >= 0 ){
                            try {
                                //El primer parametro del jar es la cuenta, se mandara en 0 para que ejecute todo el SUBSEC
                            	//JAR CALL
                                String accId = "0";
                                
                                //Aggregado sPathCBB para variable "pathbase". Deposito de pdf
                                String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "facturas/";
                                //FacturacionMngr.createCBB(accId, subId, secId, cccPeriod, Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                                String test = QRCode.createCBBSubSec(accId, subId, secId, cccPeriod, sPathCBB, Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                                
                                String x = "stop test";
                            } catch (Exception e) {
                                throw new SQLException(e.getMessage());
                            }                            
                            //Llama a Factura que genera un PDF global
                            rc = new ReportCaller("REP04_FACTURA_CFDI_33.rdf", "FILE",path+"FAC_" + cccPeriod + "_" + subsistema + "_" + sector + ".pdf", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"), "", "YES");
                        }else{
                            rc = new ReportCaller("REP04_FACTURA.rdf", "FILE",path+"FAC_" + cccPeriod + "_" + subsistema + "_" + sector + ".pdf", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"), "", "YES");
                        }                        
                        request.setAttribute(FORWARD_RET,rc.runReport(Long.parseLong(sTmp)));
                        //TERMINA NUEVO
                        sRet = null;
                    }
                    actualizaPeriodo = false;
                }
                if (status.equals(Constants.ENVIAR_CORREOS)) {
                    if(checkPDF(subsistema,sector, cccPeriod)){
                        if(puedoEnviarCorreos(subsistema,sector)){  
                            sRet = findCorreos(cccPeriod, subsistema, sector,request);
                            log.debug("Obtener Correos");
                            if(!request.getAttribute("flagCorreosTotales").toString().startsWith("Adv") && !request.getAttribute("flagCorreosTotales").toString().startsWith("Err")){
                                cambiarStatusSubSec(subsistema, sector,Constants.REGISTRO_DE_LECTURAS);
                                log.debug("Cambia estatus: " + "Sub: "+subsistema + "Sec" + sector + " Registro de lecturas");    
                            }
                            else{
                                if(!request.getAttribute("flagCorreosTotales").toString().endsWith("más tarde")){
                                    cambiarStatusSubSec(subsistema, sector,Constants.REGISTRO_DE_LECTURAS);
                                    log.debug("Cambia estatus: " + "Sub: "+subsistema + "Sec" + sector + " Registro de lecturas mas tarde");
                                }
                                else{
                                    cambiarStatusSubSec(subsistema, sector,Constants.ENVIAR_CORREOS);
                                    log.debug("Cambia estatus: " + "Sub: "+subsistema + "Sec" + sector + " Enviar Correos");
                                    //request.setAttribute("correos","limite de correos alcanzado favor de esperar más tarde");
                                }
                            }
                            request.setAttribute("correos",sRet);
                            sRet="success";
                        } 
                        else
                            request.setAttribute("correos","Actualmente se encuentra enviado correos. Favor de intentarlo mas tarde");
                    }else {
                        request.setAttribute("correos","No se han generado las PDFs inividuales. Favor de generarlos");
                    }
                    actualizaPeriodo = false;
                } 
                if (actualizaPeriodo && 
                    request.getAttribute("imposibleCerrar") == null && 
                    request.getAttribute("cuentasSinLectura") == null) {

                    SubSecDAO.update(ssRow, ssFilter, con);
                }

                con.commit();
                if(conectoToMaria==true){
                    con2.commit();
                }
            } catch (SQLException e) {
                if (e.getMessage().indexOf("ORA-00001: unique constraint (" + 
                                           Constants.DO_SCHEMA + 
                                           ".PK_LECTURES_SUMMARY) violated") != 
                    -1) {
                    sumFilter.setSubId(sumRow.getSubId());
                    sumFilter.setSecId(sumRow.getSecId());
                    sumFilter.setComercialCal(sumRow.getComercialCal());
                    try {
                        LecturesSummaryDAO.delete(sumFilter, con);
                        LecturesSummaryDAO.insert(sumRow, con);
                        SubSecDAO.update(ssRow, ssFilter, con);
                        if(conectoToMaria==true){
                            upsertCierrePeriodoMariaDB((String)hmTmp.get("CCC_PERIOD"),subsistema,sector,user.getUserId(),mariadbUrl,con2);
                            con.commit();
                            con2.commit();
                        }else{
                            con.commit();
                        }
                    } catch (SQLException ex) {
                        log.error(ex.getMessage());
                        try {
                            con.rollback();
                            if(conectoToMaria==true && con2 != null){
                                con2.rollback();
                            }
                        } catch (SQLException ez) {
                            log.fatal(ez.getMessage());
                        }
                    }
                } else {
                    log.error(e.getMessage());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                    try {
                        //Guarda el Error en HIS_ERROR
                        GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, "CIERRE DE PERIODO DE FACTURACION", "Accion de cerrar el periodo de Facturacion", null);
                        con.rollback();
                        if(conectoToMaria==true && con2 != null){
                            con2.rollback();
                        }
                    } catch (SQLException ex) {
                        log.fatal(ex.getMessage());
                    }
                }
            } catch (Exception e) {
                //throw new SCAException(e);   
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    con.rollback();
                    if(conectoToMaria==true && con2 != null){
                        con2.rollback();
                    }
                } catch (SQLException ex) {
                    log.fatal(ex.getMessage());
                }
            } finally {
                if (con != null) {
                    try {
                        con.close();
                    } catch (SQLException x) {
                        log.fatal(x);
                    }
                }
                if(conectoToMaria==true){
                    if (con2 != null) {
                        try {
                            con2.close();
                        } catch (SQLException x) {
                            log.fatal(x);
                        }
                    }
                }
            }
            forma.setAxn("findSubSec");
            execute(mapping, forma, request, response);
        }
        if ("insertLect".equals(forma.getAxn())) {
            String comercialCal = 
                (String)LecturesMngr.getCurrentPeriod(new Date(), 
                                                      Long.parseLong(subsistema), 
                                                      Long.parseLong(sector)).get(sector);
            List lInsert = new ArrayList();
            List lSinLecturas = (List)sesion.getAttribute("listaSinLecturas");
            for (Iterator i = lSinLecturas.iterator(); i.hasNext(); ) {
                LecturesVO lectRow = new LecturesVO();
                long accId = Long.parseLong(i.next().toString());
                lectRow.setAccId(accId);
                //lectRow.setAccId(((Long)i.next()).longValue());
                lectRow.setAnmId(Constants.SIN_LECTURA_ANM_ID);
                /*lectRow.setAnmInfo1(Constants.SIN_ANOMALIA_ANM_INFO_ID);
                lectRow.setAnmInfo2(Constants.SIN_ANOMALIA_ANM_INFO_ID);*/
                lectRow.setLectLecture(0);
                lectRow.setRdrId(1);
                lectRow.setLectStatus(Constants.POR_VALIDAR);
                lectRow.setLectDate(new Date());
                lectRow.setCreatedUser(user.getUserId());
                lectRow.setCreatedDatetime(dNow);
                lectRow.setComercialCal(comercialCal);
                lectRow.setLastUpdateUser(user.getUserId());
                lectRow.setLastUpdateDateTime(dNow);
                lectRow.setSubId(Long.parseLong(subsistema));
                lectRow.setSecId(Long.parseLong(sector));
                lectRow.setLectCaptType(Constants.GENERADA_POR_CIERRE_DE_PERIODO);
                lInsert.add(lectRow);
            }
            Connection conGlobal = null;
            try {
                conGlobal = 
                        DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                               Constants.DO_SCHEMA, 
                                                               Constants.PASSWORD, 
                                                               Constants.DATASOURCE_NAME, 
                                                               Constants.DATA_SOURCE_CONNECTION, 
                                                               Constants.DRIVER);
                LecturesDAO.insertMany(lInsert, request, conGlobal);
                conGlobal.commit();
            } catch (SQLException e) {
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                log.error(e.getMessage());
                try {
                    conGlobal.rollback();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
            } finally {
                if (conGlobal != null) {
                    try {
                        conGlobal.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    }
                }
            }
            forma.setAxn("closeStatus");
            execute(mapping, forma, request, response);
        }
        if ("statusTimbradoAjax".equals(forma.getAxn())) {
            //Se obtiene el avance de facturas timbradas
            HashMap hmTmp = CFDI33Mngr.getPorcentajeTimbrado(ssForm.getSubId(), ssForm.getSecId(), null);
            String sPorcentaje = "0";
            String sMensaje = "CORRECTO";
            String sSXSStatus = "";
            
            if(hmTmp == null){
                sMensaje = "ERROR";
                sPorcentaje = "0";
            } else {
                sPorcentaje = (String)hmTmp.get("PORCENTAJE_AVANCE");
                sSXSStatus = (String) hmTmp.get("SXS_BILL_STATUS");
                
                //En caso de que sea 100% pero siga en timbrado, se colocará nuevamente a 99% para evitar confusiones al usuario final
                //Esta haciendo procesos finales de cambios de estatus y otras acciones
                /*if(sPorcentaje.equals("100") && sSXSStatus.equals(Constants.EMISION_TIMBRADO_EJECUCION) ){
                    sPorcentaje = "99";
                }*/
                
            }
            
            JSONObject resultJSON = new JSONObject();
             
            resultJSON.put( "result", "true" );
            resultJSON.put( "msj", sMensaje );
            resultJSON.put( "porcentaje", sPorcentaje);
            resultJSON.put( "subId", ssForm.getSubId());
            resultJSON.put( "secId", ssForm.getSecId());
            resultJSON.put( "sxsStatus", sSXSStatus);
            
            request.setAttribute( "resultado" , resultJSON.toJSONString() );
            sRet = "ajax";
        }
        //log.debug("******************************** ADIOS  ********************************");
        return sRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = SubSecDAO.insert((SubSecDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = SubSecDAO.deleteMany(doList, conGlobal);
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
SubSecDAO.update((SubSecDO)doRow, (SubSecDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
    
    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)SubSecDAO.select((SubSecDO)doFilter, (SubSecDO)null, 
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
            lRet = SubSecDAO.getSubSecVO(doFilter, "SUB_NAME,SEC_NAME");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            SubSecDO doFilter = new SubSecDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        SubSecDO doFilter = new SubSecDO();
        SubSecForm forma = (SubSecForm)form;
        String sTmp = null;
        if ((sTmp = forma.getSubId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doFilter.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doFilter.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSxsBillPeriod()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doFilter.setBillPeriod(sTmp);
        doFilter.setSxsStatus(Constants.ACTIV);
        return doFilter;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        SubSecDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new SubSecDO();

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
        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        try {
            super.setCombos(sesion, request, form);
            if (sesion.getAttribute("billPeriod") == null) {
                sesion.setAttribute("billPeriod", 
                                    (Object)Constants.getComboBillPeriod());
            }
            if (sesion.getAttribute("subsistemaSC") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaSC", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresSC") == null) {

                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresSC", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    /**
     * Busca los correos asi como el XML correspondiente y el PDF los cuales se adjuntan al correo y se envian
     * @param cccPeriod Periodo
     * @param subId Subsistema
     * @param scId Sector
     * @return Retirna un string para sabe si se envio o no el mensaje
     */
    private static String findCorreos(String cccPeriod, String subId, 
                                      String scId, HttpServletRequest request) throws Exception {
        List lTemp = Collections.EMPTY_LIST;
        String sRet="success";
        sRet = "";
        String pathXml = "";
        ArrayList archivos = null;
        List lReq = new ArrayList();
        MailSenderMngr enviar=new MailSenderMngr();
        ArrayList correos=new ArrayList();
        List regs = HisInvoiceXMLDAO.getParameters("DIRECTORY_PATH_XML"); //Se obtiene el path de los xml a enviar
        boolean flagMail = false;//Bandera para determinar si se van a consultar los parametros para enviar el correo
        for (Iterator i = regs.iterator(); i.hasNext(); )
            pathXml = (String)((HashMap)i.next()).get("VALUE");
        lTemp = HisInvoiceXMLDAO.getInvoiceCorreos(cccPeriod, scId, subId,CORREO_EXITOSO);
        if(lTemp.size() > 0){
            try {
                //NUEVO
                if(!flagMail){//Se valida que solo se ejecuten una vez los parametros para enviar el correo
                    crearMensaje();//Consulta correo, asunto, password, hotst y puerto, prametros necesarios paa el envio del correo
                    flagMail =  true;
                }
                for(Iterator i = lTemp.iterator(); i.hasNext();){
                    HisInvoiceXMLVO row = (HisInvoiceXMLVO)i.next();
                    archivos = new ArrayList();
                    ArrayList period = separarPeriodo(cccPeriod);
                    //Se agrega un "1" al nombre del archivo para realizar la busqueda y verificar que existe
                    archivos.add(row.getPath() + "1");
                    archivos.add(adjuntarXML(subId, scId, pathXml, row, period));
                    //Se agrega a una lista los correos destinatarios
                    correos.add(new Correo(String.valueOf(row.getInvoiceId()) ,fetchCorreo(row.getEmail()),asunto,crearCuerpo(new Date(),row.getClienteNombreCompleto()),archivos));
                }
                host = host.replaceAll("[\r|\n]","");
                int max=Integer.parseInt(getMaxEmail());
                //Se prepara el objeto correo con los parametros del remitente
                Correo remitente = new Correo(correoDe,password,host,port,"TLS",max);
                enviar = new MailSenderMngr(correos, correos.size(),remitente,sumaTotal());
                String sTmpE = "";
                String sTmpF = "";
                //Se verifica si se puede enviar el correo y se envia.
                if(enviar.puedoEnviar()){
                    int codigo = enviar.Enviar();
                    for(Iterator i=enviar.getCorreos().iterator();i.hasNext();){
                        Correo correo=(Correo)i.next();
                        if(correo.getStatus())
                            sTmpE += correo.getId() + ",";
                        else
                            sTmpF += correo.getId() + ",";
                    }
                    if(sTmpE.endsWith(","))
                        sTmpE = sTmpE.substring(0, sTmpE.length() - 1);
                    if(sTmpF.endsWith(","))
                        sTmpF = sTmpF.substring(0, sTmpF.length() - 1);
                    if(sTmpE.length() > 0){
                        //HisInvoiceXMLDAO.updateStatus(sTmpE,CORREO_EXITOSO);
                    }
                    if(sTmpF.length()>0){
                        //HisInvoiceXMLDAO.updateStatus(sTmpF,CORREO_FALLIDO);
                        lReq = enviar.getFallidos();
                    }
                    //Dependiendo del resultado de sRet se regresa un mensaje
                    switch(codigo){
                        case 0:{   //Codigo "0" significa que se ha enviado correctamente
                            sRet = "Correos enviados éxitosamente";
                            break;
                        }
                        case 1:{   //Codigo "1" limite de envios por hora
                            sRet = "Advertencia Se ha llegado al limite de envios en una hora y no se han enviado todos los correos. Favor de intentarlo más tarde";
                            break;
                        }
                        case 2:{    //Codigo "2" de error no se encontro el pdf de la factura
                            sRet = "Error al enviar los correos, favor de mandarlos manualmente";
                            break;
                        }
                        case 3:{    //Codigo "3" de error limite de correos alcanzados por dia
                            sRet = "Error, limite de envios alcanzados";
                            break;
                        }
                    }
                }   
                if(max<correos.size()&& !sRet.startsWith("Adv"))
                    sRet += ". Se ha llegado al límite favor de intentarlo en la siguiente hora";
            } catch (Exception e) {
                log.error("Error al ver el correo: " + e.getMessage());
                if(enviar.getFallidos().size()>0){
                    lReq = enviar.getFallidos(); //Se almacenan los mail  a los que no se pudo enviar correo
                    sRet = "Error en la base de datos. Favor de intentar de nuevo más tarde o reenvíe todos los correos maualmente";
                }
            } finally{
               //Al final se guarda e un lista información de los mail a los que no se pudo enviar correo y se envia a la vista
                ArrayList lTmp2=new ArrayList();
                if(lReq.size()>0){
                    for(Iterator i = lReq.iterator(); i.hasNext(); ){
                            List lTmp = HisInvoiceXMLDAO.getInfoCorreo(((Correo)i.next()).getId() );
                        HashMap valueRaw=(HashMap)lTmp.get(0);
                        if(lTmp.size()>0){
                            lTmp2.add(new SerieFolioCorreo((String)valueRaw.get("SERIE"), (String)valueRaw.get("FOLIO"), (String)valueRaw.get("EMAIL")));
                        }
                    }
                    request.setAttribute("lCorreo", lTmp2);
                }
            }
        }
        request.setAttribute("flagCorreosTotales",sRet);
        return sRet;
    }

    private static void updateStatusSubSecCorreo(String status,String sub,String sec) throws SQLException {
        SubSecDO doTmp = new SubSecDO();
        SubSecDO doFil = new SubSecDO();
        doTmp.setBillPeriod(status);
        doFil.setSubId(Long.parseLong(sub));
        doFil.setSecId(Long.parseLong(sec));
        SubSecDAO.update(doTmp,doFil,null);
    }


    /**
     * Adjunta los archivos XML
     * @param  subId    subsistema
     * @param  scId     sector
     * @param  pathXml  ruta de los archivos XML
     * @param  row      registro actual de la base de datos que contiene el nombre del XML
     * @param  period   periodo
     * @return          retorna la lista de archivos adjuntos
     */

    private static String adjuntarXML(String subId, String scId, 
                                         String pathXml, 
                                         HisInvoiceXMLVO row, 
                                         ArrayList period) {
        if (row.getXmlName().toLowerCase().endsWith(Constants.XML_EXTENSION))
            return (pathXml + (String)period.get(0) + "/" + 
                         (String)period.get(1) + "/" + subId + "/" + scId + 
                         "/" + row.getXmlName() + Constants.EXTENSION_FLAG);
        else
            return (pathXml + (String)period.get(0) + "/" + 
                         (String)period.get(1) + "/" + subId + "/" + scId + 
                         "/" + row.getXmlName() + Constants.XML_EXTENSION);
    }
    
    /**
     * Separa el periodo en dos Mes y Año
     * @param periodo que se desa separar
     * @return Lista con el Año y Mes actuales
     */
    private static ArrayList separarPeriodo(String periodo) {
        ArrayList lTemp = null;
        if (periodo.length() == 6) {
            lTemp = new ArrayList(2);
            lTemp.add(0, periodo.substring(0, 4));
            lTemp.add(1, periodo.substring(4));
        }
        return lTemp;
    }

    /**
     * Parametriza los datos necesarios para enviar el correo
     */
    private static void crearMensaje() {
        Date dNow = new Date();
        try {
            correoDe = getCorreo();
            asunto = getAsunto();
            password = getPass();
            host = getHost();
            port = getPort();
        } catch (SQLException e) {
            log.error("Error al hacer la consulta", e);
        }
    }

    private static String crearCuerpo(Date dNow,String nombre) throws SQLException {
        String cuerpo = getCuerpo();
        cuerpo = cuerpo.replaceAll((String)Constants.SECUENCIA_FECHA, Constants.DATE_FORMAT.format(dNow));
        cuerpo = cuerpo.replaceAll((String)Constants.SECUENCIA_NOMBRE, nombre);
        cuerpo=cuerpo.replaceAll(" ","_");
        return cuerpo;
    }

    /**
     * Obtiene el cuerpo del mensaje de la Base de Datos.
     * @return Cuerpo del mensaje
     * @throws SQLException
     */
    private static String getCuerpo() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_BODY").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el puerto del servidor para enviar el mensaje de la Base de Datos.
     * @return Puerto
     * @throws SQLException
     */
    private static String getPort() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_PORT_OUT").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el host de la cuenta de correo que envia los mensaje de la Base de Datos.
     * @return Host
     * @throws SQLException
     */
    private static String getHost() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_SERVER").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el asunto del correo de la Base de Datos.
     * @return Asunto
     * @throws SQLException
     */
    private static String getAsunto() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_SUBJECT").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene el correo el cual envia os mensajes de la Base de Datos.
     * @return Correo
     * @throws SQLException
     */
    private static String getCorreo() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_ACCOUNT").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    /**
     * Obtiene la contraseña del correo el cual envia los mensajes de la Base de Datos.
     * @return Contraseña
     * @throws SQLException
     */
    private static String getPass() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_PASSWORD").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
    
    private static ArrayList fetchCorreo(String cadena) {
        ArrayList lTmp=new ArrayList();
        String[] aTmp;
        cadena=cadena.replaceAll(" ","");
        aTmp=cadena.split(",");
        for(int i=0; i<aTmp.length; i++)
            lTmp.add(aTmp[i]);
        return lTmp;
    }

    /**
     * Obtiene el numeor maximo de correos por enviar
     * @return el máximo de correos por enviar
     * @throws SQLException  [description]
     */
    private static String getMaxEmail() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("SEND_MAX_MAIL").iterator(); 
             i.hasNext(); )
            sRet = (String)((HashMap)i.next()).get("VALUE");
        return sRet;
    }
    
    /**
     * Calcula la cantidad de correos pendientes por enviar  enviados en una hora
     * @return la cantidad de correos con status Pendiente y Enviados en un lapso de una hora
     * @throws SQLException  [description]
     */
    private static int sumaTotal() throws SQLException {
        List lTmp = HisInvoiceXMLDAO.getCorreosPorEnviar();
        HashMap valueRaw = (HashMap)lTmp.iterator().next();
        return (int)Double.parseDouble(valueRaw.get("TOTAL").toString());
    }

    private boolean puedoEnviarCorreos(String subId,String secId) throws SQLException {
        return alguienEnviaCorreos() ? false : cambiarStatusSubSec(subId,secId,STATUS_ENVIANDO);
    }

    private boolean alguienEnviaCorreos() throws SQLException {
        List lParams=new ArrayList();
        lParams.add(STATUS_ENVIANDO);
        List statusEnvio=SubSecDAO.select("SELECT SUB_ID FROM SUB_X_SEC WHERE SXS_BILL_STATUS=?",lParams,null,new ConnectorVO());
        return statusEnvio.size()>0;
    }

    private boolean cambiarStatusSubSec(String subId,String secId,String status) throws SQLException {
        updateStatusSubSecCorreo(status, subId,secId);
        return true;
    }

    private boolean checkPDF(String subsistema, String sector, String cccPeriod) throws SQLException {
        List lTmp = HisInvoiceXMLDAO.getStatusPDF(subsistema,sector, cccPeriod);
        if(lTmp.size()>0){
            HashMap valueRaw = (HashMap)lTmp.iterator().next();
            return (valueRaw.get("STATUS").toString()).equals("F");
        }
        else
            return false;
    }
    private boolean getBillStatus(String subSistema, String sector) throws SQLException {
        List lParams=new ArrayList();
        lParams.add(Constants.EMITIR_TIMBRADO_CFDI);
        lParams.add(subSistema);
        lParams.add(sector);
        List statusEnvio=SubSecDAO.select("SELECT SUB_ID FROM SUB_X_SEC WHERE SXS_BILL_STATUS=? AND SUB_ID=? AND SEC_ID=?",lParams,null,new ConnectorVO());
        return statusEnvio.size() > 0;
    }

    private boolean connectToMariaDB() {
        try {
            return "TRUE".equals(ConstantsMngr.getGeneralParameter("TRANS_TOMA_LECT"));
        } catch (SQLException e) {
            log.error("Error en la conexión a la base de datos");
            return false;
        }
    }

    private int upsertCierrePeriodoMariaDB(String periodo,String subsistema,String sector,String usuario,String mariadbUrl,Connection con2) throws SQLException{
        int iRet=0;
        String SQL_UPSERT_CIERRE_PERIODO = "\n" + 
        "       INSERT INTO cierre_periodo(periodo,sub_id,sec_id,fecha_creacion,usuario_creacion,fecha_modificacion,usuario_modificacion)\n" + 
        "       VALUES(?,\n" + 
        "       ?,\n" + 
        "       ?,\n" + 
        "       SYSDATE(),\n" +
        "       ?,\n" +
        "       SYSDATE(),\n" +
        "       ?) ON duplicate KEY\n"+
        "        UPDATE usuario_modificacion=VALUES(usuario_modificacion),\n"+
        "        fecha_modificacion=SYSDATE()\n";
        List lParams = new ArrayList();
        lParams.add(periodo);
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        lParams.add(usuario);
        lParams.add(usuario);
        iRet=MariaDataAccessObject.executeUpdate(SQL_UPSERT_CIERRE_PERIODO, lParams, con2, new MariaConnectorVO(mariadbUrl));
        return iRet;
    }
    
    private static final String SET_INVOICE_ADDENDA= "{? = call SET_INVOICE_ADDENDA(?,?)}";
    
    public static HashMap agregaAddenda(String subsistema, String sector, String pAccId, Connection con) throws Exception {
        HashMap hmRet = new HashMap();
        String sAccId = "";
        int iRet = 0;
        ArrayList lParams = new ArrayList();
        lParams.add(subsistema);
        lParams.add(sector);
        String cccPeriod = (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD,
                                                      lParams, 
                                                      null, 
                                                      new ConnectorVO()).get(0)).get("CCC_PERIOD");

        List lRet = GeneracionFacturacionMngr.getCuentasAddenda(subsistema, sector, pAccId, cccPeriod, con);
        //Iteramos las cuentas que tienen la plantilla para Addenda
        for(Iterator i= lRet.iterator(); i.hasNext();){
            HashMap hmI = (HashMap)i.next();
            long accId = Long.parseLong( (String)hmI.get("accId") );
            String sAddenda = (String)hmI.get("plantilla");
            long invoiceId = Long.parseLong( (String)hmI.get("invoiceId") );
            //Validamos que la plantilla tenga la etiqueta correcta para la addenda
            String banderaCorrecto = CFDI2013Mngr.parseXMLForTag(sAddenda,"cfdi:Addenda");
            if(banderaCorrecto != null ){
                List lCampo = GeneracionFacturacionMngr.getAddendaXCampos(accId, con);
                for(Iterator it = lCampo.iterator(); it.hasNext();){
                    HashMap hm = (HashMap)it.next();
                    String funcion = (String) hm.get("FUNCION");
                    String clave = (String) hm.get("CLAVE");
                    //Despues de obtener los campos de la tabla de acc_x_addenda, reemplazamos el nombre de la funcion
                    List lParamSt  = new ArrayList();
                    lParamSt.add(new Long(accId));
                    lParamSt.add(new Long(cccPeriod));
                    String GET_FUNCION= "{? = call "+funcion+"(?,?)}";
                    String sRet = DataAccessObject.callToStoreFunString(GET_FUNCION, lParamSt, con, new ConnectorVO());
                    sAddenda = sAddenda.replaceAll(clave,sRet);
                }
                //Si traemos un invoice id, agregamos la addenda al xml de la factura
                if(!"0".equals(String.valueOf(invoiceId))){ 
                    iRet += Long.parseLong( GeneracionFacturacionMngr.addAddendaToXML(invoiceId, sAddenda, con));
                    GeneracionFacturacionMngr.generateXML(accId, invoiceId, cccPeriod, con );
                }
            } else{
                sAccId += accId + " \\n";
            }
            hmRet.put("ctaError", sAccId);
            hmRet.put("ctaCorrecta",  String.valueOf(iRet));
        }
        return hmRet;
    }
    
    public static String parseXMLForTag(String xml) {
         try {
             // Create XMLPullParserFactory & XMLPullParser
             XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
             XmlPullParser parser = factory.newPullParser();
             parser.setInput(new StringReader(xml));
             String str = "";
             // boolean to indicate desired tag has been found
             boolean foundTag = false;
             // variable to fill contents
             StringBuffer tagContents = new StringBuffer();
    
             // loop over document
             int eventType = parser.getEventType();
             while (eventType != XmlPullParser.END_DOCUMENT) {
                 switch (eventType) {
                 case XmlPullParser.START_TAG:
                         // New start tag inside desired tag
                         tagContents.append("<" + parser.getName() + ">");
                     break;
                 case XmlPullParser.END_TAG:
                         // end tag inside desired tag
                         str += tagContents.append("</" + parser.getName() + ">");
                     break;
                 case XmlPullParser.TEXT:
                         // text inside desired tag
                         str =String.valueOf(tagContents.append(parser.getText()));
                     break;
                 }
                 // Get next event type
                 eventType = parser.next();
             }
             return str;
         } catch (Exception e) {
             return null;
         }
     }
    
    private static String getAttributeXMLString(String xml, String atributo)throws Exception{
        String sValor[] = xml.split(atributo+ "=\"" );
        if(sValor.length > 0){
            String sTmp = sValor[1];
            return sTmp.split("\"")[0];
        }
        return "";
    }
    
    public static String parseXMLForTag(String xml, String tag) {
        try {
            // Create XMLPullParserFactory & XMLPullParser
            XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
            XmlPullParser parser = factory.newPullParser();
            parser.setInput(new StringReader(xml));
            
            // boolean to indicate desired tag has been found
            boolean foundTag = false;
            // variable to fill contents
            StringBuffer tagContents = new StringBuffer();
            
            // loop over document
            int eventType = parser.getEventType();
            while (eventType != XmlPullParser.END_DOCUMENT) {
                switch (eventType) {
                case XmlPullParser.START_TAG:
                    if (parser.getName().equals(tag)) {
                        // Found tag, start appending to tagContents
                        foundTag = true;
                    } else if (foundTag) {
                        // New start tag inside desired tag
                        tagContents.append("<" + parser.getName() + ">");
                    }
                    break;
                case XmlPullParser.END_TAG:
                    if (parser.getName().equals(tag)) {
                        // Finished gathering text for tag
                        return tagContents.toString();
                    } else if (foundTag) {
                        // end tag inside desired tag
                        tagContents.append("</" + parser.getName() + ">");
                    }
                    break;
                case XmlPullParser.TEXT:
                    if (foundTag) {
                        // text inside desired tag
                        tagContents.append(parser.getText());
                    }
                    break;
                }
                // Get next event type
                eventType = parser.next();
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
