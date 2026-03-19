package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I326 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to schedule the 2 TB file");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I326");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public POS_GUI_I326(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I326.", 1);
		if(true)
			return;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Register a content location.  **/
		Vector Other = new Vector();
		File contentDirectory2= new File("\\\\192.168.4.41\\Largestream");
		JSONObject obj = new JSONObject();
		obj.put("locName", "SF_A_778_SharedLocation");
		obj.put("login", "media");
		obj.put("password", "CMmzG^t6HUhw");
		obj.put("location", contentDirectory2.toString());
		Other = new Vector();
		Other.addElement("unc");
		Other.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation", Other);
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Schedule a file.  **/
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement("\\\\192.168.4.41\\Largestream\\largefile.m2v");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/** wait for file finish.  **/
		this.waitForTaskFinish();
		/** Open VR.  **/
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("largefile.m2v");
		/** Compare Summary data.  **/
		Browser.getBrowserInstance().delay(3);
		TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("largefile.m2v");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary data : " + Summarydetails,1);
     	if(Summarydetails.get("Format").equals("MOV")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User is able to schedule the 2 TB file",1,"EQ",1, 1);
     	}
     	else{ 
     		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User is able to schedule the 2 TB file",1,"EQ",0, 1);
     	}
		/** Close VR.  **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I326.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
	
	public void waitForTaskFinish(){
		this.objBrowser.objTLM.addReport("ALB [Task::waitForTaskFinished] : "
				+ "This API is used to waitForTaskFinished.", 1);
		int max = 0 ;
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(3);
		int Exit = 0;
		int file = 0;
		do{
			Exit = 0;
			file = 0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Profiles")) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Profiles page.",
							1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
					}
				}
			SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				try{
					if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("status")){
						if(elem.getAttribute("src").contains("status_finished")
								|| elem.getAttribute("src").contains("status_aborted")
								|| elem.getAttribute("src").contains("status_cancelled")){
							file ++;
							this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "+file+" Files get scheduled.",1);
							}else{
								Exit = 1;
								this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : Files is in Process State..",1);
								Browser.getBrowserInstance().delay(1);
								max ++;
								break;
								}
						}
					}catch(Exception e){
						}
				}
				
			if(Exit == 15000){
				this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
						+ "All File ( "+ file +" ) get completed scheduled.",1);
				}
			if(max >180){
				break;
			}
			}while(Exit == 1) ;
		/*****************************************************************/
		if(max >180){
			this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
					+ "All File ( "+ file +" ) not get completelly scheduled.",1);
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
			}
		}
}