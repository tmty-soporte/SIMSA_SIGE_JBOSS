package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class FileValidationDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.FileNameDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "FILE_VALIDATION";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String FILE_NAME = "FILE_NAME";
    private static final String FILE_STATUS = "FILE_STATUS";

    private static final String[] fields = { FILE_NAME, FILE_STATUS };

    private HashMap pk;


    public FileValidationDO() {
    }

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
        setFileName(((String)pk.get(FILE_NAME)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(FILE_NAME, new Long(getFileName()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FileValidationDO());
    }

    public void setFileName(String fileName) {
        put(FILE_NAME, fileName);
    }

    public String getFileName() {
        return (String)get(FILE_NAME);
    }

    public void setFileStatus(String fileStatus) {
        put(FILE_STATUS, fileStatus);
    }


    public String getFileStatus() {
        return (String)get(FILE_STATUS);
    }
}
