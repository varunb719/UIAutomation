package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that sorting on the basis of filename, file format, scheduled at, status and result is working fine on Tasks ->Profile ->Recent Profiles page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W013");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W013 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W013",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/******************** Delete Profile file.. ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		//To profile the files.
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf", new String []{"ALL"});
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
		Navigator.navigateTo("Tasks");
		Navigator.navigateTo("Profiles");
		Browser.getBrowserInstance().delay(3);
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", form)){
			if(elem.getText().contains("File")){
				elem.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		List<String> list = new ArrayList<String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("a", form)){
			if(elm.getAttribute("class").contains("FileNameLink")){
				list.add(elm.getText());
			}
		}
		System.out.println("LIST GOT IS ::::: " + list); 
		if(list.toString().equals("[10 minutes.mxf, HD056849.gxf, Main Hoon Don.mp3]")){
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : File sorted with file format.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : File sorted with file format. Reson " + list.toString(),1,"EQ",1, 0);
		}
		Browser.getBrowserInstance().delay(2);
		WebElement form1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", form1)){
			if(elem.getText().contains("File Format")){
				elem.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		List<String> list2 = new ArrayList<String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("a", form)){
			if(elm.getAttribute("class").contains("FileNameLink")){
				list2.add(elm.getText());
			}
		}
		System.out.println("LIST GOT IS ::::: " + list2); 
		if(list2.toString().equals("[HD056849.gxf, Main Hoon Don.mp3, 10 minutes.mxf]")){
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : File sorted with file format.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : File sorted with file format. Reson " + list2.toString(),1,"EQ",1, 0);
		}
	}
	
    /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W013",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}	
}
