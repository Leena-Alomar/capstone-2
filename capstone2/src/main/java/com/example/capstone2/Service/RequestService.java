package com.example.capstone2.Service;

import com.example.capstone2.Model.Request;
import com.example.capstone2.Model.User;
import com.example.capstone2.Repository.DropPointRepositroy;
import com.example.capstone2.Repository.ItemRepository;
import com.example.capstone2.Repository.RequesrRepository;
import com.example.capstone2.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RequestService {

    private final RequesrRepository requesrRepository;
    private final ItemRepository itemRepository;
    private final DropPointRepositroy dropPointRepositroy;
    private final UserRepository userRepository;
    private final OpenaiService openaiService;

    public List<Request> getRequest(){

        return requesrRepository.findAll();
    }

    public void addRequest(Request request,Integer userId){
        User user=userRepository.getById(userId);
        String userRole=user.getRole();

        if(!userRole.equals("employee")){
            throw new IllegalArgumentException("the user role is not employee");

        }
        if(!userRepository.existsById(request.getUserId())){
            throw new IllegalArgumentException("the user id is not found");
        }
        if(!itemRepository.existsById(request.getItemId())){
            throw new IllegalArgumentException("the item id is not found");
        }
        if(!dropPointRepositroy.existsById(request.getDropPointId())){
            throw new IllegalArgumentException("the drop point id is not found");
        }
        requesrRepository.save(request);
    }


    public Request updateRequest(Integer id ,Request request,Integer userId){
        Request oldRequest=requesrRepository.findRequestById(id);
        User user=userRepository.getById(userId);
        String userRole=user.getRole();

        if(!userRole.equals("employee")){
             throw new IllegalArgumentException("the user role is not employee");

        }
        if(oldRequest==null){
            throw new IllegalArgumentException("the request id is not found");
        }

        if(!userRepository.existsById(request.getUserId())){
            throw new IllegalArgumentException("the user id is not found");
        }
        if(!itemRepository.existsById(request.getItemId())){
            throw new IllegalArgumentException("the item id is not found");
        }
        if(!dropPointRepositroy.existsById(request.getDropPointId())){
            throw new IllegalArgumentException("the drop point id is not found");
        }
        oldRequest.setStatus(request.getStatus());
        oldRequest.setCreationDate(request.getCreationDate());
        oldRequest.setDropPointId(request.getDropPointId());
        oldRequest.setUserId(request.getUserId());
        oldRequest.setItemId(request.getItemId());
        return requesrRepository.save(oldRequest);

    }

    public boolean deleteRequest(Integer id,Integer userId){
        Request request=requesrRepository.findRequestById(id);
        User user=userRepository.getById(userId);
        String userRole=user.getRole();

        if(!userRole.equals("admin")){
           return false;

        }
        if(request==null){
            return false;
        }
        requesrRepository.delete(request);
        return true;
    }

    //    Extra EndPoint 3:
    public List<Request> getOldRequests(){
        LocalDate oldRequest=LocalDate.now().minusDays(7);
        List<Request> pending=requesrRepository.findRequestByCreationDate("pending",oldRequest);
        if(pending.isEmpty()){
            throw new IllegalArgumentException("there is no pending request found");
        }
        return pending;
    }

    //    Extra EndPoint 4:
    public List<Request> getUncompleterequests(){
        List<Request> uncomplete=requesrRepository.findRequestByStatus("completed");
        if(uncomplete.isEmpty()){
            throw new IllegalArgumentException("there is no uncomplete request found");
        }
        return uncomplete;
    }

    //    Extra EndPoint 5:
    public Request updateStatus(Integer id ,Integer userId,String status){
        Request oldStatus=requesrRepository.findRequestById(id);
        User user=userRepository.getById(userId);
        String userRole=user.getRole();

        if(!userRole.equals("employee")){
            throw new IllegalArgumentException("the user role is not employee");

        }
        if(oldStatus==null){
            throw new IllegalArgumentException("the request id is not found");
        }

        oldStatus.setStatus(status);
        return requesrRepository.save(oldStatus);

    }

    //    Extra EndPoint 6:
    public String getQrCode(Integer id){
        Request request=requesrRepository.findRequestById(id);
        if(request==null){
            throw new IllegalArgumentException("the request id is not found");
        }
        if(!request.getStatus().equals("approved")){
            throw new IllegalArgumentException("the request status is not approved");
        }
        String prompt = "You are a friendly assistant. Generate a unique alphanumeric code for an approved request. " +
                "The code should include letters and numbers, be short and random, " +
                "and clearly indicate it is the generated code. " +
                "Respond only with the code and a short message like: 'Here is your generated code: ABC123XYZ'.";
        return openaiService.askAI(prompt);
    }

}
