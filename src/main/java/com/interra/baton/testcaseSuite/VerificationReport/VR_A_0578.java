package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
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
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0578 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Total Tasks tab displayed  count of the scheduled streams present in Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_A_0578");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0578(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0578.", 1);

		// To schedule the given streams.
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "AAC" + File.separator
				+ "ConformanceBitStreams" + File.separator + "aac_lc";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);

		try {
			Object result  = AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
			System.out.println(result);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		/** Wait for Task to schedule. **/
		Browser.getBrowserInstance().delay(10);
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();

		String value = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", wb)) {
			System.out.println(elm.getText());
			if (elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Total"))) {
				value = elm.getText();
				break;
			}
		}
		
		try{
		
		int num = Integer.parseInt(value.split(":")[1].trim());
		
		TLM.accessTLM().addReport(" [ REPORT | VR_A_0578 ] : Baton successfully shows the total scheduled streams in the tasks page... ", 1, "EQ", (num >= 60) ? 1 : 0, 1);
		}catch (Exception e) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Issue in getting Task count." + e.getMessage(), 1, "EQ", 0,	1);
		}
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0578.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}