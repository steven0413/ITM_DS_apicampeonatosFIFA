package campeonatosfifa.api.dominio.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity // Indica que esta clase es una entidad de JPA y se mapeará a una tabla en la base de datos con el nombre "campeonato"
@Table(name = "campeonato") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad

public class Campeonato {

    @Id // Indica que el atributo 'id' es la clave primaria de la entidad
    @Column(name = "id") // Mapea el atributo 'id' a la columna 'id' en la tabla 'pais'
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_campeonato") // Especifica que el valor del 'id' se generará automáticamente
    @SequenceGenerator(name = "secuencia_campeonato", sequenceName = "secuencia_campeonato", allocationSize = 1) // Define una estrategia de generación de secuencia para el 'id'
    private int id;

    @Column(name = "campeonado", length = 100, unique = true) // Mapea el atributo 'nombre' a la columna 'pais' en la tabla 'pais'
    private String nombre;

    @Column(name = "año")
    private int año;

    @ManyToOne // Indica una relación de muchos a uno entre Campeonato y Seleccion, cardinalidad
    @JoinColumn(name = "idpais", referencedColumnName = "id") // Mapea el atributo 'paisOrganizador' a la columna 'idpais' en la tabla 'campeonato', haciendo referencia a la columna 'id' en la tabla 'pais' clave foránea
    private Seleccion paisOrganizador;

    public Campeonato() {
    }

    public Campeonato(int id, String nombre, int año, Seleccion paisOrganizador) {
        this.id = id;
        this.nombre = nombre;
        this.año = año;
        this.paisOrganizador = paisOrganizador;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public Seleccion getPaisOrganizador() {
        return paisOrganizador;
    }

    public void setPaisOrganizador(Seleccion paisOrganizador) {
        this.paisOrganizador = paisOrganizador;
    }

}
