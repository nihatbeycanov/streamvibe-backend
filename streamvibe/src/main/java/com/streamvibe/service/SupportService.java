package com.streamvibe.service;

import com.streamvibe.dto.request.ContactRequest;
import com.streamvibe.dto.response.ContactMessageResponse;

public interface SupportService {

    ContactMessageResponse submitContactMessage(ContactRequest request);
}
