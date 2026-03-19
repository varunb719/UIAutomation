package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0179 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that post QC action is executed on clicking Yes option on the pop-up.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_F_0179");
		attributeMap.put("SVN_REVISION", "73780");
	}

	public VR_F_0179 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0179.", 1);

		/** To delete all the tasks . **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch (Exception e) { e.printStackTrace();	}
		this.DeleteAllSmartFolder();
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Change the Smart folder to Advance mode
		 */
//		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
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

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		//
		/**
		 * Now Click on Resume watching
		 */
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MXFStreams/10 minutes.mxf", path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if (list.size() == 1 && list.get(0).equals("10 minutes.mxf")) {
			this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder..................", 1, "EQ", 1, 1);
		} 
		else {
			this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder......", 1, "EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(4);
		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopup("Confirm");
		this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Confirm Report Review Pop Up Is found", 1, "EQ",
				elem != null ? 1 : 0, 1);
		// click on yes button
		int flag = 0;
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", elem)) {
			if (e.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("OK"))) {
				flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : OK Button Is There On the Pop up", 1, "EQ", flag, 1);
		
		int count = 0;
		for (WebElement ele : ElementParser.accessParser().getListOfElements("input", elem)) {
		if (ele.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Cancel"))) {
			count =1;
			break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Cancel Button Is There On the Pop up", 1, "EQ", count, 1);
	
	
	VerificationReport.accessVerificationReport().ReRunPostQCActions("OK");

	String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
	if(s.equals(SuiteUtility.accessSuiteUtility().getValue("Re execution of post QC actions has been initiated.")))
	{
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Baton Application throws message when user re run the post qc actions ",1,"EQ",1,1);					
	}
	else{
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Baton Application throws message when user re run the post qc actions Reason " + s,1,"EQ",0,1);
	}
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0179 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}
	public void DeleteAllSmartFolder(){
		ArrayList<String> smartfolderids = new ArrayList<String>();
		try {
			String s = AdminBaton.execute("Planner.SmartFolders.getSmartFolders", new Vector()).toString();
			s = s.replace("[", ""); System.out.println(s);
			s = s.replace("]", "");
			s = s.replace("}, {", "}={");
			s = s.replace("\"", "");
			String[] splitarra = s.split("=");
			for (String e : splitarra) {
				Pattern pattern = Pattern.compile("(.*)id: (.*), watching(.*)");
				Matcher matcher = pattern.matcher(e);
				if (matcher.matches()) {
					smartfolderids.add(matcher.group(2));
				}
			}
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		
		if(!smartfolderids.isEmpty()){
			for(String ID : smartfolderids){
		
			try{
				Vector<String> vectorid= new Vector<String>();
				vectorid.add(ID);
				AdminBaton.execute("Planner.SmartFolders.delete",vectorid);
				}catch(Exception e){}
			}
		}
	}
}
