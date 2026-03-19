package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.jsoup.Jsoup;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F284 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that for accessible smart folder, A smart Folder is inaccessible alert is not sent.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F284");
		attributeMap.put("SVN_REVISION", "65230");
	}

	public POS_GUI_F284 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F284.", 1);
		/** Create a temporary location. */
		String newDir = SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				 + "/BatonDump/WatchDump/temp284";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		Browser.getBrowserInstance().delay(10);
		/**Refresh the Directory**/
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on explore registered locations", 1);
				break;
			}
		}
		/**Send Path After clicking.**/
		String refreshPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ "/BatonDump/WatchDump";
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(refreshPath);
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		/**Clicking on Refresh Button**/
		Browser.getBrowserInstance().delay(5);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("FOLDER_BOTTOM_BUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("refreshGridButton") && elem.getText().contains("Refresh")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on REFRESH BUTTON. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
			}
		}
		/** Register a smart folder with resume. */
//		 String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
//				 + "/BatonDump/WatchDump/watch_1";
		 TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		 map.put("Path",new String[]{newDir});
		 map.put("Name:",new String[]{ "SmartFolderAutomation"});
		 SmartFolder.accessSmartFolder().registerSmartFolder(map);
		 ArrayList<String> list=new ArrayList<String>();
		 list.add(newDir);
		 /** Resume watching. */
		 SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, 
				 "Pick up files which have been added in meantime");
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create Alert.  */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		String page = "System Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert284");
		alertInfo.put("When","A smart folder is not accessible");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);		
		/**  Wait for 10 mins.  */
		Browser.getBrowserInstance().delay(200);
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data == null)
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		
		
		String htmlBody = data.get("Message");
		String plainText = Jsoup.parse(htmlBody).text();
		
		TLM.accessTLM().addReport(
				"[REPORT | Testcase] : Correct Test Plan alert Received.",
				1, "EQ", plainText.contains("Event: Task is Completed Alert Name: Alert284. This action performed by admin.")?1:0, 1);
		

		int validationCounter = 0;

		String text = plainText.replaceAll("\\s+", " ").trim();

		/* Regex for dynamic generated-by line AT THE END */
		String generatedAtEndRegex =
		    ".*This e-mail was generated by .+ \\(v .+\\) on " +
		    "\\d{2} [A-Za-z]{3} \\d{2}, \\d{1,2}:\\d{2}:\\d{2} [AP]M\\.$";

		/* 1. Check that mail ENDS with generated-by line */
		if (text.matches(generatedAtEndRegex)) {
		    validationCounter++;
		}

		/* 2. Extract timestamp (optional but safer) */
		String timestampRegex =
		    "\\d{2} [A-Za-z]{3} \\d{2}, \\d{1,2}:\\d{2}:\\d{2} [AP]M\\.";

		int tsIndex = text.lastIndexOf(" on ");
		if (tsIndex != -1) {
		    String timestamp = text.substring(tsIndex + 4).trim();
		    if (timestamp.matches(timestampRegex)) {
		        validationCounter++;
		    }
		}

		System.out.println("Generated-by end validation counter = " + validationCounter);




		TLM.accessTLM().addReport(
				"[REPORT | Testcase] : The time stamps is displayed at the bottom of the mail for task alert.",
				1, "EQ", validationCounter == 2 ? 1 : 0, 1);
		
		
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http.isEmpty()){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
		}
		/**  Get data from TCP.  */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if(tcp.isEmpty()){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
		}
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.isEmpty()){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
		}
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F284.", 1);
		/** Delete above temporary location. */
		String newDir = SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				 + "/BatonDump/WatchDump/temp284";
		File delFile = new File(newDir);
		if(delFile.isDirectory()){
			delFile.delete();
		}else{
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is not exist.", 1);
		}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	}

}
