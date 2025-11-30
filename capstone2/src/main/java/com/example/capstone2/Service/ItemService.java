package com.example.capstone2.Service;

import com.example.capstone2.Model.Item;
import com.example.capstone2.Model.Request;
import com.example.capstone2.Repository.CategoryRepository;
import com.example.capstone2.Repository.ItemRepository;
import com.example.capstone2.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public List<Item> getItem(){
        return itemRepository.findAll();
    }

    public void addItem(Item item){
        if(!userRepository.existsById(item.getUserId())){
            throw new IllegalArgumentException("the user id is not found");
        }
        if(!categoryRepository.existsById(item.getCategoryId())){
            throw new IllegalArgumentException("the category id is not found");
        }

        itemRepository.save(item);
    }

    public Item updateItem(Integer id ,Item item) {
        Item oldItem = itemRepository.findItemById(id);
        if (oldItem == null) {
            throw new IllegalArgumentException("the item id is not found");
        }
        if (!userRepository.existsById(item.getUserId())) {
            throw new IllegalArgumentException("the user id is not found");
        }
        if (!categoryRepository.existsById(item.getCategoryId())) {
            throw new IllegalArgumentException("the category id is not found");
        }


        oldItem.setName(item.getName());
        oldItem.setItemCondition(item.getItemCondition());
        oldItem.setQuantity(item.getQuantity());
        oldItem.setExpiryDate(item.getExpiryDate());
        oldItem.setUserId(item.getUserId());
        oldItem.setCategoryId(item.getCategoryId());
        return itemRepository.save(oldItem);
    }

    public boolean deleteItem(Integer id){
        Item item=itemRepository.findItemById(id);
        if(item==null){
            return false;
        }
        itemRepository.delete(item);
        return true;
    }

    //    Extra EndPoint 7:
    public List<Item> checkItemEligility(){
        LocalDate today=LocalDate.now();
        List<Item> availabe=itemRepository.findItemsByAvailabe( today,"poor");
        if(availabe.isEmpty()){
            throw new IllegalArgumentException("the item is not found");
        }
        return availabe;
    }

    //    Extra EndPoint 8:
    public Integer checkExpiryDate(Integer id){
        Item expiry=itemRepository.findItemById(id);
        if(expiry==null){
            throw new IllegalArgumentException("the item is not found");
        }
        LocalDate today=LocalDate.now();
        Integer days= Math.toIntExact(ChronoUnit.DAYS.between(today,expiry.getExpiryDate()));
        return days;
    }

    //    Extra EndPoint 9:
    public List<Item> checkItemArgent(){
        LocalDate soon=LocalDate.now().plusDays(7);
        List<Item> argent=itemRepository.findItemsByargent( soon,"fair");
        if(argent.isEmpty()){
            throw new IllegalArgumentException("the item is not found");
        }
        return argent;
    }

    //    Extra EndPoint 10:
    public List<Item> getByCondition(String itemCondition){
        List<Item> itemcond=itemRepository.findItemByItemCondition(itemCondition);
        if(itemcond.isEmpty()){
            throw new IllegalArgumentException("there is no item with this condition");
        }
        return itemcond;
    }

}
