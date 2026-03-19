package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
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
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class Profiler {

	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private XmlRpcClient AdminBaton;
	private static Profiler objProfiler = null;
	private WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(30));

	// Class constructor declared here
	private Profiler() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static Profiler accessProfiler() {
		if (objProfiler == null) {
			synchronized (Profiler.class) {
				if (objProfiler == null) {
					objProfiler = new Profiler();
				}
			}
		}
		return objProfiler;
	}
	/** This Api is used to Go to Profiler Page */
	public void gotoProfiler() {
		/**
		 * This method is used to move to Profiler Page
		 * @Params: none
		 * Usage:
		 *     Profiler.accessProfiler().gotoProfiler()
		 */
		this.objBrowser.objTLM.addReport("ALB [Profiler::gotoProfiler] : This API takes user to Profiler Page.", 1);
		Navigator.navigateTo("Profiles");
		//		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		//		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
		//				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
		//			if (elem.getText().trim().equals("Profiles")) {
		//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ",
		//						1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
		//				break;
		//				}
		//			}
	}

	/** This API is used to Create Test Plan from Profiled file */
	public void generateProfiledTestPlan(ArrayList<String> list, String testPlanName){
		/**
		 * This Api is used to Generate the Test Plan from the Profiled Files
		 * Parameters :Array list is passed which contains the file name for which user want to create testplan
		 *             testPlanName:The user need to pass the name which he want to give to test plan
		 * 
		 * @Usage:
		 *      ArrayList<String> list= new ArrayList<String>();
		      	list.add("Err_Omkara.mp3");
	 			list.add("Main Hoon Don.mp3");

				Profiler.accessProfiler().generateProfiledTestPlan(list,"Rakshit");
		 */
		if(master.UI_REST == "UI") {
	
			this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : This API is used to generate test plan from Profile.", 1);
			Navigator.navigateTo("Profiles");
			Browser.getBrowserInstance().delay(3);
			for(String element:list){
				selectProfiledFile(element);
				this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Select profileed task [" + element + "].", 1);
			}
			Browser.getBrowserInstance().delay(2);
			this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on Generate testplan button.", 1 , "EQ" , 1,	
					WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_GENERATE_TESTPLAN")));
			Browser.getBrowserInstance().delay(7);
			WebElement popupElm = SuiteUtility.accessSuiteUtility().getBatonPopup();
			WebElement TextElem = popupElm.findElement(By.xpath("//input[@name='testplanname']"));
			WebUtility.accessWebUtility().setElementText(TextElem, testPlanName);
	//		enterTestplanName(testPlanName);
			this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Enter testplan Name :  [" + testPlanName + "].", 1);
			Browser.getBrowserInstance().delay(2);
			
			this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on Generate button in POP up.", 1 , "EQ" , 1,	
					WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_POPUP_GENERATE_BUTTON")));
			Browser.getBrowserInstance().delay(10);
			try{
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_POPUP_GENERATE_BUTTON"));
				Browser.getBrowserInstance().delay(2);
			}catch(Exception error){ }
			this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on Stay on this page button in POP up.", 1 , "EQ" , 1,	
					WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("TESTPLAN_STAY_ON_THIS_PAGE")));
			Browser.getBrowserInstance().delay(5);
			}
		else if(master.UI_REST == "REST") {
			
			RestApiCaller.accessRestApiCaller().generateProfiledTestPlan(list,testPlanName);
			
		 }
	}

	/** This API is used to Delete the Profile Task */
	public void deleteProfileTask(String[] deleteProfiletask, int tab){
		/**
		 * This API is used to delete Profile Task 
		 * @Parameters:
		 *     Array of String containing list of task that are to be deleted 
		 *     int tab= 1 or 0
		 * @Usage:
		 *      
		 * 		String []s={"Err_Omkara.mp3","Main Hoon Don.mp3"};
				Profiler.accessProfiler().deleteProfileTask(s,1);
		 */
		this.objBrowser.objTLM.addReport("ALB [Profiler::deleteProfileTask] : Delete the Profiled task.",tab);
		if( master.UI_REST == "UI") {
			
			Navigator.navigateTo("Profiles");
			for(String element : deleteProfiletask){
				selectProfiledFile(element);
				this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Select profileed task [" + element + "].", 1);
			}
			Browser.getBrowserInstance().delay(2);
			this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on Delete Profile button.", 1 , "EQ" , 1,	
					WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_DELETE_BUTTON")));
			Browser.getBrowserInstance().delay(2);
			this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on OK button.", 1 , "EQ" , 1,	
					WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_POPUP_DELETE_BUTTON")));
			Browser.getBrowserInstance().delay(2);
		}
		else if( master.UI_REST == "REST") {
			for (String path : deleteProfiletask) {
				 String medieFilePath = getpathByProfileFileName(path, null);
		        RestApiCaller.accessRestApiCaller().deleteGivenProfile(medieFilePath, null);
		    }
			
			WebUtility.accessWebUtility().refreshBrowser();
		}
	}
	 public List<String> getIdsByFileName(String fileName, String token) {
	        Object profilesResponse = RestApiCaller.accessRestApiCaller().getListOfAllProfile("", token);
	        List<String> matchingIds = new ArrayList<>();
	        if (profilesResponse instanceof List<?>) {
	            List<Map<String, Object>> profileList = (List<Map<String, Object>>) profilesResponse;
	            for (Map<String, Object> profile : profileList) {
	                String mediaFile = (String) profile.get("media_file");
	                if (mediaFile != null && mediaFile.contains(fileName)) {
	                    String id = (String) profile.get("id");
	                    matchingIds.add(id);
	                }
	            }
	        }

	        // Return the list of matching IDs
	        return matchingIds;
	    }
	 
	 public String getpathByProfileFileName(String fileName, String token) {
	        Object profilesResponse = RestApiCaller.accessRestApiCaller().getListOfAllProfile("", token);
	        String mediaFilePath = "";
	        if (profilesResponse instanceof List<?>) {
	            List<Map<String, Object>> profileList = (List<Map<String, Object>>) profilesResponse;
	            for (Map<String, Object> profile : profileList) {
	                String mediaFile = (String) profile.get("media_file");
	                System.out.println(mediaFile);
	                if (mediaFile != null && mediaFile.contains(fileName)) {
	                    mediaFilePath = (String) profile.get("media_file");
	                    break;
	                }
	            }
	        }

	        // Return the list of matching IDs
	        return mediaFilePath;
	    }
	 
	 
	/** This API is used to Delete All Profile Task. */
	public void deleteAllProfileTask(){
		/*****************************************************************
		 * This API is used to delete All Profile Task. 
		 * @Parameters : No parameter required. 
		 * @Usage : Profiler.accessProfiler().deleteAllProfileTask();
		 ******************************************************************/
		
		this.objBrowser.objTLM.addReport("ALB [Profiler::deleteAllProfileTask] : Delete the Profiled task.",1);
		if( master.UI_REST == "UI") {
			
		Navigator.navigateTo("Profiles");
		wait.until(ExpectedConditions.invisibilityOf(TestplanOR.getElement("PAGE_LOADING")));
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "File", "CheckBox", "ON","Backward");
		Browser.getBrowserInstance().delay(2);
		this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on Delete Profile button.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_DELETE_BUTTON")));
		Browser.getBrowserInstance().delay(2);
		this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on OK button.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_POPUP_DELETE_BUTTON")));
		Browser.getBrowserInstance().delay(2);
		}
		else if( master.UI_REST == "REST") {
			
//			 Object responseBody = RestApiCaller.accessRestApiCaller().getListOfAllProfile("", null);
//		        
//		        // Step 2: Initialize the list to store IDs
//		        List<String> idList = new ArrayList<>();
//		        
//		        // Step 3: If the response is a list of profiles, process it
//		        if (responseBody instanceof List<?>) {
//		            List<Map<String, Object>> profileList = (List<Map<String, Object>>) responseBody;
//
//		            // Step 4: Loop through each profile and extract the "id"
//		            for (Map<String, Object> profile : profileList) {
//		                String id = (String) profile.get("id");
//		                if (id != null) {
//		                    idList.add(id); // Add the extracted ID to the list
//		                }
//		            }
//		        }
//		        
//		        // Step 5: Return the list of IDs
//		        System.out.println(idList);
		        
		        RestApiCaller.accessRestApiCaller().deleteProfiles(null);
		    }

		   


		//		this.gotoProfiler();
		//		Browser.getBrowserInstance().delay(3);
		//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		//		WebElement wb = elementparser.getElementObj();
		//		WebUtility.accessWebUtility().editFormElementForLabel(wb, "File", "CheckBox", "ON","Backward");
		//		
		//		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		//		WebElement wb2 = elementparser2.getElementObj();
		//		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb2)){
		//			if(elem.getText().equals("Delete")){
		//				TLM.accessTLM().addReport(" [ REPORT | deleteAllCheckers ] : Click on Delete Button successfully... ", 1, 
		//						"EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
		//				break;
		//			}
		//		}
		//		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		//		TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on OK Button successfully... ", 1, "EQ",
		//				WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
	}



	/** This API wait till all task profiled. */
	public void waitForTaskFinished(){
		Navigator.navigateTo("Tasks");
		Navigator.navigateTo("Profiles");
		Browser.getBrowserInstance().delay(3);
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("200")){
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : Row per page 200 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		Navigator.navigateTo("Tasks");
		Navigator.navigateTo("Profiles");
		Browser.getBrowserInstance().delay(2);
		int Exit = 0;
		int file = 0;
		int max = 0 ;
		do{
			file = 0;
			Exit = 0;
			Navigator.navigateTo("Tasks");
			Browser.getBrowserInstance().delay(2);
			
			Navigator.navigateTo("Profiles");
			for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				try{
					if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("status")){
						if(elem.getAttribute("src").contains("status_finished")
								|| elem.getAttribute("src").contains("status_aborted")
								|| elem.getAttribute("src").contains("status_cancelled")){
							file ++;
							this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "+file+" Files get scheduled.",1);
						}else{
							Exit = 1;
							this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : Files is in Process State..",1);
							Browser.getBrowserInstance().delay(1);
							max ++;
							break;
						}
					}
				}catch(Exception e){
				}
			}
			if(Exit == 0){
				this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
						+ "All File ( "+ file +" ) get completed scheduled.",1);
			}
			if(max >30){
				break;
			}
		}while(Exit == 1) ;

		if(max >180){
			this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
					+ "All File ( "+ file +" ) not get completelly scheduled.",1);
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			try{
				AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
			}
		}

	}	

	//Added the Api for the wait for task to finish in profile
	public List<String> getAllProfileWithIncreasedTimeLimit(){
		this.objBrowser.objTLM.addReport("ALB [Task::getAllProfileWithIncreasedTimeLimit] : "
				+ "This API is used to getAllProfileWithIncreasedTimeLimit.", 1);
		List<String> list = new ArrayList<String>();
		int flag = 0;
		int exit = 0;
		/**********************************************/

		while(flag < 18){
			int bit = 0;

			this.gotoProfiler();
			Browser.getBrowserInstance().delay(2);
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				if(elem.getText().equals("There are no Profile to display.")){
					System.out.println("Waiting for Profile.");
					bit = 1;
					break;
				}
			}
			if(bit == 1){
				flag += 1 ;
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			}else
				flag = 19;
		}
		/**********************************************/
		if(flag == 18){
			System.out.println("File not get scheduled.");
			exit = 1;
		}else{
			System.out.println("Some files get scheduled.");
		}
		/**********************************************/
		if(exit == 0){
			int count = 1;
			int fileNumber = 0 ;
			do{
				fileNumber = count-1;
				count = 0;
				//				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				this.gotoProfiler();
				Browser.getBrowserInstance().delay(10);
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
					if(elem.getAttribute("type").equals("checkbox")){
						count +=1 ;
					}
				}
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			}while(fileNumber != count-1);
			/**************************************************/
			this.gotoProfiler();
			int FileCol = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elem);
				FileCol = objTable.getColIdxOfHeader("File");
				if (FileCol > 0)
					break;
			}

			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elemObj);
				try {
					list.add(objTable.getCellInstance(0, FileCol).getText()); 
				}catch(Exception e){}
			}
		}
		if(list.contains("File")){
			list.remove("File");
			return list;
		}else {
			return list;
		}
	}

	public void selectProfiledFile( String Name){
		String xpath = "//tr[contains(.,'" + Name + "')]//input[@type='checkbox']";
		SuiteUtility.accessSuiteUtility().setCheckBox(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)) ,1);
	}

	public void enterTestplanName( String Name){
		String xpath = "//div[@role='dialog' and contains(.,'"+SuiteUtility.accessSuiteUtility().getValue("Generate Test Plan")+"')]//input[@type='text' and @value!='Χ ']";
		WebElement elem = null;
		for(WebElement elem1 : (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)))
		{
			if(elem1.isDisplayed())
			{	
				elem = elem1;
				break;
			}
		}
		WebUtility.accessWebUtility().setElementText(elem, Name);
		WebUtility.accessWebUtility().clickElement(elem);
	}

	public void generateTestPlanInVR(String TestPlanName){
		/************* Click on Create TestPlan. *******************/
		this.objBrowser.objTLM.addReport("ALB [Profiler :: generateTestPlanInVR ] : Clicked on Configure button.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("VR_CONFIGURE_BUTTON")));
		Browser.getBrowserInstance().delay(2);
		this.objBrowser.objTLM.addReport("ALB [Profiler :: generateTestPlanInVR ] : Clicked on Generate Test Plan button.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_TESTPLAN")));
		Browser.getBrowserInstance().delay(2);
		WebElement wb = SuiteUtility.accessSuiteUtility().getBatonPopup();
		this.objBrowser.objTLM.addReport("ALB [Profiler :: generateTestPlanInVR ] : Enter testplan name.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().setElementText(CommonUtility.getDisplayedElement("VR_ENTER_TESTPLAN_POPUP"),TestPlanName));
		Browser.getBrowserInstance().delay(2);
		this.objBrowser.objTLM.addReport("ALB [Profiler :: generateTestPlanInVR ] : Clicked on Genearate button.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_POPUP_BUTTON")));
		Browser.getBrowserInstance().delay(2);
		try{
			WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_POPUP_BUTTON"));
			Browser.getBrowserInstance().delay(2);
		}catch(Exception error){ }
		Browser.getBrowserInstance().delay(2);
		for(WebElement e: ElementParser.accessParser().getListOfElements("ALL", wb)){
			try{
				if(e.getAttribute("data-dojo-attach-point").equals("closeButtonNode")){
					e.click();
					break;
				}
			}catch(Exception e2){}
		}
	}

	/***
	 * This API is used to Profile given file
	 * @param Path : File Path 
	 * Call : Profiler.accessProfiler().profileFileUsingAPI(FilePath);
	 */
	public void profileFileUsingAPI(String FilePath) {
		/*** Schedule file for Profiling. ***/
		
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector parameters1 = new Vector();
			parameters1.addElement(FilePath);
			try {
				AdminBaton.execute("Profiles.profileFile", parameters1);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
	
	
	public void waitForTaskFinishedusingAPI() {

		this.objBrowser.objTLM.addReport("ALB [Task::waitForTaskFinished] : This API is used to waitForTaskFinishedusingAPI.", 1);
		Object AllTask = null;
		Object TaskInProgress = null;
		Object TaskInQueue = null;
		int alltask = 0;
		int taskinprogress = 0;
		int taskinqueue = 0;
		int counter = 0;
		int secondCounter = 0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		do {
			try {
				AllTask = AdminBaton.execute("Profiles.allProfiles", new Vector());
				ArrayList array = new ArrayList((Vector<String>) AllTask);
				alltask = array.size();
			} catch (Exception error) {
				System.out.println(error.toString());
			}
			try {
				TaskInProgress = AdminBaton.execute("Tasks.tasksInProgress", new Vector());
				ArrayList array = new ArrayList((Vector<String>) TaskInProgress);
				taskinprogress = array.size();
			} catch (Exception error) {
				System.out.println(error.toString());
			}
			try {
				TaskInQueue = AdminBaton.execute("Tasks.tasksInQueue", new Vector());
				ArrayList array = new ArrayList((Vector<String>) TaskInQueue);
				taskinqueue = array.size();
			} catch (Exception error) {
				System.out.println(error.toString());
			}
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
			}
			counter += 1;
			if (counter == 3600) {
				break;
			}
			if(taskinqueue == 0 && taskinprogress == 0 && alltask == 0 ){
				secondCounter += 1;
				if(secondCounter == 30 ){
					this.objBrowser.objTLM.addReport("No file comes for Profilling.",1);
					break;
				}
			}
		} while (alltask == 0 || taskinqueue != 0 || taskinprogress != 0);
		/*****************************************************************/
		if (counter == 3600) {
			this.objBrowser.objTLM
					.addReport("[ API | waitForTaskFinished ] : " + "All File not get completelly Profiled.", 1);
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			try {
				AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			} catch (Exception e) {
				System.out.println("No Task to delete");
			}
		} else {
			this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : " + "All File get completelly Profiled.",
					1);
		}
		Navigator.navigateTo("Tasks");
		Navigator.navigateTo("Profiles");
	
	}

}

