package com.app.daoImpl;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.app.model.User;
import com.daointerface.IDao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;



@Repository
public class HomeDao implements IDao {

	@Autowired
	SessionFactory sessionFactory;

	@Override
	public int saveUser(User user) {
		Session session=  sessionFactory.openSession();
		Transaction tx= session.beginTransaction();
		int id=(int) session.save(user);
		tx.commit();
		session.close();
		
		return id;
	}

	@Override
	public int loginCheck(String uname, String password) {
		int id=0;
		Session session =sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		Query query =session.createQuery("From User u where u.uname='"+uname +"'and u.password='"+password+"'");
		List<User>list =query.list();
		
		if(list !=null &&!list.isEmpty()) {
			id=1;
		}
		tx.commit();
		session.close();
		
		return id;
	}
	
//	@Override
//	public User loginCheck(String uname, String password) {
//	    User user = null;
//	    Session session = sessionFactory.openSession();
//	    Transaction tx = session.beginTransaction();
//
//	    Query<User> query = session.createQuery("FROM User u WHERE u.uname=:uname AND u.password=:password", User.class);
//	    query.setParameter("uname", uname);
//	    query.setParameter("password", password);
//
//	    List<User> list = query.list();
//	    if (list != null && !list.isEmpty()) {
//	        user = list.get(0);  // logged-in user
//	    }
//
//	    tx.commit();
//	    session.close();
//	    return user;
//	}

	
	@Override
	public List<User> getAllUser() {
		Session session =sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		
		Query query=session.createQuery("From User u");
		
		List<User>list=query.getResultList();
		tx.commit();
		session.close();
		
		return list;
	}

	@Override
	public List<User> deleteUser(int uid) {
		Session session =sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		Query query=session.createQuery("Delete from User u where u.uid='"+uid+"'");
		int id=query.executeUpdate();
		
		Query query1=session.createQuery("From User u");
		
		List<User>user=query1.getResultList();
		tx.commit();
		session.close();
		return user;
	}

	@Override
	public User editUser(int uid) {
		Session session=sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		Query query =session.createQuery("from User u where u.uid = '"+uid+"'");
		List <User> list =query.list();
		User user=new User();
		if( list !=null&&!list.isEmpty()) {
			for(User u1:list ) {
				user=u1;
			}
			
		}
		
		return user;
	}

	@Override
	public List<User> updateUser(User user) {
		
		Session session =sessionFactory.openSession();
		Transaction tx =session.beginTransaction();
		Query query = session.createQuery(
			    "UPDATE User u SET u.name = '" + user.getName() + 
			    "', u.uname = '" + user.getUname() + 
			    "', u.password = '" + user.getPassword() + 
			    "' WHERE u.uid = '" + user.getUid() + "'"
			);
		int id=query.executeUpdate();
		 Query query1=session.createQuery("From User u");
		 
		 List<User>list2=query1.list();
		 tx.commit();
		 session.close();
		 
		return list2;
	}

}
