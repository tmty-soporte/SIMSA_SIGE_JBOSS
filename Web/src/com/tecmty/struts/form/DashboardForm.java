package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;

public class DashboardForm extends FormBase
{
	private static Log log = LogFactory.getLog(DashboardForm.class);
	
	private String info;
    private String lecturs;
    private String rdr_id;
    private String rdr_name;
    private String montoIni;
    private String montoFin;
    private String rteId;
    private String rteDescription;
    private String subId;
    private String subName;
    private String secId;
    private String secName;
    private String regs;
    private String anmId;
    private String anmDescription;
    private String indId;
    private String indDescription;
    private String cccPeriodId;
    private String cccPeriodDes;
    
    private String itemId;
    private String itemTitle;
    private String itemAxn;
    private String itemIcon;
    
    public void reset(ActionMapping mapping, HttpServletRequest request)
    {
        super.reset(mapping, request);
        info = null;
        setAxn(null);
        montoIni = null;
        montoFin = null;
        rteId = null;
        rteDescription = null;
        subId = null;
        subName = null;
        secId = null;
        secName = null;
        regs = null;
        anmId = null;
        anmDescription = null;
        indId = null;
        indDescription = null;
        cccPeriodId = null;
        cccPeriodDes = null;
        itemId = null;
        itemTitle = null;
        itemAxn = null;
        itemIcon = null;
    }

    public void setInfo(String info)
    {
        this.info = info;
    }

    public String getInfo()
    {
        return info;
    }

    public void setLecturs(String lecturs)
    {
        this.lecturs = lecturs;
    }

    public String getLecturs()
    {
        return lecturs;
    }

    public void setRdr_id(String rdr_id)
    {
        this.rdr_id = rdr_id;
    }

    public String getRdr_id()
    {
        return rdr_id;
    }

    public void setRdr_name(String rdr_name)
    {
        this.rdr_name = rdr_name;
    }

    public String getRdr_name()
    {
        return rdr_name;
    }
    
    public void setMontoIni(String montoIni)
    {
        this.montoIni = montoIni;
    }

    public String getMontoIni()
    {
        return montoIni;
    }

    public void setMontoFin(String montoFin)
    {
        this.montoFin = montoFin;
    }

    public String getMontoFin()
    {
        return montoFin;
    }

    public void setRteId(String rteId)
    {
        this.rteId = rteId;
    }

    public String getRteId()
    {
        return rteId;
    }
    
    public void setRteDescription(String rteDescription)
    {
        this.rteDescription = rteDescription;
    }

    public String getRteDescription()
    {
        return rteDescription;
    }

    public void setSubId(String subId)
    {
        this.subId = subId;
    }

    public String getSubId()
    {
        return subId;
    }
    
    public void setSubName(String subName)
    {
        this.subName = subName;
    }

    public String getSubName()
    {
        return subName;
    }
    
    public void setSecId(String secId)
    {
        this.secId = secId;
    }

    public String getSecId()
    {
        return secId;
    }
    
    public void setSecName(String secName)
    {
        this.secName = secName;
    }

    public String getSecName()
    {
        return secName;
    }

    public void setRegs(String regs)
    {
        this.regs = regs;
    }

    public String getRegs()
    {
        return regs;
    }
    
    public void setAnmId(String anmId)
    {
        this.anmId = anmId;
    }

    public String getAnmId()
    {
        return anmId;
    }
    
    public void setAnmDescription(String anmDescription)
    {
        this.anmDescription = anmDescription;
    }

    public String getAnmDescription()
    {
        return anmDescription;
    }
    
    public void setIndId(String indId)
    {
        this.indId = indId;
    }

    public String getIndId()
    {
        return indId;
    }
    
    public void setIndDescription(String indDescription)
    {
        this.indDescription = indDescription;
    }

    public String getIndDescription()
    {
        return indDescription;
    }

    public void setCccPeriodId(String cccPeriodId)
    {
        this.cccPeriodId = cccPeriodId;
    }

    public String getCccPeriodId()
    {
        return cccPeriodId;
    }

    public void setCccPeriodDes(String cccPeriodDes)
    {
        this.cccPeriodDes = cccPeriodDes;
    }

    public String getCccPeriodDes()
    {
        return cccPeriodDes;
    }
    
    public void setItemId(String itemId)
    {
        this.itemId = itemId;
    }
    
    public String getItemId()
    {
        return itemId;
    }
    
    public void setItemTitle(String itemTitle)
    {
        this.itemTitle = itemTitle;
    }
    
    public String getItemTitle()
    {
        return itemTitle;
    }
    
    public void setItemAxn(String itemAxn)
    {
        this.itemAxn = itemAxn;
    }
    
    public String getItemAxn()
    {
        return itemAxn;
    }
    
    public void setItemIcon(String itemIcon)
    {
        this.itemIcon = itemIcon;
    }
    
    public String getItemIcon()
    {
        return itemIcon;
    }
}
