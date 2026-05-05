package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LegalDO;
import com.tecmty.db.bean.LegalVO;
import com.tecmty.db.dao.LegalDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.JuridicoForm;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class JuridicoMngr {
    private static Log log = LogFactory.getLog(JuridicoMngr.class);

    public JuridicoMngr() {
    }

    private static String QUERY_DETALLE_SQL = 
        "         SELECT ACC.ACC_ID, CLN.CLN_NAME||' '||CLN.CLN_LNAME_1||' '||CLN.CLN_LNAME_2 AS NOMBRE," + 
        "         CST.STT_EQUIV||' '||L.LOT_STREET||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) AS DIRECCION," + 
        "         CLN.CLN_TEL,LEG.CACT_ID,LEG.COMMENTS,LD.LDEPT_DESCRIPTION,TDAS.TOTAL_AMOUNT+TDAS.TOTAL_AMOUNT_TAX AS SALDO,DM.DUE_MONTHS " + 
        "         FROM ACCOUNTS ACC " + 
        "         INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID) " + 
        "         LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID) " + 
        "         LEFT JOIN LEGAL LEG ON (ACC.ACC_ID = LEG.ACC_ID) " + 
        "         LEFT JOIN LEGAL_DEPARTMENT LD ON (LEG.LDEPT_ID = LD.LDEPT_ID) " + 
        "         LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID) " + 
        "         LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) " + 
        "         LEFT JOIN TOTAL_DUE_ALL_SYSTEM1 TDAS ON (ACC.ACC_ID = TDAS.ACC_ID) " + 
        "         LEFT JOIN DUE_MONTHS DM ON (ACC.ACC_ID = DM.ACC_ID)" + 
        "         WHERE ACC.ACC_ID=?";

    /**
     * @return Regresa una lista con los datos de la cuenta que se muestran en el Detalle
     * @throws SQLException Por si hay un error de SQL 
     */
    public static LegalVO getDetalleCta(long cuenta) {
        List lParams = new ArrayList();
        LegalVO doRet = new LegalVO();
        lParams.add(new Long(cuenta));
        try {
            List lTmp = 
                DataAccessObject.select(QUERY_DETALLE_SQL, lParams, null, 
                                        new ConnectorVO());
            if (lTmp.size() > 0)
                doRet = 
                        LegalVO.buildFromDO((HashMap)lTmp.get(0), new LegalVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return doRet;
    }
    private static String QUERY_ACCIONES_SQL = 
        " SELECT CACT_ID, CACT_DESCRIPTION FROM CAT_ACTION " + 
        " WHERE CACT_STATUS = ? " + " ORDER BY CACT_SORT ASC ";

    /**
     * @return Lista de Acciones del catalogo de acciones
     * @throws SQLException Por si hay un error de SQL
     */
    public static List getAccion() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        List lTmp = 
            DataAccessObject.select(QUERY_ACCIONES_SQL, lParams, null, new ConnectorVO());
        for (Iterator iterator = lTmp.iterator(); iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("CACT_ID")).longValue()), 
                              (String)hmTmp.get("CACT_DESCRIPTION"));
            lRet.add(cbTmp);
        }

        return lRet;
    }
    private static final String QUERY_DESPACHOS_SQL = 
        " SELECT LDEPT_ID, LDEPT_DESCRIPTION FROM LEGAL_DEPARTMENT " + 
        " WHERE LDEPT_STATUS = ? " + " ORDER BY LDEPT_DESCRIPTION ASC ";

    /**
     * @return Lista de Despachos del Catalogo de Despachos 
     * @throws SQLException Por si hay un error de SQL
     */
    public static List getDespacho() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        List lTmp = 
            DataAccessObject.select(QUERY_DESPACHOS_SQL, lParams, null, new ConnectorVO());
        for (Iterator iterator = lTmp.iterator(); iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("LDEPT_ID")).longValue()), 
                              (String)hmTmp.get("LDEPT_DESCRIPTION"));
            lRet.add(cbTmp);
        }

        return lRet;
    }
    private static final String QUERY_CUENTAS_JURIDICO_SQL = 
        "SELECT ACC_ID,SUB_ID,SEC_ID,CREATED_DATETIME,DUE_MONTHS,TOTAL_DUE,DUE_MONTHS_ACTUAL,TOTAL_DUE_AMOUNT_ACTUAL,LDEPT_DESCRIPTION,CACT_DESCRIPTION, ultima_orden from (" + 
        "SELECT " + "L.ACC_ID,LOT.SUB_ID,LOT.SEC_ID," + 
        "L.CREATED_DATETIME,L.DUE_MONTHS," + "L.TOTAL_DUE," + 
        "(SELECT DS.DUE_MONTHS FROM DUE_LAST_SYSTEM1 DS WHERE DS.ACC_ID = ACC.ACC_ID) DUE_MONTHS_ACTUAL," + 
        "(SELECT DS.TOTAL_DUE  FROM DUE_LAST_SYSTEM1 DS WHERE DS.ACC_ID = ACC.ACC_ID) TOTAL_DUE_AMOUNT_ACTUAL," + 
        "(SELECT LDEPT.LDEPT_DESCRIPTION FROM LEGAL_DEPARTMENT LDEPT WHERE LDEPT.LDEPT_ID = L.LDEPT_ID) LDEPT_DESCRIPTION," + 
        "(SELECT CACT.CACT_DESCRIPTION FROM CAT_ACTION CACT WHERE CACT.CACT_ID = L.CACT_ID) CACT_DESCRIPTION, " +
        "last_order.ultima_orden " + 
        "FROM LEGAL L " + 
        "INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = L.ACC_ID) " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "LEFT JOIN last_order ON (last_order.acc_id = l.acc_id ) \n " +
        "WHERE 1 = 1 ";
    private static final String GET_MAX_NUM_REGS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_NUM_REGS'";

    /**
     * Busca en la tabla de Parametros Generales el MAX_NUM_REGS
     * 
     * @return regresa el valor del MAX_NUM_REGS
     */
    public static int getMaxNumRegs() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MAX_NUM_REGS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_NUM_REGS", e);
        }

        return (int)valor;
    }

    /**
     * @param voFilter solo los parametros por los cuales se va a filtrar
     * @return Lista de las cuentas que se encuentran en la tabla de Legal(Juridico)
     * @throws com.tecmty.SCAException
     */
    public static List getCuentasJuridico(LegalVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = QUERY_CUENTAS_JURIDICO_SQL;
        long lTmp = 0;
        double dTmp = 0;
        Date dateTmp = null;

        if (voFilter.getAccId() > 0) {
            sSQL += "AND L.ACC_ID = ? ";
            lParams.add(new Long(voFilter.getAccId()));
        }

        if (voFilter.getStatus() != null) {
            sSQL += " AND STATUS = ? ";
            lParams.add(new String(voFilter.getStatus()));
        }

        if (voFilter.getSubId() > 0) {
            sSQL += "AND SUB_ID = ? ";
            lParams.add(new Long(voFilter.getSubId()));
        }

        if (voFilter.getSecId() > 0) {
            sSQL += "AND SEC_ID = ? ";
            lParams.add(new Long(voFilter.getSecId()));
        }
        
        if (voFilter.getRteId() > 0) {
            sSQL += "AND ACC.RTE_ID = ? ";
            lParams.add(new Long(voFilter.getRteId()));
        }

        if (voFilter.getCactId() > -1) {
            if (voFilter.getCactId() == 0)
                sSQL += "AND CACT_ID IS NULL ";
            else {
                sSQL += "AND CACT_ID = ? ";
                lParams.add(new Long(voFilter.getCactId()));
            }
        }

        if (voFilter.getLdeptId() > -1) {
            if (voFilter.getLdeptId() == 0)
                sSQL += "AND LDEPT_ID IS NULL ";
            else {
                sSQL += "AND LDEPT_ID = ? ";
                lParams.add(new Long(voFilter.getLdeptId()));
            }
        }

        dateTmp = voFilter.getCreatedDateTime();
        if (dateTmp != null) {
            if (voFilter.getCreatedDateTimeFinal() != null) {
                lParams.add(Constants.DATE_FORMAT.format(dateTmp));
                lParams.add(Constants.DATE_FORMAT.format(voFilter.getCreatedDateTimeFinal()));
                sSQL += 
                        "AND TRUNC (L.CREATED_DATETIME ) >= TRUNC(TO_DATE(?,'dd/mm/yyyy'))";
                sSQL += 
                        " AND TRUNC (L.CREATED_DATETIME ) <= TRUNC(TO_DATE(?,'dd/mm/yyyy')) ";

            } else {
                sSQL += 
                        "AND TRUNC(L.CREATED_DATETIME) = TRUNC(TO_DATE(?,'dd/mm/yyyy')) ";
                lParams.add(Constants.DATE_FORMAT.format(dateTmp));
            }
        }


        sSQL += "order by ACC.ACC_ID ) WHERE ROWNUM <= " + getMaxNumRegs();
        lTmp = voFilter.getDueMonths();
        if (lTmp != -1) {
            if (voFilter.getDueMonthsFinal() > 0) {
                lParams.add(new Long(lTmp));
                lParams.add(new Long(voFilter.getDueMonthsFinal()));
                sSQL += " AND DUE_MONTHS BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND DUE_MONTHS = ?";
                lParams.add(new Long(lTmp));
            }
        }

        dTmp = voFilter.getTotalDue();
        if (dTmp != 0) {
            if (voFilter.getSaldoFinal() > 0) {
                lParams.add(new Double(dTmp));
                lParams.add(new Double(voFilter.getSaldoFinal()));
                sSQL += " AND TOTAL_DUE BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND TOTAL_DUE = ?";
                lParams.add(new Double(dTmp));
            }
        }
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, getMaxNumRegs(), 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(LegalVO.buildFromDO(hmTmp, new LegalVO()));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    private static final String QUERY_DESPACHOSACTUALES_SQL = 
        " SELECT LDEPT_DESCRIPTION,ACC_ID FROM LEGAL_DEPARTMENT LD " + 
        " INNER JOIN LEGAL L ON (L.LDEPT_ID = LD.LDEPT_ID ) " + 
        " WHERE ACC_ID = ? ";

    public static LegalVO getdespachosString(double accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Double(accId));
        LegalVO voRet = new LegalVO();
        try {
            List lTmp = 
                DataAccessObject.select(QUERY_DESPACHOSACTUALES_SQL, lParams, 
                                        null, new ConnectorVO());
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                voRet = LegalVO.buildFromDO(hmRow, new LegalVO());
            }
        } catch (SQLException e) {
            throw e;
        }
        return voRet;
    }

    private static final String QUERYBOOL = 
        " SELECT LDEPT_ID FROM LEGAL WHERE ACC_ID = ? ";

    public static String getaccionesString(double accId) {
        List lParams = new ArrayList();
        lParams.add(String.valueOf(accId));
        String send = null;
        try {
            List lTmp = 
                DataAccessObject.select(QUERYBOOL, lParams, null, new ConnectorVO());
            if (lTmp.size() != 0) { //por si no trae ningun valor
                HashMap hmRow = (HashMap)lTmp.get(0);
                send = String.valueOf((hmRow).get("LDEPT_ID"));
            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return send;
    }
    private static final String QUERY_ACTUALIZACIONDESPACHOS_SQL = 
        " UPDATE LEGAL SET CACT_ID=NULL, LDEPT_ID= ? , COMMENTS= ?, LAST_UPDATE_USER=?, LAST_UPDATE_DATETIME=? " + 
        " WHERE  ACC_ID = ?";

    public static void actualizaciondespacho(String despacho, 
                                             String comentario, String cuenta, 
                                             UserSession user) throws SQLException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lParams = new ArrayList();
        lParams.add(despacho);
        lParams.add(comentario);
        lParams.add(new String(user.getUserId()));
        lParams.add(dNow);
        lParams.add(new Long(cuenta));
        {
            try {
                DataAccessObject.executeUpdate(QUERY_ACTUALIZACIONDESPACHOS_SQL, 
                                               lParams, null, 
                                               new ConnectorVO());
            } catch (SQLException e) {
                throw e;
            }
        }
    }

    public static List buildFilterForAsignar(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String accId = ids[i].split("_")[0];
            LegalDO doFilter = new LegalDO();
            doFilter.setAccId(Long.parseLong(accId));
            lRet.add(doFilter);
        }
        return lRet;
    }

    private static final String QUERY_ASIGNA_DESPACHO_SQL = 
        "UPDATE LEGAL SET CACT_ID=NULL, LDEPT_ID=?, LAST_UPDATE_USER=?, LAST_UPDATE_DATETIME=? ,COMMENTS = NULL " + 
        "WHERE ACC_ID=? ";

    public static void asignarMany(List doList, JuridicoForm forma, 
                                   UserSession user) throws SCAException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                List lParams = new ArrayList();
                LegalDO doFilter = (LegalDO)it.next();
                lParams.add(new Long((long)Double.parseDouble(forma.getLdeptId4e())));
                lParams.add(new String(user.getUserId()));
                lParams.add(dNow);
                lParams.add(new Long(doFilter.getAccId()));
                DataAccessObject.executeUpdate(QUERY_ASIGNA_DESPACHO_SQL, 
                                               lParams, null, 
                                               new ConnectorVO());
            }

        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }

    private static final String QUERY_ORDEN_ACCIONES_SQL = 
        "SELECT " + "CASE " + 
        "WHEN CACT.CACT_SORT + 1 = CACT2.CACT_SORT THEN 'TRUE' " + 
        "WHEN CACT.CACT_SORT  = CACT2.CACT_SORT THEN 'TRUE' " + 
        "WHEN CACT.CACT_SORT > CACT2.CACT_SORT THEN 'FALSE' " + 
        "ELSE 'ERROR' " + "END VAL," + 
        "CACT.CACT_SORT ACTUAL_ACTION,CACT2.CACT_SORT NEXT_ACTION FROM LEGAL L " + 
        "LEFT JOIN CAT_ACTION CACT ON (CACT.CACT_ID = L.CACT_ID) " + 
        "LEFT JOIN CAT_ACTION CACT2 ON (CACT2.CACT_ID = ?) " + 
        "WHERE ACC_ID = ? ";

    public static boolean validateUpdate(String cuenta, String accion) {
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(accion)));
        lParams.add(new Long(Long.parseLong(cuenta)));
        try {
            List lTmp = 
                DataAccessObject.select(QUERY_ORDEN_ACCIONES_SQL, lParams, 
                                        null, new ConnectorVO());
            if (lTmp.size() > 0) {
                String sRet = ((HashMap)lTmp.get(0)).get("VAL").toString();
                if (sRet.equals("TRUE"))
                    return true;
                if (sRet.equals("ERROR")) {
                    //log.debug("prueba"+((HashMap)lTmp.get(0)).get("NEXT_ACTION").toString());   PARA QUE MUESTRE EN LOG LO QUE NOS MANDA LA VARIABLE NEXT_ACTION DEFINIDA EN EL SQL
                    if (((Double)((HashMap)lTmp.get(0)).get("NEXT_ACTION")).longValue() == 
                        1)
                        return true;
                }
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return false;
    }

    /**
     * Query que busca el departamento del usuario
     */
    private static String QUERY_USUARIO_DESPACHO_SQL = 
        " SELECT LDEPT_ID, LDEPT_DESCRIPTION FROM LEGAL_DEPARTMENT " + 
        " WHERE USER_ID = ? AND LDEPT_STATUS = ? ";

    /**
     * @param UserId usuario que ingreso a la aplicacion
     * @return lista con el despacho del usuario que ingreso a la aplicacion  
     * @throws SQLException
     */
    public static List getUsuarioDespacho(String UserId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(UserId));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(QUERY_USUARIO_DESPACHO_SQL, lParams, null, 
                                    new ConnectorVO());
        for (Iterator iterator = lTmp.iterator(); iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("LDEPT_ID")).longValue()), 
                              (String)hmTmp.get("LDEPT_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    /**
     * @param UserId usuario que ingreso a la aplicacion
     * @return regresa si el usuario es despacho o no
     */
    public static boolean isDespacho(String UserId) {
        List lParams = new ArrayList();
        lParams.add(new String(UserId));
        lParams.add(new String(Constants.ACTIV));
        try {
            List lTmp = 
                DataAccessObject.select(QUERY_USUARIO_DESPACHO_SQL, lParams, 
                                        null, new ConnectorVO());
            if (lTmp.size() > 0)
                return true;
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return false;
    }
    private static final String INSERT_LEGAL_LOG_SQL = 
        "INSERT INTO LEGAL_LOG (ACC_ID, CACT_ID_OLD, LDEPT_ID_OLD, COMMENTS_OLD, OPERATION, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, DUE_MONTHS, TOTAL_DUE) VALUES (?";

    public static int borrarMany(List doList, String usuario, 
                                 Connection conGlobal) throws SQLException {
        int iRet = 0;
        Date dNow = new Timestamp(System.currentTimeMillis());
        try {
            if (conGlobal == null)
                conGlobal = 
                        DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                               Constants.DO_SCHEMA, 
                                                               Constants.PASSWORD, 
                                                               Constants.DATASOURCE_NAME, 
                                                               Constants.DATA_SOURCE_CONNECTION, 
                                                               Constants.DRIVER);
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                LegalDO doFilter = (LegalDO)it.next();
                LegalDO doTmp = 
                    (LegalDO)LegalDAO.select(doFilter, doFilter, null).get(0);
                LegalDO doTmpInactivar = new LegalDO();
                List lParams = new ArrayList();
                lParams.add(new Long(doTmp.getAccId()));
                String SQL = INSERT_LEGAL_LOG_SQL;
                if (doTmp.getCactId() == 0)
                    SQL += ",NULL";
                else {
                    lParams.add(new Long(doTmp.getCactId()));
                    SQL += ",?";
                }
                if (doTmp.getLdeptId() == 0)
                    SQL += ",NULL";
                else {
                    lParams.add(new Long(doTmp.getLdeptId()));
                    SQL += ",?";
                }
                if (doTmp.getComments() == null)
                    SQL += ",NULL";
                else {
                    lParams.add(new String(doTmp.getComments()));
                    SQL += ",?";
                }
                lParams.add(new String(Constants.OPERATION_BD_DELETE));
                lParams.add(dNow);
                lParams.add(new String(usuario));
                lParams.add(new Long(doTmp.getDueMonths()));
                lParams.add(new Double(doTmp.getTotalDue()));
                SQL += ",?,?,?,?,?)";
                // Inactivar de juridico //Inicio//
                //iRet = LegalDAO.delete(doFilter, conGlobal); esto borraba de juridico (no se usa por cambio de definicion)
                doTmpInactivar.setStatus(Constants.INACTIV);
                doTmpInactivar.setLastUpdateUser(usuario);
                doTmpInactivar.setLastUpdateDateTime(dNow);
                doTmpInactivar.setDeleteDatatime(dNow);
                iRet = LegalDAO.update(doTmpInactivar, doFilter, conGlobal);
                // Inactivar de juridico //Fin//
                DataAccessObject.executeUpdate(SQL, lParams, conGlobal, 
                                               new ConnectorVO());
            }
        } catch (SQLException e) {
            try {
                conGlobal.rollback();
            } catch (SQLException ex) {
                log.error(ex.getMessage());
            }
            throw e;
        } finally {
            try {
                conGlobal.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
        return iRet;
    }

    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();
    }

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";
    private static final String INSERT_KEY_VALUES = 
        "INSERT INTO REPORT_KEY_VALUES (KEY_VALUE, DTR_ID) VALUES (?, ?)";

    /**
     * 
     * Inserta en la tabla DT_REPORTS los parametros que se utilizaran para realizar la impresion de los recibos
     * 
     * @param user Usuario que esta ejecutando el proceso
     * @param con Conexion hacia la BD
     * @return Regresa el Id con
     * @throws SQLException
     */
     public static String imprimeReportes(List cuentas, UserSession user, 
                                     Connection con, JuridicoForm forma) throws SQLException {
         long seq;
         String sTmp = "";
         sTmp = "USER_ID=" + user.getUserId()+"&P_FECHA_AVISO="+forma.getFechaAviso();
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
             for (Iterator i = cuentas.iterator(); i.hasNext() && band; ) {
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
         } catch (SQLException e) {
             throw e;
         }
         return Long.toString(seq);
     }
     
    public static List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
           try {
                lRet.add(new Long(ids[i]));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
          
        }
        return lRet;
        }

}
