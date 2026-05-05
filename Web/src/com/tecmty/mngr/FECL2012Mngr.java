package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisInvoiceFoliosVO;
import com.tecmty.util.GenerateDigitalSeal;

import java.io.FileNotFoundException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import oracle.jdbc.OracleCallableStatement;
import oracle.jdbc.OracleTypes;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class FECL2012Mngr {
    /**
     * Clase Facturacion Electronica 2012 Manager
     * Contiene los cambios indicados por el SAT correspondientes al 2012 para la generacion de comprobantes digitales.
     */
    private static Log log = 
        LogFactory.getLog(FECL2012Mngr.class);

    private static final String fCliente =
        //"            MOV_TOTAL,\n" + 
        "select CON_DESCRIPTION,\n" + "            MOV_APPLY_PERIOD,\n" + 
        "            MOV_QUANTITY,\n" + "            MOV_PRICE,\n" + 
        "            MOV_SUBTOTAL,\n" + "            MOVS_DESCRIPTION,\n" + 
        "            ROUND(NVL(NVL(MOV_SUBTOTAL,0),0) +  (NVL(NVL(MOV_SUBTOTAL,0),0) *  ((NVL(MOV_PERCENT_TAX1,0) + NVL(MOV_PERCENT_TAX2,0) + NVL(MOV_PERCENT_TAX3,0))/100)),2) MOV_TOTAL," + 
        "            CLN_ID,\n" + "            nombre,\n" + 
        "            CLN_FISCAL_ADDR,\n" + "            cliente_factura,\n" + 
        "            nombre_factura,\n" + "            direccion_factura, \n" + 
        "            fol_id,\n" + "            INVOICE_DATETIME,\n" + 
        "            invoice_status,\n" + "            invoice_id, \n" + 
        "            unit_description " +
        "      from ( select f.fol_id fol_id,\n" + 
        "                    f.cln_id CLN_ID, \n" + 
        "                    --c.CLN_FISCAL_ADDR CLN_FISCAL_ADDR_bck, \n" + 
        "                    c.cln_fisc_street||' No.'||c.cln_fisc_street_num||decode(c.cln_fisc_int_num, null,'',' Int.'||c.cln_fisc_int_num)||' Col. '||c.cln_fisc_resid_zone||' C.P. '||c.cln_fisc_zip_code||' '||c.cln_fisc_city||', '||c.cln_fisc_state CLN_FISCAL_ADDR,\n" + 
        "                    C.CLN_NAME||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2) nombre,\n" + 
        "                    decode\n" + "                    (\n" + 
        "                     (select cln_invoice_id from his_invoice_folios hifol where hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO')),\n" + 
        "                     NULL,\n" + "                     f.cln_id,\n" + 
        "                     (select cln_invoice_id from his_invoice_folios hifol where hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO'))\n" + 
        "                    ) cliente_factura ,\n" + 
        "                    decode\n" + "                    (\n" + 
        "                     (select cln_invoice_id from his_invoice_folios hifol,CLIENTS c where c.cln_id=hifol.cln_invoice_id and hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO')),\n" + 
        "                     NULL,\n" + 
        "                     C.CLN_NAME||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2),\n" + 
        "                     (select C.CLN_NAME||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2) from his_invoice_folios hifol,CLIENTS c where c.cln_id=hifol.cln_invoice_id and hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO'))\n" + 
        "                    )nombre_factura,\n" + 
        "                    decode\n" + "                    (\n" + 
        "                     (select cln_invoice_id from his_invoice_folios hifol,CLIENTS c where c.cln_id=hifol.cln_invoice_id and hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO')),\n" + 
        "                     NULL,\n" + 
        "                     c.cln_fisc_street||' No.'||c.cln_fisc_street_num||decode(c.cln_fisc_int_num, null,'',' Int.'||c.cln_fisc_int_num)||' Col. '||c.cln_fisc_resid_zone||' C.P. '||c.cln_fisc_zip_code||' '||c.cln_fisc_city||', '||c.cln_fisc_state,\n" + 
        "                     (select c.cln_fisc_street||' No.'||c.cln_fisc_street_num||decode(c.cln_fisc_int_num, null,'',' Int.'||c.cln_fisc_int_num)||' Col. '||c.cln_fisc_resid_zone||' C.P. '||c.cln_fisc_zip_code||' '||c.cln_fisc_city||', '||c.cln_fisc_state from his_invoice_folios hifol,CLIENTS c where c.cln_id=hifol.cln_invoice_id and hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO'))\n" + 
        "                    ) direccion_factura,\n" + 
        "                    --decode(f.CLN_INVOICE_ID,null,c.CLN_FISCAL_ADDR,c1.CLN_FISCAL_ADDR) direccion_factura_bck, \n" + 
        "                   \n" + "                    (\n" + 
        "                    select INVOICE_DATETIME from his_invoice_folios hifol where hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO')\n" + 
        "                    ) INVOICE_DATETIME, \n" + 
        "                    m.mov_total MOV_TOTAL, \n" + 
        "                    cc.CON_DESCRIPTION CON_DESCRIPTION, \n" + 
        "                    cms.MOVS_DESCRIPTION MOVS_DESCRIPTION, \n" + 
        "                    m.MOV_APPLY_PERIOD MOV_APPLY_PERIOD, \n" + 
        "                    m.MOV_QUANTITY MOV_QUANTITY,\n" + 
        "                    m.MOV_PRICE MOV_PRICE, \n" + 
        "                    m.MOV_SUBTOTAL MOV_SUBTOTAL, m.MOV_PERCENT_TAX1, m.MOV_PERCENT_TAX2, m.MOV_PERCENT_TAX3,\n" + 
        "                    (\n" + 
        "                    select INVOICE_STATUS from his_invoice_folios hifol where hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO')\n" + 
        "                    ) invoice_status,\n" + "                    (\n" + 
        "                    select invoice_id  from his_invoice_folios hifol where hifol.fol_id = ? and hifol.INVOICE_STATUS in('POR IMPRIMIR','FACTURADO')\n" + 
        "                    ) invoice_id, \n" + 
        "                    un.unit_description \n" + 
        "               from movements m,\n" + 
        "                    folios f, \n" + 
        "                    clients c, \n" + 
        "                    cat_concepts cc, \n" + 
        "                    cat_mov_status cms\n" + 
        "                    cat_concept_unit un, \n" + 
        "             where (m.fol_id=f.fol_id\n" + 
        "                and c.cln_id=f.cln_id \n" + 
        "                and m.con_id=cc.con_id \n" + 
        "                and m.movs_id=cms.movs_id \n" + 
        "                and un.unit_id = cc.unit_id \n" + 
        "               AND F.FOL_ID = ? \n" + "          ))";

    public static List getFC(DataObject doFilter) throws SQLException {
        // String cadena="";   
        List lRet = new ArrayList();
        List lfilter = new ArrayList();
        HisInvoiceFoliosVO doTmp = (HisInvoiceFoliosVO)doFilter;
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));
        lfilter.add(new Long(doTmp.getFolId()));

        for (Iterator i = 
             DataAccessObject.select(fCliente, lfilter, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceFoliosVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }


    private static final String ffCancelados = 
        "select fol_id, cln_invoice_id, invoice_status, invoice_id from his_invoice_folios where invoice_status='FACTURADO' and fol_id=?";

    public static List getFFC(DataObject doFilter) throws SQLException {
        // String cadena="";   
        List lRet = new ArrayList();
        List lfilter = new ArrayList();
        HisInvoiceFoliosVO doTmp = (HisInvoiceFoliosVO)doFilter;
        lfilter.add(new Long(doTmp.getFolId()));
        for (Iterator i = 
             DataAccessObject.select(ffCancelados, lfilter, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceFoliosVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static final String fFecha = 
        "SELECT TO_CHAR(SYSDATE,'YYYYMMDD') FECHA FROM DUAL";

    public static List getFecha() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(fFecha, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceFoliosVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static void generateComprobanteFiscalDigitalC(long hInvoiceRegs, 
                                                         long folId, 
                                                         long lNumberProcess,
                                                         Date dNow,
                                                         Connection conGlobal) throws SQLException, 
                                                                                      FileNotFoundException,
                                                                                      Exception {
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        String xmlHeader1 = "";
        String xmlHeader2 = "";
        String xmlBody = "";
        String xmlFooter = "";
        String cadenaOriginal = "";
        String cadenaHeader = "";
        String cadenaBody = "";
        String cadenaFooter = "";
        String sDigitalSeal = "";
        String res = "";
        
        //Extraemos la secuencia del folio para el SAT y la informacion general
        List lSeries = GeneracionFacturacionMngr.getFoliosFE("folio", null );
        int lIndex = 0;
        HashMap hmTmp = GeneracionFacturacionMngr.getSeqFolioSAT(lSeries, lIndex, dNow, null);
        long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
        lIndex = ((Integer)hmTmp.get("serieIndex")).intValue();
        
        //Obtiene los parametros generales de la empresa
        HashMap hmParamGen = (HashMap)GeneracionFacturacionMngr.getParametrosGeneracionFactura("folio", null, null).get(0);
        
        //Creacion de XML Facturación
        List lHeaderFooter = getDatosHeaderFooter(folId,conGlobal);
        FacturacionVO voHeFo = new FacturacionVO();
        if(lHeaderFooter.size()>0)
             voHeFo = (FacturacionVO)lHeaderFooter.get(0);
        CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lSeries.get(lIndex);
        voHeFo.setNumberCertificate( doSerie.getNumberCertificate() );
        voHeFo.setSerieName( doSerie.getSerieName() );
        voHeFo.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
        String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
        
        //Comienza con la contruccion
        List lBody = getBodyXMLC(folId, conGlobal);
        xmlHeader1 = FE2012Mngr.getXMLComprobanteNode(voHeFo,formatoFecha,seqFolioSAT, cerString);
        xmlHeader2 = FE2012Mngr.getXMLEmisorReceptorNode(voHeFo,hmParamGen,"ingreso");
        xmlBody = FE2012Mngr.getXMLConceptosNode(lBody);
        xmlFooter = FE2012Mngr.getXMLImpuestosNode(lHeaderFooter);
        cadenaHeader = FE2012Mngr.getCadenaOriginalHeaderString(voHeFo,formatoFecha,hmParamGen,seqFolioSAT,"ingreso");
        cadenaBody = FE2012Mngr.getCadenaOriginalBodyString(lBody);
        cadenaFooter = FE2012Mngr.getCadenaOriginalFooterString(lHeaderFooter); 
        cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter;
        
        sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
        
        res = executeXmlInvoiceProcessC(hInvoiceRegs, xmlHeader1, xmlHeader2, xmlBody, 
                          xmlFooter, cadenaOriginal, sDigitalSeal, folId, 
                          lNumberProcess, conGlobal, seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen);
        if (!"1".equals(res))
            throw new SQLException(res);
    }

    private static final String GET_XML_BODY_CLIENTE = 
        "SELECT \n" + 
        "        to_char(MOV_QUANTITY) MOV_QUANTITY, replace(replace(replace(replace(replace(CONG_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CONG_DESCRIPTION CONG_DESCRIPTION, " +
        "        to_char(MOV_PRICE) MOV_PRICE, to_char(MOV_SUBTOTAL) MOV_SUBTOTAL, unit_description\n" + 
        "  FROM (SELECT   SUM (m.mov_quantity) mov_quantity,\n" + 
        "                 cc.con_description CONG_DESCRIPTION, \n" + 
        "                 m.mov_price mov_price,\n" + 
        "                 SUM (m.mov_subtotal) mov_subtotal, \n" + 
        "                 un.unit_description \n" + 
        "            FROM movements m,\n" + 
        "                 folios f,\n" + 
        "                 clients c,\n" + 
        "                 cat_concepts cc,\n" + 
        "                 his_invoice_folios hif, \n" + 
        "                 cat_concept_unit un \n" + 
        "           WHERE (    m.fol_id = f.fol_id\n" + 
        "                  AND m.fol_id = hif.fol_id\n" + 
        "                  AND c.cln_id = hif.cln_invoice_id\n" + 
        "                  --and c.cln_id=f.cln_invoice_id\n" + 
        "                  AND m.con_id = cc.con_id\n" + 
        "                  AND f.fol_id = hif.fol_id\n" + 
        "                  AND un.unit_id = cc.unit_id\n" + 
        "                  AND hif.invoice_status = ?\n" + 
        "                  AND f.fol_id = ?\n" + 
        "                 )\n" + 
        "        GROUP BY cc.con_description, m.mov_price, un.unit_description)";

    public static List getBodyXMLC(long folId, 
                                     Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        
        List lTmp = DataAccessObject.select(GET_XML_BODY_CLIENTE, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return new ArrayList();
    }

    private static final String SQL_XML_INVOICE_PROCESS_CLIENTE = 
        "BEGIN EXECUTE_XML_INVOICE_SUBSEC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";

    public static String executeXmlInvoiceProcessC(long invoiceId, 
                                                   String xmlHeader1, 
                                                   String xmlHeader2, 
                                                   String xmlBody, 
                                                   String xmlFooter, 
                                                   String originalString, 
                                                   String encryptedString, 
                                                   long folId, 
                                                   long lNumberProcess, 
                                                   Connection con, 
                                                   long seqFolioSAT,
                                                   long lSerieId,
                                                   HashMap hmParamGen) throws SQLException {
        String sRes = "";
        try {
            OracleCallableStatement cs = 
                (OracleCallableStatement)con.prepareCall(SQL_XML_INVOICE_PROCESS_CLIENTE);
            cs.setLong(1, invoiceId);
            cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ));
            cs.setString(3, xmlHeader1);
            cs.setString(4, xmlHeader2);
            cs.setString(5, xmlBody);
            cs.setString(6, xmlFooter);
            cs.setString(7, originalString);
            cs.setString(8, encryptedString);
            cs.setLong(9, folId);
            cs.setLong(10, lNumberProcess);
            cs.setLong(11, 0);
            cs.setString(12, "");
            cs.setLong(13, 0);
            cs.setLong(14, seqFolioSAT);
            cs.setLong(15,lSerieId);
            //cs.registerOutParameter(16, OracleTypes.VARCHAR, "P_RES");
            cs.registerOutParameter(16, OracleTypes.VARCHAR);
            cs.execute();
            sRes = cs.getString(16);
            log.debug("sRes->" + sRes);
            cs.close();

        } catch (SQLException e) {
            throw e;
        }
        return sRes;
    }

    private static final String GET_DATOS_HEADERFOOTER =
        "WITH DATOS AS\n" + 
        "(\n" + 
        "    SELECT \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC, \n" + 
        "        replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,   \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE,   \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE  CLN_FISC_ZIP_CODE    \n" + 
        "      FROM folios f,\n" + 
        "           clients c,\n" + 
        "           his_invoice_folios hif\n" + 
        "     WHERE  1=1\n" + 
        "            AND c.cln_id = hif.cln_invoice_id\n" + 
        "            AND f.fol_id = hif.fol_id\n" + 
        "            AND hif.invoice_status = ?\n" + 
        "            AND f.fol_id = ?                \n" + 
        "), SUBTOTAL AS\n" + 
        "(\n" + 
        "    SELECT TRIM (TO_CHAR (SUM (NVL (summov_subtotal, 0)), '99999990.00')) SUMSUBTOTAL\n" + 
        "      FROM (SELECT NVL (SUM (NVL (m.mov_subtotal, 0)), 0) summov_subtotal\n" + 
        "              FROM movements m,\n" + 
        "                   folios f,\n" + 
        "                   clients c,\n" + 
        "                   cat_concepts cc,\n" + 
        "                   his_invoice_folios hif\n" + 
        "             WHERE (    m.fol_id = f.fol_id\n" + 
        "                    AND m.fol_id = hif.fol_id\n" + 
        "                    AND c.cln_id = hif.cln_invoice_id\n" + 
        "                    --AND c.cln_id=f.cln_invoice_id\n" + 
        "                    AND m.con_id = cc.con_id\n" + 
        "                    AND f.fol_id = hif.fol_id\n" + 
        "                    AND hif.invoice_status = ?\n" + 
        "                    AND f.fol_id = ?\n" + 
        "                   )\n" + 
        "            ) \n" + 
        "), TOTAL AS                                                              \n" + 
        "(                                                             \n" + 
        "    SELECT TRIM (TO_CHAR (ROUND (SUM (NVL (total, 0)), 2), '99999990.00')) TOTAL\n" + 
        "      FROM (SELECT     NVL (SUM (NVL (m.mov_subtotal, 0)), 0)\n" + 
        "                     + (  NVL (SUM (NVL (m.mov_subtotal, 0)), 0)\n" + 
        "                        * (  (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                              + NVL (m.mov_percent_tax2, 0)\n" + 
        "                              + NVL (m.mov_percent_tax3, 0)\n" + 
        "                             )\n" + 
        "                           / 100\n" + 
        "                          )\n" + 
        "                       ) total\n" + 
        "                FROM movements m,\n" + 
        "                     folios f,\n" + 
        "                     clients c,\n" + 
        "                     cat_concepts cc,\n" + 
        "                     his_invoice_folios hif\n" + 
        "               WHERE (    m.fol_id = f.fol_id\n" + 
        "                      AND m.fol_id = hif.fol_id\n" + 
        "                      AND c.cln_id = hif.cln_invoice_id\n" + 
        "                      --and c.cln_id=f.cln_invoice_id\n" + 
        "                      AND m.con_id = cc.con_id\n" + 
        "                      AND f.fol_id = hif.fol_id\n" + 
        "                      AND hif.invoice_status = ?\n" + 
        "                      AND f.fol_id = ?\n" + 
        "                     )\n" + 
        "            GROUP BY m.mov_percent_tax1, m.mov_percent_tax2, m.mov_percent_tax3)\n" + 
        "), TAXES AS\n" + 
        "(\n" + 
        "    SELECT  TRIM (TO_CHAR (ROUND (NVL (taxes, 0), 2), '99999990.00')) taxes, \n" + 
        "        TRIM(TO_CHAR(ROUND((NVL(PERCENT_TAX,0)),2),'99999990.00')) PERC_TAX\n" + 
        "      FROM ((SELECT SUM (NVL (taxes, 0)) taxes, PERCENT_TAX\n" + 
        "               FROM (\n" + 
        "                       SELECT   (  NVL (SUM (NVL (m.mov_subtotal, 0)), 0)\n" + 
        "                               * (  (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                                     + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                     + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                    )\n" + 
        "                                  / 100\n" + 
        "                                 )\n" + 
        "                              ) taxes, m.mov_percent_tax1 PERCENT_TAX\n" + 
        "                         FROM movements m,\n" + 
        "                              folios f,\n" + 
        "                              clients c,\n" + 
        "                              cat_concepts cc,\n" + 
        "                              his_invoice_folios hif\n" + 
        "                        WHERE (    m.fol_id = f.fol_id\n" + 
        "                               AND m.fol_id = hif.fol_id\n" + 
        "                               AND c.cln_id = hif.cln_invoice_id\n" + 
        "                               --and c.cln_id=f.cln_invoice_id\n" + 
        "                               AND m.con_id = cc.con_id\n" + 
        "                               AND f.fol_id = hif.fol_id\n" + 
        "                               AND hif.invoice_status = ?\n" + 
        "                               AND f.fol_id = ?\n" + 
        "                              )\n" + 
        "                     GROUP BY m.mov_percent_tax1,\n" + 
        "                              m.mov_percent_tax2,\n" + 
        "                              m.mov_percent_tax3\n" + 
        "                   )\n" + 
        "                 GROUP BY PERCENT_TAX\n" + 
        "                ))\n" + 
        ")\n" + 
        "SELECT  DATOS.CLN_RFC, DATOS.CLN_NAME, DATOS.CLN_FISC_STREET, DATOS.CLN_FISC_STREET_NUM, DATOS.CLN_FISC_INT_NUM, \n" + 
        "        DATOS.CLN_FISC_RESID_ZONE, DATOS.CLN_FISC_CITY, DATOS.CLN_FISC_STATE, DATOS.CLN_FISC_ZIP_CODE, \n" + 
        "        SUBTOTAL.SUMSUBTOTAL SUBTOTAL, TOTAL.TOTAL, TAXES.TAXES, TAXES.PERC_TAX PERC_TAXES\n" + 
        "FROM DATOS, SUBTOTAL, TOTAL, TAXES";

    /**
     * Funcion que obtiene los datos a utilizarse en Header y Footer del XML
     * 
     * @param folId     Folio a filtrar
     * @param conGlobal Conexion a utilizar en la consulta
     * @return
     * @throws SQLException
     */
    public static List getDatosHeaderFooter(long folId, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        
        List lTmp = DataAccessObject.select(GET_DATOS_HEADERFOOTER, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }        
            return lRet;
        } else
            return new ArrayList();
    }
}