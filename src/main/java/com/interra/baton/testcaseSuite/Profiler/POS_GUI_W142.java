package com.interra.baton.testcaseSuite.Profiler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W142 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a profile should always take 1 core � local checker is used");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W142, POS_GUI_W143");
		attributeMap.put("SVN_REVISION", "72962");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_W142(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W142.", 1);

		/** To allocate the cores... **/
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();

		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", "4");
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(Localchecker, checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		
		
		/** To delete the old file and folders. **/
		String oldDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			oldDir = "C:\\Baton\\projects";
			}else{
				oldDir = "/Applications/Baton/projects";
			}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);

		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/hantro/Hantro1.mp4";

		/** Profile files. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
			try {
				AdminBaton.execute("Profiles.profileFile", parameters);
			} catch (Exception e) {
				e.printStackTrace();
			}
		
		Profiler.accessProfiler().waitForTaskFinished();

		/** To check for the cpu allocated **/
		int flag = 0;
		File file1 = new File(oldDir);
		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				if (name.contains("Hantro1_mp4")) {
					BufferedReader br = null;
					try {
						String sCurrentLine;
						br = new BufferedReader(new FileReader(oldDir + "\\" + name + "\\checker.cfg"));
						while ((sCurrentLine = br.readLine()) != null) {
							if (sCurrentLine.toString().equals("cpus = 1")) {
								flag = 1;
								break;
							}
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : CPUS successfully found to be equal to 1 for the profiled file ....", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W142.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}