package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0641 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that database is available under Baton services.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0641");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_S0641 (Browser browser) {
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

		// POS_GUI_S0642, and POS_GUI_S0643 has to be merged
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0641", 1);

		//To go to the databases.
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Baton Services")) {
				TLM.accessTLM().addReport(" Clicking done on the " + elem.getText().trim() + "..... ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().equalsIgnoreCase("Databases")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		//To get the info.
		int flag = 0;
		int flag1 = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
			if (elm.getText().contains("Baton Database") && elm.getText().contains("connected")) {
				flag= 1;
			}
			}
		
		TLM.accessTLM().addReport("[ Report | TestCase ] : All the information successfully found to be correct ...",
				1, "EQ", (flag == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_S0641", 1);
	}
}