package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_A015_1 {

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
						"<Verify that Baton shows tasklimit=blank by default at the time of registration of content location.(for Shared)>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A015_1");
		attributeMap
				.put("SVN_REVISION",
						"63360");
	}

	public POS_GUI_A015_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A015_1.",	1);
		
		String value="";
		
		
		// First Check for Task Limit shown blank while Registering content Location		
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		ContentLoc.accessContentLoc().select_Content_Location("UNC/CIFS/Samba");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List = ElementParser.accessParser().getListOfElements("tr", webelementpop);
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", webelementpop)){
			Table objTable = new Table(tableElem);
			int Row=	objTable.getRowOfElementWithoutHeader(List, "Task Limit");
			List<WebElement>List1=ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(Row, 1));
			for (WebElement eelem:List1){
			  if (null != eelem.getAttribute("data-dojo-attach-point") 
					  && eelem.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")){
				value=  eelem.getAttribute("value");
			  }
			  		}
			}
			
		if (value.equals("")){
			TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_1]:The Value of the Task limit Shown by "
					+ "Default is null while Registering  Shared Content Location ", 1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_1]:The Value of the Task limit Shown by "
					+ "Default is null while Registering Shared Content Location ", 1, "EQ", 1, 0);
		}
		
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "closeButtonNode");
		
		/** Register a Local  location	 */
		map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "\\BatonDump\\WatchDump\\watch_1");
		map.put("Name *", "Shared Location");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		
		// Now Checking in Edit Content Location for Task Limit
		
		Browser.getBrowserInstance().delay(10);
	ContentLoc.accessContentLoc().gotoContentLocationPage();
	Browser.getBrowserInstance().delay(2);
	ContentLoc.accessContentLoc().clickLocationName(map.get("Location *"));
	ElementParser elementparser = ElementParser.accessParser()
			.processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	// Click on Edit button
	WebUtility.accessWebUtility().selectFormButton(null, "Edit");
	Browser.getBrowserInstance().delay(2);
	elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb = elementparser.getElementObj();
	
	
	value="";
	List<WebElement> List4 = ElementParser.accessParser()
			.getListOfElements("tr", wb);
	for (WebElement tableElem : ElementParser.accessParser()
			.getListOfElements("table", wb)){
		Table objTable = new Table(tableElem);
	int Row=	objTable.getRowOfElementWithoutHeader(List4, "Task Limit");
		List<WebElement>List1=ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(Row, 1));
		for (WebElement eelem:List1){
		  if (null != eelem.getAttribute("data-dojo-attach-point") && eelem.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")){
			value=  eelem.getAttribute("value");
		  }
	}}
	
	if (value.equals("")){
		TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_1]:The Value of the Task limit Shown by Default is null after Registering Shared Content Location ", 1, "EQ", 1, 1);
				}
				else{
					TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_1]:The Value of the Task limit Shown by Default is null after Registering  Shared Content Location ", 1, "EQ", 1, 0);
				}
	
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A015_1 ..... ",
						1);

		// Delete The Local Content location
		String [] contentLoc={"Shared Location"};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		
		
	}

}
