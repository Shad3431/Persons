package cohort_65.java.persons.personsInfo.dto;

import lombok.*;



@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CityPopulationDto {
    private String city;
    private int population;
}

