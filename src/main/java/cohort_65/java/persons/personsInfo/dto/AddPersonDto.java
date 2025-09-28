package cohort_65.java.persons.personsInfo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddPersonDto {
    private Integer id;
    @NotBlank
    private String name;
    @NotNull
    @Past
    private LocalDate birthDate;
    @NotNull
    private UpdateAddressDto address;
}


