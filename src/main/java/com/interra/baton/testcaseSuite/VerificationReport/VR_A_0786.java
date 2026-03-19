package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0786 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	int popUpFlag;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify if testplan is created and edited for EXR format and license is not provided.");
		attributeMap.put("JIRA_ID", "BTN-37527");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0786");
		attributeMap.put("SVN_REVISION","");	
	}
	public VR_A_0786 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}
	
	
	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * Author:Garima
	****************************/
	
public final void executeTestcase() throws IOException{
		
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0786",	1);
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Fetch license file and create copy with disable EXR Feature : ",	1);	
	String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() 
			+ "//doc//interrad All Features.lic";
	String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "//doc//interrad_lic_testing_new.lic";
	ArrayList<String> lic_comment = new ArrayList<String>();
	lic_comment.add("BatonEXR");
	SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Upload New License with disable EXR Format  : ",	1);	
	try {
		SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(new_license);
//		SuiteUtility.accessSuiteUtility().uploadlicense(new_license);
	} catch (UnsupportedEncodingException e) {
		e.printStackTrace();
	}
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Check License Upload Successfully  : ",	1);		
	Navigator.navigateTo("License");
	LinkedHashMap<String, String> map1 = new LinkedHashMap<String, String>();
	LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();
	
	map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
	System.out.println("MAP2 ::::: " + map2);
	int flag = 0;
	for (String str : map2.keySet()) {
		if (str.contains("BatonEXR")) {
			if (map2.get(str).contains("icon false")) {
				flag=1;
			}
		}
	}

	TLM.accessTLM().addReport("License Feature BatonEXR is Disable ",1,"EQ",flag, 1);
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Create Test Plan from Scratch  : ",	1);		
	Browser.getBrowserInstance().delay(3);
	TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
	TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
	TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
	DescriptionValues.put("Name:", "VR_A_0786");
	WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
	WorkflowstageAndDescription.put("Description", DescriptionValues);
	TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
	
	ArrayList<String> Arraylist2 = new ArrayList<String>();


	Arraylist2.add("Elementary Video Formats");
	ElementeryFormats.put("Elementary Video Formats", Arraylist2);
	
	
	Browser.getBrowserInstance().setAPIStepMark(51);
	Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
	WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
	SuiteUtility.accessSuiteUtility().waitForPageLoading();
	for (WebElement elem : webelementpop.findElements(By.cssSelector("input"))) {
		if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Finish")) {	
			WebUtility.accessWebUtility().clickElement(elem);
			break;
		}
	}
//	String msgDeleteALLTemplate = null;
//    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
	SuiteUtility.accessSuiteUtility().verifyToastWarningMessage("Test Plan has following format(s)/feature(s) enabled : EXRVideo. Required licensed features cannot be verified because either checkers are not connected or respective license for these features is not available.");
	
	SuiteUtility.accessSuiteUtility().waitForPageLoading();
	List<WebElement> List = new ArrayList<WebElement>();
	
	webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
	List = ElementParser.accessParser().getListOfElements("div", webelementpop);
	for (WebElement elem : List) {
		if (elem.getText()
				.contains("Test Plan has been created successfully. Do you want to edit the Test Plan now?"))  {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
					1, 1);
			break;
		}
	}
	
	
	int Confirmationflag = 0 ;
	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
	for (WebElement elem : List1) {
		if (Confirmationflag == 0 && elem.getAttribute("value") != null
				&& elem.getAttribute("value").contains("Yes, take me to Test Plan Editor")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
					1, 1);
			elem.click();
			break;
		} else if (Confirmationflag == 1 && elem.getAttribute("value") != null
				&& elem.getAttribute("value").contains("Stay On This Page")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
					1, 1);
			elem.click();
			break;
		}
	}
	

	Browser.getBrowserInstance().delay(5);
	try{
		TestplanNew.accessTestplanNew().openTestplan("VR_A_0786");
		this.objBrowser.objTLM.addReport(" [ Testcase | License ] :Test Plan Open", 1, "EQ",1, 1);
	}
	catch(Exception e) {
		this.objBrowser.objTLM.addReport(" [ Testcase | License ]  :Test Plan Open", 1, "EQ",0, 1);
	}
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ]  : Set Cehck for Feature Chroma Change  : ",	1);		
	TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
	TestplanNew.accessTestplanNew().setCheckForFeature("Chroma Change");
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ]  : Save Changes  : ",	1);	
	TestplanNew.accessTestplanNew().clickOnSaveChanges();
	
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] : POPUP after Save Changes  : ",	1);		
	String batonpopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] :  Check POP UP Message   : ",	1);	
	
	int popUpflag = 0;
	System.out.println(batonpopup);
	if(batonpopup.contains("Changes have been saved successfully")){
		if(batonpopup.contains("Test Plan has following format(s)/feature(s) enabled : EXRVideo. "
				+ "Required licensed features cannot be verified because either checkers are not connected or respective license for these features is not available.")) {
			popUpflag++;
		}
		
	}
	if(popUpflag == 1) {
		TLM.accessTLM().addReport(" [ Testcase | License] :POP UP - SAVE-MESSAGE SHOWING", 1, "EQ", 1, 1);
		
	}
	else {
		TLM.accessTLM().addReport(" [ Testcase | License] :POP UP - SAVE-MESSAGE SHOWING", 1, "EQ", 0, 1);
	}

	
	TLM.accessTLM().addReport(" [  Testcase | License ] : POP CLOSED "  , 1, "EQ", SuiteUtility.accessSuiteUtility().closeBatonPopup(), 1);

	
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		  this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0786",1); 
		try {
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_A_0786");
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() 
				+ "//doc//interrad.lic";
		try {
			SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(old_license);
			TLM.accessTLM().addReport(" [ Testcase | License] : Upload License ", 1, "EQ", 1, 1);
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		
		try {
			String dest = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad_lic_testing_new.lic";
			File file = new File(dest);
			if (file.delete()) {
				TLM.accessTLM().addReport(" [ Testcase | License] :Delete License File"+ file.getName(), 1, "EQ", 1, 1);
				
			} else {
				TLM.accessTLM().addReport(" [ Testcase | License] :Delete License File", 1, "EQ", 0, 1);
					}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	  }
	  catch (Exception e) {
			e.printStackTrace();
		}
	  }
}
