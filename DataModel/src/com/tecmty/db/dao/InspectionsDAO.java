package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.InspectionsVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class InspectionsDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(InspectionsDAO.class);
    private static final InspectionsDO Inspections = new InspectionsDO();


    public InspectionsDAO() {
    }

    public static List select(InspectionsDO doFilter, InspectionsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Inspections, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(InspectionsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(InspectionsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(InspectionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Inspections, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Inspections, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(InspectionsDO doNewVal, InspectionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    /** Query mediante el cual se obtiene el número consecutivo de la inspección
     */
    private static final String GET_INSID = 
        "SELECT SEQ_INSPECTIONS.NEXTVAL VAL FROM DUAL";

    /**Función encargada de obtener el consecutivo del número de inspección
     * @return
     * @throws SQLException
     */
    public static long getInsId() throws SQLException {
        return ((Double)(((HashMap)select(GET_INSID, null, 
                                          new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }
    private static final String ACCOUNT_INSPECTION_VO_SQL = 
        "SELECT CLN.CLN_NAME,CLN.CLN_LNAME_1,CLN.CLN_LNAME_2,CLN.CLN_TEL_2,CLN.CLN_TEL_CEL,ACC.TAC_ID,CLN.CLN_ID," + 
        "CST.STT_EQUIV, L.LOT_STREET,L.LOT_STREET_NUM,L.LOT_INT_NUM,CRZ.RZN_NAME,L.LOT_ZIP_CODE," + 
        "CLN.CLN_TEL,RTE.RTE_DESCRIPTION,SS.SUB_NAME,S.SEC_NAME,CD.DMT_DESCRIPTION," + 
        "DECODE(LENGTH(SS.SUB_ID),1,'0'||SS.SUB_ID,SS.SUB_ID) || '-' || DECODE(LENGTH(S.SEC_ID),1,'0'||S.SEC_ID,S.SEC_ID) ||'-'|| L.LOT_BLOCK ||'-'|| L.LOT_LOT ||'-'|| L.LOT_FRACTION AS LOCALIZATION " + 
        "FROM ACCOUNTS ACC " + 
        "INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID) " + 
        "LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID)" + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)" + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)" + 
        "LEFT JOIN CAT_RATES RTE ON (RTE.RTE_ID = ACC.RTE_ID)" + 
        "LEFT JOIN SUBSYSTEM SS ON (SS.SUB_ID = L.SUB_ID)" + 
        "LEFT JOIN SECTORS S ON (S.SEC_ID = L.SEC_ID)" + 
        "INNER JOIN CAT_DIAMETER CD ON (CD.DMT_ID=ACC.ACC_DIAMETER)";

    public static InspectionsVO getInspectionsCuentaVO(InspectionsVO voFilter) throws SQLException {

        InspectionsVO voRet = null;
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        List lTmp = 
            select(ACCOUNT_INSPECTION_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (InspectionsVO)InspectionsVO.buildFromDO(hmRow);
        }

        return voRet;
    }

    public static InspectionsVO getInspectionsNotiVO(InspectionsVO doFilter) throws SQLException {
        InspectionsVO voRet = null;
        HashMap hmFilter = do2hmFilter(doFilter);
        List lTmp = 
            select(NOTI_INSPECTION_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (InspectionsVO)InspectionsVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    /**Query encargado de traer la información de un folio
     */
    private static final String FOLIO_INSPECTION_VO_SQL = 
        "SELECT CLN.CLN_NAME,CLN.CLN_LNAME_1,CLN.CLN_LNAME_2,CLN.CLN_TEL_2,CLN.CLN_TEL_CEL,ACC.TAC_ID,CLN.CLN_ID," + 
        "CST.STT_EQUIV, L.LOT_STREET,L.LOT_STREET_NUM,L.LOT_INT_NUM,CRZ.RZN_NAME,L.LOT_ZIP_CODE," + 
        "CLN.CLN_TEL,RTE.RTE_DESCRIPTION,SS.SUB_NAME,S.SEC_NAME " + 
        "FROM FOLIOS F " + 
        "INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = F.CLN_ID)" + 
        "LEFT JOIN ACCOUNTS ACC ON (ACC.CLN_ID = CLN.CLN_ID)" + 
        "LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID)" + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)" + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)" + 
        "LEFT JOIN CAT_RATES RTE ON (RTE.RTE_ID = ACC.RTE_ID)" + 
        "LEFT JOIN SUBSYSTEM SS ON (SS.SUB_ID = L.SUB_ID)" + 
        "LEFT JOIN SECTORS S ON (S.SEC_ID = L.SEC_ID)";

    /**Función encargada de realizar una consulta para un folio
     * @param voFilter
     * @return
     * @throws SQLException
     */
    public static InspectionsVO getInspectionsFolioVO(InspectionsVO voFilter) throws SQLException {

        InspectionsVO voRet = null;
        HashMap hmFilter = do2hmFilterFolio(voFilter);
        List lTmp = 
            select(FOLIO_INSPECTION_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (InspectionsVO)InspectionsVO.buildFromDO(hmRow);
        }

        return voRet;
    }

    /**Query que se encarga de realizar una consulta de acuerdo a los parámetros de búsqueda solicitados.
     */
    private static final String INSPECTION_VO_SQL =

        /*"SELECT INS_ID,CLN_NAME, CLN_LNAME_1,CLN_LNAME_2,ANM_DESCRIPTION,RES_DESCRIPTION,TAC_ID,  "+
        "OBS_DESCRIPTION,ACC_ID, FOL_ID, ANM_ID, OBS_ID,INS_INSPECTOR,RES_ID,INS_STATUS, MET_ID,INS_METER,  "+
        "STT_EQUIV, LOT_STREET,LOT_STREET_NUM,LOT_INT_NUM,RZN_NAME,LOT_ZIP_CODE,  "+
        "USER_ID,INSPECTOR_NAME,CREATED_DATETIME, LAST_UPDATE_DATETIME from ( "+
        "SELECT I.INS_ID,CLN.CLN_NAME, CLN.CLN_LNAME_1,CLN.CLN_LNAME_2,CA.ANM_DESCRIPTION,CR.RES_DESCRIPTION,ACC.TAC_ID,  "+
        "CO.OBS_DESCRIPTION, I.ACC_ID, I.FOL_ID, I.ANM_ID, I.OBS_ID,I.INS_INSPECTOR,I.RES_ID,I.INS_STATUS, ACC.MET_ID,I.INS_METER,  "+
        "CST.STT_EQUIV, L.LOT_STREET,L.LOT_STREET_NUM,L.LOT_INT_NUM,CRZ.RZN_NAME,L.LOT_ZIP_CODE, I.CREATED_DATETIME, I.LAST_UPDATE_DATETIME,   "+
        "U.USER_ID,U.LASTNAME1||' '||U.LASTNAME2||' '||U.NAME AS INSPECTOR_NAME   "+
        "FROM INSPECTIONS I "+
        "INNER JOIN CAT_ANOMALIES CA ON (CA.ANM_ID = I.ANM_ID)   "+
        "LEFT JOIN CAT_OBSPRED CO ON (CO.OBS_ID = I.OBS_ID)   "+
        "LEFT JOIN CAT_RESULTS CR ON (CR.RES_ID = I.RES_ID)   "+
        "LEFT JOIN FOLIOS FOL ON (FOL.FOL_ID = I.FOL_ID)   "+
        "LEFT JOIN ACCOUNTS ACC ON (ACC.ACC_ID = I.ACC_ID)   "+
        "INNER JOIN CLIENTS CLN ON (ACC.CLN_ID = CLN.CLN_ID) OR (FOL.CLN_ID = CLN.CLN_ID)   "+
        "LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID)   "+
        "LEFT JOIN SUBSYSTEM SS ON (SS.SUB_ID = L.SUB_ID)    "+
        "LEFT JOIN SECTORS S ON (S.SEC_ID = L.SEC_ID)   "+
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)   "+
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)   "+
        "LEFT JOIN CAT_USERS U ON (to_char(I.INS_INSPECTOR)=U.USER_ID) "+
        "LEFT JOIN REQUESTS R ON (R.FOL_ID = I.FOL_ID) ";*/


        "SELECT INS_ID,CLN_NAME, CLN_LNAME_1,CLN_LNAME_2,ANM_DESCRIPTION,RES_DESCRIPTION,TAC_ID,  " + 
        "OBS_DESCRIPTION,ACC_ID, FOL_ID, ANM_ID, OBS_ID,INS_INSPECTOR,RES_ID,INS_STATUS, MET_ID,INS_METER,  " + 
        "STT_EQUIV, LOT_STREET,LOT_STREET_NUM,LOT_INT_NUM,RZN_NAME,LOT_ZIP_CODE,  " + 
        "USER_ID,INSPECTOR_NAME,CREATED_DATETIME, LAST_UPDATE_DATETIME from ( " + 
        "SELECT I.INS_ID,CLN.CLN_NAME, CLN.CLN_LNAME_1,CLN.CLN_LNAME_2,CA.ANM_DESCRIPTION,CR.RES_DESCRIPTION,I.HIS_TAC_ID TAC_ID,  " + 
        "CO.OBS_DESCRIPTION, I.ACC_ID, I.FOL_ID, I.ANM_ID, I.OBS_ID,I.INS_INSPECTOR,I.RES_ID,I.INS_STATUS, I.HIS_MET_ID MET_ID,I.INS_METER,  " + 
        "CST.STT_EQUIV, L.LOT_STREET,L.LOT_STREET_NUM,L.LOT_INT_NUM,CRZ.RZN_NAME,L.LOT_ZIP_CODE, I.CREATED_DATETIME, I.LAST_UPDATE_DATETIME,   " + 
        "U.USER_ID,U.LASTNAME1||' '||U.LASTNAME2||' '||U.NAME AS INSPECTOR_NAME   " + 
        "FROM INSPECTIONS I " + 
        "INNER JOIN CAT_ANOMALIES CA ON (CA.ANM_ID = I.ANM_ID)   " + 
        "LEFT JOIN CAT_OBSPRED CO ON (CO.OBS_ID = I.OBS_ID)   " + 
        "LEFT JOIN CAT_RESULTS CR ON (CR.RES_ID = I.RES_ID)   " + 
        "LEFT JOIN FOLIOS FOL ON (FOL.FOL_ID = I.FOL_ID)      " + 
        "INNER JOIN CLIENTS CLN ON (I.HIS_CLN_ID = CLN.CLN_ID) OR (FOL.CLN_ID = CLN.CLN_ID)   " + 
        "LEFT JOIN LOTS L ON (I.HIS_LOT_ID = L.LOT_ID)   " + 
        "LEFT JOIN SUBSYSTEM SS ON (SS.SUB_ID = L.SUB_ID)  " + 
        "LEFT JOIN SECTORS S ON (S.SEC_ID = L.SEC_ID)   " + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)   " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) " + 
        "LEFT JOIN CAT_USERS U ON (to_char(I.INS_INSPECTOR)=U.USER_ID) " + 
        "LEFT JOIN REQUESTS R ON (R.FOL_ID = I.FOL_ID) ";

    /**Función que se encarga de realizar una búsqueda de acuerdo a los filtros establecidos
     * @param voFilter es el objeto que contiene los filtrados que se van a realizar
     * @param sOrder es el orden en que se mostraran los datos
     * @return regresa una lista de los elementos que correspan a la búsqueda solicitada
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una excepcion
     */
    public static List getInspectionsVO(InspectionsVO voFilter, 
                                        String sOrder) throws SCAException {
        String sSQL = INSPECTION_VO_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sTmp;
        String sWhereAnd = "WHERE ";
        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "i.acc_id = ? ";
            sWhereAnd = "AND ";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getInsId();
        if (lTmp != 0) {
            if (voFilter.getNotiFinal() == 0) {
                sSQL += sWhereAnd + "i.ins_id = ? ";
                lFilter.add(new Long(lTmp));
                sWhereAnd = "AND ";
            } else {
                sSQL += sWhereAnd + "i.ins_id <= ? ";
                lFilter.add(new Long(voFilter.getNotiFinal()));
                sSQL += "AND i.ins_id >= ? ";
                lFilter.add(new Long(lTmp));
                sWhereAnd = "AND ";
            }
        }
        lTmp = voFilter.getFolId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "i.fol_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getAnomaly();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "i.anm_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getAccMeter();
        if (sTmp != null) {
            sSQL += sWhereAnd + "i.his_met_id = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getObsId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "i.obs_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getResult();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "i.res_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        Date dTmp = voFilter.getInsertDate();
        if (dTmp != null) {
            if (voFilter.getFechaFinal() != null) {
                sSQL += sWhereAnd + "trunc(i.ins_insert_date) <= ? ";
                lFilter.add(voFilter.getFechaFinal());
                sSQL += "AND trunc(i.ins_insert_date) >= ? ";
                lFilter.add(dTmp);
                sWhereAnd = "AND ";
            } else {
                sSQL += sWhereAnd + "trunc(i.ins_insert_date) = ? ";
                lFilter.add(dTmp);
                sWhereAnd = "AND ";
            }
        }
        sTmp = voFilter.getStatus();
        if (sTmp != null) {
            sSQL += sWhereAnd + "i.ins_status = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getSubsistema();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "l.sub_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getSector();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "l.sec_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getOriginDep();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "i.ins_origin_dep = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getInspector();
        if (sTmp != null) {
            sSQL += sWhereAnd + "i.ins_inspector = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getFolioContrato();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "R.REQ_TYPE = ?";
            lFilter.add(new Long(Constants.REQ_TYPE_INSPECTION));
            sWhereAnd = "AND";
        }

        if (sOrder != null) {
            sSQL += "order by " + sOrder;
        }
        sSQL += ") WHERE ROWNUM <= " + getMaxNumRegs();
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, getMaxNumRegs(), new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(InspectionsVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }

    /**Función encargada de realizar un filtrado por cuenta si es que se solicita
     * @param voFilter es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un HashMap con lo que se realizara una búsqueda
     */
    private static HashMap do2hmFilterCuenta(InspectionsVO voFilter) {
        HashMap hmRet = new HashMap();
        InspectionsVO doTmp = voFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("ACC_ID", new Long(doTmp.getAccId()));
        hmRet.put("ACC_STATUS", new String(Constants.ACTIV));
        return hmRet;
    }

    /**Función encargada de realizar un filtrado por folio si es que se solicita
     * @param voFilter es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un HashMap con lo que se realizará una búsqueda
     */
    private static HashMap do2hmFilterFolio(InspectionsVO voFilter) {
        HashMap hmRet = new HashMap();
        InspectionsVO doTmp = voFilter;
        if (doTmp.getFolId() > 0)
            hmRet.put("f.fol_id", new Long(doTmp.getFolId()));
        return hmRet;
    }

    /**Función encargada de llenar el combo de los diferentes estatus por los que pasa una inspección
     * @return reggresa una lista de los elementos que se llenaron
     */
    public static List getEstatusInspecciones() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        lRet.add(new ComboBean(Constants.POR_INSPECCIONAR, 
                               Constants.POR_INSPECCIONAR));
        lRet.add(new ComboBean(Constants.EN_INSPECCION, 
                               Constants.EN_INSPECCION));
        lRet.add(new ComboBean(Constants.CANCELADA, Constants.CANCELADA));
        lRet.add(new ComboBean(Constants.TERMINADA, Constants.TERMINADA));
        return lRet;
    }

    /** Función encargadade realizar un filtrado por inspección si es que se solicita
     * @param doFilter , es el objeto que contiene la información por la que se realizará el filtrado
     * @return regresa un HashMap con lo que se realizará la búsqueda
     */
    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        InspectionsDO doTmp = (InspectionsDO)doFilter;
        if (doTmp.getInsId() > 0)
            hmRet.put("I.INS_ID", new Long(doTmp.getInsId()));
        
        return hmRet;
    }

    /**Función encargada de cargar los datos de una cuenta o folio segun se realize la inspección
     * @param doFilter es el objeto que contiene el filtrado por la que se realizará la consulta
     * @return regresa un InspectionsVO con los elementos que se van a mostrar
     * @throws SQLException si algun dato esta incorrecto, se manda una exepción
     */
    public static InspectionsVO getInspectionsRow(InspectionsDO doFilter) throws SQLException {
        HashMap hmFilter = do2hmFilter(doFilter);
        List lTmp = select(NOTI_INSPECTION_VO_SQL, hmFilter, null, null, 
                            new ConnectorVO());
        InspectionsVO voRet = null;
        if(!lTmp.isEmpty()){
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (InspectionsVO)InspectionsVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    /** Query mediante el cual se consulta los datos una inspección
     */
    private static final String NOTI_INSPECTION_VO_SQL =
        /*  "SELECT I.INS_ID, I.ACC_ID,I.CCAL_ID, C.CLN_NAME, C.CLN_LNAME_1, C.CLN_LNAME_2," +
		   "       C.CLN_FISCAL_ADDR, I.INS_ORIGIN_DEP, CD.DEPT_NAME, I.INS_STATUS," +
		   "       I.FOL_ID, I.INS_PIPE_DIAMETER, C.CLN_TEL, C.CLN_TEL_2, C.CLN_TEL_CEL," +
		   "       I.ANM_ID, SS.SUB_NAME, S.SEC_NAME, I.INS_APPLICANT, I.INS_ATTENDANT," +
		   "       I.INS_REAL_ATTENDANT, T.RTE_ID,T.RTE_PRIORITY,A.IND_ID, T.RTE_DESCRIPTION," +
		   "       A.ACC_ID, I.INS_METER, TA.TAC_DESCRIPTION, I.INS_ADULTS," +
		   "       I.INS_CHILDREN, I.INS_WC, I.INS_AIR_CONDITIONER, I.INS_TANK," +
		   "       I.INS_CISTERN, I.INS_HIDRO, I.INS_PUMP, I.INS_GARDEN," +
		   "       I.INS_IRRIGATION_TYPE, I.INS_WASHING_MACHINE, I.INS_INTERNAL_LEAK," +
		   "       I.INS_POOL, CI.IND_DESCRIPTION, OP.OBS_DESCRIPTION, OP.OBS_ID," +
		   "       I.INS_LECTURE_METER, I.INS_CAPTURE_DATE, I.INS_SUGGESTED_AVERAGE," +
		   "       I.INS_INSPECTOR, R.RES_DESCRIPTION, R.RES_ID, I.INS_COMMENTS," +
		   "       CA.ANM_DESCRIPTION, A.MET_ID, I.INS_METER_MBR, CMB.MBR_ID," +
		   "       CMB.MBR_DESCRIPTION, CMB2.MBR_DESCRIPTION AS MBR_DESCRIPTION_INS," +
		   "       L.SUB_ID|| '-'|| S.SEC_NAME|| '-'|| L.LOT_BLOCK|| '-'|| L.LOT_LOT|| '-'|| L.LOT_FRACTION AS LOCALIZATION," +
		   "       (select dmt_description from cat_diameter where dmt_id = a.acc_diameter)DMT_DESCRIPTION, A.ACC_DIAMETER DMT_ID,CD2.DMT_DESCRIPTION AS PIPE_DMT_DESCRIPTION," +
		   "       U.USER_ID,U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS INSPECTOR_NAME,I.INS_EXECUTION_DATE " +
		   "  FROM INSPECTIONS I LEFT JOIN ACCOUNTS A ON (I.ACC_ID = A.ACC_ID)" + //quitar el left join con accounts
		   "       LEFT JOIN FOLIOS F ON (I.FOL_ID = F.FOL_ID)" +
		   "       INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) OR (F.CLN_ID = C.CLN_ID)" +
		   "       LEFT JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)" +
		   "       LEFT JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID)" +
		   "       LEFT JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID)" +
		   "       LEFT JOIN CAT_TYPE_ACCOUNTS TA ON (A.TAC_ID = TA.TAC_ID)" +
		   "       LEFT JOIN CAT_OBSPRED OP ON (I.OBS_ID = OP.OBS_ID)" +
		   "       LEFT JOIN CAT_RESULTS R ON (I.RES_ID = R.RES_ID)" +
		   "       LEFT JOIN CAT_INDUSTRIES CI ON (A.IND_ID = CI.IND_ID AND A.RTE_ID = CI.RTE_ID)" +
		   "       LEFT JOIN CAT_RATES T ON (A.RTE_ID = T.RTE_ID)" +
		   "       INNER JOIN CAT_ANOMALIES CA ON (I.ANM_ID = CA.ANM_ID)" +
		   "       LEFT JOIN CAT_USERS U ON (TO_CHAR (I.INS_INSPECTOR) = U.USER_ID)" +
		   "       LEFT JOIN CAT_METER_BRANDS CMB ON (A.MBR_ID = CMB.MBR_ID)" +
		   "       LEFT JOIN CAT_METER_BRANDS CMB2 ON (I.INS_METER_MBR = CMB2.MBR_ID)" +
		   "       LEFT JOIN CAT_DEPARTMENTS CD ON (I.INS_ORIGIN_DEP = CD.DEPT_ID)" +
		   "       LEFT JOIN CAT_DIAMETER CD2 ON (CD2.DMT_ID = I.INS_PIPE_DIAMETER)";*/

        /*"SELECT I.INS_ID,I.CCAL_ID, C.CLN_NAME, C.CLN_LNAME_1, C.CLN_LNAME_2,  "+
		         "C.CLN_FISCAL_ADDR, I.INS_ORIGIN_DEP, CD.DEPT_NAME, I.INS_STATUS,  "+
		         "I.FOL_ID, I.INS_PIPE_DIAMETER, C.CLN_TEL, C.CLN_TEL_2, C.CLN_TEL_CEL,  "+
		         "I.ANM_ID, SS.SUB_NAME, S.SEC_NAME, I.INS_APPLICANT, I.INS_ATTENDANT,  "+
		         "I.INS_REAL_ATTENDANT, T.RTE_ID,T.RTE_PRIORITY,I.HIS_IND_ID IND_ID, T.RTE_DESCRIPTION,  "+
		         "I.ACC_ID, I.INS_METER, TA.TAC_DESCRIPTION, I.INS_ADULTS,  "+
		         "I.INS_CHILDREN, I.INS_WC, I.INS_AIR_CONDITIONER, I.INS_TANK,  "+
		         "I.INS_CISTERN, I.INS_HIDRO, I.INS_PUMP, I.INS_GARDEN,  "+
		         "I.INS_IRRIGATION_TYPE, I.INS_WASHING_MACHINE, I.INS_INTERNAL_LEAK,  "+
		         "I.INS_POOL, CI.IND_DESCRIPTION, OP.OBS_DESCRIPTION, OP.OBS_ID,  "+
		         "I.INS_LECTURE_METER, I.INS_CAPTURE_DATE, I.INS_SUGGESTED_AVERAGE, "+
		         "I.INS_INSPECTOR, R.RES_DESCRIPTION, R.RES_ID, I.INS_COMMENTS,  "+
		         "CA.ANM_DESCRIPTION, I.HIS_MET_ID MET_ID, I.INS_METER_MBR, CMB.MBR_ID,  "+
		         "CMB.MBR_DESCRIPTION, CMB2.MBR_DESCRIPTION AS MBR_DESCRIPTION_INS,  "+
		         "L.SUB_ID|| '-'|| S.SEC_NAME|| '-'|| L.LOT_BLOCK|| '-'|| L.LOT_LOT|| '-'|| L.LOT_FRACTION AS LOCALIZATION,  "+
		         "(select dmt_description from cat_diameter where dmt_id = i.his_acc_diameter)DMT_DESCRIPTION, I.HIS_ACC_DIAMETER DMT_ID,CD2.DMT_DESCRIPTION AS PIPE_DMT_DESCRIPTION,  "+
		         "U.USER_ID,U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS INSPECTOR_NAME,I.INS_EXECUTION_DATE   "+
		         "FROM INSPECTIONS I   "+
		         "LEFT JOIN FOLIOS F ON (I.FOL_ID = F.FOL_ID)  "+
		         "INNER JOIN CLIENTS C ON (I.HIS_CLN_ID = C.CLN_ID) OR (F.CLN_ID = C.CLN_ID)  "+
		         "LEFT JOIN LOTS L ON (I.HIS_LOT_ID = L.LOT_ID)  "+
		         "LEFT JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID)  "+
		         "LEFT JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID)  "+
		         "LEFT JOIN CAT_TYPE_ACCOUNTS TA ON (I.HIS_TAC_ID = TA.TAC_ID)  "+
		         "LEFT JOIN CAT_OBSPRED OP ON (I.OBS_ID = OP.OBS_ID)  "+
		         "LEFT JOIN CAT_RESULTS R ON (I.RES_ID = R.RES_ID)  "+
		         "LEFT JOIN CAT_INDUSTRIES CI ON (I.HIS_IND_ID = CI.IND_ID AND I.HIS_RTE_ID = CI.RTE_ID)  "+
		         "LEFT JOIN CAT_RATES T ON (I.HIS_RTE_ID = T.RTE_ID)  "+
		         "INNER JOIN CAT_ANOMALIES CA ON (I.ANM_ID = CA.ANM_ID)  "+
		         "LEFT JOIN CAT_USERS U ON (TO_CHAR (I.INS_INSPECTOR) = U.USER_ID)  "+
		         "LEFT JOIN CAT_METER_BRANDS CMB ON (I.HIS_MBR_ID = CMB.MBR_ID)  "+
		         "LEFT JOIN CAT_METER_BRANDS CMB2 ON (I.INS_METER_MBR = CMB2.MBR_ID)  "+
		         "LEFT JOIN CAT_DEPARTMENTS CD ON (I.INS_ORIGIN_DEP = CD.DEPT_ID)  "+
		         "LEFT JOIN CAT_DIAMETER CD2 ON (CD2.DMT_ID = I.INS_PIPE_DIAMETER) ";*/

        "SELECT I.INS_ID,I.CCAL_ID, C.CLN_NAME, C.CLN_LNAME_1, C.CLN_LNAME_2, " + 
        "C.CLN_FISCAL_ADDR, I.INS_ORIGIN_DEP, CD.DEPT_NAME, I.INS_STATUS, " + 
        "I.FOL_ID, I.INS_PIPE_DIAMETER, C.CLN_TEL, C.CLN_TEL_2, C.CLN_TEL_CEL, " + 
        "I.ANM_ID, SS.SUB_NAME, S.SEC_NAME, I.INS_APPLICANT, I.INS_ATTENDANT, " + 
        "I.INS_REAL_ATTENDANT, T.RTE_ID,T.RTE_PRIORITY,I.HIS_IND_ID IND_ID, T.RTE_DESCRIPTION, " + 
        "I.ACC_ID, I.INS_METER, TA.TAC_DESCRIPTION, I.INS_ADULTS, " + 
        "I.INS_CHILDREN, I.INS_WC, I.INS_AIR_CONDITIONER, I.INS_TANK, " + 
        "I.INS_CISTERN, I.INS_HIDRO, I.INS_PUMP, I.INS_GARDEN, " + 
        "I.INS_IRRIGATION_TYPE, I.INS_WASHING_MACHINE, I.INS_INTERNAL_LEAK, " + 
        "I.INS_POOL, CI.IND_DESCRIPTION, OP.OBS_DESCRIPTION, OP.OBS_ID, " + 
        "I.INS_LECTURE_METER, I.INS_CAPTURE_DATE, I.INS_SUGGESTED_AVERAGE, " + 
        "I.INS_INSPECTOR, R.RES_DESCRIPTION, R.RES_ID, I.INS_COMMENTS, " + 
        "CA.ANM_DESCRIPTION, I.HIS_MET_ID MET_ID, I.INS_METER_MBR, CMB.MBR_ID, " + 
        "CMB.MBR_DESCRIPTION, CMB2.MBR_DESCRIPTION AS MBR_DESCRIPTION_INS, " + 
        "LPAD(L.SUB_ID,2,'0')|| '-'|| LPAD(L.SEC_ID,2,'0')|| '-'|| L.LOT_BLOCK|| '-'|| L.LOT_LOT|| '-'|| L.LOT_FRACTION AS LOCALIZATION, " + 
        "(select dmt_description from cat_diameter where dmt_id = i.his_acc_diameter)DMT_DESCRIPTION, I.HIS_ACC_DIAMETER DMT_ID,CD2.DMT_DESCRIPTION AS PIPE_DMT_DESCRIPTION, " + 
        "U.USER_ID,U.LASTNAME1 || ' ' || U.LASTNAME2 || ' ' || U.NAME AS INSPECTOR_NAME,I.INS_EXECUTION_DATE, " + 
        "CST.STT_EQUIV, L.LOT_STREET,L.LOT_STREET_NUM,L.LOT_INT_NUM,CRZ.RZN_NAME,L.LOT_ZIP_CODE " + 
        "FROM INSPECTIONS I " + 
        "LEFT JOIN FOLIOS F ON (I.FOL_ID = F.FOL_ID) " + 
        "INNER JOIN CLIENTS C ON (I.HIS_CLN_ID = C.CLN_ID) OR (F.CLN_ID = C.CLN_ID) " + 
        "LEFT JOIN LOTS L ON (I.HIS_LOT_ID = L.LOT_ID) " + 
        "LEFT JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID) " + 
        "LEFT JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID) " + 
        "LEFT JOIN CAT_TYPE_ACCOUNTS TA ON (I.HIS_TAC_ID = TA.TAC_ID) " + 
        "LEFT JOIN CAT_OBSPRED OP ON (I.OBS_ID = OP.OBS_ID) " + 
        "LEFT JOIN CAT_RESULTS R ON (I.RES_ID = R.RES_ID) " + 
        "LEFT JOIN CAT_INDUSTRIES CI ON (I.HIS_IND_ID = CI.IND_ID AND I.HIS_RTE_ID = CI.RTE_ID) " + 
        "LEFT JOIN CAT_RATES T ON (I.HIS_RTE_ID = T.RTE_ID) " + 
        "INNER JOIN CAT_ANOMALIES CA ON (I.ANM_ID = CA.ANM_ID) " + 
        "LEFT JOIN CAT_USERS U ON (TO_CHAR (I.INS_INSPECTOR) = U.USER_ID) " + 
        "LEFT JOIN CAT_METER_BRANDS CMB ON (I.HIS_MBR_ID = CMB.MBR_ID) " + 
        "LEFT JOIN CAT_METER_BRANDS CMB2 ON (I.INS_METER_MBR = CMB2.MBR_ID) " + 
        "LEFT JOIN CAT_DEPARTMENTS CD ON (I.INS_ORIGIN_DEP = CD.DEPT_ID) " + 
        "LEFT JOIN CAT_DIAMETER CD2 ON (CD2.DMT_ID = I.INS_PIPE_DIAMETER) " + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) ";


    private static final String GET_COMBO_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP " + 
        "WHERE NAME IN ('MAX_AIR','MAX_TANK','MAX_CISTERNS','MAX_HIDRO','MAX_PUMP','MAX_POOL') ";

    public static List getComboVO() throws SQLException {
        return select(GET_COMBO_SQL, null, null, null, new ConnectorVO());
    }

    /**Función encargada de obtener las tarifas asociadas a un giro
     * @param indId es el giro
     * @param sOrder establece el orden en que se mostrarán los datos
     * @return regresa una lista con las tarifas encontradas
     * @throws SQLException, si algun dato viene incorrecto, se manda una exepción
     */
    public static List getTarifa(String indId, 
                                 String sOrder) throws SQLException {
        HashMap hmTmp = new HashMap();
        hmTmp.put("CI.IND_ID", indId);

        return select("SELECT CR.RTE_DESCRIPTION,to_char(CR.RTE_ID) RTE_ID FROM CAT_RATES CR INNER JOIN CAT_INDUSTRIES CI ON (CR.RTE_ID=CI.RTE_ID)", 
                      hmTmp, sOrder, null, new ConnectorVO());
    }

    /**Función encargada de obtener los giros asociados a una tarifa y que esten actualmente activos
     * @param indId es el giro
     * @return regresa una lista con los giros encontrados
     * @throws SQLException, si algún dato viene incorrecto, se manda una exepción.
     */
    public static List getGiro(String indId) throws SQLException {
        List lParams = new ArrayList();

        //SELECT TO_CHAR(IND_ID) IND_ID, IND_DESCRIPTION FROM CAT_INDUSTRIES WHERE RTE_ID = ? AND IND_STATUS IN (?) ORDER BY IND_ID
        log.debug("indId " + indId);
        String sRteId = indId;
        String sRteId2[] = sRteId.split("_");
        sRteId = sRteId2[0];
        log.debug("sRteId " + sRteId);
        lParams.add(sRteId);
        lParams.add(Constants.ACTIV);
        return select("SELECT TO_CHAR(RTE_ID || '_' || IND_ID) RTE_IND, IND_DESCRIPTION FROM CAT_INDUSTRIES WHERE RTE_ID = ? AND IND_STATUS IN (?) ORDER BY IND_DESCRIPTION", 
                      lParams, null, new ConnectorVO());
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
