package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisPartialityDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class HisPartialityDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(HisPartialityDAO.class);
    private static final HisPartialityDO hisPartiality = new HisPartialityDO();

    public HisPartialityDAO() {
    }

    public static List select(HisPartialityDO doFilter, 
                              HisPartialityDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(hisPartiality, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisPartialityDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisPartialityDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisPartialityDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(hisPartiality, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(hisPartiality, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(HisPartialityDO doNewVal, 
                             HisPartialityDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    /**@CREATED: SALVADOR MORENO
     * ESTE QUERY TRAE EL NOMBRE COMPLETO DEL DUEÑO DE UNA CUENTA, SU DIRECCION, SU ADEUDO,
     * EL PERIODO AL QUE DEBE Y MESES DE ADEUDO.
     */
    private static final String REZAGO_USUARIO_SQL = 
        "SELECT A.ACC_ID, C.CLN_NAME || ' ' || C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 NOMBRE, " + 
        "L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CR.RZN_NAME,NULL,'',' COL. ' ||CR.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) DIRECCION," +
        "TD.TOTAL_AMOUNT1_LAST_PERIOD + " + 
        "TD.TOTAL_AMOUNT1_TAX_LAST_PERIOD CANTIDAD_PAGAR, " + 
        "TD.LAST_DUE_PERIOD MES_FACTURADO, TD.TOTAL_AMOUNT1_LAST_PERIOD, TOTAL_AMOUNT1_TAX_LAST_PERIOD, " + 
        "DM.DUE_MONTHS FROM ACCOUNTS A INNER JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID) " + 
        "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) INNER JOIN CAT_RESIDENTIAL_ZONE CR " + 
        "ON (CR.RZN_ID = L.RZN_ID) INNER JOIN TOTAL_DUE TD ON (TD.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN DUE_MONTHS DM ON (DM.ACC_ID = A.ACC_ID) WHERE A.ACC_ID=? AND A.ACC_STATUS = ? ";

    /**@created: SALVADOR MORENO
     * FUNCION PARA OBTENER DATOS DE LA CUENTA NECESARIOS PARA PARCIALIZAR
     * @param accId CUENTA QUE SIRVE DE FILTRO PARA TRAER LOS DATOS
     * @return
     * @throws SQLException
     */
    public static List getData(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new String(Constants.ACTIV));
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(REZAGO_USUARIO_SQL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(AccountsVO.buildFromDO((HashMap)i.next()));
        }

        return lRet;
    }

    private static final String GET_PARCIALIDAD_PENDIENTE = 
        "SELECT COUNT(*) CONTADOR FROM MOVEMENTS M " + 
        "INNER JOIN HIS_PARTIALITY HP ON (M.HPAR_ID = HP.HPAR_ID)" + 
        "WHERE M.ACC_ID = ? AND M.MOVS_ID IN (?,?)";

    public static long getParcialidadPendiente(long accId) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));

        lTmp = 
DataAccessObject.select(GET_PARCIALIDAD_PENDIENTE, lParams, null, 
                        new ConnectorVO());

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CONTADOR")).longValue();
        } else
            return 0;
    }

}
