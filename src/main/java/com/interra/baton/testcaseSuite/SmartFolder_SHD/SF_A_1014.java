package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.*;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_1014 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/* Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO",
				"\r\n"
						+ "\r\n"
						+ "Verify that Smart folder settings are getting copied to a new Smart Folder if a Smart Folder is cloned");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_1014");
		attributeMap
		.put("SVN_REVISION",
				"");
	}

	public SF_A_1014(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for SF_A_1014 ..... ",
				1);

		/*** Register a Folder as Smart Folder say SF1*/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";	
		String clonepath1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";	
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(clonepath1);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/***Now Modify each Setting in Smart Folder setting */
		TreeMap<String, String> set=new TreeMap<String, String>();
		TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> map=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
		set.put("Cores per task", "2");
		set.put("Depth level to traverse sub folders","3");
		set.put("Execute pre-qc action after the file is fully written" ,"ON");
		set.put("Retain Smart Folder structure","ON");
		set.put("Retain Folder hierarchy during BCC transfers", "ON");
		set.put("Perform remaining actions, if any action fails", "ON");
		set.put("Perform Atomic File Transfer (First creates a temporary file at destination)", "ON");
		set.put("Report naming convention", "FileName,Date,TaskID");
		set.put("Don't overwrite the files at destination during file transfer", "ON");
		set.put("Ignore subfolder scanning, if error occurs during scan of subfolder","ON"); 
		set.put("Maximum number of parallel content info runs", "1");
		set.put("Consider folder as package","ON");
		set.put("Send notification if no file is scheduled", "ON");
		//		set.put("additionalSettings", "ON");
		set.put("Master file type", "CPL");
		TreeMap<String,String> inneMap1=new TreeMap<String,String>(); 
		TreeMap<Integer,TreeMap<String,String>>out=new TreeMap<Integer,TreeMap<String,String>>();
		inneMap1.put("From", "21:30");
		inneMap1.put("To","23:30");
		out.put(1, inneMap1);
		map.put("Scan smart folder between",out);
		set.put("with main file regex", "[a-p]{2}");
		set.put("For files","Chinese_Zodiac_5min_mezzanine_prores.mov");
		set.put("Related files","Chinese Zodiac LASMIX .wav");
		set.put("Media content", "ON");
		set.put("check for days","Mon");
		set.put("Locate Original Packages", "ON");
		set.put("Enable file operations for Supplemental Package only", "ON");
		System.out.println("The value under the map is    "+map);
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, map);

		/**Create Clone of this Smart Folder Say SF2**/
		TreeMap<String, String> map1 = new TreeMap<String, String>();
		map1.put("Description:", "This is the Clone Smart Folder ");
		map1.put("Select folder:", clonepath1);
		map1.put("Name:", "SF2");
		SmartFolder.accessSmartFolder().cloneSmartFolder(map1, path);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(clonepath1);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
		int flag=0;
		List<WebElement> arr3=SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("editcorespertask");    
		if(arr3.get(0).findElement(By.xpath(".//option[3]")).getText().equals("2")){
			flag++;
		}
		WebElement elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Depth level to traverse sub folders");
		if(elem.getAttribute("value").equals("3")) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Execute pre-qc action after the file is fully written");
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Retain Smart Folder structure");		
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Retain Folder hierarchy during BCC transfers");
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Perform Atomic File Transfer (First creates a temporary file at destination)");
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Ignore subfolder scanning, if error occurs during scan of subfolder");
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Maximum number of parallel content info runs");
		if(elem.getAttribute("value").equals("1")) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Consider folder as package");
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Send notification if no file is scheduled");
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Media content");		
		if(elem.isSelected()) {
			flag++;
		}
		if(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Locate Original Packages").isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getInputElementAfterText("Report naming convention");	
		if(elem.getAttribute("value").contains("FileName,Date,TaskID")) {
			flag++;
		}
		WebElement ele=SuiteUtility.accessSuiteUtility().getSpanElement("with main file regex");
		if(ele.findElement(By.xpath(".//following::input[1]")).getAttribute("value").contains("[a-p]{2}")) {
			flag++;
		}
		ele=SuiteUtility.accessSuiteUtility().getSpanElement("For files");
		if(ele.findElement(By.xpath(".//following::input[2]")).getAttribute("value").contains("Chinese_Zodiac_5min_mezzanine_prores.mov")) {
			flag++;
		}
		ele=SuiteUtility.accessSuiteUtility().getSpanElement("Related files");
		if(ele.findElement(By.xpath(".//following::input[2]")).getAttribute("value").contains("Chinese Zodiac LASMIX .wav")) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Relative path");
		if(elem.isSelected()) {
			flag++;
		}
		elem=SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("CPL");	
		if(elem.isSelected()) {
			flag++;	
		}
		TLM.accessTLM().addReport("All the Settings Specified in SF1 Should be Displayed in SF2",1,"EQ",flag==18?1:0,1);

	}

	public final void cleanState() {

		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SF_A_1014 ..... ",
				1);
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
	}
}