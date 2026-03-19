package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_O068 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that layout and info of 'About' dialog box is consistent over all users");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O068");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_O068(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O068", 1);

		Home.accessHome().batonLogin("admin", "admin", 1);

		String array[] = new String[] { "admin", "planner", "user" };

		for (String str : array) {
			try {
				Home.accessHome().batonLogout(1);
				;
			} catch (Exception e) {
				System.out.println("Alreay baton is logout");
			}
			Browser.getBrowserInstance().delay(3);
			try {
				Home.accessHome().batonLogin(str, str, 1);
			} catch (Exception e) {
				System.out.println("Alreay baton is logout");
			}
			Browser.getBrowserInstance().delay(3);

			Map<String, String> map = Home.accessHome().getBatonInfo();
			
			WebUtility.accessWebUtility().refreshBrowser();

			int flag = 0;
			
			for (String key : map.keySet()) {
				
				if (key.contains("Total No. of Checker Servers")) {
					flag++;
				}
				if (key.contains("Edition")) {
					flag++;
				}
				if (key.contains("Total No. of cores")) {
					flag++;
				}
				if (key.contains("Version")) {
					flag++;
				}
			}

			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_O068 ] : Information successfully found in the About dialog  for " + str + "......", 1, "EQ", flag, 4);

		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O068", 1);
	}
}