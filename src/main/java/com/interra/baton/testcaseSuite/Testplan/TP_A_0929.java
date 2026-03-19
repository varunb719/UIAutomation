
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0929 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a new Severity “Info” has been added in the Average Level Check, Maximum Level Check and Minimum Level Check of the Audio Quality.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0929");
		attributeMap.put("SVN_REVISION", "72725");
	}

	public TP_A_0929(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0929", 1);

		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_A_0929");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		Arraylist4.add("Elementary Audio Formats");
		ElementeryFormats.put("Elementary Audio Formats", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		
		
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Average Level", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		if(VerifyNewSeverityAdded("Info")){
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  New severity INFO is added for average level check", 1, "EQ",
					1,1 );
		}
		else{
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :   New severity INFO is added for average level check", 1, "EQ",
					0, 1);
		}
		
		 map.clear(); 
		value.clear();
		value.add("Check");
		map.put("Maximum Level", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		if(VerifyNewSeverityAdded("Info")){
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  New severity INFO is added for Maximum level check", 1, "EQ",
					1,1 );
		}
		else{
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :   New severity INFO is added for Maximum level check", 1, "EQ",
					0, 1);
		}
		
		 map.clear();
		 value.clear();
		value.add("Check");
		map.put("Minimum Level", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		if(VerifyNewSeverityAdded("Info")){
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  New severity INFO is added for Minimum level check", 1, "EQ",
					1,1 );
		}
		else{
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :   New severity INFO is added for Minimum level check", 1, "EQ",
					0, 1);
		}
		
		
		
	}

	private boolean VerifyNewSeverityAdded(String severity) {
		Boolean value = false;
		 ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	 WebElement tablist = tabparser.getElementObj();
    	 
    	 for(WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)){
    		 if(elem.getText().equalsIgnoreCase("Serious")){
    			 elem.click();
    			 break;
    		 }
    		 
    	 }
    	 
    		flag=0;
			elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
			wb = elementparser1.getElementObj();
			 
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table", wb)) {
				System.out.println(elem.getText());
				if(elem.getText().contains("Info")){
					value = true;
					break;
				}
			}
		return value;
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0929", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0929");
	}
}
