package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A019 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that shared content location registered in mix of capital and small letter would be shown in mix of capital and small letter after registration.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A019, POS_GUI_A035");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A019(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A019 ..... ", 1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "sharedLocatioN");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_A019 ] : Content location already exists", 1);
		} else {
			//ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, null);

			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		//To check if the content location is registered.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		
		int flag = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(elm.getAttribute("class").contains("field-name")){
				if(elm.getText().contains("sharedLocatioN")){
					flag = 1;
					break;
				}
			}
		}
		
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_A019 ] : Content Location name found to be editable and  Page displayed successfully of mix capital and small letters ........ ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A019 ..... ", 1);
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
}