package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F356 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<If Do not send alerts for manually aborted/cancelled tasks check is enable and "
				+ "we manually abort/cancell the task then Aborted/Cancelled alert should not be displayed>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F356");
		attributeMap.put("SVN_REVISION", "64587");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F356 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F356.",1);
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
	
		List<HashMap<String, Object>> settingsList = new ArrayList<>();
	        // Example: task_manager setting
        HashMap<String, Object> taskManagerSettings = new HashMap<>();
        HashMap<String, Object> taskManagerValue = new HashMap<>();
        
        // Correct way to add the key-value pair (no need for escape characters)
        taskManagerValue.put("alert_for_manual_action", true);
        
        taskManagerSettings.put("name", "task_manager");
        taskManagerSettings.put("value", taskManagerValue);

        // Add task_manager setting to the list
        settingsList.add(taskManagerSettings);

        for (HashMap<String, Object> setting : settingsList) {
            JSONObject settingsMap = new JSONObject(setting);
            System.out.println("Formatted JSON: ");
            System.out.println(settingsMap.toString(2));  // Pretty print with indent of 2
        }
	        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
		Browser.getBrowserInstance().delay(10);
		/** Get mail details. */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alerts050");
		alertInfo.put("When","Task is Cancelled");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get count of mail. **/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().adminAction("Cancel All Tasks In Queue");
		/**  Get data from Mail.  */
		Browser.getBrowserInstance().delay(5);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data == null){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Mail alert not get displayed.",1,"EQ",1, 1);
			} else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Mail alert not get displayed.",1,"EQ",0, 1);
			}
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http.isEmpty() || http == null ){
				TLM.accessTLM().addReport("[REPORT | Testcase] : http alert not get displayed.",1,"EQ",1, 1);
				} else {
					TLM.accessTLM().addReport("[REPORT | Testcase] : http alert not get displayed.",1,"EQ",0, 1);
				}
			} catch (Exception e) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
				}
		/**  Get data from TCP.  */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if(tcp.isEmpty() || tcp == null ){
				TLM.accessTLM().addReport("[REPORT | Testcase] : tcp alert not get displayed.",1,"EQ",1, 1);
				} else {
					TLM.accessTLM().addReport("[REPORT | Testcase] : tcp alert not get displayed.",1,"EQ",0, 1);
					}
			} catch (Exception e) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
				}
		
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.isEmpty() || udp == null ){
				TLM.accessTLM().addReport("[REPORT | Testcase] : udp alert not get displayed.",1,"EQ",1, 1);
				} else {
					TLM.accessTLM().addReport("[REPORT | Testcase] : udp alert not get displayed.",1,"EQ",0, 1);
					}
				} catch (Exception e) {
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
					}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F356.", 1);
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		/** Make Local checker Server Primary. **/
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		
		List<HashMap<String, Object>> settingsList = new ArrayList<>();
        // Example: task_manager setting
	    HashMap<String, Object> taskManagerSettings = new HashMap<>();
	    HashMap<String, Object> taskManagerValue = new HashMap<>();
	    
	    // Correct way to add the key-value pair (no need for escape characters)
	    taskManagerValue.put("alert_for_manual_action", false);
	    
	    taskManagerSettings.put("name", "task_manager");
	    taskManagerSettings.put("value", taskManagerValue);
	
	    // Add task_manager setting to the list
	    settingsList.add(taskManagerSettings);
	
	    for (HashMap<String, Object> setting : settingsList) {
	        JSONObject settingsMap = new JSONObject(setting);
	        System.out.println("Formatted JSON: ");
	        System.out.println(settingsMap.toString(2));  // Pretty print with indent of 2
	    }
	        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
		
		
	}

}
