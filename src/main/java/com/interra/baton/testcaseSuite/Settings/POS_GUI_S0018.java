package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0018 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the user is able to add new pattern in the ignored list when new pattern is in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S018,POS_GUI_S020");
		attributeMap.put("SVN_REVISION","71293");	
	}
	
	public POS_GUI_S0018(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S018, 20 ..... ",
				1);

		// Adding new Extension "Interra"
		Folders.accessFolders().addPatternExtension("Added *Pattern", "Pattern");
        
		/*
		 * Validating that the Extension is Added Successfully
		 */
		
		Folders.accessFolders().gotoFoldersPage();
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
		//TODO: To reduce a time as the UI become Stable
		Browser.getBrowserInstance().delay(15);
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
		if(element.equals("Added *Pattern")){
         flag+=1;			
		}
	}
	if (flag==1){
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : The user is able to add new Pattern in the ignored list"
						 + " .. ", 1, "EQ", 1, 1);
		 return;
		
	}
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Setting ] :The user is able to add new Pattern in the ignored list  "
					 + " .. ", 1, "EQ", 0, 1);
	
	//Delete the Added Pattern POS_GUI_S020
			ArrayList<String> Newlist = new ArrayList<String>();
			Newlist.add("뮻호뮻호 *뮻호뮻호");
			Folders.accessFolders().deleteIgnoredFiles(Newlist);
			
			//Validating that pattern is deleted
			Folders.accessFolders().gotoFoldersPage();
			Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
			
			Browser.getBrowserInstance().delay(5);
			 elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			 wb = elementparser.getElementObj();
			List<WebElement> listAfterDeletion = new ArrayList<WebElement>();
			List<String> listAfterDeletion1 = new ArrayList<String>();
			listAfterDeletion = ElementParser.accessParser().getListOfElements("ALL", wb);
			for (WebElement element : listAfterDeletion) {
				list1.add(element.getText());
			}
			// Removing Duplicate Value from the List
			listAfterDeletion1 = this.removeDuplicates(listAfterDeletion1);
			System.out.println(listAfterDeletion1);
			int flagAfter = 0;
			for (String element : listAfterDeletion1) {
				if (element.equals("뮻호뮻호 *뮻호뮻호")) {
					flagAfter += 1;
				}
			}
			if (flagAfter == 1) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] : The user is able to Delete new added Pattern in the ignored list", 1, "EQ", 0, 1);
				return;
			}
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :The user is able to Delete new added  Pattern in the ignored list", 1, "EQ", 1, 1);
			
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
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S018 ..... ",
				1);
		// For Deleting the Pattern i.e for POS_GUI_S020
		ArrayList<String> list=new ArrayList<String>();
		list.add("Added *Pattern");
		Folders.accessFolders().deleteIgnoredFiles(list);
		
     }
}


