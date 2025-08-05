package com.java.main.parser;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlValue;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "ivrType"
})
@XmlRootElement(name = "Config")
public class Config {
	
	@XmlElement(name = "IVRType")
    protected List<Config.IVRType> ivrType;
	
	    public List<Config.IVRType> getIvrType() {
	    	if (ivrType == null) {
	            ivrType = new ArrayList<Config.IVRType>();
	        }
			return ivrType;
		}

		public void setIvrType(List<Config.IVRType> ivrType) {
			this.ivrType = ivrType;
		}

		@XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "value"
        })
	    public static class IVRType {
			
	    	public String getType() {
				return type;
			}

			public void setType(String type) {
				this.type = type;
			}

			@XmlElement(name = "Value", required = true)
            protected Config.IVRType.Value value;

			@XmlAttribute
	    	protected String type;
			
			@XmlAccessorType(XmlAccessType.FIELD)
	         @XmlType(name = "", propOrder = {
	             "interDigitTimeOut",
	             "noInputTimeOut",
	             "maxTriesValue",
	             "maxNoInputTries",
	             "maxNoMatchTries",
	             "retryCumulativeFlag",
	             "noInputPrompt",
	             "noMatchPrompt",
	             "triesExceedPrompt",
	             "defaultLanguage",
	             "nextNode",
	             "originTimeZone",
	             "workingHoursCheck",
	             "workDays",
	             "workTime",
	             "transferMessage",
	             "closedMessage",
	             "transfer994DNIS",
	             "transferVDN",
	             "language",
	             "languageCode",
	             "transfer994Agent",
	             "transfer980interAgent",
	             "transfer555Agent",
	             "endCallAnn"
	         })
			 public static class Value {
				 
				@XmlElement(name = "InterDigitTimeOut", required = false)
	            protected String interDigitTimeOut;
				
				@XmlElement(name = "NoInputTimeOut", required = false)
	            protected String noInputTimeOut;
				
				@XmlElement(name = "MaxTriesValue", required = false)
	            protected String maxTriesValue;
				
				@XmlElement(name = "NoInputPrompt", required = false)
	            protected String noInputPrompt;
				
				@XmlElement(name = "NoMatchPrompt", required = false)
	            protected String noMatchPrompt;
				
				@XmlElement(name = "RetryCumulativeFlag", required = false)
	            protected String retryCumulativeFlag;
				
				@XmlElement(name = "MaxNoInputTries", required = false)
	            protected String maxNoInputTries;
				
				@XmlElement(name = "MaxNoMatchTries", required = false)
	            protected String maxNoMatchTries;
				
				@XmlElement(name = "TriesExceedPrompt", required = false)
	            protected String triesExceedPrompt;
				
				@XmlElement(name = "DefaultLanguage", required = true)
	            protected String defaultLanguage;
				
				@XmlElement(name = "NextNode", required = true)
	            protected String nextNode;
				
				@XmlElement(name = "OriginTimeZone", required = true)
	            protected String originTimeZone;
				
				@XmlElement(name = "WorkingHoursCheck", required = true)
	            protected String workingHoursCheck;
				
				@XmlElement(name = "WorkDays", required = true)
	            protected String workDays;
				
				@XmlElement(name = "WorkTime", required = true)
	            protected String workTime;
				
				@XmlElement(name = "ClosedMessage", required = true)
	            protected String closedMessage;
				
				@XmlElement(name = "EndCallAnn", required = true)
	            protected String endCallAnn;
				
				@XmlElement(name = "Transfer994DNIS", required = true)
	            protected String transfer994DNIS;
				
				@XmlElement(name = "TransferVDN", required = true)
	            protected String transferVDN;
				
				@XmlElement(name = "Language", required = true)
	            protected String language;
				
				@XmlElement(name = "LanguageCode", required = true)
	            protected String languageCode;
				
				@XmlElement(name = "TransferMessage", required = false)
	            protected Config.IVRType.Value.TransferMessage transferMessage;
				
				@XmlElement(name = "Transfer994Agent", required = true)
	            protected String transfer994Agent;
				
				@XmlElement(name = "Transfer980InterAgent", required = true)
	            protected String transfer980interAgent;
				
				@XmlElement(name = "Transfer555Agent", required = true)
	            protected String transfer555Agent;




				public String getTransfer555Agent() {
					return transfer555Agent;
				}


				public void setTransfer555Agent(String transfer555Agent) {
					this.transfer555Agent = transfer555Agent;
				}


				public String getTransfer980interAgent() {
					return transfer980interAgent;
				}


				public void setTransfer980interAgent(String transfer980interAgent) {
					this.transfer980interAgent = transfer980interAgent;
				}


				public String getTransfer994Agent() {
					return transfer994Agent;
				}


				public void setTransfer994Agent(String transfer994Agent) {
					this.transfer994Agent = transfer994Agent;
				}


				public String getLanguageCode() {
					return languageCode;
				}


				public void setLanguageCode(String languageCode) {
					this.languageCode = languageCode;
				}



			
				public String getLanguage() {
					return language;
				}


				public void setLanguage(String language) {
					this.language = language;
				}


				public String getTransferVDN() {
					return transferVDN;
				}


				public void setTransferVDN(String transferVDN) {
					this.transferVDN = transferVDN;
				}


				public String getTransfer994DNIS() {
					return transfer994DNIS;
				}


				public void setTransfer994DNIS(String transfer994dnis) {
					transfer994DNIS = transfer994dnis;
				}


				public String getInterDigitTimeOut() {
					return interDigitTimeOut;
				}




				public void setInterDigitTimeOut(String interDigitTimeOut) {
					this.interDigitTimeOut = interDigitTimeOut;
				}




				public String getNoInputTimeOut() {
					return noInputTimeOut;
				}




				public void setNoInputTimeOut(String noInputTimeOut) {
					this.noInputTimeOut = noInputTimeOut;
				}




				public String getMaxTriesValue() {
					return maxTriesValue;
				}




				public void setMaxTriesValue(String maxTriesValue) {
					this.maxTriesValue = maxTriesValue;
				}




				public String getNoInputPrompt() {
					return noInputPrompt;
				}




				public void setNoInputPrompt(String noInputPrompt) {
					this.noInputPrompt = noInputPrompt;
				}




				public String getNoMatchPrompt() {
					return noMatchPrompt;
				}




				public void setNoMatchPrompt(String noMatchPrompt) {
					this.noMatchPrompt = noMatchPrompt;
				}




				public String getRetryCumulativeFlag() {
					return retryCumulativeFlag;
				}




				public void setRetryCumulativeFlag(String retryCumulativeFlag) {
					this.retryCumulativeFlag = retryCumulativeFlag;
				}




				public String getMaxNoInputTries() {
					return maxNoInputTries;
				}




				public void setMaxNoInputTries(String maxNoInputTries) {
					this.maxNoInputTries = maxNoInputTries;
				}




				public String getMaxNoMatchTries() {
					return maxNoMatchTries;
				}




				public void setMaxNoMatchTries(String maxNoMatchTries) {
					this.maxNoMatchTries = maxNoMatchTries;
				}




				public String getTriesExceedPrompt() {
					return triesExceedPrompt;
				}




				public void setTriesExceedPrompt(String triesExceedPrompt) {
					this.triesExceedPrompt = triesExceedPrompt;
				}




				public String getDefaultLanguage() {
					return defaultLanguage;
				}




				public void setDefaultLanguage(String defaultLanguage) {
					this.defaultLanguage = defaultLanguage;
				}




				public String getNextNode() {
					return nextNode;
				}




				public void setNextNode(String nextNode) {
					this.nextNode = nextNode;
				}




				public String getOriginTimeZone() {
					return originTimeZone;
				}




				public void setOriginTimeZone(String originTimeZone) {
					this.originTimeZone = originTimeZone;
				}




				public String getWorkingHoursCheck() {
					return workingHoursCheck;
				}




				public void setWorkingHoursCheck(String workingHoursCheck) {
					this.workingHoursCheck = workingHoursCheck;
				}




				public String getWorkDays() {
					return workDays;
				}




				public void setWorkDays(String workDays) {
					this.workDays = workDays;
				}




				public String getWorkTime() {
					return workTime;
				}




				public void setWorkTime(String workTime) {
					this.workTime = workTime;
				}




				public String getClosedMessage() {
					return closedMessage;
				}




				public void setClosedMessage(String closedMessage) {
					this.closedMessage = closedMessage;
				}




				public String getEndCallAnn() {
					return endCallAnn;
				}




				public void setEndCallAnn(String endCallAnn) {
					this.endCallAnn = endCallAnn;
				}




				public Config.IVRType.Value.TransferMessage getTransferMessage() {
					return transferMessage;
				}




				public void setTransferMessage(Config.IVRType.Value.TransferMessage transferMessage) {
					this.transferMessage = transferMessage;
				}



				@XmlAccessorType(XmlAccessType.FIELD)
	             @XmlType(name = "", propOrder = {
	                 "value"
	             })
				 public static class TransferMessage {

	                 @XmlValue
	                 protected String value;
	                 public String getValue() {
						return value;
					}
					public void setValue(String value) {
						this.value = value;
					}
					
					@XmlAttribute
	                 protected String flag;
					public String getFlag() {
						return flag;
					}
					public void setFlag(String flag) {
						this.flag = flag;
					}
		    	 }
				
			 }
		}
}
