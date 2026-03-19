package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG6 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that able to create a Group with uniocde name and special character"
				+ "Check that able to add large text char in Description text box while creating a Group");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG6,POS_GUI_UGG7");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGG6(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG6.",	1);
		// Go to Account PAge
		
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","$^^!@");
		map.put("Description","£«ô«ô«§«ô«©«ô«ã«ô«");
		Accounts.accessAccounts().registerGroup(map, 1);
		
		String str = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(str);
		if(str.equals("Group Added successfully"))
			TLM.accessTLM().addReport(" Group Registered Properly.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" Group Registered Properly.", 1, "EQ", 1, 0);
		
		map = new  TreeMap<String,String> ();
		map.put("Name *","Interra");
		map.put("Description","\"fgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfgh”“fgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfgh”“fgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfghgdghfhfjhfgh\"");
		Accounts.accessAccounts().registerGroup(map, 1);
		
		str = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(str);


		//9x changes
		if(str.equals("Group description length cannot be more than 150."))
			TLM.accessTLM().addReport(" Group Registered Properly.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" Group Registered Properly.", 1, "EQ", 1, 0);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG6.",1);
		String [] group = {"$^^!@","Interra"};
		Accounts.accessAccounts().deleteAccounts(group,"Groups", 1);
		
	}

}
