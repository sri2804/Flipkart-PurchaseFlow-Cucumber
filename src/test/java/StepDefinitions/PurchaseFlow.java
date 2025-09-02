package StepDefinitions;

import org.openqa.selenium.chrome.ChromeDriver;

import Pages.HomePage;
import Pages.LoginPF;
import Pages.ProductPages;
import Pages.ResultsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PurchaseFlow {
ChromeDriver driver=new ChromeDriver();
LoginPF login=new LoginPF(driver);
HomePage home=new HomePage(driver);
ProductPages prod=new ProductPages(driver);
ResultsPage res=new ResultsPage(driver);

@Given("user is in the website")
public void user_is_in_the_website() {
    home.navigateWebsite();
}

@And("hits login button")
public void hits_login_button() {
    home.clickLogin();
}

@When("user provides mobile number and hits request otp button")
public void user_provides_mobile_number() throws InterruptedException {
   login.Inputs("7904348774");
}

@When("user searches for mobile in the search box and hits enter")
public void user_searches_for_mobile_in_the_search_box() {
	 home.searchMobile();

}

@When("user apply filters for brand Apple and vivo and sort products from low to high price")
public void Applyfilters() {
    res.applyFilter();
}

@When("clicked on the desired mobile phone")
public void clicked_on_the_desired_mobile_phone() {
    res.clickProd("Apple iPhone 16e (White, 128 GB)");
}

@Then("navigated to the page")
public void navigated_to_the_page() {
    res.windowNavigate();
}

@Then("clicked on the Buy now")
public void clicked_on_the_buy_now() {
    prod.buyNow();
}



}
