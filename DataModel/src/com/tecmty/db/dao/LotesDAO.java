package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptUnitDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.db.bean.TowersDO;
import com.tecmty.db.bean.catCircuitDO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class LotesDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(LotesDAO.class);
    private static final LotesDO Lotes = new LotesDO();

    public LotesDAO() {
    }

    public static List select(LotesDO doFilter, LotesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Lotes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LotesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(LotesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Lotes, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LotesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(LotesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insertReadCommited(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(LotesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Lotes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Lotes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(LotesDO doNewVal, LotesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GET_LOTES = 
        "SELECT L.LOT_STATUS,SS.SUB_NAME,SS.SUB_ID,S.SEC_NAME,S.SEC_ID,CST.STT_ID,CST.STT_DESCRIPTION,CIT.CIT_ID,CIT.CIT_NAME,CRZ.RZN_ID,CRZ.RZN_NAME, " + 
        "L.LOT_ID,L.LOT_BLOCK,L.LOT_CIRCUIT_NUM,L.LOT_LOT,L.LOT_STREET,L.LOT_STREET_NUM,L.LOT_FRACTION, " + 
        "L.LOT_INT_NUM,L.LOT_ZIP_CODE,L.LOT_CITY,L.RZN_ID,L.RZN_ID,L.SUB_ID, " + 
        "L.SEC_ID,L.STT_ID,L.CIT_ID,L.LOT_CAT_NUM,L.LOT_ORIENT,L.LAST_UPDATE_DATETIME,L.LAST_UPDATE_USER,L.CREATED_DATETIME,L.CREATED_USER,L.LOT_BETWEEN_STREETS, " + 
        "A.ACC_ID,A.CLN_ID,A.LOT_ID,L.LOT_ID,(C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME) AS USUARIO, TO_ID " + 
        "FROM LOTS L " + "INNER JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID) " + 
        "INNER JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID) " + 
        "INNER JOIN CAT_STREET_TYPES CST ON (L.STT_ID = CST.STT_ID) " + 
        "LEFT JOIN CAT_INTERIOR_TYPES CIT ON (L.CIT_ID = CIT.CIT_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) " + 
        "LEFT JOIN ACCOUNTS A ON (A.LOT_ID = L.LOT_ID) " + 
        "LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)";

    /**Funcion que se encarga de tomar de la base de datos la informacion requerida para la busqueda de lote
     * @param doFilter Es el objeto que contiene el filtrado con el que se realiza la busqueda
     * @param sOrder Es el objeto que contiene el orden en que se muestra la busqueda
     * @return regresa una lista de los elementos encontrados
     * @throws SQLException si algun dato es incorrecto, se manda una exepcion
     */
    public static List getSelectLotes(DataObject doFilter, 
                                      String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(GET_LOTES, hmFilter, sOrder, null, getMaxNumRegs(), 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    /////////////
    private static final String GET_LOTES_ASIGNAR_LOCALIZACION =

        //"   WHERE R.REQ_STATUS NOT IN (?) "+
        " SELECT L.LOT_STATUS,SS.SUB_NAME,SS.SUB_ID,S.SEC_NAME,S.SEC_ID,CST.STT_ID,CST.STT_DESCRIPTION,CIT.CIT_ID,CIT.CIT_NAME,CRZ.RZN_ID,CRZ.RZN_NAME, " + 
        " L.LOT_ID,L.LOT_BLOCK,L.LOT_CIRCUIT_NUM,L.LOT_LOT,L.LOT_STREET,L.LOT_STREET_NUM,L.LOT_FRACTION, " + 
        " L.LOT_INT_NUM,L.LOT_ZIP_CODE,L.LOT_CITY,L.RZN_ID,L.RZN_ID,L.SUB_ID, " + 
        " L.SEC_ID,L.STT_ID,L.CIT_ID,L.LOT_CAT_NUM,L.LOT_ORIENT,L.LAST_UPDATE_DATETIME,L.LAST_UPDATE_USER,L.CREATED_DATETIME,L.CREATED_USER,L.LOT_BETWEEN_STREETS, " + 
        " A.ACC_ID,A.CLN_ID,A.LOT_ID,L.LOT_ID,(C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME) AS USUARIO," +
        "LPAD(L.SUB_ID,2,'0')|| '-'|| LPAD(L.SEC_ID,2,'0')|| '-'|| L.LOT_BLOCK|| '-'|| L.LOT_LOT|| '-'|| L.LOT_FRACTION AS LOCALIZACION " + 
        " FROM LOTS L   " + 
        " INNER JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID)   " + 
        " INNER JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID)   " + 
        " INNER JOIN CAT_STREET_TYPES CST ON (L.STT_ID = CST.STT_ID)   " + 
        " LEFT JOIN CAT_INTERIOR_TYPES CIT ON (L.CIT_ID = CIT.CIT_ID)   " + 
        " LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID)   " + 
        " LEFT JOIN ACCOUNTS A ON (A.LOT_ID = L.LOT_ID)   " + 
        " LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        " WHERE L.LOT_ID NOT IN " + "  ( " + 
        "   SELECT L.LOT_ID FROM LOTS L " + 
        "   INNER JOIN ACCOUNTS A ON (L.LOT_ID = A.LOT_ID) " + "  ) " + 
        "  AND L.LOT_ID NOT IN " + "  ( " + 
        "   SELECT L.LOT_ID FROM LOTS L  " + 
        "   INNER JOIN REQUESTS R ON (L.LOT_ID = R.LOT_ID) " + "  ) ";

    private static final String ASIGNAR_LOCALIZACION_SUB =

        " AND L.SUB_ID = ? ";

    private static final String ASIGNAR_LOCALIZACION_SEC =

        " AND L.SEC_ID = ? ";

    public static List getSelectLotesAsignarLocalizacion(DataObject doFilter, 
                                                         String sOrder) throws SQLException {
        String sSQL = GET_LOTES_ASIGNAR_LOCALIZACION;
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        List lParams = new ArrayList();
        //lParams.add(Constants.CANCELADO_POR_SISTEMA);
        long subId = 0;
        long secId = 0;
        subId = Long.parseLong(hmFilter.get("l.sub_id").toString());
        secId = Long.parseLong(hmFilter.get("l.sec_id").toString());
        if (subId > 0) {
            sSQL = sSQL + ASIGNAR_LOCALIZACION_SUB;
            lParams.add(new Long(subId));

        }
        if (secId > 0) {
            sSQL = sSQL + ASIGNAR_LOCALIZACION_SEC;
            lParams.add(new Long(secId));
        }
        sSQL += "AND L.LOT_STATUS = ?";
        lParams.add(new String(Constants.ACTIV));
        sSQL += " ORDER BY L.LOT_BLOCK,L.LOT_LOT,L.LOT_FRACTION ";

        log.debug("sSQL " + sSQL);
        List lTmp = 
            DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
        /* for (Iterator i =
		  select(GET_LOTES_ASIGNAR_LOCALIZACION, hmFilter, sOrder, null, getMaxNumRegs(), new ConnectorVO()).iterator();
		  i.hasNext(); )
		 lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
	 return lRet;*/
    }


    ////////////

    /**Es la funcion encargada de poner las clausulas where para realizar el filtrado
     * @param doFilter Es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un HashMap que se asigna al doFilter para hacer el filtrado
     */
    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        LotesVO doTmp = (LotesVO)doFilter;
       
        if (doTmp.getLotId() > 0)
            hmRet.put("l.lot_id", new Long(doTmp.getLotId()));
        if (doTmp.getSubId() > 0)
            hmRet.put("l.sub_id", new Long(doTmp.getSubId()));
        if (doTmp.getSecId() > 0)
            hmRet.put("l.sec_id", new Long(doTmp.getSecId()));
        if (doTmp.getLotBlock() != null)
            hmRet.put("l.lot_block", doTmp.getLotBlock());
        if (doTmp.getLotLot() != null)
            hmRet.put("l.lot_lot", doTmp.getLotLot());
        if (doTmp.getLotFraction() != null)
            hmRet.put("l.lot_fraction", doTmp.getLotFraction());
        if (doTmp.getLotCircuitNum() > 0)
            hmRet.put("l.lot_circuit_num", new Long(doTmp.getLotCircuitNum()));
        if (doTmp.getLotStreet() != null)
            hmRet.put("l.lot_street", doTmp.getLotStreet());
        if (doTmp.getLotZipCode() != null)
            hmRet.put("l.lot_zip_code", doTmp.getLotZipCode());
        if (doTmp.getLotCatNum() != null)
            hmRet.put("l.lot_cat_num", doTmp.getLotCatNum());
        if (doTmp.getRznId() >= 0)
            hmRet.put("l.rzn_id", new Long(doTmp.getRznId()));
        if (doTmp.getAccId() > 0)
            hmRet.put("a.acc_id", new Long(doTmp.getAccId()));
        if (doTmp.getClnId() > 0)
            hmRet.put("c.cln_id", new Long(doTmp.getClnId()));
        if (doTmp.getTowerId() > 0)
            hmRet.put("l.to_id", new Long(doTmp.getTowerId()));
        return hmRet;
    }

    private static String TIPO_INTERIOR = 
        "SELECT to_char(CIT_ID) CIT_ID,CIT_NAME FROM CAT_INTERIOR_TYPES ";

    /**Funcion encargada de traer los tipos de interiores
     * @return regresa una lista con los tipo de interiores
     * @throws SQLException si algun dato viene incorrecto se manda una exepcion
     */
    public static List getTipoInterior() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(TIPO_INTERIOR, null, "CIT_NAME", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("CIT_ID"), (String)hmTmp.get("CIT_NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    private static final String SUBSEC = 
        "SELECT SS.SUB_ID,SS.SUB_NAME,S.SEC_ID,S.SEC_NAME,SRZ.SUB_ID,SRZ.SEC_ID,SRZ.RZN_ID, " + 
        "CRZ.RZN_ID,CRZ.RZN_NAME,SXS.SUB_ID,SXS.SEC_ID FROM SECTOR_X_RESIDENTIAL_ZONE SRZ " + 
        "INNER JOIN CAT_RESIDENTIAL_ZONE CRZ ON (SRZ.RZN_ID = CRZ.RZN_ID) " + 
        "INNER JOIN SUB_X_SEC SXS ON (SRZ.SUB_ID = SXS.SUB_ID AND SRZ.SEC_ID = SXS.SEC_ID) " + 
        "INNER JOIN (SELECT SUB_ID,SUB_NAME FROM SUBSYSTEM) SS ON(SXS.SUB_ID = SS.SUB_ID) " + 
        "INNER JOIN (SELECT SEC_ID,SEC_NAME FROM SECTORS) S ON(SXS.SEC_ID = S.SEC_ID) ";

    /**Funcion encargada de buscar los sectores y subsistemas asociados a una colonia
     * @param voFilter Es el objeto que contiene el filtrado que se va a realizar
     * @param sOrder Es el objeto que contiene el orden que se va realizar de la busqueda
     * @return regresa una lista con los elementos encontrados
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion.
     */
    public static List getSubSecVO(LotesVO voFilter, 
                                   String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterSubSec(voFilter);
        lRet = select(SUBSEC, hmFilter, sOrder, null, new ConnectorVO());

        return lRet;
    }

    /**Funcion encargada de regresar un HashMap con el filtrado que se va a realizar
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @return regresa un Hashmap con el filtrado que se va a realizar
     */
    private static HashMap do2hmFilterSubSec(LotesVO voFilter) {
        HashMap hmRet = new HashMap();
        LotesVO doTmp = voFilter;
        hmRet.put("SRZ.RZN_ID", new Long(doTmp.getRznId()));
        return hmRet;
    }

    /**Funcion encargada de construir el pk (primary key) 
     * @param pk Es la variable mediante el cual se construye la llave primaria
     * @return regresa un objeto del tipo LotesVO con el pk contruido
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    public static LotesVO getLote(String pk) throws SCAException {
        LotesVO doTmp = new LotesVO();
        doTmp.buildPk(pk);
        LotesVO voRet = null;
        try {
            voRet = getLotesRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    /**Funcion encargada de tomar los datos de la base de datos, para mostrar los datos en el
     * modo de edicion
     * @param doFilter Es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un HashMap que se asigna al doFilter para hacer el filtrado
     */
    public static LotesVO getLotesRow(LotesDO doFilter) throws SQLException {
        HashMap hmFilter = do2hmFilterLot(doFilter);
        HashMap hmRow = 
            (HashMap)select(GET_LOTES, hmFilter, null, null, new ConnectorVO()).get(0);
        LotesVO voRet = (LotesVO)LotesVO.buildFromDO(hmRow);
        return voRet;
    }

    /**Función encargada de servir como filtro para el lote
     * @param doFilter es el objeto que contiene contiene la información a filtrar
     * @return regresa un HashMap con el filtrado correspondiente
     */
    private static HashMap do2hmFilterLot(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        LotesDO doTmp = (LotesDO)doFilter;
        if (doTmp.getLotId() > 0)
            hmRet.put("L.LOT_ID", new Long(doTmp.getLotId()));
        
        return hmRet;
    }


    private static final String GET_ESTATUS = 
        "SELECT L.LOT_ID,L.LOT_STATUS FROM LOTS L " + 
        "INNER JOIN ACCOUNTS A ON (L.LOT_ID = A.LOT_ID) " + 
        "WHERE L.LOT_ID = ? ";


    /**Funcion encagada de obtener el estatus de unn lote
     * @param lotId es el id del lote
     * @return regresa el estatus en que se encuentra el lote
     * @throws SQLException, si algun dato viene incorrecto, se manda una exepción
     */
    public static String getEstatusLote(long lotId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lotId));
        List lTmp = 
            DataAccessObject.select(GET_ESTATUS, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("LOT_STATUS");
        } else
            return null;
    }

    private static final String GET_ANOS_GRACIA = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE ID = ? ";

    /**Funcion encargada de agregar 10 años(por default) de gracia a un empleado de EMPRESA
     * @param anos contiene el id de la tabla de GENERAL_PARAMETERS 
     * @return regresa el valor del campo VALUE del id que se mando como parametro (10 por omision)
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static String getAnosGracia(String anos) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(anos);
        List lTmp = 
            DataAccessObject.select(GET_ANOS_GRACIA, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("VALUE"));
        } else
            return null;
    }


    private static final String GET_MARCA_MEDIDOR = 
        "SELECT CMB.MBR_DESCRIPTION FROM ACCOUNTS A INNER JOIN CAT_METER_BRANDS CMB ON  (A.MBR_ID = CMB.MBR_ID)WHERE A.ACC_ID = ? ";


    /**Funcion encargada de obtener la descripcion de la marca del medidor
     * @param accId es la variable que sirve como filtro para obtener la descripcion
     * @return regresa la descripcion de la marca del medidor
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static String getMarcaMedidor(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_MARCA_MEDIDOR, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("MBR_DESCRIPTION");
        } else
            return null;
    }
    
    private static final String GET_MARCA_SELLO = 
        "SELECT CSB.SBR_DESCRIPTION FROM ACCOUNTS A INNER JOIN CAT_SELLO_BRANDS CSB ON  (A.SBR_ID = CSB.SBR_ID)WHERE A.ACC_ID = ? ";


    /**Funcion encargada de obtener la descripcion de la marca del sello
     * @param accId es la variable que sirve como filtro para obtener la descripcion
     * @return regresa la descripcion de la marca del sello
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static String getMarcaSello(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_MARCA_SELLO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("SBR_DESCRIPTION");
        } else
            return null;
    }
    
    
    /**Funcion encargada de traer la descripcion de la marca del medidor en base a su id.
     */
    private static final String GET_MBR_MEDIDOR = 
        "SELECT MBR_DESCRIPTION FROM CAT_METER_BRANDS WHERE MBR_ID = ? ";


    public static String getMbrMedidor(long mbrId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(mbrId));
        List lTmp = 
            DataAccessObject.select(GET_MBR_MEDIDOR, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("MBR_DESCRIPTION");
        } else
            return null;
    }
    /**Funcion encargada de traer la descripcion de la marca del sello en base a su id.
     */
    private static final String GET_SBR_SELLO = 
        "SELECT SBR_DESCRIPTION FROM CAT_SELLO_BRANDS WHERE SBR_ID = ? ";


    public static String getSbrSello(long sbrId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(sbrId));
        List lTmp = 
            DataAccessObject.select(GET_SBR_SELLO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("SBR_DESCRIPTION");
        } else
            return null;
    }

    private static final String GET_USER_ID_ASIGNADA = 
        "SELECT ACC_ID, USER_ID FROM ACCOUNTS WHERE USER_ID = ? ";

    /**Funcion encargada de verificar que el user_id que se asigna a la cuenta no este asignada a otra cuenta
     * @param userId Es el user_id que se desea asignar
     * @return regresa una lista (si su tamaño es > 0 ya existe ese user_id asigando)
     * @throws SQLException si algun dato viene incorrecto, se manda una excepcion
     */
    public static List getUserIdAsignada(String userId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(userId));
        List lTmp = 
            DataAccessObject.select(GET_USER_ID_ASIGNADA, lParams, null, 
                                    new ConnectorVO());
        return lTmp;
    }

    private static final String GET_USER_EXISTE_USER_ID = 
        "SELECT USER_ID FROM CAT_USERS WHERE USER_ID = ? ";

    /**Funcion encargada de verificar que el user_id asignado exista en la tabla de CAT_USERS
     * @param userId es la variable mediante el cual se hace la busqueda
     * @return regresa una lista con los elementos encontrados (si el tamaño es > 0 ese user_id si existe)
     * @throws SQLException si algun dato viene incorrecto, se manda una exception
     */
    public static List getExisteUserId(String userId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(userId));
        List lTmp = 
            DataAccessObject.select(GET_USER_EXISTE_USER_ID, lParams, null, 
                                    new ConnectorVO());
        return lTmp;
    }

    private static final String GET_ACC_EXISTE_ACC_ID = 
        "SELECT ACC_ID FROM ACCOUNTS WHERE ACC_ID = ? ";

    /**Funcion encargada de verificar que la cuenta de entrega exista en la tabla de Accounts
     * @param accId es la variable mediante la cual se hace la busqueda
     * @return regresa una lista con los elementos encontrados, (si el tamaño es > 0 si existe esa cuenta)
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getExisteAccId(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_ACC_EXISTE_ACC_ID, lParams, null, 
                                    new ConnectorVO());
        return lTmp;
    }


    private static final String VO_ACCOUNTS_SQL_ADMON_ACC =
        /*"SELECT "+
	"A.MBR_ID,A.ACC_ID,A.ACC_STATUS,A.CAC_ID,CCA.CAC_DESCRIPTION,A.ACC_ID_DELIVERY_ADDRESS,A2.ACC_DELIVERY_ADDRESS,A.CLN_ID,CI.RTE_ID,CI.IND_ID,CR.RTE_DESCRIPTION,CI.IND_DESCRIPTION,(C.CLN_LNAME_2 || ' ' || C.CLN_LNAME_1 || ' ' || C.CLN_NAME) AS TITULAR,CCC.CCC_INVOICE,A.USER_ID, "+
	"L.LOT_ID,(SS.SUB_NAME || '-' || S.SEC_NAME || '-' || L.LOT_BLOCK || '-' || L.LOT_LOT || '-' ||L.LOT_FRACTION) AS LOCALIZACION, "+
	"CTA.TAC_ID,CTA.TAC_DESCRIPTION,CM.MET_ID,CD.DMT_ID,CD.DMT_DESCRIPTION,L.LOT_ID, "+
	"(L.LOT_STREET || ' ' || L.LOT_STREET_NUM || ' ' || L.LOT_INT_NUM || ' ' || L.LOT_ZIP_CODE || ' ' || L.LOT_CITY || ' ' || L.LOT_ORIENT) AS DIRECCION, "+
	"L.LOT_CAT_NUM,L.RZN_ID,CRZ.RZN_ID,CRZ.RZN_NAME,(A.RTE_ID || '_' || A.IND_ID) AS RTE_IND "+
	"FROM ACCOUNTS A "+
	"LEFT JOIN ACCOUNTS A2 ON (A.ACC_ID_DELIVERY_ADDRESS = A2.ACC_ID) "+
	"INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) "+
	"INNER JOIN CAT_TYPE_ACCOUNTS CTA ON (A.TAC_ID = CTA.TAC_ID) "+
	"INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID) "+
	"INNER JOIN CAT_INDUSTRIES CI ON (A.IND_ID = CI.IND_ID AND A.RTE_ID = CI.RTE_ID) "+
	"INNER JOIN LOTS L ON(A.LOT_ID= L.LOT_ID) "+
	"INNER JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID) "+
	"INNER JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID) "+
	"LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC ON (CCC.SUB_ID = L.SUB_ID AND CCC.SEC_ID = L.SEC_ID) "+
	"INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = CCC.SUB_ID AND CP.SEC_ID = CCC.SEC_ID AND CP.CCC_PERIOD = CCC.CCC_PERIOD) "+
	"LEFT JOIN CAT_METERS CM ON (A.MET_ID = CM.MET_ID AND A.MBR_ID = CM.MBR_ID ) "+
	"LEFT JOIN CAT_DIAMETER CD ON (CM.DMT_ID = CD.DMT_ID) "+
	"LEFT JOIN CAT_CLASS_ACCOUNTS CCA ON (A.CAC_ID = CCA.CAC_ID) "+
	"LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) ";*/
        /*"SELECT "+
	 "A.MBR_ID,A.ACC_ID,A.ACC_STATUS,A.CAC_ID,CCA.CAC_DESCRIPTION,A.CLN_ID,CI.RTE_ID,CI.IND_ID,CR.RTE_DESCRIPTION,CI.IND_DESCRIPTION,(C.CLN_LNAME_2 || ' ' || C.CLN_LNAME_1 || ' ' || C.CLN_NAME) AS TITULAR,CCC.CCC_INVOICE,A.USER_ID, "+
	 "L.LOT_ID,(SS.SUB_NAME || '-' || S.SEC_NAME || '-' || L.LOT_BLOCK || '-' || L.LOT_LOT || '-' ||L.LOT_FRACTION) AS LOCALIZACION, "+
	 "CTA.TAC_ID,CTA.TAC_DESCRIPTION,CM.MET_ID,CD.DMT_ID,CD.DMT_DESCRIPTION,  "+
	 "L.LOT_CAT_NUM,L.RZN_ID,CRZ.RZN_ID,CRZ.RZN_NAME,(A.RTE_ID || '_' || A.IND_ID) AS RTE_IND, "+
	 "DECODE(A2.ACC_DELIVERY_ADDRESS,NULL,(L.LOT_STREET || ' ' || L.LOT_STREET_NUM || ' ' || L.LOT_INT_NUM || ' ' || L.LOT_ZIP_CODE || ' ' || L.LOT_CITY || ' ' || L.LOT_ORIENT),A2.ACC_DELIVERY_ADDRESS) AS ACC_DELIVERY_ADDRESS, "+
	 "DECODE(A2.ACC_ID_DELIVERY_ADDRESS,NULL,A.ACC_ID,A2.ACC_ID_DELIVERY_ADDRESS) AS ACC_ID_DELIVERY_ADDRESS "+
	 "FROM ACCOUNTS A "+
	 "LEFT JOIN ACCOUNTS A2 ON (A.ACC_ID_DELIVERY_ADDRESS = A2.ACC_ID) "+
	 "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) "+
	 "INNER JOIN CAT_TYPE_ACCOUNTS CTA ON (A.TAC_ID = CTA.TAC_ID) "+
	 "INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID) "+
	 "INNER JOIN CAT_INDUSTRIES CI ON (A.IND_ID = CI.IND_ID AND A.RTE_ID = CI.RTE_ID) "+
	 "INNER JOIN LOTS L ON(A.LOT_ID= L.LOT_ID) "+
	 "INNER JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID) "+
	 "INNER JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID) "+
	 "LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC ON (CCC.SUB_ID = L.SUB_ID AND CCC.SEC_ID = L.SEC_ID) "+
	 "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = CCC.SUB_ID AND CP.SEC_ID = CCC.SEC_ID AND CP.CCC_PERIOD = CCC.CCC_PERIOD) "+
	 "LEFT JOIN CAT_METERS CM ON (A.MET_ID = CM.MET_ID AND A.MBR_ID = CM.MBR_ID ) "+
	 "LEFT JOIN CAT_DIAMETER CD ON (CM.DMT_ID = CD.DMT_ID) "+
	 "LEFT JOIN CAT_CLASS_ACCOUNTS CCA ON (A.CAC_ID = CCA.CAC_ID) "+
	 "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) ";*/
        /* " DISTINCT "*/
        /*"DECODE(A2.ACC_DELIVERY_ADDRESS,NULL,(L.LOT_STREET || ' ' || L.LOT_STREET_NUM || ' ' || L.LOT_INT_NUM || ' ' || L.LOT_ZIP_CODE || ' ' || L.LOT_CITY || ' ' || L.LOT_ORIENT),A2.ACC_DELIVERY_ADDRESS) AS ACC_DELIVERY_ADDRESS, " + */
        /*"DECODE(A.ACC_ID_DELIVERY_ADDRESS,0,A.ACC_ID,A2.ACC_ID) AS ACC_ID_DELIVERY_ADDRESS "+*/
        /*"DECODE(A.ACC_ID_DELIVERY_ADDRESS,NULL,A.ACC_ID,A3.ACC_ID_DELIVERY_ADDRESS) AS ACC_ID_DELIVERY_ADDRESS " + */ //NO APLICA
        /*"LEFT JOIN ACCOUNTS A3 ON (A.ACC_ID_DELIVERY_ADDRESS = A3.ACC_ID_DELIVERY_ADDRESS) " + */ //NO APLICA
        "SELECT " + 
        "A.GRACE_DATE,A.GRACE_DATE_FINAL,A.MBR_ID,A.ACC_ID,A.ACC_STATUS,A.CAC_ID,CCA.CAC_DESCRIPTION,A.CLN_ID,CI.RTE_ID,CI.IND_ID,CR.RTE_DESCRIPTION,CI.IND_DESCRIPTION,(C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME) AS TITULAR,CCC.CCC_INVOICE,A.USER_ID, " + 
        "(L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE)|| ' ' || L.LOT_CITY || ' ' || L.LOT_ORIENT) AS DIRECCION, " + 
        "L.LOT_ID,(DECODE(LENGTH(SS.SUB_ID),1,'0'||SS.SUB_ID,SS.SUB_ID) || '-' || DECODE(LENGTH(S.SEC_ID),1,'0'||S.SEC_ID,S.SEC_ID) || '-' || L.LOT_BLOCK || '-' || L.LOT_LOT || '-' ||L.LOT_FRACTION) AS LOCALIZACION, " + 
        "CTA.TAC_ID,CTA.TAC_DESCRIPTION,CM.MET_ID,CD.DMT_ID,CD.DMT_DESCRIPTION,  " + 
        "L.LOT_CAT_NUM,L.RZN_ID,CRZ.RZN_ID,CRZ.RZN_NAME,(A.RTE_ID || '_' || A.IND_ID) AS RTE_IND, " + 
        "A2.ACC_DELIVERY_ADDRESS AS ACC_DELIVERY_ADDRESS, " + 
        "A.ACC_ID_DELIVERY_ADDRESS AS ACC_ID_DELIVERY_ADDRESS, " + 
        "TRUNC(MM.MIC_EXECUTION_DATE) AS FECHA_RETMED, C.CLN_EMAIL,A.ACC_INVOICE_DELIVERY, A.SBR_ID, CS.SELLO_ID  " +
        "FROM ACCOUNTS A " + 
        "LEFT JOIN ACCOUNTS A2 ON (A.ACC_ID_DELIVERY_ADDRESS = A2.ACC_ID) " + 
        "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "INNER JOIN CAT_TYPE_ACCOUNTS CTA ON (A.TAC_ID = CTA.TAC_ID) " + 
        "INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID) " + 
        "INNER JOIN CAT_INDUSTRIES CI ON (A.IND_ID = CI.IND_ID AND A.RTE_ID = CI.RTE_ID) " + 
        "INNER JOIN LOTS L ON(A.LOT_ID= L.LOT_ID) " + 
        "INNER JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID) " + 
        "INNER JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID) " + 
        "LEFT JOIN CAT_COMMERCIAL_CALENDAR CCC ON (CCC.SUB_ID = L.SUB_ID AND CCC.SEC_ID = L.SEC_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = CCC.SUB_ID AND CP.SEC_ID = CCC.SEC_ID AND CP.CCC_PERIOD = CCC.CCC_PERIOD) " + 
        "LEFT JOIN CAT_METERS CM ON (A.MET_ID = CM.MET_ID AND A.MBR_ID = CM.MBR_ID ) " + 
        "LEFT JOIN CAT_SELLOS CS ON (A.SELLO_ID = CS.SELLO_ID AND A.SBR_ID = CS.SBR_ID ) " +
        "INNER JOIN CAT_DIAMETER CD ON (CD.DMT_ID = A.ACC_DIAMETER) " + 
        "LEFT JOIN CAT_CLASS_ACCOUNTS CCA ON (A.CAC_ID = CCA.CAC_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID)\n ";

    /**Funcion que se encarga de tomar de la base de datos la informacion requerida para la busqueda de administración de cuentas
     * @param doFilter Es el objeto que contiene el filtrado con el que se realiza la busqueda
     * @param sOrder Es el objeto que contiene el orden en que se muestra la busqueda
     * @return regresa una lista de los elementos encontrados
     * @throws SQLException si algun dato es incorrecto, se manda una exepcion
     */
     
     public static final String WITH_LAST_MIC_INSTALLATION =
          "WITH LAST_MIC_INSTALLATION AS (\n" + 
          "    SELECT MAX (MIC_ID) AS MIC_ID, ACC_ID \n" + 
          "    FROM MICRO_MED\n" + 
          "    WHERE  1=1\n" + 
          "        AND JOB_ID = 7\n" + 
          "        AND MIC_STATUS LIKE 'TERMINADA'\n" + 
          "    GROUP BY ACC_ID )  \n";

    public static List getCuentaVOAdmonAcc(DataObject doFilter, 
                                           String sOrder) throws SQLException {
        String sql = VO_ACCOUNTS_SQL_ADMON_ACC;     
        List lRet = new ArrayList();
        LotesVO doTmp = (LotesVO)doFilter;        
        List microMed = MicromedicionDAO.selectDateORMT(doTmp.getAccId());
        HashMap hmRow;
        long micId = 0;
        HashMap hmFilter = do2hmFilterAdmonAcc(doFilter);       
        long tmedidor = doTmp.getTieneMedidor();
       
        if(microMed.size() > 0 ){
            if(doTmp.getAccId() != 0){
                hmRow = (HashMap)microMed.get(0);
                micId = new Double(String.valueOf((hmRow).get("MIC_ID"))).longValue();
                sql += " LEFT JOIN MICRO_MED MM ON (MM.MIC_ID = " + micId + ") ";
            }
        }else{
            if(doTmp.getAccId() != 0 || tmedidor == 2){
                sql += " LEFT JOIN MICRO_MED MM ON (MM.MIC_ID = NULL) ";
            }else{
                if(tmedidor == 1)
                    sql += " LEFT JOIN MICRO_MED MM ON (MM.ACC_ID = A.ACC_ID AND MM.MIC_ID IS NULL) ";
                else if (tmedidor == 0){
                   sql = WITH_LAST_MIC_INSTALLATION + sql;    
                   sql += "LEFT JOIN LAST_MIC_INSTALLATION  AX ON(AX.ACC_ID = A.ACC_ID)\n " +
                          "LEFT JOIN MICRO_MED MM ON (MM.MIC_ID = AX.MIC_ID) ";
                }
            }
        }
        
        
        long uPeriodo = doTmp.getUltimoPeriodo();
        if(uPeriodo == 1){
            sql += " INNER JOIN LECTURES LEC ON (LEC.ACC_ID = A.ACC_ID AND LEC.CCAL_ID LIKE CP.CCC_PERIOD) ";
        }else if(uPeriodo == 0){
            sql +=" LEFT JOIN LECTURES LEC ON (LEC.ACC_ID = A.ACC_ID AND LEC.CCAL_ID  LIKE CP.CCC_PERIOD) ";
        }
        
       sql+= " where 1=1 and ";
        if(tmedidor == 1){ 
            if(uPeriodo == 0){
                sql += " A.MET_ID NOT LIKE 0 and A.MBR_ID IS NOT NULL and LEC.LECT_LECTURE IS NULL and "; 
            }else{
                sql += " A.MET_ID NOT LIKE 0 and A.MBR_ID IS NOT NULL and ";  
            }           
        }else if (tmedidor == 0){
            if(uPeriodo == 0){
                sql += " A.MET_ID LIKE 0 and A.MBR_ID IS NULL and LEC.LECT_LECTURE IS NULL and "; 
            }else{
                sql += " A.MET_ID LIKE 0 and A.MBR_ID IS NULL and ";
            }
        }else{
            if(uPeriodo == 0){
                sql += " LEC.LECT_LECTURE IS NULL and "; 
            }
        }
        if(doTmp.getAccId() != 0){            
                sql += " \n --";        
        }else{
            if (tmedidor == 0)
                sql += " MM.JOB_ID = " + Constants.JOBID_RETIRA_MED + " and \n --";
            else{
                sql += " \n --";    
            }
        }
       
        for (Iterator i = 
             select(sql, hmFilter, sOrder, null, 
                    getMaxNumRegs(), new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    /**Es la funcion encargada de poner las clausulas where para realizar el filtrado
     * @param doFilter Es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un HashMap que se asigna al doFilter para hacer el filtrado
     */
    private static HashMap do2hmFilterAdmonAcc(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        LotesVO doTmp = (LotesVO)doFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("a.acc_id", new Long(doTmp.getAccId()));
        if (doTmp.getClnId() > 0)
            hmRet.put("c.cln_id", new Long(doTmp.getClnId()));
        if (doTmp.getAccStatus() != null)
            hmRet.put("a.acc_status", new String(doTmp.getAccStatus()));
        if (doTmp.getTacId() >= 0)
            hmRet.put("cta.tac_id", new Long(doTmp.getTacId()));
        if (doTmp.getCacId() >= 0)
            hmRet.put("a.cac_id", new Long(doTmp.getCacId()));
        if (doTmp.getRteId() > 0) {
            hmRet.put("a.rte_id", new Long(doTmp.getRteId()));
            if (doTmp.getIndId() >= 0)
                hmRet.put("a.ind_id", new Long(doTmp.getIndId()));
        }

        if (doTmp.getUserId() != null)
            hmRet.put("a.user_id", new String(doTmp.getUserId()));
        if (doTmp.getMetId() != null)
            hmRet.put("a.met_id", new String(doTmp.getMetId()));
        if (doTmp.getSelloId() != null)
            hmRet.put("a.sello_id", new String(doTmp.getSelloId()));
        if (doTmp.getAccDeliveryAddress() != null)
            hmRet.put("a.acc_delivery_address", 
                      new String(doTmp.getAccDeliveryAddress()));
        if (doTmp.getClnName() != null)
            hmRet.put("c.cln_name", new String(doTmp.getClnName()));
        if (doTmp.getClnLName1() != null)
            hmRet.put("c.cln_lname_1", new String(doTmp.getClnLName1()));
        if (doTmp.getClnLName2() != null)
            hmRet.put("c.cln_lname_2", new String(doTmp.getClnLName2()));
        if (doTmp.getClnRfc() != null)
            hmRet.put("c.cln_rfc", new String(doTmp.getClnRfc()));
        if (doTmp.getClnCurp() != null)
            hmRet.put("c.cln_curp", new String(doTmp.getClnCurp()));
        if (doTmp.getClnType() != null)
            hmRet.put("c.cln_type", new String(doTmp.getClnType()));

        if (doTmp.getLotId() > 0)
            hmRet.put("l.lot_id", new Long(doTmp.getLotId()));

        if (doTmp.getSubId() > 0)
            hmRet.put("l.sub_id", new Long(doTmp.getSubId()));
        if (doTmp.getSecId() > 0)
            hmRet.put("l.sec_id", new Long(doTmp.getSecId()));
        if (doTmp.getLotBlock() != null)
            hmRet.put("l.lot_block", doTmp.getLotBlock());
        if (doTmp.getLotLot() != null)
            hmRet.put("l.lot_lot", doTmp.getLotLot());
        if (doTmp.getLotFraction() != null)
            hmRet.put("l.lot_fraction", doTmp.getLotFraction());
        if (doTmp.getLotCircuitNum() > 0)
            hmRet.put("l.lot_circuit_num", new Long(doTmp.getLotCircuitNum()));
        if (doTmp.getLotStreet() != null)
            hmRet.put("l.lot_street", doTmp.getLotStreet());
        if (doTmp.getLotStreetNum() > 0)
            hmRet.put("l.lot_street_num", new Long(doTmp.getLotStreetNum()));
        if (doTmp.getLotCatNum() != null)
            hmRet.put("l.lot_cat_num", doTmp.getLotCatNum());
        if (doTmp.getRznId() >= 0)
            hmRet.put("l.rzn_id", new Long(doTmp.getRznId()));
        /*if (doTmp.getTieneMedidor() == 1)
            hmRet.put("a.met_id", "IS NOT NULL");
        if (doTmp.getTieneMedidor() == 0)
            hmRet.put("a.met_id", "NULL");*/
        return hmRet;
    }

    /**Función encargada de obtener la descripcion de la tarifa de acuerdo a su id
     * @param rteId es el id de la tarifa
     * @param sOrder es el orden en que se presentan los datos
     * @return regresa una lista con la información solicitada
     * @throws SQLException, si algún dato viene incorrecto se manda una exepción
     */
    public static List getTarifa(String rteId, 
                                 String sOrder) throws SQLException {
        HashMap hmTmp = new HashMap();
        hmTmp.put("CI.RTE_ID", rteId);
        return select("SELECT distinct to_char(CR.RTE_ID) RTE_ID, CR.RTE_DESCRIPTION FROM CAT_RATES CR INNER JOIN CAT_INDUSTRIES CI ON (CR.RTE_ID = CI.RTE_ID)", 
                      hmTmp, sOrder, null, new ConnectorVO());
    }


    private static final String UPDATE_GRACE_DATE = 
        "UPDATE ACCOUNTS SET GRACE_DATE=NULL, GRACE_DATE_FINAL=NULL WHERE ACC_ID=? ";


    /**Funcion encargada de actualizar el campo GRACE_DATE de la tabla de Accounts (lo pone vacio)
     * @param accId es la variable que sirve como filtro para la actualizacion
     * @return regresa iRet
     * @throws SQLException si algun dato viene incorrecto, se manda una exception
     */
    public static void UpdateGraceDate(long accId, 
                                       Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        DataAccessObject.executeUpdate(UPDATE_GRACE_DATE, lParams, conGlobal, 
                                       new ConnectorVO());

    }


    private static final String UPDATE_MET_MBR = 
        "UPDATE ACCOUNTS SET MET_ID=0,MBR_ID=NULL WHERE ACC_ID=? ";


    /**Funcion encargada de actualizar el campo MET_ID y MBR_ID de la tabla de Accounts (lo pone vacio)
     * @param accId es la variable que sirve como filtro para la actualizacion
     * @return regresa iRet
     * @throws SQLException si algun dato viene incorrecto, se manda una exception
     */
    public static int UpdateMetMbr(long accId, 
                                   Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        int iRet = 
            DataAccessObject.executeUpdate(UPDATE_MET_MBR, lParams, conGlobal, 
                                           new ConnectorVO());
        return iRet;

    }
    
    private static final String UPDATE_SELLO_SBR = 
        "UPDATE ACCOUNTS SET SELLO_ID=0,SBR_ID=NULL WHERE ACC_ID=? ";


    /**Funcion encargada de actualizar el campo SELLO_ID y SBR_ID de la tabla de Accounts (lo pone vacio)
     * @param accId es la variable que sirve como filtro para la actualizacion
     * @return regresa iRet
     * @throws SQLException si algun dato viene incorrecto, se manda una exception
     */
    public static int UpdateSelloSbr(long accId, 
                                   Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        int iRet = 
            DataAccessObject.executeUpdate(UPDATE_SELLO_SBR, lParams, conGlobal, 
                                           new ConnectorVO());
        return iRet;

    }

    ////
    private static final String UPDATE_ACC_ID_DELIVERY_ADDRESS_ADMON_ACCOUNTS = 
        "UPDATE ACCOUNTS SET ACC_ID_DELIVERY_ADDRESS=NULL WHERE ACC_ID=? ";

    public static int UpdateAccIdDeliveryAddressAdmonAccounts(long accId, 
                                                              Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        int iRet = 
            DataAccessObject.executeUpdate(UPDATE_ACC_ID_DELIVERY_ADDRESS_ADMON_ACCOUNTS, 
                                           lParams, conGlobal, 
                                           new ConnectorVO());
        return iRet;

    }
    ////


    private static final String GET_DELIVERY_ADDRESS = 
        "SELECT A2.ACC_DELIVERY_ADDRESS AS ACC_DELIVERY_ADDRESS " + 
        "FROM ACCOUNTS A " + 
        "LEFT JOIN ACCOUNTS A2 ON (A.ACC_ID_DELIVERY_ADDRESS = A2.ACC_ID) " + 
        "INNER JOIN LOTS L ON(A.LOT_ID= L.LOT_ID) WHERE A.ACC_ID = ? ";
    /* "SELECT " + "DECODE(A2.ACC_DELIVERY_ADDRESS,NULL,(L.LOT_STREET || ' ' || L.LOT_STREET_NUM || ' ' || L.LOT_INT_NUM || ' ' || L.LOT_ZIP_CODE || ' ' || L.LOT_CITY || ' ' || L.LOT_ORIENT),A2.ACC_DELIVERY_ADDRESS) AS ACC_DELIVERY_ADDRESS " +
		   "FROM ACCOUNTS A " +
		   "LEFT JOIN ACCOUNTS A2 ON (A.ACC_ID_DELIVERY_ADDRESS = A2.ACC_ID) " +
		   "INNER JOIN LOTS L ON(A.LOT_ID= L.LOT_ID) " + "WHERE A.ACC_ID = ? ";*/

    //"SELECT ACC_DELIVERY_ADDRESS FROM ACCOUNTS WHERE ACC_ID = ? ";


    /**Función encargada de obtener la dirección de entrega de una cuenta
     * @param accIdDeliveryAddress es el id de la dirección de entrega
     * @return regresa un String que tiene la dirección de entrega
     * @throws SQLException, si algún dati viene incorrecto se manda una exepción
     */
    public static String getDeliveryAddress(long accIdDeliveryAddress) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accIdDeliveryAddress));
        List lTmp = 
            DataAccessObject.select(GET_DELIVERY_ADDRESS, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("ACC_DELIVERY_ADDRESS");
        } else
            return null;
    }

    private static final String GET_LOT_ID =

        "SELECT LOT_ID FROM LOTS WHERE SUB_ID = ? AND SEC_ID = ? AND LOT_BLOCK = ? AND LOT_LOT = ? AND LOT_FRACTION = ?";

    /** Función encargada de obtener el lotId de un número de localización
     * @param subId es el subId del número de localización
     * @param secId es el secId del número de localización
     * @param lotBlock es el lotBlock del número de localización
     * @param lotLot es el lotLot del número de localización
     * @param lotFraction es el lotFraction del número de localización
     * @return regresa el lotId del número de localización
     * @throws SQLException, si algún dato viene incorrecto se manda una exepción
     */
    public static long getLotId(long subId, long secId, String lotBlock, String lotLot, 
                                String lotFraction) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(subId));
        lParams.add(new Long(secId));
        lParams.add(new String(lotBlock));
        lParams.add(new String(lotLot));
        lParams.add(new String(lotFraction));
        List lTmp = 
            DataAccessObject.select(GET_LOT_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("LOT_ID")).longValue();
        } else
            return 0;
    }


    private static final String GET_MAX_NUM_REGS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_NUM_REGS'";

    /**
     * Busca en la tabla de Parametros Generales el MAX_NUM_REGS
     * 
     * @return regresa el valor del MAX_NUM_REGS
     */
    public static

    int getMaxNumRegs() {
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

    private static final String GET_ACC_ID_IN_ROUTES = 
        "SELECT R1.ACC_ID,R1.ACC_ID_NEXT_ROUTE,R2.ACC_ID ACC_ID_1,R2.ACC_ID_NEXT_ROUTE ACC_ID_NEXT_ROUTE_1,R1.SUB_ID,R1.ROUTE_ID,R1.SUBROUTE_ID FROM ROUTES R1 " + 
        "INNER JOIN ROUTES R2 ON (R1.ACC_ID = R2.ACC_ID_NEXT_ROUTE) " + 
        "WHERE R1.ACC_ID = ? ";

    public static List getAccInRoutes(long accId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_ACC_ID_IN_ROUTES, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(RutasVO.buildFromVO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }

    private static final String DELETE_ROUTES_INICIO = 
        "DELETE FROM ROUTES WHERE ACC_ID IS NULL AND ACC_ID_NEXT_ROUTE = ? ";

    private static final String DELETE_ROUTES_FINAL = 
        "DELETE FROM ROUTES WHERE ACC_ID = ? AND ACC_ID_NEXT_ROUTE IS NULL ";

    private static final String DELETE_ROUTES_MEDIO = 
        "DELETE FROM ROUTES WHERE ACC_ID = ? AND ACC_ID_NEXT_ROUTE IS NOT NULL ";

    private static final String DELETE_ROUTES_INICIO_FINAL_1 = 
        "DELETE FROM ROUTES WHERE ACC_ID IS NULL AND ACC_ID_NEXT_ROUTE = ?";

    private static final String DELETE_ROUTES_INICIO_FINAL_2 = 
        "DELETE FROM ROUTES WHERE ACC_ID = ? AND ACC_ID_NEXT_ROUTE IS NULL ";

    private static final String UPDATE_ROUTES_INICIO = 
        "UPDATE ROUTES SET ACC_ID = NULL WHERE ACC_ID = ? AND ACC_ID_NEXT_ROUTE IS NOT NULL ";

    private static final String UPDATE_ROUTES_FINAL = 
        "UPDATE ROUTES SET ACC_ID_NEXT_ROUTE = NULL WHERE ACC_ID_NEXT_ROUTE = ? AND ACC_ID IS NOT NULL ";

    private static final String UPDATE_ROUTES_MEDIO = 
        "UPDATE ROUTES SET ACC_ID_NEXT_ROUTE = ? WHERE ACC_ID_NEXT_ROUTE = ? AND ACC_ID = ? ";

    private static final String UPDATE_ROUTES_RANGE = 
        "UPDATE ROUTES_RANGE SET RANGE = RANGE-1 WHERE SUB_ID = ? AND ROUTE_ID = ? AND SUBROUTE_ID = ?";


    public static void deleteUpdateRoutes(long accId, long accIdNextRoute, 
                                          long accId1, long accIdNextRoute1, 
                                          long subId, long routeId, 
                                          long subRouteId, long caso, 
                                          Connection con) throws SQLException {
        // para cualquiera de los casos se tiene que hacer un delete y un update, nada mas que para el 3er caso se tienen que hacer un par de consultas antes de 
        // realizar dichas operaciones...esta historia continuara mañana 
        List lParams = new ArrayList();
        long iRet = 0;
        if (caso == 1) {
            iRet = 0;
            lParams.add(new Long(accId));
            iRet += 
                    DataAccessObject.executeUpdate(DELETE_ROUTES_INICIO, lParams, 
                                                   con, 
                                                   new ConnectorVO()); //eliminamos en routes
            lParams = new ArrayList();
            lParams.add(new Long(accId));
            iRet += 
                    DataAccessObject.executeUpdate(UPDATE_ROUTES_INICIO, lParams, 
                                                   con, 
                                                   new ConnectorVO()); //actualizamos en routes
        } else {
            if (caso == 2) {
                iRet = 0;
                lParams = new ArrayList();
                lParams.add(new Long(accId));
                iRet += 
                        DataAccessObject.executeUpdate(DELETE_ROUTES_FINAL, lParams, 
                                                       con, 
                                                       new ConnectorVO()); //eliminamos en routes
                lParams = new ArrayList();
                lParams.add(new Long(accId));
                iRet += 
                        DataAccessObject.executeUpdate(UPDATE_ROUTES_FINAL, lParams, 
                                                       con, 
                                                       new ConnectorVO()); //actualizamos en routes
            } else {
                if (caso == 3) {
                    iRet = 0;
                    lParams = new ArrayList();
                    lParams.add(new Long(accId));
                    iRet += 
                            DataAccessObject.executeUpdate(DELETE_ROUTES_MEDIO, lParams, 
                                                           con, 
                                                           new ConnectorVO()); //eliminamos en routes
                    lParams = new ArrayList();
                    lParams.add(new Long(accIdNextRoute));
                    lParams.add(new Long(accId));
                    lParams.add(new Long(accId1));
                    iRet += 
                            DataAccessObject.executeUpdate(UPDATE_ROUTES_MEDIO, lParams, 
                                                           con, 
                                                           new ConnectorVO()); //actualizamos en routes
                } else {
                    if (caso == 
                        4) { //para este caso no tenemos la necesidad de actualizar después de eliminar
                        iRet = 0;
                        lParams = new ArrayList();
                        lParams.add(new Long(accId));
                        iRet += 
                                DataAccessObject.executeUpdate(DELETE_ROUTES_INICIO_FINAL_1, 
                                                               lParams, con, 
                                                               new ConnectorVO());
                        iRet += 
                                DataAccessObject.executeUpdate(DELETE_ROUTES_INICIO_FINAL_2, 
                                                               lParams, con, 
                                                               new ConnectorVO()); //eliminamos en routes los unicos registros que existen
                        if (iRet != 
                            2) //solamente para asegurarnos de que unicamente se hicieron 2 registros
                            throw new SQLException("ERROR DE ACTUALIZACION PARA CAMBIOS DE LOCALIZACION");
                    }
                }
            }
        }

        if (iRet == 2) {
            lParams = new ArrayList();
            lParams.add(new Long(subId));
            lParams.add(new Long(routeId));
            lParams.add(new Long(subRouteId));
            DataAccessObject.executeUpdate(UPDATE_ROUTES_RANGE, lParams, con, 
                                           new ConnectorVO()); //actualizamos en routes range si es que hay que tener que actualizar
        }


    }


                     public static List getCircuit(Connection con) throws SQLException 
                     {
                         List lRet = new ArrayList();
                         List lParams = new ArrayList();
                         lParams.add( Constants.ACTIV );
                        for (Iterator i = DataAccessObject.select(GET_CIRCUIT, lParams, con, new ConnectorVO()).iterator(); i.hasNext(); )
                        lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
                        return lRet;
                    }
                              
                   /* private static final String GET_CIRCUIT =
                    "SELECT CC.CIRCUIT_ID, CC.CIRCUIT_DESCRIPTION \n" + 
                    "FROM "+Constants.DO_SCHEMA+"."+"LOTS L \n" +
                    "INNER JOIN CAT_CIRCUIT CC ON (L.LOT_CIRCUIT_NUM = CC.CIRCUIT_ID) \n"+
                    "WHERE CC.CIRCUIT_STATUS = ? ";*/
                    
    private static final String GET_CIRCUIT =
    "SELECT CIRCUIT_ID, CIRCUIT_DESCRIPTION \n" + 
    "FROM CAT_CIRCUIT  \n" +
    "WHERE CIRCUIT_STATUS = ? ";

}

