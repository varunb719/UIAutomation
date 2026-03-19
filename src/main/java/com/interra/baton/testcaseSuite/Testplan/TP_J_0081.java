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

public class TP_J_0081 {




	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that IDR frequency log and check are not displayed after enabling the spot check");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0081");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_J_0081(Browser browser) {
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

		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for TP_J_0081",1);

		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		
		Browser.getBrowserInstance().delay(2);
		flag = 0;
		
		WebElement elem1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1,"Selective Analysis","CheckBox","ON","Forward", 1);

		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if (elem.getAttribute("value")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals("spot-checking")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0081] :Clicked on SPOT CHECKING" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		elem1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1, "Begin", "Edit", "10", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1, "Middle", "Edit", "10", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1, "End", "Edit", "10", "Forward", 1);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().selectTestplanSection("H.264 Video");
		
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
    	WebElement fe = featuresparser.getElementObj();
    	
    	if(fe.getText().contains("IDR frequency"))
    		flag = 1;
    
    	TLM.accessTLM().addReport(" [ REPORT | TP_J_0081] : VERIFICATION OF NON EXISTENCE OF IDR FREQUENCY. " , 1, "EQ", flag, 0);
		
	
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : No actions to be taken for TP_J_0081 ", 1);
	

	}

	


}
