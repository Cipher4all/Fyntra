package com.tenet.ob.accountaggregator.entities;

@Entity
@Table(
    name = "bank_connections",
    indexes = {
        @Index(name = "idx_bank_connection_user", columnList = "user_id"),
        @Index(name = "idx_bank_connection_institution",
               columnList = "institution_code"),
        @Index(name = "idx_bank_connection_status",
               columnList = "status")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankConnection {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "institution_code", nullable = false, length = 50)
    private String institutionCode;

    @Column(name = "fip_id", nullable = false, length = 150)
    private String fipId;

    @Column(name = "aa_provider", nullable = false, length = 100)
    private String aaProvider;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private BankConnectionStatus status;

    @Column(name = "external_connection_id", length = 200)
    private String externalConnectionId;

    @Column(name = "failure_reason", length = 500)
    private String failureReason;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}