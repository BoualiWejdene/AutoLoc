package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;

import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.web.dto.MaintenanceRequestDto;
import tn.esprit.autoloc.web.dto.MaintenanceResponseDto;

import java.util.List;
import java.util.NoSuchElementException;


@Service
@AllArgsConstructor
public class MaintenanceService implements IMaintenanceService {


    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final MaintenanceMapper maintenanceMapper;

    @Override
    public List<MaintenanceResponseDto> retrieveAllMaintenances() {
        return maintenanceMapper.toDtoList(maintenanceRepository.findAll());
    }

    @Override
    public MaintenanceResponseDto retrieveMaintenance(Long maintenanceId) {
        return maintenanceMapper.toDto(findMaintenance(maintenanceId));
    }

    @Override
    public MaintenanceResponseDto addMaintenance(MaintenanceRequestDto dto) {
        Maintenance maintenance = maintenanceMapper.toEntity(dto);
        maintenance.setVehicule(findVehicule(dto.getIdVehicule()));
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    public void removeMaintenance(Long maintenanceId) {
        maintenanceRepository.deleteById(maintenanceId);
    }

    @Override
    public MaintenanceResponseDto modifyMaintenance(Long maintenanceId, MaintenanceRequestDto dto) {
        Maintenance maintenance = findMaintenance(maintenanceId);
        maintenanceMapper.updateEntity(dto, maintenance);
        maintenance.setVehicule(findVehicule(dto.getIdVehicule()));
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    private Maintenance findMaintenance(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Maintenance introuvable avec l'id : " + id));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Véhicule introuvable avec l'id : " + id));
    }
}
