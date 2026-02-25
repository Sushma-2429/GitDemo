package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;
public class AboveRelativeLocator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.manage().window().maximize();
		WebElement name =driver.findElement(By.name("name"));
	    System.out.println(driver.findElement(with(By.tagName("label")).above(name)).getText());
	    name.sendKeys("Sushma");
	    WebElement email =driver.findElement(By.name("email"));
	    System.out.println(driver.findElement(with(By.tagName("label")).above(email)).getText());
	    email.sendKeys("sushmasri24@gmail.com");
	  WebElement dateofBirth= driver.findElement(By.cssSelector("[for='dateofBirth']"));
	  driver.findElement(with(By.tagName("input")).below(dateofBirth)).click();
	  WebElement checkbox=driver.findElement(By.xpath("//label[text()='Check me out if you Love IceCreams!']"));
	  driver.findElement(with(By.tagName("input")).toLeftOf(checkbox)).click();
	 
	  WebElement radio=driver.findElement(By.xpath("//input[@value='option1']"));
	 System.out.println( driver.findElement(with(By.tagName("label")).toRightOf(radio)).getText());
	 radio.click();
	 System.out.println( radio.isDisplayed());
	 System.out.println(radio.isEnabled());;
	}

}
