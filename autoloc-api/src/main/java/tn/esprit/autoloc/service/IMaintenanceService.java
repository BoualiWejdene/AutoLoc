package tn.esprit.autoloc.service;


import tn.esprit.autoloc.web.dto.MaintenanceRequestDto;
import tn.esprit.autoloc.web.dto.MaintenanceResponseDto;

import java.util.List;

public interface IMaintenanceService {
    List<MaintenanceResponseDto> retrieveAllMaintenances();
    MaintenanceResponseDto retrieveMaintenance(Long maintenanceId);
    MaintenanceResponseDto addMaintenance(MaintenanceRequestDto dto);
    void removeMaintenance(Long maintenanceId);
    MaintenanceResponseDto modifyMaintenance(Long maintenanceId, MaintenanceRequestDto dto);

}
