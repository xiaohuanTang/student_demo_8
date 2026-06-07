package com.example.week8.repository;
import com.example.week8.entity.OperationLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OperationLogRepository extends JpaRepository<OperationLogEntity, Long> {
    List<OperationLogEntity> findTop50ByOrderByCreateTimeDesc();
}
