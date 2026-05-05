package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatSeriesFoliosVO;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.dao.CfdSeriesFoliosDAO;
import com.tecmty.struts.form.CatSeriesFoliosForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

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


public class CatSeriesFoliosAction extends ActionBase {

    private static Log log = LogFactory.getLog(CatSeriesFoliosAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        List regs = null;
        HttpSession sesion = request.getSession();

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        CatSeriesFoliosForm formaSf = (CatSeriesFoliosForm)form;
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());

        if ("editaSerieFolio".equals(forma.getAxn())) {
            try {
                DataObject doTmp = edit(buildRowForEdit(forma, request), null);
                form.reset(mapping, request);
                do2form4edit(doTmp, forma);
                forma.setAxn("update");
            } catch (SCAException e) {
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
            sRet = "editRow";
        }
        if ("agregaSerieFolio".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            request.setAttribute("ins","0");
            forma.setAxn("insert");
            sRet = "editRow";
        }
        if ("insertSerieFolio".equals(forma.getAxn())) {
            Connection con = null;
            boolean error = false;
            boolean seqCreated = false;
            String seqName = "SEQ_FFE_";
            long seqTranId = 0;
            String message = "";
            String seqValid = "";
            long validSeq = 0;

            try {
                CfdSeriesFoliosDO doRow = 
                    (CfdSeriesFoliosDO)buildRowForInsert(forma, request);
                seqValid = 
                        CfdSeriesFoliosDAO.getValMaxSeq(formaSf.getSfNomSerie4e(), 
                                                        Long.parseLong(formaSf.getSfInvSysDesc4e()));
                if (seqValid == null) {
                    validSeq = 0;
                } else {
                    validSeq = Long.parseLong(seqValid);
                }
                if (Long.parseLong(doRow.getStartFolio()) > validSeq) {
                    //Manda 0 en la seqSerTrans porque es una insercion
                    List lTmp = 
                        CfdSeriesFoliosDAO.getSfValidTranSeq(formaSf.getSfNomSerie4e(), 
                                                             Long.parseLong(formaSf.getSfInvSysDesc4e()), 
                                                             Long.parseLong(formaSf.getSfIniFolio4e()), 
                                                             Long.parseLong(formaSf.getSfFinFolio4e()),
                                                             0);

                    //VALIDACION PARA VERIFICAR SI LA SECUENCIA NO SE INTERSECTA CON OTRAS SECUENCIAS
                    if (lTmp.size() > 0) {
                        CfdSeriesFoliosDO doTmp = 
                            (CfdSeriesFoliosDO)lTmp.get(0);
                        if ( doTmp.getStartFolio() != null && 
                            doTmp.getEndFolio() != null) {
                            request.setAttribute("errorNoCreateSeq", 
                                                "Los Valores de inicio y fin de folio no deben de estar " + 
                                                "entre el siguente rango: " + 
                                                doTmp.getStartFolio() + " y " + 
                                                doTmp.getEndFolio());
                            throw new SCAException("Secuencia No creada");

                        }
                    }

                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);


                    doRow.setSerieTransactionId(CfdSeriesFoliosDAO.getSecuenciaSerieFolio(con));

                    //FORMA NOMBRE DE SECUENCIA
                    seqName += 
                            Long.toString(doRow.getInsysId()) + "_" + Long.toString(doRow.getSerieTransactionId());
                    doRow.setSeqName(seqName);
                    seqTranId = doRow.getSerieTransactionId();
                    //CREA SECUENCIA
                    seqCreated = 
                            CfdSeriesFoliosDAO.getCreateSeq(seqTranId, doRow.getInsysId(), 
                                                            Long.parseLong(doRow.getStartFolio()), 
                                                            Long.parseLong(doRow.getEndFolio()), 
                                                            seqName, con);
                    if (seqCreated == false)
                        throw new SCAException("Secuencia No creada");

                    insert(doRow, con);
                    con.commit();
                    regs = find(buildFilterForFind(forma, request), null);
                } else {

                    formaSf.setSfValMax4e("Inico de secuencia debe de ser mayor a: " + 
                                          seqValid);
                    request.setAttribute("sfValMax", formaSf.getSfValMax4e());
                }

            } catch (Exception e) {
                if (seqCreated != false) {
                    // Borra secuencia si esta se creo, pero la insercion fallo.
                    try {
                        boolean result;
                        result = CfdSeriesFoliosDAO.getDropSeq(seqTranId, con);

                    } catch (SCAException ex) {
                        log.error(ex.getMessage());
                    }
                }
                if (con != null) {
                    try {
                        con.rollback();
                    } catch (SQLException ex) {
                        error = true;
                        message = ex.getMessage();
                    }
                }
                error = true;
                message = e.getMessage();
            } finally {
                if (con != null) {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        error = true;
                        message = e.getMessage();
                    }
                }
                if (error) {
                    log.error(message);
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                    if(request.getAttribute("errorNoCreateSeq") == null )
                        request.setAttribute("errorNoCreateSeq", "Secuencia No creada: " + aes);
                }
            }
            sRet = "find";

        }
        if ("updateSerieFolio".equals(forma.getAxn())) {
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
                //Si el estatus es INACTIVO, unicamente inactiva el registro y elimina objeto secuencia
                if(formaSf.getSfEstatus4e().equals(Constants.INACTIV)){
                    CfdSeriesFoliosDAO.inactivateSerTrans(formaSf.getSfId4e(), user.getUserId(), dNow, con );
                    //Elimina la secuencia
                    boolean result;
                    result = CfdSeriesFoliosDAO.getDropSeq(Long.parseLong(formaSf.getSfId4e()), con);
                } 
                //Si el estatus es POR APLICAR, realiza la logica de updateSerFolTrans
                if (formaSf.getSfEstatus4e().equals(Constants.POR_ACTIVAR)){
                    forma.setAxn("updateSerFolTrans");
                }
                //Si el estatus es ACTIVO, unicamente modifica los path y contraseña de la serie
                if(formaSf.getSfEstatus4e().equals(Constants.ACTIV)){
                    CfdSeriesFoliosDAO.activateSerTrans(formaSf.getSfId4e(),formaSf.getSfPathCert4e(),formaSf.getSfPathKey4e(),
                                                        formaSf.getSfPwdKey4e(), user.getUserId(), dNow, con );
                    
                } 
                con.commit();
                regs = find(buildFilterForFind(forma, request), null);
            } catch (Exception e) {
                if (con != null) {
                    try {
                        con.rollback();
                    } catch (SQLException ex) {
                        error = true;
                        message = ex.getMessage();
                    }
                }
                error = true;
                message = e.getMessage();
            } finally {
                if (con != null) {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        error = true;
                        message = e.getMessage();
                    }
                }
                if (error) {
                    log.error(message);
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                    if(request.getAttribute("errorNoCreateSeq") == null )
                        request.setAttribute("errorNoCreateSeq", "Secuencia No creada: " + aes);
                }
            }
            sRet = "find";
        }
        if ("updateSerFolTrans".equals(forma.getAxn())) {
            Connection con = null;
            boolean error = false;
            String message = "";
            boolean seqReCreated = false;
            long seqTranId = 0;
            String seqValid = "";
            long validSeq = 0;
            try {
                
                CfdSeriesFoliosDO doRow = 
                    (CfdSeriesFoliosDO)buildRowForUpdate(forma, request);
                seqTranId = doRow.getSerieTransactionId();
                seqValid = 
                        CfdSeriesFoliosDAO.getValMaxSeq(formaSf.getSfNomSerie4e(), 
                                                        Long.parseLong(formaSf.getSfInvSysDesc4e()));
                //VALIDACION PARA VERIFICAR EL FOLIO FINAL DE LA SECUENCIA
                if (seqValid == null) {
                    validSeq = 0;
                } else {
                    validSeq = Long.parseLong(seqValid);
                }
                if (Long.parseLong(doRow.getStartFolio()) > validSeq) {
                    //valfilNext = CfdSeriesFoliosDAO.getValFolNext(seqTranId);
                    //if (Long.parseLong(valfilNext) == Long.parseLong(doRow.getStartFolio())) {
                    List lTmp = 
                        CfdSeriesFoliosDAO.getSfValidTranSeq(formaSf.getSfNomSerie4e(), 
                                                             Long.parseLong(formaSf.getSfInvSysDesc4e()), 
                                                             Long.parseLong(formaSf.getSfIniFolio4e()), 
                                                             Long.parseLong(formaSf.getSfFinFolio4e()),
                                                             seqTranId);
                    //VALIDACION PARA VERIFICAR SI LA SECUENCIA NO SE IRTERSECTA CON OTRAS SECUENCIAS
                    if (lTmp.size() > 0) {
                        CfdSeriesFoliosDO doTmp = 
                            (CfdSeriesFoliosDO)lTmp.get(0);
                        if ( doTmp.getStartFolio() != null && 
                            doTmp.getEndFolio() != null) {
                            request.setAttribute("errorNoCreateSeq", 
                                                "Los Valores de inicio y fin de folio no deben de estar " + 
                                                "entre el siguente rango: " + 
                                                doTmp.getStartFolio() + " y " + 
                                                doTmp.getEndFolio());
                            throw new SCAException("Secuencia No creada ");

                        }
                    }
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    //RECREA SECUENCIA                                          
                    seqReCreated = 
                            CfdSeriesFoliosDAO.getUpdateSeq(seqTranId, doRow.getInsysId(), 
                                                            Long.parseLong(doRow.getStartFolio()), 
                                                            Long.parseLong(doRow.getEndFolio()), 
                                                            con);
                    if (seqReCreated == false)
                        throw new SCAException("Secuencia No creada ");
                    update(doRow, buildFilterForUpdate(forma, request), null);
                    con.commit();
                    regs = find(buildFilterForFind(forma, request), null);
                } else {
                    formaSf.setSfValMax4e("Inicio de secuencia debe de ser mayor a: " + 
                                          seqValid);
                    request.setAttribute("errorNoCreateSeq", 
                                        formaSf.getSfValMax4e());
                }
            } catch (SCAException e) {
                if (con != null) {
                    try {
                        con.rollback();
                    } catch (SQLException ex) {
                        error = true;
                        message = ex.getMessage();
                    }
                }
                error = true;
                message = e.getMessage();
            } catch (SQLException e) {
                if (con != null) {
                    try {
                        con.rollback();
                    } catch (SQLException ex) {
                        error = true;
                        message = ex.getMessage();
                    }
                }
                error = true;
                message = e.getMessage();
            } finally {
                if (con != null) {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        error = true;
                        message = e.getMessage();
                    }
                }
                if (error) {
                    log.error(message);
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                    if(request.getAttribute("errorNoCreateSeq") == null )
                        request.setAttribute("errorNoCreateSeq", "Secuencia No creada: " + aes);
                }
            }
            sRet = "find";

        }
        /** Metodo para regresar a la busqueda*/
        if ("find".equals(sRet)) {
            //HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

        CfdSeriesFoliosDO doRow = (CfdSeriesFoliosDO)sourceDO;
        CatSeriesFoliosForm formaSf = (CatSeriesFoliosForm)form;
        formaSf.setSfId4e(Long.toString(doRow.getSerieTransactionId()));
        formaSf.setSfNomSerie4e(doRow.getSerieName());
        formaSf.setSfIniFolio4e(doRow.getStartFolio());
        formaSf.setSfFinFolio4e(doRow.getEndFolio());
        formaSf.setSfAñoAprobacion4e(Long.toString(doRow.getSerieAnoAprobacion()));
        formaSf.setSfNumCertificado4e(doRow.getNumberCertificate());
        formaSf.setSfNumAprobacion4e(Long.toString(doRow.getSerieNumeroAprobacion()));
        formaSf.setSfPathCert4e(doRow.getCertPath());
        formaSf.setSfPathKey4e(doRow.getKeyPath());
        formaSf.setSfPwdKey4e(doRow.getPasswordKey());
        formaSf.setSfFolioNext4e(doRow.getFolioNext());
        formaSf.setSfEstatus4e(doRow.getStatus());
        formaSf.setSfInvSysDesc4e(Long.toString(doRow.getInsysId()));      

       

    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)CfdSeriesFoliosDAO.select((CfdSeriesFoliosDO)doFilter, 
                                                          (CfdSeriesFoliosDO)null, 
                                                          conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CfdSeriesFoliosDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CfdSeriesFoliosDO();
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
CfdSeriesFoliosDAO.insert((CfdSeriesFoliosDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }


    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatSeriesFoliosForm forma = (CatSeriesFoliosForm)form;
        CfdSeriesFoliosDO doRow = new CfdSeriesFoliosDO();
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());


        try {
            String sTmp = null;

            doRow.setStatus(Constants.PORACT);
            doRow.setCreatedUser(user.getUserId());
            doRow.setCreatedDatetime(dNow);

            if ((sTmp = forma.getSfNomSerie4e()) != null)
                doRow.setSerieName(sTmp);
            if ((sTmp = forma.getSfIniFolio4e()) != null && 
                sTmp.length() != 0) {
                doRow.setStartFolio(sTmp);
                doRow.setFolioNext(sTmp);
                doRow.setFolioActual(String.valueOf((Long.parseLong(doRow.getStartFolio()) - 
                                                     1)));
            }
            if ((sTmp = forma.getSfFinFolio4e()) != null && sTmp.length() != 0)
                doRow.setEndFolio(sTmp);
            if ((sTmp = forma.getSfAñoAprobacion4e()) != null && 
                sTmp.length() != 0)
                doRow.setSerieAnoAprobacion(Long.parseLong(sTmp));
            if ((sTmp = forma.getSfNumCertificado4e()) != null && 
                sTmp.length() != 0)
                doRow.setNumberCertificate(sTmp);
            if ((sTmp = forma.getSfNumAprobacion4e()) != null && 
                sTmp.length() != 0)
                doRow.setSerieNumeroAprobacion(Long.parseLong(sTmp));
            if ((sTmp = forma.getSfPathCert4e()) != null && sTmp.length() != 0)
                doRow.setCertPath(sTmp);
            if ((sTmp = forma.getSfPathKey4e()) != null && sTmp.length() != 0)
                doRow.setKeyPath(sTmp);
            if ((sTmp = forma.getSfPwdKey4e()) != null && sTmp.length() != 0)
                doRow.setPasswordKey(sTmp);
            if ((sTmp = forma.getSfInvSysDesc4e()) != null && 
                sTmp.length() != 0)
                doRow.setInsysId(Long.parseLong(sTmp));


        } catch (Exception e) {
            e.getMessage();
        }
        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CfdSeriesFoliosDAO.update((CfdSeriesFoliosDO)doRow, (CfdSeriesFoliosDO)doFilter, 
                          conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatSeriesFoliosForm forma = (CatSeriesFoliosForm)form;
        CfdSeriesFoliosDO doRow = new CfdSeriesFoliosDO();
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());
        try {
            String sTmp = null;
            doRow.setLastUpdateUser(user.getUserId());
            doRow.setLastUpdateDatetime(dNow);
            if ((sTmp = forma.getSfId4e()) != null && sTmp.length() != 0)
                doRow.setSerieTransactionId(Long.parseLong(sTmp));
            if ((sTmp = forma.getSfNomSerie4e()) != null && sTmp.length() != 0)
                doRow.setSerieName(sTmp);
            if ((sTmp = forma.getSfIniFolio4e()) != null && sTmp.length() != 0) {
                doRow.setStartFolio(sTmp);
                doRow.setFolioNext(sTmp);
                doRow.setFolioActual(String.valueOf((Long.parseLong(doRow.getStartFolio()) - 1)));
            }
            if ((sTmp = forma.getSfFinFolio4e()) != null && sTmp.length() != 0)
                doRow.setEndFolio(sTmp);
            if ((sTmp = forma.getSfAñoAprobacion4e()) != null && sTmp.length() != 0)
                doRow.setSerieAnoAprobacion(Long.parseLong(sTmp));
            if ((sTmp = forma.getSfNumCertificado4e()) != null && sTmp.length() != 0)
                doRow.setNumberCertificate(sTmp);
            if ((sTmp = forma.getSfNumAprobacion4e()) != null && sTmp.length() != 0)
                doRow.setSerieNumeroAprobacion(Long.parseLong(sTmp));
            if ((sTmp = forma.getSfPathCert4e()) != null && sTmp.length() != 0)
                doRow.setCertPath(sTmp);
            if ((sTmp = forma.getSfPathKey4e()) != null && sTmp.length() != 0)
                doRow.setKeyPath(sTmp);
            if ((sTmp = forma.getSfPwdKey4e()) != null && sTmp.length() != 0)
                doRow.setPasswordKey(sTmp);
            if ((sTmp = forma.getSfInvSysDesc4e()) != null && sTmp.length() != 0)
                doRow.setInsysId(Long.parseLong(sTmp));
            if ((sTmp = forma.getSfEstatus4e()) != null && sTmp.length() != 0)
                doRow.setStatus(sTmp);

        } catch (Exception e) {
            e.getMessage();
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        CfdSeriesFoliosDO doRow = new CfdSeriesFoliosDO();
        CatSeriesFoliosForm forma = (CatSeriesFoliosForm)form;
        doRow.setSerieTransactionId(Long.parseLong(forma.getSfId4e()));
        return doRow;
    }


    // Eliminar o deshabilitar

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatSeriesFoliosVO doRow = new CatSeriesFoliosVO();
                CatSeriesFoliosVO doFilter = (CatSeriesFoliosVO)it.next();
                doRow.setStatus(Constants.INACTIV);
                iRet = CfdSeriesFoliosDAO.update(doRow, doFilter, conGlobal);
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
            CatSeriesFoliosVO doFilter = new CatSeriesFoliosVO();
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

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {

        List lRet = null;
        try {
            lRet = 
CfdSeriesFoliosDAO.getSeriesFoliosVO(doFilter, "INS.INSYS_DESCRIPTION,SF.SERIE_NAME,SF.START_FOLIO, SF.SERIE_ANO_APROBACION, SF.NUMBER_CERTIFICATE, SF.INSYS_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatSeriesFoliosVO voRet = new CatSeriesFoliosVO();
        CatSeriesFoliosForm forma = (CatSeriesFoliosForm)form;
        String sTmp = null;
        try {

            /*if ((sTmp = forma.getSfInvSysDesc()) != null && sTmp.length() != 0)
                voRet.setInsysDescription(sTmp); */
            if ((sTmp = forma.getSfNomSerie()) != null && sTmp.length() != 0)
                voRet.setSerieName(sTmp);
            if ((sTmp = forma.getSfIniFolio()) != null && sTmp.length() != 0)
                voRet.setStartFolio(sTmp);
            if ((sTmp = forma.getSfFinFolio()) != null && sTmp.length() != 0)
                voRet.setEndFolio(sTmp);
            if ((sTmp = forma.getSfAñoAprobacion()) != null && 
                sTmp.length() != 0)
                voRet.setSerieAnoAprobacion(Long.parseLong(sTmp));
            if ((sTmp = forma.getSfNumCertificado()) != null && 
                sTmp.length() != 0)
                voRet.setNumberCertificate(sTmp);
            if ((sTmp = forma.getSfNumAprobacion()) != null && 
                sTmp.length() != 0)
                voRet.setSerieNumeroAprobacion(Long.parseLong(sTmp));

            if ((sTmp = forma.getSfEstatus()) != null && sTmp.length() != 0 && 
                !Constants.TODO.equals(sTmp))
                voRet.setStatus(sTmp);

            if ((sTmp = forma.getSfInvSysDesc()) != null && sTmp.length() != 0)
                if (!sTmp.startsWith("-1")) {
                    //voRet.setInsysId(CfdSeriesFoliosDAO.getTipoInSysNumero(sTmp));           
                    voRet.setInsysId(Long.parseLong(sTmp));
                }
        } catch (Exception e) {
            e.getMessage();
        }
        return voRet;
    }

    protected boolean tieneAcceso(String path, FormBase form, UserSession user, 
                                  HttpServletRequest request) {
        return true;
    }


    /** Metodo que despliega los combos de estatus y invoice system*/
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("folioserie.status") == null)
            sesion.setAttribute("folioserie.status", 
                                (Object)Constants.getStatusSerie());
        if (sesion.getAttribute("folioserieEdicion.tipoStatus") == null)
            sesion.setAttribute("folioserieEdicion.tipoStatus", 
                                (Object)Constants.getStatusSerie4e());
        try {
            if (sesion.getAttribute("sfInvSys") == null) {
                List lTmp = CfdSeriesFoliosDAO.getInsys();
                CatSeriesFoliosVO dotmp = new CatSeriesFoliosVO();
                dotmp.setInsysId(-1);
                dotmp.setInsysDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sfInvSys", (Object)lTmp);
            }

            if (sesion.getAttribute("sfInvSys4e") == null) {
                List lTmp = CfdSeriesFoliosDAO.getInsys();
                sesion.setAttribute("sfInvSys4e", (Object)lTmp);
            }

        } catch (SQLException e) {
            e.getMessage();
        }
    }
}