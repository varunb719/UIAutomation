package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if in older testplan â€œIDRâ€� was selected then â€œIâ€� should be selected after import");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_I_0028");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_I_0028(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_I_0028", 1);
		//Test Case TP_A_0940 code has been added- need to remove its code as the test case has been greyed out

		int flag = 0;
	
		Browser.getBrowserInstance().delay(2);

		Testplan.accessTestplan().importTestplan("TP_I_0028.xml");
		Testplan.accessTestplan().openTestplan("TP_I_0028");
		
		objBrowser.delay(3);
		Testplan.accessTestplan().selectTestplanSection("HEVC Video");

		
		WebElement we = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Picture Coding Type", "CheckBox", "ON", "Forward", 2);
		Testplan.accessTestplan().ClickOnTestPlanCheck("Picture Coding Type");
		
		we = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", we))
		{
			if(elem.getAttribute("value")!= null && elem.getAttribute("value").equals("I") && elem.isSelected())
			{
				flag ++;
				System.out.println("I is Selected");
				break;
			}
		}	
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  VALIDATION OF I BEING SELECTED IN DROPDOWN.",1, "EQ", flag, 1);
		

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0028", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0028.xml");
	}

}
