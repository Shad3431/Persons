package cohort_65.java.persons.personsInfo.model;

import jakarta.persistence.*;
import jdk.jfr.Enabled;
import lombok.*;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;

import java.security.PrivateKey;
import java.time.LocalDate;
@Entity
@Table(name = "persons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Person {
    @Id
    private Integer id;
    private String name;
    private LocalDate birthDate;
    @Embedded
    private Address address;





}
