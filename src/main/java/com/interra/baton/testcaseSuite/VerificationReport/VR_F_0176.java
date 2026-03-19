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

public class VR_F_0176 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that after finish review re-execute post QC action is available when the result after review changes from failure to success. >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0176,VR_F_0303,VR_F_0072");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0176(Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0176.",1);
		 /***Delete All Tasks**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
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
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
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
		 SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/10 minutes.mxf",path);
		 ArrayList<String> list=new ArrayList<String>();
		 list.add(path);
		 SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		 Browser.getBrowserInstance().delay(180);
		
		 list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
	     list.remove("");
	     if(!list.get(0).trim().equals("10 minutes.mxf")) {
			  list.remove(0);
		  }
	     TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained as : "+list, 1);
	     WebUtility.accessWebUtility().refreshBrowser();
	     if(list.size()==1  && list.get(0).equals("10 minutes.mxf")){
    	 this.objBrowser.objTLM
 		.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder..................", 1,"EQ",1,1);
   
	     }
	     else{     
	     this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder......", 1,"EQ",0,1);
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 Browser.getBrowserInstance().delay(2);
			
		 TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(taskType)s", "Task");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "7");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "0");
		 String result1 = data2.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim());
		 System.out.println("result1 : " +result1);
		 if(result1.contains(SuiteUtility.accessSuiteUtility().getValue("Failure")+
				 " ("+SuiteUtility.accessSuiteUtility().getValue("\"File has %(errors)s errors\"")+", "+SuiteUtility.accessSuiteUtility().
				 getValue("\"%(warnings)s warnings\""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification report contains as many error description as much as the stream has Errors",1,"EQ",1,1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification report contains as many error description as much as the stream has Errors",1,"EQ",0,1);
			}
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 VerificationReport.accessVerificationReport().ReRunPostQCActions("Close");
		//ignored not translated in portuguese
		 TreeMap<String,String> data_afterRemovingAllErrors = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		 String result_afterRemovingAllErrors = data_afterRemovingAllErrors.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim());
		 System.out.println("result1 : " +result_afterRemovingAllErrors);
		 if(result_afterRemovingAllErrors.contains(SuiteUtility.accessSuiteUtility().getValue("Success")) && result_afterRemovingAllErrors.contains(SuiteUtility.accessSuiteUtility().getValue("ignored"))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Result after review has changed to success when all errors have been removed",1,"EQ",1,1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Result after review has changed to success when all errors have been removed",1,"EQ",0,1);
			}
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0176 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}
}
