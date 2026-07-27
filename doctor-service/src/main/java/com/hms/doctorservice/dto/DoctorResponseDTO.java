package com.hms.doctorservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorResponseDTO {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String mobile;

    private String gender;

    private String specialization;

    private String qualification;

    private Integer experience;

    private String department;

    private Double consultationFee;

    private Boolean available;
}