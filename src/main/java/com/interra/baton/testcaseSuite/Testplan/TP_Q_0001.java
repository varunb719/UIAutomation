
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the check is added in the VAST specific section template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0001");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0001(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0001", 1);
		int flag =0;

		Navigator.navigateTo("Sections");
		
		flag = TestplanNew.accessTestplanNew().expandSectionTemplate("Format Specific");
		TLM.accessTLM().addReport("Expanding Format Specific ", 1, "EQ", flag, 1);

		flag = TestplanNew.accessTestplanNew().expandSectionTemplate("container");
		TLM.accessTLM().addReport("Expanding container ", 1, "EQ", flag, 1);
		
		
		flag = TestplanNew.accessTestplanNew().openSectionTemplate("VAST");
		TLM.accessTLM().addReport("Expanding container ", 1, "EQ", flag, 1);
		
		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Sample Section");
		Browser.getBrowserInstance().delay(1);
		flag =0;
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[normalize-space(text())='Tracking Element Count']")).size()>0)
		{
			flag =1;
		}
		
		TLM.accessTLM().addReport("VERIFICATION OF THE PRESENCE OF TRACKING ELEMENT COUNT. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		Home.accessHome().batonLogin("admin", "admin", 1);
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0001", 1);
	}
}
