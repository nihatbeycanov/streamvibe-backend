package com.streamvibe.service.impl;

import com.streamvibe.dto.request.ContactRequest;
import com.streamvibe.dto.response.ContactMessageResponse;
import com.streamvibe.entity.ContactMessage;
import com.streamvibe.repository.ContactMessageRepository;
import com.streamvibe.service.SupportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SupportServiceImpl implements SupportService {

    private final ContactMessageRepository contactMessageRepository;

    @Override
    public ContactMessageResponse submitContactMessage(ContactRequest request) {
        ContactMessage message = new ContactMessage();
        message.setFullName(request.getFullName());
        message.setEmail(request.getEmail());
        message.setPhone(request.getPhone());
        message.setMessage(request.getMessage());
        message.setCreatedAt(LocalDateTime.now());

        ContactMessage saved = contactMessageRepository.save(message);

        return ContactMessageResponse.builder()
                .id(saved.getId())
                .fullName(saved.getFullName())
                .email(saved.getEmail())
                .phone(saved.getPhone())
                .message(saved.getMessage())
                .build();
    }
}
