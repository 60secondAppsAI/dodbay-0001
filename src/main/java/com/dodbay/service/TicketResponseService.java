package com.dodbay.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbay.domain.TicketResponse;
import com.dodbay.dto.TicketResponseDTO;
import com.dodbay.dto.TicketResponseSearchDTO;
import com.dodbay.dto.TicketResponsePageDTO;
import com.dodbay.dto.TicketResponseConvertCriteriaDTO;
import com.dodbay.service.GenericService;
import com.dodbay.dto.common.RequestDTO;
import com.dodbay.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TicketResponseService extends GenericService<TicketResponse, Integer> {

	List<TicketResponse> findAll();

	ResultDTO addTicketResponse(TicketResponseDTO ticketResponseDTO, RequestDTO requestDTO);

	ResultDTO updateTicketResponse(TicketResponseDTO ticketResponseDTO, RequestDTO requestDTO);

    Page<TicketResponse> getAllTicketResponses(Pageable pageable);

    Page<TicketResponse> getAllTicketResponses(Specification<TicketResponse> spec, Pageable pageable);

	ResponseEntity<TicketResponsePageDTO> getTicketResponses(TicketResponseSearchDTO ticketResponseSearchDTO);
	
	List<TicketResponseDTO> convertTicketResponsesToTicketResponseDTOs(List<TicketResponse> ticketResponses, TicketResponseConvertCriteriaDTO convertCriteria);

	TicketResponseDTO getTicketResponseDTOById(Integer ticketResponseId);







}





