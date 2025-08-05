package com.avaya.startup.util;

import com.avaya.startup.parser.StartUpAppXML;

public class AppBean {

	private AppBean() {}
	 
	private static AppBean objAppBeanMob121 = null;
	
	private StartUpAppXML appXml;

	public StartUpAppXML getObjAppXml() {
		return appXml;
	}

	public void setObjAppXml(StartUpAppXML objAppXml) {
		this.appXml = objAppXml;
	}

	// Providing Global point of access
    public static AppBean getInstance() {
        if (null == objAppBeanMob121) {
        	objAppBeanMob121 = new AppBean();
        }
        return objAppBeanMob121;
    }
    
}
