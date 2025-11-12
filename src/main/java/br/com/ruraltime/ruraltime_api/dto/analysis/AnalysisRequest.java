package br.com.ruraltime.ruraltime_api.dto.analysis;

import br.com.ruraltime.ruraltime_api.models.enums.ClimateSource;

/** Request da análise: vem da tela "Analisar". */
public class AnalysisRequest {
    public double lat;
    public double lon;
    public ClimateSource source; // SIM_GOOD | SIM_DRY | SIM_WET
}
