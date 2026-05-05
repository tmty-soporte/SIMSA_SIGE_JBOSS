package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.mngr.CajaExternaMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.CargaFactoresForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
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


public class CargaFactoresAction extends ActionBase {
    private static Log log = LogFactory.getLog(CargaFactoresAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        CargaFactoresForm fFactores = (CargaFactoresForm)forma;
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());
        HttpSession sesion = request.getSession();
        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            forma.setAxn("self.find");
        }
        String pathCarga = "";
        String pathLeido = "";
        //Obtiene el Path donde se leeran los archivos
        if(sesion.getAttribute( Constants.FACTORES_PATH_READ )==null){
            try {
                pathCarga = LecturesMngr.getCargaFactoresPath(Constants.FACTORES_PATH_READ);
                if(pathCarga.equals(""))
                    throw new SQLException ("Path nulo");
                sesion.setAttribute(Constants.FACTORES_PATH_READ, pathCarga);
            } catch (SQLException e) {
                log.error("Error al obtener el path de carga de Archivo " + e.getMessage());
                request.setAttribute("pathCargaFactoresError","OK");
                
            }
        }else{
            pathCarga = String.valueOf( sesion.getAttribute( Constants.FACTORES_PATH_READ ) );
        }
        //Obtiene el Path donde se depositaran los archivos leidos
        if(sesion.getAttribute( Constants.FACTORES_PATH_READED )==null){
            try {
                pathLeido = LecturesMngr.getCargaFactoresPath(Constants.FACTORES_PATH_READED);
                if(pathLeido.equals(""))
                    throw new SQLException ("Path nulo");
                sesion.setAttribute(Constants.FACTORES_PATH_READED, pathLeido);
            } catch (SQLException e) {
                log.error("Error al obtener el path de carga de Archivo " + e.getMessage());
                request.setAttribute("pathCargaFactoresError","OK");
                
            }
        }else{
            pathLeido = String.valueOf( sesion.getAttribute( Constants.FACTORES_PATH_READED ) );
        }
        if ("self.view".equals(forma.getAxn())) {
            //String fileName = "nombreArchivo";
            try {
                sesion.removeAttribute("factores");
                List lRegs = verificaArchivoFactores(fFactores.getArchivo() , pathCarga, request); 
                sesion.setAttribute("factores",lRegs);
                request.setAttribute("archivoACargar",fFactores.getArchivo());
            } catch (Exception e) {
                log.debug("Error cargar archivo: " + e.getMessage());
                request.setAttribute("errorArchivo" , fFactores.getArchivo());
            }
        }
        if ("self.update".equals(forma.getAxn())) {
            Connection con = null;
            try {
                con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                
                List lRegs = (List)sesion.getAttribute("factores"); 
                
                for(Iterator it = lRegs.iterator(); it.hasNext();){
                    LecturesVO voTmp = (LecturesVO)it.next();
                    
                    if( voTmp.getFactorValido().startsWith("VALIDO") ){
                        LecturesDO doFilter = new LecturesDO();
                        LecturesDO doRow = new LecturesDO();
                        
                        doFilter.setComercialCal( voTmp.getComercialCal() );
                        doFilter.setAccId( voTmp.getAccId() );
                        doRow.setCorrectionFactor( voTmp.getCorrectionFactor() );
                        doRow.setLastUpdateDateTime( dNow );
                        doRow.setLastUpdateUser( user.getUserId() );
                        
                        LecturesDAO.update(doRow, doFilter, con);
                    }
                    
                }
                //Copia el archivo a carpeta de leidos y borra de la carpeta leer
                CajaExternaMngr.filesCopyDelete(pathCarga + fFactores.getArchivo(), pathLeido + fFactores.getArchivo());
                 
                con.commit();
                request.setAttribute("cargaExitosa",fFactores.getArchivo());
            } catch (Exception e) {
                log.error(">>>>>>> E R R O R : " + e.getMessage());
                sRet = "ERROR";
                
                try {
                    con.rollback();
                } catch (SQLException f) {
                    log.error(f.getMessage());
                }
            } finally {
                try {
                    if (con != null)
                        con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
            forma.setAxn("self.find");
        }
        if ("self.find".equals(forma.getAxn())) {
            try{
                sesion.removeAttribute("factores");
                sesion.removeAttribute("archivos");
                List lFiles = LecturesMngr.getArchivosCargafactores(pathCarga);
                if(lFiles.size() > 0)
                    sesion.setAttribute("archivos",lFiles);
            }catch(IOException e){
                log.debug("Error mostrar archivos: " + e.getMessage());
                request.setAttribute("errorArchivosCarga" , "OK");
            }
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
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        DataObject doRow = null;
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = null;
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        DataObject doRow = null;
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        DataObject doRow = null;
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        DataObject doRow = null;
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        DataObject doRow = null;
        return doRow;
    }
    
    public static List verificaArchivoFactores(String fileName, String pathRead, HttpServletRequest request) throws SCAException, 
                                                              IOException, SQLException {
        String lineacontrol; //variable que contiene Registro de control de archivo (Ultima linea de archivo)
        int totalFactores; //variable que contiene cantidad de pagos (X lineas de archivo - 1 control)
        int i = 1;
        
        List lineas = CajaExternaMngr.getCodigos(pathRead, fileName); //lista de lineas leidas del archivo
        lineacontrol = (String)lineas.get(lineas.size() - 1);
        totalFactores = lineas.size() - 1;
        
        String sCuentas = "";
        List lRegs = new ArrayList();
        List lParams = new ArrayList();
        List lRet = new ArrayList();
        String periodo = "";
        
        while (i <= totalFactores) {
            LecturesVO doReg = new LecturesVO();
            
            //Lee la linea
            String sLinea = (String)lineas.get(i);
            String[] datos = sLinea.split(",");
            
            //Asigna los valores al bean y guarda en lista
            doReg.setComercialCal( datos[0] );
            doReg.setAccId( Long.parseLong( datos[1] ) );
            double factor = LecturesMngr.redondear(Double.parseDouble( datos[2] ), 4);
            doReg.setCorrectionFactor( factor );
            lRegs.add(doReg);
            
            //Guarda la cuenta en una cadena para la posterior busqueda de lecturas
            if(!sCuentas.equals(""))
                sCuentas += ", ";
            sCuentas += "?";
            lParams.add(datos[1]);
            
            //Valida que el periodo sea el mismo
            if(periodo.equals(""))
                periodo = datos[0];
            else{
                if(!periodo.equals(datos[0]))
                    request.setAttribute("variosPeriodos","OK");
            }
            
            i++;
        }
        //Agrega el parametro del periodo
        lParams.add(0,periodo);
        
        //Busca que las lecturas de las cuentas
        List lLecturas = LecturesMngr.getAccFactors(sCuentas, lParams);
        
        //Asigna las lecturas y factores de cada cuenta en caso de que existan
        for ( Iterator x = lRegs.iterator(); x.hasNext();){
            LecturesVO voTmp = (LecturesVO)x.next();
            boolean existeLectura = false;
            String sValido = "VALIDO";
            
            lectura : for(Iterator y = lLecturas.iterator(); y.hasNext(); ){
                LecturesDO doTmp = (LecturesDO)LecturesDO.buildFromDO( (HashMap)y.next() );
                if(voTmp.getAccId() == doTmp.getAccId() && voTmp.getComercialCal().equals( doTmp.getComercialCal() ) ){
                    existeLectura = true;
                    if(doTmp.getLectStatus().equals(Constants.ACEPTADA ) || doTmp.getLectStatus().equals(Constants.MODIFICADA )){
                        sValido = "La lectura ya fue Validada";
                        break lectura;
                    }
                    if(doTmp.getCorrectionFactor() != 0){
                        sValido += " - Se sobreescribira el factor " + doTmp.getCorrectionFactor();
                    }
                    break lectura;
                }
            }
            if(existeLectura){
                voTmp.setFactorValido(sValido);
                lRet.add(0,voTmp);
            }
            else{
                voTmp.setFactorValido("No existe lectura");
                lRet.add(voTmp);
            }
        }
        return lRet;
    }
}