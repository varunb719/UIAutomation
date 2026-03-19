package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y329 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	private String smallTaskId = null;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y329 :Verify that the Search page will allow  to change priority of ready tasks.>" +
									"<POS_GUI_Y330 :Verify that the “Change Priority” button will come up in Search page on selecting the ready task whose priority needs to be changed.>" +
									"<POS_GUI_Y331 :Verify that the Priority of the ready task changes successfully on Changing the priority in Search Page.>" +
									"<POS_GUI_Y332 :Verify that the changed Priority gets reflected in the Recent Tasks page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y329, POS_GUI_Y330, POS_GUI_Y331, POS_GUI_Y332");
		attributeMap.put("SVN_REVISION","91570");	
		attributeMap.put("EDITION", "NotStandard");
	}
	
	public POS_GUI_Y329(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y329. ",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		/**Make Checker Server as 'Secondary'**/
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**Schedule a Task for Verification such that the task remains in Queue**/
		String Path =  SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "10 minutes.mxf";
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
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
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		Browser.getBrowserInstance().delay(4);
		/**
		 * Navigate to search Column.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Search menu item.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Search Button.
		 */
		Browser.getBrowserInstance().delay(4);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().equals("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked Search Button on Bottom panel.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**Click on Checkbox before file with filename 10 minutes.mxf**/
		WebElement checkboxElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("10 minutes.mxf");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox before Task in Queue (10 minutes.mxf). ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkboxElem), 1);
		Browser.getBrowserInstance().delay(2);
		if(!checkboxElem.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox once again before Task in Queue (10 minutes.mxf). ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkboxElem), 1);
			Browser.getBrowserInstance().delay(3);
		}
		/**Click on Change Priority Button.**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("priorityInput") && elem.getText().trim().equals("Change Priority")) {
				if(elem.isEnabled()) {
					flag =1;
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Change Priority Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] :  'Change Priority' button will come up in Search page on selecting the ready task whose priority needs to be changed.", 1, "EQ", flag, 1);
		/**Click on Immediate Priority**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("PRIORITY_BUTTON_PANEL").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("PriorityImmediate") && elem.getText().trim().contains("Immediate")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Immediate Priority. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
			}
		}
		/**Check for changed priority**/
		flag =0;
		Browser.getBrowserInstance().delay(5);
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").trim().contains("FileNameLink") && elem.getText().trim().equals("10 minutes.mxf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Ready Task name found. ", 1);
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for(WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(parent)) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Looking for Status Element. ", 1);
					if(null != ele.getAttribute("class") && ele.getAttribute("class").contains("Priority")) {
						for(WebElement el : ElementParser.accessParser().getListOfChildElements(ele)) {
							if(null != el.getAttribute("src") && el.getAttribute("src").contains("immediate")) {
								flag = 1;
								break outer;
							}
						}
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Search page will allow  to change priority of ready tasks.", 1, "EQ", flag, 1);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Check for changed priority on TASKS page.**/
		flag =0;
		Browser.getBrowserInstance().delay(5);
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").trim().contains("FileNameLink") && elem.getText().trim().equals("10 minutes.mxf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Ready Task name found on tasks page. ", 1);
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for(WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(parent)) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Looking for Status Element on tasks page. ", 1);
					if(null != ele.getAttribute("class") && ele.getAttribute("class").contains("Priority")) {
						for(WebElement el : ElementParser.accessParser().getListOfChildElements(ele)) {
							if(null != el.getAttribute("src") && el.getAttribute("src").contains("immediate")) {
								flag = 1;
								break outer;
							}
						}
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Changed Priority gets reflected in the Recent Tasks page.", 1, "EQ", flag, 1);
		/**Delete All the scheduled tasks.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector QueueTaskID = new Vector(); 
		QueueTaskID.addElement(smallTaskId.toString());
		Vector Queuevector = new Vector();
		Queuevector.addElement(QueueTaskID);
		try {
			AdminBaton.execute("Tasks.cancelTasksInQueue", Queuevector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteCancelledTasks", Queuevector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
		/**Make Checker Server Primary Again**/
		Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		variable = new HashMap<String, String>();
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y329. ", 1);
		/**Make Checker Server Primary Again in case Exception occurs in executeTestcase method.**/
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
	}
}