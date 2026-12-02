package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.VehiculeRequestDto;
import tn.esprit.autoloc.web.dto.VehiculeResponseDto;

import java.util.List;

public interface IVehiculeService {
    List<VehiculeResponseDto> retrieveAllVehicules();
    VehiculeResponseDto retrieveVehicule(Long vehiculeId);
    VehiculeResponseDto addVehicule(VehiculeRequestDto dto);
    void removeVehicule(Long vehiculeId);
    VehiculeResponseDto modifyVehicule(Long vehiculeId, VehiculeRequestDto dto);
    VehiculeResponseDto affecterVehicule(Long idVehicule, Long idAgence);
    VehiculeResponseDto affecterEquipement(Long idVehicule, Long idEquipement);
    VehiculeResponseDto desaffecterEquipement(Long idVehicule, Long idEquipement);
}
