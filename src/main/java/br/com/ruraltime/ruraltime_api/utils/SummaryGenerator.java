package br.com.ruraltime.ruraltime_api.utils;

import br.com.ruraltime.ruraltime_api.models.enums.RiskLevel;

public class SummaryGenerator {
    public static String from(RiskLevel level) {
        return switch (level) {
            case BAIXO -> "Cenário estável. Mantenha rotinas e monitore umidade do solo.";
            case MODERADO -> "Estresse moderado. Ajuste irrigação e observe sinais de secura.";
            case ALTO -> "Risco alto de secura. Priorize irrigar e reduzir perdas de água.";
        };
    }
}
