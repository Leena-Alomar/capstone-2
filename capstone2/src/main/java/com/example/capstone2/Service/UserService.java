package com.example.capstone2.Service;

import com.example.capstone2.Model.DonationEvent;
import com.example.capstone2.Model.Request;
import com.example.capstone2.Model.User;
import com.example.capstone2.Repository.DonationEventRepository;
import com.example.capstone2.Repository.RequesrRepository;
import com.example.capstone2.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RequesrRepository requesrRepository;
    private final OpenaiService openaiService;
    private  final SendEmailService sendEmailService;
    private final DonationEventRepository donationEventRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id ,User user){
        User olduser=userRepository.findUserById(id);

        if(olduser==null){
            return false;
        }
        olduser.setName(user.getName());
        olduser.setUsername(user.getUsername());
        olduser.setEmail(user.getEmail());
        olduser.setPassword(user.getPassword());
        olduser.setAge(user.getAge());
        olduser.setRole(user.getRole());
        userRepository.save(olduser);
        return true;
    }

    public boolean deleteUser(Integer id){
        User user=userRepository.findUserById(id);
        if(user==null){
            return false;
        }
        userRepository.delete(user);
        return true;
    }

//    Extra EndPoint 1:
    public List<User> getBadgeUser(){
        List<Integer> ids=requesrRepository.findRequestByStatusCount("approved");
        if(ids.isEmpty()){
            throw new IllegalArgumentException("there is no user with approval request > 5 ");
        }

        return userRepository.findAllById(ids);
    }

    //    Extra EndPoint 2:
    public String askVolunteering( String question) {
        String prompt =  "You are a friendly assistant. Answer the user's question about volunteering, " +
                "donations, or helping events. Respond politely and informatively. " +
                "User's question: " + question;
        return openaiService.askAI(prompt);
    }

    //    Extra EndPoint Bounce 2:
    public void getNotifications(String recipientEmail ,Integer donationEventtId) {
        DonationEvent donationEvent = donationEventRepository.findDonationEventById(donationEventtId);
        if(donationEvent==null){
            throw new IllegalArgumentException("There is no drop point found");
        }
        String subject = "You're invited to volunteer!";
        String body = String.format(
                "Hi there!\n\nJoin us for the donation event \"%s\" at %s on %s.\nWe would love to have your support!\n\nThank you!",
                donationEvent.getName(),
                donationEvent.getLocation(),
                donationEvent.getStartDate().toString()
        );
        sendEmailService.sendEmail(recipientEmail, body, subject);
    }

}
