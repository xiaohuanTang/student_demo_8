package com.example.week8.controller;
import com.example.week8.entity.OperationLogEntity;
import com.example.week8.service.OperationLogService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/logs")
public class LogController {
    private final OperationLogService operationLogService;
    public LogController(OperationLogService operationLogService) { this.operationLogService = operationLogService; }
    @GetMapping
    public List<OperationLogEntity> latest() { return operationLogService.latest(); }
}
