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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I030_2 {

//	/TODO:The Scenerio is not working 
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
						"<Verify that user can access first page and last by clicking on <<<< and >>>> respectively.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I030_2");
		attributeMap
				.put("SVN_REVISION",
						"63360");
	}

	public POS_GUI_I030_2(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I030_2 ..... ",1);
		List<String> last_page_list = new ArrayList<String>();
		List<String> first_page_list = new ArrayList<String>();
		/**  Register a Local  location **/
		map=new TreeMap<String, String>();
		map.put("Address *", "192.168.4.41");
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		if(ContentLoc.accessContentLoc().isContentLocationExists(map.get("Address *"), 1)){
			ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
			}
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(10);
		/************************************************/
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
				web.sendKeys(SuiteUtility.accessSuiteUtility().getFTPLocation()+"TestStreams/WebVTT1");
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
		}
        
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(elem.getAttribute("class").equals("dgrid-last dgrid-page-link") && elem.isDisplayed())
			{
				this.objBrowser.objTLM.addReport("	[  REPORT | TestCase ] : Clicked on < Go to Last Page > icon for navigation.", 1
						,"EQ", WebUtility.accessWebUtility().clickElement(elem),1);
			}
		}
		
		last_page_list = this.conditionCheck();
		TLM.accessTLM().addReport(""+last_page_list,1);
		
		Browser.getBrowserInstance().delay(10);
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(elem.getAttribute("class").equals("dgrid-first dgrid-page-link")  && elem.isDisplayed())
			{
				this.objBrowser.objTLM.addReport("	[  REPORT | TestCase ] : Clicked on < Go to First Page > icon for navigation.", 1
						,"EQ", WebUtility.accessWebUtility().clickElement(elem),1);
			}
		}
		
		first_page_list = this.conditionCheck();
		TLM.accessTLM().addReport(""+first_page_list,1);

		int folder_name = 0;
		if(first_page_list.get(0).equals(last_page_list.get(0)))
		{
			folder_name++;
		}

		this.objBrowser.objTLM.addReport("	[  REPORT | TestCase ] : Navigation among pages on FTP was succussful as folder name gets changed.", 1
				,"EQ", folder_name,0);
	}
	
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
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

		list1.remove(0);
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}

			
		
	

	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I030_2 ..... ",
						1);
		/**
		 * Delete the Content location
		 */
		
		
		}

}
