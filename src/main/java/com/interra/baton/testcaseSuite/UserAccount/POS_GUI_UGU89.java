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

public class POS_GUI_UGU89 {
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
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU89");
		attributeMap.put("SVN_REVISION","BTN-33725");
	}

	public POS_GUI_UGU89(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {		
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU89 ..... ",

				1);
		
		/*
		 * 1.)Install Baton 7.5 
		 * 2.)register some smart folders, virtual smart folders and watch folders 
		 * 3.)Move to setup>accounts>resource ownership page 
		 * 4.) Verify that only users with 'Admin' role are visible in the dropdown to change ownership
		 * 
		 */
		
		
		Accounts.accessAccounts().createUserInGroup("user2", "admin_rights");
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_55"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);		
//		SmartFolder.accessSmartFolder().openVirtualSmartFolder("Virtual_SF_55");
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		TreeMap<String, String[]> SFmap= new TreeMap<String, String[]>();
		SFmap.put("Path",new String[]{path});
		SFmap.put("Name:",new String[]{ "SmartFolderAutomation"});	
		SmartFolder.accessSmartFolder().registerSmartFolder(SFmap);	
		
		Navigator.navigateTo("Users");
		Navigator.navigateTo("Resource Ownership");
		Browser.getBrowserInstance().delay(4);
		
		
		int ret = Accounts.accessAccounts().ClickonLeftBar("VSfRow", "VirtualFolderBtn");
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU92] :  VSF Clicked.", 1, "EQ",
				ret, 1);
	//	WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		WebElement ResourceOwnerVSF = SuiteUtility.accessSuiteUtility().getTDWithtext("Virtual_SF_55");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Virtual Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerVSF!=null)?1:0 );
		
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Virtual Smart Folders");	
//		WebElement ResourceOwnerVSF = SuiteUtility.accessSuiteUtility().getTDWithtext("Virtual_SF_55");
//		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Virtual Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerVSF!=null)?1:0 );
//		//WebUtility.accessWebUtility().clickElement(
			//	SuiteUtility.accessSuiteUtility().getDivElement("edit"));
	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
//		String xpath1= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
//		WebElement t1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1));
//		WebUtility.accessWebUtility().clickElement(t1);
//		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("user2");
		
		
		Browser.getBrowserInstance().delay(4);
				
		ret = Accounts.accessAccounts().ClickonLeftBar("SfRow", "SmartFolderBtn");
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU92] :  SF Clicked.", 1, "EQ",
				ret, 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		WebElement ResourceOwnerSF = SuiteUtility.accessSuiteUtility().getTDWithtext("BatonDump\\WatchDump\\watch_2");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerSF!=null)?1:0 );
		
	//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Smart Folders");	
//		WebElement ResourceOwnerSF = SuiteUtility.accessSuiteUtility().getTDWithtext("BatonDump\\WatchDump\\watch_2");
//		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerSF!=null)?1:0 );
	//	WebUtility.accessWebUtility().clickElement(
		//		SuiteUtility.accessSuiteUtility().getDivElement("edit"));
		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		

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
			if(UserInResource1[i].equals("admin")) {
				UserInResource1[i] = "admin *";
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
	

//		String xpath2 = "//tr[@data-dojo-attach-point='focusNode']//td[2]";
//		List<WebElement> t2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath2));
//	
//		String UserInResource = "" ;
//		for (WebElement objSpan : t2) {
//			System.out.println("Element "+ objSpan.getText());
//			UserInResource = UserInResource + objSpan.getText()+",";
//					
//		}
//		
//		System.out.println("Total useer == "  + UserInResource);
//	//	SuiteUtility.accessSuiteUtility().getDivElement("discard").click();
//		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Discard");
//		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Discard");
//		Browser.getBrowserInstance().delay(4);
//		Navigator.navigateTo("Users");	
//	//	UserInResource = "admin,user2 *";
//		
//		System.out.println(" Final list of User"  + UserInResource );
//		String[] UserInResource1 = UserInResource.split(",");
//		for (int i = 0 ; i< UserInResource1.length; i++) {
//			if(UserInResource1.equals("null")) continue;
//			Browser.getBrowserInstance().delay(3);
//			if(UserInResource1[i].equals("user")) {
//				UserInResource1[i] = "user *";
//			}
//					
//			WebElement e = Accounts.accessAccounts().getRoles(UserInResource1[i],2);
//			if(e.getText().contains("System Administrator") && e.getText().contains("Test Plans Manager") 
//					&& e.getText().contains("Baton Viewer") && e.getText().contains("User")) {
//				System.out.println("Checked");
//				TLM.accessTLM().addReport("[REPORT | Testcase | POS_GUI_UGU89 ] : users with 'Admin' role should only be visible in the dropdown to change ownership",1);
//			}
//			else {
//				TLM.accessTLM().addReport("[REPORT | Testcase | POS_GUI_UGU89 ] :users with 'Admin' role should only be visible in the dropdown to change ownership.",0);
//			}
//			
//		}
//		
				
	}
		
	

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU89.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
			
		String [] account = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		try{
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_55");
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Delete Virtual smart Folder",1,"EQ",1,0 );
		}
		
		
     }
}
