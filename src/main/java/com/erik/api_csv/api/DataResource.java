package com.erik.api_csv.api;

import com.erik.api_csv.api.model.DataEntity;
import com.erik.api_csv.service.DataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DataResource {

    private final DataService dataService;

    public DataResource(DataService dataService){
        this.dataService = dataService;
    }

    @GetMapping("/data")
    public ResponseEntity<List<DataEntity>> getData(
            @RequestParam(required = false) Integer limit){

        if(limit != null && limit <= 0){
            return ResponseEntity
                    .badRequest()
                    .body(null);  //400 Bad Request
        }

        List<DataEntity> data = dataService.getData(limit);

        if (data.isEmpty()) {
            return ResponseEntity
                    .noContent()
                    .build(); //204 No Content
        }

        return ResponseEntity.ok(data);
    }
}