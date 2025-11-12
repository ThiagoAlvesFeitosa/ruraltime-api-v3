package br.com.ruraltime.ruraltime_api.providers;

import java.time.OffsetDateTime;
import java.util.Map;

/**
 * Interface comum para GERAR leituras plausíveis (simuladores).
 * Retorna um map simples com temp, rh, wind, timestamp.
 */
public interface ClimateProvider {
    Map<String, Object> current(double lat, double lon);
}
