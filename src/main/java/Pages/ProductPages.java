package Pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPages {

	ChromeDriver driver;
	
	public ProductPages(ChromeDriver driver){
		this.driver = driver;
        PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".QqFHMw.vslbG+._3Yl67G._7Pd1Fp")
	WebElement prod;
	
	public void buyNow() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		prod.click();
	}
}
