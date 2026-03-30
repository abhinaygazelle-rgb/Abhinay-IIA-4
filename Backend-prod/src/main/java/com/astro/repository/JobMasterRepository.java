package com.astro.repository;

import com.astro.entity.JobMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface JobMasterRepository extends JpaRepository<JobMaster, String> {

    @Query(value = "SELECT MAX(CAST(SUBSTRING(job_code, 2) AS UNSIGNED)) FROM job_master WHERE job_code REGEXP '^J[0-9]{6}$'", nativeQuery = true)
    Long findMaxJobSequence();

    boolean existsByCategoryAndSubCategoryAndJobDescriptionIgnoreCase(String category, String subCategory, String jobDescription);

    java.util.List<JobMaster> findByApprovalStatus(String approvalStatus);

}
