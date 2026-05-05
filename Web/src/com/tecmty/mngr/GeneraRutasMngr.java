package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.mariadb.MariaConnectorVO;
import com.tecmty.mariadb.MariaDataAccessObject;
import com.tecmty.mariadb.bean.LectureDO;
import com.tecmty.mariadb.dao.LecturesDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.GenerarRutasForm;
import com.tecmty.util.AESEncryption;
import com.tecmty.util.ComboBean;
import com.tecmty.util.StringUtil;
import com.tecmty.util.xmlDefinition.DatosLectura;

import java.io.FileOutputStream;
import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.text.DecimalFormat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;

import org.jdom.Document;
import org.jdom.Element;
import org.jdom.output.Format;
import org.jdom.output.XMLOutputter;


public class GeneraRutasMngr {
    private static Log log = LogFactory.getLog(GeneraRutasMngr.class);
    
    private static List buildRowsForFind(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            RutasVO doFilter = new RutasVO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    private static final String SEARCH_LECTURES_SUMMARY = "\n" + 
    "SELECT cp.ccc_period current_period\n" + 
    "     , np.ccc_period_nxt next_period\n" + 
    "     , DECODE(ls.ccal_id, NULL, 0, 1) resultado\n" + 
    "FROM   current_period cp INNER JOIN next_period np\n" + 
    "       ON cp.sec_id = np.sec_id AND cp.sub_id = np.sub_id\n" + 
    "       LEFT JOIN lectures_summary ls\n" + 
    "       ON  cp.sec_id = ls.sec_id\n" + 
    "       AND cp.sub_id = ls.sub_id\n" + 
    "       AND ls.ccal_id = cp.ccc_period\n" + 
    "WHERE  cp.sub_id = ? AND cp.sec_id = ?\n";

    public static void checkLecturesSummary(GenerarRutasForm fRoutes, HttpServletRequest request) {
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(fRoutes.getSubsistema().trim())));
        lParams.add(new Long(Long.parseLong(fRoutes.getSector().trim())));

        List lRet = new ArrayList();
        try {
            lRet = DataAccessObject.select(SEARCH_LECTURES_SUMMARY, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }        
        if (lRet.size() <= 0) {
            log.error("No se encontro el periodo");
            request.setAttribute("errorPeriodo", "error");
            return;
        }        
        HashMap tmpHm = (HashMap)lRet.get(0);
        String sCurrentPeriod = (String)tmpHm.get("CURRENT_PERIOD");
        String sNextPeriod = (String)tmpHm.get("NEXT_PERIOD");
        Double dResultado = (Double)tmpHm.get("RESULTADO");

        List lTmp;
        lTmp = new ArrayList();
        try {
            lTmp = buildRowsForFind(fRoutes);
        } catch (SCAException e) {
             log.error(e.getMessage());
        }
        List lRutas;
        lRutas = new ArrayList();
        for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
            RutasVO doFilter = (RutasVO)it.next();
            lRutas.add(new Long(doFilter.getSubRouteId()));
        }
        fRoutes.setRutasSeleccionadas(lRutas);
        
        if (dResultado.doubleValue() == 1d) {
            fRoutes.setPeriodo(sNextPeriod);
            request.setAttribute("lecturesSummary", "El periodo " + sCurrentPeriod + " ya fue leído. ¿Desea transferir la información del periodo " + sNextPeriod + "?");
        } else if (dResultado.doubleValue() == 0d) {
            fRoutes.setPeriodo(sCurrentPeriod);
            request.setAttribute("lecturesSummary", "¿Desea transferir la información del periodo " + sCurrentPeriod + "?");
        }
    }
    
    private static final String SEARCH_LECTURES_MARIADB = "\n" + 
    "SELECT 1 resultado\n" + 
    "FROM   lectura l\n" + 
    "WHERE  l.periodo = ? AND l.sub_id = ? AND l.sec_id = ? AND l.subroute_id = ?\n";

    public static void checkMariadbLectures(GenerarRutasForm fRoutes, HttpServletRequest request) {
        String periodo = fRoutes.getPeriodo();
        Long subsistema = new Long(Long.parseLong(fRoutes.getSubsistema().trim()));
        Long sector = new Long(Long.parseLong(fRoutes.getSector().trim()));

        try {
            String mariadbUrl = ConstantsMngr.getGeneralParameter("MARIADB_URL");

            String rutas = "";
            boolean bExistsLectures = false;
            List lRutas = fRoutes.getRutasSeleccionadas();
            for (Iterator it = lRutas.iterator(); it.hasNext(); ) {
                Long subruta = (Long)it.next();
                List lParams = new ArrayList();
                lParams.add(periodo);
                lParams.add(subsistema);
                lParams.add(sector);
                lParams.add(subruta); //route
                List lRet = MariaDataAccessObject.select(SEARCH_LECTURES_MARIADB, lParams, null, new MariaConnectorVO(mariadbUrl));
                if (lRet.size() > 0) {
                    bExistsLectures = true;
                    rutas += "-R" + StringUtil.lPad("00", "" + subsistema) + StringUtil.lPad("00", "" + sector) + StringUtil.lPad("00", "" + subruta) + "\\r\\n";
                }
            }

            if (bExistsLectures) {
                request.setAttribute("lecturesMariadb", 
                                     "En el periodo " + periodo + " ya fue transferida la información para esta(s) ruta(s):\\r\\n" + 
                                     rutas + 
                                     "¿Desea sobrescribir la información?");
                //borrar los registros si dicen que si
            } else {
                fRoutes.setAxn("transferFinal");
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }
    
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
            for (Iterator it = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(RutasVO.buildFromVO(hmTmp));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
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

    private static final String GENPARAMS_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'FACT_PDA_PATH'";

    private static List getParameters() throws SQLException {
        return DataAccessObject.select(GENPARAMS_SQL, null, new ConnectorVO());
    }
    
    private static final String SQL_UPSERT_CUENTAS = "\n" + 
    "INSERT INTO account(cuenta_id,calle,colonia,municipio,nombre_cliente,num_medidor,numero_int,numero,zip_code, status,localizacion)\n" + 
    "VALUES (?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?,\n" + 
    "       ?) ON duplicate KEY\n" + 
    "UPDATE calle=VALUES(calle),\n" + 
    "       colonia=VALUES(colonia),\n" + 
    "       municipio=VALUES(municipio),\n" + 
    "       nombre_cliente=VALUES(nombre_cliente),\n" + 
    "       num_medidor=VALUES(num_medidor),\n" + 
    "       numero_int=VALUES(numero_int),\n" + 
    "       numero=VALUES(numero),\n" + 
    "       zip_code=VALUES(zip_code),\n" + 
    "       status=VALUES(status),\n" + 
    "       localizacion=VALUES(localizacion)\n";
    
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
    "         LA.LECT_LECTURE LECTURE, LA.ANM_INFO_1_ID INFO, LA.LECT_STATUS, /*Periodo*/ ? CCC_PERIOD,\n" + 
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
    "         LEFT JOIN LECTURES LA\n" + 
    "         ON (    LA.ACC_ID = A.ACC_ID\n" + 
    "             AND LA.CCAL_ID = TO_CHAR (ADD_MONTHS (TO_DATE (/*Periodo*/ ?, 'YYYYMM'), -1), 'YYYYMM')\n" + 
    "            )\n" + 
    "         LEFT JOIN LECTURES LYL\n" + 
    "         ON (    LYL.ACC_ID = A.ACC_ID\n" + 
    "             AND LYL.CCAL_ID = TO_CHAR (ADD_MONTHS (TO_DATE (/*Periodo*/ ?, 'YYYYMM'), -12), 'YYYYMM')\n" + 
    "            )\n" + 
    "         LEFT JOIN WORK_ORDER WO\n" + 
    "         ON (    A.ACC_ID = WO.ACC_ID\n" + 
    "             AND WO.WO_TYPE IN (?, ?)\n" + 
    "             AND (WO_STATUS = ?/* OR (WO_STATUS = ? AND WO_PDA = ?)*/)\n" + 
    "            )\n" + 
    "         INNER JOIN CAT_RATES CR ON( CR.RTE_ID = A.RTE_ID )\n" + 
    "ORDER BY LEVEL2\n";

    public static void transferRutaToMariaDB(long subsistema, long ruta, long subruta, String periodo, String key) throws SQLException {
        Connection con = null;
        DecimalFormat format = new DecimalFormat();
        PreparedStatement stmt = null;
        String subsistemaString = Long.toString(subsistema);
        String rutaString = Long.toString(ruta);
        String subRutaString = Long.toString(subruta);
        //String periodo = ConstantsMngr.getCurrentPeriod(subsistemaString, rutaString);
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
            String mariaDBUrl = ConstantsMngr.getGeneralParameter("MARIADB_URL");
            MariaConnectorVO params = new MariaConnectorVO();
            ConnectorVO params2 = new ConnectorVO();
            log.debug("Conectando a maria DB " + params.getUrlStr() + " " + params.getDoSchema() + " " + params.getPassword() + " " + params.getDataSourceName() + " " + params.getDataSourceConnection() + " " + params.getDriver());
            con = DBConnector.getConnection(mariaDBUrl, params.getDoSchema(), params.getPassword(), params.getDataSourceName(), params.getDataSourceConnection(), params.getDriver());
            log.debug("Conectando a Oracle " + params2.getUrl_Str() + " " + params2.getDoSchema() + " " + params2.getPassword() + " " + params2.getDataSourceName() + " " + params2.getDataSourceConnection() + " " + params2.getDriver());
            Connection con2 = DBConnector.getConnection(params2.getUrl_Str(), params2.getDoSchema(), params2.getPassword(), params2.getDataSourceName(), params2.getDataSourceConnection(), params2.getDriver());
            log.debug("SQL " + SQL_TO_MARIADB);
            stmt = con2.prepareStatement(SQL_TO_MARIADB);
            stmt.setString(1, periodo);
            stmt.setLong(2, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(3, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setLong(4, subsistema);
            stmt.setLong(5, ruta);
            stmt.setLong(6, subruta);
            //stmt.setLong(7,Constants.CAC_ID_CUENTAS_CONGELADAS);
            stmt.setLong(7, Constants.CAC_ID_CUENTAS_DE_ORDEN);
            stmt.setString(8, periodo);
            stmt.setString(9, periodo);
            stmt.setLong(10, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(11, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setString(12, Constants.POR_IMPRIMIR);
            //stmt.setString(13, Constants.EN_CAMPO);
            //stmt.setString(14, Constants.EN_PDA);
            log.debug("ejecutando query");
            rset = stmt.executeQuery();
            LectureDO doFilter = new LectureDO();
            doFilter.setSecId(ruta);
            doFilter.setSubId(subsistema);
            doFilter.setSubrId(subruta);
            doFilter.setPeriodo(periodo);
            LecturesDAO.delete(doFilter, con);
            double lastYearConsumption, percentConsumption, altoConsumo, bajoConsumo;
            format.applyPattern("#.####");
            String mariadbUrl = ConstantsMngr.getGeneralParameter("MARIADB_URL");
            int i = 1;
            log.debug("antes de while");
            while (rset.next()) {
                log.debug("Inside de while");
                //com.tecmty.mariadb.bean.AccountsDO account = new com.tecmty.mariadb.bean.AccountsDO();
                //account.setCalle(rset.getString("LOT_STREET") != null ? rset.getString("LOT_STREET") : " ");
                //account.setColonia(rset.getString("RZN_NAME") != null ? rset.getString("RZN_NAME") : " ");
                //account.setCuentaId(Long.parseLong(rset.getString("CUENTA") != null ? rset.getString("CUENTA") : "0"));
                //account.setMunicipio(rset.getString("LOT_CITY") != null ? rset.getString("LOT_CITY") : " ");
                //account.setLoc(rset.getString("LOCALIZACION") != null ? rset.getString("LOCALIZACION") : " ");
                //account.setNombreCliente(rset.getString("NOMBRE_CLIENTE") != null ? rset.getString("NOMBRE_CLIENTE") : " ");
                //account.setNumero(rset.getString("LOT_STREET_NUM") != null ? rset.getString("LOT_STREET_NUM") : " ");
                //account.setNumeroInt(rset.getString("LOT_STREET_NUM_INT") != null ? rset.getString("LOT_STREET_NUM_INT") : " ");
                //account.setNumMedidor(rset.getString("MET_ID") != null ? rset.getString("MET_ID") : "-");
                //account.setStatus(rset.getString("STATUS") != null ? rset.getString("STATUS") : " ");
                //account.setZipCode(rset.getString("ZIP_CODE") != null ? rset.getString("ZIP_CODE") : " ");                

                List lParams = new ArrayList();
                lParams.add(new Long(Long.parseLong(rset.getString("CUENTA") != null ? rset.getString("CUENTA") : "0")));
                lParams.add(rset.getString("LOT_STREET") != null ? rset.getString("LOT_STREET") : " ");
                lParams.add(rset.getString("RZN_NAME") != null ? rset.getString("RZN_NAME") : " ");
                lParams.add(rset.getString("LOT_CITY") != null ? rset.getString("LOT_CITY") : " ");
                lParams.add(rset.getString("NOMBRE_CLIENTE") != null ? rset.getString("NOMBRE_CLIENTE") : " ");
                lParams.add(rset.getString("MET_ID") != null ? rset.getString("MET_ID") : "-");
                lParams.add(rset.getString("LOT_STREET_NUM_INT") != null ? rset.getString("LOT_STREET_NUM_INT") : " ");
                lParams.add(rset.getString("LOT_STREET_NUM") != null ? rset.getString("LOT_STREET_NUM") : " ");
                lParams.add(rset.getString("ZIP_CODE") != null ? rset.getString("ZIP_CODE") : " ");
                lParams.add(rset.getString("STATUS") != null ? rset.getString("STATUS") : " ");
                lParams.add(rset.getString("LOCALIZACION") != null ? rset.getString("LOCALIZACION") : " ");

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
                //lecture.setAnomalia(Long.parseLong(rset.getString("ANOMALIA") != null ? rset.getString("ANOMALIA") : "0"));
                lecture.setMbrId(Long.parseLong(rset.getString("MBR_ID") != null ? rset.getString("MBR_ID") : "0"));
                //lecture.setClaveInfoId(Long.parseLong(rset.getString("INFO") != null ? rset.getString("INFO") : "0"));
                lecture.setComentarios(rset.getString("LECT_COM") != null ? rset.getString("LECT_COM") : " ");
                AESEncryption.encryptDG("" + altoConsumo, key);
                lecture.setConsumoAlto(AESEncryption.getEncryptedString());
                AESEncryption.encryptDG("" + bajoConsumo, key);
                lecture.setConsumoBajo(AESEncryption.getEncryptedString());
                AESEncryption.encryptDG("" + lastYearConsumption, key);
                lecture.setConsumoPromedio(AESEncryption.getEncryptedString());
                lecture.setCorte(rset.getString("CORTE") != null ? rset.getString("CORTE") : "0");
                lecture.setCuentaId(Long.parseLong(rset.getString("CUENTA") != null ? rset.getString("CUENTA") : "0"));
                /*lecture.setGPSLatitud(Long.parseLong(rset.getString("GPS_LAT")!=null?rset.getString("GPS_LAT"):"0"));
                lecture.setGPSLongitud(Long.parseLong(rset.getString("GPS_LON")!=null?rset.getString("GPS_LON"):"0"));*/
                lecture.setLectura(0);
                AESEncryption.encryptDG((rset.getString("LAST_LECTURE") != null ? rset.getString("LAST_LECTURE") : "0"), key);
                log.info(AESEncryption.getEncryptedString());
                lecture.setLecturaAnterior(AESEncryption.getEncryptedString());
                lecture.setLecuristaId(Long.parseLong(rset.getString("RDR_ID") != null ? rset.getString("RDR_ID") : "0"));
                lecture.setModifiedStatus(rset.getString("LECT_STATUS") != null ? rset.getString("LECT_STATUS") : " ");
                lecture.setPeriodo(rset.getString("CCC_PERIOD") != null ? rset.getString("CCC_PERIOD") : " ");
                //lecture.setPeriodo(periodo != null ? periodo : " ");
                log.info(rset.getString("RECONEXION"));
                lecture.setReconexion(rset.getString("RECONEXION") != null ? rset.getString("RECONEXION") : " ");
                lecture.setSecId(ruta);
                lecture.setOrder(Long.parseLong(String.valueOf(i)));
                lecture.setSubId(subsistema);
                lecture.setSubrId(subruta);
                lecture.setTipoContrato(rset.getString("TIPO_CONTRATO") != null ? rset.getString("TIPO_CONTRATO") : " ");
                lecture.setWO(Long.parseLong(rset.getString("WO_ID") != null ? rset.getString("WO_ID") : "0"));
                int iRet = MariaDataAccessObject.executeUpdate(SQL_UPSERT_CUENTAS, lParams, con, new MariaConnectorVO(mariadbUrl));
                //com.tecmty.mariadb.dao.AccountsDAO.replace(account, con);
                LecturesDAO.insert(lecture, con);
                i++;
            }
            con.commit();

        } catch (SQLException e) {
            try {
                log.error("error " + e.getMessage(), e);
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
        "INNER JOIN ACCOUNTS A ON (R.ACC_ID = A.ACC_ID AND A.CAC_ID NOT IN (?))   " + 
        "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)   " + 
        "LEFT JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID)   " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE R ON (R.RZN_ID = L.RZN_ID)   " + 
        "/*LEFT JOIN (SELECT   ACC_ID, MAX (CCAL_ID) MAX_CCAL_ID FROM LECTURES GROUP BY ACC_ID)CCAL ON (CCAL.ACC_ID = A.ACC_ID)   " + 
        "LEFT JOIN LECTURES LA ON (LA.ACC_ID = A.ACC_ID AND LA.CCAL_ID = CCAL.MAX_CCAL_ID)*/ " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID) " +
        "LEFT  JOIN LECTURES LA  ON (LA.ACC_ID = A.ACC_ID AND LA.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM')) " +
        "LEFT JOIN WORK_ORDER WO " + 
        "ON ( A.ACC_ID = WO.ACC_ID AND WO.WO_TYPE IN (?,?) AND (WO_STATUS = ? OR (WO_STATUS = ? AND WO_PDA = ?) ) ) " +
        "ORDER BY LEVEL2 ";

    private static final String UPDATE_WO_PDA = 
        "UPDATE WORK_ORDER SET WO_STATUS = ?, WO_PDA = ? ";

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
        XMLOutputter out = new XMLOutputter(Format.getPrettyFormat());
        try {
            List regs = getParameters();
            HashMap map;
            map = (HashMap)regs.get(0);
            String path = (String)map.get("VALUE");
            FileOutputStream file = new FileOutputStream(path + "R" + subsistemaString + rutaString + subRutaString + ".xml");
            con = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD, Constants.DATASOURCE_NAME, Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            stmt = con.prepareStatement(SQL_SELECT_PDA_XML);
            stmt.setLong(1, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(2, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setLong(3, subsistema);
            stmt.setLong(4, ruta);
            stmt.setLong(5, subruta);
            //stmt.setLong(6,Constants.CAC_ID_CUENTAS_CONGELADAS);
            stmt.setLong(6, Constants.CAC_ID_CUENTAS_DE_ORDEN);
            stmt.setLong(7, Constants.TIPO_ORDEN_CORTE);
            stmt.setLong(8, Constants.TIPO_ORDEN_RECONEXION);
            stmt.setString(9, Constants.POR_IMPRIMIR);
            stmt.setString(10, Constants.EN_CAMPO);
            stmt.setString(11, Constants.EN_PDA);
            rset = stmt.executeQuery();
            Element eRaiz = new Element("main");
            DatosLectura tags = new DatosLectura();
            //Variable que almacena los Id's de Orden de Trabajo que serán actualizados.
            String sUpdate = "";
            List lParams = new ArrayList();
            double avgConsumption, percentConsumption, altoConsumo, bajoConsumo;
            while (rset.next()) {
                Element data = new Element("DATA_RECORD");
                Element subId = new Element(tags.tagSub());
                subId.setText(rset.getString("SUB_ID") != null && rset.getString("SUB_ID").trim().length() > 0 ? rset.getString("SUB_ID") : "-");
                Element secId = new Element(tags.tagSec());
                secId.setText(rset.getString("SEC_ID") != null && rset.getString("SEC_ID").trim().length() > 0 ? rset.getString("SEC_ID") : "-");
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
                Element corte = new Element(tags.tagCorte());
                corte.setText(rset.getString("CORTE") != null && rset.getString("CORTE").trim().length() > 0 ? rset.getString("CORTE") : "-");
                Element reconexion = new Element(tags.tagReconexion());
                reconexion.setText(rset.getString("RECONEXION") != null && rset.getString("RECONEXION").trim().length() > 0 ? rset.getString("RECONEXION") : "-");
                Element woId = new Element(tags.tagWo());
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
                if (rset.getString("WO_ID") != null) {
                    if (!sUpdate.equals(""))
                        sUpdate += ", ";
                    sUpdate += "?";
                    lParams.add(rset.getString("WO_ID"));
                }
            }

            //Update de Ordenes de trabajo. Les pone el status EN CAMPO
            if (lParams.size() > 0) {
                lParams.add(0, Constants.EN_PDA);
                lParams.add(0, Constants.EN_CAMPO);
                String sSQL = UPDATE_WO_PDA + "WHERE WO_ID IN ( " + sUpdate + " ) ";
                DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
            }

            Document docNuevo = new Document();
            docNuevo.addContent(eRaiz);
            out.output(docNuevo, file);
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
    //Metodo general para sincronizar la informacion de catalogos, de aquí se hace la conexion a oracle para las busquedas y la conexion a maria db
     //para el commit de la transaccion
    
     public static void transferInfoToMariaDB() throws Exception {
         //Conexion a oracle
         Connection conn = null;
         conn = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                 Constants.PASSWORD, Constants.DATASOURCE_NAME, Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
         //Conexion a maria DB
         Connection con = null;
         String mariaDBUrl = ConstantsMngr.getGeneralParameter("MARIADB_URL");
         MariaConnectorVO params = new MariaConnectorVO();
         //Consulta los lecturistas, y los inserta o actualiza    
         try {
             con = DBConnector.getConnection(mariaDBUrl, params.getDoSchema(), params.getPassword(), params.getDataSourceName(), params.getDataSourceConnection(), params.getDriver());
      
         transferirLecturista(conn, con, mariaDBUrl);
         transferirAnomalias(conn, con, mariaDBUrl);
         transferirAnomaliasInformativas(conn, con, mariaDBUrl);
         transferirSectors(conn, con, mariaDBUrl);
         transferirSubsystem(conn, con, mariaDBUrl);
         transferirSubroute(conn, con, mariaDBUrl);
         con.commit();
         } catch (SQLException e) {
              // TODO
              log.debug(e.getMessage());
              con.rollback();
              throw e;
          } finally {
             conn.close();
             con.close();
          }
     
      }
      
    // Transferir Lecturistas
    
     private static final String SQL_GET_LECTURISTAS ="" +
     "select cu.user_id usuario_id, r.rdr_id lecturista_id, \n" +
     "cu.LASTNAME1 || ' ' || cu.LASTNAME2 apellido, cu.name nombre, \n" +
     "r.password contrasenia, cu.STATUS status\n" +
     "from cat_users cu, readers r\n" +
     "where 1=1\n" +
     "and cu.user_id = r.user_id\n" +
     "and cu.status = ?";
    
     private static final String SQL_UPSERT_LECTURISTAS = "\n" +
     "INSERT INTO LECTURISTA(USUARIO_ID, LECTURISTA_ID, APELLIDO, NOMBRE, CONTRASENIA, STATUS)\n" +
     "VALUES (?,\n" +
     "       ?,\n" +
     "       ?,\n" +
     "       ?,\n" +
     "       ?,\n" +
     "       ?) ON duplicate KEY\n" +
     "UPDATE apellido=VALUES(apellido),\n" +
     "       nombre=VALUES(nombre),\n" +
     "       contrasenia=VALUES(contrasenia),\n" +
     "       status=VALUES(status)";
    
    public static void transferirLecturista(Connection conn, Connection con, String mariaDBUrl) throws Exception {
    
        int iRet = 0;
        List lParamsGL = new ArrayList();
        lParamsGL.add(Constants.ACTIVO);
        
        for(Iterator it = DataAccessObject.select(SQL_GET_LECTURISTAS, lParamsGL, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
            HashMap hmTmp = (HashMap)it.next();
            List lParamsLecturista = new ArrayList();
            lParamsLecturista.add((String)hmTmp.get("USUARIO_ID")!= null ? (String)hmTmp.get("USUARIO_ID") : "" );
            lParamsLecturista.add(hmTmp.get("LECTURISTA_ID")!= null ? hmTmp.get("LECTURISTA_ID"): "");
            lParamsLecturista.add((String)hmTmp.get ("APELLIDO")!= null ?(String)hmTmp.get("APELLIDO"): "");
            lParamsLecturista.add((String)hmTmp.get("NOMBRE")!= null ?(String)hmTmp.get("NOMBRE"): " ");
            lParamsLecturista.add((String)hmTmp.get("CONTRASENIA")!= null ?(String)hmTmp.get("CONTRASENIA"): "");
            lParamsLecturista.add((String)hmTmp.get("STATUS")!= null ?(String)hmTmp.get("STATUS"): " ");
                   
            iRet += MariaDataAccessObject.executeUpdate(SQL_UPSERT_LECTURISTAS, lParamsLecturista, con, new MariaConnectorVO(mariaDBUrl));
        }
    }
    
    // Transferir Anomalias
    
     private static final String SQL_GET_ANOMALIAS ="" +
     "select anm_id anomalia_id, anm_description anomalia_descripcion\n" +
     "from cat_anomalies\n" +
     "where 1=1 \n" +
     "and anm_status = ?";
    
     private static final String SQL_UPSERT_ANOMALIAS = "\n" +
     "INSERT INTO ANOMALIA(ANOMALIA_ID, ANOMALIA_DESCRIPCION)\n" +
     "VALUES (?,\n" +
     "       ?) ON duplicate KEY\n" +
     "UPDATE anomalia_id=VALUES(ANOMALIA_ID),\n" +
     "       anomalia_descripcion=VALUES(ANOMALIA_DESCRIPCION)";
    
    public static void transferirAnomalias(Connection conn, Connection con, String mariaDBUrl) throws Exception {
    
        int iRet = 0;
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        
        for(Iterator it = DataAccessObject.select(SQL_GET_ANOMALIAS, lParams, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
            HashMap hmTmp = (HashMap)it.next();
            List lParamsAnomalia = new ArrayList();
            lParamsAnomalia.add(new Long(((Double)hmTmp.get("ANOMALIA_ID")).longValue() != 0 ? ((Double)hmTmp.get("ANOMALIA_ID")).longValue() : 0 ));
            lParamsAnomalia.add((String)hmTmp.get("ANOMALIA_DESCRIPCION")!= null ? (String)hmTmp.get("ANOMALIA_DESCRIPCION"): "");
                    
            iRet += MariaDataAccessObject.executeUpdate(SQL_UPSERT_ANOMALIAS, lParamsAnomalia, con, new MariaConnectorVO(mariaDBUrl));
        }
    }
    // Transferir Anomalias Informativas
    
    private static final String SQL_GET_ANOMALIAS_INFORMATIVAS ="" +
    "select anm_info_id CLAVE_INFORMATIVA_ID, anm_info_description CLAVE_INFORMATIVA_DESCRIPCION\n" +
    "from cat_anomalies_info\n" +
    "where 1=1 \n" +
    "and anm_info_status = ?";
    
    private static final String SQL_UPSERT_ANOMALIAS_INFORMATIVAS = "\n" +
    "INSERT INTO CLAVE_INFORMATIVA(CLAVE_INFORMATIVA_ID, CLAVE_INFORMATIVA_DESCRIPCION)\n" +
    "VALUES (?,\n" +
    "       ?) ON duplicate KEY\n" +
    "UPDATE CLAVE_INFORMATIVA_ID=VALUES(CLAVE_INFORMATIVA_ID),\n" +
    "       CLAVE_INFORMATIVA_DESCRIPCION=VALUES(CLAVE_INFORMATIVA_DESCRIPCION)";
    
    public static void transferirAnomaliasInformativas(Connection conn, Connection con, String mariaDBUrl) throws Exception {
    
       int iRet = 0;
       List lParams = new ArrayList();
       lParams.add(Constants.ACTIV);
       
       for(Iterator it = DataAccessObject.select(SQL_GET_ANOMALIAS_INFORMATIVAS, 
           lParams, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
           HashMap hmTmp = (HashMap)it.next();
           List lParamsAnomalia = new ArrayList();
           lParamsAnomalia.add(new Long(((Double)hmTmp.get("CLAVE_INFORMATIVA_ID")).longValue() != 0 ? 
                ((Double)hmTmp.get("CLAVE_INFORMATIVA_ID")).longValue() : 0 ));
           lParamsAnomalia.add((String)hmTmp.get("CLAVE_INFORMATIVA_DESCRIPCION")!= null ? 
               (String)hmTmp.get("CLAVE_INFORMATIVA_DESCRIPCION"): "");    
           iRet += MariaDataAccessObject.executeUpdate(SQL_UPSERT_ANOMALIAS_INFORMATIVAS, 
               lParamsAnomalia, con, new MariaConnectorVO(mariaDBUrl));
       }
    }
    
    // Transferir Sectors
    
     private static final String SQL_GET_SECTORS ="" +
     "select sec_id, sec_name sec_descripcion\n" +
     "from sectors";
    
     private static final String SQL_UPSERT_SECTORS = "\n" +
     "INSERT INTO SEC(SEC_ID, SEC_DESCRIPCION)\n" +
     "VALUES (?,\n" +
     "       ?) ON duplicate KEY\n" +
     "UPDATE sec_id=VALUES(SEC_ID),\n" +
     "       sec_descripcion=VALUES(SEC_DESCRIPCION)";
    
    public static void transferirSectors(Connection conn, Connection con, String mariaDBUrl) throws Exception {
    
        int iRet = 0;
        List lParams = new ArrayList();
       
        for(Iterator it = DataAccessObject.select(SQL_GET_SECTORS, lParams, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
            HashMap hmTmp = (HashMap)it.next();
            List lParamsSec = new ArrayList();
            lParamsSec.add(hmTmp.get("SEC_ID")!= null ? hmTmp.get("SEC_ID") : "" );
            lParamsSec.add((String)hmTmp.get("SEC_DESCRIPCION")!= null ? (String)hmTmp.get("SEC_DESCRIPCION"): "");
                    
            iRet += MariaDataAccessObject.executeUpdate(SQL_UPSERT_SECTORS, lParamsSec, con, new MariaConnectorVO(mariaDBUrl));
        }
    }
    
    // Transferir Subsistema
    
     private static final String SQL_GET_SUBSISTEMA ="" +
     "select sub_name sub_descripcion, sub_id\n" +
     "from subsystem";
    
     private static final String SQL_UPSERT_SUBSISTEMA = "\n" +
     "INSERT INTO SUB(SUB_DESCRIPCION, SUB_ID)\n" +
     "VALUES (?,\n" +
     "       ?) ON duplicate KEY\n" +
     "UPDATE sub_descripcion=VALUES(SUB_DESCRIPCION),\n" +
     "       sub_id=VALUES(SUB_ID)";
    
    public static void transferirSubsystem(Connection conn, Connection con, String mariaDBUrl) throws Exception {
    
        int iRet = 0;
        List lParams = new ArrayList();
       
        for(Iterator it = DataAccessObject.select(SQL_GET_SUBSISTEMA, lParams, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
            HashMap hmTmp = (HashMap)it.next();
            List lParamsSub = new ArrayList();
            lParamsSub.add((String)hmTmp.get("SUB_DESCRIPCION")!= null ? (String)hmTmp.get("SUB_DESCRIPCION") : "" );
            lParamsSub.add(hmTmp.get("SUB_ID")!= null ? hmTmp.get("SUB_ID"): "");
                    
            iRet += MariaDataAccessObject.executeUpdate(SQL_UPSERT_SUBSISTEMA, lParamsSub, con, new MariaConnectorVO(mariaDBUrl));
        }
    }
    
    // Transferir SubRoutes
    
     private static final String SQL_GET_SUBROUTES ="" +
     "select distinct subroute_id subroute_descripcion, subroute_id\n" +
     //", sub_id, route_id sec_id \n" +
     "from routes\n" +
     "order by 1";
    
     private static final String SQL_UPSERT_SUBROUTES = "\n" +
     "INSERT INTO SUBROUTE(SUBROUTE_DESCRIPCION, SUBROUTE_ID)\n" +
     "VALUES (?, ?) ON duplicate KEY\n" +
     "UPDATE SUBROUTE_DESCRIPCION=VALUES(SUBROUTE_DESCRIPCION),\n" +
     "       SUBROUTE_ID=VALUES(SUBROUTE_ID)";
    
    public static void transferirSubroute(Connection conn, Connection con, String mariaDBUrl) throws SQLException, Exception {
    
        int iRet = 0;
        List lParams = new ArrayList();
       
        for(Iterator it = DataAccessObject.select(SQL_GET_SUBROUTES, lParams, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
            HashMap hmTmp = (HashMap)it.next();
            List lParamsSub = new ArrayList();
            lParamsSub.add( new Long(((Double)(hmTmp.get("SUBROUTE_DESCRIPCION"))).longValue() != 0 ? ((Double)(hmTmp.get("SUBROUTE_DESCRIPCION"))).longValue() : 0 ));
            lParamsSub.add(hmTmp.get("SUBROUTE_ID")!= null ? hmTmp.get("SUBROUTE_ID"): "0");
                    
            iRet += MariaDataAccessObject.executeUpdate(SQL_UPSERT_SUBROUTES, lParamsSub, con, new MariaConnectorVO(mariaDBUrl));
        }
    }
}
