package com.app.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.model.User;
import com.app.serviceImpl.HomeService;

@Controller
public class HomeController {
	@Autowired
	private HomeService homeService;
	
	@RequestMapping("/")
	
	public String landingPage() {
		
		return "login";
	}
	@RequestMapping("/registrationPage")
	
	public String registrationPage() {
		return "registration";
	}
	
	@RequestMapping("/register")
	
	public String SaveUser(@ModelAttribute User user , ModelMap map) {
		
		System.out.println("Name :"+user.getName());
		System.out.println("user name :"+user.getUname());
		System.out.println("Password :"+user.getPassword());
		
		int id= homeService.saveUser(user);
		if(id>0) {

			map.addAttribute("msg", "User Added Successfully");
			return "login";
		}
		else {
			return "register";
		}
		
	}
	@RequestMapping("/login")

	public String loginCheck(@RequestParam String uname, @RequestParam String password ,ModelMap map)
	
	{
		System.out.println(uname);
		System.out.println(password);
		
		int id= homeService.loginCheck(uname,password);
		
		if(id>0) {
			List <User>list =homeService.getAllUser();
			for (User u:list){
				
				System.out.println("Name"+u.getName());
				System.out.println("User Name"+u.getUname());
				System.out.println("password"+u.getPassword());
			}
			
			map.addAttribute("userList", list);
			return "success";
			
		}
		else
		{
			map.addAttribute("msg", "Invalid Credential....!!!!");
			return "login";
		}
	}
	
//	@RequestMapping("/login")
//	public String loginCheck(@RequestParam String uname, 
//	                         @RequestParam String password, 
//	                         ModelMap map) {
//	    User user = homeService.loginCheck(uname, password);
//
//	    if (user != null) {
//	        // 👉 Normal user login
//	        if (!"admin".equals(user.getUname()) || !"admin".equals(user.getPassword())) {
//	            map.addAttribute("userList", List.of(user)); 
//	            map.addAttribute("isAdmin", false);
//	            return "success";
//	        } 
//	        // 👉 Admin login
//	        else if ("admin".equals(user.getUname()) && "admin".equals(user.getPassword())) {
//	            List<User> list = homeService.getAllUser();
//	            map.addAttribute("userList", list);
//	            map.addAttribute("isAdmin", true);   // JSP साठी flag
//	            return "success";
//	        }
//	    } else {
//	        map.addAttribute("msg", "Invalid Credential....!!!!");
//	        return "login";
//	    }
//	return password;
//	}
//
//	
//	
	@RequestMapping("/delete/{uid}")
	public String deleteUser(@PathVariable("uid")int uid,ModelMap map) {
		List<User> user=homeService.deleteUser(uid);
		map.addAttribute("userList", user);
		return "/success";
		
	}
	@RequestMapping("/edit/{uid}")
	public String editUser(@PathVariable("uid")int uid,ModelMap map)
	{
		User user =homeService.editUser(uid);
		map.addAttribute("data", user);
		return "/edit";
	}
	
	@RequestMapping("/update")
	public String updateUser(@ModelAttribute User user,ModelMap map) {
		
		List<User> userlist= homeService.updateUser(user);
//		map.addAttribute("userList",userList);
		map.addAttribute("userList", userlist);
		return "success";
	}
	
	
}
