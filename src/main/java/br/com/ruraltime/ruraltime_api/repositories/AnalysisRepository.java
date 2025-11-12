package br.com.ruraltime.ruraltime_api.repositories;

import br.com.ruraltime.ruraltime_api.models.Analysis;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnalysisRepository extends JpaRepository<Analysis, Long> {
    // TODO: quando tiver userId real:
    // List<Analysis> findTop20ByUserIdOrderByCreatedAtDesc(Long userId);
    List<Analysis> findTop20ByOrderByCreatedAtDesc();
    Analysis findTop1ByOrderByCreatedAtDesc();
}
