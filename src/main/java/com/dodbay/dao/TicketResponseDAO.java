package com.dodbay.dao;

import java.util.List;

import com.dodbay.dao.GenericDAO;
import com.dodbay.domain.TicketResponse;





public interface TicketResponseDAO extends GenericDAO<TicketResponse, Integer> {
  
	List<TicketResponse> findAll();
	






}


