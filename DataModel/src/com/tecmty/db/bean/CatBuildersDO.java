package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatBuildersDO extends DataObject{
   
   private static final String CLASS_NAME = "com.tecmty.db.bean.CatBuildersDO";
   
   private static final String DO_SCHEMA = Constants.DO_SCHEMA;
   private static final String DO_TABLE = "CAT_BUILDERS";
   private static final String DO_SCTAB = DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
   private static final String BLD_ID = "BLD_ID";
   private static final String BLD_DESCRIPTION = "BLD_DESCRIPTION";
   private static final String BLD_STATUS = "BLD_STATUS";
   
   private static final String[] fields =  { BLD_ID, BLD_DESCRIPTION, BLD_STATUS };
   
   private HashMap pk;
   
   public String getDOSchema(){
       return DO_SCHEMA;
   }
   public String getDOTable(){    
        return DO_TABLE;
   }
   public String getDOScTab(){
       return DO_SCTAB;
   }
   public String getClassName(){
       return CLASS_NAME;
   }
   public List getFields(){
       return new ArrayList(Arrays.asList(fields));
   }
   protected void setPk(HashMap pk){
       setBldId(Long.parseLong((String)pk.get(BLD_ID)));
       setPk();
    }
    
    protected void setPk(){
        pk = new HashMap();
        pk.put(BLD_ID, new Long(getBldId()));
    }
    
    public HashMap getPk(){
        return pk;
    }
    
    public static DataObject buildFromDO(HashMap hm0rg){
        return buildFromDO(hm0rg, new CatBuildersDO());
    }
    public long getBldId(){
        Double lTmp = (Double)get(BLD_ID);
        if (lTmp != null){
            return lTmp.longValue();
        }
        return 0L;
    }
    
    public void setBldId(long bldId){
        put(BLD_ID, new Double(bldId));
    }
    
    public String getBldDescription(){
        return (String)get(BLD_DESCRIPTION);
    }
    
    public void setBldDescription(String bldDescription){
        put(BLD_DESCRIPTION, bldDescription);
    }
    
    public String getBldStatus(){
        return (String)get(BLD_STATUS);
    }
    public void setBldStatus(String bldStatus){
       put(BLD_STATUS, bldStatus); 
    }
    
    
   }
