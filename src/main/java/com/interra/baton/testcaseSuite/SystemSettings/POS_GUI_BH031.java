package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH031 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that new settings has been added in Baton System Settings");
		attributeMap.put("JIRA_ID", "BTN-32493");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH031");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH031(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH031", 1);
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
		/** Navigate to section 'Local Downloads on Checker' **/
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Enable Retain downloaded content policy");
		if(elem != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 0);
		}
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file found. ", 1);
		if (!elem.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to reatin download file is enabled. ", 1,
					"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			Browser.getBrowserInstance().delay(3);
		}
		int dropdownEle = SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Retain downloaded files");
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Dropdown is Expanded. ", 1, "EQ", dropdownEle, 1);
		/**Now fetch the value from the dropdown.**/
		ArrayList<String> optionList = new ArrayList<String>();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(null != ele.getAttribute("role") && ele.getAttribute("role").equals("option")) {
				optionList.add(ele.getAttribute("aria-label").trim());
			}
		}
		if(optionList.contains("")) {
			optionList.remove("");
		}
		int flag =0;
		/**Option List values.**/
		if(optionList.contains("All files") && optionList.contains("Files with error(s) or warning(s)")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Dropdown contains both the items mentioned. ", 1, "EQ", flag, 1);
		/** Navigate to textbox to click such that popup appears. **/
		flag =0;
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
//			if (null != ele.getAttribute("class")
//					&& ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")
//					&& ele.getText().contains("Click to select location")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",
//						1);
//				flag =1;
//				break outer;
//			}
//		}
		WebElement localdownload = CommonUtility.getElement("LOCAL_DOWNLOAD_INPUT");
		if(localdownload.isDisplayed()) {
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Textbox is present. ",1, "EQ", flag, 1);

		elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Retain downloaded files");
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file found. ", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH031", 1);
	}
}