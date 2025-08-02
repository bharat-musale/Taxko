package com.Tasko.Registration.Repository;

import com.Tasko.Registration.Entity.WorkingTimeRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkingTimeRequestRepo extends JpaRepository<WorkingTimeRequest,Long>
{


    List<WorkingTimeRequest> findAllByDaydateAndCategory(String daydate, String category);


    @Query("SELECT max(wtr.endTime) FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId")
    String findMaxEndTimeByDaydateAndCategoryAndUserid(String daydate, String category, String userId);
//    @Query("SELECT max(wtr.endTime) FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId")
//    String findMaxEndTimeByDaydateAndCategoryAndUserid(String daydate, String category, String userId);

   @Query("SELECT DISTINCT wtr.name FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId")
   String findNameByDaydateAndCategoryAndUserid(String daydate, String category, String userId);
//    @Query("SELECT min(wtr.startTime) FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId")
//   String findMinStartTimeByDaydateAndCategoryAndUserid(String daydate, String category, String userId);
@Query("SELECT min(wtr.startTime) FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId")
String findMinStartTimeByDaydateAndCategoryAndUserid(String daydate, String category, String userId);

    List<WorkingTimeRequest> findAllByDaydateAndCategoryAndUserid(String daydate, String category, Long userid);


    @Query("SELECT DISTINCT wtr.name FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId AND wtr.subid=:subid")
    String findNameByDaydateAndCategoryAndUseridAndSubid(String daydate, String category, String userId, String subid);

    @Query("SELECT max(wtr.endTime) FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId AND wtr.subid=:subid")
    String findMaxEndTimeByDaydateAndCategoryAndUseridAndSubid(String daydate, String category, String userId, String subid);

    @Query("SELECT min(wtr.startTime) FROM WorkingTimeRequest wtr WHERE wtr.daydate = :daydate AND wtr.category = :category AND wtr.userid=:userId AND wtr.subid=:subid")
    String findMinStartTimeByDaydateAndCategoryAndUseridAndSubid(String daydate, String category, String userId, String subid);

//    SELECT * FROM tasko.working_time_request where daydate between "2024-12-26" and "2024-12-28" and category="CA" and userid=1;

//    @Query("SELECT wtr  FROM WorkingTimeRequest wtr WHERE wtr.daydate = :startdate AND wtr.daydate = :enddate AND wtr.category = :category")
//    List<WorkingTimeRequest> findAllByDaydateBetweenAndCategory(String startdate, String enddate, String category);

//    List<WorkingTimeRequest> findAllByDateRangeAndCategory(String startDate, String endDate, String category);

//    List<WorkingTimeRequest> findByAndCategory(String startDate, String endDate, String category);

//    List<WorkingTimeRequest> findByDaydateBetweenAndCategory(String startDate, String endDate,String category);

//    @Query("SELECT wtr  FROM WorkingTimeRequest wtr WHERE wtr.daydate = :startDate AND wtr.daydate = :endDate AND wtr.category = :category AND wtr.userid=:userid")
//    List<WorkingTimeRequest> findByDaydateBetweenAndCategoryAndUserid(String startDate, String endDate, String category, Long userid);

    List<WorkingTimeRequest> findAllByDaydateBetweenAndCategoryAndUserid(String startDate, String endDate, String category, Long userid);


    List<WorkingTimeRequest> findAllByDaydateBetweenAndCategory(String startDate, String endDate, String category);
}
