package tn.esprit.autoloc.web.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.enumeration.RoleEmploye;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class EmployeResponseDto {

    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private String nomAgence;
}