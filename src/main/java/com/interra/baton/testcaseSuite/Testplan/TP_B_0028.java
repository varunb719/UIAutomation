package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebDriver;
public class TP_B_0028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that 2 test plans with versions can be compared. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0028");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0028 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlan0028_1");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		Arraylist4.add("AAC Audio");
		ElementeryFormats.put("Elementary Audio Formats", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		
		
		
		WorkflowstageAndDescription.clear();
		WorkflowstageValues.clear();
		DescriptionValues.clear();
		ElementeryFormats.clear();
		Arraylist4.clear();
		
		
		DescriptionValues.put("Name:", "TestPlan0028_2");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		Arraylist4.add("AAC Audio");
		ElementeryFormats.put("Elementary Audio Formats", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		
			
		int flag=0;
		
		Testplan.accessTestplan().createTestplanVersion("TestPlan0028_2", "VersionOne");
		Testplan.accessTestplan().createTestplanVersion("TestPlan0028_1", "AnotherOne");
		
	
		//Register some versions of the test plan
		String parentwindow = Testplan.accessTestplan().compareTestPlans("TestPlan0028_2", "TestPlan0028_1");
		
		Browser.getBrowserInstance().delay(5);
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement sec = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", sec)) {
			System.out.println(elem.getText());
			
			if (elem.getText().contains("There is no difference between selected Test Plans.")){
				flag++;
				break;
			}
			
		}
		
		TLM.accessTLM().addReport(" VALIDATED THAT 2 VERSIONED TEST CASES CAN BE COMPARED.", 1, "EQ",
				flag, 1);
		
		
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		
} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0028 ..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlan0028_2");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlan0028_1");
     }
}