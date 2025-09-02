package Pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;


public class ResultsPage {

ChromeDriver driver;
	
	public ResultsPage(ChromeDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[@title='Apple']")
	WebElement checkBox;
	
	@FindBy(xpath="//div[text()='Price -- Low to High']")
	WebElement sortPrice;
	
	@FindBy(css=".cPHDOP.col-12-12")
	List<WebElement> res;
	
	public void applyFilter() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		checkBox.click();
		sortPrice.click();
	}
	public void clickProd(String title) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("._75nlfW")));
		WebElement pr=res.stream().filter(prod->prod.findElement(By.cssSelector(".KzDlHZ")).getText().equalsIgnoreCase(title))
				.findFirst().orElse(null);
		
		pr.click();
	}
	
	public void windowNavigate() {
		String originalWindow = driver.getWindowHandle();
		
		// Wait for the new tab to open
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		
		// Switch to the new tab
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
		    if (!handle.equals(originalWindow)) {
		        driver.switchTo().window(handle);
		        break;
		    }
		}
		
	}
	
	
	
	
	

	
	
	
}
