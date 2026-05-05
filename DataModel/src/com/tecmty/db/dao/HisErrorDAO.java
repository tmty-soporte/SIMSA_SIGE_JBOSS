package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisErrorDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class HisErrorDAO extends DataAccessObject {
   
    private static Log log = LogFactory.getLog(HisErrorDAO.class);
    private static final HisErrorDO HisError = new HisErrorDO();
    
    public static final String HIS_ERROR_DO_SQL = "SELECT HIS_ERROR_ID, ERROR_NUM, ERROR_TXT, FECHA_OPERACION, OPERACION, DESCRIPCION_OPERACION from ( SELECT HE.HIS_ERROR_ID, HE.ERROR_NUM, HE.ERROR_TXT, HE.FECHA_OPERACION, HE.OPERACION, HE.DESCRIPCION_OPERACION FROM HIS_ERROR HE ";
    
    public static List getHistorialErroresDO(HisErrorDO doFilter,
                                             String sOrder) throws SCAException {
        String sSQL = HIS_ERROR_DO_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sTmp;
        String sWhereAnd = "WHERE ";
        lTmp = doFilter.getErrorNum();
        if(lTmp != 0){
            sSQL += sWhereAnd + "he.error_num = ? ";
            sWhereAnd = "AND ";
            lFilter.add(new Long(lTmp));
        }
        sTmp = doFilter.getOperacion();
        if (sTmp != null){
            sSQL += sWhereAnd + "UPPER(he.operacion) LIKE UPPER(?) ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        Date dTmp = doFilter.getFechaOperacion();
        if (dTmp != null) {
            if(doFilter.getFechaFinal() != null) {
                sSQL += sWhereAnd + "trunc(he.fecha_operacion) <= ? ";
                lFilter.add(doFilter.getFechaFinal());
                sSQL += "AND trunc(he.fecha_operacion) >= ?";
                lFilter.add(dTmp);
                sWhereAnd = "AND ";
            } else {
                sSQL += sWhereAnd + "trunc(he.fecha_operacion) = ? ";
                lFilter.add(dTmp);
                sWhereAnd = "AND ";
            }
        }
        
        if(sOrder != null){
            sSQL += " order by " + sOrder;
        }
        sSQL += ") WHERE ROWNUM <= " + getMaxNumRegs();
        try {
            for (Iterator i = 
                 select(sSQL, lFilter, null, getMaxNumRegs(), new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(HisErrorDO.buildFromDO((HashMap)i.next()));
        }catch (SQLException e){
            throw new SCAException(e);
        }
        return lRet;
    }
    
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
    

   public static List select(HisErrorDO doFilter, 
                             HisErrorDO doOrder, 
                             Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisError, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(HisErrorDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(HisErrorDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisError, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisErrorDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static int insert(HisErrorDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisErrorDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisError, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisError, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisErrorDO doNewVal, HisErrorDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, new ConnectorVO());
    }
}
