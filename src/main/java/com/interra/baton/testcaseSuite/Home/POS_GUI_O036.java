package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that 'Tag' Pop-up gets closed on pressing 'Esc' key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O036");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O036(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O036", 1);

		Testplan.accessTestplan().gotoTestplanPage();
		
		//To get the tags popup.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", form)){
			if(elm.getAttribute("title").endsWith("Manage Tags")){
				elm.click();
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(2);
		
		int flag = 0;
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", webelementpop)){
			if(elm.getText().contains("Manage Tags")){
				flag = 1;
				break;
			}
		}

		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(10);

		TLM.accessTLM().addReport("[ Report | TestCase ] : Escape button successfully closes the popup button for manage tags and proper text found for the manage tags ...",
				1, "EQ", (null == ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj() && flag == 1 ) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_O036", 1);
	}
}