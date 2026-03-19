package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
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

public class TP_P_0023 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 'Audit Logs' tab should not be available for User/Viewer login");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_P_0023");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_P_0023(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_P_0023", 1);
		int flag =1;

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Navigator.navigateTo("Test Plans");
		
		
		String xpath ="//a[@name='Audit Logs']";
		
		TLM.accessTLM().addReport("Verification of tab Audit Logs not being visible to User ", 1, "EQ", objBrowser.getDriverInstance().findElements(By.xpath(xpath)).size(),0);
		flag=1;
		
		//viewer validation
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("viewer", "viewer", 1);
		flag = Navigator.navigateTo("Test Plans");
		
		TLM.accessTLM().addReport("Verification of tab Audit Logs not being visible to Viewer ", 1, "EQ", objBrowser.getDriverInstance().findElements(By.xpath(xpath)).size(),0);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		Home.accessHome().batonLogin("admin", "admin", 1);
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_P_0023.",1); 

	}
}
