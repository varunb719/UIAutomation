package com.interra.baton.library.appSpecificLib;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;



public class PreUpgrade_SilentInstallation {
	
	private static volatile PreUpgrade_SilentInstallation objPreUpgrade_SilentInstallation = null;
	
	public static PreUpgrade_SilentInstallation accessPreUpgrade_SilentInstallation() {
		if (null == objPreUpgrade_SilentInstallation) {
			synchronized (PreUpgrade_SilentInstallation.class) {
				if (null == objPreUpgrade_SilentInstallation) {
					objPreUpgrade_SilentInstallation = new PreUpgrade_SilentInstallation();
				}
			}
		}
		return objPreUpgrade_SilentInstallation;
	}

	public void preUpgradeSetup() {
		
		
		String dbPath = Configuration.accessConfiguration().getdbPath();
		String drive = Configuration.accessConfiguration().getInstallationDrive();
//		String totalTimeToWait = Configuration.accessConfiguration().getTotalTimeToWait();
		String bimPath = Configuration.accessConfiguration().getBIMPath();
		String extractionReq = Configuration.accessConfiguration().getExtractionNeeded();
		String finalBatonFolderPath = Configuration.accessConfiguration().getFinalBatonFolderPath();

		SuiteUtility.accessSuiteUtility().mountLocation("K", "\\\\192.168.4.88\\BatonQA", "nasrd", "X5b4-NoFriPH");
		// SuiteUtility.accessSuiteUtility().mountLocation("L",
		// "\\\\192.168.4.66\\sata", "", "");
		
//		Create a Map and load all the data before upgrade in it.
		
		
		
		if (extractionReq.equals("true")) {
			try {
				TLM.accessTLM().addReport("Going to Extract files Using 7 Zip >>> ", 1);
//				System.out.println("Going to Extract files Using 7 Zip >>> ");
				SuiteUtility.accessSuiteUtility().extractFileUsing7Zip(bimPath, finalBatonFolderPath);
			} catch (Exception e) {
				TLM.accessTLM().addReport("Extraction using 7zip is failed >>> "+ e.getMessage(), 1);
			}
		} else {
			TLM.accessTLM().addReport("Extraction not required", 1);
		}

		Object output = "true";
		try {
			TLM.accessTLM().addReport("### Check if Baton Is Installed.  ### ", 1);
			output = XMLRPCLibrary.accessXMLRPCLibrary().checkBatonInstallation(10);
		} catch (Exception e) {
			TLM.accessTLM().addReport("No Baton is Installed", 1);
		}
		

		
		
		if (output.toString().equals("true")){
//			if (true){
				
		try {
			String[] pathnamesOfFinalInstallers;
			File f = new File(finalBatonFolderPath);
			pathnamesOfFinalInstallers = f.list();
			String msiPath = "";
			String premsiPath = "";
			for (String path : pathnamesOfFinalInstallers) {
				if (path.contains("Pre")) {
					premsiPath = finalBatonFolderPath + File.separator + path;
				}
				if (path.contains("Enterprise")) {
					msiPath = finalBatonFolderPath + File.separator + path;
				}
			}
			SuiteUtility.accessSuiteUtility().UnInstallation(msiPath);
			SuiteUtility.accessSuiteUtility().UnInstallation(premsiPath);

		} catch (Exception e) {
			Browser.getBrowserInstance().objTLM.addReport("[REPORT :: TestCases] : Exception Occurred in UnInstallation Process. Hence exiting the test Suite.", 1);
		}
		}
			
		try {
			String pathOfOldBatonInstallers = Configuration.accessConfiguration().getPathofOldVersionInstallers();
					
			String installerEdition = Configuration.accessConfiguration().getInstallerEdition();
			String preReqPath = "";
			String enterprisePath = "";
			
			String[] pathnames;
			File f = new File(pathOfOldBatonInstallers);
			pathnames = f.list();
			for (String path : pathnames) {
				if (path.contains("Pre")) {
					preReqPath = pathOfOldBatonInstallers + File.separator + path;
				}
				if (path.contains("Enterprise")) {
					enterprisePath = pathOfOldBatonInstallers + File.separator + path;
				}
			}
			
//			TO-DO Run batch to clean up machine
			
			String pathOfBatchFile = Configuration.accessConfiguration().getPathOfBatchFile();
			try {
				Browser.getBrowserInstance().objTLM.addReport("[REPORT :: TestCases] :Going to Run Batch file to delete all Baton entries before installing fresh Baton", 1);
	            String[] command = {"cmd.exe", "/C", "Start", pathOfBatchFile};
	            Process p =  Runtime.getRuntime().exec(command);
	            p.waitFor(120, TimeUnit.SECONDS);
	        } catch (IOException ex) {
	        }
			
			
			SuiteUtility.accessSuiteUtility().Fresh_Install(preReqPath);
			SuiteUtility.accessSuiteUtility().Fresh_Install(enterprisePath);
			Browser.getBrowserInstance().objTLM.addReport("[REPORT :: TestCases] :Baton Enterprise Installed successfully.", 1);

		} catch (Exception e) {
			Browser.getBrowserInstance().objTLM.addReport("[REPORT :: TestCases] :Exception Occurred in Installation Process. Hence exiting the test Suite." + e.getMessage(), 1);
		}


//		try {
//			Thread.sleep(240000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		Browser.getBrowserInstance().objTLM.addReport("[REPORT :: TestCases] :### Check if Baton Is Installed.  ### ", 1);
		XMLRPCLibrary.accessXMLRPCLibrary().checkBatonInstallation(10);
		try {
			TLM.accessTLM().addReport("### Uploading the Baton License....  ### ", 1);
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (Exception e) {
			TLM.accessTLM().addReport("Error occurred while uploading the license. Please check the license" + e.getMessage(), 1, "EQ", 0, 1);
		}
		try {
			Thread.sleep(60000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		try {
			TLM.accessTLM().addReport("Going To Replace Database.", 1);
			SuiteUtility.accessSuiteUtility().replaceDatabase(dbPath, drive);
			TLM.accessTLM().addReport("Database has been Replaced.", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Error occurred while uploading the license. PLease check the license" + e.getMessage(), 1, "EQ", 0, 1);
		}
		
		try {
			Thread.sleep(120000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		TLM.accessTLM().addReport("### Check if Baton Is Installed.  ### ", 1);
		Object res = XMLRPCLibrary.accessXMLRPCLibrary().checkBatonInstallation(10);
		if (output.toString().equals("false")){
			System.out.println("Exception Occurred in Installing OLD Baton. Hence stopping the regression.");
			System.exit(0) ;
		}
		
		
		try {
			Thread.sleep(240000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
