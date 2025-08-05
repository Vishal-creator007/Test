package com.avaya.java.api;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.SecureRandom;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;

import org.json.JSONObject;

import com.avaya.sce.runtime.tracking.TraceInfo;
import com.avaya.sce.runtimecommon.ITraceInfo;
import com.avaya.sce.runtimecommon.SCESession;

import flow.IProjectVariables;

public class SMSWebService {
	
	
public String smsPostRequest(String url, String urlrequest, SCESession mySession) {

		
		String responseSTR = "";
		SSLSocketFactory socketFactory = null;
		KeyStore keyStoreKeys = null;
		URL obj = null;
		HttpsURLConnection postConnection = null;
		OutputStream os = null;
		BufferedReader in = null;
	    String certificatePath =mySession.getVariableField(IProjectVariables.SMSPROP,IProjectVariables.SMSPROP_FIELD_CERTIFICATEPATH).getStringValue();
		String certificateKey = mySession.getVariableField(IProjectVariables.SMSPROP,IProjectVariables.SMSPROP_FIELD_CERTIFICATE_KEY).getStringValue();
	
		
		try {
			
			
			
			
			
			
			
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO,this.getClass() + " >> URL requested :: " + url, mySession);
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> URL reqObj :: " + urlrequest, mySession);
			
			
			// ****Set Sytem properties******

			System.setProperty("javax.net.ssl.trustStore", certificatePath);
			System.setProperty("javax.net.ssl.trustStorePassword", certificateKey);
			System.setProperty("javax.net.ssl.trustStoreType", "jks");
			System.setProperty("javax.net.ssl.keyStore", certificatePath);
			System.setProperty("javax.net.ssl.keyStorePassword", certificateKey);
			System.setProperty("javax.net.ssl.keyStoreType", "jks");
			
			keyStoreKeys = KeyStore.getInstance("JKS");
			keyStoreKeys.load(new FileInputStream(certificatePath), certificateKey.toCharArray());
			KeyManagerFactory keyMgrFactory = KeyManagerFactory.getInstance("SunX509");
			
			keyMgrFactory.init(keyStoreKeys, certificateKey.toCharArray());
			KeyStore trustStore = KeyStore.getInstance("JKS");
			trustStore.load(new FileInputStream(certificatePath), certificateKey.toCharArray());
			TrustManagerFactory trustManagerFactory = TrustManagerFactory
					.getInstance(TrustManagerFactory.getDefaultAlgorithm());
			trustManagerFactory.init(trustStore);
			SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
			sslContext.init(keyMgrFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), new SecureRandom());
			socketFactory = sslContext.getSocketFactory();
			
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> Key Added :: "+certificateKey , mySession);
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> Path :: "+certificatePath , mySession);
			
			HostnameVerifier hv = new HostnameVerifier() {

				@Override
				public boolean verify(String arg0, SSLSession arg1) {
					String hostName = "ghuatgodigisrv1.gh.sbicdirectory.com";
					if (arg0.equals(hostName))
						return true;
					return false;
				}
			};
			
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> HostnameVerifier Success :: " , mySession);
			
			obj = new URL(url);

			HttpsURLConnection.setDefaultHostnameVerifier(hv);

			postConnection = (HttpsURLConnection) obj.openConnection();
			((HttpsURLConnection) postConnection).setSSLSocketFactory(socketFactory);
			
			byte[] postData = urlrequest.getBytes( StandardCharsets.UTF_8 );
			int postDataLength = postData.length;
			postConnection.setDoInput(true);
			postConnection.setDoOutput(true);
			postConnection.setUseCaches(false);
			postConnection.setRequestMethod("POST");
			postConnection.setRequestProperty("Content-Length", "500000");
			postConnection.setRequestProperty("Connection", "Keep-Alive");
		    postConnection.setRequestProperty("Connection","15000");
	     	postConnection.setReadTimeout(15000);
			postConnection.setConnectTimeout(15000);
			postConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded"); 
			postConnection.setRequestProperty("charset", "utf-8");
			postConnection.setRequestProperty("Content-Length", Integer.toString(postDataLength ));

			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> HttpsURLConnection Properties    : "+ postConnection.getRequestProperties() , mySession);
			
			
			os = postConnection.getOutputStream();
			os.write(postData);
			os.flush();
			os.close();
						
			int responseCode = postConnection.getResponseCode();
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO,this.getClass().getName() + " >>  URL Connection Response Code    :: " + responseCode, mySession);
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO,this.getClass().getName() + " >>  URL Connection Response         :: " + postConnection.getResponseMessage(), mySession);
			
			in = new BufferedReader(new InputStreamReader(postConnection.getInputStream()));
			String inputLine;
			StringBuffer response = new StringBuffer();

			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			in.close();

			// print result
//			responseSTR = response.toString();
			responseSTR = Integer.toString(responseCode);

			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO,this.getClass().getName() + " >>  HttpsURLConnection Response    :: " + responseCode, mySession);
			postConnection.disconnect();
			socketFactory = null;
		
		} catch (Exception e) {
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO,this.getClass().getName() + " >> Exception >> URL Connection :: " + e, mySession);
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO,this.getClass().getName() + " >> responseCode >> URL EXCEPTION :: ", mySession );

			JSONObject JSONrequest = new JSONObject();

			try {
				JSONrequest.put("StatusCode", "000");
				JSONrequest.put("StatusDescription", "Failure");
				responseSTR = JSONrequest.toString();

			} catch (Exception ex) {
				
				TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO,this.getClass().getName() + " >> Exception :: "+ e, mySession );


			}


		}
		return responseSTR;

	}

}
