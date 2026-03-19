package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:For Mac
public class UNICODE_NEG_GUI_L004 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that application should register an extension name same as already registered pattern name if extension and pattern is named in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_L004,UNICODE_NEG_GUI_L005");
		attributeMap
				.put("SVN_REVISION",
						"65010");
	}

	public UNICODE_NEG_GUI_L004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_L004 ..... ",
						1);
       
		/**
		 * Adding the new Extension as Interra 
		 */
		int flag=0;
		Folders.accessFolders().addPatternExtension("뮻호뮻호","Extension");
		String s=SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("The value of the Addd extension is    "+s);
		if(s.equals("Extension added successfully")){
			flag+=1;
		}
		
		/**
		 * Again Adding the Pattern
		 */
		Folders.accessFolders().addPatternExtension("뮻호뮻호","Pattern");
		String s1= SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("The Value of the Added Pattern is ssss     "+s1);
		 if(s1.equals("Pattern added successfully")){
				flag+=1;
			}
		if(flag==2){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application should register an extension name same as already registered pattern name..........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application should register an extension name same as already registered pattern name.........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_L004 ..... ",
						1);
		
		 ArrayList<String> list= new ArrayList<String>();
		 list.add("뮻호뮻호");
		 this.deleteIgnoredFiles(list);
	
	}
	
public void deleteIgnoredFiles(ArrayList<String> list){
		
		this.objBrowser.objTLM
		.addReport("ALB [Folders::deleteIgnoredFiles] : This API is used to delete ignored files and Patterns.......", 1);
		Folders.accessFolders().gotoFoldersPage();
	
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
	WebElement	wb = elementparser.getElementObj();
	//Click on Edit Button 
	WebUtility.accessWebUtility().selectPopupFormButton(wb,"editIgnoredSettingsButton");
	// Again Form Refresh 
	 elementparser = ElementParser.accessParser()
			.processElementAsForm("CENTER_FORM");
	wb = elementparser.getElementObj();
	for(String element:list){
		for(WebElement e:ElementParser.accessParser().getListOfElements("label", wb)){
			if(e.getText().equalsIgnoreCase(element)){
				TLM.accessTLM()
				.addReport(
						" [ Folders | Delete Files ] : Clicking done on "+element
								 + " ....",
						1,
						"EQ",
						WebUtility.accessWebUtility()
								.clickElement(e) == 1 ? 1 : 0, 1);
				
			}
	
	
	}
	}
	
	this.objBrowser.objTLM
	.addReport("ALB [Folders::deleteIgnoredFiles] : Ignored Files or pattern selected are   "+list.size(), 1);
	
	TLM.accessTLM()
	.addReport(
			" [ Folders | Delete Files ] : Clicking done on the Delete Button"
					 + " ....",
			1,
			"EQ",
			WebUtility.accessWebUtility()
					.selectPopupFormButton(wb, "deleteIgnoredSettingsButton") == 1 ? 1 : 0, 1);
	
	
	
	}
	
}
