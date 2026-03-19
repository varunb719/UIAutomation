package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_596 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that Related Wav Files are getting scheduled  properly from smart  folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_596");
		attributeMap
				.put("SVN_REVISION",
						"72929");
	}

	public SF_A_596(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_596 ..... ",
		
						1);
//		 Testplan.accessTestplan().copyTestplan("QuickTime MP4 Test Plan","SF_A_596","OK");
		 
		 Testplan.accessTestplan().copyTestPlanUsingAPI("QuickTime MP4 Test Plan", "SF_A_596");
		/**6
		 * LPCM Audio Checked Button is already enabled so no need to go and again do that
		 */
		
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().testplanSettingsSection("SF_A_596","Test Plan Settings",1);
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement	wb= elementparser1.getElementObj();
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
		int flag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("table",Tableregion)){
				try{			
						objTable = new Table(elem);
						break;
					}
				catch(Exception e){
						e.printStackTrace();
						}
					}		
		int Row =objTable.getRowCount();
		int Col =objTable.getColCountOfRow(Row-1);		
		for(int row=0;row<Row;row++){
					    if(flag==1){break;}			    
					    else if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().equals("Related Audio/Video Files")){
							flag=1;
							List<WebElement> list_1 = new ArrayList<WebElement>();	
							List<WebElement> list2 = new ArrayList<WebElement>();
							list2 = ElementParser.accessParser().getListOfElements("input", objTable.getCellInstance(row,2));			
							if(!list2.get(0).isSelected()){
								list2.get(0).click();
								break;
							}
					    }
		}
	ElementParser	sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		 WebElement sec = sectionparser.getElementObj();
		 List<WebElement> list_2 = new ArrayList<WebElement>();
		 list_2 = ElementParser.accessParser().getListOfElements("input", sec);
		for(WebElement elem : list_2){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();				 
					break;
					}
				}catch(Exception e){}
			}
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String CopyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath();
	    SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton/Baton Customer/JIRA/Turner Atlanta/BTN-11211/5-1_files", path);
	    
	    List<String> newlist= new ArrayList<String>();
	    newlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
	    System.out.println("The list size of new list is   "+newlist.size());
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"SF_A_596"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		 
		  
		  
		 
		  /**
		   * Now Add the Post QC filter
		   */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innemap= new TreeMap<String, String[]>();
		  inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Post"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Move", new String[]{CopyLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1  && list.contains("mrpickles_102_C.wav") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :file has been scheduled...", 1,"EQ",0,1);
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       
	       
	       int count = 0;
			while(count<30){
				
				List<String> originlist= new ArrayList<String>();
				List<String> defaultlist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				defaultlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(CopyLocation),"(.*)", "pattern");
				System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
				System.out.println("The value of the defaultlist list is   "+defaultlist  + "The size of the defaultlist list is   "+defaultlist.size());
				
				if(defaultlist.size()==newlist.size()  && defaultlist.contains("mrpickles_102_C.wav")){
			    	if(originlist.size()==0   ){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same................."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}
			    	else{
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same..............."
			      						 + " .. ", 1, "EQ", 0, 1);
			    		return;
			    	}
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same......................"
	  						 + " .. ", 1, "EQ", 0, 1);
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_596 ..... ",
						1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}catch(Exception e){
				
			}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("SF_A_596");
	
	}

}
