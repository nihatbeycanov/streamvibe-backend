package com.streamvibe.service.impl;

import com.streamvibe.dto.response.DeviceResponse;
import com.streamvibe.repository.DeviceRepository;
import com.streamvibe.service.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    @Override
    public List<DeviceResponse> getDevices() {
        return deviceRepository.findAll().stream()
                .map(device -> DeviceResponse.builder()
                        .id(device.getId())
                        .name(device.getName())
                        .iconUrl(device.getIconUrl())
                        .build())
                .collect(Collectors.toList());
    }
}
