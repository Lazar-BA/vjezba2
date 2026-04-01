package vujovic.net.vjezba2.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="family",
        schema = "vjezbanje2",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_name",
                        columnNames = "name"
                ),
                @UniqueConstraint(
                        name = "unique_years",
                        columnNames = "years"
                )
        }
)
public class FamMember {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "fam_generator"
    )
    @SequenceGenerator(
            name="fam_generator",
            sequenceName = "family_sequence",
            allocationSize = 1
    )
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false)
    private int years;

    @Column(name = "Adult", nullable = false)
    private boolean status;//minor->0, adult->1

}
