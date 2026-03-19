package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_992 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify red color tick mark is shown in 'Action Details' if some action gets failed.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_992");
		attributeMap.put("SVN_REVISION","94959");
	}

	public SF_A_992 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_992 ..... ",1);
		/***   Add Review Status in the current column from the configure columns.   ***/
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("Actions Details");
		AddRemove.put("ADD", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("Pending Tasks for Review");
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_992");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3", path);
		String Copy_SF_A_992 = SmartFolder.accessSmartFolder().getSmartFolderPath("Copy_SF_A_992");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(Copy_SF_A_992);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/*** Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Audio Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		String executablePath = null;
		String scriptPath = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			executablePath = SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe";
			scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"\\Script\\ABCD.py";
		}
		else{
			executablePath="/Applications/Baton/python/Python"; 
			scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/Script/ABCD.py";
		}

		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innemap= new TreeMap<String, String[]>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PostName"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{Copy_SF_A_992});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		/***   After   adDding Post QC Edit The Filter  ***/
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap6= new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[]{Copy_SF_A_992,"Detailed Report"});
		inneMap5.put("XML", new String[]{Copy_SF_A_992});
		inneMap5.put("XLS", new String[]{Copy_SF_A_992,"Detailed Report"});
		inneMap5.put("BVR", new String[]{Copy_SF_A_992});
		outermap.put("Copy Report", inneMap5);
		inneMap6.put("Execute Script", new String[]{"Asynchronous",executablePath,scriptPath});
		outermap.put("Perform these actions", inneMap6);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PostName");

		/***  Now Click on Resume watching  ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		Browser.getBrowserInstance().delay(30);
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("Main Hoon Don.mp3")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		String res = "";
//		String expected = "Script Failed.";
		String expected = executablePath = SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe"+": can't open file "
				+ "'"+SuiteUtility.accessSuiteUtility().getLocalDumpPath() +"Script"+File.separator+"ABCD.py'"
				+ ": [Errno 2] No such file or directory\n";
		res = this.getActionDetailData("Main Hoon Don.mp3");
		TLM.accessTLM().addReport("Validation : Fail operation are verified",1, "EQ", res.replace("\\", "/").replace("/", "/").replace("//", "/").equals(expected.replace("\\", "/").replace("/", "//").replace("//", "/")) ?1:0 , 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_992 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/***    Delete Task.    ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_992");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		/**Restore Defaults for the Configure Column.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
	}

	public String  getActionDetailData(String FileName) {
		Browser.getBrowserInstance().delay(90);
		WebUtility.accessWebUtility().refreshBrowser();
//		String Xpath = "//a[text()='"+FileName+"']//following::img[contains(@src,'actionsDetails.png')][1]";
		//String Xpath = "//a[text()='"+FileName+"']//following::span[@class='actiondetails']";
		String Xpath = "//div[@class='actiondetailsfailed']";
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath)));
		HashMap<Integer, ArrayList<String>> map = new HashMap<Integer, ArrayList<String>>();
		int i = 1;
		String title = "";
		WebElement tab = CommonUtility.getDisplayedElement("ACTION_DETAILS");
		List<WebElement> List = ElementParser.accessParser().getListOfElements("tr", tab);
		for (WebElement elem : List) {
			ArrayList<String> Al =  new ArrayList<String>();
			List<WebElement> List1 = ElementParser.accessParser().getListOfDescendantElements(elem);
			for (WebElement elem1 : List1) {
				if(elem1!=null && elem1.getTagName().equals("img") && elem1.getAttribute("src").contains("failed.svg")) {
					title = elem1.getAttribute("title");
					Al.add(elem1.getText());
					break;
				}
			}
			if(!Al.isEmpty()) {
				map.put(i, Al);
				i++;
			}
		}
		return title;
	}
}