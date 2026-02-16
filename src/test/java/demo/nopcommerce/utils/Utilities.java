package demo.nopcommerce.utils;

import org.apache.commons.lang3.RandomStringUtils;

import com.github.javafaker.Faker;

public class Utilities {

	//Generating Random Data!!!!!! 
		public static String randomString(int count) {
				
				String rname=RandomStringUtils.randomAlphabetic(count);
				return rname;
				}
			
			public static String randomNumber(int count)
			{
				String rnumber=RandomStringUtils.randomNumeric(count);
				return rnumber;
			}
			
			public static String randomAlphaNumeric()
			{
				String str=RandomStringUtils.randomAlphabetic(4);
				String num=RandomStringUtils.randomNumeric(3);
				return (str+"."+num);
			}
			
			public static String CompanyName()
			{
				Faker faker = new Faker();

		        String companyName = faker.company().name();
		        
		        return companyName;
			}
	
}
