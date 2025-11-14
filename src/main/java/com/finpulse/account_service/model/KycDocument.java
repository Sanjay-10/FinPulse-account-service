package com.finpulse.account_service.model;

import com.finpulse.account_service.model.Account;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "kyc_documents",
        indexes = {
                @Index(name = "ix_kyc_account", columnList = "account_id"),
                @Index(name = "ix_kyc_verified", columnList = "verified")
        }
)
public class KycDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "document_id")
    private Long documentId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_kyc_account"))
    private Account account;

    public enum DocumentType {PASSPORT, DRIVER_LICENSE, NATIONAL_ID, UTILITY_BILL, TAX_RETURN}
    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", nullable = false, length = 50)
    private DocumentType documentType;

    @Column(name = "document_number", nullable = false, length = 100)
    private String documentNumber;

    @Column(name = "issue_date")
    private LocalDate issueDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "verified", nullable = false)
    private boolean verified;

    @Column(name = "uploaded_at", nullable = false)
    private OffsetDateTime uploadedAt;

    @PrePersist
    void onCreate() {
        uploadedAt = OffsetDateTime.now();
    }
}
