package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0633 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that last modification date is displayed on the 'Test Plans' homepage against all the installed test plans");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0633");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0633 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0633.",1);
		int flag=0;
		
		
		Navigator.navigateTo("Test Plans");
		
		
		CommonUtility.getElement("USER_ACCOUNT_IMAGE").click();
		
		WebElement columnheader = TestplanOR.getElement("TABLE_COLUMN_LAST_ADDED");
		String content = columnheader.getText();
		//System.out.println(">>>>>>>>" + content);
		if(content.trim().equals("Last Updated"))
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF HEADER LAST UPDATED. ", 1, "EQ", flag, 1);
		
		ArrayList<WebElement> lastmodifiedelements = TestplanOR.getListOfElements("LAST_UPDATED_VALUES");
		flag =1;
		for(WebElement elem : lastmodifiedelements)
		{	//System.out.println(elem.getText());
			if(!(elem.getText().length()>17))
			{	flag =0;
				break;
			}
		}
		
		
		TLM.accessTLM().addReport("VERIFICATION OF LAST EDITED VALUES NOT BEING EMPTY. ", 1, "EQ", flag, 1);
		
		
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		
		}

}
