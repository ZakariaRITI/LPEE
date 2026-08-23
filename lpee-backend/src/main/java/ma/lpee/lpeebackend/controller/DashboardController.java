package ma.lpee.lpeebackend.controller;

import lombok.RequiredArgsConstructor;
import ma.lpee.lpeebackend.dto.response.DashboardUniteResponseDTO;
import ma.lpee.lpeebackend.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/mon-unite")
    public ResponseEntity<DashboardUniteResponseDTO> getMyUnitStatistics() {
        return ResponseEntity.ok(dashboardService.getAuthenticatedUserUnitStatistics());
    }
}
