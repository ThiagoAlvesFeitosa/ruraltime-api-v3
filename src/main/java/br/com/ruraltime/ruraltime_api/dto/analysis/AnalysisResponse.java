package br.com.ruraltime.ruraltime_api.dto.analysis;

import br.com.ruraltime.ruraltime_api.models.enums.ClimateSource;
import br.com.ruraltime.ruraltime_api.models.enums.RiskLevel;
import java.time.OffsetDateTime;

/** Response da análise: volta para a "Resultado da Análise". */
public class AnalysisResponse {
    public Long id;
    public double temp;
    public double rh;
    public double wind;
    public double lat;
    public double lon;
    public ClimateSource source;
    public int score;
    public RiskLevel level;
    public String summary;
    public OffsetDateTime createdAt;
}
