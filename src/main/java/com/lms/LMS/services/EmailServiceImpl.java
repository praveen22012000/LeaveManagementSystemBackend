package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmailResponseDto;
import com.lms.LMS.entities.Email;
import com.lms.LMS.mapper.EmailMapper;
import com.lms.LMS.repositories.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmailServiceImpl implements EmailService{

    @Autowired
    private EmailRepository emailRepository;
    @Autowired
    private EmailMapper emailMapper;


    @Override
    public List<EmailResponseDto> getAllEmails() {
        List<Email> emailList = emailRepository.findAll();

        return emailMapper.toResponseDtoList(emailList);
    }
}
