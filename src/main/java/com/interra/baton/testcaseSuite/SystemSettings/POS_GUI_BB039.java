package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BB039 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Now PDF of New REST API doc will not be present in Baton Folder and link for doc will also not present");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB039");
	}

	public POS_GUI_BB039(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB039", 1);
		String currentVersion = SuiteUtility.accessSuiteUtility().getBatonVersion();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : REST API Doc displayed. ", 1, "EQ",
				this.isVersionAtLeast(currentVersion, "9.3") == true ? 1 : 0, 1);
		if(this.isVersionAtLeast(currentVersion, "9.3") == true) {
			String drive = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null);
			String docsPath = drive + File.separator + "Docs";
			File folder = new File(docsPath);
			String[] files = folder.list();
			int flag = 0;
			for (String fileName : files) {
				System.out.println(fileName);
				if (fileName.endsWith(".pdf")) {
					flag = 1;
				}
			}
			/*** Validate the REST API Doc displayed. **/
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : REST API Pdf doc should not be available from 9.2 Onwards. ", 1, "EQ", flag, 0);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB039", 1);

	}

	public boolean isVersionAtLeast(String version, String baseline) {
		String[] vParts = version.split("\\.");
		String[] bParts = baseline.split("\\.");

		int length = Math.max(vParts.length, bParts.length);
		for (int i = 0; i < length; i++) {
			int v = i < vParts.length ? Integer.parseInt(vParts[i]) : 0;
			int b = i < bParts.length ? Integer.parseInt(bParts[i]) : 0;
			if (v > b)
				return true;
			if (v < b)
				return false;
		}
		return true;
	}
}