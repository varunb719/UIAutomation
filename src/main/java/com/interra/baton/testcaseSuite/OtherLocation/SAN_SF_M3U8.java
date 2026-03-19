package com.interra.baton.testcaseSuite.OtherLocation;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.Bucket;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3ObjectSummary;

import com.amazonaws.AmazonServiceException;

public class SAN_SF_M3U8 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify the Smart folder functionality for reference files, if the action specified for Pre QC is QC and that for Post QC is Copy Report and Delete>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SHARED_SF_M3U8");
		attributeMap
				.put("SVN_REVISION",
						"71477");
	}

	public SAN_SF_M3U8(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SHARED_SF_M3U8 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path = "X:\\Smart_M3U8";
		String copyLocation = "X:\\Copy_M3U8";
		String copyReportLocation = "X:\\CopyReport_M3U8";
		String sharedpath = SuiteUtility.accessSuiteUtility().getSharedLocationPathof181machine() +"/ContentLocationSuite/M3U8";
		
		String TestDirpath = SuiteUtility.accessSuiteUtility().getXSANaddress();
		File TestDir = new File(copyLocation);
		// if the directory does not exist, create it
		try {
			if (!TestDir.exists()) {
				TestDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  X:\\Copy_J2C Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder not created.", 1);
		}
		
		File ReportDir = new File(copyReportLocation);
		try {
			if (!ReportDir.exists()) {
				ReportDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  X:\\CopyReport_J2C Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder not created.", 1);
		}
		
		File SFDir = new File(path);
		try {
			if (!SFDir.exists()) {
				SFDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  X:\\Smart_J2C Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder not created.", 1);
		}
		/**
		 * Register the above created directory as Content Location
		 */
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", TestDirpath);
		if (ContentLoc.accessContentLoc().isContentLocationExists(TestDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		SuiteUtility.accessSuiteUtility().directorycontentcopy(sharedpath, path);
		
		 List<String> originlist= new ArrayList<String>();
		  List<String>originalDirectory=new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		  System.out.println("The lenghth of the original list is   "+originlist.size());
		  File dir = new File(path);
		    File[] firstLevelFiles = dir.listFiles();
		    for(File afile:firstLevelFiles){
		    	if(afile.isDirectory()){
		    		originalDirectory.add(afile.getName());
		    	}
		    }
		System.out.println("The Value under the original list is   "+originalDirectory);
		
		
		/**
		 * In this Smart Folder Test case used is Global Test Plan
		 */
		
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute(
					"Baton.Planner.SmartFolders.register", SharedStream);
			
		}
		catch(Exception e){
            return;			
		}
		
		//Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid=SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id id "+smartfolderid.get("id"));
		
		
		
		
		ArrayList<String> list= new ArrayList<String>();
		list.add("M3U8");		
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "content_type");
		array.put("right",list);
		
		JSONArray ja = new JSONArray();
		ja.add(array);
				
		JSONObject param1 = new JSONObject();
		param1.put("coresPerTask","4");
		param1.put("priority","high");
		param1.put("testplan", "ALLFORMATTESTPLAN_NEW");
		
		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");
		
		
		JSONArray actionarray = new JSONArray();
		actionarray.add(action);
		
		JSONObject main = new JSONObject();
		
		main.put("name", "PreQC_M3U8");
		main.put("match", "all");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());
		
		Vector<String> filteradd= new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try{
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter",filteradd );
					
		}catch(Exception e){
			System.out.println(e.getMessage());
				e.printStackTrace();
				}
		
		list= new ArrayList<String>();
		list.add("M3U8");	
		obj = new JSONObject();
		array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "content_type");
		array.put("right",list);
		
		ja = new JSONArray();
		ja.add(array);
		param1 = new JSONObject();
		param1.put("convention","%FileName%.%FileExt%");
		param1.put("destination",copyLocation);
		 action = new JSONObject();
		action.put("params", param1);
		action.put("type", "copy");
		//To add copy report action
		JSONObject copyReportparam1= new JSONObject();
		JSONObject copyReportparam2= new JSONObject();
		JSONObject copyReportparam3= new JSONObject();
		JSONObject copyReportparam4= new JSONObject();
		copyReportparam1.put("destination",copyReportLocation);
		copyReportparam1.put("outputformat","pdf");
		copyReportparam1.put("reportTemplate",Configuration.accessConfiguration().getReportTemplateID());
		
		copyReportparam2.put("destination",copyReportLocation);
		copyReportparam2.put("outputformat","xml");
		copyReportparam2.put("reportTemplate",Configuration.accessConfiguration().getReportTemplateID());
		
		copyReportparam3.put("destination",copyReportLocation);
		copyReportparam3.put("outputformat","xls");
		copyReportparam3.put("reportTemplate",Configuration.accessConfiguration().getReportTemplateID());
		
		copyReportparam4.put("destination",copyReportLocation);
		copyReportparam4.put("outputformat","bvr");
		copyReportparam4.put("reportTemplate",Configuration.accessConfiguration().getReportTemplateID());
		
		
	JSONObject	action1 = new JSONObject();
	JSONObject	action2 = new JSONObject();
	JSONObject	action3 = new JSONObject();
	JSONObject	action4 = new JSONObject();
	action1.put("params", copyReportparam1);
	action1.put("type", "copy report");
		
	action2.put("params", copyReportparam2);
	action2.put("type", "copy report");
	action3.put("params", copyReportparam3);
	action3.put("type", "copy report");
	action4.put("params", copyReportparam4);
	action4.put("type", "copy report");
		
	 actionarray = new JSONArray();
		actionarray.add(action);
		actionarray.add(action1);
		actionarray.add(action2);
		actionarray.add(action3);
		actionarray.add(action4);
		 main = new JSONObject();
		main.put("name", "PostQC_M3U8");
		main.put("match", "any");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());
		
		
	 filteradd= new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		
		try{
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter",filteradd );
					
		}catch(Exception e){
			System.out.println(e.getMessage());
				e.printStackTrace();
				}
		
		/*
		 * Now resume watching
		 */
		
		Vector<Object> v= new Vector<Object>();
		v.add(smartfolderid.get("id"));
		v.add(true);
		try{
			AdminBaton.execute("Planner.SmartFolders.resumeWatchingByID",v );
					
		}catch(Exception e){
			System.out.println(e.getMessage());
				e.printStackTrace();
				}	   
	
		
		/**
		 * Now wait for 10 sec
		 */
		Browser.getBrowserInstance().delay(100);
		
		ArrayList<String> dest = new ArrayList<String>();
        Object taskIdList = null;
		
		int limitWaitTime = 0;
		while(limitWaitTime < 100){
		
        try{
        	taskIdList = AdminBaton.execute("Tasks.allTasks", new Vector());
            dest.add(taskIdList.toString());
//            dest = new String[taskIdList.toString().length()];
//            System.arraycopy(objectArray,0,dest,0,objectArray.length);
//            System.out.println(Arrays.toString(dest));
            if(!dest.get(0).equals("[]")){
            	break;
            }
            else{
    			Browser.getBrowserInstance().delay(10);
    			limitWaitTime+=1;
    			dest.clear();
    		}
            
            }catch(Exception e){
                System.out.println("Exception : ");
                }

        
		}
		
		if(dest.size()>2){
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Multiple file scheduled Not onlt Main File Scheduled....."
	  						 + " .. ", 1, "EQ", 0, 1);
			return;
		}
		
		/**
		 * Now check that Task is finished or not
		 * 
		 */
		String taskid=dest.get(0).replace("[", "").replace("]","");
		System.out.println("The Task Id value is   "+taskid);
		String finishTask=SuiteUtility.accessSuiteUtility().waitforFinishTask(taskid);
		if(finishTask.equals("The Verification of the Scheduled task is Completed")){
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file....."
	  						 + " .. ", 1, "EQ", 1, 1);
		}else{
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file....."
	  						 + " .. ", 1, "EQ", 0, 1);
		}
		
		Object TaskReport = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement(taskid);
		TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
		String report = TaskReport.toString();
		System.out.println(report);
		if(report.contains("hierarchy value=\"(SYS)(SYS Level=-1- Name=-MPEG2 Transport-  FolderName=-bbb_01_HLS_50sec_index0.m3u8_d- ID=-0- parent=-0-/)(SYS Level=-2- Name=-Program- ID=-1- IDName=-PID-/)(SYS Level=-3- Name=-H264 Video- ID=-2064- parent=-0- FolderName=-bbb_01_HLS_50sec_index0.m3u8_d- /)(SYS Level=-3- Name=-AAC Audio- ID=-2068- parent=-0- FolderName=-bbb_01_HLS_50sec_index0.m3u8_d- /)(SYS Level=-1- Name=-MPEG2 Transport-  FolderName=-bbb_01_HLS_50sec_index1.m3u8_d- ID=-0- parent=-0-/)(SYS Level=-2- Name=-Program- ID=-1- IDName=-PID-/)(SYS Level=-3- Name=-H264 Video- ID=-2064- parent=-0- FolderName=-bbb_01_HLS_50sec_index1.m3u8_d- /)(SYS Level=-3- Name=-AAC Audio- ID=-2068- parent=-0- FolderName=-bbb_01_HLS_50sec_index1.m3u8_d- /)(SYS Level=-1- Name=-MPEG2 Transport-  FolderName=-bbb_01_HLS_50sec_index2.m3u8_d- ID=-0- parent=-0-/)(SYS Level=-2- Name=-Program- ID=-1- IDName=-PID-/)(SYS Level=-3- Name=-H264 Video- ID=-2064- parent=-0- FolderName=-bbb_01_HLS_50sec_index2.m3u8_d- /)(SYS Level=-3- Name=-AAC Audio- ID=-2068- parent=-0- FolderName=-bbb_01_HLS_50sec_index2.m3u8_d- /)(SYS Level=-1- Name=-MPEG2 Transport-  FolderName=-bbb_01_HLS_50sec_index3.m3u8_d- ID=-0- parent=-0-/)(SYS Level=-2- Name=-Program- ID=-1- IDName=-PID-/)(SYS Level=-3- Name=-H264 Video- ID=-2064- parent=-0- FolderName=-bbb_01_HLS_50sec_index3.m3u8_d- /)(SYS Level=-3- Name=-AAC Audio- ID=-2068- parent=-0- FolderName=-bbb_01_HLS_50sec_index3.m3u8_d- /)(/SYS)\""))
		{
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
	  						 + " .. ", 1, "EQ", 1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
	  						 + " .. ", 1, "EQ", 0, 1);
		}
		/**
		 * Now wait for 10 sec
		 */
		
		Browser.getBrowserInstance().delay(60);
		
		int count = 0;
		int flag =0;
		while(count<40){
			List<String> originlist2= new ArrayList<String>();
			List<String> originlist3= new ArrayList<String>();
			List<String> originalDirectory1= new ArrayList<String>();
			originlist3 = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReportLocation), "(.*)", "pattern");
			originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation),"(.*)", "pattern");
			System.out.println("The Original; list is   "+originlist2+"   and the size is   "+originlist2.size());
			
			if( originlist2.size()==originlist.size()){
				File dir1 = new File(copyLocation);
			    File[] firstLevelFiles1 = dir1.listFiles();
			    for(File afile:firstLevelFiles1){
			    	if(afile.isDirectory()){
			    		originalDirectory1.add(afile.getName());
			    	}
			    }
			    System.out.println("The value under the directory is     "+originalDirectory1  +"    size is  "+originalDirectory1.size());
			    if(originalDirectory.size()==(originalDirectory1.size())&&originlist3.size()==4){
			    
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Checking Smart Folder PostQC Operation After Finishing The Task...."
		      		+ " .. ", 1, "EQ", 1, 1);
		    		flag++;
		    		break;
		    		
		    	}
			}
			
			else{
	   		count+=1;
	   		Browser.getBrowserInstance().delay(10);
	   	}
		    }
		this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Checking Smart Folder PostQC Operation After Finishing The Task...."
							 + " .. ", 1, "EQ", flag, 1);
	      
		   //Now check for the size of report
				
				
		File file = new File(copyReportLocation + "/bbb_01_HLS_50sec_Index.pdf");
		double size = file.length();
		System.out.println("The Size of the file is  pdf  " + size);
		if (size > 20000.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}

		file = new File(copyReportLocation + "/bbb_01_HLS_50sec_Index.bvr");
		size = 0;
		size = file.length();
		System.out.println("The Size of the file is bvr   " + size);
		if (size > 10000.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}

		file = new File(copyReportLocation + "/bbb_01_HLS_50sec_Index.xls");
		size = 0;
		size = file.length();
		System.out.println("The Size of the file is xls   " + size);
		if (size > 15000.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}

		
		file = new File(copyReportLocation + "/bbb_01_HLS_50sec_Index.xml");
		size = 0;
		size = file.length();
		System.out.println("The Size of the file is xml   " + size);
		if (size > 10000.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}
		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SHARED_SF_M3U8 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String copyLocation = "X:\\Copy_M3U8";
		String copyReportLocation = "X:\\CopyReport_M3U8";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);
;	}

	
	
}
