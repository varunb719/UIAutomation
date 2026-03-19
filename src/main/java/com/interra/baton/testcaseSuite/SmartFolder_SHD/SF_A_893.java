package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import io.restassured.response.Response;

import com.interra.baton.controller.TLM;
public class SF_A_893 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", " Verify on one content location: Verify that the field validation is happening fine for Start timecode field.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_893");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_893 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws UnsupportedEncodingException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for SF_A_893.",1);
		
		
		/**
		 
		"1. Register one smart folder.
		2. Enable the advanced mode for this smart folder.
		3. Click to edit the Pre-QC filter.
		4. Select Matches any of the criteria.
		Select Content->Start timecode.
		5. Try and enter different values in hh, mm, ss, msec fields."
		* Register Smart Folder
		 *
		 */
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	       
	    if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
	    	path = path.replaceAll("/", "\\\\");
			System.out.println("The smart Folder Path is    " + path);
		} else {
			System.out.println("Code is running in Mac");
		}
		Response SF ;
		JSONObject responseobj;
		String SFId ;
		// Register Smart Folder using REST API 
		 SF = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().registerSFUsingRESTAPI( path, "SF_A_893" , "SmartFolder REST API", token);
		 responseobj = new JSONObject(SF.getBody().asString());
		
		 // Smart Folder ID
		 SFId = responseobj.getString("id");
			
		
			JSONObject root = new JSONObject();
	  
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Start Timecode","is","09:62:62:1000"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
	
		int flag = 0;
//		List<WebElement> xpath = Browser.getBrowserInstance().getDriverInstance().
//				findElements(By.xpath("//span[@data-dojo-attach-point='criteriaerrorbox']"));
		
		List<WebElement> spanElements = SuiteUtility.accessSuiteUtility().getspanDOJO("criteriaerrorbox");
			
		for(WebElement s : spanElements) {
			if(s.isDisplayed() || s.isEnabled()) {
				try{
					Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
					action.moveToElement(s).perform();
				Browser.getBrowserInstance().delay(1);
				for (WebElement el : ElementParser.accessParser().getListOfElements(
						"div",ElementParser.accessParser().processElementAsForm("TOOLTIPPERRORSPAN").getElementObj())){
					System.out.println(el.getText());
					if(el.getText().contains("Seconds value can not be greater than 59") 
				    && el.getText().contains("Minutes value can not be greater than 59")
					&& el.getText().contains("Msec value can not be greater than 999"))
							{
						flag+=1;
						}
					}
				}catch(Exception e){}
			}	
			
		}
		if(flag > 0){
			TLM.accessTLM().addReport("[REPORT | Testcase] :mm and ss fields should not except values more than 59 and error should be reported on saving such values.\r\n"
					+ "Msec field should nor except value more than 999 error should be reported on saving such value..",1,"EQ",1, 1);
			} else { 
				TLM.accessTLM().addReport("[REPORT | Testcase] :mm and ss fields should not except values more than 59 and error should be reported on saving such values.\r\n"
						+ "Msec field should nor except value more than 999 error should be reported on saving such value.",1,"EQ",0, 1);
				}
		}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SF_A_893 ..... ",
				1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			e.printStackTrace();
		}

		
	}

}
