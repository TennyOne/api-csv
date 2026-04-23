package com.erik.api_csv.service;

import com.erik.api_csv.api.model.DataEntity;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class DataService {

    public List<DataEntity> getData(Integer limit) {
        List<DataEntity> allRows = readCsv();

        if (limit == null){
            return allRows;
        }

        List<DataEntity> limitedRows = new ArrayList<>();

        for (int i = 0; i < limit && i < allRows.size(); i++){
            limitedRows.add(allRows.get(i));
        }

        return limitedRows;
    }

    private List<DataEntity> readCsv(){
        List<DataEntity> result = new ArrayList<>();

        try{
            InputStream csvInput = getClass()
                    .getClassLoader()
                    .getResourceAsStream("data.csv");

            if (csvInput == null){
                throw new RuntimeException("Could not find CSV-file");
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(csvInput));

            String firstLine;
            while ((firstLine = reader.readLine()) != null){
                String[] value = firstLine.split(";");

                DataEntity createData = new DataEntity(
                    value[0].trim(), //id
                    value[1].trim(), //name
                    value[2].trim(), //age
                    value[3].trim() //email
                        );
                result.add(createData);
            }
        } catch (IOException e){
            throw new RuntimeException("Could not read CSV-file");
        }

        return result;
    }
}