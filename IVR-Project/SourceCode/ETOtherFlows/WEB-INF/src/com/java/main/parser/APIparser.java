package com.java.main.parser;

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
@XmlRootElement(name = "API")
public class APIparser {
	
	@XmlElement(name = "IVRType", required = true)
    protected List<APIparser.IVRType> ivrType;

	public List<APIparser.IVRType> getIvrType() {
		return ivrType;
	}
	
	public void setIvrType(List<APIparser.IVRType> ivrType) {
		this.ivrType = ivrType;
	}
	
	@XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "entry"
    })
    public static class IVRType {
		
		@XmlElement(name = "Entry")
        protected List<APIparser.IVRType.Entry> entry;
        @XmlAttribute
        protected String value;
        
        public List<APIparser.IVRType.Entry> getEntry() {
			return entry;
		}

		public void setEntry(List<APIparser.IVRType.Entry> entry) {
			this.entry = entry;
		}

		public String getValue() {
			return value;
		}

		public void setValue(String value) {
			this.value = value;
		}

		@XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "key",
            "value"
      })
    
      public static class Entry {
        
        	@XmlElement(name = "Key", required = true)
            protected String key;
            @XmlElement(name = "Value", required = true)
            protected APIparser.IVRType.Entry.Value value;
            
            
            public String getKey() {
				return key;
			}


			public void setKey(String key) {
				this.key = key;
			}


			public APIparser.IVRType.Entry.Value getValue() {
				return value;
			}


			public void setValue(APIparser.IVRType.Entry.Value value) {
				this.value = value;
			}


			@XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = {
                "endPointURL",
                "inputHeaders",
                "input",
                "outputHeaders",
                "output",
                "successMessage",
                "failureMessage",
                "mWResponseCodeName",
                "mWSuccessResponseCode",
                "aPIResponseCodeName",
                "aPISuccessResponseCode",
                "aPIID",
                "requestType",
                "requestTimeOut"
            })
            public static class Value {
            	
            	@XmlElement(name = "SuccessMessage", required = false)
                protected APIparser.IVRType.Entry.Value.SuccessMessage successMessage;
                @XmlElement(name = "FailureMessage", required = false)
                protected APIparser.IVRType.Entry.Value.FailureMessage failureMessage;
                @XmlElement(name = "EndPointURL", required = false)
                protected String endPointURL;
                @XmlElement(name = "InputHeaders", required = false)
                protected String inputHeaders;
                @XmlElement(name = "Input", required = false)
                protected String input;
                @XmlElement(name = "OutputHeaders", required = false)
                protected String outputHeaders;
                @XmlElement(name = "Output", required = false)
                protected String output;
                @XmlElement(name = "MWResponseCodeName", required = false)
                protected String mWResponseCodeName;
                @XmlElement(name = "MWSuccessResponseCode", required = false)
                protected String mWSuccessResponseCode;
                @XmlElement(name = "APIResponseCodeName", required = false)
                protected String aPIResponseCodeName;
                @XmlElement(name = "APISuccessResponseCode", required = false)
                protected String aPISuccessResponseCode;
                @XmlElement(name = "APIID", required = false)
                protected String aPIID;
                @XmlElement(name = "RequestType", required = false)
                protected String requestType;
                @XmlElement(name = "RequestTimeOut", required = false)
                protected String requestTimeOut;
                
                
                
                public String getmWResponseCodeName() {
					return mWResponseCodeName;
				}



				public void setmWResponseCodeName(String mWResponseCodeName) {
					this.mWResponseCodeName = mWResponseCodeName;
				}



				public String getmWSuccessResponseCode() {
					return mWSuccessResponseCode;
				}



				public void setmWSuccessResponseCode(String mWSuccessResponseCode) {
					this.mWSuccessResponseCode = mWSuccessResponseCode;
				}



				public String getaPIResponseCodeName() {
					return aPIResponseCodeName;
				}



				public void setaPIResponseCodeName(String aPIResponseCodeName) {
					this.aPIResponseCodeName = aPIResponseCodeName;
				}



				public String getaPISuccessResponseCode() {
					return aPISuccessResponseCode;
				}



				public void setaPISuccessResponseCode(String aPISuccessResponseCode) {
					this.aPISuccessResponseCode = aPISuccessResponseCode;
				}



				public String getOutputHeaders() {
					return outputHeaders;
				}



				public void setOutputHeaders(String outputHeaders) {
					this.outputHeaders = outputHeaders;
				}



				public String getOutput() {
					return output;
				}



				public void setOutput(String output) {
					this.output = output;
				}



				public String getRequestType() {
					return requestType;
				}



				public void setRequestType(String requestType) {
					this.requestType = requestType;
				}



				public String getRequestTimeOut() {
					return requestTimeOut;
				}



				public void setRequestTimeOut(String requestTimeOut) {
					this.requestTimeOut = requestTimeOut;
				}



				public APIparser.IVRType.Entry.Value.SuccessMessage getSuccessMessage() {
					return successMessage;
				}



				public void setSuccessMessage(APIparser.IVRType.Entry.Value.SuccessMessage successMessage) {
					this.successMessage = successMessage;
				}



				public APIparser.IVRType.Entry.Value.FailureMessage getFailureMessage() {
					return failureMessage;
				}



				public void setFailureMessage(APIparser.IVRType.Entry.Value.FailureMessage failureMessage) {
					this.failureMessage = failureMessage;
				}



				public String getEndPointURL() {
					return endPointURL;
				}



				public void setEndPointURL(String endPointURL) {
					this.endPointURL = endPointURL;
				}



				public String getInputHeaders() {
					return inputHeaders;
				}



				public void setInputHeaders(String inputHeaders) {
					this.inputHeaders = inputHeaders;
				}



				public String getInput() {
					return input;
				}



				public void setInput(String input) {
					this.input = input;
				}



				public String getaPIID() {
					return aPIID;
				}



				public void setaPIID(String aPIID) {
					this.aPIID = aPIID;
				}



				@XmlAccessorType(XmlAccessType.FIELD)
                @XmlType(name = "", propOrder = {
                    "value"
                })
                public static class SuccessMessage {

                    @XmlValue
                    protected String value;
                    @XmlAttribute(name = "NextNode")
                    protected String nextNode;

                  
                    public String getValue() {
                        return value;
                    }

                   
                    public void setValue(String value) {
                        this.value = value;
                    }

                 
                    public String getNextNode() {
                        return nextNode;
                    }

                   
                    public void setNextNode(String value) {
                        this.nextNode = value;
                    }

                }


               
                @XmlAccessorType(XmlAccessType.FIELD)
                @XmlType(name = "", propOrder = {
                    "value"
                })
                public static class FailureMessage {

                    @XmlValue
                    protected String value;
                    @XmlAttribute(name = "NextNode")
                    protected String nextNode;

                   
                    public String getValue() {
                        return value;
                    }

                   
                    public void setValue(String value) {
                        this.value = value;
                    }

                  
                    public String getNextNode() {
                        return nextNode;
                    }

                  
                    public void setNextNode(String value) {
                        this.nextNode = value;
                    }

                }
                
                
            }
      
        }
	}
	
}
