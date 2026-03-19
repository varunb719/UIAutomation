package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O043 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int HTTP;
	int TCP;
	int UDP;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 'Alert edit window' Pop-up gets closed on pressing 'Esc' key.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O043");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O043(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O043", 1);
		/** Get mail details. */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		/** Clean mail in queue. */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/** Initialize Listener. */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/** Create a alert. */
		String page = "Task Alerts";
		HashMap<String, String> alertInfo = new HashMap<String, String>();
		alertInfo.put("Name", "Alert_040");
		alertInfo.put("When", "Task is Completed");
		alertInfo.put("Send a TCP Message", "ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message", "ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message", "ON,http://" + Localchecker + ":" + "8088");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		Browser.getBrowserInstance().delay(4);
		/** Navigate to Alerts Page and Select the above created Alert. **/
		Alerts.accessAlerts().gotoAlertsPage();
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport("[ REPORT | Testcase ] :  Clicked on checkbox of Created Alert.", 1, "EQ", WebUtility
				.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Alert_040")),
				1);
		/** Click on Delete Button. **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.isEnabled() && elem.getText().equals("Delete")) {
				TLM.accessTLM().addReport("[ REPORT | Testcase ] :  Clicked on Delete Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/** Verify that Delete Popup appears. **/
		WebElement deletePopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		int flag = 0;
		if (deletePopup != null) {
			flag++;
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Delete Popup has been opened successfully!!.", 1, "EQ",
				flag, 1);
		/** Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(2);

		/** Check for Delete Pop-Up again. **/

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Help Popup has been close successfully after pressing < ESC key > !!.", 1,
				"EQ", (null == CommonUtility.getDisplayedElement("BATON_POPUP") ? 1 : 0), 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_O043", 1);
		/** Delete Alerts. */
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}