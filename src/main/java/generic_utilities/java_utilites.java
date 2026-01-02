package generic_utilities;

import java.util.Date;

public class java_utilites {

	public static String getName() {
		String name = new Date().toString().replace(' ', '_');
		return name;
	}

}
