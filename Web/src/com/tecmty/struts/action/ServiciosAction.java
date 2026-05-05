package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.CatTipoCalleDO;
import com.tecmty.db.bean.CatTipoDeInteriorDO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.ClientsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.ReqxConceptDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatSectorxResidentialZoneDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.CatTipoCalleDAO;
import com.tecmty.db.dao.CatTipoDeInteriorDAO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.db.dao.ReqxConceptDAO;
import com.tecmty.db.dao.ServiciosDAO;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.AltaContratoForm;
import com.tecmty.struts.form.ClientesForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ServiciosForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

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


/**
 * Valor que puede tomar el axn dependiendo del punto en el que se utilicen.
 * 
 * anonimo               : Valor del axn para insertar un cliente anonimo y generarle un contrato.
 * conceptosContrato     : Valor del axn para ingresar los conceptos que se contratan en el alta de contrato.
 * direccionPred         : Valor del axn para ingresar la dirección del predio en el alta de contrato.
 * preDatosPred          : Valor del axn cuando se selecciono cliente anonimo, para insertar un cliente nuevo.
 * datosPred             : Valor del axn para ingresar los datos generales del lote a una solicitud.
 * findClient            : Valor del axn para generar la busqueda del cliente.
 * findAccDirEntrega     : Valor del axn para generar la consulta de la dirección de entrega de una cuenta.
 * inserReq              : Valor del axn para insertar todos los datos ya capturados ala solicitud.
 * conceptos             : Valor del axn para insertar los conceptos que se le cargaran al cliente con la solicitud.
 * 
 * @autor: Selene Olvera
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
public class ServiciosAction extends ActionBase {
    private static Log log = LogFactory.getLog(ServiciosAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        HttpSession sesion = request.getSession();
        UserSession user = (UserSession)sesion.getAttribute("session.user");
        FormBase forma = (FormBase)form;
        AltaContratoForm formaAlta = (AltaContratoForm)forma;
        ActionErrors aes = getErrors(request);
        Date dNow = null;
        long lreqId = 0L;
        //long lclnId = 0L;
        if (forma.getAxn() == null || "null".equals(forma.getAxn())) {
            if(forma.getAxn() == null)
            {
                formaAlta.setAxnRetAltaContrato("");
                formaAlta.setActionRetAltaContrato("");
                formaAlta.setReqId("");
            }
            sesion.setAttribute("conceptos",null);
            sesion.removeAttribute("conceptos");
            sesion.setAttribute("busquedaCln",null);
            sesion.removeAttribute("busquedaCln");
            AltaContratoForm resetForm = (AltaContratoForm)form;
            limpiarPantalla4e(forma);
            resetForm.resetform(mapping, request);
            formaAlta.setIndexPos("0");
            sRet = "success";
        }
        
        if("generacionContrato.do".equals(formaAlta.getActionRetAltaContrato()))
            request.setAttribute("regresarGenCon", "salir");
        /*if ("anonimo".equals(forma.getAxn())) {
            try {
                //formaAlta.setNumcliente(String.valueOf(ClientsDAO.getClientesID()));
                formaAlta.setNumcliente(ServiciosMngr.getClienteAnonimo(Constants.GENERAL_PARAMETER_CLIENTE_ANONIMO));
                ClientsDO cliente = new ClientsDO();
                cliente.setClnName("Anonimo " + formaAlta.getNumcliente());
                //request.setAttribute("busquedaCln", cliente);
                sesion.setAttribute("busquedaCln", cliente);
                sesion.removeAttribute("flujoContratos");
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "success";
        }*/
        if ("cambiaCombo".equals(forma.getAxn())) {
            List lTmp;
            try {
                lTmp = InspectionsDAO.getTarifa(formaAlta.getGiro(), null);
                sesion.setAttribute("tarifa.TARID", (Object)lTmp);
                formaAlta.setClnDirFis(formaAlta.getClnDirFisAux());
                if (lTmp.size() > 0)
                    formaAlta.setTarifa(String.valueOf(((HashMap)lTmp.get(0)).get("RTE_ID")));
                forma.setAxn("conceptosContrato");
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("conceptosContrato".equals(forma.getAxn())) {
            sesion.getAttribute("busquedaCln").toString();
            List lTmp = new ArrayList();
            if("1".equals(formaAlta.getCheckIrregular()))
                formaAlta.setIrregular("1");
            else
                formaAlta.setIrregular("0");
            if("-1".equals(formaAlta.getTipoInterior()))
                formaAlta.setNum("");
            /*if(!"".equals(formaAlta.getCuenta())){            
                List lTmp2 = findCuenta(ServiciosMngr.buildFilterForFindCuentaDirEntrega(forma));
                if (lTmp2 != null) {
                    if (lTmp2.size() == 1) { //encontro el registro solicitado
                        ServiciosVO doRow = (ServiciosVO)lTmp2.get(0);
                        sesion.setAttribute("busquedaAccount", doRow);
                        request.setAttribute("busquedaAccount", doRow);
                    }
                } else { //la cuenta esta inactiva
                    sesion.setAttribute("busquedaAccount", null);
                    request.setAttribute("busquedaAccount", null);
                    formaAlta.setCuenta("");
                    sesion.setAttribute("busquedaAccountInactiva", 
                                        Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                    request.setAttribute("busquedaAccountInactiva", 
                                         Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                }
            }*/
            try {
                //FIXME buscar la tarifa seleccionada
                if (formaAlta.getTarifa() == null || 
                    "null".equals(formaAlta.getTarifa()) || 
                    "".equals(formaAlta.getTarifa()))
                    formaAlta.setTarifa("0");
                lTmp = 
ServiciosMngr.getConceptosServicios(formaAlta.getTarifa());
                sesion.setAttribute("giro.GIRID", 
                                    (Object)ServiciosMngr.getGirosFromTarifa(formaAlta.getTarifa()));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            //request.setAttribute("conceptos", (Object)ServiciosMngr.getConceptos());
            sesion.setAttribute("conceptos", (Object)lTmp);
            formaAlta.setIndexPos("2");
            //////
            String subsistemaId = formaAlta.getSubsistema();
            String sectorId = formaAlta.getSector();
             if ((formaAlta.getColonia() != null)) {
                 String codigoPostal = CatResidentialZoneDAO.getCodigoPostal(formaAlta.getColonia());
                 formaAlta.setCodigoPostal(codigoPostal);
                 List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(formaAlta.getColonia()));
                 if(lSubSec.size() > 0){
                     SubsystemDO doOrder = new SubsystemDO();
                     doOrder.setSubId(0);
                     List lSubTmp = new ArrayList();
                     List lSecTmp = new ArrayList();
                     long subActual = Long.parseLong(subsistemaId);//((SubsystemDO)((List)lSubSec.get(0)).get(0)).getSubId();
                     long secActual = Long.parseLong(sectorId);//((SectorsDO)((List)lSubSec.get(0)).get(1)).getSecId();
                     for(int i = 0;i < lSubSec.size();i++){
                         SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                         SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                         if(i == 0){
                            lSubTmp.add(subsystem);
                         }else{
                             SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                             if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                 lSubTmp.add(subsystem);
                             }
                         }
                         if(subsystem.getSubId() == subActual){
                             lSecTmp.add(sector);
                         }
                         
                     }
                     sesion.setAttribute("residentialZone.SUB_ID", (Object)lSubTmp);
                     sesion.setAttribute("residentialZone.SEC_ID", (Object)lSecTmp);
                     formaAlta.setSubsistema(Long.toString(subActual));
                     formaAlta.setSector(Long.toString(secActual));
                 }
                 
                 formaAlta.setClnDirFis(formaAlta.getClnDirFisAux());
             }
            //////
            //sRet = "concepCon";
            sRet = "success";
        }
        if ("direccionPred".equals(forma.getAxn())) {
            sesion.getAttribute("busquedaCln").toString();

            String direccionFiscal;

            direccionFiscal = 
                    validaExistenciaDirFis(formaAlta.getNumcliente());
            formaAlta.setClnDirFis(direccionFiscal);
            if (direccionFiscal == null) {
                direccionFiscal = 
                        getTipoCalle(formaAlta.getTipoCalle()) + "  " + 
                        formaAlta.getCalle() + "  " + formaAlta.getLote();
                if (!"-1".equals(formaAlta.getTipoInterior())) {
                    direccionFiscal += 
                            "  " + getNumInterior(formaAlta.getTipoInterior()) + 
                            "  " + formaAlta.getNum();
                }
                direccionFiscal += 
                        "  " + "Colonia " + getNombreColonia(formaAlta.getColonia()) + 
                        "  " + "C.P. " + formaAlta.getCodigoPostal();
                formaAlta.setClnDirFis(direccionFiscal);
            }
            sRet = "dirPred";
        }
        if ("preDatosPred".equals(forma.getAxn())) {
            if (!"insertAnonimo".equals((String)sesion.getAttribute("flujoContratos"))) {
                sesion.setAttribute("flujoContratos", "inicioContrato");
                log.debug("mi mensaje de debug: " + "se creo la variable");
            }
            if ("inicioContrato".equals((String)sesion.getAttribute("flujoContratos"))) {
                /*if ("true".equals(formaAlta.getAnonimo())) {
                    try {
                        insert(buildRowForInsert(forma, request), null);
                        sesion.setAttribute("flujoContratos", "insertAnonimo");
                        ClientsDO cliente = new ClientsDO();
                        ClientsDO doOrder = new ClientsDO();
                        doOrder.setClnId(0);
                        cliente.setClnId(Long.parseLong(formaAlta.getNumcliente()));
                        cliente =
                                (ClientsDO)ClientsDAO.select(cliente, doOrder,
                                                             null).get(0);
                        sesion.setAttribute("busquedaCln", cliente);
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }
                }*/
            }
            forma.setAxn("datosPred");
        }
        if ("datosPred".equals(forma.getAxn())) {
            if("1".equals(formaAlta.getCheckIrregular()))
                formaAlta.setIrregular("1");
            else
                formaAlta.setIrregular("0");
            if("-1".equals(formaAlta.getTipoInterior()))
                formaAlta.setNum("");
            /*if(!"".equals(formaAlta.getCuenta())){            
                List lTmp = 
                    findCuenta(ServiciosMngr.buildFilterForFindCuentaDirEntrega(forma));
                //if (lTmp.size() > 0) {
                if (lTmp != null) {
                    if (lTmp.size() == 1) { //encontro el registro solicitado
                        ServiciosVO doRow = (ServiciosVO)lTmp.get(0);
                        sesion.setAttribute("busquedaAccount", doRow);
                        request.setAttribute("busquedaAccount", doRow);
                    }
                } else { //la cuenta esta inactiva
                    sesion.setAttribute("busquedaAccount", null);
                    request.setAttribute("busquedaAccount", null);
                    formaAlta.setCuenta("");
                    sesion.setAttribute("busquedaAccountInactiva", 
                                        Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                    request.setAttribute("busquedaAccountInactiva", 
                                         Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                }
            }*/
            if ((formaAlta.getColonia() != null)) {
                String codigoPostal = CatResidentialZoneDAO.getCodigoPostal(formaAlta.getColonia());
                formaAlta.setCodigoPostal(codigoPostal);
                List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(formaAlta.getColonia()));
                if(lSubSec.size() > 0){
                    SubsystemDO doOrder = new SubsystemDO();
                    doOrder.setSubId(0);
                    List lSubTmp = new ArrayList();
                    List lSecTmp = new ArrayList();
                    long subActual = ((SubsystemDO)((List)lSubSec.get(0)).get(0)).getSubId();
                    long secActual = ((SectorsDO)((List)lSubSec.get(0)).get(1)).getSecId();
                    for(int i = 0;i < lSubSec.size();i++){
                        SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                        SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                        if(i == 0){
                           lSubTmp.add(subsystem);
                        }else{
                            SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                            if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                lSubTmp.add(subsystem);
                            }
                        }
                        if(subsystem.getSubId() == subActual){
                            lSecTmp.add(sector);
                        }
                        
                    }
                    sesion.setAttribute("residentialZone.SUB_ID", (Object)lSubTmp);
                    sesion.setAttribute("residentialZone.SEC_ID", (Object)lSecTmp);
                    formaAlta.setSubsistema(Long.toString(subActual));
                    formaAlta.setSector(Long.toString(secActual));
                }
                
                formaAlta.setClnDirFis(formaAlta.getClnDirFisAux());
                formaAlta.setIndexPos("1");
            }
            sRet="success";

        }
        if ("datosPredSubId".equals(forma.getAxn())) {
            if("-1".equals(formaAlta.getTipoInterior()))
                formaAlta.setNum("");
            /*if(!"".equals(formaAlta.getCuenta())){            
                List lTmp = 
                    findCuenta(ServiciosMngr.buildFilterForFindCuentaDirEntrega(forma));
                //if (lTmp.size() > 0) {
                if (lTmp != null) {
                    if (lTmp.size() == 1) { //encontro el registro solicitado
                        ServiciosVO doRow = (ServiciosVO)lTmp.get(0);
                        sesion.setAttribute("busquedaAccount", doRow);
                        request.setAttribute("busquedaAccount", doRow);
                    }
                } else { //la cuenta esta inactiva
                    sesion.setAttribute("busquedaAccount", null);
                    request.setAttribute("busquedaAccount", null);
                    formaAlta.setCuenta("");
                    sesion.setAttribute("busquedaAccountInactiva", 
                                        Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                    request.setAttribute("busquedaAccountInactiva", 
                                         Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                }
            }*/
            if ((formaAlta.getColonia() != null)) {
                List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(formaAlta.getColonia()));
                if(lSubSec.size() > 0){
                    SubsystemDO doOrder = new SubsystemDO();
                    doOrder.setSubId(0);
                    List lSubTmp = new ArrayList();
                    List lSecTmp = new ArrayList();
                    for(int i = 0;i < lSubSec.size();i++){
                        SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                        SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                        if(i == 0){
                           lSubTmp.add(subsystem);
                        }else{
                            SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                            if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                lSubTmp.add(subsystem);
                            }
                        }
                        if(subsystem.getSubId() == Long.parseLong(formaAlta.getSubsistema())){
                            lSecTmp.add(sector);
                        }
                        
                    }
                    sesion.setAttribute("residentialZone.SUB_ID", (Object)lSubTmp);
                    sesion.setAttribute("residentialZone.SEC_ID", (Object)lSecTmp);
                    formaAlta.setSector(Long.toString(((SectorsDO)lSecTmp.get(0)).getSecId()));
                }
                
                formaAlta.setClnDirFis(formaAlta.getClnDirFisAux());
                formaAlta.setIndexPos("1");
            }
            sRet="success";

        }
        if ("findClient".equals(forma.getAxn())) {
        if(!"".equals(((AltaContratoForm)forma).getNumcliente().trim())){
            List lTmp = findCln(ServiciosMngr.buildFilterForFindCln(forma));
            ((AltaContratoForm)form).setCbanonimo("0");
            ((AltaContratoForm)form).setAnonimo("false");
            if (lTmp.size() > 0) {
                ClientsDO doRow = (ClientsDO)lTmp.get(0);

                //request.setAttribute("busquedaCln", 
                //                     doRow); //doRow porque solo quiero regresar un dato
                sesion.setAttribute("busquedaCln", doRow);
            }
            else{
                sesion.setAttribute("busquedaCln",null);
                sesion.removeAttribute("busquedaCln");
            }
            forma.setAxn("");
            ////axn conceptosContrato
             if(sesion.getAttribute("busquedaCln")!=null)
             {
                 sesion.getAttribute("busquedaCln").toString();
                 List lTmp2 = new ArrayList();
                 try {
                     //FIXME buscar la tarifa seleccionada
                     if (formaAlta.getTarifa() == null || 
                         "null".equals(formaAlta.getTarifa()) || 
                         "".equals(formaAlta.getTarifa()))
                         formaAlta.setTarifa("0");
                     lTmp2 = 
                 ServiciosMngr.getConceptosServicios(formaAlta.getTarifa());
                     sesion.setAttribute("giro.GIRID", 
                                         (Object)ServiciosMngr.getGirosFromTarifa(formaAlta.getTarifa()));
                 } catch (SQLException e) {
                     throw new SCAException(e);
                 }
                 sesion.setAttribute("conceptos", (Object)lTmp2);
             }
             else
             {
                sesion.setAttribute("conceptos",null);
                sesion.removeAttribute("conceptos");
             }
            ////
            
            ///axn findContrato
             if(sesion.getAttribute("busquedaCln")!=null)
             {
                 sesion.getAttribute("busquedaCln").toString();
    
                 String direccionFiscal;
    
                 direccionFiscal = 
                         validaExistenciaDirFis(formaAlta.getNumcliente());
                 formaAlta.setClnDirFis(direccionFiscal);
                 if (direccionFiscal == null) {
                     direccionFiscal = 
                             getTipoCalle(formaAlta.getTipoCalle()) + "  " + 
                             formaAlta.getCalle() + "  " + formaAlta.getLote();
                     if (!"-1".equals(formaAlta.getTipoInterior())) {
                         direccionFiscal += 
                                 "  " + getNumInterior(formaAlta.getTipoInterior()) + 
                                 "  " + formaAlta.getNum();
                     }
                     direccionFiscal += 
                             "  " + "Colonia " + getNombreColonia(formaAlta.getColonia()) + 
                             "  " + "C.P. " + formaAlta.getCodigoPostal();
                     formaAlta.setClnDirFis(direccionFiscal);
                 }
             }
             else{
                 formaAlta.setClnDirFis(null);
             }
        }
            ///
            
            formaAlta.setIndexPos("0");
            sRet = "success";
        }
        if ("findAccDirEntrega".equals(forma.getAxn())) {
            ////para no perder la direccion fiscal
             if("1".equals(formaAlta.getCheckIrregular()))
                 formaAlta.setIrregular("1");
             else
                 formaAlta.setIrregular("0");
             if("-1".equals(formaAlta.getTipoInterior()))
                 formaAlta.setNum("");
            String subsistemaId = formaAlta.getSubsistema();
            String sectorId = formaAlta.getSector();
            if ((formaAlta.getColonia() != null)) {
                 String codigoPostal = CatResidentialZoneDAO.getCodigoPostal(formaAlta.getColonia());
                 formaAlta.setCodigoPostal(codigoPostal);
                 List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(formaAlta.getColonia()));
                 if(lSubSec.size() > 0){
                     SubsystemDO doOrder = new SubsystemDO();
                     doOrder.setSubId(0);
                     List lSubTmp = new ArrayList();
                     List lSecTmp = new ArrayList();
                     long subActual = Long.parseLong(subsistemaId);//((SubsystemDO)((List)lSubSec.get(0)).get(0)).getSubId();
                     long secActual = Long.parseLong(sectorId);//((SectorsDO)((List)lSubSec.get(0)).get(1)).getSecId();
                     for(int i = 0;i < lSubSec.size();i++){
                         SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                         SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                         if(i == 0){
                            lSubTmp.add(subsystem);
                         }else{
                             SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                             if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                 lSubTmp.add(subsystem);
                             }
                         }
                         if(subsystem.getSubId() == subActual){
                             lSecTmp.add(sector);
                         }
                         
                     }
                     sesion.setAttribute("residentialZone.SUB_ID", (Object)lSubTmp);
                     sesion.setAttribute("residentialZone.SEC_ID", (Object)lSecTmp);
                     formaAlta.setSubsistema(Long.toString(subActual));
                     formaAlta.setSector(Long.toString(secActual));
                 }
                 
                 formaAlta.setClnDirFis(formaAlta.getClnDirFisAux());
            }
            formaAlta.setClnDirFis(formaAlta.getClnDirFisAux());
            log.debug("direccion " + 
                      sesion.getAttribute("contrato.direccionentrega"));
            if (sesion.getAttribute("contrato.direccionentrega") != null && 
                !"".equals(sesion.getAttribute("contrato.direccionentrega"))) {
                formaAlta.setClnDirFis(sesion.getAttribute("contrato.direccionentrega").toString());
            } else {
                sesion.getAttribute("busquedaCln").toString();

                String direccionFiscal;

                direccionFiscal = 
                        validaExistenciaDirFis(formaAlta.getNumcliente());
                formaAlta.setClnDirFis(direccionFiscal);
                if (direccionFiscal == null) {
                    direccionFiscal = 
                            getTipoCalle(formaAlta.getTipoCalle()) + "  " + 
                            formaAlta.getCalle() + "  " + formaAlta.getLote();
                    if (!"-1".equals(formaAlta.getTipoInterior())) {
                        direccionFiscal += 
                                "  " + getNumInterior(formaAlta.getTipoInterior()) + 
                                "  " + formaAlta.getNum();
                    }
                    direccionFiscal += 
                            "  " + "Colonia " + getNombreColonia(formaAlta.getColonia()) + 
                            "  " + "C.P. " + formaAlta.getCodigoPostal();
                    formaAlta.setClnDirFis(direccionFiscal);
                }
            }
            ////termina para no perder la direccion fiscal
            
            /*if(!"".equals(formaAlta.getCuenta())){            
                List lTmp = 
                    findCuenta(ServiciosMngr.buildFilterForFindCuentaDirEntrega(forma));
                //if (lTmp.size() > 0) {
                if (lTmp != null) {
                    if (lTmp.size() == 1) { //encontro el registro solicitado
                        ServiciosVO doRow = (ServiciosVO)lTmp.get(0);
                        sesion.setAttribute("busquedaAccount", doRow);
                        request.setAttribute("busquedaAccount", doRow);
                    }
                } else { //la cuenta esta inactiva
                    sesion.setAttribute("busquedaAccount", null);
                    request.setAttribute("busquedaAccount", null);
                    formaAlta.setCuenta("");
                    sesion.setAttribute("busquedaAccountInactiva", 
                                        Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                    request.setAttribute("busquedaAccountInactiva", 
                                         Constants.CONTRATOS_CUENTA_ENTREGA_INACTIVA);
                }
            }*/
            forma.setAxn("");
            //sRet = "dirPred";
            formaAlta.setIndexPos("0");
            sRet="success";
        }
        if ("guardaForma".equals(forma.getAxn())) {
            formaAlta.setClnDirFis(formaAlta.getClnDirFisAux());
            sesion.setAttribute("contrato.direccionentrega", formaAlta.getClnDirFis());
            forma.setAxn("");
            sRet = "success";
        }
        if ("inserReq".equals(forma.getAxn())) {
            Connection con = null;
            try {
                con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD,
                                                             Constants.DATASOURCE_NAME, Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                int reqAnonimo = -1;
                List lTmp = new ArrayList();
                lreqId = RequestDAO.getReqID();
                dNow = new Timestamp(System.currentTimeMillis());
                reqAnonimo = insertReq(buildRowForInsertReq(forma, lreqId, request,dNow), con, lTmp, user.getUserId(), dNow);
                ClientsDAO.update(buildRowForUpdateCln(forma,request,dNow), buildFilterForUpdateCln(forma), con);
                insertCon(buildRowsForConcepts(forma), lreqId, con, request,dNow);
                con.commit();
                formaAlta.setReqId(lTmp.get(1).toString());
                if (reqAnonimo > 
                    0) //si no es anonimo, no insertamos folio
                    request.setAttribute("Folio", 
                                         " No. Solicitud: " + lTmp.get(1));
                else
                    request.setAttribute("Folio", 
                                         "No. Folio: " + lTmp.get(0) + 
                                         " No. Solicitud: " + lTmp.get(1));
            } catch (SQLException e) {
               // AltaContratoForm acForm = (AltaContratoForm)forma;
                log.error("ERRROR " + e.getMessage());
                aes.add("servicioscontrato.error", 
                        new ActionMessage("servicioscontrato.error"));
                saveErrors(request, aes);
                request.setAttribute("servicioscontrato.error", "OK");
                try {
                    con.rollback();
                } catch (SQLException f) {
                    //log.error(f.getMessage());
                     log.error("ERRROR ");
                     aes.add("servicioscontrato.error", 
                             new ActionMessage("servicioscontrato.error"));
                     saveErrors(request, aes);
                     request.setAttribute("servicioscontrato.error", "OK");
                     sRet = "success";
                }
                //if (acForm.getSttId() == null) {
                //    forma.setAxn("");
                //    sRet = "success";
                //} //else
                  //  throw new SCAException(e);
            }
            finally {
                    try {
                        if (con != null)
                            con.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    }
            }
            //forma.setAxn("conceptos");
            ///
             
             forma.setAxn("");
             AltaContratoForm resetForm = (AltaContratoForm)form;
             resetForm.resetform(mapping, request);
             limpiarPantalla4e(forma);
             formaAlta.setIndexPos("0");
             sesion.setAttribute("conceptos",null);
             sesion.removeAttribute("conceptos");
             sesion.setAttribute("busquedaCln",null);
             sesion.removeAttribute("busquedaCln");
            ///
            formaAlta.setIndexPos("0");
            //sRet = "concepCon";
            sRet = "success";
            
        }
        if ("conceptos".equals(forma.getAxn())) {
            /*insertCon(buildRowsForConcepts(forma), lreqId, null, request,dNow);
            forma.setAxn("");
            AltaContratoForm resetForm = (AltaContratoForm)form;
            resetForm.resetform(mapping, request);
            limpiarPantalla4e(forma);
            formaAlta.setIndexPos("0");
            sesion.setAttribute("conceptos",null);
            sesion.removeAttribute("conceptos");
            sesion.setAttribute("busquedaCln",null);
            sesion.removeAttribute("busquedaCln");
            sRet = "success";*/
        }
        if ("self.insert".equals(forma.getAxn())) {
            //forma.reset(mapping, request);
            limpiarPantalla4e(forma);
            request.setAttribute("clientes.popup", 
                                 "0"); //0 para cuando se vaya a insertar
                                 
              request.setAttribute("clientes.popup","0"); //0 para cuando se vaya a insertar
              List lTmp = (List)sesion.getAttribute("catcoloniasEdit");
              ComboBean cmBean = (ComboBean)lTmp.get(0);
              String sColonia = cmBean.getKey();
              AltaContratoForm clnForm = (AltaContratoForm)forma; 
              
              String codigoPostal = ClientsDAO.getCodigoPostal(sColonia);
              clnForm.setClnCPFis4e(codigoPostal);
              
              clnForm.setClnCiudadFis4e(ServiciosDAO.getCity());
              clnForm.setClnEstadoFis4e(ServiciosDAO.getState());
              sRet = "altaCliente";
        }
        if ("insertCliente".equals(forma.getAxn())) {
            request.setAttribute("clientes.popup", 
                                 "0"); //0 para cuando se vaya a insertar
            ClientsDO doRow = (ClientsDO)buildRowForInsert(forma, request);
            ClientsVO doFilter = new ClientsVO();
            doFilter.setClnId(doRow.getClnId());
            ((AltaContratoForm)form).setNumcliente(Long.toString(doRow.getClnId()));
            int iRet = insert(doRow, null);
            if (iRet == 1) {
                List lTmp = findCln(doFilter);
                ((AltaContratoForm)form).setCbanonimo("0");
                ((AltaContratoForm)form).setAnonimo("false");
                if (lTmp.size() > 0) {
                    ClientsDO doRow2 = (ClientsDO)lTmp.get(0);
                    ((AltaContratoForm)form).setClnDirFis(doRow2.getClnDirFis());
                    //request.setAttribute("busquedaCln", 
                    //                     doRow2); //doRow porque solo quiero regresar un dato
                    sesion.setAttribute("busquedaCln", doRow2);
                }
                forma.setAxn("");
                sRet = "success";
                request.setAttribute("clientes.cientealta", 
                                     Constants.CLIENTE_ALTA + 
                                     doRow.getClnId());
                /*List regs = find(doFilter, null);
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);*/
            } else {
                //pager.setPager(null);
                //pager.setPageSize(1);
                aes.add("clientes.clienteserror", 
                        new ActionMessage("clientes.clienteserror"));
                saveErrors(request, aes);
                request.setAttribute("clientes.clienteserror", "OK");
            }
            formaAlta.setIndexPos("0");
        }
        if ("findCP".equals(forma.getAxn())) {
            AltaContratoForm clnForm = (AltaContratoForm)forma;
            //declarar split
            //
            if("self.insert".equals(clnForm.getAuxAction()))
                request.setAttribute("clientes.popup", "0");
            else
                request.setAttribute("clientes.popup", "1");
            try {
                if ((clnForm.getClnColoniaFis4e() != null)) {
                    String codigoPostal = ClientsDAO.getCodigoPostal(clnForm.getClnColoniaFis4e());
                    clnForm.setClnCPFis4e(codigoPostal);
                    
                }
                
            }catch (SCAException e) {
             throw new SCAException(e);}
            sRet = "altaCliente";
        }
        
        
        return sRet;
    }
    
    private void limpiarPantalla4e(FormBase form) {
        AltaContratoForm forma = (AltaContratoForm)form;
        forma.setClnApMat4e(null);
        forma.setCheckclnFactibilidad4e("0");
        forma.setClnApPat4e(null);
        forma.setClnCURP4e(null);
        forma.setClnDirFis4e(null);
        forma.setClnEMail4e(null);
        forma.setClnFactibilidad4e(null);
        forma.setClnId4e(null);
        forma.setClnName4e(null);
        forma.setClnRFC4e(null);
        forma.setClnTel24e(null);
        forma.setClnTel4e(null);
        forma.setClnTelcel4e(null);
        forma.setClnType4e(null);
           
        forma.setClnCalleFis4e(null);
        forma.setClnNumExtFis4e(null);
        forma.setClnNumIntFis4e(null);
        forma.setClnColoniaFis4e(null);
        forma.setClnCiudadFis4e(null);
        forma.setClnCPFis4e(null);
        forma.setClnEstadoFis4e(null);   
        forma.setClnUsoCfdi("-1");
    }

    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        return doRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected int deleteMany(List doList, Connection conGlobal) {
        return 0;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) {
        return Collections.EMPTY_LIST;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    /**Métodos para insertar un cliente anonimo
     * 
     * @param doRow Contiene los datos que se insertaran en Clientes
     * @param conGlobal Conexión a la base
     * @return
     * @throws com.tecmty.SCAException
     * @autor Selene Olvera
     */
    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ClientsDAO.insert((ClientsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        /*AltaContratoForm forma = (AltaContratoForm)form;
        ClientsDO doRow = new ClientsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        doRow.setClnStatus(Constants.ACTIV);
        doRow.setClnType(Constants.FISICA);
        doRow.setClnId(Long.parseLong(forma.getNumcliente()));
        doRow.setClnName(Constants.ANONIMO + doRow.getClnId());
        doRow.setCreatedUser(us.getUserId());
        doRow.setCreatedDateTime(dNow);
        doRow.setLastUpdateUser(us.getUserId());
        doRow.setLastUpdateDateTime(dNow);
        return doRow;*/
    AltaContratoForm forma = (AltaContratoForm)form;
    ClientsDO doRow = new ClientsDO();
    Date dNow = new Timestamp(System.currentTimeMillis());
    UserSession user = getUser(request);
    String sTmp = null;
    String sCalle=null;
    String sNumInt="";
    doRow.setClnStatus(Constants.ACTIV);
    doRow.setCreatedDateTime(dNow);
    doRow.setCreatedUser(user.getUserId());
    doRow.setLastUpdateDateTime(dNow);
    doRow.setLastUpdateUser(user.getUserId());

        

    try {
        doRow.setClnId(ClientsDAO.getClientesID());
        /*if ((sTmp = forma.getClnId4e()) != null && sTmp.length() != 0)
                    doRow.setClnId(Long.parseLong(sTmp));*/
        if ((sTmp = forma.getClnName4e()) != null && sTmp.length() != 0)
            doRow.setClnName(sTmp);
        if ((sTmp = forma.getClnApPat4e()) != null && sTmp.length() != 0)
            doRow.setClnApPat(sTmp);
        if ((sTmp = forma.getClnApMat4e()) != null && sTmp.length() != 0)
            doRow.setClnApMat(sTmp);
        if ((sTmp = forma.getClnDirFis4e()) != null && sTmp.length() != 0)
            doRow.setClnDirFis(sTmp);
        if ((sTmp = forma.getClnRFC4e()) != null && sTmp.length() != 0)
            doRow.setClnRFC(sTmp);
        if ((sTmp = forma.getClnCURP4e()) != null && sTmp.length() != 0)
            doRow.setClnCURP(sTmp);
        if ((sTmp = forma.getClnTel4e()) != null && sTmp.length() != 0)
            doRow.setClnTel(sTmp);
        if ((sTmp = forma.getClnTel24e()) != null && sTmp.length() != 0)
            doRow.setClnTel2(sTmp);
        if ((sTmp = forma.getClnTelcel4e()) != null && sTmp.length() != 0)
            doRow.setClnTelcel(sTmp);
        if ((sTmp = forma.getClnEMail4e()) != null && sTmp.length() != 0)
            doRow.setClnEMail(sTmp);
        if ((sTmp = forma.getClnType4e()) != null && sTmp.length() != 0)
            doRow.setClnType(sTmp);
        doRow.setClnFeasibility(Long.parseLong(forma.getClnFactibilidad4e()));

         if ((sTmp = forma.getClnNumExtFis4e()) != null && sTmp.length() != 0)
             doRow.setClnFiscStreetNum(sTmp);
         if ((sTmp = forma.getClnNumIntFis4e()) != null && sTmp.length() != 0)
             doRow.setClnFiscIntNum(sTmp);
         if ((sTmp = forma.getClnColoniaFis4e()) != null && sTmp.length() != 0&& 
             !sTmp.equals("-1"))
             doRow.setClnFiscResidZone(sTmp.split("_")[1]);
         if ((sTmp = forma.getClnUsoCfdi()) != null && sTmp.length() != 0)
             doRow.setClnCfdiUse(sTmp);
         if ((sTmp = forma.getClnCiudadFis4e()) != null && sTmp.length() != 0)
             doRow.setClnFiscCity(sTmp);  
         if ((sTmp = forma.getClnCPFis4e()) != null && sTmp.length() != 0)
             doRow.setClnFiscZipCode(sTmp); 
         if ((sTmp = forma.getClnEstadoFis4e()) != null && sTmp.length() != 0)
             doRow.setClnFiscState(sTmp);  
         if ((sTmp = forma.getClnTipoClnFis4e()) != null && sTmp.length() != 0&& 
             !sTmp.equals("-1")){
             sCalle=sTmp;
             if(sCalle.equals("BOULEVARD"))
                 sCalle="BLVD.";
             if(sCalle.equals("AVENIDA"))
                 sCalle="AV.";
         }
         if ((sTmp = forma.getClnCalleFis4e()) != null && sTmp.length() != 0)
             if(!sCalle.equals("CALLE")&& !sCalle.equals("SIN CLASIFICACION")){
             doRow.setClnFiscStreet(sCalle+" "+forma.getClnCalleFis4e());
             }else{
                 doRow.setClnFiscStreet(forma.getClnCalleFis4e());
             }
         if(doRow.getClnFiscIntNum() != null) {
             sNumInt =" int "+doRow.getClnFiscIntNum();
         }
         //doRow.setClnFeasibility(Long.parseLong(forma.getClnFactibilidad4e()));
          doRow.setClnDirFis(doRow.getClnFiscStreet()+" No. "+doRow.getClnFiscStreetNum()+sNumInt+" Col. "+doRow.getClnFiscResidZone()+","+doRow.getClnFiscCity()+" "+doRow.getClnFiscState());
         if ((sTmp = forma.getFechaBday()) != null && sTmp.length() != 0) {
            try {
                doRow.setClnBday(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
         }

     } catch (SQLException e) {
         log.error(e.getMessage());
     }
     return doRow;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        return null;
    }

    /** Método para encontrar la cuenta del cliente
     * @autor Selene Olvera
     */
    protected List findCuenta(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getDireccionCuentaVO((ServiciosVO)doFilter, "acc_id");
            if (lTmp.size() == 
                0) //estas lineas se agregaron, la cuenta esta nactiva
                return null; //estas lineas se agregaron
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lTmp.size() == 1) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
            }
        }
        return lRet;
    }

    protected List findCliente(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getClientesVO((ServiciosVO)doFilter, "CLN_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForFindCuenta(FormBase form) throws SCAException {
        ServiciosForm forma = (ServiciosForm)form;
        AccountsDO doRow = new AccountsDO();
        String sTmp = null;

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));

        return doRow;
    }

    protected DataObject buildFilterForFindCliente(FormBase form) throws SCAException {
        ServiciosForm forma = (ServiciosForm)form;
        ClientsDO doRow = new ClientsDO();
        String sTmp = null;

        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));

        return doRow;
    }

    /**Método que me genera la información de los de combos 
     * de una alta de contrato
     * @param sesion
     * @param request
     * @param form
     * @autor: Selene Olvera
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
        
                List lSubTmp = new ArrayList();
                SubsystemDO doSubTmp = new SubsystemDO();
                doSubTmp.setSubId(-1);
                doSubTmp.setSubName("");
                lSubTmp.add(0, doSubTmp);
                sesion.setAttribute("residentialZone.SUB_ID", (Object)lSubTmp);
           
                List lSecTmp = new ArrayList();
                SectorsDO doSecTmp = new SectorsDO();
                doSecTmp.setSecId(-1);
                doSecTmp.setSecName("");
                lSecTmp.add(0, doSecTmp);
                sesion.setAttribute("residentialZone.SEC_ID", (Object)lSecTmp);
            
            if (sesion.getAttribute("tipocalle.STT") == null) {
                CatTipoCalleDO doOrder = new CatTipoCalleDO();
                doOrder.setSttDescription("");

                List lTmp = 
                    CatTipoCalleDAO.select((CatTipoCalleDO)null, doOrder, 
                                           null);
                CatTipoCalleDO dotmp = new CatTipoCalleDO();
                dotmp.setSttId(-1);
                dotmp.setSttDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tipocalle.STT", (Object)lTmp);

            }
            if (sesion.getAttribute("tipointerior.CIT") == null) {
                CatTipoDeInteriorDO doOrder = new CatTipoDeInteriorDO();
                doOrder.setCitName("");
                List lTmp = 
                    CatTipoDeInteriorDAO.select((CatTipoDeInteriorDO)null, 
                                                doOrder, null);
                CatTipoDeInteriorDO dotmp = new CatTipoDeInteriorDO();
                dotmp.setCitId(-1);
                dotmp.setCitName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tipointerior.CIT", (Object)lTmp);
            }
            if (sesion.getAttribute("CatUsoCfdi") == null) {                  
                sesion.setAttribute("CatUsoCfdi", 
                                    (Object)ClientsDAO.getCveCfdiUseBusq());
            }
            if (sesion.getAttribute("catcolonias") == null) {
                CatResidentialZoneDO doOrder = new CatResidentialZoneDO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneDO)null, 
                                                 doOrder, null);
                CatResidentialZoneDO dotmp = new CatResidentialZoneDO();
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("catcolonias", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifa.TARID") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteId(0);
                List lTmp = 
                    CatTarifasDAO.select((CatTarifasDO)null, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifa.TARID", (Object)lTmp);
            }
            if (sesion.getAttribute("giro.GIRID") == null) {
                CatGirosDO doOrder = new CatGirosDO();
                doOrder.setRteId(0);
                doOrder.setIndDescription("");
                List lTmp = 
                    CatGirosDAO.select((CatGirosDO)null, doOrder, null);
                CatGirosDO dotmp = new CatGirosDO();
                dotmp.setIndId(-1);
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("giro.GIRID", (Object)lTmp);
            }
            if (sesion.getAttribute("altacontrato.orientacion") == null)
                sesion.setAttribute("altacontrato.orientacion", 
                                    (Object)Constants.getOrientacion());
            if (sesion.getAttribute("clientes.tipoClienteEdit") == null)
                sesion.setAttribute("clientes.tipoClienteEdit", 
                                    (Object)Constants.getEstadosFM());
                                    
            if (sesion.getAttribute("tipocalle.STTEdit") == null) {
                List lTmp = CatTipoDeInteriorDAO.getStreets();
                sesion.setAttribute("tipocalle.STTEdit", (Object)lTmp);
            }
            
            if (sesion.getAttribute("catcoloniasEdit") == null) {
                sesion.setAttribute("catcoloniasEdit", 
                                    (Object)ClientsDAO.getColoniaId());
            }
            if (sesion.getAttribute("CatUsoCfdiEdit") == null) {
                sesion.setAttribute("CatUsoCfdiEdit", 
                                    (Object)ClientsDAO.getCveCfdiUse());
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    /**Método para generar la consulta del numero de cliente en Alta de contrato
     * @param doFilter
     * @return
     * @throws com.tecmty.SCAException
     * @autor: Selene Olvera
     */
    protected List findCln(DataObject doFilter) throws SCAException {

        List lTmp = new ArrayList();
        try {
            lTmp = ServiciosMngr.getClientesVO((ClientsDO)doFilter, "cln_id");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lTmp;
    }

    /**Método para generar la consulta de la colonia en Alta de contrato
     * @param doFilter
     * @return
     * @throws com.tecmty.SCAException
     * @autor Selene Olvera
     */
    protected CatResidentialZoneVO findSubxSec(DataObject doFilter) throws SCAException {
        CatResidentialZoneVO lTmp = new CatResidentialZoneVO();
        try {
            lTmp = ServiciosMngr.getSubxSec((CatResidentialZoneVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lTmp;
    }

    /**Metodo que se encarga de insertar en solicitudes y en folios.
     * 
     * @param conGlobal     Conexion de la base de datos
     * @autor               Selene Olvera
     */
    protected int insertReq(DataObject doRow, Connection conGlobal, List lTmp, String userId, Date dNow) throws SCAException,SQLException {

        int iRet = 0;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                con.setAutoCommit(false);
            }
            FoliosDO doTmp = new FoliosDO();
            RequestDO feaTmp = ServiciosMngr.getRequestRows((RequestDO)doRow);
            if (feaTmp != null) {
                if (feaTmp.getReqAnonymous() == 
                    0) { //si no es anonimo, insertamos el folio
                    doTmp = 
                            ServiciosMngr.buildRowForInsertFolio((RequestDO)doRow);
                    doTmp.setCreatedDateTime(dNow);
                    doTmp.setCreatedUser(userId);
                    FoliosDAO.insert(doTmp, con);
                }
                iRet = RequestDAO.insert(feaTmp, con);

            }
            //con.commit();
            iRet = (int)feaTmp.getReqAnonymous();
            lTmp.add(new Long(doTmp.getFolId()));
            lTmp.add(new Long(feaTmp.getReqId()));

            
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        } 
        return iRet;
    }

    /** Armamos el buildRowForInsert para guardad en solicitudes 
     * @param form          Forma de la que recibimos los datos  
     * @param lreqId        Id de la solicitud a crear
     * @autor               Selene Olvera
     */
    protected DataObject buildRowForInsertReq(FormBase form, long lreqId, 
                                              HttpServletRequest request,Date dNow) throws SCAException {

        AltaContratoForm forma = (AltaContratoForm)form;

        RequestDO doRow = new RequestDO();
        FoliosDO fRow = new FoliosDO();
        UserSession user = getUser(request);
        String sTmp = null;
        dNow = new Timestamp(System.currentTimeMillis());

        doRow.setClnId(Long.parseLong(forma.getNumcliente()));
        fRow.setClnId(Long.parseLong(forma.getNumcliente()));

        doRow.setCreatedDateTime(dNow);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setReqStatus(RequestDAO.POR_ASIGNAR_LOCALIZACION);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setReqCity(forma.getCiudad());
        doRow.setReqType(String.valueOf(Constants.REQ_TYPE_CONTRATO));

        if ((sTmp = forma.getNumcliente()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLote()) != null && sTmp.length() != 0)
            doRow.setReqStreetNum(Long.parseLong(sTmp));

        //if ((sTmp = forma.getAnonimo()) != null && sTmp.length() != 0 && "true".equals(sTmp))//CONTRATO CARGADO CUENTA
            doRow.setReqAnonymous(1);
        if ((sTmp = forma.getTipoCalle()) != null && sTmp.length() != 0)
            doRow.setSttId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCalle()) != null && sTmp.length() != 0)
            doRow.setReqStreet((sTmp));
        if ((sTmp = forma.getTipoInterior()) != null && sTmp.length() != 0)
            doRow.setCitId(Long.parseLong(sTmp));
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));

        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0)
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0)
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getIrregular()) != null && sTmp.length() != 0)
            doRow.setReqIrregular(Long.parseLong(sTmp));

        //if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
        //    doRow.setReqAccDelivery(Long.parseLong(sTmp));
        if ((sTmp = forma.getNum()) != null && sTmp.length() != 0)
            doRow.setReqIntNum(sTmp);
        if ((sTmp = forma.getCodigoPostal()) != null && sTmp.length() != 0)
            doRow.setReqZipCode(sTmp);
        if ((sTmp = forma.getOrientacion()) != null && sTmp.length() != 0)
            doRow.setReqOrient(sTmp);
        if ((sTmp = forma.getGiro()) != null && sTmp.length() != 0)
            doRow.setIndId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTarifa()) != null && sTmp.length() != 0)
            doRow.setRteId(Long.parseLong(sTmp));

        if ((sTmp = forma.getColindanciaNorte()) != null && sTmp.length() != 0)
            doRow.setReqNorthBorder(sTmp);
        if ((sTmp = forma.getColindanciaSur()) != null && sTmp.length() != 0)
            doRow.setReqSouthBorder(sTmp);
        if ((sTmp = forma.getColindanciaOeste()) != null && sTmp.length() != 0)
            doRow.setReqWestBorder(sTmp);
        if ((sTmp = forma.getColindanciaEste()) != null && sTmp.length() != 0)
            doRow.setReqEastBorder(sTmp);
        if ((sTmp = forma.getOrientacion()) != null && sTmp.length() != 0)
            doRow.setReqOrient(sTmp);
        if ((sTmp = forma.getLote()) != null && sTmp.length() != 0)
            doRow.setReqStreetNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getClaveCatastral()) != null && sTmp.length() != 0)
            doRow.setReqCatNum(sTmp);
        try {
            doRow.setReqId(lreqId);
            if (doRow.getReqAnonymous() == 
                0) { //si no es anonimo, insertamos el folio
                fRow.setFolId(FoliosDAO.getFolioID());
                doRow.setFolId(fRow.getFolId());
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRow;
    }

    /**
     * @param forma Forma de la que nos envia los conceptos a agregar a la solicitud
     * @throws com.tecmty.SCAException
     * @autor Selene Olvera
     */
    private List buildRowsForConcepts(FormBase forma) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = forma.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatConceptsDO doFilter = new CatConceptsDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }
    
    /**
     * @param doList    Lista que contiene los datos para la solicitud
     * @param lreqId    Id de la solicitud a generar
     * @param con       Conexión a la base de datos
     * @param request   Respuesta 
     * @autor           Selene Olvera
     */
    private int insertCon(List doList, long lreqId, Connection con, 
                          HttpServletRequest request,Date dNow)throws SQLException {

        int iRet = 0;
        UserSession user = getUser(request);

        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                ReqxConceptDO doRow = new ReqxConceptDO();
                CatConceptsDO doTmp = (CatConceptsDO)it.next();
                doRow.setConId(doTmp.getConId());
                doRow.setCreatedDateTime(dNow);
                doRow.setLastUpdateDateTime(dNow);
                doRow.setCreatedUser(user.getUserId());
                doRow.setLastUpdateUser(user.getUserId());
                doRow.setReqId(lreqId);
                iRet = ReqxConceptDAO.insert(doRow, con);
            }
        } catch (Exception e) {
           throw new SQLException (e.getMessage());
        }
        return iRet;
    }

    /**Método para armar el row a actualizar en la base de datos.
     * 
     * @param form  Forma del que toma los datos
     * @autor       Selene Olvera
     */
    public static ClientsDO buildRowForUpdateCln(FormBase form,HttpServletRequest request,Date dNow) {
        AltaContratoForm forma = (AltaContratoForm)form;
        ClientsDO doRow = new ClientsDO();
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        String sTmp = null;
        log.debug("clienteDir "+forma.getClnDirFis());
        if ((sTmp = forma.getClnDirFis()) != null && sTmp.length() != 0)
            doRow.setClnDirFis(sTmp);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setLastUpdateUser(us.getUserId());
        return doRow;
    }

    /** Filtro para actualizar la dirección fiscal del cliente.
     * 
     * @param form  Forma del que toma los datos
     * @return
     * @autor       Selene Olvera
     */
    public static ClientsDO buildFilterForUpdateCln(FormBase form) {
        ClientsDO doRow = new ClientsDO();
        AltaContratoForm forma = (AltaContratoForm)form;
        log.debug("clientenum "+forma.getNumcliente());
        doRow.setClnId(Long.parseLong(forma.getNumcliente()));
        return doRow;
    }


    private static String getTipoCalle(String lsttId) throws SCAException{

        List lstt = null;
        try {
            List lParams = new ArrayList();
            long lTmp = Long.parseLong(lsttId);
            lParams.add(new Long(lTmp));
            lstt = 
CatTipoCalleDAO.select("SELECT STT_DESCRIPTION FROM CAT_STREET_TYPES WHERE STT_ID = ?", 
                       lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lstt.size() != 0) {

            HashMap hmRow = (HashMap)lstt.get(0);
            return (String)(hmRow).get("STT_DESCRIPTION");
        } else
            return null;
    }

    /** Metodo para regresar el nombre de la colonia
     * @params rznId = Identificador de la colonia*/
    private static String getNombreColonia(String rznId) throws SCAException{

        List lnomcol = null;
        try {
            List lParams = new ArrayList();
            long lTmp = Long.parseLong(rznId);
            lParams.add(new Long(lTmp));
            lnomcol = 
                    CatResidentialZoneDAO.select("select rzn_name from CAT_RESIDENTIAL_ZONE where rzn_id=?", 
                                                 lParams, null, 
                                                 new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lnomcol.size() != 0) {

            HashMap hmRow = (HashMap)lnomcol.get(0);
            return (String)(hmRow).get("RZN_NAME");
        } else
            return null;
    }

    private static String getNumInterior(String lctipoInterior) throws SCAException{

        List lcit = null;
        try {
            List lParams = new ArrayList();
            long lTmp = Long.parseLong(lctipoInterior);
            lParams.add(new Long(lTmp));
            lcit = 
CatTipoCalleDAO.select("SELECT CIT_NAME FROM CAT_INTERIOR_TYPES WHERE CIT_ID=?", 
                       lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lcit.size() != 0) {

            HashMap hmRow = (HashMap)lcit.get(0);
            return (String)(hmRow).get("CIT_NAME");
        } else
            return null;
    }

    /**Valida que el id de la cliente tenga direccion fiscal 
     * @param */
    private static final

    String SQL_DIRECCIONFISCAL = 
        " SELECT  CLN_FISCAL_ADDR FROM CLIENTS WHERE CLN_ID=?";

    private static String validaExistenciaDirFis(String clnId) throws SCAException {

        List listTmp = null;
        try {
            List lParams = new ArrayList();
            long lTmp = Long.parseLong(clnId);
            lParams.add(new Long(lTmp));
            listTmp = 
                    DataAccessObject.select(SQL_DIRECCIONFISCAL, lParams, null, 
                                            new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (listTmp.size() != 0) {

            HashMap hmRow = (HashMap)listTmp.get(0);
            return (String)(hmRow).get("CLN_FISCAL_ADDR");
        } else
            return null;
    }
}
