package com.streamvibe.controller;

import com.streamvibe.dto.ApiResponse;
import com.streamvibe.dto.response.DeviceResponse;
import com.streamvibe.service.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @GetMapping
    public ApiResponse<List<DeviceResponse>> getDevices() {
        List<DeviceResponse> devices = deviceService.getDevices();
        return ApiResponse.success(devices);
    }
}
