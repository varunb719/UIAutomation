package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_096 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that Setting to ignore folder is also present at smart folder level.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_096");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_096(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_096", 1);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_096");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		/** Register Smart Folder **/
		TreeMap<String, String[]> map1= new TreeMap<String, String[]>();
		map1.put("Path",new String[]{ path });
		map1.put("Name:",new String[]{ "SF_C_096"});
	
	    SmartFolder.accessSmartFolder().registerSmartFolder(map1);
	    /** open settings in SmartFolder **/
		Navigator.navigateTo("Smart Folders");

	    SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
	    /** Click on edit button **/
	    SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
	    int flag = 0;
	    List<WebElement> elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table[@data-dojo-attach-point='advancedSettingsTable']//th"));
	    for(WebElement elm : elem){
	    	if(elm.getText().trim().equals("Exclude folder from scanning")){
	    		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Exclude folder from scanning"), "[a-p]{4}[7-9]{3}");
	    		flag++;
	    	}
	    }
	    /** validate Exclude folder from scanning is present in settings of SmartFolder */
	    TLM.accessTLM().addReport("[Report : SF_C_096] : 'Exclude folder from scanning' is present in smartFolder Settings",1, "EQ",flag==1? 1:0 ,1);
		/** Pass Regular expression and save it */
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
		/** Validate Regular expression saved successfully **/
		WebElement text = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Exclude folder from scanning");
		TLM.accessTLM().addReport("[Report : SF_C_096] : [a-p]{4}[7-9]{3} regex is saved in Settings of SmartFolder",1, "EQ",text.getAttribute("value").equals("[a-p]{4}[7-9]{3}")? 1:0 ,1);
	  
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_096 ..... ",1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	    String path1 = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_094");
		 System.out.println(path1);
		 File file = new File(path1);
			file.delete();		
			
}
}
