package ec.edu.esfot.instituto.modelos;

public class Usuario {

    private int id;
    private String usuario;
    private String perfil;
    private Integer estudianteId;
    private String nombre;

    public Usuario(int id, String usuario, String perfil, Integer estudianteId, String nombre) {
        this.id = id;
        this.usuario = usuario;
        this.perfil = perfil;
        this.estudianteId = estudianteId;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPerfil() {
        return perfil;
    }

    public Integer getEstudianteId() {
        return estudianteId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public void setEstudianteId(Integer estudianteId) {
        this.estudianteId = estudianteId;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
