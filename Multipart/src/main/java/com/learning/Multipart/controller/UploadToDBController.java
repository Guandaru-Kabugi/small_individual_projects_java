package com.learning.Multipart.controller;

import com.learning.Multipart.model.Country;
import com.learning.Multipart.service.ExcelUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UploadToDBController {

    private final ExcelUploadService excelUploadService;


    @PostMapping(value = "/countries", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> uploadCountries(@RequestParam("file") MultipartFile file) throws IOException {
        excelUploadService.saveCountries(file);
        return ResponseEntity.status(HttpStatus.CREATED).body("File uploaded successfully");
    }

    @GetMapping(value = "/countries")
    public ResponseEntity<List<Country>> getAllCountries(){
        return ResponseEntity.ok(excelUploadService.getCountries());
    }
    @PostMapping(value = "/regions",  consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> uploadRegions(@RequestParam("file") MultipartFile file) throws IOException {
        excelUploadService.saveRegions(file);
        return ResponseEntity.status(HttpStatus.CREATED).body("File uploaded successfully");
    }
}
