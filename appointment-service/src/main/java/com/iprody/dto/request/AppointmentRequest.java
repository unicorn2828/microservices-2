package com.iprody.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.ZonedDateTime;

@Schema(description = "Запрос на бронирование записи у врача")
public record AppointmentRequest(
        @Schema(description = "Идентификатор доктора, к которому требуется запись", example = "1234")
        Long doctorId,

        @Schema(description = "Имя пациента, который будет на приеме", example = "Иван Иванов")
        String patientName,

        @Schema(description = "Дата и время начала приёма в формате yyyy-MM-dd'T'HH:mm:ss.SSS+01:00",
                example = "2024-04-25T10:00+03:00")
        ZonedDateTime appointmentTime
) {
}
