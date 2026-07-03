package com.douglas.voxnav.feature.health.repository;

import com.douglas.voxnav.feature.health.entity.HealthCheckLog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HealthCheckLogRepository extends JpaRepository<HealthCheckLog, String> {

    List<HealthCheckLog> findTop20ByOrderByCheckedAtDesc();
}
