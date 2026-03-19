package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_935 {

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
		attributeMap.put("SCENARIO","<Verify that a new Option to “Rename” a newly created Virtual Smart Folder has been added in Baton when logged in with Admin , Planner and User Login roles and user should be able to rename the Virtual Smart Folders.>");
		attributeMap.put("JIRA_ID", "BTN-32350");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_935");
		attributeMap.put("SVN_REVISION","94803");
	}

	public SF_A_935(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_935.",1);
		/**Delete all previous smart folders**/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		/*** Register Virtual Smart Folder**/
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_935" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		/**Navigate back to TASKS Page**/
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("Virtual Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Now Click on More Option**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("threeverticaldots")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on More Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		
		/**Now Verify for Rename in options dropdown**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj())) {
			if(null != elem.getText() && elem.getText().contains("Rename")) {
				flag = 1;
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Rename Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Rename Option is present when Smart Folder is in Advanced Mode for ADMIN User. ", 1, "EQ", flag, 1);
		/**Enter the name and description for Rename**/
		WebElement popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("name")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking in the textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				elem.clear();
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys("RenameSmartFolder");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name is set in Textbox. ", 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Clicking on OK Button**/
		popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("renameSf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Rename button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Verify name of Existing smart Folder.**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Folders/SmartFolders")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart folder name element found.", 1);
				if(elem.getText().trim().contains("RenameSmartFolder")) {
					flag =1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name has been updated. ", 1, "EQ", flag, 1);
		/**Export the SmartFolder xml**/
		String listSF = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			listSF = (String) AdminBaton.execute("Planner.SmartFolders.getVirtualSmartFolders", new Vector());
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
			id_SF = idArr[1].replace("\"", "");
			id_SF = id_SF.trim();
		} catch (Exception e ) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception in finding ID of Smart Folder : "+id_SF, 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder Id is : "+id_SF, 1);
		String exportSF = null;
		Vector<String> vect = new Vector<String>();
		vect.add(id_SF);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			exportSF = (String) AdminBaton.execute("Planner.SmartFolders.exportSmartFolder", vect);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Smrt Folder xml : "+exportSF);
		flag =0;
		if (null != exportSF && exportSF.contains("RenameSmartFolder")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Renamed name is present in exported xml. ", 1, "EQ", flag, 1);
		/**Logout and Login as Planner**/
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("planner", "planner", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("Virtual Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Now Click on More Option**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("threeverticaldots")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on More Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		
		/**Now Verify for Rename in options dropdown**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj())) {
			if(null != elem.getText() && elem.getText().contains("Rename")) {
				flag = 1;
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Rename Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Rename Option is present when Smart Folder is in Advanced Mode for ADMIN User. ", 1, "EQ", flag, 1);
		/**Enter the name and description for Rename**/
		popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("name")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking in the textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				elem.clear();
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys("RenameSmartFolder_Planner");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name is set in Textbox. ", 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Clicking on OK Button**/
		popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("renameSf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Rename button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Verify name of Existing smart Folder.**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Folders/SmartFolders")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart folder name element found.", 1);
				if(elem.getText().trim().contains("RenameSmartFolder_Planner")) {
					flag =1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name has been updated. ", 1, "EQ", flag, 1);
		/**Export the SmartFolder xml**/
		listSF = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			listSF = (String) AdminBaton.execute("Planner.SmartFolders.getVirtualSmartFolders", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		strArr = null;
		idString = null;
		idArr = null;
		id_SF = null;
		try {
			strArr = listSF.split(",");
			idString = strArr[0];
			idArr = idString.split(":");
			id_SF = idArr[1].replace("\"", "");
			id_SF = id_SF.trim();
		} catch (Exception e ) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception in finding ID of Smart Folder : "+id_SF, 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder Id is : "+id_SF, 1);
		exportSF = null;
		vect = new Vector<String>();
		vect.add(id_SF);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			exportSF = (String) AdminBaton.execute("Planner.SmartFolders.exportSmartFolder", vect);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Smrt Folder xml : "+exportSF);
		flag =0;
		if (null != exportSF && exportSF.contains("RenameSmartFolder_Planner")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Renamed name by PLANNER is present in exported xml. ", 1, "EQ", flag, 1);
		/**Logout and Login as USER**/
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("user", "user", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("Virtual Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Now Click on More Option**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("threeverticaldots")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on More Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		
		/**Now Verify for Rename in options dropdown**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj())) {
			if(null != elem.getText() && elem.getText().contains("Rename")) {
				flag = 1;
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Rename Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Rename Option is present when Smart Folder is in Advanced Mode for ADMIN User. ", 1, "EQ", flag, 1);
		/**Enter the name and description for Rename**/
		popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("name")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking in the textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				elem.clear();
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys("RenameSmartFolder_User");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name is set in Textbox. ", 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Clicking on OK Button**/
		popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("renameSf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Rename button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Verify name of Existing smart Folder.**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Folders/SmartFolders")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart folder name element found.", 1);
				if(elem.getText().trim().contains("RenameSmartFolder_User")) {
					flag =1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name has been updated. ", 1, "EQ", flag, 1);
		/**Export the SmartFolder xml**/
		listSF = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			listSF = (String) AdminBaton.execute("Planner.SmartFolders.getVirtualSmartFolders", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		strArr = null;
		idString = null;
		idArr = null;
		id_SF = null;
		try {
			strArr = listSF.split(",");
			idString = strArr[0];
			idArr = idString.split(":");
			id_SF = idArr[1].replace("\"", "");
			id_SF = id_SF.trim();
		} catch (Exception e ) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception in finding ID of Smart Folder : "+id_SF, 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder Id is : "+id_SF, 1);
		exportSF = null;
		vect = new Vector<String>();
		vect.add(id_SF);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			exportSF = (String) AdminBaton.execute("Planner.SmartFolders.exportSmartFolder", vect);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Smrt Folder xml : "+exportSF);
		flag =0;
		if (null != exportSF && exportSF.contains("RenameSmartFolder_User")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Renamed name by PLANNER is present in exported xml. ", 1, "EQ", flag, 1);
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_935. ",1);
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("RenameSmartFolder_User");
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

