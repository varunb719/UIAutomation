package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class UNICODE_POS_GUI_W012 {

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
		attributeMap.put("SCENARIO","<Verify that �Delete Profile� button on the Profile ->Recent Profiles page is working fine if selected file is named in Unicode chars>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_W012"  );
		attributeMap.put("SVN_REVISION","71047");
	}

	public UNICODE_POS_GUI_W012 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_W012.",1);
		
		/******************** Profile a file ********************/
		String Path =  SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/UniCodeMP3/¥«¹«§.mxf";
		Folders.accessFolders().profileTask(Path,new String []{"ALL"});
		Browser.getBrowserInstance().delay(60);
		
		
		String [] deleteProfiletask = {"¥«¹«§.mxf"};
		Profiler.accessProfiler().deleteProfileTask(deleteProfiletask, 1);
		int flag = 1;
		try{
    		ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
        	WebElement wb  = parse.getElementObj();
    		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
    			if(elem.getText().trim().equals("¥«¹«§.mxf")){
    				flag = 0;
    				break;
    				}
    			}
    		}catch(Exception e ){}
    	this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Baton is able to delete the unicode name file profiled", 1, "EQ",flag,1);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_W012.",1);
	}

}
