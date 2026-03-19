package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0915 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Image Absence component has Any and All options in restriction and image presence component has only Any option in restrictions.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0915");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0915(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_0915", 1);
		//Test Case TP_A_0940 code has been added- need to remove its code as the test case has been greyed out

		int flag = 0;
	//	Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(2);

		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");

		
		WebElement we = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Image Presence", "CheckBox", "ON", "Forward", 1);
		
		
		we = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getText().equals("All"))
			{
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		
		
		
	WebElement elem = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		
		flag=0;
	
			if(elem.getText().contains("All") && elem.getText().contains("Any"))
			{	
				flag++;
			}
			
		
		
	
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  VALIDATION OF VALUES IN DROPDOWN.",
					1, "EQ", flag, 1);
		
		
		
		

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1550", 1);
		
	}

}
