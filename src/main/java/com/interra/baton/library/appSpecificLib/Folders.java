package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class Folders {

	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static Folders objFolders = null;
	private XmlRpcClient AdminBaton;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	// Class constructor declared here
	private  Folders() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static Folders accessFolders() {
		if (objFolders == null) {
			synchronized (Folders.class) {
				if (objFolders == null) {
					objFolders = new Folders();
				}
			}
		}
		return objFolders;
	}



	// go to Folders Page
	public void gotoFoldersPage() {
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		//			Navigator.navigateTo("Explorer");
	}


	/*
	 * This Method is used to select the value from dropdown of Explorer
	 * Inside other method This method has to be called and passing a parameter in it menu items
	 */
	public void selectoptionfromAccountsDropDown(String menuitem){
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
				.getElementObj())) {
			if (elem.getText().trim().equals("Explorer")) {
				WebUtility.accessWebUtility().clickElement(elem);
//				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser()
						.processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser()
						.getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem")
							&& element.getAttribute("menuitem").equals(
									menuitem)) {
						TLM.accessTLM().addReport(
								" [ REPORT | BatonSystemSettings ] : Clicking done on the "
										+ element.getAttribute("menuitem")
										.trim() + " .. ",
										1,
										"EQ",
										WebUtility.accessWebUtility().clickElement(
												element) == 1 ? 1 : 0, 1);
						return;
					}
				}
			}
		}


	}



	//		
	//		/**
	//		 * ##################################################################################################################
	//		 * This Api is used to Schedule Task(i.e schedule a file or folder ) with prioirty 
	//		 * #####################################################################################################################
	//		 * 
	//		 */
	//	
	//	
	//	public void scheduleTask(String Path,String TestPlan,String FileFolder,String Priority){
	//		/**
	//		 * This Api is used to Schedule(Verify) a file or folder in baton With testPlan
	//		 * Parameters: 
	//		 * Path: Given a s String.
	//		 *     1.Full Path of the File which is need to Schedule
	//		 *     2.Full path of the Folder which user want to Schedule
	//		 *  
	//		 *TestPlan:Name of the Test Plan through which user want to schedule a File/Folder
	//		 *FileFolder:This is the Parameter which distinguish the code as per File or Folder
	//		 *     1.Argument pass can be File or Folder      
	//		 * Priority: If no Priority has to be given then pass "null" in string 
	//		 *           If priority has to be given then pass the Priority Name("Immediate","Low") etc. 
	//		 * Usage:
	//		 * For Folder without Priority:
	//		 * 
	//		 * 		Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams","AVC-I 100 in MXF - 1080p30" ,"null");
	//		 * For Folder with Priority
	//		 *     Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams","AVC-I 100 in MXF - 1080p30" ,"Low");
	//		 * 
	//		 * 
	//		 * For File without Priority:
	//		 *   
	//		 * 		Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams\AAC\GeneratedStreams\AACSSR22050\cow2.aac","AVC-I 100 in MXF - 1080p30" ,"null");
	//  		 *
	//  		 * For File with Priority:
	//		 
	//		 *  Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams\AAC\GeneratedStreams\AACSSR22050\cow2.aac","AVC-I 100 in MXF - 1080p30" ,"Immediate");
	//		 */
	//		
	//		this.objBrowser.objTLM
	//		.addReport("ALB [Folders::scheduleTask] : This API schedule File/Folder for verification.......", 1);
	//		
	//		this.gotoFoldersPage();
	//		Browser.getBrowserInstance().delay(5);
	////		this.selectoptionfromAccountsDropDown("Folders/Explorer/Browse");
	//		List<WebElement> list = new ArrayList<WebElement>();
	//		list = ElementParser.accessParser().getListOfElements(
	//				"input",
	//				ElementParser.accessParser().processElementAsForm("BREADCRUM")
	//						.getElementObj());
	//		for (WebElement web : list) {
	//			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
	//				web.clear();
	//				web.sendKeys(Path);
	//                web.sendKeys(Keys.ENTER);
	//                this.objBrowser.objTLM
	//        		.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in Search Box  on Right side in BreadCrum.......", 1);
	//			}
	//		}
	//	
	//		if(FileFolder.equalsIgnoreCase("Folder")){
	//			this.objBrowser.objTLM
	//    		.addReport("ALB [Folders::scheduleTask] : Working for Scheduling of Folder for Verification.......", 1);
	//		
	//			Browser.getBrowserInstance().delay(5);
	//			ElementParser elementparser = ElementParser.accessParser()
	//					.processElementAsForm("SCHEDULE");
	//			WebElement wb = elementparser.getElementObj();
	//			
	//			//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
	//			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
	//			elementparser = ElementParser.accessParser()
	//					.processElementAsForm("CENTER_FORM");
	//			wb = elementparser.getElementObj();
	//			//Clicking on the Verification button
	//			WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
	//			WebElement webelementpop = SuiteUtility.accessSuiteUtility()
	//					.getBatonPopup();
	//			this.clickonRadioButtonTestPlan(webelementpop, TestPlan);
	////			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,TestPlan, "RadioButton", "ON", "Backward");
	//			//Setting Priority
	//			this.setPriority(webelementpop, Priority);
	//			//WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "verwizsubmit");
	//			this.clickverifybutton(webelementpop);
	//		}
	//	
	//		if(FileFolder.equals("File")){
	//			this.objBrowser.objTLM
	//    		.addReport("ALB [Folders::scheduleTask] : Working for Scheduling of File for Verification.......", 1);
	//			Browser.getBrowserInstance().delay(5);
	//			WebElement webelementpop = SuiteUtility.accessSuiteUtility()
	//					.getBatonPopup();
	//			
	////			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,TestPlan, "RadioButton", "ON", "Backward");
	//			this.clickonRadioButtonTestPlan(webelementpop, TestPlan);
	//			//Setting Priority
	//			this.setPriority(webelementpop, Priority);
	//			//WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "verwizsubmit");
	//			this.clickverifybutton(webelementpop);	
	//		}
	//		
	//			//TODO: The Pop up Has been removed Instead of Pop UP Toaster Message has been done
	//		
	////			Browser.getBrowserInstance().delay(50);
	////			WebElement webelementpop = SuiteUtility.accessSuiteUtility()
	////					.getBatonPopup();
	////			
	////			for(WebElement e: ElementParser.accessParser().getListOfElements("div", webelementpop)){
	////	            if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("containerNode") ){
	////	               TLM.accessTLM().addReport(e.getText(), 1);
	////	            }
	////			}
	//			
	////			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "doNothingButton");
	//			
	//		}




	/**
	 * TODO: Testing the new code and changing as per the new Functionality
	 */

	/**
	 * ##################################################################################################################
	 * This Api is used to Schedule Task(i.e schedule a file or folder ) with prioirty 
	 * #####################################################################################################################
	 * 
	 */


	public void scheduleTask(String Path,String TestPlan,String Priority){
		/**
		 * This Api is used to Schedule(Verify) a file or folder in baton With testPlan
		 * Parameters: 
		 * Path: Given a s String.
		 *     1.Full Path of the File which is need to Schedule
		 *     2.Full path of the Folder which user want to Schedule
		 *  
		 *TestPlan:Name of the Test Plan through which user want to schedule a File/Folder
		 *FileFolder:This is the Parameter which distinguish the code as per File or Folder
		 *     1.Argument pass can be File or Folder      
		 * Priority: If no Priority has to be given then pass "null" in string 
		 *           If priority has to be given then pass the Priority Name("Immediate","Low") etc. 
		 * Usage:
		 * For Folder without Priority:
		 * 
		 * 		Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams","AVC-I 100 in MXF - 1080p30","null");
		 * For Folder with Priority
		 *     Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams","AVC-I 100 in MXF - 1080p30","Low");
		 * 
		 * 
		 * For File without Priority:
		 *   
		 * 		Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams\AAC\GeneratedStreams\AACSSR22050\cow2.aac","AVC-I 100 in MXF - 1080p30","null");
		 *
		 * For File with Priority:

		 *  Folders.accessFolders().scheduleTask("\\192.168.4.150\Data1\TestStreams\AAC\GeneratedStreams\AACSSR22050\cow2.aac","AVC-I 100 in MXF - 1080p30","Immediate");
		 */

		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : This API schedule File/Folder for verification.", 1);
		if(master.UI_REST == "UI") {
		this.gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		//		try {
		//		Navigator.navigateTo("FOLDERS");
		//		Browser.getBrowserInstance().delay(2);
		//		} catch(Exception e) {
		//			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Exception reported as" + e,	1);
		//		}
		//		this.selectoptionfromAccountsDropDown("Folders/Explorer/Browse");
		List<WebElement> list = new ArrayList<WebElement>();
		/** According to 7.1 **/
		//		List<WebElement> list = new ArrayList<WebElement>();
		//		list = ElementParser.accessParser().getListOfElements("input",
		//				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		//		for (WebElement web : list) {
		//			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
		//				web.clear();
		//				web.sendKeys(Path);
		//                web.sendKeys(Keys.ENTER);
		//                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
		//                		+ "Search Box  on Right side in BreadCrum.", 1);
		//                }
		//			}
		/** According to 7.2 **/
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				//				web.clear();
				web.sendKeys(Path);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Working for Scheduling  for Verification.", 1);
		Browser.getBrowserInstance().delay(10);
		ElementParser elementparser = null;
		WebElement wb = null;
		try {
//			elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
//			wb = elementparser.getElementObj();
			//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
			
//			WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Name"));
//			WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Name");
			WebElement ele = null;
			
			String xpath = "//*[normalize-space(text())='Name']";
			for (WebElement elem1 : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
				if (elem1.isDisplayed())// following::input[1]
					ele =  elem1.findElement(By.xpath("./preceding::input[1]"));
			}
			
			if(!ele.isSelected()){
				WebUtility.accessWebUtility().clickElement(ele);
			}
//			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
		}catch(Exception error) {}
		//Clicking on the Verification button
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
		{
			return;
		}
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();


		this.clickonRadioButtonTestPlan(webelementpop, TestPlan);
		//Setting Priority
		//		this.setPriority(webelementpop, Priority);
		if (Priority.equals("null")){
			this.objBrowser.objTLM.addReport("ALB [Folders::SetPriority] : There is no priority to be set.", 1);
		} else {
			/******** Select Priority. *********/
			for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webelementpop)) {
				try{
					if(elem.getText().contains(Priority)){
						this.objBrowser.objTLM.addReport(" [ API | scheduleTask ] : "+ Priority +" is selected as priority.",
								1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					}
				} catch(Exception e){	}
			}
		}
		this.clickverifybutton(webelementpop);
		
		}else if (master.UI_REST == "REST") {
			HashMap<String, String> taskMap = new HashMap<>();
			if(Priority == "null" || Priority == "none" ||  Priority == null ) {				
				Priority = "Normal";
			}
			
//			Path path = Paths.get(Path);	      
//		        
//	        String finalPath = path.toString();
//
//	        if (Files.isRegularFile(path)) {
//	            taskMap.put("media_file", finalPath);
//	        } else if (Files.isDirectory(path)) {
//	            taskMap.put("media_folder", finalPath);
//	        }
			
			try {
		        if (Path.startsWith("ftp://")) {
		          
		            URL url = new URL(Path);
		            //String userInfo = url.getUserInfo(); // e.g. btngui:password
		            String host = url.getHost();
		            int port = url.getPort() == -1 ? 21 : url.getPort();
		            String remotePath = url.getPath(); 

		            String username = "btngui";
		            String password = "btngui";

//		            if (userInfo != null && userInfo.contains(":")) {
//		                username = userInfo.split(":")[0];
//		                password = userInfo.split(":")[1];
//		            }

		            FTPClient ftpClient = new FTPClient();
		            ftpClient.setControlEncoding("UTF-8");
		            ftpClient.connect(host, port);
		            ftpClient.login(username, password);
		            ftpClient.enterLocalPassiveMode();

		          
		            boolean isFile = ftpClient.listFiles(remotePath).length == 1;
		            boolean isDir = ftpClient.changeWorkingDirectory(remotePath);

		            if (isFile) {
		                taskMap.put("media_file", Path);
		            } else if (isDir) {
		                taskMap.put("media_folder", Path);
		            } else {
		                System.err.println("FTP path is neither file nor directory: " + Path);
		                return;
		            }

		            ftpClient.logout();
		            ftpClient.disconnect();
		        } else {
		            // Handle local/shared path
		            Path path = Paths.get(Path);
		            String finalPath = path.toString();

		            if (Files.isRegularFile(path)) {
		                taskMap.put("media_file", finalPath);
		            } else if (Files.isDirectory(path)) {
		                taskMap.put("media_folder", finalPath);
		            } else {
		                System.err.println("Path is neither file nor folder: " + finalPath);
		                return;
		            }
		        }

		        // Add other fields
		        taskMap.put("priority", Priority);
		        taskMap.put("test_plan", TestPlan);

		        // Call API
		        RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
    
		
	}
	

	// Overloaded Method with Core 

	/* This method is used to schedule File based on given Core 
	 * Call : 
	 * Folders.accessFolders().scheduleTaskWithCore(File_Path ,TestPlan_Name, Priority,No of Core to be used);
	 * 
	 */
	public void scheduleTaskWithCore(String Path,String TestPlan,String Priority, String Core){
		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : This API schedule File/Folder for verification.", 1);
		if(master.UI_REST == "UI") {
			this.gotoFoldersPage();
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
	
			Navigator.navigateTo("FOLDERS");
	
			List<WebElement> list = new ArrayList<WebElement>();
			/** According to 7.1 **/		
			Browser.getBrowserInstance().delay(3);
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			Browser.getBrowserInstance().delay(3);
			for (WebElement web : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
					web.click();
					this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(3);
			for (WebElement web : ElementParser.accessParser().getListOfElements("input",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
					web.sendKeys(Path);
					web.sendKeys(Keys.ENTER);
					this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
							+ "Search Box  on Right side in BreadCrum.", 1);
					break;
				}
			}
			this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Working for Scheduling  for Verification.", 1);
			Browser.getBrowserInstance().delay(2);
			ElementParser elementparser = null;
			WebElement wb = null;
			try {
				elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
				wb = elementparser.getElementObj();
				/*** Clicking on The Check box which will select all the Sub Folders and File in the Main Folder ***/
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
			}catch(Exception error) {}
			/***    Clicking on the Verification button  ***/
			elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
			wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
			if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
			{
				return;
			}
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			this.clickonRadioButtonTestPlan(webelementpop, TestPlan);
			/***  Setting Priority  ***/
			if (Priority.equals("null")){
				this.objBrowser.objTLM.addReport("ALB [Folders::SetPriority] : There is no priority to be set.", 1);
			} else {
				/******** Select Priority. *********/
				for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webelementpop)) {
					try{
						if(elem.getText().contains(Priority)){
							this.objBrowser.objTLM.addReport(" [ API | scheduleTask ] : "+ Priority +" is selected as priority.",
									1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						}
					} catch(Exception e){	}
				}
			}
			/*** Set  Cores to be used per Task: ***/
			String Xpath = "//select[@name='jobcore']";
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			WebUtility.accessWebUtility().setElementOption(elem, Core);
			this.clickverifybutton(webelementpop);
		}
		else if (master.UI_REST == "REST") {
//			HashMap<String, String> taskMap = new HashMap<>();
			if(Priority == "null") {
				Priority = "Normal";
			}
//		
//			taskMap.put("media_file", Path);
//	        taskMap.put("priority", Priority);
//	        taskMap.put("test_plan", TestPlan);
//	        taskMap.put("needed_cores", Core);
//			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
			
			
			 Path path = Paths.get(Path);
		        HashMap<String, String> taskMap = new HashMap<>();

		        // Normalize path for JSON (use double backslashes and local drive if needed)
		        String finalPath = path.toString();

		        if (Files.isRegularFile(path)) {
		            taskMap.put("media_file", finalPath);
		        } else if (Files.isDirectory(path)) {
		            taskMap.put("media_folder", finalPath);
		        }

		        // Ensure correct data types
		        taskMap.put("priority", Priority); // e.g., "Normal", "High", etc.
		        taskMap.put("test_plan", TestPlan);
		        taskMap.put("needed_cores", Core);

		        // Send to API
		        RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);

		}
	}


	/**
	 * This is the internal method which is used to click on verify button
	 * @param wbObj
	 * @param value
	 */
	public void clickverifybutton(WebElement webelementpop){
		for(WebElement e :ElementParser.accessParser().getListOfElements("label",webelementpop)){
			if(e.getText().trim().equals("|    Priority:")){
				e.click();
			}
		}
		for(WebElement e :ElementParser.accessParser().getListOfElements("input",webelementpop)){
			if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("verwizsubmit")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Verify Button sucessfully",1,"EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(51)) {
			return;
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
	}
	/*
	 * This Method is used to Click on Corresponding Radio Button of Test Plan
	 * Usage : Inside another method of class 
	 */


	public void clickonRadioButtonTestPlan(WebElement wbObj , String value){

		//Adding the code to change the pop up test plan count from 12 to 50 
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", wbObj)){
			if(element.getText().equals("50")){
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : "
						+ "Row per page 50 selected "+ " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(20);

		wbObj=SuiteUtility.accessSuiteUtility().getBatonPopup();
		try{
			for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wbObj )){
				Table objTable = new Table(tab);
				try{
					for(WebElement ele : objTable.getElementObjListOfCell(0, 1) ){
						System.out.println("The Element in the "+ele.getText());
						if(ele.getText().equalsIgnoreCase(value)){
							try{
								int row = objTable.getRowCount();
								int col = objTable.getColCountOfRow(row-1);
								for(int i =0; i<row;i++){
									for(int j=0; j<col; j++){
										for(WebElement elem1 : objTable.getElementObjListOfCell(i,0) ){
											for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
												boolean select =false;
												if(elem2.getTagName().equals("input") && elem2.getAttribute("type").equals("radio")){
													WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(elem2);

//													TLM.accessTLM().addReport(" [ Folders | Click on Radio Button ] : "
//															+ "Clicking done on the "+ elem2.getAttribute("type") + " .. ", 1, "EQ",
//															WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
													select=elem2.isSelected();
													System.out.println("The value of select is   "+select);
													if(select==false){
														TLM.accessTLM()
														.addReport(
																" [ REPORT | Testcase ] : Clicking done on Second Time for  label of "
																		+ " Test Plan  .. ",
																		1,
																		"EQ",
																		WebUtility.accessWebUtility()
																		.clickElement(elem2) == 1 ? 1 : 0, 1);

													}
													return ;
												}
											}
										}
									}
								}
							}catch(Exception e){}
						}
					}
				}
				catch(Exception e){
					//                System.out.println("Inner Row error");
				}
			}
			TLM.accessTLM().addReport( " [ Folders |Test Plan]Test Plan Does not exist ......",1,"EQ",0, 1);
			return ;
		}
		catch(Exception e){
			//            System.out.println("Exception occured while iterrating the loop ");
		}
	}





	public void deleteIgnoredFiles(ArrayList<String> list) {
		this.objBrowser.objTLM.addReport("ALB [Folders::deleteIgnoredFiles] : This API is used to delete "
				+ "ignored files and Patterns.", 1);
		if(master.UI_REST == " UI") {
			Navigator.navigateTo("Ignored Files");
			Browser.getBrowserInstance().delay(5);
			/** Select required button. **/
			WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("IGNORE_PATTERN_EDIT"));
			Browser.getBrowserInstance().delay(2);
			for(String title : list){
				/** Select required checkbox. **/
				try {
					WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
							By.xpath("//label[@title = '" + title + "']")));
				}catch(Exception e) {
					this.objBrowser.objTLM.addReport("ALB [Folders::deleteIgnoredFiles] : Checkbox for " + title +" not present. ", 1);
					return;
				}
			}
			Browser.getBrowserInstance().delay(2);
			this.objBrowser.objTLM.addReport("ALB [Folders::deleteIgnoredFiles] : Ignored Files or pattern selected are : "
					+ list.size(), 1);
	//		TLM.accessTLM().addReport(" [ Folders | Delete Files ] : Clicking done on the Delete Button" + " ....", 1, "EQ",
	//				WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
	//						By.xpath("//button[@class='editBtnEnabled' and text() = 'Delete']"))), 1);
			TLM.accessTLM().addReport(" [ Folders | Delete Files ] : Clicking done on the Delete Button" + " ....", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
							By.xpath("//button[@class='editBtnEnabled testplanBtnEnabled' and text() = 'Delete']"))), 1);
			Browser.getBrowserInstance().delay(2);
		}
		else if (master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().deleteIgnoredFile(list);
		}
	}



	public void addPatternExtension(String value,String Label){
		if(master.UI_REST.equals("UI")) {
			System.out.println("IN");
			this.objBrowser.objTLM.addReport("ALB [Folders::addPatternExtension] : This API is used to add ignored files and Patterns.", 1);
			String Button = null;
			String Testbox = null;
			if(Label.equals("Extension")){
				Button = "Add Extension";
				Testbox = "newextension";
			}else{
				Button = "Add Pattern";
				Testbox = "newexpression";
			}
			Navigator.navigateTo("Ignored Files");
			Browser.getBrowserInstance().delay(5);
			/** Select required button. **/
			WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(
					By.xpath("//button[@class='editBtnEnabled testplanBtnEnabled' and text() = '"+Button+"']")));
			Browser.getBrowserInstance().delay(2);
			/** Enter proper value. **/
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for(WebElement element:ElementParser.accessParser().getListOfElements("input", webelementpop)){
				if(null!=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals(Testbox)){
					element.sendKeys(value);
					break;
				}
			}
			TLM.accessTLM().addReport(" [ Folders | Add Files ] : Clicking done on the Add Button.",1,"EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"addBtn") == 1 ? 1 : 0, 1);
		}
		
		else if (master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().addPatternExtension(value);
		}
		
	}


	/**
	 * This is the Internal Method used for Setiing Priority in Schedule Task API
	 */
	public void setPriority(WebElement web,String Priority){
		if (Priority.equals("null")){
			this.objBrowser.objTLM
			.addReport("ALB [Folders::SetPriority] : There is no priority to be set.......", 1);
			return;
		}

		WebUtility.accessWebUtility().editFormElementForLabel(web, "|    Priority:", "Combo", Priority, "Forward");


	}

	/**
	 * This Api's is used for making a folder or sub folder as Bookmarks 
	 */

	public void addBookMark(String contentLocation){
		/**
		 * This method is used to add a location as bookmark
		 * 
		 * @Parameters: ContentLocation: contentLocation Registration as a book mark
		 * 
		 *  @Usage:
		 *      Folders.accessFolders().addBookMark("\\\\192.168.4.150");
		 */

	//	if(master.UI_REST == " UI") {
			this.objBrowser.objTLM
			.addReport("ALB [Folders::addBookMark] : This API is used to used to register content location as a book mark .......", 1);
	
			this.gotoFoldersPage();
			this.selectoptionfromAccountsDropDown("Folders/Explorer/Browse");
			List<WebElement> list = new ArrayList<WebElement>();
			for (WebElement web : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
					web.click();
					this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(2);
			for (WebElement web : ElementParser.accessParser().getListOfElements("input",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
					//				web.clear();
					web.sendKeys(contentLocation);
					web.sendKeys(Keys.ENTER);
					this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
							+ "Search Box  on Right side in BreadCrum.", 1);
					break;
				}
	
			}
			//For the UI is stable
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("EXPLORER_ACTIONS");
			WebElement	wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb))
			{
				if(elem.getAttribute("data-dojo-attach-point") != null && 
						elem.getAttribute("data-dojo-attach-point").equals("FavouritesBtn"))
				{
					this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on < Bookmark this folder button >.......", 1, "EQ", 
							WebUtility.accessWebUtility().clickElement(elem),1);
					break;
				}
			}
	//	}
			
//		else if (master.UI_REST == "REST") {
//			RestApiCaller.accessRestApiCaller().addBookmark(contentLocation);
//		}


	}

	/**
	 * This APi is used to delete BookMark
	 */

	public void deleteBookMark(String [] bookmarkname){
		/**
		 * This Method is used to Delete Book Marks
		 * @Parameter:bookmarkname : The Array containing the name of the book marks
		 * 
		 * @Usage:
		 * String[] a= {"\\\\192.168.4.150"};
		 * Folders.accessFolders().deleteBookMark(a);
		 */
		if(master.UI_REST == " UI") {
			this.objBrowser.objTLM
			.addReport("ALB [Folders::DeleteBookMark] : This API is used to used to Delete content location as a book mark .......", 1);
			Folders.accessFolders().gotoFoldersPage();
			Browser.getBrowserInstance().delay(10);
			for (WebElement elem : ElementParser.accessParser().getListOfElements(
					"a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM")
					.getElementObj())) {
				if (elem.getText().trim().equals("Bookmarks")){
					WebUtility.accessWebUtility().clickElement(elem);  				
				}	
			}
			Browser.getBrowserInstance().delay(10);
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			ElementParser elementparser= ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
			WebElement wb= elementparser.getElementObj();
			for(String element:bookmarkname){
				//			WebUtility.accessWebUtility().editFormElementForLabel(wb, element, "CheckBox", "ON", "Backward");
				WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(element.trim());
				if(elem != null ){
					TLM.accessTLM().addReport("[Folders | deleteBookmark] : Checkbox Element is not null and is selected for deletion.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
				} else {
					TLM.accessTLM().addReport("[Folders | deleteBookmark] : Checkbox Element is not found.",1);
				}
				if(elem != null && !elem.isSelected()) {
					TLM.accessTLM().addReport("[Folders | deleteBookmark] : Checkbox Element is not null and is selected for deletion ONCE AGAIN.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
				}
			}
	
			elementparser= ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb= elementparser.getElementObj();
			WebUtility.accessWebUtility().selectPopupFormButton(wb, "deleteFavFolderButton");
		}
		else if (master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().deleteBookmark(Arrays.asList(bookmarkname));
			Folders.accessFolders().gotoFoldersPage();
			Browser.getBrowserInstance().delay(10);
			for (WebElement elem : ElementParser.accessParser().getListOfElements(
					"a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM")
					.getElementObj())) {
				if (elem.getText().trim().equals("Bookmarks")){
					WebUtility.accessWebUtility().clickElement(elem);  				
				}	
			}
			Browser.getBrowserInstance().delay(10);
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			
		}
	}


	/**
	 * ############################################################################################
	 * This API is used to profile a task
	 * ##############################################################################################
	 */
	public void profileTask(String folderPath,String []fileName ){
		/**
		 * This Api is used to Schedule(Profile) a file or folder in baton With testPlan

		 *Parameters:
		 *   folderPath := The path of the folder which contains file(s) to be profile
		 *   fileName := The Name of the file to be profile or the if whole folder need to be profile then just pass "ALL"
		 *   Usage
		 *      For Folder:
		 *           Folders.accessFolders().profileTask("\\\\192.168.4.150",new String []{"ALL"});
		 *      For Files :
		 *           Folders.accessFolders().profileTask("\\192.168.4.150\Data1\TestStreams\MXFStreams",new String []{"10 minutes.mxf","test_Omneon+OP47.mxf"});     
		 */

		if(master.UI_REST == "UI" ) {
		this.objBrowser.objTLM.addReport("ALB [Folders::profileTask] : This API schedule File/Folder for profile.......", 1);
		this.gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/** According to 7.1 **/
		//		List<WebElement> list = new ArrayList<WebElement>();
		//		list = ElementParser.accessParser().getListOfElements("input",
		//				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		//		for (WebElement web : list) {
		//			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
		//				web.clear();
		//				web.sendKeys(Details.get("Path"));
		//	            web.sendKeys(Keys.ENTER);
		//	            this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
		//	            		+ "Search Box  on Right side in BreadCrum.", 1);
		//	            }
		//			}
		/** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			System.out.println(web.getAttribute("class"));
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				//				web.clear();
				web.sendKeys(folderPath);

				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		if(fileName[0].equalsIgnoreCase("ALL")){
			this.objBrowser.objTLM.addReport("ALB [Folders::profileTask] : Working for Scheduling of Folder for profiling.", 1);
			Browser.getBrowserInstance().delay(10);
//			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
//			WebElement wb = elementparser.getElementObj();

			//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
//			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
			
//			WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Name");
			WebElement ele = null;
			
			String xpath = "//*[normalize-space(text())='Name']";
			for (WebElement elem1 : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
				if (elem1.isDisplayed())// following::input[1]
					ele =  elem1.findElement(By.xpath("./preceding::input[1]"));
			}
			
			if(!ele.isSelected()){
				WebUtility.accessWebUtility().clickElement(ele);
			}
			this.clickingProfileTab(); 	
			return;
		}
		else{
			this.objBrowser.objTLM.addReport("ALB [Folders::profileTask] : Working for Scheduling of File for profiling.", 1);
			for(String name:fileName){			

				this.tableParsing(name);

			}
			this.clickingProfileTab(); 
			return;
		}
		}
		else if( master.UI_REST == "REST") {
			String FilePath = null; 
			if(!fileName[0].equalsIgnoreCase("ALL")){
				for(String name:fileName){	
					FilePath = folderPath + File.separator+name;
					RestApiCaller.accessRestApiCaller().createProfiles(FilePath, null);
				}
				
			}
			else if ( fileName[0].equalsIgnoreCase("ALL")){
				 File folder = new File(folderPath);

			        if (folder.isDirectory()) {
			            File[] files = folder.listFiles();

			            if (files != null) {
			                for (File file : files) {
			                    if (file.isFile()) {
			                        String filePath = file.getAbsolutePath();
			                         RestApiCaller.accessRestApiCaller().createProfiles(filePath, null);
			                    }
			                }
			            }
			        } else if (folder.isFile()) {
			            RestApiCaller.accessRestApiCaller().createProfiles(folderPath, null);
			        } else {
			            System.out.println("The provided path is neither a valid file nor a valid directory.");
			        }
			    }			
					
			
		}
	}

	/**
	 * #########################################################################################
	 * ########################################################################################
	 */
	public void clickingProfileTab(){
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("FOLDER_BOTTOM_BUTTON"); // FOLDER_BOTTOM_BUTTON
		WebElement	wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "arrowBtnDom");
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDER_BOTTOM_BUTTON");
		wb = elementparser.getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("ALL", wb)){
			System.out.println(e.getText().trim());
			if(e.getText().trim().equals("Profile") && (e.getTagName().equals("ul")||e.getTagName().equals("a"))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on "+ e.getText() 
				+ " button for Profiling Files",1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				return;
			}
		}
	}

	/**
	 * ##################################################################################################
	 * ##################################################################################################
	 */

	public void tableParsing(String fileName){
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements(
				"ALL", ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(elem1.getText().equals(fileName)){
				WebUtility.accessWebUtility().editFormElementForLabel(ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj(), fileName, "CheckBox","ON","Backward");  
				return;
			}

		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"span", ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if ((null != elem.getAttribute("tabindex")
					&& elem.getAttribute("tabindex")
					.equals("0")) && (null!=elem.getAttribute("class") && elem.getAttribute("class").equals("dgrid-next dgrid-page-link")) ){
				elem.click();
				this.tableParsing(fileName);
			}

			if ((null != elem.getAttribute("tabindex")
					&& elem.getAttribute("tabindex")
					.equals("-1")) && (null!=elem.getAttribute("class") && elem.getAttribute("class").equals("dgrid-next dgrid-page-link dgrid-page-disabled")) ){
				return;
			}


		}

	}
	public void schedulerWithPostAction(HashMap<String, String> Details,String Action, HashMap<String, String> Actionmap, 
			HashMap<String, HashMap<String, String>> Alertmap){
		/***************************************************************************
	 HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/10 minutes.mxf");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null"); // 

		String Action = "Custom" ; // With file

		HashMap<String, String> Actionmap = new HashMap<String, String>(); 
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QWarning", "ON");
		Actionmap.put("QAction", "Move file to");
		Actionmap.put("QFileLocation", SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		Actionmap.put("QConvertion", "File Name");
		Actionmap.put("POperation", "ON");
		Actionmap.put("PWarning", "OFF");
		Actionmap.put("PAction", "Move file to");
		Actionmap.put("PFileLocation", SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		Actionmap.put("PConvertion", "File Name");
		Actionmap.put("SaveReport", "ON");
		Actionmap.put("Formats", "PDF,XML,XLS,BVR");
		Actionmap.put("Templates", "Detailed Report");
		Actionmap.put("Criteria", "Always");
		Actionmap.put("Location", SuiteUtility.accessSuiteUtility().getSharedStreamPath());

		HashMap<String, String> innerAlert1 = new HashMap<String, String>();
		innerAlert1.put("Mail", "btnreg11@nda.interrasystems.com");
		innerAlert1.put("CC", "btnreg12@nda.interrasystems.com");
		innerAlert1.put("TCP", "192.168.5.112");
		innerAlert1.put("TCPPost", "1729");
		innerAlert1.put("UDP", "192.168.5.112");
		innerAlert1.put("UDPPort", "1234");
		innerAlert1.put("HTTP", "http:/192.168.5.112");
		innerAlert1.put("Template", "Detailed Alert E-mail");
		innerAlert1.put("Event", "Task is started");

		HashMap<String, String> innerAlert2 = new HashMap<String, String>();
		innerAlert2.put("Mail", "btnreg11@nda.interrasystems.com");
		innerAlert2.put("CC", "btnreg12@nda.interrasystems.com");
		innerAlert2.put("TCP", "192.168.5.112");
		innerAlert2.put("TCPPost", "1729");
		innerAlert2.put("UDP", "192.168.5.112");
		innerAlert2.put("UDPPort", "1234");
		innerAlert2.put("HTTP", "http:/192.168.5.112");
		innerAlert2.put("Template", "Detailed Alert E-mail");
		innerAlert2.put("Event", "Task is started");
		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();
		Alertmap.put("1", innerAlert1);
		Alertmap.put("2", innerAlert2);

		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);

		 ***************************************************************************************/

		
		
		this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : This API schedule File/Folder for verification.", 1);
		
		
		String refreshPath = null;
		String temp =Details.get("Path");
		if (temp.startsWith("ftp://btngui@")) {
			temp = temp.replace("\\", "/");
			refreshPath = Details.get("Path").substring(0, temp.lastIndexOf("/"));
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				temp = temp.replace("/", "\\");
				refreshPath = Details.get("Path").substring(0, temp.lastIndexOf("\\"));
			}
		}
		
		SuiteUtility.accessSuiteUtility().clickRefreshButtonInExplorer(refreshPath);
		
//		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);	

		/** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(Details.get("Path"));
				Browser.getBrowserInstance().delay(2);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : Working for Scheduling  for Verification.", 1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		WebElement wb = elementparser.getElementObj();
		//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
//		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
		//Clicking on the Verification button
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		this.clickonRadioButtonTestPlan(webelementpop, Details.get("TestPlan"));
		//Setting Priority
		if (Details.get("Priority").equals("null")){
			this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : There is no priority to be set.", 1);
		} else {
			/******** Select Priority. *********/
			for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webelementpop)) {
				try{
					if(elem.getText().contains(Details.get("Priority"))){
						this.objBrowser.objTLM.addReport(" [ API | schedulerWithPostAction ] : "+ Details.get("Priority") +" is selected as priority.",
								1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					}
				} catch(Exception e){	}
			}
		}
		// Click on Add post verification actions checkbox.
		for(WebElement elem : ElementParser.accessParser().getListOfElements("label", webelementpop)){
			if(elem.getText().trim().equals("Add post verification actions")){
				this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
						+ "Click on Add post verification actions checkbox.", 1,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		// Click on Continue Button.
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", webelementpop)){
			if(elem.getAttribute("name") != null && elem.getAttribute("name").equals("StepB")){
				this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
						+ "Click on Continue Button.", 1,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		// Click on plus for alert button.
		WebElement postAction = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(Alertmap.keySet().size() == 2){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", postAction)){
				if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("wbPlusIcon")
						&& elem.getAttribute("value").equals("0") ){
					this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
							+ "Click on plus for alert button.", 1,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
					break;
				}
			}
		}
		// Click on report location action.
		if(Action.equals("Custom")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", postAction)){
				if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("customreportlocationcheck")){
					this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
							+ "Click on report location action.", 1,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
					break;
				}
			}
		}
		int turn = 0;
		WebElement postAction2 = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", postAction2)){
			System.out.println("Tag name : " + elem.getTagName());
			// Checkbox of quarantine Action.  
			if( turn == 0 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("savequarantine")){
				turn = 1;
				try{
					if(Actionmap.get("QOperation").equalsIgnoreCase("ON")){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Click on quarantine Action checkbox.", 1,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				//  Include files with warning(s) Checkbox of quarantine Action. 
			} else if(turn == 1 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("warningasquarantine")){
				turn = 2;
				try{
					if(Actionmap.get("QWarning").equalsIgnoreCase("ON") && (!Actionmap.get("PWarning").equalsIgnoreCase("ON"))){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Include files with warning(s) Checkbox of quarantine Action.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}

				//  copyOrMove action of quarantine Action.	
			} else if(turn == 2 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("copyOrMove")){
				turn = 3;
				try{
					if(Actionmap.containsKey("QAction")){
						for( WebElement select : ElementParser.accessParser().getListOfDescendantElements(elem)){
							if(select.getTagName().equals("option") && select.getText().equalsIgnoreCase(Actionmap.get("QAction")) ){
								this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
										+ "copyOrMove action of quarantine Action.", 1,"EQ",WebUtility.accessWebUtility().clickElement(select),1);
								break;
							}
						}
					}
				}catch(Exception e){}

				//  Enter file location for action. 	
			} else if(turn == 3 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("inputBox")){
				turn = 4;
				try{
					if(Actionmap.containsKey("QFileLocation")){
						elem.clear();
						elem.sendKeys(Actionmap.get("QFileLocation"));
					}}catch(Exception e){}

				//  Checkbox of playout Action.	
			} else if( turn == 4 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("saveplayout")){
				turn = 5;
				try{
					if(Actionmap.get("POperation").equalsIgnoreCase("ON")){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Click on playout Action checkbox.", 1,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				//  Include files with warning(s) Checkbox of playout Action. 
			} else if(turn == 5 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("warningasplayout")){
				turn = 6;
				try{
					if(Actionmap.get("PWarning").equalsIgnoreCase("ON") && (!Actionmap.get("QWarning").equalsIgnoreCase("ON"))){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Include files with warning(s) Checkbox of playout Action.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				//  copyOrMove action of quarantine Action.	
			} else if(turn == 6 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("copyOrMove")){
				turn = 7;
				try{
					if(Actionmap.containsKey("PAction")){
						for( WebElement select : ElementParser.accessParser().getListOfDescendantElements(elem)){
							if(select.getTagName().equals("option") && select.getText().equalsIgnoreCase(Actionmap.get("PAction")) ){
								this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
										+ "copyOrMove action of playout Action.", 1,"EQ",WebUtility.accessWebUtility().clickElement(select),1);
								break;
							}
						}
					}
				}catch(Exception e){}
				//  Enter file location for action. 	
			} else if(turn == 7 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("inputBox")){
				turn = 8;
				try{
					if(Actionmap.containsKey("PFileLocation")){
						elem.clear();
						elem.sendKeys(Actionmap.get("PFileLocation"));
					}
				}catch(Exception e){}
				// Click on Save report Checkbox.  	
			}else if(turn == 8 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("savereport")){
				turn = 9;
				try{
					if(Actionmap.get("SaveReport").equalsIgnoreCase("ON")){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Checkbox of Save Report Action.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				// Click on Required formats  	
			}else if(turn == 9 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("pdfreport")){
				turn = 10;
				try{
					if(Actionmap.get("Formats").contains("PDF")){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Checkbox of PDF Formets.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				// Click on Required formats 
			}else if(turn == 10 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("xmlreport")){
				turn = 11;
				try{
					if(Actionmap.get("Formats").contains("XML")){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Checkbox of XML Formets.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				// Click on Required formats 
			}else if(turn == 11 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("xlsreport")){
				turn = 12;
				try{
					if(Actionmap.get("Formats").contains("XLS")){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Checkbox of XLS Formets.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				// Click on Required formats 
			}else if(turn == 12 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("bvrreport")){
				turn = 13;
				try{
					if(Actionmap.get("Formats").contains("BVR")){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Checkbox of XLS Formets.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				// Selected required template.
			}else if(turn == 13 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("reporttemplate")){
				turn = 14;
				try{
					if(Actionmap.containsKey("Templates")){
						for( WebElement select : ElementParser.accessParser().getListOfDescendantElements(elem)){
							if(select.getTagName().equals("option") && select.getText().equalsIgnoreCase(Actionmap.get("Templates")) ){
								this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
										+ "Selected required template.", 1,"EQ",WebUtility.accessWebUtility().clickElement(select),1);
								break;
							}
						}
					}
				}catch(Exception e){}
				//  Selected required Criteria.	
			}else if(turn == 14 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("reportcriteria")){
				turn = 15;
				try{
					if(Actionmap.containsKey("Criteria")){
						for( WebElement select : ElementParser.accessParser().getListOfDescendantElements(elem)){
							if(select.getTagName().equals("option") && select.getText().equalsIgnoreCase(Actionmap.get("Criteria")) ){
								this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
										+ "Selected required Criteria.", 1,"EQ",WebUtility.accessWebUtility().clickElement(select),1);
								break;
							}
						}
					}
				}catch(Exception e){}
				//  Click on ALert saves Checkbox.	
			}else if(turn == 15 && elem.getAttribute("for") != null && 
					elem.getAttribute("for").equals("savealert")){
				turn = 16;
				try{
					if(Alertmap != null && (!Alertmap.isEmpty())){
						if(!elem.isSelected()){
							this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
									+ "Checkbox of Alert savers.", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem),1);
						}
					}
				}catch(Exception e){}
				//  Select first Alert Event.
			}else if(turn == 16 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("alerteventcol")){
				turn = 17;
				try{
					if(Alertmap != null && Alertmap.containsKey("1")){
						for( WebElement select : ElementParser.accessParser().getListOfDescendantElements(elem)){
							if(select.getTagName().equals("option") && select.getText().equalsIgnoreCase(Alertmap.get("1").get("Event")) ){
								this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
										+ "Select First Alert Event.", 1,"EQ",WebUtility.accessWebUtility().clickElement(select),1);
								break;
							}
						}
					}
				}catch(Exception e){}
				//  Select second Alert Event.
			}else if(turn == 17 && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("alerteventcol")){
				turn = 18;
				try{
					if(Alertmap != null && Alertmap.containsKey("2")){
						for( WebElement select : ElementParser.accessParser().getListOfDescendantElements(elem)){
							if(select.getTagName().equals("option") && select.getText().equalsIgnoreCase(Alertmap.get("2").get("Event")) ){
								this.objBrowser.objTLM.addReport("ALB [Folders::schedulerWithPostAction] : "
										+ "Select second Alert Event.", 1,"EQ",WebUtility.accessWebUtility().clickElement(select),1);
								break;
							}
						}
					}
				}catch(Exception e){}
				break;
			} else if(turn == 13 && Action.equals("Custom") && elem.getAttribute("data-dojo-attach-point") != null && 
					elem.getAttribute("data-dojo-attach-point").equals("inputBox")){
				if(Actionmap.containsKey("Location")){
					elem.clear();
					elem.sendKeys(Actionmap.get("Location"));
				}

			}
		}
		if(Actionmap.containsKey("QConvertion")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", postAction2)){
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("Choose")){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
			this.fileConvention(Actionmap.get("QConvertion"));
		}
		if(Actionmap.containsKey("PConvertion")){
			int count= 0;
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", postAction2)){
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("Choose")){
					if(count == 2){
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
					count = 2;
				}
			}
			this.fileConvention(Actionmap.get("PConvertion"));
		}
		if(Alertmap != null && Alertmap.containsKey("1")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", postAction2)){
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("Configure")){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
			this.addingEmailTCPUDPHTTP(Alertmap.get("1"));
		}
		if(Alertmap != null && Alertmap.containsKey("2")){
			int count= 0;
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", postAction2)){
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("Configure")){
					if(count == 2){
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
					count = 2;
				}
			}
			this.addingEmailTCPUDPHTTP(Alertmap.get("2"));
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", postAction2)){
			if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("Verify")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}

	}
	public void fileConvention(String fileconvention) {
		WebElement popupElement = SuiteUtility.accessSuiteUtility().getBatonPopup("Create naming convention");
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("input",popupElement);
		for (WebElement element : list) {
			if (null != element.getAttribute("name")
					&& element.getAttribute("name").equals("convention")) {
				element.clear();
				break;
			}
		}
		list.clear();
		list = ElementParser.accessParser().getListOfElements("a", popupElement);
		List<String> items = Arrays.asList(fileconvention.split(","));
		for (String s : items) {
			for (WebElement e : list) {
				if (e.getText().equals(s)) {
					e.click();
					this.objBrowser.objTLM.addReport("ALB [schedulerWithPostAction::fileConvention] : "
							+ "This API is used to put value in Extension of the file name in Quartanie or Playout."+ e.getText(), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}

			}
		}
		list = ElementParser.accessParser().getListOfElements("input",popupElement);
		for (WebElement el : list) {
			if (null != el.getAttribute("value")
					&& el.getAttribute("value").equals("OK")) {
				el.click();
				this.objBrowser.objTLM.addReport("ALB [schedulerWithPostAction::fileConvention] : "
						+ "Clicking on OK Button",1);
				return;
			}
		}

	}


	public void addingEmailTCPUDPHTTP(HashMap<String, String> inneMap) {
		WebElement element = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit Alert Details");
		int count = 0; 
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", element)){
			try{System.out.println(elem.getAttribute("data-dojo-attach-point"));}catch(Exception e){}
			if(count == 0 && elem.getAttribute("data-dojo-attach-point") != null 
					&& elem.getAttribute("placeholder").equals("To List...")){
				count=1;
				if(inneMap.containsKey("Mail")){
					WebUtility.accessWebUtility().setElementText(elem,inneMap.get("Mail"));	
				}
			} else if(count == 1 && elem.getAttribute("data-dojo-attach-point") != null 
					&& elem.getAttribute("placeholder").equals("CC List...")){
				count = 2;
				if(inneMap.containsKey("CC")){
					WebUtility.accessWebUtility().setElementText(elem,inneMap.get("CC"));	
				}
			} else if(count == 2 && elem.getAttribute("data-dojo-attach-point") != null 
					&& elem.getAttribute("data-dojo-attach-point").equals("tcpaddresstext")){
				count = 3;
				if(inneMap.containsKey("TCP")){
					WebUtility.accessWebUtility().setElementText(elem,inneMap.get("TCP"));				
				}
			} else if(count == 3 && elem.getAttribute("data-dojo-attach-point") != null 
					&& elem.getAttribute("data-dojo-attach-point").equals("tcpporttext")){
				count = 4;
				if(inneMap.containsKey("TCPPost")){
					WebUtility.accessWebUtility().setElementText(elem,inneMap.get("TCPPost"));				
				}
			} else if(count == 4 && elem.getAttribute("data-dojo-attach-point") != null 
					&& elem.getAttribute("data-dojo-attach-point").equals("udpaddresstext")){
				count = 5;
				if(inneMap.containsKey("UDP")){
					WebUtility.accessWebUtility().setElementText(elem,inneMap.get("UDP"));				
				}
			} else if(count == 5 && elem.getAttribute("data-dojo-attach-point") != null 
					&& elem.getAttribute("data-dojo-attach-point").equals("udpporttext")){
				count = 6;
				if(inneMap.containsKey("UDPPort")){
					WebUtility.accessWebUtility().setElementText(elem,inneMap.get("UDPPort"));				
				}
			} else if(count == 6 && elem.getAttribute("data-dojo-attach-point") != null 
					&& elem.getAttribute("data-dojo-attach-point").equals("httpaddresstext")){
				count = 7;
				if(inneMap.containsKey("HTTP")){
					WebUtility.accessWebUtility().setElementText(elem,inneMap.get("HTTP"));				
				}
			}
		}
		if(inneMap.containsKey("Template")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("option", element)){
				if(elem.getText().equals(inneMap.get("Template"))){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", element)){
			if(elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK")){
				WebUtility.accessWebUtility().clickElement(elem);	
				break;
			}
		}

	}


	public List<String> VerifyFolderIsBookMarked() {

		 List<String> list1 = new ArrayList<>();
		if(master.UI_REST == "UI") {
			Folders.accessFolders().gotoFoldersPage();
			Browser.getBrowserInstance().delay(10);
	
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Bookmarks")) {
					WebUtility.accessWebUtility().clickElement(elem);
				}
			}
			Browser.getBrowserInstance().delay(5);
			int fileName = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("Name");
				if (fileName > 0)
					break;
			}
			
			List<WebElement> l = new ArrayList<WebElement>();
			l = ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
			for (WebElement elem : l) {
				Table objTable = new Table(elem);
	
				for (WebElement ele : objTable.getElementObjListOfCell(0, fileName)) {
					list1.add(ele.getText());
				}
			}
			list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
	
		
		}
		else if(master.UI_REST == "REST") { 		
		    Object result  = RestApiCaller.accessRestApiCaller().getListOfBookmark("name");
		  
		    if (result instanceof List<?>) {
		        for (Object obj : (List<?>) result) {
		            if (obj instanceof String) {
		                list1.add((String) obj);
		            }
		        }
		    }
		   
		   
		}
		 return list1;
	}

	public void scheduleTaskWithVersion(String Path,String TestPlan,String Priority,String Version){

		System.out.println(TestPlan+Version);
		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTaskWithVersion] : This API schedule File/Folder for verification With Version.", 1);
		if(master.UI_REST == "UI") {
			SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
			Browser.getBrowserInstance().delay(2);
			/** According to 7.1 **/
			//		List<WebElement> list = new ArrayList<WebElement>();
			//		list = ElementParser.accessParser().getListOfElements("input",
			//				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
			//		for (WebElement web : list) {
			//			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
			//				web.clear();
			//				web.sendKeys(Path);
			//                web.sendKeys(Keys.ENTER);
			//                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
			//                		+ "Search Box  on Right side in BreadCrum.", 1);
			//                }
			//			}
			/** According to 7.2 **/
			for (WebElement web : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
					web.click();
					this.objBrowser.objTLM.addReport("ALB [Folders:: scheduleTaskWithVersion] : Clicked on explore registered locations", 1);
					break;
				}
			}
	
			Browser.getBrowserInstance().delay(2);
			for (WebElement web : ElementParser.accessParser().getListOfElements("input",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
					//				web.clear();
					web.sendKeys(Path);
					web.sendKeys(Keys.ENTER);
					this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
							+ "Search Box  on Right side in BreadCrum.", 1);
					break;
				}
	
			}
			this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTaskWithVersion] : Working for Scheduling  for Verification.", 1);
			Browser.getBrowserInstance().delay(2);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
			WebElement wb = elementparser.getElementObj();
			//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
			//Clicking on the Verification button
			elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
			wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			this.clickonRadioButtonTestPlan(webelementpop, TestPlan, Version);
			//Setting Priority
			//		this.setPriority(webelementpop, Priority);
			if (Priority.equals("null")){
				this.objBrowser.objTLM.addReport("ALB [Folders::SetPriority] : There is no priority to be set.", 1);
			} else {
				/******** Select Priority. *********/
				for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webelementpop)) {
					try{
						if(elem.getText().contains(Priority)){
							this.objBrowser.objTLM.addReport(" [ API | scheduleTask ] : "+ Priority +" is selected as priority.",
									1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						}
					} catch(Exception e){	}
				}
			}
			this.clickverifybutton(webelementpop);
		}
		else if(master.UI_REST == "REST") {
			// Path path = Paths.get(Path); // first create Path
//		        HashMap<String, String> taskMap = new HashMap<>();
//		        if (Files.isRegularFile(path)) {
//		            taskMap.put("media_file", path.toString()); 
//		        } else if (Files.isDirectory(path)) {
//		            taskMap.put("media_folder", path.toString()); // path.toString()
//		        }
//		        taskMap.put("priority", Priority); // assuming Priority is a String
//		        taskMap.put("test_plan", TestPlan); // assuming TestPlan is a String
//		        taskMap.put("test_plan_version", Version); // assuming Version is a String
//
//		        RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
			
		        
		        Path path = Paths.get(Path);
		        HashMap<String, String> taskMap = new HashMap<>();

		        // Normalize path for JSON (use double backslashes and local drive if needed)
		        String finalPath = path.toString();

		        if (Files.isRegularFile(path)) {
		            taskMap.put("media_file", finalPath);
		        } else if (Files.isDirectory(path)) {
		            taskMap.put("media_folder", finalPath);
		        }

		        // Ensure correct data types
		        taskMap.put("priority", Priority); // e.g., "Normal", "High", etc.
		        taskMap.put("test_plan", TestPlan);
		        taskMap.put("test_plan_version", String.valueOf(Version)); // Integer, not String


		        // Send to API
		        RestApiCaller.accessRestApiCaller().createTask("", "Create a Task with versioned testplan", taskMap, null);
		}
	}

	public void clickonRadioButtonTestPlan(WebElement wbObj, String value,String version) {
		int flag=0;
		// Adding the code to change the pop up test plan count from 12 to 50
		for (WebElement element : ElementParser.accessParser().getListOfElements("option", wbObj)) {
			if (element.getText().equals("50")) {
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : Row per page 50 selected .. ",1,"EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		wbObj = SuiteUtility.accessSuiteUtility().getBatonPopup("Verify | Select Test Plan"); 
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wbObj)) {
				Table objTable = new Table(tab);
				try {for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
					if (ele.getText().equalsIgnoreCase(value)) {
						try {
							int row = objTable.getRowCount();
							int col = objTable.getColCountOfRow(row - 1);
							for (int i = 0; i < row; i++) {
								for (int j = 0; j < col; j++) {
									for (WebElement elem2 : objTable.getElementObjListOfCell(i,j)) {
										boolean select = false;
										if (elem2.getTagName().equals("input") && elem2.getAttribute("type").equals("radio")) {
											TLM.accessTLM().addReport(" [ Folders | Click on Radio Button ] : "	+ "Clicking done on the "
													+ elem2.getAttribute("type")+ " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(	elem2) == 1 ? 1 : 0,1);
											flag=1;
											select = elem2.isSelected();
											System.out.println("The value of select is   "	+ select);
											if (select == false) {
												TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Second Time for  label of "
														+ " Test Plan  .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0,1);
											}
										}
										if(elem2.getTagName().equals("span") && elem2.getAttribute("role")!=null && elem2.getAttribute("role").equals("option")
												&& elem2.getText().equals("Select Version")){
											elem2.click();
											WebElement versionitem=ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
											for(WebElement e:ElementParser.accessParser().getListOfElements("td",versionitem)){
												System.out.println("The value entered in the value is    "+e.getText());
												if(e.getText().equals(version)){
													TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on the version of the  Test Plan  .. ",
															1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1: 0,1);
													return;
												}
											}
										}
									}
								}
							}
						} catch (Exception e) {
						}
					}
				}
				} catch (Exception e) {	}
			}
			if(flag==0){
				TLM.accessTLM().addReport(" [ Folders |Test Plan]Test Plan Does not exist ......", 1,"EQ", 0, 1);
				return;
			}
		} catch (Exception e) {
		}
	}



	public void searchFilePathUsingBreadCrumb(String path)
	{
		SmartFolderOR.getElement("BatonNavigationBar").click();

		SmartFolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(path);
		SmartFolderOR.getElement("INPUT_BatonNavigationBar").click();
		SmartFolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER);
		Browser.getBrowserInstance().delay(3);

	}

	public void addIgnoredFileExtension(ArrayList<String> ext) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		Vector SharedStream = new Vector();
		for(int i = 0;i<ext.size();i++){
			SharedStream.addElement(ext.get(i));
			try {
				AdminBaton.execute("Setup.Settings.IgnoredFiles.addIgnoredFileExtension", SharedStream);
			} catch (Exception e) {
				this.objBrowser.objTLM.addReport(
						" [Report::MonitorTask] : Unable to add extension>>> " + e.getMessage(), 1, "EQ", 1, 1);
			}
			SharedStream.clear();
		}
	}

	public void deleteIgnoredFileExtension(ArrayList<String> ext) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		Vector SharedStream = new Vector();
		for(int i = 0;i<ext.size();i++){
			SharedStream.addElement(ext.get(i));
			try {
				AdminBaton.execute("Setup.Settings.IgnoredFiles.deleteIgnoredFileExtension", SharedStream);
			} catch (Exception e) {
				this.objBrowser.objTLM.addReport(
						" [Report::MonitorTask] : Unable to Delete extension>>> " + e.getMessage(), 1, "EQ", 1, 1);
			}
			SharedStream.clear();
		}

	}

	
	/***
	 * This method is used to verify and profile file by adding Asset
	 * @param fileTobeVerified  : File path which user want to verify or profile
	 * @param assetList         : List of Asset to add
	 * @param TestPlan          : Testplan in case of Verify
	 * @param Action            : Profile or Verify
	 */
	public void verifyFileAddingAsset(String fileTobeVerified, ArrayList<String>assetList, String TestPlan, String Action) {
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Folders.accessFolders().searchFilePathUsingBreadCrumb(fileTobeVerified);
		Browser.getBrowserInstance().delay(2);
		WebElement dropdown = FolderOR.getElement("ARROW_ICON");
		TLM.accessTLM().addReport("Clicking on Arrow Button ",1, "EQ",WebUtility.accessWebUtility().clickElement(dropdown),1);
		String Xpath = null;
		Browser.getBrowserInstance().delay(2);
		WebElement ele = FolderOR.getElement("ADD_ASSET");
		TLM.accessTLM().addReport("Clicking on AddAsset Button",1, "EQ",WebUtility.accessWebUtility().clickElement(ele),1);
		Browser.getBrowserInstance().delay(5);
		for(int i=0; i<assetList.size(); i++) {
			Xpath = "//input[@type='text' and @placeholder='Enter absolute path to select in hierarchy']";
			ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			ele.click();
			ele.sendKeys(assetList.get(i));
			ele.sendKeys(Keys.ENTER);
		}
		if(Action.contains("Profile")) {
			TLM.accessTLM().addReport("Clicking on Profile button ", 1);
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Profile");
			return;
		}
		else if(Action.contains("Verify")) {
			TLM.accessTLM().addReport("Clicking on Verify button ", 1);
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Verify");
			ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(TestPlan);
			TLM.accessTLM().addReport("Selecting Test Plan ", 1,"EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Verify");
		}
	}
	
	public HashMap<String, String> getLocationAndPathIdRestAPI(String ContentLocation) {
		String location = null;
		HashMap<String,String> hm = new HashMap<String,String>();
		HashMap<String,String> locationandpathid = new HashMap<String,String>();
		RestApiCaller.accessRestApiCaller().getListOfContentLocation(token);
	    return locationandpathid;
	}

}