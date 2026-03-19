package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0011 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the �Ignored files � link on Settings | System settings page is working fine...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S011");
		attributeMap.put("SVN_REVISION","63609");	
	}
	
	public POS_GUI_S0011(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S011 ..... ",
				1);
		
		/*
		 * Validating the Page open successfully and contains1.With Extension 2.Add Pattern 3.Add Extension 4.Edit
		 */
		
		Folders.accessFolders().gotoFoldersPage();
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
		
		//TODO: To reduce a time as the UI become Stable
		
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
		if(element.equals("Add Extension")||element.equals("Add Pattern")||element.equals("Edit")||element.equals("Ignore Files")||element.equals("With Extensions")){
         flag+=1;			
		}
	}
	if (flag==5){
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] :Setting Page is Opening Ignored File Page as Correct  "
						 + " .. ", 1, "EQ", 1, 1);
		 return;
		
	}
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Setting ] :Setting Page is Opening Ignored File Page as Correct  "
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
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S011 ..... ",
				1);
		
     }
}


