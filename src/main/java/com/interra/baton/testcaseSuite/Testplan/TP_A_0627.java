package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0627 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the widget for frame rate check in section criteria.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0627");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0627 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0627.", 1);
		/** Copy TestPlan */
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0627");
//		Testplan.accessTestplan().selectTestplanSection("Video Description");
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("TP_A_0627");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		/***************************************************************************************/
		Browser.getBrowserInstance().setAPIStepMark(1);
		/** create criteria. **/
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		Testplan.accessTestplan().createNewCriteria("Video Description", data);
		
		int count1 = 0;
		WebElement el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		ElementParser eleparser0 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//		WebElement elem0 = eleparser0.getElementObj();
		for(WebElement input : ElementParser.accessParser().getListOfElements("input", el)){
			if(input.getAttribute("role") != null && input.getAttribute("role").equals("textbox")){
				count1++;
			}
		}
		System.out.println(count1);
//		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//		WebElement elem = eleparser.getElementObj();
		
		label :for(WebElement tr : ElementParser.accessParser().getListOfElements("tr", el)){
			System.out.println(tr.getText());
			if(tr.getText().trim().contains("Frame rate")){
				for(WebElement span : ElementParser.accessParser().getListOfElements("span", tr)){
					if(span.getAttribute("class") != null && span.getAttribute("class").equals("dijitReset dijitInline dijitButtonNode")){
						span.click();
						break label;
						}
					}
				}
			}
		Browser.getBrowserInstance().delay(2);
		int count2  = 0;
//		ElementParser eleparser2 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//		WebElement elem2 = eleparser2.getElementObj();
		for(WebElement input : ElementParser.accessParser().getListOfElements("input", el)){
			if(input.getAttribute("role") != null && input.getAttribute("role").equals("textbox")){
				count2++;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase] : Verify the widget for frame rate check in section criteria. Count : " + count2,1 , "EQ", count2, 2);
		
//		ElementParser eleparser3 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//		WebElement elem3 = eleparser3.getElementObj();
		el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		int flag = 0 ;
		label2 : for(WebElement tr : ElementParser.accessParser().getListOfElements("tr", el)){
			if(tr.getText().trim().contains("Frame rate")){
				for(WebElement span : ElementParser.accessParser().getListOfElements("span", tr)){
					if(span.getAttribute("class") != null && span.getAttribute("class").equals("dijitReset dijitInline dijitButtonNode")){
						flag++;
						if(flag == 2){
							span.click();
							break label2;
						}
						}
					}
				}
			}
		
		int count3  = 0;
//		ElementParser eleparser4 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//		WebElement elem4 = eleparser4.getElementObj();
		el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement input : ElementParser.accessParser().getListOfElements("input", el)){
			if( input.getAttribute("role") != null && input.getAttribute("role").equals("textbox")){
				count3++;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase] : Verify the widget for frame rate check in section criteria.: " + count3,1 , "EQ", count3, 2);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0627.",
				1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0627");
	}

}
