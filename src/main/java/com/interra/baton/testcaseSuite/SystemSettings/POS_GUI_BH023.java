package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH023 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a new check “Show N-path components for File Path in Task grid” has been added in Baton System Settings > Task Manager Settings.");
		attributeMap.put("JIRA_ID", "BTN-33595");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH023");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH023(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH023", 1);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Click on Edit Button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.getText().trim().equals("Edit")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/** Navigate to textbox for 'Delete retained files older than' **/
		/**Set Values as per the test case to validate**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", 
				ElementParser.accessParser().processElementAsForm("TASKMANAGERSETTINGS").getElementObj())) {
			if(elem != null && elem.getText().contains("Show N-path components for File Path in Task grid")) {
				flag = 1;
				break;
			}
		}
		WebElement checkboxElement = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show N-path components for File Path in Task grid");
		if(checkboxElement != null) {
			flag ++;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : A  new check “Show N-path components for File Path in Task grid” has been added in Baton System Settings > Task Manager Settings.", 1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH023", 1);
	}
}