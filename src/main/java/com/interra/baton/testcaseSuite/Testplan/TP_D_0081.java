package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0081 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if a manually created user is deleted, the tag created by that user shows the details on hovering over the created tag."
				+ "Verify that in PLANNER > Test Plans page any  Newly Created user having planner rights will be able to delete tags created by any other user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0081,TP_D_0061");
		attributeMap.put("SVN_REVISION", "79867");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0081(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0081", 1);
		// Register new user
		usermap = new TreeMap<String, String>();
		usermap.put("Name *", "temp");
		usermap.put("Login ID *", "planner2");
		usermap.put("Password *", "planner2");
		usermap.put("Confirm Password *", "planner2");
		Accounts.accessAccounts().registerUser(usermap, 1);
		// Change role to planner
		HashMap<String, String> LoginID2 = new HashMap<String, String>();
		LoginID2.put("Login ID", "planner2");
		HashMap<String, String> Role = new HashMap<String, String>();
		Role.put("Test Plans Manager", "yes");
		HashMap<String, HashMap<String, String>> data = new HashMap<String, HashMap<String, String>>();
		data.put("Roles", Role);
		data.put("Login ID", LoginID2);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		// Login with new user
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner2", "planner2", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		tagdetail.put("testtag_planner", "for video");
		tagname.add("testtag_planner");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		// Login as admin
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		// Search for tag created by planner2
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbobj = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wbobj)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		wbobj = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Validate tooltip message for tag
		int flag = 0;
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", wbobj)) {
			if (elename.getText().trim().equals("testtag_planner")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elename).perform();
				Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				if (tooltip.contains("Created by: planner2")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("Report: Tooltip message validated", 1, "EQ", flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		// Delete user planner2
		String[] account = { "planner2" };
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);

		// Logout and login as other user
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		// Validate tag is visible
		Testplan.accessTestplan().gotoTestplanPage();
		wbobj = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wbobj)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		wbobj = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag = 0;
		for (WebElement ename : ElementParser.accessParser().getListOfElements("span", wbobj)) {
			if (ename.getText().trim().equals("testtag_planner")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(ename).perform();
				Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				if (tooltip.contains("Created by: planner2")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("Report: Tooltip message validated", 1, "EQ", flag, 1);

		// TP_D_61:   Delete the tag created by a planner user
		wbobj = SuiteUtility.accessSuiteUtility().getBatonPopup();
	tag:	for (WebElement elename : ElementParser.accessParser().getListOfElements("span", wbobj)) {
				if (elename.getText().trim().equals("testtag_planner"))
				{
					elename.click();
					Browser.getBrowserInstance().delay(2);
					for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", wbobj)) {
						if (ele_icon.getAttribute("title").equals("Delete Tags") && ele_icon.isEnabled()) {

							TLM.accessTLM().addReport("Clicked on delete tag successfully", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
	                             Browser.getBrowserInstance().delay(4);
							break tag;
						}
					}
						}
					}
				for ( WebElement elem : ElementParser.accessParser().getListOfElements("input", wbobj)) {
					if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Save")) {
						TLM.accessTLM().addReport("Tags deleted successfully", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
					}
	}
				Browser.getBrowserInstance().delay(3);
				// Validate the tag is deleted
				flag=0;
				WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
				for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
					if (ele.getText().equals("testtag_planner") && ele.isDisplayed()) {
						flag++;
						break;
					}
				}
				TLM.accessTLM().addReport("Report|Testcase]:  tag is deleted successfully from bar", 1, "EQ", flag, 0);
	}	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0081", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
