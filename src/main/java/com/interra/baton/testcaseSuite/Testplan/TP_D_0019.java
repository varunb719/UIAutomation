package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0019 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("scenario", "Verify that user cannot create a tag if user log through user credentials");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0019");
		attributeMap.put("SVN_REVISION", "79867");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0019(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_D_0019 ", 1);
		// Login as user
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		ElementParser elem1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		// Validate user cannot create tag
		WebElement taglist = elem1.getElementObj();
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: User cannot create a tag on logging in with user credentials", 1,
				"EQ", flag, 0);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0019", 1);
	}
}
