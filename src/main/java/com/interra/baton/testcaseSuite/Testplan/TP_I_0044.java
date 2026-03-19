package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0044 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Checking the restrictions taken for new color bar type values when an old version testplan is imported "
				+ "The new labels are found in the Test plan UI, when and older version testplan is imported");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0044, TP_I_0045");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_I_0044(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_I_0044", 1);
		int flag =0;
		int result =0;
		
		Testplan.accessTestplan().importTestplan("TP_J_0155_Baton_6_5.xml");
		TestplanNew.accessTestplanNew().openTestplan("TP_J_0155_Baton_6_5");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Color Bars");
		Browser.getBrowserInstance().delay(1);
		
		WebElement dropdown = TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("Type");
		ArrayList<String> values = new ArrayList<String>();
		
		values.add("HDTV(RP 219-2002 / ARIB STD-B28)");
		values.add("SDTV(RP 219-2002 / ARIB STD-B28)");		
				
		
		flag = SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(dropdown, values);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		try{
		CommonUtility.getElement("TOAST_CONTENTS").click();
		}catch(Exception e){}
		
		TLM.accessTLM().addReport("TP_I_0044 Verified restrictions taken for new color bar type values when an old version testplan is imported  ", 1, "EQ", flag,1);
		flag =0;
	
	//45
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		TestplanNew.accessTestplanNew().setLogForFeature("Color Information");
		TestplanNew.accessTestplanNew().setCheckForFeature("Color Information");

		dropdown = TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("Transfer Characteristics");
		
		values.clear();
		values.add("SMPTE ST 2084/ITU-R BT.2100(PQ)");
		values.add("ARIB STD-B67/ITU-R BT.2100(HLG)");
		
		Browser.getBrowserInstance().delay(2);
		flag = SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(dropdown, values);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		TLM.accessTLM().addReport("TP_I_0045 Verified restrictions taken for new color Information values when an old version testplan is imported  ", 1, "EQ", flag,1);
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0044.",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0155_Baton_6_5");
	}
}
