package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0014 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the scenario when a task is scheduled using a test plan ,and that test plan is renamed while task is in queue.>");
		attributeMap.put("JIR_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0014");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0014(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0014", 1);
		Testplan.accessTestplan().copyTestplan("Video Test Plan", "TP_A_0014", "OK");
		String path2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator+
				"Oliver_Data"+File.separator+"Data2"+File.separator+"LargeStreams"+ File.separator+"M2V"+File.separator+"1.5hr_720x576.m2v";
		String path1 =SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator+"Oliver_Data"+
				File.separator+"Data2"+File.separator+"LargeStreams"+ File.separator+"M2V"+File.separator+"0.5hr_1920x1080.m2v";
		String path3 =SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator+"Oliver_Data"+File.separator+"Data2"+
				File.separator+"LargeStreams"+ File.separator+"M2V"+File.separator+"SJ1.m2v";
		// Schedule multiple files
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("TP_A_0014");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
	
		}
		Vector verifyfile2=new Vector();
		verifyfile2.addElement("TP_A_0014");
		verifyfile2.addElement("");
		verifyfile2.addElement("High");
		verifyfile2.addElement(path2);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyfile2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
	
		}
		Vector verifyfile3=new Vector();
		verifyfile3.addElement("TP_A_0014");
		verifyfile3.addElement("");
		verifyfile3.addElement("High");
		verifyfile3.addElement(path3);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyfile3);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
	
		}
		// Rename testplan
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().renamingTestplan("TP_A_0014", "TP_modified");
		// Check that testplan is renamed
		if (Testplan.accessTestplan().isTestplanExists("TP_modified")) {
			TLM.accessTLM().addReport(" [ REPORT |testcase ] :  renamed Test Plan successfully ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT |testcase ]:  renamed  Test Plan successfully ", 1, "EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
      
		// Validate no task remains in queue and all are completed
		int flag = 0;
		WebElement elem = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("img", elem)) 	
		{
			if (ele.getAttribute("src") != null && ele.getAttribute("src").contains("status_finished.svg")) 
			{
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]:File verification completed", 1, "EQ", 1, 1);
			}
		   if(flag==3)
				break;
			}
		TLM.accessTLM().addReport("Report|Testcase]:All tasks processed successfully", 1, "EQ", flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0014", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_modified");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}

	}
}
