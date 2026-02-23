import java.time.LocalDate;

public class VisitaMedica {
    private int idVisita;
    private String nomPacient;
    private String nomMetge;
    private LocalDate data;
    private String diagnostic;

    // Constructor vacío
    public VisitaMedica() {}

    // Constructor con todos los campos
    public VisitaMedica(int idVisita, String nomPacient, String nomMetge, LocalDate data, String diagnostic) {
        this.idVisita = idVisita;
        this.nomPacient = nomPacient;
        this.nomMetge = nomMetge;
        this.data = data;
        this.diagnostic = diagnostic;
    }

    // Constructor sin ID (útil para crear nuevas visitas antes de insertarlas en la BD)
    public VisitaMedica(String nomPacient, String nomMetge, LocalDate data, String diagnostic) {
        this.nomPacient = nomPacient;
        this.nomMetge = nomMetge;
        this.data = data;
        this.diagnostic = diagnostic;
    }

    // Getters y Setters (Omito algunos por brevedad, pero debes ponerlos todos)
    public int getIdVisita() { return idVisita; }
    public void setIdVisita(int idVisita) { this.idVisita = idVisita; }
    
    public String getNomPacient() { return nomPacient; }
    public void setNomPacient(String nomPacient) { this.nomPacient = nomPacient; }

    public String getNomMetge() { return nomMetge; }
    public void setNomMetge(String nomMetge) { this.nomMetge = nomMetge; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getDiagnostic() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic = diagnostic; }

    @Override
    public String toString() {
        return "Visita [" + idVisita + "] Paciente: " + nomPacient + " | Médico: " + nomMetge + 
               " | Fecha: " + data + " | Diagnóstico: " + diagnostic;
    }
}