package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.PostgresUtil;

public class POS_GUI_BB032 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 5 tables are added in DB for Silk Profiling related Data");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", " POS_GUI_BB032");
	}

	public POS_GUI_BB032(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for  POS_GUI_BB032", 1);
		//clear previous all silk db data
		RestApiCaller.accessRestApiCaller().clearALLSilkDB();
		
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("enable_db_profile", true);
		RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
		String [] Arr = {"silk_profile", "silk_profile_queries", "silk_request", "silk_response", "silk_sqlquery"};
		int flag = 0;
		ArrayList<String> ListOfTable = PostgresUtil.accessPostgresUtil().getTableList();
		for (String tableName : Arr) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : postgres conatins table ["+tableName+"]. ", 1, "EQ",
					ListOfTable.contains(tableName) ? 1 : 0, 1);
			flag++;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : postgres contain 5 tables are added in DB for Silk Profiling related Data. ", 1, "EQ",
				Arr.length == flag ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for  POS_GUI_BB032", 1);
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("enable_db_profile", false);
		RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
	}
}