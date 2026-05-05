package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;

import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.ComplaintsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.UuidStatusVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class UuidStatusDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(UuidStatusDAO.class);
    private static final UuidStatusVO Uuid = new UuidStatusVO();
    
    public static List select(UuidStatusVO doFilter, UuidStatusVO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        return lRet;
    }

    public static List select(UuidStatusVO doRow,  
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        return lRet;
    }
    public static int insert(UuidStatusVO doRow, 
                             Connection conGlobal) throws SQLException {
        return 0;
    }

    public static int delete(UuidStatusVO doFilter, 
                             Connection conGlobal) throws SQLException {
        return 0;
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return 0;
    }

    public static int update(UuidStatusVO doNewVal, UuidStatusVO doFilter, 
                             Connection conGlobal) throws SQLException {
        return 0;
    }
    private static final String GET_UUID_STATUS_VO = 
        "SELECT * FROM UUID_STATUS WHERE 1=1 ";
        
    /**Funcion que se encarga de tomar de la base de datos la informacion requerida para la busqueda de lote
     * @param doFilter Es el objeto que contiene el filtrado con el que se realiza la busqueda
     * @param sOrder Es el objeto que contiene el orden en que se muestra la busqueda
     * @return regresa una lista de los elementos encontrados
     * @throws SQLException si algun dato es incorrecto, se manda una exepcion
     */
    public static List getSelectUuidStatus(HashMap hmUUID) throws Exception {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        String sQueryUUIDVO = GET_UUID_STATUS_VO;

        String string = (String)hmUUID.get("UUID");
        //String[] parts = string.split("_");
        //String cadena = "'" + parts[0] + "%'";
        String cadena = "'" + string + "%'";
         
        System.out.println(hmUUID.get("RC_RESPONSE_DATE_I"));
        if(hmUUID.get("UUID")!= null) {
                        sQueryUUIDVO += "AND UUID like " + cadena + " \n" ;
                        //lParams.add(cadena);
        }
        if(hmUUID.get("ACC_ID")!= null) {
                        sQueryUUIDVO += "AND ACC_ID = ?\n" ;
                        lParams.add(hmUUID.get("ACC_ID"));
        }
        if(hmUUID.get("FOL_ID")!= null) {
                        sQueryUUIDVO += "AND FOL_ID = ?\n" ;
                        lParams.add(hmUUID.get("FOL_ID"));
        }
        if(hmUUID.get("CANCELLED_STATUS")!= null) {
                        sQueryUUIDVO += "AND CANCELLED_STATUS = ?\n" ;
                        lParams.add(hmUUID.get("CANCELLED_STATUS"));
        }
        if(hmUUID.get("PAYMENT_ID")!= null) {
                        sQueryUUIDVO += "AND PAYMENT_ID = ?\n" ;
                        lParams.add(hmUUID.get("PAYMENT_ID"));
        }
        if(hmUUID.get("CNOTE_ID")!= null) {
                        sQueryUUIDVO += "AND CNOTE_ID = ?\n" ;
                        lParams.add(hmUUID.get("CNOTE_ID"));
        }
        if(hmUUID.get("TIPO")!= null) {
                        sQueryUUIDVO += "AND TIPO = ?\n" ;
                        lParams.add(hmUUID.get("TIPO"));
        }
        if (hmUUID.get("RC_RESPONSE_DATE_I")!= null) {
            if (hmUUID.get("RC_RESPONSE_DATE_F")!= null) {
                lParams.add(hmUUID.get("RC_RESPONSE_DATE_I"));
                lParams.add(hmUUID.get("RC_RESPONSE_DATE_F"));
                sQueryUUIDVO += "AND TO_DATE(TO_CHAR(RC_RESPONSE_DATE,'DD/MM/YYYY'),'DD/MM/YYYY') BETWEEN TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY') ";
                   
            } else {
                lParams.add(hmUUID.get("RC_RESPONSE_DATE_I"));
                sQueryUUIDVO += "AND TO_DATE(TO_CHAR(RC_RESPONSE_DATE,'DD/MM/YYYY'),'DD/MM/YYYY') = TO_DATE(?,'DD/MM/YYYY') ";
            }
        }
        
        System.out.println(sQueryUUIDVO);
        try {
                for (Iterator i = DataAccessObject.select(sQueryUUIDVO, lParams, 
                                                        null, new ConnectorVO()).iterator(); i.hasNext(); ) {
                                UuidStatusVO voTmp = UuidStatusVO.buildFromDO((HashMap)i.next());
                                lTmp.add(voTmp);
                            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lTmp;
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

}
