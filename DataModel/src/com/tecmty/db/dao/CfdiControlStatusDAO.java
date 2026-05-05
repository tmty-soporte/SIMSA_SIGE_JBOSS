package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CashDeskDO;
import com.tecmty.db.bean.CfdiControlStatusDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class CfdiControlStatusDAO extends DataAccessObject {
    private static final CfdiControlStatusDO Status = new CfdiControlStatusDO();
    private static final String STATUS_BY_FOL = 
        "SELECT STATUS FROM CFDI_CONTROL_STATUS WHERE ACC_ID is null AND FOL_ID = ? AND STATUS = ?";
    private static final String STATUS_BY_ACC = 
        "SELECT STATUS FROM CFDI_CONTROL_STATUS WHERE ACC_ID = ? AND FOL_ID is null AND STATUS = ?";

    public CfdiControlStatusDAO() {
    }

    public static int insert(CfdiControlStatusDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CfdiControlStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Status, doFilter, conGlobal, new ConnectorVO());
    }

    public static void insertaEstado(String status, String acc, 
                                     String folio) throws SQLException {
        //TODO INSERTAR
        CfdiControlStatusDO doRow = new CfdiControlStatusDO();
        doRow = fillDoRow(status, acc, folio, doRow);
        insert(doRow, null);
    }

    public static CfdiControlStatusDO fillDoRow(String status, String acc, 
                                            String folio, 
                                            CfdiControlStatusDO doRow) {
        doRow.setAccId(acc.length() > 0 ? acc : null);
        doRow.setStatus(status);
        doRow.setFolId(folio.length() > 0 ? folio : null);
        return doRow;
    }

    public static void borrarEstado(String accId, String status, 
                                    String folio) throws SQLException {
        CfdiControlStatusDO doRow = new CfdiControlStatusDO();
        doRow = fillDoRow(status, accId, folio, doRow);
        delete(doRow, null);
    }

    public static String getStatus(String acc, String folio, 
                                   String status) throws SCAException {
        String dato = "";
        List lParams = new ArrayList();
        lParams.add(acc.length() > 0 ? acc : folio);
        lParams.add(status);
        List lTmp;
        try{
        lTmp = DataAccessObject.select(acc.length() > 0 ? STATUS_BY_ACC : STATUS_BY_FOL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            dato = String.valueOf(hmRow.get("STATUS"));
        }
        }catch(SQLException e){
            throw new SCAException("Error al obtener el estatus de la cuenta" + e.getMessage());
        }
        return dato;

    }
    
    public static int update(CfdiControlStatusDO doNewVal, CfdiControlStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, conVO);
    }
}