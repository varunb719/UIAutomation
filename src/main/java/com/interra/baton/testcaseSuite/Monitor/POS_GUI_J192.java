package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J192 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that the file can be rescheduled with different test plan if the test plan is in unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J192");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J192(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J192.", 1);
		TestplanNew.accessTestplanNew().copyTestplan("Material eXchange Format (MXF) Test Plan", "뮻호뮻호_Copy_MXF_Test_Plan", "OK");
		Navigator.navigateTo("TASKS");
		TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan","뮻호뮻호_Copy_All_Format_Test_Plan" , "OK");
		Navigator.navigateTo("TASKS");
		String srcpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String srcfolderPath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MXF";
		String destfolderPath = srcpath + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TestReschedule_뮻호뮻호1";
		File desDir = new File(destfolderPath);
	    // if the directory does not exist, create it
		try{
			if (!desDir.exists()) {
				desDir.mkdir();
				} else{
					TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder already created.", 1);
				}
		}catch(Exception error ){
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder not created.", 1);
		}
		SuiteUtility.accessSuiteUtility().directorycontentcopy(srcfolderPath, destfolderPath);
		File oldFile = new File(destfolderPath  + File.separator + "10 minutes.mxf");
		File newFile = new File(destfolderPath  + File.separator + "FileUnicode_뮻호뮻호.mxf");// Rename file (or directory)
		try {
			boolean success = oldFile.renameTo(newFile);
			if (!success) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] :  File was not successfully renamed.", 1);
				}
		} catch(Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  File was not successfully renamed.", 1);
		}
		Folders.accessFolders().scheduleTask(destfolderPath +File.separator+"FileUnicode_뮻호뮻호.mxf","뮻호뮻호_Copy_MXF_Test_Plan" ,"none");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		WebElement chkBox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("FileUnicode_뮻호뮻호.mxf");
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Checkbox selected", 1 ,"EQ", WebUtility.accessWebUtility().clickElement(chkBox),1);
		Browser.getBrowserInstance().delay(2);
		if(chkBox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is Selected. ", 1);
		} else {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicking Checkbox ONCE AGAIN !!!", 1 ,"EQ", WebUtility.accessWebUtility().clickElement(chkBox),1);
			Browser.getBrowserInstance().delay(2);
		}
		Browser.getBrowserInstance().delay(2);
		String [] str = {"FileUnicode_뮻호뮻호.mxf"};
		MonitorTask.accessMonitorTask().performRescheduleActionOnAllTask(str, "Reschedule With", "뮻호뮻호_Copy_All_Format_Test_Plan", 1, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		ArrayList<String> taskList=new ArrayList<String>();
		taskList=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		boolean firstTestPlan = false;
		boolean secondTestPlan = false;
		for(String task : taskList){
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				String s = elem.getText();
				if (task.equals("FileUnicode_뮻호뮻호.mxf") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("TestPlanNameLink")) {
//				if (task.equals("FileUnicode_뮻호뮻호.mxf") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("FileNameLink")) {
					if(elem.getText().equals("뮻호뮻호_Copy_MXF_Test_Plan")) {
						firstTestPlan = true;
					}
					else if (elem.getText().equals("뮻호뮻호_Copy_All_Format_Test_Plan")) {
						secondTestPlan = true;
					}
				}
			}
		}
		System.out.println("Status ");
		System.out.println(firstTestPlan);
		System.out.println(secondTestPlan);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Both the tasks are scheduled.", 1,
				"EQ", (firstTestPlan == true && secondTestPlan ==true) ? 1 : 0, 1);
		ArrayList<String> array = new ArrayList<String>();
		 array.add("뮻호뮻호_Copy_MXF_Test_Plan");
		 array.add("뮻호뮻호_Copy_All_Format_Test_Plan");
		 Testplan.accessTestplan().deleteTestplan(array, "OK");
		File delete = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TestReschedule_뮻호뮻호1");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TestReschedule_뮻호뮻호1");
		if(delete.exists()){
			delete.delete();
		}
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