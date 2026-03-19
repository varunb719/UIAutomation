package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_G_003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify on one content location: Verify that user is able to import multiple smart folder (Up to 5 )");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_G_003, SF_G_005");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_G_003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for SF_G_003 ..... ",

				1);

		
		
//		Create 5 folders.
		
		TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : Going to create 5 folders to register as Smart Folder", 1);
		
		for(int i = 0;i<6;i++){
			File f = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_G_3_"+i);
			f.mkdir();
		}
		
		
		/*** Go to Folder -> Explorer, select any folder you want to register as Smart Folder  and click on button "Register as Smart Folder". ***/
		String path= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump";

		HashMap<String,HashMap<String,String[]>> filters = new HashMap<String,HashMap<String,String[]>>();
		HashMap<String,String[]> parameters1 = new HashMap<String,String[]>();
		HashMap<String,String[]> parameters2 = new HashMap<String,String[]>();
		parameters1.put("criteria", new String[] {"matches","*"});
		parameters1.put("testplan", new String[] {"ALLFORMATTESTPLAN_NEW",""});
		parameters1.put("priority", new String[] {"Immediate"});
		filters.put("PreQC", parameters1);
//		parameters2.put("quarmove", new String[] {quar1});
//		parameters2.put("playmove", new String[] {play1});
//		filters.put("PostQC", parameters2);
		for(int i = 0;i<6;i++){
			HashMap<String,String> SfInfo = new HashMap<String,String>();
			path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_G_3_"+i;
//			SfInfo.put("Path", path);
//			String SfId = SmartFolder.accessSmartFolder().registerSmartFolderBasicModeWithoutFiltersRestAPI(SfInfo);
			
			String templateId = Configuration.accessConfiguration().getReportTemplateID();
			TreeMap<String, String[]> smartFolderMap = new TreeMap<String, String[]>();
			smartFolderMap.put("Path", new String[] {path});
			smartFolderMap.put("Content", new String[] { "content_type", "is_in", "MP4" });
			smartFolderMap.put("QC", new String[] { "ALLFORMATTESTPLAN_NEW" });
			//String SfId = SmartFolder.accessSmartFolder().registerSmartFolderwithFiltersUsingAPI(smartFolderMap);
			 String SfId = SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

			if(path.contains("SF_G_3_1"))
			{	
				  String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
				  SuiteUtility.accessSuiteUtility().filecopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/v6.0/HEVC_MP4/BTN-11475/Generated_HEVC.mp4",path);
					
			
			      TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
				  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
				  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
				  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name", new String[]{"PreQC"});
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("Video", new String[]{"Video Format","is in","HEVC Video"});	
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
			  /**
			   * Now Click on Resume watching 
			   */
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.get(0).equals("Generated_HEVC.mp4")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        	 return;
	        }
	        
	      
		  
			
			 }
			Browser.getBrowserInstance().delay(1);
			String outPutExport = SmartFolder.accessSmartFolder().exportSmartFolder_XMLRPC(SfId);
			System.out.println("Smart Folder ID for folder " + i + ": " + SfId); // Log the SF ID

			Browser.getBrowserInstance().delay(2); // Ensure there's a delay if needed

			
			try {
				FileUtils.writeStringToFile(new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/ImportSmartFolder/SF_G_3_"+i+".xml"), outPutExport);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		
		path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" + File.separator	+ "ImportSmartFolder";
		ArrayList<String> pathlist = new ArrayList<String>();
		File f = new File(path);
		String[] fileNames =  f.list();
		for(String i : fileNames){
			if(i.contains("SF_G") && !i.contains(".zip") && !i.contains("5")){
				pathlist.add(path + File.separator + i);
			}
		}
		Navigator.navigateTo("Smart Folders");
		SmartFolder.accessSmartFolder().importMultiSmartFolders(pathlist);
		// After Import 
		ArrayList<String> list=new ArrayList<String>();
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
        if(list.size()==1 && list.get(0).equals("Generated_HEVC.mp4")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
        	 
        }
        else{
        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
        	 return;
        }
		
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		
//		Now importing 6 smart folders
		f = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_G_3_5");
		f.mkdir();
		
		path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" + File.separator	+ "ImportSmartFolder";
		pathlist = new ArrayList<String>();
		f = new File(path);
		fileNames =  f.list();
		for(String i : fileNames){
			if(i.contains("SF_G") && !i.contains(".zip")){
				pathlist.add(path + File.separator + i);
			}
		}
		
		Navigator.navigateTo("Smart Folders");
		Browser.getBrowserInstance().delay(10);
		Browser.getBrowserInstance().setAPIStepMark(1);
		SmartFolder.accessSmartFolder().importMultiSmartFolders(pathlist);
		
		
		int flag = 0;
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") 
					&& Elem.getAttribute("type").equals("file")
					&& Elem.getAttribute("name").equals("uploadedFiles_5")) {
				if(Elem.isDisplayed() &&  !Elem.isEnabled()){
					flag =1;
				}
				
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		
		try {
			WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(),
					"closeButtonNode");
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User cannot import more than 5 smart folders",
				1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SF_B_019 ..... ",
				1);
		
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();

		for(int i = 0;i<5;i++){
			String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_G_3_"+i;
			try {
				FileUtils.deleteDirectory(new File(path));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		String path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" + File.separator	+ "ImportSmartFolder";
		File f = new File(path);
		String[] fileNames =  f.list();
		for(String i : fileNames){
			if(i.contains("SF_G") && !i.contains(".zip")){
				FileUtils.deleteQuietly(new File(path + File.separator + i));
			}
		}
	}
}
