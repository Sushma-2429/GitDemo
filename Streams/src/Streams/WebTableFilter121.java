package Streams;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WebTableFilter121 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys("Rice");
		 List<WebElement> veggies=driver.findElements(By.xpath("//tr/td[1]"));
		
	//	List<WebElement> tableElements=driver.findElements(By.xpath("//tr/td[1]"));
	/**   for(int i=0;i<tableElements.size();i++)
        System.out.println(tableElements.get(i).getText());**/
		
		List<WebElement> filteredveggies=veggies.stream().filter(s->s.getText().contains("Rice"))
				.collect(Collectors.toList());
		System.out.println(filteredveggies);
		
		Assert.assertEquals(veggies.size(),filteredveggies.size());
	}

}
