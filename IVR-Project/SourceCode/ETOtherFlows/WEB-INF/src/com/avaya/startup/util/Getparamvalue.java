package com.avaya.startup.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;

import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.stream.Collectors;

import com.avaya.sce.runtime.tracking.TraceInfo;
import com.avaya.sce.runtimecommon.ITraceInfo;
import com.avaya.sce.runtimecommon.SCESession;

import flow.IProjectVariables;

public class Getparamvalue {

	


	public void readExternalProperty(String strpropfile, SCESession mySession ) {

		try {

			Properties props = new Properties();
			FileInputStream file;

			
	
			
//			file = new FileInputStream("D:/CBE/ApplicationProperties/Ivr/CBE/8879/GLobalProp.properties");
			
			
			file = new FileInputStream(strpropfile);
			InputStreamReader isr = new InputStreamReader(file, "UTF-8");
			props.load(file);
			file.close();
	      
	    String	URl=props.getProperty("SMSUrl");
	    	mySession.getVariableField(IProjectVariables.SMSPROP, IProjectVariables.SMSPROP_FIELD_SMSURL).setValue(URl);
	    	
	   String     from= props.getProperty("from");
	        mySession.getVariableField(IProjectVariables.SMSPROP, IProjectVariables.SMSPROP_FIELD_FROM).setValue(from);
	        
	
	   String     certificatePath=props.getProperty("CertificatePath");
	        mySession.getVariableField(IProjectVariables.SMSPROP, IProjectVariables.SMSPROP_FIELD_CERTIFICATEPATH).setValue(certificatePath);
	    
		  String	certificateKey=props.getProperty("CertificateKey");
			mySession.getVariableField(IProjectVariables.SMSPROP, IProjectVariables.SMSPROP_FIELD_CERTIFICATE_KEY).setValue(certificateKey);
		 

		}

		catch (Exception e) {

			e.printStackTrace();
			System.out.println("Exception to read external property :" + e);
		}

	}
	
	
	
	  
	  
	  public Map<String, Map<String, String>> parsePropertiesFile(String filePath,String Statuskey) {
	        Map<String, Map<String, String>> languageMap = new HashMap<>();
	        Properties properties = new Properties();
	        try (InputStream input = new FileInputStream(filePath)) {
	            // Load properties from the input stream
	        	
	        	
	        //    properties.load(input);
	            
	            properties.load(new InputStreamReader(input, "UTF-8"));
	            
	            for (String key : properties.stringPropertyNames()) {
	                if (key.startsWith(Statuskey)) {
	                    String language = key.substring(Statuskey.length());
	                    String value = properties.getProperty(key);
	                    languageMap.computeIfAbsent(language, k -> new HashMap<>()).put(key, value);
	                }
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return languageMap;
	    }



	    public String getValueForLanguage(Map<String, Map<String, String>> languageMap, String language, String key) {
	        Map<String, String> languageValues = languageMap.get(language.toLowerCase());
	        String compositeKey = key + language.toLowerCase();
	        return languageValues != null ? languageValues.get(compositeKey) : null;
	    }
	    
	    
	    public  String getMappedValue(String mappingStr, String inputKey) {
	        Map<String, String> levelMap = Arrays.stream(mappingStr.split(","))
	                .map(s -> s.split("="))
	                .collect(Collectors.toMap(arr -> arr[0], arr -> arr[1]));

	        return Optional.ofNullable(inputKey)
	                .map(k -> levelMap.getOrDefault(k.trim(), levelMap.get("empty")))
	                .orElse(levelMap.get("empty"));
	    }
	    
	    
	  
}
