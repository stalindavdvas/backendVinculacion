package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "administrador_convenio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdministradorConvenio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "adcn_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prs_id", nullable = false)
    private Persona persona;
}