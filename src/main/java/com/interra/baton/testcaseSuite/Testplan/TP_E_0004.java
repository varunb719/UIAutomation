package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_E_0004 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that copy from is working fine for container description section..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0004");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_E_0004(Browser browser) {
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
		if(!Testplan.accessTestplan().isTestplanExists("Copied TestPlan")){
			Object object = null ;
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
			TLM.accessTLM().addReport(" [ REPORT | TP_E_0004 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		ArrayList<String> array1 = new ArrayList<String>();
		array1.add("Disable log for all Auto QC features");
		array1.add("Disable check for all Auto QC features");
		Testplan.accessTestplan().selectTestplanAction("Copied TestPlan",array1,1);		
		TreeMap<String,TreeMap<String, String>> FormatTable = new TreeMap<String, TreeMap<String, String>>();
		FormatTable=Testplan.accessTestplan().getLCDetailsForSpecificSection("Copied TestPlan","Container Description");
		Testplan.accessTestplan().gotoTestplanPage();
		TreeMap<String,String> FormatTable1 = new TreeMap<String,String>();
		FormatTable1.put("Container","Container Description");			
		Testplan.accessTestplan().saveasTestplanSection("Copied TestPlan","CD1",FormatTable1);
		Testplan.accessTestplan().gotoTestplanPage();
		ArrayList<String> array = new ArrayList<String>();
		array.add("Enable log for all Auto QC features");
		array.add("Enable check for all Auto QC features");	
		Testplan.accessTestplan().selectTestplanAction("Copied TestPlan",array,1);
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().copyFromTestplanSection("Copied TestPlan","CD1",FormatTable1);
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(5);
		TreeMap<String,TreeMap<String, String>> FormatTable2 = new TreeMap<String, TreeMap<String, String>>();
		FormatTable2=Testplan.accessTestplan().getLCDetailsForSpecificSection("Copied TestPlan","Container Description");
		if(FormatTable.equals(FormatTable2)){
			TLM.accessTLM().addReport(" [ TESTCASES | TP_E_0004 ] : user is able to copy from is working fine for Container Description section",1,"EQ",1, 1);
		}
		else{
			TLM.accessTLM().addReport(" [ TESTCASES | TP_E_0004 ] : user is able to copy from is working fine for Container Description section",1,"EQ",0, 1);
		}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0004 ..... ",1); 
     //DELETE TESTPLAN ABC,DELETE SAMPLE SECTION.
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Copied TestPlan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
		
	  }
}