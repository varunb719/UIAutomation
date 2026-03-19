package com.interra.baton.testcaseSuite.Home;

import java.util.Calendar;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_O90 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that copyright year in Baton login page is proper");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O90");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_O90(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O90", 1);

		try {
			Home.accessHome().batonLogout(1);

		} catch (Exception e) {
			System.out.println("Alreay baton is logout");
		}

		String text = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//div[@id = 'footer_of_login']")).getText();

		System.out.println("TEXT IS :: " + text);

		Calendar now = Calendar.getInstance(); // Gets the current date and time
		int y = now.get(Calendar.YEAR);
		String year = "" + y;

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : copyright year in Baton login page is proper ......", 1,
				"EQ", text.contains(year) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O090", 1);
		
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}

	}
}