package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCommercialCalendarDO;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatRangesDO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.dao.CatCommercialCalendarDAO;
import com.tecmty.db.dao.CatConceptPriceDAO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.CatRatesDAO;
import com.tecmty.struts.form.CatPrecioConceptoForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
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


/**
 * duplica: Este axn sirve para que en el momento de que se realiza la duplicacion
 *  abre un pop up
 * 
 * periodocorrecto: En este axn se verifica si los periodos son correctos y en el
 * caso del periodo base es correcto
 * 
 * guardarduplicacion: Aqui es donde se guarda la duplicacion es decir se hace la 
 * insercion del periodo y tarifa en la cual se quiere generar la duplicacion
 * 
 * Cancelar: Aquí este axn sirve para cerrar el popup de la duplicacion
 * 
 * GuardarEdicion: Este Axn sirve para guardar la edicion directa del precio es decir,
 * cuando se editan diferentes precios en la pantalla .
 * 
 * busqueda: En este axn se obtienen los datos a desplegar en el grid.
 */
public class CatPrecioConceptoAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatPrecioConceptoAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {

        boolean paginacion = false;
        long limpiaRangoInicial = 0;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        String sRet = "success";
        
        List regs = new ArrayList();
        CatPrecioConceptoForm formas = (CatPrecioConceptoForm)form;
        FormBase forma = (FormBase)form;
        try {
            if("periodosAnt".equals(forma.getAxn())){
                List lTmp = new ArrayList();
                if( sesion.getAttribute("guardar") != null){
                    sesion.removeAttribute("guardar");
                }
                lTmp = CatConceptPriceDAO.getPeriodosAnteriores(formas.getPeriodo4e());
                lTmp.add(0,new ComboBean("-1",""));
                sesion.setAttribute("periodosAnt.periodos",(Object)lTmp);
                request.setAttribute("muestraCombosMesPeriodo","muestraCombos");
                sRet = "duplica";
                if(lTmp.size()  > 1 && formas.getPeriodo24e() != null && !formas.getPeriodo24e().equals("-1")){
                    forma.setAxn("buscaTarifas");
                }
            }
            if ("buscaTarifas".equals(forma.getAxn())) {
                 List lTmp = CatConceptPriceDAO.getTarifasPeriodo(formas.getPeriodo24e());
                 CatRatesDO doTmp = new CatRatesDO();
                 doTmp.setRteId(-1);
                 doTmp.setRteDescription("");
                 lTmp.add(0,doTmp);
                 sesion.setAttribute("catprecioconcepto.tarifasdinamicas", (Object)lTmp);
                 request.setAttribute("muestraComboTarifas","muestraCombos");
                sRet = "duplica";
                if(lTmp.size()  > 1 && formas.getPeriodo24e() != null && !formas.getPeriodo24e().equals("-1") && formas.getRteId4e() != null && !formas.getRteId4e().equals("-1")){
                    forma.setAxn("buscaConceptos");
                }
            }
            if("buscaConceptos".equals(forma.getAxn())){
                List lPeriodoAnt = CatConceptPriceDAO.getConceptos(formas.getPeriodo24e(),Long.parseLong(formas.getRteId4e()));
                List lPeriodo = CatConceptPriceDAO.getConceptos(formas.getPeriodo4e(),Long.parseLong(formas.getRteId4e()));
                List lFaltantes = new ArrayList();
                    for(int i = 0;i < lPeriodoAnt.size();i++){
                        long idAnt = ((CatConceptsDO)lPeriodoAnt.get(i)).getConId();
                        boolean ok = true;
                        for(int j = 0;j < lPeriodo.size();j++){
                            long id = ((CatConceptsDO)lPeriodo.get(j)).getConId();
                            if(idAnt == id){
                                ok = false;
                            }
                        }
                        if(ok){
                            lFaltantes.add(lPeriodoAnt.get(i));
                        }
                    }
                if(lFaltantes.size() == 0){
                    request.setAttribute("conceptosFaltantes","Los precios de los conceptos del "+formas.getPeriodo24e()+" ya se encuentran cargados en "+formas.getPeriodo4e());
                }else{
                    if(lPeriodo.size() == 0){
                        request.setAttribute("conceptosFaltantes","Se cargaran los precios de "+lFaltantes.size()+" conceptos de "+formas.getPeriodo24e()+" a "+formas.getPeriodo4e());
                    }else{
                        request.setAttribute("conceptosFaltantes","Existen "+lPeriodo.size()+" conceptos con precio cargados en "+formas.getPeriodo4e()+". Se cargaran los precios de otros "+lFaltantes.size()+" conceptos de "+formas.getPeriodo24e());
                    }
                    
                    sesion.setAttribute("guardar",(Object)lFaltantes);
                }
                request.setAttribute("muestraComboTarifas","muestraCombos");
                sRet = "duplica";
            }
            if("buscaTipoConcepto".equals(forma.getAxn())){
                request.setAttribute("buscaRangos","");
                CatConceptsDO doCon = new CatConceptsDO();
                doCon.setConId(Long.parseLong(formas.getConId4Alta()));
                List lCon = CatConceptsDAO.select(doCon,(CatConceptsDO)null,null);
                long billingBlockFlag = 0;
                if(lCon.size() > 0){
                    request.setAttribute("TIPO_CONCEPTO",Long.toString(((CatConceptsDO)lCon.get(0)).getConType()));
                    billingBlockFlag = ((CatConceptsDO)lCon.get(0)).getBillingBlockFlag();
                }
                long rteBillingType = CatConceptPriceDAO.getBillingTypeRte( formas.getRteId4Alta() );
                long concepto = Long.parseLong(formas.getConId4Alta());//Long.parseLong(request.getParameter("concepto").toString());
                List lTmp = CatConceptPriceDAO.getRangos(concepto,Constants.ACTIV,Constants.RANGO_UNICO_CAT_RANGES, billingBlockFlag, rteBillingType);
                List lCombo = new ArrayList();
                for(Iterator i =lTmp.iterator();i.hasNext();){
                    CatRangesDO doTmp = (CatRangesDO)(CatRangesDO.buildFromDO((HashMap)i.next()));
                    lCombo.add((Object)doTmp);
                }
                request.setAttribute("rango.inicial", (Object)lCombo);
                limpiaRangoInicial=1;
                
                forma.setAxn("altaPrecioConcepto");
                sRet = "altaPrecioConcepto";
            }
        }catch (SQLException e) {
                log.error(e.getMessage());
        }
        if ("duplica".equals(forma.getAxn())) {
            sRet = "duplica";
        }
        if ("guardaPrecioConcepto".equals(forma.getAxn())) {
            sRet = "altaPrecioConcepto";
            forma.setAxn("altaPrecioConcepto");
            try {
                CatConceptPriceDAO.insertar4PrecioConcepto(getConceptPriceDO(formas),null);
                request.setAttribute("insercionSatisfactoria","");
            }catch(SQLException e){
                if (e.getMessage().indexOf("ORA-00001") != -1) {
                    request.setAttribute("errorInsercion","El precio para el concepto,tarifa, rango y periodo seleccionados ya existe.");
                    formas.setRteId4Alta("-1");
                    formas.setConId4Alta("-1");
                } else {
                throw new SCAException(e);
                }
            }
        }
        if ("altaPrecioConcepto".equals(forma.getAxn())) {
                try{
                    List tarifaTmp = CatConceptPriceDAO.getTarifas(Constants.ACTIV);
                    List conceptoTmp =CatConceptPriceDAO.getConceptos(Constants.ACTIV,Constants.CON_TYPE_CHARGING_2,Constants.CON_TYPE_CHARGING_3);
                    List rangoTmp = new ArrayList();
                    CatRatesDO rteTmp = new CatRatesDO();
                    rteTmp.setRteId(-1);
                    rteTmp.setRteDescription("");
                    tarifaTmp.add(0,rteTmp);
                    request.setAttribute("tarifas.tarifas",(Object)tarifaTmp);
                    CatConceptsDO conTmp = new CatConceptsDO();
                    conTmp.setConId(-1);
                    conTmp.setConDescription("");
                    conceptoTmp.add(0,conTmp);
                    request.setAttribute("conceptos.conceptos", (Object)conceptoTmp);
                    if(limpiaRangoInicial==0){
                        rangoTmp =CatConceptPriceDAO.getRangoInicial();
                        request.setAttribute("rango.inicial", (Object)rangoTmp);
                        formas.setConId4Alta("-1");
                        formas.setRteId4Alta("-1");
                    }
                    }catch(SQLException e){
                           log.error(e.getMessage());
                           throw new SCAException(e);
                    }
                    sRet = "altaPrecioConcepto";
        }
        if ("periodocorrecto".equals(forma.getAxn())) {
            try {
                if (CatConceptPriceDAO.getPeriodoExistente(formas.getPeriodo24e(), 
                                                           Long.parseLong(formas.getRteId4e()))) //verifica si el periodo base existe
                    forma.setAxn("guardarduplicacion");
                else {
                    request.setAttribute("periodoincorrecto", 
                                         Constants.ERROR_INCREMENTO_TARFIFA);
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "success";
        }
        if ("guardarduplicacion".equals(forma.getAxn())) {
            try {
                Connection con = null;
                try {
                    con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, 
                          Constants.DRIVER); //aqui hace la insercion del nuevo periodo
                    List lTmp = (List)sesion.getAttribute("guardar");
                    CatConceptPriceDAO.insertar4dupliclacion(formas.getPorciento4e(), 
                                                             formas.getPeriodo4e(), 
                                                             formas.getRteId4e(), 
                                                             formas.getPeriodo24e(), 
                                                             lTmp,
                                                             con);
                    con.commit();

                } catch (SQLException e) {
                    sesion.setAttribute("error", "ok");
                    log.error(e.getMessage());
                    con.rollback();
                } finally {
                    if (con != null)
                        con.close();
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "success";
        }
        if ("Cancelar".equals(forma.getAxn())) {
            sRet = "success";
        }
        if ("GuardarEdicion".equals(forma.getAxn())) {
            Connection con;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);

                List lPrecios = new ArrayList();
                List lFiltro = new ArrayList();

                try {
                    getValues(lPrecios, lFiltro, formas, 
                              request); //Obtiene las listas del grid
                    for (Iterator it = lPrecios.iterator(), iter = 
                         lFiltro.iterator(); it.hasNext(); ) {
                        CatConceptPriceDO doRow = (CatConceptPriceDO)it.next();
                        CatConceptPriceDO doFilter = 
                            (CatConceptPriceDO)iter.next();
                        CatConceptPriceDAO.update(doRow, doFilter, con);
                    }
                    con.commit();
                } catch (SQLException e) {
                    sesion.setAttribute("error", "ok");
                    log.error(e.getMessage());
                    con.rollback();
                } finally {
                    if (con != null)
                        con.close();
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            forma.setAxn("busqueda");
        }

        if ("busqueda".equals(forma.getAxn())) {
            try {
                List lTmp = 
                    CatConceptPriceDAO.getObtenerPrecioConcepto(formas.getCccPeriod(), 
                                                                Long.parseLong(formas.getRteId()), 
                                                                Long.parseLong(formas.getConId()));
                regs = lTmp;
                paginacion = true;
                if (lTmp.size() != 0)
                    request.setAttribute("listaconcepto", (Object)lTmp);
            } catch (SQLException e) {
                e.getMessage();
            }
            sRet = "success";

        }

        if ("find".equals(sRet)) {
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }

        if (paginacion) {
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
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
            iRet = 
CatConceptPriceDAO.insert((CatConceptPriceDO)doRow, conGlobal);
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
CatConceptPriceDAO.update((CatConceptPriceDO)doRow, (CatConceptPriceDO)doFilter, 
                          conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatConceptPriceDO doRow = new CatConceptPriceDO();
                CatConceptPriceDO doFilter = (CatConceptPriceDO)it.next();
                iRet = CatConceptPriceDAO.update(doRow, doFilter, conGlobal);
            }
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
                    (DataObject)CatConceptPriceDAO.select((CatConceptPriceDO)doFilter, 
                                                          (CatConceptPriceDO)null, 
                                                          conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            CatConceptPriceDO doOrder = new CatConceptPriceDO();
            lRet = 
CatConceptPriceDAO.select((CatConceptPriceDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatPrecioConceptoForm forma = (CatPrecioConceptoForm)form;
        CatConceptPriceDO doRow = new CatConceptPriceDO();

        String sTmp = null;
        if ((sTmp = forma.getCcpPrice4e()) != null && sTmp.length() != 0)
            doRow.setCcpPrice(Math.rint(Double.parseDouble(sTmp) * 100) / 100);
        if ((sTmp = forma.getCcpPercentTax14e()) != null && sTmp.length() != 0)
            doRow.setCcpPercentTax1(Long.parseLong(sTmp));
        if ((sTmp = forma.getCcpPercentTax24e()) != null && sTmp.length() != 0)
            doRow.setCcpPercentTax2(Long.parseLong(sTmp));
        if ((sTmp = forma.getCcpPercentTax34e()) != null && sTmp.length() != 0)
            doRow.setCcpPercentTax3(Long.parseLong(sTmp));
        return doRow;

    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatConceptPriceDO doFilter = new CatConceptPriceDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        CatConceptPriceDO doRow = new CatConceptPriceDO();
        CatPrecioConceptoForm forma = (CatPrecioConceptoForm)form;
        String sTmp = null;
        if (doRow != null) {
            if ((sTmp = forma.getCcpPrice4e()) != null && sTmp.length() != 0)
                doRow.setCcpPrice(doRow.getCcpPrice());
        }
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatPrecioConceptoForm forma = (CatPrecioConceptoForm)form;
        CatConceptPriceDO doRow = new CatConceptPriceDO();

        String sTmp = null;
        if ((sTmp = forma.getCcpPrice4e()) != null && sTmp.length() != 0)
            doRow.setCcpPrice(Math.rint(Double.parseDouble(sTmp) * 100) / 100);
        if ((sTmp = forma.getCcpPercentTax14e()) != null && sTmp.length() != 0)
            doRow.setCcpPercentTax1(Double.parseDouble(sTmp));
        if ((sTmp = forma.getCcpPercentTax24e()) != null && sTmp.length() != 0)
            doRow.setCcpPercentTax2(Double.parseDouble(sTmp));
        if ((sTmp = forma.getCcpPercentTax34e()) != null && sTmp.length() != 0)
            doRow.setCcpPercentTax3(Double.parseDouble(sTmp));
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatConceptPriceDO doRow = new CatConceptPriceDO();
        doRow.getPk();
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }


    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("catprecioconcepto.tarifa") == null) {
                CatRatesDO doOrder = new CatRatesDO();
                CatRatesDO doFilter = new CatRatesDO();
                doOrder.setRteDescription(Constants.ACTIVO); //Para que se ordene por orden alfabetico ya que ACTIVO contiene a "A"
                doFilter.setRteStatus(Constants.ACTIV); //Solo los activos
                doOrder.setRteId(Constants.TARIFA_ORDEN); //para ordenar por tarifa
                List lTmp = CatRatesDAO.select(doFilter, doOrder, null);
                CatRatesDO doTmp = new CatRatesDO();
                doTmp.setRteId(-1);
                doTmp.setRteDescription("");
                lTmp.add(0,doTmp);
                sesion.setAttribute("catprecioconcepto.tarifa", (Object)lTmp);
            }
            if (sesion.getAttribute("catprecioconcepto.tarifasdinamicas") == null) {
                List lTmp = new ArrayList();
                CatRatesDO doTmp = new CatRatesDO();
                doTmp.setRteId(-1);
                doTmp.setRteDescription("");
                lTmp.add(0,doTmp);
                sesion.setAttribute("catprecioconcepto.tarifasdinamicas", (Object)lTmp);
            }
            if (sesion.getAttribute("catprecioconcepto.concepto") == null) {
                CatConceptsDO doOrder = new CatConceptsDO();
                CatConceptsDO doFilter = new CatConceptsDO();
                doOrder.setConDescription(Constants.ACTIVO); //Para que se ordene por orden alfabetico ya que ACTIVO contiene a "A"
                doFilter.setConStatus(Constants.ACTIV); //Solo los activos
                List lTmp = CatConceptsDAO.select(doFilter, doOrder, null);
                CatConceptsDO doTmp = new CatConceptsDO();
                doTmp.setConId(-1);
                doTmp.setConDescription("");
                lTmp.add(0,doTmp);
                sesion.setAttribute("catprecioconcepto.concepto", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("catprecioconcepto.cccPeriods") == null) {
                List lPeriods = CatCommercialCalendarDAO.getAllPeriods();
                List lTmp = new ArrayList();
                for(int i =0; i < lPeriods.size();i++){
                        String periodo = ((CatCommercialCalendarDO)lPeriods.get(i)).getCccPeriod();
                        ComboBean cbTmp = new ComboBean(periodo,periodo);
                        lTmp.add(cbTmp);
                }
                if(lPeriods.size() == 0){
                    ComboBean cb = new ComboBean("","");
                    lTmp.add(cb);
                }
                sesion.setAttribute("catprecioconcepto.cccPeriods", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("catprecioconcepto.cccPeriods4e") == null) {
                List lPeriods = CatCommercialCalendarDAO.getAllPeriods();
                List lTmp = new ArrayList();
                for(int i =0; i < lPeriods.size();i++){
                        String periodo = ((CatCommercialCalendarDO)lPeriods.get(i)).getCccPeriod();
                        ComboBean cbTmp = new ComboBean(periodo,periodo);
                        lTmp.add(cbTmp);
                }
                ComboBean cb = new ComboBean("-1","");
                lTmp.add(0,cb);
                sesion.setAttribute("catprecioconcepto.cccPeriods4e", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("periodo.meses") == null) {
                sesion.setAttribute("periodo.meses", 
                                    (Object)Constants.getComboMeses());
            }
            if (sesion.getAttribute("periodosAnt.periodos") == null) {
                List lTmp = new ArrayList();
                lTmp.add(new ComboBean("-1",""));
                sesion.setAttribute("periodosAnt.periodos",(Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatPrecioConceptoForm forma = (CatPrecioConceptoForm)form;
        CatConceptPriceDO doRow = new CatConceptPriceDO();

        String sTmp = null;
        if ((sTmp = forma.getCccPeriod()) != null && sTmp.length() != 0)
            doRow.setCccPeriod(sTmp);
        if ((sTmp = forma.getRteId()) != null && sTmp.length() != 0)
            doRow.setRteId(Long.parseLong(sTmp));
        return doRow;
    }


    private void getValues(List lPrecios, List lFilter, 
                           CatPrecioConceptoForm formas, 
                           HttpServletRequest request) throws SQLException {

        for (Enumeration en = request.getParameterNames(); 
             en.hasMoreElements(); ) {
            String sTemp = 
                en.nextElement().toString(); //se obtiene elemento por elemento de la forma
            long lRango = 0;
            if (sTemp.startsWith("precio_")) { //aqui filtra solo por los parametros que comienzan con precio_
                String rango = (sTemp.replaceFirst("precio_", ""));
                lRango = Long.parseLong(rango);
                CatConceptPriceDO ccpFilter = 
                    new CatConceptPriceDO(); //aqui se definen los 4 filtros
                ccpFilter.setCccPeriod(formas.getCccPeriod());
                ccpFilter.setRteId(Long.parseLong(formas.getRteId()));
                ccpFilter.setConId(Long.parseLong(formas.getConId()));
                ccpFilter.setRanId(lRango);
                lFilter.add(ccpFilter);
                CatConceptPriceDO ccpRow = 
                    new CatConceptPriceDO(); //DAtos a obtener
                ccpRow.setCcpPrice(Double.parseDouble(request.getParameter(sTemp)));
                ccpRow.setCcpPercentTax1(Double.parseDouble(request.getParameter(sTemp.replaceFirst("precio_", "tax1_"))));
                ccpRow.setCcpPercentTax2(Double.parseDouble(request.getParameter(sTemp.replaceFirst("precio_", "tax2_"))));
                ccpRow.setCcpPercentTax3(Double.parseDouble(request.getParameter(sTemp.replaceFirst("precio_", "tax3_"))));
                //Banderas
                String sValBand = "";
                //Si el tipo de concepto es 0
                if( request.getParameter(sTemp.replaceFirst("precio_", "conType_")).equals("0") ){
                    //Bandera de Precio
                    sValBand = request.getParameter(sTemp.replaceFirst("precio_", "modPrecio_"));
                    if(sValBand == null)
                        ccpRow.setCcpFlagPrice(0);
                    else
                        ccpRow.setCcpFlagPrice(1);
                    //Bandera de Cantidad
                    sValBand = request.getParameter(sTemp.replaceFirst("precio_", "modCantidad_"));
                    if(sValBand == null)
                        ccpRow.setCcpFlagQuantity(0);
                    else
                        ccpRow.setCcpFlagQuantity(1);
                    //Bandera de Plazo
                    sValBand = request.getParameter(sTemp.replaceFirst("precio_", "modPlazo_"));
                    if(sValBand == null)
                        ccpRow.setCcpFlagTerm(0);
                    else
                        ccpRow.setCcpFlagTerm(1);
                }
                else{
                    //Bandera de Minimo
                    sValBand = request.getParameter(sTemp.replaceFirst("precio_", "precMinimo_"));
                    if(sValBand == null)
                        ccpRow.setCcpFlagMinimum(0);
                    else
                        ccpRow.setCcpFlagMinimum(1); 
                }
                lPrecios.add(ccpRow);
            }
        }
    }
    
    protected CatConceptPriceDO getConceptPriceDO(CatPrecioConceptoForm formas){
            CatConceptPriceDO doTmp = new CatConceptPriceDO();
            String sTmp = null;
            if ((sTmp = formas.getConId4Alta()) != null && sTmp.length() != 0)
               doTmp.setConId(Long.parseLong(formas.getConId4Alta()));
            if ((sTmp = formas.getRanId4Alta()) != null && sTmp.length() != 0)
               doTmp.setRanId(Long.parseLong(formas.getRanId4Alta()));
            if ((sTmp = formas.getPeriodo4Alta()) != null && sTmp.length() != 0)
               doTmp.setCccPeriod(formas.getPeriodo4Alta());
            if ((sTmp = formas.getRteId4Alta()) != null && sTmp.length() != 0)
               doTmp.setRteId(Long.parseLong(formas.getRteId4Alta()));
            if ((sTmp = formas.getModPlazo4Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpFlagTerm(Long.parseLong(formas.getModPlazo4Alta()));
            if ((sTmp = formas.getModPrecio4Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpFlagPrice(Long.parseLong(formas.getModPrecio4Alta()));
            if ((sTmp = formas.getModCantidad4Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpFlagQuantity(Long.parseLong(formas.getModCantidad4Alta()));
            if ((sTmp = formas.getImpuesto4Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpPercentTax1(Double.parseDouble(formas.getImpuesto4Alta()));
            if ((sTmp = formas.getImpuesto24Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpPercentTax2(Double.parseDouble(formas.getImpuesto24Alta()));
            if ((sTmp = formas.getImpuesto34Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpPercentTax3(Double.parseDouble(formas.getImpuesto34Alta()));
            if ((sTmp = formas.getPrecioMin4Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpFlagMinimum(Long.parseLong(formas.getPrecioMin4Alta()));
            if ((sTmp = formas.getPrecio4Alta()) != null && sTmp.length() != 0)
               doTmp.setCcpPrice(Double.parseDouble(formas.getPrecio4Alta()));
            doTmp.setCcpFlagDiscount(Constants.FLAG_DESCUENTOS);
            doTmp.setCcpTerm(Constants.FLAG_PLAZOS);
         return doTmp;
        }
}
