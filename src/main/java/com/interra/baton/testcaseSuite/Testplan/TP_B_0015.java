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


import com.interra.baton.library.sustainableLib.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_B_0015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that user with viewer credentials would not Save a version, Retrieve a version and Delete a Version.......");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0015");
		attributeMap.put("SVN_REVISION","<63489>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_B_0015(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO IMPORT Global Test Plan
		TreeMap<String,String> map = new TreeMap<String, String>();
		map.put("Name *","Viewer1");
		map.put("Login ID *","Viewer1");
		map.put("Password *","Viewer1");
		map.put("Confirm Password *","Viewer1");
		//Accounts.accessAccounts().registerUser(map,1);
//		 Copy testplan 
		Testplan.accessTestplan().copyTestplan("Global Test Plan","abc","OK");
		if(Testplan.accessTestplan().isTestplanExists("abc")){
			TLM.accessTLM().addReport(" [ REPORT | TP_B_0015 ] :  abc testplan  is exist .. ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_B_0015 ] :   abc testplan  is exist.... ",1, "EQ",0, 1);	
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().createTestplanVersion("abc", "Test Version");	
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("viewer","viewer",1);
		Testplan.accessTestplan().testplanSettingsSection("abc","Versions",1);
		List<WebElement> list=new ArrayList<WebElement>();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
			if(spanObj.getAttribute("value").equals("Save new version")){
				TLM.accessTLM().addReport(" [ REPORT | TP_B_0015  ] : Save a new version is  not found for viewer version ",1, "EQ",0, 1);
				return;
			}}
		TLM.accessTLM().addReport(" [ REPORT | TP_B_0015  ] : Save a new version is  not found for viewer version ",1, "EQ",1, 1);
		for (WebElement TableObj :ElementParser.accessParser().getListOfElements("table", wb)) {
			if(TableObj.getAttribute("class").equals("normaltable")){
				Table objTable = new Table(TableObj);
				int row = objTable.getRowCount();
				int TotalCol=objTable.getColCountOfRow(row-1);
				int col1=objTable.getColIdxOfHeader("Version");
				int col=objTable.getColIdxOfHeader("Comment");
				for (int i =0;i<row;i++){
					for(int j=3;j<TotalCol;j++){
						if(objTable.getCellInstance(i,col1).getText().equals("1") && objTable.getCellInstance(i,col).getText().equals("Test Version")){
							list=objTable.getCellInstance(i,j).findElements(By.tagName("img"));
							for(WebElement element :list){
								if(element.getAttribute("src").contains("delete")){
									TLM.accessTLM().addReport(" [ REPORT | TP_B_0015  ] Delete for the version is not found for viewer user.....  ",1, "EQ",0, 1);
									
									}
								if(element.getAttribute("title")!=null && element.getAttribute("title").equals("Retrieve Version")){
									TLM.accessTLM().addReport(" [ REPORT | TP_B_0015  ] Retrieve  for the version is not found for user.....  ",1, "EQ",0, 1);
									
								}
		}}}}}
		TLM.accessTLM().addReport(" [ REPORT | TP_B_0015  ] Delete & Retrieve for the version is not found for viewer user.....  ",1, "EQ",1, 1);
		}	
	}

	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0015 ..... ",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		String [] account2={"Viewer"};
		//Accounts.accessAccounts().deleteAccounts(account2,"Baton Viewer", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("abc");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}