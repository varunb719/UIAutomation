package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH042 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that only local and shared location should be displayed on entering location in Retain downloaded files setting.");
		attributeMap.put("JIRA_ID", "BTN-32493");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH042");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH042(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH042", 1);
		/**Register a local location (lets say D:)**/
		Navigator.navigateTo("SETUP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "LocalLocation");
		map.put("Location *", "D:");
		if (ContentLoc.accessContentLoc().isContentLocationExists("D:"+ " on " + hostname, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("san", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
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
					if (ele.getText().contains("4.90") || ele.getText().contains("D:")) {
						correctLoc++;
					}
					if (ele.getText().contains("ftp")) {
						incorrectLoc++;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Location Count : "+ correctLoc, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Incorrect Location Count : "+ incorrectLoc, 1);
		/*** Validate the Locations appeared on the popup. **/
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Shared and SAN Locations are appearing on the popup. ",
				1, "EQ", (correctLoc >=2 && incorrectLoc == 0) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH042", 1);
		/***Navigate to SETUP and delete the Content Location further.**/
		Navigator.navigateTo("SETUP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		String[] contentLocArr = {"D:"+ File.separator+" on " + hostname};
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
}