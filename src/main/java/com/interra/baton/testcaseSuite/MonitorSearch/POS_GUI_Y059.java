package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y059 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that now user can search on basis of conformance checks.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y059");
		attributeMap.put("SVN_REVISION","65150");	
	}
	
	public POS_GUI_Y059(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y059 ..... ",1);
		/** Search Task on Bases of wrong Task Name **/
		TreeMap<String , String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "ON");
		Browser.getBrowserInstance().delay(5);
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Complete text used for verification is : "+ element.getText().trim(), 1);
				if(element.getText().contains("of 30 Tasks")){
					this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  user can search on basis of conformance checks.", 1, "EQ", 1, 1);
					return;
				}
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] : user can search on basis of conformance checks.", 1, "EQ", 0, 1);
	}
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y059 ..... ",1);
		
     }
}


