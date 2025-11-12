package br.com.ruraltime.ruraltime_api.controllers;

import br.com.ruraltime.ruraltime_api.models.enums.ClimateSource;
import br.com.ruraltime.ruraltime_api.services.ClimateService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/** Exposição direta do simulador (útil para testes de tela). */
@RestController
@RequestMapping("/climate")
public class ClimateController {

    private final ClimateService climate;

    public ClimateController(ClimateService climate) {
        this.climate = climate;
    }

    @GetMapping("/current")
    public Map<String, Object> current(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam(required = false) ClimateSource source
    ) {
        return climate.getCurrent(lat, lon, source);
    }
}
