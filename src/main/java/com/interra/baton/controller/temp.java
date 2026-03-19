package com.interra.baton.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;

public class temp {

	public static void main(String[] args) {
		String Path = temp.class.getResource("").getPath();
		System.out.println(Path);
		
		ProcessBuilder builder = new ProcessBuilder("python", Path+File.separator+"udplistner.py");
		builder.redirectErrorStream(true);
		Process process;
		try {
		process = builder.start();
		InputStream is = process.getInputStream();
		BufferedReader reader = new BufferedReader(new InputStreamReader(is));
		String line = null;
		String pid = "";
		while ((line = reader.readLine()) != null) {
			
//		   line = line.split(" ")[line.split(" ").length-1];
		   System.out.println(line);
		   pid = line;
		}
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
