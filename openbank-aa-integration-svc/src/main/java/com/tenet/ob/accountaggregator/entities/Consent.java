package com.tenet.ob.accountaggregator.entities;

@Entity
@Table(
    name = "consent",
    indexes = {
        @Index(name = "idx_consent_user", columnList = "user_id"),
        @Index(name = "idx_consent_connection",
               columnList = "connection_id"),
        @Index(name = "idx_consent_status",
               columnList = "status")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Consent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "connection_id", nullable = false)
    private UUID connectionId;

    @Column(name = "external_consent_id", length = 200)
    private String externalConsentId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ConsentStatus status;

    @Column(name = "consent_type", length = 50)
    private String consentType;

    @Column(name = "purpose", length = 500)
    private String purpose;

    @Column(name = "valid_from")
    private LocalDateTime validFrom;

    @Column(name = "valid_until")
    private LocalDateTime validUntil;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
