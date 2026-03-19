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
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_B_0013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user with planner credentials can Save a version, Retrieve a version and Delete a Version.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0013");
		attributeMap.put("Edition", "NotStandard");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0013 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		
		int flag=0;
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		
		Testplan.accessTestplan().testplanSettingsSection("Audio Test Plan","Versions",1);
		//Register some versions of the test plan
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		WebElement wb = elementparser.getElementObj();
		
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
		if(spanObj.getAttribute("data-dojo-attach-point")!= null &&spanObj.getAttribute("data-dojo-attach-point").equals("commentBox")){
				TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Setting the name of the comment in the new version of the test plan",1, "EQ",WebUtility.accessWebUtility().setElementText(spanObj, "a"), 1);
				break;
			}
		} 
		
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
			if(spanObj.getAttribute("value")!=null  && spanObj.getAttribute("value").equals("Save new version")){
				TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicking on button to add a new version of the test plan.",1, "EQ",WebUtility.accessWebUtility().clickElement(spanObj), 1);
				break;
			}
		}
		//new version has been aDDED 
		
		
		//VERIFICATIONS FOLLOW
		flag=0;
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		wb = elementparser.getElementObj();
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("td", wb)) {
		if(spanObj.getText().equals("a")){
			flag++;
			}
		} 
		
		
		TLM.accessTLM().addReport(" [ REPORT | Testplan ] : VERIFIED THE ADDED VERSION.", 1, "EQ", flag, 1);
		
//		flag =0;
//		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("img", wb)) {
//			if(spanObj.getAttribute("title")!= null && spanObj.getAttribute("title").equals("Retrieve Version") ){
//				TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicking on button to retrieve new version of the test plan.",1, "EQ",WebUtility.accessWebUtility().clickElement(spanObj), 1);
//				break;
//				}
//		} 
		
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='versionretrieve']")));
		
		WebElement we = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getText().equals("OK"))
			{	TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicking on button to add a new version of the test plan.",1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}	
		

		flag=0;
			
		SuiteUtility.accessSuiteUtility().verifyToastContent("Version (1) retrieved successfully");
		
		
//		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
//		wb = elementparser.getElementObj();
//		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("img", wb)) {
//			if(spanObj.getAttribute("title")!= null && spanObj.getAttribute("title").equals("Delete Version") ){
//				TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicking on button to delete a version of test plan.",1, "EQ",WebUtility.accessWebUtility().clickElement(spanObj), 1);
//				break;
//				}
//		} 
		
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='darkdelete']")));
		
		we = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getText().equals("OK"))
			{	TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicking on button to delete the new version of the test plan.",1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}	
		
		flag=0;
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		wb = elementparser.getElementObj();
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("td", wb)) {
		if(spanObj.getText().equals("a")){
			flag++;
			}
		}	
		
		
		TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Verification of DELETION.",1, "EQ",flag, 0);
		
		
} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0013 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
     }
}