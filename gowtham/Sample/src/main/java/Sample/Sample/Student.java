package Sample.Sample;

import java.awt.AWTException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Student {

	@SuppressWarnings("unlikely-arg-type")
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		String title = driver.getTitle();
		System.out.println(title);

		// search I Phone 16 pro max and add into the card
		WebElement Textbox = driver.findElement(By.xpath("(//input[@type ='text'])"));
		Textbox.sendKeys("i phone 16 pro max");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		Thread.sleep(3000);
		WebElement phone = driver
				.findElement(By.xpath("//div[contains(text() , 'Apple iPhone 16 Pro Max (Black Titanium, 256 GB)')]"));
		String iPhonetext = phone.getText();
		phone.click();
		String Pwid = driver.getWindowHandle();
		Set<String> allwindowId = driver.getWindowHandles();
		for (String eachId : allwindowId) {
			if (!Pwid.equals(allwindowId)) {
				driver.switchTo().window(eachId);
			}
		}

		// Get the i phone price and validate the total price amount in the card page
		WebElement iPhonePrice = driver.findElement(By.xpath("//div[@class = 'Nx9bqj CxhGGd']"));
		String iAmount = iPhonePrice.getText();
		System.out.println(iAmount);
		driver.findElement(By.xpath("//*[contains(text() , 'Add to cart')]")).click();
		driver.switchTo().window(Pwid);

		// Search one more mobile like "nothing phone 3a pro" and get the amount and add
		// into the card

		WebElement Textbox1 = driver.findElement(By.xpath("//input[@name ='q']"));
		Textbox1.click();
		Thread.sleep(3000);
		Textbox1.clear();

		Textbox1.sendKeys("nothing phone 3a pro");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath(
				"//div[contains(text(), 'Nothing Phone (3a) Pro (Grey, 256 GB)')]/following-sibling::div/child::ul/child::li[contains(text(), '12 GB RAM | 256 GB ROM')]"))
				.click();
		// navigate to the child window and add the mobile in the card
		Set<String> allwindowId1 = driver.getWindowHandles();
		for (String eachId1 : allwindowId1) {
			if (!Pwid.equals(allwindowId1)) {
				driver.switchTo().window(eachId1);
			}
		}
		WebElement nothingPhonePrice = driver.findElement(By.xpath("//div[@class= 'Nx9bqj CxhGGd']"));
		String nothingprice = nothingPhonePrice.getText();
		System.out.println(nothingprice);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[contains(text() , 'Add to cart')]")).click();

		// Validate the Total amount price
		// Step 1: Remove the ₹ and commas
		int iPhoneAmount = Integer.parseInt(iAmount.replaceAll("[₹,]", ""));
		int nothingAmount = Integer.parseInt(nothingprice.replaceAll("[₹,]", ""));

		// add the values
		int total = iPhoneAmount + nothingAmount;
		// format as Indian currency
		// NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en",
		// "IN"));
		NumberFormat formatter = NumberFormat.getCurrencyInstance();
		String totalAmount = formatter.format(total);
		// String Amount = totalAmount.replaceAll("[.00]", "");
		System.out.println("Flipkart total amount" + ":" + totalAmount);

		// Compare the Card total amount And Iphone+nothing phone amount
		Thread.sleep(5000);
		WebElement cardAmount = driver.findElement(By.xpath("//div[@class = 'PWd9A7 xvz6eC']"));
		// WebElement cardAmount = driver.findElement(By.xpath("//div[@class = 'PWd9A7
		// xvz6eC']"));
		String cardPirce = cardAmount.getText();
		System.out.println(cardPirce);
		int Card = Integer.parseInt(cardPirce.replaceAll("[₹,]", ""));
		String cardTotalAmount = formatter.format(Card);
		System.out.println("Card total amount" + ":" + cardTotalAmount);

		if (cardTotalAmount.equals(totalAmount)) {
			System.out.println("Card Total Amount is correct");

		} else {
			System.out.println("Card Total Amount is incorrect");
		}
		// Validate the selected i Phone is present in the Card page
		WebElement cardPageIphoneName = driver.findElement(By.xpath(
				"//div[@class = 'gE4Hlh']//child::a[text() ='Apple iPhone 16 Pro Max (Black Titanium, 256 GB)']"));
		String iPhoneName = cardPageIphoneName.getText();
		if (iPhoneName.equals(iPhonetext)) {
			System.out.println("Selected I Phone is correct");

		}

		// Validate the i phone Cost in card page
		String iPhoneCost = formatter.format(iPhoneAmount);
		WebElement cardiPhonecost = driver.findElement(By.xpath("(//span[@class = 'LAlF6k re6bBo'])[2]"));
		String cardIphoneAmount = cardiPhonecost.getText();
		System.out.println(cardIphoneAmount);
		int cardIAmount = Integer.parseInt(cardIphoneAmount.replaceAll("[₹,]", ""));
		String cardIAmount1 = formatter.format(cardIAmount);
		System.out.println("Card I Phone amount" + ":" + cardIAmount1);

		if (cardIAmount1.equals(iPhoneCost)) {
			System.out.println("Selected i phone amount is correct");

		} else {
			System.out.println("Selected i phone amount is incorrect");
		}

		// Close the unwanted windows
		Set<String> allWindowId2 = driver.getWindowHandles();
		List<String> all = new ArrayList<String>();
		all.addAll(allWindowId2);
		driver.switchTo().window(all.get(0));
		driver.close();

		driver.switchTo().window(all.get(1));
		driver.close();

		// wait once two product is added will resume this code
		driver.switchTo().window(driver.getWindowHandles().iterator().next());
		Thread.sleep(5000);
		WebElement offer = driver.findElement(By.xpath("//div[@class = 'iH5ZGp']"));
		String text = offer.getText();
		if (text.equals("From Saved Addresses")) {
			System.out.println("Address Titel" + ":" + text);
		} else {
			System.out.println("Throw the error message");
		}
		Thread.sleep(5000);
		WebElement PlaceHolderButton = driver.findElement(By.xpath("//span[text() = 'Place Order']"));
		if (PlaceHolderButton.isEnabled()) {
			PlaceHolderButton.click();
		} else {
			String buttonText = PlaceHolderButton.getText();
			System.out.println("Button Text" + ":" + buttonText);
		}
		Thread.sleep(1000);
		WebElement emailMobile = driver.findElement(By.xpath("//input[@type = 'text']"));
		// emailMobile.click();
		if (emailMobile.isDisplayed()) {
			emailMobile.sendKeys("test123@gmail.com");
		}
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		driver.close();

	}

}
