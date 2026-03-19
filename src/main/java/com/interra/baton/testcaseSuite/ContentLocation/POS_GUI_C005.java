package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_C005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap < String, String> map =new TreeMap<String,String>();

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Win Only:Verify that user with 'planner' privileges should not be allowed to change the login and password for existing shared content location.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C005");
		attributeMap.put("SVN_REVISION","65484");
		attributeMap.put("Edition", "NotStandard");
		}

	public POS_GUI_C005 (Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for ContentLoc_POS_GUI_C005 ..... ",
						1);
		/*
		 * Now Registering a Shared  Location
		 */
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator +"BatonDump");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",
				map, 1);
		Browser.getBrowserInstance().delay(5);

		/*
		 * Verifying that content location register Successfully
		 */
		
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {					
			Table objTable = new Table(tableElem);		
			if(objTable.getElementRow(map.get("Location *"), null) != -1) {									
				this.objBrowser.objTLM.addReport(
						" [ REPORT | CONTENT_LOC ] :Location Is Registered And Present On Content Location Page "
								+ map.get("Location *") + " .. ", 1, "EQ", 1, 1);
			
			break;
			}
		}
		
		
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(2);
		Home.accessHome().batonLogin("planner","planner",1);
		
		Browser.getBrowserInstance().delay(5);
		
		//ContentLoc.accessContentLoc().gotoContentLocationPage();
		Navigator.navigateTo("Content Locations");
		/**
		 * Open the location 
		 * 
		 */
		ContentLoc.accessContentLoc().clickLocationName(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator +"BatonDump");
		
		Browser.getBrowserInstance().delay(5);
		elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		 wb = elementparser.getElementObj();
		 List<String> list=new ArrayList<String>();
		for(WebElement element:ElementParser.accessParser().getListOfElements("ALL", wb)){
			list.add(element.getText());
		}
		System.out.println("The Value under the list is   "+list);
		
		if(list.contains("Edit")){
			TLM.accessTLM()
			.addReport(
					" [ TestCase | ContentLoc_POS_GUI_C005  ] : user with 'planner' privileges should not be allowed to change the login and password for existing shared content location. "
							 + " .. ", 1, "EQ", 0, 1);
			return;
		}
		
		TLM.accessTLM()
		.addReport(
				" [ TestCase | ContentLoc_POS_GUI_C005  ] : user with 'planner' privileges should not be allowed to change the login and password for existing shared content location. "
						 + " .. ", 1, "EQ", 1, 1);
	}

	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for ContentLoc_POS_GUI_C005 ..... ", 1);
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(2);
		Home.accessHome().batonLogin("admin","admin",1);
		String [] contentLoc = new String[1] ;
		contentLoc[0] = map.get("Location *");
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);

	}
}
