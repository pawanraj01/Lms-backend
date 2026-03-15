
package com.lms.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    private Long courseId;
    private int progressPercentage;
}
