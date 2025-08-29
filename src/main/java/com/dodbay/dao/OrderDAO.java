package com.dodbay.dao;

import java.util.List;

import com.dodbay.dao.GenericDAO;
import com.dodbay.domain.Order;





public interface OrderDAO extends GenericDAO<Order, Integer> {
  
	List<Order> findAll();
	






}


