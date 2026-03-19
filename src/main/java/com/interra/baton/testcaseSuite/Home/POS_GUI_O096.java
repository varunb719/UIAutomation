package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O096 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that able to add task id in reports naming convention from my preferences.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O96, POS_GUI_O97");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O096(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O096", 1);

		Home.accessHome().clickDropdown("My Preferences");
		WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
//		List<WebElement> list1 = ElementParser.accessParser().getListOfElements("div", batonPopup);
//		for (WebElement wb : list1) {
//			if (null != wb.getAttribute("data-dojo-attach-point")
//					&& wb.getAttribute("data-dojo-attach-point").equals("edit") && wb.getText().contains("Edit")) {
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Edit Button", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(wb), 1);
//				try {
//					wb.click();
//				} catch (Exception e) {
//				}
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
               WebElement edit = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Edit");
               WebUtility.accessWebUtility().clickElement(edit);
		int flag = 0;
		try {
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']//div[@title = 'Insert Task Id']")).click();
			flag = 1;
		}
		catch (Exception e) {

		}
		WebUtility.accessWebUtility().selectPopupFormButton(batonPopup, "Save");

		SuiteUtility.accessSuiteUtility().closeBatonPopup();

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that able to add task id in reports naming convention from my preferences.",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O096", 1);
	}
}
