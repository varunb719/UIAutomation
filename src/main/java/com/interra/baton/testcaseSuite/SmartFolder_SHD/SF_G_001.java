package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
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

public class SF_G_001 {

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
		attributeMap.put("SCENARIO","<Verify that user is able to export smart folders (single/multiple) through button export ( Zip file should get export in case of multiple folders ).>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_G_001");
		attributeMap.put("SVN_REVISION","94922");
	}

	public SF_G_001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_G_001 . ", 1);
		/** Delete Task. */
		
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		 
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
		/**Deleting all the data in TP_Exports folder in Downloads***/
	//	String dlocation = "C:" + File.separator + "Users" + File.separator + System.getProperty("user.name")+ File.separator + "Downloads" + File.separator + "TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(dlocation);
		/** Register Smart Folder **/
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/** Change the Smart folder to Advance mode **/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		/** Register Smart Folder **/
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";
		map.clear();
		map.put("Path", new String[] { path1 });
		map.put("Name:", new String[] { "SmartFolderAutomationOther" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/** Change the Smart folder to Advance mode **/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path1);
		/**Navigate to Smart Folders Again**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Export the SmartFolder xml**/
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Name");
		if(elem!= null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on the Master checkbox to select both the smart Folders. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			Browser.getBrowserInstance().delay(2);
			if(! elem.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on the checkbox ONCE Again to select both the smart folders.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
			}
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox not found. Hence, smart Folders are not selected. ", 1);
		}
		/**Clicking on Export button**/
		for(WebElement element : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").contains("multipleSFExport") && element.getText().trim().contains("Export")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Export button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(element), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Validating the exported smart folders**/
		Browser.getBrowserInstance().delay(10);
		String downloadname = "";
		File dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getAbsolutePath().replaceFirst("[.][^.]+$", "");	
			SuiteUtility.accessSuiteUtility().unzip(f.getAbsolutePath(), f.getParent());
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Unzipping done from:" + f.getAbsolutePath()+" to "+f.getParent(),1);
		}
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> smartFolderlist = new ArrayList<String>();
		smartFolderlist.add("SmartFolderAutomationOther");
		smartFolderlist.add("SmartFolderAutomation");
		for(String fname : smartFolderlist)
		{
			File f = new File(dir + File.separator + fname + ".xml");
			System.out.println(f.getAbsolutePath());
			if (f.exists())
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported smart Folder: " + fname, 1, "EQ", 1, 1);
			else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification failed for exported smart folder: " + fname, 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Execution initiated for SF_G_001 .",1);
		/**Delete the created Smart Folder**/
		try{
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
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
		//SuiteUtility.accessSuiteUtility().deleteFileAndFolder("C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+File.separator+"Downloads"+File.separator+"TP_Exports");
	
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	
	}

}
