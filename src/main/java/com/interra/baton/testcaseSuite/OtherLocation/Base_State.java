package com.interra.baton.testcaseSuite.OtherLocation;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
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
		attributeMap.put("SCENARIO", "<Base State for SmartFolder_SHD Module..>");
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
		
		if(true){
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			JSONObject obj = new JSONObject();
			/**Register HTTP Content Location*/
		 	obj.clear();
			obj.put("locName", "HTTP_Test");
			obj.put("username", "");
			obj.put("password", "");
			obj.put("host", "192.168.4.98");
			obj.put("protocol", "Http");
			obj.put("port","7272");
			Vector SharedStream = new Vector();
			SharedStream.addElement("http");
			SharedStream.addElement(obj.toJSONString());
			try{
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
			}catch(Exception e){
				e.printStackTrace();
			}
	 
			return;
		}
		//Creating Baton Object
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Get Baton Edition.*/
		Object BatonEdition = null;
		try{
			BatonEdition = AdminBaton.execute("edition", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		//Upload Licnese
//		SuiteUtility.accessSuiteUtility().uploadlicense();
		if(!BatonEdition.toString().trim().equals("Enterprise Edition")){
			System.out.println("No need to Register Checker as Baton is not Enterprise Edition");		
		}
		else{
			try{
				AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
			}
			catch(Exception e){
				System.out.println("No checker is registered");
			}
			/**
			 * Register Checker
			 */

			Vector Checker = new Vector();
			Checker.addElement(SuiteUtility.accessSuiteUtility().getSystemIP());
			Checker.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
			try{
				AdminBaton.execute("Setup.Checkers.register", Checker);
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		
		
		/**Register FTP Nexio Content Location*/
		
		JSONObject obj = new JSONObject();
		obj.put("locName", "FTPLocation_NEXIO");
		obj.put("login", "btngui");
		obj.put("password", "btngui");
		obj.put("address", new File(SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress()).toString());
		obj.put("servertype", "Nexio");
		obj.put("port","21");
		Vector SharedStream = new Vector();
		SharedStream = new Vector();
		SharedStream.addElement("ftp");
		SharedStream.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
		}catch(Exception e){
			e.printStackTrace();
		}

		/**Register FTP SeachangeBML Content Location*/
		obj.clear();
		obj.put("locName", "FTPLocation_BML");
		obj.put("login", "btngui");
		obj.put("password", "btngui");
		obj.put("address", new File(SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress()).toString());
		obj.put("servertype", "SeachangeBML");
		obj.put("port","21");
		SharedStream.clear();
		SharedStream.addElement("ftp");
		SharedStream.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
		}catch(Exception e){
			e.printStackTrace();
		}
		
		/**Register HTTP Content Location*/
//			 	obj.clear();
//				obj.put("locName", "HTTP_Test");
//				obj.put("username", "");
//				obj.put("password", "");
//				obj.put("host", "192.168.4.169");
//				obj.put("protocol", "Http");
//				obj.put("port","7272");
//				SharedStream = new Vector();
//				SharedStream.addElement("http");
//				SharedStream.addElement(obj.toJSONString());
//				try{
//					AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
//				}catch(Exception e){
//					e.printStackTrace();
//				}
		 
		 
		 SharedStream = new Vector();
		SharedStream.addElement("xml");
		try{
				AdminBaton.execute("Setup.Settings.IgnoredFiles.deleteIgnoredFileExtension",SharedStream );
		}catch(Exception e){
			e.printStackTrace();
		}
		
		/**Register AVID Content Location*/
		 obj = new JSONObject();
		obj.put("locName", "AVID1");
		obj.put("username", "Administrator");
		obj.put("workgroup", "AvidWG");
		obj.put("password", "xp2kal1");
		obj.put("location", "\\\\AvidISIS\\Workspace");
		obj.put("unclogin", "avid_user");
		obj.put("uncpassword", "X5b4-NoFriPH");
		obj.put("address", "192.168.4.169");
		obj.put("port","6060");
		SharedStream.clear();
		SharedStream.addElement("AVID");
		SharedStream.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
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
		
//		try{
//			   String CertificatePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+ "doc"+File.separator+"Baton Trial-3cc07b69dc2a.p12";
//				System.out.println("The Path of teh Certicication is   "+CertificatePath);
			   
//			   TreeMap<String, String> HTTP = new TreeMap<String, String>() ;
//			   HTTP.put("Name *", "Administrator ");
//			   HTTP.put("Host/IP *", "192.168.4.169");
//			   HTTP.put("Protocol *", "Http");
//				HTTP.put("Port *", "7272");
////				amap10.put("Username", FilePath);
////				amap10.put("Password", FilePath);
////				
//				ContentLoc.accessContentLoc().registerContentLoaction("Http Server", HTTP, 1);
//				}catch(Exception e){
//					this.objBrowser.objTLM.addReport("[ BASE STATE | Testcases ] : google location not get registered. ", 1,"EQ",0,1);
//					}
//		
//		 SharedStream = new Vector();
//		SharedStream.addElement("xml");
//		try{
//				AdminBaton.execute("Setup.Settings.IgnoredFiles.deleteIgnoredFileExtension",SharedStream );
//		}catch(Exception e){
//			e.printStackTrace();
//		}
		
//		
		
//		try{
//			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
//		}
//		catch(Exception e){
//			System.out.println("No Alert to remove");
//		}
//		try{
//			AdminBaton.execute("Profiles.deleteAllProfiles",new Vector());
//		}
//		catch(Exception e){
//			System.out.println("No Profile to delete");
//		}
//		try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//		}
//		catch(Exception e){
//			System.out.println("No Task to delete");
//		}
//		try{
//			AdminBaton.execute("System.UserSettings.BookmarkFolders.removeAllMyBookmarks", new Vector());
//		}
//		catch(Exception e){
//			System.out.println("No BookMark to delete");
//		}
//
//
//		try{
//			AdminBaton.execute("Planner.TestPlans.removeAll", new Vector());
//		}
//		catch(Exception e){
//			System.out.println("No TestPlan to delete");
//		}
//
//		/** Import Testplan.  */
		SuiteUtility.accessSuiteUtility().importTestPlan();
//		/** Edit SMTP.
//		 *
//		 *   */
//
//		
//		
//		
		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		try{
			SuiteUtility.accessSuiteUtility().clickOKOnPopUP();
		}
		catch(Exception e){
//
		}


		/**
		 * Changing the SMTP Setting 
		 */

//		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();	
//		try{
//			ElementParser elementparser = ElementParser.accessParser()
//					.processElementAsForm("TEST_FORM");
//			WebElement wb = elementparser.getElementObj();
//			WebUtility.accessWebUtility().selectPopupFormButton(wb, "doneButton");
//		}catch(Exception e){
//			System.out.println("Done Button is not present as it is the second module called");
//		}
//		Browser.getBrowserInstance().delay(10);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ BASE STATE | cleanState ] : Base State Clean state. ", 1);
	}


}

