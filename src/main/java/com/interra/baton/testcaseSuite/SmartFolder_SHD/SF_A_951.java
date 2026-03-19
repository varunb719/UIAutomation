package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_951 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify  URL added to Baton health page alerts:Smart Folder scanning disabled: folder page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_951");
		attributeMap.put("SVN_REVISION","73889");
		attributeMap.put("Edition", "NotStandard");
	}
	public SF_A_951(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_951 ..... ",1);
		/*** Register Smart Folder ***/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1"+File.separator+"SF_A_951";
		File file = new File(path);
		if(!file.exists()){
			file.mkdirs();
		}
		else {
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
			file.mkdirs();
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			return;
		}
		// Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id id " + smartfolderid.get("id"));

		ArrayList<String> list = new ArrayList<String>();
		list.add("J2CVideo");
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		JSONArray ja = new JSONArray();
		ja.add(array);

		JSONObject param1 = new JSONObject();
		param1.put("coresPerTask", "4");
		param1.put("priority", "high");
		param1.put("testplan",  "Global Test Plan");

		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", "PreQC_J2C");
		main.put("match", "all");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		list = new ArrayList<String>();
		list.add("J2CVideo");
		obj = new JSONObject();
		array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		ja = new JSONArray();
		ja.add(array);
		param1 = new JSONObject();
		//		param1.put("convention", "%FileName%.%FileExt%");
		//		param1.put("destination", path);
		action = new JSONObject();
		action.put("params", param1);
		action.put("type", "delete");
		// To add copy report action

		actionarray = new JSONArray();
		actionarray.add(action);
		main = new JSONObject();
		main.put("name", "PostQC_J2CVideo");
		main.put("match", "any");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());
		filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1");
		Browser.getBrowserInstance().delay(60);
		
		/** Now resume watching*/
		Vector<Object> v= new Vector<Object>();
		v.add(smartfolderid.get("id"));
		v.add(true);
		try{
			AdminBaton.execute("Planner.SmartFolders.resumeWatchingByID",v );
		}catch(Exception e){
			System.out.println(e.getMessage());
			e.printStackTrace();
		}	
		Browser.getBrowserInstance().delay(30);
//		/** Now Suspend watching*/
//		v= new Vector<Object>();
//		v.add(smartfolderid.get("id"));
//		//		v.add(true);
//		try{
//			AdminBaton.execute("Planner.SmartFolders.suspendWatchingByID",v );
//		}catch(Exception e){
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//		}	
		
		/*** New code ***/
		//Verify the alert
		int count = 0;
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		
		list = new ArrayList<String>();
		list =Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		
		count = 0;
		for (String str : list) {
			if (str.contains("Unable to scan "+path)) {
				count++;
				break;
			}
		} 

//		WebUtility.accessWebUtility().refreshBrowser();
//		Browser.getBrowserInstance().delay(10);
//		ElementParser parser = ElementParser.accessParser().processElementAsForm("HEALTH_SMART_FOLDER");
//		WebElement elem = parser.getElementObj();
//		for(WebElement elements : ElementParser.accessParser().getListOfElements("td", elem)){
//			System.out.println(elements.getText());
//			// if(elements.getText().contains("Smart Folder inaccessible ") Previously written code 
//			if(elements.getText().contains("Smart Folder: SF_A_951 is not accessible.") && elements.getAttribute("title")!=null && elements.getAttribute("title").contains("SF_A_951")){
//				count++;
//				for(WebElement link : ElementParser.accessParser().getListOfElements("a", elements)){
//					if(link.getText().equals("Click here")){
//						TLM.accessTLM().addReport("Cliked on Click Here to rectify problem link",1,"EQ", WebUtility.accessWebUtility().clickElement(link), 1);
//						break ;
//					}
//				}
//			}
//
//		}

		//		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
		//		int count = 0;
		//		outer : for(int i = 0; i<=10;i++){
		//			ElementParser parser = ElementParser.accessParser().processElementAsForm("BATONHEALTH_SYSTEMALERT");
		//			WebElement elem = parser.getElementObj();
		//			for(WebElement elements : ElementParser.accessParser().getListOfElements("div", elem)){
		//				System.out.println(elements.getText());
		//				// if(elements.getText().contains("Smart Folder inaccessible ")
		//				if(elements.getText().contains("Smart Folder: SF_A_951 is not accessible.") && elements.getAttribute("title")!=null && elements.getAttribute("title").contains("SF_A_951")){
		//					count++;
		//					for(WebElement link : ElementParser.accessParser().getListOfElements("a", elements)){
		//						if(link.getText().equals("Click here")){
		//							this.objBrowser.objTLM.addReport("Cliked on Click Here to rectify problem link",1,"EQ", WebUtility.accessWebUtility().clickElement(link), 1);
		//							break outer;
		//						}
		//					}
		//				}
		//				
		//			}
		//			Browser.getBrowserInstance().delay(20);
		//			WebUtility.accessWebUtility().refreshBrowser();
		//		}
		//		
		//		
		
		TLM.accessTLM().addReport("System Alert is coming when smart folder is made inaccessible by deleting Folder",1,"EQ", count, 1);
		//Validate in new window
//		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("Click here");
//		for (WebElement el : elem) {
//			if (el.isDisplayed()) {
//				int ret = WebUtility.accessWebUtility().clickElement(el);
//				this.objBrowser.objTLM.addReport("Able to click on "+ "\'Click Here\'", 1, "EQ", ret, 1);
//				break;
//			}
//		}
		String dynamicValue = path.replace("/", "\\");
		String xpath = "//td[contains(text(), '" + dynamicValue + "')]/a";
		int ret = WebUtility.accessWebUtility().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
		this.objBrowser.objTLM.addReport("Able to click on "+ "\'Click Here\'", 1, "EQ", ret, 1);
				
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
	
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		
		Browser.getBrowserInstance().delay(5);
//		ArrayList<String> previousList = new ArrayList<String>();
//		String previous = objBrowser.getDriverInstance().getWindowHandle();
//		previousList.add(previous);
//		Browser.getBrowserInstance().delay(5);
//		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
//			objBrowser.getDriverInstance().switchTo().window(winHandle);
//		}
		ElementParser  parser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement elem1 = parser1.getElementObj();
		int flag=0;
		for(WebElement elements : ElementParser.accessParser().getListOfElements("a", elem1)){
			if(elements.getText().equals("SF_A_951")){
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("User is redirected to Smart Folder page after clicking on Click Here To rectify link on Baton Healt Page",1,"EQ", flag, 1);		
		//After All work is done 
//		if(!Browser.getBrowserInstance().getDriverInstance().getWindowHandle().equals(previous))
//			objBrowser.getDriverInstance().close();
//		// Switch back to original browser (first window)
//		objBrowser.getDriverInstance().switchTo().window(previous);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_951 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){

		}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1";
		String dest = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1_1";
		File newName = new File(path);
		File oldName  = new File(dest);
		if(oldName.renameTo(newName)) {
			System.out.println("renamed");
		} else {
			System.out.println("Error");
		}
	}

}
