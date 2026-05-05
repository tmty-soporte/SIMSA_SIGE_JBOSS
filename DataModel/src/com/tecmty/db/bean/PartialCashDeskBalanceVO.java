package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class PartialCashDeskBalanceVO extends PartialCashDeskBalanceDO {
    private static final String USUARIO_NAME = "USUARIO_NAME";

    private static final String[] fields = { USUARIO_NAME };

    public PartialCashDeskBalanceVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PartialCashDeskBalanceVO());
    }

    public String getPcdskbDateString() {
        Date d = getPcdskbDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.TIME_FORMAT.format(d);
    }

    public double getTotal() {
        return Math.rint((getPcdskbCoinsAmount() + getPcdskbBillsAmount() + 
                          getPcdskbVoucherAmount() + getPcdskbCheckAmount()) * 
                         100) / 100;
    }
}
