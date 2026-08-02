package com.streamvibe.service;

import com.streamvibe.dto.response.DeviceResponse;

import java.util.List;

public interface DeviceService {

    List<DeviceResponse> getDevices();
}
