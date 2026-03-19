package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class UNICODE_POS_GUI_S0017 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the user is able to add new extension in the ignored list when new extension  is in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_S0017,UNICODE_POS_GUI_S0019");
		attributeMap.put("SVN_REVISION","71239");	
	}
	
	public UNICODE_POS_GUI_S0017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_S0017,19 ..... ",
				1);

		// Adding new Extension "Interra"
		Folders.accessFolders().addPatternExtension("뮻호뮻호뮻호", "Extension");
        
		/*
		 * Validating that the Extension is Added Successfully
		 */
		
		Folders.accessFolders().gotoFoldersPage();
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
		
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
	WebElement	wb = elementparser.getElementObj();
	List<WebElement> list=new ArrayList<WebElement>();
	List<String> list1=new ArrayList<String>();
	list=ElementParser.accessParser().getListOfElements("ALL", wb);
	for(WebElement element:list){
		list1.add(element.getText());
	}

	// Removing Duplicate Value from the List 
	list1=this.removeDuplicates(list1);
	System.out.println(list1);
	int flag=0;
	for(String element:list1){
		if(element.equals("뮻호뮻호뮻호")){
         flag+=1;			
		}
	}
	if (flag==1){
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : The user is able to add new extension in the ignored list"
						 + " .. ", 1, "EQ", 1, 1);
		 return;
		
	}
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Setting ] :The user is able to add new extension in the ignored list  "
					 + " .. ", 1, "EQ", 0, 1);
	}

	
	/*
	 * This Method is used to remove Duplicate values from the list
	 */
	
	static ArrayList<String> removeDuplicates(List<String> list) {

		// Store unique items in result.
		ArrayList<String> result = new ArrayList<String>();

		// Record encountered Strings in HashSet.
		HashSet<String> set = new HashSet<>();

		// Loop over argument list.
		for (String item : list) {

		    // If String is not in set, add it to the list and the set.
		    if (!set.contains(item)) {
			result.add(item);
			set.add(item);
		    }
		}
		return result;
	    }


	

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_S0017 ..... ",
				1);
		
		// for Deleting the Extension i.e for code UNICODE_POS_GUI_S019
		ArrayList<String> list=new ArrayList<String>();
		list.add("뮻호뮻호뮻호");
		Folders.accessFolders().deleteIgnoredFiles(list);
		
     }
}


