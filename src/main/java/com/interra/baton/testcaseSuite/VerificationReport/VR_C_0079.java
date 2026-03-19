package com.interra.baton.testcaseSuite.VerificationReport;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0079 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that for Adaptive Bit rate Streams, Timeline in VR Should "
				+ "Also Specify Full File Name for All Audio And Video Nodes>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_C_0079");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_C_0079 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0079.",1);
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/MP4Streams/DirecTV/Ismc/B000016581S0.ism");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("B000016581S0.ism");
		/** Select Error tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(20);
		/** Click on Timeline button. **/
		WebElement form = ElementParser.accessParser().processElementAsForm("ERROR_SUBTAB").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", form)){
			if(elm.getAttribute("data-dojo-attach-point") != null && elm.getAttribute("data-dojo-attach-point").contains("timelineOption") ){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Timeline. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(40);
		int flag = 0 ;
		WebElement timeline = ElementParser.accessParser().processElementAsForm("VR_TIMELINE_CONTAINER").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("text", timeline)){
			if(elm.getText().trim().contains("B0000165") ){
				flag = 1 ;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : TimeLine : " + elm.getText(),1);
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Adaptive Bit rate Streams, Timeline in VR Should "
				+ "Also Specify Full File Name for All Audio And Video Nodes",1,"EQ",flag, 1);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0079.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
