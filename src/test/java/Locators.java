import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;

public class Locators {

    @Test
    public void locators(){
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("disable-infobars");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.saucedemo.com/");

        //работа с локаторами id
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //работа с локатором name
        String name = driver.findElement(By.name("add-to-cart-sauce-labs-backpack")).getText();

        //работа с локатором classname
        driver.findElement(By.className("primary_header"));

        //работа с локатором tagName
        driver.findElement(By.tagName("footer"));

        //работа с linkText, работает только с тегом <a>
        String linkText = driver.findElement(By.linkText("Sauce Labs Bike Light")).getText();

        //работа с partialLinkText, работает только с тегом <a>
        String partialLinkText = driver.findElement(By.partialLinkText("Sauce Labs")).getText();

        //работа с xpath
        //поиск по атрибуту
        driver.findElement(By.xpath("//button[@data-test='add-to-cart-sauce-labs-bike-light']"));

        //поиск по тексту
        driver.findElement(By.xpath("//button[text()='Add to cart']"));

        //поиск по частичному совпадению
        driver.findElement(By.xpath("//div[contains(@class, 'inventory_item')]"));

        //поиск по частичному совпадению текста, тут у меня проблемка с поиском по частичному совпадению текста
        driver.findElement(By.xpath("//div[contains(text(), 'Shirt')]"));

        //переход к родителю
        driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']//ancestor::div"));

        //переход к потомку
        driver.findElements(By.xpath("//div[contains(text(), 'pricebar')]//descendant::div"));

        //выбор всех элементов после закрывающего тега узла
        driver.findElements(By.xpath("//div[@class='pricebar']//following::div"));

        //поиск по parent
        driver.findElements(By.xpath("//div[@id='inventory_container']//parent::div"));

        //поиск по preceding
        driver.findElements(By.xpath("//footer[@class='footer']//preceding::*"));

        //сложный xpath
        driver.findElement(By.xpath("//div[@id='page_wrapper' and @class='page_wrapper']"));


        //работа с css
        //поиск по классу
        driver.findElement(By.cssSelector(".inventory_list"));

        // поиск по нескольким классам
        driver.findElement(By.cssSelector(".btn.btn_primary.btn_small.btn_inventory "));

        //поиск дочернего элемента через классы
        driver.findElement(By.cssSelector(".inventory_container .inventory_list"));

        //поиск по id
        driver.findElement(By.cssSelector("#header_container"));

        //поиск по тегу
        driver.findElement(By.cssSelector("footer"));

        // поиск по tagname.class
        driver.findElement(By.cssSelector("button.btn"));

        //поиск по attribute=value
        driver.findElement(By.cssSelector("[data-test='inventory-item']"));

        //поиск по attribute ~= value
        driver.findElement(By.cssSelector("[data-test~='inventory-item']"));

        //поиск по [attribute|=value]
        driver.findElements(By.cssSelector("[aria-label|='View']"));

        //поиск по [attribute^=value]
        driver.findElement(By.cssSelector("[data-test^='inventory']"));

        //поиск по [attribute$=value]
        driver.findElement(By.cssSelector("[aria-label$='Onesie']"));

        //поиск по [attribute*=value]
        driver.findElement(By.cssSelector("[data-test*='copy']"));

        driver.quit();

    }
}
