package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I246 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Info is displayed Under Error Tab in VR With Proper Icon>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I246");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I246 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I246.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/**  Copy a testplan **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied Global Test Plan");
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
		Testplan.accessTestplan().openTestplan("Copied Global Test Plan");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, HashMap<String,HashMap<String,String>>> data4 = new HashMap<String, HashMap<String,HashMap<String,String>>>();
		HashMap<String,HashMap<String,String>> BlackFrames = new HashMap<String,HashMap<String,String>>();
		HashMap<String,String> Option = new HashMap<String,String>();
		HashMap<String,String> Option1 = new HashMap<String,String>();
		HashMap<String,String> Option2 = new HashMap<String,String>();
		HashMap<String,String> Option3 = new HashMap<String,String>();
		Option.put("Report as", "Info");
		Option1.put("more than", "0");
		Option2.put("more than", "0");
		Option3.put("more than", "0");
		BlackFrames.put("Severity", Option);
		BlackFrames.put("Black Frames in Lead-in", Option1);
		BlackFrames.put("Black Frames in Lead-out", Option2);
		BlackFrames.put("Black Frames during the video", Option3);
		data4.put("Check", BlackFrames);
		Testplan.accessTestplan().editRestrictionPane("Black Frames", data4);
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
		/**  Schedule the file. **/
		Folders.accessFolders().scheduleTask(Path + "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/BlackFrames/stereo.m2v", "Copied Global Test Plan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//		/**  Open VR.  **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("stereo.m2v");
		Browser.getBrowserInstance().delay(3);
//		/** Click on info Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Get PCR Duration Value. **/
		int flag = 0;
		int FileResult = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
			System.out.println("elem : " + elem.getTagName());
			if(flag == 1){
					if(elem.getText().trim().contains("Verification was not done for the essence with Track Id 0 under Parent Id 0, as Baton does not support this essence.")){
						FileResult = 1;
						break;
					}
				}else{
					try{
						//if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("severity_serious")){
						if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("severity_serious")){
							flag = 1;
						}
					}catch(Exception e){}
				}
		}
		/** Close VR of profile task.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Info is displayed Under Error Tab in VR With Proper Icon.",1,"EQ",FileResult, 1);
		
			}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I246.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied Global Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
		}

}
