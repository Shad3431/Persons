package cohort_65.java.persons.personsInfo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateAddressDto {
    @NotBlank
    private String city;
    @NotBlank
    private String street;
    @NotNull
    private Integer building;
}