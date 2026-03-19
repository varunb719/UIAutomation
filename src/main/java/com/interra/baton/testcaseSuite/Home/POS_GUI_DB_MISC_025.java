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

public class POS_GUI_DB_MISC_025 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that backup is not run if any param value is incorreclty provided");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_DB_MISC_025");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_DB_MISC_025(Browser browser) {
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
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_DB_MISC_025", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);

		String batonDBBackupResotreScriptPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null)
				+ File.separator + "scripts"  + File.separator + "user_scripts"  +  File.separator + "db_backup_and_restore.py";

		String pythonPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null) + File.separator
				+ "python310" + File.separator + "python.exe";

		TLM.accessTLM().addReport(
				" [ Report | Testcase ] : Path where DB Backup will be done is < " + dbBackupPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Path where DB Backup & Restore script will is placed < "
				+ batonDBBackupResotreScriptPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Python 3 path is < " + pythonPath + " >.", 1);

		String localhost  = SuiteUtility.accessSuiteUtility().getSystemIP();
		int flag = 0;
		try {
			/** Python 3 is required to run db_backup_and_restore.py **/
			String command = pythonPath + " " + batonDBBackupResotreScriptPath + " backup --backupfolder "
					+ dbBackupPath + " --host "+ localhost +" --port 8080";
			TLM.accessTLM().addReport(" [ Report | Testcase ] : Command to be execute < " + command + " >.", 1);

			Process process = Runtime.getRuntime().exec(command);

			String line;
			// Read any error messages
			BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
			while ((line = errorReader.readLine()) != null) {
				if (line.trim().contains(
						"psycopg2.OperationalError: connection to server at \""+localhost+"\", port 8080 failed: received invalid response to SSL negotiation: H")) {
					flag++;
				}
			}

			process.waitFor();

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

		File folder = new File(dbBackupPath);
		File[] files = folder.listFiles();
		System.out.println(files);
		System.out.println(files.length);
		if (files == null || files.length == 0) {
			flag++;
		}

		TLM.accessTLM().addReport(
				" [ EXPECTED RESULT | POS_GUI_DB_MISC_025 ] : Backup Should be not be Done and proper Error should be reported as psycopg2.OperationalError: connection to server at localhost , port 8080 failed: received invalid response to SSL negotiation: H",
				1, "EQ", 2, flag);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_DB_MISC_025", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);
	}
}
