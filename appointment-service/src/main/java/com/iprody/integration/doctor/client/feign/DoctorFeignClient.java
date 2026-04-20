package com.iprody.integration.doctor.client.feign;

import com.iprody.integration.doctor.dto.request.ReserveRequest;
import com.iprody.integration.doctor.dto.response.ReserveResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "doctor-service", url = "http://localhost:8081/api/v1/doctors")
public interface DoctorFeignClient {

    @PostMapping("/{doctorId}/reserve")
    ReserveResponse reserveTime(@RequestHeader("X-Idempotency-Key") String idempotencyKey,
                                @RequestParam("doctorId") Long doctorId,
                                @RequestBody ReserveRequest req);

}
