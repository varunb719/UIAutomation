package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import com.interra.baton.library.sustainableLib.Table;

public class SF_C_040 {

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
				.put("SCENARIO",
						"<Verify that in Smart Folders, no other action can be combined with delete option in Pre QC Filter >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_040");
		attributeMap
				.put("SVN_REVISION",
						"74076");
	}

	public SF_C_040(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_040 ..... ",
		
						1);
		
		/**
		 * Register Smart Folder
		 *
		 */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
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
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Delete", new String[]{});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown(
					"Folders/SmartFolders/List");
			Browser.getBrowserInstance().delay(5);
			this.openSmartFolder(path);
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
				if (elemenet.getText().equals("PreQC")) {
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
			for (WebElement elem : ElementParser
					.accessParser()
					.getListOfElements(
							"div",
							ElementParser
									.accessParser()
									.processElementAsForm(
											"SMARTFOLDEREDITPERFORMTHESEACTION")
									.getElementObj())) {
				if (elem.getAttribute("class") != null
						&& elem.getAttribute("class").equals("wbPlusIcon") && elem.isDisplayed()) {
				flag=1;
				break;
				}
				}
	
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS :Plus bUtton is not shown when delete is already selected as in Perform these action......"
		  						 + " .. ", 1, "EQ", flag, 0);
	      
		  
		}
		
	public void openSmartFolder(String folderName) {

		if(folderName.startsWith("ftp://btngui@")){
			System.out.println("Running Smart Folder Test cases is of FTP location");
		}
		else{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				folderName=folderName.replaceAll("/", "\\\\");
			System.out.println("The smart Folder Path is    "+folderName);
			}
			else{
				System.out.println("Code is running in Mac");
			}
			
		}

		Browser.getBrowserInstance().delay(5);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("HEADER_SETTING")
								.getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals(
							"dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport(
								"MESS : Home | Click on Right Side Drop Down button in header Section",
								1);
			}
		}
		int fileName = -1;
		int pathName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"table",
				ElementParser.accessParser()
						.processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("Name");
			pathName = objTable.getColIdxOfHeader("Folder Path");
			if (fileName > 0 && pathName > 0)
				break;
		}
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements(
				"table",
				ElementParser.accessParser()
						.processElementAsForm("SEARCHTABLE").getElementObj());
		l.remove(0);
		for (WebElement elem : l) {
			Table objTable = new Table(elem);
			if (objTable.getTextOfCell(0, pathName).equals(folderName)) {
				for (WebElement ele : objTable.getElementObjListOfCell(0,
						fileName)) {
					if (ele.getTagName().equals("a")) {
						TLM.accessTLM()
								.addReport(
										" [ REPORT | Testcase ] : Clicking done on  Hyper link  of "
												+ ele.getText()
												+ " Smart folder  .. ",
										1,
										"EQ",
										WebUtility.accessWebUtility()
												.clickElement(ele) == 1 ? 1 : 0,
										1);
						return;
					}
				}

			}

		}
	}
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_040 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}

}
