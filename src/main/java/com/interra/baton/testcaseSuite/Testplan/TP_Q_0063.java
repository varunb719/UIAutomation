
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0063 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that “Rotation count for Rotating Creatives” should be inherit state if user create a testplan."
				+ "Verify that error message occur on saving negative and decimal value for Rotation count for Rotating Creatives.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0063, TP_Q_0064");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0063(Browser browser) {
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
	
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0063", 1);
		int flag =0;
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("VAST settings");
	
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Rotation count for Rotating Creatives");
		
		WebElement elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Rotation count for Rotating Creatives");
		WebUtilityNew.accessWebUtilityNew().setElementText(elem, "0");

		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(2);
		
		String popuptext = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(popuptext.contains("RotationCount must not be less than 1"))
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0063 : VERIFICATION OF ERROR MESSAGE ON ENTERING 0 IN ROTATION COUNT FOR ROTATING CREATIVES.", 1, "EQ", flag, 1);		
		flag =0;
		
		//TP_Q_0064 starts here
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Rotation count for Rotating Creatives");
			WebUtilityNew.accessWebUtilityNew().setElementText(elem, "1.5");
			
		TestplanNew.accessTestplanNew().clickOnSaveChanges();	
		Browser.getBrowserInstance().delay(2);
		popuptext = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(popuptext.contains("1.5 is not a valid integer"))
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0063 : VERIFICATION OF ERROR MESSAGE ON ENTERING 1.5 IN ROTATION COUNT FOR ROTATING CREATIVES.", 1, "EQ", flag, 1);
		flag =0;
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Rotation count for Rotating Creatives");
			WebUtilityNew.accessWebUtilityNew().setElementText(elem, "-7");
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(2);
		popuptext = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(popuptext.contains("RotationCount must not be less than 1"))
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0063 : VERIFICATION OF ERROR MESSAGE ON ENTERING -7 IN ROTATION COUNT FOR ROTATING CREATIVES.", 1, "EQ", flag, 1);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0063", 1);
	}
}
