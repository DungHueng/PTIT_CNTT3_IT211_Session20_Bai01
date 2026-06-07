package re.session20_bai01.service;
import re.session20_bai01.dto.EmployeeResponse;
import re.session20_bai01.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(employee -> EmployeeResponse.builder()
                        .id(employee.getId())
                        .username(employee.getUsername())
                        .active(employee.getActive())
                        .roles(employee.getRoles()
                                .stream()
                                .map(role -> role.getName())
                                .toList())
                        .build())
                .toList();
    }

    public EmployeeResponse getByUsername(String username) {
        return employeeRepository.findByUsername(username)
                .map(employee -> EmployeeResponse.builder()
                        .id(employee.getId())
                        .username(employee.getUsername())
                        .active(employee.getActive())
                        .roles(employee.getRoles()
                                .stream()
                                .map(role -> role.getName())
                                .toList())
                        .build())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy employee"));
    }
}
