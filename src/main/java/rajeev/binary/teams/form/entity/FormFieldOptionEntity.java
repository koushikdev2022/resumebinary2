package rajeev.binary.teams.form.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "form_field_options")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormFieldOptionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "field_id")
    private Long fieldId;

    @Column(name = "option_label", nullable = false)
    private String optionLabel;

    @Column(name = "sort_order")
    private Integer sortOrder;

    @Column(name = "status_id")
    private Long statusId;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="field_id", insertable = false,updatable = false)
    private FormFieldEntity field;
}
