package campeonatosfifa.api.dominio.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity // Indica que esta clase es una entidad de JPA y se mapeará a una tabla en la base de datos con el nombre "pais"
@Table(name = "ciudad")
public class Ciudad {

    @Id // Indica que el atributo 'id' es la clave primaria de la entidad
    @Column(name = "id") // Mapea el atributo 'id' a la columna 'id' en la tabla 'pais'
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_ciudad") // Especifica que el valor del 'id' se generará automáticamente
    @SequenceGenerator(name = "secuencia_ciudad", sequenceName = "secuencia_ciudad", allocationSize = 1) // Define una estrategia de generación de secuencia para el 'id'
    private int id;

    @Column(name = "ciudad", length = 100) // Mapea el atributo 'nombre' a la columna 'pais' en la tabla 'pais'
    private String nombre;

    @JoinColumn(name = "idpais", referencedColumnName = "id") // Mapea el atributo 'paisOrganizador' a la columna 'idpais' en la tabla 'campeonato', haciendo referencia a la columna 'id' en la tabla 'pais' clave foránea
    private Ciudad pais;

    public Ciudad() {
    }

    public Ciudad(int id, String nombre, Ciudad pais) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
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

    public Ciudad getPais() {
        return pais;
    }

    public void setPais(Ciudad pais) {
        this.pais = pais;
    }


}
