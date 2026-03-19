package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class SF_A_825 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that on fresh setup, tester is able to register a SF using bookmark tab from different location......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_825");
		attributeMap
				.put("SVN_REVISION",
						"76706");
	}

	public SF_A_825(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_825 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		
		Folders.accessFolders().addBookMark(path);
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

//Go to Book Mark Page 
		
		if(path.startsWith("ftp://btngui@")){
			System.out.println("Running Smart Folder Test cases is of FTP location");
		}
		else{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				path=path.replaceAll("/", "\\\\");
			System.out.println("The smart Folder Path is    "+path);
			}
			else{
				System.out.println("Code is running in Mac");
			}
			
		}
		
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(10);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Bookmarks")){
            WebUtility.accessWebUtility().clickElement(elem);  				
			}	
		}
	Browser.getBrowserInstance().delay(10);
	int flag2=0;
	for(WebElement elem:ElementParser.accessParser()
			.getListOfElements(
					"div",
					ElementParser.accessParser()
							.processElementAsForm("CENTER_FORM")
							.getElementObj())){
		System.out.println("The Value of the Path is   "+elem.getText());
		if(elem.getText().equalsIgnoreCase(path)){
			flag2=1;
			break;
		}
		
	}


//Now go to Smartfolder Page 
	SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");

	Browser.getBrowserInstance().delay(10);
	for (WebElement element : ElementParser.accessParser()
			.getListOfElements(
					"div",
					ElementParser.accessParser()
							.processElementAsForm("HEADER_SETTING")
							.getElementObj())) {
		if (null != element.getAttribute("data-dojo-attach-point")
				&& element.getAttribute("data-dojo-attach-point").equals(
						"dropDownButton")) {
			element.click();
			this.objBrowser.objTLM
					.addReport(
							"MESS : Home | Click on Right Side Drop Down button in header Section",
							1);
		}
	}
	// To Check in Master need to do it as
	for (WebElement element : ElementParser.accessParser()
			.getListOfElements(
					"div",
					ElementParser.accessParser()
							.processElementAsForm("HEADER_SETTING")
							.getElementObj())) {
		if (null != element.getAttribute("data-dojo-attach-point")
				&& element.getAttribute("data-dojo-attach-point").equals(
						"upButton")) {
			element.click();
			this.objBrowser.objTLM
					.addReport(
							"MESS : Home | Click on Right Side Up button in header Section",
							1);
		}
	}


int flag=0;
	int fileName = -1;
	int pathName = -1;
	for (WebElement elem : ElementParser.accessParser().getListOfElements(
			"table",
			ElementParser.accessParser()
					.processElementAsForm("SEARCHTABLE").getElementObj())) {
		Table objTable = new Table(elem);
		fileName = objTable.getColIdxOfHeader("Name");
		pathName = objTable.getColIdxOfHeader("Folder Path");
		if (fileName > 0 && pathName > 0)
			break;
	}
	List<WebElement> l = new ArrayList<WebElement>();
	l = ElementParser.accessParser().getListOfElements(
			"table",
			ElementParser.accessParser()
					.processElementAsForm("SEARCHTABLE").getElementObj());
	l.remove(0);
	for (WebElement elem : l) {
		Table objTable = new Table(elem);
         System.out.println("The value of the text is  "+objTable.getTextOfCell(0, pathName));
		if (objTable.getTextOfCell(0, pathName).equalsIgnoreCase(path)) {
	      flag=1;
	      break;

		}
	}

if(flag==1  && flag2==1){
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Smart Folder ] :MESS :the tester should be able to proceed for SF registration process with all the details. And able to register Smart Folders......................"
					 + " .. ", 1, "EQ", 1, 1);
	

}
else{
this.objBrowser.objTLM.addReport(
		" [ REPORT | Smart Folder ] :MESS :the tester should be able to proceed for SF registration process with all the details. And able to register Smart Folders....................."
				 + " .. ", 1, "EQ", 0, 1);
}

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_825 ..... ",
						1);
		/**  Delete Task. */
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		  SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		  String s[]= {"\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\watch_1"};
		  try{
Folders.accessFolders().deleteBookMark(s);
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  
		  
		  }
}
