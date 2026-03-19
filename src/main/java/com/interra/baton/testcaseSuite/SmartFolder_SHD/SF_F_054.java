package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_054 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify on one content location: Verify if one \"Virtual Smart Folder\" is linked to another \"Virtual Smart Folder\" in a workflow.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_054");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_F_054(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_054 ..... ",

				1);

		/** Register Smart Folder **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copy = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copy");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy);
		String copy_report = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copyReport");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy_report);
		
		String copy2 = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copy2");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy2);
		String copy_report2 = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copyReport2");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy_report2);
		
		String copy_main = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copy_main");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy_main);

		String virtual_SF_ID = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerVirtualSmartFolder("Virtual_SF_F_054_2", "Virtual Smart Folder", null).getBody().asString())
						.optString("id", null);
		if (virtual_SF_ID == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Virtual Smart Folder is Not Registered.", 1);
			return;
		}

		/**
		 * Adding the Pre QC condition
		 */
		
//		Creating Virtual Smart Folder 2.
		
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_054_2" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Resolution", "is in", "720p HD (1280x720)" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_054_2" });
		outermap.put("VirtualSmartFolder", innemap4);
		
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Resolution", "is in", "720p HD (1280x720)" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy2 });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		/***  After   adding Post QC Edit The Filter   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		outermap.put("VirtualSmartFolder", innemap4);
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[]{copy_report2,"Detailed Report"});
		inneMap5.put("XML", new String[]{copy_report2,"Detailed Report"});
		inneMap5.put("XLS", new String[]{copy_report2,"Detailed Report"});
		inneMap5.put("BVR", new String[]{copy_report2,"Detailed Report"});
		outermap.put("Copy Report", inneMap5);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
		
//		Creating Virtual Smart Folder 1.
		
		virtual_SF_ID = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerVirtualSmartFolder("Virtual_SF_F_054_1", "Virtual Smart Folder", null).getBody().asString())
						.optString("id", null);
		if (virtual_SF_ID == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Virtual Smart Folder is Not Registered.", 1);
			return;
		}
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_054_1" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[] { "Virtual_SF_F_054_2" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		

	   outermap= new TreeMap<String, TreeMap<String,String[]>>();
	   outermap.put("VirtualSmartFolder", innemap4);
	   TreeMap<String, String[]> inneMap6= new TreeMap<String, String[]>();
	   inneMap6.put("QC", new String[]{"ALLFORMATTESTPLAN_NEW"});	
	   outermap.put("Perform these actions", inneMap6);
	   SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PREQC");
		
		
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_054_1" });
		outermap.put("VirtualSmartFolder", innemap4);
		
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		/***  After   adding Post QC Edit The Filter   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		outermap.put("VirtualSmartFolder", innemap4);
		inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[]{copy_report,"Detailed Report"});
		inneMap5.put("XML", new String[]{copy_report,"Detailed Report"});
		inneMap5.put("XLS", new String[]{copy_report,"Detailed Report"});
		inneMap5.put("BVR", new String[]{copy_report,"Detailed Report"});
		outermap.put("Copy Report", inneMap5);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_F_054", "SmartFolder REST API", null).getBody().asString()).optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/MOV/AppleProRES/SamoanWedding_preview-29.97.mov",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/whenever.mp4",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/GXFStreams/trailer.gxf",path);
		
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name",new String[]{"PREQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[]{"Virtual_SF_F_054_1"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
	   TreeMap<String, String[]> inneMap7= new TreeMap<String, String[]>();
	   inneMap7.put("QC", new String[]{"Global Test Plan"});	
	   outermap.put("Perform these actions", inneMap7);
	   SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PREQC");
		
		
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PostQC"});
	 	outermap.put("Basic Information", innemap);
	 	inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
	 	outermap.put("Criteria selection:", inneMap1);
	 	inneMap2.put("Copy", new String[]{copy_main});
	 	outermap.put("Perform this action", inneMap2);
	 	SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		
	 	
	 	JSONArray sfIds = new JSONArray();
		sfIds.put(SFId);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, null);
		
		 ArrayList<String> list=new ArrayList<String>();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     
	     if(list.size()==8  && list.contains("SamoanWedding_preview-29.97.mov")&& list.contains("trailer.gxf")&& list.contains("whenever.mp4")&& list.contains("Shakira.mp4") ){
        	 this.objBrowser.objTLM
     		.addReport("MESS :Baton schedule correct files from the Virtual Smart Folder. . ..", 1,"EQ",1,1);
        	 
        }
       else{
       this.objBrowser.objTLM
		.addReport("MESS :Baton schedule correct files from the Virtual Smart Folder. .." + list, 1,"EQ",0,1);
       
       return;
       }
	     
	     
	     int count = 0;
			while(count<30){
				
				List<String> originallist= new ArrayList<String>();
				List<String> copylist= new ArrayList<String>();
				List<String> copy2list= new ArrayList<String>();
				List<String> copyReportlist= new ArrayList<String>();
				List<String> copyReport2list= new ArrayList<String>();
				List<String> copyMainlist= new ArrayList<String>();
				
				originallist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				copylist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copy),"(.*)", "pattern");
				copy2list=SuiteUtility.accessSuiteUtility().searchFiles(new File(copy2),"(.*)", "pattern");
				copyReportlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copy_report),"(.*)", "pattern");
				copyReport2list=SuiteUtility.accessSuiteUtility().searchFiles(new File(copy_report2),"(.*)", "pattern");
				copyMainlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copy_main),"(.*)", "pattern");
				
				if(originallist.size()==4 && copylist.size()==3 && copy2list.size()==1 && copyReportlist.size()== 12 && copyReport2list.size()==4 && copyMainlist.size()==4){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : All Virtual Smart Folder worked as expected."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : All Virtual Smart Folder worked as expected."
	  						 + " .. ", 1, "EQ", 0, 1);
	 	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_054..... ", 1);
		/** Delete Task. */
		try {
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_F_054_1");
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_F_054_2");
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {

		}
		
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copyReport"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copy"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copy2"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copyReport2"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_054_copy_main"));
	}
}
