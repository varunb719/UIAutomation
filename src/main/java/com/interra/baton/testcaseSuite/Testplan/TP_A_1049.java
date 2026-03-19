package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1049 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check the value of speech content under program loudness in deafult built-in testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1049");
		attributeMap.put("SVN_REVISION", "89559");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1049(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/***  Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1049 ]",1);
		/*** Clicking on  BTN_GETTING_STARTED Tab  ***/
		WebElement wb = TestplanOR.getElement("BTN_GETTING_STARTED");
		TLM.accessTLM().addReport("Clicking on Getting Started Page ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/*** Clicking on Install Test Plan Tab  ***/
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
		/*** Selecting Test Plans  ***/
		String Xpath = "//td[text()='AS 10 Shim HIGH_HD_2014 (25fps)']//preceding::input[1]";
		WebElement wb1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Choosing AS 10 Shim HIGH_HD_2014 (25fps)", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb1), 1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Finish");
		Testplan.accessTestplan().openTestplan("AS 10 Shim HIGH_HD_2014 (25fps)");
		/*** Clicking on Audio Setting in Test Plan  ***/
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Audio settings");
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Program Loudness");
		ElementParser parser =  ElementParser.accessParser().processElementAsForm("SPEECH_CONTENT");
		WebElement element   =   parser.getElementObj();
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", element)){
			if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("20")) {
				flag = 1; 
				break;
			}
		}
		TLM.accessTLM().addReport("[ Validation Point ] : Speech Content is 20 ", 1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1049", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("AS 10 Shim HIGH_HD_2014 (25fps)");
	}
}
