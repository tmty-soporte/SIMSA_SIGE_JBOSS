package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.MetersDO;
import com.tecmty.db.bean.MetersVO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.MetersDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.MedidoresForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class MedidoresAction extends ActionBase {
    private static Log log = LogFactory.getLog(MedidoresAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * guardar.capturas:   Se lleva a cabo la actualización del estatus del Medidor, es decir, pasa de modo Captura a 
     * Almacén, que es el estatus final de un medidor que acaba de ser dado de alta. Se realiza 
     * primero la busqueda de todos los medidores con estatus en Captura para ser procesada esa 
     * lista y posteriormente actualizada.
     * insertar.masivo:    Se lleva a cabo una inserción masiva de medidores en modo Captura. Esto se lleva a cabo 
     * mediante un rango que ingresa el capturista de medidores, despúes una función es quien se 
     * encarga de insertar los medidores con el Id correspondiente.
     * borrar.capturas:    Se lleva a cabo el borrado de los medidores elegidos para su eliminación. Solamente son
     * candidatos a eliminación medidores con estatus Captura.
     * buscar.masivo:      Se lleva a cabo una busqueda de medidores con estatus Captura en un rango ingresado por el 
     * capturista. Muestra todos los medidores que esten en el rango ingresado. 
     * 
     * find:               Entra una lista llamada regs en donde contiene los datos a desplegar en la pantalla. Dicha
     * lista ha sido llenada peviamente según la acción realizada. Finalmente preparara el Pager.
     * 
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginación de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepción en caso de un error en la lógica
     * @throws ServletException lanza excepción en caso de un error en la lógica
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        MedidoresForm formaJsp = (MedidoresForm)form;
        List regs = null;
        if (pager != null) {
            pager.setPager(null);
        }
        if ("guardar.capturas".equals(forma.getAxn())) { // Guarda los medidores Capturados
            regs = find(buildFilterForFindCaptura(), null);
            if (regs.size() == 0)
                request.setAttribute("datosEnCaptura", "OK");
            else {
                try {
                    update(buildRowForGuardarCapturas(), 
                           buildFilterForUpdate(forma, request), null);
                    forma.reset(mapping, request);
                    regs = find(buildFilterForFindCaptura(), null);
                } catch (SCAException e) {
                    request.setAttribute("datosEnCaptura", "OK");
                }
                sRet = "find";
            }
        } else if ("insertar.masivo".equals(forma.getAxn())) { // Inserta Medidorres Masivamente
            try {
                Connection con = null;
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                try {
                    insert(buildRowsForInsert(forma, request), con);
                    forma.reset(mapping, request);
                    con.commit();
                    regs = find(buildFilterForFindCaptura(), null);
                } catch (Exception e) {
                    log.debug("<<<<<< ERROR MEDIDORES : " + e.getMessage());
                    con.rollback();
                    if (formaJsp.getInicialId().length() == 
                        formaJsp.getFinalId().length() || 
                        (formaJsp.getInicialId().length() != 
                         formaJsp.getFinalId().length() && 
                         formaJsp.getFinalId().equals("")))
                        regs = 
find(buildFilterForFindValidaCaptura(forma), null);
                    else
                        regs = 
find(buildFilterForFindMasivoValidaCaptura(forma));
                    request.setAttribute("llaveDuplicada", "OK");
                } finally {
                    if (con != null)
                        con.close();
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "find";
        } else if ("borrar.capturas".equals(forma.getAxn())) { // elimina los registros especificados
            deleteMany(buildRowsForDelete(forma, request), null);
            forma.reset(mapping, request);
            regs = find(buildFilterForFindCaptura(), null);
            sRet = "find";
        } else if ("buscar.masivo".equals(forma.getAxn())) {
            regs = find(buildFilterForFindMasivo(forma));
            forma.reset(mapping, request);
            sRet = "find";
        }
        if ("find".equals(sRet)) {
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            if (request.getAttribute("llaveDuplicada") != null)
                pager.setPageSize(regs.size());
            else
                pager.setPageSize(pgSize);
            sRet = "success";
            forma.setAxn("find");
        }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = MetersDAO.insert((MetersDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int insert(List doList, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                MetersDO doRow = new MetersDO();
                doRow = (MetersDO)it.next();
                iRet = MetersDAO.insert((MetersDO)doRow, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**
     * Fucncion que lleva a cabo el cambio de estatus de un medidor: de modo Captura a modo Almacen. Esto es cuendo el 
     * medidor se da de alta definitivamente y ya no podra ser borrado por el sistema.
     * 
     * @param doList lista que contiene los medidores a ser Actualizados
     * @param conGlobal tipo de conexión a usar
     * @return regresa numero identificador
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected int guardaCapturas(List doList, 
                                 Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                MetersDO doRow = new MetersDO();
                MetersDO doFilter = (MetersDO)it.next();
                doRow.setMtsId(1);
                iRet = MetersDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = MetersDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
MetersDAO.update((MetersDO)doRow, (MetersDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)MetersDAO.select((MetersDO)doFilter, (MetersDO)null, 
                                                 conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        lRet = MetersDAO.selectMetersVO((MetersVO)doFilter, "met_id");
        return lRet;
    }

    protected List find(List doList) throws SCAException {
        List lRet = new ArrayList();
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                MetersDO doFilter = (MetersDO)it.next();
                lRet.addAll(MetersDAO.getMetersVO((MetersVO)doFilter, "met_id"));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        MedidoresForm forma = (MedidoresForm)form;
        MetersDO doRow = new MetersDO();
        String sTmp = null;
        String prefijoId = "";
        String sufijoId = "";
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        if ((sTmp = forma.getPrefijoId4e()) != null && sTmp.length() != 0)
            prefijoId = sTmp;
        if ((sTmp = forma.getSufijoId4e()) != null && sTmp.length() != 0)
            sufijoId = sTmp;
        if ((sTmp = forma.getInicialId()) != null && sTmp.length() != 0)
            doRow.setMetId(prefijoId + sTmp + sufijoId);
        if ((sTmp = forma.getMbrId4e()) != null)
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId4e()) != null)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMetInvoice4e()) != null && sTmp.length() != 0)
            doRow.setMetInvoice(sTmp);
        doRow.setMtsId(0);
        if ((sTmp = forma.getMetPO4e()) != null)
            doRow.setMetPO(Long.parseLong(sTmp));
        if ((sTmp = forma.getMetInvoiceDate4e()) != null && 
            sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setMetInvoiceDate(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        doRow.setMetCreatedDate(dNow);
        doRow.setMetComments("");
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setMetCapMax(Long.parseLong(forma.getMaxTope()));
        return doRow;
    }

    /**
     * Función que lleba a cabo la contrucción de VARIOS medidores. El número de medidores que serán construidos sera
     * según el rango ingresado por el capturista, que debe contener un numero inicial y otro final, y cada uno de los
     * medidores tendrán los mismos atributos en común, con excepción del Id.
     * 
     * @param form contiene a la accion para saber que hacer
     * @param request Request que estamos procesando
     * @return regresa lista con los elementos a procesar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected List buildRowsForInsert(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        MedidoresForm forma = (MedidoresForm)form;
        List lRet = new ArrayList();
        String sTmp = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        String prefijoId = "";
        String sufijoId = "";
        if ((sTmp = forma.getPrefijoId4e()) != null && sTmp.length() != 0)
            prefijoId = sTmp;
        if ((sTmp = forma.getSufijoId4e()) != null && sTmp.length() != 0)
            sufijoId = sTmp;
        long finalIds;
        long inicialIds = Long.parseLong(forma.getInicialId());
        if (forma.getFinalId().equals(""))
            finalIds = inicialIds;
        else
            finalIds = Long.parseLong(forma.getFinalId());
        for (long r = inicialIds; r <= finalIds; r++) {
            MetersDO doRow = new MetersDO();
            String cad = "";
            String sr = String.valueOf(r);
            for (int i = 0; i < forma.getInicialId().length() - sr.length(); i++)
                cad += "0";
            cad += r;
            //Se concatena el prefijo y sufijo al Id numérico
            doRow.setMetId( prefijoId + cad + sufijoId);
            if ((sTmp = forma.getMbrId4e()) != null)
                doRow.setMbrId(Long.parseLong(sTmp));
            if ((sTmp = forma.getDmtId4e()) != null)
                doRow.setDmtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMtypId4e()) != null)
                doRow.setMtypId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoice4e()) != null && sTmp.length() != 0)
                doRow.setMetInvoice(sTmp);
            doRow.setMtsId(Constants.MET_STATUS_CAPTURA);
            if ((sTmp = forma.getMetPO4e()) != null)
                doRow.setMetPO(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoiceDate4e()) != null && 
                sTmp.length() != 0) {
                try {
                    Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                    doRow.setMetInvoiceDate(fdateComp);
                } catch (ParseException e) {
                    throw new SCAException(e);
                }
            }
            doRow.setMetCreatedDate(dNow);
            doRow.setMetComments("");
            doRow.setLastUpdateDateTime(dNow);
            doRow.setLastUpdateUser(user.getUserId());
            doRow.setMetCapMax(Long.parseLong(forma.getMaxTope()));
            lRet.add(doRow);
        }
        return lRet;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            MetersDO doFilter = new MetersDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        MedidoresForm forma = (MedidoresForm)form;
        MetersDO doRow = new MetersDO();
        String sTmp = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        String prefijoId = "";
        String sufijoId = "";
        if ((sTmp = forma.getPrefijoId4e()) != null && sTmp.length() != 0)
            prefijoId = sTmp;
        if ((sTmp = forma.getSufijoId4e()) != null && sTmp.length() != 0)
            sufijoId = sTmp;
        if ((sTmp = forma.getMetId4e()) != null && sTmp.length() != 0)
            doRow.setMetId(prefijoId + sTmp + sufijoId);
        if ((sTmp = forma.getMbrId4e()) != null)
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId4e()) != null)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMetInvoice4e()) != null && sTmp.length() != 0)
            doRow.setMetInvoice(sTmp);
        if ((sTmp = forma.getMtsId4e()) != null)
            doRow.setMtsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMetPO4e()) != null)
            doRow.setMetPO(Long.parseLong(sTmp));
        if ((sTmp = forma.getMetInvoiceDate()) != null && sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setMetInvoiceDate(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getMetComments()) != null && sTmp.length() != 0)
            doRow.setMetComments(sTmp);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        return doRow;
    }

    /**
     * Función que lleva a cabo la contrucción del Atributo que será actualizado
     * 
     * @return regresa el atributo a ser procesado
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected DataObject buildRowForGuardarCapturas() throws SCAException {
        MetersDO doRow = new MetersDO();
        doRow.setMtsId(Constants.MET_STATUS_ALMACEN);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        MetersDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new MetersDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }


    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        MetersDO doRow = new MetersDO();
        doRow.setMtsId(Constants.MET_STATUS_CAPTURA);
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        MetersDO doRow = (MetersDO)sourceDO;
        MedidoresForm forma = (MedidoresForm)form;
        forma.setMbrId4e("" + doRow.getMbrId());
        forma.setDmtId4e("" + doRow.getDmtId());
        forma.setMtypId4e("" + doRow.getMtypId());
        forma.setMetInvoiceDate4e("" + doRow.getMetInvoiceDate());
        forma.setMetComments4e(doRow.getMetComments());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        try {
            if (sesion.getAttribute("diametrosInsert.DMTID") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                CatDiameterDO doFilter = new CatDiameterDO();
                doOrder.setDmtValue(0);
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);
                CatDiameterDO dotmp = new CatDiameterDO();
                dotmp.setDmtId(-1);
                dotmp.setDmtDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("diametrosInsert.DMTID", (Object)lTmp);
            }
            if (sesion.getAttribute("marcasInsert.MBRID") == null) {
                CatMetersBrandsDO doOrder = new CatMetersBrandsDO();
                CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
                doOrder.setMbrDescription("");
                doFilter.setMbrStatus(Constants.ACTIV);
                List lTmp = CatMetersBrandDAO.select(doFilter, doOrder, null);
                CatMetersBrandsDO dotmp = new CatMetersBrandsDO();
                dotmp.setMbrId(-1);
                dotmp.setMbrDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("marcasInsert.MBRID", (Object)lTmp);
            }
            if (sesion.getAttribute("tiposInsert.MTYPID") == null) {
                CatMeterTypesDO doOrder = new CatMeterTypesDO();
                CatMeterTypesDO doFilter = new CatMeterTypesDO();
                doOrder.setMtypDescription("");
                //doFilter.setMtypStatus(Constants.ACTIV);
                List lTmp = CatMeterTypesDAO.select(doFilter, doOrder, null);
                CatMeterTypesDO dotmp = new CatMeterTypesDO();
                dotmp.setMtypId(-1);
                dotmp.setMtypDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tiposInsert.MTYPID", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        MedidoresForm forma = (MedidoresForm)form;
        MetersVO doRow = new MetersVO();
        String sTmp = null;
        String prefijoId = "";
        String sufijoId = "";
        doRow.setInicialId("");
        doRow.setFinalId("");
        doRow.setMetInvoice("");
        if ((sTmp = forma.getPrefijoId4e()) != null && sTmp.length() != 0)
            prefijoId = sTmp;
        if ((sTmp = forma.getSufijoId4e()) != null && sTmp.length() != 0)
            sufijoId = sTmp;
        if ((sTmp = forma.getInicialId()) != null && sTmp.length() != 0)
            doRow.setInicialId(prefijoId + sTmp + sufijoId);
        if ((sTmp = forma.getFinalId()) != null && sTmp.length() != 0)
            doRow.setFinalId(prefijoId + sTmp + sufijoId);
        if ((sTmp = forma.getMbrId4e()) != null)
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId4e()) != null)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMetInvoice4e()) != null && sTmp.length() != 0)
            doRow.setMetInvoice(sTmp);
        if ((sTmp = forma.getMetPO4e()) != null && !sTmp.equals(""))
            doRow.setMetPO(Long.parseLong(sTmp));
        if ((sTmp = forma.getMetInvoiceDate4e()) != null && 
            sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setMetInvoiceDate(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        doRow.setMtsId(Constants.MET_STATUS_CAPTURA);
        return doRow;
    }

    /**
     * Se lleva a cabo la contrucción de los Filtros que serán utilizados para la busqueda masiva de Medidores con 
     * estatus Captura. El número de filtros sera segpun el rango que ingreso el capturista.
     * 
     * @param form contiene los atributos de la forma a ser procesados  
     * @return regresa lista de Medidores a ser buscados
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected List buildFilterForFindMasivo(FormBase form) throws SCAException {
        MedidoresForm forma = (MedidoresForm)form;
        List lRet = new ArrayList();
        long finalIds = Long.parseLong(forma.getFinalId());
        long inicialIds = Long.parseLong(forma.getInicialId());
        String sTmp = null;
        String prefijoId = "";
        String sufijoId = "";
        if ((sTmp = forma.getPrefijoId4e()) != null && sTmp.length() != 0)
            prefijoId = sTmp;
        if ((sTmp = forma.getSufijoId4e()) != null && sTmp.length() != 0)
            sufijoId = sTmp;
        for (long r = inicialIds; r <= finalIds; r++) {
            MetersVO doRow = new MetersVO();
            sTmp = null;
            doRow.setMetInvoice("");
            String cad = "";
            String sr = String.valueOf(r);
            for (int i = 0; i < forma.getInicialId().length() - sr.length(); i++)
                cad += "0";
            cad += r;
            // Se concatena el prefijo y sufijo al Id numérico
            doRow.setMetId(prefijoId + cad + sufijoId);
            if ((sTmp = forma.getMbrId4e()) != null)
                doRow.setMbrId(Long.parseLong(sTmp));
            if ((sTmp = forma.getDmtId4e()) != null)
                doRow.setDmtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMtypId4e()) != null)
                doRow.setMtypId(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoice4e()) != null && sTmp.length() != 0)
                doRow.setMetInvoice(sTmp);
            if ((sTmp = forma.getMetPO4e()) != null && !sTmp.equals(""))
                doRow.setMetPO(Long.parseLong(sTmp));
            if ((sTmp = forma.getMetInvoiceDate4e()) != null && 
                sTmp.length() != 0) {
                try {
                    Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                    doRow.setMetInvoiceDate(fdateComp);
                } catch (ParseException e) {
                    throw new SCAException(e);
                }
            }
            doRow.setMtsId(Constants.MET_STATUS_CAPTURA);
            lRet.add(doRow);
        }
        return lRet;
    }

    /**
     * Función que lleva  acabo la construcción del filtro para buscar todos los medidores con estatus Captura
     * 
     * @return regresa Objeto filtro para la busqueda
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected DataObject buildFilterForFindCaptura() throws SCAException {
        MetersVO doRow = new MetersVO();
        doRow.setInicialId("");
        doRow.setFinalId("");
        doRow.setMetInvoice("");
        doRow.setMbrId(-1);
        doRow.setDmtId(-1);
        doRow.setMtypId(-1);
        doRow.setMetPO(Constants.DEFAULT_0);
        doRow.setMetInvoiceDate(null);
        doRow.setMtsId(Constants.MET_STATUS_CAPTURA);
        return doRow;
    }

    /**
     * Función que lleva a acabo la construcción del filtro para buscar un medidor antes de que sea insertado en modo
     * captura.
     * 
     * @param form contiene los atributos de la forma a ser procesados
     * @return regresa Objeto filtro para la busqueda
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected DataObject buildFilterForFindValidaCaptura(FormBase form) throws SCAException {
        MetersVO doRow = new MetersVO();
        MedidoresForm forma = (MedidoresForm)form;
        String sTmp = null;
        String prefijoId = "";
        String sufijoId = "";
        doRow.setFinalId("");
        if ((sTmp = forma.getPrefijoId4e()) != null && sTmp.length() != 0)
            prefijoId = sTmp;
        if ((sTmp = forma.getSufijoId4e()) != null && sTmp.length() != 0)
            sufijoId = sTmp;
        if ((sTmp = forma.getInicialId()) != null && sTmp.length() != 0)
            doRow.setInicialId(prefijoId + sTmp + sufijoId);
        if ((sTmp = forma.getFinalId()) != null && sTmp.length() != 0)
            doRow.setFinalId(prefijoId + sTmp + sufijoId);
        doRow.setMetInvoice("");
        if ((sTmp = forma.getMbrId4e()) != null)
            doRow.setMbrId(Long.parseLong(sTmp));
        doRow.setDmtId(-1);
        doRow.setMtypId(-1);
        doRow.setMetPO(Constants.DEFAULT_0);
        doRow.setMetInvoiceDate(null);
        doRow.setMtsId(-1);
        return doRow;
    }

    /**
     * Función que lleva a acabo la construcción de VARIOS filtros para buscar medidores antes de que sean insertados 
     * en modo captura. El número de capturas sera según el rango ingresado por el capturista.
     * 
     * @param form contiene los atributos de la forma a ser procesados
     * @return regresa Objeto filtro para la busqueda
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected List buildFilterForFindMasivoValidaCaptura(FormBase form) throws SCAException {

        MedidoresForm forma = (MedidoresForm)form;
        List lRet = new ArrayList();
        long finalIds = Long.parseLong(forma.getFinalId());
        long inicialIds = Long.parseLong(forma.getInicialId());
        String sTmp = null;
        String prefijoId = "";
        String sufijoId = "";
        if ((sTmp = forma.getPrefijoId4e()) != null && sTmp.length() > 0)
            prefijoId = sTmp;
        if ((sTmp = forma.getSufijoId4e()) != null && sTmp.length() > 0)
            sufijoId = sTmp;
        for (long r = inicialIds; r <= finalIds; r++) {
            MetersVO doRow = new MetersVO();
            sTmp = null;
            //Se concatena el prefijo y sufijo al Id numerico
            doRow.setMetId( prefijoId + String.valueOf(r) + sufijoId);
            doRow.setMetInvoice("");
            if ((sTmp = forma.getMbrId4e()) != null)
                doRow.setMbrId(Long.parseLong(sTmp));
            doRow.setDmtId(-1);
            doRow.setMtypId(-1);
            doRow.setMetPO(Constants.DEFAULT_0);
            doRow.setMetInvoiceDate(null);
            doRow.setMtsId(-1);
            lRet.add(doRow);
        }
        return lRet;
    }
}
