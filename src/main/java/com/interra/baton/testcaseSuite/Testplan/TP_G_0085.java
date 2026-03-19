package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_G_0085 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a new template is added in built in testplan Templates");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0085");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("JIRA_ID", "BTN-51432");
		
	}

	public TP_G_0085(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_G_0085", 1);
		/** Click on 'Getting Started tab' */
		WebElement wb = TestplanOR.getElement("BTN_GETTING_STARTED");
		TLM.accessTLM().addReport("Clicking on Getting Started Page ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/***  Clicking on Install Test Plan Tab  ***/
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Add Test Plans*");
		/** click on Built In Test Plan */
		wb = TestplanOR.getElement("BUILT_IN_BUTTON");
		TLM.accessTLM().addReport("Clicking on Install Built in Test Plans TAB ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		WebElement el =SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("ABEMA-Original-Contents_QuickTime_HD_Progressive");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		/* check description */
		WebElement elemText = SuiteUtility.accessSuiteUtility().getDivElement("templateDescription");
		int count = 0;
		if(elemText.getText().contains("My Test Plan for QuickTime file format(s)")){
			count = 1;
		}
		WebElement tokenElem = SuiteUtility.accessSuiteUtility().getspanDOJO("templateName").get(0);
        String tokenText = tokenElem.getText().trim();

        Boolean templateDescription  = tokenText.contains("ABEMA-Original-Contents_QuickTime_HD_Progressive");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test plan description is shown in right pane See description of Template Chosen: ABEMA-Original-Contents_QuickTime_HD_Progressive", 1,
				"EQ",(count ==1 && templateDescription == true)?1:0, 1);
		/* Click on Finish */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Finish");
		/** validate TestPlan created or not */
		ArrayList<String> array = new ArrayList<String>();
		array.add("ABEMA-Original-Contents_QuickTime_HD_Progressive");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ABEMA-Original-Contents_QuickTime_HD_ProgressiveTest plan found", 1, "EQ",
				Testplan.accessTestplan().isTestplanExists(array) ? 1 : 0, 1);		

	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0085 ..... ", 1);
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ABEMA-Original-Contents_QuickTime_HD_Progressive", null);
		}catch(Exception e) {
			e.printStackTrace();
		}

}
}
