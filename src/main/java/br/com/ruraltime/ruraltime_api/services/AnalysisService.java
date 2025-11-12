package br.com.ruraltime.ruraltime_api.services;

import br.com.ruraltime.ruraltime_api.dto.analysis.AnalysisRequest;
import br.com.ruraltime.ruraltime_api.dto.analysis.AnalysisResponse;
import br.com.ruraltime.ruraltime_api.models.Analysis;
import br.com.ruraltime.ruraltime_api.models.enums.ClimateSource;
import br.com.ruraltime.ruraltime_api.models.enums.RiskLevel;
import br.com.ruraltime.ruraltime_api.repositories.AnalysisRepository;
import br.com.ruraltime.ruraltime_api.utils.SummaryGenerator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AnalysisService {

    private final ClimateService climateService;
    private final AnalysisRepository repo;

    public AnalysisService(ClimateService climateService, AnalysisRepository repo) {
        this.climateService = climateService;
        this.repo = repo;
    }

    /** Calcula score simples a partir de temp/umidade/vento. */
    private int computeScore(double temp, double rh, double wind) {
        // Regra didática: mais quente/vento ↑ e UR ↓ ⇒ score ↑ (pior)
        double dryness = 100 - rh;                  // secura
        double vpdLike = Math.max(0, (temp - 15));  // "proxy" simples
        double raw = dryness * 0.45 + vpdLike * 0.4 + wind * 0.15;
        int score = (int) Math.max(0, Math.min(100, Math.round(raw)));
        return score;
    }

    private RiskLevel toLevel(int score) {
        if (score < 35) return RiskLevel.BAIXO;
        if (score < 70) return RiskLevel.MODERADO;
        return RiskLevel.ALTO;
    }

    public AnalysisResponse analyze(AnalysisRequest req) {
        Map<String, Object> cur = climateService.getCurrent(req.lat, req.lon, req.source);
        double temp = (double) cur.get("temp");
        double rh   = (double) cur.get("rh");
        double wind = (double) cur.get("wind");

        int score = computeScore(temp, rh, wind);
        RiskLevel level = toLevel(score);

        Analysis entity = new Analysis();
        // TODO: setUserId com JWT depois
        entity.setTemp(temp);
        entity.setRh(rh);
        entity.setWind(wind);
        entity.setLat(req.lat);
        entity.setLon(req.lon);
        entity.setSource(req.source != null ? req.source : ClimateSource.SIM_GOOD);
        entity.setScore(score);
        entity.setLevel(level);
        entity.setSummary(SummaryGenerator.from(level));

        Analysis saved = repo.save(entity);

        AnalysisResponse out = new AnalysisResponse();
        out.id = saved.getId();
        out.temp = saved.getTemp();
        out.rh = saved.getRh();
        out.wind = saved.getWind();
        out.lat = saved.getLat();
        out.lon = saved.getLon();
        out.source = saved.getSource();
        out.score = saved.getScore();
        out.level = saved.getLevel();
        out.summary = saved.getSummary();
        out.createdAt = saved.getCreatedAt();
        return out;
    }

    public AnalysisResponse lastOfUser() {
        // TODO: quando tiver userId, filtrar por usuário
        var last = repo.findTop1ByOrderByCreatedAtDesc();
        if (last == null) return null;
        AnalysisResponse out = new AnalysisResponse();
        out.id = last.getId();
        out.temp = last.getTemp();
        out.rh = last.getRh();
        out.wind = last.getWind();
        out.lat = last.getLat();
        out.lon = last.getLon();
        out.source = last.getSource();
        out.score = last.getScore();
        out.level = last.getLevel();
        out.summary = last.getSummary();
        out.createdAt = last.getCreatedAt();
        return out;
    }

    public List<Analysis> history() {
        // TODO: quando tiver userId, filtrar por usuário
        return repo.findTop20ByOrderByCreatedAtDesc();
    }
}
