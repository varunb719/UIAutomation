package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0779 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to search tasks with errors for Mandarin language from Search page.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0779"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0779 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0779.", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan","VR_A_0779");
		Testplan.accessTestplan().openTestplan("VR_A_0779");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0779.", 1);

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("Language", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		String file_name="A Chinese girl confronts a rude boy who turns out to be his twin brother _ Chinese Short Film - YouTube (360p).mp4";
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+ "/Baton Regression/BatonQA/StreamsforPriorityRegression/LID_Streams/QA_Download_7.4/chinese/true/"+file_name;
		/************* Schedule a file *******************/
		Folders.accessFolders().scheduleTask(path,"VR_A_0779","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		TreeMap<String , String> map1= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map2=new TreeMap<String, ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Language");
		map2.put("Audio", list);
		MonitorTask.accessMonitorTask().searchTasks(map1,map2, "ON");
		
		Browser.getBrowserInstance().delay(3);
		int flag=0;
		WebElement el=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'"+file_name+"')]"));
		if(el.isDisplayed()){
			flag=1;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : File having Mandarin error is shown.",1,"EQ",flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0779.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_A_0779");
	}
}
