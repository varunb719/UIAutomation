package com.interra.baton.library.apiSpecificLib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class LicenseREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public LicenseREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	/**
	 * @param userName
	 *            : user login name for Orion
	 * @param passWord
	 *            : user password for Orion
	 * @param paramExtractor
	 *            : key that is to be parsed from REST response
	 * @return
	 */
	public Object uploadLicense(String key, String licensePath, String token, String paramExtractor) {
		TLM.accessTLM().addReport("[LicenseREST] Calling uploadLicense api....", 1);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/license";
		Response response = null;
		JSONObject json = new JSONObject();
		byte[] bytes;
		try {
			bytes = Files.readAllBytes(Paths.get(licensePath));
			json.put("action", key);
			json.put("content", new String(bytes, "ISO-8859-1"));
			response = RestCall.accessRestCall().doPost(this.urlToRead, json, token);
			Browser.getBrowserInstance().delay(20);
			boolean licenseUploaded = false;
			while (!licenseUploaded) {
				if (this.checkLicenseUpload(token)) {
					licenseUploaded = true;
					System.out.println("License uploaded successfully!");
				} else {
					System.out.println("License not uploaded yet. Waiting...");
					try {
						TimeUnit.SECONDS.sleep(5); // Wait for 5 seconds before
													// checking again
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		} catch (Exception e) {
			System.out.println("License Upload = " + e.getMessage());
			e.printStackTrace();
		}
		return response;
	}

	public boolean checkLicenseUpload(String token) throws UnsupportedEncodingException {
		TLM.accessTLM().addReport("[LicenseREST] Calling checkLicenseUpload api....", 1);
		Response response = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/license";
		response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		ArrayList<Object> value1 = new ArrayList<Object>();
		Object responseBody = response.getBody().as(Object.class);
		ParseObject.getJSONData(responseBody, "upload_status", value1);
		System.out.println(value1.get(0));
		return value1.get(0).equals("completed");
	}

	public Response responseExportSystemInformation(String token) {
		TLM.accessTLM().addReport("[LicenseREST] Calling responseExportSystemInformation api....", 1);
		Response response = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/license/systeminfo";
		try {
			response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return response;
	}

	@SuppressWarnings("resource")
	public String getInstallationDirectory(String token) {
		TLM.accessTLM().addReport("[LicenseREST] Calling getInstallationDirectory api....", 1);
		BufferedReader reader;
		try {
			reader = new BufferedReader(new FileReader("installationInfo.txt"));
			String line = reader.readLine();
			while (line != null) {
				line = reader.readLine();
				if (line.contains("install_dir")) {
					String[] lineArr = line.split("=");
					//return lineArr[1].trim() + File.separator + "Baton";
					String fullPath = lineArr[1].trim();  // "C:\Baton\api_server"

					String[] pathParts = fullPath.split("\\\\");
					String result = pathParts[0] + "\\" + pathParts[1];

					return result;				}
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("resource")
	public String getHostMachineName(String token) {
		TLM.accessTLM().addReport("[LicenseREST] Calling getHostMachineName api....", 1);
		BufferedReader reader;
		try {
			reader = new BufferedReader(new FileReader("installationInfo.txt"));
			String line = reader.readLine();
			while (line != null) {
				line = reader.readLine();
				if (line.contains("host_machine_name")) {
					String[] lineArr = line.split("=");
					String[] lineArr1 = lineArr[1].split("\\(");
					return lineArr1[0].trim() ;
				}
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("resource")
	public ArrayList<String> getAllRegisterCheckers(String token) {
	    ArrayList<String> checkerArr = new ArrayList<>();

	    try (BufferedReader reader = new BufferedReader(new FileReader("installationInfo.txt"))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            line = line.strip();
	            if (line.startsWith("[") && line.endsWith("]") && line.contains("@9000")) {
	                // Remove [ and ]
	                line = line.substring(1, line.length() - 1);
	                // Split on @9000
	                String[] parts = line.split("@9000");
	                checkerArr.add(parts[0]);
	            }
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    return checkerArr;
	}
}