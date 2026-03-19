package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_921 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<SF_A_921 : Verify that on disabling 'Send Periodic Reports', other fields like Email, Frequency, Report Type can't be edited.>" + 
									"<SF_A_927 : Verify Log is present in Z3 log when Smart folder is registred.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_921, SF_A_927");
		attributeMap.put("SVN_REVISION","94803");
	}

	public SF_A_921(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_921.",1);
		/*** Register Smart Folder**/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		/**Change the Smart folder to Advance mode**/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/**Navigate back to TASKS Page**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);		
		/****VALIDATION for TEST CASE SF_A_927***/
		String listSF = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			listSF = (String) AdminBaton.execute("Planner.SmartFolders.getSmartFolders", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String[] strArr = null;
		String idString = null;
		String[] idArr = null;
		String id_SF = null;
		try {
			strArr = listSF.split(",");
			idString = strArr[0];
			idArr = idString.split(":");
			id_SF = idArr[1].replace("\"", "").replace("\\\\", "\\");
			id_SF = id_SF.trim();
		} catch (Exception e ) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception in finding ID of Smart Folder : "+id_SF, 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder Id is : "+id_SF, 1);
		/**Look into the Z3 logs.**/
		int flag = 0;
		try {
			File file1 = new File("C:\\Baton\\api_server\\var\\logs\\baton.log");
			BufferedReader in = new BufferedReader(new FileReader(file1));
			String stt;
			List<String> str = new ArrayList<String>();
			while ((stt = in.readLine()) != null) {
				if (stt != null && stt.contains("Smart folder")) {
					str.add(stt);
				}
			}
			for (int i = 0; i < str.size(); i++) {
				System.out.println(str.get(i));
				if (str.get(i).contains(id_SF) &&  str.get(i).contains("created")) {
					flag = 1;
				}
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Proper reporting is done for creating new Smart Folder in z3 logs.",1, "EQ", flag, 1);
		/**Navigate back to Smart Folders***/
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Open the smart folder.***/
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		Browser.getBrowserInstance().delay(5);
		/**Now Click on Periodic Reports button.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("reportsicon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Periodic Reports Option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		
		/**Now Click on Edit button.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("editPeriodicButton") && elem.getText().trim().contains("Edit")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Send periodic Reports Button to turn that OFF. ***/
		outer : for(WebElement ele : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("editperiodicreports")) {
				for(WebElement elem : ElementParser.accessParser().getListOfElements("div", ele)) {
					if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("sliderbutton_sf round")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Toggle switch to turn that off. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						Browser.getBrowserInstance().delay(2);
						break outer;
					}
				}
			}
		}
		/**Now Click on Edit button.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("savePeriodicButton") && elem.getText().trim().contains("Save")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Validate that the other fields are not enabled***/
		flag =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getAttribute("placeholder")&& elem.getAttribute("placeholder").contains("Contact or Mailing list") && !elem.isEnabled()) {
				flag = 1;
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Email Field is not enabled. ", 1, "EQ", flag, 1);
		flag =0;
		/**Validate that the other fields are not enabled***/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("select",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("editperiodicfrequency") && !elem.isEnabled()) {
				flag = 1;
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Periodic Frequency Field is not enabled. ", 1, "EQ", flag, 1);
		/**Validate that the other fields are not enabled***/
		flag =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("editfulltype") && !elem.isEnabled()) {
				flag =1;
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Report Type Field is not enabled. ", 1, "EQ", flag, 1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_921. ",1);
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}