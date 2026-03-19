package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I269 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can schedule all files from a folder over local content location");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I269");
		attributeMap.put("SVN_REVISION","70947");
	}

	public POS_GUI_I269(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I269.",1);
		
		/** To register a local content Location **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		map = new TreeMap<String, String>();
		map.put("Location *", Path);
		map.put("Name *", "Local");
		ContentLoc.accessContentLoc().registerContentLoaction("san", map, 1);

		/** To schedule a file from the local folder **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+"\\MP3", "Global Test Plan", "Normal");
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(30);
		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("FileNameLink")) {
				list.add(elem.getText());
			}
		}
		System.out.println("List :::" + list );
		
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
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_I269 ] : All the files from the folder successfully got schediled", 1, "EQ", (flag == 4) ? 1 : 0, 1);
		}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I269.", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String[] contentLocArr = {"Local"};
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);

	}
}
