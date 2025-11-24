package tastkode;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Kode {
	WebDriver driver;
	
	@BeforeClass
	public void browser() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Pradeep\\Desktop\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 driver =new ChromeDriver();
		 driver.get("https://www.letskodeit.com/practice");
		 driver.manage().window().maximize();
		 
	}
	@Test(priority=1)
	public void emlt() {
		String title=driver.getTitle();
		System.out.println(title);
		WebElement abc=driver.findElement(By.id("name"));
		abc.sendKeys("sandra");
		String names=abc.getAttribute("value");
		Assert.assertEquals(names, "sandra");
		driver.findElement(By.cssSelector("#alertbtn")).click();
		Alert simplealert=driver.switchTo().alert();
		simplealert.accept();
	}
	@Test(priority=2)
	public void check() {
		WebElement checkbox=driver.findElement(By.id("bmwcheck"));
		checkbox.click();
		boolean isSelected=checkbox.isSelected();
		System.out.println("element is selected"+isSelected);
		
		WebElement checkbox2=driver.findElement(By.id("benzcheck"));
		checkbox2.click();
		boolean isSelecteds=checkbox.isSelected();
		System.out.println("element is selected"+isSelecteds);
		WebElement checkbox3=driver.findElement(By.id("hondacheck"));
		checkbox3.click();
		boolean isSelectedso=checkbox.isSelected();
		System.out.println("element is selected"+isSelectedso);
		
	}
	@Test(priority=3)
	public void radiowork() {
		WebElement radio1=driver.findElement(By.id("bmwradio"));
		radio1.click();
		boolean isSelected=radio1.isSelected();
		System.out.println("radio1"+isSelected);
		
		WebElement radio2=driver.findElement(By.id("benzradio"));
		radio2.click();
		boolean isSelected2=radio2.isSelected();
		System.out.println("radio2"+isSelected2);
		
		WebElement radio4=driver.findElement(By.id("bmwradio"));
		radio4.click();
		boolean isSelected3=radio1.isSelected();
		System.out.println("radio4"+isSelected3);
		Select drop=new Select(driver.findElement(By.id("carselect")));
		drop.selectByVisibleText("BMW");
		Select drop2=new Select(driver.findElement(By.id("carselect")));
		drop2.selectByVisibleText("Benz");
		Select drop3=new Select(driver.findElement(By.id("carselect")));
		drop3.selectByVisibleText("Honda");
		
		
	}
	
	@Test(priority=4)
	public void hoverbutton() {
		WebElement hoverBtn=driver.findElement(By.id("mousehover"));
		Actions actions=new Actions(driver);
		actions.moveToElement(hoverBtn).perform();
		
	}

@Test(priority = 5)
public void alert() {
    WebElement abc = driver.findElement(By.id("name"));
    abc.sendKeys("sandra");
    String names = abc.getAttribute("value");
    Assert.assertEquals(names, "sandra");
    driver.findElement(By.cssSelector("#alertbtn")).click();
    WebDriverWait wait = new WebDriverWait(driver, 10);
    wait.until(ExpectedConditions.alertIsPresent());
    Alert simplealert = driver.switchTo().alert();
    String alerttext = simplealert.getText();
    System.out.println("alert text is " + alerttext);
    Assert.assertTrue(alerttext.contains(names));
    simplealert.accept();
}

	
	

}
