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

public class POS_GUI_UGU87 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

		/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify columns and values present on Resource ownership virtual smart folder page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU87");
		attributeMap.put("SVN_REVISION","BTN-33725");
	}

	public POS_GUI_UGU87(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for SF_F_055 ..... ",

				1);
		
//		Navigator.navigateTo("Users");
//		
//		Navigator.navigateTo("Resource Ownership");
				
		Accounts.accessAccounts().createUserInGroup("user1" , "admin_rights");
		Accounts.accessAccounts().createUserInGroup("user2" , "admin_rights");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);

		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_55"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		SmartFolder.accessSmartFolder().openVirtualSmartFolder("Virtual_SF_55");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);		
		String [] account = {"user1"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(8);
		
	//	Navigator.navigateTo("Users");
		Navigator.navigateTo("Resource Ownership");
		Browser.getBrowserInstance().delay(4);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Virtual Smart Folders");	
	//	WebElement ResourceOwnerShip_VSF = AccountsOR.getDisplayedElement("ResourceOwnerShip_VSF");
		
		Browser.getBrowserInstance().delay(4);
		
		int ret = Accounts.accessAccounts().ClickonLeftBar("VSfRow", "VirtualFolderBtn");
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU92] :  VSF Clicked.", 1, "EQ",
				ret, 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		WebElement ResourceOwnerSF = SuiteUtility.accessSuiteUtility().getTDWithtext("Virtual_SF_55");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Virtual Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerSF!=null)?1:0 );
		

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		Browser.getBrowserInstance().delay(5);
//		WebElement ResourceOwnerVSF = SuiteUtility.accessSuiteUtility().getTDWithtext("Virtual_SF_55");
//		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerVSF!=null)?1:0 );
//		
////		WebUtility.accessWebUtility().clickElement(
////				SuiteUtility.accessSuiteUtility().getDivElement("edit"));
//		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		String xpath1= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
		WebElement t1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1));
		WebUtility.accessWebUtility().clickElement(t1);
		String xpath2 = "//tr[@data-dojo-attach-point='focusNode']//td[2]";
		List<WebElement> t2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath2));
		String UserInResource = "" ;
		for (WebElement objSpan : t2) {
			System.out.println("Element "+ objSpan.getText());
			UserInResource = UserInResource + objSpan.getText()+",";
					
		}
		//SuiteUtility.accessSuiteUtility().getDivElement("discard").click();
		WebUtility.accessWebUtility().selectFormButton(null, "Discard");
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("Users");	
		System.out.println(" Final list of User"  + UserInResource );
		String[] UserInResource1 = UserInResource.split(",");
		for (int i = 0 ; i< UserInResource1.length; i++) {
			if(UserInResource1.equals("null")) continue;
			if(UserInResource1[i].equals("user2")) {
				UserInResource1[i] = "user2 *";
			}
			Browser.getBrowserInstance().delay(3);
					
			WebElement e = Accounts.accessAccounts().getRoles(UserInResource1[i],2);
			if(e.getText().contains("System Administrator") && e.getText().contains("Test Plans Manager") 
					&& e.getText().contains("Baton Viewer") && e.getText().contains("User")) {
				System.out.println("Checked");
				TLM.accessTLM().addReport("[REPORT | Testcase] : All the virtual Smart Folders will be shown irrespective of whether their user is deleted or not."
						+ " Only users with Admin role will be visible in the dropdown",1);
			}
			else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : All the virtual Smart Folders will be shown irrespective of whether their user is deleted or not. "
						+ "Only users with 'Admin' role will be visible in the dropdown",0);
			}
			
		}			
	}		
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU87.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
			
		String [] account = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		
		try{
			Navigator.navigateTo("Virtual Smart Folders");

			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_55");
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Delete Virtual smart Folder",1,"EQ",1,0 );
		}
		
		
     }
}
