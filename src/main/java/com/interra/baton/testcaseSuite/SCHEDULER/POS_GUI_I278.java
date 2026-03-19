package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I278 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can schedule all files from a folder over shared content location");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I278");
		attributeMap.put("SVN_REVISION","70947");
	}

	public POS_GUI_I278(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I278.",1);
		
		/** To get the shared location path **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/MP3";
		
		/** To profile a file from the local folder **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams3 = new Vector();
		verifyFileParams3.addElement(Path);
		try {
			AdminBaton.execute("Profiles.profileFolder", verifyFileParams3);
		}
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get profiled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		/** To get the list of all the profiled file **/
		Profiler.accessProfiler().gotoProfiler();
		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("FileNameLink")) {
				list.add(elem.getText());
			}
		}

		System.out.println("List :::" + list);
		
		int flag = 0;
		if(list.contains("aBcSDf.ts")){
			flag++;
		}
		if(list.contains("ABC.mxf")){
			flag++;
		}
		if(list.contains("abc.h264")){
			flag++;
		}
		if(list.contains("ABC")){
			flag++;
		}
		
		System.out.println("value of flag " + flag);
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_I278 ] : All the files from the folder successfully got schediled", 1, "EQ", flag, 4);
		}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I278.", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}