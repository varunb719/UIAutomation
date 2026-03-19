package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH038 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Warning should be displayed if location is not provided and check is enable in 'Retain downloaded files:'");
		attributeMap.put("JIRA_ID", "BTN-32493");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH038");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH038(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH038", 1);
		/** Navigate to Baton System Settings under Setup **/
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/** Navigate to textbox for 'Delete retained files older than' **/
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Enable Retain downloaded content policy");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().setCheckBoxUsingJavaScript(elem, exc, 1);
		
		/** Navigate to textbox to click such that popup appears. **/
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
//			if (null != ele.getAttribute("class")
//					&& ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")
//					&& ele.getText().contains("Click to select location")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",
//						1);
//				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
//					if (el.isDisplayed() && el.getTagName().equals("input")
//							&& el.getAttribute("class").contains("dijitReset dijitInputInner")) {
//						TLM.accessTLM().addReport(
//								"[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",
//								WebUtility.accessWebUtility().clickElement(el), 1);
//						Browser.getBrowserInstance().delay(4);
//						break outer;
//					}
//				}
//			}
//		}
		WebElement localdownload = CommonUtility.getElement("LOCAL_DOWNLOAD_INPUT");
		WebUtility.accessWebUtility().clickElement(localdownload);
		Browser.getBrowserInstance().delay(5);
		int warning =0;
		for (WebElement ele : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			System.out.println(ele.getAttribute("value"));
			if(null != ele.getAttribute("value") && ele.getAttribute("value").contains("Χ ") && ele.isDisplayed()) {
				warning =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Warning symbol is displayed when location is not entered. ", 1, "EQ", warning, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH038", 1);
	}
}