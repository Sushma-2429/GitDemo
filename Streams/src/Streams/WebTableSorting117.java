package Streams;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableSorting117 {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		//click on column
	driver.findElement(By.xpath("//tr/th[1]")).click();
		//capture all the  WebElements into list)
		List<WebElement> names=driver.findElements(By.xpath("//tr/td[1]"));
		for (int i=0;i<names.size();i++)
			System.out.println(names.get(i).getText());
		System.out.println ("--------------");
		List<String> originallist=names.stream().map(s->s.getText()).collect(Collectors.toList());
		System.out.println(originallist );
		List<String> sortedList=originallist.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedList);
		
		List<String> price;
		do {
			List<WebElement> newnames=driver.findElements(By.xpath("//tr/td[1]"));
		price=newnames.stream().filter(s->s.getText().contains("Strawberry")). 
		map(s->getPrice(s)).collect(Collectors.toList());
        price.forEach(a->System.out.println(a));
        if(price.size()<1)
        {
        	driver.findElement(By.cssSelector("[aria-label='Next']")).click();
	}}while(price.size()<1);
		
	}

	private static String  getPrice(WebElement s) {
		// TODO Auto-generated method stub
		String priceofBeans=s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return priceofBeans;
	}

}
