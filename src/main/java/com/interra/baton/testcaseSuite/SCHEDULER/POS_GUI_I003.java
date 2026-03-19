package com.interra.baton.testcaseSuite.SCHEDULER;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<'Verify that Baton application schedules the files folder according to their assigned priority.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I003");
		attributeMap.put("SVN_REVISION","70947");
		attributeMap.put("Edition", "NotStandard,NotSL8");
	}

	public POS_GUI_I003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I003.",1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Edit Checker core per task.*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Make checker secondary. **/
		Checkers.accessCheckers().makecheckerSecondary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		Browser.getBrowserInstance().delay(10);
		/** Make checker secondary. **/
//		HashMap<String, String> variable = new HashMap<String,String>(); 
//		variable.put(Localchecker, "Secondary");
//		Checkers.accessCheckers().changesCheckerPriority(variable);
		
		/** Schedule files with different priority. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf","Material eXchange Format (MXF) Test Plan" ,"Normal");
		
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP3/Main Hoon Don.mp3","Audio Test Plan" ,"Immediate");
		
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/dv.gxf","General eXchange Format (GXF) Test Plan" ,"Low");
		
		/** Make Checker Primary. **/
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		Browser.getBrowserInstance().delay(10);
//		HashMap<String, String> variable2 = new HashMap<String,String>(); 
//		variable2.put(Localchecker, "Primary");
//		Checkers.accessCheckers().changesCheckerPriority(variable2);
		/** Wait for tasks Finished. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Get starting time for all tasks. **/
		TreeMap<String, TreeMap<String,String>> minutes = new TreeMap<String, TreeMap<String,String>>();
		minutes = MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "Task Information");
		System.out.println(minutes);
		TreeMap<String, TreeMap<String,String>> Don = new TreeMap<String, TreeMap<String,String>>();
		Don= MonitorTask.accessMonitorTask().getReportPreviewInfo("Main Hoon Don.mp3", "Task Information");
		System.out.println(Don);
		TreeMap<String, TreeMap<String,String>> dv = new TreeMap<String, TreeMap<String,String>>();
    	dv = MonitorTask.accessMonitorTask().getReportPreviewInfo("dv.gxf", "Task Information");
		System.out.println(dv);
		/** Validate them. **/
		Date minutesdate = null ;
		Date Dondate = null ;
		Date dvdate = null ;
		minutesdate = ConvertIntoDate(minutes.get("Task Information").get("Started At"));
		Dondate = ConvertIntoDate(Don.get("Task Information").get("Started At"));
		dvdate = ConvertIntoDate(dv.get("Task Information").get("Started At"));
		
		TLM.accessTLM().addReport(""+minutesdate,1);
		TLM.accessTLM().addReport(""+Dondate,1);
		TLM.accessTLM().addReport(""+dvdate,1);
		
		/** **/
		int count = 0;
		if(Dondate.before(minutesdate) && Dondate.before(dvdate)){
			count += 1;
		}
		if(minutesdate.after(Dondate) && minutesdate.before(dvdate)){
			count += 1;
		}
		if(dvdate.after(minutesdate) && dvdate.after(Dondate)){
			count += 1;
		}
		/** Result. **/
		this.objBrowser.objTLM.addReport(" [ REPORT | Scheduler ] : Schedules the files folder according "
				+ "to their assigned priority" + count, 1, "EQ", count, 3);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I003.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Make Checker Primary. **/
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		Browser.getBrowserInstance().delay(10);
	}
	
	public Date ConvertIntoDate(String time) {
		Date Datevalue = null ;
		DateFormat formatter1;
		try{
			time = time.replace(" PM", "");
			}catch(Exception e){}
		try{
			time = time.replace(" AM", "");
			}catch(Exception e){}
		
		time = time.replace(", ", "*");
		time = time.replace(" ", "-");
		time = time.replace("*", " ");
		
		formatter1 = new SimpleDateFormat("dd-MMM-yy HH:mm:ss");
		try {
			Datevalue = (Date)formatter1.parse(time);   // 13 Jan 17, 3:34:54 PM  "13-jan-17 3:34:54"
			return Datevalue;
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		return Datevalue;

	}

}
