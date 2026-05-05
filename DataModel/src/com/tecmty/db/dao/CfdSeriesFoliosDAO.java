package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatSeriesFoliosVO;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CfdSeriesFoliosDAO extends DataAccessObject {
    private static final CfdSeriesFoliosDO CfdSeriesFolios = 
        new CfdSeriesFoliosDO();

    public CfdSeriesFoliosDAO() {
    }

    public static List select(CfdSeriesFoliosDO doFilter, 
                              CfdSeriesFoliosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CfdSeriesFolios, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CfdSeriesFoliosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CfdSeriesFoliosDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CfdSeriesFoliosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CfdSeriesFolios, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CfdSeriesFolios, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CfdSeriesFoliosDO doNewVal, 
                             CfdSeriesFoliosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    public static String getNombreSerie(long sfId) throws SCAException {

        List lnomserie = null;
        try {
            List lParams = new ArrayList();
            lParams.add(new Long(sfId));
            lnomserie = 
                    CfdSeriesFoliosDAO.select("SELECT SERIE_NAME FROM  CFD_SERIES_FOLIOS WHERE SERIE_TRANSACTION_ID =?", 
                                              lParams, null, 
                                              new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lnomserie.size() != 0) {

            HashMap hmRow = (HashMap)lnomserie.get(0);
            return (String)(hmRow).get("SERIE_NAME");
        } else
            return null;
    }

    private static final String TIPO_INVOICE_SQL = 
        "SELECT INS.INSYS_ID, INS.INSYS_DESCRIPTION FROM INVOICE_SYSTEM INS WHERE INS.INSYS_STATUS='ACTIVO'";

    public static List getTipoIvoice() throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator iterator = 
             DataAccessObject.select(TIPO_INVOICE_SQL, null, 
                                     "INS.INSYS_DESCRIPTION", null, 
                                     conVO).iterator(); iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("INS.INSYS_ID"), (String)hmTmp.get("INS.INSYS_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    private static final String insys = 
        "select insys_id, insys_description from invoice_system where insys_status = 'ACTIVO' order by insys_description ";


    public static List getInsys() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(insys, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CatSeriesFoliosVO.buildFromDO((HashMap)i.next()));
        }

        return lRet;
    }


    private static final String VO_SERIESFOLIOS_SQL = 
        " SELECT INS.INSYS_DESCRIPTION, SF.SERIE_TRANSACTION_ID, SF.SERIE_NAME, SF.START_FOLIO,SF.END_FOLIO, SF.SERIE_ANO_APROBACION,SF.SERIE_NUMERO_APROBACION, SF.NUMBER_CERTIFICATE,SF.CERT_PATH,SF.KEY_PATH,INS.INSYS_DESCRIPTION, SF.STATUS, SF.FOLIO_NEXT  \n" + 
        "   FROM CFD_SERIES_FOLIOS SF \n" + 
        "   JOIN INVOICE_SYSTEM INS ON( SF.INSYS_ID = INS.INSYS_ID) ";

    public static List getSeriesFoliosVO(DataObject doFilter, 
                                         String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter;
        hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(VO_SERIESFOLIOS_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatSeriesFoliosVO.buildFromDO((HashMap)i.next()));

        return lRet;
    }


    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatSeriesFoliosVO doTmp = (CatSeriesFoliosVO)doFilter;

        if (doTmp.getInsysDescription() != null)
            hmRet.put("INS.INSYS_DESCRIPTION", 
                      new String(doTmp.getInsysDescription()));
        if (doTmp.getSerieName() != null)
            hmRet.put("SF.SERIE_NAME", new String(doTmp.getSerieName()));
        if (doTmp.getStartFolio() != null)
            hmRet.put("SF.START_FOLIO", new String(doTmp.getStartFolio()));
        if (doTmp.getEndFolio() != null)
            hmRet.put("SF.END_FOLIO", new String(doTmp.getEndFolio()));
        if (doTmp.getSerieAnoAprobacion() != 0)
            hmRet.put("SF.SERIE_ANO_APROBACION", 
                      new Long(doTmp.getSerieAnoAprobacion()));
        if (doTmp.getSerieNumeroAprobacion() != 0)
            hmRet.put("SF.SERIE_NUMERO_APROBACION", 
                      new Long(doTmp.getSerieNumeroAprobacion()));
        if (doTmp.getNumberCertificate() != null)
            hmRet.put("SF.NUMBER_CERTIFICATE", 
                      new String(doTmp.getNumberCertificate()));
        if (doTmp.getCertPath() != null)
            hmRet.put("SF.CERT_PATH", new String(doTmp.getCertPath()));
        if (doTmp.getKeyPath() != null)
            hmRet.put("SF.KEY_PATH", new String(doTmp.getKeyPath()));
        if (doTmp.getFolioNext() != null)
            hmRet.put("SF.FOLIO_NEXT", new String(doTmp.getFolioNext()));
        if (doTmp.getStatus() != null)
            hmRet.put("SF.STATUS", new String(doTmp.getStatus()));
        if (doTmp.getInsysId() != 0)
            hmRet.put("SF.INSYS_ID", new Long(doTmp.getInsysId()));
        return hmRet;

    }

    private static String GET_SECUENCE_CFD_SER_FOL = 
        "SELECT SEQ_CFD_SER_FOL.NEXTVAL FROM DUAL";

    /**
     * Funcion que obtiene el siguiente valor de la secuencia CFD_SERIES_FOLIOS
     * 
     * @return              numero de SERIE_TRANSACTION_ID
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getSecuenciaSerieFolio(Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SECUENCE_CFD_SER_FOL, lParams, conGlobal, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    private static final String TIPO_INVOICE_SYSTEM_SQL = 
        " SELECT INS.INSYS_DESCRIPTION FROM CFD_SERIES_FOLIOS SF, INVOICE_SYSTEM INS \n" + 
        " WHERE INS.INSYS_ID=SF.INSYS_ID AND SF.SERIE_TRANSACTION_ID = ? ";

    public static String getTipoInSysCadena(long tipo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(tipo));
        List lTmp = 
            DataAccessObject.select(TIPO_INVOICE_SYSTEM_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("INSYS_DESCRIPTION"));
        }
        return "";
    }

    private static final String TIPO_INVOICE_SYS_SQL = 
        " SELECT INS.INSYS_ID FROM CFD_SERIES_FOLIOS SF, INVOICE_SYSTEM INS \n" + 
        " WHERE INS.INSYS_ID=SF.INSYS_ID AND SF.SERIE_TRANSACTION_ID = ? ";

    public static String getTipoIvoiceSys(long tranid) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(tranid));
        List lTmp = 
            DataAccessObject.select(TIPO_INVOICE_SYS_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("INSYS_ID"));
        }
        return "";
    }

    private static final String TIPO_INSYS_NUMERO_SQL = 
        " SELECT INSYS_ID FROM INVOICE_SYSTEM WHERE INSYS_STATUS = 'ACTIVO'";


    public static List getTipoInSysNumero() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(TIPO_INSYS_NUMERO_SQL, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CatSeriesFoliosVO.buildFromDO((HashMap)i.next()));
        }

        return lRet;
    }
    private static final String SQL_FNC_CREATE_SEQ = 
        "{? = call SCG_FNC_CREATE_SEQ(?,?,?,?,?)}";

    public static boolean getCreateSeq(long sTranId, long InSysId, 
                                       long starWith, long maxValue, 
                                       String namSeq, 
                                       Connection con) throws SCAException {
        boolean bRet = false;
        try {
            List lParam = new ArrayList();
            lParam.add(new Long(sTranId));
            lParam.add(new Long(InSysId));
            lParam.add(new Long(starWith));
            lParam.add(new Long(maxValue));
            lParam.add(new String(namSeq));

            if (DataAccessObject.callToStoreFun(SQL_FNC_CREATE_SEQ, lParam, 
                                                con, new ConnectorVO()) == 1) {
                bRet = true;
            }

        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        } catch (ClassCastException cce) {
            throw new SCAException("::" + cce.getCause() + "::" + 
                                   cce.getMessage(), cce);
        }
        return bRet;
    }

    private static final String SQL_FNC_RECREATE_SEQ = 
        "{? = call SCG_FNC_RECREATE_SEQ(?,?,?,?)}";

    public static boolean getUpdateSeq(long sTranId, long InSysId, 
                                       long starWith, long maxValue, 
                                       Connection con) throws SCAException {
        boolean bRet = false;
        try {
            List lParam = new ArrayList();
            lParam.add(new Long(sTranId));
            lParam.add(new Long(InSysId));
            lParam.add(new Long(starWith));
            lParam.add(new Long(maxValue));
            if (DataAccessObject.callToStoreFun(SQL_FNC_RECREATE_SEQ, lParam, 
                                                con, new ConnectorVO()) == 1) {
                bRet = true;
            }
        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        } catch (ClassCastException cce) {
            throw new SCAException("::" + cce.getCause() + "::" + 
                                   cce.getMessage(), cce);
        }
        return bRet;
    }
    private static final String SQL_FNC_DROP_SEQ = 
        "{? = call SCG_FNC_DROP_SEQ(?)}";

    public static boolean getDropSeq(long tranId, 
                                     Connection con) throws SCAException {
        boolean bRet = false;
        try {
            List lParam = new ArrayList();
            lParam.add(new Long(tranId));
            if (DataAccessObject.callToStoreFun(SQL_FNC_DROP_SEQ, lParam, con, 
                                                new ConnectorVO()) == 1) {
                bRet = true;
            }
        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        } catch (ClassCastException cce) {
            throw new SCAException("::" + cce.getCause() + "::" + 
                                   cce.getMessage(), cce);
        }
        return bRet;
    }

    private static final String SQL_MAX_SEQ = 
        "SELECT   MAX(END_FOLIO) VALIDO\n" + "FROM CFD_SERIES_FOLIOS\n" + 
        "WHERE UPPER(SERIE_NAME) = UPPER(?) AND INSYS_ID = TO_NUMBER(?) AND STATUS IN('ACTIVO','CONSUMIDO')";

    public static String getValMaxSeq(String namSerie, 
                                      long insysId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(namSerie);
        lParams.add(new Long(insysId));
        List lTmp = 
            DataAccessObject.select(SQL_MAX_SEQ, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("VALIDO"));
        }
        return "";
    }
    private static final String SQL_VAL_FOLIO_NEXT = 
        "SELECT   FOLIO_NEXT FROM CFD_SERIES_FOLIOS\n" + 
        "WHERE SERIE_TRANSACTION_ID = ?";

    public static String getValFolNext(long tranId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(tranId));
        List lTmp = 
            DataAccessObject.select(SQL_VAL_FOLIO_NEXT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);

            return ((String)(hmRow).get("FOLIO_NEXT"));
        }
        return "";

    }

    private static final String SQL_VALID_INTERSEC_SEQ = 
        //" SELECT MIN(S.START_FOLIO) START_FOLIO, MAX(S.END_FOLIO) END_FOLIO \n" + 
        " SELECT S.START_FOLIO, S.END_FOLIO \n" + 
        "  FROM CFD_SERIES_FOLIOS S\n" + " WHERE 1=1\n" + 
        "   AND S.STATUS = 'POR ACTIVAR'\n" + 
        "   AND UPPER(SERIE_NAME) = UPPER(?)\n" + 
        "   AND INSYS_ID = TO_NUMBER(?)\n" + "   AND \n" + "     (\n" + 
        "         (  \n" + "            S.START_FOLIO <> S.FOLIO_NEXT \n" + 
        "            AND (\n" + 
        "                (TO_NUMBER(?) BETWEEN TO_NUMBER(S.START_FOLIO) AND TO_NUMBER(S.END_FOLIO) )\n" + 
        "                OR (TO_NUMBER(?)  BETWEEN TO_NUMBER(S.START_FOLIO) AND TO_NUMBER(S.END_FOLIO) )\n" + 
        "                OR (TO_NUMBER(S.START_FOLIO) > TO_NUMBER(?)  AND TO_NUMBER(S.END_FOLIO) < TO_NUMBER(?) )\n" + 
        "            )\n" + "         )\n" + "         OR\n" + 
        "         (  \n" + "            S.START_FOLIO = S.FOLIO_NEXT \n" + 
        "            AND (\n" + 
        "                (TO_NUMBER(?)  BETWEEN TO_NUMBER(S.START_FOLIO) AND TO_NUMBER(S.END_FOLIO) )\n" + 
        "                OR (TO_NUMBER(?)  BETWEEN TO_NUMBER(S.START_FOLIO) AND TO_NUMBER(S.END_FOLIO) )\n" + 
        "                OR (TO_NUMBER(S.START_FOLIO) > TO_NUMBER(?)  AND TO_NUMBER(S.END_FOLIO) < TO_NUMBER(?)))))\n";

    public static List getSfValidTranSeq(String serieName, long inSys, 
                                         long folioIni, 
                                         long folioFin,
                                         long seqSerTrans) throws SQLException {
        String sSQL = SQL_VALID_INTERSEC_SEQ;
        List lParams = new ArrayList();
        lParams.add(serieName);
        lParams.add(new Long(inSys));
        lParams.add(new Long(folioIni));
        lParams.add(new Long(folioFin));
        lParams.add(new Long(folioIni));
        lParams.add(new Long(folioFin));
        lParams.add(new Long(folioIni));
        lParams.add(new Long(folioFin));
        lParams.add(new Long(folioIni));
        lParams.add(new Long(folioFin));
        List lRet = new ArrayList();
        
        //En caso de que se proporcione un numero de seq de serieTran significa que es modificacion
        //y se debe exceptuar ese registro en esta busqueda
        if(seqSerTrans != 0){
            lParams.add(new Long(seqSerTrans));
            sSQL += " AND S.SERIE_TRANSACTION_ID <> ? ";
        }
        sSQL += " ORDER BY S.START_FOLIO";

        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CfdSeriesFoliosDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    
    public static void inactivateSerTrans (String serTrans, String userId, Date dNow, Connection conGlobal) throws SQLException{
        CfdSeriesFoliosDO doFilter = new CfdSeriesFoliosDO();
        doFilter.setSerieTransactionId(Long.parseLong(serTrans));
        CfdSeriesFoliosDO doRow = new CfdSeriesFoliosDO();
        doRow.setLastUpdateDatetime(dNow);
        doRow.setLastUpdateUser(userId);
        doRow.setStatus(Constants.INACTIV);
        update(doRow, doFilter, conGlobal);
    }
    
    public static void activateSerTrans (String serTrans,String pathCer,String pathKey,String passKey, String userId, Date dNow, Connection conGlobal) throws SQLException{
        CfdSeriesFoliosDO doFilter = new CfdSeriesFoliosDO();
        doFilter.setSerieTransactionId(Long.parseLong(serTrans));
        CfdSeriesFoliosDO doRow = new CfdSeriesFoliosDO();
        doRow.setLastUpdateDatetime(dNow);
        doRow.setLastUpdateUser(userId);
        doRow.setCertPath(pathCer);
        doRow.setKeyPath(pathKey);
        doRow.setPasswordKey(passKey);
        update(doRow, doFilter, conGlobal);
    }
}