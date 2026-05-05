package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.CatSectorxResidentialZoneDO;
import com.tecmty.db.bean.CatSectorxResidentialZoneVO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatSectorxResidentialZoneDAO;
import com.tecmty.struts.form.CatColoniasForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatColoniasAction extends ActionBase {

    private static Log log = LogFactory.getLog(CatColoniasAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        List regs = null;

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        CatColoniasForm formaCol = (CatColoniasForm)form;


        /**Metodo que genera las asignaciones de subsistema y sector una colonia nueva* */

        if ("guardar.asignacion".equals(forma.getAxn())) {
            try {
                HttpSession sesion = request.getSession();

                /**Obtenemos el id de la colonia,
   *Enviamos los parametros al metodo que realizara la asignación,
   *Y regresa a la busqueda */

                String sTmp = sesion.getAttribute("obtieneRznId").toString();
                asignarSxS(buildRowsForInsertSxS(forma, request), Long.parseLong(sTmp), null);
                deleteManySxS(buildRowsForDeleteSxS(forma, request), null);
                regs = find(buildFilterForFind(forma,request),null);
                sRet = "find";
            } catch (SCAException e) {
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                log.error("Error al insertar los datos en SECTOR_X_RESIDENTIAL_ZONE", e);
            }
        }
        if ("asignar.popup".equals(forma.getAxn())) {
            HashMap pk = new HashMap();
            String rznId = formaCol.getRznId4e();
            // la cadena tiene la siguiente estructura: {llave1=valor1, llave2=valor2, llave3=valor3}
            // primero le quitamos las llaves
            String sTmp = rznId.substring(1, rznId.length() - 1);
            // luego lo dividimos en un arreglo del tipo [llave1=valor1] [llave2=valor2] [llave3=valor3]
            String[] aTmp = sTmp.split(", ");
            for (int i = 0; i < aTmp.length; i++) {
                // para cada llave=valor lo dividimos en llave y valor y los ponemos en el hashmap
                String[] aTmp1 = aTmp[i].split("=");
                pk.put(aTmp1[0], aTmp1[1]);
            }

            try {
                obtieneSectorResidentialZone(Long.parseLong(((String)pk.get("RZN_ID"))),forma,request);
            } catch (SCAException e) {
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                log.error("Error al obtener los datos de SECTOR_X_RESIDENTIAL_ZONE", 
                          e);
            }
            sRet = "aSec";
        }
        if("editaColonia".equals(forma.getAxn())){
            try {
                DataObject doTmp = edit(buildRowForEdit(forma, request), null);
                form.reset(mapping, request);
                do2form4edit(doTmp, forma);
                obtieneSectorResidentialZone(((CatResidentialZoneDO)doTmp).getRznId(),forma,request);
                forma.setAxn("update");
            }
            catch (SCAException e) {
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
                sRet = "editRow";
        }
        if("agregaColonia".equals(forma.getAxn())){
            try {
                obtieneSectorResidentialZone(-1,forma,request);
                forma.reset(mapping, request);
                forma.setAxn("insert");
            }
            catch (SCAException e) {
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
                sRet = "editRow";
        }
        if ("insertColonia".equals(forma.getAxn())) {
                    Connection con = null;
                    boolean error = false;
                    String message = "";
                    try {
                        con = 
                        DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                               Constants.PASSWORD, 
                                               Constants.DATASOURCE_NAME, 
                                               Constants.DATA_SOURCE_CONNECTION, 
                                               Constants.DRIVER);
                        CatResidentialZoneDO doRow = (CatResidentialZoneDO)buildRowForInsert(forma, request);
                        doRow.setRznId(CatResidentialZoneDAO.getSecuenciaResidentialZone(con));
                        insert(doRow, con);
                        asignarSxS(buildRowsForInsertSxS(forma, request), doRow.getRznId(), con);
                        deleteManySxS(buildRowsForDeleteSxS(forma, request), con);
                        con.commit();
                        regs = find(buildFilterForFind(forma,request),null);
                    } catch (SCAException e) {
                        if(con != null){
                           try {
                               con.rollback(); 
                           }
                           catch (SQLException ex) {
                               error = true;
                               message = ex.getMessage();
                           }
                        }
                        error = true;
                        message = e.getMessage();
                    }  catch (SQLException e) {
                        if(con != null){
                           try {
                               con.rollback(); 
                           }
                           catch (SQLException ex) {
                               error = true;
                               message = ex.getMessage();
                           }
                        }
                        error = true;
                        message = e.getMessage();
                    } finally{
                        if(con != null){
                           try {
                               con.close(); 
                           }
                           catch (SQLException e) {
                               error = true;
                               message = e.getMessage();
                           }
                        }
                        if(error){
                            log.error(message);
                            ActionErrors aes = getErrors(request);
                            aes.add("errorBD", new ActionMessage("BD.error"));
                            saveErrors(request, aes);
                        }
                    }
            sRet = "find";

        }
        if ("updateColonia".equals(forma.getAxn())) {
                    Connection con = null;
                    boolean error = false;
                    String message = "";
                    try {
                        con = 
                        DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                               Constants.PASSWORD, 
                                               Constants.DATASOURCE_NAME, 
                                               Constants.DATA_SOURCE_CONNECTION, 
                                               Constants.DRIVER);
                        update(buildRowForUpdate(forma, request), buildFilterForUpdate(forma, request), null);
                        HttpSession sesion = request.getSession();
                        String sTmp = sesion.getAttribute("obtieneRznId").toString();
                        asignarSxS(buildRowsForInsertSxS(forma, request), Long.parseLong(sTmp), null);
                        deleteManySxS(buildRowsForDeleteSxS(forma, request), null);
                        con.commit();
                        regs = find(buildFilterForFind(forma,request),null);
                    } catch (SCAException e) {
                        if(con != null){
                           try {
                               con.rollback(); 
                           }
                           catch (SQLException ex) {
                               error = true;
                               message = ex.getMessage();
                           }
                        }
                        error = true;
                        message = e.getMessage();
                    }  catch (SQLException e) {
                        if(con != null){
                           try {
                               con.rollback(); 
                           }
                           catch (SQLException ex) {
                               error = true;
                               message = ex.getMessage();
                           }
                        }
                        error = true;
                        message = e.getMessage();
                    } finally{
                        if(con != null){
                           try {
                               con.close(); 
                           }
                           catch (SQLException e) {
                               error = true;
                               message = e.getMessage();
                           }
                        }
                        if(error){
                            log.error(message);
                            ActionErrors aes = getErrors(request);
                            aes.add("errorBD", new ActionMessage("BD.error"));
                            saveErrors(request, aes);
                        }
                    }
            sRet = "find";

        }
        /** Metodo para regresar a la busqueda*/
        if ("find".equals(sRet)) {
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }


    protected void do2form4edit(DataObject sourceDO, FormBase form) {

        CatResidentialZoneDO doRow = (CatResidentialZoneDO)sourceDO;
        CatColoniasForm forma = (CatColoniasForm)form;
        forma.setRznId4e(Long.toString(doRow.getRznId()));
        forma.setRznName4e(doRow.getRznName());
        forma.setRznCardinal4e(doRow.getRznCardinal());
        forma.setRznZipCode4e(doRow.getRznZipCode());
        forma.setRznStatus4e(doRow.getRznStatus());
        try {
            forma.setRznTypeDescription4e(CatResidentialZoneDAO.getTipoColoniaCadena(doRow.getRznTypeId()));
        } catch (SQLException e) {
            e.getMessage();
        }

    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)CatResidentialZoneDAO.select((CatResidentialZoneDO)doFilter, 
                                                             (CatResidentialZoneDO)null, 
                                                             conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatResidentialZoneDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatResidentialZoneDO();
            try {

                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatResidentialZoneDAO.insert((CatResidentialZoneDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }


    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatColoniasForm forma = (CatColoniasForm)form;
        CatResidentialZoneDO doRow = new CatResidentialZoneDO();
        try {
            String sTmp = null;

            doRow.setRznStatus(Constants.ACTIV);
            if ((sTmp = forma.getRznName4e()) != null)
                doRow.setRznName(sTmp);
            if ((sTmp = forma.getRznCardinal4e()) != null && 
                sTmp.length() != 0)
                doRow.setRznCardinal(sTmp);
            if ((sTmp = forma.getRznZipCode4e()) != null && sTmp.length() != 0)
                doRow.setRznZipCode(sTmp);
            if ((sTmp = forma.getRznTypeDescription4e()) != null && 
                sTmp.length() != 0)
                doRow.setRznTypeId(CatResidentialZoneDAO.getTipoColoniaNumero(sTmp));
        } catch (SQLException e) {
            e.getMessage();
        }
        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatResidentialZoneDAO.update((CatResidentialZoneDO)doRow, (CatResidentialZoneDO)doFilter, 
                             conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatColoniasForm forma = (CatColoniasForm)form;
        CatResidentialZoneDO doRow = new CatResidentialZoneDO();
        try {
            String sTmp = null;
            if ((sTmp = forma.getRznId4e()) != null && sTmp.length() != 0)
                doRow.setRznId(Long.parseLong(sTmp));
            if ((sTmp = forma.getRznName4e()) != null && sTmp.length() != 0)
                doRow.setRznName(sTmp);
            if ((sTmp = forma.getRznCardinal4e()) != null && 
                sTmp.length() != 0)
                doRow.setRznCardinal(sTmp);
            if ((sTmp = forma.getRznStatus4e()) != null && sTmp.length() != 0)
                doRow.setRznStatus(sTmp);
            if ((sTmp = forma.getRznZipCode4e()) != null && sTmp.length() != 0)
                doRow.setRznZipCode(sTmp);
            if ((sTmp = forma.getRznTypeId4e()) != null && sTmp.length() != 0)
                doRow.setRznTypeId(CatResidentialZoneDAO.getTipoColoniaNumero(sTmp));
        } catch (SQLException e) {
            e.getMessage();
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        CatResidentialZoneDO doRow = new CatResidentialZoneDO();
        CatColoniasForm forma = (CatColoniasForm)form;
        doRow.setRznId(Long.parseLong(forma.getRznId4e()));
        return doRow;
    }


    // Eliminar o deshabilitar

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatResidentialZoneVO doRow = new CatResidentialZoneVO();
                CatResidentialZoneVO doFilter = 
                    (CatResidentialZoneVO)it.next();
                doRow.setRznStatus(Constants.INACTIV);
                iRet = 
CatResidentialZoneDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatResidentialZoneVO doFilter = new CatResidentialZoneVO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            //doFilter.setClnId(Long.parseLong(ids[i])); Esta linea se omitió
            lRet.add(doFilter);
        }
        return lRet;
    }

    //Eliminar SxS

    private static int deleteManySxS(List doList, 
                                     Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatSectorxResidentialZoneDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected List buildRowsForDeleteSxS(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        HttpSession sesion = request.getSession();
        String[] iTmp = (String[])sesion.getAttribute("cbIdTmp");
        String[] jTmp = form.getCbId();
        String[] ids = new String[iTmp.length];
        int pos = 0;
        for (int i = 0; i < iTmp.length; i++) {
            int iguales = 0;
            for (int j = 0; j < jTmp.length; j++) {
                if (jTmp[j].toString().equals(iTmp[i].toString())) {
                    iguales++;
                }
            }
            if (iguales == 0) {
                ids[pos] = iTmp[i];
                pos++;
            }
        }
        for (int i = 0; i < pos; i++) {
            CatSectorxResidentialZoneDO doFilter = 
                new CatSectorxResidentialZoneDO();
            if(ids[i] != null){
                try {
                 String sTmp = ids[i].toString();
                 sTmp = "{RZN_ID=" + sesion.getAttribute("obtieneRznId").toString() +  ", " + sTmp.substring(1,sTmp.length());
                 doFilter.buildPk(sTmp);
                
                } catch (ArrayIndexOutOfBoundsException e) {
                     throw new SCAException("NO_ROW_SELECTED");
                }
                lRet.add(doFilter);
            }
        }
        return lRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        List lRet = null;
        try {
            lRet = 
CatResidentialZoneDAO.getColoniasVO(doFilter, "A.RZN_NAME, A.RZN_CARDINAL, A.RZN_ZIP_CODE,A.RZN_STATUS,CRZT.RZN_TYPE_DESCRIPTION,CRZT.RZN_TYPE_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatResidentialZoneVO voRet = new CatResidentialZoneVO();
        CatColoniasForm forma = (CatColoniasForm)form;
        String sTmp = null;
        try {
            if ((sTmp = forma.getRznColonia()) != null && sTmp.length() != 0)
                voRet.setRznName(sTmp);
            if ((sTmp = forma.getRznCardinalidad()) != null && 
                sTmp.length() != 0)
                voRet.setRznCardinal(sTmp);
            if ((sTmp = forma.getRznEstatus()) != null && sTmp.length() != 0 && 
                !Constants.TODO.equals(sTmp)) // -1 te lo envia cuando esta blanco
                voRet.setRznStatus(sTmp);
            if ((sTmp = forma.getRznCodigoPostal()) != null && 
                sTmp.length() != 0)
                voRet.setRznZipCode(sTmp);
            if ((sTmp = forma.getRznTypeId4e()) != null && sTmp.length() != 0)
                if (!sTmp.equals("-1"))
                    voRet.setRznTypeId(CatResidentialZoneDAO.getTipoColoniaNumero(sTmp));
        } catch (SQLException e) {
            e.getMessage();
        }
        return voRet;
    }

    protected boolean tieneAcceso(String path, FormBase form, UserSession user, 
                                  HttpServletRequest request) {
        return true;
    }

    /** Metodo para asignar un subsistema y un sector a una colonia nueva */
    private static int asignarSxS(List doList, long lTmp, 
                                  Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatSectorxResidentialZoneDO doRow = 
                    new CatSectorxResidentialZoneDO();
                SubSecDO doTmp = (SubSecDO)it.next();
                doRow.setSecID(doTmp.getSecId());
                doRow.setSubID(doTmp.getSubId());
                doRow.setRznId(lTmp);
                iRet = CatSectorxResidentialZoneDAO.insert(doRow, conGlobal);
            }
        } catch (SQLException e) {
            return 0;
        }
        return iRet;
    }
    
    private static void obtieneSectorResidentialZone(long rznId,FormBase forma,HttpServletRequest request) throws SCAException {
                                List listTmp = 
                                    CatSectorxResidentialZoneDAO.getSectorResidentialZoneVO(rznId);
                                request.setAttribute("subsec", (Object)listTmp);
                                List cbId = new ArrayList();
                                for (Iterator i = listTmp.iterator(); i.hasNext(); ) {
                                    CatSectorxResidentialZoneVO doTmp = 
                                        (CatSectorxResidentialZoneVO)i.next();
                                    if (doTmp.getEdo() == 1) {
                                        cbId.add(doTmp.getPk().toString());
                                    }
                                }
                                String[] arrayTmp = new String[cbId.size()];
                                //Aunque no se necesita en la v.1.5 a la 1.4 si necesita casteo a String
                                arrayTmp = (String[])cbId.toArray(arrayTmp);
                                forma.setCbId(arrayTmp);
                                CatColoniasForm cForma = new CatColoniasForm();
                                cForma.setCbIdTmp(arrayTmp);
                                HttpSession sesion = request.getSession();
                                sesion.setAttribute("cbIdTmp", cForma.getCbIdTmp());
                                if(rznId != -1){
                                request.setAttribute("nombrecolonia", CatResidentialZoneDAO.getNombreColonia(rznId));
                                sesion.setAttribute("obtieneRznId", Long.toString(rznId));
                                }
    }

    private static List buildRowsForInsertSxS(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        HttpSession sesion = request.getSession();
        String[] iTmp = (String[])sesion.getAttribute("cbIdTmp");
        String[] jTmp = form.getCbId();
        String[] ids = new String[jTmp.length];
        int pos = 0;
        for (int j = 0; j < jTmp.length; j++) {
            int iguales = 0;
            for (int i = 0; i < iTmp.length; i++) {
                if (jTmp[j].toString().equals(iTmp[i].toString())) {
                    iguales++;
                }
            }
            if (iguales == 0) {
                ids[pos] = jTmp[j];
                pos++;
            }
        }
        for (int i = 0; i < pos; i++) {
            SubSecDO doFilter = new SubSecDO();
            try {
                String sTmp = ids[i].toString();
                doFilter.buildPk(sTmp);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    /** Metodo que despliega los combos de estatus*/
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("colonias.tipoStatus") == null)
            sesion.setAttribute("colonias.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("coloniasEdicion.tipoStatus") == null)
            sesion.setAttribute("coloniasEdicion.tipoStatus", 
                                (Object)Constants.getEstadosACIN());
        try {
            if (request.getAttribute("tipo.colonia") == null) {
                List lTmp = CatResidentialZoneDAO.getTipoColonia();
                ComboBean cb = new ComboBean("-1", "");
                lTmp.add(0, cb);
                request.setAttribute("tipo.colonia", (Object)lTmp);
            }
            if (request.getAttribute("tipo.colonia_dos") == null) {
                List lTmp = CatResidentialZoneDAO.getTipoColonia();
                request.setAttribute("tipo.colonia_dos", (Object)lTmp);
            }
        } catch (SQLException e) {
            e.getMessage();
        }
    }

}
