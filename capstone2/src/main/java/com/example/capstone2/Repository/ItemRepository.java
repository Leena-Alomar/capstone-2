package com.example.capstone2.Repository;

import com.example.capstone2.Model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item,Integer> {
    Item findItemById(Integer id);
    Item existsItemById(Integer id);
    @Query("select i from Item  i " +
            "where i.expiryDate>:todayDate AND i.quantity>0 and " +
            " i.itemCondition<>:conditionPoor")
    List<Item> findItemsByAvailabe(@Param("todayDate") LocalDate todayDate,@Param("conditionPoor") String conditionPoor);
    @Query("select a from Item  a " +
            "where a.expiryDate<=:soon AND a.quantity<=5 and " +
            " a.itemCondition=:conditionfair")
    List<Item> findItemsByargent(@Param("soon") LocalDate soon,@Param("conditionfair") String conditionfair);
    List<Item> findItemByItemCondition(String itemCondition);
}
