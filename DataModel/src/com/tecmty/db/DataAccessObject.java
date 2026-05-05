package com.tecmty.db;

import com.tecmty.Constants;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import oracle.jdbc.OraclePreparedStatement;

import oracle.sql.BFILE;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class DataAccessObject {

    private static Log log = LogFactory.getLog(DataAccessObject.class);

    protected DataAccessObject() {
    }

    private static String buildSelect(DataObject doTable) {
        StringBuffer sb = new StringBuffer("select ");
        for (Iterator i = doTable.getFields().iterator(); i.hasNext(); ) {
            sb.append((String)i.next()).append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(" from ").append(doTable.getDOTable()).append(" ");
        return sb.toString();
    }
    
    private static String buildUpdate(DataObject doTable) {
        StringBuffer sb = new StringBuffer("update ");
        sb.append(doTable.getDOTable()).append(" set ");
        for (Iterator i = doTable.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doTable.get(sField) != null)
                    //Validar si viene clave IS NULL
                    if (doTable.get(sField) instanceof String && doTable.get(sField).equals(Constants.FILTER_IS_NULL))
                        sb.append((String)sField).append(" = NULL,");
                    else if (doTable.get(sField) instanceof Double && ((Double)doTable.get(sField)).doubleValue()==Constants.FILTER_IS_NULL_LONG )
                        sb.append((String)sField).append(" = NULL,"); 
                    else //doTable.get(sField).toString().equals(Constants.FILTER_IS_NULL_LONGS)
                        sb.append((String)sField).append("=?,");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(" ");
        return sb.toString();
    }

    private static String buildInsert(DataObject doTable) {
        StringBuffer sb = 
            new StringBuffer("insert into ").append(doTable.getDOTable()).append("(");
        StringBuffer sb2 = new StringBuffer(") values(");
        for (Iterator i = doTable.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doTable.get(sField) != null) {
                sb.append(sField).append(",");
                sb2.append("?,");
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        sb2.deleteCharAt(sb2.length() - 1);
        sb.append(sb2).append(") ");
        return sb.toString();
    }

    private static String buildDelete(DataObject doTable) {
        StringBuffer sb = new StringBuffer("delete ");
        sb.append(doTable.getDOTable()).append(" ");
        return sb.toString();
    }

    private static String buildFilter(DataObject doFilter) {
        if (doFilter.size() == 0)
            return "";
        StringBuffer sb = new StringBuffer("where ");
        for (Iterator i = doFilter.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doFilter.get(sField) != null){
                
                //Validar si viene clave IS NULL
                if (doFilter.get(sField) instanceof String && doFilter.get(sField).equals(Constants.FILTER_IS_NULL))
                    sb.append((String)sField).append(" IS NULL and ");
                else
                    sb.append((String)sField).append("=? and ");
            }
        }
        return sb.substring(0, sb.length() - 4);
    }

    private static String buildSelectFilter(DataObject doFilter) {
        if (doFilter.size() == 0)
            return "";
        StringBuffer sb = new StringBuffer("where ");
        for (Iterator i = doFilter.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doFilter.get(sField) != null) {
                if (doFilter.get(sField) instanceof String)
                    sb.append(" upper(").append((String)sField).append(") like upper(?) and ");
                else
                    sb.append((String)sField).append("=? and ");
            }
        }
        return sb.substring(0, sb.length() - 4);
    }

    private static String buildSelectFilter(HashMap hmFilter) {
        if (hmFilter.size() == 0)
            return "";
        StringBuffer sb = new StringBuffer("where\n ");
        for (Iterator i = hmFilter.keySet().iterator(); i.hasNext(); ) {
            String sField = (String)i.next();
            if (hmFilter.get(sField) instanceof String)
                sb.append(" upper(").append(sField).append(") like upper(?) and ");
            else
                sb.append(sField).append("=? and ");
        }
        return sb.substring(0, sb.length() - 4);
    }

    private static String buildOrder(DataObject doOrder) {
        if (doOrder.size() == 0)
            return "";
        StringBuffer sb = new StringBuffer("order by ");
        for (Iterator i = doOrder.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doOrder.get(sField) != null)
                sb.append((String)sField).append(",");
        }
        return sb.substring(0, sb.length() - 1);
    }

    private static int setValue2Fields(PreparedStatement stmt, 
                                       DataObject arFilter, 
                                       int lastIdx) throws SQLException {
        int idx = lastIdx;
        for (Iterator i = arFilter.getFields().iterator(); i.hasNext(); ) {
            Object oTmp = arFilter.get(i.next());
            if (oTmp != null) {
                idx++;
                if (oTmp instanceof String) {
                    //VALIDA SI ES UNA ASIGNACION A "IS NULL"
                    if( oTmp.equals(Constants.FILTER_IS_NULL) ){
                        idx--; //Regresa el valor de index
                    } else{
                        stmt.setString(idx, (String)oTmp);
                    }
                    //					stmt.setString(idx, "%" + (String)oTmp + "%");
                    //					log.debug("%" + (String)oTmp + "%");
                } else if (oTmp instanceof Long) {
                    stmt.setLong(idx, ((Long)oTmp).longValue());
                } else if (oTmp instanceof Double) {
                    if(((Double)oTmp).doubleValue() == Constants.FILTER_IS_NULL_LONG ){
                        idx--; 
                    } else {
                    stmt.setDouble(idx, ((Double)oTmp).doubleValue());
                    }
                } else if (oTmp instanceof Timestamp) {
                    stmt.setTimestamp(idx, 
                                      new java.sql.Timestamp(((Date)oTmp).getTime()));
                } else if (oTmp instanceof Date) {
                    stmt.setDate(idx, 
                                 new java.sql.Date(((Date)oTmp).getTime()));
                } else if (oTmp instanceof BFILE) {
                    ((OraclePreparedStatement)stmt).setBFILE(idx, (BFILE)oTmp);
                } else if (oTmp instanceof Blob) {
                    stmt.setBlob(idx, (Blob)oTmp);
                } else if (oTmp instanceof Clob) {
                    stmt.setClob(idx, (Clob)oTmp);
                }
            }
        }
        return idx;
    }

    private static void setValue2Fields(PreparedStatement stmt, 
                                        HashMap hmFilter) throws SQLException {
        int idx = 0;
        for (Iterator i = hmFilter.keySet().iterator(); i.hasNext(); ) {
            Object oTmp = hmFilter.get(i.next());
            if (oTmp != null) {
                idx++;
                if (oTmp instanceof String) {
                    stmt.setString(idx, (String)oTmp);
                    //					stmt.setString(idx, "%" + (String)oTmp + "%");
                    //				    log.debug("%" + (String)oTmp + "%");
                } else if (oTmp instanceof Long) {
                    stmt.setLong(idx, ((Long)oTmp).longValue());
                } else if (oTmp instanceof Double) {
                    stmt.setDouble(idx, ((Double)oTmp).doubleValue());
                } else if (oTmp instanceof Timestamp) {
                    stmt.setTimestamp(idx, 
                                      new java.sql.Timestamp(((Date)oTmp).getTime()));
                } else if (oTmp instanceof Date) {
                    stmt.setDate(idx, 
                                 new java.sql.Date(((Date)oTmp).getTime()));
                } else if (oTmp instanceof BFILE) {
                    ((OraclePreparedStatement)stmt).setBFILE(idx, (BFILE)oTmp);
                } else if (oTmp instanceof Blob) {
                    stmt.setBlob(idx, (Blob)oTmp);
                } else if (oTmp instanceof Clob) {
                    stmt.setClob(idx, (Clob)oTmp);
                }
            }
        }
    }

    private static void setValue2Fields(PreparedStatement stmt, 
                                        List lFilter) throws SQLException {
        int idx = 0;
        for (Iterator i = lFilter.iterator(); i.hasNext(); ) {
            Object oTmp = i.next();
            if (oTmp != null) {
                idx++;
                if (oTmp instanceof String) {
                    stmt.setString(idx, (String)oTmp);
                    //					stmt.setString(idx, "%" + (String)oTmp + "%");
                    //				    log.debug("%" + (String)oTmp + "%");
                } else if (oTmp instanceof Long) {
                    stmt.setLong(idx, ((Long)oTmp).longValue());
                } else if (oTmp instanceof Double) {
                    stmt.setDouble(idx, ((Double)oTmp).doubleValue());
                } else if (oTmp instanceof Timestamp) {
                    stmt.setTimestamp(idx, 
                                      new java.sql.Timestamp(((Date)oTmp).getTime()));
                } else if (oTmp instanceof Date) {
                    stmt.setDate(idx, 
                                 new java.sql.Date(((Date)oTmp).getTime()));
                } else if (oTmp instanceof BFILE) {
                    ((OraclePreparedStatement)stmt).setBFILE(idx, (BFILE)oTmp);
                } else if (oTmp instanceof Blob) {
                    stmt.setBlob(idx, (Blob)oTmp);
                } else if (oTmp instanceof Clob) {
                    stmt.setClob(idx, (Clob)oTmp);
                }
            }
        }
    }

    private static HashMap buildRow(ResultSet rsData, 
                                    HashMap doRow) throws SQLException {
        ResultSetMetaData rsMeta = rsData.getMetaData();
        for (int i = 1; i <= rsMeta.getColumnCount(); i++) {
            Object oValue = null;
            int sqlType = rsMeta.getColumnType(i);
            String ColumnName = rsMeta.getColumnName(i);
            switch (sqlType) {
            case Types.BIGINT:
            case Types.BIT:
            case Types.INTEGER:
            case Types.SMALLINT:
            case Types.TINYINT:
                oValue = new Long(rsData.getLong(i));
                break;
            case Types.BOOLEAN:
                oValue = Boolean.valueOf(rsData.getBoolean(i));
                break;
            case Types.CLOB:
            case Types.CHAR:
            case Types.VARCHAR:
                oValue = rsData.getString(i);
                break;
            case Types.DATE:
            case Types.TIME:
            case Types.TIMESTAMP:
                oValue = rsData.getTimestamp(i);
                break;
            case Types.DECIMAL:
            case Types.DOUBLE:
            case Types.FLOAT:
            case Types.REAL:
                oValue = new Double(rsData.getDouble(i));
                break;
            case Types.NUMERIC:
                oValue = new Double(rsData.getDouble(i));
                /*					if (rsMeta.getScale(i) == 0) {
						oValue = new Long(rsData.getLong(i));
					} else {
						oValue = new Double(rsData.getDouble(i));
					}
*/break;
            default:
                oValue = null;
                break;
            }
            doRow.put(ColumnName, oValue);
        }
        return doRow;
    }

    public static int executeUpdate(String sSQL, List lParams, 
                                    Connection conGlobal, 
                                    ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnectionReadCommitted(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.prepareStatement(sSQL);
            setValue2Fields(stmt, lParams);
            log.info(sSQL);
            iRet = stmt.executeUpdate();
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }

    public static List select(String sSQL, HashMap hmParams, 
                              Connection conGlobal, 
                              ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.prepareStatement(sSQL);
            if (hmParams != null)
                setValue2Fields(stmt, hmParams);
            log.info(sSQL);
            rset = stmt.executeQuery();
            while (rset.next())
                lRet.add(buildRow(rset, new HashMap()));
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    public static List select(String sSQL, List lParams, Connection conGlobal, 
                              ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.prepareStatement(sSQL);
            setValue2Fields(stmt, lParams);
            log.info(sSQL);
            rset = stmt.executeQuery();
            while (rset.next()) {
                lRet.add(buildRow(rset, new HashMap()));
            }
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }
    
    public static List select(String sSQL, List lParams, Connection conGlobal, 
                              ConnectorVO params, boolean printLog) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
    conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(),
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.prepareStatement(sSQL);
            setValue2Fields(stmt, lParams);
            if(printLog){
                log.info(sSQL);
            }
            rset = stmt.executeQuery();
            while (rset.next()) {
                lRet.add(buildRow(rset, new HashMap()));
            }
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    /**
     * Created by: Luis Angel de la Torre Esparza
     * 
     * Este es un select al cual se le agrego el parametro maxRegs que limita el numero de registros 
     * que devolvera la busqueda. 
     * 
     * @param sSQL
     * @param lParams
     * @param conGlobal
     * @param maxRegs
     * @return
     * @throws SQLException
     */
    public static List select(String sSQL, List lParams, Connection conGlobal, 
                              int maxRegs, 
                              ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.prepareStatement(sSQL);
            stmt.setMaxRows(maxRegs);
            setValue2Fields(stmt, lParams);
            log.info(sSQL);
            rset = stmt.executeQuery();
            while (rset.next()) {
                lRet.add(buildRow(rset, new HashMap()));
            }
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    public static List select(String sSQL, HashMap hmFilter, String sOrderBy, 
                              Connection conGlobal, 
                              ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            if (hmFilter != null)
                sSQL += buildSelectFilter(hmFilter);
            if (sOrderBy != null)
                sSQL += " order by " + sOrderBy;
            stmt = conn.prepareStatement(sSQL);
            if (hmFilter != null)
                setValue2Fields(stmt, hmFilter);
            log.info(sSQL);
            rset = stmt.executeQuery();
            while (rset.next())
                lRet.add(buildRow(rset, new HashMap()));
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    /**
     * * Created by: Omar Torres Guevara
     * 
     * Este es un select al cual se le agrego el parametro maxRegs que limita el numero de registros 
     * que devolvera la busqueda. 
     * 
     * @param sSQL
     * @param hmFilter
     * @param sOrderBy
     * @param conGlobal
     * @param maxRegs
     * @return
     * @throws SQLException
     */
    public static List select(String sSQL, HashMap hmFilter, String sOrderBy, 
                              Connection conGlobal, int maxRegs, 
                              ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            if (hmFilter != null)
                sSQL += buildSelectFilter(hmFilter);
            if (sOrderBy != null)
                sSQL += " order by " + sOrderBy;
            stmt = conn.prepareStatement(sSQL);
            stmt.setMaxRows(maxRegs);
            if (hmFilter != null)
                setValue2Fields(stmt, hmFilter);
            log.info(sSQL);
            rset = stmt.executeQuery();
            while (rset.next())
                lRet.add(buildRow(rset, new HashMap()));
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    public static List selectBck(String sSQL, Connection conGlobal, 
                                 ConnectorVO params) throws SQLException {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.createStatement();
            log.info(sSQL);
            rset = stmt.executeQuery(sSQL);
            while (rset.next()) {
                lRet.add(buildRow(rset, new HashMap()));
            }
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error("", e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error("", e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error("", e);
            }
        }
        return lRet;
    }

    public static List select(String sSQL, Connection conGlobal, 
                              ConnectorVO params) throws SQLException {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.createStatement();
            log.info(sSQL);
            rset = stmt.executeQuery(sSQL);
            while (rset.next()) {
                lRet.add(buildRow(rset, new HashMap()));
            }
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    protected static List select(DataObject doTable, DataObject doFilter, 
                                 DataObject doOrder, Connection conGlobal, 
                                 ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            String sSQL = buildSelect(doTable);
            if (doFilter != null)
                sSQL += buildSelectFilter(doFilter);
            if (doOrder != null)
                sSQL += buildOrder(doOrder);
            stmt = conn.prepareStatement(sSQL);
            if (doFilter != null)
                setValue2Fields(stmt, doFilter, 0);
            log.info(sSQL);
            rset = stmt.executeQuery();
            while (rset.next())
                lRet.add(buildRow(rset, new HashMap()));
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    protected static List select(DataObject doTable, DataObject doFilter, 
                                 String sOrder, Connection conGlobal, 
                                 ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            String sSQL = buildSelect(doTable);
            if (doFilter != null)
                sSQL += buildSelectFilter(doFilter);
            if (sOrder != null)
                sSQL += " order by " + sOrder;
            stmt = conn.prepareStatement(sSQL);
            if (doFilter != null)
                setValue2Fields(stmt, doFilter, 0);
            log.info(sSQL);
            rset = stmt.executeQuery();
            while (rset.next())
                lRet.add(buildRow(rset, new HashMap()));
        } finally {
            try {
                if (rset != null)
                    rset.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return lRet;
    }

    protected static int delete(DataObject doTable, DataObject doFilter, 
                                Connection conGlobal, 
                                ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            String sSQL = buildDelete(doTable);
            if (doFilter != null)
                sSQL += buildFilter(doFilter);
            stmt = conn.prepareStatement(sSQL);
            if (doFilter != null)
                setValue2Fields(stmt, doFilter, 0);
            log.info(sSQL);
            iRet = stmt.executeUpdate();
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }

    protected static int insert(DataObject doRow, Connection conGlobal, 
                                ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            String sSQL = buildInsert(doRow);
            stmt = conn.prepareStatement(sSQL);
            setValue2Fields(stmt, doRow, 0);
            log.info(sSQL);
            iRet = stmt.executeUpdate();
            //if (DBConnector.d3ux13m3f015() == 0)
                //conn.rollback();
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }
    
    protected static int insertReadCommited(DataObject doRow, Connection conGlobal, 
                                ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
    conGlobal != null ? conGlobal : DBConnector.getConnectionReadCommitted(params.getUrl_Str(),
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());
                                                          
                                                          

            String sSQL = buildInsert(doRow);
            stmt = conn.prepareStatement(sSQL);
            setValue2Fields(stmt, doRow, 0);
            log.info(sSQL);
            iRet = stmt.executeUpdate();
            //if (DBConnector.d3ux13m3f015() == 0)
                //conn.rollback();
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }

    protected static int insert(DataObject doTable, DataObject doRow, 
                                Connection conGlobal, 
                                ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            String sSQL = buildInsert(doTable);
            stmt = conn.prepareStatement(sSQL);
            setValue2Fields(stmt, doRow, 0);
            log.info(sSQL);
            iRet = stmt.executeUpdate();
            //if (DBConnector.d3ux13m3f015() == 0)
                //conn.rollback();
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }

    protected static int update(DataObject doTable, DataObject doFilter, 
                                Connection conGlobal, 
                                ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            String sSQL = buildUpdate(doTable);
            if (doFilter != null)
                sSQL += buildFilter(doFilter);
            stmt = conn.prepareStatement(sSQL);
            int lastIdx = setValue2Fields(stmt, doTable, 0);
            if (doFilter != null)
                setValue2Fields(stmt, doFilter, lastIdx);
            log.info(sSQL);
            iRet = stmt.executeUpdate();
            //if (DBConnector.d3ux13m3f015() == 0)
                //conn.rollback();
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }

    protected static int deleteMany(DataObject doTable, List lRows, 
                                    Connection conGlobal, 
                                    ConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            String sSQL = buildDelete(doTable);
            for (Iterator i = lRows.iterator(); i.hasNext(); ) {
                DataObject doFilter = (DataObject)i.next();
                String sFilter = buildFilter(doFilter);
                stmt = conn.prepareStatement(sSQL + sFilter);
                setValue2Fields(stmt, doFilter, 0);
                log.info(sSQL + sFilter);
                iRet = stmt.executeUpdate();
            }
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }
    
    public static int callToStoreFunProcedimiento(String sSQL, List lParams, Connection conGlobal, ConnectorVO params) throws SQLException {
            Connection conn = null;
            CallableStatement stmt = null;
            PreparedStatement pstmt = null; 
            ResultSet rset = null;          
            //List lRet = new ArrayList(); 
            int ret = 0;
            try {     
                conn = 
                conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(),
                                                              params.getDoSchema(), 
                                                              params.getPassword(), 
                                                              params.getDataSourceName(), 
                                                              params.getDataSourceConnection(), 
                                                              params.getDriver());

                stmt = conn.prepareCall(sSQL);
                
                // Se indica que la primer interrogante es de salida.
                //stmt.registerOutParameter(1,Types.NUMERIC);
                
                //agragar parametros a la funcion
                setValue2FieldsForStoreFunProcedimiento(stmt, lParams);

                // Se hace la llamada a la función.
                stmt.execute();

            } finally {
                    try {
                            if(stmt != null)
                                    stmt.close();
                    } catch(SQLException e) {
                            log.error(e.getMessage(), e);
                    }
                    try {
                            if(conGlobal == null && conn != null)
                                    conn.close();
                    } catch(SQLException e) {
                            log.error(e.getMessage(), e);
                    }
            }
            return ret;
    }
    
    public static int callToStoreFun(String sSQL, List lParams, Connection conGlobal, ConnectorVO params) throws SQLException {
            Connection conn = null;
            CallableStatement stmt = null;
       
            int ret = 0;
            try {     
                conn = conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(),
                                                              params.getDoSchema(), 
                                                              params.getPassword(), 
                                                              params.getDataSourceName(), 
                                                              params.getDataSourceConnection(), 
                                                              params.getDriver());
                               
                stmt = conn.prepareCall(sSQL);
                
                // Se indica que la primer interrogante es de salida.
                stmt.registerOutParameter(1,Types.NUMERIC);
                
                //agragar parametros a la funcion
                setValue2FieldsForStoreFun(stmt, lParams);

                // Se hace la llamada a la función.
                stmt.execute();

                // Se recoge el resultado del primer interrogante.
                ret = stmt.getInt(1);
                
                //guardamos el valor retornado por la funcion
                //lRet.add(String.valueOf(res)); 
               
                    
            } finally {
                    try {
                            if(stmt != null)
                                    stmt.close();
                    } catch(SQLException e) {
                            log.error(e.getMessage(), e);
                    }
                    try {
                            if(conGlobal == null && conn != null)
                                    conn.close();
                    } catch(SQLException e) {
                            log.error(e.getMessage(), e);
                    }
            }
            return ret;
    }
    
    public static String callToStoreFunString(String sSQL, List lParams, Connection conGlobal, ConnectorVO params) throws SQLException {
            Connection conn = null;
            CallableStatement stmt = null;
       
            String ret = "";
            try {     
                conn = conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(),
                                                              params.getDoSchema(), 
                                                              params.getPassword(), 
                                                              params.getDataSourceName(), 
                                                              params.getDataSourceConnection(), 
                                                              params.getDriver());
                               
                stmt = conn.prepareCall(sSQL);
                
                // Se indica que la primer interrogante es de salida.
                stmt.registerOutParameter(1,Types.VARCHAR);
                
                //agragar parametros a la funcion
                setValue2FieldsForStoreFun(stmt, lParams);

                // Se hace la llamada a la función.
                stmt.execute();

                // Se recoge el resultado del primer interrogante.
                ret = stmt.getString(1);
                
                //guardamos el valor retornado por la funcion
                //lRet.add(String.valueOf(res)); 
               
                    
            } finally {
                    try {
                            if(stmt != null)
                                    stmt.close();
                    } catch(SQLException e) {
                            log.error(e.getMessage(), e);
                    }
                    try {
                            if(conGlobal == null && conn != null)
                                    conn.close();
                    } catch(SQLException e) {
                            log.error(e.getMessage(), e);
                    }
            }
            return ret;
    }
    
    private static void setValue2FieldsForStoreFun(CallableStatement stmt, List lFilter) throws SQLException {
            int idx = 1;
            for(Iterator i = lFilter.iterator(); i.hasNext(); ) {
                    Object oTmp = i.next();
                    if(oTmp != null) {
                            idx++;
                            if(oTmp instanceof String) {
                                    String sTmp = (String)oTmp;
                                    if(!sTmp.equals(DataObject.NULL_STR)){
                                        //stmt.setString(idx, "%" + (String)oTmp + "%");
                                        //log.debug("%" + (String)oTmp + "%");
                                            stmt.setString(idx, sTmp);
                                    }else
                                            stmt.setNull(idx,Types.VARCHAR);
                            } else if(oTmp instanceof Long) {
                                    long lTmp = ((Long)oTmp).longValue();
                                    if(lTmp != DataObject.NULL_INT)
                                            stmt.setLong(idx, lTmp);
                                    else
                                            stmt.setNull(idx,Types.NUMERIC);
                            } else if(oTmp instanceof Double) {
                                    double dTmp = ((Double)oTmp).doubleValue();
                                    if(dTmp != DataObject.NULL_DBL)
                                            stmt.setDouble(idx,dTmp);
                                    else
                                            stmt.setNull(idx,Types.DOUBLE);
                            } else if(oTmp instanceof Timestamp) {
                                    Date dTmp = (Date)oTmp;
                                    if(!dTmp.equals(DataObject.NULL_DATE))
                                            stmt.setTimestamp(idx, new java.sql.Timestamp(dTmp.getTime()));
                                    else
                                            stmt.setNull(idx,Types.TIMESTAMP);
                            } else if(oTmp instanceof Date) {
                                    Date dTmp = (Date)oTmp;
                                    if(!dTmp.equals(DataObject.NULL_DATE))
                                            stmt.setDate(idx, new java.sql.Date(dTmp.getTime()));
                                    else
                                            stmt.setNull(idx,Types.DATE);
                            } else if(oTmp instanceof BFILE) {
                                    ((OraclePreparedStatement)stmt).setBFILE(idx, (BFILE)oTmp);
                            } else if(oTmp instanceof Blob) {
                                    stmt.setBlob(idx, (Blob)oTmp);
                            } else if(oTmp instanceof Clob) {
                                    stmt.setClob(idx, (Clob)oTmp);
                            }
                    }
            }
    }
    
    private static void setValue2FieldsForStoreFunProcedimiento(CallableStatement stmt, List lFilter) throws SQLException {
            int idx = 0;
            for(Iterator i = lFilter.iterator(); i.hasNext(); ) {
                    Object oTmp = i.next();
                    if(oTmp != null) {
                            idx++;
                            if(oTmp instanceof String) {
                                    String sTmp = (String)oTmp;
                                    if(!sTmp.equals(DataObject.NULL_STR)){
                                            stmt.setString(idx, sTmp);
                                    }else
                                            stmt.setNull(idx,Types.VARCHAR);
                            } else if(oTmp instanceof Long) {
                                    long lTmp = ((Long)oTmp).longValue();
                                    if(lTmp != DataObject.NULL_INT)
                                            stmt.setLong(idx, lTmp);
                                    else
                                            stmt.setNull(idx,Types.NUMERIC);
                            } else if(oTmp instanceof Double) {
                                    double dTmp = ((Double)oTmp).doubleValue();
                                    if(dTmp != DataObject.NULL_DBL)
                                            stmt.setDouble(idx,dTmp);
                                    else
                                            stmt.setNull(idx,Types.DOUBLE);
                            } else if(oTmp instanceof Timestamp) {
                                    Date dTmp = (Date)oTmp;
                                    if(!dTmp.equals(DataObject.NULL_DATE))
                                            stmt.setTimestamp(idx, new java.sql.Timestamp(dTmp.getTime()));
                                    else
                                            stmt.setNull(idx,Types.TIMESTAMP);
                            } else if(oTmp instanceof Date) {
                                    Date dTmp = (Date)oTmp;
                                    if(!dTmp.equals(DataObject.NULL_DATE))
                                            stmt.setDate(idx, new java.sql.Date(dTmp.getTime()));
                                    else
                                            stmt.setNull(idx,Types.DATE);
                            } else if(oTmp instanceof BFILE) {
                                    ((OraclePreparedStatement)stmt).setBFILE(idx, (BFILE)oTmp);
                            } else if(oTmp instanceof Blob) {
                                    stmt.setBlob(idx, (Blob)oTmp);
                            } else if(oTmp instanceof Clob) {
                                    stmt.setClob(idx, (Clob)oTmp);
                            }
                    }
            }
    }
    
    public static int executeUpdate(String sSQL, List lParams, 
                                    Connection conGlobal, 
                                    ConnectorVO params, boolean printLog) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
    conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrl_Str(),
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());

            stmt = conn.prepareStatement(sSQL);
            setValue2Fields(stmt, lParams);
            
            if(printLog)
                log.info(sSQL);
            
            iRet = stmt.executeUpdate();
            if (conGlobal == null)
                conn.commit();
        } catch (SQLException e) {
            if (conGlobal == null)
                conn.rollback();
            throw e;
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
            try {
                if (conGlobal == null && conn != null)
                    conn.close();
            } catch (SQLException e) {
                log.error(e.getMessage(), e);
            }
        }
        return iRet;
    }
    
    
}
