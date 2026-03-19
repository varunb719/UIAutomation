package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_444 {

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
		attributeMap
				.put("SCENARIO",
						"<Check that Filter Match Fail info is displayed in log_smartfoldersd.log for Pre/Post qc filter>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_444, SF_A_445");
		attributeMap.put("OS", "NotMac");
		attributeMap
				.put("SVN_REVISION",
						"72055");
	}

	public SF_A_444(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_444 ..... ",
		
						1);
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		
		
		
		
		/**
		 * Register Smart Folder
		 *
		 */
	   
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
		  innemap.put("Filter Name", new String[]{"FailPRE"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan","4","Urgent"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"FAILPOST"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Video", new String[]{"Video Format","is in","MPEG-2 Video"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Do Nothing", new String[]{});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
				   /**
			   * Now Click on Resume watching 
			   */
		   
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
			String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Err_Omkara.mp3",path);
			list.clear();
	        list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.isEmpty()){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1,"EQ",0,1);
	        	 return;
	        }
	        
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
			int flag = 0;
			File file1 = new File("C:\\Baton\\api_server\\var\\logs\\sfscanner.log");
			if (file1.isFile()) {
				BufferedReader br = null;
				
				try {
					String sCurrentLine;
					br = new BufferedReader(
							new FileReader(file1));
					while ((sCurrentLine = br.readLine()) != null) {
						 {
                         if(sCurrentLine.contains("Matching PreQC filter: 'FailPRE'")){
                        	 flag=1;
                        	 break;
                         }
						}
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			
//			for(int a= allist.size()-1;a>=0;a--){
//				System.out.println("the list of the line "+allist.get(a));
//			}
//			
			
			TLM.accessTLM().addReport(
					"[REPORT | Testcase] :Pre QC Filter Match is shown in logs....................", 1,
					"EQ", flag, 1);
		  
			
			 flag = 0;
			 file1 = new File("C:\\Baton\\dbaton\\var\\logs\\baton.log");
			if (file1.isFile()) {
				BufferedReader br = null;
				
				try {
					String sCurrentLine;
					br = new BufferedReader(
							new FileReader(file1));
					while ((sCurrentLine = br.readLine()) != null) {
						 {
							 System.out.println("The lienis placed as   "+sCurrentLine);
                         if(sCurrentLine.contains("PostQC FilterMatchFail: FAILPOST")){
                        	 flag=1;
                        	 break;
                         }
						}
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			TLM.accessTLM().addReport(
					"[REPORT | Testcase] :Post QC Filter Match is shown in logs....................", 1,
					"EQ", flag, 1);
			
			/*SF_A_445- Starts Here*/
			
//			Navigator.navigateTo("Smart Folders");
//			SmartFolder.accessSmartFolder().NavigateToSFActivityLogs(path);
//			
//			Browser.getBrowserInstance().delay(3);
//			String xpath = "//div[@data-dojo-attach-point = 'logswindow']";
//			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
//			
//			String text = elem.getText();
//			
//			
//			if(text.contains("PostQC FilterMatchFail: FAILPOST") && text.contains("Matching PreQC filter: 'FailPRE'")){
//				
//				TLM.accessTLM().addReport(
//						"[REPORT | Testcase] :Post QC Filter Match and Filter Fail is shown in logs....................", 1,
//						"EQ", 1, 1);
//				
//			}
//			
//			else{
//				TLM.accessTLM().addReport(
//						"[REPORT | Testcase] :Post QC Filter Match and Filter Fail is shown in logs....................", 1,
//						"EQ", 0, 1);
//			}
			
			/*SF_A_445- Ends Here*/
			
			
		}
		
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_444, SF_A_445 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}catch(Exception e){}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	
	}

}
