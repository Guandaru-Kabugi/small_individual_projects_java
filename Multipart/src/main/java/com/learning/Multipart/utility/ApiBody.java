package com.learning.Multipart.utility;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiBody<T> {

    private T payload;
    private Object metadata;
}
