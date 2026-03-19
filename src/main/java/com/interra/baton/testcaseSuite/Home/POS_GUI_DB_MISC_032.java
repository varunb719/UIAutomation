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

public class POS_GUI_DB_MISC_032 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that DB Packing is working properly Using db_packing.py script");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_DB_MISC_032");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_DB_MISC_032(Browser browser) {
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
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_DB_MISC_032", 1);

		String dbBackupPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dbBackupPath);

		String batonDBPakingScriptPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null)
				+ File.separator + "scripts"  +   File.separator + "user_scripts"  +  File.separator + "db_packing.py";

		String pythonPath = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null) + File.separator
				+ "python310" + File.separator + "python.exe";

		TLM.accessTLM().addReport(" [ Report | Testcase ] : Path where DB Packing script will is placed < "
				+ batonDBPakingScriptPath + " >.", 1);
		TLM.accessTLM().addReport(" [ Report | Testcase ] : Python 3 path is < " + pythonPath + " >.", 1);

		int flag = 0;
		try {
			/** Python 3 is required to run db_packing.py **/
			String command = pythonPath + " " + batonDBPakingScriptPath + " --packtype full";
			TLM.accessTLM().addReport(" [ Report | Testcase ] : Command to be execute < " + command + " >.", 1);

			Process process = Runtime.getRuntime().exec(command);

			String line;
			// Read any error messages
			BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
			while ((line = errorReader.readLine()) != null) {
				        System.out.println("LN: " + line);
				  		if (line.trim().contains("INFO - Starting database vacuuming.")
						|| line.trim().contains("INFO - Size before db packing :")
						|| line.trim().contains("INFO - Size after db packing :")
						|| line.trim().contains("INFO - Vacuuming completed successfully")) {
					flag++;
				}
			}

			process.waitFor();

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

		TLM.accessTLM()
				.addReport(" [ EXPECTED RESULT | POS_GUI_DB_MISC_032 ] : 1) DB Should be Packed.\r\n"
						+ "2) Success Info should be reported as\r\n" + " - INFO - Vacuuming complete successfully", 1,
						"EQ", 4, flag);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_DB_MISC_032", 1);

	}
}
