package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0348_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_F_0348 : Verify 'Review Status' of task scheduled with testplan having 'Eyeball QC' checks enabled.>");
		attributeMap.put("JIRA_ID", "BTN-33958");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0348");
		attributeMap.put("SVN_REVISION", "95602");
	}

	public VR_F_0348_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0348", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		/**Add Review Status in the current column from the configure columns.**/
		/**Click on configure Columns**/
		MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Review Status", 1);
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("configcomlumns") && elem.getAttribute("title").contains("Configure Columns")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		Browser.getBrowserInstance().delay(10);
		/**Select column from available and move to current**/
//		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		if(popup != null) {
//			outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
//				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
//					for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
//						if (ele.getTagName().equals("p") && ele.getText().trim().contains("Review Status")) {
//							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,
//									"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
//							/**
//							 * Click on the arrow button to move selected column to the current
//							 * column list.
//							 */
//							popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
////							for (WebElement element : ElementParser.accessParser().getListOfElements("img", popup)) {
////								if (element.isDisplayed() && null != element.getAttribute("src")
////										&& element.getAttribute("src").contains("next_orange.png")) {
////									TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
////											WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
////									break outer;
////								}
////							}
//							Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='rightClickIcon']//div[@class='task_right_move']"));
//							
//							Browser.getBrowserInstance().delay(2);
//						}
//					}
//				}
//			}
//		/**Click on Apply Button**/
//		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
//			if (null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").contains("apply")
//					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Apply")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Apply Button. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
//		Browser.getBrowserInstance().delay(2);
//		}else {
//			TLM.accessTLM().addReport("[MESS | executeTestcase] : Configure Columns popup does not appear.", 1, "EQ", 1, 0);
//		}
		/**
		 * Import a test plan.
		 */
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("VR_F_0344");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase]: Testcase not present initially. ", 1);
		}
		/**
		 * Schedule a File.
		 */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_F_0344");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to get completed.
		 */
		String parentwindow = objBrowser.getDriverInstance().getWindowHandle();
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);
		/**Validate that the flag currently is 'Not Reviewed'**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Not%20Reviewed.svg")) {
				flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Not reviewed flag is shown now. ", 1, "EQ", flag, 1);
		Browser.getBrowserInstance().delay(10);
		/**Search for TASKS as per review Status***/
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Not Reviewed");
		map1.put("Review Status", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList=this.conditionCheck();
		TLM.accessTLM().addReport("The Value in the Internal list   "+internalList, 1);
		if(internalList.size()==2 && internalList.contains("10 minutes.mxf")){
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Not Reviewed Search is working fine. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Not Reviewed Search is working fine. ", 1, "EQ", 0, 1);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0348.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Restore Defaults for the Configure Column.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**
		 * Open Configure Columns.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Restore Defaults Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Restore Defaults Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**Delete the imported Test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_F_0344", null);
	}
}
