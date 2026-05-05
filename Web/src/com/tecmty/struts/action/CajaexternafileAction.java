package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.CatPaymentStoresDO;
import com.tecmty.db.bean.FileValidationDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.CatPaymentStoresDAO;
import com.tecmty.db.dao.FileValidationDAO;
import com.tecmty.db.dao.Payments2DAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.db.dao.CatPayTypeDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.CajaExternaMngr;
import com.tecmty.mngr.MovementsMngr;
import com.tecmty.mngr.RezagoMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.CajaExternaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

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


public class CajaexternafileAction extends ActionBase {
    private static Log log = LogFactory.getLog(CajaexternaAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
        ActionErrors aes = getErrors(request);
        String sRet = "success"; // String que regresamos en esta función
        String bandera = ""; // Variable para almacenar formato de arhivo plano
        List regs = null; // Lista que llenamos con registros segun sea el caso
        UsersVO voUser = new UsersVO(); // creamos voUser
        UserSession user = getUser(request); // creamos UserSession
        voUser.setUserId(user.getUserId()); // poners UserId en voUser
        Date dNow = new Timestamp(System.currentTimeMillis());
        if (pager != null)
            pager.setPager(null);
        FormBase forma = 
            (FormBase)form; // Casteamos la forma que recibimos a FormBase
        CajaExternaForm cajaexterna = 
            (CajaExternaForm)forma; // Casteamos forma a CajaExternaForm
        String pathRead = ""; // Para almacenar path de archivos a procesar
        String pathReaded = ""; // Para almacenar path de archivos procesados
        String fileName = 
            ""; // Para almacenar el nombre del archivo a procesar
        HashMap map;
        HttpSession sesion = 
            request.getSession(); //Obtenemos sesion del request
        long validaIp = 
            ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        sesion.setAttribute("JavaFace", 
                            "GridArchivo"); // JavaFace indica que armar en página dinamica
        try {
            voUser = (UsersVO)PaysDAO.getUserCashier((UsersVO)voUser);
            if (voUser != null) {
                voUser.setHcdskDate(dNow);
                PayLocalizationsDO doPAYLOC = 
                    (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), 
                                                                             validaIp);
                voUser.setPaylocId(doPAYLOC.getPaylocId());
            } else {
                aes.add("mensajeDeError", new ActionMessage("login.noCaja"));
                saveErrors(request, aes);
                forma.reset(mapping, request);
                sRet = "toIndex";
            }

        } catch (SCAException e) {
            throw new SCAException(e);
        }
        //**ACA OBTENEMOS EL PATH Y NOMBRE DEL ARCHIVO A PROCESAR DE LA TABLA DE PARAMETROS GENERALES**
        try {
            regs = Payments2DAO.getParameters();
            for (Iterator i = regs.iterator(); i.hasNext(); ) {
                map = (HashMap)i.next();
                if ("FILE_TO_READ_PATH".equals(map.get("NAME")))
                    pathRead = (String)map.get("VALUE");
                else
                    pathReaded = (String)map.get("VALUE");
            }
        } catch (SQLException e) {
            aes.add("mensajeDeError", new ActionMessage("cajaexterna.NoPath"));
            saveErrors(request, aes);
            log.error(e.getMessage());
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA ABRIR VERSION IMPRIMIBLE EN POPUP---------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("imprimeReporte.popup".equals(forma.getAxn())) {
            request.setAttribute("cajaexternafile.regimprimir", 
                                 sesion.getAttribute("cajaexternafile.regimprimir"));
            sRet = "printRow";
        }
        // EN ESTE AXN TOMAMOS EL ARCHIVO QUE EL USUARIO SELECCIONA, TRATAMOS DE PROCESARLO CON LOS DOS FORMATOS
        // VALIDOS, FORMATO OXXO Y FORMATO SORIANA, SI NO PASA NINGUNO ENTONCES AVISAMOS AL USUARIO QUE EL ARCHIVO
        // ES CORRUPTO, DE IGUAL MANERA SI ALGUNO DE LOS CODIGOS DE BARRAS DEL ARCHIVO NO ES VALIDO, SE LE AVISA
        //QUE ES CORRUPTO.
        if ("self.view".equals(forma.getAxn())) {
            int validaOxxo = 0;
            int validaHSBC = 0;
            int validaBanorte = 0;
            int validaScotiaBank = 0;
            int validaBancomer = 0;
            int validaBancomerDiaDia = 0;
            int verificaNext = 1;
            List lError = new ArrayList();
            fileName = cajaexterna.getArchivo();

            //Validacion OXXO
            try {
                validaOxxo = 
                        CajaExternaMngr.verificaArchivoOxxo(fileName, pathRead, 
                                                            lError); //Valido formato oxxo
                if (validaOxxo == 1) {
                    verificaNext = 0;
                    List lCuentasRepetidas = new ArrayList();
                    if (!CajaExternaMngr.validaNoRepetidosOxxo(fileName, 
                                                               pathRead, 
                                                               lCuentasRepetidas)) {
                        if (lCuentasRepetidas.size() > 0) {
                            //if(lCuentasRepetidas.get(0).toString()!=null || !"".equals(lCuentasRepetidas.get(0).toString())){
                            request.setAttribute("cuentaRepetida", 
                                                 "Se encontraron cuentas repetidas en el archivo, favor de verificar");
                            request.setAttribute("mensajeDeErrorCuenta", 
                                                 "Cuentas Repetidas:<br>" + 
                                                 lCuentasRepetidas.get(0).toString());
                            //}
                        }
                        //forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                    }
                    //SI ESTOY ACA ENTONCES CODIGO DE BARRAS CORRECTOS Y ARCHIVO CUMPLE FORMATO OXXO
                    bandera = 
                            "FORMATO_OXXO"; //Como es oxxo ponemos bandera para indicarlo
                    sesion.setAttribute("JavaFace", 
                                        "GridCuentas"); //Mostramos los elementos en jsp indicados
                    CajaExternaMngr.despliegaOxxo(pathRead, fileName, 
                                                  cajaexterna, request, pager, 
                                                  sesion); // Traemos información a mostrar al request                    
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("cajaexterna.acorrupto.error", 
                                            (String)lError.get(0)));
                    saveErrors(request, aes);
                    forma.setAxn("findArchivo"); // Entonces avisamos que el archivo es corrupto
                }
            } catch (Exception e) {
                log.debug("Error OXXO: " + e.getMessage());
                //if(lError.size()==0)
                //   lError.add(new String("NO"));
                //aes.add("mensajeDeError",new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                //saveErrors(request, aes);
                //forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
            }
            // INICIA VALIDACION FORMATO HSBC
            //Si el archivo no cumple formato Oxxo verificamos si cumple el formato HSBC
            aes = new ActionErrors();
            lError = new ArrayList();
            if (verificaNext == 1) {
                forma.setAxn("self.view");
                try {
                    validaHSBC = 
                            CajaExternaMngr.verificaFormatoHSBC(fileName, pathRead, 
                                                                lError); //Validamos si es Formato HSBC
                    if (validaHSBC == 1) {
                        verificaNext = 0;
                        List lCuentasRepetidas = new ArrayList();
                        List lFoliosRepetidos = new ArrayList();
                        if (!CajaExternaMngr.validaNoRepetidosHSBC(fileName, 
                                                                   pathRead, 
                                                                   lCuentasRepetidas, 
                                                                   lFoliosRepetidos)) {
                            if (lCuentasRepetidas.size() > 0 && 
                                lFoliosRepetidos.size() > 0) {
                                request.setAttribute("cuentaRepetida", 
                                                     "Se encontraron cuentas y/o folios repetidos en el archivo, favor de verificar");
                                request.setAttribute("mensajeDeErrorCuenta", 
                                                     "Cuentas Repetidas:<br>" + 
                                                     lCuentasRepetidas.get(0).toString());
                                request.setAttribute("mensajeDeErrorFolio", 
                                                     "Folios Repetidos:<br>" + 
                                                     lFoliosRepetidos.get(0).toString());
                                forma.setAxn("findArchivo");
                            } else {
                                if (lCuentasRepetidas.size() > 0) {
                                    request.setAttribute("cuentaRepetida", 
                                                         "Se encontraron cuentas repetidas en el archivo, favor de verificar");
                                    request.setAttribute("mensajeDeErrorCuenta", 
                                                         "Cuentas Repetidas:<br>" + 
                                                         lCuentasRepetidas.get(0).toString());
                                } else {
                                    if (lFoliosRepetidos.size() > 0) {
                                        request.setAttribute("cuentaRepetida", 
                                                             "Se encontraron folios repetidos en el archivo, favor de verificar");
                                        request.setAttribute("mensajeDeErrorFolio", 
                                                             "Folios Repetidos:<br>" + 
                                                             lFoliosRepetidos.get(0).toString());
                                        forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                                    }
                                }
                            }
                        }
                        if (lFoliosRepetidos.size() == 0) {
                            bandera = 
                                    "FORMATO_HSBC"; //Si es HSBC ponemos bandera para indicarlo
                            sesion.setAttribute("JavaFace", 
                                                "GridCuentas"); //Mostramos los elementos en jsp indicados
                            CajaExternaMngr.despliegaHSBC(pathRead, fileName, 
                                                          cajaexterna, request, 
                                                          pager, 
                                                          sesion); // Traemos información a mostrar al request
                        }
                        /*else{//hay folios repetidos
                            request.setAttribute("cuentaRepetida", "Se encontraron folios repetidos en el archivo, favor de verificar");
                            request.setAttribute("mensajeDeErrorFolio","Folios Repetidos:<br>"+lFoliosRepetidos.get(0).toString());
                            forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                        }*/
                    } else {
                        //aes.add("mensajeDeError", new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                        //saveErrors(request, aes);
                        //forma.setAxn("findArchivo"); // Entonces avisamos que el archivo es corrupto
                    }
                } catch (Exception e) {
                    log.debug("Error: " + e.getMessage());
                    //if(lError.size()==0)
                    //    lError.add(new String("NO"));
                    //aes.add("mensajeDeError",new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                    //saveErrors(request, aes);
                    //forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                }
            }
            // TERMINA VALIDACION FORMATO HSBC

            // INICIA VALIDACION FORMATO BANORTE
            aes = new ActionErrors();
            lError = new ArrayList();
            if (verificaNext == 1) {
                forma.setAxn("self.view");
                try {
                    validaBanorte = 
                            CajaExternaMngr.verificaFormatoBanorteFU(fileName, 
                                                                   pathRead, 
                                                                   lError); //Validamos si es Formato Banorte
                    if (validaBanorte == 1) {
                        //checar que pasa si vienen mas de un pago de una cuenta en el archivo
                        //unicamente validaremos duplicados de folios
                        verificaNext = 0;
                        List lCuentasRepetidas = new ArrayList();
                        List lFoliosRepetidos = new ArrayList();
                        if (!CajaExternaMngr.validaNoRepetidosBanorteFU(fileName, 
                                                                      pathRead, 
                                                                      lCuentasRepetidas, 
                                                                      lFoliosRepetidos)) {
                            if (lCuentasRepetidas.size() > 0 && 
                                lFoliosRepetidos.size() > 0) {
                                request.setAttribute("cuentaRepetida", 
                                                     "Se encontraron cuentas y/o folios repetidos en el archivo, favor de verificar");
                                request.setAttribute("mensajeDeErrorCuenta", 
                                                     "Cuentas Repetidas:<br>" + 
                                                     lCuentasRepetidas.get(0).toString());
                                request.setAttribute("mensajeDeErrorFolio", 
                                                     "Folios Repetidos:<br>" + 
                                                     lFoliosRepetidos.get(0).toString());
                                forma.setAxn("findArchivo");
                            } else {
                                if (lCuentasRepetidas.size() > 0) {
                                    request.setAttribute("cuentaRepetida", 
                                                         "Se encontraron cuentas repetidas en el archivo, favor de verificar");
                                    request.setAttribute("mensajeDeErrorCuenta", 
                                                         "Cuentas Repetidas:<br>" + 
                                                         lCuentasRepetidas.get(0).toString());
                                } else {
                                    if (lFoliosRepetidos.size() > 0) {
                                        request.setAttribute("cuentaRepetida", 
                                                             "Se encontraron folios repetidos en el archivo, favor de verificar");
                                        request.setAttribute("mensajeDeErrorFolio", 
                                                             "Folios Repetidos:<br>" + 
                                                             lFoliosRepetidos.get(0).toString());
                                        forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                                    }
                                }
                            }
                        }
                        if (lFoliosRepetidos.size() == 0) {
                            bandera = 
                                    "FORMATO_BANORTE"; //Si es Banorte ponemos bandera para indicarlo
                            sesion.setAttribute("JavaFace", 
                                                "GridCuentas"); //Mostramos los elementos en jsp indicados
                            CajaExternaMngr.despliegaBanorteFU(pathRead, 
                                                             fileName, 
                                                             cajaexterna, 
                                                             request, pager, 
                                                             sesion); // Traemos información a mostrar al request
                        }
                        /*else{//hay folios repetidos
                             request.setAttribute("cuentaRepetida", "Se encontraron folios repetidos en el archivo, favor de verificar");
                             request.setAttribute("mensajeDeErrorFolio","Folios Repetidos:<br>"+lFoliosRepetidos.get(0).toString());
                             forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                         }*/
                    } else {
                        //aes.add("mensajeDeError", new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                        //saveErrors(request, aes);
                        //forma.setAxn("findArchivo"); // Entonces avisamos que el archivo es corrupto
                    }
                } catch (Exception e) {
                    log.debug("Error: " + e.getMessage());
                    //if(lError.size()==0)
                    //    lError.add(new String("NO"));
                    //aes.add("mensajeDeError",new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                    //saveErrors(request, aes);
                    //forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                }
            }
            // TERMINA VALIDACION FORMATO BANORTE

            // EMPIEZA VALIDACION FORMATO SCOTIABANK
            aes = new ActionErrors();
            lError = new ArrayList();
            if (verificaNext == 1) {
                forma.setAxn("self.view");
                try {
                    validaScotiaBank = 
                            CajaExternaMngr.verificaFormatoScotiaBank(fileName, 
                                                                      pathRead, 
                                                                      lError); //Validamos si es Formato ScotiaBank
                    if (validaScotiaBank == 1) {
                        verificaNext = 0;
                        List lCuentasRepetidas = new ArrayList();
                        List lFoliosRepetidos = new ArrayList();
                        //unicamente validaremos que no existan duplicados de folios
                        if (!CajaExternaMngr.validaNoRepetidosScotiaBank(fileName, 
                                                                         pathRead, 
                                                                         lCuentasRepetidas, 
                                                                         lFoliosRepetidos)) {
                            if (lCuentasRepetidas.size() > 0 && 
                                lFoliosRepetidos.size() > 0) {
                                request.setAttribute("cuentaRepetida", 
                                                     "Se encontraron cuentas y/o folios repetidos en el archivo, favor de verificar");
                                request.setAttribute("mensajeDeErrorCuenta", 
                                                     "Cuentas Repetidas:<br>" + 
                                                     lCuentasRepetidas.get(0).toString());
                                request.setAttribute("mensajeDeErrorFolio", 
                                                     "Folios Repetidos:<br>" + 
                                                     lFoliosRepetidos.get(0).toString());
                                forma.setAxn("findArchivo");
                            } else {
                                if (lCuentasRepetidas.size() > 0) {
                                    request.setAttribute("cuentaRepetida", 
                                                         "Se encontraron cuentas repetidas en el archivo, favor de verificar");
                                    request.setAttribute("mensajeDeErrorCuenta", 
                                                         "Cuentas Repetidas:<br>" + 
                                                         lCuentasRepetidas.get(0).toString());
                                } else {
                                    if (lFoliosRepetidos.size() > 0) {
                                        request.setAttribute("cuentaRepetida", 
                                                             "Se encontraron folios repetidos en el archivo, favor de verificar");
                                        request.setAttribute("mensajeDeErrorFolio", 
                                                             "Folios Repetidos:<br>" + 
                                                             lFoliosRepetidos.get(0).toString());
                                        forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                                    }
                                }
                            }
                        }
                        if (lFoliosRepetidos.size() == 0) {
                            bandera = 
                                    "FORMATO_SCOTIABANK"; //Si es ScotiaBank ponemos bandera para indicarlo
                            sesion.setAttribute("JavaFace", 
                                                "GridCuentas"); //Mostramos los elementos en jsp indicados
                            CajaExternaMngr.despliegaScotiaBank(pathRead, 
                                                                fileName, 
                                                                cajaexterna, 
                                                                request, pager, 
                                                                sesion); // Traemos información a mostrar al request
                        }
                        /*else{//hay folios repetidos
                              request.setAttribute("cuentaRepetida", "Se encontraron folios repetidos en el archivo, favor de verificar");
                              request.setAttribute("mensajeDeErrorFolio","Folios Repetidos:<br>"+lFoliosRepetidos.get(0).toString());
                              forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                        }*/
                    } else {
                        //aes.add("mensajeDeError", new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                        //saveErrors(request, aes);
                        //forma.setAxn("findArchivo"); // Entonces avisamos que el archivo es corrupto
                    }
                } catch (Exception e) {
                    log.debug("Error: " + e.getMessage());
                    //if(lError.size()==0)
                    //   lError.add(new String("NO"));
                    //aes.add("mensajeDeError",new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                    //saveErrors(request, aes);
                    //forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                }
            }
            // TERMINA VALIDACION FORMATO SCOTIABANK

            // INICIA VALIDACION FORMATO BANCOMER
            aes = new ActionErrors();
            lError = new ArrayList();
            if (verificaNext == 1) {
                forma.setAxn("self.view");
                try {
                    validaBancomer = 
                            CajaExternaMngr.verificaFormatoBancomer(fileName, 
                                                                    pathRead, 
                                                                    lError); //Validamos si es Formato Bancomer
                    if (validaBancomer == 1) {
                        verificaNext = 0;
                        List lCuentasRepetidas = new ArrayList();
                        List lFoliosRepetidos = new ArrayList();
                        //unicamente validaremos repetidos de folios
                        if (!CajaExternaMngr.validaNoRepetidosBancomer(fileName, 
                                                                       pathRead, 
                                                                       lCuentasRepetidas, 
                                                                       lFoliosRepetidos)) {
                            if (lCuentasRepetidas.size() > 0 && 
                                lFoliosRepetidos.size() > 0) {
                                request.setAttribute("cuentaRepetida", 
                                                     "Se encontraron cuentas y/o folios repetidos en el archivo, favor de verificar");
                                request.setAttribute("mensajeDeErrorCuenta", 
                                                     "Cuentas Repetidas:<br>" + 
                                                     lCuentasRepetidas.get(0).toString());
                                request.setAttribute("mensajeDeErrorFolio", 
                                                     "Folios Repetidos:<br>" + 
                                                     lFoliosRepetidos.get(0).toString());
                                forma.setAxn("findArchivo");
                            } else {
                                if (lCuentasRepetidas.size() > 0) {
                                    request.setAttribute("cuentaRepetida", 
                                                         "Se encontraron cuentas repetidas en el archivo, favor de verificar");
                                    request.setAttribute("mensajeDeErrorCuenta", 
                                                         "Cuentas Repetidas:<br>" + 
                                                         lCuentasRepetidas.get(0).toString());
                                } else {
                                    if (lFoliosRepetidos.size() > 0) {
                                        request.setAttribute("cuentaRepetida", 
                                                             "Se encontraron folios repetidos en el archivo, favor de verificar");
                                        request.setAttribute("mensajeDeErrorFolio", 
                                                             "Folios Repetidos:<br>" + 
                                                             lFoliosRepetidos.get(0).toString());
                                        forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                                    }
                                }
                            }
                        }
                        if (lFoliosRepetidos.size() == 0) {
                            bandera = 
                                    "FORMATO_BANCOMER"; //Si es Bancomer ponemos bandera para indicarlo
                            sesion.setAttribute("JavaFace", 
                                                "GridCuentas"); //Mostramos los elementos en jsp indicados
                            CajaExternaMngr.despliegaBancomer(pathRead, 
                                                              fileName, 
                                                              cajaexterna, 
                                                              request, pager, 
                                                              sesion); // Traemos información a mostrar al request
                        }
                        /*else{//hay folios repetidos
                              request.setAttribute("cuentaRepetida", "Se encontraron folios repetidos en el archivo, favor de verificar");
                              request.setAttribute("mensajeDeErrorFolio","Folios Repetidos:<br>"+lFoliosRepetidos.get(0).toString());
                              forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                          }*/
                    } else {
                        aes.add("mensajeDeError", 
                                new ActionMessage("cajaexterna.acorrupto.error", 
                                                (String)lError.get(0)));
                        saveErrors(request, aes);
                        request.setAttribute("errorException", 
                                             "ERROR: " + lError.get(0));
                        forma.setAxn("findArchivo"); // Entonces avisamos que el archivo es corrupto
                    }
                } catch (Exception e) {
                    log.debug("Error: " + e.getMessage());
                    request.setAttribute("errorException", 
                                         "ERROR: " + e.getMessage());
                    //if(lError.size()==0)
                    //    lError.add(new String("NO"));
                    //aes.add("mensajeDeError",new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                    //saveErrors(request, aes);
                    forma.setAxn("findArchivo"); //Entonces el archivo esta corrupto
                }
            }
            // TERMINA VALIDACION FORMATO BANCOMER

            // INICIA VALIDACION FORMATO BANCOMER DIA A DIA
            aes = new ActionErrors();
            lError = new ArrayList();
            if (verificaNext == 1) {
                forma.setAxn("self.view");
                try {
                    //Validamos si es Formato Bancomer Dia a Dia
                    validaBancomerDiaDia = CajaExternaMngr.verificaFormatoBancomerDiaDia(fileName, pathRead, lError);
                    if (validaBancomerDiaDia == 1) {
                        verificaNext = 0;
                        List lCuentasRepetidas = new ArrayList();
                        List lFoliosRepetidos = new ArrayList();
                        //unicamente validaremos repetidos de folios
                        if (!CajaExternaMngr.validaNoRepetidosBancomerDiaDia(fileName, pathRead, lCuentasRepetidas, lFoliosRepetidos)) {
                            if (lCuentasRepetidas.size() > 0 && 
                                lFoliosRepetidos.size() > 0) {
                                request.setAttribute("cuentaRepetida", "Se encontraron cuentas y/o folios repetidos en el archivo, favor de verificar");
                                request.setAttribute("mensajeDeErrorCuenta", "Cuentas Repetidas:<br>" + lCuentasRepetidas.get(0).toString());
                                request.setAttribute("mensajeDeErrorFolio", "Folios Repetidos:<br>" + lFoliosRepetidos.get(0).toString());
                                forma.setAxn("findArchivo");
                            } else {
                                if (lCuentasRepetidas.size() > 0) {
                                    request.setAttribute("cuentaRepetida", "Se encontraron cuentas repetidas en el archivo, favor de verificar");
                                    request.setAttribute("mensajeDeErrorCuenta", "Cuentas Repetidas:<br>" + lCuentasRepetidas.get(0).toString());
                                } else {
                                    if (lFoliosRepetidos.size() > 0) {
                                        request.setAttribute("cuentaRepetida", "Se encontraron folios repetidos en el archivo, favor de verificar");
                                        request.setAttribute("mensajeDeErrorFolio", "Folios Repetidos:<br>" + lFoliosRepetidos.get(0).toString());
                                        //Entonces el archivo esta corrupto
                                        forma.setAxn("findArchivo");
                                    }
                                }
                            }
                        }
                        if (lFoliosRepetidos.size() == 0) {
                            //Si es Bancomer Dia a Dia ponemos bandera para indicarlo
                            bandera = "FORMATO_BANCOMER_DIA_DIA";
                            //Mostramos los elementos en jsp indicados
                            sesion.setAttribute("JavaFace", "GridCuentas");
                            // Traemos información a mostrar al request
                            CajaExternaMngr.despliegaBancomerDiaDia(pathRead, fileName, cajaexterna, request, pager, sesion);
                        }
                    } else {
                        aes.add("mensajeDeError", new ActionMessage("cajaexterna.acorrupto.error", (String)lError.get(0)));
                        saveErrors(request, aes);
                        request.setAttribute("errorException", "ERROR: " + lError.get(0));
                        // Entonces avisamos que el archivo es corrupto
                        forma.setAxn("findArchivo");
                    }
                } catch (Exception e) {
                    log.debug("Error: " + e.getMessage());
                    request.setAttribute("errorException", "ERROR: " + e.getMessage());
                    //Entonces el archivo esta corrupto
                    forma.setAxn("findArchivo");
                }
            }
            // TERMINA VALIDACION FORMATO BANCOMER DIA A DIA

            //if (bandera.equals("FORMATO_SORIANA")) { //Si el formato se confirmo como Soriana entonces
            //    sesion.setAttribute("JavaFace", "GridCuentas");
            //    CajaExternaMngr.despliegaSoriana(pathRead, fileName,cajaexterna, request, pager, sesion);
            // }
            sesion.setAttribute("FORMATO", bandera);
        }
        //Como su nombre lo indica este axn integra los datos del archivo selecciónado, es decir hace la inserción de los pagos
        // y consume dichos pagos con todos los cargos que tenga la cuenta, si cubre todo lo que se debe hasta fecha de corte
        //va y cubre lo que se debe al día de la carga del archivo. Si despues de esto todavia le queda dinero, esto se refleja en tabla
        //como un saldo a favor.
        if ("integrarArchivo".equals(forma.getAxn())) {
            sesion.setAttribute("JavaFace", "GridCuentas");
            String statusFile = "";
            // esta parte es unicamente para verificar el estatus en el que se encuentra el archivo seleccionado,
            // no afecta en nada el proceso de integracion de archivos
            //-> aqui empieza
            //primeramente verificamos que el archivo existe dentro de la tabla FILE_VALIDATION
            try {
                statusFile = 
                        CajaExternaMngr.getFileStatus(cajaexterna.getArchivo());
            } catch (SQLException e) {
                log.error("ERROR AL OBTENER EL NOMBRE DE ARCHIVO " + 
                          e.getMessage());
            }

            //<-aqui termina 
            if (statusFile == null || 
                Constants.ARCHIVO_ERROR_DE_PROCESO.equals(statusFile)) { //si el archivo no existe o se hizo pero ocurrio un error al procesar integramos el archivo


                try {
                    Connection con;
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    try {
                        // Vamos a llenar una lista de PaymentDO  y una de Payment2DO con Estado Por Aplicar, con datos
                        // del arhivo plano que estamos procesando. Claro que tenemos 2 casos de lectura dependiendo
                        // el formato al cual pertenece. Vamos a trabajar con transacciones. 
                        ///insertamos o actualizamos el estatus del archivo segun este o no en la tabla de FILE_VALIDATION
                        if (statusFile != null) {
                            FileValidationDO doRow = new FileValidationDO();
                            doRow.setFileStatus(Constants.ARCHIVO_EN_PROCESO);
                            FileValidationDO doFilter = new FileValidationDO();
                            doFilter.setFileName(cajaexterna.getArchivo());
                            FileValidationDAO.update(doRow, doFilter, null);
                        } else {
                            FileValidationDO doRow = new FileValidationDO();
                            doRow.setFileName(cajaexterna.getArchivo());
                            doRow.setFileStatus(Constants.ARCHIVO_EN_PROCESO);

                            FileValidationDAO.insert(doRow, null);
                        }
                        ///fin actualizacion
                         double due=findMinAdeudo();
                        fileName = 
                                cajaexterna.getArchivo(); // obtenemos el nombre del arhivo de la forma
                        List lpaysDO; // Lista con registros para trabajar e insertar en payments
                        List lpayments2DO; // Lista con registros para trabajar e insertar en payments2
                        List llists = 
                            null; // Lista con 2 regs el 0 contiene lista de paysDO; 1 contiene lista de Payments2DO
                        String formato = 
                            (String)sesion.getAttribute("FORMATO"); // Obtenemos de sesion formato de archivo
                        /*if (formato.equals("FORMATO_SORIANA")) { // Llenar listas con datos de archivo con formato soriana
                            try {
                                llists =
                                        CajaExternaMngr.getListsSoriana(fileName,
                                                                        pathRead,
                                                                        cajaexterna,
                                                                        request,
                                                                        dNow);
                            } catch (Exception e) {
                                sesion.setAttribute("JavaFace", "GridArchivo");
                                request.setAttribute("error", "error");
                                forma.setAxn("findArchivo");
                            }
                        }*/
                        if (formato.equals("FORMATO_OXXO")) { //Llenar listas con datos de archivo con formato oxxo
                            try {
                                llists = 
                                        CajaExternaMngr.getListsOxxo(fileName, pathRead, 
                                                                     cajaexterna, 
                                                                     request, 
                                                                     dNow);
                            } catch (Exception e) {
                                sesion.setAttribute("JavaFace", "GridArchivo");
                                request.setAttribute("error", "error");
                                forma.setAxn("findArchivo");
                            }
                        }
                        if (formato.equals("FORMATO_HSBC")) { //Llenar listas con datos de archivo con formato HSBC

                            try {
                                llists = 
                                        CajaExternaMngr.getListsHSBC(fileName, pathRead, 
                                                                     cajaexterna, 
                                                                     request, 
                                                                     dNow);
                            } catch (Exception e) {
                                sesion.setAttribute("JavaFace", "GridArchivo");
                                request.setAttribute("error", "error");
                                forma.setAxn("findArchivo");
                            }
                        }
                        if (formato.equals("FORMATO_BANORTE")) { //Llenar listas con datos de archivo con formato Banorte

                            try {
                                llists = 
                                        CajaExternaMngr.getListsBanorteFU(fileName, 
                                                                        pathRead, 
                                                                        cajaexterna, 
                                                                        request, 
                                                                        dNow);
                            } catch (Exception e) {
                                sesion.setAttribute("JavaFace", "GridArchivo");
                                request.setAttribute("error", "error");
                                forma.setAxn("findArchivo");
                            }
                        }
                        if (formato.equals("FORMATO_SCOTIABANK")) { //Llenar listas con datos de archivo con formato ScotiaBank

                            try {
                                llists = 
                                        CajaExternaMngr.getListsScotiaBank(fileName, 
                                                                           pathRead, 
                                                                           cajaexterna, 
                                                                           request, 
                                                                           dNow);
                            } catch (Exception e) {
                                sesion.setAttribute("JavaFace", "GridArchivo");
                                request.setAttribute("error", "error");
                                forma.setAxn("findArchivo");
                            }
                        }
                        if (formato.equals("FORMATO_BANCOMER")) { //Llenar listas con datos de archivo con formato Bancomer

                            try {
                                llists = 
                                        CajaExternaMngr.getListsBancomer(fileName, 
                                                                         pathRead, 
                                                                         cajaexterna, 
                                                                         request, dNow);
                            } catch (Exception e) {
                                sesion.setAttribute("JavaFace", "GridArchivo");
                                request.setAttribute("error", "error");
                                forma.setAxn("findArchivo");
                            }
                        }
                        if (formato.equals("FORMATO_BANCOMER_DIA_DIA")) { //Llenar listas con datos de archivo con formato Bancomer Dia a Dia
                            try {
                                llists =  CajaExternaMngr.getListsBancomerDiaDia(fileName, pathRead, cajaexterna, request, dNow);
                            } catch (Exception e) {
                                sesion.setAttribute("JavaFace", "GridArchivo");
                                request.setAttribute("error", "error");
                                forma.setAxn("findArchivo");
                            }
                        }
                        
                        lpaysDO = (List)llists.get(0);
                        lpayments2DO = (List)llists.get(1);
                        HashMap masterMap = new HashMap();
                        for (Iterator i = lpayments2DO.iterator(); i.hasNext(); 
                        ) {
                            /*
                            Payments2DO payments2DO = (Payments2DO)i.next();
                            List listPaysLimpieza = new ArrayList();
                            listPaysLimpieza.add(payments2DO);
                            List listMovsLimpieza = new ArrayList();
                            listMovsLimpieza =
                                    AplicaPagosMngr.findMovements(String.valueOf(payments2DO.getAccId()),
                                                                  2);
                            AplicaPagosMngr.SaldarLimpieza(listMovsLimpieza,
                                                           String.valueOf(payments2DO.getAccId()),
                                                           voUser, con);
                            AplicaPagosMngr.SaldarLimpieza(listPaysLimpieza,
                                                           listMovsLimpieza,
                                                           voUser, dNow);
                            insertarPagosLimpieza(listPaysLimpieza,
                                                  listMovsLimpieza, con);
                            long payment_master_id =
                                AplicaPagosMngr.getSecuenciaPagMaster(null);
                            Payment2MasterDO payment2MasterDO =
                                new Payment2MasterDO();
                            payment2MasterDO.setPaymentId(payments2DO.getPaymentId());
                            payment2MasterDO.setPayment2MasterId(payment_master_id);
                            Payment2MasterDAO.insert(payment2MasterDO, con);
                            masterMap.put(new Long(payments2DO.getAccId()),
                                          new Long(payment_master_id));
                            */
                        }
                        //
                        //List listMovs = new ArrayList();
                        //List listPays = new ArrayList();
                        //List listDetails = new ArrayList();

                        for (Iterator i = lpaysDO.iterator(); i.hasNext(); ) {
                            List listMovs = new ArrayList();
                            List listPays = new ArrayList();
                            List listDetails = new ArrayList();
                            PaysDO paysDO = (PaysDO)i.next();
                            listPays.add(paysDO);
                            if (paysDO.getAccId() > 0) { //es pago de cuenta
                                listMovs = 
                                        AplicaPagosMngr.findMovements(String.valueOf(paysDO.getAccId()), 
                                                                      1, con);
                                AplicaPagosMngr.SaldarEMPRESA(listMovs, 
                                                              String.valueOf(paysDO.getAccId()), 
                                                              voUser, con, 
                                                              paysDO.getPayDate());
                                AplicaPagosMngr.SaldarEMPRESA(listPays, 
                                                              listDetails, 
                                                              listMovs, voUser, 
                                                              paysDO.getPayDate()); //Se asigna la fecha del pago    
                            } else { //es pago de un folio
                                if (paysDO.getFolId() > 0) {
                                    listMovs = 
                                            AplicaPagosMngr.findFoliosMovements(String.valueOf(paysDO.getFolId()), 
                                                                                con);
                                    AplicaPagosMngr.SaldarFolio(listMovs, 
                                                                String.valueOf(paysDO.getFolId()), 
                                                                voUser, con, 
                                                                paysDO.getPayDate());
                                    AplicaPagosMngr.SaldarFolio(listPays, 
                                                                listDetails, 
                                                                listMovs, 
                                                                voUser, 
                                                                paysDO.getPayDate());
                                }
                            }
                            AplicaPagosMngr.updateMovements(listMovs, con);
                            insertarPagosEMPRESA(masterMap, listPays, 
                                                 listDetails, con);
                            //si se pago un folio verificamos el tipo al que pertence para ejecutar su regla
                            if (paysDO.getFolId() > 0) {
                                ejecutaReglaTipoFolio(paysDO.getFolId(), 
                                                      paysDO.getPayDate(), 
                                                      listMovs, voUser, con);
                            }
                        }
                        //insertarPagosEMPRESA(masterMap, listPays, listDetails, con);
                        //--------------------------------------------------------------------------------------------------
                        //-----------------------VALIDACION Y REGLA DE NEGOCIO DE JURIDICO---------------------------------
                        //--------------------------------------------------------------------------------------------------
                        List lista = lpaysDO;
                        for (Iterator i = lista.iterator(); i.hasNext(); ) {
                            List lParams = new ArrayList();
                            PaysDO pTmp = (PaysDO)i.next();
                            if (pTmp.getAccId() > 
                                0) { //estamos hablando de una cuenta
                                lParams.add(new Long(pTmp.getAccId()));
                                if (PaysDAO.getLegalExiste(pTmp.getAccId())) { //Aqui verifica si existe esa cuenta en Juridico
                                    CajaExternaMngr.CajaExternaRemoveofLegal(pTmp.getAccId(), 
                                                                             user.getUserId(), 
                                                                             con); //Para Insertar en la tabla LEGAL_LOG
                                }
                            }
                        }

                      
                        List lRecargos = lpaysDO;
                        for (Iterator it = lRecargos.iterator(); it.hasNext(); 
                        ) {
                            PaysDO doTmp = (PaysDO)it.next();
                            long diasGracia = 0;
                            diasGracia = 
                                    AplicaPagosMngr.getDiasGracia(doTmp.getAccId(), 
                                                                  doTmp.getPayDate());
                            double amountRecargo = 0;
                            amountRecargo = doTmp.getPayAmount();
                            if (diasGracia < 0 && amountRecargo > 0) {
                                //Contruye el movimiento a insertar y lo inserta.
                                // -> Manda la conexión nula porque busca los saldos sin aplicar los pagos.
                                                            
                                CatCommercialCalendarVO  voFilter = new CatCommercialCalendarVO();
                                CatCommercialCalendarVO   voTemp = new CatCommercialCalendarVO();
                                voFilter = AplicaPagosMngr.getDatos(doTmp.getAccId());
                                voTemp = AplicaPagosMngr.getDiasAtraso(voFilter);
                                voTemp.setRetardo(diasGracia*-1);
                                
                                MovementsMngr.insertMovments(AplicaPagosMngr.buildRecargoMovement(doTmp.getAccId(), 
                                                                                                  amountRecargo, 
                                                                                                  voUser.getUserId(), 
                                                                                                  "CAJA_EXTERNA",
                                                                                                  doTmp.getPayId(),
                                                                                                  con,voTemp), 
                                                             true, con);
                            }
                        }

                        ////aqui comienza la insercion en la tabla temporal para el caso de las mas de 1000 cuentas
                        ////obtenemos secuencia de proceso
                        long lNumberProcess = 0;
                        lNumberProcess = 
                                RezagoMngr.getProcessInvoiceCashExternWorkOrder(con);
                        ////insertamos en la tabla temporal
                        RezagoMngr.insertsCashExternWorkOrder(lpaysDO, 
                                                              cajaexterna.getArchivo(), 
                                                              lNumberProcess, 
                                                              con);
                        ////termina de insertar los registros de la tabla
                        //Busca el estatus de la toma de las cuentas que realizaron el pago 
                        for (Iterator it = 
                             RezagoMngr.getPipeStatusAcc(cajaexterna.getArchivo(), 
                                                         lNumberProcess, 
                                                         con).iterator(); 
                             it.hasNext(); ) {
                            AccountsDO accTmp = (AccountsDO)it.next();
                            //Si el estado de la toma de la cuenta esta limitado, procede un Alta de reconexión
                            String pay3="cajaext";
                            if (accTmp.getPipeStatus() == 
                                Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO) {
                                RezagoMngr.altaOrdenReconexionVentanillas(accTmp.getAccId(), 
                                                                          voUser.getUserId(), 
                                                                          voUser.getPaylocId(), 
                                                                          dNow, 
                                                                          pay3,con);
                            }
                            ////generacion de orden de reconexion
                            double saldo = 0;
                            long pipeStatus = accTmp.getPipeStatus();
                            //Si la cuenta esta cortada y su saldo hasta last period es 0, se genera una orden de reconexión.
                            if (pipeStatus == Constants.STATUS_DISPOSITIVO_CORTADO){
                                PaysVO voFilter = new PaysVO();
                                voFilter.setAccId(accTmp.getAccId());
                                List lTmp = findAdeudo(voFilter, con);
                                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                                    PaysVO doRow = (PaysVO)i.next();
                                    saldo = doRow.getAdeudo();
                                    pipeStatus = doRow.getPipeStatus();
                                }
                                if(saldo <= due) {
                                    RezagoMngr.altaOrdenReconexionVentanillas(accTmp.getAccId(), 
                                                                              voUser.getUserId(), 
                                                                              voUser.getPaylocId(), 
                                                                              dNow, 
                                                                              pay3,con);
                                }
                            }
                            ///////
                            //Si la cuenta tiene una orden de Corte, se cancela.
                            RezagoMngr.cancelaOrdenCorteVentanillas(accTmp.getAccId(), 
                                                                    voUser.getUserId(), 
                                                                    dNow, con);
                        }
                        //eliminamos de la tabla temporal los registros que se insertaron para ese archivo y esa secuencia
                        RezagoMngr.deleteCashExternWorkOrder(cajaexterna.getArchivo(), 
                                                             lNumberProcess, 
                                                             con);
                        //-----------------------HACEMOS COMMIT DE LA TRANSACCION.
                        //con.rollback();
                        con.commit();
                        //iniciouna vez realizado el commit actualizamos el status del archivo
                        FileValidationDO doRow2 = new FileValidationDO();
                        doRow2.setFileStatus(Constants.ARCHIVO_PROCESO_TERMINADO);
                        FileValidationDO doFilter2 = new FileValidationDO();
                        doFilter2.setFileName(cajaexterna.getArchivo());
                        FileValidationDAO.update(doRow2, doFilter2, null);
                        ///fin

                        // UserSession us = (UserSession)sesion.getAttribute("session.user");
                        sesion.getAttribute("cajaexternafile.regimprimir");
                        //int pgSize = us.getPageSize();
                        pager.setPager((List)sesion.getAttribute("cajaexternafile.regimprimir"));
                        //pager.setPageSize(pgSize);
                        CajaExternaMngr.filesCopyDelete(pathRead + fileName, 
                                                        pathReaded + fileName);
                        request.setAttribute("archivoCargado", 
                                             "archivoCargado");
                    } catch (Exception e) {
                        ///si se manda una exepcion se actualiza el estatus del proceso como ERROR DE PROCESO
                        FileValidationDO doRow = new FileValidationDO();
                        doRow.setFileStatus(Constants.ARCHIVO_ERROR_DE_PROCESO);
                        FileValidationDO doFilter = new FileValidationDO();
                        doFilter.setFileName(cajaexterna.getArchivo());
                        FileValidationDAO.update(doRow, doFilter, null);
                        //fin de la actualizacion
                        log.error(e.getMessage());
                        request.setAttribute("errorException", 
                                             "ERROR: " + e.getMessage());
                        pager.setPager((List)sesion.getAttribute("cajaexternafile.regimprimir"));
                        request.setAttribute("errorDB", "errorDB");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            } else {
                request.setAttribute("cajaexternafile.advertencia", 
                                     Constants.CAJA_EXTERNA_VALIDACION_ARCHIVO + 
                                     statusFile);
                forma.setAxn("findArchivo");
            }
        }
        // Este axn findArchivo, nos regresa en el pager una lista con los nombre de los
        //archivos que encontró en el path que tomamos de la tabla de Parametros Generales
        if ("cargarArchivo".equals(forma.getAxn())) {
            if (sesion.getAttribute("addFile") != null) {
                try {
                    if (cajaexterna.getUserFile() == null)
                        throw new SQLException("Archivo Nulo");
                    InputStream file = 
                        cajaexterna.getUserFile().getInputStream();
                    //obtenemos la lista de archivos de donde se alojaran los archivos
                    File dir = new File(pathRead);
                    String[] list = dir.list();
                    int j = 0;
                    ArrayList sList = new ArrayList();
                    if (dir.list() != null) {
                        while (j < list.length) {
                            sList.add(list[j]);
                            j++;
                        }
                    }
                    //ahora comparamos que si el archivo que se desea subir se llama exactamente igual a uno de los
                    //que se encuentran dados de alta
                    long encontro = 0;
                    String nameFile = cajaexterna.getUserFile().toString();
                    for (int i = 0; i < sList.size(); i++) {
                        String sTmp = sList.get(i).toString();
                        if (nameFile.equals(sTmp)) {
                            encontro = 1;
                            break;
                        }
                    }
                    if (encontro == 1)
                        request.setAttribute("fileFound", 
                                             Constants.FILE_FOUNDED);
                    else {
                        File dest = 
                            new File(pathRead + cajaexterna.getUserFile().toString());
                        //File dest = new File("c:\\gn\\externa\\leer\\"+cajaexterna.getUserFile());
                        OutputStream out = new FileOutputStream(dest);

                        byte[] buffer = new byte[4096];
                        int bytesRead;
                        while ((bytesRead = file.read(buffer)) >= 0) {
                            out.write(buffer, 0, bytesRead);
                        }
                        file.close();
                        out.close();
                        request.setAttribute("fileSuccess", 
                                             Constants.FILE_SUCCESS);
                    }
                } catch (SQLException e) {
                    log.debug("<<< ERROR CREATE FILE : " + e.getMessage());
                    request.setAttribute("errorCreateFile", "OK");
                }
                sesion.removeAttribute("addFile");
            }
            forma.setAxn("findArchivo");
        }
        if ("deleteFile".equals(forma.getAxn())) {
            String sFiles[] = cajaexterna.getCbId();
            for (int i = 0; i < sFiles.length; i++) {
                String sNameFile = sFiles[i];
                File fEliminar = new File(pathRead + sNameFile);
                OutputStream out = new FileOutputStream(fEliminar);
                out.close();
                fEliminar.delete();
            }
            forma.setAxn("findArchivo");
        }
        if ("findArchivo".equals(forma.getAxn())) {
            File dir = new File(pathRead);
            String[] list = dir.list();
            int j = 0;
            ArrayList sList = new ArrayList();
            if (dir.list() != null) {
                while (j < list.length) {
                    sList.add(list[j]);
                    j++;
                }
            }
            sesion.setAttribute("JavaFace", "GridArchivo");
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(sList);
            pager.setPageSize(pgSize);
        }
        if ("AgregaFiles".equals(forma.getAxn())) {
            sesion.setAttribute("addFile", "OK");
            sRet = "addFile";
        }
        return sRet;
    }

    /**
     * Función que manda insertar a las tablas correspondientes los Pagos y Detalles de Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos EMPRESA
     * 
     * @param listPays Lista con Pagos a insertar
     * @param listDetails Lista con Detalles de Pagos a insertar
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    private void insertarPagosEMPRESA(HashMap masterMap, List listPays, 
                                      List listDetails,

        Connection conGlobal) throws SCAException {
        CajaExternaMngr.insertPayments(masterMap, listPays, conGlobal);
        AplicaPagosMngr.insertPaymentsDetails(listDetails, conGlobal);

    }

    protected List findAdeudo(DataObject doFilter, 
                              Connection conn) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
ServiciosMngr.getServiciosCuenta((PaysVO)doFilter, "acc_id", conn);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(PaysVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    
    
    protected double findMinAdeudo() throws SCAException {
        //double lRet=0;
        double lTmp=0;
        try {
            lTmp = 
    ServiciosMngr.getMinAdeu();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        
        return lTmp;
    }


    /*
     * Función que manda insertar a las tablas correspondientes los Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos Limpieza
     *
     * @param listPays2 Lista con Pagos a insertar
     * @param listMovs Lista con movimientos a actualizar
     * @param conGlobal tipo de Conexión a usar
     * @throws SCAException lanza excepción en caso de error en la lógica

    private void insertarPagosLimpieza(List listPays2, List listMovs,
                                       Connection conGlobal) throws SCAException {

        CajaExternaMngr.insertPayments2(listPays2, conGlobal);
        AplicaPagosMngr.updateMovements(listMovs, conGlobal);
    }
     */

    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
    }

    protected DataObject edit(DataObject doFilter, Connection conGlobal) {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) {
        return null;
    }

    protected int insert(DataObject doRow, Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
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

    protected List find(DataObject doFilter, Connection conGlobal) {
        return Collections.EMPTY_LIST;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("catstore.storeDescriptionFile") == null) {
                List lTmp = CatPaymentStoresDAO.getCargaFileCombo();
                CatPaymentStoresDO dotmp = new CatPaymentStoresDO();
                dotmp.setStoreDescription("");
                dotmp.setStoreId(-1);
                lTmp.add(0, dotmp);
                sesion.setAttribute("catstore.storeDescriptionFile", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("Pay.PAYTYPE") == null) {
                sesion.setAttribute("Pay.PAYTYPE", 
                (Object)CatPayTypeDAO.getCargaFileCombo());
            }
            

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    private void ejecutaReglaTipoFolio(long folId, Date paymentDate, 
                                       List listMovs, UsersVO voUser, 
                                       Connection con) throws SQLException, 
                                                              SCAException {

        long tipoFolio = 
            VentanillasMngr.getFolioType(Long.toString(folId), con);

        long clnIdFolio = 
            VentanillasMngr.getClnIdFolio(Long.toString(folId), con);
        //Valida el tipo de folio que esta siendo pagado (Contrato, Cambio de nombre , ...) para llevar a
        //cabo las validaciones y acciones correspondientes.
        if (tipoFolio == Constants.REQ_TYPE_CONTRATO)
            VentanillasMngr.liberarContrato(Long.toString(folId), listMovs, 
                                            voUser, con, paymentDate);
        else if (tipoFolio == Constants.REQ_TYPE_CANCELA_CONTRATO)
            VentanillasMngr.cancelacionCuenta(Long.toString(folId), clnIdFolio, 
                                              listMovs, voUser, con);
        else if (tipoFolio == Constants.REQ_TYPE_CAMBIO_NOMBRE)
            VentanillasMngr.cambioNombreCuenta(Long.toString(folId), listMovs, 
                                               voUser, con);
        else if (tipoFolio == Constants.REQ_TYPE_CNA)
            VentanillasMngr.pagoCNA(Long.toString(folId), listMovs, voUser, 
                                    con);
        else if (tipoFolio == Constants.REQ_TYPE_INSPECTION)
            VentanillasMngr.pagoInspeccion(Long.toString(folId), listMovs, 
                                           voUser, con);

    }
}
