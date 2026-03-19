package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

public class SF_A_928 {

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
		attributeMap.put("SCENARIO","<SF_A_928 : Verify Log is present in z3 log when Smartfolder is imported/Deleted/Switched to Advanced Mode/Resume Watching/Suspend Watching.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_928");
		attributeMap.put("SVN_REVISION","94803");
	}

	public SF_A_928(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_928.",1);
		/*** Register Smart Folder**/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/**Change the Smart folder to Advance mode**/
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    Browser.getBrowserInstance().delay(10);
	    ArrayList<String> lineKeys = new ArrayList<String>();
		lineKeys.add("SmartFolderAutomation");
		lineKeys.add("Advanced mode enabled");
		int validate = 0;
		/**Verify from z3 logs.**/
//		validate = verifyFromz3Logs(lineKeys);
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Logs are publisged in z3 Logs for Switching to Advanced Mode for SF.", 1, "EQ", validate, 1);
		String currentSf_id = getCurrentSmartFolderId();
		Vector<String> params = new Vector<String>();
		params.add(currentSf_id);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Planner.SmartFolders.resumeWatchingByID", params);
		} catch (Exception e) {
			e.printStackTrace();
		}
		lineKeys.clear();
		lineKeys.add("watching resumed");
		lineKeys.add(currentSf_id);
		validate =0;
		validate = verifyFromz3Logs(lineKeys);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Logs are publisged in z3 Logs for Watching resumed.", 1, "EQ", validate, 1);
		/***Suspend Watching for Smart folder**/
		params.clear();
		params.add(currentSf_id);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Planner.SmartFolders.suspendWatchingByID", params);
		} catch (Exception e) {
			e.printStackTrace();
		}
		lineKeys.clear();
		lineKeys.add("suspened");
		lineKeys.add(currentSf_id);
		validate =0;
		validate = verifyFromz3Logs(lineKeys);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Logs are publisged in z3 Logs for Suspend Watching.", 1, "EQ", validate, 1);
		/****Export, then delete the existing SF and further import SF***/
		String id_SF = getCurrentSmartFolderId();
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
			FileUtils.writeStringToFile(new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SmartFolder_928.xml"), exportSF);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in deleting SF .", 1);
		}
		lineKeys.clear();
		lineKeys.add("deleted");
		lineKeys.add(id_SF);
		validate =0;
		validate = verifyFromz3Logs(lineKeys);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Logs are publisged in z3 Logs for Deleting Smart Folder.", 1, "EQ", validate, 1);
		/**Import the Smart Folder.**/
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
					elem.sendKeys(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SmartFolder_928.xml");
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importButton") && elem.getAttribute("value").contains("Import")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Import Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("okButton") && elem.getAttribute("value").contains("OK")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on OK Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Import Popup does not appear. ", 1);
		}
		String imported_SF = getCurrentSmartFolderId();
		lineKeys.clear();
		lineKeys.add("added");
		lineKeys.add(path.replace("/", "\\"));
		validate =0;
		validate = verifyFromz3Logs(lineKeys);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Logs are publisged in z3 Logs for Importing Smart Folder.", 1, "EQ", validate, 1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_928. ",1);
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
		/**Delete the xml file created above**/
		String path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SmartFolder_928.xml";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
	
	/**It is assumed that there is only one SmartFolder present under Folders/SmartFolders and it returns id of this SF**/
	public String getCurrentSmartFolderId() {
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
			id_SF = idArr[1].replace("\"", "");
			id_SF = id_SF.trim();
		} catch (Exception e ) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception in finding ID of Smart Folder : "+id_SF, 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder Id is : "+id_SF, 1);
		return id_SF;
	}
	
	/**It verifies all the data from z3 logs. send the keywords in an array that needs to be verified in one line**/
	public int verifyFromz3Logs(ArrayList<String> strKeys) {
		int flag = 0;
		try {
			File file1 = new File("C:\\Baton\\api_server\\var\\logs\\baton.log");
			BufferedReader in = new BufferedReader(new FileReader(file1));
			String stt;
			List<String> str = new ArrayList<String>();
			while ((stt = in.readLine()) != null) {
				if (stt != null && (stt.toLowerCase().contains("smart folder") || stt.toLowerCase().contains("smartfolder"))) {
					str.add(stt);
				}
			}
			outer : for (int i = 0; i < str.size(); i++) {
				if(flag ==1){
					break outer;
				}
				for(int j=0; j < strKeys.size(); j++) {
					if (str.get(i).contains(strKeys.get(j))) {
						TLM.accessTLM().addReport("z3 logs contains :"+strKeys.get(j), 1);
						flag = 1;
					} else {
						flag =0;
						TLM.accessTLM().addReport("z3 logs does not contains :"+strKeys.get(j), 1);
						break;
					}
				}
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

}