package com.Tasko.Registration.Repository;

import com.Tasko.Registration.Entity.MCA_FiledNotFiled;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MCA_FiledNotFiled_Repo  extends JpaRepository<MCA_FiledNotFiled,Long> {
//    MCA_FiledNotFiled findByUseridAndMcaidAndFinancialYear(Long userid, Long mcaid, String financialYear);

    @Query("SELECT f.financialYear, " +
            "SUM(CASE WHEN f.filednotfiled = 'yes' THEN 1 ELSE 0 END) as filedCount, " +
            "SUM(CASE WHEN f.filednotfiled = 'no' THEN 1 ELSE 0 END) as notFiledCount " +
            "FROM MCA_FiledNotFiled f WHERE f.userid = :userid AND f.category=:category AND f.formType=:formType GROUP BY f.financialYear")
    List<Object[]> countFiledNotFiledByFinancialYear(Long userid,String category,String  formType);

    List<MCA_FiledNotFiled> findByUseridAndMcaidAndFormTypeAndFinancialYear(Long userid, Long mcaid, String formType, String financialYear);

    List<MCA_FiledNotFiled> findByUseridAndMcaidAndCategoryAndFormTypeAndFinancialYear(Long userid, Long mcaid, String category, String formType, String financialYear);

//    List<MCA_FiledNotFiled> findByUseridAndMcaidAndFinancialYear(Long userid, Long mcaid, String financialYear);

    
    List<MCA_FiledNotFiled> findByMcaid(Long mcaid);
    
}
