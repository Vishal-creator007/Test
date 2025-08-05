package com.avaya.java.api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;

import com.avaya.sce.runtime.tracking.TraceInfo;
import com.avaya.sce.runtimecommon.ITraceInfo;
import com.avaya.sce.runtimecommon.SCESession;

public class APIMiddlewareConnection {
	
	public String ConnectionCreation(SCESession mySession,JSONObject Value,String URL,String requestType,String requestTimeout)
	{
		BufferedReader br = null;
		OutputStream os = null;
		HttpURLConnection conn = null;
		int timeout = 5000;
		try
		{
			
		if(requestTimeout != null)
		{
			timeout = Integer.parseInt(requestTimeout);
		}
			
		URL url = new URL(URL);
	    conn = (HttpURLConnection) url.openConnection();
	    conn.setDoOutput(true);
	    conn.setRequestMethod(requestType);
	    conn.setRequestProperty("Content-Type", "application/json");
	    conn.setRequestProperty("User-Agent", "Mozilla/5.0");
	    conn.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
	    conn.setConnectTimeout(timeout);
	    conn.setReadTimeout(10000);
	    conn.setUseCaches(false);
	    conn.setDoInput(true);
	    conn.setDoOutput(true);
	    os = conn.getOutputStream();
	    os.write(Value.toString().getBytes()); 
	    os.flush();
		conn.getResponseCode();
		conn.getResponseMessage();
		br = new BufferedReader(new InputStreamReader((conn.getInputStream()))); // Getting the response from the webservice
		
		String output;		 

		while ((output = br.readLine()) != null) {
		
		 return output;
		 }
		 
		
		}
		catch (Exception e) {
			
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_ERROR,  " Exception  " + e.getMessage(),mySession);
		}
		finally 
		{
			try {
			os.close();
			br.close();
		    conn.disconnect();
			}catch (Exception e) {
				// TODO: handle exception
				TraceInfo.trace(ITraceInfo.TRACE_LEVEL_ERROR,  " Exception  " + e.getMessage(),mySession);

			}
		}
		return null;
		
	}

}
