package cohort_65.java.persons.personsInfo.dto;


import lombok.*;

import java.time.LocalDate;
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonDto {
    private Integer id;
    private String name;
    private LocalDate birthDate;
    private UpdateAddressDto address;
}