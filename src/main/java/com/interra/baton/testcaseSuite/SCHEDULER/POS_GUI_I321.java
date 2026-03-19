package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I321 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that Post qc action is working properly with manual submission.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I321");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public POS_GUI_I321(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I321.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		
		HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+"/BatonDump/TestStreams/MXF/10 minutes.mxf");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null");  
		
		String Action = "With file" ; 
		
		HashMap<String, String> Actionmap = new HashMap<String, String>(); 
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QWarning", "ON");
		Actionmap.put("QAction", "Copy file to");
		Actionmap.put("QFileLocation", Path + "quar_1/");
		Actionmap.put("SaveReport", "ON");
		Actionmap.put("Formats", "PDF,XML,XLS,BVR");
		Actionmap.put("Templates", "Detailed Report");
		Actionmap.put("Criteria", "Always");
		
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> innerAlert1 = new HashMap<String, String>();
		innerAlert1.put("Mail", "btnreg11@nda.interrasystems.com");
		innerAlert1.put("CC", "btnreg12@nda.interrasystems.com");
		innerAlert1.put("TCP", Localchecker);
		innerAlert1.put("TCPPost", "1729");
		innerAlert1.put("UDP", Localchecker);
		innerAlert1.put("UDPPort", "1234");
		innerAlert1.put("HTTP", "http://"+Localchecker+":8088");
		innerAlert1.put("Template", "Detailed Alert E-mail");
		innerAlert1.put("Event", "Task is completed");
		
		HashMap<String, String> innerAlert2 = new HashMap<String, String>();
		innerAlert2.put("Mail", "btnreg11@nda.interrasystems.com");
		innerAlert2.put("CC", "btnreg12@nda.interrasystems.com");
		innerAlert2.put("TCP", Localchecker);
		innerAlert2.put("TCPPost", "1729");
		innerAlert2.put("UDP", Localchecker);
		innerAlert2.put("UDPPort", "1234");
		innerAlert2.put("HTTP", "http://"+Localchecker+":8088");
		innerAlert2.put("Template", "Detailed Alert E-mail");
		innerAlert2.put("Event", "File copy or move ends");
		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();
		Alertmap.put("1", innerAlert1);
		Alertmap.put("2", innerAlert2);
		
		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);
		/** Wait till file get completed. **/
        MonitorTask.accessMonitorTask().waitForTaskFinished();
        /** Validate the functionality for move. **/
		int count = 0;
		int flag = 0;
		List<String> quardlist1 = new ArrayList<String>();
		while (count < 30) {
			quardlist1 =  null;
			quardlist1 = SuiteUtility.accessSuiteUtility().searchFiles(new File(Path + "quar_1/"),"(.*)", "pattern");
			
			System.out.println("The value of the quardlist1 list is   " + quardlist1
					+ "The size of the original list is   " + quardlist1.size());
			
			if (quardlist1.size() == 5 && quardlist1.contains("10 minutes_mxf.bvr")
					&& quardlist1.contains("10 minutes.mxf") && quardlist1.contains("10 minutes_mxf.pdf")
					&& quardlist1.contains("10 minutes_mxf.xls") && quardlist1.contains("10 minutes_mxf.xml")){
				this.objBrowser.objTLM.addReport(
						" [ Testcase | executeTestcase ] : working fine for move operation.", 1, "EQ",1, 1);
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Quar 1 list : " + quardlist1, 1);
		this.objBrowser.objTLM.addReport(" [ Testcase::executeTestcase] : working fine for move operation.",1,"EQ", flag, 1);
		
		
		MonitorTask.accessMonitorTask().getReportPreviewClick("10 minutes.mxf");
		WebElement PreviewPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", PreviewPopUp)) {
			if (elem.getText() != null && elem.getText().equals("Action Details")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Clicked on Action Details Tab in Preview PopUp" + " .. ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		int Count = 0;
		WebElement Batonpopup_ReportPreview_ = SuiteUtility.accessSuiteUtility().getBatonPopup();
//		WebElement Batonpopup_ReportPreview_ = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point=\"actionsContainer\"]"));
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", Batonpopup_ReportPreview_)) {
			System.out.println(elem.getText());
			if (elem.getText().contains("copy report")|| elem.getText().contains("copy report")
					|| elem.getText().contains("Copy bvr")|| elem.getText().contains("copy report")|| elem.getText().contains("copy report")
					|| elem.getText().contains("Copy pdf")|| elem.getText().contains("Copy xml")|| elem.getText().contains("Copy xls")
					|| elem.getText().contains("qc")) {
				Count += 1 ;
				this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Info get : " + elem.getText(), 1);
				}
			}
		if(Count == 9){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Post qc action is working properly with manual submission", 1,"EQ", 1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Post qc action is working properly with manual submission", 1,"EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I321.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
//		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Path + "quar_1");
	}
}