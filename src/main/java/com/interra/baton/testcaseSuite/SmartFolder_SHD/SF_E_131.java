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
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_E_131 {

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
		attributeMap.put("SCENARIO","Verify that setting Master File Type in Smart folder settings remain same on export and import of smart folder");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_127, SF_E_131, SF_E_121");
		attributeMap.put("SVN_REVISION","94803");
	}

	public SF_E_131(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_131.",1);
		/*** Register Smart Folder**/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		
		Browser.getBrowserInstance().delay(5);
		
		/*SF_E_127- Starts*/
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
		String xpath =  "//input[@data-dojo-attach-point='pklfile']";
		
		Boolean flag = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).isSelected();
		
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolders] : PKL radio button found selected in default  ..", 1, "EQ", flag== true?1:0,1);
		
		
		/*SF_E_121- Starts*/
		
		xpath =  "//table[@data-dojo-attach-point='advancedSettingsTable']//input[@data-dojo-attach-point='deltafileop']";
		flag = false;
		flag = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).isSelected();
		
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolders] : Setting Enable file operations for Supplemental Package only is present in S/f advance settings  ..", 1, "EQ", flag== false?1:0,1);
		
		
		/*SF_E_121- Ends*/
		
		
		 
		/*SF_E_127- Starts*/
		
		
		TreeMap<String, String> set=new TreeMap<String, String>();
		TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
		set.put("Master file type","CPL");
		
		
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		
		TreeMap<String, String> currentSf_id = SmartFolder.accessSmartFolder().smartFolderID();
		
		String exportSF = null;
		Vector<String> vect = new Vector<String>();
		vect.add(currentSf_id.get("id"));
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			exportSF = (String) AdminBaton.execute("Planner.SmartFolders.exportSmartFolder", vect);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Smrt Folder xml : "+exportSF);
		try {
			FileUtils.writeStringToFile(new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SF_E_131.xml"), exportSF);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		
		
		SmartFolder.accessSmartFolder().importSmartFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/SF_E_131.xml");
		
		
		SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
		
		 xpath =  "//input[@data-dojo-attach-point='cplfile']";
		
		 flag = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).isSelected();
		
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolders::cloneSmartFolder] : CPL radio button found selected ..", 1, "EQ", flag== true?1:0,1);
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_131. ",1);
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		
	}

}