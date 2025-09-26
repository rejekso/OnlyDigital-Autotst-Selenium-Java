/*
- Посчитал количество всех ссылок и переходов на странице, составило 120 штук. Плюс отобразил все URL.
(Чтобы команда сработала без ошибок, закомментируйте последние 2 строчки кода или просто удалите
- Из футера сайта сделал клик по телеграм каналу
*/

package com.hstn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://only.digital/");

        Thread.sleep(5000);

        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("Колличество ссылок на странице = " + allLinks.size());
        for (WebElement oneLink : allLinks) {
            System.out.println(oneLink.getText() + " - ");
            System.out.println(oneLink.getAttribute("href"));


            WebElement Telegram = driver.findElement(By.linkText("@onlydigitalagency"));
            Telegram.click();

        }


    }
}