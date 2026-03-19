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

public class TP_G_0086 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","verify that newly added template should also be accessible through planner page");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0086");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_G_0086(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_G_0086", 1);
		/** Click on 'Getting Started tab' */
		Navigator.navigateTo("Test Plans");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("createTestPlanButton");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("BUILT_IN_BUTTON"));

		WebElement el =SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("ABEMA-Original-Contents_QuickTime_HD_Progressive");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		Browser.getBrowserInstance().delay(3);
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
	
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0086 ..... ", 1);
		
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ABEMA-Original-Contents_QuickTime_HD_Progressive", null);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
