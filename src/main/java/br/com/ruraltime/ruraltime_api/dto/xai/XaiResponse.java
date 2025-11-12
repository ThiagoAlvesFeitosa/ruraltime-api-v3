package br.com.ruraltime.ruraltime_api.dto.xai;

import java.util.Map;
import java.util.List;

/** XAI devolve percentuais por fator e dicas curtas. */
public class XaiResponse {
    public int score;
    public String range; // BAIXO|MODERADO|ALTO
    public Map<String, Integer> factors; // ex.: temp:21, dryness:35, vpd:44
    public List<String> tipsCurta;
}
