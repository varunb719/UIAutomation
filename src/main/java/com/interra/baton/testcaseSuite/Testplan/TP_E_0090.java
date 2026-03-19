
package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_E_0090 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Test Plan Section should not be presernt when User logs in with Viewer role.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_E_0090");
		attributeMap.put("SVN_REVISION", "77807");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_E_0090(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0090", 1);
		int flag =0;
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		
		Navigator.navigateTo("PLANNER");
		
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.name("Test Plans"));
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(elem);
		objBrowser.delay(2);
		
		if(objBrowser.getDriverInstance().findElements(By.name("Sections")).size()>0)
		{
			flag =1;
		}
		
		TLM.accessTLM().addReport("Section not availability verified for 'User'", 1, "EQ", 0, flag);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0090", 1);
	}
}
