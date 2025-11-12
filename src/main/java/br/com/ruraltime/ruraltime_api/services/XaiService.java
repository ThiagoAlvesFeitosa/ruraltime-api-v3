package br.com.ruraltime.ruraltime_api.services;

import br.com.ruraltime.ruraltime_api.dto.xai.XaiRequest;
import br.com.ruraltime.ruraltime_api.dto.xai.XaiResponse;
import br.com.ruraltime.ruraltime_api.models.enums.RiskLevel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** XAI didático: distribui percentuais por fatores e gera dicas curtas. */
@Service
public class XaiService {

    private int score(double temp, double rh, double wind) {
        double dryness = 100 - rh;
        double vpdLike = Math.max(0, (temp - 15));
        double raw = dryness * 0.45 + vpdLike * 0.4 + wind * 0.15;
        return (int)Math.max(0, Math.min(100, Math.round(raw)));
    }

    private String range(int score) {
        if (score < 35) return "BAIXO";
        if (score < 70) return "MODERADO";
        return "ALTO";
    }

    public XaiResponse explain(XaiRequest req) {
        final double temp = req.temp;
        final double rh   = req.rh;
        final double wind = req.wind;

        int s = score(temp, rh, wind);

        XaiResponse out = new XaiResponse();
        out.score = s;
        out.range = range(s);
        out.factors = Map.of(
                "temp", 21,
                "dryness", 35,
                "vpd", 44,
                "wind", 0,
                "rain", 0
        );
        out.tipsCurta = List.of(
                "Mantenha rotinas e monitore a umidade do solo.",
                "Ajuste irrigação conforme a necessidade observada."
        );
        return out;
    }
}
