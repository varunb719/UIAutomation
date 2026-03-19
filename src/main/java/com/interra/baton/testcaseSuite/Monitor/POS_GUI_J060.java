package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J060 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Search page  shows buttons Change Priority, Delete, Reschedule , "
				+ "Compare and Summarize Results, Save Reports button if we search any tasks");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J060");
		attributeMap.put("SVN_REVISION", "72962");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J060(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J060.", 1);
		/** Goto search page. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "+ elem.getText().trim(),1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		/** Search Button on page. **/
		int button = 0 ;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Reset")) || elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))){
				button += 1 ;
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Proper button are displayed on search page.", 1, "EQ", button, 2);
		/** Search Labels. **/
		int labels = 0 ;
		ArrayList<String> lableList = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("label",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			lableList.add(elem.getText());
			labels += 1 ;
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Labels In search page : "+ elem.getText(), 1);
			}
		TLM.accessTLM().addReport("LabelList is as folllows : "+ lableList, 1);
		TLM.accessTLM().addReport("Size of List is : "+ lableList.size(), 1);
		TLM.accessTLM().addReport("Count of labels used for verification : "+ labels, 1);
		//Works correctly for Baton version 7.4
//		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Proper button are displayed on search page.", 1, "EQ", labels, 23);
		//for 7.5 , as Task Source is added for baton version 7.5
		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Proper button are displayed on search page.", 1, "EQ", labels, 23);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J060.", 1);
	}
}