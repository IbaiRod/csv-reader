package com.csv.plexus.csv.infrastructure.controller;

import com.csv.plexus.csv.application.IReadCsv;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileReader;
import java.util.List;

@Slf4j
@RestController
@RequestMapping(value = "/api/v1/csv")
public class CsvController {

    @Value("${csv.path}")
    private String path;

    @Autowired
    IReadCsv iReadCsv;

    @PostMapping(value="/search", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public String searchCsv() throws Throwable {

        List<String[]> readCsv = iReadCsv.readAll(new FileReader(path));
        log.info(readCsv.toString());

        return "RECIBIDO";

    }

}
