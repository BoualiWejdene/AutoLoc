package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.EmployeRequestDto;
import tn.esprit.autoloc.web.dto.EmployeResponseDto;


import java.util.List;

public interface IEmployeService {

    List<EmployeResponseDto> retrieveAllEmployes();

    EmployeResponseDto retrieveEmploye(Long employeId);

    EmployeResponseDto addEmploye(EmployeRequestDto dto);

    void removeEmploye(Long employeId);

    EmployeResponseDto modifyEmploye(Long employeId, EmployeRequestDto dto);

    EmployeResponseDto desaffecterEmploye(Long idEmploye);

    EmployeResponseDto affecterEmploye(Long idEmploye, Long idAgence);
}