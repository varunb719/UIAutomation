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

public class POS_GUI_BH025 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that an Error should come up on entering value “0” in Level Of the Field “Show N-path components for File Path in Task grid.”");
		attributeMap.put("JIRA_ID", "BTN-33595");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH025");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH025(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH025", 1);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Click on Edit Button **/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/** Navigate to textbox for 'Delete retained files older than' **/
		/**Set Values as per the test case to validate**/
		WebElement checkboxElement = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show N-path components for File Path in Task grid");
		if(checkboxElement != null && !checkboxElement.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Enabled the checkbox for 'Show N-path components for File Path in Task grid'  ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkboxElement), 1);
			Browser.getBrowserInstance().delay(3);
			if(!checkboxElement.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : ONCE AGAIN  Enabled the checkbox for 'Show N-path components for File Path in Task grid'  ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkboxElement), 1);
				Browser.getBrowserInstance().delay(3);
			}
		}
		/**Navigate to the text box after the 'Show N-path components for File Path in Task grid'**/
		Browser.getBrowserInstance().delay(4);
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Show N-path components for File Path in Task grid", "0",2);
		Browser.getBrowserInstance().delay(3);
		int flag =0;
		/**Click on Save Button.**/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
		flag = SuiteUtility.accessSuiteUtility().verifyToolTipText("Value should be an integer more than or equal to 1");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct message is shown when entered '0' value in the textbox. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH025", 1);
	}
}