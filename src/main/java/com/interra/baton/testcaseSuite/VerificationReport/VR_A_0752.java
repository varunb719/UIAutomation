package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0752 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_A_752 : Verify that user can download JSON report of a task from tasks page.>" +
									"<VR_A_753 : Verify that user can download JSON report of a task from task search page.>");
		attributeMap.put("JIRA_ID", "BTN-32834");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_752, VR_A_753");
		attributeMap.put("SVN_REVISION","95539");	
	}
	public VR_A_0752 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0752", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
	//	String dlocation = "C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+ File.separator +"Downloads"+File.separator+"TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator + "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		}
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		Browser.getBrowserInstance().delay(4);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/***Click on option to download Json Report**/
		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("task_three_vertical_dots")){
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on the dots", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
//		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", 
//				 ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
//			if(elm.getAttribute("src").contains("json.png")){
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Json Report option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("JSON Report");
		/**Check for the downloaded report in TP_Exports Folder in Downloads.**/
		Browser.getBrowserInstance().delay(10);
		String downloadname = null;
		File dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getName();
			TLM.accessTLM().addReport("Name of file obtained is : "+downloadname.toString(), 1);
		}
		if(downloadname != null && downloadname.contains("10 minutes_mxf.json")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF Report contains Stream name and Stream extension. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF Report contains Stream name and Stream extension. ", 1, "EQ", 0, 1);
		}
		/**Delete the file created above in TP_Exports.**/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		/**Navigate to TASK Search**/
		Navigator.navigateTo("Search");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/**Click on Search Button.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("searchbutton") && elem.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/***Click on option to download Json Report**/
		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
//			if(null != elm.getAttribute("src") && elm.getAttribute("src").contains("dots-three-vertical.png")){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("task_three_vertical_dots")){
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on the dots", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
//		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", 
//				 ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
//			if(elm.getAttribute("src").contains("json.png")){
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Json Report option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("JSON Report");
		/**Check for the downloaded report in TP_Exports Folder in Downloads.**/
		Browser.getBrowserInstance().delay(10);
		downloadname = null;
		dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getName();
			TLM.accessTLM().addReport("Name of file obtained is : "+downloadname.toString(), 1);
		}
		if(downloadname != null && downloadname.contains("10 minutes_mxf.json")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF Report downloaded from Search Page contains Stream name and Stream extension. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF Report downloaded from Search Page contains Stream name and Stream extension. ", 1, "EQ", 0, 1);
		}
		/**Delete the file created above in TP_Exports.**/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0752.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	}
}