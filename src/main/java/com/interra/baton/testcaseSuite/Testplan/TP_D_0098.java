package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0098 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that while importing if Import and apply tags to Test Plan(s) checkbox is disable and testplan xml is having tag, all"
			                    	+ " available tags should not be applied to testplan. ");
		attributeMap.put("JIRA_ID", " BTN- 26075");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_D_0098");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0098(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0098", 1);
		//Testplan.accessTestplan().importTestplan("TP_D_0097.xml");
		Testplan.accessTestplan().importTestplan("TP_D_0097.xml");
		int flag=0;
		Browser.getBrowserInstance().delay(4);
		// Validate that testplan is imported but not tag
		try
		{
		int tagExist=Testplan.accessTestplan().TagExist("TP_D_0097");
		
		TLM.accessTLM().addReport("Report|Testcase]: Testplan is imported but not tag", 1, "EQ", tagExist, 0);
        }
		catch(Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:"+e.toString(), 1, "EQ", 0, 1);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0098", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0097");
	}
}
