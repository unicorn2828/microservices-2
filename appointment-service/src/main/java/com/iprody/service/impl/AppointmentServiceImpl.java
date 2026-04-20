package com.iprody.service.impl;

import com.iprody.dto.request.AppointmentRequest;
import com.iprody.entity.Appointment;
import com.iprody.enums.AppointmentStatus;
import com.iprody.integration.doctor.client.DoctorClient;
import com.iprody.integration.doctor.client.feign.DoctorFeignClient;
import com.iprody.integration.doctor.dto.request.ReserveRequest;
import com.iprody.integration.doctor.dto.response.ReserveResponse;
import com.iprody.repository.AppointmentRepository;
import com.iprody.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repository;
    private final DoctorClient doctorClient;

    @Transactional
    public Optional<Appointment> createAppointment(AppointmentRequest request) {

        //ReserveResponse response = new ReserveResponse(true, request.doctorId(), request.appointmentTime());

        ReserveResponse response = doctorClient.reserveTime(request.doctorId(), new ReserveRequest(request.appointmentTime()));


        if (response.reserved()) {
            Appointment appointment = Appointment.builder()
                    .doctorId(request.doctorId())
                    .patientName(request.patientName())
                    .appointmentTime(request.appointmentTime())
                    .status(AppointmentStatus.BOOKED)
                    .build();

            repository.save(appointment);

            return Optional.of(appointment);
        } else {
            return Optional.empty();
        }
    }
}
