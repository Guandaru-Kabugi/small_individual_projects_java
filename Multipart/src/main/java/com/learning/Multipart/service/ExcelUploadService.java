package com.learning.Multipart.service;

import com.learning.Multipart.model.Country;
import com.learning.Multipart.model.Regions;
import com.learning.Multipart.repository.CountryRepository;
import com.learning.Multipart.repository.RegionsRepository;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ExcelUploadService {

    private final CountryRepository countryRepository;
    private final RegionsRepository regionsRepository;

    // ✅ Use injected repository directly here
    @Async
    public void saveCountries(MultipartFile file) throws IOException {
        if (isValidExcelFile(file)) {
            List<Country> countries = uploadExcelContentForCountry(file.getInputStream());
            countryRepository.saveAll(countries);
        }
    }

    @Async
    public void saveRegions(MultipartFile file) throws IOException {
        if (isValidExcelFile(file)) {
            List<Regions> regions = uploadExcelContentForRegion(file.getInputStream());
            regionsRepository.saveAll(regions);
        }
    }

    public List<Country> getCountries() {
        return countryRepository.findAll();
    }

    public static boolean isValidExcelFile(MultipartFile fileName) {
        return Objects.equals(fileName.getContentType(), "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    }

    // This stays static or not, your choice

    public List<Country> uploadExcelContentForCountry(InputStream inputStream) throws IOException {
        List<Country> countries = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(inputStream);
        Sheet sheet = workbook.getSheetAt(0);
        int rowIndex = 0;

        for (Row row : sheet) {
            if (rowIndex == 0) {
                rowIndex++;
                continue;
            }

            Iterator<Cell> cellIterator = row.iterator();
            int cellIdx = 0;
            Country country = new Country();

            while (cellIterator.hasNext()) {
                Cell cell = cellIterator.next();
                switch (cellIdx) {
                    case 0 -> country.setCountryName(cell.getStringCellValue());
                    case 1 -> country.setCountryCode(cell.getStringCellValue());
                }
                cellIdx++;
            }
            countries.add(country);
        }

        workbook.close();
        return countries;
    }

    public List<Regions> uploadExcelContentForRegion(InputStream inputStream) throws IOException {
        List<Regions> regions = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(inputStream);
        Sheet sheet = workbook.getSheetAt(1);
        int rowIndex = 0;

        for (Row row : sheet) {
            if (rowIndex == 0) {
                rowIndex++;
                continue;
            }

            Iterator<Cell> cellIterator = row.iterator();
            int cellIdx = 0;
            Regions region = new Regions();
            Long countryId = null;

            while (cellIterator.hasNext()) {
                Cell cell = cellIterator.next();
                switch (cellIdx) {
                    case 0 -> region.setRegionName(cell.getStringCellValue());
                    case 1 -> countryId = (long) cell.getNumericCellValue();
                }
                cellIdx++;
            }

            if (countryId != null) {
                Long finalCountryId = countryId;
                Country country = countryRepository.findById(countryId)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid country ID: " + finalCountryId));
                region.setCountry(country);
            } else {
                throw new IllegalArgumentException("Country ID missing for region: " + region.getRegionName());
            }

            regions.add(region);
        }

        workbook.close();
        return regions;
    }
}

