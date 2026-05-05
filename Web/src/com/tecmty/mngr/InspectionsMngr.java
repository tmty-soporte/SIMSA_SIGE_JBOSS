package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.InspectionsVO;
import com.tecmty.db.bean.MetersDO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.InspectionsForm;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class InspectionsMngr {
    private static Log log = LogFactory.getLog(InspectionsMngr.class);

    private static String QUERY_INSPECTORES_SQL = 
        "SELECT U.USER_ID,U.LASTNAME1||' '||U.LASTNAME2||', '||U.NAME AS NAME " + 
        "FROM CAT_USERS U " + 
        "INNER JOIN USER_X_ROLES UR ON (U.USER_ID = UR.USER_ID)" + 
        "INNER JOIN ROLES R ON (R.ROL_ID = UR.ROL_ID) WHERE R.ROL_NAME = 'INSPECTOR' AND U.STATUS = 'A' AND UR.UXR_STATUS = 'ACTIVO'";

    /**
     * @return Regresa ina lista con los nombres de los inspectores activos
     * @throws SQLException
     */
    public static List getInspectoresName() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_INSPECTORES_SQL, null, "NAME", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("USER_ID"), (String)hmTmp.get("NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    /**Query encargado de obtener el id de la marca del medidor de la cuenta
     */
    private static final String ACCOUNTS_MBR_SQL = 
        "SELECT MBR_ID FROM ACCOUNTS A WHERE ACC_ID = ?";

    /**Función encargada de obtener el id de la marca del medidor que tiene actualmente la cuenta
     * @param accId, es el dato que sirve como filtro
     * @return regresa un long con el id de la marca del medidor
     * @throws SQLException, si algún dato viene incorrecto se manda una exepción
     */
    public static long getMbrIdACCOUNTS(String accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(accId);
        List lTmp = 
            DataAccessObject.select(ACCOUNTS_MBR_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("MBR_ID")).longValue();
        } else
            return 0L;
    }

    /**Función encargada de cargate los telefonos del cliente al momento de dar de alta una inspección
     * para su posible modificación
     * @param sourceDO es el objeto que contiene los datos a cargarse
     * @param form es el objeto al que se le asigna la información para mostrarla
     */
    public static void do2form4editALTA(DataObject sourceDO, FormBase form) {
        InspectionsVO doRow = (InspectionsVO)sourceDO;
        InspectionsForm forma = (InspectionsForm)form;
        forma.setTel24e("");
        forma.setTelCel4e("");
        if (doRow != null) {
            forma.setTel24e(doRow.getClnTel2());
            forma.setTelCel4e(doRow.getClnTelCel());
        }
    }

    public static void combo(HttpSession sesion) {
        try {
            for (Iterator iterator = InspectionsDAO.getComboVO().iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                long valor = Long.parseLong((String)hmTmp.get("VALUE"));
                String key = (String)hmTmp.get("NAME");
                List lRet = new ArrayList();
                for (int i = 0; i <= valor; i++) {
                    ComboBean cbTmp = new ComboBean(i + "", i + "");
                    lRet.add(cbTmp);
                }
                if (sesion.getAttribute("llave" + key) == null)
                    sesion.setAttribute("llave" + key, (Object)lRet);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    /**Función encargada de obtener los datos de la inspección
     * @param pk es la primary key de la inspeccion (ins_id)
     * @return regresa un InspectionsVO con la información solicitada
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una exepción
     */
    public static InspectionsVO getInspection(String pk) throws SCAException {
        InspectionsVO doTmp = new InspectionsVO();
        doTmp.buildPk(pk);
        InspectionsVO voRet = null;
        try {
            voRet = InspectionsDAO.getInspectionsRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    /**Función encargada de obtener los datos de la inspección
     * @param doFilter es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un InspectionsDO con la información solicitada
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto, se manda una exepción
     */
    public static InspectionsDO getInspection(InspectionsDO doFilter) throws SCAException {
        InspectionsDO doRet = null;
        try {
            doRet = InspectionsDAO.getInspectionsRow(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    /**Funcion encargada de construir un objeto con los datos que se van a actualizar
     * @param doParam es el objeto que contiene los datos que se van a actualizar
     * @return regresa un InspectionsDO con los datos que se van a actualizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    public static InspectionsDO buildRowForUpdateInspections(DataObject doParam) throws SCAException {
        InspectionsVO doRet = new InspectionsVO();
        InspectionsVO doRow = (InspectionsVO)doParam;
        doRet.setLastUpdateUser(doRow.getLastUpdateUser());
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRet.setCaptureDate(dNow);
        doRet.setLastUpdateDateTime(dNow);
        doRet.setExecutionDate(doRow.getExecutionDate());
        if (doRow.getAccId() > 0)
            doRet.setAccId(doRow.getAccId());
        if (doRow.getAdults() > 0)
            doRet.setAdults(doRow.getAdults());
        if (doRow.getAirConditioner() > 0)
            doRet.setAirConditioner(doRow.getAirConditioner());
        if (doRow.getLectureMeter() > 0)
            doRet.setLectureMeter(doRow.getLectureMeter());
        /*if (doRow.getAnomaly() > 0) {
            doRet.setAnomaly(doRow.getAnomaly());
            if (doRet.getAnomaly() == Constants.VALIDACION_ANM_ID && 
                doRet.getLectureMeter() >= 0) {
                LecturesDO lectRow = new LecturesDO();
                LecturesDO lectFilter = new LecturesDO();
                lectRow.setLectLecture(doRet.getLectureMeter());
                LecturesVO doTmp = 
                    LecturesDAO.getAccountLecturesVO(doRet.getAccId());
                //long consumoMinimo = LecturesMngr.getConsumoMinimo();
                //doTmp.setPromedioSimulado(LecturesMngr.calculaPromedioSimulado(doTmp, consumoMinimo));
                doTmp.setLectLecture(doRet.getLectureMeter());
                double dTmp[] = LecturesMngr.calculos(doTmp);
                lectRow.setLectConsumption(dTmp[0]);
                lectRow.setCorrectVolume(dTmp[1]);
                lectRow.setTotalEnergy(dTmp[2]);
                lectRow.setLastUpdateDateTime(dNow);
                lectRow.setLastUpdateUser(doRow.getLastUpdateUser());
                if (doRet.getLectureMeter() > 0)
                    lectRow.setAnmId(Constants.NORMAL_ANM_ID);
                else
                    lectRow.setAnmId(Constants.CERRADO_ANM_ID);
                lectRow.setLectStatus(Constants.ACEPTADA_CON_INSPECCION);
                lectFilter.setAccId(doRet.getAccId());
                lectFilter.setComercialCal(doRow.getComercialCal());
                try {
                    LecturesDAO.update(lectRow, lectFilter, null);
                } catch (SQLException e) {
                    log.error(e.getMessage());
                    throw new SCAException(e);
                }
            }
        }*/
        doRet.setAnomalyMeter(doRow.getAnomalyMeter());
        if (doRow.getStatus() != null)
            doRet.setStatus(doRow.getStatus());
        if (doRow.getAverageSuggested() > 0)
            doRet.setAverageSuggested(doRow.getAverageSuggested());
        if (doRow.getChildren() > 0)
            doRet.setChildren(doRow.getChildren());
        if (doRow.getCistern() > 0)
            doRet.setCistern(doRow.getCistern());
        if (doRow.getComments() != null)
            doRet.setComments(doRow.getComments());
        if (doRow.getFolId() > 0)
            doRet.setFolId(doRow.getFolId());
        if (doRow.getGarden() > 0)
            doRet.setGarden(doRow.getGarden());
        if (doRow.getHidro() > 0)
            doRet.setHidro(doRow.getHidro());
        if (doRow.getInsId() > 0)
            doRet.setInsId(doRow.getInsId());
        if (doRow.getInspector() != null)
            doRet.setInspector(doRow.getInspector());
        doRet.setInternalLeak(doRow.getInternalLeak());
        if (doRow.getRealAttendant() != null)
            doRet.setrealAttendant(doRow.getRealAttendant());
        if (doRow.getIrrigationType() >= 0)
            doRet.setIrrigationType(doRow.getIrrigationType());
        if (doRow.getMeter() != null)
            doRet.setMeter(doRow.getMeter());
        if (doRow.getMeterValidate() != null)
            doRet.setMeterValidate(doRow.getMeterValidate());
        if (doRow.getObsId() > 0)
            doRet.setObsId(doRow.getObsId());
        if (doRow.getPipeDiameter() > 0)
            doRet.setPipeDiameter(doRow.getPipeDiameter());
        if (doRow.getPool() > 0)
            doRet.setPool(doRow.getPool());
        if (doRow.getPump() > 0)
            doRet.setPump(doRow.getPump());
        if (doRow.getResult() > 0)
            doRet.setResult(doRow.getResult());
        if (doRow.getTank() > 0)
            doRet.setTank(doRow.getTank());
        if (doRow.getWashingMachine() > 0)
            doRet.setWashingMachine(doRow.getWashingMachine());
        if (doRow.getWc() > 0)
            doRet.setWc(doRow.getWc());
        if (doRow.getIndId() >= 0)
            doRet.setIndId(doRow.getIndId());
        if (doRow.getTrfId() > 0)
            doRet.setTrfId(doRow.getTrfId());
        if (doRow.getModId() > 0)
            doRet.setModId(doRow.getModId());
        if (doRow.getInsMetMbr() >= 0)
            doRet.setInsMetMbr(doRow.getInsMetMbr());

        return doRet;
    }

    /**
     * @param voFilter Contiene los datos que se requieren para identificar el número de cliente del que se quieren actualizar sus datos
     * @return Regresa un ClientsDO que contiene el no. de cliente que nos servira posteriormente como filtro para hacer la actualización 
     * @throws com.tecmty.SCAException
     */
    public static ClientsDO buildFilterForUpdateClients(InspectionsVO voFilter) throws SCAException {
        InspectionsVO doTmp = voFilter;
        ClientsDO doRow = new ClientsDO();
        long lTmp;
        try {
            if (doTmp.getAccId() == 0L && doTmp.getFolId() == 0L) {
                lTmp = AccountsDAO.getClientIdAccountsNOTI(doTmp.getInsId());
                if (lTmp > 0)
                    doRow.setClnId(lTmp);
                lTmp = FoliosDAO.getClientIdFoliosNOTI(doTmp.getInsId());
                if (lTmp > 0)
                    doRow.setClnId(lTmp);
            } else {
                if (doTmp.getAccId() > 0)
                    doRow.setClnId(AccountsDAO.getClientIdAccounts(doTmp.getAccId()));

                if (doTmp.getFolId() > 0)
                    doRow.setClnId(FoliosDAO.getClientIdFolios(doTmp.getFolId()));

            }


        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRow;
    }

    /**Función encargada de contruir un objeto que servirá como filtro para realizar la actualización
     * @param voFilter es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un AccountsDO con el filtrado que se va a realizar
     * @throws com.tecmty.SCAException si algún dato viene incorrecto, se manda una excepción
     */
    public static AccountsDO buildFilterForUpdateAccounts(InspectionsVO voFilter) throws SCAException {
        InspectionsVO doTmp = voFilter;
        AccountsDO doRow = new AccountsDO();

        if (doTmp.getAccId() > 0)
            doRow.setAccId(doTmp.getAccId());
        return doRow;
    }

    /*	public static MetersDO buildFilterForUpdateCatMeters(InspectionsVO voFilter) throws SCAException {
		MetersDO doRow = new MetersDO();

		try {
			if (InspectionsDAO.getInspectionsRow(voFilter).getAccId() > 0)
				doRow =
		  AccountsDAO.getMetIdMetersACCID(InspectionsDAO.getInspectionsRow(voFilter).getAccId());
		} catch (SQLException e) {
			log.error("Error al obtener el doRow de Medidores de buildFilterForUpdateAccounts del módulo de Inspecciones",
					  e);
		}
		return doRow;
	}*/

    public static MetersDO buildRowForUpdateCatMeters(InspectionsVO voFilter) throws SCAException {
        InspectionsVO doTmp = voFilter;
        MetersDO doRow = new MetersDO();
        long lTemp = 0;
        double dTmp = 0, dTemp = 0;
        try {
            if (doTmp.getPipeDiameter() > 0) {
                lTemp = doTmp.getPipeDiameter();
                dTemp = getDmtValueDiametersDMTID(lTemp);
                dTmp = 
AccountsDAO.getDmtValueACCID(InspectionsDAO.getInspectionsRow(voFilter).getAccId()).getDmtValue();

            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lTemp > 0 && dTemp > dTmp) {
            doRow.setDmtId(doTmp.getPipeDiameter());
            return doRow;
        } else
            return null;

    }


    /**
     * @param voFilter Contiene los datos que se quieren actualizar en la tabla de Clientes
     * @return Regresa un ClientsDO que contiene el valor de los datos que se actulizaran 
     * @throws com.tecmty.SCAException
     */
    public static ClientsDO buildRowForUpdateClients(InspectionsVO voFilter) throws SCAException {
        InspectionsVO doTmp = voFilter;
        ClientsDO doRow = new ClientsDO();
        String sTmp = null;
        if (doTmp.getClnTel2() != null || doTmp.getClnTelCel() != null) {
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setLastUpdateDateTime(dNow);
            doRow.setLastUpdateUser(doTmp.getLastUpdateUser());
            if ((sTmp = doTmp.getClnTel2()) != null && sTmp.length() != 0)
                doRow.setClnTel2(sTmp);
            if ((sTmp = doTmp.getClnTelCel()) != null && sTmp.length() != 0)
                doRow.setClnTelcel(sTmp);
            return doRow;
        } else
            return null;
    }

    /**Función encargada de construir un registro para actualizar en la tabla de accounts
     * (esto aplica cuando directamente en inspecciones se cambian las tarifas y servicios de una cuenta)
     * @param voFilter es el objeto que contiene los datos que se van a actualizar
     * @return regresa un AccountsDO con el registro formado para su posterior actualización
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto, se manda una exepción
     */
    public static AccountsDO buildRowForUpdateAccounts(String bandTarifa, 
                                                       String bandTarifa2, 
                                                       InspectionsVO voFilter) throws SCAException {
        InspectionsVO voTmp = voFilter;
        AccountsDO doRow = new AccountsDO();
        long lTemp = 0;
        double dTmp = 0, dTemp = 0;
        boolean band = false;

        if (voTmp.getAccId() > 0) {
            if (voTmp.getAverageSuggested() > 0) {
                doRow.setConsumoSugerido(voTmp.getAverageSuggested());
                band = true;
            }
            if (voTmp.getIndId() >= 0 && voTmp.getTrfId() > 0 && 
                "true".equals(bandTarifa) && "false".equals(bandTarifa2)) {
                doRow.setIndId(voTmp.getIndId());
                doRow.setRteId(voTmp.getTrfId());
                band = true;
            }

            try {
                if (voTmp.getPipeDiameter() > 0) {
                    lTemp = voTmp.getPipeDiameter();
                    dTemp = getDmtValueDiametersDMTID(lTemp);
                    dTmp = 
AccountsDAO.getDmtValueACCID(InspectionsDAO.getInspectionsRow(voFilter).getAccId()).getDmtValue();

                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }

            if (lTemp > 0 && dTemp > dTmp) {
                doRow.setAccDiameter(voTmp.getPipeDiameter());
                band = true;
            }
            if (band)
                return doRow;
        }

        return null;


        /*			long sTmpA = 0;
				long sTmpC = 0;
				long lTmp=0;
	   try {
		   sTmpA = AccountsDAO.getRteDescriptionAccounts(voFilter.getInsId());
		   sTmpC = voTmp.getTrfId();
	   }
	   catch (SQLException e) {
		   throw new SCAException(e);
	   }
	if(sTmpA != 0 && sTmpC != 0){
		
                if(sTmpA == Constants.RTE_ID_DOMESTICO && sTmpC == Constants.RTE_ID_COMERCIAL){
				if ((lTmp = voTmp.getTrfId())>0)
				doRow.setRteId(lTmp);
				if ((lTmp = voTmp.getIndId())>0)
				doRow.setIndId(lTmp);
			
				return doRow;
		 }else  return null;

        }else  return null;*/


    }

    /**
     * @param voFilter voFilter Contiene los datos que se quieren actualizar en la tabla de Inspecciones
     * @return Regresa un InspectionsDO que contiene el valor de los datos que se quieren insertar
     * @throws com.tecmty.SCAException
     */
    public static InspectionsDO getInspectionsRows(InspectionsVO voFilter) throws SCAException {

        InspectionsVO doTmp = voFilter;
        if (doTmp != null) {
            InspectionsDO doRow = new InspectionsDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setInsId(doTmp.getInsId());
            doRow.setInsertDate(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setCreatedDatetime(dNow);
            doRow.setStatus(Constants.POR_INSPECCIONAR);
            doRow.setCreatedUser(doTmp.getCreatedUser());
            doRow.setLastUpdateUser(doTmp.getLastUpdateUser());
            doRow.setOriginDep(doTmp.getOriginDep());
            if (doTmp.getAccId() > 0)
                doRow.setAccId(doTmp.getAccId());
            if (doTmp.getFolId() > 0)
                doRow.setFolId(doTmp.getFolId());
            if (doTmp.getAttendant() != null)
                doRow.setAttendant(doTmp.getAttendant());
            if (doTmp.getApplicant() != null)
                doRow.setApplicant(doTmp.getApplicant());
            doRow.setAnomaly(doTmp.getAnomaly());
            doRow.setModId(doTmp.getModId());
            //aqui van los nuevos datos para las inspecciones atravez del tiempo

            if (doTmp.getHisLotId() > 0)
                doRow.setHisLotId(doTmp.getHisLotId());
            if (doTmp.getHisClnId() > 0)
                doRow.setHisClnId(doTmp.getHisClnId());
            if (doTmp.getHisRteId() > 0)
                doRow.setHisRteId(doTmp.getHisRteId());
            if (doTmp.getHisIndId() >= 0)
                doRow.setHisIndId(doTmp.getHisIndId());
            if (doTmp.getHisMetId() != null && 
                doTmp.getHisMetId().length() > 1)
                doRow.setHisMetId(doTmp.getHisMetId());
            if (doTmp.getHisMbrId() >= 0)
                doRow.setHisMbrId(doTmp.getHisMbrId());
            if (doTmp.getHisTacId() >= 0)
                doRow.setHisTacId(doTmp.getHisTacId());
            if (doTmp.getHisAccDiameter() >= 0)
                doRow.setHisAccDiameter(doTmp.getHisAccDiameter());
            if (doTmp.getHisDueMonths() >= 0)
                doRow.setHisDueMonths(doTmp.getHisDueMonths());
            if (doTmp.getHisInvoiceMonth() != null)
                doRow.setHisInvoiceMonth(doTmp.getHisInvoiceMonth());
            if (doTmp.getHisMetInstalationDate() != null)
                doRow.setHisMetInstalationDate(doTmp.getHisMetInstalationDate());
            if (doTmp.getHisAverageConsumtion() >= 0)
                doRow.setHisAverageConsumtion(doTmp.getHisAverageConsumtion());
            //

            return doRow;
        } else
            return null;
    }

    public static DataObject buildFilterForFindNoti(FormBase form) {
        InspectionsForm forma = (InspectionsForm)form;
        InspectionsVO doRow = new InspectionsVO();
        String sTmp = null;
        if ((sTmp = forma.getInsId4e()) != null && sTmp.length() != 0)
            doRow.setInsId(Long.parseLong(sTmp));
        return doRow;
    }

    /**
     * @param form Contiene el número de cuenta que se introdujo desde la pantalla
     * @return Regresa un InspectionsVO que contiene el no. de cuenta que nos servira posteriormente como filtro para hacer la búsqueda
     */
    public static DataObject buildFilterForFindCuenta(FormBase form) {
        InspectionsForm forma = (InspectionsForm)form;
        InspectionsVO doRow = new InspectionsVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));

        return doRow;
    }

    /**
     * @param form Contiene el número de folio que se introdujo desde la pantalla
     * @return Regresa un InspectionsVO que contiene el no. de folio que nos servira posteriormente como filtro para hacer la búsqueda
     */
    public static DataObject buildFilterForFindFolio(FormBase form) {
        InspectionsForm forma = (InspectionsForm)form;
        InspectionsVO doRow = new InspectionsVO();
        String sTmp = null;
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        return doRow;
    }
    private static final String MODULES_ID_VO_SQL = 
        "SELECT MOD_ID FROM MODULES WHERE MOD_NAME = ?";

    /**
     * @return Regresa un CatResultsDO que contiene el Id de un Módulo que nos servira posteriormente como filtro para hacer la búsqueda
     */
    public static long buildFilterForFindModulo() {
        long valor = 0;
        List lParams = new ArrayList();
        lParams.add(Constants.INSPECCIONES);
        try {

            List lTmp = 
                DataAccessObject.select(MODULES_ID_VO_SQL, lParams, null, 
                                        new ConnectorVO());
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                valor = ((Double)(hmRow).get("MOD_ID")).longValue();
            }
        } catch (SQLException e) {
            log.error("Error al obtener el ID del módulo de Inspecciones", e);
        }
        return valor;
    }
    private static String INSPECTIONS_STATUS_QUERY = 
        "SELECT ACC_ID ,INS_STATUS FROM INSPECTIONS WHERE " + 
        "(INS_STATUS = ? OR INS_STATUS = ? ) AND ACC_ID = ? ";

    /**
     * 
     * Verifica si existe alguna OTI con estado Por Inspeccionar
     * 
     * @param accId No. de cuenta 
     * @return Regresa un boleano que nos indica si la cuenta tiene o no alguna OTI con estado Por Inspeccionar 
     */
    public static boolean inspectionStatusValidate(long accId) {
        List lParams = new ArrayList();
        lParams.add(Constants.EN_INSPECCION);
        lParams.add(Constants.POR_INSPECCIONAR);
        lParams.add(new Long(accId));
        boolean band = false;
        try {
            List lTmp = 
                DataAccessObject.select(INSPECTIONS_STATUS_QUERY, lParams, 
                                        null, new ConnectorVO());

            if (lTmp.size() != 0) {
                band = true;
            } else
                band = false;
        } catch (SQLException e) {
            log.error("Error al validar los estados de la inspeccion", e);
        }
        return band;
    }

    private static String INSPECTIONS_STATUS_QUERY_FOLIO = 
        "SELECT FOL_ID ,INS_STATUS FROM INSPECTIONS WHERE " + 
        "(INS_STATUS = ? OR INS_STATUS = ? ) AND FOL_ID = ? ";

    /**
     * 
     * Verifica si existe alguna OTI con estado Por Inspeccionar
     * 
     * @param folId No. de cuenta 
     * @return Regresa un boleano que nos indica si el folio tiene o no alguna OTI con estado Por Inspeccionar 
     */
    public static boolean inspectionStatusValidateFolio(long folId) {
        List lParams = new ArrayList();
        lParams.add(Constants.EN_INSPECCION);
        lParams.add(Constants.POR_INSPECCIONAR);
        lParams.add(new Long(folId));
        boolean band = false;
        try {
            List lTmp = 
                DataAccessObject.select(INSPECTIONS_STATUS_QUERY_FOLIO, lParams, 
                                        null, new ConnectorVO());

            if (lTmp.size() != 0) {
                band = true;
            } else
                band = false;
        } catch (SQLException e) {
            log.error("Error al validar los estados de la inspeccion", e);
        }
        return band;
    }


    /**Función encargada de obtener el valor numérico del diametro
     * @param lDmtId es el id del diametro
     * @return regresa un double con el valor numérico del diametro
     * @throws SQLException, si algún dato viene incorrecto se manda una exepción
     */
    public static double getDmtValueDiametersDMTID(long lDmtId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lDmtId));
        List lTmp = 
            DataAccessObject.select("SELECT DMT_VALUE FROM CAT_DIAMETER WHERE DMT_ID = ?", 
                                    lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("DMT_VALUE")).doubleValue();
        } else
            return 0L;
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

    /**Función encargada de formar la cadena para la imprecion de las ordenes de inspección
     * @param ins_id es la orden de inspección a imprimir
     * @param user es el usuario
     * @param con es la conexion
     * @return regresa un string con la cadena de la llamada a las impresiones
     * @throws SQLException, si algún dato viene incorrecto se manda una exepción
     */
    public static String printOTI(List ins_id, UserSession user, 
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

    /**Función encargada de establecer la manera por la que se actualizará en la tabla de Request
     * ya sea por folio o cuenta
     * @param voFilter , es el objeto que contiene el dato por el que se va a filtrar
     * @return regresa un RequestDO con la información por la cual se realizará el filtrado
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto se manda una exepción
     */
    public static RequestDO buildFilterForUpdateRequest(InspectionsVO voFilter) throws SCAException {
        InspectionsVO doTmp = voFilter;
        RequestDO doRow = new RequestDO();

        if (doTmp.getFolId() > 0) {
            doRow.setFolId(doTmp.getFolId());
            //doRow.setReqStatus(Constants.EN_INSPECCION);
        }
        if (doTmp.getAccId() > 0)
            doRow.setAccId(doTmp.getAccId());

        return doRow;
    }

    /**Función encargada de de construir un registro para después actualizar la tabla de request
     * @param voFilter es el objeto que contiene el filtrado por el cual se realizará la actualización
     * @return regresa un RequestDO con los datos que se van a actualizar
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto, se manda una exepción
     */
    public static RequestDO buildRowForUpdateRequest(InspectionsVO voFilter) throws SCAException {
        RequestDO doRow = new RequestDO();
        RequestDO doReq = new RequestDO();

        List reqTmp = new ArrayList();
        long folTmp = 0;
        try {
            if (voFilter.getFolId() > 0) {
                doRow.setFolId(voFilter.getFolId());
                reqTmp = RequestDAO.select(doRow, doRow, null);
                if (reqTmp.size() > 0) {
                    folTmp = ((RequestDO)reqTmp.get(0)).getFolId();
                    if (folTmp != 0 && folTmp > 0) {
                        long lReqType = 
                            Long.parseLong(((RequestDO)reqTmp.get(0)).getReqType());
                        if (lReqType == Constants.REQ_TYPE_CNA) {
                            doReq.setReqStatus(Constants.STATUS_CON_RESULTADO);

                        } else if (lReqType == Constants.REQ_TYPE_INSPECTION) {
                            if (voFilter.getResult() == 
                                Constants.INS_RESULT_PREP_CORRECT) {
                                doReq.setReqType(String.valueOf(Constants.REQ_TYPE_CONTRATO));
                                doReq.setReqStatus(Constants.STATUS_POR_ASIGNAR_LOCALIZACION);
                            } else {
                                doReq.setReqType(String.valueOf(Constants.REQ_TYPE_CONTRATO));
                                doReq.setReqStatus(Constants.STATUS_SOLICITUD_IMPROCEDENTE);
                            }
                        }
                        return doReq;
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }


    /**Query mediante el cual se obtienen los servicios asociados a una cuenta
     */
    private static final String GET_ACC_X_CONCEPTS = 
        "SELECT CON_ID FROM ACC_X_CONCEPT WHERE ACC_ID = ? AND ACC_X_CON_STATUS = ? ORDER BY CON_ID ";

    /**Función encargada de obtener los servicios que se le estan cobrando a una cuenta
     * @param accId, es el id de la cuenta
     * @return regresa una lista con el conjunto de datos requeridos
     * @throws SQLException si algún dato viene incorrecto, se manda una excepcion
     */
    public static List getAccxConcepts(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(Constants.ACTIV);
        List lTmp = 
            DataAccessObject.select(GET_ACC_X_CONCEPTS, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(AccxConceptsDO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }


    /**Query mediante el cual se obtiene la prioridad de una tarifa
     */
    private static final String GET_PRIORITY_TEMP = 
        "SELECT RTE_PRIORITY FROM CAT_RATES WHERE RTE_ID = ?";


    /**Función encargada de regresar la prioridad que se ha seleccionado en la aplicacion, 
     * esto con el fin de validar que la tarifa nueva seleccionada sea superior a la que tiene la cuenta
     * @param rteId es el Id de la tarifa
     * @return regresa la prioridad de la tarifa seleccionada
     * @throws SQLException si algun dato viene incorrecto, se manda una excepcion
     */
    public static long getPriorityTemp(long rteId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(rteId));
        List lTmp = 
            DataAccessObject.select(GET_PRIORITY_TEMP, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("RTE_PRIORITY")).longValue();
        } else
            return 0;
    }

    public static List buildRowForUpdateStatusCancelada(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            InspectionsDO doFilter = new InspectionsDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }

            lRet.add(doFilter);
        }
        return lRet;
    }


    private static final String HIS_ACCOUNTS_INSPECTION =
        /*"SELECT A.ACC_ID, A.LOT_ID, A.CLN_ID, A.RTE_ID, A.IND_ID, A.MET_ID, A.MBR_ID, L.RZN_ID, A.TAC_ID, A.ACC_DIAMETER, DM.DUE_MONTHS, CP.CCC_PERIOD, "+
    "(SELECT MAX(HMT_DATE) FROM HIS_METERS  "+
    "        WHERE ACC_ID = A.ACC_ID AND MET_ID = A.MET_ID AND MBR_ID = A.MBR_ID AND MTS_ID = ? "+
    "        GROUP BY ACC_ID,MET_ID,MBR_ID,MTS_ID) FECHA_INSTALACION "+
    "FROM ACCOUNTS A "+
    "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) "+
    "INNER JOIN DUE_MONTHS DM ON (A.ACC_ID = DM.ACC_ID) "+
    "INNER JOIN CURRENT_PERIOD CP ON (L.SUB_ID = CP.SUB_ID AND L.SEC_ID = CP.SEC_ID) "+
    "WHERE A.ACC_ID = ? ";*/

        "SELECT A.ACC_ID, A.LOT_ID, A.CLN_ID, A.RTE_ID, A.IND_ID, A.MET_ID,  DECODE(A.MBR_ID,NULL,-1,A.MBR_ID) AS MBR_ID, L.RZN_ID, A.TAC_ID, A.ACC_DIAMETER, CP.CCC_PERIOD, " + 
        "(SELECT MAX(HMT_DATE) FROM HIS_METERS " + 
        "        WHERE ACC_ID = A.ACC_ID AND MET_ID = A.MET_ID AND MBR_ID = A.MBR_ID AND MTS_ID = ? " + 
        "        GROUP BY ACC_ID,MET_ID,MBR_ID,MTS_ID) FECHA_INSTALACION, " + 
        "(SELECT DUE_MONTHS FROM DUE_MONTHS WHERE ACC_ID = ?) AS DUE_MONTHS, A.ACC_AVERAGE_CONSUMPTION " + 
        "FROM ACCOUNTS A " + "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN DUE_MONTHS DM ON (A.ACC_ID = DM.ACC_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (L.SUB_ID = CP.SUB_ID AND L.SEC_ID = CP.SEC_ID) " + 
        "WHERE A.ACC_ID = ? ";

    public static List getHisAccountInspection(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.MET_STATUS_INSTALADO));
        lParams.add(new Long(accId));
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(HIS_ACCOUNTS_INSPECTION, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(InspectionsVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }

    private static final String GET_LAST_INSPECTION_ACCOUNT = 
        "SELECT ACC_ID,INS_ID,CREATED_DATETIME,INS_STATUS " + 
        "FROM INSPECTIONS " + 
        "WHERE CREATED_DATETIME = (SELECT MAX(CREATED_DATETIME) FROM INSPECTIONS WHERE ACC_ID = ? ) AND ACC_ID = ? ";

    public static List getLastInspectionAccount(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_LAST_INSPECTION_ACCOUNT, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(InspectionsVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }

    private static final String GET_LAST_INSPECTION_FOLIO = 
        "SELECT FOL_ID,INS_ID,CREATED_DATETIME,INS_STATUS " + 
        "FROM INSPECTIONS " + 
        "WHERE CREATED_DATETIME = (SELECT MAX(CREATED_DATETIME) FROM INSPECTIONS WHERE FOL_ID = ? ) AND FOL_ID = ? ";

    public static List getLastInspectionFolio(long folId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(folId));
        lParams.add(new Long(folId));
        List lTmp = 
            DataAccessObject.select(GET_LAST_INSPECTION_FOLIO, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(InspectionsVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }

}
