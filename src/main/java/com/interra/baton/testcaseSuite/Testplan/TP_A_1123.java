package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_1123 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that support of Dictionary has been added in Burnt in Text");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1123");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1123(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * Author:Garima
	 ************************/
	public final void executeTestcase()  {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1123" , 1);
			
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Dictionaries");
		int  Name = 0;
		int  words = 0;
		Testplan.accessTestplan().CreateDictionary("New_Dict");
		//Verify the dcitionary added with 0 words
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			words  = objTable.getColIdxOfHeader("# Words");
		    Name = objTable.getColIdxOfHeader("Name"); 
 		    if(words >0 && Name >0 ){
		    	break;
		    }
		}
		int flag =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			System.out.println(objTable.getCellInstance(0, Name).getText());
			System.out.println(objTable.getCellInstance(0, words).getText());
		    if(objTable.getCellInstance(0, Name).getText().equalsIgnoreCase("New_Dict") && objTable.getCellInstance(0, words).getText().equalsIgnoreCase("0") ){
		    	flag++;
		    	break;
		    }
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that no error is reported on creating a new dictionary and by defalut 0 words are shown",1,"EQ",
				flag, 1);
		
		
		List<String> WordsToadd = new ArrayList<String>();
		WordsToadd.add("we");
		WordsToadd.add("are");
		String list = WordsToadd.toString();
		list = list.replace("[", "");
		list = list.replace("]", "");
		list = list.replace(",", "");
		Testplan.accessTestplan().AddWordsToDictionary("New_Dict",list);
		    
		 //Verify  different types of words can be added into dictionary   
		flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj())) {
			System.out.println(elem.getAttribute("word"));
		    if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("wordContainer") 
		    		&& (elem.getAttribute("word").equals("we") 
		    				 || elem.getAttribute("word").equals("are"))){
		    	flag++;
		    }
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : simple words can be added to dictionary",1,"EQ",
				flag, 2);
		
		TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan", "TP_A_1123","OK");
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("PLANNER");
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().openTestplan("TP_A_1123");
		
		TLM.accessTLM().addReport("Open Section DolbyE Audio " , 1);		
		TestplanNew.accessTestplanNew().openSectionTemplate("Data");
		TestplanNew.accessTestplanNew().selectTestplanSection("Burnt In Text");
		
		TLM.accessTLM().addReport("Set Check for Feature DolbyE Audio " , 1);
		TestplanNew.accessTestplanNew().setCheckForFeature("Subtitle Detection");
		Browser.getBrowserInstance().delay(1);
		WebElement relatedSettingElem = TestplanOR.getDisplayedElement("RELATED_SETTINGS");
		relatedSettingElem.click();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().expandComboBoxAfterText("Personal Spelling Dictionary", 1);
		SuiteUtility.accessSuiteUtility().selectOtionFromComboBox("None");
		
		SuiteUtility.accessSuiteUtility().expandComboBoxAfterText("Personal Spelling Dictionary", 1);
		SuiteUtility.accessSuiteUtility().selectOtionFromComboBox("New_Dict");
		
		
		WebElement MisspelledExist = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Misspelled word detected");
		if(MisspelledExist != null) {
			TLM.accessTLM().addReport("Component Misspelled Word Present", 1, "EQ", 1, 1);
		}
		else {
			TLM.accessTLM().addReport("Component Mispelled Word Present", 1, "EQ", 0, 1);
		}
		    
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1123 ", 1);
		List<String> name = new ArrayList<String>();
		name.add("New_Dict");
		Testplan.accessTestplan().DeleteDictionary(name);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1123");
	}
	

}
