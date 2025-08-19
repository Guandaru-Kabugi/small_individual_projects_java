package com.learning.Multipart.dto;

import com.learning.Multipart.model.Country;
import jakarta.persistence.*;
import lombok.Data;

@Data
public class RegionResponseDTO {


    private long regionId;
    private String regionName;
}
