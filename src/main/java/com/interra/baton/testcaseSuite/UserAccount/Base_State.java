package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class Base_State {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Basde State for Testplan Module..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "BaseState");
		attributeMap.put("SVN_REVISION", "64227");
	}

	public Base_State (Browser browser) {
		objBrowser = browser;

		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException 
	 * @throws UnsupportedEncodingException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		/********************************************************************************************************/
		
	
		if(true)
			return;
	
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		


		//Creating Baton Object
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Get Baton Edition.*/
		Object BatonEdition = null ;
		try{
			BatonEdition = AdminBaton.execute("edition", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

		//Upload License first
//		SuiteUtility.accessSuiteUtility().uploadlicense();
//		if(!BatonEdition.toString().trim().equals("Enterprise Edition")){
//			System.out.println("No need to Register Checker as Baton is not Enterprise Edition");		
//		}
//		else{
//			try{
//				AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
//			}
//			catch(Exception e){
//				System.out.println("No checker is registered");
//			}
//			/**
//			 * Register Checker
//			 */
//
//			Vector Checker = new Vector();
//			Checker.addElement(SuiteUtility.accessSuiteUtility().localChecker());
//			Checker.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
//			try{
//				AdminBaton.execute("Setup.Checkers.register", Checker);
//			}catch(Exception e){
//				e.printStackTrace();
//			}
//		}
		//Remove All Content Location 
		try{
			AdminBaton.execute("Setup.ContentLocations.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No content location is registered");
		}



		/** Register Shared Stream Content Location.   */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");


		/** SAS storage Location.*/
		JSONObject obj = new JSONObject();
		obj.put("locName", "Data1TestStreams");
		obj.put("login", "batonQA");
		obj.put("password", "B@70nQ@D#c17");
		obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
		Vector SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
			}
			else{
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "Data1TestStreams");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
				SharedStream.addElement("san");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );

			}
		}catch(Exception e){
			e.printStackTrace();
		}



		/** SATA storage Location.*/
		obj = new JSONObject();
		obj.put("locName", "Data2TestStreams");
		obj.put("login", "batonQA");
		obj.put("password", "B@70nQ@D#c17");
		obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()).toString());
		SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
			}
			else{
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "Data2TestStreams");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()).toString());
				SharedStream.addElement("san");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );

			}
		}catch(Exception e){
			e.printStackTrace();
		}

		
		/**
		 * Shared Location of the  SuiteUtility.accessSuiteUtility().getSharedLocationPath()
		 */

		obj = new JSONObject();
		obj.put("locName", "SharedLocation");
		obj.put("login", "media");
		obj.put("password", "X5b4-NoFriPH");
		obj.put("location", new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath()).toString());
		SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
			}
			else{
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "SharedLocation");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath()).toString());
				SharedStream.addElement("san");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );

			}
		}catch(Exception e){
			e.printStackTrace();
		}



		/**
		 * Shared Location for the FTP 
		 */
		obj = new JSONObject();
		obj.put("locName", "FTPLocation");
		obj.put("login", "btngui");
		obj.put("password", "btngui");
		obj.put("address", new File(SuiteUtility.accessSuiteUtility().getFTPIPAddress()).toString());
		obj.put("servertype", "Standard");
		obj.put("port","21");
		SharedStream = new Vector();
		SharedStream.addElement("ftp");
		SharedStream.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
		}catch(Exception e){
			e.printStackTrace();
		}



		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No Alert to remove");
		}
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles",new Vector());
		}
		catch(Exception e){
			System.out.println("No Profile to delete");
		}
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch(Exception e){
			System.out.println("No Task to delete");
		}
		try{
			AdminBaton.execute("System.UserSettings.BookmarkFolders.removeAllMyBookmarks", new Vector());
		}
		catch(Exception e){
			System.out.println("No BookMark to delete");
		}


		try{
			AdminBaton.execute("Planner.TestPlans.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No TestPlan to delete");
		}
		
		/** Import Testplan.  */
		SuiteUtility.accessSuiteUtility().importTestPlan();
		/** Edit SMTP.
		 *
		 *   */
		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		try{
			SuiteUtility.accessSuiteUtility().clickOKOnPopUP();
		}
		catch(Exception e){

		}
		
		//TP_A_AllFormatTestPlan creation for test cases of A series eg A 100
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_A_AllFormatTestPlan");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();

		Arraylist1.add("Containers");
		Arraylist2.add("Elementary Video Formats");
		Arraylist3.add("Elementary Audio Formats");
		Arraylist4.add("Elementary Image Formats");
		Arraylist5.add("Elementary Text Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		ElementeryFormats.put("Elementary Text Formats", Arraylist5);

		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);
		if(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains("TP_A_AllFormatTestPlan"))
			TLM.accessTLM().addReport("Test plan added succesfully", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport("Test plan creation failed", 1, "EQ", 1, 0);
	
		
		/**
		 * Changing the SMTP Setting 
		 */

		SuiteUtility.accessSuiteUtility().changeSMTPSetting();
		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();	
		try{
			ElementParser elementparser = ElementParser.accessParser()
					.processElementAsForm("TEST_FORM");
			WebElement wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().selectPopupFormButton(wb, "doneButton");
		}catch(Exception e){
			System.out.println("Done Button is not present as it is the second module called");
		}
		Browser.getBrowserInstance().delay(10);

		TreeMap<String,String> usermap;
		usermap = new TreeMap<String, String>();
		usermap.put("Name *", "viewer");
		usermap.put("Login ID *", "viewer");
		usermap.put("Password *", "viewer");
		usermap.put("Confirm Password *", "viewer");
		Accounts.accessAccounts().registerUser(usermap, 1);
		/** Create New Email Alert Template and Edit it. */
		Alerts.accessAlerts().addEmailAlertTemplate("New Template");

		List<String> Subject = new ArrayList<String>();
		Subject.add("event");
		List<String> Attachments = new ArrayList<String>();
		Attachments.add("PDF");
		Attachments.add("XLS");
		Attachments.add("BVR");
		List<String> Description = new ArrayList<String>();
		Description.add("This is New Template Description.");
		List<String> Template = new ArrayList<String>();
		Template.add("Detailed Report");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Attachments", Attachments);
		data1.put("Description", Description);
		data1.put("Report Template", Template);

		Alerts.accessAlerts().editEmailAlertTemplate("New Template",data1);

		//Adding the Auto refresh OFF
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");
		String [] location={"ë®»í˜¸ë®»í˜¸","ë®»í˜¸ë®»í˜¸1","play_±ª³ª¯ªîª","play_1","play_2","play_3","play_upgrade","quar_¥«¹«§«¹«©","quar_1","quar_2","quar_3","quar_upgrade","Quar_뮻호뮻호"
				,"Smart_upgrade","Smart_뮻호뮻호","watch_1","watch_2","watch_3","watch_ÛªÒª","watch_뮻호뮻호1","뮻호뮻호","뮻호뮻호1"};
		for(String loc:location){
			try{
				this.deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/"+loc);
			}
			catch(Exception e){

			}
			
		} 
		
		/********************************************************************************************************/
		/**
		 * Now stopping the VM Checker and DB services
		 */
//		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
//
//			if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server\"", "successfully"))
//				objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",1,1);
//			else {
//				objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",0,1);
//				return;
//			}
//			Browser.getBrowserInstance().delay(3);
//			//Now stopping the Verification Manager
//			if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Verification Manager\"", "successfully"))
//				objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",1,1);
//			else {
//				objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",0,1);
//				return;
//			}
//
//			Browser.getBrowserInstance().delay(3);
//			//Now stopping the Data Base
//			if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Zeo Server\"", "successfully"))
//				objBrowser.objTLM.addReport("STEP: Baton DB Manager Stopped Successfully.", 0,"EQ",1,1);
//			else {
//				objBrowser.objTLM.addReport("STEP: Baton DB Stopped Successfully.", 0,"EQ",0,1);
//				return;
//			}
//			Browser.getBrowserInstance().delay(3);
//			String FilePath =this.getBatonSitePath()+"\\VerificationManager\\lib\\python\\baton\\browser\\skin\\resource\\js\\btn\\btn.js";
//			FileInputStream fis = new FileInputStream(FilePath);
//			String content = IOUtils.toString(fis, Charset.defaultCharset());
//			content = content.replaceAll("timeout : 3000","timeout : 7000");
//			FileOutputStream fos = new FileOutputStream(FilePath);
//			IOUtils.write(content, new FileOutputStream(FilePath), Charset.defaultCharset());
//			fis.close();
//			fos.close();
//			if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Zeo Server\"", "successfully")){
//				objBrowser.objTLM.addReport("STEP: DB Server Started Successfully.", 0,"EQ",1,1);
//			}
//			else {
//				objBrowser.objTLM.addReport("STEP: DB Server Started Successfully.", 0,"EQ",0,1);
//				return;
//			}
//			Browser.getBrowserInstance().delay(60);
//			if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server\"", "successfully")){
//				objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",1,1);
//			}
//			else {
//				objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",0,1);
//				return;
//			}
//			Browser.getBrowserInstance().delay(60);
//			if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Verification Manager\"", "successfully")){
//				objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",1,1);
//			}
//			else {
//				objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",0,1);
//				return;
//			}
//			//For UP services
//			Browser.getBrowserInstance().delay(200);
//			Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
//			Home.accessHome().batonLogin("admin","admin", 1);
//			int count=0;
//			while(count<40){
//				try{
//					if(Browser.getBrowserInstance().getDriverInstance().findElement(By.className("schedulebtn")).isDisplayed()){
//						Browser.getBrowserInstance().delay(10);
//						this.objBrowser.objTLM.addReport("MESS :Post installation is done", 1);
//						break;
//					}
//				}catch (Exception e){
//					count+=1;
//					Browser.getBrowserInstance().delay(25);
//					Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
//					Browser.getBrowserInstance().delay(5);
//				}
//			}
//		}
		
				
		Browser.getBrowserInstance().delay(2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ BASE STATE | cleanState ] : Base State Clean state. ", 1);
	}
	
	public void deleteFileAndFolder(String dirPath) {
        File file = new File(dirPath);
        try {
            if(file.isDirectory()) {
                FileUtils.cleanDirectory(file);
            }
            else {
                if(file.exists()) {
                    file.delete();
                }
                else {
                }
            }
        } catch (IOException e) {
        }
    }

	public String getBatonSitePath() {
		String path = null;
		if(new File("C:/batonSites").exists()){
			return "C:/batonSites";

		}

		if(new File("D:/batonSites").exists()){
			return "D:/batonSites";

		}
		return path;

	}
}

