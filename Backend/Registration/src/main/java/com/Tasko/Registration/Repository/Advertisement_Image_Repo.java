package com.Tasko.Registration.Repository;

import com.Tasko.Registration.Entity.Advertisement_Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Advertisement_Image_Repo extends JpaRepository<Advertisement_Image,Long>
{
}
