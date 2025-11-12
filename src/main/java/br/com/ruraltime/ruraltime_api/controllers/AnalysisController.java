package br.com.ruraltime.ruraltime_api.controllers;

import br.com.ruraltime.ruraltime_api.dto.analysis.AnalysisRequest;
import br.com.ruraltime.ruraltime_api.dto.analysis.AnalysisResponse;
import br.com.ruraltime.ruraltime_api.models.Analysis;
import br.com.ruraltime.ruraltime_api.services.AnalysisService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Fluxo principal:
 * - POST /analysis/local : cria análise a partir do simulador escolhido (Good/Dry/Wet)
 * - GET  /me/analysis/last : última análise (do usuário - TODO JWT)
 * - GET  /me/analysis/history : histórico (para gráficos)
 */
@RestController
public class AnalysisController {

    private final AnalysisService service;

    public AnalysisController(AnalysisService service) {
        this.service = service;
    }

    @PostMapping("/analysis/local")
    public AnalysisResponse analyze(@RequestBody AnalysisRequest req) {
        return service.analyze(req);
    }

    @GetMapping("/me/analysis/last")
    public AnalysisResponse last() {
        return service.lastOfUser();
    }

    @GetMapping("/me/analysis/history")
    public List<Analysis> history() {
        return service.history();
    }
}
