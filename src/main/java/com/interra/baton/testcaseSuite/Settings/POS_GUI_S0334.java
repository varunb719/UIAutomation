package com.interra.baton.testcaseSuite.Settings;


import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0334 {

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
		attributeMap.put("SCENARIO","Verify that a warning is raised if user manually schedules no sub folder and folder contains more files than specified in settings."
				+ "Verify that a warning is raised if user manually schedules 2 sub folder and folder contains more files than specified in settings."
				+ "Verify that a warning is raised if user manually schedules a folder for profiling and folder contains more files than specified in settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0334, POS_GUI_S335, POS_GUI_S336");
		attributeMap.put("SVN_REVISION","72451");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0334 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0334, POS_GUI_S335, POS_GUI_S336.",1);

		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		Browser.getBrowserInstance().delay(3);
		WebElement edit = CommonUtility.getElement("EDIT_BUTTON");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(edit);
		Browser.getBrowserInstance().delay(5);

//		WebUtility.accessWebUtility().selectFormButton(ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Edit");
//		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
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
					if(sett_elem.getAttribute("class").contains("dijitReset dijitInputInner") && !(sett_elem.getAttribute("value").equals("10")))									
					{
						TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  Changed the value of maximun file scheduling to 10 ......... ", 1, "EQ", 
								WebUtility.accessWebUtility().setElementText(sett_elem, "10"), 1);
					}
				}
			}
		}

//		WebUtility.accessWebUtility().selectFormButton(ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().setRowsPerPage("20");
		// POS_GUI_S0334
		int schedule_error = 0;
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Songs","Global Test Plan" ,"Normal");
		//Browser.getBrowserInstance().delay(3);
		String msgDeleteALLTemplate = null;
		msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		schedule_error  = SuiteUtility.accessSuiteUtility().verifyToastContent("No files could be scheduled for verification. Total number of files 20 exceed the allowed max file limit 10 for scheduling. To schedule files, update Baton System Setting accordingly.");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Warning toaster message has been appeared for scheduling more files than limit mentioned in Settings........... ", 1, "EQ", schedule_error, 1);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		// POS_GUI_S335
		schedule_error = 0;
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg1/layer2","Global Test Plan" ,"Normal");
		//Browser.getBrowserInstance().delay(3);
		
		schedule_error = SuiteUtility.accessSuiteUtility().verifyToastContent("No files could be scheduled for verification. Total number of files 20 exceed the allowed max file limit 10 for scheduling. To schedule files, update Baton System Setting accordingly.");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Warning toaster message has been appeared for scheduling more files than limit mentioned in Settings........... ", 1, "EQ", schedule_error, 1);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		// POS_GUI_S336
		schedule_error = 0;
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Songs",new String []{"ALL"});
		//Browser.getBrowserInstance().delay(3);
		schedule_error = SuiteUtility.accessSuiteUtility().verifyToastContent("No files could be scheduled for verification. Total number of files 20 exceed the allowed max file limit 10 for scheduling. To schedule files, update Baton System Setting accordingly.");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Warning toaster message has been appeared for scheduling more files than limit mentioned in Settings by Profile........... ", 1, "EQ", schedule_error, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0334, POS_GUI_S335, POS_GUI_S336.",1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		Browser.getBrowserInstance().delay(5);
		WebElement edit = CommonUtility.getElement("EDIT_BUTTON");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(edit);
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton(ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Edit");
		String xPath = "//input[@name='enableRestrictNumFiles']";
		WebElement checkBoxExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
		if(checkBoxExist.isEnabled()) {
			System.out.println("checkbox is already enabled");
		}
		else {
			WebUtility.accessWebUtility().clickElement(checkBoxExist);
		}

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
		
		
	}

}