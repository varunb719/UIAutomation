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
public class TP_B_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the look and feel of Version tab when no version is registered with Baton....");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_B_0001");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_B_0001 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO IMPORT Global Test Plan
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		if(Testplan.accessTestplan().isTestplanExists("Copied TestPlan")==false){
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("Copied TestPlan");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				System.out.println(object.toString());
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}				
			TLM.accessTLM().addReport(" [ REPORT | TP_C_0057 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		}
		int flag=0;
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Versions",1);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("ALL", wb)) {
		if(spanObj.getText().equals("Comment (for new version)") ||spanObj.getText().equals("There are no saved versions for this test plan yet.")){
			flag+=1;
			TLM.accessTLM().addReport(" [ REPORT | TP_C_0057 ] : "+spanObj.getText()+" is exists on page.. ",1, "EQ",1, 1);
			if(flag==2){break;}
		}} 
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
			if(spanObj.getAttribute("value").equals("Save new version") ||spanObj.getAttribute("value").equals("Export Test Plan with all versions")){
				flag+=1;
				TLM.accessTLM().addReport(" [ REPORT | TP_C_0057 ] : "+spanObj.getAttribute("value")+" is exists on page.. ",1, "EQ",1, 1);
				if(flag==4){break;}
			}}
			
		TLM.accessTLM().addReport(" [ REPORT | TP_C_0057 ] :  Verified the look and feel of Version tab when no version is registered with Baton.. ",1, "EQ",flag==4?1:0, 1);
			} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0001 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}