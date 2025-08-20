package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "colectivo_ubicacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ColectivoUbicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "club_id")
    private Long id;

    @Column(name = "clcs_id")
    private Long colectivoSocialId;

    @Column(name = "ubc_id")
    private Long ubicacionId;

    @Column(name = "club_estado", nullable = false)
    private Integer estado;
}