package com.example.capstone2.Repository;

import com.example.capstone2.Model.Request;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RequesrRepository extends JpaRepository<Request,Integer> {
    Request findRequestById(Integer id);

    Request existsRequestById(Integer id);
    @Query("select s.userId from Request s where s.status=:status group by s.userId having count(s.id)>5")
    List<Integer> findRequestByStatusCount(@Param("status") String status);
    @Query("select p from Request p where p.status=:pending and p.CreationDate<=:oldRequest")
    List<Request> findRequestByCreationDate(@Param("pending") String status, @Param("oldRequest")LocalDate oldRequest);
    @Query("select c from Request c where c.status<>:complete")
    List<Request> findRequestByStatus(@Param("complete") String complete);
}
