package ec.edu.uce.backend.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "persona")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prs_id")
    private Long id;

    @Column(name = "prs_tipo_identificacion", nullable = false)
    private Integer tipoIdentificacion;

    @Column(name = "prs_identificacion", unique = true, nullable = false, length = 13)
    private String identificacion;

    @Column(name = "prs_primer_apellido", nullable = false, length = 32)
    private String primerApellido;

    @Column(name = "prs_segundo_apellido", nullable = false, length = 32)
    private String segundoApellido;

    @Column(name = "prs_nombres", nullable = false, length = 50)
    private String nombres;

    @Column(name = "prs_mail_personal", unique = true, nullable = false, length = 50)
    private String mailPersonal;

    @Column(name = "prs_mail_institucional", unique = true, nullable = false, length = 50)
    private String mailInstitucional;

    @Column(name = "prs_telefono", length = 10)
    private String telefono;

    @Column(name = "prs_celular", length = 10)
    private String celular;

    @Column(name = "prs_otro_celular", length = 10)
    private String otroCelular;

    @Column(name = "prs_cargo", length = 128)
    private String cargo;
}