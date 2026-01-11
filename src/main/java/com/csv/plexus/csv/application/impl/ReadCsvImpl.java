package com.csv.plexus.csv.application.impl;

import com.csv.plexus.csv.application.IReadCsv;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.Reader;
import java.util.List;

@Slf4j
@Service
public class ReadCsvImpl implements IReadCsv {

    @Override
    public List<String[]> readAll(Reader reader) throws Throwable {
        CSVParser parser = new CSVParserBuilder()
                .withSeparator(',')
                .withIgnoreQuotations(true)
                .build();

        CSVReader csvReader = new CSVReaderBuilder(reader)
                .withSkipLines(0)
                .withCSVParser(parser)
                .build();

        List<String[]> list;

        try {

            list = csvReader.readAll();
            reader.close();
            csvReader.close();

        } catch (Exception ex) {
            throw new Throwable("Csv exception");
        }

        return list;
    }
}
