package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify on one content location: Verify user should not be able to import same \"Virtual Smart Folder\" if virtual smart folder with same name is already present.\r\n"
						+ "-with override option is disbaled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_036");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_F_036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_036 ..... ",

				1);

		/** Register Smart Folder **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_036");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);

		String smartFolder_Xml_dump_path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "SF_F_036";
		File file = new File(smartFolder_Xml_dump_path);
		file.mkdirs();
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(smartFolder_Xml_dump_path);

		String virtual_SF_ID = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerVirtualSmartFolder("Virtual_SF_F_036", "Virtual Smart Folder", null).getBody().asString())
						.optString("id", null);
		if (virtual_SF_ID == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Virtual Smart Folder is Not Registered.", 1);
			return;
		}

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_036" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		JSONArray sfIDs = new JSONArray();
		sfIDs.put(virtual_SF_ID);

		/* Export Smart Folder */
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().exportVirtualSmartFolders(sfIDs,
				smartFolder_Xml_dump_path + File.separator + "SF_F_036.xml", null);

		ArrayList<String> sfList = new ArrayList<String>();
		sfList.add(smartFolder_Xml_dump_path + File.separator + "SF_F_036.xml");

		JSONObject jsonObject = new JSONObject();
		jsonObject.put("uploaded_files", sfList);
		jsonObject.put("overwrite", false);
		jsonObject.put("action", "import");
		jsonObject.put("source", "");
		String message = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().importVirtualSmartFolders(jsonObject);
		
		
		JSONObject json = new JSONObject(message);

        // 1) Get the top-level status
        int status = json.getInt("status");
        System.out.println("Status: " + status);

        // 2) Get errors inside response[0].errors[]
        JSONArray responseArr = json.getJSONArray("response");
        JSONObject responseObj = responseArr.getJSONObject(0);

        JSONArray errorsArray = responseObj.getJSONArray("errors");

        // If you want the first error message:
        String firstError = errorsArray.length() > 0 ? errorsArray.getString(0) : "No errors";
		
		TLM.accessTLM().addReport("[Smart Folder] : Appropriate Error is coming while importing same Name Virtual Smart Folders", 1, "EQ", firstError.equals("Virtual Smart folder Virtual_SF_F_036 already exists.") && status == 400 ?1:0,1);
		
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_033..... ", 1);
		/** Delete Task. */
		try {
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_F_036");
		} catch (Exception e) {

		}
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_036"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "SF_F_036");
	}
}
