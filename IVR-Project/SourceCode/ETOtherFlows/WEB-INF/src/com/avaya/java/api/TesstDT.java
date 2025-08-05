package com.avaya.java.api;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.json.JSONException;
import org.json.JSONObject;

import com.avaya.sce.runtime.tracking.TraceInfo;
import com.avaya.sce.runtimecommon.ITraceInfo;

import flow.IProjectVariables;

public class TesstDT {
public static void main(String[] args) {
	Date cal = new Date();
     SimpleDateFormat sdf = new SimpleDateFormat("HH");
     String Currenttime = sdf.format(cal.getTime());
     if(Integer.parseInt(Currenttime) >= 8 && Integer.parseInt(Currenttime) <= 20) {
System.out.println("HOPIN"+Currenttime);

     }else {
    	 System.out.println("HOPOUT"+Currenttime);

     };
}
}
