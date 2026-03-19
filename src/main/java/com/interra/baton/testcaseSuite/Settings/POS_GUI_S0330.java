package com.interra.baton.testcaseSuite.Settings;


import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0330 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that an exception is raised when user schedules files using verifyfolder API and no sub folder contains more files than specified in settings."
				+ "Verify that an exception is raised when user schedules files using verifyfolder API and 2 sub folder contains more files than specified in settings."
				+ "Verify that an exception is raised when user schedules files using profileFolder API and no sub folder contains more files than specified in settings."
				+ "Verify that an exception is raised when user schedules files using profileFolder API and 2 sub folder contains more files than specified in settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0330,POS_GUI_S331,POS_GUI_S332,POS_GUI_S333");
		attributeMap.put("SVN_REVISION","72451");
	}

	public POS_GUI_S0330 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0330,POS_GUI_S331.POS_GUI_S332,POS_GUI_S333.",1);

//		try{
//			Home.accessHome().batonLogin("admin","admin", 1);
//		}
//		catch(Exception e){
//			TLM.accessTLM().addReport("Baton is login state",1);
//		}
		
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		Browser.getBrowserInstance().delay(5);

//		WebUtility.accessWebUtility().selectFormButton(ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		String xp = "//input[@name='enableRestrictNumFiles']";
		WebElement checkbox = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp));
		if(checkbox.isSelected()) {
			System.out.println("checkbox is already enabled");
		}
		else {
			WebUtility.accessWebUtility().clickElement(checkbox);
		}

		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getText().equals("Restrict number of maximum files for scheduling"))
			{
				for (WebElement sett_elem : ElementParser.accessParser().getListOfElements("input", elem))
				{
					if(sett_elem.getAttribute("id").contains("dijit_form_NumberTextBox") && !(sett_elem.getAttribute("value").equals("10")))									
					{
						TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  Changed the value of maximun file scheduling to 10 ......... ", 1, "EQ", 
								WebUtility.accessWebUtility().setElementText(sett_elem, "2"), 1);
					}
				}
			}
		}

//		WebUtility.accessWebUtility().selectFormButton(ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		// POS_GUI_S0330

		String[] checker = new String[1];
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		Object TaskReport2 = null ;		
		Vector export2 = new Vector();

		export2.addElement("Global Test Plan");
		export2.addElement("0");
		export2.addElement("Normal");
		export2.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/ADPCMAudio");
//		export2.add(checker.toString());
		int flag = 0 ;
		Browser.getBrowserInstance().delay(12);
		try{
			AdminBaton.execute("Tasks.verifyFolder", export2);
		}catch(Exception e){
			System.out.println(e.getMessage());
			if(e.toString().contains("exceed the allowed max file limit 2 for scheduling"))
				flag = 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  VerifyFolder API ::::: Exception displayed as TaskManagerError: Too many files in folder for files in No Sub Folder.....", 1, "EQ", 
				flag, 1);

		// POS_GUI_S331
		Browser.getBrowserInstance().delay(12);
		export2.clear();

		export2.addElement("Global Test Plan");
		export2.addElement("0");
		export2.addElement("Normal");
		export2.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg1/layer2");
//		export2.add(checker.toString());
		flag = 0 ;

		try{
			AdminBaton.execute("Tasks.verifyFolder", export2);
		}catch(Exception e){
			if(e.toString().contains("exceed the allowed max file limit 2 for scheduling"))
				flag = 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  VerifyFolder API ::::: Exception displayed as TaskManagerError: Too many files in folder for files in 2 Sub Folder.....", 1, "EQ", 
				flag, 1);


		Browser.getBrowserInstance().delay(12);
		// POS_GUI_S332
		flag=0;
		export2.clear();

		export2.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/ADPCMAudio");

		try{
			AdminBaton.execute("Profiles.profileFolder", export2);
		}catch(Exception e){
			if(e.toString().contains("exceed the allowed max file limit 2 for scheduling"))
				flag = 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  ProfileFolder API :::: Exception displayed as TaskManagerError: Too many files in folder for files in No Sub Folder.....", 1, "EQ", 
				flag, 1);


		Browser.getBrowserInstance().delay(12);
		// POS_GUI_S333
		flag=0;
		export2.clear();

		export2.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg1/layer2");

		try{
			AdminBaton.execute("Profiles.profileFolder", export2);
		}catch(Exception e){
			if(e.toString().contains("exceed the allowed max file limit 2 for scheduling"))
				flag = 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  ProfileFolder API :::: Exception displayed as TaskManagerError: Too many files in folder for files in 2 Sub Folder.....", 1, "EQ", 
				flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0330,POS_GUI_S331.POS_GUI_S332,POS_GUI_S333.",1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");

		WebUtility.accessWebUtility().selectFormButton(ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Edit");

		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getText().equals("Restrict number of maximum files for scheduling"))
			{
				for (WebElement sett_elem : ElementParser.accessParser().getListOfElements("input", elem))
				{
					if(sett_elem.getAttribute("id").contains("dijit_form_NumberTextBox"))									
					{
						TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  Changed the value of maximun file scheduling to 10 ......... ", 1, "EQ", 
								WebUtility.accessWebUtility().setElementText(sett_elem, "10000"), 1);
					}
				}
			}
		}

		WebUtility.accessWebUtility().selectFormButton(ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Save");
		// TODO
		/** Delete Files from FTP Location.*/
		
	}

}