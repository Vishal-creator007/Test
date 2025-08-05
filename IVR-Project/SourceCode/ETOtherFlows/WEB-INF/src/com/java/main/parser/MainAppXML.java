package com.java.main.parser;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import org.apache.log4j.Logger;

import com.avaya.startup.parser.XMLConstants;

public class MainAppXML {

    static final Logger log = Logger.getLogger(MainAppXML.class);
	
	public MainAppXML(MainXmlBean objXmlBean){
		this.objXmlBean = objXmlBean;
	}
	
	String CLASS_NAME = "MainAppXML";
	private MainXmlBean objXmlBean;
	private String xmlFilePath;
	private Map<String, File> objMapXmlFile = null;
	private File xmlFileObj= null;
	private JAXBContext jaxbContext=null;
	private Map<String, Long> fileLastModifiedTime = null;
	private Map<String, HashMap<String, String>> objMapDynamicXml = null;
	private Map<String, HashMap<String, String>> objMapConfigXml = null;
	private Map<String, HashMap<String, String>> objMapAPIXml = null;

	public  String getXmlFilePath() {
		return xmlFilePath;
	}

	public  void setXmlFilePath(String xmlFilePath) {
		this.xmlFilePath = xmlFilePath;
	}
	
	//Set File Instance
		public  void setFileInstance(String xmlFileName,String xmlPath){
			if(objMapXmlFile == null){
				objMapXmlFile = new HashMap<>();
			}else{
				
				xmlFileObj = objMapXmlFile.get(xmlFileName);
			}
			if(xmlFileObj==null){
				xmlFileObj = new File(xmlPath+xmlFileName+XMLConstants.EXTENSION_XML);
				objMapXmlFile.put(xmlFileName, xmlFileObj);
			}
		}
		
		public  File getFileInstance(String xmlFileName){
			File fileObj;
			if(objMapXmlFile != null && objMapXmlFile.containsKey(xmlFileName)){
					fileObj = objMapXmlFile.get(xmlFileName);
			}else{
				fileObj = new File(xmlFileName);
			}
			return fileObj;
		}
		
		//Set last modified time of file
		public  void setFileLastModifiedTime(String xmlFileName, long modifiedTime){
			if(fileLastModifiedTime == null){
				fileLastModifiedTime = new HashMap<>();
				
			}		
			fileLastModifiedTime.put(xmlFileName, modifiedTime);
		}
		
		public  long getFileLastModifiedTime(String xmlFileName){
			if(fileLastModifiedTime == null || !fileLastModifiedTime.containsKey(xmlFileName)){
				return 0;  
			}else{
				return fileLastModifiedTime.get(xmlFileName);
				
			}		
		}
		
		synchronized void loadXmlDynamicDR(String xmlFileName,String market){
			try {
					long lastModifiedTime = getFileLastModifiedTime(xmlFileName);
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for MARKET "+" "+xmlFileName+" XML is "+lastModifiedTime+"...");
					if(lastModifiedTime == 0){
						long currentModifiedTime = getFileInstance(xmlFileName).lastModified();
						setFileLastModifiedTime(xmlFileName, currentModifiedTime);
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for DR Circle "+market+" "+xmlFileName+" XML is "+currentModifiedTime+"...");
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"MARKET "+" "+xmlFileName+"  XML values will be loaded... ");
						parseXmlDynamic(xmlFileName,market);
					}else{
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+" MARKET "+" "+xmlFileName+"  XML values are already loaded... ");
					}
					
			} catch (Exception e) {
				log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading MARKET "+" "+xmlFileName+" XML. Exception=" + e);
			}
		} 
		
		//Parse Dynamic XML
		public  void parseXmlDynamic(String xmlFileName,String market) {
			StringBuilder key;

			try {
				if(objMapDynamicXml == null){
					objMapDynamicXml = new HashMap<>();
					setFileLastModifiedTime(xmlFileName, getFileInstance(xmlFileName).lastModified());
				}
				
				jaxbContext = JAXBContext.newInstance(DynamicMenu.class);
				Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
				
				
				if(getFileInstance(xmlFileName).exists()){
					DynamicMenu dynamicMenu = (DynamicMenu) jaxbUnmarshaller.unmarshal(getFileInstance(xmlFileName));
					List<DynamicMenu.IVRType> list= dynamicMenu.getIvrType();  
					key = new StringBuilder(XMLConstants.SEPARATOR_EMPTY);
					for(com.java.main.parser.DynamicMenu.IVRType ans:list)  
			        {
						key.append(ans.getValue());
						
						for(com.java.main.parser.DynamicMenu.IVRType.Entry entry : ans.getEntry())
						{
							key.append(XMLConstants.SEPARATOR_PIPE+entry.getKey());
							int intKeyEntryLength=key.length();
							int intEntryValueLength=entry.getKey().length()+1;
							com.java.main.parser.DynamicMenu.IVRType.Entry.Value value=entry.getValue();
							HashMap<String, String> hashMap=new HashMap<>();
							hashMap.put(XMLConstants.PROMPTS,	value.getPrompts().getValue().trim());
							hashMap.put(XMLConstants.BARGEIN,	value.getPrompts().getBargein().trim());
							hashMap.put(XMLConstants.GRAMMARS,value.getGrammars().getValue());
							hashMap.put(XMLConstants.GRAMMAR_TYPE,value.getGrammars().getType());
							hashMap.put(XMLConstants.NEXT_NODE,value.getNextNode().trim());
							hashMap.put(XMLConstants.STATE_ID,value.getStateID().trim());
							hashMap.put(XMLConstants.MENU_DESC,value.getMenusDescription().trim());
							hashMap.put(XMLConstants.NI_PROMPT,value.getNoInput().getValue().trim());
							hashMap.put(XMLConstants.NI_NEXT_NODE,value.getNoInput().getNextNode().trim());
							hashMap.put(XMLConstants.NM_PROMPT,value.getNoMatch().getValue().trim());
							hashMap.put(XMLConstants.NM_NEXT_NODE,value.getNoMatch().getNextNode().trim());
							hashMap.put(XMLConstants.RETRY,value.getRetry().trim());
							hashMap.put(XMLConstants.MENU_TIMEOUT,value.getTimeOut());
							hashMap.put(XMLConstants.AGENT_ID,value.getAgentId().trim());

							
							objMapDynamicXml.put(key.toString(), hashMap);
							log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+key.toString()+" "+hashMap);
							key = new StringBuilder(key.subSequence(0, intKeyEntryLength-(intEntryValueLength)));
						}
			        }
					
				}else{
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"UAE"+" "+xmlFileName+" XML not found...");
				}
			} 
			catch (Exception ex) {
				ex.printStackTrace();
				log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading "+"UAE"+" "+xmlFileName+" XML. Exception=" + ex);
			}
		}
		
		public  Map<String, String> getXmlDynamic(String key,String market) {
			HashMap<String, String> result=new HashMap<>();
			try {
				String[] strArrayKey=key.split(XMLConstants.SEPARATOR_PIPE);
				log.info("DYNAM : " + strArrayKey[1]);
				loadXmlDynamicDR(objXmlBean.getIvrTypeXmlName(),market);	
				if (objMapDynamicXml.containsKey(key)) {
						result=objMapDynamicXml.get(key);
					} else{
						
						result.put(XMLConstants.NA,XMLConstants.NA);
					}
			} 
			catch (Exception e){
				log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Exception in getting circle id "+key.split(XMLConstants.SEPARATOR_UNDERSCORE)[0]+" "+key.split(XMLConstants.SEPARATOR_UNDERSCORE)[1]+" XML values:" + e);
				result.put(XMLConstants.NA,XMLConstants.NA);
			}
			return result;
		}
		public synchronized void reloadXmlDynamicIfChanged(String xmlFileName,String market){
			try {
				long currentModifiedTime = getFileInstance(xmlFileName).lastModified();
				long lastModifiedTime = getFileLastModifiedTime(xmlFileName);
				if (currentModifiedTime > lastModifiedTime && currentModifiedTime != 0) {
					setFileLastModifiedTime(xmlFileName, currentModifiedTime);
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for "+xmlFileName+" XML is "+currentModifiedTime+"...");
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for "+xmlFileName+" XML is "+lastModifiedTime+"...");
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Circle ID "+" "+xmlFileName+"  XML changed and values will be reloaded... ");
					parseXmlDynamic(xmlFileName,market);
				}
			} catch (Exception e) {
				log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Circle ID "+" "+xmlFileName+". Exception=" + e);
				
			}
		}
		
		//Parse Configuration XML
		public  void parseXmlConfig(String xmlFileName,String market) {
			
			StringBuilder key;
			log.info("Parsing Config XML ::" + xmlFileName);
			log.info(CLASS_NAME+"*****************************PARSING CONFIG XML**********************************");
			
			try {
				
				if(objMapConfigXml == null){
					objMapConfigXml = new HashMap<>();
					setFileLastModifiedTime(xmlFileName, getFileInstance(xmlFileName).lastModified());
				}
				
				jaxbContext = JAXBContext.newInstance(Config.class);
				Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
				
				if(getFileInstance(xmlFileName).exists()){
					
					Config config = (Config) jaxbUnmarshaller.unmarshal(getFileInstance(xmlFileName));
					List<Config.IVRType> ivrType=config.getIvrType();
					key = new StringBuilder(XMLConstants.SEPARATOR_EMPTY);
					log.info("Config XML Size :"+ivrType.size());
					
					for(com.java.main.parser.Config.IVRType entry : ivrType)
					{
						key.append(entry.getType());
						int intIvrTypeLength=(entry.getType().length());
						int intKeyIvrTypeLength=key.length();
						com.java.main.parser.Config.IVRType.Value value = entry.value;
						HashMap<String, String> hashMap=new HashMap<>();
						
						hashMap.put(XMLConstants.INTER_DIGIT_TIMEOUT,value.getInterDigitTimeOut());
						hashMap.put(XMLConstants.MAX_NO_INPUT_TRIES,value.getMaxNoInputTries());
						hashMap.put(XMLConstants.MAX_NO_MATCH_TRIES,value.getMaxNoMatchTries());
						hashMap.put(XMLConstants.RETRY_CUMLATIVE_FLAG,value.getRetryCumulativeFlag());
						hashMap.put(XMLConstants.DEFAULT_LANGUAGE,value.getDefaultLanguage());
						hashMap.put(XMLConstants.NEXT_NODE,value.getNextNode());
						hashMap.put(XMLConstants.ORIGIN_TIME_ZONE,value.getOriginTimeZone());
						hashMap.put(XMLConstants.WORKING_HOURS_CHECK,value.getWorkingHoursCheck());
						hashMap.put(XMLConstants.WORKDAYS,value.getWorkDays());
						hashMap.put(XMLConstants.WORKTIME,value.getWorkTime());
						hashMap.put(XMLConstants.TRANSFER_MESSAGE,value.getTransferMessage().getValue());
						hashMap.put(XMLConstants.TRANSFER_MESSAGE_FLAG,value.getTransferMessage().getFlag());
						hashMap.put(XMLConstants.CLOSED_MESSAGE,value.getClosedMessage());
						hashMap.put(XMLConstants.END_CALL_ANN,value.getEndCallAnn());
						hashMap.put(XMLConstants.TRANSFER_994,value.getTransfer994DNIS());
						hashMap.put(XMLConstants.TRANSFER_VDN,value.getTransferVDN());
						hashMap.put(XMLConstants.LANGUAGE,value.getLanguage());
						hashMap.put(XMLConstants.LANGUAGECODE,value.getLanguageCode());
						hashMap.put(XMLConstants.Transfer994Agent,value.getTransfer994Agent());
						hashMap.put(XMLConstants.Transfer980InterAgent,value.getTransfer980interAgent());
						hashMap.put(XMLConstants.NO_INPUT_PROMPT,value.getNoInputPrompt());
						hashMap.put(XMLConstants.NO_MATCH_PROMPT,value.getNoMatchPrompt());
						
						objMapConfigXml.put(key.toString(), hashMap);
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+key.toString()+" "+hashMap);
						log.info("intKeyIvrTypeLength :"+intKeyIvrTypeLength+" "+"intIvrTypeLength :"+intIvrTypeLength);
						//key = new StringBuilder(key.subSequence(0, intKeyIvrTypeLength-(intIvrTypeLength+1)));
					}
				}
				
			}
			catch (Exception ex) {
				ex.printStackTrace();
				log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading "+market+" "+xmlFileName+" XML. Exception=" + ex);
			}
		}
		
		
		public  Map<String, String> getXmlConfig(String key,String market){
			HashMap<String, String> result=new HashMap<>();
		try {
			loadXmlConfigDR(objXmlBean.getConfigXmlName(),market);
			if (objMapConfigXml.containsKey(key)) {
				result=objMapConfigXml.get(key);
			} else{
				result.put(XMLConstants.NA,XMLConstants.NA);
			}
		} 
		catch (Exception e){
			log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Exception in getting "+key.split(XMLConstants.SEPARATOR_UNDERSCORE)[0]+" XML values:" + e);
			result.put(XMLConstants.NA,XMLConstants.NA);
		}
		return result;
		}
		
		public synchronized void reloadXmlConfigIfChanged(String xmlFileName,String market){
			try {
				long currentModifiedTime = getFileInstance(xmlFileName).lastModified();
				long lastModifiedTime = getFileLastModifiedTime(xmlFileName);
				if (currentModifiedTime > lastModifiedTime && currentModifiedTime != 0) {
					setFileLastModifiedTime(xmlFileName, currentModifiedTime);
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for "+xmlFileName+" XML is "+currentModifiedTime+"...");
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for "+xmlFileName+" XML is "+lastModifiedTime+"...");
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Circle ID "+market+" "+xmlFileName+"  XML changed and values will be reloaded... ");
					parseXmlConfig(xmlFileName, market);
				}
			} catch (Exception e) {
				log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Circle ID "+" "+xmlFileName+". Exception=" + e);
				
			}
		}
		
		
		 synchronized void loadXmlConfigDR(String xmlFileName,String market){
				try {
						long lastModifiedTime = getFileLastModifiedTime(XMLConstants.SEPARATOR_UNDERSCORE+xmlFileName);
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for DR Circle "+" "+xmlFileName+" XML is "+lastModifiedTime+"...");
						if(lastModifiedTime == 0){
							long currentModifiedTime = getFileInstance(XMLConstants.SEPARATOR_UNDERSCORE+xmlFileName).lastModified();
							setFileLastModifiedTime(XMLConstants.SEPARATOR_UNDERSCORE+xmlFileName, currentModifiedTime);
							log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for DR Circle "+market+" "+xmlFileName+" XML is "+currentModifiedTime+"...");
							log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"DR Circle "+" "+xmlFileName+"  XML values will be loaded... ");
							parseXmlConfig(xmlFileName,market);
						}else{
							log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"DR Circle "+" "+xmlFileName+"  XML values are already loaded... ");
						}
						
				} catch (Exception e) {
					log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading DR Circle "+" "+xmlFileName+" XML. Exception=" + e);
				}
		 } 
		 
		 
		 //Parse API XML
		 public  void parseXmlAPI(String xmlFileName,String market) {
			 
			 StringBuilder key;
			 log.info("Parsing API XML ::" + xmlFileName);
			 log.info(CLASS_NAME+"*****************************PARSING CONFIG XML**********************************");
			 
			 try {
				 
				 if(objMapAPIXml == null){
					 objMapAPIXml = new HashMap<>();
						setFileLastModifiedTime(xmlFileName, getFileInstance(xmlFileName).lastModified());
					}
					
					jaxbContext = JAXBContext.newInstance(APIparser.class);
					Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
					
					if(getFileInstance(xmlFileName).exists()){
						
						APIparser api = (APIparser) jaxbUnmarshaller.unmarshal(getFileInstance(xmlFileName));
						List<APIparser.IVRType> list= api.getIvrType();  
						key = new StringBuilder(XMLConstants.SEPARATOR_EMPTY);
						
						for(com.java.main.parser.APIparser.IVRType ans:list)  {
							key.append(ans.getValue());
							
							for(com.java.main.parser.APIparser.IVRType.Entry entry : ans.getEntry())
							{
								key.append(XMLConstants.SEPARATOR_PIPE+entry.getKey());
								int intKeyEntryLength=key.length();
								int intEntryValueLength=entry.getKey().length()+1;
								com.java.main.parser.APIparser.IVRType.Entry.Value value = entry.getValue();
								HashMap<String, String> hashMap=new HashMap<>();
								
								hashMap.put(XMLConstants.END_POINT_URL,	value.getEndPointURL().trim());
								hashMap.put(XMLConstants.INPUT_HEADERS,	value.getInputHeaders().trim());
								hashMap.put(XMLConstants.INPUT,	value.getInput().trim());
								hashMap.put(XMLConstants.OUTPUT_HEADERS,value.getOutputHeaders().trim());
								hashMap.put(XMLConstants.OUTPUT,value.getOutput().trim());
								hashMap.put(XMLConstants.SUCCESS_MESSAGE,	value.getSuccessMessage().getValue().trim());
								hashMap.put(XMLConstants.SUCCESS_MESSAGE_NEXTNODE,	value.getSuccessMessage().getNextNode().trim());
								hashMap.put(XMLConstants.FAILURE_MESSAGE,	value.getFailureMessage().getValue().trim());
								hashMap.put(XMLConstants.FAILURE_MESSAGE_NEXTNODE,	value.getFailureMessage().getNextNode().trim());
								hashMap.put(XMLConstants.APIID,	value.getaPIID().trim());
								hashMap.put(XMLConstants.REQUEST_TIMEOUT,value.getRequestTimeOut().trim());
								hashMap.put(XMLConstants.REQUEST_TYPE,value.getRequestType().trim());
								hashMap.put(XMLConstants.MW_RESPONSE_CODENAME,	value.getmWResponseCodeName().trim());
								hashMap.put(XMLConstants.MW_SUCCESS_RESPONSECODE,value.getmWSuccessResponseCode().trim());
								hashMap.put(XMLConstants.API_RESPONSE_CODENAME,value.getaPIResponseCodeName().trim());
								hashMap.put(XMLConstants.API_SUCCESS_RESPONSECODE,	value.getaPISuccessResponseCode().trim());

								objMapAPIXml.put(key.toString(), hashMap);
								log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+key.toString()+" "+hashMap);
								key = new StringBuilder(key.subSequence(0, intKeyEntryLength-(intEntryValueLength)));
							}
						}
					}
			 }
			 catch (Exception ex) {
				ex.printStackTrace();
				log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading "+market+" "+xmlFileName+" XML. Exception=" + ex);
			 }
		 }
		 
		 
		 public synchronized void loadXmlAPIDR(String xmlFileName,String market){
				try {
						long lastModifiedTime = getFileLastModifiedTime(xmlFileName);
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for MARKET "+" "+xmlFileName+" XML is "+lastModifiedTime+"...");
						if(lastModifiedTime == 0){
							long currentModifiedTime = getFileInstance(xmlFileName).lastModified();
							setFileLastModifiedTime(xmlFileName, currentModifiedTime);
							log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for DR Circle "+market+" "+xmlFileName+" XML is "+currentModifiedTime+"...");
							log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"MARKET "+" "+xmlFileName+"  XML values will be loaded... ");
							parseXmlAPI(xmlFileName,market);
						}else{
							log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+" MARKET "+" "+xmlFileName+"  XML values are already loaded... ");
						}
						
				} catch (Exception e) {
					log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading MARKET "+" "+xmlFileName+" XML. Exception=" + e);
				}
		} 
		 
		 
		 public  Map<String, String> getXmlAPI(String key,String market) {
				HashMap<String, String> result=new HashMap<>();
				try {
					String[] strArrayKey=key.split(XMLConstants.SEPARATOR_PIPE);
					log.info("DYNAM : " + strArrayKey[1]);
					loadXmlAPIDR(objXmlBean.getIvrTypeXmlName(),market);	
					
					if (objMapAPIXml.containsKey(key)) {
							result=objMapAPIXml.get(key);
						} else{
							
							result.put(XMLConstants.NA,XMLConstants.NA);
						}
				} 
				catch (Exception e){
					log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Exception in getting circle id "+key.split(XMLConstants.SEPARATOR_UNDERSCORE)[0]+" "+key.split(XMLConstants.SEPARATOR_UNDERSCORE)[1]+" XML values:" + e);
					result.put(XMLConstants.NA,XMLConstants.NA);
				}
				return result;
			}
		 
			public synchronized void reloadXmlAPIIfChanged(String xmlFileName,String market){
				try {
					long currentModifiedTime = getFileInstance(xmlFileName).lastModified();
					long lastModifiedTime = getFileLastModifiedTime(xmlFileName);
					if (currentModifiedTime > lastModifiedTime && currentModifiedTime != 0) {
						setFileLastModifiedTime(xmlFileName, currentModifiedTime);
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for "+xmlFileName+" XML is "+currentModifiedTime+"...");
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for "+xmlFileName+" XML is "+lastModifiedTime+"...");
						log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Circle ID "+" "+xmlFileName+"  XML changed and values will be reloaded... ");
						parseXmlAPI(xmlFileName, market);
					}
				} catch (Exception e) {
					log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Circle ID "+" "+xmlFileName+". Exception=" + e);
					
				}
			}
		 
		 
		
	
}
