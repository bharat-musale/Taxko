package com.Tasko.Registration.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Tasko.Registration.Entity.Client_Registation_Form_Temp;
import com.Tasko.Registration.Entity.Gstin_address_GST;
import java.util.List;


public interface Gstin_address_GSTRepository extends JpaRepository<Gstin_address_GST, Long> {

@Query(value ="SELECT * FROM tasko.Gstin_address_GST WHERE bill_GSTIN = :bill_GSTIN", nativeQuery = true)
List<Gstin_address_GST>findByBill_GSTIN(String bill_GSTIN);
@Query(value ="SELECT * FROM tasko.Gstin_address_GST WHERE bill_GSTIN = :bill_GSTIN And Ship_Address = :Ship_Address", nativeQuery = true)
List<Gstin_address_GST>findByBill_GSTINAndShip_Address(String bill_GSTIN,String Ship_Address);
}
