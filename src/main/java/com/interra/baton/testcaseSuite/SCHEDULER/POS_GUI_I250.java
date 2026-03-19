package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I250 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if we scheduled files from scheduled tab and given input as entire file path in the text location and click on �select� tab  then baton directly reached on testplan page and scheduled file with the select testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I250");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public POS_GUI_I250(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I250.", 1);
		TreeMap<String, String> map; 
		map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getLocalTestStreamPath());
		ContentLoc.accessContentLoc().registerContentLoaction("San", map, 1);
//		/ To go to the folders tab.
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() +File.separator+"MXFStreams"+File.separator+"10 minutes.mxf";
		String path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/MXF/10 minutes.mxf";
		int flag = this.getCheckBoxStatus(Path);
		int flag1 = this.getCheckBoxStatus(path1);
		int flag2 = this.getCheckBoxStatus(SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+File.separator+"MXF"+File.separator+"10 minutes.mxf");
		TLM.accessTLM().addReport("[REPORT | Testcase] : CheckBox successfully found out to be checked for all the locations", 1,
				"EQ", (flag == 1 && flag1 == 1 && flag2 == 1) ? 1 : 0, 1);
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I250.", 1);
//		String [] contentLoc={"Local"};
//		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		
	}
	
	private int getCheckBoxStatus(String  path){
		Navigator.navigateTo("TASKS");
		Folders.accessFolders().gotoFoldersPage();
		/** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
                web.click();
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
                break;
                }
			}
		
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
//				web.clear();
				web.sendKeys(path);
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
//		/To check if the searched feed is found.
		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", form)) {
			if (elem.getAttribute("class").contains("field-name") && elem.getText().contains("10 minutes.mxf")) {
				for (WebElement elm : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().getListOfPrecedingSiblingElements(elem).get(0))) {
					if (elm.isSelected()) {
						flag = 1;
						break;
					}
				}
			}
		}
		return flag;
	}
}