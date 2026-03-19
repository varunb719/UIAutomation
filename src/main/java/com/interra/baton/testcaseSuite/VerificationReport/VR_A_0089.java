package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

public class VR_A_0089 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that content hierarchy node should have associated icons with different type of contents for scheduled stream.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0089, VR_A_0099");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public VR_A_0089(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0089", 1);

		/** To delete other running files.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		/** Schedule file. **/
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("QuickTime MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		/** Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
		
		List<String> list = new ArrayList<String>();
		
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj())){
			if(elm.getAttribute("class").contains("dijitTreeIcon")){
				list.add(elm.getAttribute("class"));
			}
		}
		
		System.out.println("list got is ::: " + list);
		
		int flag = 0;
		for(String str : list){
			if(str.contains("trackContainerError")){
				flag++;
			}
			if(str.contains("trackVideoError")){
				flag++;
			}
			if(str.contains("trackAudioError")){
				flag++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : the content hierarchy node should have associated icons with different type of contents for scheduled stream.",
				1, "EQ", flag, 3);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0089", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}