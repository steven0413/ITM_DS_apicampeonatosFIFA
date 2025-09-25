package encuentrosfifa.api.dominio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Date;


@Entity // Indica que esta clase es una entidad de JPA y se mapeará a una tabla en la base de datos con el nombre "encuentro"
@Table(name = "encuentro") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad

public class Encuentro {

    @Id // Indica que el atributo 'id' es la clave primaria de la entidad
    @Column(name = "id") // Mapea el atributo 'id' a la columna 'id' en la tabla 'pais'
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_encuentro") // Especifica que el valor del 'id' se generará automáticamente
    @SequenceGenerator(name = "secuencia_encuentro", sequenceName = "secuencia_encuentro", allocationSize = 1) // Define una estrategia de generación de secuencia para el 'id'
    private int id;

    @ManyToOne // Indica una relación de muchos a uno entre Encuentro y Seleccion, cardinalidad
    @JoinColumn(name = "idpais1", referencedColumnName = "id") // Mapea el atributo 'paisOrganizador' a la columna 'idpais' en la tabla 'encuentro', haciendo referencia a la columna 'id' en la tabla 'pais' clave foránea
    private Seleccion seleccion1;

    @ManyToOne // Indica una relación de muchos a uno entre Encuentro y Seleccion, cardinalidad
    @JoinColumn(name = "idpais2", referencedColumnName = "id") // Mapea el atributo 'paisOrganizador' a la columna 'idpais' en la tabla 'encuentro', haciendo referencia a la columna 'id' en la tabla 'pais' clave foránea
    private Seleccion seleccion2;

    @ManyToOne // Indica una relación de muchos a uno entre Encuentro y Seleccion, cardinalidad
    @JoinColumn(name = "idfase", referencedColumnName = "id") // Mapea el atributo 'paisOrganizador' a la columna 'idpais' en la tabla 'encuentro', haciendo referencia a la columna 'id' en la tabla 'pais' clave foránea
    private Fase fase;

    @ManyToOne // Indica una relación de muchos a uno entre Encuentro y Seleccion, cardinalidad
    @JoinColumn(name = "idcampeonato", referencedColumnName = "id") // Mapea el atributo 'paisOrganizador' a la columna 'idpais' en la tabla 'encuentro', haciendo referencia a la columna 'id' en la tabla 'pais' clave foránea
    private Campeonato campeonato;

    @ManyToOne // Indica una relación de muchos a uno entre Encuentro y Seleccion, cardinalidad
    @JoinColumn(name = "idestadio", referencedColumnName = "id") // Mapea el atributo 'paisOrganizador' a la columna 'idpais' en la tabla 'encuentro', haciendo referencia a la columna 'id' en la tabla 'pais' clave foránea
    private Campeonato estadio;

    @Column(name = "fecha")
    private Date fecha;

    @Column(name = "goles1")
    private Date goles1;

    @Column(name = "goles2")
    private Date goles2;

    @Column(name = "penales1")
    private Date penales1;

    @Column(name = "penales2")
    private Date penales2;

    public Encuentro(int id, Seleccion seleccion1, Seleccion seleccion2, Fase fase, Campeonato campeonato,
            Campeonato estadio, Date fecha, Date goles1, Date goles2, Date penales1, Date penales2) {
        this.id = id;
        this.seleccion1 = seleccion1;
        this.seleccion2 = seleccion2;
        this.fase = fase;
        this.campeonato = campeonato;
        this.estadio = estadio;
        this.fecha = fecha;
        this.goles1 = goles1;
        this.goles2 = goles2;
        this.penales1 = penales1;
        this.penales2 = penales2;
    }

    public Encuentro() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Seleccion getSeleccion1() {
        return seleccion1;
    }

    public void setSeleccion1(Seleccion seleccion1) {
        this.seleccion1 = seleccion1;
    }

    public Seleccion getSeleccion2() {
        return seleccion2;
    }

    public void setSeleccion2(Seleccion seleccion2) {
        this.seleccion2 = seleccion2;
    }

    public Fase getFase() {
        return fase;
    }

    public void setFase(Fase fase) {
        this.fase = fase;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public void setCampeonato(Campeonato campeonato) {
        this.campeonato = campeonato;
    }

    public Campeonato getEstadio() {
        return estadio;
    }

    public void setEstadio(Campeonato estadio) {
        this.estadio = estadio;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getGoles1() {
        return goles1;
    }

    public void setGoles1(Date goles1) {
        this.goles1 = goles1;
    }

    public Date getGoles2() {
        return goles2;
    }

    public void setGoles2(Date goles2) {
        this.goles2 = goles2;
    }

    public Date getPenales1() {
        return penales1;
    }

    public void setPenales1(Date penales1) {
        this.penales1 = penales1;
    }

    public Date getPenales2() {
        return penales2;
    }

    public void setPenales2(Date penales2) {
        this.penales2 = penales2;
    }

}
