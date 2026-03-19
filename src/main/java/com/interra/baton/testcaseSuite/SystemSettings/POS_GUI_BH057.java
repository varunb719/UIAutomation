package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH057 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if the settings are 'successful files' and 'errors and warnings', then they should have different locations.");
		attributeMap.put("JIRA_ID", "BTN-34963");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH057");
		attributeMap.put("SVN_REVISION", "95667");
	}

	public POS_GUI_BH057(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH057", 1);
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
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup doesnot appear to select the  location. ", 1,
					"EQ", 1, 0);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			List <WebElement> eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='"+SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(eleList.size() >= 1) {
				Iterator<WebElement> it = eleList.iterator();
				while(it.hasNext()) {
					WebElement ele = it.next();
					if(ele.isDisplayed() && null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for BatonDump ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
			Browser.getBrowserInstance().delay(3);
			eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='WatchDump']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(eleList.size() >= 1) {
				Iterator<WebElement> it = eleList.iterator();
				while(it.hasNext()) {
					WebElement ele = it.next();
					if(ele.isDisplayed() && null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for WatchDump ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(3);
					}
				}
			}
			/**Click on above create folder label to select that location.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(elem.getText().equals("play_1")) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on play_1 folder.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					if(!elem.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on play_1 folder again. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					}
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			/**Click on OK Button.**/
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").contains("Select")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					break;
				}
			}
		}
		/**Click on + icon**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("wbPlusIcon") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[Report | executeTestcase] : Plus icon found on page.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on another textbox such that the popup appears**/
		int i=0;
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if (null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",1);
				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
					if (i==1 && el.isDisplayed() && el.getTagName().equals("input") && el.getAttribute("class").contains("dijitReset dijitInputInner")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(el), 1);
						Browser.getBrowserInstance().delay(4);
						break outer;
					}
				}
				i++;
			}
		}
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup doesnot appear to select the  location. ", 1,"EQ", 1, 0);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			List <WebElement> eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='"+SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(eleList.size() >= 1) {
				Iterator<WebElement> it = eleList.iterator();
				while(it.hasNext()) {
					WebElement ele = it.next();
					if(ele.isDisplayed() && null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for BatonDump ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
			Browser.getBrowserInstance().delay(3);
			eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='WatchDump']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(eleList.size() >= 1) {
				Iterator<WebElement> it = eleList.iterator();
				while(it.hasNext()) {
					WebElement ele = it.next();
					if(ele.isDisplayed() && null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for WatchDump ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(3);
					}
				}
			}
			/**Click on above create folder label to select that location.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(elem.getText().equals("play_1")) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on play_1 folder.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					if(!elem.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on play_1 folder again. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					}
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			/**Click on OK Button.**/
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").contains("Select")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					break;
				}
			}
		}
		/***Click on Save Button**/
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (ele.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(ele), 1);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(1);
		int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("You cannot select same location for different retain download settings");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Toaster Message received when same location is selected for errorneous files and successful files.", 1, "EQ", toaster, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH057", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
	}
}