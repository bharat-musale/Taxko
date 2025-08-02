package com.Tasko.Registration.Repository;

import com.Tasko.Registration.Entity.MCA_Client_Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MCA_Client_Registration_Repo extends JpaRepository<MCA_Client_Registration,Long> {

    @Query("SELECT COUNT(c) FROM MCA_Client_Registration c WHERE c.userid = :userid")
    Long countOfTotalClientMCAByUserid(Long userid);

    @Query("SELECT COALESCE(MAX(id), 0) FROM MCA_Client_Registration")
    Long findMaxId();
    
    @Query("SELECT COUNT(c) FROM MCA_Client_Registration c WHERE c.pan = :pan")
	 Long countoftotalclientByregistrion(String pan);
    List<MCA_Client_Registration> findAllByUserid(Long userid);
}
