package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.BankDomiciliationDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DomiciliacionGenVO;
import com.tecmty.db.bean.DomiciliacionReactivarVO;
import com.tecmty.db.bean.HisDomiciliationDO;
import com.tecmty.db.bean.HisTDCDO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.InvoiceSystemVO;
import com.tecmty.db.bean.TDCGenVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.HisDomiciliationDAO;
import com.tecmty.db.dao.HisTDCDAO;
import com.tecmty.db.dao.InvoiceSystemDAO;
import com.tecmty.util.StringUtil;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class DomiciliacionMngr {
    private static Log log = LogFactory.getLog(DomiciliacionMngr.class);

    //CONSTANTES PARA ENCABEZADO DE ARCHIVO DE COBRANZA BANCOMER
    private static final String TIPO_DE_REGISTRO_ENCAB = "01";
    private static final String CODIGO_DE_OPERACION_ENCAB = "30";
    private static final String BANCO_PARTICIPANTE_ENCAB = "012"; //BANCOMER
    private static final String SENTIDO_ENTRADA_ENCAB = "E";
    private static final String SERVICIO_DOMICILIACION_ENCAB = "2";
    private static final String CODIGO_DE_DIVISA_ENCAB = "01";
    private static final String CAUSA_RECHAZO_BLOQ_ENT_ENCAB = "00";
    /*private static final String RAZON_SOCIAL_DEL_EMISOR = 
        "GAS NATURAL DEL NOROESTE S.A DE C.V";
    private static final String RFC_DEL_EMISOR = "GNN 9706053S3";*/


    // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO DE COBRANZA BANCOMER
    private static final String TIPO_DE_REGISTRO_DET = "02";
    private static final String CODIGO_DE_OPERACION_DET = "30";
    private static final String CODIGO_DE_DIVISA_DET = "01";
    private static final String TIPO_DE_VENCIMIENTO_DET = "51";
    private static final String BANCO_RECEPTOR_DET = "012"; //BANCOMER
    private static final String REF_LEYENDA_EMISOR_DET = 
        "FACTURACION GAS NATURAL";

    private static final String MOTIVO_DEVOLUCION_DET = "00";

    //CONSTANTES PARA TOTALIZADOR DE ARCHIVO DE COBRANZA BANCOMER
    private static final String TIPO_DE_REGISTRO_TOTAL = "09";
    private static final String CODIGO_DE_OPERACION_TOTAL = "30";

    //CONSTANTES PARA INDICAR EL ANCHO DE CADA CAMPO
    private static final int TIPO_REGISTRO_L = 2;
    private static final int NUM_SECUENCIA_L = 7;
    private static final int CODIGO_OPERACION_L = 2;
    private static final int BANCO_L = 3;
    private static final int SENTIDO_ENCAB_L = 1;
    private static final int SERVICIO_ENCAB_L = 1;
    private static final int NUM_BLOQUE_L = 7;
    private static final int FECHA_PRESENT_ENCAB_L = 8;
    private static final int COD_DIVISA_L = 2;
    private static final int CAUSA_RECHAZO_ENCAB_L = 2;
    private static final int USO_FUTURO_1_ENCAB_L = 25;
    private static final int RAZON_SOCIAL_EMI_ENCAB_L = 40;
    private static final int RFC_EMISOR_ENCAB_L = 18;
    private static final int USO_FUTURO_2_ENCAB_L = 182;
    private static final int IMPORTE_OPER_DET_L = 15;
    private static final int FECHA_LIQUID_DET_L = 8;
    private static final int USO_FUTURO_3_DET_L = 24;
    private static final int TIPO_VENCIMIENTO_DET_L = 2;
    private static final int FECHA_BAJA_DET_L = 8;
    private static final int TIPO_CUENTA_CLIENTE_DET_L = 2;
    private static final int NUM_CUENTA_DET_L = 20;
    private static final int NOM_CLIENTE_DET_L = 40;
    private static final int REFERENCIA_SERV_DET_L = 40;
    private static final int NOM_TITULAR_SERV_DET_L = 40;
    private static final int IMPORTE_IVA_DET_L = 15;
    private static final int REFERENCIA_NUM_EMISOR_DET_L = 7;
    private static final int REFERENCIA_LEY_EMISOR_DET_L = 40;
    private static final int MOTIVO_DEVOLUCION_DET_L = 2;
    private static final int USO_FUTURO_4_DET_L = 21;
    private static final int NUM_OPER_TOTAL_L = 7;
    private static final int IMPORTE_TOTAL_OPER_L = 18;
    private static final int USO_FUTURO_5_TOTAL_L = 17;
    private static final int USO_FUTURO_6_TOTAL_L = 240;

    private static final char BLANK = ' ';
    private static final char CERO = '0';
    
    //CONSTANTES PARA ENCABEZADO DE ARCHIVO DE COBRANZA HSBC
    private static final String TIPO_DE_REGISTRO_ENCAB_HSBC = "01";
    
    // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO DE COBRANZA HSBC
    private static final String TIPO_REGISTRO_DET_HSBC = "02";
    private static final String MOTIVO_DETALLE_DET= "00";
    
    // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO DE COBRANZA HSBC
    private static final String TIPO_REGISTRO_SUM_HSBC = "09";

    /**
     * @created: SALVADOR MORENO
     * FUNCION QUE GENERA EL ARCHIVO DE COBRANZA QUE SE ENVIA AL BANCO
     * @param ruta VARIABLE QUE SIRVE PARA CONCATENAR AL NOMBRE DEL ARCHIVO
     * @param nombreArchivo NOMBRE DEL ARCHIVO SIN LA EXTENSION TXT
     * @param DomiList LISTA DE CUENTAS DOMICILIADAS
     * @param request
     * @throws com.tecmty.SCAException
     */
    public static void generaArchivoCobranza(String ruta, String nombreArchivo, String valorArchivo, 
                                             ArrayList DomiList, Date dNow, 
                                             HttpServletRequest request) throws SCAException, 
                                                                                IOException, 
                                                                                SQLException {
        BufferedWriter out = null;
        try {
            long secuencia = 1;
            long importeTotal = 0;
            File file = new File(ruta + nombreArchivo);
            out = 
new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), 
                                          "windows-1252"));
            String saltoLinea = "\r\n";
            StringBuffer sbArchivo = new StringBuffer("");
            StringBuffer sbEncabezado = new StringBuffer("");
            //---GENERAMOS LINEA DE ENCABEZADO---
            sbEncabezado.append(StringUtil.lPad(TIPO_DE_REGISTRO_ENCAB, 
                                                TIPO_REGISTRO_L, CERO));
            sbEncabezado.append(StringUtil.lPad(String.valueOf(secuencia), 
                                                NUM_SECUENCIA_L, CERO));
            secuencia++; //aumentamos en 1 el valor de la secuencia
            sbEncabezado.append(StringUtil.lPad(CODIGO_DE_OPERACION_ENCAB, 
                                                CODIGO_OPERACION_L, CERO));
            sbEncabezado.append(StringUtil.lPad(BANCO_PARTICIPANTE_ENCAB, 
                                                BANCO_L, CERO));
            sbEncabezado.append(StringUtil.lPad(SENTIDO_ENTRADA_ENCAB, 
                                                SENTIDO_ENCAB_L, BLANK));
            sbEncabezado.append(StringUtil.lPad(SERVICIO_DOMICILIACION_ENCAB, 
                                                SERVICIO_ENCAB_L, CERO));
            //FIXME Validar el nombre correcto
            sbEncabezado.append(StringUtil.rPad(valorArchivo, NUM_BLOQUE_L, 
                                                BLANK));
            DomiciliacionGenVO domiTmp = (DomiciliacionGenVO)DomiList.get(0);
            //FIXME Fecha en que se esta generando
            /*sbEncabezado.append(StringUtil.rPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(domiTmp.getFechaEnvio()),
                                                             FECHA_PRESENT_ENCAB_L, BLANK));*/
            sbEncabezado.append(StringUtil.rPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(dNow), 
                                                FECHA_PRESENT_ENCAB_L, BLANK));
            sbEncabezado.append(StringUtil.lPad(CODIGO_DE_DIVISA_ENCAB, 
                                                COD_DIVISA_L, CERO));
            sbEncabezado.append(StringUtil.lPad(CAUSA_RECHAZO_BLOQ_ENT_ENCAB, 
                                                CAUSA_RECHAZO_ENCAB_L, CERO));
            sbEncabezado.append(StringUtil.rPad("", USO_FUTURO_1_ENCAB_L, 
                                                BLANK));
            sbEncabezado.append(StringUtil.rPad(getRazonSocialEmisor(),RAZON_SOCIAL_EMI_ENCAB_L, BLANK));
            sbEncabezado.append(StringUtil.rPad(getRfcEmisor(),RFC_EMISOR_ENCAB_L, BLANK));
            sbEncabezado.append(StringUtil.rPad("", USO_FUTURO_2_ENCAB_L,BLANK));
            sbArchivo.append(sbEncabezado);
            //out.println(sbEncabezado.toString());
            log.debug("TERMINAMOS DE ESCRIBIR ENCABEZADO");
            //--------------TERMINA LINEA DE ENCABEZADO---------------------------------------

            //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA A COBRAR---
            for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                domiTmp = (DomiciliacionGenVO)i.next();
                StringBuffer sbTmp = new StringBuffer("");
                sbTmp.append(saltoLinea + 
                             StringUtil.lPad(TIPO_DE_REGISTRO_DET, TIPO_REGISTRO_L, 
                                             CERO));
                sbTmp.append(StringUtil.lPad(String.valueOf(secuencia), 
                                             NUM_SECUENCIA_L, CERO));
                secuencia++; //aumentamos en 1 el valor de la secuencia
                sbTmp.append(StringUtil.lPad(CODIGO_DE_OPERACION_DET, 
                                             CODIGO_OPERACION_L, CERO));
                sbTmp.append(StringUtil.lPad(CODIGO_DE_DIVISA_DET, 
                                             COD_DIVISA_L, CERO));
                sbTmp.append(StringUtil.lPad(String.valueOf(Math.round(domiTmp.getImporte() * 
                                                                       100)), 
                                             IMPORTE_OPER_DET_L, CERO));
                importeTotal = 
                        importeTotal + Math.round(domiTmp.getImporte() * 100);
                //FIXME Fecha que se esta procesando
                /*sbTmp.append(StringUtil.rPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(domiTmp.getFechaLimite()),
                                             FECHA_LIQUID_DET_L, BLANK));*/
                sbTmp.append(StringUtil.rPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(dNow), 
                                             FECHA_LIQUID_DET_L, BLANK));
                sbTmp.append(StringUtil.rPad("", USO_FUTURO_3_DET_L, BLANK));
                sbTmp.append(StringUtil.lPad(TIPO_DE_VENCIMIENTO_DET, 
                                             TIPO_VENCIMIENTO_DET_L, CERO));
                //FIXME
                /*sbTmp.append(StringUtil.rPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(domiTmp.getFechaLimite()),
                                             FECHA_BAJA_DET_L, BLANK));*/
                sbTmp.append(StringUtil.rPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(dNow), 
                                             FECHA_LIQUID_DET_L, BLANK));
                //FIXME Se usara el banco que este dado de alta por cada cliente
                /*sbTmp.append(StringUtil.lPad(BANCO_RECEPTOR_DET, BANCO_L,
                                             CERO));*/
                sbTmp.append(StringUtil.lPad(String.valueOf(domiTmp.getBankId()), 
                                             BANCO_L, CERO));
                sbTmp.append(StringUtil.lPad(String.valueOf(domiTmp.getBatId()), 
                                             TIPO_CUENTA_CLIENTE_DET_L, CERO));
                sbTmp.append(StringUtil.lPad(domiTmp.getBdBankAccount(), 
                                             NUM_CUENTA_DET_L, CERO));
                sbTmp.append(StringUtil.rPad(domiTmp.getBdBankAccOwner(), 
                                             NOM_CLIENTE_DET_L, BLANK));
                sbTmp.append(StringUtil.rPad(String.valueOf(domiTmp.getBdReferenceNum()), 
                                             REFERENCIA_SERV_DET_L, BLANK));
                sbTmp.append(StringUtil.rPad(domiTmp.getNombreCliente(), 
                                             NOM_TITULAR_SERV_DET_L, BLANK));
                sbTmp.append(StringUtil.lPad(String.valueOf(Math.round(domiTmp.getTaxes() * 
                                                                       100)), 
                                             IMPORTE_IVA_DET_L, CERO));
                //FIXME Validar nombre del archivo
                sbTmp.append(StringUtil.rPad(nombreArchivo, 
                                             REFERENCIA_NUM_EMISOR_DET_L, 
                                             BLANK));
                sbTmp.append(StringUtil.rPad(REF_LEYENDA_EMISOR_DET, 
                                             REFERENCIA_LEY_EMISOR_DET_L, 
                                             BLANK));
                sbTmp.append(StringUtil.lPad(MOTIVO_DEVOLUCION_DET, 
                                             MOTIVO_DEVOLUCION_DET_L, CERO));
                sbTmp.append(StringUtil.rPad("", USO_FUTURO_4_DET_L, BLANK));
                sbArchivo.append(sbTmp);
                //out.println(sbTmp.toString());
            }
            log.debug("TERMINAMOS DE ESCRIBIR CICLO DE DETALLE");
            // --TERMINA CICLO DE DETALLE--

            //--GENERAMOS LINEA DE TOTALIZADOR--
            StringBuffer sbTotalizador = new StringBuffer("");
            sbTotalizador.append(saltoLinea + 
                                 StringUtil.lPad(TIPO_DE_REGISTRO_TOTAL, 
                                                 TIPO_REGISTRO_L, CERO));
            sbTotalizador.append(StringUtil.lPad(String.valueOf(secuencia), 
                                                 NUM_SECUENCIA_L, CERO));
            sbTotalizador.append(StringUtil.lPad(CODIGO_DE_OPERACION_TOTAL, 
                                                 CODIGO_OPERACION_L, CERO));
            //FIXME Validar nombre del archivo
            sbTotalizador.append(StringUtil.rPad(valorArchivo, NUM_BLOQUE_L, 
                                                 BLANK));
            sbTotalizador.append(StringUtil.lPad(String.valueOf(secuencia - 2), 
                                                 NUM_OPER_TOTAL_L, CERO));
            request.setAttribute("totalcuentas", 
                                 String.valueOf(secuencia - 2));
            request.setAttribute("totalimporte", 
                                 new Double(importeTotal / 100));
            sbTotalizador.append(StringUtil.lPad(String.valueOf(importeTotal), 
                                                 IMPORTE_TOTAL_OPER_L, CERO));
            sbTotalizador.append(StringUtil.rPad("", USO_FUTURO_5_TOTAL_L, 
                                                 BLANK));
            sbTotalizador.append(StringUtil.rPad("", USO_FUTURO_6_TOTAL_L, 
                                                 BLANK));
            sbArchivo.append(sbTotalizador);
            //out.println(sbTotalizador.toString());
            out.write(sbArchivo.toString() + saltoLinea);
            //--TERMINAMOS DE GENERAR TOTALIZADOR--

        } catch (IOException e) {
            throw new SCAException(e);
        } finally {
            out.close();
        }
    }
    
    /*
     * CONSTANTES PARA EL ENCABEZADO DEL ARCHIVO AFIRME
     */     
     private static final String AFIRME_TIPO_DE_REGISTRO_ENCAB = "01";     
     private static final String AFIRME_CODIGO_DIVISA = "01";
     private static final String AFIRME_MODALIDAD = "2";
     private static final String AFIRME_BANCO = "062";
     private static final String AFIRME_TIPO_OPERACION = "51";
     private static final String AFIRME_TIPO_CUENTA = "01"; //Cheques
     private static final String AFIRME_CUENTA = "114120510";
     private static final String NOMBRE_ORDENANTE = "GAS NATURAL DEL NOROESTE S.A. DE C.V.";
     private static final String RFC_ORDENANTE = "GNN9706053S3";
     private static final String CODIGO_ACEPTACION_AFIRNE = "PQ";
     private static final String DESCRIPCION_DEL_LOTE = "COBRANZA DE";
    /*
     * CONSTANTES CONTENIDO ARCHIVO AFIRME
     */
     private static final String AFIRME_TIPO_DE_REGISTRO_BODY = "02";  
     private static final String AFIRME_CODIGO_OPERACION = "30";  
     private static final String AFIRME_REF_LEYENDA_ORDENANTE = "ABONO EN CUENTA";
     /*
      * CONSTANTES SUMARIO
      */
      private static final String AFIRME_TIPO_DE_REGISTRO_SUMARIO = "09";
     
    /*
     * CONSTANTES LONGITUD ARCHIVO AFIRME
     */
     private static final int AFIRME_TIPO_DE_REGISTRO_ENCAB_L = 2;
     private static final int AFIRME_NO_SECUENCIA_ENCAB_L = 7;
     private static final int AFIRME_FECHA_PRESENT_ENCAB_L = 8;
     private static final int AFIRME_CODIGO_DIVISA_L = 2;
     private static final int AFIRME_MODALIDAD_L = 1;
     private static final int AFIRME_BANCO_L = 3;
     private static final int AFIRME_TIPO_OPERACION_L = 2;
     private static final int AFIRME_TIPO_CUENTA_L = 2; //Cheques
     private static final int AFIRME_CUENTA_L = 20;
     private static final int NOMBRE_ORDENANTE_L = 40;
     private static final int RFC_ORDENANTE_L = 18;
     private static final int AFIRME_NUMERO_OPERACIONES_L = 7;
     private static final int AFIRME_IMPORTE_OPERACIONES_L = 18;
     private static final int AFIRME_DESCRIPCION_L = 40;
    
     private static final int AFIRME_TIPO_DE_REGISTRO_BODY_L = 2;  
     private static final int AFIRME_CODIGO_OPERACION_L = 2;
     private static final int AFIRME_IMPORTE_TOTALACC_L = 15;
     private static final int AFIRME_BAT_L = 2;
     private static final int AFIRME_BANKACC_L = 20;
     private static final int AFIRME_NOMBRERECEPTOR_L = 40;
     private static final int AFIRME_RFC_L = 18;
     private static final int AFIRME_REFERENCIA_SERVICIO_L = 40;
     private static final int AFIRME_NOMBRE_TITULAR_S_L = 40;
     private static final int AFIRME_IMPORTE_IVA_L = 15;
     private static final int AFIRME_REF_NUM_ORDENANTE_L = 7;
     private static final int AFIRME_REF_LEYENDA_ORDENANTE_L = 40;
     
     private static final int AFIRME_TIPO_DE_REGISTRO_SUMARIO_L = 2;
     private static final int AFIRME_NO_OPERACIONES_L = 7;
        
    //CONSTANTES PARA INDICAR EL ANCHO DE CADA CAMPO HSBC
    private static final int HSBC_TIPOREG_L = 2;
    private static final int HSBC_SECUENCIA_L = 7;
    private static final int HSBC_CODIGO_OP_L = 2;
    private static final int HSBC_BANCO_PARTICIPANTE_L = 3;
    private static final int HSBC_SENTIDO_L = 1;
    private static final int HSBC_SERVICIO_L = 1;
    private static final int HSBC_NUMERO_CONSECUTIVO_L = 5;
    private static final int HSBC_NUMERO_LOTE_L = 7;
    private static final int HSBC_FECHA_PRES_L = 8;
    private static final int CODIGO_DIVISA_L = 2;
    private static final int MOTIVO_RECH_ENC_L = 2;
    private static final int MODALIDAD_L = 1;
    private static final int USO_FUTURO_CCE_L = 40;
    private static final int USO_FUTURO_CCS_L = 40;
    private static final int USO_FUTURO_BANCO_L = 406;
    private static final int IMPORTE_OP_L = 15;
    private static final int USO_FUTURO_CCE_L_D = 16;
    private static final int TIPO_DE_OPERACION_L = 2;
    private static final int TIPO_DE_CUENTA_L = 2;
    private static final int CUENTA_L = 20;
    private static final int CUENTANAME_L = 40;
    private static final int RFC_CURP_L = 18;
    private static final int HSBC_REFERENCIA_L = 40;
    private static final int IVA_L = 15;
    private static final int HSBC_REFERENCIA_O = 7;
    private static final int HSBC_REFRENCIA_LEY_L = 40;
    private static final int HSBC_CLAVE_RASTREO_L = 30;
    private static final int HSBC_MOT_DEV_L = 2;
    private static final int USO_FUTURO_ZONA_BANCO_L = 12;
    private static final int HSBC_REFRENCIA_CLIENTE_L = 30;
    private static final int HSBC_DESCRIPCION_R_L = 30;
    private static final int HSBC_NUMERO_OP_L = 7;
    private static final int HSBC_IMPORTE_T_L = 18;
    private static final int USO_FUTURO_ZONA_BANCO__F_L = 399;
    
    //CONSTANTES PARA HSBC
    private static final String HSBC_TIPOREG_ENCABEZADO = "01" ;
    private static final String HSBC_TIPOREG_DETALLE = "02" ;
    private static final String HSBC_TIPOREG_SUMARIO = "09" ;
    private static final String HSBC_CODIGO_OPERACION_ENCABEZADO = "30";
    private static final String HSBC_CODIGO_OPERACION_DETALLE = "30";
    private static final String HSBC_CODIGO_OPERACION_SUMARIO = "30";
    private static final String HSBC_BANCO_PARTICIPANTE_ENCABEZADO = "021";
    private static final String HSBC_SENTIDO_ENCABEZADO = "E";
    private static final String HSBC_SERVICIO_ENCABEZADO = "2";
    private static final String HSBC_NUMERO_LOTE_ENCABEZADO = "0099999";
    private static final String CODIGO_DIVISA_ENCABEZADO = "01";
    private static final String MOTIVO_RECH_ENC = "00";
    private static final String CODIGO_DIVISA_DETALLE = "01";
    private static final String MODALIDAD_ENCABEZADO = "2";
    private static final String TIPO_DE_OPERACION_DETALLE = "51";
    private static final String TIPO_DE_CTAORIG_DETALLE = "01";
    private static final String TIPO_DE_CUENTA_ORIG = "05";
    private static final String RFC_CURP = "XAXX010101000";
    private static final String TIPO_DE_CUENTA_R = "05";
    private static final String HSBC_REFRENCIA_LEY = "TRANSFERENCIA DE FONDOS";
    private static final String HSBC_MOT_DEV = "00";

          
     /**
      * @created: LEONEL ADAME
      * FUNCION QUE GENERA EL ARCHIVO DE COBRANZA AFIRME
      * @param ruta VARIABLE QUE SIRVE PARA CONCATENAR AL NOMBRE DEL ARCHIVO
      * @param nombreArchivo NOMBRE DEL ARCHIVO SIN LA EXTENSION TXT
      * @param DomiList LISTA DE CUENTAS DOMICILIADAS
      * @param request
      * @throws com.tecmty.SCAException
      */
    
    public static void generaArchivoAFIRME(String ruta, String nombreArchivo, String valorArchivo, 
                                             ArrayList DomiList, Date dNow, 
                                             HttpServletRequest request) throws SCAException, 
                                                                                IOException, 
                                                                                SQLException {
        BufferedWriter out = null;
        try {
            long secuencia = 1;
            File file = new File(ruta + nombreArchivo);
            out = 
    new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file),
                                          "windows-1252"));
            String saltoLinea = "\r\n";
            StringBuffer sbArchivo = new StringBuffer("");
            StringBuffer sbEncabezado = new StringBuffer("");
            //---GENERAMOS LINEA DE ENCABEZADO---
            sbEncabezado.append(StringUtil.lPad(AFIRME_TIPO_DE_REGISTRO_ENCAB, 
                                                AFIRME_TIPO_DE_REGISTRO_ENCAB_L, CERO));
            sbEncabezado.append(StringUtil.lPad(String.valueOf(secuencia), 
                                                AFIRME_NO_SECUENCIA_ENCAB_L, CERO));
            secuencia++; //aumentamos en 1 el valor de la secuencia
            sbEncabezado.append(StringUtil.lPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(dNow), 
                                                AFIRME_FECHA_PRESENT_ENCAB_L, CERO));
            sbEncabezado.append(StringUtil.lPad(AFIRME_CODIGO_DIVISA, 
                                                AFIRME_CODIGO_DIVISA_L, CERO));
            sbEncabezado.append(StringUtil.lPad(AFIRME_MODALIDAD, 
                                                AFIRME_MODALIDAD_L, CERO));
            sbEncabezado.append(StringUtil.lPad(AFIRME_BANCO, 
                                                AFIRME_BANCO_L, CERO));
            sbEncabezado.append(StringUtil.lPad(AFIRME_TIPO_OPERACION, 
                                                AFIRME_TIPO_OPERACION_L, CERO));
            sbEncabezado.append(StringUtil.lPad(Constants.DOMICILIACION_VENCIMIENTO_DATE_FORMAT.format(dNow), 
                                                AFIRME_FECHA_PRESENT_ENCAB_L, CERO));
            sbEncabezado.append(StringUtil.lPad(AFIRME_TIPO_CUENTA, 
                                                AFIRME_TIPO_CUENTA_L, CERO)); 
            sbEncabezado.append(StringUtil.lPad(AFIRME_CUENTA, 
                                                AFIRME_CUENTA_L, CERO));     
            sbEncabezado.append(StringUtil.rPad(NOMBRE_ORDENANTE, 
                                                NOMBRE_ORDENANTE_L, BLANK));    
            sbEncabezado.append(StringUtil.rPad(RFC_ORDENANTE, 
                                                RFC_ORDENANTE_L, BLANK));
            sbEncabezado.append(StringUtil.lPad(String.valueOf(DomiList.size()), 
                                                AFIRME_NUMERO_OPERACIONES_L, CERO));
            //IMPORTE TOTAL DE OPERACIONES
            DomiciliacionGenVO domiTmp = (DomiciliacionGenVO)DomiList.get(0);
            //long referencia_servicio_emisor = getNumeroReferenciaAfirme(1);
            String titular_del_servicio = Constants.NOMBRE_TITULAR_AFIRME;
            double importeTotal = 0;
            for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                 domiTmp = (DomiciliacionGenVO)i.next();
                 importeTotal += Math.round(domiTmp.getImporte() * 100);
            }
            
            long importeFormat = 0;
            
            sbEncabezado.append(StringUtil.lPad(String.valueOf(new Double(importeTotal).longValue()), 
                                                AFIRME_IMPORTE_OPERACIONES_L, CERO));
            
            sbEncabezado.append(StringUtil.rPad(DESCRIPCION_DEL_LOTE + " " + 
                                                Constants.DATE_FORMAT_LAYOUT.format(dNow), 
                                                AFIRME_DESCRIPCION_L, BLANK));
                                                
            request.setAttribute("totalimporte", 
                                 new Double(importeTotal /100));        //LOL                                        
            
            sbArchivo.append(sbEncabezado);
            //out.println(sbEncabezado.toString());
            log.debug("TERMINAMOS DE ESCRIBIR ENCABEZADO");
            //--------------TERMINA LINEA DE ENCABEZADO---------------------------------------

            //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA A COBRAR---
            for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                domiTmp = (DomiciliacionGenVO)i.next();
                StringBuffer sbTmp = new StringBuffer("");
                
                sbTmp.append(saltoLinea + 
                             StringUtil.lPad(AFIRME_TIPO_DE_REGISTRO_BODY, 
                                             AFIRME_TIPO_DE_REGISTRO_BODY_L, CERO));
                sbTmp.append(StringUtil.lPad(String.valueOf(secuencia), 
                                             AFIRME_NO_SECUENCIA_ENCAB_L, CERO));
                secuencia++; //aumentamos en 1 el valor de la secuencia
                sbTmp.append(StringUtil.lPad(AFIRME_CODIGO_OPERACION, 
                                             AFIRME_CODIGO_OPERACION_L, CERO));  
                sbTmp.append(StringUtil.lPad(domiTmp.getBankCve(),//banco receptor, 
                                             AFIRME_BANCO_L, CERO));  
                // Importe de la operacion                
                importeFormat = (Math.round(domiTmp.getImporte()*100));
                sbTmp.append(StringUtil.lPad(String.valueOf(importeFormat),//banco receptor, 
                                             AFIRME_IMPORTE_TOTALACC_L, CERO));
                                             
                sbTmp.append(StringUtil.lPad(String.valueOf(domiTmp.getBatId()),//tipo receptor, 
                                             AFIRME_BAT_L, CERO));         
                
               sbTmp.append(StringUtil.lPad(domiTmp.getBdBankAccount(),//No cuenta receptor, domiTmp.getBdBankAccount()
                                              AFIRME_BANKACC_L, CERO)); 
                sbTmp.append(StringUtil.rPad(domiTmp.getBdBankAccOwner(),//Nombre, --------------------
                                              AFIRME_NOMBRERECEPTOR_L, BLANK));
                sbTmp.append(StringUtil.lPad("",//RFC, 
                                             AFIRME_RFC_L, BLANK));
                sbTmp.append(StringUtil.rPad(StringUtil.lPad(String.valueOf(domiTmp.getCuenta()),AFIRME_REF_NUM_ORDENANTE_L,CERO),//referencia servicio emisor, 
                                             AFIRME_REFERENCIA_SERVICIO_L, BLANK));
                sbTmp.append(StringUtil.rPad(titular_del_servicio,//nombre titular, 
                                             AFIRME_NOMBRE_TITULAR_S_L, BLANK));
                sbTmp.append(StringUtil.lPad("",//iva, 
                                             AFIRME_IMPORTE_IVA_L, CERO));                                            
                sbTmp.append(StringUtil.lPad(String.valueOf(domiTmp.getCuenta()),//, 
                                             AFIRME_REF_NUM_ORDENANTE_L, CERO));
                sbTmp.append(StringUtil.rPad(AFIRME_REF_LEYENDA_ORDENANTE,//, 
                                             AFIRME_REF_LEYENDA_ORDENANTE_L, BLANK));                                            
                                             
                sbArchivo.append(sbTmp);
                //out.println(sbTmp.toString());
            }
            log.debug("TERMINAMOS DE ESCRIBIR CICLO DE DETALLE");
            // --TERMINA CICLO DE DETALLE--

            //--GENERAMOS LINEA DE TOTALIZADOR--
            StringBuffer sbTotalizador = new StringBuffer("");
            sbTotalizador.append(saltoLinea + 
                                 StringUtil.lPad(AFIRME_TIPO_DE_REGISTRO_SUMARIO, 
                                                 AFIRME_TIPO_DE_REGISTRO_SUMARIO_L, CERO));
                                                 
            sbTotalizador.append(StringUtil.lPad(String.valueOf(secuencia),//, 
                                         AFIRME_NO_SECUENCIA_ENCAB_L, CERO));
                                         
            sbTotalizador.append(StringUtil.lPad(String.valueOf(secuencia - 2),//, 
                                         AFIRME_NO_OPERACIONES_L, CERO));
                                      
            importeFormat = (new Double(importeTotal)).longValue();   
            sbTotalizador.append(StringUtil.lPad(String.valueOf(importeFormat), 
                                        AFIRME_IMPORTE_OPERACIONES_L, CERO));
            
            request.setAttribute("totalcuentas", 
                                 String.valueOf(secuencia - 2));
                
            sbArchivo.append(sbTotalizador);
            
            //out.println(sbTotalizador.toString()); 

            out.write(sbArchivo.toString() + saltoLinea);
            //--TERMINAMOS DE GENERAR TOTALIZADOR--

        } catch (IOException e) {
            throw new SCAException(e);
        } finally {
            out.close();
        }
    }
     /**
      * @created: ALEJANDRO JUÁREZ ALVAREZ  
      * FUNCION QUE GENERA EL ARCHIVO DE COBRANZA HSBC
      * @param ruta VARIABLE QUE SIRVE PARA CONCATENAR AL NOMBRE DEL ARCHIVO
      * @param nombreArchivo NOMBRE DEL ARCHIVO SIN LA EXTENSION TXT
      * @param DomiList LISTA DE CUENTAS DOMICILIADAS
      * @param request
      * @throws com.tecmty.SCAException
      */
    
    public static void generaArchivoHSBC(String ruta, String nombreArchivo, String valorArchivo, 
                                             ArrayList DomiList, Date dNow, 
                                             HttpServletRequest request) throws SCAException, 
                                                                                IOException, 
                                                                                SQLException {
        BufferedWriter out = null;
        try {
            long secuencia = 1;
            File file = new File(ruta + nombreArchivo);
            out = 
    new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file),
                                          "windows-1252"));
            String saltoLinea = "\r\n";
            StringBuffer sbArchivo = new StringBuffer("");
            StringBuffer sbEncabezado = new StringBuffer("");
            DomiciliacionGenVO domiTotal = (DomiciliacionGenVO)DomiList.get(0);
                        
            String dia_genera_info = Constants.HSBC_DATE_DAY.format(dNow);
            String fecha_presentacion = Constants.HSBC_DATE_FORMAT.format(dNow);
            String fecha_actual = Constants.HSBC_DATE_FORMAT.format(dNow);
            String sNameFileRef = " "+Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow)+"."+dia_genera_info+StringUtil.lPad(valorArchivo, HSBC_NUMERO_CONSECUTIVO_L, CERO);
            
            Calendar cal = Calendar.getInstance();
            //System.out.println(cal.get(Calendar.DAY_OF_WEEK));
            if(cal.get(Calendar.DAY_OF_WEEK)>=Constants.HSBC_DAY_INICIO_SEMANA && cal.get(Calendar.DAY_OF_WEEK)<Constants.HSBC_DAY_FINAL_SEMANA) {
                cal.add(Calendar.DATE, Constants.HSBC_DAY_SEMANA);
            }
            else if (cal.get(Calendar.DAY_OF_WEEK) == Constants.HSBC_DAY_FINAL_SEMANA){
                cal.add(Calendar.DATE,Constants.HSBC_DAY_VIERNES);
                
            }
            else if (cal.get(Calendar.DAY_OF_WEEK) == Constants.HSBC_DAY_FINAL_SABADO ) {
                cal.add(Calendar.DATE,Constants.HSBC_DAY_SABADO);
            }
            //System.out.println(cal.get(Calendar.DAY_OF_WEEK));
            dNow=cal.getTime();
            fecha_presentacion = Constants.HSBC_DATE_FORMAT.format(dNow);
            //System.out.println(fecha_presentacion);
            
            InvoiceSystemVO doFilter = new InvoiceSystemVO();
            doFilter.setInsysId(Long.parseLong(Constants.ORG_GNN));
            List rlist = InvoiceSystemDAO.select(doFilter, null, null);
            InvoiceSystemDO invoiceSys = (InvoiceSystemDO)rlist.get(0);
            
            long montoTotal = 0;
            double montoParcial = 0;
            long numTransacciones = 0;
            
            //SE CALCULA EL MONTO TOTAL Y EL NUMERO DE TRANSACCIONES
            for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                domiTotal = (DomiciliacionGenVO)i.next();
                montoTotal = montoTotal + Math.round(domiTotal.getImporte() * 100);
                numTransacciones++;
            }
            log.info("montoTotal= " + montoTotal);
            
            
            //---GENERAMOS LINEA DE ENCABEZADO---
             sbEncabezado.append(StringUtil.rPad(HSBC_TIPOREG_ENCABEZADO, HSBC_TIPOREG_L, CERO)); 
             sbEncabezado.append(StringUtil.lPad(String.valueOf(secuencia), HSBC_SECUENCIA_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(HSBC_CODIGO_OPERACION_ENCABEZADO, HSBC_CODIGO_OP_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(HSBC_BANCO_PARTICIPANTE_ENCABEZADO, HSBC_BANCO_PARTICIPANTE_L, CERO)); //HSBC 21
             sbEncabezado.append(StringUtil.rPad(HSBC_SENTIDO_ENCABEZADO, HSBC_SENTIDO_L, CERO));//SENTIDO ENTRADA=e (Empresa a Banco)
             sbEncabezado.append(StringUtil.rPad(HSBC_SERVICIO_ENCABEZADO, HSBC_SERVICIO_L, CERO));//DOMICIALIACION
             sbEncabezado.append( dia_genera_info + StringUtil.lPad(valorArchivo, HSBC_NUMERO_CONSECUTIVO_L, CERO));
             sbEncabezado.append(StringUtil.rPad(fecha_actual, HSBC_FECHA_PRES_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(CODIGO_DIVISA_ENCABEZADO, CODIGO_DIVISA_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(MOTIVO_RECH_ENC, MOTIVO_RECH_ENC_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(MODALIDAD_ENCABEZADO, MODALIDAD_L, CERO));
             sbEncabezado.append(StringUtil.rPad("", USO_FUTURO_CCE_L, BLANK));
             sbEncabezado.append(StringUtil.rPad("", USO_FUTURO_BANCO_L, BLANK)); 
             
             
             sbEncabezado.append(saltoLinea);
             DomiciliacionGenVO domiTmp = (DomiciliacionGenVO)DomiList.get(0);
             log.info("--referencia= " + domiTmp.getBdReferenceNum());//fixme
             sbArchivo.append(sbEncabezado);

             
             log.debug("TERMINAMOS DE ESCRIBIR ENCABEZADO");
            //--------------TERMINA LINEA DE ENCABEZADO---------------------------------------

             //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA A COBRAR---
                 for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                     domiTmp = (DomiciliacionGenVO)i.next();
                     StringBuffer sbTmp = new StringBuffer("");
                     secuencia++; //se aumenta el valor de la secuencia en 1    
                     
                      montoParcial = Math.round(domiTmp.getImporte()*100);
                      long montoP = (long)montoParcial;
            
                     sbTmp.append(StringUtil.rPad(HSBC_TIPOREG_DETALLE, HSBC_TIPOREG_L, CERO));
                     sbTmp.append(StringUtil.lPad(String.valueOf(secuencia), HSBC_SECUENCIA_L, CERO)); 
                     sbTmp.append(StringUtil.rPad(HSBC_CODIGO_OPERACION_DETALLE, HSBC_CODIGO_OP_L, CERO));
                     sbTmp.append(StringUtil.rPad(CODIGO_DIVISA_DETALLE, CODIGO_DIVISA_L, CERO));
                     sbTmp.append(StringUtil.rPad(fecha_presentacion, HSBC_FECHA_PRES_L, CERO)); 
                     sbTmp.append(StringUtil.rPad(HSBC_BANCO_PARTICIPANTE_ENCABEZADO, HSBC_BANCO_PARTICIPANTE_L, CERO));
                     sbTmp.append(StringUtil.lPad(String.valueOf(domiTmp.getBankId()), HSBC_BANCO_PARTICIPANTE_L, CERO));
                     sbTmp.append(StringUtil.lPad(String.valueOf(montoP), IMPORTE_OP_L, CERO)); 
                     sbTmp.append(StringUtil.rPad("", USO_FUTURO_CCE_L_D, BLANK)); 
                     sbTmp.append(StringUtil.rPad(TIPO_DE_OPERACION_DETALLE, TIPO_DE_OPERACION_L, CERO)); 
                     sbTmp.append(StringUtil.rPad(fecha_actual, HSBC_FECHA_PRES_L, CERO)); 
                     sbTmp.append(StringUtil.rPad(TIPO_DE_CTAORIG_DETALLE, TIPO_DE_CUENTA_L, CERO));  //Siempre es cheques
                     sbTmp.append(StringUtil.lPad(String.valueOf(invoiceSys.getAccountServiceHsbc()), CUENTA_L, CERO)); 
                     sbTmp.append(StringUtil.rPad(invoiceSys.getNombreEmpresa(), CUENTANAME_L, BLANK)); 
                     sbTmp.append(StringUtil.rPad(String.valueOf(invoiceSys.getRfcCompany()), RFC_CURP_L , BLANK));
                     
                     if(domiTmp.getBatId() == 1){
                        sbTmp.append(StringUtil.rPad(Constants.HSBC_TIPOCUENTA_CHEQUE, TIPO_DE_CUENTA_L, CERO));
                     }
                     else if(domiTmp.getBatId() == 3) {
                        sbTmp.append(StringUtil.rPad(Constants.HSBC_TIPOCUENTA_DEBITO, TIPO_DE_CUENTA_L, CERO)); 
                     }
                     else if(domiTmp.getBatId() == 40) {
                     
                         sbTmp.append(StringUtil.rPad(Constants.HSBC_TIPOCUENTA_CLABE, TIPO_DE_CUENTA_L, CERO)); 
                     }
                     sbTmp.append(StringUtil.lPad(domiTmp.getBdBankAccount(), CUENTA_L, CERO)); 
                     sbTmp.append(StringUtil.rPad(domiTmp.getBdBankAccOwner(), CUENTANAME_L, BLANK));
                     sbTmp.append(StringUtil.rPad("", RFC_CURP_L , BLANK));
                     sbTmp.append(StringUtil.rPad(domiTmp.getBdReferenceNum(), HSBC_REFERENCIA_L , BLANK));
                     sbTmp.append(StringUtil.rPad(domiTmp.getNombreCliente(), HSBC_REFERENCIA_L, BLANK));
                     sbTmp.append(StringUtil.lPad("0", IVA_L, CERO)); 
                     sbTmp.append(StringUtil.lPad(String.valueOf(domiTmp.getCuenta()), HSBC_REFERENCIA_O , CERO));//AQUI VA EL ACC_ID
                     sbTmp.append(StringUtil.rPad(Constants.HSBC_LEYENDA_ORIGINADOR, HSBC_REFRENCIA_LEY_L , BLANK));
                     sbTmp.append(StringUtil.rPad("", HSBC_CLAVE_RASTREO_L, BLANK));
                     sbTmp.append(StringUtil.rPad(HSBC_MOT_DEV, HSBC_MOT_DEV_L, CERO));
                     sbTmp.append(StringUtil.rPad(fecha_actual, HSBC_FECHA_PRES_L, CERO)); //fecha limite
                     sbTmp.append(StringUtil.rPad("", USO_FUTURO_ZONA_BANCO_L, BLANK));
                     sbTmp.append(StringUtil.rPad(domiTmp.getBdReferenceNum(), HSBC_REFRENCIA_CLIENTE_L, BLANK));
                     sbTmp.append(StringUtil.rPad(domiTmp.getBdReferenceNum()+sNameFileRef, HSBC_DESCRIPCION_R_L, BLANK));
                     sbTmp.append(saltoLinea);     
                     
                     
                     sbArchivo.append(sbTmp);
                 }
                 log.debug("TERMINAMOS DE ESCRIBIR CICLO DE DETALLE");
            // --TERMINA CICLO DE DETALLE--

            //--GENERAMOS LINEA DE TOTALIZADOR--
            StringBuffer sbSumario = new StringBuffer("");
            secuencia++;
            
            sbSumario.append(StringUtil.rPad(HSBC_TIPOREG_SUMARIO, HSBC_TIPOREG_L, CERO)); 
            sbSumario.append(StringUtil.lPad(String.valueOf(secuencia), HSBC_SECUENCIA_L, CERO));  
            sbSumario.append(StringUtil.rPad(HSBC_CODIGO_OPERACION_SUMARIO, HSBC_CODIGO_OP_L, CERO));
            sbSumario.append( dia_genera_info + StringUtil.lPad(valorArchivo, HSBC_NUMERO_CONSECUTIVO_L, CERO));
            sbSumario.append(StringUtil.lPad(String.valueOf(numTransacciones), HSBC_NUMERO_OP_L, CERO)); 
            sbSumario.append(StringUtil.lPad(String.valueOf(montoTotal), HSBC_IMPORTE_T_L, CERO));
            sbSumario.append(StringUtil.rPad("", USO_FUTURO_CCS_L, BLANK));
            sbSumario.append(StringUtil.rPad("", USO_FUTURO_ZONA_BANCO__F_L, BLANK));
            sbSumario.append(saltoLinea);
            
            sbArchivo.append(sbSumario);
            //remplazar caracteres en el archivo
            String sbfArchivo = TDCMngr.ReplaceChar(sbArchivo.toString());
            out.write(sbfArchivo.toString());
            request.setAttribute("totalcuentas", String.valueOf(secuencia-2));
            request.setAttribute("totalimporte", Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(Double.parseDouble(Long.toString(montoTotal))/100));
        } catch (IOException e) {
            throw new SCAException(e);
        } finally {
            out.close();
        }
    }
    

    /**
     * @created: SALVADOR MORENO
     * FUNCION QUE CREA UN ARCHIVO TXT PARA QUE CAJA EXTERNE INTEGRE LOS PAGOS
     * @param ruta PARTE DEL NOMBRE COMO SE CREARA EL ARCHIVO
     * @param nombreArchivo PARTE DEL NOMBRE DEL ARCHIVO SIN EL TXT
     * @param DomiList LISTA DE CUENTAS PAGADAS POR EL BANCO
     * @throws com.tecmty.SCAException
     */
    public static void generaArchivoCajaExterna(String ruta, 
                                                String nombreArchivo, 
                                                List DomiList) throws SCAException {
        double totalimporte = 0;
        Date dNow = new Timestamp(System.currentTimeMillis());
        PrintWriter out = null;
        try {
            File file = new File(ruta + nombreArchivo + ".txt");
            out = new PrintWriter(new BufferedWriter(new FileWriter(file)));
            HisDomiciliationDO hisDomiDO;
            //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA COBRADA---
            for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                hisDomiDO = (HisDomiciliationDO)i.next();
                //StringBuffer barcode = new StringBuffer("995");
                //barcode.append(StringUtil.lPad(String.valueOf(hisDomiDO.getAccId()),8, CERO));
                //barcode.append(StringUtil.lPad(String.valueOf(Math.round(hisDomiDO.getTotalAmount() * 100)), 10, CERO));
                //String codigobarras = generaBarCode(barcode.toString());
                StringBuffer sbTmp = new StringBuffer("");
                sbTmp.append(StringUtil.lPad("", 29, BLANK));
                sbTmp.append(Constants.DOMICILIACION_DATE_FORMAT.format(hisDomiDO.getLiquidationDate()));
                sbTmp.append(StringUtil.lPad("", 7, BLANK));
                sbTmp.append(StringUtil.lPad(String.valueOf(hisDomiDO.getAccId()), 
                                             6, CERO));
                sbTmp.append(StringUtil.lPad("", 46, BLANK));
                sbTmp.append(StringUtil.lPad(String.valueOf(hisDomiDO.getTotalAmount()), 
                                             16, CERO));
                totalimporte = totalimporte + hisDomiDO.getTotalAmount();
                out.println(sbTmp.toString());
            }
            StringBuffer lastline = new StringBuffer("");
            lastline.append(StringUtil.lPad("", 44, BLANK));
            lastline.append(StringUtil.lPad(String.valueOf(DomiList.size()), 
                                            25, CERO));
            lastline.append(StringUtil.lPad("", 27, BLANK));
            lastline.append(StringUtil.lPad(String.valueOf(totalimporte), 16, 
                                            CERO));
            out.println(lastline.toString());
            log.debug("TERMINAMOS DE ESCRIBIR CICLO DE DETALLE");
            // --TERMINA CICLO DE DETALLE--
        } catch (IOException e) {
            throw new SCAException(e);
        } finally {
            out.close();
        }
    }


    /**FUNCION QUE GENERA UN CODIGO DE BARRAS VALIDO 
     * @param cuentaImporte STRING CON LA CUENTA Y EL IMPORTE
     * @return CODIGO DE BARRAS
     */
    public static String generaBarCode(String cuentaImporte) {
        String barCode = cuentaImporte;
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
        return barCode + String.valueOf(acum);
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA TRAER VALOR DE DOMI_GEN_PATH DE PARAMETROS GENERALES
     */
    private static final String GENPARAMS_DOMICILIACION_GENERATE_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
        Constants.DOMICILIATION_GENERATED_PATH + "'";

    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA LA LISTA QUE REGRESA EL SELECT A PARAMETROS GENERALES
     * @return 
     * @throws SQLException
     */
    public static List getDomiciGenPath() throws SQLException {
        return DataAccessObject.select(GENPARAMS_DOMICILIACION_GENERATE_SQL, 
                                       null, new ConnectorVO());
    }

    /**@created: SALVADOR MORENO
     * QUERY QUE REGRESA DOS REGISTROS DE PARAMETROS GENERALES
     */
    private static final String GENPARAMS_DOMICILIACION_RENAME_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
        Constants.DOMICILIATION_RECEPTION_PATH + "' OR NAME = '" + 
        Constants.DOMICILIATION_RENAMED_PATH + "'";

    /**@created: SALVADOR MORENO
     * FUNCION PARA OBTENER LOS 2 PATH NECESARIOS PARA EL RENOMBRE DE ARCHIVOS
     * @return
     * @throws SQLException
     */
    public static List getDomiciRenamePath() throws SQLException {
        return DataAccessObject.select(GENPARAMS_DOMICILIACION_RENAME_SQL, 
                                       null, new ConnectorVO());
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA OBTENER EL PATH DONDE SE GUARDARAN LOS ARCHIVOS PROCESADOS DE 
     * DOMICIALIACION
     */
    private static final String GENPARAMS_DOMICILIACION_PROCESED_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
        Constants.DOMICILIATION_PROCESED_PATH + "' OR NAME = '" + 
        Constants.DOMICILIATION_RENAMED_PATH + "'";

    /**@created: SALVADOR MORENO
     * FUNCION PARA OBTENER DE PARAMETROS GENERALES EL PATH DONDE SE GUARDAN LOS
     * ARCHIVOS QUE SE HAN PROCESADO DE DOMICILIACION
     * @return
     * @throws SQLException
     */
    public static List getDomiciProcesedPath() throws SQLException {
        return DataAccessObject.select(GENPARAMS_DOMICILIACION_PROCESED_SQL, 
                                       null, new ConnectorVO());
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA OBTENER DE PARAMETROS GENERALES EL LIMITE DE CONSUMO PARA DOMICILIACION
     */
    private static final String GENPARAMS_DOMICILIACION_CONSUMPTION_LIMIT_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
        Constants.DOMICILIATION_CONSUMPTION_LIMIT + "'";

    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA EL LIMITE DE CONSUMO PARA DOMICIALIACION DE LA TABLA DE 
     * PARAMETROS GENERALES
     * @return
     * @throws SQLException
     */
    public static List getDomiciConsuptionLimit() throws SQLException {
        return DataAccessObject.select(GENPARAMS_DOMICILIACION_CONSUMPTION_LIMIT_SQL, 
                                       null, new ConnectorVO());
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA FORMAR LA PANTALLA DE GENERACION DE ARCHIVO CON 10 FILTROS
     */
    private static String QUERY_GENERACION_PANTALLA = 
        "SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR, CABA.BANK_DESCRIPTION," + 
        "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name," + 
        "(SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name," + 
        "CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO, " + 
        "CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE, " + 
        "NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANKD.BAT_ID, BANKD.BD_REFERENCE_NUM, " + 
        "BANKD.BD_BANK_ACCOUNT, BANKD.BD_BANK_ACC_OWNER, BANKD.BD_CONSUMPTION_LIMIT TOPE, L.ANM_ID, " + 
        "NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES, " + 
        "NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC " + 
        "INNER JOIN BANK_DOMICILIATION BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.BD_STATUS= ?  " ; 
        
    private static String QUERY_GENERACION_PANTALLA2 = 
        "AND BANKD.BANK_ID = ?" ;
        
    private static String QUERY_GENERACION_PANTALLA3 = 
        ") INNER JOIN LOTS LOT ON " + 
        "(ACC.LOT_ID = LOT.LOT_ID AND LOT.SEC_ID = ? AND LOT.SUB_ID = ?) INNER JOIN CURRENT_PERIOD CPD ON " + 
        "(LOT.SEC_ID = CPD.SEC_ID AND LOT.SUB_ID = CPD.SUB_ID) INNER JOIN CAT_COMMERCIAL_CALENDAR CCC ON " + 
        "(CCC.SUB_ID = LOT.SUB_ID AND CCC.SEC_ID = LOT.SEC_ID AND CCC.CCC_PERIOD = CPD.CCC_PERIOD) " + 
        /*"INNER JOIN SUB_X_SEC SUBSEC ON (SUBSEC.SUB_ID = LOT.SUB_ID AND SUBSEC.SEC_ID = LOT.SEC_ID AND " + 
        "SUBSEC.SXS_BILL_STATUS = ? AND SUBSEC.SXS_STATUS = ? ) " +*/
        "LEFT JOIN (SELECT M.ACC_ID, " + 
        "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0))  " + 
        "- (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) " + 
        "+ NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
        "FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) INNER JOIN LOTS L ON " + 
        "(A.LOT_ID = L.LOT_ID AND L.SEC_ID = ? AND L.SUB_ID = ? ) INNER JOIN CURRENT_PERIOD CP ON " + 
        "(L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN BANK_DOMICILIATION BANKD ON " + 
        "(BANKD.ACC_ID = A.ACC_ID AND BANKD.BD_STATUS = ? " ;
        
        private static String QUERY_GENERACION_PANTALLA4 = 
        ") WHERE 1=1 " + 
        "AND M.MOV_APPLY_PERIOD <=  CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON " + 
        "(ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD) " + 
        "LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) "+
        "INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID)";


    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE REGISTROS A DEPLEGAR EN GENERACION DE ARCHIVO
     * CON BASE A 10 FILTROS
     * @param bank_id BANCO PARA EL CUAL SE VA A GENERAR EL ARCHIVO A DOMICIALIAR
     * @param sector SECTOR DEL CUAL SE QUIERE GENERAR EL ARCHIVO A DOMICILIAR
     * @param subsistema SUBSITEMA DEL CUAL SE QUIERE GENERAR EL ARCHIVO A DOMICILIAR
     * @return
     * @throws SQLException
     */
    public static List getDomiciliacionGenVO(String bank_id, String sector, 
                                             String subsistema) throws SQLException {
        List lParams = new ArrayList();
        String cad=QUERY_GENERACION_PANTALLA;
        lParams.add(new String(Constants.ACTIV));
        if(!bank_id.equals("-1"))
         {
          lParams.add(new Long (Long.parseLong(bank_id)));
          cad+=QUERY_GENERACION_PANTALLA2;
         }
        lParams.add(new Long (sector));
        lParams.add(new Long (subsistema));
        //lParams.add(Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR);
       // lParams.add(Constants.ACTIV);
        lParams.add(new Long (sector));
        lParams.add(new Long (subsistema));
        lParams.add(new String(Constants.ACTIV));
        cad+=QUERY_GENERACION_PANTALLA3;
        if(!bank_id.equals("-1"))
         {
          lParams.add(new Long (Long.parseLong(bank_id)));
          cad+=QUERY_GENERACION_PANTALLA2;
         }
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        cad+=QUERY_GENERACION_PANTALLA4;
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(cad, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(DomiciliacionGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA FORMAR LA PANTALLA DE GENERACION DE ARCHIVO CON 6 FILTROS
     */
     private static String QUERY_GENERACION_PANTALLA_ALL =
         //"/*INNER JOIN SUB_X_SEC SUBSEC ON (SUBSEC.SUB_ID = LOT.SUB_ID AND SUBSEC.SEC_ID = LOT.SEC_ID AND " + 
         //"SUBSEC.SXS_BILL_STATUS = ? AND SUBSEC.SXS_STATUS = ? )*/ " +
         "SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR, CABA.BANK_DESCRIPTION, CABA.BANK_CVE_AF," + 
         "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name," + 
         "(SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name," + 
         "CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO, " + 
         "CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE, " + 
         "NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID,BANKD.BANK_ID_SERVICE, BANKD.BAT_ID, BANKD.BD_REFERENCE_NUM, " + 
         "BANKD.BD_BANK_ACCOUNT, BANKD.BD_BANK_ACC_OWNER, BANKD.BD_CONSUMPTION_LIMIT TOPE, L.ANM_ID, " + 
         "NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES, " + 
         "NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC " + 
         "INNER JOIN BANK_DOMICILIATION BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.BD_STATUS= ?  " + 
         ") INNER JOIN LOTS LOT ON " + 
         "(ACC.LOT_ID = LOT.LOT_ID) INNER JOIN CURRENT_PERIOD CPD ON " + 
         "(LOT.SEC_ID = CPD.SEC_ID AND LOT.SUB_ID = CPD.SUB_ID) INNER JOIN CAT_COMMERCIAL_CALENDAR CCC ON " + 
         "(CCC.SUB_ID = LOT.SUB_ID AND CCC.SEC_ID = LOT.SEC_ID AND CCC.CCC_PERIOD = CPD.CCC_PERIOD) " + 
         "LEFT JOIN (SELECT M.ACC_ID, " + 
         "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0))  " + 
         "- (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) " + 
         "+ NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) " + 
         "+ NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) " + 
         "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) " + 
         "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
         "FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
         "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
         "INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) INNER JOIN LOTS L ON " + 
         "(A.LOT_ID = L.LOT_ID) INNER JOIN CURRENT_PERIOD CP ON " + 
         "(L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN BANK_DOMICILIATION BANKD ON " + 
         "(BANKD.ACC_ID = A.ACC_ID AND BANKD.BD_STATUS = ? ) WHERE 1=1 " + 
         "AND M.MOV_APPLY_PERIOD <=  CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON " + 
         "(ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD) " + 
         "LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) " +
         "INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID)"+
         "WHERE ACC.ACC_ID NOT IN (SELECT ACC_ID FROM HIS_DOMICILIATION " + 
         "                         WHERE APPLY_PERIOD_MONTH = SUBSTR(CPD.CCC_PERIOD,5,6) " +
         "                         AND APPLY_PERIOD_YEAR = SUBSTR(CPD.CCC_PERIOD,1,4))";
    
   /* private static String QUERY_GENERACION_PANTALLA_TODO =
        //"/*INNER JOIN SUB_X_SEC SUBSEC ON (SUBSEC.SUB_ID = LOT.SUB_ID AND SUBSEC.SEC_ID = LOT.SEC_ID AND " + 
        //"SUBSEC.SXS_BILL_STATUS = ? AND SUBSEC.SXS_STATUS = ? ) " +
        "SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR, CABA.BANK_DESCRIPTION, CABA.BANK_CVE_AF," + 
        "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name," + 
        "(SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name," + 
        "CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO, " + 
        "CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE, " + 
        "NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANKD.BAT_ID, BANKD.BD_REFERENCE_NUM, " + 
        "BANKD.BD_BANK_ACCOUNT, BANKD.BD_BANK_ACC_OWNER, BANKD.BD_CONSUMPTION_LIMIT TOPE, L.ANM_ID, " + 
        "NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES, " + 
        "NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC " + 
        "INNER JOIN BANK_DOMICILIATION BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.BD_STATUS= ?  " + 
        "AND BANKD.BANK_ID = ? ) INNER JOIN LOTS LOT ON " + 
        "(ACC.LOT_ID = LOT.LOT_ID) INNER JOIN CURRENT_PERIOD CPD ON " + 
        "(LOT.SEC_ID = CPD.SEC_ID AND LOT.SUB_ID = CPD.SUB_ID) INNER JOIN CAT_COMMERCIAL_CALENDAR CCC ON " + 
        "(CCC.SUB_ID = LOT.SUB_ID AND CCC.SEC_ID = LOT.SEC_ID AND CCC.CCC_PERIOD = CPD.CCC_PERIOD) " + 
        "LEFT JOIN (SELECT M.ACC_ID, " + 
        "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0))  " + 
        "- (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) " + 
        "+ NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
        "FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) INNER JOIN LOTS L ON " + 
        "(A.LOT_ID = L.LOT_ID) INNER JOIN CURRENT_PERIOD CP ON " + 
        "(L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN BANK_DOMICILIATION BANKD ON " + 
        "(BANKD.ACC_ID = A.ACC_ID AND BANKD.BD_STATUS = ?  AND BANKD.BANK_ID = ? ) WHERE 1=1 " + 
        "AND M.MOV_APPLY_PERIOD <=  CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON " + 
        "(ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD) " + 
        "LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) " +
        "INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID)"+
        "WHERE ACC.ACC_ID NOT IN (SELECT ACC_ID FROM HIS_DOMICILIATION " + 
        "                         WHERE APPLY_PERIOD_MONTH = SUBSTR(CPD.CCC_PERIOD,5,6) " +
        "                         AND APPLY_PERIOD_YEAR = SUBSTR(CPD.CCC_PERIOD,1,4))";
    */
    
    /**@created: MITCHEL CAMPILLO
     * FUNCION QUE ME REGRESA UNA LISTA CON LOS REGISTROS PARA GENERAR UN ARCHIVO DE
     * DOMICILIACION
     * @param bank_id FILTRO QUE INDICA DE QUE BANCO QUIERO HACER ARCHIVO DE DOMICILIACION
     * @return
     * @throws SQLException
     */
    public static List getDomiciliacionGeneracion(long bank_id_r, long bank_id_s, long subi, long seci) throws SQLException {
        String sSQL = QUERY_GENERACION_PANTALLA_ALL;
        List lParams = new ArrayList();
        List lRet = new ArrayList();
        
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        
        if (subi > 0) {
            sSQL += " AND LOT.SUB_ID = ? ";
            lParams.add(new Long(subi));
        }
        
        if (seci > 0){
            sSQL +=  " AND LOT.SEC_ID = ? ";
            lParams.add(new Long(seci));
        }
        
        if(bank_id_s > 0){
            sSQL += " AND BANKD.BANK_ID_SERVICE = ? ";
            lParams.add(new Long(bank_id_s));
        }
        
        if(bank_id_r > 0){
            sSQL += " AND BANKD.BANK_ID = ? ";
            lParams.add(new Long(bank_id_r));
        }
        
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(DomiciliacionGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
        /**@created: JOEL GUAJARDO
     * QUERY PARA FORMAR LA PANTALLA DE REACTIVAR CUENTAS CON 4 FILTROS
     */
     private static String QUERY_REACTIVA_CTA =
    "SELECT DOM.ACC_ID,CL.CLN_NAME || ' ' || CL.CLN_LNAME_1 || ' ' || CL.CLN_LNAME_2 NOMBRE_CLIENTE,DOM.SUB_ID,DOM.SEC_ID,\n" + 
    "            (SELECT sub_name FROM SUBSYSTEM WHERE sub_id = DOM.sub_id)sub_name,\n" + 
    "            (SELECT sec_name FROM SECTORS WHERE sec_id = DOM.sec_id)sec_name,\n" + 
    "            DOM.APPLY_PERIOD_MONTH,DOM.APPLY_PERIOD_YEAR,  \n" + 
    "            DOM.WRITE_FILE_DATE,DOM.PAYMENT_DUE_DATE PAYMENT_DUE_DATE, DOM.BANK_RECEPTION_DATE,DOM.BANK_SENT_FLAG, \n" + 
    "            DOM.PAID_BY_BANK_FLAG,DOM.SENT_TO_BANK_DATE SENT_TO_BANK_DATE,DOM.BANK_RECEIVED_FLAG,DOM.PAID_BY_BANK_DATE,  \n" + 
    "            DOM.CLOUSURE_DATE,DOM.FILE_NAME,DOM.VALIDATED,DOM.TOTAL_AMOUNT,DOM.LIQUIDATION_DATE,DOM.BLOCK_CLOUSURE,\n" + 
    "            DOM.RETURNED_FLAG,DOM.RETURNED_DATE, DOM.RETURNED_MOTIVE,DOM.PAYMENT,DOM.CREATED_DATETIME,DOM.CREATED_USER,  \n" + 
    "            DOM.LAST_UPDATE_DATETIME,DOM.LAST_UPDATE_USER,DOM.BANK_ID,DOM.BANK_ID_SERVICE\n" + 
    "    FROM HIS_DOMICILIATION DOM\n" + 
    "    INNER JOIN CURRENT_PERIOD CP ON (DOM.SUB_ID=CP.SUB_ID and DOM.SEC_ID=CP.SEC_ID)\n" + 
    "    INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = DOM.ACC_ID)\n" + 
    "    LEFT JOIN CLIENTS CL ON (CL.CLN_ID = ACC.CLN_ID)\n" + 
    "    WHERE 1=1";
    
    public static List getDomiciliacionReactivarCtas(long bank_id_r, long bank_id_s, long subi, long seci) throws SQLException {
        String sSQL = QUERY_REACTIVA_CTA;
        List lParams = new ArrayList();
        List lRet = new ArrayList();
        
        if (subi > 0) {
            sSQL += " AND DOM.SUB_ID = ? ";
            lParams.add(new Long(subi));
        }
        
        if (seci > 0){
            sSQL +=  " AND DOM.SEC_ID = ? ";
            lParams.add(new Long(seci));
        }
        
        if(bank_id_s > 0){
            sSQL += " AND DOM.BANK_ID_SERVICE = ? ";
            lParams.add(new Long(bank_id_s));
        }
        
        if(bank_id_r > 0){
            sSQL += " AND DOM.BANK_ID = ? ";
            lParams.add(new Long(bank_id_r));
        }
        
        sSQL += "AND DOM.APPLY_PERIOD_MONTH = SUBSTR(CP.CCC_PERIOD,5,6)\n" + 
        "AND DOM.APPLY_PERIOD_YEAR = SUBSTR(CP.CCC_PERIOD,1,4)\n" + 
        "AND DOM.PAID_BY_BANK_FLAG <> 'V' OR DOM.PAID_BY_BANK_FLAG IS NULL";
        
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(DomiciliacionReactivarVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }    
    /**@created: SALVADOR MORENO
     * FUNCION QUE ME REGRESA UNA LISTA CON LOS REGISTROS PARA GENERAR UN ARCHIVO DE
     * DOMICILIACION
     * @param bank_id FILTRO QUE INDICA DE QUE BANCO QUIERO HACER ARCHIVO DE DOMICILIACION
     * @return
     * @throws SQLException
     */
   
    public static List getDomiciliacionGenTodoVO(long bank_id_r, long bank_id_s, long subi, long seci) throws SQLException {
    
        String sub="",sec="";
        
    
        if (subi > 0)
            sub =  " AND LOT.SUB_ID = " + subi + " ";
        if (seci > 0)
            sec =  " AND LOT.SEC_ID = " + seci + " ";
            
          
        
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        //HisInvoiceFoliosVO doTmp = (HisInvoiceFoliosVO)doFilter;
        lParams.add(Constants.ACTIV);
        if(bank_id_r != 0)
        lParams.add(new Long(bank_id_r));
        //lParams.add(Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR);
        //lParams.add(Constants.ACTIV);
        lParams.add(Constants.ACTIV);
        if(bank_id_r != 0)
        lParams.add(new Long(bank_id_r));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));

        String sSQL = "";
        
        if(bank_id_r != 0)
      /*      sSQL = QUERY_GENERACION_PANTALLA_TODO + " AND BANKD.BANK_ID_SERVICE = " + bank_id_s + sub + sec;      
        else*/
            sSQL = QUERY_GENERACION_PANTALLA_ALL + " AND BANKD.BANK_ID_SERVICE = " + bank_id_s + sub + sec;
        
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(DomiciliacionGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA FORMAR LA PANTALLA DE GENERACION DE ARCHIVO CON 8 FILTROS
     */
    private static String QUERY_GENERACION_PANTALLA_SUB = 
       "        SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR,CABA.BANK_DESCRIPTION,  \n" + 
       "        (SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name, \n" + 
       "        (SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name, \n" + 
       "        CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO,  \n" + 
       "        CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE,  \n" + 
       "        NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANKD.BAT_ID, BANKD.BD_REFERENCE_NUM,  \n" + 
       "        BANKD.BD_BANK_ACCOUNT, BANKD.BD_BANK_ACC_OWNER, BANKD.BD_CONSUMPTION_LIMIT TOPE, L.ANM_ID,  \n" + 
       "        NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES,  \n" + 
       "        NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC  \n" + 
       "            INNER JOIN BANK_DOMICILIATION BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.BD_STATUS= ?   \n" ;
       
       private static String QUERY_GENERACION_PANTALLA_SUB2 =  
              "        AND BANKD.BANK_ID = ? " ;
              
       private static String QUERY_GENERACION_PANTALLA_SUB3 = 
              ") INNER JOIN LOTS LOT ON  \n" + 
       "        (ACC.LOT_ID = LOT.LOT_ID AND LOT.SUB_ID = ?) INNER JOIN CURRENT_PERIOD CPD ON  \n" + 
       "        (LOT.SEC_ID = CPD.SEC_ID AND LOT.SUB_ID = CPD.SUB_ID) INNER JOIN CAT_COMMERCIAL_CALENDAR CCC ON  \n" + 
       "        (CCC.SUB_ID = LOT.SUB_ID AND CCC.SEC_ID = LOT.SEC_ID AND CCC.CCC_PERIOD = CPD.CCC_PERIOD)  \n" + 
       "         LEFT JOIN (SELECT M.ACC_ID,  \n" + 
       "        SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0))   \n" + 
       "        - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0)  \n" + 
       "        + NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0)  \n" + 
       "        + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0)  \n" + 
       "        + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0)  \n" + 
       "        + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES  \n" + 
       "        FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID)  \n" + 
       "        INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
       "        INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) INNER JOIN LOTS L ON  \n" + 
       "        (A.LOT_ID = L.LOT_ID AND L.SUB_ID = ? ) INNER JOIN CURRENT_PERIOD CP ON  \n" + 
       "        (L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN BANK_DOMICILIATION BANKD ON  \n" + 
       "        (BANKD.ACC_ID = A.ACC_ID AND BANKD.BD_STATUS = ?  " ;
       
       private static String QUERY_GENERACION_PANTALLA_SUB4 =  
             ") WHERE 1=1  \n" + 
       "        AND M.MOV_APPLY_PERIOD <= CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON  \n" + 
       "        (ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD)  \n" + 
       "        LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) \n" + 
       "        INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID)";


    /**@created: SALVADOR MORENO
     * FUNCION QUE PERMITE GENERAR UNA LISTA PARA FORMAR UN ARCHIVO DE DOMICIALIACION
     * @param bank_id ID DEL BANCO QUE DOMICILIA
     * @param subsistema SUSISTEMA DEL CUAL SE QUIERE GENERAR EL ARCHIVO
     * @return
     * @throws SQLException
     */
    public static List getDomiciliacionGenSubVO(String bank_id, 
                                                String subsistema) throws SQLException {
        List lParams = new ArrayList();
        String cad=QUERY_GENERACION_PANTALLA_SUB;
        lParams.add(new String(Constants.ACTIV));
        if(!bank_id.equals("-1"))
         {
          lParams.add(new Long (Long.parseLong(bank_id)));
          cad+=QUERY_GENERACION_PANTALLA_SUB2;
         }
        lParams.add(new Long (subsistema));
        //lParams.add(Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR);
        //lParams.add(Constants.ACTIV);
        lParams.add(new Long (subsistema));
        lParams.add(new String(Constants.ACTIV));
        cad+=QUERY_GENERACION_PANTALLA_SUB3;
        if(!bank_id.equals("-1"))
         {
             lParams.add(new Long (Long.parseLong(bank_id)));
            cad+=QUERY_GENERACION_PANTALLA_SUB2;
         }
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        cad+=QUERY_GENERACION_PANTALLA_SUB4;
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(cad, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(DomiciliacionGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA FORMAR LA PANTALLA DE GENERACION DE ARCHIVO CON 8 FILTROS
     */
    private static String QUERY_GENERACION_PANTALLA_SEC = 
        "SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR,CABA.BANK_DESCRIPTION, " + 
        "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name," + 
        "(SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name," + 
        "CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO, " + 
        "CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE, " + 
        "NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANKD.BAT_ID, BANKD.BD_REFERENCE_NUM, " + 
        "BANKD.BD_BANK_ACCOUNT, BANKD.BD_BANK_ACC_OWNER, BANKD.BD_CONSUMPTION_LIMIT TOPE, L.ANM_ID, " + 
        "NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES, " + 
        "NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC " + 
        "INNER JOIN BANK_DOMICILIATION BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.BD_STATUS= ?  " ;
        
    private static String QUERY_GENERACION_PANTALLA_SEC2 = 
        "AND BANKD.BANK_ID = ? " ;
        
       private static String QUERY_GENERACION_PANTALLA_SEC3 =   
        ") INNER JOIN LOTS LOT ON " + 
        "(ACC.LOT_ID = LOT.LOT_ID AND LOT.SEC_ID = ?) INNER JOIN CURRENT_PERIOD CPD ON " + 
        "(LOT.SEC_ID = CPD.SEC_ID AND LOT.SUB_ID = CPD.SUB_ID) INNER JOIN CAT_COMMERCIAL_CALENDAR CCC ON " + 
        "(CCC.SUB_ID = LOT.SUB_ID AND CCC.SEC_ID = LOT.SEC_ID AND CCC.CCC_PERIOD = CPD.CCC_PERIOD) " + 
        /*"INNER JOIN SUB_X_SEC SUBSEC ON (SUBSEC.SUB_ID = LOT.SUB_ID AND SUBSEC.SEC_ID = LOT.SEC_ID AND " + 
        "SUBSEC.SXS_BILL_STATUS = ? AND SUBSEC.SXS_STATUS = ? )" +*/
        "LEFT JOIN (SELECT M.ACC_ID, " + 
        "SUM((NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0))  " + 
        "- (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX3,0)))) SUBTOTAL, SUM(NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) " + 
        "+ NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) " + 
        "+ NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)))) TAXES " + 
        "FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) INNER JOIN LOTS L ON " + 
        "(A.LOT_ID = L.LOT_ID AND L.SEC_ID = ?) INNER JOIN CURRENT_PERIOD CP ON " + 
        "(L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN BANK_DOMICILIATION BANKD ON " + 
        "(BANKD.ACC_ID = A.ACC_ID AND BANKD.BD_STATUS = ? " ;
        
        
    private static String QUERY_GENERACION_PANTALLA_SEC4 = 
        " ) WHERE 1=1 " + 
        "AND M.MOV_APPLY_PERIOD <= CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON " + 
        "(ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD) " + 
        "LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) "+
        "INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID)";


    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA LISTA DE REGISTROS PARA GENERAR PANTALLA DE GENERACION DE ARCHIVO
     * @param bank_id ID DEL BANCO PARA EL CUAL VOY A GENERAR ARCHIVO PARA DOMICILIACION
     * @param sector SECTOR PARA EL CUAL QUIERO GENERAR ARCHIVO PARA DOMICILIAR
     * @return
     * @throws SQLException
     */
    public static List getDomiciliacionGenSecVO(String bank_id, 
                                                String sector) throws SQLException {
        List lParams = new ArrayList();
        String cad=QUERY_GENERACION_PANTALLA_SEC;
        lParams.add(new String(Constants.ACTIV));
        if(!bank_id.equals("-1"))
         {
          lParams.add(new Long (Long.parseLong(bank_id)));
          cad+=QUERY_GENERACION_PANTALLA_SEC2;
         }
        lParams.add(new Long (sector));
        //lParams.add(Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR);
        //lParams.add(Constants.ACTIV);
        lParams.add(new Long (sector));
        lParams.add(new String(Constants.ACTIV));
        cad+=QUERY_GENERACION_PANTALLA_SEC3;
        if(!bank_id.equals("-1"))
         {
          lParams.add(new Long (Long.parseLong(bank_id)));
          cad+=QUERY_GENERACION_PANTALLA_SEC2;
         }
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        cad+=QUERY_GENERACION_PANTALLA_SEC4;
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(cad, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(DomiciliacionGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO
     * Función que regresa una lista de renglones leidos de un archivo plano
     * @param pathRead El path donde se encuentra el archivo (sin el nombre de este)
     * @param fileName El nombre del archivo
     * @return Lista de renglones.
     * @throws IOException
     */
    public static List getRegistros(String pathRead, 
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

    /**@created: SALVADOR MORENO
     * Función que regresa una lista de renglones leidos de un archivo plano
     * @param pathRead El path donde se encuentra el archivo (sin el nombre de este)
     * @return Lista de renglones.
     * @throws IOException
     */
    public static List getRegistros(String pathRead) throws IOException {
        String sTmp;
        File archivoCargado = new File(pathRead);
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

    /**@CREATED: SALVADOR MORENO
     * FUNCION QUE SUGIERE UN NOMBRE PARA DETERMINADO ARCHIVO DEPENDIENDO DE SU
     * CONTENIDO
     * @param pathRead PATH DE DONDE ESTA EL ARCHIVO
     * @param pathReaded PATH A DONDE VA EL ARCHIVO
     * @param fileName NOMBRE ORIGINAL DEL ARCHIVO
     * @return
     * @throws IOException
     * @throws SQLException
     */
    public static String getNombreSugerido(String pathRead, String pathReaded, 
                                           String fileName) throws IOException, 
                                                                   SQLException {
        List ltmp = getRegistros(pathRead, fileName);
        Date dnow = new Date();

        String codigoOperacion = ((String)ltmp.get(0)).substring(9, 11);
        String codigoAfirme = ((String)ltmp.get(0)).substring(8, 27);
        
        String newName;
        if (fileName.toUpperCase().startsWith("MEXICO-LOCAL-ACH") || fileName.toUpperCase().startsWith("MÉXICO-LOCAL-ACH")) {
            newName = "MEXICO-LOCAL-ACH." + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow);
            try {
                int j = 0;
                int contador = 2;
                while (j < 4) { //itera mientras el nombre exista, sale por la excepcion
                    getRegistros(pathReaded, newName + ".txt");
                    newName = 
                            "MEXICO-LOCAL-ACH." + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow) + 
                            "_" + String.valueOf(contador);
                    contador++;
                }
            } catch (Exception e) {
                log.error(e);
            }
        } else if (codigoOperacion.equals("20")) {
            newName = 
                    "bc" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow); //propongo nombre normal
            try {
                int j = 0;
                int contador = 2;
                while (j < 
                       4) { //itera mientras el nombre exista, sale por la excepcion
                    getRegistros(pathReaded, newName + ".txt");
                    newName = 
                            "bc" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow) + 
                            "_" + String.valueOf(contador);
                    contador++;
                }
            } catch (Exception e) {
                log.error(e);
            }
        } else if (codigoOperacion.equals("30")) {
            newName = 
                    "rv" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow);
            try {
                int j = 0;
                int contador = 2;
                while (j < 
                       4) { //itera mientras el nombre exista, sale por la excepcion
                    getRegistros(pathReaded, newName + ".txt");
                    newName = 
                            "rv" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow) + 
                            "_" + String.valueOf(contador);
                    contador++;
                }
            } catch (Exception e) {
                log.error(e);
            }
        } else if (codigoOperacion.equals("31")) {
            if (((String)ltmp.get(1)).substring(0, 
                                                2).equals(TIPO_DE_REGISTRO_TOTAL)) {
                newName = 
                        "rl" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow);
                try {
                    int j = 0;
                    int contador = 2;
                    while (j < 
                           4) { //itera mientras el nombre exista, sale por la excepcion
                        getRegistros(pathReaded, newName + ".txt");
                        newName = 
                                "rl" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow) + 
                                "_" + String.valueOf(contador);
                        contador++;
                    }
                } catch (Exception e) {
                    log.error(e);
                }
            } else {
                /*
                HisDomiciliationDO doFilter = new HisDomiciliationDO();
                doFilter.setAccId(Long.parseLong(((String)ltmp.get(1)).substring(135,
                                                                                 142)));
                doFilter.setPaidByBankFlag(Constants.UNKNOW);
                List list =
                    HisDomiciliationDAO.select(doFilter, (HisDomiciliationDO)null,
                                               null);
                                               */
                //TODO iterar las cuentas para saber si
                String sSQL = VALIDA_DOMICILIACION;
                List lParams = new ArrayList();
                for (Iterator it = ltmp.iterator(); it.hasNext(); ) {
                    String sTmp = (String)it.next();
                    if (sTmp.substring(0, 2).equals(TIPO_DE_REGISTRO_ENCAB)) {
                        sSQL += "(";
                    }
                    if (sTmp.substring(0, 2).equals(TIPO_DE_REGISTRO_DET)) {
                        sSQL += "?, ";
                        lParams.add(sTmp.substring(142, 148));
                    }
                    if (sTmp.substring(0, 2).equals(TIPO_DE_REGISTRO_TOTAL)) {
                        sSQL = sSQL.substring(0, sSQL.length() - 2) + ")";
                    }
                }
                sSQL += " and  upper(PAID_BY_BANK_FLAG) != upper(?)";
                lParams.add(Constants.UNKNOW);
                List list = 
                    DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
                if (list.size() == 0 || list.isEmpty()) {
                    newName = 
                            "rl" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow);
                    try {
                        int j = 0;
                        int contador = 2;
                        while (j < 
                               4) { //itera mientras el nombre exista, sale por la excepcion
                            getRegistros(pathReaded, newName + ".txt");
                            newName = 
                                    "rl" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow) + 
                                    "_" + String.valueOf(contador);
                            contador++;
                        }
                    } catch (Exception e) {
                        log.error(e);
                    }
                } else {
                    newName = 
                            "rc" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow);
                    try {
                        int j = 0;
                        int contador = 2;
                        while (j < 
                               4) { //itera mientras el nombre exista, sale por la excepcion
                            getRegistros(pathReaded, newName + ".txt");
                            newName = 
                                    "rc" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow) + 
                                    "_" + String.valueOf(contador);
                            contador++;
                        }
                    } catch (Exception e) {
                        log.error(e);
                    }
                }

            }
        } else if (codigoAfirme.equals(",Fecha (DD/MM/AA),R")){
            newName = 
                    "afirme_deb_" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow);
            try {
                
                int contador = 2;
                while (true) { //itera mientras el nombre exista, sale por la excepcion
                    getRegistros(pathReaded, newName + ".txt");
                    newName = 
                            "afirme_deb_" + Constants.DOMICILIACION_FILENAME_DATE_FORMAT.format(dnow) + 
                            "_" + String.valueOf(contador);
                    contador++;
                }
            } catch (Exception e) {
                log.error(e);
            }
        } else
            newName = "Formato no conocido";

        return newName;
    }

    private static final String VALIDA_DOMICILIACION = 
        "SELECT A.ACC_ID,A.SUB_ID,A.SEC_ID,A.APPLY_PERIOD_MONTH,A.APPLY_PERIOD_YEAR, " + 
        "A.WRITE_FILE_DATE,A.PAYMENT_DUE_DATE, A.BANK_RECEPTION_DATE,A.BANK_SENT_FLAG, " + 
        "A.PAID_BY_BANK_FLAG,A.SENT_TO_BANK_DATE,A.BANK_RECEIVED_FLAG,A.PAID_BY_BANK_DATE, " + 
        "A.CLOUSURE_DATE,A.FILE_NAME,A.VALIDATED,A.TOTAL_AMOUNT,A.LIQUIDATION_DATE,A.BLOCK_CLOUSURE, " + 
        "A.RETURNED_FLAG,A.RETURNED_DATE, A.RETURNED_MOTIVE,A.PAYMENT,A.CREATED_DATETIME,A.CREATED_USER, " + 
        "A.LAST_UPDATE_DATETIME,A.LAST_UPDATE_USER " + 
        "  FROM HIS_DOMICILIATION A, " + 
        "       (SELECT ACC_ID, MAX(APPLY_PERIOD_YEAR||APPLY_PERIOD_MONTH) PERIODO " + 
        "          FROM HIS_DOMICILIATION " + "         GROUP BY ACC_ID) B " + 
        " WHERE B.ACC_ID=A.ACC_ID " + 
        "   AND B.PERIODO=A.APPLY_PERIOD_YEAR||A.APPLY_PERIOD_MONTH " + 
        "   AND A.ACC_ID IN ";

    /**@created: SALVADOR MORENO
     * FUNCION QUE ME REGRESA UNA LISTA CON 2 LISTAS, LA PRIMERA ES LA LISTA DE CUENTAS
     * VALIDAS, Y LA SEGUNDA ES UNA LISTA DE CUENTAS INVALIDAS
     * @param pathRead PATH PARA LEER EL ARCHIVO" +
     "
     * @param fileName NOMBRE DEL ARCHIVO
     * @param us USERSESSION
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
    public static List getCuentasValidas(String pathRead, String fileName, 
                                         UserSession us) throws IOException, 
                                                                SQLException, 
                                                                ParseException {
        ArrayList rList = new ArrayList();
        ArrayList regValidos = new ArrayList();
        ArrayList regInvalidos = new ArrayList();
        Date dNow = new Timestamp(System.currentTimeMillis());
        List registros = DomiciliacionMngr.getRegistros(pathRead, fileName);
        HashMap map;
        long consumption_limit = 0;
        for (Iterator i = getDomiciConsuptionLimit().iterator(); i.hasNext(); 
        ) {
            map = (HashMap)i.next();
            if (Constants.DOMICILIATION_CONSUMPTION_LIMIT.equals(map.get("NAME")))
                consumption_limit = Long.parseLong((String)map.get("VALUE"));
        }
        for (Iterator i = registros.iterator(); i.hasNext(); ) {
            String reg = (String)i.next();
            if (reg.startsWith(TIPO_DE_REGISTRO_DET)) { //es linea de datos
                AccountsDO doAccounts = new AccountsDO();
                doAccounts.setAccId(Long.parseLong(reg.substring(142, 148)));
                doAccounts.setAccStatus(Constants.ACTIV);
                List ltmp = 
                    AccountsDAO.select(doAccounts, (AccountsDO)null, null);
                BankDomiciliationDO domiDO = new BankDomiciliationDO();
                domiDO.setAccId(Long.parseLong(reg.substring(142, 148)));
                domiDO.setBankId(Constants.BANCOMER_BANKS_ID);
                domiDO.setBatId(Long.parseLong(reg.substring(73, 75)));
                domiDO.setBdAddedDate(Constants.DOMICILIACION_DATE_FORMAT.parse(reg.substring(28, 
                                                                                              36)));
                //domiDO.setBdBankAccount(Long.parseLong(reg.substring(85, 95)));
                domiDO.setBdBankAccount((reg.substring(85, 95)));
                domiDO.setBdBankAccOwner((reg.substring(95, 135)).trim());
                domiDO.setBdConsumptionLimit(consumption_limit);
                domiDO.setBdOrigin(Constants.BANK);
                domiDO.setBdReferenceNum(reg.substring(135, 149));
                domiDO.setBdRemovedDate(dNow);
                String status;
                if ((reg.substring(279, 283)).equals(Constants.ALTA))
                    status = Constants.ACTIV;
                else
                    status = Constants.INACTIV;
                domiDO.setBdStatus(status);
                domiDO.setCreatedDatetime(dNow);
                domiDO.setCreatedUser(us.getUserId());
                domiDO.setLastUpdateDatetime(dNow);
                domiDO.setLastUpdateUser(us.getUserId());
                if (ltmp.size() != 
                    0) { //La cuenta existe y esta en estado activo
                    regValidos.add(domiDO);
                } else //La cuenta no existe con estado activo
                {
                    regInvalidos.add(domiDO);
                } //Cierro else que indica que una cuenta no existe o esta inactiva
            } //cierra if. Dentro quedan solo registros de datos(No encabezado no Totalizador)
        } //cierro for del iterador de registros
        rList.add((Object)regValidos); //agrego lista de cuentas validas
        rList.add((Object)regInvalidos); //agrego lista de cuentas no invalidas
        return rList;
    }

    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE LISTAS. LA LISTA CONTIENE COMO PRIMER ELEMENTO
     * UNA LISTA DE CUENTAS COBRADAS, Y EL SEGUNDO ELEMENTO ES UNA LISTA DE CUENTAS
     * NO COBRADAS
     * @param pathRead
     * @param fileName
     * @param us
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
    public static List getCuentasUpdate(String pathRead, String fileName, 
                                        UserSession us) throws IOException, 
                                                               SQLException, 
                                                               ParseException {
        ArrayList rList = new ArrayList();
        ArrayList regCobrado = new ArrayList();
        ArrayList regNocobrado = new ArrayList();
        Date dNow = new Timestamp(System.currentTimeMillis());
        List registros = DomiciliacionMngr.getRegistros(pathRead, fileName);

        for (Iterator i = registros.iterator(); i.hasNext(); ) {
            String reg = (String)i.next();
            if (reg.startsWith(TIPO_DE_REGISTRO_DET)) { //es linea de datos
                HisDomiciliationDO hisDomiDO = new HisDomiciliationDO();
                hisDomiDO.setAccId(Long.parseLong(reg.substring(142, 148)));
                hisDomiDO.setLastUpdateDatetime(dNow);
                hisDomiDO.setLastUpdateUser(us.getUserId());
                hisDomiDO.setTotalAmount(Double.parseDouble(reg.substring(13, 
                                                                          28)) / 
                                         100);
                if (reg.substring(277, 
                                  279).equals(MOTIVO_DEVOLUCION_DET)) { //no hay devolucion
                    hisDomiDO.setPaidByBankFlag(Constants.VERDADERO);
                    hisDomiDO.setPaidByBankDate(dNow);
                    hisDomiDO.setLiquidationDate(Constants.DOMICILIACION_DATE_FORMAT.parse(reg.substring(28, 
                                                                                                         36)));
                    regCobrado.add(hisDomiDO);
                } else //Hay devolucion
                {
                    hisDomiDO.setReturnedFlag(Constants.VERDADERO);
                    hisDomiDO.setReturnedDate(dNow);
                    hisDomiDO.setReturnedMotive(reg.substring(277, 279));
                    hisDomiDO.setPaidByBankFlag(Constants.FALSO);
                    regNocobrado.add(hisDomiDO);
                }

            } //cierra if. Dentro quedan solo registros de datos(No encabezado no Totalizador)
        } //cierro for del iterador de registros
        rList.add((Object)regCobrado); //agrego lista de cuentas validas
        rList.add((Object)regNocobrado); //agrego lista de cuentas no invalidas
        return rList;
    }
    
    /**@created: 
     * FUNCION QUE REGRESA UNA LISTA DE LISTAS. LA LISTA CONTIENE COMO PRIMER ELEMENTO
     * UNA LISTA DE CUENTAS COBRADAS, Y EL SEGUNDO ELEMENTO ES UNA LISTA DE CUENTAS
     * NO COBRADAS POR PARTE DEL BANCO AFIRME
     * @param pathRead
     * @param fileName
     * @param us
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
    public static List getCuentasUpdateAfirme(String pathRead, String fileName, 
                                        UserSession us) throws IOException, 
                                                               SQLException, 
                                                               ParseException {
        ArrayList rList = new ArrayList();
        ArrayList regCobrado = new ArrayList();
        ArrayList regNocobrado = new ArrayList();
        Date dNow = new Timestamp(System.currentTimeMillis());
        List registros = DomiciliacionMngr.getRegistros(pathRead, fileName);
        int cont = 0;
        long accId = 0;
        double monto = 0;
        String fecha = "";       
                 
        for (Iterator i = registros.iterator(); i.hasNext(); ) {
            String reg = (String)i.next();
            if(cont !=0){ 
                String linea[] = reg.split(",");
                HisDomiciliationDO hisDomiDO = new HisDomiciliationDO();
                //CONSULTA PARA OBTENER LA CUENTA
                //accId = getAccountDebitCard(linea[2],Constants.ID_AFIRME_DOM);
                accId = Long.parseLong(linea[2]);
                hisDomiDO.setAccId(accId);
                hisDomiDO.setLastUpdateDatetime(dNow);
                hisDomiDO.setLastUpdateUser(us.getUserId());
                hisDomiDO.setBlockClousure(Constants.VERDADERO);
                hisDomiDO.setClousureDate(dNow);
                monto = Double.parseDouble(linea[4]);
                hisDomiDO.setTotalAmount(monto);
                String codigo = linea[7];
                if(codigo.equals(CODIGO_ACEPTACION_AFIRNE)) { // No hay devolucion el pago fue aplicado
                    hisDomiDO.setPaidByBankFlag(Constants.VERDADERO);
                    hisDomiDO.setPaidByBankDate(dNow);
                    fecha = linea[1];
                    hisDomiDO.setLiquidationDate(Constants.DATE_FORMAT.parse(fecha));
                    regCobrado.add(hisDomiDO);
                }
                else //Hay devolucion el pagono no fue aplicado
                {
                    hisDomiDO.setReturnedFlag(Constants.VERDADERO);
                    hisDomiDO.setReturnedDate(dNow);
                    //hisDomiDO.setReturnedMotive(reg.substring(277, 279));//Pendiente de guardar.
                    hisDomiDO.setPaidByBankFlag(Constants.FALSO);
                    regNocobrado.add(hisDomiDO);
                }
                
            }//cierra el if que valida cont!=0
             cont++;
        } //cierra for del iterador de registros
        rList.add((Object)regCobrado); //agrega lista de cuentas validas
        rList.add((Object)regNocobrado); //agrega lista de cuentas no invalidas
        return rList;
    }
    
    /**@created: Alejandro Juárez Alvarez
     * Funcion que añade a los registros a HIS_DOMICILIATION del banco HSBC 
     * 
     * @param us
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
   public static List aplyFileHSBC(String fileName, List registros, List lCobradoAccount,  List lNoCobradoAccount,  UserSession us, 
                                          Connection con) throws IOException, 
                                                                 SQLException, 
                                                                 ParseException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        //List registros = DomiciliacionMngr.getRegistros(pathRead, fileName);
        List rList = new ArrayList();
        ArrayList regCobrado = new ArrayList();
        ArrayList regNocobrado = new ArrayList();
        String fileNameReg = fileName; //((String)registros.get(0)).substring(16, 23) + ".txt";
        fileNameReg = fileNameReg.replaceFirst("MX","RE");
        long ok = 0;
        long fail = 0;
        String fLiquidacion = "";
        String sSentido = "";
        String sDevolucion = "";
        for (Iterator i = registros.iterator(); i.hasNext();) {
            String reg = (String)i.next();
            if (reg.startsWith(TIPO_DE_REGISTRO_ENCAB_HSBC)){  //es linea de header
                fLiquidacion=reg.substring(23,31);
                sSentido = reg.substring(14,15);
                fileName = "HSBC-D";
                sDevolucion = reg.substring(33,35);
            }
            else if (reg.startsWith(TIPO_REGISTRO_DET_HSBC) && ( sSentido.equals( "S" ) ) && ( sDevolucion.equals( "00" ) ) && ( reg.substring(148,150).equals( Constants.HSBC_TIPOCUENTA_CHEQUE )  || reg.substring(148,150).equals( Constants.HSBC_TIPOCUENTA_DEBITO ) || reg.substring(148,150).equals( Constants.HSBC_TIPOCUENTA_CLABE )  ) ) { //es linea de datos
                HisDomiciliationDO doFilter = new HisDomiciliationDO();
                HisDomiciliationDO doRow = new HisDomiciliationDO();
                doFilter.setAccId(Long.parseLong(reg.substring(324,330)));
                doFilter.setFileName(fileName+reg.substring(467,481));
                doRow.setAccId(Long.parseLong(reg.substring(324,330)));
                doRow.setLiquidationDate(Constants.DOMICILIACION_DATE_FORMAT.parse(fLiquidacion));
                doRow.setLastUpdateDatetime(dNow);
                doRow.setLastUpdateUser(us.getUserId());
                doRow.setBlockClousure(Constants.VERDADERO);
                doRow.setPaidByBankFlag(Constants.VERDADERO);
                doRow.setClousureDate(dNow);
                
                doRow.setTotalAmount(Double.parseDouble(reg.substring(28,42))/100);
                if (!reg.substring(400, 402).equals(MOTIVO_DETALLE_DET)) {
                
                    doRow.setPaidByBankFlag(Constants.FALSO);
                    doRow.setReturnedMotive(reg.substring(400, 402));
                    doRow.setReturnedFlag(Constants.VERDADERO);
                    doRow.setReturnedDate(dNow);
                    regNocobrado.add(doRow);
                    int noCobrado = HisDomiciliationDAO.update(doRow, doFilter, con);
                    fail+=noCobrado;
                }
                else{
                    doRow.setPaidByBankDate(dNow);
                    int cobrado = HisDomiciliationDAO.update(doRow, doFilter, con);
                    ok+=cobrado;
                    regCobrado.add(doRow);
                }                    
            
                
            }
        }
        rList.add((Object)regCobrado); //agrego lista de cuentas validas
        rList.add((Object)regNocobrado); //agrego lista de cuentas no invalidas
        lCobradoAccount.add(new Long(ok));
        lNoCobradoAccount.add(new Long(fail));
        return rList;
    } 
    

    /**@created: Miguel Aguilar
     * Funcion que añade a los registros de HIS_DOMICILIATION los motivos de Rechazo para las cuentas (en caso de que los
     * tengan).
     * 
     * @param us
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
    public static void putReasonRejection(List registros, UserSession us, 
                                          Connection con) throws IOException, 
                                                                 SQLException, 
                                                                 ParseException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        //List registros = DomiciliacionMngr.getRegistros(pathRead, fileName);
        String fileNameReg = 
            ((String)registros.get(0)).substring(16, 23) + ".txt";
        for (Iterator i = registros.iterator(); i.hasNext(); ) {
            String reg = (String)i.next();
            if (reg.startsWith(TIPO_DE_REGISTRO_DET)) { //es linea de datos
                HisDomiciliationDO doFilter = new HisDomiciliationDO();
                HisDomiciliationDO doRow = new HisDomiciliationDO();
                doFilter.setAccId(Long.parseLong(reg.substring(142, 148)));
                doFilter.setFileName(fileNameReg);
                doRow.setLastUpdateDatetime(dNow);
                doRow.setLastUpdateUser(us.getUserId());
                doRow.setBlockClousure(Constants.VERDADERO);
                doRow.setClousureDate(dNow);
                if (!reg.substring(277, 279).equals(MOTIVO_DEVOLUCION_DET)) {
                    doRow.setPaidByBankFlag(Constants.FALSO);
                    doRow.setReturnedMotive(reg.substring(277, 279));
                    doRow.setReturnedFlag(Constants.VERDADERO);
                    doRow.setReturnedDate(dNow);
                }
                HisDomiciliationDAO.update(doRow, doFilter, con);
            }
        }
    }
    
    private static final String GET_CAJA_EXTERNA_LEER_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'FILE_TO_READ_PATH'";

    /**
     * @return Regresa la ruta de la cual seran leidos los archivos de lecturas
     */
    public static String getPathUpExternaLeer() {
        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(GET_CAJA_EXTERNA_LEER_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el Path");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    public static String getSecAcc(String pathRead, 
                                   String fileName) throws IOException, 
                                                           SQLException, 
                                                           ParseException {
        List lParams = new ArrayList();
        List registros = DomiciliacionMngr.getRegistros(pathRead, fileName);
        for (Iterator i = registros.iterator(); i.hasNext(); ) {
            String reg = (String)i.next();
            if (reg.startsWith(TIPO_DE_REGISTRO_DET)) { //es linea de datos
                lParams.add(reg.substring(142, 148));
                break;
            }
        }
        if (lParams.size() > 0) {
            return String.valueOf(((Double)((HashMap)DataAccessObject.select(GETSECFORACC, 
                                                                             lParams, 
                                                                             null, 
                                                                             new ConnectorVO()).get(0)).get("SEC_ID")).longValue());
        }
        throw new SQLException("Error al obtener cuenta del archivo");
    }

    private static final String GETSECFORACC = 
        "SELECT L.SEC_ID " + "FROM ACCOUNTS A, LOTS L " + "WHERE 1=1 " + 
        "AND A.LOT_ID = L.LOT_ID " + "AND A.ACC_ID = ?";

    private static final String GET_DOM_CONSEC_DIA = 
        "SELECT TO_CHAR(LPAD(COUNT(DISTINCT WRITE_FILE_DATE)+1,5,'0')) CONSECUTIVO FROM HIS_DOMICILIATION " + 
        "WHERE TRUNC(WRITE_FILE_DATE) = TRUNC(SYSDATE)";

    public static String getDomConsecDia() throws SQLException {
        return (String)((HashMap)DataAccessObject.select(GET_DOM_CONSEC_DIA, 
                                                         null, 
                                                         new ConnectorVO()).get(0)).get("CONSECUTIVO");
    }
    
    
    /*QUERY PARA OBTENER LA RAZON SOCIAL DEL EMISOR */
    private static final String RAZON_SOCIAL_DEL_EMISOR_SQL = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
      
    /*FUNCION PARA OBTENER LA RAZON SOCIAL DEL EMISOR*/
    public static String getRazonSocialEmisor()throws SQLException{
        List lParam = new ArrayList();
        lParam.add(new String(Constants.NOMBRE_EMPRESA));
        return (String)((HashMap)DataAccessObject.select(RAZON_SOCIAL_DEL_EMISOR_SQL,lParam,null,new ConnectorVO()).get(0)).get("VALUE");  
    }
        
    /*QUERY PARA OBTENER EL RFC*/
    private static final String RFC_DEL_EMISOR_SQL = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
    
    /*FUNCION PARA OBTENER EL RFC DEL EMISOR*/
    public static String getRfcEmisor() throws SQLException{
        List lParam = new ArrayList();
        lParam.add(new String(Constants.RFC_OUT));
        return (String)((HashMap)DataAccessObject.select(RFC_DEL_EMISOR_SQL,lParam,null,new ConnectorVO()).get(0)).get("VALUE");
    }
    
    private static final String GET_ACC_DOM = 
        "SELECT ACC_ID FROM BANK_DOMICILIATION WHERE TO_NUMBER(BD_BANK_ACCOUNT) = TO_NUMBER(?) AND BANK_ID_SERVICE = ? ";

    /**
     * @return Regresa la cuenta del cliente buscando por el banco de servicio y la cuenta bancaria
     */
    public static long getAccountDebitCard(String bankAccount, long bankIdService) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(bankAccount);
        lParams.add(new Long(bankIdService));
        String QUERY = GET_ACC_DOM;
              
        try {
            lTmp = 
    DataAccessObject.select(QUERY, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el la cuenta");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return new Double(String.valueOf((hmRow).get("ACC_ID"))).longValue();
        } else
            return 0L;
    }
    
    private static final String GET_REFERENCIA_SERVICIO_AFIRME = 
        "SELECT REFERENCIA_SERVICIO_AFIRME FROM INVOICE_SYSTEM WHERE INSYS_ID = ? ";

    /**
     * @return Regresa el numero de referencia del servicio con emisor de afirme
     */
    public static long getNumeroReferenciaAfirme(long insysId) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(insysId));
        String QUERY = GET_REFERENCIA_SERVICIO_AFIRME;
        
        try {
            lTmp = 
    DataAccessObject.select(QUERY, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el numero de referencia del servicio " +
                      "con emisor - Afirme");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return new Double(String.valueOf((hmRow).get("REFERENCIA_SERVICIO_AFIRME"))).longValue();
        } else
            return 0L;
    }  
}