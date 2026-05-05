package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.ConditioningsDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MetersDO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.MicromedicionForm;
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


public class MicromedicionMngr {
    private static Log log = LogFactory.getLog(MicromedicionMngr.class);

    private static String QUERY_FONTANEROS_SQL = 
        "SELECT U.USER_ID,U.LASTNAME1||' '||U.LASTNAME2||', '||U.NAME AS NAME " + 
        "FROM CAT_USERS U " + 
        "INNER JOIN USER_X_ROLES UR ON (U.USER_ID = UR.USER_ID)" + 
        "INNER JOIN ROLES R ON (R.ROL_ID = UR.ROL_ID) WHERE R.ROL_NAME = 'FONTANERO' AND U.STATUS = 'A'";

    /**Funcion encargada de traer el fontanero con sus respectivos datos
     * @return regresa una lista con la informacion del fontanero
     * @throws SQLException
     */
    public static List getFontanerosName() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_FONTANEROS_SQL, null, "NAME", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    private static String QUERY_TECNICOS_SQL = 
        "SELECT A.USER_ID, B.LASTNAME1||' '||B.LASTNAME2||', '||B.NAME AS NAME " + 
        "  FROM TECHNICIANS A, " + 
        "       CAT_USERS B " + 
        " WHERE 1=1 " + 
        "   AND A.USER_ID = B.USER_ID " + 
        "   AND B.STATUS = 'A' ";
    
    /**Funcion encargada de traer el tecnico con sus respectivos datos
     * @return regresa una lista con la informacion del tecnico
     * @autor Miguel Aguilar
     * @throws SQLException
     */
    public static List getTecnicosName() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_TECNICOS_SQL, null, "NAME", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static String QUERY_ESTATUS_MEDIDORES_RETIRADOS_SQL = 
        "SELECT to_char(MTS_ID) MTS_ID,MTS_DESCRIPTION FROM CAT_METER_STATUS WHERE " + 
        "(MTS_ID=" + Constants.MET_STATUS_ALMACEN + " OR MTS_ID=" + 
        Constants.MET_STATUS_REPARACION + " OR MTS_ID=" + 
        Constants.MET_STATUS_PRUEBAS + " OR MTS_ID=" + 
        Constants.MET_STATUS_BAJA + " OR MTS_ID=" + 
        Constants.MET_STATUS_TALLER + " ) ";

    /**Funcion encargada de traer los medidores con cierta descripcion
     * @return regresa una lista con los medidores con cierta descripcion
     * @throws SQLException si algun dato viene incorrecto se manda una exepcion
     */
    public static List getEstatusMedidoresRetirados() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_ESTATUS_MEDIDORES_RETIRADOS_SQL, 
                                     null, "MTS_DESCRIPTION", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("MTS_ID"), (String)hmTmp.get("MTS_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }


    private static String QUERY_ESTATUS_MEDIDORES_SQL = 
        "SELECT TO_CHAR(MTS_ID) MTS_ID,MTS_DESCRIPTION FROM CAT_METER_STATUS WHERE MTS_ID != " + 
        Constants.MET_STATUS_CAPTURA;

    /**Funcion encargada de traer los medidores con cierta descripcion
     * @return regresa una lista con los medidores con cierta descripcion
     * @throws SQLException si algun dato viene incorrecto se manda una exepcion
     */
    public static List getEstatusMedidores() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_ESTATUS_MEDIDORES_SQL, null, 
                                     "MTS_DESCRIPTION", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("MTS_ID"), (String)hmTmp.get("MTS_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }


    private static String QUERY_ESTATUS_MEDIDORES_INSTALADOS_SQL = 
        "SELECT to_char(MTS_ID) MTS_ID,MTS_DESCRIPTION FROM CAT_METER_STATUS WHERE " + 
        "(MTS_ID=" + Constants.MET_STATUS_INSTALADO + " OR MTS_ID=" + 
        Constants.MET_STATUS_REINSTALACION + " )";

    /** Funcion encargada de traer los medidores con cierta descripcion
     * @return regresa una lista con los medidores con cierta descripcion
     * @throws SQLException si algun dato viene incorrecto se manda una exepcion
     */
    public static List getEstatusMedidoresInstalados() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_ESTATUS_MEDIDORES_INSTALADOS_SQL, 
                                     null, "MTS_DESCRIPTION", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("MTS_ID"), (String)hmTmp.get("MTS_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    /**Funcion encargada de construir una fila para actualizarla
     * @param voFilter es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un doRow con la fila que se va a actualizar
     * @throws com.tecmty.SCAException si algun dato es incorrecto se manda una exepcion
     */
    public static AccountsDO buildRowForUpdateAccounts(MicromedicionVO voFilter, 
                                                       Connection con) throws SCAException {
        MicromedicionVO doTmp = voFilter;
        AccountsDO doRow = new AccountsDO();
        if (doTmp.getBandTerminada() == 1)
            return null;
        else {
            //TODO Validar que JOBFLAG sea 2
            //if (doTmp.getJobId() != Constants.JOBID_OBSERVACIONES) {
             if (doTmp.getJobFlag() != Constants.JOBFLAG_2) {
                if /*doTmp.getMeterIns() != null  ||*/(doTmp.getBandBorraIns() != 
                                                       0) {
                    doRow.setAccMeter(doTmp.getMeterIns());
                    doRow.setMbrId(doTmp.getMbrIns());
                    if (doTmp.getAverageSuggested() > 0)
                        doRow.setConsumoSugerido(doTmp.getAverageSuggested());
                    if (doTmp.getFixConsumption() > 0)
                        doRow.setPromedioFijo(doTmp.getFixConsumption());


                    doRow.setLastUpdateUser(voFilter.getLastUpdateUser());
                    Date dNow = new Timestamp(System.currentTimeMillis());
                    doRow.setLastUpdateDateTime(dNow);
                    return doRow;
                } else {
                    if (doTmp.getAverageSuggested() > 0)
                        doRow.setConsumoSugerido(doTmp.getAverageSuggested());
                    if (doTmp.getFixConsumption() > 0)
                        doRow.setPromedioFijo(doTmp.getFixConsumption());
                    doRow.setLastUpdateUser(voFilter.getLastUpdateUser());
                    Date dNow = new Timestamp(System.currentTimeMillis());
                    doRow.setLastUpdateDateTime(dNow);

                    try {
                        UpdateMetDmtNull(doTmp.getAverageSuggested(), 
                                         doTmp.getFixConsumption(), 
                                         voFilter.getLastUpdateUser(), dNow, 
                                         MicromedicionDAO.getMicromedicionNotmVO(voFilter).getAccId(), 
                                         con);
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }

                    return null;
                }
            } else {

                if (doTmp.getAverageSuggested() > 0)
                    doRow.setConsumoSugerido(doTmp.getAverageSuggested());
                if (doTmp.getFixConsumption() > 0)
                    doRow.setPromedioFijo(doTmp.getFixConsumption());

                if (doTmp.getAverageSuggested() > 0 || 
                    doTmp.getFixConsumption() > 0) {
                    doRow.setLastUpdateUser(voFilter.getLastUpdateUser());
                    Date dNow = new Timestamp(System.currentTimeMillis());
                    doRow.setLastUpdateDateTime(dNow);
                    return doRow;
                } else
                    return null;

            }
        }

    }


    /**Funcion encargada de construir un registro para insertarlo en la tabla de conditionuings
     * @param voFilter es el objeto que contiene el filtrado
     * @return regresa un ConditioningsDO con el registro a insertar
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una exepcion
     */
    public static ConditioningsDO buildRowForInsertConditionings(MicromedicionVO voFilter) throws SCAException {
        MicromedicionVO doTmp = voFilter;
        ConditioningsDO doRow = new ConditioningsDO();

        Date dNow = new Timestamp(System.currentTimeMillis());
        try {
            doRow.setAccId(MicromedicionDAO.getMicromedicionNotmVO(voFilter).getAccId());
            doRow.setCreatedDatetime(dNow);
            doRow.setCreatedUser(voFilter.getLastUpdateUser());
            doRow.setCdtDate(doTmp.getConditioningDate());


        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return doRow;
    }

    private static final String UPDATE_MET_MBR_NULL_WITH_FIX_CONSUMPTION_AND_SUGGESTED_CONSUMPTION = 
        "UPDATE ACCOUNTS SET ACC_SUGGESTED_CONSUMPTION=?, ACC_FIX_CONSUMPTION=?, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?,  MET_ID=0, MBR_ID=NULL WHERE ACC_ID=? ";

    private static final String UPDATE_MET_MBR_NULL_WITH_ACC_SUGGESTED_CONSUMPTION = 
        "UPDATE ACCOUNTS SET ACC_SUGGESTED_CONSUMPTION=?, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?,  MET_ID=0, MBR_ID=NULL WHERE ACC_ID=? ";

    private static final String UPDATE_MET_MBR_NULL_WITH_FIX_CONSUMPTION = 
        "UPDATE ACCOUNTS SET ACC_FIX_CONSUMPTION=?, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?,  MET_ID=0, MBR_ID=NULL WHERE ACC_ID=? ";

    private static final String UPDATE_MET_MBR_NULL_WITHOUT_FIX_CONSUMPTION = 
        "UPDATE ACCOUNTS SET LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?,  MET_ID=0, MBR_ID=NULL WHERE ACC_ID=? ";


    /**Funcion encargada de poner vacios los campos met_id y mbr_id de la tabla de Accounts en caso de que
     * en una orden de micromedición unicamente se retire el medidor y ya no se le instale ninguno.
     * @param accId es la variable que sirve como filtro para la actualizacion
     * @return regresa iRet
     * @throws SQLException si algun dato viene incorrecto, se manda una exception
     */
    public static void UpdateMetDmtNull(long promedioSugerido, 
                                        long fixConsumption, 
                                        String lastUpdateUser, 
                                        Date lastUpdateDateTime, long accId, 
                                        Connection con) throws SQLException {
        List lParams = new ArrayList();
        if (fixConsumption > 0) {
            if (promedioSugerido > 
                0) { //actualizamos promedio sugerido y promedio fijo sugerido
                lParams.add(new Long(promedioSugerido));
                lParams.add(new Long(fixConsumption));
                lParams.add(new String(lastUpdateUser));
                lParams.add(lastUpdateDateTime);
                lParams.add(new Long(accId));
                DataAccessObject.executeUpdate(UPDATE_MET_MBR_NULL_WITH_FIX_CONSUMPTION_AND_SUGGESTED_CONSUMPTION, 
                                               lParams, con, 
                                               new ConnectorVO());
            } else { //actualizamos promedio fijo sugerido
                lParams.add(new Long(fixConsumption));
                lParams.add(new String(lastUpdateUser));
                lParams.add(lastUpdateDateTime);
                lParams.add(new Long(accId));
                DataAccessObject.executeUpdate(UPDATE_MET_MBR_NULL_WITH_FIX_CONSUMPTION, 
                                               lParams, con, 
                                               new ConnectorVO());
            }
        } else { //actualizamos promedio sugerido
            if (promedioSugerido > 0) {
                lParams.add(new Long(promedioSugerido));
                lParams.add(new String(lastUpdateUser));
                lParams.add(lastUpdateDateTime);
                lParams.add(new Long(accId));
                DataAccessObject.executeUpdate(UPDATE_MET_MBR_NULL_WITH_ACC_SUGGESTED_CONSUMPTION, 
                                               lParams, con, 
                                               new ConnectorVO());
            } else { //unicamente los usuario de modificacion
                lParams.add(new String(lastUpdateUser));
                lParams.add(lastUpdateDateTime);
                lParams.add(new Long(accId));
                DataAccessObject.executeUpdate(UPDATE_MET_MBR_NULL_WITHOUT_FIX_CONSUMPTION, 
                                               lParams, con, 
                                               new ConnectorVO());
            }
        }

    }

    /**Funcion encargada de construir una fila con el filtrado para la actualizacion de la cuenta
     * @param voFilter Es el objeto que contiene el filtrado que se va a realizar
     * @return regrea un objeto del tipo AccountsDO con el filtrado que se va a realizar
     * @throws com.tecmty.SCAException si algun dato es incorrecto se manda una exepcion
     */
    public static AccountsDO buildFilterForUpdateAccounts(MicromedicionVO voFilter) throws SCAException {
        AccountsDO doRow = new AccountsDO();
        long lTmp = 0;

        try {
            lTmp = 
MicromedicionDAO.getMicromedicionNotmVO(voFilter).getAccId();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lTmp > 0)
            doRow.setAccId(lTmp);
        return doRow;
    }

    /**Funcion encargada de construir una fila de la actualizacion del medidor retirado
     * @param voFilter Es el objeto que contiene el filtrado que se va a realizar para su actualizacion
     * @return regresa un objeto del tipo MetersDO con la actualizacion que se va a realizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto se manda una excepcion
     */
    public static MetersDO buildRowForUpdateMetersRet(MicromedicionVO voFilter) throws SCAException {
        MicromedicionVO doTmp = voFilter;
        MetersDO doRow = new MetersDO();
        if (doTmp.getBandTerminada() == 1) //la orden de micro esta terminada
            return null;
        else {
            //if (doTmp.getJobId() != Constants.JOBID_OBSERVACIONES) {
             if (doTmp.getJobFlag() != Constants.JOBFLAG_2) {
                doRow.setLastUpdateUser(voFilter.getLastUpdateUser());
                Date dNow = new Timestamp(System.currentTimeMillis());
                doRow.setLastUpdateDateTime(dNow);

                if (voFilter.getMeterOut() != null) {
                    if (doTmp.getMtsIdRet() > 0) {
                        doRow.setMtsId(doTmp.getMtsIdRet());
                        return doRow;
                    } else {
                        log.debug("MEDIDOR S/E");
                        return null;
                    }
                } else {
                    log.debug("MEDIDOR RET VACIO");
                    return null;
                }
            } else
                return null;
        }
    }

    /**Funcion encargada de construir el filtrado para la actualizacion del medidor Retirado
     * @param voFilter Es el objeto que contiene el filtrado que se va a realizar 
     * @return regresa un objeto del tipo MeterDO con el filtrado ya realizado
     * @throws com.tecmty.SCAException si algun dato viene incorrecto se manda una excepcion
     */
    public static MetersDO buildFilterForUpdateMetersRet(MicromedicionVO voFilter) throws SCAException {
        MetersDO doRow = new MetersDO();
        if (voFilter.getMeterOut() != null && voFilter.getMbrOut() >= 0) {
            doRow.setMetId(voFilter.getMeterOut());
            doRow.setMbrId(voFilter.getMbrOut());
        }
        //if (voFilter.getMbrOut() > 0)
        //	doRow.setMbrId(voFilter.getMbrOut());
        return doRow;
    }

    /**Funcion encargada de construir una fila para la actualizacion del medidor instalado
     * @param voFilter Es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un objeto del tipo MetersDO con el filtrado ya realizado
     * @throws com.tecmty.SCAException si algun dato viene incorrecto se manda una excepcion
     */
    public static MetersDO buildRowForUpdateMetersIns(MicromedicionVO voFilter) throws SCAException {
        MicromedicionVO doTmp = voFilter;
        MetersDO doRow = new MetersDO();
        if (doTmp.getBandTerminada() == 
            1) //la orden de micro ya esta terminada
            return null;
        else { //si el trabajo es diferente de observaciones y no existe medidor a instalar
            //if (doTmp.getJobId() != Constants.JOBID_OBSERVACIONES) {
             if (doTmp.getJobFlag()!= Constants.JOBFLAG_2) {
                doRow.setLastUpdateUser(voFilter.getLastUpdateUser());
                Date dNow = new Timestamp(System.currentTimeMillis());
                doRow.setLastUpdateDateTime(dNow);

                if (doTmp.getBandBorraIns() != 
                    0) { //en teoria si doTmp.getBandBorraIns() != 0 es porque doTmp.getMeterIns() != null && doTmp.getMbrIns() >= 0
                    //if(doTmp.getMeterIns() != null && doTmp.getMbrIns() >= 0){   
                    if (doTmp.getMtsIdIns() > 0) {
                        doRow.setMtsId(doTmp.getMtsIdIns());
                        return doRow;
                    } else
                        return null;
                    //} else
                    //     return null;
                } else
                    return null;
            } else {
                return null;
            }
        }

    }

    /**Funcion encargada de construir un filtrado para la actualizacion del medidor instalado
     * @param voFilter Es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un objeto del tipo MetersDO con el filtrado ya realizado
     * @throws com.tecmty.SCAException si algun dato viene incorrecto se manda una excepcion
     */
    public static MetersDO buildFilterForUpdateMetersIns(MicromedicionVO voFilter) throws SCAException {
        MetersDO doRow = new MetersDO();
        if (voFilter.getMeterIns() != null && voFilter.getMbrIns() >= 0) {
            doRow.setMetId(voFilter.getMeterIns());
            doRow.setMbrId(voFilter.getMbrIns());
        }
        //if (voFilter.getMbrIns() > 0)
        //	doRow.setMbrId(voFilter.getMbrIns());
        return doRow;
    }

    /**Funcion encargada de traer los meses de condicionamiento que se le aplica a la notm
     * si la casilla en la pagina de resultado de micromedicion esta habilitada se le agregan 2 meses
     * de condicionamiento en la tabla de MICRO_MED
     * @param meses le entra como parametro un 15, ya que en la tabla de GENERAL_PARAMETERS su
     * valor regresa un 2, que son los meses de condicionamiento que se le aplican
     * @return regresa un valor de 2 que despues se guardara en la tabla de MICRO_MED
     * @throws SQLException Si algun dato viene incorrecto se manda una excepcion
     */
    public static String getMesesCondicionamiento(String meses) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(meses);
        List lTmp = 
            DataAccessObject.select("SELECT VALUE FROM GENERAL_PARAMETERS WHERE ID = ?", 
                                    lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("VALUE"));
        } else
            return null;
    }
    private static final String CAT_DEPT_VO_SQL = 
        "SELECT DEPT_NAME FROM CAT_DEPARTMENTS WHERE DEPT_ID = ?";

    public static String getDeptName(long deptId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(deptId));
        List lTmp = 
            DataAccessObject.select(CAT_DEPT_VO_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("DEPT_NAME");
        } else
            return null;
    }
    private static final String MODULES_ID_VO_SQL = 
        "SELECT MOD_ID FROM MODULES WHERE MOD_NAME = ? AND MOD_STATUS = ? ";

    /**
     * @return Regresa un CatResultsDO que contiene el Id de un Módulo que nos servira posteriormente como filtro para hacer la búsqueda
     */
    public static long buildFilterForFindModulo() {
        long valor = 0;
        List lParams = new ArrayList();
        lParams.add(Constants.MICROMEDICION);
        lParams.add(Constants.ACTIV);
        try {

            List lTmp = 
                DataAccessObject.select(MODULES_ID_VO_SQL, lParams, null, 
                                        new ConnectorVO());
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                valor = ((Double)(hmRow).get("MOD_ID")).longValue();
            }
        } catch (SQLException e) {
            log.error("Error al obtener el ID del módulo de Micromedicion", e);
        }
        return valor;
    }


    /**Funcion encargada de contruir el filtrado para la busqueda del empleado
     * @param form es el objeto de donde se obtiene el filtro
     * @return regresa un DataObject con el filtrado requerido
     */
    public static DataObject buildFilterForFindEmpleado(FormBase form) {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionVO doRow = new MicromedicionVO();
        String sTmp = null;
        if ((sTmp = forma.getNomina4e()) != null && sTmp.length() != 0)
            doRow.setPlumber(sTmp);
        return doRow;
    }


    public static DataObject buildFilterForFindCuenta(FormBase form) {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionVO doRow = new MicromedicionVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }
    private static String MICROMEDICION_STATUS_QUERY = 
        "SELECT ACC_ID ,MIC_STATUS " + "FROM MICRO_MED " + 
        "WHERE MIC_STATUS IN(?,?,?,?) AND ACC_ID = ?";

    /**
     * 
     * Verifica si existe alguna OTM con estado En Campo
     * 
     * @param accId No. de cuenta
     * @return Regresa un boleano que nos indica si la cuenta tiene o no alguna OTM con estado En Campo 
     */
    public static boolean micromedicionStatusValidate(long accId) {
        List lParams = new ArrayList();
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(Constants.EN_CAMPO);
        lParams.add(Constants.PREORDEN);
        lParams.add(Constants.ACLARACIONES);
        lParams.add(new Long(accId));
        boolean band = false;
        try {
            List lTmp = 
                DataAccessObject.select(MICROMEDICION_STATUS_QUERY, lParams, 
                                        null, new ConnectorVO());

            if (lTmp.size() != 0) {
                band = true;
            } else
                band = false;
        } catch (SQLException e) {
            log.error("Error al validar los estados de la micromedicion", e);
        }
        return band;
    }


    /**Query que se encarga de buscar una cuenta condicionada
     */
    private static final String GET_CONDITIONING = 
        "SELECT ACC_ID FROM CONDITIONINGS WHERE TRUNC(CDT_DATE) IS NOT NULL AND SYSDATE <=  TRUNC(CDT_DATE) AND ACC_ID = ? ";

    public static long getValConditioning(long accId) {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        try {
            List lTmp = 
                DataAccessObject.select(GET_CONDITIONING, lParams, null, 
                                        new ConnectorVO());
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                return ((Double)(hmRow).get("ACC_ID")).longValue();
            } else
                return 0;
        } catch (SQLException e) {
            log.error("Error al validar la cuenta condicionada", e);
        }
        return 0;
    }


    public static MicromedicionVO getMicromedicion(String pk) throws SCAException {
        MicromedicionVO doTmp = new MicromedicionVO();
        doTmp.buildPk(pk);
        MicromedicionVO voRet = null;
        try {
            voRet = MicromedicionDAO.getMicromedicionRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    public static MicromedicionDO getMicromedicion(MicromedicionDO doFilter) throws SCAException {
        MicromedicionDO doRet = null;
        try {
            doRet = MicromedicionDAO.getMicromedicionRow(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    /**Funcione encargada de contruir la fila para actualizar los datos en la tabla de micro_med
     * @param doParam es el objeto que contiene los datos a hacer actualizados
     * @return regresa un objeto del tipo micomedicionVO que contiene los datos a actualizarse
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, manda una exepcion
     */
    public static MicromedicionDO buildRowForUpdateMicromedicion(DataObject doParam) throws SCAException {
        MicromedicionVO doRow = new MicromedicionVO();
        MicromedicionVO voFilter = (MicromedicionVO)doParam;
        Date dNow = new Timestamp(System.currentTimeMillis());
        if (voFilter.getBandTerminada() == 1) {
            doRow.setLastUpdateUser(voFilter.getLastUpdateUser());
            doRow.setLastUpdateDateTime(dNow);
            //if (voFilter.getComments() != null)
            doRow.setComments(voFilter.getComments());
        } else {
            doRow.setLastUpdateUser(voFilter.getLastUpdateUser());
            doRow.setCaptureDate(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setExecutionDate(voFilter.getExecutionDate());
            doRow.setConditioningDate(voFilter.getConditioningDate());
            if (voFilter.getPlumber() != null)
                doRow.setPlumber(voFilter.getPlumber());
            if (voFilter.getObsId() > 0)
                doRow.setObsId(voFilter.getObsId());
            if (voFilter.getAverageSuggested() > 0)
                doRow.setAverageSuggested(voFilter.getAverageSuggested());
            if (voFilter.getFixConsumption() > 0)
                doRow.setFixConsumption(voFilter.getFixConsumption());
            if (voFilter.getComments() != null)
                doRow.setComments(voFilter.getComments());
            if (voFilter.getJobFlag() != Constants.JOBFLAG_2){
                //Constants.JOBID_OBSERVACIONES) { //si el trabajo de micromedicion es observaciones, no retiramos ni instalamos medidores
                if (voFilter.getLectureMeterOut() > 0)
                    doRow.setLectureMeterOut(voFilter.getLectureMeterOut());
                if (voFilter.getBandBorraIns() > 0) {
                    if (voFilter.getLectureMeterIns() > 0)
                        doRow.setLectureMeterIns(voFilter.getLectureMeterIns());
                }
                if (voFilter.getMeterOut() != null) {
                    doRow.setMeterOut(voFilter.getMeterOut());
                    if (voFilter.getMbrOut() >= 0)
                        doRow.setMbrOut(voFilter.getMbrOut());
                }
                if (voFilter.getBandBorraIns() > 0) {
                    if (voFilter.getMeterIns() != null) {
                        doRow.setMeterIns(voFilter.getMeterIns());
                        if (voFilter.getMbrIns() >= 0)
                            doRow.setMbrIns(voFilter.getMbrIns());
                    }
                }
                if (voFilter.getMeterDiameterOut() > 0)
                    doRow.setMeterDiameterOut(voFilter.getMeterDiameterOut());
                if (voFilter.getBandBorraIns() > 0) {
                    if (voFilter.getMeterDiameterIns() > 0)
                        doRow.setMeterDiameterIns(voFilter.getMeterDiameterIns());
                }
                if (voFilter.getInstalationDate() != null)
                    doRow.setInstalationDate(voFilter.getInstalationDate());
            }
            if (voFilter.getStatus() != null)
                doRow.setStatus(voFilter.getStatus());
            if (voFilter.getResult() > 0)
                doRow.setResult(voFilter.getResult());
            if (voFilter.getJobId() > 0)
                doRow.setJobId(voFilter.getJobId());
        }
        if (voFilter.getCtId() > 0 &&
                voFilter.getCmptId() > 0 &&
                voFilter.getCmpt2Id() > 0)  {
            doRow.setCtId(voFilter.getCtId());
            doRow.setCmptId(voFilter.getCmptId());
            doRow.setCmpt2Id(voFilter.getCmpt2Id());
        }
        return doRow;

    }

    /**Funcion encargada de obtener el nombre de un empleado de EMPRESA
     * @param userId es el parametro que sirve como filtro para obtener el empleado
     * @return regresa un String con el nombre del empleado
     * @throws SQLException si algun dato viene incorrecto, manda una exepcion
     */
    public static String getNameUser(String userId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(userId);
        List lTmp = 
            DataAccessObject.select("SELECT LASTNAME1 || ' ' || LASTNAME2 || ' ' || NAME AS EMPLEADO FROM CAT_USERS WHERE USER_ID = ?", 
                                    lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("EMPLEADO"));
        } else
            return null;
    }

    /**Funcion encargada de construir un filtrado para encontrar una NOTM
     * @param form es el objeto de donde obtenemos el filtro
     * @return regresa un DataObjecto con el filtrado requerido
     */
    public static DataObject buildFilterForFindNotm(FormBase form) {
        MicromedicionForm forma = (MicromedicionForm)form;
        MicromedicionVO doRow = new MicromedicionVO();
        String sTmp = null;
        if ((sTmp = forma.getMicId4e()) != null && sTmp.length() != 0)
            doRow.setMicId(Long.parseLong(sTmp));
        return doRow;
    }

    public static List buildRowForUpdateStatusMasivas(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            MicromedicionDO doFilter = new MicromedicionDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }


    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    private static final String INSERT_KEY_VALUES = 
        "INSERT INTO REPORT_KEY_VALUES (KEY_VALUE, DTR_ID) VALUES (?, ?)";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    public static String printOTM(List ins_id, UserSession user, 
                                  Connection con) throws SQLException {

        long seq;
        String sTmp = "";
        sTmp = "USER_ID=" + user.getUserId();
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
            for (Iterator i = ins_id.iterator(); i.hasNext() && band; ) {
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

            con.commit();
        } catch (SQLException e) {
            throw e;
        }

        return Long.toString(seq);
    }


    private static final String GET_REPORTS_PATH = 
        "SELECT  VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'REPORTS_PATH' ";

    public static String getReportsPath(Connection con) throws SQLException {
        return ((String)(((HashMap)DataAccessObject.select(GET_REPORTS_PATH, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VALUE"))).toString();
    }

    private static final String GET_HISTORIAL_MEDIDOR = 
        "SELECT MET_ID FROM HIS_METERS WHERE ACC_ID=? ";

    /**Funcion encargada de obtener una lista para verificar si una cuenta ha tenido un medidor en su historia
     * @param accId es la variable que sirve como filtro para obtener dicha lista
     * @return regresa una lista con el conjunto de elementos deseados
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getHistorialMedidor(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_HISTORIAL_MEDIDOR, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(MicromedicionVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }

    /*	private static final String GET_REGISTRO_CARGO_MEDIDOR =
	"SELECT CON_ID,MOV_APPLY_PERIOD FROM MOVEMENTS WHERE ACC_ID = ? ";
	
	
	public static List getCargoMedidor(long accId) throws SQLException{
					 List lRet = new ArrayList();
					 List lParams = new ArrayList();
					 lParams.add(new Long(accId));
					 List lTmp = DataAccessObject.select
					 (GET_REGISTRO_CARGO_MEDIDOR,lParams,null);
						 if (lTmp.size() != 0) {
						
								 for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
									 lRet.add(MicromedicionVO.buildFromDO((HashMap)i.next()));
								 }
						
							 return lRet;
							 }
							 else return null;
			 }*/

    private static final String GET_MBR_ID = 
        "SELECT MBR_ID FROM CAT_METER_BRANDS WHERE MBR_DESCRIPTION = ? ";


    /**Funcion encargada de obtener el id de la marca del medidor dada su descripcion
     * @param mbrDescription es el dato que sirve como filtro para obtener el resultado deseado
     * @return regresa el id de la marca del medidor
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static long getMbrId(String mbrDescription) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(mbrDescription));
        List lTmp = 
            DataAccessObject.select(GET_MBR_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("MBR_ID")).longValue();
        } else
            return 0;
    }


    private static final String GET_MET_ID_ASIGNADA = 
        "SELECT ACC_ID FROM ACCOUNTS WHERE MET_ID = ? AND MBR_ID = ? AND ACC_STATUS = ? ";

    /**Funcion encargada de verificar si el medidor que se va a instalar ya esta asignado a otra cuenta
     * @param metId necesario para realizar el filtrado
     * @param mbrId necesario para realizar el filtrado {son llave compuesta}
     * @return regresa la cuenta que tiene ese medidor, si no un 0
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static long getValidaMedidor(String metId, 
                                        long mbrId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(metId));
        lParams.add(new Long(mbrId));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(GET_MET_ID_ASIGNADA, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("ACC_ID")).longValue();
        } else
            return 0;
    }

    private static final String GET_MTYP_ID_ACCOUNT = 
        "SELECT MTYP_ID FROM CAT_METER_TYPES WHERE MTYP_DESCRIPTION = ? ";

    /**Funcion encargada de obtener el id del tipo de medidor
     * @param mtypDescription es la descripcion del medidor que sirve como filtro
     * @returnm regresa el id del tipo de medidor
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static long getMtypId(String mtypDescription) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(mtypDescription));
        List lTmp = 
            DataAccessObject.select(GET_MTYP_ID_ACCOUNT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("MTYP_ID")).longValue();
        } else
            return 0;
    }

    private static final String GET_CON_ID_ = 
        "SELECT CON_ID FROM CAT_METER_PRICE WHERE DMT_ID = ? AND MTYP_ID = ? ";

    /** Funcion encargada de obtener el con_id  de un medidor
     * @param dmtId es el id del diametro del medidor
     * @param mtypId es el id del tipo de medidor (ambas sirven de filtrado)
     * @return regresa el id del concepto del medidor
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static long getConId(long dmtId, long mtypId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(dmtId));
        lParams.add(new Long(mtypId));
        List lTmp = 
            DataAccessObject.select(GET_CON_ID_, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CON_ID")).longValue();
        } else
            return 0;
    }

    /**Funcion encargada de hacer un cargo a la cuenta por concepto de Medidor en movements dada cierta regla de negocio
     * @param doRow Es el objeto de donde se toman los datos necesarios
     * @param doTmp2 Es el objeto de donde se toman los datos necesarios
     * @param user objeto que indica que usuario realizo dicho movimiento
     */
    public static int InsertMov(ServiciosVO doRow, MicromedicionDO doTmp2, 
                                UserSession user, 
                                Connection con) throws SQLException {
        try {
            Date dTmp = new Timestamp(System.currentTimeMillis());
            long movIdAsoc = 0;
            MovementsDO movRow = new MovementsDO();
            doRow.setCantidad(1);
            movRow.setMovId(MovementsDAO.getMovementID());
            movRow.setAccId(doTmp2.getAccId());
            movRow.setConId(doRow.getConId());
            movRow.setMovDate(dTmp);
            String primerPeriodo = 
                MovementsDAO.getPrimerPeriodoOtrosCargos(doTmp2.getAccId());
            movRow.setMovApplyPeriod(primerPeriodo);
            movRow.setMovQuantity(doRow.getCantidad());
            movIdAsoc = movRow.getMovId();
            movRow.setMovPrice((doRow.getPrice()));
            movRow.setMovSubtotal(movRow.getMovPrice() * doRow.getCantidad());
            movRow.setMovAmountPaid(0);
            movRow.setMovAmountDiscount(0);
            movRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
            double amountTax1 = (movRow.getMovSubtotal());
            double divisoramountTax1 = doRow.getPercentTax1();
            divisoramountTax1 = divisoramountTax1 / 100;
            amountTax1 = amountTax1 * divisoramountTax1;

            double amountTax2 = (movRow.getMovSubtotal());
            double divisoramountTax2 = doRow.getPercentTax2();
            divisoramountTax2 = divisoramountTax2 / 100;
            amountTax2 = amountTax2 * divisoramountTax2;

            double amountTax3 = (movRow.getMovSubtotal());
            double divisoramountTax3 = doRow.getPercentTax3();
            divisoramountTax3 = divisoramountTax3 / 100;
            amountTax3 = amountTax3 * divisoramountTax3;

            movRow.setMovAmountTax1(amountTax1);
            movRow.setMovAmountTax2(amountTax2);
            movRow.setMovAmountTax3(amountTax3);
            movRow.setMovPercentTax1(doRow.getPercentTax1());
            movRow.setMovPercentTax2(doRow.getPercentTax2());
            movRow.setMovPercentTax3(doRow.getPercentTax3());
            movRow.setMovTotal((movRow.getMovSubtotal()) + 
                               (amountTax1 + amountTax2 + amountTax3));
            Date userNow = new Timestamp(System.currentTimeMillis());
            movRow.setLastUpdateDateTime(userNow);
            movRow.setCreatedDateTime(userNow);
            movRow.setCreatedUser(user.getUserId());
            movRow.setLastUpdateUser(user.getUserId());
            MovementsDAO.insert(movRow, con);
            return 1;
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
            //return 0;
        }
    }

    private static final String GET_DMT_ID = 
        "SELECT DMT_ID FROM CAT_METERS WHERE MET_ID = ? AND MBR_ID = ?";

    /** Funcion encargada de obtener el dmt_id  de un medidor
     * @param metId es el id del diametro del medidor
     * @param mbrId es el id del tipo de medidor (ambas sirven de filtrado)
     * @return regresa el id del concepto del medidor
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static long getDmtId(String metId, long mbrId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(metId));
        lParams.add(new Long(mbrId));
        List lTmp = 
            DataAccessObject.select(GET_DMT_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("DMT_ID")).longValue();
        } else
            return 0;
    }

    private static final String GET_JOB_FLAG = 
        "SELECT JOB_FLAG FROM CAT_JOBS_MICRO WHERE JOB_ID = ?";

    public static long getJobFlag(long jobId) throws SQLException {
        try {
            List lParams = new ArrayList();
            lParams.add(new Long(jobId));
            List lTmp = 
                DataAccessObject.select(GET_JOB_FLAG, lParams, null, new ConnectorVO());
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                return ((Double)(hmRow).get("JOB_FLAG")).longValue();
            } else
                return 0;
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
    }

    private static final String GET_FECHA_ANTERIOR = 
        "select to_char(to_date(TRUNC(DECODE(to_char(sysdate,'D'),1,SYSDATE-3,SYSDATE-1))),'DD/MM/YYYY')FECHA_ANTERIOR from dual ";

    public static String getFechaAnterior() throws SQLException {
        try {
            List lParams = new ArrayList();
            List lTmp = 
                DataAccessObject.select(GET_FECHA_ANTERIOR, lParams, null, 
                                        new ConnectorVO());
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                return (String)(hmRow).get("FECHA_ANTERIOR");
            } else
                return null;
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }

    }

    private static final String GET_COMPLAINT2_TYPE = 
    "SELECT CMPT2_ID, CMPT2_DESCRIPTION\n" + 
    "FROM CAT_COMPLAINT_TYPE_2\n" + 
    "WHERE CT_ID = ? \n" + 
    "    AND CMPT_ID = ?";
    
    public static List getComplaints2Type() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long( Constants.CALL_TYPE_TECNICO) );
        lParams.add(new Long( Constants.COMPLAINT_TYPE_CONVERSION_EQUIPOS) );
        return DataAccessObject.select(GET_COMPLAINT2_TYPE, lParams, null, new ConnectorVO());
    }
    
    private static final String GET_COMPLAINT2_TYPE_ID = 
    "SELECT CMPT2_ID, CMPT2_DESCRIPTION\n" + 
    "FROM CAT_COMPLAINT_TYPE_2\n" + 
    "WHERE CT_ID = ? \n" + 
    "    AND CMPT_ID = ? \n" +
    "    AND CMPT2_ID = ?";
    
    public static List getComplaints2Type(long ctId, long cmptId, long cmpt2Id) throws SQLException {
        List lParams = new ArrayList();
        
        lParams.add(new Long(ctId));        
        lParams.add(new Long(cmptId));        
        lParams.add(new Long(cmpt2Id));
        
        return DataAccessObject.select(GET_COMPLAINT2_TYPE_ID, lParams, null, new ConnectorVO());
    }
        

    private static String QUERY_JOB_ID_SQL = 
        "SELECT (JOB_ID || '_' || JOB_FLAG) KEY, JOB_DESCRIPTION VALUE  FROM CAT_JOBS_MICRO " + 
        "WHERE JOB_STATUS = '" + Constants.ACTIV + 
        "' ORDER BY JOB_DESCRIPTION ";

    public static List getJobId() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_JOB_ID_SQL, null, null, null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = (((String)hmTmp.get("KEY")));
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            //lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static final String QUERY_GET_NO_OTMS = 
    "SELECT COUNT(*) NO_OTMS\n" + 
    "FROM MICRO_MED MM\n" + 
    "WHERE MM.MIC_ID = (\n" + 
    "    SELECT MIN(MM2.MIC_ID)\n" + 
    "    FROM MICRO_MED MM2\n" + 
    "    WHERE\n" + 
    "        MM2.ACC_ID = ? AND\n" + 
    "        MM2.MIC_STATUS = ? AND\n" + 
    "        MM2.JOB_ID = ?\n" + 
    ")";
    
    public static List getNoOtms(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(Constants.TERMINADA);
        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        return DataAccessObject.select(QUERY_GET_NO_OTMS, lParams, null, new ConnectorVO());
    }
    
    public static List buildRowForUpdateStatusCancelada(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            MicromedicionDO doFilter = new MicromedicionDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }

            lRet.add(doFilter);
        }
        return lRet;
    }
}
