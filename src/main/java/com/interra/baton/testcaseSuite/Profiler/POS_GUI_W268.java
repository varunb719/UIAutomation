package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W268 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton shows Atom Presence=colr, clap, nclc, field, pasp, "
				+ "chan if user profile the stream. >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W268");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W268 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W268.",1);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path + "/MP4Streams/Ad.mp4",new String []{"ALL"});
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		ArrayList<String> list= new ArrayList<String>();
      	list.add("Ad.mp4");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan268");
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan268");
		Testplan.accessTestplan().selectTestplanSection("MP4");
		HashMap<String, ArrayList<String>> map4 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value4 = new ArrayList<String>();
		value4.add("Check");
		map4.put("Atom Presence", value4);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map4);
		ElementParser restrictparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
    	WebElement wb = restrictparser.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
    		if(elem.getText().equals("Select an Option")){
    			WebUtility.accessWebUtility().clickElement(elem);
    			break;
    			}
    		}
    	ArrayList<String> list1 = new ArrayList<String>(); 
    	ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
    	WebElement wb1 = DropDown.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb1)){
    		if(elem.getAttribute("aria-label") != null){
    			list1.add(elem.getText());
    			}
    		}
    	System.out.println("List 1 : " + list1);
    	TLM.accessTLM().addReport(" [ REPORT | Testcase] : Dropdown List : "+list1,1);	
//    	if(list1.toString().equals("[Select an Option, nclc, clap, fiel, pasp, chan, colr, nclx]")){
    	if(list1.toString().equals("[Select an Option, chan, clap, colr, fiel, nclc, nclx, pasp]")){
    		TLM.accessTLM().addReport(" [ REPORT | Testcase] : Baton shows Atom Presence=colr, clap, nclc, field, pasp, "
				+ "chan if user profile the stream.",1, "EQ",1, 1);	
    	}else{
    		TLM.accessTLM().addReport(" [ REPORT | Testcase] : Baton shows Atom Presence=colr, clap, nclc, field, pasp, "
				+ "chan if user profile the stream.",1, "EQ",0, 1);	
    	}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W268.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan268");
	}
}
