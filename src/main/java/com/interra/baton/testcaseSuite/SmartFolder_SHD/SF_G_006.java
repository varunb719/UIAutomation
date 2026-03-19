package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_G_006 {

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
		attributeMap.put("SCENARIO","<Verify that user is not able to import same name smart folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_G_006");
		attributeMap.put("SVN_REVISION","94922");
	}

	public SF_G_006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_G_006 . ", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		/** Register Smart Folder **/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/** Change the Smart folder to Advance mode **/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		/**Export the SmartFolder xml**/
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
			idString = strArr[1];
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
		try {
			FileUtils.writeStringToFile(new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SmartFolder_G006.xml"), exportSF);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/**Import the smart Folder.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		/**Click on Import Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importSmartFolderButton") && elem.getText().contains("Import")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Import Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		WebElement import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(import_popup != null) {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").contains("file") && elem.getAttribute("accept").contains("xml")) {
					elem.sendKeys(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SmartFolder_G006.xml");
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importButton") && elem.getAttribute("value").contains("Import")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Import Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
			int validate = 0;
			validate = SuiteUtility.accessSuiteUtility().verifyToastContent("Error in importing Smart Folder");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder cannot be imported as it is already present. ", 1, "EQ", validate, 1);
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : EXCEPTION : Import Popup does not appear.", 1, "EQ", 1, 0);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Execution initiated for SF_G_006 .",1);
		/**Delete the created Smart Folder**/
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the above Smart Folder xml**/
		try {
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SmartFolder_G006.xml");
		} catch (Exception e) {
			TLM.accessTLM().addReport("[EXCEPTION | executeTestcase] : XML File was not present. ", 1);
		}
	}

}
