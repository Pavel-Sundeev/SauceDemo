import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class Tests {
    WebDriver driver;
    SoftAssert softAssert;

    @BeforeMethod
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("disable-infobars");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        softAssert = new SoftAssert();
    }

    @Test
    public void buyingProduction(){
        driver.get("https://www.saucedemo.com/");
        //сохранение логина и пароля от учетки пользака
        String user = "standard_user";
        String password = "secret_sauce";
        //вставка логина и пароля в соответствующие поля
        driver.findElement(By.id("user-name")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(password);
        //авторизация в магазине пользователем
        driver.findElement(By.id("login-button")).click();
        //добавление товара в корзину
        driver.findElement(By.xpath("//button[@name='add-to-cart-sauce-labs-backpack']")).click();
        //сохранение наименование товара
        String nameProduct = driver.findElement(By.xpath("//div[contains(text(),'Backpack')]")).getText();
        //сохранение стоимости товара
        String amount = driver.findElement(By.xpath("//div[@class='inventory_item_price']")).getText();
        //переход в корзину
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        //сравнение стоимости в каталоге и в корзине
        softAssert.assertEquals(driver.findElement(By.xpath("//div[@data-test='inventory-item-name']")).getText(), nameProduct);
        softAssert.assertEquals(driver.findElement(By.xpath("//div[@data-test='inventory-item-price']")).getText(), amount);
        //итоговое сравнение

        softAssert.assertAll();

    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
}

