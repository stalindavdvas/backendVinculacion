package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usr_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prs_id", nullable = false)
    private Persona persona;

    @Column(name = "usr_identificacion", nullable = false, length = 13)
    private String identificacion;

    @Column(name = "usr_nick", nullable = false, length = 30)
    private String nick;

    @Column(name = "usr_password", nullable = false, length = 64)
    private String password;

    @Column(name = "usr_fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "usr_fecha_caducidad", nullable = false)
    private LocalDate fechaCaducidad;

    @Column(name = "usr_fecha_cad_pass", nullable = false)
    private LocalDate fechaCadPass;

    @Column(name = "usr_estado", nullable = false)
    private Integer estado;

    @Column(name = "usr_estado_sesion")
    private Integer estadoSesion;

    @Column(name = "usr_active_directory", nullable = false)
    private Integer activeDirectory;

    @Column(name = "usr_tiempo_sesion")
    private Integer tiempoSesion;

    @Column(name = "usr_estado_observacion", length = 256)
    private String estadoObservacion;

    @Column(name = "usr_created_by", length = 256)
    private String createdBy;
}