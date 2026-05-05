package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatEstudioSocioEconDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatEstudioSocioEconDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_SOCIAL_ECONOMIC_STUDY";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String SES_ID = "SES_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String SES_HHOLD = "SES_HHOLD";
    private static final String SES_OCUPANTS = "SES_OCUPANTS";
    private static final String SES_WORKNGO = "SES_WORKNGO";
    private static final String OWN_ID = "OWN_ID";
    private static final String HT_ID = "HT_ID";
    private static final String SES_HT_OTHER = "SES_HT_OTHER";
    private static final String SES_ROOMQTY = "SES_ROOMQTY";
    private static final String SES_LIVROOM = "SES_LIVROOM";
    private static final String SES_KITCHEN = "SES_KITCHEN";
    private static final String SES_BATHQTY = "SES_BATHQTY";
    private static final String SES_FOSSA = "SES_FOSSA";
    private static final String SES_YARD = "SES_YARD";
    private static final String SES_GARDEN = "SES_GARDEN";
    private static final String SES_WALL = "SES_WALL";
    private static final String SES_FLOOR = "SES_FLOOR";
    private static final String SES_ROOF = "SES_ROOF";
    private static final String SES_FACADE = "SES_FACADE";
    private static final String SES_GENCOND = "SES_GENCOND";
    private static final String SES_MED = "SES_MED";
    private static final String SES_LECT = "SES_LECT";
    private static final String SES_MED_LOC = "SES_MED_LOC";
    private static final String SES_WINTAKE = "SES_WINTAKE";
    private static final String SES_AIRCOND = "SES_AIRCOND";
    private static final String SES_TECOBS = "SES_TECOBS";
    private static final String SES_FCINCOME = "SES_FCINCOME";
    private static final String SES_OTHERINCOME1 = "SES_OTHERINCOME1";
    private static final String SES_OTHERINCOME2 = "SES_OTHERINCOME2";
    private static final String SES_FOOD_SPEND = "SES_FOOD_SPEND";
    private static final String SES_RENT_SPEND = "SES_RENT_SPEND";
    private static final String SES_LIGHT_SPEND = "SES_LIGHT_SPEND";
    private static final String SES_CLOTH_SPEND = "SES_CLOTH_SPEND";
    private static final String SES_GAS_SPEND = "SES_GAS_SPEND";
    private static final String SES_PHONE_SPEND = "SES_PHONE_SPEND";
    private static final String SES_CAR_SPEND = "SES_CAR_SPEND";
    private static final String SES_TV_SPEND = "SES_TV_SPEND";
    private static final String SES_TRANS_SPEND = "SES_TRANS_SPEND";
    private static final String SES_OTHER_SPEND = "SES_OTHER_SPEND";
    private static final String SES_MOTIVE = "SES_MOTIVE";
    private static final String SES_STATUS = "SES_STATUS";
    private static final String SES_RESOLUTION = "SES_RESOLUTION";
    private static final String SES_ECONOBS = "SES_ECONOBS";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String SES_WASHMACHINE = "SES_WASHMACHINE";
    private static final String SES_CAPTURE_DATE = "SES_CAPTURE_DATE";

    private static final String[] fields = 
    { SES_ID, ACC_ID, SES_HHOLD, SES_OCUPANTS, SES_WORKNGO, OWN_ID, HT_ID, 
      SES_HT_OTHER, SES_ROOMQTY, SES_LIVROOM, SES_KITCHEN, SES_BATHQTY, 
      SES_FOSSA, SES_YARD, SES_GARDEN, SES_WALL, SES_FLOOR, SES_ROOF, 
      SES_FACADE, SES_GENCOND, SES_MED, SES_LECT, SES_MED_LOC, SES_WINTAKE, 
      SES_AIRCOND, SES_TECOBS, SES_FCINCOME, SES_OTHERINCOME1, 
      SES_OTHERINCOME2, SES_FOOD_SPEND, SES_RENT_SPEND, SES_LIGHT_SPEND, 
      SES_CLOTH_SPEND, SES_GAS_SPEND, SES_PHONE_SPEND, SES_CAR_SPEND, 
      SES_TV_SPEND, SES_TRANS_SPEND, SES_OTHER_SPEND, SES_MOTIVE, SES_STATUS, 
      SES_RESOLUTION, SES_ECONOBS, CREATED_DATETIME, LAST_UPDATE_DATETIME, 
      CREATED_USER, LAST_UPDATE_USER, SES_WASHMACHINE, SES_CAPTURE_DATE };

    private HashMap pk;


    public String getDOSchema() {
        return DO_SCHEMA;
    }

    public String getDOTable() {
        return DO_TABLE;
    }

    public String getDOScTab() {
        return DO_SCTAB;
    }

    public String getClassName() {
        return CLASS_NAME;
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setSesId(Long.parseLong((String)pk.get(SES_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SES_ID, new Long(getSesId()));
    }

    /**
     * @return
     */
    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatEstudioSocioEconDO());
    }


    //------------------------------------------------------------------------

    public long getSesId() {
        Double lTmp = (Double)get(SES_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesId(long sesId) {
        put(SES_ID, new Double(sesId));
    }

    //-------------------------------------------------------------------------- 

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    //--------------------------------------------------------------------------    

    public String getSesHhold() {
        return (String)get(SES_HHOLD);
    }

    public void setSesHhold(String valor) {
        put(SES_HHOLD, valor);
    }
    //--------------------------------------------------------------------------    

    public long getSesOcupants() {
        Double lTmp = (Double)get(SES_OCUPANTS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesOcupants(long valor) {
        put(SES_OCUPANTS, new Double(valor));
    }
    //-------------------------------------------------

    public long getSesWorkngo() {
        Double lTmp = (Double)get(SES_WORKNGO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesWorkngo(long valor) {
        put(SES_WORKNGO, new Double(valor));
    }
    //-------------------------------------------------

    public long getOwnId() {
        Double lTmp = (Double)get(OWN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setOwnId(long valor) {
        put(OWN_ID, new Double(valor));

    }
    //-------------------------------------------------   

    public long getHtId() {
        Double lTmp = (Double)get(HT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHtId(long valor) {
        put(HT_ID, new Double(valor));

    }
    //-------------------------------------------------   

    public String getSesHtOther() {
        return (String)get(SES_HT_OTHER);
    }

    public void setSesHtOther(String valor) {
        put(SES_HT_OTHER, valor);
    }
    //-------------------------------------------------

    public long getSesRoomqty() {
        Double lTmp = (Double)get(SES_ROOMQTY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesRoomqty(long valor) {
        put(SES_ROOMQTY, new Double(valor));

    }
    //-------------------------------------------------

    public String getSesLivroom() {
        return (String)get(SES_LIVROOM);
    }

    public void setSesLivroom(String valor) {
        put(SES_LIVROOM, valor);
    }
    //-------------------------------------------------

    public String getSesKitchen() {
        return (String)get(SES_KITCHEN);
    }

    public void setSesKitchen(String valor) {
        put(SES_KITCHEN, valor);
    }
    //-------------------------------------------------

    public long getSesBathqty() {
        Double lTmp = (Double)get(SES_BATHQTY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesBathqty(long valor) {
        put(SES_BATHQTY, new Double(valor));

    }
    //-------------------------------------------------

    public String getSesFossa() {
        return (String)get(SES_FOSSA);
    }

    public void setSesFossa(String valor) {
        put(SES_FOSSA, valor);
    }
    //-------------------------------------------------

    public String getSesYard() {
        return (String)get(SES_YARD);
    }

    public void setSesYard(String valor) {
        put(SES_YARD, valor);
    }
    //-------------------------------------------------

    public String getSesGarden() {
        return (String)get(SES_GARDEN);
    }

    public void setSesGarden(String valor) {
        put(SES_GARDEN, valor);
    }
    //-------------------------------------------------

    public String getSesWall() {
        return (String)get(SES_WALL);
    }

    public void setSesWall(String valor) {
        put(SES_WALL, valor);
    }
    //-------------------------------------------------

    public String getSesFloor() {
        return (String)get(SES_FLOOR);
    }

    public void setSesFloor(String valor) {
        put(SES_FLOOR, valor);
    }
    //-------------------------------------------------

    public String getSesRoof() {
        return (String)get(SES_ROOF);
    }

    public void setSesRoof(String valor) {
        put(SES_ROOF, valor);
    }
    //-------------------------------------------------

    public String getSesFacade() {
        return (String)get(SES_FACADE);
    }

    public void setSesFacade(String valor) {
        put(SES_FACADE, valor);
    }
    //-------------------------------------------------

    public String getSesGencond() {
        return (String)get(SES_GENCOND);
    }

    public void setSesGencond(String valor) {
        put(SES_GENCOND, valor);
    }
    //-------------------------------------------------

    public String getSesMed() {
        return (String)get(SES_MED);
    }

    public void setSesMed(String valor) {
        put(SES_MED, valor);
    }
    //-------------------------------------------------

    public long getSesLect() {
        Double lTmp = (Double)get(SES_LECT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesLect(long valor) {
        put(SES_LECT, new Double(valor));

    }
    //-------------------------------------------------

    public String getSesMedLoc() {
        return (String)get(SES_MED_LOC);
    }

    public void setSesMedLoc(String valor) {
        put(SES_MED_LOC, valor);
    }
    //-------------------------------------------------

    public long getSesWintake() {
        Double lTmp = (Double)get(SES_WINTAKE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesWintake(long valor) {
        put(SES_WINTAKE, new Double(valor));

    }
    //-------------------------------------------------

    public long getSesAircond() {
        Double lTmp = (Double)get(SES_AIRCOND);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesAircond(long valor) {
        put(SES_AIRCOND, new Double(valor));

    }
    //-------------------------------------------------

    public String getSesTecobs() {
        return (String)get(SES_TECOBS);
    }

    public void setSesTecobs(String valor) {
        put(SES_TECOBS, valor);
    }
    //-------------------------------------------------

    public double getSesFcincome() {
        Double lTmp = (Double)get(SES_FCINCOME);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesFcincome(double valor) {
        put(SES_FCINCOME, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesOtherincome1() {
        Double lTmp = (Double)get(SES_OTHERINCOME1);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesOtherincome1(double valor) {
        put(SES_OTHERINCOME1, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesOtherincome2() {
        Double lTmp = (Double)get(SES_OTHERINCOME2);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesOtherincome2(double valor) {
        put(SES_OTHERINCOME2, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesFoodSpend() {
        Double lTmp = (Double)get(SES_FOOD_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesFoodSpend(double valor) {
        put(SES_FOOD_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesRentSpend() {
        Double lTmp = (Double)get(SES_RENT_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesRentSpend(double valor) {
        put(SES_RENT_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesLightSpend() {
        Double lTmp = (Double)get(SES_LIGHT_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesLightSpend(double valor) {
        put(SES_LIGHT_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesClothSpend() {
        Double lTmp = (Double)get(SES_CLOTH_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesClothSpend(double valor) {
        put(SES_CLOTH_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesGasSpend() {
        Double lTmp = (Double)get(SES_GAS_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesGasSpend(double valor) {
        put(SES_GAS_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesPhoneSpend() {
        Double lTmp = (Double)get(SES_PHONE_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesPhoneSpend(double valor) {
        put(SES_PHONE_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesCarSpend() {
        Double lTmp = (Double)get(SES_CAR_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesCarSpend(double valor) {
        put(SES_CAR_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesTvSpend() {
        Double lTmp = (Double)get(SES_TV_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesTvSpend(double valor) {
        put(SES_TV_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesTransSpend() {
        Double lTmp = (Double)get(SES_TRANS_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesTransSpend(double valor) {
        put(SES_TRANS_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public double getSesOtherSpend() {
        Double lTmp = (Double)get(SES_OTHER_SPEND);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSesOtherSpend(double valor) {
        put(SES_OTHER_SPEND, new Double(valor));

    }
    //-------------------------------------------------

    public String getSesMotive() {
        return (String)get(SES_MOTIVE);
    }

    public void setSesMotive(String valor) {
        put(SES_MOTIVE, valor);
    }
    //-------------------------------------------------

    public String getSesStatus() {
        return (String)get(SES_STATUS);
    }

    public void setSesStatus(String valor) {
        put(SES_STATUS, valor);
    }
    //-------------------------------------------------

    public String getSesResolution() {
        return (String)get(SES_RESOLUTION);
    }

    public void setSesResolution(String valor) {
        put(SES_RESOLUTION, valor);
    }
    //-------------------------------------------------

    public String getSesEconobs() {
        return (String)get(SES_ECONOBS);
    }

    public void setSesEconobs(String valor) {
        put(SES_ECONOBS, valor);
    }
    //-------------------------------------------------     

    public String getCreatedUser() {
        return (String)get(CREATED_USER);

    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }
    //-------------------------------------------------

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }
    //-------------------------------------------------

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }
    //-------------------------------------------------

    public void setLastUpdateDateTime(Date lastUpdateDate) {
        put(LAST_UPDATE_DATETIME, lastUpdateDate);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    //-------------------------------------------------    

    public long getSesWashmachine() {
        Double lTmp = (Double)get(SES_WASHMACHINE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSesWashmachine(long valor) {
        put(SES_WASHMACHINE, new Double(valor));

    }

    public Date getCaptureDate() {
        Date lTmp = (Date)get(SES_CAPTURE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCaptureDate(Date createdDatetime) {
        put(SES_CAPTURE_DATE, createdDatetime);
    }
}

