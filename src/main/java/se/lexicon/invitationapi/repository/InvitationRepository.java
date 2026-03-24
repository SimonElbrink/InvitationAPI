package se.lexicon.invitationapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.invitationapi.entity.Invitation;

public interface InvitationRepository extends JpaRepository<Invitation, Long> {
}
