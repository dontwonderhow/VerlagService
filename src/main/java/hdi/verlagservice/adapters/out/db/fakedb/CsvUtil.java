package hdi.verlagservice.adapters.out.db.fakedb;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.Reader;

public class CsvUtil {

    public static<T> CsvToBean<T> create(String filename, Class<T> clazz) throws FileNotFoundException {
        Reader reader = new BufferedReader(new FileReader(filename));
        return new CsvToBeanBuilder<T>(reader)
                .withType(clazz)
                .withSeparator(';')
                .withIgnoreLeadingWhiteSpace(true)
                .withIgnoreEmptyLine(true)
                .build();
    }
}
