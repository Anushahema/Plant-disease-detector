package com.emp.ex;

import org.opencv.imgproc.Imgproc;
public class MatchingDemo {
    public static void main(String[] args) {
    	 //System.loadLibrary("opencv3");
    	String str="new.png",
    			sr2="new2.png",
    			str3="new3";
        new Newrun().run(str,sr2,str3, Imgproc.TM_CCOEFF);
    }
}


	  
	
