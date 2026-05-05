package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AclaracionEdoCtaVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.dao.BankDomiciliationDAO;
import com.tecmty.util.StringUtil;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class LayoutBanorteMngr {
       private static Log log = LogFactory.getLog(LayoutBanorteMngr.class);

       // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO BANORTE CLIENTES NUEVOS
       private static final String NOMBRE_ARCHIVO ="C_BANORTE_";
       private static final String CONVENIO_BANCO = "01990";
       private static final String CARGO = "0";
       private static final String MUNICIPIO = "HERMOSILLO";
       private static final String LADA = "062";
       private static final String CODIGO_OPERACION = "1";
       private static final String BLANCO = "";
       
       // CONSTANTES PARA REGISTROS DETALLE DE ARCHIVO BANORTE FACTURAS POR MES
       private static final String NOMBRE_ARCHIVO_FACTURA ="F_BANORTE_";
       private static final String DESC_CONCEPTO = "FACTURACION GAS NATURAL DE ";
       private static final String FECHA_VECIMIENTO="9999-12-31";
       private static final String CONVENIO_BANCO_FACTURA = "01990";
       
       //CONSTANTES PARA INDICAR ANCHO DE CAMPO DE ARCHIVO BANORTE CLIENTES NUEVOS
       
       private static final int CONVENIO_L = 5;
       private static final int CARGO_L = 1;
       private static final int MUNICIPIO_L = 25;
       private static final int LADA_L = 3;
       private static final int OPERACION_L = 1;
       private static final int ESPACIO_BLANCO_L = 16;
       private static final int ESPACIO_BLANCO1_L = 14;
       private static final int APELLIDO_PATERNO_L = 20;
       private static final int APELLIDO_MATERNO_L = 20;
       private static final int NOMBRES_L = 20;
       private static final int CALLE_L = 24;
       private static final int NUMERO_L = 7;
       private static final int COLONIA_L = 20;
       private static final int CODIGO_POSTAL_L = 5;
       private static final int TELEFONO_L = 7;
       
       //CONSTANTES PARA INDICAR ANCHO DE CAMPO DE ARCHIVO BANORTE FACTURAS POR MES
        private static final int IMPORTE_FACTURA_L = 17;
        private static final int DESC_CONCEPTO_L = 40;
        private static final int FECHA_VECIMIENTO_L = 10;
        private static final int FECHA_VECIMIENTO_FACTURA_L = 10;
        private static final int ESPACIO_BLANCO_FACT_L = 4;
        private static final int ESPACIO_BLANCO_FACTURA_L = 16;
       
             
       private static final char CERO = '0';
       private static final char BLANK = ' ';
       
       // public LayoutBanorteMngr() {
       // }
       
       public static void generaArchivoBanorte(String ruta, List DomiList, Date dNow,
                                                        HttpServletRequest request) throws SCAException, 
                                                                                   IOException, SQLException {
            String validate = null;
           BufferedWriter out = null;
           try {
               try {
                       long maxCadena = BankDomiciliationDAO.LongMaximaCuenta();   
               File file = new File(ruta + NOMBRE_ARCHIVO+Constants.LAYOUT_BANORTE_DATE_FORMAT.format(dNow)+".txt");              
               out = 
                     new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file),
                                             "windows-1252"));
               String saltoLinea = "\r\n";
               StringBuffer sbArchivo = new StringBuffer("");
               AclaracionEdoCtaVO domiTmp = (AclaracionEdoCtaVO)DomiList.get(0);
               int secuencia = 1;

               //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DEL CLIENTE NUEVO---
               for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                   domiTmp = (AclaracionEdoCtaVO)i.next();
                   String referencia = null;
                   referencia = AclaracionesMngr.calcReferencia(String.valueOf(domiTmp.getAccId()), 
                                                                    domiTmp.getLotBlock(),domiTmp.getLotLot(),maxCadena);
                   
                   StringBuffer sbTmp = new StringBuffer("");
                   if (secuencia != 1){
                        sbTmp.append(saltoLinea + referencia);
                   }else{
                        sbTmp.append(referencia);
                   }
                   sbTmp.append(StringUtil.rPad(BLANCO, 
                                                ESPACIO_BLANCO_L, BLANK));
                   sbTmp.append(StringUtil.rPad(CONVENIO_BANCO, 
                                                CONVENIO_L, BLANK));

                   sbTmp.append(StringUtil.rPad(CARGO, 
                                                CARGO_L, BLANK));
                   sbTmp.append(StringUtil.rPad(BLANCO, 
                                                ESPACIO_BLANCO1_L, BLANK));
                   sbTmp.append(StringUtil.rPad(domiTmp.getClnLname1(), APELLIDO_PATERNO_L, BLANK));
                   sbTmp.append(StringUtil.rPad(domiTmp.getClnLname2(), 
                                                APELLIDO_MATERNO_L, BLANK));

                   secuencia++;  //aumentamos en 1 el valor de la secuencia
                   sbTmp.append(StringUtil.rPad(domiTmp.getClnName(), 
                                                NOMBRES_L, BLANK));
                   sbTmp.append(StringUtil.rPad(domiTmp.getLotStreet(), 
                                                CALLE_L, BLANK));
                   sbTmp.append(StringUtil.rPad(String.valueOf(domiTmp.getLotStreetNum()) , 
                                                NUMERO_L, BLANK));
                   sbTmp.append(StringUtil.rPad(domiTmp.getRznName(), 
                                                COLONIA_L, BLANK));
                   sbTmp.append(StringUtil.rPad(MUNICIPIO, 
                                                MUNICIPIO_L, BLANK));
                   sbTmp.append(StringUtil.rPad(String.valueOf(domiTmp.getLotZipCode()), 
                                                CODIGO_POSTAL_L, BLANK));
                   sbTmp.append(StringUtil.rPad(LADA, 
                                                LADA_L, BLANK));
                   sbTmp.append(StringUtil.rPad(domiTmp.getClnTel(), 
                                                TELEFONO_L, BLANK));
                   
                   sbTmp.append(StringUtil.rPad(CODIGO_OPERACION, 
                                                OPERACION_L, 
                                                BLANK));
                  
                   sbArchivo.append(sbTmp);
                   //log.debug(sbTmp.toString());
               }
               log.debug("TERMINAMOS DE ESCRIBIR CICLO DE CLIENTES NUEVOS");
               validate="success";
               // --TERMINA CICLO DE DETALLE--
               out.write(sbArchivo.toString());
               }catch (SQLException ex) {
                 log.info(ex.getMessage());
                   throw new SQLException("ERROR_SQL "+ex.getMessage());
               }  

           } catch (IOException e) {
             log.debug("ERROR EN CREACION DE ARCHIVO -->>"+e.getMessage());
               throw new SCAException(e);
           } finally {
               out.close();
               request.setAttribute("success",validate);
           }
       }
       
       private static final String SQL_LAYOUT = 
           "SELECT A.ACC_ID,C.CLN_LNAME_1,C.CLN_LNAME_2,C.CLN_NAME,        \n" + 
           "      (CTS.STT_EQUIV|| ' '|| L.LOT_STREET) LOT_STREET,NVL(L.LOT_STREET_NUM,0) LOT_STREET_NUM,\n" + 
           "      DECODE(CRZ.RZN_NAME,NULL,'',CRZ.RZN_NAME) RZN_NAME ,NVL(L.LOT_ZIP_CODE,0) LOT_ZIP_CODE,\n" + 
           "      CLN_TEL, L.LOT_BLOCK , L.LOT_LOT \n" + 
           " FROM CLIENTS C, ACCOUNTS A, LOTS L,\n" + 
           "      CAT_RESIDENTIAL_ZONE CRZ,CAT_STREET_TYPES CTS\n" + 
           "WHERE A.CLN_ID = C.CLN_ID\n" + 
           "  AND L.LOT_ID = A.LOT_ID\n" + 
           "  AND CRZ.RZN_ID = L.RZN_ID\n" + 
           "  AND CTS.STT_ID = L.STT_ID\n" + 
           "  AND A.CREATED_DATETIME BETWEEN ? AND ? ";


       public static ArrayList getGenLayoutClients(String fechaIni, String fechaFin) throws SQLException {
           ArrayList lRet = new ArrayList();
           List lParam = new ArrayList();
           lParam.add(new String(fechaIni));
           lParam.add(new String(fechaFin));
           for (Iterator i = 
               DataAccessObject.select(SQL_LAYOUT, lParam, null, 
                                       new ConnectorVO()).iterator();
                i.hasNext(); ) {
                
               lRet.add(AclaracionEdoCtaVO.buildFromDO((HashMap)i.next()));
           }
           return lRet;
       }
       private static final String GENPARAMS_LAYOUT_BANORTE_GENERATE_SQL = 
           "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = '" + 
           Constants.LAYOUT_BANORTE_PATH + "'";
     public static List getLayoutBanGenPath() throws SQLException {
           return DataAccessObject.select(GENPARAMS_LAYOUT_BANORTE_GENERATE_SQL, 
                                          null, new ConnectorVO());
       }
       
       private static final String SQL_LAYOUT_FACTURAS =
       "SELECT ACC_ID, CCC_DATE, MONTH_APPLY, IMPORTE,LOT_LOT, LOT_BLOCK  \n" + 
       "  FROM (SELECT ACC.ACC_ID, CCC.CCC_DUE_DATE CCC_DATE, LOT.LOT_LOT, LOT.LOT_BLOCK,\n" + 
       "               (CASE SUBSTR (CPD.CCC_PERIOD, 5, 6)\n" + 
       "                   WHEN '01'\n" + 
       "                      THEN 'ENERO'\n" + 
       "                   WHEN '02'\n" + 
       "                      THEN 'FEBRERO'\n" + 
       "                   WHEN '03'\n" + 
       "                      THEN 'MARZO'\n" + 
       "                   WHEN '04'\n" + 
       "                      THEN 'ABRIL'\n" + 
       "                   WHEN '05'\n" + 
       "                      THEN 'MAYO'\n" + 
       "                   WHEN '06'\n" + 
       "                      THEN 'JUNIO'\n" + 
       "                   WHEN '07'\n" + 
       "                      THEN 'JULIO'\n" + 
       "                   WHEN '08'\n" + 
       "                      THEN 'AGOSTO'\n" + 
       "                   WHEN '09'\n" + 
       "                      THEN 'SEPTIEMBRE'\n" + 
       "                   WHEN '10'\n" + 
       "                      THEN 'OCTUBRE'\n" + 
       "                   WHEN '11'\n" + 
       "                      THEN 'NOVIEMBRE'\n" + 
       "                   WHEN '12'\n" + 
       "                      THEN 'DICIEMBRE'\n" + 
       "                   ELSE NULL\n" + 
       "                END\n" + 
       "               ) MONTH_APPLY,\n" + 
       "               NVL (INV.SUBTOTAL, 0) + NVL (INV.TAXES, 0) IMPORTE\n" + 
       "          FROM ACCOUNTS ACC INNER JOIN LOTS LOT ON (ACC.LOT_ID = LOT.LOT_ID )\n" + 
       "               INNER JOIN CURRENT_PERIOD CPD ON (LOT.SEC_ID = CPD.SEC_ID AND LOT.SUB_ID = CPD.SUB_ID)\n" + 
       "               INNER JOIN CAT_COMMERCIAL_CALENDAR CCC\n" + 
       "               ON (CCC.SUB_ID = LOT.SUB_ID AND CCC.SEC_ID = LOT.SEC_ID AND CCC.CCC_PERIOD = CPD.CCC_PERIOD)\n" + 
       "               LEFT JOIN\n" + 
       "               (SELECT   M.ACC_ID,\n" + 
       "                         SUM (  (NVL (M.MOV_SUBTOTAL, 0) - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
       "                                 - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
       "                                )\n" + 
       "                              - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
       "                                 * 100\n" + 
       "                                 / (  100\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
       "                                   )\n" + 
       "                                )\n" + 
       "                             ) SUBTOTAL,\n" + 
       "                         SUM (  NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
       "                              + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
       "                              + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
       "                              - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
       "                                 * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
       "                                   )\n" + 
       "                                 / (  100\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
       "                                    + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
       "                                   )\n" + 
       "                                )\n" + 
       "                             ) TAXES\n" + 
       "                    FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID)\n" + 
       "                         INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)\n" + 
       "                         INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID)\n" + 
       "                         INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)\n" + 
       "                         INNER JOIN CURRENT_PERIOD CP ON (L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID)\n" + 
       "                   WHERE 1 = 1 AND M.MOV_APPLY_PERIOD <= CP.CCC_PERIOD AND M.MOVS_ID IN (?, ?)\n" + 
       "                GROUP BY M.ACC_ID) INV ON (ACC.ACC_ID = INV.ACC_ID)\n" + 
       "               LEFT JOIN LECTURES L ON (L.ACC_ID = ACC.ACC_ID AND L.CCAL_ID = CPD.CCC_PERIOD)\n" + 
       "               LEFT JOIN CAT_ANOMALIES CA ON (CA.ANM_ID = L.ANM_ID)\n" + 
       "               INNER JOIN CLIENTS CLT ON (CLT.CLN_ID = ACC.CLN_ID)\n" + 
       "               ) FACTURA_X_MES\n" + 
       " WHERE IMPORTE <> 0";
       public static ArrayList getGenLayoutFactura() throws SQLException {
           ArrayList lRet = new ArrayList();
           List lParams = new ArrayList();
           lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
           lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
           for (Iterator i = 
               DataAccessObject.select(SQL_LAYOUT_FACTURAS,lParams, null, 
                                       new ConnectorVO()).iterator();
                i.hasNext(); ) {
                
               lRet.add(AclaracionEdoCtaVO.buildFromDO((HashMap)i.next()));
           }
           return lRet;
       }
       public static void generaArchivoFacturaxMesBanorte(String ruta, List DomiList, Date dNow,
                                                                         HttpServletRequest request) throws SCAException, 
                                                                                   IOException,  SQLException {
           BufferedWriter out = null;
           String validate=null;
           try {
               File file = new File(ruta + NOMBRE_ARCHIVO_FACTURA+Constants.LAYOUT_BANORTE_DATE_FORMAT.format(dNow)+".txt");              
               out = 
                     new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file),
                                             "windows-1252"));
               String saltoLinea = "\r\n";
               StringBuffer sbArchivo = new StringBuffer("");
               AclaracionEdoCtaVO domiTmp = (AclaracionEdoCtaVO)DomiList.get(0);
               int secuencia = 1;
                try {
                        long maxCadena = BankDomiciliationDAO.LongMaximaCuenta();               
    
                  
                   //---COMIEZA EL CICLO PARA ESCRITURA DE LINEA POR CADA CUENTA DE FACTURAS POR MES---
                   for (Iterator i = DomiList.iterator(); i.hasNext(); ) {
                       domiTmp = (AclaracionEdoCtaVO)i.next();
                       String referencia = null;
                       referencia = AclaracionesMngr.calcReferencia(String.valueOf(domiTmp.getAccId()), 
                                                                        domiTmp.getLotBlock(),domiTmp.getLotLot(),maxCadena);
                       
                       StringBuffer sbTmp = new StringBuffer("");
                       if (secuencia != 1){
                            sbTmp.append(saltoLinea + referencia);
                       }else{
                            sbTmp.append(referencia);
                       }
                       sbTmp.append(StringUtil.rPad(BLANCO, 
                                                    ESPACIO_BLANCO_FACTURA_L, BLANK));
                       sbTmp.append(StringUtil.rPad(CONVENIO_BANCO_FACTURA, 
                                                    CONVENIO_L, BLANK));
    
                       sbTmp.append(StringUtil.lPad(String.valueOf(Math.round(domiTmp.getImporte() * 
                                                                           100)), 
                                                    IMPORTE_FACTURA_L, CERO));
                       sbTmp.append(StringUtil.rPad(DESC_CONCEPTO + domiTmp.getMonthApply(), 
                                                    DESC_CONCEPTO_L, BLANK));
                       sbTmp.append(StringUtil.rPad(FECHA_VECIMIENTO,FECHA_VECIMIENTO_L, BLANK));
                       sbTmp.append(StringUtil.rPad(domiTmp.getCccDate(), 
                                                    FECHA_VECIMIENTO_FACTURA_L, BLANK));
    
                       secuencia++;  //aumentamos en 1 el valor de la secuencia
                       sbTmp.append(StringUtil.rPad(BLANCO, 
                                                    ESPACIO_BLANCO_FACT_L, BLANK));
                      
                       sbArchivo.append(sbTmp);
                       //log.debug(sbTmp.toString());
                   }
                   log.debug("TERMINAMOS DE ESCRIBIR CICLO DE FACTURA POR MES");
                       validate="success";
                   // --TERMINA CICLO DE DETALLE--
                   out.write(sbArchivo.toString());
                   }catch (SQLException ex) {
                     log.info(ex.getMessage());
                       throw new SQLException("ERROR_SQL "+ex.getMessage());
                   }  
    
               } catch (IOException e) {
                 log.debug("ERROR EN CREACION DE ARCHIVO -->>"+e.getMessage());
                   throw new SCAException(e);
               } finally {
                   out.close();
                   request.setAttribute("success",validate);
               }

       }
      
   }
