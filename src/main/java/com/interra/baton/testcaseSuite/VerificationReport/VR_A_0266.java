package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0266 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton is Able to Schedule Ism File From FTP Content Location");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0266");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0266(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0266.", 1);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		System.out.println(path);
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP4Streams/DirecTV/Ismc", path);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path + "/B000016581S0.ism");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		/** Wait for task finished. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("B000016581S0.ism");
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> nodelist = new ArrayList<String>();
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			System.out.println(elem.getText());
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
				nodelist.add(elem.getText().trim());
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Node List 1 : " + nodelist,1);
		if(nodelist.toString().contains("B000016581S0_1460.ismv")&&nodelist.toString().contains("B000016581S0_960.ismv")&&nodelist.toString().contains("B000016581S0_809.ismv")&&
				nodelist.toString().contains("B000016581S0_660.ismv")&&nodelist.toString().contains("B000016581S0_460.ismv")&&nodelist.toString().contains("B000016581S0_260.ismv")&&
				nodelist.toString().contains("B000016581S00_96.isma")&&nodelist.toString().contains("B000016581S01_96.isma")&&nodelist.toString().contains("B000016581S02_96.isma"))
			{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Video And Audio Content Heirarchy Nodes in Verification Report Should Also Include File Name.",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Video And Audio Content Heirarchy Nodes in Verification Report Should Also Include File Name.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0266.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}