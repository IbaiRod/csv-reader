package com.csv.plexus.csv.application;

import java.io.Reader;
import java.util.List;

public interface IReadCsv {

    List<String[]> readAll(Reader reader) throws Throwable;

}
