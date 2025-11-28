package Practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\TestData.properties");
		//Properties prop=new Properties();
		//prop.load(fis);
		//String URL=prop.getProperty("url");
		//System.out.println(URL);
	//	System.out.println(prop.getProperty("username"));
		//System.out.println(prop.getProperty("password"));
		//WebDriver driver=new ChromeDriver();
	//	driver.get(URL);
		
		
		
		PropertiesUtility pu=new PropertiesUtility();
		String url=pu.getDataFromProperties("url");
		System.out.println(url);
		System.out.println(pu.getDataFromProperties("username"));
		System.out.println(pu.getDataFromProperties("password"));
		
		
		

	}

}
