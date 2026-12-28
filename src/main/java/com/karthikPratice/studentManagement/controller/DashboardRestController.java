package com.karthikPratice.studentManagement.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.karthikPratice.studentManagement.dto.DashboardDTO;
import com.karthikPratice.studentManagement.dto.Response.APIResponse;
import com.karthikPratice.studentManagement.service.DashboardService;

@Controller
@RequestMapping("/api/dashboard")
public class DashboardRestController {

    private static final Logger log = LoggerFactory.getLogger(DashboardRestController.class);

    private final DashboardService dashboardService;

    public DashboardRestController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public ResponseEntity<APIResponse<DashboardDTO>> getDashboardSummary() {

        log.info("GET /api/dashboard/summary - Fetching dashboard summary");

        DashboardDTO dashboardDTO = dashboardService.getDashboardSummary();

        APIResponse<DashboardDTO> response = new APIResponse<>("success", dashboardDTO);

        return ResponseEntity.ok(response);
    }
}
