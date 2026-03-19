package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_G_004 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify on one content location: verify that user is able to import zip file of smart folder and there should not be any restrictions on count");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_G_004");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_G_004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for SF_G_004 ..... ",

				1);

		
		
//		Create 10 folders.
		
		TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : Going to create 10 folders to register as Smart Folder", 1);
		
		for(int i = 0;i<10;i++){
			File f = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_G_4_"+i);
			
			f.mkdir();
		}
		
		/*** Go to Folder -> Explorer, select any folder you want to register as Smart Folder  and click on button "Register as Smart Folder". ***/
		String path= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump";

		HashMap<String,HashMap<String,String[]>> filters = new HashMap<String,HashMap<String,String[]>>();
		HashMap<String,String[]> parameters1 = new HashMap<String,String[]>();
		HashMap<String,String[]> parameters2 = new HashMap<String,String[]>();
		parameters1.put("criteria", new String[] {"matches","*"});
		parameters1.put("testplan", new String[] {"ALLFORMATTESTPLAN_NEW",""});
		parameters1.put("priority", new String[] {"Immediate"});
		filters.put("PreQC", parameters1);

		for(int i = 0;i<10;i++){
			HashMap<String,String> SfInfo = new HashMap<String,String>();
			path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_G_4_"+i;
			SfInfo.put("Path", path);	
			String SfId = SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	
			
		}
		
		Navigator.navigateTo("Smart Folders");
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Going to click on master checkbox to select all Smart Folders",1);
		String xPath = "//input[@type='checkbox' and @tabindex='-1']";
		int value = WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath)));
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked Succesfully on Master Checkbox",1, "EQ",value, 1 );
		int exportValue = SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Export");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked Successfully on Export Smart Folder Button",1, "EQ",exportValue, 1 );
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		
		Browser.getBrowserInstance().delay(10);
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		
		ArrayList<String> pathlist = new ArrayList<String>();
		File f = new File(downloadFolderPath);
		String[] fileNames =  f.list();
		for(String i : fileNames){
			if(i.contains(".zip")){
				pathlist.add(downloadFolderPath + File.separator + i);
				break;
			}
		}
		
		Browser.getBrowserInstance().setAPIStepMark(2);
		SmartFolder.accessSmartFolder().importMultiSmartFolders(pathlist);
		Browser.getBrowserInstance().delay(10);
		
		try {
			WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(),
					"closeButtonNode");
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		List<WebElement> list = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//a"));
		for (WebElement elem: list){
			if(elem.getAttribute("href").contains("#Folders/SmartFolders/") && elem.getText().contains("SF_G")){
				flag=flag+1;
				
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User Can import ZIP containg more than 5 Smart folders.",
				1, "EQ", flag, 10);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SF_G_004 ..... ",
				1);
		
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();

		for(int i = 0;i<10;i++){
			String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_G_4_"+i;
			try {
				FileUtils.deleteDirectory(new File(path));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		String downloadFolderPath ="C:\\Users\\"+System.getProperty("user.name")+ "\\Downloads\\TP_Exports";
		ArrayList<String> pathlist = new ArrayList<String>();
		File f = new File(downloadFolderPath);
		String[] fileNames =  f.list();
		for(String i : fileNames){
			if(i.contains(".zip")){
				FileUtils.deleteQuietly(new File(downloadFolderPath + File.separator + i));
			}
		}
	}
}
;