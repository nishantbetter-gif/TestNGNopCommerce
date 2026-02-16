package experiments;

import java.util.Date;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Date date=new Date();
		String datetxt=date.toString().replace(" ","_");
		System.out.println(datetxt);
		
	}

}
