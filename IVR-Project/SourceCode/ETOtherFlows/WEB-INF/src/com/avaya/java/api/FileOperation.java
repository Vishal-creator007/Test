package com.avaya.java.api;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.LinkedHashMap;
import java.util.Map;

import com.avaya.sce.runtime.tracking.TraceInfo;
import com.avaya.sce.runtimecommon.ITraceInfo;
import com.avaya.sce.runtimecommon.SCESession;

public class FileOperation {
	
	 File oFile = null;
	 
	public boolean isFileExists(String filepath) throws Exception
	{
		
			oFile = new File(filepath);

			if(oFile.exists() == true)	
				 return true;
			
		return false;

	}

	
	public synchronized void writeFlatFile(String filepath,LinkedHashMap<String,Object> dataObj,String fileHeader, SCESession mySession) {
		try
		{
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass() + ">> file header : " + fileHeader, mySession);

			FileWriter fstream = null;
			BufferedWriter out = null;
			
			String data = this.flatFileDataFormat(dataObj);
	        
			if(isFileExists(filepath) == true)
			{
				fstream = new FileWriter(filepath, true);
		        out = new BufferedWriter(fstream);
				System.out.println("file exists");
		        out.write(data);
		        out.newLine();

			}
			else
			{
				System.out.println("file not exists");
				 fstream = new FileWriter(filepath, true);
				 out = new BufferedWriter(fstream);
				 out.write(fileHeader);
				 out.newLine();
				 out.write(data);
				 out.newLine();

			}
			
	        out.flush();
	        out.close();
			fstream.close();
			
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass() + ">> Successfull Flat file in the  : " + filepath, mySession);

		}
		catch (Exception e) {
			
			TraceInfo.trace(ITraceInfo.TRACE_LEVEL_INFO, this.getClass() + ">> Exception  : " + e, mySession);

		}
	}
	
	
	public String flatFileDataFormat(LinkedHashMap<String,Object> dataObj)
	{
	    StringBuilder result = new StringBuilder();
		
		for (Map.Entry<String, Object> obj : dataObj.entrySet()) 
		{
			result.append(obj.getValue().toString());
	        result.append(",");		
	    }
		
	    return result.length() > 0 ? result.substring(0, result.length() - 1): "";

		
	}
	
	
	
	
	


}
