package com.microservicio.Microservicio.Controller;

import com.microservicio.Microservicio.NanogramaService.nanoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(path = "/api/v1")
public class Nanograma {

    private final nanoService nanoService;

    public Nanograma(nanoService nanoService){
        this.nanoService = nanoService;
    }
    @PostMapping(path = "/nanograma")
    public ResponseEntity<List<Integer>> nanograma(@RequestBody Integer[] arreglo){
        List<Integer> almacenaNano = this.nanoService.nanoLogic(arreglo);

        return ResponseEntity.status(HttpStatus.OK)
                .body(almacenaNano);
    }
}
