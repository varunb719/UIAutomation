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
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_929 {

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
		attributeMap.put("SCENARIO","<SF_A_929 : Verify Log is present in z3 log on applying default actions and editing the Global Settings.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_929");
		attributeMap.put("SVN_REVISION","94803");
	}

	public SF_A_929(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_929.",1);
		/***Register Smart Folder**/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String smartFolderId = SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan", "High" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		/** Now Adding the Default Pre QC **/
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap1.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan", "High" });
		outermap.put("Perform these actions:", inneMap1);
		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap, path, "Pre QC");
	    Browser.getBrowserInstance().delay(10);
	    ArrayList<String> lineKeys = new ArrayList<String>();
		lineKeys.add("Pre-QC");
		lineKeys.add("Added default");
//		lineKeys.add(path.replace("/", "\\"));
		lineKeys.add(smartFolderId);
		
		int validate = 0;
		/**Verify from z3 logs.**/
		validate = verifyFromz3Logs(lineKeys);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Logs are publisged in Baton.logs Logs when preQC filter is added in Default Actions.", 1, "EQ", validate, 1);
		/***Navigate to Global Settings.***/
		Navigator.navigateTo("Global Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Click on Edit button**/
		//for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
			//	ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("editSmartSettingsButton") && elem.getText().trim().contains("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
			WebUtility.accessWebUtility().selectFormButton(null, "Edit");
	//	}
		/**Now disable Error checkbox. **/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("label", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("for") && elem.getAttribute("for").contains("edit_errors_error_types")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : clicking on label element to disable checkbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/***Click on Save button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
//				ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("saveSmartSettingsButton") && elem.getText().trim().contains("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		lineKeys.clear();
		lineKeys.add("Filter options changed");
		lineKeys.add("global settings");
		validate = 0;
		/**Verify from z3 logs.**/
		validate = verifyFromz3Logs(lineKeys);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Logs are published in z3 Logs for changing global settings.", 1, "EQ", validate, 1);
		/**Reverting the changes.**/
		/***Navigate to Global Settings.***/
		Navigator.navigateTo("Global Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Click on Edit button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
//				ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("editSmartSettingsButton") && elem.getText().trim().contains("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Errors");
		if(chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : checkbox is already enabled. ", 1);
		} else {
			/**Now enable Error checkbox. **/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("label", 
					ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
				if(null != elem.getAttribute("for") && elem.getAttribute("for").contains("edit_errors_error_types")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : clicking on label element to enable checkbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		}
		/***Click on Save button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
//				ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("saveSmartSettingsButton") && elem.getText().trim().contains("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_929. ",1);
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		/**Reverting the changes.**/
		/***Navigate to Global Settings.***/
		Navigator.navigateTo("Global Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Click on Edit button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
//				ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("editSmartSettingsButton") && elem.getText().trim().contains("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Errors");
		if(chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : checkbox is already enabled. ", 1);
		} else {
			/**Now enable Error checkbox. **/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("label", 
					ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
				if(null != elem.getAttribute("for") && elem.getAttribute("for").contains("edit_errors_error_types")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : clicking on label element to enable checkbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		}
		/***Click on Save button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
//				ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("saveSmartSettingsButton") && elem.getText().trim().contains("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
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
			idString = strArr[1];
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
			
//			try (BufferedReader br = new BufferedReader(new FileReader(file1))) {
//	            String line;
//	            while ((line = br.readLine()) != null) {
//	                // Check if the line contains all the specified keywords
//	                if (line.contains(strKeys.get(0)) && line.contains(strKeys.get(1)) && line.contains(strKeys.get(2))) {
//	                    flag=1;
//	                    break;
//	                }
//	            }
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	        }
			
			
			BufferedReader in = new BufferedReader(new FileReader(file1));
			String stt;
			List<String> str = new ArrayList<String>();
			while ((stt = in.readLine()) != null) {
				if (stt != null && (stt.toLowerCase().contains("smart folder") || stt.toLowerCase().contains("smartfolder") || stt.toLowerCase().contains("filter options"))) {
					str.add(stt);
				}
			}
			outer : for (int i = 0; i < str.size(); i++) {
				if(flag ==1){
					break outer;
				}
				for(int j=0; j < strKeys.size(); j++) {
					if (str.get(i).contains(strKeys.get(j))) {
						TLM.accessTLM().addReport("Baton.log contains :"+strKeys.get(j), 1);
						flag = 1;
					} else {
						flag =0;
//						TLM.accessTLM().addReport("Baton.log does not contains :"+strKeys.get(j), 1);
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