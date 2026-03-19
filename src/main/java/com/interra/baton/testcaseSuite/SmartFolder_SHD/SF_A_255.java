package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_255 {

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
						"<Verify that Baton would schedule the Matrox files from Smart Folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_255");
		attributeMap
				.put("SVN_REVISION",
						"74076");
	}

	public SF_A_255(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_255 ..... ",
		
						1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Video Interleaved (AVI) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  String filePath = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath();
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/Baton/Baton Customer/JIRA/Eval-Customer/BTN-10997/7054216_10_400_12144_0007.avi",path);
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/Baton/Baton Customer/JIRA/Eval-Customer/BTN-10997/7054216_10_400_12144_0007.wav",path);
		   
		   
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       
	     if(list.size()==1 && list.contains("7054216_10_400_12144_0007.avi")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is   Scheduled by Smart Folder .......", 1,"EQ",1,1);
        }
	     else{
	     this.objBrowser.objTLM
  		.addReport(" [Report::MonitorTask] : The File is   Scheduled by Smart Folder .......", 1,"EQ",0,1);
	     return;
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
		
	     Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("7054216_10_400_12144_0007.avi");

			String[] B4UAL084840003_golden = {"Container", "MPEG2 video", "LPCM Audio"};


			List<String> B4UAL084840003_result = new ArrayList<String>();

			WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
				System.out.println(elem.getAttribute("class"));
				if(elem.getAttribute("class").equals("dijitTreeLabel"))
				{
//					List<WebElement> folder = ElementParser.accessParser().getListOfFollowingSiblingElements(elem);
//					TLM.accessTLM().addReport(folder.get(0).getText(),1);
					
					B4UAL084840003_result.add(elem.getText());
				}	
			}	
	
	if(B4UAL084840003_result.contains("Container") && B4UAL084840003_result.contains("MPEG2 video") && B4UAL084840003_result.contains("LPCM Audio")){
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :Baton would show one audio essence namely LPCM ...... ", 1, "EQ", 
    			1, 1);
	}
	else{
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :Baton would show one audio essence namely LPCM ...... ", 1, "EQ", 
    			0,1);
	}
	
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_255 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
