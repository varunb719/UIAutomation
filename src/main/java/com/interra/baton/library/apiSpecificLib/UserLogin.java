package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;

import javax.swing.JTextField;

import org.json.JSONObject;

import com.interra.baton.controller.SingleRun;
import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class UserLogin {

	private Browser objBrowser = null;
	private String urlToRead = null;

	public UserLogin() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	/**
	 * @param userName       : user login name for Orion
	 * @param passWord       : user password for Orion
	 * @param paramExtractor : key that is to be parsed from REST response
	 * @return
	 */
	public Object userLogin(String userName, String passWord, String paramExtractor) {
		TLM.accessTLM().addReport("[ UserLogin ] Calling userLogin api...", 1);
		Response resp = null;
		JTextField URLFrom_Master = master.textField;
		String common_URL = null;
		try {
			common_URL = URLFrom_Master.getText();
		} catch (Exception e) {
			common_URL = SingleRun.url;
		}
		this.urlToRead = common_URL+"/api/v1/token";
		JSONObject userJson = new org.json.JSONObject();
		userJson.put("username", userName);
		userJson.put("password", passWord);
		resp = RestCall.accessRestCall().doPost(this.urlToRead, userJson, "");
		if (resp == null) {
			return null;
		}
		if (paramExtractor.equals("")) {
			return resp;
		}
		String res = resp.getBody().asString();
		return ParseObject.getKeyValueFromJson(res,"access");
	}

	// retrieved the error code
	public Double getErrorCode(String userName, String passWord, String paramExtractor) {
		TLM.accessTLM().addReport("[ UserLogin ] Calling userLogin api...", 1);
		@SuppressWarnings("unchecked")
		ArrayList<Double> resp = (ArrayList<Double>) userLogin(userName, passWord, paramExtractor);
		return resp.get(0);
	}

}