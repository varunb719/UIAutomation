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

public class TP_A_0924 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a new Resolution 2560x1440 is added in resolution check of new testplan image description section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0924");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0924(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_0924", 1);
		//Test Case TP_A_0940 code has been added- need to remove its code as the test case has been greyed out

		int flag = 0;
	//	Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(2);

		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Image Description");

		
		WebElement we = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Resolution", "CheckBox", "ON", "Forward", 2);
		
		
		we = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		
		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Resolution", "ValidationComboBox", "WQHD(2560x1440)", "Forward", 1);
		
		try{
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("dijitDownArrowButton"))
			{	System.out.println(">"+elem.getAttribute("class")+"<");
				WebUtility.accessWebUtility().clickElement(elem);
				System.out.println("class click");
				break;
			}
		}
		}catch(Exception e)
		{
			System.out.println("exception in div click " + e.getMessage()  + e.getStackTrace());
		}
		
		
		
		//input try
//		try{
//		we = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", we))
//		{System.out.println(">");
//			if(elem.getAttribute("value")!= null && elem.getAttribute("value").contains("▼") && elem.isDisplayed())
//			{	System.out.println(">"+elem.getAttribute("value")+"<");
//				WebUtility.accessWebUtility().clickElement(elem);
//				System.out.println("Input click");
//				break;
//			}
//		}
//		}catch(Exception e)
//		{
//			System.out.println("exception in input click " + e.getMessage()  + e.getStackTrace());
//		}
		
		
		
		
		we = ElementParser.accessParser().processElementAsForm("COMBOBOX_POPUP").getElementObj();
		
		flag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", we))
		{
			if(elem.getText().equals("WQHD(2560x1440)"))
			{
				flag=1;
				break;
			}
		}	
		
		
	
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  VALIDATION OF WQHD(2560x1440) IN DROPDOWN.", 1, "EQ", flag, 1);
		

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1550", 1);
		
	}

}
