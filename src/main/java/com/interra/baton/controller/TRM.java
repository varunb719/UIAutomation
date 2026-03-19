/**
 * @created : 17 Dec 2013
 * 
 * @purpose : Orion Run Manager
 */

package com.interra.baton.controller;

import java.awt.Color;
import java.awt.Font;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;
import org.yaml.snakeyaml.Yaml;

import com.google.common.io.Files;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.GenerateMail;
import com.interra.baton.library.appSpecificLib.PreUpgrade_SilentInstallation;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Upgrade_BIM;
//import com.interra.baton.library.restLib.appSpecificLib.MiscREST;
//import com.interra.baton.library.restLib.appSpecificLib.authentication.AuthExec;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.supportTools.GetIDwithPriority;
import com.microsoft.schemas.office.visio.x2012.main.MasterContentsDocument;


public class TRM {	
	public static String chromePath = null;
	public TreeMap<String, String> dataLanguageP = new TreeMap<>();
	public static TreeMap<String, String> messagescovered = new TreeMap<>();
	public static String BatonToken = null;
	
	// Constructor for Single Run
	public TRM(String browser, String url, String versionIp, String feature, String testcase, String suiteName, Boolean updateonWamp, String language, String upgradeFrom) {
		//Suppose one constructor called
		this.browser      = browser;
		this.url          = url;
		this.versionIP = versionIp;
		this.priority     = "4";
		String tcwithbs[] = new String[]{"Base_State",testcase};
		this.testcaseList = Arrays.asList(tcwithbs);
		this.feature      = feature;
		this.suiteName    = suiteName;
		this.Language = language;
		this.batonUpgradeFrom = upgradeFrom;
		
		// Initialize Browser and Create driver object
		this.initiateBrowser();
		//Export systemData//
		BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		
		System.out.println("BatonToken  == "  + BatonToken);
		ArrayList<String> checkerArr = RootUtility.accessRootUtility().readCheckerFile();
		for (String checker : checkerArr) {
			RestApiCaller.accessRestApiCaller().registerChecker(checker, 9000, null);
		}
		
		SuiteUtility.accessSuiteUtility().exportSystemInformation();
		
		Browser.getBrowserInstance().objTLM.processTestSuiteName(suiteName);
		
		try {
//			this.getLanguageData(language);
			SuiteUtility.accessSuiteUtility().getLanguageDataNew(language);
			} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			}
		
		// Set Current Time
		this.currTime = this.setCurrentTime();
		
		this.edition_Version_Build=SuiteUtility.accessSuiteUtility().batonEdition_Version_BuildNumber(url);
		// Create Log Directory
		this.logPath = this.getLogDirectoryPath();
		this.createLogDirectory();	
		
		this.updateWamp = updateonWamp;
		
		if(this.updateWamp) {
			initiateWampLogDumping();
		}
		Browser.getBrowserInstance().objTLM.processTestSuiteName(suiteName);
	}
	
	// Constructor for Master
	public TRM(String browser, String url, String versionIp, String priority, String feature, List<String> testcaseList, String logPath, String suiteName, boolean updateWamp, String language, String upgradeFrom) {
		System.out.println("TRM constructor called from the ");
		this.browser      = browser;
		this.url          = url;
		this.versionIP = versionIp;
		this.priority     = priority;
		testcaseList.add(0,"Base_State");
		this.testcaseList = testcaseList;
		this.feature      = feature;
		this.logPath      = logPath;
		this.suiteName    = suiteName;
		this.updateWamp   = updateWamp;
		this.Language = language;
		this.batonUpgradeFrom = upgradeFrom;
	
		System.out.println("TRM :"+ master.UI_REST);
		this.initiateBrowser();
		
		BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		RootUtility.accessRootUtility().increaseToasterTime(BatonToken);
	
	
		ArrayList<String> checkerArr = RootUtility.accessRootUtility().readCheckerFile();
		for (String checker : checkerArr) {
			RestApiCaller.accessRestApiCaller().registerChecker(checker, 9000, null);
		}
		if(this.suiteName.equals("BackwardCompatibilitySuite")) {
			RootState.accessRootState().cleanSharedAndFTPLocationsFolder();
		}
		
		
		
		// Initialize Browser and Create driver object
		String upgradeViaVM = Configuration.accessConfiguration().toUpgradeViaBIM();
		if(upgradeViaVM.equals("true")){
//			JOptionPane.showMessageDialog(null, "Your Option to Upgrdae via BIM is Enabled. Are you sure you want to Proceed? \b If not, than set the input \"ToUpgradeViaBIM\" as No in Configuration.yaml. ");
			PreUpgrade_SilentInstallation.accessPreUpgrade_SilentInstallation().preUpgradeSetup();
			Upgrade_BIM.accessPreUpgrade_SilentInstallation().upgradeWithBIM();
		}
		
		
		//Export systemData//
		SuiteUtility.accessSuiteUtility().exportSystemInformation();
		try {
			SuiteUtility.accessSuiteUtility().getLanguageDataNew(language);
//			this.getLanguageData(language);
			} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			}
		
		// Set Current Time
		this.currTime = this.setCurrentTime();
		this.edition_Version_Build = SuiteUtility.accessSuiteUtility().batonEdition_Version_BuildNumber(url);
		this.logPath = this.logPath +"_"+ this.edition_Version_Build;
		this.globalLogPath = this.logPath;
		
		// Create Log Directory
//		this.logPath = this.getLogDirectoryPath();
		this.createLogDirectory();
		
		// Initiate Log Dumping on Wamp Server Machine
		if(this.updateWamp) {
			initiateWampLogDumping();
		}
		
		Browser.getBrowserInstance().objTLM.processTestSuiteName(suiteName);
	}
	
	private void initiateBrowser() {
		// Create Browser Object
		this.objBrowser = Browser.getBrowserInstance();
		
		// Parse Repository File and Create Hash
//		this.objBrowser.createRepository();
		
		// Create Driver Object
		this.objBrowser.setBrowserFeatures(this.browser, this.url, this);
		if(this.suiteName.equals("testcaseSuite") || this.suiteName.equals("WatchFolderSuite") 
				|| this.suiteName.equals("BackwardCompatibilitySuite") || this.suiteName.equals("DBManager_AutomationSuite")) {
			this.objBrowser.createDriverObject();
			this.driver = this.objBrowser.getDriverInstance();
		}
		// Get Orion Suite Path
		this.quadPath = this.objBrowser.getQuadPath();
	}
	

	/*
	 * Execute Testcases
	 */
	public void runTestcase() throws NoSuchFieldException, RuntimeException, IllegalAccessException, ParseException {
		Object testcaseObj = null;
		String status = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
		try {
			SuiteUtility.accessSuiteUtility().ConnectToMachines();
		} catch (Exception e) {
			// TODO Auto-generated catch block
		}
		}
		// TODO Check if it is possible to run in different browser at a single run
		
		// Set required variables of TLM
		this.objBrowser.objTLM.cleanReport();
		
		// LOG file create and initiate
		String log = this.logPath + "/REGR_LOG_" + this.feature + ".txt";
		if(new File(log).exists()) {
			log = this.logPath + "/REGR_LOG_" + this.feature + "=" + this.currTime + ".txt";
		}
		this.objBrowser.objTLM.setLogFile(log);
		
		// Initiate Testcase Pass Counter
		int passedCases = 0;
		int failedCases = 0;
		int exceptionCases = 0;
		int totalCases =0;
		if(this.updateWamp)
			totalCases = this.dumptotaltestcases();
		// Run regression for each testcase in the feature
		for(String testcase : testcaseList) {
			// Check if testcase exists
			testcase = testcase.trim();
			tcID = testcase;
			try{				
				master.textField_1.setText("Current Running Testcase Information ......"+this.feature+" ----> "+testcase);
	        	master.textField_1.setFont(new Font("Verdana", Font.BOLD, 11));
	        	master.textField_1.setForeground(Color.blue);
			}
			catch(Exception e){}			
			//System.out.println("Stop Flag= "+Master.stopFlag);
			//System.out.println("TestCase: " +testcase);
			String storeRunTypeValue = master.UI_REST;
			ArrayList<String> UI_tcList = new ArrayList<String>(master.readSheetTestCaseListOfSelectedModule("UIBasedTestcases.xlsx", this.feature));
			if(!UI_tcList.isEmpty()) {
				if (UI_tcList.contains(testcase.trim())) {
					master.UI_REST = "UI";
				}
			}
			File testcaseFile = new File(this.quadPath + File.separator +  this.suiteName + File.separator + this.feature + File.separator + testcase + ".class");
			if(!testcaseFile.exists()) {
				System.err.println("FATAL : Could not find the Testcase : " + testcase);
				continue;
			}
			// Initialize feature and testcase for logging
			this.objBrowser.objTLM.setFeatureTestcase(this.feature, testcase);
			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
			String header = "\r\nEXECUTION STATUS OF TESTCASE ID [ " + testcase + " ]";
			this.TestCaseStartTime = this.setCurrentTime();
			/** Added Starting time of Test cases.**/
			Date date1 = null ;
			Date date2 = null;
			Date date3 = null;
			Date date4 = null;
			// Get object for Testcase
			testcaseObj = this.getTestcaseObject(this.feature, testcase);
			/***********************************************************************************/
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
				try{
					if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotWin")){
						System.out.println( "Testcase is not for windows.");
						continue;
						}
					}catch(Exception e){System.out.println( "Testcase is not os specific.");}
				}else if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Mac")){
					try{
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotMac")){
							System.out.println( "Testcase is not for windows.");
							continue;
							}
						}catch(Exception e){System.out.println( "Testcase is not os specific.");}
					}
			/***********************************************************************************/
			/***********************************************************************************/
			if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
				try{
					if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotStandard")){
						System.out.println( "Testcase is not for Standard edition.");
						continue;
						}
					}catch(Exception e){System.out.println( "Testcase is not for Edition specific.");}
				try{
					if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotSL8")){
						System.out.println( "Testcase is not for Standard edition Lite.");
						continue;
						}
					}catch(Exception e){System.out.println( "Testcase is not for Edition specific.");}
				}else if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Enterprise Edition")){
					try{
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotEnterprise")){
							System.out.println( "Testcase is not for Enterprise edition.");
							continue;
							}
						}catch(Exception e){System.out.println( "Testcase is not Edition specific.");}
					}
			/***********************************************************************************/
			
			if(testcaseObj != null) {
				// Check for Priority
				if(!this.priority.equals("4")){
					
					if(this.priority.equals("1")){
					
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("BaseState")){
							System.out.println("");
							} else if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().matches("(.*)PRIORITY=" + "3" + ",(.*)")){
								continue;
								} else if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().matches("(.*)PRIORITY=" + "2" + ",(.*)")){
									continue;
									}
					}else{
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("BaseState")){

						}
						else if(!testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString()
								.matches("(.*)PRIORITY=" + this.priority + ",(.*)")) {
					
							continue;
						}
						
					}
				}
				
				// Call Execute Method
				try {
					// Reset driver url
					if(this.suiteName.equals("testcaseSuite")|| this.suiteName.equals("WatchFolderSuite") 
							|| this.suiteName.equals("BackwardCompatibilitySuite")) {
						this.driver.get(this.url);
					}
					this.objBrowser.objTLM.addReport("\nRunning the Execute method ...\r\n", 1);
					date1 = new Date();
					this.objBrowser.objTLM.setHeader(header);
					this.objBrowser.objTLM.setStartTime(dateFormat.format(date1).toString());
					Method executeMethod = testcaseObj.getClass().getMethod("executeTestcase");
					executeMethod.invoke(testcaseObj);
					this.objBrowser.objTLM.addReport("Run complete for Execute method ...",1,"EQ",1,1);
					date2 = new Date();
					this.objBrowser.objTLM.setEndTime(dateFormat.format(date2).toString());
				}
				catch (Exception e){
					this.objBrowser.objTLM.addReport(dumpException(e), 1,"EX",0,1);
					this.objBrowser.objTLM.addReport("\n", 1);
					date2 = new Date();
					this.objBrowser.objTLM.setEndTime(dateFormat.format(date2).toString());
					long difference = date2.getTime() - date1.getTime();
					this.objBrowser.objTLM.setTotalTime(Long.toString((difference/1000)/60).toString());
				}
				master.UI_REST = storeRunTypeValue;
				long difference = date2.getTime() - date1.getTime();
				if(((difference/1000)/60)==0){
					this.objBrowser.objTLM.setTotalTime(Long.toString((difference/1000)).toString() + "secs");
				}
				if(((difference/1000)/60)>0){
				this.objBrowser.objTLM.setTotalTime(Long.toString(((difference/1000)/60)).toString()+"mins");
				}
				status = this.objBrowser.objTLM.dumpReportToLogFile();
				this.objBrowser.objTLM.cleanReport();
				
//				if(stopFlag == 1){
//					System.out.println("OK Stop button clicked");				
//				}
				// Call Clean State Method
				try {
					// Reset driver url
					if(this.suiteName.equals("testcaseSuite")|| this.suiteName.equals("WatchFolderSuite")
							|| this.suiteName.equals("BackwardCompatibilitySuite")) {
						this.driver.get(this.url);
					}
					this.objBrowser.objTLM.addReport("\nRunning the Clean State method from TRM .... \r", 1);
					date3 = new Date();
					this.objBrowser.objTLM.setStartTime(dateFormat.format(date3).toString());
					Method cleanStateMethod = testcaseObj.getClass().getMethod("cleanState");
					/********* Close Extra Open Browser. *******************************************************/
					int totalBrowser = objBrowser.getDriverInstance().getWindowHandles().size();
					int count = 0; 
					for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
						if(count < totalBrowser -1){
							objBrowser.getDriverInstance().switchTo().window(winHandle).close();
							count += 1 ;
						}else{
							objBrowser.getDriverInstance().switchTo().window(winHandle);
							 }
						}
					/*******************************************************************************************/
					cleanStateMethod.invoke(testcaseObj);
					this.objBrowser.objTLM.addReport("Initial status retrieved successfully from TRM .... ", 1,"EQ",1,1);
					date4 = new Date();
					this.objBrowser.objTLM.setEndTime(dateFormat.format(date4).toString());
					
				}
				catch (Exception e){
					this.objBrowser.objTLM.addReport(dumpException(e), 1,"EQ",0,1);
					date4 = new Date();
					this.objBrowser.objTLM.setEndTime(dateFormat.format(date4).toString());
					long difference1 = date4.getTime() - date3.getTime();
					this.objBrowser.objTLM.setTotalTime(Long.toString((difference1/1000)).toString() + "sec");
					
				}
				finally{
					long memoryused=Runtime.getRuntime().freeMemory();
					TLM.accessTLM().addReport("Memory before release ::: "+memoryused, 1);
					TLM.accessTLM().addReport("Running garabage collection for testcase ::::" + testcase , 1);
					System.gc();

					long memoryleft=Runtime.getRuntime().freeMemory();
					TLM.accessTLM().addReport("Memory Release after testcase execution :::: "+memoryleft, 1);
				}
				
				long diff2 = 0;
				
				if(!testcase.equals("_Base_State") )
					diff2  = date4.getTime() - date3.getTime();
				long difference1 = date4.getTime() - date3.getTime();
				
				if(((difference1/1000)/60)==0){
					this.objBrowser.objTLM.setTotalTime(Long.toString((difference1/1000)).toString() + "sec");
					}
				if(((difference1/1000)/60)>0){
					this.objBrowser.objTLM.setTotalTime(Long.toString(((difference1/1000)/60)).toString() + "min");
					}
				this.setDummiesForCleanState();
				this.objBrowser.objTLM.dumpReportToLogFile();
				// Dump Log to Wamp Server
				if(this.updateWamp && ((!testcase.equals("Base_State")&&testcaseList.size()==2) || testcaseList.size()>2)) {
//					if(status.equals("PASS")) ++passedCases;
//					else ++failedCases;
					if (status.equals("PASS")) {
						++passedCases;
					} else if (status.equals("EXCEPTION")) {
						++exceptionCases;
					} else {
						++failedCases;
					}
					//
//					addition for priority 
					String tcpriority = testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString();
					tcpriority = tcpriority.split("PRIORITY=")[1].split(",")[0].trim();
					//
					System.out.println("Exception count  =  " + exceptionCases);
					this.dumpInWampServer(testcase, status, passedCases, failedCases, exceptionCases, log, tcpriority);
				}
			}
			
//			// Dump Log to Wamp Server
//			if(this.updateWamp) {
//				if(status.equals("PASS")) ++passedCases;
//				else ++failedCases;
//				
//				this.dumpInWampServer(testcase, status, passedCases, failedCases, log);
//			}
			if (master.stopFlag == 1){
			   
			   System.out.println("\nTest run has been Stopped.......\n");
			   //Master.stopFlag = 0;
               testcaseList.clear();
               break;
			}
		}
		
		//Send mail to the owners
		if(master.updateviamail){
			try {
				String McName = SuiteUtility.accessSuiteUtility().getSystemIP();
				String FinishTime = this.setCurrentTime();
				//SimpleDateFormat format1 = new SimpleDateFormat("HH:mm:ss");
				
				//Date date1 = format1.parse(this.currTime);
			//	Date date2 = format1.parse(FinishTime);
				//long difference = date2.getTime() - date1.getTime(); 
				GenerateMail.sendMail(this.feature,passedCases,failedCases,totalCases,this.currTime,this.edition_Version_Build,McName,FinishTime);
			} catch (UnknownHostException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		// Quit Driver Object
		if(this.suiteName.equals("testcaseSuite") || this.suiteName.equals("WatchFolderSuite")
				|| this.suiteName.equals("BackwardCompatibilitySuite")) {
		  this.driver.quit();
		}
//		if(updateWamp)
//			DBConnector.disconnectDB();
		
		if(!Language.equals("English")){
			//		System.out.println("Messages covered: "+messagescovered);
			for(String key : messagescovered.keySet()){
				SuiteUtility.accessSuiteUtility().dataLanguageP.remove(key);
			}
			//		System.out.println("Remaining messages: "+SuiteUtility.accessSuiteUtility().dataLanguageP);
			try {
				FileWriter myWriter = new FileWriter(TRM.class.getResource("batonDump/RemainingMessagesin"+Language+"for"+feature+".txt").getPath());
				for (Map.Entry<String, String> entry : SuiteUtility.accessSuiteUtility().dataLanguageP.entrySet()) {
					//			    System.out.println(entry.getKey() + "/" + entry.getValue());
					myWriter.write(entry.toString()+"\n");
				}
				//			myWriter.write(SuiteUtility.accessSuiteUtility().dataLanguageP.toString());
				myWriter.close();
				System.out.println("Successfully wrote to the file.");
			} catch (IOException e) {
				System.out.println("An error occurred.");
				e.printStackTrace();
			}
		}
	}
	

	/*
	 * Get Testcase object using class name
	 * get class object from string
	 */
	private Object getTestcaseObject(String feature, String testcase) {
		String pathClass = "com.interra.baton." + this.suiteName + "." + feature + "." + testcase;
		Class<?> clazz;
		Object tcObj  = null;
		try {
			clazz = Class.forName(pathClass);
			Constructor<?> ctor = clazz.getConstructor(Browser.class);
			tcObj = ctor.newInstance(new Object[] { this.objBrowser});
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tcObj;
	}
	
	/*
	 * Get Directory Path where Logs will be Dumped
	 */
	private String getLogDirectoryPath() {
		String dirname = "LOG_" + this.currTime;
		String logDir = System.getProperty("user.dir") + "/log_area/" + dirname;
		return logDir;
	}
	
	//Returns the path of the screenshot directory
	private String getScreenshotPath() {
        String dirname = "LOG_" + this.currTime + "_"+ this.edition_Version_Build ;
        
        String logDir = System.getProperty("user.dir") + "/log_area/" + dirname + "/" + "ImageDump_"+ this.feature;
        return logDir;
	}
	
	// Create Log Directory
	private void createLogDirectory() {
		new File(this.logPath).mkdir();
	}
	
	// Get current time stamp
	private String setCurrentTime() {
		// Instantiate a Date object
	    Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss");
        return dateFormat.format(date);
	}
	
	/*
	 * To Dump Exception to Log Report in Formatted Way
	 */
	public String dumpException(Exception exp) {
		String retString = new String();
		StackTraceElement[] e = exp.getCause().getStackTrace();
		String newLine = System.getProperty("line.separator");

		for (StackTraceElement elem : e) {
			String fileName = elem.getFileName();
			if (fileName == null || fileName.equals("TRM.java") || fileName.equals("SingleRun.java"))
				continue;
			retString += newLine + "Exception : [" + exp.getCause().getMessage() + "] of type : ["
					+ exp.getCause().getClass() + "] in Class : [" + fileName + "] for  Method : ["
					+ elem.getMethodName() + "] at Line : [" + elem.getLineNumber() + "]";
		}
		return retString;
	}
	
	private final void setDummiesForCleanState() {
		this.objBrowser.objTLM.setAttributes(testcaseAttributes);
		this.objBrowser.objTLM.setHeader("CLEAN STATE STATUS OF EXECUTED TESTCASE ");
	}
	
	
	
	
	/*
	 * Initiate All Setup for Dumping in Wamp Server Location
	 */
	private void initiateWampLogDumping() {
		try {
			
			String storageloc = "\\\\192.168.4.98";
		    String username = "media";
		    String Passsword = "CMmzG^t6HUhw";
		    Runtime rt = Runtime.getRuntime();
		    String command =  "net use " + storageloc + " /USER:%userdomain%\\" + username + " " + Passsword;
			
			Process pro = rt.exec(command);
			pro.waitFor();
			
			String machineName = System.getenv("COMPUTERNAME").toUpperCase();
			String baseDirOnApache = "\\\\192.168.4.98\\BatonScriptLogs\\GUIRegression";
			String strLine = null;	
			String version = null;
			String edition = null;
			String build   = null;
			String screenshotpath = "Path: \\\\" + this.getIpAsString().split("/")[1] + "\\" +this.getScreenshotPath();
		
			// Read Monitor.cfg file to gather information
			String cfgFeature = "C:\\Baton\\api_server\\config\\features.yaml";
			FileInputStream fstream = new FileInputStream(cfgFeature);	
			Yaml yaml = new Yaml();
			Map<String, Object> data = yaml.load(fstream);
			edition = data.get("edition").toString().replace("_edition", "").toUpperCase();
			Map<String, Object> versiondata = (Map<String, Object>) data.get("version");
			version = versiondata.get("major").toString()+"."+versiondata.get("minor").toString()+"."+versiondata.get("patch").toString();
			if(!versiondata.get("post_release_tag").toString().equals(""))
				version = version+"_"+versiondata.get("post_release_tag").toString();
			build = versiondata.get("build").toString();

			Boolean flag=null;
			// Create Directory by Date
	        this.baseLogDirOnWamp = baseDirOnApache + "\\" + version + "\\" + edition + "\\" + build + "\\" + this.browser + "\\" + this.setCurrentTime().split("_")[0].replace(".", "_");
	        File logDirFileHandle = new File(this.baseLogDirOnWamp);
	        if(!logDirFileHandle.exists())
	        	flag = logDirFileHandle.mkdirs();
	        
//	        System.out.println("Flag val " + flag.toString());
	        // Create Directory for current regression
	        this.currLogDirOnWamp = this.baseLogDirOnWamp + "\\" + machineName + "_LOG_" + this.currTime;
	        new File(this.currLogDirOnWamp).mkdir();
			
			String wampLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + ".log";
	        String passLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + "_PASS.txt";
	        String failLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + "_FAIL.txt";
	        String exceptionLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + "_EXCEPTION.txt";
	        String targetLogFile = this.currLogDirOnWamp + "\\REGR_LOG_" + this.feature.toUpperCase() + ".txt";
//	        
//	        
//			
//	        
	        //create all tables required here if they dont already exist

	        String versionTabsql = "CREATE TABLE if not exists versiontable ( versionID  SERIAL,version text PRIMARY KEY,edition text,platform text,regressionType text)";
	        DBConnector.executeUpdate(versionTabsql);
//	        if NavigateOption.get()==3:
//	            guiRegTabsql = "CREATE TABLE if not exists apiregressiontable ( APIRegId  SERIAL PRIMARY KEY, versionID SERIAL, build integer, edition text, platform text, machineName text, Regdate text, Regrtime text,apiRegrtype text)"
//	        elif NavigateOption.get()==2:
//	            guiRegTabsql = "CREATE TABLE if not exists upgraderegrtable ( UpgrRegId  SERIAL PRIMARY KEY, versionID SERIAL, build integer, edition text, platform text, machineName text, Regdate text, Regrtime text, upgradeFrom text)"
//	        else:
	        String guiRegTabsql = null;
	        if(this.suiteName.equals("BackwardCompatibilitySuite")) {
	        	 guiRegTabsql = "CREATE TABLE if not exists guiregressiontable ( GuiRegId  SERIAL PRIMARY KEY, versionID SERIAL, build integer, edition text, platform text, machineName text, Regdate text, Regrtime text, timetaken text , languageName text , batonUpgradedFrom text)";	
	        }
	        else {
	        	 guiRegTabsql = "CREATE TABLE if not exists guiregressiontable ( GuiRegId  SERIAL PRIMARY KEY, versionID SERIAL, build integer, edition text, platform text, machineName text, Regdate text, Regrtime text, timetaken text , languageName text)";
	        }
	        
	        DBConnector.executeUpdate(guiRegTabsql);
	        
	        String suiteNameforWAMP =  this.suiteName;
	        String insertVersionSQL = "INSERT INTO versiontable(version) VALUES ('"+version+"') ON CONFLICT DO NOTHING"; 
	        DBConnector.executeUpdate(insertVersionSQL);
	        dbkeys.put("versionid",DBConnector.fetchFirstValueFromQuery("SELECT versionid from versiontable where version = '"+ version +"'"));
	        
	        String locationTableQuery = "CREATE TABLE if not exists dumplocationtable ( sharedID  SERIAL,machineIP text PRIMARY KEY,sharedlocation text,ftplocation text,mailID text,version text, lastupdated text)";
	        DBConnector.executeUpdate(locationTableQuery);
	        
	        String updateGuiRegrsStatTab = "UPDATE dumplocationtable set sharedlocation='"+SuiteUtility.accessSuiteUtility().getSharedLocationPath().replace("\\BatonGuiAutomation_SHARED", "")+"',ftplocation='"+SuiteUtility.accessSuiteUtility().getFTPLocation()+"',mailID='"+SuiteUtility.accessSuiteUtility().getMailDetails().get("User").split("@")[0]+"', version='"+this.edition_Version_Build+"' WHERE machineip='"+this.getIpAsString()+"';";
	        if (DBConnector.executeUpdate(updateGuiRegrsStatTab)==0)
	        {  	 updateGuiRegrsStatTab = "INSERT INTO dumplocationtable(machineIP,sharedlocation,ftplocation,mailID,lastupdated, version ) VALUES ('"+this.getIpAsString()+"' ,'"+SuiteUtility.accessSuiteUtility().getSharedLocationPath().replace("\\BatonGuiAutomation_SHARED", "")+"', '"+ SuiteUtility.accessSuiteUtility().getFTPLocation() +"','"+SuiteUtility.accessSuiteUtility().getMailDetails().get("User").split("@")[0]+"','"+this.setCurrentTime()+"', '"+this.edition_Version_Build+"');";
	        	 DBConnector.executeUpdate(updateGuiRegrsStatTab);
	        }
	        
	        String createRegStatusTable = null;
//	        String createRegStatusTable = "CREATE TABLE if not exists apiregstatustable ( statusid  SERIAL PRIMARY KEY,ApiRegId SERIAL ,sectionname text,machinename text,Regdate text,regtime text,passcount integer,failcount integer,logpath text,passcountpath text, failcountpath text)";
//	        elif Browser.NavigateMode == 2:
//	            guiRegrsStatTab = "CREATE TABLE if not exists upgraderegstatustable ( statusid  SERIAL PRIMARY KEY,UpgrRegId SERIAL ,sectionname text,machinename text,Regdate text,regtime text,passcount integer,failcount integer,logpath text,passcountpath text, failcountpath text)"
//	        else:
	        createRegStatusTable = "CREATE TABLE if not exists guiregstatustable ( statusid  SERIAL PRIMARY KEY,GuiRegId SERIAL ,sectionname text,browser text ,machinename text,Regdate text,regtime text,priority integer, passcount integer,failcount integer,exceptioncount integer, logpath text, passcountpath text, failcountpath text, exceptioncountpath text, screenshotpath text, priority integer, totalcount integer, totalfiles integer)";
	        DBConnector.executeUpdate(createRegStatusTable);
	        
	        //insert into guiregression table\
	        
//	        if upgradedFrom != 0:
//                insertGuiRegDetailSQL = "INSERT INTO upgraderegrtable(versionID,build,edition,platform,machineName,Regdate,Regrtime,upgradeFrom ) VALUES ('%d','%s','%s','%s','%s','%s','%s','%s')" %(int(guiVersionID),int(rev_apache),edition_apache,platform_apache,LocalMachineName.lower(),date_apache,PGLogTime,upgradedFrom)
//            else:
//                insertGuiRegDetailSQL = "INSERT INTO upgraderegrtable(versionID,build,edition,platform,machineName,Regdate,Regrtime,upgradeFrom ) VALUES ('%d','%s','%s','%s','%s','%s','%s','%s')" %(int(guiVersionID),int(rev_apache),edition_apache,platform_apache,LocalMachineName.lower(),date_apache,PGLogTime,'Info Not Found')
//        else:
	        if(this.suiteName.equals("BackwardCompatibilitySuite")) {
	        	this.batonUpgradeFrom = batonUpgradeFrom.split("Baton ")[1];
	        	 String guiregression   = "INSERT INTO guiregressiontable(versionID,build,edition,platform,machineName,Regdate,Regrtime,\"languageName\",\"regressionType\" , \"url\" , \"browserName\" , \"batonUpgradedFrom\")"
	 	        		+ "VALUES ("+Integer.parseInt(dbkeys.get("versionid"))+","+Integer.parseInt(build)+",'"+edition.toUpperCase()+"','"+SuiteUtility.accessSuiteUtility().getMachinePlatform().toUpperCase()+"','"+machineName.toLowerCase()+"','"+this.currTime.split("_")[0].replace(".", "_")+"','"+this.currTime.split("_")[1]+"','"+this.Language+"', '"+this.suiteName+"','"+this.url+"','"+this.browser+"','"+this.batonUpgradeFrom+"')";
	 	        DBConnector.executeUpdate(guiregression);
	 	        dbkeys.put("guiregid", DBConnector.fetchFirstValueFromQuery("select guiregid from guiregressiontable where "
	 	        		+ " versionID= " +dbkeys.get("versionid")
	 	        		+ " and build= "+ build
	 	        	//	+ " and languageName= "+ language
	 	        		+ " and edition= '"+ edition.toUpperCase()
	 	        		+ "' and platform= '"+ SuiteUtility.accessSuiteUtility().getMachinePlatform().toUpperCase()
	 	        		+ "' and machineName= '"+machineName.toLowerCase()
	 	        		+ "' and \"batonUpgradedFrom\"= '"+this.batonUpgradeFrom
	 	        		+ "' and Regdate= '"+ this.currTime.split("_")[0].replace(".", "_")
	 	        		+ "' and Regrtime='"+ this.currTime.split("_")[1]+"'"));
			}
	        else {
	        	 String guiregression   = "INSERT INTO guiregressiontable(versionID,build,edition,platform,machineName,Regdate,Regrtime,\"languageName\",\"regressionType\" , \"url\" , \"browserName\")"
	 	        		+ "VALUES ("+Integer.parseInt(dbkeys.get("versionid"))+","+Integer.parseInt(build)+",'"+edition.toUpperCase()+"','"+SuiteUtility.accessSuiteUtility().getMachinePlatform().toUpperCase()+"','"+machineName.toLowerCase()+"','"+this.currTime.split("_")[0].replace(".", "_")+"','"+this.currTime.split("_")[1]+"','"+this.Language+"', '"+this.suiteName+"','"+this.url+"','"+this.browser+"')";
	 	        DBConnector.executeUpdate(guiregression);
	 	        dbkeys.put("guiregid", DBConnector.fetchFirstValueFromQuery("select guiregid from guiregressiontable where "
	 	        		+ " versionID= " +dbkeys.get("versionid")
	 	        		+ " and build= "+ build
	 	        	//	+ " and languageName= "+ language
	 	        		+ " and edition= '"+ edition.toUpperCase()
	 	        		+ "' and platform= '"+ SuiteUtility.accessSuiteUtility().getMachinePlatform().toUpperCase()
	 	        		+ "' and machineName= '"+machineName.toLowerCase()
	 	        		+ "' and Regdate= '"+ this.currTime.split("_")[0].replace(".", "_")
	 	        		+ "' and Regrtime='"+ this.currTime.split("_")[1]+"'"));
	        }
	        
	       
	       System.out.println(DBConnector.fetchFirstValueFromQuery("select guiregid from guiregressiontable where "
	        		+ " versionID= " +dbkeys.get("versionid")
	        		+ " and build= "+ build
	        	//	+ " and languageName= "+ language
	        		+ " and edition= '"+ edition.toUpperCase()
	        		+ "' and platform= '"+ SuiteUtility.accessSuiteUtility().getMachinePlatform().toUpperCase()
	        		+ "' and machineName= '"+machineName.toLowerCase()
	        		+ "' and Regdate= '"+ this.currTime.split("_")[0].replace(".", "_")
	        		+ "' and Regrtime='"+ this.currTime.split("_")[1]+"'"));
	        System.out.println(dbkeys.get("guiregid"));
	        DBConnector.executeUpdate("INSERT INTO guiregstatustable(guiregid, sectionname,machinename,Regdate,regtime,passcount,failcount,exceptioncount, logpath, passcountpath, failcountpath, exceptioncountpath, screenshotpath,priority, browser ) "
					+ "VALUES ('"+dbkeys.get("guiregid")+"','"+this.feature.toUpperCase()+"','"+machineName.toLowerCase()+"','"+currTime.split("_")[0].replace(".", "_")+"','"+currTime.split("_")[1]+"','"+0+"','"+0+"','"+0+"','"+targetLogFile+"','"+passLogFile+"','"+failLogFile+"','"+exceptionLogFile+"','"+screenshotpath+"','"+this.priority+"','"+this.browser+"')");
		
	        System.out.println("INSERT INTO guiregstatustable(guiregid, sectionname,machinename,Regdate,regtime,passcount,failcount,exceptioncount, logpath,passcountpath,failcountpath,screenshotpath,priority, browser ) "
					+ "VALUES ('"+dbkeys.get("guiregid")+"','"+this.feature.toUpperCase()+"','"+machineName.toLowerCase()+"','"+currTime.split("_")[0].replace(".", "_")+"','"+currTime.split("_")[1]+"','"+0+"','"+0+"','"+0+"','"+targetLogFile+"','"+passLogFile+"','"+failLogFile+"','"+exceptionLogFile+"','"+screenshotpath+"','"+this.priority+"','"+this.browser+"')");
	        dbkeys.put("statusid",DBConnector.fetchFirstValueFromQuery("select statusid from guiregstatustable where "
	        		+ "sectionname = '"+this.feature.toUpperCase()
	        		+ "' and machinename= '" +machineName.toLowerCase()
	        		+ "' and Regdate='" + currTime.split("_")[0].replace(".", "_")
	        		+ "' and regtime='"+currTime.split("_")[1]
	        		+ "' and passcount=0"
	        		+ " and failcount=0"
	        		+ " and logpath='"+targetLogFile+"'"
	        		));
	        
	        /*
	         * Added Code By : Garima
	         * Reason :  Fetch testcase count from Suite physical address and insert data into WAMP for showng count
	         */
	        File testcaseFile = new File(this.quadPath + File.separator + this.suiteName + File.separator + this.feature);
	        HashMap<String, String> hm = GetIDwithPriority.getPriorityWithTestcases(testcaseFile.toString());
            // ************************* Code for Count in WAMP --- Garima ---************************
            int testcaseCount = 0;
            for(Entry<String, String> entry : hm.entrySet()) {
                if(entry.getValue().toString().contains(this.priority)){
                	testcaseCount++;
                }
                if(this.priority.equals("4")){
                	testcaseCount++;
                }  
            }
            if(this.priority.equals("1") || this.priority.equals("4")) {
            	testcaseCount++;
            }
                        
            String updatetestcaseCountTab;
            String selecttestcaseCountTab = "SELECT * FROM \"testcaseCount\" WHERE \"sectionName\"='"+this.feature.toUpperCase()+"' "
            		+ "AND version='"+version+"' AND edition = '"+edition.toUpperCase()+"';";
            if(DBConnector.executeQ(selecttestcaseCountTab).next()!=false) {
            	updatetestcaseCountTab = "UPDATE \"testcaseCount\" set p"+this.priority+"= "+testcaseCount+",edition='"+ 
            							  edition.toUpperCase() +"',version='"+version+"' WHERE \"sectionName\"='"+
                                          this.feature.toUpperCase()+"' AND version='"+version+ "'";
            }
            else {
            	updatetestcaseCountTab = "INSERT INTO \"testcaseCount\"(\"sectionName\",p"+this.priority+",edition,version ) "
            					          + "VALUES ('"+this.feature.toUpperCase()+"' ,'"+testcaseCount+"','"+edition.toUpperCase()+
            					          "','"+ version+"');";
	            
	        }	  
            DBConnector.executeUpdate(updatetestcaseCountTab);
	        /*
	         * Added Code By : Garima
	         * Reason :  Fetch testcase count from Suite physical address and insert data into WAMP for showng count
	         * END
	         */
		}
        catch(Exception e) {
			System.err.println("FATAL : Exception occurred while initiating Wamp Server Log Dumping ...");
			e.printStackTrace();
			System.exit(2);
		}
	}
	
	/*
	 * Dump Logs in Wamp Server Location
	 */
	private void dumpInWampServer(String testcase, String status, int passedCases, int failedCases, int exceptionCases, String log, String tcpriority) {
		String dbstatus = null;
		try {
			
			String machineName = System.getenv("COMPUTERNAME").toUpperCase();
			String newLine = System.getProperty("line.separator");
			String wampLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + ".log";
	        String passLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + "_PASS.txt";
	        String failLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + "_FAIL.txt";
	        String exceptionLogFile = this.baseLogDirOnWamp + "\\" + machineName + "_" + this.feature.toUpperCase() + "_" + this.currTime + "_EXCEPTION.txt";
	        
	        // Write to Files
			File writeLogFile = new File(wampLogFile);
			BufferedWriter logOutput = new BufferedWriter(new FileWriter(writeLogFile));
			logOutput.write("LOG PATH : " + log + newLine + "PASSED : " + passedCases + newLine + "FAILED : " + failedCases);
			logOutput.close();
			if(status.equals("PASS")) {
				File writePassFile = new File(passLogFile);
				BufferedWriter passOutput = new BufferedWriter(new FileWriter(writePassFile, true));
				passOutput.write("  " + testcase + newLine);
				passOutput.close();
				dbstatus= "PASSED";
			}
			else if(status.equals("EXCEPTION")) {
				
				File writeFailFile = new File(exceptionLogFile);
				BufferedWriter failOutput = new BufferedWriter(new FileWriter(writeFailFile, true));
				failOutput.write("  " + testcase + newLine);
				failOutput.close();
				dbstatus="EXCEPTION";
			}
			else if(status.equals("FAIL")) {
				
				File writeFailFile = new File(failLogFile);
				BufferedWriter failOutput = new BufferedWriter(new FileWriter(writeFailFile, true));
				failOutput.write("  " + testcase + newLine);
				failOutput.close();
				dbstatus="FAILED";
			}
			
			// Copy Log File
			File targetLogFile = new File(this.currLogDirOnWamp + "\\REGR_LOG_" + this.feature.toUpperCase() + ".txt");
			if(targetLogFile.exists())
				targetLogFile.delete();
			Files.copy(new File(log), targetLogFile);
			
			
			Date date = new Date();
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String lastupdated = dateFormat.format(date);
			//insert records to wamp server DB for status and individial module tables
			DBConnector.executeUpdate("update guiregstatustable " + "set passcount =" + passedCases + " , failcount ="
					+ failedCases + " , exceptioncount= " + exceptionCases + " where statusid=" + dbkeys.get("statusid")
					+ " and guiregid =" + dbkeys.get("guiregid") + ";");
			System.out.println("Passedcases : [" + passedCases + "] || failed cases : [" + failedCases + "] || exception cases : [" + exceptionCases + "] || TC : [" + testcase +"]");
			
			String TestCaseEndTime = this.setCurrentTime();
			
			String date1 = this.TestCaseStartTime.split("_")[1].replace(".", ":");
			String date2 = TestCaseEndTime.split("_")[1].replace(".", ":");
			
			String Finaldate1 = this.TestCaseStartTime.split("_")[0].replace(".", "-").replace("_", " ");
			String Finaldate2 = TestCaseEndTime.split("_")[0].replace(".", "-").replace("_", " ");
			
			SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			java.util.Date date11 = format1.parse(Finaldate1+" "+date1);
			java.util.Date date21 = format1.parse(Finaldate2+" "+date2);
			
			
			/*******************************************************************************/
			long difference = date21.getTime() - date11.getTime(); 
			 // Calculating the difference in Hours
	        long differenceInHours = (difference / (60 * 60 * 1000))% 24;
	        // Calculating the difference in Minutes
	        long differenceInMinutes = (difference / (60 * 1000)) % 60;
	        // Calculating the difference in Seconds
	        long differenceInSeconds = (difference / 1000) % 60;
	        long difference_In_Years = (difference / (1000 * 60 * 60 * 24 * 365));
	        long difference_In_Days = (difference / (1000 * 60 * 60 * 24))% 365;
	        
	        String ExecutionTime = differenceInHours + "h " + differenceInMinutes + " m " + differenceInSeconds + " s.";
	        // Printing the answer
	        System.out.println(
	            "Difference is " + differenceInHours + " hours " + differenceInMinutes + " minutes " + differenceInSeconds + " Seconds. ");
			
			/*******************************************************************************/
			
			String updatestmt = "INSERT INTO \""+this.feature.toUpperCase()+"\" (statusid,guiregid,testcaseid ,status, priority,\"testCaseTime\") VALUES ("
					+ dbkeys.get("statusid") 
					+ ", "+ dbkeys.get("guiregid") 
					+ ", '"+ testcase 
					+ "', '"+ dbstatus
					+ "', '"+ tcpriority
					+ "', '"+ ExecutionTime
					+ "');";
					
			DBConnector.executeUpdate(updatestmt);
//			" , datetime='" + this.setCurrentTime()+ "'"
			
			 String updateGuiRegrsStatTab = "UPDATE \"dumplocationtable\" set lastupdated='" + lastupdated + "' WHERE machineip='"+this.getIpAsString()+"';";
			 DBConnector.executeUpdate(updateGuiRegrsStatTab);
			 
		     SimpleDateFormat dateFormatnew = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss");
			 Date startdate = dateFormatnew.parse(currTime);
			 Date now= dateFormatnew.parse(this.setCurrentTime());
			 
			long diff = now.getTime() - startdate.getTime();

			long diffSeconds = diff / 1000 % 60;
			long diffMinutes = diff / (60 * 1000) % 60;
			long diffHours = diff / (60 * 60 * 1000) % 24;
			long diffDays = diff / (24 * 60 * 60 * 1000);

			lastupdated =diffDays + "d " + diffHours + ":" + diffMinutes + ":" + diffSeconds;
			 
			//update last updated time for this regression cycle
			 updateGuiRegrsStatTab = "UPDATE \"guiregressiontable\" set timetaken='" + lastupdated + "' WHERE guiregid='"+dbkeys.get("guiregid")+"';";
			 DBConnector.executeUpdate(updateGuiRegrsStatTab);
			
		}
	    catch(Exception e) {
	    	System.err.println("ERROR : Exception occurred while Dumping Logs to Wamp Server ...");
	        e.printStackTrace();
	        System.err.println("Postgres not available. Dumping testcaseid to backup file...");

	        String backupFile = this.baseLogDirOnWamp + "\\backup_testcases.txt";
	        try (BufferedWriter bw = new BufferedWriter(new FileWriter(backupFile, true))) {
	            if (dbstatus == null) {
	                dbstatus = "UNKNOWN";  // fallback if DB failed before assignment
	            }
	            bw.write("Module : " + this.feature + 
	            		 " | TestCaseID: " + testcase + 
	                     " | Status: " + dbstatus + 
	                     " | Priority: " + tcpriority );
	            bw.newLine();
	        } catch (IOException ioe) {
	            System.err.println("FATAL: Failed to write testcase backup as well!");
	            ioe.printStackTrace();
	        }
	    }
		
		
		
//		%(int(WampDumpDetail["guiRegrID"]),self.Browser.GetTLMObj().GetLogFileName().upper(),LocalMachineName.lower(),date_apache,DateTime,passcount,failcount,LogDumpPathOnApache,PASS_APACHE,FAIL_APACHE)");
		
	
	}
	
	public void connectToDb(){
		
	}

	private int dumptotaltestcases() {
		// TODO Auto-generated method stub
		Object testcaseObj = null;
		int totaltestcases=0;
		int totalfiles=0;
		if(testcaseList.size()==2)
		{	totalfiles=1;
			totaltestcases=1;
		}else
		{	
			
		for(String testcase : testcaseList) {
			// Check if testcase exists
			testcase = testcase.trim();
			//System.out.println("Stop Flag= "+Master.stopFlag);
			//System.out.println("TestCase: " +testcase);
			File testcaseFile = new File(
					this.quadPath + File.separator + this.suiteName + File.separator + this.feature + File.separator + testcase + ".class");
			if (!testcaseFile.exists()) {
				System.err.println("FATAL : Could not find the Testcase : " + testcase);
				continue;
			}
			// Initialize feature and testcase for logging
			this.objBrowser.objTLM.setFeatureTestcase(this.feature, testcase);
			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
			String header = "\r\nEXECUTION STATUS OF TESTCASE ID [ " + testcase + " ]";
			/** Added Starting time of Test cases.**/
			Date date1 = null ; Date date2 = null; 	Date date3 = null; 	Date date4 = null;
			// Get object for Testcase
			testcaseObj = this.getTestcaseObject(this.feature, testcase);
			/***********************************************************************************/
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
				try{
					if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotWin")){
						System.out.println( "Testcase is not for windows.");
						continue;
						}
					}catch(Exception e){System.out.println( "Testcase is not os specific.");}
				}else if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Mac")){
					try{
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotMac")){
							System.out.println( "Testcase is not for windows.");
							continue;
							}
						}catch(Exception e){System.out.println( "Testcase is not os specific.");}
					}
			/***********************************************************************************/
			/***********************************************************************************/
			if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
				try{
					if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotStandard")){
						System.out.println( "Testcase is not for Standard edition.");
						continue;
						}
					}catch(Exception e){System.out.println( "Testcase is not for Edition specific.");}
				}else if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Enterprise Edition")){
					try{
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("NotEnterprise")){
							System.out.println( "Testcase is not for Enterprise edition.");
							continue;
							}
						}catch(Exception e){System.out.println( "Testcase is not Edition specific.");}
					}
			/***********************************************************************************/
			
			try{
				if(!this.priority.equals("4")){
					
					if(this.priority.equals("1")){
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("BaseState")){
							System.out.println("");
							} else if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().matches("(.*)PRIORITY=" + "3" + ",(.*)")){
								continue;
								} else if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().matches("(.*)PRIORITY=" + "2" + ",(.*)")){
									continue;
									}
					}else{
						if(testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().contains("BaseState")){
		
						}
						else if(!testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString()
								.matches("(.*)PRIORITY=" + this.priority + ",(.*)"))
							continue;
					}
				}
				totalfiles++;
				String testcases =testcaseObj.getClass().getField("attributeMap").get(testcaseObj).toString().split("TESTCASE_ID=")[1];
				totaltestcases = totaltestcases + testcases.split(",").length;
				
				// CODE FOR PRINTING THE LIST OF TEST CASES, MODULE WISE AND OVERALL TO A FILE. - NEGI
				listFiles.printtofile(testcase + ">" + testcases);
				listFiles.printModule(this.feature,testcases);
			
			}catch(Exception e){
				TLM.accessTLM().addReport("Exception caught in priority filters for dumping total test cases!!" + e.getMessage() + e.getStackTrace(), 1);
				e.printStackTrace();
				
			}
		
			//System.out.println("TOTAL TEST CASES COVERED:" + totaltestcases);
			}
		}
		DBConnector.executeUpdate("update guiregstatustable set totalcount = "+totaltestcases+", totalfiles="+totalfiles+" where statusid="+ dbkeys.get("statusid")+";");
		// CODE TO PRINT THE LIST TOTAL TEST CASES IN THE MODULE FILE. - NEGI
		//		listFiles.printModule(this.feature,"TOTAL TEST CASES COVERED: " + totaltestcases+"");
		return totalfiles;
	}
	
	public String getIpAsString(){
		String ip = null;
		 try {
	         InetAddress ipAddr = InetAddress.getLocalHost();
	         ip = ipAddr.toString();
	        TLM.accessTLM().addReport(ipAddr.getHostAddress(),1);
	     } catch (UnknownHostException ex) {
	    	 TLM.accessTLM().addReport("Exception in getting machine IP " + ex.getMessage() +  ex.getMessage(), 1);
	     }
		return ip;
	}
	
	
	// Local Variable Declaration
	private String browser;
	private String url;
	private String versionIP;
	private String priority;
	private List<String> testcaseList;
	public String tcID;
	public static String feature;
	private String logPath;
	public static String globalLogPath;
	private String quadPath;
	public static String edition_Version_Build;
	private Browser objBrowser;
	private WebDriver driver; 
	public HashMap<String, String> testcaseAttributes = null;
	
	
	private String currTime;
	private String suiteName;
	private boolean updateWamp;
	private String baseLogDirOnWamp;
	private String currLogDirOnWamp;
	private String TestCaseStartTime;
	private String batonUpgradeFrom;
	
	public static String Language;
	
	//adding hasmap to store db key values
	HashMap<String, String> dbkeys = new HashMap<String, String>();
	
	
}
