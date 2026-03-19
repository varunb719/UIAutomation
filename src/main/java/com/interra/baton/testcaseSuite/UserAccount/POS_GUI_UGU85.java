package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU85 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

		/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify Icons for Smart Folder, Watch Folder and Virtual Smart Folder for Resource ownership page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU85,POS_GUI_UGU86");
		attributeMap.put("SVN_REVISION","BTN-33725");
	}

	public POS_GUI_UGU85(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {	
		Browser.getBrowserInstance().delay(3);
		//Navigator.navigateTo("Users");
		Navigator.navigateTo("Resource Ownership");		
		Browser.getBrowserInstance().delay(5);
		try {
			int SF = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Smart Folders");	
 			SuiteUtility.accessSuiteUtility().CheckDivTextExist("There are no Smart Folders added to Baton yet.");
			TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership SF Showing.",1,"EQ",1,SF );
		}catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Smart Folder Folder Showing.",1,"EQ",1,0 );
		}
		try {
			int VSF = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Virtual Smart Folders");
			SuiteUtility.accessSuiteUtility().CheckDivTextExist("There are no Virtual Smart Folders added to Baton yet.");
			TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Virtual SF Showing.",1,"EQ",1,VSF );
		}catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Virtual Smart Folder Folder Showing.",1,"EQ",1,0 );
		}
//		try {
//			int WF = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Watch Folders");
//			SuiteUtility.accessSuiteUtility().CheckDivTextExist("There are no Watch Folders added to Baton yet.");			
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Watch Folder Showing.",1,"EQ",1,WF );			
//		}catch(Exception e) {
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Watch Folder Folder Showing.",1,"EQ",1,0 );
//		}
		
		
		Accounts.accessAccounts().createUserInGroup("user1" , "admin_rights");
		Accounts.accessAccounts().createUserInGroup("user2" , "admin_rights");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
//		/**
//		 * Register Smart Folder
//		 *
//		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);	
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);		
		String [] account = {"user1"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		
		//Navigator.navigateTo("Users");
		Navigator.navigateTo("Resource Ownership");
		Browser.getBrowserInstance().delay(4);
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Smart Folders");	
		
		Browser.getBrowserInstance().delay(4);
		
		int ret = Accounts.accessAccounts().ClickonLeftBar("SfRow", "SmartFolderBtn");
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU92] :  SF Clicked.", 1, "EQ",
				ret, 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		System.out.println(path);
		WebElement ResourceOwnerSF = SuiteUtility.accessSuiteUtility().getTDWithtext("watch_2");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerSF!=null)?1:0 );
		
//		WebUtility.accessWebUtility().clickElement(
//				SuiteUtility.accessSuiteUtility().getDivElement("edit"));
		
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		//String xpath1= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
	//	WebElement t1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1));
	//	AccountsOR.getDisplayedElement("OWNER_COLUMN").click();
		//AccountsOR.getDisplayedElement("OWNER_LIST").click();
		
	//	WebUtility.accessWebUtility().clickElement(t1);
	//	String xpath2 = "//tr[@data-dojo-attach-point='focusNode']//td[2]";
	//	List<WebElement> t2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath2));
		//SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("user2");
//		String xpath2= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
//		WebElement t2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath2));
//		WebUtility.accessWebUtility().clickElement(t2);
//		
//		String xpath3= "//td[@data-dojo-attach-point='containerNode,textDirNode']";		
//		List<WebElement> t3 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath3));
//		Browser.getBrowserInstance().delay(2);
		
		String xpath1= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
		WebElement t1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1));
		WebUtility.accessWebUtility().clickElement(t1);
		String xpath2 = "//tr[@data-dojo-attach-point='focusNode']//td[2]";
		List<WebElement> t2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath2));
		Browser.getBrowserInstance().delay(2);
		
		String UserInResource = "" ;
		for (WebElement objSpan : t2) {
			System.out.println("Element "+ objSpan.getText());
			UserInResource = UserInResource + objSpan.getText()+",";
					
		}
		
	//	SuiteUtility.accessSuiteUtility().getDivElement("discard").click();
		WebUtility.accessWebUtility().selectFormButton(null, "Discard");
		
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("Users");	
		//UserInResource = "admin,user2 *";
		
		System.out.println(" Final list of User"  + UserInResource );
		String[] UserInResource1 = UserInResource.split(",");
		for (int i = 0 ; i< UserInResource1.length; i++) {
			if(UserInResource1.equals("null")) continue;
			Browser.getBrowserInstance().delay(3);
			if(UserInResource1[i].equals("user2")) {
				UserInResource1[i] = "user2 *";
			}
					
			WebElement e = Accounts.accessAccounts().getRoles(UserInResource1[i],2);
			if(e.getText().contains("System Administrator") && e.getText().contains("Test Plans Manager") 
					&& e.getText().contains("Baton Viewer") && e.getText().contains("User")) {
				System.out.println("Checked");
				TLM.accessTLM().addReport("[REPORT | Testcase] : All the Smart Folders will be shown irrespective of whether their user is deleted or not. "
						+ "Only users with 'Admin' role will be visible in the dropdown.",1);
			}
			else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : All the Smart Folders will be shown irrespective of whether their user is deleted or not. "
						+ "Only users with 'Admin' role will be visible in the dropdown.",0);
			}
			
		}
		
				
	}
		
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU85.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
			
		String [] account = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Delete smart Folder",1,"EQ",1,0 );
		}
		
		
     }
}
