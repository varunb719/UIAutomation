package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class POS_GUI_S0678 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO", "Verify that Email Alert Do contains the Destination path of file if Destination file path is specified in Email template and Smart Folder Post QC Move operation is performed on Media file");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0678");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_S0678(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0678 ..... ",
		
						1);
		
		String emailAlertTemplate = "POS_GUI_S0678";
		String copyEmailTemplate =  RestApiCaller.accessRestApiCaller().actionOnEmailTemplate("New Template",emailAlertTemplate,"copy",null);
		
        
        Navigator.navigateTo("E-mail Alert Templates");
        
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        Browser.getBrowserInstance().delay(2);
        WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText(emailAlertTemplate));
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        
        WebUtility.accessWebUtility().selectFormButton(null, "Edit");
        
        WebElement button = this.objBrowser.getDriverInstance().findElement(
        	    By.xpath("//span[@title='Insert custom information']")
        	);
        button.click();
        
        WebElement menuItem = this.objBrowser.getDriverInstance().findElement(
        	    By.xpath("//td[normalize-space()='Task Information']")
        	);
        	menuItem.click();
        	
    	WebElement menuItemInner = this.objBrowser.getDriverInstance().findElement(
    		    By.id("Task.destinationPath_text")
    		);
    	menuItemInner.click();
    	
    	
    	WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		// Clean Email Queue.
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
//		 data = SuiteUtility.accessSuiteUtility().readLatestMail(Values);
		 
		  String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_S0678");
			SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
			String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_S0678_moveLocation");
			SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
			
			String SFId = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "POS_GUI_S0678", "SmartFolder REST API", null).getBody().asString()).optString("id", null);
			
			if (SFId == null) {
				TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
				return;
			}
			
			String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
			
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3", path);
			  /*** Adding the Pre QC condition   ***/
				TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
				TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
				TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
				TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
				innemap.put("Filter Name", new String[]{"PREQC"});
				outermap.put("Basic Information", innemap);
				inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				outermap.put("Criteria selection:", inneMap1);
				inneMap2.put("QC", new String[]{"Global Test Plan"});
				outermap.put("Perform this action", inneMap2);
				SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
				
				/*** Now Add Post QC   ***/
				outermap = new TreeMap<String, TreeMap<String,String[]>>();
				innemap  = new TreeMap<String, String[]>();
				inneMap1 = new TreeMap<String, String[]>();
				inneMap2 = new TreeMap<String, String[]>();
				innemap.put("Filter Name", new String[]{"PostName"});
				outermap.put("Basic Information", innemap);
				inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
				outermap.put("Criteria selection:", inneMap1);
				inneMap2.put("Move", new String[]{moveLocation});
				outermap.put("Perform this action", inneMap2);


				TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
				TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
				inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
				inneMap4.put("E-mail Template:", new String[]{"POS_GUI_S0678"});
				outermap1.put("File copy or move ends", inneMap4);
				SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Post QC");
			  
			   
			   
			  
				
			  ArrayList<String> list=new ArrayList<String>();
			  list.add(path);
			  SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
			  list.clear();
			  list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
			   if(list.size()==1  && list.contains("Main Hoon Don.mp3")){
			    	 this.objBrowser.objTLM
			 		.addReport("MESS :Baton schedule correct files from the Smart Folder. . ..", 1,"EQ",1,1);
			    	 
			    }
			   else{
			   this.objBrowser.objTLM
				.addReport("MESS :Baton schedule correct files from the Smart Folder. .." + list, 1,"EQ",0,1);
			   
			   return;
			   }
			   MonitorTask.accessMonitorTask().waitForTaskFinished();
			   int count = 0;
			   int flag=0;
				while(count<10){
					
					List<String> movelist= new ArrayList<String>();
					movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				    	if(movelist.size()==1 
				    			){
				    		
				    		flag=1;
				    		break;
				    	}
				    	
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Move is working fine....."
									 + " .. ", 1, "EQ", flag, 1);


//	Browser.getBrowserInstance().delay(25);
	
	
	
	
	
    data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
   
    try{
   
    if(data.get("Subject").trim().equals("fileEndsCopyingOrMoving"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
    }
    catch(Exception e){
    	TLM.accessTLM().addReport("[REPORT | Testcase] : Excpetion occurred while reading Mail",1,"EQ",0, 1);
    }
    
    String htmlBody = data.get("Message");
	String plainText = Jsoup.parse(htmlBody).text();
	
	TLM.accessTLM().addReport("[REPORT | Testcase] : The Destination File Path Parameter is available in the Email Body.",1,"EQ",plainText.contains(moveLocation)?1:0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0678 ..... ",
						1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			/** Delete Email Alert Template. */
			ArrayList<String> array = new ArrayList<String>();
			array.add("POS_GUI_S0678");
			RestApiCaller.accessRestApiCaller().deleteListOfEmailTemplate(array, null);
		}
		catch(Exception e){
			
		}
		
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_S0678"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_S0678_moveLocation"));
		
	}
}
