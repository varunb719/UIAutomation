package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A021 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that local content location registered in mix of capital and small letter would be shown in mix of capital and small letter after registration.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A021, POS_GUI_A024");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A021(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A021 ..... ", 1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map = new TreeMap<String, String>();
		map.put("Name *", "LocalLocation");
		map.put("Location *",SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+ File.separator+"MXF");
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_A021 ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		//To check if the content location is registered.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		
		int flag = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(elm.getAttribute("class").contains("field-name")){
				if(elm.getText().contains("LocalLocation")){
					flag = 1;
					break;
				}
			}
		}
		
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A021 ] : Local Content Location Page displayed successfully of mix capital and small letters ........ ", 1, "EQ", flag, 1);
		
		
		String path=SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+ File.separator+"MXF";
		TreeMap<String, String[]> sf_map= new TreeMap<String, String[]>();
		sf_map.put("Path",new String[]{path});
		sf_map.put("Name:",new String[]{ "POS_GUI_A021"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(sf_map);
		
		//To check if the smart folder is registered successfully.
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		int flag2 = 0 , flag1 = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("ALL", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(elm.getText().contains("POS_GUI_A021")){
				flag2 = 1;
			}
			if(elm.getText().contains(SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+ File.separator+"MXF")){
				flag1 = 1;
			}
		}
		
	
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A021 ] : Smart folder registered successfully and path shown as mixed of small and capital ........ ", 1, "EQ", (flag2 ==1 && flag1 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A021 ..... ", 1);
		String path[] = {SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+ File.separator+"MXF" };
		SmartFolder.accessSmartFolder().deleteSmartFolder(path, 1);
		
		String[] contentLocArr = { "LocalLocation" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		
	}
}