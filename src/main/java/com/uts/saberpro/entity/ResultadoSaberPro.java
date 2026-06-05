package com.uts.saberpro.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "resultados_saber_pro")
public class ResultadoSaberPro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @Column(name = "numero_registro", length = 30)
    private String numeroRegistro;

    @Column(name = "puntaje_total", length = 10)
    private String puntajeTotal;

    @Column(name = "nivel_saber_pro", length = 20)
    private String nivelSaberPro;

    @Column(name = "comunicacion_escrita")
    private Integer comunicacionEscrita;

    @Column(name = "comunicacion_escrita_nivel", length = 20)
    private String comunicacionEscritaNivel;

    @Column(name = "razonamiento_cuantitativo")
    private Integer razonamientoCuantitativo;

    @Column(name = "razonamiento_cuantitativo_nivel", length = 20)
    private String razonamientoCuantitativoNivel;

    @Column(name = "lectura_critica")
    private Integer lecturaCritica;

    @Column(name = "lectura_critica_nivel", length = 20)
    private String lecturaCriticaNivel;

    @Column(name = "competencias_ciudadanas")
    private Integer competenciasCiudadanas;

    @Column(name = "competencias_ciudadanas_nivel", length = 20)
    private String competenciasCiudadanasNivel;

    @Column(name = "ingles")
    private Integer ingles;

    @Column(name = "ingles_nivel", length = 20)
    private String inglesNivel;

    @Column(name = "nivel_ingles_clasificado", length = 5)
    private String nivelInglesClasificado;

    @Column(name = "formulacion_proyectos_ingenieria")
    private Integer formulacionProyectosIngenieria;

    @Column(name = "formulacion_proyectos_ingenieria_nivel", length = 20)
    private String formulacionProyectosIngenieriaNivel;

    @Column(name = "pensamiento_cientifico_matematicas")
    private Integer pensamientoCientificoMatematicas;

    @Column(name = "pensamiento_cientifico_matematicas_nivel", length = 20)
    private String pensamientoCientificoMatematicasNivel;

    @Column(name = "diseno_software")
    private Integer disenoSoftware;

    @Column(name = "diseno_software_nivel", length = 20)
    private String disenoSoftwareNivel;

    @Column(name = "estado", length = 20)
    private String estado = "ACTIVO";

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @PrePersist
    public void prePersist() {
        if (fechaRegistro == null) fechaRegistro = LocalDate.now();
    }

    public ResultadoSaberPro() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }

    public String getNumeroRegistro() { return numeroRegistro; }
    public void setNumeroRegistro(String numeroRegistro) { this.numeroRegistro = numeroRegistro; }

    public String getPuntajeTotal() { return puntajeTotal; }
    public void setPuntajeTotal(String puntajeTotal) { this.puntajeTotal = puntajeTotal; }

    public String getNivelSaberPro() { return nivelSaberPro; }
    public void setNivelSaberPro(String nivelSaberPro) { this.nivelSaberPro = nivelSaberPro; }

    public Integer getComunicacionEscrita() { return comunicacionEscrita; }
    public void setComunicacionEscrita(Integer v) { this.comunicacionEscrita = v; }

    public String getComunicacionEscritaNivel() { return comunicacionEscritaNivel; }
    public void setComunicacionEscritaNivel(String v) { this.comunicacionEscritaNivel = v; }

    public Integer getRazonamientoCuantitativo() { return razonamientoCuantitativo; }
    public void setRazonamientoCuantitativo(Integer v) { this.razonamientoCuantitativo = v; }

    public String getRazonamientoCuantitativoNivel() { return razonamientoCuantitativoNivel; }
    public void setRazonamientoCuantitativoNivel(String v) { this.razonamientoCuantitativoNivel = v; }

    public Integer getLecturaCritica() { return lecturaCritica; }
    public void setLecturaCritica(Integer v) { this.lecturaCritica = v; }

    public String getLecturaCriticaNivel() { return lecturaCriticaNivel; }
    public void setLecturaCriticaNivel(String v) { this.lecturaCriticaNivel = v; }

    public Integer getCompetenciasCiudadanas() { return competenciasCiudadanas; }
    public void setCompetenciasCiudadanas(Integer v) { this.competenciasCiudadanas = v; }

    public String getCompetenciasCiudadanasNivel() { return competenciasCiudadanasNivel; }
    public void setCompetenciasCiudadanasNivel(String v) { this.competenciasCiudadanasNivel = v; }

    public Integer getIngles() { return ingles; }
    public void setIngles(Integer v) { this.ingles = v; }

    public String getInglesNivel() { return inglesNivel; }
    public void setInglesNivel(String v) { this.inglesNivel = v; }

    public String getNivelInglesClasificado() { return nivelInglesClasificado; }
    public void setNivelInglesClasificado(String v) { this.nivelInglesClasificado = v; }

    public Integer getFormulacionProyectosIngenieria() { return formulacionProyectosIngenieria; }
    public void setFormulacionProyectosIngenieria(Integer v) { this.formulacionProyectosIngenieria = v; }

    public String getFormulacionProyectosIngenieriaNivel() { return formulacionProyectosIngenieriaNivel; }
    public void setFormulacionProyectosIngenieriaNivel(String v) { this.formulacionProyectosIngenieriaNivel = v; }

    public Integer getPensamientoCientificoMatematicas() { return pensamientoCientificoMatematicas; }
    public void setPensamientoCientificoMatematicas(Integer v) { this.pensamientoCientificoMatematicas = v; }

    public String getPensamientoCientificoMatematicasNivel() { return pensamientoCientificoMatematicasNivel; }
    public void setPensamientoCientificoMatematicasNivel(String v) { this.pensamientoCientificoMatematicasNivel = v; }

    public Integer getDisenoSoftware() { return disenoSoftware; }
    public void setDisenoSoftware(Integer v) { this.disenoSoftware = v; }

    public String getDisenoSoftwareNivel() { return disenoSoftwareNivel; }
    public void setDisenoSoftwareNivel(String v) { this.disenoSoftwareNivel = v; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
