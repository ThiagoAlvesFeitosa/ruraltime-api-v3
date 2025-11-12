package br.com.ruraltime.ruraltime_api.providers;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/** Úmido/chuva: UR alta, temp menor, vento moderado. */
public class SimWetProvider implements ClimateProvider {
    @Override
    public Map<String, Object> current(double lat, double lon) {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        double rh   = r.nextDouble(70, 95);
        double temp = r.nextDouble(17, 24);
        double wind = r.nextDouble(2, 10);

        Map<String, Object> out = new HashMap<>();
        out.put("temp", temp);
        out.put("rh", rh);
        out.put("wind", wind);
        out.put("timestamp", OffsetDateTime.now().toString());
        return out;
    }
}
