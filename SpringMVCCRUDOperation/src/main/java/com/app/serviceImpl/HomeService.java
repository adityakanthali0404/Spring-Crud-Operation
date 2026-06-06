package com.app.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.daoImpl.HomeDao;
import com.app.model.User;
import com.app.serviceInterface.IService;
@Service
public class HomeService implements IService {
	
	@Autowired
	private HomeDao homeDao;

	
	public int saveUser(User user) {
		int id =homeDao.saveUser(user);
		return id;
	}


	@Override
	public int loginCheck(String uname, String password) {
		int id=homeDao.loginCheck(uname,password);
		return id;
	}

//	@Override
//	public User loginCheck(String uname, String password) {
//		User user=homeDao.loginCheck(uname,password);
//		return user;
//	}


	@Override
	public List<User> getAllUser() {
		List<User>list=homeDao.getAllUser();
		return list;
	}


	@Override
	public List<User> deleteUser(int uid) {
		List <User> user = homeDao.deleteUser(uid);
		
		return user;
	}


	@Override
	public User editUser(int uid) {
		
		return  homeDao.editUser(uid);
	}


	@Override
	public List<User> updateUser(User user) {
		
		return homeDao.updateUser(user);
	}

}
