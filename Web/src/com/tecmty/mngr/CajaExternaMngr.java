package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatPaymentStoresDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LegalDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.PaymentMasterDO;
import com.tecmty.db.bean.Payments2DO;
import com.tecmty.db.bean.Payments2VO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.dao.CatPaymentStoresDAO;
import com.tecmty.db.dao.LegalDAO;
import com.tecmty.db.dao.PaymentMasterDAO;
import com.tecmty.db.dao.Payments2DAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.struts.form.CajaExternaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.MailSender;
import com.tecmty.util.Pager;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CajaExternaMngr {
    private static Log log = LogFactory.getLog(CajaExternaMngr.class);


    /**CREADO POR: SALVADOR MORENO
     * Esta función contruye un filtro Payments2VO con el dato fijo de Estatus=CAPTURA
     * Y por la cuenta que recibe de la FORMA
     * @param form
     * @return
     */
    public static DataObject buildFilterForFindAccountEstatusC(FormBase form) {
        CajaExternaForm forma = (CajaExternaForm)form;
        Payments2VO voRow = new Payments2VO();
        String sTmp = null;
        if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
            voRow.setCuenta(Long.parseLong(sTmp));
        voRow.setPaymentStatus(Constants.CAPTURA);
        return voRow;
    }

    /**CREADO POR: SALVADOR MORENO
     * Función que contruye un filtro Payments2VO que coniene solo la cuenta que recibe de la forma.
     * @param form
     * @return
     */
    public static DataObject buildFilterForFindSaldo(FormBase form) {
        CajaExternaForm forma = (CajaExternaForm)form;
        Payments2VO voRow = new Payments2VO();
        String sTmp = null;
        if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
            voRow.setCuenta(Long.parseLong(sTmp));
        return voRow;
    }

    public static List findCaptura(DataObject doFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = Payments2DAO.Payments2VO((Payments2VO)doFilter, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
     

    /**CREADO POR: SALVADOR MORENO
     * Esta función hace una busqueda de registros que tengan el status en modo captura en payments y payments2
     * con inners de otras vistas , debe recibir una lista con 1 elemento que indica el filtro Store_id.
     * @param list
     * @return
     * @throws com.tecmty.SCAException
     */
    public static List findCapturaStore(List list) throws SCAException {
        List lRet = null;
        try {
            lRet = Payments2DAO.Payments2VO(list);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    /**CREADO POR: SALVADOR MORENO
     * Función que hace una busqueda en la vista de Total_due de donde trae los registros
     * que cumplen con el filtro definido por el parametro que recibe dFilter que es un
     * Objeto del tipo Payments2VO.
     * @param doFilter
     * @return
     * @throws com.tecmty.SCAException
     */
    public static List findSaldo(DataObject doFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = Payments2DAO.saldo((Payments2VO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    /**CREADO POR: OMAR TORRES
     * Función que hace una busqueda en la vista de Total_due_folios de donde trae los registros
     * que cumplen con el filtro definido por el parametro que recibe dFilter que es un
     * Objeto del tipo Payments2VO.
     * @param doFilter
     * @return
     * @throws com.tecmty.SCAException
     */
    public static List findSaldoFolio(DataObject doFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = Payments2DAO.saldoFolio((Payments2VO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta función recibe una conección que puede ser nula y un DataObject del tipo PaysDO
     * Hace un insert en la tabla Payments de lo que traiga en el DataObject
     * @param doRow
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException
     */
    public static int insertpay(DataObject doRow, 
                                Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = PaysDAO.insert((PaysDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta función recibe una conección que puede ser nula y un DataObject del tipo Payments2DO
     * Hace un insert en la tabla Payments2 de lo que traiga en el DataObject
     * @param doRow
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException
     */
    public static int insertpay2(DataObject doRow, 
                                 Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = Payments2DAO.insert((Payments2DO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta función recibe una forma CajaExternaForm, de donde toma PaymentBarCode y verifica que sea valido
     * Regresa 1 si el digito verificador es correcto
     * Regresa 0 si no e correcto.
     * 
     * @param form
     * @return
     */
    public static int verificaBarCode(CajaExternaForm form) {
        CajaExternaForm forma = form;
        String barCode = forma.getPaymentBarCode();
        if (barCode.length() != 22)
            return 0;
        int i = 0;
        int digito = 0;
        int acum = 0;
        while (i < 21) {
            digito = Integer.parseInt(String.valueOf(barCode.charAt(i)));
            acum = acum + digito * 1;
            i++;
            digito = Integer.parseInt(String.valueOf(barCode.charAt(i)));
            acum = acum + digito * 3;
            i++;
            digito = Integer.parseInt(String.valueOf(barCode.charAt(i)));
            acum = acum + digito * 7;
            i++;
        }
        acum = (acum % 9) + 1;
        log.debug("acum->"+acum+"<-");
        log.debug("digito verificador->"+Integer.parseInt(String.valueOf(barCode.charAt(21)))+"<-");
        if (acum == Integer.parseInt(String.valueOf(barCode.charAt(21))))
            return 1;
        else
            return 0;
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta funcion recibe 2 parametros, el nombre de un arhivo con todo y extensión, y el path donde este se localiza
     * Regrasa 1 si el arhivo cumple con el formato establecido por Soriana.
     * Regresa 0 o una excepción si no cumple con el formato.
     * Es importante entonces que se cachen todas la excepciones y se interpreten como un 0
     * 
     * @param fileName
     * @param pathRead
     * @return
     * @throws com.tecmty.SCAException
     * @throws IOException
     */
    public static int verificaArchivoSoriana(String fileName, String pathRead, 
                                             List lError) throws SCAException, 
                                                                 IOException {
        int i = 0;
        int totalPagos = 0;
        int totalcodigos = 0;
        String sTmp = null;
        CajaExternaForm forma = new CajaExternaForm();

        List lineas = getCodigos(pathRead, fileName);

        totalPagos = lineas.size();
        List lCodigoError = new ArrayList();
        int iLineaError = 0;
        while (i < totalPagos) {
            sTmp = (String)lineas.get(i);
            forma.setPaymentBarCode(sTmp.substring(12, 34));
            if (verificaBarCode(forma) == 0) {
                totalcodigos++;
                iLineaError = (i + 1);
                lCodigoError.add(new Long(i + 1));
            }
            i++;
        }
        if (totalcodigos == 0) {
            return 1;
        } else {
            log.error("Archivo corrupto: " + totalcodigos + 
                      " Codigos de barras Incorrectos");
            String sCodigosBarras = "";
            for (Iterator j = lCodigoError.iterator(); j.hasNext(); )
                sCodigosBarras = sCodigosBarras + j.next() + ",";
            lError.add(new String("Codigos de barras Incorrectos en la Linea " + 
                                  iLineaError));
            return 0;
        }
    }
    
    public static int verificaFormatoHSBC(String fileName, String pathRead, 
                                             List lError) throws SCAException, 
                                                                 IOException {
    int i = 0;
    int totalPagos = 0;
    int totalcodigos = 0;
    String sTmp = null;
    List lineas = getPCEF(pathRead, fileName);//Lista de pagos con nuevo formato HSBC
    totalPagos = lineas.size();//-2; si queremos omitir las ultimas 2 lineas
    List lCodigoError = new ArrayList();
    int iLineaError = 0;
    int formatoCorrecto = 1;
    long entroCiclo = 0;
    double importe = 0;
                     
                    String findStr = "\"";
                    //log.error(str.split(findStr, -1).length-1);
                 
    while (i < totalPagos) {
        entroCiclo = 1;
        sTmp = (String)lineas.get(i);
        
        //if(sTmp.length()!=195) //validamos que las longitudes de las lineas sean las mismas
         if(sTmp.split(findStr,-1).length-1 != 12)
            formatoCorrecto=0;
        else{
           // if(!"CR".equals(sTmp.substring(82,84)) && !"DR".equals(sTmp.substring(82,84))) //validamos que el tipo de registro sea CR -- ESTAS LINEAS YA NO VAN
              //  formatoCorrecto=0;
            //if("CR".equals(sTmp.substring(82,84))){ // ESTA LIENA YA NO VA
                /* No validaremos la cuenta, pues se exceptuaran posteriormente
                if(!isNumeric(sTmp.substring(132,138))) //validamos de que sea numerica la cuenta
                    formatoCorrecto=0;
                */
                
                
                  int iMonto = 50;
                  int fMonto  = sTmp.indexOf('"',iMonto);
                 importe = Double.parseDouble(sTmp.substring(iMonto, fMonto));  // Tomo importe al parecer ya no es /100
                 if(importe < 0){
                     log.error("PAGO NEGATIVO: " + importe); 
                    
                 }
                try {
                    Constants.HSBC_DATE_FORMAT2.parse(sTmp.substring(14,24)); //validamos que el formato de fecha sea correcto CAMBIAMOS EL FORMATO
                }
                catch (ParseException e) {
                    log.error("ERROR FORMATO FECHA HSBC");
                    formatoCorrecto=0;
                }
                //if(!isNumeric(sTmp.substring(172,181))) //validamos que el folio sea numerico
                   // formatoCorrecto=0;
                //if(!isNumeric(sTmp.substring(69,82))) //validamos que el importe pagado sea numerico
                    //formatoCorrecto=0;
                /* No validaremos el cliente
                if(!isNumeric(sTmp.substring(125,138))) //validamos que el cliente sea numerico
                    formatoCorrecto=0;
                */
            //}
        }
        if(formatoCorrecto==0){
            totalcodigos++;
            iLineaError = (i + 1);
            lCodigoError.add(new Long(i + 1));
        }
        i++;
        formatoCorrecto=1;
    }
    if(totalcodigos==0 && entroCiclo == 1)
        return 1; 
    else{
        log.error("Archivo corrupto: " + totalcodigos + 
                  " Codigos de barras Incorrectos");
        String sCodigosBarras = "";
        for (Iterator j = lCodigoError.iterator(); j.hasNext(); )
            sCodigosBarras = sCodigosBarras + j.next() + ",";
        lError.add(new String("Codigos de barras Incorrectos en la Linea " + iLineaError));
        return 0;
    }
    }
    
    
    private static final String SQL_NUM_EMPRESA_BANORTE = 
        "SELECT NUMERO_EMPRESA FROM INVOICE_SYSTEM WHERE INSYS_STATUS = ?";
        
    public static int verificaFormatoBanorte(String fileName, String pathRead, 
                                             List lError) throws SCAException, 
                                                                 IOException {
    String linea = null;
    String lineacontrol; //variable que contiene Registro de control de archivo (Ultima linea de archivo)
    int totalPagos; //variable que contiene cantidad de pagos (X lineas de archivo - 1 control)
    int i = 0;
    int formatoCorrecto = 1;
    int totalcodigos = 0;
    List lEmpresa = null;
        List lParametros = new ArrayList();
        lParametros.add(Constants.ACTIV);
        try {
            lEmpresa = 
                    DataAccessObject.select(SQL_NUM_EMPRESA_BANORTE, lParametros, 
                                            null, new ConnectorVO());

        } catch (SQLException e) {
            log.error(e);
        }
    //CajaExternaForm forma = new CajaExternaForm();
    double sumatoria = 0; //variable que guarda el total de la suma de los importes del archivo
    List lineas = getCodigos(pathRead, fileName); //lista de lineas leidas del archivo
    lineacontrol = (String)lineas.get(lineas.size() - 1);
    totalPagos = lineas.size() - 2;
    // Verfico si la cantidad de cuentas que indica mi registro de control son las que vienen en archivo
    if (totalPagos == Integer.parseInt(lineacontrol.substring(62, 67))) {
        log.debug("Cuentas pagadas: CORRECTO");
        while (i < totalPagos) {
            linea = (String)lineas.get(i+1);
            sumatoria = sumatoria + Double.parseDouble(linea.substring(50, 63));
            i++;
        }
        i = 0;
        sumatoria = 
                (Math.round(sumatoria * 100)); //Se Redonde a 2 Decimales
        sumatoria = sumatoria / 100;
        int iLineaError = 0;
        if ((sumatoria - Double.parseDouble(lineacontrol.substring(68, 81))) <= 1 && (sumatoria - 
             Double.parseDouble(lineacontrol.substring(68, 81))) >= -1) {
            List lCodigoError = new ArrayList();
            while (i < totalPagos) {
                String sLinea = (String)lineas.get(i+1);
                if(sLinea.length()!=250) //validamos que las longitudes de las lineas sean las mismas
                    formatoCorrecto=0;
                else{
                    if(!isNumeric(sLinea.substring(76,82))) //validamos de que sea numerica la cuenta
                        formatoCorrecto=0;
                    try {
                        Constants.BANORTE_DATE_FORMAT_NVO.parse(sLinea.substring(165,173)); //validamos que el formato de fecha sea correcto
                 }
                 catch (ParseException e) {
                     log.error("ERROR FORMATO FECHA BANORTE");
                     formatoCorrecto=0;
                     totalcodigos++;
                 }
                boolean esEmpresa = false;
                for (Iterator empresa = lEmpresa.iterator(); empresa.hasNext(); ) {
                    String empresaText = 
                        (String)((HashMap)empresa.next()).get("NUMERO_EMPRESA");
                    if (empresaText.equals(sLinea.substring(244, 250))) {
                        esEmpresa = true;
                        break;
                    }
                }
                if (!esEmpresa) {
                    log.debug("ERROR NUMERO DE EMPRESA");
                    totalcodigos++;
                }
                 i++;
            }}
            if (totalcodigos == 0) {
                log.debug("Codigos de barras validos");
                return 1;
            } else {
                log.error("Archivo corrupto: " + totalcodigos + 
                          " Codigos de barras Incorrectos");
                String sCodigosBarras = "";
                for (Iterator j = lCodigoError.iterator(); j.hasNext(); )
                    sCodigosBarras = sCodigosBarras + j.next() + ",";
                lError.add(new String("Codigos de barras Incorrectos en la Linea " + 
                                      iLineaError));
                return 0;
            }
        } else {
            log.error("Archivo corrupto: Total de importes incorrecto");
            //lError.add(new String("Archivo corrupto: Total de importes incorrecto" + "Total Oxxo: "+ lineacontrol.substring(100, 112) + "Total Calculado: "+sumatoria));
            lError.add(new String("NO"));
            return 0;
        }
    } else {
        log.error("Archivo corrupto: Cantidad de pagos incorrecto");
        lError.add(new String("NO"));
        return 0;
    }}
    
    private static final String SQL_NUM_EMPRESA_BANORTE_FU = 
        "SELECT NUMERO_EMPRESA FROM INVOICE_SYSTEM WHERE INSYS_STATUS = ?";
        
    public static int verificaFormatoBanorteFU(String fileName, String pathRead, 
                                             List lError) throws SCAException, 
                                                                 IOException {
    String linea = null;
    String lineacontrol; //variable que contiene Registro de control de archivo (Ultima linea de archivo)
    int totalPagos; //variable que contiene cantidad de pagos (X lineas de archivo - 1 control)
    int i = 0;
    int formatoCorrecto = 1;
    int totalcodigos = 0;
    List lEmpresa = null;
        List lParametros = new ArrayList();
        lParametros.add(Constants.ACTIV);
        try {
            lEmpresa = 
                    DataAccessObject.select(SQL_NUM_EMPRESA_BANORTE_FU, lParametros, 
                                            null, new ConnectorVO());

        } catch (SQLException e) {
            log.error(e);
        }
    //CajaExternaForm forma = new CajaExternaForm();
    double sumatoria = 0; //variable que guarda el total de la suma de los importes del archivo
    List lineas = getCodigos(pathRead, fileName); //lista de lineas leidas del archivo
    lineacontrol = (String)lineas.get(lineas.size() - 1);
    totalPagos = lineas.size() - 2;
    // Verfico si la cantidad de cuentas que indica mi registro de control son las que vienen en archivo
    if (totalPagos == Integer.parseInt(lineacontrol.substring(68, 73))) {
        log.debug("Cuentas pagadas: CORRECTO");
        while (i < totalPagos) {
            linea = (String)lineas.get(i+1);
            sumatoria = sumatoria + Double.parseDouble(linea.substring(54, 69));
            i++;
        }
        i = 0;
        sumatoria = 
                (Math.round(sumatoria * 100)); //Se Redonde a 2 Decimales
        sumatoria = sumatoria / 100;
        int iLineaError = 0;
        if ((sumatoria - Double.parseDouble(lineacontrol.substring(74, 89))) <= 1 && (sumatoria - 
             Double.parseDouble(lineacontrol.substring(74, 89))) >= -1) {
            List lCodigoError = new ArrayList();
            while (i < totalPagos) {
                String sLinea = (String)lineas.get(i+1);
                if(sLinea.length()!=336) //validamos que las longitudes de las lineas sean las mismas
                    formatoCorrecto=0;
                else{
                    if(!isNumeric(sLinea.substring(102,108))) //validamos de que sea numerica la cuenta
                        formatoCorrecto=0;
                    try {
                        Constants.BANORTE_DATE_FORMAT_NVO.parse(sLinea.substring(251,259)); //validamos que el formato de fecha sea correcto
                 }
                 catch (ParseException e) {
                     log.error("ERROR FORMATO FECHA BANORTE");
                     formatoCorrecto=0;
                     totalcodigos++;
                 }
                boolean esEmpresa = false;
                for (Iterator empresa = lEmpresa.iterator(); empresa.hasNext(); ) {
                    String empresaText = 
                        (String)((HashMap)empresa.next()).get("NUMERO_EMPRESA");
                    String sTNumEpresa = sLinea.substring(330, 336);
                    if (empresaText.equals(sTNumEpresa)) {
                        esEmpresa = true;
                        break;
                    }
                }
                if (!esEmpresa) {
                    log.debug("ERROR NUMERO DE EMPRESA");
                    totalcodigos++;
                }
                 i++;
            }}
            if (totalcodigos == 0) {
                log.debug("Codigos de barras validos");
                return 1;
            } else {
                log.error("Archivo corrupto: " + totalcodigos + 
                          " Codigos de barras Incorrectos");
                String sCodigosBarras = "";
                for (Iterator j = lCodigoError.iterator(); j.hasNext(); )
                    sCodigosBarras = sCodigosBarras + j.next() + ",";
                lError.add(new String("Codigos de barras Incorrectos en la Linea " + 
                                      iLineaError));
                return 0;
            }
        } else {
            log.error("Archivo corrupto: Total de importes incorrecto");
            //lError.add(new String("Archivo corrupto: Total de importes incorrecto" + "Total Oxxo: "+ lineacontrol.substring(100, 112) + "Total Calculado: "+sumatoria));
            lError.add(new String("NO"));
            return 0;
        }
    } else {
        log.error("Archivo corrupto: Cantidad de pagos incorrecto");
        lError.add(new String("NO"));
        return 0;
    }}
    
    
    public static int verificaFormatoScotiaBank(String fileName, String pathRead, 
                                             List lError) throws SCAException, 
                                                                 IOException {
    int i = 1;
    int totalPagos = 0;
    int totalcodigos = 0;
    String sTmp = null;
    List lineas = getCodigos(pathRead, fileName);
    totalPagos = lineas.size() -2;//al final del archivo llega una linea en blanco, no la consideramos
    List lCodigoError = new ArrayList();
    int iLineaError = 0;
    int formatoCorrecto = 1;
    int entroCiclo = 0;
    while (i < totalPagos) {
        entroCiclo = 1;
        sTmp = (String)lineas.get(i);
        //validamos que las longitudes de las lineas sean las mismas y que el tipo de registro sea diferente de H y T
        if(sTmp.length()!=260 && !"H".equals(sTmp.substring(0,1)) && !"T".equals(sTmp.substring(0,1)))
            formatoCorrecto=0;
        else{
            if(!isNumeric(sTmp.substring(30,36))) //validamos de que sea numerica la cuenta
                formatoCorrecto=0;
            try {
                Constants.SCOTIABANK_DATE_FORMAT.parse(sTmp.substring(91,99)); //validamos que el formato de fecha sea correcto
            }
            catch (ParseException e) {
                log.error("ERROR FORMATO FECHA SCOTIABANK");
                formatoCorrecto=0;
            }
            if(!isNumeric(sTmp.substring(108,122))) //validamos que el importe pagado sea numerico
                formatoCorrecto=0;
            if(!isNumeric(sTmp.substring(23,37))) //validamos que el cliente sea numerico
                formatoCorrecto=0;
        }
        if(formatoCorrecto==0){
            totalcodigos++;
            iLineaError = (i + 1);
            lCodigoError.add(new Long(i + 1));
        }
        i++;
        formatoCorrecto=1;
    }
    if(totalcodigos==0 && entroCiclo == 1)
        return 1;
    else{
        log.error("Archivo corrupto: " + totalcodigos + 
                  " Codigos de barras Incorrectos");
        String sCodigosBarras = "";
        for (Iterator j = lCodigoError.iterator(); j.hasNext(); )
            sCodigosBarras = sCodigosBarras + j.next() + ",";
        lError.add(new String("Codigos de barras Incorrectos en la Linea " + iLineaError));
        return 0;
    }
    }

    private static boolean isNumeric(String cadena){
        boolean band = true;
        for(int i = 0; i<cadena.length(); i++){
            if(!Character.isDigit(cadena.charAt(i)))
                band=false;
        }
        return band;
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta funcion, recibe el nombre de un archivo y el path donde se encuentra
     * Toma el arhivo que se le indico y procede a verificar si cumple con el formato que se utiliza
     * con OXXO, Si cumple con este regresa un 1 si no regresa un 0. Es importante que quien la llame
     * cache TODAS las exepciones y las interprete como un 0.
     * 
     * @param fileName
     * @param pathRead
     * @return
     * @throws com.tecmty.SCAException
     * @throws IOException
     */
    public static int verificaArchivoOxxo(String fileName, String pathRead, 
                                          List lError) throws SCAException, 
                                                              IOException {
        String linea = null;
        String lineacontrol; //variable que contiene Registro de control de archivo (Ultima linea de archivo)
        int totalPagos; //variable que contiene cantidad de pagos (X lineas de archivo - 1 control)
        int i = 0;
        int totalcodigos = 0;
        //CajaExternaForm forma = new CajaExternaForm();
        double sumatoria = 0; //variable que guarda el total de la suma de los importes del archivo
        List lineas = getCodigos(pathRead, fileName); //lista de lineas leidas del archivo
        lineacontrol = (String)lineas.get(lineas.size() - 1);
        totalPagos = lineas.size() - 1;
        // Verfico si la cantidad de cuentas que indica mi registro de control son las que vienen en archivo
        if (totalPagos == Integer.parseInt(lineacontrol.substring(44, 69))) {
            log.debug("Cuentas pagadas: CORRECTO");
            while (i < totalPagos) {
                linea = (String)lineas.get(i);
                sumatoria = sumatoria + Double.parseDouble(linea.substring(96, 112));
                i++;
            }
            i = 0;
            sumatoria = 
                    (Math.round(sumatoria * 100)); //Se Redonde a 2 Decimales
            sumatoria = sumatoria / 100;
            int iLineaError = 0;
            if ((sumatoria - 
                 Double.parseDouble(lineacontrol.substring(96, 112))) <= 1 && 
                (sumatoria - 
                 Double.parseDouble(lineacontrol.substring(96, 112))) >= -1) {
                List lCodigoError = new ArrayList();
                while (i < totalPagos) {
                    String sLinea = (String)lineas.get(i);
                    //forma.setPaymentBarCode(linea.substring(44, 66));
                    /*if (verificaBarCode(forma) == 0) {
                        totalcodigos++;
                        iLineaError = (i + 1);
                        lCodigoError.add(new Long(i + 1));
                    }*/
                    //Valida la fecha de pago
                     try {
                         Constants.HSBC_DATE_FORMAT.parse(sLinea.substring(29,37)); //validamos que el formato de fecha sea correcto
                     }
                     catch (ParseException e) {
                         log.error("ERROR FORMATO FECHA OXXO");
                         totalcodigos++;
                     }
                     i++;
                }
                if (totalcodigos == 0) {
                    log.debug("Codigos de barras validos");
                    return 1;
                } else {
                    log.error("Archivo corrupto: " + totalcodigos + 
                              " Codigos de barras Incorrectos");
                    String sCodigosBarras = "";
                    for (Iterator j = lCodigoError.iterator(); j.hasNext(); )
                        sCodigosBarras = sCodigosBarras + j.next() + ",";
                    lError.add(new String("Codigos de barras Incorrectos en la Linea " + 
                                          iLineaError));
                    return 0;
                }
            } else {
                log.error("Archivo corrupto: Total de importes incorrecto");
                //lError.add(new String("Archivo corrupto: Total de importes incorrecto" + "Total Oxxo: "+ lineacontrol.substring(100, 112) + "Total Calculado: "+sumatoria));
                lError.add(new String("NO"));
                return 0;
            }
        } else {
            log.error("Archivo corrupto: Cantidad de pagos incorrecto");
            lError.add(new String("NO"));
            return 0;
        }
        


    }

    /**CREADO POR: SALVADOR MORENO
     * Esta función envia al pager una lista de Payments2VO con la información necesaria para desplegar al usuario
     * tomando la información del codigo, del arhivo de texto que se le indica por el parametro fileName
     * cuando se identifica que es del formato de SORIANA, y los saldos de las cuentas las toma de la vista 
     * TOTAL_DUE de la tabla...
     * @param pathRead Se le manda el path donde se encuentra el archivo a leer
     * @param fileName Se le envia el nombre del archivo a leer
     * @param cajaexterna Recibe la forma, de donde se toma el store_id *informativo*
     * @param request recibe el request para modificarlo
     * @param pager recibe el pager para regresar la lista a desplegar en el grid
     * @param sesion recibe la sesion para poder poner variable en sesion
     * @throws com.tecmty.SCAException
     * @throws IOException
     */
    public static void despliegaSoriana(String pathRead, String fileName, 
                                        CajaExternaForm cajaexterna, 
                                        HttpServletRequest request, 
                                        Pager pager, 
                                        HttpSession sesion) throws SCAException, 
                                                                   IOException {
        String sTmp;
        String codigo;
        String cuenta;
        int recibocobrado = 0;
        int i = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        double importe;
        double totalempresa = 0;
        //double totallimpieza = 0;
        double totalgeneral = 0;
        List fileList = new ArrayList();
        List lstore;
        List lineas = getCodigos(pathRead, fileName);

        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {

            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }
        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        while (i < lineas.size()) {
            Payments2VO pay2vo = 
                new Payments2VO(); //genero vo a imprimir pantalla
            sTmp = (String)lineas.get(i); //obtengo linea de archivo
            codigo = sTmp.substring(12, 34); // Tomo el puro código de barras
            importe = 
                    Double.parseDouble(codigo.substring(11, 21)) / 100; // Tomo importe
            cuenta = codigo.substring(3, 11); // Tomo la cuenta
            pay2vo.setCuenta(Long.parseLong(cuenta)); // guardo cuenta en vo
            List regSaldo = 
                CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 

            if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
            {
                cuentasNoExisten++;
                cuentasNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Cuenta: ["+cuenta+"]");
                log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
                //Aumento contador de cuentas inexistentes
            }


            else // Si existe entonces procedo a repartir el importe
            {
                pay2vo = 
                        (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo

                if (pay2vo.getSaldoEmpresa() == 0)
                    contempresasaldo++;
                pay2vo.setStoreDescription(storeDO.getStoreDescription());
                //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                /*
                if (importe >= 
                    (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                    pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                    pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                } else {
                    if (importe >= pay2vo.getSaldoEmpresa()) {
                        pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                        pay2vo.setPagoLimpieza(importe - 
                                               pay2vo.getSaldoEmpresa());
                    } else {
                        pay2vo.setPagoEmpresa(importe);
                        pay2vo.setPagoLimpieza(0.00);
                    }
                }*/
                pay2vo.setPagoEmpresa(importe);
                //--------------TERMINA REGLA NEGOCIO----------
                totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();

                fileList.add(pay2vo);
            }
            i++;
        }
        totalgeneral = totalempresa;// + totallimpieza;
        if (cuentasNoExisten > 0){
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);
        }
        /*
        String porIntegracion = "1";
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        if (contempresasaldo > 
            (Double.parseDouble(porIntegracion) / 100) * (lineas.size() - 1))
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        else
            sesion.setAttribute("cajaexterna.porintegracion", "NO");
        */
        sesion.setAttribute("cajaexterna.porintegracion", "NO");
        recibocobrado = fileList.size();
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta función envia al pager una lista de Payments2VO con la información necesaria para desplegar al usuario
     * tomando la información del codigo, del arhivo de texto que se le indica por el parametro fileName
     * cuando el formato que se identifica es el de Oxxo, y los saldos de las cuentas las toma de la vista
     * TOTAL_DUE de la tabla...
     * @param pathRead Se le manda el path donde se encuentra el archivo a leer
     * @param fileName Se le envia el nombre del archivo a leer
     * @param cajaexterna Recibe la forma, de donde se toma el store_id *informativo*
     * @param request recibe el request para modificarlo
     * @param pager recibe el pager para regresar la lista a desplegar en el grid
     * @param sesion recibe la sesion para poder poner variable en sesion
     * @throws com.tecmty.SCAException
     * @throws IOException
     */
    public static void despliegaOxxo(String pathRead, String fileName, 
                                     CajaExternaForm cajaexterna, 
                                     HttpServletRequest request, Pager pager, 
                                     HttpSession sesion) throws SCAException, 
                                                                IOException {
        String sTmp;
        String codigo;
        String cuenta;
        String fecha;
        Date dFecha = new Date();
        int recibocobrado = 0;
        int i = 0;
        int iValidos = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        double importe;
        double totalempresa = 0;
        //double totallimpieza = 0;
        double totalgeneral = 0;
        List fileList = new ArrayList();
        List lstore;
        List lineas = getCodigos(pathRead, fileName);
        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {

            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }

        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        while (i < lineas.size() - 1) {//es -1 para no considerar la linea de control
            Payments2VO pay2vo = 
                new Payments2VO(); //genero vo a imprimir pantalla
            long isCuenta=1; //para el caso de OXXO siempre sera sobre una cuenta
            sTmp = (String)lineas.get(i); //obtengo linea de archivo
            codigo = sTmp.substring(44, 50); // Tomo el puro código de barras
            //importe = Double.parseDouble(codigo.substring(11, 21)) / 100; // Tomo importe Antes
            importe = Double.parseDouble(sTmp.substring(96, 112)); /// 100; // Tomo importe Ahora
            //cuenta = codigo.substring(3, 11); // Tomo la cuenta
            cuenta = codigo.substring(0, 6); // Tomo la cuenta
            fecha = sTmp.substring(29, 37);
            pay2vo.setCuenta(Long.parseLong(cuenta)); // guardo cuenta en vo
            try {
                dFecha = Constants.HSBC_DATE_FORMAT.parse(sTmp.substring(29,37)); //validamos que el formato de fecha sea correcto
            }
            catch (ParseException e) {
                log.error("ERROR FORMATO FECHA OXXO");
            }
            List regSaldo = 
                CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 

            if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
            {
                cuentasNoExisten++; //Aumento contador de cuentas inexistentes
                cuentasNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Cuenta: ["+cuenta+"]");
                log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
            }

            else // Si existe entonces procedo a repartir el importe
            {
                pay2vo = 
                        (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                if (pay2vo.getSaldoEmpresa() == 0)
                    contempresasaldo++;
                pay2vo.setStoreDescription(storeDO.getStoreDescription());
                //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                /*
                if (importe >= 
                    (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                    pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                    pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                } else {
                    if (importe >= pay2vo.getSaldoEmpresa()) {
                        pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                        pay2vo.setPagoLimpieza(importe - 
                                               pay2vo.getSaldoEmpresa());
                    } else {
                        pay2vo.setPagoEmpresa(importe);
                        pay2vo.setPagoLimpieza(0.00);
                    }
                    //--------------TERMINA REGLA NEGOCIO----------
                }
                */
                pay2vo.setPagoEmpresa(importe);
                //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                //Valida que no existe el pago.
                pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                    totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                    iValidos ++;
                }
                fileList.add(pay2vo);
            }
            i++;
        }
        totalgeneral = totalempresa;//; + totallimpieza;
        if (cuentasNoExisten > 0){
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);    
            }
        String porIntegracion = "1";
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (contempresasaldo >
            (Double.parseDouble(porIntegracion) / 100) * (lineas.size() - 1))
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        else
            sesion.setAttribute("cajaexterna.porintegracion", "NO");

        recibocobrado = fileList.size();
        sesion.setAttribute("Tienda", "");
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("recibovalido", Integer.toString(iValidos));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }
    
    public static void despliegaHSBC(String pathRead, String fileName, 
                                     CajaExternaForm cajaexterna, 
                                     HttpServletRequest request, Pager pager, 
                                     HttpSession sesion) throws SCAException, 
                                                                IOException {
        String sTmp;
        String cuenta;
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        Date dFecha = new Date();
        int recibocobrado = 0;
        int i = 0;
        int iValidos = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        int foliosNoExisten = 0;
        List foliosNoExistenStr = new ArrayList();
        double importe;
        double totalempresa = 0;
        //double totallimpieza = 0;
        double totalgeneral = 0;
        List cuentasPagosNegativos = new ArrayList();
        int pagosNegativos = 0;
        List cuentasPagosCeros = new ArrayList();
        int pagosCeros = 0;
        
        List fileList = new ArrayList();
        List lstore;
        List lineas = getPCEF(pathRead, fileName); //Lista de pagos HSBC
        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {
            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }

        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        long contDR = 0;
        while (i < lineas.size()) {//es -2 para no considerar las ultimas 2 lineas
        String tipoRegistro = "";
        //tipoRegistro = (String)lineas.get(i);
        //tipoRegistro = tipoRegistro.substring(82,84);
        long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
        //if("DR".equals(tipoRegistro))
            //contDR++;
        //if("CR".equals(tipoRegistro)){// quitariamos este if si no queremos considerar las ultimas 2 lineas
            Payments2VO pay2vo = 
                new Payments2VO(); //genero vo a imprimir pantalla
            sTmp = (String)lineas.get(i); //obtengo linea de archivo
             int iMonto = 50;
             int fMonto  = sTmp.indexOf('"',iMonto);
            importe = Double.parseDouble(sTmp.substring(iMonto, fMonto)) ;  // Tomo importe al parecer ya no es /100
            cuenta = sTmp.substring(34, 40); // Tomo la cuenta o folio
            if(importe < 0.01){
            
                pagosNegativos++; //Aumento contador de pagos negativos
                cuentasPagosNegativos.add("Línea de Archivo: "+"["+(i+1)+"]"+" Cuenta: ["+cuenta+"]");
                log.error("++++++Pago Negativo, Cuenta:  #" + cuenta + "+++++++" + " Importe: " + importe); 
                i++;
                continue;               
            }
            String sMask="";
            sMask = sTmp.substring(27, 34);  //mascara de identificacion de un folio
           
            if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                isCuenta=0;
            else
                isCuenta=1;
            //Si la cuenta es incorrecta
            if(isNumeric(cuenta)){ //-FIXME
                try {
                    dFecha = Constants.HSBC_DATE_FORMAT2.parse(sTmp.substring(14,24)); //validamos que el formato de fecha sea correcto
                }
                catch (ParseException e) {
                    log.error("ERROR FORMATO FECHA HSBC");
                }
                if(isCuenta==1){
                    pay2vo.setCuenta(Long.parseLong(cuenta)); // guardo cuenta en vo
                    List regSaldo = CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
                     if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
                     {
                         cuentasNoExisten++; //Aumento contador de cuentas inexistentes
                         cuentasNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Cuenta: ["+cuenta+"]");
                         log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
                     }
                     else // Si existe entonces procedo a repartir el importe
                     {
                         pay2vo = 
                                 (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                         if (pay2vo.getSaldoEmpresa() == 0)
                             contempresasaldo++;
                         pay2vo.setStoreDescription(storeDO.getStoreDescription());
                         //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                         /*
                         if (importe >= 
                             (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                             pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                             pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                         } else {
                             if (importe >= pay2vo.getSaldoEmpresa()) {
                                 pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                                 pay2vo.setPagoLimpieza(importe - 
                                                        pay2vo.getSaldoEmpresa());
                             } else {
                                 pay2vo.setPagoEmpresa(importe);
                                 pay2vo.setPagoLimpieza(0.00);
                             }
                             //--------------TERMINA REGLA NEGOCIO----------
                         }
                         */
                         pay2vo.setPagoEmpresa(importe);
                         //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                         //Valida si el pago ya ha sido anteriormente
                         pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                         if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                             totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                             iValidos ++;
                         }
                         fileList.add(pay2vo);
                     }
                }
                else{
                     pay2vo.setFolio(Long.parseLong(cuenta)); // guardo folio en vo
                     List regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio
                      if (regSaldo.size() == 0) // si No existe Saldo no existe el folio
                      {
                          foliosNoExisten++; //Aumento contador de folios inexistentes
                          foliosNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Folio: ["+cuenta+"]");
                          log.error("++++++Folio no Existe #" + cuenta + "+++++++");
                      }
                      else // Si existe entonces procedo a repartir el importe
                      {
                          pay2vo = 
                                  (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                          if (pay2vo.getSaldoEmpresa() == 0)
                              contempresasaldo++;
                          pay2vo.setStoreDescription(storeDO.getStoreDescription());
                          //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                          /*
                          if (importe >= 
                              (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                              pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                              pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                          } else {
                              if (importe >= pay2vo.getSaldoEmpresa()) {
                                  pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                                  pay2vo.setPagoLimpieza(importe - 
                                                         pay2vo.getSaldoEmpresa());
                              } else {
                                  pay2vo.setPagoEmpresa(importe);
                                  pay2vo.setPagoLimpieza(0.00);
                              }
                              //--------------TERMINA REGLA NEGOCIO----------
                          }
                          */
                          pay2vo.setPagoEmpresa(importe);
                          //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                          //Valida si el pago ya ha sido anteriormente
                          pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                          if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                              totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                              iValidos ++;
                          }
                          fileList.add(pay2vo);
                      }
                }
            }else{
                Payments2VO voTmp = new Payments2VO();
                voTmp.setStoreDescription(storeDO.getStoreDescription());
                voTmp.setPagoEmpresa(importe);
                voTmp.setStatusPagoCe(Constants.CE_PAGO_EXCEPCION);
                fileList.add(voTmp);
            }
        //}
            i++;
        }
        totalgeneral = totalempresa;//; + totallimpieza;
        if (cuentasNoExisten > 0){
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);
        }
        if (foliosNoExisten > 0){
            request.setAttribute("NoExisteFolio", String.valueOf(foliosNoExisten));
            request.setAttribute("NoExisteStrFolio", (Object)foliosNoExistenStr);
        }
        if (pagosNegativos > 0){
            request.setAttribute("PagoNegativo", String.valueOf(pagosNegativos));
            request.setAttribute("PagoNegativoStr", (Object)cuentasPagosNegativos);
        }
        
        String porIntegracion = "1";
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (contempresasaldo > (Double.parseDouble(porIntegracion) / 100) * (lineas.size()-contDR))// no consideramos las lineas que tienen el tipo de registro en DR, en teoria si existen nada mas serian 2
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        else
            sesion.setAttribute("cajaexterna.porintegracion", "NO");

        recibocobrado = fileList.size();
        sesion.setAttribute("Tienda", "");
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("recibovalido", Integer.toString(iValidos));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }
    
    public static void despliegaBanorteFU(String pathRead, String fileName, 
                                     CajaExternaForm cajaexterna, 
                                     HttpServletRequest request, Pager pager, 
                                     HttpSession sesion) throws SCAException, 
                                                                IOException {
        String sTmp;
        String cuenta;
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        Date dFecha = new Date();
        int recibocobrado = 0;
        int i = 0;
        int iValidos = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        int foliosNoExisten = 0;
        List foliosNoExistenStr = new ArrayList();
        double importe;
        double totalempresa = 0;
        //double totallimpieza = 0;
        double totalgeneral = 0;
        List fileList = new ArrayList();
        List lstore;
        List lineas = getCodigos(pathRead, fileName);
        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {

            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }

        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        while (i < lineas.size()-2) {//al final del archivo llega una linea en blanco, no la consideramos
            Payments2VO pay2vo = 
                new Payments2VO(); //genero vo a imprimir pantalla
            sTmp = (String)lineas.get(i+1); //obtengo linea de archivo
            importe = Double.parseDouble(sTmp.substring(53, 69))/ 100;
            String sMask="";
            sMask = sTmp.substring(96, 102);  //mascara de identificacion de un folio
            cuenta = sTmp.substring(102, 108); // Tomo la cuenta
            long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                 isCuenta=0;
             else
                 isCuenta=1;
            try {
                String tDate = sTmp.substring(251,259);
                dFecha = Constants.BANORTE_DATE_FORMAT_NVO.parse(tDate); //validamos que el formato de fecha sea corrects
            }
            catch (ParseException e) {
                log.error("ERROR FORMATO FECHA BANORTE");
            }
            //////////////////////////
             if(isCuenta==1){
                pay2vo.setCuenta(Long.parseLong(cuenta)); // guardo cuenta en vo
                List regSaldo = 
                    CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
    
                if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
                {
                    cuentasNoExisten++; //Aumento contador de cuentas inexistentes
                    cuentasNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Cuenta: ["+cuenta+"]");
                    log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
                }
    
                else // Si existe entonces procedo a repartir el importe
                {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    if (pay2vo.getSaldoEmpresa() == 0)
                        contempresasaldo++;
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                        pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                            pay2vo.setPagoLimpieza(importe - 
                                                   pay2vo.getSaldoEmpresa());
                        } else {
                            pay2vo.setPagoEmpresa(importe);
                            pay2vo.setPagoLimpieza(0.00);
                        }
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                    pay2vo.setPagoEmpresa(importe);
                    //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                    if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos ++;
                    }
                    fileList.add(pay2vo);
                }
             }else{//se trata de un folio
              pay2vo.setFolio(Long.parseLong(cuenta)); // guardo folio en vo
              List regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio
              
              if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
              {
                  foliosNoExisten++; //Aumento contador de folios inexistentes
                  foliosNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Folio: ["+cuenta+"]");
                  log.error("++++++Folio no Existe #" + cuenta + "+++++++");
              }
              
              else // Si existe entonces procedo a repartir el importe
              {
                  pay2vo = 
                          (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                  if (pay2vo.getSaldoEmpresa() == 0)
                      contempresasaldo++;
                  pay2vo.setStoreDescription(storeDO.getStoreDescription());
                  //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                  /*
                  if (importe >= 
                      (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                      pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                      pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                  } else {
                      if (importe >= pay2vo.getSaldoEmpresa()) {
                          pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                          pay2vo.setPagoLimpieza(importe - 
                                                 pay2vo.getSaldoEmpresa());
                      } else {
                          pay2vo.setPagoEmpresa(importe);
                          pay2vo.setPagoLimpieza(0.00);
                      }
                      //--------------TERMINA REGLA NEGOCIO----------
                  }
                  */
                  pay2vo.setPagoEmpresa(importe);
                  //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                  //Valida si el pago ya ha sido anteriormente
                  pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                  if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                      totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                      iValidos ++;
                  }
                  fileList.add(pay2vo);
              }
             }
            
            i++;
        }
        totalgeneral = totalempresa;//; + totallimpieza;
        if (cuentasNoExisten > 0){
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);     
        }
        if (foliosNoExisten > 0){
            request.setAttribute("NoExisteFolio", String.valueOf(foliosNoExisten));
            request.setAttribute("NoExisteStrFolio", (Object)foliosNoExistenStr);
        }
        String porIntegracion = "1"; 
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (contempresasaldo >
            (Double.parseDouble(porIntegracion) / 100) * (lineas.size() - 1))//al final del archivo llega una linea en blanco, no la consideramos
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        else
            sesion.setAttribute("cajaexterna.porintegracion", "NO");

        recibocobrado = fileList.size();
        sesion.setAttribute("Tienda", "");
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("recibovalido", Integer.toString(iValidos));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }
    
    public static void despliegaBanorte(String pathRead, String fileName, 
                                     CajaExternaForm cajaexterna, 
                                     HttpServletRequest request, Pager pager, 
                                     HttpSession sesion) throws SCAException, 
                                                                IOException {
        String sTmp;
        String cuenta;
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        Date dFecha = new Date();
        int recibocobrado = 0;
        int i = 0;
        int iValidos = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        int foliosNoExisten = 0;
        List foliosNoExistenStr = new ArrayList();
        double importe;
        double totalempresa = 0;
        //double totallimpieza = 0;
        double totalgeneral = 0;
        List fileList = new ArrayList();
        List lstore;
        List lineas = getCodigos(pathRead, fileName);
        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {

            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }

        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        while (i < lineas.size()-2) {//al final del archivo llega una linea en blanco, no la consideramos
            Payments2VO pay2vo = 
                new Payments2VO(); //genero vo a imprimir pantalla
            sTmp = (String)lineas.get(i+1); //obtengo linea de archivo
            importe = Double.parseDouble(sTmp.substring(49, 63))/ 100;
            String sMask="";
            sMask = sTmp.substring(69, 76);  //mascara de identificacion de un folio
            cuenta = sTmp.substring(76, 82); // Tomo la cuenta
            long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                 isCuenta=0;
             else
                 isCuenta=1;
            try {
                dFecha = Constants.BANORTE_DATE_FORMAT_NVO.parse(sTmp.substring(165,173)); //validamos que el formato de fecha sea corrects
            }
            catch (ParseException e) {
                log.error("ERROR FORMATO FECHA BANORTE");
            }
            //////////////////////////
             if(isCuenta==1){
                pay2vo.setCuenta(Long.parseLong(cuenta)); // guardo cuenta en vo
                List regSaldo = 
                    CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
    
                if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
                {
                    cuentasNoExisten++; //Aumento contador de cuentas inexistentes
                    cuentasNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Cuenta: ["+cuenta+"]");
                    log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
                }
    
                else // Si existe entonces procedo a repartir el importe
                {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    if (pay2vo.getSaldoEmpresa() == 0)
                        contempresasaldo++;
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                        pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                            pay2vo.setPagoLimpieza(importe - 
                                                   pay2vo.getSaldoEmpresa());
                        } else {
                            pay2vo.setPagoEmpresa(importe);
                            pay2vo.setPagoLimpieza(0.00);
                        }
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                    pay2vo.setPagoEmpresa(importe);
                    //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                    if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos ++;
                    }
                    fileList.add(pay2vo);
                }
             }else{//se trata de un folio
              pay2vo.setFolio(Long.parseLong(cuenta)); // guardo folio en vo
              List regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio
              
              if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
              {
                  foliosNoExisten++; //Aumento contador de folios inexistentes
                  foliosNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Folio: ["+cuenta+"]");
                  log.error("++++++Folio no Existe #" + cuenta + "+++++++");
              }
              
              else // Si existe entonces procedo a repartir el importe
              {
                  pay2vo = 
                          (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                  if (pay2vo.getSaldoEmpresa() == 0)
                      contempresasaldo++;
                  pay2vo.setStoreDescription(storeDO.getStoreDescription());
                  //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                  /*
                  if (importe >= 
                      (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                      pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                      pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                  } else {
                      if (importe >= pay2vo.getSaldoEmpresa()) {
                          pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                          pay2vo.setPagoLimpieza(importe - 
                                                 pay2vo.getSaldoEmpresa());
                      } else {
                          pay2vo.setPagoEmpresa(importe);
                          pay2vo.setPagoLimpieza(0.00);
                      }
                      //--------------TERMINA REGLA NEGOCIO----------
                  }
                  */
                  pay2vo.setPagoEmpresa(importe);
                  //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                  //Valida si el pago ya ha sido anteriormente
                  pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                  if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                      totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                      iValidos ++;
                  }
                  fileList.add(pay2vo);
              }
             }
            
            i++;
        }
        totalgeneral = totalempresa;//; + totallimpieza;
        if (cuentasNoExisten > 0){
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);     
        }
        if (foliosNoExisten > 0){
            request.setAttribute("NoExisteFolio", String.valueOf(foliosNoExisten));
            request.setAttribute("NoExisteStrFolio", (Object)foliosNoExistenStr);
        }
        String porIntegracion = "1"; 
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (contempresasaldo >
            (Double.parseDouble(porIntegracion) / 100) * (lineas.size() - 1))//al final del archivo llega una linea en blanco, no la consideramos
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        else
            sesion.setAttribute("cajaexterna.porintegracion", "NO");

        recibocobrado = fileList.size();
        sesion.setAttribute("Tienda", "");
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("recibovalido", Integer.toString(iValidos));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }
    
    public static void despliegaScotiaBank(String pathRead, String fileName, 
                                     CajaExternaForm cajaexterna, 
                                     HttpServletRequest request, Pager pager, 
                                     HttpSession sesion) throws SCAException, 
                                                                IOException {
        String sTmp;
        String cuenta;
        Date dFecha = new Date();
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        int recibocobrado = 0;
        int i = 1;
        int iValidos = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        int foliosNoExisten = 0;
        List foliosNoExistenStr = new ArrayList();
        
        double importe;
        double totalempresa = 0;
        //double totallimpieza = 0;
        double totalgeneral = 0;
        List fileList = new ArrayList();
        List lstore;
        List lineas = getCodigos(pathRead, fileName);
        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {

            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }

        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        while (i < lineas.size()-2) {//al final del archivo llega una linea en blanco, no la consideramos
            Payments2VO pay2vo = new Payments2VO(); //genero vo a imprimir pantalla
            String sMask="";
            sTmp = (String)lineas.get(i); //obtengo linea de archivo
            importe = Double.parseDouble(sTmp.substring(108,122)) / 100; // Tomo importe
            sMask = sTmp.substring(23, 30); //mascara de identificacion de un folio
            cuenta = sTmp.substring(30,36); // Tomo la cuenta
            long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                isCuenta=0;
            else
                isCuenta=1;
            try {
                dFecha = Constants.SCOTIABANK_DATE_FORMAT.parse(sTmp.substring(91,99)); //validamos que el formato de fecha sea correcto
            }
            catch (ParseException e) {
                log.error("ERROR FORMATO FECHA SCOTIABANK");
            }
            if(isCuenta==1){//es una cuenta
                pay2vo.setCuenta(Long.parseLong(cuenta)); // guardo cuenta en vo
                List regSaldo = CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
                if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
                {
                    cuentasNoExisten++; //Aumento contador de cuentas inexistentes
                     cuentasNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Cuenta: ["+cuenta+"]");
                    log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
                }
                else // Si existe entonces procedo a repartir el importe
                {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    if (pay2vo.getSaldoEmpresa() == 0)
                        contempresasaldo++;
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                        pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                            pay2vo.setPagoLimpieza(importe - 
                                                   pay2vo.getSaldoEmpresa());
                        } else {
                            pay2vo.setPagoEmpresa(importe);
                            pay2vo.setPagoLimpieza(0.00);
                        }
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                    pay2vo.setPagoEmpresa(importe);
                    //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                    if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos ++;
                    }
                    fileList.add(pay2vo);
                }
            }
            else{
                pay2vo.setFolio(Long.parseLong(cuenta)); // guardo folio en vo
                List regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio
                if (regSaldo.size() == 0) // si No existe Saldo no existe la cuenta
                {
                    foliosNoExisten++; //Aumento contador de cuentas inexistentes
                    foliosNoExistenStr.add("Línea de Archivo: "+"["+(i+1)+"]"+" Folio: ["+cuenta+"]");
                    log.error("++++++Folio no Existe #" + cuenta + "+++++++");
                }
                else // Si existe entonces procedo a repartir el importe
                {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    if (pay2vo.getSaldoEmpresa() == 0)
                        contempresasaldo++;
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                        pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                            pay2vo.setPagoLimpieza(importe - 
                                                   pay2vo.getSaldoEmpresa());
                        } else {
                            pay2vo.setPagoEmpresa(importe);
                            pay2vo.setPagoLimpieza(0.00);
                        }
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                    pay2vo.setPagoEmpresa(importe);
                    //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta,pay2vo.getFolReqType(),Long.parseLong(cuenta), cajaexterna.getStoreId(), importe, pay2vo.getSaldoEmpresa(), dFecha, null));
                    if(pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)){
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos ++;
                    }
                    fileList.add(pay2vo);
                }
            }
            i++;
        }
        totalgeneral = totalempresa;//; + totallimpieza;
        if (cuentasNoExisten > 0){
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);
        }
        if (foliosNoExisten > 0){
            request.setAttribute("NoExisteFolio", String.valueOf(foliosNoExisten));
            request.setAttribute("NoExisteStrFolio", (Object)foliosNoExistenStr);
        }
        String porIntegracion = "1";
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (contempresasaldo > 
            (Double.parseDouble(porIntegracion) / 100) * (lineas.size() - 3))//al final del archivo llega una linea en blanco, no la consideramos ni tampoco la primer linea
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        else
            sesion.setAttribute("cajaexterna.porintegracion", "NO");

        recibocobrado = fileList.size();
        sesion.setAttribute("Tienda", "");
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("recibovalido", Integer.toString(iValidos));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta función regresa una Lista de listas; en realidad la lista que regresa
     * solo tiene dos listas en ella; la primer lista es de PaysDO y la segunda
     * es de Payments2DO. La lista de PaysDO contiene los registros a insertar en
     * la tabla de Payments (Tabla de pagos de EMPRESA) y la de Payments2DO contiene
     * los registros a insertar en Payments2 (Pagos de limpieza). Estas listas se
     * forman con la información que se obtiene del archivo que se pasa como parametro.
     * Esta función trabaja solo con archivos que cumplen el formato de Soriana, es importante
     * que antes de utilizarla se haga la validación usando la función verificaArchivoSoriana.
     * @param fileName Nombre del archivo plano que cumple con formato Soriana
     * @param pathRead Path donde se encuentra el arhivo
     * @param cajaexterna Se necesita para obtener datos de la forma
     * @param request Se necesita para obtener la sesion.
     * @return Regresa una lista con dos objetos tipo lista dentro de esta.
     * @throws com.tecmty.SCAException Quien llama a las funciones decide que hacer con esta.
     * @throws IOException Igual con esta.
     */
    public static List getListsSoriana(String fileName, String pathRead, 
                                       CajaExternaForm cajaexterna, 
                                       HttpServletRequest request, 
                                       Date dNow) throws SCAException, 
                                                         IOException {
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String codigo;
        String cuenta;
        int i = 0;
        double importe;
        List fileList = new ArrayList();
        List lineas = getCodigos(pathRead, fileName);
        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        //Generamos dos do por linea 
        while (i < lineas.size()) {
            PaysDO dotmp = new PaysDO();
            Payments2DO dotmp2 = new Payments2DO();
            Payments2VO pay2vo = new Payments2VO(); //filtro
            UserSession user = 
                (UserSession)session.getAttribute("session.user");
            PayLocalizationsDO doPAYLOC = 
                (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
            sTmp = (String)lineas.get(i); //obtengo linea de archivo
            codigo = sTmp.substring(12, 34); // Tomo el puro código de barras
            importe = 
                    Double.parseDouble(codigo.substring(11, 21)) / 100; // Tomo importe
            cuenta = codigo.substring(3, 11); // Tomo la cuenta
            dotmp.setAccId(Long.parseLong(cuenta));
            dotmp.setPaylocId(doPAYLOC.getPaylocId());
            dotmp.setPayStatus(Constants.POR_APLICAR);
            dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            dotmp.setUserId(user.getUserId());
            dotmp.setPayDate(dNow);
            dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
            dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
            try {
                dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
            } catch (SQLException e) {
                log.error(e);
            }

            dotmp2.setAccId(Long.parseLong(cuenta));
            dotmp2.setPaymentDate(dNow);
            dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
            dotmp2.setPaymentStatus(Constants.POR_APLICAR);
            dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            dotmp2.setUserId(user.getUserId());
            dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
            try {
                dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
            } catch (SQLException e) {
                log.error(e);
            }

            pay2vo.setCuenta(Long.parseLong(cuenta));
            List regSaldo = 
                CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
            if (regSaldo.size() > 0) {
                pay2vo = 
                        (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                /*
                if (importe >= 
                    (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                    dotmp.setPayAmount(importe - pay2vo.getSaldoLimpieza());
                    dotmp2.setPaymentAmount(pay2vo.getSaldoLimpieza());
                } else {
                    if (importe >= pay2vo.getSaldoEmpresa()) {
                        dotmp.setPayAmount(pay2vo.getSaldoEmpresa());
                        dotmp2.setPaymentAmount(importe - 
                                                pay2vo.getSaldoEmpresa());
                    } else {
                        dotmp.setPayAmount(importe);
                        dotmp2.setPaymentAmount(0.00);
                    }

                    //--------------TERMINA REGLA NEGOCIO----------
                }
                */
                 dotmp.setPayAmount(importe);
            }
            if (dotmp.getPayAmount() != 0.00)
                paysDOList.add(dotmp);
            if (dotmp2.getPaymentAmount() != 0.00)
                payments2DOList.add(dotmp2);
            i++;
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }

    /**CREADO POR: SALVADOR MORENO
     * Esta función regresa una Lista de listas; en realidad la lista que regresa
     * solo tiene dos listas en ella; la primer lista es de PaysDO y la segunda
     * es de Payments2DO. La lista de PaysDO contiene los registros a insertar en
     * la tabla de Payments (Tabla de pagos de EMPRESA) y la de Payments2DO contiene
     * los registros a insertar en Payments2 (Pagos de limpieza). Estas listas se
     * forman con la información que se obtiene del archivo que se pasa como parametro.
     * Esta función trabaja solo con archivos que cumplen el formato de Oxxo, es importante
     * que antes de utilizarla se haga la validación usando la función verificaArchivoOxxo.
     * @param fileName Nombre del archivo plano que cumple con formato Oxxo
     * @param pathRead Path donde se encuentra el arhivo
     * @param cajaexterna Se necesita para obtener datos de la forma
     * @param request Se necesita para obtener la sesion.
     * @return Regresa una lista con dos objetos tipo lista dentro de esta.
     * @throws com.tecmty.SCAException Quien llama a las funciones decide que hacer con esta.
     * @throws IOException Igual con esta.
     */
    public static List getListsOxxo(String fileName, String pathRead, 
                                    CajaExternaForm cajaexterna, 
                                    HttpServletRequest request, 
                                    Date dNow) throws SCAException, 
                                                      IOException, Exception {
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String codigo;
        String cuenta;
        int i = 0;
        double importe;
        List fileList = new ArrayList();
        List lineas = getCodigos(pathRead, fileName);
        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        //Generamos dos do por linea 
        while (i < lineas.size() - 1) {
            PaysDO dotmp = new PaysDO();
            Payments2DO dotmp2 = new Payments2DO();
            Payments2VO pay2vo = new Payments2VO(); //filtro
            UserSession user = 
                (UserSession)session.getAttribute("session.user");
            sTmp = (String)lineas.get(i); //obtengo linea de archivo
            codigo = sTmp.substring(44, 50); // Tomo el puro código de barras
            //importe = Double.parseDouble(codigo.substring(11, 21)) / 100; // Tomo importe antes
            //log.debug("importeAntes->"+importe+"<-");
            importe = Double.parseDouble(sTmp.substring(96, 112)); // Tomo importe ahora
            //cuenta = codigo.substring(3, 11); // Tomo la cuenta
            cuenta = codigo.substring(0, 6); // Tomo la cuenta
            //Se cambio en la fecha de pago el dNow por la fecha del archivo 
            //dotmp.setPayDate(dNow);
            try {
                dotmp.setPayDate(Constants.HSBC_DATE_FORMAT.parse(sTmp.substring(29,37)));
            } catch (ParseException e) {
                throw new SCAException(e.getMessage());
            }
            dotmp2.setPaymentDate(dNow);
            dotmp.setAccId(Long.parseLong(cuenta));
            dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            dotmp.setPayAmount(importe);
            //Valida que no tenga pagos
            if(validaPagoDia(dotmp, null).equals(Constants.CE_PAGO_POR_CARGAR)){
                //FIXME Una vez validado el pago, se agrega la hora a la fecha
                String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                try {
                    Date dTmp = Constants.HSBC_DATEHOUR_FORMAT.parse(sTmp.substring(29,37) + sHourNow);
                    Date dPayment = new Timestamp( dTmp.getTime() );
                    //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                    Date dValidPayment = AplicaPagosMngr.validateHourPayment( Long.parseLong(cuenta), 0L, dPayment);
                    log.debug("Fecha a validar: " + dPayment);
                    log.debug("Fecha validada: " + dValidPayment);
                    dotmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                    //dotmp.setPayDate(Constants.HSBC_DATEHOUR_FORMAT.parse(sTmp.substring(29,37) + sHourNow));
                } catch (ParseException e) {
                    throw new SCAException(e.getMessage());
                }
                //FIXME Obtener el periodo actual de la cuenta
                dotmp.setCccPeriod( AplicaPagosMngr.getCurrentPeriod(Long.parseLong(cuenta), null) );
                dotmp.setPaylocId(doPAYLOC.getPaylocId());
                //dotmp.setPaylocId(1);
                dotmp.setPayStatus(Constants.POR_APLICAR);
                dotmp.setUserId(user.getUserId());
                dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
               
                dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
                try {
                    dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                dotmp2.setAccId(Long.parseLong(cuenta));
                dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                //dotmp2.setPaymentlocId(1);
                dotmp2.setPaymentStatus(Constants.POR_APLICAR);
                dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                dotmp2.setUserId(user.getUserId());
                dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
                /*
                try {
                    dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                */
                pay2vo.setCuenta(Long.parseLong(cuenta));
                List regSaldo = 
                    CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
                if (regSaldo.size() > 0) {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        dotmp.setPayAmount(importe - pay2vo.getSaldoLimpieza());
                        dotmp2.setPaymentAmount(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            dotmp.setPayAmount(pay2vo.getSaldoEmpresa());
                            dotmp2.setPaymentAmount(importe - 
                                                    pay2vo.getSaldoEmpresa());
                        } else {
                            dotmp.setPayAmount(importe);
                            dotmp2.setPaymentAmount(0.00);
                        }
    
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                if (dotmp.getPayAmount() != 0.00)
                    paysDOList.add(dotmp);
                if (dotmp2.getPaymentAmount() != 0.00)
                    payments2DOList.add(dotmp2);
                }
            }
            i++;
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }
    
    public static List getListsHSBC(String fileName, String pathRead, 
                                    CajaExternaForm cajaexterna, 
                                    HttpServletRequest request, 
                                    Date dNow) throws SCAException, 
                                                      IOException, Exception {
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String cuenta;
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        int i = 0;
        double importe;
        List fileList = new ArrayList();
        List lineas = getPCEF(pathRead, fileName);
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        //Generamos dos do por linea 
        while (i < lineas.size()) {//-2 si no queremos considerar las ultimas 2 lineas
            String tipoRegistro = "";
            tipoRegistro = (String)lineas.get(i);
            //tipoRegistro = tipoRegistro.substring(82,84);
            //if("CR".equals(tipoRegistro)){
                PaysDO dotmp = new PaysDO();
                Payments2DO dotmp2 = new Payments2DO();
                Payments2VO pay2vo = new Payments2VO(); //filtro
                UserSession user = 
                    (UserSession)session.getAttribute("session.user");
                sTmp = (String)lineas.get(i); //obtengo linea de archivo                
                 int iMonto = 50;
                 int fMonto  = sTmp.indexOf('"',iMonto);
                 importe = Double.parseDouble(sTmp.substring(iMonto, fMonto)) ;  // Tomo importe al parecer ya no es /100
                cuenta = sTmp.substring(34, 40); // Tomo la cuenta o folio
                 if(importe < 0.01){           
                     i++;
                     continue;               
                 }
                long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
                String sMask="";
                sMask = sTmp.substring(27, 34);  //mascara de identificacion de un folio
                if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                    isCuenta=0;
                else
                    isCuenta=1;
                //Si la cuenta es incorrecta
                if(isNumeric(cuenta)){ //-TODO //checar si truena aqui si no hay una cuenta numerica
                    //Se cambio la fecha dNow por la fecha del archivo
                    //dotmp.setPayDate(dNow);
                    try {
                        dotmp.setPayDate(Constants.HSBC_DATE_FORMAT2.parse(sTmp.substring(14,24))); //validamos que el formato de fecha sea correcto
                    }
                    catch (ParseException e) {
                        throw new SCAException (e.getMessage());
                    }
                    dotmp2.setPaymentDate(dNow);
                    if(isCuenta==1)
                        dotmp.setAccId(Long.parseLong(cuenta));
                    else
                        dotmp.setFolId(Long.parseLong(cuenta));
                    dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                    dotmp.setPayAmount(importe);
                    //Valida que no tenga pagos
                    if(validaPagoDia(dotmp, null).equals(Constants.CE_PAGO_POR_CARGAR)){
                        //FIXME Una vez validado el pago, se agrega la hora a la fecha
                        String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                        try {
                            Date dTmp = Constants.HSBC_DATEHOUR_FORMAT2.parse(sTmp.substring(14,24) + sHourNow);
                            Date dPayment = new Timestamp( dTmp.getTime() );
                            //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                            Date dValidPayment = AplicaPagosMngr.validateHourPayment( Long.parseLong(cuenta), 0L, dPayment);
                            log.debug("Fecha a validar: " + dPayment);
                            log.debug("Fecha validada: " + dValidPayment);
                            dotmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                            //dotmp.setPayDate(Constants.HSBC_DATEHOUR_FORMAT2.parse(sTmp.substring(14,24) + sHourNow));
                        } catch (ParseException e) {
                            throw new SCAException(e.getMessage());
                        }
                        //FIXME Obtener el periodo actual de la cuenta
                        dotmp.setCccPeriod( AplicaPagosMngr.getCurrentPeriod(Long.parseLong(cuenta), null) );
                        dotmp.setPaylocId(doPAYLOC.getPaylocId());
                        dotmp.setPayStatus(Constants.POR_APLICAR);
                        dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                        dotmp.setUserId(user.getUserId());
                        dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
                        dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
                        try {
                            dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                        } catch (SQLException e) {
                            log.error(e);
                        }
                        if(isCuenta==1)//la lista de payments2 no es utilizada
                            dotmp2.setAccId(Long.parseLong(cuenta));
                        //else
                        //    dotmp2.setFolId(Long.parseLong(cuenta));
                        dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                        // dotmp2.setPaymentlocId(1);
                        dotmp2.setPaymentStatus(Constants.POR_APLICAR);
                        dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                        dotmp2.setUserId(user.getUserId());
                        dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
                        /*
                        try {
                            dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                        } catch (SQLException e) {
                            log.error(e);
                        }
                        */
                         List regSaldo = new ArrayList();
                         if(isCuenta==1){
                             pay2vo.setCuenta(Long.parseLong(cuenta));
                             regSaldo = CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
                         }
                         else{
                             pay2vo.setFolio(Long.parseLong(cuenta));
                             regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio 
                         }
                         if (regSaldo.size() > 0) {
                             pay2vo = 
                                     (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                             //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                             /*
                             if (importe >= 
                                 (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                                 dotmp.setPayAmount(importe - pay2vo.getSaldoLimpieza());
                                 dotmp2.setPaymentAmount(pay2vo.getSaldoLimpieza());
                             } else {
                                 if (importe >= pay2vo.getSaldoEmpresa()) {
                                     dotmp.setPayAmount(pay2vo.getSaldoEmpresa());
                                     dotmp2.setPaymentAmount(importe - 
                                                             pay2vo.getSaldoEmpresa());
                                 } else {
                                     dotmp.setPayAmount(importe);
                                     dotmp2.setPaymentAmount(0.00);
                                 }
             
                                 //--------------TERMINA REGLA NEGOCIO----------
                             }
                             */
                              
                              if (dotmp.getPayAmount() != 0.00)
                                  paysDOList.add(dotmp);
                              if (dotmp2.getPaymentAmount() != 0.00)
                                  payments2DOList.add(dotmp2);
                         }
                    }
                }
            //}
        i++;
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }
    
    public static List getListsBanorte(String fileName, String pathRead, 
                                    CajaExternaForm cajaexterna, 
                                    HttpServletRequest request, 
                                    Date dNow) throws SCAException, 
                                                      IOException {
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String cuenta;
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        int i = 0;
        double importe;
        List fileList = new ArrayList();
        List lineas = getCodigos(pathRead, fileName);
        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        String fecha = null;
        
        //Generamos dos do por linea 
        while (i < lineas.size()-1) {//al final del archivo llega una linea en blanco, no la consideramos
            PaysDO dotmp = new PaysDO();
            Payments2DO dotmp2 = new Payments2DO();
            Payments2VO pay2vo = new Payments2VO(); //filtro
            UserSession user = 
                (UserSession)session.getAttribute("session.user");
            PayLocalizationsDO doPAYLOC = 
                (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
            sTmp = (String)lineas.get(i+1); //obtengo linea de archivo
            importe = Double.parseDouble(sTmp.substring(49, 63))/100; // Tomo importe ahora
            cuenta = sTmp.substring(76, 82); // Tomo la cuenta
            long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            String sMask="";
            sMask = sTmp.substring(70, 77);  //mascara de identificacion de un folio
            cuenta = sTmp.substring(76, 82); // Tomo la cuenta
            if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                isCuenta=0;
            else
                isCuenta=1;
            //Se cambio la fecha dNow por la fecha del archivo
            //dotmp.setPayDate(dNow);
            try {
                dotmp.setPayDate(Constants.BANORTE_DATE_FORMAT_NVO.parse(sTmp.substring(165,173))); //validamos que el formato de fecha sea correcto
            }
            catch (ParseException e) {
                throw new SCAException (e.getMessage());
            }
            dotmp2.setPaymentDate(dNow);
            if(isCuenta==1)
                dotmp.setAccId(Long.parseLong(cuenta));
            else
                dotmp.setFolId(Long.parseLong(cuenta));
            dotmp.setPayAmount(importe);
            dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            //Valida que no tenga pagos
            if(validaPagoDia(dotmp, null).equals(Constants.CE_PAGO_POR_CARGAR)){
                dotmp.setPaylocId(doPAYLOC.getPaylocId());
                dotmp.setPayStatus(Constants.POR_APLICAR);
                dotmp.setUserId(user.getUserId());
                dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
                dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
                try {
                    dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                if(isCuenta==1)//la lista de payments2 y el objeto dotmp2 no es utilizada
                    dotmp2.setAccId(Long.parseLong(cuenta));
                //else
                //  dotmp2.setFolId(Long.parseLong(cuenta));
                dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                //dotmp2.setPaymentlocId(1);
                dotmp2.setPaymentStatus(Constants.POR_APLICAR);
                dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                dotmp2.setUserId(user.getUserId());
                dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
                /*
                try {
                    dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                */
                List regSaldo = new ArrayList();
                if(isCuenta==1){
                    pay2vo.setCuenta(Long.parseLong(cuenta));
                    regSaldo = CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
                }
                else{
                    pay2vo.setFolio(Long.parseLong(cuenta));
                    regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio 
                }
                
                if (regSaldo.size() > 0) {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        dotmp.setPayAmount(importe - pay2vo.getSaldoLimpieza());
                        dotmp2.setPaymentAmount(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            dotmp.setPayAmount(pay2vo.getSaldoEmpresa());
                            dotmp2.setPaymentAmount(importe - 
                                                    pay2vo.getSaldoEmpresa());
                        } else {
                            dotmp.setPayAmount(importe);
                            dotmp2.setPaymentAmount(0.00);
                        }
    
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                     if (dotmp.getPayAmount() != 0.00)
                         paysDOList.add(dotmp);
                     if (dotmp2.getPaymentAmount() != 0.00)
                         payments2DOList.add(dotmp2);
                }
                
            }
            i++;
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }
    
    public static List getListsBanorteFU(String fileName, String pathRead, 
                                    CajaExternaForm cajaexterna, 
                                    HttpServletRequest request, 
                                    Date dNow) throws SCAException, 
                                                      IOException, Exception {
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String cuenta;
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        int i = 0;
        double importe;
        List fileList = new ArrayList();
        List lineas = getCodigos(pathRead, fileName);
        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        String fecha = null;
        
        //Generamos dos do por linea 
        while (i < lineas.size()-2) {//al final del archivo llega una linea en blanco, no la consideramos
            PaysDO dotmp = new PaysDO();
            Payments2DO dotmp2 = new Payments2DO();
            Payments2VO pay2vo = new Payments2VO(); //filtro
            UserSession user = 
                (UserSession)session.getAttribute("session.user");
            PayLocalizationsDO doPAYLOC = 
                (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
            sTmp = (String)lineas.get(i+1); //obtengo linea de archivo
            importe = Double.parseDouble(sTmp.substring(54, 69))/100; // Tomo importe ahora
            cuenta = sTmp.substring(102, 108); // Tomo la cuenta
            long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            String sMask="";
            sMask = sTmp.substring(96, 102);  //mascara de identificacion de un folio
            cuenta = sTmp.substring(102, 108); // Tomo la cuenta
            if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                isCuenta=0;
            else
                isCuenta=1;
            //Se cambio la fecha dNow por la fecha del archivo
            //dotmp.setPayDate(dNow);
            try {
                dotmp.setPayDate(Constants.BANORTE_DATE_FORMAT_NVO.parse(sTmp.substring(251,259))); //validamos que el formato de fecha sea correcto
            }
            catch (ParseException e) {
                throw new SCAException (e.getMessage());
            }
            dotmp2.setPaymentDate(dNow);
            if(isCuenta==1)
                dotmp.setAccId(Long.parseLong(cuenta));
            else
                dotmp.setFolId(Long.parseLong(cuenta));
            dotmp.setPayAmount(importe);
            dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            //Valida que no tenga pagos
            if(validaPagoDia(dotmp, null).equals(Constants.CE_PAGO_POR_CARGAR)){
                //FIXME Una vez validado el pago, se agrega la hora a la fecha
                String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                try {
                    Date dTmp = Constants.BANORTE_DATEHOUR_FORMAT_NVO.parse(sTmp.substring(251,259) + sHourNow);
                    Date dPayment = new Timestamp( dTmp.getTime() );
                    //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                    Date dValidPayment = AplicaPagosMngr.validateHourPayment( Long.parseLong(cuenta), 0L, dPayment);
                    log.debug("Fecha a validar: " + dPayment);
                    log.debug("Fecha validada: " + dValidPayment);
                    dotmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                    //dotmp.setPayDate(Constants.BANORTE_DATEHOUR_FORMAT_NVO.parse(sTmp.substring(251,259) + sHourNow));
                } catch (ParseException e) {
                    throw new SCAException(e.getMessage());
                }
                //FIXME Obtener el periodo actual de la cuenta
                dotmp.setCccPeriod( AplicaPagosMngr.getCurrentPeriod(Long.parseLong(cuenta), null) );
                dotmp.setPaylocId(doPAYLOC.getPaylocId());
                dotmp.setPayStatus(Constants.POR_APLICAR);
                dotmp.setUserId(user.getUserId());
                dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
                dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
                try {
                    dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                if(isCuenta==1)//la lista de payments2 y el objeto dotmp2 no es utilizada
                    dotmp2.setAccId(Long.parseLong(cuenta));
                //else
                //  dotmp2.setFolId(Long.parseLong(cuenta));
                dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                //dotmp2.setPaymentlocId(1);
                dotmp2.setPaymentStatus(Constants.POR_APLICAR);
                dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                dotmp2.setUserId(user.getUserId());
                dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
                /*
                try {
                    dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                */
                List regSaldo = new ArrayList();
                if(isCuenta==1){
                    pay2vo.setCuenta(Long.parseLong(cuenta));
                    regSaldo = CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
                }
                else{
                    pay2vo.setFolio(Long.parseLong(cuenta));
                    regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio 
                }
                
                if (regSaldo.size() > 0) {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        dotmp.setPayAmount(importe - pay2vo.getSaldoLimpieza());
                        dotmp2.setPaymentAmount(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            dotmp.setPayAmount(pay2vo.getSaldoEmpresa());
                            dotmp2.setPaymentAmount(importe - 
                                                    pay2vo.getSaldoEmpresa());
                        } else {
                            dotmp.setPayAmount(importe);
                            dotmp2.setPaymentAmount(0.00);
                        }
    
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                     if (dotmp.getPayAmount() != 0.00)
                         paysDOList.add(dotmp);
                     if (dotmp2.getPaymentAmount() != 0.00)
                         payments2DOList.add(dotmp2);
                }
                
            }
            i++;
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }
    
    public static List getListsScotiaBank(String fileName, String pathRead, 
                                    CajaExternaForm cajaexterna, 
                                    HttpServletRequest request, 
                                    Date dNow) throws SCAException, 
                                                      IOException, Exception{
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String cuenta;        
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        int i = 1;
        double importe;
        List fileList = new ArrayList();
        List lineas = getCodigos(pathRead, fileName);
        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        //Generamos dos do por linea 
        while (i < lineas.size() -2 ) {//al final del archivo llega una linea en blanco, no la consideramos
            PaysDO dotmp = new PaysDO();
            Payments2DO dotmp2 = new Payments2DO();
            Payments2VO pay2vo = new Payments2VO(); //filtro
            UserSession user = 
                (UserSession)session.getAttribute("session.user");
            PayLocalizationsDO doPAYLOC = 
                (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
            sTmp = (String)lineas.get(i); //obtengo linea de archivo
            importe = Double.parseDouble(sTmp.substring(108,122)) / 100; // Tomo importe
            long isCuenta=0; //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            String sMask="";
            sMask = sTmp.substring(23, 30);  //mascara de identificacion de un folio
            cuenta = sTmp.substring(30,36); // Tomo la cuenta
            if(sMask.equals(sMaskFolio))//si son iguales, se trata de un folio
                isCuenta=0;
            else
                isCuenta=1;
            //Se cambio la fecha dNow por la fecha del archivo
            //dotmp.setPayDate(dNow);
            try {
                dotmp.setPayDate(Constants.SCOTIABANK_DATE_FORMAT.parse(sTmp.substring(91,99))); //validamos que el formato de fecha sea correcto
            }
            catch (ParseException e) {
                throw new SCAException (e.getMessage());
            }
            dotmp2.setPaymentDate(dNow);
            if(isCuenta==1)
                dotmp.setAccId(Long.parseLong(cuenta));
            else
                dotmp.setFolId(Long.parseLong(cuenta));
            dotmp.setPayAmount(importe);
            dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            //Valida que no tenga pagos
            if(validaPagoDia(dotmp, null).equals(Constants.CE_PAGO_POR_CARGAR)){
                //FIXME Una vez validado el pago, se agrega la hora a la fecha
                String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                try {
                    Date dTmp = Constants.SCOTIABANK_DATEHOUR_FORMAT.parse(sTmp.substring(91,99) + sHourNow);
                    Date dPayment = new Timestamp( dTmp.getTime() );
                    //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                    Date dValidPayment = AplicaPagosMngr.validateHourPayment( Long.parseLong(cuenta), 0L, dPayment);
                    log.debug("Fecha a validar: " + dPayment);
                    log.debug("Fecha validada: " + dValidPayment);
                    dotmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                    //dotmp.setPayDate(Constants.SCOTIABANK_DATEHOUR_FORMAT.parse(sTmp.substring(91,99) + sHourNow));
                } catch (ParseException e) {
                    throw new SCAException(e.getMessage());
                }
                //FIXME Obtener el periodo actual de la cuenta
                dotmp.setCccPeriod( AplicaPagosMngr.getCurrentPeriod(Long.parseLong(cuenta), null) );
                dotmp.setPaylocId(doPAYLOC.getPaylocId());
                dotmp.setPayStatus(Constants.POR_APLICAR);
                dotmp.setUserId(user.getUserId());
                dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
                dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
                try {
                    dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                if(isCuenta==1)//la lista de payments2 no es utilizada
                    dotmp2.setAccId(Long.parseLong(cuenta));
               //else
               //    dotmp2.setFolId(Long.parseLong(cuenta));
                dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                //dotmp2.setPaymentlocId(1);
                dotmp2.setPaymentStatus(Constants.POR_APLICAR);
                dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                dotmp2.setUserId(user.getUserId());
                dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
                /*
                try {
                    dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                */
                List regSaldo = new ArrayList();
                if(isCuenta==1){
                    pay2vo.setCuenta(Long.parseLong(cuenta));
                    regSaldo = CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuenta 
                }
                else{
                    pay2vo.setFolio(Long.parseLong(cuenta));
                    regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo); // Busco Saldos de folio
                }
                if (regSaldo.size() > 0) {
                    pay2vo = 
                            (Payments2VO)regSaldo.get(0); // Guardo saldos de cuenta en vo
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >= 
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        dotmp.setPayAmount(importe - pay2vo.getSaldoLimpieza());
                        dotmp2.setPaymentAmount(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            dotmp.setPayAmount(pay2vo.getSaldoEmpresa());
                            dotmp2.setPaymentAmount(importe - 
                                                    pay2vo.getSaldoEmpresa());
                        } else {
                            dotmp.setPayAmount(importe);
                            dotmp2.setPaymentAmount(0.00);
                        }
    
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                    if (dotmp.getPayAmount() != 0.00)
                        paysDOList.add(dotmp);
                    if (dotmp2.getPaymentAmount() != 0.00)
                        payments2DOList.add(dotmp2);
                }
            }
            i++;
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }
    
    /**CREADO POR: SALVADOR MORENO
     * Función que pasa un arhivo de un path a otro
     * @param strPath Path completo del archivo a cambiar de lugar
     * @param dstPath Path destino del archivo
     * @throws IOException Excepciones de lectura/escritura a manejar por usuario de función
     */
    public static void filesCopyDelete(String strPath, 
                                       String dstPath) throws IOException {

        File src = new File(strPath);
        File dest = new File(dstPath);

        InputStream in = new FileInputStream(src);
        OutputStream out = new FileOutputStream(dest);

        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = in.read(buffer)) >= 0) {

            out.write(buffer, 0, bytesRead);
        }
        out.close();
        in.close();
        src.delete();
    }
    
    public static void filesCopyNotDelete(String strPath, 
                                       String dstPath) throws IOException {
        File src = new File(strPath);
        File dest = new File(dstPath);

        InputStream in = new FileInputStream(src);
        OutputStream out = new FileOutputStream(dest);

        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = in.read(buffer)) >= 0) {

            out.write(buffer, 0, bytesRead);
        }
        out.close();
        in.close();
    }

    /** CREADO POR: SALVADOR MORENO
     * Función que regresa una lista de renglones leidos de un archivo plano
     * @param pathRead El path donde se encuentra el archivo (sin el nombre de este)
     * @param fileName El nombre del archivo
     * @return Lista de renglones.
     * @throws IOException
     */
    public static List getCodigos(String pathRead, 
                                   String fileName) throws IOException {
        String sTmp;
        File archivoCargado = new File(pathRead + fileName);
        BufferedReader entrada = 
            new BufferedReader(new FileReader(archivoCargado));
        List lineas = new ArrayList();
        // Guardo en el ArrayList lineas todas los renglones leidos del archivo
        while ((sTmp = entrada.readLine()) != null) {
            lineas.add(sTmp);
        }
        entrada.close();
        return lineas;
    }
    
    //GET PAGOS CAJA EXTERNA FILE HSBC
    public static List getPCEF(String pathRead, 
                                   String fileName) throws IOException {
        String sTmp;
        File archivoCargado = new File(pathRead + fileName);
        BufferedReader entrada = 
            new BufferedReader(new FileReader(archivoCargado));
        List lineas = new ArrayList();
        // Guardo en el ArrayList lineas todas los renglones leidos del archivo
        while ((sTmp = entrada.readLine()) != null) {
            if(isNumeric(sTmp.substring(27,41)))
            lineas.add(sTmp);
        }
        entrada.close();
        return lineas;
    }

    /**CREADO POR: SALVADOR MORENO
     * Función que recibe una lista de Pagos, y una conección, la lista debe se de PaysDO
     * Se hace el update en la tabla correspindiente de todos los pagos que se reciben.
     * @param listPays Lista de PaysDO
     * @param conGlobal Coneccion a base de datos que esten usando en transacción
     * @throws com.tecmty.SCAException La excepciones las debe manejar usuario de función.
     */
    public static void updatePayments(List listPays, 
                                      Connection conGlobal) throws SCAException {
        try {
            for (Iterator i = listPays.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof PaysDO) {
                    PaysDO doTmp = (PaysDO)obj;
                    PaysDO doPay = new PaysDO();
                    doPay.setPayAmountApplied(doTmp.getPayAmountApplied());
                    doPay.setPayStatus(doTmp.getPayStatus());
                    doPay.setPayDate(doTmp.getPayDate());
                    PaysDO doFilter = new PaysDO();
                    doFilter.setPayId(doTmp.getPayId());
                    PaysDAO.update(doPay, doFilter, conGlobal);
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    /*
    public static void insertPayments2(List listPaysLimpieza, 
                                       Connection conGlobal) throws SCAException {
        try {
            for (Iterator i = listPaysLimpieza.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                if (obj instanceof Payments2DO) {
                    Payments2DO doPay = (Payments2DO)obj;
                    Payments2DAO.insert(doPay, conGlobal);
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    */

    public static void insertPayments(HashMap masterMap, List listPays, 
                                      Connection conGlobal) throws SCAException {

        long acc = 0L;
        long fol = 0L;
        try {
            for (Iterator i = listPays.iterator(); i.hasNext(); ) {
                Object obj = i.next();
                long paymentMasterId = 0;
                if (obj instanceof PaysDO) {
                    PaysDO doPay = (PaysDO)obj;
                    
                    acc = doPay.getAccId();
                    fol = doPay.getFolId();
                    PaysDAO.insert(doPay, conGlobal);
                    if (masterMap.get(new Long(doPay.getAccId())) == null)
                        paymentMasterId = 
                                AplicaPagosMngr.getSecuenciaPagMaster(null);
                    else//en teoria nunca entrara aqui, nunca entra al ciclo donde se llena masterMap
                        paymentMasterId = 
                                ((Long)masterMap.get(new Long(doPay.getAccId()))).longValue();
                    PaymentMasterDO doPayMaster = new PaymentMasterDO();
                    doPayMaster.setPaymentMasterId(paymentMasterId);
                    doPayMaster.setPaymentId(doPay.getPayId());
                    PaymentMasterDAO.insert(doPayMaster, conGlobal);
                }
            }
        } catch (SQLException e) {
            if(acc>0)
                log.debug("Cuenta: " + acc);
            else
                log.debug("Folio: " + fol);
            throw new SCAException(e);
        }
    }
    private static final String INSERT_LEGAL_LOG = 
        "INSERT INTO LEGAL_LOG (ACC_ID, CACT_ID_OLD, LDEPT_ID_OLD, COMMENTS_OLD, OPERATION, LAST_UPDATE_DATETIME, " + 
        "LAST_UPDATE_USER, DUE_MONTHS, TOTAL_DUE ) VALUES ";

    private static final String ACC_TOTAL_DUE_ALL = 
        "SELECT NVL(TOTAL_AMOUNT,0) + NVL(TOTAL_AMOUNT_TAX,0) AS DUE FROM TOTAL_DUE_ALL_SYSTEM1 WHERE ACC_ID = ?";
    private static final String SQL_DELETE_LEGAL = 
        "SELECT CACT_ID, LDEPT_ID, COMMENTS FROM LEGAL WHERE ACC_ID = ? ";

    /**
     * Daniel Gonzalez
     *  
     * Función que lleva a cabo la acción de quitar de Jurídico una cuenta.
     * Elimina el registro de la cuenta de la tabla LEGAL e inserta en la tabla LEGAL_LOG un registro histórico.
     * 
     * @param accId cuenta a verificar
     * @param userId usuario que esta realizando acciones en Caja Externa
     * @param con conexion utilizada
     * @throws SQLException Lanza una excepción en caso de error en la lógica
     */
    public static void CajaExternaRemoveofLegal(long accId, String userId, 
                                                Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        LegalDO doTmp = new LegalDO();
        LegalDO doTmpInactivar = new LegalDO();
        LegalDO doFilter = new LegalDO();
        doTmp.setAccId(accId);
        if (((Double)((HashMap)DataAccessObject.select(ACC_TOTAL_DUE_ALL, 
                                                       lParams, con, 
                                                       new ConnectorVO()).get(0)).get("DUE")).doubleValue() == 
            0) { //Verifica si la cuenta esta en cero          
            long lCactId = 0;
            long lLdeptId = 0;
            String sComments = "";
            for (Iterator i = 
                 DataAccessObject.select(SQL_DELETE_LEGAL, lParams, con, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                HashMap legal = (HashMap)i.next();
                lCactId = ((Double)legal.get("CACT_ID")).longValue();
                lLdeptId = ((Double)legal.get("LDEPT_ID")).longValue();
                sComments = String.valueOf(legal.get("COMMENTS"));
            }
            Date dNow = new Timestamp(System.currentTimeMillis());
            String sSQL = INSERT_LEGAL_LOG + "(?,";
            if (lCactId > 0 || lCactId != 0) {
                lParams.add(new Long(lCactId));
                sSQL += "?,";
            } else
                sSQL += "NULL,";
            if (lLdeptId > 0 || lLdeptId != 0) {
                lParams.add(new Long(lLdeptId));
                sSQL += "?,";
            } else
                sSQL += "NULL,";
            if (sComments != null && !"".equals(sComments)) {
                lParams.add(sComments);
                sSQL += "?,";
            } else
                sSQL += "NULL,";
            sSQL += "?,?,?,?,?)";

            lParams.add(Constants.OPERATION_BD_DELETE);
            lParams.add(dNow);
            lParams.add(userId);
            lParams.add(new Long(doTmp.getDueMonths()));
            lParams.add(new Double(doTmp.getTotalDue()));
            DataAccessObject.executeUpdate(sSQL, lParams, con, 
                                           new ConnectorVO());
            //LegalDAO.delete(doTmp, con); //Para borrar en la tabla LEGAL
            //Inactivar cuenta Juridico //Inicio// Se inactivara la cuenta en lugar de borarla cambio de definicion
            doFilter.setAccId(accId);
            doFilter.setStatus(Constants.ACTIV);
            doTmpInactivar.setStatus(Constants.INACTIV);
            doTmpInactivar.setLastUpdateUser(userId);
            doTmpInactivar.setLastUpdateDateTime(dNow);
            doTmpInactivar.setDeleteDatatime(dNow);
            try {
                LegalDAO.update(doTmpInactivar, doFilter, con);
            } catch (Exception e) {
                log.debug(e);
            }
            //Inactivar cuenta Juridico //Fin// Se inactivara la cuenta en lugar de borarla cambio de definicion
        }
    }

    private static final String GET_PORCENTAJE_INTEGRACION_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'POR_INT_ARC_CAJA_EXT'";

    public static String getPorcentajeIntegracion() throws SQLException {

        List lTmp = 
            DataAccessObject.select(GET_PORCENTAJE_INTEGRACION_SQL, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }


    private static final String GET_FILE_VALIDATION_STATUS = 
        "SELECT FILE_STATUS FROM FILE_VALIDATION WHERE FILE_NAME = ? ";


    public static String getFileStatus(String fileName) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(fileName));
        List lTmp = 
            DataAccessObject.select(GET_FILE_VALIDATION_STATUS, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("FILE_STATUS");
        } else
            return null;
    }

    /**CREADO POR: MIGUEL AGUILAR
     * Función que valida que un archivo OXXO no contenga una o mas cuentas mas de una vez.
     * 
     * @param fileName Nombre del archivo plano que cumple con formato Oxxo
     * @param pathRead Path donde se encuentra el arhivo
     * @return Regresa true o false en caso de ser valido o no.
     * @throws com.tecmty.SCAException Quien llama a las funciones decide que hacer con esta.
     * @throws IOException Igual con esta.
     */
    public static boolean validaNoRepetidosOxxo(String fileName, 
                                                String pathRead, List lCuentasRepetidas) throws SCAException, 
                                                                        IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = "";
        List lExVal = new ArrayList();
        //List lAccDobles = new ArrayList();
        //List lListPayments2DO = new ArrayList();
        //List lApplyPayments2DO = new ArrayList();
        for (int i = 0; i < lineas.size() - 1; i++) {
            List lAccVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                for (int j = i + 1; j < lineas.size() - 1; j++) {
                    /*if (((String)lineas.get(i)).substring(47, 
                                                          55).equals(((String)lineas.get(j)).substring(47, 
                                                                                                       55)))*/
                    if (((String)lineas.get(i)).substring(44, 
                                                          50).equals(((String)lineas.get(j)).substring(44, 
                                                                                                       50))) 
                                                                                                       {
                        lAccVal.add(lineas.get(j));
                        lExVal.add(new Integer(j));
                    }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    //sRet += ((String)lineas.get(i)).substring(47, 55) + "<br>";
                    // sRet += " <br> "+((String)lineas.get(i)).substring(44, 50); 
                    sRet += ((String)lineas.get(i)).substring(44, 50) + "<br>";
                     
                }
                /*
                else{
                    lApplyPayments2DO.add(lineas.get(i));
                }
                */
            }
            /*
            if(i == lineas.size()-1)
                lApplyPayments2DO.add(lineas.get(i));
            */
        }
        if (!"".equals(sRet)) {
            try {
                sendMail(sRet, fileName);
                log.debug("sRet->"+sRet+"<-");
                lCuentasRepetidas.add(sRet);
                return false;
            } catch (Exception e) {
                throw new SCAException(e);
            }
        }
        return true;
    }
    
    public static boolean validaNoRepetidosHSBC(String fileName, 
                                                String pathRead,List lCuentasRepetidas,List lFoliosRepetidos) throws SCAException, 
                                                                        IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = ""; String sRetFolios = "";  List lExVal = new ArrayList();
        //List lAccDobles = new ArrayList();
        //List lListPayments2DO = new ArrayList();
        //List lApplyPayments2DO = new ArrayList();
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        for (int i = 0; i < lineas.size(); i++) {//-2 si no queremos considerar los ultimos 2 registros
            List lAccVal = new ArrayList();
            List lFolVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                for (int j = i + 1; j < lineas.size(); j++) {//-2 si no queremos considerar los ultimos 2 registros
                    //if ((((String)lineas.get(i)).substring(82,84)).equals("CR")) {//comentamos este if si queremos no tomar en cuenta las ultimas 2 lineas ESTA LIENA YA NO VA
                        if(isNumeric(((String)lineas.get(i)).substring(34,40))){ //validamos de que sea numerica la cuenta 
                            if (
                                (//para cuentas repetidas
                                  ((String)lineas.get(i)).substring(34, 40).equals(((String)lineas.get(j)).substring(34, 40))
                                  &&(!sMaskFolio.equals(((String)lineas.get(i)).substring(27, 34)) && !sMaskFolio.equals(((String)lineas.get(j)).substring(27, 34)))
                                  //&&(!AclaracionesMngr.getCadenaFolio().equals(((String)lineas.get(i)).substring(125, 132)))
                                )
                               ) {
                                lAccVal.add(lineas.get(j));
                                lExVal.add(new Integer(j));
                            }
                            if (
                                (//para folios repetidos
                                  ((String)lineas.get(i)).substring(34, 40).equals(((String)lineas.get(j)).substring(34, 40))
                                  //&&(!AclaracionesMngr.getCadenaFolio().equals(((String)lineas.get(i)).substring(125, 132)) && !AclaracionesMngr.getCadenaFolio().equals(((String)lineas.get(j)).substring(125, 132)))
                                  &&(sMaskFolio.equals(((String)lineas.get(i)).substring(27, 34)) && sMaskFolio.equals(((String)lineas.get(j)).substring(27, 34)))
                                )
                               ) {
                                lFolVal.add(lineas.get(j));
                                lExVal.add(new Integer(j));
                            }                            
                            
                        }
                   // }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRet += ((String)lineas.get(i)).substring(34, 40) + "<br>";
                }
                if (lFolVal.size() > 0) {
                    lFolVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRetFolios += ((String)lineas.get(i)).substring(34, 40) + "<br>";
                }
                /*
                else{
                    lApplyPayments2DO.add(lineas.get(i));
                }
                */
            }
            /*
            if(i == lineas.size()-1)
                lApplyPayments2DO.add(lineas.get(i));
            */
        }
        if (!"".equals(sRet) || !"".equals(sRetFolios)) {
            try {
                sendMail(sRet, fileName);
                if(!"".equals(sRet))
                    lCuentasRepetidas.add(sRet);
                if(!"".equals(sRetFolios))
                    lFoliosRepetidos.add(sRetFolios);
                return false;
            } catch (Exception e) {
                throw new SCAException(e);
            }
        }
        return true;
    }
    
    public static boolean validaNoRepetidosBanorte(String fileName, 
                                                String pathRead,List lCuentasRepetidas,List lFoliosRepetidos) throws SCAException, 
                                                                        IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = ""; String sRetFolios = ""; List lExVal = new ArrayList();
        String sMaskFolio=""; 
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        for (int i = 0; i < lineas.size()-2; i++) {//al final del archivo llega una linea en blanco, no la consideramos
            List lAccVal = new ArrayList();
            List lFolVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                for (int j = i + 1; j < lineas.size()-1; j++) {//al final del archivo llega una linea en blanco, no la consideramos
                        if(isNumeric(((String)lineas.get(i+1)).substring(76,82))){ //validamos de que sea numerica la cuenta
                            if (
                                (//para cuentas repetidas
                                 ((String)lineas.get(i+1)).substring(76, 82).equals(((String)lineas.get(j+1)).substring(76, 82))
                                 &&(!sMaskFolio.equals(((String)lineas.get(i+1)).substring(70, 77)) && !sMaskFolio.equals(((String)lineas.get(j+1)).substring(70, 77)))
                                  //&&(!AclaracionesMngr.getCadenaFolio().equals(((String)lineas.get(i)).substring(125, 132)))
                                )
                               ){
                                lAccVal.add(lineas.get(j+1));
                                lExVal.add(new Integer(j+1));
                            }
                            if(
                                (
                                  ((String)lineas.get(i+1)).substring(76, 82).equals(((String)lineas.get(j+1)).substring(76, 82))
                                  &&(sMaskFolio.equals(((String)lineas.get(i+1)).substring(70, 77)) && sMaskFolio.equals(((String)lineas.get(j+1)).substring(70, 77)))
                                )
                            ){
                                lFolVal.add(lineas.get(j+1));
                                lExVal.add(new Integer(j+1));
                            }
                        }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i+1));
                    lExVal.add(new Integer(i+1));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRet += ((String)lineas.get(i+1)).substring(76, 82) + "<br>";
                }
                if (lFolVal.size() > 0) {
                    lFolVal.add(0, lineas.get(i+1));
                    lExVal.add(new Integer(i+1));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRetFolios += ((String)lineas.get(i+1)).substring(76, 82) + "<br>";
                }
                /*
                else{
                    lApplyPayments2DO.add(lineas.get(i));
                }
                */
            }
            /*
            if(i == lineas.size()-1)
                lApplyPayments2DO.add(lineas.get(i));
            */
        }
       if (!"".equals(sRet) || !"".equals(sRetFolios)) {
             try {
                 //sendMail(sRet, fileName);
                 if(!"".equals(sRet))
                     lCuentasRepetidas.add(sRet);
                 if(!"".equals(sRetFolios))
                     lFoliosRepetidos.add(sRetFolios);
                 return false;
             } catch (Exception e) {
                 throw new SCAException(e);
             }
        }
        return true;
    }
    
    
    public static boolean validaNoRepetidosBanorteFU(String fileName, 
                                                String pathRead,List lCuentasRepetidas,List lFoliosRepetidos) throws SCAException, 
                                                                        IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = ""; String sRetFolios = ""; List lExVal = new ArrayList();
        String sMaskFolio=""; 
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        for (int i = 0; i < lineas.size()-2; i++) {//al final del archivo llega una linea en blanco, no la consideramos
            List lAccVal = new ArrayList();
            List lFolVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                for (int j = i + 1; j < lineas.size()-2; j++) {//al final del archivo llega una linea en blanco, no la consideramos
                        String sTmp = ((String)lineas.get(j+1)).substring(102,108);
                        log.info(sTmp);
                        if(isNumeric(((String)lineas.get(i+1)).substring(102,108))){ //validamos de que sea numerica la cuenta
                            if (
                                (//para cuentas repetidas
                                 ((String)lineas.get(i+1)).substring(102, 108).equals(((String)lineas.get(j+1)).substring(102, 108))
                                 &&(!sMaskFolio.equals(((String)lineas.get(i+1)).substring(96, 102)) && !sMaskFolio.equals(((String)lineas.get(j+1)).substring(96, 102)))
                                  //&&(!AclaracionesMngr.getCadenaFolio().equals(((String)lineas.get(i)).substring(125, 132)))
                                )
                               ){
                                lAccVal.add(lineas.get(j+1));
                                lExVal.add(new Integer(j+1));
                            }
                            if(
                                (
                                  ((String)lineas.get(i+1)).substring(102, 108).equals(((String)lineas.get(j+1)).substring(102, 108))
                                  &&(sMaskFolio.equals(((String)lineas.get(i+1)).substring(96, 102)) && sMaskFolio.equals(((String)lineas.get(j+1)).substring(96, 102)))
                                )
                            ){
                                lFolVal.add(lineas.get(j+1));
                                lExVal.add(new Integer(j+1));
                            }
                        }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i+1));
                    lExVal.add(new Integer(i+1));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRet += ((String)lineas.get(i+1)).substring(102, 108) + "<br>";
                }
                if (lFolVal.size() > 0) {
                    lFolVal.add(0, lineas.get(i+1));
                    lExVal.add(new Integer(i+1));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRetFolios += ((String)lineas.get(i+1)).substring(102, 108) + "<br>";
                }
                /*
                else{
                    lApplyPayments2DO.add(lineas.get(i));
                }
                */
            }
            /*
            if(i == lineas.size()-1)
                lApplyPayments2DO.add(lineas.get(i));
            */
        }
       if (!"".equals(sRet) || !"".equals(sRetFolios)) {
             try {
                 //sendMail(sRet, fileName);
                 if(!"".equals(sRet))
                     lCuentasRepetidas.add(sRet);
                 if(!"".equals(sRetFolios))
                     lFoliosRepetidos.add(sRetFolios);
                 return false;
             } catch (Exception e) {
                 throw new SCAException(e);
             }
        }
        return true;
    }
       /*     List lineas = getCodigos(pathRead, fileName);
            String sRet = "";
            List lExVal = new ArrayList();
            for (int i = 0; i < lineas.size() - 1; i++) {
                List lAccVal = new ArrayList();
                boolean accRep = false;
                if (lExVal.size() > 0) {
                    for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                        if (i == ((Integer)it.next()).intValue())
                            accRep = true;
                    }
                }
                if (!accRep) {
                    for (int j = i + 1; j < lineas.size() - 1; j++) {
                        if (((String)lineas.get(i)).substring(64, 
                                                              83).equals(((String)lineas.get(j)).substring(64, 
                                                                                                           83))) 
                                                                                                           {
                            lAccVal.add(lineas.get(j));
                            lExVal.add(new Integer(j));
                        }
                    }
                    if (lAccVal.size() > 0) {
                        lAccVal.add(0, lineas.get(i));
                        lExVal.add(new Integer(i));
                        sRet += ((String)lineas.get(i)).substring(64, 83) + "<br>";
                         
                    }
                }
            }
            if (!"".equals(sRet)) {
                try {
                    sendMail(sRet, fileName);
                    log.debug("sRet->"+sRet+"<-");
                    lCuentasRepetidas.add(sRet);
                    return false;
                } catch (Exception e) {
                    throw new SCAException(e);
                }
            }
            return true;
        }*/
    
    public static boolean validaNoRepetidosScotiaBank(String fileName, 
                                                String pathRead,List lCuentasRepetidas,List lFoliosRepetidos) throws SCAException, 
                                                                        IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = ""; String sRetFolios = ""; List lExVal = new ArrayList();
        String sMaskFolio="";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        //List lAccDobles = new ArrayList();
        //List lListPayments2DO = new ArrayList();
        //List lApplyPayments2DO = new ArrayList();
        for (int i = 0; i < lineas.size()-2; i++) {//al final del archivo llega una linea en blanco, no la consideramos
            List lAccVal = new ArrayList();
            List lFolVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                for (int j = i + 1; j < lineas.size()-2; j++) {//al final del archivo llega una linea en blanco, no la consideramos
                        if(isNumeric(((String)lineas.get(i)).substring(30,36))){ //validamos de que sea numerica la cuenta
                            if (
                                (//para cuentas repetidas
                                 ((String)lineas.get(i)).substring(30, 36).equals(((String)lineas.get(j)).substring(30, 36))
                                 &&(!sMaskFolio.equals(((String)lineas.get(i)).substring(23, 30)) && !sMaskFolio.equals(((String)lineas.get(j)).substring(23, 30)))
                                )
                               ) {
                                lAccVal.add(lineas.get(j));
                                lExVal.add(new Integer(j));
                            }
                            if(                                
                                (
                                  ((String)lineas.get(i)).substring(30, 36).equals(((String)lineas.get(j)).substring(30, 36))
                                  &&(sMaskFolio.equals(((String)lineas.get(i)).substring(23, 30)) && sMaskFolio.equals(((String)lineas.get(j)).substring(23, 30)))
                                )
                              ){
                                lFolVal.add(lineas.get(j));
                                lExVal.add(new Integer(j));                            
                            }
                        }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRet += ((String)lineas.get(i)).substring(30, 36) + "<br>";
                }
                if (lFolVal.size() > 0) {
                    lFolVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRetFolios += ((String)lineas.get(i)).substring(30, 36) + "<br>";
                }
                /*
                else{
                    lApplyPayments2DO.add(lineas.get(i));
                }
                */
            }
            /*
            if(i == lineas.size()-1)
                lApplyPayments2DO.add(lineas.get(i));
            */
        }
        if (!"".equals(sRet) || !"".equals(sRetFolios)) {
          try {
              sendMail(sRet, fileName);
              if(!"".equals(sRet))
                  lCuentasRepetidas.add(sRet);
              if(!"".equals(sRetFolios))
                  lFoliosRepetidos.add(sRetFolios);
              return false;
          } catch (Exception e) {
              throw new SCAException(e);
          }
        }
        return true;
    }

    public static boolean validaNoRepetidosBancomer(String fileName, 
                                                    String pathRead, 
                                                    List lCuentasRepetidas, 
                                                    List lFoliosRepetidos) throws SCAException, 
                                                                                  IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = "";
        String sRetFolios = "";
        List lExVal = new ArrayList();
        String sMaskFolio = "";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        //List lAccDobles = new ArrayList();
        //List lListPayments2DO = new ArrayList();
        //List lApplyPayments2DO = new ArrayList();
        //al final del archivo llega una linea en blanco, no la consideramos
        int iNumeroLineas = lineas.size();
        //Quitamos las ultimas 7 lineas vacias
        iNumeroLineas -= 7;
        for (int i = 0; i < iNumeroLineas; i++) {
            List lAccVal = new ArrayList();
            List lFolVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                //al final del archivo llega una linea en blanco, no la consideramos
                for (int j = i + 1; j < iNumeroLineas; j++) {
                    //validamos de que sea numerica la cuenta
                    if (isNumeric(((String)lineas.get(i)).substring(13, 27))) {
                        //para cuentas repetidas
                        if ((((String)lineas.get(i)).substring(20, 
                                                               26).equals(((String)lineas.get(j)).substring(20, 
                                                                                                            26)) && 
                             (!sMaskFolio.equals(((String)lineas.get(i)).substring(13, 
                                                                                   20)) && 
                              !sMaskFolio.equals(((String)lineas.get(j)).substring(13, 
                                                                                   20))))) {
                            lAccVal.add(lineas.get(j));
                            lExVal.add(new Integer(j));
                        }
                        //para cuentas repetidas
                        if ((((String)lineas.get(i)).substring(20, 
                                                               26).equals(((String)lineas.get(j)).substring(20, 
                                                                                                            26)) && 
                             (sMaskFolio.equals(((String)lineas.get(i)).substring(13, 
                                                                                  20)) && 
                              sMaskFolio.equals(((String)lineas.get(j)).substring(13, 
                                                                                  20))))) {
                            lFolVal.add(lineas.get(j));
                            lExVal.add(new Integer(j));
                        }
                    }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRet += ((String)lineas.get(i)).substring(20, 26) + "<br>";
                }
                if (lFolVal.size() > 0) {
                    lFolVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRetFolios += 
                            ((String)lineas.get(i)).substring(20, 26) + "<br>";
                }
                /*
                else{
                    lApplyPayments2DO.add(lineas.get(i));
                }
                */
            }
            /*
            if(i == lineas.size()-1)
                lApplyPayments2DO.add(lineas.get(i));
            */
        }
        if (!"".equals(sRet) || !"".equals(sRetFolios)) {
            try {
                sendMail(sRet, fileName);
                if (!"".equals(sRet))
                    lCuentasRepetidas.add(sRet);
                if (!"".equals(sRetFolios))
                    lFoliosRepetidos.add(sRetFolios);
                return false;
            } catch (Exception e) {
                throw new SCAException(e);
            }
        }
        return true;
    }

    /**CREADO POR: MIGUEL AGUILAR
     * Función que valida que un archivo Soriana no contenga una o mas cuentas mas de una vez.
     * 
     * @param fileName Nombre del archivo plano que cumple con formato Oxxo
     * @param pathRead Path donde se encuentra el arhivo
     * @return Regresa true o false en caso de ser valido o no.
     * @throws com.tecmty.SCAException Quien llama a las funciones decide que hacer con esta.
     * @throws IOException Igual con esta.
     */
    public static boolean validaNoRepetidosSoriana(String fileName, 
                                                   String pathRead) throws SCAException, 
                                                                           IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = "";
        List lExVal = new ArrayList();
        //List lAccDobles = new ArrayList();
        //List lListPayments2DO = new ArrayList();
        //List lApplyPayments2DO = new ArrayList();
        for (int i = 0; i < lineas.size(); i++) {
            List lAccVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                for (int j = i + 1; j < lineas.size(); j++) {
                    if (((String)lineas.get(i)).substring(15, 
                                                          23).equals(((String)lineas.get(j)).substring(15, 
                                                                                                       23))) {
                        lAccVal.add(lineas.get(j));
                        lExVal.add(new Integer(j));
                    }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    //lListPayments2DO.add((Object)lAccVal);
                    //lAccDobles.add(((String)lineas.get(i)).substring(47,55));
                    sRet += ((String)lineas.get(i)).substring(15, 23) + "<br>";
                }
                /*
                else{
                    lApplyPayments2DO.add(lineas.get(i));
                }
                */
            }
            /*
            if(i == lineas.size()-1)
                lApplyPayments2DO.add(lineas.get(i));
            */
        }
        if (!"".equals(sRet)) {
            try {
                sendMail(sRet, fileName);
                return false;
            } catch (Exception e) {
                throw new SCAException(e);
            }
        }
        return true;
    }

    private static void sendMail(String sCuentas, 
                                 String fileName) throws SCAException, 
                                                         Exception {
        Date dNow = new Timestamp(System.currentTimeMillis());
        String host = null;
        String toit = null;
        String port = null;
        String account = null;
        String subject = 
            "Error en archivo de Caja Externa " + Constants.REPORTS_FORMAT.format(dNow);
        String content = 
            "Archivo " + fileName + " corrupto. La(s) cuenta(s):<br><br>" + 
            sCuentas;
        content += 
                "<br>se encuentra(n) repetida(s). Favor de procesar la(s) cuenta(s) en archivos independientes.";
        try {
            for (Iterator it = 
                 DataAccessObject.select(SQL_MAIL_PARAMETERS, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                String value = (String)hmTmp.get("NAME");
                if ("MAIL_SERVER".equals(value))
                    host = (String)hmTmp.get("VALUE");
                if ("MAIL_PORT".equals(value))
                    port = (String)hmTmp.get("VALUE");
                if ("MAIL_IT".equals(value))
                    toit = (String)hmTmp.get("VALUE");
                if ("MAIL_ACCOUNT".equals(value))
                    account = (String)hmTmp.get("VALUE");

            }
            MailSender.sendEmail(host, toit, subject, content, port, account);;;;;
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    private static final String SQL_MAIL_PARAMETERS = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS WHERE NAME LIKE 'MAIL_%'";
        
    private static final String SQL_CONVENIOS_ACTIVOS = 
        "SELECT CONVENIO_CIE FROM INVOICE_SYSTEM WHERE INSYS_STATUS = ? ";

    public static int verificaFormatoBancomer(String fileName, String pathRead, 
	                                              List lError) throws SCAException, 
                                                                  IOException {
        int i = 0;
        int totalPagos = 0;
        int totalcodigos = 0;
        String sTmp = null;
        List lineas = getCodigos(pathRead, fileName);

        List lConvenios = null;
        List lParametros = new ArrayList();
        lParametros.add(Constants.ACTIV);
        try {
            lConvenios = 
                    DataAccessObject.select(SQL_CONVENIOS_ACTIVOS, lParametros, 
                                            null, new ConnectorVO());

        } catch (SQLException e) {
            log.error(e);
        }

        totalPagos = lineas.size();
        //Quitamos las ultimas 7 lineas
        totalPagos -= 7;
        List lCodigoError = new ArrayList();
        int iLineaError = 0;
        int formatoCorrecto = 1;
        int entroCiclo = 0;
        while (i < totalPagos) {
            entroCiclo = 1;
            sTmp = (String)lineas.get(i);
            //validamos que las longitudes de las lineas sean las mismas
            if (sTmp.length() != 141)
                formatoCorrecto = 0;
            else {

                boolean esConvenio = false;
                for (Iterator convenio = lConvenios.iterator(); 
                     convenio.hasNext(); ) {
                    String convenioText = 
                        (String)((HashMap)convenio.next()).get("CONVENIO_CIE");
                    if (convenioText.equals(sTmp.substring(0, 7))) {
                        esConvenio = true;
                        break;
                    }
                }
                if (!esConvenio) {
                    log.debug("ERROR CONVENIO BANCOMER");
                    formatoCorrecto = 0;
                }

                //validamos de que sea numerica la cuenta
                if (!isNumeric(sTmp.substring(13, 27)))
                    formatoCorrecto = 0;
                try {
                    //validamos que el formato de fecha sea correcto
                    Constants.BANORTE_DATE_FORMAT.parse(sTmp.substring(114, 
                                                                       124));
                } catch (ParseException e) {
                    log.error("ERROR FORMATO FECHA BANCOMER");
                    formatoCorrecto = 0;
                }
                //                //validamos que el folio sea numerico
                //                if (!isNumeric(sTmp.substring(28, 37))) 
                //                    formatoCorrecto = 0;
                //                /*if(!isDouble(sTmp.substring(57,73))) //validamos que el importe pagado sea numerico
                //                formatoCorrecto=0;*/
                try {
                    //validamos que el importe pagado sea numerico
                    //Se cambian las posiciones de los caracteres para que se tome la columna de abono 3
                    Double.parseDouble(sTmp.substring(89, 105));
                } catch (Exception e) {
                    log.error("ERROR IMPORTE BANCOMER");
                    formatoCorrecto = 0;
                }
                //                //validamos que el cliente sea numerico
                //                if (!isNumeric(sTmp.substring(43, 56)))
                //                    formatoCorrecto = 0;
            }
            if (formatoCorrecto == 0) {
                int iError = i;
                totalcodigos++;
                iLineaError = (iError + 1);
                lCodigoError.add(new Long(iError + 1));
            }
            i++;
            formatoCorrecto = 1;
        }
        if (totalcodigos == 0 && entroCiclo == 1)
            return 1;
        else {
            log.error("Archivo corrupto: " + totalcodigos + 
                      " Codigos de barras Incorrectos");
            String sCodigosBarras = "";
            for (Iterator j = lCodigoError.iterator(); j.hasNext(); )
                sCodigosBarras = sCodigosBarras + j.next() + ",";
            lError.add(new String("Codigos de barras Incorrectos en la Linea " + 
                                  iLineaError));
            return 0;
        }
    }
    
    public static void despliegaBancomer(String pathRead, String fileName, 
                                         CajaExternaForm cajaexterna, 
                                         HttpServletRequest request, 
                                         Pager pager, 
                                         HttpSession sesion) throws SCAException, 
                                                                    IOException {
        String sTmp;
        String cuenta;
        String sMaskFolio = "";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        Date dFecha = new Date();
        int recibocobrado = 0;
        int i = 0;
        int iValidos = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        int foliosNoExisten = 0;
        List foliosNoExistenStr = new ArrayList();
        double importe;
        double totalempresa = 0;
        //double totallimpieza = 0;
        double totalgeneral = 0;
        List fileList = new ArrayList();
        List lstore;
        List lineas = getCodigos(pathRead, fileName);
        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {

            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }

        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        int iNumeroLineas = lineas.size();
        //Quitamos las ultimas 7 lineas vacias
        iNumeroLineas -= 7;
        while (i < iNumeroLineas) {
            //genero vo a imprimir pantalla
            Payments2VO pay2vo = new Payments2VO();
            //obtengo linea de archivo
            sTmp = (String)lineas.get(i);
            //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            long isCuenta = 0;
            // Tomo importe
            //Se cambian las posiciones para que se tome la columna abono 1
            importe = Double.parseDouble(sTmp.substring(89, 105));
            String sMask = "";
            //mascara de identificacion de un folio
            sMask = sTmp.substring(13, 20);
            // Tomo la cuenta
            cuenta = sTmp.substring(20, 26);
            //si son iguales, se trata de un folio
            if (sMask.equals(sMaskFolio))
                isCuenta = 0;
            else
                isCuenta = 1;
            try {
                //validamos que el formato de fecha sea correcto
                dFecha = 
                        Constants.BANORTE_DATE_FORMAT.parse(sTmp.substring(114, 
                                                                           124));
            } catch (ParseException e) {
                log.error("ERROR FORMATO FECHA BANCOMER");
            }
            if (isCuenta == 1) {
                // guardo cuenta en vo
                pay2vo.setCuenta(Long.parseLong(cuenta));
                // Busco Saldos de cuenta
                List regSaldo = CajaExternaMngr.findSaldo(pay2vo);
                // si No existe Saldo no existe la cuenta
                if (regSaldo.size() == 0) {
                    //Aumento contador de cuentas inexistentes
                    cuentasNoExisten++;
                    cuentasNoExistenStr.add("Línea de Archivo: " + "[" + 
                                            (i + 1) + "]" + " Cuenta: [" + 
                                            cuenta + "]");
                    log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
                }
                // Si existe entonces procedo a repartir el importe
                else {
                    // Guardo saldos de cuenta en vo
                    pay2vo = (Payments2VO)regSaldo.get(0);
                    if (pay2vo.getSaldoEmpresa() == 0)
                        contempresasaldo++;
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >=
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                        pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                            pay2vo.setPagoLimpieza(importe -
                                                   pay2vo.getSaldoEmpresa());
                        } else {
                            pay2vo.setPagoEmpresa(importe);
                            pay2vo.setPagoLimpieza(0.00);
                        }
                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                    pay2vo.setPagoEmpresa(importe);
                    //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta, 
                                                         pay2vo.getFolReqType(), 
                                                         Long.parseLong(cuenta), 
                                                         cajaexterna.getStoreId(), 
                                                         importe, 
                                                         pay2vo.getSaldoEmpresa(), 
                                                         dFecha, null));
                    if (pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)) {
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos++;
                    }
                    fileList.add(pay2vo);
                }                
            }
            //se trata de un folio
            else {
                // guardo folio en vo
                pay2vo.setFolio(Long.parseLong(cuenta));
                // Busco Saldos de folio
                List regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo);
                // si No existe Saldo no existe el folio
                if (regSaldo.size() == 0) {
                    //Aumento contador de folios inexistentes
                    foliosNoExisten++;
                    foliosNoExistenStr.add("Línea de Archivo: " + "[" + 
                                           (i + 1) + "]" + " Folio: [" + 
                                           cuenta + "]");
                    log.error("++++++Folio no Existe #" + cuenta + "+++++++");
                    // Si existe entonces procedo a repartir el importe
                } else {
                    // Guardo saldos de cuenta en vo
                    pay2vo = (Payments2VO)regSaldo.get(0);
                    if (pay2vo.getSaldoEmpresa() == 0)
                        contempresasaldo++;
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                 if (importe >=
                     (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                     pay2vo.setPagoEmpresa(importe - pay2vo.getSaldoLimpieza());
                     pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                 } else {
                     if (importe >= pay2vo.getSaldoEmpresa()) {
                         pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                         pay2vo.setPagoLimpieza(importe -
                                                pay2vo.getSaldoEmpresa());
                     } else {
                         pay2vo.setPagoEmpresa(importe);
                         pay2vo.setPagoLimpieza(0.00);
                     }
                     //--------------TERMINA REGLA NEGOCIO----------
                 }
                 */
                    pay2vo.setPagoEmpresa(importe);
                    //totallimpieza = totallimpieza + pay2vo.getPagoLimpieza();
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta, 
                                                         pay2vo.getFolReqType(), 
                                                         Long.parseLong(cuenta), 
                                                         cajaexterna.getStoreId(), 
                                                         importe, 
                                                         pay2vo.getSaldoEmpresa(), 
                                                         dFecha, null));
                    if (pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)) {
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos++;
                    }
                    fileList.add(pay2vo);
                }
            }
            i++;
        }
        totalgeneral = totalempresa; //; + totallimpieza;
        if (cuentasNoExisten > 0) {
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);
        }
        if (foliosNoExisten > 0) {
            request.setAttribute("NoExisteFolio", 
                                 String.valueOf(foliosNoExisten));
            request.setAttribute("NoExisteStrFolio", 
                                 (Object)foliosNoExistenStr);
        }
        String porIntegracion = "1";
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (contempresasaldo > 
            (Double.parseDouble(porIntegracion) / 100) * iNumeroLineas)
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        else
            sesion.setAttribute("cajaexterna.porintegracion", "NO");

        recibocobrado = fileList.size();
        sesion.setAttribute("Tienda", "");
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("recibovalido", Integer.toString(iValidos));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }
    
    public static List getListsBancomer(String fileName, String pathRead, 
                                        CajaExternaForm cajaexterna, 
                                    HttpServletRequest request, Date dNow) throws SCAException, 
                                                          IOException, Exception {
        HttpSession session = request.getSession();
        long validaIp = 
            ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String cuenta;
        String sMaskFolio = "";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        int i = 0;
        double importe;
        List fileList = new ArrayList();
        List lineas = getCodigos(pathRead, fileName);

        int iNumeroLineas = lineas.size();
        //Quitamos las ultimas 7 lineas
        iNumeroLineas -= 7;

        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        //Generamos dos do por linea 
        while (i < iNumeroLineas) {
            PaysDO dotmp = new PaysDO();
            Payments2DO dotmp2 = new Payments2DO();
            //filtro
            Payments2VO pay2vo = new Payments2VO();
            UserSession user = 
                (UserSession)session.getAttribute("session.user");
            //obtengo linea de archivo
            sTmp = (String)lineas.get(i);
            // Tomo importe
            //Se cambian las posiciones para que se tome la columna abono 2
            importe = Double.parseDouble(sTmp.substring(89, 105));
            // Tomo la cuenta
            cuenta = sTmp.substring(20, 26);
            //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            long isCuenta = 0;
            String sMask = "";
            //mascara de identificacion de un folio
            sMask = sTmp.substring(13, 20);
            //si son iguales, se trata de un folio
            if (sMask.equals(sMaskFolio))
                isCuenta = 0;
            else
                isCuenta = 1;

            //Se cambio la fecha dNow por la fecha del archivo
            //dotmp.setPayDate(dNow);
            try {
                //validamos que el formato de fecha sea correcto
                dotmp.setPayDate(Constants.BANORTE_DATE_FORMAT.parse(sTmp.substring(114, 124))); 
            }
            catch (ParseException e) {
                log.error("ERROR FORMATO FECHA BANCOMER");
                throw new SCAException (e);
            }
            if (isCuenta == 1)
                dotmp.setAccId(Long.parseLong(cuenta));
            else
                dotmp.setFolId(Long.parseLong(cuenta));
            dotmp.setPayAmount(importe);
            dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            //Valida que no tenga pagos
            if (validaPagoDia(dotmp, 
                              null).equals(Constants.CE_PAGO_POR_CARGAR)) {
                //FIXME Una vez validado el pago, se agrega la hora a la fecha
                String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                try {
                    Date dTmp = Constants.BANORTE_DATEHOUR_FORMAT.parse(sTmp.substring(114, 124) + sHourNow);
                    Date dPayment = new Timestamp( dTmp.getTime() );
                    //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                    Date dValidPayment = AplicaPagosMngr.validateHourPayment( Long.parseLong(cuenta), 0L, dPayment);
                    log.debug("Fecha a validar: " + dPayment);
                    log.debug("Fecha validada: " + dValidPayment);
                    dotmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                    //dotmp.setPayDate(Constants.BANORTE_DATEHOUR_FORMAT.parse(sTmp.substring(114, 124) + sHourNow));
                } catch (ParseException e) {
                    throw new SCAException(e.getMessage());
                }                       
                //FIXME Obtener el periodo actual de la cuenta
                dotmp.setCccPeriod( AplicaPagosMngr.getCurrentPeriod(Long.parseLong(cuenta), null) );           
                dotmp.setPaylocId(doPAYLOC.getPaylocId());
                dotmp.setPayStatus(Constants.POR_APLICAR);
                dotmp.setUserId(user.getUserId());
                dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
                dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
                try {
                    dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                //la lista de payments2 y el objeto dotmp2 no es utilizada
                if (isCuenta == 1)
                    dotmp2.setAccId(Long.parseLong(cuenta));
                //else
                //  dotmp2.setFolId(Long.parseLong(cuenta));
                dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                //dotmp2.setPaymentlocId(1);
                dotmp2.setPaymentStatus(Constants.POR_APLICAR);
                dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                dotmp2.setUserId(user.getUserId());
                dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
                /*
                try {
                    dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                */
                List regSaldo = new ArrayList();
                if (isCuenta == 1) {
                    pay2vo.setCuenta(Long.parseLong(cuenta));
                    // Busco Saldos de cuenta
                    regSaldo = CajaExternaMngr.findSaldo(pay2vo);
                } else {
                    pay2vo.setFolio(Long.parseLong(cuenta));
                    // Busco Saldos de folio
                    regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo);
                }
                if (regSaldo.size() > 0) {
                    // Guardo saldos de cuenta en vo
                    pay2vo = (Payments2VO)regSaldo.get(0);
                    //*********Regla de negocio para repartir pago entre Empresa y Limpieza***********
                    /*
                    if (importe >=
                        (pay2vo.getSaldoEmpresa() + pay2vo.getSaldoLimpieza())) {
                        dotmp.setPayAmount(importe - pay2vo.getSaldoLimpieza());
                        dotmp2.setPaymentAmount(pay2vo.getSaldoLimpieza());
                    } else {
                        if (importe >= pay2vo.getSaldoEmpresa()) {
                            dotmp.setPayAmount(pay2vo.getSaldoEmpresa());
                            dotmp2.setPaymentAmount(importe -
                                                    pay2vo.getSaldoEmpresa());
                        } else {
                            dotmp.setPayAmount(importe);
                            dotmp2.setPaymentAmount(0.00);
                        }

                        //--------------TERMINA REGLA NEGOCIO----------
                    }
                    */
                    if (dotmp.getPayAmount() != 0.00)
                        paysDOList.add(dotmp);
                    if (dotmp2.getPaymentAmount() != 0.00)
                        payments2DOList.add(dotmp2);
                }
            }
            i++;
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }

    /**
     * Función que valida que si existe un pago para la misma cuenta, banco, monto y día.
     * 
     * @autor Miguel Aguilar
     * @param cuenta    Número de cuenta a filtrar
     * @param banco     Número de banco a filtrar
     * @param pago      Monto a filtrar
     * @param dia       Día a filtrar
     * @param con       Conexíon a utilizar
     * @return          Regresa 1 (válido) si no existe, y 0 (inválido) si existe,
     * @throws SQLException
     */
    public static String validaPagoDia(long isCuenta, String folReqType, long cuenta, String banco, double pago, double saldoEmpresa, Date dia, Connection con) {
        String sRet = Constants.CE_PAGO_CARGADO;
        PaysDO valDO = new PaysDO();
        if(isCuenta==1)
            valDO.setAccId(cuenta);
        else
            valDO.setFolId(cuenta);
        valDO.setStoreId(Long.parseLong( banco));
        valDO.setPayAmount(pago);
        valDO.setPayDate(dia);
        List lPago;
        //Si no existe el pago para la misma cuenta, banco, monto y día regresa 1 (valido)
        try {
            //lPago = PaysDAO.select(valDO, null, con);
            lPago = PaysDAO.validaPagoDia(valDO, con); //FIXME Se agrega la validación del día con fecha TRUNC
        } catch (SQLException e) {
            log.debug("Error en busqueda de Pago Existente " + e.getMessage());
            return Constants.CE_PAGO_ERROR;
        }
        if(lPago == null || lPago.size() == 0){
            //si se trata de un folio verificamos que el importe pagado y el saldo a pagar sea el mismo,
            //esto con el fin de seguir tratando la regla de que los folios se tienen que pagar completos,
            //exeptuando a los que son de factibilidades
            
            if(isCuenta==0 && (pago!=saldoEmpresa) && Long.parseLong(folReqType)!=Constants.FOL_TYPE_FACTIBILIDADES)
                sRet = Constants.CE_PAGO_EXCEPCION;
            else{
                if(isCuenta==0 && Long.parseLong(folReqType)==Constants.FOL_TYPE_FACTIBILIDADES && pago>saldoEmpresa)
                    sRet = Constants.CE_PAGO_EXCEPCION;
                else
                    sRet = Constants.CE_PAGO_POR_CARGAR;
            }
        }
        return sRet;
    }
    
    /**
     * Función que valida que si existe un pago para la misma cuenta, banco, monto y día.
     * 
     * @autor Miguel Aguilar
     * @param valDO     Objeto con los valores a filtrar
     * @param con       Conexíon a utilizar
     * @return          Regresa 1 (válido) si no existe, y 0 (inválido) si existe,
     * @throws SQLException
     */
    public static String validaPagoDia(PaysDO valDO, Connection con) {
        String sRet = Constants.CE_PAGO_CARGADO;
        List lPago;
        //Si no existe el pago para la misma cuenta o folio, banco, monto y día regresa 1 (valido)
        try {
            //lPago = PaysDAO.select(valDO, null, con);
            lPago = PaysDAO.validaPagoDia(valDO, con); //FIXME Se agrega la validación del día con fecha TRUNC
        } catch (SQLException e) {
            log.debug("Error en busqueda de Pago Existente " + e.getMessage());
            return Constants.CE_PAGO_ERROR;
        }
        if(lPago == null || lPago.size() == 0){
            //si se trata de un folio buscamos al tipo al que pertenece y su saldo y comparamos que lo que se paga,
            //si estos son diferentes y el tipo de folio es diferente a factibilidades no lo consideramos
            if(valDO.getFolId()>0){
                Payments2VO doFilter = new Payments2VO();
                doFilter.setFolio(valDO.getFolId());
                try {
                    List regSaldo = findSaldoFolio(doFilter);
                    if(regSaldo!=null && regSaldo.size()>0){
                        Payments2VO voTmp = new Payments2VO();
                        voTmp = (Payments2VO)regSaldo.get(0);
                        if((valDO.getPayAmount()!=voTmp.getSaldoEmpresa()) && Long.parseLong(voTmp.getFolReqType())!=Constants.FOL_TYPE_FACTIBILIDADES)
                            sRet = Constants.CE_PAGO_EXCEPCION;
                        else{
                            if(Long.parseLong(voTmp.getFolReqType())==Constants.FOL_TYPE_FACTIBILIDADES && valDO.getPayAmount()>voTmp.getSaldoEmpresa())
                                sRet = Constants.CE_PAGO_EXCEPCION;
                            else
                                sRet = Constants.CE_PAGO_POR_CARGAR;
                        }
                    }
                    else
                        sRet = Constants.CE_PAGO_EXCEPCION;
                }
                catch (SCAException e) {
                    log.debug("Error en busqueda de Pago Existente " + e.getMessage());
                    return Constants.CE_PAGO_ERROR;
                }
            }
            else
                sRet = Constants.CE_PAGO_POR_CARGAR;
        }
        return sRet;
    }

    private static int contarLineasNoVacias(List lineas) {
        int iNumeroLineas = lineas.size();
        if (iNumeroLineas == 0)
            return 0;
        int iContador = iNumeroLineas;
        String sLinea = (String)lineas.get(iNumeroLineas - 1);
        if (sLinea.trim().length() == 0) {
            iContador--;
            f:
            for (int i = iNumeroLineas - 2; i >= 0; i--) {
                sLinea = (String)lineas.get(i);
                if (sLinea.trim().length() == 0) {
                    iContador--;
                } else {
                    break f;
                }
            }
        }
        return iContador;
    }
    
    public static int verificaFormatoBancomerDiaDia(String fileName, String pathRead, List lError) throws SCAException, IOException {
        int totalcodigos;
        totalcodigos = 0;
        String sTmp = null;
        List lineas = getCodigos(pathRead, fileName);
        int iNumeroLineas = contarLineasNoVacias(lineas);

        List lConvenios = null;
        List lParametros = new ArrayList();
        lParametros.add(Constants.ACTIV);
        try {
            lConvenios = DataAccessObject.select(SQL_CONVENIOS_ACTIVOS, lParametros, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error(e);
        }

        List lCodigoError = new ArrayList();
        int iLineaError = 0;
        int formatoCorrecto;
        int entroCiclo = 0;
        for (int i = 0; i < iNumeroLineas; i++) {
            entroCiclo = 1;
            formatoCorrecto = 1;
            sTmp = (String)lineas.get(i);
            //validamos que las longitudes de las lineas sean las mismas
            if (sTmp.length() != 89)
                formatoCorrecto = 0;
            else {
                try {
                    //validamos que el formato de fecha sea correcto
                    Constants.BANCOMER_DIA_DIA_DATE_FORMAT.parse(sTmp.substring(0, 6));
                } catch (ParseException e) {
                    log.error("ERROR FORMATO FECHA BANCOMER DIA A DIA");
                    formatoCorrecto = 0;
                }
                boolean esConvenio = false;
                for (Iterator convenio = lConvenios.iterator(); convenio.hasNext(); ) {
                    String convenioText = (String)((HashMap)convenio.next()).get("CONVENIO_CIE");
                    convenioText = "00000000" + convenioText.trim();
                    convenioText = convenioText.substring(convenioText.length() - 8);
                    if (convenioText.equals(sTmp.substring(6, 14))) {
                        esConvenio = true;
                        break;
                    }
                }
                if (!esConvenio) {
                    log.debug("ERROR CONVENIO BANCOMER DIA A DIA");
                    formatoCorrecto = 0;
                }
                //validamos de que sea numerica la cuenta
                if (!isNumeric(sTmp.substring(34, 48)))
                    formatoCorrecto = 0;
                try {
                    //validamos que el importe pagado sea numerico
                    //Se cambian las posiciones de los caracteres para que se tome la columna de abono 3
                    Double.parseDouble(sTmp.substring(78, 89));
                } catch (Exception e) {
                    log.error("ERROR IMPORTE BANCOMER DIA A DIA");
                    formatoCorrecto = 0;
                }
            }
            if (formatoCorrecto == 0) {
                int iError = i;
                totalcodigos++;
                iLineaError = (iError + 1);
                lCodigoError.add(new Long(iError + 1));
            }
        }
        if (totalcodigos == 0 && entroCiclo == 1)
            return 1;
        else {
            log.error("Archivo corrupto: " + totalcodigos + " Codigos de barras Incorrectos");
            String sCodigosBarras = "";
            for (Iterator j = lCodigoError.iterator(); j.hasNext(); ) {
                sCodigosBarras = sCodigosBarras + j.next() + ",";
            }
            lError.add(new String("Codigos de barras Incorrectos en la Linea " + iLineaError));
            return 0;
        }
    }

    public static boolean validaNoRepetidosBancomerDiaDia(String fileName, String pathRead, List lCuentasRepetidas, List lFoliosRepetidos) throws SCAException, IOException {
        List lineas = getCodigos(pathRead, fileName);
        String sRet = "";
        String sRetFolios = "";
        List lExVal = new ArrayList();
        String sMaskFolio = "";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        int iNumeroLineas = contarLineasNoVacias(lineas);
        for (int i = 0; i < iNumeroLineas - 1; i++) {
            List lAccVal = new ArrayList();
            List lFolVal = new ArrayList();
            boolean accRep = false;
            if (lExVal.size() > 0) {
                for (Iterator it = lExVal.iterator(); it.hasNext(); ) {
                    if (i == ((Integer)it.next()).intValue())
                        accRep = true;
                }
            }
            if (!accRep) {
                //al final del archivo llega una linea en blanco, no la consideramos
                for (int j = i + 1; j < iNumeroLineas; j++) {
                    //validamos de que sea numerica la cuenta
                    if (isNumeric(((String)lineas.get(i)).substring(34, 48))) {
                        //para cuentas repetidas
                        if ((((String)lineas.get(i)).substring(41, 47).equals(((String)lineas.get(j)).substring(41, 47)) && 
                             (!sMaskFolio.equals(((String)lineas.get(i)).substring(34, 41)) && 
                              !sMaskFolio.equals(((String)lineas.get(j)).substring(34, 41))))) {
                            lAccVal.add(lineas.get(j));
                            lExVal.add(new Integer(j));
                        }
                        //para cuentas repetidas
                        if ((((String)lineas.get(i)).substring(41, 47).equals(((String)lineas.get(j)).substring(41, 47)) && 
                             (sMaskFolio.equals(((String)lineas.get(i)).substring(34, 41)) && 
                              sMaskFolio.equals(((String)lineas.get(j)).substring(34, 41))))) {
                            lFolVal.add(lineas.get(j));
                            lExVal.add(new Integer(j));
                        }
                    }
                }
                if (lAccVal.size() > 0) {
                    lAccVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    sRet += ((String)lineas.get(i)).substring(41, 47) + "<br>";
                }
                if (lFolVal.size() > 0) {
                    lFolVal.add(0, lineas.get(i));
                    lExVal.add(new Integer(i));
                    sRetFolios += ((String)lineas.get(i)).substring(41, 47) + "<br>";
                }
            }
        }
        if (!"".equals(sRet) || !"".equals(sRetFolios)) {
            try {
                sendMail(sRet, fileName);
                if (!"".equals(sRet)) {
                    lCuentasRepetidas.add(sRet);
                }
                if (!"".equals(sRetFolios)) {
                    lFoliosRepetidos.add(sRetFolios);
                }
                return false;
            } catch (Exception e) {
                throw new SCAException(e);
            }
        }
        return true;
    }

    public static void despliegaBancomerDiaDia(String pathRead, String fileName, CajaExternaForm cajaexterna, HttpServletRequest request, Pager pager, HttpSession sesion) throws SCAException, IOException {
        String sTmp;
        String cuenta;
        String sMaskFolio = "";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        Date dFecha = new Date();
        int recibocobrado = 0;
        int iValidos = 0;
        int cuentasNoExisten = 0;
        List cuentasNoExistenStr = new ArrayList();
        int foliosNoExisten = 0;
        List foliosNoExistenStr = new ArrayList();
        double importe;
        double totalempresa = 0;
        double totalgeneral = 0;
        List fileList = new ArrayList();
        List lstore;
        List lineas = getCodigos(pathRead, fileName);
        CatPaymentStoresDO storeDO = new CatPaymentStoresDO();
        try {
            storeDO.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            lstore = CatPaymentStoresDAO.select(storeDO, (String)null, null);
            storeDO = (CatPaymentStoresDO)lstore.get(0);
        } catch (SQLException e) {
            log.error(e);
        }
        //Generamos un vo por linea y lo agregamos 
        //a la lista fileList que se imprime en pantalla
        long contempresasaldo = 0;
        int iNumeroLineas = contarLineasNoVacias(lineas);
        for (int i = 0; i < iNumeroLineas; i++) {
            //genero vo a imprimir pantalla
            Payments2VO pay2vo = new Payments2VO();
            //obtengo linea de archivo
            sTmp = (String)lineas.get(i);
            //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            long isCuenta = 0;
            // Tomo importe
            importe = Double.parseDouble(sTmp.substring(78, 89));
            String sMask = "";
            //mascara de identificacion de un folio
            sMask = sTmp.substring(34, 41);
            // Tomo la cuenta
            cuenta = sTmp.substring(41, 47);
            //si son iguales, se trata de un folio
            if (sMask.equals(sMaskFolio)) {
                isCuenta = 0;
            } else {
                isCuenta = 1;
            }
            try {
                //validamos que el formato de fecha sea correcto
                dFecha = Constants.BANCOMER_DIA_DIA_DATE_FORMAT.parse(sTmp.substring(0, 6));
            } catch (ParseException e) {
                log.error("ERROR FORMATO FECHA BANCOMER DIA A DIA");
            }
            if (isCuenta == 1) {
                // guardo cuenta en vo
                pay2vo.setCuenta(Long.parseLong(cuenta));
                // Busco Saldos de cuenta
                List regSaldo = CajaExternaMngr.findSaldo(pay2vo);
                // si No existe Saldo no existe la cuenta
                if (regSaldo.size() == 0) {
                    //Aumento contador de cuentas inexistentes
                    cuentasNoExisten++;
                    cuentasNoExistenStr.add("Línea de Archivo: " + "[" + (i + 1) + "]" + " Cuenta: [" + cuenta + "]");
                    log.error("++++++Cuenta no Existe #" + cuenta + "+++++++");
                }
                // Si existe entonces procedo a repartir el importe
                else {
                    // Guardo saldos de cuenta en vo
                    pay2vo = (Payments2VO)regSaldo.get(0);
                    if (pay2vo.getSaldoEmpresa() == 0) {
                        contempresasaldo++;
                    }
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    pay2vo.setPagoEmpresa(importe);
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta, 
                                                         pay2vo.getFolReqType(), 
                                                         Long.parseLong(cuenta), 
                                                         cajaexterna.getStoreId(), 
                                                         importe, 
                                                         pay2vo.getSaldoEmpresa(), 
                                                         dFecha, null));
                    if (pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)) {
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos++;
                    }
                    fileList.add(pay2vo);
                }
            }
            //se trata de un folio
            else {
                // guardo folio en vo
                pay2vo.setFolio(Long.parseLong(cuenta));
                // Busco Saldos de folio
                List regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo);
                // si No existe Saldo no existe el folio
                if (regSaldo.size() == 0) {
                    //Aumento contador de folios inexistentes
                    foliosNoExisten++;
                    foliosNoExistenStr.add("Línea de Archivo: " + "[" + (i + 1) + "]" + " Folio: [" + cuenta + "]");
                    log.error("++++++Folio no Existe #" + cuenta + "+++++++");
                    // Si existe entonces procedo a repartir el importe
                } else {
                    // Guardo saldos de cuenta en vo
                    pay2vo = (Payments2VO)regSaldo.get(0);
                    if (pay2vo.getSaldoEmpresa() == 0) {
                        contempresasaldo++;
                    }
                    pay2vo.setStoreDescription(storeDO.getStoreDescription());
                    pay2vo.setPagoEmpresa(importe);
                    //Valida si el pago ya ha sido anteriormente
                    pay2vo.setStatusPagoCe(validaPagoDia(isCuenta, 
                                                         pay2vo.getFolReqType(), 
                                                         Long.parseLong(cuenta), 
                                                         cajaexterna.getStoreId(), 
                                                         importe, 
                                                         pay2vo.getSaldoEmpresa(), 
                                                         dFecha, null));
                    if (pay2vo.getStatusPagoCe().equals(Constants.CE_PAGO_POR_CARGAR)) {
                        totalempresa = totalempresa + pay2vo.getPagoEmpresa();
                        iValidos++;
                    }
                    fileList.add(pay2vo);
                }
            }
        }
        totalgeneral = totalempresa; //; + totallimpieza;
        if (cuentasNoExisten > 0) {
            request.setAttribute("NoExiste", String.valueOf(cuentasNoExisten));
            request.setAttribute("NoExisteStr", (Object)cuentasNoExistenStr);
        }
        if (foliosNoExisten > 0) {
            request.setAttribute("NoExisteFolio", String.valueOf(foliosNoExisten));
            request.setAttribute("NoExisteStrFolio", (Object)foliosNoExistenStr);
        }
        String porIntegracion = "1";
        try {
            porIntegracion = getPorcentajeIntegracion();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (contempresasaldo > (Double.parseDouble(porIntegracion) / 100) * iNumeroLineas) {
            sesion.setAttribute("cajaexterna.porintegracion", "OK");
        } else {
            sesion.setAttribute("cajaexterna.porintegracion", "NO");
        }
        recibocobrado = fileList.size();
        sesion.setAttribute("Tienda", "");
        sesion.setAttribute("recibocobrado", Integer.toString(recibocobrado));
        sesion.setAttribute("recibovalido", Integer.toString(iValidos));
        sesion.setAttribute("totalempresa", new Double(totalempresa));
        sesion.setAttribute("totalgeneral", new Double(totalgeneral));
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        sesion.setAttribute("cajaexternafile.regimprimir", (Object)fileList);
        int pgSize = us.getPageSize();
        pager.setPager(fileList);
        pager.setPageSize(pgSize);
    }

    public static List getListsBancomerDiaDia(String fileName, String pathRead, CajaExternaForm cajaexterna, HttpServletRequest request, Date dNow) throws SCAException, IOException, Exception {
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        String sTmp;
        String cuenta;
        String sMaskFolio = "";
        sMaskFolio = AclaracionesMngr.getCadenaFolio();
        double importe;
        List fileList = new ArrayList();
        List lineas = getCodigos(pathRead, fileName);
        
        int iNumeroLineas = contarLineasNoVacias(lineas);
        List paysDOList = new ArrayList();
        List payments2DOList = new ArrayList();
        PayLocalizationsDO doPAYLOC = (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        //Generamos dos do por linea 
        for (int i = 0; i < iNumeroLineas; i++) {
            PaysDO dotmp = new PaysDO();
            Payments2DO dotmp2 = new Payments2DO();
            //filtro
            Payments2VO pay2vo = new Payments2VO();
            UserSession user = (UserSession)session.getAttribute("session.user");
            //obtengo linea de archivo
            sTmp = (String)lineas.get(i);
            // Tomo importe
            importe = Double.parseDouble(sTmp.substring(78, 89));
            // Tomo la cuenta
            cuenta = sTmp.substring(41, 47);
            //si es cuenta tiene valor de 1, si es folio tiene valor de 0
            long isCuenta = 0;
            String sMask = "";
            //mascara de identificacion de un folio
            sMask = sTmp.substring(34, 41);
            //si son iguales, se trata de un folio
            if (sMask.equals(sMaskFolio)) {
                isCuenta = 0;
            } else {
                isCuenta = 1;
            }
            try {
                //validamos que el formato de fecha sea correcto
                dotmp.setPayDate(Constants.BANCOMER_DIA_DIA_DATE_FORMAT.parse(sTmp.substring(0, 6)));
            } catch (ParseException e) {
                log.error("ERROR FORMATO FECHA BANCOMER DIA A DIA");
                throw new SCAException(e);
            }
            if (isCuenta == 1) {
                dotmp.setAccId(Long.parseLong(cuenta));
            } else {
                dotmp.setFolId(Long.parseLong(cuenta));
            }
            dotmp.setPayAmount(importe);
            dotmp.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            //Valida que no tenga pagos
            if (validaPagoDia(dotmp, null).equals(Constants.CE_PAGO_POR_CARGAR)) {
                //FIXME Una vez validado el pago, se agrega la hora a la fecha
                String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                try {
                    Date dTmp = Constants.BANCOMER_DIA_DIA_DATEHOUR_FORMAT.parse(sTmp.substring(0, 6) + sHourNow);
                    Date dPayment = new Timestamp( dTmp.getTime() );
                    //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                    Date dValidPayment = AplicaPagosMngr.validateHourPayment( Long.parseLong(cuenta), 0L, dPayment);
                    log.debug("Fecha a validar: " + dPayment);
                    log.debug("Fecha validada: " + dValidPayment);
                    dotmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                    //dotmp.setPayDate(Constants.BANCOMER_DIA_DIA_DATEHOUR_FORMAT.parse(sTmp.substring(0, 6) + sHourNow));
                } catch (ParseException e) {
                    throw new SCAException(e.getMessage());
                }
                //FIXME Obtener el periodo actual de la cuenta
                dotmp.setCccPeriod( AplicaPagosMngr.getCurrentPeriod(Long.parseLong(cuenta), null) );
                dotmp.setPaylocId(doPAYLOC.getPaylocId());
                dotmp.setPayStatus(Constants.POR_APLICAR);
                dotmp.setUserId(user.getUserId());
                dotmp.setPaymentType(Long.parseLong(cajaexterna.getPayTypeId())); //TODO colocar el id de opcion de pago
                dotmp.setPaymentSource(Constants.CARGA_ARCHIVO);
                try {
                    dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                } catch (SQLException e) {
                    log.error(e);
                }
                //la lista de payments2 y el objeto dotmp2 no es utilizada
                if (isCuenta == 1) {
                    dotmp2.setAccId(Long.parseLong(cuenta));
                }
                dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                dotmp2.setPaymentStatus(Constants.POR_APLICAR);
                dotmp2.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
                dotmp2.setUserId(user.getUserId());
                dotmp2.setPaymentType(Constants.CARGA_ARCHIVO);
                List regSaldo = new ArrayList();
                if (isCuenta == 1) {
                    pay2vo.setCuenta(Long.parseLong(cuenta));
                    // Busco Saldos de cuenta
                    regSaldo = CajaExternaMngr.findSaldo(pay2vo);
                } else {
                    pay2vo.setFolio(Long.parseLong(cuenta));
                    // Busco Saldos de folio
                    regSaldo = CajaExternaMngr.findSaldoFolio(pay2vo);
                }
                if (regSaldo.size() > 0) {
                    // Guardo saldos de cuenta en vo
                    pay2vo = (Payments2VO)regSaldo.get(0);
                    if (dotmp.getPayAmount() != 0.00)
                        paysDOList.add(dotmp);
                    if (dotmp2.getPaymentAmount() != 0.00)
                        payments2DOList.add(dotmp2);
                }
            }
        }
        fileList.add((Object)paysDOList);
        fileList.add((Object)payments2DOList);
        return fileList;
    }
}
