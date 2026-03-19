package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_E_0082 {

	public HashMap<String, String> attributeMap;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the check is correctly displayed in Testplan section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_E_0082");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public TP_E_0082(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);

	}
	/*** Start here ***/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_E_0082", 1);
		
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_E_0082");
		Testplan.accessTestplan().openTestplan("TP_E_0082");
 		/*** Open Audio Quality Section ***/
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Quality");
		TestplanNew.accessTestplanNew().openSectionTemplate("Video Quality");
		TLM.accessTLM().addReport("Clicking on Sample Section ",1,"EQ",WebUtilityNew.accessWebUtilityNew().clickOnLink("Sample Section"),1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ cleanState ] : Execution initiated for TP_E_0082", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_E_0082");
	}
}