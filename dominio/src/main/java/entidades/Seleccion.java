package campeonatosfifa.api.dominio.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity // Indica que esta clase es una entidad de JPA y se mapeará a una tabla en la base de datos con el nombre "pais"
@Table(name = "pais") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad
public class Seleccion {

    @Id // Indica que el atributo 'id' es la clave primaria de la entidad
    @Column(name = "id") // Mapea el atributo 'id' a la columna 'id' en la tabla 'pais'
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_pais") // Especifica que el valor del 'id' se generará automáticamente
    @SequenceGenerator(name = "secuencia_pais", sequenceName = "secuencia_pais", allocationSize = 1) // Define una estrategia de generación de secuencia para el 'id'
    private int id;

    @Column(name = "pais", length = 100, unique = true) // Mapea el atributo 'nombre' a la columna 'pais' en la tabla 'pais'
    private String nombre;

    @Column(name = "entidad", length = 100) // Mapea el atributo 'confederacion' a la columna 'confederacion' en la tabla 'pais'
    private String entidad;

    public Seleccion() {
    }

    public Seleccion(int id, String nombre, String entidad) {
        this.id = id;
        this.nombre = nombre;
        this.entidad = entidad;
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

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

}
