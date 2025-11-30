package com.example.capstone2.Service;

import com.example.capstone2.Model.DonationEvent;
import com.example.capstone2.Model.DropPoint;
import com.example.capstone2.Model.Item;
import com.example.capstone2.Repository.DropPointRepositroy;
import com.example.capstone2.Repository.RequesrRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DropPointService {

    private final DropPointRepositroy dropPointRepositroy;
    private final RequesrRepository requesrRepository;
    private final OpenaiService openaiService;


    public List<DropPoint> getDropPoint(){
        return dropPointRepositroy.findAll();
    }

    public void addDropPoint(DropPoint dropPoint){
        dropPointRepositroy.save(dropPoint);
    }


    public DropPoint updateDropPoint(Integer id ,DropPoint dropPoint){
        DropPoint oldDropPoint=dropPointRepositroy.findDropPointById(id);
        if(oldDropPoint==null){
            throw new IllegalArgumentException("the drop point id is not found");
        }
        oldDropPoint.setName(dropPoint.getName());
        oldDropPoint.setType(dropPoint.getType());
        oldDropPoint.setOpenHours(dropPoint.getOpenHours());
        oldDropPoint.setClosingHours(dropPoint.getClosingHours());
        return dropPointRepositroy.save(oldDropPoint);

    }

    public boolean deleteDropPoint(Integer id){
        DropPoint dropPoint=dropPointRepositroy.findDropPointById(id);
        if(dropPoint==null){
            return false;
        }
        dropPointRepositroy.delete(dropPoint);
        return true;
    }

    //    Extra EndPoint 11:
    public List<DropPoint> getOpeningHours(){
        LocalDateTime opend = LocalDateTime.now();
        List<DropPoint> openHours=dropPointRepositroy.findDropPointByOpenHours(opend);
        if(openHours.isEmpty()){
            throw new IllegalArgumentException("there is no drop point opend right now");
        }
        return  openHours;
    }

    //    Extra EndPoint 12:
    public List<DropPoint> searchByType(String type){
       List<DropPoint> types=dropPointRepositroy.findDropPointByType(type);
        if(types.isEmpty()){
            throw new IllegalArgumentException("there is no drop point found ");
        }
        return types;
    }


}
