package com.microservicio.Microservicio.NanogramaService;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class nanoService {

    public List<Integer> nanoLogic(Integer[] arreglo){
        int cuenta = 0;
        List<Integer> almacenarNanos = new ArrayList<>();
        for (int i = 0; i < arreglo.length ; i++) {

            if (arreglo[i] == 1) {
                cuenta = cuenta + 1;
            }else{
                if (cuenta > 0){
                    almacenarNanos.add(cuenta);
                    cuenta = 0;
                }
            }
        }
        if (cuenta > 0){
            almacenarNanos.add(cuenta);
        }
        return almacenarNanos;
    }
}


