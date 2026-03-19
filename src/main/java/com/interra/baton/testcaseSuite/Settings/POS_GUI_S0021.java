package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0021 {


	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the ignored extension\\ pattern  feature is working fine......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S021");
		attributeMap.put("SVN_REVISION","63638");	
	}

	public POS_GUI_S0021(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S021 ..... ",
				1);

		// Adding new Extension "mp3"
		Folders.accessFolders().addPatternExtension("mp3", "Extension");
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(toaster.contains("Error: Extension already exists"))
			SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Add New Extension");
		/*
		 * Validating that the Extension is Added Successfully
		 */

//		Folders.accessFolders().gotoFoldersPage();
		Navigator.navigateTo("Ignored Files");
//		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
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
		int flag=0;
		for(String element:list1){
			if(element.equals("mp3")){
				flag+=1;			
			}
		}
		if (flag==1){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : The Extension is added successfully ......"
							+ " .. ", 1, "EQ", 1, 1);
		}

		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :The Extension is added successfully ..........  "
							+ " .. ", 1, "EQ", 0, 1);
		}

		// Now validating that it doesn't show  Err_Omkara.mp3,13033b03.mp3 and Main Hoon Don.mp3
		/*
		 * Go to Folders Page 
		 * Put the Path in Search Box till Mp3 
		 * And search for Above file 
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3";
		Folders.accessFolders().gotoFoldersPage();
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/Browse");
		list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements(
				"input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM")
				.getElementObj());
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM
				.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				//			web.clear();
				web.sendKeys(Path);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("The File or Folder path is set in Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		flag=0;
		Browser.getBrowserInstance().delay(5);
		elementparser = ElementParser.accessParser()
				.processElementAsForm("SCHEDULE");
		wb = elementparser.getElementObj();
		list=ElementParser.accessParser().getListOfElements("ALL", wb);
		for(WebElement element:list){
			if(element.getText().equals("Err_Omkara.mp3")||element.getText().equals("13033b03.mp3")||element.getText().equals("Main Hoon Don.mp3")){
				flag+=1;
			}


		}

		if(flag==0){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : the ignored extension/ pattern  feature is working fine"
							+ " .. ", 1, "EQ", 1, 1);
			return;
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : the ignored extension/ pattern  feature is working fine"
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
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S021 ..... ",
				1);
		// For Deleting the Pattern i.e for POS_GUI_S020
		ArrayList<String> list=new ArrayList<String>();
		list.add("mp3");
		Folders.accessFolders().deleteIgnoredFiles(list);
	}
}


