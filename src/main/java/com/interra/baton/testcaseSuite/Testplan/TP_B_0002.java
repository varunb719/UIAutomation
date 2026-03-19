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
public class TP_B_0002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the look and feel of Version tab when some versions are registered with Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_B_0002");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0002 (Browser browser) {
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
		
		Testplan.accessTestplan().testplanSettingsSection("Audio Test Plan","Versions",1);
		//Register some versions of the test plan
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		WebElement wb = elementparser.getElementObj();
		
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
		if(spanObj.getAttribute("data-dojo-attach-point")!= null &&spanObj.getAttribute("data-dojo-attach-point").equals("commentBox")){
				TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Setting the name of the comment in the new version of the test plan",1, "EQ",WebUtility.accessWebUtility().setElementText(spanObj, "NewVersion"), 1);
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
		
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		wb = elementparser.getElementObj();
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("th", wb)) {
		if(spanObj.getText().equals("Version") || spanObj.getText().equals("Comment") || spanObj.getText().equals("Saved at") || spanObj.getText().equals("Actions")){
			flag++;
			}
		} 
		
		TLM.accessTLM().addReport(" [ REPORT | Testplan ] : VERIFIED THE TABLE HEADERS FOR THE TESTPLAN VERION", 1, "EQ", flag, 4);
		flag =0;
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("span", wb)) {
			if(spanObj.getAttribute("title")!= null && (spanObj.getAttribute("title").equals("View Version")  ||  spanObj.getAttribute("title").equals("Retrieve Version")  || spanObj.getAttribute("title").equals("Export Version") || spanObj.getAttribute("title").equals("Delete Version")) ){
				flag++;
				}
		} 
		TLM.accessTLM().addReport(" [ REPORT | Testplan ] : VERIFIED THE ACTIONS FOR THE TESTPLAN VERSION", 1, "EQ", flag, 4);
		flag =0;
		
		
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		wb = elementparser.getElementObj();
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
			if(spanObj.getAttribute("data-dojo-attach-point")!= null &&spanObj.getAttribute("data-dojo-attach-point").equals("commentBox")){
					flag++;
					break;
				}
			}  
		
		
		
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
			if(spanObj.getAttribute("value")!= null && (spanObj.getAttribute("value").equals("Save new version") ||spanObj.getAttribute("value").equals("Export Test Plan with all versions"))){
				flag++;
				if(flag==3){break;}
			}}
			
		TLM.accessTLM().addReport(" [ REPORT | Testplan ] :  VERIFICATION OF THE BUTTONS AND THE TEXT BOX TO ENTER THE COMMENT. ",1, "EQ",flag, 3);
			} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0002 ..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
     }
}