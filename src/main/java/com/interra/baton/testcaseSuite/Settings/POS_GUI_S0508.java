package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0508 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on fresh installation a new setting Do Not Open Verification Report in New Tab gets added under Setup -> Settings -> Miscellaneous -> Report Related Settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0508");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0508(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0508 ..... ", 1);

		ArrayList<String> list = new ArrayList<String>();
		list.add("Do not open Verification Report in new tab");
		list.add("CheckBox");
		list.add("ON");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		innermap.put("Do not open Verification Report in new tab", list);
		map.put("2",innermap);
		Others.accessOthers().editbatonSystemSettings(map);
		Browser.getBrowserInstance().delay(5);
//		  output7_6_4.vtt
		String Path = SuiteUtility.accessSuiteUtility().getFTPLocation()+"TestStreams"+File.separator+"WebVTT1"+File.separator+"output7_6_4.vtt";
//		Folders.accessFolders().scheduleTask(Path,"Global Test Plan" ,"null");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		
		//To open the VR.
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
    	WebElement wb  = parse.getElementObj();
    	WebDriver driver =  Browser.getBrowserInstance().getDriverInstance();
    	
    	int flag = 0;
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
    		if(elem.getText().trim().contains("output7_6_4.vtt")){
    			elem.click();
    			flag = 1;
    			System.out.println("....SUCCESSFULLY CLICKED ON THE LINK....");
    			break;
    		}
    	}
    	Browser.getBrowserInstance().delay(10);
    	Set<String> previousList = driver.getWindowHandles();
    	
		TLM.accessTLM().addReport(" [ Report | TestCase ] : VR Report successfully opened in the same tab", 1, "EQ", (previousList.size() == 1 && flag == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0508 ..... ",
				1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		Navigator.navigateTo("Baton System Settings");
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Do not open Verification Report in new tab");
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().setCheckBox(ele,0);
//		SuiteUtility.accessSuiteUtility().setCheckBox(ele,0);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(1);
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
//		ArrayList<String> list = new ArrayList<String>();
//		list.add("Do not open Verification Report in new tab");
//		list.add("CheckBox");
//		list.add("OFF");
//		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
//		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
//		innermap.put("Do not open Verification Report in new tab", list);
//		map.put("2",innermap);
//		Others.accessOthers().editbatonSystemSettings(map);
	}
}
