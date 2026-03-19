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
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Validate 'Delete moved files older than' check box by entering values.");
		attributeMap.put("JIRA_ID", "BTN-37862");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH003");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH003(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH003", 1);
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
		Browser.getBrowserInstance().delay(2);
		WebElement element = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Enable Retain downloaded content policy");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", element);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().setCheckBoxUsingJavaScript(element, exc, 1);
		Browser.getBrowserInstance().delay(3);
		/** Navigate to textbox for 'Delete retained files older than' **/
		/**Set Values as per the test case to validate**/
		WebElement inputElem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Delete retained files older than");
		if(inputElem != null) {
			TLM.accessTLM().addReport("Input Element is found. ", 1);
			inputElem.click();
			Browser.getBrowserInstance().delay(3);
			inputElem.clear();
			Browser.getBrowserInstance().delay(3);
			inputElem.sendKeys("101");
			Browser.getBrowserInstance().delay(3);
		} else {
			TLM.accessTLM().addReport("Input Element is NOT found. ", 1, "EQ", 1, 0);
		}
		Browser.getBrowserInstance().delay(3);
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
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Delete retained files older than"));
		int flag = SuiteUtility.accessSuiteUtility().verifyToolTipText("Value must lie between 1 and 100");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User cannot enter more than 100 value in the textbox. ", 1, "EQ", flag, 1);
		/**Set Values as per the test case to validate**/
		inputElem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Delete retained files older than");
		if(inputElem != null) {
			TLM.accessTLM().addReport("Input Element is found. ", 1);
			inputElem.click();
			Browser.getBrowserInstance().delay(3);
			inputElem.clear();
			Browser.getBrowserInstance().delay(3);
			inputElem.sendKeys("0");
			Browser.getBrowserInstance().delay(3);
		} else {
			TLM.accessTLM().addReport("Input Element is NOT found. ", 1, "EQ", 1, 0);
		}
		Browser.getBrowserInstance().delay(3);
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
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Delete retained files older than"));
		flag = SuiteUtility.accessSuiteUtility().verifyToolTipText("Value must lie between 1 and 100");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User cannot enter less than 0 value in the textbox. ", 1, "EQ", flag, 1);
		/**Set Values as per the test case to validate**/
//		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Delete retained files older than", "30");
		inputElem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Delete retained files older than");
		if(inputElem != null) {
			TLM.accessTLM().addReport("Input Element is found. ", 1);
			inputElem.click();
			Browser.getBrowserInstance().delay(3);
			inputElem.clear();
			Browser.getBrowserInstance().delay(3);
			inputElem.sendKeys("30");
			Browser.getBrowserInstance().delay(3);
		} else {
			TLM.accessTLM().addReport("Input Element is NOT found. ", 1, "EQ", 1, 0);
		}
		Browser.getBrowserInstance().delay(3);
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
		/**Verify that the value is retained on Save operation.**/
		WebElement elem = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Delete retained files older than");
		String value = null;
		if(elem != null) {
			value = elem.getAttribute("value").trim();
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is retained after save operation is performed. ", 1, "EQ", value.contains("30")?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH003", 1);
	}
}