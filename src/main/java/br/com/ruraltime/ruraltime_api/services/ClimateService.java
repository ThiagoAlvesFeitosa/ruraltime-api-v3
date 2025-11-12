package br.com.ruraltime.ruraltime_api.services;

import br.com.ruraltime.ruraltime_api.models.enums.ClimateSource;
import br.com.ruraltime.ruraltime_api.providers.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Escolhe o simulador com base no source (request ou default do YAML).
 */
@Service
public class ClimateService {

    @Value("${climate.source:SIM_GOOD}")
    private String defaultSource;

    public Map<String, Object> getCurrent(double lat, double lon, ClimateSource source) {
        ClimateSource src = (source != null) ? source : ClimateSource.valueOf(defaultSource);
        ClimateProvider provider = switch (src) {
            case SIM_GOOD -> new SimGoodProvider();
            case SIM_DRY  -> new SimDryProvider();
            case SIM_WET  -> new SimWetProvider();
        };
        return provider.current(lat, lon);
    }
}
