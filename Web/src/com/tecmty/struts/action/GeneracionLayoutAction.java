package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataObject;
import com.tecmty.mngr.LayoutBanorteMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.GeneracionLayoutForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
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


public class GeneracionLayoutAction  extends ActionBase  {

    private static Log log = LogFactory.getLog(GeneracionLayoutAction.class);
    
    public GeneracionLayoutAction() {
    }
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        //HttpSession sesion = request.getSession();
        FormBase forma = (FormBase)form;
        GeneracionLayoutForm lForma = (GeneracionLayoutForm)form;
        List lDetalle = new ArrayList();
        List lLayoutPath =null;
        Date dNowMillis = 
            new Timestamp(System.currentTimeMillis());
        String ruta = null;
        
        if ("ejecutarLayout".equals(forma.getAxn())) {
            try {
                lLayoutPath =  
                        LayoutBanorteMngr.getLayoutBanGenPath();  //obtego ruta para guardar archivos
                if (lLayoutPath.size() != 
                    0) { //verifico que exista registro de la ruta
                    HashMap map = (HashMap)lLayoutPath.get(0);
                    ruta = (String)map.get("VALUE");
                    }
                if (lForma.getTipoLayout().equals("0")){
                   
                    lDetalle = 
                        LayoutBanorteMngr.getGenLayoutClients(lForma.getFechaInicial(),lForma.getFechaFin());
                        try{
                            if(lDetalle.size() > 0)
                                LayoutBanorteMngr.generaArchivoBanorte(ruta,lDetalle,dNowMillis,request);
                            else
                                request.setAttribute("sinClientes","OK");
                        }catch (Exception ex){
                            log.debug( "Error en la Generacion de archivo Clientes Nuevos--->> " + ex.getMessage());
                        }
                }else{
                    lDetalle =
                        LayoutBanorteMngr.getGenLayoutFactura();
                    try {
                        LayoutBanorteMngr.generaArchivoFacturaxMesBanorte(ruta,lDetalle,dNowMillis,request);                     
                    }
                    catch (Exception exc) {
                        log.debug( "Error en la Generacion de archivo Factura Por Mes --->> " + exc.getMessage());
                    }
                }
                sRet = "success";              
            }
            catch (SQLException e) {
                log.debug(e.getMessage());
            }
           
        }
        return sRet;
        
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

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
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

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
     return null;
    }
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        
        if (sesion.getAttribute("genLayout.tipoLayout") == null)
            sesion.setAttribute("genLayout.tipoLayout", 
                                (Object)Constants.getTipoLayout());
    }
}
