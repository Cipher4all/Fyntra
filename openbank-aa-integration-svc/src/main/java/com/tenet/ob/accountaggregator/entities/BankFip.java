package com.tenet.ob.accountaggregator.entities;

@Entity
@Table(
    name = "bank_fip",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_fip_mapping_institution",
            columnNames = "institution_code"
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankFip {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "institution_code", nullable = false, length = 50)
    private String institutionCode;

    @Column(name = "fip_id", nullable = false, length = 150)
    private String fipId;

    @Column(name = "aa_provider", nullable = false, length = 100)
    private String aaProvider;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}