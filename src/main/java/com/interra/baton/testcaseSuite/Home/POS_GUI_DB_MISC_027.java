package com.interra.baton.testcaseSuite.Home;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebDriver;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_DB_MISC_027 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that backup is not done if Non exist path is provided");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_DB_MISC_027");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_DB_MISC_027(Browser browser) {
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
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_DB_MISC_027", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);

		String wrongPath = "Z:\\ftp\\backup_Test";

		String batonDBBackupResotreScriptPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null)
				+ File.separator + "scripts" +  File.separator + "user_scripts"  +  File.separator + "db_backup_and_restore.py";

		String pythonPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null) + File.separator
				+ "python310" + File.separator + "python.exe";

		TLM.accessTLM().addReport(
				" [ Report | Testcase ] : Path where DB Backup will be done is < " + dbBackupPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Path where DB Backup & Restore script will is placed < "
				+ batonDBBackupResotreScriptPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Python 3 path is < " + pythonPath + " >.", 1);

		int flag = 0;
		try {
			/** Python 3 is required to run db_backup_and_restore.py **/
			String command = pythonPath + " " + batonDBBackupResotreScriptPath + " backup --backupfolder " + wrongPath;
			TLM.accessTLM().addReport(" [ Report | Testcase ] : Command to be execute < " + command + " >.", 1);

			Process process = Runtime.getRuntime().exec(command);

			String line;
			// Read any error messages
			BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
			while ((line = errorReader.readLine()) != null) {
				if (line.trim().contains(
						"Exception: pg_dump: error: could not open output file \"Z:\\ftp\\backup_Test\\full_backup_")
						&& line.trim().contains("\": No such file or directory")) {
					flag++;
				}
			}

			process.waitFor();

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

		TLM.accessTLM().addReport(
				" [ EXPECTED RESULT | POS_GUI_DB_MISC_027 ] : Backup Should be not be Done and proper Error should be reported as Exception: pg_dump: error: could not open output file \"D:\\ftp\\backup_Test\\full_backup_*\": No such file or directory",
				1, "EQ", 1, flag);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_DB_MISC_027", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);
	}
}
