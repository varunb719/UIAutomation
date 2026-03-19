package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class VR_A_0605 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Behavior of VR when the check for data settings is disable (to be checked in project folder)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0605");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0605(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for VR_A_0605", 1);	
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0605");	
		Testplan.accessTestplan().openTestplan("VR_A_0605");
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		WebElement expand = TestplanOR.getDisplayedElement("EXPAND_ALL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Expand All icon. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(expand), 1);
		WebElement el = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Log Text Information (Closed Captions/Subtitles)");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 0);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams"+File.separator+
				"SunUp" +File.separator + "C-HD-A-1MIN.mpg";
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + 
				"Mpeg2TPTStreams"+File.separator+ "SunUp" +File.separator + "C-HD-A-1MIN.mpg","VR_A_0605","null");
		 String InstallDir = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null);
		// ================= WAIT FOR TASK =================
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		 String installDir = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null);
		
		 String fileName = new File(Path).getName().replace(".", "_");
		 String projectFolderPath = installDir + File.separator + "projects" + File.separator + fileName + "_" + taskID;

		 File projectFolder = new File(projectFolderPath);
		 File[] runFolders = projectFolder.listFiles(File::isDirectory);
		 Arrays.sort(runFolders, (a, b) -> b.getName().compareTo(a.getName())); // latest first

		 String latestRunPath = runFolders[0].getAbsolutePath();
		 String xmlPath = latestRunPath + File.separator + "textreport.xml";
		 File xmlFile = new File(xmlPath);
		 TLM.accessTLM().addReport("[VR_A_0605] Verify textreport.xml is generated in project folder",1,"EQ",xmlFile.exists()?1:0,0);
		System.out.println();
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0605 ..... ", 1);
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0605", null);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}
}
