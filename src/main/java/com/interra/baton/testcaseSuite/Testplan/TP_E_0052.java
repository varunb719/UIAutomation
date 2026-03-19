
package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_E_0052 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can changes the summary and comments and then  can save the changes in the 'Description' tab.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_E_0052");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_E_0052(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0052", 1);
		int flag =0;
				
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Independent");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Audio Description");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Audio Description");
		//TestplanNew.accessTestplanNew().openSectionTemplate("VAST");
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("SAMPLE_SECTION"));
		//WebUtilityNew.accessWebUtilityNew().clickOnLink("Sample section (Sample Section)");
		TestplanNew.accessTestplanNew().openTestPlanTab("Description");

	
		
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("TESTPLAN_DESCRIPTION_SUMMARY"), "Updated Summary. Underwriter One.");
		objBrowser.getDriverInstance().switchTo().frame("dijit_Editor_0_iframe");
		System.out.println("Switched to frame");
		TestplanOR.getElement("TESTPLAN_DESCRIPTION_COMMENTS").clear();
		TestplanOR.getElement("TESTPLAN_DESCRIPTION_COMMENTS").sendKeys("Updated Comments. Underwriter One.");
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		System.out.println("Switched to default");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("SAVE_CHANGES_SECTION"));
		//Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		//objBrowser.getDriverInstance().findElements(By.xpath("Save Changes"))
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		////////////////verify the saved changes
		Navigator.navigateTo("TASKS");
		
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Independent");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio Description");
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("SAMPLE_SECTION"));
		
		
		TestplanNew.accessTestplanNew().openTestPlanTab("Description");
		String summary = TestplanOR.getElement("TESTPLAN_DESCRIPTION_SUMMARY").getAttribute("value");
		System.out.println("Summary is " + summary);
		objBrowser.delay(1);
		objBrowser.getDriverInstance().switchTo().frame(0);
		String comments = TestplanOR.getElement("TESTPLAN_DESCRIPTION_COMMENTS").getText();
		System.out.println("Comments are " + comments);
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		
		
		if(summary.equals("Updated Summary. Underwriter One.") && comments.equals("Updated Comments. Underwriter One.")) 
			flag =1;
		
		
		TLM.accessTLM().addReport("[ TP_E_0052 | TestCase ] VERIFICATION OF THE SAVED VALUES FOR SUMMARY AND COMMENTS", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0052", 1);
	}
}
