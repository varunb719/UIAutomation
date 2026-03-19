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
import com.interra.baton.guiDataBase.TestplanSettingsOR;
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

public class TP_I_0047 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on Import mxf testplan from previous version Quick time video format in available in Supported formats of MXF format.");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0047");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_I_0047(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * ak
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_I_0044", 1);
		int flag =0;
		
		Testplan.accessTestplan().importTestplan("TP_I_0047.xml");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().openTestplan("TP_I_0047");
		
		TestplanNew.accessTestplanNew().testplanSettingsSection("TP_I_0047", "Supported Formats", 0);
		
		if((TestplanSettingsOR.getListOfElements("MXF_FORMAT_CHECK")).size()>0)
			flag=1;
		
		TLM.accessTLM().addReport("Verification of QuickTIme Video being available in imported MXF.", 1, "EQ", flag,1);
		flag =0;
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().setCheckBox((TestplanSettingsOR.getElement("MXF_FORMAT_CHECK")),1);
		
		Browser.getBrowserInstance().delay(1);
//		TLM.accessTLM().addReport("Clicking on button to save the changes in video formats", 1, "EQ", 
//				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("SAVE_SUPPORTEDFORMATS")),1);

		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		Browser.getBrowserInstance().delay(2);
	//	SuiteUtility.accessSuiteUtility().acceptBatonPopup();
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().selectTestplanSection("QuickTime Video");
		TLM.accessTLM().addReport("If the testplan section was opened succesfully then QuickTimeFormat is available.  ", 1);
		
		
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0044.",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0047");
	}
}
