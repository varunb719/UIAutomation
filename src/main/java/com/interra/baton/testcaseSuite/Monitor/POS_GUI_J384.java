package com.interra.baton.testcaseSuite.Monitor;
import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J384 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify user can re-position More Options column in current Columns foro Tasks in review screen.");
		attributeMap.put("JIRA_ID", "BTN");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J384");
		attributeMap.put("SVN_REVISION", "92649");
	}

	public POS_GUI_J384(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J384, .", 1);
		/**Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		int flag = 0;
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
		Navigator.navigateTo("Search");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().equals("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked Search Button on Bottom panel.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		MonitorTask.accessMonitorTask().moveFieldUpInOrder("More Options",6);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		Navigator.navigateTo("Search");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().equals("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked Search Button on Bottom panel.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
//		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table//td[4]//img[contains(@src,'dots-three-vertical.png')]")).size()>0)
//			flag++;
//
//		TLM.accessTLM().addReport("Verification of More options being moved on the third place in the table.", 1, "EQ" , flag, 1);
		
		//clear folder
		//TODO for linux or mac
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "JSON Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "BVR Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "Excel Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "XML Report");
		Browser.getBrowserInstance().delay(5);
		
		
		flag = 0;
		File f = new File(path + File.separator + "10 minutes_mxf"+".json");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in json", 1, "EQ", 1, flag);
		flag=0;
		
		f = new File(path + File.separator + "10 minutes_mxf"+".xml");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in xml", 1, "EQ", 1, flag);
		flag=0;
		
		
		f = new File(path + File.separator + "10 minutes_mxf"+".bvr");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in bvr", 1, "EQ", 1, flag);
		flag=0;
		
		
		f = new File(path + File.separator + "10 minutes_mxf"+".pdf");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in pdf", 1, "EQ", 1, flag);
		flag=0;
		
		f = new File(path + File.separator + "10 minutes_mxf"+".xls");
		if(f.exists())
			flag++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in excel", 1, "EQ", 1, flag);
		flag=0;
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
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
		Navigator.navigateTo("Search");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().equals("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked Search Button on Bottom panel.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		MonitorTask.accessMonitorTask().restoreDefaults();
	}
}