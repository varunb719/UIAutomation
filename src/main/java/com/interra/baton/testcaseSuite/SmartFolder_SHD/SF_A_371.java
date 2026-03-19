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

public class SF_A_371 {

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
						"<Verify that all the alerts in PostQC default alert Default Action executes is working fine.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_371");
		attributeMap
				.put("SVN_REVISION",
						"72381");
	}

	public SF_A_371(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_371 ..... ",
		
						1);
		
		/**
		 * Register Smart Folder
		 *
		 */
		
		HashMap<String, String> data = new HashMap<String, String>();
		// Clean Email Queue.
				NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
	    String copy=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
	    
	    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copy);
	    
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
	    int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
//	    int Count=0;
	    SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+"/SVC/SVCBC-1-L1.264", path);
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);
	    
	    
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		 
		  
		  /**
		   * Now Adding the Default Post QC
		   */
		  
		   outermap=new TreeMap<String, TreeMap<String,String[]>>();
		   inneMap2= new TreeMap<String, String[]>();
		   inneMap2.put("Move", new String[]{copy});
		   outermap.put("Perform these actions:", inneMap2);
		   TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
			TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
			inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
			inneMap4.put("E-mail Template:", new String[]{"New Template"});
			inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
			inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
			inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		  	outermap1.put("Default Action executes", inneMap4);
		   SmartFolder.accessSmartFolder().addPrePostDefaultActionWithAlerts(outermap,outermap1,path,"Post QC");
		   
		   ArrayList<String> list=new ArrayList<String>();
			  list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
			
			list.clear();
			
	list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	if(list.contains("Thumbs.db") ){
		list.remove("Thumbs.db");
	}
	try{
		list.remove(".DS_Store");
	}
	catch(Exception e){
		
	}
	if(list.size()==1 && list.contains("2232.mxf") ){
	  	 this.objBrowser.objTLM
			.addReport(" [Report::SmartFolder] : Correct Files are Processed..................", 1,"EQ",1,1);

	  }
	else{
	this.objBrowser.objTLM
	.addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".................", 1,"EQ",0,1);
		}
		
	MonitorTask.accessMonitorTask().waitForTaskFinished();
	//Copy Code
	 int count = 0;
	 int flag=0;
		while(count<30){
			
			List<String> originlist= new ArrayList<String>();
			List<String> copylist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			copylist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copy),"(.*)", "pattern");
			System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
			System.out.println("The value of the defaultlist list is   "+copylist  + "The size of the defaultlist list is   "+copylist.size());
			
			if( copylist.size()==1 && copylist.contains("2232.mxf")){
		    	if(originlist.size()==1 && originlist.contains("SVCBC-1-L1.264")){
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Defualt action for move operation is working fine..............."
		      						 + " .. ", 1, "EQ", 1, 1);
		    		flag=1;
		    		break;
		    	}
		    	else{
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Defualt action for move operation is working fine..............."
		      						 + " .. ", 1, "EQ", 0, 1);
		    		break;
		    	}
			}
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
		if(flag==0){
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Defualt action for move operation is working fine......................."
						 + " .. ", 1, "EQ", 0, 1);
		}
	
	
	
	
Browser.getBrowserInstance().delay(25);
	
	

	
	
    data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
   
	
   
    if(data.get("Subject").trim().equals("postfilterMatchFailed"))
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
			
			if(http.get("eventName").equals("postfilterMatchFailed") && http.get("eventDescription").equals("Post Default Action executes")){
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
			
			if(tcp.get("eventName").equals("postfilterMatchFailed") && tcp.get("eventDescription").equals("Post Default Action executes")){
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
			
			if(udp.get("eventName").equals("postfilterMatchFailed") && udp.get("eventDescription").equals("Post Default Action executes")){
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_371 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String copy=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copy);
	
	}

}
