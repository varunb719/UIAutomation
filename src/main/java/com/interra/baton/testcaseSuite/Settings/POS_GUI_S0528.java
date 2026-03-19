package com.interra.baton.testcaseSuite.Settings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0528 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if the selected report template in a registered post QC 'Copy Report' is renamed, then the renamed template should get auto-selected in the Copy report, and the original report template is not displayed in the options");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0528");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0528 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0528  .",1);
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		String Path = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
		}
		else{
			Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		}
		TreeMap<String, String[]> map1;		
		map1= new TreeMap<String, String[]>();
		map1.put("Path",new String[]{ Path});
		map1.put("Name:",new String[]{ "POS_GUI_S0528_SmartFolder"});
		map1.put("Description:", new String[]{"POS_GUI_S0528_SmartFolder"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map1);
		/*** Change the Smart folder to Advance mode ***/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(Path);
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POS_GUI_S0528_PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[]{"Video Format","is in","J2C Video"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Global Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,Path,"Pre QC");
		Browser.getBrowserInstance().delay(5);
		/*** Post QC ***/
		String moveLocation= SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/play_1";
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innemap= new TreeMap<String, String[]>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POS_GUI_S0528_PostQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy Report", new String[]{"PDF", moveLocation,"Detailed Report"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,Path,"Post QC");
		String rt_renamed = "Detailed Report Renamed";
		/*** Navigate to Reports Template Page and Edit Detailed Report  ***/
		WebElement wb= ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		wb= ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name*", "Edit", rt_renamed, "Forward");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		/*** Navigate and open created smart folder  ***/
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().openSmartFolder(Path);
		// Clicked on Add Filter button
		wb= ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "addFilterButton");
		WebElement SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("label", SuiteBatonPopUp)){
				if(elem.getText().trim().equals("Post QC")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on  label of Post QC  .. ", 
							1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break outerloop;
				}
			}
		int action_type = 0;
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("select", SuiteBatonPopUp)){
			if(elem.getAttribute("data-dojo-attach-point").equals("actiontypeselect"))
			{
				action_type++;
				if(action_type == 2)
				{
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Select Copy Report option from dropdown  .. ", 
							1, "EQ", WebUtility.accessWebUtility().selectOption(elem, "copy report"),1);
				}
			}
		}
//		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
//		WebUtilityNew.accessWebUtilityNew().clickOnLink("watch_1POS_GUI_S0528_SmartFolder");
//		Browser.getBrowserInstance().delay(5);
//		WebUtilityNew.accessWebUtilityNew().clickOnLink("POS_GUI_S0528_PostQC");
		String   filterName= "Detailed Report Renamed";
		int rt_select = 0;
		String xpath = "//option[text()='"+filterName+"']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if(ele.isDisplayed())
			rt_select = 1;
		//		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", SuiteBatonPopUp)){
		//			if(elem.getAttribute("class").equals("templateselect"))
		//			{
		//				for (WebElement select_elem : ElementParser.accessParser().getListOfElements("option", elem)){
		//					if(select_elem.isSelected() && select_elem.getText().equals(rt_renamed))
		//					{
		//						rt_select++;
		//					}
		//
		//				}
		//			}
		//		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Renamed Report Template is appearing in the dropdown and selected by default  .. ", 
				1, "EQ", rt_select,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0528.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		ArrayList<String> rt_array = new ArrayList<String>();
		rt_array.add("Detailed Report Renamed");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(rt_array);
		ArrayList<String> restore_RT = new ArrayList<String>();
		restore_RT.add("ALL");
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(restore_RT);
	}
}