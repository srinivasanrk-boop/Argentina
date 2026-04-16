package org.utilities;

import java.util.Properties;

public class ReadProperties {

	public static void main(String[] args) throws Throwable {
		Properties properties = BaseClass.loadConfigProperties();
		String url = properties.getProperty("url");
		System.out.println("url = " + url);
	}
}
