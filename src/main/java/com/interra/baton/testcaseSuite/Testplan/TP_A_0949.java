
package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

 

public class TP_A_0949 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that â€œmsecâ€� should not be allowed more than 999 in all testplans.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0949");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0949(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0949", 1);
		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0949");

		Testplan.accessTestplan().openTestplan("TP_A_0949");
		
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		
		WebElement col = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(col, "Blockiness", "CheckBox", "ON", "Forward", 1);
		
		
		WebElement rp = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(rp, "persists", "DropDown", "hh:mm:ss:msec", "Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(rp, "persists", "Edit", "1:26:23:3655", "Forward", 1);
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
				
		WebElement we = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		String content = we.getText();
		flag = 0;
		System.out.println(content);
		if(content.contains("Invalid criteria specified for Blockiness > persists. Error: 1:26:23:3655 is not a valid duration"))
		{
			flag =1;
		}
	
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ERROR MESSAGE VERIFIED IN THE POPUP. ", 1, "EQ", flag, 1);
	
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("title")!= null && elem.getAttribute("title").equals("Cancel"))
			{	WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		
		rp = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(rp, "persists", "DropDown", "hh:mm:ss:msec", "Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(rp, "persists", "Edit", "1:26:23:365", "Forward", 1);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0949", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0949");
		
	}
}
