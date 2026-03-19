
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_I_0014 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to Import a testplan named in Unicode characters.>"
				+ "Verify that unicode testplan can be searched on the Test Plan page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0014, TP_A_0758");
		attributeMap.put("SVN_REVISION","<66506>");	
	}
	public TP_I_0014 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		String filepath = null;
		//String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath();
		
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "뮻호뮻호.xml";
			
		}
		else{
			filepath = "/뮻호뮻호.xml";
		}
		Testplan.accessTestplan().importTestplan(filepath);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		if(Testplan.accessTestplan().isTestplanExists("뮻호뮻호")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan named in Unicode characters is imported successfully...",1, "EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan named in Unicode characters is imported successfully...",1, "EQ",0,1);
		}
		/*******************
		 * TP_I_0014 *
		 *******************/

		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.click();
				web.sendKeys("뮻호뮻호");
				web.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		List<String> testPlanName = new ArrayList<String>();
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
//		for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", wb)) {					
//			if(Elem.getText().equals("뮻호뮻호")) {									
//				this.objBrowser.objTLM.addReport("MESS : Testplan 뮻호뮻호 is  found ",1);
//				break;
//			}							
//		}
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {
					// System.out.println("Inner Row error");
				}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan found is " + testPlanName);
		if (testPlanName.contains("뮻호뮻호")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection ",
					1, "EQ", 0, 1);
		}
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0014 ..... ",1); 
		 ArrayList<String> array = new ArrayList<String>();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("뮻호뮻호");
     }
}