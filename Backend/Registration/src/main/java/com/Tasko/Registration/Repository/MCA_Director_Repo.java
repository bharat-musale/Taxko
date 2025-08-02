package com.Tasko.Registration.Repository;

import com.Tasko.Registration.Entity.MCA_Director;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MCA_Director_Repo extends JpaRepository<MCA_Director,Long> {
	
		List<MCA_Director> findByCompanyPan(String pan);
}
