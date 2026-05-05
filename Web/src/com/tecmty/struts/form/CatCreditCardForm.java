package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatCreditCardForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String afterInsert;
    private String axnPager;
    private String ccId;
    private String deptId;
    private String accId;
    private String accId4e;
    private String ccReferenceNum;
    private String ccReferenceNum4e;
    private String ccBankAccount;
    private String ccBankAccount4e;
    private String ccBankAccOwner;
    private String ccBankAccOwner4e;
    private String ccAddedDate;
    private String ccAddedDate4e;
    private String ccRemovedDate;
    private String ccRemovedDate4e;
    private String ccStatus;
    private String ccStatus4e;
    private String ccConsumptionLimit;
    private String ccConsumptionLimit4e;
    private String ccNotes;
    private String ccNotes4e;
    
    private String ccId4e;
    private String createdDateTime;
    private String createdDateTime4e;
    private String createdUser;
    private String createdUser4e;
    private String lastUpdateDatetime;
    private String lastUpdateDatetime4e;
    private String lastUpdateUser;
    private String lastUpdateUser4e;
    private String ccOrigin;
    private String ccOrigin4e;
    private String batId;
    private String batId4e;
    private String ccClavSeg;
    private String ccClavSeg4e;
    private String ccObserv;
    private String ccObserv4e;
    
    private String address4e;
    private String cliente4e;
    private String tel4e;
    private String bankId;
    private String bankId4e;
    private String address;
    private String cliente;
    private String tel;
    private String auxCuenta;

    private String expirationMonth;
    private String expirationYear;
    private String expirationMonth4e;
    private String expirationYear4e;
    private String expirationMonth4ee;
    private String bankIdService;
    private String bankIdService4e;
    //private String expirationCard;
    //private String expirationCard4e;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        ccId=null;
        ccId4e=null;
        address=null;
        cliente=null;
        tel=null;
        address4e = null;
        cliente4e=null;
        tel4e=null;
        auxCuenta=null;
        setAxn(null);
        accId = null;
        accId4e = null;
        bankIdService = null;
        bankIdService4e = null;
    }
    public void setExpirationMonth4ee(String expirationMonth4ee){
        this.expirationMonth4ee = expirationMonth4ee;
    }
    public String getExpirationMonth4ee(){
        return this.expirationMonth4ee;
    }
    public void setExpirationMonth(String expirationMonth){
        this.expirationMonth = expirationMonth;
    }
    public String getExpirationMonth(){
        return this.expirationMonth;
    }
    public void setExpirationMonth4e(String expirationMonth4e){
        this.expirationMonth4e = expirationMonth4e;
    }
    public String getExpirationMonth4e(){
        return this.expirationMonth4e;
    }
    public void setExpirationYear(String expirationYear){
        this.expirationYear = expirationYear;
    }
    public String getExpirationYear(){
        return this.expirationYear;
    }
    public void setExpirationYear4e(String expirationYear4e){
        this.expirationYear4e = expirationYear4e;
    }
    public String getExpirationYear4e(){
        return this.expirationYear4e;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
    
    
    public void setAddress4e(String address4e) {
        this.address4e = address4e;
    }

    public String getAddress4e() {
        return address4e;
    }


    public void setCliente4e(String cliente4e) {
        this.cliente4e = cliente4e;
    }

    public String getCliente4e() {
        return cliente4e;
    }
    
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }
    
    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getTel() {
        return tel;
    }
    
    public void setTel4e(String tel4e) {
        this.tel4e = tel4e;
    }

    public String getTel4e() {
        return tel4e;
    }
    
    public void setAfterInsert(String afterInsert) {
        this.afterInsert = afterInsert;
    }
    
    public String getAfterInsert() {
        return afterInsert;
    }
    
    public void setAxnPager(String axnPager) {
        this.axnPager = axnPager;
    }

    public String getAxnPager() {
        return axnPager;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }


    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setCcReferenceNum(String ccReferenceNum) {
        this.ccReferenceNum = ccReferenceNum;
    }

    public String getCcReferenceNum() {
        return ccReferenceNum;
    }

    public void setCcReferenceNum4e(String ccReferenceNum4e) {
        this.ccReferenceNum4e = ccReferenceNum4e;
    }

    public String getCcReferenceNum4e() {
        return ccReferenceNum4e;
    }

    public void setCcBankAccount(String ccBankAccount) {
        this.ccBankAccount = ccBankAccount;
    }

    public String getCcBankAccount() {
        return ccBankAccount;
    }

    public void setCcBankAccount4e(String ccBankAccount4e) {
        this.ccBankAccount4e = ccBankAccount4e;
    }

    public String getCcBankAccount4e() {
        return ccBankAccount4e;
    }

    public void setCcBankAccOwner(String ccBankAccOwner) {
        this.ccBankAccOwner = ccBankAccOwner;
    }

    public String getCcBankAccOwner() {
        return ccBankAccOwner;
    }

    public void setCcBankAccOwner4e(String ccBankAccOwner4e) {
        this.ccBankAccOwner4e = ccBankAccOwner4e;
    }

    public String getCcBankAccOwner4e() {
        return ccBankAccOwner4e;
    }

    public void setCcAddedDate(String ccAddedDate) {
        this.ccAddedDate = ccAddedDate;
    }

    public String getCcAddedDate() {
        return ccAddedDate;
    }

    public void setCcAddedDate4e(String ccAddedDate4e) {
        this.ccAddedDate4e = ccAddedDate4e;
    }

    public String getCcAddedDate4e() {
        return ccAddedDate4e;
    }

    public void setCcRemovedDate(String ccRemovedDate) {
        this.ccRemovedDate = ccRemovedDate;
    }

    public String getCcRemovedDate() {
        return ccRemovedDate;
    }

    public void setCcRemovedDate4e(String ccRemovedDate4e) {
        this.ccRemovedDate4e = ccRemovedDate4e;
    }

    public String getCcRemovedDate4e() {
        return ccRemovedDate4e;
    }

    public void setCcStatus(String ccStatus) {
        this.ccStatus = ccStatus;
    }

    public String getCcStatus() {
        return ccStatus;
    }

    public void setCcStatus4e(String ccStatus4e) {
        this.ccStatus4e = ccStatus4e;
    }

    public String getCcStatus4e() {
        return ccStatus4e;
    }

    public void setCcConsumptionLimit(String ccConsumptionLimit) {
        this.ccConsumptionLimit = ccConsumptionLimit;
    }

    public String getCcConsumptionLimit() {
        return ccConsumptionLimit;
    }

    public void setCcConsumptionLimit4e(String ccConsumptionLimit4e) {
        this.ccConsumptionLimit4e = ccConsumptionLimit4e;
    }

    public String getCcConsumptionLimit4e() {
        return ccConsumptionLimit4e;
    }

    public void setCcNotes(String ccNotes) {
        this.ccNotes = ccNotes;
    }

    public String getCcNotes() {
        return ccNotes;
    }

    public void setCcNotes4e(String ccNotes4e) {
        this.ccNotes4e = ccNotes4e;
    }

    public String getCcNotes4e() {
        return ccNotes4e;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime4e(String createdDateTime4e) {
        this.createdDateTime4e = createdDateTime4e;
    }

    public String getCreatedDateTime4e() {
        return createdDateTime4e;
    }

    public void setCreatedUser(String createdUser) {
        this.createdUser = createdUser;
    }

    public String getCreatedUser() {
        return createdUser;
    }

    public void setCreatedUser4e(String createdUser4e) {
        this.createdUser4e = createdUser4e;
    }

    public String getCreatedUser4e() {
        return createdUser4e;
    }

    public void setLastUpdateDatetime(String lastUpdateDatetime) {
        this.lastUpdateDatetime = lastUpdateDatetime;
    }

    public String getLastUpdateDatetime() {
        return lastUpdateDatetime;
    }

    public void setLastUpdateDatetime4e(String lastUpdateDatetime4e) {
        this.lastUpdateDatetime4e = lastUpdateDatetime4e;
    }

    public String getLastUpdateDatetime4e() {
        return lastUpdateDatetime4e;
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        this.lastUpdateUser = lastUpdateUser;
    }

    public String getLastUpdateUser() {
        return lastUpdateUser;
    }

    public void setLastUpdateUser4e(String lastUpdateUser4e) {
        this.lastUpdateUser4e = lastUpdateUser4e;
    }

    public String getLastUpdateUser4e() {
        return lastUpdateUser4e;
    }

    public void setCcOrigin(String ccOrigin) {
        this.ccOrigin = ccOrigin;
    }

    public String getCcOrigin() {
        return ccOrigin;
    }

    public void setCcOrigin4e(String ccOrigin4e) {
        this.ccOrigin4e = ccOrigin4e;
    }

    public String getCcOrigin4e() {
        return ccOrigin4e;
    }

    public void setBatId(String batId) {
        this.batId = batId;
    }

    public String getBatId() {
        return batId;
    }

    public void setBatId4e(String batId4e) {
        this.batId4e = batId4e;
    }

    public String getBatId4e() {
        return batId4e;
    }

    public void setCcClavSeg(String ccClavSeg) {
        this.ccClavSeg = ccClavSeg;
    }

    public String getCcClavSeg() {
        return ccClavSeg;
    }

    public void setCcClavSeg4e(String ccClavSeg4e) {
        this.ccClavSeg4e = ccClavSeg4e;
    }

    public String getCcClavSeg4e() {
        return ccClavSeg4e;
    }

    public void setCcObserv(String ccObserv) {
        this.ccObserv = ccObserv;
    }

    public String getCcObserv() {
        return ccObserv;
    }

    public void setCcObserv4e(String ccObserv4e) {
        this.ccObserv4e = ccObserv4e;
    }

    public String getCcObserv4e() {
        return ccObserv4e;
    }

    public void setCcId(String ccId) {
        this.ccId = ccId;
    }

    public String getCcId() {
        return ccId;
    }

    public void setCcId4e(String ccId4e) {
        this.ccId4e = ccId4e;
    }

    public String getCcId4e() {
        return ccId4e;
    }
    
    public void setAuxCuenta(String auxCuenta) {
        this.auxCuenta = auxCuenta;
    }

    public String getAuxCuenta() {
        return auxCuenta;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId4e(String bankId4e) {
        this.bankId4e = bankId4e;
    }

    public String getBankId4e() {
        return bankId4e;
    }
    
    public void setBankIdService(String bankIdService) {
        this.bankId = bankIdService;
    }

    public String getBankIdService() {
        return bankIdService;
    }
    
    public void setBankIdService4e(String bankIdService4e) {
        this.bankIdService = bankIdService4e;
    }

    public String getBankIdService4e() {
        return bankIdService;
    }
}


