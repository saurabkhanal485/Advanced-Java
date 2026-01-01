package com.demo.dao;

import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.demo.beans.Employee;


public class EmployeeDaoImpl implements EmployeeDao {
	
	static SessionFactory sf;
	
	static {
		sf=HibernateUtil.getMySessionFactory();
	}
	
	public boolean save(Employee e) {
		
		Session session=sf.openSession();
		Transaction tr =session.beginTransaction();
		session.saveOrUpdate(e);
		
		tr.commit();
		session.close();
		return true;
	}

	
	
	@Override
	public List<Employee> findAll() {
		Session session = sf.openSession();
		Transaction tr=session.beginTransaction();
		List<Employee> elist=session.createQuery("from Employee",Employee.class).list();
		tr.commit();
		session.close();
		return elist;
	}



	@Override
	public boolean removeById(int eid) {
		Session session = sf.openSession();
		Transaction tr= session.beginTransaction();
		boolean flag = false;
		Employee e = session.get(Employee.class,eid );
		if(e!=null) {
			session.delete(e);
			flag=true;
		}
		tr.commit();
		session.close();
		return flag;
	}



	@Override
	public boolean modifySalById(int eid, double sal) {
		Session session = sf.openSession();
		Transaction tr=session.beginTransaction();
		boolean flag=false;
		Employee e = session.get(Employee.class, eid);
		if(e!=null) {
			e.setSal(sal);
			session.merge(e);
			flag=true;
		}
		tr.commit();
		session.close();
		return flag;
	}



	@Override
	public void endMySessionFactory() {
		sf.close();
	}



}
