package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_K_0002 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that planner user can add any eye ball QC checks present at global level..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0002");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_K_0002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0002",1);
		//Login as planner
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		Navigator.navigateTo("Eyeball QC");
         TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Audio");
		map.put("Name *", "QCCheck");
		map.put("Label *", "EyeBall_K_02");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
//		TestplanNew.accessTestplanNew().CreateEyeBallQCChecks(map);
		
		//Verify new check is added
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("EyeBall_K_02");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		try{
			if (data.get("EyeBall_K_02").get("Check").equals("OFF"))
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 1, 1);
			
			if (data.get("EyeBall_K_02").get("Check").equals("ON"))
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 0, 1);
		
			}catch(Exception e){
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 0, 1);
				}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0002", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		List<String> list = new ArrayList<String>();
		list.add("QCCheck");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
	}
}

