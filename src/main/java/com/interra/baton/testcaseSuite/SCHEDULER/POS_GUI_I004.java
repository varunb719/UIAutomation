package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I004 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<'Verify that on clicking folder link (Local/ Shared or FTP Server) on �select content location� page, �Select files or folders for verification� page opens.   Note: For Mac Standard, Shared content location will not be applicable.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I004");
		attributeMap
				.put("SVN_REVISION",
						"64389");
	}

	public POS_GUI_I004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I004 ..... ",	1);
		List<String> internalList= new ArrayList<String>();


		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		List<WebElement> list = new ArrayList<WebElement>();
//		list = ElementParser.accessParser().getListOfElements("input",
//				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
//		for (WebElement web : list) {
//			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
////				web.clear();
//				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath());
//				web.sendKeys(Keys.ENTER);
//				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
//						+ "Search Box  on Right side in BreadCrum.", 1);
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
		
		internalList=this.conditionCheck();
		internalList.remove("");
		System.out.println("The value of the internal list is   "+internalList);
		int flag=0;
		if(internalList.contains("3gpp2streams") && 
					internalList.contains("3GPPStreams") && 
					internalList.contains("AAC") && 
					internalList.contains("AC3(Dolby)") && 
					internalList.contains("AC3DVD") && 
					internalList.contains("ADPCMAudio") && 
					internalList.contains("AIFFStreams") && 
					internalList.contains("AMRAudio") && 
					internalList.contains("ASFStreams") && 
					internalList.contains("AVIStreams"))
		{
				flag=1;
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Scheduler ] : 'Verify that on clicking folder link (Local/ Shared or FTP Server) on �select content location� page, �Select files or folders for verification� page opens.... ", 1, "EQ", flag, 1);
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
				System.out.println(ele.getText());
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

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I004 ..... ",1);
	}

}
