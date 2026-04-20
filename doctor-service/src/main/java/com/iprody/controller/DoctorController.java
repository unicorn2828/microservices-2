package com.iprody.controller;

import com.iprody.dto.request.ReserveRequest;
import com.iprody.dto.response.ReserveResponse;
import com.iprody.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping("/{doctorId}/reserve")
    public ResponseEntity<ReserveResponse> reserve(@PathVariable Long doctorId, @RequestBody ReserveRequest request) {

        // !!!
        boolean isReserved = doctorService.reserveSlot(doctorId, request.time());

        ReserveResponse response = ReserveResponse.builder()
                .doctorId(doctorId)
                .time(request.time())
                .reserved(isReserved)
                .build();

        return isReserved ?
                ResponseEntity.ok(response) :
                ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

}
