package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceCanceledDO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.dao.CfdiLogErrorDAO;
import com.tecmty.db.dao.HisInvoiceCanceledDAO;
import com.tecmty.db.dao.HisInvoiceDAO;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CancelaMultCFDIMngr {
    private static Log log = LogFactory.getLog(CancelaMultCFDIMngr.class);

    public CancelaMultCFDIMngr() {
    }
    
    public static void main(String args[]) {
        Date dNow = new Timestamp(System.currentTimeMillis());
        String sNumberProcess = "8452";
        long lNumberProcess = 0;
        /*
         * 1.- Insertar el reg de HIS_INVOICE en la tabla de cancelados
         * 2.- Borrar el reg de HIS_INVOICE
         */
        Connection con = null;
        try {
            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(con);
            int i=0;    
            //List lTmp = getUUIDToCancell(sNumberProcess);
            List lTmp = getUUIDToCancellHardCode();
            //Itera los UUID a cancelar 
            for(Iterator it = lTmp.iterator(); it.hasNext();){
                log.debug("***************************************************");
                log.debug("                PROCESO " + (++i) + "  DE  " + lTmp.size());
                log.debug("***************************************************");
                HashMap hmTmp = (HashMap)it.next();
                
                //Esto es parte de la cancelacion HardCOde
                sNumberProcess = (String)hmTmp.get("PROCESS_INVOICE_NUM");
                
                procesaUUID(sNumberProcess, (String)hmTmp.get("ACC_ID"), (String)hmTmp.get("INVOICE_ID"), (String)hmTmp.get("UUID"), (String)hmTmp.get("USER_ID"), dNow, lNumberProcess, con);
            }
            
            //Se hace commit inmediatamente despues de cancelar la factura
            con.commit();
            //con.rollback();
            
        } catch (Exception e) {
            log.error("Error General: " + e.getMessage());
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException f) {
                log.debug(f.getMessage());
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.debug(e.getMessage());
            }
        }
    }
    
    public static void procesaUUID(String sNumberProcess, String accId, String invoiceId, String sUUID, String userId, Date dNow, long lNumberProcess, Connection con) throws Exception {
        /*
         * 1.- Insertar el reg de HIS_INVOICE en la tabla de cancelados
         * 2.- Borrar el reg de HIS_INVOICE
         */
        try {            
            //Elimina la Factura anterior
            cancelaCFDI(sNumberProcess, invoiceId, sUUID, userId, dNow, con);
            
            //Se hace commit inmediatamente despues de cancelar la factura
            con.commit();
            //con.rollback();
            
        } catch (Exception e) {
            log.error("Error Ajuste Factura (cancelacion): " + e.getMessage());
            log.error(e.getMessage());
            try {
                if (con != null)
                    con.rollback();
                
                if(e.getMessage().indexOf("CFDIERROR") != -1){//FIXME Validar la insercion
                    //Se guarda en bitacora de errores.
                    CfdiLogErrorDO doError = new CfdiLogErrorDO();
                    doError.setProcessInvoiceNum(lNumberProcess);
                    doError.setAccId( Long.parseLong( accId ) );
                    doError.setFolId(0L);
                    doError.setErrorDate(dNow);
                    doError.setErrorMessage(e.getMessage());
                    CfdiLogErrorDAO.insert(doError, null);
                }else{
                    //Guarda el Error en HIS_ERROR
                    GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, "AJUSTE DE FACTURA CANCELACION", "Accion de ajustar una Facturacion", null);
                }
            } catch (SQLException f) {
                log.debug(f.getMessage());
                throw new Exception(f.getMessage());
            }
        } 
    }
    
    public static List cancelaCFDI(String sNumberProcess, String invoiceId, String sUUID, String userId, Date dNow, Connection con)throws Exception{
        
        List lRet=new ArrayList();
        HisInvoiceDO doTmp = new HisInvoiceDO();
        doTmp.setInvoiceId(Long.parseLong(invoiceId) );
        
        //Busca la Factura a eliminar
        HisInvoiceDO invoiceDO = (HisInvoiceDO)HisInvoiceDAO.select(doTmp, null,con).get(0);

        //Inserta el registro de la factura en Facturas Canceladas
        HisInvoiceCanceledDO invCanDO = new HisInvoiceCanceledDO();
        invCanDO.setAccId(invoiceDO.getAccId());
        invCanDO.setAccDiameter(invoiceDO.getAccDiameter());
        invCanDO.setCacId(invoiceDO.getCacId());
        invCanDO.setClnId(invoiceDO.getClnId());
        invCanDO.setCutDate(invoiceDO.getCutDate());
        invCanDO.setDomiciliation(invoiceDO.getDomiciliation());
        invCanDO.setDueDate(invoiceDO.getDueDate());
        invCanDO.setDueMonths(invoiceDO.getDueMonths());
        invCanDO.setInvoiceId(invoiceDO.getInvoiceId());
        invCanDO.setLegal(invoiceDO.getLegal());
        invCanDO.setLocalization(invoiceDO.getLocalization());
        invCanDO.setLotId(invoiceDO.getLotId());
        invCanDO.setMetId(invoiceDO.getMetId());
        invCanDO.setPeriod(invoiceDO.getPeriod());
        //sRet[0] = invoiceDO.getPeriod();
        invCanDO.setProBalanceAmount(invoiceDO.getProBalanceAmount());
        invCanDO.setProBalanceApplied(invoiceDO.getProBalanceApplied());
        invCanDO.setRteId(invoiceDO.getRteId());
        invCanDO.setSubId(invoiceDO.getSubId());
        //sRet[1] = String.valueOf( invoiceDO.getSubId() );
        invCanDO.setSecId(invoiceDO.getSecId());
        //sRet[2] = String.valueOf( invoiceDO.getSecId() );
        invCanDO.setTacId(invoiceDO.getTacId());
        invCanDO.setCancellationUser(userId);
        invCanDO.setCancellationDate(dNow);
        
        //Cancela el folio con el SAT
        HashMap hmCancelaCFDI = CFDI2013Mngr.cancelaUUIDCFDI(Long.parseLong( invoiceId), sUUID, con,"INVOICE");
        if(((String)hmCancelaCFDI.get("CANCELADO")).equals("NO")){
            String sMessage = "CFDIERROR Error al Cancelar el CFDI: ";
            if( !((String)hmCancelaCFDI.get("ESTATUSUUID")).equals("") )
                sMessage += hmCancelaCFDI.get("ESTATUSUUID");
            else
                sMessage += hmCancelaCFDI.get("XML");
            throw new Exception(sMessage);
        }
        
        //Se almacena el XML respuesta de cancelacion
        invCanDO.setXmlResponse((String)hmCancelaCFDI.get("XML"));
        HisInvoiceCanceledDAO.insert(invCanDO, con);
        
        con.commit();
        
        //actualiza status
        List params = new ArrayList();
        params.add( Constants.FACTURA_CANCELADA );
        params.add( invoiceId ); 
        params.add( sNumberProcess );
        DataAccessObject.executeUpdate(UPDATE_STATUS_INVOICE, params, con, new ConnectorVO());
        
        return lRet;
    }
    
    private static final String UPDATE_STATUS_INVOICE =
        "UPDATE HIS_INVOICE_X_XML SET STATUS = ? WHERE INVOICE_ID = ? AND PROCESS_INVOICE_NUM = ? ";
    
    private static final String GET_UUID_TO_CANCELL = 
    "select TO_CHAR(ACC_ID) ACC_ID, TO_CHAR(HI.INVOICE_ID) INVOICE_ID, UUID, 'CARGA' USER_ID\n" + 
    "from his_invoice_x_xml hixml\n" + 
    "inner join his_invoice hi on (hi.invoice_id = hixml.invoice_id)\n" + 
    "where PROCESS_INVOICE_NUM = ? " +
    "AND STATUS != ? ";
    
    private static List getUUIDToCancell(String sProcessInvoiceNum) throws Exception{
        List lParams = new ArrayList();
        lParams.add(sProcessInvoiceNum);
        lParams.add(Constants.FACTURA_CANCELADA);
        return DataAccessObject.select( GET_UUID_TO_CANCELL, lParams, null, new ConnectorVO() );
    }
    
    private static final String GET_LAST_MONTH_HARCODE = 
    "select TO_CHAR(ACC_ID) ACC_ID, TO_CHAR(HI.INVOICE_ID) INVOICE_ID, UUID, 'CARGA' USER_ID, TO_CHAR(hixml.PROCESS_INVOICE_NUM) PROCESS_INVOICE_NUM\n" + 
    "from his_invoice_x_xml hixml\n" + 
    "inner join his_invoice hi on (hi.invoice_id = hixml.invoice_id)\n" + 
    "where 1=1\n" + 
    "and process_invoice_num in (8253,8254)\n" + 
    "AND STATUS = 'POR CANCELAR'";
    
    private static List getUUIDToCancellHardCode() throws Exception{
        List lParams = new ArrayList();
        return DataAccessObject.select( GET_LAST_MONTH_HARCODE, lParams, null, new ConnectorVO() );
    }
}
