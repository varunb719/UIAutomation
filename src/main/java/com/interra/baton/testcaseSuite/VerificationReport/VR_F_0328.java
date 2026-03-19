package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.VerificationReportOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0328 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_F_0328 : Verify that review session times are added at 'Audit Trail' | Review Sessions when the review is done by any user having special characters.>");
		attributeMap.put("JIRA_ID", "BTN-31884");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0328");
		attributeMap.put("SVN_REVISION", "73563");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0328(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0328", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		/**
		 * Schedule a File.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to get completed.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Create a new user with admin rights.
		 */
		usermap= new TreeMap<String, String>();
		usermap.put("Name *", "user@#$%");
		usermap.put("Login ID *", "user@#$%");
		usermap.put("Password *", "user");
		usermap.put("Confirm Password *", "user");
		Accounts.accessAccounts().registerUser(usermap, 1);
		/** Edit user property. */
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "user@#$%");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("System Administrator", "yes");
		Roles.put("Test Plans Manager", "yes");
		Roles.put("User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Roles);
		data.put("Login ID", LoginID);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		Navigator.navigateTo("TASKS");
		/** Logout */
		Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("user@#$%","user",1);
		/**
		 * Click on File to open VR.
		 */
		String parentwindow = objBrowser.getDriverInstance().getWindowHandle();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink")
					&& elem.getText().equals("10 minutes.mxf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on File name to open VR.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Switch to Other Window handle.
		 */
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Start Review.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getText() && elem.getText().trim().equals("Start Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start Review. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select The Detailed Report Template by Clicking on the gear icon on the top right.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("reportViewSettings") && elem.getAttribute("title").equals("Configure Report Display")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Gear Icon for setting report Template.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select the Template on the popup that appears.
		 */
		WebElement reportPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", reportPopup)) {
			if(elem.getText().equals("Detailed Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Detailed Report Template. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on SAVE Button on Popup.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", reportPopup)) {
			if(null != elem.getAttribute("value") && elem.getAttribute("value").equals("Save") && elem.getAttribute("data-dojo-attach-point").equals("submitBtn")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Errors.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
//				ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
//			if (null != elem.getText() && elem.getText().trim().equals("Errors")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Errors Tab. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		WebElement error = VerificationReportOR.getElement("Error_Tab");
		WebUtility.accessWebUtility().clickElement(error);
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on to comment on error.
		 */
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("synopsis")
					&& elem.getText().contains("Picture Data was found to be incomplete")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Synopsis to open popup. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				WebElement innerpopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				if (innerpopup == null) {
					TLM.accessTLM().addReport(
							"[MESS | executeTestcase] : Popup could not be found. Error could not be ignored. Hence, test case execution stopped.",
							1);
					return;
				}
				for (WebElement ele : ElementParser.accessParser().getListOfElements("div", innerpopup)) {
					if (null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("commentsPane") && ele.getText().contains("Comments")) {
						TLM.accessTLM().addReport(
								"[REPORT | executeTestcase] : Clicked on Comments on Conformance Error Popup.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
						break;
					}
				}
				/*******************************************************************************************************/
				/** Switch to iFrame to enter comment. */
				for (WebElement ele : ElementParser.accessParser().getListOfElements("iframe",innerpopup)){
					try{
						if(ele.getAttribute("class").equals("dijitEditorIFrame")){
							this.objBrowser.getDriverInstance().switchTo().frame(ele);
						}
					}catch(Exception e){}
				}
				for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", 
						ElementParser.accessParser().processElementAsForm("IFRAME").getElementObj())){
					if (null != ELEM.getAttribute("id") && ELEM.getAttribute("id").equals("dijitEditorBody")) {
						TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Node level comment has been entered into the textbox ....... ",1,"EQ", 
								WebUtility.accessWebUtility().setElementText(ELEM, "Testing Comment for VR_F_0329"),1);
						break;
					}
				}
				/** Switch back to Top Window. */
				Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
				innerpopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				for (WebElement ele : ElementParser.accessParser().getListOfElements("a", innerpopup)) {
//					if(null != ele.getAttribute("class") && ele.getAttribute("class").contains("formButton") && ele.getText().equals("Submit")) {
						if(null != ele.getAttribute("class") && ele.getAttribute("class").contains("formTableBtnEnabled") && ele.getText().equals("Submit")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Submit on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Finish Review.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getText() && elem.getText().trim().equals("Finish Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Finish Review. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * If popup exists, then click OK.
		 */
		WebElement popup = null;
		for(WebElement el : CommonUtility.getListOfElements("BATON_POPUP"))
		{	
			if(el.isDisplayed())
			{	popup = el;
				break;
			}
		}
		if (popup != null) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if (null != elem.getAttribute("type") && elem.getAttribute("type").equals("button")
						&& elem.getAttribute("value").equals("OK")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on Popup. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Get the details from tabular format.
		 */
		HashMap<String, HashMap<String, String>> validate = VerificationReport.accessVerificationReport().getReviewSessions("All");
		System.out.println(validate);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry is present for new user.", 1, "EQ", validate.size(), 1);
		String Duration1 = validate.get("1").get("Duration");
		String User = validate.get("1").get("User");
		String StartTime = validate.get("1").get("Start Time");
		int flag = 0;
		if (Duration1 != null && User != null && StartTime != null) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Name of user, Start Time and Duration is getting displayed.", 1, "EQ",
				flag, 1);
		/**
		 * Switch back to parent window
		 */
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0328.", 1);
		/**
		 * Delete the created user.
		 */
		/** Logout */
		Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("admin","admin",1);
		String[] account = { usermap.get("Name *") };
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Return substring containing all characters before a string.
	 * 
	 * @param value : complete value of String that needs to be broken.
	 * @return
	 */
	public static int totalSeconds(String value) {
		int minstosec = 0;
		int seconds = 0;
		if (value.contains("min")) {
			int posA = value.indexOf("min");
			if (posA == -1) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Mins are not Present", 1);
			}
			minstosec = Integer.parseInt((value.substring(0, posA)).trim());
			seconds = Integer
					.parseInt((value.substring(value.lastIndexOf("min") + 3, value.indexOf("seconds"))).trim());
			return (minstosec * 60) + seconds;
		}
		seconds = Integer.parseInt((value.substring(0, value.indexOf("seconds"))).trim());
		return seconds;
	}
}
