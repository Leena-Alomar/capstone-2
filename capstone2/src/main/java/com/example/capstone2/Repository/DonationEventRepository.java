package com.example.capstone2.Repository;

import com.example.capstone2.Model.DonationEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DonationEventRepository extends JpaRepository<DonationEvent,Integer> {
    DonationEvent findDonationEventById(Integer id);

    DonationEvent existsDonationEventById(Integer id);
    @Query("select d from DonationEvent d where d.startDate<=:nextWeek")
    List<DonationEvent> findDonationEventByStartDate(LocalDate nextWeek);
    @Query("select l from DonationEvent l where lower(l.location) like%:location%")
    List<DonationEvent> findDonationEventByLocation(@Param("location") String location);

    List<DonationEvent> findDonationEventByDropPointId(Integer dropPointId);
}
