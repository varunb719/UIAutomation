package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that while updating any content location a new field �Description� is present.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A028, POS_GUI_A029");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A028(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A028 ..... ", 1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "sharedLocatioN");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_A028 ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		//To  edit the content Location details.
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Location Name *", "Local Location");
        innermap.put("Description", "Shared Location for UNC");
        innermap.put("Password", "B@70nQ@D#c17");
		outermap.put(map.get("Location *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		//To check if the description is shown.
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		
		ContentLoc.accessContentLoc().clickLocationName(map.get("Location *"));
		
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		String text = null;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)){
			if(elm.getText().contains("Description")){
				text = elm.getText();
			}
		}
				
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A028 ] : Description field successfully found to be displayed  and Location name successfully got edited. ....... ", 1, "EQ",(text.contains("Shared Location for UNC")) ? 1 : 0 , 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A028 ..... ", 1);
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
}