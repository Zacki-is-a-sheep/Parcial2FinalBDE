package monedas.api.dominio;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "cambiomoneda")
public class CambioMoneda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private int id;

    @ManyToOne
    @JoinColumn (name = "idmoneda", referencedColumnName = "id", nullable = false)
    private Moneda moneda;

    @Column (name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column (name = "cambio", nullable = false)
    private double cambio;

    public CambioMoneda() {
    }

    public CambioMoneda(int id, Moneda moneda, LocalDate fecha, double cambio) {
        this.id = id;
        this.moneda = moneda;
        this.fecha = fecha;
        this.cambio = cambio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getCambio() {
        return cambio;
    }

    public void setCambio(double cambio) {
        this.cambio = cambio;
    }

}
