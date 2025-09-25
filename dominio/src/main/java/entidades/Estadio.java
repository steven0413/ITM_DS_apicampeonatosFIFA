package campeonatosfifa.api.dominio.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;



@Entity // Indica que esta clase es una entidad de JPA y se mapeará a una tabla en la base de datos con el nombre "pais"
@Table(name = "estadio")
public class Estadio {

    @Id // Indica que el atributo 'id' es la clave primaria de la entidad
    @Column(name = "id") // Mapea el atributo 'id' a la columna 'id' en la tabla 'ciudad'
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_estadio") // Especifica que el valor del 'id' se generará automáticamente
    @SequenceGenerator(name = "secuencia_estadio", sequenceName = "secuencia_estadio", allocationSize = 1) // Define una estrategia de generación de secuencia para el 'id'
    private int id;

    @Column(name = "estadio", length = 100) // Mapea el atributo 'nombre' a la columna 'ciudad' en la tabla 'ciudad'
    private String nombre;

    @JoinColumn(name = "idciudad", referencedColumnName = "id") // Mapea el atributo 'ciudadOrganizador' a la columna 'idciudad' en la tabla 'campeonato', haciendo referencia a la columna 'id' en la tabla 'ciudad' clave foránea
    private Seleccion ciudad;

    @Column(name = "capacidad")
    private int capacidad;

    public Estadio(int id, String nombre, Seleccion ciudad, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
    }

    public Estadio() {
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

    public Seleccion getEstadio() {
        return ciudad;
    }

    public void setEstadio(Seleccion ciudad) {
        this.ciudad = ciudad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

}

