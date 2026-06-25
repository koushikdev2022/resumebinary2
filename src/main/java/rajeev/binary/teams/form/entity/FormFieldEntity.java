package rajeev.binary.teams.form.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "form_fields")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormFieldEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "form_id")
    private Long formId;

    @Column(name = "field_type_id")
    private Long fieldTypeId;

    @Column(nullable = false)
    private String label;

    private String placeholder;

    @Column(name = "help_text")
    private String helpText;

    @Column(name = "is_required")
    private Boolean isRequired = false;

    @Column(name = "is_searchable")
    private Boolean isSearchable = false;

    @Column(name = "sort_order")
    private Integer sortOrder;

    @Column(name = "image")
    private String image;

    @Column(name = "status_id")
    private Long statusId;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "form_id",insertable = false,updatable = false)
    private FormEntity form;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="field_type_id", insertable = false,updatable = false)
    private FormFieldTypeEntity formFieldTypeEntity;

    @OneToMany(mappedBy = "field", cascade = CascadeType.ALL, orphanRemoval = true)
    @Fetch(FetchMode.SUBSELECT)
    @OrderBy("sortOrder ASC")
    private Set<FormFieldOptionEntity> formFieldOptions;
}