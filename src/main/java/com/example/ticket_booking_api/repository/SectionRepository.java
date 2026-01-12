package com.example.ticket_booking_api.repository;

import com.example.ticket_booking_api.model.Section;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface SectionRepository extends JpaRepository<Section, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Section s WHERE s.id = :sectionId AND s.event.id = :eventId")
    Optional<Section> findByIdWithLock(@Param("sectionId") Long sectionId,
                                       @Param("eventId") Long eventId);
}
