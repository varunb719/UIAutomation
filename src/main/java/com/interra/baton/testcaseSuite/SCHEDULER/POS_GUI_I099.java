package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

public class POS_GUI_I099 {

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
		attributeMap.put("SCENARIO","<Verify that Baton profile the  given file from FTP content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I099");
		attributeMap.put("SVN_REVISION","71526");
	}

	public POS_GUI_I099 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I099.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath();
		String Path2 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/WatchDump/watch_1";
		/** Copy file. **/
		SuiteUtility.accessSuiteUtility().filecopy(Path + "/Baton/Baton Customer/JIRA/Eval-Customer/"
				+ "BTN-10997/DV_SD_TTV_218205_AGENT_ODC_1.avi", Path2);  
		/** Schedule the file. **/
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getFTPLocation() 
				+ "WatchDump/watch_1/DV_SD_TTV_218205_AGENT_ODC_1.avi",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		ArrayList<String> list= new ArrayList<String>();
      	list.add("DV_SD_TTV_218205_AGENT_ODC_1.avi");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan099");
		/** Open Testplan. **/
		Testplan.accessTestplan().openTestplan("Testplan099");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		/** Change Required checks */
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		map.put("High Frequency Noise", value);
		map.put("Overmodulation", value);
		map.put("Audio Artifacts", value);
		map.put("Misplaced Channels", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/** Change Required checks */
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		map1.put("Chroma Change", value);
		map1.put("Moire Pattern", value);
		map1.put("Mosquito Noise", value);
		map1.put("Telecine", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map1);
	
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I099.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/WatchDump/watch_1");
		/** Remove TestPlan. */
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan099");
//		Object TaskReport2 = null ;
//		Vector export2 = new Vector();
//		export2.addElement("Testplan099");
//		try{
//			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
//			System.out.println(TaskReport2.toString());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
		
		}

}

