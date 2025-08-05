package com.java.main.parser;

public class MainXmlBean {

	private String CLASS_NAME = "XmlBean";
	private  String aPIXmlName;
	private  String xmlFilePath;
	private  String ivrTypeXmlName;
	private  String configXmlName;
	public String getCLASS_NAME() {
		return CLASS_NAME;
	}
	public void setCLASS_NAME(String cLASS_NAME) {
		CLASS_NAME = cLASS_NAME;
	}
	public String getXmlFilePath() {
		return xmlFilePath;
	}
	public void setXmlFilePath(String xmlFilePath) {
		this.xmlFilePath = xmlFilePath;
	}
	public String getIvrTypeXmlName() {
		return ivrTypeXmlName;
	}
	public void setIvrTypeXmlName(String ivrTypeXmlName) {
		this.ivrTypeXmlName = ivrTypeXmlName;
	}
	public String getConfigXmlName() {
		return configXmlName;
	}
	public void setConfigXmlName(String configXmlName) {
		this.configXmlName = configXmlName;
	}
	public String getaPIXmlName() {
		return aPIXmlName;
	}
	public void setaPIXmlName(String aPIXmlName) {
		this.aPIXmlName = aPIXmlName;
	}
	
   
}
