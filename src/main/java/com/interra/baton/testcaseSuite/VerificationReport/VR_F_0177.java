package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0177 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that after finish review re-execute post QC action is available when the result after review changes from success to failure for smart folder files.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0177");
		attributeMap.put("SVN_REVISION", "73780");
	}

	public VR_F_0177(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0177.",1);
		
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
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
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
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
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
//		  
		  /**
		   * Now Click on Resume watching 
		   */
		 String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		 SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3",path);
		 ArrayList<String> list=new ArrayList<String>();
		 list.add(path);
		 SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		 list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
	     if(list.size()==1  && list.get(0).equals("Main Hoon Don.mp3")){
    	 this.objBrowser.objTLM
 		.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder..................", 1,"EQ",1,1);
   
	     }
	     else{     
	     this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder......", 1,"EQ",0,1);
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Main Hoon Don.mp3");

		TreeMap<String,String> data_afterRemovingAllErrors = VerificationReport.accessVerificationReport().getVRSumarryData("Main Hoon Don.mp3");
		 String result_afterRemovingAllErrors = data_afterRemovingAllErrors.get("Task Result");
		 System.out.println("result1 : " +result_afterRemovingAllErrors);
		 if(result_afterRemovingAllErrors.equals("Success (File has no errors)")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File has no errors ",1,"EQ",1,1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File has no errors",1,"EQ",0,1);
			}
		
		Map<String, String> Errormap = new HashMap<String, String>();
		Errormap.put("Item:", "Pop");
		Errormap.put("Severity:", "Serious");
		Errormap.put("Start Time:", "00:00:00:04");
		Errormap.put("End Time:", "00:00:00:08");
		Errormap.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		Errormap.put("Description:", "Error for Mpeg");
		Errormap.put("Comment:", "Comment for Mpeg");

		VerificationReport.accessVerificationReport().addManualError("MPEG Audio", Errormap);
		
		try{
			
		WebElement Ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(Ele, "closeButtonNode");
		}
		catch(Exception e){
			
		}
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Summary");
		 TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("Main Hoon Don.mp3");
		 String result1 = data2.get("Task Result");
		 System.out.println("result1 : " +result1);
		 if(result1.contains("Failure (File has 1 errors, 0 warnings")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : An error has added manually and the task result changes to failure",1,"EQ",1,1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : An error has added manually and the task result changes to failure",1,"EQ",0,1);
			}
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0177 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}
}
