package com.iprody.controller.docs;

import com.iprody.dto.request.AppointmentRequest;
import com.iprody.dto.response.AppointmentResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Appointments", description = "API для работы с записями на прием")
public interface AppointmentControllerDocs {

    @Operation(
            summary = "Создать новую запись на прием",
            description = "Позволяет создать новую запись на прием к врачу. Возвращает информацию о созданной записи или ошибку, если запись невозможна."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Запись успешно создана",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AppointmentResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Запись на выбранное время невозможна (слот занят)",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AppointmentResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Некорректные входные данные",
                    content = @Content
            )
    })
    ResponseEntity<AppointmentResponse> create(
            @RequestBody(
                    description = "Данные для создания записи",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AppointmentRequest.class)
                    )
            )
            AppointmentRequest request
    );
}
