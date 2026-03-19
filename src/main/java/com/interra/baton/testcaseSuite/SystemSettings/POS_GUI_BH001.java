package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that User can slect the custom location only on local SAN and shared location.");
		attributeMap.put("JIRA_ID", "BTN-32927");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH001");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH001(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH001", 1);
		/** Navigate to Baton System Settings under Setup **/
		TreeMap<String, String> contentLoc = new TreeMap<>();
		contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "SAN X");
		contentLoc.put("Location *", new File(SuiteUtility.accessSuiteUtility().getXSANaddress()).toString());

		RestApiCaller.accessRestApiCaller().registerContentLocation("SAN", contentLoc, tokenID);
		
		
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/*** Enable checkbox corresponding to 'Enable Retain downloaded content policy'  ***/
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Enable Retain downloaded content policy");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().setCheckBoxUsingJavaScript(elem, exc, 1);
		
		/** Navigate to textbox to click such that popup appears. **/
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if (null != ele.getAttribute("class")
					&& ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")
					&& ele.getText().contains("Click to select location")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",
						1);
				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
					if (el.isDisplayed() && el.getTagName().equals("input")
							&& el.getAttribute("class").contains("dijitReset dijitInputInner")) {
						TLM.accessTLM().addReport(
								"[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el), 1);
						Browser.getBrowserInstance().delay(4);
						break outer;
					}
				}
			}
		}

		/*** Validate that the popup appears. **/
		int correctLoc = 0;
		int incorrectLoc = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup doesnot appear to select the  location. ", 1,
					"EQ", 1, 0);
			return;
		} else {
			for (WebElement ele : ElementParser.accessParser().getListOfElements("span", popup)) {
				if (ele.isDisplayed() && null != ele.getAttribute("class")
						&& ele.getAttribute("class").contains("dijitTreeLabel")) {
					if (ele.getText().contains(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()) || ele.getText().contains("X:")) {
						correctLoc++;
					}
					if (ele.getText().contains("ftp")) {
						incorrectLoc++;
					}
				}
			}
		}

		/*** Validate the Locations appeared on the popup. **/
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Shared and SAN Locations are appearing on the popup. ",
				1, "EQ", (correctLoc > 0 && incorrectLoc == 0) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH001", 1);
	}
}