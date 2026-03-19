package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0661 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Actions are listed fine correctly with correct status in "
				+ "the action details pop-up.In case of manually submitted tasks with post QC actions.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0661"); 
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0661 (Browser browser) {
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
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0661.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", SuiteUtility.accessSuiteUtility().getSharedStreamPath()	+ "/MXFStreams/10 minutes.mxf");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null");  

		String Action = "With file" ; 

		HashMap<String, String> Actionmap = new HashMap<String, String>(); 
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QAction", "Copy file to");
		Actionmap.put("QFileLocation", Path + "watch_1");
		Actionmap.put("Formats", "PDF,XML,XLS,BVR");

		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();

		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);

		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");

		/** Click on Task Actions Detail icon. **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("title").equals("Task Actions Detail")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Testcase ] :MESS : Clicked on task action detail  button" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}

		}
		
		// Verify the copy action in UI in Task Action details
		int flag_actiondetails = 0;
		WebElement Batonpopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Actions Detail");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", Batonpopup)) {
			this.objBrowser.objTLM.addReport(elem.getText() , 1);
			if (elem.getText().contains("copy") || elem.getText().contains("To")) {
				flag_actiondetails += 1 ;
				this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Info get : " + elem.getText(), 1);
				}
			if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("finished-success.png")) {
				flag_actiondetails++;
			}
			}
		
		TLM.accessTLM().addReport("Report | Testcase]: All operations validated", 1, "EQ", flag_actiondetails > 3 ? 1 : 0 , 1);

		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0661.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

	}
}
