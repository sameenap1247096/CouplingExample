package com.tight.coupling;

public class UserManager {
	private UserDatabase userDatabase = new UserDatabase(); // usermanager and userdatabase are tightly coupled here, because
	                                                        // we are hard coding the object. if we need to add a new database then usermanager
	                                                        // class also will change, we need to create the object here for the new db class
	
	public String getUserInfo() {
		return userDatabase.getUserDetails();
	}

}
