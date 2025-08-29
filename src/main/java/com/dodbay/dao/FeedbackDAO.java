package com.dodbay.dao;

import java.util.List;

import com.dodbay.dao.GenericDAO;
import com.dodbay.domain.Feedback;





public interface FeedbackDAO extends GenericDAO<Feedback, Integer> {
  
	List<Feedback> findAll();
	






}


