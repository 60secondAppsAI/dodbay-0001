package com.dodbay.dao;

import java.util.List;

import com.dodbay.dao.GenericDAO;
import com.dodbay.domain.WishlistItem;





public interface WishlistItemDAO extends GenericDAO<WishlistItem, Integer> {
  
	List<WishlistItem> findAll();
	






}


