package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_123 {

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
						"<Verify that Baton dump PDF , XML ans XLS if user specify the same in the default actions.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_123,SF_A_527,SF_A_529");
		attributeMap
				.put("SVN_REVISION",
						"71361");
	}

	public SF_A_123(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_123 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		String defaultmovelocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 /**
		  * Now Add Post QC
		  */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","abcd123"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  /**
		   * Add Default Parameter in Post QC 
		   */
		   
		   outermap=new TreeMap<String, TreeMap<String,String[]>>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap1.put("Move", new String[]{defaultmovelocation});
		   outermap.put("Perform these actions:", inneMap1);
		    inneMap2= new TreeMap<String, String[]>();
			inneMap2.put("PDF", new String[]{"With File","Flat View Report"});
			inneMap2.put("XML", new String[]{"With File"});
			inneMap2.put("XLS", new String[]{"With File","Summarized View Report"});
			outermap.put("Copy Report", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap,path,"Post QC");
		   
		   
		   
		   /**
			   * Now Click on Resume watching 
			   */
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.get(0).equals("2232.mxf")){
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
					List<String> originlist1= new ArrayList<String>();
					originlist1=SuiteUtility.accessSuiteUtility().searchFiles(new File(defaultmovelocation),"(.*)", "pattern");
					System.out.println("The Original List value of the list "+originlist1);
					if(originlist.size()==0 && originlist2.size()==0 && originlist1.size()==4){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : move operation is working fine for default Excecution....."
		  						 + " .. ", 1, "EQ", flag, 1);
	      
		   //Now check for the size of report
				
				
				File file =new File(defaultmovelocation+"/2232.pdf");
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
            
				file =new File(defaultmovelocation+"/2232.xml");
				size=file.length();
				System.out.println("The Size of the file is  xml  "+size);
				if(size>1000.0 && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  " +size+"   ...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  " +size+"   ...."
									 + " .. ", 1, "EQ", 0, 1);
				}

				
				file =new File(defaultmovelocation+"/2232.xls");
				size=file.length();
				System.out.println("The Size of the file is  XLS  "+size);
				if(size>5000.0 && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  " +size+"   ...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  " +size+"   ...."
									 + " .. ", 1, "EQ", 0, 1);
				}

				
		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_123 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		String defaultmovelocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(defaultmovelocation);
	}

}
