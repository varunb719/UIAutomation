package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I027 {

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
						"<Verify that on clicking Baton ->Task->Schedule, if the number of files in the directory is large enough, it should be divided into pages.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I027");
		attributeMap
				.put("SVN_REVISION",
						"63360");
	}

	public POS_GUI_I027(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		List<String> internalList= new ArrayList<String>();
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I027.",1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		/** Change Row per page. **/
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("20")){
				TLM.accessTLM().addReport(" [ Folders | Testcase ] : Row per page 20 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		//		List<WebElement> list = new ArrayList<WebElement>();
		//		list = ElementParser.accessParser().getListOfElements("input",
		//				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		//		for (WebElement web : list) {
		//			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
		//				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		//                web.sendKeys(Keys.ENTER);
		//                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder "
		//                		+ "path is set in Search Box  on Right side in BreadCrum...", 1);
		//			}
		//		}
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
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath());
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		int flag=0;
		Browser.getBrowserInstance().delay(5);
		internalList=this.conditionCheck();
		if(internalList.size()==22){
			flag+=1;

		}

		for(WebElement e: ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=e.getAttribute("tabindex") && !e.getAttribute("tabindex").equals("-1") ){
				WebUtility.accessWebUtility().clickElement(e);
				break;
			}
		}

		Browser.getBrowserInstance().delay(10);
		int fileName = -1;
		int size=-1;
		int lastmodified=-1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("Name");
			size=objTable.getColIdxOfHeader("Size");
			lastmodified=objTable.getColIdxOfHeader("Last Modified");

			if (fileName > 0 && size > 0 && lastmodified > 0 )
				break;
		}

		internalList.clear();
		internalList=this.conditionCheck();
		if(internalList.size()==22 && fileName > 0 && size > fileName && lastmodified > size){
			flag+=1;

		}	

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Scheduler ] : 'on clicking Baton ->Task->Schedule, if the number of files in the directory is large enough, it should be divided into pages..........."
						+ " .. ", 1, "EQ", flag, 2);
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
		  
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}

			
		
	

	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I027 ..... ",
						1);
	}

}
