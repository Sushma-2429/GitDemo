package RelativeLocators;

import java.awt.Window;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.*;
import org.apache.commons.io.FileUtils;


import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;

public class InvokingMultipleWindows_Tabs {



	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.manage().window().maximize();
		driver.switchTo().newWindow(WindowType.TAB);
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		String ParentWindow=it.next();
		String ChildWindow=it.next();
		driver.switchTo().window(ChildWindow);
		//WebDriver
		driver.get("https://rahulshettyacademy.com/");
		List<WebElement> url=driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p/']"));
		for(int i=0;i<url.size();i++)
		{
			System.out.println(url.get(i).getText());
		}
		String urlText=url.get(3).getText();
		System.out.println(urlText);
		driver.switchTo().window(ParentWindow);
		WebElement name=driver.findElement(By.name("name"));
		name.sendKeys(urlText);
		File file=name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("logo.png"));
		//get Height and Width
	  System.out.println(  name.getRect().getDimension().getHeight());
	   System.out.println( name.getRect().getDimension().getWidth());
	}

}
