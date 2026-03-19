package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O080 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that �Help� link is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O080");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_O080(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O080", 1);

		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").contains("dropDownHelpButton")) {
				element.click();
				this.objBrowser.objTLM.addReport(" ... Clicked on the Baton Help ... ", 1);
				objBrowser.delay(10);
				break;
			}
		}
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Web Help");
		
		objBrowser.delay(3);

		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		
		objBrowser.delay(5);

		String url1 = objBrowser.getBrowserURL();
		System.out.println(url1);
		WebElement xpath = CommonUtility.getElement("WHAT_NEW");
		WebUtility.accessWebUtility().clickElement(xpath);
				
		String text = objBrowser.getDriverInstance().findElement(By.tagName("h1")).getText();
				
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Help Link is working fine  ......", 1, "EQ", (text.contains("What is New")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O080", 1);
	}
}