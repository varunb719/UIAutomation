package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import javax.security.auth.Refreshable;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J323 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that files should be scheduled according to the priority selected from dropdown given at reschedule with on testplan page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J323");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J323(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J323.", 1);
		String firstFile = "10 minutes.mxf";
		String secondFile = "abc.mp3";
		String thirdFile = "small.mp3";
		String srcpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String firstFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MXF"+File.separator+ firstFile ;
		String secondFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"smallStream"+File.separator+ secondFile ;
		String thirdFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"smallStream"+File.separator+ thirdFile ;
		
		//Select each file above and schedule the same.
		Folders.accessFolders().scheduleTask(firstFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		Folders.accessFolders().scheduleTask(secondFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		Folders.accessFolders().scheduleTask(thirdFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		//3 files to be rescheduled with different priority
		WebElement inputElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(firstFile);
		if(inputElem == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : input Checkbnox before Text is not found.", 1);
		}else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox before filename. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
			Browser.getBrowserInstance().delay(2);
			if(!inputElem.isSelected()) {
				JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
				exc.executeScript("arguments[0].scrollIntoView();", inputElem);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox again before filename. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		String[] str1 = { firstFile };
		MonitorTask.accessMonitorTask().performRescheduleActionOnAllTask(str1, "Reschedule With",
				"Material eXchange Format (MXF) Test Plan", 1, "High");
		Browser.getBrowserInstance().delay(5);
		inputElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(secondFile);
		if(inputElem == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : input Checkbnox before Text is not found.", 1);
		}else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox before filename. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
			Browser.getBrowserInstance().delay(2);
			if(!inputElem.isSelected()) {
				JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
				exc.executeScript("arguments[0].scrollIntoView();", inputElem);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox again before filename. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		String[] str2 = { secondFile };
		MonitorTask.accessMonitorTask().performRescheduleActionOnAllTask(str2, "Reschedule With",
				"Material eXchange Format (MXF) Test Plan", 1, "Low");
		Browser.getBrowserInstance().delay(5);
		inputElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(thirdFile);
		if(inputElem == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : input Checkbnox before Text is not found.", 1);
		}else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox before filename. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
			Browser.getBrowserInstance().delay(2);
			if(!inputElem.isSelected()) {
				JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
				exc.executeScript("arguments[0].scrollIntoView();", inputElem);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox again before filename. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		String[] str3 = { thirdFile };
		MonitorTask.accessMonitorTask().performRescheduleActionOnAllTask(str3, "Reschedule With",
				"Material eXchange Format (MXF) Test Plan", 1, "Immediate");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		int FileCol = -1;
		int PriorityCol = -1;
		int flag =0;
		int rescheduleFlag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("File");
			PriorityCol = objTable.getColIdxOfHeader("Priority");
			if (FileCol > 0 && PriorityCol > 0 )
				break;
		}
		/* Enter Value in Required Combo. */
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				if(objTable.getCellInstance(0, FileCol).getText().equals(firstFile)){
					flag ++;
					TLM.accessTLM().addReport("[REPORT | Testcase] : First File is verified. ", 1);
					for(WebElement elem : ElementParser.accessParser().getListOfElements("img", elemObj)){
						if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("high")){
							rescheduleFlag++;
							TLM.accessTLM().addReport("[REPORT | Testcase] : File with high priority is verified. ", 1);
							break;
						}
					}
				}
				if(objTable.getCellInstance(0, FileCol).getText().equals(secondFile)){
					flag ++;
					TLM.accessTLM().addReport("[REPORT | Testcase] : Second File is verified. ", 1);
					for(WebElement elem : ElementParser.accessParser().getListOfElements("img", elemObj)){
						if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("low")){
							rescheduleFlag++;
							TLM.accessTLM().addReport("[REPORT | Testcase] : File with low priority is verified ", 1);
							break;
						}
					}
				}
				if(objTable.getCellInstance(0, FileCol).getText().equals(thirdFile)){
					flag ++;
					TLM.accessTLM().addReport("[REPORT | Testcase] : Third File is verified. ", 1);
					for(WebElement elem : ElementParser.accessParser().getListOfElements("img", elemObj)){
						if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("immediate")){
							rescheduleFlag++;
							TLM.accessTLM().addReport("[REPORT | Testcase] : File with immediate priority is verified ", 1);
							break;
						}
					}
				}
			} catch (Exception e) {
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the tasks are scheduled.", 1,
				"EQ", (rescheduleFlag == 3 && flag ==6)?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J189 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(),1);
			}
	}
}