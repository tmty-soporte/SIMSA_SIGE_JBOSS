package com.tecmty.exchange;

import com.tecmty.Constants;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisPartialityDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.dao.HisPartialityDAO;
import com.tecmty.db.dao.MovementsDAO;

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


public class UndoPartialities {
    private static Log log = LogFactory.getLog(UndoPartialities.class);


    private static String QUERY_GET_HPAR_ID = 
        "SELECT HPAR_ID, CREATED_DATETIME, CREATED_USER, LAST_UPDATE_USER, LAST_UPDATE_DATETIME FROM " + 
        "HIS_PARTIALITY WHERE HPAR_STATUS = ? AND CREATED_DATETIME >=?";

    private static List getHparId(Date fechainicio) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(fechainicio);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_GET_HPAR_ID, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(HisPartialityDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    public static void undoPartialities() {
        try {
            //-------------------------------------------------------------------------------------
            //--------------------OBTENEMOS PARCIALIDADES HECHAS EL DIA DE HOY---------------------
            //-------------------------------------------------------------------------------------
            Date dNow = 
                new Timestamp(System.currentTimeMillis()); //Obtenemos Fecha de hoy
            StringBuffer fechaInicio = 
                new StringBuffer(Constants.DATE_FORMAT.format(dNow));
            fechaInicio.append(" 00:00:00"); //Quitamos hora actual y ponemos 0 horas
            //  StringBuffer fechaFinal = 
            //      new StringBuffer(Constants.DATE_FORMAT.format(dNow));
            //  fechaFinal.append(" 23:59:59"); //Quitamos hora actual y ponemos 23:59:59
            List hparIdList = 
                getHparId(Constants.TIME_FORMAT.parse(fechaInicio.toString())); //Obtenemos lista de parcialidades creadas hoy
            //-------------------------------------------------------------------------------------
            //----------------GENERAMOS LISTA DE PARCIALIDADES Y MOVIMIENTOS A CANCELAR------------
            //-------------------------------------------------------------------------------------
            List lhparCancelar = new ArrayList();
            List lmovCancelar = new ArrayList();
            for (Iterator i = hparIdList.iterator(); i.hasNext(); 
            ) { //vamos a iterar por cada parcialidad creada
                HisPartialityDO hisDO = (HisPartialityDO)i.next();
                MovementsDO movFilter = 
                    new MovementsDO(); // Creo DO movimientos
                movFilter.setHparId(hisDO.getHparId()); //Le paso el Hpar_id para filtro
                List movList = 
                    MovementsDAO.select(movFilter, (MovementsDO)null, 
                                        null); //Traigo movimientos cancelados y creados por Hpar_id
                long noCancelar = 0;
                for (Iterator j = movList.iterator(); j.hasNext(); ) {
                    MovementsDO movTmp = (MovementsDO)j.next();
                    //Si un movimiento de la parcialidad esta pagado o parcialmente pagado no cancelamos nada
                    if (movTmp.getConId() == Constants.CON_ID_PARCIALIDAD && 
                        (movTmp.getMovsId() == Constants.STATUS_PAGADO || 
                         movTmp.getMovsId() == 
                         Constants.STATUS_PAGADO_PARCIALMENTE)) {
                        noCancelar = 1;
                    }
                } // cierro iterador de movimientos por parcialidad
                if (noCancelar == 
                    0) { //No se pago nada hay que cancelar esta parcialidad
                    lhparCancelar.add(hisDO);
                    for (Iterator j = movList.iterator(); j.hasNext(); ) {
                        lmovCancelar.add((MovementsDO)j.next());
                    }
                }
            }
            //-------------------------------------------------------------------------------------
            //---------------------ABRIMOS CONECCION PARA INICIAR TRANSACCION ---------------------
            //-------------------------------------------------------------------------------------
            Connection con;
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            try {
                //-------------------------------------------------------------------------------------
                //-----------------------MODIFICAMOS LA TABLA DE HIS_PARTIALITY------------------------
                //-------------------------------------------------------------------------------------
                long countUpdateHPar = 0;
                for (Iterator i = lhparCancelar.iterator(); i.hasNext(); ) {
                    HisPartialityDO hisDoTemp = (HisPartialityDO)i.next();
                    HisPartialityDO updateVal = new HisPartialityDO();
                    updateVal.setHparStatus(Constants.CANCELADO_POR_SISTEMA);
                    updateVal.setLastUpdateDatetime(dNow);
                    updateVal.setLastUpdateUser(Constants.USER_SYSTEM);
                    HisPartialityDO updateFilter = new HisPartialityDO();
                    updateFilter.setHparId(hisDoTemp.getHparId());
                    updateFilter.setLastUpdateDatetime(hisDoTemp.getLastUpdateDatetime());
                    updateFilter.setLastUpdateUser(hisDoTemp.getLastUpdateUser());
                    countUpdateHPar = 
                            countUpdateHPar + HisPartialityDAO.update(updateVal, 
                                                                      updateFilter, 
                                                                      con);
                }
                if (countUpdateHPar == 
                    lhparCancelar.size()) { //Checamos consistencia de datos
                    //--------------------------------------------------------------------------
                    //-----------------------MODIFICAMOS LOS MOVIMIENTOS------------------------
                    //--------------------------------------------------------------------------
                    long countUpdateMovs = 0;
                    for (Iterator i = lmovCancelar.iterator(); i.hasNext(); ) {
                        MovementsDO movDoTemp = (MovementsDO)i.next();
                        MovementsDO movDoFilter = new MovementsDO();
                        movDoFilter.setMovId(movDoTemp.getMovId());
                        movDoFilter.setLastUpdateDateTime(movDoTemp.getLastUpdateDateTime());
                        movDoFilter.setLastUpdateUser(movDoTemp.getLastUpdateUser());
                        MovementsDO newMovDO = new MovementsDO();
                        newMovDO.setLastUpdateDateTime(dNow);
                        newMovDO.setLastUpdateUser(Constants.USER_SYSTEM);
                        if (movDoTemp.getConId() == 
                            Constants.CON_ID_PARCIALIDAD) { //es parcialidad
                            newMovDO.setMovsId(Constants.STATUS_MONTO_CANCELADO_POR_SISTEMA);
                        } else { //No es parcialidad
                            if (movDoTemp.getMovAmountPaid() > 0)
                                newMovDO.setMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
                            else
                                newMovDO.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
                        }
                        countUpdateMovs = 
                                countUpdateMovs + MovementsDAO.update(newMovDO, 
                                                                      movDoFilter, 
                                                                      con);
                    }
                    if (countUpdateMovs == lmovCancelar.size()) {
                        con.commit();
                        log.debug("Movimientos modificados =" + 
                                  countUpdateMovs);
                        log.debug("Parcialidades modificadas =" + 
                                  countUpdateHPar);
                    } else {
                        log.error("OJO: No se pudieron modificar todos los movimientos");
                        con.rollback();
                    }
                } else {
                    log.error("OJO: No se pudieron modificar todos los registros de His_Partiality");
                    con.rollback();
                }
            } catch (Exception e) {
                log.error(e.getMessage());
                con.rollback();
            } finally {
                if (con != null)
                    con.close();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception {
        undoPartialities();
    }
}
