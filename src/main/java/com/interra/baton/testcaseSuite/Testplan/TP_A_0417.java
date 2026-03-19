package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.io.File;
import java.util.ArrayList;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;

public class TP_A_0417 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<check that if a testplan is created from profile then also Data section is present..>"
						+ "Verify that Item �M And N� is Also Added in test plan Created From Profile");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0417,TP_A_0297");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_A_0417(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0417", 1);
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
				+ File.separator + "Oliver_Data" + File.separator + "Data1" + File.separator + "TestStreams"
				+ File.separator + "GXFStreams";
		// Profile a file
		Folders.accessFolders().profileTask(path, new String[] { "Profile.gxf" });
		ArrayList<String> list = new ArrayList<String>();
		list.add("Profile.gxf");
		// Generate testplan
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().generateProfiledTestPlan(list, "TP_A_0417");
		Testplan.accessTestplan().openTestplan("TP_A_0417");
		// Validate the Data node with 3 sections
		Testplan.accessTestplan().selectTestplanSection("Burnt In Text");
		Testplan.accessTestplan().selectTestplanSection("Closed Caption");
		Testplan.accessTestplan().selectTestplanSection("Subtitle");
		/** TP_A_0297 * */
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("GOP Structure");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		int flag = 0;
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", tablist)) {
			if (elem.getText().contains("M and N")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Component M and N is added in GOP Structure", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0417", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0417");

	}

}
