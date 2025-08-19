package com.learning.Multipart.service;

import com.learning.Multipart.dto.CountryResponseDTO;
import com.learning.Multipart.dto.RegionResponseDTO;
import com.learning.Multipart.model.Country;
import com.learning.Multipart.model.Regions;
import com.learning.Multipart.repository.CountryRepository;
import com.learning.Multipart.repository.RegionsRepository;
import com.learning.Multipart.utility.ApiBody;
import com.learning.Multipart.utility.ApiResponse;
import com.learning.Multipart.utility.PaginationClass;
import com.learning.Multipart.utility.ResponseType;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CountryRegionService {

    private final CountryRepository countryRepository;
    private final RegionsRepository regionsRepository;

    //get all countries and implement pagination
    public ApiResponse<List<CountryResponseDTO>> getAllCountries(PaginationClass paginationClass){
        Pageable pageable = PageRequest.of(paginationClass.getPage(), paginationClass.getSize());
        Page<Country> pagedCountries = countryRepository.findAll(pageable);

        List<CountryResponseDTO> countryResponseDTOS = pagedCountries.getContent().stream().map(this::mapCountryResponse).toList();
        Map<String, Object> metadata = Map.of(
                "totalPages", pagedCountries.getTotalPages(),
                "totalElements", pagedCountries.getTotalElements(),
                "currentPage", paginationClass.getPage(),
                "pageSize", paginationClass.getSize()
        );
        ApiBody<List<CountryResponseDTO>> dtoApiBody = new ApiBody<>();
        dtoApiBody.setPayload(countryResponseDTOS);
        dtoApiBody.setMetadata(metadata);
        return new ApiResponse<>(
                Collections.emptyMap(),
                ResponseType.SUCCESS,
                "Countries retrieved Successfully",
                dtoApiBody
        );
    }



    //get country and its regions belonging to specific countries
    public ApiResponse<CountryResponseDTO> countryRegions(Long countryId){
        try{
            Country country = countryRepository.findById(countryId).orElseThrow(EntityNotFoundException::new);
            return buildSuccessApiResponse(country);
        }catch (EntityNotFoundException e){
            throw new EntityNotFoundException("Country not found with ID: " + countryId);
        }

    }
    //find by country code
    public ApiResponse<CountryResponseDTO> countryRegionsByCode(String countryCode){
        try{
            Country country = countryRepository.findByCountryCode(countryCode).orElseThrow(EntityNotFoundException::new);
            return buildSuccessApiResponse(country);
        }catch (EntityNotFoundException e){
            throw new EntityNotFoundException("Country not found with code: " + countryCode);
        }
    }


    //map country response from repository
    public CountryResponseDTO mapCountryResponse(Country country){
        CountryResponseDTO countryResponseDTO = new CountryResponseDTO();
        countryResponseDTO.setCountryId(country.getCountryId());
        countryResponseDTO.setCountryName(country.getCountryName());
        countryResponseDTO.setCountryCode(country.getCountryCode());
        List<RegionResponseDTO> regions = country.getRegions().stream().map(this::mapRegionResponse).toList();
        countryResponseDTO.setRegions(regions);
        return countryResponseDTO;
    }
    //map region response from repository
    public RegionResponseDTO mapRegionResponse(Regions regions){
        RegionResponseDTO regionResponseDTO = new RegionResponseDTO();
        regionResponseDTO.setRegionId(regions.getRegionId());
        regionResponseDTO.setRegionName(regions.getRegionName());
        return regionResponseDTO;
    }

    //map a standardized API response for country
    public ApiResponse<CountryResponseDTO> buildSuccessApiResponse(Country country){
        CountryResponseDTO countryResponseDTO = mapCountryResponse(country);
        ApiBody<CountryResponseDTO> dtoApiBody = new ApiBody<>();
        dtoApiBody.setPayload(countryResponseDTO);
        dtoApiBody.setMetadata(Collections.emptyMap());
        return new ApiResponse<>(
                Collections.emptyMap(),
                ResponseType.SUCCESS,
                "Country retrieved Successfully with code: " + country.getCountryCode(),
                dtoApiBody
        );
    }
}
