package Pages;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;
import org.assertj.core.api.Assert;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class LoginPF {

	ChromeDriver driver;
	
	public LoginPF(ChromeDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	
	@FindBy(xpath="//input[@type='text' and @class='r4vIwl BV+Dqf']")
	WebElement enterNumber;
	
	@FindBy(xpath="//button[contains(@class,'twnTnD')]")
	WebElement getOTPbtn;
	
	@FindBy(xpath="//input[contains(@class,'r4vIwl IX3CMV')]")
	List<WebElement> enterOTP;
	
	
	
	public void Inputs(String phoneNumber) throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		enterNumber.sendKeys(phoneNumber);
		
		getOTPbtn.click();
		
		for(WebElement otp:enterOTP) {
		otp.click();
		Thread.sleep(3000);
		}
	}
	
	
	
}
