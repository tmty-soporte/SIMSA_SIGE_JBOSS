package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatLevelsDiscountsVO extends CatLevelsDiscountsDO {
    private static final String MAX_AMOUNT_DISCOUNT = "MAX_AMOUNT_DISCOUNT";

    private static final String[] fields = { MAX_AMOUNT_DISCOUNT };

    public CatLevelsDiscountsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatLevelsDiscountsVO());
    }

    public double getMaxAmountDiscount() {
        Double dTmp = (Double)get(MAX_AMOUNT_DISCOUNT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMaxAmountDiscount(double maxAmountDiscount) {
        put(MAX_AMOUNT_DISCOUNT, new Double(maxAmountDiscount));
    }
}
