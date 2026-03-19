package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_456 {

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
						"<Check that all reports are dumped to target folder and Check alert for report is copied when we select copy report option and also select copy operation in Post qc Default Action>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_456");
		attributeMap
				.put("SVN_REVISION",
						"71690");
	}

	public SF_A_456(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_456 ..... ",
		
						1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		// Clean Email Queue.
				NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
	    String defaultcopy=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_3";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/AAC/ConformanceBitStreams/aac_lc/L5_8000.aac",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Err_Omkara.mp3",path);
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Audio", new String[]{"Audio Format","is in","MP3 Audio"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  /**
		   * Now Post QC
		   */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innemap= new TreeMap<String, String[]>();
		  inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test Post"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Video", new String[]{"Video Format","is in","H.264 Video"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Copy", new String[]{move});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  
		  
		  
		  
		  
		  
		  
		  	outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap1.put("Copy", new String[]{defaultcopy});
		   outermap.put("Perform these actions:", inneMap1);
		   inneMap2= new TreeMap<String, String[]>();
			inneMap2.put("PDF", new String[]{"With File","Detailed Report"});
			outermap.put("Copy Report", inneMap2);
		  TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
			TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
			inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
			inneMap4.put("E-mail Template:", new String[]{"New Template"});
			inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
			inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
			inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		  	outermap1.put("Report is copied", inneMap4);
		  	 SmartFolder.accessSmartFolder().addPrePostDefaultActionWithAlerts(outermap,outermap1,path,"Post QC");
		   /**
			   * Now Click on Resume watching 
			   */
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	      
	       int count = 0;
		     int flag=0;
				while(count<30){
					List<String> originlist2= new ArrayList<String>();
					originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(move),"(.*)", "pattern");
					List<String> originlist3= new ArrayList<String>();
					originlist3=SuiteUtility.accessSuiteUtility().searchFiles(new File(defaultcopy),"(.*)", "pattern");
					if(originlist.size()==0 && originlist2.size()==2 && originlist2.contains("L5_8000.aac")
							&& originlist2.contains("Err_Omkara.mp3")&& originlist3.size()==2 && originlist3.contains("Err_Omkara.mp3")){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS :Default Post QC filter is working fine for copy  operation......"
		  						 + " .. ", 1, "EQ", flag, 1);
	        
	        File file =new File(defaultcopy+"/Err_Omkara.pdf");
			double size=file.length();
			System.out.println("The Size of the file is  pdf  "+size);
			if(size>20000.0 && file.exists()){
				this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  " +size+"   ...."
									 + " .. ", 1, "EQ", 1, 1);
			}
			else{
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  " +size+"   ...."
								 + " .. ", 1, "EQ", 0, 1);
			}
			
			Browser.getBrowserInstance().delay(30);
	       data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
	      
	       
	      
	       if(data.get("Subject").trim().equals("reportIsCopied"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
	       
	       
	       /**
	        * 
	        */
	       /**  Get data from HTTP.  */
			HashMap<String,String> http = new HashMap<String,String>();
			HashMap<String,String> tcp = new HashMap<String,String>();
			HashMap<String,String> udp = new HashMap<String,String>();
			try {
				http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
				
				if(http.get("eventName").equals("reportIsCopied") ){
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			/**  Get data from TCP.  */
			try {
				tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
				
				if(tcp.get("eventName").equals("reportIsCopied") ){
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			/**  Get data from UDP.  */
			try {
				udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
				
				if(udp.get("eventName").equals("reportIsCopied") ){
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
	       
		   
		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_456 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		 String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		 SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
		 String defaultcopy=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_3";
		 SuiteUtility.accessSuiteUtility().deleteFileAndFolder(defaultcopy);
	}

}
