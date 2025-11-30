package com.example.capstone2.Repository;

import com.example.capstone2.Model.DonationEvent;
import com.example.capstone2.Model.DropPoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface DropPointRepositroy extends JpaRepository<DropPoint,Integer> {
    DropPoint findDropPointById(Integer id);

    DropPoint existsDropPointById(Integer id);

    @Query("select o from DropPoint o where o.openHours<=:opend and o.closingHours>=:opend")
    List<DropPoint> findDropPointByOpenHours(@Param("opend") LocalDateTime opend);
    @Query("select t from DropPoint t where lower(t.type) like%:type%")
    List<DropPoint> findDropPointByType(@Param("type") String type);

}
