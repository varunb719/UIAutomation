package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I037_2 {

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
						"<Verify that on clicking Baton ->Task->Schedule, delete a folder after registering the content location and verify that whether the folder has been deleted or not.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I037_2");
		attributeMap
				.put("SVN_REVISION",
						"64389");
	}

	public POS_GUI_I037_2(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I037_2 ..... ",	1);
		
		/** Create new directory */
        String newDir = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/temp3";
        System.out.println(newDir);
        File newFile = new File(newDir);
        if(newFile.isDirectory()){
            this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
        }else{
            newFile.mkdir();
        }
        /** Go to Folders Page  */
        SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
        Browser.getBrowserInstance().delay(10);
        /** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
                web.click();
                this.objBrowser.objTLM.addReport("ALB [Folders:: scheduleTaskWithVersion] : Clicked on explore registered locations", 1);
                break;
                }
			}
		
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
//				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump");
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
		Browser.getBrowserInstance().delay(10);
		WebElement elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
        for(WebElement element:ElementParser.accessParser().getListOfElements("option", elementparser2)){
        	if(element.getText().equals("50")){
        		element.click();
        		break;
        	}
        }
        Browser.getBrowserInstance().delay(3);
		int flag = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
        for(WebElement element:ElementParser.accessParser().getListOfElements("a", wb)){
        	if(element.getText().equals("temp3")){
        		flag=1;
        		break;
        	}
        }
        this.objBrowser.objTLM.addReport("[ REPORT | TestCase ] :  Folder is Present for Scheduling a file  ...... ", 1, "EQ", flag, 1);
        
        newFile.delete();
        flag=0;
        SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
        Browser.getBrowserInstance().delay(2);
        SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
        Browser.getBrowserInstance().delay(10);
        /** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
                web.click();
                this.objBrowser.objTLM.addReport("ALB [Folders:: scheduleTaskWithVersion] : Clicked on explore registered locations", 1);
                break;
                }
			}
		
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
//				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump");
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
		flag = 0;
        WebElement wb2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
        for(WebElement element:ElementParser.accessParser().getListOfElements("a", wb2)){
        	if(element.getText().equals("temp3")){
        		flag=1;
        		break;
        	}
        }
        this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] :  Folder is not Present for Scheduling a file  ............", 1, "EQ",flag, 0);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I037_2 ..... ",
						1);

	}

}
