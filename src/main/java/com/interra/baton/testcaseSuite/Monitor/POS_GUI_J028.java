package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that search option on Recent Tasks page will be available ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J028");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J028(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J028.", 1);

		// To schedule a file.
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams//MP3";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		
		CommonUtility.getElement("INPUT_SEARCH_BAR").sendKeys("ABC.mxf");
		CommonUtility.getElement("INPUT_SEARCH_BAR").sendKeys(Keys.ENTER);
		
//		for(WebElement elm : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
//			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("searchinput")){
//				elm.sendKeys("ABC.mxf");
//                elm.sendKeys(Keys.ENTER);
//                break;
//			}
//		}
//		
		
		
		
		//To get the searched files.
		List<String> list = new ArrayList<String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-FileName")){
				list.add(elm.getText());
			}
		}

		int flag = 0, flag1 = 0;
		for(String str : list){
			if(str.contains("ABC.mxf")){
				flag = 1;
			}
			if(!(str.contains("ABC.mxf"))){
				flag1 = 1;
			}
		}
		
	
		System.out.println("FLAG " + flag);
		
		System.out.println("FLAG1 " + flag1);

		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_J028  ] : Search option successfully works correctly  ........ ",
				1, "EQ", (flag == 1 && flag1 == 0 ) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J028.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
