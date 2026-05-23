package com.automation.tests;

import org.openqa.selenium.By;

import com.automation.base.BaseTest;

public class LoginTest extends BaseTest {

    public static void main(String[] args) throws InterruptedException {

        LoginTest test = new LoginTest();

        test.setup();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Thread.sleep(3000);

        driver.findElement(By.name("username")).sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(5000);

        System.out.println(driver.getCurrentUrl());

        test.tearDown();

    }

}