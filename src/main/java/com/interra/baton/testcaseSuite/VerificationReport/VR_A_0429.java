package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0429 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Information of first 10 I frames on which upconversion fails if the stream name is in unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0429");
		attributeMap.put("SVN_REVISION","72848");	
	}
	public VR_A_0429 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0429.",1);
		String watchpath1 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(watchpath1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("QuickTime MP4 Test Plan");
		para.addElement("Copied QuickTime MP4 Test Plan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("Copied QuickTime MP4 Test Plan");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/** Change Required checks */
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Upconversion", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		/** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for(WebElement elem : List2){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();
					break;
					}
				}catch(Exception e){}
			}
		String schedulepath = SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/watch_1";
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		
		System.out.println(Path + "/StreamsForQualityChecks/InternallyGenerated"
				+ "/VideoQualityChecks/SDtoHDupconversion/betv_sd_hd_1440.mov");
		SuiteUtility.accessSuiteUtility().filecopy(Path + "/StreamsForQualityChecks/InternallyGenerated"
				+ "/VideoQualityChecks/SDtoHDupconversion/betv_sd_hd_1440.mov",watchpath1);
		/** Rename the file in unicode. **/
		File oldName = new File(watchpath1 + "/betv_sd_hd_1440.mov");
		File newName  = new File(watchpath1 + "/뮻호뮻호.mov");
		if(oldName.renameTo(newName)) {
			System.out.println("renamed");
			} else {
				System.out.println("Error");
				}
		Folders.accessFolders().scheduleTask(schedulepath + "/" + "뮻호뮻호.mov" , "Copied QuickTime MP4 Test Plan", "null");
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("뮻호뮻호.mov");
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = VerificationReport.accessVerificationReport().getAllErrors();
		TLM.accessTLM().addReport("Data : " + data2.get("H264 Video (ID=1)").get("1").get("description"),1);
		if(data2.get("H264 Video (ID=1)").get("1").get("description").contains("Video Upconversion detected with the Percentage of "
				+ "upconverted content as 100 Percent. ")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Information of upconversion fails if the stream name is in unicode.",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Information of upconversion fails if the stream name is in unicode.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0429.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied QuickTime MP4 Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
		String watchpath1 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(watchpath1); 
     }
}


