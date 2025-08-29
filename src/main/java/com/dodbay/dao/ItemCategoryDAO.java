package com.dodbay.dao;

import java.util.List;

import com.dodbay.dao.GenericDAO;
import com.dodbay.domain.ItemCategory;





public interface ItemCategoryDAO extends GenericDAO<ItemCategory, Integer> {
  
	List<ItemCategory> findAll();
	






}


