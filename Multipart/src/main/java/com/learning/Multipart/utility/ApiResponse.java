package com.learning.Multipart.utility;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

    private Object headers;

    @Enumerated(EnumType.STRING)
    private ResponseType responseType;
    private String message;
    private ApiBody<T> body;
}
