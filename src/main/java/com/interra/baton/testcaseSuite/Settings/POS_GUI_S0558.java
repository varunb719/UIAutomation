package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0558 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Warning message should  be displayed if there are not tasks to clean and user initiates Task Cleanup.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0558");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0558 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0558 ...", 1);

		Others.accessOthers().gotoOthers();
		
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/TaskCleanupPolicy");
		WebElement edit = CommonUtility.getElement("EDIT_BUTTON");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(edit);
		Browser.getBrowserInstance().delay(5);

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", form)){
			if( null != elm.getAttribute("id") && elm.getAttribute("id").contains("arrowBtnDom")){
				elm.click();
				break;
			}
		}
		
		//To click on the task clean up.
		for(WebElement elm : ElementParser.accessParser().getListOfElements("a", form)){
			if(elm.getText().contains("Task Cleanup")){
				elm.click();
				break;
			}
		}
		
		String toaster = SuiteUtility.accessSuiteUtility().getMultipleToastContents();

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Proper warning found if there are no tasks to clean  ... ",
				1, "EQ", (toaster.contains("Task Cleanup has been initiated.")) ? 1: 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0558.", 1);
		
	}
}