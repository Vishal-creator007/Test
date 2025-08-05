package com.avaya.java.api;


import java.text.SimpleDateFormat;
import java.util.Date;

import com.avaya.sce.runtime.tracking.TraceInfo;
import com.avaya.sce.runtimecommon.ITraceInfo;
import com.avaya.startup.parser.XMLConstants;

import flow.IProjectVariables;

public class Test {
	
	
	
	
public static void main(String[] args) {
//	String vdn = "			1-1000:2-1001:3-1002:4-1003:5-1004:6-1005:7-1006:8-1007,\r\n" + 
//			"			1-2000:2-2001:3-2002:4-2003:5-2004:6-2005:7-2006:8-2007,\r\n" + 
//			"			1-3000:2-3001:3-3002:4-3003:5-3004:6-3005:7-3006:8-3007,\r\n" + 
//			"			1-4000:2-4001:3-4002:4-4003:5-4004:6-4005:7-4006:8-4007,\r\n" + 
//			"			1-5000:2-5001:3-5002:4-5003:5-5004:6-5005:7-5006:8-5007";
//	
//	String language = "amharic,english,oromiffa,tigrigna,somali";	
//
//
//	
//	String vdnlist[] = vdn.split(XMLConstants.SEPARATOR_COMMA);
//	String languagelist[] = language.split(XMLConstants.SEPARATOR_COMMA);
//	String serviceselected = "somali";
//	String customercode = "5";
//	
//	String vdncustomerlevelbasedlist [] = null;
//
//
//	
//	
//
//	String transfervdn = "NA";
//	
//	for(int i=0; i<languagelist.length;i++ ) {
//		if(languagelist[i].equalsIgnoreCase(serviceselected)) {
//			String selectedvdn = vdnlist[i];
//			vdncustomerlevelbasedlist = selectedvdn.split(":");
//			for(int j=0; j<vdncustomerlevelbasedlist.length;j++ ) {
//				if(vdncustomerlevelbasedlist[j].startsWith(customercode)) {
//					String Vdn[] = vdncustomerlevelbasedlist[j].split("-");
//					transfervdn = Vdn[1];
//					break;
//				}else {
//					String Vdn[] = vdncustomerlevelbasedlist[0].split("-");
//					transfervdn = Vdn[1];
//
//					}
//				}
//			}
//		}
//	
//	System.out.println("Transfer VDN    ---->>>>>>>" + transfervdn );
	
	
	
	SimpleDateFormat transactiondatetime_formate = new SimpleDateFormat("yyyyMMddHHmmssSSS");
	
	System.out.println("Timestamp"+transactiondatetime_formate.format(new Date()));
		
}
}
