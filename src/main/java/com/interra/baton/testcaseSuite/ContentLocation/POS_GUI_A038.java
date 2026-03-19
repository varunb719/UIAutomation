package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A038 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Content location Name column is sortable");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A038");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A038(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A38 ..... ", 1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "ALoc");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_A037 ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		//To again register the location with different name.
		map = new TreeMap<String, String>();
		map.put("Name *", "BLoc");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\AVIStreams");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		
		
		//To again register the location with different name.
		map = new TreeMap<String, String>();
		map.put("Name *", "CLoc");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\AAC");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		
		
		//Try to sort the content location name.
		for(WebElement elm : ElementParser.accessParser().getListOfElements("th", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(elm.getAttribute("class").contains("field-name") && elm.getText().contains("Name")){
				elm.click();
				break;
			}
		}
		for(WebElement elm : ElementParser.accessParser().getListOfElements("th", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(elm.getAttribute("class").contains("dgrid-sort-down") && elm.getText().contains("Name")){
				elm.click();
				break;
			}
		}
		
		List<String> list = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elm.getAttribute("class").contains("field-name")) {
				if (!elm.getText().equals("")) {
					list.add(elm.getText());
				}
			}
		}
		
		int flag = 0;
		if(list.get(0).contains("ALoc")){
			flag++;
		}
		if(list.get(1).contains("BLoc")){
			flag++;
		}
		if(list.get(2).contains("CLoc")){
			flag++;
		}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A038 ] : Content Location name is sortable........ ", 1, "EQ", flag, 3);

		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A038 ..... ", 1);
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\CC Streams" , SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\AVIStreams" ,SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\AAC"  };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
}