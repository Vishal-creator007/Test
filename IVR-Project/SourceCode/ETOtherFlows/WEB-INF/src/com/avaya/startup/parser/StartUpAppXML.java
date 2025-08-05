package com.avaya.startup.parser;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.apache.log4j.Logger;

public class StartUpAppXML {

	static final Logger log = Logger.getLogger(StartUpAppXML.class);
	String CLASS_NAME = "StartUpAppXML";
	private StartUpXMLBean objXmlBean;
	private Map<String, File> objMapXmlFile = null;
	private Map<String, Long> fileLastModifiedTime = null;
	private JAXBContext jaxbContext=null;
	private File xmlFileObj= null;
	
	//Global Properties
	private Map<String, String> objMapGlobalPropertyXml = null;
	
	//DNIS 
	private HashMap<String, String> objListIvrType = null;
	
	public StartUpAppXML(StartUpXMLBean objXmlBean){
		this.objXmlBean = objXmlBean;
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
	
	//Get Last Modified Time
	public  long getFileLastModifiedTime(String xmlFileName){
		if(fileLastModifiedTime == null || !fileLastModifiedTime.containsKey(xmlFileName)){
			return 0;  
		}else{
			return fileLastModifiedTime.get(xmlFileName);
			
		}		
	}

	
	//Parsing XML Global Property
	public  void parseXmlGlobalProperty(String xmlFileName){
		try {
			if(objMapGlobalPropertyXml == null){
				objMapGlobalPropertyXml = new HashMap<>();
				setFileLastModifiedTime(xmlFileName, getFileInstance(xmlFileName).lastModified());
			}
			jaxbContext = JAXBContext.newInstance(Global.class);
			Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
			Global global = (Global) jaxbUnmarshaller.unmarshal(getFileInstance(xmlFileName));
			
			objMapGlobalPropertyXml.put(XMLConstants.AUDIO_LOCATION,  global.getAudioLocation());
			objMapGlobalPropertyXml.put(XMLConstants.STANDARD_AUDIO_LOCATION,  global.getStandardAudioLocation());
			objMapGlobalPropertyXml.put(XMLConstants.FLAT_FILE,  global.getFlatFilePath());
			objMapGlobalPropertyXml.put(XMLConstants.ENABLE_APP_TRACES,  global.getEnableAppTraces());
			objMapGlobalPropertyXml.put(XMLConstants.CallHistoryURL,  global.getCallHistoryURL());
			objMapGlobalPropertyXml.put(XMLConstants.TransactionHistoryURL,  global.getTransactionHistoryURL());
			objMapGlobalPropertyXml.put(XMLConstants.ANI,  global.getAni());
			objMapGlobalPropertyXml.put(XMLConstants.RestrictedFlag,  global.getRestrictedflag());
			
			
			objMapGlobalPropertyXml.put("CallHistoryFlatFilePath", global.getCallHistoryFlatFilePath());
			objMapGlobalPropertyXml.put("TransactionHistoryFlatFilePath", global.getTransactionHistoryFlatFilePath());
			objMapGlobalPropertyXml.put("CallHistoryFlatFileHeader", global.getCallHistoryFlatFileHeader());
			objMapGlobalPropertyXml.put("TransactionHistoryFlatFileHeader", global.getTransactionHistoryFlatFileHeader());
			objMapGlobalPropertyXml.put("PrefixToRemove", global.getPrefixToRemove());
			objMapGlobalPropertyXml.put("INTANIspan", global.getIntANIspan());
			objMapGlobalPropertyXml.put("EndPointURL", global.getEndPointURL());
			objMapGlobalPropertyXml.put("GetCustomerInfoFlag", global.getGetCustomerInfoFlag());
			
			objMapGlobalPropertyXml.put("CustomerInfoCustomerLevel", global.getCustomerInfoCustomerLevel());
			objMapGlobalPropertyXml.put("CustomerInfoCustomerType", global.getCustomerInfoCustomerType());
			
		
			
			
			
			for(Map.Entry<String, String> set : objMapGlobalPropertyXml.entrySet()){
				log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+set.getKey()+" : "+set.getValue());
			}
			log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Parsed "+xmlFileName+" XML...");	
		}
		catch(Exception ex)
		{
			log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading "+xmlFileName+" XML. Exception=" + ex);
		}
	}
	
	//Get Global XML Property
	public  Map<String, String> getXmlGlobalProperty(){
		return objMapGlobalPropertyXml;
	}
	
	public synchronized void reloadXmlGlobalPropertyIfChanged(String xmlFileName){
		try {
			long currentModifiedTime = getFileInstance(xmlFileName).lastModified();
			long lastModifiedTime = getFileLastModifiedTime(xmlFileName);
			if (currentModifiedTime > lastModifiedTime && currentModifiedTime != 0) {
				setFileLastModifiedTime(xmlFileName, currentModifiedTime);
				log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for "+xmlFileName+" XML is "+currentModifiedTime+"...");
				log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for "+xmlFileName+" XML is "+lastModifiedTime+"...");
				log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+xmlFileName+"  XML changed and values will be reloaded... ");
				parseXmlGlobalProperty(xmlFileName);
			}
		} catch (Exception e) {
			log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in reloading "+xmlFileName+". Exception=" + e);
		}
	 }
	
	
	//Parse DNIS 
    public  void parseXMLDnis(String xmlFileName) {
		
		try {
			if(objListIvrType == null){
				objListIvrType = new HashMap<>();
				setFileLastModifiedTime(xmlFileName, getFileInstance(xmlFileName).lastModified());
			}else{
				objListIvrType.clear();
			}
			jaxbContext = JAXBContext.newInstance(Dnis.class);
			Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
			Dnis objIvrTypes = (Dnis) jaxbUnmarshaller.unmarshal(getFileInstance(xmlFileName));
			for(com.avaya.startup.parser.Dnis.MarketType objIvrType:objIvrTypes.getMarketType()){
				String dnis = objIvrType.getValue().trim();
				if(dnis.contains(XMLConstants.SEPARATOR_COMMA))
				{
				  String[] sep_dnis = dnis.split(XMLConstants.SEPARATOR_COMMA);
				  for(int i = 0; i < sep_dnis.length ; i++)
				  {
					  objListIvrType.put(sep_dnis[i].trim(),objIvrType.getMarket().trim());
				  }
				}
				else
				{
					objListIvrType.put(objIvrType.getValue().trim(),objIvrType.getMarket().trim());
				}
			}
			log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Parsed "+xmlFileName+" XML...");
		} catch (JAXBException e) {
			log.error(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in parsing "+xmlFileName + e);
		}
	}
    
    public  String getXMLDnis(String key) {
		String result;
		try {
			loadXMLDnis(objXmlBean.getIvrTypeXmlName());	
			if (objListIvrType.containsKey(key)) {
					result=objListIvrType.get(key);
				} else{
					
					result = XMLConstants.NA;
				}
		} 
		catch (Exception e){
			log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Exception in getting circle id "+key+" XML values:" + e);
			result = XMLConstants.NA;
		}
		return result;
	}
	
   public synchronized void loadXMLDnis(String xmlFileName){
		try {
			long currentModifiedTime = getFileInstance(xmlFileName).lastModified();
			long lastModifiedTime = getFileLastModifiedTime(xmlFileName);
			if (currentModifiedTime > lastModifiedTime && currentModifiedTime != 0) {
				setFileLastModifiedTime(xmlFileName, currentModifiedTime);
				log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Current modified time return for "+xmlFileName+" XML is "+currentModifiedTime+"...");
				log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Last modified time return for "+xmlFileName+" XML is "+lastModifiedTime+"...");
				log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+xmlFileName+"  XML changed and values will be reloaded... ");
					parseXMLDnis(xmlFileName);
				}else{
					log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+" MARKET "+" "+xmlFileName+"  XML values are already loaded... ");
				}
				
		} catch (Exception e) {
			log.info(CLASS_NAME+XMLConstants.SEPARATOR_PIPE_WITH_SPACE+"Error in loading MARKET "+" "+xmlFileName+" XML. Exception=" + e);
		}
	}
	
}
