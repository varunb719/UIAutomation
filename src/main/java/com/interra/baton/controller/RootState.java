package com.interra.baton.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.IOUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class RootState {

	private static volatile RootState objRootState = null;
	/** Baton token id **/
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
	// Creating RMLRPC Baton Object
	XmlRpcClient AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

	public static RootState accessRootState() {
		if (null == objRootState) {
			synchronized (RootState.class) {
				if (null == objRootState) {
					objRootState = new RootState();
				}
			}
		}
		return objRootState;

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * @throws UnsupportedEncodingException
	 *             *
	 ************************/
	@SuppressWarnings("unchecked")
	public void deleteAllContentLocation() {
		// Get all Content Location
		HashMap<String, String> idsMap = RestApiCaller.accessRestApiCaller().getListOfContentLocation(token);
		System.out.println(idsMap);
		if (idsMap.size() > 0) {
			// Delete all Content Location
			ArrayList<String> keyList = new ArrayList<>(idsMap.keySet());
			String returnMsg = RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(keyList, token);
			System.out.println(returnMsg);
			TLM.accessTLM().addReport("All content location delete successfully...", 1, "EQ",
					returnMsg.equals("Deletion Successful.") ? 1 : 0, 1);
		}
	}

	public void registerMultipleContentLocation() throws IOException {
		/** SAS storage Location. */
		TreeMap<String, String> contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "Data1TestStreams");
		contentLoc.put("Login", "batonQA");
		contentLoc.put("Password", "B@70nQ@D#c17");
		contentLoc.put("Location *", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());

		Object returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", contentLoc, token);
		System.out.println(returnjson);

		/** SATA storage Location. */
		contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "Data2TestStreams");
		contentLoc.put("Login", "batonQA");
		contentLoc.put("Password", "B@70nQ@D#c17");
		contentLoc.put("Location *", new File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()).toString());

		returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", contentLoc, token);
		System.out.println(returnjson);

		/** Shared Location */
		contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "SharedLocation");
		contentLoc.put("Login", "media");
		contentLoc.put("Password", "CMmzG^t6HUhw");
		contentLoc.put("Location *", new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath()).toString());
		
		returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", contentLoc, token);
		System.out.println(returnjson);

		/** Shared Location */
		contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "SharedLocation1");
		contentLoc.put("Login", "nasrd");
		contentLoc.put("Password", "X5b4-NoFriPH");
		contentLoc.put("Location *", new File(SuiteUtility.accessSuiteUtility().get88Location()).toString());

		returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", contentLoc, token);
		System.out.println(returnjson);

		/**
		 * Shared Location for the FTP
		 */
		contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "FTPLocation");
		contentLoc.put("Login *", "btngui");
		contentLoc.put("Password *", "btngui");
		contentLoc.put("Address *", new File(SuiteUtility.accessSuiteUtility().getFTPIPAddress()).toString());
		contentLoc.put("Server Type *", "Standard");
		contentLoc.put("Port *", "21");

		returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("FTP", contentLoc, token);
		System.out.println(returnjson);

//		contentLoc = new TreeMap<>();
//		contentLoc.put("Name *", "Data3TestStreams");
//		contentLoc.put("Login", "nasrd");
//		contentLoc.put("Password", "CMmzG^t6HUhw");
//		contentLoc.put("Location *", new File(SuiteUtility.accessSuiteUtility().get88Location()).toString());
//
//		returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", contentLoc, token);
//		System.out.println(returnjson);
	}

	public void TestplanRegisteration() {
		ArrayList<String> tpList = new ArrayList<>();
		File folder = new File(
				SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\DefaultTestPlan");
		// Get a list of files and directories in the folder
		File[] files = folder.listFiles();
		System.out.println(files);

		for (File file : files) {
			if (file.getName().endsWith(".xml")) {
				tpList.add(file.getAbsolutePath());
				TLM.accessTLM().addReport(file.getName() + " testplan importing ...", 1);
				RestApiCaller.accessRestApiCaller().importTestplan(tpList, token);
				tpList = new ArrayList<>();
			}
		}
	}

	public void cleanSharedAndFTPLocationsFolder() {
		// Older Code
//		String[] location = { "play_1", "play_2", "play_3", "play_upgrade", "quar_1", "quar_2", "quar_3",
//				"quar_upgrade", "Smart_upgrade", "watch_1", "watch_2", "watch_3" };
//		for (String loc : location) {
//			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(
//					SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/" + loc);
//			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(
//					SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/BatonDump/WatchDump/" + loc);
//		}
		// Change with check all subfolder inside watchdump and delete all sub folder/files- Garima
  	    String sharedWatchDumpPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump";
		String ftpWatchDumpPath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "/BatonDump/WatchDump";

	    deleteSubFoldersInPath(sharedWatchDumpPath);
	    deleteSubFoldersInPath(ftpWatchDumpPath);
	    Browser.getBrowserInstance().getDriverInstance().manage().deleteAllCookies();
	}

	private void deleteSubFoldersInPath(String parentPath) {
	    File watchDumpDir = new File(parentPath);

	    if (watchDumpDir.exists() && watchDumpDir.isDirectory()) {
	        File[] subDirs = watchDumpDir.listFiles(File::isDirectory);
	        if (subDirs != null) {
	            for (File dir : subDirs) {
	                SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dir.getAbsolutePath());
	            }
	        }
	    }
	}
	public void changeSMTPServerSettings() {
		HashMap<String, Object> SMTPSettings = new HashMap<>();
		SMTPSettings.put("Baton Email Id *", "btnreg4@nda.interrasystems.com");
		SMTPSettings.put("SMTP Server *", "192.168.4.181");
		SMTPSettings.put("Port *", 25);
		SMTPSettings.put("Security *", "none");
		RestApiCaller.accessRestApiCaller().updateSMTPSettings(SMTPSettings, token);
	}

	public void stopStartServices() {
		/********************************************************************************************************/
		/**
		 * Now stopping the VM Checker and DB services
		 */
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
			if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server\"", "successfully"))

				TLM.accessTLM().addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 1, 1);
			else {
				TLM.accessTLM().addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 0, 1);
				return;
			}
			Browser.getBrowserInstance().delay(3);
			// Now stopping the Verification Manager
			if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Verification Manager\"",
					"successfully"))
				TLM.accessTLM().addReport("STEP: Verification Manager Stopped Successfully.", 0, "EQ", 1, 1);
			else {
				TLM.accessTLM().addReport("STEP: Verification Manager Stopped Successfully.", 0, "EQ", 0, 1);
				return;
			}
			Browser.getBrowserInstance().delay(3);
			// Now stopping the Data Base
			if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Zeo Server\"", "successfully"))
				TLM.accessTLM().addReport("STEP: Baton DB Manager Stopped Successfully.", 0, "EQ", 1, 1);
			else {
				TLM.accessTLM().addReport("STEP: Baton DB Stopped Successfully.", 0, "EQ", 0, 1);
				return;
			}
			Browser.getBrowserInstance().delay(3);
			String FilePath = "C:\\Baton\\frontend\\baton\\resource\\js\\btn\\btn.js";
			FileInputStream fis;
			try {
				fis = new FileInputStream(FilePath);
				String content = IOUtils.toString(fis, Charset.defaultCharset());
				content = content.replaceAll("timeout : 3000", "timeout : 7000");
				FileOutputStream fos = new FileOutputStream(FilePath);
				IOUtils.write(content, new FileOutputStream(FilePath), Charset.defaultCharset());
				fis.close();
				fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

			if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Zeo Server\"", "successfully")) {
				TLM.accessTLM().addReport("STEP: DB Server Started Successfully.", 0, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("STEP: DB Server Started Successfully.", 0, "EQ", 0, 1);
				return;
			}
			Browser.getBrowserInstance().delay(60);
			if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server\"",
					"successfully")) {
				TLM.accessTLM().addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 0, 1);
				return;
			}
			Browser.getBrowserInstance().delay(60);
			if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Verification Manager\"",
					"successfully")) {
				TLM.accessTLM().addReport("STEP: VM Server Started Successfully.", 0, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("STEP: VM Server Started Successfully.", 0, "EQ", 0, 1);
				return;
			}
			// For UP services
			Browser.getBrowserInstance().delay(200);
			Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
			Home.accessHome().batonLogin("admin", "admin", 1);
			int count = 0;
			while (count < 40) {
				try {
					if (Browser.getBrowserInstance().getDriverInstance().findElement(By.className("schedulebtn"))
							.isDisplayed()) {
						Browser.getBrowserInstance().delay(10);
						TLM.accessTLM().addReport("MESS :Post installation is done", 1);
						break;
					}
				} catch (Exception e) {
					count += 1;
					Browser.getBrowserInstance().delay(25);
					Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
					Browser.getBrowserInstance().delay(5);
				}
			}
		}
	}

	public void removeAllAlerts() {
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport("No Alert to remove.", 1);
		}
	}

	public void deleteAllProfiles() {
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			System.out.println("No Profile to delete");
		}
	}

	public void deleteAllTasks() {
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			System.out.println("No Task to delete");
		}
	}

	public void removeAllMyBookmarks() {
		try {
			AdminBaton.execute("System.UserSettings.BookmarkFolders.removeAllMyBookmarks", new Vector());
		} catch (Exception e) {
			System.out.println("No BookMark to delete");
		}
	}

	public void registerNewUser() {
		HashMap<String, String> usermap = new HashMap<>();
		usermap.put("Name *", "viewer");
		usermap.put("Login ID *", "viewer");
		usermap.put("Password *", "viewer");
		usermap.put("Confirm Password *", "viewer");
		RestApiCaller.accessRestApiCaller().addUserAccount(usermap, token);
	}

	public void addEmailAlertsTemplate() {
		HashMap<Object, Object> innerJson = new HashMap<Object, Object>();
		innerJson.put("id", "");
		innerJson.put("name", "New Template");
		innerJson.put("description", "This is New Template Description.");
		innerJson.put("report_template_id",
				RestApiCaller.accessRestApiCaller().getGivenReportTemplateId("Detailed Report", token));
		innerJson.put("from_id", "");
		innerJson.put("reply_to_id", "");
		innerJson.put("mail_subject", "${Alert.event} ");
		innerJson.put("salutation", "");
		innerJson.put("attach_pdf", true);
		innerJson.put("attach_xls", true);
		innerJson.put("attach_bvr", true);
		innerJson.put("is_upgraded", false);
		innerJson.put("show_icons", true);
		innerJson.put("report_name_convention", "%FileName%");
		innerJson.put("conclude_at_end", true);
		innerJson.put("type", "task");

		RestApiCaller.accessRestApiCaller().addEmailTemplate(innerJson, token);
	}

	public void CreateTestplanFromScratch() {
		// TP_A_AllFormatTestPlan creation for test cases of A series eg A 100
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
		if (Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains("TP_A_AllFormatTestPlan"))
			TLM.accessTLM().addReport("Test plan added succesfully", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport("Test plan creation failed", 1, "EQ", 1, 0);
	}

	public void registerLDAPServer() {
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=Administrator,CN=Users,DC=Btnqa,DC=Ent,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");

		Accounts.accessAccounts().registerLDAPServer(data);
	}

	public void editRegisterLDAPServer() {
		HashMap<String, String> data2 = new HashMap<String, String>();
		data2.put("Port", "389");
		data2.put("SSL", "OFF");
		data2.put("Bind DN", "CN=Administrator,CN=Users,DC=Btnqa,DC=Ent,DC=com");
		data2.put("Bind password", "CMmzG^t6HUhw");

		HashMap<String, String> MoreSetting = new HashMap<String, String>();
		MoreSetting.put("Search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
		MoreSetting.put("Search scope", "sub");
		MoreSetting.put("Login attribute", "cn");
		MoreSetting.put("Principal ID prefix", "ldap.");
		MoreSetting.put("ID attribute", "cn");
		MoreSetting.put("Title attribute", "cn");
		MoreSetting.put("Group search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
		MoreSetting.put("Group search scope", "sub");
		MoreSetting.put("Group ID attribute", "cn");
		MoreSetting.put("Group title attribute", "cn");
		MoreSetting.put("Group members DN", "distinguishedName");
		MoreSetting.put("Baton role attribute", "title");
		MoreSetting.put("Group attribute for baton role", "description");
		Accounts.accessAccounts().editRegisterLDAPServer(data2, MoreSetting, "Save");
	}
}
