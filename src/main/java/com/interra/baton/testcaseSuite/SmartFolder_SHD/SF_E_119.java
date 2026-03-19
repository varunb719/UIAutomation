package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_119 {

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
		attributeMap.put("SCENARIO","Verify that All MOV Files Main and Mentioned in Auxillary files section in smart folder settings are getting verified Properly as a single fileCheck for MOV with MOV");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_119");
		attributeMap.put("SVN_REVISION","94856");
	}

	public SF_E_119(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_119 ..... ",
		
						1);
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_119";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_119_move";
		
		
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
//		String filePath = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
		
		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/JiraStreamArchive/BTN/2018/Interra-DMG/BTN-31533",path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 /**
		  * Now Add Post QC
		  */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  /**
		   * After   adDding Post QC Edit The Filter
		   */
		   
			
			Navigator.navigateTo("Smart Folders");
			SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
			Browser.getBrowserInstance().delay(1);
			SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
			
			
			
			for(int i = 1 ; i<=2;i++){
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Clicked on plus Icon of Related Setting ", 1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("PlusIconRelatedSetting")),1);
			}
			
			
			
			
			/*Enabling Media COntent CheckBox watching*/
			
			for(int i = 1 ; i<=2;i++){
				
				String xpathMediaContentCheckBox = "//div[@class = 'auxFileSF']//tr["+i+"]//label[contains(text(), 'Media content')]";
				
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Enabling Media Content CheckBox ", 1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpathMediaContentCheckBox))), 1);
			}
			
			
			
			/*Setting Text in Related File text field*/
			String[] relatedFiles = {"ez0027_600k.mp4","ez0027_800k.mp4"};
			
			for(int i = 1 ; i<=2;i++){
				String xpathRelatedFiles = "//div[@class = 'auxFileSF']//tr["+i+"]//input[@name = 'auxfiles']";
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Setting Text in Related File text field", 1,"EQ",WebUtilityNew.accessWebUtilityNew().setElementText(objBrowser.getDriverInstance().findElement(By.xpath(xpathRelatedFiles)), relatedFiles[i-1]),1);
			}
			
			
			
			/*Setting Text in For File text field*/
			String[] ForFiles = {"ez0027_400k.mp4","ez0027_400k.mp4"};
			
			for(int i = 1 ; i<=2;i++){
				String xpathForFiles = "//div[@class = 'auxFileSF']//tr["+i+"]//input[@name = 'file']";
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Setting Text in For File text field", 1,"EQ",WebUtilityNew.accessWebUtilityNew().setElementText(objBrowser.getDriverInstance().findElement(By.xpath(xpathForFiles)), ForFiles[i-1]),1);
			}
			
			
			int report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
			TLM.accessTLM().addReport(
					" [ REPORT | editSetting ] : Clicking on the Save button for the edit setting page in the Smart Folder.........",
					1, "EQ", report, 1);
			
			/*Now Click on Resume watching*/
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.contains("ez0027_400k.mp4")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The Files has been Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File has been Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        	 
	        }
	        
	        
	        MonitorTask.accessMonitorTask().waitForTaskFinished();
		     int count = 0;
		     int flag=0;
				while(count<60){

					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					
					List<String> moveList= new ArrayList<String>();
					moveList=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");					
					
					if(originlist.size()==0 && moveList.size()==3){
				    		flag=1;
				    		break;
				    	}
				    	
				  
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : All files have been moved"
		  						 + " .. ", 1, "EQ", flag, 1);
				
				String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
				/**Now Open the VR.**/
				Map<String, ArrayList<String>> windowData = new HashMap<String, ArrayList<String>>();
				windowData = VerificationReport.accessVerificationReport().openVRInNewWindow("ez0027_400k.mp4");
				for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
					if(parent!= str) {
						Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
					}
				}
				/**Navigate to Info Section.***/
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
				Browser.getBrowserInstance().delay(5);
				VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
				Browser.getBrowserInstance().delay(2);
				
				String xpathAAC1 = "//span[text()='AAC Audio (ID=2) ez0027_400k.mp4']";
				String xpathAAC2 = "//span[text()='AAC Audio (ID=2) ez0027_600k.mp4']";
				String xpathAAC3 = "//span[text()='AAC Audio (ID=2) ez0027_800k.mp4']";
				
				
				
				Boolean check =  objBrowser.getDriverInstance().findElement(By.xpath(xpathAAC1)).isDisplayed();
				Boolean check1 =  objBrowser.getDriverInstance().findElement(By.xpath(xpathAAC2)).isDisplayed();
				Boolean check2 =  objBrowser.getDriverInstance().findElement(By.xpath(xpathAAC3)).isDisplayed();
				
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All 3 AAC tracks are available in content hierarchy",1,"EQ",(check==true && check1==true&& check2==true)?1:0 , 1);
				VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);				
				
		}
		
	
	
	
	

	/*******************
	 * Clean the State 
	 * *
	 *******************/
	public final void cleanState()  {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_119 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		try{
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
			}
			catch(Exception e){
				
			}
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_119";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_119_move";
		
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation);
		
		
		
	}

}
