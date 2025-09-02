package Pages;

import java.time.Duration;

import org.assertj.core.api.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

ChromeDriver driver;
	
	public HomePage(ChromeDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	private String url="https://flipkart.com";
	
	@FindBy(xpath="//a[@title='Login']")
	WebElement loginbtn;
	
	@FindBy(name="q")
	WebElement searchBox;
	
	public void navigateWebsite() {
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		Assert.assertTrue(driver.getCurrentUrl().contains(url));
	}
	public void clickLogin() {
		loginbtn.click();
	}
	
	public void searchMobile() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		searchBox.sendKeys("Mobiles");
		searchBox.sendKeys(Keys.ENTER);
		
	}
	
	
}
