package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "programa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Programa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prg_id")
    private Long id;

    @Column(name = "prg_nombre", nullable = false, length = 500)
    private String nombre;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "crdc_id")
    private Long coordinadorDocenteId;

    @Column(name = "prg_estado", nullable = false)
    private Integer estado;

    @Column(name = "prg_fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "prg_fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "prg_objetivo_general", nullable = false, length = 500)
    private String objetivoGeneral;

    @Column(name = "prg_objetivo_especifico", nullable = false, length = 1000)
    private String objetivoEspecifico;

    @Column(name = "prg_beneficiarios_directos", nullable = false, length = 500)
    private String beneficiariosDirectos;

    @Column(name = "prg_beneficiarios_indirectos", nullable = false, length = 500)
    private String beneficiariosIndirectos;

    @Column(name = "prg_alcance_territorial", nullable = false)
    private Integer alcanceTerritorial;

    @Column(name = "prg_presupuesto_anual", length = 32)
    private String presupuestoAnual;

    @Column(name = "prg_presupuesto_periodo", length = 32)
    private String presupuestoPeriodo;
}