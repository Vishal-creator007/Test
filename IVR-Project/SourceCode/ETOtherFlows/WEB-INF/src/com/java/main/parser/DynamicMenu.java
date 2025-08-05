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
@XmlRootElement(name = "DynamicMenu")
public class DynamicMenu {

	@XmlElement(name = "IVRType", required = true)
    protected List<DynamicMenu.IVRType> ivrType;
	
	public List<DynamicMenu.IVRType> getIvrType() {
		return ivrType;
	}

	public void setIvrType(List<DynamicMenu.IVRType> ivrType) {
		this.ivrType = ivrType;
	}

		@XmlAccessorType(XmlAccessType.FIELD)
	    @XmlType(name = "", propOrder = {
	        "entry"
	    })
	    public static class IVRType {
		 
	    	@XmlElement(name = "Entry")
	        protected List<DynamicMenu.IVRType.Entry> entry;
	        @XmlAttribute
	        protected String value;
	        
	        public List<DynamicMenu.IVRType.Entry> getEntry() {
				return entry;
			}

			public void setEntry(List<DynamicMenu.IVRType.Entry> entry) {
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
	             protected DynamicMenu.IVRType.Entry.Value value;
	             
	             public String getKey() {
					return key;
				}

				public void setKey(String key) {
					this.key = key;
				}

				public DynamicMenu.IVRType.Entry.Value getValue() {
					return value;
				}

				public void setValue(DynamicMenu.IVRType.Entry.Value value) {
					this.value = value;
				}

				@XmlAccessorType(XmlAccessType.FIELD)
	                @XmlType(name = "", propOrder = {
	                    "prompts",
	                    "grammars",
	                    "nextNode",
	                    "stateID",
	                    "menusDescription",
	                    "noInput",
	                    "noMatch",
	                    "retry",
	                    "agentId",
	                    "timeOut"
	                })
	                public static class Value {
	            	 
	            	 @XmlElement(name = "Prompts", required = false)
	                 protected DynamicMenu.IVRType.Entry.Value.Prompts prompts;
	                 @XmlElement(name = "Grammars", required = false)
	                 protected DynamicMenu.IVRType.Entry.Value.Grammars grammars;
	                 @XmlElement(name = "NextNode", required = false)
	                 protected String nextNode;
	                 @XmlElement(name = "StateID", required = false)
	                 protected String stateID;
	                 @XmlElement(name = "MenusDescription", required = false)
	                 protected String menusDescription;
	                 @XmlElement(name = "NoInput", required = false)
	                 protected DynamicMenu.IVRType.Entry.Value.NoInput noInput;
	                 @XmlElement(name = "NoMatch", required = false)
	                 protected DynamicMenu.IVRType.Entry.Value.NoMatch noMatch;
	                 @XmlElement(name = "AgentId", required = false)
	                 protected String agentId;
	                 @XmlElement(name = "Retry", required = false)
	                 protected String retry;
	                 @XmlElement(name = "TimeOut", required = false)
	                 protected String timeOut;
	                 
	                 
	                 public String getAgentId() {
						return agentId;
					}


					public void setAgentId(String agentId) {
						this.agentId = agentId;
					}



					public DynamicMenu.IVRType.Entry.Value.Prompts getPrompts() {
						return prompts;
					}



					public void setPrompts(DynamicMenu.IVRType.Entry.Value.Prompts prompts) {
						this.prompts = prompts;
					}



					public DynamicMenu.IVRType.Entry.Value.Grammars getGrammars() {
						return grammars;
					}



					public void setGrammars(DynamicMenu.IVRType.Entry.Value.Grammars grammars) {
						this.grammars = grammars;
					}



					public String getNextNode() {
						return nextNode;
					}



					public void setNextNode(String nextNode) {
						this.nextNode = nextNode;
					}



					public String getStateID() {
						return stateID;
					}



					public void setStateID(String stateID) {
						this.stateID = stateID;
					}



					public String getMenusDescription() {
						return menusDescription;
					}



					public void setMenusDescription(String menusDescription) {
						this.menusDescription = menusDescription;
					}



					public DynamicMenu.IVRType.Entry.Value.NoInput getNoInput() {
						return noInput;
					}



					public void setNoInput(DynamicMenu.IVRType.Entry.Value.NoInput noInput) {
						this.noInput = noInput;
					}



					public DynamicMenu.IVRType.Entry.Value.NoMatch getNoMatch() {
						return noMatch;
					}



					public void setNoMatch(DynamicMenu.IVRType.Entry.Value.NoMatch noMatch) {
						this.noMatch = noMatch;
					}



					public String getRetry() {
						return retry;
					}



					public void setRetry(String retry) {
						this.retry = retry;
					}



					public String getTimeOut() {
						return timeOut;
					}



					public void setTimeOut(String timeOut) {
						this.timeOut = timeOut;
					}



					@XmlAccessorType(XmlAccessType.FIELD)
	                    @XmlType(name = "", propOrder = {
	                        "value"
	                    })
	                    public static class Grammars {

	                        @XmlValue
	                        protected String value;
	                        @XmlAttribute
	                        protected String type;

	                      
	                        public String getValue() {
	                            return value;
	                        }

	                       
	                        public void setValue(String value) {
	                            this.value = value;
	                        }

	                       
	                        public String getType() {
	                            return type;
	                        }

	                       
	                        public void setType(String value) {
	                            this.type = value;
	                        }

	                    }


	                  
	                    @XmlAccessorType(XmlAccessType.FIELD)
	                    @XmlType(name = "", propOrder = {
	                        "value"
	                    })
	                    public static class NoInput {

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
	                    public static class NoMatch {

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
	                    public static class Prompts {

	                        @XmlValue
	                        protected String value;
	                        @XmlAttribute
	                        protected String bargein;

	                       
	                        public String getValue() {
	                            return value;
	                        }

	                       
	                        public void setValue(String value) {
	                            this.value = value;
	                        }

	                     
	                        public String getBargein() {
	                            return bargein;
	                        }

	                     
	                        public void setBargein(String value) {
	                            this.bargein = value;
	                        }

	                    }
	                    
	             }
	        }
	    }
	
}
