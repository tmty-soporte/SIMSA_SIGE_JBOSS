package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MovementsDO;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ParcializarMngr {

    /**@created: SALVADOR MORENO
     * QUERY QUE BUSCA SI UN USUARIO TIENE UN NIVEL ACTIVO PARA PARCIALIZAR
     */
    private static String QUERY_NIVEL_USUARIO = 
        "SELECT LDXU.LDISC_ID, LDXU.USER_ID, LD.LDISC_MAXIMUM_PARTIAL, LD.LDISC_PERCENT_PARTIAL, LD.LDISC_FREE_ALL, LDISC_COND_MONTHS " + 
        "FROM CAT_LEVELS_DISCOUNTS_X_USERS LDXU " + 
        "INNER JOIN CAT_LEVELS_DISCOUNTS LD ON (LD.LDISC_ID = LDXU.LDISC_ID) " + 
        "WHERE LDXU.USER_ID = ? " + "AND LD.LDISC_STATUS = ?";

    /**@CREATED: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA EN DONDE EL REGISTRO 0 CONTIENE LA INFORMACION
     * DEL NIVEL PARA PARCIALIZAR DE UN USUARIO
     * @param userid ID DE USUARIA DEL CUAL QUIERO SU INFORMACION DE NIVEL
     * @return
     * @throws SQLException
     */
    public static List getNivelUsuario(String userid) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(userid);
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_NIVEL_USUARIO, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CatLevelsDiscountsVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**@created: SALVADOR MORENO 
     * Query que obtiene el consecutivo para insertar en HPAR_ID DE HIS_PARTIALITY
     */
    private static final String GET_HPAR_ID = 
        "SELECT SEQ_HIS_PARTIALITY.NEXTVAL FROM DUAL";

    /**@created: SALVADOR MORENO 
     * Función que obtiene el consecutivo siguiente de la nueva parcialidad insertar
     * 
     * @return              regresa el id de la parcialidad a insertar
     * @throws SQLException lanza excepción en caso de error en con la base
     */
    public static long getHparIdSeq() throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_HPAR_ID, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    /**@created: SALVADOR MORENO
     * QUERY QUE ME REGRESA EL PERIODO ACTUAL DE UNA CUENTA
     */
    private static String QUERY_CURRENT_PERIOD = 
        "SELECT A.ACC_ID, CP.CCC_PERIOD " + "FROM ACCOUNTS A " + 
        "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON " + 
        "(CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID) " + 
        "WHERE A.ACC_ID = ?";

    /**@created: SALVADOR MORENO
     * FUNCION QUE ME REGRESA EL PERIODO ACTUAL DE UNA CUENTA
     * @param acc_id CUENTA DE LA CUAL QUIERO OBTENER SU PERIODO COMERCIAL ACTUAL
     * @return
     * @throws SQLException
     */
    public static String getCurrentPeriod(long acc_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(acc_id));
        List lTmp = 
            DataAccessObject.select(QUERY_CURRENT_PERIOD, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CCC_PERIOD");
        } else
            return "0";
    }

    /**@created: SALVADOR MORENO
     * QUERY QUE BUSCA LOS MOVS_ID QUE LE PIDO QUE SE PREVIOS O IGUALES A LA ULTIMA FACTURA
     * PARA UNA CUENTA DETERMINADA
     */
    private static String QUERY_MOVS_SISTEM1 = 
        "SELECT M.MOV_ID, M.ACC_ID, M.MOV_APPLY_PERIOD, M.MOV_SUBTOTAL, " + 
        "M.MOV_AMOUNT_PAID, M.MOVS_ID, M.MOV_TOTAL, M.LAST_UPDATE_DATETIME, " + 
        "M.LAST_UPDATE_USER " + "FROM MOVEMENTS M  " + 
        "INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN TOTAL_DUE TD ON (M.ACC_ID = TD.ACC_ID) " + 
        "WHERE CG.CONG_SYSTEM = ? AND M.MOVS_ID IN (?, ?) " + 
        "AND M.ACC_ID = ? " + "AND M.MOV_APPLY_PERIOD < TD.CURRENT_DUE_PERIOD";

    /**@CREATED: SALVADOR MORENO
     * FUNCION QUE ME REGRESA LOS MOVIMIENTOS DE EMPRESA QUE DEBO CANCELAR POR PARCIALIDAD
     * @param acc_id PASO LA CUENTA A PARCIALIZAR
     * @return
     * @throws SQLException
     */
    public static List getMovsAgua(long acc_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.SISTEMA_EMPRESA));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(acc_id));
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_MOVS_SISTEM1, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /*    /**@created: SALVADOR MORENO
     * QUERY QUE BUSCA LOS MOVS_ID QUE LE PIDO QUE SE PREVIOS O IGUALES A LA ULTIMA FACTURA
     * PARA UNA CUENTA DETERMINADA
     */
    /*    private static String QUERY_MOVS_SISTEM2 =
        "SELECT M.MOV_ID, M.ACC_ID, M.MOV_APPLY_PERIOD, M.MOV_SUBTOTAL,  " +
        "M.MOV_AMOUNT_PAID, M.MOVS_ID, M.MOV_TOTAL, " +
        "M.LAST_UPDATE_DATETIME, M.LAST_UPDATE_USER " +
        "FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " +
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " +
        "INNER JOIN ACCOUNTS A  ON (M.ACC_ID = A.ACC_ID) " +
        "INNER JOIN LOTS L  ON (A.LOT_ID = L.LOT_ID) " +
        "INNER JOIN ( SELECT SUB_ID,SEC_ID, MAX(CCC_INVOICE) LAST_INVOICE " +
        "FROM CAT_COMMERCIAL_CALENDAR CCC " +
        "WHERE TRUNC(CCC_INVOICE)<=TRUNC(SYSDATE) GROUP BY SUB_ID,SEC_ID ) " +
        "CCC ON CCC.SEC_ID=L.SEC_ID AND CCC.SUB_ID=L.SUB_ID " +
        "WHERE CG.CONG_SYSTEM = ? AND M.MOVS_ID IN (?,?) " +
        "AND M.MOV_DATE <= CCC.LAST_INVOICE  AND ACC_ID=?";


    /**@created: SALVADOR MORENO
     * FUNCION QUE ME REGRESA LOS MOVIMIENTOS DE LIMPIEZA QUE DEBO CANCELAR POR PARCIALIDAD
     * @param acc_id
     * @return
     * @throws SQLException
     */
    /*    public static List getMovsLimpieza(long acc_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.SISTEMA_LIMPIEZA));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(acc_id));
        List lRet = new ArrayList();
        for (Iterator i =
             DataAccessObject.select(QUERY_MOVS_SISTEM2, lParams, null).iterator();
             i.hasNext(); ) {
            lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
*/

    public static List getCantidadDesglosada(double dCantidad, 
                                             double dIva) throws SQLException {
        List lRet = new ArrayList();
        double dTaxCantidad = 0.0;
        double dSubtotalCantidad = 0.0;
        dTaxCantidad = (dCantidad / (100 + dIva)) * dIva;
        //dTaxCantidad = (Math.round(((dCantidad/(100 + dIva)) * dIva) * 100) )/100;
        dSubtotalCantidad = (dCantidad - dTaxCantidad);
        //dSubtotalCantidad = (Math.round((dCantidad - dTaxCantidad) * 100) )/100;  
        lRet.add(new Double(dSubtotalCantidad));
        lRet.add(new Double(dTaxCantidad));
        return lRet;
    }
}
