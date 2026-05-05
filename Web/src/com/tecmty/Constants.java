
package com.tecmty;

import com.tecmty.util.ComboBean;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;


public abstract class Constants {

	/***** PRODUCCIÓN INTERNO *****//*
	public static final boolean DATA_SOURCE_CONNECTION = true;
	public static final String DO_SCHEMA = "SIGE";
	public static final String PASSWORD = "SIM54.SIGE";  
	public static final String URL_STR = "jdbc:oracle:thin:@//192.168.2.3:1525/SIGE.GNN.COM.MX";
	public static final String DATASOURCE_NAME = "jdbc/SIGEDS";
	public static final String MARIADB_DO_SCHEMA = "sige_mexu";
	public static final String MARIADB_PASSWORD = "17E#GMIXS$";
	public static final String ENVIROMENT = "PRODUCCION";*/
     
	/***** PRODUCCIÓN EXTERNO *****//*
	public static final boolean DATA_SOURCE_CONNECTION = false;
	public static final String DO_SCHEMA = "SIGE";
	public static final String PASSWORD = "SIM54.SIGE";  
	public static final String URL_STR = "jdbc:oracle:thin:@//187.216.33.19:15211/SIGE.GNN.COM.MX";
	public static final String DATASOURCE_NAME = "jdbc/SIGEDS";
	public static final String MARIADB_DO_SCHEMA = "sige_mexu";
	public static final String MARIADB_PASSWORD = "17E#GMIXS$";
	public static final String ENVIROMENT = "PRODUCCION_EXTERNO";*/

    /***** DESARROLLO *****//*
	public static final boolean DATA_SOURCE_CONNECTION = false;
    public static final String DO_SCHEMA = "SIGE_MEX";
    public static final String PASSWORD = "ttrc_L20";
    public static final String URL_STR = "jdbc:oracle:thin:@//192.168.1.104:1521/des.tecnomty.com";
    public static final String DATASOURCE_NAME = "jdbc/SIGETRCDS";
    public static final String MARIADB_DO_SCHEMA = "root";
    public static final String MARIADB_PASSWORD = "ttrc_L20";
    public static final String ENVIROMENT = "DEVELOPMENT";*/

    
    /*public static final boolean DATA_SOURCE_CONNECTION = false;
    public static final String DO_SCHEMA = "SIGE_PAY";
    public static final String PASSWORD = "YHQU2qx#x9x4";
    public static final String URL_STR = "jdbc:oracle:thin:@//192.168.1.104:1521/des.tecnomty.com";
    public static final String DATASOURCE_NAME = "jdbc/SIGETRCDS";
    public static final String MARIADB_DO_SCHEMA = "root";
    public static final String MARIADB_PASSWORD = "ttrc_L20";
    public static final String ENVIROMENT = "DEVELOPMENT";*/
    
    public static final boolean DATA_SOURCE_CONNECTION = false;
    public static final String DO_SCHEMA = "SIGE_PAY";
    public static final String PASSWORD = "YHQU2qx#x9x4"; //187.216.33.19
    public static final String URL_STR = "jdbc:oracle:thin:@//192.168.2.11:1525/SIGE.GRUPOSIMSA.COM.MX";
    public static final String DATASOURCE_NAME = "jdbc/SIGETRCDS";
    public static final String MARIADB_DO_SCHEMA = "root";
    public static final String MARIADB_PASSWORD = "ttrc_L20";
    
    //public static final String ENVIROMENT = "PRODUCTION";
    public static final String ENVIROMENT = "DEVELOPMENT";
    
    public static final boolean FALSE_DATA_SOURCE_CONNECTION = true;
    public static final String NULL = null;
    public static final String CAD_VACIO = "";
    public static final String CAD_BCO = " ";
    public static final String[] EMPTY_STR_ARR = new String[] { };
    
    public static final long SUPER_USUARIO_ID = 1;
    
    public static final String SIGE_TRC = "SIGE_TRC";
    public static final String PASSWORD_TRC = "SIGE+trc.20";
    public static final String SIGE_MEX = "SIGE_MEX";
    public static final String PASSWORD_MEX = "SIGE+mex.20";
    public static final String SIGE_CUE = "SIGE_CUE";
    public static final String PASSWORD_CUE = "SIGE+cue.20";
    public static final String SIGE_PUE = "SIGE_PUE";
    public static final String PASSWORD_PUE = "SIGE+pue.20";
    public static final String SIGE_LMM = "SIGE_LMM";
    public static final String PASSWORD_LMM = "SIGE+lmm.20";
    public static final String SIGE_VER = "SIGE_VER";
    public static final String PASSWORD_VER = "SIGE+ver.20";
    public static final String SIGE_CEN = "SIGE_CEN";
    public static final String PASSWORD_CEN = "SIGE+cen.20";
    public static final String SIGE_MID = "SIGE_MID";
    public static final String PASSWORD_MID = "SIGE+mid.20";
    public static final String SIGE_HMO = "SIGE_HMO";
    public static final String PASSWORD_HMO = "SIGE+hmo.20";
    
    
    public static final String SIGE_TRC_DEV = "SIGE_TRC";
    public static final String PASSWORD_TRC_DEV = "ttrc_L20";
    public static final String SIGE_MEX_DEV = "SIGE_MEX";
    public static final String PASSWORD_MEX_DEV = "ttrc_L20";
    public static final String URL_STR_DEV = "jdbc:oracle:thin:@//192.168.1.104:1521/des.tecnomty.com";
    
    //Queries Constantes de temas
    public static final String GET_ALL_THEMES = "SELECT * FROM THEME_SKIN";
    public static final String ACTIVE_THEME = "SELECT SKIN_NAME from THEME_SKIN WHERE STATUS = 'ACTIVO'";
    public static final String DEACTIVATE_THEME = "UPDATE THEME_SKIN SET STATUS = 'INACTIVO' WHERE STATUS = 'ACTIVO'";
    public static final String UPDATE_ACTIVE_THEME = "UPDATE THEME_SKIN SET STATUS = 'ACTIVO' WHERE SKIN_NAME = ?";

    public static final SimpleDateFormat DATE_FORMAT = 
        new SimpleDateFormat("dd/MM/yyyy");
    public static final SimpleDateFormat COMERCIAL_CALENDAR_FORMAT = 
        new SimpleDateFormat("yyyyMM");
    public static final SimpleDateFormat HOUR_FORMAT = 
        new SimpleDateFormat("HH:mm:ss");
    public static final SimpleDateFormat HOUR_FORMAT_AFIRME = 
        new SimpleDateFormat("HHmmss");
    public static final SimpleDateFormat DATE_AFIRME_CREDITO = 
        new SimpleDateFormat("ddMMyyyyHHmmss");
    public static final SimpleDateFormat TIME_FORMAT = 
        new SimpleDateFormat("dd/MM/yy HH:mm:ss");
    public static final SimpleDateFormat REPORTS_FORMAT = 
        new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    public static final SimpleDateFormat DATE_TIME_FORMAT = 
        new SimpleDateFormat("dd/MM/yyyyHH:mm");
    public static final SimpleDateFormat DATE_TIME_FORMAT2 = 
        new SimpleDateFormat("dd/MM/yyyy_hh_:_mm_aa");
    public static final SimpleDateFormat ANSWER_TIME_FORMAT = 
        new SimpleDateFormat("MM-dd-yyyy_HH:mm");
    public static final SimpleDateFormat SORIANA_DATE_FORMAT = 
        new SimpleDateFormat("ddMMyyyy");
    public static final SimpleDateFormat DOMICILIACION_DATE_FORMAT = 
        new SimpleDateFormat("yyyyMMdd");
    public static final SimpleDateFormat DOMICILIACION_VENCIMIENTO_DATE_FORMAT = 
        new SimpleDateFormat("yyyyMMdd");
    public static final SimpleDateFormat DOMICILIACION_FILENAME_DATE_FORMAT = 
        new SimpleDateFormat("ddMMyy");
    public static final SimpleDateFormat TDC_DATE_FORMAT_AFIRME = 
        new SimpleDateFormat("ddMMyyyy");
    public static final SimpleDateFormat MONTH_DATE_FORMAT = 
        new SimpleDateFormat("MMMM", new Locale("es", "mx"));
    public static final SimpleDateFormat PERIOD_DATE_FORMAT = 
        new SimpleDateFormat("dd MMMM yyyy", new Locale("es", "mx"));
    public static final DecimalFormat CURRENCY_FORMAT_SAT = 
        new DecimalFormat("0000000000.000000");
    public static final DecimalFormat CURRENCY_FORMAT = 
        new DecimalFormat("$#,##0.00");
    public static final DecimalFormat CURRENCY_FORMAT_WITHOUT_SIGN_COMMA = 
        new DecimalFormat("##0.00");
    public static final SimpleDateFormat HSBC_DATE_FORMAT = 
        new SimpleDateFormat("yyyyMMdd");
    public static final SimpleDateFormat HSBC_DATEHOUR_FORMAT = 
        new SimpleDateFormat("yyyyMMddHH:mm:ss");
    public static final SimpleDateFormat HSBC_DATE_DAY = 
        new SimpleDateFormat("dd");
    public static final SimpleDateFormat HSBC_DATE_FORMAT2 = 
        new SimpleDateFormat("dd/MM/yyyy"); 
    public static final SimpleDateFormat HSBC_DATEHOUR_FORMAT2 = 
        new SimpleDateFormat("dd/MM/yyyyHH:mm:ss"); 
    public static final SimpleDateFormat BANORTE_DATE_FORMAT = 
        new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat BANORTE_DATEHOUR_FORMAT = 
        new SimpleDateFormat("yyyy-MM-ddHH:mm:ss");
    public static final SimpleDateFormat BANORTE_DATE_FORMAT_NVO = 
        new SimpleDateFormat("yyyyMMdd");
    public static final SimpleDateFormat BANORTE_DATEHOUR_FORMAT_NVO = 
        new SimpleDateFormat("yyyyMMddHH:mm:ss");
    public static final SimpleDateFormat BANCOMER_DIA_DIA_DATE_FORMAT = 
        new SimpleDateFormat("ddMMyy");
    public static final SimpleDateFormat BANCOMER_DIA_DIA_DATEHOUR_FORMAT = 
        new SimpleDateFormat("ddMMyyHH:mm:ss");
    public static final SimpleDateFormat SCOTIABANK_DATE_FORMAT = 
        new SimpleDateFormat("yyyyMMdd");
    public static final SimpleDateFormat SCOTIABANK_DATEHOUR_FORMAT = 
        new SimpleDateFormat("yyyyMMddHH:mm:ss");
    public static final SimpleDateFormat TDC_DATE_FORMAT = 
        new SimpleDateFormat("MMddyyyy");
    public static final SimpleDateFormat LAYOUT_BANORTE_DATE_FORMAT = 
        new SimpleDateFormat("yyyyMMdd");
    public static final SimpleDateFormat DATE_FORMAT_LAYOUT = 
        new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat TDC_AFIRME_DATE= 
        new SimpleDateFormat("ddMMyyyyHHmmss");
        
    public static final String FILTER_IS_NULL = "FILTER_IS_NULL";        
    public static long FILTER_IS_NULL_LONG = -99999;
    public static final Double FILTER_IS_NULL_D = new Double(-99999);
    public static final String SECUENCIA_NOMBRE="NOMBRE";
    public static final String SECUENCIA_FECHA="FECHA";
    public static final String SALTO_DE_LNEA_ORACLE = "\\r\\n";
    public static final String SALTO_DE_LINEA_CORREO = "\r\n";

    public static final String TIPO_RESIDENCIALES = "RESIDENTIAL_TYPES";
    public static final String XML_EXTENSION = ".xml";
    public static final String PDF_EXTENSION = ".pdf";
    public static final String EXTENSION_FLAG = "1";
    public static final String RFC_GENERICO = "XAXX010101000";
    public static final String CFDI_REGIMEN_GENERICO = "616";
    public static final String SINRFC = " Existen cuentas no residenciales sin RFC. ¿Desea continuar? ";
    public static final String CUENTAS_CONGELADAS = " Existen {0} cuentas congeladas. ¿Desea continuar? ";
    public static final String SINRFC2 = " El cliente asociado al folio que intenta facturar no tiene RFC. Al generar la factura se utilizará el RFC genérico";
    public static final String SINRFC3 = " El cliente asociado a la cuenta no tiene RFC. Al generar la factura se utilizará el RFC genérico";
    public static final String SINRFC4 = " El cliente asociado al folio no tiene RFC. Al generar la factura se utilizará el RFC genérico";
    public static final String REPORTE_DUPLICADO="El reporte ya ha sido generado anteriormente. ¿Desea volver a generarlo?";
    public static final String ROL_ASIGNADO="Imposible agregar el usuario con el rol, posiblemente ya se haya asignado el rol al usuario. Intente de nuevo.";
    public static final String ROL_DUPLICADO="Ya existe un rol con ese nombre. Por favor capture otro.";
    public static final String PERMISO_ASIGNADO="Imposible agregar el permiso, posiblemente ya se haya asignado éste permiso a otro rol. Intente de nuevo.";
    public static final String CORRECTO="¡Datos capturados correctamente!";
    public static final String ADD_INFO_TIMB = " Existen cuentas no con información adicional para timbrar. ¿Desea continuar? ";
    public static final String TODO = " ";
    public static final String ACTIVO = "A";
    public static final String INACTIVO = "I";
    public static final String INACTIVO_B = "B";
    public static final String SI = "S";
    public static final String NO = "N";
    public static final String AMBOS = "AMBOS";
    public static final String COMPANY_ACTIVO = "1";    
    public static final String VERDADERO = "V";
    public static final String DISTRIBUTION_XML = "XML_DISTRIBUTION";
    public static final String DISTRIBUTION_XML_PAY = "XML_DISTRIBUTION_PAY";
    public static final String FALSO = "F";
    public static final String FISICA = "FISIC";
    public static final String MORAL = "MORAL";
    public static final String ACTIV = "ACTIVO";
    public static final String INACTIV = "INACTIVO";
    public static final String ESSI = "Si";
    public static final String ESNO = "No";
    public static final String ESCANCELADO = "Cancelado";
    public static final String OTE="OTE";
    public static final String PTE="PTE";
    public static final String NTE="NTE";
	public static final String SUR="SUR";
    public static final String INFORMACION_INSYS="Los datos que el usuario capturara a continuacion, formaran parte de la Factura de la Empresa.";
    public static final String ACTIVO_FILE = "ACTIVOFILE";
    public static final String ALTA = "ALTA";
    public static final String UNKNOW = "U";
    public static final String USER_SYSTEM = "SYSTEM";
    public static final String EN_PROCESO = "EN PROCESO";
    public static final String COBRADO = "COBRADO";
    public static final String U = "U";
    public static final String V = "V";
    public static final String F = "F";
    public static final String MOT_RECH_ACEPT = "00";
    public static final String ORG_GNN = "1";
    public static final String PAGO_EXHIBICION = "Pago en una sola exhibicion";
    public static final String NUMBER_CERTIFICATE = "NUMBER_CERTIFICATE";
    public static final String INGRESO = "ingreso";
    public static final String CFDI_DOC_TYPE = "v3.2";
    public static final String CFDI_DOC_TYPE_33 = "v3.3";
    public static final String CFDI_VERSION_40 = "4.0";
    public static final String RFC_COMPANY = "RFC_COMPANY";
    public static final String RFC_OUT = "RFC_OUT";
    public static final String UBICACION_FACTURA = "FACT_UBICACION";
    public static final String UBICACION_FACTURA_CVE = "CVE_UBICACION";
    public static final String REGIMEN_FACTURA = "REGIMEN_SAT";
    public static final String NOMBRE_EMPRESA = "NOMBRE_EMPRESA";
    public static final String COMPANY_STREET = "COMPANY_STREET";
    public static final String COMPANY_EXT_NUMBER = "COMPANY_EXT_NUMBER";
    public static final String COMPANY_EXT_NUM_COL = "COMPANY_EXT_NUM_COL";
    public static final String COMPANY_REZID_ZONE = "COMPANY_REZID_ZONE";
    public static final String EXECUTE_CITY = "EXECUTE_CITY";
    public static final String COMPANY_CITY = "COMPANY_CITY";
    public static final String COMPANY_STATE = "COMPANY_STATE";
    public static final String COMPANY_COUNTRY = "COMPANY_COUNTRY";
    public static final String COMPANY_CP2 = "COMPANY_CP2";
    public static final String TRANSFER_KEY = "TRANSFER_KEY";
    public static final String NAME_SERIE = "A";
    public static final String ADEUDO_ANTERIOR = "ADEUDO ANTERIOR";
    public static final String FACTURA_CANCELADA = "CANCELADO";
    public static final String FACTURA_PROCESADA = "PROCESADO";
    public static final String DIGESTION_ENCRYPTION = "DIGESTION_ENCRYPTION";
    public static final String DIRECTORY_PATH_FACT = "DIRECTORY_PATH_FACT";
    public static final String DIRECTORY_PATH_FOLDER = "DIRECTORY_PATH_FLDER";
    public static final String DIRECTORY_PATH_CBB = "DIRECTORY_PATH_CBB";//Path de xml de proceso de facturacion
    public static final String DIRECTORY_PATH_XML = "DIRECTORY_PATH_XML";//Path de xml de proceso de facturacion
    public static final String DIRECTORY_PATH_PAY = "DIRECTORY_PATH_PAY"; //Path de xml de proceso de pagos
    public static final String DIR_PATH_XML_CLIENTE = "DIR_PATH_XML_CLIENTE";//Path de xml de factura electronica de cliente
    public static final String DIR_PATH_XML_CN_ACC = "DIR_PATH_XML_CN_ACC";//Path de xml de notas de credito para cuenta
    public static final String DIR_PATH_XML_CN_FOL = "DIR_PATH_XML_CN_FOL";//Path de xml de notas de credito para folios
    public static final String DIR_PATH_XML_CN_ANT = "DIR_PATH_XML_CN_ANT";//Path de xml de notas de credito por aplicación de anticipo
    public static final String DUE_MINIM_VALUE = "DUE_MINIM_VALUE";
    public static final String PERIOD_STARTS_CFDI = "PERIOD_STARTS_CFDI";
    public static final String NET_VERIFIER_VALID = "NET_VERIFIER_VALID";
    public static final String DBUSR_REPORTS = "DBUSR_REPORTS";
    public static final String REP_PREFIX_NAME = "REP_PREFIX_NAME";
    public static final String CBB_TYPE_FACTURA = "Factura";
    public static final String CBB_TYPE_FACTURA_CLIENTE = "FacturaCliente";
    public static final String CBB_TYPE_CNOTE = "NotaCredito";
    public static final long MAN = 0;
    public static final long AUT = 1;
    public static final long AUTA = 0;
    public static final long BANK_TDC_FLAG_ACTIVO = 1;
    public static final long CON_FACTURA_NORMAL_FLAG = 0;
    public static final long CON_FACTURA_BLOQUE_FLAG = 1;
    public static final long RTE_FACTURA_NORMAL_ID = 1;
    public static final String CONSUM = "CONSUMIDO"; // ESTATUS PARA SECUENCIAS CONSUMIDAS
    public static final String PORACT= "POR ACTIVAR"; // ESTATUS PARA SECUENCIAS SIN USO
    public static final String CLIENTES_NUEVOS= "CLIENTES NUEVOS";    // TIPO DE LAYOUT PARA BANORTE
    public static final String FACTURAS_POR_MES="FACTURAS POR MES";  //TIPO DE LAYOUT PARA BANORTE
	public static final long CERO = 0;
    public static final long ID_BANCOMER_DOM = 12; //ID DE BANCOMER
	//public static final long CLAVE_BANCO_AFIRME = 22;
    public static final long ID_AFIRME_DOM = 62; //ID DE AFIRME
    public static final long ID_HSBC_DOM = 21; //ID DE HSBC
    public static final int HSBC_CONS_DIA_L = 5;
    public static final String HSBC_CREDITO = "C"; 
    public static final String HSBC_DEBITO = "D";
    public static final String HSBC_UNO = "00001";
    public static final String HSBC_C_NAME = "HSBC-C";
    public static final String HSBC_D_NAME = "HSBC-D";
    public static final int HSBC_DAY_INICIO_SEMANA = 1;
    public static final int HSBC_DAY_FINAL_SEMANA = 6;
    public static final int HSBC_DAY_FINAL_SABADO = 7;
    public static final int HSBC_DAY_SEMANA = 1;
    public static final int HSBC_DAY_VIERNES = 3;
    public static final int HSBC_DAY_SABADO = 2;
    
    public static final String HSBC_TIPOCUENTA_DEBITO = "03";
    public static final String HSBC_TIPOCUENTA_CHEQUE = "01";
    public static final String HSBC_TIPOCUENTA_CLABE = "40";
    public static final String HSBC_TIPOCUENTA_CREDITO = "05";
    public static final long CLAVE_BANCO_AFIRME = 62;
    public static final String EXTENSION_AFIRME_ENVIO = ".ftp"; //EXTENSION DEL ARHICVO QUE SE ENVIA
    public static final String EXTENSION_AFIRME_RESPUESTA = ".res"; //EXTENSION DEL ARCHIVO DE RESPUESTA
    public static final String HSBC_LEYENDA_ORIGINADOR = "PAGO DE GAS NATURAL";
    public static final long PROC_INVOICE_FLAG = 1;
    /*|************************************************************************************************************************************************************|*/
    /*|ESTOS SON MENSAJES ACTIVADOS POR ALGUN ACTION O MANAGER QUE EVENTUALMENTE SE MUESTRAN EN PANTALLA(Ya sea como Alertas o Etiquetas)*/
    /*|*/
    public static final String PAGO_ACTIVO = "EN PAGO";
    public static final String PAGO_PROCESO = "APLICANDO PAGO";
    public static final String SUBSISTEMA_SECTOR_EXISTENTE = "El Subsistema-Sector que intenta agregar ya existe.";
    public static final String POR_ACTIVAR = "POR ACTIVAR";    
    public static final String CUENTAS_FACTURADAS = "Cuentas Facturadas: ";
    public static final String TipoFactor = "Tasa";
    public static final String Moneda = "MXN";
    public static final String Impuesto = "002";
    public static final String CFDI_EXPORTACION_NO = "01";
    public static final String CFDI_OBJETO_IMPUESTO_SI = "02";
    public static final String CFDI_OBJETO_IMPUESTO_NO = "01";
    public static final String Regimen = "609";
    public static final String TipoRelacion = "01";
    public static final String CFDI_TIPO_SUSTITUCION_CFDI_PREVIOS = "04";
    public static final String CFDI_TIPO_RELACION_APLICACION_EGRESO = "07";
    public static final String CFDI_MOTIVO_CANCELA_01 = "01";
    public static final String CFDI_MOTIVO_CANCELA_02 = "02";
    public static final String ESTATUS_AJUSTE_CFDI = "AJUSTE CFDI EN PROCESO";
    public static final String TasaImp = "16";
    public static final String MetodoPago = "PPD";
    public static final String METODO_PAGO_PUE = "PUE";
    public static final String FORMA_PAGO_POR_DEFINIR = "99";
    public static final String FORMA_PAGO_APLICACION_EGRESO = "30";
    public static final String FORMA_PAGO_PAGOS_NA = "NA";
    public static final String TipoCambio = "1";
    public static final String CveRegimenFiscal = "CVE_REGIMEN_FISCAL";
    public static final String DESCRIPCION_EGRESO = "Aplicación de Anticipo";
    public static final DecimalFormat TASA_FORMAT_SAT = 
           new DecimalFormat("0.000000");
    public static final DecimalFormat TASA_FORMAT_SAT_TAX = 
           new DecimalFormat("0.00");
    public static final String CFDI_TASA_8 = "0.080000";
    public static final String CFDI_TASA_16 = "0.160000";
    public static final String MonedaPago = "XXX"; 
    public static final String VERSION_PAGO_20 = "2.0";
    public static final String ClaveProdServ = "84111506"; 
    public static final String ClaveUnidad = "ACT";
    public static final String Descripcion = "Pago";
    public static final String EFECTIVO_PAGO = "01";
    public static final String CHEQUE_PAGO = "02";
    public static final String TRANSFERENCIA_ELECTRONICA_PAGO = "03";
    public static final String POR_DEFINIR_PAGO = "99";
    public static final String CANTIDAD_PAGO = "1";
    public static final String VERSION = "1.0";
    public static final String VERSION_PAGO20 = "2.0";
    public static final String PAYMENT_STATUS_APLICADO = "APLICADO";
    public static final String PAYMENT_STATUS_POR_APLICAR = "POR APLICAR"; 
    public static final String USO_CFDI_P01 = "P01";
    public static final String USO_CFDI_PAGOS = "CP01";
    public static final String DESCRIPCION_INGRESO = "Anticipo del bien o servicio";
    public static final String NO_APLICA = "NO APLICA";
    public static final String CANTIDAD_INGRESO = "1";
    public static final String PERC_TAXES = "0.160000";
    public static final double CANTIDAD_MENOS_IVA = 1.16;
    public static final double CANTIDAD_IVA = 0.16;
    public static final String ADELANTADO = "ADELANTADO";
    public static final String PAGO = "P";
    public static final String ANTICIPO = "PANT";
    public static final String PAYMENT_BALANCE_ADELANTO = "ADELANTO";
    public static final String PAYMENT_BALANCE_NORMAL = "NORMAL";
    public static final long Cancelled_Flag = 0;
    //public static final String EN_PROCESO_DE_CANCELACION = "EN PROCESO DE CANCELACION";
    //public static final String RECHAZADA = "RECHAZADA";
    public static final String CANCELADO_C = "CANCELADO";
    public static final String FISICO = "FISICO";
    public static final String EMAIL = "CORREO ELECTRONICO";
    public static final long PERIOD_FLAG = 1;
    //mts status cancelado
    public static final long MTS_STATUS_CANCELADO = 2;
	//PAGO status cancelado
    public static final String CE_PAGO_CANCELADO = "CANCELADO";
    
    /*
    public static final String CARGOS_LIMPIEZA_GENERADOS = 
        "Cargos de Limpieza generados satisfactoriamente.";
    
    public static final String IMPOSIBLE_GENERAR_CL = 
        "Faltan saldos de Limpieza por actualizar. Imposible generar los cargos.";
    */
    public static final String FUERA_PERIODO = " Fuera del periodo ";
    /*|*/
    public static final String SUBSISTEMA = " Subsistema ";
    /*|*/
    public static final String SECTOR = " Sector ";
    /*|*/
    public static final String OTMS_GENERADAS = 
        "Órdenes de Micromedición Generadas: ";
    /*|*/
    public static final String NO_SE_GENERARON_OTMS = 
        "No se generó ninguna Órden de Micromedición";
    /*|*/
    public static final String OTMS_NO_GENERADAS = 
        " Órdenes de Micromedición no generadas por tener algún trabajo pendiente: ";
    /*|*/
    public static final String ERROR_ACTUALIZACION_ACCION_JURIDICO = 
        "Alerta: Las Acciones son Secuenciales, no Puede Regresar o Pasar por Alto una Accion";
    /*|*/
    public static final String USUARIO_EXISTENTE_DESPACHOS = 
        "No se pudo agregar el despacho. Ya existe el Nombre de Usuario: ";
    /*|*/
    public static final String USUARIO_EXISTENTE_DESPACHOS_2 = 
        ". Favor de intentar con otro";
    /*|*/
    public static final String SELECCIONE = "Seleccione...";
    /*|*/
    public static final String RUTAS_GENERADAS = " Rutas Generadas: ";
    /*|*/
    public static final String LECTURAS_REGISTRADAS = 
        " Lecturas registradas satisfactoriamente";
    /*|*/
    public static final String FALTAN_DATOS = "Faltan %n% datos obligatorios.";
    /*|*/
    public static final String SUB_SEC_WRONG_REG = "Existen %n% registros con subsistema-sector incorrecto.";
     /*|*/
    public static final String SUB_SEC_WRONG_ACC = "Existen %n% cuentas que no pertenecen a este subsistema-sector.";
     /*|*/
    public static final String PARSE_ERROR = "Existen %n% registros con algun dato con formato incorrecto.";
     /*|*/
    public static final String COMPLETOS = "Completos:";
    /*|*/
    public static final String INCOMPLETOS = "Incompletos:";
    /*|*/
     public static final String SIN_CAPTURAR = "Sin Capturar:";
     /*|*/
    public static final String FECHA_LECTURA_INCORRECTA = 
        "La fecha de lectura esta fuera del periodo comercial";
    /*|*/
     public static final String ERROR_DIRECTORIO_LECTURA = 
         "No existe el directorio donde se almacenan los archivos de lecturas.";
     /*|*/
    public static final String FECHAS_INCORRECTAS = "|FECHAS INCORRECTAS|";
    /*|*/
    public static final String ALERTA_FECHAS_INCORRECTAS = 
        "ALERTA: FECHAS INCORRECTAS";
    public static final String TERMINO_PERIODO_LECTURAS = 
        "|TERMINÓ PERIODO DE LECTURA|";
    /*|*/
    public static final String CUENTA = "La cuenta ";
    /*|*/
    public static final String LECTURA_CAPTURADA = 
        " ya tiene una lectura capturada para este periodo comercial";
    /*|*/
    public static final String NO_PERTENECE = " no pertenece al ";
    /*|*/
    public static final String NO_EXISTE = " no existe";
    /*|*/
    public static final String IMPOSIBLE_EDITAR_DESPACHO = 
        "Imposible Editar, esta cuenta no tiene asignado Despacho";
    /*|*/
     public static final String CORRECTOS = "Correctos:";
     /*|*/
     public static final String ERRONEOS = " Erroneos:";
     /*|*/
    public static final String SIN_FACTURACION = 
        " Aun no se genera la Facturación";
    /*|*/
    public static final String PAGAR_CANCELACION_CUENTA = 
        "Para que la cuenta sea cancelada, favor de  realizar el pago correspondiente en Ventanillas con el No, de Folio: ";
    /*|*/
    public static final String CANCELACION_CUENTA_SALDADA = 
        "Sus cargos han sido saldados, la cuenta fue cancelada exitosamente";
    /*|*/
    public static final String SIN_DESPACHO = "SIN DESPACHO";
    /*|*/
    public static final String SIN_ACCION = "SIN ACCION";
    /*|*/
    public static final String LECTURISTA_INCORRECTO = 
        "LECTURISTA INCORRECTO: ";
    /*|*/
    public static final String ERROR_LECTURA = "* ERROR DE LECTURA";
    /*|*/
    public static final String SIN_ARCHIVOS = "SIN ARCHIVOS";
    /*|*/
    public static final String SIN_LECTURAS_QUE_VALIDAR = 
        "SIN LECTURAS QUE VALIDAR";
    /*
    public static final String LIMPIEZA_IMPORTE = "IMPORTE LIMPIEZA";

    public static final String LIMPIEZA_REZAGO = "REZAGO LIMPIEZA";

    public static final String LIMPIEZA_OTROS = "MULTAS, GASTOS, COBRANZA";
    
    public static final String LIMPIEZA_SUBSIDIO = "(-) SUBSIDIO";
    
    public static final String LIMPIEZA_INSEN = "(-) INSEN";
    
    public static final String LIMPIEZA_DESCUENTO = "(-) DESCUENTO";
    
    public static final String LIMPIEZA_PAGO = "(-) CANTIDAD PAGADA";
    */
    public static final String ARCHIVOS_GENERADOS = 
        "Archivos Generados Satisfactoriamente";
    /*|*/
    public static final String LECTURAS_SIN_VALIDAR = 
        " lecturas sin validar o en inspección. Imposible cerrar el periodo de Validación de Lecturas.";
    /*|*/
    public static final String CUENTAS_SIN_LECTURA = 
        " cuentas sin lectura ¿Desea Continuar?  ";
    /*|*/
    public static final String ERROR_INCREMENTO_TARFIFA = 
        "IMPOSIBLE REALIZAR INCREMENTO DE TARIFA, NO EXISTE EL PERIODO BASE SOLICITADO ";
    /*|*/
    public static final String OTM_CARGO_MEDIDOR = 
        "Imposible capturar la OTM, el cargo de medidor no pudo ser generado, favor de comunicarse con el departamento de sistemas";
    /*|*/
    public static final String MICRO_EMPLEADO_INEXISTENTE = 
        "El empleado ingresado no existe, favor de verificar";
    /*|*/
    public static final String MICRO_CAPTURA_CORRECTA = 
        "El resultado de micromedición fue capturado satisfactoriamente";
    /*|*/
    public static final String INSPECCIONES_CAPTURA_CORRECTA = 
        "El resultado de inspección fue capturado satisfactoriamente";
    /*|*/
    public static final String FACTIBILIDAD_ERROR = 
        "No se puede realizar su petición. Comuníquese con la administración del sistema.";
    /*|*/
    public static final String ADMON_CUENTAS_EMPLEADO_INEXISTENTE = 
        "El numero de Empleado Ingresado No Existe, Favor de Verificar";
    /*|*/
    public static final String ADMON_CUENTAS_CUENTA_ASIGNADA_INEXISTENTE = 
        "La cuenta asignada para la entrega no existe, Favor de verificar";
    /*|*/
    public static final String ADMON_CUENTAS_MEDIDOR_ASIGNADO = 
        "El medidor ingresado ya esta asignado a la cuenta ";
    /*|*/
     public static final String ADMON_CUENTAS_SELLO_ASIGNADO = 
         "El sello ingresado ya esta asignado a la cuenta ";
     /*|*/
    public static final String INSPECCIONES_NUMERO_INSPECCION = 
        "Su número de Inspección es: ";
    /*|*/
     public static final String EMERGENCIAS_NUMERO_EMERGENCIA = 
         "Su número de Emergencia es: ";
     /*|*/
      public static final String EMERGENCIAS_EXISTENTE = 
          "Imposible generar la emergencia, la cuenta tiene una orden de emergencia sin terminar ";
      /*|*/
    public static final String MICROMEDICION_NUMERO_MICROMEDICION = 
        "Su número de orden es: ";
    /*|*/
    public static final String FOLIO_CARGOS_CONTRATO = 
        "Imposible generar contrato, debe primero realizar los cargos correspondientes al folio solicitado ";
    /*|*/
    public static final String CALENDARIO_COMERCIAL_DATOS_EXISTENTES = 
        "Periodo para subsistema y sector ya existen ";
    /*|*/
    public static final String CALENDARIO_COMERCIAL_PERIODO_INVALIDO = 
        "No existe el Periodo anterior para ese subsistema y sector o no es un Periodo valido  ";
    /*|*/
    public static final String CALENDARIO_COMERCIAL_DATOS_CORRECTOS = 
        "Datos Capturados Correctamente ";
    /*|*/
    public static final String CAT_CONCEPTOS_CONCEPTOEXISTENTE = 
        "Los Precios del Concepto Solicitado ya han sido Capturados ";
    /*|*/
    public static final String LOTES_LOCALIZACION_EXISTENTE = 
        "El numero de localización capturado ya existe, favor de verificar";
    /*|*/
     public static final String DESCUENTOS_USUARIOS = 
         "Imposible asignar nivel de descuento ,el usuario ya tiene uno asignado";
     /*|*/
    public static final String CONTRATOS_CUENTA_ENTREGA_INACTIVA = 
        "La cuenta seleccionada de entrega se encuentra INACTIVA, favor de verificar";
    /*|*/
    public static final String CARATULA_FACTURACION_ALERTA = 
        "No Hay Datos Disponibles Para El Subistema y Sector Solicitado";
    /*|*/
    public static final String CLIENTE_ALTA = 
        "Cliente dado de alta satisfactoriamente con número ";
    /*|*/
     public static final String DEPARTAMENTO_EXISTENTE = 
         "Imposible registrar el departamento, el nombre ya existe ";
    /*|*/
     public static final String DESCRIPCION_CALLE_EXISTENTE = 
         "Imposible registrar la descripcion de la calle, el nombre ya existe ";
     /*|*/
     public static final String TRABAJO_EXISTENTE = 
         "Imposible registrar el titulo de empleo, el titulo ya existe ";
     /*|*/
      public static final String INTERIOR_EXISTENTE = 
          "Imposible registrar el Interior, el nombre ya existe ";
     /*|*/
     public static final String CUENTA_CLIENTE_INEXISTENTE = 
         "Imposible registrar la emergencia, la cuenta proporcionada no existe ";
    /*|*/
    public static final String LECTURA_CAPTURADA_MAYOR = 
        "La lectura capturada debe ser mayor que la lectura anterior ";
     /*|*/
    public static final String INSEN_FOLIO_INSEN = 
        "CAPTURA IMPOSIBLE, el folio insen ingresado ya esta activo en la cuenta ";
    /*|*/
    public static final String CAJA_EXTERNA_VALIDACION_ARCHIVO = 
        "Imposible integrar el archivo, el archivo se encuentra en estatus ";
    /*|*/
    public static final String GENERACION_CONTRATO_CUENTA_CREADA_1 = 
        "Se ha generado la cuenta ";
    /*|*/
    public static final String GENERACION_CONTRATO_CUENTA_CREADA_2 = 
        " satisfactoriamente, se recomienda generarle los cargos correspondientes a dicha cuenta ";
    /*|*/
    public static final String REZAGO_CAPTURA_CORRECTA = 
        "El resultado de la órden fue capturado satisfactoriamente";
    /*|*/
    public static final String VALIDA_DIAMETRO = 
        "Imposible asignar concepto al diametro, este diametro ya tiene uno asignado";
        
    public static final String FACTURA_CLIENTE_INEXISTENTE = 
    "El cliente ingresado no existe, favor de verificar";
    
    public static final String FACTURA_CLIENTE_COMPLETA = 
    "La factura se ha realizado exitosamente";
    
    public static final String FACTURA_CLIENTE_COMPLETA_CANCELADA = 
    "La factura se ha cancelado exitosamente";
    
    public static final String CLIENTE_YA_FACTURADO = 
    "Esta factura ya se imprimio o el Folio no existe. Favor de capturar otro Folio.";
    
    public static final String CLIENTE_DUPLICADO = 
    "La cuenta a la que pretende insertar ya tiene asociada una Tarjeta de Crédito. Intente con otra cuenta";
    public static final String NOSERIE_DUPLICADO = 
    "El medidor ya ha sido insertado. Intente con otro No. de serie y/o Marca";
    
    public static final String NOSERIE_SELLO_DUPLICADO = 
    "El sello ya ha sido insertado. Intente con otro No. de serie y/o Marca";
    
    public static final String ORDEN_TERMINADA = 
    "La orden no se encuentra EN CAMPO, favor de revisar su elección.";
    
    public static final String ERROR_FALTA_CONCEPTO = 
    "ERROR: No se encontró el precio del concepto para el cierre de la OT";
    
    /*|************************************************************************************************************************************************************|*/
    public static final String TITLE_HEADER_SHORT = "TITLE_HEADER_SHORT";   
    public static final String CONSUMIDO = "CONSUMIDO";
    public static final String TIPO_CONVENIO_M = "M";
    public static final String TIPO_CONVENIO_A = "A";
    public static final String TIPO_CONVENIO_C = "C";
    public static final String TIPO_CONVENIO_T = "T";
    public static final String OPERATION_BD_DELETE = "DELETE";
    public static final String OPERATION_BD_INSERT = "INSERT";
    public static final String RETENIDA = "RETENIDA";
    public static final String LIBRE = "LIBRE";
    public static final String MANUAL = "MANGUERA";
    public static final String AUTOM = "AUTOMATICO";
    public static final String AUTOMA = "AUTOMATICA";
    public static final String ABIERTO = "ABIERTO";
    public static final String CERRADO = "CERRADO";
    //public static final long RTE_ID_DOMESTICO = 1;
    //public static final long RTE_ID_COMERCIAL = 2;
    public static final String SCR_ID_IP_MODULES = "10100";
    public static final String INSPECCIONES = "Inspecciones";
    public static final String MICROMEDICION = "Medidores";
    public static final String DEPT_MICROMEDICION = "MICROMEDICION";
    public static final String ALMACEN = "ALMACEN";
    public static final String CAPTURA = "CAPTURA";
    public static final String CANCELADO = "CANCELADO";
    public static final String CANCELADO_POR_SISTEMA = "CANCELADO POR SISTEMA";
    public static final String POR_APLICAR = "POR APLICAR";
    public static final String APLICADO = "APLICADO";
    public static final String NO_APLICADO = "NO APLICADO";
    public static final String VENTANILLA = "VENTANILLA";
    public static final String CAJA_EXTERNA = "CAJA EXTERNA";
    public static final String EFECTIVO = "EFECTIVO";
    public static final String TARJETA = "TARJETA";
    public static final String CHEQUE = "CHEQUE";
    public static final String PENDIENTE = "PENDIENTE";
    public static final String REALIZADO = "POR DICTAMINAR";
    public static final String DICTAMINADO = "DICTAMINADO";
    public static final String ESOCIOECONOMICO = "ESTUDIO SOCIOECONOMICO";
    public static final String ESUPERVIVENCIA = "ESTUDIO DE SUPERVIVENCIA";
    public static final String INTERIOR = "INTERIOR";
    public static final String EXTERIOR = "EXTERIOR";
    public static final String VALIDACION_DE_LECTURAS = 
        "VALIDACION DE LECTURAS";
    public static final String POR_VALIDAR = "POR VALIDAR";
    public static final String MODIFICADA = "MODIFICADA";
    public static final String ORDEN_TRABAJO_CORTE = "1";
    public static final String ORDEN_TRABAJO_RECONEXION = "2";
    public static final String ORDEN_TRABAJO_INSTALACION_DL = "3";
    public static final String ACEPTADA = "ACEPTADA";
    public static final String ACEPTADA_CON_INSPECCION = 
        "ACEPTADA C/INSPECCION";
    public static final String EN_INSPECCION = "EN INSPECCION";
    public static final String INSPECCION_PENDIENTE = "INSPECCION PENDIENTE";
    public static final String POR_INSPECCIONAR = "POR INSPECCIONAR";
    public static final String REGISTRADA_MANUAL = "REGISTRADA MANUAL";
    public static final String REGISTRADA_ARCHIVO = "REGISTRADA ARCHIVO";
    public static final String REGISTRO_DE_LECTURAS = "REGISTRO DE LECTURAS";
    public static final String VALIDAR_FACTURACION = "VALIDAR FACTURACION";
    //public static final String EMITIR_TIMBRADO_CFDI = "EMITIR TIMBRADO CFDI";
    public static final String ENVIO_DE_FACTURAS = "ENVIO DE FACTURAS";
    public static final String TERMINADA = "TERMINADA";
    public static final long SELLO_STATUS_ALMACEN = 1;
    public static final long SELLO_STATUS_BAJA = 2;
    public static final long SELLO_STATUS_INSTALADO = 6;
    public static final String DEPARTAMENTO_STATUS_ACTIVO = "ACTIVO";
    public static final String CANCELADA = "CANCELADA";
    public static final String VERIFICADO = "VERIFICADO";
    public static final String CONSUMOS = "Consumos";
    public static final String RECARGOS = "Recargos";
    public static final String SERVICIOS = "Servicios";
    public static final String INSTALACION_MEDIDOR = "INSTALACION MEDIDOR";
    public static final String INSTALACIÓN_MEDIDOR = "INSTALACIÓN MEDIDOR";
    public static final String CAMBIO_MEDIDOR = "CAMBIO DE MEDIDOR";
    public static final String RETIRAR_MEDIDOR = "RETIRAR MEDIDOR";
    public static final String RETIRO_MEDIDOR = "RETIRO MEDIDOR";
    public static final String CE_PAGO_CARGADO = "CARGADO";
    public static final String CE_PAGO_POR_CARGAR = "POR CARGAR";
    public static final String CE_PAGO_POR_TIMBRAR = "POR TIMBRAR";
    public static final String CE_PAGO_PENDIENTE_DE_TIMBRAR = " PENDIENTE DE TIMBRAR";
    public static final String CE_PAGO_ERROR = "ERROR DE BUSQUEDA";
    public static final String CE_PAGO_EXCEPCION = "EXCEPTUADO";
    public static final long CE_CFDI_PAY_STATUS_NO_TIMBRADO = 0;
    public static final long CE_CFDI_PAY_STATUS_TIMBRADO = 1;
    public static final long CE_CFDI_PAY_STATUS_INCOMPLETO_PARA_TIMBRE = 3;
    public static final long SIN_LECTURA_ANM_ID = 26;
    public static final long SIN_SIN_CONSUMO_6_MESES_ANM_ID = 25;
    public static final long CON_ID_RECONEXION = 8;
    public static final long CACT_CORTE = 1;
    public static final long MEDIDOR_RECICLADO_ANM_ID = 14;
    public static final String NORMAL = "NORMAL";
    public static final String ANTICIPADO = "ANTICIPADO";
    public static final long STATUS_DISPOSITIVO_LIMITADOR_NORMAL = 1;
    public static final long STATUS_DISPOSITIVO_LIMITADOR_LIMITADO = 2;
    public static final long STATUS_DISPOSITIVO_CORTADO = 3;
    public static final long DEPT_FACTURACION = 1;
    public static final long DEPT_COBRANZA = 2;
    public static final long DEPT_SISTEMAS = 3;
    public static final long TAC_ID_NORMAL = 0;
    public static final long TAC_ID_INSEN = 9;
    public static final String REZAGO = "REZAGO";
    //public static final long PROC_INVOICE_FLAG = 1;
    //public static final long TAC_ID_CANCELACION_DE_IMPORTES_GOBIERNO = 8;
    //public static final long GENERACION_INSPECCION_ID = 4;
    //public static final long POPULAR_RZN_TYPE_ID = 2;
    //public static final long PROLETARIA_RZN_TYPE_ID = 3;
    public static final String GENERACION_DE_ORDENES_PARA_MICROMEDICION = 
        "GENERACION DE ORDENES PARA MICROMEDICION";
    public static final String GENERACION_DE_CARGOS_DE_FACTURACION = 
        "GENERACION DE CARGOS DE FACTURACION";
    /*public static final String GENERACION_DE_CARGOS_DE_LIMPIEZA = 
        "GENERACION DE CARGOS DE LIMPIEZA";*/
    public static final String GENERACION_DE_ARCHIVOS_A_DOMICILIAR = 
        "GENERACION DE ARCHIVOS A DOMICILIAR";
    public static final String EMITIR_TIMBRADO_CFDI = "EMITIR TIMBRADO CFDI";
    public static final String EMISION_TIMBRADO_EJECUCION = "EMISION DE TIMBRADO EN EJECUCION";
    public static final String EMITIR_FACTURACION = "EMITIR FACTURACION";
    public static final String EMISION_EJECUCION = "EMISION EN EJECUCION";
    public static final String ENVIAR_CORREOS = "ENVIO DE FACTURAS";
    public static final String AGREGAR_ADDENDA = "AGREGAR ADDENDA";
    public static final String GENERACION_FACTURAS_IND = "GENERACION DE FACTURAS INDIVIDUALES";
    public static final String CORTE = "CORTE";
    public static final String RECONEXION = "RECONEXION";
    public static final String INSTALACION_DL = "INSTALACION DISPOSITIVO LIMITADOR";
    public static final String ACTUALIZADO = "ACTUALIZADO";
    public static final String CONTRATO_PAGADO = "CONTRATO PAGADO";
    public static final String CAMBIO_NOMBRE_PAGADO = 
        "CAMBIO DE NOMBRE PAGADO";
    public static final String CNA_PAGADO = "CNA PAGADO";
    public static final String CANCELA_CUENTA_PAGADO = 
        "CANCELACION CUENTA PAGADO";
    public static final String NORTE = "NORTE";
    public static final String SURR = "SUR";
    public static final String ORIENTE = "ORIENTE";
    public static final String PONIENTE = "PONIENTE";
    public static final String CAPTURA_TALON = "CAPTURA TALON";
    public static final String CARGA_ARCHIVO = "CARGA ARCHIVO";
    public static final String PAGO_AUTOMATICO = "PAGO_AUTOMATICO";
    public static final String SERVICE_PATH = "SERVICE_PATH";
    public static final String IMAGES_ANM_PATH = "IMAGES_ANM_PATH";
    public static final String IMAGES_PATH = "IMAGES_PATH";
    public static final String SERVICE_REPORTS_PATH = "SERVICE_REPORTS_PATH";
    public static final String SERVICE_REPORTS_LOCAL_PATH = "SERVICE_REPORTS_LOCAL_PATH";
    public static final String INT_SERVICE_PATH = "INT_SERVICE_PATH";
    public static final String POR_REVISAR = "POR REVISAR";
    public static final String PORPAGAR = "POR PAGAR";
    public static final String POR_PAGAR = "POR PAGAR";
    public static final String POR_VERIFICAR = "POR VERIFICAR";
    public static final String POR_IMPRIMIR = "POR IMPRIMIR";
    public static final String EN_CAMPO = "EN CAMPO";
    public static final String EN_PDA = "EN PDA";
    public static final String CON_RESULTADO = "CON RESULTADO";
    public static final String DESCUENTO_POR_REDONDEO = 
        "DESCUENTO POR REDONDEO";
    public static final String CARGO_POR_REDONDEO = "CARGO POR REDONDEO";
    public static final String PAGADO = "CNA PAGADO";
    public static final long PAGADO_0 = 0;
    public static final long PAGADO_1 = 1;
    public static final String EN_FIRMA = "EN FIRMA";
    public static final String FIRMADO = "FIRMADO";
    public static final String ENTREGADO = "ENTREGADO";
    public static final String PREORDEN = "PREORDEN";
    public static final String ACLARACIONES = "ACLARACIONES";
    public static final String MET_ID_CERO = "0";
    public static final String VENT_DIAS_RECARGO = "NUM_DAYS_SURCHARGE";
    public static final String UNATINA = "1 TINA";
    public static final String DOSTINA = "2 TINAS";
    public static final String ARCHIVO_ERROR_DE_PROCESO = "ERROR DE PROCESO";
    public static final String ARCHIVO_EN_PROCESO = "EN PROCESO";
    public static final String ARCHIVO_PROCESO_TERMINADO = "PROCESO TERMINADO";
    public static final String WS_CFDI_ATTEMPTS = "WS_CFDI_ATTEMPTS";
    //public static final int TAMAÑO_OPTIMO_LINEA = 213;
    public static final long BANCOMER_BANKS_ID = 12;
    public static final String TIMEOUT_SECONDS_MAIL= "TIMEOUT_SECONDS_MAIL";
    public static final String TIMEOUT_SECONDS_TIMB= "TIMEOUT_SECONDS_TIMB";
    public static final String TIMBRAR_PAGOS_CFDI = "TIMBRAR PAGOS CFDI";
    
    public static long BAT_ID_CREDITO = 50;
    public static long INS_RESULT_PREP_CORRECT = 20;
    public static long INS_RESULT_PREP_INCORRECT = 21;
    public static final long JOBID_INSTALA_MED = 3;
    public static final long JOBID_CAMBIO_MED = 2;
    public static final long JOBID_REINSTALA_MED = 14;
    public static final long JOBID_CAMBIO_SELLO = 15;
    public static final long JOBID_TOMA_LECTURA = 10;
    public static final long JOBID_CORTES_REC = 11;
    public static final long JOBID_MANTENIMIENTO = 12;
    public static final long JOBID_CAMBIO_VALVULA = 13;
    //public static final long JOBID_REINSTALA_MED = 5;
    public static final long JOBID_RETIRA_MED = 7;
    public static final long JOBID_PRUEBA_MED = 8;
    public static final long JOBID_OBSERVACIONES = 9;
    public static final long JOBFLAG_2 = 2;
    public static final long CERRADO_ANM_ID = 1;
    public static final long NORMAL_ANM_ID = 0;
    public static final long ID_SUPERUSUARIO_DESC = 1;
    public static final long SIN_MEDIDOR_ANM_ID = 27;
    public static final long CANCELACION_CUENTA_ANM_ID = 3;
    //public static final long DIRECTO_ANM_ID = 18;
    //public static final long CAMBIO_MEDIDOR_ANM_ID = 19;
    //public static final long REINST_MEDIDOR_ANM_ID = 20;
    //public static final long INST_MEDIDOR_ANM_ID = 21;
    public static final long VALIDACION_ANM_ID = 1000;
    public static final long PEGADO_ANM_ID = 11;
    public static final long MENOR_ANM_ID = 13;
    //public static final long DESTRUIDO_ANM_ID = 3;
    public static final long DESHABITADA_ANM_ID = 6;
    public static final long BALDIO_ANM_ID = 7;
    public static final long DESHAB_SIN_SELLO_ANM_ID = 61;
    public static final long BALDIO_SIN_SELLO_ANM_ID = 71;
    //public static final long SIN_ANOMALIA_ANM_INFO_ID = 41;
    public static final long CONSUMO_EXCESIVO_ANM_ID = 15;
    //public static final long VUELTA_MEDIDOR_ANM_ID = 43;
    public static final long STATUS_SALDO_PENDIENTE = 1;
    public static final long STATUS_PAGADO = 2;
    public static final long STATUS_MONTO_CANCELADO_PARCIALIDAD = 3;
    public static final long STATUS_PAGADO_PARCIALMENTE = 4;
    public static final long STATUS_MONTO_CANCELADO = 5;
    public static final long STATUS_MONTO_CANCELADO_POR_SISTEMA = 6;
    public static final long STATUS_SALDADO_DESCUENTO = 7;
    public static final long STATUS_SALDADO_POR_SUBSIDIO = 8;
    public static final long STATUS_SAL_PEND_FUTURO = 9;
    public static final long STORE_EMPRESA = 100;
    public static final long SISTEMA_EMPRESA = 1;
    public static final long SISTEMA_OUTER = 2;
    public static final long ABONO_PARCIALIDAD_SEQ_PARENT = 0;
    public static final long UTINA = 1;
    public static final long DTINA = 2;
    public static final String SIST_EMPRESA = "1";
    public static final String SIST_OUTER = "2";
    public static final String CONCEPTS_GROUPS_NINGUNO = "0";
    public static final String CONCEPTS_GROUPS_CONSUMO = "1";
    public static final String CONCEPTS_GROUPS_SERVICIOS = "2";
    public static final String CONCEPTS_GROUPS_RECARGOS = "3";
    public static final String CONCEPTS_TURU = "0";
    public static final String CONCEPTS_TURV = "1";
    public static final String CONCEPTS_TVRU = "2";
    public static final String CONCEPTS_TVRV = "3";
    public static final String CONCEPTS_SERVICIO = "1";
    public static final String CONCEPTS_PRODUCTO = "0";
    public static final String CONCEDIDO = "CONCEDIDO";
    public static final String POR_AUTORIZAR = "POR_AUTORIZAR";
    public static final long INSYS_GNN = 1;
    public static final long MOV_QUANTITY_DEFAULT = 1;
    public static final long DEFAULT_0 = 0;
    public static final long PLAZOS_DEFAULT = 1;
    public static final long FLAG_PLAZOS = 1;
    public static final long FLAG_DESCUENTOS = 0;
    public static final long FLAG_PRECIOS = 1;
    public static final long FLAG_CANTIDAD = 0;
    public static final long FLAG_MINIMO = 0;
    public static final long CON_TYPE_CHARGING_0 = 0;
    public static final long CON_TYPE_CHARGING_1 = 1;
    public static final long CON_TYPE_CHARGING_2 = 2;
    public static final long CON_TYPE_CHARGING_3 = 3;
    public static final long MET_STATUS_CAPTURA = 3;
    public static final long SELLOS_STATUS_CAPTURA = 3;
    public static final long MET_STATUS_ALMACEN = 1;
    public static final long MET_STATUS_REPARACION = 9;
    public static final long MET_STATUS_REINSTALACION = 8;
    public static final long MET_STATUS_PRUEBAS = 7;
    public static final long MET_STATUS_INSTALADO = 6;
    public static final long MET_STATUS_BAJA = 2;
    public static final long MET_STATUS_TALLER = 10;
    public static final long CONG_OTROS_CARGOS = 3000;
    public static final long CONG_OTROS_CARGOS_X_SISTEMA = 3900;
    public static final long CONG_RECARGOS = 1000;
    public static final long CONG_SANCIONES = 2000;
    public static final long CONG_OTROS_CARGOS_VENTANILLA = 3100;
    public static final long CONG_PRODUCTO_AHORRADOR = 3500;
    //public static final long CONG_FACTIBILIDADES = 9000;
    public static final long CONG_REZAGO = 19000;
    //public static final long CONG_AGUA = 8000;
    public static final long CONG_MODULE_FACTURACION = 1;
    public static final long CONG_MODULE_FACTIBILIDADES = 2;
    //public static final long REDONDEO_CON_ID = 18000;
    public static final long CARGO_PAG_IND_CON_ID = 20000;
    public static final long CON_CORTE = 7;
    public static final long CON_RECONEXION = 8;
    public static final long CON_TYPE_PRODUCT = 0;
    public static final long CON_TYPE_SERVICIO = 1;
    //public static final long CON_ID_AGUA = 1;
    //public static final long CON_ID_DRENAJE = 4;
    //public static final long CON_ID_SANEAMIENTO = 5;
    //public static final long CON_ID_AGUA_CLARIFICADA = 1004;
    //public static final long CON_ID_AGUA_TRATADA = 1005;
    //public static final long CON_ID_AGUA_RESIDUAL = 1010;
    public static final long CON_ID_INSPECCION = 1108;
    public static final long CON_ID_CAMBIO_NOMBRE = 1102; //se cambio 6 por 1102
    //public static final long CON_ID_CANCELAR_CONTRATO = 9;
    public static final long CON_ID_PARCIALIDAD = 1199;
    //public static final long CON_ID_LIMPIEZA = 1009;
    public static final long CON_ID_RECARGOS = 1006;
    //public static final long CON_ID_DERECHOS_CONT_AGUA = 1116;
    //public static final long CON_ID_DERECHOS_CONT_DREN = 1118;
    public static final long CON_ID_FACTIBILIDAD = 1142;
    public static final long CONG_IDENTIFIER_CONSUMO = 1;
    public static final long CONG_IDENTIFIER_SERVICIO = 2;
    public static final long CONG_IDENTIFIER_RECARGO = 1000;
    public static final long REQ_TYPE_GENERAL = 0;
    public static final long REQ_TYPE_CONTRATO = 1;
    public static final long REQ_TYPE_CANCELA_CONTRATO = 2;
    public static final long REQ_TYPE_CAMBIO_NOMBRE = 3;
    public static final long REQ_TYPE_CNA = 4;
    public static final long REQ_TYPE_INSPECTION = 5;
    public static final long FOL_TYPE_FACTIBILIDADES = 100;
    public static final String REQ_TYPE_GENERAL_DESC = "GENERAL";
    public static final String REQ_TYPE_CONTRATO_DESC = "CONTRATO";
    public static final String REQ_TYPE_CANCELA_CONTRATO_DESC = "CANCELACION DE CONTRATO";
    public static final String REQ_TYPE_CAMBIO_NOMBRE_DESC = "CAMBIO DE NOMBRE";
    public static final String REQ_TYPE_CNA_DESC = "CERTIFICADO NO ADEUDO";
    public static final String FOL_TYPE_FACTIBILIDADES_DESC = "FACTIBILIDADES";
    
    //public static final long RANGO_MIN_DOMESTICO_CAT_RANGES = 2;
    //public static final long RANGO_MIN_Z_IND_ESP_CAT_RANGES = 9;
    //public static final long RANGO_MIN_COMERCIAL_ESP_CAT_RANGES = 11;
    public static final long RANGO_UNICO_CAT_RANGES = 1;
    public static final long ANOMALIA_BAJA_POR_EXTRAVIO_CAT_ANOMALIES = 241;
    //public static final long TRABAJO_CAMBIO_DE_MEDIDOR_CAT_JOBS_MICRO = 2;
    //public static final long TRABAJO_INSTALACION_DE_MEDIDOR_CAT_JOBS_MICRO = 3;
    public static final long FLAG_INVOICE = 1;
    public static final long NUM_TICKETS_REIMPRESION = 10;
    public static final long CAC_ID_CUENTAS_CONGELADAS = 7;
    public static final long CAC_ID_CUENTAS_DE_ORDEN = 8;
    public static final long CAC_ID_NO_RECIBOS = 3;
    public static final long CAC_ID_NO_PASA_A_CORTES = 1;
    public static final long CAC_ID_NO_CORTE_NO_RECIBOS = 2;
    public static final long CAC_ID_NORMAL = 0;
    public static final long FOLIO_SIN_IVA = 31;
    public static final long FOLIO_CON_IVA = 30;
    //public static final long ACCION_SIN_ACCION = 0;
    public static final long TIPO_ORDEN_CORTE = 1;
    public static final long TIPO_ORDEN_RECONEXION = 2;
    public static final long TIPO_ORDEN_DISPOSITIVO_LIMITADOR = 3;
    public static final String LECTURISTA_REGISTRADO = "Imposible agregar. El individuo ya se encuentra registrado como lecturista.";
    public static final String REPARTIDOR_REGISTRADO = "Imposible agregar. El individuo ya se encuentra registrado como repartidor.";
    public static final String ALMACENISTA_REGISTRADO = "Imposible agregar. El individuo ya se encuentra registrado como almacenista.";
    public static final String USUARIO_REGISTRADO = "Imposible agregar. El id de usuario ya se encuentra registrado.";
    public static final String TECNICO_REGISTRADO = "Imposible agregar. El tecnico ya se encuentra registrado.";
    public static final String IMPOSIBLE_ELIMINAR_LECTURISTA = "Imposible eliminar. El lecturista se encuentra referenciado en Lecturas o Rutas de Lecturas.";
    public static final String MICROMEDICON_MESES_CONDICIONAMIENTO = "15";
    public static final String JAVA_EXE_JAR_CBB = "JAVA_EXE_JAR_CBB";
    public static final String JAVA_EXE_JAR_MAIL = "JAVA_EXE_JAR_MAIL";
    public static final String JAVA_EXE_JAR_SELLO = "JAVA_EXE_JAR_SELLO";
    public static final String JAVA_EXE_JAR_TIMBRAR = "JAVA_EXE_JAR_TIMBRAR";
    public static final String JAVA_EXE_JAR_TIMBRAR_40 = "JAVA_EXE_JAR_TIMBRAR_40";
    public static final String JAVA_QR_ACC = "JAVA_QR_ACC";
    public static final String DIRECTORY_CODGQRINFO = "DIRECTORY_CODGQRINFO";
    public static final String JAVA_EXE_JAR_CANCELA = "JAVA_EXE_JAR_CANCEL";
    public static final String JAVA_EXE_JAR_CANCELA_40 = "JAVA_EXE_JAR_CANCEL_40";
    public static final String CFDI_CANCELA_TIPO1_RETEN = "reten";
    public static final String CFDI_CANCELA_TIPO1_CFDI = "cfdi";
    public static final String CON_DESCRIPTION_RECARGOS = "RECARGOS";
    public static final String OTROS_CARGOS = "OTROS_CARGOS";
    public static final String FACTIBILIDADES = "FACTIBILIDADES";
    public static final String FOL_REQ_TYPE = "FOL_REQ_TYPE";
    public static final String REVISADO = "REVISADO";
    public static final String NEXT_VAL = "NEXTVAL";
    public static final String STATUS_DESCUENTO_NOAPLICADO = "POR APLICAR";
    public static final String STATUS_DESCUENTO_CANCELADO = 
        "CANCELADO POR SISTEMA";
    public static final String STATUS_DESCUENTO_APLICADO = "APLICADO";
    public static final String STATUS_ELIMINADO = "ELIMINADO";
    public static final String STATUS_CONTRATO_CANCELADO = 
        "CONTRATO CANCELADO";
    public static final String STATUS_CONTRATO_POR_PAGAR = 
        "CONTRATO POR PAGAR";
    public static final String STATUS_POR_CANCELAR_CONTRATO = 
        "POR CANCELAR CONTRATO";
    public static final String STATUS_CON_PROBLEMAS = "CON PROBLEMAS";
    public static final String STATUS_POSIBLE_INSPECCION = 
        "POSIBLE INSPECCION";
    public static final String STATUS_LOCALIZACION_ASIGNADA = 
        "LOCALIZACION ASIGNADA";
    public static final String STATUS_POR_ASIGNAR_LOCALIZACION = 
        "POR ASIGNAR LOCALIZACION";
    public static final String STATUS_SOLICITUD_IMPROCEDENTE = 
        "SOLICITUD IMPROCEDENTE";
    public static final String STATUS_POR_PAGAR_CAMBIO_DE_NOMBRE = 
        "POR PAGAR CAMBIO DE NOMBRE";
    public static final String NAME_DESCONTAR_PARCIALIDAD = "DESC_PARCIALIDAD";
    public static final String STATUS_CONTRATO_PAGADO = "CONTRATO PAGADO";
    public static final String STATUS_CONTRATO_GENERADO = "CONTRATO GENERADO";
    public static final String STATUS_CONTRATO_ENTREGADO = 
        "CONTRATO ENTREGADO";
    public static final String STATUS_CARGADO_A_LA_CUENTA = 
        "CONTRATO CARGADO A LA CUENTA";
    public static final String STATUS_CON_RESULTADO = "CON RESULTADO";
    public static final String STATUS_CONCEDIDO = "CONCEDIDO";
    public static final long LIM_CORTADO_ANM_INFO_ID = 31;
    public static final long CRITERIO_BALDIO_RUINA_ANM_INFO_ID = 39;
    public static final long MEDIDOR_NUEVO_ANM_INFO_ID = 32;
    public static final long GENERACION_INSPECCION_JOB_ID = 4;
    //public static final long CAMBIO_MEDIDOR_JOB_ID = 2;
    public static final long TARIFA_ORDEN = 1;
    public static final long JOB_FLAG_ACTIV = 1;
    public static final long JOB_FLAG_INACTIV = 0;
    public static final long JOB_FLAG_NORETNOINS = 2;
    public static final String RETIRADO_EMPRESA = "*RET EMPRESA";
    public static final String FACTIBILIDAD = "FACTIBILIDAD";
    public static final String CNA = "CERTIFICADO DE NO ADEUDO";
    public static final String VENT_PAGO_PARCIAL = "VENT_PAGO_PARCIAL";
    public static final String UNICO = "UNICO";
    public static final String UNICA = "UNICA";
    public static final String BAJA = "BAJA";
    public static final String RETIRADO = "RETIRADO";
    public static final String OBSTRUIDO = "OBSTRUIDO";
    public static final String DESTRUIDO = "DESTRUIDO";
    public static final String DIRECTO = "DIRECTO";
    public static final String MENOR = "MENOR";
    public static final String DESPACHO_DE_JURIDICO = "Despacho de Juridico";
    public static final String DESPACHO = "DESPACHO";
    public static final String JURIDICO = "JURIDICO";
    public static final String JOB_DESCRIPTION_PRUEBAS = "PRUEBA DE MEDIDOR";
    public static final String MTS_STATUS_PRUEBAS = "PRUEBAS";
    public static final String MTS_STATUS_TALLER = "TALLER";
    public static final String MTS_STATUS_BAJA = "BAJA";
    public static final String MTS_STATUS_INSTALADO = "INSTALADO";
    public static final String MTS_STATUS_REPARACION = "REPARACION";
    public static final String HIS_AUT_NO_APLICADO = "NO APLICADO";
    //public static final long TIPO_CUENTA_EMPLEADO = 1;
    public static final String ANOS_GRACIA = "36";
    public static final String CONG_MODULE_OTROS_CARGOS = "1";
    public static final String CONG_MODULE_FACTIBILIDAD = "2";
    public static final String ANONIMO = "ANONIMO ";
    //public static final long MODULO_OTROS_CARGOS = 1;
    public static final long DOMI_FLAG = 1;
    public static final long TDC_FLAG = 1;
    public static final long CCP_FLAG_MINIMUM = 1;
    public static final long CON_ID_CNA = 1115; // esta constante se cambio 10;
    //public static final long ANM_ID_CNA = 200;
    //public static final long ANM_ID_CON_RESULTADO_CNA = 230;
    //public static final long MTS_ID_PRUEBAS_MICROMEDICION = 4;
    //public static final long GENERAL_PARAMETER_CLIENTE_ANONIMO = 107;
    public static final String GENERAL_PARAMETER_INTERES_FACTIBILIDAD = "POR_INT_FEASIBILITY";
    public static final String GP_APLAZA_VALIDA_ANOS = "APLAZA_VALIDA_ANOS";
    public static final String GP_APLAZA_NUM_PERMITIDO = "APLAZA_NUM_PERMITIDO";
    public static final String GP_APLAZA_MONTO_MIN = "APLAZA_MONTO_MIN";
    public static final String GP_APLAZA_MONTO_MAX = "APLAZA_MONTO_MAX";
    public static final String GP_APLAZA_DIAS_MAX = "APLAZA_DIAS_MAX";
    public static final String REPORTS_PATH = "REPORTS_PATH";
    public static final String GRAPH_EXT_USED = "GRAPH_EXT_USED";
    public static final String LECTURE_REPORT_NAME = "last12lectures";
    public static final String TDC_GENERATED_PATH = "TDC_GEN_PATH";
    public static final String TDC_RECEPTION_PATH = "TDC_RECEPTION_PATH";
    public static final String TDC_RENAMED_PATH = "TDC_RENAMED_PATH";
    public static final String TDC_PROCESED_PATH = "TDC_PROCESSED_PATH";
    public static final String TDC_CONSUMPTION_LIMIT = "TDC_CONSUM_LIMIT";
    public static final String DOMICILIATION_GENERATED_PATH = "DOMI_GEN_PATH";
    public static final String DOMICILIATION_RECEPTION_PATH = 
        "DOMI_RECEPTION_PATH";
    public static final String DOMICILIATION_RENAMED_PATH = 
        "DOMI_RENAMED_PATH";
    public static final String DOMICILIATION_PROCESED_PATH = 
        "DOMI_PROCESSED_PATH";
    public static final String DOMICILIATION_CONSUMPTION_LIMIT = 
        "CONSUMPTION_LIMIT";
    public static final long PAY_LOC_ID_MATRIZ = 1;
    public static final long DMT_ID_SIN_DIAMETRO = 1;
    public static final String BANK = "B";
    public static final String EMPRESA = "E";
    public static final String COMPLETO = "COMPLETO";
    public static final String INCOMPLETO = "INCOMPLETO";
    public static final String TITLE_HEADER = "TITLE_HEADER";
    public static final String LAYOUT_BANORTE_PATH = "LAYOUT_BANORTE_PATH";
    
    public static final boolean MARIADB_FLAG = false;
    public static final boolean MARIADB_DATA_SOURCE_CONNECTION = false;
    public static final String MARIADB_DRIVER = "com.mysql.jdbc.Driver";
    public static final String MARIADB_URL_STR = "jdbc:mysql://tecnolag.privatedns.org:3306/simsa_mex";
    
    public static final String URL_MICROSIP_STR = 
        "jdbc:firebirdsql:192.168.14.199/3050:C:\\microsip datos/unidas.fdb";
    public static final String USER_ID_MICROSIP = "sysdba";
    public static final String PASSWD_MICROSIP = "masterkey";
    public static final String DRIVER_MICROSIP = 
        "org.firebirdsql.jdbc.FBDriver";
    public static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    public static final String DUPLICADO = "DUPLICADO";
    private static final String[] TAI = { TODO, ACTIVO, INACTIVO };
    private static final String[] AI = { ACTIVO, INACTIVO };
    private static final String[] TSN = { TODO, SI, NO };
    private static final String[] SN = { SI, NO };
    private static final String[] TVF = { TODO, VERDADERO, FALSO };
    private static final String[] VF = { VERDADERO, FALSO };
    private static final String[] IE = { INTERIOR, EXTERIOR };
    public static final long BANK_DOMICILIATION_FLAG = 1;
    public static final long BANK_TDC_FLAG = 1;
    public static final String LLAMADA_PENDIENTE = "LLAMADA PENDIENTE";
    public static final String LLAMADA_AVANCES = "LLAMADA CON AVANCES";
    public static final String LLAMADA_SOLUCIONADA = "LLAMADA SOLUCIONADA";
    public static final String LLAMADA_CANCELADA = "LLAMADA CANCELADA";
    public static final String AM = "AM";
    public static final String PM = "PM";
    public static final String CERO_TRES_DIAS = "V_0_3";
    public static final String TRES_CINCO_DIAS = "A_4_5";
    public static final String MAYORES_CINCO_DIAS = "R_6";
    public static final String SEG_MON_LLAMADA1 = "SEG_MON_LLAMADA1";
    public static final String SEG_MON_LLAMADA2 = "SEG_MON_LLAMADA2";
    public static final String RTE_PRIORITY_DEFAULT = "0";
    public static final String ERROR_CALCULATION_PARAMETER_FC = "Existen %x% lecturas sin Factor de Correccion Total. ";
    public static final String ERROR_CALCULATION_PARAMETER_PC = "Existen %x% lecturas sin Poder Calorifico. ";
    public static final String NO_FACTURADO = "NO FACTURADO";
    public static final String FACTURADO = "FACTURADO";
    public static final String FILE_FOUNDED= "Imposible dar de alta. El archivo que se desea dar de alta ya se encuentra agregado, favor de verificar";
    public static final String FILE_SUCCESS= "Archivo cargado satisfactoriamente";
    public static final String FILE_NAME_KEY_PATH = "FILE_NAME_KEY_PATH";
    public static final String FILE_NAME_CERT_PATH = "FILE_NAME_CERT_PATH";
    public static final String PASSWORD_KEY = "PASSWORD_KEY";
    public static final String MASK_PAYMENT_FOLIO = "MASK_PAYMENT_FOLIO";
    public static final String GENERADA_POR_CIERRE_DE_PERIODO = "GENERADA POR CIERRE DE PERIODO";
    public static final String WO_POR_PAGO ="RECONEXION GENERADA POR UN SOLO PAGO";
    public static final String WO_MULTIPLE_PAGO ="RECONEXION GENERADA POR MULTIPLE PAGO";
    public static final String WO_CAJA_EXTERNA_PAGO ="RECONEXION GENERADA DESDE CAJA EXTERNA";
    public static final String WO_REZAGO_PAGO ="RECONEXION GENERADA DESDE REZAGO";
    public static final String WO_CANCELACION ="CANCELACION PAGO";
    public static final String MONTHS_CONSUMPTION = "MONTHS_CONSUMPTION";
    public static final String FACTORES_PATH_READ = "FACTORES_PATH_READ";
    public static final String FACTORES_PATH_READED = "FACTORES_PATH_READED";
    public static final String NOMBRE_TITULAR_AFIRME = "GAS NATURAL DEL NOROESTE S.A. DE C.V.";
    public static final String ERROR_CANCELA_COBROS = "La operación fue interrumpida y no se completo, favor de realizar el proceso de cancelación otra vez.";
    public static final String TOKEN_LIFETIME = "TOKEN_LIFETIME";
    
    public static final String EN_PROCESO_DE_TIMBRADO = "EN PROCESO DE TIMBRADO";
    public static final String TIMBRADO_FINALIZADO = "TIMBRADO FINALIZADO";
    public static final long CFDI_FLAG_INACTIVO = 0;
    
    public static final String EN_PROCESO_DE_CANCELACION = "EN PROCESO DE CANCELACION";
    public static final String RECHAZADA = "RECHAZADA";
    //public static final String HASH_PAGE_CONTROL = "88HA9ASb";
    
    /*|************************************************************************************************************************************************************|*/
    /*|ESTAS SON LAS CONSTANTES PARA LA DECLARACION DEL FORWARD PARAMETERS*/
        public static final String  FP_NAME = "reports";
        public static final boolean FP_REDIRECT = false;
        public static final boolean FP_CONTEXT_RELATIVE = false;
    /*|*/

    public static final long CALL_TYPE_TECNICO = 40;
    public static final long COMPLAINT_TYPE_CONVERSION_EQUIPOS = 54;
    /*Estas son las constantes de el tipo de respuesta de la cancelacion*/
    public static final String RESPUESTA_CANCELADO = "C";
    public static final String EN_PROCESO_CANCELADP = "P";
    public static final String RECHAZADO = "R";
    
	public static final String PAGO_NORMAL = "P";
    public static final String PAGO_ADELANTADO = "A";
    public static final String PAGO_EP= "E";
    
    public static final long STATUS_SALDO_PENDIENTE_FUTURO = 9;
    
    /*Mensajes de error del WebService*/
    public static final String EM_WS_SID = "LOS DATOS DE LA CONEXION CON LA BASE DE DATOS SON INCORRECTOS";
    public static final String EM_WS_NETWORK_ADAPTER = "NO SE PUDO ESTABLECER LA CONEXION EN LA RED";
    public static final String EM_WS_INVALID_USERNAME = "USUARIO O CONTRASEÑA DE LA CONEXION A LA BASE DE DATOS INVALIDOS";
    public static final String EM_WS_FULL_HD = "NO HAY ESPACIO EN EL DISCO DURO";
    public static final String EM_WS_DB_DOWN = "LA BASE DE DATOS ORACLE NO SE ENCUENTRA DISPONIBLE";
    public static final String STORE_ONE_STOP_ID = "1300";
    public static final String STORE_APP_PAGOS = "1600";
    public static final String HASH_PAGE_CONTROL = "88HA9ASb";
    
    public static final String WEBSERVICE = "WEBSERVICE";
    
    public static final String UNIMEX_CARGOS = "LAYOUT CARGOS";
    public static final String UNIMEX_PAGOS = "LAYOUT PAGOS";
    public static final String UNIMEX_CLIENTES = "LAYOUT CLIENTES";
    public static final String PAYMENT_OUTER_ENTRADA = "ENTRADA";
    public static final String PAYMENT_OUTER_SALIDA = "SALIDA";
    
    //Status de tipo de pago
    public static final String STATUS_PAGO_PENDIENTE_DE_TIMBRAR = "0";
    public static final String STATUS_PAGO_TIMBRADO = "1";
    public static final String STATUS_PAGO_PENDIENTE = "3";
    
    public static final long TIENDA_TIPO_POR_TIMBRAR = 1;
    
    
    public static List getEstadosIE() {
        return new ArrayList(Arrays.asList(IE));
    }

    public static List getEstadosTAI() {
        return new ArrayList(Arrays.asList(TAI));
    }

    public static List getEstadosTSN() {
        return new ArrayList(Arrays.asList(TSN));
    }

    public static List getEstadosTVF() {
        return new ArrayList(Arrays.asList(TVF));
    }

    public static List getEstadosAI() {
        return new ArrayList(Arrays.asList(AI));
    }

    public static List getEstadosSN() {
        return new ArrayList(Arrays.asList(SN));
    }

    public static List getEstadosVF() {
        return new ArrayList(Arrays.asList(VF));
    }

    public static List getEstadosTACIN() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(ACTIV, ACTIV));
        lRet.add(new ComboBean(INACTIV, INACTIV));
        return lRet;
    }
    
  public static List getEstadosTACIN4e() {
      List lRet = new ArrayList();
      lRet.add(new ComboBean(ACTIV, ACTIV));
      lRet.add(new ComboBean(INACTIV, INACTIV));
      return lRet;
  }
    
    public static List getEstatusEntrega() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(ESSI, ESSI));
        lRet.add(new ComboBean(ESNO, ESNO));
        lRet.add(new ComboBean(ESCANCELADO, ESCANCELADO));
        return lRet;
    }
    
    public static List getEstadosEdit() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(ACTIV, ACTIV));
        lRet.add(new ComboBean(INACTIV, INACTIV));
        return lRet;
    }

    public static List getEstatusESC() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(PENDIENTE, PENDIENTE));
        lRet.add(new ComboBean(REALIZADO, REALIZADO));
        lRet.add(new ComboBean(DICTAMINADO, DICTAMINADO));
        return lRet;
    }

    public static List getMotivo() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(ESOCIOECONOMICO, ESOCIOECONOMICO));
        lRet.add(new ComboBean(ESUPERVIVENCIA, ESUPERVIVENCIA));
        return lRet;
    }

    public static List getEstadosACIN() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(ACTIV, ACTIV));
        lRet.add(new ComboBean(INACTIV, INACTIV));
        return lRet;
    }

    public static List getEstadosTFM() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(FISICA, "FISICA"));
        lRet.add(new ComboBean(MORAL, MORAL));
        return lRet;
    }

    public static List getEstadosFM() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(FISICA, "FISICA"));
        lRet.add(new ComboBean(MORAL, MORAL));
        return lRet;
    }

    public static List getEstadosMAAU() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Long.toString(MAN), MANUAL));
        lRet.add(new ComboBean(Long.toString(AUT), AUTOM));
        return lRet;
    }

    public static List getEstadosLAVADORAS() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Long.toString(AUTA), AUTOMA));
        lRet.add(new ComboBean(Long.toString(UTINA), UNATINA));
        lRet.add(new ComboBean(Long.toString(DTINA), DOSTINA));
        return lRet;
    }

    public static List getEstadosTSINO() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(SI, "SI"));
        lRet.add(new ComboBean(NO, "NO"));
        return lRet;
    }
    public static List getEstadosEnvio() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("1", "SI"));
        lRet.add(new ComboBean("2", "NO"));
        lRet.add(new ComboBean("3", "AMBOS"));
        return lRet;
    }

    public static List getEstadosTSI() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(SI, "SI"));
        return lRet;
    }

    public static List getEstadoCNA() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        //lRet.add(new ComboBean(EN_INSPECCION, "EN INSPECCION"));
        //lRet.add(new ComboBean(CON_RESULTADO, "CON RESULTADO"));
        lRet.add(new ComboBean(POR_PAGAR, "POR PAGAR"));
        lRet.add(new ComboBean(PAGADO, "PAGADO"));
        lRet.add(new ComboBean(EN_FIRMA, "EN FIRMA"));
        lRet.add(new ComboBean(FIRMADO, "FIRMADO"));
        lRet.add(new ComboBean(ENTREGADO, "ENTREGADO"));

        return lRet;

    }

    public static List getEstadoCNACliente() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(POR_PAGAR, "POR PAGAR"));
        lRet.add(new ComboBean(PAGADO, "PAGADO"));
        lRet.add(new ComboBean(EN_FIRMA, "EN FIRMA"));
        lRet.add(new ComboBean(FIRMADO, "FIRMADO"));
        lRet.add(new ComboBean(ENTREGADO, "ENTREGADO"));

        return lRet;

    }

    public static List getOrientacion() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(NORTE, "NORTE"));
        lRet.add(new ComboBean(SUR, "SUR"));
        lRet.add(new ComboBean(ORIENTE, "ORIENTE"));
        lRet.add(new ComboBean(PONIENTE, "PONIENTE"));
        return lRet;

    }
    
    public static List getTipoOrdenesTrabajo() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(ORDEN_TRABAJO_CORTE, CORTE));
        lRet.add(new ComboBean(ORDEN_TRABAJO_RECONEXION, RECONEXION));
        lRet.add(new ComboBean(ORDEN_TRABAJO_INSTALACION_DL, INSTALACION_DL));
        return lRet;
    }

    public static List getEstadosMedidoresInspeccionar() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(FISICA, "FISICA"));
        lRet.add(new ComboBean(MORAL, MORAL));
        return lRet;
    }

    public static List getComboAnomalias() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", ""));
        lRet.add(new ComboBean("3", "A"));
        lRet.add(new ComboBean("5", "B"));
        lRet.add(new ComboBean("1", "C"));
        lRet.add(new ComboBean("18", "D"));
        lRet.add(new ComboBean("2", "O"));
        lRet.add(new ComboBean("9", "S"));
        lRet.add(new ComboBean("6", "V"));

        return lRet;
    }

    public static List getComboBillPeriod() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("", ""));
        lRet.add(new ComboBean(REGISTRO_DE_LECTURAS, REGISTRO_DE_LECTURAS));
        lRet.add(new ComboBean(VALIDAR_FACTURACION, VALIDAR_FACTURACION));
        lRet.add(new ComboBean(GENERACION_DE_CARGOS_DE_FACTURACION, GENERACION_DE_CARGOS_DE_FACTURACION));
        lRet.add(new ComboBean(EMITIR_TIMBRADO_CFDI, EMITIR_TIMBRADO_CFDI));
        lRet.add(new ComboBean(VALIDACION_DE_LECTURAS, VALIDACION_DE_LECTURAS));
        lRet.add(new ComboBean(EMITIR_FACTURACION, EMITIR_FACTURACION));
        lRet.add(new ComboBean (ENVIO_DE_FACTURAS, ENVIO_DE_FACTURAS));

        return lRet;
    }
    public static List getMes() {
            List lRet = new ArrayList();
            lRet.add(new ComboBean("01", "Enero"));
            lRet.add(new ComboBean("02", "Febrero"));
            lRet.add(new ComboBean("03", "Marzo"));
            lRet.add(new ComboBean("04", "Abril"));
            lRet.add(new ComboBean("05", "Mayo"));
            lRet.add(new ComboBean("06", "Junio"));
            lRet.add(new ComboBean("07", "Julio"));
            lRet.add(new ComboBean("08", "Agosto"));
            lRet.add(new ComboBean("09", "Septiembre"));
            lRet.add(new ComboBean("10", "Octubre"));
            lRet.add(new ComboBean("11", "Noviembre"));
            lRet.add(new ComboBean("12", "Diciembre"));
            return lRet;
        }
        
        public static List getMes2() {
            List lRet = new ArrayList();
            lRet.add(new ComboBean("01", "Enero"));
            lRet.add(new ComboBean("02", "Febrero"));
            lRet.add(new ComboBean("03", "Marzo"));
            lRet.add(new ComboBean("04", "Abril"));
            lRet.add(new ComboBean("05", "Mayo"));
            lRet.add(new ComboBean("06", "Junio"));
            lRet.add(new ComboBean("07", "Julio"));
            lRet.add(new ComboBean("08", "Agosto"));
            lRet.add(new ComboBean("09", "Septiembre"));
            lRet.add(new ComboBean("10", "Octubre"));
            lRet.add(new ComboBean("11", "Noviembre"));
            lRet.add(new ComboBean("12", "Diciembre"));
            return lRet;
        }
    public static List getEstadoCNAEdit() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(EN_INSPECCION, "EN INSPECCION"));
        lRet.add(new ComboBean(CON_RESULTADO, "CON RESULTADO"));
        lRet.add(new ComboBean(POR_PAGAR, "POR PAGAR"));
        lRet.add(new ComboBean(PAGADO, "PAGADO"));
        lRet.add(new ComboBean(EN_FIRMA, "EN FIRMA"));
        lRet.add(new ComboBean(FIRMADO, "FIRMADO"));
        lRet.add(new ComboBean(ENTREGADO, "ENTREGADO"));

        return lRet;

    }

    public static List getOrientacionAlta() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(NORTE, "NORTE"));
        lRet.add(new ComboBean(SUR, "SUR"));
        lRet.add(new ComboBean(ORIENTE, "ORIENTE"));
        lRet.add(new ComboBean(PONIENTE, "PONIENTE"));
        return lRet;

    }

    public static List getRequestsStatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        //lRet.add(new ComboBean(STATUS_ELIMINADO, STATUS_ELIMINADO));
        //lRet.add(new ComboBean(STATUS_CONTRATO_POR_PAGAR,STATUS_CONTRATO_POR_PAGAR));
        lRet.add(new ComboBean(STATUS_LOCALIZACION_ASIGNADA,STATUS_LOCALIZACION_ASIGNADA));
        lRet.add(new ComboBean(STATUS_POR_ASIGNAR_LOCALIZACION,STATUS_POR_ASIGNAR_LOCALIZACION));
        //lRet.add(new ComboBean(STATUS_CONTRATO_PAGADO,STATUS_CONTRATO_PAGADO));
        //lRet.add(new ComboBean(STATUS_CONTRATO_GENERADO,STATUS_CONTRATO_GENERADO));
        lRet.add(new ComboBean(STATUS_CONTRATO_ENTREGADO,STATUS_CONTRATO_ENTREGADO));
        //lRet.add(new ComboBean(STATUS_POSIBLE_INSPECCION,STATUS_POSIBLE_INSPECCION));
        //lRet.add(new ComboBean(STATUS_CON_PROBLEMAS, STATUS_CON_PROBLEMAS));
        lRet.add(new ComboBean(STATUS_CARGADO_A_LA_CUENTA,STATUS_CARGADO_A_LA_CUENTA));

        return lRet;
    }

    public static List getCongSystemEdit() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(SIST_EMPRESA, "EMPRESA"));
        //lRet.add(new ComboBean(SIST_LIMPIEZA, "LIMPIEZA"));
        return lRet;

    }

    public static List getCongSystem() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(SIST_EMPRESA, "EMPRESA"));
        //lRet.add(new ComboBean(SIST_LIMPIEZA, "LIMPIEZA"));
        return lRet;
    }

    public static List getCongModuleEdit() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(CONG_MODULE_OTROS_CARGOS, "OTROS CARGOS"));
        lRet.add(new ComboBean(CONG_MODULE_FACTIBILIDAD, "FACTIBILIDAD"));
        return lRet;

    }

    public static List getPresentationIdentifier() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(CONCEPTS_GROUPS_NINGUNO, "NINGUNO"));
        lRet.add(new ComboBean(CONCEPTS_GROUPS_CONSUMO, "CONSUMO"));
        lRet.add(new ComboBean(CONCEPTS_GROUPS_SERVICIOS, "SERVICIOS"));
        lRet.add(new ComboBean(CONCEPTS_GROUPS_RECARGOS, "RECARGOS"));
        return lRet;
    }

    public static List getConTypeCharching() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(CONCEPTS_TURU, "TARIFA UNICA, RANGO UNICO"));
        lRet.add(new ComboBean(CONCEPTS_TURV, "TARIFA UNICA, RANGO VARIABLE"));
        lRet.add(new ComboBean(CONCEPTS_TVRU, "TARIFA VARIABLE, RANGO UNICO"));
        lRet.add(new ComboBean(CONCEPTS_TVRV, 
                               "TARIFA VARIABLE, RANGO VARIABLE"));
        return lRet;
    }

    public static List getConType() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(CONCEPTS_SERVICIO, "SERVICIO"));
        lRet.add(new ComboBean(CONCEPTS_PRODUCTO, "PRODUCTO"));
        return lRet;
    }

    public static List getEstadoUbicacionToma() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(INTERIOR, "INTERIOR"));
        lRet.add(new ComboBean(EXTERIOR, "EXTERIOR"));
        return lRet;
    }

    public static List getEstadoMedidor() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(COMPLETO, "COMPLETO"));
        lRet.add(new ComboBean(INCOMPLETO, "INCOMPLETO"));
        return lRet;
    }
    
    public static List getEstatusOrdenRezago() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        lRet.add(new ComboBean(Constants.POR_IMPRIMIR, Constants.POR_IMPRIMIR));
        lRet.add(new ComboBean(Constants.EN_CAMPO, Constants.EN_CAMPO));
        lRet.add(new ComboBean(Constants.CANCELADA, Constants.CANCELADA));
        lRet.add(new ComboBean(Constants.TERMINADA, Constants.TERMINADA));
        return lRet;
    }
    
    public static List getAmPm() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(AM, AM));
        lRet.add(new ComboBean(PM, PM));
        return lRet;
    }
    
    public static List getSeguimientoSolicitud() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        lRet.add(new ComboBean(CERO_TRES_DIAS, "0-3 DIAS"));
        lRet.add(new ComboBean(TRES_CINCO_DIAS, "4-5 DIAS"));
        lRet.add(new ComboBean(MAYORES_CINCO_DIAS, "MAYORES A 5 DIAS"));
        return lRet;
    }
    
    public static List getEstatusSolicitud() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        lRet.add(new ComboBean(LLAMADA_PENDIENTE, LLAMADA_PENDIENTE));
        lRet.add(new ComboBean(LLAMADA_AVANCES, LLAMADA_AVANCES));
        lRet.add(new ComboBean(LLAMADA_SOLUCIONADA, LLAMADA_SOLUCIONADA));
        lRet.add(new ComboBean(LLAMADA_CANCELADA, LLAMADA_CANCELADA));
        return lRet;
    }
    
    public static List getEstatusSolicitudAlta() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(LLAMADA_PENDIENTE, LLAMADA_PENDIENTE));
        lRet.add(new ComboBean(LLAMADA_AVANCES, LLAMADA_AVANCES));
        lRet.add(new ComboBean(LLAMADA_SOLUCIONADA, LLAMADA_SOLUCIONADA));
        lRet.add(new ComboBean(LLAMADA_CANCELADA, LLAMADA_CANCELADA));
        return lRet;
    }
    
    public static List getEstadosT12() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean("1", "SI"));
        lRet.add(new ComboBean("0", "NO"));
        return lRet;
    }
    
    public static List getBanderaTarjetaCredito() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean("S", "S"));
        lRet.add(new ComboBean("B", "B"));
        return lRet;
    }
    
    public static List getDescuentos() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean("1", "SI"));
        lRet.add(new ComboBean("0", "NO"));
        return lRet;
    }
    
    public static List getComboMeses() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", ""));
        lRet.add(new ComboBean("01", "01"));
        lRet.add(new ComboBean("02", "02"));
        lRet.add(new ComboBean("03", "03"));
        lRet.add(new ComboBean("04", "04"));
        lRet.add(new ComboBean("05", "05"));
        lRet.add(new ComboBean("06", "06"));
        lRet.add(new ComboBean("07", "07"));
        lRet.add(new ComboBean("08", "08"));
        lRet.add(new ComboBean("09", "09"));
        lRet.add(new ComboBean("10", "10"));
        lRet.add(new ComboBean("11", "11"));
        lRet.add(new ComboBean("12", "12"));

        return lRet;
    }
    
    public static List getClienteFactStatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean("2", "POR IMPRIMIR"));
        lRet.add(new ComboBean("1", "FACTURADO"));
        lRet.add(new ComboBean("0", "NO FACTURADO"));
        return lRet;
    }
    public static List getTipoPago() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("1", "TODOS"));
        lRet.add(new ComboBean("2", "CARGA ARCHIVO"));
        lRet.add(new ComboBean("3", "MANUAL"));
        return lRet;
       
	}
	public static List getStatusSerie() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(TODO, TODO));
        lRet.add(new ComboBean(ACTIV, ACTIV));
        lRet.add(new ComboBean(INACTIV, INACTIV));
        lRet.add(new ComboBean(CONSUM, CONSUM));
        lRet.add(new ComboBean(PORACT, PORACT));
        return lRet;
    }
    public static List getStatusSerie4e() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(PORACT, PORACT));
        lRet.add(new ComboBean(INACTIV, INACTIV));
        return lRet;
    }
    public static List getTipoLayout() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("0", CLIENTES_NUEVOS));
        lRet.add(new ComboBean("1", FACTURAS_POR_MES));
        return lRet;
    }
    public static List getCancelledStatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean(CANCELADO, CANCELADO));
        lRet.add(new ComboBean(EN_PROCESO_DE_CANCELACION, EN_PROCESO_DE_CANCELACION));
        lRet.add(new ComboBean(RECHAZADA, RECHAZADA));
        return lRet;
    }
    public static List getTipo() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean("PAGO", "PAGO"));
        lRet.add(new ComboBean("ANTICIPO", "ANTICIPO"));
        lRet.add(new ComboBean("FACTURA", "FACTURA"));
        lRet.add(new ComboBean("DESCUENTO", "DESCUENTO"));
        lRet.add(new ComboBean("APLICACION ANTICIPO", "APLICACION ANTICIPO"));
        return lRet;
    }
	public static List getCompanyStatus() {
	        List lRet = new ArrayList();
	        lRet.add(new ComboBean("-1", " "));
	        lRet.add(new ComboBean("1", "ACTIVO"));
	        lRet.add(new ComboBean("0", "INACTIVO"));
	        
	        return lRet;
	 }

    public static List getMedioEnvioFactura() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("0", FISICO));
        lRet.add(new ComboBean("1", EMAIL));
        lRet.add(new ComboBean("2", AMBOS));
        return lRet;
    }
	
	public static List getDeliverersStatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean("ACTIVO", "ACTIVO"));
        lRet.add(new ComboBean("INACTIVO", "INACTIVO"));
        
        return lRet;
    }
    public static List getStorersStatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1", " "));
        lRet.add(new ComboBean("ACTIVO", "ACTIVO"));
        lRet.add(new ComboBean("INACTIVO", "INACTIVO"));
        
        return lRet;
    }
    
    public static List getTransformationUnity() {
            List lRet = new ArrayList();
            lRet.add(new ComboBean("-1", " "));
            lRet.add(new ComboBean("1", "SI"));
            lRet.add(new ComboBean("0", "NO"));
            
            return lRet;
     }
}