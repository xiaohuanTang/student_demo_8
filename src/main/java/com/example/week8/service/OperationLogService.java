package com.example.week8.service;
import com.example.week8.entity.OperationLogEntity;
import com.example.week8.repository.OperationLogRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class OperationLogService {
    private final OperationLogRepository operationLogRepository;
    public OperationLogService(OperationLogRepository operationLogRepository) { this.operationLogRepository = operationLogRepository; }
    public void save(OperationLogEntity log) { operationLogRepository.save(log); }
    public List<OperationLogEntity> latest() { return operationLogRepository.findTop50ByOrderByCreateTimeDesc(); }
}
