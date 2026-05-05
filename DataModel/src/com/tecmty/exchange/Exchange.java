package com.tecmty.exchange;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.bean.DeptExchangeVO;
import com.tecmty.db.bean.JobtitleExchangeVO;
import com.tecmty.db.bean.UserExchangeVO;
import com.tecmty.util.MailSender;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.mail.MessagingException;
import javax.mail.internet.AddressException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class Exchange {
    private static final String SQL_SELECT_EMPLEADOS = 
        "SELECT EMPLEADO_ID,NUMERO,APELLIDO_PATERNO,APELLIDO_MATERNO,NOMBRES,DEPTO_NO_ID,PUESTO_NO_ID,ESTATUS,EMAIL,FREPAG_ID FROM EMPLEADOS";
    private static final String SQL_SELECT_DEPTOS_NO = 
        "SELECT DEPTO_NO_ID,NOMBRE FROM DEPTOS_NO";
    private static final String SQL_SELECT_PUESTOS_NO = 
        "SELECT PUESTO_NO_ID,NOMBRE FROM PUESTOS_NO";
    private static final String SQL_INSERT_JOBTTRANS = 
        "INSERT INTO JOBTTRANS (JOBTITLE_ID,JOBTITLE_NAME) VALUES (?,?)";
    private static final String SQL_INSERT_DEPTTRANS = 
        "INSERT INTO DEPTTRANS (DEPT_ID,DEPT_NAME) VALUES (?,?)";
    private static final String SQL_INSERT_USERSTRANS = 
        "INSERT INTO USERSTRANS (EMPLOYEE_ID,USER_ID,LASTNAME1,LASTNAME2,NAME,DEPT_ID,JOBTITLE_ID,STATUS,EMAIL,PAYMENT_FREQ_ID) VALUES (?,?,?,?,?,?,?,?,?,?)";
    private static final String SQL_INSERT_DEPARTMENTS = 
        "INSERT INTO CAT_DEPARTMENTS (DEPT_ID,DEPT_NAME) SELECT DEPT_ID,DEPT_NAME FROM DEPTTRANS WHERE (DEPT_ID) NOT IN (SELECT DEPT_ID FROM CAT_DEPARTMENTS)";
    private static final String SQL_UPDATE_DEPARTMENTS = 
        "UPDATE CAT_DEPARTMENTS A SET DEPT_NAME = (SELECT DEPT_NAME FROM DEPTTRANS B WHERE A.DEPT_ID = B.DEPT_ID)WHERE A.DEPT_ID != 0 AND A.DEPT_ID IN (SELECT DEPT_ID FROM DEPTTRANS)";
    private static final String SQL_INSERT_JOBTITLE = 
        "INSERT INTO CAT_JOBTITLE (JOBTITLE_ID,JOBTITLE_NAME) SELECT JOBTITLE_ID,JOBTITLE_NAME FROM JOBTTRANS WHERE (JOBTITLE_ID) NOT IN (SELECT JOBTITLE_ID FROM CAT_JOBTITLE)";
    private static final String SQL_UPDATE_JOBTITLE = 
        "UPDATE CAT_JOBTITLE A SET JOBTITLE_NAME = (SELECT JOBTITLE_NAME FROM JOBTTRANS B WHERE A.JOBTITLE_ID = B.JOBTITLE_ID)WHERE A.JOBTITLE_ID != 0 AND A.JOBTITLE_ID IN (SELECT JOBTITLE_ID FROM JOBTTRANS)";
    private static final String SQL_INSERT_CAT_USERS = 
        "INSERT INTO CAT_USERS (EMPLOYEE_ID,USER_ID,LASTNAME1,LASTNAME2,NAME,DEPT_ID,JOBTITLE_ID,STATUS,EMAIL,APP_STATUS,PASSWORD,PAYMENT_FREQ_ID) SELECT EMPLOYEE_ID,USER_ID,LASTNAME1,LASTNAME2,NAME,DEPT_ID,JOBTITLE_ID,STATUS,EMAIL,'I','EfatjsUqKYSrqv18O1FlA3hcIHI=',PAYMENT_FREQ_ID FROM USERSTRANS WHERE (EMPLOYEE_ID, USER_ID) NOT IN (SELECT EMPLOYEE_ID, USER_ID FROM CAT_USERS)";
    private static final String SQL_UPDATE_CAT_USERS = 
        "UPDATE CAT_USERS A SET (LASTNAME1,LASTNAME2,NAME,DEPT_ID,JOBTITLE_ID,STATUS,EMAIL,PAYMENT_FREQ_ID)=(SELECT LASTNAME1,LASTNAME2,NAME,DEPT_ID,JOBTITLE_ID,STATUS,EMAIL,PAYMENT_FREQ_ID FROM USERSTRANS B WHERE A.EMPLOYEE_ID = B.EMPLOYEE_ID AND A.USER_ID = B.USER_ID)WHERE A.EMPLOYEE_ID != 0 AND (A.EMPLOYEE_ID, A.USER_ID) IN (SELECT EMPLOYEE_ID, USER_ID FROM USERSTRANS)";
    private static final String SQL_UPDATE_CAT_USERS_BORRADOS = 
        "UPDATE CAT_USERS A SET APP_STATUS = 'I' WHERE (EMPLOYEE_ID, USER_ID) NOT IN (SELECT EMPLOYEE_ID, USER_ID FROM USERSTRANS) AND EMPLOYEE_ID != 0";
    private static final String SQL_UPDATE_APP_STATUS = 
        "UPDATE CAT_USERS  SET APP_STATUS = 'I' WHERE (STATUS = 'B' OR STATUS = 'I' )AND APP_STATUS = 'A'";
    private static final String SQL_TRUNCATE_USERSTRANS = 
        "TRUNCATE TABLE USERSTRANS";
    private static final String SQL_DELETE_DEPTTRANS = "DELETE DEPTTRANS";
    private static final String SQL_DELETE_JOBTTRANS = "DELETE JOBTTRANS";
    private static final String SQL_MAIL_PARAMETERS = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS WHERE NAME LIKE 'MAIL_%'";
    private static final String SUBJECTD = 
        "Usuario con Departamento no declarado";
    private static final String SUBJECTP = "Usuario con Puesto no declarado";

    private static Log log = LogFactory.getLog(Exchange.class);

    public static void exchangeData() throws SCAException {
        Collection arreglosVOs = new ArrayList();
        Collection arreglosdVOs = new ArrayList();
        Collection arreglospVOs = new ArrayList();

        // Registramos el driver
        Connection cMicrosip = null;
        Statement stMicrosip = null;
        ResultSet rsMicrosip = null;
        try {
            cMicrosip = 
                    DBConnector.getConnectionM(Constants.URL_MICROSIP_STR, Constants.USER_ID_MICROSIP, 
                                               Constants.PASSWD_MICROSIP, 
                                               Constants.DRIVER_MICROSIP);
            log.debug("Conectando a Microsip");
            cMicrosip.setAutoCommit(false);
            log.debug("Deshabilitamos Auto-commit Microsip");
            // Traemos datos necesarios para crear tabla transito de usuarios
            stMicrosip = cMicrosip.createStatement();


            //-----------------------------------------------------------------------------               
            rsMicrosip = stMicrosip.executeQuery(SQL_SELECT_EMPLEADOS);
            log.debug("Iniciando copia de datos de Tabla Empleados");
            while (rsMicrosip.next()) {
                UserExchangeVO vo = new UserExchangeVO();
                vo.setEmpleadoId(rsMicrosip.getInt("EMPLEADO_ID"));
                vo.setNumero(rsMicrosip.getInt("NUMERO"));
                vo.setFrepagId(rsMicrosip.getInt("FREPAG_ID"));
                vo.setApellidoPaterno(rsMicrosip.getString("APELLIDO_PATERNO"));
                vo.setApellidoMaterno(rsMicrosip.getString("APELLIDO_MATERNO"));
                vo.setNombres(rsMicrosip.getString("NOMBRES"));
                vo.setDeptoNoId(rsMicrosip.getInt("DEPTO_NO_ID"));
                vo.setPuestoNoId(rsMicrosip.getInt("PUESTO_NO_ID"));
                vo.setEmail(rsMicrosip.getString("EMAIL"));
                vo.setEstatus(rsMicrosip.getString("ESTATUS"));
                arreglosVOs.add(vo);
            }
            log.debug("Datos copiados");
            //-----------------------------------------------------------------------------              
            rsMicrosip = stMicrosip.executeQuery(SQL_SELECT_DEPTOS_NO);
            log.debug("Iniciando copia de datos de Tabla Deptos_No");
            while (rsMicrosip.next()) {
                DeptExchangeVO dvo = new DeptExchangeVO();
                dvo.setNombre(rsMicrosip.getString("NOMBRE"));
                dvo.setDeptoNoId(rsMicrosip.getInt("DEPTO_NO_ID"));
                arreglosdVOs.add(dvo);
            }
            log.debug("Datos copiados");
            //-----------------------------------------------------------------------------                
            rsMicrosip = stMicrosip.executeQuery(SQL_SELECT_PUESTOS_NO);
            log.debug("Iniciando copia de datos de Tabla Puestos_No");
            while (rsMicrosip.next()) {
                JobtitleExchangeVO pvo = new JobtitleExchangeVO();
                pvo.setNombre(rsMicrosip.getString("NOMBRE"));
                pvo.setPuestoNoId(rsMicrosip.getInt("PUESTO_NO_ID"));
                arreglospVOs.add(pvo);
            }
            log.debug("Datos copiados");
        } catch (java.sql.SQLException e) {
            throw new SCAException(e);
        } finally {
            log.debug("Cerrando comunicacion con DB Microsip");
            try {
                if (rsMicrosip != null)
                    rsMicrosip.close();
            } catch (java.sql.SQLException e) {
                throw new SCAException(e);
            }
            try {
                if (stMicrosip != null)
                    stMicrosip.close();
            } catch (java.sql.SQLException e) {
                throw new SCAException(e);
            }
            try {
                if (cMicrosip != null)
                    cMicrosip.close();
            } catch (java.sql.SQLException e) {
                throw new SCAException(e);
            }
        }
        //------------------Conectando a SCA--------------------------
        Connection con = null;
        Statement stMail = null;
        Statement stmt = null;
        PreparedStatement stJob = null;
        ResultSet res = null;
        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            log.debug("Conectandose a SCA");
            stmt = con.createStatement();
            stmt.execute(SQL_TRUNCATE_USERSTRANS);
            stmt.execute(SQL_DELETE_DEPTTRANS);
            stmt.execute(SQL_DELETE_JOBTTRANS);
            stmt.close();
            con.setAutoCommit(false);
            log.debug("Deshabilitamos Auto-commit SCA");
            //----------------CREAR TABLA PUESTOSTRANS EN SCA------------
            stJob = con.prepareStatement(SQL_INSERT_JOBTTRANS);
            for (Iterator i = arreglospVOs.iterator(); i.hasNext(); ) {
                JobtitleExchangeVO outpVO = (JobtitleExchangeVO)i.next();
                stJob.setInt(1, outpVO.getPuestoNoId());
                stJob.setString(2, outpVO.getNombre());
                stJob.execute();
            }
            stJob.close();
            //----------------CREAR TABLA DEPTOTRANS EN SCA------------
            stJob = con.prepareStatement(SQL_INSERT_DEPTTRANS);
            for (Iterator i = arreglosdVOs.iterator(); i.hasNext(); ) {
                DeptExchangeVO outdVO = (DeptExchangeVO)i.next();
                stJob.setInt(1, outdVO.getDeptoNoId());
                stJob.setString(2, outdVO.getNombre());
                stJob.execute();
            }
            stJob.close();
            // --------------CREAR USERSTRANS EN SCA---------------------
            String host = null;
            String toit = null;
            String tohr = null;
            String content = null;
            String port = null;
            String account = null;
            String subject = null;
            stMail = con.createStatement();
            res = stMail.executeQuery(SQL_MAIL_PARAMETERS);
            while (res.next()) {
                if ("MAIL_SERVER".equals(res.getString("NAME")))
                    host = res.getString("VALUE");
                if ("MAIL_PORT".equals(res.getString("NAME")))
                    port = res.getString("VALUE");
                if ("MAIL_HR".equals(res.getString("NAME")))
                    tohr = res.getString("VALUE");
                if ("MAIL_IT".equals(res.getString("NAME")))
                    toit = res.getString("VALUE");
                if ("MAIL_ACCOUNT".equals(res.getString("NAME")))
                    account = res.getString("VALUE");
            }
            res.close();
            stMail.close();

            stJob = con.prepareStatement(SQL_INSERT_USERSTRANS);
            for (Iterator i = arreglosVOs.iterator(); i.hasNext(); 
            ) { // abri for
                UserExchangeVO outVO = (UserExchangeVO)i.next();
                try {
                    stJob.setInt(1, outVO.getEmpleadoId());
                    stJob.setString(2, Integer.toString(outVO.getNumero()));
                    stJob.setString(3, outVO.getApellidoPaterno());
                    stJob.setString(4, outVO.getApellidoMaterno());
                    stJob.setString(5, outVO.getNombres());
                    stJob.setInt(6, outVO.getDeptoNoId());
                    stJob.setInt(7, outVO.getPuestoNoId());
                    stJob.setString(8, outVO.getEstatus());
                    stJob.setString(9, outVO.getEmail());
                    stJob.setInt(10, outVO.getFrepagId());
                    stJob.execute();
                } catch (SQLException e) {
                    if ((e.getMessage().indexOf(Constants.DO_SCHEMA + 
                                                ".FK_DEPTTRANS_USERSTRANS")) != 
                        -1) {
                        log.debug("No se pudo guardar en SCA el usuario con numero de empleado =" + 
                                  outVO.getNumero() + 
                                  ". No tiene Departamento valido asignado.");
                        content = 
                                "No se pudo guardar en SCA el usuario con numero de empleado = " + 
                                outVO.getNumero() + 
                                ". No tiene Departamento valido asignado.";
                        subject = SUBJECTD;
                    } else {
                        if ((e.getMessage().indexOf(Constants.DO_SCHEMA + 
                                                    ".FK_JOBTTRANS_USERSTRANS")) != 
                            -1) {
                            log.debug("No se pudo guardar en SCA el usuario con numero de empleado = " + 
                                      outVO.getNumero() + 
                                      ". No tiene Puesto valido asignado.");
                            content = 
                                    "No se pudo guardar en SCA el usuario con numero de empleado = " + 
                                    outVO.getNumero() + 
                                    ". No tiene Puesto valido asignado.";
                            subject = SUBJECTP;
                        } else {
                            log.debug("No se pudo guardar en SCA el usuario con numero de empleado = " + 
                                      outVO.getNumero() + ". " + 
                                      e.getMessage());
                            content = 
                                    "No se pudo guardar en SCA el usuario con numero de empleado = " + 
                                    outVO.getNumero() + ". " + e.getMessage();
                            subject = "Usuario no actualizado a SCA";
                        }
                    }

                    try {
                        MailSender.sendEmail(host, toit, subject, content, 
                                             port, account);
                        MailSender.sendEmail(host, tohr, subject, content, 
                                             port, account);
                    } catch (AddressException ex) {
                        log.debug("La dirección del servidor es incorrecta: " + 
                                  ex.getMessage());
                    } catch (MessagingException ex) {
                        log.debug("No se pudo enviar el correo: " + 
                                  ex.getMessage());

                    }
                }
            }
            stJob.close();
            con.commit();
            con.close();

            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            stmt = con.createStatement();
            con.setAutoCommit(false);

            //-------------------Insertar nuevos cat_departments------------------------------
            stmt.execute(SQL_UPDATE_DEPARTMENTS);
            stmt.execute(SQL_INSERT_DEPARTMENTS);
            //-------------------Insertar nuevos cat_jobtitles------------------------------------
            stmt.execute(SQL_UPDATE_JOBTITLE);
            stmt.execute(SQL_INSERT_JOBTITLE);
            //----------------Insertar nuevos cat_users---------------------------------------       
            stmt.execute(SQL_UPDATE_CAT_USERS);
            stmt.execute(SQL_INSERT_CAT_USERS);
            stmt.execute(SQL_UPDATE_CAT_USERS_BORRADOS);
            stmt.execute(SQL_UPDATE_APP_STATUS);
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null)
                    con.rollback();
                log.error("Haciendo RollBack");
            } catch (SQLException ex) {
                log.error("No se pudo hacer rollback");
            }
            throw new SCAException(e);
        } finally {
            log.debug("Cerrando comunicacion con SCA");
            try {
                if (stJob != null)
                    stJob.close();
                if (stmt != null)
                    stmt.close();
                if (res != null)
                    res.close();
                if (stMail != null)
                    stMail.close();
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
    } //termina metodo

    public static void main(String[] args) throws Exception {
        exchangeData();
    }
}
