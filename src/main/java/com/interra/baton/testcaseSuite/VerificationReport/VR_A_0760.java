package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0760 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check JSON report of VAST formats>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0760");
		attributeMap.put("SVN_REVISION","");
	}
	public VR_A_0760 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws IOException 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException{
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0197.",	1);
		/**  Register HTTP location. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		JSONObject obj = new JSONObject();
		/**Register HTTP Content Location*/
	 	obj.clear();
		obj.put("locName", "HTTP_Test");
		obj.put("username", "");
		obj.put("password", "");
		obj.put("host", "192.168.4.98");
		obj.put("protocol", "Http");
		obj.put("port","7272");
		Vector SharedStream = new Vector();
		SharedStream.addElement("http");
		SharedStream.addElement(obj.toJSONString());
//		try{
//			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
//		}catch(Exception e){
//			e.printStackTrace();
//		}
		
		 Object result = AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);

         // Check if result is returned
         if (result != null) {
             System.out.println("Execution result: " + result.toString());
         } else {
             System.out.println("No output returned from execute method.");
         }
		/** Schedule a file. **/
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement("http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
				+ SuiteUtility.accessSuiteUtility().getHTTPPort()+ "/VAST_Wrapper/media/1_source_39307_84856.mp4");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		//String path = "C:" + File.separator + "Users" + File.separator	+ System.getProperty("user.name") + File.separator + "Downloads" + File.separator + "TP_Exports";
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "JSON Report");
		Browser.getBrowserInstance().delay(3);
		int flag =0;
		JSONParser parser = new JSONParser();
		try {
			Object obj1 = parser.parse(new FileReader(path+ File.separator + "1_source_39307_84856_mp4.json"));
			JSONObject jsonObject = (JSONObject)obj1;
			String str=  jsonObject.toJSONString(jsonObject);
			if(str!= null) {
				flag ++;
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[EXCEPTION | executeTestcase] : Exception in reading JSON File.", 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : JSON report Downloaded successfully. ", 1, "EQ", flag, 1);
			}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0197.",1); 
		/**  Delete content Location */
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		String path = "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":" + SuiteUtility.accessSuiteUtility().getHTTPPort();
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(path, token);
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
