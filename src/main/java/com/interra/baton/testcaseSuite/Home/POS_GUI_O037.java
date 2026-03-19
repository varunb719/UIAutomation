package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that 'Delete' Pop-up gets closed on pressing 'Esc' key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O037");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O037(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O037", 1);

		Testplan.accessTestplan().gotoTestplanPage();
		
		//To get the tags popup.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabel(form, "Video Test Plan", "CheckBox", "ON", "Backward");

		Testplan.accessTestplan().selectBasicAction("Delete");			
		
		Browser.getBrowserInstance().delay(2);
		
		int flag = 0;
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", webelementpop)){
			if(elm.getText().contains("Are you sure that you want to delete 1 Test Plan(s) permanently?")){
				flag = 1;
				break;
			}
		}

		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(10);

		TLM.accessTLM().addReport("[ Report | TestCase ] : Escape button successfully closes the popup button for delete Testplan and proper text found for the delete Testplan ...",
				1, "EQ", (null == ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj() && flag == 1 ) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_O037", 1);
	}
}