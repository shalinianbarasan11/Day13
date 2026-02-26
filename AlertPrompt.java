//Handle the normal alert and prompt alert in this page.
package seleniumpractice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPrompt {
	public static void main(String[] args) throws InterruptedException {
		WebDriver pophandle = new ChromeDriver();
		pophandle.manage().window().maximize();
		pophandle.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		pophandle.findElement(By.cssSelector("button[onclick='showAlert()']")).click();
		Thread.sleep(3000);
		pophandle.switchTo().alert().accept();
		
		Thread.sleep(3000);
		pophandle.findElement(By.cssSelector("button[onclick='myPromp()']")).click();
		
		Thread.sleep(3000);
		Alert act = pophandle.switchTo().alert();
		act.sendKeys("Shalini");
		Thread.sleep(3000);
		act.accept();
		
		
		
	}
}
