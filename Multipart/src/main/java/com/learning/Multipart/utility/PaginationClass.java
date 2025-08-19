package com.learning.Multipart.utility;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaginationClass {

    private int page = 0;
    private int size = 3;
    private int totalPages;
    private long totalElements;
    private String sort;
    private String order;
}


//    //get all countries
//    public List<ApiResponse<CountryResponseDTO>> getAllCountries(){
//        return countryRepository.findAll().stream().map(this::buildSuccessApiResponse).toList();
//    }
//    public ApiResponse<List<CountryResponseDTO>> getAllCountries(){
//        List<CountryResponseDTO> countryResponseDTOS = countryRepository.findAll().stream().map(this::mapCountryResponse).toList();
//        ApiBody<List<CountryResponseDTO>> dtoApiBody = new ApiBody<>();
//        dtoApiBody.setPayload(countryResponseDTOS);
//        dtoApiBody.setMetadata(Collections.emptyMap());
//        return new ApiResponse<>(Collections.emptyMap(), ResponseType.SUCCESS, "Countries retrieved Successfully", dtoApiBody);
//    }