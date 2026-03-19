package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O071 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the links 'Detailed runtime information' and 'License status and information' are working fine");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O071");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_O071(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O071", 1);

		Home.accessHome().clickDropdown("About");

		WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement elm : ElementParser.accessParser().getListOfElements("a", batonPopup)) {
//			if (elm.getAttribute("href").contains("runtimeInfoTab")) {
			if (elm.getAttribute("href").contains("runtime")) {
				elm.click();
				Browser.getBrowserInstance().delay(20);
				break;
			}
		}

		// Switch to another window.
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		
		
		Browser.getBrowserInstance().delay(1);

		String txt = null;
		for (WebElement element : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//ul[contains(@class,'breadcrumbs')]"))) {
			 txt = element.getText();
			 break;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Detailed runtime Info is working fine. ......", 1, "EQ", (txt.contains("Runtime Information")) ? 1 : 0, 1);
		
		Browser.getBrowserInstance().getDriverInstance().close();
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
//		Home.accessHome().clickDropdown("About");

		batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement elm : ElementParser.accessParser().getListOfElements("a", batonPopup)) {
			if (elm.getAttribute("href").contains("License")) {
				elm.click();
				Browser.getBrowserInstance().delay(20);
				break;
			}
		}

		// Switch to another window.
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);

		String txt1 = null;
		
		for (WebElement element : ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
		  txt1 = element.getText();
		  break;
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : License status link is working fine ......", 1, "EQ", (txt1.contains("License")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O071", 1);
	}
}