package org.example.model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
@AllArgsConstructor
public class Customer {
    @EqualsAndHashCode.Include
    @ToString.Include
    @Setter(AccessLevel.NONE)
    private long customer_id;
    private String firstName;
    private String secondName;
    @ToString.Include
    private String email;
    private String phone;
    LocalDate registrationDate;
}
