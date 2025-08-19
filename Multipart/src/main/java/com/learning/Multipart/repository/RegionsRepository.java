package com.learning.Multipart.repository;

import com.learning.Multipart.model.Regions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegionsRepository extends JpaRepository <Regions, Long> {

    List<Regions> findByCountry_CountryId(Long countryId);
}
