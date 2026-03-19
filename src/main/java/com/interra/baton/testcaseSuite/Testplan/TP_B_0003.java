package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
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
public class TP_B_0003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the functionality of View this version.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_B_0003");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0003 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		TestplanNew.accessTestplanNew().importTestplan("AllFormatTP_3_Versions.xml");
		int flag=0;
		
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("Disable log for all Auto QC features");
		array.add("Disable check for all Auto QC features");		
		
		Testplan.accessTestplan().selectTestplanAction("AllFormatTP_3_Versions",array,1);
		
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTP_3_Versions","Versions",1);
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM").getElementObj();
		
//		flag =0;
//		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("img", wb)) {
//			if(spanObj.getAttribute("title")!= null && spanObj.getAttribute("title").equals("View Version") ){
//				WebUtility.accessWebUtility().clickElement(spanObj);
//				break;
//				}
//		} 
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='versionimg']")));
		
		objBrowser.delay(3);	

		wb = SuiteUtility.accessSuiteUtility().getBatonPopup("Version Viewer");
		
		
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("span", wb)) {
			
			if(spanObj.getText().equals("Description") || spanObj.getText().equals("Settings")){
				flag++;
				if(flag==2){break;}
			}}
			
		TLM.accessTLM().addReport(" [ REPORT | Testplan ] :  VERIFICATION OF THE POPUP OF VERSION VIEWER WITH THE THREE TABS.  flag=" + flag,1, "EQ",flag, 2);
			} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0003 ..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTP_3_Versions");
     }
}