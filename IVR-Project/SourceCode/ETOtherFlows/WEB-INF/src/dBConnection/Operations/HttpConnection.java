package dBConnection.Operations;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;

import com.avaya.sce.runtime.tracking.TraceInfo;
import com.avaya.sce.runtimecommon.ITraceInfo;
import com.avaya.sce.runtimecommon.SCESession;

public class HttpConnection {
	public void ConnectionCreation(SCESession mySession,JSONObject Value,String URL)
	{
		try
		{
			String className = this.getClass().getName();
		
			URL url = new URL(URL);
		    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
		    
		    conn.setDoOutput(true);
		    conn.setRequestMethod("POST");
		    conn.setRequestProperty("Content-Type", "application/json");
		    conn.setRequestProperty("User-Agent", "Mozilla/5.0");
		    conn.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
		    conn.setConnectTimeout(2*5000);
		    conn.setReadTimeout(2*5000);
		    conn.setUseCaches(false);
		    conn.setDoInput(true);
		    conn.setDoOutput(true);
	    
		    OutputStream os = conn.getOutputStream();
		    
		    os.write(Value.toString().getBytes()); 
		    os.flush();
			conn.getResponseCode();
			conn.getResponseMessage();
		
			BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream()))); // Getting the response from the webservice
			String output;
			
			System.out.println("Output from Server .... \n");
			
		while ((output = br.readLine()) != null) {
			System.out.println(output);
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, " Response ::::::  " +output, mySession);
		}
		
		br.close();
	    conn.disconnect();
	    
	    //Logs
			//Logs
		    if(URL.endsWith("IVRTransactionHistory")) {
		    	TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> TransactionHistory >> Request  :: "+Value,mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> TransactionHistory >> ResponseCode  :: "+conn.getResponseCode(),mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> TransactionHistory >> ResponseMessage  :: "+conn.getResponseMessage(),mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> TransactionHistory >> RequestMethod  :: "+conn.getRequestMethod(),mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> TransactionHistory >> ResponseData  :: "+output,mySession);
		    }else {
		    	TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> CallHistoryDetails >> Request  :: "+Value,mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> CallHistoryDetails >> ResponseCode  :: "+conn.getResponseCode(),mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> CallHistoryDetails >> ResponseMessage  :: "+conn.getResponseMessage(),mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> CallHistoryDetails >> RequestMethod  :: "+conn.getRequestMethod(),mySession);
				 TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass().getName() + " >> CallHistoryDetails >> ResponseData  :: "+output,mySession);
		    }
	  }
		catch (Exception e) {
			e.printStackTrace();
		}
			
	}

}
