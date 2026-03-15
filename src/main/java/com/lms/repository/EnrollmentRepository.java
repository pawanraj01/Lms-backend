
package com.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lms.model.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}
