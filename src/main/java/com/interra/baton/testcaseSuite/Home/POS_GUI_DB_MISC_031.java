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

public class POS_GUI_DB_MISC_031 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify if Command name is not provided as Restore then Error is reported");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_DB_MISC_031");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_DB_MISC_031(Browser browser) {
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
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_DB_MISC_031", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);

		String batonDBBackupResotreScriptPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null)
				+ File.separator + "scripts" + File.separator + "user_scripts" + File.separator + "db_backup_and_restore.py";

		String pythonPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null) + File.separator
				+ "python310" + File.separator + "python.exe";

		TLM.accessTLM().addReport(" [ Report | Testcase ] : Path where DB Backup & Restore script will is placed < "
				+ batonDBBackupResotreScriptPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Python 3 path is < " + pythonPath + " >.", 1);

		int flag = 0;
		try {
			/** Python 3 is required to run db_backup_and_restore.py **/
			String command = pythonPath + " " + batonDBBackupResotreScriptPath
					+ " --host localhost --port 8080 --file " + dbBackupPath;
			TLM.accessTLM().addReport(" [ Report | Testcase ] : Command to be execute < " + command + " >.", 1);

			Process process = Runtime.getRuntime().exec(command);

			String line;
			// Read any error messages
			BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
			while ((line = errorReader.readLine()) != null) {
				System.out.println(line);
				if (line.trim().contains("db_backup_and_restore.py: error: the following arguments are required: command")) {
					flag++;
				}
			}

			process.waitFor();

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

		TLM.accessTLM().addReport(
				" [ EXPECTED RESULT | POS_GUI_DB_MISC_031 ] : 1. Db Should be not be restored\r\n"
						+ "2. Error Info should be displayed as\r\n"
						+ "db_backup_and_restore.py: error: the following arguments are required: command",
				1, "EQ", 1, flag);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_DB_MISC_031", 1);

	}
}
