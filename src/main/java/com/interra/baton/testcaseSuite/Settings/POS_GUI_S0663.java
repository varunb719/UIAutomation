package com.interra.baton.testcaseSuite.Settings;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0663 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Error message is logged in z3.log file when a task is rescheduled in Baton and not found at its content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S663");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public POS_GUI_S0663 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0663",1);
		
		/** Copy file in FTP location.*/
		String ip = SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress();
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String FTPpath = "\\\\"+ip+"\\BatonGuiAutomation_FTP\\BatonDump\\WatchDump\\watch_1";
		File file = new File(FTPpath);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FTPpath);
		
		if(file.exists()){
		file.delete();
		}
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SharedPath+"\\MXFStreams\\Animax", FTPpath);
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Address *", ip);
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
		
		/** Edit Checker Core to 1 and 1. **/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "1"); 
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().getSystemIP(),checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);

		/**  Schedule a Task. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("DV Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement("ftp://btngui@"+ip+"/BatonDump/WatchDump/watch_1");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		/**  Delete Content Location from where file was scheduled. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("ftp://btngui@"+ip+"");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Setup.ContentLocations.remove", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Content Location not deleted." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);		
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		String ttip = null;
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		outer:
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) 
		{
			if(elem.getAttribute("src") != null && (elem.getAttribute("src").contains("status_ready"))){
				Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
				action.moveToElement(elem).perform();
				
				ttip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				break outer;
			}
		}
		
		
		int cl_disable_flag = 0;
		if(ttip.contains("Task in queue"))
		{
			cl_disable_flag++;
		}
		System.out.println("cl disable flag");
		System.out.println(cl_disable_flag);
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_K149 ] : < Content Location is deleted/disabled > tooltip is appearing properly when Content Location been deleted after scheduling the file", 1, "EQ", cl_disable_flag, 1);
		
		String[] TaskName = {"TEST-Mystery.MXF"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  Reschedule Button....", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(wb,"reschedulebtn") == 1 ? 1 : 0, 1);
		
		int toaster_flag = 0;
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport(toaster,1);
		if(toaster.equals("Task(s) cannot be rescheduled."))
		{
			toaster_flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Error toaster message is appearing appropriately.....", 1, "EQ",
				toaster_flag, 1);
		
		int flag = 0;
		try
        {
            //String Data = "ERROR root Could not schedule ftp://btngui@"+ip+"/BatonDump/WatchDump/watch_1/TEST-Mystery.MXF, reason : content location could not be found";
			String Data = "as content location validation failed";
            File file1 = new File("C:\\Baton\\checker_server\\var\\logs\\cs.log");

            BufferedReader in = new BufferedReader(new FileReader(file1));
            String stt;
            List<String> str = new ArrayList<String>();
            while((stt = in.readLine()) != null)
            {
                if(stt != null)
                {
                    str.add(stt);
                }
            }
            for(int i = 0; i < str.size(); i++)
            {
                if(str.get(i).contains(Data))
                {
                    flag = 1;
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
		System.out.println("flag");
		System.out.println(flag);
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Error message for rescheduling from deleted Content location displayed in z3.log.....", 1, "EQ",
				flag, 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S663",1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		/** Edit Checker Core to 1 and 1. **/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "4"); 
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().getSystemIP(),checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
     }
}

