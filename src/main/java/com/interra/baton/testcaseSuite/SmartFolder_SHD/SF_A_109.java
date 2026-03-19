package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class SF_A_109 {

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
						"<Verify that user can edit the priority of any filter..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_109");
		attributeMap
				.put("SVN_REVISION",
						"73889");
	}

	public SF_A_109(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_109 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/13033b03.mp3",path);
	    
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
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
		  inneMap2.put("QC", new String[]{"Audio Test Plan","Normal"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				path=path.replaceAll("/", "\\\\");
			System.out.println("The smart Folder Path is    "+path);
			}
			else{
				System.out.println("Code is running in Mac");
			}
		  
		  SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown(
					"Folders/SmartFolders/List");
			Browser.getBrowserInstance().delay(5);
			SmartFolder.accessSmartFolder().openSmartFolder(path);
			for (WebElement element : ElementParser.accessParser()
					.getListOfElements(
							"span",
							ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM")
									.getElementObj())) {
				if (element.getText().equals(
						"Post QC Filters (Applied in the order shown)")) {
					element.click();
					break;
				}
			}
			Browser.getBrowserInstance().delay(5);
			for (WebElement elemenet : ElementParser.accessParser()
					.getListOfElements(
							"a",
							ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM")
									.getElementObj())) {
				if (elemenet.getText().equals("Test")) {
					TLM.accessTLM()
							.addReport(
									" [ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter which has to be Editted  "
											+ elemenet.getText().trim() + "   .. ",
									1,
									"EQ",
									WebUtility.accessWebUtility().clickElement(
											elemenet) == 1 ? 1 : 0, 1);
					break;
				}
			}

			Browser.getBrowserInstance().delay(7);
			/**
			 * This code is used to edit the button
			 */
			for (WebElement element : ElementParser.accessParser()
					.getListOfElements(
							"button",
							ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM")
									.getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals(
								"editFilterButton")) {
					TLM.accessTLM()
							.addReport(
									" [ REPORT | Testcase ] : Clicking done on the "
											+ " Edit button Before Adding all the condition by the User"
											+ " .. ",
									1,
									"EQ",
									WebUtility.accessWebUtility().clickElement(
											element) == 1 ? 1 : 0, 1);
					break;
				}

			}
		  for(WebElement e: ElementParser.accessParser().getListOfElements("select",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			System.out.println("The Data do jo object of the element is   "+e.getAttribute("data-dojo-attach-point"));
			if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("preqcpriority")){
               Select s= new Select(e);
               s.selectByVisibleText("Immediate");
               
               break;
			}
		  }
		  
		  for (WebElement element : ElementParser.accessParser()
					.getListOfElements(
							"button",
							ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM")
									.getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals(
								"updateFilterButton")) {
					TLM.accessTLM()
							.addReport(
									" [ REPORT | Testcase ] : Clicking done on the "
											+ " Save button After Adding all the condition by the User"
											+ " .. ",
									1,
									"EQ",
									WebUtility.accessWebUtility().clickElement(
											element) == 1 ? 1 : 0, 1);
					break;
				}

			}
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1 && list.contains("13033b03.mp3") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Correct file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :Correct file has been scheduled...", 1,"EQ",0,1);
	        return;
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
		  
		  
		  
		  
		  
		 
		
	      
	       int flag=0;
	       int priority = -1;
	       int filename=-1;
	       for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
			  priority = objTable.getColIdxOfHeader("Priority");
			  filename=objTable.getColIdxOfHeader("File");
				if (priority > 0 && filename>0 )
					break;
		  }
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
	      	  outerloop:
		  for (WebElement elem : l){
     Table objTable = new Table(elem);
     for(WebElement ele : ElementParser.accessParser().getListOfElements("a",objTable.getCellInstance(0, filename))){
          if(ele.getText().equals("13033b03.mp3")){
        	  for(WebElement element : ElementParser.accessParser().getListOfElements("img",objTable.getCellInstance(0, priority))){
        		  System.out.println("The value of the priority is   "+element.getAttribute("src"));
        		  if(null!=element.getAttribute("src") && element.getAttribute("src").contains("priority_immediate")){
        			  
	                	flag=1;
        		  break outerloop;
        		  }
        	  }
          }
     }
		  
		  }
	      	  
	      	
	      	  
	      	  
	      	  
	      	  
	      	  
		  this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : user can set the priority of tasks scheduled from any filter......"
	  						 + " .. ", 1, "EQ", flag, 1);
      	return;   
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_109 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
