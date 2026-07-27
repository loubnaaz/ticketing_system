package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.DTO.responses.Dashboard.AdminDashboardDTO;
import com.ensak.ticketing_system.DTO.responses.Dashboard.AgentDashboardDTO;
import com.ensak.ticketing_system.DTO.responses.ticket.LatestTicketDTO;
import com.ensak.ticketing_system.DTO.responses.user.AgentWorkloadDTO;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Services.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/admin")
    public ResponseEntity<AdminDashboardDTO> admin(){

        return ResponseEntity.ok(
                dashboardService.getAdminDashboard());

    }

    @GetMapping("/agent")
    public ResponseEntity<AgentDashboardDTO> agent(
            Authentication authentication){

        Users user =
                (Users) authentication.getPrincipal();

        return ResponseEntity.ok(
                dashboardService.getAgentDashboard(user));

    }

    @GetMapping("/workload")
    public List<AgentWorkloadDTO> workload(){

        return dashboardService.getAgentWorkload();

    }
    @GetMapping("/latest")
    public List<LatestTicketDTO> latest(){

        return dashboardService.getLatestTickets();

    }
}
