package campeonatosfifa.api.dominio.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity // Indica que esta clase es una entidad de JPA y se mapeará a una tabla en la base de datos con el nombre "fase"
@Table(name = "fase") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad
public class Fase {

    @Id // Indica que el atributo 'id' es la clave primaria de la entidad
    @Column(name = "id") // Mapea el atributo 'id' a la columna 'id' en la tabla 'fase'
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_fase") // Especifica que el valor del 'id' se generará automáticamente
    @SequenceGenerator(name = "secuencia_fase", sequenceName = "secuencia_fase", allocationSize = 1) // Define una estrategia de generación de secuencia para el 'id'
    private int id;

    @Column(name = "fase", unique = true) // Mapea el atributo 'nombre' a la columna 'fase' en la tabla 'fase'
    private String nombre;

    public Fase() {
    }

    public Fase(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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

}