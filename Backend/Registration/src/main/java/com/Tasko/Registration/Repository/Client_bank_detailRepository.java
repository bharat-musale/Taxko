package com.Tasko.Registration.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Tasko.Registration.Entity.Client_bank_detail;

public interface Client_bank_detailRepository extends JpaRepository<Client_bank_detail, Long>{

	Optional<Client_bank_detail> findByPan(String pan);

}
