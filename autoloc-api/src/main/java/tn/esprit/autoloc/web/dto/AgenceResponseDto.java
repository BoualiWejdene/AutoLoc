package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class AgenceResponseDto {

    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
}