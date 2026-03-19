package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I294 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String,String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that unicode user name is being displayed at All Task page if user has aborted the task manually. ");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I294");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public POS_GUI_I294(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I294.", 1);

		User1 = new TreeMap<String, String>();
		User1.put("Name *", "�����");
		User1.put("Login ID *", "POS_GUI_I294");
		User1.put("Password *", "CMmzG^t6HUhw");
		User1.put("Confirm Password *", "CMmzG^t6HUhw");
		Accounts.accessAccounts().registerUser(User1, 1);
		
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "POS_GUI_I294");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Roles);
		data.put("Login ID", LoginID);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		/** To login using planner **/
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("POS_GUI_I294", "CMmzG^t6HUhw", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
		
		
		/** To schedule a file from the local folder **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/Mpeg2TPTStreams/Turner/Nielsen/TBS_20111201-1200_Home Improvement.mpg",
				"Global Test Plan With all check enable", "Normal");

		/** To get the tooltip **/
		String ttip = null;
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		ArrayList<String> task = new ArrayList<String>();
		task.add("TBS_20111201-1200_Home Improvement.mpg");
		MonitorTask.accessMonitorTask().abortTaskInProgress(task); 
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("status_aborted")) {
				Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
				action.moveToElement(elem).build().perform();
				ttip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				System.out.println(ttip);
				break outer;
			}
		}

		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_I294 ] : Files successfully got aborted on user request",
				1, "EQ", (ttip.contains("Aborted on user request.(User: POS_GUI_I294)")) ? 1 : 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I294.", 1);
		/** Delete Task. */
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}

		Browser.getBrowserInstance().delay(3);

		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
		// Delete a user created
		String[] account = { User1.get("Name *") };
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}