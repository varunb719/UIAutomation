package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0155 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that manually added error is visible in VR.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0155");
		attributeMap.put("SVN_REVISION", "76605");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0155 (Browser browser) {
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
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0155.",1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Audio Test Plan");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MPEG2PSStreams/EastComm/EastComm_Sample.mpg");	
		  /*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("viewer","viewer", 1);
		
		Browser.getBrowserInstance().delay(3);

		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata =  VerificationReport.accessVerificationReport().openVRInNewWindow("EastComm_Sample.mpg");
		
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		
		WebElement form = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elem.getAttribute("trackname") && elem.getAttribute("trackname").equals("MPEG2 Program")) {
				System.out.println(elem.getAttribute("trackname"));
				for (WebElement elm : ElementParser.accessParser().getListOfElements("div", elem)) {
					if (null != elm.getAttribute("class")
							&& elm.getAttribute("class").contains("trackErrorActionIcon")) {
						elm.click();
						try{
							elm.click();
						}catch(Exception e){}
						
						TLM.accessTLM().addReport(" successfully clicked on the track icon", 1);
						break outer;
					}
				}
			}
		}
		int flag = 0;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elm.getText().contains("Add error")) {
				flag = 1;
				break;
			}
		}    	
    	
		System.out.println("FLAG GOT IS :::: " + flag);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : add error button successfully not found ... " ,1, "EQ", flag, 0 );
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0155.", 1);
		// Garima-Comment- already logout method using  - admin login already created.
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}