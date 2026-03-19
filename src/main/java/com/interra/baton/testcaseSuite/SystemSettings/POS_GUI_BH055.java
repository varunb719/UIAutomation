package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;
import java.util.Vector;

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

public class POS_GUI_BH055 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "User can slect the custom location only on local SAN and shared location for both successful and erroneous files.");
		attributeMap.put("JIRA_ID", "BTN-34963");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH055");
		attributeMap.put("SVN_REVISION", "95667");
	}

	public POS_GUI_BH055(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH055", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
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
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Retain downloaded files");
		if(chkbox != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 0);
		}
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", chkbox);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file found. ", 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file is Clicked. ", 1,"EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file is Clicked ONCE AGAIN. ", 1,"EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(3);
		}
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Retain downloaded files");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Files with error(s) or warning(s)");
		Browser.getBrowserInstance().delay(3);
		/** Navigate to textbox to click such that popup appears. **/
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if (null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",1);
				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
					if (el.isDisplayed() && el.getTagName().equals("input") && el.getAttribute("class").contains("dijitReset dijitInputInner")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(el), 1);
						Browser.getBrowserInstance().delay(4);
						break outer;
					}
				}
			}
		}
		/*** Validate that the popup appears. **/
		int ftplocation =0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup doesnot appear to select the  location. ", 1,
					"EQ", 1, 0);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			/**Validate if FTP location is present on popup.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTreeLabel")) {
					if(elem.getText().contains("ftp")){
						ftplocation++;
					}
				}
			}
			/**Click on Cancel Button.**/
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").contains("Cancel")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Cancel Button on popup. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : FTP Location is not present for Files with error(s) or warning(s) option in dropdown", 1, "EQ", ftplocation, 0);
		/***Now verify the same for All Files option in dropdown.**/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Retain downloaded files");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("All files");
		Browser.getBrowserInstance().delay(3);
		/** Navigate to textbox to click such that popup appears. **/
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if (null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",1);
				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
					if (el.isDisplayed() && el.getTagName().equals("input") && el.getAttribute("class").contains("dijitReset dijitInputInner")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(el), 1);
						Browser.getBrowserInstance().delay(4);
						break outer;
					}
				}
			}
		}
		/*** Validate that the popup appears. **/
		ftplocation =0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup doesnot appear to select the  location. ", 1,
					"EQ", 1, 0);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			/**Validate if FTP location is present on popup.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTreeLabel")) {
					if(elem.getText().contains("ftp")){
						ftplocation++;
					}
				}
			}
			/**Click on Cancel Button.**/
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").contains("Cancel")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Cancel Button on popup. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : FTP Location is not present for All files option in dropdown", 1, "EQ", ftplocation, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH055", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
	}
}