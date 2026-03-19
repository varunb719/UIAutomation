package com.interra.baton.testcaseSuite.DRM;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BG030 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that info and errors are not displayed for envelope protected TS File if not get the DRM keys");
		attributeMap.put("JIRA_ID", "BTN-28904 & BTN-30063 & BTN-30847");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG030");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG030(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG030", 1);
		/*** Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Import the test plan**/
		try {
			Testplan.accessTestplan().importTestplan("DRM_TestPlan.xml");
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : TestPlan cannot be imported. ", 1, "EQ", 1, 1);
		}
		Browser.getBrowserInstance().delay(10);
		/**Now Schedule file with the test plan imported. **/
		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator +"JIRA" + File.separator + "Interra-DMG" +
					  File.separator +"BTN-28904" + File.separator +"envelopeprotectedTS" + File.separator +"HIO042192_11EPRHS10C_w8.m3u8" +File.separator +"HIO042192_11EPRHS10C_w8.m3u8";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("DRM_TestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/***Wait for task to be finished.**/
		Browser.getBrowserInstance().delay(30);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**Refresh the browser.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Now Open the VR.**/
		Map<String, ArrayList<String>> windowData = new HashMap<String, ArrayList<String>>();
		windowData = VerificationReport.accessVerificationReport().openVRInNewWindow("HIO042192_11EPRHS10C_w8.m3u8");
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if(parent!= str) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		/**Navigate to Info Section.***/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(5);
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> Data = VerificationReport.accessVerificationReport().getVRInfoData();
		TLM.accessTLM().addReport("Data : " + Data, 1);
		Set<String> setofInfo = Data.keySet();
		int flag =0;
		for(String str : setofInfo) {
			if (str.contains("Audio") && str.contains("Video")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info is not displayed in INFO tab as csv is not being uploaded.", 1, "EQ", (flag ==0)?1:0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG030", 1);
		/*** Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the imported Test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("DRM_TestPlan", null);
		
	}
}