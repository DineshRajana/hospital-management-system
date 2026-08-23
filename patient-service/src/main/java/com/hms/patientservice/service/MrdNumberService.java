package com.hms.patientservice.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class MrdNumberService {

    private final JdbcTemplate jdbcTemplate;

    public MrdNumberService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String generateMrdNumber() {

        Long sequenceNumber = jdbcTemplate.queryForObject(
                "SELECT nextval('mrd_number_seq')",
                Long.class
        );

        return String.format("MRD%06d", sequenceNumber);
    }
}