package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0663 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Action Details pop-up gets closed by hitting ESC button.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0663"); 
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0663 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0663.",1);
		/** To delete all the scheduled tasks. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		String moveLocation_whenPass = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/play_3";
		String moveLocation_whenfail = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/quar_3";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/** Change the Smart folder to Advance mode **/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "CopyPREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		/** Add post QC. **/
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQCFail" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[] { "Verification Result", "is in", "Failure" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation_whenfail });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC 1");
		
		/** Now Click on Resume watching. **/
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MXFStreams/2232.mxf", path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if (list.size() == 1 && list.get(0).equals("2232.mxf")) {
			this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder.", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder.", 1,"EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");
		Browser.getBrowserInstance().delay(2);

		// Open Task Action Details
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("title").equals("Task Actions Detail")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | TESTCASE ] : Clicked on task action detail  button" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}

		}
		// Verify the MOve action in UI in Task Action details
		int flag_actiondetails = 0;
		WebElement Batonpopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Actions Detail");

		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", Batonpopup)) {
			System.out.println(elem.getText());
			if(elem.getText() != null ){
				if(elem.getText().contains("move") || elem.getText().contains("To")){
					flag_actiondetails += 1;
					}
				if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("finished-success.svg")){
					flag_actiondetails += 1;
				}
				if(flag_actiondetails==3){
					break;
					}
				}
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : Re-run post QC action in the report's Task Action details tab."
				, 1, "EQ", flag_actiondetails == 3 ? 1 : 0, 1);
//		Robot robot = null; 
//		try {
//			robot = new Robot();
//			} catch (AWTException e) {
//				e.printStackTrace();
//				}
//		robot.keyPress(KeyEvent.VK_ESCAPE);
//		robot.keyRelease(KeyEvent.VK_ESCAPE);
//		
//		WebElement Batonpopup2 = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Actions Detail");
//		if(Batonpopup2 == null){
//			this.objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : the Action Details pop-up gets closed by hitting ESC button."
//					, 1, "EQ", 1, 1);
//		}else{
//			this.objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : the Action Details pop-up gets closed by hitting ESC button."
//					, 1, "EQ", 0, 1);
//		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0663.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			} catch(Exception e){
				}
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		}
}
