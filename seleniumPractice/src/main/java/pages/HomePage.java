package pages;

import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;



public class HomePage {
	WebDriver driver;
	By appLogo=By.className("app_logo");
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public String getPageTitle() {
		return driver.findElement(By.className("app_logo")).getText();
	}
	public List<String> getProductNames() {

		List<WebElement> products=driver.findElements(By.className("inventory_item_name"));
		List<String> names=new ArrayList<>();
		for(WebElement product:products) {
			names.add(product.getText());
		}
		return names;
	}
	public int getTotalproduct() {
		List<WebElement> products=driver.findElements(By.className("inventory_item_name"));
		return products.size();
	}
	
	public List<String> getProductPrices(){
		List<WebElement> priceList=driver.findElements(By.className("inventory_item_price"));
		List<String>prices =new ArrayList<>();
		for(WebElement price:priceList) {
			prices.add(price.getText());
		}
		return prices;
	}
	public void getproductAndPrices(){
		List<String> names=getProductNames();
		List<String> prices=getProductPrices();
		for(int i=0;i<names.size();i++) {
			System.out.println(names.get(i)+" - "+prices.get(i));
			
		}
	}
	public void addBackpackToCart() {
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		driver.findElement(By.name("add-to-cart-sauce-labs-bike-light")).click();
	}
	public String getCartCount() {
		return driver.findElement(By.className("shopping_cart_badge")).getText();
	}
 public void openCart() {
	 driver.findElement(By.className("shopping_cart_link")).click();
 }
 
	

}
