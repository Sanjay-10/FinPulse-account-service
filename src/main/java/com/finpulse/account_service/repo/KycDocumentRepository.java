package com.finpulse.account_service.repo;

import com.finpulse.account_service.model.KycDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KycDocumentRepository extends JpaRepository<KycDocument, Long> {
    List<KycDocument> findByAccount_AccountId(Long accountId);
}
