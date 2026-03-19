package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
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

public class VR_F_0348_3 {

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

	public VR_F_0348_3(Browser browser) {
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
		/**Add Review Status in the current column from the configure columns.**/
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("configcomlumns") && elem.getAttribute("title").contains("Configure Columns")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/**Select column from available and move to current**/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
					for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						if (ele.getTagName().equals("p") && ele.getText().trim().contains("Review Status")) {
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,
									"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
							/**
							 * Click on the arrow button to move selected column to the current
							 * column list.
							 */
							popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
							for (WebElement element : ElementParser.accessParser().getListOfElements("img", popup)) {
								if (element.isDisplayed() && null != element.getAttribute("src")
										&& element.getAttribute("src").contains("next_orange.png")) {
									TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
											WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
									break outer;
								}
							}
							Browser.getBrowserInstance().delay(2);
						}
					}
				}
			}
		/**Click on Apply Button**/
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("apply")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Apply")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Apply Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		}else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Configure Columns popup does not appear.", 1, "EQ", 1, 0);
		}
		/**
		 * Import a test plan.
		 */
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("VR_F_0346");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase]: Testcase not present initially. ", 1);
		}
		/**
		 * Schedule a File.
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "example.mxf";
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_F_0346");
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
		/**Open verification report**/
		VerificationReport.accessVerificationReport().openVRInNewWindow("example.mxf");
		Browser.getBrowserInstance().delay(10);
		/**
		 * Switch to Other Window handle.
		 */
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Eyeball QC icon.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Eyeball Review Status")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Eyeball QC Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popupVR = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Start Review on Popup.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("startReviewBtn")
					&& elem.getAttribute("value").equals("Start Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start Review. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on First Check icon to enable.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popupVR)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("manualCheckPending")
					&& elem.getAttribute("id").contains("AVSync")) {
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on First Check Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Done Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("submitManualReviewBtn")
					&& elem.getAttribute("value").equals("Done")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Done. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Eyeball QC icon.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Eyeball Review Status")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Eyeball QC Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popupVR1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Second check icon to enable.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popupVR1)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("manualCheckPending")
					&& elem.getAttribute("id").contains("AudioSync_markFinished")) {
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Second Check Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**
		 * Click on Finish Review Button on Popup.
		 */
		Browser.getBrowserInstance().delay(2);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("startReviewBtn")
					&& elem.getAttribute("value").equals("Finish Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on  Finish Review. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		 /**Click on OK Button on popup.**/
		 Browser.getBrowserInstance().delay(5);
		 WebElement confirmPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		 if(confirmPopup != null) {
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Confirm Popup appears. ", 1);
			 /**Click on OK on popup.**/
			 for(WebElement elem : ElementParser.accessParser().getListOfElements("input", confirmPopup)) {
				 if(null != elem.getAttribute("type") && elem.getAttribute("type").contains("button") && elem.getAttribute("value").equals("OK")) {
					 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					 Browser.getBrowserInstance().delay(2);
					 break;
				 }
			 }
			 Browser.getBrowserInstance().delay(2);
		 } else {
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Confirm popup does not appear. ", 1);
		 }
		/**
		 * Switch back to parent window
		 */
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Search for TASKS as per review Status***/
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Reviewed");
		map1.put("Review Status", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList=this.conditionCheck();
		TLM.accessTLM().addReport("The Value in the Internal list   "+internalList, 1);
		if(internalList.size()==2 && internalList.contains("example.mxf")){
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Reviewed Status Search is working fine. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Reviewed Status Search is working fine. ", 1, "EQ", 0, 1);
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
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_F_0346", null);
	}
}
