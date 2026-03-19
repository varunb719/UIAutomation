package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_679 {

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
						"<Verify that any action added in post QC actions should be added at the end......>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_679");
		attributeMap
				.put("SVN_REVISION",
						"72671");
	}

	public SF_A_679(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_679 ..... ",
		
						1);
	
		
		/**
		 * Register Smart Folder
		 *
		 */
		
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
	    String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
	    String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_3";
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
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  //Adding POst QC
		  
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"MOVEPOSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  /**
		   * After   adDding Post QC Edit The Filter
		   */
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
		   inneMap5.put("Copy", new String[]{copyLocation});	
			outermap.put("Perform these actions", inneMap5);
			TreeMap<String, String[]> inneMap6= new TreeMap<String, String[]>();
			inneMap6.put("PDF", new String[]{"With File","Detailed Report"});
			outermap.put("Copy Report", inneMap6);
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"MOVEPOSTQC");
		  /**
		   * Now Again open the UI to check the output format is proper
		   */
			
			
			SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown(
					"Folders/SmartFolders/List");
			Browser.getBrowserInstance().delay(5);
			SmartFolder.accessSmartFolder().openSmartFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_3");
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
				if (elemenet.getText().equals("MOVEPOSTQC")) {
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

			Browser.getBrowserInstance().delay(5);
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
			int flag=0;
			for(WebElement elem:ElementParser.accessParser().getListOfElements("select",ElementParser.accessParser().processElementAsForm("SMARTFOLDEREDITPERFORMTHESEACTION").getElementObj())){
				System.out.println("The value of the Apis is to handled is   "+elem.getAttribute("data-dojo-attach-point"));
				if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("actiontypeselect")){
					System.out.println("The value of the first Data Do jo Object is    "+elem.getAttribute("value"));
					if(elem.getAttribute("value").equalsIgnoreCase("Move")){
						flag=1;
						continue;
					}
				}
				if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("actiontypeselect") && flag==1){
					System.out.println("The value of the first Data Do jo Object is for second row    "+elem.getAttribute("value"));
					if(elem.getAttribute("value").equalsIgnoreCase("Copy")){
						flag=2;
					}
				}if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("actiontypeselect") && flag==2){
					System.out.println("The value of the first Data Do jo Object is  for third row is   "+elem.getAttribute("value"));
					if(elem.getAttribute("value").equalsIgnoreCase("copy report")){
						flag=3;
						break;
					}
				}
			}
			
		if(flag==3){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : The order is coming in the sequence as it was added   ...."
							 + " .. ", 1, "EQ", 1, 1);
			return;
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : The order is coming in the sequence as it was added   ...."
							 + " .. ", 1, "EQ", 0, 1);
		}
			  
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_679 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
