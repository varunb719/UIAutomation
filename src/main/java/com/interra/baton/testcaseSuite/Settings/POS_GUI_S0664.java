package com.interra.baton.testcaseSuite.Settings;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;



public class POS_GUI_S0664 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Error message is logged in z3.log file when a task is rescheduled in Baton and Test Plan for the task is deleted from Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0664");
		attributeMap.put("SVN_REVISION","67051");	
	}
	
	public POS_GUI_S0664(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0664 ..... ", 1);

		// To copy a test plan
//		Testplan.accessTestplan().copyTestplan("Audio Test Plan", "POS_GUI_S0664", "okButton");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Audio Test Plan", "POS_GUI_S0664");

		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		
		Folders.accessFolders().scheduleTask(Path + "/MP3/Err_Omkara.mp3", "POS_GUI_S0664", "Normal");
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("POS_GUI_S0664");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
//		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_S0664");
		//To reschedule the file.
		Navigator.navigateTo("TASKS");

		String[] TaskName = { "Err_Omkara.mp3" };
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (String Task : TaskName) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  Reschedule Button....", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(wb,"reschedulebtn") == 1 ? 1 : 0, 1);
		String msgDeleteALLTemplate = null;
	    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Task(s) cannot be rescheduled.");
		Browser.getBrowserInstance().delay(30);
		//To check the z3 logs.
		try {
			String Data = "No Testplan found with given name (POS_GUI_S0664)";

			File file1 = new File("C:\\Baton\\api_server\\var\\logs\\baton.log");

			BufferedReader in = new BufferedReader(new FileReader(file1));
			String stt;
			List<String> str = new ArrayList<String>();
			while ((stt = in.readLine()) != null) {
				if (stt != null) {
					str.add(stt);
				}
			}
			for (int i = 0; i < str.size(); i++) {
				if (str.get(i).contains(Data)) {
					System.out.println(str.get(i));
					flag++;
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		TLM.accessTLM().addReport("Flag is ", flag);
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Error message for rescheduling from Shared location will be displayed in z3.log.....", 1, "EQ",
				flag>=1? 1:0, 1);
	}

   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0664 ..... ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
