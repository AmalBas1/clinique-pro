package org.example.cliniquepro.repository;

import org.example.cliniquepro.entity.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    Page<Message> findByRendezVous_Id(Long rendezVousId, Pageable pageable);
    void deleteByRendezVous_Id(Long rendezVousId);
    long countByRendezVous_Patient_Id(Long patientId);
    long countByRendezVous_Medecin_Id(Long medecinId);

}
