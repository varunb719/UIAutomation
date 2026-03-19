package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.ArrayList;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0080 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the details for the tag created by a user are visible to a unicode named user with planner and viewer rights.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_D_0080");
		attributeMap.put("SVN_REVISION", "79867");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0080(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	ArrayList<String> tagname = new ArrayList<String>();

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0080", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Create unicode named planner
		usermap = new TreeMap<String, String>();
		usermap.put("Name *", "뮻호뮻호");
		usermap.put("Login ID *", "1586");
		usermap.put("Password *", "뮻호뮻호");
		usermap.put("Confirm Password *", "뮻호뮻호");
		Accounts.accessAccounts().registerUser(usermap, 1);
		// Change role to planner
		HashMap<String, String> LoginID2 = new HashMap<String, String>();
		LoginID2.put("Login ID", "1586");
		HashMap<String, String> Role = new HashMap<String, String>();
		Role.put("Test Plans Manager", "yes");
		HashMap<String, HashMap<String, String>> data = new HashMap<String, HashMap<String, String>>();
		data.put("Roles", Role);
		data.put("Login ID", LoginID2);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		// Tag details
		tagdetail.put("testtag_admin", "for audio");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		tagname.add("testtag_admin");
		Home.accessHome().batonLogout(1);
		// Login as unicode named user with planner rights
		Home.accessHome().batonLogin("1586", "뮻호뮻호", 1);
		// Click manage tags icon
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		WebElement wbobj = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wbobj)) {
			if (elem.getAttribute("title").contains("Manage Tags")) {
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/** Validate the tag *///
		int flag = 0;
		WebElement obj = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", obj)) {
			if (elename.getText().trim().equals("testtag_admin")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elename).perform();
				Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				if (tooltip.contains("Created by: admin")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("Report: Tooltip message validated", 1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0080", 1);
		Testplan.accessTestplan().deleteTag(tagname);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String[] account = { "뮻호뮻호" };
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
	}
}
