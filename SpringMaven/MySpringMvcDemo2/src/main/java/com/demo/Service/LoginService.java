package com.demo.Service;

import com.demo.beans.MyUser;

public interface LoginService {

	MyUser validateUser(String uname, String passwd);

}
