package com.learning.Multipart.controller;

import com.learning.Multipart.service.CountryRegionService;
import com.learning.Multipart.utility.PaginationClass;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/country-region")
public class CountryRegionController {

    private final CountryRegionService countryRegionService;


    @GetMapping("/{countryId}")
    public ResponseEntity<?> getCountryRegions(@PathVariable Long countryId){
        return ResponseEntity.ok(countryRegionService.countryRegions(countryId));
    }
    @GetMapping("/by-code/{countryCode}")
    public ResponseEntity<?> getCountryByCode(@PathVariable String countryCode){
        return ResponseEntity.ok(countryRegionService.countryRegionsByCode(countryCode));
    }

    @GetMapping
    public ResponseEntity<?> getAllCountries(@ModelAttribute PaginationClass pagination){
        return ResponseEntity.ok(countryRegionService.getAllCountries(pagination));
    }
}
