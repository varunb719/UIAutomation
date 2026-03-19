package com.interra.baton.library.appSpecificLib;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class Testplan {
	// Local Variables Declaration	
	private Browser objBrowser;
	private WebDriver driver;
	private Archive objArchive = null;
	private WebUtility objWebUtility;
	private static Testplan objTestplan = null;
	private XmlRpcClient AdminBaton;

    private final ArrayList<String> Container = new ArrayList<String>(){
        {
        	add("Container Description");
            add("ASF");
            add("AVI");
            add("GXF");
            add("LXF");
            add("MP4");
            add("MPEG-2 Program");
            add("MPEG-2 Transport");
            add("MXF");
            add("Playlist");
        }
    };
    
    private final ArrayList<String> Video = new ArrayList<String>(){
        {
        	add("Video Quality");
            add("Video Description");
            add("DNxHD Video");
            add("DPX Video");
            add("DV Video");
            add("H.264 Video");
            add("HEVC Video");
            add("MPEG-2 Video");
            add("MPEG-4 Part-2 Video");
            add("Motion JPEG2000 Video");
            add("QuickTime Video");
            add("UnCompressed RGB Video");
            add("VC1 Video");
            add("3DVideo Quality");
            add("Video Classification");
        }
    };

    private final ArrayList<String> Audio = new ArrayList<String>(){
        {
        	add("Audio Quality");
            add("Audio Description");
            add("AAC Audio");
            add("Dolby AC3/Atmos Audio");
            add("BWF Audio");
            add("DolbyE Audio");
            add("LPCM Audio");
            add("MPEG Audio");
            add("WMA Audio");
        }
    };
    
    private final ArrayList<String> Data = new ArrayList<String>(){
        {
        	add("Burnt In Text");
            add("Closed Caption");
            add("DPI");
            add("Subtitle");
        }
    };
    
    private final ArrayList<String> Image = new ArrayList<String>(){
        {
        	add("Image Quality");
            add("Image Description");
        }
    };
    
    private final ArrayList<String> Combinations = new ArrayList<String>(){
        {
        	add("Combination of Quality Checks");
        }
    };
    
    private final ArrayList<String> EyeballQC = new ArrayList<String>(){ // EyeballQC replace manual
        {
        	add("Audio");
            add("Video");
        }
    };
	
	private final HashMap<String, ArrayList<String>> testplanMapTable = new HashMap<String, ArrayList<String>>(){
        {
        	put("Container", Container);
        	put("Video", Video);
        	put("Audio", Audio);
        	put("Data", Data);
        	put("Image", Image);
        	put("Combinations", Combinations);
        	put("Eyeball QC", EyeballQC);
        }
    };
	//Class constructor declared here
	private Testplan() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();		 				
	}	
	
	public static Testplan accessTestplan() {
		if(objTestplan == null){
			synchronized (Testplan.class) {
				if(objTestplan == null){
					objTestplan = new Testplan();
				}
			}			
		}
		return objTestplan;
	}
	/*********************************
	  		Go to Testplan
	 *********************************/
	public void gotoTestplanPage(){
		/*
		 ***************************************************************************
			                Function for gotoTestplanPage
         	 Usage:
         	    Testplan.accessTestplan().gotoTestplanPage();
		 *****************************************************************************/
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(2);
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", 
//				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
//			if(elem.getText().trim().equals("Test Plans")) {
//				TLM.accessTLM().addReport(" [ REPORT | gotoTestplanPage ] : Clicking done on the " +elem.getText().trim() + " .. ",
//						1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//				break;
//			}		
//		}
//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser.getElementObj(); 
//		List<WebElement> list = new ArrayList<WebElement>();
////		Rows per page is not working fine so thats why need to change to 50 
//		list = ElementParser.accessParser().getListOfElements("option",wb);
//		for (WebElement elem : list){
//			if(elem.getText().equals("50")){
//				WebUtility.accessWebUtility().clickElement(elem);
//			}
//		  }
	}
	/*********************************
	 * Create testplan from Built In Test Plan
	 *********************************/
	public void create_BuiltinTestPlan(String TestplanName,
			TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription,
			TreeMap<String, ArrayList<String>> ElementeryFormats, int Confirmationflag) {
		// TODO
		/*
		 ***************************************************************************
		 * Function for Create_BuiltinTestPlan
		 * TreeMap<String,TreeMap<String,String>> WorkflowstageAndDescription =
		 * new TreeMap<String, TreeMap<String,String>>();
		 * 
		 * TreeMap < String, String> WorkflowstageValues =new
		 * TreeMap<String,String>(); WorkflowstageValues.put("Test Plan Level:",
		 * "3 (Full Decoding)"); WorkflowstageValues.put("Select Workflow Stage"
		 * ,"Digital Tape Ingest"); WorkflowstageValues.put(
		 * "Select Video Quality Level","videoMedium"); WorkflowstageValues.put(
		 * "Select Audio Quality Level","audioMedium");
		 * 
		 * TreeMap < String, String> DescriptionValues =new
		 * TreeMap<String,String>(); DescriptionValues.put("Name:","Testplan1");
		 * DescriptionValues.put("Summary:","Summary");
		 * DescriptionValues.put("Description:","Description");
		 * 
		 * WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
		 * WorkflowstageAndDescription.put("Description",DescriptionValues);
		 * 
		 * TreeMap<String,ArrayList<String>> ElementeryFormats = new
		 * TreeMap<String,ArrayList<String>>(); ArrayList<String> Arraylist1 =
		 * new ArrayList<String>(); Arraylist1.add("ASF");
		 * ElementeryFormats.put("Container",Arraylist1); Confirmationflag if 0
		 * :Yes, take me to Test Plan Editor if 1 : Stay On This Page Usage:
		 * Testplan.accessTestplan().Create_BuiltinTestPlan("abc",
		 * WorkflowstageAndDescription,ElementeryFormats,Confirmationflag);
		 *****************************************************************************/
		List<WebElement> List = new ArrayList<WebElement>();
		 this.gotoTestplanPage();
		// Click on create button
		 Browser.getBrowserInstance().delay(5);
		 ElementParser
		 elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 WebElement wb=elementparser.getElementObj();
		 for (WebElement Elem :
		 ElementParser.accessParser().getListOfElements("button", wb)) {
		 if(Elem.getText().equals("Create")){
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",
		 1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 :
		 0, 1);
		 break;
		 }
		 }
		 Browser.getBrowserInstance().delay(5);
		 // Click on Built In Test Plan
		 WebElement
		 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("data-dojo-attach-point") &&
		 elem.getAttribute("data-dojo-attach-point").equals("builtInButton")){
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",
		 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 :
		 0, 1);
		 break;
		 }
		 }

		 Browser.getBrowserInstance().delay(5);
		 //Select the Test plan and click on next button
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("option", webelementpop)){
			 if(elem.getText().equals("50")){
				 elem.click();
				 break;
			 }
		 }
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,TestplanName,"RadioButton","ON","Forward");
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("value") &&
		 elem.getAttribute("value").contains("Next")){
		 WebUtility.accessWebUtility().clickElement(elem);
		 break;
		 }
		 }
		// Select values
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 TreeMap < String, String> WorkflowstageValues =new
		 TreeMap<String,String>();
		 WorkflowstageValues=WorkflowstageAndDescription.get("Workflowstage");
		 for(String s:WorkflowstageValues.keySet()){
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,s,"Combo",WorkflowstageValues.get(s),"Forward");
		 }
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("value") &&
		 elem.getAttribute("value").contains("Next")){
		 WebUtility.accessWebUtility().clickElement(elem);
		 break;
		 }
		 }

		// Select Containers and elementary formats
		 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (String Container : ElementeryFormats.keySet()) {
			if (null == Container) {   // 	if (ElementeryFormats.get(Container).isEmpty()) {
				break;
			}
			if (ElementeryFormats.get(Container).get(0)!=null && ElementeryFormats.get(Container).get(0).equals("Containers")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Containers", "CheckBox", "ON","Forward");
				break;
			} else {
				for (String Elems : ElementeryFormats.get(Container)) {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, Elems, "CheckBox", "ON","Backward");
				}
				break;
			}
		}
		 Browser.getBrowserInstance().delay(2);
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("value") &&
		 elem.getAttribute("value").contains("Next")){
		 WebUtility.accessWebUtility().clickElement(elem);
		 break;
		 }
		 }
		// Decribe the test plan step
		 Browser.getBrowserInstance().delay(5);
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 TreeMap < String, String> DescriptionValues =new
		 TreeMap<String,String>();
		 DescriptionValues=WorkflowstageAndDescription.get("Description");
		 for (String s:DescriptionValues.keySet()){
		 if(s.equals("Name:")){
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Name:","Edit",DescriptionValues.get(s),"Forward");
		 }
		 if(s.equals("Summary:")){
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Summary:","Textarea",DescriptionValues.get(s),"Forward");
		 }
		 }
		 Browser.getBrowserInstance().delay(10);
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("value") &&
		 elem.getAttribute("value").contains("Finish")){
		 WebUtility.accessWebUtility().clickElement(elem);
		 break;
		
		 } 
		 }
		 Browser.getBrowserInstance().delay(10);
		 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List = ElementParser.accessParser().getListOfElements("div", webelementpop);
		 for (WebElement elem : List) {
			if (elem.getText()
					.contains("Test Plan has been created successfully. Do you want to edit the Test Plan now?")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
						1, 1);
				break;
			}
		}
		List = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement elem : List) {
			if (Confirmationflag == 0 && elem.getAttribute("value") != null
					&& elem.getAttribute("value").contains("Yes, take me to Test Plan Editor")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
						1, 1);
				elem.click();
				break;
			} else if (Confirmationflag == 1 && elem.getAttribute("value") != null
					&& elem.getAttribute("value").contains("Stay On This Page")) 
			{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
						1, 1);
				elem.click();
				break;
			}
		}
	}
	

	/*********************************
	importTestplan
	 *********************************/
	public void importTestplan(String filepath){
		if(master.UI_REST == "UI") {
			String PathafterQuadPathForTestPlan = null;
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
				PathafterQuadPathForTestPlan = "batonDump\\Testplan\\";
				
			}
			else{
				PathafterQuadPathForTestPlan = "batonDump/Testplan/";
			}
			//TODO : backend 
			//	ArrayList<String> array
			// All basic testplan.
			String TestplanName = null;
			String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+filepath;
			System.out.println("The File Path is   "+FilePath);
			
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
				FilePath=FilePath.replace("/","\\");
				
			}
			
			System.out.println("The Value after the Replacing of the Slash "+FilePath);
			
			
			this.gotoTestplanPage();
			Browser.getBrowserInstance().delay(2);
			this.selectBasicAction("Import");
			Browser.getBrowserInstance().delay(2);
			WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
			for (WebElement Elem :List1){		
					if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles")){	
						Elem.sendKeys(FilePath);
						Browser.getBrowserInstance().delay(1);
						break;
					}
				}
			if(!this.objBrowser.isAPIStepMarkPresent(1)) {
				TestplanOR.getElement("IMPORT_OVERWRITE_TP_CHECK").click();
	        }
			
			
			for(WebElement elem :List1){
				if(null!=elem.getAttribute("value") && null !=elem.getAttribute("name")&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")){
					elem.click();
					break;
				}	
			} 	
			
			if(this.objBrowser.isAPIStepMarkPresent(1)) {
	            return;
	        } 
			
	//		Browser.getBrowserInstance().delay(20);
			SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	//		TestplanName = filepath.replace(".xml", "");
	//		List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
	//		for (WebElement Elem :List1){	
	//			if(Elem.getText().contains(TestplanName)){
	//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Imported testplan successfully",1, "EQ",1, 1);
	//				for (WebElement Elem1 :List1){	
	//					if(null!=Elem1.getAttribute("title")&&Elem1.getAttribute("title").equals("Cancel")){
	//						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0,1);
	//						break;
	//					}
	//				}
	//			}
	//		}
		//	try{
	    // WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"closeButtonNode");	
		//	}
	//		catch(Exception e){
				
		//	}
		}
		 else if(master.UI_REST == "REST") {
			// String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator + "batonDump" + File.separator + "Testplan" + File.separator  +filepath;
			 
			    String PathafterQuadPathForTestPlan = null;
				if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
					PathafterQuadPathForTestPlan = "batonDump\\Testplan\\";
					
				}
				else{
					PathafterQuadPathForTestPlan = "batonDump/Testplan/";
				}
				//TODO : backend 
				//	ArrayList<String> array
				// All basic testplan.
				String TestplanName = null;
				String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+filepath;
			 ArrayList<String> tpList = new ArrayList<>();
		     tpList.add(FilePath);		    
		     RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		     Navigator.navigateTo("Test Plans");
		     this.gotoTestplanPage();
		  }
	  }
	 
	
public void importMultiTestplan(ArrayList<String> filepaths)
	{
	
		this.gotoTestplanPage();
		if(master.UI_REST == "UI") {
				Browser.getBrowserInstance().delay(2);
				this.selectBasicAction("Import");
				Browser.getBrowserInstance().delay(2);
				for(String path : filepaths){
					WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
					List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
					for (WebElement Elem :List1){
						if(null!=Elem.getAttribute("type") && Elem.isDisplayed() && Elem.isEnabled()   && Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles")){
							Elem.sendKeys(path);
							Browser.getBrowserInstance().delay(1);
							break;
						}
					}
				}
				
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input", SuiteUtility.accessSuiteUtility().getBatonPopup())){
					if(null!=elem.getAttribute("value") && null !=elem.getAttribute("name")&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")){
						elem.click();
						break;
					}	
				} 	
				
			String[] tp = new String[filepaths.size()];
		        int ctr = 0;
				for(;ctr<filepaths.size();ctr++)
				{
					
			File theFile = new File(filepaths.get(ctr));
			tp[ctr]=theFile.getName().replace(".xml", "");
		       
			 WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				List<WebElement> List1 =  ElementParser.accessParser().getListOfElements("span", pop);
				for (WebElement Elem :List1){	
					if(Elem.getText()!= null && Elem.getText().contains(tp[ctr])){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Imported testplan"+tp[ctr]+" successfully",1, "EQ",1, 1);
					 break;}
				
					
					
			}
					}
				
			/*	for (WebElement Elem1 : ElementParser.accessParser().getListOfElements("input", SuiteUtility.accessSuiteUtility().getBatonPopup())){	
					if(Elem1.getText().trim().contains("OK")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0,1);
						break;
					}
				}
			}*/
		
		try{
			WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(),"closeButtonNode");
			}catch(Exception e){
				System.out.println(e.toString());
					}
		}
		else if(master.UI_REST == "REST") {
			
		    RestApiCaller.accessRestApiCaller().importTestplan(filepaths, null);
		    this.gotoTestplanPage();
		    WebUtility.accessWebUtility().refreshBrowser();
		 }
		
		}
		
	/*********************************
	  selectBasicAction
	 *********************************/
	public void selectBasicAction(String ActionName){
		/*
		 ***************************************************************************
			                Function for Basic Action
			ActionName :Import,Compare,Export,Add Tags,Delete,Copy Checks,Create
         	 Usage:
         	   Testplan.accessTestplan().selectBasicAction(ActionName);
		 *****************************************************************************/
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
		
			if(Elem.getText().trim().equals(ActionName)){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}	
		}
	}
	/*********************************
		IS Testplan exists
	 *********************************/
	public boolean isTestplanExists(String TestplanName){
		/*----------------------------------------------------------------------------------#
		    This function is used for checking weather Testplan with same name  is exists or not
		    Usage:
         	   Testplan.accessTestplan().isTestplanExists("ABC");
		   # ----------------------------------------------------------------------------------*/
		boolean index = false;
		
		if(master.UI_REST == "UI") {
			
			this.gotoTestplanPage();
			Browser.getBrowserInstance().delay(2);
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", wb)) {					
				if(Elem.getText().equals(TestplanName)) {									
					this.objBrowser.objTLM.addReport("MESS : Testplan is  already exists ..",1);
					return true;
				}							
			}
		}
		 else if(master.UI_REST == "REST") {
			 String tpID = RestApiCaller.accessRestApiCaller().getIdOfGivenTestplan(TestplanName,null);
			 this.gotoTestplanPage();
			 if(tpID != null ) {
				 return true;
			 }
			 else {
				 return false;
			 }
		 }
		
		
			return index;
	}
	/*********************************
	IS Testplan exists: Check for list of test plans exist or not
 *********************************/
public boolean isTestplanExists(ArrayList<String> array){
	/*----------------------------------------------------------------------------------#
	    This function is used for checking weather Testplan with same name  is exists or not
	    Usage:
     	   Testplan.accessTestplan().isTestplanExists("ABC");
	   # ----------------------------------------------------------------------------------*/
	this.gotoTestplanPage();
	int flag = 0;
	
	if(master.UI_REST == "UI") {
		
	ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	boolean index = false;
	List<WebElement> list = new ArrayList<WebElement>();
	list = ElementParser.accessParser().getListOfElements("a", wb);
 	for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", wb)) {					
		if(array.contains(Elem.getText())) {									
			this.objBrowser.objTLM.addReport("MESS : Testplan"+Elem.getText()+"exist after deleting",1, "EQ", 1,1);
			flag++;
		}							
	}
	}
 	else if(master.UI_REST == "REST") {
 		 flag = 0 ;
 		for(String TestplanName : array) {
		 String tpID = RestApiCaller.accessRestApiCaller().getIdOfGivenTestplan(TestplanName,null);
		 if(tpID != null ) {
			 flag++;
		 }
		 else {
			 flag=flag;
		 }
	 }
	
 	}

 	return (flag>0?true:false);
}

/***************
exportTestPlan
****************/
//public void exportTestPlan(ArrayList<String> testplans){
//	this.gotoTestplanPage();
//	/**************************
//	 * 
//	 * ADD THE TEST PLANS TO BE EXPORTED IN THE ARRAYLIST 
//	 * IN CASE ALL TEST PLANS HAVE TO BE EXPORTED
//	 * PASS "ALL" IN THE TEST PLAN LIST 
//	 * 
//	 * 
//	 */
//	
//	//for making visible test plans 200
//	
//	// not working properly with rest ----- garima
//	if(master.UI_REST == "UI") {
//	try{
//		for(WebElement elemet:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())){
////			System.out.println("the value of the option is    "+elemet.getText());
//			if(elemet.getText().equals("200")){
//				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : "
//						+ "Row per page 200 selected "+ " .. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elemet) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
//		}catch(Exception e){
//			System.out.println("No option on page to make visible test plans 200");
//			
//		}
//	
//	
//	//selecting test plans to export
//	Browser.getBrowserInstance().delay(5);
//	WebElement ele = (WebElement) ElementParser.accessParser().processElementAsForm("TESTPLAN_LIST").getElementObj();
//	for(String tpname : testplans)
//	{	
//		if(tpname.equalsIgnoreCase("ALL"))
//			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Name", "CheckBox","ON", "Backward", 1);
//		else
//			TestplanNew.accessTestplanNew().clickOnColumnBeforeTestplan(tpname);	
//	}
//	//clicking on export button
//	int flag = 0;
//	ElementParser eleparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
//	WebElement elem = eleparser.getElementObj();
//	for (WebElement ele1 : ElementParser.accessParser().getListOfElements("button", elem)) {
//		if (ele1.getAttribute("data-dojo-attach-point").equals("exportTestPlanButton") ) {
//			ele1.click();
//			break;
//		}	
//	}
//	} else if( master.UI_REST ==  "REST") {
////		RestApiCaller.accessRestApiCaller().getListOfAllTestplan("", null);
////		RestApiCaller.accessRestApiCaller().performActionOnMultipleTestplan(testplans, "export");
//		  // ✅ Get all testplans from REST
//	    Object allTestPlans = RestApiCaller.accessRestApiCaller().getListOfAllTestplan("", null);
//	    ArrayList<Map<String, Object>> allPlans = (ArrayList<Map<String, Object>>) allTestPlans;
//
//	    ArrayList<String> plansToExport = new ArrayList<>();
//
//	    if (testplans.size() == 1 && "ALL".equalsIgnoreCase(testplans.get(0))) {
//	        // Export all plan IDs
//	        for (Map<String, Object> plan : allPlans) {
//	            plansToExport.add(String.valueOf(plan.get("id")));
//	        }
//	    } else {
//	        // Export only requested plan names
//	        for (String tpName : testplans) {
//	            for (Map<String, Object> plan : allPlans) {
//	                if (tpName.equalsIgnoreCase(String.valueOf(plan.get("name")))) {
//	                    plansToExport.add(String.valueOf(plan.get("id")));
//	                    break;
//	                }
//	            }
//	        }
//	    }
//
//	    // ✅ Perform export via REST API
//	    RestApiCaller.accessRestApiCaller().performActionOnMultipleTestplan(plansToExport, "export");
//	}
//	
//}
public void exportTestPlan(ArrayList<String> testplans) {
    this.gotoTestplanPage();

    String downloadFolder = Browser.getBrowserInstance().getDownloadFolderPath();
    File downloadDir = new File(downloadFolder);
    if (!downloadDir.exists()) downloadDir.mkdir();

    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolder);

    // ✅ UI Mode
    if ("UI".equalsIgnoreCase(master.UI_REST)) {
        try {
            // Select pagination 200 if available
            try {
                for (WebElement ele : ElementParser.accessParser()
                        .getListOfElements("option",
                                ElementParser.accessParser()
                                        .processElementAsForm("PAGINATION_TESTPLAN")
                                        .getElementObj())) {
                    if ("200".equals(ele.getText())) {
                        WebUtility.accessWebUtility().clickElement(ele);
                        break;
                    }
                }
            } catch (Exception ignored) {}

            // Select requested testplans
            WebElement list = ElementParser.accessParser()
                    .processElementAsForm("TESTPLAN_LIST")
                    .getElementObj();

            for (String tp : testplans) {
                if ("ALL".equalsIgnoreCase(tp))
                    WebUtility.accessWebUtility().editFormElementForLabelForTestplan(
                            list, "Name", "CheckBox", "ON", "Backward", 1);
                else
                    TestplanNew.accessTestplanNew().clickOnColumnBeforeTestplan(tp);
            }

            // Click Export button
            WebElement footer = ElementParser.accessParser()
                    .processElementAsForm("BOTTOMBUTTON")
                    .getElementObj();

            for (WebElement b : ElementParser.accessParser().getListOfElements("button", footer)) {
                if ("exportTestPlanButton".equals(b.getAttribute("data-dojo-attach-point"))) {
                    b.click();
                    break;
                }
            }

        } catch (Exception e) {
            TLM.accessTLM().addReport("[EXPORT] UI export failed: " + e.getMessage(), 1, "EX", 0, 1);
        }
    }
    // ✅ REST Mode
    else {
        Object allPlans = RestApiCaller.accessRestApiCaller().getListOfAllTestplan("", null);
        ArrayList<Map<String, Object>> plans = (ArrayList<Map<String, Object>>) allPlans;

        ArrayList<String> ids = new ArrayList<>();

        if (testplans.size() == 1 && "ALL".equalsIgnoreCase(testplans.get(0))) {
            for (Map<String, Object> p : plans) {
                ids.add(String.valueOf(p.get("id")));
            }
        } else {
            for (String name : testplans) {
                for (Map<String, Object> p : plans) {
                    if (name.equalsIgnoreCase(String.valueOf(p.get("name")))) {
                        ids.add(String.valueOf(p.get("id")));
                        break;
                    }
                }
            }
        }

        RestApiCaller.accessRestApiCaller().performActionOnMultipleTestplan(ids, "export");
    }
}

/************************
selectTestplanAction
	 *************************/
	public int selectTestplanAction(String TestPlanName,String ActionName){
		/*
		 ***************************************************************************
			                Function for Basic Action
			ActionName :edit,export,copy,
			dots-three-vertical :See Description,Rename,PDF
         	 Usage:
         	   Testplan.accessTestplan().selectTestplanAction(ActionName);
		 *****************************************************************************/
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		int Testplan=0;
		int coumn=-1;
		int coumn1=-1;
		int flag1=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			Table objTable1 = new Table(elem);
			try{
				
				coumn = objTable1.getColIdxOfHeader("Name");
				coumn1 = objTable1.getColIdxOfHeader("Actions");
			}catch(Exception e){
				e.getStackTrace();
			}
			
			if (coumn > 0 && coumn1 >0)
				break;
		}
		List<WebElement> list = new ArrayList<WebElement>();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())){
			if(flag1==1){
				break;}
			Table objTable = new Table(tableElem);		
			int Row =objTable.getRowCount();
			int coumns = objTable. getColCountOfRow(Row-1);
			if(Row>0){
			for(int row=0;row<Row;row++){
					if(flag1==1){
						break;}
			if(objTable.getCellInstance(row,1).getText()!=null && objTable.getCellInstance(row,1).getText().trim().equals(TestPlanName)){
				Testplan+=1;
				list = new ArrayList<WebElement>();
				list = objTable.getElementObjListOfCell(row,coumn1);
				for (WebElement element : list) {
					if(ActionName.equals("See Description") || ActionName.equals("Rename")||ActionName.equals("PDF")){
						if(null != element.getAttribute("class") && element.getAttribute("class").contains("threeverticaldots")){
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the More options .. ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							ElementParser Testplan_region=ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION");
							WebElement Elem = Testplan_region.getElementObj();
							for(WebElement elem :ElementParser.accessParser().getListOfElements("span",Elem)){
								if(elem.getText().trim().equals(ActionName)){
//									WebUtility.accessWebUtility().clickElement(elem.findElement(By.tagName("span")));
									WebUtility.accessWebUtility().clickElement(elem);
									flag1+=1;
									break;
								}
							}
						}		
					}/*
					if((null != element.getAttribute("src")) && element.getAttribute("src").contains(ActionName)){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +ActionName + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						try{
							WebUtility.accessWebUtility().clickElement(element);
						} catch(Exception doubleclick){
							
						}
						flag1+=1;
						break;
					}*/
					if(null != element.getAttribute("class") && element.getAttribute("class").contains("editimg") && ActionName.equalsIgnoreCase("Edit")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +ActionName + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag1+=1;
						break;
						}
					if(null != element.getAttribute("class") && element.getAttribute("class").contains("exportimg") && ActionName.equalsIgnoreCase("Export")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +ActionName + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag1+=1;
						break;
						}
					if(null != element.getAttribute("class") && element.getAttribute("class").contains("copyimg") && ActionName.equalsIgnoreCase("Copy")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +ActionName + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag1+=1;
						break;
						}
					}
				}
			}
		}}
		if(Testplan==0){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Testplan is not found .. ",1, "EQ", 0, 1);
			return 0;
		}
		return 1;
	}			
	/*************************
	 copyTestplan
	 **************************/
	public void copyTestplan(String TestplanName,String copyTestplanName,String Action){
		/*
		 ***************************************************************************
			                Function for Copying testplan
			TestplanName : testplan name which you want to copy
         	copyTestplanName : name of copied testplan
         	Action : OK or Cancel
         	 Usage as :
         	   Testplan.accessTestplan().copyTestplan(" AVC-I 100 in MXF -  1080i50","abc","OK");
		 ***************************************************************************************/
		this.selectTestplanAction(TestplanName,"copy");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		if(webelementpop == null ){
			this.selectTestplanAction(TestplanName,"copy");
			webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		}
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Name","Edit",copyTestplanName,"Forward");
		this.objBrowser.objTLM.addReport(" [ API | copyTestplan ] : Going to Click on "+ Action +" button............. ",1);
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"\"OK\"");
		Browser.getBrowserInstance().delay(10);	
	}
	/*************************
	  deleteTestplan
	 *************************/
	public void deleteTestplan(ArrayList<String> array,String ActionName){
		/*
		 ***************************************************************************
			                Function for deletion of  testplan
			 ArrayList<String> array = new ArrayList<String>();
			 array.add("abc");
			 array.add("bcd");
         	OR "ALL" for deletion of all testplan : array.add("ALL")
         	ActionName : OK or Cancel
         	 Usage as :
         	   Testplan.accessTestplan().deleteTestplan(array,"OK");

         	   				 or
         	   Testplan.accessTestplan().deleteTestplan("ALL","Cancel");
		 ***************************************************************************************/
		Browser.getBrowserInstance().delay(5);
		Testplan.objTestplan.gotoTestplanPage();
		if(master.UI_REST == "UI") {
		Browser.getBrowserInstance().delay(5);
//		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser.getElementObj();
			int coumn=-1;
			int coumn1=-1;
			int flag1=0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
				Table objTable1 = new Table(elem);
				try{
					
					coumn = objTable1.getColIdxOfHeader("Name");
					coumn1 = objTable1.getColIdxOfHeader("Actions");
				}catch(Exception e){
					e.getStackTrace();
				}
				
				if (coumn > 0 && coumn1 >0)
					break;
			}
			
			List<WebElement> list = new ArrayList<WebElement>();
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())){
				if(flag1==array.size()){
					break;}
				Table objTable = new Table(tableElem);		
				int Row =objTable.getRowCount();
				int coumns = objTable. getColCountOfRow(Row-1);
				if(Row>0){
				for(int row=0;row<Row;row++){
						if(flag1==array.size()){
							break;}
						
			   for(String testplan :array){
				   if(objTable.getCellInstance(row,1).getText()!=null && objTable.getCellInstance(row,1).getText().trim().equals(testplan)){
					   WebUtility.accessWebUtility().editFormElementForLabel(tableElem,objTable.getCellInstance(row,1).getText(),"CheckBox","ON","Backward");
					   flag1+=1;
					   if(flag1==array.size()){break;}
					}
				}}}}	
				this.selectBasicAction("Delete");	
				
				if(Browser.getBrowserInstance().isAPIStepMarkPresent(48)){
					return;
				}
				
				WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
				this.objBrowser.objTLM.addReport(" [ API | deleteTestplan ] : Going to Click on "+ ActionName +" button............. ",1);
				WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,ActionName);
				Browser.getBrowserInstance().delay(10);
			}
			else if(master.UI_REST == "REST") {
				for (String filePath : array ) {
					RestApiCaller.accessRestApiCaller().deletePerticularTestplan(filePath, null);
				}
			}
	
	}

	/*************************
	 renamingTestplan
	 **************************/
	public void renamingTestplan(String TestplanName,String RenameTestplan){
		/*
		 ***************************************************************************
			                Function for renamingTestplan
			 TestplanName   :  TestplanName which you want to rename
			 RenameTestplan :  Name you want to given the previous testplan.
         	 Usage as :
         	   Testplan.accessTestplan().renamingTestplan("xyz","abc");
		 ***************************************************************************************/
		this.selectTestplanAction(TestplanName,"Rename");
		Browser.getBrowserInstance().delay(2);
		int flag=0;
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		for(WebElement Elem : ElementParser.accessParser().getListOfElements("ALL",webelementpop)){
			if(Elem.getText().contains("Renaming")){
				flag+=1;
				break;
			}
		}
		if(flag==1){
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"OK");
			Browser.getBrowserInstance().delay(2);
			WebElement webelementpop1=SuiteUtility.accessSuiteUtility().getBatonPopup();
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop1,"Name:","Edit",RenameTestplan,"Forward");
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop1,"OK");
		}
	}
	/*************************
	 openTestplan
	 **************************/
	public void openTestplan(String TestplanName){
		TestplanNew.accessTestplanNew().openTestplan(TestplanName);
//		
//		OLD CODE FOLLOWS
//		/*
//		 ***************************************************************************
//			                Function for openTestplan
//		 Usage :
//		 Testplan.accessTestplan().openTestplan(TestplanName)
//		 ***************************************************************************************/
//		
//		this.gotoTestplanPage();
//		//Browser.getBrowserInstance().delay(5);
//		//PAGINATION_TESTPLAN
//		try{
//		for(WebElement elemet:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())){
//			if(elemet.getText().equals("200")){
//				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : "
//						+ "Row per page 200 selected "+ " .. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elemet) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
//		}catch(Exception e){
//			System.out.println("This exception work when there is not option on page.");
//			
//		}
//		
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		for(WebElement element:ElementParser.accessParser().getListOfElements("a",ElementParser.accessParser().processElementAsForm("TESTPLAN_LIST").getElementObj())){
//			if(element.getText().trim().equalsIgnoreCase(TestplanName)){
//				//Note: After UI Stability this click has to be Removed
//				JavascriptExecutor je = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
//				je.executeScript("arguments[0].scrollIntoView();", element);
//				
//				System.out.println("scrolled in to view");
//				Browser.getBrowserInstance().delay(1);
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "+ element.getText().trim() + " .. ",
//						1,"EQ", WebUtility.accessWebUtility().clickElement(element)==1?1:0, 1);
//				
//				
//				try{
//					if(!Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains(TestplanName))
//					{
//						Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='" + TestplanName + "']")).click();
//						TLM.accessTLM().addReport("HANDLED OPENING TEST PLAN....!!!!", 1);
//					}
//				}catch(Exception e)
//				{
//					TLM.accessTLM().addReport("OPEN TEST PLAN EXCEPTION " + e.getMessage() + e.getStackTrace(), 1);
//				}
//				
//				
//				
//				
//				
//				
//				Browser.getBrowserInstance().delay(10);
//				return;
//			}
//		}
//		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "+ TestplanName + " .. ",
//				1,"EQ",0, 1);
//		/* TestPlan take time to open up. */		
////				//Note: reduce the delay time when UI become Stable
////				Browser.getBrowserInstance().delay(2);
////				String parentWindow = this.objBrowser.getDriverInstance().getWindowHandle();
////				Set<String> handles =  this.objBrowser.getDriverInstance().getWindowHandles();
////				   for(String windowHandle  : handles)
////				       {
////				       if(!windowHandle.equals(parentWindow))
////				          {
////				    	   this.objBrowser.getDriverInstance().switchTo().window(windowHandle);}
////				       }
//				
//			
//		
//		
	}
	public void saveasTestplanSection(String TestplanName,String SaveasName,TreeMap<String,String> FormatTable){
		/*
		 ***************************************************************************
			                Function for saveasTestplanSection
		This API save the section same as sample sections are present.
		Use it after doing changes in checks
	 	Usage:
	 	TreeMap<String,String> FormatTable1 = new TreeMap<String,String>();
		FormatTable1.put("Audio","Audio Quality");			
		Testplan.accessTestplan().saveasTestplanSection("Copied TestPlan","AQ1",FormatTable1);	
		***************************************************************************************/
		this.openTestplan(TestplanName);
		Browser.getBrowserInstance().delay(2);
		for(String Node : FormatTable.keySet()){
			for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
				if(elem.getText().trim().equals(Node)){
					TLM.accessTLM().addReport(" [ REPORT | saveasTestplanSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableRow : ElementParser.accessParser().getListOfElements("td", wb)){	
				if(tableRow.getText().trim().equals(FormatTable.get(Node))){
					TLM.accessTLM().addReport(" [ REPORT | saveasTestplanSection ] : Clicking done on the "+ tableRow.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(tableRow) == 1 ? 1 : 0, 1);
					break;
				}
			}}
			Browser.getBrowserInstance().delay(2);
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
			WebElement wb = elementparser.getElementObj();
			for (WebElement objSpan : wb.findElements(By.tagName("input"))) {
//				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("button1")
				if (objSpan.getAttribute("btnname")!=null &&objSpan.getAttribute("btnname").equals("saveSectionAsBtn")
						&& (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").equals("Save As"))) {
						TLM.accessTLM().addReport("[ REPORT | Application Specific Library ] :  "
							+ "Clicked on the [ save as ] button successfully ..... ",1, "EQ", WebUtility.accessWebUtility().clickElement(objSpan), 1);
						break;
				}}

            int FLAG=0;
            wb = SuiteUtility.accessSuiteUtility().getBatonPopup();
            for(WebElement elem:ElementParser.accessParser().getListOfElements("input",wb)){
            	if(elem.getAttribute("id")!=null &&elem.getAttribute("id").equals("saveAsSectionNameField")){
            		elem.sendKeys(SaveasName);
            		break;
            	}
            }	 
			 for(WebElement elem:ElementParser.accessParser().getListOfElements("input",wb)){
				 if(elem.getAttribute("name")!=null &&elem.getAttribute("name").equals("saveAsSectionBtn")){
					 FLAG+=1;
					 TLM.accessTLM().addReport(" [ API | saveasTestplanSection ] Save as "+SaveasName+" is saved succesfully ",1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
					 break;
				 	 }	
				 }
			 wb = SuiteUtility.accessSuiteUtility().getBatonPopup();
			 WebUtility.accessWebUtility().selectPopupFormButton(wb, "closeButtonNode");


		}
	public void copyFromTestplanSection(String TestplanName,String CopyfromName,TreeMap<String,String> FormatTable){
	/*									Description 	
	 * This Api is used to copy any section in testplan.		
	 * Usage :
	 * TreeMap<String,String> FormatTable1 = new TreeMap<String,String>();
	 * FormatTable1.put("Container","Container Description");
	 * Testplan.accessTestplan().copyFromTestplanSection("Copied TestPlan","CD1",FormatTable1);
	 */
		this.openTestplan(TestplanName);
		Browser.getBrowserInstance().delay(2);
		for(String Node : FormatTable.keySet()){
			for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
				if(elem.getText().trim().equals(Node)){
					TLM.accessTLM().addReport(" [ REPORT | copyFromTestplanSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableRow : ElementParser.accessParser().getListOfElements("td", wb)){	
				if(tableRow.getText().trim().equals(FormatTable.get(Node))){
					TLM.accessTLM().addReport(" [ REPORT | copyFromTestplanSection ] : Clicking done on the "+ tableRow.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(tableRow) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(2);
			elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb = elementparser.getElementObj();
			for (WebElement objSpan : wb.findElements(By.tagName("input"))) {
//				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("button1")
				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").contains("testplanBtnEnabled")
						&& (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").equals("Copy From"))) {
						TLM.accessTLM().addReport("[ REPORT | Application Specific Library ] :  "
							+ "Clicked on the [ Copy from ] button successfully ..... ",1, "EQ", WebUtility.accessWebUtility().clickElement(objSpan), 1);
						break;
				}}
			Browser.getBrowserInstance().delay(5);
			WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			Browser.getBrowserInstance().delay(5);
			int flag=0;
			for (WebElement objSpan : webelementpop.findElements(By.tagName("span"))) {
				if (objSpan.getAttribute("role")!=null &&objSpan.getAttribute("role").equals("treeitem") && objSpan.getText().equals(CopyfromName))
				{									
						objSpan.click();
						break;
				}}
			Browser.getBrowserInstance().delay(2);
			for (WebElement objSpan : webelementpop.findElements(By.tagName("input"))) {
//				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("plannerformButton")){
				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").contains("testplanBtnEnabled")){
					TLM.accessTLM().addReport("[ REPORT | Application Specific Library ] :  "
							+ "Clicked on the [ Copy from ] Clicked on copy from  button successfully ..... ",1, "EQ", WebUtility.accessWebUtility().clickElement(objSpan), 1);
					break;
				}
			}
		}

    }

public void resettoDefaultTestplanSection(String TestplanName,TreeMap<String,String> FormatTable){
	/*
	 ***************************************************************************
		                Function for click on reset to default button
		Usage : 
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("abc");
		 array.add("bcd");
		Testplan.accessTestplan().RestoreWordList(array);
   ***************************************************************************************/
		this.openTestplan(TestplanName);
		Browser.getBrowserInstance().delay(2);
		for(String Node : FormatTable.keySet()){
			for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
				if(elem.getText().trim().equals(Node)){
					TLM.accessTLM().addReport(" [ REPORT | ResettoDefaultTestplan ] : Clicking done on the "+ elem.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableRow : ElementParser.accessParser().getListOfElements("td", wb)){	
				if(tableRow.getText().trim().equals(FormatTable.get(Node))){
					TLM.accessTLM().addReport(" [ REPORT | ResettoDefaultTestplan ] : Clicking done on the "+ tableRow.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(tableRow) == 1 ? 1 : 0, 1);
					break;
				}
			}
			elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb = elementparser.getElementObj();
			for (WebElement objSpan : wb.findElements(By.tagName("span"))) {
				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("button1")
						&& (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").equals("Reset to Default"))) {
										TLM.accessTLM().addReport("[ REPORT | Application Specific Library ] :  "
							+ "Clicked on the [ save as ] button successfully ..... ",1, "EQ", WebUtility.accessWebUtility().clickElement(objSpan), 1);
				}}
				
		}	
    }



	/*************************
 	testplanSettingsSection
	 *************************/
		public void testplanSettingsSection(String Testplaname,String TabName,int flag1){
		/*
		 ***************************************************************************
			                Function for testplanSettingsSection
			 This API is used for changing the tab inside  the testplan settings
		  Usage :
		  	Testplan.accessTestplan().testplanSettingsSection("abc","Supported Formats",1);
		 ***************************************************************************************/
		if(flag1==1){
			this.openTestplan(Testplaname);	
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
			if(elem.getText().trim().equals("Test Plan Settings")){
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_SETTING_TAB");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("ALL", wb)){
			if(Elem.getText().equals(TabName)){
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "+ Elem.getText().trim() + " .. ",
									1,"EQ",WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(TabName);
	//	Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@value='Save Changes']")).click();
		
		}
public void setSupportedFormatInsideTestplan(TreeMap<String,TreeMap<String,ArrayList<String>>> FormatTable){
		/*
		 ***************************************************************************
			                Function for testplanSettingsSection
	This API selects essence formats for given essence table by clicking on Supported Formats tab under selected testplan name in testplan page
     Usage:
		  ArrayList<String> list = new ArrayList<String>();
		  list.add("VC1 Video");
		  list.add("H.264 Video ");
		  TreeMap<String, TreeMap<String, ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		  TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		  innermap.put("ASF", list); 
		  map.put("Containers", innermap);
         Testplan.accessTestplan().setSupportedFormatInsideTestplan(FormatTable);

		 ***************************************************************************************/
	this.objBrowser.objTLM.addReport(" [ API | setSupportedFormatInsideTestplan ] : setSupportedFormatInsideTestplan API is called sucessfully............ ",1);
	/** Close all nodes. **/
	
	
	
//		 elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
//		WebElement wb = elementparser.getElementObj();
		// for(String FORMAT :FormatTable.keySet()){
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
//				ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats").getElementObj())) {
//			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTitlePaneTitleFocus")
//					&& elem.getAttribute("aria-pressed").equals("false") && elem.getText().equals(FORMAT)) {
//				elem.click();
//				break;
//			}
//		}
		// if(FORMAT!="Containers"){
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats").getElementObj()))
		// {
		// if(elem.getText().equals(FORMAT)){
		// elem.click();
		// break;
		// }
		// }
		//
		// }
		for (String Format : FormatTable.keySet()) {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)) {
				if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTitlePaneTitleFocus")
						&& elem.getAttribute("aria-pressed").equals("false") && elem.getText().equals(Format)) {
					elem.click();
					break;
				}
			}
			for (String Key : FormatTable.get(Format).keySet()) {
				if (FormatTable.get(Format).get(Key).isEmpty()) {
					WebUtility.accessWebUtility().editFormElementForLabel(wb, Key, "CheckBox", "ON", "Forward");
				} else {
					for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)) {
						if (Elem.getAttribute("name") != null
								&& Elem.getAttribute("name").equals(FormatTable.get(Format).get(Key).get(1))) {
							
							if (FormatTable.get(Format).get(Key).get(0) == "OFF" && Elem.isSelected()) {
								Elem.click();
								break;
							} else if (FormatTable.get(Format).get(Key).get(0) == "ON" && !Elem.isSelected()) {
								Elem.click();
								break;
							}
						}
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		int save = 0;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if (save == 1) {
				return;
			}
			if (Elem.getAttribute("value") != null && Elem.getAttribute("value").equals("Save Changes")) {
				Browser.getBrowserInstance().delay(5);
				// Elem.click();
				int a = WebUtility.accessWebUtility().clickElement(Elem);
				try {
					if (a == 1) {
						Elem.click();
					}
				} catch (Exception e) {
				}
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "
						+ Elem.getAttribute("value").trim() + " .. ", 1, "EQ", 1, 1);
				Browser.getBrowserInstance().delay(5);
//				WebElement element = SuiteUtility.accessSuiteUtility().getBatonPopup();
//				for (WebElement ele : ElementParser.accessParser().getListOfElements("span", element)) {
//					if (null != ele.getAttribute("data-dojo-attach-point")
//							&& ele.getAttribute("data-dojo-attach-point").equals("containerNode")) {
//						ele.click();
//						save += 1;
//						break;
//					}
//
//				}
			}
		}
//	 } 

//   	Alert alert = this.objBrowser.getDriverInstance().switchTo().alert();
//   	alert.accept();   
    }
public boolean isNodeExists(String Testplaname,TreeMap<String,ArrayList<String>> FormatTable){
	/*----------------------------------------------------------------------------------#
    This function is used for checking weather Testplan with same name  is exists or not
 	   Usage:
 	      TreeMap<String, TreeMap<String, ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		  ArrayList<String> list = new ArrayList<String>();
		  list.add("VC1 Video");
		  list.add("H.264 Video ");
		  TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		  innermap.put("ASF", list); 
		  FormatTable1.put("Containers", innermap);
         Testplan.accessTestplan().isNodeExists(Testplaname,FormatTable);
   # ----------------------------------------------------------------------------------*/
	boolean index =false;	
	int flag=0;
	int value=0;
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb1= elementparser1.getElementObj();
	Browser.getBrowserInstance().delay(5);
	for(String Node : FormatTable.keySet()){
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb1)){
			if(Elem.getText().equals(Node)){
				TLM.accessTLM().addReport(" [ REPORT | isNodeExists ] : Clicking done on the "+ Elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb1= elementparser1.getElementObj();
	for(String Value : FormatTable.get(Node)){
        int length = FormatTable.get(Node).size();
		value+=1;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("td", wb1)){
		if(Elem.getText().trim().equals(Value.trim())){
			flag+=1;
			TLM.accessTLM().addReport(" [ REPORT | isNodeExists ] : "+ Elem.getText() +" is present  .. ",1,"EQ",1, 1);
			if(length==flag){
				return true;
			}
		}
	  }
	}	
	}
	return true;
  }



public HashMap<String,List<String>> getInsideNodeFormatMap(String Testplaname,String Node,String[] arr){
	/*----------------------------------------------------------------------------------#
    This function is used for checking weather Testplan with same name  is exists or not
 	   Usage:
 	      TreeMap<String, TreeMap<String, ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		  ArrayList<String> list = new ArrayList<String>();
		  list.add("VC1 Video");
		  list.add("H.264 Video ");
		  TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		  innermap.put("ASF", list); 
		  FormatTable1.put("Containers", innermap);
         Testplan.accessTestplan().getInsideNodeFormatMap(Testplaname,FormatTable);
   # ----------------------------------------------------------------------------------*/
	Testplan.accessTestplan().openTestplan(Testplaname);
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	int flag=0;
	WebElement wb1= elementparser1.getElementObj();
	for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb1)){
		if(Elem.getText().trim().equals(Node) ){
			TLM.accessTLM().addReport(" [ REPORT | getInsideNodeFormatMap ] : Clicking done on the "+Elem.getText()+ " .. ",1,"EQ", WebUtility.accessWebUtility().clickElement(Elem), 1);	
			break;
		}
	}
	Browser.getBrowserInstance().delay(5);
//	Table objTable=null;
	HashMap<String,List<String>> Data = new HashMap<String,List<String>>(); 
	int flag1 ;
	for(String value : arr){
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb1)){
			List<String> list2 = new ArrayList();
			flag1= 0;
			Table objTable = new Table(tableElem);
			if(objTable.getCellInstance(0,0).getText().trim().equals(value)){
				flag1 = 1;
				int row = objTable.getRowCount();
				for(int i=1; i<row;i++){
					try{
						list2.add(objTable.getCellInstance(i,0).getText().trim());
						}catch(Exception e){
							}
				}
			}
			if(flag1==1){
				Data.put(value,list2);
				break;
			}
		}
	}
	return Data;
}
public void saveTestplanVersion(){
	/*
	 ***************************************************************************
		                Function for testplanSettingsSection
This API selects essence formats for given essence table by clicking on Supported Formats tab under selected testplan name in testplan page
 Usage:
	  ArrayList<String> list = new ArrayList<String>();
	  list.add("VC1 Video");
	  list.add("H.264 Video ");
	  TreeMap<String, TreeMap<String, ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
	  TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
	  innermap.put("ASF", list); 
	  map.put("Containers", innermap);
     Testplan.accessTestplan().SaveTestplanVersion();

	 ***************************************************************************************/

	Testplan.accessTestplan().testplanSettingsSection("abc","Versions",1);
	this.objBrowser.objTLM.addReport(" [ API | setSupportedFormatInsideTestplan ] : setSupportedFormatInsideTestplan API is called sucessfully............ ",1);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
	WebElement wb = elementparser.getElementObj();
	WebUtility.accessWebUtility().editFormElementForLabel(wb,"Comment (for new version)","text","This is summary","Forward");
	for (WebElement tableElem : ElementParser.accessParser().getListOfElements("input", wb)){
		if(tableElem.getAttribute("value").equals("Save new version")){
			WebUtility.accessWebUtility().clickElement(tableElem);
		}
	}
}

public void createTestplanVersion(String TestplanName,String VersionName){
	/* This API creates a version for user given testplan by clicking on version tab which is to be given under selected testplan

      TestPlanName : name of test plan for which you creates a version | <"Video Test Plan">
      VersionName : name of version which you gives for selected testplan | <"Test version">
      					"" for no comments 
      Returns:
           None
      Usage:
          Testplan.accessTestplan().createTestplanVersion("Video Test Plan", "Test version")
	 */
	
		
        int flag=0;
	    TLM.accessTLM().addReport("-------------------------------------------------------------------------------------------",1);
		TLM.accessTLM().addReport(" [ API | createTestplanVersion ] : Create Version of testplan "+TestplanName+"........",1);
		
		if(master.UI_REST == "UI") {
			try{
				Testplan.accessTestplan().testplanSettingsSection(TestplanName,"Versions",1);
				Browser.getBrowserInstance().delay(2);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
				WebElement wb = elementparser.getElementObj();			
				for (WebElement spanObj :ElementParser.accessParser().getListOfElements("input", wb)) {
					
					if(flag==1  && spanObj.getAttribute("value")!=null && spanObj.getAttribute("value").equals("Save new version")){
						TLM.accessTLM().addReport(" [ API | createTestplanVersion ] : "+spanObj.getAttribute("value")+" clicking on it. ",1, "EQ",WebUtility.accessWebUtility().clickElement(spanObj), 1);
						break;
					}
					if(spanObj.getAttribute("data-dojo-attach-point")!=null &&spanObj.getAttribute("data-dojo-attach-point").equals("commentBox")){
						spanObj.sendKeys(VersionName);
						flag+=1;
					}
				  }
			}
			catch(Exception e){}
			
		}else if (master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().createTestplanVersion(TestplanName , VersionName,null);
			this.openTestplan(TestplanName);
			Testplan.accessTestplan().testplanSettingsSection(TestplanName,"Versions",1);
			Browser.getBrowserInstance().delay(2);

		}
	    TLM.accessTLM().addReport("-------------------------------------------------------------------------------------------",1);
	    
	   }


public void deleteTestplanVersion(String TestplanName,String VersionNumber,String VersionName,int tab){
	/* This API deletes a testplan version from version table by clicking on delete icon in table version

    Parameters:
        TestPlanName : name of test plan which you select for deletion | <"Video Test Plan">
        VersionName : name of version which you select for deletion | <"Test version">
    Returns:
         None
    Usage:
         Testplan.accessTestplan().deleteTestplanVersion("Video Test Plan","Test version",1)
	 */
	    TLM.accessTLM().addReport("-------------------------------------------------------------------------------------------",1);
		TLM.accessTLM().addReport(" [ API | deleteTestplanVersion ] : Delete Version  "+TestplanName+"........",1);
		if(master.UI_REST == "UI") {
				
			try{
				if(tab==1){
					Testplan.accessTestplan().testplanSettingsSection(TestplanName,"Versions",1);
				}
				List<WebElement> list=new ArrayList<WebElement>();
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
				WebElement wb = elementparser.getElementObj();
			outer: for (WebElement TableObj :ElementParser.accessParser().getListOfElements("table", wb)) {
				//	testPlanVersionTable
					if(TableObj.getAttribute("class")!=null && TableObj.getAttribute("class").equals("normaltable")){
						Table objTable = new Table(TableObj);
						int row = objTable.getRowCount();
						int TotalCol=objTable.getColCountOfRow(row-1);
						int col1=objTable.getColIdxOfHeader("Version");
						int col=objTable.getColIdxOfHeader("Comment");
						int actionCol=objTable.getColIdxOfHeader("Actions");
					 for (int i =0;i<row;i++){
							if(objTable.getCellInstance(i,col1).getText().equals(VersionNumber) && objTable.getCellInstance(i,col).getText().equals(VersionName)){
	//								for(int j=0;j<TotalCol;j++){
	//									if(j>3){
										list=objTable.getCellInstance(i,actionCol).findElements(By.tagName("span"));
										for(WebElement element :list){
											if(null!=element.getAttribute("title") && element.getAttribute("title").contains("Delete")){
												TLM.accessTLM().addReport(" [ API | deleteTestplanVersion ] Click on delete icon . ",1, "EQ",WebUtility.accessWebUtility().clickElement(element), 1);
												 WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
												 for(WebElement elem:ElementParser.accessParser().getListOfElements("span",webelementpop)){
													 if(elem.getText().equals("OK")){
														 TLM.accessTLM().addReport(" [ API | deleteTestplanVersion ] Click on Ok to confirm deletion of version . ",1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
														 break outer;
											 }
										 }
									}
								 }
							}
						}
					}
				}	
			}
			catch(Exception e){}
		    TLM.accessTLM().addReport("-------------------------------------------------------------------------------------------",1);
		}else if (master.UI_REST == "REST") {
			Integer VersionNumber_int = Integer.valueOf(VersionNumber);
			RestApiCaller.accessRestApiCaller().deleteGivenTestplanVersionNumber(TestplanName,VersionNumber_int,null);
		}
	   }



//public void selectTestplanVersionTableElem(String ElemName,String ActionName){
   /*

     This API selects testplan version table element by clicking on icon which is to be given under version table

     Parameters:
             ElemName : name of element which you selects | <"Test version">
             ActionName : name of action which you selects for element name | <"CLICK","EXPORT","VIEW">
     Return:
         None
     Usage:
         Testplan.SelectTestplanVersionTableElem(BrowserObj,TLM,"Test version","VIEW")

   */
    
//    TLM.AddReport("ALB [Testplan::SelectTestplanVersionTableElem] : Select version table elements..",APITab)
//    ActionTable = {
//                    'DELETE'      : 'delete',
//                    'EXPORT'      : 'page_package',
//                    'RETRIEVE'    : 'testplan',
//                    'VIEW'        : 'icon_version-preview'
//                  }
//    time.sleep(1)
//    SelectTestPlanSettingFromLeftPan(BrowserObj,TLM,"Testplan",APITab+1)
//    SelectMasterTab(BrowserObj,TLM,'Versions',APITab+1)
//    FormObj = Utility.GetGUIObj(BrowserObj,TLM,'TESTPLAN_VERSION_FORM','Form',APITab)
//    if(FormObj.GetStatus() == 0):
//        return 0
//    ElemListObj = FormObj.GetElementObjList('table')
//    if (len(ElemListObj) < 2):
//        TLM.AddReport("MESS : Version table not present under Version Tab ..",APITab,'EQ',0,1)
//        return
//    TableObj = Table(ElemListObj[0])
//    RowVal = TableObj.GetElementRow('Comment',ElemName)
//    if (RowVal == -1):
//        TLM.AddReport("STEP : Search element <"+repr(ElemName)+"> of version table..",APITab,'EQ',0,1)
//        return
//    else:
//        TLM.AddReport("STEP : Search element <"+repr(ElemName)+"> of version table..",APITab,'EQ',1,1)
//    if (not ActionTable.has_key(ActionName)):
//        TLM.AddReport("MESS : Action name <"+repr(ActionName)+"> is not valid ..",APITab,'EQ',0,1)
//        return
//    ActionNameString = "(.*)"+ActionTable[ActionName]+"(.*)"
//    TotalCols = TableObj.GetColCountOfRow(RowVal)
//    Col = 0
//    while(Col < TotalCols):
//        ElemList = TableObj.GetElementObjList(RowVal,Col)
//        for Elem in ElemList:
//            if(re.match(ActionNameString,Elem.GetElementText(),re.I)):
//                TLM.AddReport("STEP : Click on <"+repr(ActionName)+"> of version "+repr(ElemName)+" ..",APITab,'EQ',Elem.Click('L'),1)
//                return
//        Col += 1
//    TLM.AddReport("MESS : Action name <"+repr(ActionName)+"> is not present for version "+repr(ElemName)+" ..",APITab,'EQ',0,1)

//}
public TreeMap<String,TreeMap<String,String>> getLCDetailsForSpecificSection(String Testplaname,String Section){
	
	  this.openTestplan(Testplaname);
	  //Browser.getBrowserInstance().delay(2);
	  this.selectTestplanSection(Section);
	  //Browser.getBrowserInstance().delay(2);	  
	  Table objTable=null;
	  Browser.getBrowserInstance().delay(2);
	  ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	  WebElement wb1= elementparser1.getElementObj();
	  for (WebElement TableObj :ElementParser.accessParser().getListOfElements("table", wb1)) {
			if(TableObj.getAttribute("id").equals("myTable")){
				objTable = new Table(TableObj);
				break;	
		  }
	    }
	    TreeMap<String,TreeMap<String, String>> FormatTable = new TreeMap<String, TreeMap<String, String>>();
	    List<WebElement> Inputlist1=new ArrayList<WebElement>();
	    List<WebElement> Inputlist2=new ArrayList<WebElement>();
	    Boolean value= null;
	    int row = objTable.getRowCount();
		for(int i=0;i<row;i++){
			TreeMap<String, String> innermap=new TreeMap<String, String>(); 
			int TotalCol=objTable.getColCountOfRow(i);
			if(TotalCol>1){
					if(objTable.getCellInstance(i,0).findElements(By.tagName("input"))!=null && objTable.getCellInstance(i,1).findElements(By.tagName("input"))!=null &&
					   objTable.getCellInstance(i,2).findElements(By.tagName("input"))!=null){
							Inputlist1=objTable.getCellInstance(i,1).findElements(By.tagName("input"));
							Inputlist2=objTable.getCellInstance(i,2).findElements(By.tagName("input"));
							if(Inputlist1.isEmpty()==false){
							if(Inputlist1.get(0).getAttribute("type")!=null && Inputlist1.get(0).getAttribute("type").equals("checkbox")){
								value=Inputlist1.get(0).isSelected();
								innermap.put("Log",value.toString()); 
							}}
							if(Inputlist2.isEmpty()==false){
							if(Inputlist2.get(0).getAttribute("type")!=null && Inputlist2.get(0).getAttribute("type").equals("checkbox") && Inputlist2.isEmpty()==false){
								value=Inputlist2.get(0).isSelected();
								innermap.put("Check",value.toString()); 		
							}	}
						   if(Inputlist1.isEmpty()){
									innermap.put("Log","--");
							}
							if(Inputlist2.isEmpty()){
									innermap.put("Check","--");
							}
							
					}}
			if(!objTable.getCellInstance(i,0).getText().equals("Feature")){
				FormatTable.put(objTable.getCellInstance(i,0).getText().trim(),innermap);
			}
				}
		
		
		TreeMap<String,TreeMap<String, String>> returnFormatTable = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> blank1 = new TreeMap<String, String>();
		
		for(String Feature : FormatTable.keySet()){
			try{
				try{
					if(FormatTable.get(Feature).equals(blank1)){
					}else{
						returnFormatTable.put(Feature, FormatTable.get(Feature));
						}
					}catch(NullPointerException e){
						}
				}catch(Exception e){
					}
		}
		
		
		return returnFormatTable;
}

public void selectTestplanAction(String testPlanName ,ArrayList<String> array,int flag0) {
	
	/*
	 ***************************************************************************
		                Function for Actions in testplan setting tab
      ArrayList<String> array = new ArrayList<String>();
	  array.add("Enable log for all features");
	  array.add("Disable log for all features");
	  array.add("Enable check for all features");
	  array.add("Disable check for all features");
	  array.add("Send Test Plan PDF");  
     Testplan.accessTestplan().selectTestplanAction();
	
	Usage : 
 		ArrayList<String> array = new ArrayList<String>();
		array.add("Enable log for all features");
		Testplan.accessTestplan().selectTestplanAction(array);
	 ***************************************************************************************/
	
	if(master.UI_REST == "UI") {
			
		Testplan.accessTestplan().testplanSettingsSection(testPlanName,"Actions",flag0);
		this.objBrowser.objTLM.addReport(" [ API | selectTestplanAction ] : selectTestplanAction API is called sucessfully............ ",1);
		
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		//WebUtility.accessWebUtility().editFormElementForLabel(wb,"Enable log for all features","Edit","","Forward");
		for (String element : array){
			elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb = elementparser.getElementObj();
			elemloop: for (WebElement tableElem : ElementParser.accessParser().getListOfElements("a", wb)){
				System.out.println("LINK>" + tableElem.getText());
				if(tableElem.getText().equals(element)){
					WebUtility.accessWebUtility().clickElement(tableElem);
	//				Alert alert = this.objBrowser.getDriverInstance().switchTo().alert();
	//			   	alert.accept();  
					ElementParser ep = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
					for(WebElement we : ElementParser.accessParser().getListOfElements("input",ep.getElementObj()))
					{
						if(we.getAttribute("value")!= null && we.getAttribute("value").equals("OK"))
						{
							objWebUtility.accessWebUtility().clickElement(we);
							break elemloop;
						}
					}
					
					}
				}
			}
	}else if (master.UI_REST == "REST") {
		for ( String acionName : array )
		{		
			RestApiCaller.accessRestApiCaller().performActionOfSelectedTestplan(testPlanName, acionName, null);
		
		}
	}
	
//ADding for handling dialog for acceptance
	
//	if(tableElem.getAttribute("value")!=null && tableElem.getAttribute("value").equals("Enable log for all features")){
//		WebUtility.accessWebUtility().clickElement(tableElem);
//	}

}
/****************************************************************************************
 * 							    	Verification settings
 ****************************************************************************************/
public void verificationsettings(TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable){
	/*							DESCRIPTION
	 * This API is used for changing the global settings. 
	 * Usage :
	 * TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable= new TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>>();
		TreeMap<String,TreeMap<String,ArrayList<String>>>  innerMap1= new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		TreeMap<String,ArrayList<String>> innerMap2= new TreeMap<String,ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("CheckBox");
		innerMap2.put("value",list);
		innerMap1.put("Report Conformance Warnings", innerMap2);
		FormatTable.put("Conformance Checks settings", innerMap1);
		Testplan.accessTestplan().Verificationsettings(FormatTable);
	 */
	try {
	this.objBrowser.objTLM.addReport("ALB [Verification settings] : Clicking on verification settings", 1);
	this.selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
	Browser.getBrowserInstance().delay(5);
	for (WebElement element:ElementParser.accessParser().getListOfElements(
			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
			element.click();
			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
			break;	}
	}
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb= elementparser1.getElementObj();
	List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
	for(String Setting : FormatTable.keySet()){
		if(Setting!="Common settings"){
			for(WebElement Name :SettingName){
				if(Name.getText().equals(Setting)){
					Name.click();
					break;
				}
			}
			}
    int flag2=0;
	elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb= elementparser1.getElementObj();
	for(String Labelname:FormatTable.get(Setting).keySet()){
		for(String itemName :FormatTable.get(Setting).get(Labelname).keySet()){
				if(itemName.equals("CheckBox")||itemName.equals("RadioButton")||itemName.equals("SetOption")||itemName.equals("Combo") ||itemName.equals("DropDownMenuForm")){
					WebUtility.accessWebUtility().editFormElementForLabel(wb,Labelname,itemName,FormatTable.get(Setting).get(Labelname).get(itemName).get(0),"Forward");
				}
				else {
					List<WebElement> Arrows = ElementParser.accessParser().getListOfElements("div", wb);
					for(WebElement arrowName:Arrows){
						//if(flag2==0 && arrowName.getAttribute("src")!=null && arrowName.getAttribute("src").contains("testplan/arrows/right/arrow_right_normal1.png") && arrowName.getAttribute("name")!=null&&arrowName.getAttribute("name").equals(Labelname)){								
						if(flag2==0 &&  arrowName.getAttribute("name")!=null&&arrowName.getAttribute("name").equals(Labelname)){								
							
							arrowName.click();
							flag2=1;
							break;
							}
					}
					Browser.getBrowserInstance().delay(2);
					elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					wb= elementparser1.getElementObj();
					int flag=0;
					int flag1=0;
					for(String itemName2 :FormatTable.get(Setting).get(Labelname).keySet()){
						
						if(itemName2.equals("ToleranceDurationFrames")){
							for (WebElement elemdouble : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
								{ if(flag1==1){break;}
								Table objTabledouble = new Table(elemdouble);
								int Row =objTabledouble.getRowCount();
								for(int row=0;row<Row;row++){
									if(objTabledouble.getCellInstance(row,0).getText().equals("Tolerance Duration")){
										int MainRow=row+3;
										WebUtility.accessWebUtility().editFormElementForLabel(objTabledouble.getRowInstance(MainRow),"Tolerance Duration","Edit","50","Forward");
										flag1=1;
										break;
										}
									}
								}
							}else{
								for(String arrayvalue : FormatTable.get(Setting).get(Labelname).get(itemName2)){
									if(arrayvalue.equals("Combo")){
										int index =FormatTable.get(Setting).get(Labelname).get(itemName2).indexOf(arrayvalue);
										for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
											{ if(flag==1)
												{ break;
												}
											Table objTable = new Table(elem);
											int Row =objTable.getRowCount();
											for(int row=0;row<Row;row++){
												if(objTable.getCellInstance(row,0).getText().equals(itemName2)){
													List<WebElement> list = new ArrayList<WebElement>();
													list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
													for (WebElement e : list) {
														if(e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){
															e.click();
															ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
															for(WebElement  elem1 : ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj())){
																if(elem1.getText().trim().equals(FormatTable.get(Setting).get(Labelname).get(itemName2).get(index+1))){
																	elem1.click();
																	flag+=1;
																	break;
																	}
																}
															}
														}
													}		
												}
											}
										}
										else if(arrayvalue.equals("Edit") && (flag1 !=1) ){
											int index =FormatTable.get(Setting).get(Labelname).get(itemName2).indexOf(arrayvalue);
											WebUtility.accessWebUtility().editFormElementForLabel(wb,itemName2,FormatTable.get(Setting).get(Labelname).get(itemName2).get(index),FormatTable.get(Setting).get(Labelname).get(itemName2).get(index+1),"Forward");
										}
									}
					}
					if(FormatTable.get(Setting).get(Labelname).get(itemName2).get(0).equals("Combo")){
							
						} else{
							WebUtility.accessWebUtility().editFormElementForLabel(wb,itemName2,FormatTable.get(Setting).get(Labelname).get(itemName2).get(0),FormatTable.get(Setting).get(Labelname).get(itemName2).get(1),"Forward");
							}
								
								
								
							}
													
						
					}
			}
		  }
	}
	Browser.getBrowserInstance().delay(5);
	WebUtility.accessWebUtility().selectFormButton(null, "Save");
	}catch(Exception e) {
		e.printStackTrace();
	}
}

public void audioTrackLayout(){
	/* Decsription : Any changes required in Audio track layout.
	 * Usage :
	 * TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable
	 * TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable= new TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>>();
		TreeMap<String,TreeMap<String,ArrayList<String>>>  innerMap1= new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		TreeMap<String,ArrayList<String>> innerMap2= new TreeMap<String,ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("CheckBox");
		innerMap2.put("value",list);
		innerMap1.put("Report Conformance Warnings", innerMap2);
		FormatTable.put("Conformance Checks settings", innerMap1);
		Testplan.accessTestplan().Verificationsettings(FormatTable);
	 */
	this.objBrowser.objTLM.addReport("ALB [Verification settings] : Clicking on verification settings", 1);
	this.selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb= elementparser1.getElementObj();
	List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
	for(WebElement Name :SettingName){
				if(Name.getText().equals("Audio settings")){
					Name.click();
					break;
				}
	}
  int flag=0;
  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
			{ 
		  		if(flag==1){break;}	
				Table objTable = new Table(elem);
				int Row =objTable.getRowCount();
				if(Row==1){
					for(int row=0;row<Row;row++){
						System.out.println(objTable.getCellInstance(row,0));
						System.out.println(objTable.getCellInstance(row,0).getText());
					}
				}
				
//					if(objTable.getCellInstance(row,0).findElements(By.tagName("span"))!=null && objTable.getCellInstance(row,0).findElements(By.tagName("span")).get(0)!=null){
//						System.out.println(objTable.getCellInstance(row,0).findElements(By.tagName("span")).get(0).getText());
//					}
//					if(objTable.getCellInstance(row,0).findElements(By.tagName("span"))!=null && objTable.getCellInstance(row,0).findElements(By.tagName("span")).get(0).getText().equals("Audio Track Layout")){
//							List<WebElement> list = new ArrayList<WebElement>();
//							list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
//							for (WebElement e : list) {
//									if(e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){
//										e.click();
//										ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
//										for(WebElement  elem1 : ElementParser.accessParser().getListOfElements("ALL", DropDown.getElementObj())){                      	
//											  if(elem1.getText().trim().equals("16")){
//												    elem1.click(); 
//													flag+=1;
//													break;
//											  										}
//										}
//							        }
//							}
//					}		
			  }
			}
//			}
										
//										else if(arrayvalue.equals("Edit") && (flag1 !=1) ){
//											int index =FormatTable.get(Setting).get(Labelname).get(itemName2).indexOf(arrayvalue);
//											WebUtility.accessWebUtility().editFormElementForLabel(wb,itemName2,FormatTable.get(Setting).get(Labelname).get(itemName2).get(index),FormatTable.get(Setting).get(Labelname).get(itemName2).get(index+1),"Forward");
//										}
//									}
//									if(FormatTable.get(Setting).get(Labelname).get(itemName2).get(0).equals("Combo")){
//										
//									}
//									else{
//										WebUtility.accessWebUtility().editFormElementForLabel(wb,itemName2,FormatTable.get(Setting).get(Labelname).get(itemName2).get(0),FormatTable.get(Setting).get(Labelname).get(itemName2).get(1),"Forward");
//									}
//								
//								}
//								
//							}
//							
//						}
//						
//					}
//			}
//		  }
//  	WebUtility.accessWebUtility().selectFormButton(null, "Save");
//}
public void removeAudioTrackLayout(ArrayList<String> layouttrackfor){
	/*
	 * Usage :ArrayList<String> LIST = new ArrayList<String>();
	 * LIST.add("Layout for 4 tracks:")
	 * LIST.add("Layout for 2 tracks:")
	 * Testplan.accessTestplan().removeAudioTrackLayout(LIST);
	 */
	this.objBrowser.objTLM.addReport("[POS_GUI |removeAudioTrackLayout] : Clicking on verification settings", 1);
	Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb= elementparser1.getElementObj();
	List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
	for(WebElement Name :SettingName){
		if(Name.getText().equals("Common settings")){
			Name.click();
		}
		if(Name.getText().equals("Audio settings")){
			Name.click();
			break;
		}
	}
	Browser.getBrowserInstance().delay(5);
	elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb= elementparser1.getElementObj();
	int flag=0;
	for(WebElement elem : ElementParser.accessParser().getListOfElements("table",wb)){
	try{
		if(flag==1){break;}
		Table objTable = new Table(elem);
		int Row =objTable.getRowCount();
		int Col =objTable.getColCountOfRow(Row-1);
		for(int row=0;row<Row;row++){
			if(objTable.getCellInstance(row,0).getText().equals("Audio Track Layout")){
				List<WebElement> list = new ArrayList<WebElement>();
				for(String value : layouttrackfor){
				list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
				for (WebElement e : list) {
					if(e.getText().trim().equals(value)){
						int index=list.indexOf(e);
						list.subList(index, list.size()).clear();
						Collections.reverse(list);
						for(WebElement elem1 : list){
							if(elem1.getText().trim().equals("Remove layout")){        	  							
								  TLM.accessTLM().addReport(" [ REPORT |removeAudioTrackLayout ] :Clicking on remove layout",
											1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1 ?1:0, 1);                        	                      
	                        	  break;
	                       }
						}
						String msgDeleteALLTemplate = null;
						for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb)){
							 
							if(Elem.getText().equals("Save")){
								Elem.click();							
							    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
							    if(msgDeleteALLTemplate.equals("Global verification settings saved")){
							    	flag=1;
							    	break;
							    }}}
					}
				}
			}
			}}}
			catch(Exception e){}
			}

	
}


public void removeAudioProgramConfiguration(ArrayList<String> layouttrackfor){
	/*
	 * Usage :ArrayList<String> LIST = new ArrayList<String>();
	 * LIST.add("Layout for 4 tracks:")
	 * LIST.add("Layout for 2 tracks:")
	 * Testplan.accessTestplan().removeAudioTrackLayout(LIST);
	 */
	this.objBrowser.objTLM.addReport("[POS_GUI |TC_TP_0485] : Clicking on verification settings", 1);
	Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb= elementparser1.getElementObj();
	List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
	for(WebElement Name :SettingName){
		if(Name.getText().equals("Common settings")){
			Name.click();
		}
		if(Name.getText().equals("Audio settings")){
			Name.click();
			break;
		}
	}
	Browser.getBrowserInstance().delay(5);
	elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb= elementparser1.getElementObj();
	int flag=0;
	for(WebElement elem : ElementParser.accessParser().getListOfElements("table",wb)){
	try{
		if(flag==1){break;}
		Table objTable = new Table(elem);
		int Row =objTable.getRowCount();
		int Col =objTable.getColCountOfRow(Row-1);
		for(int row=0;row<Row;row++){
			if(objTable.getCellInstance(row,0).getText().equals("Audio Track Layout")){
				List<WebElement> list = new ArrayList<WebElement>();
				for(String value : layouttrackfor){
				list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
				for (WebElement e : list) {
					if(e.getText().trim().equals(value)){
						int index=list.indexOf(e);
						list.subList(index, list.size()).clear();
						Collections.reverse(list);
						for(WebElement elem1 : list){
							if(elem1.getText().trim().equals("Remove layout")){        	  
								  elem1.click();
	                        	  WebUtility.accessWebUtility().clickElement(e);
	                        	  flag+=1;
	                        	  break;
	                       }
						}
					}
				}
			}
			}}}
			catch(Exception e){}
			}

	
}

/****************************************************************************************
 * 									Go To Conformance Checks
 ****************************************************************************************/
public void gotoConformanceChecks(){
	/*
	 ***************************************************************************
		                Function for gotoTestplanPage
     	 Usage:
     	    Testplan.accessTestplan().gotoConformanceChecks();
	 *****************************************************************************/
	this.objBrowser.objTLM.addReport("ALB [gotoConformanceChecks] : This API takes you to Conformance page.", 1);
	Browser.getBrowserInstance().delay(5);
	this.selectoptionfromDropDown("Planner/TestPlanSettings/ConformanceChecks");
	
		}
public void selectoptionfromDropDown(String menuitem){
	/*************************************************************
	   Click on drop down and select the required option on alert drop down
	 * Parameter :
	 		"Planner/Test Plan Settings/Conformance Checks"  		 
	 * Uasge : 
	   this.selectoptionfromDropDown("Planner/Test Plan Settings/Conformance Checks");
	 *************************************************************/
	int flag = 0;
	SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
	Browser.getBrowserInstance().delay(5);
	if(menuitem.contains("TestPlans")){
			for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Test Plans")) {
					WebUtility.accessWebUtility().clickElement(elem);
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
					WebElement wb = elementparser.getElementObj();
					List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
					for (WebElement element : elemList) {
						if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
							TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							flag = 1 ;
							break;
							}
						}
					if(flag == 1 ){
						break;
					}
				}}}
		flag=0;
		if(menuitem.contains("TestPlanSettings/")){
			for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag = 1 ;
						break;
						}
					}}
				if(flag == 1 )
					break;
				}}
			
	}
public int selectNodeforConformanceChecks(String Page){
	/********************************************************************************************
	 * <This API takes user to All,Container,Audio,Video and Data in Conformance page. 
	 * 
	 * Parameters : "All","Container","Audio","Video" and "Data"
	 * Calling :  Testplan.accessTestplan().selectLeftPaneNode("All");
	 *********************************************************************************************/
	this.objBrowser.objTLM.addReport("ALB [Conformancepage] : This API takes user to specified Conformance Page.", 1);
	int count = 0;
	int row = 0 ;
	int col = 0;
	this.gotoConformanceChecks();
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
	WebElement wb = elementparser.getElementObj();
	List<WebElement> elemList = ElementParser.accessParser().getListOfElements("table", wb);
	while (count < elemList.size()) {
		Table objTable = new Table(elemList.get(count));
		row = objTable.getRowCount();
		col = objTable.getColCountOfRow(row-1);
		for(int i =0 ; i<row; i++){
			for(int j =0; j<col; j++){
				if(objTable.getCellInstance(i, j).getText().equals(Page)){
					List<WebElement> list = new ArrayList<WebElement>();
					list = ElementParser.accessParser().getListOfElements("div",objTable.getCellInstance(i, j));
					for (WebElement e : list){
						TLM.accessTLM().addReport(" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "+ e.getAttribute("title").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						return 1;
						}
					}
				}
			}
		}
	return 0;
	}

public void quickEditConformanceCheck(String CheckID,int Enabled,int Severity){
		/********************************************************************************************
		 * <This API takes is used for Quick Edit in conformance page
		 * 
		 * Parameters :if Enabled is 1 it means checkbox off and Severity is 1 it means selecting error
		 * by default enabled is cheked and severity is Warning
		 * Usage :  
		 * Testplan.accessTestplan().quickEditConformanceCheck("13510",1,1);
		 * Testplan.accessTestplan().quickEditConformanceCheck("13510");
		 * Testplan.accessTestplan().quickEditConformanceCheck("13510",1);
		 *Testplan.accessTestplan().quickEditConformanceCheck("13510",1);
		 *********************************************************************************************/
		this.gotoConformanceChecks();
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb= elementparser1.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Quick Edit");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Check ID", "Edit",CheckID,"Forward");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"Next");
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(Enabled==1){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Enabled", "CheckBox","OFF","Forward");
		}
		if(Severity==1){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Severity", "Combo","Error","Forward");
		}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"Save");
		}


public void editConformanceChecks(ArrayList<String> array) {
	
	/*							DESCRPITION 
	 * 		To use Quick edit in conformance checks
	 * 	  {AAC Audio:{6005:{"OFF" :"Warning"}}}
	 * 	  TreeMap<String,TreeMap<String,TreeMap<String,String>>> FormatTable = new TreeMap<TreeMap<TreeMap<String>>>();
		  ArrayList<String> list = new ArrayList<String>();
		  list.add("VC1 Video");
		  list.add("H.264 Video ");
		  TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		  innermap.put("ASF", list); 
		  FormatTable1.put("Containers", innermap);
	 * 
	 * 
	 */
	Testplan.accessTestplan().gotoConformanceChecks();
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb= elementparser1.getElementObj();
	for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)){
		if(elem.getText().equals("AAC Audio")){
			elem.click();
			break;
		}
	}
	Browser.getBrowserInstance().delay(5);
	elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb= elementparser1.getElementObj();
	WebUtility.accessWebUtility().selectFormButton(null,"Edit");
	elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb= elementparser1.getElementObj();
	Browser.getBrowserInstance().delay(2);
	WebUtility.accessWebUtility().editFormElementForLabel(wb,"6005","CheckBox","OFF","Forward");
	WebUtility.accessWebUtility().editFormElementForLabel(wb,"6005", "Combo","Warning","Forward");
	WebUtility.accessWebUtility().selectFormButton(null,"Save");
}

public void uploadConformanceFile(String filepath){
	/* **************************************************************************************** 			
	 * 								Function for uploadConformanceFile
	 * ***************************************************************************************
		This API is used to upload Test iamges or color bar images.
    Usage:		 
         String filepath="\\batonDump\\Testplan\\\\DefaultTestPlan\\Global Test Plan.xml";
		Testplan.accessTestplan().uploadConformanceFile(filepath);
	 * 
	 */
	String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+filepath;
	//Testplan.accessTestplan().gotoConformanceChecks();
	Navigator.navigateTo("Conformance Checks");
	Browser.getBrowserInstance().delay(2);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	WebUtility.accessWebUtility().selectFormButton(null, "Import");
	WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
	for (WebElement Elem :List1){		
		if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").equals("file")){
			Elem.sendKeys(FilePath);
			Browser.getBrowserInstance().delay(1);
			break;
		}
		}
	for(WebElement elem :webelementpop.findElements(By.tagName("a"))){
		if(elem.getText().equals("Import")){
			elem.click();
			//Browser.getBrowserInstance().delay(1);
			break;
		}	
	}  
}
/**************************************************************************************************************************************
 * 										API'S FOR TEST/COLOR BAR Images (2)
 **************************************************************************************************************************************/
public void uploadTestColorBarImage(TreeMap<String,TreeMap<String,String>> FileDetails){
	/* **************************************************************************************** 			
	 * 								Function for uploadTestColorBarImage
	 * ***************************************************************************************
		This API is used to upload Test iamges or color bar images.
    Usage:		 
		  TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		  TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		  innermap.put("filepath","Caption"); 
		  map.put("Type", innermap);
          Testplan.accessTestplan().uploadTestColorBarImage(FormatTable);
	 * 
	 */
	String FilePath=null;
	Browser.getBrowserInstance().delay(5);
//	Navigator.navigateTo("Test");
	this.selectoptionfromDropDown("Planner/TestPlanSettings/Images");
	Browser.getBrowserInstance().delay(2);
	for(String type :FileDetails.keySet()){
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(type);
	}
	WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	//BlackTheme
//	WebUtility.accessWebUtility().selectFormButton(null, "Add");
	SuiteUtility.accessSuiteUtility().clickOnDivWithText("Add");
	WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	
	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);	
	for(String type :FileDetails.keySet()){
		for(String filepath : FileDetails.get(type).keySet()){
			FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+filepath;
			for (WebElement Elem :List1){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").equals("file")){
					if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
						FilePath = FilePath.replace("/", "\\");
					}
					System.out.println("FILE PATH ==== " + FilePath);
					Elem.sendKeys(FilePath);
					Browser.getBrowserInstance().delay(1);
					break;
				}
			}}}
//	for(String type :FileDetails.keySet()){
//		for(WebElement elem :List1){
//					if(elem.getAttribute("value").equals("colorBarType") && type.contains("Colorbar")){
//						elem.click();
//						break;
//					}
//		}
//		for(String filepath : FileDetails.get(type).keySet()){
//				FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+filepath;
//				
//				
//				if(FileDetails.get(type).get(filepath)!=null){
//					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Caption","Edit",FileDetails.get(type).get(filepath),"Forward");
//				}	
//				break;
//			}
//		}		
	for(WebElement elem :webelementpop.findElements(By.tagName("a"))){
		if(elem.getText().equals("Upload")){
			elem.click();
		//	Browser.getBrowserInstance().delay(1);   Not required : Misses toaster message
			break;
		}	
	}  
}


public void deleteImages(String filename, String ImageOption){
	/* **************************************************************************************** 			
	 * 								Function for deleteTestColorBarImage
	 * ***************************************************************************************
	This API is used to Delete TestImage or ColorBarImage or logo image.
	
	Usage :
          Testplan.accessTestplan().deleteTestColorBarImage("abc");
	 */
	
	Browser.getBrowserInstance().delay(6);
	this.selectoptionfromDropDown("Planner/TestPlanSettings/Images");
	Browser.getBrowserInstance().delay(2);
	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(ImageOption);
	WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	WebUtility.accessWebUtility().selectFormButton(null, "Publish to Checker Servers");
	String ToasterMessage=SuiteUtility.accessSuiteUtility().getToasterMessage();
	TLM.accessTLM().addReport("The toaster message is "+ToasterMessage, 1);
	
	int flag=0;
	
	ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb1 = elementparser1.getElementObj();
	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", wb);
	for(WebElement elem : List1){
		if(flag==1 && elem.getAttribute("class").equals("delIcon") && elem.getAttribute("title").contains("Delete")){
			WebUtility.accessWebUtility().clickElement(elem);
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("OK");
			String ToasterMessage1=SuiteUtility.accessSuiteUtility().getToasterMessage();
			TLM.accessTLM().addReport("The toaster message is "+ToasterMessage1, 1);
			break;
		}
		if(elem.getAttribute("class").equals("tpImgHeader") && elem.getAttribute("title").contains(filename)){
			flag+=1;
		}
	}
}

public void deleteTestColorBarImage(String filename){
	/* **************************************************************************************** 			
	 * 								Function for deleteTestColorBarImage
	 * ***************************************************************************************
	This API is used to Delete TestImage or ColorBarImage.
	
	Usage :
          Testplan.accessTestplan().deleteTestColorBarImage("abc");
	 */
	int flag=0;
	Testplan.accessTestplan().imagesPublishtoCheckerServers();
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", wb);
	for(WebElement elem : List1){
		if(flag==1 && elem.getAttribute("class").equals("delIcon") && elem.getAttribute("title").contains("Delete")){
			WebUtility.accessWebUtility().clickElement(elem);
			String ToasterMessage=SuiteUtility.accessSuiteUtility().getToasterMessage();
			TLM.accessTLM().addReport("The toaster message is "+ToasterMessage, 1);
			break;
		}
		if(elem.getAttribute("class").equals("tpImgHeader") && elem.getAttribute("title").contains(filename)){
			flag+=1;
		}
	}
}


public int  isImageExists(String filename, String  ImageOption){
	/* **************************************************************************************** 			
	 * 								Function for isTestColorBarImageExists
	 * ***************************************************************************************
	This API is used to Delete TestImage or ColorBarImage.
	
	Usage :
          Testplan.accessTestplan().isTestColorBarImageExists("abc");
	 */
	int flag=0;
    SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
	Browser.getBrowserInstance().delay(5);
	this.selectoptionfromDropDown("Planner/TestPlanSettings/Images");
	Browser.getBrowserInstance().delay(2);
	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(ImageOption);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", wb);
	for(WebElement elem : List1){
		if(elem.getAttribute("class").equals("tpImgHeader") && elem.getAttribute("title").contains(filename)){
			flag+=1;
			break;
		}
	}
	return flag;
}

public int  isTestColorBarImageExists(String filename){
	/* **************************************************************************************** 			
	 * 								Function for isTestColorBarImageExists
	 * ***************************************************************************************
	This API is used to Delete TestImage or ColorBarImage.
	
	Usage :
          Testplan.accessTestplan().isTestColorBarImageExists("abc");
	 */
	int flag=0;
    SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
	SuiteUtility.accessSuiteUtility().waitForPageLoading();
	this.selectoptionfromDropDown("Planner/TestPlanSettings/Images");
	Browser.getBrowserInstance().delay(2);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", wb);
	for(WebElement elem : List1){
		if(elem.getAttribute("class").equals("tpImgHeader") && elem.getAttribute("title").contains(filename)){
			flag+=1;
			break;
		}
	}
	return flag;
}
public void imagesPublishtoCheckerServers(){
	/* **************************************************************************************** 			
	 * 								Function for imagesPublishtoCheckerServers
	 * ***************************************************************************************
	This API is used to Publish to Checker Servers test images or color bar images
	
	Usage :
          Testplan.accessTestplan().imagesPublishtoCheckerServers();
	 */
	Browser.getBrowserInstance().delay(6);
	this.selectoptionfromDropDown("Planner/TestPlanSettings/Images");
	Browser.getBrowserInstance().delay(2);
	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Color Bar Images");
	WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	//WebUtility.accessWebUtility().selectFormButton(null, "Publish to Checker Servers");
	SuiteUtility.accessSuiteUtility().clickOnDivWithText("Publish to Checker Servers");
	String ToasterMessage=SuiteUtility.accessSuiteUtility().getToasterMessage();
	TLM.accessTLM().addReport("The toaster message is "+ToasterMessage, 1);

}
public void checkingandDeletingPulishedImage(String Imagename){
	/* **************************************************************************************** 			
	 * 								Function for imagesPublishtoCheckerServers
	 * ***************************************************************************************
	This API is used to Publish to Checker Servers test images or color bar images
	
	Usage :
          Testplan.accessTestplan().CheckingPublishedImagesorNot("abc");
	 */
	String oldDir = "C:\\Baton\\testplans";
    File Dir = new File(oldDir);
    int flag=0;
	if(Dir.isDirectory()){
		for(File name : Dir.listFiles()){
			System.out.println(name.getName());
			if(name.getName().contains(Imagename)){
				name.delete();
				flag+=1;
				break;
				
			}
		}
	}
	TLM.accessTLM().addReport(" [ REPORT | CheckingPublishedImagesorNot ] : "+Imagename +" exists in C:\\Baton\\testplans",1,"EQ",flag==1?1:0, 1);
}
public void selectTestplanSection(String section){
    	/***************************************************************************
    	 * <This API is used to select section of a testplan.>
    	 * Parameter :  String section = "Video Quality";
    	 * Calling : Testplan.accessTestplan().selectTestplanSection("Video Quality");
    	 **************************************************************************/
    	this.objBrowser.objTLM.addReport("ALB [Testplan::selectTestplanSection] : used to select section of a testplan.", 1);
    	/**  Select Test Plan Tab. */
    	ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
    	WebElement tab = tabparser.getElementObj();
    	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
    	for(WebElement elem : List1){
    		try{
    			if(testplanMapTable.get(elem.getText().trim()).contains(section)){
    				elem.click();
    				break;
    			}
    		}catch(Exception e){}
    	}
    	Browser.getBrowserInstance().delay(3);
    	/**  Select Test Plan Section.*/
    	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement sec = sectionparser.getElementObj();
    	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("ALL", sec);
    	for(WebElement elem : List2){
    		try{  
    			if(elem.getText().trim().equals(section)){    				
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on " + section + " Section." ,1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
    				break;
    			}
    		}catch(Exception e){}
    	}
    }
    
public void selectFeturesLogAndCheck(HashMap<String, ArrayList<String>> map){
	Browser.getBrowserInstance().delay(2);
	ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
	WebElement fe = featuresparser.getElementObj();
	int length = 0;
//	for(String key : map.keySet()){
	for(WebElement  feature: ElementParser.accessParser().getListOfElements("tr",fe )){
		if(map.keySet().contains(feature.getText().replace("---", "").trim())){
			length += 1;
			/**  Work on feature log. **/
			if(map.get(feature.getText().replace("---", "").trim()).contains("Log")){
				for(WebElement tab : ElementParser.accessParser().getListOfElements("input",feature)){
					if(tab.isSelected()){
						tab.click();
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
								+ feature + " Log option.",1,"EQ",
								WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
						break;
						} else {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
									+ feature + " Log option.",1,"EQ",
									WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
							break;
							}
					}
				}
			if(map.get(feature.getText().replace("---", "").trim()).contains("Check")){
				if(feature.getText().contains("---")){
					if(ElementParser.accessParser().getListOfElements("input",feature).get(0).getAttribute("data-checkboxname") != null){
						if(ElementParser.accessParser().getListOfElements("input",feature).get(0).isSelected()){
							ElementParser.accessParser().getListOfElements("input",feature).get(0).click();
							if(this.objBrowser.isAPIStepMarkPresent(1)) {
					            return;
					        } 
							
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
									+ feature + " Check option.",1,"EQ",
									WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(0)) == 1 ? 1 : 0, 1);
							break;
							} else {
								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
										+ feature + " Check option.",1,"EQ",
										WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(0)) == 1 ? 1 : 0, 1);
								break;
								}
				}
					
				} else{
					if(ElementParser.accessParser().getListOfElements("input",feature).get(1).getAttribute("data-checkboxname") != null){
						if(ElementParser.accessParser().getListOfElements("input",feature).get(1).isSelected()){
							ElementParser.accessParser().getListOfElements("input",feature).get(1).click();
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
									+ feature + " Check option.",1,"EQ",
									WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(1)) == 1 ? 1 : 0, 1);
							break;
							} else {
								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
										+ feature + " Check option.",1,"EQ",
										WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(1)) == 1 ? 1 : 0, 1);
								break;
								}
				}
					
				}
					
				}
			}
		if(length == map.keySet().size()){
			break;
		}
	}
//	}
}
public void selectCheckForEyeBallQC(HashMap<String, ArrayList<String>> map){
	Browser.getBrowserInstance().delay(2);
	ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
	WebElement fe = featuresparser.getElementObj();
	int length = 0;
	for(WebElement  feature: ElementParser.accessParser().getListOfElements("tr",fe )){
		if(map.keySet().contains(feature.getText().trim())){
			length += 1;
			if(map.get(feature.getText().trim()).contains("Check")){
					if(ElementParser.accessParser().getListOfElements("input",feature).get(0).getAttribute("data-checkboxname") != null){
						if(ElementParser.accessParser().getListOfElements("input",feature).get(0).isSelected()){
							//ElementParser.accessParser().getListOfElements("input",feature).get(0).click();
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
									+ feature + " Check option.",1,"EQ",
									WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(0)) == 1 ? 1 : 0, 1);
							break;
							} else {
								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
										+ feature + " Check option.",1,"EQ",
										WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(0)) == 1 ? 1 : 0, 1);
								break;
								}
				}
					
					
				}
			}
		if(length == map.keySet().size()){
			break;
		}
	}
}
    
    public void selectFeturesLogAndCheck_OLD(HashMap<String, ArrayList<String>> map){
    	/***************************************************************************
    	 * <This API is used to select log and checks on required features.>
    	 * Parameter :   ArrayList<String> value = new ArrayList<String>();
    	 *               value.add("Log");
    	 *               value.add("Check");
    	 *               ArrayList<String> value1 = new ArrayList<String>();
         *               value1.add("Check");
    	 *               HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
    	 *               map.put("Frame-Average Light Level", value);
    	 *               map.put("Ringing Artifacts", value1);
    	
    	 * Calling : Testplan.accessTestplan().selectFeturesLogAndCheck(map);
    	 **************************************************************************/
    	this.objBrowser.objTLM.addReport("ALB [Testplan::selectFeturesLogAndCheck] : "
    			+ "select log and checks on required features.", 1);
    	Browser.getBrowserInstance().delay(2);
    	ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
    	WebElement fe = featuresparser.getElementObj();
    	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
    		Table objTable = new Table(tab1);
    		for(String feature : map.keySet()){
    			int flag = 0;
    			int Row = objTable.getRowCount();
        		for(int i =0; i<Row; i++){
    				for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
    					try{
        					if(elem.getText().trim().equals(feature)){
        						flag = 1;
        						if(map.get(feature).contains("Log")){
        							for(WebElement log : objTable.getElementObjListOfCell(i,1) ){
        								try{
        									if(log.getAttribute("type").contains("checkbox")){
        										if(log.isSelected()){
        											log.click();
        											TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Log "
    														+ elem.getText().trim() + " checkbox ",1,"EQ",
    														WebUtility.accessWebUtility().clickElement(log) == 1 ? 1 : 0, 1);
        											if(!log.isSelected()){
        												log.click();
    													}
        											}else{
        												TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Log "
        														+ elem.getText().trim() + " checkbox ",1,"EQ",
        														WebUtility.accessWebUtility().clickElement(log) == 1 ? 1 : 0, 1);
        												if(!log.isSelected()){
        													log.click();
        													}
        												}
        										}
        									}catch(Exception e){}
        								}
        							}
        						if(map.get(feature).contains("Check")){
        							for(WebElement chcek : objTable.getElementObjListOfCell(i,2) ){
        								try{
        									if(chcek.getAttribute("type").contains("checkbox")){
        										if(chcek.isSelected()){
        											chcek.click();
        											TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Check "
    														+ elem.getText().trim() + " checkbox ",1,"EQ",
    														WebUtility.accessWebUtility().clickElement(chcek) == 1 ? 1 : 0, 1);
        											if(!chcek.isSelected()){
        												chcek.click();
    													}
        											}else {
        												TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
        														+ elem.getText().trim() + " checkbox ",1,"EQ",
        														WebUtility.accessWebUtility().clickElement(chcek) == 1 ? 1 : 0, 1);
        												if(!chcek.isSelected()){
        													chcek.click();
        													}
        												}
        										}
        									}catch(Exception e){}
        								}
        							}
        						}
        					}catch(Exception e){}
    					}
    				if(flag == 1)
						break;
    				}
        		}
    		}
    	}
    public void editRestrictionPane(String Feature, HashMap<String, HashMap<String,HashMap<String,String>>> data){
    	this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : select log and checks on required features.", 1);
    	 //Check for check box.
    	int flag = 0;
    	for (String a  : data.keySet()){
			for(String  b : data.get(a).keySet()){
				for(String c : data.get(a).get(b).keySet()){
					if(c.equalsIgnoreCase("checkbox")){
						this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Check box is present in arguments..", 1);
						flag = 1;
						break;
					}
				}
			}
		}
    	if(flag == 1 ){
    		System.out.println("Clicking on feature name.");
    		this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Clicking on feature name.", 1);
        	Browser.getBrowserInstance().delay(2);
        	ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
        	WebElement fe = featuresparser.getElementObj();
        	int bit = 0;
        	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
        		Table objTable = new Table(tab1);
        		int Row = objTable.getRowCount();
        		for(int i =0; i<Row; i++){
        			for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
        				try{
        					if(elem.getText().trim().equals(Feature)){
        						elem.click();
        						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
										+ elem.getText().trim() + " Feature ",1,"EQ",
										WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
        						bit = 1;
        						break;
        						}
        					}catch(Exception e){}
        				}
        			}
        		if(bit == 1)
        			break;
        		}
        	} else {
        		System.out.println("Click on feature check box.");
        		this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Click on feature check box.", 1);
        		Browser.getBrowserInstance().delay(2);
            	ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
            	WebElement fe = featuresparser.getElementObj();
            	int bit = 0;
            	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
            		Table objTable = new Table(tab1);
            		int Row = objTable.getRowCount();
            		for(int i =0; i<Row; i++){
            			for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
            				try{
            					if(elem.getText().trim().equals(Feature)){
            						bit = 1 ;
            						if(data.keySet().contains("Check")){
            							for(WebElement chcek : objTable.getElementObjListOfCell(i,2) ){
            								try{
            									if(chcek.getAttribute("type").contains("checkbox")){ 
            										if(chcek.isSelected()){
            											chcek.click();
            											TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Check "
        														+ elem.getText().trim() + " checkbox ",1,"EQ",
        														WebUtility.accessWebUtility().clickElement(chcek) == 1 ? 1 : 0, 1);
            											}else {
            												TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Check "
            														+ elem.getText().trim() + " checkbox ",1,"EQ",
            														WebUtility.accessWebUtility().clickElement(chcek) == 1 ? 1 : 0, 1);
            												}
            										}
            									}catch(Exception e){}
            								}
            							}
            						}
            					}catch(Exception e){}
            				}
            			if(bit == 1)
            				break;
            			}
            		}
        	}
    	
    	// Click on Check or log tab
    	for(String key : data.keySet()){
    		System.out.println("Click on Check or log tab.");
    		this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Clicking on Check or log tab.", 1);
    		int tabpresent = 0 ;
        	Browser.getBrowserInstance().delay(2);
        	ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
        	WebElement tablist = tabparser.getElementObj();
        	for(WebElement tab : ElementParser.accessParser().getListOfElements("span",tablist )){
        		try{
        			System.out.println(tab.getText());
        			if(tab.getText().trim().equals(key) && tab.getAttribute("class") != null 
        					&& tab.getAttribute("class").equals("tabLabel")){
        				tab.click();
        				tabpresent = 1 ;
        				break;
        				}
        			}catch(Exception e){System.out.println("Exception :: 2");}
        		}
        	if(tabpresent == 1){

        		if(key.equalsIgnoreCase("Check")){
        			System.out.println("Work on check restriction pane.");
        			this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Work on check restriction pane.", 1);
        			
        			for(String label : data.get(key).keySet()){
        				
        				if(label.equals("Severity")){
        					// Work on severity at last of this for loop.
        				} else {
        					if(data.get(key).get(label).keySet().contains("checkbox")){
    							System.out.println("Work on Check box of label : " + label);
    							this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Work on Check box of label : " + label, 1);
    							int a = 0;
    							Browser.getBrowserInstance().delay(1);
    							ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
    							WebElement fe = featuresparser.getElementObj();
    							a = WebUtility.accessWebUtility().editFormElementForLabelForTestplan(fe, label, "CheckBox", "ON", "Backward", 1);
    							if(a==0)
    								WebUtility.accessWebUtility().editFormElementForLabelForTestplan(fe, label, "CheckBox", "ON", "Forward", 1);
    							}
        					
        					for(String innerkey : data.get(key).get(label).keySet()){
        						if(innerkey.equals("checkbox")){
        							System.out.println("Already work on top." + label);
        						} else if(innerkey.equals("unit")) {
        							System.out.println("Work on Unit of label : " + label);
        							this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Work on Unit of label : " + label, 1);
        							Browser.getBrowserInstance().delay(1);
        							ElementParser restrictparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
        							WebElement ris = restrictparser.getElementObj();
        							WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ris, label, "DropDown", data.get(key).get(label).get("unit"), "Forward", 2);
        						} else {
        							System.out.println("Work on Values of label : " + label);
        							this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Work on Values of label : " + label, 1);
        							Browser.getBrowserInstance().delay(1);
        							ElementParser restrictparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
        							WebElement ris = restrictparser.getElementObj();
        							WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ris, label, "DropDown", innerkey, "Forward", 1);
        							Browser.getBrowserInstance().delay(2);
        							ElementParser restoreparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
        							WebElement restore = restoreparser.getElementObj();
        							String ObjType = WebUtility.accessWebUtility().getValueHTMLType(restore,label );
        							if(ObjType.equals("DropDown")){
        								WebUtility.accessWebUtility().editFormElementForLabelForTestplan(restore, label, "DropDown", innerkey, "Forward", 2);
        								} else {
        									WebUtility.accessWebUtility().editFormElementForLabelForTestplan(restore, label, ObjType, data.get(key).get(label).get(innerkey), "Forward", 1);
        									}
        							}
        						}
        					}
        				}
        			Browser.getBrowserInstance().delay(2);
                	ElementParser restrictparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
                	WebElement ris = restrictparser.getElementObj();
                	// Work on severity.
                	if(data.get(key).keySet().contains("Severity")){
                		System.out.println("Work on Severity.");
                		this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Work on Severity.", 1);
            			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ris, "Report as", "DropDown", data.get(key).get("Severity").get("Report as"), "Forward", 1);
            			}
                	} else if(key.equalsIgnoreCase("Log")){
                		System.out.println("Work on Log restriction pane.");
                		this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Work on Log restriction pane.", 1);
                		Browser.getBrowserInstance().delay(2);
                		ElementParser restrictparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_LOGPAN");
                		WebElement ris = restrictparser.getElementObj();
                		for(String label : data.get(key).keySet()){
                			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ris, label, "CheckBox", "ON", "Forward", 1);
                			}
                		} else {
                			System.out.println("This tab is not present.");
                			}
        		}
        	}
    	Browser.getBrowserInstance().delay(3);
    	this.objBrowser.objTLM.addReport("ALB [Testplan :: editRestrictionPane] : Clicking on header dropdown.", 1);
    	for (WebElement element:ElementParser.accessParser().getListOfElements(
    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    			element.click();
    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
    		}
    	}
        	
    }
    	
    	
    	
    public String compareTestPlansXML(String Path1, String Path2){
    	/********************************************************************
    	 * 
    	 * 
    	 *********************************************************************/
    	String first_filename1 = Path1;
    	String second_filename1 = Path2;
    	String Path = null;

  	    try {
  	    	Reader file1 = new FileReader(first_filename1);
  	    	Reader file2 = new FileReader(second_filename1);
  	    	BufferedReader bufReader1 = new BufferedReader(file1);
  	    	BufferedReader bufReader2 = new BufferedReader(file2);
  	    	int sec = 0;
  	    	int inst = 0;
  	    	String Section = null;
  		    String Item = null;
  		    String instruction = null;
  		    Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\Temp_Testplan.txt" ;
  		    File newFile = new File(Path);
  			if(newFile.isFile()){
  				newFile.delete();
  			}
  		    FileWriter fw = null;
  		    BufferedWriter bw = null;
  		    PrintWriter out = null;
  		    try {
  		    	fw = new FileWriter(Path, true);
  		    	bw = new BufferedWriter(fw);
  		    	out = new PrintWriter(bw);
  		    	} catch (IOException e) {
  		    		//exception handling left as an exercise for the reader
  		    		}
  		    while(bufReader1.readLine() != null && bufReader2.readLine() != null){
  		    	String line1 = bufReader1.readLine();
  		    	String line2 = bufReader2.readLine();
  			    if( line1 != null && line2 != null ){
  			    	String [] l2 = line2.split("><");
  			    	String [] l1 = line1.split("><");
  			    	int i = 0;
  			    	if(l1.length == l2.length){
  			    		while(i < l1.length){
  			    			if(l1[i].contains("section") && l1[i].contains("label") && ! l1[i].contains("instruction")
  			    					&& l2[i].contains("section") && l2[i].contains("label") &&  ! l2[i].contains("instruction")){
  			    				sec= 1;
  							    inst = 0;
  							    Section = null;
  							    Pattern pattern = Pattern.compile("(.*)label=\"(.*)\"(.*)");		            	
  					    	    Matcher matcher = pattern.matcher(l1[i]);
  					    	    if(matcher.matches()){		    		    	    			    	    	
  					    	    	Section = matcher.group(2).toString().split("\" ")[0];
  					    	    	}
  					    	    }
  			    			if(l1[i].contains("section") && l1[i].contains("label") && l2[i].contains("label") 
  			    					&& l2[i].contains("instruction")){
  			    				inst = 1;
  			    				sec = 0;
  							    instruction = null;
  							    Pattern pattern = Pattern.compile("(.*)label=\"(.*)\"(.*)");		            	
  					    	    Matcher matcher = pattern.matcher(l1[i]);
  					    	    if(matcher.matches()){
  					    	    	instruction = matcher.group(2).toString().split("\" ")[0];
  					    	    	}
  					    	    }
  			    			if(inst == 1 && l1[i].contains("component")){
  			    				if(!( l1[i].equals(l2[i]))){
  			    					String Component =null;
  			    					Pattern pattern = Pattern.compile("(.*)label=\"(.*)\"(.*)");
  								    Matcher matcher = pattern.matcher(l1[i]);
  								    if(matcher.matches()){
  								    	Component = matcher.group(2).toString().split("\" ")[0];
  								    	}
  								    String[] Val1 = l1[i].split("\" ");
  								    String[] Val2 = l2[i].split("\" ");
  								    int j=0;
  								    while(j < Val1.length){
  								    	try{
  								    		if(! Val1[j].equals(Val2[j])){
  	  								    		// Write in file.
  	  								    		if(Val1[j].contains("component ")){ Val1[j] = Val1[j].replace("component ", ""); }
  	  										    if(Val2[j].contains("component ")){ Val2[j] = Val2[j].replace("component ", ""); }
  	  										    if(Val2[j].contains("\"")){ Val2[j] = Val2[j].replace("\"", "");}
  	  										    if(Val1[j].contains("\"")){ Val1[j] = Val1[j].replace("\"", "");}
  	  										    try {
  	  										    	fw = new FileWriter(Path, true);
  	  										    	bw = new BufferedWriter(fw);
  	  										        out = new PrintWriter(bw);
  	  										        out.println("Original : " + instruction + " : " + Component +  " : " + Val1[j]);
  	  										        out.println("Changed :  " + instruction + " : " + Component +  " : " + Val2[j]);
  	  										        out.close();
  	  										        } catch (IOException e) {
  	  										        	//exception handling left as an exercise for the reader
  	  										        	}
  	  										    }
  								    		}catch(Exception error){}
  								    	j++;
  								    	}
  								    }
  			    				}
  			    			if(sec == 1 && l1[i].contains("item")){
  			    				Item = null;
  							    Pattern pattern = Pattern.compile("(.*)label=\"(.*)\"(.*)");		            	
  					    	    Matcher matcher = pattern.matcher(l1[i]);
  					    	    if(matcher.matches()){		    		    	    			    	    	
  					    	    	Item = matcher.group(2).toString().split("\" ")[0];
  					    	    	}
  					    	    }
  			    			if(sec == 1 && l1[i].contains("component")){
  			    				if(!( l1[i].equals(l2[i]))){
  			    					String Component = null;
  								    String[] Val1 = l1[i].split("\" ");
  								    String[] Val2 = l2[i].split("\" ");
  								    Pattern pattern = Pattern.compile("(.*)label=\"(.*)\"(.*)");		            	
  						    	    Matcher matcher = pattern.matcher(l1[i]);
  						    	    if(matcher.matches()){		    		    	    			    	    	
  						    	    	Component = matcher.group(2).toString().split("\" ")[0];
  						    	    	}
  						    	    int j=0;
  						    	    while(j < Val1.length){
  									  if(! Val1[j].equals(Val2[j])){
  										  // Write in file.
  										  if(Val1[j].contains("component ")){ Val1[j] = Val1[j].replace("component ", "");}
  										  if(Val2[j].contains("component ")){ Val2[j] = Val2[j].replace("component ", "");}
  										  if(Val2[j].contains("\"")){ Val2[j] = Val2[j].replace("\"", "");}
  										  if(Val1[j].contains("\"")){ Val1[j] = Val1[j].replace("\"", "");}
  										  try {
  										      fw = new FileWriter(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "/batonDump/Temp_Testplan.txt", true);
  										      bw = new BufferedWriter(fw);
  										      out = new PrintWriter(bw);
  										      out.println("Original : " + Section + " : "+ Item + " : " + Component +  " : " + Val1[j]);
  										      out.println("Changed :  " + Section + " : "+ Item + " : " + Component +  " : " + Val2[j]);
  										      out.close();
  										      } catch (IOException e) {
  										    	  //exception handling left as an exercise for the reader
  										    	  }
  										  }
  									  j++;
  									  }
  						    	    }
  			    				}
  			    			i++;
  			    			}
  			    		}
  			    	}
  			    }
  		    } catch (Exception e) {
  		    	// TODO Auto-generated catch block
  		    	e.printStackTrace();
  		    	}
  	    return Path;
  	    }
    public void addSection (String Node, String Option ,String SectionType , String SectionName , String Action){
    	/**********************************************************
    	 * 							DESCRIPTION
    	 * This api is used for create a new section.
    	 * Node :
    	 * Option :
    	 * SectionType:
    	 * SectionName:
    	 * Action:
    	 * Usage : 
    	 * 		
    	 ***********************************************************/
    	/**  Select Test Plan Tab. */
    	ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
    	WebElement tab = tabparser.getElementObj();
    	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
    	for(WebElement elem : List1){
    		try{
    			if(elem.getText().trim().contains(Node)){
    				elem.click();
    				break;
    			}
    		}catch(Exception e){}
    	}
    	Browser.getBrowserInstance().delay(3);
    	int check =0;
    	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement wb = sectionparser.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)){
    		if(check == 1){
    			try{
    				if(elem.getAttribute("title").equals("Add section")){
    					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Add section",1,"EQ",
    							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    					break;
    					}
    				}catch(Exception e){
    					}
    			} else if(elem.getText().equals(Option)){
    				check = 1 ;
    				}
    		}
    	ElementParser popupparser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
    	WebElement popwb = popupparser.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("option", popwb)){
    		if(elem.getText().equals(SectionType)){
    			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Section Type",1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    			break;
    			}
    		}
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popwb)){
    		try{
    			if(elem.getAttribute("type").equals("text") && elem.getAttribute("id").equals("sectionname")){
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Entered Section Name.",1,"EQ",
    						WebUtility.accessWebUtility().setElementText(elem, SectionName) == 1 ? 1 : 0, 1);
    				break;
    			}
    		} catch(Exception e){  		}
    		}
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popwb)){
    		try{
    			if(elem.getAttribute("type").equals("button")){
    				if(elem.getAttribute("value").equals(Action)){
    					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on " + Action + " Button",1,"EQ",
    							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    					break;
    				}
    				
    			}
    		} catch(Exception e){ }
    		}
    }
    
    public void createNewCriteria (String section , HashMap <String,String> data){
    	/**************************************************************************************
    	 * <This API is used to create new criteria. >
    	 * 
    	 * Parameter : HashMap <String, String> data = new HashMap <String, String>();
    	 *     		   data.put("Name", "New 2");
    	 *     		   data.put("Match", "any");
    	 *     		   data.put("Container", "DV");
    	 *     		   data.put("Track Id", "2");
    	 *     		   data.put("Audio Type", "Music and Effects");
    	 *     		   data.put("Audio Channels", "is,5");
    	 * Usage: Testplan.accessTestplan().createNewCriteria("AAC Audio" , data);
    	 ****************************************************************************************/
     	ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
    	WebElement tab = tabparser.getElementObj();
    	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
    	for(WebElement elem : List1){
    		try{
    			if(testplanMapTable.get(elem.getText().trim()).contains(section)){
    				System.out.println(elem.getText());
    				elem.click();
    				break;
    			}
    		}catch(Exception e){}
    	}
    	Browser.getBrowserInstance().delay(3);
    	/**  Select Test Plan Section.*/
    	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement sec = sectionparser.getElementObj();
    	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("ALL", sec);
    	for(WebElement elem : List2){
    		try{
    			System.out.println(elem.getText());
    			if(elem.getText().trim().equals(section)){
    				System.out.println(elem.getText());
    				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
    				break;
    			}
    		}catch(Exception e){}
    	}
    	
    	ElementParser criteriaparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement cri = criteriaparser.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("div", cri)){
    		try{
    			if(elem.getAttribute("alt").equals("setting") && elem.getAttribute("name").equals(section)){
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on " + section + " ...",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
//                    elem.click();
    				break;
    			}
    		}catch(Exception e){}
    	}
    	
    	ElementParser criteriaparser2 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
    	WebElement criwb = criteriaparser2.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", criwb)){
    		try{
    			if(elem.getAttribute("type").equals("button") && elem.getAttribute("value").equals("Create New Criteria")){
//    				elem.click();
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Create New Criteria..",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    				break;
    			}
    		}catch(Exception e){}
    	}
    	if(Browser.getBrowserInstance().isAPIStepMarkPresent(1)){
    		return;
    	}
    	ElementParser criteriaSetting = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//    	WebElement setwb = criteriaSetting.getElementObj();
    	WebElement setwb = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
    		if(data.keySet().contains("Name")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Name *", "Edit", data.get("Name"), "Forward");
    		}
    		if(data.keySet().contains("Match")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Match", "Combo", data.get("Match"), "Forward");
    		}
    		if(data.keySet().contains("Container")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Container", "MultipleCombo", data.get("Container"), "Forward",1);
    		}
    		if(data.keySet().contains("Format")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Format", "MultipleCombo", data.get("Format"), "Forward",1);
    		}
    		if(data.keySet().contains("Track Id")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Track Id", "Edit", data.get("Track Id"), "Forward");
    		}
    		if(data.keySet().contains("Resolution")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Resolution", "Edit", data.get("Resolution"), "Forward");
    		}
    		if(data.keySet().contains("Luma Bit Depth")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Luma Bit Depth", "DropDown", data.get("Luma Bit Depth").split(",")[0], "Forward",1);
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Luma Bit Depth", "Edit", data.get("Luma Bit Depth").split(",")[1], "Forward");
    		}
    		if(data.keySet().contains("Picture Scanning Type")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Picture Scanning Type", "DropDown", data.get("Picture Scanning Type"), "Forward",1);
    		}
    		if(data.keySet().contains("Frame Rate")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Frame Rate", "Edit", data.get("Frame Rate"), "Forward");
    		}
    		if(data.keySet().contains("Audio Type")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Audio Type", "MultipleCombo", data.get("Audio Type"), "Forward",1);
    		}
    		if(data.keySet().contains("Audio Channels")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Audio Channels", "DropDown", data.get("Audio Channels").split(",")[0], "Forward",1);
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Audio Channels", "Edit", data.get("Audio Channels").split(",")[1], "Forward");
    		}
    		if(data.keySet().contains("Caption Type")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Caption Type", "MultipleCombo", data.get("Caption Type"), "Forward",1);
    		}
    		if(data.keySet().contains("Essence Type")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Essence Type", "MultipleCombo", data.get("Essence Type"), "Forward",1);
    		}
    		
    		ElementParser Buttonparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
        	WebElement Bwb = Buttonparser.getElementObj();
// 	not clicking on add 7.4 
//        	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", Bwb)){
//        		try{
//        			if(elem.getAttribute("class").equals("dijitReset dijitInline dijitButtonText") && elem.getAttribute("class") != null){
//        				if(elem.getText().equals("Add")){
//        					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Add..",1,"EQ",
//        							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//        					try{
//        						elem.click();
//        					}catch(Exception e){}
//        					break;
//        				}
//        				
//        			}
//        			
//        		}catch(Exception e){
//        			System.out.println(e.getMessage());
//        		}
//        		
//        	}
        	
        	
        	
//        	CLICKING ISUE ON ADD CAUSE OF POPUP ADDITION
//        	JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
//			exc.executeScript("arguments[0].scrollIntoView();", TestplanOR.getElement("ADD"));
//			WebElement ele=ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj();
//			for(WebElement eleminner : ElementParser.accessParser().getListOfElements("span",ele)){
//				if(eleminner.getAttribute("class").equals("dijitReset dijitInline dijitButtonText") && eleminner.getAttribute("class") != null && 
//						eleminner.getText().equals("Add")){
//					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Add",1,"EQ",
//							WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
//					break;
//				}
//			}
        	
        	SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Add");
        	
    }
    
    public void editCriteria (String section , String criteria ,HashMap <String,String> data){
    	/**************************************************************************************
    	 * <This API is used to create new criteria. >
    	 * 
    	 * Parameter : HashMap <String, String> data = new HashMap <String, String>();
    	 *     		   data.put("Name", "New 2");
    	 *     		   data.put("Match", "any");
    	 *     		   data.put("Container", "DV");
    	 *     		   data.put("Track Id", "2");
    	 *     		   data.put("Audio Type", "Music and Effects");
    	 *     		   data.put("Audio Channels", "is,5");
    	 * Usage: Testplan.accessTestplan().createNewCriteria("AAC Audio" , data);
    	 ****************************************************************************************/
     	ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
    	WebElement tab = tabparser.getElementObj();
    	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
    	for(WebElement elem : List1){
    		try{
    			if(testplanMapTable.get(elem.getText().trim()).contains(section)){
    				System.out.println(elem.getText());
    				elem.click();
    				break;
    			}
    		}catch(Exception e){}
    	}
    	Browser.getBrowserInstance().delay(3);
    	/**  Select Test Plan Section.*/
    	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement sec = sectionparser.getElementObj();
    	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("ALL", sec);
    	for(WebElement elem : List2){
    		try{
    			System.out.println(elem.getText());
    			if(elem.getText().trim().equals(section)){
    				System.out.println(elem.getText());
    				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
    				break;
    			}
    		}catch(Exception e){}
    	}
    	
//    	ElementParser criteriaparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
//    	WebElement cri = criteriaparser.getElementObj();
//    	for(WebElement elem : ElementParser.accessParser().getListOfElements("div", cri)){
//    		try{
//    			if(elem.getAttribute("alt").equals("setting") && elem.getAttribute("name").equals(section)){
//    				elem.click();
//    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on " + section + " ...",1,"EQ",
//							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//    				break;
//    			}
//    		}catch(Exception e){}
//    	}
    	TestplanNew.accessTestplanNew().editDescriptionAndMap(section);
    	
    	ElementParser criteriaparser2 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_MAPLIST");
    	WebElement criwb = criteriaparser2.getElementObj();
    	int flag =0;
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", criwb)){
    		try{
    			if(flag == 1){
    				if(elem.getTagName().equals("div")){
    					if(elem.getAttribute("alt").equals("edit") && elem.getAttribute("alt") != null) {
    						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Edit button.",1,"EQ",
    								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    	    				break;
    					}
    				}
    			}else if(elem.getText().equals(criteria)){
    				flag =1;
    			}
    			
    		}catch(Exception e){}
    	}
    	
    	if(Browser.getBrowserInstance().isAPIStepMarkPresent(1)){
    		return;
    	}
    	ElementParser criteriaSetting = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//    	WebElement setwb = criteriaSetting.getElementObj();
    	WebElement setwb = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
    		if(data.keySet().contains("Name")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Name *", "Edit", data.get("Name"), "Forward");
    		}
    		if(data.keySet().contains("Match")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Match", "Combo", data.get("Match"), "Forward");
    		}
    		if(data.keySet().contains("Container")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Container", "MultipleCombo", data.get("Container"), "Forward",1);
    		}
    		if(data.keySet().contains("Format")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Format", "MultipleCombo", data.get("Format"), "Forward",1);
    		}
    		if(data.keySet().contains("Track Id")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Track Id", "Edit", data.get("Track Id"), "Forward");
    		}
    		if(data.keySet().contains("Resolution")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Resolution", "Edit", data.get("Resolution"), "Forward");
    		}
    		if(data.keySet().contains("Luma Bits per Pixel")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Luma Bits per Pixel", "DropDown", data.get("Luma Bits per Pixel").split(",")[0], "Forward",1);
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Luma Bits per Pixel", "Edit", data.get("Luma Bits per Pixel").split(",")[1], "Forward");
    		}
    		if(data.keySet().contains("Picture Scanning Type")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Picture Scanning Type", "DropDown", data.get("Picture Scanning Type"), "Forward",1);
    		}
    		if(data.keySet().contains("Frame rate")){
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Frame rate", "Edit", data.get("Frame rate"), "Forward");
    		}
    		if(data.keySet().contains("Audio Type")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Audio Type", "MultipleCombo", data.get("Audio Type"), "Forward",1);
    		}
    		if(data.keySet().contains("Audio Channels")){
    			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(setwb, "Audio Channels", "DropDown", data.get("Audio Channels").split(",")[0], "Forward",1);
    			WebUtility.accessWebUtility().editFormElementForLabel(setwb, "Audio Channels", "Edit", data.get("Audio Channels").split(",")[1], "Forward");
    		}
    		
//    		ElementParser Buttonparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
//        	WebElement Bwb = Buttonparser.getElementObj();
//        	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", Bwb)){
//        		try{
//        			if(elem.getAttribute("class").equals("dijitReset dijitInline dijitButtonText") && elem.getAttribute("class") != null){
//        				if(elem.getText().equals("Add")){
//        					elem.click();
//        					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Add..",1,"EQ",
//        							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//        					break;
//        				}
//        				
//        			}
//        			
//        		}catch(Exception e){
//        			System.out.println(e.getMessage());
//        		}
//        	}
    		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Modify");
    	
    }
    
    
    /*********************************
	Create testplan
	 *********************************/
	public void createTestPlan(HashMap<String,String> Data){
		/*****************************************************************
		 * This API create a testplan.
		 * Parameter : 
		 * HashMap<String,String> TestData = new HashMap <String, String>();
		 * TestData.put("Source", "Profile");
		 * TestData.put("Profile", "C2614501.gxf,trailer.gxf");
		 * TestData.put("Template", "AVC-I 100 in MXF - 1080p25");
		 * TestData.put("TestplanLevel", "3 (Full Decoding)");
		 * TestData.put("WorkFlowStage", "Analog Tape Ingest");
		 * TestData.put("VideoQuality", "Medium Quality");
		 * TestData.put("AudioQuality", "High Quality");
		 * TestData.put("Format", "GXF,MPEG-2 Program");
		 * TestData.put("Name", "Akash Testplan");
		 * TestData.put("Summary", "Testing for API");
		 * TestData.put("Description", "Do best.");
		 * TestData.put("Confirmation", "Stay On This Page");   // Yes, take me to Test Plan Editor
		 * Usage : Testplan.accessTestplan().createTestPlan(TestData);
		 *****************************************************************/
		System.out.println("Data : " + Data);
		/******** Go to testplan page. ***********/
		this.gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		/******** Click on create button. ***********/
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb=elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
			if(Elem.getText().equals("Create")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + Elem.getText().trim() + " .. ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(Elem), 1);
				break;
				}	
		}
		Browser.getBrowserInstance().delay(3);
		/******** Select Source of testplan. ***********/
		if(Data.get("Source").equals("Profile")){
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();	
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div",webelementpop)){
					if(null!=elem.getAttribute("data-dojo-attach-point") && 
							elem.getAttribute("data-dojo-attach-point").equals("profileButton")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
					}
				}
		} else if(Data.get("Source").equals("Template")){
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();	
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div",webelementpop)){
					if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("builtInButton")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
					}
				}
		}else{
			System.out.println("Wrong Argument is passed : " + Data.get("Source"));
			return;
		}
		Browser.getBrowserInstance().delay(2);
		/******** Select required Template. ***********/
		if(Data.containsKey("Template")){
			int flag = 0 ;
			int result = 0;
			do{
				//search
				ElementParser Templateparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TEMPLATE_LISTING");
				WebElement Templatewb = Templateparser.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("td", Templatewb)) {
					if(elem.getText().contains(Data.get("Template"))){
						// Select template
						WebUtility.accessWebUtility().editFormElementForLabel(Templatewb,Data.get("Template"),"RadioButton","ON","Forward");
						WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();	
						for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",webelementpop)){
							if(null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Next")){
								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Next Button"
										,1,"EQ",WebUtility.accessWebUtility().clickElement(innerelem), 1);
								result = 1;
								break;
							}
						}
						flag = 1;
						break;
					}
				}
				if(flag == 0){
					// find template in other grid. 
					for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
							ElementParser.accessParser().processElementAsForm("TESTPLAN_TEMPLATE_LISTING").getElementObj())) {
						try{
							if(elem.getAttribute("aria-label").equals("Go to next page")){
								if(elem.getAttribute("tabindex").equals("0")){
									WebUtility.accessWebUtility().clickElement(elem);
									break;
									}else{
										result = 1;
										break;
									}
								}
							}catch(Exception e){
								}
						}
					}
			} while(result == 0);
		}
		/******** Select required Profiles. ***********/
		ElementParser Templateparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_PROFILE_LISTING");
		WebElement wb7 = Templateparser1.getElementObj();
		
		for( WebElement elem : ElementParser.accessParser().getListOfElements("option", wb7)){
			if(elem.getText().equals("50")){
				elem.click();
				break;
				}
			}
		
		if(Data.containsKey("Profile")){
			ElementParser Templateparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_PROFILE_LISTING");
			WebElement Templatewb = Templateparser.getElementObj();
			
			for( String profile : Data.get("Profile").split(",")){
				WebUtility.accessWebUtility().editFormElementForLabel(Templatewb,profile,"CheckBox","ON","Forward");
				}
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();	
			for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",webelementpop)){
				if(null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Next")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Next Button"
							,1,"EQ",WebUtility.accessWebUtility().clickElement(innerelem), 1);
					break;
				}
			}
		}
		/******** Work on Work flow stage and level. ***********/
		WebElement Batonpop= SuiteUtility.accessSuiteUtility().getBatonPopup();	
		if(Data.containsKey("TestplanLevel")){
			WebUtility.accessWebUtility().editFormElementForLabel(Batonpop, "Test Plan Level:","Combo",Data.get("TestplanLevel"),"Forward");
		}
		if(Data.containsKey("WorkFlowStage")){
			WebUtility.accessWebUtility().editFormElementForLabel(Batonpop, "Select Workflow Stage","Combo",Data.get("WorkFlowStage"),"Forward");
		}
		if(Data.containsKey("VideoQuality")){
			WebUtility.accessWebUtility().editFormElementForLabel(Batonpop, "Select Video Quality Level","Combo",Data.get("VideoQuality"),"Forward");
		}
		if(Data.containsKey("AudioQuality")){
			WebUtility.accessWebUtility().editFormElementForLabel(Batonpop, "Select Audio Quality Level","Combo",Data.get("AudioQuality"),"Forward");
		}
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",webelementpop)){
			if(null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Next")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Next Button"
						,1,"EQ",WebUtility.accessWebUtility().clickElement(innerelem), 1);
				break;
				}
			}
		/******** Select Formats. ***********/
		// TODO Make changes after issue get resolve.
		
		if(Data.containsKey("Format")){
			// Expend All.
			WebElement Formatpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for(WebElement innerelem : ElementParser.accessParser().getListOfElements("img",Formatpop)){
				if(null != innerelem.getAttribute("title") && innerelem.getAttribute("title").contains("Expand All")){
					WebUtility.accessWebUtility().clickElement(innerelem);
					break;
					}
				}
			if(Data.get("Format").contains("Containers")){
				for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",Formatpop)){
					if(null != innerelem.getAttribute("formattype") && innerelem.getAttribute("formattype").contains("Containers")){
						WebUtility.accessWebUtility().clickElement(innerelem);
						break;
						}
					}
			}
//			if(Data.get("Format").contains("Containers")){
//				for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",Formatpop)){
//						if(null != innerelem.getAttribute("formattype") && innerelem.getAttribute("formattype").contains("Containers")){
//							WebUtility.accessWebUtility().clickElement(innerelem);
//							break;
//							}
//						}
//				}
//			if(Data.get("Format").contains("Containers")){
//				for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",Formatpop)){
//					if(null != innerelem.getAttribute("formattype") && innerelem.getAttribute("formattype").contains("Containers")){
//						WebUtility.accessWebUtility().clickElement(innerelem);
//						break;
//						}
//					}
//				}
//			if(Data.get("Format").contains("Containers")){
//				for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",Formatpop)){
//					if(null != innerelem.getAttribute("formattype") && innerelem.getAttribute("formattype").contains("Containers")){
//						WebUtility.accessWebUtility().clickElement(innerelem);
//						break;
//						}
//					}
//				}
//			if(Data.get("Format").contains("Containers")){
//				for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",Formatpop)){
//					if(null != innerelem.getAttribute("formattype") && innerelem.getAttribute("formattype").contains("Containers")){
//						WebUtility.accessWebUtility().clickElement(innerelem);
//						break;
//						}
//					}
//				}
			for(String fromat : Data.get("Format").split(",")){
				WebElement Newpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				WebUtility.accessWebUtility().editFormElementForLabel(Newpop,fromat,"CheckBox","ON","Backward");
				}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",webelementpop)){
			if(null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Next")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Next Button"
						,1,"EQ",WebUtility.accessWebUtility().clickElement(innerelem), 1);
				break;
				}
			}
		/******** Enter Name Summary and description.***********/
		WebElement Describepop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(Data.containsKey("Name")){
			for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",Describepop)){
				if(innerelem.getAttribute("data-dojo-attach-point") != null 
						&& innerelem.getAttribute("data-dojo-attach-point").contains("tpName")){
					WebUtility.accessWebUtility().setElementText(innerelem, Data.get("Name"));
					}
				}
			}
		if(Data.containsKey("Summary")){
			for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",Describepop)){
				if(innerelem.getAttribute("data-dojo-attach-point") != null 
						&& innerelem.getAttribute("data-dojo-attach-point").contains("tpSummary")){
					WebUtility.accessWebUtility().setElementText(innerelem, Data.get("Summary"));
					}
				}
			}
		/******** Click on Finish Button. ***********/
		WebElement finishpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement innerelem : ElementParser.accessParser().getListOfElements("input",finishpop)){
			if(null != innerelem.getAttribute("value") && innerelem.getAttribute("value").contains("Finish")){
				WebUtility.accessWebUtility().clickElement(innerelem);
				break;
				}
			}
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
		{
			return;
		}
		Browser.getBrowserInstance().delay(15);
		/******** Confirmation ***********/
		WebElement confirmationpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", confirmationpop)){
			if(elem.getAttribute("value")!=null && elem.getAttribute("value").contains(Data.get("Confirmation"))){
				elem.click();
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully",1, "EQ",1, 1);
				break;
				}
			}
		}
	
	
	public HashMap<String, HashMap<String , String>> getFeturesLogAndCheck( ArrayList<String> FeatureList){
    	/***************************************************************************
    	 * <This API is used to get log and checks details for required features.>
    	 * Parameter :   
    	 * 
    	 * Calling : Testplan.accessTestplan().getFeturesLogAndCheck(map);
    	 **************************************************************************/
    	this.objBrowser.objTLM.addReport("ALB [Testplan::getFeturesLogAndCheck] : "
    			+ "get log and checks on required features.", 1);
    	HashMap<String, HashMap<String , String>> Outermap = new HashMap<String, HashMap<String , String>>();
    	

    	Browser.getBrowserInstance().delay(2);
    	ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
    	WebElement fe = featuresparser.getElementObj();
    	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
    		Table objTable = new Table(tab1);
    		int Row = objTable.getRowCount();
    		if(Row > 0){
    		for(String feature : FeatureList){
    			HashMap<String , String> innerMap = new HashMap<String , String>();
    			int flag = 0;
        		for(int i =0; i<Row; i++){
    				for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
    					try{
        					if(elem.getText().trim().equals(feature)){
        						flag = 1;
        						try{
        							for(WebElement log : objTable.getElementObjListOfCell(i,1) ){
        								try{
        									if(log.getAttribute("type").contains("checkbox")){
        										if(log.isSelected()){
        											innerMap.put("Log", "ON");
        											}else{
        												innerMap.put("Log", "OFF");
        												}
        										}
        									}catch(Exception e){innerMap.put("Log", "---");}////////
        								}
        							}catch(Exception e){
        								innerMap.put("Log", "NULL");
        								}
        						try{
        							for(WebElement chcek : objTable.getElementObjListOfCell(i,2) ){
        								try{
        									if(chcek.getAttribute("type").contains("checkbox")){
        										if(chcek.isSelected()){
        											innerMap.put("Check", "ON");
        											}else {
        												innerMap.put("Check", "OFF"); ////////
        												}
        										}
        									}catch(Exception e){
        										innerMap.put("Check","---");
        									}
        								}
        							}catch(Exception e){
        								innerMap.put("Check", "NULL");
        								}
        						}
        					}catch(Exception e){}
    					}
    				if(flag == 1){
    					Outermap.put(feature, innerMap);
    					break;
    					}
    				}
        		if(flag == 0)
        			TLM.accessTLM().addReport("ALB [Testplan::getFeturesLogAndCheck]:" + feature + " not able to found.", 1);
        		}
    	}
    		}
    	return Outermap;
    	}

public void tesplanFromScratch(String TestplanName,
			TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription,
			TreeMap<String, ArrayList<String>> ElementeryFormats, int Confirmationflag) {
		// TODO
		/*
		 ***************************************************************************
		 * Function for Create_BuiltinTestPlan
		 * TreeMap<String,TreeMap<String,String>> WorkflowstageAndDescription =
		 * new TreeMap<String, TreeMap<String,String>>();
		 * 
		 * TreeMap < String, String> WorkflowstageValues =new
		 * TreeMap<String,String>(); WorkflowstageValues.put("Test Plan Level:",
		 * "3 (Full Decoding)"); WorkflowstageValues.put("Select Workflow Stage"
		 * ,"Digital Tape Ingest"); WorkflowstageValues.put(
		 * "Select Video Quality Level","videoMedium"); WorkflowstageValues.put(
		 * "Select Audio Quality Level","audioMedium");
		 * 
		 * TreeMap < String, String> DescriptionValues =new
		 * TreeMap<String,String>(); DescriptionValues.put("Name:","Testplan1");
		 * DescriptionValues.put("Summary:","Summary");
		 * DescriptionValues.put("Description:","Description");
		 * 
		 * WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
		 * WorkflowstageAndDescription.put("Description",DescriptionValues);
		 * 
		 * TreeMap<String,ArrayList<String>> ElementeryFormats = new
		 * TreeMap<String,ArrayList<String>>(); ArrayList<String> Arraylist1 =
		 * new ArrayList<String>(); Arraylist1.add("ASF");
		 * ElementeryFormats.put("Container",Arraylist1); Confirmationflag if 0
		 * :Yes, take me to Test Plan Editor if 1 : Stay On This Page Usage:
		 * Testplan.accessTestplan().Create_BuiltinTestPlan("abc",
		 * WorkflowstageAndDescription,ElementeryFormats,Confirmationflag);
		 *****************************************************************************/
		List<WebElement> List = new ArrayList<WebElement>();
		 this.gotoTestplanPage();
		// Click on create button
		 Browser.getBrowserInstance().delay(5);
		 ElementParser
		 elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 WebElement wb=elementparser.getElementObj();
		 for (WebElement Elem :
		 ElementParser.accessParser().getListOfElements("button", wb)) {
		 System.out.println(Elem.getText());
		 if(Elem.getText().equals("Create")){
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",
		 1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 :
		 0, 1);
		 break;
		 }
		 }
		 Browser.getBrowserInstance().delay(5);
		 // Click on Built In Test Plan
		 WebElement
		 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("data-dojo-attach-point") &&
		 elem.getAttribute("data-dojo-attach-point").equals("builtInButton")){
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",
		 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 :
		 0, 1);
		 break;
		 }
		 }

		 Browser.getBrowserInstance().delay(5);
		// Select values
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 TreeMap < String, String> WorkflowstageValues =new
		 TreeMap<String,String>();
		 WorkflowstageValues=WorkflowstageAndDescription.get("Workflowstage");
		 for(String s:WorkflowstageValues.keySet()){
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,s,"Combo",WorkflowstageValues.get(s),"Forward");
		 }
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("value") &&
		 elem.getAttribute("value").contains("Next")){
		 WebUtility.accessWebUtility().clickElement(elem);
		 break;
		 }
		 }

		// Select Containers and elementary formats
		 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (String Container : ElementeryFormats.keySet()) {
			if (ElementeryFormats.get(Container).isEmpty()) {
				break;
			}
			if (ElementeryFormats.get(Container).get(0) != null && ElementeryFormats.get(Container).get(0).equals("Containers")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Containers", "CheckBox", "ON","Forward");
				break;
			} else {
				for (String Elems : ElementeryFormats.get(Container)) {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, Elems, "CheckBox", "ON","Backward");
				}
				break;
			}
		}
		 Browser.getBrowserInstance().delay(2);
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		 for(WebElement elem:List){
		 System.out.println(elem.getAttribute("value"));
		 if(null!=elem.getAttribute("value") &&
		 elem.getAttribute("value").contains("Next")){
		 WebUtility.accessWebUtility().clickElement(elem);
		 break;
		 }
		 }
		// Decribe the test plan step
		 Browser.getBrowserInstance().delay(5);
		 webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 TreeMap < String, String> DescriptionValues =new
		 TreeMap<String,String>();
		 DescriptionValues=WorkflowstageAndDescription.get("Description");
		 for (String s:DescriptionValues.keySet()){
		 if(s.equals("Name:")){
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Name:","Edit",DescriptionValues.get(s),"Forward");
		 }
		 if(s.equals("Summary:")){
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Summary:","Textarea",DescriptionValues.get(s),"Forward");
		 }
		 }
		 Browser.getBrowserInstance().delay(10);
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("value") &&
		 elem.getAttribute("value").contains("Finish")){
		 WebUtility.accessWebUtility().clickElement(elem);
		 break;
		
		 } 
		 }
		 Browser.getBrowserInstance().delay(10);
		 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List = ElementParser.accessParser().getListOfElements("div", webelementpop);
		 for (WebElement elem : List) {
			if (elem.getText()
					.contains("Test Plan has been created successfully. Do you want to edit the Test Plan now?")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
						1, 1);
				break;
			}
		}
		List = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement elem : List) {
			if (Confirmationflag == 0 && elem.getAttribute("value") != null
					&& elem.getAttribute("value").contains("Yes, take me to Test Plan Editor")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
						1, 1);
				elem.click();
				break;
			} else if (Confirmationflag == 1 && elem.getAttribute("value") != null
					&& elem.getAttribute("value").contains("Stay On This Page")) 
			{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
						1, 1);
				elem.click();
				break;
			}
		}
	}
public void deleteWordList(ArrayList<String> array){
	/*
	 ***************************************************************************
		                Function for deletion of  wordlist
		 Usage :
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("abc");
		 array.add("bcd");
   ***************************************************************************************/
	Browser.getBrowserInstance().delay(5);
	SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
	Browser.getBrowserInstance().delay(5);
	Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	int coumn=-1;
	int coumn1=-1;
	int flag1=0;
	for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj())) {
		Table objTable1 = new Table(elem);
		try{			
			coumn = objTable1.getColIdxOfHeader("Name");
		}catch(Exception e){
			e.getStackTrace();
		}
		
		if (coumn > 0)
			break;
	}
	
	List<WebElement> list = new ArrayList<WebElement>();
	for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj())){
		if(flag1==array.size()){
			break;}
		Table objTable = new Table(tableElem);		
		int Row =objTable.getRowCount();
		int coumns = objTable. getColCountOfRow(Row-1);
		if(Row>0){
		for(int row=0;row<Row;row++){
				if(flag1==array.size()){
					break;}
				
	   for(String wordlist :array){
		   if(objTable.getCellInstance(row,1).getText()!=null && objTable.getCellInstance(row,1).getText().trim().equals(wordlist)){
			   WebUtility.accessWebUtility().editFormElementForLabel(tableElem,objTable.getCellInstance(row,1).getText(),"CheckBox","ON","Backward");
			   flag1+=1;
			   if(flag1==array.size()){break;}
			}
		}}}}	
	 for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)) {	
		if(elem.getText().equals("Delete")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : WordList has been deleted", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem)==1?1:0, 1);
			break;
		}
		
	}
	WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
	WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton");
	Browser.getBrowserInstance().delay(10);	
}
public void RestoreWordList(ArrayList<String> array){
	/*
	 ***************************************************************************
		                Function for Restore the deleted WordList
		Usage : 
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("abc");
		 array.add("bcd");
		Testplan.accessTestplan().RestoreWordList(array);
   ***************************************************************************************/
	Browser.getBrowserInstance().delay(5);
	SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
	Browser.getBrowserInstance().delay(5);
	Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	 for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)) {
		 System.out.println(elem.getText());
		if(elem.getText().equals("Restore")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan has been created successfully", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem)==1?1:0, 1);
			break;
		}
		
	}
	 Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
	WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
	List<WebElement> List = ElementParser.accessParser().getListOfElements("option", webelementpop);
	for(String Wordlist : array){
		for(WebElement elm : List){
			if(elm.getText().equals(Wordlist)){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Select "+elm.getText()+" for restoring it ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elm)==1?1:0, 1);
				action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
				break;
			}
			
		}}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "Restore");
		Browser.getBrowserInstance().delay(10);	
}

public void PartialQualityAnalysis(String Testplan,int flag0,TreeMap<String,TreeMap<String,ArrayList<String>>> FormatTable){
	int Row,Col;
	int flag=0;
	if(flag0==1){
		this.openTestplan(Testplan);
	}
	Browser.getBrowserInstance().delay(2); 
	for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
		if(elem.getText().trim().equals("Test Plan Settings")){
			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
					1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
			break;
		}
	}			
	ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb= elementparser1.getElementObj();
	WebElement Tableregion = null;
	Table objTable  =null;
	List<WebElement> Divlist= ElementParser.accessParser().getListOfElements("div",wb);
	for(WebElement div : Divlist){
				if(div.getAttribute("class")!=null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")){
					if(div.isDisplayed()){
					Tableregion =div;
					break;
				}}
	}			
	for(WebElement elem : ElementParser.accessParser().getListOfElements("table",Tableregion)){
		try{			
				objTable = new Table(elem);
				break;
			}
		catch(Exception e){
				e.printStackTrace();
				}
	}		
	Row =objTable.getRowCount();
	Col =objTable.getColCountOfRow(Row-1);		
	for(int row=0;row<Row;row++){
	    if(flag==1){break;}			    
	    else if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().equals("Selective Analysis")){
			flag=1;
			List<WebElement> list_1 = new ArrayList<WebElement>();	
			List<WebElement> list2 = new ArrayList<WebElement>();
			list2 = ElementParser.accessParser().getListOfElements("input", objTable.getCellInstance(row,2));			
			if(!list2.get(0).isSelected()){
						list2.get(0).click();
			}
			elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb= elementparser1.getElementObj();
			list_1 = new ArrayList<WebElement>();
			list_1 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row+1,1));	
			for(WebElement e:list_1){	
				if(e.getAttribute("role")!=null &&e.getAttribute("role").equals("radio") && e.getAttribute("value").equals("partial-quality-analysis") ){
						  e.click();
						  break;
						}
			}
			for(int i =0;i<FormatTable.keySet().size();i++){
				if(i!=0){
					elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					wb= elementparser1.getElementObj();
					List<WebElement> list_plus = new ArrayList<WebElement>();
					list_plus = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row+1,1));
					for(WebElement e:list_plus){
						if(e.getAttribute("data-dojo-attach-point")!=null && e.getAttribute("data-dojo-attach-point").equals("iconNode")){
							e.click();
							break;
						}				
				}			
				for (String key : FormatTable.keySet()){
					elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					wb= elementparser1.getElementObj();
					List<WebElement> list_2 = new ArrayList<WebElement>();
					list_1 = ElementParser.accessParser().getListOfElements("td",objTable.getCellInstance(row+1,1));	
					for(WebElement e:list_1){
						if(e.getAttribute("class")!=null && e.getAttribute("class").equals("testplanEditorSelect")){
							list_2 = ElementParser.accessParser().getListOfElements("select",e);
							for(WebElement elem1 : list_2){
								if(elem1.getAttribute("name")!=null && elem1.getAttribute("name").equals("check")){
									Select dropdown= new Select(elem1);
									dropdown.selectByValue(key);
									dropdown.selectByValue(key);
									break;
									
								}
							}
						}}
						WebUtility.accessWebUtility().editFormElementForLabel(objTable.getCellInstance(row+1,1),"Start Time", "Edit",FormatTable.get(key).get("Start Time").get(0),"Forward");
						list_1 = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row+1,1));	
						for(WebElement e:list_1){
							 if(e.getText().equals("msec")){
								e.click();
								break;
							}}
						ElementParser PopUplist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_DROPDOWN");
						WebElement wb3 = PopUplist.getElementObj();
						list_1 = ElementParser.accessParser().getListOfElements("td",wb3);
						for (WebElement td : list_1){																	
							if(td.getAttribute("class")!=null && td.getAttribute("class").equals("dijitReset dijitMenuItemLabel") && td.getText().equals(FormatTable.get(key).get("Start Time").get(1))){
								td.click();
								break;
							}					
						   }	
						int flag1=0;
						WebUtility.accessWebUtility().editFormElementForLabel(objTable.getCellInstance(row+1,1),"End Time", "Edit",FormatTable.get(key).get("End Time").get(0),"Forward");
						list_1 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row+1,1));
						for(WebElement e:list_1){
							 if(flag1==1 && e.getText()!=null &&e.getText().equals("msec")){
								e.click();
								break;
							}
							 if(e.getText()!=null &&e.getText().equals("msec")){
								flag1+=1;
									
								}
							 }
						Browser.getBrowserInstance().delay(5);
						PopUplist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_DROPDOWN");
						wb3 = PopUplist.getElementObj();
						list_1 = ElementParser.accessParser().getListOfElements("td",wb3);
						for (WebElement td : list_1){																	
							if(td.getAttribute("class")!=null && td.getAttribute("class").equals("dijitReset dijitMenuItemLabel") && td.getText().equals(FormatTable.get(key).get("End Time").get(1))){
								td.click();
								break;
							}					
						   }							
					}			
			}}					
	}}								
//		/** Save Changes */
	    ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for(WebElement elem : List2){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();				 
					break;
					}
				}catch(Exception e){}
			}
}
/*********************************
 * Create testplan from Scratch
 *********************************/
public void createTestPlanFromScratch(
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription,
		TreeMap<String, ArrayList<String>> ElementeryFormats, int Confirmationflag) {
	// TODO
	/*
	 ***************************************************************************
	 * Function for Create_BuiltinTestPlan
	 * TreeMap<String,TreeMap<String,String>> WorkflowstageAndDescription =
	 * new TreeMap<String, TreeMap<String,String>>();
	 * 
	 * TreeMap < String, String> WorkflowstageValues =new
	 * TreeMap<String,String>(); WorkflowstageValues.put("Test Plan Level:",
	 * "3 (Full Decoding)"); WorkflowstageValues.put("Select Workflow Stage"
	 * ,"Digital Tape Ingest"); WorkflowstageValues.put(
	 * "Select Video Quality Level","videoMedium"); WorkflowstageValues.put(
	 * "Select Audio Quality Level","audioMedium");
	 * 
	 * TreeMap < String, String> DescriptionValues =new
	 * TreeMap<String,String>(); DescriptionValues.put("Name:","Testplan1");
	 * DescriptionValues.put("Summary:","Summary");
	 * DescriptionValues.put("Description:","Description");
	 * 
	 * WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
	 * WorkflowstageAndDescription.put("Description",DescriptionValues);
	 * 
	 * TreeMap<String,ArrayList<String>> ElementeryFormats = new TreeMap<String,ArrayList<String>>(); 
	 * ArrayList<String> Arraylist1 = new ArrayList<String>();
	 *  Arraylist1.add("ASF");
	 * List Of Containers Heading to add in the list if you want to select all the containers
	 * "Containers","Elementary Video Formats","Elementary Audio Formats","Elementary Text Formats","Elementary Image Formats"
	 * ElementeryFormats.put("Container",Arraylist1); Confirmation flag if 0
	 * :Yes, take me to Test Plan Editor if 1 : Stay On This Page Usage:
	 * Testplan.accessTestplan().Create_BuiltinTestPlan("abc",
	 * WorkflowstageAndDescription,ElementeryFormats,Confirmation flag);
	 *****************************************************************************/
	if(master.UI_REST == "UI") {
		List<WebElement> List = new ArrayList<WebElement>();
		this.gotoTestplanPage();
		// Click on create button
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if (Elem.getText().equals("Create")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + Elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		// Click on Built In Test Plan
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("div", webelementpop);
		for (WebElement elem : List) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("scratchButton")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		// Select values
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		WorkflowstageValues = WorkflowstageAndDescription.get("Workflowstage");
		for (String s : WorkflowstageValues.keySet()) {
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, s, "Combo", WorkflowstageValues.get(s),
					"Forward");
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Next")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		
//		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='ASF']//preceding::input[1]")).click();
		// Select Containers and elementary formats
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (String Container : ElementeryFormats.keySet()) {
			if (null == Container) { // if
										// (ElementeryFormats.get(Container).isEmpty())
										// {
				break;
			}
			if (ElementeryFormats.get(Container).contains("Containers")) {
//				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Containers", "CheckBox", "ON",
//						"Forward");
			      Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Containers']//input")).click();
				
			} 
			else if (ElementeryFormats.get(Container).contains("Elementary Video Formats")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Elementary Video Formats", "CheckBox", "ON",
						"Forward");
				
			} 
			else if (ElementeryFormats.get(Container).contains("Elementary Audio Formats")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Elementary Audio Formats", "CheckBox", "ON",
						"Forward");
				
			} 
			else if (ElementeryFormats.get(Container).contains("Elementary Text Formats")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Elementary Text Formats", "CheckBox", "ON",
						"Forward");
				
			} 
			else if (ElementeryFormats.get(Container).contains("Elementary Image Formats")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Elementary Image Formats", "CheckBox", "ON",
						"Forward");
				
			} 
			
			else {
				for (String Elems : ElementeryFormats.get(Container)) {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, Elems, "CheckBox", "ON",
							"Backward");
				}
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement elem : List) {
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Next")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		// Decribe the test plan step
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("input", webelementpop);
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues = WorkflowstageAndDescription.get("Description");
		for (String s : DescriptionValues.keySet()) {
			if (s.equals("Name:")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name:", "Edit",
						DescriptionValues.get(s), "Forward");
			}
			if (s.equals("Summary:")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Summary:", "Textarea",
						DescriptionValues.get(s), "Forward");
			}
		}
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(51)) {
			return;
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for (WebElement elem : List) {
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Finish")) {	
				Browser.getBrowserInstance().delay(2);
//				WebUtilityNew.accessWebUtilityNew().clickUsingJavascript(elem);
				WebUtility.accessWebUtility().clickElement(elem);
				break;

			}
		}
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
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
		
		
		
		List = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement elem : List) {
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
	}
	 else if(master.UI_REST == "REST") {
		 RestApiCaller.accessRestApiCaller().createTestplanFromScratch(WorkflowstageAndDescription,ElementeryFormats,Confirmationflag);
		 WebUtility.accessWebUtility().refreshBrowser();
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 TreeMap<String, String> descriptionMap = WorkflowstageAndDescription.get("Description");
		 TreeMap<String, String> workflowMap = WorkflowstageAndDescription.get("Workflowstage");
		 String tpName = "";
     	 if (descriptionMap.get("Name:") != null)
     		 tpName = descriptionMap.get("Name:");

		 if(Confirmationflag == 1) {
			 Navigator.navigateTo("PLANNER");			 
		 }
		 else if(Confirmationflag == 0) {
			 Navigator.navigateTo("PLANNER");
			 TestplanNew.accessTestplanNew().openTestplan(tpName);
		 }
	 }
	}


public void createTestPlanFromScratchFormatSpecific(String Format) {
	try {
		String Xpath = "//div[@class='dijitTitlePaneContentOuter']//table//tr[@name='"+Format+ "']/td/input";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		ele.click();
	}catch(Exception e) {
		TLM.accessTLM().addReport("Click on Format " + Format, 1, "EQ", 1, 0);
	}
}

public void CreateCombinationsOfChecks(String Check1, String Check2) {
	// TODO Auto-generated method stub
	/*
	 ***************************************************************************
	Just give the name of checks in Check1 and Check2
	 *****************************************************************************/
	for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
			ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {

		if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Add Combination Check")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Add Combination check button", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	
	outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popup)) {
		if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dialogTableWithoutBorder")) {
			if (elem.getText() != null && elem.getText().contains("Select First Check")) {
				for (WebElement inner : ElementParser.accessParser().getListOfElements("option", elem)) {
					if (inner.getText()!=null && inner.getText().equals(Check1)) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on"+inner.getText(), 1, "EQ",
								WebUtility.accessWebUtility().clickElement(inner), 1);
						break outer;

					}
				}
			}
		}
	}
	WebElement popupafter = SuiteUtility.accessSuiteUtility().getBatonPopup();
	outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popupafter)) {
		if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dialogTableWithoutBorder")) {
			if (elem.getText() != null && elem.getText().contains("Select Second Check")) {
				for (WebElement inner : ElementParser.accessParser().getListOfElements("option", elem)) {
					if (inner.getText()!=null && inner.getText().equals(Check2)) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on"+inner.getText(), 1, "EQ",
								WebUtility.accessWebUtility().clickElement(inner), 1);
						break outer;

					}
				}
			}
		}
	}
	for (WebElement inner : ElementParser.accessParser().getListOfElements("input", popupafter)) {
		if (inner.getAttribute("class")!=null&& inner.getAttribute("class").equals("formTableBtnEnabled") && inner.getAttribute("value").equals("OK") ) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on ok button", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(inner), 1);
			break;
		}
	}
	
	for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
			ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {

		if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Save Changes")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Save changes button", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	}
public void RemoveTestPlanUsingAPI(String TestPlan) {
	AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
	Object object = null ;
	Vector para = new Vector();
	para.addElement(TestPlan);
	try{
		object = AdminBaton.execute("Planner.TestPlans.remove", para);
		if(object.toString().equals("true")){
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing "+ TestPlan+ ".......",1,"EQ", 1, 1);
		}else{ 
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing "+ TestPlan+ ".......",1,"EQ", 0, 1);
			}
		}catch(Exception e){
			e.printStackTrace();
			}	
}

public void RemoveAndImportTestPlan(String TestPlan) {
	AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
	Object object = null ;
	Vector para = new Vector();
	para.addElement(TestPlan);
	try{
		object = AdminBaton.execute("Planner.TestPlans.remove", para);
		if(object.toString().equals("true")){
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Test Plan ......",1,"EQ", 1, 1);
		}else{ 
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Test Plan......",1,"EQ", 0, 1);
			}
		}catch(Exception e){
			e.printStackTrace();
			}	
	
		Browser.getBrowserInstance().delay(5);
		String Path1 = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/" + TestPlan+".xml";
    	String Path =  SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/DefaultTestPlan/" + TestPlan+".xml" ;
//    	String TestplanName = TestPlan+".xml";
    	 Vector importtestplan = new Vector();	       
         String testdata= null;   
         Object object1 = null ;
    	File file1 = new File(Path); 
    	if(file1.exists()){
    		testdata =  readFile(Path); 
    	}
    	else{
    		testdata =  readFile(Path1); 
    	}
    	
    	
    	           
       
        try {
                   importtestplan.addElement(testdata);
                   object1 = AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
                   if(object1.toString().contains("True")){
       				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get imported.",1,"EQ", 1, 1);
       			}else{ 
       				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get imported.",1,"EQ", 0, 1);
       				}
        } 
        catch (Exception e) {
              e.printStackTrace();
        }	
}
public String readFile (String file) {		 
	File fileHandle = new File(file);
	Scanner scanner = null;
	String data = "";
	try {
		scanner = new Scanner(fileHandle);
		while(scanner.hasNext()) {
			data = data + scanner.nextLine().trim();
		}
	} catch (FileNotFoundException e) {
		e.printStackTrace();
	}
	return data;
	
}
public void ClickOnSaveButton_TestPlan () {
		//TEMP SOL FOR VALUES NOT BEING SAVED.
		try{
			WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		}catch(Exception e){}
	
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {

			if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on saved changes button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
		{
			return;
		}
		WebElement popUp = null;
		popUp = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		Browser.getBrowserInstance().delay(3);
		if( popUp != null ){
			SuiteUtility.accessSuiteUtility().closeBatonPopup();
		}
}

public void CreateEyeBallQCChecks(TreeMap<String, String> map) {
	
	//Click On Add Button
	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
	WebElement sec = sectionparser.getElementObj();
//	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("span", sec);
	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("div", sec);
	for (WebElement elem : List2) {
		if (elem.getText().equals("Add")) {
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on Add button", 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
//	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
//	
//	for(String key : map.keySet()){
//		
//		if(key.equals("Type *")){
//			
//			List<WebElement> list_2 = new ArrayList<WebElement>();
//			list_2 = ElementParser.accessParser().getListOfElements("table", popup);
//			for (WebElement e : list_2) {
//				System.out.println(e.getText());
//				if (e.getText().equals("Audio")) {
//					e.click();
//					break;
//				}
//			}
//			list_2.clear();
//			ElementParser  elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
//			WebElement wb = elementparser1.getElementObj();
//			list_2 = ElementParser.accessParser().getListOfElements("td", wb);
//			for (WebElement elem : list_2) {
//				System.out.println(elem.getText());
//				if (elem.getText().equals(map.get("Type *"))) {
//					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked to select Type", 1, "EQ",
//							WebUtility.accessWebUtility().clickElement(elem), 1);
//					break;
//				}
//			}
//		}else if(key.equals("Label *")){
//			 WebUtility.accessWebUtility().editFormElementForLabel(popup,"Label *","Edit",map.get("Label *"),"Forward");
//			
//		}
//		else if(key.equals("Description")){
//			List<WebElement> list_1 = new ArrayList<WebElement>();
//			list_1 = ElementParser.accessParser().getListOfElements("textarea", popup);
//			for (WebElement elem : list_1) {
//				
//				if (elem.getAttribute("data-dojo-attach-point")!=null && elem.getAttribute("data-dojo-attach-point").equals("checkDescription")) {
//					WebUtility.accessWebUtility().setElementText(elem, map.get("Description"));
//					break;
//				}
//			}
//			
//		}else if(key.equals("Name *")){
//			 WebUtility.accessWebUtility().editFormElementForLabel(popup,"Type *","Edit",map.get("Name *"),"Forward");
//				
//		}
//	}
//	
//	
//	Browser.getBrowserInstance().delay(2);
//	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",popup)) {
//		if (elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("add")) {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Add button", 1, "EQ",
//					WebUtility.accessWebUtility().clickElement(elem), 1);
//			break;
//		}
//	}
	WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("EYEBALL_QC_DESCRIPTION"), map.get("Description"));
	WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("EYEBALL_QC_LABEL"), map.get("Label *"));
	WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("EYEBALL_QC_NAME"), map.get("Name *"));
	WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EYEBALL_QC_TYPE"));
	
	SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup(map.get("Type *"));				
	WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("BUTTON_ADD"));
	
}

public void copyTestPlanUsingAPI(String ToBeCopied , String NewTestPlan ) {
	AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	
	Object object = null ;
	Vector para = new Vector();
	para.addElement(ToBeCopied);
	para.addElement(NewTestPlan);
	try{
		object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
		System.out.println(object.toString());
		if(object.toString().equals("true")){
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
		}else{ 
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
			}
		}catch(Exception e){
			e.printStackTrace();
			}	
}

public void DeleteEyeBallQCChecks(List<String> list) {
	
	this.gotoTestplanPage();
	this.selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj(); 
	if(list.contains("All")){
		WebUtility.accessWebUtility().editFormElementForLabel(wb,"Name","CheckBox","ON","Backward");
		
	}
	else{
		for(String name: list){
			 WebUtility.accessWebUtility().editFormElementForLabel(wb,name,"CheckBox","ON","Backward");
		}
	}
	
	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
	WebElement sec = sectionparser.getElementObj();
	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("span", sec);
	for (WebElement elem : List2) {
		if (elem.getText().equals("Delete")) {
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on Delete button", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	
	for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
		if (elem.getAttribute("data-dojo-attach-point")!=null && elem.getAttribute("data-dojo-attach-point").equals("okButton")) {
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on Ok button", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	
}

public void OpenSettingInTestPlanSetting(String SettingsName) {
	
	for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
		if (elem.getText().trim().equals("Test Plan Settings")) {
			TLM.accessTLM()
					.addReport(
							" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
									+ " .. ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
			break;
		}
	}
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser1.getElementObj();
	List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
	for (WebElement Name : SettingName) {
		if (Name.getText().equals("Common settings")) {
			Name.click();
		}
		if (Name.getText().equals(SettingsName)) {
			Name.click();
			break;
		}
	}
	
}
	
public void CreateDictionary(String dictionaryname) {
	
	Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Dictionaries");
	ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
	WebElement wb = elementparser1.getElementObj();
	//List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("div", wb);
//	for (WebElement Name : SettingName) {
//		if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
//			Name.click();
//			break;
//		}
//	}
	
	WebUtility.accessWebUtility().selectFormButton(null, "Add");
	
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
		if (Name.getAttribute("name")!=null && Name.getAttribute("name").equals("name")) {
			Name.clear();
			Name.click();
			Name.sendKeys(dictionaryname);
			break;
		}
	}
	
	for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
		if (Name.getText().equalsIgnoreCase("Add")) {
			Name.click();
			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicked on the Add button on popup ",
					1, "EQ", 1, 1);
			break;
		}
	}
}

public void AddWordsToDictionary(String DictionaryName, String wordsToadd) {

	Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Dictionaries");
	Browser.getBrowserInstance().delay(3);
	ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser1.getElementObj();
	List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("a", wb);
	for (WebElement Name : SettingName) {
		if (Name.getText().equals(DictionaryName)) {
			Name.click();
			break;
		}
	}
	
	Browser.getBrowserInstance().delay(2);
	
	 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
	 wb = elementparser1.getElementObj();
	 SettingName.clear();
	 SettingName = ElementParser.accessParser().getListOfElements("div", wb);
	 //Click on Edit Button
//	for (WebElement Name : SettingName) {
//		if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("edit")) {
//			Name.click();
//			break;
//		}
//	}
//	//Click on Add button
//	for (WebElement Name : SettingName) {
//		if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
//			Name.click();
//			break;
//		}
//	}
	 WebUtility.accessWebUtility().selectFormButton(null,"Edit");

	 WebUtility.accessWebUtility().selectFormButton(null,"Add");
	
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
		if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("wordText")) {
			Name.clear();
			Name.click();
			Name.sendKeys(wordsToadd);
			break;
		}
	}
	
	for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
		if (Name.getText().equalsIgnoreCase("Add")) {
			Name.click();
			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicked on the Add button on popup ",
					1, "EQ", 1, 1);
			break;
		}
	}
	//click on done button
//	 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
//	 wb = elementparser1.getElementObj();
//	for (WebElement Name : SettingName) {
//		if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("done")) {
//			Name.click();
//			break;
//		}
//	}
	

	 WebUtility.accessWebUtility().selectFormButton(null,"Done");
}

public void DeleteDictionary(List<String> dict) {
	
	Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Dictionaries");
	ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser1.getElementObj();
	
	for (String Name : dict) {
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, Name, "CheckBox", "ON", "Backward", 1);
	}
	 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
	 wb = elementparser1.getElementObj();
	
	for (WebElement Name :  ElementParser.accessParser().getListOfElements("button", wb)) {
		System.out.println(Name.getAttribute("data-dojo-attach-point"));
		if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("deleteSelected")) {
			Name.click();
			WebElement webElem = SuiteUtility.accessSuiteUtility().getBatonPopup();
			webElem.findElement(By.xpath("//input[@data-dojo-attach-point='okButton']")).click();
			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicked on delete button ",
					1, "EQ", 1, 1);
			break;
		}
		
		
	}
}

public void ClickOnTestPlanCheck(String CheckName) {
	
	ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
	WebElement fe = featuresparser.getElementObj();
	outer : for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
		Table objTable = new Table(tab1);
		int Row = objTable.getRowCount();
		for(int i =0; i<Row; i++){
			for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
				try{
					if(elem.getText().trim().equals((CheckName))){
						//elem.click();
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
								+ elem.getText().trim() + " Feature ",1,"EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break outer;
						}
					}catch(Exception e){}
				}
			}
	}
	
}

public void OpenSettingInGlobalTestPlanSetting(String SettingsName) {
	Browser.getBrowserInstance().delay(5);
	ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser1.getElementObj();
	List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
	for (WebElement Name : SettingName) {
		if (Name.getText().equals("Common settings")) {
			Name.click();
		}
		if (Name.getText().equals(SettingsName)) {
			Name.click();
			break;
		}
	}
	
}
/**
 * USAGE - Give parameter as 1 if user is trying to open audio track layout pop up from inside the test plan settings or
 *  else provide 0 if user is trying to open audio track layout pop up from the global settings */
public void OpenAddAudioTrackLayoutPop_Up(int insidetestplansettings) {
	
	if(insidetestplansettings == 1) {
		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='OverrideAudioTrackLayout']"));
		js.executeScript("arguments[0].scrollIntoView();", we);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Track Layout");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );
		Browser.getBrowserInstance().delay(5);
		return;
	}
	else if(insidetestplansettings == 0){
		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='OverrideAudioTrackLayout']"));
		js.executeScript("arguments[0].scrollIntoView();", we);
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );
		Browser.getBrowserInstance().delay(5);
		return;
	}
//	ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//	WebElement wb = elementparser1.getElementObj();
//	WebElement Tableregion = null;
//	Table objTable = null;
//	List<WebElement> Divlist = ElementParser.accessParser().getListOfElements("div", wb);
//	for (WebElement div : Divlist) {
//		if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")) {
//			if (div.isDisplayed()) {
//				Tableregion = div;
//				break;
//			}
//		}
//	}
//	int flag = 0;
//	for (WebElement elem : ElementParser.accessParser().getListOfElements("table", Tableregion)) {
//		try {
//			objTable = new Table(elem);
//			break;
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//	if(insidetestplansettings == 1) {
//		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
//		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='OverrideAudioTrackLayout']"));
//		js.executeScript("arguments[0].scrollIntoView();", we);
//		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Track Layout");
//		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
//		Browser.getBrowserInstance().delay(5);
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
//		Browser.getBrowserInstance().delay(5);
//		return;
//	}
//	if(insidetestplansettings==1){
//		int Row = objTable.getRowCount();
//		int Col = objTable.getColCountOfRow(Row - 1);
//		for (int row = 0; row < Row; row++) {
//			if (flag0 == 1) {
//				break;
//			}
//			if (objTable.getCellInstance(row, 0).getText() != null
//					&& objTable.getCellInstance(row, 0).getText().equals("Audio Track Layout")) {
//				flag0 = 1;
//				List<WebElement> list = new ArrayList<WebElement>();
//				list = ElementParser.accessParser().getListOfElements("span", objTable.getCellInstance(row, 1));
//				for (WebElement e : list) {
//					if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
//						TLM.accessTLM().addReport(
//								" [ REPORT | TestplanAPI ] :Clicking on dropdown to open the dropdown", 1, "EQ",
//								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
//						break;
//					}
//				}
//				// step 2 :Click to select override option
//				ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
//				List<WebElement> list1 = new ArrayList<WebElement>();
//				list1 = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
//				for (WebElement elem1 : list1) {
//					if (elem1.getText().trim().equals("Override")) {
//						TLM.accessTLM().addReport(" [ REPORT | TestplanAPI ] :Click to select override option  " + elem1.getText(), 1,"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
//						break;
//					}
//				}
//			}
//		}
//	}
//	elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
//	wb = elementparser1.getElementObj();
//	List<WebElement> list = new ArrayList<WebElement>();	
//	list.clear();
//	list = ElementParser.accessParser().getListOfElements("input", wb );
//	for (WebElement elem1 : list) {
//		if (elem1.getAttribute("value")!=null && elem1.getAttribute("value").equals("Add Audio Track Layout")) {
//			TLM.accessTLM().addReport(
//					" [ REPORT | TC_TP_1281] :Click on Audio Track Layout button " + elem1.getText(), 1,
//					"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
//			break;
//		}
//
//	}
}

/**
 * USAGE - Give parameter as 1 if user is trying to open audio program configuration pop up from inside the test plan settings or
 *  else provide 0 if user is trying to open audio program configurationpop up from the global settings */

	public void OpenAudioProgramConfigPop_UP(int insidetestplansettings) {
		int flag0 = 0;
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		WebElement Tableregion = null;
		Table objTable = null;
		List<WebElement> Divlist = ElementParser.accessParser().getListOfElements("div", wb);
		for (WebElement div : Divlist) {
			if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")) {
				if (div.isDisplayed()) {
					Tableregion = div;
					break;
				}
			}
		}
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table", Tableregion)) {
			try {
				objTable = new Table(elem);
				break;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		int Row = objTable.getRowCount();
		int Col = objTable.getColCountOfRow(Row - 1);
		for (int row = 0; row < Row; row++) {
			if (flag0 == 1) {
				break;
			}

			if (objTable.getCellInstance(row, 0).getText() != null
					&& objTable.getCellInstance(row, 0).getText().equals("Audio Program Configuration")) {
				flag0 = 1;
				
				List<WebElement> list = new ArrayList<WebElement>();
				if (insidetestplansettings == 1) {
				list = ElementParser.accessParser().getListOfElements("span", objTable.getCellInstance(row, 1));
				for (WebElement e : list) {
					if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(" [ REPORT | TC_TP_1282] :Clicking on dropdown to open the dropdown",
								1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
				}
				// step 2 :Click to select
													// override option
				
					ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
					List<WebElement> list1 = new ArrayList<WebElement>();
					list1 = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
					for (WebElement elem1 : list1) {
						if (elem1.getText().trim().equals("Override") && elem1.isDisplayed()) {
							TLM.accessTLM().addReport(
									" [ REPORT | TC_TP_1282] :Click to select override option  " + elem1.getText(), 1,
									"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
							break;
						}
					}
				}
					outer: for (WebElement e : ElementParser.accessParser()
							.getListOfChildElements(objTable.getRowInstance(row))) {
						if (e.getText().contains("Define program configuration")) {
							for (WebElement el : ElementParser.accessParser().getListOfElements("span", e)) {
								if (el.getAttribute("role") != null && el.getAttribute("role").equals("option")) {
									TLM.accessTLM().addReport(
											" [ REPORT | TC_TP_1282] :Clicking on dropdown to open the dropdown", 1,
											"EQ", WebUtility.accessWebUtility().clickElement(el) == 1 ? 1 : 0, 1);
									break outer;
								}
							}
						}
					}
				}
			}

		}

public void ChangeChannelMap(String MapToSelect, String MapToChooseFromPopUp) {
	
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	for (WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)) {
		if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("btnChannelMap")
				&& elem.getText().equals(MapToSelect)) {
			TLM.accessTLM().addReport(" [ REPORT | TestPlan] :Click on channel map", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}

	popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit channel map");
	// Ch1,Ch2
	for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
		if (elem.getAttribute("type") != null && elem.getAttribute("type").equals("radio")
				&& elem.getAttribute("value").equals(MapToChooseFromPopUp)) {
			TLM.accessTLM().addReport(" [ REPORT | TestPlan] :Click on radio button" + elem.getAttribute("value"),
					1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	// Click on change button
	for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
		if (elem.getText().equalsIgnoreCase("change")) {
			TLM.accessTLM().addReport(" [ REPORT | TestPlan] :Click on change button", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	
}

public void ChangeChannelMapAudioPRGConfig(String MapToSelect, String MapToChooseFromPopUp) {
	ElementParser DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
	WebElement wb = DropDown.getElementObj();
	for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)){
		if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("btnChannelMap") && elem.getText().equals(MapToSelect)){
			TLM.accessTLM().addReport(" [ REPORT | TC_TP_1286] :Click on channel map" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit channel map");	
	//Ch1,Ch2
	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)){
		if(elem.getAttribute("type")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals(MapToChooseFromPopUp)){
			TLM.accessTLM().addReport(" [ REPORT | TC_TP_1286] :Click on radio button"+ elem.getAttribute("value")  , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	//Click on change button
	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)){
		if(elem.getText().equalsIgnoreCase("change")){
			TLM.accessTLM().addReport(" [ REPORT | TC_TP_1286] :Click on change button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	
}

public void OpenRelatedSettings() {
	ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
	WebElement tablist = tabparser.getElementObj();
	for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)) {
		try {
			if (elem.getText() != null && elem.getText().equals("Related Settings")) {
				elem.click();
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the " + elem.getText() + " tab", 1,
						"EQ", 1, 1);
				break;
			}
		} catch (Exception e) {
		}
	}
	
}
/****   This API is used to create a new tag*////
	public void createTag(HashMap<String, String> values) {
		this.gotoTestplanPage();
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		WebElement taglist = elementparser1.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img", taglist)) {
//			if (elem.getAttribute("src").contains("manageTag.png")) {
//
//				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").contains("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
      //  int flag=0;   
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
    //    TLM.accessTLM().addReport("Report| Testcase]: Manage tag screen appears", 1, "EQ", flag, 1);
		if(this.objBrowser.isAPIStepMarkPresent(2)) {
            return;
		}
		for (String m1 : values.keySet()) {
			for (WebElement elem1 : ElementParser.accessParser().getListOfElements("span", Elempop)) {
				if (elem1.getAttribute("title").equals("Create a new Tag")) {
					TLM.accessTLM().addReport("Clicked on add tag successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);

					break;
				}
			}
			
			// Set name an d description for each tag
			WebElement pop = ElementParser.accessParser().processElementAsForm("ALERT_POPUP").getElementObj();
			for (WebElement ele4 : ElementParser.accessParser().getListOfElements("input", pop)) {
				if (ele4.getAttribute("type").equals("text")
						&& ele4.getAttribute("data-dojo-attach-point").equals("tagName")) {
					TLM.accessTLM().addReport("Report|Testcase]: Set name of tag :"+ m1, 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele4, m1) == 1 ? 1: 0,1);
				}
				if (ele4.getAttribute("type").equals("text")
						&& ele4.getAttribute("data-dojo-attach-point").equals("tagDescription")) {
					TLM.accessTLM().addReport("Report|Testcase]: Set description of tag :"+values.get(m1), 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele4, values.get(m1)) == 1 ? 1: 0,1);
					break;
				}
            }

			for (WebElement ele : ElementParser.accessParser().getListOfElements("button", pop)) {
				if (ele.getAttribute("data-dojo-attach-point").equals("addNewTagButton")) {
					TLM.accessTLM().addReport("Clicked on add tags successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
					break;
				}
			}
		}
		if(this.objBrowser.isAPIStepMarkPresent(1)) {
            return;
	 	}
		// Save the tags
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
			if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save")) {
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
	}
	
	
	
	
	/**   API to delete a tag**/
	 public void deleteTag(List<String> tag)
	 {
		 Testplan.accessTestplan().gotoTestplanPage();
		 ElementParser elem1=ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
			WebElement taglist = elem1.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
				if (elem.getAttribute("title").contains("Manage Tags")) {

					TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for(String tagname:tag)
			{
			tag:	for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
					if (elename.getText().trim().equals(tagname)) {
						TLM.accessTLM().addReport("Clicked on tag "+tagname, 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
                        Browser.getBrowserInstance().delay(2);

				for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
					if (ele_icon.getAttribute("title").equals("Delete Tags") && ele_icon.isEnabled()) {

						TLM.accessTLM().addReport("Clicked on delete tag successfully for"+tagname, 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
                             Browser.getBrowserInstance().delay(4);
						break tag;
					}
				}
					}
				}
			}
			for ( WebElement elem : ElementParser.accessParser().getListOfElements("input", Elempop)) {
				if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Save")) {
					TLM.accessTLM().addReport("Tags deleted successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
	 }


	 /** method for addding word to WordList
	  *
	  */
	public void navigatetowordlists(){
		
	}
	 
	public void addWordsToWordList(String wordlistname, String option, String text_or_path){
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals(wordlistname)) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(2);
		
//		 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
//		 wb = elementparser1.getElementObj();
//		 SettingName.clear();
//		 SettingName = ElementParser.accessParser().getListOfElements("div", wb);
//		 //Click on Edit Button
//		for (WebElement Name : SettingName) {
//			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("edit")) {
//				WebUtility.accessWebUtility().clickElement(Name);
//				break;
//			}
//		}
//		//Click on Add button
//		for (WebElement Name : SettingName) {
//			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
//				WebUtility.accessWebUtility().clickElement(Name);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		WebUtility.accessWebUtility().selectFormButton(null, "Add");
		
		//actions in popup
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		if(option.equalsIgnoreCase("astext")){
				for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
					if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("wordText")) {
						Name.clear();
						WebUtility.accessWebUtility().clickElement(Name);
						Name.sendKeys(text_or_path);
						break;
					}
				}
				
				 //Clicking on add button
				 popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
					
					for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
						if (Name.getText().equalsIgnoreCase("Add")) {
							WebUtility.accessWebUtility().clickElement(Name);
							
							TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicked on the Add button on popup for adding word to list. ",
									1, "EQ", 1, 1);
							break;
						}
					}
				
				
		}else if(option.equalsIgnoreCase("usingfile")){
			TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Option using file selected. ",1);
			
			
				WebElement wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
				for(WebElement tun : ElementParser.accessParser().getListOfChildElements(wb1)){
					if(tun.getAttribute("class") != null){
					}
					if(tun.getAttribute("class").contains("dijitDialog dlgMsgBox")){
						for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tun)){
							if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("fileRadio") && elem.isDisplayed()){
								elem.click();
								System.out.println("Clicked on the radio button.");
								break;
							}
						}
						for (WebElement Name : ElementParser.accessParser().getListOfElements("input", tun)) {
							if(Name.getAttribute("type")!=null && Name.getAttribute("type").equals("file")){
								Name.sendKeys("D:\\VeriFiles\\bigfile.txt");
								System.out.println("send keys done for the file upload");
								break;
							}
						}
						for(WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)){
							if(elem.getText().equals("Add")){
								elem.click();
								System.out.println("Clicked on the add button.");
								break;
							}
						}
					}
				}

			
		}
			
//			//radio
//			for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
//				if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("fileRadio")) {
//					WebUtility.accessWebUtility().clickElement(Name);
//					break;
//				}
//			}
//			
//			popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
//			for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
//				if(Name.getAttribute("type")!=null && Name.getAttribute("type").equals("file")){
//					Name.sendKeys(text_or_path);
//					System.out.println("send keys done for the file upload");
//					break;
//				}
//			}
//			 Browser.getBrowserInstance().delay(5);
//			 
//			 
//			 popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
//				
//				for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
//					if (Name.getText().equalsIgnoreCase("Add")) {
//						WebUtility.accessWebUtility().clickElement(Name);
//						
//						TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicked on the Add button on popup for adding word to list. ",
//								1, "EQ", 1, 1);
//						break;
//					}
//				}
//			
//			 
//			String trials = "";
//			
//			try{
//				WebDriver d = Browser.getBrowserInstance().getBrowserInstance().getDriverInstance();
//				
//				d.findElement(By.xpath("//a[contains(text(),'Add')]")).click();
//				trials = trials + " " + "setupform button function.... ";
//			}catch(Exception e){
//				e.printStackTrace();
//			System.out.println("EXCEPTION xpath clicking... 1 ");
//			}
//			
//			try{
//				WebDriver d = Browser.getBrowserInstance().getBrowserInstance().getDriverInstance();
//				d.findElement(By.xpath("//a[contains(text(),'Add')][2]")).click();
//				trials = trials + " " + "setupform button function.... ";
//			}catch(Exception e1){
//				e1.printStackTrace();
//			System.out.println("EXCEPTION xpath clicking... 2 ");
//			}
//			
//			try{
//				WebElement wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
//				for(WebElement w : ElementParser.accessParser().getListOfElements("a", wb1)){
//					if(w.getAttribute("class")!=null && w.isDisplayed() )
//					{
//					System.out.println("Inside new loop for tag >" + w.getTagName() + " value >" +w.getText() );
//					if(w.getAttribute("class").equals("setupformButton"))
//						System.out.println("Clicking... ");
//						w.click();
//						break;
//					}
//				}
//				
//			}catch(Exception e2){
//				e2.printStackTrace();
//				System.out.println(trials);
//			}
//			 
//			 //clicking on add button
//			 try{
//							 WebElement wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
//								for(WebElement tun : ElementParser.accessParser().getListOfChildElements(wb1)){
//									System.out.println(tun.getTagName());
//									System.out.println(tun.getText());
//									System.out.println("isDisplayed : "+tun.isDisplayed());
//									System.out.println("isEnabled : "+tun.isEnabled());
//									if(tun.getAttribute("class") != null){
//										System.out.println(tun.getAttribute("class"));
//									}
//									if(tun.getAttribute("class") != null && (tun.getAttribute("class").equals("dijitDialog dlgMsgBox dlgMsgBoxFocused dijitFocused") || 
//											tun.getAttribute("class").equals("dijitDialog dlgMsgBox") || tun.getAttribute("class").equals("dijitDialog dlgMsgBox dlgMsgBoxHover dijitHover dlgMsgBoxFocused dlgMsgBoxHoverFocused dijitHoverFocused dijitFocused"))){
//										System.out.println(" Size : " + ElementParser.accessParser().getListOfElements("input", tun).size());
//										System.out.println(" Size : " + ElementParser.accessParser().getListOfElements("a", tun).size());
//										for(WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)){
//											System.out.println(" tag : " + elem.getTagName());
//											System.out.println(" text : " + elem.getText());
//											if(elem.getText().equals("Add") && elem.getTagName().equals("a") && elem.isDisplayed()){
//												elem.click();
//												System.out.println("Clicked on the add button from tundra method.");
//												break;
//											}
//										}
//									}
//								}
//		
//			 }catch(Exception e3)
//			 {
//				 System.out.println("Exception in tundra method ");
//			 }
//		
//		}
//			
		
		
		//Clicking on the add button
		
//		WebElement wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
//		for(WebElement tun : ElementParser.accessParser().getListOfChildElements(wb1)){
//			System.out.println(tun.getTagName());
//			System.out.println(tun.getText());
//			System.out.println("isDisplayed : "+tun.isDisplayed());
//			System.out.println("isEnabled : "+tun.isEnabled());
//			if(tun.getAttribute("class") != null && (tun.getAttribute("class").equals("dijitDialog dlgMsgBox dlgMsgBoxFocused dijitFocused") || 
//					tun.getAttribute("class").equals("dijitDialog dlgMsgBox dlgMsgBoxHover dijitHover dlgMsgBoxFocused dlgMsgBoxHoverFocused dijitHoverFocused dijitFocused"))){
//				System.out.println(" Size : " + ElementParser.accessParser().getListOfElements("input", tun).size());
//				System.out.println(" Size : " + ElementParser.accessParser().getListOfElements("a", tun).size());
//				for(WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)){
//					System.out.println(" tag : " + elem.getTagName());
//					System.out.println(" text : " + elem.getText());
//					if(elem.getText().equals("Add") && elem.getTagName().equals("a")){
//						elem.click();
//						System.out.println("Clicked on the add button.");
//						break;
//					}
//					
//				}
//				
//			}
//			
//			
//		}
		
		
		
		/*** old clicking logic
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (Name.getText().equalsIgnoreCase("Add")) {
				JavascriptExecutor jse = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
				jse.executeScript("arguments[0].click();", Name);
				WebUtility.accessWebUtility().clickElement(Name);
				Name.click();
				TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicked on the Add button on popup for adding word to list. ",
						1, "EQ", 1, 1);
				break;
			}
		}
		*/
		//click on done button 
//		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
//		wb = elementparser1.getElementObj();
//		for (WebElement Name : ElementParser.accessParser().getListOfElements("div", wb)) {
//			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("done")) {
//				WebUtility.accessWebUtility().clickElement(Name);
//				break;
//			}
//		}
		
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1)){
			return;
		}
		
		WebUtility.accessWebUtility().selectFormButton(null, "Done");
		
	}
	
	/**
	 * 
	 * @param wordlistname : name of existing word list in which word needs to be added
	 * @param option : option can be 'usingfile' or 'astext'
	 * @param text_or_path : text or file path as per the option selected
	 * @param delimiter : how to separate words using delimiter as Comma(,),whitespace( ), Semi-colon(;) and Colon(:)
	 * 
	 * Usage: Used to add custom word to wordList by both the ways (astext or usingfile) alongwith the use of delimiter used in text or file.
	 * sample call to this method is as follows: Testplan.accessTestplan().addWordsToWordList("Seven dirty words", "astext", "Interra Systems;Noida", ";"); 
	 */
	public void addWordsToWordList(String wordlistname, String option, String text_or_path, String delimiter) {
		TLM.accessTLM().addReport("[REPORT | addWordsToWordList] : Execute Method for Add Words to Selected Word List", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		Browser.getBrowserInstance().delay(3);
		for (WebElement Name : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (Name.getText().equals(wordlistname)) {
				TLM.accessTLM().addReport("[REPORT | addWordsToWordList] : Clicked on Selected Word List .", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Name), 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);
		// Click on Edit Button
		for (WebElement Name : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj())) {
			if (Name.getAttribute("data-dojo-attach-point") != null
					&& Name.getAttribute("data-dojo-attach-point").equals("edit")) {
				TLM.accessTLM().addReport("[REPORT | Testplan] : Clicked on EDIT Button .", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Name), 1);
				break;
			}
		}
		// Click on Add button
		Browser.getBrowserInstance().delay(2);
		for (WebElement Name : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj())) {
			if (Name.getAttribute("data-dojo-attach-point") != null
					&& Name.getAttribute("data-dojo-attach-point").equals("add")) {
				TLM.accessTLM().addReport("[REPORT | Testplan] : Clicked on ADD Button .", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Name), 1);
				break;
			}
		}

		// actions in popup
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement Name : ElementParser.accessParser().getListOfElements("select", popup)) {
			if (Name.getAttribute("data-dojo-attach-point") != null
					&& Name.getAttribute("data-dojo-attach-point").equals("delimiter")) {
				TLM.accessTLM().addReport("[REPORT | Testplan] : Selected the delimiter value from Dropdown on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().selectOption(Name, delimiter), 1);
				break;
			}
		}
		// Selecting the options : 'astext' or 'usingfile'
		if (option.equalsIgnoreCase("astext")) {
			for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
				if (Name.getAttribute("data-dojo-attach-point") != null
						&& Name.getAttribute("data-dojo-attach-point").equals("wordText")) {
					Name.clear();
					TLM.accessTLM().addReport("[REPORT | Testplan] : Clicked on Text box for sending the text .", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(Name), 1);
					Name.sendKeys(text_or_path);
					break;
				}
			}

			// Clicking on add button
			popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
				if (Name.getText().equalsIgnoreCase("Add")) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testplan ] : Clicked on the Add button on popup for adding word to list. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(Name), 1);
					break;
				}
			}

		} else if (option.equalsIgnoreCase("usingfile")) {
			TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Option using file selected. ", 1);
			for (WebElement tun : ElementParser.accessParser().getListOfChildElements(
					ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj())) {
				if (tun.getAttribute("class") != null && tun.getAttribute("class").contains("dijitDialog dlgMsgBox")) {
					for (WebElement elem : ElementParser.accessParser().getListOfElements("input", tun)) {
						if (elem.getAttribute("data-dojo-attach-point") != null
								&& elem.getAttribute("data-dojo-attach-point").equals("fileRadio")
								&& elem.isDisplayed()) {
							TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicked on the radio button. ", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem), 1);
							break;
						}
					}
					for (WebElement Name : ElementParser.accessParser().getListOfElements("input", tun)) {
						if (Name.getAttribute("type") != null && Name.getAttribute("type").equals("file")) {
							Name.sendKeys(text_or_path);
							TLM.accessTLM().addReport("Send Keys for File Location", 1);
							break;
						}
					}
					for (WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)) {
						if (elem.getText().equals("Add")) {
							TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicked on the add button. ", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem), 1);
							break;
						}
					}
				}
			}

		}
		// click on done button
		for (WebElement Name : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj())) {
			if (Name.getAttribute("data-dojo-attach-point") != null
					&& Name.getAttribute("data-dojo-attach-point").equals("done")) {
				TLM.accessTLM().addReport("[REPORT |Testplan ]: Clicked on Done Button ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Name), 1);
				break;
			}
		}

	}
	
	public void removeWordFromWordList(String wordlistname, String wordtoremove){

		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals(wordlistname)) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(2);
		
		 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		 wb = elementparser1.getElementObj();
		 SettingName.clear();
		 SettingName = ElementParser.accessParser().getListOfElements("button", wb);
		 //Click on Edit Button
			for (WebElement Name : SettingName) {
				if (Name.getAttribute("data-dojo-attach-point") != null && Name.getAttribute("data-dojo-attach-point").equals("edit")) {
					WebUtility.accessWebUtility().clickElement(Name);
					break;
				}
			}
		
		//click on del icon corresponding to label 
			WebElement master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
			for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
				if(we.getAttribute("class")!= null && we.getAttribute("word")!= null && we.getAttribute("class").equals("delIcon") && we.getAttribute("word").equals(wordtoremove)){
					WebUtility.accessWebUtility().clickElement(we);
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on cross to remove word from wordlist ", 1, "EQ", 1, 1);
					break;
				}
			}
		//clicking on done button
			elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
			wb = elementparser1.getElementObj();
			for (WebElement Name : ElementParser.accessParser().getListOfElements("div", wb)) {
				if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("done")) {
					WebUtility.accessWebUtility().clickElement(Name);
					break;
				}
			}
						
	}
	
	public void addWordList(String lname){

		Browser.getBrowserInstance().delay(3);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		Navigator.navigateTo("Word Lists");
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("div", wb);
		for (WebElement Name : SettingName) {
			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
				Name.click();
				break;
			}
		}
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (Name.getAttribute("name")!=null && Name.getAttribute("name").equals("name")) {
				Name.clear();
				WebUtility.accessWebUtility().clickElement(Name);
				Name.sendKeys(lname);
				break;
			}
		}
		
		for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (Name.getText().equalsIgnoreCase("Add")) {
				Name.click();
				TLM.accessTLM().addReport(" [ REPORT | Testplan API ] : Clicked on the Add button on popup for word list addition ",
						1, "EQ", 1, 1);
				break;
			}
		}

	}
	
	public void publishWordList(){
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("div", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText()!=null && Name.getText().equals("Publish")) {
				Name.click();
				TLM.accessTLM().addReport(" [ REPORT | Testplan API ] : Clicked on the Publish button for word lists ",1);
				break;
			}
		}
	}
	
	public void selectFeaturesLogAndCheckforMultipleFeatures(HashMap<String, ArrayList<String>> map){
		Browser.getBrowserInstance().delay(2);
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		int length = 0;
//		for(String key : map.keySet()){
		for(WebElement  feature: ElementParser.accessParser().getListOfElements("tr",fe )){
			if(map.keySet().contains(feature.getText().replace("---", "").trim())){
				length += 1;
				/**  Work on feature log. **/
				if(map.get(feature.getText().replace("---", "").trim()).contains("Log")){
					for(WebElement tab : ElementParser.accessParser().getListOfElements("input",feature)){
						if(tab.isSelected()){
							tab.click();
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
									+ feature + " Log option.",1,"EQ",
									WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
							break;
							} else {
								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
										+ feature + " Log option.",1,"EQ",
										WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
								break;
								}
						}
					}
				if(map.get(feature.getText().replace("---", "").trim()).contains("Check")){
					if(feature.getText().contains("---")){
						if(ElementParser.accessParser().getListOfElements("input",feature).get(0).getAttribute("data-checkboxname") != null){
							if(ElementParser.accessParser().getListOfElements("input",feature).get(0).isSelected()){
								ElementParser.accessParser().getListOfElements("input",feature).get(0).click();
								if(this.objBrowser.isAPIStepMarkPresent(1)) {
						            return;
						        } 
								
								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
										+ feature + " Check option.",1,"EQ",
										WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(0)) == 1 ? 1 : 0, 1);
								
								} else {
									TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
											+ feature + " Check option.",1,"EQ",
											WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(0)) == 1 ? 1 : 0, 1);
									
									}
					}
						
					} else{
						if(ElementParser.accessParser().getListOfElements("input",feature).get(1).getAttribute("data-checkboxname") != null){
							if(ElementParser.accessParser().getListOfElements("input",feature).get(1).isSelected()){
								ElementParser.accessParser().getListOfElements("input",feature).get(1).click();
								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
										+ feature + " Check option.",1,"EQ",
										WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(1)) == 1 ? 1 : 0, 1);
								
								} else {
									TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on "
											+ feature + " Check option.",1,"EQ",
											WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getListOfElements("input",feature).get(1)) == 1 ? 1 : 0, 1);
									
									}
					}
						
					}
						
					}
				}
			if(length == map.keySet().size()){
				break;
			}
		}
//		}
	}

	
	public void selectTagsfromTagsBar(HashMap<String,ArrayList<String>>tagsToselect,int num ){

		/*********************************************************************************
		 ** This API is used to select multiple tags from the tag management bar
		 *
		 *Parameters: HashMap<String,ArrayList<String>>tagsToselect=new HashMap<String,ArrayList<String>>();
		 *           ArrayList<String>>subtags= new ArrayList<String>();
		 *            tagstoselect.put("Audio Track", subtags);
		 *               subtags.add("2");
		 *                subtags.add("6");
		 *            int num= 0 or 1
		 *   Calling: Testplan.accessTestplan().selectTagsfromTagsBar(tagstoselect, 0);

		 * Use num as 0 to work on testplan page tags ; as 1 to work on tags  while scheduling/alert/smartfolder
		 ************************************************************************************/
		if (num == 0)
			this.objArchive  = new Archive("TESTPLANPAGE_TAGS");
		else
			this.objArchive  = new Archive("SCHEDULE_FILTERTAG");
		Boolean res;
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.keyDown(Keys.LEFT_CONTROL);

		for (String feature : tagsToselect.keySet()) {
			int flag=0;
			WebElement eleouter=null;
			try
			{
				String xpath  = this.objArchive.getXPath();
				if(tagsToselect.get(feature).size() == 0){
					if(objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).isDisplayed() ==false)
					{
						flag=1;
						objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//img[@data-dojo-attach-point='rightIcon']")).click();
					}
					//this.find_LightRight_Arrow(elem,num);
					//objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).click();
					eleouter=objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']"));
					TLM.accessTLM()    .addReport("[ Report | ALB ]: Clicked on tag "+ feature, 1, "EQ",WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1: 0,1);
					if(flag==1)
					{
						objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//img[@data-dojo-attach-point='leftIcon']")).click();
						flag=0;
					}
				}

				else{
					if(objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).isDisplayed() ==false)
					{
						objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//img[@data-dojo-attach-point='rightIcon']")).click();
						flag=1;
					}
					objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).click();
					objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).click();

					for(String subtag : tagsToselect.get(feature)){
						WebElement ele= null;
						try
						{

							ele=objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text()='"+ feature +"')]//following-sibling::div//span[text()='" + subtag +"']"));
							TLM.accessTLM()    .addReport("[ Report | ALB ]: Clicked on tag "+ subtag, 1, "EQ",WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1: 0,1);
						}

						catch(Exception ex) {
							TLM.accessTLM().addReport("Report|ALB] : Subtag not found"+subtag, 0);
							//    }
						}
					}
					if(flag==1)
					{
						objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//img[@data-dojo-attach-point='leftIcon']")).click();
						flag=0;
					}
				}
			}
			catch(Exception e) {
				TLM.accessTLM().addReport("Report|ALB] : Tag not found"+feature, 0);
			}
		}
		actions.keyUp(Keys.LEFT_CONTROL);

}
	
	
	
	
	
	
//    public void selectTagsfromTagsBar(HashMap<String,ArrayList<String>>tagsToselect,int num )
//		/*********************************************************************************
//		 ** This API is used to select multiple tags from the tag management bar
//		 *
//		 *Parameters: HashMap<String,ArrayList<String>>tagsToselect=new HashMap<String,ArrayList<String>>(); 
//		 *           ArrayList<String>>subtags= new ArrayList<String>();
//		 *            tagstoselect.put("Audio Track", subtags);
//		 *               subtags.add("2");
//		 *            	subtags.add("6");
//		 *            int num= 0 or 1
//		 *   Calling:  Testplan.accessTestplan().selectTagsfromTagsBar(tagstoselect, 0);
//
//		 * Use num as 0 to work on testplan page tags ; as 1 to work on tags  while scheduling
//		 ************************************************************************************/
//	{
//		ArrayList<String> l1 = new ArrayList<String>();
//		WebElement elem = null;
//		int flag = 0;
//		
//		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
//		actions.keyDown(Keys.LEFT_CONTROL);
//		
//		for (String feature : tagsToselect.keySet()) {
//
//			if (num == 0) {
//				this.objArchive  = new Archive("TESTPLANPAGE_TAGS");
////				elem = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
//			} 
//			else {
//				this.objArchive  = new Archive("SCHEDULE_FILTERTAG");
////				elem = ElementParser.accessParser().processElementAsForm("SCHEDULE_FILTERTAG").getElementObj();
//			}
//			
//			String xpath  = this.objArchive.getXPath();
//			if(tagsToselect.get(feature).size() == 0){
//				objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).click();
//			} else{
//				objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).click();
//				objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text())='" + feature + "']")).click();
//				for(String subtag : tagsToselect.get(feature)){
//					objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[normalize-space(text()='"+ feature +"')]//following-sibling::div//span[text()='" + subtag +"']")).click(); 
//					}
//			}
//		}
//		actions.keyUp(Keys.LEFT_CONTROL);
//			//div[@data-dojo-attach-point='taglisting']//span[contains(text(),'NTSC')]
////			try
////			{
////				loop: for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
////					if (eleinner.getText().equals(feature)) {
////						//	System.out.println("inner text > "  + eleinner.getAttribute("innerText"));
////					
////				//	System.out.println("Eleinner > "  + eleinner.getText());
////				//	if (eleinner.getAttribute("innerText")!= null && eleinner.getAttribute("innerText").equals(feature)) {
////						flag++;
////					//	TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] : Tag " + feature + " found from page ", 1,"EQ",flag,1);
////						l1 = tagsToselect.get(feature); // Get list of subtags under  a tag
////						if (l1.isEmpty()) {                                          
////							TLM.accessTLM().addReport("[ Report | ALB ]: Clicked on tag :" + feature, 1, "EQ",
////									WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
////							break;
////						} else {
////							try {
////								Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
////								actions.moveToElement(eleinner).perform();
////								actions.keyDown(Keys.LEFT_CONTROL);
////								for (WebElement wbchild : ElementParser.accessParser()
////										.getListOfFollowingSiblingElements(eleinner)) {
////
////									for (WebElement elemchild : ElementParser.accessParser().getListOfElements("span",
////											wbchild)) {
////										if (l1.toString().contains(elemchild.getText().trim())) {
////											TLM.accessTLM()	.addReport("[ Report | ALB ]: Clicked on tag "+ elemchild.getText(), 1, "EQ",
////													WebUtility.accessWebUtility().clickElement(elemchild) == 1 ? 1 : 0, 1);
////											l1.remove(elemchild.getText());
////										}
////										if (l1.size() == 0)
////											break loop;
////									}
////									TLM.accessTLM().addReport("[ Report | ALB ]: Subtag not found" + l1.toString(), 1, "EQ",
////											l1.size(), 0);
////								}
////								l1.clear();
////								actions.keyUp(Keys.LEFT_CONTROL);
////							} catch (Exception ex) {
////								TLM.accessTLM().addReport("Report:" + ex.toString(), 1, "EQ", 0, 1);
////							}
////						}
////					}
////				}
////			}
////			catch(Exception e) {
////				WebElement new_popup=	this.find_LightRight_Arrow(elem,num);
////
////				outer: for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span",new_popup)) {
////					if (eleinner.getAttribute("innerText")!= null && eleinner.getAttribute("innerText").equals(feature) && eleinner.isDisplayed()) {
////
////						TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] : Tag " + feature + " found from page  ..", 1);
////						flag++;
////						l1 = tagsToselect.get(feature); // Get list of subtags under  a tag
////						if (tagsToselect.get(feature).isEmpty()) {
////								TLM.accessTLM().addReport("[ Report | ALB ]: Clicked on tag :" + feature, 1, "EQ",
////									WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
////							break;
////						} else {
////							try {
////								Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
////								actions.moveToElement(eleinner).perform();
////								actions.keyDown(Keys.LEFT_CONTROL);
////								for (WebElement wbchild : ElementParser.accessParser().getListOfFollowingSiblingElements(eleinner)) {
////
////									for (WebElement elemchild : ElementParser.accessParser().getListOfElements("span",wbchild)) {
////										if (l1.toString().contains(elemchild.getText().trim())) {
////											TLM.accessTLM().addReport("[ Report | ALB ]: Clicked on tag "+ elemchild.getText(), 1, "EQ",
////													WebUtility.accessWebUtility().clickElement(elemchild) == 1 ? 1 : 0, 1);
////											l1.remove(elemchild.getText());
////										}
////										if (l1.size() == 0)
////											break outer;
////									}
////									TLM.accessTLM().addReport("[ Report | ALB ]: Subtag not found" + l1.toString(), 1, "EQ",
////											l1.size(), 0);
////								}
////								TLM.accessTLM().addReport("[ Report | ALB ] : All tags found", 1, "EQ", l1.size(), 0);
////								l1.clear();
////								actions.keyUp(Keys.LEFT_CONTROL);
////							} catch (Exception e1) {
////								TLM.accessTLM().addReport("Report:" + e1.toString(), 1, "EQ", 0, 1);
////							}
////						}
////						TLM.accessTLM().addReport("[ Report | ALB ]: Tag found:" + feature, 1, "EQ", flag, 1);
////						//Home.accessHome().ClickOnLogOutDropDown();
////						flag = 0;
////					}
////
////
////				}
////			}
//		//	Home.accessHome().ClickOnLogOutDropDown();
//
//		
//	}
	public WebElement find_LightRight_Arrow (WebElement popup,int num)
	{
		for(WebElement image : ElementParser.accessParser().getListOfElements("img", popup))
		{
			if(image.getAttribute("src").contains("LightRight.png"))
			{
				TLM.accessTLM().addReport("Report|ALB]: Clicked on image to view more tags", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(image) ==1 ? 1:0 , 1);
				break;
			}
		}
		if(num==1)
		{
			WebElement elem = ElementParser.accessParser().processElementAsForm("SCHEDULE_FILTERTAG").getElementObj();
			return elem;

		}
		else
		{
			WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
			return elem;	
		}
	}
		
	public int TagExist(String testplan) {
		/********************************************************************************************
		* This API is used to check tooltip icon for a testplan and get its tooltip mesage *
		* 
		* Parameter:  String testplan="MP4 TestPlan"
		* 
		* Calling: String msg= Testplan.accessTestplan().hoveroverTag(testplan);
		* 
		********************************************************************************************/
			this.gotoTestplanPage();
			
			int tagExist = 0;
			try {
				WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+testplan+"']//following::span[@class='tagimg'][1]"));
				if(el.isDisplayed()) {
					tagExist = 1;
				}
				else {
					tagExist = 0;
				}
				return tagExist;
			}catch(Exception e) {
				System.out.println("Exception TAG NOT AVAILABLE");
				return tagExist;
			}
	}
	public String hoveroverTag(String testplan) {
	/********************************************************************************************
	* This API is used to check tooltip icon for a testplan and get its tooltip mesage *
	* 
	* Parameter:  String testplan="MP4 TestPlan"
	* 
	* Calling: String msg= Testplan.accessTestplan().hoveroverTag(testplan);
	* 
	********************************************************************************************/
		this.gotoTestplanPage();
		String tooltip = null;
		
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+testplan+"']//following::span[@class='tagimg'][1]"));
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(el).perform();
		tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
//		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		

//			outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", wbj)) {
//				for (WebElement eleid : ElementParser.accessParser().getListOfElements("a", elename)) {
//					if (eleid.getText().trim().equals(testplan)) {
//						JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
//						exc.executeScript("arguments[0].scrollIntoView();", eleid);
//
//						for (WebElement inner : ElementParser.accessParser().getListOfElements("img", elename)) {
//							if (inner.getAttribute("src") != null && inner.getAttribute("src").contains("tags")) {
//     							Browser.getBrowserInstance().delay(3);
//								TLM.accessTLM().addReport("Report|ALB]: Tag icon found", 1, "EQ", 1, 1);
//								Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
//								actions.moveToElement(inner).perform();
//								Browser.getBrowserInstance().delay(3);
//								tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
//								break outer;
//							} else {
//								tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(false);
//								break outer;
//							}
//						}
//					}
//				}
//			}
              if(tooltip.equals("null"))
              {
            	  System.out.println("if");
            	  return "Testplan not found";            	  
              }
              else {
            	  System.out.println("else");
              }
            	  
			
			return tooltip;

		}
    
    public void editTagsusingicon(String testplan)
    {
    	/******************************************************************
    	* This API is used to click tooltip icon for a testplan to view its tags *
    	* 
    	* Parameter:  String testplan="MP4 TestPlan"
    	* 
    	* Calling: String msg= Testplan.accessTestplan().editTagusingicon(testplan);
    	********************************************************************************/
    	this.gotoTestplanPage();
    	
    	
    	WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+testplan+"']//following::span[@class='tagimg'][1]"));
    	TLM.accessTLM().addReport("Report|ALB}: Clicked on tag icon",1,"EQ",WebUtility.accessWebUtility().clickElement(el) == 1 ? 1:0,1);
//    	WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
//    	outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", wbj)) {
//			for (WebElement eleid : ElementParser.accessParser().getListOfElements("a", elename)) {
//				if (eleid.getText().trim().equals(testplan)) {
//					for (WebElement inner : ElementParser.accessParser().getListOfElements("img", elename)) {
//						if (inner.getAttribute("src") != null && inner.getAttribute("src").contains("tags")) {
//							JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
//							exc.executeScript("arguments[0].scrollIntoView();", inner);
//							Browser.getBrowserInstance().delay(3);
//							TLM.accessTLM().addReport("Report|ALB]: Tag icon found", 1, "EQ", 1, 1);
//							WebElement eleparent=ElementParser.accessParser().getParentElement(inner);
//							TLM.accessTLM().addReport("Report|ALB}: Clicked on tag icon",1,"EQ",WebUtility.accessWebUtility().clickElement(eleparent) == 1 ? 1:0,1);
//							break outer;
//						}
//						else
//							TLM.accessTLM().addReport("Report|ALB]: Tag icon not found", 1, "EQ", 1, 1);
//					}
//				}
//			}
//    	}					
    }

	
	public void editTags(LinkedHashMap<String,String> data)
	/** This API is used to edit the tags related to testplans
	 * *Usage: Pass the key of LinkedHashmap as Name of Outertag to work on any outer tag;
	 *        or outertag@innertag to work on a subtag.   
	 *        	 *        Pass Value as "Add" or "Remove" to enable/disable a tag
	 *        
	 * Parameter:      LinkedHashMap<String, String> Mp4tag = new LinkedHashMap<String, String>();
	 *                	Mp4tag.put("Audio Track@6", "Add");
	 *                	Mp4tag.put("Format", "Add");  
     * 	            Mp4tag.put("Resolution@720*512","Remove")  
     *  
	 *	Calling:      Testplan.accessTestplan().editTags(Mp4tag);                   
	 */
	{
		int ctr = 0;
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Browser.getBrowserInstance().delay(4);
		List<WebElement> tagcollection = ElementParser.accessParser().getListOfElements("tr", webelementpop);
		tagcollection.remove(0);
		int inner = 0;
		for (String s : data.keySet()) {
			inner = 0;
			loop: for (WebElement element : tagcollection) {
				if (inner == 1) {
					break;
				}
				if (s.equals(element.getText().trim())) {
					TLM.accessTLM().addReport("[ Report |ALB ]: Tag found:" + s, 1, "EQ", 1, 1);
					ctr++;
					if (data.get(s).equals("Add")) {
						for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", element)) {
							if (el2.getAttribute("class") != null
									&& el2.getAttribute("class").contains("addIcon inactive")) {
								TLM.accessTLM().addReport("Clicking done on Add icon" + element.getText() + " tag", 1,
										"EQ", WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
								break loop;
							}
						}
					} else if (data.get(s).equals("Remove")) {

						for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", element)) {
							if (el2.getAttribute("class") != null
									&& el2.getAttribute("class").contains("removeIcon inactive")) {
								TLM.accessTLM().addReport("Clicking done on Remove icon" + element.getText() + "tag", 1,
										"EQ", WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
								break loop;
							}
						}
					}
				}

				else if (s.contains(element.getText().trim())) {
					element.click();
					Browser.getBrowserInstance().delay(4);
					WebElement ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
					HashMap<String, String> data_new = new HashMap<String, String>();

					ArrayList<String> l2 = new ArrayList<String>();
					for (String s2 : data.keySet()) {
						if (s2.contains(element.getText().trim()) && s2.contains("@")) {
							String[] temp = s2.split("@");
							for (String str : temp)
								l2.add(str);
							data_new.put(l2.get(1), data.get(s2));
							l2.clear();
						}

					}
					if (data_new.size() > 0) {
						int flag = 0;
						Browser.getBrowserInstance().delay(2);
						for (String text : data_new.keySet()) {
							outer3: for (WebElement el : ElementParser.accessParser().getListOfElements("tr", ele)) {
								if (el.getText().trim().equals(text)) { // Inner1
									ctr++; // 1more element of data map found
									flag = 1;
									for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", el)) { // Add disable for inner tags
										if (el2.getAttribute("class") != null
												&& el2.getAttribute("class").contains("addIcon ") && el2.isDisplayed()
												&& data_new.get(text).equals("Add")) {
											Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
											actions.moveToElement(el2).perform();
											TLM.accessTLM()
											.addReport("Report|ALB]: Clicked on enable for  :"
													+ text, 1, "EQ",
													WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);

											break outer3;
										}

										else if (el2.getAttribute("class") != null
												&& el2.getAttribute("class").contains("removeIcon ")
												&& el2.isDisplayed() && data_new.get(text).equals("Remove")) {
											Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
											actions.moveToElement(el2).perform();
											TLM.accessTLM().addReport("[ Report| ALB ]: Clicked on disable for  :"+ text, 1, "EQ", WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
											break outer3;
										}
									} 
								} 
							} 
						TLM.accessTLM().addReport("[ Report | ALB ]: Tag found:" + text, 1, "EQ", flag, 1);
						flag = 0;
						inner = 1;
						}
						data_new.clear(); 
					} 
				} 

			}
		}
	
		// Check all tags are added successfully
		TLM.accessTLM().addReport("[ Report | ALB ]: All tags found  :", 1, "EQ", ctr, data.size());
		// }

		// Save the settings
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (eleminner.getAttribute("type") != null && eleminner.getAttribute("type").equals("button")
					&& eleminner.isDisplayed() && eleminner.getAttribute("value") != null
					&& eleminner.getAttribute("value").trim().equals("Apply")) {
				TLM.accessTLM().addReport("Clicking done on Apply tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
	}

	
	public void selectLanguage(String lang)
	{
		WebElement wb =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[@class='AudioTrackLayoutGroup']//div[text()='Unspecified']"));
		
		WebUtility.accessWebUtility().clickElement(wb);
		
		//click and verify languages...
		
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup("Specify languages");
		
		for(WebElement cb : ElementParser.accessParser().getListOfElements("input", wb))
		{
			if(cb.getAttribute("value")!= null && cb.getAttribute("role")!=null)
				if(cb.getAttribute("value").equals(lang) && cb.getAttribute("role").equals("checkbox"))
					WebUtility.accessWebUtility().clickElement(cb);
		}
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			try{
			if(elem.getText().equals("Save")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
				}
			}catch(Exception e)
			{
				System.out.println("Exception caught"  + e.getMessage());
			}
		}
	}
	
	//initial language to be clicked in first param, languages to be selectedc by clicking in 2ned parameter
	
	public void selectLanguages(String initial,ArrayList<String> lang)
	{
		WebElement wb =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[@class='AudioTrackLayoutGroup']//div[text()='"+ initial +"']"));
		
		WebUtility.accessWebUtility().clickElement(wb);
		
		//click and verify languages...
		
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup("Specify languages");
		for(String l : lang)
		{for(WebElement cb : ElementParser.accessParser().getListOfElements("input", wb))
		{
			if(cb.getAttribute("value")!= null && cb.getAttribute("role")!=null)
				if(cb.getAttribute("value").equals(l) && cb.getAttribute("role").equals("checkbox"))
					WebUtility.accessWebUtility().clickElement(cb);
		}
	}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			try{
			if(elem.getText().equals("Save")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
				}
			}catch(Exception e)
			{
				System.out.println("Exception caught"  + e.getMessage());
			}
		}
	}
	
	
	//method to compare two test plans, switches window, returns parent window so that after comparision it can be switched back.
	public String compareTestPlans(String tp_1, String tp_2) 
	{	TestplanNew.accessTestplanNew().closeOtherTabs();
		
		Testplan.accessTestplan().gotoTestplanPage();
        ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement sec = sectionparser.getElementObj();
//		WebUtility.accessWebUtility().editFormElementForLabel(sec, tp_1, "CheckBox", "ON", "Backward");
//		WebUtility.accessWebUtility().editFormElementForLabel(sec, tp_2, "CheckBox", "ON", "Backward");

		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().clickOnColumnBeforeTestplan(tp_1);
		TestplanNew.accessTestplanNew().clickOnColumnBeforeTestplan(tp_2);
		
    	String previous =  Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
    	
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		sec = tabparser.getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", sec)) {
			if (elem.getText().equals("Compare")) {
				TLM.accessTLM().addReport(" [ REPORT | Testplan  ] : Clicked on Compare button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		for (String winHandle :  Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			 Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
		return previous;
	}
	
	public void closeTestPlanComparisionReport(String windowhandle)
	{
		Browser.getBrowserInstance().getDriverInstance().close();
		// Switch back to original browser (first window)
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(windowhandle);
	}

	/****************
	 * Clicks on the LOG or CHECK tab in third pane of test plan.
	 * @param tab name of the tab i.e. LOG or CHECK
	 * @return 1 pass, 0 fail
	 */
	public int ClickOnLogOrCheckTab(String tab)
	{
		String Xpath = "//span[text()='"+tab+"' and @class='tabLabel']";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return WebUtilityNew.accessWebUtilityNew().clickElement(elem);
	}
	
	/***********************************************************************************************
	 * API to work on restriction pane ( Using new xpath method)
	 ***********************************************************************************************/
	public void editRestrictionPanewithLabel(String Label, String Type, String Value, int index){
		TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : This API takes user to work on restriction pane.", 1);
		Browser.getBrowserInstance().delay(2);
		String Xpath = null;
		WebElement elem = null;
		if(Type.equalsIgnoreCase("dropdown")){
			try{
				Xpath = "//div[@class='sectionViewPane']//span[normalize-space(text())='"+Label+"']//"
						+ "ancestor::tr[@class='even']//descendant::span[normalize-space(@class) = "
						+ "'dijitReset dijitInline dijitSelectLabel dijitValidationTextBoxLabel customFormSelectLabel']["+index+"]";
				elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Click on [" + Value + "] dropdwon.", 1, "EQ", 
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				/*** Dropdown. ***/
				ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				for (WebElement elem1 : ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj())) {
					if (elem1.getText().trim().equals(Value)) {
						TLM.accessTLM().addReport(" [ REPORT | TestplanAPI ] :ALB [Testplan::editRestrictionPanewithLabel] : Select value [" + Value + "] from dropdwon.",
								1,"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}catch(Exception error){
				TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Error. Reason " + error.toString(), 1);
			}
		}
		/*******************************************************************************************************/
		if(Type.equalsIgnoreCase("textbox")){
			try{
				Xpath = "//div[@class='sectionViewPane']//span[normalize-space(text())='"+Label+"']//"
						+ "ancestor::tr[@class='even']//descendant::input[normalize-space(@class) = "
						+ "'dijitReset dijitInputInner']["+index+"]" ;
				elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Enter [" + Value + "] in textbox.", 1, "EQ", 
						WebUtilityNew.accessWebUtilityNew().setElementText(elem, Value), 1);
			}catch(Exception error){
				TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Error. Reason " + error.toString(), 1);
			}
		}
		/*******************************************************************************************************/
		if(Type.equalsIgnoreCase("checkbox")){
			try{
				Xpath = "//div[@class='sectionViewPane']//span[normalize-space(text())='"+Label+"']//"
						+ "ancestor::tr[@class='even']//descendant::input[@type='checkbox']["+index+"]";
				elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				if(Value.equalsIgnoreCase("off")){
					if( elem.isSelected()){
						TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Select checkbox of [" + Label+ "].", 1, "EQ", 
								WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					}else{
						TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : already selected checkbox of [" + Label+ "].", 1);
					}
				}else{
					if(! elem.isSelected()){
						TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Unselect checkbox of [" + Label+ "].", 1, "EQ", 
								WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					}else{
						TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : already Unselected checkbox of [" + Label+ "].", 1);
					}
				}
				
			}catch(Exception error){
				TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Error. Reason " + error.toString(), 1);
			}
		}
		/*********************************************************************************************************/
		if(Type.equalsIgnoreCase("listbox")){
			try{
				Xpath = "//div[@class='sectionViewPane']//span[normalize-space(text())='"+Label+"']//"
						+ "ancestor::tr[@class='even']//descendant::option[@value='"+Value+"']";
				elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				if(! elem.isSelected()){
					TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Select list of [" + Label+ "].", 1, "EQ", 
							WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				}else{
					TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : already selected listbox of [" + Label+ "].", 1);
				}
			}catch(Exception error){
				TLM.accessTLM().addReport("ALB [Testplan::editRestrictionPanewithLabel] : Error. Reason " + error.toString(), 1);
			}
		}
	}
	
	public void clickOnCheckName(String name){
		try{
			String Xpath = "//div[@class='sectionViewPane']//td[normalize-space(text())='" + name + "']";
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			TLM.accessTLM().addReport("ALB [Testplan::clickOnCheckName] : Click on check [" + name + "].", 1, "EQ", 
					WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
			} catch(Exception error){
				TLM.accessTLM().addReport("ALB [Testplan::clickOnCheckName] : not able to click on check. Reason " + error.toString(), 1);
				}
		}
	
	public void clickOnSubCheckName(String name){
	    try {
	        String Xpath = "//div[@class='sectionViewPane']"
	                     + "//tr[@name and @itemname]"
	                     + "//td[contains(normalize-space(.),'" + name + "')]";

	        WebElement elem = Browser.getBrowserInstance()
	                                 .getDriverInstance()
	                                 .findElement(By.xpath(Xpath));

	        TLM.accessTLM().addReport(
	            "ALB [Testplan::clickOnSubCheckName] : Click on sub-check [" + name + "].",
	            1, "EQ",
	            WebUtilityNew.accessWebUtilityNew().clickElement(elem),
	            1
	        );
	    } 
	    catch(Exception error){
	        TLM.accessTLM().addReport(
	            "ALB [Testplan::clickOnSubCheckName] : Not able to click sub-check. Reason: " + error.toString(),
	            1
	        );
	    }
	}

	
	public void selectFeturesLogAndCheckXpath(HashMap<String, ArrayList<String>> map){
		TLM.accessTLM().addReport("ALB [Testplan::selectFeturesLogAndCheckXpath] : This API takes user to select check or log.", 1);
		Browser.getBrowserInstance().delay(2);
//		name:
//			//div[@class='sectionViewPane']//td[normalize-space(text())='MXF Version']
//
//			log:
//			//div[@class='sectionViewPane']//td[normalize-space(text())='System Item']//ancestor::tr//descendant::div[@class='dijit dijitReset dijitInline logbox dijitCheckBox']
//
//			check :
//			//div[@class='sectionViewPane']//td[normalize-space(text())='System Item TimeCode Discontinuity']//ancestor::tr//descendant::div[@class='dijit dijitReset dijitInline 
//			checkbox dijitCheckBox dijitCheckBoxChecked dijitChecked']
//			//div[@class='sectionViewPane']//td[normalize-space(text())='System Item']//ancestor::tr//descendant::div[@class='dijit dijitReset dijitInline dijitCheckBox checkbox']name:
//			//div[@class='sectionViewPane']//td[normalize-space(text())='MXF Version']
//
//			log:
//			//div[@class='sectionViewPane']//td[normalize-space(text())='System Item']//ancestor::tr//descendant::div[@class='dijit dijitReset dijitInline logbox dijitCheckBox']
//
//			check :
//			//div[@class='sectionViewPane']//td[normalize-space(text())='System Item TimeCode Discontinuity']//ancestor::tr//descendant::div[@class='dijit dijitReset dijitInline 
//			checkbox dijitCheckBox dijitCheckBoxChecked dijitChecked']
//			//div[@class='sectionViewPane']//td[normalize-space(text())='System Item']//ancestor::tr//descendant::div[@class='dijit dijitReset dijitInline dijitCheckBox checkbox']
	}
	
	
	
	public void selectTestplanAction(String testPlanName ,ArrayList<String> array,int flag0,String confirmation) {
		/*
		 ***************************************************************************
	                        Function for Actions in testplan setting tab
	      ArrayList<String> array = new ArrayList<String>();
		  array.add("Enable log for all features");
		  array.add("Disable log for all features");
		  array.add("Enable check for all features");
		  array.add("Disable check for all features");
		  array.add("Send Test Plan PDF");  
	     Testplan.accessTestplan().selectTestplanAction();
		
		Usage : 
	 		ArrayList<String> array = new ArrayList<String>();
			array.add("Enable log for all features");
			Testplan.accessTestplan().selectTestplanAction(TestPlan_Name,array,1,"Cancel");
		 ***************************************************************************************/
		Testplan.accessTestplan().testplanSettingsSection(testPlanName,"Actions",flag0);
		this.objBrowser.objTLM.addReport(" [ API | selectTestplanAction ] : selectTestplanAction API is called sucessfully............ ",1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		//WebUtility.accessWebUtility().editFormElementForLabel(wb,"Enable log for all features","Edit","","Forward");
		for (String element : array){
			elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb = elementparser.getElementObj();
			elemloop: for (WebElement tableElem : ElementParser.accessParser().getListOfElements("a", wb)){
				System.out.println("LINK>" + tableElem.getText());
				if(tableElem.getText().equals(element)){
					WebUtility.accessWebUtility().clickElement(tableElem);
					ElementParser ep = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
					for(WebElement we : ElementParser.accessParser().getListOfElements("input",ep.getElementObj()))
					{
						if(we.getAttribute("value")!= null && we.getAttribute("value").equals(confirmation))
						{
							objWebUtility.accessWebUtility().clickElement(we);
							break elemloop;
						}
					}
				}
			}
		}
	}
	
	/***
	 * This method is used to open any format under supported format in any test plan setting
	 * @param Format
	 * use : Testplan.accessTestplan("Elementary Video Formats");
	 */
	public void Open_Supported_Formats(String Format) {
		
		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
										+ " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		String xpath = "//span[text()='Supported Formats']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		TLM.accessTLM().addReport("Clicking on Supported Formats Tab", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> FormatName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : FormatName) {
//			if (Name.getText().equals("Containers")) {
//				Name.click();
//			}
			if (Name.getText().equals(Format)) {
				Name.click();
				break;
			}
		}
	}
	public void clickonTPCtab(String tab) {
		String xpath = "//span[text()='"+tab+"']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		TLM.accessTLM().addReport("Clickin Test plan Comparision tab "+tab, 1, "EQ", WebUtility.accessWebUtility().clickElement(ele),1);
	}
	
	public void setSupportedFormat(String parenttype , String format) {
		String xpath = "//tr[@parenttype='"+parenttype+"']//input[@name='"+format+"']";
		Browser.getBrowserInstance().delay(4);
		//String xpath = "//tr[@parenttype='QuickTime']//input[@essencename='MPEG4Part2Video']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		SuiteUtility.accessSuiteUtility().setCheckBox(ele,0);
		Browser.getBrowserInstance().delay(4);
		
		}
	//input[@format='video_format' and @name='TARGAVideo']
	public WebElement ContainerSupportedFormatExist1(String parenttype , String essencename) {
		String xpath = "//tr[@parenttype='"+parenttype+"']//input[@essencename='"+essencename+"']";
		Browser.getBrowserInstance().delay(4);
		//String xpath = "//tr[@parenttype='QuickTime']//input[@essencename='MPEG4Part2Video']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		return ele;
			}
	
	public WebElement ElemantarySupportedFormatExist(String format , String name) {
		String xpath = "//input[@format='"+format+"' and @name='"+name+"']";
		Browser.getBrowserInstance().delay(4);
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		return ele;
			}
	

	public void setSupportedFormat_withEssence(String parenttype , String format) {
		Browser.getBrowserInstance().delay(4);
		String xpath = "//tr[@parenttype='"+parenttype+"']//input[@essencename='"+format+"']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		SuiteUtility.accessSuiteUtility().setCheckBox(ele,0);
		Browser.getBrowserInstance().delay(4);
		
		}

	
	public WebElement selectImagePresenceAbsent(String imgPresentAbsent ) {
		
		String xpath = "//div[@data-dojo-attach-point='restrictionPane']//select[@name='"+imgPresentAbsent+"']";
		Browser.getBrowserInstance().delay(4);		
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		return ele;
	}
	
	// actionTitle : Edit, Delete
	public WebElement getCriteriaActionElement(String criteriaName, String actionTitle) {
	    String xpath = "//tr[@criterianame='" + criteriaName + "']//div[@title='" + actionTitle + "']";	       
	    WebElement element = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));	    
	    return element;
	}
	
	
}
