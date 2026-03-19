package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private XmlRpcClient AdminBaton;
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on clicking Baton ->Task->Schedule we can access to the different pages.");
		attributeMap.put("JIRA_ID", "BTN-35175");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I028");
		attributeMap.put("SVN_REVISION","72999");
	}

	public POS_GUI_I028(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I028 ..... ",1);
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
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
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath());
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj())){
			if(elem.getText().equals("20")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		int page_size_count = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "div",wb)) {
			if(elem.getAttribute("class").equals("dgrid-footer"))
			{
				for (WebElement row_elem : ElementParser.accessParser().getListOfElements( "select",elem))
				{
					if(row_elem.getAttribute("class").equals("dgrid-page-size"))
					{
						Select page_size = new Select(row_elem);
						WebElement option = page_size.getFirstSelectedOption();
						if(option.getText().contentEquals("20"))
						{
							page_size_count++;
						}
					}
				}
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 20 is selected by default for Rows per size..... ",1,"EQ", page_size_count, 1);
		
		List<String> list1= new ArrayList<String>();
		list1 = this.getstreamlist();
		
		String first_page_folder = list1.get(0); 
		
		wb = ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj();
		outerloop:
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "span",wb)) {
			if(elem.getAttribute("class").equals("dgrid-pagination-links"))
			{
				for (WebElement page_elem : ElementParser.accessParser().getListOfElements( "span",wb)) {
					if(page_elem.getAttribute("aria-label") != null && page_elem.getAttribute("aria-label").equals("Go to next page"))
					{
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Go to Next page..... ",1,"EQ", 
								WebUtility.accessWebUtility().clickElement(page_elem), 1);
						break outerloop;
					}
				}
			}
		}
		
		int next_page = 0;
		list1 = this.getstreamlist();
		
		String second_page_folder = list1.get(0);
		if(!(second_page_folder.contentEquals(first_page_folder)))
		{
			next_page++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Navigated successfully to Page 2..... ",1,"EQ", next_page, 1);
		
		
		next_page = 0;
		wb = ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj();
		outerloop:
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "span",wb)) {
			if(elem.getAttribute("class").equals("dgrid-pagination-links"))
			{
				for (WebElement page_elem : ElementParser.accessParser().getListOfElements( "span",wb)) {
					if(page_elem.getAttribute("aria-label") != null && page_elem.getAttribute("aria-label").equals("Go to previous page"))
					{
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Go to previous page..... ",1,"EQ", 
								WebUtility.accessWebUtility().clickElement(page_elem), 1);
						break outerloop;
					}
				}
			}
		}
		
		list1 = this.getstreamlist();
		if(!(first_page_folder.contentEquals(second_page_folder)))
		{
			next_page++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Navigated successfully to Page 1..... ",1,"EQ", next_page, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I028.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
	
	public List<String> getstreamlist()
	{
		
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
		return list1;
	}

}
