package com.interra.baton.testcaseSuite.Profiler;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W123 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that search option on Baton->Tasks->Profile page is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W123");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_W123 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W123.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters1);
				}catch(Exception e){
					e.printStackTrace();
					}
		Vector parameters2 = new Vector();
		parameters2.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()	+ "/GXFStreams/Astral/HD056849.gxf");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters2);
				}catch(Exception e){
					e.printStackTrace();
					}
		Profiler.accessProfiler().waitForTaskFinished();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("searchinput")){
				elm.sendKeys("Main Hoon Don.mp3");
                elm.sendKeys(Keys.ENTER);
                break;
			}
		}
		
		//To get the searched files.
		Browser.getBrowserInstance().delay(10);
		List<String> list = new ArrayList<String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-FileName")){
				list.add(elm.getText());
			}
		}

		int flag = 0, flag1 = 0;
		for(String str : list){
			if(str.contains("Main Hoon Don.mp3")){
				flag = 1;
			}
			if((str.contains("HD056849.gxf"))){
				flag1 = 1;
			}
		}
	
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_W123  ] : search option on Baton->Tasks->Profile page is working fine.",
				1, "EQ", (flag == 1 && flag1 == 0 ) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W123.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
