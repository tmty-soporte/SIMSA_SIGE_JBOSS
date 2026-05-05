package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.CatClaseClientesDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatGirosVO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.CatTipoClientesDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.CatClaseClientesDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatRatesDAO;
import com.tecmty.db.dao.CatTipoClientesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.HistoriasAutomaticasMngr;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.struts.form.AreaComercialReportForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class AreaComercialReportAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(AreaComercialReportAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";

        FormBase forma = (FormBase)form;
        AreaComercialReportForm acForm = (AreaComercialReportForm)forma;
        UserSession user = getUser(request);
        Connection con = null;
        HttpSession session = request.getSession();
        if ("self.find".equals(forma.getAxn())) {

            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                //String sTmp = FacturacionMngr.EmisionCaratulaFacturacion(cfForm.getSubsistema(),cfForm.getSector(),cfForm.getPeriodo(),user,con);

                long seq = 0;
                String sTmp = "";
                long lTmp = 0;
                if ((sTmp = acForm.getManzanaInicial()) != null && 
                    sTmp.length() != 0) {
                    lTmp = acForm.getManzanaInicial().length();
                    if (lTmp == 1)
                        sTmp = "00" + sTmp;
                    if (lTmp == 2)
                        sTmp = "0" + sTmp;
                    acForm.setManzanaInicial(sTmp);
                }

                if ((sTmp = acForm.getManzanaFinal()) != null && 
                    sTmp.length() != 0) {
                    lTmp = acForm.getManzanaFinal().length();
                    if (lTmp == 1)
                        sTmp = "00" + sTmp;
                    if (lTmp == 2)
                        sTmp = "0" + sTmp;
                    acForm.setManzanaFinal(sTmp);
                }
                if (" ".equals(acForm.getMedidor()))
                    acForm.setMedidor("-1");

                sTmp = getCampos(sTmp, "USER_ID=", user.getUserId());
                sTmp += getCampos(sTmp, "P_COL=", acForm.getColonia());
                sTmp += getCampos(sTmp, "P_C_C=", acForm.getClaseCuenta());
                sTmp += getCampos(sTmp, "P_T_C=", acForm.getTipoCuenta());
                /*if (acForm.getTipoCuenta().equals(Long.toString(Constants.TIPO_CUENTA_EMPLEADO)))
                    sTmp += 
                            getCampos(sTmp, "P_T_EM=", acForm.getTipoEmpleado());*/
                sTmp += getCampos(sTmp, "P_SUB=", acForm.getSubsistema());
                sTmp += 
                        getCampos(sTmp, "P_SEC=", acForm.getSector()); //P_SECTOR
                sTmp += 
                        getCampos(sTmp, "P_M_INI=", acForm.getManzanaInicial());
                sTmp += getCampos(sTmp, "P_M_FIN=", acForm.getManzanaFinal());
                sTmp += 
                        getCampos(sTmp, "P_M_AD_INI=", acForm.getMesesAdeudoInicial());
                sTmp += 
                        getCampos(sTmp, "P_M_AD_FIN=", acForm.getMesesAdeudoFinal());
                sTmp += getCampos(sTmp, "P_A_MED=", acForm.getAnomalia());
                sTmp += getCampos(sTmp, "P_TAR=", acForm.getTarifa());
                if (!"-1".equals(acForm.getTarifa())) {
                    if (!"-1".equals(acForm.getGiro()) && 
                        acForm.getGiro() != null) {
                        String giro = acForm.getGiro();
                        String giroAux[];
                        giroAux = giro.split("_");
                        giro = giroAux[1];
                        sTmp += getCampos(sTmp, "P_G=", giro);
                    }
                }
                sTmp += getCampos(sTmp, "P_MED=", acForm.getMedidor());
                sTmp += 
                        getCampos(sTmp, "P_C_HID=", acForm.getCicuitoHidraulico());
                sTmp += getCampos(sTmp, "P_D_TMA=", acForm.getDiametro());
                sTmp += 
                        getCampos(sTmp, "P_C_INI=", acForm.getConsumoInicial());
                sTmp += getCampos(sTmp, "P_C_FIN=", acForm.getConsumoFinal());
                sTmp += 
                        getCampos(sTmp, "P_I_T_INI=", acForm.getImporteInicial());
                sTmp += 
                        getCampos(sTmp, "P_I_T_FIN=", acForm.getImporteFinal());

                log.debug("sTmp " + sTmp);
                List lParam = new ArrayList();
                seq = getReportsSeq(con);
                lParam.add(new Long(seq));
                lParam.add(new String(sTmp));

                DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, 
                                               con, new ConnectorVO());

                if (acForm.getPdf().equals("2")){
                ReportCaller rc = new ReportCaller("REP30_GEN_AREA_COMERCIAL.rdf", "CACHE", "", "SPREADSHEET", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                
                request.setAttribute(FORWARD_RET,
                                     rc.runReport(seq));
                }
                if (acForm.getPdf().equals("1")){
                ReportCaller rc = new ReportCaller("REP30_GEN_AREA_COMERCIAL.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                
                request.setAttribute(FORWARD_RET,
                                     rc.runReport(seq));
                }
                sRet = null;
                con.commit();

            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }

    private static String getCampos(String anterior, String Campo, 
                                    String parametro) {
        log.debug("parametro " + parametro);
        String parametroCompleto = "";
        if (parametro == null)
            return parametroCompleto;
        if (parametro.equals("") || parametro.equals("-1")) {
            return parametroCompleto;
        }
        if (!anterior.equals(""))
            parametroCompleto = "&" + Campo + parametro;
        if (anterior.equals(""))
            parametroCompleto = Campo + parametro;
        return parametroCompleto;
    }

    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    private static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {

        super.setCombos(sesion, request, form);
        try {
            /*if (sesion.getAttribute("areacomer.COLONIA") == null) {
	        CatResidentialZoneDO doOrder = new CatResidentialZoneDO();
	        doOrder.setRznName("");
	        List lTmp =
	    CatResidentialZoneDAO.select((CatResidentialZoneDO)null, doOrder, null);
	        CatResidentialZoneDO dotmp = new CatResidentialZoneDO();
	        dotmp.setRznId(-1);
	        dotmp.setRznName("");
	        lTmp.add(0, dotmp);
	        sesion.setAttribute("areacomer.COLONIA", (Object)lTmp);
	    }*/

            if (sesion.getAttribute("areacomer.COLONIA") == null) {
                sesion.setAttribute("areacomer.COLONIA", 
                                    (Object)HistoriasAutomaticasMngr.getRznName());
            }

            if (sesion.getAttribute("areacomer.CLASECUENTA") == null) {
                CatClaseClientesDO doOrder = new CatClaseClientesDO();
                doOrder.setCacDescription("");
                List lTmp = 
                    CatClaseClientesDAO.select((CatClaseClientesDO)null, 
                                               doOrder, null);
                CatClaseClientesDO dotmp = new CatClaseClientesDO();
                dotmp.setCacId(-1);
                dotmp.setCacDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("areacomer.CLASECUENTA", (Object)lTmp);
            }

            if (sesion.getAttribute("areacomer.TIPOCUENTA") == null) {
                CatTipoClientesDO doOrder = new CatTipoClientesDO();
                doOrder.setTacDescription("");
                List lTmp = 
                    CatTipoClientesDAO.select((CatTipoClientesDO)null, doOrder, 
                                              null);
                CatTipoClientesDO dotmp = new CatTipoClientesDO();
                dotmp.setTacId(-1);
                dotmp.setTacDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("areacomer.TIPOCUENTA", (Object)lTmp);
            }

            if (sesion.getAttribute("areacomer.TIPOEMPLEADO") == null) {
                List lTmp = AclaracionesMngr.getTipoEmpleado();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("areacomer.TIPOEMPLEADO", (Object)lTmp);
            }

            if (sesion.getAttribute("areacomer.ANOMALIA") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmId(0);
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setModId(MicromedicionMngr.buildFilterForFindModulo());
                List lTmp = 
                    CatAnomaliasDAO.select((CatAnomaliasDO)doTmp, doOrder, 
                                           null);
                doTmp.setAnmId(-1);
                doTmp.setAnmDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("areacomer.ANOMALIA", (Object)lTmp);
            }

            if (sesion.getAttribute("areacomer.TARIFA") == null) {
                CatRatesDO doOrder = new CatRatesDO();
                doOrder.setRteDescription("");
                List lTmp = 
                    CatRatesDAO.select((CatRatesDO)null, doOrder, null);
                CatRatesDO dotmp = new CatRatesDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("areacomer.TARIFA", (Object)lTmp);
            }

            sesion.setAttribute("areacomer.GIROEDICION", null);
            if (sesion.getAttribute("areacomer.GIROEDICION") == null) {
                AreaComercialReportForm forma = (AreaComercialReportForm)form;
                List lTmp = CatGirosDAO.getGiroEdicion(forma.getTarifa());
                CatGirosVO dotmp = new CatGirosVO();
                dotmp.setRteInd("-1");
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("areacomer.GIROEDICION", (Object)lTmp);
            }

            if (sesion.getAttribute("areacomer.MEDIDOR") == null) {
                sesion.setAttribute("areacomer.MEDIDOR", 
                                    (Object)Constants.getEstadosTSINO());
            }

            if (sesion.getAttribute("areacomer.DIAMETRO") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                doOrder.setDmtDescription("");
                List lTmp = 
                    CatDiameterDAO.select((CatDiameterDO)null, doOrder, null);
                CatDiameterDO dotmp = new CatDiameterDO();
                dotmp.setDmtId(-1);
                dotmp.setDmtDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("areacomer.DIAMETRO", (Object)lTmp);
            }

            if (sesion.getAttribute("subsistema.AREACOMER") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistema.AREACOMER", (Object)lTmp);
            }

            if (sesion.getAttribute("sectores.AREACOMER") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectores.AREACOMER", (Object)lTmp);
            }

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}
