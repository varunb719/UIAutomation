package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VerificationReport {
	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static VerificationReport objVR = null;

	// Class constructor declared here
	private VerificationReport() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static VerificationReport accessVerificationReport() {
		if (objVR == null) {
			synchronized (VerificationReport.class) {
				if (objVR == null) {
					objVR = new VerificationReport();
				}
			}
		}
		return objVR;
	}

	/*************************************************************************
	 * This API use to open Verification Report of a file.
	 ************************************************************************/
	public Map<String, ArrayList<String>> openVRInNewWindow(String filename) {
		/********************************************************************
		 * <This API use to open Verification Report of a file.> Parameter : Filename :
		 * "abc.mxf" Usage : Map<String, ArrayList<String>> data =
		 * VerificationReport.accessVerificationReport().openVRInNewWindow("LEITCH6M");
		 * Returns : Map<String, ArrayList<String>> type "data".
		 ********************************************************************/
		this.objBrowser.objTLM
				.addReport("ALB [VR :: openVRInNewWindow] : This API use to open Verification Report of a file.", 1);

		Map<String, ArrayList<String>> data = new HashMap<String, ArrayList<String>>();
		WebDriver driver = Browser.getBrowserInstance().getDriverInstance();
		ArrayList<String> previousList = new ArrayList<String>();
		String previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		previousList.add(previous);

		ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb = parse.getElementObj();
		int exit = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (elem.getText().trim().equals(filename)) {
				exit = 1;
				WebUtility.accessWebUtility().clickElement(elem);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		if (exit == 0) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : File not present.", 1, "EQ", 0, 1);
			return null;
		}
		ArrayList<String> Windows = new ArrayList<String>(driver.getWindowHandles());

		if (Windows.size() == 1) {
			data.put("previous", previousList);
		} else {
			data.put("previous", previousList);
			data.put("Windows", Windows);

			for (String str : Windows) {
				if (!str.equals(previous)) {
					// this.driver.switchTo().window(str);
					Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
					Browser.getBrowserInstance().delay(2);
					// this.driver.manage().window().maximize();
					Browser.getBrowserInstance().getDriverInstance().manage().window().maximize();
				}
			}

		}

//		this.objBrowser.objTLM.addReport("ALB [VR :: openVRInNewWindow] : This API use to open Verification Report of a file.", 1);
//		String link = null;
//    	ArrayList<String> previousList = new ArrayList<String>();
//    	Map<String, ArrayList<String>> data = new HashMap<String, ArrayList<String>>(); 
//    	WebDriver driver =  Browser.getBrowserInstance().getDriverInstance();
//    	ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
//    	WebElement wb  = parse.getElementObj();
//    	String previous = driver.getWindowHandle();
//    	previousList.add(previous);
//    	int exit = 0;
//    	if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
//    	if(filename.contains("\\") ||filename.contains("/")){
//    	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
//    		if(elem.getText().trim().equals(filename)){
//    			if(elem.getText().trim().equals(filename)){
//    				exit = 1;
//    				link = elem.getAttribute("href");
//    				if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
//    					elem.sendKeys(Keys.chord(Keys.CONTROL, "N"));
//    					}else{
//    						elem.sendKeys(Keys.CONTROL + "n");
//    						}
//    				Browser.getBrowserInstance().delay(2);
//    				break;
//    				}
//    			}
//    		}
//    	}else{
//    		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
//        		if(elem.getText().trim().equals(filename)){
//        			if(elem.getText().trim().equals(filename)){
//        				exit = 1;
//        				link = elem.getAttribute("href");
//        				System.out.println("LONK GOT IS :::::::::: " + link);
//        				if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
//        					elem.sendKeys(Keys.chord(Keys.CONTROL, "N"));
//        					}else{
//        						elem.sendKeys(Keys.CONTROL + "N");
//        						}
//        				Browser.getBrowserInstance().delay(2);
//        				break;
//        				}
//        			}
//        		}
//    		}
//    	}
//    	else{
//    	if(filename.contains("\\") ||filename.contains("/")){
//        	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
//        		if(elem.getText().trim().equals(filename)){
//        			if(elem.getText().trim().equals(filename)){
//        				exit = 1;
//        				link = elem.getAttribute("href");
//        				if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
//        					elem.sendKeys(Keys.chord(Keys.COMMAND, "N"));
//        					}else{
//        						elem.sendKeys(Keys.COMMAND + "n");
//        						}
//        				Browser.getBrowserInstance().delay(2);
//        				break;
//        				}
//        			}
//        		}
//        	}else{
//        		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
//            		if(elem.getText().trim().equals(filename)){
//            			if(elem.getText().trim().equals(filename)){
//            				exit = 1;
//            				link = elem.getAttribute("href");
//            				System.out.println("LONK GOT IS :::::::::: " + link);
//            				if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
//            					elem.sendKeys(Keys.chord(Keys.COMMAND, "N"));
//            					}else{
//            						elem.sendKeys(Keys.COMMAND + "n");
//            						}
//            				Browser.getBrowserInstance().delay(2);
//            				break;
//            				}
//            			}
//            		}
//        		}
//        	}
//    	if(exit == 0){
//    		TLM.accessTLM().addReport("[REPORT | Testcase] : File not present.",1,"EQ",0, 1);
//    		return null;
//    	}
//    	ArrayList<String> Windows = new ArrayList<String>(driver.getWindowHandles());
//    	data.put("previous",previousList );
//    	data.put("Windows",Windows );
//    	for(String str: Windows){
//    		if(!str.equals(previous)){
//    			driver.switchTo().window(str);
//    			driver.get(link);
//    			Browser.getBrowserInstance().delay(2);
//    			}
//    		}
		int flag = 0;
		do {
			int bit = 0;
			try {
				for (WebElement element : ElementParser.accessParser().getListOfElements("div",
						ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
					if (null != element.getAttribute("data-dojo-attach-point")
							&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {

						TLM.accessTLM().addReport(" Report : New VR open successfully...", 1, "EQ", 1, 1);
						bit = 1;
						if (bit == 1) {
							flag = 5;
						} else {
							flag += 1;
							if (flag == 5) {
								TLM.accessTLM().addReport("[REPORT | Testcase] : File not loaded successfully.", 1,
										"EQ", 0, 1);
							}
						}
						Browser.getBrowserInstance().delay(2);
						if (Browser.getBrowserInstance().getBrowserName().contains("chrome")) {
							element.sendKeys(Keys.chord(Keys.CONTROL, "-"));
							element.sendKeys(Keys.chord(Keys.CONTROL, "-"));
						} else {
							element.sendKeys(Keys.CONTROL + "-");
							element.sendKeys(Keys.CONTROL + "-");
						}
						break;
					}
				}
			} catch (Exception e) {
			}
		} while (flag < 5);

		// RestApiCaller.accessRestApiCaller().getListOfAllTask("",null);
		TLM.taskID_REST = null;
		TLM.taskID_REST = RestApiCaller.accessRestApiCaller().getIdOftask(filename, null);
		
		if (TLM.taskID_REST == null ) {
			String ProfileId =  RestApiCaller.accessRestApiCaller().getIDOfProfile(filename, null);
			TLM.taskID_REST = ProfileId;
		
		}
		return data;

//    	else if(master.UI_REST == "REST") {
//    		
//    	}
	}
//	/*************************************************************************
//	 * This API use to open Verification Report of a file. 
//	 ************************************************************************/
//	public Map<String, ArrayList<String>> openVRInNewWindow(String filename){
//		/********************************************************************
//		 * <This API use to open Verification Report of a file.>
//		 * Parameter : Filename : "abc.mxf"
//		 * Usage : Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("LEITCH6M");
//		 * Returns : Map<String, ArrayList<String>> type "data".
//		 ********************************************************************/
//		this.objBrowser.objTLM.addReport("ALB [VR :: openVRInNewWindow] : This API use to open Verification Report of a file.", 1);
//    	String link = null;
//    	ArrayList<String> previousList = new ArrayList<String>();
//    	Map<String, ArrayList<String>> data = new HashMap<String, ArrayList<String>>(); 
//    	WebDriver driver =  Browser.getBrowserInstance().getDriverInstance();
//    	Browser.getBrowserInstance().delay(5);
//		  int fileName = -1;
//		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
//					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
//			  Table objTable = new Table(elem);
//				fileName = objTable.getColIdxOfHeader("File");
//				if (fileName > 0 )
//					break;
//		  }
//    	ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
//    	WebElement wb  = parse.getElementObj();
//    	String previous = driver.getWindowHandle();
//    	previousList.add(previous);
//    	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
////    		Table objTable = new Table(elem); 
//    		for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
//    			System.out.println("The file name is      "+ele.getText());
//    			System.out.println("The element attribute is "+ele.getAttribute("href"));
//    			ele.getTagName();
//    			for(WebElement e:ElementParser.accessParser().getListOfFollowingSiblingElements(ele)){
//    				System.out.println("The tag name is    "+e.getTagName());
//    				System.out.println("The tag name of the attribute is    "+e.getAttribute("href"));
//    			}
//    			
//    		if(ele.getText().equals(filename)){
//    			link = ele.getAttribute("href");
//    			System.out.println("The link is to be      "+link);
//    			if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
//    				elem.sendKeys(Keys.chord(Keys.CONTROL, "N"));
//    			}else{
//    				elem.sendKeys(Keys.CONTROL + "n");
//    				}
//    			Browser.getBrowserInstance().delay(2);
//    			break;
//    			}
//    		}
//    		}
//    	ArrayList<String> Windows = new ArrayList<String>(driver.getWindowHandles());
//    	data.put("previous",previousList );
//    	data.put("Windows",Windows );
//    	for(String str: Windows){
//    		if(!str.equals(previous)){
//    			driver.switchTo().window(str);
//    			driver.get(link);
//    			Browser.getBrowserInstance().delay(2);
//    			}
//    		}
//    	int flag = 0;
//    	do{
//    		int bit = 0 ; 
//    		try{
//    			for (WebElement element:ElementParser.accessParser().getListOfElements(
//    					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
//    				if(null !=element.getAttribute("data-dojo-attach-point") &&
//    						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
//    					TLM.accessTLM().addReport(" Report : opennewVR  VR open successfully...", 1,"EQ",1,1);
//    					Browser.getBrowserInstance().delay(2);
//    					bit = 1;
//    					break;
//    					}
//    				}
//    			if(bit == 1){
//    				flag = 5;
//    				break;
//    			}
//    			}catch(Exception e){}
//    		}while(flag < 5);
//    	return data;
//    	}

	/*************************************************************************
	 * This API use to close Verification Report of a file in new window.
	 ************************************************************************/
	public void closeVRInNewWindow(Map<String, ArrayList<String>> data) {
		/********************************************************************
		 * <This API use to close Verification Report of a file in new window. >
		 * Parameter : "data" get from openVRInNewWindow API. Map<String,
		 * ArrayList<String>> data =
		 * VerificationReport.accessVerificationReport().openVRInNewWindow("LEITCH6M");
		 * Usage :
		 * VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
		 * Returns : Nothing
		 ********************************************************************/
		this.objBrowser.objTLM.addReport(
				"ALB [VR::closeVRInNewWindow]:This API use to close Verification Report of a file in new window.", 1);
		if (!data.containsKey("Windows")) {
			Browser.getBrowserInstance().delay(5);
		} else {
			WebDriver driver = Browser.getBrowserInstance().getDriverInstance();
			String previous = data.get("previous").get(0);
			data.get("Windows").remove(previous);
			driver.switchTo().window(data.get("Windows").get(0));
			driver.close();
			Browser.getBrowserInstance().delay(2);
			driver.switchTo().window(previous);
			Browser.getBrowserInstance().delay(10);
		}

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		try {
			for (WebElement element : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
					Browser.getBrowserInstance().delay(2);
					if (Browser.getBrowserInstance().getBrowserName().contains("chrome")) {
						element.sendKeys(Keys.chord(Keys.CONTROL, "0"));
					} else {
						element.sendKeys(Keys.CONTROL + "0");
					}
					break;
				}
			}
		} catch (Exception e) {
		}
		TLM.taskID_REST = null;;
	}

	/*************************************************************************
	 * This API use to click on review button to start or finish review.
	 ************************************************************************/
	public void reviewButtonAction(String action) {
		/********************************************************************
		 * <This API use to click on review button to start or finish review. >
		 * Parameter : action : "Finish Review" or "Start Review" Usage :
		 * VerificationReport.accessVerificationReport().reviewButtonAction("Finish
		 * Review"); Returns : Nothing
		 ********************************************************************/
		if (master.UI_REST == "UI") {
			this.objBrowser.objTLM.addReport(
					"ALB [VR :: reviewButtonAction] : API use to click on review button to start or finish review.", 1);

			ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
			WebElement wb = Elemantparse.getElementObj();
			if (action.equals("Finish Review")) {
				try {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Finish Review button", 1, "EQ",
							SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(
									SuiteUtility.accessSuiteUtility().getValue("Finish Review")),
							1);
				} catch (Exception e) {
				}
				// for (WebElement elem :
				// ElementParser.accessParser().getListOfElements("span",wb)){
				// try{
				// if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Finish
				// Review"))){
				// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Finish Review
				// button",1,"EQ",
				// WebUtility.accessWebUtility().clickElement(elem), 1);
				// break;
				// }
				// }catch(Exception e){}
				// }
			} else if (action.equals("Start Review")) {
				try {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Start Review button", 1, "EQ",
							SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(
									SuiteUtility.accessSuiteUtility().getValue("Start Review")),
							1);
				} catch (Exception e) {
				}
				// for (WebElement elem :
				// ElementParser.accessParser().getListOfElements("div",wb)){
				// try{
				// if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Start
				// Review"))){
				// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Start Review
				// button",1,"EQ",
				// WebUtility.accessWebUtility().clickElement(elem), 1);
				// break;
				// }
				// }catch(Exception e){}
				// }
			} else if (action.equals("Re-Run Post QC Actions")) {
				try {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Re-Run Post QC Actions button", 1,
							"EQ", SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(
									SuiteUtility.accessSuiteUtility().getValue("Re-Run Post QC Actions")),
							1);
				} catch (Exception e) {
				}
				// for (WebElement elem :
				// ElementParser.accessParser().getListOfElements("div",wb)){
				// try{
				// if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Re-Run
				// Post QC Actions"))){
				// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Re-Run Post QC
				// Actions button",1,"EQ",
				// WebUtility.accessWebUtility().clickElement(elem), 1);
				// break;
				// }
				// }catch(Exception e){}
				// }
			} else if (action.equals("Abort Review")) {
				try {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Abort Review button", 1, "EQ",
							SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(
									SuiteUtility.accessSuiteUtility().getValue("Re-Run Post QC Actions")),
							1);
				} catch (Exception e) {
				}
				// for (WebElement elem :
				// ElementParser.accessParser().getListOfElements("div",wb)){
				// try{
				// if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Re-Run
				// Post QC Actions"))){
				// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Abort Review
				// button",1,"EQ",
				// WebUtility.accessWebUtility().clickElement(elem), 1);
				// break;
				// }
				// }catch(Exception e){}
				// }
			}

		}

		else if (master.UI_REST == "REST") {
			String taskID = TLM.taskID_REST;
			if (action == "Start Review") {
				action = "startreview";
			} else if (action == "Finish Review") {
				action = "finishreview";
			} else if (action.equals("Abort Review")) {
				action = "";
			}
			RestApiCaller.accessRestApiCaller().reviewButtonAction(action, taskID);
			WebUtility.accessWebUtility().refreshBrowser();
		}
	}

	/*************************************************************************
	 * This API use to ignore errors and warnings.
	 ************************************************************************/
	public void ignoreActions(String action) {
		/********************************************************************
		 * < This API use to ignore errors and warnings. > Parameter : action : "All
		 * Errors" or "All Warnings" or "All Errors and Warnings" Usage :
		 * VerificationReport.accessVerificationReport().ignoreActions("All Warnings");
		 * Returns : Nothing
		 ********************************************************************/
		if (master.UI_REST == "UI") {

			this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : API use to ignore errors and warnings.", 1);
			Browser.getBrowserInstance().delay(2);
			this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on Ignore Error.", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew()
							.clickElement(CommonUtility.getDisplayedElement("VR_IGNORE_ACTION")),
					1);
			Browser.getBrowserInstance().delay(1);
			try {
				this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on required Action.", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
										By.xpath("//li[@data-dojo-attach-point = 'ignoreErrorOptions']//a[text() = '"
												+ SuiteUtility.accessSuiteUtility().getValue(action) + "']"))),
						1);
			} catch (Exception e) {
				Browser.getBrowserInstance().delay(2);
				this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on Ignore Error.", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(CommonUtility.getDisplayedElement("VR_IGNORE_ACTION")),
						1);
				Browser.getBrowserInstance().delay(1);
				this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on required Action.", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
										By.xpath("//li[@data-dojo-attach-point = 'ignoreErrorOptions']//a[text() = '"
												+ SuiteUtility.accessSuiteUtility().getValue(action) + "']"))),
						1);
			}
			Browser.getBrowserInstance().delay(1);
		} else if (master.UI_REST == "REST") {
			JSONObject taskIgnoreAll = new JSONObject();

			if (action == "All Errors") {
				action = "ignoreAllErrors";
			} else if (action == "All warnings") {
				action = "ignoreAllWarnings";
			} else if (action == "All Errors and Warnings") {
				action = "ignoreAllErrorsWarnings";
			}
			taskIgnoreAll.put("action", action);
			String taskID = TLM.taskID_REST;
			RestApiCaller.accessRestApiCaller().ignoreActions(action, taskID);

		}

	}

	/*************************************************************************
	 * This API use to restore errors and warnings.
	 ************************************************************************/
	public void restoreActions(String action) {
		/********************************************************************
		 * < This API use to restore errors and warnings. > Parameter : action : "All
		 * Errors" or "All Warnings" or "All Errors and Warnings" Usage :
		 * VerificationReport.accessVerificationReport().restoreActions("All Warnings");
		 * Returns : Nothing
		 ********************************************************************/
		if (master.UI_REST == "UI") {

			this.objBrowser.objTLM.addReport("ALB [VR :: restoreActions] : API use to restore errors and warnings.", 1);

			Browser.getBrowserInstance().delay(2);
			this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on Restore Error.", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew()
							.clickElement(CommonUtility.getDisplayedElement("VR_RESTORE_ACTION")),
					1);
			Browser.getBrowserInstance().delay(1);
			try {
				this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on required Action.", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
										By.xpath("//li[@data-dojo-attach-point = 'restoreErrorOptions']//a[text() = '"
												+ SuiteUtility.accessSuiteUtility().getValue(action) + "']"))),
						1);
			} catch (Exception e) {
				Browser.getBrowserInstance().delay(2);
				this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on Ignore Error.", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(CommonUtility.getDisplayedElement("VR_IGNORE_ACTION")),
						1);
				Browser.getBrowserInstance().delay(1);
				this.objBrowser.objTLM.addReport("ALB [VR :: ignoreActions] : Click on required Action.", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
										By.xpath("//li[@data-dojo-attach-point = 'restoreErrorOptions']//a[text() = '"
												+ SuiteUtility.accessSuiteUtility().getValue(action) + "']"))),
						1);
			}
			Browser.getBrowserInstance().delay(1);
		} else if (master.UI_REST == "REST") {
			JSONObject taskIgnoreAll = new JSONObject();

			if (action == "All Errors") {
				action = "restoreAllErrors";
			} else if (action == "All warnings") {
				action = "restoreAllWarnings";
			} else if (action == "All Errors and Warnings") {
				action = "restoreAllErrorsWarnings";
			}
			taskIgnoreAll.put("action", action);
			String taskID = TLM.taskID_REST;
			RestApiCaller.accessRestApiCaller().ignoreActions(action, taskID);

		}

	}

	/*************************************************************************
	 * This API use to select section tab.
	 ************************************************************************/
	public void clickRightSectionTab(String tab) {
		/********************************************************************
		 * < This API use to select section tab. > Parameter : tab : "Summary" or "info"
		 * etc. Usage :
		 * VerificationReport.accessVerificationReport().clickRightSectionTab("Summary");
		 * Returns : Nothing
		 ********************************************************************/
		this.objBrowser.objTLM.addReport("ALB [VR :: clickRightSectionTab] : API use to select section tab.", 1);
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB");
		WebElement wb = Elemantparse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("li", wb)) {
			try {
				if (elem.getAttribute("name").equals(tab)) {
					Browser.getBrowserInstance().delay(2);
					this.objBrowser.objTLM.addReport(
							"[VR | clickRightSectionTab] : Clicked on the required section tab on right. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		Browser.getBrowserInstance().delay(5);
	}

	/*************************************************************************
	 * This API use to add report comments and ratings.
	 ************************************************************************/
	public void addReportComment(String comment, String star) {
		/********************************************************************
		 * < This API use to add report comments and ratings.> Parameter : comment : "My
		 * comment." star : "4" Usage :
		 * VerificationReport.accessVerificationReport().addReportComment("my comment" ,
		 * "4"); Returns : Nothing
		 ********************************************************************/
		if (master.UI_REST == "UI") {
			this.objBrowser.objTLM
					.addReport("ALB [VR :: addReportComment] : API use to add report comments and ratings.", 1);
			/** Click on comment tab */
			VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
			Browser.getBrowserInstance().delay(4);
			this.clickRightSectionTab("Comments");
			Browser.getBrowserInstance().delay(10);
			// this.clickRightSectionTab("Comments"); // UI has problem thats why we used
			// double click.
			/** Click Add Report Comment button. */
			try {
				// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Add Report
				// Comment button",1,"EQ",
				// SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(SuiteUtility.accessSuiteUtility().getValue("Add
				// Report Comment")), 1);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Add Report Comment button", 1, "EQ",
						WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Add Report Comment"), 1);
			} catch (Exception e) {
			}
			// ElementParser Elemantparse =
			// ElementParser.accessParser().processElementAsForm("VR_BUTTON_PANEL");
			// WebElement wb = Elemantparse.getElementObj();
			// for (WebElement elem :
			// ElementParser.accessParser().getListOfElements("span",wb)){
			// try{
			// if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Add
			// Report Comment"))){
			// WebUtility.accessWebUtility().clickElement(elem);
			// break;
			// }
			// }catch(Exception e){}
			// }
			ElementParser Popupparse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popwb = Popupparse.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", popwb)) {
				try {
					if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
						// this.driver.switchTo().frame(elem);
						Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
					}
				} catch (Exception e) {
				}
			}
			// this.driver.findElement(By.id("dijitEditorBody")).sendKeys(comment);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody")).sendKeys(comment);
			/** Click on start for rating. */
			this.objBrowser.getDriverInstance().switchTo().defaultContent();
			ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popup = PopUpParse.getElementObj();
			String xpath = "//label[@class='rating_star rating_star_" + star + "']";
			WebElement nameInputField = driver.findElement(By.xpath(xpath));
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].click();", nameInputField);
			/** Click on Submit button. */
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popup)) {
				try {
					if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Submit Button sucessfully", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
						break;
					}
				} catch (Exception e) {
				}
			}
			VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		}

		else if (master.UI_REST == "REST") {
			JSONObject taskIgnoreAll = new JSONObject();
			String taskID = TLM.taskID_REST;
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Start Review", taskID);

			WebUtility.accessWebUtility().refreshBrowser();
			Browser.getBrowserInstance().delay(4);
			this.clickRightSectionTab("Comments");
			Browser.getBrowserInstance().delay(10);

			RestApiCaller.accessRestApiCaller().addReportComment(taskID, comment, star);
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Finish Review", taskID);
		}

	}

	public void editReportComment(String comment, String newcomment, String star) {
		/********************************************************************
		 * < This API use to add report comments and ratings.> Parameter : comment : "My
		 * comment." star : "4" Usage :
		 * VerificationReport.accessVerificationReport().addReportComment("my comment" ,
		 * "4"); Returns : Nothing
		 ********************************************************************/
		if (master.UI_REST == "UI") {
			this.objBrowser.objTLM
					.addReport("ALB [VR :: addReportComment] : API use to add report comments and ratings.", 1);
			/** Click on comment tab */
			VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
			this.clickRightSectionTab("Comments");
			/*******************************************/
			ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj();
			int Comment = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj())) {
				Table objTable = new Table(elem);
				Comment = objTable.getColIdxOfHeader("Comment");
				if (Comment > 0)
					break;
			}
			/* Enter Value in Required Combo. */
			outer: for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj())) {
				Table objTable = new Table(elemObj);
				try {
					if (objTable.getCellInstance(0, Comment).getText()
							.contains(SuiteUtility.accessSuiteUtility().getValue(comment))) {
						for (WebElement action : objTable.getElementObjListOfCell(0, 4)) {
							try {
								// if(action.getTagName().equals("img")){
								// if(action.getAttribute("src").contains("dots-three-vertical.png")){
								// action.click();
								// break outer;
								// }
								// }
								if (action.getTagName().equals("div")) {
									if (action.getAttribute("class").contains("dots-three-vertical")
											&& action.isDisplayed()) {
										action.click();
										break outer;
									}
								}
							} catch (Exception e) {
							}
						}
					}
				} catch (Exception e) {
				}
			}
			/*******************************************/
			ElementParser Editcomment = ElementParser.accessParser().processElementAsForm("COMMENT_ROLE");
			WebElement editwb = Editcomment.getElementObj();
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("ALL", editwb)) {
				if (elemObj.getAttribute("class") != null && elemObj.getAttribute("class").equals("addCommentIcon")) {
					elemObj.click();
					break;
				}
			}
			/*******************************************/
			ElementParser Popupparse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popwb = Popupparse.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", popwb)) {
				try {
					if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
						// this.driver.switchTo().frame(elem);
						Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
					}
				} catch (Exception e) {
				}
			}
			// this.driver.findElement(By.id("dijitEditorBody")).sendKeys(newcomment);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody")).click();
			Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody")).sendKeys(newcomment);
			this.objBrowser.getDriverInstance().switchTo().defaultContent();
			/** Click on start for rating. */
			String xpath = "//label[@class='rating_star rating_star_" + star + "']";
			WebElement nameInputField = driver.findElement(By.xpath(xpath));
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].click();", nameInputField);
			ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popup = PopUpParse.getElementObj();
			// for (WebElement Elem :
			// ElementParser.accessParser().getListOfElements("label", popup)){
			// try{
			// if(Elem.getAttribute("for").contains(star)){
			// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Star Button
			// sucessfully",1,"EQ",
			// WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
			// break;
			// }
			// }catch(Exception e){}
			// }
			/** Click on Submit button. */
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popup)) {
				try {
					if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Submit Button sucessfully", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
						break;
					}
				} catch (Exception e) {
				}
			}
			VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		} else if (master.UI_REST == "REST") {
			JSONObject taskIgnoreAll = new JSONObject();
			String taskID = TLM.taskID_REST;
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Start Review", taskID);
			Browser.getBrowserInstance().delay(4);
			this.clickRightSectionTab("Comments");
			Browser.getBrowserInstance().delay(10);

			RestApiCaller.accessRestApiCaller().editReportComment(taskID, newcomment, star);
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Finish Review", taskID);
			this.clickRightSectionTab("Comments");
			
		}
	}

	/**
	 * #######################################################################################################################
	 * 
	 * This Api is used to get all summary except Task details. Although this API is
	 * not used till now to fetch summary details.
	 * #######################################################################################################################
	 */
	public Map<String, TreeMap<String, ArrayList<String>>> getVRSumarryData(String fileName, String all) {
		Map<String, TreeMap<String, ArrayList<String>>> headerMap = new HashMap<String, TreeMap<String, ArrayList<String>>>();
		// if (master.UI_REST == "UI") {
		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of filename  "
										+ fileName + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ArrayList<String> list = new ArrayList<String>();

		for (WebElement wbElem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj())) {
			WebElement parent = null;
			if (null != wbElem.getAttribute("data-dojo-attach-point")
					&& wbElem.getAttribute("data-dojo-attach-point").equals("titleNode")) {
				parent = ElementParser.accessParser().getParentElement(wbElem);
				for (WebElement wbElem1 : ElementParser.accessParser().getListOfElements("ALL", parent)) {
					if (wbElem1.getAttribute("role") != null && wbElem1.getAttribute("role").contains("columnheader")
							&& wbElem1.isDisplayed()) {
						list.add(wbElem1.getText());
					}
				}
				if (list.size() > 2) {
					headerMap.putAll(valuereturn(list, parent));
					list.clear();
				} else {
				}
			}
		}

		// }
//	       else if (master.UI_REST == "REST") {
//	    	   RestApiCaller.accessRestApiCaller().getVRSummaryData(fileName);	
//	    }
		return headerMap;
	}

	/**
	 * ######################################################################### API
	 * For Error Details for all nodes
	 * ########################################################################
	 * 
	 */
	public Map<String, TreeMap<String, TreeMap<String, String>>> getVRErrorDetailsforAll(int reportflag, int expandflag,
			String fileName) {

		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		if (reportflag == 1) {
			this.configureReportDisplay("Detailed Report");
		}

		// Step 2 : for clicking on Error tab
		this.clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);

		// Step 3 : Expand all
		if (expandflag == 1) {
			for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if (wb.getAttribute("data-dojo-attach-point") != null
						&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of filename  "
									+ fileName + " .. ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
					break;
				}
			}
		}

		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb1 = elementparser1.getElementObj();
		List<WebElement> list0 = new ArrayList<WebElement>();
		// Rows per page is not working fine so thats why need to change to 200
		list0 = ElementParser.accessParser().getListOfElements("option", wb1);
		for (WebElement elem : list0) {
			if (elem.getText() != null && elem.getText().equals("100")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		TreeMap<String, TreeMap<String, TreeMap<String, String>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
		TreeMap<String, TreeMap<String, String>> innermap = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap11 = new TreeMap<String, String>();
		for (WebElement wbElem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())) {
			String Node = null;
			if (null != wbElem.getAttribute("trackname")) {
				Node = wbElem.getAttribute("trackname");
				List<WebElement> Divs = null;
				List<WebElement> list = null;
				ArrayList<String> list1 = null;
				int divflag = 0;
				for (WebElement wbElem1 : ElementParser.accessParser().getListOfChildElements(wbElem)) {
					System.out.println(wbElem1.getAttribute("class"));
					if (wbElem1.getTagName().equals("div") && wbElem1.getAttribute("class") != null
							&& wbElem1.getAttribute("class").equals("dijitTitlePaneContentOuter")) {
						Divs = ElementParser.accessParser().getListOfElements("div", wbElem);
						for (WebElement div : Divs) {
							if (div.getAttribute("class") != null && div.getAttribute("class")
									.equals("dgrid-header dgrid-header-row ui-widget-header")) {
								divflag = 1;
								list = div.findElements(By.tagName("table"));
								list1 = new ArrayList<String>();
								Table objTable0 = new Table(list.get(0));
								WebElement Row0 = list.get(0).findElement(By.tagName("tr"));
								System.out.println("Row" + Row0);
								List<WebElement> Cols0 = Row0.findElements(By.tagName("th"));
								System.out.println("Cols.size()" + Cols0.size());
								for (WebElement col : Cols0) {

									if (col.getText().equals("") || col.getText().equals(" ")) {
										list1.add("nullkey" + Cols0.indexOf(col));
									} else {
										if (col.getText() != null) {
											list1.add(col.getText().trim());
										} else {
											list1.add("nullkey" + Cols0.indexOf(col));
										}

									}
								}
								System.out.println(list1);
								if (list1.get(0).contains("null")) {
									list1.remove(0);
								}
							}

							if (divflag == 1 && div.getTagName().equals("div") && div.getAttribute("class") != null
									&& div.getAttribute("class").equals("dgrid-content ui-widget-content")) {
								list = div.findElements(By.tagName("table"));
								System.out.println("d,mgsdjfdhskjdlsghdjkgjghjsghksghjfd;  " + list.size());
								String Error = null;
								for (WebElement tablelem : list) {
									if (tablelem.getTagName().equals("table") && tablelem.getAttribute("class") != null
											&& tablelem.getAttribute("class").equals("dgrid-row-table")
											&& tablelem.getAttribute("role") != null
											&& tablelem.getAttribute("role").equals("presentation")) {
										WebElement Row = tablelem.findElement(By.tagName("tr"));
										System.out.println("Row" + Row);
										List<WebElement> Cols = Row.findElements(By.tagName("td"));
										System.out.println("Cols.size()" + Cols.size());
										Cols.remove(0);
										System.out.println(
												"uytdjghydl.GBhasldfjnhjksfgsluyafjdksgfyslfg    " + Cols.size());
										int Col_flag = 0;
										int Keyflag = 0;
										int error = 0;
										for (String Key : list1) {
											if (Key.contains("null")) {
												continue;
											}

											for (WebElement Col : Cols) {
												System.out.println(Col.getText());
												Col_flag += 1;
												if (Col.getText() != null && Col.getText().length() > 0) {
													if (Key.equals("#")) {
														Error = Col.getText();
													}
													innermap11.put(Key, Col.getText());
													Cols.remove(Col);
													break;

												} else if (Col.getText().length() == 0 && !Key.contains("#")) {
													innermap11.put(Key, "null");
													Cols.remove(Col);
													break;
												}

											}
										}
										// Error+=1;
										innermap.put(Error, innermap11);
										innermap11 = new TreeMap<String, String>();
									}
								}
							}
						}
					}

				}
			}
		}
//     		headerMap.put(Node, innermap);
//     		innermap = new TreeMap<String,TreeMap<String,String>>();    
//        	}       	
//          }
		return headerMap;
	}

	/****
	 * Although this API is not being used in the workspace. This API is used to
	 * fetch the error details for selected synopsis.
	 * 
	 * @param reportflag
	 * @param expandflag
	 * @param fileName
	 * @return
	 */
	public TreeMap<String, TreeMap<String, TreeMap<String, String>>> ErrorDetailsforSelectedSynopsis(int reportflag,
			int expandflag, String fileName) {

		TreeMap<String, TreeMap<String, TreeMap<String, String>>> headermap = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();

		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		if (reportflag == 1) {
			this.configureReportDisplay("Detailed Report");
		}

		// Step 2 : for clicking on Error tab
		this.clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);
		// Step 3 : Expand all
		if (expandflag == 1) {
			for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if (wb.getAttribute("data-dojo-attach-point") != null
						&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of filename  "
									+ fileName + " .. ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
					break;
				}
			}
		}

		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb1 = elementparser1.getElementObj();
		List<WebElement> list0 = new ArrayList<WebElement>();
		// Rows per page is not working fine so thats why need to change to 200
		list0 = ElementParser.accessParser().getListOfElements("option", wb1);
		for (WebElement elem : list0) {
			if (elem.getText() != null && elem.getText().equals("100")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		for (WebElement tablelem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())) {
			if (tablelem.getTagName().equals("table") && tablelem.getAttribute("class") != null
					&& tablelem.getAttribute("class").equals("dgrid-row-table") && tablelem.getAttribute("role") != null
					&& tablelem.getAttribute("role").equals("presentation")) {

			}

			if (tablelem.getTagName().equals("table") && tablelem.getAttribute("class") != null
					&& tablelem.getAttribute("class").equals("dgrid-row-table") && tablelem.getAttribute("role") != null
					&& tablelem.getAttribute("role").equals("presentation")) {
				WebElement Row = tablelem.findElement(By.tagName("tr"));
				System.out.println("Row" + Row);
				List<WebElement> Cols = Row.findElements(By.tagName("td"));
				System.out.println(Cols.size());
				for (WebElement elm : Cols) {
					System.out.println(elm.getText());
				}
//					Table tableobj = new Table(tablelem);
//					int table_row = tableobj.getRowCount();
//					int table_col = tableobj.getColCountOfRow(table_row-1);
//					if(table_col>0){
//						  for(int col =0;col<=table_col;col++){
//							  try{
//								  System.out.println(tableobj.getCellInstance(table_row,table_col).get);
//							  }catch(Exception e ){
//								  
//							  }

			}

		}

		return headermap;
	}

	/**
	 * ######################################################################## API
	 * For Info Details
	 * ######################################################################## This
	 * API is used to get data under 'Info' tab under Verification Report.
	 * 
	 * @usage: TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String,
	 *         TreeMap<String, String>>>>> Data =
	 *         VerificationReport.accessVerificationReport().getVRInfoData();
	 */
//    public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>>  getVRInfoData(){
//    	this.objBrowser.objTLM.addReport("ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",1);
//    	Browser.getBrowserInstance().delay(5);
//    	TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>>();
//        this.clickRightSectionTab ("Info");
//        
//        if (master.UI_REST == "UI") {
//	        for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
//	        	if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()){
//	                TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of .. ",1,"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
//	                break;
//	            }
//	        }
//	        ArrayList<String> list=new ArrayList<String>();
//	        String Titlenode=null;
//	        ArrayList<WebElement> parentlist=new ArrayList<WebElement>();
//	        List<WebElement> Nodelist=ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj());        
//	        for (WebElement wbElem :Nodelist){
//	            WebElement parent=null;
//	            if(null!=wbElem.getAttribute("data-dojo-attach-point") && wbElem.getAttribute("data-dojo-attach-point").equals("titleNode") && !wbElem.getText().isEmpty()){                
//	                Titlenode=wbElem.getText();  
//	                parentlist=ElementParser.accessParser().getListOfParentElements(wbElem);
//	                list.add(wbElem.getText());                    
//	                for(WebElement parentelem : parentlist){
//	                   if(parentelem.getAttribute("class")!=null && parentelem.getAttribute("class").equals("dijitTitlePane")){
//	                	   parent=parentelem;
//	                	   break;
//	                   }
//	                }                                    
//	            }      
//	            if(list.size()>0){
//	        	headerMap.put(Titlenode,InfoValuereturn(Titlenode,list,parent));
//	        	list.clear();
//	        } }
//	        System.out.println(headerMap);
//	        return headerMap;
//        }
//        else if(master.UI_REST.equals("REST"))  {
//            // Step 1: Get schema JSON
//            JSONObject infoSchemaJson = RestApiCaller.accessRestApiCaller().getInfoSchema(); // This should return the info_schema JSON object
//            
//            // Step 2: Build the schemaMap
//            Map<String, String> schemaMap = new HashMap<>();
//            Iterator<String> keys = infoSchemaJson.keys();
//            while (keys.hasNext()) {
//                String key = keys.next();
//                JSONObject fieldInfo = infoSchemaJson.getJSONObject(key);
//                String name = fieldInfo.optString("name", key);
//                String label = fieldInfo.optString("label", name);
//                schemaMap.put(name, label);
//            }
//            
//            // Step 3: Process your VR info data
//            JSONObject obj = RestApiCaller.accessRestApiCaller().getVRInfoData();
//            
//           
//            
//            // Example code to parse the obj (adjust based on actual structure)
//            JSONObject data = obj.getJSONObject("Data");  // or obj.getJSONObject("data") — depends on API
//            
//            Iterator<String> mainKeys = data.keys();
//            while(mainKeys.hasNext()) {
//                String mainKey = mainKeys.next(); // e.g. "AAC Audio (ID=1)"
//                JSONObject mainObj = data.getJSONObject(mainKey);
//                
//                TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> fieldMap = new TreeMap<>();
//                
//                Iterator<String> fieldKeys = mainObj.keys();
//                while(fieldKeys.hasNext()) {
//                    String fieldName = fieldKeys.next(); // e.g. "Applied Channel Configuration"
//                    JSONObject fieldValues = mainObj.getJSONObject(fieldName);
//                    
//                    // Find the label from schemaMap if possible, else use fieldName
//                    String label = schemaMap.getOrDefault(fieldName, fieldName);
//                    
//                    TreeMap<String, TreeMap<String, TreeMap<String, String>>> valueMap = new TreeMap<>();
//                    Iterator<String> valueKeys = fieldValues.keys();
//                    while(valueKeys.hasNext()) {
//                        String valKey = valueKeys.next(); // e.g. "L, R"
//                        JSONObject innermapObj = fieldValues.getJSONObject(valKey);
//                        
//                        // For your structure, just put empty innermap0 as an empty TreeMap
//                        TreeMap<String, TreeMap<String, String>> innerMap = new TreeMap<>();
//                        innerMap.put("innermap0", new TreeMap<>());
//                        
//                        valueMap.put(valKey, innerMap);
//                    }
//                    fieldMap.put(label, valueMap);
//                }
//                headerMap.put(mainKey, fieldMap);
//            }
//            
//            System.out.println(headerMap);
//            return headerMap;
//        }
//
//        }    
	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> getVRInfoData() {
		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		Browser.getBrowserInstance().delay(5);

		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> headerMap = new TreeMap<>();

		this.clickRightSectionTab("Info");

		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if ("expandAll".equals(wb.getAttribute("data-dojo-attach-point")) && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}

		ArrayList<String> list = new ArrayList<>();
		String Titlenode = null;
		ArrayList<WebElement> parentlist = new ArrayList<>();
		List<WebElement> Nodelist = ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj());

		for (WebElement wbElem : Nodelist) {
			if ("titleNode".equals(wbElem.getAttribute("data-dojo-attach-point")) && !wbElem.getText().isEmpty()) {
				Titlenode = wbElem.getText();
				parentlist = ElementParser.accessParser().getListOfParentElements(wbElem);
				list.add(wbElem.getText());

				WebElement parent = null;
				for (WebElement parentelem : parentlist) {
					if ("dijitTitlePane".equals(parentelem.getAttribute("class"))) {
						parent = parentelem;
						break;
					}
				}

				if (!list.isEmpty()) {
					headerMap.put(Titlenode, InfoValuereturn(Titlenode, list, parent));
					list.clear();
				}
			}
		}

		System.out.println(headerMap);

		return headerMap;

	}

	/**
	 * ######################################################################### API
	 * for getting spefic node info
	 * ########################################################################
	 * 
	 * @Usage : TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String,
	 *        TreeMap<String, String>>>>>
	 *        Data=VerificationReport.accessVerificationReport().specficNodeInfo("1189265-1-1.mxf");
	 */
	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> specficNodeInfo(
			String filename) {
		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>>();
		ArrayList<String> list = new ArrayList<String>();
		String Titlenode = null;
		ArrayList<WebElement> parentlist = new ArrayList<WebElement>();
		List<WebElement> Nodelist = ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj());
		for (WebElement wbElem : Nodelist) {
			WebElement parent = null;
			if (null != wbElem.getAttribute("data-dojo-attach-point")
					&& wbElem.getAttribute("data-dojo-attach-point").equals("titleNode")
					&& !wbElem.getText().isEmpty()) {
				Titlenode = wbElem.getText();
				System.out.println(Titlenode);
				parentlist = ElementParser.accessParser().getListOfParentElements(wbElem);
				list.add(wbElem.getText());
				for (WebElement parentelem : parentlist) {
					if (parentelem.getAttribute("class") != null
							&& parentelem.getAttribute("class").equals("dijitTitlePane")) {
						parent = parentelem;
						break;
					}
				}
			}
			if (list.size() > 0) {
				headerMap.put(Titlenode, InfoValuereturn(Titlenode, list, parent));
				list.clear();
			}
		}
		System.out.println(headerMap);
		return headerMap;
	}

	/*********************************************
	 * This API is used for getting info for any single node from info tab Usage :
	 * 
	 * @param filename
	 * @param NodeName
	 * @return : It returns the map containing the values inside the node
	 */
	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> getVRInfoDataforSingleNode(
			String filename, String NodeName) {
		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		Browser.getBrowserInstance().delay(5);
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>>();
		this.clickRightSectionTab("Info");
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ArrayList<String> list = new ArrayList<String>();
		String Titlenode = null;
		ArrayList<WebElement> parentlist = new ArrayList<WebElement>();
		List<WebElement> Nodelist = ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj());
		for (WebElement wbElem : Nodelist) {
			WebElement parent = null;
			if (null != wbElem.getAttribute("data-dojo-attach-point")
					&& wbElem.getAttribute("data-dojo-attach-point").equals("titleNode")
					&& !wbElem.getText().isEmpty()) {
				Titlenode = wbElem.getText();
				System.out.println(Titlenode);
				if (Titlenode.equals(NodeName)) {
					parentlist = ElementParser.accessParser().getListOfParentElements(wbElem);
					list.add(wbElem.getText());
					for (WebElement parentelem : parentlist) {
						if (parentelem.getAttribute("class") != null
								&& parentelem.getAttribute("class").equals("dijitTitlePane")) {
							parent = parentelem;
							break;
						}
					}
				}
			}
			if (list.size() > 0) {
				headerMap.put(Titlenode, InfoValuereturn(Titlenode, list, parent));
				list.clear();
			}
		}
		System.out.println(headerMap);
		return headerMap;

	}

	/****
	 * Usage : This method is being called from other methods (getVRInfoData(),
	 * getVRInfoDataforSingleNode() and specificNodeInfo() ) of the same class.
	 */
	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> InfoValuereturn(String Titlenode,
			ArrayList<String> list, WebElement parent) {

		int flag = 0;
		int thlen = 0;
		int tdlen = 0;
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>();
		TreeMap<String, TreeMap<String, TreeMap<String, String>>> innermap = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
		TreeMap<String, TreeMap<String, String>> innermap1 = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap0 = new TreeMap<String, String>();
		List<WebElement> tablelist = ElementParser.accessParser().getListOfElements("table", parent);
		for (WebElement tableElem : tablelist) {
			List<WebElement> Trlist = ElementParser.accessParser().getListOfElements("tr", tableElem);
			for (WebElement tr : Trlist) {
				if (tr.getAttribute("class") != null) {
					innermap = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
					List<WebElement> Tdlist = ElementParser.accessParser().getListOfElements("td", tr);
					List<WebElement> innerdiv = new ArrayList<WebElement>();
					List<WebElement> innertable = new ArrayList<WebElement>();
					if (!Tdlist.isEmpty()) {
						try {
							innerdiv = Tdlist.get(0).findElements(By.tagName("div"));
							innertable = innerdiv.get(0).findElements(By.tagName("table"));
						} catch (Exception e) {
							continue;

						}
						if (innertable.isEmpty()) {
//                    					 System.out.println(Tdlist.get(0).getText());                    				               				
							try {

								innermap1.put("innermap0", innermap0);
								innermap.put(ElementParser.accessParser().getListOfElements("td", tr).get(0).getText()
										.trim(), innermap1);
								headerMap.put(ElementParser.accessParser().getListOfElements("th", tr).get(0).getText()
										.trim(), innermap);
								innermap = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
								innermap1 = new TreeMap<String, TreeMap<String, String>>();
							} catch (Exception e) {
							}
						} else {
							int list_flag = 0;
							if (innertable.get(0).getAttribute("class") != null
									&& innertable.get(0).getAttribute("class").equals("taskinfotable")) {
								List<WebElement> insideTrlist = ElementParser.accessParser().getListOfElements("tr",
										innertable.get(0));
								List<WebElement> insideThlist = null;
								List<WebElement> insideTdlist = null;
								for (WebElement insidetr : insideTrlist) {
									insideThlist = ElementParser.accessParser().getListOfElements("th", insidetr);
									insideTdlist = ElementParser.accessParser().getListOfElements("td", insidetr);
									if (insideTdlist.size() == insideThlist.size() && insideThlist.size() == 1) {
										list_flag += 1;
//    	                    						   		System.out.println(insideThlist.get(0).getText()+"="+insideTdlist.get(0).getText());
										innermap1.put(insideTdlist.get(0).getText(), innermap0);
										innermap.put(insideThlist.get(0).getText(), innermap1);
										innermap0 = new TreeMap<String, String>();
										innermap1 = new TreeMap<String, TreeMap<String, String>>();
									}
								}
								headerMap.put(ElementParser.accessParser().getListOfElements("th", tr).get(0).getText()
										.trim(), innermap);

								innermap = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
								if (list_flag == 0) {
									innermap0 = new TreeMap<String, String>();
									List<String> inner_Key = new ArrayList<String>();
									List<WebElement> insideTdlist1 = null;
									List<String> last_tds = new ArrayList<String>();
									;
									insideThlist = ElementParser.accessParser().getListOfElements("th",
											insideTrlist.get(0));
									for (WebElement Th : insideThlist) {
//    	                            	    		 System.out.println(Th.getText());
										inner_Key.add(Th.getText());
									}
									for (WebElement tr1 : insideTrlist) {
										if (!insideTrlist.get(0).equals(tr1)) {
											insideTdlist1 = ElementParser.accessParser().getListOfElements("td", tr1);
											for (WebElement last_td : insideTdlist1) {
												if (insideTdlist1.get(0).getText() != null) {
													last_tds.add(last_td.getText());
												}
											}
											if (inner_Key.isEmpty()) {
												continue;
											}
											String inner_Key0 = inner_Key.get(0);
											String last_tds0 = last_tds.get(0);
											inner_Key.remove(0);
											last_tds.remove(0);
											for (String key2 : inner_Key) {
												for (String val : last_tds) {
													if (inner_Key.indexOf(key2) == last_tds.indexOf(val)) {
														innermap0.put(key2, val);
														innermap1.put(last_tds0, innermap0);
														innermap.put(inner_Key0, innermap1);

													}
												}
											}
											headerMap.put(ElementParser.accessParser().getListOfElements("th", tr)
													.get(0).getText().trim(), innermap);
											innermap0 = new TreeMap<String, String>();
											innermap1 = new TreeMap<String, TreeMap<String, String>>();
											innermap = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();

										}
									}
								}
							}
						}
					}
				}
			}
		}
		System.out.println(headerMap);
		return headerMap;
	}

	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> getVRInfoData_forComplex(
			String filename) {
		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		// Step 1 : opening VR
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>>();
		this.clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(5);
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ArrayList<String> list = new ArrayList<String>();
		String Titlenode = null;
		ArrayList<WebElement> parentlist = new ArrayList<WebElement>();
		List<WebElement> Nodelist = ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj());
		for (WebElement wbElem : Nodelist) {
			WebElement parent = null;
			if (null != wbElem.getAttribute("data-dojo-attach-point")
					&& wbElem.getAttribute("data-dojo-attach-point").equals("titleNode")
					&& !wbElem.getText().isEmpty()) {
				Titlenode = wbElem.getText();
				System.out.println(Titlenode);
				parentlist = ElementParser.accessParser().getListOfParentElements(wbElem);
				list.add(wbElem.getText());
				for (WebElement parentelem : parentlist) {
					if (parentelem.getAttribute("class") != null
							&& parentelem.getAttribute("class").equals("dijitTitlePane")) {
						parent = parentelem;
						break;
					}
				}
			}
			if (list.size() > 0) {
				headerMap.put(Titlenode, InfoValuereturnforcomplex(list, parent));
				list.clear();
			}
		}
		System.out.println(headerMap);
		return headerMap;

	}

	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> InfoValuereturnforcomplex(
			ArrayList<String> list, WebElement parent) {

		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>();
		TreeMap<String, TreeMap<String, TreeMap<String, String>>> innermap1 = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
		TreeMap<String, TreeMap<String, String>> innermap2 = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap3 = new TreeMap<String, String>();
//		innermap1= new TreeMap<String,TreeMap<String,String>>();
		for (WebElement wb : ElementParser.accessParser().getListOfElements("div", parent)) {
			if (wb.getAttribute("class") != null && wb.getAttribute("class").equals("dijitTitlePaneContentOuter")
					&& wb.isDisplayed()) {
				for (WebElement tableElem : wb.findElements(By.tagName("table"))) {
					if (tableElem.getAttribute("class") != null
							&& tableElem.getAttribute("class").equals("taskinfotable")) {
						List<WebElement> Trlist = ElementParser.accessParser().getListOfElements("tr", tableElem);

						int tdlen = 0, thlen = 0;
						for (WebElement tr : Trlist) {
							int flag = 0;
							List<WebElement> Thlist = ElementParser.accessParser().getListOfElements("th", tr);
							List<WebElement> Tdlist = ElementParser.accessParser().getListOfElements("td", tr);
							List<WebElement> innertables = null;
							if (!Tdlist.isEmpty()) {
								innertables = Tdlist.get(0).findElements(By.tagName("table"));

								if (innertables.size() > 0) {
									if (innertables.get(0).getAttribute("class").equals("taskinfotable")) {
										List<WebElement> insideTrlist = ElementParser.accessParser()
												.getListOfElements("tr", innertables.get(0));
										List<WebElement> insideThlist = null;
										for (WebElement insidetr : insideTrlist) {
											if (flag == 0) {
												insideThlist = ElementParser.accessParser().getListOfElements("th",
														insidetr);
												thlen = insideThlist.size();
												flag += 1;
											}
											List<WebElement> insideTdlist = ElementParser.accessParser()
													.getListOfElements("td", insidetr);
											tdlen = insideTdlist.size();
											if (tdlen > 1 && thlen > 1 && tdlen == thlen) {
												for (int i = 1; i < tdlen; i++) {
													System.out.println(insideThlist.get(i).getText());
													innermap3.put(insideThlist.get(i).getText(),
															insideTdlist.get(i).getText());
													innermap2.put(insideTdlist.get(0).getText(), innermap3);
													innermap1.put(insideThlist.get(0).getText(), innermap2);
													headerMap.put(Thlist.get(0).getText().trim(), innermap1);
													System.out.println(headerMap);
													innermap1 = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
													innermap2 = new TreeMap<String, TreeMap<String, String>>();
												}
												innermap3 = new TreeMap<String, String>();
											}
											if (tdlen == 1 && thlen == 1 && tdlen == thlen) {
												innermap3.put("value", insideTdlist.get(0).getText());
												innermap2.put(insideThlist.get(0).getText(), innermap3);
												innermap1.put("key", innermap2);
												headerMap.put(Thlist.get(0).getText().trim(), innermap1);
												innermap1 = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
												innermap2 = new TreeMap<String, TreeMap<String, String>>();
												innermap3 = new TreeMap<String, String>();

											}

											else {
//	                            				 flag+=1;
												continue;
											}
										}
									}
								} else {
								}
							}
						}

//	             			   list2= new ArrayList<String>();
//	             			   int row= objTable.getRowCount();
//	                            int col= objTable.getColCountOfRow(row-1);
//	                            if(!objTable.getTextOfCell(0, i1).equals("")){
//	                            list2.add(objTable.getTextOfCell(0, i1));
//	                            }
//	                            else{
//	                         	   list2.add("NONE");
//	                            }
//	                            for(WebElement element : objTable.getElementObjListOfCell(0,1)){
//	                         	   
//	                         	   if(element.getTagName().equals("img")){
//	                         		   list2.add(element.getAttribute("title"));
//	                         	   }
//	                            }
//	                            innermap.put(objTable.getTextOfCell(0,0), list2);
					}
				}
			}
//			 headerMap.put(list.get(i1), innermap);
//				   if(i1==(list.size()-1))
//					   return headerMap;
		}
		return headerMap;
	}

	/**
	 * #############################################################################################################################
	 * For Task Details
	 * 
	 * 
	 * ##############################################################################################################################
	 * 
	 * 
	 * 
	 */
	public TreeMap<String, String> getVRSumarryData(String fileName) {
		List<String> list = new ArrayList<String>();
		List<String> list1 = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
				1);
		Browser.getBrowserInstance().delay(5);
		if (master.UI_REST == "UI") {
			for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if (wb.getAttribute("data-dojo-attach-point") != null
						&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of filename  "
									+ fileName + " .. ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(4);
			for (WebElement element : ElementParser.accessParser().getListOfElements("td",
					ElementParser.accessParser().processElementAsForm("VRTASKDETAILS").getElementObj())) {
				list1.add(element.getText());
			}

			for (WebElement element : ElementParser.accessParser().getListOfElements("th",
					ElementParser.accessParser().processElementAsForm("VRTASKDETAILS").getElementObj())) {
				list.add(element.getText());

			}

			if (list1.size() == list.size()) {
				for (int i = 0; i < list.size(); i++) {
					map.put(list.get(i), list1.get(i));
				}
			}
			return map;
		}

		else if (master.UI_REST == "REST") {
			JSONObject obj = RestApiCaller.accessRestApiCaller().getVRSumarryData(fileName);
			TreeMap<String, String> summaryMap = new TreeMap<>();

			if (obj != null) {
				try {
					JSONArray contentArray = obj.getJSONArray("content");
					for (int i = 0; i < contentArray.length(); i++) {
						JSONObject itemObj = contentArray.getJSONObject(i);
						String key = itemObj.optString("item", "").trim();
						String value = itemObj.optString("value", "").trim();
						value = value.replaceAll("<[^>]*>", "").trim(); // Remove HTML tags

						summaryMap.put(key, value);
					}
				} catch (Exception e) {
					e.printStackTrace();
					TLM.accessTLM().addReport("[vrapi] Exception while parsing summary JSON: " + e.getMessage(), 0);
				}
			} else {
				TLM.accessTLM().addReport("[vrapi] Summary JSON is null", 0);
			}

			return summaryMap;
		} else {
			TLM.accessTLM().addReport("[ERROR] Invalid value for master.UI_REST: " + master.UI_REST, 0);
			return map; // return empty map as fallback
		}
	}

	/**
	 * 
	 * ###################################################################################################
	 * This is the Internal Method
	 * 
	 * #############################################################################################
	 */
	public Map<String, TreeMap<String, ArrayList<String>>> valuereturn(ArrayList<String> list, WebElement parent) {
		ArrayList<String> list2 = null;

		Map<String, TreeMap<String, ArrayList<String>>> headerMap = new HashMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> innermap = new TreeMap<String, ArrayList<String>>();
		for (int i1 = 2; i1 < list.size(); i1++) {
			innermap = new TreeMap<String, ArrayList<String>>();
			for (WebElement wb : ElementParser.accessParser().getListOfElements("div", parent)) {
				if (wb.getAttribute("class") != null
						&& wb.getAttribute("class").equals("dgrid-content ui-widget-content") && wb.isDisplayed()) {
					for (WebElement tableElem : wb.findElements(By.tagName("table"))) {
						if (tableElem.getAttribute("class") != null
								&& tableElem.getAttribute("class").equals("dgrid-row-table")) {
							Table objTable = new Table(tableElem);
							list2 = new ArrayList<String>();
							int row = objTable.getRowCount();
							int col = objTable.getColCountOfRow(row - 1);
							if (!objTable.getTextOfCell(0, i1).equals("")) {
								list2.add(objTable.getTextOfCell(0, i1));
							} else {
								list2.add("NONE");
							}
							for (WebElement element : objTable.getElementObjListOfCell(0, 1)) {

								if (element.getTagName().equals("img")) {
									list2.add(element.getAttribute("title"));
								}
							}
							innermap.put(objTable.getTextOfCell(0, 0), list2);
						}
					}
				}
			}
			headerMap.put(list.get(i1), innermap);
			if (i1 == (list.size() - 1))
				return headerMap;
		}
		return headerMap;
	}

	/*************************************************************************
	 * This API use to Configure Report Display
	 ************************************************************************/
	public void configureReportDisplay(String NewReportTemplate) {
		/********************************************************************
		 * This API use to change report template from Configure Report Display
		 * Parameter : action : NewReportTemplate Usage :
		 * VerificationReport.accessVerificationReport().configureReportDisplay("Audio
		 * and Container Errors Report"); Returns : Nothing
		 ********************************************************************/

		this.objBrowser.objTLM.addReport(
				"ALB [VR :: configureReportDisplay] : API use to change report template from Configure Report Display",
				1);

		if (master.UI_REST == "UI") {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
				try {
					if (elem.getAttribute("data-dojo-attach-point").equals("configReport")) {
						TLM.accessTLM().addReport(
								" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						Browser.getBrowserInstance().delay(2);
						break;
					}
				} catch (Exception e) {
				}
			}
			WebElement webpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();

			for (WebElement elem : ElementParser.accessParser().getListOfElements("option", webpopup)) {
				if (elem.getText().equals(NewReportTemplate)) {
					TLM.accessTLM().addReport(
							" [ REPORT | TESTCASE  ] : Selected < C " + NewReportTemplate
									+ " > option from dropdown ..... ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", webpopup)) {
				if (elem.getAttribute("value") != null
						&& elem.getAttribute("data-dojo-attach-point").equals("submitBtn")) {
					elem.click();
					break;
				}
			}
			Browser.getBrowserInstance().delay(3);
			try {
				SuiteUtility.accessSuiteUtility()
						.clickOnInputButtonUsingValue(SuiteUtility.accessSuiteUtility().getValue("Save"));

			} catch (Exception e) {
			}
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
		} else if (master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().configureReportDisplay(NewReportTemplate);
			WebUtility.accessWebUtility().refreshBrowser();

		}
	}

	/*****************
	 * 
	 * for geting report comment details
	 * 
	 */
//    public void getReportSummaryData(){
//    	
////    	this.objBrowser.objTLM.addReport("ALB [VR :: addReportComment] : API use to add report comments and ratings.", 1);
//    	/** Click on comment tab  */
//    	this.clickRightSectionTab("Comments");	
//    	this.clickRightSectionTab("Comments");	// UI has problem thats why we used double click.
//    	int flag=0;
//    	int col1=0,col2=0,col3=0,col4=0;
//    	TreeMap<String,TreeMap<String,String>> Map = new TreeMap<String,TreeMap<String,String>>();
//    	TreeMap<String,String> InnerMap = new TreeMap<String,String>();
//    	for(WebElement tableElem:ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj())){
//    		Table objTable = new Table(tableElem);
//    		int Row = objTable.getRowCount();
//			int Col = objTable.getColCountOfRow(Row-1);
//    		if(flag==0){
//    			col1=objTable.getColIdxOfHeader("#");
//    			col2 =objTable.getColIdxOfHeader("Comment");
//    			col3=objTable.getColIdxOfHeader("Added by");
//    			col4 =objTable.getColIdxOfHeader("Added on");		
//    		}
//    		flag+=1;
//    		for(int row=0;row<Row;row++){
//    			for(int col=0;col<Col;col++){
//    				InnerMap.put(,objTable.getCellInstance(row,col1));
//    			}
//    			
//    			}
//    			Map.put(col1,InnerMap)
//    		
//			
//					
//					
//			
//			
//    	}
//    	
//    }   	    
//    
	public void AddCommentAtErrorLevel(String fileName, String Synopsis, String Comment) {
		/*
		 ***************************************************************************
		 * Function for Basic Action ActionName :edit,export,copy, dots-three-vertical
		 * :See Description,Rename,PDF :
		 * VerificationReport.accessVerificationReport().AddCommentAtErrorLevel(fileName
		 * ,Node,Comment);
		 *****************************************************************************/
		this.objBrowser.objTLM.addReport(
				"ALB [VerificationReport::AddCommentAtErrorLevel] : This API is used to add comments at erro level ..",
				1);
		Browser.getBrowserInstance().delay(1);
		this.clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of filename  "
										+ fileName + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb1 = elementparser1.getElementObj();
		List<WebElement> list0 = new ArrayList<WebElement>();
		// Rows per page is not working fine so thats why need to change to 200
		list0 = ElementParser.accessParser().getListOfElements("option", wb1);
		for (WebElement elem : list0) {
			if (elem.getText().equals("200")) {
				WebUtility.accessWebUtility().clickElement(elem);
			}
		}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb = elementparser.getElementObj();
		int coumn = -1;
		List<WebElement> tableElement = wb.findElements(By.tagName("table"));
		for (WebElement elem : tableElement) {
			Table objTable1 = new Table(elem);
			coumn = objTable1.getColIdxOfHeader("Description");
			if (coumn != 0) {
				break;
			}
		}
		int flag = 0;
		int Row = 0;
		int Col = 0;
		int found = 0;
		List<WebElement> list = new ArrayList<WebElement>();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
			if (found == 1) {
				break;
			}
			Table objTable = new Table(tableElem);
			if (flag == 0) {
				Row = objTable.getRowCount();
				Col = objTable.getColCountOfRow(Row - 1);
				flag += 1;

			}
			for (int row = 0; row < Row; row++) {
				for (int col = 0; col < Col; col++) {
					if (found == 1) {
						break;
					}
					if (objTable.getCellInstance(row, col).getText().trim().equals(Synopsis)) {
						System.out.println("hi");
						System.out.println(" Row  = " + row);
						System.out.println("Column  = " + (Col - 2));

//						List<WebElement> Action=ElementParser.accessParser().getListOfElements("img", objTable.getCellInstance(row,Col-2));
						List<WebElement> Action = ElementParser.accessParser().getListOfElements("div",
								objTable.getCellInstance(row, Col - 2));
						System.out.println("Action = " + Action);
						if (!Action.isEmpty()) {
							for (WebElement action : Action) {
//								if(action.getAttribute("src").contains("dots-three-vertical.png")){
								if (action.getAttribute("class").contains("dots_three_vertical")) {
									action.click();
									elementparser = ElementParser.accessParser().processElementAsForm("VRACTION_FORM");
									wb = elementparser.getElementObj();
									List<WebElement> tableobjes = ElementParser.accessParser()
											.getListOfElements("table", wb);
									for (WebElement elem : tableobjes) {
										List<WebElement> tdlist = ElementParser.accessParser().getListOfElements("td",
												wb);
										for (WebElement spanelem : tdlist) {
											if (spanelem.getText().trim().equals(
													SuiteUtility.accessSuiteUtility().getValue("Add comment"))) {
												found += 1;
												spanelem.click();
												break;
											}
										}
									}

								}
							}
						}
					}
				}
			}
		}
		ElementParser Popupparse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		WebElement popwb = Popupparse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", popwb)) {
			try {
				if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
//	        			this.driver.switchTo().frame(elem);
					Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
				}
			} catch (Exception e) {
			}
		}
//	    	this.driver.findElement(By.id("dijitEditorBody")).sendKeys(Comment);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody")).sendKeys(Comment);
		/** Click on start for rating. */
		this.objBrowser.getDriverInstance().switchTo().defaultContent();
		ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		WebElement popup = PopUpParse.getElementObj();
		/** Click on Submit button. */

		for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			try {
				if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
					WebUtility.accessWebUtility().SelectElement_MouseOver(Elem);
//	    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Submit Button sucessfully",1,"EQ",
//	    						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();

	}

	public void reportErrorCommentsDetails(String ReportError) {
		TreeMap<String, HashMap<String, String>> headerrmap = new TreeMap<String, HashMap<String, String>>();
		HashMap<String, String> innermap = new HashMap<String, String>();
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("COMMENTCONTAINER");
		WebElement wb1 = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb1)) {
			if (elem.getAttribute("class").equals("commentInnerTab")
					&& elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Error Comments"))) {
				elem.click();
				break;
			}
		}
		elementparser1 = ElementParser.accessParser().processElementAsForm("COMMENTCONTAINER");
		wb1 = elementparser1.getElementObj();
		int headernode = -1;
		int flag = 0;
		ArrayList<String> keys = new ArrayList<String>();
		List<WebElement> list1 = wb1.findElements(By.tagName("table"));
		for (WebElement tableobj : list1) {
			if (flag == 1) {
				break;
			}
			Table objTable1 = new Table(tableobj);
			int Row = objTable1.getRowCount();
			int Col = objTable1.getColCountOfRow(Row - 1);
			headernode = objTable1.getColIdxOfHeader("#");
			int AddedOn = objTable1.getColIdxOfHeader("#");

			if (headernode > -1 && headernode < Col) {
				flag += 1;
				for (int row = 0; row < Row; row++) {
					for (int col = 0; col < Col; col++) {
						if (objTable1.getCellInstance(row, col).getText() != null) {
							keys.add(objTable1.getCellInstance(row, col).getText().trim());
						}
					}
				}
			}
			if (flag == 1) {
				System.out.println(keys);
				System.out.println(list1);
				list1.remove(0);
				System.out.println(list1);
				keys.remove(0);
				keys.remove("");
				System.out.println(keys);
				int tablerow = 0;
				for (WebElement tableElement : list1) {
					tablerow += 1;
					String tbrow = Integer.toString(tablerow);
					Table objTable = new Table(tableobj);
					int Row1 = objTable1.getRowCount();
					int Col1 = objTable1.getColCountOfRow(Row1 - 1);
					for (String elem : keys) {
						for (int row = 0; row < Row1; row++) {
							for (int col = 0; col < Col1; col++) {
								innermap.put(elem, objTable1.getCellInstance(row, col).getText().trim());
							}
						}

					}
					headerrmap.put(tbrow, innermap);
				}
			}
		}
	}

	private boolean isAttribtuePresent(WebElement element, String attribute) {
		Boolean result = false;
		try {
			String value = element.getAttribute(attribute);
			if (value != null) {
				result = true;
			}
		} catch (Exception e) {
		}

		return result;
	}

	private WebElement getListOfParentElement(WebElement elem) {
		WebElement objList = elem.findElement(By.xpath("ancestor::.."));
		if (objList.isDisplayed()) {
			return objList;

		}

		return objList;
	}

//	/*********************************************
//	 * This API is used for getting info for any single node from info tab Usage
//	 * :
//	 * 
//	 * @param filename
//	 * @param NodeName
//	 * @return : It returns the map containing the values inside the node
//	 */
//	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> getVRInfoDataforSingleNode(
//			String filename, String NodeName) {
//		this.objBrowser.objTLM.addReport(
//				"ALB [VerificationReport::getVRSummaryData] : This API is used to get the Data of summary Page of the File through Opening VR ..",
//				1);
//
//		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> headerMap = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>>();
//		this.clickRightSectionTab("Info");
//		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
//			if (wb.getAttribute("data-dojo-attach-point") != null
//					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
//				TLM.accessTLM().addReport(
//						" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of .. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
//		ArrayList<String> list = new ArrayList<String>();
//		String Titlenode = null;
//		ArrayList<WebElement> parentlist = new ArrayList<WebElement>();
//		List<WebElement> Nodelist = ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj());
//		for (WebElement wbElem : Nodelist) {
//			WebElement parent = null;
//			if ( wbElem.getText().equals(NodeName) && wbElem.getAttribute("data-dojo-attach-point")!=null
//					&& wbElem.getAttribute("data-dojo-attach-point").equals("titleNode")
//					&& !wbElem.getText().isEmpty()) {
//				Titlenode = wbElem.getText();
//				System.out.println(Titlenode);
//				parentlist = ElementParser.accessParser().getListOfParentElements(wbElem);
//				list.add(wbElem.getText());
//				for (WebElement parentelem : parentlist) {
// 					if (parentelem.getAttribute("class") != null
//							&& parentelem.getAttribute("class").equals("dijitTitlePane")) {
//						parent = parentelem;
//						break;
//					}
//				}
//			}
//			if (list.size() > 0) {
//				headerMap.put(Titlenode, InfoValuereturn(Titlenode, list, parent));
//				list.clear();
//			}
//		}
//		System.out.println(headerMap);
//		return headerMap;
//	}
//
//   
//

	public HashMap<String, HashMap<String, HashMap<String, String>>> getAllErrors() {
		/***********************************************************
		 * <This API is used get all errors details.> User have to open VR and have to
		 * choose required report template. Usage :
		 * HashMap<String,HashMap<String,HashMap<String,String>>> data =
		 * VerificationReport.accessVerificationReport().getSpecificNodeErrors();
		 ************************************************************/
		this.objBrowser.objTLM
				.addReport("ALB [Accounts :: getSpecificNodeErrors] : This API is used get all errors details.", 1);
		/** Click on Error tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);
		/** Click on Expand Button. **/
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		HashMap<String, HashMap<String, HashMap<String, String>>> data = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement op = elementparserop.getElementObj();
		/** Select option 200. **/
		for (WebElement option : ElementParser.accessParser().getListOfElements("option", op)) {
			if (option.getText().equals("200")) {
				WebUtility.accessWebUtility().clickElement(option);
			}
		}
		/** Get Error data. **/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();

		for (WebElement key : ElementParser.accessParser().getListOfChildElements(wb)) {

			if (null != key.getAttribute("trackname")) {
				System.out.println(key.getAttribute("trackname"));
				HashMap<String, HashMap<String, String>> innerdata = new HashMap<String, HashMap<String, String>>();
				TreeMap<String, Integer> format = new TreeMap<String, Integer>();

				int exit = 0;

				do {
					WebElement newkey = key;
					for (WebElement level1 : ElementParser.accessParser().getListOfDescendantElements(newkey)) {
						if (null != level1.getAttribute("role") && level1.getAttribute("role").equals("region")) {
							int Hash = -1;
							for (WebElement tab : ElementParser.accessParser().getListOfElements("table", level1)) {
								if (Hash == -1) {
									int i = 0;
									for (WebElement th : ElementParser.accessParser().getListOfElements("th", tab)) {
										if (th.getAttribute("class").contains("severity")) {
											if (th.isDisplayed()) {
												format.put("severity", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("number")) {
											if (th.isDisplayed()) {
												format.put("number", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("thumbnailUrl")) {
											if (th.isDisplayed()) {
												format.put("thumbnailUrl", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("errorType")) {
											if (th.isDisplayed()) {
												format.put("errorType", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("synopsis")) {
											if (th.isDisplayed()) {
												format.put("synopsis", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("description")) {
											if (th.isDisplayed()) {
												format.put("description", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("duration")) {
											if (th.isDisplayed()) {
												format.put("duration", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("selectedStartTimeCode")) {
											if (th.isDisplayed()) {
												format.put("selectedStartTimeCode", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("selectedEndTimeCode")) {
											if (th.isDisplayed()) {
												format.put("selectedEndTimeCode", i);
											}
											i += 1;
										}
									}
									System.out.println(format);
									Hash = 1;
								} else {
									HashMap<String, String> level3 = new HashMap<String, String>();
									Table objTable = new Table(tab);
									if (objTable.getColCountOfRow(0) > 4) {
										if (format.containsKey("severity")) {
											level3.put("severity",
													objTable.getCellInstance(0, format.get("severity").intValue())
															.getAttribute("title"));
										}
										if (format.containsKey("description")) {
											level3.put("description",
													objTable.getCellInstance(0, format.get("description").intValue())
															.getText());
										}
										if (format.containsKey("duration")) {
											level3.put("duration", objTable
													.getCellInstance(0, format.get("duration").intValue()).getText());
										}
										if (format.containsKey("errorType")) {
											level3.put("errorType", objTable
													.getCellInstance(0, format.get("errorType").intValue()).getText());
										}
										if (format.containsKey("selectedEndTimeCode")) {
											level3.put("selectedEndTimeCode", objTable
													.getCellInstance(0, format.get("selectedEndTimeCode").intValue())
													.getText());
										}
										if (format.containsKey("selectedStartTimeCode")) {
											level3.put("selectedStartTimeCode", objTable
													.getCellInstance(0, format.get("selectedStartTimeCode").intValue())
													.getText());
										}
										if (format.containsKey("synopsis")) {
											level3.put("synopsis", objTable
													.getCellInstance(0, format.get("synopsis").intValue()).getText());
										}
									}
									try {
										if ((!objTable.getCellInstance(0, format.get("number").intValue()).getText()
												.equals(""))
												&& objTable.getCellInstance(0, format.get("number").intValue())
														.getText() != null) {
											innerdata.put(objTable.getCellInstance(0, format.get("number").intValue())
													.getText(), level3);
										}
									} catch (Exception e) {
									}
								}
							}
						}
					}
					/** Check for new page. **/
					for (WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)) {
						if (null != newpage.getAttribute("class")
								&& newpage.getAttribute("class").contains("dgrid-next")) {
							if (null != newpage.getAttribute("tabindex")
									&& newpage.getAttribute("tabindex").equals("0")) {
								WebUtility.accessWebUtility().clickElement(newpage);
								break;
							} else {
								exit = 1;
								break;
							}
						}
					}
				} while (exit == 0);
				data.put(key.getAttribute("trackname"), innerdata);
				System.out.println(data);
			}
		}
		return data;
	}

	public HashMap<String, HashMap<String, HashMap<String, String>>> getSpecificNodeErrors(String Nodename, int flag) {
		/***********************************************************
		 * <This API is used get all errors details of specific node.> User have to open
		 * VR and have to choose required report template. Parameters : Nodename : "Name
		 * of required node." Usage :
		 * HashMap<String,HashMap<String,HashMap<String,String>>> data =
		 * VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2
		 * Video (ID=2,Parent=2)");
		 ************************************************************/
		this.objBrowser.objTLM.addReport(
				"ALB [Accounts :: getSpecificNodeErrors] : This API is used get all errors details of specific node.",
				1);
		/** Click on Error tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);
		/** Click on Expand Button. **/
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		HashMap<String, HashMap<String, HashMap<String, String>>> data = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement op = elementparserop.getElementObj();
		/** Select option 200. **/
		for (WebElement option : ElementParser.accessParser().getListOfElements("option", op)) {
			if (option.getText().equals("200")) {
				WebUtility.accessWebUtility().clickElement(option);
			}
		}
		/** Get Error data. **/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();

		for (WebElement key : ElementParser.accessParser().getListOfChildElements(wb)) {
			if (null != key.getAttribute("trackname") && key.getAttribute("trackname").equals(Nodename)) {
				System.out.println(key.getAttribute("trackname"));
				HashMap<String, HashMap<String, String>> innerdata = new HashMap<String, HashMap<String, String>>();
				TreeMap<String, Integer> format = new TreeMap<String, Integer>();
				int exit = 0;
				do {
					WebElement newkey = key;
					for (WebElement level1 : ElementParser.accessParser().getListOfDescendantElements(newkey)) {
						if (null != level1.getAttribute("role") && level1.getAttribute("role").equals("region")) {
							int Hash = -1;
							for (WebElement tab : ElementParser.accessParser().getListOfElements("table", level1)) {
								if (Hash == -1) {
									int i = 0;
									for (WebElement th : ElementParser.accessParser().getListOfElements("th", tab)) {
										if (th.getAttribute("class").contains("severity")) {
											if (th.isDisplayed()) {
												format.put("severity", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("number")) {
											if (th.isDisplayed()) {
												format.put("number", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("thumbnailUrl")) {
											if (th.isDisplayed()) {
												format.put("thumbnailUrl", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("errorType")) {
											if (th.isDisplayed()) {
												format.put("errorType", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("synopsis")) {
											if (th.isDisplayed()) {
												format.put("synopsis", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("description")) {
											if (th.isDisplayed()) {
												format.put("description", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("duration")) {
											if (th.isDisplayed()) {
												format.put("duration", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("selectedStartTimeCode")) {
											if (th.isDisplayed()) {
												format.put("selectedStartTimeCode", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("selectedEndTimeCode")) {
											if (th.isDisplayed()) {
												format.put("selectedEndTimeCode", i);
											}
											i += 1;
										}
									}
									System.out.println(format);
									Hash = 1;
								} else {
									HashMap<String, String> level3 = new HashMap<String, String>();
									Table objTable = new Table(tab);
									if (objTable.getColCountOfRow(0) > 4) {
										if (format.containsKey("severity")) {
											objTable.getCellInstance(0, 4).getText();
											level3.put("severity",
													objTable.getCellInstance(0, format.get("severity").intValue())
															.getAttribute("title"));
										}
										if (format.containsKey("description")) {
											level3.put("description",
													objTable.getCellInstance(0, format.get("description").intValue())
															.getText());
										}
										if (format.containsKey("duration")) {
											level3.put("duration", objTable
													.getCellInstance(0, format.get("duration").intValue()).getText());
										}
										if (format.containsKey("errorType")) {
											level3.put("errorType", objTable
													.getCellInstance(0, format.get("errorType").intValue()).getText());
										}
										if (format.containsKey("selectedEndTimeCode")) {
											level3.put("selectedEndTimeCode", objTable
													.getCellInstance(0, format.get("selectedEndTimeCode").intValue())
													.getText());
										}
										if (format.containsKey("selectedStartTimeCode")) {
											level3.put("selectedStartTimeCode", objTable
													.getCellInstance(0, format.get("selectedStartTimeCode").intValue())
													.getText());
										}
										if (format.containsKey("synopsis")) {
											level3.put("synopsis", objTable
													.getCellInstance(0, format.get("synopsis").intValue()).getText());
										}
									}
									try {
										if ((!objTable.getCellInstance(0, format.get("number").intValue()).getText()
												.equals(""))
												&& objTable.getCellInstance(0, format.get("number").intValue())
														.getText() != null) {
											innerdata.put(objTable.getCellInstance(0, format.get("number").intValue())
													.getText(), level3);
										}
									} catch (Exception e) {
									}
								}
							}
						}
					}
					/** Check for new page. **/
					for (WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)) {
						if (null != newpage.getAttribute("class")
								&& newpage.getAttribute("class").contains("dgrid-next")) {
							if (null != newpage.getAttribute("tabindex")
									&& newpage.getAttribute("tabindex").equals("0")) {
								WebUtility.accessWebUtility().clickElement(newpage);
								break;
							} else {
								exit = 1;
								break;
							}
						}
					}
				} while (exit == 0);
				data.put(key.getAttribute("trackname"), innerdata);
				System.out.println(data);
			}
		}
		return data;
	}

	public HashMap<String, HashMap<String, HashMap<String, String>>> getSpecificNodeErrors(String Nodename) {
		/***********************************************************
		 * <This API is used get all errors details of specific node.> User have to open
		 * VR and have to choose required report template. Parameters : Nodename : "Name
		 * of required node." Usage :
		 * HashMap<String,HashMap<String,HashMap<String,String>>> data =
		 * VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2
		 * Video (ID=2,Parent=2)");
		 ************************************************************/
		this.objBrowser.objTLM.addReport(
				"ALB [Accounts :: getSpecificNodeErrors] : This API is used get all errors details of specific node.",
				1);
		this.configureReportDisplay("Detailed Report");
		/** Click on Error tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);
		/** Click on Expand Button. **/
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		HashMap<String, HashMap<String, HashMap<String, String>>> data = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement op = elementparserop.getElementObj();
		/** Select option 200. **/
		for (WebElement option : ElementParser.accessParser().getListOfElements("option", op)) {
			if (option.getText().equals("200")) {
				WebUtility.accessWebUtility().clickElement(option);
			}
		}
		/** Get Error data. **/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();

		for (WebElement key : ElementParser.accessParser().getListOfChildElements(wb)) {
			if (null != key.getAttribute("trackname") && key.getAttribute("trackname").equals(Nodename)) {
				System.out.println(key.getAttribute("trackname"));
				HashMap<String, HashMap<String, String>> innerdata = new HashMap<String, HashMap<String, String>>();
				TreeMap<String, Integer> format = new TreeMap<String, Integer>();
				int exit = 0;
				do {
					WebElement newkey = key;
					for (WebElement level1 : ElementParser.accessParser().getListOfDescendantElements(newkey)) {
						if (null != level1.getAttribute("role") && level1.getAttribute("role").equals("region")) {
							int Hash = -1;
							for (WebElement tab : ElementParser.accessParser().getListOfElements("table", level1)) {
								if (Hash == -1) {
									int i = 0;
									for (WebElement th : ElementParser.accessParser().getListOfElements("th", tab)) {
										if (th.getAttribute("class").contains("severity")) {
											if (th.isDisplayed()) {
												format.put("severity", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("number")) {
											if (th.isDisplayed()) {
												format.put("number", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("thumbnailUrl")) {
											if (th.isDisplayed()) {
												format.put("thumbnailUrl", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("errorType")) {
											if (th.isDisplayed()) {
												format.put("errorType", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("synopsis")) {
											if (th.isDisplayed()) {
												format.put("synopsis", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("description")) {
											if (th.isDisplayed()) {
												format.put("description", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("duration")) {
											if (th.isDisplayed()) {
												format.put("duration", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("selectedStartTimeCode")) {
											if (th.isDisplayed()) {
												format.put("selectedStartTimeCode", i);
											}
											i += 1;
										} else if (th.getAttribute("class").contains("selectedEndTimeCode")) {
											if (th.isDisplayed()) {
												format.put("selectedEndTimeCode", i);
											}
											i += 1;
										}
									}
									System.out.println(format);
									Hash = 1;
								} else {
									HashMap<String, String> level3 = new HashMap<String, String>();
									Table objTable = new Table(tab);
									if (objTable.getColCountOfRow(0) > 4) {
										if (format.containsKey("severity")) {
											objTable.getCellInstance(0, 4).getText();
											level3.put("severity",
													objTable.getCellInstance(0, format.get("severity").intValue())
															.getAttribute("title"));
										}
										if (format.containsKey("description")) {
											level3.put("description",
													objTable.getCellInstance(0, format.get("description").intValue())
															.getText());
										}
										if (format.containsKey("duration")) {
											level3.put("duration", objTable
													.getCellInstance(0, format.get("duration").intValue()).getText());
										}
										if (format.containsKey("errorType")) {
											level3.put("errorType", objTable
													.getCellInstance(0, format.get("errorType").intValue()).getText());
										}
										if (format.containsKey("selectedEndTimeCode")) {
											level3.put("selectedEndTimeCode", objTable
													.getCellInstance(0, format.get("selectedEndTimeCode").intValue())
													.getText());
										}
										if (format.containsKey("selectedStartTimeCode")) {
											level3.put("selectedStartTimeCode", objTable
													.getCellInstance(0, format.get("selectedStartTimeCode").intValue())
													.getText());
										}
										if (format.containsKey("synopsis")) {
											level3.put("synopsis", objTable
													.getCellInstance(0, format.get("synopsis").intValue()).getText());
										}
									}
									try {
										if ((!objTable.getCellInstance(0, format.get("number").intValue()).getText()
												.equals(""))
												&& objTable.getCellInstance(0, format.get("number").intValue())
														.getText() != null) {
											innerdata.put(objTable.getCellInstance(0, format.get("number").intValue())
													.getText(), level3);
										}
									} catch (Exception e) {
									}
								}
							}
						}
					}
					/** Check for new page. **/
					for (WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)) {
						if (null != newpage.getAttribute("class")
								&& newpage.getAttribute("class").contains("dgrid-next")) {
							if (null != newpage.getAttribute("tabindex")
									&& newpage.getAttribute("tabindex").equals("0")) {
								WebUtility.accessWebUtility().clickElement(newpage);
								break;
							} else {
								exit = 1;
								break;
							}
						}
					}
				} while (exit == 0);
				data.put(key.getAttribute("trackname"), innerdata);
				System.out.println(data);
			}
		}
		return data;
	}

	public void actionOnspecificSynopsis(HashMap<String, String> data) {

		/*********************************************************************
		 * HashMap<String,String> data1 = new HashMap<String,String>();
		 * data1.put("synopsis", "The chroma format of the video does not match the
		 * specified criteria."); data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		 * data1.put("ignore", "yes"); data1.put("comment", "New Comment");
		 * data1.put("addmore", "New Add Comment"); Map<String, ArrayList<String>>
		 * windowdata =
		 * VerificationReport.accessVerificationReport().openVRInNewWindow("10
		 * minutes.mxf");
		 * VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		 * 
		 * 
		 * 
		 ***********************************************************************/
		this.objBrowser.objTLM
				.addReport("ALB [Accounts :: actionOnspecificSynopsis] : This API is used for action on synopsis.", 1);
		this.configureReportDisplay("Detailed Report");
		/** Click on Error tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");

		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");

		Browser.getBrowserInstance().delay(5);
		/** Click on Expand Button. **/
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		try {
			ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			WebElement op = elementparserop.getElementObj();
			/** Select option 200. **/
			for (WebElement option : ElementParser.accessParser().getListOfElements("option", op)) {
				if (option.getText().equals("200")) {
					WebUtility.accessWebUtility().clickElement(option);
				}
			}

		} catch (Exception e) {

		}

		/** Get Error data. **/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();

		outter: for (WebElement key : ElementParser.accessParser().getListOfChildElements(wb)) {
			if (null != key.getAttribute("trackname") && key.getAttribute("trackname").equals(data.get("nodename"))) {
				System.out.println(key.getAttribute("trackname"));
				TreeMap<String, Integer> format = new TreeMap<String, Integer>();
				int exit = 0;
				int flag = 0;
				do {
					WebElement newkey = key;
					for (WebElement level1 : ElementParser.accessParser().getListOfDescendantElements(newkey)) {
						if (null != level1.getAttribute("role") && level1.getAttribute("role").equals("region")) {
							int Hash = -1;
							for (WebElement tab : ElementParser.accessParser().getListOfElements("table", level1)) {
								if (Hash == -1) {
									int i = 0;
									for (WebElement th : ElementParser.accessParser().getListOfElements("th", tab)) {
										if (th.getAttribute("class").contains("synopsis")) {
											if (th.isDisplayed()) {
												format.put("synopsis", i);
											}
										}
										i += 1;
									}
									System.out.println(format);
									Hash = 1;
								} else {
									Table objTable = new Table(tab);
									if (objTable.getColCountOfRow(0) > 4) {
										if (format.containsKey("synopsis")) {
											if (objTable.getCellInstance(0, format.get("synopsis").intValue()).getText()
													.trim()
													.equals(SuiteUtility.accessSuiteUtility()
															.getValue("\"" + data.get("synopsis") + "\"")
															.replace("\"", ""))) {
												WebUtility.accessWebUtility().clickElement(
														objTable.getCellInstance(0, format.get("synopsis").intValue()));
												flag = 1;
												break outter;
											}
										}
									}
								}
							}
						}
					}
					/** Check for new page. **/
					for (WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)) {
						if (null != newpage.getAttribute("class")
								&& newpage.getAttribute("class").contains("dgrid-next")) {
							if (null != newpage.getAttribute("tabindex")
									&& newpage.getAttribute("tabindex").equals("0")) {
								WebUtility.accessWebUtility().clickElement(newpage);
								break;
							} else {
								exit = 1;
								break;
							}
						}
					}
				} while (exit == 0 && flag == 0);
				if (flag == 0) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : synopsis is not found...", 1, "EQ", 0, 1);
					return;
				}
			}
		}
		try {
			if (data.get("ignore").equals("yes")) {
				WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("a", pop)) {
					if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("formTableBtnEnabled")
							&& elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Ignore"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Ignore button.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Ignore button.", 0);
		}
		try {
			if (data.get("restore").equals("yes")) {
				WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("a", pop)) {
					if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("formTableBtnEnabled")
							&& elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Restore"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Restore button.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
		} catch (Exception e) {

		}
		if (data.containsKey("comment")) {
			WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", pop)) {
				if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("errDetailInnerTab")) {
					if (elem.getAttribute("data-dojo-attach-point").equals("commentsPane")) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Comment tab.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
			ElementParser Popupparse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popwb = Popupparse.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", popwb)) {
				try {
					if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
//	        			this.driver.switchTo().frame(elem);
						Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
					}
				} catch (Exception e) {
				}
			}
//	    	this.driver.findElement(By.id("dijitEditorBody")).sendKeys(data.get("comment"));
			Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody"))
					.sendKeys(data.get("comment"));
			/** Click on start for rating. */
			this.objBrowser.getDriverInstance().switchTo().defaultContent();
			ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popup = PopUpParse.getElementObj();
			/** Click on Submit button. */
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popup)) {
				try {
					if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Submit Button sucessfully", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
						break;
					}
				} catch (Exception e) {
				}
			}
			if (data.containsKey("addmore")) {
				ElementParser PopUpParse2 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
				WebElement popup2 = PopUpParse2.getElementObj();
				for (WebElement Elem : ElementParser.accessParser().getListOfElements("div", popup2)) {
					try {
						if (null != Elem.getAttribute("class") && Elem.getAttribute("class").equals("commentAddNew")) {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Add new Button sucessfully",
									1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e) {
					}
				}
				ElementParser Popupparse3 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
				WebElement popwb3 = Popupparse3.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", popwb3)) {
					try {
						if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
//		        			this.driver.switchTo().frame(elem);
							Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
						}
					} catch (Exception e) {
					}
				}
//		    	this.driver.findElement(By.id("dijitEditorBody")).sendKeys(data.get("addmore"));
				Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody"))
						.sendKeys(data.get("addmore"));
				/** Click on start for rating. */
				this.objBrowser.getDriverInstance().switchTo().defaultContent();
				ElementParser PopUpParse4 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
				WebElement popup4 = PopUpParse4.getElementObj();
				/** Click on Submit button. */
				for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popup4)) {
					try {
						if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Submit Button sucessfully",
									1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e) {
					}
				}
			}
		}
		/** Close Popup. **/
		ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		WebElement popup = PopUpParse.getElementObj();
		/** Click on Submit button. */
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			try {
				if (null != Elem.getAttribute("title")
						&& Elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Cancel"))) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Close Button sucessfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
	}

	public HashMap<String, HashMap<String, String>> getSpecificErrorDetails(HashMap<String, String> data) {

		/*********************************************************************
		 * 
		 * HashMap<String ,String> data = new HashMap<String ,String>();
		 * data.put("nodename", ""); data.put("synopsis", "");
		 * VerificationReport.accessVerificationReport().getSpecificErrorDetails(data);
		 ***********************************************************************/
		this.objBrowser.objTLM
				.addReport("ALB [Accounts :: actionOnspecificSynopsis] : This API is used for action on synopsis.", 1);
		this.configureReportDisplay("Detailed Report");
		/** Click on Error tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);
		/** Click on Expand Button. **/
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		try {
			ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			WebElement op = elementparserop.getElementObj();
			/** Select option 200. **/
			for (WebElement option : ElementParser.accessParser().getListOfElements("option", op)) {
				if (option.getText().equals("200")) {
					WebUtility.accessWebUtility().clickElement(option);
				}
			}

		} catch (Exception e) {

		}

		/** Get Error data. **/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();

		outter: for (WebElement key : ElementParser.accessParser().getListOfChildElements(wb)) {
			if (null != key.getAttribute("trackname") && key.getAttribute("trackname").equals(data.get("nodename"))) {
				System.out.println(key.getAttribute("trackname"));
				TreeMap<String, Integer> format = new TreeMap<String, Integer>();
				int exit = 0;
				int flag = 0;
				do {
					WebElement newkey = key;
					for (WebElement level1 : ElementParser.accessParser().getListOfDescendantElements(newkey)) {
						if (null != level1.getAttribute("role") && level1.getAttribute("role").equals("region")) {
							int Hash = -1;
							for (WebElement tab : ElementParser.accessParser().getListOfElements("table", level1)) {
								if (Hash == -1) {
									int i = 0;
									for (WebElement th : ElementParser.accessParser().getListOfElements("th", tab)) {
										if (th.getAttribute("class").contains("synopsis")) {
											if (th.isDisplayed()) {
												format.put("synopsis", i);
											}
										}
										i += 1;
									}
									System.out.println(format);
									Hash = 1;
								} else {
									Table objTable = new Table(tab);
									if (objTable.getColCountOfRow(0) > 4) {
										if (format.containsKey("synopsis")) {
											if (objTable.getCellInstance(0, format.get("synopsis").intValue()).getText()
													.equals(SuiteUtility.accessSuiteUtility()
															.getValue("\"" + data.get("synopsis") + "\""))) {
												WebUtility.accessWebUtility().clickElement(
														objTable.getCellInstance(0, format.get("synopsis").intValue()));
												flag = 1;
												break outter;
											}
										}
									}
								}
							}
						}
					}
					/** Check for new page. **/
					for (WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)) {
						if (null != newpage.getAttribute("class")
								&& newpage.getAttribute("class").contains("dgrid-next")) {
							if (null != newpage.getAttribute("tabindex")
									&& newpage.getAttribute("tabindex").equals("0")) {
								WebUtility.accessWebUtility().clickElement(newpage);
								break;
							} else {
								exit = 1;
								break;
							}
						}
					}
				} while (exit == 0 && flag == 0);
				if (flag == 0) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : synopsis is not found...", 1, "EQ", 0, 1);
					return null;
				}
			}
		}
		/** Get details. **/
		HashMap<String, HashMap<String, String>> detail = new HashMap<String, HashMap<String, String>>();
		try {
			ElementParser details = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement dpopup = details.getElementObj();

			for (WebElement Elem : ElementParser.accessParser().getListOfElements("table", dpopup)) {
				try {
					System.out.println(Elem.getAttribute("class"));
				} catch (Exception e) {
				}

				if (null != Elem.getAttribute("class") && Elem.getAttribute("class").equals("errDetailDescTable")) {
					HashMap<String, String> innerdetails = new HashMap<String, String>();
					for (WebElement tr : ElementParser.accessParser().getListOfElements("tr", Elem)) {
						if (tr.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Synopsis"))) {
							for (WebElement str : ElementParser.accessParser().getListOfDescendantElements(tr)) {
								if (str.getAttribute("class").equals("synDescDetail")) {
									innerdetails.put("Synopsis", str.getText());
								}
							}
						} else if (tr.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Description"))) {
							for (WebElement dtr : ElementParser.accessParser().getListOfDescendantElements(tr)) {
								if (dtr.getAttribute("class").equals("synDescDetail")) {
									innerdetails.put("Description", dtr.getText());
								}
							}
						}
					}
					detail.put("Details", innerdetails);
				} else if (null != Elem.getAttribute("class")
						&& Elem.getAttribute("class").equals("errDetailOtherTable")) {
					HashMap<String, String> innerdetails = new HashMap<String, String>();
					for (WebElement tr : ElementParser.accessParser().getListOfElements("tr", Elem)) {
						List<WebElement> tdlist = ElementParser.accessParser().getListOfElements("td", tr);
						innerdetails.put(tdlist.get(0).getText(), tdlist.get(1).getText());
					}
					detail.put("OtherDetails", innerdetails);
				} else if (null != Elem.getAttribute("class")
						&& Elem.getAttribute("class").equals("errDetailTimecodeTable")) {

					int flag = 0;
					for (WebElement tr : ElementParser.accessParser().getListOfElements("tr", Elem)) {
						if (flag == 0) {
							flag = 1;
						} else {
							HashMap<String, String> innerdetails = new HashMap<String, String>();
							List<WebElement> tdlist = ElementParser.accessParser().getListOfElements("td", tr);
							innerdetails.put("Start", tdlist.get(1).getText());
							innerdetails.put("End", tdlist.get(2).getText());
							innerdetails.put("Duration", tdlist.get(3).getText());
							detail.put(tdlist.get(0).getText(), innerdetails);
						}
					}
				}

			}
		} catch (Exception e) {

			return detail;
		}

		/** Close Popup. **/
		ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		WebElement popup = PopUpParse.getElementObj();
		/** Click on Submit button. */
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			try {
				if (null != Elem.getAttribute("title")
						&& Elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Cancel"))) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Close Button sucessfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		return detail;
	}

	public HashMap<String, HashMap<String, String>> getAuditTrial(String TimeRange, String Event) {
		/************************************************************
		 * <This API is used for getting Details of Audit trails.> Usage :
		 * VerificationReport.accessVerificationReport().getAuditTrial("Any", "Ignored
		 * Errors");
		 ************************************************************/
		this.objBrowser.objTLM.addReport(
				"ALB [Accounts :: getAuditTrial] : This API is used for getting Details of Audit trails.", 1);
		HashMap<String, HashMap<String, String>> data = new HashMap<String, HashMap<String, String>>();
		/** Click on Error tab. **/
		Browser.getBrowserInstance().delay(4);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Audit Trail");
		/** Select Time range Filter. **/
		try {
			ElementParser timefilter = ElementParser.accessParser().processElementAsForm("AUDIT_TIME_FILTER");
			WebElement wb1 = timefilter.getElementObj();
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb1)) {
				if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue(TimeRange))) {
					TLM.accessTLM().addReport("[REPORT | getAuditTrial] : Clicked on Time Range Filter. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(Elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
		} catch (Exception e) {
		}
		/** Select Event Filter. **/
		try {
			ElementParser eventfilter = ElementParser.accessParser().processElementAsForm("AUDIT_TRAIL_FILTER_EVENT");
			WebElement wb2 = eventfilter.getElementObj();
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("option", wb2)) {
				if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue(Event))) {
					TLM.accessTLM().addReport("[REPORT | getAuditTrial] : Clicked on Event Filter. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(Elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
		} catch (Exception e) {
		}
		/** Get data. **/
		try {
			int Number = -1;
			int Comment = -1;
			int Addedon = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("TRAIL_LIST").getElementObj())) {
				Table objTable = new Table(elem);
				Number = objTable.getColIdxOfHeader("#");
				Comment = objTable.getColIdxOfHeader("Actions"); // 7.4 CHANGE PREVIOUS I N 7.3 > Comment
				Addedon = objTable.getColIdxOfHeader("Added on");
				if (Number >= 0 && Comment > 0 && Addedon > 0)
					break;
			}
			/* Enter Value in Required Combo. */
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("TRAIL_LIST").getElementObj())) {
				Table objTable = new Table(elemObj);
				HashMap<String, String> innerdata = new HashMap<String, String>();
				try {
					innerdata.put("Comment", objTable.getCellInstance(0, Comment).getText());
					innerdata.put("Added on", objTable.getCellInstance(0, Addedon).getText());
					if (!objTable.getCellInstance(0, Number).getText().equals("#")) {
						data.put(objTable.getCellInstance(0, Number).getText(), innerdata);
					}
				} catch (Exception e) {
				}
			}
		} catch (Exception e) {
		}
		return data;
	}

	public HashMap<String, HashMap<String, String>> getReviewSessions(String Filter) {
		/************************************************************
		 * <This API is used for getting Details of Audit trails.> Usage :
		 * VerificationReport.accessVerificationReport().getAuditTrial("Any", "Ignored
		 * Errors");
		 ************************************************************/
		TLM.accessTLM().addReport(
				"ALB [Review Sessions :: Audit Trail] : This API is used for getting Details of Review Sessions in Audit Trail.",
				1);
		HashMap<String, HashMap<String, String>> data = new HashMap<String, HashMap<String, String>>();
		/** Click on Audit Trail tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Audit Trail");
		/**
		 * Click on Review Sessions.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("AUDITCONTAINER").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("reviewSessionTab")
					&& elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Review Sessions"))) {
				TLM.accessTLM().addReport(
						"[API | VerificationReport : getReviewSession ] : Clicked on Review Sessions Tab.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/** Select Filter. **/
		try {
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("option",
					ElementParser.accessParser().processElementAsForm("REVIEW_SESSION_MAIN").getElementObj())) {
				if (Elem.getText().trim().equalsIgnoreCase(SuiteUtility.accessSuiteUtility().getValue(Filter))) {
					TLM.accessTLM().addReport("[API | VerificationReport : getReviewSession ] : Clicked on DropDown.",
							1, "EQ", WebUtility.accessWebUtility().clickElement(Elem), 1);
					break;
				}
			}
		} catch (Exception e) {
		}
		/** Get data. **/
		try {
			int Session = -1;
			int User = -1;
			int StartTime = -1;
			int Duration = -1;
			String BatonEdition = SuiteUtility.accessSuiteUtility().batonEdition();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("TABLE_DATA").getElementObj())) {
				Table objTable = new Table(elem);
				Session = objTable.getColIdxOfHeader("Session");
				if (BatonEdition.equals("Enterprise Edition")) {
					User = objTable.getColIdxOfHeader("User");
				}
				StartTime = objTable.getColIdxOfHeader("Start Time");
				Duration = objTable.getColIdxOfHeader("Duration");
				if (BatonEdition.equals("Enterprise Edition")) {
					if (Session >= 0 && User > 0 && StartTime > 0 && Duration > 0)
						break;
				} else if (BatonEdition.equals("Standard Edition")) {
					if (Session >= 0 && StartTime > 0 && Duration > 0)
						break;
				}
			}
			/* Enter Value in Required Combo. */
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("TABLE_DATA").getElementObj())) {
				Table objTable = new Table(elemObj);
				HashMap<String, String> innerdata = new HashMap<String, String>();
				try {
					if (BatonEdition.equals("Enterprise Edition")) {
						innerdata.put("User", objTable.getCellInstance(0, User).getText());
					}
					innerdata.put("Start Time", objTable.getCellInstance(0, StartTime).getText());
					innerdata.put("Duration", objTable.getCellInstance(0, Duration).getText());
					if (!objTable.getCellInstance(0, Session).getText()
							.equals(SuiteUtility.accessSuiteUtility().getValue("Session"))) {
						data.put(objTable.getCellInstance(0, Session).getText(), innerdata);
					}
				} catch (Exception e) {
				}
			}
		} catch (Exception e) {
		}
		return data;
	}

	public void ReRunPostQCActions(String Answer) {
		/************************************************************
		 * <This API is used to re run the POST QC during reviewing> Usage :
		 * VerificationReport.accessVerificationReport().ReRunPostQCActions(Just give
		 * the Options YES, NO or Close or FromButton);
		 ************************************************************/

		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopup("Confirm");

		if (elem != null) {
			if (Answer.equalsIgnoreCase("FromButton")) {
				this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up Is found", 1,
						"EQ", elem != null ? 1 : 0, 1);
				SuiteUtility.accessSuiteUtility().closeBatonPopup();
				this.reviewButtonAction("Re-Run Post QC Actions");
			} else {
				if (Answer.equalsIgnoreCase("OK")) {
					this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up Is found", 1,
							"EQ", elem != null ? 1 : 0, 1);
					// click on yes button
					for (WebElement e : ElementParser.accessParser().getListOfElements("input", elem)) {
						if (e.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("OK"))) {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Yes Button sucessfully", 1,
									"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							break;
						}
					}
				} else if (Answer.equalsIgnoreCase("Cancel")) {
					// click on yes button
					this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up Is found", 1,
							"EQ", elem != null ? 1 : 0, 1);
					for (WebElement e : ElementParser.accessParser().getListOfElements("input", elem)) {
						if (e.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Cancel"))) {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on No Button sucessfully", 1,
									"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							break;
						}
					}
				} else if (Answer.equalsIgnoreCase("Close")) {
					this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up Is found", 1,
							"EQ", elem != null ? 1 : 0, 1);
					SuiteUtility.accessSuiteUtility().closeBatonPopup();
				}
			}
		} else {
			this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up Is found", 1, "EQ", 0,
					1);
		}

	}

	public void addEyeBallQCReview(Map<String, Map<String, String>> Data) {
		/*******************************************************************************
		 * <This API is used to add addEyeBallQCReview.> Map<String, Map<String,
		 * String>> Data = new HashMap<String, Map<String, String>>(); Map<String,
		 * String> map = new HashMap<String, String>(); map.put("Start Time:",
		 * "00:00:00:04"); map.put("End Time:", "00:00:00:08"); map.put("Synopsis:",
		 * "The check specified on the Header Type of the AAC audio failed.");
		 * map.put("Description:", "Error for Mpeg"); map.put("Comment:", "Comment for
		 * Mpeg"); Data.put("AV Sync", map);
		 * VerificationReport.accessVerificationReport().addEyeBallQCReview(Data);
		 * 
		 *******************************************************************************/
		this.objBrowser.objTLM.addReport("[ ALB | addEyeBallQCReview ]: This API is used to add addEyeBallQCReview... ",
				1);
		/** Click on Eyeball Review status. **/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			try {
				if (elem.getAttribute("title") != null && elem.getAttribute("title")
						.equals(SuiteUtility.accessSuiteUtility().getValue("Eyeball Review Status"))) {
					TLM.accessTLM().addReport(
							" [ REPORT | TESTCASE  ] : Clicked on < Eyeball Review Status > button  ..... ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		/** Click on Start Review button. **/
		WebElement webpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", webpopup)) {
			try {
				if (elem.getAttribute("value") != null && elem.getAttribute("value")
						.equals(SuiteUtility.accessSuiteUtility().getValue("Start Review"))) {
					TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Start Review > button  ..... ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}

		for (String check : Data.keySet()) {
			ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("MANUAL_REVIEW_TABLE");
			WebElement wb1 = elementparser1.getElementObj();
			/** Click on Add error button. **/
			outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb1)) {
				System.out.println(elem.getText());
				if (elem.getText().trim()
						.contains(SuiteUtility.accessSuiteUtility().getValue(check.replace(":", "")))) {
					System.out.println(elem.getText());
					for (WebElement el : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						System.out.println(el.getAttribute("title"));
						if (el.getAttribute("title") != null && el.getAttribute("title")
								.equals(SuiteUtility.accessSuiteUtility().getValue("Add Error"))) {
							System.out.println(el.getAttribute("title"));
							TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Add error > button of < "
									+ check + "> ..... ", 1, "EQ", WebUtility.accessWebUtility().clickElement(el), 1);
							Browser.getBrowserInstance().delay(3);
							/** Call addManualError function. **/
							this.adderror(Data.get(check));
							break outer;
						}
					}
				}
			}
			ElementParser elementparser9 = ElementParser.accessParser().processElementAsForm("MANUAL_REVIEW_TABLE");
			WebElement wb9 = elementparser9.getElementObj();
			/** Click on Review Pending button. **/
			outer1: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb9)) {
				System.out.println(elem.getText());
				if (elem.getText().trim()
						.contains(SuiteUtility.accessSuiteUtility().getValue(check.replace(":", "")))) {
					System.out.println(elem.getText());
					for (WebElement el : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						System.out.println(el.getAttribute("title"));
						if (el.getAttribute("title") != null && el.getAttribute("title")
								.equals(SuiteUtility.accessSuiteUtility().getValue("Review Pending"))) {
							System.out.println(el.getAttribute("title"));
							TLM.accessTLM()
									.addReport(
											" [ REPORT | TESTCASE  ] : Clicked on < Review Pending > button of < "
													+ check + "> ..... ",
											1, "EQ", WebUtility.accessWebUtility().clickElement(el), 1);
							Browser.getBrowserInstance().delay(3);
							break outer1;
						}
					}
				}
			}
		}

		WebElement webpopup3 = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/** Click on Finish Review Button of Popup. **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", webpopup3)) {
			try {
				if (elem.getAttribute("value") != null && elem.getAttribute("value")
						.equals(SuiteUtility.accessSuiteUtility().getValue("Finish Review"))) {
					TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Finish Review > button  ..... ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		Browser.getBrowserInstance().delay(10);
		/** Close the pop up. **/
		try {
			WebElement webpopup4 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", webpopup4)) {
				try {
					if (elem.getAttribute("value") != null
							&& elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("OK"))) {
						TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < OK > button  ..... ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
					}
				} catch (Exception e) {
				}
			}
		} catch (Exception e) {
		}
	}

	private void adderror(Map<String, String> map) {
		int count = 0;
		int length = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Add New Error");
		for (String key : map.keySet()) {
			System.out.println("KEY IS ::: " + key);
			if (key.equals("Item:")) {
				int flag = 0;
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("\"Item:\""))) {
						for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
								ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
							if (elm.getAttribute("class").contains("dijitDownArrowButton")) {
								WebUtility.accessWebUtility().clickElement(elm);
								flag = 1;
								break outer;
							}
						}
					}
				}
				if (flag == 1) {
					WebElement form1 = ElementParser.accessParser().processElementAsForm("LISTBOX").getElementObj();
					for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form1)) {
						System.out.println();
						if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("option") && (elem
								.getText().contains(SuiteUtility.accessSuiteUtility().getValue(map.get(key))))) {
							elem.click();
							count++;
							break;
						}
					}
				}
			}

			if (key.equals("Severity:")) {
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("option", popup)) {
					if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue(map.get(key)))) {
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
			}
			int flag = 0;
			if (key.equals("Synopsis:")) {
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					System.out.println(elem.getText());
//			if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("\"Synopsis:\"").replace("\"", ""))) {  
					if (elem.getText()
							.contains(SuiteUtility.accessSuiteUtility().getValue("Synopsis").replace("\"", ""))) {
						for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL",
								ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
							System.out.println(elm.getText());
							System.out.println(elm.getTagName());
							if (elm.getTagName().equals("input") && null != elm.getAttribute("placeholder")
									&& elm.getAttribute("placeholder")
											.contains(SuiteUtility.accessSuiteUtility().getValue("Synopsis..."))) {
								elm.click();
								flag = 1;
							}
							if (flag == 1) {
								for (WebElement elm1 : ElementParser.accessParser().getListOfElements("span",
										ElementParser.accessParser().processElementAsForm("DROPDOWN_MENU")
												.getElementObj())) {
									System.out.println(elm1.getText());
									if (elm1.getText().contains(SuiteUtility.accessSuiteUtility()
											.getValue("\"" + map.get(key) + "\"").replace("\"", ""))) {
										elm1.click();
										flag = 2;
										count++;
										System.out.println("successfully selected the synopsis");
										break;
									}
								}
							}
							if (flag == 2) {
								break outer;
							}
						}
					}
				}

			}
			if (!(key.contains("Track:")) && !(key.contains("Item:")) && !(key.contains("Severity:"))
					&& !(key.contains("Synopsis:"))) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					System.out.println(elem.getText());
					if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue(key.replace(":", "")))) {
						if (key.contains("Start Time:") || key.contains("End Time:")) {
							for (WebElement elm : ElementParser.accessParser().getListOfElements("input",
									ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
								if (null != elm.getAttribute("type") && elm.getAttribute("type").contains("text")) {
									elm.clear();
									elm.sendKeys(map.get(key));
									count++;
									break;
								}
							}
						}
						if (key.contains("Description:") || key.contains("Comment:")) {
							for (WebElement elm : ElementParser.accessParser().getListOfElements("textarea",
									ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
								elm.sendKeys(map.get(key));
								count++;
								break;
							}
						}
					}
				}
			}
		}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Add Error");
		WebUtility.accessWebUtility().delayForPageLoad();
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Close");
//	WebUtility.accessWebUtility().selectPopupFormButton(popup, "addErrorBtn");
//	WebUtility.accessWebUtility().selectPopupFormButton(popup, "okBtn");

	}

	public void addManualError(String node, Map<String, String> map) {

		this.objBrowser.objTLM.addReport("[ REPORT | ALB ]: This API is used to add manual error ... ", 1);
		int count = 0;
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		WebElement form = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elem.getAttribute("trackname") && elem.getAttribute("trackname").equals(node)) {
				System.out.println(elem.getAttribute("trackname"));
				for (WebElement elm : ElementParser.accessParser().getListOfElements("div", elem)) {
					if (null != elm.getAttribute("class")
							&& elm.getAttribute("class").contains("trackErrorActionIcon")) {
						elm.click();
						try {
							elm.click();
						} catch (Exception e) {
						}

						TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on the track icon", 1);
						break outer;
					}
				}
			}
		}
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Add error"))) {
				elm.click();
				TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on Add Error", 1);
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (String key : map.keySet()) {
			System.out.println("KEY IS ::: " + key);
			if (key.equals("Item:")) {
				int flag = 0;
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Item:"))) {
						for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
								ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
							if (elm.getAttribute("class").contains("dijitDownArrowButton")) {
								WebUtility.accessWebUtility().clickElement(elm);
								flag = 1;
								break outer;
							}
						}
					}
				}
				if (flag == 1) {
					WebElement form1 = ElementParser.accessParser().processElementAsForm("LISTBOX").getElementObj();
					for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form1)) {
						System.out.println();
						if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("option")
								&& (elem.getText().contains(map.get(key)))) {
							elem.click();
							count++;
							break;
						}
					}
				}
			}

			if (key.equals("Severity:")) {
				int flag3 = 0;
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Severity"))) {
						for (WebElement elm : ElementParser.accessParser().getListOfElements("select",
								ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
							if (null != elm.getAttribute("name") && elm.getAttribute("name").contains("errSeverity")) {
								WebUtility.accessWebUtility().clickElement(elm);
								flag3 = 1;
								break outer;
							}
						}
					}
				}
				if (flag3 == 1) {
					WebDriver driver = Browser.getBrowserInstance().getDriverInstance();
					WebElement form3 = driver.findElement(By.xpath("//div[@class='templateselect']"));
					for (WebElement elem : ElementParser.accessParser().getListOfElements("option", form3)) {
						if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("option") && (elem
								.getText().contains(SuiteUtility.accessSuiteUtility().getValue(map.get(key))))) {
							elem.click();
							System.out.println("SUCCESSFULLY SELECTED !!!!!! ");
							count++;
							break;
						}
					}
				}
			}
			int flag = 0;
			if (key.equals("Synopsis:")) {
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					System.out.println(
							"****" + SuiteUtility.accessSuiteUtility().getValue("Synopsis").replace("\"", "") + "****");
					System.out.println("###" + elem.getText() + "###");
					System.out.println("value=" + elem.getText()
							.contains(SuiteUtility.accessSuiteUtility().getValue("\"Synopsis:\"").replace("\"", "")));
					System.out.println("value1=" + elem.getText().contains("概要 :"));
					System.out.println("value2=" + elem.getText().contains("概要:"));
					System.out.println("value3=" + elem.getText().contains("概要: "));
					if (elem.getText()
							.contains(SuiteUtility.accessSuiteUtility().getValue("Synopsis").replace("\"", ""))) {
						for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL",
								ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
							if (elm.getTagName().equals("input") && null != elm.getAttribute("placeholder")
									&& elm.getAttribute("placeholder")
											.contains(SuiteUtility.accessSuiteUtility().getValue("Synopsis..."))) {
								elm.click();
								flag = 1;
							}
							if (flag == 1) {
								for (WebElement elm1 : ElementParser.accessParser().getListOfElements("span",
										ElementParser.accessParser().processElementAsForm("DROPDOWN_MENU")
												.getElementObj())) {
									if (elm1.getText().contains(SuiteUtility.accessSuiteUtility()
											.getValue("\"" + map.get(key) + "\"").replace("\"", ""))) {
										elm1.click();
										flag = 2;
										count++;
										System.out.println("successfully selected the synopsis");
										break;
									}
								}
							}
							if (flag == 2) {
								break outer;
							}
						}
					}
				}

			}
			if (!(key.contains("Track:")) && !(key.contains("Item:")) && !(key.contains("Severity:"))
					&& !(key.contains("Synopsis:"))) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue(key.replace(":", "")))) {
						if (key.contains("Start Time:") || key.contains("End Time:")) {
							for (WebElement elm : ElementParser.accessParser().getListOfElements("input",
									ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
								if (null != elm.getAttribute("type") && elm.getAttribute("type").contains("text")) {
									elm.clear();
									elm.sendKeys(map.get(key));
									count++;
									break;
								}
							}
						}
						if (key.contains("Description:") || key.contains("Comment:")) {
							for (WebElement elm : ElementParser.accessParser().getListOfElements("textarea",
									ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
								elm.sendKeys(map.get(key));
								count++;
								break;
							}
						}
					}
				}
			}
		}
		if (objBrowser.isAPIStepMarkPresent(1)) {
			System.out.println("Click on add error button.");
			WebUtility.accessWebUtility().selectPopupFormButton(popup, "addErrorBtn");
			return;
		}
		SuiteUtility.accessSuiteUtility()
				.ClickOnAnyButtonOnBatonPopUp(SuiteUtility.accessSuiteUtility().getValue("Add Error"));
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility()
				.ClickOnAnyButtonOnBatonPopUp(SuiteUtility.accessSuiteUtility().getValue("Close"));
//		WebUtility.accessWebUtility().selectPopupFormButton(popup, "addErrorBtn");
//		WebUtility.accessWebUtility().selectPopupFormButton(popup, "okBtn");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		if(master.UI_REST.equals("REST")) {	
			VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		}

	}

	/*********************************************************************
	 * THIS API IS USED TO TAKE ACTION ON PARTICULAR SYNOPSIS ON VR SUCH AS IGNORE,
	 * RESTORE OR ADD COMMENT....
	 * 
	 * Pre-Requisite: 1. VR should open before calling this API. 2. Review should
	 * start before calling this API.
	 * 
	 * To select "Ignore this option" on a particular synopsis: HashMap<String
	 * ,String> data = new HashMap<String ,String>(); data.put("nodename", "BWF
	 * Audio (ID=3,Parent=2)"); data.put("synopsis", "The number of audio channels
	 * does not match the specified criteria.");
	 * VerificationReport.accessVerificationReport().actionOnSynopsisLevelOnReview(data,
	 * "Ignore this error", null);
	 * 
	 * To select "Restore this option" on a particular synopsis : (This option is
	 * available only if that particular synopsis has been ignored previously!!!):
	 * HashMap<String ,String> data = new HashMap<String ,String>();
	 * data.put("nodename", "BWF Audio (ID=3,Parent=2)"); data.put("synopsis", "The
	 * number of audio channels does not match the specified criteria.");
	 * VerificationReport.accessVerificationReport().actionOnSynopsisLevelOnReview(data,
	 * "Restore this error", null);
	 * 
	 * To select "Add Comment" on a particular synopsis: HashMap<String ,String>
	 * data = new HashMap<String ,String>(); data.put("nodename", "BWF Audio
	 * (ID=3,Parent=2)"); data.put("synopsis", "The number of audio channels does
	 * not match the specified criteria.");
	 * VerificationReport.accessVerificationReport().actionOnSynopsisLevelOnReview(data,
	 * "Add comment", "Random Comment");
	 ***********************************************************************/
	public void actionOnSynopsisLevelForReview(HashMap<String, String> data, String Action, String Comment) {
		this.configureReportDisplay("Detailed Report");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Click on Expand Button. **/
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}

		ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement op = elementparserop.getElementObj();
		/** Select option 200. **/
		for (WebElement option : ElementParser.accessParser().getListOfElements("option", op)) {
			if (option.getText().equals("200")) {
				WebUtility.accessWebUtility().clickElement(option);
			}
		}

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();
		outer: for (WebElement key : ElementParser.accessParser().getListOfChildElements(wb)) {
			if (null != key.getAttribute("trackname") && key.getAttribute("trackname").equals(data.get("nodename"))) {
				TreeMap<String, Integer> format = new TreeMap<String, Integer>();
				int exit = 0;
				int flag = 0;
				do {
					WebElement newkey = key;
					for (WebElement level1 : ElementParser.accessParser().getListOfDescendantElements(newkey)) {
						if (null != level1.getAttribute("role") && level1.getAttribute("role").equals("region")) {
							int Hash = -1;
							for (WebElement tab : ElementParser.accessParser().getListOfElements("table", level1)) {
								if (Hash == -1) {
									int i = 0;
									for (WebElement th : ElementParser.accessParser().getListOfElements("th", tab)) {
										if (th.getAttribute("class").contains("synopsis")) {
											if (th.isDisplayed()) {
												format.put("synopsis", i);
											}
										}
										i += 1;
									}
									System.out.println(format);
									Hash = 1;
								} else {
									Table objTable = new Table(tab);
									if (objTable.getColCountOfRow(0) > 4) {
										if (format.containsKey("synopsis")) {
											if (objTable.getCellInstance(0, format.get("synopsis").intValue()).getText()
													.equals(SuiteUtility.accessSuiteUtility()
															.getValue("\"" + data.get("synopsis").trim() + "\"")
															.replace("\"", ""))) {
												int column = objTable.getColCountOfRow(0);
												for (int i = 0; i < column; i++) {
													// List<WebElement> option =
													// ElementParser.accessParser().getListOfElements("img",
													// objTable.getCellInstance(0,i));
													List<WebElement> option = ElementParser.accessParser()
															.getListOfElements("div", objTable.getCellInstance(0, i));
													if (!option.isEmpty()) {
														for (WebElement elem : option) {
															// if(elem.getAttribute("src").contains("dots-three-vertical.png")){
															if (elem.getAttribute("class")
																	.contains("dots_three_vertical")) {
																JavascriptExecutor exc = (JavascriptExecutor) objBrowser
																		.getDriverInstance();
																exc.executeScript("arguments[0].scrollIntoView();",
																		elem);
																Browser.getBrowserInstance().delay(2);
																elem.click();
																WebElement tempPopup = null;
																for (WebElement el : CommonUtility
																		.getListOfElements("BATON_POPUP")) {
																	if (el.isDisplayed()) {
																		tempPopup = el;
																		break;
																	}
																}
																if (tempPopup != null) {
																	TLM.accessTLM().addReport(
																			"[ REPORT | actionOnSynopsisLevelForReview ] : Popup opens up on first click. ",
																			1);
																	Browser.getBrowserInstance().delay(2);
																	SuiteUtility.accessSuiteUtility()
																			.closeBatonPopupNew();
																}
																Browser.getBrowserInstance().delay(2);
																elem.click();
																Browser.getBrowserInstance().delay(2);
																wb = ElementParser.accessParser()
																		.processElementAsForm("VRACTION_FORM")
																		.getElementObj();
																List<WebElement> tdlist = ElementParser.accessParser()
																		.getListOfElements("td", wb);
																for (WebElement spanelem : tdlist) {
																	String synopsis_action = spanelem.getText().trim();
																	/**
																	 * Condition to Ignore Error (Pre-Requisite: Error
																	 * should be Restored previously.
																	 */
																	if (Action.equals("Ignore this error")
																			&& synopsis_action.equals(SuiteUtility
																					.accessSuiteUtility()
																					.getValue("Ignore this error"))
																			&& Comment == null) {
																		TLM.accessTLM().addReport(
																				" [ REPORT | VR ] : Clicked on < Ignore this error > option ....... ",
																				1, "EQ", WebUtility.accessWebUtility()
																						.clickElement(spanelem),
																				1);
																		Browser.getBrowserInstance().delay(5);
																		WebElement wb1 = ElementParser.accessParser()
																				.processElementAsForm("VRREPORTERROR")
																				.getElementObj();
																		int error_strike = 0;
																		for (WebElement elem1 : ElementParser
																				.accessParser()
																				.getListOfElements("table", wb1)) {
																			if (elem1.getAttribute("class").equals(
																					"dgrid-row-table dgrid-row-ignored")) {
																				error_strike = 1;
																			}
																		}
																		TLM.accessTLM().addReport(
																				" [ REPORT | VR ] : Errors has been ignored successfully ....... ",
																				1, "EQ", error_strike, 1);
																		break outer;
																	}
																	/**
																	 * Condition to Restore Error (Pre-Requisite: Error
																	 * should be ignored previously.
																	 */
																	else if (Action.equals("Restore this error")
																			&& synopsis_action.equals(SuiteUtility
																					.accessSuiteUtility()
																					.getValue("Restore this error"))
																			&& Comment == null) {
																		TLM.accessTLM().addReport(
																				" [ REPORT | VR ] : Clicked on < Restore this error > option ....... ",
																				1, "EQ", WebUtility.accessWebUtility()
																						.clickElement(spanelem),
																				1);
																		Browser.getBrowserInstance().delay(10);
																		WebElement wb1 = ElementParser.accessParser()
																				.processElementAsForm("VRREPORTERROR")
																				.getElementObj();
																		int error_strike = 0;
																		for (WebElement elem1 : ElementParser
																				.accessParser()
																				.getListOfElements("table", wb1)) {
																			if (elem1.getAttribute("class").equals(
																					"dgrid-row-table dgrid-row-ignored")) {
																				error_strike = 1;
																			}
																		}
																		TLM.accessTLM().addReport(
																				" [ REPORT | VR ] : Errors has been restored successfully ....... ",
																				1, "EQ", error_strike, 0);
																		break outer;
																	}
																	/** Condition to Add Comment on Synopsis level. */
																	else if (Action.equals("Add comment")
																			&& synopsis_action.equals(
																					SuiteUtility.accessSuiteUtility()
																							.getValue("Add comment"))
																			&& Comment != null) {
																		TLM.accessTLM().addReport(
																				" [ REPORT | VR ] : Clicked on < Add comment > option ....... ",
																				1, "EQ", WebUtility.accessWebUtility()
																						.clickElement(spanelem),
																				1);
																		WebElement popwb = SuiteUtility
																				.accessSuiteUtility().getBatonPopup();
																		/** Switch to iFrame to enter comment. */
																		for (WebElement ele : ElementParser
																				.accessParser()
																				.getListOfElements("iframe", popwb)) {
																			try {
																				if (ele.getAttribute("class")
																						.equals("dijitEditorIFrame")) {
																					this.objBrowser.getDriverInstance()
																							.switchTo().frame(ele);
																				}
																			} catch (Exception e) {
																			}
																		}
																		wb = ElementParser.accessParser()
																				.processElementAsForm("IFRAME")
																				.getElementObj();
																		for (WebElement ELEM : ElementParser
																				.accessParser()
																				.getListOfElements("ALL", wb)) {
																			if (ELEM.getAttribute("contenteditable")
																					.equals("true")) {
																				TLM.accessTLM().addReport(
																						" [ REPORT | VR ] : < "
																								+ Comment
																								+ " > has been entered into the textbox ....... ",
																						1, "EQ",
																						WebUtility.accessWebUtility()
																								.setElementText(ELEM,
																										Comment),
																						1);
																				break;
																			}
																		}
																		/** Switch back to Top Window. */
																		this.objBrowser.getDriverInstance().switchTo()
																				.defaultContent();
																		popwb = SuiteUtility.accessSuiteUtility()
																				.getBatonPopup();
																		/** Click on Submit button. */
																		for (WebElement Elem : ElementParser
																				.accessParser()
																				.getListOfElements("a", popwb)) {
																			try {
																				if (Elem.getText()
																						.equals(SuiteUtility
																								.accessSuiteUtility()
																								.getValue("Submit"))) {
																					TLM.accessTLM().addReport(
																							" [ REPORT | VR ] : Clicked on Submit Button sucessfully",
																							1, "EQ",
																							WebUtility
																									.accessWebUtility()
																									.clickElement(
																											Elem) == 1
																													? 1
																													: 0,
																							1);
																					Browser.getBrowserInstance()
																							.delay(10);
																					/** Close Popup. **/
																					// TODO method stub
																					// Close pop up needs to be handled
																					// in future as close button is not
																					// getting visible.
																					WebUtility.accessWebUtility()
																							.refreshBrowser();
																					break outer;
																				}
																			} catch (Exception e) {
																			}
																		}

																	}

																}
															}
														}
													}
												}

												flag = 1;
												break outer;
											}
										}
									}
								}
							}
						}
					}

					/** Check for new page. **/
					for (WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)) {
						if (null != newpage.getAttribute("class")
								&& newpage.getAttribute("class").contains("dgrid-next")) {
							if (null != newpage.getAttribute("tabindex")
									&& newpage.getAttribute("tabindex").equals("0")) {
								WebUtility.accessWebUtility().clickElement(newpage);
								break;
							} else {
								exit = 1;
								break;
							}
						}
					}
				} while (exit == 0 && flag == 0);
				if (flag == 0) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : synopsis is not found...", 1, "EQ", 0, 1);
				}
			}
		}
		Browser.getBrowserInstance().delay(3);
	}

	/*********************************************************************
	 * THIS API IS USED TO TAKE ACTION ON PARTICULAR COMMENT ON COMMENT TAB EDIT OR
	 * DELETE....
	 * 
	 * Pre-Requisite: 1. VR should open before calling this API. 2. Review should
	 * start before calling this API. 3. A comment should be added previously
	 * 
	 * < To Edit >
	 * VerificationReport.accessVerificationReport().actionOnError("Edit","POS_GUI_R1045_Error_Comment","POS_GUI_R1045_Error_Comment_Updated");
	 * < To Delete Comment : Pass new_comment as null>
	 * VerificationReport.accessVerificationReport().actionOnError("Delete","POS_GUI_R1045_Error_Comment_Updated",null);
	 ***********************************************************************/

	public void actionOnError(String Action, String old_comment, String new_comment) {
//	private WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), 30);
//	wait.until(ExpectedConditions.elementToBeClickable(tabObj));
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("COMMENTCONTAINER");
		WebElement wb1 = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb1)) {
			if (elem.getAttribute("class").equals("commentInnerTab") && elem.getText().equals("Error Comments")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on < Error Comments > ...", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}

		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("COMMENTCONTAINER").getElementObj())) {
			if (elem.getAttribute("class").equals("dgrid-row-table")) {
				for (WebElement td_elem : ElementParser.accessParser().getListOfElements("td", elem)) {
					if (td_elem.getAttribute("class").equals("dgrid-cell dgrid-column-1 field-comment")
							&& td_elem.getText().equals(old_comment)) {
						List<WebElement> td_sib = ElementParser.accessParser()
								.getListOfFollowingSiblingElements(td_elem);
						if (td_sib.get(td_sib.size() - 1).getAttribute("class")
								.equals("dgrid-cell dgrid-column-4 field-actions")) {
//							for (WebElement img_elem : ElementParser.accessParser().getListOfElements("img", td_sib.get(td_sib.size()-1)))
							for (WebElement img_elem : ElementParser.accessParser().getListOfElements("div",
									td_sib.get(td_sib.size() - 1))) {
//								if(img_elem.getAttribute("src").contains("dots-three-vertical.png")){
//									if(img_elem.getAttribute("class").contains("dots_three_vertical")){
								if (img_elem.getAttribute("class").contains("dots-three-vertical")) {
									if (SuiteUtility.accessSuiteUtility().getBatonPopup() != null) {
										SuiteUtility.accessSuiteUtility().closeBatonPopup();
									}
									WebUtility.accessWebUtility().clickElement(img_elem);
									wb1 = ElementParser.accessParser().processElementAsForm("VRACTION_FORM")
											.getElementObj();
									List<WebElement> tdlist = ElementParser.accessParser().getListOfElements("td", wb1);
									for (WebElement spanelem : tdlist) {
										String comment_action = spanelem.getText().trim();
										if (comment_action
												.equalsIgnoreCase(SuiteUtility.accessSuiteUtility().getValue("Delete"))
												&& Action.equalsIgnoreCase("Delete") && new_comment == null) {
											TLM.accessTLM().addReport(
													" [ REPORT | VR ] : Clicked on < Delete > option ....... ", 1, "EQ",
													WebUtility.accessWebUtility().clickElement(spanelem), 1);
											// as no confirmation pop up appears, therefore putting delay for deletion
											// successfully!!
											Browser.getBrowserInstance().delay(10);
											break outer;
										}
										if (comment_action
												.equalsIgnoreCase(SuiteUtility.accessSuiteUtility().getValue("Edit"))
												&& Action.equalsIgnoreCase("Edit") && new_comment != null) {

											TLM.accessTLM().addReport(
													" [ REPORT | VR ] : Clicked on < Edit > option ....... ", 1, "EQ",
													WebUtility.accessWebUtility().clickElement(spanelem), 1);
											WebElement popwb = SuiteUtility.accessSuiteUtility().getBatonPopup();
											// ** Switch to iFrame to enter comment. *//*
											for (WebElement ele : ElementParser.accessParser()
													.getListOfElements("iframe", popwb)) {
												try {
													if (ele.getAttribute("class").equals("dijitEditorIFrame")) {
														this.objBrowser.getDriverInstance().switchTo().frame(ele);
													}
												} catch (Exception e) {
												}
											}
											wb1 = ElementParser.accessParser().processElementAsForm("IFRAME")
													.getElementObj();
											for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL",
													wb1)) {
												if (ELEM.getAttribute("contenteditable").equals("true")) {
													TLM.accessTLM()
															.addReport(" [ REPORT | VR ] : < " + new_comment
																	+ " > has been entered into the textbox ....... ",
																	1, "EQ", WebUtility.accessWebUtility()
																			.setElementText(ELEM, new_comment),
																	1);
													break;
												}
											}
											// ** Switch back to Top Window. *//*
											this.objBrowser.getDriverInstance().switchTo().defaultContent();
											popwb = SuiteUtility.accessSuiteUtility().getBatonPopup();
											// ** Click on Submit button. *//*
											for (WebElement Elem : ElementParser.accessParser().getListOfElements("a",
													popwb)) {
												try {
													if (Elem.getText().equals(
															SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
														TLM.accessTLM().addReport(
																" [ REPORT | VR ] : Clicked on Submit Button sucessfully",
																1, "EQ",
																WebUtility.accessWebUtility().clickElement(Elem) == 1
																		? 1
																		: 0,
																1);
														Browser.getBrowserInstance().delay(10);
														// ** Close Popup. **//*
														// TODO method stub
														// Close pop up needs to be handled in future as close button is
														// not getting visible.
														WebUtility.accessWebUtility().refreshBrowser();
														break outer;
													}
												} catch (Exception e) {
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
	}

	/************************************************************
	 * <This API is used to get the values of the Tabs- Info, Error, Summary when
	 * user compare two files > TreeMap<String, String> TracksMap = new
	 * TreeMap<String, String>(); TracksMap.put("TrackName", "Give the Name of track
	 * you want to compare and have its details"); TracksMap.put("Info", "Yes");
	 * TracksMap.put("Errors", "Yes"); TracksMap.put("Summary", "Yes"); As per your
	 * need you can add Tracksmap.put for Info, Error and Summary, if you only want
	 * Info tab details than only use TracksMap.put("Info", "Yes");
	 * 
	 * Usage :
	 * VerificationReport.accessVerificationReport().CompareVRofTwoFiles(FileName1,
	 * FIleName2,TracksMap); Save the details in the Map TreeMap<String,
	 * TreeMap<String, TreeMap<String, TreeMap<String, String>>>>
	 ************************************************************/
	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> CompareVRofTwoFiles(
			String FileName1, String FileName2, TreeMap<String, String> tracksMap) {

		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> data = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>();

		String track = tracksMap.get("TrackName");
		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().setCheckBox(objBrowser.getDriverInstance().findElement(
//				By.xpath("//tr[contains(.,'File')]//input[@type='checkbox']")) ,1);
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File");
		if (chkbox != null) {
			TLM.accessTLM().addReport("Checkbox to select files is found. ", 1);
			if (!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[API | VerificationReport] : Clicking on checkbox. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(2);
				if (!chkbox.isSelected()) {
					TLM.accessTLM().addReport("[API | VerificationReport] : Clicking on checkbox ONCE AGAIN. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(chkbox), 1);
					Browser.getBrowserInstance().delay(2);
				}
			}
		} else {
			TLM.accessTLM().addReport("Checkbox to select files is NOT FOUND. ", 1, "EQ", 1, 0);
		}

		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		// Click On Compare Button
		Browser.getBrowserInstance().delay(2);
		// SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Compare");
		WebUtility.accessWebUtility().selectFormButton(null, "Compare");

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("a", wb)) {
			System.out.println(e.getText().trim());
			if (e.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Compare Reports"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking on " + e.getText() + " button for Compare Reports Files", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);

		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		if (!tracksMap.containsKey("LeftNode")) {
			// Click on the Compare Task

			System.out.println(track);
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("COMPARE_REPORTPANE").getElementObj())) {
				System.out.println(elemObj.getAttribute("href"));
				if (elemObj.getAttribute("href").contains(track)) {
					elemObj.click();
					break;
				}
			}
		}

		if (tracksMap.containsKey("LeftNode")) {
			/** Left node select. **/
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("span",
					ElementParser.accessParser().processElementAsForm("VR_LEFTBAR").getElementObj())) {
				if (elemObj.getText() != null && elemObj.getText().trim().equals(tracksMap.get("LeftNode"))) {
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Left Node" + " .. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elemObj), 1);
					break;
				}
			}
			/** Right node select. **/
			for (WebElement elemObjright : ElementParser.accessParser().getListOfElements("span",
					ElementParser.accessParser().processElementAsForm("VR_RIGHTBAR").getElementObj())) {
				if (elemObjright.getText() != null
						&& elemObjright.getText().trim().equals(tracksMap.get("RightNode"))) {
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Right Node" + " .. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elemObjright), 1);
					//
					break;
				}
			}
			for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
//						ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
						&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("compareSelectedBtn")) {
					this.objBrowser.objTLM.addReport(
							" [ REPORT | TestCase ] : 'Clicked On Compare Selected Button" + " .. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
					break;
				}
			}
		}
		System.out.println("added");
		if (tracksMap.containsKey("Info")) {
			/** Click on info tab. **/
			int FieldCol = -1;
			int HashCol = -1;
			int LeftCol = -1;
			int RightCol = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				Table objTable = new Table(elem);
				FieldCol = objTable.getColIdxOfHeader("Field");
				LeftCol = objTable.getColIdxOfHeader("Left");
				RightCol = objTable.getColIdxOfHeader("Right");
				HashCol = objTable.getColIdxOfHeader("#.");
				if (FieldCol > 0 && LeftCol > 0 && RightCol > 0 && HashCol == 0) {
					break;
				}
			}
			/** Get data from table. **/

			TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
			outerloop: for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table", ElementParser
					.accessParser().processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {

				Table objTable = new Table(elemObj);
				System.out.println(objTable.getRowCount());
				if (objTable.getRowCount() > 0) {

					for (int row = 1; row < objTable.getRowCount(); row++) {
						TreeMap<String, String> innerinfo = new TreeMap<String, String>();
						innerinfo.put("Field", objTable.getCellInstance(row, FieldCol).getText());
						innerinfo.put("Left", objTable.getCellInstance(row, LeftCol).getText());
						innerinfo.put("Right", objTable.getCellInstance(row, RightCol).getText());
						countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(), innerinfo);
					}
					break outerloop;
				}
			}

			TreeMap<String, TreeMap<String, TreeMap<String, String>>> value = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
			value.put("Info", countinnerinfo);
			data.put("Infotable", value);
			this.objBrowser.objTLM.addReport(
					" [ REPORT | TestCase ] : Getting all the Info for comparing the VR. Data :  " + data, 1);
			System.out.println(data);
		}

		if (tracksMap.containsKey("Errors")) {
			int mainflag = 0;
			TreeMap<String, TreeMap<String, TreeMap<String, String>>> value = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				if (elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Errors"))) {
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Errors tab" + " .. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}

			outer: for (WebElement elem1 : ElementParser.accessParser().getListOfElements("ALL", ElementParser
					.accessParser().processElementAsForm("COMPARE_REPORTPANE_Errors_DETAILS").getElementObj())) {
				if (elem1.getAttribute("class") != null && elem1.getText().contains("Common errors")
						&& elem1.getAttribute("class") != null
						&& elem1.getAttribute("class").equals("dijitTitlePane")) {
					mainflag++;
					// TO-DO
					for (WebElement eleminner : ElementParser.accessParser().getListOfDescendantElements(elem1)) {
						if (eleminner.getTagName().equals("table")) {
							int FieldCol = -1;
							int HashCol = -1;
							int LeftCol = -1;
							int RightCol = -1;
							Table objTable = new Table(eleminner);
							FieldCol = objTable.getColIdxOfHeader("Synopsis");
							LeftCol = objTable.getColIdxOfHeader("Start");
							RightCol = LeftCol + 1;
							HashCol = objTable.getColIdxOfHeader("#.");
							if (FieldCol > 0 && LeftCol > 0 && RightCol > 0 && HashCol == 0) {
								// break;
								// }

								/** Get data from table. **/
								System.out.println(objTable.getRowCount());
								if (objTable.getRowCount() > 0) {
									TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
									for (int row = 1; row < objTable.getRowCount(); row++) {
										TreeMap<String, String> innerinfo = new TreeMap<String, String>();
										try {
											innerinfo.put("Synopsis",
													objTable.getCellInstance(row, FieldCol).getText());
										} catch (Exception e) {
										}
										try {
											innerinfo.put("Start TimeCode Left ",
													objTable.getCellInstance(row, LeftCol).getText());
										} catch (Exception e) {
										}
										try {
											innerinfo.put("Start TimeCode Right ",
													objTable.getCellInstance(row, RightCol).getText());
										} catch (Exception e) {
										}
										try {
											countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(),
													innerinfo);
										} catch (Exception e) {
										}
									}

									value.put("Common errors", countinnerinfo);
									data.put("Errors", value);
									System.out.println(data);
								}
								break;
							}
						}
					}
				} else if (elem1.getAttribute("class") != null
						&& elem1.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Errors only in left"))
						&& elem1.getAttribute("class") != null
						&& elem1.getAttribute("class").equals("dijitTitlePane")) {
					mainflag++;
					for (WebElement eleminner : ElementParser.accessParser().getListOfDescendantElements(elem1))
						if (eleminner.getTagName().equals("table")) {
							int FieldCol = -1;
							int HashCol = -1;
							int LeftCol = -1;
							Table objTable = new Table(eleminner);
							FieldCol = objTable.getColIdxOfHeader("Synopsis");
							LeftCol = objTable.getColIdxOfHeader("Start");
							HashCol = objTable.getColIdxOfHeader("#.");
							if (FieldCol > 0 && LeftCol > 0 && HashCol == 0) {
								// break;
								// }

								/** Get data from table. **/
								System.out.println(objTable.getRowCount());
								if (objTable.getRowCount() > 0) {
									TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
									for (int row = 1; row < objTable.getRowCount(); row++) {
										TreeMap<String, String> innerinfo = new TreeMap<String, String>();
										try {
											innerinfo.put("Synopsis",
													objTable.getCellInstance(row, FieldCol).getText());
										} catch (Exception e) {
										}
										try {
											innerinfo.put("Start TimeCode ",
													objTable.getCellInstance(row, LeftCol).getText());
										} catch (Exception e) {
										}
										try {
											countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(),
													innerinfo);
										} catch (Exception e) {
										}
									}

									value.put("Errors only in left", countinnerinfo);
									data.put("Errors", value);
									System.out.println(data);
								}
								break;
							}
						}

				} else if (elem1.getAttribute("class") != null
						&& elem1.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Errors only in right"))
						&& elem1.getAttribute("class") != null
						&& elem1.getAttribute("class").equals("dijitTitlePane")) {
					mainflag++;
					for (WebElement eleminner : ElementParser.accessParser().getListOfDescendantElements(elem1))
						if (eleminner.getTagName().equals("table")) {
							int FieldCol = -1;
							int HashCol = -1;
							int LeftCol = -1;
							Table objTable = new Table(eleminner);
							FieldCol = objTable.getColIdxOfHeader("Synopsis");
							LeftCol = objTable.getColIdxOfHeader("Start");
							HashCol = objTable.getColIdxOfHeader("#.");
							if (FieldCol > 0 && LeftCol > 0 && HashCol == 0) {
								// break;
								// }

								/** Get data from table. **/
								System.out.println(objTable.getRowCount());
								if (objTable.getRowCount() > 0) {
									TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
									for (int row = 1; row < objTable.getRowCount(); row++) {
										TreeMap<String, String> innerinfo = new TreeMap<String, String>();
										try {
											innerinfo.put("Synopsis",
													objTable.getCellInstance(row, FieldCol).getText());
										} catch (Exception e) {
										}
										try {
											innerinfo.put("Start TimeCode ",
													objTable.getCellInstance(row, LeftCol).getText());
										} catch (Exception e) {
										}
										try {
											countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(),
													innerinfo);
										} catch (Exception e) {
										}
									}
									value.put("Errors only in right", countinnerinfo);
									data.put("Errors", value);
									System.out.println(data);
								}
								break;
							}

						}

				} else if (mainflag == 3) {
					this.objBrowser.objTLM
							.addReport(" [ REPORT | TestCase ] : Getting all the details for comparing the VR", 1);
					break outer;
				}
			}
		}
		if (tracksMap.containsKey("Summary")) {

			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {

				if (elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Summary"))) {
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Summary tab" + " .. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;

				}
			}
			int FieldCol = -1;
			int HashCol = -1;
			int LeftCol = -1;
			int RightCol = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				if (elem.isDisplayed()) {
					Table objTable = new Table(elem);
					FieldCol = objTable.getColIdxOfHeader("Field");
					LeftCol = objTable.getColIdxOfHeader("Left");
					RightCol = objTable.getColIdxOfHeader("Right");
					HashCol = objTable.getColIdxOfHeader("#.");
					if (FieldCol > 0 && LeftCol > 0 && RightCol > 0 && HashCol == 0) {
						break;
					}
				}
			}
			/** Get data from table. **/

			TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
			outerloop: for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table", ElementParser
					.accessParser().processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				if (elemObj.isDisplayed()) {
					Table objTable = new Table(elemObj);
					System.out.println(objTable.getRowCount());
					if (objTable.getRowCount() > 0) {

						for (int row = 1; row < objTable.getRowCount(); row++) {
							TreeMap<String, String> innerinfo = new TreeMap<String, String>();
							innerinfo.put("Field", objTable.getCellInstance(row, FieldCol).getText());
							innerinfo.put("Left", objTable.getCellInstance(row, LeftCol).getText());
							innerinfo.put("Right", objTable.getCellInstance(row, RightCol).getText());
							countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(), innerinfo);
						}
						break outerloop;
					}
				}
			}

			TreeMap<String, TreeMap<String, TreeMap<String, String>>> value = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
			value.put("Summary", countinnerinfo);
			data.put("Summarytable", value);
			this.objBrowser.objTLM
					.addReport(" [ REPORT | TestCase ] : Getting all the summary details for comparing the VR", 1);
			System.out.println(data);
		}
		// Close the new window, if that window no more required
		objBrowser.getDriverInstance().close();
		// Switch back to original browser (first window)
		objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		return data;
	}

	/************************************************************************************************
	 * This API is used to apply the Filter for the errors
	 * 
	 * @param HashMap<String, String[]> settings = new HashMap<String, String[]>();
	 *                        settings.put("Video Quality", new
	 *                        String[]{"Pixelation"});
	 * 
	 ************************************************************************************************/
	public void applyErrorFilter(HashMap<String, String[]> settings) {

		this.objBrowser.objTLM.addReport("[ REPORT | ALB ]: This API is used to apply the Filter for the Errors.", 1);

		if (settings.containsKey("Show")) {
			WebElement form2 = ElementParser.accessParser().processElementAsForm("ERROR_SUBTAB").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form2)) {
				if (elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Show"))) {
					for (WebElement elem : ElementParser.accessParser().getListOfElements("select", elm)) {
						if (elem.getAttribute("class").contains("errorSeverityFilter")) {
							elem.click();
							System.out.println("CLICKED ON THE SHOW DROPDOWN OF SHOW .....");
							break;
						}
					}
				}
			}
			for (WebElement wb : ElementParser.accessParser().getListOfElements("option", Browser.getBrowserInstance()
					.getDriverInstance().findElement(By.xpath("//select[@class='errorSeverityFilter']")))) {
				if (wb.getText().contains(settings.get("Show")[0])) {
					wb.click();
					System.out.println("Successfully clicked on the option to select it.");
					break;
				}
			}
		}

		for (String key : settings.keySet()) {
			System.out.println(key);
			if (key != "Show") {
				WebElement form = ElementParser.accessParser().processElementAsForm("ERROR_SUBTAB").getElementObj();
				outer1: for (WebElement elm1 : ElementParser.accessParser().getListOfElements("div", form)) {
					if (elm1.getAttribute("class").equals("simpleMultiSelectDropdown")
							&& elm1.getText().contains(SuiteUtility.accessSuiteUtility().getValue(key))) {
						for (WebElement wb : ElementParser.accessParser().getListOfElements("td", elm1)) {
							if (wb.getAttribute("class") != null
									&& wb.getAttribute("class").contains("dijitDownArrowButton")
									&& wb.getAttribute("role") != null && wb.getAttribute("role").contains("button")) {
								wb.click();
								System.out.println("CLICKED ON THE DROPDOWN  .....");
								break outer1;
							}
						}
					}
				}
				for (WebElement form1 : ElementParser.accessParser().getListOfElements("tr",
						ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
					int keybutton = 0;
					System.out.println(form1.getText().trim());
					for (int i = 0; i < settings.get(key).length; i++) {
						System.out.println(settings.get(key)[i]);
						if (form1.getText().trim().contains(settings.get(key)[i])) {
							keybutton = 1;
							break;
						}
					}
					if (keybutton == 1) {
						for (WebElement elm1 : ElementParser.accessParser().getListOfElements("input", form1)) {
							if (null != elm1.getAttribute("type") && elm1.getAttribute("type").contains("checkbox")) {
								if (!elm1.isSelected()) {
									elm1.click();
									System.out.println("SUCCESSFULLY CLICKED ON THE CHECKBOX");
								}
							}
						}
					}
				}
				outer1: for (WebElement elm1 : ElementParser.accessParser().getListOfElements("div", form)) {
					if (elm1.getAttribute("class") != null
							&& elm1.getAttribute("class").equals("simpleMultiSelectDropdown")
							&& elm1.getText().contains(key)) {
						for (WebElement wb : ElementParser.accessParser().getListOfElements("td", elm1)) {
							if (wb.getAttribute("class") != null
									&& wb.getAttribute("class").contains("dijitDownArrowButton")
									&& wb.getAttribute("role") != null && wb.getAttribute("role").contains("button")) {
								wb.click();
								System.out.println("CLICKED ON THE DROPDOWN  .....");
								break outer1;
							}
						}
					}
				}

			}
		}
	}

	/************************************************************************************************
	 * This API is used to get information of Summary page nodes Information.
	 * HashMap<String, HashMap<String, HashMap<String, String>>> data =
	 * VerificationReport.accessVerificationReport().getSummaryPageNodeDetails();
	 ************************************************************************************************/
	public HashMap<String, HashMap<String, HashMap<String, String>>> getSummaryPageNodeDetails() {
		this.objBrowser.objTLM.addReport(
				"[ REPORT | ALB ]: This API is used to get information of Summary page nodes Information.", 1);
		HashMap<String, HashMap<String, HashMap<String, String>>> data = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		/** Click on Expand Button. **/
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/************************************************************/
		try {
			for (WebElement element : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
				if (null != element.getAttribute("title")) {
					Browser.getBrowserInstance().delay(2);
					if (Browser.getBrowserInstance().getBrowserName().contains("chrome")) {
						element.sendKeys(Keys.chord(Keys.CONTROL, "0"));
					} else {
						element.sendKeys(Keys.CONTROL + "0");
					}
					break;
				}
			}
		} catch (Exception e) {
		}
		/************************************************************/
		WebElement wb = ElementParser.accessParser().processElementAsForm("REPORT_SUMMARY_CONTAINER").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfChildElements(wb)) {
			String Nodename = null;
			if (elem.getAttribute("class") != null && (elem.getAttribute("class").equals("summaryPanes dijitTitlePane")
					|| elem.getAttribute("class").equals("dijitTitlePane summaryPanes"))) {
				/** Get node name. ***/
				for (WebElement ele : ElementParser.accessParser().getListOfElements("div", elem)) {
					if (ele.getAttribute("data-dojo-attach-point") != null
							&& ele.getAttribute("data-dojo-attach-point").equals("titleBarNode")) {
						Nodename = ele.getText();
						System.out.println("Node name : " + ele.getText());
						break;
					}
				}
				/*****************************************/
				HashMap<String, HashMap<String, String>> innermap = new HashMap<String, HashMap<String, String>>();
				HashMap<String, String> dict = new HashMap<String, String>();
				String Check;
				int i = 0;
				for (WebElement ele : ElementParser.accessParser().getListOfElements("table", elem)) {

					if (ele.getAttribute("id") != null && ele.getAttribute("id").contains("header")) {
						for (WebElement header : ElementParser.accessParser().getListOfElements("th", ele)) {
							if (header.getAttribute("class") != null
									&& header.getAttribute("class").contains("Status ")) {
								System.out.println("Status");
								dict.put(new Integer(i).toString(), "Status");
								i++;
								continue;
							}
							System.out.println(header.getText());
							dict.put(new Integer(i).toString(), header.getText().trim());
							i++;
						}
					} else {
						HashMap<String, String> dict2 = new HashMap<String, String>();
						Check = null;
						for (WebElement row : ElementParser.accessParser().getListOfElements("td", ele)) {
							for (String key : dict.keySet()) {
								if (key.equals("0")) {
									if (row.getAttribute("class") != null
											&& row.getAttribute("class").contains("column-" + key)) {
										Check = row.getText().trim();
									}
								} else if (key.equals("1")) {
									if (row.getAttribute("class") != null
											&& row.getAttribute("class").contains("Status")) {
										for (WebElement el : ElementParser.accessParser().getListOfElements("img",
												row)) {
											if (el.getAttribute("title") != null) {
												dict2.put(dict.get(key), el.getAttribute("title"));
											}
										}
									}
								} else if (row.getAttribute("class") != null
										&& row.getAttribute("class").contains("column-" + key)) {
									dict2.put(dict.get(key), row.getText().trim().replaceAll("[\n\r]", ""));
								}
							}
						}
						innermap.put(Check, dict2);
					}
				}
				System.out.println("test");
				System.out.println(data);
				data.put(Nodename, innermap);
			}
		}

		return data;
	}

	/*************************************************************************
	 * This API use to add report comments without rating.
	 ************************************************************************/
	public void addReportCommentWithoutRating(String comment) {
		/********************************************************************
		 * < This API use to add report comments and ratings.> Parameter : comment : "My
		 * comment." star : "4" Usage :
		 * VerificationReport.accessVerificationReport().addReportComment("my comment" ,
		 * "4"); Returns : Nothing
		 ********************************************************************/

		if (master.UI_REST == "UI") {
			this.objBrowser.objTLM
					.addReport("ALB [VR :: addReportComment] : API use to add report comments and ratings.", 1);

			/** Click on comment tab */
			VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
			Browser.getBrowserInstance().delay(4);
			this.clickRightSectionTab("Comments");
			Browser.getBrowserInstance().delay(5);
			// this.clickRightSectionTab("Comments"); // UI has problem thats why we used
			// double click.
			/** Click Add Report Comment button. */
			WebUtility.accessWebUtility().selectFormButton(null, "Add Report Comment");
			ElementParser Popupparse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");

			WebElement popwb = Popupparse.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", popwb)) {
				try {
					if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
						// this.driver.switchTo().frame(elem);
						Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
					}
				} catch (Exception e) {
				}
			}
			// this.driver.findElement(By.id("dijitEditorBody")).sendKeys(comment);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody")).sendKeys(comment);
			/** Click on start for rating. */
			this.objBrowser.getDriverInstance().switchTo().defaultContent();
			ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popup = PopUpParse.getElementObj();
			/** Click on Submit button. */
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popup)) {
				try {
					// Black Theme
					if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Submit Button sucessfully", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
						break;
					}
					// WebUtility.accessWebUtility().selectFormButton(popup, "Submit");
				} catch (Exception e) {
				}
			}
			VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		}

		else if (master.UI_REST == "REST") {
			JSONObject taskIgnoreAll = new JSONObject();
			String taskID = TLM.taskID_REST;
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Start Review", taskID);
			Browser.getBrowserInstance().delay(4);
			this.clickRightSectionTab("Comments");
			Browser.getBrowserInstance().delay(10);

			RestApiCaller.accessRestApiCaller().addReportCommentWithoutRating(taskID, comment);
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Finish Review", taskID);
		}

	}

	public void editReportCommentWithoutRating(String comment, String newcomment) {
		/********************************************************************
		 * < This API use to add report comments and ratings.> Parameter : comment : "My
		 * comment." star : "4" Usage :
		 * VerificationReport.accessVerificationReport().addReportComment("my comment" ,
		 * "4"); Returns : Nothing
		 ********************************************************************/

		if (master.UI_REST == "UI") {
			this.objBrowser.objTLM
					.addReport("ALB [VR :: addReportComment] : API use to add report comments and ratings.", 1);
			/** Click on comment tab */
			VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
			this.clickRightSectionTab("Comments");
			/*******************************************/
			ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj();
			int Comment = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj())) {
				Table objTable = new Table(elem);
				Comment = objTable.getColIdxOfHeader("Comment");
				if (Comment > 0)
					break;
			}
			/* Enter Value in Required Combo. */
			outer: for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj())) {
				Table objTable = new Table(elemObj);
				try {
					if (objTable.getCellInstance(0, Comment).getText().contains(comment)) {
						for (WebElement action : objTable.getElementObjListOfCell(0, 4)) {
							try {
								// if(action.getTagName().equals("img")){
								if (action.getTagName().equals("div")) {
									// if(action.getAttribute("src").contains("dots-three-vertical.png")){
									// if(action.getAttribute("class").contains("dots_three_vertical")) {
									if (action.getAttribute("class").contains("dots-three-vertical")) {
										action.click();
										break outer;
									}
								}
							} catch (Exception e) {
							}
						}
					}
				} catch (Exception e) {
				}
			}
			/*******************************************/

			ElementParser Editcomment = ElementParser.accessParser().processElementAsForm("COMMENT_ROLE");
			WebElement editwb = Editcomment.getElementObj();
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("ALL", editwb)) {
				if (elemObj.getAttribute("class") != null && elemObj.getAttribute("class").equals("addCommentIcon")) {
					elemObj.click();
					break;
				}
			}
			/*******************************************/
			ElementParser Popupparse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popwb = Popupparse.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", popwb)) {
				try {
					if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
						// this.driver.switchTo().frame(elem);
						Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
					}
				} catch (Exception e) {
				}
			}
			// this.driver.findElement(By.id("dijitEditorBody")).sendKeys(newcomment);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijitEditorBody")).sendKeys(newcomment);
			this.objBrowser.getDriverInstance().switchTo().defaultContent();

			ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popup = PopUpParse.getElementObj();
			// for (WebElement Elem :
			// ElementParser.accessParser().getListOfElements("label", popup)){
			// try{
			// if(Elem.getAttribute("for").contains(star)){
			// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Star Button
			// sucessfully",1,"EQ",
			// WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
			// break;
			// }
			// }catch(Exception e){}
			// }
			/** Click on Submit button. */
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popup)) {
				try {
					if (Elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Submit"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Submit Button sucessfully", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
						break;
					}
				} catch (Exception e) {
				}
			}
			VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		} else if (master.UI_REST == "REST") {
			JSONObject taskIgnoreAll = new JSONObject();
			String taskID = TLM.taskID_REST;
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Start Review", taskID);
			Browser.getBrowserInstance().delay(4);
			this.clickRightSectionTab("Comments");
			Browser.getBrowserInstance().delay(10);

			RestApiCaller.accessRestApiCaller().editReportCommentWithoutRating(taskID, comment);
			RestApiCaller.accessRestApiCaller().reviewButtonAction("Finish Review", taskID);
		}

	}

	/***
	 * This function is used for check comments on VR
	 * 
	 * @param classname, data Author:Garima
	 */
	public WebElement checkCommentSectionOnVR(String className) {
		String xPath;
		// Commenting this line : Reason :Changes in DOM
		/*
		 * if(className.equals("comment")) { xPath =
		 * "//td[contains(@class,'"+className+"')]/div"; } else {
		 */ xPath = "//td[contains(@class,'" + className + "')]";
		// }
		WebElement DataExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
		if (DataExist.isDisplayed()) {
			TLM.accessTLM().addReport("[UserGroup  |  Testcase] :  CHECK COMMENT  ", 1, "EQ", 1, 1);

			return DataExist;

		} else {
			TLM.accessTLM().addReport("[UserGroup |  Testcase] :  CHECK COMMENT ", 1, "EQ", 0, 1);
		}
		return DataExist;
	}

	/***
	 * This function is used for get column data from Monitor Page
	 * 
	 * @param FileName  : File is scheduled
	 * @param className : className
	 * @return
	 */
	public WebElement getColumnData(String FileName, String className) {
		String xPath = "//a[contains(text(),'" + FileName + "')]//following::td[contains(@class,'" + className
				+ "')][1]//img";
		WebElement textExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
		if (textExist.isDisplayed()) {
			TLM.accessTLM().addReport("[Testcase |  Report] : Column Data Available", 1, "EQ", 1, 1);
			return textExist;
		} else {
			TLM.accessTLM().addReport("[Testcase |  Report] : Column Data Available", 1, "EQ", 0, 1);
			return null;
		}
	}

}