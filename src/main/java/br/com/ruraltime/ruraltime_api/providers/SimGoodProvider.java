package br.com.ruraltime.ruraltime_api.providers;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/** Condições boas: UR 50–70, vento baixo, temp amena. */
public class SimGoodProvider implements ClimateProvider {
    @Override
    public Map<String, Object> current(double lat, double lon) {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        double rh   = r.nextDouble(50, 70);   // umidade
        double temp = r.nextDouble(20, 28);   // temperatura
        double wind = r.nextDouble(1, 8);     // vento

        Map<String, Object> out = new HashMap<>();
        out.put("temp", temp);
        out.put("rh", rh);
        out.put("wind", wind);
        out.put("timestamp", OffsetDateTime.now().toString());
        return out;
    }
}
