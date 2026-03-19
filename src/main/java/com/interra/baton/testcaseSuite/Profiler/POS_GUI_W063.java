package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W063 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that auto refresh feature is not working on Profile page if auto refresh feature is disabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W063");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_W063 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W063", 1);
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/Astral" ;
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "/C2614501.gxf",new String []{"ALL"});
		

		int flag1 = 0;
		try {
			WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("a", form)) {
				if(elm.getAttribute("class").contains("FileNameLink")  && elm.getText().contains("C2614501.gxf")){
					flag1 = 1;
					break;
				}
			}
		} 
		catch (Exception e) {
			System.out.println("EXCEPTION FOUND");
		}
		
		System.out.println("FLAG1 is " + flag1);

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
	    WebUtility.accessWebUtility().refreshBrowser();
		int flag2 = 0;
		try {
			WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("a", form)) {
				if(elm.getAttribute("class").contains("FileNameLink")  && elm.getText().contains("C2614501.gxf")){
					flag2 = 1;
					break;
				}
			}
		} 
		catch (Exception e) {
			System.out.println("EXCEPTION FOUND");
		}

		System.out.println("FLAG2 is " + flag2);
		
		TLM.accessTLM().addReport("[ REPORT | POS_GUI_J019 ] : auto refresh feature is not working on Profile page if auto refresh feature is disabled.",
				1, "EQ", (flag1 == 0 &&  flag2 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W063.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}