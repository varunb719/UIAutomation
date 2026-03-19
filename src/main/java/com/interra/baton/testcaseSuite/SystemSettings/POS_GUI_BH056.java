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
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH056 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Retain setting with file type 'all', cannot be clubbed with any other retain download setting.");
		attributeMap.put("JIRA_ID", "BTN-34963");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH056");
		attributeMap.put("SVN_REVISION", "95667");
	}

	public POS_GUI_BH056(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH056", 1);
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
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("All files");
		Browser.getBrowserInstance().delay(3);
		/**Validate if '+' icon is displayed. **/
		int displayed =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("wbPlusIcon")) {
				TLM.accessTLM().addReport("[Report | executeTestcase] : Plus icon found on page.", 1);
				if(elem.isDisplayed()){
					displayed ++;
				}
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : '+' icon is not displayed when 'Add Files' option is selected in dropdown. ", 1,"EQ", displayed, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH056", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
	}
}