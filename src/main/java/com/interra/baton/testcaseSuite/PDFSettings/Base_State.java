package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.IOUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.RootState;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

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
		attributeMap.put("SCENARIO", "<Basde State for PDF Settings Module..>");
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
	public final void executeTestcase() throws XmlRpcException, IOException {
		
		String token = null;
		//Creating Baton Object
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Get Baton Edition.*/
		Object BatonEdition = null ;
		try{
			BatonEdition = AdminBaton.execute("edition", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		
		if(BatonEdition.toString().trim().equals("Enterprise Edition")) {
			token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
			try{
				Home.accessHome().batonLogin("admin","admin", 1);
			}
			catch(Exception e){
				System.out.println("Baton is login state");
			}
		}
		
		if(true)
			return;
		
		
		//////// Checker registeration ////////
		if(!BatonEdition.toString().trim().equals("Enterprise Edition")){
			System.out.println("No need to Register Checker as Baton is not Enterprise Edition");		
		}
		else{
			try{
				AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
			}
			catch(Exception e){
				System.out.println("No checker is registered");
			}
			/** * Register Checker ** */
			String ip = SuiteUtility.accessSuiteUtility().getSystemIP();
			RestApiCaller.accessRestApiCaller().registerChecker(ip, 9000, token);
		}
		
		////*******Upload License***********/////
		String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, token);
		////************* Content Location ********/////
		//Delete All Content Location
		RootState.accessRootState().deleteAllContentLocation();
		//All register Location
		RootState.accessRootState().registerMultipleContentLocation();
		
		
		////***************Testplan********************////
		//Delete All testplan
		RestApiCaller.accessRestApiCaller().deleteAllTestplan(token);
		// import DefaultTestPlan folder
		RootState.accessRootState().TestplanRegisteration();
		
		////************Create TP using scratch **************////
		RootState.accessRootState().CreateTestplanFromScratch();
		
		////**************Delete All profiles *****************/////
		RootState.accessRootState().deleteAllProfiles();
		
		////**************Delete All Tasks*******************/////
		RootState.accessRootState().deleteAllTasks();
		
		////**************Remove All My Bookmarks ***********/////
		RootState.accessRootState().removeAllMyBookmarks();
		
		////**************remove All Alerts *****************/////
		RootState.accessRootState().removeAllAlerts();
		
		////**************Change SMTP *******************/////
		RestApiCaller.accessRestApiCaller().getSMTPSettings(token);
		RootState.accessRootState().changeSMTPServerSettings();
		
		////**************Add User *******************/////
		if(!BatonEdition.toString().trim().equals("Enterprise Edition"))
			this.objBrowser.objTLM.addReport("None user can be created in Standard Edition", 1);		
		else
			RootState.accessRootState().registerNewUser();
			
			////////Add Email Template ////////
			RootState.accessRootState().addEmailAlertsTemplate();
		
		//Adding the Auto refresh OFF
		RestApiCaller.accessRestApiCaller().actionOnAutoRefresh(false, token);
		
		//////// Clean All shared and FTP locations /////
		RootState.accessRootState().cleanSharedAndFTPLocationsFolder();

	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ BASE STATE | cleanState ] : Base State Clean state. ", 1);
	}
	

	
}

