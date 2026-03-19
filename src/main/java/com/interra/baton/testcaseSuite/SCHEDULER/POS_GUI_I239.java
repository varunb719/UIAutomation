package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I239 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if No other Error Reported in VR Apart from error "
				+ "Reported as Info then Green Flag Should be Displayed.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I239");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I239 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I239.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/** Import testplan. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String TestplanPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan";
		Vector importtestplan = new Vector();
		FileReader testplanFile = null;
		try {
            testplanFile = new FileReader( TestplanPath +"/"+ "POS_GUI_I239 Info Severity.xml");
            File file= new File(testplanFile.toString());
            String testPlanData = readFile(TestplanPath +"/"+ "POS_GUI_I239 Info Severity.xml");
            try{
            	importtestplan.addElement(testPlanData);
            	AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
            	}catch (Exception e) {
            		e.printStackTrace();
            		}
            importtestplan.clear();
            try {
            	testplanFile.close();
            	} catch (IOException e) {
            		e.printStackTrace();
            		}
            }catch (IOException e) {
            	e.printStackTrace();
            	}
		Browser.getBrowserInstance().delay(5);
		/**  Schedule the file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
				+ "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258/black.mpg", "POS_GUI_I239 Info Severity", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		TreeMap<String, TreeMap<String,String>> info = new TreeMap<String, TreeMap<String,String>>();
		info = MonitorTask.accessMonitorTask().getReportPreviewInfo("black.mpg", "File Info");
		int Flag = 0;
		TLM.accessTLM().addReport("[REPORT | Testcase] : Info : " + info,1);
		if(info.get("File Info").get("Result").equals("Success (File has 0 errors, 0 warnings, 1 infos)")){
			Flag = 1 ;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Info is displayed Under Error Tab in VR With Proper Icon.",1,"EQ",Flag,1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I239.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("POS_GUI_I239 Info Severity");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
		}
public String readFile (String file) {
		
		File fileHandle = new File(file);
		Scanner scanner = null;
		String data = "";
		try {
			scanner = new Scanner(fileHandle);
			while(scanner.hasNext()) {
				data = data + scanner.nextLine().trim();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return data;
		
	}

}
