package com.interra.baton.testcaseSuite.Monitor;
import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J383 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify user can re-position More Options column in current Columns.");
		attributeMap.put("JIRA_ID", "BTN");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J383");
		attributeMap.put("SVN_REVISION", "92649");
	}

	public POS_GUI_J383(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J383, .", 1);
		int flag = 0;
		/**Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("VR_F_0345");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase]: Testcase not present initially. ", 1);
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_F_0345");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		Navigator.navigateTo("TASKS");
		MonitorTask.accessMonitorTask().moveFieldUpInOrder("More Options",6);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
//		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table//td[4]//img[contains(@src,'dots-three-vertical.png')]")).size()>0)
//			flag++;
//
//		TLM.accessTLM().addReport("Verification of More options being moved on the third place in the table.", 1, "EQ" , flag, 1);
		
		//clear folder
		//TODO for linux or mac
		String mediaFilePath = Path; // MXF file path
		String token = null; // token can be null or retrieved from session
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "JSON");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "BVR");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XML");
		
		
		flag = 0;
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
//		String baseName = new File(Path).getName().replace(".","_");
		String baseName ="10 minutes.mxf";
		File f = new File(FolderName + File.separator + baseName+".json");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in json", 1, "EQ", 1, flag);
		flag=0;
		
		f = new File(FolderName + File.separator + baseName+".xml");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in xml", 1, "EQ", 1, flag);
		flag=0;
		
		
		f = new File(FolderName + File.separator + baseName+".bvr");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in bvr", 1, "EQ", 1, flag);
		flag=0;
		
		
		f = new File(FolderName + File.separator + baseName+".pdf");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in pdf", 1, "EQ", 1, flag);
		flag=0;
		
		f = new File(FolderName + File.separator + baseName+".xls");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in excel", 1, "EQ", 1, flag);
		flag=0;
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		/**Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		MonitorTask.accessMonitorTask().restoreDefaults();
		
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}