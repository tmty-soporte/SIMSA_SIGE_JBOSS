package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatTipoCalleVO;
import com.tecmty.db.bean.CatTipoClientesDO;
import com.tecmty.db.bean.CatTipoDeInteriorDO;
import com.tecmty.db.bean.CatUsoCfdiDO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatTipoClientesDAO;
import com.tecmty.db.dao.CatTipoDeInteriorDAO;
import com.tecmty.db.dao.CatUsoCfdiDAO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.struts.form.ClientesForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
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
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class ClientesAction extends ActionBase {
    private static Log log = LogFactory.getLog(ClientesAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws SCAException, IOException, 
                                               ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        ActionErrors aes = getErrors(request);
        
        if (pager != null) {
            //pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        
        if(forma.getAxn()==null || "".equals(forma.getAxn())){
            ClientesForm clnForm = (ClientesForm)forma;
            limpiarPantalla(clnForm);
        }
        
        if ("deleteClient".equals(forma.getAxn())) {
            try {
                inactivarCliente(buildRowsForDelete(forma, request), request, 
                                 null);
                forma.reset(mapping, request);
            } catch (SCAException e) {
                throw new SCAException(e);
            }
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            List regs = find(buildFilterForFind(forma, request), null);
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }
        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            request.setAttribute("clientes.popup","0"); //0 para cuando se vaya a insertar
            HttpSession sesion = request.getSession();
            List lTmp = (List)sesion.getAttribute("catcoloniasEdit");
            ComboBean cmBean = (ComboBean)lTmp.get(0);
            String sColonia = cmBean.getKey();
            ClientesForm clnForm = (ClientesForm)forma;
            String codigoPostal = ClientsDAO.getCodigoPostal(sColonia);
            clnForm.setClnCPFis4e(codigoPostal);
            //clnForm.setClnCiudadFis4e("NAUCALPAN DE JUAREZ");
           // clnForm.setClnEstadoFis4e("MEXICO");
            clnForm.setClnCiudadFis4e(ClientsDAO.getCity());
            clnForm.setClnEstadoFis4e(ClientsDAO.getState() );
            
            sRet = "editRow";
        }
        if ("self.edit".equals(forma.getAxn())) {
            ClientsDO doTmp = (ClientsDO)buildRowForEdit(forma, request);
            ClientsDO doTmp2 = (ClientsDO)edit(doTmp, null);
            forma.reset(mapping, request);
            do2form4edit(doTmp2, forma);
            request.setAttribute("clientes.popup", 
                                "1"); //1 para cuando se vaya a actualizar
                                  ClientesForm clnForm = (ClientesForm)forma;
                                 System.out.println("" +clnForm.getClnColoniaFis4e() );
           
            sRet = "editRow";

        }
        
        if ("findCP".equals(forma.getAxn())) {
            ClientesForm clnForm = (ClientesForm)forma;
            //declarar split
            //
        if("self.insert".equals(clnForm.getAuxAction()))
            request.setAttribute("clientes.popup", "0");
        else
            request.setAttribute("clientes.popup", "1");
        try {
            if ((clnForm.getClnColoniaFis4e() != null)) {
                String codigoPostal = ClientsDAO.getCodigoPostal(clnForm.getClnColoniaFis4e());
                clnForm.setClnCPFis4e(codigoPostal);
                
            }
            
        }catch (SCAException e) {
         throw new SCAException(e);}
        sRet = "editRow";
    }
                    
                    
                    
        if ("insertCliente".equals(forma.getAxn())) {
            request.setAttribute("clientes.popup", 
                                 "0"); //0 para cuando se vaya a insertar
            ClientsDO doRow = (ClientsDO)buildRowForInsert(forma, request);
            ClientsDO doFilter = new ClientsDO();
            doFilter.setClnId(doRow.getClnId());
            int iRet = insert(doRow, null);
            log.debug("iRet " + iRet);
            if (iRet == 1) {
                request.setAttribute("clientes.cientealta", 
                                     Constants.CLIENTE_ALTA + 
                                     doRow.getClnId());
                List regs = find(doFilter, null);
                HttpSession sesion = request.getSession();
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } else {
                pager.setPager(null);
                pager.setPageSize(1);
                aes.add("clientes.clienteserror", 
                        new ActionMessage("clientes.clienteserror"));
                saveErrors(request, aes);
                request.setAttribute("clientes.clienteserror", "OK");
            }

        }
        if ("actualizaCliente".equals(forma.getAxn())) {

            ClientsDO doRow = (ClientsDO)buildRowForUpdate(forma, request);
            ClientsDO doFilter = 
                (ClientsDO)buildFilterForUpdate(forma, request);
            int iRet = update(doRow, doFilter, null);
            log.debug("iRet " + iRet);
            if (iRet == 1) {
                //List regs = find(doFilter, null);
                HttpSession sesion = request.getSession();
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                request.setAttribute("find", "find");
                //pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet="editRow";
            } else {
                pager.setPager(null);
                pager.setPageSize(1);
                aes.add("clientes.clienteserror", 
                        new ActionMessage("clientes.clienteserror"));
                saveErrors(request, aes);
                request.setAttribute("clientes.clienteserror", "OK");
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
        try {
            iRet = ClientsDAO.insert((ClientsDO)doRow, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int inactivarCliente(List doList, HttpServletRequest request, 
                                   Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            Date dNow = new Timestamp(System.currentTimeMillis());
            UserSession user = getUser(request);
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                ClientsDO doRow = new ClientsDO();
                ClientsDO doFilter = (ClientsDO)it.next();
                doRow.setClnStatus(Constants.INACTIV);
                doRow.setLastUpdateDateTime(dNow);
                doRow.setLastUpdateUser(user.getUserId());
                iRet = ClientsDAO.update(doRow, doFilter, conGlobal);
            }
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
ClientsDAO.update((ClientsDO)doRow, (ClientsDO)doFilter, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
            //throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)ClientsDAO.select((ClientsDO)doFilter, (ClientsDO)null, 
                                                  conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
ClientsDAO.select((ClientsDO)doFilter, "cln_type,cln_lname_1,cln_lname_2,cln_name", 
                  null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        ClientesForm forma = (ClientesForm)form;
        ClientsDO doRow = new ClientsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        String sTmp = null;
        String sCalle=null;
        String sNumInt="";
        doRow.setClnStatus(Constants.ACTIV);
        doRow.setCreatedDateTime(dNow);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());

        try {
            doRow.setClnId(ClientsDAO.getClientesID());
            /*if ((sTmp = forma.getClnId4e()) != null && sTmp.length() != 0)
		        doRow.setClnId(Long.parseLong(sTmp));*/
            if ((sTmp = forma.getClnName4e()) != null && sTmp.length() != 0)
                doRow.setClnName(sTmp);
            if ((sTmp = forma.getClnApPat4e()) != null && sTmp.length() != 0)
                doRow.setClnApPat(sTmp);
            if ((sTmp = forma.getClnApMat4e()) != null && sTmp.length() != 0)
                doRow.setClnApMat(sTmp);
            //if ((sTmp = forma.getClnDirFis4e()) != null && sTmp.length() != 0)
            //    doRow.setClnDirFis(sTmp);
            if ((sTmp = forma.getClnRFC4e()) != null && sTmp.length() != 0)
                doRow.setClnRFC(sTmp);
            if ((sTmp = forma.getClnCURP4e()) != null && sTmp.length() != 0)
                doRow.setClnCURP(sTmp);
            if ((sTmp = forma.getClnTel4e()) != null && sTmp.length() != 0)
                doRow.setClnTel(sTmp);
            if ((sTmp = forma.getClnTel24e()) != null && sTmp.length() != 0)
                doRow.setClnTel2(sTmp);
            if ((sTmp = forma.getClnTelcel4e()) != null && sTmp.length() != 0)
                doRow.setClnTelcel(sTmp);
            if ((sTmp = forma.getClnEMail4e()) != null && sTmp.length() != 0)
                doRow.setClnEMail(sTmp);
            if ((sTmp = forma.getClnType4e()) != null && sTmp.length() != 0)
                doRow.setClnType(sTmp);
            
            if ((sTmp = forma.getClnNumExtFis4e()) != null && sTmp.length() != 0)
                doRow.setClnFiscStreetNum(sTmp);
            if ((sTmp = forma.getClnNumIntFis4e()) != null && sTmp.length() != 0)
                doRow.setClnFiscIntNum(sTmp);
            if ((sTmp = forma.getClnColoniaFis4e()) != null && sTmp.length() != 0&& 
                !sTmp.equals("-1"))
                doRow.setClnFiscResidZone(sTmp.split("_")[1]); 
            if ((sTmp = forma.getClnCiudadFis4e()) != null && sTmp.length() != 0)
                doRow.setClnFiscCity(sTmp);  
            if ((sTmp = forma.getClnCPFis4e()) != null && sTmp.length() != 0)
                doRow.setClnFiscZipCode(sTmp); 
            if ((sTmp = forma.getClnEstadoFis4e()) != null && sTmp.length() != 0)
                doRow.setClnFiscState(sTmp); 
            if ((sTmp = forma.getClnEstadoFis4e()) != null && sTmp.length() != 0)
                doRow.setClnFiscState(sTmp); 
            if ((sTmp = forma.getClnCveUsoCfdi4e()) != null && sTmp.length() != 0)
                doRow.setClnCfdiUse(sTmp);
            if ((sTmp = forma.getClnTipoClnFis4e()) != null && sTmp.length() != 0&& 
                !sTmp.equals("-1")){
                sCalle=sTmp;
                if(sCalle.equals("BOULEVARD"))
                    sCalle="BLVD.";
                if(sCalle.equals("AVENIDA"))
                    sCalle="AV.";
            }
            if ((sTmp = forma.getClnCalleFis4e()) != null && sTmp.length() != 0)
                if(!sCalle.equals("CALLE")&& !sCalle.equals("SIN CLASIFICACION")){
                doRow.setClnFiscStreet(sCalle+" "+forma.getClnCalleFis4e());
                }else{
                    doRow.setClnFiscStreet(forma.getClnCalleFis4e());
                }
            if(doRow.getClnFiscIntNum() != null) {
                sNumInt =" int "+doRow.getClnFiscIntNum();
            }
            //doRow.setClnFeasibility(Long.parseLong(forma.getClnFactibilidad4e()));
            doRow.setClnDirFis(doRow.getClnFiscStreet()+" No. "+doRow.getClnFiscStreetNum()+sNumInt+" Col. "+doRow.getClnFiscResidZone()+","+doRow.getClnFiscCity()+" "+doRow.getClnFiscState());
            if ((sTmp = forma.getFechaBday()) != null && sTmp.length() != 0) {
               try {
                   doRow.setClnBday(Constants.DATE_FORMAT.parse(sTmp));
               } catch (ParseException e) {
                   log.error(e.getMessage());
               }
            }
            } catch (SQLException e) {
            log.error(e.getMessage());
            }
            return doRow;

            }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ClientsDO doFilter = new ClientsDO();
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

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        ClientesForm forma = (ClientesForm)form;
        ClientsDO doRow = new ClientsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        String sTmp = null;
        String sCalle=null;
        String sNumInt="";
        if ((sTmp = forma.getClnId4e()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnName4e()) != null && sTmp.length() != 0)
            doRow.setClnName(sTmp);
        if ((sTmp = forma.getClnApPat4e()) != null && sTmp.length() != 0)
            doRow.setClnApPat(sTmp);
        if ((sTmp = forma.getClnApMat4e()) != null && sTmp.length() != 0)
            doRow.setClnApMat(sTmp);
        if (forma.getClnType4e().equals("MORAL")) {
            doRow.setClnApPat("");
            doRow.setClnApMat("");
        }
        if ((sTmp = forma.getClnStatus4e()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setClnStatus(sTmp);
        if ((sTmp = forma.getClnDirFis4e()) != null && sTmp.length() != 0)
            doRow.setClnDirFis(sTmp);
        if ((sTmp = forma.getClnRFC4e()) != null)
            doRow.setClnRFC(sTmp);
        if ((sTmp = forma.getClnCURP4e()) != null)
            doRow.setClnCURP(sTmp);
        if ((sTmp = forma.getClnTel4e()) != null)
            doRow.setClnTel(sTmp);
        if ((sTmp = forma.getClnTel24e()) != null)
            doRow.setClnTel2(sTmp);
        if ((sTmp = forma.getClnTelcel4e()) != null)
            doRow.setClnTelcel(sTmp);
        if ((sTmp = forma.getClnEMail4e()) != null)
            doRow.setClnEMail(sTmp);
        if ((sTmp = forma.getClnType4e()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setClnType(sTmp);
        if ((sTmp = forma.getClnColoniaFis4e()) != null && sTmp.length() != 0&& 
            !sTmp.equals("-1"))
            doRow.setClnFiscResidZone(sTmp.split("_")[1]); 
        if ((sTmp = forma.getClnCveUsoCfdi4e()) != null && sTmp.length() != 0&& 
            !sTmp.equals("-1"))
            doRow.setClnCfdiUse(sTmp); 
        if((sTmp = forma.getClnNumExtFis4e()) != null )
            doRow.setClnFiscStreetNum(sTmp);
        if((sTmp = forma.getClnNumIntFis4e()) != null)
            doRow.setClnFiscIntNum(sTmp);
        if((sTmp = forma.getClnCPFis4e()) != null)
            doRow.setClnFiscZipCode(sTmp);
        if((sTmp = forma.getClnCiudadFis4e()) != null)
            doRow.setClnFiscCity(sTmp);
        if((sTmp = forma.getClnEstadoFis4e())!= null)
            doRow.setClnFiscState(sTmp);
        if((sTmp = forma.getClnTipoClnFis4e())!= null){
            sCalle=sTmp;
            if(sCalle.equals("BOULEVARD"))
                sCalle="BLVD.";
            if(sCalle.equals("AVENIDA"))
                sCalle="AV.";
        }
        if ((sTmp = forma.getFechaBday()) != null && sTmp.length() != 0) {
            try {
                doRow.setClnBday(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        }
        if((sTmp = forma.getClnCalleFis4e())!= null)
            if(!sCalle.equals("CALLE")&& !sCalle.equals("SIN CLASIFICACION")){
            doRow.setClnFiscStreet(sCalle+" "+forma.getClnCalleFis4e());
            }else{
                doRow.setClnFiscStreet(forma.getClnCalleFis4e());
            }
        if(!doRow.getClnFiscIntNum().equals("")) {
                sNumInt =" int "+doRow.getClnFiscIntNum();
        }
        doRow.setClnDirFis(doRow.getClnFiscStreet()+" No. "+doRow.getClnFiscStreetNum()+sNumInt+" Col. "+doRow.getClnFiscResidZone()+","+doRow.getClnFiscCity()+" "+doRow.getClnFiscState());
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        ClientsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new ClientsDO();
            try {
                //String id = form.getCbId()[0];
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }


    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        ClientsDO doRow = new ClientsDO();
        ClientesForm forma = (ClientesForm)form;
        doRow.setClnId(Long.parseLong(forma.getClnId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        ClientsDO doRow = (ClientsDO)sourceDO;
        ClientesForm forma = (ClientesForm)form;
        String numInterior = "";
        if(doRow.getClnFiscIntNum()!= null && !doRow.getClnFiscIntNum().equals(""))
            numInterior = " No. Int. "+doRow.getClnFiscIntNum();
        forma.setClnId4e("" + doRow.getClnId());
        forma.setClnName4e(doRow.getClnName());
        forma.setClnApPat4e(doRow.getClnApPat());
        forma.setClnApMat4e(doRow.getClnApMat());
        forma.setClnStatus4e(doRow.getClnStatus());
        forma.setClnDirFis4e(doRow.getClnFiscStreet()+" No. Ext. "+doRow.getClnFiscStreetNum()+numInterior+" Col. "+doRow.getClnFiscResidZone()+","+doRow.getClnFiscCity()+" "+doRow.getClnFiscState());
        forma.setClnRFC4e(doRow.getClnRFC());
        forma.setClnCURP4e(doRow.getClnCURP());
        forma.setClnTel4e(doRow.getClnTel());
        forma.setClnTel24e(doRow.getClnTel2());
        forma.setClnTelcel4e(doRow.getClnTelcel());
        forma.setClnEMail4e(doRow.getClnEMail());
        forma.setClnType4e(doRow.getClnType());
        forma.setClnStatus4e(doRow.getClnStatus());
        //log.debug("colonia"+doRow.getClnFiscResidZone());
        String sTmp = ClientsDAO.getColoniaId((String)doRow.getClnFiscResidZone());
        //log.debug("colonia"+sTmp);
        forma.setClnColoniaFis4e(sTmp);
        forma.setClnNumExtFis4e(doRow.getClnFiscStreetNum());
        forma.setClnNumIntFis4e(doRow.getClnFiscIntNum());
        forma.setClnCPFis4e(doRow.getClnFiscZipCode());
        forma.setClnCiudadFis4e(doRow.getClnFiscCity());
        forma.setClnEstadoFis4e(doRow.getClnFiscState());
        forma.setClnCveUsoCfdi4e(doRow.getClnCfdiUse());
        if(doRow.getClnBday()==null){
            forma.setFechaBday("");
        }else{
        forma.setFechaBday(Constants.DATE_FORMAT.format(doRow.getClnBday()));
        }
        if(doRow.getClnFiscStreet() != null && (doRow.getClnFiscStreet().startsWith("AVENIDA")) ){
            forma.setClnTipoClnFis4e(doRow.getClnFiscStreet().substring(0,7));
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(8,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && (doRow.getClnFiscStreet().startsWith("AVE.")) ){
            forma.setClnTipoClnFis4e("AVENIDA");
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(5,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && (doRow.getClnFiscStreet().startsWith("AVE ")) ){
            forma.setClnTipoClnFis4e("AVENIDA");
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(4,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && (doRow.getClnFiscStreet().startsWith("AV.")) ){
            forma.setClnTipoClnFis4e("AVENIDA");
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(4,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && (doRow.getClnFiscStreet().startsWith("AV ")) ){
            forma.setClnTipoClnFis4e("AVENIDA");
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(3,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && doRow.getClnFiscStreet().startsWith("BOULEVARD") ){
            forma.setClnTipoClnFis4e("BOULEVARD");
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(10,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && doRow.getClnFiscStreet().startsWith("BLVD.") ){
            forma.setClnTipoClnFis4e("BOULEVARD");
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(6,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && doRow.getClnFiscStreet().startsWith("BLVD") ){
            forma.setClnTipoClnFis4e("BOULEVARD");
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(5,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && doRow.getClnFiscStreet().startsWith("CALLEJON") ){
            forma.setClnTipoClnFis4e(doRow.getClnFiscStreet().substring(0,8));
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(9,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && doRow.getClnFiscStreet().startsWith("CARRETERA") ){
            forma.setClnTipoClnFis4e(doRow.getClnFiscStreet().substring(0,9));
            forma.setClnCalleFis4e(doRow.getClnFiscStreet().substring(10,doRow.getClnFiscStreet().length()));
        }
        if(doRow.getClnFiscStreet() != null && !doRow.getClnFiscStreet().startsWith("CARRETERA") && !doRow.getClnFiscStreet().startsWith("AVENIDA") && !doRow.getClnFiscStreet().startsWith("AV ") && !doRow.getClnFiscStreet().startsWith("AV.") && !doRow.getClnFiscStreet().startsWith("AVE ") && !doRow.getClnFiscStreet().startsWith("AVE.") &&
        !doRow.getClnFiscStreet().startsWith("BOULEVARD") && !doRow.getClnFiscStreet().startsWith("BLVD.") && !doRow.getClnFiscStreet().startsWith("BLVD")&&!doRow.getClnFiscStreet().startsWith("CALLEJON") &&!doRow.getClnFiscStreet().startsWith("BLVD")){
        forma.setClnTipoClnFis4e("CALLE");
        forma.setClnCalleFis4e(doRow.getClnFiscStreet());
        }
    }




    protected DataObject buildFilterForFind(FormBase form, 
        HttpServletRequest request) throws SCAException {
        ClientesForm forma = (ClientesForm)form;
        ClientsDO doRow = new ClientsDO();
        String sTmp = null;
        
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnName()) != null && sTmp.length() != 0)
            doRow.setClnName("%" + sTmp + "%");
        if ((sTmp = forma.getClnApPat()) != null && sTmp.length() != 0)
            doRow.setClnApPat("%" + sTmp + "%");
        if ((sTmp = forma.getClnApMat()) != null && sTmp.length() != 0)
            doRow.setClnApMat("%" + sTmp + "%");
        if (forma.getClnType().equals("MORAL")) {
            doRow.setClnApPat(null);
            doRow.setClnApMat(null);
        }
        if ((sTmp = forma.getClnStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setClnStatus(sTmp);
        if ((sTmp = forma.getClnDirFis()) != null && sTmp.length() != 0)
            doRow.setClnDirFis("%" + sTmp + "%");
        if ((sTmp = forma.getClnRFC()) != null && sTmp.length() != 0)
            doRow.setClnRFC("%" + sTmp + "%");
        if ((sTmp = forma.getClnCURP()) != null && sTmp.length() != 0)
            doRow.setClnCURP("%" + sTmp + "%");
        if ((sTmp = forma.getClnTel()) != null && sTmp.length() != 0)
            doRow.setClnTel(sTmp);
        if ((sTmp = forma.getClnTel2()) != null && sTmp.length() != 0)
            doRow.setClnTel2(sTmp);
        if ((sTmp = forma.getClnTelcel()) != null && sTmp.length() != 0)
            doRow.setClnTelcel(sTmp);
        if ((sTmp = forma.getClnEMail()) != null && sTmp.length() != 0)
            doRow.setClnEMail("%" + sTmp + "%");
        if ((sTmp = forma.getClnType()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setClnType(sTmp);
        if (forma.getClnFactibilidad().equals("S")) {
            doRow.setClnFeasibility(1);
        } else {
            if (forma.getClnFactibilidad().equals("N"))
                doRow.setClnFeasibility(0);
        }
        if ((sTmp = forma.getClnCalleFis()) != null && sTmp.length() != 0)
            doRow.setClnFiscStreet("%" + sTmp + "%");
        if ((sTmp = forma.getClnNumExtFis()) != null && sTmp.length() != 0)
            doRow.setClnFiscStreetNum("%" + sTmp + "%");
        if ((sTmp = forma.getClnNumIntFis()) != null && sTmp.length() != 0)
            doRow.setClnFiscIntNum("%" + sTmp + "%");
        if ((sTmp = forma.getClnColoniaFis()) != null && sTmp.length() != 0&& 
            !sTmp.equals("-1"))
            doRow.setClnFiscResidZone("%" + sTmp + "%"); 
        if ((sTmp = forma.getClnUsoCfdi()) != null && sTmp.length() != 0&& 
            !sTmp.equals("-1"))
            doRow.setClnCfdiUse("%" + sTmp + "%");
        if ((sTmp = forma.getClnCiudadFis()) != null && sTmp.length() != 0)
            doRow.setClnFiscCity("%" + sTmp + "%");  
        if ((sTmp = forma.getClnCPFis()) != null && sTmp.length() != 0)
            doRow.setClnFiscZipCode("%" + sTmp + "%"); 
        if ((sTmp = forma.getClnEstadoFis()) != null && sTmp.length() != 0)
            doRow.setClnFiscState("%" + sTmp + "%");  
        if ((sTmp = forma.getClnTipoClnFis()) != null && sTmp.length() != 0&& 
            !sTmp.equals("-1"))
            doRow.setClnFiscStreet("%" + sTmp + "%"); 
        if ((sTmp = forma.getClnOrientFis()) != null && sTmp.length() != 0&& 
            !sTmp.equals("-1"))
            doRow.setClnFiscIntNum("%" + sTmp + "%");  
        if ((sTmp = forma.getFechaBday()) != null && sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setClnBday(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        return doRow;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
        if (sesion.getAttribute("clientes.tipoClienteEdit") == null)
            sesion.setAttribute("clientes.tipoClienteEdit", 
                                (Object)Constants.getEstadosFM());
        if (sesion.getAttribute("clientes.tipoCliente") == null)
            sesion.setAttribute("clientes.tipoCliente", 
                                (Object)Constants.getEstadosTFM());
        if (sesion.getAttribute("clientes.tipoStatus") == null)
            sesion.setAttribute("clientes.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("clientes.tipoClienteFactibilidad") == null)
            sesion.setAttribute("clientes.tipoClienteFactibilidad", 
                                (Object)Constants.getEstadosTSINO());
        if (sesion.getAttribute("clientes.tipoStatusEdit") == null)
            sesion.setAttribute("clientes.tipoStatusEdit", 
                                (Object)Constants.getEstadosEdit());
        if (sesion.getAttribute("tipocalle.STT") == null) {
                CatTipoCalleVO doTmp = new CatTipoCalleVO();
                doTmp.setSttDescription("");
                List lTmp = 
            CatTipoDeInteriorDAO.getStreets();
            doTmp.setSttId(-1);
              lTmp.add(0,doTmp);
            sesion.setAttribute("tipocalle.STT", (Object)lTmp);
                   
        }
        if (sesion.getAttribute("tipocalle.STTEdit") == null) {
            List lTmp = CatTipoDeInteriorDAO.getStreets();
            sesion.setAttribute("tipocalle.STTEdit", (Object)lTmp);
        }
        if (sesion.getAttribute("tipointerior.CIT") == null) {
                CatTipoDeInteriorDO doOrder = new CatTipoDeInteriorDO();
                doOrder.setCitName("");
                List lTmp = 
                    CatTipoDeInteriorDAO.select((CatTipoDeInteriorDO)null, 
                                                doOrder, null);
                CatTipoDeInteriorDO dotmp = new CatTipoDeInteriorDO();
                dotmp.setCitId(-1);
                dotmp.setCitName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tipointerior.CIT", (Object)lTmp);
        }
            if (sesion.getAttribute("CatUsoCfdi") == null) {                  
                sesion.setAttribute("CatUsoCfdi", 
                                    (Object)ClientsDAO.getCveCfdiUseBusq());
            }
            
            if (sesion.getAttribute("catcolonias") == null) {
                CatResidentialZoneDO doOrder = new CatResidentialZoneDO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneDO)null, 
                                                 doOrder, null);
                CatResidentialZoneDO dotmp = new CatResidentialZoneDO();
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("catcolonias", (Object)lTmp);
            }
            if (sesion.getAttribute("catcoloniasEdit") == null) {
                sesion.setAttribute("catcoloniasEdit", 
                                    (Object)ClientsDAO.getColoniaId());
            }
            if (sesion.getAttribute("CatUsoCfdiEdit") == null) {
                sesion.setAttribute("CatUsoCfdiEdit", 
                                    (Object)ClientsDAO.getCveCfdiUse());
            }
        
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }
    
    private void limpiarPantalla(ClientesForm clnForm){
        clnForm.setClnApMat("");
        clnForm.setClnApPat("");
        clnForm.setClnCalleFis("");
        clnForm.setClnCiudadFis("");
        clnForm.setClnColoniaFis("-1");
        clnForm.setClnUsoCfdi("-1");
        clnForm.setClnCPFis("");
        clnForm.setClnCURP("");
        clnForm.setClnDirFis("");
        clnForm.setClnEMail("");
        clnForm.setClnEstadoFis("");
        clnForm.setClnFactibilidad("0");
        clnForm.setClnName("");
        clnForm.setClnNumExtFis("");
        clnForm.setClnOrientFis("");
        clnForm.setClnRFC("");
        clnForm.setClnStatus("-1");
        clnForm.setClnTel("");
        clnForm.setClnTel2("");
        clnForm.setClnTelcel("");
        clnForm.setClnTipoClnFis("-1");
        clnForm.setClnType("-1");
        clnForm.setClnNumIntFis("");
        clnForm.setFechaBday("");
    }
}
