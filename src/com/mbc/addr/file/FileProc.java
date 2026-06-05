package com.mbc.addr.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class FileProc {

	private File file;
	
	public FileProc(String filename) {
		file = new File("C:/tmp/" + filename + ".txt");
		
		try {
			if(file.createNewFile()) {
				System.out.println("파일 생성 성공");
			}
		} catch (IOException e) {			
			e.printStackTrace();
		}
	}
	
	// 데이터 저장
	public void save(String[] arr) {	
		try {
			PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)));
		
			for (String str : arr) {
				pw.println(str);
			}
			pw.close();
		
		} catch (IOException e) {			
			e.printStackTrace();
		}		
	}
	
	// 데이터 불러오기
	public String[] load() {
		
		List<String> strlist = new ArrayList<String>();				
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			
			String str = "";			
			while((str = br.readLine()) != null) {
				strlist.add(str);
			}			
			br.close();			
			
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		} catch (IOException e) {			
			e.printStackTrace();
		}
		
		String array[] = new String[strlist.size()];
		for (int i = 0; i < strlist.size(); i++) {
			array[i] = strlist.get(i);
		}
		
		return array;
	}
}








