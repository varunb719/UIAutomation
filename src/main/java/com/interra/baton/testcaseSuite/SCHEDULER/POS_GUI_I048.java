package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I048 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that baton reports the file size delimited in the VR in 'Info' tab as well as in the error message."
				+ "Verify that baton reports the file size delimited in the profiled task.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I048,POS_GUI_I046, POS_GUI_I049");
		attributeMap.put("SVN_REVISION","73043");
	}

	public POS_GUI_I048(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I049",	1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Import Testplan. **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" 
		+ File.separator + "TestPlan" + File.separator + "POS_GUI_I049_TestPlan.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		Browser.getBrowserInstance().delay(30);
		/** Schedule Task a file. **/
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/example.mxf";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("POS_GUI_I049_TestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		/** Wait for task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** POS_GUI_I146. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("example.mxf");
		int path_flag = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
			System.out.println(elem.getText());
			if(elem.getText().equals(path))
			{
				path_flag = 1;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_I146 ] : Path and name of scheduled file is appearing on top left pane....",1,
				"EQ",path_flag, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
		/** POS_GUI_I048. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_I048 ] : File size is appearing in VR for scheduled task....",1,
				"EQ",this.vr_file_size_atrribute(), 1);
		/** POS_GUI_I049. **/
		/** Profile Task a file. **/
		Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams";
		Folders.accessFolders().profileTask(Path,new String []{"example.mxf"});
		/** Wait for Profile task to finish. **/
		this.waitforprofiletofinish();
		Profiler.accessProfiler().gotoProfiler();
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_I049 ] : File size is appearing in VR for profiled task....",1,
				"EQ",this.vr_file_size_atrribute(), 1);
	}
			
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I048, POS_GUI_I049 ..... ",
						1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_I049_TestPlan");
	}
	
	private void waitforprofiletofinish()
	{
		int Exit = 0;
		int file = 0;
		int max = 0;
		do{
			Exit = 0;
			WebUtility.accessWebUtility().refreshBrowser();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				try{
					if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("status")){
						if(elem.getAttribute("src").contains("status_finished")
								|| elem.getAttribute("src").contains("status_aborted")
								|| elem.getAttribute("src").contains("status_cancelled")){
							file ++;
							this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "+file+" Files get scheduled.",1);
							}else{
								Exit = 1;
								this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : Files is in Process State..",1);
								Browser.getBrowserInstance().delay(2);
								max ++;
								break;
								}
						}
					}catch(Exception e){
						}
				}
			if(Exit == 0){
				this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
						+ "All File ( "+ file +" ) get completed scheduled.",1);
				}
			}while(Exit == 1 || max >100) ;
	}
 
 
 private int vr_file_size_atrribute()
 {
	 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("example.mxf");
		
		TreeMap<String, String> summ_data = VerificationReport.accessVerificationReport().getVRSumarryData("example.mxf");
		
		String summ_file_size = summ_data.get("File Size").substring(0, 7);
		System.out.println(summ_file_size);
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		
		int file_size_flag = 0;
		String info_file_size = null;
		WebElement wb = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr",wb)){
			if(elem.getText().contains("File Size"))
			{
				info_file_size = elem.getText();
			}
		}
		
		if(info_file_size.contains(summ_file_size))
		{
			file_size_flag++;
		}
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		return file_size_flag;
 }

}
