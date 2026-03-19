package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J332 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Auto QC result column is present by default in 'Tasks in Progress'");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J332");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J332(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J332.", 1);

		// To check in the tasks in progress page.
		//MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		Navigator.navigateTo("Tasks in Progress");
		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			list.add(elem.getText());
		}
		
		//To move up or down the column header.
		ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wbc = ConfigureColumnButton.getElementObj();
		for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
			if(e.getAttribute("title").contains(SuiteUtility.accessSuiteUtility().getValue("Configure Columns"))){
				TLM.accessTLM().addReport(" Clicked on configure button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(2);
		WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		outer : for(WebElement elm : ElementParser.accessParser().getListOfElements("li", popupelem)){
			if(elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Auto QC Result"))){
				for(WebElement elem : ElementParser.accessParser().getListOfElements("img", elm)){
					if(elem.getAttribute("class").contains("icon_move_top")){
						elem.click();
						break outer;
					}
				}
			}
		}
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("apply");
//		WebUtility.accessWebUtility().selectPopupFormButton(popupelem, "apply");

		
		//To get the heading.
		List<String> list1 = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			list1.add(elem.getText());
		}
				
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J332 ] : Position of Auto QC Result successfully found to be correct  ...........",
				1, "EQ", (list.indexOf(SuiteUtility.accessSuiteUtility().getValue("Auto QC Result")) != list1.indexOf(SuiteUtility.accessSuiteUtility().getValue("Auto QC Result"))) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J332", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}