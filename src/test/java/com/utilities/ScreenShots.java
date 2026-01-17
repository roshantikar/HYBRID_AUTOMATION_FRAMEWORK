package com.utilities;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import com.base.BaseClass;

public class ScreenShots extends BaseClass  {


	public static void getInstance(String name) throws Exception
	{
		//String path=System.getProperty("user.dir")+"/AllScreenShots"+name+".png";
		TakesScreenshot tsk= (TakesScreenshot) driver;
		 File source= tsk.getScreenshotAs(OutputType.FILE) ;
		 File target = new File("C:\\Users\\rosha\\Desktop\\ST AUTOMATION\\Hybrid_Framework\\src\\main\\resources\\Config.properties");
		 FileHandler.copy(source, target);
		 
	}
}
