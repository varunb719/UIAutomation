package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class UNICODE_POS_GUI_AC002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that the user is able to bookmark  a local/Shared folder named in Unicode chars and delete that folder");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_AC002, UNICODE_POS_GUI_AC003, UNICODE_POS_GUI_AC006, UNICODE_POS_GUI_AF007 ");
		attributeMap
				.put("SVN_REVISION","71047");
	}

	public UNICODE_POS_GUI_AC002(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_AC002 ..... ",
						1);

		/**
		 * Register a Shared  location, Local Location, Ftplocation 
//		 */
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *",
				SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/©«Æ«ã«Æ«å«Æ");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		
		Folders.accessFolders().addBookMark(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/©«Æ«ã«Æ«å«Æ");
		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(10);
//		//Click on bookmark button
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Bookmarks")){
            WebUtility.accessWebUtility().clickElement(elem);  				
			}
			}
		Browser.getBrowserInstance().delay(10);
		//
		int flag=0;
		List<String> internalList= new ArrayList<String>();
		internalList=this.VerifyFolderIsBookMarked();
		if(internalList.contains("©«Æ«ã«Æ«å«Æ")){
			flag+=1;
			
		}
		 this.objBrowser.objTLM.addReport(
					" [ REPORT | SCHEDULER ] :  Folder is book marked ............."
							 + " .. ", 1, "EQ", flag, 1);
		 
		//UNICODE_POS_GUI_AC006
		 /* Delete BookMarked Folder	*/
		 	String [] bookmarkname={"©«Æ«ã«Æ«å«Æ"};
			Folders.accessFolders().deleteBookMark(bookmarkname);
			/* Verify BookMarked Folder Deleted	*/	
			int flag1 = 0;
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				String text = elem.getText();
				if(text.trim().equals("No folders are bookmarked."))
				{
					flag1 = 1;
					break;
				}
				
			}
			 this.objBrowser.objTLM.addReport(
						" [ REPORT | SCHEDULER ] : BookMarked folder is deleted and verified ............."
								 + " .. ", 1, "EQ", flag1, 1);
			
			
	
	}
	
	/**
	 * This method is used to verify the result
	 */
	private List<String> VerifyFolderIsBookMarked(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("Name");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
		  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);

		return list1;
	}
	/* Delete BookMarked Folder	*/
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_AC002 ..... ",
						1);
	}

}
