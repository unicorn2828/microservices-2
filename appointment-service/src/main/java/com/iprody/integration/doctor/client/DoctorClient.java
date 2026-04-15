package com.iprody.integration.doctor.client;

import com.iprody.integration.doctor.client.feign.DoctorFeignClient;
import com.iprody.integration.doctor.dto.request.ReserveRequest;
import com.iprody.integration.doctor.dto.response.ReserveResponse;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.nio.ByteBuffer;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DoctorClient {

    private final DoctorFeignClient doctorFeignClient;
    private final JsonMapper mapper;

    public ReserveResponse reserveTime(Long doctorId, ReserveRequest req) {
        try {
            return doctorFeignClient.reserveTime(doctorId, req);
        } catch (FeignException ex) {
            return processException(ex);
        }
    }

    private ReserveResponse processException(FeignException ex) {
        HttpStatusCode statusCode = HttpStatusCode.valueOf(ex.status());
        Optional<ByteBuffer> bodyOptional = ex.responseBody();

        if (isAcceptable(statusCode) && bodyOptional.isPresent()) {
            return getResponse(bodyOptional.get());
        } else {
            throw new RuntimeException("Не удалось забронировать время");
        }
    }

    private boolean isAcceptable(HttpStatusCode statusCode) {
        return statusCode.is2xxSuccessful() || statusCode.isSameCodeAs(HttpStatus.CONFLICT);
    }

    private ReserveResponse getResponse(ByteBuffer body) {
        return mapper.readValue(body.array(), ReserveResponse.class);
    }

}
