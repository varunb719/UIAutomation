package com.interra.baton.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;



public class LogParser  {		
	HashMap<String,String> STATUS = new HashMap<String,String>();
	HashMap<String, HashMap<String,String>> INFO = new HashMap<String, HashMap<String,String>>();
	HashMap<String,String> INFOinternal = new HashMap<String,String>();
	HashMap<String,String> TRACE = new HashMap<String,String>();
		public LogParser(String LogFilePath){
		String FilePath = LogFilePath;
        ParseLogFile(FilePath);
	}
	public static void main(String []args){
		LogParser f = new LogParser("D:/Work_Area/AutomatedBatonSuite/src/com/interra/baton_automation/log_area/LOG_06.5.14_04.05.40/REGR_LOG_settings.txt");
		f.ParseLogFile("D:/Work_Area/AutomatedBatonSuite/src/com/interra/baton_automation/log_area/LOG_06.5.14_04.05.40/REGR_LOG_settings.txt");
	}
	private void ParseLogFile(String FilePath) {
		// TODO Auto-generated method stub
		File f = new File(FilePath);		 
	    if(f.exists()){
	    	try {
	            BufferedReader br = new BufferedReader(new FileReader(FilePath));
	            String log = "";
	            String readLine;
	            String line = null;
	            int TraceFlag = 0;
	            String TestCaseID = null;
	            while((readLine = br.readLine()) != null){
	            	System.out.println(readLine);
	            	Pattern pattern = Pattern.compile("EXECUTION STATUS OF TESTCASE ID \\[(.*)\\] : \\[(.*)\\]");		            	
		    	    Matcher matcher = pattern.matcher(readLine);
		    	    if(matcher.matches()){		    		    	    			    	    	
		    	    	TestCaseID = matcher.group(1).toString();
		    	    	String status = matcher.group(2).toString();
		    	    	STATUS.put(TestCaseID, status);
		    	    	line = "";
		    	    	TraceFlag = 0;
		    	    	continue;
		    	    }
		    	    if(TraceFlag == 0){
		    	    	// get Info for test case # 		    	    	
		    	    	Pattern pattern1 = Pattern.compile("[\\s]*(\\S*)[\\s]*:[\\s]*(.*)$");
		    	    	Matcher matcher1 = pattern1.matcher(readLine);
		                if (matcher1.matches()){                    		                	
		                	INFOinternal.put(matcher1.group(1),matcher1.group(2)+"\n");		                	
		                }
		                INFO.put(TestCaseID, INFOinternal);
		    	    }
		    	    else{
		    	    	line += readLine + "\n";
		    	    	TRACE.put(TestCaseID, line);		    	    	
		    	    }		    	    
	    	    	Pattern pattern2 = Pattern.compile("[\\s]*STACK TRACE");
	    	    	Matcher matcher2 = pattern2.matcher(readLine);
		    	    if(matcher2.matches()){
		    	    	TraceFlag = 1;
		    	    	}		    	    		    	   		            
	            	}
	            System.out.println(TRACE);
	            System.out.println(STATUS);
	            System.out.println(INFO);
	            br.close();
	            }
	    	catch (IOException e) {}
	    	}
	    }
	}

