package com.app.serviceInterface;

import java.util.List;

import com.app.model.User;

public interface IService {
	
	public int saveUser(User user);
	
	public int loginCheck(String uname,String password);
	//public User loginCheck(String uname,String password);
    public  List<User>getAllUser();
    
    public List <User> deleteUser(int uid);
    
    public User editUser(int uid);
    
    public List<User> updateUser(User user);
	
}
