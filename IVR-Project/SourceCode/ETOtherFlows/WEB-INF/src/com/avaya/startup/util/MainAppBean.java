package com.avaya.startup.util;

import com.java.main.parser.MainAppXML;

public class MainAppBean {

	private MainAppBean() {}
	 
	private static MainAppBean objAppBean = null;
	
	private MainAppXML appXml;

	public MainAppXML getObjAppXml() {
		return appXml;
	}

	public void setObjAppXml(MainAppXML objAppXml) {
		this.appXml = objAppXml;
	}

	// Providing Global point of access
    public static MainAppBean getInstance() {
        if (null == objAppBean) {
        	objAppBean = new MainAppBean();
        }
        return objAppBean;
    }
    
}
