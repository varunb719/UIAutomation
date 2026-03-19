package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_A_909 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify on one content location: Verify the working of 'customize' button when user try to schedule any file manually. ");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_909");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_909(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_909 ..... ",

				1);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_909");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_909_move");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_909", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		Response response_Filters = null;

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[] { "Global Test Plan", "normal", "", "" });
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
				"Pre QC", null);
		if (response_Filters.getStatusCode() != 200) {
			TLM.accessTLM().addReport(
					"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
							+ response_Filters.getBody().asString(),
					1, "EQ", 0, 1);
			return;
		}

		TreeMap<String, String[]> innerMap3 = new TreeMap<String, String[]>();
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
		innerMap3 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "PostQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("copy", new String[] { moveLocation });
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
				"Post QC", null);
		if (response_Filters.getStatusCode() != 200) {
			TLM.accessTLM().addReport(
					"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
							+ response_Filters.getBody().asString(),
					1, "EQ", 0, 1);
			return;
		}
		
		
		Navigator.navigateTo("Smart Folders");
		SmartFolder.accessSmartFolder().NavigateToSFExplorer(path);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Refresh");
		
		WebElement lastModifiedHeader = this.objBrowser.getDriverInstance().findElement(
			    By.xpath("//th[normalize-space()='Last Modified']")
			);
			lastModifiedHeader.click();
		
		Browser.getBrowserInstance().delay(5);

		WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));
		WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//th[.//input[@type='checkbox']]//input")));
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Able to select the file.", 1,
				"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(checkbox)==1 ? 1 : 0, 1);
		
		List<WebElement> arrows = this.objBrowser.getDriverInstance().findElements(By.xpath("//span[@class='arrowicon']"));

		for (WebElement arrow : arrows) {
		    if (arrow.isDisplayed()) {
		    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Arrow.", 1,
						"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(arrow)==1 ? 1 : 0, 1);
		        break;   // stop after clicking the visible one
		    }
		}

		
		
		
		List<WebElement> profiles = this.objBrowser.getDriverInstance().findElements(By.xpath("//li[@data-dojo-attach-point='profileBtnDom']"));

		for (WebElement profile : profiles) {
		    if (profile.isDisplayed()) {
		    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Profile.", 1,
						"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(profile)==1 ? 1 : 0, 1);
		        break;   // stop after clicking the visible one
		    }
		}
		
		
		
		
		ArrayList<String> list;
		
		list=(ArrayList<String>) Profiler.accessProfiler().getAllProfileWithIncreasedTimeLimit();
        if(list.size()==1 && list.get(0).equals("Shakira.mp4")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : Correct file is Profiled through Smart Folder Explorer Page .......", 1,"EQ",1,1);
        	 
        }
        else{
        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] :Correct file is Profiled through Smart Folder Explorer Page .......", 1,"EQ",0,1);
        	 return;
        }
        
	     int count = 0;
	     int flag=1;
			while(count<5){

				List<String> originlist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				
				List<String> moveList= new ArrayList<String>();
				moveList=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");					
				
				if(originlist.size()==1 && moveList.size()==1){
			    		flag=0;
			    		break;
			    	}
			    	
				
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Manually Profiling from Smart older Explorer Page is working fine."
	  						 + " .. ", 1, "EQ", flag, 1);
		
		
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_909 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_909";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_949_move"));

	}

}
