package com.hibernate.repository;

import com.hibernate.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentsRepository extends JpaRepository<Students, Long> {

    Optional<Students> findById(Long id);

    Optional<Students> findByEmailId(String emailId);

    Optional<Students> findByMobile(String mobile);

    boolean existsByEmailId(String emailId);

    long countByEmailId(String emailId);

    List<Students> findByNameContaining(String keyword);

    List<Students> findByNameStartingWith(String name);

    List<Students> findByNameEndingWith(String name);

    //JPQL Query

    @Query("select e from Students e where e.emailId=:x")
    Optional<Students> searchByEmailId(@Param("x") String emailId);

    @Query("select e from Students e where e.mobile=:m")
    Optional<Students> searchByMobile(@Param("m") String mobile);

    @Query("select e from Students e where e.emailId=:x and e.mobile=:m")
    Optional<Students> searchByEmailIdAndMobile(@Param("x") String emailId, @Param("m") String mobile);


    @Query("select e from Students e where e.emailId=:x or e.mobile=:m")
    List<Students> searchByEmailIdOrMobile(@Param("x") String emailId, @Param("m") String mobile);

    //Native SQL Query

    @Query(value = "select * from student where email_id=?1", nativeQuery = true)
    Optional<Students> findByEmailIdUsingSql(String emailId);

    @Query(value = "select * from student where mobile=?1", nativeQuery = true)
    Optional<Students> findByMobileUsingSql(String mobile);

    @Query(value = "select * from student where email_id=?1 and mobile=?2", nativeQuery = true)
    Optional<Students> findByEmailIdAndMobile(String emailId, String mobile);


}