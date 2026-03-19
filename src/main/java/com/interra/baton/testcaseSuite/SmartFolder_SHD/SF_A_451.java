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

public class SF_A_451 {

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
						"<Check that all reports are dumped to target folder and Check alert for report is copied when we select copy report option and also select move operation for Unicode streams>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_451,SF_A_528");
		attributeMap
				.put("SVN_REVISION",
						"71589");
	}

	public SF_A_451(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_451 ..... ",
		
						1);
		
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		// Clean Email Queue.
				NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
//		
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
	    TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/AAC/ConformanceBitStreams/aac_lc/L5_8000.aac",path);
		/**
		 * To Change the File name to unicode    
		 */
		File oldFile=new File(path+"/L5_8000.aac");
		File newFile=new File(path+"/ÚªÝªÔªï¿½ï¿½.aac");
		if(oldFile.renameTo(newFile)){
			 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File name is changed into Unicode  .......", 1,"EQ",1,1);
		}
		else{
			 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File name is changed into Unicode .......", 1,"EQ",0,1);
		}
		
		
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
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"PostName"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy Report", new String[]{"PDF",moveLocation,"Detailed Report"});
		   outermap.put("Perform this action", inneMap2);
		  
		 
		   TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
			TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
			inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
			inneMap4.put("E-mail Template:", new String[]{"New Template"});
			inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
			inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
			inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		  	outermap1.put("Report is copied", inneMap4);
		  SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Post QC");
		  /**
		   * After   adDding Post QC Edit The Filter
		   */
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
			inneMap5.put("Move", new String[]{moveLocation});
			outermap.put("Perform these actions", inneMap5);
		  
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PostName");
			
			/**
			   * Now Click on Resume watching 
			   */
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.get(0).equals("ÚªÝªÔªï¿½ï¿½.aac")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        	 return;
	        }
	       
		   MonitorTask.accessMonitorTask().waitForTaskFinished();
	        

		     int count = 0;
		     int flag=0;
				while(count<30){
					List<String> originlist2= new ArrayList<String>();
					originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
					if(originlist.size()==2 && originlist2.size()==0 && originlist.contains("ÚªÝªÔªï¿½ï¿½.aac")){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Move  operation......"
		  						 + " .. ", 1, "EQ", flag, 1);
				
				File file =new File(moveLocation+"/ÚªÝªÔªï¿½ï¿½.pdf");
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
				Browser.getBrowserInstance().delay(100);
				data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
			      
			       
			      
			       if(data.get("Subject").trim().equals("reportIsCopied"))
						TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
					else
						TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			       
			       
			       /**
			        * 
			        */
			       /**  Get data from HTTP. 
			        *  */
					
			        HashMap<String,String> http = new HashMap<String,String>();
					HashMap<String,String> tcp = new HashMap<String,String>();
					HashMap<String,String> udp = new HashMap<String,String>();
					try {
						http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
						
						if(http.get("eventName").equals("reportIsCopied") ){
							TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
						}
						else{
							TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
						}
					}
					catch (IOException e) {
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_451 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}

}
