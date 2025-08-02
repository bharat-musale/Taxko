package com.Tasko.Registration.Repository;

import com.Tasko.Registration.Entity.ClientPass_Imgdetail;
import com.Tasko.Registration.Entity.Client_UseridAndPassword;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface Client_UseridAndPassword_Repo extends JpaRepository<Client_UseridAndPassword,Long>
{


    @Query(value = "SELECT c FROM Client_UseridAndPassword c WHERE c.pan = :pan And c.category=:category")
    Client_UseridAndPassword getuseridandpassword(@Param("pan")String pan,@Param("category") String category);

    Client_UseridAndPassword findByPanAndCategory(String pan, String category);
}
