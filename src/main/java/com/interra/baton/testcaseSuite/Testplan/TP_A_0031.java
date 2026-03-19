package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0031 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the look and feel of the Description tab ......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0031");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0031(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		if(Testplan.accessTestplan().isTestplanExists("Copied TestPlan")==false){
			
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("Copied TestPlan");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			//	System.out.println(object.toString());
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}
		
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Description",1);
		int Flag=0;
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("NORMALTABLE");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("td", wb)){
			//not able to fetch values through td
			if(Flag==5){
				break;
			}
			if(Elem.getText().equals("Name")){
				Flag+=1;
			}
			if(Elem.getText().equals("Summary")){
				Flag+=1;
			}
			if(Elem.getText().equals("Last updated")){
				Flag+=1;
			}
			if(Elem.getText()!=null &&Elem.getText().equals("Details")){
				Flag+=1;
			}
			if(Elem.getText().equals("Last updated by")){
				Flag+=1;
			}}
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0031 ] :the look and feel of the Description tab .. ",1, "EQ",Flag==5?1:0, 1);
		Flag=0;
		elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL");
		wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)){
			if(Elem.getAttribute("value")!=null && Elem.getAttribute("value").equals("Save Changes")){
				Flag+=1;
				TLM.accessTLM().addReport(" [ REPORT | TP_A_0031 ] :save changes button is there at description tab.. ",1, "EQ",1, 1);
				return;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0031 ] :save changes button is there at description tab.. ",1, "EQ",0, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0031 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}