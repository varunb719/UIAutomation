package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG073 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PDF,XLS reports open successfully when \"Override Audio Track Layout\" is applied.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG073");
	}

	public POS_GUI_AG073(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase Garima
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG073.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump\\TestPlan\\POS_GUI_AG073.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Baton_Regression_AEArea\\BatonArea\\Issue_Streams\\AE_Area\\BTN-10555\\Bell-Media\\BellMediaK2File.mxf";
		Folders.accessFolders().scheduleTask(Path, "POS_GUI_AG073", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		
		TLM.taskID_REST = taskID;
		JSONArray vrInfoData = RestApiCaller.accessRestApiCaller().getVRInfoData();
		
		String configId1 = this.getAppliedChannelConfig(vrInfoData,"AES3 Audio (ID=4,Parent=2)", null);
		String configId2 = this.getAppliedChannelConfig(vrInfoData,"AES3 Audio (ID=10,Parent=2)", null);
		String configId3 = this.getAppliedChannelConfig(vrInfoData,"AES3 Audio (ID=12,Parent=2)", null);
		String configId4 = this.getAppliedChannelConfig(vrInfoData,"AES3 Audio (ID=14,Parent=2)", null);
		String configId5 = this.getAppliedChannelConfig(vrInfoData,"AES3 Audio (ID=15,Parent=2)", null);
		
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : VR track data  is present   ..... ", 1, "EQ", configId1.equals("L, R, C, LFE, SL, SR")? 1: 0 , 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : VR track data is present   ..... ", 1, "EQ", configId2.equals("L, R")? 1: 0 , 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : VR track data is present   ..... ", 1, "EQ", configId3.equals("L, R")? 1: 0 , 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : VR track data is present   ..... ", 1, "EQ", configId4.equals("C")? 1: 0 , 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : VR track data is present   ..... ", 1, "EQ", configId5.equals("C")? 1: 0 , 1);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		Map<String, Object> audioInfo =
			    (Map<String, Object>) contentDetails.get("12. AES3 Audio (ID=10,Parent=2)__Information");
		String channelConf = (String) audioInfo.get("Applied Channel Configuration");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : PDF track data  is present   ..... ", 1, "EQ", channelConf.equals("L, R")? 1: 0 , 1);
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		String xlsPath = folderPath+File.separator+"BellMediaK2File.mxf.xls";
		Map<String, Map<Integer, List<Object>>> xlsData = SuiteUtility.accessSuiteUtility().readExcelAsMap(xlsPath);
		
		for (Integer key : xlsData.get("AES3 Audio(4)(2)").keySet()) {
			if (! xlsData.get("AES3 Audio(4)(2)").get(key).isEmpty()
				    && "Applied Channel Configuration".equals( xlsData.get("AES3 Audio(4)(2)").get(key).get(0))
				    &&  xlsData.get("AES3 Audio(4)(2)").get(key).size() > 1) {

				    String value = String.valueOf( xlsData.get("AES3 Audio(4)(2)").get(key).get(1));
				    System.out.println(value);
				    TLM.accessTLM().addReport(
							" [ REPORT | TESTCASE  ] : XLS data is present   ..... ", 1, "EQ", value.equals("L, R, C, LFE, SL, SR") ? 1: 0, 1);
				}
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		TLM.taskID_REST = null;
	}

	public String getAppliedChannelConfig( JSONArray rootArray, String audioFullName, String programId) {

	    for (int i = 0; i < rootArray.length(); i++) {
	        JSONObject audioObj = rootArray.getJSONObject(i);

	        // 1️⃣ Match Audio
	        if (!audioFullName.equals(audioObj.optString("fullName"))) {
	            continue;
	        }

	        // 2️⃣ First check top-level fields (some audio tracks store fields here)
	        JSONArray fields = audioObj.optJSONArray("fields");
	        String value = extractFromFields(fields);
	        if (value != null) return value;

	        // 3️⃣ Then check programs → fields
	        JSONArray programs = audioObj.optJSONArray("programs");
	        if (programs == null) return null;

	        for (int j = 0; j < programs.length(); j++) {
	            JSONObject program = programs.getJSONObject(j);

	            if (programId != null &&
	                !programId.equals(program.optString("id"))) {
	                continue;
	            }

	            value = extractFromFields(program.optJSONArray("fields"));
	            if (value != null) return value;
	        }
	    }
	    return null;
	}
	
	private String extractFromFields(JSONArray fields) {
	    if (fields == null) return null;

	    for (int i = 0; i < fields.length(); i++) {
	        JSONObject field = fields.getJSONObject(i);

	        if ("Applied Channel Configuration"
	                .equals(field.optString("name"))) {

	            return field
	                    .optJSONObject("value")
	                    .optString("value");
	        }
	    }
	    return null;
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG073 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_AG073", null);
	}

}
