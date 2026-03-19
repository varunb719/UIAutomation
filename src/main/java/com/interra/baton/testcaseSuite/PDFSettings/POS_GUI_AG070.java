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

public class POS_GUI_AG070 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PDF,XLS reports open successfully when \"Audio Track Layout\" is applied.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG070");
	}

	public POS_GUI_AG070(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG070.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump\\TestPlan\\POS_GUI_AG070.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\MP4Streams\\MOV\\DV_in_MOV\\IMCH\\Dating G DVC Pro 480i.mov";
		Folders.accessFolders().scheduleTask(Path, "POS_GUI_AG070", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		
		TLM.taskID_REST = taskID;
		JSONArray vrInfoData = RestApiCaller.accessRestApiCaller().getVRInfoData();
		String configId2 = this.getAppliedChannelConfig(vrInfoData, "LPCM Audio (ID=2)");
		String configId8 = this.getAppliedChannelConfig(vrInfoData, "LPCM Audio (ID=8)");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : VR track data  is present   ..... ", 1, "EQ", configId2.equals("LC, L, C, RC, R, S")? 1: 0 , 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : VR track data is present   ..... ", 1, "EQ", configId8.equals("L, R")? 1: 0 , 1);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		
		Map<String, Object> audioInfo =
			    (Map<String, Object>) contentDetails.get("10. LPCM Audio (ID=2)__Information");
		String channelConf = (String) audioInfo.get("Applied Channel Configuration");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : PDF track data  is present   ..... ", 1, "EQ", channelConf.equals("LC, L, C, RC, R, S")? 1: 0 , 1);
		
		System.out.println("contentDetails :: "+contentDetails.get("11. LPCM Audio (ID=8)__Information"));
		Map<String, Object> audioInfo1 =
			    (Map<String, Object>) contentDetails.get("11. LPCM Audio (ID=8)__Information");
		String channelConfiguration = (String) audioInfo1.get("Applied Channel Configuration");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : PDF track data is present   ..... ", 1, "EQ", channelConfiguration.equals("L, R")? 1: 0 , 1);
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		String xlsPath = folderPath+File.separator+"Dating G DVC Pro 480i.mov.xls";
		Map<String, Map<Integer, List<Object>>> xlsData = SuiteUtility.accessSuiteUtility().readExcelAsMap(xlsPath);
		for (Integer key : xlsData.get("LPCM Audio(2)").keySet()) {
			if (! xlsData.get("LPCM Audio(2)").get(key).isEmpty()
				    && "Applied Channel Configuration".equals( xlsData.get("LPCM Audio(2)").get(key).get(0))
				    &&  xlsData.get("LPCM Audio(2)").get(key).size() > 1) {

				    String value = String.valueOf( xlsData.get("LPCM Audio(2)").get(key).get(1));
				    System.out.println(value);
				    TLM.accessTLM().addReport(
							" [ REPORT | TESTCASE  ] : XLS data is present   ..... ", 1, "EQ", value.equals("LC, L, C, RC, R, S") ? 1: 0, 1);
				}
		}
		for (Integer key : xlsData.get("LPCM Audio(8)").keySet()) {
			if (! xlsData.get("LPCM Audio(8)").get(key).isEmpty()
				    && "Applied Channel Configuration".equals( xlsData.get("LPCM Audio(8)").get(key).get(0))
				    &&  xlsData.get("LPCM Audio(8)").get(key).size() > 1) {

				    String value = String.valueOf( xlsData.get("LPCM Audio(8)").get(key).get(1));
				    System.out.println(value);
				    TLM.accessTLM().addReport(
							" [ REPORT | TESTCASE  ] : XLS data is present   ..... ", 1, "EQ", value.equals("L, R") ? 1: 0, 1);
				}
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		TLM.taskID_REST = null;
	}

	public String getAppliedChannelConfig(JSONArray jsonArray, String fullNameToMatch) {
	    for (int i = 0; i < jsonArray.length(); i++) {
	        JSONObject audioObj = jsonArray.getJSONObject(i);
	        // Match correct audio track
	        if (fullNameToMatch.equals(audioObj.optString("fullName"))) {

	            JSONArray fields = audioObj.optJSONArray("fields");
	            if (fields == null) return null;

	            for (int j = 0; j < fields.length(); j++) {
	                JSONObject field = fields.getJSONObject(j);

	                if ("Applied Channel Configuration"
	                        .equals(field.optString("name"))) {

	                    JSONObject valueObj = field.optJSONObject("value");
	                    return valueObj != null
	                           ? valueObj.optString("value")
	                           : null;
	                }
	            }
	        }
	    }
	    return null;
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG070 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_AG070", null);
	}

}
