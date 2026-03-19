package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0073 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that in inbuild testplan 'AS 10 Shim HIGH_HD_2014 (25fps)' , 'Frame layout' check should be disable under  Video Track properties and 'BWF audio' should be disabled under supported format");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0073");
		attributeMap.put("SVN_REVISION", "89413");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0073(Browser browser){
		initializeTestcase();
		objBrowser = browser;
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	    /***   Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0073 ]",1);
//		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		/***  Clicking on  BTN_GETTING_STARTED Tab  ***/
		WebElement wb = TestplanOR.getElement("BTN_GETTING_STARTED");
		TLM.accessTLM().addReport("Clicking on Getting Started Page ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/***  Clicking on Install Test Plan Tab  ***/
		wb = CommonUtility.getElement("INSTALL_TEST_PLANS");
		TLM.accessTLM().addReport("Clicking on Install Test Plan* Tab", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		wb = TestplanOR.getElement("BUILT_IN_BUTTON");
		TLM.accessTLM().addReport("Clicking on Install Built in Test Plans TAB ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", webelementpop)){
			if(elem.getText().equals("50")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		String Xpath = "//td[text()='AS 10 Shim HIGH_HD_2014 (25fps)']//preceding::input[1]";
		WebElement wb1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Choosing AS 10 Shim HIGH_HD_2014 (25fps)", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb1), 1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Finish");
		Testplan.accessTestplan().openTestplan("AS 10 Shim HIGH_HD_2014 (25fps)");
		Testplan.accessTestplan().testplanSettingsSection("TP_G_0074", "Supported Formats", 0);
		WebElement elem = null;
		elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("BWF Audio");
		TLM.accessTLM().addReport("[Validation 2] : BWF Audio (Check) is disable ", 1, "EQ", elem.isSelected()? 1 :0, 0);
		
		/***   Select test plan section  ***/
		Testplan.accessTestplan().selectTestplanSection("MXF");
		/***   Select attribute   ***/
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		elem = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("Frame Layout");
		
		TLM.accessTLM().addReport("[Validation 1] : Frame Layout Check is Disable ",1, "EQ", elem.isSelected()? 0: 1, 1);
		/***  Click on log Tab on 3rd right pane  ***/
		Testplan.accessTestplan().ClickOnLogOrCheckTab("Log");
		elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Frame Layout");
		TLM.accessTLM().addReport("[Validation 1] :Frame Layout Log is Enable ", 1, "EQ", elem.isSelected()? 1 : 0, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0073", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("AS 10 Shim HIGH_HD_2014 (25fps)");
	}
}
