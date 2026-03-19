package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J196 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that User Column Should Also Available on Task in progress page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J196");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J196(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J196.", 1);

        MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks in Progress");

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("User");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		
        String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();
		Folders.accessFolders().scheduleTask(Path + "TestStreams/LargeStream", "General eXchange Format (GXF) Test Plan" ,"Normal");
		
		Browser.getBrowserInstance().delay(8);
// 		To get the list of the task and user
//      MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks/Tasks/Progress");
        Navigator.navigateTo("Tasks in Progress");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        Browser.getBrowserInstance().delay(4);
		Map<String, String> map = new HashMap<String, String>();
		String key = null;
		String val = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-FileName")) {
				System.out.println("Key text is : "+ elm.getText());
				key = elm.getText();
			}
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-User")) {
				System.out.println("Val text is : "+ elm.getText());
				val = elm.getText();
			}
			if (null != key && null != val) {
				map.put(key, val);
			}
		}

		TLM.accessTLM().addReport("MAP GOT IS " + map, 1);
		String Edition = "";
		Edition = SuiteUtility.accessSuiteUtility().batonEdition();
		
		int flag = 0;
		if (Edition.equals("BATONENTERPRISE")) {
		    if (map.get("LargeStream.264") != null && map.get("LargeStream.264").contains("Administrator")) {
		        flag++;
		    } else if (map.get("296163103.gxf") != null && map.get("296163103.gxf").contains("Administrator")) {
		        flag++;
		    }
		}		
		if (Edition.equals("BATONSTANDARD")) {
		    if (map.get("LargeStream.264") != null && map.get("LargeStream.264").contains("Anonymous")) {
		        flag++;
		    } else if (map.get("296163103.gxf") != null && map.get("296163103.gxf").contains("Anonymous")) {
		        flag++;
		    }
		}
		TLM.accessTLM().addReport("FLAG VALUE " + flag, 1);
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J196 ] :  An Option to Display the name of User Who Submitted the Job on All Tasks Page successfully displayed.... � ..........",
				1, "EQ", (flag>=1)?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J196.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}