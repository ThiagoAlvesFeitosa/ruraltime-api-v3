package br.com.ruraltime.ruraltime_api.models;

import br.com.ruraltime.ruraltime_api.models.enums.ClimateSource;
import br.com.ruraltime.ruraltime_api.models.enums.RiskLevel;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

/** Entidade da análise (com Lombok para getters/setters). */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "analyses")
public class Analysis {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: adicionar userId quando JWT estiver pronto
    private Long userId;

    private double temp;
    private double rh;
    private double wind;

    private double lat;
    private double lon;

    @Enumerated(EnumType.STRING)
    private ClimateSource source;

    private int score; // 0..100

    @Enumerated(EnumType.STRING)
    private RiskLevel level;

    @Column(length = 500)
    private String summary;

    private OffsetDateTime createdAt = OffsetDateTime.now();
}
