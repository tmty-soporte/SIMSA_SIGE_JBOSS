package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.ConditioningsDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MetersDO;
import com.tecmty.db.bean.MetersVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.struts.form.DashboardForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.MicromedicionForm;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;


public class DashboardMngr {
    private static Log log = LogFactory.getLog(DashboardMngr.class);
    
    private static final String GET_HOUR =
    "select to_char(sysdate, 'DD/MM/YYYY HH24:MI:SS') HORA\n" + 
    "from dual";
    
    private static final String GET_OT_INFO_1 = 
    "select case\n" + 
    "        when wo_type = 1\n" + 
    "        then 'Corte'\n" + 
    "        else \n" + 
    "            case\n" + 
    "                when wo_type = 2\n" + 
    "                then 'Reconexión'\n" + 
    "                else 'Inst. Dispositivo Limitador'\n" + 
    "            end\n" + 
    "        end TIPO\n" + 
    "        , count(*) REGS\n" + 
    "from work_order\n" + 
    "where 1=1\n" + 
    "and wo_status in ('POR IMPRIMIR','EN CAMPO')\n" + 
    "group by wo_type\n" + 
    "UNION ALL\n" + 
    "select JOB_DESCRIPTION TIPO, count(*) REGS\n" + 
    "from micro_med mm\n" + 
    "inner join CAT_JOBS_MICRO JM on (MM.JOB_ID = JM.JOB_ID)\n" + 
    "where 1=1\n" + 
    "and mic_status in ('POR IMPRIMIR', 'EN CAMPO')\n" + 
    "GROUP BY JOB_DESCRIPTION";
    
    private static final String GET_OT_INFO_2 = 
    "SELECT S.SUB_NAME, count(*) REGS\n" + 
    "FROM (\n" + 
    "    select acc_id\n" + 
    "    from work_order\n" + 
    "    where 1=1\n" + 
    "    and wo_status in ('POR IMPRIMIR','EN CAMPO')\n" + 
    "    UNION ALL\n" + 
    "    select mm.acc_id\n" + 
    "    from micro_med mm\n" + 
    "    where 1=1\n" + 
    "    and mic_status in ('POR IMPRIMIR', 'EN CAMPO')\n" + 
    ") ACC\n" + 
    "INNER JOIN ACCOUNTS A ON (A.ACC_ID = ACC.ACC_ID)\n" + 
    "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID)\n" + 
    "INNER JOIN SUBSYSTEM S ON (L.SUB_ID = S.SUB_ID )\n" + 
    "GROUP BY S.SUB_ID, SUB_NAME\n" + 
    "ORDER BY S.SUB_ID";
    
    private static final String GET_OT_ATENDIDAS = 
    "select case\n" + 
    "        when wo_type = 1\n" + 
    "        then 'Corte'\n" + 
    "        else \n" + 
    "            case\n" + 
    "                when wo_type = 2\n" + 
    "                then 'Reconexión'\n" + 
    "                else 'Inst. Dispositivo Limitador'\n" + 
    "            end\n" + 
    "        end TIPO\n" + 
    "        , count(*) regs\n" + 
    "from work_order\n" + 
    "where 1=1\n" + 
    "and wo_status in ('TERMINADA')\n" + 
    "and realization_date = trunc(sysdate) \n" + 
    "    OR CAPTURE_DATE between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "group by wo_type\n" + 
    "UNION ALL\n" + 
    "select JOB_DESCRIPTION TIPO, count(*) regs\n" + 
    "from micro_med mm\n" + 
    "inner join CAT_JOBS_MICRO JM on (MM.JOB_ID = JM.JOB_ID)\n" + 
    "where 1=1\n" + 
    "and mic_status in ('TERMINADA')\n" + 
    "and mic_execution_date = trunc(sysdate) \n" + 
    "group BY JOB_DESCRIPTION";

    private static final String GET_LECTURAS_INTEGRADAS =
    "WITH LECTURAS AS(\r\n"
    + "    select l.rdr_id, l.sub_id, l.sec_id, r.subroute_id, l.acc_id--count(l.acc_id) lecturas \r\n"
    + "    from lectures l\r\n"
    + "    left join routes r on (l.acc_id = r.acc_id)\r\n"
    + "    where 1=1 \r\n"
    + "    and ccal_id > to_char(add_months(sysdate, -2), 'YYYYMM') \r\n"
    + "    and lect_date between trunc(sysdate) and trunc(sysdate+1) \r\n"
    + ")\r\n"
    + "SELECT COUNT(*) CUENTAS, COUNT(LECTOM.ACC_ID) LECTURAS, " +
    "CASE \r\n"
    + "        WHEN COUNT(*) > 0\r\n"
    + "            THEN ROUND( ((COUNT(LECTOM.ACC_ID) * 100) / COUNT(*) ) )\r\n"
    + "            ELSE 0\r\n"
    + "        END PORCENTAJE \n"
    + "FROM ROUTES RO\r\n"
    + "LEFT JOIN LECTURAS LECTOM ON (RO.ACC_ID = LECTOM.ACC_ID)\r\n"
    + "WHERE 1=1\r\n"
    + "AND EXISTS (\r\n"
    + "    select 1 \r\n"
    + "    FROM LECTURAS LEC\r\n"
    + "    WHERE 1=1\r\n"
    + "    AND LEC.SUB_ID = RO.SUB_ID\r\n"
    + "    AND LEC.SEC_ID = RO.ROUTE_ID\r\n"
    + "    AND LEC.SUBROUTE_ID = RO.SUBROUTE_ID\r\n"
    + ")"
    ;
    
    private static final String GET_LECTURAS_INTEGRADAS_RDR = 
    "WITH LECTURAS AS(\n" + 
    "    select l.rdr_id, l.sub_id, l.sec_id, r.subroute_id, l.acc_id--count(l.acc_id) lecturas \n" + 
    "    from lectures l\n" + 
    "    left join routes r on (l.acc_id = r.acc_id)\n" + 
    "    where 1=1 \n" + 
    "    and ccal_id > to_char(add_months(sysdate, -2), 'YYYYMM') \n" + 
    "    and lect_date between trunc(sysdate) and trunc(sysdate+1) \n" + 
    ")\n" + 
    "SELECT RO.RDR_ID, COUNT(*) CUENTAS, COUNT(LECTOM.ACC_ID) LECTURAS, \n" +
    "CASE \n" +
    "        WHEN COUNT(*) > 0 \n" +
    "            THEN ROUND( ((COUNT(LECTOM.ACC_ID) * 100) / COUNT(*) ) ) \n" +
    "            ELSE 0 \n" +
    "        END PORCENTAJE \n" +
    "FROM ROUTES RO\n" + 
    "LEFT JOIN LECTURAS LECTOM ON (RO.ACC_ID = LECTOM.ACC_ID)\n" + 
    "WHERE 1=1\n" + 
    "AND EXISTS (\n" + 
    "    select 1 \n" + 
    "    FROM LECTURAS LEC\n" + 
    "    WHERE 1=1\n" + 
    "    AND LEC.SUB_ID = RO.SUB_ID\n" + 
    "    AND LEC.SEC_ID = RO.ROUTE_ID\n" + 
    "    AND LEC.SUBROUTE_ID = RO.SUBROUTE_ID\n" + 
    ")\n" + 
    "GROUP BY RO.RDR_ID";
    
     private static final String GET_LECTURAS_INTEGRADAS_TIPO_RDR =
     "select rdr_id, lect_capt_type tipo_registro, count(acc_id) lecturas\n" + 
     "from lectures\n" + 
     "where 1=1\n" + 
     "and ccal_id > to_char(add_months(sysdate, -2), 'YYYYMM') \n" + 
     "and lect_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
     //"and lect_date between to_date('06/10/2021','DD/MM/YYYY')  and to_date('06/10/2021'||' '||to_char(sysdate,'HH24:MI:SS'), 'DD/MM/YYYY HH24:MI:SS') \n" +
     "group by rdr_id, lect_capt_type";
    
    private static final String GET_LECTURAS_INTEGRADAS_TIPO =
    "select lect_capt_type tipo_registro, count(acc_id) lecturas\n" + 
    "from lectures\n" + 
    "where 1=1\n" + 
    "and ccal_id > TO_CHAR(ADD_MONTHS(SYSDATE,-2), 'YYYYMM') \n" + 
    "and lect_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    //"and lect_date between to_date('06/10/2021','DD/MM/YYYY')  and to_date('06/10/2021'||' '||to_char(sysdate,'HH24:MI:SS'), 'DD/MM/YYYY HH24:MI:SS') \n" +
    "group by lect_capt_type";
    
    
    private static final String GET_LECTURAS_INTEGRADAS_ANOMALIAS_INFO = 
    "select rdr_id, anm_description anomalia, count(acc_id) lecturas\n" + 
    "        from lectures l\n" + 
    "        inner join cat_anomalies anm on (l.anm_id = anm.anm_id)\n" + 
    "        where 1=1\n" + 
    "        and ccal_id > to_char(add_months(sysdate, -2), 'YYYYMM') \n" + 
    "        and lect_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "        group by rdr_id, anm_description";
    
    private static final String GET_LECTURAS_INTEGRADAS_ANOMALIAS = 
    "SELECT  ANOMALIA, sum(LECTURAS) lecturas\n" + 
    "FROM(\n" + 
    "    SELECT case when lecturas < ? \n" + 
    "            then 'OTROS'\n" + 
    "            else anomalia\n" + 
    "           end anomalia, lecturas\n" + 
    "    from (\n" + 
    "        select anm_description anomalia, count(acc_id) lecturas\n" + 
    "        from lectures l\n" + 
    "        inner join cat_anomalies anm on (l.anm_id = anm.anm_id)\n" + 
    "        where 1=1\n" + 
    "        and ccal_id > TO_CHAR(ADD_MONTHS(SYSDATE,-2), 'YYYYMM') \n" + 
    "        and lect_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    //"           and lect_date between to_date('06/10/2021','DD/MM/YYYY')  and to_date('06/10/2021'||' '||to_char(sysdate,'HH24:MI:SS'), 'DD/MM/YYYY HH24:MI:SS') \n" +
    "        group by anm_description\n" + 
    "    )\n" + 
    ")\n" + 
    "GROUP BY ANOMALIA\n" + 
    "order by 2 desc";
    
    private static final String GET_PAYMENT_HOUR =
    "with info as (\n" + 
    "    select to_char(payment_date, 'HH24') HORA, COUNT(*) regs \n" + 
    "    from payments\n" + 
    "    where 1=1\n" + 
    "    and payment_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "    and payment_status in ('APLICADO', 'POR APLICAR')\n" + 
    "    GROUP BY to_char(payment_date, 'HH24')\n" + 
    "), horamax as (\n" + 
    "    select max(hora) hora_max\n" + 
    "    from info\n" + 
    ")\n" + 
    "select HOUR_NAME, TO_CHAR(case \n" + 
    "                    when  HOUR_NAME <= horamax.hora_max\n" + 
    "                     then nvl(regs,0)\n" + 
    "                     else null\n" + 
    "                  end) regs\n" + 
    "from cat_hour ch\n" + 
    "left join info ON (info.HORA = CH.HOUR_NAME)\n" + 
    "inner join horamax on (1=1)\n" + 
    "order by 1";
    
    private static final String GET_PAYMENT_STORE =
    "select cps.store_description ESTABLECIMIENTO, COUNT(*) regs \n" + 
    "from payments p\n" + 
    "inner join CAT_PAYMENT_STORES cps on (P.store_id = cps.store_id) \n" + 
    "where 1=1\n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR')\n" + 
    "GROUP BY cps.store_description\n" + 
    "order by 1";
    
    private static final String GET_PAYMENT_TYPE =
    "select p.user_id FUENTE, count(*)regs\n" + 
    "from payments p\n" + 
    "where 1=1\n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR')\n" + 
    "and user_id in ('SMART', 'CPAMOVIL', 'INTERNET', 'MULTICOM', 'PAGOSDIGITALES', 'APPMOVIL')\n" + 
    "and payment_type not in ('CARGA ARCHIVO')\n" + 
    "group by p.user_id\n" + 
    "union all\n" + 
    "select 'CARGA ARCHIVO' FUENTE, count(*)regs\n" + 
    "from payments p\n" + 
    "where 1=1\n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR')\n" + 
    "and payment_type in ('CARGA ARCHIVO')\n" + 
    "union all\n" + 
    "select 'CAJA' FUENTE, count(*)regs\n" + 
    "from payments ptot\n" + 
    "where 1=1\n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR')\n" + 
    "and not exists (\n" + 
    "    select 1\n" + 
    "    from payments p1\n" + 
    "    where 1=1\n" + 
    "    and p1.payment_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "    and p1.payment_status in ('APLICADO', 'POR APLICAR')\n" + 
    "    and p1.user_id in ('SMART', 'CPAMOVIL', 'INTERNET', 'MULTICOM', 'PAGOSDIGITALES', 'APPMOVIL')\n" + 
    "    and p1.payment_type not in ('CARGA ARCHIVO')\n" + 
    "    and p1.payment_id = ptot.payment_id\n" + 
    ")\n" + 
    "and not exists (\n" + 
    "    select 2\n" + 
    "    from payments p2\n" + 
    "    where 1=1\n" + 
    "    and p2.payment_date between trunc(sysdate) and trunc(sysdate+1)\n" + 
    "    and p2.payment_status in ('APLICADO', 'POR APLICAR')\n" + 
    "    and p2.payment_type in ('CARGA ARCHIVO')\n" + 
    "    and p2.payment_id = ptot.payment_id \n" + 
    ")\n" + 
    "order by 2 desc";
    
    
    private static final String GET_LECTURES_HOUR =
    "with info as (\n" + 
    "    select to_char(lect_date, 'HH24') hora, count(*) lecturas\n" + 
    "    from LECTURES_HISTORY_TELEMETRY \n" + 
    "    where 1=1\n" + 
    "    and lect_date < to_date('01/10/2021'||' '||to_char(sysdate,'HH24:MI:SS'), 'DD/MM/YYYY HH24:MI:SS')\n" + 
    "    and valid = 1 \n" + 
    "    group by to_char(lect_date, 'HH24')\n" + 
    "), horamax as (\n" + 
    "    select max(hora) hora_max from info\n" + 
    ")\n" + 
    "select HOUR_NAME, to_char(case \n" + 
    "                    when  HOUR_NAME <= horamax.hora_max\n" + 
    "                     then nvl(lecturas,0)\n" + 
    "                     else null\n" + 
    "                  end) lecturas\n" + 
    "from cat_hour ch\n" + 
    "left join info ON (info.HORA = CH.HOUR_NAME)\n" + 
    "inner join horamax on (1=1)\n" + 
    "order by 1";
    
    
    private static String GET_PAYMENT_INFO = 
    "select TO_CHAR(PAYMENT_DATE,'HH24') HORA, cps.store_description ESTABLECIMIENTO, p.user_id FUENTE, count(*)REGS, SUM(P.PAYMENT_AMOUNT) MONTO \n" + 
    "from payments p\n" + 
    "inner join CAT_PAYMENT_STORES cps on (P.store_id = cps.store_id)  \n" + 
    "where 1=1 \n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1) \n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR') \n" + 
    "and user_id in ('SMART', 'CPAMOVIL', 'INTERNET', 'MULTICOM', 'PAGOSDIGITALES', 'APPMOVIL') \n" + 
    "and payment_type not in ('CARGA ARCHIVO') \n" + 
    "group by TO_CHAR(PAYMENT_DATE,'HH24'), cps.store_description, p.user_id \n" + 
    "union all \n" + 
    "select TO_CHAR(PAYMENT_DATE,'HH24') HORA, 'CoDi'||CHR(174) ESTABLECIMIENTO, 'CoDi'||CHR(174) FUENTE, count(*)REGS, SUM(P.PAYMENT_AMOUNT) MONTO \n" + 
    "from payments p\n" + 
    "inner join CAT_PAYMENT_STORES cps on (P.store_id = cps.store_id)  \n" + 
    "where 1=1 \n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1) \n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR') \n" + 
    "and user_id in ('CODI') \n" + 
    "and payment_type not in ('CARGA ARCHIVO') \n" + 
    "group by TO_CHAR(PAYMENT_DATE,'HH24'), cps.store_description, p.user_id \n" + 
    "union all \n" + 
    "select TO_CHAR(PAYMENT_DATE,'HH24') HORA, cps.store_description ESTABLECIMIENTO, 'CARGA ARCHIVO' FUENTE, count(*)regs, SUM(P.PAYMENT_AMOUNT) MONTO \n" + 
    "from payments p \n" + 
    "inner join CAT_PAYMENT_STORES cps on (P.store_id = cps.store_id)  \n" + 
    "where 1=1 \n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1) \n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR') \n" + 
    "and payment_type in ('CARGA ARCHIVO') \n" + 
    "GROUP BY TO_CHAR(PAYMENT_DATE,'HH24'), cps.store_description\n" + 
    "union all \n" + 
    "select TO_CHAR(PAYMENT_DATE,'HH24') HORA, cps.store_description ESTABLECIMIENTO,  'CAJA' FUENTE, count(*)regs, SUM(PTOT.PAYMENT_AMOUNT) MONTO \n" + 
    "from payments ptot \n" + 
    "inner join CAT_PAYMENT_STORES cps on (ptot.store_id = cps.store_id)  \n" + 
    "where 1=1 \n" + 
    "and payment_date between trunc(sysdate) and trunc(sysdate+1) \n" + 
    "and payment_status in ('APLICADO', 'POR APLICAR') \n" + 
    "and not exists ( \n" + 
    "    select 1 \n" + 
    "    from payments p1 \n" + 
    "    where 1=1 \n" + 
    "    and p1.payment_date between trunc(sysdate) and trunc(sysdate+1) \n" + 
    "    and p1.payment_status in ('APLICADO', 'POR APLICAR') \n" + 
    "    and p1.user_id in ('SMART', 'CPAMOVIL', 'INTERNET', 'MULTICOM', 'PAGOSDIGITALES', 'APPMOVIL', 'CODI') \n" + 
    "    and p1.payment_type not in ('CARGA ARCHIVO') \n" + 
    "    and p1.payment_id = ptot.payment_id \n" + 
    ") \n" + 
    "and not exists ( \n" + 
    "    select 2 \n" + 
    "    from payments p2 \n" + 
    "    where 1=1 \n" + 
    "    and p2.payment_date between trunc(sysdate) and trunc(sysdate+1) \n" + 
    "    and p2.payment_status in ('APLICADO', 'POR APLICAR') \n" + 
    "    and p2.payment_type in ('CARGA ARCHIVO') \n" + 
    "    and p2.payment_id = ptot.payment_id  \n" + 
    ") \n" + 
    "GROUP BY TO_CHAR(PAYMENT_DATE,'HH24'), cps.store_description\n" + 
    "order by 2 desc";
    
    public static String getInfoGeneral() throws Exception{
    
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lParams = new ArrayList();
        
        
        /************************************************************************************************************************/
        
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSON = new JSONArray(); 
        
        for(Iterator it = DataAccessObject.select(GET_OT_INFO_1, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("tipo", hmTmp.get("TIPO") );
            objJSON.put("num", hmTmp.get("REGS"));
            
            arrayJSON.add( objJSON );
            
        }
        
        JSONObject resJSON = new JSONObject();
        resJSON.put("infoOT1", arrayJSON);
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSON2 = new JSONArray(); 
        
        for(Iterator it = DataAccessObject.select(GET_OT_INFO_2, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("subsistema", hmTmp.get("SUB_NAME") );
            objJSON.put("num", hmTmp.get("REGS"));
            
            arrayJSON2.add( objJSON );
            
        }
        
        resJSON.put("infoOT2", arrayJSON2);
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSONOTAtendida = new JSONArray(); 
         
        for(Iterator it = DataAccessObject.select(GET_OT_ATENDIDAS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
             
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("tipo", hmTmp.get("TIPO") );
            objJSON.put("num", hmTmp.get("REGS"));
            
            arrayJSONOTAtendida.add( objJSON );
             
        }
         
        resJSON.put("infoOTAtendida", arrayJSONOTAtendida);
         
        /************************************************************************************************************************/
        
        long loLectTom = 0;
        long loLectTomPorc = 0;
        List lLectTomadas = DataAccessObject.select(GET_LECTURAS_INTEGRADAS, lParams, null, new ConnectorVO());
        if(lLectTomadas.size() > 0){
        loLectTomPorc = ((Double) ((HashMap)lLectTomadas.get(0)).get("PORCENTAJE")).longValue();
        loLectTom = ((Double) ((HashMap)lLectTomadas.get(0)).get("LECTURAS")).longValue();
        }
        resJSON.put("infoLecturasTomadasPorcentaje", String.valueOf(loLectTomPorc));
        //resJSON.put("infoLecturasTomadas", String.valueOf(loLectTom));
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSON3 = new JSONArray(); 
        
        long loLects = 0;
        for(Iterator it = DataAccessObject.select(GET_LECTURAS_INTEGRADAS_TIPO, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            //objJSON.put("rdrId", hmTmp.get("RDR_ID") );
            objJSON.put("tipo", hmTmp.get("TIPO_REGISTRO") );
            objJSON.put("lecturas", hmTmp.get("LECTURAS"));
            
            loLects += ((Double)hmTmp.get("LECTURAS")).longValue();
            
            arrayJSON3.add( objJSON );
            
        }
        resJSON.put("infoLecturasTomadas2", arrayJSON3);
        resJSON.put("infoLecturasTomadas", String.valueOf(loLects));
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSONLectAnm = new JSONArray(); 
        
        lParams = new ArrayList();
        lParams.add( new Double ( (2.2 * loLects) / 100 ) );
        
        for(Iterator it = DataAccessObject.select(GET_LECTURAS_INTEGRADAS_ANOMALIAS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("anomalia", hmTmp.get("ANOMALIA") );
            objJSON.put("lecturas", hmTmp.get("LECTURAS"));
            
            arrayJSONLectAnm.add( objJSON );
            
        }
        resJSON.put("infoLecturasTomadasAnm", arrayJSONLectAnm);
        
        
        
        /************************************************************************************************************************/
        /*
        JSONArray arrayJSON4 = new JSONArray(); 
        lParams = new ArrayList();
        
        for(Iterator it = DataAccessObject.select(GET_PAYMENT_HOUR, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("hora", hmTmp.get("HOUR_NAME") );
            objJSON.put("pagos", hmTmp.get("REGS"));
            
            arrayJSON4.add( objJSON );
            
        }
        resJSON.put("infoPagosHora", arrayJSON4);
        */
        /************************************************************************************************************************/
        /*
        JSONArray arrayJSON5 = new JSONArray(); 
        
        for(Iterator it = DataAccessObject.select(GET_PAYMENT_STORE, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("establecimiento", hmTmp.get("ESTABLECIMIENTO") );
            objJSON.put("pagos", hmTmp.get("REGS"));
            
            arrayJSON5.add( objJSON );
            
        }
        resJSON.put("infoPagosEstablecimiento", arrayJSON5);
        
        */
        /************************************************************************************************************************/
        /*
        JSONArray arrayJSONPagoTipo = new JSONArray(); 
        
        for(Iterator it = DataAccessObject.select(GET_PAYMENT_TYPE, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("fuente", hmTmp.get("FUENTE") );
            objJSON.put("pagos", hmTmp.get("REGS"));
            
            arrayJSONPagoTipo.add( objJSON );
            
        }
        resJSON.put("infoPagosTipo", arrayJSONPagoTipo);
        */
        
        JSONArray arrayJSONPagoGeneral = new JSONArray(); 
        lParams = new ArrayList();
        
        for(Iterator it = DataAccessObject.select(GET_PAYMENT_INFO, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
        
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("hora", hmTmp.get("HORA") );
            objJSON.put("establecimiento", hmTmp.get("ESTABLECIMIENTO") );
            objJSON.put("fuente", hmTmp.get("FUENTE") );
            objJSON.put("pagos", hmTmp.get("REGS"));
            objJSON.put("monto", hmTmp.get("MONTO"));
            
            arrayJSONPagoGeneral.add( objJSON );
        
        }
        resJSON.put("infoPagoGeneral", arrayJSONPagoGeneral);
        
        String sSQL = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'DASH_GEN_TIME_AJX'";
        
        lParams = new ArrayList();
        String iTime = (String)((HashMap)DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).get(0)).get("VALUE");
                
        resJSON.put("result", "true");
        resJSON.put("fecha", sHora );
        resJSON.put("interval", iTime );
        resJSON.put("dashboardName", "GENERAL" );
        
        return resJSON.toJSONString();
        
    }
    
    
    public static String getMedicionInfo(String hostName) throws Exception{
    
        Date dNow = new Timestamp(System.currentTimeMillis());
        List lParams = new ArrayList();
        JSONObject resJSON = new JSONObject();
        
        /************************************************************************************************************************/
        
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        
        /************************************************************************************************************************/
        /*
        long loLectTom = 0;
        long loLectTomPorc = 0;
        List lLectTomadas = DataAccessObject.select(GET_LECTURAS_INTEGRADAS, lParams, null, new ConnectorVO());
        if(lLectTomadas.size() > 0){
        loLectTomPorc = ((Double) ((HashMap)lLectTomadas.get(0)).get("PORCENTAJE")).longValue();
        loLectTom = ((Double) ((HashMap)lLectTomadas.get(0)).get("LECTURAS")).longValue();
        }
        resJSON.put("infoLecturasTomadasPorcentaje", String.valueOf(loLectTomPorc));
        //resJSON.put("infoLecturasTomadas", String.valueOf(loLectTom));
        */
        JSONArray arrayJSONLectRdr = new JSONArray();
        long loLectTom = 0;
        long loLectTomPorc = 0;
        for(Iterator it = DataAccessObject.select(GET_LECTURAS_INTEGRADAS_RDR, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("rdrId", hmTmp.get("RDR_ID") );
            objJSON.put("porcentaje", hmTmp.get("PORCENTAJE") );
            objJSON.put("lecturas", hmTmp.get("LECTURAS"));
            objJSON.put("cuentas", hmTmp.get("CUENTAS"));
            
            
            arrayJSONLectRdr.add( objJSON );
            
        }
        resJSON.put("infoLecturasRdr", arrayJSONLectRdr );        
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSON3 = new JSONArray(); 
        
        long loLects = 0;
        for(Iterator it = DataAccessObject.select(GET_LECTURAS_INTEGRADAS_TIPO_RDR, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("rdrId", hmTmp.get("RDR_ID") );
            objJSON.put("tipo", hmTmp.get("TIPO_REGISTRO") );
            objJSON.put("lecturas", hmTmp.get("LECTURAS"));
            
            loLects += ((Double)hmTmp.get("LECTURAS")).longValue();
            
            arrayJSON3.add( objJSON );
            
        }
        resJSON.put("infoLecturasTomadas2", arrayJSON3);
        //resJSON.put("infoLecturasTomadas", String.valueOf(loLects));
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSONLectAnm = new JSONArray(); 
        
        lParams = new ArrayList();
        //lParams.add( new Double ( (2.2 * loLects) / 100 ) );
        
        for(Iterator it = DataAccessObject.select(GET_LECTURAS_INTEGRADAS_ANOMALIAS_INFO, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("rdrId", hmTmp.get("RDR_ID") );
            objJSON.put("anomalia", hmTmp.get("ANOMALIA") );
            objJSON.put("lecturas", hmTmp.get("LECTURAS"));
            
            arrayJSONLectAnm.add( objJSON );
            
        }
        resJSON.put("infoLecturasTomadasAnm", arrayJSONLectAnm);
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSON4 = new JSONArray(); 
        lParams = new ArrayList();
        
        for(Iterator it = DataAccessObject.select(GET_LECTURES_HOUR, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("hora", hmTmp.get("HOUR_NAME") );
            objJSON.put("lecturas", hmTmp.get("LECTURAS"));
            
            arrayJSON4.add( objJSON );
            
        }
        resJSON.put("infoLecturasHora", arrayJSON4);
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSONMetMap = new JSONArray(); 
        
        for(Iterator it = DataAccessObject.select(GET_METER_STATUS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("accId", hmTmp.get("ACC_ID") );
            objJSON.put("color", hmTmp.get("COLOR") );
            objJSON.put("latitude", hmTmp.get("LECT_GEOLATITUDE"));
            objJSON.put("longitude", hmTmp.get("LECT_GEOLONGITUDE"));
            
            arrayJSONMetMap.add( objJSON );
            
        }
        
        
        resJSON.put("infoMetStatus", arrayJSONMetMap);
        
        /************************************************************************************************************************/
        
         JSONArray arrayJSONMetVar = new JSONArray(); 
         
         for(Iterator it = DataAccessObject.select(GET_METER_VARIATION, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
             
             HashMap hmTmp = (HashMap) it.next();
             
             JSONObject objJSON = new JSONObject();
             objJSON.put("accId", hmTmp.get("ACC_ID") );
             objJSON.put("variacion", hmTmp.get("CONSUMPTION_VARIATION") );
             objJSON.put("latitude", hmTmp.get("LECT_GEOLATITUDE"));
             objJSON.put("longitude", hmTmp.get("LECT_GEOLONGITUDE"));
             objJSON.put("name", hmTmp.get("NAME") );
             objJSON.put("cliDir", hmTmp.get("CLIENTE_DIRECCION") );
             objJSON.put("loc", hmTmp.get("LOT_LOCATION_NUM") );
             objJSON.put("lecDate", hmTmp.get("LECT_DATE") );
             
             arrayJSONMetVar.add( objJSON );
             
         }
         
         
         resJSON.put("infoMetVariation", arrayJSONMetVar);
         
         /************************************************************************************************************************/
        
         JSONArray arrayJSONRdr = new JSONArray(); 
        
            lParams = new ArrayList();
            lParams.add( hostName );
            lParams.add( Constants.IMAGES_ANM_PATH );
         
         for(Iterator it = DataAccessObject.select(GET_RDR_STATUS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
             
             HashMap hmTmp = (HashMap) it.next();
             
             JSONObject objJSON = new JSONObject();
             objJSON.put("rdrId", hmTmp.get("RDR_ID") );
             objJSON.put("nombre", hmTmp.get("NOMBRE") );
             objJSON.put("latitude", hmTmp.get("LECT_GEOLATITUDE"));
             objJSON.put("longitude", hmTmp.get("LECT_GEOLONGITUDE"));
             objJSON.put("accId", hmTmp.get("ACC_ID"));
             objJSON.put("fechaLectura", hmTmp.get("LECT_DATE"));
             objJSON.put("direccion", hmTmp.get("ADDRESS"));
             objJSON.put("periodo", hmTmp.get("CCAL_ID"));
             objJSON.put("lectura", hmTmp.get("LECT_LECTURE"));
             objJSON.put("anomalia", hmTmp.get("ANM_DESCRIPTION"));
             objJSON.put("urlImage", hmTmp.get("LECT_PHOTO_PATH"));
             
             arrayJSONRdr.add( objJSON );
             
         }
         
         
         resJSON.put("infoRdrStatus", arrayJSONRdr);
         
         /************************************************************************************************************************/
        String sSQL = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'DASH_MED_TIME_AJX'";
        
        lParams = new ArrayList();
        String iTime = (String)((HashMap)DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).get(0)).get("VALUE");
        
        resJSON.put("result", "true");
        resJSON.put("fecha", sHora );
        resJSON.put("interval", iTime );
        resJSON.put("dashboardName", "MEDICION" );
        
        
        return resJSON.toJSONString();
        
    }
    
    
    private static final String GET_METER_STATUS =
    "select to_char(lht.acc_id) acc_id, \n" + 
    "        case\n" + 
    "            when lht.valid = 1 and lht2.valid = 1\n" + 
    "                then 'VERDE'\n" + 
    "            when lht.valid = 0 and lht2.valid = 1\n" + 
    "                then 'AMARILLO'\n" + 
    "            when lht.valid = 0 and lht2.valid = 0\n" + 
    "                then 'ROJO'\n" + 
    "            else\n" + 
    "                'VERDE'\n" + 
    "        end color,\n" + 
    "        lht.LECT_GEOLATITUDE, lht.LECT_GEOLONGITUDE\n" + 
    "from LECTURES_HISTORY_TELEMETRY lht\n" + 
    "inner join  LECTURES_HISTORY_TELEMETRY lht2 on (lht.acc_id = lht2.acc_id and to_char(sysdate-(1/24),'HH24') = to_char(lht2.lect_date,'HH24'))\n" + 
    "where  1=1\n" + 
    "and to_char(sysdate,'HH24') = to_char(lht.lect_date,'HH24')\n" + 
    "and lht.lect_date < to_date('01/10/2021'||' '||to_char(sysdate,'HH24:MI:SS'), 'DD/MM/YYYY HH24:MI:SS')";
    
    private static final String GET_METER_VARIATION =
    "select lht.acc_id,         \n" + 
    "            lht.LECT_GEOLATITUDE, lht.LECT_GEOLONGITUDE, \n" + 
    "            consumption_variation, \n" + 
    "            DECODE (C.CLN_NAME,NULL,'',C.CLN_NAME || ' ') || \n" + 
    "            DECODE (C.CLN_LNAME_1,NULL,'',C.CLN_LNAME_1 || ' ') ||\n" + 
    "            DECODE (C.CLN_LNAME_2,NULL,'',C.CLN_LNAME_2) name,\n" + 
    "            CTS.STT_EQUIV|| ' '|| LOT.LOT_STREET||DECODE(LOT.LOT_STREET_NUM,NULL,'',' '||LOT.LOT_STREET_NUM)||DECODE(LOT.LOT_INT_NUM,NULL,'',' '||LOT.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(LOT.LOT_ZIP_CODE,NULL,'',' CP ' ||LOT.LOT_ZIP_CODE)|| ' '|| LOT.LOT_ORIENT AS CLIENTE_DIRECCION,\n" + 
    "            LPAD (LOT.SUB_ID, 2, '0') ||'-'|| LPAD (LOT.SEC_ID, 2, '0') ||'-'|| LOT.LOT_BLOCK  \n" + 
    "               ||'-'|| LOT.LOT_LOT ||'-'|| LOT.LOT_FRACTION AS LOT_LOCATION_NUM,\n" + 
    "               to_char(lht.LECT_DATE,'DD/MM/yyyy') LECT_DATE\n" + 
    "    from LECTURES_HISTORY_TELEMETRY lht \n" + 
    "    LEFT JOIN ACCOUNTS A ON (A.ACC_ID = lht.acc_id)\n" + 
    "            INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)  \n" + 
    "            INNER JOIN LOTS LOT ON(LOT.LOT_ID = A.LOT_ID)   \n" + 
    "            LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = LOT.RZN_ID)  \n" + 
    "            LEFT JOIN CAT_STREET_TYPES CTS ON (CTS.STT_ID = LOT.STT_ID) \n" + 
    "    where  1=1 \n" + 
    "    and to_char(sysdate,'HH24') = to_char(lht.lect_date,'HH24')";
    
    private static final String GET_RDR_STATUS =
    "WITH NOW_LECTURES AS(\n" + 
    "    select  RANK() OVER(PARTITION BY rdr_id ORDER BY lect_date DESC) ranking,\n" + 
    "            acc_id, rdr_id, ccal_id, lect_Date, anm_id, mbr_id, met_id, \n" + 
    "            lect_lecture, lect_geolatitude, lect_geolongitude, lect_photo \n" + 
    "    from lectures tmp \n" + 
    "    where 1=1 \n" + 
    "    and ccal_id > to_char(add_months(sysdate, -2), 'YYYYMM') \n" +
    "    and ( lect_geolatitude != 0 and lect_geolongitude != 0 ) \n" + 
    //"    and lect_date between to_date('06/10/2021 '||to_char(sysdate,'HH24'),'DD/MM/YYYY HH24')  and to_date('06/10/2021'||' '||to_char(sysdate,'HH24:MI:SS'), 'DD/MM/YYYY HH24:MI:SS') \n" + 
    "    and lect_date between sysdate - ( (select to_number(value) from general_parameters where name = 'DASH_MED_MINLECT') /1440) and sysdate  \n" + 
    ")\n" + 
    "SELECT lec.rdr_id, cu.NAME||' '||cu.lastname1 nombre, lec.LECT_GEOLATITUDE, lec.LECT_GEOLONGITUDE,\n" + 
    "        lec.acc_id, to_char(lec.LECT_DATE, 'DD/MM/YYYY HH24:MI:SS') LECT_DATE,LEC.CCAL_ID, LEC.LECT_LECTURE, CA.ANM_DESCRIPTION,\n" + 
    "        LOT.LOT_STREET||DECODE(LOT.LOT_STREET_NUM,NULL,'',' '||LOT.LOT_STREET_NUM)||DECODE(LOT.LOT_INT_NUM,NULL,'',' '||LOT.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(LOT.LOT_ZIP_CODE,NULL,'',' CP ' ||LOT.LOT_ZIP_CODE)|| ' '|| LOT.LOT_ORIENT AS ADDRESS,\n" + 
    "       CASE WHEN LEC.LECT_PHOTO IS NULL\n" + 
    "            THEN NULL \n" + 
    "            ELSE ? ||\n" + 
    "            (SELECT VALUE PATH2 FROM GENERAL_PARAMETERS WHERE NAME = ? )||\n" + 
    "                chr(38)||'accId='||LEC.ACC_ID||chr(38)||'cccPeriod='||LEC.CCAL_ID\n" + 
    "        END LECT_PHOTO_PATH \n" + 
    "FROM NOW_LECTURES lec\n" + 
    "inner join readers r on (lec.rdr_id = r.rdr_id) \n" + 
    "inner join cat_users cu on (cu.user_id = r.user_id) \n" + 
    "inner join accounts a on (lec.acc_id = a.acc_id)\n" + 
    "inner join lots lot on (lot.lot_id = a.lot_id)\n" + 
    "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = LOT.RZN_ID)\n" + 
    //"LEFT JOIN LECTURES_PHOTO LP ON (LEC.ACC_ID = LP.ACC_ID AND LEC.CCAL_ID = LP.CCAL_ID) \n" +
    "LEFT JOIN CAT_ANOMALIES CA ON (LEC.ANM_ID = CA.ANM_ID) \n" +
    "WHERE 1=1\n" + 
    "and ranking = 1\n" + 
    "order by rdr_id";
    
    
    public static String getMeterStatus()throws Exception{
        List lParams = new ArrayList();
        JSONObject resJSON = new JSONObject();
        
        /************************************************************************************************************************/
        
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        
        /************************************************************************************************************************/
        
        JSONArray arrayJSONMetMap = new JSONArray(); 
        
        for(Iterator it = DataAccessObject.select(GET_METER_STATUS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("accId", hmTmp.get("ACC_ID") );
            objJSON.put("color", hmTmp.get("COLOR") );
            objJSON.put("latitude", hmTmp.get("LECT_GEOLATITUDE"));
            objJSON.put("longitude", hmTmp.get("LECT_GEOLONGITUDE"));
            
            arrayJSONMetMap.add( objJSON );
            
        }
        
        
        resJSON.put("infoMetStatus", arrayJSONMetMap);
        
        resJSON.put("result", "true");
        
        
        return resJSON.toJSONString();
        
    }
    
    
    private static final String GET_INFO_LECTURES_WEEK =
    "with libros as (\n" + 
    "    select distinct l.rdr_id, r.rdr_id rdr_id2, l.sub_id, l.sec_id, r.subroute_id, l.ccal_id, trunc(l.lect_date) fecha\n" + 
    "    from lectures l\n" + 
    "    inner join routes r on (l.sub_id = r.sub_id and l.sec_id = r.route_id and l.acc_id = r.acc_id)\n" + 
    "    where 1=1\n" + 
    "    --and lect_date > trunc(sysdate)\n" + 
    "    and lect_date between TRUNC(sysdate, 'iw') and  ( TRUNC(sysdate, 'iw') + 7 - 1/86400 )\n" + 
    "    and ccal_id > '202108'\n" + 
    "    --and l.rdr_id = ?\n" + 
    "), info as (\n" + 
    "    select lib.rdr_id, cu.name||' '||cu.lastname1 rdr_name, lib.fecha, lib.sub_id, lib.sec_id, lib.subroute_id, lib.ccal_id, \n" + 
    "            r.acc_id, lec.acc_id acc_id_lec, lec.lect_lecture, lec.lect_date, lec.lect_capt_type,\n" + 
    "            to_char(a.met_id) met_id, a.mbr_id, lec.anm_id, anm.anm_description\n" + 
    "    from libros lib\n" + 
    "    inner join routes r on (lib.sub_id = r.sub_id and lib.sec_id = r.route_id and lib.subroute_id = r.subroute_id and r.acc_id is not null)\n" + 
    "    inner join accounts a on (a.acc_id = r.acc_id)\n" + 
    "    left join lectures lec on (lec.acc_id = r.acc_id and lib.ccal_id = lec.ccal_id)\n" + 
    "    left join cat_anomalies anm on (anm.anm_id = lec.anm_id)\n" + 
    "    inner join readers r on (lib.rdr_id = r.rdr_id)\n" + 
    "    inner join cat_users cu on (cu.user_id = r.user_id)\n" + 
    "    where 1=1  \n" + 
    "     --\n" + 
    ")\n" + 
    "select to_char(fecha,'DD/MM/YYYY') fecha, count(acc_id) acc_asignadas,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    info.met_id is not null and info.met_id != '0' \n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) cuentas_con_medidor,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    lect_lecture > 0 and (info.met_id is null or info.met_id = '0' )\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) lectura_sin_medidor,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    lect_lecture > 0 and (info.met_id is not null and info.met_id != '0' )\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) lectura_con_medidor,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when lect_lecture > 0\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end\n" + 
    "        ) con_lecturas,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    lect_lecture = 0 and anm_id != 0\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) lecturacero_con_anomalia\n" + 
    "from info\n" + 
    "group by to_char(fecha,'DD/MM/YYYY')" +
    "order by fecha asc";
    
    private static final String GET_INFO_RATE_WEEK =
    "select cr.rte_description tarifa, count(a.acc_id) cuentas_registradas, \n" + 
    "        count(decode(acc_status, 'ACTIVO',1,null)) cuentas_activas,\n" + 
    "        count(decode(acc_status, 'INACTIVO',1,null)) cuentas_inactivas,       \n" + 
    "        count( \n" + 
    "                case when acc_status = 'ACTIVO' and ( met_id is not null and met_id != '0')\n" + 
    "                then 1\n" + 
    "                else null\n" + 
    "                end\n" + 
    "                ) cuentas_activas_con_medidor,\n" + 
    "        count( \n" + 
    "                case when acc_status = 'ACTIVO' and ( met_id is null or met_id = '0')\n" + 
    "                then 1\n" + 
    "                else null\n" + 
    "                end\n" + 
    "                ) cuentas_activas_sin_medidor,\n" + 
    "        count ( \n" + 
    "                case when acc_status = 'ACTIVO' and r.acc_id is not null\n" + 
    "                    then 1\n" + 
    "                    else null\n" + 
    "                end\n" + 
    "                ) cuentas_en_ruta\n" + 
    "from accounts a\n" + 
    "left join routes r on (a.acc_id = r.acc_id)\n" + 
    "inner join cat_rates cr on (a.rte_id = cr.rte_id)\n" + 
    "where 1=1\n" + 
    "group by rte_description\n" + 
    "order by cr.rte_description asc";
    
    private static final String GET_INFO_SUPER_RDR = 
    "WITH LECTURS AS (\n" + 
    "    SELECT  \n" + 
    "    L.ACC_ID, RDR_ID, L.MBR_ID, L.MET_ID, LECT_LECTURE, H.CAC_ID, L.CCAL_ID  \n" + 
    "    FROM LECTURES L  \n" + 
    "    INNER JOIN HIS_INVOICE H ON (L.ACC_ID = H.ACC_ID AND L.CCAL_ID = H.CCC_PERIOD)  \n" + 
    "    --INNER JOIN ACCOUNTS H ON (L.ACC_ID = H.ACC_ID)  \n" + 
    "    WHERE 1=1  \n" + 
    "    AND L.CCAL_ID = '202106'  \n" + 
    "    AND RDR_ID IN ((SELECT RDR_ID FROM READERS WHERE 1=1))  \n" + 
    "), INFO AS( \n" + 
    "    SELECT L.RDR_ID, R.USER_ID, L.ACC_ID, LECT_LECTURE, L.CCAL_ID, (CASE WHEN (MET_ID IS NULL OR MET_ID = '0')  \n" + 
    "                        AND (LECT_LECTURE IS NULL OR LECT_LECTURE = '0' )  \n" + 
    "                        AND (CAC_ID != 7 AND CAC_ID != 8)  \n" + 
    "                  THEN 1  \n" + 
    "                  ELSE 0  \n" + 
    "                END) SIN_MEDIDOR_SIN_LECTURA,  \n" + 
    "        (CASE WHEN (MET_ID IS NULL OR MET_ID = '0')  \n" + 
    "                                AND (LECT_LECTURE IS NOT NULL AND LECT_LECTURE != '0' )  \n" + 
    "                                AND (CAC_ID != 7 AND CAC_ID != 8)  \n" + 
    "                          THEN 1  \n" + 
    "                          ELSE 0  \n" + 
    "                        END) SIN_MEDIDOR_CON_LECTURA,  \n" + 
    "        (CASE WHEN (MET_ID IS NOT NULL AND MET_ID != '0')  \n" + 
    "                                AND (LECT_LECTURE IS NULL OR LECT_LECTURE = '0' )  \n" + 
    "                                AND (CAC_ID != 7 AND CAC_ID != 8)  \n" + 
    "                          THEN 1  \n" + 
    "                          ELSE 0  \n" + 
    "                        END) CON_MEDIDOR_SIN_LECTURA,  \n" + 
    "        (CASE WHEN (MET_ID IS NOT NULL AND MET_ID != '0')  \n" + 
    "                                AND (LECT_LECTURE IS NOT NULL AND LECT_LECTURE != '0' )  \n" + 
    "                                AND (CAC_ID != 7 AND CAC_ID != 8)  \n" + 
    "                          THEN 1  \n" + 
    "                          ELSE 0  \n" + 
    "                        END) CON_MEDIDOR_CON_LECTURA,  \n" + 
    "        (CASE WHEN (CAC_ID = 7 OR CAC_ID = 8)  \n" + 
    "                          THEN 1  \n" + 
    "                          ELSE 0  \n" + 
    "                        END) SUSPENDIDAS  \n" + 
    "    FROM LECTURS L  \n" + 
    "    INNER JOIN READERS R ON (L.RDR_ID = R.RDR_ID)  \n" + 
    "    WHERE 1=1  \n" + 
    "    ORDER BY L.RDR_ID ASC  \n" + 
    "), TOTALES AS(  \n" + 
    "    SELECT RDR_ID, USER_ID, INFO.CCAL_ID,  \n" + 
    "        SUM( SIN_MEDIDOR_SIN_LECTURA )SIN_MEDIDOR_SIN_LECTURA,  \n" + 
    "        SUM( SIN_MEDIDOR_CON_LECTURA )SIN_MEDIDOR_CON_LECTURA,  \n" + 
    "        SUM( CON_MEDIDOR_SIN_LECTURA )CON_MEDIDOR_SIN_LECTURA,  \n" + 
    "        SUM( CON_MEDIDOR_CON_LECTURA )CON_MEDIDOR_CON_LECTURA,  \n" + 
    "        SUM( SUSPENDIDAS ) SUSPENDIDAS,  \n" + 
    "        COUNT(*)TOTAL_CUENTAS  \n" + 
    "    FROM INFO  \n" + 
    "    GROUP BY RDR_ID, USER_ID, INFO.CCAL_ID\n" + 
    ")  \n" + 
    "SELECT TO_CHAR(BR.SRDR_ID) SRDR_ID, SRDR_NAME, R.USER_ID,\n" + 
    "    T.CCAL_ID,  \n" + 
    "    SIN_MEDIDOR_SIN_LECTURA,  \n" + 
    "    SIN_MEDIDOR_CON_LECTURA,  \n" + 
    "    CON_MEDIDOR_SIN_LECTURA,  \n" + 
    "    CON_MEDIDOR_CON_LECTURA,  \n" + 
    "    SUSPENDIDAS, \n" + 
    "    TOTAL_CUENTAS, \n" + 
    "    ROUND(SIN_MEDIDOR_SIN_LECTURA * 100 /  TOTAL_CUENTAS,1) SM_SL,  \n" + 
    "    ROUND(SIN_MEDIDOR_CON_LECTURA * 100 /  TOTAL_CUENTAS,1) SM_CL,  \n" + 
    "    ROUND(CON_MEDIDOR_SIN_LECTURA * 100 /  TOTAL_CUENTAS,1) CM_SL,  \n" + 
    "    ROUND(CON_MEDIDOR_CON_LECTURA * 100 /  TOTAL_CUENTAS,1) CM_CL,  \n" + 
    "    ROUND(SUSPENDIDAS * 100 / TOTAL_CUENTAS,1) SUSPENDIDO  \n" + 
    "FROM TOTALES T  \n" + 
    "LEFT JOIN BI_READERS BR ON (T.RDR_ID = BR.RDR_ID)\n" + 
    "LEFT JOIN BI_SUPER_RDR SBR ON (SBR.SRDR_ID = BR.SRDR_ID)\n" + 
    "INNER JOIN READERS R ON (T.RDR_ID = R.RDR_ID)\n" + 
    "INNER JOIN CAT_USERS CU ON (R.USER_ID = CU.USER_ID) \n" + 
    "WHERE 1=1  \n" + 
    "ORDER BY SRDR_ID, T.USER_ID";
    
    public static String getComercialInfo(String rdr_id)throws Exception{
        List lParams = new ArrayList();
        JSONObject resJSON = new JSONObject();
        
        
        /************************************************************************************************************************/
        
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        /************************************************************************************************************************/
        JSONArray jsonLectWeek = new JSONArray(); 
        
        for(Iterator it = DataAccessObject.select(GET_INFO_LECTURES_WEEK, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("fecha", hmTmp.get("FECHA") );
            objJSON.put("asignadas", hmTmp.get("ACC_ASIGNADAS") );
            objJSON.put("cuentasConMedidor", hmTmp.get("CUENTAS_CON_MEDIDOR"));
            objJSON.put("lecturaSinMedidor", hmTmp.get("LECTURA_SIN_MEDIDOR"));
            objJSON.put("lecturaConMedidor", hmTmp.get("LECTURA_COM_MEDIDOR"));
            objJSON.put("conLectura", hmTmp.get("CON_LECTURAS"));
            objJSON.put("lecturaCeroConAnomalia", hmTmp.get("LECTURACERO_CON_ANOMALIA"));
            
            jsonLectWeek.add( objJSON );
            
        }
        
        resJSON.put("infoLectWeek", jsonLectWeek);
        
        /************************************************************************************************************************/
        
         lParams = new ArrayList();
         
         /************************************************************************************************************************/
         long rdr=0;
         if(rdr_id!=null){
           rdr  = ((long)Double.parseDouble(rdr_id));
         }
          
         /************************************************************************************************************************/
         lParams.add(new Long(rdr));
         JSONArray jsonRDRWeek = new JSONArray(); 
         
         for(Iterator it = DataAccessObject.select(GET_INFO_RDR_WEEK, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
             
             HashMap hmTmp = (HashMap) it.next();
             
             JSONObject objJSON = new JSONObject();
             objJSON.put("fecha", hmTmp.get("FECHA") );
             objJSON.put("asignadas", hmTmp.get("ACC_ASIGNADAS") );
             objJSON.put("cuentasConMedidor", hmTmp.get("CUENTAS_CON_MEDIDOR"));
             objJSON.put("lecturaSinMedidor", hmTmp.get("LECTURA_SIN_MEDIDOR"));
             objJSON.put("lecturaConMedidor", hmTmp.get("LECTURA_COM_MEDIDOR"));
             objJSON.put("conLectura", hmTmp.get("CON_LECTURAS"));
             objJSON.put("lecturaCeroConAnomalia", hmTmp.get("LECTURACERO_CON_ANOMALIA"));
             
             jsonRDRWeek.add( objJSON );
             
         }
         
         resJSON.put("infoRDRWeek", jsonRDRWeek);
        
        /************************************************************************************************************************/
        
         /************************************************************************************************************************/
         
          lParams = new ArrayList();
          
          /************************************************************************************************************************/
           
          /************************************************************************************************************************/
          /*JSONArray jsonRateWeek = new JSONArray(); 
          
          for(Iterator it = DataAccessObject.select(GET_INFO_RATE_WEEK, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
              
              HashMap hmTmp = (HashMap) it.next();
              
              JSONObject objJSON = new JSONObject();
              objJSON.put("tarifa", hmTmp.get("TARIFA") );
              objJSON.put("registradas", hmTmp.get("CUENTAS_REGISTRADAS") );
              objJSON.put("cuentasActivas", hmTmp.get("CUENTAS_ACTIVAS"));
              objJSON.put("cuentasInactivas", hmTmp.get("CUENTAS_INACTIVAS"));
              objJSON.put("CuentasActConMedidor", hmTmp.get("CUENTAS_ACTIVAS_CON_MEDIDOR"));
              objJSON.put("CuentasActSinMedidor", hmTmp.get("CUENTAS_ACTIVAS_SIN_MEDIDOR"));
              objJSON.put("cuentasEnRuta", hmTmp.get("CUENTAS_EN_RUTA"));
              
              jsonRateWeek.add( objJSON );
              
          }
          
        resJSON.put("infoRateWeek", jsonRateWeek);*/
        
        /************************************************************************************************************************/
        
        JSONArray jsonSuperRdr = new JSONArray(); 
           
        for(Iterator it = DataAccessObject.select(GET_INFO_SUPER_RDR, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
               
            HashMap hmTmp = (HashMap) it.next();
               
            JSONObject objJSON = new JSONObject();
            //objJSON.put("supervisor", hmTmp.get("SUPERVISOR") );
            //objJSON.put("rdrId", hmTmp.get("RDR_ID") );
            objJSON.put("supervisorId", hmTmp.get("SRDR_ID") );
            objJSON.put("supervisorNombre", hmTmp.get("SRDR_NAME") );
            objJSON.put("userId", hmTmp.get("USER_ID") );
            objJSON.put("periodo", hmTmp.get("CCAL_ID") );
            objJSON.put("sinMedidorSinLectura", hmTmp.get("SIN_MEDIDOR_SIN_LECTURA") );
            objJSON.put("sinMedidorConLectura", hmTmp.get("SIN_MEDIDOR_CON_LECTURA") );
            objJSON.put("conMedidorSinLectura", hmTmp.get("CON_MEDIDOR_SIN_LECTURA") );
            objJSON.put("conMedidorConLectura", hmTmp.get("CON_MEDIDOR_CON_LECTURA") );
            objJSON.put("suspendidas", hmTmp.get("SUSPENDIDAS") );
            objJSON.put("totalCuentas", hmTmp.get("TOTAL_CUENTAS") );
            objJSON.put("SMSL", hmTmp.get("SM_SL") );
            objJSON.put("SMCL", hmTmp.get("SM_CL") );
            objJSON.put("CMSL", hmTmp.get("CM_SL") );
            objJSON.put("CMCL", hmTmp.get("CM_CL") );
            objJSON.put("suspendido", hmTmp.get("SUSPENDIDO") );
               
            jsonSuperRdr.add( objJSON );
               
        }
           
        resJSON.put("infoSuperRdr", jsonSuperRdr);
         
        /************************************************************************************************************************/
        
        resJSON.put("result", "true");
        resJSON.put("fecha", sHora );
        resJSON.put("dashboardName", "COMERCIAL" );
        
        return resJSON.toJSONString();
        
    }
    
    public static String getComercialInfoLect(String rdr_id)throws Exception{
        List lParams = new ArrayList();
        JSONObject resJSON = new JSONObject();
        
        
        /************************************************************************************************************************/
        
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        /************************************************************************************************************************/
        JSONArray jsonLectWeek = new JSONArray(); 
        
        /************************************************************************************************************************/
        
         lParams = new ArrayList();
         
         /************************************************************************************************************************/
         long rdr=0;
         if(rdr_id!=null){
           rdr  = ((long)Double.parseDouble(rdr_id));
         }
          
         /************************************************************************************************************************/
         lParams.add(new Long(rdr));
         JSONArray jsonRDRWeek = new JSONArray(); 
         
         for(Iterator it = DataAccessObject.select(GET_INFO_RDR_WEEK, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
             
             HashMap hmTmp = (HashMap) it.next();
             
             JSONObject objJSON = new JSONObject();
             objJSON.put("fecha", hmTmp.get("FECHA") );
             objJSON.put("asignadas", hmTmp.get("ACC_ASIGNADAS") );
             objJSON.put("cuentasConMedidor", hmTmp.get("CUENTAS_CON_MEDIDOR"));
             objJSON.put("lecturaSinMedidor", hmTmp.get("LECTURA_SIN_MEDIDOR"));
             objJSON.put("lecturaConMedidor", hmTmp.get("LECTURA_COM_MEDIDOR"));
             objJSON.put("conLectura", hmTmp.get("CON_LECTURAS"));
             objJSON.put("lecturaCeroConAnomalia", hmTmp.get("LECTURACERO_CON_ANOMALIA"));
             
             jsonRDRWeek.add( objJSON );
             
         }
         
         resJSON.put("infoRDRWeek", jsonRDRWeek);
         /************************************************************************************************************************/
        
        resJSON.put("result", "true");        
        resJSON.put("fecha", sHora );
        resJSON.put("dashboardName", "COMERCIAL" );
        
        return resJSON.toJSONString();
        
    }
    
    //Obtenemos los lecturistas
    private static final String GET_INFO_LECTURES =
    "SELECT DISTINCT L.RDR_ID, CU.NAME||' '||CU.LASTNAME1 RDR_NAME  \n" + 
    "    FROM LECTURES L  \n" + 
    "    INNER JOIN ROUTES R ON (L.SUB_ID = R.SUB_ID AND L.SEC_ID = R.ROUTE_ID AND L.ACC_ID = R.ACC_ID)  \n" + 
    "    INNER JOIN READERS R ON (L.RDR_ID = R.RDR_ID)\n" + 
    "    INNER JOIN CAT_USERS CU ON (CU.USER_ID = R.USER_ID)  \n" + 
    "    WHERE 1=1  \n" + 
    "    --and lect_date > trunc(sysdate)  \n" + 
    "    AND LECT_DATE BETWEEN TRUNC(SYSDATE, 'iw') AND  ( TRUNC(SYSDATE, 'iw') + 7 - 1/86400 )  \n" + 
    "    AND CCAL_ID > '202108'  \n" + 
    "    ORDER BY RDR_NAME";
    
    
    public static List getLectInfo()throws Exception{
        List lParams = new ArrayList();
        List lLect = new ArrayList();
        DashboardForm dft = new DashboardForm();
        dft.setRdr_id("0");
        dft.setRdr_name("");
        lLect.add(dft);
        
        /*lLect = DataAccessObject.select(GET_INFO_LECTURES, lParams, null, new ConnectorVO());*/
        
        for(Iterator it = DataAccessObject.select(GET_INFO_LECTURES, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setRdr_id(((Double)hmTmp.get("RDR_ID")).toString());
            df.setRdr_name((String)hmTmp.get("RDR_NAME"));

            lLect.add( df );
            
        }
            
        return lLect;
        
    }
    private static final String GET_INFO_RDR_WEEK =
    "with libros as (\n" + 
    "    select distinct l.rdr_id, r.rdr_id rdr_id2, l.sub_id, l.sec_id, r.subroute_id, l.ccal_id, trunc(l.lect_date) fecha\n" + 
    "    from lectures l\n" + 
    "    inner join routes r on (l.sub_id = r.sub_id and l.sec_id = r.route_id and l.acc_id = r.acc_id)\n" + 
    "    where 1=1\n" + 
    "    --and lect_date > trunc(sysdate)\n" + 
    "    and lect_date between TRUNC(sysdate, 'iw') and  ( TRUNC(sysdate, 'iw') + 7 - 1/86400 )\n" + 
    "    and ccal_id > '202108'\n" + 
    "    and l.rdr_id = ?\n" + 
    "), info as (\n" + 
    "    select lib.rdr_id, cu.name||' '||cu.lastname1 rdr_name, lib.fecha, lib.sub_id, lib.sec_id, lib.subroute_id, lib.ccal_id, \n" + 
    "            r.acc_id, lec.acc_id acc_id_lec, lec.lect_lecture, lec.lect_date, lec.lect_capt_type,\n" + 
    "            to_char(a.met_id) met_id, a.mbr_id, lec.anm_id, anm.anm_description\n" + 
    "    from libros lib\n" + 
    "    inner join routes r on (lib.sub_id = r.sub_id and lib.sec_id = r.route_id and lib.subroute_id = r.subroute_id and r.acc_id is not null)\n" + 
    "    inner join accounts a on (a.acc_id = r.acc_id)\n" + 
    "    left join lectures lec on (lec.acc_id = r.acc_id and lib.ccal_id = lec.ccal_id)\n" + 
    "    left join cat_anomalies anm on (anm.anm_id = lec.anm_id)\n" + 
    "    inner join readers r on (lib.rdr_id = r.rdr_id)\n" + 
    "    inner join cat_users cu on (cu.user_id = r.user_id)\n" + 
    "    where 1=1  \n" + 
    "     --\n" + 
    ")\n" + 
    "select to_char(fecha,'DD/MM/YYYY') fecha, count(acc_id) acc_asignadas,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    info.met_id is not null and info.met_id != '0' \n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) cuentas_con_medidor,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    lect_lecture > 0 and (info.met_id is null or info.met_id = '0' )\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) lectura_sin_medidor,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    lect_lecture > 0 and (info.met_id is not null and info.met_id != '0' )\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) lectura_con_medidor,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when lect_lecture > 0\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end\n" + 
    "        ) con_lecturas,\n" + 
    "        sum(\n" + 
    "            case\n" + 
    "                when \n" + 
    "                    lect_lecture = 0 and anm_id != 0\n" + 
    "                then 1\n" + 
    "                else 0\n" + 
    "            end \n" + 
    "        ) lecturacero_con_anomalia\n" + 
    "from info\n" + 
    "group by to_char(fecha,'DD/MM/YYYY')" +
    "order by fecha asc";
    
    private static final String GET_ACC_DUE = 
    "select ACC_ID, RTE_ID, SUB_ID, SEC_ID, TOTAL_DUE, DUE_MONTHS, GEOLATITUDE, GEOLONGITUDE\n" + 
    "from ACC_DUE_LOCATION \n" + 
    "where 1=1\n" + 
    "and rte_id = ? \n" + 
    "and sub_id = ? \n" + 
    "and total_due between ? and ?\n" + 
    "and rownum < ?\n" + 
    "and (GEOLATITUDE is not null and GEOLONGITUDE is not null)";
    
    public static String getMapFilterInfo(long montoIni, long montoFin, long rteId, long subId, long regs)throws Exception{
        List lParams = new ArrayList();
        JSONObject resJSON = new JSONObject();
        
        /************************************************************************************************************************/
        
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        
        /************************************************************************************************************************/
        
        JSONArray jsonAccInfo = new JSONArray(); 
        
        lParams.add(new Long( rteId ));
        lParams.add(new Long( subId ));
        lParams.add(new Long( montoIni ));
        lParams.add(new Long( montoFin ));
        lParams.add(new Long( regs ));
        
        for(Iterator it = DataAccessObject.select(GET_ACC_DUE, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("accId", hmTmp.get("ACC_ID") );
            objJSON.put("rteId", hmTmp.get("RTE_ID") );
            objJSON.put("dueMonths", hmTmp.get("DUE_MONTHS") );
            objJSON.put("totalDue", hmTmp.get("TOTAL_DUE") );
            objJSON.put("latitude", hmTmp.get("GEOLATITUDE"));
            objJSON.put("longitude", hmTmp.get("GEOLONGITUDE"));
            
            jsonAccInfo.add( objJSON );
            
        }
        
        resJSON.put("infoAccInfo", jsonAccInfo);
        
        /************************************************************************************************************************/
        
        
        
        
        
        resJSON.put("result", "true");
        resJSON.put("fecha", sHora );
        resJSON.put("dashboardName", "MESES_ADEUDO" );
        
        return resJSON.toJSONString();
        
    }
    
    
    private static final String GET_ANOMALIES_PERIOD = 
    "select  a.acc_id, l.ccal_id periodo, a.rte_id, cr.rte_Description, l.rdr_id, cu.name||' '||cu.LASTNAME1 rdr_name,\n" + 
    "        l.anm_id, ca.anm_description, l.LECT_GEOLATITUDE, l.LECT_GEOLONGITUDE,\n" + 
    "        case\n" + 
    "            when a.rte_id = 1\n" + 
    "                then 'iconHouse.png'\n" + 
    "            when a.rte_id = 3\n" + 
    "                then 'iconComerce.png'\n" + 
    "            when a.rte_id = 4\n" + 
    "                then 'iconFactory.png'\n" + 
    "            when a.rte_id = 5\n" +  
    "                then 'iconGov.png'\n" + 
    "            when a.rte_id = 6\n" + 
    "                then 'iconSchool.png'\n" + 
    "            else\n" + 
    "                'iconGeneral.png'\n" + 
    "        end icono,\n" + 
    "        case\n" + 
    "            when l.anm_id = 0 then '#5121DD'\n" + 
    "            when l.anm_id = 1 then '#9C6B0C'\n" + 
    "            when l.anm_id = 2 then '#E0A061'\n" + 
    "            when l.anm_id = 3 then '#6ECFC9'\n" + 
    "            when l.anm_id = 4 then '#ECBE74'\n" + 
    "            when l.anm_id = 5 then '#0C5D09'\n" + 
    "            when l.anm_id = 6 then '#850F9D'\n" + 
    "            when l.anm_id = 7 then '#94A8A0'\n" + 
    "            when l.anm_id = 8 then '#960B43'\n" + 
    "            when l.anm_id = 9 then '#C19873'\n" + 
    "            when l.anm_id = 10 then '#648A8E'\n" + 
    "            when l.anm_id = 11 then '#1A6010'\n" + 
    "            when l.anm_id = 12 then '#289E24'\n" + 
    "            when l.anm_id = 13 then '#CA9124'\n" + 
    "            when l.anm_id = 14 then '#06FCDC'\n" + 
    "            when l.anm_id = 15 then '#D37F22'\n" + 
    "            when l.anm_id = 16 then '#381E26'\n" + 
    "            when l.anm_id = 17 then '#CF0777'\n" + 
    "            when l.anm_id = 18 then '#BD19CD'\n" + 
    "            when l.anm_id = 19 then '#85360E'\n" + 
    "            when l.anm_id = 20 then '#78C7C5'\n" + 
    "            when l.anm_id = 21 then '#E41FB7'\n" + 
    "            when l.anm_id = 22 then '#971DF7'\n" + 
    "            when l.anm_id = 23 then '#327743'\n" + 
    "            when l.anm_id = 24 then '#D18A09'\n" + 
    "            when l.anm_id = 25 then '#CDE032'\n" + 
    "            when l.anm_id = 26 then '#B18838'\n" + 
    "            when l.anm_id = 27 then '#9CF7A0'\n" + 
    "            when l.anm_id = 28 then '#D3062B'\n" + 
    "            when l.anm_id = 29 then '#380192'\n" + 
    "            when l.anm_id = 30 then '#7C39A4'\n" + 
    "            when l.anm_id = 32 then '#3AD6A6'\n" + 
    "            when l.anm_id = 37 then '#93C94F'\n" + 
    "            when l.anm_id = 38 then '#986004'\n" + 
    "            when l.anm_id = 39 then '#EA31BF'\n" + 
    "            when l.anm_id = 40 then '#837687'\n" + 
    "            when l.anm_id = 41 then '#93BEA6'\n" + 
    "            when l.anm_id = 42 then '#9B392C'\n" + 
    "            when l.anm_id = 43 then '#17EE68'\n" + 
    "            when l.anm_id = 44 then '#1C8BD5'\n" + 
    "            when l.anm_id = 45 then '#04D6F1'\n" + 
    "            when l.anm_id = 46 then '#09022F'\n" + 
    "            when l.anm_id = 53 then '#F886DD'\n" + 
    "            when l.anm_id = 54 then '#66BEBE'\n" + 
    "            when l.anm_id = 55 then '#24170D'\n" + 
    "            when l.anm_id = 56 then '#9629AA'\n" + 
    "            when l.anm_id = 57 then '#6B9587'\n" + 
    "            when l.anm_id = 63 then '#F01E95'\n" + 
    "            when l.anm_id = 64 then '#A36D04'\n" + 
    "            when l.anm_id = 65 then '#8C0046'\n" + 
    "            when l.anm_id = 66 then '#D5E635'\n" + 
    "            when l.anm_id = 67 then '#9A5A68'\n" + 
    "            when l.anm_id = 68 then '#149752'\n" + 
    "            when l.anm_id = 69 then '#548FE3'\n" + 
    "            when l.anm_id = 70 then '#CC65B4'\n" + 
    "            else\n" + 
    "                '#FFFFFF'\n" + 
    "        end color\n" + 
    "from lectures l \n" + 
    "left join accounts a on (l.acc_id = a.acc_id)\n" + 
    "left join cat_rates cr on (cr.rte_id = a.rte_id)\n" + 
    "left join readers r on (l.rdr_id = r.rdr_id)\n" + 
    "left join cat_users cu on (cu.user_id = r.user_id)\n" + 
    "left join cat_anomalies ca on (l.anm_id = ca.anm_id) \n" +
    //"where rownum <= 2000 \n" +
    "where rownum <= (SELECT VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'DASH_ANM_MAXREGS') \n" +
    "and l.anm_id != 0 ";
    
    public static String getAnomaliesPeriod(String tarifa, String anomalia, String lecturista, String subsistema, String sector, String periodo)throws Exception{
    
        List lParamsAnm = new ArrayList();
        String sSQL = GET_ANOMALIES_PERIOD;
        String sSQLWhere = "";
        
        long rte_Id=0;
        if(tarifa!=null && !tarifa.equals("-1")){
          rte_Id  = ((long)Double.parseDouble(tarifa));
            sSQLWhere += "and a.rte_id = ? ";
            lParamsAnm.add(new Long(rte_Id));
        }
         
        long anm_Id=0;
        if(anomalia!=null && !anomalia.equals("-1")){
          anm_Id  = ((long)Double.parseDouble(anomalia));
            sSQLWhere += "and l.anm_id = ? ";
            lParamsAnm.add(new Long(anm_Id));
        }
        
        long rdr_Id=0;
        if(lecturista!=null && !lecturista.equals("-1")){
          rdr_Id  = ((long)Double.parseDouble(lecturista));
            sSQLWhere += "and l.rdr_id = ? ";
            lParamsAnm.add(new Long(rdr_Id));
        }
        
        long sub_Id=0;
        if(subsistema!=null && !subsistema.equals("-1")){
          sub_Id  = ((long)Double.parseDouble(subsistema));
            sSQLWhere += "and l.sub_id = ? ";
            lParamsAnm.add(new Long(sub_Id));
        }
        
        long sec_Id=0;
        if(sector!=null && !sector.equals("-1")){
          sec_Id  = ((long)Double.parseDouble(sector));
            sSQLWhere += "and l.sec_id = ? ";
            lParamsAnm.add(new Long(sec_Id));
        }
        
        if(periodo!=null && !periodo.equals("-1")){
        
            if(periodo.equals("periodoActual")){
                //En caso de que se haya elegido la opción de periodo actual, se deberá cambiar de Query;
                //TODO sSQL = 
                sSQLWhere += "and exists (\n" + 
                "    select 1\n" + 
                "    from current_period cp\n" + 
                "    where 1=1\n" + 
                "    and cp.sub_id = l.sub_id\n" + 
                "    and cp.sec_id = l.sec_id\n" + 
                "    and cp.ccc_period = l.ccal_id \n" + 
                ") ";
            } else {
                sSQLWhere += "and l.ccal_id = ? ";
                lParamsAnm.add( periodo );
            }
        }
        
        sSQL += sSQLWhere;
        
        JSONObject resJSON = new JSONObject();
        /************************************************************************************************************************/
        
         List lParams = new ArrayList();
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        
        /************************************************************************************************************************/
        
        JSONArray jsonAnmHome = new JSONArray();
        JSONArray jsonAnmStore = new JSONArray();
        JSONArray jsonAnmIndustry = new JSONArray();
        JSONArray jsonAnmSchool = new JSONArray();
        JSONArray jsonAnmGovernment = new JSONArray();
        JSONArray jsonAnmGeneral = new JSONArray();
                
        for(Iterator it = DataAccessObject.select(sSQL, lParamsAnm, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("accId", hmTmp.get("ACC_ID") );
            objJSON.put("rteId", hmTmp.get("RTE_ID") );
            objJSON.put("rteDescription", hmTmp.get("RTE_DESCRIPTION") );
            objJSON.put("anmDescription", hmTmp.get("ANM_DESCRIPTION") );
            objJSON.put("periodo", hmTmp.get("PERIODO") );
            objJSON.put("rdrName", hmTmp.get("RDR_NAME") );
            objJSON.put("icon", hmTmp.get("ICONO") );
            objJSON.put("color", hmTmp.get("COLOR") );
            objJSON.put("latitude", hmTmp.get("LECT_GEOLATITUDE"));
            objJSON.put("longitude", hmTmp.get("LECT_GEOLONGITUDE"));
            
            int rteId = (int)Double.parseDouble(hmTmp.get("RTE_ID").toString());
            
            switch(rteId){
                case 1:
                    jsonAnmHome.add( objJSON );
                break;
                case 3:
                    jsonAnmStore.add( objJSON );
                break;
                case 4:
                    jsonAnmIndustry.add( objJSON );
                break;
                case 5:
                    jsonAnmGovernment.add( objJSON );
                break;
                case 6:
                    jsonAnmSchool.add( objJSON );
                break;
                default:
                    jsonAnmGeneral.add( objJSON );
                break;
            }
        }
        
        resJSON.put("infoAnmHome", jsonAnmHome);
        resJSON.put("infoAnmStore", jsonAnmStore);
        resJSON.put("infoAnmIndustry", jsonAnmIndustry);
        resJSON.put("infoAnmSchool", jsonAnmSchool);
        resJSON.put("infoAnmGovernment", jsonAnmGovernment);
        resJSON.put("infoAnmGeneral", jsonAnmGeneral);
        
        /************************************************************************************************************************/

        resJSON.put("result", "true");
        resJSON.put("fecha", sHora );
        resJSON.put("dashboardName", "ANOMALIAS" );
        
        return resJSON.toJSONString();
        
    }
    
    public static final String GET_ANM_2_CB = "SELECT DISTINCT(ANM_ID), ANM_DESCRIPTION FROM CAT_ANOMALIES WHERE 1=1 AND ANM_ID != 0 AND ANM_STATUS = 'ACTIVO' ORDER BY ANM_DESCRIPTION";
    
    
    public static List getAnomaliasSelect()throws Exception{
        List lParams = new ArrayList();
        List lLect = new ArrayList();
        DashboardForm dft = new DashboardForm();
        dft.setAnmId("-1");
        dft.setAnmDescription("SELECCIONE");
        lLect.add(dft);
        
        
        for(Iterator it = DataAccessObject.select(GET_ANM_2_CB, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setAnmId(((Double)hmTmp.get("ANM_ID")).toString());
            df.setAnmDescription((String)hmTmp.get("ANM_DESCRIPTION"));

            lLect.add( df );
            
        }
            
        return lLect;
        
    }
    
    private static final String GET_RTE_2_CB = "SELECT DISTINCT(RTE_ID), RTE_DESCRIPTION \n" + 
    "FROM CAT_RATES \n" + 
    "WHERE 1=1\n" + 
    "AND RTE_STATUS = 'ACTIVO'\n" + 
    "AND RTE_ACC_FLAG = 1\n" + 
    "ORDER BY RTE_DESCRIPTION ASC";
    
    public static List getTarifasSelect()throws Exception{
        List lParams = new ArrayList();
        List lLect = new ArrayList();
        DashboardForm dft = new DashboardForm();
        dft.setRteId("-1");
        dft.setRteDescription("SELECCIONE");
        lLect.add(dft);
        
        
        for(Iterator it = DataAccessObject.select(GET_RTE_2_CB, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setRteId(((Double)hmTmp.get("RTE_ID")).toString());
            df.setRteDescription((String)hmTmp.get("RTE_DESCRIPTION"));

            lLect.add( df );
            
        }
            
        return lLect;
        
    }
    
    private static final String GET_RDR_2_CB = 
    "SELECT r.rdr_id, cu.name||' '||cu.LASTNAME1 rdr_name\n" + 
    "FROM READERS r  \n" + 
    "LEFT JOIN CAT_USERS cu on (cu.user_id = r.user_id)\n" + 
    "WHERE 1=1\n" + 
    "AND CU.STATUS = 'A'\n" + 
    "ORDER BY RDR_NAME ASC";
    
    public static List getLecturistasSelect()throws Exception{
        List lParams = new ArrayList();
        List lLect = new ArrayList();
        DashboardForm dft = new DashboardForm();
        dft.setRdr_id("-1");
        dft.setRdr_name("SELECCIONE");
        lLect.add(dft);
        
        
        for(Iterator it = DataAccessObject.select(GET_RDR_2_CB, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setRdr_id(((Double)hmTmp.get("RDR_ID")).toString());
            df.setRdr_name((String)hmTmp.get("RDR_NAME"));

            lLect.add( df );
            
        }
            
        return lLect;
        
    }
    
    private static final String GET_PERIODOS = 
    "select distinct ccal_id periodo\n" + 
    "from lectures_summary\n" + 
    "order by periodo desc";
    
    public static List getPeriodosSelect()throws Exception{
        List lParams = new ArrayList();
        List lPeriodos = new ArrayList();
        DashboardForm dft = null;
        /*
        dft = new DashboardForm();
        dft.setCccPeriodId("-1");
        dft.setCccPeriodDes("SELECCIONE");
        lPeriodos.add(dft);
        */
        dft = new DashboardForm();
        dft.setCccPeriodId("periodoActual");
        dft.setCccPeriodDes("PERIODO ACTUAL");
        lPeriodos.add(dft);
        
        
        for(Iterator it = DataAccessObject.select(GET_PERIODOS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setCccPeriodId(((String)hmTmp.get("PERIODO")).toString());
            df.setCccPeriodDes(((String)hmTmp.get("PERIODO")).toString());

            lPeriodos.add( df );
            
        }
            
        return lPeriodos;
        
    }
    
    public static final String GET_SUB_2_CB = "SELECT SUB_ID, SUB_NAME FROM SUBSYSTEM ORDER BY SUB_ID ASC";
    
    public static List getSubsistemasSelect()throws Exception{
        List lParams = new ArrayList();
        List lLect = new ArrayList();
        DashboardForm dft = new DashboardForm();
        dft.setSubId("-1");
        dft.setSubName("SELECCIONE");
        lLect.add(dft);
        
        
        for(Iterator it = DataAccessObject.select(GET_SUB_2_CB, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setSubId(((Double)hmTmp.get("SUB_ID")).toString());
            df.setSubName((String)hmTmp.get("SUB_NAME"));

            lLect.add( df );
            
        }
            
        return lLect;
        
    }
    
    public static final String GET_SEC_2_CB = "SELECT SEC_ID, SEC_NAME FROM SECTORS";
    
    public static List getSectoresSelect()throws Exception{
        List lParams = new ArrayList();
        List lLect = new ArrayList();
        DashboardForm dft = new DashboardForm();
        dft.setSecId("-1");
        dft.setSecName("SELECCIONE");
        lLect.add(dft);
        
        
        for(Iterator it = DataAccessObject.select(GET_SEC_2_CB, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setSecId(((Double)hmTmp.get("SEC_ID")).toString());
            df.setSecName((String)hmTmp.get("SEC_NAME"));

            lLect.add( df );
            
        }
            
        return lLect;
        
    }
    
    public static final String GET_IND_2_CB = "SELECT DISTINCT(IND_ID), UPPER(IND_DESCRIPTION) IND_DESCRIPTION FROM BI_ADEUDOS ORDER BY IND_DESCRIPTION ASC";
    
    public static List getGirosSelect()throws Exception{
        List lParams = new ArrayList();
        List lLect = new ArrayList();
        DashboardForm dft = new DashboardForm();
        dft.setIndId("-1");
        dft.setIndDescription("SELECCIONE");
        lLect.add(dft);
        
        
        for(Iterator it = DataAccessObject.select(GET_IND_2_CB, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            df.setIndId(((Double)hmTmp.get("IND_ID")).toString());
            df.setIndDescription((String)hmTmp.get("IND_DESCRIPTION"));

            lLect.add( df );
            
        }
            
        return lLect;
        
    }
    
    public static final String GET_ADEUDOS_BI = "SELECT ACC_ID, \n" + 
    "        RTE_ID, \n" + 
    "        RTE_DESCRIPTION, \n" + 
    "        IND_ID GIRO_ID, \n" + 
    "        IND_DESCRIPTION GIRO, \n" + 
    "        LOT_ID, \n" + 
    "        GEOLATITUDE, \n" + 
    "        GEOLONGITUDE, \n" + 
    "        DUE_MONTHS, \n" + 
    "        TO_CHAR(TOTAL_DUE, '$999,999.99') TOTAL_DUE, \n" + 
    "        ICONO, \n" + 
    "        COLOR \n" + 
    "        FROM BI_ADEUDOS\n" + 
    //"where rownum <= 2000 \n" +
    "WHERE ROWNUM <= (SELECT VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'DASH_DUE_MAXREGS') \n" +
    "AND GEOLATITUDE IS NOT NULL \n " + 
    "AND GEOLONGITUDE IS NOT NULL ";
    
    public static String getAdeudosBi(String tarifa, String giro, String subsistema, String sector)throws Exception{
    
        List lParamsDue = new ArrayList();
        String sSQL = GET_ADEUDOS_BI;
        
        long rte_Id=0;
        if(tarifa!=null && !tarifa.equals("-1")){
          rte_Id  = ((long)Double.parseDouble(tarifa));
            sSQL += "AND RTE_ID = ? ";
            lParamsDue.add(new Long(rte_Id));
        }
         
        long ind_Id=0;
        if(giro!=null && !giro.equals("-1")){
          ind_Id  = ((long)Double.parseDouble(giro));
            sSQL += "AND IND_ID = ? ";
            lParamsDue.add(new Long(ind_Id));
        }
        
        long sub_Id=0;
        if(subsistema!=null && !subsistema.equals("-1")){
          sub_Id  = ((long)Double.parseDouble(subsistema));
            sSQL += "AND SUB_ID = ? ";
            lParamsDue.add(new Long(sub_Id));
        }
        
        long sec_Id=0;
        if(sector!=null && !sector.equals("-1")){
          sec_Id  = ((long)Double.parseDouble(sector));
            sSQL += "AND SEC_ID = ? ";
            lParamsDue.add(new Long(sec_Id));
        }
    
        List lParams = new ArrayList();
        JSONObject resJSON = new JSONObject();
        /************************************************************************************************************************/
        
        String sHora = (String)((HashMap)DataAccessObject.select(GET_HOUR, lParams, null, new ConnectorVO()).get(0)).get("HORA");
        
        /************************************************************************************************************************/
        
        JSONArray jsonDueHome = new JSONArray();
        JSONArray jsonDueStore = new JSONArray();
        JSONArray jsonDueIndustry = new JSONArray();
        JSONArray jsonDueSchool = new JSONArray();
        JSONArray jsonDueGovernment = new JSONArray();
        JSONArray jsonDueGeneral = new JSONArray();
                
        for(Iterator it = DataAccessObject.select(sSQL, lParamsDue, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            
            JSONObject objJSON = new JSONObject();
            objJSON.put("accId", hmTmp.get("ACC_ID") );
            objJSON.put("rteId", hmTmp.get("RTE_ID") );
            objJSON.put("rteDescription", hmTmp.get("RTE_DESCRIPTION") );
            objJSON.put("indDescription", hmTmp.get("GIRO") );
            objJSON.put("secId", hmTmp.get("SEC_ID") );
            objJSON.put("subId", hmTmp.get("SUB_ID") );
            objJSON.put("lotId", hmTmp.get("LOT_ID") );
            objJSON.put("dueMonths", hmTmp.get("DUE_MONTHS") );
            objJSON.put("dueTotal", hmTmp.get("TOTAL_DUE") );
            objJSON.put("icon", hmTmp.get("ICONO") );
            objJSON.put("color", hmTmp.get("COLOR") );
            objJSON.put("latitude", hmTmp.get("GEOLATITUDE"));
            objJSON.put("longitude", hmTmp.get("GEOLONGITUDE"));
            
            int rteId = (int)Double.parseDouble(hmTmp.get("RTE_ID").toString());
            
            switch(rteId){
                case 1:
                    jsonDueHome.add( objJSON );
                break;
                case 3:
                    jsonDueStore.add( objJSON );
                break;
                case 4:
                    jsonDueIndustry.add( objJSON );
                break;
                case 5:
                    jsonDueGovernment.add( objJSON );
                break;
                case 6:
                    jsonDueSchool.add( objJSON );
                break;
                default:
                    jsonDueGeneral.add( objJSON );
                break;
            }
        }
        
        resJSON.put("infoDueHome", jsonDueHome);
        resJSON.put("infoDueStore", jsonDueStore);
        resJSON.put("infoDueIndustry", jsonDueIndustry);
        resJSON.put("infoDueSchool", jsonDueSchool);
        resJSON.put("infoDueGovernment", jsonDueGovernment);
        resJSON.put("infoDueGeneral", jsonDueGeneral);
        
        /************************************************************************************************************************/

        resJSON.put("result", "true");
        
        resJSON.put("fecha", sHora );
        
        return resJSON.toJSONString();
        
    }
    
    public static List getItemMenuDash(HttpServletRequest request) throws SQLException {
        
        List lParams = new ArrayList();
        List lRet = new ArrayList();
        
        String sRoles = "";

        String SQL_ROLES_ID = 
            "SELECT R.ROL_NAME, R.ROL_ID FROM USER_X_ROLES UXR " + 
            "INNER JOIN ROLES R ON(UXR.ROL_ID = R.ROL_ID) " + 
            "WHERE R.ROL_STATUS = 'ACTIVO' AND UXR.UXR_STATUS = 'ACTIVO' AND UXR.USER_ID = ? ";            
        
        List lParamsR = new ArrayList();
        
        HttpSession session = request.getSession();
        UserSession user = 
            (UserSession)session.getAttribute("session.user");
            
        lParamsR.add(user.getUserId());
        
        for (Iterator iterator = 
             DataAccessObject.select(SQL_ROLES_ID, lParamsR, null,
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            
            sRoles += "?";
            lParams.add((hmTmp).get("ROL_ID")); 
            if (iterator.hasNext())
                sRoles += ","; 
        }
        
        String sSQL = "SELECT DM.ITEM_ID, DM.ITEM_TITLE, DM.ITEM_AXN, DM.ITEM_ICON FROM DASH_MENU DM \n" + 
            "INNER JOIN DASH_MENU_X_ROL DMXR ON (DM.ITEM_ID = DMXR.ITEM_ID) \n" + 
            "WHERE 1=1 \n" + 
            "AND DMXR.ROL_ID IN (" + sRoles + ") \n" +
            "AND DM.STATUS = 'ACTIVO' \n" + 
            "GROUP BY DM.ITEM_ID, DM.ITEM_TITLE, DM.ITEM_AXN, DM.ITEM_ICON \n" + 
            "ORDER BY ITEM_ID";
            
            
        for(Iterator it = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            
            HashMap hmTmp = (HashMap) it.next();
            DashboardForm df = new DashboardForm();
            
            df.setItemId(((Double)hmTmp.get("ITEM_ID")).toString());
            df.setItemTitle((String)hmTmp.get("ITEM_TITLE"));
            df.setItemAxn((String)hmTmp.get("ITEM_AXN"));
            df.setItemIcon((String)hmTmp.get("ITEM_ICON"));
            
            lRet.add(df);
            
        }
        
        return lRet;
    }
    
}
