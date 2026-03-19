package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that alphanumeric, special characters and unicode can be given in name field of Contnt location");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A036");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A36 ..... ", 1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "��-D@#$%^&*)");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_A036 ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		//To check if the content location is registered.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		
		int flag = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(elm.getAttribute("class").contains("field-name")){
				if(elm.getText().contains("��-D@#$%^&*)")){
					flag = 1;
					break;
				}
			}
		}
		
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_A036 ] : Alphanumeric, special characters and unicode can be given in name field of Contnt location ........ ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A036 ..... ", 1);
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
}