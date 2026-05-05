package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.BankDomiciliationDO;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DomiciliacionReactivarVO;
import com.tecmty.db.bean.HisTDCDO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.InvoiceSystemVO;
import com.tecmty.db.bean.TDCGenVO;
import com.tecmty.db.dao.AccountsDAO;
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


public class TDCMngr {
    private static Log log = LogFactory.getLog(TDCMngr.class);

    //CONSTANTES PARA ENCABEZADO DE ARCHIVO DE COBRANZA BANCOMER
    private static final String TIPO_DE_REGISTRO_ENCAB = "H";
    private static final String VERSION_LAYOUT = "WEBFT2.00";
    private static final String TIPO_ARCHIVO = "ENT";
    private static final String NUM_AFILIACION = "5145461";
    //private static final String NOMBRE_COMERCIO = "GAS NATURAL DEL NOROESTE";
    private static final String NOMBRE_BANCO = "BANCOMER";
    private static final String FIN_REGISTRO = ".";
    
    // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO DE COBRANZA BANCOMER
    private static final String TIPO_REGISTRO_DET = "D";
    private static final String TIPO_TRANS_DET = "5";
    private static final String TIPO_MONEDA = "484";
    private static final String CODIGO_RESULTADO_DET = "00";
    private static final String TIPO_AUTORIZACION_DET = "0";

    //CONSTANTES PARA TOTALIZADOR DE ARCHIVO DE COBRANZA BANCOMER
    private static final String TIPO_DE_REGISTRO_TOTAL = "T";
    private static final String TIPO_AUTORIZACION_APROB_DET = "1";
    
    //CONSTANTES PARA ENCABEZADO DE ARCHIVO DE COBRANZA HSBC
    private static final String TIPO_DE_REGISTRO_ENCAB_HSBC = "01";
    
    // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO DE COBRANZA HSBC
    private static final String TIPO_REGISTRO_DET_HSBC = "02";
    private static final String MOTIVO_DETALLE_DET= "00";
    
    // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO DE COBRANZA HSBC
    private static final String TIPO_REGISTRO_SUM_HSBC = "09";
    
    

    //CONSTANTES PARA INDICAR EL ANCHO DE CADA CAMPO
    private static final int TIPO_REGISTRO_L = 1;
    private static final int VERSION_LAYOUT_L = 9;
    private static final int TIPO_ARCHIVO_L = 3;
    private static final int NUM_AFILIACION_L = 7;
    private static final int NOMBRE_COMERCIO_L = 10;
    private static final int NOMBRE_BANCO_L = 8;
    private static final int FILLER_L = 18;
    private static final int FIN_REGISTRO_L = 1;
    
    private static final int TIPO_REGISTRO_DET_L = 1;
    private static final int TIPO_REGISTRO_TOT_L = 1;
    private static final int TIPO_TRANS_DET_L = 1;
    private static final int CUENTA_BANCARIA_L = 16;
    private static final int IMPORTE_DET_L = 12;
    private static final int TIPO_MONEDA_L = 3;
    private static final int ACC_REF_DET_L = 6;
    private static final String ORG_GNN_DET = "GNM";
    private static final int ORG_GNN_DET_L = 3;
    private static final int FILE_NAME_DET_L = 10;
    private static final int CODIGO_RESULTADO_DET_L = 2;
    private static final int TIPO_AUTORIZACION_DET_L = 1;
    private static final int NUM_AUTORIZACION_DET_L = 6;
    private static final int FILLER_DET_L = 3;
    private static final int NUM_DETS_TOT_L = 6;
    private static final int IMPORTE_TOTAL_L = 15;
    private static final int NUM_TRANS_L = 6;
    private static final int MONTO_TRANS_APROBADAS_L = 15;
    private static final int MONTO_TRANS_RECHAZADAS_L = 15;
    //CONSTANTES PARA INDICAR EL ANCHO DE CADA CAMPO
    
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
    private static final int MODALIDAD_L = 1;
    private static final int MOTIVO_RECH_ENC_L = 2;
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
    private static final String CODIGO_DIVISA_DETALLE = "01";
    private static final String MODALIDAD_ENCABEZADO = "2";
    private static final String MOTIVO_RECH_ENC = "00";
    private static final String TIPO_DE_OPERACION_DETALLE = "51";
    private static final String TIPO_DE_CUENTA_ORIG = "05";
    private static final String RFC_CURP = "XAXX010101000";
    private static final String TIPO_DE_CUENTA_R = "05";
    private static final String HSBC_REFRENCIA_LEY = "TRANSFERENCIA DE FONDOS";
    private static final String HSBC_MOT_DEV = "00";
    private static final String HSBC_TIPO_CUENTA = "01";
   
    
    
    private static final char BLANK = ' ';
    private static final char CERO = '0';
    
    private static final int FECHA_PRESENT_ENCAB_L = 8;
    private static final String TIPO_DE_REGISTRO_DET = "02";
    private static final String MOTIVO_DEVOLUCION_DET = "00";
    
    //CONSTANTES UTILIZADAS EN EL ARCHIVO DE RECEPCION PARA NOTA DE CREDITO
    private static final String TIPO_DE_REGISTRO_DET_REC = "D";
    //private static final String CODIGO_RESULTADO_DET = "00";
    
     //CONSTANTES AFIRME PARA INDICAR EL ANCHO DE CADA CAMPO
    private static final int FECHA_DE_CORTE_L = 8;
    private static final int HORA_DE_CORTE_L = 6;
    private static final int NUMERO_TRANSACCIONES_L = 6;
    private static final int MONTO_TOTAL_L = 16;
    private static final int HORA_INICIO_PROCESO_L = 6;
    private static final int FILLER = 51;
    private static final int NUMERO_AFILIACION_L = 7;
    private static final int CLAVE_BANCO_L = 2;
    private static final int REFERENCIA_CLIENTE_L = 23;
    private static final int NUMERO_TARJETA_L = 19;
    private static final int MONTO_L = 14;
    private static final int TIPO_MOVIMIENTO_L = 2;
    private static final int CLAVE_AUTORIZACION_L = 6;
    private static final int CODIGO_RECHAZO_L = 2;
    private static final int CLAVE_AUTORIZADOR_L = 4;
    private static final int FECHA_CARGO_L = 8;
    private static final int HORA_CARGO_L = 6;
    private static final int CONTRATO_L = 20;
    private static final String TIPO_MOVIMIENTO_VALUE = "00"; 
    private static long CLAVE_AFIRME_PROSA = 58;
    private static String CLAVE_AUTORIZACIÓN_AFIRME = "000000";
    /**
     * @created: SALVADOR MORENO
     * FUNCION QUE GENERA EL ARCHIVO DE COBRANZA QUE SE ENVIA AL BANCO
     * @param ruta VARIABLE QUE SIRVE PARA CONCATENAR AL NOMBRE DEL ARCHIVO
     * @param nombreArchivo NOMBRE DEL ARCHIVO SIN LA EXTENSION TXT
     * @param DomiList LISTA DE CUENTAS DOMICILIADAS
     * @param request
     * @throws com.tecmty.SCAException
     */
    public static void generaArchivoCobranza(String ruta, String nombreArchivo, 
                                             ArrayList DomiList, Date dNow, 
                                             HttpServletRequest request) throws SCAException, 
                                                                                IOException, 
                                                                                SQLException {
        BufferedWriter out = null;
        try {
            long secuencia = 0;
            long importeTotal = 0;
            File file = new File(ruta + nombreArchivo);
            out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "windows-1252"));
            String saltoLinea = "\r\n";
            StringBuffer sbArchivo = new StringBuffer("");
            StringBuffer sbEncabezado = new StringBuffer("");
            //---GENERAMOS LINEA DE ENCABEZADO---
            sbEncabezado.append(StringUtil.lPad(TIPO_DE_REGISTRO_ENCAB, TIPO_REGISTRO_L, CERO));
            sbEncabezado.append(StringUtil.lPad(VERSION_LAYOUT, VERSION_LAYOUT_L, CERO));
            sbEncabezado.append(StringUtil.lPad(TIPO_ARCHIVO, TIPO_ARCHIVO_L, CERO));
            sbEncabezado.append(StringUtil.lPad(NUM_AFILIACION, NUM_AFILIACION_L, CERO));
            sbEncabezado.append(StringUtil.lPad(getRazonSocialEmisor(), NOMBRE_COMERCIO_L, BLANK));
            sbEncabezado.append(StringUtil.lPad(NOMBRE_BANCO, NOMBRE_BANCO_L, CERO));
            sbEncabezado.append(StringUtil.rPad(Constants.TDC_DATE_FORMAT.format(dNow), FECHA_PRESENT_ENCAB_L, BLANK));                                    
            sbEncabezado.append(StringUtil.rPad("", FILLER_L, BLANK));
            sbEncabezado.append(StringUtil.rPad(FIN_REGISTRO, FIN_REGISTRO_L, BLANK));
            TDCGenVO tdcTmp = (TDCGenVO)DomiList.get(0);
            sbArchivo.append(sbEncabezado);

            log.debug("TERMINAMOS DE ESCRIBIR ENCABEZADO");
            //--------------TERMINA LINEA DE ENCABEZADO---------------------------------------

            //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA A COBRAR---
            for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                tdcTmp = (TDCGenVO)i.next();
                StringBuffer sbTmp = new StringBuffer("");
                secuencia++; //aumentamos en 1 el valor de la secuencia
                String sFileName = nombreArchivo.substring(2,8) + nombreArchivo.substring(nombreArchivo.length()-3,nombreArchivo.length());
                importeTotal = importeTotal + Math.round(tdcTmp.getImporte() * 100);
                sbTmp.append(saltoLinea + StringUtil.lPad(TIPO_REGISTRO_DET, TIPO_REGISTRO_DET_L, CERO));
                sbTmp.append(StringUtil.lPad(TIPO_TRANS_DET, TIPO_TRANS_DET_L, CERO));
                sbTmp.append(StringUtil.rPad(tdcTmp.getCcBankAccount() , CUENTA_BANCARIA_L, BLANK));
                sbTmp.append(StringUtil.lPad(String.valueOf(Math.round(tdcTmp.getImporte() * 100)), IMPORTE_DET_L, CERO));
                sbTmp.append(StringUtil.lPad(TIPO_MONEDA, TIPO_MONEDA_L, CERO));
                sbTmp.append(StringUtil.lPad(Long.toString(tdcTmp.getCuenta()), ACC_REF_DET_L, CERO));
                sbTmp.append(StringUtil.lPad(ORG_GNN_DET, ORG_GNN_DET_L, CERO));
                sbTmp.append(StringUtil.rPad(sFileName, FILE_NAME_DET_L, CERO));
                //sbTmp.append(StringUtil.lPad(nombreArchivo, REFERENCIA_DET_L, CERO));
                sbTmp.append(StringUtil.lPad(CODIGO_RESULTADO_DET, CODIGO_RESULTADO_DET_L, CERO));
                sbTmp.append(StringUtil.lPad(TIPO_AUTORIZACION_DET, TIPO_AUTORIZACION_DET_L, CERO));
                sbTmp.append(StringUtil.lPad("", NUM_AUTORIZACION_DET_L, BLANK));
                sbTmp.append(StringUtil.rPad("", FILLER_DET_L, BLANK));
                sbTmp.append(StringUtil.rPad(FIN_REGISTRO, FIN_REGISTRO_L, BLANK));
                
                sbArchivo.append(sbTmp);
                //out.println(sbTmp.toString());
            }
            log.debug("TERMINAMOS DE ESCRIBIR CICLO DE DETALLE");
            // --TERMINA CICLO DE DETALLE--

            //--GENERAMOS LINEA DE TOTALIZADOR--
            StringBuffer sbTotalizador = new StringBuffer("");
            sbTotalizador.append(saltoLinea + StringUtil.lPad(TIPO_DE_REGISTRO_TOTAL, TIPO_REGISTRO_TOT_L, CERO));
            sbTotalizador.append(StringUtil.lPad(String.valueOf(secuencia), NUM_DETS_TOT_L, CERO));
            sbTotalizador.append(StringUtil.lPad(String.valueOf(importeTotal), IMPORTE_TOTAL_L, CERO));
            sbTotalizador.append(StringUtil.lPad("", NUM_TRANS_L, CERO));
            sbTotalizador.append(StringUtil.lPad("", MONTO_TRANS_APROBADAS_L, CERO));
            sbTotalizador.append(StringUtil.lPad("", NUM_TRANS_L, CERO));
            sbTotalizador.append(StringUtil.lPad("", MONTO_TRANS_RECHAZADAS_L , CERO));
            sbTotalizador.append(StringUtil.rPad(FIN_REGISTRO, FIN_REGISTRO_L, CERO));
            
            sbArchivo.append(sbTotalizador);
            //out.println(sbTotalizador.toString());
            out.write(sbArchivo.toString());
            //--TERMINAMOS DE GENERAR TOTALIZADOR--
            request.setAttribute("totalcuentas", String.valueOf(secuencia));
            request.setAttribute("totalimporte", Constants.CURRENCY_FORMAT.format(Double.parseDouble(Long.toString(importeTotal))/100));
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
     * @param TdcList LISTA DE CUENTAS PAGADAS POR EL BANCO
     * @throws com.tecmty.SCAException
     */
    public static void generaArchivoCajaExterna(String ruta, 
                                                String nombreArchivo, 
                                                List TdcList) throws SCAException {
        double totalimporte = 0;
        //Date dNow = new Timestamp(System.currentTimeMillis());
        PrintWriter out = null;
        try {
            File file = new File(ruta + nombreArchivo + ".txt");
            out = new PrintWriter(new BufferedWriter(new FileWriter(file)));
            HisTDCDO hisTdcDO;
            //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA COBRADA---
            for (Iterator i = TdcList.iterator(); i.hasNext(); ) {
                hisTdcDO = (HisTDCDO)i.next();
                //StringBuffer barcode = new StringBuffer("995");
                //barcode.append(StringUtil.lPad(String.valueOf(hisDomiDO.getAccId()),8, CERO));
                //barcode.append(StringUtil.lPad(String.valueOf(Math.round(hisDomiDO.getTotalAmount() * 100)), 10, CERO));
                //String codigobarras = generaBarCode(barcode.toString());
                StringBuffer sbTmp = new StringBuffer("");
                sbTmp.append(StringUtil.lPad("", 29, BLANK));
                sbTmp.append(Constants.DOMICILIACION_DATE_FORMAT.format(hisTdcDO.getLiquidationDate()));
                sbTmp.append(StringUtil.lPad("", 7, BLANK));
                sbTmp.append(StringUtil.lPad(String.valueOf(hisTdcDO.getAccId()), 
                                             6, CERO));
                sbTmp.append(StringUtil.lPad("", 46, BLANK));
                sbTmp.append(StringUtil.lPad(String.valueOf(hisTdcDO.getTotalAmount()), 
                                             16, CERO));
                totalimporte = totalimporte + hisTdcDO.getTotalAmount();
                out.println(sbTmp.toString());
            }
            StringBuffer lastline = new StringBuffer("");
            lastline.append(StringUtil.lPad("", 44, BLANK));
            lastline.append(StringUtil.lPad(String.valueOf(TdcList.size()), 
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
    
    /**
     * @created: EDUARDO DIAZ
     * FUNCION QUE GENERA EL ARCHIVO DE COBRANZA QUE SE ENVIA AL BANCO AFIRME
     * @param ruta VARIABLE QUE SIRVE PARA CONCATENAR AL NOMBRE DEL ARCHIVO
     * @param nombreArchivo NOMBRE DEL ARCHIVO SIN LA EXTENSION TXT
     * @param DomiList LISTA DE CUENTAS DOMICILIADAS
     * @param request
     * @throws com.tecmty.SCAException
     */
    public static void generaArchivoCobranzaAfirme(String ruta, String nombreArchivo, 
                                             ArrayList DomiList, Date dNow, 
                                             HttpServletRequest request) throws SCAException, 
                                                                                IOException, 
                                                                                SQLException {
        BufferedWriter out = null;
        try {
            long secuencia = 0;
            File file = new File(ruta + nombreArchivo);
            out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "windows-1252"));
            String saltoLinea = "\r\n";
            StringBuffer sbArchivo = new StringBuffer("");
            StringBuffer sbEncabezado = new StringBuffer("");
            Date dnow = new Date();
            TDCGenVO tdcTotal = (TDCGenVO)DomiList.get(0);
            String fecha_corte = Constants.TDC_DATE_FORMAT_AFIRME.format(dnow);   //Fecha de corte
            String hora_corte = Constants.HOUR_FORMAT_AFIRME.format(dnow); //hora de corte
            //String fecha_corte = Constants.TDC_DATE_FORMAT_AFIRME.format(tdcTotal.getFechaLimite());   //Fecha de corte
            //String hora_corte = Constants.HOUR_FORMAT_AFIRME.format(tdcTotal.getFechaLimite()); //hora de corte

            
             long montoTotal = 0;
             long numTransacciones = 0;
             long numAfiliacion = getNumeroAfiliacionAfirme(1);
             //SE CALCULA EL MONTO TOTAL Y EL NUMERO DE TRANSACCIONES
             for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                 tdcTotal = (TDCGenVO)i.next();
                 montoTotal = montoTotal + Math.round(tdcTotal.getImporte() * 100);
                 numTransacciones++;
             }
             log.info("montoTotal= " + montoTotal);
             //---SE GENERA LA LINEA DEL ENCABEZADO---
             sbEncabezado.append(StringUtil.rPad(fecha_corte, FECHA_DE_CORTE_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(hora_corte, HORA_DE_CORTE_L, CERO)); 
             sbEncabezado.append(StringUtil.lPad(String.valueOf(numTransacciones), NUMERO_TRANSACCIONES_L, BLANK)); // SE RELLENA CON ESPACIOS EN BLANCO 
             sbEncabezado.append(StringUtil.lPad(String.valueOf(Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format
                                                (Double.parseDouble(Long.toString(montoTotal))/100)).replace
                                                (',','.'), MONTO_TOTAL_L, BLANK));//SE RELLENA CON ESPACIOS EN BLANCO          
             sbEncabezado.append(StringUtil.rPad("", FILLER, BLANK));
             sbEncabezado.append(saltoLinea);
             TDCGenVO tdcTmp = (TDCGenVO)DomiList.get(0);
             log.info("--referencia= " + tdcTmp.getNumReferencia());
             sbArchivo.append(sbEncabezado);

          
            log.debug("TERMINAMOS DE ESCRIBIR ENCABEZADO");
            //--------------TERMINA LINEA DE ENCABEZADO---------------------------------------

            //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA A COBRAR---
            for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                tdcTmp = (TDCGenVO)i.next();
                StringBuffer sbTmp = new StringBuffer("");
                secuencia++; //se aumenta el valor de la secuencia en 1    
                 
                sbTmp.append(StringUtil.lPad(String.valueOf(numAfiliacion), NUMERO_AFILIACION_L, CERO)); //FIXME PENDIENTE DE INSERTAR VALOR CORRECTO EN INVOICE_SYSTEM
                //long claveBanco = getClaveBancoAfirme(tdcTmp.getBankId());
                sbTmp.append(StringUtil.lPad(String.valueOf(CLAVE_AFIRME_PROSA), CLAVE_BANCO_L, CERO)); //FIXME PENDIENTE 
                log.info("Clave del Banco: " + tdcTmp.getBankId());
                sbTmp.append(StringUtil.rPad(String.valueOf(tdcTmp.getCuenta()), REFERENCIA_CLIENTE_L, BLANK));
                log.info("Cuenta: " + tdcTmp.getCuenta());
                //sbTmp.append(StringUtil.rPad(tdcTmp.getCcReferenceNum().trim(), REFERENCIA_CLIENTE_L, BLANK));
                sbTmp.append(StringUtil.rPad(tdcTmp.getCcBankAccount(),NUMERO_TARJETA_L, BLANK)); 
                sbTmp.append(StringUtil.lPad(String.valueOf(Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(tdcTmp.getImporte())).replace(',','.'), MONTO_L, CERO)); 
                sbTmp.append(StringUtil.rPad(TIPO_MOVIMIENTO_VALUE, TIPO_MOVIMIENTO_L, CERO));
                sbTmp.append(StringUtil.rPad(tdcTmp.getNumReferencia(), CONTRATO_L, BLANK)); //ES LA REFERENCIA DEL CLIENTE DEL QUE SE GENERA EN ACLARACIONES
                //sbTmp.append(StringUtil.rPad(tdcTmp.getCcReferenceNum().trim(), CONTRATO_L, BLANK)); //CAMPO OPCIONAL POR TAL MOTIVO SE OMITE
                sbTmp.append(saltoLinea);     
                
                
                sbArchivo.append(sbTmp);
            }
            log.debug("TERMINAMOS DE ESCRIBIR CICLO DE DETALLE");
            out.write(sbArchivo.toString());
            request.setAttribute("totalcuentas", String.valueOf(secuencia));
            request.setAttribute("totalimporte", Constants.CURRENCY_FORMAT.format(Double.parseDouble(Long.toString(montoTotal))/100));
        } catch (IOException e) {
            throw new SCAException(e);
        } finally {
            out.close();
        }
    }
    
    /**
     * @created: ALEJANDRO JUAREZ
     * FUNCION QUE GENERA EL ARCHIVO DE COBRANZA QUE SE ENVIA AL BANCO HSBC
     * @param ruta VARIABLE QUE SIRVE PARA CONCATENAR AL NOMBRE DEL ARCHIVO
     * @param nombreArchivo NOMBRE DEL ARCHIVO SIN LA EXTENSION TXT
     * @param DomiList LISTA DE CUENTAS DOMICILIADAS
     * @param request
     * @throws com.tecmty.SCAException
     */
    public static void generaArchivoCobranzaHSBC(String ruta, String nombreArchivo, String sConsecutivo, 
                                             ArrayList DomiList, Date dNow, 
                                             HttpServletRequest request) throws SCAException, 
                                                                                IOException, 
                                                                                SQLException {
        BufferedWriter out = null;
        try {
        
            long secuencia = 1;
            File file = new File(ruta + nombreArchivo);
            out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "windows-1252"));
            String saltoLinea = "\r\n";
            StringBuffer sbArchivo = new StringBuffer("");
            StringBuffer sbEncabezado = new StringBuffer("");
            TDCGenVO tdcTotal = (TDCGenVO)DomiList.get(0);
            
            String dia_genera_info = Constants.HSBC_DATE_DAY.format(dNow);
            String fecha_presentacion = Constants.HSBC_DATE_FORMAT.format(dNow);
            String fecha_actual = Constants.HSBC_DATE_FORMAT.format(dNow);
            String sNameFileRef = " "+Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow)+"."+dia_genera_info+StringUtil.lPad(sConsecutivo, HSBC_NUMERO_CONSECUTIVO_L, CERO);
            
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
                 tdcTotal = (TDCGenVO)i.next();
                 montoTotal = montoTotal + Math.round(tdcTotal.getImporte() * 100);
                 numTransacciones++;
             }
             log.info("montoTotal= " + montoTotal);
             
             //---SE GENERA LA LINEA DEL ENCABEZADO---
             sbEncabezado.append(StringUtil.rPad(HSBC_TIPOREG_ENCABEZADO, HSBC_TIPOREG_L, CERO)); 
             sbEncabezado.append(StringUtil.lPad(String.valueOf(secuencia), HSBC_SECUENCIA_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(HSBC_CODIGO_OPERACION_ENCABEZADO, HSBC_CODIGO_OP_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(HSBC_BANCO_PARTICIPANTE_ENCABEZADO, HSBC_BANCO_PARTICIPANTE_L, CERO)); //HSBC 21
             sbEncabezado.append(StringUtil.rPad(HSBC_SENTIDO_ENCABEZADO, HSBC_SENTIDO_L, CERO));//SENTIDO ENTRADA=e O SALIDA=S
             sbEncabezado.append(StringUtil.rPad(HSBC_SERVICIO_ENCABEZADO, HSBC_SERVICIO_L, CERO));//DOMICIALIACION
             sbEncabezado.append( dia_genera_info + StringUtil.lPad(sConsecutivo, HSBC_NUMERO_CONSECUTIVO_L, CERO));//FIXME DIA GENERAL LOTE HSBC_DATE_FORMAT
             sbEncabezado.append(StringUtil.rPad(fecha_actual, HSBC_FECHA_PRES_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(CODIGO_DIVISA_ENCABEZADO, CODIGO_DIVISA_L, CERO)); 
             sbEncabezado.append(StringUtil.rPad(MOTIVO_RECH_ENC, MOTIVO_RECH_ENC_L, CERO));
             sbEncabezado.append(StringUtil.rPad(MODALIDAD_ENCABEZADO, MODALIDAD_L, CERO));
             sbEncabezado.append(StringUtil.rPad("", USO_FUTURO_CCE_L, BLANK));
             sbEncabezado.append(StringUtil.rPad("", USO_FUTURO_BANCO_L, BLANK)); 
            
             
             sbEncabezado.append(saltoLinea);
             TDCGenVO tdcTmp = (TDCGenVO)DomiList.get(0);
             log.info("--referencia= " + tdcTmp.getNumReferencia());
             sbArchivo.append(sbEncabezado);

          
            log.debug("TERMINAMOS DE ESCRIBIR ENCABEZADO");
            //--------------TERMINA LINEA DE ENCABEZADO---------------------------------------

            //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DOMICILIADA A COBRAR---
                for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                    tdcTmp = (TDCGenVO)i.next();
                    StringBuffer sbTmp = new StringBuffer("");
                    secuencia++; //se aumenta el valor de la secuencia en 1    
                    
                    montoParcial = Math.round(tdcTmp.getImporte()*100);
                    long montoP = (long)montoParcial;
                 
                    sbTmp.append(StringUtil.rPad(HSBC_TIPOREG_DETALLE, HSBC_TIPOREG_L, CERO));
                    sbTmp.append(StringUtil.lPad(String.valueOf(secuencia), HSBC_SECUENCIA_L, CERO)); 
                    sbTmp.append(StringUtil.rPad(HSBC_CODIGO_OPERACION_DETALLE, HSBC_CODIGO_OP_L, CERO));
                    sbTmp.append(StringUtil.rPad(CODIGO_DIVISA_DETALLE, CODIGO_DIVISA_L, CERO));
                    sbTmp.append(StringUtil.rPad(fecha_presentacion, HSBC_FECHA_PRES_L, CERO)); 
                    sbTmp.append(StringUtil.rPad(HSBC_BANCO_PARTICIPANTE_ENCABEZADO, HSBC_BANCO_PARTICIPANTE_L, CERO));
                    sbTmp.append(StringUtil.lPad(String.valueOf(tdcTmp.getBankId()), HSBC_BANCO_PARTICIPANTE_L, CERO));
                    sbTmp.append(StringUtil.lPad(String.valueOf(montoP), IMPORTE_OP_L, CERO)); 
                    sbTmp.append(StringUtil.rPad("", USO_FUTURO_CCE_L_D, BLANK));// Integer.valueOf(D.intValue()
                    sbTmp.append(StringUtil.rPad(TIPO_DE_OPERACION_DETALLE, TIPO_DE_OPERACION_L, CERO)); 
                    sbTmp.append(StringUtil.rPad(fecha_actual, HSBC_FECHA_PRES_L, CERO)); 
                    sbTmp.append(StringUtil.rPad(HSBC_TIPO_CUENTA, TIPO_DE_CUENTA_L, CERO)); 
                    sbTmp.append(StringUtil.lPad(String.valueOf(invoiceSys.getAccountServiceHsbc()), CUENTA_L, CERO));
                    sbTmp.append(StringUtil.rPad(invoiceSys.getNombreEmpresa(), CUENTANAME_L, BLANK));
                    sbTmp.append(StringUtil.rPad(invoiceSys.getRfcCompany(), RFC_CURP_L , BLANK));
                    sbTmp.append(StringUtil.rPad(TIPO_DE_CUENTA_R, TIPO_DE_CUENTA_L, CERO)); 
                    sbTmp.append(StringUtil.lPad(tdcTmp.getCcBankAccount(), CUENTA_L, CERO)); 
                    sbTmp.append(StringUtil.rPad(tdcTmp.getCcBankAccOwner(), CUENTANAME_L, BLANK));
                    sbTmp.append(StringUtil.rPad("", RFC_CURP_L , BLANK));
                    sbTmp.append(StringUtil.rPad(tdcTmp.getNumReferencia(), HSBC_REFERENCIA_L , BLANK)); //
                    sbTmp.append(StringUtil.rPad(tdcTmp.getNombreCliente(), HSBC_REFERENCIA_L, BLANK));
                    sbTmp.append(StringUtil.lPad("0", IVA_L, CERO));
                    sbTmp.append(StringUtil.lPad(String.valueOf(tdcTmp.getCuenta()), HSBC_REFERENCIA_O , CERO));
                    sbTmp.append(StringUtil.rPad(Constants.HSBC_LEYENDA_ORIGINADOR, HSBC_REFRENCIA_LEY_L , BLANK));
                    sbTmp.append(StringUtil.rPad("", HSBC_CLAVE_RASTREO_L, BLANK));
                    sbTmp.append(StringUtil.rPad(HSBC_MOT_DEV, HSBC_MOT_DEV_L, CERO));
                    sbTmp.append(StringUtil.rPad(fecha_actual, HSBC_FECHA_PRES_L, CERO)); //fecha limite
                    sbTmp.append(StringUtil.rPad("", USO_FUTURO_ZONA_BANCO_L, BLANK));
                    sbTmp.append(StringUtil.rPad(tdcTmp.getNumReferencia(), HSBC_REFRENCIA_CLIENTE_L, BLANK));
                    sbTmp.append(StringUtil.rPad(tdcTmp.getNumReferencia()+sNameFileRef, HSBC_DESCRIPCION_R_L, BLANK));
                
                    sbTmp.append(saltoLinea);     
                    
                    
                    sbArchivo.append(sbTmp);
                }
                log.debug("TERMINAMOS DE ESCRIBIR CICLO DE DETALLE");
            //Sumario
            
            StringBuffer sbSumario = new StringBuffer("");
            secuencia++;
            
            sbSumario.append(StringUtil.rPad(HSBC_TIPOREG_SUMARIO, HSBC_TIPOREG_L, CERO)); 
            sbSumario.append(StringUtil.lPad(String.valueOf(secuencia), HSBC_SECUENCIA_L, CERO));  
            sbSumario.append(StringUtil.rPad(HSBC_CODIGO_OPERACION_SUMARIO, HSBC_CODIGO_OP_L, CERO));
            sbSumario.append(dia_genera_info + StringUtil.lPad(sConsecutivo, HSBC_NUMERO_CONSECUTIVO_L, CERO));
            sbSumario.append(StringUtil.lPad(String.valueOf(numTransacciones), HSBC_NUMERO_OP_L, CERO)); 
            sbSumario.append(StringUtil.lPad(String.valueOf(montoTotal), HSBC_IMPORTE_T_L, CERO));//SE RELLENA CON ESPACIOS EN BLANCO 
            sbSumario.append(StringUtil.rPad("", USO_FUTURO_CCS_L, BLANK));
            sbSumario.append(StringUtil.rPad("", USO_FUTURO_ZONA_BANCO__F_L, BLANK));
            sbSumario.append(saltoLinea);
            
            sbArchivo.append(sbSumario);
            //remplazar caracteres en el archivo
            String sbfArchivo = ReplaceChar(sbArchivo.toString());
            out.write(sbfArchivo.toString());
            request.setAttribute("totalcuentas", String.valueOf(secuencia-2));
            request.setAttribute("totalimporte", Constants.CURRENCY_FORMAT.format(Double.parseDouble(Long.toString(montoTotal))/100));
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
    private static final String GENPARAMS_TDC_GENERATE_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
        Constants.TDC_GENERATED_PATH + "'";

    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA LA LISTA QUE REGRESA EL SELECT A PARAMETROS GENERALES
     * @return 
     * @throws SQLException
     */
    public static List getDomiciGenPath() throws SQLException {
        return DataAccessObject.select(GENPARAMS_TDC_GENERATE_SQL, 
                                       null, new ConnectorVO());
    }

    /**@created: SALVADOR MORENO
     * QUERY QUE REGRESA DOS REGISTROS DE PARAMETROS GENERALES
     */
    private static final String GENPARAMS_TDC_RENAME_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
        Constants.TDC_RECEPTION_PATH + "' OR NAME = '" + 
        Constants.TDC_RENAMED_PATH + "'";

    /**@created: SALVADOR MORENO
     * FUNCION PARA OBTENER LOS 2 PATH NECESARIOS PARA EL RENOMBRE DE ARCHIVOS
     * @return
     * @throws SQLException
     */
    public static List getTdcRenamePath() throws SQLException {
        return DataAccessObject.select(GENPARAMS_TDC_RENAME_SQL, 
                                       null, new ConnectorVO());
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA OBTENER EL PATH DONDE SE GUARDARAN LOS ARCHIVOS PROCESADOS DE 
     * DOMICIALIACION
     */
    private static final String GENPARAMS_TDC_PROCESED_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
        Constants.TDC_PROCESED_PATH + "' OR NAME = '" + 
        Constants.TDC_RECEPTION_PATH + "'";

    /**@created: SALVADOR MORENO
     * FUNCION PARA OBTENER DE PARAMETROS GENERALES EL PATH DONDE SE GUARDAN LOS
     * ARCHIVOS QUE SE HAN PROCESADO DE DOMICILIACION
     * @return
     * @throws SQLException
     */
    public static List getTdcProcesedPath() throws SQLException {
        return DataAccessObject.select(GENPARAMS_TDC_PROCESED_SQL, 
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
         "SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR, CABA.BANK_DESCRIPTION,LOT.LOT_LOT LOT_LOT, LOT.LOT_BLOCK LOT_BLOCK," + 
         "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name," + 
         "(SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name," + 
         "CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO, " + 
         "CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE, " + 
         "NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANK_ID_SERVICE, BANKD.BAT_ID, BANKD.CC_REFERENCE_NUM, " + 
         "BANKD.CC_BANK_ACCOUNT, BANKD.CC_BANK_ACC_OWNER, BANKD.CC_CONSUMPTION_LIMIT TOPE, L.ANM_ID, " + 
         "NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES, " + 
         "NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC " + 
         "INNER JOIN CAT_CREDIT_CARD BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.CC_STATUS= ?  " ; 
        
    private static String QUERY_GENERACION_PANTALLA2 = 
        "AND BANKD.BANK_ID_SERVICE = ?" ;
        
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
        "(L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN CAT_CREDIT_CARD BANKD ON " + 
        "(BANKD.ACC_ID = A.ACC_ID AND BANKD.CC_STATUS = ? " ;
        
        private static String QUERY_GENERACION_PANTALLA4 = 
        ") WHERE 1=1 " + 
        "AND M.MOV_APPLY_PERIOD <=  CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON " + 
        "(ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD) " + 
        "LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) " +
        "INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID_SERVICE)";


    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE REGISTROS A DEPLEGAR EN GENERACION DE ARCHIVO
     * CON BASE A 10 FILTROS
     * @param bank_id BANCO PARA EL CUAL SE VA A GENERAR EL ARCHIVO A DOMICIALIAR
     * @param sector SECTOR DEL CUAL SE QUIERE GENERAR EL ARCHIVO A DOMICILIAR
     * @param subsistema SUBSITEMA DEL CUAL SE QUIERE GENERAR EL ARCHIVO A DOMICILIAR
     * @return
     * @throws SQLException
     */
    public static List getTdcGenVO(long bank_id, long subi,long seci) throws SQLException {
         String sSQL = QUERY_GENERACION_PANTALLA_ALL; // PRIMER CAMBIO
         List lParams = new ArrayList();
         List lRet = new ArrayList();
         lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
         lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
         lParams.add(new Long(Constants.BANK_TDC_FLAG_ACTIVO));
         lParams.add(Constants.ACTIV);
       /* mov1
        mov2
        bandera             
        status
        "   AND bankd.bank_id_service = :service\n" + 
        "   AND LOT.SUB_ID = :sub\n" + 
        "   AND LOT.SEC_ID = :sec";
        */
        if (seci > 0){
            sSQL +=  " AND LOT.SEC_ID = ? ";
            lParams.add(new Long(seci));
        }
        
        if (subi > 0) {
            sSQL += " AND LOT.SUB_ID = ? ";
            lParams.add(new Long(subi));
        }
        
        if(bank_id > 0){
            sSQL += " AND BANKD.BANK_ID_SERVICE = ? ";
            lParams.add(new Long(bank_id));
        }
        
        
        
       
        
        
        
   /*     lParams.add(new String(Constants.ACTIV));
        if(!bank_id.equals("-1"))
         {
          lParams.add(new Long (Long.parseLong(bank_id)));
          cad+=QUERY_GENERACION_PANTALLA2;
         }
        lParams.add(new Long (sector));
        lParams.add(new Long (subsistema));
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
        lParams.add(new Long(Constants.BANK_TDC_FLAG_ACTIVO));
        //Validacion para identificar el banco de servicio BANCOMER o AFIRME
        if(Long.parseLong(bank_id)== Constants.ID_BANCOMER_DOM)
            cad+=QUERY_GENERACION_PANTALLA4 +" WHERE BANK_TDC_FLAG = ? ";
        else if(Long.parseLong(bank_id)== Constants.ID_AFIRME_DOM)
            cad+=QUERY_GENERACION_PANTALLA4 +" WHERE BANK_TDC_FLAG_AF = ? ";
        */
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(TDCGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA FORMAR LA PANTALLA DE GENERACION DE ARCHIVO CON 6 FILTROS
     */
    private static String QUERY_GENERACION_PANTALLA_ALL =
        "/* Formatted on 2017/03/15 09:52 (Formatter Plus v4.8.8) */\n" + 
        "SELECT acc.acc_id cuenta, lot.sub_id subsistema, lot.sec_id sector,\n" + 
        "       caba.bank_description, lot.lot_lot lot_lot, lot.lot_block lot_block,\n" + 
        "       sub.sub_name, sec.sec_name, cpd.ccc_period periodo_actual,\n" + 
        "       ccc.ccc_due_date fecha_limite, ccc.ccc_domiciliation_date fecha_envio,\n" + 
        "          clt.cln_name\n" + 
        "       || ' '\n" + 
        "       || clt.cln_lname_1\n" + 
        "       || ' '\n" + 
        "       || clt.cln_lname_2 nombre_cliente,\n" + 
        "       NVL (l.total_energy, 0) consumo, bankd.bank_id, bank_id_service,\n" + 
        "       bankd.bat_id, bankd.cc_reference_num, bankd.cc_bank_account,\n" + 
        "       bankd.cc_bank_acc_owner, bankd.cc_consumption_limit tope, l.anm_id,\n" + 
        "       NVL (ca.anm_description, 'NORMAL') anomalia,\n" + 
        "       NVL (inv.subtotal, 0) subtotal, NVL (inv.taxes, 0) taxes,\n" + 
        "       NVL (inv.subtotal, 0) + NVL (inv.taxes, 0) importe\n" + 
        "  FROM accounts acc \n" + 
        "       INNER JOIN cat_credit_card bankd\n" + 
        "       ON (    bankd.acc_id = acc.acc_id\n" + 
        "          )\n" + 
        "       INNER JOIN lots lot ON (acc.lot_id = lot.lot_id)\n" + 
        "       INNER JOIN current_period cpd\n" + 
        "       ON (lot.sec_id = cpd.sec_id AND lot.sub_id = cpd.sub_id)\n" + 
        "       INNER JOIN cat_commercial_calendar ccc\n" + 
        "       ON (    ccc.sub_id = lot.sub_id\n" + 
        "           AND ccc.sec_id = lot.sec_id\n" + 
        "           AND ccc.ccc_period = cpd.ccc_period\n" + 
        "          )\n" + 
        "       INNER JOIN subsystem sub ON (sub.sub_id = lot.sub_id)\n" + 
        "       INNER JOIN sectors sec ON (sec.sec_id = lot.sec_id)\n" + 
        "       LEFT JOIN\n" + 
        "       (SELECT   m.acc_id,\n" + 
        "                 SUM (  (  NVL (m.mov_subtotal, 0)\n" + 
        "                         - NVL (m.mov_amount_discount, 0)\n" + 
        "                         - NVL (m.mov_subsidy_amount, 0)\n" + 
        "                        )\n" + 
        "                      - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                         * 100\n" + 
        "                         / (  100\n" + 
        "                            + NVL (m.mov_percent_tax1, 0)\n" + 
        "                            + NVL (m.mov_percent_tax2, 0)\n" + 
        "                            + NVL (m.mov_percent_tax3, 0)\n" + 
        "                           )\n" + 
        "                        )\n" + 
        "                     ) subtotal,\n" + 
        "                 SUM (  NVL (m.mov_amount_tax1, 0)\n" + 
        "                      + NVL (m.mov_amount_tax2, 0)\n" + 
        "                      + NVL (m.mov_amount_tax3, 0)\n" + 
        "                      - (  NVL (m.mov_amount_paid, 0)\n" + 
        "                         * (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                            + NVL (m.mov_percent_tax2, 0)\n" + 
        "                            + NVL (m.mov_percent_tax3, 0)\n" + 
        "                           )\n" + 
        "                         / (  100\n" + 
        "                            + NVL (m.mov_percent_tax1, 0)\n" + 
        "                            + NVL (m.mov_percent_tax2, 0)\n" + 
        "                            + NVL (m.mov_percent_tax3, 0)\n" + 
        "                           )\n" + 
        "                        )\n" + 
        "                     ) taxes\n" + 
        "            FROM movements m INNER JOIN accounts a ON (m.acc_id = a.acc_id)\n" + 
        "                 INNER JOIN lots l ON (a.lot_id = l.lot_id)\n" + 
        "                 INNER JOIN current_period cp\n" + 
        "                 ON (l.sec_id = cp.sec_id AND l.sub_id = cp.sub_id)\n" + 
        "           WHERE 1 = 1\n" + 
        "             AND m.mov_apply_period <= cp.ccc_period\n" + 
        "             AND m.movs_id IN (?,?)\n" + 
        "        GROUP BY m.acc_id) inv ON (acc.acc_id = inv.acc_id)\n" + 
        "       LEFT JOIN lectures l\n" + 
        "       ON (    l.acc_id = acc.acc_id\n" + 
        "           AND l.ccal_id = cpd.ccc_period\n" + 
        "           AND l.sub_id = lot.sub_id\n" + 
        "           AND l.sec_id = lot.sec_id\n" + 
        "          )\n" + 
        "       LEFT JOIN cat_anomalies ca ON (ca.anm_id = l.anm_id)\n" + 
        "       INNER JOIN clients clt ON (clt.cln_id = acc.cln_id)\n" + 
        "       INNER JOIN cat_banks caba ON (caba.bank_id = bankd.bank_id_service)\n" + 
        " WHERE acc.acc_id NOT IN (\n" + 
        "          SELECT acc_id\n" + 
        "            FROM his_tdc\n" + 
        "           WHERE apply_period_month = SUBSTR (cpd.ccc_period, 5, 6)\n" + 
        "             AND apply_period_year = SUBSTR (cpd.ccc_period, 1, 4))\n" + 
        "   AND DOM_SERVICE_CREDIT_FLAG = ?\n" + 
        "   AND bankd.cc_status = ?\n";

    
    private static String QUERY_GENERACION_PANTALLA_TODO =
        //"/*INNER JOIN SUB_X_SEC SUBSEC ON (SUBSEC.SUB_ID = LOT.SUB_ID AND SUBSEC.SEC_ID = LOT.SEC_ID AND " + 
        //"SUBSEC.SXS_BILL_STATUS = ? AND SUBSEC.SXS_STATUS = ? )*/ " +
        "SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR, CABA.BANK_DESCRIPTION, LOT.LOT_LOT LOT_LOT, LOT.LOT_BLOCK LOT_BLOCK, " + 
        "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name," + 
        "(SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name," + 
        "CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO, " + 
        "CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE, " + 
        "NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANK_ID_SERVICE, BANKD.BAT_ID, BANKD.CC_REFERENCE_NUM, " + 
        "BANKD.CC_BANK_ACCOUNT, BANKD.CC_BANK_ACC_OWNER, BANKD.CC_CONSUMPTION_LIMIT TOPE, L.ANM_ID, " + 
        "NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES, " + 
        "NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC " + 
        "INNER JOIN CAT_CREDIT_CARD BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.CC_STATUS= ?  " + 
        "AND BANKD.BANK_ID_SERVICE = ? ) INNER JOIN LOTS LOT ON " + 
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
        "(L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN CAT_CREDIT_CARD BANKD ON " + 
        "(BANKD.ACC_ID = A.ACC_ID AND BANKD.CC_STATUS = ? AND BANKD.BANK_ID_SERVICE = ?  ) WHERE 1=1 " + 
        "AND M.MOV_APPLY_PERIOD <=  CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON " + 
        "(ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD) " + 
        "LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) " +
        "INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID_SERVICE)"+
        "WHERE ACC.ACC_ID NOT IN (SELECT ACC_ID FROM HIS_TDC " + 
        "                         WHERE APPLY_PERIOD_MONTH = SUBSTR(CPD.CCC_PERIOD,5,6) " +
        "                         AND APPLY_PERIOD_YEAR = SUBSTR(CPD.CCC_PERIOD,1,4))";
    /**@created: SALVADOR MORENO
     * FUNCION QUE ME REGRESA UNA LISTA CON LOS REGISTROS PARA GENERAR UN ARCHIVO DE
     * DOMICILIACION
     * @param bank_id FILTRO QUE INDICA DE QUE BANCO QUIERO HACER ARCHIVO DE DOMICILIACION
     * @return
     * @throws SQLException
     */
    public static List getTdcGenTodoVO(long bank_id) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        //HisInvoiceFoliosVO doTmp = (HisInvoiceFoliosVO)doFilter;
        lParams.add(Constants.ACTIV);
        if(bank_id != -1)
            lParams.add(new Long(bank_id));
        //lParams.add(Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR);
        //lParams.add(Constants.ACTIV);
        lParams.add(Constants.ACTIV);
        if(bank_id != -1)
            lParams.add(new Long(bank_id));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.BANK_TDC_FLAG_ACTIVO));
        
        String sSQL = "";
        if(bank_id != -1)           
        /*    sSQL = QUERY_GENERACION_PANTALLA_TODO;  
        else        
        */    sSQL = QUERY_GENERACION_PANTALLA_ALL;        
        //Validacion para identificar el banco de domiciliacion BANCOMER O AFIRME
        if (bank_id == Constants.ID_BANCOMER_DOM) 
            sSQL += " AND BANK_TDC_FLAG = ?";
        else if (bank_id == Constants.ID_AFIRME_DOM)
            sSQL += " AND BANK_TDC_FLAG_AF = ?";
            
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(TDCGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA FORMAR LA PANTALLA DE GENERACION DE ARCHIVO CON 8 FILTROS
     */
     private static String QUERY_GENERACION_PANTALLA_SUB = 
        "        SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR,CABA.BANK_DESCRIPTION, LOT.LOT_LOT LOT_LOT, LOT.LOT_BLOCK LOT_BLOCK,  \n" + 
        "        (SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name, \n" + 
        "        (SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name, \n" + 
        "        CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO,  \n" + 
        "        CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE,  \n" + 
        "        NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANKD.BANK_ID_SERVICE, BANKD.BAT_ID, BANKD.CC_REFERENCE_NUM,  \n" + 
        "        BANKD.CC_BANK_ACCOUNT, BANKD.CC_BANK_ACC_OWNER, BANKD.CC_CONSUMPTION_LIMIT TOPE, L.ANM_ID,  \n" + 
        "        NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES,  \n" + 
        "        NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC  \n" + 
        "        INNER JOIN CAT_CREDIT_CARD BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.CC_STATUS= ?   \n" ;
       
       private static String QUERY_GENERACION_PANTALLA_SUB2 =  
              "        AND BANKD.BANK_ID_SERVICE = ? " ;
              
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
       "        (L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN CAT_CREDIT_CARD BANKD ON  \n" + 
       "        (BANKD.ACC_ID = A.ACC_ID AND BANKD.CC_STATUS = ?  " ;
       
       private static String QUERY_GENERACION_PANTALLA_SUB4 =  
             ") WHERE 1=1  \n" + 
       "        AND M.MOV_APPLY_PERIOD <= CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON  \n" + 
       "        (ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD)  \n" + 
       "        LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) \n" +
       "        INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID_SERVICE)";


    /**@created: SALVADOR MORENO
     * FUNCION QUE PERMITE GENERAR UNA LISTA PARA FORMAR UN ARCHIVO DE DOMICIALIACION
     * @param bank_id ID DEL BANCO QUE DOMICILIA
     * @param subsistema SUSISTEMA DEL CUAL SE QUIERE GENERAR EL ARCHIVO
     * @return
     * @throws SQLException
     */
    public static List getTdcGenSubVO(String bank_id, 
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
        lParams.add(new Long(Constants.BANK_TDC_FLAG_ACTIVO));
        if(Long.parseLong(bank_id) == Constants.ID_BANCOMER_DOM)
            cad+=QUERY_GENERACION_PANTALLA_SUB4 +  " WHERE BANK_TDC_FLAG = ? ";
        else if(Long.parseLong(bank_id) == Constants.ID_AFIRME_DOM)
            cad+=QUERY_GENERACION_PANTALLA_SUB4 +  " WHERE BANK_TDC_FLAG_AF = ? ";
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(cad, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(TDCGenVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO
     * QUERY PARA FORMAR LA PANTALLA DE GENERACION DE ARCHIVO CON 8 FILTROS
     */
    private static String QUERY_GENERACION_PANTALLA_SEC = 
         "SELECT ACC.ACC_ID CUENTA, LOT.SUB_ID SUBSISTEMA, LOT.SEC_ID SECTOR, LOT.LOT_LOT LOT_LOT, LOT.LOT_BLOCK LOT_BLOCK,CABA.BANK_DESCRIPTION, " + 
         "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = lot.sub_id)sub_name," + 
         "(SELECT sec_name FROM SECTORS WHERE sec_id = lot.sec_id)sec_name," + 
         "CPD.CCC_PERIOD PERIODO_ACTUAL, CCC.CCC_DUE_DATE FECHA_LIMITE, CCC.CCC_DOMICILIATION_DATE FECHA_ENVIO, " + 
         "CLT.CLN_NAME || ' ' || CLT.CLN_LNAME_1 || ' ' || CLT.CLN_LNAME_2 NOMBRE_CLIENTE, " + 
         "NVL(L.TOTAL_ENERGY,0) CONSUMO, BANKD.BANK_ID, BANK_ID_SERVICE, BANKD.BAT_ID, BANKD.CC_REFERENCE_NUM, " + 
         "BANKD.CC_BANK_ACCOUNT, BANKD.CC_BANK_ACC_OWNER, BANKD.CC_CONSUMPTION_LIMIT TOPE, L.ANM_ID, " + 
         "NVL(CA.ANM_DESCRIPTION,'NORMAL') ANOMALIA, NVL(INV.SUBTOTAL,0) SUBTOTAL, NVL(INV.TAXES,0) TAXES, " + 
         "NVL(INV.SUBTOTAL,0) + NVL(INV.TAXES,0) IMPORTE FROM ACCOUNTS ACC " + 
         "INNER JOIN CAT_CREDIT_CARD BANKD ON (BANKD.ACC_ID = ACC.ACC_ID AND BANKD.CC_STATUS= ?  " ;
        
    private static String QUERY_GENERACION_PANTALLA_SEC2 = 
         "AND BANKD.BANK_ID_SERVICE = ? " ;
        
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
        "(L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) INNER JOIN CAT_CREDIT_CARD BANKD ON " + 
        "(BANKD.ACC_ID = A.ACC_ID AND BANKD.CC_STATUS = ? " ;
        
        
     private static String QUERY_GENERACION_PANTALLA_SEC4 = 
        " ) WHERE 1=1 " + 
        "AND M.MOV_APPLY_PERIOD <= CP.CCC_PERIOD AND M.MOVS_ID IN (?,?) GROUP BY M.ACC_ID ) INV ON " + 
        "(ACC.ACC_ID = INV.ACC_ID) LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD) " + 
        "LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID=L.ANM_ID) INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID) "+
        "INNER JOIN CAT_BANKS CABA ON (CABA.BANK_ID=BANKD.BANK_ID_SERVICE)";

    /**@created: SALVADOR MORENO
     * FUNCION QUE REGRESA LISTA DE REGISTROS PARA GENERAR PANTALLA DE GENERACION DE ARCHIVO
     * @param bank_id ID DEL BANCO PARA EL CUAL VOY A GENERAR ARCHIVO PARA DOMICILIACION
     * @param sector SECTOR PARA EL CUAL QUIERO GENERAR ARCHIVO PARA DOMICILIAR
     * @return
     * @throws SQLException
     */
    public static List getTDCGenSecVO(String bank_id, 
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
        lParams.add(new Long(Constants.BANK_TDC_FLAG_ACTIVO));
        if(Long.parseLong(bank_id)== Constants.ID_BANCOMER_DOM)
            cad+=QUERY_GENERACION_PANTALLA_SEC4 + " WHERE BANK_TDC_FLAG = ? ";
        else if(Long.parseLong(bank_id)== Constants.ID_AFIRME_DOM)
            cad+=QUERY_GENERACION_PANTALLA_SEC4 + " WHERE BANK_TDC_FLAG_AF = ? ";
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(cad, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(TDCGenVO.buildFromDO((HashMap)i.next()));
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
    public static List getRegistros(String pathRead, String fileName) throws IOException {
        String sTmp;
        File archivoCargado = new File(pathRead + fileName);
        BufferedReader entrada = new BufferedReader(new FileReader(archivoCargado));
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
        String newName;
        if (codigoOperacion.equals("20")) {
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
                //iterar las cuentas para saber si
                String sSQL = VALIDA_TDC;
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
        } else
            newName = "Formato no conocido";

        return newName;
    }

    private static final String VALIDA_TDC = 
        "SELECT A.ACC_ID,A.SUB_ID,A.SEC_ID,A.APPLY_PERIOD_MONTH,A.APPLY_PERIOD_YEAR, " + 
        "A.WRITE_FILE_DATE,A.PAYMENT_DUE_DATE, A.BANK_RECEPTION_DATE,A.BANK_SENT_FLAG, " + 
        "A.PAID_BY_BANK_FLAG,A.SENT_TO_BANK_DATE,A.BANK_RECEIVED_FLAG,A.PAID_BY_BANK_DATE, " + 
        "A.CLOUSURE_DATE,A.FILE_NAME,A.VALIDATED,A.TOTAL_AMOUNT,A.LIQUIDATION_DATE,A.BLOCK_CLOUSURE, " + 
        "A.RETURNED_FLAG,A.RETURNED_DATE, A.RETURNED_MOTIVE,A.PAYMENT,A.CREATED_DATETIME,A.CREATED_USER, " + 
        "A.LAST_UPDATE_DATETIME,A.LAST_UPDATE_USER " + 
        "  FROM HIS_TDC A, " + 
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
        List registros = TDCMngr.getRegistros(pathRead, fileName);

        for (Iterator i = registros.iterator(); i.hasNext(); ) {
            String reg = (String)i.next();
            if (reg.startsWith(TIPO_DE_REGISTRO_DET)) { //es linea de datos
                HisTDCDO hisTdcDO = new HisTDCDO();
                hisTdcDO.setAccId(Long.parseLong(reg.substring(142, 148)));
                hisTdcDO.setLastUpdateDatetime(dNow);
                hisTdcDO.setLastUpdateUser(us.getUserId());
                hisTdcDO.setTotalAmount(Double.parseDouble(reg.substring(13, 
                                                                          28)) / 
                                         100);
                if (reg.substring(277, 
                                  279).equals(MOTIVO_DEVOLUCION_DET)) { //no hay devolucion
                    hisTdcDO.setPaidByBankFlag(Constants.VERDADERO);
                    hisTdcDO.setPaidByBankDate(dNow);
                    hisTdcDO.setLiquidationDate(Constants.DOMICILIACION_DATE_FORMAT.parse(reg.substring(28, 
                                                                                                         36)));
                    regCobrado.add(hisTdcDO);
                } else //Hay devolucion
                {
                    hisTdcDO.setReturnedFlag(Constants.VERDADERO);
                    hisTdcDO.setReturnedDate(dNow);
                    hisTdcDO.setReturnedMotive(reg.substring(277, 279));
                    hisTdcDO.setPaidByBankFlag(Constants.FALSO);
                    regNocobrado.add(hisTdcDO);
                }

            } //cierra if. Dentro quedan solo registros de datos(No encabezado no Totalizador)
        } //cierro for del iterador de registros
        rList.add((Object)regCobrado); //agrego lista de cuentas validas
        rList.add((Object)regNocobrado); //agrego lista de cuentas no invalidas
        return rList;
    }

    /**@created: Miguel Aguilar
     * Funcion que añade a los registros de HIS_TDC los motivos de Rechazo para las cuentas (en caso de que los
     * tengan).
     * 
     * @param us
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
    public static List putReasonRejection(String fileName, List registros, List lCobradoAccount,  List lNoCobradoAccount,  UserSession us, 
                                          Connection con) throws IOException, 
                                                                 SQLException, 
                                                                 ParseException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        //List registros = DomiciliacionMngr.getRegistros(pathRead, fileName);
        List rList = new ArrayList();
        ArrayList regCobrado = new ArrayList();
        ArrayList regNocobrado = new ArrayList();
        String fileNameReg = fileName; //((String)registros.get(0)).substring(16, 23) + ".txt";
        fileNameReg = fileNameReg.replaceFirst("1r","1e");
        long ok = 0;
        long fail = 0;
        String fLiquidacion = "";
        for (Iterator i = registros.iterator(); i.hasNext();) {
            String reg = (String)i.next();
            if (reg.startsWith(TIPO_DE_REGISTRO_ENCAB))  //es linea de header
                fLiquidacion=reg.substring(38,46);
            if (reg.startsWith(TIPO_DE_REGISTRO_DET_REC)) { //es linea de datos
                HisTDCDO doFilter = new HisTDCDO();
                HisTDCDO doRow = new HisTDCDO();
                doFilter.setAccId(Long.parseLong(reg.substring(33,39)));
                doFilter.setFileName(fileNameReg);
                doFilter.setBlockClousure(Constants.FILTER_IS_NULL); //Los nulos en blockClousure
                doRow.setAccId(Long.parseLong(reg.substring(33,39)));
                doRow.setLiquidationDate(Constants.TDC_DATE_FORMAT.parse(fLiquidacion));
                doRow.setLastUpdateDatetime(dNow);
                doRow.setLastUpdateUser(us.getUserId());
                doRow.setBlockClousure(Constants.VERDADERO);
                doRow.setClousureDate(dNow);
                doRow.setTotalAmount(Double.parseDouble(reg.substring(18,30))/100);
                if (!reg.substring(52, 54).equals(CODIGO_RESULTADO_DET) || !reg.substring(54,55).equals(TIPO_AUTORIZACION_APROB_DET) ) {
                    doRow.setPaidByBankFlag(Constants.FALSO);
                    doRow.setReturnedMotive(reg.substring(52, 54));
                    doRow.setReturnedFlag(Constants.VERDADERO);
                    doRow.setReturnedDate(dNow);
                    regNocobrado.add(doRow);
                    int noCobrado = HisTDCDAO.update(doRow, doFilter, con);
                    fail+=noCobrado;
                }
                else{
                    int cobrado = HisTDCDAO.update(doRow, doFilter, con);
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
    
    /**@created: Eduardo Díáz
     * Funcion que añade a los registros a HIS_TDC del banco afirme 
     * 
     * @param us
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
    
    public static List putReasonRejectionAfirme(String fileName, List registros, List lCobradoAccount,  List lNoCobradoAccount,  UserSession us, 
                                          Connection con) throws IOException, 
                                                                 SQLException, 
                                                                 ParseException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        List rList = new ArrayList();
        ArrayList regCobrado = new ArrayList();
        ArrayList regNocobrado = new ArrayList();
        String fileNameReg = fileName;
        fileNameReg = fileNameReg.replaceFirst("1a","1i");
        String bankAcc = new String();
        long accId = 0;
        long ok = 0;
        long fail = 0;
        String numReferencia = new String();
        double monto = 0;
        String fLiquidacion = new String();
        String fRechazo = new String();
        int cont = 0;
        for (Iterator i = registros.iterator(); i.hasNext();) {
            String reg = (String)i.next();
            if(cont== 0){
             fLiquidacion = reg.substring(0,8);
             fRechazo = reg.substring(0,14);
            }
            if(cont != 0){
                numReferencia = reg.substring(9,32).trim();
                bankAcc = reg.substring(32,51).trim(); //Se obtiene la cuenta bancaria
                //accId = getAccountCatCreditCard(bankAcc, numReferencia,Constants.ID_AFIRME_DOM); //Se realiza una busqueda para obtener el acc_id
                accId = Long.parseLong(numReferencia);
                if(accId != 0){
                    HisTDCDO doFilter = new HisTDCDO();
                    HisTDCDO doRow = new HisTDCDO();
                    doFilter.setAccId(accId);
                    //doFilter.setFileName(fileNameReg); No se cuenta con el nombre
                    doFilter.setPaidByBankFlag(Constants.UNKNOW);
                    doFilter.setBlockClousure(Constants.FILTER_IS_NULL); //Los nulos en blockClousure
                    doRow.setAccId(accId);
                    doRow.setPaidByBankFlag(Constants.VERDADERO);
                    doRow.setLiquidationDate(Constants.TDC_DATE_FORMAT_AFIRME.parse(fLiquidacion));
                    doRow.setLastUpdateDatetime(dNow);
                    doRow.setLastUpdateUser(us.getUserId());
                    doRow.setBlockClousure(Constants.VERDADERO);
                    doRow.setClousureDate(dNow);
                    monto = Double.parseDouble(reg.substring(51,65).trim());
                    doRow.setTotalAmount(monto);
                    //Validacion para integrar pagos
                    //Se van a integrar los pagos que tengan clave de autorización diferente de cero "000000"
                    if (reg.substring(67,73).trim().equals(CLAVE_AUTORIZACIÓN_AFIRME)) {
                        doRow.setPaidByBankFlag(Constants.FALSO);
                        doRow.setReturnedFlag(Constants.VERDADERO);
                        doRow.setReturnedDate(dNow);
                        doRow.setReturnedDate(Constants.DATE_AFIRME_CREDITO.parse(fRechazo));
                        doRow.setReturnedFlag(Constants.VERDADERO);
                        regNocobrado.add(doRow);
                        int noCobrado = HisTDCDAO.update(doRow, doFilter, con);
                        fail+=noCobrado;
                    }
                    else{
                        doRow.setPaidByBankDate(dNow);
                        int cobrado = HisTDCDAO.update(doRow, doFilter, con);
                        ok+=cobrado;
                        regCobrado.add(doRow);
                    }
                }
            }
            cont++;
        }
        rList.add((Object)regCobrado); //agrego lista de cuentas validas
        rList.add((Object)regNocobrado); //agrego lista de cuentas no invalidas
        lCobradoAccount.add(new Long(ok));
        lNoCobradoAccount.add(new Long(fail));
        return rList;
    }
    
    /**@created: Alejandro Juárez Alvarez
     * Funcion que añade a los registros a HIS_TDC del banco HSBC 
     * 
     * @param us
     * @return
     * @throws IOException
     * @throws SQLException
     * @throws ParseException
     */
    
    public static List putReasonRejectionHSBC(String fileName, List registros, List lCobradoAccount,  List lNoCobradoAccount,  UserSession us, 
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
                fileName = "HSBC-C";
                sDevolucion = reg.substring(33,35);
            }
            else if (reg.startsWith(TIPO_REGISTRO_DET_HSBC)  && ( sSentido.equals( "S" ) ) && ( sDevolucion.equals( "00" ) ) && ( reg.substring(148,150).equals( Constants.HSBC_TIPOCUENTA_CREDITO )  ) ) { //es linea de datos
                HisTDCDO doFilter = new HisTDCDO();
                HisTDCDO doRow = new HisTDCDO();
                doFilter.setAccId(Long.parseLong(reg.substring(324,330)));
                doFilter.setFileName(fileName+reg.substring(467,481));
                doRow.setAccId(Long.parseLong(reg.substring(324,330)));
                doRow.setPaidByBankFlag(Constants.VERDADERO);
                doRow.setLiquidationDate(Constants.DOMICILIACION_DATE_FORMAT.parse(fLiquidacion));
                doRow.setLastUpdateDatetime(dNow);
                doRow.setLastUpdateUser(us.getUserId());
                doRow.setBlockClousure(Constants.VERDADERO);
                doRow.setClousureDate(dNow);
                
                doRow.setTotalAmount(Double.parseDouble(reg.substring(28,42))/100);
                if (!reg.substring(400, 402).equals(MOTIVO_DETALLE_DET)) {
                
                    doRow.setPaidByBankFlag(Constants.FALSO);
                    doRow.setReturnedMotive(reg.substring(400, 402));
                    doRow.setReturnedFlag(Constants.VERDADERO);
                    doRow.setReturnedDate(dNow);
                    regNocobrado.add(doRow);
                    int noCobrado = HisTDCDAO.update(doRow, doFilter, con);
                    fail+=noCobrado;
                }
                else{
                    doRow.setPaidByBankDate(dNow);
                    int cobrado = HisTDCDAO.update(doRow, doFilter, con);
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

    private static final String GET_TDC_CONSEC_DIA = 
        "SELECT TO_CHAR(LPAD(COUNT(DISTINCT WRITE_FILE_DATE)+1,3,'0')) CONSECUTIVO FROM HIS_TDC " + 
        "WHERE TRUNC(WRITE_FILE_DATE) = TRUNC(SYSDATE)";
        
    private static final String GET_TDC_CONSEC_DIA_TDC = 
        "SELECT TO_CHAR(LPAD(COUNT(DISTINCT WRITE_FILE_DATE)+1,5,'0')) CONSECUTIVO FROM HIS_TDC " + 
        "WHERE TRUNC(WRITE_FILE_DATE) = TRUNC(SYSDATE)";

    public static String getTdcConsecDia() throws SQLException {
        return (String)((HashMap)DataAccessObject.select(GET_TDC_CONSEC_DIA, 
                                                         null, 
                                                         new ConnectorVO()).get(0)).get("CONSECUTIVO");
    }
    
    private static final String GET_TDC_CONSEC_DIA_HSBC = 
    "Select  \n" + 
    "    TO_CHAR(LPAD(     \n" + 
    "    (\n" + 
    "        ( \n" + 
    "          SELECT count(distinct(WRITE_FILE_DATE)) \n" + 
    "            FROM HIS_TDC\n" + 
    "           WHERE TRUNC(WRITE_FILE_DATE) = TRUNC(SYSDATE)\n" + 
    "        ) + ( \n" + 
    "          SELECT count(distinct(WRITE_FILE_DATE)) \n" + 
    "            FROM HIS_DOMICILIATION\n" + 
    "           WHERE TRUNC(WRITE_FILE_DATE) = TRUNC(SYSDATE)\n" + 
    "        )\n" + 
    "    )+1, 5,'0')) CONSECUTIVO\n" + 
    "from dual";
        

    public static String getTdcConsecDiaHSBC() throws SQLException {
        return (String)((HashMap)DataAccessObject.select(GET_TDC_CONSEC_DIA_HSBC, 
                                                         null, 
                                                         new ConnectorVO()).get(0)).get("CONSECUTIVO");
    }
    
    
    public static String getTdcConsecDiaTdc() throws SQLException {
        return (String)((HashMap)DataAccessObject.select(GET_TDC_CONSEC_DIA_TDC, 
                                                         null, 
                                                         new ConnectorVO()).get(0)).get("CONSECUTIVO");
    }
    
    private static final String GET_CON_ID =
        "SELECT CON_ID FROM CAT_CONCEPTS WHERE CON_DESCRIPTION = ? ";

    public static long getConId(String conDescription) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(conDescription));
        List lTmp = 
            DataAccessObject.select(GET_CON_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CON_ID")).longValue();
        } else
            return 0;
    }
    
    private static final String QUERY_TIPOSDEBANCORECEPTOR_SQL = 
        //"SELECT BANK_ID, BANK_DESCRIPTION, BANK_STATUS, BANK_TDC_FLAG FROM CAT_BANKS WHERE BANK_TDC_FLAG = ? " +
        //"AND BANK_STATUS = 'ACTIVO' ORDER BY BANK_DESCRIPTION";
    "        SELECT CB.BANK_ID, CB.BANK_DESCRIPTION, CB.BANK_STATUS, CB.BANK_TDC_FLAG \n" + 
    "        FROM CAT_BANKS CB, BANK_ACCOUNT_TYPE BAT\n" + 
    "        WHERE\n" + 
    "        CB.BANK_ID = BAT.BANK_ID \n" + 
    "        AND BANK_TDC_FLAG = ?\n" + 
    "        AND BAT.BAT_ID = ?\n" + 
    "        AND BANK_STATUS = ? \n" + 
    "        ORDER BY BANK_DESCRIPTION";

    public static List TipoBancoReceptor() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(String.valueOf(Constants.TDC_FLAG));
        lParams.add(String.valueOf(Constants.BAT_ID_CREDITO));
        lParams.add(String.valueOf(Constants.ACTIV));
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        List lTmp = 
            DataAccessObject.select(QUERY_TIPOSDEBANCORECEPTOR_SQL, lParams, 
                                    null, connectorVO);
        if (lTmp.size() != 0) {
            for (Iterator iterator = lTmp.iterator(); iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                /*ComboBean cbTmp = 
                    new ComboBean(Long.toString(((Double)hmTmp.get("BANK_ID")).longValue()), 
                                  (String)hmTmp.get("BANK_DESCRIPTION"));*/
                CatBanksDO cbTmp = (CatBanksDO) CatBanksDO.buildFromDO(hmTmp);
                lRet.add(cbTmp);
            }
            return lRet;
        } else
            return new ArrayList();
    }
    
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    private static final String INSERT_KEY_VALUES = 
        "INSERT INTO REPORT_KEY_VALUES (KEY_VALUE, DTR_ID) VALUES (?, ?)";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    public static String printCC(List ins_id, UserSession user, 
                                  Connection con) throws SQLException {
        long seq;
        String sTmp = "";
        sTmp = "USER_ID=" + user.getUserId();
        List lParam = new ArrayList();
        try {
            int resTmp = 0;
            boolean band = true;
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));
            resTmp = 
                    DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, 
                                                   con, new ConnectorVO());
            for (Iterator i = ins_id.iterator(); i.hasNext() && band; ) {
                List lParams2 = new ArrayList();
                lParams2.add(new Long(i.next().toString()));
                lParams2.add(new Long(seq));
                int res = 
                    DataAccessObject.executeUpdate(INSERT_KEY_VALUES, lParams2, 
                                                   con, new ConnectorVO());
                if (res == 0) {
                    band = false;
                }
            }
            if (band && resTmp == 1) {
                con.commit();
            } else {
                con.rollback();
            }
            con.commit();
        } catch (SQLException e) {
            throw e;
        }
        return Long.toString(seq);
    }
    
    /*QUERY PARA OBTENER LA RAZON SOCIAL DEL EMISOR */
    private static final String RAZON_SOCIAL_DEL_EMISOR_SQL = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
      
    /*FUNCION PARA OBTENER LA RAZON SOCIAL DEL EMISOR*/
    public static String getRazonSocialEmisor()throws SQLException{
        List lParam = new ArrayList();
        lParam.add(new String(Constants.NOMBRE_EMPRESA));
        return (String)((HashMap)DataAccessObject.select(RAZON_SOCIAL_DEL_EMISOR_SQL,lParam,null,new ConnectorVO()).get(0)).get("VALUE");  
    }
    
    private static final String GET_ACC_DOM = 
        "SELECT ACC_ID FROM CAT_CREDIT_CARD WHERE CC_BANK_ACCOUNT LIKE ? AND BANK_ID_SERVICE = ? ";

    /**
     * @return Regresa la cuenta del cliente buscando por el banco de servicio y la cuenta bancaria
     */
    public static long getAccountCatCreditCard(String bankAccount, String numReferencia,long bankIdService) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(bankAccount);
        lParams.add(new Long(bankIdService));
        String QUERY = GET_ACC_DOM;
        if(!numReferencia.equals("")){
            lParams.add(numReferencia);
            QUERY += " AND CC_REFERENCE_NUM LIKE ? ";
        }
        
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
    
    private static final String GET_NUMERO_AFILIACION_AFIRME = 
        "SELECT AFILIACION_AFIRME FROM INVOICE_SYSTEM WHERE INSYS_ID = ?";

    /**
     * @return Retorna el número de afiliacion de Afirme que esta en la tabla INVOICE_SYSTEM
     */
    
    public static long getNumeroAfiliacionAfirme(long insysId) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(insysId));
        try {
            lTmp = 
    DataAccessObject.select(GET_NUMERO_AFILIACION_AFIRME, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el número de afiliación de Afirme");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return new Double(String.valueOf((hmRow).get("AFILIACION_AFIRME"))).longValue();
        } else
            return 0L;
    }
    
    private static final String GET_CLAVE_BANCO_AFIRME = 
        "SELECT BANK_CVE_AF FROM CAT_BANKS WHERE BANK_ID = ? ";

    /**
     * @return Regresa clave del banco para afirme
     */
    public static long getClaveBancoAfirme(long bankId) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(bankId));
        String QUERY = GET_CLAVE_BANCO_AFIRME;
        
        try {
            lTmp = 
    DataAccessObject.select(QUERY, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el la cuenta");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return new Double(String.valueOf((hmRow).get("BANK_CVE_AF"))).longValue();
        } else
            return 0L;
    }
     /**
      * Función que reemplaza caracteres en los archivos HSBC.
     **/
     public static String ReplaceChar(String cadena_original) {
         String sCadena_Original = "";
         sCadena_Original = cadena_original;
         sCadena_Original = sCadena_Original.replaceAll("Ñ", "N");
         sCadena_Original = sCadena_Original.replaceAll("ñ", "n");
         sCadena_Original = sCadena_Original.replaceAll("&", " ");
         sCadena_Original = sCadena_Original.replaceAll("Ä", "A");
         sCadena_Original = sCadena_Original.replaceAll("ä", "a");
         sCadena_Original = sCadena_Original.replaceAll("Ë", "E");
         sCadena_Original = sCadena_Original.replaceAll("ë", "e");
         sCadena_Original = sCadena_Original.replaceAll("Ï", "I");
         sCadena_Original = sCadena_Original.replaceAll("ï", "i");
         sCadena_Original = sCadena_Original.replaceAll("Ö", "O");
         sCadena_Original = sCadena_Original.replaceAll("ö", "o");
         sCadena_Original = sCadena_Original.replaceAll("Ü", "U");
         sCadena_Original = sCadena_Original.replaceAll("ü", "u");
         sCadena_Original = sCadena_Original.replaceAll("-", " ");
         sCadena_Original = sCadena_Original.replaceAll("á", "a");
         sCadena_Original = sCadena_Original.replaceAll("Á", "A");
         sCadena_Original = sCadena_Original.replaceAll("é", "e");
         sCadena_Original = sCadena_Original.replaceAll("É", "E");
         sCadena_Original = sCadena_Original.replaceAll("í", "i");
         sCadena_Original = sCadena_Original.replaceAll("Í", "I");
         sCadena_Original = sCadena_Original.replaceAll("ó", "o");
         sCadena_Original = sCadena_Original.replaceAll("Ó", "O");
         sCadena_Original = sCadena_Original.replaceAll("ú", "u");
         sCadena_Original = sCadena_Original.replaceAll("Ú", "U");
         sCadena_Original = sCadena_Original.replaceAll(",", " ");
         sCadena_Original = sCadena_Original.replaceAll(";", " ");
         sCadena_Original = sCadena_Original.replaceAll("'", " ");
         sCadena_Original = sCadena_Original.replaceAll("#", " ");
         sCadena_Original = sCadena_Original.replaceAll("\\(", " ");
         sCadena_Original = sCadena_Original.replaceAll("\\)", " ");
         
         return sCadena_Original; 
     }
    /**@created: JOEL GUAJARDO
    * QUERY PARA FORMAR LA PANTALLA DE REACTIVAR CUENTAS CON 4 FILTROS
    */
    private static String QUERY_REACTIVA_CTA =
    "SELECT TDC.ACC_ID,CL.CLN_NAME || ' ' || CL.CLN_LNAME_1 || ' ' || CL.CLN_LNAME_2 NOMBRE_CLIENTE,TDC.SUB_ID,TDC.SEC_ID,\n" + 
    "            (SELECT sub_name FROM SUBSYSTEM WHERE sub_id = TDC.sub_id)sub_name,\n" + 
    "            (SELECT sec_name FROM SECTORS WHERE sec_id = TDC.sec_id)sec_name,\n" + 
    "            TDC.APPLY_PERIOD_MONTH,TDC.APPLY_PERIOD_YEAR, \n" + 
    "            TDC.WRITE_FILE_DATE,TDC.PAYMENT_DUE_DATE PAYMENT_DUE_DATE, TDC.BANK_RECEPTION_DATE,TDC.BANK_SENT_FLAG,\n" + 
    "            TDC.PAID_BY_BANK_FLAG,TDC.SENT_TO_BANK_DATE SENT_TO_BANK_DATE,TDC.BANK_RECEIVED_FLAG,TDC.PAID_BY_BANK_DATE, \n" + 
    "            TDC.CLOUSURE_DATE,TDC.FILE_NAME,TDC.VALIDATED,TDC.TOTAL_AMOUNT,TDC.LIQUIDATION_DATE,TDC.BLOCK_CLOUSURE,\n" + 
    "            TDC.RETURNED_FLAG,TDC.RETURNED_DATE, TDC.RETURNED_MOTIVE,TDC.PAYMENT,TDC.CREATED_DATETIME,TDC.CREATED_USER, \n" + 
    "            TDC.LAST_UPDATE_DATETIME,TDC.LAST_UPDATE_USER,TDC.BANK_ID,TDC.BANK_ID_SERVICE\n" + 
    "    FROM HIS_TDC TDC\n" + 
    "    INNER JOIN CURRENT_PERIOD CP ON (TDC.SUB_ID=CP.SUB_ID and TDC.SEC_ID=CP.SEC_ID)\n" + 
    "    INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = TDC.ACC_ID)\n" + 
    "    LEFT JOIN CLIENTS CL ON (CL.CLN_ID = ACC.CLN_ID)\n" + 
    "    WHERE 1=1 \n";
    
    public static List getTdcReactivarCtas(long bank_id_s, long subi, long seci) throws SQLException {
        String sSQL = QUERY_REACTIVA_CTA;
        List lParams = new ArrayList();
        List lRet = new ArrayList();
        
        if (subi > 0) {
            sSQL += " AND TDC.SUB_ID = ? ";
            lParams.add(new Long(subi));
        }
        
        if (seci > 0){
            sSQL +=  " AND TDC.SEC_ID = ? ";
            lParams.add(new Long(seci));
        }
        
        if(bank_id_s > 0){
            sSQL += " AND TDC.BANK_ID_SERVICE = ? ";
            lParams.add(new Long(bank_id_s));
        }
        
        sSQL += "AND TDC.APPLY_PERIOD_MONTH = SUBSTR(CP.CCC_PERIOD,5,6)\n" + 
        "AND TDC.APPLY_PERIOD_YEAR = SUBSTR(CP.CCC_PERIOD,1,4)\n" + 
        "AND TDC.PAID_BY_BANK_FLAG <> 'V' OR TDC.PAID_BY_BANK_FLAG IS NULL";
        
        /*if(bank_id_r > 0){
            sSQL += " AND BK.BANK_ID = ? ";
            lParams.add(new Long(bank_id_r));
        }*/
        
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(DomiciliacionReactivarVO.buildFromDO((HashMap)i.next()));
        }
    return lRet;
    }
}