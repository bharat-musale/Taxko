package com.Tasko.Registration.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.Tasko.Registration.Entity.Ca_change_request;
import java.util.List;


public interface Ca_change_requestRepository extends JpaRepository<Ca_change_request, Long>{

	 List<Ca_change_request> findByUserid(Long userid);
 
	 List<Ca_change_request> findByClientId(Long clientId);
	 
	  @Modifying
	    @Transactional
	    @Query("update Ca_change_request c set c.status = true where c.clientId = :clientId")
	    void updateStatusByClientId(Long clientId);
}
