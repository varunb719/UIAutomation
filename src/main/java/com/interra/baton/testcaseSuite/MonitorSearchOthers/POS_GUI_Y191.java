package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y191 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	private String largeTaskId = null;
	private String smallTaskId = null;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y191 :Verify that user can search tasks on basis of multiple selection  for Finished + Ready in Status Field.>" + 
									"<POS_GUI_Y195 :Verify that user is able to save the search criteria for Search using test plan version.>" +
									"<POS_GUI_Y193 :Verify that user is able to search tasks through Task Search Option using 2 versions of the same test plan.>" +
									"<POS_GUI_Y197 :Verify that Baton shows the tool tip of versioned test plan in the Search page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y191, POS_GUI_Y195, POS_GUI_Y193, POS_GUI_Y197");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y191(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y191. ",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Planner**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Copy Test Plan **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector para = new Vector();
		para.addElement("Material eXchange Format (MXF) Test Plan");
		para.addElement("Copy of MXF Test Plan Y191");
		try {
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if (object.toString().equals("true")) {
				TLM.accessTLM().addReport(" [ Report | Testcases ] : Testplan gets copied.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport(" [ Report | Testcases ] : Testplan gets copied.", 1, "EQ", 0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Create two versions of above copied test plan.**/
		Testplan.accessTestplan().createTestplanVersion("Copy of MXF Test Plan Y191", "1");
		Browser.getBrowserInstance().delay(10);
		Testplan.accessTestplan().createTestplanVersion("Copy of MXF Test Plan Y191", "2");
		Browser.getBrowserInstance().delay(10);
		/**Schedule a Task for Verification such that the task remains in Queue**/
		String Path =  SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "10 minutes.mxf";
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Copy of MXF Test Plan Y191");
		verifyFileParams1.addElement("1");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(Path);
		/*******************************************************************/
		try {
			smallTaskId = (String)AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**Schedule a Task for Verification such that the task remains in Queue**/
		Path =  SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "2232.mxf";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Copy of MXF Test Plan Y191");
		verifyFileParams.addElement("2");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			largeTaskId = (String)AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**Navigate to task Page**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/**Navigate to Search Menu.**/
		Browser.getBrowserInstance().delay(5);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/**Click on Test Plan On search box inorder to select the testplan.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("testplan_generic_normal.svg")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Test Plan icon to select Test Plan. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
			}
		}		
		/**Click on Version dropdown on popup**/
		int flag =0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup found successfully. ", 1);
			/**Click on test plan name inorder to fetch the tooltip.**/
			for(WebElement el : ElementParser.accessParser().getListOfElements("div", popup)) {
				if(el.getText().trim().equals("Copy of MXF Test Plan Y191")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Testplan Name on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(el), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			outer :for(WebElement ele : ElementParser.accessParser().getListOfElements("div", popup)) {
				if(null != ele.getAttribute("class") && ele.getAttribute("class").contains("dgrid-content ui-widget-content")) {
					for(WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
						if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("TestplanName")) {
							System.out.println("title is : "+ elem.getAttribute("title"));
						}
						if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("TestplanName") && elem.getAttribute("title").trim().equals("Test Plan for (MXF,CPL,AAF)  Files")) {
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Testplan name found. ", 1);
							flag =1;
							break outer;
						}
					}
				}
			}
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tooltip found successfully. ", 1, "EQ", flag, 1);
			MonitorTask.accessMonitorTask().expandComboBoxAfterText("0 version(s) selected", 1);
			Browser.getBrowserInstance().delay(3);
			MonitorTask.accessMonitorTask().selectVersionForTestPlan("Copy of MXF Test Plan Y191", "1");
			Browser.getBrowserInstance().delay(3);
			/**Click on OK on popup.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("value") && elem.getAttribute("value").equals("OK") && elem.getAttribute("data-dojo-attach-point").contains("ok")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Ok button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup NOT FOUND !. Test case execution stops. ", 1, "EQ", 0, 1);
		}
		/**Click on Search button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("searchbutton") && elem.getText().trim().contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		List<String> internalList = new ArrayList<String>();
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Obtained List is :"+internalList.size(), 1);
		if(internalList.size() ==2 && internalList.contains("10 minutes.mxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Finished+ Ready in Status Field. " , 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Finished+ Ready in Status Field. " , 1, "EQ", 0, 1);
		}
		/**POS_GUI_Y195**/
		/**Click on Save Search Button**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchsaveicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Save Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**Input Save Search Name**/
		WebElement savePopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(savePopup != null) {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", savePopup)) {
				if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("searchname")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Input Textbox.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys("SaveSearchY191");
					Browser.getBrowserInstance().delay(3);
					elem.sendKeys(Keys.ENTER);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			/**Click on Save Button on Popup.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", savePopup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("save") && elem.getText().trim().equals("Save")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup to Save Search does not Appear. Test Execution Stops.", 1, "EQ", 1, 0);
			return;
		}
		/**Open Saved Search**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY").getElementObj())){
			if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("SaveSearchY191")){
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : Clicking on   "+  elem.getAttribute("name") + ".", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = this.conditionCheck();
		if(internalList1.equals(internalList)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on the basis of Exclude Audio/Video quality issues from Search filter.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on the basis of Exclude Audio/Video quality issues from Search filter.", 1, "EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().deleteSearchQuery("SaveSearchY191");
		/**Select the two versions.**/
		/**Navigate to task Page**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/**Navigate to Search Menu.**/
		Browser.getBrowserInstance().delay(5);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/**Click on Test Plan On search box inorder to select the testplan.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("testplan_generic_normal.svg")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Test Plan icon to select Test Plan. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
			}
		}
		/**Click on Version dropdown on popup**/
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup found successfully. ", 1);
			MonitorTask.accessMonitorTask().expandComboBoxAfterText("0 version(s) selected", 1);
			Browser.getBrowserInstance().delay(3);
			MonitorTask.accessMonitorTask().selectVersionForTestPlan("Copy of MXF Test Plan Y191", "1");
			Browser.getBrowserInstance().delay(3);
			MonitorTask.accessMonitorTask().selectVersionForTestPlan("Copy of MXF Test Plan Y191", "2");
			Browser.getBrowserInstance().delay(3);
			/**Click on OK on popup.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("value") && elem.getAttribute("value").equals("OK") && elem.getAttribute("data-dojo-attach-point").contains("ok")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Ok button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup NOT FOUND !. Test case execution stops. ", 1, "EQ", 0, 1);
		}
		/**Click on Search button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("searchbutton") && elem.getText().trim().contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		internalList.clear();
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size Obtained is : "+internalList, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Obtained List is :"+internalList.size(), 1);
		if(internalList.size() ==3 && internalList.contains("10 minutes.mxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Finished+ Ready in Status Field. " , 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Finished+ Ready in Status Field. " , 1, "EQ", 0, 1);
		}
		/**Delete All the scheduled tasks.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector QueueTaskID = new Vector(); 
		QueueTaskID.addElement(smallTaskId.toString());
		QueueTaskID.addElement(largeTaskId.toString());
		Vector Queuevector = new Vector();
		Queuevector.addElement(QueueTaskID);
		try {
			AdminBaton.execute("Tasks.deleteCompletedTasks", Queuevector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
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
				fileName = objTable.getColIdxOfHeader("File");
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y191. ", 1);
		/**Delete the created Test Plan**/
		try {
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Copy of MXF Test Plan Y191", null);
		} catch(Exception e) {
		System.out.println(e);
	}
	}
}

