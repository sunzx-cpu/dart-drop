package com.utu.demo.repository;

import com.utu.demo.domain.Invitation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvitationRepository extends JpaRepository<Invitation,Integer> {
    List<Invitation> findByInvitationUserId(Integer invitationUserId);

}
