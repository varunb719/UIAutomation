package com.interra.baton.library.sustainableLib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.events.EventFiringWebDriver;
//import org.openqa.selenium.support.events.WebDriverEventListener;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.ProfilesIni;
import org.openqa.selenium.remote.DesiredCapabilities;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Browser {

	private static volatile Browser browserObj = null;
	
	private Browser(){
	    // Create TLM Object
	    this.objTLM = TLM.accessTLM();
	}
	
	public static Browser getBrowserInstance() {
		if(null == browserObj) {
			synchronized (Browser.class) {
				if(null == browserObj) {
					browserObj = new Browser();
				}
			}
		}
		return browserObj;
	}
	
	/* Set the driver information values
	 * Only TRM can set the values
	 */
	public void setBrowserFeatures(String browserName, String browserURL, Object obj) {
			this.browserName = browserName;
			this.browserURL  = browserURL;	        
	}
	
	/*
	 * Get TLM Object
	 */
	public TLM getTLMObject() {
		return this.objTLM;
	}
	
	/*
	 * Get Browser Name
	 */
	public String getBrowserName() {
		return this.browserName;
	}
	
	/*
	 * Get Orion URL
	 */
	public String getBrowserURL() {
	    return this.browserURL;
	}
	
	public String getDownloadFolderPath() {
		// +File.separator+"TPExport";
		String dirname = "Downloads" ;
		//System.out.println(System.getProperty("user.dir"));
		String path = System.getProperty("user.dir") + File.separator + dirname;
		return path;
	}
	

    public String getFullURL(String hashFragment) {
        String BatonURL = getBrowserURL();
        return BatonURL + "/" + hashFragment;
    }
    
    public void enableIncognitoMode(Boolean value) {
    	ChromeOptions options = new ChromeOptions();

    	Map<String, Object> prefs = new HashMap<>();
    	prefs.put("credentials_enable_service", false);
    	prefs.put("profile.password_manager_enabled", false);

    	options.setExperimentalOption("prefs", prefs);

    	this.driver = new ChromeDriver(options);
    }
	
	
//	 public String getDownloadFolderTPExportPath() {
//	        
//	        String userHome = System.getProperty("user.home");
//
//	        String dirname = "Downloads" + File.separator + "TP_Exports";
//
//	       
//	        String path = userHome + File.separator + dirname;
//
//	        return path;
//	    }
	/*
	 * Get WebDriver object for given browser type
	 */
	public WebDriver createDriverObject() {
		System.out.println("\nCreating WebDriver Object ...");
		
		if(this.browserName.equalsIgnoreCase("firefox")) {
	        ////////////////////////////////////////////////////
			WebDriverManager.firefoxdriver().setup();
			ProfilesIni init = new ProfilesIni();
			FirefoxProfile profile = init.getProfile("default");
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			profile.setPreference( "browser.download.dir", this.getDownloadFolderPath());
			profile.setPreference("browser.download.defaultFolder", this.getDownloadFolderPath());
			profile.setPreference("browser.download.downloadDir",this.getDownloadFolderPath());
			profile.setPreference( "browser.download.folderList", 2 );
	        profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/xml;application/binary;text/xml;application/json;application/vnd.ms-excel;application/bpd;");
			}
			this.driver =  new FirefoxDriver();
	        this.driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		}
		
		if(this.browserName.equalsIgnoreCase("chrome")){
			WebDriverManager.chromedriver().clearDriverCache().setup();
		    HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
		    chromePrefs.put("profile.default_content_settings.popups", 0);
		    
		    chromePrefs.put("credentials_enable_service", false);
		    chromePrefs.put("profile.password_manager_enabled", false);
		    chromePrefs.put("profile.password_manager_leak_detection", false); // ⭐ IMPORTANT

		    
		  //  chromePrefs.put("profile.password_manager_enabled", false);
		    chromePrefs.put("password_manager_enabled", false);
		    chromePrefs.put("disable-popup-blocking", true); // Disable all pop-up blocking
		    
//		    prefs.put("download.prompt_for_download", false);              // no "Save As"
//	        prefs.put("download.directory_upgrade", true);
//	        prefs.put("safebrowsing.enabled", true);
		    
		    String downloadPath = Paths.get(this.getDownloadFolderPath()).toAbsolutePath().toString();
		    File downloadDir = new File(downloadPath);
		    if (!downloadDir.exists()) downloadDir.mkdirs();  // Create if missing

		    System.out.println("Download path: " + downloadPath);  // Debug print
		    chromePrefs.put("download.default_directory", downloadPath);
		    chromePrefs.put("download.prompt_for_download", false); // ⭐ MOST IMPORTANT
		    chromePrefs.put("download.directory_upgrade", true);
		    chromePrefs.put("safebrowsing.enabled", true);
		    chromePrefs.put("profile.default_content_settings.popups", 0);
		    chromePrefs.put("plugins.always_open_pdf_externally", true);  // For PDFs

//		    Map<String, Object> params = new HashMap<>();
//		    params.put("behavior", "allow");
//		    params.put("downloadPath", downloadPath);
//		    ((ChromeDriver) this.getDriverInstance()).executeCdpCommand("Page.setDownloadBehavior", params);
//		    
//	        // Create ChromeOptions to set the preferences
//		    System.out.println( this.getDownloadFolderPath());
//		    chromePrefs.put("download.default_directory", this.getDownloadFolderPath());
//		    chromePrefs.put("download.prompt_for_download", false);
//		    chromePrefs.put("download.directory_upgrade", true);
//		    chromePrefs.put("safebrowsing.enabled", true); // Disable Safe Browsing to allow automatic download
		    ChromeOptions options = new ChromeOptions();
		    options.addArguments("--ignore-certificate-errors");
		    options.setExperimentalOption("prefs", chromePrefs);
		    options.addArguments("--allow-insecure-localhost");
		    options.addArguments("--force-device-scale-factor=.8");
		    options.addArguments("--allow-insecure-localhost");
		    options.addArguments("disable-infobars");
		    // Strongly recommended
		    options.addArguments("--disable-popup-blocking");
		    options.addArguments("--disable-notifications");
		    options.addArguments("--disable-save-password-bubble");
//	    	options.addArguments("--incognito");

		 // Optional: to disable extensions that may interfere
		    options.addArguments("--disable-extensions");
		    this.driver = new ChromeDriver(options);
		    this.driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		    
//		    driver.manage().timeouts().implicitlyWait(Duration.ZERO);
		}

		if(this.browserName.equalsIgnoreCase("edge")){
			WebDriverManager.edgedriver().clearDriverCache().setup();
//			EdgeOptions edgeOptions = new EdgeOptions();
     		DesiredCapabilities capabilities = new DesiredCapabilities();
     		List<String> args = Arrays.asList("guest");
     		Map<String, Object> map = new HashMap<>();
     		map.put("args", args);    		
     		capabilities.setCapability("ms:edgeOptions", map); 		
			this.driver = new EdgeDriver();
		}
		
		// chrome_headless Object
		if (this.browserName.equalsIgnoreCase("chrome_headless")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("profile.default_content_settings.popups", 0);
			prefs.put("credentials_enable_service", false);
			prefs.put("password_manager_enabled", false);
			options.setExperimentalOption("prefs", prefs);
			options.addArguments("--window-size=1920,1080");
			options.addArguments("--disable-extensions");
			options.addArguments("--proxy-server='direct://'");
			options.addArguments("--proxy-bypass-list=*");
			options.addArguments("--start-maximized");
			options.addArguments("--headless");
			options.addArguments("--disable-gpu");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--no-sandbox");
			options.addArguments("--ignore-certificate-errors");
			options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
			options.setExperimentalOption("useAutomationExtension", false);
			this.driver = new ChromeDriver(options);
			this.driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		}
		// Set url to browser and maximize it
		System.out.println("Initializing Driver with URL ...");
		this.driver.get(this.browserURL);
		this.driver.manage().window().maximize();
		SuiteUtility.driver = this.driver;
		return this.driver;
	}
	
	
	
	
	/*
	 * Get current WebDriver instance
	 */
	public WebDriver getDriverInstance() {
		return this.driver;
	}

	/*
	 * Get AutomatedBatonSuite Path
	 */
	public String getQuadPath() {
		String path = Browser.class.getClassLoader().getResource("com/interra/baton").getPath();
		return path;
	}

	/*
	 * Private Enum used in the local method : getBaseElementObjectList()
	 * elements are the type of findElement By
	 */
	private enum ElementTag {
		id, className, tagName, xpath;
	}
	
	/*
	 * Private method to be reused in the local method : getBaseElementObjectList()
	 */
	private List<WebElement> getElementList(List<WebElement> elem, int index) {
		List<WebElement> retList = null;
		if(index != -1)
			retList = new ArrayList<WebElement>(Arrays.asList(elem.get(index)));
		else
			retList = elem;
		return retList;
	}
	
	/*
	 * Get Driver object from repository path
	 */
	public List<WebElement> getBaseElementObjectList(String elemTag) {
		this.delay(1);
		String elemLogic = this.repositoryHash.get(elemTag);
		List<WebElement> elemList = null;
		String[] stepList = elemLogic.split("\\?");
		for(String step : stepList) {
			String[] tempList = step.split("=");
			String findBy = tempList[0];
			String findStr = tempList[1];
			// Remove double quotes
			findStr = findStr.substring(1, findStr.length() - 1);
			// Array Index required to get the exact element or -1 for all elements
			int arrIndex = 0;
			if(findStr.endsWith("}")) {
				Pattern pat = Pattern.compile("(.+)\\{(\\d*)\\}");
				Matcher mat = pat.matcher(findStr);
				if(mat.matches())
					findStr = mat.group(1);
					if(!mat.group(2).isEmpty())
						arrIndex = Integer.parseInt(mat.group(2));
					else
						arrIndex = -1;
			}
			// Temp variable
			List<WebElement> tempElem = null;
			
			switch(ElementTag.valueOf(findBy)) {
				// To be added cases as found further
				case id:
					if(elemList == null)
						tempElem = this.driver.findElements(By.id(findStr));
					else {
						tempElem = elemList.get(0).findElements(By.id(findStr));
						elemList.clear();
					}
					elemList = getElementList(tempElem, arrIndex);
					break;
				
				case className:
					if(elemList == null)
						tempElem = this.driver.findElements(By.className(findStr));
					else {
						tempElem = elemList.get(0).findElements(By.className(findStr));
						elemList.clear();
					}
					elemList = getElementList(tempElem, arrIndex);
					break;
					
				case tagName:
					if(elemList == null)
						tempElem = this.driver.findElements(By.tagName(findStr));
					else {
						tempElem = elemList.get(0).findElements(By.tagName(findStr));
						elemList.clear();
					}
					elemList = getElementList(tempElem, arrIndex);
					break;
					
				case xpath:
					if(elemList == null)
						tempElem = Arrays.asList(this.driver.findElement(By.xpath(findStr)));
					else {
						tempElem = Arrays.asList(elemList.get(0).findElement(By.xpath(findStr)));
						elemList.clear();
					}
					elemList = getElementList(tempElem, arrIndex);
					break;
			}
		}
		return elemList;
	}

	/*
	 * Create Repository Hash from repository.txt
	 */
	public void createRepository() {	
		String elemTag = null;
		String elemLogic = null;
		String filePath = getQuadPath() + File.separator+ "guiDataBase"+ File.separator+ "repository.txt";
		this.repositoryHash = new HashMap<String, String>();
		System.out.println("	Waiting For Static Repository Setup ...");
		//Read File Line By Line
		try {
			FileInputStream fstream = new FileInputStream(filePath);	        	        
			BufferedReader br = new BufferedReader(new InputStreamReader(fstream));
			String strLine = null;		        
			while ((strLine = br.readLine()) != null) {
				strLine = strLine.trim();
				if(strLine.equals("") || strLine.startsWith("#"))
					continue;
				Pattern pat = Pattern.compile("(.+?)( +)=>( +)(.+?)");
				Matcher mat = pat.matcher(strLine);
				if(mat.matches()) {
					elemTag = mat.group(1);
					elemLogic = mat.group(4);
				}
				else {
					System.err.println("FATAL : Could not read Repository properly ...");
					System.exit(2);
				}
				this.repositoryHash.put(elemTag, elemLogic);
			}
			br.close();
		}
		catch(IOException e) {
			System.err.println("FATAL : Exception occurred while reading Repository properly ...");
			System.exit(2);
		}
	}
	
	/*
	 * Set API Step Mark
	 */
	public void setAPIStepMark(int setAPIStepMark) {
		this.varAPIStepMark = setAPIStepMark;
	}
	
	/*
	 * Check if API Step Mark is Present or Not
	 */
	public boolean isAPIStepMarkPresent(int checkAPIStepMark) {
		if(this.varAPIStepMark == checkAPIStepMark) {
			this.varAPIStepMark = 0;
			return true;
		}
		else
			return false;
	}
	
	public void delay(int waitTime) {
		long endTime = System.currentTimeMillis() + (waitTime * 1000);
		while (System.currentTimeMillis() < endTime) {}
	}
	
	
	public void delay(double waitTime) {
		double endTime = System.currentTimeMillis() + (waitTime * 1000);
		while (System.currentTimeMillis() < endTime) {}
	}
	
	// This method is only for printing message in console, not to be used while developing test cases or in other section. 
	public void p(String msg) {
		System.out.println(msg);
	}
		
	
	// Local Variable Declaration
	public TLM objTLM;
	public String browserName;
	private String browserURL;
	private WebDriver driver;
	private HashMap<String, String> repositoryHash;
	private int varAPIStepMark = 0;

}
