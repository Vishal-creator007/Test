package com.avaya.startup.parser;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
		"audioLocation",
	    "standardAudioLocation",
	    "flatFilePath",
	    "callHistoryURL",
	    "transactionHistoryURL",
	    "ani",
	    "enableAppTraces",
	    "callHistoryFlatFilePath",
	    "transactionHistoryFlatFilePath",
	    "callHistoryFlatFileHeader",
	    "restrictedFlag",
	    "transactionHistoryFlatFileHeader",
	    "prefixToRemove",
	    "intANIspan",
	    "endPointURL",
	    "getCustomerInfoFlag",
	    "customerInfoCustomerLevel",
	    "customerInfoCustomerType",
	   
	    
})
@XmlRootElement(name = "Global")
public class Global {

	@XmlElement(name = "AudioLocation", required = true)
    protected String audioLocation;
    @XmlElement(name = "StandardAudioLocation", required = true)
    protected String standardAudioLocation;
    @XmlElement(name = "FlatFilePath", required = true)
    protected String flatFilePath;
    @XmlElement(name = "EnableAppTraces", required = true)
    protected String enableAppTraces;
    @XmlElement(name = "CallHistoryURL", required = true)
    protected String callHistoryURL;
    @XmlElement(name = "TransactionHistoryURL", required = true)
    protected String transactionHistoryURL;
    @XmlElement(name = "ANI", required = true)
    protected String ani;
    @XmlElement(name = "RestrictedFlag", required = true)
    protected String restrictedFlag;
    
   

	@XmlElement(name = "CallHistoryFlatFilePath", required = true)
    protected String callHistoryFlatFilePath;
    @XmlElement(name = "TransactionHistoryFlatFilePath", required = true)
    protected String transactionHistoryFlatFilePath;
    @XmlElement(name = "CallHistoryFlatFileHeader", required = true)
    protected String callHistoryFlatFileHeader;
    @XmlElement(name = "TransactionHistoryFlatFileHeader", required = true)
    protected String transactionHistoryFlatFileHeader;
    @XmlElement(name = "PrefixToRemove", required = true)
    protected String prefixToRemove;
    @XmlElement(name = "INTANIspan", required = true)
    protected String intANIspan;
    
    @XmlElement(name = "EndPointURL", required = true)
    protected String endPointURL;
    @XmlElement(name = "GetCustomerInfoFlag", required = true)
    protected String getCustomerInfoFlag;
    
    @XmlElement(name = "CustomerInfoCustomerLevel", required = true)
    protected String customerInfoCustomerLevel;
    
    @XmlElement(name = "CustomerInfoCustomerType", required = true)
    protected String customerInfoCustomerType;
    

    
    


	public String getRestrictedFlag() {
		return restrictedFlag;
	}
	public void setRestrictedFlag(String restrictedFlag) {
		this.restrictedFlag = restrictedFlag;
	}
	public String getEndPointURL() {
		return endPointURL;
	}
	public void setEndPointURL(String endPointURL) {
		this.endPointURL = endPointURL;
	}
	public String getGetCustomerInfoFlag() {
		return getCustomerInfoFlag;
	}
	public void setGetCustomerInfoFlag(String getCustomerInfoFlag) {
		this.getCustomerInfoFlag = getCustomerInfoFlag;
	}
	public String getCallHistoryFlatFilePath() {
		return callHistoryFlatFilePath;
	}
	public void setCallHistoryFlatFilePath(String callHistoryFlatFilePath) {
		this.callHistoryFlatFilePath = callHistoryFlatFilePath;
	}
	public String getTransactionHistoryFlatFilePath() {
		return transactionHistoryFlatFilePath;
	}
	public void setTransactionHistoryFlatFilePath(String transactionHistoryFlatFilePath) {
		this.transactionHistoryFlatFilePath = transactionHistoryFlatFilePath;
	}
	public String getCallHistoryFlatFileHeader() {
		return callHistoryFlatFileHeader;
	}
	public void setCallHistoryFlatFileHeader(String callHistoryFlatFileHeader) {
		this.callHistoryFlatFileHeader = callHistoryFlatFileHeader;
	}
	public String getTransactionHistoryFlatFileHeader() {
		return transactionHistoryFlatFileHeader;
	}
	public void setTransactionHistoryFlatFileHeader(String transactionHistoryFlatFileHeader) {
		this.transactionHistoryFlatFileHeader = transactionHistoryFlatFileHeader;
	}
	public String getAni() {
		return ani;
	}
	public void setAni(String ani) {
		this.ani = ani;
	}
	public String getCallHistoryURL() {
		return callHistoryURL;
	}
	public void setCallHistoryURL(String callHistoryURL) {
		this.callHistoryURL = callHistoryURL;
	}
	public String getTransactionHistoryURL() {
		return transactionHistoryURL;
	}
	public void setTransactionHistoryURL(String transactionHistoryURL) {
		this.transactionHistoryURL = transactionHistoryURL;
	}
	public String getAudioLocation() {
		return audioLocation;
	}
	public void setAudioLocation(String audioLocation) {
		this.audioLocation = audioLocation;
	}
	public String getStandardAudioLocation() {
		return standardAudioLocation;
	}
	public void setStandardAudioLocation(String standardAudioLocation) {
		this.standardAudioLocation = standardAudioLocation;
	}
	public String getFlatFilePath() {
		return flatFilePath;
	}
	public void setFlatFilePath(String flatFilePath) {
		this.flatFilePath = flatFilePath;
	}
	public String getEnableAppTraces() {
		return enableAppTraces;
	}
	public void setEnableAppTraces(String enableAppTraces) {
		this.enableAppTraces = enableAppTraces;
	}
    public String getRestrictedflag() {
		return restrictedFlag;
	}
	public void setRestrictedflag(String restrictedFlag) {
		this.restrictedFlag = restrictedFlag;
	}
	
	

	public String getPrefixToRemove() {
		return prefixToRemove;
	}
	public void setPrefixToRemove(String prefixToRemove) {
		this.prefixToRemove = prefixToRemove;
	}
	public String getIntANIspan() {
		return intANIspan;
	}
	public void setIntANIspan(String intANIspan) {
		this.intANIspan = intANIspan;
	}
	public String getCustomerInfoCustomerLevel() {
		return customerInfoCustomerLevel;
	}
	public void setCustomerInfoCustomerLevel(String customerInfoCustomerLevel) {
		this.customerInfoCustomerLevel = customerInfoCustomerLevel;
	}
	public String getCustomerInfoCustomerType() {
		return customerInfoCustomerType;
	}
	public void setCustomerInfoCustomerType(String customerInfoCustomerType) {
		this.customerInfoCustomerType = customerInfoCustomerType;
	}
	
	
	
	

}
