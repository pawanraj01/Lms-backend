
package com.lms.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String instructor;
    private int duration;
}
