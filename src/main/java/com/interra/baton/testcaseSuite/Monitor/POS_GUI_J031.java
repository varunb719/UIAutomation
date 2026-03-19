package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J031 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<To verify that the following features #No of Tasks #Tasks per page #Auto refresh #Search #GOTO Comes in every below mention pages #Tasks in progress #Tasks in queue Pages >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J031");
		attributeMap.put("SVN_REVISION","63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J031 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J031.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3"	);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		
//		List<String> allelementList= new ArrayList<String>();
		Set<String> allelementList = new HashSet<>();
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		Browser.getBrowserInstance().delay(50);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			allelementList.add(elem.getText().trim()); 
			}
         int flag=0;
         System.out.println((SuiteUtility.accessSuiteUtility().getValue("\"All Tasks\"")).toLowerCase());
       
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("Summarize Result"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("Result"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"All Tasks\""));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("My Tasks"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("My Groups"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("File"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("Test Plan"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("Status"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("Auto Refresh"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("Cancel"));
        System.out.println(SuiteUtility.accessSuiteUtility().getValue("Change Priority"));
		
		System.out.println("Summarize result  " +  allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Summarize Result")));
		System.out.println("Summarize result  " +  allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Result")));
		System.out.println(" All task  " + allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("\"All Tasks\"")));
		System.out.println("My task " +allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("My Tasks")));
		System.out.println("Group  "+ allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("\"My Groups\"")));
		System.out.println("File " +allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("File")));
		System.out.println("TP "+ allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Test Plan")));
		System.out.println("Status "+allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Status")));
		
		
		
		if(allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Status"))&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Result"))
				&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("\"All Tasks\""))
				&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("My Tasks"))
				&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("\"My Groups\""))
				&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("File"))
				&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Test Plan"))
				&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Summarize Result"))){
			flag=1;
		}
		System.out.println("The value of flag is ssssssss  "+flag);
allelementList.clear();
MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
Browser.getBrowserInstance().delay(50);
for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
		ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
	allelementList.add(elem.getText().trim()); 
	}
if(allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Auto Refresh")) &&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Cancel"))
		&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Change Priority"))
		&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("\"All Tasks\""))
		&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("\"My Groups\""))
		&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("File"))
		&&allelementList.contains(SuiteUtility.accessSuiteUtility().getValue("Test Plan"))
		){
	flag=flag+1;
}
System.out.println("The value of flag is   "+flag);
if (flag==2){
	TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : that all these features are present on this page. ...........", 1, "EQ",flag, 2);
	return;
}
TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] :  that all these features are present on this page. ..........", 1, "EQ",1, 0);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J031.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
