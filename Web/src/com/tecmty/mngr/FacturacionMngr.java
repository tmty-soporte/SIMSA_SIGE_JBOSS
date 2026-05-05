package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DeliveryRangeDO;
import com.tecmty.db.bean.DeliveryRoutesDO;
import com.tecmty.db.bean.HisInvoiceCanceledDO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.HisInvoiceVO;
import com.tecmty.db.bean.HisInvoiceXMLDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PendingInvoiceDO;
import com.tecmty.db.bean.RoutesRangeDO;
import com.tecmty.db.bean.RutasDO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.db.dao.CfdiControlStatusDAO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.DeliveryRoutesDAO;
import com.tecmty.db.dao.HisInvoiceCanceledDAO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PendingInvoiceDAO;
import com.tecmty.db.dao.RutasDAO;
import com.tecmty.mariadb.MariaConnectorVO;
import com.tecmty.mariadb.bean.LectureDO;
import com.tecmty.mariadb.dao.LecturesDAO;

import com.tecmty.util.AESEncryption;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Mail;
import com.tecmty.util.RouteComboBean;
import com.tecmty.util.StringUtil;
import com.tecmty.util.XML;
import com.tecmty.util.xmlDefinition.DatosLectura;
import com.tecmty.util.MailSender;
import com.tecmty.util.QRCode;
import com.tecmty.util.Mail;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.text.DecimalFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


import java.util.Random;
import java.util.concurrent.TimeoutException;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.jdom.Document;
import org.jdom.Element;
import org.jdom.output.Format;
import org.jdom.output.XMLOutputter;


public class FacturacionMngr {
    private static Log log = LogFactory.getLog(FacturacionMngr.class);
    
    private static final String SQL_SELECT_PDA = 
        "SELECT  A.ACC_AVERAGE_CONSUMPTION,R.RDR_ID," +
        "(SELECT rte_description FROM CAT_RATES WHERE rte_id = a.rte_id)tipo_contrato," +
        "(SELECT NAME||' '||lastname1||' '||lastname2 FROM CAT_USERS WHERE user_id = (SELECT user_id FROM READERS WHERE rdr_id = R.RDR_ID)) lecturista," +
        "L.LOT_CITY,L.LOT_STREET,L.LOT_STREET_NUM||' '||L.LOT_INT_NUM LOT_STREET_NUM, R.RZN_NAME, L.LOT_BLOCK, A.CAC_ID, A.ACC_ID CUENTA, LPAD(L.SUB_ID,2,'0') || '-' ||   " + 
        "LPAD(L.SEC_ID,2,'0') || '-' || LPAD(L.LOT_BLOCK,4,'0') || '-' || LPAD(L.LOT_LOT,3,'0') || '-' ||   " + 
        "LPAD(L.LOT_FRACTION,2,'0') LOCALIZACION,L.SUB_ID,L.SEC_ID, C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME NOMBRE_CLIENTE,   " + 
        "LA.LECT_DATE, NVL(LA.LECT_LECTURE,0)LECT_LECTURE, NVL(LA.LECT_CONSUMPTION,0)LECT_CONSUMPTION, A.MET_ID " +
        "FROM (SELECT LEVEL LEVEL2,ROUTES.RDR_ID,ROUTES.ACC_ID,   " + 
        "ROUTES.ACC_ID_NEXT_ROUTE FROM ROUTES WHERE ROUTES.SUB_ID=? AND ROUTES.ROUTE_ID= ? AND ROUTES.SUBROUTE_ID = ? START WITH   " + 
        "ROUTES.ACC_ID IS NULL CONNECT BY ROUTES.ACC_ID = PRIOR ROUTES.ACC_ID_NEXT_ROUTE) R   " + 
        "INNER JOIN ACCOUNTS A ON (R.ACC_ID = A.ACC_ID AND A.CAC_ID NOT IN (?,?))   " + 
        "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)   " + 
        "LEFT JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID)   " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE R ON (R.RZN_ID = L.RZN_ID)   " + 
        "/*LEFT JOIN (SELECT   ACC_ID, MAX (CCAL_ID) MAX_CCAL_ID FROM LECTURES GROUP BY ACC_ID)CCAL ON (CCAL.ACC_ID = A.ACC_ID)   " + 
        "LEFT JOIN LECTURES LA ON (LA.ACC_ID = A.ACC_ID AND LA.CCAL_ID = CCAL.MAX_CCAL_ID)*/ " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID) " +
        "LEFT  JOIN LECTURES LA  ON (LA.ACC_ID = A.ACC_ID AND LA.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM')) " +
        "ORDER BY LEVEL2 ";
    
    private static final String SQL_SELECT_PDA_XML = 
        "SELECT  A.ACC_AVERAGE_CONSUMPTION,R.RDR_ID," +
        "(SELECT rte_description FROM CAT_RATES WHERE rte_id = a.rte_id)tipo_contrato," +
        "(SELECT (rte_percent_consumption/100)rte_percent_consumption FROM CAT_RATES where rte_id = a.rte_id)rte_percent_consumption," +
        "(SELECT NAME||' '||lastname1||' '||lastname2 FROM CAT_USERS WHERE user_id = (SELECT user_id FROM READERS WHERE rdr_id = R.RDR_ID)) lecturista," +
        "L.LOT_CITY,L.LOT_STREET,L.LOT_STREET_NUM||' '||L.LOT_INT_NUM LOT_STREET_NUM, R.RZN_NAME, L.LOT_BLOCK, A.CAC_ID, A.ACC_ID CUENTA, LPAD(L.SUB_ID,2,'0') || '-' ||   " + 
        "LPAD(L.SEC_ID,2,'0') || '-' || LPAD(L.LOT_BLOCK,4,'0') || '-' || LPAD(L.LOT_LOT,3,'0') || '-' ||   " + 
        "LPAD(L.LOT_FRACTION,2,'0') LOCALIZACION,L.SUB_ID,L.SEC_ID, C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME NOMBRE_CLIENTE,   " + 
        "LA.LECT_DATE, NVL(LA.LECT_LECTURE,0)LECT_LECTURE, NVL(LA.LECT_CONSUMPTION,0)LECT_CONSUMPTION, A.MET_ID, " +
        "CASE WHEN WO.WO_TYPE = ? THEN 'CORTAR' ELSE '' END CORTE, " +
        "CASE WHEN WO.WO_TYPE = ? THEN 'RECONECTAR' ELSE '' END RECONEXION, " + 
        "WO.WO_ID " +
        "FROM (SELECT LEVEL LEVEL2,ROUTES.RDR_ID,ROUTES.ACC_ID,   " + 
        "ROUTES.ACC_ID_NEXT_ROUTE FROM ROUTES WHERE ROUTES.SUB_ID=? AND ROUTES.ROUTE_ID= ? AND ROUTES.SUBROUTE_ID = ? START WITH   " + 
        "ROUTES.ACC_ID IS NULL CONNECT BY ROUTES.ACC_ID = PRIOR ROUTES.ACC_ID_NEXT_ROUTE) R   " + 
        "INNER JOIN ACCOUNTS A ON (R.ACC_ID = A.ACC_ID AND A.CAC_ID NOT IN (?))   " + //FIXME se quito un ? porque no se excliran las congeladas 
        "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)   " + 
        "LEFT JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID)   " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE R ON (R.RZN_ID = L.RZN_ID)   " + 
        "/*LEFT JOIN (SELECT   ACC_ID, MAX (CCAL_ID) MAX_CCAL_ID FROM LECTURES GROUP BY ACC_ID)CCAL ON (CCAL.ACC_ID = A.ACC_ID)   " + 
        "LEFT JOIN LECTURES LA ON (LA.ACC_ID = A.ACC_ID AND LA.CCAL_ID = CCAL.MAX_CCAL_ID)*/ " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID) " +
        "LEFT  JOIN LECTURES LA  ON (LA.ACC_ID = A.ACC_ID AND LA.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM')) " +
        "LEFT JOIN WORK_ORDER WO " + 
        "ON ( A.ACC_ID = WO.ACC_ID AND WO.WO_TYPE IN (?,?) AND (WO_STATUS = ? OR (WO_STATUS = ? AND WO_PDA = ?) ) ) " +
        "ORDER BY LEVEL2  ";

    private static final String SQL_TO_MARIADB = "\n" + 
    "SELECT   A.ACC_ID CUENTA,\n" + 
    "         LYL.LECT_CONSUMPTION LAST_YEAR_CONSUMPTION, \n" + 
    "         lyl.lect_consumption - lyl.lect_consumption * rte_percent_consumption / 100 CONSUMO_BAJO,\n" + 
    "         lyl.lect_consumption + lyl.lect_consumption * rte_percent_consumption / 100 CONSUMO_ALTO,\n" + 
    "         LA.LECT_LECTURE LAST_LECTURE, R.RDR_ID, A.MBR_ID,\n" + 
    "         CR.RTE_DESCRIPTION TIPO_CONTRATO,\n" + 
    "         (CR.RTE_PERCENT_CONSUMPTION / 100) RTE_PERCENT_CONSUMPTION,\n" + 
    "         (SELECT NAME || ' ' || LASTNAME1 || ' ' || LASTNAME2\n" + 
    "            FROM CAT_USERS\n" + 
    "           WHERE USER_ID = (SELECT USER_ID\n" + 
    "                              FROM READERS\n" + 
    "                             WHERE RDR_ID = R.RDR_ID)) LECTURISTA, L.LOT_CITY, L.LOT_STREET,\n" + 
    "         L.LOT_STREET_NUM LOT_STREET_NUM, L.LOT_INT_NUM LOT_STREET_NUM_INT, R.RZN_NAME, L.LOT_BLOCK,\n" + 
    "         A.CAC_ID, A.ACC_STATUS STATUS, L.LOT_ZIP_CODE ZIP_CODE,\n" + 
    "            LPAD (L.SUB_ID, 2, '0')\n" + 
    "         || '-'\n" + 
    "         || LPAD (L.SEC_ID, 2, '0')\n" + 
    "         || '-'\n" + 
    "         || LPAD (L.LOT_BLOCK, 4, '0')\n" + 
    "         || '-'\n" + 
    "         || LPAD (L.LOT_LOT, 3, '0')\n" + 
    "         || '-'\n" + 
    "         || LPAD (L.LOT_FRACTION, 2, '0') LOCALIZACION,\n" + 
    "         L.SUB_ID, L.SEC_ID,\n" + 
    "            NVL2 (C.CLN_LNAME_1, C.CLN_LNAME_1 || ' ', NULL)\n" + 
    "         || NVL2 (C.CLN_LNAME_2, C.CLN_LNAME_2 || ' ', NULL)\n" + 
    "         || C.CLN_NAME NOMBRE_CLIENTE,\n" + 
    "         LA.LECT_DATE, NVL (LA.LECT_LECTURE, 0) LECT_LECTURE, LA.ANM_ID ANOMALIA, ' ' LECT_COM,\n" + 
    "         LA.LECT_LECTURE LECTURE, LA.ANM_INFO_1_ID INFO, LA.LECT_STATUS, CP.CCC_PERIOD,\n" + 
    "         NVL (LA.LECT_CONSUMPTION, 0) LECT_CONSUMPTION, A.MET_ID,\n" + 
    "         CASE\n" + 
    "            WHEN WO.WO_TYPE = ? \n" + 
    "               THEN 'CORTAR'\n" + 
    "            ELSE ''\n" + 
    "         END CORTE, CASE\n" + 
    "            WHEN WO.WO_TYPE = ? \n" + 
    "               THEN 'RECONECTAR'\n" + 
    "            ELSE ''\n" + 
    "         END RECONEXION, WO.WO_ID\n" + 
    "    FROM (SELECT     LEVEL LEVEL2, ROUTES.RDR_ID, ROUTES.ACC_ID, ROUTES.ACC_ID_NEXT_ROUTE\n" + 
    "                FROM ROUTES\n" + 
    "               WHERE ROUTES.SUB_ID = ? AND ROUTES.ROUTE_ID = ? AND ROUTES.SUBROUTE_ID = ? \n" + 
    "          START WITH ROUTES.ACC_ID IS NULL\n" + 
    "          CONNECT BY ROUTES.ACC_ID = PRIOR ROUTES.ACC_ID_NEXT_ROUTE) R\n" + 
    "         INNER JOIN ACCOUNTS A ON (R.ACC_ID = A.ACC_ID AND A.CAC_ID NOT IN (?))\n" + 
    "         INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)\n" + 
    "         LEFT JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID)\n" + 
    "         LEFT JOIN CAT_RESIDENTIAL_ZONE R ON (R.RZN_ID = L.RZN_ID)\n" + 
    "         INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID)\n" + 
    "         LEFT JOIN LECTURES LA\n" + 
    "         ON (    LA.ACC_ID = A.ACC_ID\n" + 
    "             AND LA.CCAL_ID = TO_CHAR (ADD_MONTHS (TO_DATE (CP.CCC_PERIOD, 'YYYYMM'), -1), 'YYYYMM')\n" + 
    "            )\n" + 
    "         LEFT JOIN LECTURES LYL\n" + 
    "         ON (    LYL.ACC_ID = A.ACC_ID\n" + 
    "             AND LYL.CCAL_ID = TO_CHAR (ADD_MONTHS (TO_DATE (CP.CCC_PERIOD, 'YYYYMM'), -12), 'YYYYMM')\n" + 
    "            )\n" + 
    "         LEFT JOIN WORK_ORDER WO\n" + 
    "         ON (    A.ACC_ID = WO.ACC_ID\n" + 
    "             AND WO.WO_TYPE IN (?, ?)\n" + 
    "             AND (WO_STATUS = ? OR (WO_STATUS = ? AND WO_PDA = ?))\n" + 
    "            )\n" + 
    "         INNER JOIN CAT_RATES CR ON( CR.RTE_ID = A.RTE_ID )\n" + 
    "ORDER BY LEVEL2";
        
    private static final char BLANK = ' ';
    //la ruta es lo mismo que el sector, subruta es lo de una pda o lecturista

    public static void writeRuta(long subsistema, long ruta, 
                                 long subruta) throws SQLException {
        Connection con = null;
        PrintWriter out = null;
        PreparedStatement stmt = null;
        String rutaString = Long.toString(ruta);
        String subRutaString = Long.toString(subruta);
        if (rutaString.length() != 2)
            rutaString = "0" + rutaString;
        if (subRutaString.length() != 2)
            subRutaString = "0" + subRutaString;
        ResultSet rset = null;
        try {
            List regs = getParameters();
            HashMap map;
            map = (HashMap)regs.get(0);
            String path = (String)map.get("VALUE");
            File file = 
                new File(path + "R" + Long.toString(subsistema) + rutaString + 
                         subRutaString + ".txt");
            out = new PrintWriter(new BufferedWriter(new FileWriter(file)));
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            stmt = con.prepareStatement(SQL_SELECT_PDA);

            stmt.setLong(3, subsistema);
            stmt.setLong(4, ruta);
            stmt.setLong(5, subruta);
            rset = stmt.executeQuery();

            int folio_lec = 0;
            long count = 0;
            String saltoLinea = "";
            StringBuffer sbTmp = new StringBuffer("");
            while (rset.next()) {
                String subId = rset.getString("SUB_ID");
                String secId = rset.getString("SEC_ID");

                if (Long.parseLong(subId) == subsistema && 
                    Long.parseLong(secId) == ruta) {
                    //con este if validamos que en realidad las cuentas a generar rutas pertenescan al subsistema-sector sobre el cual se esta operando
                    if (count > 0)
                        saltoLinea = "\r\n";
                    sbTmp.append(saltoLinea + 
                                 StringUtil.rPad(rset.getString("LOT_STREET"), 
                                                 50, BLANK));
                    sbTmp.append(StringUtil.rPad("", 90, BLANK));
                    sbTmp.append(StringUtil.rPad(rset.getString("RZN_NAME"), 
                                                 50, BLANK));
                    sbTmp.append(StringUtil.lPad(rset.getString("LOT_BLOCK"), 
                                                 3, BLANK));
                    String sTmp = "";
                    if (rset.getInt("CAC_ID") == 
                        Constants.CAC_ID_CUENTAS_CONGELADAS || 
                        rset.getInt("CAC_ID") == 
                        Constants.CAC_ID_CUENTAS_DE_ORDEN)
                        sTmp = "CONGE";
                    sbTmp.append(StringUtil.rPad(sTmp, 7, BLANK));
                    sbTmp.append(StringUtil.rPad(rset.getString("CUENTA"), 10, 
                                                 BLANK));
                    sbTmp.append(StringUtil.rPad(rset.getString("LOCALIZACION"), 
                                                 15, BLANK));
                    sbTmp.append(StringUtil.rPad(rset.getString("NOMBRE_CLIENTE"), 
                                                 50, BLANK));
                    sbTmp.append(StringUtil.rPad("", 22, BLANK));
                    sTmp = "";
                    if (rset.getDate("LECT_DATE") != null)
                        sTmp = 
Constants.SORIANA_DATE_FORMAT.format(rset.getDate("LECT_DATE"));
                    sbTmp.append(StringUtil.rPad(sTmp, 10, BLANK));
                    sTmp = Integer.toString(++folio_lec);
                    sbTmp.append(StringUtil.rPad(sTmp, 10, BLANK));
                    sbTmp.append(StringUtil.rPad(rset.getString("MET_ID"), 15, 
                                                 BLANK));
                    sbTmp.append(StringUtil.lPad("0", 20, BLANK));
                    sbTmp.append(StringUtil.lPad(Integer.toString(rset.getInt("LECT_LECTURE")), 
                                                 8, BLANK));
                    int iTmp = rset.getInt("LECT_CONSUMPTION") / 2;
                    if (iTmp < 20)
                        iTmp = 0;
                    sbTmp.append(StringUtil.lPad(Integer.toString(iTmp), 8, 
                                                 BLANK));
                    iTmp = rset.getInt("LECT_CONSUMPTION") * 2;
                    if (iTmp < 15)
                        iTmp = 15;
                    sbTmp.append(StringUtil.lPad(Integer.toString(iTmp), 8, 
                                                 BLANK));
                    sbTmp.append("1       0 5        1");

                    count++;
                }
            }
            out.println(sbTmp.toString());
        } catch (SQLException e) {
            throw e;
        } catch (IOException e) {
            e.getMessage();
        } finally {
            out.close();
        }
    }
    
    public static void writeRutaXML(long subsistema, long ruta, 
                                 long subruta) throws SQLException {
        Connection con = null;
        PreparedStatement stmt = null;
        String subsistemaString = Long.toString(subsistema);
        String rutaString = Long.toString(ruta);
        String subRutaString = Long.toString(subruta);
        if (subsistemaString.length() != 2)
            subsistemaString = "0" + subsistemaString;
        if (rutaString.length() != 2)
            rutaString = "0" + rutaString;
        if (subRutaString.length() != 2)
            subRutaString = "0" + subRutaString;
        ResultSet rset = null;
        XMLOutputter out=new XMLOutputter(Format.getPrettyFormat());
        try {
            List regs = getParameters();
            HashMap map;
            map = (HashMap)regs.get(0);
            String path = (String)map.get("VALUE");
            FileOutputStream file = new FileOutputStream(path + "R" + subsistemaString + rutaString + 
                         subRutaString + ".xml");
            con = 
    DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            stmt = con.prepareStatement(SQL_SELECT_PDA_XML);
            stmt.setLong(1, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(2, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setLong(3, subsistema);
            stmt.setLong(4, ruta);
            stmt.setLong(5, subruta);
            //stmt.setLong(6,Constants.CAC_ID_CUENTAS_CONGELADAS);
            stmt.setLong(6,Constants.CAC_ID_CUENTAS_DE_ORDEN);
            stmt.setLong(7, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(8, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setString(9, Constants.POR_IMPRIMIR);
            stmt.setString(10, Constants.EN_CAMPO );
            stmt.setString(11, Constants.EN_PDA);
            rset = stmt.executeQuery();
            Element eRaiz = new Element("main"); 
            DatosLectura tags = new DatosLectura();
            //Variable que almacena los Id's de Orden de Trabajo que serán actualizados.
            String sUpdate = "";
            List lParams = new ArrayList();
            double avgConsumption, percentConsumption,altoConsumo,bajoConsumo;
            while (rset.next()) {
                Element data =new Element("DATA_RECORD");
                Element subId = new Element(tags.tagSub());
                subId.setText(rset.getString("SUB_ID") != null && rset.getString("SUB_ID").trim().length() > 0 ? rset.getString("SUB_ID") : "-");
                Element secId = new Element(tags.tagSec());
                secId.setText(rset.getString("SEC_ID") != null && rset.getString("SEC_ID").trim().length() > 0 ? rset.getString("SEC_ID") :"-");
                Element cuenta = new Element(tags.tagCuenta());
                cuenta.setText(rset.getString("CUENTA") != null && rset.getString("CUENTA").trim().length() > 0 ? rset.getString("CUENTA") : "-");
                Element numMedidor = new Element(tags.tagNumMedidor());
                numMedidor.setText(rset.getString("MET_ID") != null && rset.getString("MET_ID").trim().length() > 0 ? rset.getString("MET_ID") : "-");
                Element calle = new Element(tags.tagCalle());
                calle.setText(rset.getString("LOT_STREET") != null && rset.getString("LOT_STREET").trim().length() > 0 ? rset.getString("LOT_STREET") : "-");
                Element numero = new Element(tags.tagNumero());
                numero.setText(rset.getString("LOT_STREET_NUM") != null && rset.getString("LOT_STREET_NUM").trim().length() > 0 ? rset.getString("LOT_STREET_NUM") : "-");
                Element colonia = new Element(tags.tagColonia());
                colonia.setText(rset.getString("RZN_NAME") != null && rset.getString("RZN_NAME").trim().length() > 0 ? rset.getString("RZN_NAME") : "-");
                Element lecturistaId = new Element(tags.tagLecturistaId());
                lecturistaId.setText(rset.getString("RDR_ID") != null && rset.getString("RDR_ID").trim().length() > 0 ? rset.getString("RDR_ID") : "0");
                Element lecturista = new Element(tags.tagLecturista());
                lecturista.setText(rset.getString("LECTURISTA") != null && rset.getString("LECTURISTA").trim().length() > 0 ? rset.getString("LECTURISTA") : "-");
                Element municipio = new Element(tags.tagMunicipio());
                municipio.setText(rset.getString("LOT_CITY") != null && rset.getString("LOT_CITY").trim().length() > 0 ? rset.getString("LOT_CITY") : "-");
                Element lectAnterior = new Element(tags.tagLecturaAnterior());
                lectAnterior.setText(rset.getString("LECT_LECTURE") != null && rset.getString("LECT_LECTURE").trim().length() > 0 ? rset.getString("LECT_LECTURE") : "0");
                Element nombreCliente = new Element(tags.tagNombreCliente());
                nombreCliente.setText(rset.getString("NOMBRE_CLIENTE") != null && rset.getString("NOMBRE_CLIENTE").trim().length() > 0 ? rset.getString("NOMBRE_CLIENTE") : "-");
                Element consumoPromedio = new Element(tags.tagConsumoPromedio());
                consumoPromedio.setText(rset.getString("ACC_AVERAGE_CONSUMPTION") != null && rset.getString("ACC_AVERAGE_CONSUMPTION").trim().length() > 0 ? rset.getString("ACC_AVERAGE_CONSUMPTION") : "0");
                Element tipoContrato = new Element(tags.tagTipoContrato());
                tipoContrato.setText(rset.getString("TIPO_CONTRATO") != null && rset.getString("TIPO_CONTRATO").trim().length() > 0 ? rset.getString("TIPO_CONTRATO") : "-");
                //FIXME Añadir CORTE y RECONEXION
                Element corte = new Element(tags.tagCorte());
                corte.setText(rset.getString("CORTE") != null && rset.getString("CORTE").trim().length() > 0 ? rset.getString("CORTE") : "-");
                Element reconexion  = new Element(tags.tagReconexion());
                reconexion.setText(rset.getString("RECONEXION") != null && rset.getString("RECONEXION").trim().length() > 0 ? rset.getString("RECONEXION") : "-");
                Element woId  = new Element(tags.tagWo());
                woId.setText(rset.getString("WO_ID") != null && rset.getString("WO_ID").trim().length() > 0 ? rset.getString("WO_ID") : "0");
                //SE OBTIENE LOS VALORES DE RANGOS DEL CONSUMO ALTO Y BAJO DE ACUERDO A CADA CUENTA
                               //EL CAMPO PERCENTCONSUMPTION YA TRAE EL VALOR DIVIDIDO SOBRE 100 EN EL QUERY PARA CONVERTIRLO EN PORCIENTO
                avgConsumption = Double.parseDouble(rset.getString("ACC_AVERAGE_CONSUMPTION") != null && rset.getString("ACC_AVERAGE_CONSUMPTION").trim().length() > 0 ? rset.getString("ACC_AVERAGE_CONSUMPTION") : "0");
                percentConsumption = Double.parseDouble(rset.getString("RTE_PERCENT_CONSUMPTION") != null && rset.getString("RTE_PERCENT_CONSUMPTION").trim().length() > 0 ? rset.getString("RTE_PERCENT_CONSUMPTION") : "0");
                altoConsumo = avgConsumption + (avgConsumption * percentConsumption);
                bajoConsumo = avgConsumption - (avgConsumption * percentConsumption);
                               
                Element consumoAlto = new Element(tags.tagConsumoAlto());
                consumoAlto.setText(String.valueOf(altoConsumo));
                Element consumoBajo = new Element(tags.tagConsumoBajo());
                consumoBajo.setText(String.valueOf(bajoConsumo));
                               
                data.addContent(subId).addContent(secId).addContent(cuenta).addContent(numMedidor).addContent(calle).addContent(numero).addContent(colonia).addContent(lecturistaId).addContent(lecturista).addContent(municipio).addContent(lectAnterior).addContent(nombreCliente).addContent(consumoPromedio).addContent(tipoContrato).addContent(corte).addContent(reconexion).addContent(woId).addContent(consumoAlto).addContent(consumoBajo);
                eRaiz.addContent(data); 
                    
                //Agrega los id's de Orden de Trabajo
                if(rset.getString("WO_ID")!=null){
                    if(!sUpdate.equals(""))
                        sUpdate += ", ";
                    sUpdate += "?";
                    lParams.add(rset.getString("WO_ID"));
                }
            }
            
            //Update de Ordenes de trabajo. Les pone el status EN CAMPO
            if(lParams.size() > 0){
                lParams.add(0, Constants.EN_PDA);
                lParams.add(0, Constants.EN_CAMPO);
                String sSQL = UPDATE_WO_PDA + "WHERE WO_ID IN ( " + sUpdate + " ) ";
                DataAccessObject.executeUpdate(sSQL,lParams,con,new ConnectorVO());
            }
            
            Document docNuevo = new Document();
            docNuevo.addContent(eRaiz);
            out.output(docNuevo,file);
            file.flush();
            file.close();
            
            con.commit();

        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException f) {
                log.error(f.getMessage());
            }
            throw e;
        } catch (IOException e) {
            try {
                con.rollback();
            } catch (SQLException f) {
                log.error(f.getMessage());
            }
            e.getMessage();
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
                throw e;
            }
        }
    }
    
    public static void transferRutaToMariaDB(long subsistema, long ruta, 
                                 long subruta, String key) throws SQLException {
        Connection con = null;
        DecimalFormat format = new DecimalFormat();
        PreparedStatement stmt = null;
        String subsistemaString = Long.toString(subsistema);
        String rutaString = Long.toString(ruta);
        String subRutaString = Long.toString(subruta);
        String periodo = ConstantsMngr.getCurrentPeriod(subsistemaString,rutaString);
        if (subsistemaString.length() != 2)
            subsistemaString = "0" + subsistemaString;
        if (rutaString.length() != 2)
            rutaString = "0" + rutaString;
        if (subRutaString.length() != 2)
            subRutaString = "0" + subRutaString;
        ResultSet rset = null;
        try {
            List regs = getParameters();
            HashMap map;
            map = (HashMap)regs.get(0);
            String mariaDBUrl =ConstantsMngr.getGeneralParameter("MARIADB_URL");
            MariaConnectorVO params = new MariaConnectorVO();
            ConnectorVO params2 = new ConnectorVO();
            log.debug("Conectando a maria DB "+params.getUrlStr()+ " "+params.getDoSchema()+ " "
            +params.getPassword()+ " "+params.getDataSourceName()+ " "+params.getDataSourceConnection()+ " "+params.getDriver());
            con = DBConnector.getConnection(mariaDBUrl, 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());
            log.debug("Conectando a Oracle "+params2.getUrl_Str()+ " "+params2.getDoSchema()+ " "
            +params2.getPassword()+ " "+params2.getDataSourceName()+ " "+params2.getDataSourceConnection()+ " "+params2.getDriver());
            Connection con2 = 
            DBConnector.getConnection(params2.getUrl_Str(),
                                                          params2.getDoSchema(), 
                                                          params2.getPassword(), 
                                                          params2.getDataSourceName(), 
                                                          params2.getDataSourceConnection(), 
                                                          params2.getDriver());
            log.debug("SQL "+ SQL_TO_MARIADB);
            stmt = con2.prepareStatement(SQL_TO_MARIADB);
            stmt.setLong(1, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(2, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setLong(3, subsistema);
            stmt.setLong(4, ruta);
            stmt.setLong(5, subruta);
            //stmt.setLong(6,Constants.CAC_ID_CUENTAS_CONGELADAS);
            stmt.setLong(6,Constants.CAC_ID_CUENTAS_DE_ORDEN);
            stmt.setLong(7, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(8, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setString(9, Constants.POR_IMPRIMIR);
            stmt.setString(10, Constants.EN_CAMPO );
            stmt.setString(11, Constants.EN_PDA);
            log.debug("ejecutando query");
            rset = stmt.executeQuery();
            LectureDO doFilter=new LectureDO();
            doFilter.setSecId(ruta);
            doFilter.setSubId(subsistema);
            doFilter.setSubrId(subruta);
            doFilter.setPeriodo(periodo);
            LecturesDAO.delete(doFilter,con);
            double lastYearConsumption, percentConsumption, altoConsumo, bajoConsumo;
            format.applyPattern("#.####");
            int i=1;
            log.debug("antes de while");
            while (rset.next()) {
                log.debug("Inside de while");
                com.tecmty.mariadb.bean.AccountsDO account=new com.tecmty.mariadb.bean.AccountsDO();
                account.setCalle(rset.getString("LOT_STREET")!=null?rset.getString("LOT_STREET"):" ");
                account.setColonia(rset.getString("RZN_NAME")!=null?rset.getString("RZN_NAME"):" ");
                account.setCuentaId(Long.parseLong(rset.getString("CUENTA")!=null?rset.getString("CUENTA"):"0"));
                account.setMunicipio(rset.getString("LOT_CITY")!=null?rset.getString("LOT_CITY"):" ");
                account.setLoc(rset.getString("LOCALIZACION")!=null?rset.getString("LOCALIZACION"):" ");
                account.setNombreCliente(rset.getString("NOMBRE_CLIENTE")!=null?rset.getString("NOMBRE_CLIENTE"):" ");
                account.setNumero(rset.getString("LOT_STREET_NUM")!=null?rset.getString("LOT_STREET_NUM"):" ");
                account.setNumeroInt(rset.getString("LOT_STREET_NUM_INT")!=null?rset.getString("LOT_STREET_NUM_INT"):" ");
                account.setNumMedidor(rset.getString("MET_ID")!=null?rset.getString("MET_ID"):"-");
                account.setStatus(rset.getString("STATUS")!=null?rset.getString("STATUS"):" ");
                account.setZipCode(rset.getString("ZIP_CODE")!=null?rset.getString("ZIP_CODE"):" ");

                LectureDO lecture = new LectureDO();
                lastYearConsumption = Double.parseDouble(rset.getString("LAST_YEAR_CONSUMPTION") != null ? rset.getString("LAST_YEAR_CONSUMPTION") : "0");
                percentConsumption = Double.parseDouble(rset.getString("RTE_PERCENT_CONSUMPTION") != null ? rset.getString("RTE_PERCENT_CONSUMPTION") : "0");
                if (percentConsumption > 0) {
                    altoConsumo = Double.parseDouble(format.format(lastYearConsumption + (lastYearConsumption * percentConsumption)));
                    bajoConsumo = Double.parseDouble(format.format(lastYearConsumption - (lastYearConsumption * percentConsumption)));
                } else {
                    altoConsumo = 0;
                    bajoConsumo = 0;
                }
                lecture.setAnomalia(Long.parseLong(rset.getString("ANOMALIA")!=null?rset.getString("ANOMALIA"):"0"));
                lecture.setMbrId(Long.parseLong(rset.getString("MBR_ID")!=null?rset.getString("MBR_ID"):"0"));
                lecture.setClaveInfoId(Long.parseLong(rset.getString("INFO")!=null?rset.getString("INFO"):"0"));
                lecture.setComentarios(rset.getString("LECT_COM")!=null?rset.getString("LECT_COM"):" ");
                AESEncryption.encryptDG(""+altoConsumo,key);
                lecture.setConsumoAlto(AESEncryption.getEncryptedString());
                AESEncryption.encryptDG(""+bajoConsumo,key);
                lecture.setConsumoBajo(AESEncryption.getEncryptedString());
                AESEncryption.encryptDG(""+lastYearConsumption,key);
                lecture.setConsumoPromedio(AESEncryption.getEncryptedString());
                lecture.setCorte(rset.getString("CORTE")!=null?rset.getString("CORTE"):"0");
                lecture.setCuentaId(Long.parseLong(rset.getString("CUENTA")!=null?rset.getString("CUENTA"):"0"));
                /*lecture.setGPSLatitud(Long.parseLong(rset.getString("GPS_LAT")!=null?rset.getString("GPS_LAT"):"0"));
                lecture.setGPSLongitud(Long.parseLong(rset.getString("GPS_LON")!=null?rset.getString("GPS_LON"):"0"));*/
                lecture.setLectura(0);
                AESEncryption.encryptDG((rset.getString("LAST_LECTURE")!=null?rset.getString("LAST_LECTURE"):"0"),key);
                log.info(AESEncryption.getEncryptedString());
                lecture.setLecturaAnterior(AESEncryption.getEncryptedString());
                lecture.setLecuristaId(Long.parseLong(rset.getString("RDR_ID")!=null?rset.getString("RDR_ID"):"0"));
                lecture.setModifiedStatus(rset.getString("LECT_STATUS")!=null?rset.getString("LECT_STATUS"):" ");
                lecture.setPeriodo(rset.getString("CCC_PERIOD")!=null?rset.getString("CCC_PERIOD"):" ");
                log.info(rset.getString("RECONEXION"));
                lecture.setReconexion(rset.getString("RECONEXION")!=null?rset.getString("RECONEXION"):" ");
                lecture.setSecId(ruta);
                lecture.setOrder(Long.parseLong(String.valueOf(i)));
                lecture.setSubId(subsistema);
                lecture.setSubrId(subruta);
                lecture.setTipoContrato(rset.getString("TIPO_CONTRATO")!=null?rset.getString("TIPO_CONTRATO"):" ");
                lecture.setWO(Long.parseLong(rset.getString("WO_ID")!=null?rset.getString("WO_ID"):"0"));
                
                com.tecmty.mariadb.dao.AccountsDAO.replace(account,con);
                LecturesDAO.insert(lecture, con);
                i++;
            }
            con.commit();

        } catch (SQLException e) {
            try {
                log.error("error " + e.getMessage() , e);
                con.rollback();
            } catch (SQLException f) {
                log.error(f.getMessage());
            }
            throw e;
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
                throw e;
            }
        }
    }
    
    private static final String UPDATE_WO_PDA =
        "UPDATE WORK_ORDER SET WO_STATUS = ?, WO_PDA = ? ";

    // FIXME --------------------------------------------------------------------------------------------------------------------------------------------------------------- 
    //COMENTAR EL SQL_SELECT_ARCHIVES QUE ESTE ACTIVO Y DESCOMENTAR ESTE SI REQUIEREN MOSTRAR CON AMARILLO EL SUB-SEC QUE LE FALTEN CUENTAS EN SU RUTA

    /* private static String SQL_SELECT_ARCHIVES =
        "SELECT A.SUB_ID,A.ROUTE_ID,A.SUBROUTE_ID,A.NO_CUENTAS,A.LECTURISTA,A.RANGO, NVL(B.FALTAN,0) FALTAN   " +
        "FROM   " + "    (  " + "     SELECT   " +
        "     RUT.SUB_ID,RUT.ROUTE_ID,RUT.SUBROUTE_ID,COUNT (RUT.ACC_ID) NO_CUENTAS,CU.NAME||' '||CU.LASTNAME1||' '||CU.LASTNAME2 LECTURISTA,  " +
        "     MIN (RUT.ACC_ID) KEEP (DENSE_RANK FIRST ORDER BY RUT.ORDER_COL) ||' - '|| MIN (RUT.ACC_ID)    KEEP (DENSE_RANK LAST ORDER BY RUT.ORDER_COL) RANGO,  " +
        "     MIN (RUT.ORDER_COL) KEEP (DENSE_RANK FIRST ORDER BY RUT.ORDER_COL) ORDER_COL_FIRST,  " +
        "     MAX (RUT.ORDER_COL) KEEP (DENSE_RANK LAST ORDER BY RUT.ORDER_COL) ORDER_COL_LAST   " +
        "     FROM   " + "         (" +
        "          SELECT  ROWNUM ORDER_COL, ACC_ID,ROUTE_ID, SUBROUTE_ID,SUB_ID,RDR_ID    " +
        "          FROM ROUTES   " + "	     WHERE ACC_ID IS NOT NULL" +
        "          START WITH ROUTES.ACC_ID IS NULL   " +
        "          CONNECT BY ROUTES.ACC_ID = PRIOR ROUTES.ACC_ID_NEXT_ROUTE   " +
        "          ) RUT   " +
        "	INNER JOIN READERS    RD ON (RUT.RDR_ID = RD.RDR_ID) " +
        "     INNER JOIN CAT_USERS  CU ON (CU.USER_ID = RD.USER_ID)   " +
        "     GROUP BY RUT.SUB_ID,RUT.ROUTE_ID,RUT.SUBROUTE_ID,CU.NAME||' '||CU.LASTNAME1||' '||CU.LASTNAME2   " +
        "     ) A   " + "LEFT JOIN   " + "         (  " +
        "          SELECT SUB_ID, SEC_ID, COUNT(*) FALTAN   " +
        "          FROM   " + "          	(  " +
        "          	 SELECT ACC.ACC_ID, SUB_ID, SEC_ID   " +
        "          	 FROM ACCOUNTS ACC   " +
        "          	 INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID)   " +
        "          	 WHERE ACC_STATUS = ? AND ACC.CAC_ID NOT IN (?,?)   " +
        "          	 MINUS   " +
        "          	 SELECT NVL(ACC_ID,ACC_ID_NEXT_ROUTE) ACC_ID, SUB_ID, ROUTE_ID   " +
        "              FROM ROUTES   " + "          	)  " +
        "             GROUP BY SUB_ID, SEC_ID   " +
        "          ) B ON ( A.SUB_ID=B.SUB_ID AND A.ROUTE_ID = B.SEC_ID )   " +
        "WHERE 1=1 ";*/
    //-------------------------------------------------------------------------------------- FIXME HACER ESTO HARA MAS LENTA LA BUSQUEDA

    private static String SQL_SELECT_ARCHIVES = 
        "SELECT A.SUB_ID,A.ROUTE_ID,A.SUBROUTE_ID,A.NO_CUENTAS,A.LECTURISTA,RANGO " + 
        "        FROM       (     SELECT   " + 
        "             RUT.SUB_ID,RUT.ROUTE_ID,RUT.SUBROUTE_ID,COUNT (RUT.ACC_ID) NO_CUENTAS,CU.NAME||' '||CU.LASTNAME1||' '||CU.LASTNAME2 LECTURISTA,  " + 
        "             MIN (RUT.ACC_ID) KEEP (DENSE_RANK FIRST ORDER BY RUT.ORDER_COL) ||' - '|| MIN (RUT.ACC_ID)   " + 
        "               KEEP (DENSE_RANK LAST ORDER BY RUT.ORDER_COL) RANGO,  " + 
        "             MIN (RUT.ORDER_COL) KEEP (DENSE_RANK FIRST ORDER BY RUT.ORDER_COL) ORDER_COL_FIRST, " + 
        "             MAX (RUT.ORDER_COL) KEEP (DENSE_RANK LAST ORDER BY RUT.ORDER_COL) ORDER_COL_LAST  " + 
        "             FROM           ( " + 
        "                  SELECT  ROWNUM ORDER_COL, ACC_ID,ROUTE_ID, SUBROUTE_ID,SUB_ID,RDR_ID   " + 
        "                  FROM ROUTES        WHERE ACC_ID IS NOT NULL " + 
        "                  START WITH ROUTES.ACC_ID IS NULL   " + 
        "                  CONNECT BY ROUTES.ACC_ID = PRIOR ROUTES.ACC_ID_NEXT_ROUTE  " + 
        "                  ) RUT  " + 
        "               INNER JOIN READERS    RD ON (RUT.RDR_ID = RD.RDR_ID) " + 
        "             INNER JOIN CAT_USERS  CU ON (CU.USER_ID = RD.USER_ID)  " + 
        "             GROUP BY RUT.SUB_ID,RUT.ROUTE_ID,RUT.SUBROUTE_ID,CU.NAME||' '||CU.LASTNAME1||' '||CU.LASTNAME2  " + 
        "             ) A" + "        WHERE 1=1  ";


    /**Este Metodo recibe un objeto de tipo RutasVO y un List de parametros, aqui se arma completamente el query
     * y luego es enviado como parametro junto con el List para ejecutar la consulta.
     * 
     * @param doFilter Es un objeto de tipo RutaVO que tiene los identificadores de las columnas para armar filtro.
     * @return
     * @throws com.tecmty.SCAException
     */
    public static List getArchivesRoutes(RutasVO doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        /*  lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));*/ // FIXME DESCOMENTAR ESTO SI REQUIEREN MOSTRAR CON AMARILLO EL SUB-SEC QUE LE FALTEN CUENTAS EN SU RUTA
        String sSQL = SQL_SELECT_ARCHIVES;

        if (doFilter.getSubRouteId() > 0) {
            sSQL += "AND A.SUBROUTE_ID = ? ";
            lParams.add(new Long(doFilter.getSubRouteId()));
        }
        if (doFilter.getRouteId() > 0) {
            sSQL += "AND A.ROUTE_ID = ? ";
            lParams.add(new Long(doFilter.getRouteId()));
        }
        if (doFilter.getSubId() > 0) {
            sSQL += "AND A.SUB_ID = ? ";
            lParams.add(new Long(doFilter.getSubId()));
        }

        sSQL += "order by SUB_ID,ROUTE_ID,SUBROUTE_ID ";
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(RutasVO.buildFromVO(hmTmp));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    private static String SQL_REIMPRESION = 
        "SELECT HM.ACC_ID,HM.INVOICE_PERIOD MOV_APPLY_PERIOD,SUM(HM.MOV_TOTAL-HM.MOV_AMOUNT_PAID) MOV_TOTAL, HI.SUB_ID, HI.SEC_ID " + 
        "FROM   HIS_MOVEMENTS HM " + 
        "INNER JOIN HIS_INVOICE HI ON (HI.ACC_ID = HM.ACC_ID AND HI.CCC_PERIOD = HM.INVOICE_PERIOD) " + 
        "WHERE 1=1 " +
        "AND HM.CANCELED IS NULL ";

    private static String SQL_ORDER_REIMPRESION = 
        "GROUP BY HM.ACC_ID , HM.INVOICE_PERIOD, HI.SUB_ID, HI.SEC_ID " + 
        "ORDER BY HM.INVOICE_PERIOD DESC ";


    /**Este Metodo recibe un objeto de tipo MovementsDO y un List de parametros, aqui se arma completamente el query
     * y luego es enviado como parametro junto con el List para ejecutar la consulta.
     * 
     * @param doFilter Es un objeto de tipo MovementsDO que tiene los identificadores de las columnas para armar filtro.
     * @return
     * @throws com.tecmty.SCAException
     */
    public static List facturasReimpresion(MovementsVO doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = SQL_REIMPRESION;

        if (doFilter.getAccId() > 0) {
            sSQL += "AND HM.ACC_ID = ? ";
            lParams.add(new Long(doFilter.getAccId()));
        }

        if (doFilter.getInvoicePeriod() != null) {
            sSQL += "AND HM.INVOICE_PERIOD = ? ";
            lParams.add(doFilter.getInvoicePeriod());
        }

        sSQL += SQL_ORDER_REIMPRESION;
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(MovementsVO.buildFromDO(hmTmp));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    private static String SQL_LAST_REIMPRESION = 
        /*"SELECT A.ACC_ID, A.CCC_PERIOD, A.TOTAL, B.LECTURA_ANTERIOR, B.LECTURA_ACTUAL   " + 
        "FROM  " + 
        "( " + 
        "    SELECT HM.ACC_ID,HM.INVOICE_PERIOD CCC_PERIOD,SUM(HM.MOV_TOTAL-HM.MOV_AMOUNT_PAID) TOTAL   " + 
        "    FROM   HIS_MOVEMENTS HM   " + 
        "    INNER JOIN HIS_INVOICE HI ON (HI.ACC_ID = HM.ACC_ID AND HI.CCC_PERIOD = HM.INVOICE_PERIOD)   " + 
        "    WHERE 1=1  " + 
        "    AND HM.ACC_ID = ?  " + 
        "    AND HM.INVOICE_PERIOD = ? " +
        "    AND HM.CANCELED IS NULL " + 
        "    GROUP BY HM.ACC_ID , HM.INVOICE_PERIOD   " + 
        "    ORDER BY HM.INVOICE_PERIOD DESC  " + 
        ") A, " + 
        "( " + 
        "    SELECT L1.ACC_ID, L2.LECT_LECTURE LECTURA_ANTERIOR, L1.LECT_LECTURE LECTURA_ACTUAL " + 
        "      FROM LECTURES L1, " + 
        "           LECTURES L2 " + 
        "     WHERE 1=1 " + 
        "       AND L1.ACC_ID = ? " + 
        "       AND L1.ACC_ID = L2.ACC_ID " + 
        "       AND L2.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(?,'yyyymm'),-1),'YYYYMM') " + 
        "       AND L1.CCAL_ID = ? " + 
        ") B " + 
        "WHERE 1=1 " + 
        "AND A.ACC_ID = B.ACC_ID";*/
        
        /*"        SELECT A.ACC_ID, A.CCC_PERIOD, A.TOTAL, B.LECTURA_ANTERIOR, B.LECTURA_ACTUAL, B.ANM_ID, B.MIC_EXECUTION_DATE,\n" + 
        "        B.ACC_AVERAGE_CONSUMPTION, B.LECT_DATE, B.LECT_DATE_2    \n" + 
        "        FROM   \n" + 
        "        (  \n" + 
        "            SELECT HM.ACC_ID,HM.INVOICE_PERIOD CCC_PERIOD,SUM(HM.MOV_TOTAL-HM.MOV_AMOUNT_PAID) TOTAL    \n" + 
        "            FROM   HIS_MOVEMENTS HM    \n" + 
        "            INNER JOIN HIS_INVOICE HI ON (HI.ACC_ID = HM.ACC_ID AND HI.CCC_PERIOD = HM.INVOICE_PERIOD)    \n" + 
        "            WHERE 1=1   \n" + 
        "            AND HM.ACC_ID = ?   \n" + 
        "            AND HM.INVOICE_PERIOD = ? \n" + 
        "            AND HM.CANCELED IS NULL  " +
        "            AND HM.APPLY_INVOICE_ID = ? \n" + 
        "            GROUP BY HM.ACC_ID , HM.INVOICE_PERIOD    \n" + 
        "            ORDER BY HM.INVOICE_PERIOD DESC   \n" + 
        "        ) A,  \n" + 
        "        (  \n" + 
        "            SELECT L1.ACC_ID, \n" + 
        "                   DECODE(MIC.MIC_LECTURE_METER_INS,NULL,L2.LECT_LECTURE,MIC.MIC_LECTURE_METER_INS) LECTURA_ANTERIOR, \n" + 
        "                   L1.LECT_LECTURE LECTURA_ACTUAL, L1.ANM_ID, MIC.MIC_EXECUTION_DATE,\n" + 
        "                   (SELECT ACC_AVERAGE_CONSUMPTION FROM ACCOUNTS WHERE ACC_ID = L1.ACC_ID) ACC_AVERAGE_CONSUMPTION,\n" + 
        "                   TO_DATE(TO_CHAR(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE,\n" + 
        "                   TO_DATE(TO_CHAR((SELECT LIM_INF_ANT FROM PREVIOUS_PERIOD WHERE SUB_ID = L1.SUB_ID AND SEC_ID = L1.SEC_ID),'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE_2\n" + 
        "              FROM LECTURES L1,  \n" + 
        "                   LECTURES L2,  \n" + 
        "                   MICRO_MED MIC,\n" + 
        "                   CURRENT_PERIOD CP,\n" + 
        "                   (\n" + 
        "                    SELECT MAX(MIC_ID)MIC_ID,MAX(MIC_EXECUTION_DATE),ACC_ID FROM MICRO_MED M INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID)   \n" + 
        "                    WHERE CJ.JOB_ID IN (?,?) AND MIC_STATUS = ? GROUP BY ACC_ID   \n" + 
        "                   )MM\n" + 
        "             WHERE 1=1  \n" + 
        "               AND L1.ACC_ID = ?  \n" + 
        "               AND L1.ACC_ID = L2.ACC_ID  \n" + 
        "               AND L2.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(?,'yyyymm'),-1),'YYYYMM')  \n" + 
        "               AND L1.CCAL_ID = ?\n" + 
        "               AND (CP.SUB_ID = L1.SUB_ID AND CP.SEC_ID = L1.SEC_ID)\n" + 
        "               AND L1.ACC_ID = MM.ACC_ID(+)\n" + 
        "               AND MIC.MIC_ID(+) = MM.MIC_ID      \n" + 
        "        ) B  \n" + 
        "        WHERE 1=1  \n" + 
        "        AND A.ACC_ID = B.ACC_ID";*/


    "        SELECT B.ACC_ID, B.CCC_PERIOD, NVL(A.TOTAL, 0) TOTAL, B.LECTURA_ANTERIOR, B.LECTURA_ACTUAL, B.ANM_ID, B.MIC_EXECUTION_DATE,\n" + 
    "        B.ACC_AVERAGE_CONSUMPTION, B.LECT_DATE, B.LECT_DATE_2    \n" + 
    "        FROM   \n" + 
    "        (  \n" + 
    "            SELECT HI.ACC_ID, HI.CCC_PERIOD, \n" + 
    "                       (\n" + 
    "                        SELECT NVL(SUM(HM.MOV_TOTAL-HM.MOV_AMOUNT_PAID),0) TOTAL     \n" + 
    "                        FROM   HIS_MOVEMENTS HM     \n" + 
    "                        WHERE 1=1    \n" + 
    "                        AND HM.ACC_ID = HI.ACC_ID    \n" + 
    "                        AND HM.INVOICE_PERIOD = HI.CCC_PERIOD\n" + 
    "                        AND HM.CANCELED IS NULL \n" + 
    "                        AND HM.APPLY_INVOICE_ID = HI.INVOICE_ID  \n" + 
    "                      ) TOTAL\n" + 
    "                FROM HIS_INVOICE HI\n" + 
    "               WHERE HI.ACC_ID = ?\n" + 
    "                 AND HI.INVOICE_ID = ?  " + 
    "        ) A,  \n" + 
    "        (  \n" + 
    "            SELECT L1.ACC_ID, l1.ccal_id CCC_PERIOD, \n" + 
    "                   DECODE(MIC.MIC_LECTURE_METER_INS,NULL,L2.LECT_LECTURE,MIC.MIC_LECTURE_METER_INS) LECTURA_ANTERIOR, \n" + 
    "                   L1.LECT_LECTURE LECTURA_ACTUAL, L1.ANM_ID, MIC.MIC_EXECUTION_DATE,\n" + 
    "                   (SELECT ACC_AVERAGE_CONSUMPTION FROM ACCOUNTS WHERE ACC_ID = L1.ACC_ID) ACC_AVERAGE_CONSUMPTION,\n" + 
    "                   TO_DATE(TO_CHAR(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE,\n" + 
    "                   TO_DATE(TO_CHAR((SELECT LIM_INF_ANT FROM PREVIOUS_PERIOD WHERE SUB_ID = L1.SUB_ID AND SEC_ID = L1.SEC_ID),'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE_2\n" + 
    "              FROM LECTURES L1,  \n" + 
    "                   LECTURES L2,  \n" + 
    "                   MICRO_MED MIC,\n" + 
    "                   CURRENT_PERIOD CP,\n" + 
    "                   (\n" + 
    "                    SELECT MAX(MIC_ID)MIC_ID,MAX(MIC_EXECUTION_DATE) MIC_EXECUTION_DATE,ACC_ID FROM MICRO_MED M INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID)   \n" + 
    "                    WHERE CJ.JOB_ID IN (?,?,?) AND MIC_STATUS = ?    \n" + 
    "                            AND MIC_EXECUTION_DATE \n" + 
    "                            BETWEEN \n" + 
    "                            (\n" + 
    "                             SELECT PP.LIM_INF_ANT FROM ACCOUNTS A, LOTS L, PREVIOUS_PERIOD PP\n" + 
    "                             WHERE \n" + 
    "                             A.LOT_ID = L.LOT_ID\n" + 
    "                             AND (L.SUB_ID=PP.SUB_ID AND L.SEC_ID = PP.SEC_ID)\n" + 
    "                             AND A.ACC_ID = ?\n" + 
    "                            ) \n" + 
    "                            AND\n" + 
    "                            (\n" + 
    "                             SELECT PP.LIM_SUP_ANT FROM ACCOUNTS A, LOTS L, PREVIOUS_PERIOD PP\n" + 
    "                             WHERE \n" + 
    "                             A.LOT_ID = L.LOT_ID\n" + 
    "                             AND (L.SUB_ID=PP.SUB_ID AND L.SEC_ID = PP.SEC_ID)\n" + 
    "                             AND A.ACC_ID = ?\n" + 
    "                            ) \n" + 
    "                            GROUP BY ACC_ID"+
    "                   )MM\n" + 
    "             WHERE 1=1  \n" + 
    "               AND L1.ACC_ID = ?  \n" + 
    "               AND L1.ACC_ID = L2.ACC_ID (+)  \n" + 
    "               AND L2.CCAL_ID (+) = TO_CHAR(ADD_MONTHS(TO_DATE(?,'yyyymm'),-1),'YYYYMM')  \n" + 
    "               AND L1.CCAL_ID = ?\n" + 
    "               AND (CP.SUB_ID = L1.SUB_ID AND CP.SEC_ID = L1.SEC_ID)\n" + 
    "               AND L1.ACC_ID = MM.ACC_ID(+)\n" + 
    "               AND MIC.MIC_ID(+) = MM.MIC_ID      \n" + 
    "        ) B  \n" + 
    "        WHERE 1=1  \n" + 
    "        AND A.ACC_ID (+) = B.ACC_ID";
        

    /**
     * Funcion que obtiene la informacion de la ultima factura, aqui se arma completamente el query
     * y luego es enviado como parametro junto con el List para ejecutar la consulta.
     * 
     * @autor Miguel Aguilar
     * @param accId Numero de cuenta a filtrar
     * @param cccPeriod Periodo a filtrar
     * @return
     * @throws com.tecmty.SCAException
     */
    public static List facturasLastReimpresion(String accId, String cccPeriod, String invoiceId) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = SQL_LAST_REIMPRESION;
        lParams.add(accId);
        lParams.add(invoiceId);
        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        lParams.add(new Long(Constants.JOBID_CAMBIO_MED));
        lParams.add(new Long(Constants.JOBID_REINSTALA_MED));
        lParams.add(new String(Constants.TERMINADA));
        lParams.add(accId);
        lParams.add(accId);
        lParams.add(accId);
        lParams.add(cccPeriod);
        lParams.add(cccPeriod);
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                HisInvoiceVO voTmp = (HisInvoiceVO)HisInvoiceVO.buildFromDO(hmTmp);
                voTmp.setInvoiceId(Long.parseLong(invoiceId));
                lRet.add(voTmp);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    private static final String UPDATE_CANCEL_HIS_MOVEMENTS =
        "UPDATE HIS_MOVEMENTS SET CANCELED = 1" + 
        "WHERE INVOICE_ID = ?";
        
    
    private static final String UPDATE_NAME_INVOICE =
        "UPDATE HIS_INVOICE_X_XML SET XML_NAME = ? WHERE INVOICE_ID = ?";

    /**
     * Función que elimina la factura y los movimientos. Alamcena la factura en la tabla de facturas canceladas.
     * 
     * @autor Miguel Aguilar
     * @param invoiceId     numero de factura a cancelar
     * @param userId        usuario que cancela
     * @param dNow          fecha en que se cancela
     * @param con           conexión de la transacción
     * @throws SQLException Excepción
     */
    public static List borraFactura(String invoiceId, String userId, String sPrefijo, Date dNow, Connection con)throws Exception{
        
        List lRet=new ArrayList();
        HisInvoiceDO doTmp = new HisInvoiceDO();
        doTmp.setInvoiceId(Long.parseLong(invoiceId) );
        
        //Busca la Factura a eliminar
        HisInvoiceDO invoiceDO = (HisInvoiceDO)HisInvoiceDAO.select(doTmp, null,con).get(0);
        
        //Elimina la factura
        HisInvoiceDAO.delete(doTmp, con);
        //Inserta el registro de la factura en Facturas Canceladas
        HisInvoiceCanceledDO invCanDO = new HisInvoiceCanceledDO();
        invCanDO.setAccId(invoiceDO.getAccId());
        invCanDO.setAccDiameter(invoiceDO.getAccDiameter());
        invCanDO.setCacId(invoiceDO.getCacId());
        invCanDO.setClnId(invoiceDO.getClnId());
        invCanDO.setCutDate(invoiceDO.getCutDate());
        invCanDO.setDomiciliation(invoiceDO.getDomiciliation());
        invCanDO.setDueDate(invoiceDO.getDueDate());
        invCanDO.setDueMonths(invoiceDO.getDueMonths());
        invCanDO.setInvoiceId(invoiceDO.getInvoiceId());
        invCanDO.setLegal(invoiceDO.getLegal());
        invCanDO.setLocalization(invoiceDO.getLocalization());
        invCanDO.setLotId(invoiceDO.getLotId());
        invCanDO.setMetId(invoiceDO.getMetId());
        invCanDO.setPeriod(invoiceDO.getPeriod());
        //sRet[0] = invoiceDO.getPeriod();
        invCanDO.setProBalanceAmount(invoiceDO.getProBalanceAmount());
        invCanDO.setProBalanceApplied(invoiceDO.getProBalanceApplied());
        invCanDO.setRteId(invoiceDO.getRteId());
        invCanDO.setSubId(invoiceDO.getSubId());
        //sRet[1] = String.valueOf( invoiceDO.getSubId() );
        invCanDO.setSecId(invoiceDO.getSecId());
        //sRet[2] = String.valueOf( invoiceDO.getSecId() );
        invCanDO.setTacId(invoiceDO.getTacId());
        invCanDO.setCancellationUser(userId);
        invCanDO.setCancellationDate(dNow);
        
        
        //Se inserta el registro de factura pendiente
        PendingInvoiceDO doInvPend = new PendingInvoiceDO();
        doInvPend.setAccId( invoiceDO.getAccId() );
        doInvPend.setCccPeriod( invoiceDO.getPeriod() );
        doInvPend.setSubId( invoiceDO.getSubId()  );
        doInvPend.setSecId( invoiceDO.getSecId()  );
        doInvPend.setCancellationDate( dNow );
        doInvPend.setCancellationUser( userId  );
        PendingInvoiceDAO.insert(doInvPend, con);
        
        //Elimina los movements asignados a esa factura
        MovementsDO movTmp = new MovementsDO();
        movTmp.setInvoiceId(Long.parseLong(invoiceId));
        MovementsDAO.delete(movTmp, con);
        //Asigna el valor cancelado a los HIS_MOVEMENTS
        List lParams = new ArrayList();
        lParams.add(invoiceId);
        int i = DataAccessObject.executeUpdate(UPDATE_CANCEL_HIS_MOVEMENTS, lParams, con, new ConnectorVO());
        log.debug("His_Movs cancelados: " + i);
        
        
        //Actializa nombre de factura a cancelado
        //busco factura a actualizar
         HisInvoiceXMLDO doTmp1 = new HisInvoiceXMLDO();
         doTmp1.setInvoiceId(Long.parseLong(invoiceId) );///TASK Pasrlo al Select
        HisInvoiceXMLDO invoice = (HisInvoiceXMLDO)HisInvoiceXMLDAO.select(doTmp1, null,con).get(0);
        //armo el nombre
        String perio=invoiceDO.getPeriod();
        String cuenta=Long.toString(invoiceDO.getAccId());
        String fol=invoice.getFolio();
        //String fol=String.valueOf(invoice.getFolio());
        String oldName = sPrefijo + perio + "_" + StringUtil.lPad("000000",cuenta);
        String newName = oldName + "_" + fol + "_C.xml";
        oldName += ".xml";
        
        //actualizo nombre
        List params = new ArrayList();
        params.add(newName);
        params.add(invoiceId);
        int j = DataAccessObject.executeUpdate(UPDATE_NAME_INVOICE, params, con, new ConnectorVO());
        log.debug("Nombre xml: " + j);
        
        //Cancela el folio con el SAT  --SE COMENTA EL LLAMADO A TIMBRE DE CANCELACIÓN
       /* HashMap hmCancelaCFDI = CFDI2013Mngr.generateCancelledCFDI(Long.parseLong( invoiceId) , con,"INVOICE");
        if(((String)hmCancelaCFDI.get("CANCELADO")).equals("NO")){
            String sMessage = "CFDIERROR Error al Cancelar el CFDI: ";
            if( !((String)hmCancelaCFDI.get("ESTATUSUUID")).equals("") )
                sMessage += hmCancelaCFDI.get("ESTATUSUUID");
            else
                sMessage += hmCancelaCFDI.get("XML");
            throw new Exception(sMessage);
        }*/
        
        //TODO Se almacena el XML respuesta de cancelacion
       /* invCanDO.setXmlResponse((String)hmCancelaCFDI.get("XML"));*/
        HisInvoiceCanceledDAO.insert(invCanDO, con);
        //XML obTmp = new XML(oldName,(String)hmCancelaCFDI.get("XML"));
        XML obTmp = new XML(oldName,"");
        obTmp.setNuevoNombre(newName);
        lRet.add(obTmp);
        return lRet;
    }
    
    /**
     * Función que genera la nueva factura con los nuevos ajustes.
     * 
     * @autor Miguel Aguilar
     * @throws SQLException Excepción
     */
    public static void generaAjuste()throws SQLException{
        //TODO
    }
/*
    /**Este metodo recibe un objeto del tipo MovementsDO y denpende de los datos que tenga es como crea la clausula WHERE
     * una vez armada la regresa como una cadena.
     * 
     * @param doFilter  Es el objeto de tipo MovementsDO que trae los valores que se usan par armar el WHERE
     * @return          Regresa una cadena de tipo string
     * /
    private static String buildFilterReimpresion(MovementsDO doFilter) {
        if (doFilter.size() == 0)
            return "";
        StringBuffer sb = new StringBuffer("where ");
        for (Iterator i = doFilter.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doFilter.get(sField) != null) {
                if (((String)sField) == "ACC_ID") {
                    sb.append((String)sField).append("=? and ");
                }
                if (((String)sField) == "MOV_APPLY_PERIOD") {
                    sb.append((String)sField).append("=? and ");
                }
            }
        }
        return sb.substring(0, sb.length() - 4);
    }*/

    private static final String GET_WRONG_ROUTE_ACCOUNTS_SQL = 
        "SELECT SUB_ID, ROUTE_ID,ACC_ID " + "FROM " + "    (" + 
        "     SELECT NVL(ACC_ID,ACC_ID_NEXT_ROUTE) ACC_ID, SUB_ID, ROUTE_ID " + 
        "     FROM ROUTES " + "     MINUS " + 
        "     SELECT ACC.ACC_ID, SUB_ID, SEC_ID " + "     FROM ACCOUNTS ACC " + 
        "     INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "WHERE ACC_STATUS = ? AND CAC_ID NOT IN (?,?)" + "    )" + 
        "GROUP BY SUB_ID, ROUTE_ID, ACC_ID ";

    private static final String GET_MISS_ROUTE_ACCOUNTS_SQL = 
        "SELECT lot.SUB_ID, lot.SEC_ID,A.ACC_ID, LPAD(lot.SUB_ID,2,'0') ||'-'|| LPAD(lot.SEC_ID,2,'0') ||'-'|| LOT.LOT_BLOCK ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION LOCALIZATION, " +
        "        RPAD(LOT.LOT_STREET,28)|| CASE WHEN LENGTH(LOT.LOT_STREET) > 28 THEN '... ' ELSE ' ' END ||LOT.LOT_STREET_NUM CALLE, CM.MET_ID " + 
        "   FROM  " + "   	( " + "   	SELECT ACC.ACC_ID, SUB_ID, SEC_ID " + 
        "   	FROM ACCOUNTS ACC " + 
        "   	INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "       WHERE ACC_STATUS = ? AND CAC_ID NOT IN (?) " + 
        /*Vamos a tomar en cuenta a las cuentas congeladas
        "   	WHERE ACC_STATUS = ? AND CAC_ID NOT IN (?,?) " + */
        "   	MINUS   " + 
        "   	SELECT NVL(ACC_ID,ACC_ID_NEXT_ROUTE) ACC_ID, SUB_ID, ROUTE_ID   " + 
        "       FROM ROUTES   " + "   	) A   " + 
        "   INNER JOIN ACCOUNTS B ON (B.ACC_ID = A.ACC_ID)" + 
        "   INNER JOIN LOTS LOT ON (LOT.LOT_ID = B.LOT_ID)  " + 
        "   LEFT JOIN CAT_METERS CM ON (B.MET_ID =  CM.MET_ID AND B.MBR_ID = CM.MBR_ID) "+
        "   WHERE lot.SUB_ID = ? AND lot.SEC_ID = ?  " + 
        "   GROUP BY lot.SUB_ID, lot.SEC_ID,A.ACC_ID,LPAD(lot.SUB_ID,2,'0') ||'-'|| LPAD(lot.SEC_ID,2,'0') ||'-'|| LOT.LOT_BLOCK ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION," +
        "            RPAD(LOT.LOT_STREET,28)|| CASE WHEN LENGTH(LOT.LOT_STREET) > 28 THEN '... ' ELSE ' ' END ||LOT.LOT_STREET_NUM, CM.MET_ID   " + 
        "   ORDER BY LPAD(lot.SUB_ID,2,'0') ||'-'|| LPAD(lot.SEC_ID,2,'0') ||'-'|| LOT.LOT_BLOCK ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION ";

    public static void eliminaCuentasRuta() throws SQLException {
        List lFilter = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));

        try {
            for (Iterator it = 
                 DataAccessObject.select(GET_WRONG_ROUTE_ACCOUNTS_SQL, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lFilter.add(RutasDO.buildFromDO(hmTmp));
            }
        } catch (SQLException e) {
            throw e;
        }

        if (lFilter.size() > 0) {
            RutasDAO.deleteMany(lFilter, null);
        }
    }

    private static final String GET_SUBROUTES_SQL = 
        "SELECT A.ACC_ID, ACC.ACC_STATUS,  " +
        "       RPAD(LOT.LOT_STREET,28)|| " +
        "       CASE WHEN LENGTH(LOT.LOT_STREET) > 28 THEN '... ' ELSE ' ' END ||" +
        "       LOT.LOT_STREET_NUM CALLE, " + //Se hizo cambio para visualizar la calle y número
        "       LPAD(lot.SUB_ID,2,'0') ||'-'|| LPAD(lot.SEC_ID,2,'0') ||'-'|| LOT.LOT_BLOCK ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION LOCALIZATION " + 
        "FROM " + "    (" + "	 SELECT ACC_ID,ROUTE_ID,SUB_ID, ROWNUM ORDEN " + 
        "	 FROM ROUTES " + 
        "	 WHERE SUB_ID = ? AND ROUTE_ID = ? AND ACC_ID IS NOT NULL " + 
        "    START WITH ACC_ID IS NULL " + 
        "    CONNECT BY ACC_ID = PRIOR ACC_ID_NEXT_ROUTE " + "	 )A " + 
        /*Vamos a filtrar también las cuentas congeladas
        "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = A.ACC_ID AND ACC.ACC_STATUS = ? AND ACC.CAC_ID NOT IN (?,?)) " + */
        /* "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = A.ACC_ID AND ACC.ACC_STATUS = ? AND ACC.CAC_ID NOT IN (?)) " + */
        "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = A.ACC_ID AND ACC.CAC_ID NOT IN (?)) " +
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " +
        "ORDER BY ORDEN " ;

    public static List getSubRoutes(String subsistema, String sector) {
        List lRegs = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        //lParams.add(Constants.ACTIV);
        /*Vamos a filtrar también las cuentas congeladas
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));*/
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));

        try {
            long x = 0;
            for (Iterator it = 
                 DataAccessObject.select(GET_SUBROUTES_SQL, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                x++;
                HashMap hmTmp = (HashMap)it.next();
                RutasVO doRow = RutasVO.buildFromVO(hmTmp);/*
                lRegs.add(new ComboBean(Long.toString(doRow.getAccId()), 
                                        Long.toString(x) + ".- Cuenta: " + 
                                        Long.toString(doRow.getAccId()) + 
                                        //" |   # Localización: " + doRow.getLocalization()));
                                        " |   Calle: " + doRow.getCalle().replaceAll("/","") )); */
                 if (Constants.ACTIV.equals(doRow.getAccStatus())) {
                     lRegs.add(new RouteComboBean(
                                 Long.toString(doRow.getAccId()), 
                                 Long.toString(x) + ".- " +
                                 Long.toString(doRow.getAccId()) + " | " + 
                                 doRow.getCalle().replaceAll("/",""), 
                                 true, true
                             )
                     );
                 } else {
                     lRegs.add(new RouteComboBean(
                                 Long.toString(doRow.getAccId()),
                                 Long.toString(x) + ".- " +
                                 "CANC " +
                                 Long.toString(doRow.getAccId()) + " | " + 
                                 doRow.getCalle().replaceAll("/",""), 
                                 false, true
                             )
                     );
                 }
            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return lRegs;
    }

    public static List getMissRoutesAccounts(String subsistema, 
                                             String sector) {
        List lRegs = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        /* Vamos a tomar en cuenta las cuentas congeladas
         * lParams.add(new Long(Constants.CAC_ID_CUENTAS_CONGELADAS));
         */
        lParams.add(new Long(Constants.CAC_ID_CUENTAS_DE_ORDEN));
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        try {

            for (Iterator it = 
                 DataAccessObject.select(GET_MISS_ROUTE_ACCOUNTS_SQL, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                RutasVO doRow = RutasVO.buildFromVO(hmTmp);
                String medidor = doRow.getMetId();
                if(medidor == null || "".equals(medidor.trim())){
                    lRegs.add(new RouteComboBean(
                                Long.toString(doRow.getAccId()), 
                                "SM " + Long.toString(doRow.getAccId()) + 
                                " | " + doRow.getCalle().replaceAll("/",""), 
                                true, false
                            )
                    );
                }else{
                    lRegs.add(new RouteComboBean(
                                Long.toString(doRow.getAccId()), 
                                Long.toString(doRow.getAccId()) + 
                                " | " + doRow.getCalle().replaceAll("/",""), 
                                true, true
                            )
                    );                
                }
                /*lRegs.add(new ComboBean(
                    Long.toString(doRow.getAccId()), 
                    Long.toString(doRow.getAccId()) + 
                    //" |   # Localización: " + doRow.getLocalization()));
                    " | " + doRow.getCalle().replaceAll("/","") 
                ));*/
            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return lRegs;
    }


    public static int insertSubRoute(List lRows, 
                                     Connection conGlobal) throws SQLException {
        int iRet = 0;
        RutasDO doRow = new RutasDO();

        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            try {
                doRow = new RutasDO();
                doRow = (RutasDO)i.next();
                /////

                /////
                iRet += RutasDAO.insert(doRow, conGlobal);

            } catch (SQLException e) {
                ///1.- Quitar del subsistema sector en el que se encuentra la cuenta
                ///2.- Actualizar en range routes el que se le quito
                ///3.- Realizar la insercion que se pretendia hacer desde un principio
                ///actualizar en range routes el que se inserto **esto a verse (esto no va a pasar ya lo ejecuta el proceso)

                /////
                long accIdNextRoute = doRow.getAccIdNextRoute();
                /////
                //1 y 2.-
                //Para quitar la cuenta necesitamos saber en que parte de la lista se encuentra esa cuenta
                //////
                List lTmp = LotesDAO.getAccInRoutes(accIdNextRoute);
                RutasVO voTmp = new RutasVO();
                if (lTmp != 
                    null) { //tenemos que hacer modificaciones en Routes
                    voTmp = (RutasVO)lTmp.get(0);
                    if (voTmp.getAccId() > 0 && 
                        voTmp.getAccIdNextRoute() > 0 && 
                        voTmp.getAccId1() == 0 && 
                        voTmp.getAccIdNextRoute1() > 0) {
                        //1er caso: La cuenta esta al inicio de la lista ligada
                        LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                    voTmp.getAccIdNextRoute(), 
                                                    voTmp.getAccId1(), 
                                                    voTmp.getAccIdNextRoute1(), 
                                                    voTmp.getSubId(), 
                                                    voTmp.getRouteId(), 
                                                    voTmp.getSubRouteId(), 1, 
                                                    conGlobal);
                    } else {
                        if (voTmp.getAccId() > 0 && 
                            voTmp.getAccIdNextRoute() == 0 && 
                            voTmp.getAccId1() > 0 && 
                            voTmp.getAccIdNextRoute1() > 0) {
                            //2do caso: La cuenta esta al final de la lista ligada
                            LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                        voTmp.getAccIdNextRoute(), 
                                                        voTmp.getAccId1(), 
                                                        voTmp.getAccIdNextRoute1(), 
                                                        voTmp.getSubId(), 
                                                        voTmp.getRouteId(), 
                                                        voTmp.getSubRouteId(), 
                                                        2, conGlobal);
                        } else {
                            if (voTmp.getAccId() > 0 && 
                                voTmp.getAccIdNextRoute() > 0 && 
                                voTmp.getAccId1() > 0 && 
                                voTmp.getAccIdNextRoute1() > 0) {
                                //3er caso: La cuenta esta en medio de la lista ligada
                                LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                            voTmp.getAccIdNextRoute(), 
                                                            voTmp.getAccId1(), 
                                                            voTmp.getAccIdNextRoute1(), 
                                                            voTmp.getSubId(), 
                                                            voTmp.getRouteId(), 
                                                            voTmp.getSubRouteId(), 
                                                            3, conGlobal);
                            } else {
                                if (voTmp.getAccId() > 0 && 
                                    voTmp.getAccIdNextRoute() == 0 && 
                                    voTmp.getAccId1() == 0 && 
                                    voTmp.getAccIdNextRoute1() > 0) {
                                    //4to caso: Solamente existe una cuenta asignada para un sub_id - route_id dentro de routes (caso muy extraño que pase)
                                    LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                voTmp.getAccIdNextRoute(), 
                                                                voTmp.getAccId1(), 
                                                                voTmp.getAccIdNextRoute1(), 
                                                                voTmp.getSubId(), 
                                                                voTmp.getRouteId(), 
                                                                voTmp.getSubRouteId(), 
                                                                4, conGlobal);
                                }
                            }
                        }

                    }
                }
                //////
                ///3.-intenta nuevamente realizar la insercion que iba a realizar al principio
                try {
                    iRet += RutasDAO.insert(doRow, conGlobal);
                } catch (SQLException ex) {
                    throw new SQLException(ex.getMessage());
                }

            }
        }
        return iRet;
    }
    private static final String GET_SUBROUTES_RANGES_SQL = 
        "SELECT SUB_ID,ROUTE_ID,SUBROUTE_ID,RANGE,RR.RDR_ID,NAME||' '||LASTNAME1||' '||LASTNAME2 LECTURISTA " + 
        "FROM ROUTES_RANGE RR " + 
        "LEFT JOIN READERS RDR ON (RDR.RDR_ID = RR.RDR_ID) " + 
        "LEFT JOIN CAT_USERS USR ON (USR.USER_ID = RDR.USER_ID) " + 
        "WHERE RR.SUB_ID = ? AND RR.ROUTE_ID = ? ORDER BY SUB_ID,RR.ROUTE_ID,RR.SUBROUTE_ID";
        
    private static final String SUB_SEC_NAMES= "SELECT (SELECT sub_name FROM SUBSYSTEM WHERE sub_id = ?) sub_name,(SELECT sec_name FROM SECTORS WHERE sec_id = ?) sec_name FROM dual"; 

    public static List getSubRoutesRanges(String subsistema, String sector,HttpServletRequest request) {
        List lRegs = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        try {

            for (Iterator it = 
                 DataAccessObject.select(GET_SUBROUTES_RANGES_SQL, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRegs.add((RoutesRangeDO)RoutesRangeDO.buildFromDO(hmTmp));

            }
            
            if(request.getAttribute("subName") == null || request.getAttribute("secName") == null){
                List lTmp = DataAccessObject.select(SUB_SEC_NAMES, lParams, null, new ConnectorVO()); 
                if(lTmp.size() > 0){
                    request.setAttribute("subName",((HashMap)lTmp.get(0)).get("SUB_NAME"));
                    request.setAttribute("secName",((HashMap)lTmp.get(0)).get("SEC_NAME"));
                }
            }
            
        } catch (SQLException e) {
            e.getMessage();
        }

        return lRegs;
    }

    private static final String GET_DELIVERY_RANGES_SQL = 
        "SELECT SUB_ID,SEC_ID,SUBROUTE_ID,RANGE,DR.DLV_ID,NAME||' '||LASTNAME1||' '||LASTNAME2 NOTIFICADOR " + 
        "FROM DELIVERY_RANGE DR " + 
        "LEFT JOIN DELIVERERS DLV ON (DLV.DLV_ID = DR.DLV_ID) " + 
        "LEFT JOIN CAT_USERS USR ON (USR.USER_ID = DLV.USER_ID) " + 
        "WHERE SUB_ID = ? AND SEC_ID = ? " + 
        "ORDER BY SUB_ID,SEC_ID,SUBROUTE_ID ";

    public static List getDeliveryRanges(String subsistema, String sector) {
        List lRegs = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        try {

            for (Iterator it = 
                 DataAccessObject.select(GET_DELIVERY_RANGES_SQL, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRegs.add((DeliveryRangeDO)DeliveryRangeDO.buildFromDO(hmTmp));

            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return lRegs;
    }

    private static final String GET_LAST_SUBROUTE_SQL = 
        "SELECT MAX (SUBROUTE_ID) SUBROUTE_ID FROM ROUTES_RANGE WHERE  SUB_ID = ? AND ROUTE_ID = ?";

    /**
     * 
     * Busca la ultima subruta de lectura para determinado Subsistema Sector
     * 
     * @param subsistema
     * @param sector
     * @return Regresa el valor de la ultima subruta 
     */
    public static

    long getLastSubRoute(String subsistema, String sector) {
        long valor = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        try {

            for (Iterator it = 
                 DataAccessObject.select(GET_LAST_SUBROUTE_SQL, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                RoutesRangeDO doRow = 
                    (RoutesRangeDO)RoutesRangeDO.buildFromDO(hmTmp);
                valor = doRow.getSubRouteId();
            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return valor;
    }

    private static final String GET_LAST_DELIVERY_SUBROUTE_SQL = 
        "SELECT MAX (SUBROUTE_ID) SUBROUTE_ID FROM DELIVERY_RANGE WHERE  SUB_ID = ? AND SEC_ID = ?";

    /**
     * 
     * Busca la ultima subruta de entrega para determinado Subsistema Sector
     * 
     * @param subsistema
     * @param sector
     * @return Regresa el valor de la ultima subruta 
     */
    public static long getLastDeliverySubRoute(String subsistema, 
                                               String sector) {
        long valor = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        try {

            for (Iterator it = 
                 DataAccessObject.select(GET_LAST_DELIVERY_SUBROUTE_SQL, 
                                         lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                DeliveryRangeDO doRow = 
                    (DeliveryRangeDO)DeliveryRangeDO.buildFromDO(hmTmp);
                valor = doRow.getSubRouteId();
            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return valor;
    }

    private static String QUERY_NOTIFICADORES_SQL = 
        "SELECT USR.NAME ||' '||USR.LASTNAME1||' '||USR.LASTNAME2 NAME,DLV.DLV_ID " + 
        "FROM DELIVERERS DLV " + 
        "INNER JOIN CAT_USERS USR ON (DLV.USER_ID = USR.USER_ID) ";

    /**
     * @return Regresa una lista con los nombres de los notificadores que existen registrados en la BD
     * @throws SQLException Por si hay un error de SQL 
     */
    public static List getNotificadoresName() {
        List lRet = new ArrayList();
        try {
            lRet = 
DataAccessObject.select(QUERY_NOTIFICADORES_SQL, null, "NAME", null, 
                        new ConnectorVO());
        } catch (SQLException e) {
            e.getMessage();
        }
        return lRet;
    }

    /*  private static String GET_LOCALIZACION_SQL =
        "SELECT ROWNUM ORDER_COL,LOCALIZACION FROM " +
        " ( " +
        "   SELECT LOT.LOT_ID,LOT.SUB_ID,LOT.SEC_ID,LOT.LOT_BLOCK||' '||LOT.LOT_LOT||' '||LOT.LOT_FRACTION LOCALIZACION " +
        "   FROM LOTS LOT " +
        "   INNER JOIN ACCOUNTS ACC ON (ACC.LOT_ID = LOT.LOT_ID) " +
        "   WHERE LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND ACC.ACC_STATUS = 'ACTIVO' " +
        "   ORDER BY LOT.SUB_ID,LOT.SEC_ID,LOT.LOT_BLOCK,LOT.LOT_FRACTION,LOT.LOT_LOT " +
        ")";*/

    private static String GET_LOCALIZACION_SQL = 
        "SELECT ROWNUM ORDER_COL,LOCALIZACION FROM " + "( " + 
        "SELECT LOT.LOT_ID,LOT.SUB_ID,LOT.SEC_ID,LOT.LOT_BLOCK||' '||LOT.LOT_LOT||' '||LOT.LOT_FRACTION LOCALIZACION " + 
        "FROM LOTS LOT " + 
        "INNER JOIN ACCOUNTS ACC ON (ACC.LOT_ID = LOT.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "INNER JOIN HIS_INVOICE HI ON (HI.SUB_ID = LOT.SUB_ID AND HI.SEC_ID = LOT.SEC_ID AND HI.ACC_ID = ACC.ACC_ID AND HI.CCC_PERIOD = CP.CCC_PERIOD) " + 
        "WHERE LOT.SUB_ID = ? AND LOT.SEC_ID = ? AND ACC.CAC_ID NOT IN (?,?)" + 
        "ORDER BY LOT.SUB_ID,LOT.SEC_ID,LOT.LOT_BLOCK,LOT.LOT_LOT,LOT.LOT_FRACTION " + 
        ")";

    /**
     * 
     * Hace una busqueda y ordena las localizaciones de las cuentas que fueron facturadas de un Subsistema Sector 
     * 
     * @param subsistema
     * @param sector
     * @return Regresa un alista con los datos obtenidos de la consulta
     */
    public static List getTotalCuentas(String subsistema, String sector) {
        List lRet = new ArrayList();

        List lParams = new ArrayList();
        lParams.add(new Long(subsistema));
        lParams.add(new Long(sector));
        lParams.add(new Long(Constants.CAC_ID_NO_RECIBOS));
        lParams.add(new Long(Constants.CAC_ID_NO_CORTE_NO_RECIBOS));
        try {

            for (Iterator i = 
                 DataAccessObject.select(GET_LOCALIZACION_SQL, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                DeliveryRoutesDO doRow = 
                    (DeliveryRoutesDO)DeliveryRoutesDO.buildFromDO((HashMap)i.next());
                lRet.add(doRow);
            }
        } catch (SQLException e) {
            e.getMessage();
        }
        return lRet;
    }

    /**
     * 
     * Inserta las rutas para la entrega de recibos
     * 
     * @param lRows Lista que contiene los datos que se insertaran en la tabla DELIVERY_ROUTES
     * @param conGlobal
     * @return
     * @throws SQLException
     */
    public static int insertDeliveryRoutes(List lRows, 
                                           Connection conGlobal) throws SQLException {
        int iRet = 0;

        for (Iterator i = lRows.iterator(); i.hasNext(); ) {

            iRet += 
                    DeliveryRoutesDAO.insert((DeliveryRoutesDO)i.next(), conGlobal);

        }
        return iRet;
    }

    private static final String GET_DELIVERY_ROUTES = 
        "SELECT A.SUB_ID, A.SEC_ID, A.SUBROUTE_ID,A.NOTIFICADOR,COUNT(A.SUBROUTE_ID) TOTAL," + 
        "MIN (A.LOCALIZACION)    KEEP (DENSE_RANK FIRST ORDER BY A.ORDER_COL) ||' - '|| MIN (A.LOCALIZACION)    KEEP (DENSE_RANK LAST ORDER BY A.ORDER_COL) RANGO," + 
        "MIN (A.ORDER_COL) KEEP (DENSE_RANK FIRST ORDER BY A.ORDER_COL) ORDER_COL_FIRST,MAX (A.ORDER_COL) KEEP (DENSE_RANK LAST ORDER BY A.ORDER_COL) ORDER_COL_LAST " + 
        "FROM (" + 
        "      SELECT ROWNUM ORDER_COL,B.SUB_ID,B.SEC_ID,B.SUBROUTE_ID,B.DLV_ID,B.LOCALIZACION,B.NOTIFICADOR " + 
        "	   FROM" + "	       (" + 
        "          SELECT SUB_ID,SEC_ID,SUBROUTE_ID,DR.DLV_ID,LOCALIZACION,CU.NAME||' '||CU.LASTNAME1||' '||CU.LASTNAME2 NOTIFICADOR " + 
        "	       FROM DELIVERY_ROUTE DR " + 
        "	       INNER JOIN DELIVERERS DLV ON (DLV.DLV_ID = DR.DLV_ID) " + 
        "          INNER JOIN CAT_USERS   CU ON (CU.USER_ID = DLV.USER_ID) " + 
        "	       ORDER BY SUB_ID,SEC_ID,SUBROUTE_ID,LOCALIZACION " + 
        "	       )B" + "      )A " + "WHERE 1=1 ";

    /**
     * Hace una busqueda de las rutas de entrega de todos o algun Subsistema Sector especifico
     * 
     * @param doFilter Objeto DO que puede o no contener los filtros para hacer la busqueda
     * @return Regresa una lista con los datos de la consulta realizada
     * @throws com.tecmty.SCAException
     */
    public static List getDeliveryRoutes(DeliveryRoutesDO doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = GET_DELIVERY_ROUTES;

        if (doFilter.getSubId() > 0) {
            sSQL += "AND A.SUB_ID = ? ";
            lParams.add(new Long(doFilter.getSubId()));
        }
        if (doFilter.getSecId() > 0) {
            sSQL += "AND A.SEC_ID = ? ";
            lParams.add(new Long(doFilter.getSecId()));
        }

        sSQL += "GROUP BY A.SUB_ID,A.SEC_ID,A.SUBROUTE_ID, A.NOTIFICADOR";

        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(DeliveryRoutesDO.buildFromDO(hmTmp));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    private static final String GENPARAMS_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'FACT_PDA_PATH'";

    private static List getParameters() throws SQLException {
        return DataAccessObject.select(GENPARAMS_SQL, null, new ConnectorVO());
    }

    private static String QUERY_LECTURISTAS_SQL = 
        "SELECT to_char(RDR_ID) RDR_ID, R.USER_ID, (CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS LECTURISTA " + 
        "FROM READERS R " + 
        "INNER JOIN CAT_USERS CU ON (R.USER_ID = CU.USER_ID) ";

    /**Funcion encargada de traer los medidores con cierta descripcion
     * @return regresa una lista con los medidores con cierta descripcion
     * @throws SQLException si algun dato viene incorrecto se manda una exepcion
     */
    public static List getLecturistas() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_LECTURISTAS_SQL, null, "LECTURISTA", 
                                     null, new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("RDR_ID"), (String)hmTmp.get("LECTURISTA"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static final String GET_CARATULA_FACTURACION1 = 
        " SELECT COUNT(*) AS CONTADOR FROM HIS_INVOICE " + 
        " WHERE sub_id = ? AND sec_id = ? AND ccc_period = ? ";

    private static final String GET_CARATULA_FACTURACION2 = 
        " SELECT COUNT(*) AS CONTADOR FROM HIS_INVOICE " + 
        " WHERE sec_id = ? AND ccc_period = ? ";


    public static long getCaratulaFacturacion(long subId, long secId, 
                                              String periodo) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();

        if (!"-1".equals(Long.toString(subId))) {
            lParams.add(new Long(subId));
        }
        lParams.add(new Long(secId));
        lParams.add(new String(periodo));
        if (!"-1".equals(Long.toString(subId))) {
            lTmp = 
DataAccessObject.select(GET_CARATULA_FACTURACION1, lParams, null, 
                        new ConnectorVO());
        } else {
            lTmp = 
DataAccessObject.select(GET_CARATULA_FACTURACION2, lParams, null, 
                        new ConnectorVO());
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CONTADOR")).longValue();
        } else
            return 0;
    }


    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    public static String EmisionCaratulaFacturacion(String subsistema, 
                                                    String sector, 
                                                    String cccPeriod, 
                                                    UserSession user, 
                                                    Connection con) throws SQLException {

        long seq = 0;
        try {


            String sTmp = 
                "USER_ID=" + user.getUserId() + "&P_SUB_ID=" + subsistema + 
                "&P_SEC_ID=" + sector + "&P_CCC_PERIOD=" + cccPeriod;

            List lParam = new ArrayList();
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }

        return Long.toString(seq);
    }

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }
    
    private static final String GET_LAST_PERIOD_INVOICE = 
        "SELECT CCC_PERIOD, INVOICE_ID " + 
        "FROM HIS_INVOICE " + 
        "WHERE CCC_PERIOD IN ( " + 
        "    SELECT MAX(CCC_PERIOD) CCC_PERIOD FROM HIS_INVOICE WHERE ACC_ID = ? " + 
        ") " + 
        "AND ACC_ID = ?";
    
    public static List getLastInvoice(String accId)throws SQLException {
        List lParams = new ArrayList();
        lParams.add(accId);
        lParams.add(accId);
        return DataAccessObject.select(GET_LAST_PERIOD_INVOICE, lParams, null, new ConnectorVO());
    }
    
    private static final String VALIDA_PAGOS_INVOICE =
        "SELECT   M.INVOICE_ID " + 
        "    FROM MOVEMENTS M, PAYMENT_DETAILS PD, PAYMENTS P " + 
        "   WHERE 1 = 1 " + 
        "     AND PD.MOV_ID = M.MOV_ID " + 
        "     AND PD.PAYMENT_ID = P.PAYMENT_ID " + 
        "     AND M.INVOICE_ID = ? AND PAYMENT_STATUS <> ? " + 
        "GROUP BY INVOICE_ID";
    
    public static List validaPagosInvoice(String invoiceId)throws SQLException {
        List lParams = new ArrayList();
        lParams.add(invoiceId);
        lParams.add(Constants.CANCELADO);
        return DataAccessObject.select(VALIDA_PAGOS_INVOICE, lParams, null, new ConnectorVO());
    }
    
    private static final String VALIDA_DISC_INVOICE =
        "SELECT DISTINCT M.HDISC_ID " + 
        "  FROM MOVEMENTS M " + 
        " WHERE 1 = 1 " + 
        "   AND M.INVOICE_ID = ? " + 
        "   AND M.HDISC_ID IS NOT NULL";
            
    public static List validaDiscInvoice(String invoiceId) throws SQLException{
        List lParams = new ArrayList();
        lParams.add(invoiceId);
        return DataAccessObject.select(VALIDA_DISC_INVOICE, lParams, null, new ConnectorVO());
    }
    
    private static final String GET_CORRECTION_FACTOR = 
        "SELECT CORRECTION_FACTOR FROM LECTURES WHERE ACC_ID = ? AND CCAL_ID = ?";
    
    public static double getCorrectionFactor(long accId, String cCalId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new String(cCalId));
        List lTmp = 
            DataAccessObject.select(GET_CORRECTION_FACTOR, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CORRECTION_FACTOR")).doubleValue();
        } else
            return -1;
    }
    
   /* private static final String GET_CALORIFIC_POWER = 
        "SELECT CALORIFIC_POWER FROM CALCULATION_PARAMETERS WHERE CCC_PERIOD = ?";*/
    private static final String GET_CALORIFIC_POWER = 
        "SELECT CALORIFIC_POWER \n" + 
        "FROM CALCULATION_PARAMETERS CP, \n" + 
        "SUB_X_SEC SS, \n" + 
        "LECTURES L\n" + 
        " WHERE SS.INSYS_ID = CP.INSYS_ID \n" + 
        "   AND CP.CCC_PERIOD = L.CCAL_ID\n" + 
        "   AND L.SUB_ID = SS.SUB_ID \n" + 
        "   AND L.SEC_ID = SS.SEC_ID\n" + 
        "   AND L.ACC_ID = ?  \n" + 
        "   AND L.CCAL_ID = ? ";
    
    public static double getCalorificPower( String accId,String cCalId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(accId));
        lParams.add(new String(cCalId));
        List lTmp = 
            DataAccessObject.select(GET_CALORIFIC_POWER, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CALORIFIC_POWER")).doubleValue();
        } else
            return -1;
    }
    
    
    private static final String GET_PENDING_INVOICE = 
    " SELECT ACC_ID, MAX(CCC_PERIOD) CCC_PERIOD, SUB_ID, SEC_ID\n" + 
    " FROM (\n" + 
    "    SELECT PI.ACC_ID, CP.CCC_PERIOD, PI.SUB_ID, PI.SEC_ID\n" + 
    "    FROM\n" + 
    "        CURRENT_PERIOD CP,\n" + 
    "        PENDING_INVOICE PI\n" + 
    "    WHERE 1=1\n" + 
    "    AND PI.SUB_ID = CP.SUB_ID\n" + 
    "    AND PI.SEC_ID = CP.SEC_ID\n" + 
    "    AND CP.CCC_PERIOD = PI.CCC_PERIOD\n" + 
    "    AND PI.ACC_ID = ?\n" +    
    "    UNION ALL\n" + 
    "    SELECT PI.ACC_ID, PP.CCC_PERIOD_ANT CCC_PERIOD, PI.SUB_ID, PI.SEC_ID\n" + 
    "    FROM\n" + 
    "        PREVIOUS_PERIOD PP,\n" + 
    "        PENDING_INVOICE PI\n" + 
    "    WHERE 1=1\n" + 
    "    AND PI.SUB_ID = PP.SUB_ID\n" + 
    "    AND PI.SEC_ID = PP.SEC_ID\n" + 
    "    AND PP.CCC_PERIOD_ANT = PI.CCC_PERIOD\n" + 
    "    AND PI.ACC_ID = ?\n" + 
    " )" +
    " GROUP BY ACC_ID,SUB_ID, SEC_ID ";
    
    public static PendingInvoiceDO getPendingInvoice(String accId) throws Exception {
        PendingInvoiceDO doRet = null;
        List lParams = new ArrayList();
        lParams.add(accId);
        lParams.add(accId);
        for (Iterator it = DataAccessObject.select(GET_PENDING_INVOICE, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ) {
            doRet = (PendingInvoiceDO)PendingInvoiceDO.buildFromDO((HashMap)it.next());
        }
        return doRet;
    }
    public static void createCBB(String accId, String subId, String secId, String cccPeriod, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "Resultado: ";
        try{
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "facturas/";
            
            sRes += QRCode.createCBBSubSec(accId, subId, secId, cccPeriod, sPathCBB, conString, conUser, conPass);
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
            throw new Exception("Imposible generar los CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar los CBB: " + sRes);    
    }
    public static void createCBBOLD(String accId, String subId, String secId, String cccPeriod, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "";
        try{
        	//CHANGE JAR
            String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_CBB);
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "facturas/";
            //El primer parametro es el tipo de CBB. Aqui es Factura
            sCommand += " " + Constants.CBB_TYPE_FACTURA + " " + accId + " " + subId + " " + secId + " " + cccPeriod + " " + sPathCBB;
            sCommand += " " + conString + " " + conUser + " " + conPass;
            //String sComand = "java -jar C://sigg/cbb/createQRTest.jar 13 1 201310 /sigg/cbb/";
            //String sComand = "java -version";
            p = Runtime.getRuntime().exec(sCommand);
            p.waitFor();
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            sRes += line;
            while (line != null) {
                line = reader.readLine();
                if(line != null)
                    sRes += line;
            }
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
            throw new Exception("Imposible generar los CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar los CBB: " + sRes);    
    }
    
    public static void createCBBCliente(String invoiceId, String folId, String cccPeriod, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "Resultado: ";
        try{
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cliente/";
            
            sRes += QRCode.createCBBCliente(invoiceId, folId, cccPeriod, sPathCBB, conString, conUser, conPass);
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
            throw new Exception("Imposible generar el CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar el CBB: " + sRes);    
    }
    
    public static void createCBBClienteOLD(String invoiceId, String folId, String cccPeriod, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "";
        try{
            String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_CBB);
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cliente/";
            //El primer parametro es el tipo de CBB. Aqui es Factura
            sCommand += " " + Constants.CBB_TYPE_FACTURA_CLIENTE + " " + invoiceId + " " + folId;
            sCommand += " " + cccPeriod + " " + sPathCBB;
            sCommand += " " + conString + " " + conUser + " " + conPass;
            //String sComand = "java -jar C://sigg/cbb/createQRTest.jar 13 1 201310 /sigg/cbb/";
            //String sComand = "java -version";
            p = Runtime.getRuntime().exec(sCommand);
            p.waitFor();
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            sRes += line;
            while (line != null) {
                line = reader.readLine();
                if(line != null)
                    sRes += line;
            }
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
            throw new Exception("Imposible generar el CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar el CBB: " + sRes);    
    }

    public static void createCBBCNote(String cnoteId, String cccPeriod, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "";
        try{
	    	String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cnote/";
	        
	        QRCode.createCBBCNote(cnoteId, cccPeriod, sPathCBB, conString, conUser, conPass);
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
            throw new Exception("Imposible generar el CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar el CBB: " + sRes);    
    }
    public static void createCBBCNoteOLD(String cnoteId, String cccPeriod, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "";
        try{

            String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_CBB);
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cnote/";
            //El primer parametro es el tipo de CBB. Aqui es Factura
            sCommand += " " + Constants.CBB_TYPE_CNOTE + " " + cnoteId;
            sCommand += " " + cccPeriod + " " + sPathCBB;
            sCommand += " " + conString + " " + conUser + " " + conPass;
            //String sComand = "java -jar C://sigg/cbb/createQRTest.jar 13 1 201310 /sigg/cbb/";
            //String sComand = "java -version";
            p = Runtime.getRuntime().exec(sCommand);
            p.waitFor();
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            sRes += line;
            while (line != null) {
                line = reader.readLine();
                if(line != null)
                    sRes += line;
            }
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
            throw new Exception("Imposible generar el CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar el CBB: " + sRes);    
    }
    
    private static final String GET_INVOICE_CLN = 
    "SELECT TO_CHAR(INVOICE_ID) INVOICE_ID, TO_CHAR(INVOICE_DATETIME,'YYYYMM') PERIODO FROM HIS_INVOICE_FOLIOS HIF\n" + 
    "WHERE FOL_ID = ? \n" + 
    "AND CLN_INVOICE_ID = ? \n" + 
    "AND INVOICE_STATUS IN (?, ?)";
    
    public static HashMap getInvoiceCln(String folId, String clnInvoiceId) throws Exception{
        List lParams = new ArrayList();
        lParams.add(folId);
        lParams.add(clnInvoiceId);
        lParams.add(Constants.FACTURADO);
        lParams.add(Constants.POR_IMPRIMIR);
        return (HashMap)DataAccessObject.select(GET_INVOICE_CLN, lParams, null, new ConnectorVO()).get(0);
    }
    
    private static final String GET_CNOTE_PERIOD = 
    "SELECT TO_CHAR(HD.CREATED_DATETIME,'YYYYMM') PERIODO\n" + 
    "FROM HIS_DISCOUNTS HD\n" + 
    "WHERE 1=1\n" + 
    "AND HD.CNOTE_ID = ? ";
    
    public static HashMap getCNotePeriod(String cnoteId) throws Exception{
        List lParams = new ArrayList();
        lParams.add(cnoteId);
        return (HashMap)DataAccessObject.select(GET_CNOTE_PERIOD, lParams, null, new ConnectorVO()).get(0);
    }
    
    //Clase que implementa la interfaz Runnable 
    //Se encarga de ejecutar un processo y notificar si ha terminado
    protected static class ProcessRunner implements Runnable {
        Process process;
        private boolean finished;

        public ProcessRunner(Process process) {
            this.process = process;
        }

        public void run() {
            try {
                process.waitFor();
            } catch (InterruptedException e) {
                // Ignore
            }
            synchronized (this) {
                notifyAll();
                finished = true;
            }
        }

        public synchronized void waitForOrKill(long millis, String sAccount, Date dNow) {
            if (!finished) {
                try {
                    wait(millis);
                } catch (InterruptedException e) {
                    log.debug("Error InterruptedException " + e.getMessage());
                }
                if (!finished) {
                    process.destroy();
                    log.debug("************ E R R O R     T I M E O U T    C U E N T A   " + sAccount + "  ! ! ! ! **************");
                    try {
                        GeneracionFacturacionMngr.hisError(sAccount + " TimeOut de envio de correo", dNow, "Envio de Correos", "Accion de enviar correos", null);
                    } catch (Exception e) {
                        log.error("Error al insertar his_error de timeout de envio correo cuenta " + sAccount);
                    }
                    
                }
            }
        }
    }
    
    //Query para obtener el tiempo en segundos del timeout
    public static final String TIMEOUT_SECONDS_MAIL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    
    //Funcion para obtener el timeout en segundos de los emails
    public static long getTimeSeconds(){
        long sRet = 1;
        try{
            List lParams = new ArrayList();
            lParams.add(Constants.TIMEOUT_SECONDS_MAIL);
            for(Iterator it=DataAccessObject.select(TIMEOUT_SECONDS_MAIL, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
                sRet = new Double( (String)((HashMap)it.next()).get("VALUE") ).longValue();
            }
        }catch(Exception e){
        
        }
        return sRet;
    }
    
    //Funcion que espera o mata el subproceso si no ha terminado
    //en un tiempo(en segundos) determinado que es enviado por parametro
    public static void waitForOrKill(Process self, long timeout, String sAccount, Date dNow) {
        ProcessRunner runnable = new ProcessRunner(self);
        //Random r = new Random();
        //timeout =  r.nextInt(10 - 1) + 1; 
        Thread thread = new Thread(runnable);
        thread.start();
        try {
            log.debug("*** TIMEOUT = " + timeout + " ***");
            runnable.waitForOrKill(timeout * 1000, sAccount, dNow);
        } catch (Exception e) {
             log.debug("ERROR EN ENVIO DE CORREO: " + e.getMessage());
        }
    }    
    
    public synchronized static void sendMail(String sFromUser, String sToUser, String sPass, 
                         String sSubject, String sMessage, String sPathFile1, 
                         String sPathFile2, String sHost, 
                         String sPort, long timeout)throws Exception {
        Process p = null;
        ProcessBuilder pb;
        String sRes = "";
        Date dNow = new Timestamp(System.currentTimeMillis());
        String sCuenta = "";
        String aAux[] = sPathFile1.split("_"); //se agrega el count del split para no depender del nombre de ruta o reporte
        int auxLenght = aAux.length - 1;
        try{
            //Se obtiene la cuenta
            sCuenta = sPathFile1.split("_")[auxLenght];
            sCuenta = "Cuenta: " + sCuenta.replaceAll(".pdf1","");
            
            //send fromUser instead?
            
            //Mail.postMail();
            int sent = MailSender.sendEmail(sHost, sToUser, sSubject, sMessage, sPort, sFromUser);
            //need to set sRes = to Resultado: CORRECTO if mail is sent without errors
            sRes = sent == 1 ? "Resultado: CORRECTO" : "";
            
            
            /****  SE USABA CON LLAMADO DE JAR ****/
            //Se obtiene la ruta del .jar sendMail.jar
//            String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_MAIL);
//			  Se va formando la cadena con el comando que se ejecutara para enviar el correo
//            sCommand += " " + sFromUser + " " + sToUser + " " + sPass;
//            sCommand += " " + sSubject.replaceAll(" ", "_") + " " + sMessage.replaceAll(" ", "_");
//            if(sPathFile1 != null && !sPathFile1.equals(""))
//                sCommand += " " + sPathFile1;
//            else
//                sCommand += " x";
//            if(sPathFile2 != null && !sPathFile2.equals(""))
//                sCommand += " " + sPathFile2;
//            else
//                sCommand += " x";
//            sCommand += " " + sHost + " " + sPort;
//            p = Runtime.getRuntime().exec(sCommand);                 
            //Funcion que mata el  proceso en un tiempo determinado(timeout)
//            waitForOrKill(p, timeout, sCuenta, dNow);
//            
//            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
//            String line = reader.readLine();
//            sRes += line;
//            while (line != null) {
//                line = reader.readLine();
//                if(line != null)
//                    sRes += line;
//            }
           
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage()); 
            String sAux = e.getMessage();
            if(sAux.length() > 450){
                sAux.substring(0,450);
            }
            GeneracionFacturacionMngr.hisError(sCuenta + " " + sAux , dNow, "Envio de Correos", "Accion de enviar correos", null);
            throw new Exception("Imposible enviar el correo: " + e.getMessage());
        }
        log.debug("FIN DE JAR ENVIO DE CORREO: " + sRes);
        if(!"Resultado: CORRECTO".equals(sRes)){
        	//CHECK THIS
            String sAux = sRes;
            if(sAux.length() > 450){
                sAux.substring(0,450);
            }
            GeneracionFacturacionMngr.hisError(sCuenta + " " + sAux, dNow, "Envio de Correos", "Accion de enviar correo de una cuenta", null);
            throw new Exception("Imposible enviar el correo: " + sRes); 
        }
    }
    
    private static final String INVOICE_ACC="SELECT hi.ACC_ID FROM HIS_INVOICE hi WHERE hi.INVOICE_ID = ?";
    
    public static String getAccById(String invoiceId) throws SQLException {
        List lParams = new ArrayList();
        HashMap hmTmp = new HashMap();
        lParams.add(invoiceId);
        List lTmp = 
            HisInvoiceDAO.select(INVOICE_ACC, lParams, null, 
                                   new ConnectorVO());
        String accId = "";
        if (lTmp.size() > 0){
            hmTmp = (HashMap)lTmp.get(0);
            accId = String.valueOf((Double)hmTmp.get("ACC_ID"));
            if(accId.indexOf(".") > 0)
                accId = accId.substring(0, accId.indexOf("."));
        }
        return accId;
    }
    public static String getStatusById(String accId, String status) throws SCAException {
        return CfdiControlStatusDAO.getStatus(accId, "", status);
    }
    public static void insertStatusById(String accId,String status) throws SQLException {
        CfdiControlStatusDAO.insertaEstado(status, accId, "");
    }

    public static void deleteStatusById(String accId,String status) throws SQLException {
        CfdiControlStatusDAO.borrarEstado(accId, status, "");
    }
    
    private static final String PERIOD_NOW =
    "SELECT cp.ccc_period PERIODO_ACTUAL, pp.CCC_PERIOD_ANT PERIODO_ANTERIOR\n" + 
    "\n" + 
    "  FROM accounts a, lots l, current_period cp, previous_period pp\n" + 
    "\n" + 
    "WHERE 1 = 1\n" + 
    "\n" + 
    "   AND a.lot_id = l.lot_id\n" + 
    "\n" + 
    "   AND cp.sub_id = l.sub_id\n" + 
    "\n" + 
    "   AND cp.sec_id = l.sec_id\n" + 
    "\n" + 
    "   AND pp.sub_id = l.sub_id\n" + 
    "\n" + 
    "   AND pp.sec_id = l.sec_id\n" + 
    "\n" + 
    "   AND a.acc_id = ?";

    public static HashMap getPeriods(String accId) throws SCAException {
        try{
            List lParams = new ArrayList();
            lParams.add(accId);
            List lRet = AccountsDAO.select(PERIOD_NOW,lParams,null, new ConnectorVO());
            if (lRet.size() > 0)
                return (HashMap)lRet.get(0);
            return new HashMap();
        } catch(SQLException e) {
            throw new SCAException(e);
        }
    }
    
    private static final String GET_LAST_MOV_INVOICE =
        "SELECT INVOICE_ID\n" +  
        "FROM MOVEMENTS\n" + 
        "WHERE 1=1\n" + 
        "AND ACC_ID = ?\n" + 
        "AND MOV_APPLY_PERIOD = ?";
    
    public static List getLastMovInvoice(String accId,String period)throws SQLException {
        List lParams = new ArrayList();
        lParams.add(accId);
        lParams.add(period);
        return DataAccessObject.select(GET_LAST_MOV_INVOICE, lParams, null, new ConnectorVO());
    }
}
