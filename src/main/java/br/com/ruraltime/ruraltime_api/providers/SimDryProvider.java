package br.com.ruraltime.ruraltime_api.providers;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/** Tendência de seca: UR baixa, temp um pouco mais alta, vento ↑. */
public class SimDryProvider implements ClimateProvider {
    @Override
    public Map<String, Object> current(double lat, double lon) {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        double rh   = r.nextDouble(20, 40);
        double temp = r.nextDouble(26, 35);
        double wind = r.nextDouble(5, 14);

        Map<String, Object> out = new HashMap<>();
        out.put("temp", temp);
        out.put("rh", rh);
        out.put("wind", wind);
        out.put("timestamp", OffsetDateTime.now().toString());
        return out;
    }
}
