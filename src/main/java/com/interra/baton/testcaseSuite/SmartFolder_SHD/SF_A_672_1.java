package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_672_1 {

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
						"<Verify that info icon is displayed for PAR, DAR, frame rate both in Post QC filter..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_672_1");
		attributeMap
				.put("SVN_REVISION",
						"67575");
	}

	public SF_A_672_1(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_672_1 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
	    
	    SmartFolder.accessSmartFolder().clickonAddFilter(path);
	    Browser.getBrowserInstance().delay(10);
	    WebElement SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		
	    SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Post QC");
	    SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERCRITERIA").getElementObj())){
	    	if(element.getText().equals("Video")){
              element.click();
              break;
	    	}
	    }
	    
	    int flag=0;
	    SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERSUBCRITERIA").getElementObj())){
	    
	    	System.out.println("The element text is      "+element.getText());
	    	if(element.getText().equals("Pixel Aspect Ratio")||element.getText().equals("Display Aspect Ratio")){
             flag+=1;
            
	    	}
	    }
	    
	    
	    if(flag==2){
	    this.objBrowser.objTLM
		.addReport(" [Report::SmartFolder] :MESS:  icon is displayed for PAR, DAR, frame rate both in POST-QC  filter...............", 1,"EQ",1,1);
	    return;
	    }
	    this.objBrowser.objTLM
		.addReport(" [Report::SmartFolder] :MESS:  icon is displayed for PAR, DAR, frame rate both in POST-QC filter..............", 1,"EQ",0,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_672_1 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
	}
}
