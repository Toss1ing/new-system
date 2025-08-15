package com.example.demo.controller;

import com.example.demo.service.importService.ImportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/old-system")
public class OldController {

    private final ImportService importService;

    public OldController(ImportService importService) {
        this.importService = importService;
    }

    @GetMapping("/import")
    public ResponseEntity<Void> importOldSystemClientNote() {
        importService.runImport();
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
