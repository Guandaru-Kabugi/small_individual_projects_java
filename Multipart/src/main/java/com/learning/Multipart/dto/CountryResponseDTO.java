package com.learning.Multipart.dto;

import com.learning.Multipart.model.Regions;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
public class CountryResponseDTO {

    private long countryId;
    private String countryCode;
    private String countryName;
    private List<RegionResponseDTO> regions;

}
