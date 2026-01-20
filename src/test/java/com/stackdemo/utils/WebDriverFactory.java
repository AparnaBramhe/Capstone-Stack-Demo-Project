package com.stackdemo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverFactory 
{
	public static WebDriver initDriver()
	{
		WebDriverManager.edgedriver().setup();
		return new EdgeDriver();
	}
}
