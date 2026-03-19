package com.interra.baton.testcaseSuite.Settings;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0291 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Info Section in Compact Report is Created for Video, Audio And Container Nodes.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0291");
		attributeMap.put("SVN_REVISION","72451");
	}

	public POS_GUI_S0291 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0291.",1);


		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		
		
		
//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
//		+ "/MXFStreams/10 minutes.mxf","Global Test Plan With all check enable" ,"Normal");

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");

		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");

		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
				if((null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("titleNode") && elem.getText().equals("Container")))
				{
					TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Container > tab to expand ..... ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break outerloop;
				}
			}

		int FileCol = -1;
		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("Check");
			if (FileCol >= 0)
				break;
		}

		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				System.out.println("adding list");
				list.add(objTable.getCellInstance(0, FileCol).getText()); 
			}catch(Exception e){}
		}

		list.remove(0);

		int container_flag = 0;
		for(int i = 0; i < list.size(); i++)
		{
			if(list.get(i).toString().equals("File Size"))
			{
				container_flag++;
			}
		}


		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : < File Size > is present under container tab  ..... ", 1, "EQ", container_flag, 1);

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(20);


		wb = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
				if((null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("titleNode") && elem.getText().equals("Video")))
				{
					TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Video > tab to expand ..... ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break outerloop;
				}
			}

		FileCol = -1;
		list.clear();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("Check");
			if (FileCol >= 0)
				break;
		}

		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				System.out.println("adding list");
				list.add(objTable.getCellInstance(0, FileCol).getText()); 
			}catch(Exception e){}
		}

		list.remove(0);

		int video_flag = 0;
		for(int i = 0; i < list.size(); i++)
		{
			System.out.println(list.get(i).toString());
			if(list.get(i).toString().equals("Frame Rate") || list.get(i).toString().equals("Scan Order"))
			{
				video_flag++;
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : < Frame Rate > and < Scan Order > is present under Video tab  ..... ", 1, "EQ", video_flag, 2);

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(20);

		wb = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
				if((null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("titleNode") && elem.getText().equals("Audio")))
				{
					TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Audio > tab to expand ..... ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break outerloop;
				}
			}

		FileCol = -1;
		list.clear();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("Check");
			if (FileCol >= 0)
				break;
		}

		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				System.out.println("adding list");
				list.add(objTable.getCellInstance(0, FileCol).getText()); 
			}catch(Exception e){}
		}

		list.remove(0);

		int audio_flag = 0;
		for(int i = 0; i < list.size(); i++)
		{
			System.out.println(list.get(i).toString());
			if(list.get(i).toString().equals("Bit Rate") || list.get(i).toString().equals("Sampling Frequency"))
			{
				audio_flag++;
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : < Bit rate > and < Sampling Frequency > is present under Audio tab  ..... ", 1, "EQ", audio_flag, 2);
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0291.",1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		// TODO
		/** Delete Files from FTP Location.*/
		
	}

}