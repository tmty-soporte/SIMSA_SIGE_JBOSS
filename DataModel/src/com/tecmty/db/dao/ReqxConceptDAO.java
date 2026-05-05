package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.RequestVO;
import com.tecmty.db.bean.ReqxConceptDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ReqxConceptDAO extends DataAccessObject {

    private static final ReqxConceptDO Request = new ReqxConceptDO();


    public ReqxConceptDAO() {
    }

    public static List select(ReqxConceptDO doFilter, ReqxConceptDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Request, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RequestDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ReqxConceptDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ReqxConceptDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Request, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Request, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ReqxConceptDO doNewVal, ReqxConceptDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


    /**
     * Query que busca los conceptos asosiados a una solicitud
     */
    private static final String GET_REQ_X_CON_ID = 
        "SELECT RXC.CON_ID, R.FOL_ID " + "FROM REQ_X_CONCEPT RXC " + 
        "INNER JOIN REQUESTS R ON (RXC.REQ_ID = R.REQ_ID)" + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = RXC.CON_ID) " + 
        "WHERE RXC.REQ_ID = ? AND CC.CON_TYPE = ?";


    /**
     * Función que busca los conceptos asosiados a una solicitud, que pertenezcan al tipo PRODUCTO.
     * 
     * @param solicitud     Solicitud a ser procesada.
     * @return              regresa Lista de solicitudes que contiene el concepto y folio encontrado
     * @throws SQLException Lanza excepción en caso de error en la lógica
     */
    public static List getReqxConId(long solicitud) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(solicitud));
        lParams.add(new Long(Constants.CON_TYPE_PRODUCT)); //0 es para denotar que solo debe encontrar los productos de la solicitud
        for (Iterator it = 
             select(GET_REQ_X_CON_ID, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add((RequestVO)RequestVO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }
}
