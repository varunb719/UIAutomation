package com.interra.baton.testcaseSuite.Home;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebDriver;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_DB_MISC_024 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that User is able to Take Backup of Database using mentioned Script");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_DB_MISC_024");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_DB_MISC_024(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	@SuppressWarnings("deprecation")
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_DB_MISC_024", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);

		String batonDBBackupResotreScriptPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null)
				+ File.separator + "scripts" + File.separator+ "user_scripts"+ File.separator + "db_backup_and_restore.py";

		String pythonPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null) + File.separator
				+ "python310" + File.separator + "python.exe";

		TLM.accessTLM().addReport(
				" [ Report | Testcase ] : Path where DB Backup will be done is < " + dbBackupPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Path where DB Backup & Restore script will is placed < "
				+ batonDBBackupResotreScriptPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Python 3 path is < " + pythonPath + " >.", 1);

		String formattedDateTime = null;
		String formattedDateTime1 = null;
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy-HH-mm-ss");
		try {
			/** Python 3 is required to run db_backup_and_restore.py **/
			String command = pythonPath + " " + batonDBBackupResotreScriptPath + " backup --backupfolder "
					+ dbBackupPath;
			TLM.accessTLM().addReport(" [ Report | Testcase ] : Command to be execute < " + command + " >.", 1);
			LocalDateTime now = LocalDateTime.now();
			Process process = Runtime.getRuntime().exec(command);
			process.waitFor();
			LocalDateTime nowNew = now.plusSeconds(1);
			formattedDateTime = now.format(formatter);
			formattedDateTime1 = nowNew.format(formatter);

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		long finalsize = 0, finalsize1 = 0;
		File f = new File(dbBackupPath + File.separator + "full_backup_" + formattedDateTime);
		File f1 = new File(dbBackupPath + File.separator + "full_backup_" + formattedDateTime1);
		if (f.exists() || f1.exists()) {
			flag++;
			if (f.exists()) {
				finalsize = f.length();
			}
			if (f1.exists()) {
				finalsize = f1.length();
			}
		}

		try {

			String command = pythonPath + " " + batonDBBackupResotreScriptPath + " backup --backupfolder "
					+ dbBackupPath;
			TLM.accessTLM().addReport(" [ Report | Testcase ] : Command to be execute < " + command + " >.", 1);
			LocalDateTime now = LocalDateTime.now();
			Process process = Runtime.getRuntime().exec(command);
			process.waitFor();
			LocalDateTime nowNew = now.plusSeconds(1);
			formattedDateTime = now.format(formatter);
			formattedDateTime1 = nowNew.format(formatter);

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

		File f2 = new File(dbBackupPath + File.separator + "full_backup_" + formattedDateTime);
		File f3 = new File(dbBackupPath + File.separator + "full_backup_" + formattedDateTime1);
		if (f2.exists() || f3.exists()) {
			flag++;
			if (f2.exists()) {
				finalsize1 = f2.length();
			}
			if (f3.exists()) {
				finalsize1 = f3.length();
			}
		}

		if (finalsize == finalsize1)
			flag++;

		TLM.accessTLM().addReport(
				" [ EXPECTED RESULT | POS_GUI_DB_MISC_024 ] : Backup Should be Done at mentioned Path with Name as <full_backup_<Date_time of Backup> and Full Backup of DB Should be Done.",
				1, "EQ", 3, flag);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_DB_MISC_024", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);
	}
}
