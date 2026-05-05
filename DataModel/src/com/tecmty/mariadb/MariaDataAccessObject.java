package com.tecmty.mariadb;

import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;


import com.tecmty.db.bean.ConnectorVO;

import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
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

public class MariaDataAccessObject {
    private static Log log = LogFactory.getLog(MariaDataAccessObject.class);

    public MariaDataAccessObject() {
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

    private static String buildReplace(DataObject doTable) {
        StringBuffer sb = 
            new StringBuffer("replace into ").append(doTable.getDOTable()).append("(");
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

    private static String buildUpdate(DataObject doTable) {
        StringBuffer sb = new StringBuffer("update ");
        sb.append(doTable.getDOTable()).append(" set ");
        for (Iterator i = doTable.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doTable.get(sField) != null)
                sb.append(sField).append("=?,");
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
        StringBuffer sb = new StringBuffer("delete from ");
        sb.append(doTable.getDOTable()).append(" ");
        return sb.toString();
    }

    private static String buildFilter(DataObject doFilter) {
        if (doFilter.size() == 0)
            return "";
        StringBuffer sb = new StringBuffer("where ");
        for (Iterator i = doFilter.getFields().iterator(); i.hasNext(); ) {
            Object sField = i.next();
            if (doFilter.get(sField) != null)
                sb.append((String)sField).append("=? and ");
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
        StringBuffer sb = new StringBuffer("where ");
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
                    stmt.setString(idx, (String)oTmp);
                    //                                  stmt.setString(idx, "%" + (String)oTmp + "%");
                    //                                  log.debug("%" + (String)oTmp + "%");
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
                    //                                  stmt.setString(idx, "%" + (String)oTmp + "%");
                    //                              log.debug("%" + (String)oTmp + "%");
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
                    //                                  stmt.setString(idx, "%" + (String)oTmp + "%");
                    //                              log.debug("%" + (String)oTmp + "%");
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
                /*                                      if (rsMeta.getScale(i) == 0) {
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

    public static int update(DataObject doTable, DataObject doFilter, 
                             Connection conGlobal, 
                             MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(), 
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
    
    public static int executeUpdate(String sSQL, List lParams, 
                                    Connection conGlobal, 
                                    MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
            conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(),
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

    protected static int deleteMany(DataObject doTable, List lRows, 
                                    Connection conGlobal, 
                                    MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(), 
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

    protected static int delete(DataObject doTable, DataObject doFilter, 
                                Connection conGlobal, 
                                MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(), 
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
                                MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(), 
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

    protected static int replace(DataObject doRow, Connection conGlobal, 
                                MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        int iRet = 0;
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(), 
                                                          params.getDoSchema(), 
                                                          params.getPassword(), 
                                                          params.getDataSourceName(), 
                                                          params.getDataSourceConnection(), 
                                                          params.getDriver());
            String sSQL = buildReplace(doRow);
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
    
    public static List select(String sSQL, List lParams, Connection conGlobal, 
                              MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
    conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(),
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


    protected static List select(DataObject doTable, DataObject doFilter, 
                                 DataObject doOrder, Connection conGlobal, 
                                 MariaConnectorVO params) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rset = null;
        List lRet = new ArrayList();
        try {
            conn = 
conGlobal != null ? conGlobal : DBConnector.getConnection(params.getUrlStr(), 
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
}
