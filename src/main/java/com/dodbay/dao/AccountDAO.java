package com.dodbay.dao;

import java.util.List;

import com.dodbay.dao.GenericDAO;
import com.dodbay.domain.Account;





public interface AccountDAO extends GenericDAO<Account, Integer> {
  
	List<Account> findAll();
	






}


