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

public class TP_I_0046 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on import in another Baton MXF testplan, Quick time Video format should be created.");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_I_0046");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_I_0046(Browser browser) {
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
		
		Testplan.accessTestplan().importTestplan("TP_I_0046.xml");
		TestplanNew.accessTestplanNew().openTestplan("TP_I_0046");
		TestplanNew.accessTestplanNew().selectTestplanSection("QuickTime Video");
		
		TLM.accessTLM().addReport("If the testplan section was opened succesfully then QuickTimeFormat is available.  ", 1);
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0044.",1); 
//		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0155_Baton_6_5");
	}
}
