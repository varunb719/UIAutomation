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
public class TP_B_0016 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a user can save a version without comments......");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_B_0016");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_B_0016(Browser browser) {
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
			TLM.accessTLM().addReport(" [ REPORT | TP_B_0016 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().createTestplanVersion("Copied TestPlan", "");	
		int flag=0;
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Versions",1);
		List<WebElement> list=new ArrayList<WebElement>();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement TableObj :ElementParser.accessParser().getListOfElements("table", wb)) {
			if(TableObj.getAttribute("class").equals("normaltable")){
				Table objTable = new Table(TableObj);
				int row = objTable.getRowCount();
				int TotalCol=objTable.getColCountOfRow(row-1);
				int col1=objTable.getColIdxOfHeader("Version");
				int col=objTable.getColIdxOfHeader("Comment");
				for (int i =0;i<row;i++){
					if(objTable.getCellInstance(i,col1).getText().equals("1") && objTable.getCellInstance(i,col).getText().equals("No comment")){
						flag+=1;
						break;
					}
				} 	   
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_B_0016 ] :user can save a version without comments.... ",1, "EQ",flag==1?1:0, 1);	
	}

	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0016 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}