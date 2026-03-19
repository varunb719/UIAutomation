package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0064 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user will not be able to add or delete any tags when user log in Baton  with viewer role.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0064");
		attributeMap.put("SVN_REVISION", "79867");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0064(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0064", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("viewer", "viewer", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		int flag = 0;
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		for (WebElement element : ElementParser.accessParser().getListOfElements("input", wbj)) {
			if (element.getAttribute("type") != null && element.getAttribute("type").equals("checkbox")) {
				flag++;
			}
		}
		wbj = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wbj)) {
			if (Elem.getText().trim().equals("Add/ Remove Tags") && Elem.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]:User cannot select testplan to add/remove tags", 1, "EQ", flag, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0064", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
