package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeRequestDto;
import tn.esprit.autoloc.web.dto.EmployeResponseDto;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;

import java.util.List;
import java.util.NoSuchElementException;


@Service
@AllArgsConstructor
public class EmployeService implements IEmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public List<EmployeResponseDto> retrieveAllEmployes() {
        return employeMapper.toDtoList(employeRepository.findAll());
    }

    @Override
    public EmployeResponseDto retrieveEmploye(Long employeId) {
        return employeMapper.toDto(findEmploye(employeId));
    }

    @Override
    public EmployeResponseDto addEmploye(EmployeRequestDto dto) {
        Employe employe = employeMapper.toEntity(dto);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    public void removeEmploye(Long employeId) {
        employeRepository.deleteById(employeId);
    }

    @Override
    public EmployeResponseDto modifyEmploye(Long employeId, EmployeRequestDto dto) {
        Employe employe = findEmploye(employeId);
        employeMapper.updateEntity(dto, employe);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    public EmployeResponseDto desaffecterEmploye(Long idEmploye) {
        Employe employe = findEmploye(idEmploye);
        employe.setAgence(null);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    public EmployeResponseDto affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = findEmploye(idEmploye);
        Agence agence = findAgence(idAgence);
        employe.setAgence(agence);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    private Employe findEmploye(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employe introuvable avec l'id : " + id));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Agence introuvable avec l'id : " + id));
    }
}