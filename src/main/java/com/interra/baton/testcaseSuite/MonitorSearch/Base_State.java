package com.interra.baton.testcaseSuite.MonitorSearch;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;

import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class Base_State {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Base State for Monitor Search Module..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "BaseState");
		attributeMap.put("SVN_REVISION", "64227");
	}

	public Base_State (Browser browser) {
		objBrowser = browser;
		
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException 
	 * @throws UnsupportedEncodingException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, UnsupportedEncodingException {
			try{
				Home.accessHome().batonLogin("admin","admin", 1);
				
			}
			catch(Exception e){}
			
		if(true)
			return;
			try{
				Home.accessHome().batonLogout(1);
				}
				catch(Exception e){
					System.out.println("Alreday baton is logout");
				}
				Browser.getBrowserInstance().delay(3);

			/**
			 * Now stopping the VM Checker and DB services
			 */
				if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server\"", "successfully"))
					objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",1,1);
				else {
					objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",0,1);
					return;
				}
		Browser.getBrowserInstance().delay(3);
            //Now stopping the Verification Manager
		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Verification Manager\"", "successfully"))
			objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",1,1);
		else {
			objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",0,1);
			return;
		}
		
		Browser.getBrowserInstance().delay(3);
		//Now stopping the Data Base
		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Zeo Server\"", "successfully"))
			objBrowser.objTLM.addReport("STEP: Baton DB Manager Stopped Successfully.", 0,"EQ",1,1);
		else {
			objBrowser.objTLM.addReport("STEP: Baton DB Stopped Successfully.", 0,"EQ",0,1);
			return;
		}
		Browser.getBrowserInstance().delay(3);
		//Now Deleted all Db Server files
		System.out.println("The BAton site is located in    "+this.getBatonSitePath());
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(this.getBatonSitePath()+"\\DBServer\\var");
		
		//Now copy the DB from \\192.168.4.91\Rakshit Shared\Upgrade_Issue\Final.0Data_22Dec2016\Data.fs
		//(\\192.168.4.91\Rakshit Shared\Upgrade_Issue\28Nov2016 Data Base 6.4_DBTHAtisplaced\var)
		//(\\192.168.4.133\Gaurav_Shared\Upgrade_Issue\28Nov2016 Data Base 6.4_DBTHAtisplaced\var\Data.fs)
		SuiteUtility.accessSuiteUtility().filecopy("\\\\192.168.4.52\\AKASH_Shared\\Upgrade_Issue\\28Nov2016 Data Base 6.4_DBTHAtisplaced\\var\\Data.fs", this.getBatonSitePath()+"\\DBServer\\var");
		
		
		Browser.getBrowserInstance().delay(5);
		/**Now Services UP
		
		*1.DB UP wait for 4 min
		*2.Checker UP wait for 4 min
		*3.Verification Manager UP for 4 min
		*/
		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Zeo Server\"", "successfully")){
			objBrowser.objTLM.addReport("STEP: DB Server Started Successfully.", 0,"EQ",1,1);
		}
		else {
			objBrowser.objTLM.addReport("STEP: DB Server Started Successfully.", 0,"EQ",0,1);
			return;
		}
		Browser.getBrowserInstance().delay(60);
		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server\"", "successfully")){
			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",1,1);
		}
		else {
			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",0,1);
			return;
		}
		Browser.getBrowserInstance().delay(60);
		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Verification Manager\"", "successfully")){
			objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",1,1);
		}
		else {
			objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",0,1);
			return;
		}
		//For UP services
		Browser.getBrowserInstance().delay(400);
		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		Home.accessHome().batonLogin("admin","admin", 1);
		int count=0;
		while(count<40){
		try{
			if(Browser.getBrowserInstance().getDriverInstance().findElement(By.className("schedulebtn")).isDisplayed()){
				Browser.getBrowserInstance().delay(10);
				this.objBrowser.objTLM.addReport("MESS :Post installation is done", 1);
				break;
			}
		}catch (Exception e){
			count+=1;
			Browser.getBrowserInstance().delay(25);
			Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
			Browser.getBrowserInstance().delay(5);
		}
		}
		//Adding the Auto refresh OFF
				SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");        
		}
		
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ BASE STATE | cleanState ] : Base State Clean state. ", 1);
	}
	
	public String getBatonSitePath() {
		String path = null;
		if(new File("C:/batonSites").exists()){
			return "C:/batonSites";
			
		}
		
		if(new File("D:/batonSites").exists()){
			return "D:/batonSites";
			
		}
		
		
		
	    return path;
	}
	

}

