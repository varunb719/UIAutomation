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

public class SF_F_037 {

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
				"Verify on one content location: Verify user should be able to import same 'Virtual Smart Folder' if virtual smart folder with same name is already present."
				+ "-with override option is enabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_037");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_F_037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_037 ..... ",

				1);

		/** Register Smart Folder **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_037");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copy = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_037_copy");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy);
		String move = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_037_move");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(move);

		String smartFolder_Xml_dump_path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "SF_F_037";
		File file = new File(smartFolder_Xml_dump_path);
		file.mkdirs();
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(smartFolder_Xml_dump_path);

		String virtual_SF_ID = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerVirtualSmartFolder("Virtual_SF_F_037", "Virtual Smart Folder", null).getBody().asString())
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

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_037" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_037" });
		outermap.put("VirtualSmartFolder", innemap4);
		
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		

		JSONArray sfIDs = new JSONArray();
		sfIDs.put(virtual_SF_ID);

		/* Export Smart Folder */
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().exportVirtualSmartFolders(sfIDs,
				smartFolder_Xml_dump_path + File.separator + "SF_F_037.xml", null);
		
		String res_del = RestApiCaller.accessRestApiCaller().deleteAllFiltersOfVirtualSmartFolder("Virtual_SF_F_037", null);
		TLM.accessTLM().addReport("All Virtual Smart Folders Filters Deleted Successfully. ", 1, "EQ", res_del.equals("All Virtual Smart Folders Filters Deleted Successfully.")?1:0, 1);
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_037" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_F_037" });
		outermap.put("VirtualSmartFolder", innemap4);
		
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { move });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		

		ArrayList<String> sfList = new ArrayList<String>();
		sfList.add(smartFolder_Xml_dump_path + File.separator + "SF_F_037.xml");

		JSONObject jsonObject = new JSONObject();
		jsonObject.put("uploaded_files", sfList);
		jsonObject.put("overwrite", true);
		jsonObject.put("action", "import");
		jsonObject.put("source", "");
		String message = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().importVirtualSmartFolders(jsonObject);
		
		
		JSONObject json = new JSONObject(message);

        // 1) Get the top-level status
        int status = json.getInt("status");
        System.out.println("Status: " + status);
        
        TLM.accessTLM().addReport("[Smart Folders] :  Able To Import Virtual Smart Folders when overwrite option in enabled.", 1, "EQ", status == 200 ?1:0,1);
        
        String id_virtual_sf = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().getIDOfVirtualSmartFolder("Virtual_SF_F_037");
		// Get the raw JSON string from API
		String virtual_smartFolder_details = RestApiCaller.accessRestApiCaller().getVirtualSmartFolderDetails(id_virtual_sf);
		
		JSONObject root_main = new JSONObject(virtual_smartFolder_details);
		JSONObject filters = root_main.getJSONObject("filters");
		
		int flag =0;
	    for (String event : filters.keySet()) {

	        JSONArray arr = filters.getJSONArray(event);

	        for (int i = 0; i < arr.length(); i++) {
	            JSONObject filterObj = arr.getJSONObject(i);

	            // --- Extract actions ---
	            JSONArray actions = filterObj.getJSONArray("actions");
	            System.out.println("Actions for event " + event + ":");
	            System.out.println(actions.toString(4));
	            JSONObject actions_qc  = (JSONObject) actions.get(0);
	            if(actions_qc.get("type").equals("qc") || actions_qc.get("type").equals("copy")) {
	            	flag++;
	            }
	            
	            
	            // --- Extract expressions ---
	            JSONObject criteria = filterObj.getJSONObject("criteria");
	            JSONArray expressions = criteria.getJSONArray("expressions");
	            JSONObject criteria_expressions  = (JSONObject) expressions.get(0);
	            System.out.println("Expressions for event " + event + ":");
	            System.out.println(expressions.toString(4));
	            if(criteria_expressions.get("left").equals("file_name") && !criteria_expressions.get("left").equals("content_type") ) {
	            	flag++;
	            }
	            
	            
	            
	        }
	    }
	    
	    TLM.accessTLM().addReport("[Smart Folders] : Correct Filters are being shown after Importing Virtual Smart Folders when overwrite option in enabled.", 1, "EQ", flag == 4 ?1:0,1);
        

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_037..... ", 1);
		/** Delete Task. */
		try {
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_F_037");
		} catch (Exception e) {

		}
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_037"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "SF_F_037");
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_037_copy"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_F_037_move"));
	}
}
