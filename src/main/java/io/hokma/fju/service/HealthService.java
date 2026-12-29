package io.hokma.fju.service;

import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public String handleHealth(){
        return "API online! 🚀🚀";
    }
}
