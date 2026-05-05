package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatEstudioSocEcForm extends FormBase {
    private static Log log = LogFactory.getLog(CatEstudioSocEcForm.class);
    private String sesId;
    private String accId;
    private String sesHhold4e;
    private String sesOcupants4e;
    private String sesWorkngo4e;
    private String ownId4e;
    private String htId4e;
    private String sesHtOther4e;
    private String sesRoomQty4e;
    private String sesLivroom4e;
    private String sesKitchen4e;
    private String sesBathqty4e;
    private String sesFossa4e;
    private String sesYarde4e;
    private String sesGarden4e;
    private String sesWall4e;
    private String sesFloor4e;
    private String sesRoof4e;
    private String sesFacade4e;
    private String sesGencond4e;
    private String sesMed4e;
    private String sesLect4e;
    private String sesMedLoc4e;
    private String sesWintake4e;
    private String sesAircond4e;
    private String sesWashmachine4e;
    private String sesTecobs4e;
    private String sesFcincome4e;
    private String sesOtherincome14e;
    private String sesOtherincome24e;
    private String sesFoodSpend4e;
    private String sesRentSpend4e;
    private String sesLightSpend4e;
    private String sesClothSpend4e;
    private String sesGasSpend4e;
    private String sesPhoneSpend4e;
    private String sesCarSpend4e;
    private String sesTvSpend4e;
    private String sesTransSpend4e;
    private String sesOther_Spend4e;
    private String sesMotive4e;
    private String sesStatus;
    private String sesResolution;
    private String sesEconobs;
    private String sesCaptureDate4e;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        sesId = null;
        accId = null;
        sesHhold4e = null;
        sesOcupants4e = null;
        sesWorkngo4e = null;
        ownId4e = null;
        htId4e = null;
        sesHtOther4e = null;
        sesRoomQty4e = null;
        sesLivroom4e = null;
        sesKitchen4e = null;
        sesBathqty4e = null;
        sesFossa4e = null;
        sesYarde4e = null;
        sesGarden4e = null;
        sesWall4e = null;
        sesFloor4e = null;
        sesRoof4e = null;
        sesFacade4e = null;
        sesGencond4e = null;
        sesMed4e = null;
        sesLect4e = null;
        sesMedLoc4e = null;
        sesWintake4e = null;
        sesAircond4e = null;
        sesTecobs4e = null;
        sesFcincome4e = null;
        sesOtherincome14e = null;
        sesOtherincome24e = null;
        sesFoodSpend4e = null;
        sesRentSpend4e = null;
        sesLightSpend4e = null;
        sesClothSpend4e = null;
        sesGasSpend4e = null;
        sesPhoneSpend4e = null;
        sesCarSpend4e = null;
        sesTvSpend4e = null;
        sesTransSpend4e = null;
        sesOther_Spend4e = null;
        sesMotive4e = null;
        sesStatus = null;
        sesResolution = null;
        sesEconobs = null;
        sesWashmachine4e = null;
        sesCaptureDate4e = null;
        setAxn(null);


    }


    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setSesHhold4e(String sesHhold4e) {
        this.sesHhold4e = sesHhold4e;
    }

    public String getSesHhold4e() {
        return sesHhold4e;
    }

    public void setSesOcupants4e(String sesOcupants4e) {
        this.sesOcupants4e = sesOcupants4e;
    }

    public String getSesOcupants4e() {
        return sesOcupants4e;
    }

    public void setSesWorkngo4e(String sesWorkngo4e) {
        this.sesWorkngo4e = sesWorkngo4e;
    }

    public String getSesWorkngo4e() {
        return sesWorkngo4e;
    }

    public void setOwnId4e(String ownId4e) {
        this.ownId4e = ownId4e;
    }

    public String getOwnId4e() {
        return ownId4e;
    }

    public void setHtId4e(String htId4e) {
        this.htId4e = htId4e;
    }

    public String getHtId4e() {
        return htId4e;
    }

    public void setSesHtOther4e(String sesHtOther4e) {
        this.sesHtOther4e = sesHtOther4e;
    }

    public String getSesHtOther4e() {
        return sesHtOther4e;
    }

    public void setSesRoomQty4e(String sesRoomQty4e) {
        this.sesRoomQty4e = sesRoomQty4e;
    }

    public String getSesRoomQty4e() {
        return sesRoomQty4e;
    }

    public void setSesLivroom4e(String sesLivroom4e) {
        this.sesLivroom4e = sesLivroom4e;
    }

    public String getSesLivroom4e() {
        return sesLivroom4e;
    }

    public void setSesKitchen4e(String sesKitchen4e) {
        this.sesKitchen4e = sesKitchen4e;
    }

    public String getSesKitchen4e() {
        return sesKitchen4e;
    }

    public void setSesBathqty4e(String sesBathqty4e) {
        this.sesBathqty4e = sesBathqty4e;
    }

    public String getSesBathqty4e() {
        return sesBathqty4e;
    }

    public void setSesFossa4e(String sesFossa4e) {
        this.sesFossa4e = sesFossa4e;
    }

    public String getSesFossa4e() {
        return sesFossa4e;
    }

    public void setSesYarde4e(String sesYarde4e) {
        this.sesYarde4e = sesYarde4e;
    }

    public String getSesYarde4e() {
        return sesYarde4e;
    }

    public void setSesGarden4e(String sesGarden4e) {
        this.sesGarden4e = sesGarden4e;
    }

    public String getSesGarden4e() {
        return sesGarden4e;
    }

    public void setSesWall4e(String sesWall4e) {
        this.sesWall4e = sesWall4e;
    }

    public String getSesWall4e() {
        return sesWall4e;
    }

    public void setSesFloor4e(String sesFloor4e) {
        this.sesFloor4e = sesFloor4e;
    }

    public String getSesFloor4e() {
        return sesFloor4e;
    }

    public void setSesRoof4e(String sesRoof4e) {
        this.sesRoof4e = sesRoof4e;
    }

    public String getSesRoof4e() {
        return sesRoof4e;
    }

    public void setSesFacade4e(String sesFacade4e) {
        this.sesFacade4e = sesFacade4e;
    }

    public String getSesFacade4e() {
        return sesFacade4e;
    }

    public void setSesGencond4e(String sesGencond4e) {
        this.sesGencond4e = sesGencond4e;
    }

    public String getSesGencond4e() {
        return sesGencond4e;
    }

    public void setSesMed4e(String sesMed4e) {
        this.sesMed4e = sesMed4e;
    }

    public String getSesMed4e() {
        return sesMed4e;
    }

    public void setSesLect4e(String sesLect4e) {
        this.sesLect4e = sesLect4e;
    }

    public String getSesLect4e() {
        return sesLect4e;
    }

    public void setSesMedLoc4e(String sesMedLoc4e) {
        this.sesMedLoc4e = sesMedLoc4e;
    }

    public String getSesMedLoc4e() {
        return sesMedLoc4e;
    }

    public void setSesWintake4e(String sesWintake4e) {
        this.sesWintake4e = sesWintake4e;
    }

    public String getSesWintake4e() {
        return sesWintake4e;
    }

    public void setSesAircond4e(String sesAircond4e) {
        this.sesAircond4e = sesAircond4e;
    }

    public String getSesAircond4e() {
        return sesAircond4e;
    }

    public void setSesTecobs4e(String sesTecobs4e) {
        this.sesTecobs4e = sesTecobs4e;
    }

    public String getSesTecobs4e() {
        return sesTecobs4e;
    }

    public void setSesFcincome4e(String sesFcincome4e) {
        this.sesFcincome4e = sesFcincome4e;
    }

    public String getSesFcincome4e() {
        return sesFcincome4e;
    }

    public void setSesOtherincome14e(String sesOtherincome14e) {
        this.sesOtherincome14e = sesOtherincome14e;
    }

    public String getSesOtherincome14e() {
        return sesOtherincome14e;
    }

    public void setSesOtherincome24e(String sesOtherincome24e) {
        this.sesOtherincome24e = sesOtherincome24e;
    }

    public String getSesOtherincome24e() {
        return sesOtherincome24e;
    }

    public void setSesFoodSpend4e(String sesFoodSpend4e) {
        this.sesFoodSpend4e = sesFoodSpend4e;
    }

    public String getSesFoodSpend4e() {
        return sesFoodSpend4e;
    }

    public void setSesRentSpend4e(String sesRentSpend4e) {
        this.sesRentSpend4e = sesRentSpend4e;
    }

    public String getSesRentSpend4e() {
        return sesRentSpend4e;
    }

    public void setSesLightSpend4e(String sesLightSpend4e) {
        this.sesLightSpend4e = sesLightSpend4e;
    }

    public String getSesLightSpend4e() {
        return sesLightSpend4e;
    }

    public void setSesClothSpend4e(String sesClothSpend4e) {
        this.sesClothSpend4e = sesClothSpend4e;
    }

    public String getSesClothSpend4e() {
        return sesClothSpend4e;
    }

    public void setSesGasSpend4e(String sesGasSpend4e) {
        this.sesGasSpend4e = sesGasSpend4e;
    }

    public String getSesGasSpend4e() {
        return sesGasSpend4e;
    }

    public void setSesPhoneSpend4e(String sesPhoneSpend4e) {
        this.sesPhoneSpend4e = sesPhoneSpend4e;
    }

    public String getSesPhoneSpend4e() {
        return sesPhoneSpend4e;
    }

    public void setSesCarSpend4e(String sesCarSpend4e) {
        this.sesCarSpend4e = sesCarSpend4e;
    }

    public String getSesCarSpend4e() {
        return sesCarSpend4e;
    }

    public void setSesTvSpend4e(String sesTvSpend4e) {
        this.sesTvSpend4e = sesTvSpend4e;
    }

    public String getSesTvSpend4e() {
        return sesTvSpend4e;
    }

    public void setSesTransSpend4e(String sesTransSpend4e) {
        this.sesTransSpend4e = sesTransSpend4e;
    }

    public String getSesTransSpend4e() {
        return sesTransSpend4e;
    }

    public void setSesOther_Spend4e(String sesOther_Spend4e) {
        this.sesOther_Spend4e = sesOther_Spend4e;
    }

    public String getSesOther_Spend4e() {
        return sesOther_Spend4e;
    }

    public void setSesMotive4e(String sesMotive4e) {
        this.sesMotive4e = sesMotive4e;
    }

    public String getSesMotive4e() {
        return sesMotive4e;
    }

    public void setSesStatus(String sesStatus) {
        this.sesStatus = sesStatus;
    }

    public String getSesStatus() {
        return sesStatus;
    }

    public void setSesId(String sesId) {
        this.sesId = sesId;
    }

    public String getSesId() {
        return sesId;
    }

    public void setSesResolution(String sesResolution) {
        this.sesResolution = sesResolution;
    }

    public String getSesResolution() {
        return sesResolution;
    }

    public void setSesEconobs(String sesEconobs) {
        this.sesEconobs = sesEconobs;
    }

    public String getSesEconobs() {
        return sesEconobs;
    }

    public void setSesWashmachine4e(String sesWashmachine4e) {
        this.sesWashmachine4e = sesWashmachine4e;
    }

    public String getSesWashmachine4e() {
        return sesWashmachine4e;
    }

    public void setSesCaptureDate4e(String sesCaptureDate4e) {
        this.sesCaptureDate4e = sesCaptureDate4e;
    }

    public String getSesCaptureDate4e() {
        return sesCaptureDate4e;
    }
}
